// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_32e991148d163d2bc09e9fe5ef3e5046de81a6e13451c3cd6cf32526dbeb373d
// Class: com.lagradost.cloudstream3.WaveBrowserActivity.Companion

// Method: <init>(): void (overload=0, repr=java, evidence=ev_a80ed91b31d570c3498ca10c95c501ad81a464b858be52b0b94329e290db56c5)
        private Companion() {
        }

// Method: <init>(kotlin.jvm.internal.DefaultConstructorMarker): void (overload=1, repr=java, evidence=ev_928c0f48629df4e38d5b7297d4be23a7fb6e930c868a0014c1e9fe42916a02ad)
    /* JADX INFO: compiled from: WaveBrowserActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lagradost/cloudstream3/WaveBrowserActivity$Companion;", "", "<init>", "()V", "TAG", "", "EXTRA_URL", "EXTRA_MODE", "MODE_PAGE", "MODE_GAME", "ACTIVE_WINDOW_MS", "", "FALLBACK_LOAD_MS", "GAME_SCRIPT", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "", "ctx", "Landroid/content/Context;", "url", WaveBrowserActivity.EXTRA_MODE, "openExternal", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

// Method: open(android.content.Context, java.lang.String, java.lang.String): boolean (overload=0, repr=java, evidence=ev_267ef59e5d4f21ce5c8398b41ac9060b6186193b0d845e463609aaeef903bcac)
        public final boolean open(Context ctx, String url, String mode) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(mode, "mode");
            try {
                ctx.startActivity(new Intent(ctx, (Class<?>) WaveBrowserActivity.class).putExtra("url", url).putExtra(WaveBrowserActivity.EXTRA_MODE, mode));
                return true;
            } catch (Exception e) {
                Log.w(WaveBrowserActivity.TAG, "could not open in-app browser", e);
                return false;
            }
        }

// Method: openExternal(android.content.Context, java.lang.String): void (overload=0, repr=java, evidence=ev_953f4b07fc899d684788a9a48f97347ce37891f90d15f026320ec98b753d642a)
        public final void openExternal(Context ctx, String url) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(url, "url");
            try {
                ctx.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)).addFlags(268435456));
            } catch (Exception unused) {
                Toast.makeText(ctx, "Could not open browser", 0).show();
            }
        }
