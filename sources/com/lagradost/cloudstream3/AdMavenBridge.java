// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_0e7178fa834e67a66ac7e7ebf184e5fe06719ed9f653e0d00678b5945ac86ad0
// Class: com.lagradost.cloudstream3.AdMavenBridge

// --- Fields ---
// long BREAK_WINDOW_MS = {"type":"long","value":"600000"};
// com.lagradost.cloudstream3.AdMavenBridge INSTANCE;
// java.lang.String TAG = {"type":"string","value":"AdMavenBridge"};
// android.content.Context appCtx;
// long breakAt;
// java.lang.String breakId;
// com.lagradost.cloudstream3.AdMavenBridge$listener$1 listener;
// java.lang.String placement;
// boolean started;

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_cb945ca89b19df5cb8611a0fbfb79827a0918abb8069cb3210e7a239f09fa47c)
.method static constructor <clinit>()V
    .registers 1

    new-instance v0, Lcom/lagradost/cloudstream3/AdMavenBridge;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/AdMavenBridge;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/AdMavenBridge;->INSTANCE:Lcom/lagradost/cloudstream3/AdMavenBridge;

    .line 205
    const-string v0, ""

    sput-object v0, Lcom/lagradost/cloudstream3/AdMavenBridge;->breakId:Ljava/lang/String;

    .line 206
    sput-object v0, Lcom/lagradost/cloudstream3/AdMavenBridge;->placement:Ljava/lang/String;

    .line 210
    new-instance v0, Lcom/lagradost/cloudstream3/AdMavenBridge$listener$1;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/AdMavenBridge$listener$1;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/AdMavenBridge;->listener:Lcom/lagradost/cloudstream3/AdMavenBridge$listener$1;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=java, evidence=ev_cc8eb0f9e9281a6320aeeead80fd88a10fbabe6b2b75df40bab9de3736783b86)
    private AdMavenBridge() {
    }

// Method: show(android.app.Activity, com.lagradost.cloudstream3.RemoteConfig$Ads, java.lang.String, java.lang.String): boolean (overload=0, repr=java, evidence=ev_30980a3514f52c23aaabb88889b810dcb4b18d29e4c22e64e1f501cfa5664439)
    public final boolean show(Activity activity, RemoteConfig.Ads cfg, String id, String place) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cfg, "cfg");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(place, "place");
        try {
            warmUp(activity, cfg);
            if (!started) {
                return false;
            }
            if (!AdMavenAds.isInterstitialReady()) {
                AdMavenAds.preloadInterstitial(activity);
                return false;
            }
            breakId = id;
            placement = place;
            breakAt = System.currentTimeMillis();
            AdMavenAds.showInterstitial(activity);
            return true;
        } catch (Throwable th) {
            Log.w(TAG, "Ad-Maven interstitial failed", th);
            return false;
        }
    }

// Method: wanted(android.app.Activity, com.lagradost.cloudstream3.RemoteConfig$Ads): boolean (overload=0, repr=java, evidence=ev_d2fecf2e8cef06603f2068e2173c78bb63f8b36e837849c79daac073a79fedb7)
    private final boolean wanted(Activity activity, RemoteConfig.Ads cfg) {
        if (!cfg.getEnabled() || !cfg.getAdmavenEnabled() || cfg.getAdmavenMaxPerDay() <= 0) {
            return false;
        }
        if (cfg.getPhoneOnly() && AdLockActivity.INSTANCE.isTvDevice(activity)) {
            return false;
        }
        if (!cfg.getBeforePlay().getEnabled() || Intrinsics.areEqual(cfg.getBeforePlay().getNetwork(), "js")) {
            return cfg.getPlayerExit().getEnabled() && !Intrinsics.areEqual(cfg.getPlayerExit().getNetwork(), "js");
        }
        return true;
    }

// Method: warmUp(android.app.Activity, com.lagradost.cloudstream3.RemoteConfig$Ads): void (overload=0, repr=java, evidence=ev_0fbafb146337fd649ead0ffbce8b52c869cfca3f30f63fb1d7c333c738e08d2d)
    public final void warmUp(Activity activity, RemoteConfig.Ads cfg) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cfg, "cfg");
        if (started || !wanted(activity, cfg)) {
            return;
        }
        try {
            appCtx = activity.getApplicationContext();
            AdMavenAds.setListener(listener);
            AdMavenAds.preloadInterstitial(activity);
            started = true;
        } catch (Throwable th) {
            Log.w(TAG, "Ad-Maven start failed", th);
        }
    }
