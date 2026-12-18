// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_1affdb6890261f9433003050b2d133a5445b0063ce9a25eafe2cc6594d3ae678
// Class: com.lagradost.cloudstream3.plugins.PluginManager

// --- Fields ---
// java.lang.String CLOUD_STREAM_FOLDER;
// com.lagradost.cloudstream3.plugins.PluginManager INSTANCE;
// java.lang.String LOCAL_PLUGINS_PATH;
// java.lang.String TAG = {"type":"string","value":"PluginManager"};
// java.util.Map<dalvik.system.PathClassLoader, com.lagradost.cloudstream3.plugins.BasePlugin> classLoaders;
// java.lang.String currentlyLoading;
// boolean hasCreatedNotChanel;
// boolean loadedLocalPlugins;
// boolean loadedOnlinePlugins;
// kotlinx.coroutines.sync.Mutex lock;
// java.util.Map<java.lang.String, com.lagradost.cloudstream3.plugins.BasePlugin> plugins;
// java.util.Map<java.lang.String, com.lagradost.cloudstream3.plugins.BasePlugin> urlPlugins;

// --- Inner Classes ---
// com.lagradost.cloudstream3.plugins.PluginManager.OnlinePluginData
// com.lagradost.cloudstream3.plugins.PluginManager.AnonymousClass1
// com.lagradost.cloudstream3.plugins.PluginManager.AnonymousClass2
// com.lagradost.cloudstream3.plugins.PluginManager.AnonymousClass3
// com.lagradost.cloudstream3.plugins.PluginManager.AnonymousClass1
// com.lagradost.cloudstream3.plugins.PluginManager.AnonymousClass3
// com.lagradost.cloudstream3.plugins.PluginManager.AnonymousClass2
// com.lagradost.cloudstream3.plugins.PluginManager.AnonymousClass1
// com.lagradost.cloudstream3.plugins.PluginManager.AnonymousClass2
// com.lagradost.cloudstream3.plugins.PluginManager.AnonymousClass1
// com.lagradost.cloudstream3.plugins.PluginManager.AnonymousClass5
// com.lagradost.cloudstream3.plugins.PluginManager.AnonymousClass6
// com.lagradost.cloudstream3.plugins.PluginManager.AnonymousClass1
// com.lagradost.cloudstream3.plugins.PluginManager.AnonymousClass1
// com.lagradost.cloudstream3.plugins.PluginManager.AnonymousClass1
// com.lagradost.cloudstream3.plugins.PluginManager.AnonymousClass2
// com.lagradost.cloudstream3.plugins.PluginManager.AnonymousClass1
// com.lagradost.cloudstream3.plugins.PluginManager.AnonymousClass1
// com.lagradost.cloudstream3.plugins.PluginManager.AnonymousClass1

