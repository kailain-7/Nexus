package min.browser;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.DialogInterface;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;

public class M extends Activity implements TextView.OnEditorActionListener, DownloadListener, DialogInterface.OnClickListener, Runnable {
    private WebView web;
    private int sc;
    private WebView mw;
    private WebView ww;
    private final android.os.Handler hd = new android.os.Handler();
    private Runnable ar;
    private boolean nn = true;
    private String tl;
    private boolean ab, lo;
    private static final String RD = ".*/\\d{1,2}/[0-9a-f]{32}(\\?.*)?";
    private final java.util.concurrent.ConcurrentHashMap<String, Boolean> wl = new java.util.concurrent.ConcurrentHashMap<String, Boolean>();
    private final java.util.concurrent.ConcurrentHashMap<String, Boolean> bl = new java.util.concurrent.ConcurrentHashMap<String, Boolean>();

    private final java.util.concurrent.ConcurrentHashMap<String, String> cs = new java.util.concurrent.ConcurrentHashMap<String, String>();
    private final java.util.concurrent.ConcurrentHashMap<String, java.util.List<String>> ph = new java.util.concurrent.ConcurrentHashMap<String, java.util.List<String>>();
    private final StringBuffer gs = new StringBuffer();
    private String pg = "";

    private void ld() {
        new Thread() {
            public void run() {
                for (String u : new String[]{"https://easylist.to/easylist/easylist.txt", "https://easylist.to/easylist/easyprivacy.txt", "https://pgl.yoyo.org/adservers/serverlist.php?hostformat=nohtml&showintro=0&mimetype=plaintext"})
                    try {
                        java.io.BufferedReader r = new java.io.BufferedReader(new java.io.InputStreamReader(new java.net.URL(u).openStream()));
                        for (String l = r.readLine(); l != null; l = r.readLine()) pl(l.trim());
                        r.close();
                    } catch (Exception e) {
                    }
                lo = !bl.isEmpty();
                sm = lo ? "ready" : "list failed";
                runOnUiThread(M.this);
            }
        }.start();
    }

    private void pl(String l) {
        if (l.length() < 3 || l.charAt(0) == '!' || l.charAt(0) == '[' || l.contains("#@#") || l.contains("#?#") || l.contains("#$#") || l.contains("#%#")) return;
        int i = l.indexOf("##");
        if (i >= 0) {
            String x = l.substring(i + 2);
            if (x.startsWith("+js") || x.contains(":-abp") || x.contains(":has-text") || x.contains(":xpath") || x.contains(":style(") || x.contains(":remove(")) return;
            if (i == 0) {
                if (gs.length() < 60000) gs.append(x).append('\n');
            } else for (String d : l.substring(0, i).split(","))
                if (d.length() > 0 && d.charAt(0) != '~') {
                    String o = cs.get(d);
                    cs.put(d, o == null ? x : o + "\n" + x);
                }
            return;
        }
        boolean ex = l.startsWith("@@"), t = false;
        if (ex) l = l.substring(2);
        int d = l.lastIndexOf('$');
        if (d >= 0 && l.substring(d + 1).matches("[a-z0-9,=_.|~-]+")) {
            String o = l.substring(d + 1);
            if (o.contains("domain=") || o.contains("~") || o.contains("popup") || o.contains("document") || o.contains("csp") || o.contains("redirect") || o.contains("param") || o.contains("rewrite") || o.contains("replace") || o.contains("badfilter") || o.contains("header") || o.contains("denyallow")) return;
            t = o.contains("third-party") || o.contains("3p");
            l = l.substring(0, d);
        }
        String h, rest = "";
        if (l.startsWith("||")) {
            l = l.substring(2);
            int e = 0;
            while (e < l.length() && "^/:*?|".indexOf(l.charAt(e)) < 0) e++;
            h = l.substring(0, e);
            rest = l.substring(e);
        } else h = l;
        if (!h.matches("[a-z0-9.-]+\\.[a-z]+")) return;
        if (rest.length() < 2 || rest.charAt(0) == '^' && rest.length() < 3) {
            if (ex) wl.put(h, true);
            else bl.put(h, t);
        } else if (!ex) {
            String f = "";
            for (String c : rest.split("[*^|]")) if (c.length() > f.length()) f = c;
            if (f.length() < 4) return;
            java.util.List<String> p = ph.get(h);
            if (p == null) ph.put(h, p = new java.util.concurrent.CopyOnWriteArrayList<String>());
            p.add((t ? "1" : "0") + f);
        }
    }

    private String rg(String h) {
        int i = h.lastIndexOf('.');
        i = i > 0 ? h.lastIndexOf('.', i - 1) : -1;
        return h.substring(i + 1);
    }

    private boolean blk(String u, String h) {
        for (String d = h; d.indexOf('.') > 0; d = d.substring(d.indexOf('.') + 1))
            if (wl.containsKey(d)) return false;
        if (AD.matcher(h).find()) return true;
        boolean t = !rg(h).equals(rg(pg));
        for (String d = h; d.indexOf('.') > 0; d = d.substring(d.indexOf('.') + 1)) {
            Boolean b = bl.get(d);
            if (b != null && (!b || t)) return true;
            java.util.List<String> p = ph.get(d);
            if (p != null) for (String f : p) if ((f.charAt(0) == '0' || t) && u.contains(f.substring(1))) return true;
        }
        return false;
    }

