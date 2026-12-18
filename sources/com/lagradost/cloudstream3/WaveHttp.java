// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_dfe4dabd162b9ce2273a1559d276a5882606bd0ced6bbc50d7e661ed31bbeb30
// Class: com.lagradost.cloudstream3.WaveHttp

// --- Fields ---
// long AVOID_SYSTEM_MS = {"type":"long","value":"1800000"};
// com.lagradost.cloudstream3.WaveHttp INSTANCE;
// java.lang.String TAG = {"type":"string","value":"WaveHttp"};
// kotlin.Lazy doh$delegate;
// kotlin.Lazy dohLong$delegate;
// kotlin.Lazy probe$delegate;
// kotlin.Lazy system$delegate;
// j$.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> systemFailedAt;
// kotlin.Lazy systemLong$delegate;

// Method: $r8$lambda$RaOf_YXJVevAitJN4KrJYAL3DvA(okhttp3.Response): boolean (overload=0, repr=smali, evidence=ev_25569c8c4febc42ba9369953f3e805d0df390a6627d70624ca7069752e77a9d6)
.method public static synthetic $r8$lambda$RaOf_YXJVevAitJN4KrJYAL3DvA(Lokhttp3/Response;)Z
    .registers 1

    invoke-static {p0}, Lcom/lagradost/cloudstream3/WaveHttp;->internetWorks$lambda$0$0(Lokhttp3/Response;)Z

    move-result p0

    return p0
.end method

// Method: $r8$lambda$lkqjIbn8fMpcp131q_1vPVNSMRs(okhttp3.Response): int (overload=0, repr=smali, evidence=ev_39bdad07c72d76fd36deb8da874a2f5aeb3446134ee95021011c2f66ab0e010a)
.method public static synthetic $r8$lambda$lkqjIbn8fMpcp131q_1vPVNSMRs(Lokhttp3/Response;)I
    .registers 1

    invoke-static {p0}, Lcom/lagradost/cloudstream3/WaveHttp;->postJson$lambda$0$0(Lokhttp3/Response;)I

    move-result p0

    return p0
.end method

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_a6ff285da9d6dbdedcc5c5e027f9dd94f0fbe2bf6ceb5e972efe30e2bab1ccba)
.method static constructor <clinit>()V
    .registers 1

    new-instance v0, Lcom/lagradost/cloudstream3/WaveHttp;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/WaveHttp;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/WaveHttp;->INSTANCE:Lcom/lagradost/cloudstream3/WaveHttp;

    .line 32
    new-instance v0, Lcom/lagradost/cloudstream3/WaveHttp$$ExternalSyntheticLambda0;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/WaveHttp$$ExternalSyntheticLambda0;-><init>()V

    invoke-static {v0}, Lkotlin/LazyKt;->lazy(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/WaveHttp;->system$delegate:Lkotlin/Lazy;

    .line 33
    new-instance v0, Lcom/lagradost/cloudstream3/WaveHttp$$ExternalSyntheticLambda1;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/WaveHttp$$ExternalSyntheticLambda1;-><init>()V

    invoke-static {v0}, Lkotlin/LazyKt;->lazy(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/WaveHttp;->doh$delegate:Lkotlin/Lazy;

    .line 41
    new-instance v0, Lcom/lagradost/cloudstream3/WaveHttp$$ExternalSyntheticLambda2;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/WaveHttp$$ExternalSyntheticLambda2;-><init>()V

    invoke-static {v0}, Lkotlin/LazyKt;->lazy(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/WaveHttp;->systemLong$delegate:Lkotlin/Lazy;

    .line 42
    new-instance v0, Lcom/lagradost/cloudstream3/WaveHttp$$ExternalSyntheticLambda3;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/WaveHttp$$ExternalSyntheticLambda3;-><init>()V

    invoke-static {v0}, Lkotlin/LazyKt;->lazy(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/WaveHttp;->dohLong$delegate:Lkotlin/Lazy;

    .line 74
    new-instance v0, Lj$/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Lj$/util/concurrent/ConcurrentHashMap;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/WaveHttp;->systemFailedAt:Lj$/util/concurrent/ConcurrentHashMap;

    .line 79
    new-instance v0, Lcom/lagradost/cloudstream3/WaveHttp$$ExternalSyntheticLambda4;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/WaveHttp$$ExternalSyntheticLambda4;-><init>()V

    invoke-static {v0}, Lkotlin/LazyKt;->lazy(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/WaveHttp;->probe$delegate:Lkotlin/Lazy;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=java, evidence=ev_7eabd68508cc678f26ee4110701ece4466a7819e7c2f5d225f4051012c451190)
    private WaveHttp() {
    }

// Method: base(long, long): okhttp3.OkHttpClient$Builder (overload=0, repr=java, evidence=ev_01ee7dc7561f926d56734fe51dc97236e3ad212012fbcccbbd0a54ecdb3db655)
    private final OkHttpClient.Builder base(long connectS, long readS) {
        return new OkHttpClient.Builder().connectTimeout(connectS, TimeUnit.SECONDS).readTimeout(readS, TimeUnit.SECONDS).followRedirects(false).followSslRedirects(false).retryOnConnectionFailure(true);
    }

// Method: dohLong_delegate$lambda$0(): java.util.List (overload=0, repr=java, evidence=ev_425b6ffe5af83de55edb9c1cf615a3b2d443ee46f5af8c0843130edd8b384e62)
    static final List dohLong_delegate$lambda$0() {
        List<Pair<String, OkHttpClient>> doh2 = INSTANCE.getDoh();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(doh2, 10));
        Iterator<T> it = doh2.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(TuplesKt.to((String) pair.component1(), ((OkHttpClient) pair.component2()).newBuilder().readTimeout(30L, TimeUnit.SECONDS).build()));
        }
        return arrayList;
    }

// Method: doh_delegate$lambda$0(): java.util.List (overload=0, repr=java, evidence=ev_ce1976568430f4a3884fc3e6336cb5fa3fb9e867025f31a14a67b451012d7ee4)
    static final List doh_delegate$lambda$0() {
        WaveHttp waveHttp = INSTANCE;
        return CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("google", DohProvidersKt.addGoogleDns(waveHttp.base(10L, 15L)).build()), TuplesKt.to("cloudflare", DohProvidersKt.addCloudFlareDns(waveHttp.base(10L, 15L)).build())});
    }

