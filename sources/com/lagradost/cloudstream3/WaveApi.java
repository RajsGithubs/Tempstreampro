// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_0c15bdedea81c9dd828f14a36ffc42303d79124fd6d838b081e02d851d290c89
// Class: com.lagradost.cloudstream3.WaveApi

// --- Fields ---
// java.util.List<java.lang.String> BUILT_IN_BASES;
// java.util.List<java.lang.String> BUILT_IN_MIRRORS;
// com.lagradost.cloudstream3.WaveApi INSTANCE;
// java.lang.String KEY_ACTIVE = {"type":"string","value":"active"};
// int MAX_FROM_CONFIG = {"type":"int","value":6};
// java.lang.String PREFS = {"type":"string","value":"wavestream_api"};
// java.lang.String TAG = {"type":"string","value":"WaveApi"};
// java.lang.String active;
// java.util.List<java.lang.String> configBases;
// java.util.List<java.lang.String> configMirrors;

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_8a4c5d2574ee8cf4fbe55132df567f44cb57192d3ce57d420bf92391896a2a11)
.method static constructor <clinit>()V
    .registers 2

    new-instance v0, Lcom/lagradost/cloudstream3/WaveApi;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/WaveApi;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/WaveApi;->INSTANCE:Lcom/lagradost/cloudstream3/WaveApi;

    .line 21
    const-string v0, "https://api.wavestream.lol"

    const-string v1, "https://api.wavestream.cc"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/WaveApi;->BUILT_IN_BASES:Ljava/util/List;

    .line 24
    const-string v0, "https://wavestream.lol/cfg/config.json"

    .line 25
    const-string v1, "https://wavestream-website.rukoy.workers.dev/cfg/config.json"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    .line 23
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/WaveApi;->BUILT_IN_MIRRORS:Ljava/util/List;

    .line 31
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/WaveApi;->configBases:Ljava/util/List;

    .line 32
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/WaveApi;->configMirrors:Ljava/util/List;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=java, evidence=ev_fbd155220620e17def496dbec2df460b2c521aa0e7d5700fa099923a7d277701)
    private WaveApi() {
    }

// Method: activeBase(android.content.Context): java.lang.String (overload=0, repr=java, evidence=ev_74b14cd972acf9893cf603cbd61cf7bea294a45d04a3a95765e5fafa2d06add8)
    private final String activeBase(Context ctx) {
        String str = active;
        if (str != null) {
            return str;
        }
        String str2 = null;
        String string = prefs(ctx).getString(KEY_ACTIVE, null);
        if (string != null && INSTANCE.trustedBases().contains(string)) {
            str2 = string;
        }
        active = str2;
        return str2;
    }

// Method: bases(android.content.Context): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_3cf7fcaaf88ee952dbd6bbb76a9efeb8b2b8b4f6d4f577e7a3ac8181e682c5bd)
    public final List<String> bases(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return CollectionsKt.distinct(CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull(activeBase(ctx)), (Iterable) trustedBases()));
    }

// Method: configSources(android.content.Context): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_c44f948ac14579ba5bce7799d0053116ff1892a491ee7b83e2b7d48bd572a009)
    public final List<String> configSources(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        List<String> listBases = bases(ctx);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listBases, 10));
        Iterator<T> it = listBases.iterator();
        while (it.hasNext()) {
            arrayList.add(((String) it.next()) + "/v1/config");
        }
        return CollectionsKt.plus((Collection) arrayList, (Iterable) CollectionsKt.distinct(CollectionsKt.plus((Collection) configMirrors, (Iterable) BUILT_IN_MIRRORS)));
    }

// Method: isTrustedApkUrl(java.lang.String): boolean (overload=0, repr=java, evidence=ev_b35df202e8e806ce7f993a6e3a52007011b125a098179a2f482bda30bffa2f8d)
    public final boolean isTrustedApkUrl(String url) {
        Object objM9002constructorimpl;
        Intrinsics.checkNotNullParameter(url, "url");
        if (!StringsKt.startsWith$default(url, Utils.HTTPS, false, 2, (Object) null) || url.length() >= 1024) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            WaveApi waveApi = this;
            String host = new URL(url).getHost();
            Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
            objM9002constructorimpl = Result.m9002constructorimpl(Boolean.valueOf(!StringsKt.isBlank(host)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9002constructorimpl = Result.m9002constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9008isFailureimpl(objM9002constructorimpl)) {
            objM9002constructorimpl = false;
        }
        return ((Boolean) objM9002constructorimpl).booleanValue();
    }

// Method: markWorking(android.content.Context, java.lang.String): void (overload=0, repr=java, evidence=ev_df1f97ad0daf8a81e645499c3095e657b315e76bdfb05596f23d5f28c9a3c20a)
    public final void markWorking(Context ctx, String source) {
        Object obj;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(source, "source");
        Iterator<T> it = trustedBases().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (StringsKt.startsWith$default(source, ((String) next) + '/', false, 2, (Object) null)) {
                obj = next;
                break;
            }
        }
        String str = (String) obj;
        if (str == null || Intrinsics.areEqual(str, active)) {
            return;
        }
        active = str;
        prefs(ctx).edit().putString(KEY_ACTIVE, str).apply();
        Log.i(TAG, "using " + str);
    }

