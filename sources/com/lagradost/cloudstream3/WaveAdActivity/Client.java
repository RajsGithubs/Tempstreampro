// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_794704c640795544d6b02066adaa312330c6920b1aa6ffd79fcc1eefa76ab968
// Class: com.lagradost.cloudstream3.WaveAdActivity.Client

// --- Fields ---
// com.lagradost.cloudstream3.WaveAdActivity this$0;

// Method: <init>(com.lagradost.cloudstream3.WaveAdActivity): void (overload=0, repr=java, evidence=ev_2e656dd85b3b20528cf3459c56275ad19d3687a990d1e770ca85236d363ff348)
    /* JADX INFO: compiled from: WaveAdActivity.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J \u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0016¨\u0006\u0014"}, d2 = {"Lcom/lagradost/cloudstream3/WaveAdActivity$Client;", "Landroid/webkit/WebViewClient;", "<init>", "(Lcom/lagradost/cloudstream3/WaveAdActivity;)V", "shouldOverrideUrlLoading", "", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/webkit/WebView;", "request", "Landroid/webkit/WebResourceRequest;", "onPageFinished", "", "url", "", "onReceivedError", "error", "Landroid/webkit/WebResourceError;", "onRenderProcessGone", "detail", "Landroid/webkit/RenderProcessGoneDetail;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    private final class Client extends WebViewClient {
        public Client() {
        }

// Method: onPageFinished(android.webkit.WebView, java.lang.String): void (overload=0, repr=java, evidence=ev_4d99327327c3f1dd67d6b86cbcb301b5c1b71a7199f6cdf6501cd65973415a87)
        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (WaveAdActivity.this.shownLogged) {
                return;
            }
            WaveAdActivity.this.shownLogged = true;
            WaveAdActivity.this.stat("shown");
        }

// Method: onReceivedError(android.webkit.WebView, android.webkit.WebResourceRequest, android.webkit.WebResourceError): void (overload=0, repr=java, evidence=ev_62deb12b4429eac465e8c7a6c16a38ee82a6e37d168e38f217b76fa837960218)
        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(error, "error");
            if (request.isForMainFrame()) {
                WaveAdActivity.this.stat("error");
                WaveAdActivity.this.finish();
            }
        }

// Method: onRenderProcessGone(android.webkit.WebView, android.webkit.RenderProcessGoneDetail): boolean (overload=0, repr=java, evidence=ev_5c3aa6a7ff70b177c5637b33c7b6d538c3631b76691ef913137f6975598ce6c4)
        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(detail, "detail");
            WaveAdActivity.this.webView = null;
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            view.destroy();
            WaveAdActivity.this.finish();
            return true;
        }

// Method: shouldOverrideUrlLoading(android.webkit.WebView, android.webkit.WebResourceRequest): boolean (overload=0, repr=java, evidence=ev_9d6fafaf0ff112acc6afadf86b393ee451dd83b48e4e6a9eb2692fc7b9185ce8)
        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(request, "request");
            Uri url = request.getUrl();
            if (Intrinsics.areEqual(url.getScheme(), WaveAdActivity.CLOSE_SCHEME)) {
                if (!WaveAdActivity.this.closeLogged) {
                    WaveAdActivity.this.closeLogged = true;
                    WaveAdActivity.this.stat("continue");
                }
                WaveAdActivity.this.finish();
                return true;
            }
            if (!request.isForMainFrame()) {
                return false;
            }
            if (request.hasGesture() || System.currentTimeMillis() - WaveAdActivity.this.lastTouchAt < 1500) {
                WaveAdActivity waveAdActivity = WaveAdActivity.this;
                Intrinsics.checkNotNull(url);
                waveAdActivity.openExternal(url);
            }
            return true;
        }