// Method: execute(okhttp3.Request, boolean, kotlin.jvm.functions.Function1<? super okhttp3.Response, ? extends T>): T (overload=0, repr=java, evidence=ev_21b681201c137a26f3c45edfba3abb867da2ac247197b5cbd9a5b1d3946a3985)
    public final <T> T execute(Request request, boolean z, Function1<? super Response, ? extends T> use) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(use, "use");
        String strHost = request.url().host();
        Pair pair = TuplesKt.to("system", z ? getSystemLong() : getSystem());
        List<Pair<String, OkHttpClient>> dohLong2 = z ? getDohLong() : getDoh();
        Long l = systemFailedAt.get(strHost);
        Iterator it = ((l != null ? l.longValue() : 0L) > System.currentTimeMillis() - AVOID_SYSTEM_MS ? CollectionsKt.plus((Collection<? extends Pair>) dohLong2, pair) : CollectionsKt.plus((Collection) CollectionsKt.listOf(pair), (Iterable) dohLong2)).iterator();
        IOException e = null;
        while (it.hasNext()) {
            Pair pair2 = (Pair) it.next();
            String str = (String) pair2.component1();
            try {
                Response responseExecute = ((OkHttpClient) pair2.component2()).newCall(request).execute();
                if (Intrinsics.areEqual(str, "system")) {
                    systemFailedAt.remove(strHost);
                }
                Response response = responseExecute;
                try {
                    T tInvoke = use.invoke(response);
                    CloseableKt.closeFinally(response, null);
                    return tInvoke;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(response, th);
                        throw th2;
                    }
                }
            } catch (IOException e2) {
                e = e2;
                Log.w(TAG, strHost + " via " + str + " DNS failed: " + e.getClass().getSimpleName());
                if (Intrinsics.areEqual(str, "system")) {
                    systemFailedAt.put(strHost, Long.valueOf(System.currentTimeMillis()));
                }
            }
        }
        if (e != null) {
            throw e;
        }
        throw new IOException("no client");
    }

// Method: execute$default(com.lagradost.cloudstream3.WaveHttp, okhttp3.Request, boolean, kotlin.jvm.functions.Function1, int, java.lang.Object): java.lang.Object (overload=0, repr=java, evidence=ev_14b0aa1e06b3c0b9adfdcc3f5c77f15232dc53aaf506149b52abaa32a0e2e18f)
    public static /* synthetic */ Object execute$default(WaveHttp waveHttp, Request request, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return waveHttp.execute(request, z, function1);
    }

