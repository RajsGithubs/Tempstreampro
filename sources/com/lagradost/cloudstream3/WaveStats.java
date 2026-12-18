// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_7e80d459d5d2a2d584cb2e05cc2d12ba68607d24b4207d6025c00006b8dd862c
// Class: com.lagradost.cloudstream3.WaveStats

// --- Fields ---
// long HEARTBEAT_MS = {"type":"long","value":"240000"};
// com.lagradost.cloudstream3.WaveStats INSTANCE;
// java.lang.String KEY_ID = {"type":"string","value":"iid"};
// java.lang.String KEY_KIND = {"type":"string","value":"kind"};
// java.lang.String KEY_LAST_OPEN = {"type":"string","value":"last_open"};
// long OPEN_INTERVAL_MS = {"type":"long","value":"600000"};
// java.lang.String PREFS = {"type":"string","value":"wavestream_stats"};
// android.content.Context appCtx;
// android.os.Handler handler;
// com.lagradost.cloudstream3.WaveStats$heartbeat$1 heartbeat;

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_a9cc38e8d5b598adcdba84607841f3eb43bffa245d6a32b45091f6ed8a1d3eea)
.method static constructor <clinit>()V
    .registers 2

    new-instance v0, Lcom/lagradost/cloudstream3/WaveStats;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/WaveStats;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/WaveStats;->INSTANCE:Lcom/lagradost/cloudstream3/WaveStats;

    .line 24
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    sput-object v0, Lcom/lagradost/cloudstream3/WaveStats;->handler:Landroid/os/Handler;

    .line 26
    new-instance v0, Lcom/lagradost/cloudstream3/WaveStats$heartbeat$1;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/WaveStats$heartbeat$1;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/WaveStats;->heartbeat:Lcom/lagradost/cloudstream3/WaveStats$heartbeat$1;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=java, evidence=ev_0ed152dcab56ed4485d0d9d4473d583d0888428b1908c43bbe5c7346e613bfa7)
    private WaveStats() {
    }

// Method: ad(android.content.Context, java.lang.String, java.lang.String, java.lang.String): void (overload=0, repr=java, evidence=ev_caad0165579facb03a23e397e6d6ea1f6d222bc5726844d2f465181a0aaf5418)
    public final void ad(Context ctx, String breakId, String placement, String step) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(breakId, "breakId");
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(step, "step");
        if (ctx == null || (applicationContext = ctx.getApplicationContext()) == null || !RemoteConfig.INSTANCE.current(applicationContext).flag("stats", true)) {
            return;
        }
        String strUrl = WaveApi.INSTANCE.url(applicationContext, "/v1/ad");
        String string = new JSONObject().put(CmcdData.OBJECT_TYPE_INIT_SEGMENT, installId(applicationContext)).put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, breakId).put("p", placement).put(CmcdData.STREAMING_FORMAT_SS, step).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        post(strUrl, bytes);
    }

// Method: installId(android.content.Context): java.lang.String (overload=0, repr=java, evidence=ev_38dada649037fabd4b7ec335e7db511b799b2a0c43f4fa9053a9179df5bec4e3)
    private final String installId(Context ctx) {
        SharedPreferences sharedPreferences = ctx.getSharedPreferences(PREFS, 0);
        String string = sharedPreferences.getString(KEY_ID, null);
        if (string != null) {
            return string;
        }
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        String strJoinToString$default = ArraysKt.joinToString$default(bArr, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.lagradost.cloudstream3.WaveStats$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WaveStats.installId$lambda$2(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
        sharedPreferences.edit().putString(KEY_ID, strJoinToString$default).putString(KEY_KIND, installKind(ctx)).apply();
        return strJoinToString$default;
    }

// Method: installId$lambda$2(byte): java.lang.CharSequence (overload=0, repr=java, evidence=ev_ae7bd146a520f62de026cadcfd407419b98a383365c16e1b7c710d885b6a68f2)
    static final CharSequence installId$lambda$2(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

// Method: installKind(android.content.Context): java.lang.String (overload=0, repr=java, evidence=ev_eb70040d53a7da87c0b7e0a60553a89495a0c55bb639cd909b4c334cff5d6b11)
    private final String installKind(Context ctx) {
        Object objM9002constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            WaveStats waveStats = this;
            PackageInfo packageInfo = ctx.getPackageManager().getPackageInfo(ctx.getPackageName(), 0);
            objM9002constructorimpl = Result.m9002constructorimpl(packageInfo.lastUpdateTime - packageInfo.firstInstallTime > 60000 ? "u" : "n");
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9002constructorimpl = Result.m9002constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9008isFailureimpl(objM9002constructorimpl)) {
            objM9002constructorimpl = "";
        }
        return (String) objM9002constructorimpl;
    }

// Method: newBreakId(): java.lang.String (overload=0, repr=java, evidence=ev_8ecdd7169b4ffb8d3bbd64a8b669148d58394407c6c830dbdba8755667078507)
    public final String newBreakId() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        return ArraysKt.joinToString$default(bArr, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.lagradost.cloudstream3.WaveStats$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WaveStats.newBreakId$lambda$1(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

// Method: newBreakId$lambda$1(byte): java.lang.CharSequence (overload=0, repr=java, evidence=ev_f7a8fa83d4842662eeb4e36527910fa579288b4d5b1f6279ed10340c8a18d11b)
    static final CharSequence newBreakId$lambda$1(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

// Method: onBackground(): void (overload=0, repr=java, evidence=ev_e8911cdb23e9d1a03cf1c635399f6896bbcdbf727d18a427b72c5235ebb2ece4)
    public final void onBackground() {
        handler.removeCallbacks(heartbeat);
    }

// Method: onForeground(android.content.Context): void (overload=0, repr=java, evidence=ev_9252b5a10d25cfa62345da9dcbe7b2432a5f1e4bba520de25e7158fd72cffdd1)
    public final void onForeground(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context applicationContext = ctx.getApplicationContext();
        appCtx = applicationContext;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(PREFS, 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - sharedPreferences.getLong(KEY_LAST_OPEN, 0L) > 600000) {
            sharedPreferences.edit().putLong(KEY_LAST_OPEN, jCurrentTimeMillis).apply();
            Intrinsics.checkNotNull(applicationContext);
            send(applicationContext, TtmlNode.TEXT_EMPHASIS_MARK_OPEN);
        } else {
            Intrinsics.checkNotNull(applicationContext);
            send(applicationContext, CampaignEx.JSON_KEY_HB);
        }
        Handler handler2 = handler;
        WaveStats$heartbeat$1 waveStats$heartbeat$1 = heartbeat;
        handler2.removeCallbacks(waveStats$heartbeat$1);
        handler2.postDelayed(waveStats$heartbeat$1, HEARTBEAT_MS);
    }

// Method: play(android.content.Context): void (overload=0, repr=java, evidence=ev_f1afe49df26799a84e7316d1b31730e8be7f02aa89e16675f2c08c8b962ceaba)
    public final void play(Context ctx) {
        Context applicationContext;
        if (ctx == null || (applicationContext = ctx.getApplicationContext()) == null) {
            return;
        }
        INSTANCE.send(applicationContext, "play");
    }

// Method: post(java.lang.String, byte[]): void (overload=0, repr=java, evidence=ev_88b100e9ae3a52752019b3c6ee2b796f594c6a30b7c893098dabfe0a5185dac4)
    private final void post(final String url, final byte[] body) {
        Thread thread = new Thread(new Runnable() { // from class: com.lagradost.cloudstream3.WaveStats$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                WaveHttp.INSTANCE.postJson(url, body);
            }
        });
        thread.setDaemon(true);
        thread.start();
    }

// Method: post$lambda$0(java.lang.String, byte[]): void (overload=0, repr=smali, evidence=ev_73e43e64431ea79e59aadabec6a70b8afe13aa38a07d5c51d03766b45efd3ed8)
.method static final post$lambda$0(Ljava/lang/String;[B)V
    .registers 3

    .line 106
    sget-object v0, Lcom/lagradost/cloudstream3/WaveHttp;->INSTANCE:Lcom/lagradost/cloudstream3/WaveHttp;

    invoke-virtual {v0, p0, p1}, Lcom/lagradost/cloudstream3/WaveHttp;->postJson(Ljava/lang/String;[B)I

    return-void
.end method

// Method: send(android.content.Context, java.lang.String): void (overload=0, repr=java, evidence=ev_18865116d1d2d95ec0e495c13b6c2e63be8cf44f1a673b3191b7e21a44d678ae)
    /* JADX INFO: Access modifiers changed from: private */
    public final void send(Context ctx, String event) {
        if (RemoteConfig.INSTANCE.current(ctx).flag("stats", true)) {
            JSONObject jSONObjectPut = new JSONObject().put(CmcdData.OBJECT_TYPE_INIT_SEGMENT, installId(ctx)).put("v", 87).put("p", AdLockActivity.INSTANCE.isTvDevice(ctx) ? "tv" : HintConstants.AUTOFILL_HINT_PHONE).put("e", event);
            String string = ctx.getSharedPreferences(PREFS, 0).getString(KEY_KIND, "");
            JSONObject jSONObjectPut2 = jSONObjectPut.put(CampaignEx.JSON_KEY_AD_K, string != null ? string : "");
            String strAdGroup = WaveAds.INSTANCE.adGroup(ctx);
            if (strAdGroup != null) {
                jSONObjectPut2.put("g", strAdGroup);
            }
            String string2 = jSONObjectPut2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            byte[] bytes = string2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            post(WaveApi.INSTANCE.url(ctx, "/v1/ev"), bytes);
        }
    }
