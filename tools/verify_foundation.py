#!/usr/bin/env python3
"""Fail closed on source, content, locale and privacy regressions; no device claims."""
from pathlib import Path
import hashlib,json,re,xml.etree.ElementTree as ET
r=Path(__file__).resolve().parents[1]
base=ET.parse(r/'app/src/main/res/values/strings.xml').getroot()
strings={x.attrib['name']:x.text or '' for x in base}
for folder in ['values','values-en','values-fr','values-tr','values-ur','values-in','values-de','values-es']:
 t={x.attrib['name']:x.text or '' for x in ET.parse(r/'app/src/main/res'/folder/'strings.xml').getroot()}
 assert t.keys()==strings.keys(),f'Locale keys differ: {folder}'
 for k,v in t.items():
  assert v.strip(),(folder,k)
  assert sorted(re.findall(r'%\d+\$[ds]',v))==sorted(re.findall(r'%\d+\$[ds]',strings[k])),(folder,k)
manifest=ET.parse(r/'app/src/main/AndroidManifest.xml').getroot()
assert not manifest.findall('uses-permission'),'No network, recording, location or broad storage permissions allowed in foundation'
a=manifest.find('application');ns='{http://schemas.android.com/apk/res/android}'
assert a.get(ns+'allowBackup')=='false' and a.get(ns+'supportsRtl')=='true'
assert 'admin@erthi.org' in (r/'PRIVACY.md').read_text()
for f in r.rglob('*'):
 if '.git' in f.parts or 'build' in f.parts or not f.is_file():continue
 assert f.suffix not in {'.jks','.keystore','.p12','.pfx'},f
 if f.suffix in {'.kt','.xml','.yml','.json','.md','.properties'}:
  assert '-----BEGIN PRIVATE KEY-----' not in f.read_text(),f
registry = json.loads((r / 'docs/CONTENT_REGISTRY.json').read_text())
for entry in registry['entries']:
    assert all(entry.get(key) for key in ['source', 'license', 'version', 'sha256', 'review_status'])
    assert entry['review_status'] in ['pending', 'approved']
    assert hashlib.sha256((r / entry['path']).read_bytes()).hexdigest() == entry['sha256'], entry['path']

imp = json.loads((r / 'docs/upstream/IMPORT_MANIFEST.json').read_text())
archive = r / 'docs/upstream' / imp['archive']
if archive.exists():
    assert hashlib.sha256(archive.read_bytes()).hexdigest() == imp['archive_sha256']
for entry in imp['files']:
    assert hashlib.sha256((r / entry['destination_path']).read_bytes()).hexdigest() == entry['sha256'], entry['destination_path']

quran = r / 'app/src/main/assets/quran'
corpus = (quran / 'uthmani-v1.1.txt').read_bytes()
assert hashlib.sha256(corpus).hexdigest() == '6933e133dd56db778c801bf738848454e43648105a151e8d84d86a7cae39ec5f'
records = []
for line in corpus.decode('utf-8').splitlines():
    if line and not line.startswith('#'):
        surah, ayah, verse = line.split('|', 2)
        assert verse.strip(), (surah, ayah)
        records.append((int(surah), int(ayah)))

metadata = [line.split('|', 2) for line in (quran / 'surah-metadata.txt').read_text(encoding='utf-8').splitlines()]
assert [int(surah) for surah, _, _ in metadata] == list(range(1, 115))
expected_order = [
    (int(surah), ayah)
    for surah, _, count in metadata
    for ayah in range(1, int(count) + 1)
]
assert len(records) == 6236
assert records == expected_order, 'Ayah order or numbering differs from the pinned surah metadata'
assert b'CHANGING IT IS NOT ALLOWED' in corpus
assert 'Copyright (c) 2026 NEXVARY' in (r / 'docs/upstream/HIFZAI-MIT.txt').read_text()
print('Registered assets, migrated file digests, 6236 ordered Quran records and license notices: PASS')
print('Eight locale sets, format arguments, privacy manifest, content registry and key guards: PASS')
