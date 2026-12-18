// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_de3eb394935f60f2f2bba9c01d8f8c0ea249612803ff5e5719913f2d99550c2e
// Class: com.lagradost.cloudstream3.WaveAdActivity

// --- Fields ---
// java.lang.String CLOSE_SCHEME = {"type":"string","value":"wavestream-ad"};
// com.lagradost.cloudstream3.WaveAdActivity$Companion Companion;
// java.lang.String EXTRA_BREAK = {"type":"string","value":"break"};
// java.lang.String EXTRA_DIRECT = {"type":"string","value":"direct"};
// java.lang.String EXTRA_PLACEMENT = {"type":"string","value":"placement"};
// java.lang.String TAG = {"type":"string","value":"WaveAd"};
// java.lang.String breakId;
// boolean closeLogged;
// boolean directMode;
// android.webkit.WebView landing;
// long landingCloseAt;
// boolean landingLoadedLogged;
// android.view.View landingView;
// long lastExternal;
// long lastTouchAt;
// android.os.Handler main;
// java.lang.String placement;
// int popCloseSeconds;
// boolean popInApp;
// int pops;
// android.widget.FrameLayout root;
// boolean shownLogged;
// long unlockAt;
// android.webkit.WebView webView;

// --- Inner Classes ---
// com.lagradost.cloudstream3.WaveAdActivity.Client
// com.lagradost.cloudstream3.WaveAdActivity.Companion
// com.lagradost.cloudstream3.WaveAdActivity.AnonymousClass3
// com.lagradost.cloudstream3.WaveAdActivity.AnonymousClass3
// com.lagradost.cloudstream3.WaveAdActivity.AnonymousClass2

// Method: $r8$lambda$x12fJvXUkNAW9Sx3UnNldW2ZTAA(com.lagradost.cloudstream3.WaveAdActivity, android.view.View, android.view.MotionEvent): boolean (overload=0, repr=smali, evidence=ev_152d247933d56126440182635df604b05a1afbfa6ba1e6565c7fcfeb128cd163)
.method public static synthetic $r8$lambda$x12fJvXUkNAW9Sx3UnNldW2ZTAA(Lcom/lagradost/cloudstream3/WaveAdActivity;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .registers 3

    invoke-static {p0, p1, p2}, Lcom/lagradost/cloudstream3/WaveAdActivity;->createWebView$lambda$0$0(Lcom/lagradost/cloudstream3/WaveAdActivity;Landroid/view/View;Landroid/view/MotionEvent;)Z

    move-result p0

    return p0
.end method

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_d310d2d20b1bd8b9f82e19d0650d9dccaaf8cc20194fc4753237c6225605c56f)
.method static constructor <clinit>()V
    .registers 2

    new-instance v0, Lcom/lagradost/cloudstream3/WaveAdActivity$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/lagradost/cloudstream3/WaveAdActivity$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/lagradost/cloudstream3/WaveAdActivity;->Companion:Lcom/lagradost/cloudstream3/WaveAdActivity$Companion;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=null, evidence=ev_3914b1132eb043b9e4bcb5a2049bd93f95d04da5ebd88f1aa25086885e858dff)
// [unavailable]

