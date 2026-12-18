// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_9354a3fd01377b517d2bbf0d629f3f6e49cf8b6805a24a1963ae8e6ef15a612a
// Class: com.lagradost.cloudstream3.WaveAdActivity.Companion

// Method: <init>(): void (overload=0, repr=java, evidence=ev_b9d5a92107986f6054af281b7efbda0ac7c35a4064b9283f186140187a0d11c4)
        private Companion() {
        }

// Method: <init>(kotlin.jvm.internal.DefaultConstructorMarker): void (overload=1, repr=java, evidence=ev_09369d54eecaff5b0eae71d58052242260de87c45e32d96f0c6d99e1c2ab55e5)
    /* JADX INFO: compiled from: WaveAdActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J\u001e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lagradost/cloudstream3/WaveAdActivity$Companion;", "", "<init>", "()V", "TAG", "", "CLOSE_SCHEME", "EXTRA_PLACEMENT", "EXTRA_BREAK", "EXTRA_DIRECT", "openDirect", "", "activity", "Landroid/app/Activity;", "cfg", "Lcom/lagradost/cloudstream3/RemoteConfig$Ads;", WaveAdActivity.EXTRA_PLACEMENT, "breakId", "link", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "esc", CmcdData.STREAMING_FORMAT_SS, MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

// Method: esc(java.lang.String): java.lang.String (overload=0, repr=java, evidence=ev_64996023606b315f78f06fedb92f70eb76da39fa540aae67614243384f57459d)
        /* JADX INFO: Access modifiers changed from: private */
        public final String esc(String s) {
            return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(s, "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), ">", "&gt;", false, 4, (Object) null), "\"", "&quot;", false, 4, (Object) null);
        }

// Method: open(android.app.Activity, java.lang.String, java.lang.String): boolean (overload=0, repr=java, evidence=ev_3b43102866bc213e118b9bb9ced4d06505dd77e024bb83d142bc01500e0b7096)
        public final boolean open(Activity activity, String placement, String breakId) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(placement, "placement");
            Intrinsics.checkNotNullParameter(breakId, "breakId");
            try {
                activity.startActivity(new Intent(activity, (Class<?>) WaveAdActivity.class).putExtra(WaveAdActivity.EXTRA_PLACEMENT, placement).putExtra(WaveAdActivity.EXTRA_BREAK, breakId));
                return true;
            } catch (Exception e) {
                Log.w(WaveAdActivity.TAG, "could not open ad screen", e);
                return false;
            }
        }

// Method: openDirect(android.app.Activity, com.lagradost.cloudstream3.RemoteConfig$Ads, java.lang.String, java.lang.String, java.lang.String): boolean (overload=0, repr=java, evidence=ev_b03d41a0e2e53c53ca15f9d0167a6081806ecebf59a6ab57469628fe8efcc664)
        public final boolean openDirect(Activity activity, RemoteConfig.Ads cfg, String placement, String breakId, String link) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(cfg, "cfg");
            Intrinsics.checkNotNullParameter(placement, "placement");
            Intrinsics.checkNotNullParameter(breakId, "breakId");
            Intrinsics.checkNotNullParameter(link, "link");
            if (cfg.getPopInApp()) {
                try {
                    activity.startActivity(new Intent(activity, (Class<?>) WaveAdActivity.class).putExtra(WaveAdActivity.EXTRA_PLACEMENT, placement).putExtra(WaveAdActivity.EXTRA_BREAK, breakId).putExtra(WaveAdActivity.EXTRA_DIRECT, link));
                    return true;
                } catch (Exception e) {
                    Log.w(WaveAdActivity.TAG, "could not open ad screen", e);
                    return false;
                }
            }
            try {
                activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(link)).addCategory("android.intent.category.BROWSABLE").addFlags(268435456));
                WaveStats.INSTANCE.ad(activity, breakId, placement, "shown");
                WaveStats.INSTANCE.ad(activity, breakId, placement, "pop1");
                return true;
            } catch (Exception e2) {
                Log.w(WaveAdActivity.TAG, "could not open direct link", e2);
                return false;
            }
        }
