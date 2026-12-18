// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_483e9607e16254c59d7d6dacdfe45a66184bb976a26a5e52d20861022d44a70d
// Class: com.lagradost.cloudstream3.plugins.RepositoryManager

// --- Fields ---
// kotlin.Lazy BUILT_IN_REPOSITORIES$delegate;
// kotlin.text.Regex GH_REGEX;
// com.lagradost.cloudstream3.plugins.RepositoryManager INSTANCE;
// java.lang.String LAST_PREBUILT_KEY = {"type":"string","value":"wave_last_prebuilt_repos"};
// java.lang.String ONLINE_PLUGINS_FOLDER = {"type":"string","value":"Extensions"};
// com.lagradost.cloudstream3.ui.settings.extensions.RepositoryData[] RETIRED_REPOSITORIES;
// java.util.List<com.lagradost.cloudstream3.ui.settings.extensions.RepositoryData> configRepositories;
// kotlinx.coroutines.sync.Mutex repoLock;

// --- Inner Classes ---
// com.lagradost.cloudstream3.plugins.RepositoryManager.AnonymousClass1
// com.lagradost.cloudstream3.plugins.RepositoryManager.AnonymousClass2
// com.lagradost.cloudstream3.plugins.RepositoryManager.AnonymousClass1
// com.lagradost.cloudstream3.plugins.RepositoryManager.AnonymousClass2
// com.lagradost.cloudstream3.plugins.RepositoryManager.AnonymousClass1
// com.lagradost.cloudstream3.plugins.RepositoryManager.AnonymousClass3
// com.lagradost.cloudstream3.plugins.RepositoryManager.AnonymousClass2
// com.lagradost.cloudstream3.plugins.RepositoryManager.AnonymousClass1
// com.lagradost.cloudstream3.plugins.RepositoryManager.AnonymousClass1

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_7b8b453b02fd9b29952dbc1c88a8d5b83640cc3de9bd1f831aeb77518f4574fe)
.method static constructor <clinit>()V
    .registers 5

    new-instance v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->INSTANCE:Lcom/lagradost/cloudstream3/plugins/RepositoryManager;

    .line 80
    new-instance v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$$ExternalSyntheticLambda1;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$$ExternalSyntheticLambda1;-><init>()V

    invoke-static {v0}, Lkotlin/LazyKt;->lazy(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->BUILT_IN_REPOSITORIES$delegate:Lkotlin/Lazy;

    const/4 v0, 0x1

    .line 105
    new-array v1, v0, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    new-instance v2, Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    const-string v3, "CSX"

    const-string v4, "https://raw.githubusercontent.com/SaurabhKaperwan/CSX/builds/CS.json"

    invoke-direct {v2, v3, v4}, Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v3, 0x0

    aput-object v2, v1, v3

    .line 104
    sput-object v1, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->RETIRED_REPOSITORIES:[Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    .line 133
    new-instance v1, Lkotlin/text/Regex;

    const-string v2, "^https://raw.githubusercontent.com/([A-Za-z0-9-]+)/([A-Za-z0-9_.-]+)/(.*)$"

    invoke-direct {v1, v2}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    sput-object v1, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->GH_REGEX:Lkotlin/text/Regex;

    const/4 v1, 0x0

    .line 271
    invoke-static {v3, v0, v1}, Lkotlinx/coroutines/sync/MutexKt;->Mutex$default(ZILjava/lang/Object;)Lkotlinx/coroutines/sync/Mutex;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->repoLock:Lkotlinx/coroutines/sync/Mutex;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=java, evidence=ev_dc35e9ee9690d0e8285dd16724cae016daedab55313c1460390c953a04dcb11d)
    private RepositoryManager() {
    }

// Method: BUILT_IN_REPOSITORIES_delegate$lambda$0(): com.lagradost.cloudstream3.ui.settings.extensions.RepositoryData[] (overload=0, repr=java, evidence=ev_151d91d3d5e5ad4048394e46b7767375709f4a9beb63e91876e4773791bfdf33)
    static final RepositoryData[] BUILT_IN_REPOSITORIES_delegate$lambda$0() {
        return new RepositoryData[]{new RepositoryData("CNC Verse", "https://raw.githubusercontent.com/NivinCNC/CNCVerse-Cloud-Stream-Extension/refs/heads/builds/CNC.json"), new RepositoryData("Phisher Repo", "https://raw.githubusercontent.com/phisher98/cloudstream-extensions-phisher/refs/heads/builds/repo.json")};
    }

// Method: addRepository(com.lagradost.cloudstream3.ui.settings.extensions.RepositoryData, kotlin.coroutines.Continuation<? super kotlin.Unit>): java.lang.Object (overload=0, repr=java, evidence=ev_d5d7fc44bf8c06c513c3f09a5b69ef8cda6506bf6a71a784873d105f5c4a6128)
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object addRepository(RepositoryData repositoryData, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = repoLock;
            anonymousClass1.L$0 = repositoryData;
            anonymousClass1.L$1 = mutex;
            anonymousClass1.I$0 = 0;
            anonymousClass1.label = 1;
            if (mutex.lock(null, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = anonymousClass1.I$0;
            Mutex mutex2 = (Mutex) anonymousClass1.L$1;
            RepositoryData repositoryData2 = (RepositoryData) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            repositoryData = repositoryData2;
        }
        try {
            RepositoryData[] repositories = INSTANCE.getRepositories();
            WaveStreamApp.Companion companion = WaveStreamApp.INSTANCE;
            Object[] objArrPlus = ArraysKt.plus(repositories, repositoryData);
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : objArrPlus) {
                if (hashSet.add(((RepositoryData) obj2).getUrl())) {
                    arrayList.add(obj2);
                }
            }
            companion.setKey(ExtensionsViewModelKt.REPOSITORIES_KEY, arrayList);
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }

// Method: convertRawGitUrl(java.lang.String): java.lang.String (overload=0, repr=java, evidence=ev_bfc1f9503a0324d5d28d6eb95bf71e3e335462fe4a8d302f64cbb83b5b9d771d)
    public final String convertRawGitUrl(String url) {
        Object value;
        MatchResult matchResultFind$default;
        Intrinsics.checkNotNullParameter(url, "url");
        WaveStreamApp.Companion companion = WaveStreamApp.INSTANCE;
        Context context = WaveStreamApp.INSTANCE.getContext();
        Intrinsics.checkNotNull(context);
        String string = context.getString(R.string.jsdelivr_proxy_key);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Context context2 = companion.getContext();
        if (context2 != null) {
            DataStore dataStore = DataStore.INSTANCE;
            try {
                String string2 = dataStore.getSharedPrefs(context2).getString(string, null);
                if (string2 == null) {
                    value = null;
                } else {
                    value = dataStore.getMapper().readValue(string2, (Class<Object>) Boolean.class);
                    Intrinsics.checkNotNullExpressionValue(value, "readValue(...)");
                }
            } catch (Exception unused) {
            }
        } else {
            value = null;
        }
        if (!Intrinsics.areEqual(value, (Object) true) || (matchResultFind$default = Regex.find$default(GH_REGEX, url, 0, 2, null)) == null) {
            return url;
        }
        MatchResult.Destructured destructured = matchResultFind$default.getDestructured();
        return "https://cdn.jsdelivr.net/gh/" + destructured.getMatch().getGroupValues().get(1) + '/' + destructured.getMatch().getGroupValues().get(2) + '@' + destructured.getMatch().getGroupValues().get(3);
    }

// Method: downloadPluginToFile(android.content.Context, java.lang.String, java.io.File, java.lang.String, kotlin.coroutines.Continuation<? super java.io.File>): java.lang.Object (overload=0, repr=java, evidence=ev_a7f1112bb9a7f4dc498a801d207a588272534bb50d77a2ad86d6eb78fc112e89)
    public final Object downloadPluginToFile(Context context, String str, File file, String str2, Continuation<? super File> continuation) {
        return ArchComponentExtKt.safeAsync(new AnonymousClass2(file, context, str, str2, null), continuation);
    }

// Method: getBUILT_IN_REPOSITORIES(): com.lagradost.cloudstream3.ui.settings.extensions.RepositoryData[] (overload=0, repr=java, evidence=ev_177e54cfc1ed38802a119ab130c2541dd4662a1e377a47ede50fa83cc9b53d99)
    private final RepositoryData[] getBUILT_IN_REPOSITORIES() {
        return (RepositoryData[]) BUILT_IN_REPOSITORIES.getValue();
    }

// Method: getConfigRepositories(): java.util.List<com.lagradost.cloudstream3.ui.settings.extensions.RepositoryData> (overload=0, repr=java, evidence=ev_48ccddfa19a14d39504f7aa3bac8486fed8b1023f3c178d1532229f806c1a926)
    public final List<RepositoryData> getConfigRepositories() {
        return configRepositories;
    }

// Method: getPREBUILT_REPOSITORIES(): com.lagradost.cloudstream3.ui.settings.extensions.RepositoryData[] (overload=0, repr=java, evidence=ev_d462ffbd3a40b313e57b57e8f13e7c28aeb7a7e7a8a13809ca20b9f841017295)
    public final RepositoryData[] getPREBUILT_REPOSITORIES() {
        RepositoryData[] repositoryDataArr;
        List<RepositoryData> list = configRepositories;
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null && (repositoryDataArr = (RepositoryData[]) list.toArray(new RepositoryData[0])) != null) {
                return repositoryDataArr;
            }
        }
        return getBUILT_IN_REPOSITORIES();
    }