// Method: buildPage(com.lagradost.cloudstream3.RemoteConfig$Ads): java.lang.String (overload=0, repr=java, evidence=ev_0e5d2842a4fee97c2ddfded9287dfbe06d377d5fc66a0c11aa2271b90dd293bc)
    private final String buildPage(RemoteConfig.Ads cfg) {
        StringBuilder sb = new StringBuilder("\n        <!DOCTYPE html><html lang=\"en\"><head><meta charset=\"utf-8\">\n        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n        <meta name=\"robots\" content=\"noindex\">\n        <script>\n          // Registered before any ad code, on window in the capture phase, so a tag that stops the\n          // tap from reaching the page can't keep the user here. Ad tags still see the same tap.\n          window.__waveUnlocked = false;\n          window.addEventListener('click', function (e) {\n            var b = document.getElementById('go');\n            if (!window.__waveUnlocked || !b) return;\n            // Ad tags lay invisible boxes over the button, so check where the tap landed, not what it hit.\n            var r = b.getBoundingClientRect();\n            if (e.clientX < r.left || e.clientX > r.right || e.clientY < r.top || e.clientY > r.bottom) return;\n            setTimeout(function () { location.href = 'wavestream-ad://close'; }, 400);\n          }, true);\n        </script>\n        ");
        sb.append(CollectionsKt.joinToString$default(cfg.getCodes(), "\n", null, null, 0, null, new Function1() { // from class: com.lagradost.cloudstream3.WaveAdActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WaveAdActivity.buildPage$lambda$0((RemoteConfig.AdCode) obj);
            }
        }, 30, null));
        sb.append("\n        <style>\n          html,body{margin:0;min-height:100%;background:#0b0a12;color:#f2f0f8;font-family:-apple-system,Roboto,sans-serif}\n          body{display:flex;align-items:center;justify-content:center;min-height:100vh;padding:0 20px;box-sizing:border-box}\n          .c{width:100%;max-width:360px;text-align:center}\n          .t{font-size:12px;letter-spacing:.14em;text-transform:uppercase;color:#b9a6ff;font-weight:700}\n          .h{font-size:20px;font-weight:700;margin:14px 0 6px}\n          .s{font-size:14px;color:#8d88a3;line-height:1.5}\n          button{margin-top:26px;width:100%;border:0;border-radius:14px;padding:16px;font-size:17px;font-weight:700;color:#fff;\n            background:linear-gradient(135deg,#9b5cff,#7a4dff 55%,#4f2bd9)}\n          button:disabled{background:#2a2638;color:#8d88a3}\n        </style></head><body>\n        <div class=\"c\">\n          <div class=\"t\">");
        Companion companion = INSTANCE;
        sb.append(companion.esc(cfg.getTitle()));
        sb.append("</div>\n          <div class=\"h\">Short break</div>\n          <div class=\"s\">Your video continues right after this.</div>\n          <button id=\"go\" disabled></button>\n        </div>\n        <script>\n          (function () {\n            var n = ");
        sb.append(cfg.getSkipSeconds());
        sb.append(", b = document.getElementById('go'), label = \"");
        sb.append(companion.esc(cfg.getButtonText()));
        sb.append("\";\n            function tick() {\n              if (n <= 0) { b.disabled = false; window.__waveUnlocked = true; b.textContent = label + ' →'; return; }\n              b.textContent = label + ' in ' + n; n--; setTimeout(tick, 1000);\n            }\n            tick();\n          })();\n        </script>\n        </body></html>\n    ");
        return StringsKt.trimIndent(sb.toString());
    }

// Method: buildPage$lambda$0(com.lagradost.cloudstream3.RemoteConfig$AdCode): java.lang.CharSequence (overload=0, repr=java, evidence=ev_7ac9e45e621d5ad724614895b3c6c8fd3d810a335b175f5e7e3d416fa548263a)
    static final CharSequence buildPage$lambda$0(RemoteConfig.AdCode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getHtml();
    }

// Method: closeLanding(): void (overload=0, repr=java, evidence=ev_5af5194e016706582cc31b06ba535b3b30319e3ab182e2dd6e1aeca74e520a97)
    /* JADX INFO: Access modifiers changed from: private */
    public final void closeLanding() {
        View view = this.landingView;
        if (view != null) {
            FrameLayout frameLayout = this.root;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                frameLayout = null;
            }
            frameLayout.removeView(view);
        }
        this.landingView = null;
        WebView webView = this.landing;
        if (webView != null) {
            ViewParent parent = webView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(webView);
            }
            webView.destroy();
        }
        this.landing = null;
        if (!this.directMode || isFinishing()) {
            return;
        }
        if (!this.closeLogged) {
            this.closeLogged = true;
            stat("continue");
        }
        finish();
    }

