// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_65aaccd108800a0e90e87ccdcda520a6392f8c94e94460ca98af4ecdb88623b1
// Class: com.lagradost.cloudstream3.RemoteConfig

// --- Fields ---
// java.lang.String BACKUP_VERIFY_URL = {"type":"string","value":"https://wavestream-website.rukoy.workers.dev/verify/?u=1"};
// java.lang.String DEFAULT_TELEGRAM = {"type":"string","value":"https://t.me/+IUp3YSeVtr4xMDdl"};
// java.lang.String DEFAULT_VERIFY_URL = {"type":"string","value":"https://wavestream.lol/verify/?u=1"};
// java.lang.String DEFAULT_WEBSITE = {"type":"string","value":"https://wavestream.lol/"};
// com.lagradost.cloudstream3.RemoteConfig INSTANCE;
// java.lang.String KEY_BUCKET = {"type":"string","value":"rollout_bucket"};
// java.lang.String KEY_FETCHED_AT = {"type":"string","value":"fetched_at"};
// java.lang.String KEY_PAYLOAD = {"type":"string","value":"payload"};
// java.lang.String KEY_SEQ = {"type":"string","value":"seq"};
// int MAX_BODY_BYTES = {"type":"int","value":262144};
// long MIN_REFRESH_MS = {"type":"long","value":"300000"};
// java.lang.String PREFS = {"type":"string","value":"wavestream_remote"};
// java.util.List<java.lang.String> PUBLIC_KEYS_B64;
// java.lang.String TAG = {"type":"string","value":"RemoteConfig"};
// com.lagradost.cloudstream3.RemoteConfig$Config cached;
// java.lang.Object refreshLock;

// --- Inner Classes ---
// com.lagradost.cloudstream3.RemoteConfig.AdCode
// com.lagradost.cloudstream3.RemoteConfig.AdPlacement
// com.lagradost.cloudstream3.RemoteConfig.Ads
// com.lagradost.cloudstream3.RemoteConfig.Announcement
// com.lagradost.cloudstream3.RemoteConfig.Banner
// com.lagradost.cloudstream3.RemoteConfig.Block
// com.lagradost.cloudstream3.RemoteConfig.Config
// com.lagradost.cloudstream3.RemoteConfig.ContentFilter
// com.lagradost.cloudstream3.RemoteConfig.DefaultSetting
// com.lagradost.cloudstream3.RemoteConfig.ErrorHelp
// com.lagradost.cloudstream3.RemoteConfig.Extensions
// com.lagradost.cloudstream3.RemoteConfig.Target
// com.lagradost.cloudstream3.RemoteConfig.Update
// com.lagradost.cloudstream3.RemoteConfig.Verify

// Method: $r8$lambda$FK2Pu5IDbTzxjtiEB9ecWP12N7U(org.json.JSONObject, java.lang.String): kotlin.Pair (overload=0, repr=smali, evidence=ev_e1ae045e6656f1b3db803cacd3fb517725c882d33da9a0dce50558d512fa73ec)
.method public static synthetic $r8$lambda$FK2Pu5IDbTzxjtiEB9ecWP12N7U(Lorg/json/JSONObject;Ljava/lang/String;)Lkotlin/Pair;
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/RemoteConfig;->parse$lambda$14$0(Lorg/json/JSONObject;Ljava/lang/String;)Lkotlin/Pair;

    move-result-object p0

    return-object p0
.end method

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_0cfb86750d361c759f743e1ab041a665a05403e78dde319d1ba45f0ae2ea182c)
.method static constructor <clinit>()V
    .registers 2

    new-instance v0, Lcom/lagradost/cloudstream3/RemoteConfig;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/RemoteConfig;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/RemoteConfig;->INSTANCE:Lcom/lagradost/cloudstream3/RemoteConfig;

    .line 25
    const-string v0, "MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEKTX2MI8LckWI1lMSH52PbNzmR7ueDCa/WVIRQNy6nBdgXTg2CYe3bz8djY/MKkKVO3adryKQxk7yVFf74/6/pQ=="

    .line 26
    const-string v1, "MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEAtiRtJrIQpHR9PDwR2fhW7CWjXltirdKHBj58bd2q/JGHeRa9kaCbHLEEfbUSMRdVFA5G4+2LSCiyuHD6NTb8A=="

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    .line 24
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/RemoteConfig;->PUBLIC_KEYS_B64:Ljava/util/List;

    .line 239
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/RemoteConfig;->refreshLock:Ljava/lang/Object;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=java, evidence=ev_cae3da75b90cd470cb377b8654084c0211b9cb8afcf6dd902330e9c9eb7ab229)
    private RemoteConfig() {
    }

// Method: applyBlockedProviders(com.lagradost.cloudstream3.RemoteConfig$Config): void (overload=0, repr=java, evidence=ev_377bc665244182571000e8f59ff8997ca8942e3bf57c470f69bb404883719524)
    /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
    private final void applyBlockedProviders(Config cfg) {
        try {
            Result.Companion companion = Result.INSTANCE;
            RemoteConfig remoteConfig = this;
            Set<String> disabled = cfg.getExtensions().getDisabled();
            Log.i(TAG, "blocked providers: " + disabled.size());
            APIHolder.INSTANCE.setPreferredSources(CollectionsKt.listOf("NivinCNC"));
            APIHolder.INSTANCE.setBlockedNames(disabled);
            String currentHomePage = DataStoreHelper.INSTANCE.getCurrentHomePage();
            if (currentHomePage != null) {
                Set<String> set = disabled;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator<T> it = set.iterator();
                    while (it.hasNext()) {
                        boolean z = true;
                        if (StringsKt.equals((String) it.next(), currentHomePage, true)) {
                            DataStoreHelper dataStoreHelper = DataStoreHelper.INSTANCE;
                            String defaultProvider = cfg.getExtensions().getDefaultProvider();
                            if (defaultProvider != null) {
                                Set<String> set2 = disabled;
                                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                                    Iterator<T> it2 = set2.iterator();
                                    do {
                                        if (!it2.hasNext()) {
                                            z = false;
                                            break;
                                        }
                                    } while (!StringsKt.equals((String) it2.next(), defaultProvider, true));
                                } else {
                                    z = false;
                                    break;
                                }
                                Boolean.valueOf(z).getClass();
                                if (z) {
                                    defaultProvider = null;
                                }
                            } else {
                                defaultProvider = null;
                            }
                            dataStoreHelper.setCurrentHomePage(defaultProvider);
                            break;
                        }
                    }
                }
            }
            Result.m9002constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9002constructorimpl(ResultKt.createFailure(th));
        }
    }

// Method: applyServerLists(com.lagradost.cloudstream3.RemoteConfig$Config): void (overload=0, repr=java, evidence=ev_f5502d0cab55ecea9093a6bcf1a31572a5d6de98644f5a7cc359462bd8622661)
    private final void applyServerLists(Config cfg) {
        WaveApi.INSTANCE.setFromConfig(cfg.getApiBases(), cfg.getApiMirrors());
        RepositoryManager repositoryManager = RepositoryManager.INSTANCE;
        List<Pair<String, String>> repos = cfg.getExtensions().getRepos();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(repos, 10));
        Iterator<T> it = repos.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(new RepositoryData((String) pair.component1(), (String) pair.component2()));
        }
        repositoryManager.setConfigRepositories(arrayList);
    }

