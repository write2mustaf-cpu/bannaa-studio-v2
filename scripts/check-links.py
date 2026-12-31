#!/usr/bin/env python3
"""Check every relative link and image in the repository's Markdown.

A relative link is resolved from the file that contains it, so a link that
works in the README can still be wrong in docs/. GitHub-only routes (issues,
releases, ...) are not files and are skipped.

    python3 scripts/check-links.py            # whole repository
    python3 scripts/check-links.py docs       # one directory
"""

import os
import re
import sys
import urllib.parse

SKIP_DIRS = {".git", "build", ".gradle", "node_modules", ".idea"}
GITHUB_ROUTES = (
    "issues", "pulls", "releases", "compare", "security",
    "discussions", "network", "graphs", "actions", "blob", "tree",
)

LINK = re.compile(r"!?\[[^\]]*\]\(([^)\s]+)(?:\s+\"[^\"]*\")?\)")
HTML = re.compile(r'(?:href|src)="([^"]+)"')
HEADING = re.compile(r"^#{1,6}\s+(.*)$")


def markdown_files(root):
    for dirpath, dirnames, filenames in os.walk(root):
        dirnames[:] = sorted(d for d in dirnames if d not in SKIP_DIRS)
        for name in sorted(filenames):
            if name.endswith(".md"):
                yield os.path.join(dirpath, name)


def slug(heading):
    """GitHub's anchor: lower-case, punctuation removed, each space one hyphen."""
    text = heading.strip().lower()
    text = re.sub(r"[^\w\s\u0600-\u06FF-]", "", text)
    return text.replace(" ", "-")


def anchors_of(path, cache={}):
    if path not in cache:
        found = set()
        with open(path, encoding="utf-8") as handle:
            for line in handle:
                match = HEADING.match(line)
                if match:
                    found.add(slug(match.group(1)))
        cache[path] = found
    return cache[path]


def main(root="."):
    files = list(markdown_files(root))
    broken, local, external = [], 0, 0

    for path in files:
        with open(path, encoding="utf-8") as handle:
            text = handle.read()
        targets = [m.group(1) for m in LINK.finditer(text)] + HTML.findall(text)

        for target in targets:
            target = target.strip()
            if not target or target.startswith(("mailto:", "tel:", "data:", "#")):
                if target.startswith("#") and len(target) > 1:
                    local += 1
                    if slug(target[1:]) not in anchors_of(path):
                        broken.append((path, target, "no such heading in this file"))
                continue
            if target.startswith(("http://", "https://")):
                external += 1
                continue

            route = urllib.parse.unquote(target)
            # A link to ../releases/... is a GitHub route, not a file in the tree.
            bare = re.sub(r"^(\.\./)+", "", route)
            if bare in GITHUB_ROUTES or bare.startswith(tuple(f"{r}/" for r in GITHUB_ROUTES)):
                continue
            if re.match(r"^[a-z]+:", route):
                continue

            local += 1
            file_part, _, fragment = route.partition("#")
            resolved = os.path.normpath(os.path.join(os.path.dirname(path), file_part))
            if not os.path.exists(resolved):
                broken.append((path, target, "target does not exist"))
            elif fragment and resolved.endswith(".md"):
                if slug(fragment) not in anchors_of(resolved):
                    broken.append((path, target, "no such heading in the target"))

    print(f"markdown files : {len(files)}")
    print(f"local links    : {local}")
    print(f"external links : {external} (not fetched)")
    if broken:
        print(f"\nBROKEN ({len(broken)}):")
        for path, target, why in broken:
            print(f"  {path} -> {target}  ({why})")
        return 1
    print("\nall local links resolve")
    return 0


if __name__ == "__main__":
    sys.exit(main(sys.argv[1] if len(sys.argv) > 1 else "."))