// Method: createWebView(): android.webkit.WebView (overload=0, repr=java, evidence=ev_3e1fb85581b830ee383fd4fdab808170f9f1f0f49424ad4df019321b721b9469)
    private final WebView createWebView() {
        try {
            WebView webView = new WebView(this);
            webView.getSettings().setJavaScriptEnabled(true);
            webView.getSettings().setDomStorageEnabled(true);
            webView.getSettings().setAllowFileAccess(false);
            webView.getSettings().setAllowContentAccess(false);
            webView.getSettings().setSupportMultipleWindows(true);
            webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
            CookieManager.getInstance().setAcceptCookie(true);
            CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
            webView.setBackgroundColor(Color.rgb(11, 10, 18));
            webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.lagradost.cloudstream3.WaveAdActivity$$ExternalSyntheticLambda0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return WaveAdActivity.createWebView$lambda$0$0(this.f$0, view, motionEvent);
                }
            });
            webView.setWebViewClient(new Client());
            webView.setWebChromeClient(new WebChromeClient() { // from class: com.lagradost.cloudstream3.WaveAdActivity$createWebView$1$2
                @Override // android.webkit.WebChromeClient
                public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
                    if (!isUserGesture && System.currentTimeMillis() - this.this$0.lastTouchAt > 1500) {
                        return false;
                    }
                    WebView webView2 = new WebView(this.this$0);
                    final WaveAdActivity waveAdActivity = this.this$0;
                    webView2.setWebViewClient(new WebViewClient() { // from class: com.lagradost.cloudstream3.WaveAdActivity$createWebView$1$2$onCreateWindow$1
                        @Override // android.webkit.WebViewClient
                        public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest request) {
                            Intrinsics.checkNotNullParameter(v, "v");
                            Intrinsics.checkNotNullParameter(request, "request");
                            WaveAdActivity waveAdActivity2 = waveAdActivity;
                            Uri url = request.getUrl();
                            Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                            waveAdActivity2.openExternal(url);
                            v.destroy();
                            return true;
                        }

                        @Override // android.webkit.WebViewClient
                        public void onPageStarted(WebView v, String url, Bitmap favicon) {
                            Intrinsics.checkNotNullParameter(v, "v");
                            if (url == null || !StringsKt.startsWith$default(url, ProxyConfig.MATCH_HTTP, false, 2, (Object) null)) {
                                return;
                            }
                            WaveAdActivity waveAdActivity2 = waveAdActivity;
                            Uri uri = Uri.parse(url);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            waveAdActivity2.openExternal(uri);
                            v.stopLoading();
                            v.destroy();
                        }
                    });
                    Object obj = resultMsg.obj;
                    WebView.WebViewTransport webViewTransport = obj instanceof WebView.WebViewTransport ? (WebView.WebViewTransport) obj : null;
                    if (webViewTransport != null) {
                        webViewTransport.setWebView(webView2);
                    }
                    resultMsg.sendToTarget();
                    return true;
                }
            });
            return webView;
        } catch (Throwable th) {
            Log.w(TAG, "WebView unavailable", th);
            return null;
        }
    }

// Method: createWebView$lambda$0$0(com.lagradost.cloudstream3.WaveAdActivity, android.view.View, android.view.MotionEvent): boolean (overload=0, repr=java, evidence=ev_264e41df2a9bfc2971516c3872462dad8a3db7f0308dda5efc8994a01968b03c)
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createWebView$lambda$0$0(WaveAdActivity waveAdActivity, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        waveAdActivity.lastTouchAt = System.currentTimeMillis();
        return false;
    }

