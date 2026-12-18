// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_cef175abb8ef6a025e99b52837f1384ed9b13b8df98e95b306b1561b5826eaa6
// Class: com.lagradost.cloudstream3.WaveBrowserActivity.Client

// com.lagradost.cloudstream3.WaveBrowserActivity this$0;

// Method: <init>(com.lagradost.cloudstream3.WaveBrowserActivity): void (overload=0, repr=java, evidence=ev_bd466c39ea842f3e0f6bb8e841a0aa3934ae4489c5752183f1a939385a24cf96)
    /* JADX INFO: compiled from: WaveBrowserActivity.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0017J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0018\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0016¨\u0006\u0014"}, d2 = {"Lcom/lagradost/cloudstream3/WaveBrowserActivity$Client;", "Landroid/webkit/WebViewClient;", "<init>", "(Lcom/lagradost/cloudstream3/WaveBrowserActivity;)V", "shouldOverrideUrlLoading", "", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/webkit/WebView;", "request", "Landroid/webkit/WebResourceRequest;", "url", "", "handle", "uri", "Landroid/net/Uri;", "onPageFinished", "", "onRenderProcessGone", "detail", "Landroid/webkit/RenderProcessGoneDetail;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    private final class Client extends WebViewClient {
        public Client() {
        }

// Method: handle(android.net.Uri): boolean (overload=0, repr=java, evidence=ev_e55f3f335c2dea9da488a99b14356bfe028c4a9ec8bf076d4070ec4d936b6ca5)
        private final boolean handle(Uri uri) {
            String lowerCase;
            String scheme = uri.getScheme();
            if (scheme != null) {
                lowerCase = scheme.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (Intrinsics.areEqual(lowerCase, AdLockActivity.DEEP_LINK_SCHEME)) {
                try {
                    WaveBrowserActivity.this.startActivity(new Intent(WaveBrowserActivity.this, (Class<?>) AdLockActivity.class).setData(uri).addFlags(603979776));
                } catch (Exception e) {
                    Log.w(WaveBrowserActivity.TAG, "could not deliver verify result", e);
                }
                WaveBrowserActivity.this.finish();
                return true;
            }
            if (Intrinsics.areEqual(lowerCase, ProxyConfig.MATCH_HTTP) || Intrinsics.areEqual(lowerCase, ProxyConfig.MATCH_HTTPS)) {
                return false;
            }
            try {
                Intent uri2 = Intrinsics.areEqual(lowerCase, "intent") ? Intent.parseUri(uri.toString(), 1) : new Intent("android.intent.action.VIEW", uri);
                uri2.addCategory("android.intent.category.BROWSABLE").setComponent(null).setSelector(null);
                WaveBrowserActivity.this.startActivity(uri2);
            } catch (Exception unused) {
                Log.w(WaveBrowserActivity.TAG, "no app for " + lowerCase + " link");
            }
            return true;
        }

// Method: onPageFinished(android.webkit.WebView, java.lang.String): void (overload=0, repr=java, evidence=ev_6e92683a3b7482ac26f464ca1f59795c7908cf04b9d5c430148daf6ae5e3aefa)
        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (WaveBrowserActivity.this.pageFinishedAt == 0) {
                WaveBrowserActivity.this.pageFinishedAt = System.currentTimeMillis();
            }
            String str = WaveBrowserActivity.this.mode;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException(WaveBrowserActivity.EXTRA_MODE);
                str = null;
            }
            if (!Intrinsics.areEqual(str, WaveBrowserActivity.MODE_GAME) || WaveBrowserActivity.this.finishedGame) {
                return;
            }
            WaveBrowserActivity.this.updateGameStatus();
        }

// Method: onRenderProcessGone(android.webkit.WebView, android.webkit.RenderProcessGoneDetail): boolean (overload=0, repr=java, evidence=ev_cf8c99bbd48d8e8b29129644d44013875e63e1ee7275727521aea855fcf591c9)
        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(detail, "detail");
            Log.w(WaveBrowserActivity.TAG, "renderer gone (crashed=" + detail.didCrash() + ')');
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            view.destroy();
            if (WaveBrowserActivity.this.webView == view) {
                WaveBrowserActivity.this.webView = null;
            }
            if (WaveBrowserActivity.this.isFinishing()) {
                return true;
            }
            Toast.makeText(WaveBrowserActivity.this, "The page stopped working. Please try again.", 0).show();
            WaveBrowserActivity.this.finish();
            return true;
        }

// Method: shouldOverrideUrlLoading(android.webkit.WebView, android.webkit.WebResourceRequest): boolean (overload=0, repr=java, evidence=ev_f58c38af170128283325e0ab91b65f5bd9b48b44d52d18cfd454b50c72e099af)
        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(request, "request");
            Uri url = request.getUrl();
            Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
            return handle(url);
        }

// Method: shouldOverrideUrlLoading(android.webkit.WebView, java.lang.String): boolean (overload=1, repr=java, evidence=ev_678ef537099822ce55218e007471577bfb76f5da6ce00b26e5d0c051357df788)
        @Override // android.webkit.WebViewClient
        @Deprecated(message = "Deprecated in Java")
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            return handle(uri);
        }