    private static final java.util.regex.Pattern AD = java.util.regex.Pattern.compile("doubleclick|googlesyndication|googleadservices|googletagservices|googletagmanager|google-analytics|adservice\\.|2mdn|pagead|adnxs|adsrvr|adform|adroll|criteo|taboola|outbrain|revcontent|mgid|zemanta|pubmatic|rubiconproject|openx|indexww|casalemedia|sovrn|lijit|smartadserver|teads|sharethrough|triplelift|33across|yieldmo|spotx|springserve|stickyadstv|fwmrm|advertising\\.com|adcolony|applovin|unityads|vungle|chartboost|inmobi|mopub|admob|startapp|ironsrc|tapjoy|fyber|smaato|mobfox|pangle|byteoversea|ads-twitter|analytics\\.|snap\\.licdn|adsafeprotected|moatads|doubleverify|iasds|serving-sys|flashtalking|mediamath|bluekai|demdex|krxd|exelator|rlcdn|agkn|tapad|bidswitch|rtbhouse|undertone|conversant|contextweb|gumgum|media\\.net|mediavine|adthrive|ezoic|carbonads|buysellads|infolinks|propeller|popads|popcash|adsterra|exoclick|juicyads|trafficjunky|clickadu|hilltopads|richpush|adcash|adskeeper|plista|nativo|zergnet|scorecardresearch|quantserve|quantcast|comscore|chartbeat|hotjar|fullstory|mouseflow|crazyegg|optimizely|newrelic|nr-data|mixpanel|amplitude|appsflyer|kochava|clarity\\.ms|mc\\.yandex|an\\.yandex|facebook\\.net|tr\\.snapchat|telemetry\\.|tracking\\.|pixel\\.|beacon\\.|(^|[.-])ads?\\d*[.-]"), PP = java.util.regex.Pattern.compile("/pagead/|/adserver|/adframe|/ads?/|/ads?\\.|[/_-]ads?\\.js|adsbygoogle|/advert");
    private static final String B = "(?i).*(hentai|porn|xxx|nsfw|futanari|femdom|naked|nude|onlyfans|fetish|bdsm|milf|erotic|incest|gangbang|blowjob|handjob|cumshot|creampie|bukkake|orgy|threesome|topless|upskirt|lewd|ecchi|dildo|stripchat|chaturbate|bongacams|livejasmin|camgirl|camwhore|strip(per|tease)|sex(y|cam|chat|tube|story|ting|video)|adult(video|cam|chat|toy|content)|xvideos|xnxx|xhamster|redtube|spankbang|brazzers|eporner|erome|fapello|rule34|gelbooru|fakku|hanime|spicychat|crushon|janitorai|candy\\.ai|chub\\.ai|dreamgf|character\\.?ai|muah\\.ai|kupid\\.ai|promptchan|girlfriend\\.?ai|masturbat|ejaculat|orgasm|pornstar|camsex|bondage|swinger|voyeur|hotwife|cuckold|shemale|ladyboy|playboy|doujin|undress|deepnude|nudify|clothoff|deepthroat|footjob|rimjob|gloryhole|cumslut|titfuck|bareback|ai[-_+ ]?girlfriend|\\b(dicks?|cocks?|penis(es)?|vagina|pussy|pussies|boobs?|tits|titty|titties|anal|cum|cumming|ass|asses|clit|nipples?|pubic|genitals?|vulva|horny|slut|slutty|whore|sex|kink|kinky|nudist|anus|boner|erection|squirt|squirting|testicles?)\\b).*";
    private android.media.MediaPlayer mp;
    private final ArrayList<WebView> tabs = new ArrayList<WebView>();
    private LinearLayout root;
    private EditText bar;
    private static boolean started;
    private boolean full;
    private boolean hid;
    private boolean was;
    private long rx;
    private boolean desk;
    private JsResult js;
    private String iu, sm;

    public void run() {
        say(sm);
    }
    private View vid;
    private WebChromeClient.CustomViewCallback back;
    private android.webkit.ValueCallback<Uri[]> fc;

