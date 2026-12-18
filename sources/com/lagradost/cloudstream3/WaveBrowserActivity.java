// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_9529ed44ae672197783e3bfb2fde5c7ca5fca362327589cda7f4ffeae4a6688f
// Class: com.lagradost.cloudstream3.WaveBrowserActivity

// --- Fields ---
// long ACTIVE_WINDOW_MS = {"type":"long","value":"10000"};
// com.lagradost.cloudstream3.WaveBrowserActivity$Companion Companion;
// java.lang.String EXTRA_MODE = {"type":"string","value":"mode"};
// java.lang.String EXTRA_URL = {"type":"string","value":"url"};
// long FALLBACK_LOAD_MS = {"type":"long","value":"20000"};
// java.lang.String GAME_SCRIPT;
// java.lang.String MODE_GAME = {"type":"string","value":"game"};
// java.lang.String MODE_PAGE = {"type":"string","value":"page"};
// java.lang.String TAG = {"type":"string","value":"WaveBrowser"};
// android.widget.ProgressBar barView;
// int bestScore;
// boolean finishedGame;
// boolean frameScripts;
// long lastReadyAt;
// long lastTickAt;
// long lastTouchAt;
// android.os.Handler main;
// int minScore;
// int minTaps;
// java.lang.String mode;
// long pageFinishedAt;
// long pendingMs;
// long playedMs;
// boolean requireResult;
// long requiredMs;
// int results;
// boolean resumed;
// android.widget.TextView statusView;
// int taps;
// com.lagradost.cloudstream3.WaveBrowserActivity$ticker$1 ticker;
// java.lang.String url;
// android.webkit.WebView webView;

// --- Inner Classes ---
// com.lagradost.cloudstream3.WaveBrowserActivity.Client
// com.lagradost.cloudstream3.WaveBrowserActivity.Companion
// com.lagradost.cloudstream3.WaveBrowserActivity.AnonymousClass3

// Method: $r8$lambda$FOS_ZmNSTv_pjJDerTstAqunfBw(com.lagradost.cloudstream3.WaveBrowserActivity, android.view.View): void (overload=0, repr=smali, evidence=ev_dff6198f9283cea640195fdd319dcddf2f98f58426c83b901ebc77b4f11ea325)
.method public static synthetic $r8$lambda$FOS_ZmNSTv_pjJDerTstAqunfBw(Lcom/lagradost/cloudstream3/WaveBrowserActivity;Landroid/view/View;)V
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/WaveBrowserActivity;->buildTopBar$lambda$3$1(Lcom/lagradost/cloudstream3/WaveBrowserActivity;Landroid/view/View;)V

    return-void
