with open('/opt/data/home/.git-credentials', 'rb') as f:
    data = f.read()
    print(f'File size: {len(data)} bytes')
    text = data.decode('utf-8').strip()
    print(f'Full text: {repr(text)}')
    # Extract token from URL: https://user:token@github.com
    after_colon = text.split(':', 2)[-1]
    token = after_colon.split('@')[0]
    print(f'Token: {repr(token)}')
    print(f'Token length: {len(token)}')
