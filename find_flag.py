# find_flag.py
import re

with open("file","rb") as f:
    d = f.read()

m = re.search(rb"picoCTF\{.*?\}", d, flags=re.DOTALL)
if m:
    print(m.group(0).decode(errors="replace"))
else:
    # fallback: search UTF-16-LE encoded flag (p\0i\0c\0o\0...)
    m2 = re.search(rb"(?:p\x00i\x00c\x00o\x00C\x00T\x00F\x00\{).*?\}", d, flags=re.DOTALL)
    if m2:
        print(m2.group(0).decode('utf-16le', errors="replace"))
    else:
        print("No ascii/utf16 flag found. You can try the hex method below.")