.end method

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_e6051acbec21a29d7dc8b0023f9fa75785e5e504303afe12a9955284761624f0)
.method static constructor <clinit>()V
    .registers 2

    new-instance v0, Lcom/lagradost/cloudstream3/WaveBrowserActivity$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/lagradost/cloudstream3/WaveBrowserActivity$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/lagradost/cloudstream3/WaveBrowserActivity;->Companion:Lcom/lagradost/cloudstream3/WaveBrowserActivity$Companion;

    .line 114
    const-string v0, "(function () {\n  if (window.__waveVerify || typeof WaveVerify === \'undefined\') return;\n  window.__waveVerify = true;\n  function canvas() {\n    var cs = document.getElementsByTagName(\'canvas\');\n    for (var i = 0; i < cs.length; i++) {\n      var r = cs[i].getBoundingClientRect();\n      if (r.width >= 200 && r.height >= 150 && getComputedStyle(cs[i]).visibility !== \'hidden\') return cs[i];\n    }\n    return null;\n  }\n  function loading() {\n    var t = (document.body && document.body.innerText) || \'\';\n    return /(^|\\s)\\d{1,3}\\s?%/.test(t);\n  }\n  function ready() { return !!canvas() && !loading(); }\n  setInterval(function () { if (ready()) WaveVerify.postMessage(\'ready\'); }, 1000);\n  function onDown(e) {\n    if (e.target && e.target.tagName === \'CANVAS\' && ready()) WaveVerify.postMessage(\'tap\');\n  }\n  document.addEventListener(\'pointerdown\', onDown, true);\n  document.addEventListener(\'touchstart\', onDown, { capture: true, passive: true });\n  // A finished round (\"result\"): the game calls window.GameOver() and/or tells its\n  // host page with a postMessage whose event name contains \"GameOver\".\n  var lastResult = 0;\n  function result() {\n    var now = Date.now();\n    if (now - lastResult > 2000) { lastResult = now; WaveVerify.postMessage(\'result\'); }\n  }\n  setInterval(function () {\n    var f = window.GameOver;\n    if (typeof f === \'function\' && !f.__wave) {\n      var w = function () { result(); return f.apply(this, arguments); };\n      w.__wave = true;\n      window.GameOver = w;\n    }\n  }, 500);\n  window.addEventListener(\'message\', function (e) {\n    var d = e.data;\n    try { if (typeof d === \'string\') d = JSON.parse(d); } catch (x) {}\n    var name = d && (d.name || d.event || d.type);\n    if (typeof name === \'string\' && /game.?over/i.test(name)) result();\n    // Score: either a numeric field, or a range the game logs on a new high score,\n    // e.g. \"\u2026HighscoresInRange_50-100\" (the lower bound is a safe minimum).\n    if (d && typeof d.score === \'number\') WaveVerify.postMessage(\'score:\' + Math.floor(d.score));\n    var m = typeof name === \'string\' && name.match(/InRange_(\\d+)\\s*-\\s*(\\d+)/i);\n    if (m) WaveVerify.postMessage(\'score:\' + m[1]);\n  });\n})();"

    sput-object v0, Lcom/lagradost/cloudstream3/WaveBrowserActivity;->GAME_SCRIPT:Ljava/lang/String;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=null, evidence=ev_d20cc5b6374d156cbe0dcccbdb59576178bd481e05661c9874cfa258d829f2ce)
// [unavailable]

// Method: allowedOrigins(): java.util.Set<java.lang.String> (overload=0, repr=java, evidence=ev_31c28f9e227dc120c63757618bf2c6ffa7d9e7654188f6a48afcbc4179684d36)
    private final Set<String> allowedOrigins() {
        String str = this.url;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("url");
            str = null;
        }
        String host = Uri.parse(str).getHost();
        if (host == null) {
            return SetsKt.emptySet();
        }
        List listSplit$default = StringsKt.split$default((CharSequence) host, new char[]{'.'}, false, 0, 6, (Object) null);
        if (listSplit$default.size() >= 2) {
            host = CollectionsKt.joinToString$default(CollectionsKt.takeLast(listSplit$default, 2), ".", null, null, 0, null, null, 62, null);
        }
        return SetsKt.setOf((Object[]) new String[]{Utils.HTTPS + host, "https://*." + host});
    }

// Method: buildTopBar(): android.view.View (overload=0, repr=java, evidence=ev_4ad9d4c3c6793986f033373110f9696a8316ee498deb688074628bcd3ebc6e8e)
    private final View buildTopBar() {
        WaveBrowserActivity waveBrowserActivity = this;
        LinearLayout linearLayout = new LinearLayout(waveBrowserActivity);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(Color.rgb(14, 12, 22));
        linearLayout.setPadding(dp(14), dp(10), dp(8), dp(10));
        LinearLayout linearLayout2 = new LinearLayout(waveBrowserActivity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        TextView textView = new TextView(waveBrowserActivity);
        textView.setTextColor(-1);
        textView.setTextSize(14.0f);
        String str = this.mode;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException(EXTRA_MODE);
            str = null;
        }
        textView.setText(Intrinsics.areEqual(str, MODE_GAME) ? "Loading game…" : "Verification");
        this.statusView = textView;
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView2 = new TextView(waveBrowserActivity);
        textView2.setText("Close");
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setPadding(dp(14), dp(8), dp(14), dp(8));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(18));
        gradientDrawable.setColor(Color.rgb(40, 36, 56));
        textView2.setBackground(gradientDrawable);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.lagradost.cloudstream3.WaveBrowserActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.finish();
            }
        });
        linearLayout2.addView(textView2);
        linearLayout.addView(linearLayout2);
        String str2 = this.mode;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(EXTRA_MODE);
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, MODE_GAME)) {
            ProgressBar progressBar = new ProgressBar(waveBrowserActivity, null, android.R.attr.progressBarStyleHorizontal);
            progressBar.setMax(1000);
            progressBar.setProgressTintList(ColorStateList.valueOf(Color.rgb(155, 92, 255)));
            this.barView = progressBar;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp(6));
            layoutParams.topMargin = dp(8);
            Unit unit = Unit.INSTANCE;
            linearLayout.addView(progressBar, layoutParams);
        }
        return linearLayout;
    }

