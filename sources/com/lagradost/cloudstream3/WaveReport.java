// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_a22eaf4b58ed2db5a042d22284adb90048a61111f9f2cd93b9801f4acbd62109
// Class: com.lagradost.cloudstream3.WaveReport

// --- Fields ---
// com.lagradost.cloudstream3.WaveReport INSTANCE;
// int MAX_PER_DAY = {"type":"int","value":30};
// java.lang.String PREFS = {"type":"string","value":"wavestream_report"};
// long SAME_KEY_INTERVAL_MS = {"type":"long","value":"1800000"};

// --- Inner Classes ---
// com.lagradost.cloudstream3.WaveReport.Kind

// Method: <clinit>(): void (overload=0, repr=null, evidence=ev_bebb49936aff112be0a923d5d17d003e4c5572409c9d87162d522f4da182fcd8)
// [unavailable]

// Method: <init>(): void (overload=0, repr=java, evidence=ev_71d3c51d71314dba9bda236ea12913248d635e43a7dd52d7d80390adba88fa90)
    private WaveReport() {
    }

// Method: providerFailed(android.content.Context, java.lang.String, com.lagradost.cloudstream3.WaveReport$Kind): void (overload=0, repr=java, evidence=ev_f6969c842a95c6f0aa39d40c0cce93565494305c7e839455d56e8667abba9704)
    public final void providerFailed(Context ctx, String provider, Kind kind) {
        String string;
        String strTake;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (provider == null || (string = StringsKt.trim((CharSequence) provider).toString()) == null || (strTake = StringsKt.take(string, 60)) == null) {
            return;
        }
        if (strTake.length() <= 0) {
            strTake = null;
        }
        if (strTake != null && RemoteConfig.INSTANCE.current(ctx).getErrorHelp().getReport()) {
            SharedPreferences sharedPreferences = ctx.getApplicationContext().getSharedPreferences(PREFS, 0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis / 86400000;
            String str = "last_" + kind.getWire() + '_' + strTake;
            if (jCurrentTimeMillis - sharedPreferences.getLong(str, 0L) < SAME_KEY_INTERVAL_MS) {
                return;
            }
            int i = sharedPreferences.getLong("day", -1L) == j ? sharedPreferences.getInt(PeertubeParsingHelper.COUNT_KEY, 0) : 0;
            if (i >= 30) {
                return;
            }
            sharedPreferences.edit().putLong(str, jCurrentTimeMillis).putLong("day", j).putInt(PeertubeParsingHelper.COUNT_KEY, i + 1).apply();
            String string2 = new JSONObject().put("v", 87).put("p", strTake).put(CampaignEx.JSON_KEY_AD_K, kind.getWire()).toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            final byte[] bytes = string2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            final String strUrl = WaveApi.INSTANCE.url(ctx, "/v1/report");
            Thread thread = new Thread(new Runnable() { // from class: com.lagradost.cloudstream3.WaveReport$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    WaveHttp.INSTANCE.postJson(strUrl, bytes);
                }
            });
            thread.setDaemon(true);
            thread.start();
        }
    }

// Method: providerFailed$lambda$1(java.lang.String, byte[]): void (overload=0, repr=smali, evidence=ev_be929e021b5c2da570bf471bc6388663eb422edfbd742a4be28b372de9f019da)
.method static final providerFailed$lambda$1(Ljava/lang/String;[B)V
    .registers 3

    .line 35
    sget-object v0, Lcom/lagradost/cloudstream3/WaveHttp;->INSTANCE:Lcom/lagradost/cloudstream3/WaveHttp;

    invoke-virtual {v0, p0, p1}, Lcom/lagradost/cloudstream3/WaveHttp;->postJson(Ljava/lang/String;[B)I

    return-void
.end method
