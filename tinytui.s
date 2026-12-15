.intel_syntax noprefix
.code16
.global _start
_start: cli
 xor ax,ax
 mov ds,ax
 mov es,ax
 mov ss,ax
 mov sp,0x7c00
 sti
 cld
 mov [drive],dl
 mov ax,3
 int 0x10
 mov si,offset help
 call puts
lp: mov sp,0x7c00
 mov si,offset prompt
 call puts
 mov di,0x8200
gl: xor ax,ax
 int 0x16
 cmp al,13
 je gd
 cmp al,8
 jne 1f
 cmp di,0x8200
 je gl
 dec di
 mov si,offset bs
 call puts
 jmp gl
1: stosb
 call putc
 jmp gl
gd: xor al,al
 stosb
 mov si,0x8200
 lodsb
 test al,al
 jz lp
 cmp al,'0'
 jb cmd
 cmp al,'9'
 ja cmd
 dec si
 call eval
 call pnum
 jmp lp
cmd: cmp al,'e'
 je hex
 cmp al,'g'
 je go
 cmp al,'r'
 je rw
 cmp al,'w'
 je rw
 cmp al,'s'
 je ser
bad: mov si,offset help
 call puts
 jmp lp
hex: mov di,0x8000
 xor cx,cx
h1: lodsb
 test al,al
 jz lp
 sub al,'0'
 jb h1
 cmp al,9
 jbe 2f
 and al,0x1f
 sub al,7
2: shl dl,4
 or dl,al
 xor ch,1
 jnz h1
 mov [di],dl
 inc di
 jmp h1
go: mov ax,0x8000
 call ax
 jmp lp
rw: mov dl,al
 lodsb
 sub al,'0'
 jz bad
 inc al
 mov cl,al
 xor ch,ch
 xor dh,dh
 cmp dl,'w'
 mov dl,[drive]
 mov ax,0x0201
 jne 1f
 mov ax,0x0301
1: mov bx,0x8000
 int 0x13
 jc bad
 cmp byte ptr [si-2],'r'
 je go
 jmp lp
ser: mov ax,0xe3
 xor dx,dx
 int 0x14
s1: mov ah,1
 int 0x16
 jz s2
 xor ax,ax
 int 0x16
 cmp al,27
 je lp
 mov ah,1
 int 0x14
s2: mov ah,3
 int 0x14
 test ah,1
 jz s1
 mov ah,2
 int 0x14
 call putc
 jmp s1
eval: call num
1: mov bl,[si]
 inc si
 test bl,bl
 jz 9f
 push ax
 push bx
 call num
 mov di,ax
 pop bx
 pop ax
 cmp bl,'+'
 jne 2f
 add ax,di
 jmp 1b
2: cmp bl,'-'
 jne 3f
 sub ax,di
 jmp 1b
3: cmp bl,'*'
 jne 4f
 imul ax,di
 jmp 1b
4: cmp bl,'/'
 jne bad
 test di,di
 jz bad
 cwd
 idiv di
 jmp 1b
9: ret
num: xor ax,ax
1: mov dl,[si]
 sub dl,'0'
 cmp dl,9
 ja 2f
 imul ax,ax,10
 xor dh,dh
 add ax,dx
 inc si
 jmp 1b
2: ret
pnum: test ax,ax
 jns 1f
 push ax
 mov al,'-'
 call putc
 pop ax
 neg ax
1: xor cx,cx
 mov di,10
2: xor dx,dx
 div di
 push dx
 inc cx
 test ax,ax
 jnz 2b
3: pop ax
 add al,'0'
 call putc
 loop 3b
 ret
puts: lodsb
 test al,al
 jz 1f
 call putc
 jmp puts
1: ret
putc: mov ah,0x0e
 mov bx,7
 int 0x10
 ret
prompt: .asciz "\r\n> "
bs: .byte 8,32,8,0
help: .asciz "TinyTUI: 2+3*4 | e 90 C3 | g | w1 | r1 | s\r\n"
drive: .byte 0
.org 510
.word 0xaa55