// Method: origin(java.lang.String): java.lang.String (overload=0, repr=java, evidence=ev_04e299765fbb6526e3043433ed7e35c488ce7c44426aff57c086afdf319a23c3)
    private final String origin(String s) {
        Object objM9002constructorimpl;
        String host;
        try {
            Result.Companion companion = Result.INSTANCE;
            WaveApi waveApi = this;
            URL url = new URL(StringsKt.trim((CharSequence) s).toString());
            if (Intrinsics.areEqual(url.getProtocol(), ProxyConfig.MATCH_HTTPS) && url.getPort() == -1 && (host = url.getHost()) != null && !StringsKt.isBlank(host)) {
                String path = url.getPath();
                if (path == null || path.length() == 0 || Intrinsics.areEqual(url.getPath(), "/")) {
                    if (url.getQuery() == null) {
                        StringBuilder sb = new StringBuilder(Utils.HTTPS);
                        String host2 = url.getHost();
                        Intrinsics.checkNotNullExpressionValue(host2, "getHost(...)");
                        String lowerCase = host2.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        sb.append(lowerCase);
                        objM9002constructorimpl = Result.m9002constructorimpl(sb.toString());
                        return (String) (Result.m9008isFailureimpl(objM9002constructorimpl) ? null : objM9002constructorimpl);
                    }
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9002constructorimpl = Result.m9002constructorimpl(ResultKt.createFailure(th));
        }
    }

// Method: parseBases(org.json.JSONObject): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_7f1964b00309ec16275e456aa9f073d09ea96b00f1a1dd9aa19c467992beb55b)
    public final List<String> parseBases(JSONObject api) {
        List<String> listStrings = strings(api != null ? api.optJSONArray("bases") : null);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listStrings.iterator();
        while (it.hasNext()) {
            String strOrigin = origin((String) it.next());
            if (strOrigin != null) {
                arrayList.add(strOrigin);
            }
        }
        return CollectionsKt.take(CollectionsKt.distinct(arrayList), 6);
    }

// Method: parseMirrors(org.json.JSONObject): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_164aeff16e193f0af2faf8b3126253d8b2ff3703256655b09b77f84f23ed5b5a)
    public final List<String> parseMirrors(JSONObject api) {
        Object objM9002constructorimpl;
        List<String> listStrings = strings(api != null ? api.optJSONArray("config_mirrors") : null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listStrings) {
            String str = (String) obj;
            if (StringsKt.startsWith$default(str, Utils.HTTPS, false, 2, (Object) null) && str.length() < 512) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM9002constructorimpl = Result.m9002constructorimpl(new URL(str));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9002constructorimpl = Result.m9002constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9009isSuccessimpl(objM9002constructorimpl)) {
                    arrayList.add(obj);
                }
            }
        }
        return CollectionsKt.take(CollectionsKt.distinct(arrayList), 6);
    }

// Method: prefs(android.content.Context): android.content.SharedPreferences (overload=0, repr=java, evidence=ev_27736f7ac6f4fd3e8d7d683463811c6c22437b28b4c4d6f65fd575309fbdc925)
    private final SharedPreferences prefs(Context ctx) {
        return ctx.getApplicationContext().getSharedPreferences(PREFS, 0);
    }

// Method: setFromConfig(java.util.List<java.lang.String>, java.util.List<java.lang.String>): void (overload=0, repr=java, evidence=ev_5e45b304f08d0886289d1e9db6185771f7f9cf3a785298a4d2409e1091a43ff4)
    public final void setFromConfig(List<String> bases, List<String> mirrors) {
        Intrinsics.checkNotNullParameter(bases, "bases");
        Intrinsics.checkNotNullParameter(mirrors, "mirrors");
        configBases = bases;
        configMirrors = mirrors;
    }

// Method: strings(org.json.JSONArray): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_11dfb5c9405e332ce2bd1a328ea552cad0d2bff98795e0a06b1054e0e1febbfb)
    private final List<String> strings(JSONArray jSONArray) {
        if (jSONArray == null) {
            return CollectionsKt.emptyList();
        }
        IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            String strOptString = jSONArray.optString(((IntIterator) it).nextInt(), null);
            if (strOptString != null) {
                arrayList.add(strOptString);
            }
        }
        return arrayList;
    }

// Method: trustedBases(): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_b90a5496c578559e25f8d101575db1c8b881c8111117cd896fcf1222f710c305)
    public final List<String> trustedBases() {
        return CollectionsKt.distinct(CollectionsKt.plus((Collection) configBases, (Iterable) BUILT_IN_BASES));
    }

// Method: url(android.content.Context, java.lang.String): java.lang.String (overload=0, repr=java, evidence=ev_0f79127de5bf958c40e9798aa82644a13f893859db030862830f67c300b24c15)
    public final String url(Context ctx, String path) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = new StringBuilder();
        String strActiveBase = activeBase(ctx);
        if (strActiveBase == null) {
            strActiveBase = (String) CollectionsKt.first((List) trustedBases());
        }
        sb.append(strActiveBase);
        sb.append(path);
        return sb.toString();
    }
