// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_e1381bded042875d921efb11f91e10d17ec43948a68581a9fe446c3f994d16af
// Class: com.lagradost.cloudstream3.WaveBrowserActivity.AnonymousClass3

// --- Fields ---
// com.lagradost.cloudstream3.WaveBrowserActivity this$0;

// Method: <init>(com.lagradost.cloudstream3.WaveBrowserActivity): void (overload=0, repr=java, evidence=ev_cbe6925a67279a85359c6c2ed50191d5b767f59583dffd6daef28a13bf2597c3)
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

// Method: handleOnBackPressed(): void (overload=0, repr=java, evidence=ev_3d144a34fa100f13ff9a0db3dbc8209eb880d7e6bf0fe21edd207e71cfa3ff47)
            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                WebView webView = WaveBrowserActivity.this.webView;
                if (webView == null || !webView.canGoBack()) {
                    WaveBrowserActivity.this.finish();
                } else {
                    webView.goBack();
                }
            }