// Method: current(android.content.Context): com.lagradost.cloudstream3.RemoteConfig$Config (overload=0, repr=java, evidence=ev_217130473d23f386f18bce2338bdbec26ff5b7977c68a562b904919e5107bdb9)
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    public final Config current(Context ctx) {
        Config config;
        Object objM9002constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Config config2 = cached;
        if (config2 != null) {
            return config2;
        }
        String string = prefs(ctx).getString(KEY_PAYLOAD, null);
        if (string != null) {
            RemoteConfig remoteConfig = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9002constructorimpl = Result.m9002constructorimpl(remoteConfig.parse(new JSONObject(string)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9002constructorimpl = Result.m9002constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9005exceptionOrNullimpl = Result.m9005exceptionOrNullimpl(objM9002constructorimpl);
            if (thM9005exceptionOrNullimpl != null) {
                Log.w(TAG, "stored config unreadable: " + thM9005exceptionOrNullimpl);
            }
            config = (Config) (Result.m9008isFailureimpl(objM9002constructorimpl) ? null : objM9002constructorimpl);
            if (config == null) {
                config = parse(new JSONObject());
            }
        } else {
            config = parse(new JSONObject());
        }
        cached = config;
        applyServerLists(config);
        applyBlockedProviders(config);
        return config;
    }

// Method: download(java.lang.String): java.lang.String (overload=0, repr=java, evidence=ev_0a40d8f1ffdd9469140908e8aa2c47515b8c813bbf5c8fb8cec34379334b2b15)
    private final String download(String source) {
        return (String) WaveHttp.execute$default(WaveHttp.INSTANCE, WaveHttp.INSTANCE.get(source, MapsKt.mapOf(TuplesKt.to("Accept", "application/json"), TuplesKt.to("Cache-Control", "no-cache"), TuplesKt.to("User-Agent", "WaveStream/1.0.21 (87)"))), false, new Function1() { // from class: com.lagradost.cloudstream3.RemoteConfig$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RemoteConfig.download$lambda$0((Response) obj);
            }
        }, 2, null);
    }

// Method: download$lambda$0(okhttp3.Response): java.lang.String (overload=0, repr=java, evidence=ev_e580fd252e2dd7d780f45e2c0e4bea2c8c1cc36a1a49ffe8ad0c1d0dd70946fd)
    static final String download$lambda$0(Response res) throws IOException {
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.code() != 200) {
            throw new IllegalStateException("HTTP " + res.code());
        }
        InputStream inputStreamByteStream = res.body().byteStream();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        do {
            int i = inputStreamByteStream.read(bArr);
            if (i >= 0) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                return new String(byteArray, Charsets.UTF_8);
            }
        } while (byteArrayOutputStream.size() <= 262144);
        throw new IllegalStateException("config too large");
    }

// Method: fetchVerified(android.content.Context): java.lang.String (overload=0, repr=java, evidence=ev_e214e7a6ed864a25e79c2e030e647d66af9ef88f942699249ec7416431f2764b)
    private final String fetchVerified(Context ctx) {
        String strVerifyEnvelope;
        String next;
        Iterator<String> it = WaveApi.INSTANCE.configSources(ctx).iterator();
        do {
            strVerifyEnvelope = null;
            if (it.hasNext()) {
                next = it.next();
                try {
                    strVerifyEnvelope = verifyEnvelope(download(next));
                } catch (Exception e) {
                    Log.w(TAG, "config from " + new URL(next).getHost() + " failed: " + e.getClass().getSimpleName());
                }
            }
            return strVerifyEnvelope;
        } while (strVerifyEnvelope == null);
        WaveApi.INSTANCE.markWorking(ctx, next);
        return strVerifyEnvelope;
    }

// Method: httpsOrNull(java.lang.String): java.lang.String (overload=0, repr=java, evidence=ev_9835f2ace087361e074424446d2f519e6eb2753d10d1b05eab267b20a52cc916)
    private final String httpsOrNull(String s) {
        String string;
        if (s == null || (string = StringsKt.trim((CharSequence) s).toString()) == null || !StringsKt.startsWith$default(string, Utils.HTTPS, false, 2, (Object) null) || string.length() >= 2048) {
            return null;
        }
        return string;
    }

// Method: ints(org.json.JSONArray): java.util.List<java.lang.Integer> (overload=0, repr=java, evidence=ev_0c4528136452cac00b34c6bb8826d8a2ca965af5eeba9d90be4ccaaaa3e1102b)
    private final List<Integer> ints(JSONArray jSONArray) {
        if (jSONArray == null) {
            return CollectionsKt.emptyList();
        }
        IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(jSONArray.optInt(((IntIterator) it).nextInt(), -1));
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                arrayList.add(numValueOf);
            }
        }
        return arrayList;
    }

// Method: m8421$r8$lambda$AzBnK9ldLtE5kK8uqPo_BEJd8(org.json.JSONObject, java.lang.String): kotlin.Pair (overload=0, repr=smali, evidence=ev_a84fa929df0f8f76dc305360ae6ef0182548aad39da21aeb973716d97d37c6d4)
.method public static synthetic $r8$lambda$AzB-nK9ldLtE5kK8uqPo_BEJd-8(Lorg/json/JSONObject;Ljava/lang/String;)Lkotlin/Pair;
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/RemoteConfig;->parse$lambda$13$0(Lorg/json/JSONObject;Ljava/lang/String;)Lkotlin/Pair;

    move-result-object p0

    return-object p0
.end method