// Method: buildTopBar$lambda$3$1(com.lagradost.cloudstream3.WaveBrowserActivity, android.view.View): void (overload=0, repr=smali, evidence=ev_74d84b128194967310f35b84bd0a64dad38b27a0a6fe3d96f52addd2b85f8cc4)
.method private static final buildTopBar$lambda$3$1(Lcom/lagradost/cloudstream3/WaveBrowserActivity;Landroid/view/View;)V
    .registers 2

    .line 309
    invoke-virtual {p0}, Lcom/lagradost/cloudstream3/WaveBrowserActivity;->finish()V

    return-void
.end method

// Method: createWebView(): android.webkit.WebView (overload=0, repr=java, evidence=ev_83bab6a8f242e6159c5d4f3b09598b737250c187672a42e5183495701067efc4)
    private final WebView createWebView() {
        try {
            WebView webView = new WebView(this);
            webView.getSettings().setJavaScriptEnabled(true);
            webView.getSettings().setDomStorageEnabled(true);
            webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
            webView.getSettings().setLoadWithOverviewMode(true);
            webView.getSettings().setUseWideViewPort(true);
            webView.getSettings().setSupportMultipleWindows(false);
            webView.getSettings().setMixedContentMode(2);
            CookieManager.getInstance().setAcceptCookie(true);
            CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
            webView.setBackgroundColor(-16777216);
            webView.setWebChromeClient(new WebChromeClient());
            webView.setWebViewClient(new Client());
            webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.lagradost.cloudstream3.WaveBrowserActivity$$ExternalSyntheticLambda1
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return WaveBrowserActivity.createWebView$lambda$0$0(this.f$0, view, motionEvent);
                }
            });
            return webView;
        } catch (Throwable th) {
            Log.w(TAG, "WebView unavailable", th);
            return null;
        }
    }

// Method: createWebView$lambda$0$0(com.lagradost.cloudstream3.WaveBrowserActivity, android.view.View, android.view.MotionEvent): boolean (overload=0, repr=java, evidence=ev_bd211020d5c35a0ad361c25d7053863d8eec749b6dac3f3bd7a38ee4440a08e9)
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createWebView$lambda$0$0(WaveBrowserActivity waveBrowserActivity, View view, MotionEvent motionEvent) {
        if (waveBrowserActivity.frameScripts || motionEvent.getActionMasked() != 0 || !waveBrowserActivity.gameReady(System.currentTimeMillis())) {
            return false;
        }
        waveBrowserActivity.taps++;
        waveBrowserActivity.lastTouchAt = System.currentTimeMillis();
        return false;
    }

// Method: dp(int): int (overload=0, repr=java, evidence=ev_92c5662819a6abecdf6c0d2bfac3413b5bb3380336fc45e0b6f6aca14e3a09c4)
    private final int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }

// Method: gameReady(long): boolean (overload=0, repr=java, evidence=ev_27531817c55368de452b65fda25d43a8acae380ce18f2806e5bc3a8e2207801e)
    /* JADX INFO: Access modifiers changed from: private */
    public final boolean gameReady(long now) {
        if (this.frameScripts) {
            return now - this.lastReadyAt < 3000;
        }
        long j = this.pageFinishedAt;
        return j > 0 && now - j > 20000;
    }