// Method: m8423$r8$lambda$Mj9qqe0DucWuWkXBmhNkkb_uKo(com.lagradost.cloudstream3.WaveAdActivity, android.view.View): void (overload=0, repr=smali, evidence=ev_eab3586cc2b62b1e1bf6b0651f40c957775cc4310adf3498158dec9e93a7f45a)
.method public static synthetic $r8$lambda$Mj9qqe0DucWu-WkXBmhNkkb_uKo(Lcom/lagradost/cloudstream3/WaveAdActivity;Landroid/view/View;)V
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/WaveAdActivity;->showLanding$lambda$1$0(Lcom/lagradost/cloudstream3/WaveAdActivity;Landroid/view/View;)V

    return-void
.end method

// Method: onCreate(android.os.Bundle): void (overload=0, repr=java, evidence=ev_8496be47b622cf8c15a13b1f3d66891a9a0b032fca36adcd42ec29017de66287)
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WaveAdActivity waveAdActivity = this;
        RemoteConfig.Ads ads = RemoteConfig.INSTANCE.current(waveAdActivity).getAds();
        String stringExtra = getIntent().getStringExtra(EXTRA_PLACEMENT);
        if (stringExtra == null) {
            stringExtra = WaveAds.BEFORE_PLAY;
        }
        this.placement = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(EXTRA_BREAK);
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.breakId = stringExtra2;
        this.popInApp = ads.getPopInApp();
        this.popCloseSeconds = ads.getPopCloseSeconds();
        String stringExtra3 = getIntent().getStringExtra(EXTRA_DIRECT);
        FrameLayout frameLayout = null;
        if (stringExtra3 == null || !StringsKt.startsWith$default(stringExtra3, Utils.HTTPS, false, 2, (Object) null)) {
            stringExtra3 = null;
        }
        if (stringExtra3 != null) {
            openDirectHere(stringExtra3);
            return;
        }
        if (ads.getCodes().isEmpty()) {
            finish();
            return;
        }
        this.unlockAt = System.currentTimeMillis() + (((long) ads.getSkipSeconds()) * 1000);
        WebView webViewCreateWebView = createWebView();
        if (webViewCreateWebView == null) {
            finish();
            return;
        }
        this.webView = webViewCreateWebView;
        FrameLayout frameLayout2 = new FrameLayout(waveAdActivity);
        frameLayout2.setBackgroundColor(Color.rgb(11, 10, 18));
        this.root = frameLayout2;
        frameLayout2.addView(webViewCreateWebView, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout3 = this.root;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout3 = null;
        }
        setContentView(frameLayout3);
        FrameLayout frameLayout4 = this.root;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
        } else {
            frameLayout = frameLayout4;
        }
        ViewCompat.setOnApplyWindowInsetsListener(frameLayout, new OnApplyWindowInsetsListener() { // from class: com.lagradost.cloudstream3.WaveAdActivity$$ExternalSyntheticLambda3
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return WaveAdActivity.onCreate$lambda$2(view, windowInsetsCompat);
            }
        });
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.lagradost.cloudstream3.WaveAdActivity.onCreate.3
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                if (WaveAdActivity.this.landingView != null) {
                    if (System.currentTimeMillis() >= WaveAdActivity.this.landingCloseAt) {
                        WaveAdActivity.this.closeLanding();
                    }
                } else if (System.currentTimeMillis() >= WaveAdActivity.this.unlockAt) {
                    if (!WaveAdActivity.this.closeLogged) {
                        WaveAdActivity.this.closeLogged = true;
                        WaveAdActivity.this.stat("back");
                    }
                    WaveAdActivity.this.finish();
                }
            }
        });
        this.main.postDelayed(new Runnable() { // from class: com.lagradost.cloudstream3.WaveAdActivity$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                WaveAdActivity.onCreate$lambda$3(this.f$0);
            }
        }, (((long) ads.getSkipSeconds()) * 1000) + 8000);
        try {
            webViewCreateWebView.loadDataWithBaseURL(ads.getBaseUrl(), buildPage(ads), "text/html", "utf-8", null);
        } catch (Exception e) {
            Log.w(TAG, "ad page failed", e);
            finish();
        }
    }