// Method: get(java.lang.String, java.util.Map<java.lang.String, java.lang.String>): okhttp3.Request (overload=0, repr=java, evidence=ev_7b3a198b382f21c83859cd81f4ba9de5f4fbda655a56396f8e657193e6f24645)
    public final Request get(String url, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Request.Builder builderUrl = new Request.Builder().url(url);
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            builderUrl.header(entry.getKey(), entry.getValue());
        }
        return builderUrl.get().build();
    }

// Method: get$default(com.lagradost.cloudstream3.WaveHttp, java.lang.String, java.util.Map, int, java.lang.Object): okhttp3.Request (overload=0, repr=java, evidence=ev_8ad624035ba468cbde67c982b257ef436f12293b608dfd4d750afc7f6111a833)
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Request get$default(WaveHttp waveHttp, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        return waveHttp.get(str, map);
    }

// Method: getDoh(): java.util.List<kotlin.Pair<java.lang.String, okhttp3.OkHttpClient>> (overload=0, repr=java, evidence=ev_0661949ce989f6ec0413bed9562004a06b9d444cb1033e9f9c38291d5edb6597)
    private final List<Pair<String, OkHttpClient>> getDoh() {
        return (List) doh.getValue();
    }

// Method: getDohLong(): java.util.List<kotlin.Pair<java.lang.String, okhttp3.OkHttpClient>> (overload=0, repr=java, evidence=ev_e42a158ab0039730153ed76e60af8e92df41ce630414b459bfab70ee8fc1f0f9)
    private final List<Pair<String, OkHttpClient>> getDohLong() {
        return (List) dohLong.getValue();
    }

// Method: getProbe(): okhttp3.OkHttpClient (overload=0, repr=java, evidence=ev_031d03341cb6e8a8974ff950e9b4dce977756f4b0908ae377c948295cd2eac20)
    private final OkHttpClient getProbe() {
        return (OkHttpClient) probe.getValue();
    }

// Method: getSystem(): okhttp3.OkHttpClient (overload=0, repr=java, evidence=ev_27ff98c11648addf7c47b87b9a6379b080ed5c1186f14c2a1dee8ea5e1814f68)
    private final OkHttpClient getSystem() {
        return (OkHttpClient) system.getValue();
    }

// Method: getSystemLong(): okhttp3.OkHttpClient (overload=0, repr=java, evidence=ev_d56507be10722b1f2dbf5a0fc8c80560a481d5cbcd580069f119471fb3160b1f)
    private final OkHttpClient getSystemLong() {
        return (OkHttpClient) systemLong.getValue();
    }

// Method: internetWorks(): boolean (overload=0, repr=java, evidence=ev_03ead41a7e2c02b8e9476a38167ada951e2df0d5ff4aa2b3e97b773e73646c4d)
    public final boolean internetWorks() {
        Object objM9002constructorimpl;
        if (!reachable("https://connectivitycheck.gstatic.com/generate_204")) {
            try {
                Result.Companion companion = Result.INSTANCE;
                WaveHttp waveHttp = this;
                Boolean bool = (Boolean) execute$default(this, get$default(this, "https://www.google.com/generate_204", null, 2, null), false, new Function1() { // from class: com.lagradost.cloudstream3.WaveHttp$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(WaveHttp.internetWorks$lambda$0$0((Response) obj));
                    }
                }, 2, null);
                bool.booleanValue();
                objM9002constructorimpl = Result.m9002constructorimpl(bool);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9002constructorimpl = Result.m9002constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9008isFailureimpl(objM9002constructorimpl)) {
                objM9002constructorimpl = false;
            }
            if (!((Boolean) objM9002constructorimpl).booleanValue()) {
                return false;
            }
        }
        return true;
    }

// Method: internetWorks$lambda$0$0(okhttp3.Response): boolean (overload=0, repr=java, evidence=ev_a4441713d1f1a5f0a081da2175175c61a19116b4357e2e4d7d86c9af63d15e6c)
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean internetWorks$lambda$0$0(Response it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int iCode = it.code();
        return 200 <= iCode && iCode < 400;
    }

