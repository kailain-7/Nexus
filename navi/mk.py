# Builds the /navi page: emu.js (8086 emulator) + disk.bin (first 546 bytes of tinytui.img)
# are deflated together and inlined as base64. Usage: python3 mk.py > navi.html
import zlib, base64, sys
try:
    from zopfli.zlib import compress as zc
    comp = lambda d: zc(d, numiterations=200)
except ImportError:
    comp = lambda d: zlib.compress(d, 9)
js = open('emu.js').read().replace('\n', '')
js += "m.set($.subarray(n+1),8192);m.copyWithin(31744,8192,8704);run();i.value=' ';i.onkeydown=e=>{e.key=='Enter'&&(K.push(13),run(),e.preventDefault())};i.oninput=()=>{x=i.value;x?[...x.slice(1)].map(c=>K.push(c=='`'?27:c.charCodeAt())):K.push(8);i.value=' ';run()}"
z = base64.b64encode(comp(js.encode() + b'\0' + open('disk.bin', 'rb').read())).decode()
sys.stdout.write("<meta name=viewport content=width=300><body bgcolor=0 text=#4fe><pre id=p style='font:3.4vw monospace;height:90vh;overflow:auto'></pre><input id=i type=password><script>fetch('data:;base64," + z + "').then(r=>new Response(r.body.pipeThrough(new DecompressionStream('deflate'))).arrayBuffer()).then($=>{$=new Uint8Array($);n=$.indexOf(0);eval(String.fromCharCode(...$.slice(0,n)))})</script>")