// Method: onCreate$lambda$2(android.view.View, androidx.core.view.WindowInsetsCompat): androidx.core.view.WindowInsetsCompat (overload=0, repr=java, evidence=ev_6497ed5ccda8af017a899cf89d0652e115de961e5529b223517604be08898334)
    static final WindowInsetsCompat onCreate$lambda$2(View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        v.setPadding(insets2.left, insets2.top, insets2.right, insets2.bottom);
        return insets;
    }

// Method: onCreate$lambda$3(com.lagradost.cloudstream3.WaveAdActivity): void (overload=0, repr=java, evidence=ev_2d4fe82562dcc89c6cf6566bb12bf4c387446f5969fa91f113b1e18ef88f11d9)
    static final void onCreate$lambda$3(WaveAdActivity waveAdActivity) {
        if (waveAdActivity.isFinishing()) {
            return;
        }
        waveAdActivity.unlockAt = 0L;
    }

// Method: onDestroy(): void (overload=0, repr=java, evidence=ev_d22724fe6b0f8fcd72b08831ec98ded169c1174e3a9733000873e0eea45d6ff0)
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        WaveAds.INSTANCE.onAdClosed();
        this.main.removeCallbacksAndMessages(null);
        closeLanding();
        WebView webView = this.webView;
        if (webView != null) {
            ViewParent parent = webView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(webView);
            }
            webView.destroy();
        }
        this.webView = null;
        super.onDestroy();
    }

// Method: openDirectHere(java.lang.String): void (overload=0, repr=java, evidence=ev_12d7ee815f665c51ec00b2a0b908b96b3e435f6faae142e455ce5e54c730f814)
    private final void openDirectHere(String link) {
        this.directMode = true;
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(Color.rgb(11, 10, 18));
        this.root = frameLayout;
        setContentView(frameLayout);
        FrameLayout frameLayout2 = this.root;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout2 = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(frameLayout2, new OnApplyWindowInsetsListener() { // from class: com.lagradost.cloudstream3.WaveAdActivity$$ExternalSyntheticLambda6
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return WaveAdActivity.openDirectHere$lambda$1(view, windowInsetsCompat);
            }
        });
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.lagradost.cloudstream3.WaveAdActivity.openDirectHere.3
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                if (System.currentTimeMillis() >= WaveAdActivity.this.landingCloseAt) {
                    WaveAdActivity.this.closeLanding();
                }
            }
        });
        stat("shown");
        this.pops = 1;
        stat("pop1");
        Uri uri = Uri.parse(link);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        showLanding(uri);
        if (this.landingView == null) {
            finish();
        }
    }

// Method: openDirectHere$lambda$1(android.view.View, androidx.core.view.WindowInsetsCompat): androidx.core.view.WindowInsetsCompat (overload=0, repr=java, evidence=ev_0cde7e936441b166167340bd0d45750bea4ea0beda012fb34ec268ae9f5fa7e8)
    static final WindowInsetsCompat openDirectHere$lambda$1(View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        v.setPadding(insets2.left, insets2.top, insets2.right, insets2.bottom);
        return insets;
    }

// Method: openExternal(android.net.Uri): void (overload=0, repr=java, evidence=ev_85069dfb7046d011e28875213d452a1ab816b653185337b76d711c0d4eab8341)
    /* JADX INFO: Access modifiers changed from: private */
    public final void openExternal(Uri uri) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastExternal < 1000) {
            return;
        }
        this.lastExternal = jCurrentTimeMillis;
        int i = this.pops;
        if (i < 3) {
            this.pops = i + 1;
            stat("pop" + this.pops);
        }
        if (this.popInApp && (Intrinsics.areEqual(uri.getScheme(), ProxyConfig.MATCH_HTTPS) || Intrinsics.areEqual(uri.getScheme(), ProxyConfig.MATCH_HTTP))) {
            showLanding(uri);
            return;
        }
        try {
            Intent uri2 = Intrinsics.areEqual(uri.getScheme(), "intent") ? Intent.parseUri(uri.toString(), 1) : new Intent("android.intent.action.VIEW", uri);
            uri2.addCategory("android.intent.category.BROWSABLE").setComponent(null).setSelector(null);
            startActivity(uri2.addFlags(268435456));
        } catch (Exception e) {
            Log.w(TAG, "could not open ad link", e);
        }
    }