    @Override
    protected void onActivityResult(int r, int c, Intent d) {
        if (fc != null) fc.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(c, d));
        fc = null;
    }

    private final WebChromeClient chrome = new WebChromeClient() {
        @Override
        public boolean onShowFileChooser(WebView w, android.webkit.ValueCallback<Uri[]> cb, FileChooserParams p) {
            if (fc != null) fc.onReceiveValue(null);
            fc = cb;
            try {
                startActivityForResult(p.createIntent(), 1);
            } catch (Exception e) {
                fc = null;
                return false;
            }
            return true;
        }

        @Override
        public void onShowCustomView(View v, CustomViewCallback c) {
            vid = v;
            back = c;
            root.setVisibility(View.GONE);
            ((android.widget.FrameLayout) getWindow().getDecorView()).addView(v);
            was = full;
            full = true;
            bars();
        }

        @Override
        public void onHideCustomView() {
            exitVideo();
        }

        @Override
        public boolean onJsAlert(WebView v, String url, String m, JsResult r) {
            return ask(m, r, false);
        }

        @Override
        public boolean onJsConfirm(WebView v, String url, String m, JsResult r) {
            return ask(m, r, true);
        }
    };

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (!started) W.clean(this);
        started = true;
        rx = android.net.TrafficStats.getUidRxBytes(android.os.Process.myUid());

        bar = new EditText(this);
        bar.setInputType(0x11);
        bar.setImeOptions(EditorInfo.IME_ACTION_GO);
        bar.setOnEditorActionListener(this);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(0xFF000000);
        root.addView(bar, -1, -2);
        setContentView(root);
        newTab();
        registerReceiver(new BroadcastReceiver() {
            public void onReceive(Context c, Intent i) {
                mw.evaluateJavascript("m=_m;m.paused?m.play():m.pause()", null);
            }
        }, new IntentFilter("n"));
        CookieManager.getInstance().setCookie("https://search.brave.com", "safesearch=strict");
        command("/0");
        open(getIntent());
    }

    public boolean onEditorAction(TextView v, int id, KeyEvent e) {
        if (e != null && e.getAction() != KeyEvent.ACTION_DOWN) return true;
        String u = v.getText().toString().trim();
        if (u.length() == 0) return true;
        if (u.startsWith("/")) {
            command(u);
            if (!u.equalsIgnoreCase("/t")) hideKeys();
            return true;
        }
        if (!u.startsWith("http://") && !u.startsWith("https://")) {
            boolean site = u.indexOf(' ') < 0 && (u.indexOf('.') > 0 || u.indexOf(':') > 0);
            u = site ? "https://" + u : "https://search.brave.com/search?q=" + Uri.encode(u);
        }
        web.loadUrl(u);
        hideKeys();
        if (hid) bar.setVisibility(View.GONE);
        return true;
    }

    public void onDownloadStart(String url, String agent, String disposition, String type, long size) {
        download(url, agent, disposition, type);
    }

    public void onClick(DialogInterface d, int w) {
        if (js == null) {
            if (w == 1) download(iu, web.getSettings().getUserAgentString(), null, null);
            else web.loadUrl(w == 0 ? iu : w == 2 ? "https://yandex.com/images/search?rpt=imageview&url=" + Uri.encode(iu) : "https://lens.google.com/uploadbyurl?url=" + Uri.encode(iu));
        } else {
            if (w == -1) js.confirm();
            else js.cancel();
            js = null;
        }
    }

    private boolean ask(String m, JsResult r, boolean two) {
        js = r;
        AlertDialog.Builder b = new AlertDialog.Builder(this).setMessage(m).setCancelable(false).setPositiveButton("OK", this);
        if (two) b.setNegativeButton("Cancel", this);
        b.show();
        return true;
    }

    private void newTab() {
        final WebView web = new WebView(this) {
            protected void onWindowVisibilityChanged(int v) {
                if (v != View.GONE) super.onWindowVisibilityChanged(View.VISIBLE);
            }
        };
        WebSettings st = web.getSettings();
        st.setJavaScriptEnabled(true);
        st.setMixedContentMode(2);
        st.setMediaPlaybackRequiresUserGesture(false);
        st.setDomStorageEnabled(true);
        st.setAllowFileAccess(true);
        st.setBuiltInZoomControls(true);
        st.setDisplayZoomControls(false);
        st.setUseWideViewPort(true);
        st.setLoadWithOverviewMode(true);
        web.setBackgroundColor(0xFF000000);
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                st.getClass().getMethod("setForceDark", int.class).invoke(st, 2);
            } catch (Exception ignored) {
            }
        }
        if (desk) ua(web);
        web.setWebChromeClient(chrome);
        web.setOnLongClickListener(new View.OnLongClickListener() {
            public boolean onLongClick(View v) {
                WebView.HitTestResult h = web.getHitTestResult();
                if (h.getType() != 5 && h.getType() != 8) return false;
                iu = h.getExtra();
                new AlertDialog.Builder(M.this, 4).setItems(new String[]{"Open", "Download", "Yandex", "Lens"}, M.this).show();
                return true;
            }
        });
        web.addJavascriptInterface(new Object() {
            @JavascriptInterface public void m(String t, boolean p) {
                mw = web;
                {
                    if (nn) nt(t, p, false);
                }
            }

            @JavascriptInterface public void t(final int i, final String s, final String l) {
                if (tl == null) return;
                new Thread() {
                    public void run() {
                        String r = "";
                        try {
                            java.net.URLConnection c = new java.net.URL("https://translate.googleapis.com/translate_a/single?client=gtx&dt=t&sl=auto&tl=" + l + "&q=" + Uri.encode(s)).openConnection();
                            c.setRequestProperty("User-Agent", "Mozilla/5.0");
                            r = new java.util.Scanner(c.getInputStream()).useDelimiter("\\A").next();
                        } catch (Exception e) {
                        }
                        final String j = org.json.JSONObject.quote(r);
                        runOnUiThread(new Runnable() {
                            public void run() {
                                web.evaluateJavascript("R(" + i + "," + j + ")", null);
                            }
                        });
                    }
                }.start();
            }
            @JavascriptInterface public void x() {
                runOnUiThread(new Runnable() {
                    public void run() {
                        close();
                    }
                });
            }
        }, "N");
        web.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageStarted(WebView v, String url, android.graphics.Bitmap b) {
                pg = String.valueOf(Uri.parse(url).getHost());
                if (ab && (blk(url, pg) || url.matches(RD))) v.stopLoading();
                if (url.matches(".*(google\\.|bing\\.com|duckduckgo\\.com).*[?&]q=.*")) {
                    String f = url.contains("google.") ? "safe=active" : url.contains("bing.") ? "adlt=strict" : "kp=1";
                    if (!url.contains(f) && sc++ < 20) {
                        v.stopLoading();
                        v.loadUrl(url + "&" + f);
                    }
                }
                if (url.matches(B)) {
                    v.stopLoading();
                    v.loadDataWithBaseURL(null, "<body bgcolor=0><img width=100% src=https://i.pinimg.com/originals/49/f7/30/49f730a269574a6fa46774a428817620.jpg>", "text/html", "utf-8", null);
                }
            }

            @Override
            public void onPageFinished(WebView v, String url) {
                wide(v);
                if (ab) {
                    StringBuilder x = new StringBuilder("ins.adsbygoogle\n[id^=google_ads]\n[id^=div-gpt-ad]\n.ad-slot\n.adsbox\n.advert\n[class*=\"ad-banner\"]\n[id*=banner-ad]\niframe[src*=doubleclick]\niframe[src*=googlesyndication]\n[id^=ad_]\n[id^=ads-]\n[class^=ad-]\n[class*=\" ad-\"]\n[class*=adsbygoogle]\n[data-ad-slot]\n[id*=taboola]\n[id*=outbrain]\n[aria-label=Advertisement]\n.google-auto-placed\n.sponsored-ad\n").append(gs);
                    for (String d = pg; d.indexOf('.') > 0; d = d.substring(d.indexOf('.') + 1)) {
                        String o = cs.get(d);
                        if (o != null) x.append('\n').append(o);
                    }
                    v.evaluateJavascript("(function(){var d=document.getElementById('_c')||document.createElement('style');d.id='_c';d.textContent=" + org.json.JSONObject.quote(x.toString()) + ".split('\\n').filter(function(s){return s&&CSS.supports('selector('+s+')')}).join(',')+'{display:none!important}';document.head.appendChild(d)})();if(!window._ad){_ad=1;open=function(){return null};setInterval(function(){var W=innerWidth,H=innerHeight;document.querySelectorAll('body>a,body>div,body>span,body>iframe').forEach(function(e){var r=e.getBoundingClientRect(),c=getComputedStyle(e);r.width>W*.8&&r.height>H*.8&&(c.position=='fixed'||c.position=='absolute')&&c.zIndex>999&&(e.tagName=='A'||e.tagName=='IFRAME'||!e.textContent.trim())&&!e.querySelector('video,audio,canvas')&&e.remove()})},1000);if(/youtube\\.com$/.test(location.host))setInterval(function(){var v=document.querySelector('.ad-showing video'),b=document.querySelector('.ytp-skip-ad-button,.ytp-ad-skip-button,.ytp-ad-skip-button-modern');b&&b.click();v&&isFinite(v.duration)&&(v.currentTime=v.duration)},500)}", null);
                }
                v.evaluateJavascript("if(!window._mn){_mn=1;Object.defineProperty(document,'hidden',{get:function(){return false}});Object.defineProperty(document,'visibilityState',{get:function(){return 'visible'}});addEventListener('visibilitychange',function(e){e.stopImmediatePropagation()},true);['play','pause','ended'].forEach(function(t){document.addEventListener(t,function(e){_m=e.target;N.m(document.title,!_m.paused&&!_m.ended)},true)})}", null);
                if (tl != null) v.evaluateJavascript("(function(){if(window._nx)return;_nx=1;var cb={},k=0,u,L='" + tl + "';R=function(i,j){try{cb[i](JSON.parse(j)[0])}catch(e){}};function S(a){var i=k++,t=a.map(function(n){return n.data.replace(/\\s+/g,' ').trim()}).join('\\n');cb[i]=function(j){var l=[],c='';j.forEach(function(s){if(s[0]){c+=s[0];if(/\\n$/.test(s[1])){l.push(c.trim());c=''}}});c&&l.push(c.trim());if(l.length==a.length)a.forEach(function(n,x){var o=n.data;n.data=(/^\\s/.test(o)?' ':'')+l[x]+(/\\s$/.test(o)?' ':'')});else if(a.length>1){var h=a.length>>1;S(a.slice(0,h));S(a.slice(h))}};N.t(i,t,L)}function G(){var w=document.createTreeWalker(document.body,4),n,a=[],b=0;while(n=w.nextNode()){if(n.tr||!/\\S/.test(n.data)||/^(SCRIPT|STYLE|NOSCRIPT|TEXTAREA)$/.test(n.parentNode.tagName))continue;n.tr=1;a.push(n);b+=n.data.length;if(b>900){S(a);a=[];b=0}}document.querySelectorAll('[placeholder],[title]').forEach(function(e){var k=e.placeholder?'placeholder':'title';if(!e._t&&e.getAttribute(k)){e._t=1;a.push({get data(){return e.getAttribute(k)},set data(v){e.setAttribute(k,v)}})}});a[0]&&S(a)}G();new MutationObserver(function(){clearTimeout(u);u=setTimeout(G,800)}).observe(document.body,{childList:true,subtree:true})})()", null);
            }

            @Override
            public android.webkit.WebResourceResponse shouldInterceptRequest(WebView v, android.webkit.WebResourceRequest r) {
                String h = r.getUrl().getHost();
                if (ab && h != null && !r.isForMainFrame() && (blk(r.getUrl().toString(), h) || PP.matcher(String.valueOf(r.getUrl().getPath())).find())) return new android.webkit.WebResourceResponse("text/plain", "utf-8", new java.io.ByteArrayInputStream(new byte[0]));
                return null;
            }

            @Override
            public void onPageCommitVisible(WebView v, String url) {
                wide(v);
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView v, String url) {
                String h = Uri.parse(url).getHost();
                if (ab && (!url.startsWith("http") || h != null && blk(url, h) || url.matches(RD))) return true;
                if (url.startsWith("http")) return false;
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
                } catch (Exception ignored) {
                }
                return true;
            }

            @Override
            public void doUpdateVisitedHistory(WebView v, String url, boolean reload) {
                if (v == M.this.web && !bar.hasFocus()) bar.setText(url);
            }
        });

        web.setDownloadListener(this);
        tabs.add(web);
        show(web);
    }

    private void ua(WebView w) {
        WebSettings st = w.getSettings();
        st.setUserAgentString(null);
        if (desk) st.setUserAgentString(st.getUserAgentString().replaceFirst("\\(.*?\\)", "(X11; Linux x86_64)").replace(" Mobile", "").replace("Version/4.0 ", ""));
    }

    private void wide(WebView v) {
        if (desk) v.evaluateJavascript("var m=document.querySelector('meta[name=viewport]')||document.head.appendChild(document.createElement('meta'));m.name='viewport';m.content='width=1024'", null);
    }

    private void hideKeys() {
        ((InputMethodManager) getSystemService(INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(bar.getWindowToken(), 0);
    }

    private void exitVideo() {
        if (vid == null) return;
        ((android.widget.FrameLayout) getWindow().getDecorView()).removeView(vid);
        vid = null;
        root.setVisibility(View.VISIBLE);
        back.onCustomViewHidden();
        full = was;
        bars();
    }

    private void lain(final boolean out) {
        hd.removeCallbacks(ar);
        if (ww == null || !tabs.contains(ww) || (!out && (web == ww || web == null))) return;
        ar = new Runnable() {
            public void run() {
                String n = "you";
                try {
                    String[] h = Uri.parse(web.getUrl()).getHost().split("\\.");
                    n = h[Math.max(0, h.length - 2)];
                } catch (Exception e) {
                }
                String m = out ? "where are you?" : "i can feel you through the wire, " + n + "?";
                ww.evaluateJavascript("Y('" + m + "')", null);
                if (!out) say(m);
                if (nn) nt(m, false, true);
            }
        };
        hd.postDelayed(ar, 3600000);
    }

    protected void onStop() {
        super.onStop();
        lain(true);
    }

    protected void onStart() {
        super.onStart();
        hd.removeCallbacks(ar);
    }

    private void show(WebView w) {
        if (web != null) root.removeView(web);
        web = w;
        lain(false);
        root.addView(w, new LinearLayout.LayoutParams(-1, 0, 1));
        bar.setText(w.getUrl());
    }

    private void closeTab() {
        int i = tabs.indexOf(web);
        root.removeView(web);
        web.destroy();
        tabs.remove(i);
        web = null;
        show(tabs.get(Math.max(0, i - 1)));
    }

    private void command(String raw) {
        String c = raw.toLowerCase();
        String q = raw.length() > 3 ? raw.substring(3) : "";
        if (c.startsWith("/w ") || c.startsWith("/y ")) web.loadUrl((c.charAt(1) == 'w' ? "https://en.m.wikipedia.org/?search=" : "https://m.youtube.com/results?q=") + Uri.encode(q));
        else if (c.equals("/ad")) {
            ab = !ab;
            if (ab && !lo) {
                lo = true;
                ld();
            }
            say(ab ? (bl.isEmpty() ? "loading" : "ready") : "ads allowed");
            web.reload();
        } else if (c.equals("/data")) say((android.net.TrafficStats.getUidRxBytes(android.os.Process.myUid()) - rx) / 104857 / 10.0 + " MB");
        else if (c.equals("/f")) web.goForward();
        else if (c.equals("/t")) {
            newTab();
            bar.requestFocus();
        } else if (c.equals("/x")) {
            if (tabs.size() > 1) closeTab();
            else close();
        } else if (c.equals("/navi")) web.loadDataWithBaseURL(null, "<meta name=viewport content=width=300><body bgcolor=0 text=#4fe><pre id=p style='font:3.4vw monospace;height:90vh;overflow:auto'></pre><input id=i type=password><script>fetch('data:;base64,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').then(r=>new Response(r.body.pipeThrough(new DecompressionStream('deflate'))).arrayBuffer()).then($=>{$=new Uint8Array($);n=$.indexOf(0);eval(String.fromCharCode(...$.slice(0,n)))})</script>", "text/html", "utf-8", null);
        else if (c.equals("/0")) web.loadDataWithBaseURL(null, "<body bgcolor=0 text=#fff><pre id=p style=\"font-size:2.8vw;line-height:1;width:max-content;margin:12vh auto 0\"></pre><script>new Response(new Blob([Uint8Array.from(atob('eNq9Vs1uwjAMvuep6YZIqx16Be2wpJngNjgwCmKi7+InWZykqdO4wECaZFXESfz557MDqBlEMRvQEvQWVIFL/QV6gUv9kiml+y3DRV3jrv3i9ZZ8t0Fvv83J/e41eiGAYqN1K1WACUtWWaVKusxv+W9JT4oR8t/FfII5gFk/bUidQXWgPp421FinUMTtQ2ONArN34XScYJhg5qBHGbgChhYv4b7lSoDZJ3Zd1KDee3F5SIDXAbLZ9ZrW+yGyCIhpNFo5JzjlpFToAcWOyiZxSDCo2gK8keh/iL64u4QlQdoQ/YrzwOwIRhrZkK4MHll7IVG2faDEibjrC0e3hgxZ3vsoLTw2d86AmIOa14+lTWM48vqwe4p5EsRfyR2d2OWd8Dlj/eg44yru2qIsB5f1PDs6FdCSVLcjNX29K52BiH1NVS3yUmHPsCkxkuuC2JBZv5gjT6wwP2KjFWKCNS0SUOdxt2MXbw+VPkNNqsehEuFxw+OVaR8fhtk76oXcD28kAa5D9PmAaXyLzcUQohUluQzTDK3S2UcoQttV5eNk5UyR2aP6Gin52ItSMoQnVX/0mZo2+p8WcTR+83xrrllkGjqwrs3/xsym2e8IZsgcHr0cdIbgmZR+4fDtGnhGkQdV+4e2mDi8xJOxPfCipXj1C5vNAVY='),c=>c.charCodeAt())]).stream().pipeThrough(new DecompressionStream('deflate'))).text().then(t=>p.textContent=t)</script>", "text/html", "utf-8", null);
        else if (c.matches("/[1-9]")) {
            int i = c.charAt(1) - '1';
            if (i < tabs.size()) show(tabs.get(i));
        }
        else if (c.equals("/d")) {
            desk = !desk;
            ua(web);
            web.reload();
            say("Desk " + desk);
        }
        else if (c.equals("/pdf")) ((android.print.PrintManager) getSystemService(PRINT_SERVICE)).print("page", web.createPrintDocumentAdapter("page"), null);
        else if (c.equals("/reload")) web.reload();
        else if (c.equals("/h")) {
            hid = true;
            bar.setVisibility(View.GONE);
        }
        else if (c.equals("/full")) {
            full = !full;
            bars();
        }
        else if (c.equals("/lain")) {
            say("Present day.\nHAHAHAHA\nLain remembers.");
            web.getSettings().setMediaPlaybackRequiresUserGesture(false);
            web.evaluateJavascript("a=new AudioContext;for(f of[150,157]){o=a.createOscillator();o.frequency.value=f;o.connect(a.destination);o.start()}document.body.animate([{},{transform:'translate(9px,-4px) skew(6deg)',filter:'hue-rotate(90deg)'},{transform:'translate(-9px,3px)'},{}],{duration:500,iterations:40})", null);
        }
        else if (c.startsWith("/tr")) {
            tl = q.trim().equals("off") ? null : q.trim().isEmpty() ? "ar" : Uri.encode(q.trim());
            web.reload();
            say(tl == null ? "Translate off" : "Translate " + tl);
        }
        else if (c.equals("/wired")) {
            ww = web;
            web.loadDataWithBaseURL("https://text.pollinations.ai/", "<meta name=viewport content=width=device-width><body bgcolor=0 text=#4fe style='margin:0;font:15px monospace'>\n<div id=l style=height:88vh;overflow:auto></div><form id=f><input id=i autocomplete=off style='width:100%;background:0;color:#f9a'></form><script>\nvar B=N,H='',n=0,e,G,g,Q,b,F,S='You are Lain, shy, eerie. Reply in 1-2 short lowercase sentences.',\nR='$ ssh lain@10.0.0.7\\nPermission denied (publickey,password).\\n$ nmap -sV -p22 10.0.0.7\\n22/tcp open ssh OpenSSH 7.4p1\\n$ hydra -l lain -P rockyou.txt ssh://10.0.0.7\\n[22][ssh] host: 10.0.0.7 login: lain password: ********\\n[+] CVE-2016-5195 race won, /etc/passwd overwritten\\nsshd[2211]: Failed password for lain from 10.0.0.9 port 41022 ssh2\\nsshd[2211]: segfault at 0 ip 00007f3a9c rsp 00007ffd error 4 in login[400000+9000]\\nBUG: unable to handle kernel NULL pointer dereference at 0000000000000008\\nIP: [<ffffffff81571a37>] sock_sendmsg+0x27/0x90\\nOops: 0000 [#1] SMP\\nCall Trace:\\n [<ffffffff815728f0>] sys_sendto+0x13f/0x190\\n [<ffffffff81003b6a>] do_syscall_64+0x5a/0x120\\nKernel panic - not syncing: Fatal exception\\n---[ end trace 4a4e5e9c8a1b7f10 ]---\\nlain@10.0.0.7\\x27s password:',\nHu=0,Hs=()=>{Hu&&Hu.close();Hu=0},Hm=()=>{Hs();var a=Hu=new AudioContext,g=a.createGain(),f=a.createBiquadFilter(),l=a.createOscillator(),d=a.createGain();[55,55.8,110.4].map(q=>{var o=a.createOscillator();o.type='triangle';o.frequency.value=q;o.connect(f);o.start()});f.type='lowpass';f.frequency.value=300;f.connect(g);g.gain.value=.5;l.frequency.value=.12;d.gain.value=.25;l.connect(d);d.connect(g.gain);l.start();g.connect(a.destination);a.resume()},T=0,O=t=>t.split(String.fromCharCode(10)).forEach(s=>{T=Math.max(T,Date.now())+100+Math.random()*300;setTimeout(()=>P(s),T-Date.now())}),\nJ=t=>t.split('@@').join(String.fromCharCode(10)),\nI={3:'# systemctl stop sshd',6:'# usermod -u 31337 lain',9:'sshd: Received signal 15; terminating.'},\nL='Desktop Documents Downloads Music Videos .ssh root'.split(' '),\nU=q=>{var a=q.trim().split(/\\s+/),c=a[0],x=(a[1]||'').replace(/\\/$/,''),d=G.d,f=d>1?['hum.wav']:['img_0001.jpg','img_0002.jpg','img_0003.jpg','img_0004.jpg','img_0005.jpg','img_0006.jpg'];\nif(++G.c>10){O('Connection to 10.0.0.7 closed by remote host.');Hs();T=Math.max(T,Date.now())+1500;setTimeout(()=>B.x(),T-Date.now());G=0}\nelse if(I[G.c]&&O(I[G.c]),c=='exit'){G=0;Hs();O('logout')}\nelse if(c=='clear')l.innerHTML='';\nelse if(c=='pwd')O('/home/lain'+(d?d>1?'/sound':'/album':''));\nelse if(c=='ls')O((x[0]=='-'&&x.indexOf('a')>0?'.  ..  '+(d?'':'.bash_history  '):'')+(d?f.join('  '):'album  sound  '+L.join('  ')));\nelse if(c=='cd')if(!x||x=='~'||x=='..')G.d=0;else if(!d&&(x=='album'||x=='sound'))G.d=x=='sound'?2:1;else O('bash: cd: '+x+': '+(!d&&L.indexOf(x)>=0?'Permission denied':'No such file or directory'));\nelse if(c=='whoami')O('lain');\nelse if(c=='id')O(G.c>2?'uid='+(Math.random()*65e3|0)+'(?) gid=0(root)':'uid=1000(lain) gid=1000(lain) groups=1000(lain)');\nelse if(c=='uname')O('Linux copland 5.4.0-lain #1 SMP x86_64 GNU/Linux');\nelse if(c=='cat'||c=='open'||c=='feh'){if(!d&&x=='.bash_history')O(J('ls@@cd album@@curl ipinfo.io@@exit'));else if(!d||f.indexOf(x)<0)O(c+': '+x+': No such file or directory');else if(x==f[3]){var m=new Image;m.width=300;m.style.pointerEvents='none';m.src='https://i.pinimg.com/originals/1e/90/5d/1e905d7207cdf0715f4392b341df45ba.jpg';T=Math.max(T,Date.now())+300;setTimeout(()=>l.appendChild(m),T-Date.now())}else{var t='';while(t.length<200)t+=String.fromCharCode(33+Math.random()*93|0);O(t+(d>1?'':'\\n'+x+': Premature end of JPEG file, corrupt data'))}}\nelse if(c=='curl'){var z=a[a.length-1];if(/ipinfo\\.io/.test(z)){var y='0'+String.fromCharCode(176)+'00'+String.fromCharCode(39)+'00.0\"';O(/\\/loc$/.test(z)?'0.0000,0.0000':`{\\n  \"ip\": \"10.0.0.7\",\\n  \"hostname\": \"wired\",\\n  \"city\": \"Null Island\",\\n  \"loc\": \"0.0000,0.0000\",\\n  \"dms\": \"${y}N ${y}E\"\\n}`)}else O('curl: (6) Could not resolve host: '+z)}\nelse if(c=='aplay'||c=='play'||c=='mpv'||c=='./hum.wav'){if(d>1&&(x=='hum.wav'||c[0]=='.')){Hm();O('Playing WAVE hum.wav : Signed 16 bit Little Endian, Rate 44100 Hz, Mono')}else O(c+': '+x+': No such file or directory')}else if(c=='killall'||c=='pkill')Hs();else if(c=='help')O('ls cd pwd cat aplay killall whoami id uname curl clear exit');\nelse O('bash: '+c+': command not found')},\nP=t=>{var d=document.createElement('div');d.style.whiteSpace='pre-wrap';d.textContent=t;l.appendChild(d);l.scrollTop=1e9;return d},\nY=t=>P('lain: '+t),\nA=q=>{if(n){P('...wait '+n+'s');i.value=q;return}n=40;e=setInterval(()=>{i.placeholder=--n?n+'s':'';n||clearInterval(e)},1e3);fetch('/'+encodeURIComponent(H+'User: '+q)+'?system='+encodeURIComponent(S)).then(r=>{if(!r.ok)throw 0;return r.text()}).then(t=>{Y(t);H=(H+'User: '+q+'\\nLain: '+t+'\\n').slice(-500)}).catch(()=>P('...busy'))},\nD=q=>{var d=P('lain: ...'),m=new Image;m.width=300;m.onload=()=>{d.textContent='lain:';d.appendChild(m);l.scrollTop=1e9};m.onerror=()=>d.textContent='...busy';m.src='https://image.pollinations.ai/prompt/'+encodeURIComponent(q||'lain anime')+'?safe=true&seed='+(Math.random()*1e9|0)},\nX=L=>{var s='';while(s.length<L)s+=Math.random()*10|0;return s},\nN=()=>{G.a=Math.random()*20|0;G.b=1+Math.random()*12|0;G.o=Math.random()<.5;P(G.a+(G.o?' + ':' x ')+G.b+' =')},\nK=()=>{b.innerHTML='';var a=[];g.board().forEach((r,i)=>r.forEach((p,j)=>{var d=document.createElement('div'),q='abcdefgh'[j]+(8-i);d.textContent=p?String.fromCharCode(9812+'kqrbnp'.indexOf(p.type)+(p.color=='w'?6:0)):'';d.style.cssText='font-size:8vw;height:11vw;line-height:11vw;text-align:center;background:'+(q==Q?'#a38':(i+j)%2?'#235':'#123');d.onclick=()=>V(q);a.push(d)}));a.reverse().map(d=>b.appendChild(d))},\nV=q=>{if(g.turn()!='b')return;var p=g.get(q);if(Q&&g.move({from:Q,to:q,promotion:'q'})){Q=0;K();E()}else{Q=p&&p.color=='b'?q:0;K()}},\nE=()=>{if(g.game_over())return Z();if(F){F.postMessage('position fen '+g.fen());F.postMessage('go movetime 2000');return}fetch('https://cdn.jsdelivr.net/npm/stockfish@10.0.2/src/stockfish.asm.js').then(r=>r.text()).then(t=>{F=new Worker(URL.createObjectURL(new Blob([t])));F.onmessage=e=>{var m=/^bestmove (\\S+)/.exec(e.data);m&&M({from:m[1].slice(0,2),to:m[1].slice(2,4),promotion:m[1][4]})};E()}).catch(()=>M(0))},\nM=r=>{r&&g.move({from:r.from,to:r.to,promotion:r.promotion||'q'})||g.move(g.moves()[Math.random()*g.moves().length|0]);K();g.game_over()&&Z()},\nZ=()=>{var w=g.in_checkmate()&&g.turn()=='w',m=new Image;Y(g.in_checkmate()?w?'you are cheating, i felt that through the wire':'you are lost':'draw');if(w){m.width=300;m.src='https://img.youtube.com/vi/lpv7Wv-sDAo/mqdefault.jpg';l.appendChild(m)}},\nW=()=>{g=new Chess;Q=0;b=document.createElement('div');b.style.cssText='display:grid;grid-template-columns:repeat(8,1fr)';l.appendChild(b);K();E()},\nC=q=>{var c=q.toLowerCase().trim();G&&G.t<3&&isNaN(c)&&(G=0);\nif(G){if(G.t>3)return U(q);var x=+c,a=0,b=0,k;if(G.t<2){if(x==(G.o?G.a+G.b:G.a*G.b))P('yes',G.s++);else if(P('no'),!--G.l){Y('score '+G.s);G=0;return}N()}else if(G.t<3){G.k++;if(x==G.n){Y('yes');G=0}else Y(x<G.n?'up':'down')}else{for(k=0;k<5;k++)c[k]==G.n[k]&&a++;if(a==5&&c.length==5){G={t:4,d:0,c:0};O(J('Welcome to Copland OS Enterprise (GNU/Linux 5.4.0-lain x86_64)@@Last login: Mon Dec 14 01:02:11 from 10.0.0.9'))}else O(J('your password is wrong, '+(5-a)+' unmatched numbers@@lain@10.0.0.7\\x27s password:'))}return}\nif(c=='help')P('draw clear math guess chess');\nelse if(c.slice(0,4)=='draw')D(q.slice(5));\nelse if(c=='clear')l.innerHTML='';\nelse if(c=='chess'){if(window.Chess)W();else{var s=document.createElement('script');s.src='https://cdn.jsdelivr.net/npm/chess.js@0.10.3/chess.min.js';s.onload=W;document.body.appendChild(s)}}\nelse if(c=='math'){G={t:1,s:0,l:3};N()}\nelse if(c=='guess'){G={t:2,k:0,n:1+Math.random()*99|0};P('?')}\nelse if(c.slice(0,3)=='ssh'){G={t:3,n:X(5)};O(R)}\nelse A(q)};\nf.onsubmit=()=>{if(Date.now()<T)return false;var q=i.value.trim();if(!q)return false;i.value='';P(G&&G.t==3?'*'.repeat(q.length):(G&&G.t>3?'lain@wired:'+(G.d?G.d>1?'~/sound':'~/album':'~')+'$ ':'> ')+q);C(q);return false}\n\n</script>", "text/html", "utf-8", null);
        }
        else if (c.startsWith("/song")) {
            final String t = raw.length() > 6 ? raw.substring(6) : "";
            if (mp != null) {
                mp.release();
                mp = null;
            }
            if (!t.equals("stop") && !t.matches(B)) new Thread() {
                public void run() {
                    try {
                        java.util.Scanner sc = new java.util.Scanner(new java.net.URL("https://itunes.apple.com/search?entity=song&limit=50&term=" + Uri.encode(t.isEmpty() ? "serial experiments lain" : t)).openStream()).useDelimiter("\\A");
                        org.json.JSONArray a = new org.json.JSONObject(sc.next()).getJSONArray("results");
                        ArrayList<org.json.JSONObject> l = new ArrayList<org.json.JSONObject>();
                        for (int i = 0; i < a.length(); i++) {
                            org.json.JSONObject o = a.getJSONObject(i);
                            if (o.has("previewUrl") && (!t.isEmpty() || (o.optString("trackName") + o.optString("collectionName")).matches("(?i).*(lain|duvet).*"))) l.add(o);
                        }
                        final org.json.JSONObject o = l.get((int) (Math.random() * l.size()));
                        sm = o.optString("trackName") + " - " + o.optString("artistName");
                        runOnUiThread(M.this);
                        android.media.MediaPlayer m = new android.media.MediaPlayer();
                        m.setDataSource(o.getString("previewUrl"));
                        m.prepare();
                        m.start();
                        mp = m;
                    } catch (Exception e) {
                        sm = "No song";
                        runOnUiThread(M.this);
                    }
                }
            }.start();
        }
        else if (c.startsWith("/n ")) nt(raw.substring(3), false, true);
        else if (c.equals("/n")) {
            nn = !nn;
            if (!nn) ((android.app.NotificationManager) getSystemService("notification")).cancel(1);
            say(nn ? "on" : "off");
        }
        else if (c.equals("/lock")) {
            boolean on = (getWindow().getAttributes().flags & 8192) == 0;
            if (on) getWindow().addFlags(8192);
            else getWindow().clearFlags(8192);
            say("Lock " + on);
        }
        else if (c.equals("/copy")) {
            ((android.content.ClipboardManager) getSystemService(CLIPBOARD_SERVICE)).setPrimaryClip(android.content.ClipData.newPlainText("url", web.getUrl()));
        }
        else if (c.equals("/help")) web.loadDataWithBaseURL(null, "<body bgcolor=0 text=#4fe><pre style=font-size:3.5vw>/t /1-9 /x /0 /f /d /data /w /y /h /full /copy /reload /pdf /lock /ad /wired /song /tr /n", "text/html", "utf-8", null);
    }

    private void download(String url, String agent, String disposition, String type) {
        try {
            String name = URLUtil.guessFileName(url, disposition, null);
            DownloadManager.Request r = new DownloadManager.Request(Uri.parse(url));
            r.setMimeType(type);
            r.addRequestHeader("User-Agent", agent);
            String cookie = CookieManager.getInstance().getCookie(url);
            if (cookie != null) r.addRequestHeader("Cookie", cookie);
            r.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
            r.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, name);
            ((DownloadManager) getSystemService(DOWNLOAD_SERVICE)).enqueue(r);
        } catch (Exception e) {
            say("Failed");
        }
    }

    private void nt(String t, boolean p, boolean x) {
        try {
            android.app.NotificationManager nm = (android.app.NotificationManager) getSystemService("notification");
            android.app.Notification.Builder b = new android.app.Notification.Builder(this);
            if (android.os.Build.VERSION.SDK_INT >= 26) {
                Class<?> k = Class.forName("android.app.NotificationChannel");
                nm.getClass().getMethod("createNotificationChannel", k).invoke(nm, k.getConstructor(String.class, CharSequence.class, int.class).newInstance("n", "n", 2));
                b.getClass().getMethod("setChannelId", String.class).invoke(b, "n");
            }
            if (!x) b.addAction(p ? android.R.drawable.ic_media_pause : android.R.drawable.ic_media_play, "", android.app.PendingIntent.getBroadcast(this, 0, new Intent("n").setPackage(getPackageName()), 1 << 26));
            nm.notify(x ? 2 : 1, b.setSmallIcon(getResources().getIdentifier("s", "drawable", getPackageName())).setContentTitle(t).setContentIntent(android.app.PendingIntent.getActivity(this, 0, getPackageManager().getLaunchIntentForPackage(getPackageName()), 1 << 26)).build());
        } catch (Exception e) {
        }
    }

    private void say(String text) {
        Toast.makeText(this, text, Toast.LENGTH_LONG).show();
    }

    @Override
    protected void onNewIntent(Intent i) {
        super.onNewIntent(i);
        open(i);
    }

    private void open(Intent i) {
        Uri u = i.getData();
        if (u == null) return;
        web.loadUrl(u.normalizeScheme().toString());
    }

    private void bars() {
        View d = getWindow().getDecorView();
        if (full) {
            getWindow().addFlags(1024);
            d.setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        } else {
            getWindow().clearFlags(1024);
            d.setSystemUiVisibility(0);
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent e) {
        if (bar.getVisibility() == View.GONE && e.getAction() == MotionEvent.ACTION_DOWN && e.getY() < 120) {
            bar.setVisibility(View.VISIBLE);
            bar.requestFocus();
            return true;
        }
        return super.dispatchTouchEvent(e);
    }

    @Override
    public void onWindowFocusChanged(boolean focus) {
        super.onWindowFocusChanged(focus);
        if (focus && full) bars();
    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            startService(new Intent(this, W.class));
        } catch (Exception ignored) {
        }
    }

    @Override
    public void onBackPressed() {
        if (vid != null) exitVideo();
        else if (web.canGoBack()) {
            web.goBack();
        } else if (tabs.size() > 1) closeTab();
        else close();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (isFinishing()) close();
    }

    private void close() {
        stopService(new Intent(this, W.class));
        W.wipeAll(this);
    }
}