// Method: installGameHooks(android.webkit.WebView): void (overload=0, repr=java, evidence=ev_24bb0676174fe682892e42ba4123fb277e92ede6bab6be601c1bef72992778ba)
    private final void installGameHooks(WebView wv) {
        try {
            if (WebViewFeature.isFeatureSupported("WEB_MESSAGE_LISTENER") && WebViewFeature.isFeatureSupported(WebViewFeature.DOCUMENT_START_SCRIPT)) {
                Set<String> setAllowedOrigins = allowedOrigins();
                if (setAllowedOrigins.isEmpty()) {
                    return;
                }
                WebViewCompat.addWebMessageListener(wv, "WaveVerify", setAllowedOrigins, new WebViewCompat.WebMessageListener() { // from class: com.lagradost.cloudstream3.WaveBrowserActivity$$ExternalSyntheticLambda3
                    @Override // androidx.webkit.WebViewCompat.WebMessageListener
                    public final void onPostMessage(WebView webView, WebMessageCompat webMessageCompat, Uri uri, boolean z, JavaScriptReplyProxy javaScriptReplyProxy) {
                        WaveBrowserActivity.installGameHooks$lambda$0(this.f$0, webView, webMessageCompat, uri, z, javaScriptReplyProxy);
                    }
                });
                WebViewCompat.addDocumentStartJavaScript(wv, GAME_SCRIPT, setAllowedOrigins);
                this.frameScripts = true;
            }
        } catch (Throwable th) {
            Log.w(TAG, "game hooks unavailable, using fallback", th);
            this.frameScripts = false;
        }
    }

// Method: installGameHooks$lambda$0(com.lagradost.cloudstream3.WaveBrowserActivity, android.webkit.WebView, androidx.webkit.WebMessageCompat, android.net.Uri, boolean, androidx.webkit.JavaScriptReplyProxy): void (overload=0, repr=java, evidence=ev_560a55b7477a003bd479b76b04e663e08ea268f8522c0ff94136b32634383bf0)
    static final void installGameHooks$lambda$0(WaveBrowserActivity waveBrowserActivity, WebView webView, WebMessageCompat message, Uri uri, boolean z, JavaScriptReplyProxy javaScriptReplyProxy) {
        String strSubstringAfter$default;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(webView, "<unused var>");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(uri, "<unused var>");
        Intrinsics.checkNotNullParameter(javaScriptReplyProxy, "<unused var>");
        if (!Intrinsics.areEqual(message.getData(), "ready") && !Intrinsics.areEqual(message.getData(), "tap")) {
            Log.i(TAG, "game event: " + message.getData());
        }
        String data = message.getData();
        if (data != null) {
            int iHashCode = data.hashCode();
            if (iHashCode != -934426595) {
                if (iHashCode != 114595) {
                    if (iHashCode == 108386723 && data.equals("ready")) {
                        waveBrowserActivity.lastReadyAt = System.currentTimeMillis();
                        return;
                    }
                } else if (data.equals("tap")) {
                    waveBrowserActivity.taps++;
                    waveBrowserActivity.lastTouchAt = System.currentTimeMillis();
                    return;
                }
            } else if (data.equals("result")) {
                waveBrowserActivity.playedMs += waveBrowserActivity.pendingMs;
                waveBrowserActivity.pendingMs = 0L;
                waveBrowserActivity.results++;
                return;
            }
        }
        String data2 = message.getData();
        if (data2 != null) {
            if (!StringsKt.startsWith$default(data2, "score:", false, 2, (Object) null)) {
                data2 = null;
            }
            if (data2 == null || (strSubstringAfter$default = StringsKt.substringAfter$default(data2, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null)) == null || (intOrNull = StringsKt.toIntOrNull(strSubstringAfter$default)) == null) {
                return;
            }
            waveBrowserActivity.bestScore = Math.max(waveBrowserActivity.bestScore, intOrNull.intValue());
        }
    }

