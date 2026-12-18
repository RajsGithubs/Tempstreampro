// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_5b70f6dfa3e4e94bcea14b0649b02c1d326e500b238da1b32553791c24d182ee
// Class: com.lagradost.cloudstream3.MainActivityKt

// --- Fields ---
// com.lagradost.nicehttp.Requests f84app;
// com.lagradost.nicehttp.Requests insecureApp;
// com.lagradost.cloudstream3.MainActivityKt$jacksonResponseParser$1 jacksonResponseParser;

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_556178c14fac6650b9001db249f6bafa4fba02a559ad27f75d4e31a717205a05)
.method static constructor <clinit>()V
    .registers 18

    .line 11
    new-instance v0, Lcom/lagradost/cloudstream3/MainActivityKt$jacksonResponseParser$1;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/MainActivityKt$jacksonResponseParser$1;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/MainActivityKt;->jacksonResponseParser:Lcom/lagradost/cloudstream3/MainActivityKt$jacksonResponseParser$1;

    .line 36
    new-instance v1, Lcom/lagradost/nicehttp/Requests;

    move-object v11, v0

    check-cast v11, Lcom/lagradost/nicehttp/ResponseParser;

    const/16 v12, 0xff

    const/4 v13, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    invoke-direct/range {v1 .. v13}, Lcom/lagradost/nicehttp/Requests;-><init>(Lokhttp3/OkHttpClient;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;ILjava/util/concurrent/TimeUnit;JLcom/lagradost/nicehttp/ResponseParser;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 37
    const-string v2, "user-agent"

    const-string v3, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/116.0.0.0 Safari/537.36"

    invoke-static {v2, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v4

    invoke-static {v4}, Lkotlin/collections/MapsKt;->mapOf(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v4

    invoke-virtual {v1, v4}, Lcom/lagradost/nicehttp/Requests;->setDefaultHeaders(Ljava/util/Map;)V

    .line 36
    sput-object v1, Lcom/lagradost/cloudstream3/MainActivityKt;->app:Lcom/lagradost/nicehttp/Requests;

    .line 44
    new-instance v5, Lcom/lagradost/nicehttp/Requests;

    move-object v15, v0

    check-cast v15, Lcom/lagradost/nicehttp/ResponseParser;

    const/16 v16, 0xff

    const/16 v17, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    invoke-direct/range {v5 .. v17}, Lcom/lagradost/nicehttp/Requests;-><init>(Lokhttp3/OkHttpClient;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;ILjava/util/concurrent/TimeUnit;JLcom/lagradost/nicehttp/ResponseParser;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 45
    invoke-static {v2, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, Lkotlin/collections/MapsKt;->mapOf(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    invoke-virtual {v5, v0}, Lcom/lagradost/nicehttp/Requests;->setDefaultHeaders(Ljava/util/Map;)V

    .line 44
    sput-object v5, Lcom/lagradost/cloudstream3/MainActivityKt;->insecureApp:Lcom/lagradost/nicehttp/Requests;

    return-void
.end method

// Method: getApp(): com.lagradost.nicehttp.Requests (overload=0, repr=java, evidence=ev_e693b459c9b86b48b33344980e18e4dd7ec7bb661b693f3756cc3ea62546b9d2)
    public static final Requests getApp() {
        return f84app;
    }

// Method: getInsecureApp(): com.lagradost.nicehttp.Requests (overload=0, repr=java, evidence=ev_ca62d9ee3a3f2f82b81fe525e7308d883c7e0fe1d14f6068e8917ca3ea0a728c)
    public static final Requests getInsecureApp() {
        return insecureApp;
    }

// Method: getInsecureApp$annotations(): void (overload=0, repr=java, evidence=ev_c5d14ba6876dd6f0dfcb2cce09e1813d3114661b210f08919bfe73257701820b)
    public static /* synthetic */ void getInsecureApp$annotations() {
    }

// Method: setApp(com.lagradost.nicehttp.Requests): void (overload=0, repr=java, evidence=ev_f99bc880259945365861540c85c6e4d467d5010e82b581206eb77dbf9771e527)
    public static final void setApp(Requests requests) {
        Intrinsics.checkNotNullParameter(requests, "<set-?>");
        f84app = requests;
    }

// Method: setInsecureApp(com.lagradost.nicehttp.Requests): void (overload=0, repr=java, evidence=ev_84573b32f20059759d988a066101c35ec585dcb612acbd0afd62daed47fa1e25)
    public static final void setInsecureApp(Requests requests) {
        Intrinsics.checkNotNullParameter(requests, "<set-?>");
        insecureApp = requests;
    }