// Method: showLanding(android.net.Uri): void (overload=0, repr=java, evidence=ev_65c0d891b0cf8547e70f7c3253adb33bedb8030c0fbc97f9702e3f1c54d50c63)
    private final void showLanding(Uri uri) {
        WebView webView = this.landing;
        if (webView != null) {
            webView.loadUrl(uri.toString());
            return;
        }
        try {
            WebView webView2 = new WebView(this);
            webView2.getSettings().setJavaScriptEnabled(true);
            webView2.getSettings().setDomStorageEnabled(true);
            webView2.getSettings().setAllowFileAccess(false);
            webView2.getSettings().setAllowContentAccess(false);
            webView2.getSettings().setSupportMultipleWindows(false);
            CookieManager.getInstance().setAcceptThirdPartyCookies(webView2, true);
            webView2.setWebViewClient(new WebViewClient() { // from class: com.lagradost.cloudstream3.WaveAdActivity.showLanding.2
                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(request, "request");
                    Uri url = request.getUrl();
                    if (Intrinsics.areEqual(url.getScheme(), ProxyConfig.MATCH_HTTPS) || Intrinsics.areEqual(url.getScheme(), ProxyConfig.MATCH_HTTP)) {
                        return false;
                    }
                    if (request.hasGesture()) {
                        try {
                            Intent uri2 = Intrinsics.areEqual(url.getScheme(), "intent") ? Intent.parseUri(url.toString(), 1) : new Intent("android.intent.action.VIEW", url);
                            uri2.addCategory("android.intent.category.BROWSABLE").setComponent(null).setSelector(null);
                            WaveAdActivity.this.startActivity(uri2.addFlags(268435456));
                        } catch (Exception e) {
                            Log.w(WaveAdActivity.TAG, "could not open ad link", e);
                        }
                    }
                    return true;
                }

                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView view, String url) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (WaveAdActivity.this.landingLoadedLogged || url == null || !StringsKt.startsWith$default(url, ProxyConfig.MATCH_HTTP, false, 2, (Object) null)) {
                        return;
                    }
                    WaveAdActivity.this.landingLoadedLogged = true;
                    WaveAdActivity.this.stat("pop_loaded");
                }

                @Override // android.webkit.WebViewClient
                public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(detail, "detail");
                    if (!Intrinsics.areEqual(view, WaveAdActivity.this.landing)) {
                        return true;
                    }
                    WaveAdActivity.this.landing = null;
                    WaveAdActivity.this.closeLanding();
                    return true;
                }
            });
            float f = getResources().getDisplayMetrics().density;
            WaveAdActivity waveAdActivity = this;
            TextView textView = new TextView(waveAdActivity);
            textView.setTextColor(-1);
            textView.setTextSize(15.0f);
            int i = (int) (16.0f * f);
            textView.setPadding(i, 0, i, 0);
            textView.setGravity(16);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.lagradost.cloudstream3.WaveAdActivity$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WaveAdActivity.showLanding$lambda$1$0(this.f$0, view);
                }
            });
            TextView textView2 = new TextView(waveAdActivity);
            textView2.setText("Ad");
            textView2.setTextColor(Color.rgb(170, 165, ByteCode.ARRAYLENGTH));
            textView2.setTextSize(13.0f);
            textView2.setPadding(i, 0, 0, 0);
            textView2.setGravity(16);
            LinearLayout linearLayout = new LinearLayout(waveAdActivity);
            linearLayout.setOrientation(0);
            linearLayout.setBackgroundColor(Color.rgb(11, 10, 18));
            linearLayout.addView(textView2, new LinearLayout.LayoutParams(0, -1, 1.0f));
            linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -1));
            LinearLayout linearLayout2 = new LinearLayout(waveAdActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.setBackgroundColor(-1);
            linearLayout2.setClickable(true);
            linearLayout2.addView(linearLayout, new LinearLayout.LayoutParams(-1, (int) (48.0f * f)));
            linearLayout2.addView(webView2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
            FrameLayout frameLayout = this.root;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                frameLayout = null;
            }
            LinearLayout linearLayout3 = linearLayout2;
            frameLayout.addView(linearLayout3, new FrameLayout.LayoutParams(-1, -1));
            this.landing = webView2;
            this.landingView = linearLayout3;
            this.landingCloseAt = System.currentTimeMillis() + (((long) this.popCloseSeconds) * 1000);
            showLanding$tick(this, linearLayout2, textView);
            webView2.loadUrl(uri.toString());
        } catch (Throwable th) {
            Log.w(TAG, "WebView unavailable", th);
        }
    }