// Method: m8424$r8$lambda$idPzKLqY7zZXDY1SCEMqGgH9Vg(com.lagradost.cloudstream3.WaveBrowserActivity, android.view.View, android.view.MotionEvent): boolean (overload=0, repr=smali, evidence=ev_0265b9e19cb783445e36d2176b9f58ca242ea4fcab5a0700a0fe118db44478c8)
.method public static synthetic $r8$lambda$idPzKLqY7zZXDY1SCEMqGgH9V-g(Lcom/lagradost/cloudstream3/WaveBrowserActivity;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .registers 3

    invoke-static {p0, p1, p2}, Lcom/lagradost/cloudstream3/WaveBrowserActivity;->createWebView$lambda$0$0(Lcom/lagradost/cloudstream3/WaveBrowserActivity;Landroid/view/View;Landroid/view/MotionEvent;)Z

    move-result p0

    return p0
.end method

// Method: onCreate(android.os.Bundle): void (overload=0, repr=java, evidence=ev_ebcdaa99fba9ceeea7af7598f40fb0036dedff362cce2bf34c5bfd2f146c02d9)
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String stringExtra = getIntent().getStringExtra("url");
        if (stringExtra == null) {
            finish();
            return;
        }
        this.url = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(EXTRA_MODE);
        if (stringExtra2 == null) {
            stringExtra2 = MODE_PAGE;
        }
        this.mode = stringExtra2;
        WaveBrowserActivity waveBrowserActivity = this;
        RemoteConfig.Verify verify = RemoteConfig.INSTANCE.current(waveBrowserActivity).getVerify();
        this.requiredMs = ((long) verify.getGameSeconds()) * 1000;
        this.minTaps = verify.getGameMinTaps();
        this.requireResult = verify.getGameRequireResult();
        this.minScore = verify.getGameMinScore();
        WebView webViewCreateWebView = createWebView();
        String str = null;
        if (webViewCreateWebView == null) {
            String str2 = this.mode;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(EXTRA_MODE);
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, MODE_PAGE)) {
                Companion companion = INSTANCE;
                WaveBrowserActivity waveBrowserActivity2 = this;
                String str3 = this.url;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("url");
                } else {
                    str = str3;
                }
                companion.openExternal(waveBrowserActivity2, str);
            } else {
                Toast.makeText(this, "Your device can't open this here. Please update Android System WebView.", 1).show();
            }
            finish();
            return;
        }
        this.webView = webViewCreateWebView;
        String str4 = this.mode;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(EXTRA_MODE);
            str4 = null;
        }
        if (Intrinsics.areEqual(str4, MODE_GAME)) {
            try {
                Result.Companion companion2 = Result.INSTANCE;
                WaveBrowserActivity waveBrowserActivity3 = this;
                WebStorage.getInstance().deleteAllData();
                Result.m9002constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m9002constructorimpl(ResultKt.createFailure(th));
            }
            installGameHooks(webViewCreateWebView);
        }
        LinearLayout linearLayout = new LinearLayout(waveBrowserActivity);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(-16777216);
        linearLayout.addView(buildTopBar());
        linearLayout.addView(webViewCreateWebView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout linearLayout2 = linearLayout;
        setContentView(linearLayout2);
        ViewCompat.setOnApplyWindowInsetsListener(linearLayout2, new OnApplyWindowInsetsListener() { // from class: com.lagradost.cloudstream3.WaveBrowserActivity$$ExternalSyntheticLambda2
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return WaveBrowserActivity.onCreate$lambda$3(view, windowInsetsCompat);
            }
        });
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.lagradost.cloudstream3.WaveBrowserActivity.onCreate.3
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                WebView webView = WaveBrowserActivity.this.webView;
                if (webView == null || !webView.canGoBack()) {
                    WaveBrowserActivity.this.finish();
                } else {
                    webView.goBack();
                }
            }
        });
        try {
            String str5 = this.url;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("url");
                str5 = null;
            }
            webViewCreateWebView.loadUrl(str5);
            String str6 = this.mode;
            if (str6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(EXTRA_MODE);
            } else {
                str = str6;
            }
            if (Intrinsics.areEqual(str, MODE_GAME)) {
                this.lastTickAt = System.currentTimeMillis();
                this.main.post(this.ticker);
            }
        } catch (Exception e) {
            Log.w(TAG, "loadUrl failed", e);
            finish();
        }
    }

// Method: onCreate$lambda$3(android.view.View, androidx.core.view.WindowInsetsCompat): androidx.core.view.WindowInsetsCompat (overload=0, repr=java, evidence=ev_5b8d85edc2f763b820a0ed7dfb7ab89dac56d60f7da25cfb49d99b6d78b5ef46)
    static final WindowInsetsCompat onCreate$lambda$3(View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        v.setPadding(insets2.left, insets2.top, insets2.right, insets2.bottom);
        return insets;
    }

