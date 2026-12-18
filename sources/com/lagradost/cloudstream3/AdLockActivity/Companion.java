// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_30bb6ef08aa63343a4a67b2b3f5bfc2ea491bddb1fc9af80bf1cad394a309386
// Class: com.lagradost.cloudstream3.AdLockActivity.Companion

// Method: <init>(): void (overload=0, repr=java, evidence=ev_e0f1ff4fd57263f56440ca3993e74d34d2dfe4d3c996a4c471bb4ff58eee8543)
        private Companion() {
        }

// Method: <init>(kotlin.jvm.internal.DefaultConstructorMarker): void (overload=1, repr=java, evidence=ev_3d2c7df83645254cc3e4cf6d684459119bea3c5f61b4fd916e64ca3d3161264b)
    /* JADX INFO: compiled from: AdLockActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\t\u001a\u00020\n*\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lagradost/cloudstream3/AdLockActivity$Companion;", "", "<init>", "()V", "EXTRA_SHOW_ERROR", "", "DEEP_LINK_SCHEME", "DEEP_LINK_HOST", "TV_PIN", "isTvDevice", "", "Landroid/content/Context;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

// Method: isTvDevice(android.content.Context): boolean (overload=0, repr=java, evidence=ev_73b43c6bd0c2ce6ede326fddb0f1ca31dadd4c725d31189882d06111bac2ccdf)
        public final boolean isTvDevice(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Object systemService = context.getSystemService("uimode");
            UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
            if (uiModeManager != null && uiModeManager.getCurrentModeType() == 4) {
                return true;
            }
            String MODEL = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            String lowerCase = MODEL.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String str = lowerCase;
            return StringsKt.contains$default((CharSequence) str, (CharSequence) "aft", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "firestick", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "fire tv", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "chromecast", false, 2, (Object) null);
        }