// Method: postJson(java.lang.String, byte[]): int (overload=0, repr=java, evidence=ev_328aaa4468de866b94a8bbc9574492c7b54f9e114718cad7416f69a6ed94bf3c)
    public final int postJson(String url, byte[] body) {
        Object objM9002constructorimpl;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(body, "body");
        try {
            Result.Companion companion = Result.INSTANCE;
            WaveHttp waveHttp = this;
            objM9002constructorimpl = Result.m9002constructorimpl(Integer.valueOf(((Number) execute$default(this, new Request.Builder().url(url).post(RequestBody.Companion.create$default(RequestBody.INSTANCE, body, MediaType.INSTANCE.get("application/json"), 0, 0, 6, (Object) null)).build(), false, new Function1() { // from class: com.lagradost.cloudstream3.WaveHttp$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(WaveHttp.postJson$lambda$0$0((Response) obj));
                }
            }, 2, null)).intValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9002constructorimpl = Result.m9002constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9008isFailureimpl(objM9002constructorimpl)) {
            objM9002constructorimpl = -1;
        }
        return ((Number) objM9002constructorimpl).intValue();
    }

// Method: postJson$lambda$0$0(okhttp3.Response): int (overload=0, repr=java, evidence=ev_203fbe9d530887426c63bf658cbebca3536e107ae3d874f473477c465191f320)
    /* JADX INFO: Access modifiers changed from: private */
    public static final int postJson$lambda$0$0(Response it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.code();
    }

// Method: probe_delegate$lambda$0(): okhttp3.OkHttpClient (overload=0, repr=smali, evidence=ev_a52ede3f7ed98a018717186c1a9bf03f780ee742dd823df691cef15826a826cd)
.method static final probe_delegate$lambda$0()Lokhttp3/OkHttpClient;
    .registers 3

    .line 79
    sget-object v0, Lcom/lagradost/cloudstream3/WaveHttp;->INSTANCE:Lcom/lagradost/cloudstream3/WaveHttp;

    const-wide/16 v1, 0x6

    invoke-direct {v0, v1, v2, v1, v2}, Lcom/lagradost/cloudstream3/WaveHttp;->base(JJ)Lokhttp3/OkHttpClient$Builder;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    move-result-object v0

    return-object v0
.end method

// Method: reachable(java.lang.String): boolean (overload=0, repr=java, evidence=ev_13a785d49a16b1b27a4846ff6914f02f72e8f7ac70076da49e5c9870f9f38305)
    public final boolean reachable(String url) {
        Object objM9002constructorimpl;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Result.Companion companion = Result.INSTANCE;
            WaveHttp waveHttp = this;
            Response responseExecute = getProbe().newCall(get$default(this, url, null, 2, null)).execute();
            try {
                boolean z = responseExecute.code() < 500;
                CloseableKt.closeFinally(responseExecute, null);
                objM9002constructorimpl = Result.m9002constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(responseExecute, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9002constructorimpl = Result.m9002constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m9008isFailureimpl(objM9002constructorimpl)) {
            objM9002constructorimpl = false;
        }
        return ((Boolean) objM9002constructorimpl).booleanValue();
    }

// Method: systemLong_delegate$lambda$0(): okhttp3.OkHttpClient (overload=0, repr=smali, evidence=ev_bf09c060efdc3fd48d3680b4ce938f46a6b759cdf0cad16e5a86c4803e79cd6e)
.method static final systemLong_delegate$lambda$0()Lokhttp3/OkHttpClient;
    .registers 4

    .line 41
    sget-object v0, Lcom/lagradost/cloudstream3/WaveHttp;->INSTANCE:Lcom/lagradost/cloudstream3/WaveHttp;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/WaveHttp;->getSystem()Lokhttp3/OkHttpClient;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/OkHttpClient;->newBuilder()Lokhttp3/OkHttpClient$Builder;

    move-result-object v0

    const-wide/16 v1, 0x1e

    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0, v1, v2, v3}, Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    move-result-object v0

    return-object v0
.end method

// Method: system_delegate$lambda$0(): okhttp3.OkHttpClient (overload=0, repr=smali, evidence=ev_b6b696d6df807aab7c1b82fb3a7ba78ac97a95fe90a172aed1ed76b48774afaa)
.method static final system_delegate$lambda$0()Lokhttp3/OkHttpClient;
    .registers 5

    .line 32
    sget-object v0, Lcom/lagradost/cloudstream3/WaveHttp;->INSTANCE:Lcom/lagradost/cloudstream3/WaveHttp;

    const-wide/16 v1, 0xa

    const-wide/16 v3, 0xf

    invoke-direct {v0, v1, v2, v3, v4}, Lcom/lagradost/cloudstream3/WaveHttp;->base(JJ)Lokhttp3/OkHttpClient$Builder;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    move-result-object v0

    return-object v0
.end method