// Method: parse(org.json.JSONObject): com.lagradost.cloudstream3.RemoteConfig$Config (overload=0, repr=java, evidence=ev_28224b01ff67cace67dbea5dcca64478a894adad80640abccca1d31331ed7dc8)
    /* JADX WARN: Code duplicated, block: B:114:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:158:0x0655  */
    /* JADX WARN: Code duplicated, block: B:225:0x0919  */
    /* JADX WARN: Code duplicated, block: B:227:0x0935  */
    /* JADX WARN: Code duplicated, block: B:230:0x0943  */
    /* JADX WARN: Code duplicated, block: B:232:0x095f  */
    /* JADX WARN: Code duplicated, block: B:235:0x096d  */
    /* JADX WARN: Code duplicated, block: B:240:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x02ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0154  */
    private final Config parse(JSONObject j) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        ArrayList arrayListEmptyList;
        List list;
        String str;
        String str2;
        JSONObject jSONObject5;
        ArrayList arrayListEmptyList2;
        boolean z;
        JSONObject jSONObject6;
        JSONArray jSONArrayOptJSONArray;
        String strOptString;
        String str3;
        boolean z2;
        final JSONObject jSONObjectOptJSONObject;
        Map mapEmptyMap;
        final JSONObject jSONObjectOptJSONObject2;
        Map mapEmptyMap2;
        JSONObject jSONObjectOptJSONObject3;
        JSONArray jSONArray;
        String strOptString2;
        String str4;
        String str5;
        String str6;
        String strOptString3;
        Iterator<Integer> it;
        JSONObject jSONObject7;
        DefaultSetting defaultSetting;
        JSONArray jSONArray2;
        JSONObject jSONObject8;
        JSONObject jSONObject9;
        AdCode adCode;
        JSONObject jSONObjectOptJSONObject4 = j.optJSONObject("block");
        if (jSONObjectOptJSONObject4 == null) {
            jSONObjectOptJSONObject4 = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject5 = j.optJSONObject("verify");
        if (jSONObjectOptJSONObject5 == null) {
            jSONObjectOptJSONObject5 = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject6 = j.optJSONObject(CloudStreamPackage.LINKS_EXTRA);
        if (jSONObjectOptJSONObject6 == null) {
            jSONObjectOptJSONObject6 = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject7 = j.optJSONObject("announcement");
        if (jSONObjectOptJSONObject7 == null) {
            jSONObjectOptJSONObject7 = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject8 = j.optJSONObject("update");
        if (jSONObjectOptJSONObject8 == null) {
            jSONObjectOptJSONObject8 = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject9 = j.optJSONObject("extensions");
        JSONObject jSONObjectOptJSONObject10 = j.optJSONObject("error_help");
        if (jSONObjectOptJSONObject10 == null) {
            jSONObjectOptJSONObject10 = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject11 = j.optJSONObject("defaults");
        if (jSONObjectOptJSONObject11 == null) {
            jSONObjectOptJSONObject11 = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject12 = j.optJSONObject("banner");
        if (jSONObjectOptJSONObject12 == null) {
            jSONObjectOptJSONObject12 = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject13 = j.optJSONObject(b.JSON_KEY_ADS);
        if (jSONObjectOptJSONObject13 == null) {
            jSONObjectOptJSONObject13 = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject14 = j.optJSONObject("content_filter");
        if (jSONObjectOptJSONObject14 == null) {
            jSONObjectOptJSONObject14 = new JSONObject();
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject13.optJSONArray("codes");
        String str7 = "id";
        JSONObject jSONObject10 = jSONObjectOptJSONObject12;
        JSONObject jSONObject11 = jSONObjectOptJSONObject10;
        if (jSONArrayOptJSONArray2 != null) {
            IntRange intRangeUntil = RangesKt.until(0, jSONArrayOptJSONArray2.length());
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it2 = intRangeUntil.iterator();
            while (it2.hasNext()) {
                Iterator<Integer> it3 = it2;
                int iNextInt = ((IntIterator) it2).nextInt();
                JSONObject jSONObject12 = jSONObjectOptJSONObject6;
                JSONObject jSONObjectOptJSONObject15 = jSONArrayOptJSONArray2.optJSONObject(iNextInt);
                if (jSONObjectOptJSONObject15 == null) {
                    jSONObject9 = jSONObjectOptJSONObject4;
                    jSONObject8 = jSONObjectOptJSONObject5;
                    jSONArray2 = jSONArrayOptJSONArray2;
                } else {
                    jSONArray2 = jSONArrayOptJSONArray2;
                    String strOptString4 = jSONObjectOptJSONObject15.optString("html", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    String string = StringsKt.trim((CharSequence) strOptString4).toString();
                    jSONObject8 = jSONObjectOptJSONObject5;
                    if (jSONObjectOptJSONObject15.optBoolean("enabled", false)) {
                        jSONObject9 = jSONObjectOptJSONObject4;
                        if (jSONObjectOptJSONObject15.optBoolean("in_app", true) && string.length() != 0 && string.length() <= 20000) {
                            jSONObjectOptJSONObject14 = jSONObjectOptJSONObject14;
                            String strOptString5 = jSONObjectOptJSONObject15.optString("id", "ad" + iNextInt);
                            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                            String strTake = StringsKt.take(strOptString5, 60);
                            String strOptString6 = jSONObjectOptJSONObject15.optString("name", "");
                            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                            adCode = new AdCode(strTake, StringsKt.take(strOptString6, 80), string);
                        }
                        if (adCode != null) {
                            arrayList.add(adCode);
                        }
                        jSONObjectOptJSONObject6 = jSONObject12;
                        it2 = it3;
                        jSONArrayOptJSONArray2 = jSONArray2;
                        jSONObjectOptJSONObject5 = jSONObject8;
                        jSONObjectOptJSONObject4 = jSONObject9;
                        jSONObjectOptJSONObject14 = jSONObjectOptJSONObject14;
                    } else {
                        jSONObject9 = jSONObjectOptJSONObject4;
                    }
                }
                adCode = null;
                if (adCode != null) {
                    arrayList.add(adCode);
                }
                jSONObjectOptJSONObject6 = jSONObject12;
                it2 = it3;
                jSONArrayOptJSONArray2 = jSONArray2;
                jSONObjectOptJSONObject5 = jSONObject8;
                jSONObjectOptJSONObject4 = jSONObject9;
                jSONObjectOptJSONObject14 = jSONObjectOptJSONObject14;
            }
            jSONObject = jSONObjectOptJSONObject4;
            jSONObject2 = jSONObjectOptJSONObject5;
            jSONObject3 = jSONObjectOptJSONObject6;
            jSONObject4 = jSONObjectOptJSONObject14;
            arrayListEmptyList = arrayList;
        } else {
            jSONObject = jSONObjectOptJSONObject4;
            jSONObject2 = jSONObjectOptJSONObject5;
            jSONObject3 = jSONObjectOptJSONObject6;
            jSONObject4 = jSONObjectOptJSONObject14;
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        List list2 = arrayListEmptyList;
        JSONObject jSONObjectOptJSONObject16 = j.optJSONObject("api");
        List<String> bases = WaveApi.INSTANCE.parseBases(jSONObjectOptJSONObject16);
        List listPlus = CollectionsKt.plus((Collection<? extends String>) strings(jSONObjectOptJSONObject8.optJSONArray("apk_urls")), jSONObjectOptJSONObject8.optString("apk_url"));
        ArrayList arrayList2 = new ArrayList();
        Iterator it4 = listPlus.iterator();
        while (it4.hasNext()) {
            String strHttpsOrNull = INSTANCE.httpsOrNull((String) it4.next());
            if (strHttpsOrNull == null || !WaveApi.INSTANCE.isTrustedApkUrl(strHttpsOrNull)) {
                strHttpsOrNull = null;
            }
            if (strHttpsOrNull != null) {
                arrayList2.add(strHttpsOrNull);
            }
        }
        List listTake = CollectionsKt.take(CollectionsKt.distinct(arrayList2), 6);
        String str8 = (String) CollectionsKt.firstOrNull(listTake);
        String strOptString7 = jSONObjectOptJSONObject8.optString("sha256");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
        String lowerCase = strOptString7.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!new Regex("[0-9a-f]{64}").matches(lowerCase)) {
            lowerCase = null;
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject11.optJSONArray("items");
        if (jSONArrayOptJSONArray3 != null) {
            IntRange intRangeUntil2 = RangesKt.until(0, jSONArrayOptJSONArray3.length());
            ArrayList arrayList3 = new ArrayList();
            Iterator<Integer> it5 = intRangeUntil2.iterator();
            while (it5.hasNext()) {
                List list3 = listTake;
                JSONObject jSONObjectOptJSONObject17 = jSONArrayOptJSONArray3.optJSONObject(((IntIterator) it5).nextInt());
                if (jSONObjectOptJSONObject17 == null) {
                    jSONArray = jSONArrayOptJSONArray3;
                    str4 = str8;
                    str5 = lowerCase;
                } else {
                    jSONArray = jSONArrayOptJSONArray3;
                    strOptString2 = jSONObjectOptJSONObject17.optString("key");
                    Intrinsics.checkNotNull(strOptString2);
                    str4 = str8;
                    str5 = lowerCase;
                    if (!new Regex("[A-Za-z0-9_.]{1,80}").matches(strOptString2)) {
                        str6 = null;
                    }
                    if (str6 != null && (strOptString3 = jSONObjectOptJSONObject17.optString("type")) != null) {
                        int iHashCode = strOptString3.hashCode();
                        it = it5;
                        jSONObject7 = jSONObjectOptJSONObject11;
                        if (iHashCode != -891985903) {
                            if (iHashCode != 104431) {
                                if (iHashCode == 3029738 && strOptString3.equals("bool")) {
                                    defaultSetting = new DefaultSetting(str6, "bool", Boolean.valueOf(jSONObjectOptJSONObject17.optBoolean(ES6Iterator.VALUE_PROPERTY)));
                                }
                            } else if (strOptString3.equals("int")) {
                                defaultSetting = new DefaultSetting(str6, "int", Integer.valueOf(jSONObjectOptJSONObject17.optInt(ES6Iterator.VALUE_PROPERTY)));
                            }
                        } else if (strOptString3.equals(TypedValues.Custom.S_STRING)) {
                            String strOptString8 = jSONObjectOptJSONObject17.optString(ES6Iterator.VALUE_PROPERTY);
                            Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                            defaultSetting = new DefaultSetting(str6, TypedValues.Custom.S_STRING, strOptString8);
                        }
                        if (defaultSetting != null) {
                            str6 = strOptString2;
                            str6 = strOptString2;
                            str6 = strOptString2;
                            arrayList3.add(defaultSetting);
                        } else {
                            str6 = strOptString2;
                            str6 = strOptString2;
                            str6 = strOptString2;
                        }
                        jSONArrayOptJSONArray3 = jSONArray;
                        it5 = it;
                        listTake = list3;
                        str8 = str4;
                        lowerCase = str5;
                        jSONObjectOptJSONObject11 = jSONObject7;
                    }
                    str6 = strOptString2;
                    str6 = strOptString2;
                    str6 = strOptString2;
                    str6 = strOptString2;
                    defaultSetting = null;
                    if (defaultSetting != null) {
                        str6 = strOptString2;
                        str6 = strOptString2;
                        str6 = strOptString2;
                        arrayList3.add(defaultSetting);
                    } else {
                        str6 = strOptString2;
                        str6 = strOptString2;
                        str6 = strOptString2;
                    }
                    jSONArrayOptJSONArray3 = jSONArray;
                    it5 = it;
                    listTake = list3;
                    str8 = str4;
                    lowerCase = str5;
                    jSONObjectOptJSONObject11 = jSONObject7;
                }
                str6 = strOptString2;
                str6 = strOptString2;
                jSONObject7 = jSONObjectOptJSONObject11;
                it = it5;
                str6 = strOptString2;
                str6 = strOptString2;
                str6 = strOptString2;
                str6 = strOptString2;
                defaultSetting = null;
                if (defaultSetting != null) {
                    str6 = strOptString2;
                    str6 = strOptString2;
                    str6 = strOptString2;
                    arrayList3.add(defaultSetting);
                } else {
                    str6 = strOptString2;
                    str6 = strOptString2;
                    str6 = strOptString2;
                }
                jSONArrayOptJSONArray3 = jSONArray;
                it5 = it;
                listTake = list3;
                str8 = str4;
                lowerCase = str5;
                jSONObjectOptJSONObject11 = jSONObject7;
            }
            list = listTake;
            str = str8;
            str2 = lowerCase;
            jSONObject5 = jSONObjectOptJSONObject11;
            arrayListEmptyList2 = arrayList3;
        } else {
            list = listTake;
            str = str8;
            str2 = lowerCase;
            jSONObject5 = jSONObjectOptJSONObject11;
            arrayListEmptyList2 = CollectionsKt.emptyList();
        }
        List list4 = arrayListEmptyList2;
        long jOptLong = j.optLong(KEY_SEQ, 0L);
        List<String> mirrors = WaveApi.INSTANCE.parseMirrors(jSONObjectOptJSONObject16);
        boolean zOptBoolean = jSONObjectOptJSONObject13.optBoolean("enabled", false);
        boolean zOptBoolean2 = jSONObjectOptJSONObject13.optBoolean("phone_only", true);
        long jCoerceIn = (long) (RangesKt.coerceIn(jSONObjectOptJSONObject13.optDouble("min_gap_minutes", 3.0d), 0.0d, 1440.0d) * 60000.0d);
        int iCoerceIn = RangesKt.coerceIn(jSONObjectOptJSONObject13.optInt("max_per_day", 20), 0, 500);
        int iCoerceIn2 = RangesKt.coerceIn(jSONObjectOptJSONObject13.optInt("skip_seconds", 5), 0, 60);
        String strHttpsOrNull2 = httpsOrNull(jSONObjectOptJSONObject13.optString("base_url"));
        String str9 = strHttpsOrNull2 == null ? DEFAULT_WEBSITE : strHttpsOrNull2;
        String str10 = "title";
        String strOptString9 = jSONObjectOptJSONObject13.optString("title", "Advertisement");
        Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
        String strTake2 = StringsKt.take(strOptString9, 80);
        String strOptString10 = jSONObjectOptJSONObject13.optString("button_text", "Continue");
        Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
        String strTake3 = StringsKt.take(strOptString10, 40);
        AdPlacement adPlacement = parse$placement(jSONObjectOptJSONObject13.optJSONObject(WaveAds.BEFORE_PLAY));
        AdPlacement adPlacement2 = parse$placement(jSONObjectOptJSONObject13.optJSONObject(WaveAds.PLAYER_EXIT));
        boolean zOptBoolean3 = jSONObjectOptJSONObject13.optBoolean("admaven_enabled", false);
        int iCoerceIn3 = RangesKt.coerceIn(jSONObjectOptJSONObject13.optInt("admaven_every", 5), 1, 100);
        int iCoerceIn4 = RangesKt.coerceIn(jSONObjectOptJSONObject13.optInt("admaven_max_per_day", 1), 0, 100);
        int iCoerceIn5 = RangesKt.coerceIn(jSONObjectOptJSONObject13.optInt("rollout_percent", 100), 0, 100);
        long jCoerceIn2 = (long) (RangesKt.coerceIn(jSONObjectOptJSONObject13.optDouble("new_user_hours", 24.0d), 0.0d, 720.0d) * 3600000.0d);
        long jCoerceIn3 = (long) (RangesKt.coerceIn(jSONObjectOptJSONObject13.optDouble("exit_min_watch_minutes", 5.0d), 0.0d, 600.0d) * 60000.0d);
        boolean zOptBoolean4 = jSONObjectOptJSONObject13.optBoolean("pop_in_app", false);
        int iCoerceIn6 = RangesKt.coerceIn(jSONObjectOptJSONObject13.optInt("pop_close_seconds", 5), 0, 30);
        List<String> listStrings = strings(jSONObjectOptJSONObject13.optJSONArray("direct_links"));
        ArrayList arrayList4 = new ArrayList();
        Iterator<T> it6 = listStrings.iterator();
        while (it6.hasNext()) {
            String strHttpsOrNull3 = httpsOrNull((String) it6.next());
            if (strHttpsOrNull3 != null) {
                arrayList4.add(strHttpsOrNull3);
            }
        }
        Ads ads = new Ads(zOptBoolean, zOptBoolean2, jCoerceIn, iCoerceIn, iCoerceIn2, str9, strTake2, strTake3, list2, adPlacement, adPlacement2, zOptBoolean3, iCoerceIn3, iCoerceIn4, iCoerceIn5, jCoerceIn2, jCoerceIn3, zOptBoolean4, iCoerceIn6, CollectionsKt.take(CollectionsKt.distinct(arrayList4), 10));
        JSONObject jSONObject13 = jSONObject4;
        ContentFilter contentFilter = new ContentFilter(jSONObject13.optBoolean("default_hide_adult", true), parse$keywords(jSONObject13, "row_keywords"), parse$keywords(jSONObject13, "title_keywords"));
        JSONObject jSONObject14 = jSONObject;
        boolean zOptBoolean5 = jSONObject14.optBoolean("enabled", false);
        String strOptString11 = jSONObject14.optString("title", "Maintenance");
        Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
        String strOptString12 = jSONObject14.optString(ContentType.Message.TYPE, "");
        Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
        String strOptString13 = jSONObject14.optString("button_text", "OK");
        Intrinsics.checkNotNullExpressionValue(strOptString13, "optString(...)");
        Block block = new Block(zOptBoolean5, strOptString11, strOptString12, strOptString13, httpsOrNull(jSONObject14.optString("button_url")));
        Set set = CollectionsKt.toSet(ints(j.optJSONArray("blocked_versions")));
        JSONObject jSONObject15 = jSONObject2;
        boolean zOptBoolean6 = jSONObject15.optBoolean("enabled", true);
        String strHttpsOrNull4 = httpsOrNull(jSONObject15.optString("url"));
        if (strHttpsOrNull4 == null) {
            strHttpsOrNull4 = DEFAULT_VERIFY_URL;
        }
        String str11 = strHttpsOrNull4;
        List listPlus2 = CollectionsKt.plus((Collection<? extends String>) CollectionsKt.plus((Collection<? extends String>) CollectionsKt.plus((Collection) CollectionsKt.listOf(jSONObject15.optString("url")), (Iterable) strings(jSONObject15.optJSONArray("urls"))), DEFAULT_VERIFY_URL), BACKUP_VERIFY_URL);
        ArrayList arrayList5 = new ArrayList();
        Iterator it7 = listPlus2.iterator();
        while (it7.hasNext()) {
            Iterator it8 = it7;
            String strHttpsOrNull5 = httpsOrNull((String) it7.next());
            if (strHttpsOrNull5 != null) {
                arrayList5.add(strHttpsOrNull5);
            }
            it7 = it8;
        }
        Verify verify = new Verify(zOptBoolean6, str11, CollectionsKt.take(CollectionsKt.distinct(arrayList5), 5), (long) (RangesKt.coerceIn(jSONObject15.optDouble("outage_pass_minutes", 120.0d), 0.0d, 1440.0d) * 60000.0d), (long) (RangesKt.coerceIn(jSONObject15.optDouble("valid_hours", 6.0d), 0.25d, 168.0d) * 3600000.0d), (long) (RangesKt.coerceIn(jSONObject15.optDouble("grace_minutes", 5.0d), 0.0d, 1440.0d) * 60000.0d), RangesKt.coerceIn(jSONObject15.optInt("required_attempts", 1), 1, 5), Intrinsics.areEqual(jSONObject15.optString("mode"), WaveBrowserActivity.MODE_GAME) ? WaveBrowserActivity.MODE_GAME : WaveBrowserActivity.MODE_PAGE, Intrinsics.areEqual(jSONObject15.optString("open_in"), "inapp") ? "inapp" : "external", httpsOrNull(jSONObject15.optString("game_url")), RangesKt.coerceIn(jSONObject15.optInt("game_seconds", 60), 10, 600), RangesKt.coerceIn(jSONObject15.optInt("game_min_taps", 8), 0, 200), jSONObject15.optBoolean("game_require_result", true), RangesKt.coerceIn(jSONObject15.optInt("game_min_score", 50), 0, 1000000), jSONObject15.optBoolean("skip_for_ad_users", false));
        JSONObject jSONObject16 = jSONObject3;
        String strHttpsOrNull6 = httpsOrNull(jSONObject16.optString("telegram"));
        if (strHttpsOrNull6 == null) {
            strHttpsOrNull6 = DEFAULT_TELEGRAM;
        }
        String strHttpsOrNull7 = httpsOrNull(jSONObject16.optString("website"));
        String str12 = strHttpsOrNull7 == null ? DEFAULT_WEBSITE : strHttpsOrNull7;
        JSONObject jSONObject17 = jSONObjectOptJSONObject7;
        if (jSONObject17.optBoolean("enabled", false)) {
            String strOptString14 = jSONObject17.optString(ContentType.Message.TYPE);
            Intrinsics.checkNotNullExpressionValue(strOptString14, "optString(...)");
            if (StringsKt.isBlank(strOptString14)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        String strOptString15 = jSONObject17.optString("id", "");
        Intrinsics.checkNotNullExpressionValue(strOptString15, "optString(...)");
        String strOptString16 = jSONObject17.optString("title", "");
        Intrinsics.checkNotNullExpressionValue(strOptString16, "optString(...)");
        String str13 = strHttpsOrNull6;
        String strOptString17 = jSONObject17.optString(ContentType.Message.TYPE, "");
        Intrinsics.checkNotNullExpressionValue(strOptString17, "optString(...)");
        String strOptString18 = jSONObject17.optString("button_text", "OK");
        Intrinsics.checkNotNullExpressionValue(strOptString18, "optString(...)");
        Announcement announcement = new Announcement(z, strOptString15, strOptString16, strOptString17, strOptString18, httpsOrNull(jSONObject17.optString("button_url")), jSONObject17.optBoolean("show_once", true), jSONObject17.optBoolean("notify", false), parseTarget(jSONObject17.optJSONObject(TypedValues.AttributesType.S_TARGET)));
        int iOptInt = jSONObjectOptJSONObject8.optInt("version_code", 0);
        String strOptString19 = jSONObjectOptJSONObject8.optString("version_name", "");
        Intrinsics.checkNotNullExpressionValue(strOptString19, "optString(...)");
        int iOptInt2 = jSONObjectOptJSONObject8.optInt("min_version_code", 0);
        String str14 = str2;
        String str15 = str14.length() > 0 ? str : null;
        List listEmptyList = str14.length() > 0 ? list : CollectionsKt.emptyList();
        long jOptLong2 = jSONObjectOptJSONObject8.optLong(ContentDisposition.Parameters.Size, 0L);
        String strOptString20 = jSONObjectOptJSONObject8.optString("changelog", "");
        Intrinsics.checkNotNullExpressionValue(strOptString20, "optString(...)");
        Update update = new Update(iOptInt, strOptString19, iOptInt2, str15, listEmptyList, str2, jOptLong2, strOptString20, RangesKt.coerceIn(jSONObjectOptJSONObject8.optInt("rollout_percent", 100), 0, 100));
        if (jSONObjectOptJSONObject9 != null) {
            jSONObject6 = jSONObjectOptJSONObject9;
            jSONArrayOptJSONArray = jSONObject6.optJSONArray("disabled");
        } else {
            jSONObject6 = jSONObjectOptJSONObject9;
            jSONArrayOptJSONArray = null;
        }
        List<String> listStrings2 = strings(jSONArrayOptJSONArray);
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listStrings2, 10));
        Iterator<T> it9 = listStrings2.iterator();
        while (it9.hasNext()) {
            arrayList6.add(StringsKt.trim((CharSequence) it9.next()).toString());
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj : arrayList6) {
            if (((String) obj).length() > 0) {
                arrayList7.add(obj);
            }
        }
        Set set2 = CollectionsKt.toSet(arrayList7);
        if (jSONObject6 == null || (strOptString = jSONObject6.optString("default_provider")) == null) {
            strOptString = "Castle TV (Use VLC)";
        }
        String string2 = StringsKt.trim((CharSequence) strOptString).toString();
        if (string2.length() <= 0) {
            string2 = null;
        }
        boolean zOptBoolean7 = jSONObject6 != null ? jSONObject6.optBoolean("auto_download", true) : true;
        List<String> listStrings3 = strings(jSONObject6 != null ? jSONObject6.optJSONArray("repos") : null);
        ArrayList arrayList8 = new ArrayList();
        Iterator it10 = listStrings3.iterator();
        while (it10.hasNext()) {
            String str16 = (String) it10.next();
            Iterator it11 = it10;
            String strTake4 = StringsKt.take(StringsKt.trim((CharSequence) StringsKt.substringBefore(str16, "|", "")).toString(), 60);
            String str17 = str7;
            String str18 = str10;
            String strHttpsOrNull8 = INSTANCE.httpsOrNull(StringsKt.trim((CharSequence) StringsKt.substringAfter$default(str16, "|", (String) null, 2, (Object) null)).toString());
            Pair pair = (strTake4.length() == 0 || strHttpsOrNull8 == null) ? null : TuplesKt.to(strTake4, strHttpsOrNull8);
            if (pair != null) {
                arrayList8.add(pair);
            }
            it10 = it11;
            str7 = str17;
            str10 = str18;
        }
        String str19 = str10;
        String str20 = str7;
        HashSet hashSet = new HashSet();
        ArrayList arrayList9 = new ArrayList();
        for (Object obj2 : arrayList8) {
            if (hashSet.add((String) ((Pair) obj2).getSecond())) {
                arrayList9.add(obj2);
            }
        }
        Extensions extensions = new Extensions(set2, string2, zOptBoolean7, CollectionsKt.take(arrayList9, 10));
        boolean zOptBoolean8 = jSONObject11.optBoolean("enabled", false);
        String strOptString21 = jSONObject11.optString(ContentType.Message.TYPE, "");
        Intrinsics.checkNotNullExpressionValue(strOptString21, "optString(...)");
        String strOptString22 = jSONObject11.optString("button_text", "Help");
        Intrinsics.checkNotNullExpressionValue(strOptString22, "optString(...)");
        ErrorHelp errorHelp = new ErrorHelp(zOptBoolean8, strOptString21, strOptString22, httpsOrNull(jSONObject11.optString("button_url")), jSONObject11.optBoolean("report", true));
        int iOptInt3 = jSONObject5.optInt("rev", 0);
        if (jSONObject10.optBoolean("enabled", false)) {
            str3 = str19;
            String strOptString23 = jSONObject10.optString(str3);
            Intrinsics.checkNotNullExpressionValue(strOptString23, "optString(...)");
            if (StringsKt.isBlank(strOptString23)) {
                String strOptString24 = jSONObject10.optString(CampaignEx.JSON_KEY_IMAGE_URL);
                Intrinsics.checkNotNullExpressionValue(strOptString24, "optString(...)");
                if (!StringsKt.isBlank(strOptString24)) {
                }
                String strOptString25 = jSONObject10.optString(str20, "");
                Intrinsics.checkNotNullExpressionValue(strOptString25, "optString(...)");
                String strOptString26 = jSONObject10.optString(str3, "");
                Intrinsics.checkNotNullExpressionValue(strOptString26, "optString(...)");
                String strOptString27 = jSONObject10.optString(MediaTrack.ROLE_SUBTITLE, "");
                Intrinsics.checkNotNullExpressionValue(strOptString27, "optString(...)");
                String strHttpsOrNull9 = httpsOrNull(jSONObject10.optString(CampaignEx.JSON_KEY_IMAGE_URL));
                String strOptString28 = jSONObject10.optString("button_text", "");
                Intrinsics.checkNotNullExpressionValue(strOptString28, "optString(...)");
                Banner banner = new Banner(z2, strOptString25, strOptString26, strOptString27, strHttpsOrNull9, strOptString28, httpsOrNull(jSONObject10.optString("button_url")), jSONObject10.optBoolean("dismissible", true), parseTarget(jSONObject10.optJSONObject(TypedValues.AttributesType.S_TARGET)));
                jSONObjectOptJSONObject = j.optJSONObject("provider_art");
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    mapEmptyMap = MapsKt.toMap(SequencesKt.mapNotNull(SequencesKt.asSequence(itKeys), new Function1() { // from class: com.lagradost.cloudstream3.RemoteConfig$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return RemoteConfig.parse$lambda$13$0(jSONObjectOptJSONObject, (String) obj3);
                        }
                    }));
                    if (mapEmptyMap == null) {
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                } else {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                Map map = mapEmptyMap;
                jSONObjectOptJSONObject2 = j.optJSONObject("provider_icons");
                if (jSONObjectOptJSONObject2 != null) {
                    Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                    mapEmptyMap2 = MapsKt.toMap(SequencesKt.mapNotNull(SequencesKt.asSequence(itKeys2), new Function1() { // from class: com.lagradost.cloudstream3.RemoteConfig$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return RemoteConfig.parse$lambda$14$0(jSONObjectOptJSONObject2, (String) obj3);
                        }
                    }));
                    if (mapEmptyMap2 == null) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    }
                } else {
                    mapEmptyMap2 = MapsKt.emptyMap();
                }
                Map map2 = mapEmptyMap2;
                jSONObjectOptJSONObject3 = j.optJSONObject("flags");
                if (jSONObjectOptJSONObject3 == null) {
                    jSONObjectOptJSONObject3 = new JSONObject();
                }
                return new Config(jOptLong, bases, mirrors, ads, contentFilter, block, set, verify, str13, str12, announcement, update, extensions, errorHelp, iOptInt3, list4, banner, map, map2, jSONObjectOptJSONObject3);
            }
            z2 = true;
            String strOptString29 = jSONObject10.optString(str20, "");
            Intrinsics.checkNotNullExpressionValue(strOptString29, "optString(...)");
            String strOptString210 = jSONObject10.optString(str3, "");
            Intrinsics.checkNotNullExpressionValue(strOptString210, "optString(...)");
            String strOptString211 = jSONObject10.optString(MediaTrack.ROLE_SUBTITLE, "");
            Intrinsics.checkNotNullExpressionValue(strOptString211, "optString(...)");
            String strHttpsOrNull10 = httpsOrNull(jSONObject10.optString(CampaignEx.JSON_KEY_IMAGE_URL));
            String strOptString212 = jSONObject10.optString("button_text", "");
            Intrinsics.checkNotNullExpressionValue(strOptString212, "optString(...)");
            Banner banner2 = new Banner(z2, strOptString29, strOptString210, strOptString211, strHttpsOrNull10, strOptString212, httpsOrNull(jSONObject10.optString("button_url")), jSONObject10.optBoolean("dismissible", true), parseTarget(jSONObject10.optJSONObject(TypedValues.AttributesType.S_TARGET)));
            jSONObjectOptJSONObject = j.optJSONObject("provider_art");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys3 = jSONObjectOptJSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
                mapEmptyMap = MapsKt.toMap(SequencesKt.mapNotNull(SequencesKt.asSequence(itKeys3), new Function1() { // from class: com.lagradost.cloudstream3.RemoteConfig$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return RemoteConfig.parse$lambda$13$0(jSONObjectOptJSONObject, (String) obj3);
                    }
                }));
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
            } else {
                mapEmptyMap = MapsKt.emptyMap();
            }
            Map map3 = mapEmptyMap;
            jSONObjectOptJSONObject2 = j.optJSONObject("provider_icons");
            if (jSONObjectOptJSONObject2 != null) {
                Iterator<String> itKeys4 = jSONObjectOptJSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys4, "keys(...)");
                mapEmptyMap2 = MapsKt.toMap(SequencesKt.mapNotNull(SequencesKt.asSequence(itKeys4), new Function1() { // from class: com.lagradost.cloudstream3.RemoteConfig$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return RemoteConfig.parse$lambda$14$0(jSONObjectOptJSONObject2, (String) obj3);
                    }
                }));
                if (mapEmptyMap2 == null) {
                    mapEmptyMap2 = MapsKt.emptyMap();
                }
            } else {
                mapEmptyMap2 = MapsKt.emptyMap();
            }
            Map map4 = mapEmptyMap2;
            jSONObjectOptJSONObject3 = j.optJSONObject("flags");
            if (jSONObjectOptJSONObject3 == null) {
                jSONObjectOptJSONObject3 = new JSONObject();
            }
            return new Config(jOptLong, bases, mirrors, ads, contentFilter, block, set, verify, str13, str12, announcement, update, extensions, errorHelp, iOptInt3, list4, banner2, map3, map4, jSONObjectOptJSONObject3);
        }
        str3 = str19;
        z2 = false;
        String strOptString213 = jSONObject10.optString(str20, "");
        Intrinsics.checkNotNullExpressionValue(strOptString213, "optString(...)");
        String strOptString214 = jSONObject10.optString(str3, "");
        Intrinsics.checkNotNullExpressionValue(strOptString214, "optString(...)");
        String strOptString215 = jSONObject10.optString(MediaTrack.ROLE_SUBTITLE, "");
        Intrinsics.checkNotNullExpressionValue(strOptString215, "optString(...)");
        String strHttpsOrNull11 = httpsOrNull(jSONObject10.optString(CampaignEx.JSON_KEY_IMAGE_URL));
        String strOptString216 = jSONObject10.optString("button_text", "");
        Intrinsics.checkNotNullExpressionValue(strOptString216, "optString(...)");
        Banner banner3 = new Banner(z2, strOptString213, strOptString214, strOptString215, strHttpsOrNull11, strOptString216, httpsOrNull(jSONObject10.optString("button_url")), jSONObject10.optBoolean("dismissible", true), parseTarget(jSONObject10.optJSONObject(TypedValues.AttributesType.S_TARGET)));
        jSONObjectOptJSONObject = j.optJSONObject("provider_art");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys5 = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys5, "keys(...)");
            mapEmptyMap = MapsKt.toMap(SequencesKt.mapNotNull(SequencesKt.asSequence(itKeys5), new Function1() { // from class: com.lagradost.cloudstream3.RemoteConfig$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return RemoteConfig.parse$lambda$13$0(jSONObjectOptJSONObject, (String) obj3);
                }
            }));
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Map map5 = mapEmptyMap;
        jSONObjectOptJSONObject2 = j.optJSONObject("provider_icons");
        if (jSONObjectOptJSONObject2 != null) {
            Iterator<String> itKeys6 = jSONObjectOptJSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys6, "keys(...)");
            mapEmptyMap2 = MapsKt.toMap(SequencesKt.mapNotNull(SequencesKt.asSequence(itKeys6), new Function1() { // from class: com.lagradost.cloudstream3.RemoteConfig$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return RemoteConfig.parse$lambda$14$0(jSONObjectOptJSONObject2, (String) obj3);
                }
            }));
            if (mapEmptyMap2 == null) {
                mapEmptyMap2 = MapsKt.emptyMap();
            }
        } else {
            mapEmptyMap2 = MapsKt.emptyMap();
        }
        Map map6 = mapEmptyMap2;
        jSONObjectOptJSONObject3 = j.optJSONObject("flags");
        if (jSONObjectOptJSONObject3 == null) {
            jSONObjectOptJSONObject3 = new JSONObject();
        }
        return new Config(jOptLong, bases, mirrors, ads, contentFilter, block, set, verify, str13, str12, announcement, update, extensions, errorHelp, iOptInt3, list4, banner3, map5, map6, jSONObjectOptJSONObject3);
    }

// Method: parse$keywords(org.json.JSONObject, java.lang.String): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_a09d6b9d5e36ae52463d4e163b9579e1f06dfc104bec1cebd5fefd22359fa6a9)
    private static final List<String> parse$keywords(JSONObject jSONObject, String str) {
        List<String> listStrings = INSTANCE.strings(jSONObject.optJSONArray(str));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listStrings, 10));
        Iterator<T> it = listStrings.iterator();
        while (it.hasNext()) {
            String lowerCase = StringsKt.trim((CharSequence) it.next()).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            int length = ((String) obj).length();
            if (2 <= length && length < 61) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.take(CollectionsKt.distinct(arrayList2), 500);
    }

