import zipfile, pathlib, shutil, json, os, sys
SRC_JAR=pathlib.Path('/tmp/bonfie/jar_before_decrypt.jar')
DEC=pathlib.Path('/tmp/bonfie/decrypted')
ROOT=pathlib.Path(__file__).resolve().parent
CLASSES=ROOT/'build/classes'
STAGE=pathlib.Path('/tmp/bonfie-jar-stage')
OUT=ROOT/'build/bonfie-3.3-independent.jar'
if STAGE.exists(): shutil.rmtree(STAGE)
STAGE.mkdir(parents=True)
EXCLUDE_PREFIX=('META-INF/bonfie/','AGENTS.md','AUTHOR.txt','.dragodast','META-INF/LICENSE_bonfie','bonfie_resenc.check')
EXCLUDE_EXACT={'assets/bonfie/.signature','data/bonfie/.signature'}
with zipfile.ZipFile(SRC_JAR) as z:
    for info in z.infolist():
        n=info.filename
        if n.endswith('.class'): continue
        if n.startswith(EXCLUDE_PREFIX) or n in EXCLUDE_EXACT: continue
        if n.endswith('/'): continue
        dest=STAGE/n
        dest.parent.mkdir(parents=True,exist_ok=True)
        with z.open(info) as src, open(dest,'wb') as dst:
            shutil.copyfileobj(src,dst)
# overlay decrypted
for p in DEC.rglob('*'):
    if p.is_file():
        rel=p.relative_to(DEC)
        dest=STAGE/rel
        dest.parent.mkdir(parents=True,exist_ok=True)
        shutil.copyfile(p,dest)
# classes
for p in CLASSES.rglob('*.class'):
    rel=p.relative_to(CLASSES)
    dest=STAGE/rel
    dest.parent.mkdir(parents=True,exist_ok=True)
    shutil.copyfile(p,dest)
# metadata modifications
fm=json.loads((STAGE/'fabric.mod.json').read_text(encoding='utf-8'))
fm.pop('custom',None)
# remove nested jars? keep as original
(STAGE/'fabric.mod.json').write_text(json.dumps(fm,ensure_ascii=False,indent=2),encoding='utf-8')
cm=json.loads((STAGE/'bonfie.client.mixins.json').read_text(encoding='utf-8'))
cm['client']=[x for x in cm['client'] if x!='ResourceDecryptMixin']
(STAGE/'bonfie.client.mixins.json').write_text(json.dumps(cm,ensure_ascii=False,indent=2),encoding='utf-8')
# validate mixin classes exist
for cfg in ['bonfie.mixins.json','bonfie.client.mixins.json']:
    c=json.loads((STAGE/cfg).read_text(encoding='utf-8'))
    pkg=c['package'].replace('.','/')
    missing=[]
    for key in ('mixins','client','server'):
        for cls in c.get(key,[]):
            cp=STAGE/(pkg+'/'+cls+'.class')
            if not cp.exists(): missing.append((cfg,cls))
    print(cfg,'missing mixin classes:',missing[:10], 'count',len(missing))
# write jar with deflate
OUT.parent.mkdir(parents=True,exist_ok=True)
if OUT.exists(): OUT.unlink()
with zipfile.ZipFile(OUT,'w',zipfile.ZIP_DEFLATED,compresslevel=6) as z:
    for p in sorted(STAGE.rglob('*')):
        if p.is_file():
            z.write(p,p.relative_to(STAGE).as_posix())
print('OUT',OUT,'size',OUT.stat().st_size)
with zipfile.ZipFile(OUT) as z:
    names=z.namelist()
    print('entries',len(names),'classes',sum(1 for n in names if n.endswith('.class')))
    for n in ['fabric.mod.json','bonfie.mixins.json','bonfie.client.mixins.json','bonfie-refmap.json']:
        print(n, n in names)