// Method: getRepoPlugins(java.lang.String, kotlin.coroutines.Continuation<? super java.util.List<kotlin.Pair<java.lang.String, com.lagradost.cloudstream3.plugins.SitePlugin>>>): java.lang.Object (overload=0, repr=smali, evidence=ev_f8a337a0ac2d062803fb7870628242788e7d135a6772095f2a892bd4085e5092)
.method public final getRepoPlugins(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Lcom/lagradost/cloudstream3/plugins/SitePlugin;",
            ">;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$1;

    if-eqz v0, :cond_14

    move-object v0, p2

    check-cast v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$1;

    iget v1, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$1;->label:I

    const/high16 v2, -0x80000000

    and-int/2addr v1, v2

    if-eqz v1, :cond_14

    iget p2, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$1;->label:I

    sub-int/2addr p2, v2

    iput p2, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$1;->label:I

    goto :goto_19

    :cond_14
    new-instance v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$1;

    invoke-direct {v0, p0, p2}, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$1;-><init>(Lcom/lagradost/cloudstream3/plugins/RepositoryManager;Lkotlin/coroutines/Continuation;)V

    :goto_19
    iget-object p2, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v1

    .line 207
    iget v2, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_46

    if-eq v2, v4, :cond_3d

    if-ne v2, v3, :cond_35

    iget-object p0, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$1;->L$1:Ljava/lang/Object;

    check-cast p0, Lcom/lagradost/cloudstream3/plugins/Repository;

    iget-object p0, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$1;->L$0:Ljava/lang/Object;

    check-cast p0, Ljava/lang/String;

    invoke-static {p2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_7a

    :cond_35
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_3d
    iget-object p0, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$1;->L$0:Ljava/lang/Object;

    move-object p1, p0

    check-cast p1, Ljava/lang/String;

    invoke-static {p2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_54

    :cond_46
    invoke-static {p2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 208
    iput-object p1, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$1;->label:I

    invoke-virtual {p0, p1, v0}, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->parseRepository(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_54

    goto :goto_79

    :cond_54
    :goto_54
    check-cast p2, Lcom/lagradost/cloudstream3/plugins/Repository;

    const/4 p0, 0x0

    if-nez p2, :cond_5a

    return-object p0

    .line 209
    :cond_5a
    invoke-virtual {p2}, Lcom/lagradost/cloudstream3/plugins/Repository;->getPluginLists()Ljava/util/List;

    move-result-object v2

    new-instance v4, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$2;

    invoke-direct {v4, p1, p0}, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$2;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    check-cast v4, Lkotlin/jvm/functions/Function2;

    invoke-static {p1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    iput-object p0, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$1;->L$0:Ljava/lang/Object;

    invoke-static {p2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    iput-object p0, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$1;->L$1:Ljava/lang/Object;

    iput v3, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$getRepoPlugins$1;->label:I

    invoke-static {v2, v4, v0}, Lcom/lagradost/cloudstream3/ParCollectionsKt;->amap(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_7a

    :goto_79
    return-object v1

    .line 207
    :cond_7a
    :goto_7a
    check-cast p2, Ljava/lang/Iterable;

    .line 213
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->flatten(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

// Method: getRepositories(): com.lagradost.cloudstream3.ui.settings.extensions.RepositoryData[] (overload=0, repr=java, evidence=ev_4467bae9c1a7eccd8f4bafdf7561b244125b5d8d43bcb06a6dbbd06ea9831d6d)
    public final RepositoryData[] getRepositories() {
        Context context = WaveStreamApp.INSTANCE.getContext();
        Object obj = null;
        if (context != null) {
            DataStore dataStore = DataStore.INSTANCE;
            try {
                String string = dataStore.getSharedPrefs(context).getString(ExtensionsViewModelKt.REPOSITORIES_KEY, null);
                if (string != null) {
                    Object value = dataStore.getMapper().readValue(string, (Class<Object>) RepositoryData[].class);
                    Intrinsics.checkNotNullExpressionValue(value, "readValue(...)");
                    obj = value;
                }
            } catch (Exception unused) {
            }
        }
        RepositoryData[] repositoryDataArr = (RepositoryData[]) obj;
        return repositoryDataArr == null ? new RepositoryData[0] : repositoryDataArr;
    }

// Method: m8444$r8$lambda$cLoECPSOsAUxOWH8PhHki33aE(java.io.File): boolean (overload=0, repr=smali, evidence=ev_f8836bb374615f64b7ae04c33c38d1e824ec7fcde851043467ef921c80daf911)
.method public static synthetic $r8$lambda$cLoE-CPSOsAUxOWH8-PhHki33aE(Ljava/io/File;)Z
    .registers 1

    invoke-static {p0}, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->removeRepository$lambda$1$0(Ljava/io/File;)Z

    move-result p0

    return p0
.end method

// Method: parsePlugins(java.lang.String, kotlin.coroutines.Continuation<? super java.util.List<com.lagradost.cloudstream3.plugins.SitePlugin>>): java.lang.Object (overload=0, repr=java, evidence=ev_9ea818e548128436ac914d6befc1ff41d1253675da04459a5cf930e3e3dc9a1e)
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object parsePlugins(String str, Continuation<? super List<SitePlugin>> continuation) throws JsonProcessingException {
        AnonymousClass1 anonymousClass1;
        List list;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Requests app2 = MainActivityKt.getApp();
                String strConvertRawGitUrl = convertRawGitUrl(str);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.label = 1;
                Object obj2 = Requests.get$default(app2, strConvertRawGitUrl, null, null, null, null, false, 0, null, 0L, null, false, null, anonymousClass1, 4094, null);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = obj2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AppUtils appUtils = AppUtils.INSTANCE;
            String text = ((NiceResponse) obj).getText();
            Object value = null;
            if (text != null) {
                try {
                    value = MainAPIKt.getMapper().readValue(text, new TypeReference<SitePlugin[]>() { // from class: com.lagradost.cloudstream3.plugins.RepositoryManager$parsePlugins$$inlined$tryParseJson$1
                    });
                } catch (Exception unused) {
                }
            }
            SitePlugin[] sitePluginArr = (SitePlugin[]) value;
            return (sitePluginArr == null || (list = ArraysKt.toList(sitePluginArr)) == null) ? CollectionsKt.emptyList() : list;
        } catch (Throwable th) {
            ArchComponentExtKt.logError(th);
            return CollectionsKt.emptyList();
        }
    }

// Method: parseRepoUrl(java.lang.String, kotlin.coroutines.Continuation<? super java.lang.String>): java.lang.Object (overload=0, repr=java, evidence=ev_7a0a444076bb2cf5133e67c9f552e466245017929c5493d8b1b51b7ed56248dd)
    public final Object parseRepoUrl(String str, Continuation<? super String> continuation) {
        String string = StringsKt.trim((CharSequence) str).toString();
        String str2 = string;
        if (new Regex("^https?://").containsMatchIn(str2)) {
            return string;
        }
        if (new Regex("^(cloudstreamrepo://)|(https://cs\\.repo/\\??)").containsMatchIn(str2)) {
            String strReplace = new Regex("^(cloudstreamrepo://)|(https://cs\\.repo/\\??)").replace(str2, "");
            if (new Regex("^https?://").containsMatchIn(strReplace)) {
                return string;
            }
            return Utils.HTTPS + strReplace;
        }
        if (new Regex("^[a-zA-Z0-9!_-]+$").matches(str2)) {
            return ArchComponentExtKt.safeAsync(new AnonymousClass3(string, null), continuation);
        }
        return null;
    }

// Method: parseRepository(java.lang.String, kotlin.coroutines.Continuation<? super com.lagradost.cloudstream3.plugins.Repository>): java.lang.Object (overload=0, repr=java, evidence=ev_c64906f65ab84689576dde904fddc65eb5b284688d3d446278c20b3b57c66970)
    public final Object parseRepository(String str, Continuation<? super Repository> continuation) {
        return ArchComponentExtKt.safeAsync(new AnonymousClass2(str, null), continuation);
    }

// Method: removeRepository(android.content.Context, com.lagradost.cloudstream3.ui.settings.extensions.RepositoryData, kotlin.coroutines.Continuation<? super kotlin.Unit>): java.lang.Object (overload=0, repr=smali, evidence=ev_58836ae3c078815eaf696e9447bb99462b54571c306c1094f97954e1aa349605)
.method public final removeRepository(Landroid/content/Context;Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p3, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;

    if-eqz v0, :cond_14

    move-object v0, p3

    check-cast v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;

    iget v1, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->label:I

    const/high16 v2, -0x80000000

    and-int/2addr v1, v2

    if-eqz v1, :cond_14

    iget p0, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->label:I

    sub-int/2addr p0, v2

    iput p0, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->label:I

    goto :goto_19

    :cond_14
    new-instance v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;

    invoke-direct {v0, p0, p3}, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;-><init>(Lcom/lagradost/cloudstream3/plugins/RepositoryManager;Lkotlin/coroutines/Continuation;)V

    :goto_19
    iget-object p0, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object p3

    .line 283
    iget v1, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->label:I

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v1, :cond_62

    if-eq v1, v4, :cond_48

    if-ne v1, v2, :cond_40

    iget-object p1, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->L$3:Ljava/lang/Object;

    check-cast p1, Ljava/io/File;

    iget-object p1, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->L$2:Ljava/lang/Object;

    check-cast p1, Ljava/io/File;

    iget-object p1, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->L$1:Ljava/lang/Object;

    check-cast p1, Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    iget-object p1, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->L$0:Ljava/lang/Object;

    check-cast p1, Landroid/content/Context;

    invoke-static {p0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto/16 :goto_127

    :cond_40
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_48
    iget p1, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->I$0:I

    iget-object p1, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->L$3:Ljava/lang/Object;

    check-cast p1, Lkotlinx/coroutines/sync/Mutex;

    iget-object p2, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->L$2:Ljava/lang/Object;

    check-cast p2, Ljava/io/File;

    iget-object v1, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->L$1:Ljava/lang/Object;

    check-cast v1, Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    iget-object v4, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->L$0:Ljava/lang/Object;

    check-cast v4, Landroid/content/Context;

    invoke-static {p0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object p0, p2

    move-object p2, v1

    move-object v1, p1

    move-object p1, v4

    goto :goto_8a

    :cond_62
    invoke-static {p0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 284
    new-instance p0, Ljava/io/File;

    invoke-virtual {p1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v1

    const-string v6, "Extensions"

    invoke-direct {p0, v1, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 286
    sget-object v1, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->repoLock:Lkotlinx/coroutines/sync/Mutex;

    .line 389
    invoke-static {p1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    iput-object v6, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->L$0:Ljava/lang/Object;

    iput-object p2, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->L$1:Ljava/lang/Object;

    iput-object p0, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->L$2:Ljava/lang/Object;

    iput-object v1, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->L$3:Ljava/lang/Object;

    iput v3, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->I$0:I

    iput v4, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->label:I

    invoke-interface {v1, v5, v0}, Lkotlinx/coroutines/sync/Mutex;->lock(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, p3, :cond_8a

    goto/16 :goto_126

    .line 287
    :cond_8a
    :goto_8a
    :try_start_8a
    sget-object v4, Lcom/lagradost/cloudstream3/WaveStreamApp;->Companion:Lcom/lagradost/cloudstream3/WaveStreamApp$Companion;

    .line 392
    invoke-virtual {v4}, Lcom/lagradost/cloudstream3/WaveStreamApp$Companion;->getContext()Landroid/content/Context;

    move-result-object v4
    :try_end_90
    .catchall {:try_start_8a .. :try_end_90} :catchall_12a

    const-string v6, "REPOSITORIES_KEY"

    if-eqz v4, :cond_b1

    :try_start_94
    sget-object v7, Lcom/lagradost/cloudstream3/utils/DataStore;->INSTANCE:Lcom/lagradost/cloudstream3/utils/DataStore;
    :try_end_96
    .catchall {:try_start_94 .. :try_end_96} :catchall_12a

    .line 395
    :try_start_96
    invoke-virtual {v7, v4}, Lcom/lagradost/cloudstream3/utils/DataStore;->getSharedPrefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v4

    invoke-interface {v4, v6, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_a1

    goto :goto_b1

    .line 397
    :cond_a1
    invoke-virtual {v7}, Lcom/lagradost/cloudstream3/utils/DataStore;->getMapper()Lcom/fasterxml/jackson/databind/json/JsonMapper;

    move-result-object v7

    const-class v8, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    invoke-virtual {v7, v4, v8}, Lcom/fasterxml/jackson/databind/json/JsonMapper;->readValue(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v4

    const-string v7, "readValue(...)"

    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_b0
    .catch Ljava/lang/Exception; {:try_start_96 .. :try_end_b0} :catch_b1
    .catchall {:try_start_96 .. :try_end_b0} :catchall_12a

    goto :goto_b2

    :catch_b1
    :cond_b1
    :goto_b1
    move-object v4, v5

    .line 287
    :goto_b2
    :try_start_b2
    check-cast v4, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    if-nez v4, :cond_b8

    new-array v4, v3, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    .line 400
    :cond_b8
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    check-cast v7, Ljava/util/Collection;

    .line 401
    array-length v8, v4

    :goto_c0
    if-ge v3, v8, :cond_d8

    aget-object v9, v4, v3

    .line 289
    invoke-virtual {v9}, Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;->getUrl()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {p2}, Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;->getUrl()Ljava/lang/String;

    move-result-object v11

    invoke-static {v10, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_d5

    .line 401
    invoke-interface {v7, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_d5
    add-int/lit8 v3, v3, 0x1

    goto :goto_c0

    .line 402
    :cond_d8
    check-cast v7, Ljava/util/List;

    .line 290
    sget-object v3, Lcom/lagradost/cloudstream3/WaveStreamApp;->Companion:Lcom/lagradost/cloudstream3/WaveStreamApp$Companion;

    invoke-virtual {v3, v6, v7}, Lcom/lagradost/cloudstream3/WaveStreamApp$Companion;->setKey(Ljava/lang/String;Ljava/lang/Object;)V

    .line 291
    sget-object v3, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_e1
    .catchall {:try_start_b2 .. :try_end_e1} :catchall_12a

    .line 403
    invoke-interface {v1, v5}, Lkotlinx/coroutines/sync/Mutex;->unlock(Ljava/lang/Object;)V

    .line 293
    new-instance v1, Ljava/io/File;

    .line 295
    sget-object v3, Lcom/lagradost/cloudstream3/plugins/PluginManager;->INSTANCE:Lcom/lagradost/cloudstream3/plugins/PluginManager;

    invoke-virtual {p2}, Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;->getUrl()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->getPluginSanitizedFileName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 293
    invoke-direct {v1, p0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 300
    new-instance v3, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$$ExternalSyntheticLambda2;

    invoke-direct {v3, v1}, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$$ExternalSyntheticLambda2;-><init>(Ljava/io/File;)V

    invoke-static {v3}, Lcom/lagradost/cloudstream3/mvvm/ArchComponentExtKt;->safe(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 307
    sget-object v3, Lcom/lagradost/cloudstream3/plugins/PluginManager;->INSTANCE:Lcom/lagradost/cloudstream3/plugins/PluginManager;

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v4

    const-string v5, "getAbsolutePath(...)"

    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    iput-object p1, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->L$0:Ljava/lang/Object;

    invoke-static {p2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    iput-object p1, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->L$1:Ljava/lang/Object;

    invoke-static {p0}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    iput-object p0, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->L$2:Ljava/lang/Object;

    invoke-static {v1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    iput-object p0, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->L$3:Ljava/lang/Object;

    iput v2, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRepository$1;->label:I

    invoke-virtual {v3, v4, v0}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->deleteRepositoryData(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, p3, :cond_127

    :goto_126
    return-object p3

    .line 308
    :cond_127
    :goto_127
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0

    :catchall_12a
    move-exception p0

    .line 403
    invoke-interface {v1, v5}, Lkotlinx/coroutines/sync/Mutex;->unlock(Ljava/lang/Object;)V

    throw p0
.end method

// Method: removeRepository$lambda$1(java.io.File): java.io.File[] (overload=0, repr=smali, evidence=ev_5c9df346e3d0eab58f1b3d61ad2112ba01c4b72ee3505990633244464222180f)
.method static final removeRepository$lambda$1(Ljava/io/File;)[Ljava/io/File;
    .registers 2

    .line 301
    new-instance v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$$ExternalSyntheticLambda3;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$$ExternalSyntheticLambda3;-><init>()V

    invoke-virtual {p0, v0}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    move-result-object p0

    return-object p0
.end method

// Method: removeRepository$lambda$1$0(java.io.File): boolean (overload=0, repr=java, evidence=ev_0a1bbff14daab5151c9d9203f2d08a90455f7a8be004002b852f449af88168f6)
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeRepository$lambda$1$0(File plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        PluginManager pluginManager = PluginManager.INSTANCE;
        String absolutePath = plugin.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        pluginManager.unloadPlugin(absolutePath);
        return false;
    }

// Method: removeRetiredRepositories(android.content.Context, kotlin.coroutines.Continuation<? super kotlin.Unit>): java.lang.Object (overload=0, repr=smali, evidence=ev_e789e7675db208feed5a5f335a140aef558e1142f698819891e83b774ff6ccee)
.method public final removeRetiredRepositories(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    instance-of v2, v0, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;

    if-eqz v2, :cond_18

    move-object v2, v0

    check-cast v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;

    iget v3, v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->label:I

    const/high16 v4, -0x80000000

    and-int/2addr v3, v4

    if-eqz v3, :cond_18

    iget v0, v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->label:I

    sub-int/2addr v0, v4

    iput v0, v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->label:I

    goto :goto_1d

    :cond_18
    new-instance v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;

    invoke-direct {v2, v1, v0}, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;-><init>(Lcom/lagradost/cloudstream3/plugins/RepositoryManager;Lkotlin/coroutines/Continuation;)V

    :goto_1d
    iget-object v0, v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v3

    .line 109
    iget v4, v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->label:I

    const-string v5, "RepositoryManager"

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v8, 0x0

    if-eqz v4, :cond_70

    if-ne v4, v7, :cond_68

    iget v4, v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->I$2:I

    iget v4, v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->I$1:I

    iget v9, v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->I$0:I

    iget-object v10, v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->L$7:Ljava/lang/Object;

    check-cast v10, Ljava/io/File;

    iget-object v10, v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->L$6:Ljava/lang/Object;

    check-cast v10, Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    iget-object v11, v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->L$5:Ljava/lang/Object;

    check-cast v11, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    iget-object v12, v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->L$4:Ljava/lang/Object;

    check-cast v12, Ljava/util/List;

    iget-object v13, v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->L$3:Ljava/lang/Object;

    check-cast v13, Ljava/util/Set;

    iget-object v14, v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->L$2:Ljava/lang/Object;

    check-cast v14, Ljava/util/Set;

    iget-object v15, v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->L$1:Ljava/lang/Object;

    check-cast v15, Ljava/io/File;

    iget-object v7, v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->L$0:Ljava/lang/Object;

    check-cast v7, Landroid/content/Context;

    :try_start_54
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_57
    .catch Ljava/lang/Exception; {:try_start_54 .. :try_end_57} :catch_5f

    move-object/from16 v21, v13

    move-object/from16 v16, v14

    move-object v13, v6

    move v14, v8

    goto/16 :goto_263

    :catch_5f
    move-exception v0

    move-object/from16 v21, v13

    move-object/from16 v16, v14

    move-object v13, v6

    move v14, v8

    goto/16 :goto_24c

    :cond_68
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_70
    invoke-static {v0}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 110
    new-instance v0, Ljava/io/File;

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v4

    const-string v7, "Extensions"

    invoke-direct {v0, v4, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 113
    invoke-virtual {v1}, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->getPREBUILT_REPOSITORIES()[Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    move-result-object v4

    .line 314
    new-instance v7, Ljava/util/ArrayList;

    array-length v9, v4

    invoke-direct {v7, v9}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v7, Ljava/util/Collection;

    .line 315
    array-length v9, v4

    move v10, v8

    :goto_8c
    if-ge v10, v9, :cond_9a

    aget-object v11, v4, v10

    .line 113
    invoke-virtual {v11}, Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;->getUrl()Ljava/lang/String;

    move-result-object v11

    .line 316
    invoke-interface {v7, v11}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v10, v10, 0x1

    goto :goto_8c

    .line 317
    :cond_9a
    check-cast v7, Ljava/util/List;

    .line 314
    check-cast v7, Ljava/lang/Iterable;

    .line 113
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v4

    .line 114
    invoke-virtual {v1}, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->getRepositories()[Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    move-result-object v7

    .line 318
    new-instance v9, Ljava/util/ArrayList;

    array-length v10, v7

    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v9, Ljava/util/Collection;

    .line 319
    array-length v10, v7

    move v11, v8

    :goto_b0
    if-ge v11, v10, :cond_be

    aget-object v12, v7, v11

    .line 114
    invoke-virtual {v12}, Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;->getUrl()Ljava/lang/String;

    move-result-object v12

    .line 320
    invoke-interface {v9, v12}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v11, v11, 0x1

    goto :goto_b0

    .line 321
    :cond_be
    check-cast v9, Ljava/util/List;

    .line 318
    check-cast v9, Ljava/lang/Iterable;

    .line 114
    invoke-static {v9}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v7

    .line 115
    sget-object v9, Lcom/lagradost/cloudstream3/WaveStreamApp;->Companion:Lcom/lagradost/cloudstream3/WaveStreamApp$Companion;

    .line 322
    invoke-virtual {v9}, Lcom/lagradost/cloudstream3/WaveStreamApp$Companion;->getContext()Landroid/content/Context;

    move-result-object v9

    const-string v10, "wave_last_prebuilt_repos"

    if-eqz v9, :cond_ed

    sget-object v11, Lcom/lagradost/cloudstream3/utils/DataStore;->INSTANCE:Lcom/lagradost/cloudstream3/utils/DataStore;

    .line 325
    :try_start_d2
    invoke-virtual {v11, v9}, Lcom/lagradost/cloudstream3/utils/DataStore;->getSharedPrefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v9

    invoke-interface {v9, v10, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-nez v9, :cond_dd

    goto :goto_ed

    .line 327
    :cond_dd
    invoke-virtual {v11}, Lcom/lagradost/cloudstream3/utils/DataStore;->getMapper()Lcom/fasterxml/jackson/databind/json/JsonMapper;

    move-result-object v11

    const-class v12, [Ljava/lang/String;

    invoke-virtual {v11, v9, v12}, Lcom/fasterxml/jackson/databind/json/JsonMapper;->readValue(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v9

    const-string v11, "readValue(...)"

    invoke-static {v9, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_ec
    .catch Ljava/lang/Exception; {:try_start_d2 .. :try_end_ec} :catch_ed

    goto :goto_ee

    :catch_ed
    :cond_ed
    :goto_ed
    move-object v9, v6

    .line 115
    :goto_ee
    check-cast v9, [Ljava/lang/String;

    if-nez v9, :cond_f4

    new-array v9, v8, [Ljava/lang/String;

    .line 330
    :cond_f4
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    check-cast v11, Ljava/util/Collection;

    .line 331
    array-length v12, v9

    move v13, v8

    :goto_fd
    if-ge v13, v12, :cond_113

    aget-object v14, v9, v13

    .line 116
    invoke-interface {v4, v14}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_110

    invoke-interface {v7, v14}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_110

    .line 331
    invoke-interface {v11, v14}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_110
    add-int/lit8 v13, v13, 0x1

    goto :goto_fd

    .line 332
    :cond_113
    check-cast v11, Ljava/util/List;

    .line 330
    check-cast v11, Ljava/lang/Iterable;

    .line 333
    new-instance v9, Ljava/util/ArrayList;

    const/16 v12, 0xa

    invoke-static {v11, v12}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v12

    invoke-direct {v9, v12}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v9, Ljava/util/Collection;

    .line 334
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_128
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_13f

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    .line 335
    check-cast v12, Ljava/lang/String;

    .line 117
    new-instance v13, Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    const-string v14, "Retired"

    invoke-direct {v13, v14, v12}, Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 335
    invoke-interface {v9, v13}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_128

    .line 336
    :cond_13f
    check-cast v9, Ljava/util/List;

    .line 118
    sget-object v11, Lcom/lagradost/cloudstream3/WaveStreamApp;->Companion:Lcom/lagradost/cloudstream3/WaveStreamApp$Companion;

    move-object v12, v4

    check-cast v12, Ljava/util/Collection;

    .line 338
    new-array v13, v8, [Ljava/lang/String;

    invoke-interface {v12, v13}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v12

    .line 118
    invoke-virtual {v11, v10, v12}, Lcom/lagradost/cloudstream3/WaveStreamApp$Companion;->setKey(Ljava/lang/String;Ljava/lang/Object;)V

    .line 119
    sget-object v10, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->RETIRED_REPOSITORIES:[Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    move-object v11, v9

    check-cast v11, Ljava/util/Collection;

    invoke-static {v10, v11}, Lkotlin/collections/ArraysKt;->plus([Ljava/lang/Object;Ljava/util/Collection;)[Ljava/lang/Object;

    move-result-object v10

    check-cast v10, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    array-length v11, v10

    move-object v15, v0

    move-object v14, v4

    move-object v13, v7

    move-object v12, v9

    move-object v4, v2

    move v9, v8

    move-object/from16 v2, p1

    :goto_163
    if-ge v9, v11, :cond_271

    aget-object v7, v10, v9

    .line 120
    new-instance v0, Ljava/io/File;

    sget-object v6, Lcom/lagradost/cloudstream3/plugins/PluginManager;->INSTANCE:Lcom/lagradost/cloudstream3/plugins/PluginManager;

    invoke-virtual {v7}, Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;->getUrl()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->getPluginSanitizedFileName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-direct {v0, v15, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 121
    invoke-virtual {v1}, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->getRepositories()[Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    move-result-object v6

    .line 339
    array-length v8, v6

    move-object/from16 p1, v0

    const/4 v0, 0x0

    :goto_17e
    if-ge v0, v8, :cond_19b

    aget-object v17, v6, v0

    move/from16 v18, v0

    .line 121
    invoke-virtual/range {v17 .. v17}, Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;->getUrl()Ljava/lang/String;

    move-result-object v0

    move-object/from16 v17, v6

    invoke-virtual {v7}, Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;->getUrl()Ljava/lang/String;

    move-result-object v6

    invoke-static {v0, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_196

    const/4 v0, 0x1

    goto :goto_19c

    :cond_196
    add-int/lit8 v0, v18, 0x1

    move-object/from16 v6, v17

    goto :goto_17e

    :cond_19b
    const/4 v0, 0x0

    .line 122
    :goto_19c
    invoke-virtual/range {p1 .. p1}, Ljava/io/File;->exists()Z

    move-result v6

    if-nez v6, :cond_1ef

    if-nez v0, :cond_1ef

    sget-object v6, Lcom/lagradost/cloudstream3/plugins/PluginManager;->INSTANCE:Lcom/lagradost/cloudstream3/plugins/PluginManager;

    invoke-virtual {v6}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->getPluginsOnline()[Lcom/lagradost/cloudstream3/plugins/PluginData;

    move-result-object v6

    .line 341
    array-length v8, v6

    move-object/from16 v17, v6

    const/4 v6, 0x0

    :goto_1ae
    if-ge v6, v8, :cond_1e4

    aget-object v18, v17, v6

    .line 122
    invoke-virtual/range {v18 .. v18}, Lcom/lagradost/cloudstream3/plugins/PluginData;->getFilePath()Ljava/lang/String;

    move-result-object v18

    move/from16 v19, v6

    move-object/from16 v6, v18

    check-cast v6, Ljava/lang/CharSequence;

    move/from16 v18, v8

    invoke-virtual/range {p1 .. p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v8

    move-object/from16 v20, v12

    const-string v12, "getAbsolutePath(...)"

    invoke-static {v8, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, Ljava/lang/CharSequence;

    const/4 v12, 0x2

    move-object/from16 v21, v13

    move-object/from16 v16, v14

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-static {v6, v8, v14, v12, v13}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1d9

    goto :goto_1f7

    :cond_1d9
    add-int/lit8 v6, v19, 0x1

    move-object/from16 v14, v16

    move/from16 v8, v18

    move-object/from16 v12, v20

    move-object/from16 v13, v21

    goto :goto_1ae

    :cond_1e4
    move-object/from16 v20, v12

    move-object/from16 v21, v13

    move-object/from16 v16, v14

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v6, 0x1

    goto/16 :goto_268

    :cond_1ef
    move-object/from16 v20, v12

    move-object/from16 v21, v13

    move-object/from16 v16, v14

    const/4 v13, 0x0

    const/4 v14, 0x0

    .line 123
    :goto_1f7
    new-instance v6, Ljava/lang/StringBuilder;

    const-string v8, "Removing retired repository "

    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7}, Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;->getName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 125
    :try_start_20c
    iput-object v2, v4, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->L$0:Ljava/lang/Object;

    iput-object v15, v4, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->L$1:Ljava/lang/Object;

    invoke-static/range {v16 .. v16}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    iput-object v6, v4, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->L$2:Ljava/lang/Object;

    invoke-static/range {v21 .. v21}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    iput-object v6, v4, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->L$3:Ljava/lang/Object;

    invoke-static/range {v20 .. v20}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    iput-object v6, v4, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->L$4:Ljava/lang/Object;

    iput-object v10, v4, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->L$5:Ljava/lang/Object;

    iput-object v7, v4, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->L$6:Ljava/lang/Object;

    invoke-static/range {p1 .. p1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    iput-object v6, v4, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->L$7:Ljava/lang/Object;

    iput v9, v4, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->I$0:I

    iput v11, v4, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->I$1:I

    iput v0, v4, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->I$2:I

    const/4 v6, 0x1

    iput v6, v4, Lcom/lagradost/cloudstream3/plugins/RepositoryManager$removeRetiredRepositories$1;->label:I

    invoke-virtual {v1, v2, v7, v4}, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->removeRepository(Landroid/content/Context;Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0
    :try_end_239
    .catch Ljava/lang/Exception; {:try_start_20c .. :try_end_239} :catch_243

    if-ne v0, v3, :cond_23c

    return-object v3

    :cond_23c
    move-object v7, v2

    move-object v2, v4

    move v4, v11

    move-object/from16 v12, v20

    move-object v11, v10

    goto :goto_263

    :catch_243
    move-exception v0

    move-object v12, v7

    move-object v7, v2

    move-object v2, v4

    move v4, v11

    move-object v11, v10

    move-object v10, v12

    move-object/from16 v12, v20

    .line 127
    :goto_24c
    new-instance v6, Ljava/lang/StringBuilder;

    const-string v8, "Could not remove "

    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10}, Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;->getName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {v5, v6, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_263
    move-object v10, v11

    const/4 v6, 0x1

    move v11, v4

    move-object v4, v2

    move-object v2, v7

    :goto_268
    add-int/2addr v9, v6

    move-object v6, v13

    move v8, v14

    move-object/from16 v14, v16

    move-object/from16 v13, v21

    goto/16 :goto_163

    .line 131
    :cond_271
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

// Method: setConfigRepositories(java.util.List<com.lagradost.cloudstream3.ui.settings.extensions.RepositoryData>): void (overload=0, repr=java, evidence=ev_9790bed7ade107b7f280f56c2c00046618525c4f0427c31c38b307ae1884169f)
    public final void setConfigRepositories(List<RepositoryData> list) {
        configRepositories = list;
    }

// Method: sha256(java.io.File): java.lang.String (overload=0, repr=java, evidence=ev_f40f6e7c3e333add162093d0984e9b4318956a5a0327c2cf56b3a48ca9dab076)
    public final String sha256(File file) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(file, "file");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileInputStream fileInputStream2 = fileInputStream;
            byte[] bArr = new byte[8192];
            for (int i = fileInputStream2.read(bArr); i != -1; i = fileInputStream2.read(bArr)) {
                messageDigest.update(bArr, 0, i);
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileInputStream, null);
            StringBuilder sb = new StringBuilder("sha256-");
            byte[] bArrDigest = messageDigest.digest();
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            sb.append(ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.lagradost.cloudstream3.plugins.RepositoryManager$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RepositoryManager.sha256$lambda$1(((Byte) obj).byteValue());
                }
            }, 30, (Object) null));
            return sb.toString();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

// Method: sha256$lambda$1(byte): java.lang.CharSequence (overload=0, repr=java, evidence=ev_2ee93a5f5b976d06a85b8cb733caa1992075879ead7b5b817b5affc6be63a99c)
    static final CharSequence sha256$lambda$1(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
