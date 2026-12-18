// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_9c68ea313031af08540f7b0903379ad210e3007c95aa23bc40669d2b103a54bc
// Class: com.lagradost.cloudstream3.WaveAdActivity.AnonymousClass2

// --- Fields ---
// com.lagradost.cloudstream3.WaveAdActivity this$0;

// Method: <init>(com.lagradost.cloudstream3.WaveAdActivity): void (overload=0, repr=smali, evidence=ev_122175b6c37dd115edb3ce142592e66a265285259796e62ab4ade1de4898d7ae)
.method constructor <init>(Lcom/lagradost/cloudstream3/WaveAdActivity;)V
    .registers 2

    iput-object p1, p0, Lcom/lagradost/cloudstream3/WaveAdActivity$showLanding$2;->this$0:Lcom/lagradost/cloudstream3/WaveAdActivity;

    .line 288
    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    return-void
.end method

// Method: onPageFinished(android.webkit.WebView, java.lang.String): void (overload=0, repr=java, evidence=ev_924bb180971cdce5782d92739d4442973fab432eedf79f240c3a7bf6b294ece3)
                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView view, String url) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (WaveAdActivity.this.landingLoadedLogged || url == null || !StringsKt.startsWith$default(url, ProxyConfig.MATCH_HTTP, false, 2, (Object) null)) {
                        return;
                    }
                    WaveAdActivity.this.landingLoadedLogged = true;
                    WaveAdActivity.this.stat("pop_loaded");
                }

// Method: onRenderProcessGone(android.webkit.WebView, android.webkit.RenderProcessGoneDetail): boolean (overload=0, repr=java, evidence=ev_d5343d43dbddf60f8618c8409842f1258ce4dd66d814ef292f8a2951626d0f9e)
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

// Method: shouldOverrideUrlLoading(android.webkit.WebView, android.webkit.WebResourceRequest): boolean (overload=0, repr=java, evidence=ev_86ccc7c1df87245b0ad4899c3aad871794f6c596b8ceee652346e1e8a75bce99)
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
