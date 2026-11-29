"""Generate a CycloneDX SBOM from the resolved Debug runtime inventory."""

import argparse
import csv
import json
import re
from pathlib import Path
from urllib.parse import quote


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("inventory", type=Path)
    parser.add_argument("output", type=Path)
    parser.add_argument("--revision", required=True)
    args = parser.parse_args()

    components = {}
    with args.inventory.open(encoding="utf-8", newline="") as source:
        for row in csv.DictReader(source, delimiter="\t"):
            group, name, version = row["coordinate"].split(":")
            digest = row["sha256"]
            if not all((group, name, version)) or not re.fullmatch("[a-f0-9]{64}", digest):
                raise ValueError(f"Invalid runtime artifact: {row['coordinate']}")
            purl = f"pkg:maven/{quote(group, safe='')}/{quote(name, safe='')}@{quote(version, safe='')}"
            ref = f"{purl}#sha256-{digest}"
            components[ref] = {
                "bom-ref": ref,
                "type": "library",
                "group": group,
                "name": name,
                "version": version,
                "purl": purl,
                "hashes": [{"alg": "SHA-256", "content": digest}],
                "properties": [{"name": "org.erthi:license-policy", "value": row["license-policy"]}],
            }
    if not components:
        raise ValueError("Debug runtime inventory is empty")
    bom = {
        "$schema": "https://cyclonedx.org/schema/bom-1.6.schema.json",
        "bomFormat": "CycloneDX",
        "specVersion": "1.6",
        "version": 1,
        "metadata": {
            "component": {"type": "application", "name": "org.erthi.noor", "version": args.revision},
            "properties": [{"name": "org.erthi:variant", "value": "debug"}],
        },
        "components": [components[ref] for ref in sorted(components)],
    }
    args.output.write_text(json.dumps(bom, indent=2) + "\n", encoding="utf-8")


if __name__ == "__main__":
    main()