// Method: parse$lambda$13$0(org.json.JSONObject, java.lang.String): kotlin.Pair (overload=0, repr=java, evidence=ev_861a4a62d156762eda2cd388d37ab6ee15101efe90af46a9ec19a915f7578e1b)
    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair parse$lambda$13$0(JSONObject jSONObject, String str) {
        String strHttpsOrNull = INSTANCE.httpsOrNull(jSONObject.optString(str));
        if (strHttpsOrNull != null) {
            return TuplesKt.to(str, strHttpsOrNull);
        }
        return null;
    }

// Method: parse$lambda$14$0(org.json.JSONObject, java.lang.String): kotlin.Pair (overload=0, repr=java, evidence=ev_42d2ada0fccd94e69d5e5e7d516eeab8e4ae74407a6de6eeb61ebe37b28426d7)
    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair parse$lambda$14$0(JSONObject jSONObject, String str) {
        String strHttpsOrNull = INSTANCE.httpsOrNull(jSONObject.optString(str));
        if (strHttpsOrNull != null) {
            return TuplesKt.to(str, strHttpsOrNull);
        }
        return null;
    }

// Method: parse$placement(org.json.JSONObject): com.lagradost.cloudstream3.RemoteConfig$AdPlacement (overload=0, repr=java, evidence=ev_42bb8799d0bd14ed75ffb148108607ec2e563747eb73ab283362b42d5ebc8df1)
    private static final AdPlacement parse$placement(JSONObject jSONObject) {
        String strOptString;
        boolean zOptBoolean = jSONObject != null ? jSONObject.optBoolean("enabled", false) : false;
        int iCoerceIn = RangesKt.coerceIn(jSONObject != null ? jSONObject.optInt("every", 1) : 1, 1, 100);
        String str = "js";
        if (jSONObject != null && (strOptString = jSONObject.optString("network", "js")) != null) {
            if (!Intrinsics.areEqual(strOptString, "admaven") && !Intrinsics.areEqual(strOptString, "js") && !Intrinsics.areEqual(strOptString, "video") && !Intrinsics.areEqual(strOptString, "direct")) {
                strOptString = null;
            }
            if (strOptString != null) {
                str = strOptString;
            }
        }
        return new AdPlacement(zOptBoolean, iCoerceIn, str);
    }

// Method: parseTarget(org.json.JSONObject): com.lagradost.cloudstream3.RemoteConfig$Target (overload=0, repr=java, evidence=ev_8028bfd5b8c10f9ecc1cf5bebee3414956b366ae464b380c5327a9804e6601e9)
    private final Target parseTarget(JSONObject o) {
        String strOptString;
        int iOptInt = o != null ? o.optInt("min_version", 0) : 0;
        int iOptInt2 = o != null ? o.optInt("max_version", 0) : 0;
        String str = "all";
        if (o != null && (strOptString = o.optString("platform", "all")) != null) {
            if (!Intrinsics.areEqual(strOptString, "tv") && !Intrinsics.areEqual(strOptString, HintConstants.AUTOFILL_HINT_PHONE)) {
                strOptString = null;
            }
            if (strOptString != null) {
                str = strOptString;
            }
        }
        return new Target(iOptInt, iOptInt2, str);
    }

// Method: prefs(android.content.Context): android.content.SharedPreferences (overload=0, repr=java, evidence=ev_4ea0cd17a0f4e55a77e506cad2f5f210576979a81cafde2b18c39e1cd3055351)
    private final SharedPreferences prefs(Context ctx) {
        return ctx.getApplicationContext().getSharedPreferences(PREFS, 0);
    }

