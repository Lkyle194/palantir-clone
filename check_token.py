with open('/opt/data/home/.git-credentials', 'rb') as f:
    data = f.read()
    
print(f'File size: {len(data)} bytes')
print('Bytes as hex:')
for i, b in enumerate(data):
    print(f'  [{i:3d}] 0x{b:02x} ({chr(b) if 32 <= b < 127 else repr(chr(b))})')
    
# Find the token portion
text = data.decode('utf-8', errors='replace')
print(f'\nDecoded text: {repr(text)}')
