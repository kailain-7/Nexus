var m=new Uint8Array(65536),r=new Uint16Array(8),K=[],I=31744,Z,S,C,W,s='',M,G,R,E,x,y,F=()=>m[I++&65535],H=()=>F()|F()<<8,X=v=>v<<24>>24,Y=v=>v<<16>>16,Q=(a,w)=>m[a&=65535]|(w?m[a+1&65535]<<8:0),P=(a,v,w)=>{m[a&=65535]=v;w&&(m[a+1&65535]=v>>8)},U=(n,w)=>w?r[n]:r[n&3]>>(n&4)*2&255,V=(n,v,w,s=(n&4)*2)=>w?r[n]=v:r[n&3]=r[n&3]&~(255<<s)|(v&255)<<s,L=w=>M<3?Q(E,w):U(R,w),T=(v,w)=>M<3?P(E,v,w):V(R,v,w),N=()=>{x=F();M=x>>6;G=x>>3&7;R=x&7;M<3&&(E=M<1&R==6?H():(R<4?r[R<2?3:5]+r[6+(R&1)]:r[[6,7,5,3][R-4]])+(M?X(F()):0))},A=(p,a,b,w)=>{var q=w?65535:255,v=[a+b,a|b,0,0,a&b,a-b,a^b,a-b][p];C=v>q|v<0;v&=q;Z=!v;S=v>q>>1;return v},J=c=>!![0,C,Z,C||Z,S][c>>1]!=(c&1),B=v=>P(r[4]-=2,v,1),O=()=>(r[4]+=2,Q(r[4]-2,1)),
st=()=>{var o=F(),w=o&1,a,b,v,p=o>>3;
if(o<64&(o&7)<6)(o&7)>3?(v=A(p,U(0,w),w?H():F(),w),p<7&&V(0,v,w)):(N(),a=o&2?U(G,w):L(w),b=o&2?L(w):U(G,w),v=A(p,a,b,w),p<7&&(o&2?V(G,v,w):T(v,w)));
else if(o>63&o<96){p=o&7;if(o<80){a=C;r[p]=A(o<72?0:5,r[p],1,1);C=a}else o<88?B(r[p]):r[p]=O()}
else if(o==107){N();a=Y(L(1));r[G]=a*X(F())}
else if(o>111&o<128){a=X(F());J(o&15)&&(I+=a)}
else if(o>127&o<132){N();a=L(w);b=o==129?H():F();v=A(G,a,b&(w?65535:255),w);G<7&&T(v,w)}
else if(o==132|o==133){N();A(4,L(w),U(G,w),w)}
else if(o>135&o<140){N();o&2?V(G,L(w),w):T(U(G,w),w)}
else if(o==142)N();
else if(o==153)r[2]=r[0]&32768?65535:0;
else if(o==170)m[r[7]++]=r[0];
else if(o==172)r[0]=r[0]&65280|m[r[6]++];
else if(o>175&o<184)V(o&7,F(),0);
else if(o>183&o<192)r[o&7]=H();
else if(o==192){N();a=L(0);b=F();T(a<<b,0)}
else if(o==195)I=O();
else if(o==205)ii(F());
else if(o==226){a=X(F());--r[1]&&(I+=a)}
else if(o==232){a=H();B(I);I+=a}
else if(o==233){a=H();I+=a}
else if(o==235){a=X(F());I+=a}
else if(o>245&o<248){N();a=L(w);if(G<2)A(4,a,w?H():F(),w);else if(G==3)T(A(5,0,a,w),w);else if(G>5&w){b=G<7?a:Y(a);x=G<7?(r[2]<<16|r[0])>>>0:r[2]<<16|r[0];b&&(r[0]=x/b,r[2]=x%b)}}
else if(o>253){N();a=L(w);if(G<2){b=C;T(A(G?5:0,a,1,w),w);C=b}else if(G==2){B(I);I=a}}
else if(o==15){o=F();if(o>127&o<144){a=Y(H());J(o&15)&&(I+=a)}else if(o==175){N();r[G]=Y(r[G])*Y(L(1))}}},
ii=n=>{var h=r[0]>>8,l=r[0]&255,a=((r[1]&63)-1)*512,b=l*512;
if(n==16)h==14?s=l==8?s.slice(0,-1):l==13?s:s+String.fromCharCode(l):h||(s='');
else if(n==22){if(h)Z=0;else{if(!K.length){W=1;I-=2;return}r[0]=K.shift()}}
else if(n==19){h==2?m.copyWithin(r[3],a+8192,a+8192+b):m.copyWithin(a+8192,r[3],r[3]+b);C=0;r[0]=l}
else if(n==20)r[0]=l},
run=()=>{W=0;for(y=0;y<3e5&!W;y++)st();p.textContent=s+'_';p.scrollTop=1e9};