// Method: showLanding$lambda$1$0(com.lagradost.cloudstream3.WaveAdActivity, android.view.View): void (overload=0, repr=java, evidence=ev_dd32283bae00cdda261e39ac338dda235bcab940ead14bde8d325a29983f15bb)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLanding$lambda$1$0(WaveAdActivity waveAdActivity, View view) {
        if (System.currentTimeMillis() >= waveAdActivity.landingCloseAt) {
            waveAdActivity.closeLanding();
        }
    }

// Method: showLanding$tick(com.lagradost.cloudstream3.WaveAdActivity, android.widget.LinearLayout, android.widget.TextView): void (overload=0, repr=java, evidence=ev_28ebeebd3efb04871f950f9a9b1c66b4f65583cd8713961841df806310dd7a0e)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLanding$tick(final WaveAdActivity waveAdActivity, final LinearLayout linearLayout, final TextView textView) {
        if (waveAdActivity.landingView != linearLayout) {
            return;
        }
        int iCurrentTimeMillis = (int) (((waveAdActivity.landingCloseAt - System.currentTimeMillis()) + 999) / 1000);
        if (iCurrentTimeMillis > 0) {
            textView.setText("Close in " + iCurrentTimeMillis);
            textView.setAlpha(0.6f);
            waveAdActivity.main.postDelayed(new Runnable() { // from class: com.lagradost.cloudstream3.WaveAdActivity$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    WaveAdActivity.showLanding$tick(this.f$0, linearLayout, textView);
                }
            }, 250L);
            return;
        }
        textView.setText("✕  Close");
        textView.setAlpha(1.0f);
    }

// Method: showLanding$tick$lambda$5(com.lagradost.cloudstream3.WaveAdActivity, android.widget.LinearLayout, android.widget.TextView): void (overload=0, repr=smali, evidence=ev_4446981a64b69f2c8c1d5e425f7b374c41c025e5f47751c9db509ec4161d9a9a)
.method static final showLanding$tick$lambda$5(Lcom/lagradost/cloudstream3/WaveAdActivity;Landroid/widget/LinearLayout;Landroid/widget/TextView;)V
    .registers 3

    .line 348
    invoke-static {p0, p1, p2}, Lcom/lagradost/cloudstream3/WaveAdActivity;->showLanding$tick(Lcom/lagradost/cloudstream3/WaveAdActivity;Landroid/widget/LinearLayout;Landroid/widget/TextView;)V

    return-void
.end method

// Method: stat(java.lang.String): void (overload=0, repr=java, evidence=ev_13d4c042817195b0a850db1ddbfc7aafb41d4f0e59c9ea4c5eb4809261529160)
    /* JADX INFO: Access modifiers changed from: private */
    public final void stat(String step) {
        if (this.breakId.length() > 0) {
            WaveStats.INSTANCE.ad(this, this.breakId, this.placement, step);
        }
    }