// Method: onDestroy(): void (overload=0, repr=java, evidence=ev_1eae884c32454b174dea6e907cc3113008e69d485546cbecfae0481173a44679)
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Object objM9002constructorimpl;
        this.main.removeCallbacksAndMessages(null);
        WebView webView = this.webView;
        if (webView != null) {
            ViewParent parent = webView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(webView);
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                WaveBrowserActivity waveBrowserActivity = this;
                webView.stopLoading();
                webView.destroy();
                objM9002constructorimpl = Result.m9002constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9002constructorimpl = Result.m9002constructorimpl(ResultKt.createFailure(th));
            }
            Result.m9001boximpl(objM9002constructorimpl);
        }
        this.webView = null;
        super.onDestroy();
    }

// Method: onGameComplete(): void (overload=0, repr=java, evidence=ev_caf3f10918fa3d1b5848af42a4c9636c93489f591dc705ea343a7adf526da409)
    /* JADX INFO: Access modifiers changed from: private */
    public final void onGameComplete() {
        this.finishedGame = true;
        updateGameStatus();
        VerifyPrefs.INSTANCE.setVerified(this);
        this.main.postDelayed(new Runnable() { // from class: com.lagradost.cloudstream3.WaveBrowserActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                WaveBrowserActivity.onGameComplete$lambda$0(this.f$0);
            }
        }, 900L);
    }

// Method: onGameComplete$lambda$0(com.lagradost.cloudstream3.WaveBrowserActivity): void (overload=0, repr=java, evidence=ev_48f955fd34f4af74261af1fe0957ce6428997a5194a60815f3958faef7c17c21)
    static final void onGameComplete$lambda$0(WaveBrowserActivity waveBrowserActivity) {
        if (waveBrowserActivity.isFinishing() || waveBrowserActivity.isDestroyed()) {
            return;
        }
        waveBrowserActivity.startActivity(new Intent(waveBrowserActivity, (Class<?>) CheerActivity.class).addFlags(268468224));
        waveBrowserActivity.finish();
    }

// Method: onPause(): void (overload=0, repr=java, evidence=ev_8636f7e6676e50faabfd0cd6d7c55b51a2bd6670bca57ec93612a71115228671)
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        this.resumed = false;
        WebView webView = this.webView;
        if (webView != null) {
            webView.onPause();
        }
        super.onPause();
    }

// Method: onResume(): void (overload=0, repr=java, evidence=ev_c9ea4756948fcd2bb5da2f701d74e42321c91004bc9ef6d47b32685bcb504fbd)
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.resumed = true;
        this.lastTickAt = System.currentTimeMillis();
        WebView webView = this.webView;
        if (webView != null) {
            webView.onResume();
        }
    }

// Method: updateGameStatus(): void (overload=0, repr=java, evidence=ev_ae7521fb4701f3c8d2a578489d1ecce18186ba737ff2bc16530b8c6f8dd90566)
    /* JADX INFO: Access modifiers changed from: private */
    public final void updateGameStatus() {
        String str;
        int i;
        long j = this.playedMs + this.pendingMs;
        int iCoerceAtLeast = (int) (RangesKt.coerceAtLeast(this.requiredMs - j, 0L) / 1000);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = jCurrentTimeMillis - this.lastTouchAt < 10000;
        TextView textView = this.statusView;
        if (textView != null) {
            if (!this.finishedGame) {
                if (!gameReady(jCurrentTimeMillis) && j == 0) {
                    str = "Start the game to begin · " + iCoerceAtLeast + GMTDateParser.SECONDS;
                } else if (iCoerceAtLeast > 0 && !z) {
                    str = "Play the game to continue · " + iCoerceAtLeast + "s left";
                } else if (iCoerceAtLeast > 0) {
                    str = "Keep playing to unlock · " + iCoerceAtLeast + GMTDateParser.SECONDS;
                } else if (this.playedMs >= this.requiredMs) {
                    if (!this.frameScripts || (i = this.minScore) <= 0 || this.bestScore >= i) {
                        str = this.taps < this.minTaps ? "Almost there — keep playing" : "Unlocking…";
                    } else {
                        str = "Score " + this.minScore + " or more to unlock";
                    }
                }
            }
            textView.setText(str);
        }
        ProgressBar progressBar = this.barView;
        if (progressBar != null) {
            progressBar.setProgress(RangesKt.coerceIn((int) ((j * 1000) / RangesKt.coerceAtLeast(this.requiredMs, 1L)), 0, 1000));
        }
    }