// Method: refresh(android.content.Context, boolean): boolean (overload=0, repr=java, evidence=ev_76e62c7863bd154ff340fc9c6e7a17f0b29c7cfdb20e47e0485635f6bff4c438)
    public final boolean refresh(Context ctx, boolean force) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        synchronized (refreshLock) {
            try {
                RemoteConfig remoteConfig = INSTANCE;
                SharedPreferences sharedPreferencesPrefs = remoteConfig.prefs(ctx);
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean z = false;
                if (!force && jCurrentTimeMillis - sharedPreferencesPrefs.getLong(KEY_FETCHED_AT, 0L) < 300000) {
                    return false;
                }
                try {
                    remoteConfig.current(ctx);
                    String strFetchVerified = remoteConfig.fetchVerified(ctx);
                    if (strFetchVerified == null) {
                        return false;
                    }
                    JSONObject jSONObject = new JSONObject(strFetchVerified);
                    long jOptLong = jSONObject.optLong(KEY_SEQ, 0L);
                    sharedPreferencesPrefs.edit().putLong(KEY_FETCHED_AT, jCurrentTimeMillis).apply();
                    if (jOptLong <= sharedPreferencesPrefs.getLong(KEY_SEQ, 0L)) {
                        return false;
                    }
                    Config config = remoteConfig.parse(jSONObject);
                    sharedPreferencesPrefs.edit().putString(KEY_PAYLOAD, strFetchVerified).putLong(KEY_SEQ, jOptLong).apply();
                    cached = config;
                    remoteConfig.applyServerLists(config);
                    remoteConfig.applyBlockedProviders(config);
                    z = true;
                } catch (Exception e) {
                    Log.w(TAG, "refresh failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                }
                return z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

// Method: refresh$default(com.lagradost.cloudstream3.RemoteConfig, android.content.Context, boolean, int, java.lang.Object): boolean (overload=0, repr=java, evidence=ev_99632d86cf4fafa2f21324a4ac283623db3e815d42ea6eee6c01550f31bf7c83)
    public static /* synthetic */ boolean refresh$default(RemoteConfig remoteConfig, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return remoteConfig.refresh(context, z);
    }

// Method: rolloutBucket(android.content.Context): int (overload=0, repr=java, evidence=ev_6e8710657c977a4f31e4df48a9c7325c49f70e7ec127913170bf40b689842356)
    public final int rolloutBucket(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        SharedPreferences sharedPreferencesPrefs = prefs(ctx);
        int i = sharedPreferencesPrefs.getInt(KEY_BUCKET, -1);
        if (i >= 0 && i < 100) {
            return i;
        }
        int iNextInt = new SecureRandom().nextInt(100);
        sharedPreferencesPrefs.edit().putInt(KEY_BUCKET, iNextInt).apply();
        return iNextInt;
    }

// Method: strings(org.json.JSONArray): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_57710866b03a225b4bdc53d7060ce3fe95633b001842a94501202ebccc49652e)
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

// Method: verifyEnvelope(java.lang.String): java.lang.String (overload=0, repr=java, evidence=ev_e991dc88cf307622c233fc0ebd82b3abf0aa1fca8ae1e730182c751f5de9c194)
    private final String verifyEnvelope(String body) {
        Object objM9002constructorimpl;
        JSONObject jSONObject = new JSONObject(body);
        if (jSONObject.optInt("v") != 1) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(jSONObject.getString(KEY_PAYLOAD), 0);
        byte[] bArrDecode2 = Base64.decode(jSONObject.getString("sig"), 0);
        List<String> list = PUBLIC_KEYS_B64;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (String str : list) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
                    Signature signature = Signature.getInstance("SHA256withECDSA");
                    signature.initVerify(publicKeyGeneratePublic);
                    signature.update(bArrDecode);
                    objM9002constructorimpl = Result.m9002constructorimpl(Boolean.valueOf(signature.verify(bArrDecode2)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9002constructorimpl = Result.m9002constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9008isFailureimpl(objM9002constructorimpl)) {
                    objM9002constructorimpl = false;
                }
                if (((Boolean) objM9002constructorimpl).booleanValue()) {
                    Intrinsics.checkNotNull(bArrDecode);
                    return new String(bArrDecode, Charsets.UTF_8);
                }
            }
        }
        Log.w(TAG, "signature check failed — ignoring config");
        return null;
    }
