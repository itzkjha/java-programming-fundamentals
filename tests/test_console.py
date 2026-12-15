"""Deterministic console regressions; run after javac -d build *.java."""
import os, re, subprocess
from pathlib import Path
os.chdir(Path(__file__).resolve().parent.parent)
java = str(Path(os.environ['JAVA_HOME']) / 'bin/java') if os.environ.get('JAVA_HOME') else 'java'
cases = [('red,blue red\n', {'red':2,'blue':1}, []), ('café CAFÉ\n',{'café':2},[]), ('\n',{},[]), ('',{},[]), ('I i\n',{'i':2},['-Duser.language=tr','-Duser.country=TR'])]
for data, expected, flags in cases:
    p=subprocess.run([java,*flags,'-cp','build','Exercise4_WordFrequency'],input=data,text=True,capture_output=True,timeout=5,check=True)
    got={k:int(v) for k,v in re.findall(r'^([^\s:]+)\s+: (\d+)$',p.stdout,re.M)}
    assert got==expected,(got,expected)
print('PASS: 5 console regression scenarios')