// Method: $r8$lambda$8t7hR3CHYWGCeOpPyg4m8WqAxNs(java.io.File): kotlin.Unit (overload=0, repr=smali, evidence=ev_7075469dd94e6f1fad2d2896f440bd59202ec356c6bf9b4792c168ee7f6ae2e3)
.method public static synthetic $r8$lambda$8t7hR3CHYWGCeOpPyg4m8WqAxNs(Ljava/io/File;)Lkotlin/Unit;
    .registers 1

    invoke-static {p0}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->deleteRepositoryData$lambda$0$1(Ljava/io/File;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

// Method: $r8$lambda$I77yW1irRXPG5kCt0BST_UzzUxA(kotlin.jvm.functions.Function1, java.lang.Object): boolean (overload=0, repr=smali, evidence=ev_76187560a6a42fcf12e8ca39f7d6b7e8bb9c70a2c3d2b01aa2963ba26470c5d9)
.method public static synthetic $r8$lambda$I77yW1irRXPG5kCt0BST_UzzUxA(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Z
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->unloadPlugin$lambda$4$1(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

// Method: $r8$lambda$N8cu24rzQGXTEDXu9rVhm4hUQas(java.io.File): boolean (overload=0, repr=smali, evidence=ev_9a25da32ac9fac9d157076fe24de2a532a6353d26545aedb98964a38c3a09631)
.method public static synthetic $r8$lambda$N8cu24rzQGXTEDXu9rVhm4hUQas(Ljava/io/File;)Z
    .registers 1

    invoke-static {p0}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->deleteAllOatFiles$lambda$0$0(Ljava/io/File;)Z

    move-result p0

    return p0
.end method

// Method: $r8$lambda$XoAdxOwoN1Ht_4K7cjlOsjXWjN8(com.lagradost.cloudstream3.plugins.BasePlugin, com.lagradost.cloudstream3.plugins.BasePlugin): boolean (overload=0, repr=smali, evidence=ev_8f862ff75a3983e15d66d594e7bb2184ca4fd08a4791105bb026391965e9ae64)
.method public static synthetic $r8$lambda$XoAdxOwoN1Ht_4K7cjlOsjXWjN8(Lcom/lagradost/cloudstream3/plugins/BasePlugin;Lcom/lagradost/cloudstream3/plugins/BasePlugin;)Z
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->unloadPlugin$lambda$4$0(Lcom/lagradost/cloudstream3/plugins/BasePlugin;Lcom/lagradost/cloudstream3/plugins/BasePlugin;)Z

    move-result p0

    return p0
.end method

// Method: $r8$lambda$a5e8nrOSpFytD2z0y23UOsN0n8U(com.lagradost.cloudstream3.plugins.BasePlugin, com.lagradost.cloudstream3.plugins.BasePlugin): boolean (overload=0, repr=smali, evidence=ev_013064ca817196f1607c46e7e58ade3fb1ba7801a38d7a1fdd61dc65d09d36ef)
.method public static synthetic $r8$lambda$a5e8nrOSpFytD2z0y23UOsN0n8U(Lcom/lagradost/cloudstream3/plugins/BasePlugin;Lcom/lagradost/cloudstream3/plugins/BasePlugin;)Z
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->unloadPlugin$lambda$6$0(Lcom/lagradost/cloudstream3/plugins/BasePlugin;Lcom/lagradost/cloudstream3/plugins/BasePlugin;)Z

    move-result p0

    return p0
.end method

// Method: $r8$lambda$d5nPN7KAJXeiOYs2lHvM87dHPMw(kotlin.jvm.functions.Function1, java.lang.Object): boolean (overload=0, repr=smali, evidence=ev_0fa1caeb740c78e94329acc537b49b8ff6737e5b56b631c08a0097ed44033409)
.method public static synthetic $r8$lambda$d5nPN7KAJXeiOYs2lHvM87dHPMw(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Z
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->unloadPlugin$lambda$3$1(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

// Method: $r8$lambda$kop3bTGi2foEFaK_AFx6IW68W1Q(kotlin.jvm.functions.Function1, java.lang.Object): boolean (overload=0, repr=smali, evidence=ev_3ae57e07bdce818cab95b8927d0a7988044e4b41f379d9807a4d03bf69694341)
.method public static synthetic $r8$lambda$kop3bTGi2foEFaK_AFx6IW68W1Q(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Z
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->unloadPlugin$lambda$1$1(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

// Method: $r8$lambda$odG_Xcj9BLCP05YXbnK1iu8T0AA(com.lagradost.cloudstream3.plugins.BasePlugin, com.lagradost.cloudstream3.MainAPI): boolean (overload=0, repr=smali, evidence=ev_6e19138ad601dbd3e783cc6f31261873d2863b9c71dfeb9210ae400ed1dd8f08)
.method public static synthetic $r8$lambda$odG_Xcj9BLCP05YXbnK1iu8T0AA(Lcom/lagradost/cloudstream3/plugins/BasePlugin;Lcom/lagradost/cloudstream3/MainAPI;)Z
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->unloadPlugin$lambda$1$0(Lcom/lagradost/cloudstream3/plugins/BasePlugin;Lcom/lagradost/cloudstream3/MainAPI;)Z

    move-result p0

    return p0
.end method

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_be8297aae161eb856ba7b52c7d2152e6966944bcf7226587cf77d65bac255bce)
.method static constructor <clinit>()V
    .registers 3

    new-instance v0, Lcom/lagradost/cloudstream3/plugins/PluginManager;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/plugins/PluginManager;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/plugins/PluginManager;->INSTANCE:Lcom/lagradost/cloudstream3/plugins/PluginManager;

    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 115
    invoke-static {v2, v0, v1}, Lkotlinx/coroutines/sync/MutexKt;->Mutex$default(ZILjava/lang/Object;)Lkotlinx/coroutines/sync/Mutex;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/plugins/PluginManager;->lock:Lkotlinx/coroutines/sync/Mutex;

    .line 186
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    move-result-object v1

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "/Cloudstream3/"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/plugins/PluginManager;->CLOUD_STREAM_FOLDER:Ljava/lang/String;

    .line 188
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "plugins"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/plugins/PluginManager;->LOCAL_PLUGINS_PATH:Ljava/lang/String;

    .line 194
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    check-cast v0, Ljava/util/Map;

    sput-object v0, Lcom/lagradost/cloudstream3/plugins/PluginManager;->plugins:Ljava/util/Map;

    .line 198
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    check-cast v0, Ljava/util/Map;

    sput-object v0, Lcom/lagradost/cloudstream3/plugins/PluginManager;->urlPlugins:Ljava/util/Map;

    .line 201
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    check-cast v0, Ljava/util/Map;

    sput-object v0, Lcom/lagradost/cloudstream3/plugins/PluginManager;->classLoaders:Ljava/util/Map;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=java, evidence=ev_66b5555f7241ff853f9df988889d39bcf1a5737ddd915830a4ad31e9552874ba)
    private PluginManager() {
    }

// Method: ___DO_NOT_CALL_FROM_A_PLUGIN_downloadNotExistingPluginsAndLoad(android.app.Activity, com.lagradost.cloudstream3.AutoDownloadMode, kotlin.coroutines.Continuation<? super kotlin.Unit>): java.lang.Object (overload=0, repr=java, evidence=ev_d6fbad1e1d5cc05d8ced83cdbbcb20d645a4960fb66b8bcfbf012f91503921b1)
    /* JADX WARN: Code duplicated, block: B:101:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:108:0x032d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0333  */
    /* JADX WARN: Code duplicated, block: B:113:0x033b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0389  */
    /* JADX WARN: Code duplicated, block: B:159:0x038c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Instruction removed from duplicated block: B:101:0x02c3, please report this as an issue */
    public final Object ___DO_NOT_CALL_FROM_A_PLUGIN_downloadNotExistingPluginsAndLoad(Activity activity, AutoDownloadMode autoDownloadMode, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Object value;
        RepositoryData[] repositoryDataArr;
        Activity activity2;
        List list;
        AutoDownloadMode autoDownloadMode2;
        Object value2;
        Object value3;
        List list2;
        Activity activity3;
        String repositoryUrl;
        Iterator it;
        Activity activity4;
        File pluginPath;
        String language;
        OnlinePluginData onlinePluginData;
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
            assertNonRecursiveCallstack();
            ArrayList arrayList = new ArrayList();
            Context context = WaveStreamApp.INSTANCE.getContext();
            if (context != null) {
                DataStore dataStore = DataStore.INSTANCE;
                try {
                    String string = dataStore.getSharedPrefs(context).getString(ExtensionsViewModelKt.REPOSITORIES_KEY, null);
                    if (string == null) {
                        value = null;
                    } else {
                        value = dataStore.getMapper().readValue(string, (Class<Object>) RepositoryData[].class);
                        Intrinsics.checkNotNullExpressionValue(value, "readValue(...)");
                    }
                } catch (Exception unused) {
                }
            } else {
                value = null;
            }
            RepositoryData[] repositoryDataArr2 = (RepositoryData[]) value;
            if (repositoryDataArr2 == null) {
                repositoryDataArr2 = new RepositoryData[0];
            }
            repositoryDataArr = (RepositoryData[]) ArraysKt.plus((Object[]) repositoryDataArr2, (Object[]) RepositoryManager.INSTANCE.getPREBUILT_REPOSITORIES());
            List list3 = ArraysKt.toList(repositoryDataArr);
            PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_downloadNotExistingPluginsAndLoad$onlinePlugins$1 pluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_downloadNotExistingPluginsAndLoad$onlinePlugins$1 = new PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_downloadNotExistingPluginsAndLoad$onlinePlugins$1(null);
            activity2 = activity;
            anonymousClass1.L$0 = activity2;
            anonymousClass1.L$1 = autoDownloadMode;
            anonymousClass1.L$2 = arrayList;
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(repositoryDataArr);
            anonymousClass1.label = 1;
            Object objAmap = ParCollectionsKt.amap(list3, pluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_downloadNotExistingPluginsAndLoad$onlinePlugins$1, anonymousClass1);
            if (objAmap == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
            obj = objAmap;
            autoDownloadMode2 = autoDownloadMode;
        } else {
            if (i == 1) {
                repositoryDataArr = (RepositoryData[]) anonymousClass1.L$3;
                list = (List) anonymousClass1.L$2;
                autoDownloadMode2 = (AutoDownloadMode) anonymousClass1.L$1;
                activity2 = (Activity) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j = anonymousClass1.J$0;
                list2 = (List) anonymousClass1.L$2;
                activity3 = (Activity) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Coroutines.INSTANCE.main(this, new AnonymousClass3(list2, activity3, null));
            MainActivity.INSTANCE.getAfterPluginsLoadedEvent().invoke(Boxing.boxBoolean(false));
            Log.i(TAG, "Plugin download done!");
            return Unit.INSTANCE;
        }
        List listFlatten = CollectionsKt.flatten((Iterable) obj);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listFlatten) {
            if (hashSet.add(((SitePlugin) ((Pair) obj2).getSecond()).getUrl())) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = arrayList2;
        Activity activity5 = activity2;
        HashSet<String> apiProviderLangSettings = AppContextUtils.INSTANCE.getApiProviderLangSettings(activity5);
        PluginData[] pluginsOnline = getPluginsOnline();
        ArrayList arrayList4 = new ArrayList(pluginsOnline.length);
        int length = pluginsOnline.length;
        int i2 = 0;
        while (i2 < length) {
            arrayList4.add(pluginsOnline[i2].getFilePath());
            i2++;
            repositoryDataArr = repositoryDataArr;
        }
        RepositoryData[] repositoryDataArr3 = repositoryDataArr;
        HashSet hashSet2 = CollectionsKt.toHashSet(arrayList4);
        long jCurrentTimeMillis = System.currentTimeMillis() / 86400000;
        Context context2 = WaveStreamApp.INSTANCE.getContext();
        if (context2 != null) {
            DataStore dataStore2 = DataStore.INSTANCE;
            try {
                String string2 = dataStore2.getSharedPrefs(context2).getString(PluginManagerKt.PLUGIN_RETRIED_KEY, null);
                if (string2 == null) {
                    value2 = null;
                } else {
                    value2 = dataStore2.getMapper().readValue(string2, (Class<Object>) String[].class);
                    Intrinsics.checkNotNullExpressionValue(value2, "readValue(...)");
                }
            } catch (Exception unused2) {
            }
        } else {
            value2 = null;
        }
        String[] strArr = (String[]) value2;
        if (strArr == null) {
            strArr = new String[0];
        }
        ArrayList arrayList5 = new ArrayList();
        int length2 = strArr.length;
        String[] strArr2 = strArr;
        int i3 = 0;
        while (i3 < length2) {
            int i4 = i3;
            String str = strArr2[i4];
            int i5 = length2;
            Object obj3 = coroutine_suspended;
            AnonymousClass1 anonymousClass2 = anonymousClass1;
            List list4 = list;
            if (StringsKt.endsWith$default(str, "#" + jCurrentTimeMillis, false, 2, (Object) null)) {
                arrayList5.add(str);
            }
            i3 = i4 + 1;
            length2 = i5;
            coroutine_suspended = obj3;
            anonymousClass1 = anonymousClass2;
            list = list4;
        }
        AnonymousClass1 anonymousClass3 = anonymousClass1;
        Object obj4 = coroutine_suspended;
        List list5 = list;
        HashSet hashSet3 = CollectionsKt.toHashSet(arrayList5);
        Context context3 = WaveStreamApp.INSTANCE.getContext();
        if (context3 != null) {
            DataStore dataStore3 = DataStore.INSTANCE;
            try {
                String string3 = dataStore3.getSharedPrefs(context3).getString(PluginManagerKt.PLUGIN_RETRIED_KEY, null);
                if (string3 == null) {
                    value3 = null;
                } else {
                    value3 = dataStore3.getMapper().readValue(string3, (Class<Object>) String[].class);
                    Intrinsics.checkNotNullExpressionValue(value3, "readValue(...)");
                }
            } catch (Exception unused3) {
            }
        } else {
            value3 = null;
        }
        String[] strArr3 = (String[]) value3;
        if (strArr3 == null) {
            strArr3 = new String[0];
        }
        Set set = ArraysKt.toSet(strArr3);
        ArrayList arrayList6 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            SitePlugin sitePlugin = (SitePlugin) pair.getSecond();
            List<String> tvTypes = sitePlugin.getTvTypes();
            if (tvTypes == null) {
                tvTypes = CollectionsKt.emptyList();
            }
            if (StringsKt.isBlank(sitePlugin.getUrl()) || (repositoryUrl = sitePlugin.getRepositoryUrl()) == null || StringsKt.isBlank(repositoryUrl)) {
                it = it2;
                activity4 = activity2;
            } else {
                it = it2;
                Set<String> disabled = RemoteConfig.INSTANCE.current(activity5).getExtensions().getDisabled();
                if ((disabled instanceof Collection) && disabled.isEmpty()) {
                    activity4 = activity2;
                    pluginPath = INSTANCE.getPluginPath(activity5, sitePlugin.getInternalName(), (String) pair.getFirst());
                    if (pluginPath.exists()) {
                        String str2 = sitePlugin.getUrl() + '#' + sitePlugin.getVersion() + '#' + jCurrentTimeMillis;
                        if (hashSet2.contains(pluginPath.getAbsolutePath())) {
                        }
                        Log.i(TAG, "Skip > " + sitePlugin.getInternalName());
                    } else if (autoDownloadMode2 == AutoDownloadMode.NsfwOnly) {
                    }
                } else {
                    Iterator it3 = disabled.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            Iterator it4 = it3;
                            activity4 = activity2;
                            if (!StringsKt.equals((String) it3.next(), sitePlugin.getInternalName(), true)) {
                                it3 = it4;
                                activity2 = activity4;
                            }
                        } else {
                            activity4 = activity2;
                            pluginPath = INSTANCE.getPluginPath(activity5, sitePlugin.getInternalName(), (String) pair.getFirst());
                            if (pluginPath.exists()) {
                                String str3 = sitePlugin.getUrl() + '#' + sitePlugin.getVersion() + '#' + jCurrentTimeMillis;
                                if (!hashSet2.contains(pluginPath.getAbsolutePath()) || hashSet3.contains(str3)) {
                                    Log.i(TAG, "Skip > " + sitePlugin.getInternalName());
                                } else {
                                    hashSet3.add(str3);
                                    Log.i(TAG, "Retry > " + sitePlugin.getInternalName() + ": on disk but not loaded before");
                                    onlinePluginData = ((autoDownloadMode2 == AutoDownloadMode.NsfwOnly || tvTypes.contains("NSFW")) && (MainAPI.INSTANCE.getSettingsForProvider().getEnableAdult() || !tvTypes.contains("NSFW")) && (autoDownloadMode2 != AutoDownloadMode.FilterByLang || ((language = sitePlugin.getLanguage()) != null && (apiProviderLangSettings.contains(MainAPIKt.AllLanguagesName) || apiProviderLangSettings.contains(language))))) ? new OnlinePluginData(new PluginData(sitePlugin.getInternalName(), sitePlugin.getUrl(), true, "", sitePlugin.getVersion()), pair) : null;
                                }
                            } else if (autoDownloadMode2 == AutoDownloadMode.NsfwOnly) {
                            }
                        }
                    }
                }
                if (onlinePluginData != null) {
                    arrayList6.add(onlinePluginData);
                }
                it2 = it;
                activity2 = activity4;
            }
            if (onlinePluginData != null) {
                arrayList6.add(onlinePluginData);
            }
            it2 = it;
            activity2 = activity4;
        }
        Activity activity6 = activity2;
        ArrayList arrayList7 = arrayList6;
        if (!Intrinsics.areEqual(hashSet3, set)) {
            WaveStreamApp.INSTANCE.setKey(PluginManagerKt.PLUGIN_RETRIED_KEY, hashSet3.toArray(new String[0]));
        }
        AnonymousClass2 anonymousClass4 = new AnonymousClass2(activity6, list5, null);
        anonymousClass3.L$0 = activity6;
        anonymousClass3.L$1 = SpillingKt.nullOutSpilledVariable(autoDownloadMode2);
        anonymousClass3.L$2 = list5;
        anonymousClass3.L$3 = SpillingKt.nullOutSpilledVariable(repositoryDataArr3);
        anonymousClass3.L$4 = SpillingKt.nullOutSpilledVariable(arrayList3);
        anonymousClass3.L$5 = SpillingKt.nullOutSpilledVariable(apiProviderLangSettings);
        anonymousClass3.L$6 = SpillingKt.nullOutSpilledVariable(hashSet2);
        anonymousClass3.L$7 = SpillingKt.nullOutSpilledVariable(hashSet3);
        anonymousClass3.L$8 = SpillingKt.nullOutSpilledVariable(set);
        anonymousClass3.L$9 = SpillingKt.nullOutSpilledVariable(arrayList7);
        anonymousClass3.J$0 = jCurrentTimeMillis;
        anonymousClass3.label = 2;
        if (ParCollectionsKt.amap(arrayList7, anonymousClass4, anonymousClass3) == obj4) {
            return obj4;
        }
        list2 = list5;
        activity3 = activity6;
        Coroutines.INSTANCE.main(this, new AnonymousClass3(list2, activity3, null));
        MainActivity.INSTANCE.getAfterPluginsLoadedEvent().invoke(Boxing.boxBoolean(false));
        Log.i(TAG, "Plugin download done!");
        return Unit.INSTANCE;
    }

// Method: ___DO_NOT_CALL_FROM_A_PLUGIN_hotReloadAllLocalPlugins(androidx.fragment.app.FragmentActivity, kotlin.coroutines.Continuation<? super kotlin.Unit>): java.lang.Object (overload=0, repr=java, evidence=ev_166dfaa251f1e0c3a94a32809a0ee1586fea6e1e214be0c508a4299bf6de91e1)
    public final Object ___DO_NOT_CALL_FROM_A_PLUGIN_hotReloadAllLocalPlugins(FragmentActivity fragmentActivity, Continuation<? super Unit> continuation) {
        assertNonRecursiveCallstack();
        Log.d(TAG, "Reloading all local plugins!");
        if (fragmentActivity == null) {
            return Unit.INSTANCE;
        }
        for (PluginData pluginData : getPluginsLocal()) {
            INSTANCE.unloadPlugin(pluginData.getFilePath());
        }
        Object obj___DO_NOT_CALL_FROM_A_PLUGIN_loadAllLocalPlugins = ___DO_NOT_CALL_FROM_A_PLUGIN_loadAllLocalPlugins(fragmentActivity, true, continuation);
        return obj___DO_NOT_CALL_FROM_A_PLUGIN_loadAllLocalPlugins == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? obj___DO_NOT_CALL_FROM_A_PLUGIN_loadAllLocalPlugins : Unit.INSTANCE;
    }

// Method: ___DO_NOT_CALL_FROM_A_PLUGIN_loadAllLocalPlugins(android.content.Context, boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>): java.lang.Object (overload=0, repr=java, evidence=ev_e9952cef5eb5cec79281a727e0284ed02f0e6e9d0ce469ba161eab0869bb8830)
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object ___DO_NOT_CALL_FROM_A_PLUGIN_loadAllLocalPlugins(Context context, boolean z, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        List listSortedWith;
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
        Object objAmap = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAmap);
            assertNonRecursiveCallstack();
            String str = LOCAL_PLUGINS_PATH;
            File file = new File(str);
            if (!file.exists() && !file.mkdirs()) {
                Log.w(TAG, "Failed to create local directories");
                return Unit.INSTANCE;
            }
            File[] fileArrListFiles = file.listFiles();
            StringBuilder sb = new StringBuilder("Files in '");
            sb.append(str);
            sb.append("' folder: ");
            sb.append(fileArrListFiles != null ? Boxing.boxInt(fileArrListFiles.length) : null);
            Log.d(TAG, sb.toString());
            File file2 = new File(context.getExternalFilesDir(null), "plugins");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            WaveStreamApp.INSTANCE.removeKey(PluginManagerKt.PLUGINS_KEY_LOCAL);
            if (fileArrListFiles != null && (listSortedWith = ArraysKt.sortedWith(fileArrListFiles, new Comparator() { // from class: com.lagradost.cloudstream3.plugins.PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_loadAllLocalPlugins$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
                }
            })) != null) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(file2, context, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(context);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(file);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(fileArrListFiles);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(file2);
                anonymousClass1.Z$0 = z;
                anonymousClass1.label = 1;
                objAmap = ParCollectionsKt.amap(listSortedWith, anonymousClass3, anonymousClass1);
                if (objAmap == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            loadedLocalPlugins = true;
            MainActivity.INSTANCE.getAfterPluginsLoadedEvent().invoke(Boxing.boxBoolean(z));
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean z2 = anonymousClass1.Z$0;
        ResultKt.throwOnFailure(objAmap);
        z = z2;
        loadedLocalPlugins = true;
        MainActivity.INSTANCE.getAfterPluginsLoadedEvent().invoke(Boxing.boxBoolean(z));
        return Unit.INSTANCE;
    }

// Method: ___DO_NOT_CALL_FROM_A_PLUGIN_loadAllOnlinePlugins(android.content.Context, kotlin.coroutines.Continuation<? super kotlin.Unit>): java.lang.Object (overload=0, repr=java, evidence=ev_31db94c36cbc24d12e540dec40b2197b2d7d73a7aa4a63dd128723e7b4cbf074)
    public final Object ___DO_NOT_CALL_FROM_A_PLUGIN_loadAllOnlinePlugins(Context context, Continuation<? super Unit> continuation) {
        assertNonRecursiveCallstack();
        Object objAmap = ParCollectionsKt.amap(ArraysKt.toList(getPluginsOnline()), new AnonymousClass2(context, null), continuation);
        return objAmap == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAmap : Unit.INSTANCE;
    }

// Method: ___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins(android.app.Activity, kotlin.coroutines.Continuation<? super kotlin.Unit>): java.lang.Object (overload=0, repr=smali, evidence=ev_2cdd7d0737945240d5b0ab566c6cb038b905b6df31d19aa616cb3b40037ce128)
.method public final ___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    instance-of v3, v2, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;

    if-eqz v3, :cond_1a

    move-object v3, v2

    check-cast v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;

    iget v4, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->label:I

    const/high16 v5, -0x80000000

    and-int/2addr v4, v5

    if-eqz v4, :cond_1a

    iget v2, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->label:I

    sub-int/2addr v2, v5

    iput v2, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->label:I

    goto :goto_1f

    :cond_1a
    new-instance v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;

    invoke-direct {v3, v0, v2}, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;-><init>(Lcom/lagradost/cloudstream3/plugins/PluginManager;Lkotlin/coroutines/Continuation;)V

    :goto_1f
    iget-object v2, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v4

    .line 857
    iget v5, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->label:I

    const/4 v6, 0x3

    const/4 v7, 0x2

    const/4 v8, 0x0

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-eqz v5, :cond_74

    if-eq v5, v9, :cond_6c

    if-eq v5, v7, :cond_59

    if-ne v5, v6, :cond_51

    iget-object v0, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->L$4:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->L$3:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    iget-object v1, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->L$2:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    iget-object v1, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->L$1:Ljava/lang/Object;

    check-cast v1, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    iget-object v1, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->L$0:Ljava/lang/Object;

    check-cast v1, Landroid/app/Activity;

    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move/from16 p2, v8

    move/from16 v17, v9

    goto/16 :goto_233

    :cond_51
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_59
    iget-object v1, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->L$1:Ljava/lang/Object;

    check-cast v1, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    iget-object v5, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->L$0:Ljava/lang/Object;

    check-cast v5, Landroid/app/Activity;

    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object/from16 v18, v2

    move-object v2, v1

    move-object v1, v5

    move-object/from16 v5, v18

    goto/16 :goto_fc

    :cond_6c
    iget-object v1, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->L$0:Ljava/lang/Object;

    check-cast v1, Landroid/app/Activity;

    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_98

    :cond_74
    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 858
    invoke-direct {v0}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->assertNonRecursiveCallstack()V

    .line 860
    sget-object v2, Lcom/lagradost/cloudstream3/CommonActivity;->INSTANCE:Lcom/lagradost/cloudstream3/CommonActivity;

    sget v5, Lcom/lagradost/cloudstream3/R$string;->starting_plugin_update_manually:I

    invoke-virtual {v1, v5}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v5

    invoke-static {v9}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-virtual {v2, v5, v11}, Lcom/lagradost/cloudstream3/CommonActivity;->showToast(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 862
    move-object v2, v1

    check-cast v2, Landroid/content/Context;

    iput-object v1, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->L$0:Ljava/lang/Object;

    iput v9, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->label:I

    invoke-virtual {v0, v2, v3}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->___DO_NOT_CALL_FROM_A_PLUGIN_loadAllOnlinePlugins(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_98

    goto/16 :goto_232

    .line 863
    :cond_98
    :goto_98
    sget-object v2, Lcom/lagradost/cloudstream3/MainActivity;->Companion:Lcom/lagradost/cloudstream3/MainActivity$Companion;

    invoke-virtual {v2}, Lcom/lagradost/cloudstream3/MainActivity$Companion;->getAfterPluginsLoadedEvent()Lcom/lagradost/cloudstream3/utils/Event;

    move-result-object v2

    invoke-static {v8}, Lkotlin/coroutines/jvm/internal/Boxing;->boxBoolean(Z)Ljava/lang/Boolean;

    move-result-object v5

    invoke-virtual {v2, v5}, Lcom/lagradost/cloudstream3/utils/Event;->invoke(Ljava/lang/Object;)V

    .line 865
    sget-object v2, Lcom/lagradost/cloudstream3/WaveStreamApp;->Companion:Lcom/lagradost/cloudstream3/WaveStreamApp$Companion;

    const-string v5, "REPOSITORIES_KEY"

    .line 1210
    invoke-virtual {v2}, Lcom/lagradost/cloudstream3/WaveStreamApp$Companion;->getContext()Landroid/content/Context;

    move-result-object v2

    if-eqz v2, :cond_cc

    sget-object v11, Lcom/lagradost/cloudstream3/utils/DataStore;->INSTANCE:Lcom/lagradost/cloudstream3/utils/DataStore;

    .line 1213
    :try_start_b1
    invoke-virtual {v11, v2}, Lcom/lagradost/cloudstream3/utils/DataStore;->getSharedPrefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2, v5, v10}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_bc

    goto :goto_cc

    .line 1215
    :cond_bc
    invoke-virtual {v11}, Lcom/lagradost/cloudstream3/utils/DataStore;->getMapper()Lcom/fasterxml/jackson/databind/json/JsonMapper;

    move-result-object v5

    const-class v11, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    invoke-virtual {v5, v2, v11}, Lcom/fasterxml/jackson/databind/json/JsonMapper;->readValue(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    const-string v5, "readValue(...)"

    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_cb
    .catch Ljava/lang/Exception; {:try_start_b1 .. :try_end_cb} :catch_cc

    goto :goto_cd

    :catch_cc
    :cond_cc
    :goto_cc
    move-object v2, v10

    .line 865
    :goto_cd
    check-cast v2, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    if-nez v2, :cond_d3

    .line 866
    new-array v2, v8, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    :cond_d3
    sget-object v5, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->INSTANCE:Lcom/lagradost/cloudstream3/plugins/RepositoryManager;

    invoke-virtual {v5}, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->getPREBUILT_REPOSITORIES()[Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    move-result-object v5

    .line 865
    invoke-static {v2, v5}, Lkotlin/collections/ArraysKt;->plus([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    .line 867
    invoke-static {v2}, Lkotlin/collections/ArraysKt;->toList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    new-instance v11, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$onlinePlugins$1;

    invoke-direct {v11, v10}, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$onlinePlugins$1;-><init>(Lkotlin/coroutines/Continuation;)V

    check-cast v11, Lkotlin/jvm/functions/Function2;

    iput-object v1, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->L$0:Ljava/lang/Object;

    invoke-static {v2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    iput-object v12, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->L$1:Ljava/lang/Object;

    iput v7, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->label:I

    invoke-static {v5, v11, v3}, Lcom/lagradost/cloudstream3/ParCollectionsKt;->amap(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v4, :cond_fc

    goto/16 :goto_232

    .line 857
    :cond_fc
    :goto_fc
    check-cast v5, Ljava/lang/Iterable;

    .line 869
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->flatten(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    .line 1218
    new-instance v7, Ljava/util/HashSet;

    invoke-direct {v7}, Ljava/util/HashSet;-><init>()V

    .line 1219
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 1220
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_112
    :goto_112
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_133

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    .line 1221
    move-object v13, v12

    check-cast v13, Lkotlin/Pair;

    .line 869
    invoke-virtual {v13}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lcom/lagradost/cloudstream3/plugins/SitePlugin;

    invoke-virtual {v13}, Lcom/lagradost/cloudstream3/plugins/SitePlugin;->getUrl()Ljava/lang/String;

    move-result-object v13

    .line 1222
    invoke-virtual {v7, v13}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_112

    .line 1223
    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_112

    .line 1225
    :cond_133
    check-cast v11, Ljava/util/List;

    .line 871
    invoke-virtual {v0}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->getPluginsOnline()[Lcom/lagradost/cloudstream3/plugins/PluginData;

    move-result-object v0

    .line 1226
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    check-cast v5, Ljava/util/Collection;

    .line 1227
    array-length v7, v0

    move v12, v8

    :goto_142
    if-ge v12, v7, :cond_1c8

    aget-object v13, v0, v12

    .line 872
    move-object v14, v11

    check-cast v14, Ljava/lang/Iterable;

    .line 1229
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    check-cast v15, Ljava/util/Collection;

    .line 1230
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v14

    :goto_154
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_183

    move/from16 p2, v8

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object/from16 v16, v8

    check-cast v16, Lkotlin/Pair;

    .line 873
    invoke-virtual/range {v16 .. v16}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lcom/lagradost/cloudstream3/plugins/SitePlugin;

    move/from16 v17, v9

    invoke-virtual/range {v16 .. v16}, Lcom/lagradost/cloudstream3/plugins/SitePlugin;->getInternalName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v13}, Lcom/lagradost/cloudstream3/plugins/PluginData;->getInternalName()Ljava/lang/String;

    move-result-object v6

    invoke-static {v9, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_17d

    .line 1230
    invoke-interface {v15, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_17d
    move/from16 v8, p2

    move/from16 v9, v17

    const/4 v6, 0x3

    goto :goto_154

    :cond_183
    move/from16 p2, v8

    move/from16 v17, v9

    .line 1231
    check-cast v15, Ljava/util/List;

    .line 1229
    check-cast v15, Ljava/lang/Iterable;

    .line 1232
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    check-cast v6, Ljava/util/Collection;

    .line 1242
    invoke-interface {v15}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_196
    :goto_196
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_1b8

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    .line 1241
    check-cast v9, Lkotlin/Pair;

    .line 875
    new-instance v14, Lcom/lagradost/cloudstream3/plugins/PluginManager$OnlinePluginData;

    invoke-direct {v14, v13, v9}, Lcom/lagradost/cloudstream3/plugins/PluginManager$OnlinePluginData;-><init>(Lcom/lagradost/cloudstream3/plugins/PluginData;Lkotlin/Pair;)V

    move-object v9, v1

    check-cast v9, Landroid/content/Context;

    invoke-virtual {v14, v9}, Lcom/lagradost/cloudstream3/plugins/PluginManager$OnlinePluginData;->validOnlineData(Landroid/content/Context;)Z

    move-result v9

    if-eqz v9, :cond_1b1

    goto :goto_1b2

    :cond_1b1
    move-object v14, v10

    :goto_1b2
    if-eqz v14, :cond_196

    .line 1241
    invoke-interface {v6, v14}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_196

    .line 1246
    :cond_1b8
    check-cast v6, Ljava/util/List;

    .line 1232
    check-cast v6, Ljava/lang/Iterable;

    .line 1247
    invoke-static {v5, v6}, Lkotlin/collections/CollectionsKt;->addAll(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    add-int/lit8 v12, v12, 0x1

    move/from16 v8, p2

    move/from16 v9, v17

    const/4 v6, 0x3

    goto/16 :goto_142

    :cond_1c8
    move/from16 p2, v8

    move/from16 v17, v9

    .line 1249
    check-cast v5, Ljava/util/List;

    .line 1226
    check-cast v5, Ljava/lang/Iterable;

    .line 1250
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 1251
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 1252
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_1de
    :goto_1de
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_203

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .line 1253
    move-object v8, v7

    check-cast v8, Lcom/lagradost/cloudstream3/plugins/PluginManager$OnlinePluginData;

    .line 877
    invoke-virtual {v8}, Lcom/lagradost/cloudstream3/plugins/PluginManager$OnlinePluginData;->getOnlineData()Lkotlin/Pair;

    move-result-object v8

    invoke-virtual {v8}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/lagradost/cloudstream3/plugins/SitePlugin;

    invoke-virtual {v8}, Lcom/lagradost/cloudstream3/plugins/SitePlugin;->getUrl()Ljava/lang/String;

    move-result-object v8

    .line 1254
    invoke-virtual {v0, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1de

    .line 1255
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1de

    .line 1257
    :cond_203
    check-cast v6, Ljava/util/List;

    .line 879
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast v0, Ljava/util/List;

    .line 881
    new-instance v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$2;

    invoke-direct {v5, v1, v0, v10}, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$2;-><init>(Landroid/app/Activity;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    check-cast v5, Lkotlin/jvm/functions/Function2;

    iput-object v1, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->L$0:Ljava/lang/Object;

    invoke-static {v2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->L$1:Ljava/lang/Object;

    invoke-static {v11}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->L$2:Ljava/lang/Object;

    invoke-static {v6}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->L$3:Ljava/lang/Object;

    iput-object v0, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->L$4:Ljava/lang/Object;

    const/4 v2, 0x3

    iput v2, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$1;->label:I

    invoke-static {v6, v5, v3}, Lcom/lagradost/cloudstream3/ParCollectionsKt;->amap(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_233

    :goto_232
    return-object v4

    .line 904
    :cond_233
    :goto_233
    check-cast v2, Ljava/util/List;

    .line 905
    sget-object v2, Lcom/lagradost/cloudstream3/utils/Coroutines;->INSTANCE:Lcom/lagradost/cloudstream3/utils/Coroutines;

    sget-object v3, Lcom/lagradost/cloudstream3/plugins/PluginManager;->INSTANCE:Lcom/lagradost/cloudstream3/plugins/PluginManager;

    new-instance v4, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$3$1;

    invoke-direct {v4, v0, v1, v10}, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_manuallyReloadAndUpdatePlugins$3$1;-><init>(Ljava/util/List;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)V

    check-cast v4, Lkotlin/jvm/functions/Function2;

    invoke-virtual {v2, v3, v4}, Lcom/lagradost/cloudstream3/utils/Coroutines;->main(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Job;

    .line 922
    sput-boolean v17, Lcom/lagradost/cloudstream3/plugins/PluginManager;->loadedOnlinePlugins:Z

    .line 923
    sget-object v0, Lcom/lagradost/cloudstream3/MainActivity;->Companion:Lcom/lagradost/cloudstream3/MainActivity$Companion;

    invoke-virtual {v0}, Lcom/lagradost/cloudstream3/MainActivity$Companion;->getAfterPluginsLoadedEvent()Lcom/lagradost/cloudstream3/utils/Event;

    move-result-object v0

    invoke-static/range {p2 .. p2}, Lkotlin/coroutines/jvm/internal/Boxing;->boxBoolean(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/lagradost/cloudstream3/utils/Event;->invoke(Ljava/lang/Object;)V

    .line 925
    const-string v0, "PluginManager"

    const-string v1, "Plugin update done!"

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 926
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

// Method: ___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem(android.app.Activity, kotlin.coroutines.Continuation<? super kotlin.Unit>): java.lang.Object (overload=0, repr=smali, evidence=ev_4b17357e62b0669947377cc9467b8bf5e2cff1c10598b5e0f4c148d28ffb55f3)
.method public final ___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    instance-of v3, v2, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;

    if-eqz v3, :cond_1a

    move-object v3, v2

    check-cast v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;

    iget v4, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->label:I

    const/high16 v5, -0x80000000

    and-int/2addr v4, v5

    if-eqz v4, :cond_1a

    iget v2, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->label:I

    sub-int/2addr v2, v5

    iput v2, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->label:I

    goto :goto_1f

    :cond_1a
    new-instance v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;

    invoke-direct {v3, v0, v2}, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;-><init>(Lcom/lagradost/cloudstream3/plugins/PluginManager;Lkotlin/coroutines/Continuation;)V

    :goto_1f
    iget-object v2, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v4

    .line 273
    iget v5, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->label:I

    const-string v6, "PluginManager"

    const/4 v7, 0x4

    const/4 v8, 0x3

    const/4 v9, 0x2

    const/4 v10, 0x1

    if-eqz v5, :cond_c2

    if-eq v5, v10, :cond_b8

    if-eq v5, v9, :cond_a9

    if-eq v5, v8, :cond_5d

    if-ne v5, v7, :cond_55

    iget-object v1, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$5:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    iget-object v4, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$4:Ljava/lang/Object;

    check-cast v4, Ljava/util/List;

    iget-object v4, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$3:Ljava/lang/Object;

    check-cast v4, Ljava/util/List;

    iget-object v4, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$2:Ljava/lang/Object;

    check-cast v4, Ljava/util/List;

    iget-object v4, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$1:Ljava/lang/Object;

    check-cast v4, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    iget-object v3, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$0:Ljava/lang/Object;

    check-cast v3, Landroid/app/Activity;

    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    const/4 v8, 0x0

    goto/16 :goto_4b7

    :cond_55
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5d
    iget v1, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->I$1:I

    iget v1, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->I$0:I

    iget-object v5, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$12:Ljava/lang/Object;

    check-cast v5, Lcom/lagradost/cloudstream3/plugins/PluginData;

    iget-object v5, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$11:Ljava/lang/Object;

    iget-object v5, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$10:Ljava/lang/Object;

    check-cast v5, Ljava/util/Iterator;

    iget-object v13, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$9:Ljava/lang/Object;

    check-cast v13, Ljava/lang/Iterable;

    iget-object v14, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$8:Ljava/lang/Object;

    check-cast v14, Ljava/util/HashSet;

    iget-object v15, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$7:Ljava/lang/Object;

    check-cast v15, Ljava/lang/String;

    iget-object v7, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$6:Ljava/lang/Object;

    check-cast v7, Ljava/util/List;

    iget-object v8, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$5:Ljava/lang/Object;

    check-cast v8, Ljava/lang/String;

    iget-object v9, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$4:Ljava/lang/Object;

    check-cast v9, Ljava/util/Iterator;

    const/16 v17, 0x0

    iget-object v11, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$3:Ljava/lang/Object;

    check-cast v11, Ljava/util/List;

    iget-object v12, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$2:Ljava/lang/Object;

    check-cast v12, Ljava/util/List;

    iget-object v10, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$1:Ljava/lang/Object;

    check-cast v10, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    move/from16 p1, v1

    iget-object v1, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$0:Ljava/lang/Object;

    check-cast v1, Landroid/app/Activity;

    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object v2, v3

    move-object v3, v1

    move-object v1, v10

    move-object v10, v11

    move-object v11, v8

    move-object v8, v2

    move/from16 v2, p1

    move-object/from16 v16, v7

    move-object/from16 v20, v12

    const/4 v12, 0x3

    goto/16 :goto_32b

    :cond_a9
    const/16 v17, 0x0

    iget-object v1, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$1:Ljava/lang/Object;

    check-cast v1, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    iget-object v5, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$0:Ljava/lang/Object;

    check-cast v5, Landroid/app/Activity;

    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto/16 :goto_149

    :cond_b8
    const/16 v17, 0x0

    iget-object v1, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$0:Ljava/lang/Object;

    check-cast v1, Landroid/app/Activity;

    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_da

    :cond_c2
    const/16 v17, 0x0

    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 274
    invoke-direct {v0}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->assertNonRecursiveCallstack()V

    .line 277
    move-object v2, v1

    check-cast v2, Landroid/content/Context;

    iput-object v1, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$0:Ljava/lang/Object;

    const/4 v5, 0x1

    iput v5, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->label:I

    invoke-virtual {v0, v2, v3}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->___DO_NOT_CALL_FROM_A_PLUGIN_loadAllOnlinePlugins(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_da

    goto/16 :goto_4b6

    .line 278
    :cond_da
    :goto_da
    sget-object v2, Lcom/lagradost/cloudstream3/MainActivity;->Companion:Lcom/lagradost/cloudstream3/MainActivity$Companion;

    invoke-virtual {v2}, Lcom/lagradost/cloudstream3/MainActivity$Companion;->getAfterPluginsLoadedEvent()Lcom/lagradost/cloudstream3/utils/Event;

    move-result-object v2

    invoke-static/range {v17 .. v17}, Lkotlin/coroutines/jvm/internal/Boxing;->boxBoolean(Z)Ljava/lang/Boolean;

    move-result-object v5

    invoke-virtual {v2, v5}, Lcom/lagradost/cloudstream3/utils/Event;->invoke(Ljava/lang/Object;)V

    .line 280
    sget-object v2, Lcom/lagradost/cloudstream3/WaveStreamApp;->Companion:Lcom/lagradost/cloudstream3/WaveStreamApp$Companion;

    const-string v5, "REPOSITORIES_KEY"

    .line 1065
    invoke-virtual {v2}, Lcom/lagradost/cloudstream3/WaveStreamApp$Companion;->getContext()Landroid/content/Context;

    move-result-object v2

    if-eqz v2, :cond_10f

    sget-object v7, Lcom/lagradost/cloudstream3/utils/DataStore;->INSTANCE:Lcom/lagradost/cloudstream3/utils/DataStore;

    .line 1068
    :try_start_f3
    invoke-virtual {v7, v2}, Lcom/lagradost/cloudstream3/utils/DataStore;->getSharedPrefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    const/4 v8, 0x0

    invoke-interface {v2, v5, v8}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_ff

    goto :goto_10f

    .line 1070
    :cond_ff
    invoke-virtual {v7}, Lcom/lagradost/cloudstream3/utils/DataStore;->getMapper()Lcom/fasterxml/jackson/databind/json/JsonMapper;

    move-result-object v5

    const-class v7, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    invoke-virtual {v5, v2, v7}, Lcom/fasterxml/jackson/databind/json/JsonMapper;->readValue(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    const-string v5, "readValue(...)"

    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_10e
    .catch Ljava/lang/Exception; {:try_start_f3 .. :try_end_10e} :catch_10f

    goto :goto_110

    :catch_10f
    :cond_10f
    :goto_10f
    const/4 v2, 0x0

    .line 280
    :goto_110
    check-cast v2, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    if-nez v2, :cond_118

    move/from16 v5, v17

    .line 281
    new-array v2, v5, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    :cond_118
    sget-object v5, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->INSTANCE:Lcom/lagradost/cloudstream3/plugins/RepositoryManager;

    invoke-virtual {v5}, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->getPREBUILT_REPOSITORIES()[Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    move-result-object v5

    .line 280
    invoke-static {v2, v5}, Lkotlin/collections/ArraysKt;->plus([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Lcom/lagradost/cloudstream3/ui/settings/extensions/RepositoryData;

    .line 283
    invoke-static {v2}, Lkotlin/collections/ArraysKt;->toList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    new-instance v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$repoResults$1;

    const/4 v8, 0x0

    invoke-direct {v7, v8}, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$repoResults$1;-><init>(Lkotlin/coroutines/Continuation;)V

    check-cast v7, Lkotlin/jvm/functions/Function2;

    iput-object v1, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$0:Ljava/lang/Object;

    invoke-static {v2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    iput-object v8, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$1:Ljava/lang/Object;

    const/4 v8, 0x2

    iput v8, v3, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->label:I

    invoke-static {v5, v7, v3}, Lcom/lagradost/cloudstream3/ParCollectionsKt;->amap(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v4, :cond_143

    goto/16 :goto_4b6

    :cond_143
    move-object/from16 v23, v5

    move-object v5, v1

    move-object v1, v2

    move-object/from16 v2, v23

    .line 273
    :goto_149
    check-cast v2, Ljava/util/List;

    .line 284
    move-object v7, v2

    check-cast v7, Ljava/lang/Iterable;

    .line 1073
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    check-cast v8, Ljava/util/Collection;

    .line 1083
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_159
    :goto_159
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_171

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    .line 1082
    check-cast v9, Lkotlin/Pair;

    .line 284
    invoke-virtual {v9}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/List;

    if-eqz v9, :cond_159

    .line 1082
    invoke-interface {v8, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_159

    .line 1086
    :cond_171
    check-cast v8, Ljava/util/List;

    .line 1073
    check-cast v8, Ljava/lang/Iterable;

    .line 284
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->flatten(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v7

    check-cast v7, Ljava/lang/Iterable;

    .line 1087
    new-instance v8, Ljava/util/HashSet;

    invoke-direct {v8}, Ljava/util/HashSet;-><init>()V

    .line 1088
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 1089
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_189
    :goto_189
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_1aa

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    .line 1090
    move-object v11, v10

    check-cast v11, Lkotlin/Pair;

    .line 284
    invoke-virtual {v11}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/lagradost/cloudstream3/plugins/SitePlugin;

    invoke-virtual {v11}, Lcom/lagradost/cloudstream3/plugins/SitePlugin;->getUrl()Ljava/lang/String;

    move-result-object v11

    .line 1091
    invoke-virtual {v8, v11}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_189

    .line 1092
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_189

    .line 1094
    :cond_1aa
    check-cast v9, Ljava/util/List;

    .line 288
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    move-object/from16 v23, v5

    move-object v5, v3

    move-object/from16 v3, v23

    :goto_1b5
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    const/16 v10, 0xa

    if-eqz v8, :cond_34a

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lkotlin/Pair;

    invoke-virtual {v8}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    invoke-virtual {v8}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/List;

    .line 289
    move-object v12, v8

    check-cast v12, Ljava/util/Collection;

    if-eqz v12, :cond_337

    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    move-result v12

    if-eqz v12, :cond_1dc

    goto/16 :goto_337

    .line 290
    :cond_1dc
    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    new-instance v13, Ljava/io/File;

    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3}, Landroid/app/Activity;->getFilesDir()Ljava/io/File;

    move-result-object v15

    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v15, "/Extensions/"

    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v11}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->getPluginSanitizedFileName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v14

    invoke-direct {v13, v14}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v13}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v13, Ljava/io/File;->separator:Ljava/lang/String;

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    .line 291
    move-object v13, v8

    check-cast v13, Ljava/lang/Iterable;

    .line 1095
    new-instance v14, Ljava/util/ArrayList;

    invoke-static {v13, v10}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v10

    invoke-direct {v14, v10}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v14, Ljava/util/Collection;

    .line 1096
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_224
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_23e

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    .line 1097
    check-cast v13, Lkotlin/Pair;

    .line 291
    invoke-virtual {v13}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lcom/lagradost/cloudstream3/plugins/SitePlugin;

    invoke-virtual {v13}, Lcom/lagradost/cloudstream3/plugins/SitePlugin;->getInternalName()Ljava/lang/String;

    move-result-object v13

    .line 1097
    invoke-interface {v14, v13}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_224

    .line 1098
    :cond_23e
    check-cast v14, Ljava/util/List;

    .line 1095
    check-cast v14, Ljava/lang/Iterable;

    .line 291
    invoke-static {v14}, Lkotlin/collections/CollectionsKt;->toHashSet(Ljava/lang/Iterable;)Ljava/util/HashSet;

    move-result-object v10

    .line 292
    invoke-virtual {v0}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->getPluginsOnline()[Lcom/lagradost/cloudstream3/plugins/PluginData;

    move-result-object v13

    .line 1099
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    check-cast v14, Ljava/util/Collection;

    .line 1100
    array-length v15, v13

    move-object/from16 p1, v1

    const/4 v1, 0x0

    :goto_255
    if-ge v1, v15, :cond_288

    move/from16 v19, v1

    aget-object v1, v13, v19

    move-object/from16 v20, v2

    .line 293
    invoke-virtual {v1}, Lcom/lagradost/cloudstream3/plugins/PluginData;->getFilePath()Ljava/lang/String;

    move-result-object v2

    move-object/from16 v21, v7

    move-object/from16 v16, v8

    move-object/from16 v22, v9

    const/4 v7, 0x2

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static {v2, v12, v8, v7, v9}, Lkotlin/text/StringsKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_27d

    invoke-virtual {v1}, Lcom/lagradost/cloudstream3/plugins/PluginData;->getInternalName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v10, v2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_27d

    .line 1100
    invoke-interface {v14, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_27d
    add-int/lit8 v1, v19, 0x1

    move-object/from16 v8, v16

    move-object/from16 v2, v20

    move-object/from16 v7, v21

    move-object/from16 v9, v22

    goto :goto_255

    :cond_288
    move-object/from16 v20, v2

    move-object/from16 v21, v7

    move-object/from16 v16, v8

    move-object/from16 v22, v9

    const/4 v7, 0x2

    .line 1101
    check-cast v14, Ljava/util/List;

    .line 1099
    check-cast v14, Ljava/lang/Iterable;

    .line 1102
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move-object v8, v5

    move-object v15, v12

    move-object v13, v14

    move-object/from16 v9, v21

    const/4 v2, 0x0

    move-object v5, v1

    move-object v14, v10

    move-object/from16 v10, v22

    move-object/from16 v1, p1

    :goto_2a5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_32e

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    move-object/from16 v19, v12

    check-cast v19, Lcom/lagradost/cloudstream3/plugins/PluginData;

    .line 295
    new-instance v7, Ljava/lang/StringBuilder;

    move-object/from16 p1, v1

    const-string v1, "Removing "

    invoke-direct {v7, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {v19 .. v19}, Lcom/lagradost/cloudstream3/plugins/PluginData;->getInternalName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ": no longer in "

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v6, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 296
    sget-object v1, Lcom/lagradost/cloudstream3/plugins/PluginManager;->INSTANCE:Lcom/lagradost/cloudstream3/plugins/PluginManager;

    new-instance v7, Ljava/io/File;

    move-object/from16 v21, v12

    invoke-virtual/range {v19 .. v19}, Lcom/lagradost/cloudstream3/plugins/PluginData;->getFilePath()Ljava/lang/String;

    move-result-object v12

    invoke-direct {v7, v12}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    iput-object v3, v8, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$0:Ljava/lang/Object;

    invoke-static/range {p1 .. p1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    iput-object v12, v8, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$1:Ljava/lang/Object;

    invoke-static/range {v20 .. v20}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    iput-object v12, v8, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$2:Ljava/lang/Object;

    iput-object v10, v8, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$3:Ljava/lang/Object;

    iput-object v9, v8, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$4:Ljava/lang/Object;

    iput-object v11, v8, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$5:Ljava/lang/Object;

    invoke-static/range {v16 .. v16}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    iput-object v12, v8, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$6:Ljava/lang/Object;

    invoke-static {v15}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    iput-object v12, v8, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$7:Ljava/lang/Object;

    invoke-static {v14}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    iput-object v12, v8, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$8:Ljava/lang/Object;

    invoke-static {v13}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    iput-object v12, v8, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$9:Ljava/lang/Object;

    iput-object v5, v8, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$10:Ljava/lang/Object;

    invoke-static/range {v21 .. v21}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    iput-object v12, v8, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$11:Ljava/lang/Object;

    invoke-static/range {v19 .. v19}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    iput-object v12, v8, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$12:Ljava/lang/Object;

    iput v2, v8, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->I$0:I

    const/4 v12, 0x0

    iput v12, v8, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->I$1:I

    const/4 v12, 0x3

    iput v12, v8, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->label:I

    invoke-virtual {v1, v7, v8}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->deletePlugin(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v4, :cond_329

    goto/16 :goto_4b6

    :cond_329
    move-object/from16 v1, p1

    :goto_32b
    const/4 v7, 0x2

    goto/16 :goto_2a5

    :cond_32e
    move-object/from16 p1, v1

    move-object v5, v8

    move-object v7, v9

    move-object v9, v10

    move-object/from16 v2, v20

    goto/16 :goto_1b5

    :cond_337
    :goto_337
    move-object/from16 p1, v1

    move-object/from16 v20, v2

    move-object/from16 v21, v7

    move-object/from16 v22, v9

    const/4 v12, 0x3

    move-object/from16 v1, p1

    move-object/from16 v2, v20

    move-object/from16 v7, v21

    move-object/from16 v9, v22

    goto/16 :goto_1b5

    :cond_34a
    move-object/from16 p1, v1

    move-object/from16 v20, v2

    move-object/from16 v22, v9

    .line 301
    invoke-virtual {v0}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->getPluginsOnline()[Lcom/lagradost/cloudstream3/plugins/PluginData;

    move-result-object v1

    .line 1104
    new-instance v2, Ljava/util/ArrayList;

    array-length v7, v1

    invoke-direct {v2, v7}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v2, Ljava/util/Collection;

    .line 1105
    array-length v7, v1

    const/4 v8, 0x0

    :goto_35e
    if-ge v8, v7, :cond_3f0

    aget-object v9, v1, v8

    .line 302
    move-object/from16 v11, v22

    check-cast v11, Ljava/lang/Iterable;

    .line 1107
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    check-cast v12, Ljava/util/Collection;

    .line 1108
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :cond_371
    :goto_371
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_396

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object v14, v13

    check-cast v14, Lkotlin/Pair;

    .line 303
    invoke-virtual {v9}, Lcom/lagradost/cloudstream3/plugins/PluginData;->getInternalName()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v14}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lcom/lagradost/cloudstream3/plugins/SitePlugin;

    invoke-virtual {v14}, Lcom/lagradost/cloudstream3/plugins/SitePlugin;->getInternalName()Ljava/lang/String;

    move-result-object v14

    invoke-static {v15, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_371

    .line 1108
    invoke-interface {v12, v13}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_371

    .line 1109
    :cond_396
    check-cast v12, Ljava/util/List;

    .line 1107
    check-cast v12, Ljava/lang/Iterable;

    .line 1110
    new-instance v11, Ljava/util/ArrayList;

    invoke-static {v12, v10}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v13

    invoke-direct {v11, v13}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v11, Ljava/util/Collection;

    .line 1111
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_3a9
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_3be

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    .line 1112
    check-cast v13, Lkotlin/Pair;

    .line 305
    new-instance v14, Lcom/lagradost/cloudstream3/plugins/PluginManager$OnlinePluginData;

    invoke-direct {v14, v9, v13}, Lcom/lagradost/cloudstream3/plugins/PluginManager$OnlinePluginData;-><init>(Lcom/lagradost/cloudstream3/plugins/PluginData;Lkotlin/Pair;)V

    .line 1112
    invoke-interface {v11, v14}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_3a9

    .line 1113
    :cond_3be
    check-cast v11, Ljava/util/List;

    .line 1110
    check-cast v11, Ljava/lang/Iterable;

    .line 1114
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    check-cast v9, Ljava/util/Collection;

    .line 1115
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :cond_3cd
    :goto_3cd
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_3e7

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    move-object v13, v12

    check-cast v13, Lcom/lagradost/cloudstream3/plugins/PluginManager$OnlinePluginData;

    .line 307
    move-object v14, v3

    check-cast v14, Landroid/content/Context;

    invoke-virtual {v13, v14}, Lcom/lagradost/cloudstream3/plugins/PluginManager$OnlinePluginData;->validOnlineData(Landroid/content/Context;)Z

    move-result v13

    if-eqz v13, :cond_3cd

    .line 1115
    invoke-interface {v9, v12}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_3cd

    .line 1116
    :cond_3e7
    check-cast v9, Ljava/util/List;

    .line 1106
    invoke-interface {v2, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v8, v8, 0x1

    goto/16 :goto_35e

    .line 1117
    :cond_3f0
    check-cast v2, Ljava/util/List;

    .line 1104
    check-cast v2, Ljava/lang/Iterable;

    .line 309
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->flatten(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 1118
    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 1119
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 1120
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_408
    :goto_408
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_42d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    .line 1121
    move-object v9, v8

    check-cast v9, Lcom/lagradost/cloudstream3/plugins/PluginManager$OnlinePluginData;

    .line 309
    invoke-virtual {v9}, Lcom/lagradost/cloudstream3/plugins/PluginManager$OnlinePluginData;->getOnlineData()Lkotlin/Pair;

    move-result-object v9

    invoke-virtual {v9}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/lagradost/cloudstream3/plugins/SitePlugin;

    invoke-virtual {v9}, Lcom/lagradost/cloudstream3/plugins/SitePlugin;->getUrl()Ljava/lang/String;

    move-result-object v9

    .line 1122
    invoke-virtual {v2, v9}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_408

    .line 1123
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_408

    .line 1125
    :cond_42d
    check-cast v7, Ljava/util/List;

    .line 1127
    sget-object v1, Lcom/lagradost/cloudstream3/utils/AppDebug;->INSTANCE:Lcom/lagradost/cloudstream3/utils/AppDebug;

    invoke-virtual {v1}, Lcom/lagradost/cloudstream3/utils/AppDebug;->isDebug()Z

    move-result v1

    if-eqz v1, :cond_473

    .line 1128
    sget-object v1, Lcom/lagradost/api/Log;->INSTANCE:Lcom/lagradost/api/Log;

    .line 312
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v8, "Outdated plugins: "

    invoke-direct {v2, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object v8, v7

    check-cast v8, Ljava/lang/Iterable;

    .line 1129
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    check-cast v9, Ljava/util/Collection;

    .line 1130
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_44e
    :goto_44e
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_465

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    move-object v11, v10

    check-cast v11, Lcom/lagradost/cloudstream3/plugins/PluginManager$OnlinePluginData;

    .line 312
    invoke-virtual {v11}, Lcom/lagradost/cloudstream3/plugins/PluginManager$OnlinePluginData;->isOutdated()Z

    move-result v11

    if-eqz v11, :cond_44e

    .line 1130
    invoke-interface {v9, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_44e

    .line 1131
    :cond_465
    check-cast v9, Ljava/util/List;

    .line 312
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 1128
    const-string v8, "DEBUG PRINT"

    invoke-virtual {v1, v8, v2}, Lcom/lagradost/api/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 315
    :cond_473
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    check-cast v1, Ljava/util/List;

    .line 317
    new-instance v2, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$5;

    const/4 v8, 0x0

    invoke-direct {v2, v3, v1, v8}, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$5;-><init>(Landroid/app/Activity;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    check-cast v2, Lkotlin/jvm/functions/Function2;

    iput-object v3, v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$0:Ljava/lang/Object;

    invoke-static/range {p1 .. p1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    iput-object v8, v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$1:Ljava/lang/Object;

    invoke-static/range {v20 .. v20}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    iput-object v8, v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$2:Ljava/lang/Object;

    invoke-static/range {v22 .. v22}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    iput-object v8, v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$3:Ljava/lang/Object;

    invoke-static {v7}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    iput-object v8, v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$4:Ljava/lang/Object;

    iput-object v1, v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$5:Ljava/lang/Object;

    const/4 v8, 0x0

    iput-object v8, v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$6:Ljava/lang/Object;

    iput-object v8, v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$7:Ljava/lang/Object;

    iput-object v8, v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$8:Ljava/lang/Object;

    iput-object v8, v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$9:Ljava/lang/Object;

    iput-object v8, v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$10:Ljava/lang/Object;

    iput-object v8, v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$11:Ljava/lang/Object;

    iput-object v8, v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->L$12:Ljava/lang/Object;

    const/4 v9, 0x4

    iput v9, v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$1;->label:I

    invoke-static {v7, v2, v5}, Lcom/lagradost/cloudstream3/ParCollectionsKt;->amap(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_4b7

    :goto_4b6
    return-object v4

    .line 336
    :cond_4b7
    :goto_4b7
    sget-object v2, Lcom/lagradost/cloudstream3/utils/Coroutines;->INSTANCE:Lcom/lagradost/cloudstream3/utils/Coroutines;

    new-instance v4, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$6;

    invoke-direct {v4, v1, v3, v8}, Lcom/lagradost/cloudstream3/plugins/PluginManager$___DO_NOT_CALL_FROM_A_PLUGIN_updateAllOnlinePluginsAndLoadThem$6;-><init>(Ljava/util/List;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)V

    check-cast v4, Lkotlin/jvm/functions/Function2;

    invoke-virtual {v2, v0, v4}, Lcom/lagradost/cloudstream3/utils/Coroutines;->main(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Job;

    const/16 v18, 0x1

    .line 345
    sput-boolean v18, Lcom/lagradost/cloudstream3/plugins/PluginManager;->loadedOnlinePlugins:Z

    .line 346
    sget-object v0, Lcom/lagradost/cloudstream3/MainActivity;->Companion:Lcom/lagradost/cloudstream3/MainActivity$Companion;

    invoke-virtual {v0}, Lcom/lagradost/cloudstream3/MainActivity$Companion;->getAfterPluginsLoadedEvent()Lcom/lagradost/cloudstream3/utils/Event;

    move-result-object v0

    const/16 v17, 0x0

    invoke-static/range {v17 .. v17}, Lkotlin/coroutines/jvm/internal/Boxing;->boxBoolean(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/lagradost/cloudstream3/utils/Event;->invoke(Ljava/lang/Object;)V

    .line 349
    const-string v0, "Plugin update done!"

    invoke-static {v6, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 350
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

// Method: assertNonRecursiveCallstack(): void (overload=0, repr=java, evidence=ev_6fe58868cf8563d53e23f643a3eecb97818632e7f5f50024a612fde847bf8fd0)
    private final void assertNonRecursiveCallstack() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (Intrinsics.areEqual(stackTraceElement.getMethodName(), "loadPlugin")) {
                throw new Error("You tried to call a function that will recursively call loadPlugin, this will cause crashes or memory leaks. Do not do this, there is better ways to implement the feature than reloading plugins. Are you sure you read the compile error or docs?");
            }
        }
    }

// Method: checkSafeModeFile(): boolean (overload=0, repr=java, evidence=ev_73637d54f4e0b69593ca52a96cb343e8e31b252533c3849dd512a75d8e122203)
    public final boolean checkSafeModeFile() {
        Boolean bool = (Boolean) ArchComponentExtKt.safe(new Function0() { // from class: com.lagradost.cloudstream3.plugins.PluginManager$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PluginManager.checkSafeModeFile$lambda$0();
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

// Method: checkSafeModeFile$lambda$0(): java.lang.Boolean (overload=0, repr=java, evidence=ev_7528ba342942a2409a86795d816f4f7e23c9bb6ecd3d9504e501fba14d14cd60)
    static final Boolean checkSafeModeFile$lambda$0() {
        File file = new File(CLOUD_STREAM_FOLDER);
        if (!file.exists()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.lagradost.cloudstream3.plugins.PluginManager$$ExternalSyntheticLambda12
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str) {
                return PluginManager.checkSafeModeFile$lambda$0$0(file2, str);
            }
        });
        if (fileArrListFiles != null) {
            return Boolean.valueOf(ArraysKt.any(fileArrListFiles));
        }
        return null;
    }

// Method: checkSafeModeFile$lambda$0$0(java.io.File, java.lang.String): boolean (overload=0, repr=java, evidence=ev_8fc3ea1c72386b8bf2e115cafa4b33f1b0db4ebf029e130087e492bed9a5a376)
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean checkSafeModeFile$lambda$0$0(File file, String str) {
        return StringsKt.equals(str, "safe", true);
    }

// Method: createNotification(android.content.Context, com.lagradost.cloudstream3.utils.UiText, java.util.List<java.lang.String>): android.app.Notification (overload=0, repr=java, evidence=ev_aeb8b1324b2f0a422fee7228fac58159ccc603df3a8922235ff2d0adcac3a898)
    /* JADX INFO: Access modifiers changed from: private */
    public final Notification createNotification(Context context, UiText uitext, List<String> extensions) {
        try {
            if (extensions.isEmpty()) {
                return null;
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(extensions, ", ", null, null, 0, null, null, 62, null);
            NotificationCompat.Builder contentText = new NotificationCompat.Builder(context, PluginManagerKt.EXTENSIONS_CHANNEL_ID).setAutoCancel(false).setColorized(true).setOnlyAlertOnce(true).setSilent(true).setPriority(-1).setColor(UIHelper.INSTANCE.colorFromAttribute(context, R.attr.colorPrimary)).setContentTitle(uitext.asString(context)).setSmallIcon(R.drawable.ic_baseline_extension_24).setStyle(new NotificationCompat.BigTextStyle().bigText(strJoinToString$default)).setContentText(strJoinToString$default);
            Intrinsics.checkNotNullExpressionValue(contentText, "setContentText(...)");
            if (!hasCreatedNotChanel) {
                createNotificationChannel(context);
            }
            Notification notificationBuild = contentText.build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
            if (ActivityCompat.checkSelfPermission(context, "android.permission.POST_NOTIFICATIONS") == 0) {
                NotificationManagerCompat.from(context).notify((int) (System.currentTimeMillis() / 1000), notificationBuild);
            }
            return notificationBuild;
        } catch (Exception e) {
            ArchComponentExtKt.logError(e);
            return null;
        }
    }

// Method: createNotificationChannel(android.content.Context): void (overload=0, repr=java, evidence=ev_6566fa1a1c3d831a0723ebe3706aaea5669fdbee2d2607ad175243365c5067c1)
    private final void createNotificationChannel(Context context) {
        hasCreatedNotChanel = true;
        if (Build.VERSION.SDK_INT >= 26) {
            WaveUpdater$$ExternalSyntheticApiModelOutline0.m$1();
            NotificationChannel notificationChannelM = WaveUpdater$$ExternalSyntheticApiModelOutline0.m(PluginManagerKt.EXTENSIONS_CHANNEL_ID, "Extensions", 2);
            notificationChannelM.setDescription(PluginManagerKt.EXTENSIONS_CHANNEL_DESCRIPT);
            Object systemService = context.getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).createNotificationChannel(notificationChannelM);
        }
    }

// Method: deleteAllOatFiles(android.content.Context): void (overload=0, repr=java, evidence=ev_e275c60a04d238a12d666e7c137ce68352fc9d00f521a488530f2d2df5e194a0)
    public final void deleteAllOatFiles(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File[] fileArrListFiles = new File(context.getFilesDir() + "/Extensions").listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                File[] fileArrListFiles2 = file.listFiles(new FileFilter() { // from class: com.lagradost.cloudstream3.plugins.PluginManager$$ExternalSyntheticLambda13
                    @Override // java.io.FileFilter
                    public final boolean accept(File file2) {
                        return PluginManager.deleteAllOatFiles$lambda$0$0(file2);
                    }
                });
                if (fileArrListFiles2 != null) {
                    for (File file2 : fileArrListFiles2) {
                        Intrinsics.checkNotNull(file2);
                        Log.i(TAG, "Deleted oat directory: " + file2.getAbsolutePath() + " Success=" + FilesKt.deleteRecursively(file2));
                    }
                }
            }
        }
    }

// Method: deleteAllOatFiles$lambda$0$0(java.io.File): boolean (overload=0, repr=java, evidence=ev_d00f8a719a9353debfd627933703c38a5a726aadd8ab158055bf80fc24cda0c0)
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deleteAllOatFiles$lambda$0$0(File file) {
        return Intrinsics.areEqual(file.getName(), "oat") && file.isDirectory();
    }

// Method: deletePlugin(java.io.File, kotlin.coroutines.Continuation<? super java.lang.Boolean>): java.lang.Object (overload=0, repr=java, evidence=ev_ad2cbb8c76fcfb04f2512c37e6b78444480539c94405551117ccfdf8ac1e8fcf)
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object deletePlugin(File file, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        File file2;
        Iterator it;
        List list;
        Iterable iterable;
        int i;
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
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Object[] objArrPlus = ArraysKt.plus((Object[]) getPluginsLocal(), (Object[]) getPluginsOnline());
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : objArrPlus) {
                    if (Intrinsics.areEqual(((PluginData) obj2).getFilePath(), file.getAbsolutePath())) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = arrayList;
                if (new File(file.getAbsolutePath()).delete()) {
                    String absolutePath = file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    unloadPlugin(absolutePath);
                    ArrayList arrayList3 = arrayList2;
                    file2 = file;
                    it = arrayList3.iterator();
                    list = arrayList2;
                    iterable = arrayList3;
                    i = 0;
                }
                return Boxing.boxBoolean(false);
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = anonymousClass1.I$1;
            i = anonymousClass1.I$0;
            Object obj3 = anonymousClass1.L$4;
            it = (Iterator) anonymousClass1.L$3;
            iterable = (Iterable) anonymousClass1.L$2;
            list = (List) anonymousClass1.L$1;
            File file3 = (File) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            file2 = file3;
            while (it.hasNext()) {
                Object next = it.next();
                PluginData pluginData = (PluginData) next;
                PluginManager pluginManager = INSTANCE;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(file2);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(list);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(iterable);
                anonymousClass1.L$3 = it;
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(next);
                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(pluginData);
                anonymousClass1.I$0 = i;
                anonymousClass1.I$1 = 0;
                anonymousClass1.label = 1;
                if (pluginManager.deletePluginData(pluginData, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(true);
        } catch (Exception unused) {
        }
    }

// Method: deletePluginData(com.lagradost.cloudstream3.plugins.PluginData, kotlin.coroutines.Continuation<? super kotlin.Unit>): java.lang.Object (overload=0, repr=java, evidence=ev_2d3e96c1e9d05a7ba7ed67f8f01df0e022ccbc31c842909935bf276c5999df0d)
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object deletePluginData(PluginData pluginData, Continuation<? super Unit> continuation) {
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
        int i2 = 0;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (pluginData == null) {
                return Unit.INSTANCE;
            }
            mutex = lock;
            anonymousClass1.L$0 = pluginData;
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
            int i3 = anonymousClass1.I$0;
            Mutex mutex2 = (Mutex) anonymousClass1.L$1;
            PluginData pluginData2 = (PluginData) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            pluginData = pluginData2;
        }
        try {
            if (pluginData.isOnline()) {
                PluginData[] pluginsOnline = INSTANCE.getPluginsOnline();
                ArrayList arrayList = new ArrayList();
                int length = pluginsOnline.length;
                while (i2 < length) {
                    PluginData pluginData3 = pluginsOnline[i2];
                    if (!Intrinsics.areEqual(pluginData3.getUrl(), pluginData.getUrl())) {
                        arrayList.add(pluginData3);
                    }
                    i2++;
                }
                WaveStreamApp.INSTANCE.setKey(PluginManagerKt.PLUGINS_KEY, arrayList);
            } else {
                PluginData[] pluginsLocal = INSTANCE.getPluginsLocal();
                ArrayList arrayList2 = new ArrayList();
                int length2 = pluginsLocal.length;
                while (i2 < length2) {
                    PluginData pluginData4 = pluginsLocal[i2];
                    if (!Intrinsics.areEqual(pluginData4.getFilePath(), pluginData.getFilePath())) {
                        arrayList2.add(pluginData4);
                    }
                    i2++;
                }
                WaveStreamApp.INSTANCE.setKey(PluginManagerKt.PLUGINS_KEY_LOCAL, arrayList2);
            }
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }

// Method: deleteRepositoryData(java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>): java.lang.Object (overload=0, repr=java, evidence=ev_3374def28a332722f30560762ab3f9f8d9870aef69f919d449b11ff1747f63bf)
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object deleteRepositoryData(String str, Continuation<? super Unit> continuation) {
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
            mutex = lock;
            anonymousClass1.L$0 = str;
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
            String str2 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            str = str2;
        }
        try {
            PluginData[] pluginsOnline = INSTANCE.getPluginsOnline();
            ArrayList arrayList = new ArrayList();
            for (PluginData pluginData : pluginsOnline) {
                if (!StringsKt.contains$default((CharSequence) pluginData.getFilePath(), (CharSequence) str, false, 2, (Object) null)) {
                    arrayList.add(pluginData);
                }
            }
            final File file = new File(str);
            ArchComponentExtKt.safe(new Function0() { // from class: com.lagradost.cloudstream3.plugins.PluginManager$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PluginManager.deleteRepositoryData$lambda$0$1(file);
                }
            });
            WaveStreamApp.INSTANCE.setKey(PluginManagerKt.PLUGINS_KEY, arrayList);
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }

// Method: deleteRepositoryData$lambda$0$1(java.io.File): kotlin.Unit (overload=0, repr=java, evidence=ev_b585f5ac14f96695e45a5b9e522d5499b627350bb3fbff74ea740568a4888d30)
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteRepositoryData$lambda$0$1(File file) {
        if (file.exists()) {
            FilesKt.deleteRecursively(file);
        }
        return Unit.INSTANCE;
    }

// Method: downloadPlugin(android.app.Activity, java.lang.String, java.lang.String, java.lang.String, java.io.File, boolean, kotlin.coroutines.Continuation<? super java.lang.Boolean>): java.lang.Object (overload=0, repr=smali, evidence=ev_b79ad2ac9e39bcc8b8fce8e8e3d74c788ed1b9ff323d4c4e40c49048d63ce541)
.method public final downloadPlugin(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .registers 26
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/io/File;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v4, p2

    move-object/from16 v2, p7

    const-string v8, "getAbsolutePath(...)"

    const-string v3, "Downloading plugin: "

    instance-of v5, v2, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;

    if-eqz v5, :cond_20

    move-object v5, v2

    check-cast v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;

    iget v6, v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->label:I

    const/high16 v7, -0x80000000

    and-int/2addr v6, v7

    if-eqz v6, :cond_20

    iget v2, v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->label:I

    sub-int/2addr v2, v7

    iput v2, v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->label:I

    goto :goto_25

    :cond_20
    new-instance v5, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;

    invoke-direct {v5, v0, v2}, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;-><init>(Lcom/lagradost/cloudstream3/plugins/PluginManager;Lkotlin/coroutines/Continuation;)V

    :goto_25
    move-object v7, v5

    iget-object v2, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v9

    .line 796
    iget v5, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->label:I

    const/4 v10, 0x0

    const/4 v11, 0x3

    const/4 v12, 0x2

    const/4 v13, 0x1

    if-eqz v5, :cond_a7

    if-eq v5, v13, :cond_8c

    if-eq v5, v12, :cond_67

    if-ne v5, v11, :cond_5f

    iget-boolean v0, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->Z$0:Z

    iget-object v0, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$6:Ljava/lang/Object;

    check-cast v0, Lcom/lagradost/cloudstream3/plugins/PluginData;

    iget-object v0, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$5:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    iget-object v0, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$4:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    iget-object v0, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$3:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v0, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$2:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v0, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$1:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v0, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$0:Ljava/lang/Object;

    check-cast v0, Landroid/app/Activity;

    :try_start_58
    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_5b
    .catch Ljava/lang/Exception; {:try_start_58 .. :try_end_5b} :catch_1a4

    move/from16 p7, v10

    goto/16 :goto_19f

    :cond_5f
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_67
    iget-boolean v0, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->Z$0:Z

    iget-object v0, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$6:Ljava/lang/Object;

    check-cast v0, Lcom/lagradost/cloudstream3/plugins/PluginData;

    iget-object v0, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$5:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    iget-object v0, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$4:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    iget-object v0, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$3:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v0, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$2:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v0, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$1:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v0, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$0:Ljava/lang/Object;

    check-cast v0, Landroid/app/Activity;

    :try_start_85
    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_88
    .catch Ljava/lang/Exception; {:try_start_85 .. :try_end_88} :catch_1a4

    move/from16 p7, v10

    goto/16 :goto_161

    :cond_8c
    iget-boolean v1, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->Z$0:Z

    iget-object v3, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$4:Ljava/lang/Object;

    check-cast v3, Ljava/io/File;

    iget-object v4, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$3:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v5, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$2:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    iget-object v6, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$1:Ljava/lang/Object;

    check-cast v6, Ljava/lang/String;

    iget-object v14, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$0:Ljava/lang/Object;

    check-cast v14, Landroid/app/Activity;

    :try_start_a2
    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_a5
    .catch Ljava/lang/Exception; {:try_start_a2 .. :try_end_a5} :catch_1a4

    move v15, v1

    goto :goto_f6

    :cond_a7
    invoke-static {v2}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 805
    :try_start_aa
    const-string v2, "PluginManager"

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " to "

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p5 .. p5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 807
    sget-object v2, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->INSTANCE:Lcom/lagradost/cloudstream3/plugins/RepositoryManager;

    move-object v3, v1

    check-cast v3, Landroid/content/Context;

    iput-object v1, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$0:Ljava/lang/Object;

    iput-object v4, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$1:Ljava/lang/Object;

    invoke-static/range {p3 .. p3}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    iput-object v5, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$2:Ljava/lang/Object;

    move-object/from16 v14, p4

    iput-object v14, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$3:Ljava/lang/Object;

    move-object/from16 v5, p5

    iput-object v5, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$4:Ljava/lang/Object;

    move/from16 v15, p6

    iput-boolean v15, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->Z$0:Z

    iput v13, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->label:I

    move-object/from16 v6, p3

    invoke-virtual/range {v2 .. v7}, Lcom/lagradost/cloudstream3/plugins/RepositoryManager;->downloadPluginToFile(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v9, :cond_ee

    goto/16 :goto_19e

    :cond_ee
    move-object/from16 v6, p2

    move-object/from16 v5, p3

    move-object/from16 v3, p5

    move-object v4, v14

    move-object v14, v1

    :goto_f6
    check-cast v2, Ljava/io/File;

    if-nez v2, :cond_ff

    invoke-static {v10}, Lkotlin/coroutines/jvm/internal/Boxing;->boxBoolean(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    .line 809
    :cond_ff
    new-instance v1, Lcom/lagradost/cloudstream3/plugins/PluginData;
    :try_end_101
    .catch Ljava/lang/Exception; {:try_start_aa .. :try_end_101} :catch_1a4

    move/from16 p7, v10

    .line 813
    :try_start_103
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    const/high16 v16, -0x80000000

    const/16 v17, 0x1

    move-object/from16 p1, v1

    move-object/from16 p2, v4

    move-object/from16 p3, v6

    move-object/from16 p5, v10

    move/from16 p6, v16

    move/from16 p4, v17

    .line 809
    invoke-direct/range {p1 .. p6}, Lcom/lagradost/cloudstream3/plugins/PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)V

    if-eqz v15, :cond_16a

    .line 818
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v10}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->unloadPlugin(Ljava/lang/String;)V

    .line 820
    move-object v8, v14

    check-cast v8, Landroid/content/Context;

    .line 819
    invoke-static {v14}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    iput-object v10, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$0:Ljava/lang/Object;

    invoke-static {v6}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    iput-object v6, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$1:Ljava/lang/Object;

    invoke-static {v5}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    iput-object v5, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$2:Ljava/lang/Object;

    invoke-static {v4}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    iput-object v4, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$3:Ljava/lang/Object;

    invoke-static {v3}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$4:Ljava/lang/Object;

    invoke-static {v2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$5:Ljava/lang/Object;

    invoke-static {v1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$6:Ljava/lang/Object;

    iput-boolean v15, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->Z$0:Z

    iput v12, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->label:I

    invoke-direct {v0, v8, v2, v1, v7}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->loadPlugin(Landroid/content/Context;Ljava/io/File;Lcom/lagradost/cloudstream3/plugins/PluginData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v9, :cond_161

    goto :goto_19e

    :cond_161
    :goto_161
    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v13

    goto :goto_19f

    :catch_168
    move-exception v0

    goto :goto_1a7

    .line 825
    :cond_16a
    invoke-static {v14}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    iput-object v8, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$0:Ljava/lang/Object;

    invoke-static {v6}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    iput-object v6, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$1:Ljava/lang/Object;

    invoke-static {v5}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    iput-object v5, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$2:Ljava/lang/Object;

    invoke-static {v4}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    iput-object v4, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$3:Ljava/lang/Object;

    invoke-static {v3}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$4:Ljava/lang/Object;

    invoke-static {v2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$5:Ljava/lang/Object;

    invoke-static {v1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->L$6:Ljava/lang/Object;

    iput-boolean v15, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->Z$0:Z

    iput v11, v7, Lcom/lagradost/cloudstream3/plugins/PluginManager$downloadPlugin$2;->label:I

    invoke-direct {v0, v1, v7}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->setPluginData(Lcom/lagradost/cloudstream3/plugins/PluginData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_19f

    :goto_19e
    return-object v9

    .line 826
    :cond_19f
    :goto_19f
    invoke-static {v13}, Lkotlin/coroutines/jvm/internal/Boxing;->boxBoolean(Z)Ljava/lang/Boolean;

    move-result-object v0
    :try_end_1a3
    .catch Ljava/lang/Exception; {:try_start_103 .. :try_end_1a3} :catch_168

    return-object v0

    :catch_1a4
    move-exception v0

    move/from16 p7, v10

    .line 829
    :goto_1a7
    check-cast v0, Ljava/lang/Throwable;

    invoke-static {v0}, Lcom/lagradost/cloudstream3/mvvm/ArchComponentExtKt;->logError(Ljava/lang/Throwable;)V

    .line 830
    invoke-static/range {p7 .. p7}, Lkotlin/coroutines/jvm/internal/Boxing;->boxBoolean(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

// Method: downloadPlugin(android.app.Activity, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, kotlin.coroutines.Continuation<? super java.lang.Boolean>): java.lang.Object (overload=1, repr=java, evidence=ev_5d963b6a0c6457f9c1f1d947de28e3e291411843098dbc8d1ddfbbfd143a1b5b)
    public final Object downloadPlugin(Activity activity, String str, String str2, String str3, String str4, boolean z, Continuation<? super Boolean> continuation) {
        return downloadPlugin(activity, str, str2, str3, getPluginPath(activity, str3, str4), z, continuation);
    }

// Method: getCurrentlyLoading(): java.lang.String (overload=0, repr=java, evidence=ev_582fe4457e643f1ea55e71892215d7eef708c33064924cdc179a8093ae55d43a)
    public final String getCurrentlyLoading() {
        return currentlyLoading;
    }

// Method: getLoadedLocalPlugins(): boolean (overload=0, repr=java, evidence=ev_a6457e1e3b012f6e85cd7d02c7d917a458162d76a27a179d83a141dcb076b8e2)
    public final boolean getLoadedLocalPlugins() {
        return loadedLocalPlugins;
    }

// Method: getLoadedOnlinePlugins(): boolean (overload=0, repr=java, evidence=ev_2c0e5015b27902824564a10a1a2320f1843832fde73a720d39470eda43720f3d)
    public final boolean getLoadedOnlinePlugins() {
        return loadedOnlinePlugins;
    }

// Method: getLock(): kotlinx.coroutines.sync.Mutex (overload=0, repr=java, evidence=ev_68967fac857f42e866dee6fd5429aec1cf822ac453dbf0e5e603258b0cadf848)
    public final Mutex getLock() {
        return lock;
    }

// Method: getPluginPath(android.content.Context, java.lang.String, java.lang.String): java.io.File (overload=0, repr=java, evidence=ev_0b119c632ea749cad8f4c91accf25e151cabaa845f39203f2dd7de9982f2acdc)
    public final File getPluginPath(Context context, String internalName, String repositoryUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(internalName, "internalName");
        Intrinsics.checkNotNullParameter(repositoryUrl, "repositoryUrl");
        return new File(context.getFilesDir() + "/Extensions/" + getPluginSanitizedFileName(repositoryUrl) + '/' + getPluginSanitizedFileName(internalName) + ".cs3");
    }

// Method: getPluginSanitizedFileName(java.lang.String): java.lang.String (overload=0, repr=java, evidence=ev_25219e3a1925c5f9afe338f9acbb20309e576e54735bdbed18c319d7d87fb9dc)
    public final String getPluginSanitizedFileName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return DownloadFileManagement.INSTANCE.sanitizeFilename$app(name, true) + '.' + name.hashCode();
    }

// Method: getPlugins(): java.util.Map<java.lang.String, com.lagradost.cloudstream3.plugins.BasePlugin> (overload=0, repr=java, evidence=ev_28159608667b3964ead3f16a5167def680b58b6f01e436a0074638c9a5069d5e)
    public final Map<String, BasePlugin> getPlugins() {
        return plugins;
    }

// Method: getPluginsLocal(): com.lagradost.cloudstream3.plugins.PluginData[] (overload=0, repr=java, evidence=ev_a0a831b4bed18ac77bf6c1800191c3567484a46271fa67f7135f46f1a4e311b7)
    public final PluginData[] getPluginsLocal() {
        Context context = WaveStreamApp.INSTANCE.getContext();
        Object obj = null;
        if (context != null) {
            DataStore dataStore = DataStore.INSTANCE;
            try {
                String string = dataStore.getSharedPrefs(context).getString(PluginManagerKt.PLUGINS_KEY_LOCAL, null);
                if (string != null) {
                    Object value = dataStore.getMapper().readValue(string, (Class<Object>) PluginData[].class);
                    Intrinsics.checkNotNullExpressionValue(value, "readValue(...)");
                    obj = value;
                }
            } catch (Exception unused) {
            }
        }
        PluginData[] pluginDataArr = (PluginData[]) obj;
        return pluginDataArr == null ? new PluginData[0] : pluginDataArr;
    }

// Method: getPluginsOnline(): com.lagradost.cloudstream3.plugins.PluginData[] (overload=0, repr=java, evidence=ev_fb2ba6b989141566532d4c25de90e53d1ff514d1415afa6cb1c62589bb99bb04)
    public final PluginData[] getPluginsOnline() {
        Context context = WaveStreamApp.INSTANCE.getContext();
        Object obj = null;
        if (context != null) {
            DataStore dataStore = DataStore.INSTANCE;
            try {
                String string = dataStore.getSharedPrefs(context).getString(PluginManagerKt.PLUGINS_KEY, null);
                if (string != null) {
                    Object value = dataStore.getMapper().readValue(string, (Class<Object>) PluginData[].class);
                    Intrinsics.checkNotNullExpressionValue(value, "readValue(...)");
                    obj = value;
                }
            } catch (Exception unused) {
            }
        }
        PluginData[] pluginDataArr = (PluginData[]) obj;
        return pluginDataArr == null ? new PluginData[0] : pluginDataArr;
    }

// Method: getUrlPlugins(): java.util.Map<java.lang.String, com.lagradost.cloudstream3.plugins.BasePlugin> (overload=0, repr=java, evidence=ev_426ac88084e5e1f8300c083bb49534305beb0a41b48d3a6206901da3885365d3)
    public final Map<String, BasePlugin> getUrlPlugins() {
        return urlPlugins;
    }

// Method: isSafeMode(): boolean (overload=0, repr=java, evidence=ev_5224369c41dd852eeff04a93079306e4c441d1e1c05d013540a51f844f5f2fd7)
    public final boolean isSafeMode() {
        return checkSafeModeFile() || MainActivity.INSTANCE.getLastError() != null;
    }

// Method: loadPlugin(android.content.Context, java.io.File, com.lagradost.cloudstream3.plugins.PluginData, kotlin.coroutines.Continuation<? super java.lang.Boolean>): java.lang.Object (overload=0, repr=java, evidence=ev_8d41a46ce76129ff75b0ea262ef7bf1ec8e225438e88032b12942b56bbbe0a65)
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:67:0x0246 A[Catch: all -> 0x0327, TRY_LEAVE, TryCatch #4 {all -> 0x0327, blocks: (B:65:0x023e, B:67:0x0246, B:61:0x0213), top: B:132:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0268 A[Catch: all -> 0x0325, TryCatch #2 {all -> 0x0325, blocks: (B:69:0x025e, B:71:0x0268, B:73:0x027b, B:75:0x02be, B:78:0x02c5, B:80:0x02df, B:84:0x02f1, B:86:0x02f8, B:88:0x0301, B:87:0x02fe, B:117:0x0350, B:118:0x0353, B:115:0x034e), top: B:129:0x002f, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x027b A[Catch: all -> 0x0325, TryCatch #2 {all -> 0x0325, blocks: (B:69:0x025e, B:71:0x0268, B:73:0x027b, B:75:0x02be, B:78:0x02c5, B:80:0x02df, B:84:0x02f1, B:86:0x02f8, B:88:0x0301, B:87:0x02fe, B:117:0x0350, B:118:0x0353, B:115:0x034e), top: B:129:0x002f, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x02be A[Catch: all -> 0x0325, TryCatch #2 {all -> 0x0325, blocks: (B:69:0x025e, B:71:0x0268, B:73:0x027b, B:75:0x02be, B:78:0x02c5, B:80:0x02df, B:84:0x02f1, B:86:0x02f8, B:88:0x0301, B:87:0x02fe, B:117:0x0350, B:118:0x0353, B:115:0x034e), top: B:129:0x002f, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:78:0x02c5 A[Catch: all -> 0x0325, TryCatch #2 {all -> 0x0325, blocks: (B:69:0x025e, B:71:0x0268, B:73:0x027b, B:75:0x02be, B:78:0x02c5, B:80:0x02df, B:84:0x02f1, B:86:0x02f8, B:88:0x0301, B:87:0x02fe, B:117:0x0350, B:118:0x0353, B:115:0x034e), top: B:129:0x002f, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x02de  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:82:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:86:0x02f8 A[Catch: all -> 0x0325, TryCatch #2 {all -> 0x0325, blocks: (B:69:0x025e, B:71:0x0268, B:73:0x027b, B:75:0x02be, B:78:0x02c5, B:80:0x02df, B:84:0x02f1, B:86:0x02f8, B:88:0x0301, B:87:0x02fe, B:117:0x0350, B:118:0x0353, B:115:0x034e), top: B:129:0x002f, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x02fe A[Catch: all -> 0x0325, TryCatch #2 {all -> 0x0325, blocks: (B:69:0x025e, B:71:0x0268, B:73:0x027b, B:75:0x02be, B:78:0x02c5, B:80:0x02df, B:84:0x02f1, B:86:0x02f8, B:88:0x0301, B:87:0x02fe, B:117:0x0350, B:118:0x0353, B:115:0x034e), top: B:129:0x002f, inners: #9 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x0246, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x027b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.lagradost.cloudstream3.plugins.PluginManager] */
    /* JADX WARN: Type inference failed for: r25v1, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r27v0, types: [kotlin.coroutines.Continuation, kotlin.coroutines.Continuation<? super java.lang.Boolean>] */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v10 */
    /* JADX WARN: Type inference failed for: r27v11 */
    /* JADX WARN: Type inference failed for: r27v12 */
    /* JADX WARN: Type inference failed for: r27v13 */
    /* JADX WARN: Type inference failed for: r27v14 */
    /* JADX WARN: Type inference failed for: r27v15 */
    /* JADX WARN: Type inference failed for: r27v16 */
    /* JADX WARN: Type inference failed for: r27v17 */
    /* JADX WARN: Type inference failed for: r27v18 */
    /* JADX WARN: Type inference failed for: r27v19 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v20 */
    /* JADX WARN: Type inference failed for: r27v21 */
    /* JADX WARN: Type inference failed for: r27v22 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r27v5 */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r27v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v7 */
    public final Object loadPlugin(Context context, File file, PluginData pluginData, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        ?? r13;
        ?? r27;
        Throwable th;
        String str;
        int iIntValue;
        Ref.ObjectRef objectRef;
        String str2;
        PathClassLoader pathClassLoader;
        BasePlugin basePlugin;
        String str3;
        Map<String, BasePlugin> map;
        String str4;
        boolean z;
        String url;
        AssetManager assetManager;
        Plugin plugin;
        Context context2 = context;
        PluginData pluginData2 = pluginData;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        File file2 = TAG;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Set<String> disabled = RemoteConfig.INSTANCE.current(context2).getExtensions().getDisabled();
                if (!(disabled instanceof Collection) || !disabled.isEmpty()) {
                    Iterator it = disabled.iterator();
                    while (it.hasNext()) {
                        if (StringsKt.equals((String) it.next(), pluginData2.getInternalName(), true)) {
                            Log.i(TAG, "Skipping remotely disabled plugin " + pluginData2.getInternalName());
                            return Boxing.boxBoolean(false);
                        }
                    }
                }
                String nameWithoutExtension = FilesKt.getNameWithoutExtension(file);
                String absolutePath = file.getAbsolutePath();
                currentlyLoading = nameWithoutExtension;
                Log.i(TAG, "Loading plugin: " + pluginData2);
                try {
                    try {
                        if (!file.setReadOnly()) {
                            Log.e(TAG, "Failed to set read-only on plugin file: " + file.getName());
                        }
                    } catch (Throwable th2) {
                        Log.e(TAG, "Failed to set dex as read-only");
                        ArchComponentExtKt.logError(th2);
                    }
                    PathClassLoader pathClassLoader2 = new PathClassLoader(absolutePath, context2.getClassLoader());
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    InputStream resourceAsStream = pathClassLoader2.getResourceAsStream("manifest.json");
                    try {
                        InputStream inputStream = resourceAsStream;
                        if (inputStream == null) {
                            try {
                                Log.e(TAG, "Failed to load plugin  " + nameWithoutExtension + ": No manifest found");
                                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                                CloseableKt.closeFinally(resourceAsStream, null);
                                return boolBoxBoolean;
                            } catch (Throwable th3) {
                                th = th3;
                                file2 = TAG;
                                continuation = 0;
                                file2 = file;
                                try {
                                    throw th;
                                } catch (Throwable th4) {
                                    CloseableKt.closeFinally(resourceAsStream, th);
                                    throw th4;
                                }
                            }
                        }
                        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
                        try {
                            AppUtils appUtils = AppUtils.INSTANCE;
                            continuation = 0;
                            try {
                                objectRef2.element = MainAPIKt.getMapper().readValue(inputStreamReader, BasePlugin.Manifest.class);
                                Unit unit = Unit.INSTANCE;
                                try {
                                    CloseableKt.closeFinally(inputStreamReader, null);
                                    Unit unit2 = Unit.INSTANCE;
                                    try {
                                        CloseableKt.closeFinally(resourceAsStream, null);
                                        String name = ((BasePlugin.Manifest) objectRef2.element).getName();
                                        if (name == null) {
                                            name = "NO NAME";
                                            Log.d(TAG, "No manifest name for " + pluginData2.getInternalName());
                                        }
                                        str = name;
                                        Integer version = ((BasePlugin.Manifest) objectRef2.element).getVersion();
                                        if (version != null) {
                                            iIntValue = version.intValue();
                                        } else {
                                            Log.d(TAG, "No manifest version for " + pluginData2.getInternalName());
                                            iIntValue = Integer.MIN_VALUE;
                                        }
                                        Class clsLoadClass = pathClassLoader2.loadClass(((BasePlugin.Manifest) objectRef2.element).getPluginClassName());
                                        Intrinsics.checkNotNull(clsLoadClass, "null cannot be cast to non-null type java.lang.Class<out com.lagradost.cloudstream3.plugins.BasePlugin?>");
                                        Object objNewInstance = clsLoadClass.getDeclaredConstructor(null).newInstance(null);
                                        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.lagradost.cloudstream3.plugins.BasePlugin");
                                        BasePlugin basePlugin2 = (BasePlugin) objNewInstance;
                                        int i2 = iIntValue;
                                        objectRef = objectRef2;
                                        str2 = TAG;
                                        try {
                                            PluginData pluginDataCopy$default = PluginData.copy$default(pluginData2, null, null, false, null, i2, 15, null);
                                            anonymousClass2.L$0 = context2;
                                            file2 = file;
                                            try {
                                                anonymousClass2.L$1 = file2;
                                                anonymousClass2.L$2 = pluginData2;
                                                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(nameWithoutExtension);
                                                anonymousClass2.L$4 = absolutePath;
                                                anonymousClass2.L$5 = pathClassLoader2;
                                                anonymousClass2.L$6 = objectRef;
                                                anonymousClass2.L$7 = str;
                                                anonymousClass2.L$8 = SpillingKt.nullOutSpilledVariable(clsLoadClass);
                                                anonymousClass2.L$9 = basePlugin2;
                                                anonymousClass2.I$0 = i2;
                                                anonymousClass2.label = 1;
                                                if (setPluginData(pluginDataCopy$default, anonymousClass2) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                pathClassLoader = pathClassLoader2;
                                                basePlugin = basePlugin2;
                                                str3 = absolutePath;
                                                file2 = file2;
                                                continuation = continuation;
                                                map = plugins;
                                                if (map.containsKey(str3)) {
                                                    Log.i(str2, "Plugin with name " + str + " already exists");
                                                    return Boxing.boxBoolean(true);
                                                }
                                                str4 = str2;
                                                basePlugin.setFilename(file2.getAbsolutePath());
                                                if (((BasePlugin.Manifest) objectRef.element).getRequiresResources()) {
                                                    Log.d(str4, "Loading resources for " + pluginData2.getInternalName());
                                                    assetManager = (AssetManager) AssetManager.class.getDeclaredConstructor(null).newInstance(null);
                                                    z = true;
                                                    Class[] clsArr = new Class[1];
                                                    clsArr[continuation] = String.class;
                                                    Method method = AssetManager.class.getMethod("addAssetPath", clsArr);
                                                    Object[] objArr = new Object[1];
                                                    objArr[continuation] = file2.getAbsolutePath();
                                                    method.invoke(assetManager, objArr);
                                                    if (basePlugin instanceof Plugin) {
                                                        plugin = (Plugin) basePlugin;
                                                    } else {
                                                        plugin = null;
                                                    }
                                                    if (plugin != null) {
                                                        plugin.setResources(new Resources(assetManager, context2.getResources().getDisplayMetrics(), context2.getResources().getConfiguration()));
                                                    }
                                                } else {
                                                    z = true;
                                                }
                                                map.put(str3, basePlugin);
                                                classLoaders.put(pathClassLoader, basePlugin);
                                                Map<String, BasePlugin> map2 = urlPlugins;
                                                url = pluginData2.getUrl();
                                                if (url == null) {
                                                    str3 = url;
                                                }
                                                map2.put(str3, basePlugin);
                                                if (basePlugin instanceof Plugin) {
                                                    ((Plugin) basePlugin).load(context2);
                                                } else {
                                                    basePlugin.load();
                                                }
                                                Log.i(str4, "Loaded plugin " + pluginData2.getInternalName() + " successfully");
                                                currentlyLoading = null;
                                                r13 = z;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                file2 = str2;
                                                Log.e(file2, "Failed to load " + file2 + ": " + Log.getStackTraceString(th));
                                                currentlyLoading = null;
                                                r13 = continuation;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            file2 = file;
                                            file2 = str2;
                                            Log.e(file2, "Failed to load " + file2 + ": " + Log.getStackTraceString(th));
                                            currentlyLoading = null;
                                            r13 = continuation;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        continuation = continuation;
                                        file2 = file;
                                        Log.e(file2, "Failed to load " + file2 + ": " + Log.getStackTraceString(th));
                                        currentlyLoading = null;
                                        r13 = continuation;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    r27 = continuation;
                                    th = th;
                                    file2 = file;
                                    file2 = file2;
                                    continuation = r27;
                                    throw th;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                r27 = continuation;
                                Throwable th10 = th;
                                try {
                                    throw th10;
                                } catch (Throwable th11) {
                                    try {
                                        CloseableKt.closeFinally(inputStreamReader, th10);
                                        throw th11;
                                    } catch (Throwable th12) {
                                        th = th12;
                                        th = th;
                                        file2 = file;
                                        file2 = file2;
                                        continuation = r27;
                                        throw th;
                                    }
                                }
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            r27 = 0;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        r27 = 0;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    continuation = 0;
                    file2 = file;
                    Log.e(file2, "Failed to load " + file2 + ": " + Log.getStackTraceString(th));
                    currentlyLoading = null;
                    r13 = continuation;
                    return Boxing.boxBoolean(r13);
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = anonymousClass2.I$0;
                basePlugin = (BasePlugin) anonymousClass2.L$9;
                String str5 = (String) anonymousClass2.L$7;
                Ref.ObjectRef objectRef3 = (Ref.ObjectRef) anonymousClass2.L$6;
                pathClassLoader = (PathClassLoader) anonymousClass2.L$5;
                str3 = (String) anonymousClass2.L$4;
                PluginData pluginData3 = (PluginData) anonymousClass2.L$2;
                File file3 = (File) anonymousClass2.L$1;
                Context context3 = (Context) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    objectRef = objectRef3;
                    str2 = TAG;
                    pluginData2 = pluginData3;
                    file2 = file3;
                    continuation = 0;
                    str = str5;
                    context2 = context3;
                    map = plugins;
                    if (map.containsKey(str3)) {
                        Log.i(str2, "Plugin with name " + str + " already exists");
                        return Boxing.boxBoolean(true);
                    }
                    str4 = str2;
                    basePlugin.setFilename(file2.getAbsolutePath());
                    if (((BasePlugin.Manifest) objectRef.element).getRequiresResources()) {
                        Log.d(str4, "Loading resources for " + pluginData2.getInternalName());
                        assetManager = (AssetManager) AssetManager.class.getDeclaredConstructor(null).newInstance(null);
                        z = true;
                        Class[] clsArr2 = new Class[1];
                        clsArr2[continuation] = String.class;
                        Method method2 = AssetManager.class.getMethod("addAssetPath", clsArr2);
                        Object[] objArr2 = new Object[1];
                        objArr2[continuation] = file2.getAbsolutePath();
                        method2.invoke(assetManager, objArr2);
                        if (basePlugin instanceof Plugin) {
                            plugin = (Plugin) basePlugin;
                        } else {
                            plugin = null;
                        }
                        if (plugin != null) {
                            plugin.setResources(new Resources(assetManager, context2.getResources().getDisplayMetrics(), context2.getResources().getConfiguration()));
                        }
                    } else {
                        z = true;
                    }
                    map.put(str3, basePlugin);
                    classLoaders.put(pathClassLoader, basePlugin);
                    Map<String, BasePlugin> map3 = urlPlugins;
                    url = pluginData2.getUrl();
                    if (url == null) {
                        str3 = url;
                    }
                    map3.put(str3, basePlugin);
                    if (basePlugin instanceof Plugin) {
                        ((Plugin) basePlugin).load(context2);
                    } else {
                        basePlugin.load();
                    }
                    Log.i(str4, "Loaded plugin " + pluginData2.getInternalName() + " successfully");
                    currentlyLoading = null;
                    r13 = z;
                } catch (Throwable th16) {
                    th = th16;
                    file2 = TAG;
                    file2 = file3;
                    continuation = 0;
                    Log.e(file2, "Failed to load " + file2 + ": " + Log.getStackTraceString(th));
                    currentlyLoading = null;
                    r13 = continuation;
                }
            }
        } catch (Throwable th17) {
            th = th17;
        }
        return Boxing.boxBoolean(r13);
    }

// Method: loadSinglePlugin(android.content.Context, java.lang.String, kotlin.coroutines.Continuation<? super java.lang.Boolean>): java.lang.Object (overload=0, repr=java, evidence=ev_b47543eef96b820cd61fe1bfea9f96fa81c54f9eb808be16f73e2ca9ab153584)
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object loadSinglePlugin(Context context, String str, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        boolean zBooleanValue;
        PluginData pluginData;
        PluginData pluginData2;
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
        Object objLoadPlugin = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objLoadPlugin);
            PluginData[] pluginsOnline = getPluginsOnline();
            int length = pluginsOnline.length;
            zBooleanValue = false;
            int i2 = 0;
            while (true) {
                pluginData = null;
                if (i2 >= length) {
                    pluginData2 = null;
                    break;
                }
                pluginData2 = pluginsOnline[i2];
                if (Intrinsics.areEqual(StringsKt.replace(pluginData2.getInternalName(), "provider", "", true), str)) {
                    break;
                }
                i2++;
            }
            if (pluginData2 == null) {
                for (PluginData pluginData3 : getPluginsLocal()) {
                    if (Intrinsics.areEqual(StringsKt.replace(pluginData3.getInternalName(), "provider", "", true), str)) {
                        pluginData = pluginData3;
                        break;
                    }
                }
            } else {
                pluginData = pluginData2;
            }
            if (pluginData != null) {
                PluginManager pluginManager = INSTANCE;
                File file = new File(pluginData.getFilePath());
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(context);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(pluginData);
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                objLoadPlugin = pluginManager.loadPlugin(context, file, pluginData, anonymousClass1);
                if (objLoadPlugin == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i3 = anonymousClass1.I$0;
        ResultKt.throwOnFailure(objLoadPlugin);
        zBooleanValue = ((Boolean) objLoadPlugin).booleanValue();
        return Boxing.boxBoolean(zBooleanValue);
    }

// Method: m8439$r8$lambda$0G5jRHFOLKnzvCHuL1XHh55chs(com.lagradost.cloudstream3.plugins.BasePlugin, com.lagradost.cloudstream3.actions.VideoClickAction): boolean (overload=0, repr=smali, evidence=ev_68e755030359d013635dfe513cfb6bcab128caed9fd76abd1cf26ab1b47e532c)
.method public static synthetic $r8$lambda$0G5jRHFOLKnzvCHuL1X-Hh55chs(Lcom/lagradost/cloudstream3/plugins/BasePlugin;Lcom/lagradost/cloudstream3/actions/VideoClickAction;)Z
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->unloadPlugin$lambda$3$0(Lcom/lagradost/cloudstream3/plugins/BasePlugin;Lcom/lagradost/cloudstream3/actions/VideoClickAction;)Z

    move-result p0

    return p0
.end method

// Method: m8440$r8$lambda$Bl5QnFYojZeua3EXAGbqOW3mos(java.io.File, java.lang.String): boolean (overload=0, repr=smali, evidence=ev_af89c27d7c3f20bfad14f910ec6b8d727b998049a8a95b56297342d5360d1371)
.method public static synthetic $r8$lambda$Bl5QnFYojZeua3-EXAGbqOW3mos(Ljava/io/File;Ljava/lang/String;)Z
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->checkSafeModeFile$lambda$0$0(Ljava/io/File;Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

// Method: m8441$r8$lambda$VJpzAy7XlQPDMdPuilge3Gesw(kotlin.jvm.functions.Function1, java.lang.Object): boolean (overload=0, repr=smali, evidence=ev_1d87f5d21125efd7f15e4f5a84ba94f7675d5d1b955979d3d85125547fd3ffd1)
.method public static synthetic $r8$lambda$VJpzAy7XlQP-DMdPuilge3Ges-w(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Z
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->unloadPlugin$lambda$6$1(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

// Method: m8442$r8$lambda$YuQU_Bi7fhUJOAiWwB4RM2WScM(kotlin.jvm.functions.Function1, java.lang.Object): boolean (overload=0, repr=smali, evidence=ev_9da81f65d576a31316122359421a77b9f172cf85247ac8b74fe891e568770eae)
.method public static synthetic $r8$lambda$YuQU_Bi7fhUJOAiWw-B4RM2WScM(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Z
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->unloadPlugin$lambda$2$1(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

// Method: m8443$r8$lambda$bUP3ZWOQBSs6t7DPaTi_7hLR9M(com.lagradost.cloudstream3.plugins.BasePlugin, com.lagradost.cloudstream3.utils.ExtractorApi): boolean (overload=0, repr=smali, evidence=ev_bcd4a4292f6ca55a4c7f485008dec26523968249aca4f5eb41a33b20638a154a)
.method public static synthetic $r8$lambda$bUP3ZWOQBS-s6t7DPaTi_7hLR9M(Lcom/lagradost/cloudstream3/plugins/BasePlugin;Lcom/lagradost/cloudstream3/utils/ExtractorApi;)Z
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/plugins/PluginManager;->unloadPlugin$lambda$2$0(Lcom/lagradost/cloudstream3/plugins/BasePlugin;Lcom/lagradost/cloudstream3/utils/ExtractorApi;)Z

    move-result p0

    return p0
.end method

// Method: maybeLoadPlugin(android.content.Context, java.io.File, kotlin.coroutines.Continuation<? super kotlin.Unit>): java.lang.Object (overload=0, repr=java, evidence=ev_0553ef44d8f40afc09426763f96865e5348d12d4b0730ab1a722e2c676cd8128)
    /* JADX INFO: Access modifiers changed from: private */
    public final Object maybeLoadPlugin(Context context, File file, Continuation<? super Unit> continuation) {
        String name = file.getName();
        if (Intrinsics.areEqual(FilesKt.getExtension(file), "zip") || Intrinsics.areEqual(FilesKt.getExtension(file), "cs3")) {
            Intrinsics.checkNotNull(name);
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            Object objLoadPlugin = loadPlugin(context, file, new PluginData(name, null, false, absolutePath, Integer.MIN_VALUE), continuation);
            return objLoadPlugin == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLoadPlugin : Unit.INSTANCE;
        }
        Log.i(TAG, "Skipping invalid plugin file: " + file);
        return Unit.INSTANCE;
    }

// Method: setCurrentlyLoading(java.lang.String): void (overload=0, repr=java, evidence=ev_898221aa069257d9fef8cc9a74a89bce44f0184d1fc841ad75791decd59bc587)
    public final void setCurrentlyLoading(String str) {
        currentlyLoading = str;
    }

// Method: setPluginData(com.lagradost.cloudstream3.plugins.PluginData, kotlin.coroutines.Continuation<? super kotlin.Unit>): java.lang.Object (overload=0, repr=java, evidence=ev_baed384db81db55de032ab9e7f6d13ffe7bb2e2210d1bbf218d2fe5b1beaded1)
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object setPluginData(PluginData pluginData, Continuation<? super Unit> continuation) {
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
        int i2 = 0;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = lock;
            anonymousClass1.L$0 = pluginData;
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
            int i3 = anonymousClass1.I$0;
            Mutex mutex2 = (Mutex) anonymousClass1.L$1;
            PluginData pluginData2 = (PluginData) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            pluginData = pluginData2;
        }
        try {
            if (pluginData.isOnline()) {
                PluginData[] pluginsOnline = INSTANCE.getPluginsOnline();
                ArrayList arrayList = new ArrayList();
                int length = pluginsOnline.length;
                while (i2 < length) {
                    PluginData pluginData3 = pluginsOnline[i2];
                    if (!Intrinsics.areEqual(pluginData3.getFilePath(), pluginData.getFilePath())) {
                        arrayList.add(pluginData3);
                    }
                    i2++;
                }
                WaveStreamApp.INSTANCE.setKey(PluginManagerKt.PLUGINS_KEY, CollectionsKt.plus((Collection<? extends PluginData>) arrayList, pluginData));
            } else {
                PluginData[] pluginsLocal = INSTANCE.getPluginsLocal();
                WaveStreamApp.Companion companion = WaveStreamApp.INSTANCE;
                ArrayList arrayList2 = new ArrayList();
                int length2 = pluginsLocal.length;
                while (i2 < length2) {
                    PluginData pluginData4 = pluginsLocal[i2];
                    if (!Intrinsics.areEqual(pluginData4.getFilePath(), pluginData.getFilePath())) {
                        arrayList2.add(pluginData4);
                    }
                    i2++;
                }
                companion.setKey(PluginManagerKt.PLUGINS_KEY_LOCAL, CollectionsKt.plus((Collection<? extends PluginData>) arrayList2, pluginData));
            }
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }

// Method: unloadPlugin(java.lang.String): void (overload=0, repr=java, evidence=ev_5a0adee558505f059c6b2c3da8636c30bbab5eba62d51cdcae1483cafcc42b56)
    public final void unloadPlugin(String absolutePath) {
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        Log.i(TAG, "Unloading plugin: " + absolutePath);
        final BasePlugin basePlugin = plugins.get(absolutePath);
        if (basePlugin == null) {
            Log.w(TAG, "Couldn't find plugin " + absolutePath);
            return;
        }
        try {
            basePlugin.beforeUnload();
        } catch (Throwable th) {
            Log.e(TAG, "Failed to run beforeUnload " + absolutePath + ": " + Log.getStackTraceString(th));
        }
        synchronized (APIHolder.INSTANCE.getApis()) {
            List<MainAPI> apis = APIHolder.INSTANCE.getApis();
            ArrayList arrayList = new ArrayList();
            for (Object obj : apis) {
                if (Intrinsics.areEqual(((MainAPI) obj).getSourcePlugin(), basePlugin.getFilename())) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                APIHolder.INSTANCE.removePluginMapping((MainAPI) it.next());
            }
            Unit unit = Unit.INSTANCE;
        }
        synchronized (APIHolder.INSTANCE.getAllProviders()) {
            List<MainAPI> allProviders = APIHolder.INSTANCE.getAllProviders();
            final Function1 function1 = new Function1() { // from class: com.lagradost.cloudstream3.plugins.PluginManager$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(PluginManager.unloadPlugin$lambda$1$0(basePlugin, (MainAPI) obj2));
                }
            };
            j$.util.Collection.EL.removeIf(allProviders, new Predicate() { // from class: com.lagradost.cloudstream3.plugins.PluginManager$$ExternalSyntheticLambda15
                public /* synthetic */ Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                public /* synthetic */ Predicate negate() {
                    return Predicate$CC.$default$negate(this);
                }

                public /* synthetic */ Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj2) {
                    return PluginManager.unloadPlugin$lambda$1$1(function1, obj2);
                }
            });
        }
        synchronized (ExtractorApiKt.getExtractorApis()) {
            List<ExtractorApi> extractorApis = ExtractorApiKt.getExtractorApis();
            final Function1 function2 = new Function1() { // from class: com.lagradost.cloudstream3.plugins.PluginManager$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(PluginManager.unloadPlugin$lambda$2$0(basePlugin, (ExtractorApi) obj2));
                }
            };
            j$.util.Collection.EL.removeIf(extractorApis, new Predicate() { // from class: com.lagradost.cloudstream3.plugins.PluginManager$$ExternalSyntheticLambda17
                public /* synthetic */ Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                public /* synthetic */ Predicate negate() {
                    return Predicate$CC.$default$negate(this);
                }

                public /* synthetic */ Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj2) {
                    return PluginManager.unloadPlugin$lambda$2$1(function2, obj2);
                }
            });
        }
        synchronized (VideoClickActionHolder.INSTANCE.getAllVideoClickActions()) {
            List<VideoClickAction> allVideoClickActions = VideoClickActionHolder.INSTANCE.getAllVideoClickActions();
            final Function1 function3 = new Function1() { // from class: com.lagradost.cloudstream3.plugins.PluginManager$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(PluginManager.unloadPlugin$lambda$3$0(basePlugin, (VideoClickAction) obj2));
                }
            };
            j$.util.Collection.EL.removeIf(allVideoClickActions, new Predicate() { // from class: com.lagradost.cloudstream3.plugins.PluginManager$$ExternalSyntheticLambda5
                public /* synthetic */ Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                public /* synthetic */ Predicate negate() {
                    return Predicate$CC.$default$negate(this);
                }

                public /* synthetic */ Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj2) {
                    return PluginManager.unloadPlugin$lambda$3$1(function3, obj2);
                }
            });
        }
        Map<PathClassLoader, BasePlugin> map = classLoaders;
        synchronized (map) {
            Collection<BasePlugin> collectionValues = map.values();
            final Function1 function4 = new Function1() { // from class: com.lagradost.cloudstream3.plugins.PluginManager$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(PluginManager.unloadPlugin$lambda$4$0(basePlugin, (BasePlugin) obj2));
                }
            };
            j$.util.Collection.EL.removeIf(collectionValues, new Predicate() { // from class: com.lagradost.cloudstream3.plugins.PluginManager$$ExternalSyntheticLambda7
                public /* synthetic */ Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                public /* synthetic */ Predicate negate() {
                    return Predicate$CC.$default$negate(this);
                }

                public /* synthetic */ Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj2) {
                    return PluginManager.unloadPlugin$lambda$4$1(function4, obj2);
                }
            });
        }
        Map<String, BasePlugin> map2 = plugins;
        synchronized (map2) {
            map2.remove(absolutePath);
        }
        Map<String, BasePlugin> map3 = urlPlugins;
        synchronized (map3) {
            Collection<BasePlugin> collectionValues2 = map3.values();
            final Function1 function5 = new Function1() { // from class: com.lagradost.cloudstream3.plugins.PluginManager$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(PluginManager.unloadPlugin$lambda$6$0(basePlugin, (BasePlugin) obj2));
                }
            };
            j$.util.Collection.EL.removeIf(collectionValues2, new Predicate() { // from class: com.lagradost.cloudstream3.plugins.PluginManager$$ExternalSyntheticLambda9
                public /* synthetic */ Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                public /* synthetic */ Predicate negate() {
                    return Predicate$CC.$default$negate(this);
                }

                public /* synthetic */ Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj2) {
                    return PluginManager.unloadPlugin$lambda$6$1(function5, obj2);
                }
            });
        }
    }

// Method: unloadPlugin$lambda$1$0(com.lagradost.cloudstream3.plugins.BasePlugin, com.lagradost.cloudstream3.MainAPI): boolean (overload=0, repr=java, evidence=ev_f5fc547f3214f101bbed9c40eeff29aa16e8c981e03a357701ca79426c18f286)
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unloadPlugin$lambda$1$0(BasePlugin basePlugin, MainAPI provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return Intrinsics.areEqual(provider.getSourcePlugin(), basePlugin.getFilename());
    }

// Method: unloadPlugin$lambda$1$1(kotlin.jvm.functions.Function1, java.lang.Object): boolean (overload=0, repr=java, evidence=ev_114b5009a6faa043f5125911f6edf00d74b56b87ce5a0dbea20b4708038f50f6)
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unloadPlugin$lambda$1$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

// Method: unloadPlugin$lambda$2$0(com.lagradost.cloudstream3.plugins.BasePlugin, com.lagradost.cloudstream3.utils.ExtractorApi): boolean (overload=0, repr=java, evidence=ev_43e91971f1636be66da143d0a1d1e19f293af3dd4b71fef2826dddeaa7bc2250)
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unloadPlugin$lambda$2$0(BasePlugin basePlugin, ExtractorApi provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return Intrinsics.areEqual(provider.getSourcePlugin(), basePlugin.getFilename());
    }

// Method: unloadPlugin$lambda$2$1(kotlin.jvm.functions.Function1, java.lang.Object): boolean (overload=0, repr=java, evidence=ev_b67489dba1266052df7d644cdb8e482cb819363c2b40f2c00ffe6a050062aa51)
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unloadPlugin$lambda$2$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

// Method: unloadPlugin$lambda$3$0(com.lagradost.cloudstream3.plugins.BasePlugin, com.lagradost.cloudstream3.actions.VideoClickAction): boolean (overload=0, repr=java, evidence=ev_377f9d500b2049bb13a417c059f81584871d5c88c1275536834a8c0023ffbdf7)
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unloadPlugin$lambda$3$0(BasePlugin basePlugin, VideoClickAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return Intrinsics.areEqual(action.getSourcePlugin(), basePlugin.getFilename());
    }

// Method: unloadPlugin$lambda$3$1(kotlin.jvm.functions.Function1, java.lang.Object): boolean (overload=0, repr=java, evidence=ev_8aca4ad49da0c806262c411b118b4406be1a8d0df264956d4f69d09993318f30)
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unloadPlugin$lambda$3$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

// Method: unloadPlugin$lambda$4$0(com.lagradost.cloudstream3.plugins.BasePlugin, com.lagradost.cloudstream3.plugins.BasePlugin): boolean (overload=0, repr=java, evidence=ev_b7bb809243608f9b48d7ea6b121e30b4074877f689a27f8d44f5785a05c496a0)
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unloadPlugin$lambda$4$0(BasePlugin basePlugin, BasePlugin v) {
        Intrinsics.checkNotNullParameter(v, "v");
        return Intrinsics.areEqual(v, basePlugin);
    }

// Method: unloadPlugin$lambda$4$1(kotlin.jvm.functions.Function1, java.lang.Object): boolean (overload=0, repr=java, evidence=ev_e9db5c5d368a8273311aa2da601930757510e55bd926f2506f6e5f69094bf67e)
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unloadPlugin$lambda$4$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

// Method: unloadPlugin$lambda$6$0(com.lagradost.cloudstream3.plugins.BasePlugin, com.lagradost.cloudstream3.plugins.BasePlugin): boolean (overload=0, repr=java, evidence=ev_ef85052351d064a1054fd8b098eed585e2450e77a4e8c6ef2836ac1b6685003a)
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unloadPlugin$lambda$6$0(BasePlugin basePlugin, BasePlugin v) {
        Intrinsics.checkNotNullParameter(v, "v");
        return Intrinsics.areEqual(v, basePlugin);
    }

// Method: unloadPlugin$lambda$6$1(kotlin.jvm.functions.Function1, java.lang.Object): boolean (overload=0, repr=java, evidence=ev_b4c604c013a86f5dfe2d2f2867b87b944713cf8dd723bd6277ed7f9ae4d790fc)
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unloadPlugin$lambda$6$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }
