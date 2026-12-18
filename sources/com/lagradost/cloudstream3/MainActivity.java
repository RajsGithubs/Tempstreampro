// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_9d68eaa8542456ad2a76cc5001bc5996666a1811dcfb680cefaeab9b6b217c2e
// Class: com.lagradost.cloudstream3.MainActivity

// --- Fields ---
// boolean ANIMATED_OUTLINE = {"type":"boolean","value":false};
// java.lang.String API_NAME_EXTRA_KEY = {"type":"string","value":"API_NAME_EXTRA_KEY"};
// com.lagradost.cloudstream3.MainActivity$Companion Companion;
// java.lang.String FILE_DELETE_KEY = {"type":"string","value":"FILES_TO_DELETE_KEY"};
// java.lang.String TAG = {"type":"string","value":"MAINACT"};
// androidx.activity.result.ActivityResultLauncher<android.content.Intent> activityResultLauncher;
// com.lagradost.cloudstream3.utils.Event<java.lang.Boolean> afterPluginsLoadedEvent;
// com.lagradost.cloudstream3.utils.Event<java.lang.Boolean> afterRepositoryLoadedEvent;
// com.lagradost.cloudstream3.databinding.ActivityMainBinding binding;
// com.lagradost.cloudstream3.utils.Event<java.lang.Boolean> bookmarksUpdatedEvent;
// com.lagradost.cloudstream3.databinding.BottomResultviewPreviewBinding bottomPreviewBinding;
// android.app.Dialog bottomPreviewPopup;
// android.os.Handler gateHandler;
// boolean gateLaunched;
// java.lang.Runnable gateRunnable;
// boolean isLocalList;
// java.lang.String lastError;
// long lastNavTime;
// com.lagradost.cloudstream3.SearchResponse lastPopup;
// kotlinx.coroutines.Job lastPopupJob;
// com.lagradost.cloudstream3.ui.library.LibraryViewModel libraryViewModel;
// com.google.android.gms.cast.framework.SessionManager mSessionManager;
// kotlin.Lazy mSessionManagerListener$delegate;
// com.lagradost.cloudstream3.utils.Event<java.lang.Boolean> mainPluginsLoadedEvent;
// java.lang.String nextSearchQuery;
// kotlinx.coroutines.sync.Mutex pluginsLock;
// com.lagradost.cloudstream3.utils.Event<java.lang.Boolean> reloadAccountEvent;
// com.lagradost.cloudstream3.utils.Event<java.lang.Boolean> reloadHomeEvent;
// com.lagradost.cloudstream3.utils.Event<java.lang.Boolean> reloadLibraryEvent;
// com.lagradost.cloudstream3.ui.result.SyncViewModel syncViewModel;
// com.lagradost.cloudstream3.ui.result.ResultViewModel2 viewModel;

// --- Inner Classes ---
// com.lagradost.cloudstream3.MainActivity.Companion
// com.lagradost.cloudstream3.MainActivity.SessionManagerListenerImpl
// com.lagradost.cloudstream3.MainActivity.TvFocus
// com.lagradost.cloudstream3.MainActivity.AnonymousClass1
// com.lagradost.cloudstream3.MainActivity.AnonymousClass10
// com.lagradost.cloudstream3.MainActivity.AnonymousClass12
// com.lagradost.cloudstream3.MainActivity.AnonymousClass14
// com.lagradost.cloudstream3.MainActivity.AnonymousClass15
// com.lagradost.cloudstream3.MainActivity.AnonymousClass16
// com.lagradost.cloudstream3.MainActivity.AnonymousClass18
// com.lagradost.cloudstream3.MainActivity.AnonymousClass19
// com.lagradost.cloudstream3.MainActivity.AnonymousClass30
// com.lagradost.cloudstream3.MainActivity.AnonymousClass31
// com.lagradost.cloudstream3.MainActivity.AnonymousClass9
// com.lagradost.cloudstream3.MainActivity.AnonymousClass2
// com.lagradost.cloudstream3.MainActivity.AnonymousClass1
// com.lagradost.cloudstream3.MainActivity.AnonymousClass2

// Method: $r8$lambda$AEixwxZbMSAXEh2s8y08GxZuSl4(com.lagradost.cloudstream3.MainActivity, androidx.navigation.NavController, android.view.MenuItem): boolean (overload=0, repr=smali, evidence=ev_3afbfef41a14eae94436aa72b9df73bd8712fcaf91bc04efb0953276bc7b8da0)
.method public static synthetic $r8$lambda$AEixwxZbMSAXEh2s8y08GxZuSl4(Lcom/lagradost/cloudstream3/MainActivity;Landroidx/navigation/NavController;Landroid/view/MenuItem;)Z
    .registers 3

    invoke-static {p0, p1, p2}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$18$0(Lcom/lagradost/cloudstream3/MainActivity;Landroidx/navigation/NavController;Landroid/view/MenuItem;)Z

    move-result p0

    return p0
.end method

// Method: $r8$lambda$CsrhwcjrZOiO_hxesCPbkABKYH0(com.lagradost.cloudstream3.MainActivity, android.content.DialogInterface): void (overload=0, repr=smali, evidence=ev_07c691dfd43675316b5aa49fdf27b9e0b2606e3ba40ee99d954ec0a362b13f9c)
.method public static synthetic $r8$lambda$CsrhwcjrZOiO_hxesCPbkABKYH0(Lcom/lagradost/cloudstream3/MainActivity;Landroid/content/DialogInterface;)V
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/MainActivity;->showPreviewPopupDialog$lambda$0$0(Lcom/lagradost/cloudstream3/MainActivity;Landroid/content/DialogInterface;)V

    return-void
.end method

// Method: $r8$lambda$FVsU5BxQk8_OFVynYM_k0s_19go(): kotlin.Unit (overload=0, repr=smali, evidence=ev_a5f633163f6d455fba2faf5cadf7c23203c34ab22f233b64646a98bd3ca1b627)
.method public static synthetic $r8$lambda$FVsU5BxQk8_OFVynYM_k0s_19go()Lkotlin/Unit;
    .registers 1

    invoke-static {}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$14$1$0$4()Lkotlin/Unit;

    move-result-object v0

    return-object v0
.end method

// Method: $r8$lambda$KxamWKI4kwSeGgh1UJydkBHCN5A(com.lagradost.cloudstream3.MainActivity, int): kotlin.Unit (overload=0, repr=smali, evidence=ev_e29cd8ed1ba1cd3b27de2eb307b2fca2d3340ec861f779f95d65bb8636b657b0)
.method public static synthetic $r8$lambda$KxamWKI4kwSeGgh1UJydkBHCN5A(Lcom/lagradost/cloudstream3/MainActivity;I)Lkotlin/Unit;
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$14$1$0$2(Lcom/lagradost/cloudstream3/MainActivity;I)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

// Method: $r8$lambda$O1K1YVbgV_WcbFEV9sAg8tkt3Xs(com.lagradost.cloudstream3.MainActivity, android.widget.ImageView, android.view.View): void (overload=0, repr=smali, evidence=ev_0715d7aa0fd67fc5a57032d33c9eff5fc261eeaff744ad39e4c8507d6d084d3d)
.method public static synthetic $r8$lambda$O1K1YVbgV_WcbFEV9sAg8tkt3Xs(Lcom/lagradost/cloudstream3/MainActivity;Landroid/widget/ImageView;Landroid/view/View;)V
    .registers 3

    invoke-static {p0, p1, p2}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$setSubscribeStatus$lambda$13$0(Lcom/lagradost/cloudstream3/MainActivity;Landroid/widget/ImageView;Landroid/view/View;)V

    return-void
.end method

// Method: $r8$lambda$QOfzAj6DLEPj0xizc__27z4Czfw(android.widget.ImageView, com.lagradost.cloudstream3.MainActivity, java.lang.Boolean): kotlin.Unit (overload=0, repr=smali, evidence=ev_92c6ad5028f263f68c184a3fb348db26f94493d0bd178af092f1fc1d2b6ca777)
.method public static synthetic $r8$lambda$QOfzAj6DLEPj0xizc__27z4Czfw(Landroid/widget/ImageView;Lcom/lagradost/cloudstream3/MainActivity;Ljava/lang/Boolean;)Lkotlin/Unit;
    .registers 3

    invoke-static {p0, p1, p2}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$setSubscribeStatus$lambda$13$0$0(Landroid/widget/ImageView;Lcom/lagradost/cloudstream3/MainActivity;Ljava/lang/Boolean;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

// Method: $r8$lambda$RUVZarS9R2O7Nfsi7pOW8eiJXvo(com.lagradost.cloudstream3.MainActivity, android.content.SharedPreferences, com.lagradost.cloudstream3.utils.BackPressedCallbackHelper$CallbackHelper): kotlin.Unit (overload=0, repr=smali, evidence=ev_f8848725ade35c16064606546deba0346e61e61304574a349d750686f853dc3d)
.method public static synthetic $r8$lambda$RUVZarS9R2O7Nfsi7pOW8eiJXvo(Lcom/lagradost/cloudstream3/MainActivity;Landroid/content/SharedPreferences;Lcom/lagradost/cloudstream3/utils/BackPressedCallbackHelper$CallbackHelper;)Lkotlin/Unit;
    .registers 3

    invoke-static {p0, p1, p2}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$15$1(Lcom/lagradost/cloudstream3/MainActivity;Landroid/content/SharedPreferences;Lcom/lagradost/cloudstream3/utils/BackPressedCallbackHelper$CallbackHelper;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

// Method: $r8$lambda$TRvfEKfdV8A1ihIP2Mka_FBC4g4(com.lagradost.cloudstream3.MainActivity, android.view.View): void (overload=0, repr=smali, evidence=ev_e4113d9328b421e3bcfaae49973340a78f094e32603d203c371f8e9c7142830f)
.method public static synthetic $r8$lambda$TRvfEKfdV8A1ihIP2Mka_FBC4g4(Lcom/lagradost/cloudstream3/MainActivity;Landroid/view/View;)V
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$18$2(Lcom/lagradost/cloudstream3/MainActivity;Landroid/view/View;)V

    return-void
.end method

// Method: $r8$lambda$awcox0DM2SaX5p74C4ZaSWMHV7Q(android.widget.ImageView, android.widget.LinearLayout, com.lagradost.cloudstream3.utils.DataStoreHelper$Account): kotlin.Unit (overload=0, repr=smali, evidence=ev_b691ef8159f9ab3464a0bb0d615132a58fab8f274f0253c9411a7d21ae1c6d52)
.method public static synthetic $r8$lambda$awcox0DM2SaX5p74C4ZaSWMHV7Q(Landroid/widget/ImageView;Landroid/widget/LinearLayout;Lcom/lagradost/cloudstream3/utils/DataStoreHelper$Account;)Lkotlin/Unit;
    .registers 3

    invoke-static {p0, p1, p2}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$18$3(Landroid/widget/ImageView;Landroid/widget/LinearLayout;Lcom/lagradost/cloudstream3/utils/DataStoreHelper$Account;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

// Method: $r8$lambda$ccfvSElCyxxhiYbMnopELnz2m24(com.lagradost.cloudstream3.MainActivity, android.view.View): void (overload=0, repr=smali, evidence=ev_932ccbb0edcbcc2170390eef9892434deba0bd8609243929ff135ac3de58bfef)
.method public static synthetic $r8$lambda$ccfvSElCyxxhiYbMnopELnz2m24(Lcom/lagradost/cloudstream3/MainActivity;Landroid/view/View;)V
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$14$1$4(Lcom/lagradost/cloudstream3/MainActivity;Landroid/view/View;)V

    return-void
.end method

// Method: $r8$lambda$gZZuBeGoSJts9weA6ajtKwF3PpI(com.lagradost.cloudstream3.MainActivity, android.view.View): void (overload=0, repr=smali, evidence=ev_2e554d7355842725d406c46de3e4bb63b6fa63b3906683d0a4f44167460e32a3)
.method public static synthetic $r8$lambda$gZZuBeGoSJts9weA6ajtKwF3PpI(Lcom/lagradost/cloudstream3/MainActivity;Landroid/view/View;)V
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$14$1$0(Lcom/lagradost/cloudstream3/MainActivity;Landroid/view/View;)V

    return-void
.end method

// Method: $r8$lambda$k0crhA4fDw0H_xQhIFYgVg1owwY(com.lagradost.cloudstream3.MainActivity): kotlin.Unit (overload=0, repr=smali, evidence=ev_71e6020190fc09adf220a178a9a999a6553985bc2f2c0aee1dad4dc06791d647)
.method public static synthetic $r8$lambda$k0crhA4fDw0H_xQhIFYgVg1owwY(Lcom/lagradost/cloudstream3/MainActivity;)Lkotlin/Unit;
    .registers 1

    invoke-static {p0}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$3$1(Lcom/lagradost/cloudstream3/MainActivity;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

// Method: $r8$lambda$m9wKcQs_CiKxhIz4vluYfJUnRMw(com.lagradost.cloudstream3.ui.result.ResultData, android.view.View): void (overload=0, repr=smali, evidence=ev_8a3aea66ff1a9de9cecc1b45c785f9c77f6cc7730fcda56e433a9cbc78758e49)
.method public static synthetic $r8$lambda$m9wKcQs_CiKxhIz4vluYfJUnRMw(Lcom/lagradost/cloudstream3/ui/result/ResultData;Landroid/view/View;)V
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$14$1$3(Lcom/lagradost/cloudstream3/ui/result/ResultData;Landroid/view/View;)V

    return-void
.end method

// Method: $r8$lambda$n_7261YZK4UvFyHaJ5fQr3fVzXU(com.lagradost.cloudstream3.MainActivity, int): kotlin.Unit (overload=0, repr=smali, evidence=ev_9b0afc4e462c723947af988638690ace32fc0e691dc05a1ea83e092cb4033ad4)
.method public static synthetic $r8$lambda$n_7261YZK4UvFyHaJ5fQr3fVzXU(Lcom/lagradost/cloudstream3/MainActivity;I)Lkotlin/Unit;
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$14$1$0$5(Lcom/lagradost/cloudstream3/MainActivity;I)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

// Method: $r8$lambda$vZXQrB9rbfkdl5aGG4cteHvI7Qk(android.content.DialogInterface, int): void (overload=0, repr=smali, evidence=ev_15e4a7fcbda9ef97007c40657d2e9e36848a0f899c76c179456964a5088de073)
.method public static synthetic $r8$lambda$vZXQrB9rbfkdl5aGG4cteHvI7Qk(Landroid/content/DialogInterface;I)V
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$10$1(Landroid/content/DialogInterface;I)V

    return-void
.end method

// Method: $r8$lambda$zgrEG3SZh9AwUGCkuZk83_UQ2Uw(androidx.appcompat.app.AlertDialog$Builder, android.content.DialogInterface, int): void (overload=0, repr=smali, evidence=ev_5c02af16834d23ea5d1ad7458d3c27194a6ddd966e4b6670e571991adfaca5b9)
.method public static synthetic $r8$lambda$zgrEG3SZh9AwUGCkuZk83_UQ2Uw(Landroidx/appcompat/app/AlertDialog$Builder;Landroid/content/DialogInterface;I)V
    .registers 3

    invoke-static {p0, p1, p2}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$10$0(Landroidx/appcompat/app/AlertDialog$Builder;Landroid/content/DialogInterface;I)V

    return-void
.end method

// Method: <clinit>(): void (overload=0, repr=null, evidence=ev_e9144124c3944cc2c7af81fd15d7d9619d24a9870fd10c5cfc619bea1a047b13)
// [unavailable]

// Method: <init>(): void (overload=0, repr=null, evidence=ev_5a8462443449793d4ea90fd8bf9393ea1cfa4a14a2bdd87c0266ed8a3297d3b4)
// [unavailable]

// Method: applyRemoteConfig(): void (overload=0, repr=java, evidence=ev_0adec4ab82b95a5243ee205b82bc21b6dfff4d29acaafc8212bf00b7999e08a8)
    /* JADX INFO: Access modifiers changed from: private */
    public final void applyRemoteConfig() {
        if (isFinishing() || isDestroyed() || this.gateLaunched) {
            return;
        }
        MainActivity mainActivity = this;
        PluginPopupGuard.INSTANCE.setEnabled(RemoteConfig.INSTANCE.current(mainActivity).flag("block_plugin_popups", true));
        WaveDefaults.INSTANCE.apply(mainActivity);
        MainActivity mainActivity2 = this;
        if (RemoteUi.INSTANCE.showBlockIfNeeded(mainActivity2) || WaveUpdater.check$default(WaveUpdater.INSTANCE, mainActivity2, false, 2, null)) {
            return;
        }
        RemoteUi.INSTANCE.showAnnouncementIfNeeded(mainActivity2);
    }

// Method: checkGithubConnectivity(kotlin.coroutines.Continuation<? super java.lang.Boolean>): java.lang.Object (overload=0, repr=java, evidence=ev_bfb4a706b62aeea478c225e05e197b255a3c188be593b15921b8ed3e9e8997e1)
    public final Object checkGithubConnectivity(Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(true);
    }

// Method: dispatchKeyEvent(android.view.KeyEvent): boolean (overload=0, repr=java, evidence=ev_2d2e2957d2940a7faf11f2ba6386e471118d90c7b88f762514d77dcd828bcab6)
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Boolean boolDispatchKeyEvent = CommonActivity.INSTANCE.dispatchKeyEvent(this, event);
        return boolDispatchKeyEvent != null ? boolDispatchKeyEvent.booleanValue() : super.dispatchKeyEvent(event);
    }

// Method: gateRunnable$lambda$0(com.lagradost.cloudstream3.MainActivity): void (overload=0, repr=java, evidence=ev_92db803b9202c7831538c98c6d56acbd9681716b4b4b61db3befee06a6f7fdd4)
    static final void gateRunnable$lambda$0(MainActivity mainActivity) {
        if (mainActivity.triggerAdGate()) {
            mainActivity.gateLaunched = true;
        }
    }

// Method: getBinding(): com.lagradost.cloudstream3.databinding.ActivityMainBinding (overload=0, repr=java, evidence=ev_1ae3a2595bbe7784b8979fa65274924474d99367a2241e509540c476b35aef06)
    public final ActivityMainBinding getBinding() {
        return this.binding;
    }

// Method: getLastPopup(): com.lagradost.cloudstream3.SearchResponse (overload=0, repr=java, evidence=ev_6b8c65d0c78ceb93b2b2a9c9e5dbddbd42f4915fdb1f803eea3f19bbaefab37c)
    public final SearchResponse getLastPopup() {
        return this.lastPopup;
    }

// Method: getLastPopupJob(): kotlinx.coroutines.Job (overload=0, repr=java, evidence=ev_e47855e8afb1bc0bfba50df7c335a3f9bb919ca3285512332bbd58a312177eab)
    public final Job getLastPopupJob() {
        return this.lastPopupJob;
    }

// Method: getMSessionManager(): com.google.android.gms.cast.framework.SessionManager (overload=0, repr=java, evidence=ev_38e0ce701b04b62946d760e2e2317bd660ee9ed4d42e9e58a08df3c4ab51015b)
    public final SessionManager getMSessionManager() {
        return this.mSessionManager;
    }

// Method: getMSessionManagerListener(): com.google.android.gms.cast.framework.SessionManagerListener<com.google.android.gms.cast.framework.Session> (overload=0, repr=java, evidence=ev_acb111df19babf7555a0eff5addb549fc50216dbd945096595edc409b013f2ee)
    private final SessionManagerListener<Session> getMSessionManagerListener() {
        return (SessionManagerListener) this.mSessionManagerListener.getValue();
    }

// Method: getSyncViewModel(): com.lagradost.cloudstream3.ui.result.SyncViewModel (overload=0, repr=java, evidence=ev_190ec4e7d3833a018c919cf11ca5b8dcbe4ee89f3587b028b866a0f2c0d664fe)
    public final SyncViewModel getSyncViewModel() {
        SyncViewModel syncViewModel = this.syncViewModel;
        if (syncViewModel != null) {
            return syncViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("syncViewModel");
        return null;
    }

// Method: getSystemService(java.lang.String): java.lang.Object (overload=0, repr=java, evidence=ev_d439786ded2e5d41417abdb0a6873c8e780d52c785c929547575f0ae260ef12a)
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual(name, "window")) {
            PluginPopupGuard.INSTANCE.onWindowServiceRequested(this);
        }
        return super.getSystemService(name);
    }

// Method: getViewModel(): com.lagradost.cloudstream3.ui.result.ResultViewModel2 (overload=0, repr=java, evidence=ev_d9d90dc0bec320190bff32508b11372b5567e33bf3d619fd90be3c7490a06345)
    public final ResultViewModel2 getViewModel() {
        ResultViewModel2 resultViewModel2 = this.viewModel;
        if (resultViewModel2 != null) {
            return resultViewModel2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

// Method: handleAppIntent(android.content.Intent): void (overload=0, repr=java, evidence=ev_1cdc53126df29e4152a8a142669ec44dacb1f4f823ecd7e98e19e03a94990b58)
    private final void handleAppIntent(Intent intent) {
        if (intent == null) {
            return;
        }
        String dataString = intent.getDataString();
        AppContextUtils.INSTANCE.loadCache(this);
        INSTANCE.handleAppIntentUrl(this, dataString, false, intent.getExtras());
    }

// Method: hidePreviewPopupDialog(): void (overload=0, repr=java, evidence=ev_d8a5dedc0ea10cba91e89ca18f74b81d4407e325738ef2ca7c5f4e305c4d0498)
    private final void hidePreviewPopupDialog() {
        UIHelper.INSTANCE.dismissSafe(this.bottomPreviewPopup, this);
        Job job = this.lastPopupJob;
        if (job != null) {
            Job.CC.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.lastPopupJob = null;
        this.bottomPreviewPopup = null;
        this.bottomPreviewBinding = null;
    }

// Method: isLocalList(): boolean (overload=0, repr=java, evidence=ev_173a1545769be701e3a5a88df9cc30825b9fbf09db168eac80af943eaad006a7)
    /* JADX INFO: renamed from: isLocalList, reason: from getter */
    public final boolean getIsLocalList() {
        return this.isLocalList;
    }

// Method: loadPopup(com.lagradost.cloudstream3.SearchResponse, boolean): void (overload=0, repr=java, evidence=ev_cda095e7d90c4ae34ebab6be8ec37f205f9a59c06b574377c83103115199b92f)
    public final void loadPopup(SearchResponse result, boolean load) {
        Job jobLoadSmall;
        Intrinsics.checkNotNullParameter(result, "result");
        this.lastPopup = result;
        String strSyncName = getSyncViewModel().syncName(result.getApiName());
        if ((result instanceof SyncAPI.LibraryItem) && strSyncName != null) {
            this.isLocalList = false;
            getSyncViewModel().setSync(strSyncName, ((SyncAPI.LibraryItem) result).getSyncId());
            getSyncViewModel().updateMetaAndUser();
        } else {
            this.isLocalList = true;
            getSyncViewModel().clear();
        }
        Job job = this.lastPopupJob;
        if (job != null) {
            Job.CC.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (!load) {
            jobLoadSmall = getViewModel().loadSmall(result);
        } else {
            jobLoadSmall = getViewModel().load(this, result.getUrl(), result.getApiName(), false, AppContextUtils.INSTANCE.getApiDubstatusSettings(this).contains(DubStatus.Dubbed) ? DubStatus.Dubbed : DubStatus.Subbed, null, (64 & 64) != 0);
        }
        this.lastPopupJob = jobLoadSmall;
    }

// Method: loadPopup$default(com.lagradost.cloudstream3.MainActivity, com.lagradost.cloudstream3.SearchResponse, boolean, int, java.lang.Object): void (overload=0, repr=java, evidence=ev_fd77b135cd8f31b87999db25ce5e05384a6bce1836040763a03363519e536e17)
    public static /* synthetic */ void loadPopup$default(MainActivity mainActivity, SearchResponse searchResponse, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        mainActivity.loadPopup(searchResponse, z);
    }

// Method: m8415$r8$lambda$6ipLCoR4Cr3SrywJ3bGYUky8L4(com.lagradost.cloudstream3.MainActivity, androidx.navigation.NavController, android.view.MenuItem): boolean (overload=0, repr=smali, evidence=ev_cdb993bf25f8f9ee1a00aa492bc651d1fe78448d638cc5ad4b1d794a3def2b50)
.method public static synthetic $r8$lambda$6ipLCoR-4Cr3SrywJ3bGYUky8L4(Lcom/lagradost/cloudstream3/MainActivity;Landroidx/navigation/NavController;Landroid/view/MenuItem;)Z
    .registers 3

    invoke-static {p0, p1, p2}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$16$0(Lcom/lagradost/cloudstream3/MainActivity;Landroidx/navigation/NavController;Landroid/view/MenuItem;)Z

    move-result p0

    return p0
.end method

// Method: m8416$r8$lambda$U8sC1X183yGdY6y3STMUHvi4_w(com.lagradost.cloudstream3.MainActivity, android.view.View): void (overload=0, repr=smali, evidence=ev_45e43732cd35d87e6f9f9aa024b1a1b45163fe05cf29a7d6566f3adc1fbb526e)
.method public static synthetic $r8$lambda$U8sC1X183yGdY6y3STMUHvi-4_w(Lcom/lagradost/cloudstream3/MainActivity;Landroid/view/View;)V
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$14$1$2(Lcom/lagradost/cloudstream3/MainActivity;Landroid/view/View;)V

    return-void
.end method

// Method: m8417$r8$lambda$VSF_oaW3hce1VBWQR9BabpT3O8(com.lagradost.cloudstream3.MainActivity): kotlinx.coroutines.Job (overload=0, repr=smali, evidence=ev_57a9184138ba958df307117b54d1361ae1971d74059b679207d455d78c2b86f0)
.method public static synthetic $r8$lambda$VSF_oaW3hce1VBWQ-R9BabpT3O8(Lcom/lagradost/cloudstream3/MainActivity;)Lkotlinx/coroutines/Job;
    .registers 1

    invoke-static {p0}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$3$0(Lcom/lagradost/cloudstream3/MainActivity;)Lkotlinx/coroutines/Job;

    move-result-object p0

    return-object p0
.end method

// Method: m8418$r8$lambda$Z9hIXVoiGKJH9g0Zw_bOpSROjI(com.lagradost.cloudstream3.databinding.BottomResultviewPreviewBinding, java.lang.Boolean): kotlin.Unit (overload=0, repr=smali, evidence=ev_585288a7dc1b7b799d1164a4062ebf421e3333a93520f44cb4ff7aeb5de53689)
.method public static synthetic $r8$lambda$Z9hIXVoiGK-JH9g0Zw_bOpSROjI(Lcom/lagradost/cloudstream3/databinding/BottomResultviewPreviewBinding;Ljava/lang/Boolean;)Lkotlin/Unit;
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$14$1$1(Lcom/lagradost/cloudstream3/databinding/BottomResultviewPreviewBinding;Ljava/lang/Boolean;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

// Method: m8419$r8$lambda$fp0vxJPdGnyrg7rbRTKMXk98GI(com.lagradost.cloudstream3.MainActivity, java.lang.Boolean): kotlin.Unit (overload=0, repr=smali, evidence=ev_7db0854b3d172f8ed0c5d28a59aa94bfd87a462d9bd82ffb6906f2abf92bfa2d)
.method public static synthetic $r8$lambda$fp0-vxJPdGnyrg7rbRTKMXk98GI(Lcom/lagradost/cloudstream3/MainActivity;Ljava/lang/Boolean;)Lkotlin/Unit;
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$14$1$2$0(Lcom/lagradost/cloudstream3/MainActivity;Ljava/lang/Boolean;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

// Method: m8420$r8$lambda$k_fqAGhPNOBIp6kU90Ju8kKWb0(): kotlin.Unit (overload=0, repr=smali, evidence=ev_34735a5737a7a6ccce9541c9072f5098f8391094b472a8e0f0c1195f73962953)
.method public static synthetic $r8$lambda$k_fqAGh-PNOBIp6kU90Ju8kKWb0()Lkotlin/Unit;
    .registers 1

    invoke-static {}, Lcom/lagradost/cloudstream3/MainActivity;->onCreate$lambda$14$1$0$1()Lkotlin/Unit;

    move-result-object v0

    return-object v0
.end method

// Method: mSessionManagerListener_delegate$lambda$0(com.lagradost.cloudstream3.MainActivity): com.lagradost.cloudstream3.MainActivity$SessionManagerListenerImpl (overload=0, repr=java, evidence=ev_985ae7c3e6b76f5cff3ab5dfa7b2a3e5317b3d0670f1e0afd56a48f197bc16a0)
    static final SessionManagerListenerImpl mSessionManagerListener_delegate$lambda$0(MainActivity mainActivity) {
        return mainActivity.new SessionManagerListenerImpl();
    }

// Method: matchDestination(androidx.navigation.NavDestination, int): boolean (overload=0, repr=java, evidence=ev_293796732bfbf664d7e2972477b398d89c171bfabaeeb1253adae2552abeb46a)
    private final boolean matchDestination(NavDestination navDestination, int i) {
        Iterator<NavDestination> it = NavDestination.INSTANCE.getHierarchy(navDestination).iterator();
        while (it.hasNext()) {
            if (it.next().getId() == i) {
                return true;
            }
        }
        return false;
    }

// Method: onAllPluginsLoaded(boolean): void (overload=0, repr=java, evidence=ev_a338b1daf4771ffe7b0139a6ce84ef93f8cdb3eefecc465dba8109c9591c9dfa)
    /* JADX INFO: Access modifiers changed from: private */
    public final void onAllPluginsLoaded(boolean success) {
        Coroutines.INSTANCE.ioSafe(this, new AnonymousClass1(null));
    }

// Method: onAllPluginsLoaded$default(com.lagradost.cloudstream3.MainActivity, boolean, int, java.lang.Object): void (overload=0, repr=java, evidence=ev_76d5bbc9a50f54b5321db287b0699a475d9667eac51308cce9e8583ffe504f0e)
    static /* synthetic */ void onAllPluginsLoaded$default(MainActivity mainActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        mainActivity.onAllPluginsLoaded(z);
    }

// Method: onAuthenticationError(): void (overload=0, repr=java, evidence=ev_6c9365a8310117fd274ef50c58470d20cac8f05b6dadad0116e5ce4dfe467300)
    @Override // com.lagradost.cloudstream3.utils.BiometricAuthenticator.BiometricCallback
    public void onAuthenticationError() {
        finish();
    }

// Method: onAuthenticationSuccess(): void (overload=0, repr=java, evidence=ev_a646e68ef633afad6b83602ac26d66ca2ede2be8c7ae9c12e82e2001d10cf522)
    @Override // com.lagradost.cloudstream3.utils.BiometricAuthenticator.BiometricCallback
    public void onAuthenticationSuccess() {
        FragmentContainerView fragmentContainerView;
        ActivityMainBinding activityMainBinding = this.binding;
        if (activityMainBinding == null || (fragmentContainerView = activityMainBinding.navHostFragment) == null) {
            return;
        }
        fragmentContainerView.setVisibility(0);
    }

// Method: onColorSelected(int, int): void (overload=0, repr=java, evidence=ev_cf2e7570d2c8d7b47d09953365646c790d971f0c96d9a0c4c01dd3edaa542568)
    @Override // com.jaredrummler.android.colorpicker.ColorPickerDialogListener
    public void onColorSelected(int dialogId, int color) {
        CommonActivity.INSTANCE.getOnColorSelectedEvent().invoke(new Pair<>(Integer.valueOf(dialogId), Integer.valueOf(color)));
    }

// Method: onConfigurationChanged(android.content.res.Configuration): void (overload=0, repr=java, evidence=ev_e3f937903f5bc1ea7bd18f61fd6aea44f47498eee651267c6a431ab5760af06d)
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        CommonActivity.INSTANCE.updateLocale(this);
        CommonActivity.INSTANCE.updateTheme(this);
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
        Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        NavDestination currentDestination = ((NavHostFragment) fragmentFindFragmentById).getNavController().getCurrentDestination();
        if (currentDestination != null) {
            updateNavBar(currentDestination);
        }
    }

// Method: onCreate(android.os.Bundle): void (overload=0, repr=java, evidence=ev_ed09d57db8ca2a1f6bd278195d2516ff83b858f984d1bb6885ff00b92e9f9313)
    /* JADX WARN: Code duplicated, block: B:104:0x0419  */
    /* JADX WARN: Code duplicated, block: B:105:0x0420  */
    /* JADX WARN: Code duplicated, block: B:108:0x0472  */
    /* JADX WARN: Code duplicated, block: B:110:0x0484  */
    /* JADX WARN: Code duplicated, block: B:112:0x04af  */
    /* JADX WARN: Code duplicated, block: B:115:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:116:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:118:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:125:0x04da  */
    /* JADX WARN: Code duplicated, block: B:128:0x051b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0528 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x052a  */
    /* JADX WARN: Code duplicated, block: B:134:0x0539  */
    /* JADX WARN: Code duplicated, block: B:137:0x0544  */
    /* JADX WARN: Code duplicated, block: B:140:0x054d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0550  */
    /* JADX WARN: Code duplicated, block: B:144:0x0557  */
    /* JADX WARN: Code duplicated, block: B:145:0x055a  */
    /* JADX WARN: Code duplicated, block: B:149:0x056d  */
    /* JADX WARN: Code duplicated, block: B:168:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:170:0x05e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:179:0x0655  */
    /* JADX WARN: Code duplicated, block: B:180:0x0656 A[Catch: Exception -> 0x0664, TRY_LEAVE, TryCatch #7 {Exception -> 0x0664, blocks: (B:177:0x064b, B:180:0x0656), top: B:226:0x064b }] */
    /* JADX WARN: Code duplicated, block: B:185:0x0669  */
    /* JADX WARN: Code duplicated, block: B:191:0x068f  */
    /* JADX WARN: Code duplicated, block: B:192:0x0691 A[Catch: Exception -> 0x06a1, TRY_LEAVE, TryCatch #10 {Exception -> 0x06a1, blocks: (B:189:0x0689, B:192:0x0691), top: B:231:0x0689 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x06ae A[Catch: Exception -> 0x06d3, TryCatch #8 {Exception -> 0x06d3, blocks: (B:186:0x0677, B:197:0x06a4, B:199:0x06ae, B:200:0x06b4, B:202:0x06bd, B:204:0x06c6), top: B:228:0x0677 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x06b4 A[Catch: Exception -> 0x06d3, TryCatch #8 {Exception -> 0x06d3, blocks: (B:186:0x0677, B:197:0x06a4, B:199:0x06ae, B:200:0x06b4, B:202:0x06bd, B:204:0x06c6), top: B:228:0x0677 }] */
    /* JADX WARN: Code duplicated, block: B:235:0x0540 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:73:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:74:0x02af A[Catch: Exception -> 0x02bd, TRY_LEAVE, TryCatch #3 {Exception -> 0x02bd, blocks: (B:71:0x02a4, B:74:0x02af), top: B:218:0x02a4 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:86:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:87:0x0302  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) throws DebugException {
        int i;
        int i2;
        String message;
        ActivityMainBinding activityMainBindingBind;
        int i3;
        int i4;
        int i5;
        DataStore dataStore;
        Object value;
        final NavController navController;
        ColorStateList colorStateListValueOf;
        ActivityMainBinding activityMainBinding;
        ActivityMainBinding activityMainBinding2;
        ActivityMainBinding activityMainBinding3;
        ActivityMainBinding activityMainBinding4;
        NavigationRailView navigationRailView;
        char c;
        ActivityMainBinding activityMainBinding5;
        BottomNavigationView bottomNavigationView;
        ActivityMainBinding activityMainBinding6;
        NavigationRailView navigationRailView2;
        DataStore dataStore2;
        Object value2;
        String str;
        DataStore dataStore3;
        Object obj;
        Object obj2;
        String string;
        String string2;
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        View viewFindViewById4;
        ActivityMainBinding activityMainBinding7;
        View viewFindViewById5;
        int i6;
        Integer[] numArr;
        int i7;
        Integer num;
        View view;
        Integer num2;
        int iIntValue;
        View viewFindViewById6;
        NavigationRailView navigationRailView3;
        NavigationRailView navigationRailView4;
        final LinearLayout linearLayout;
        CardView cardView;
        BottomNavigationView bottomNavigationView2;
        BottomNavigationView bottomNavigationView3;
        String string3;
        BiometricPrompt.PromptInfo promptInfo;
        ActivityMainBinding activityMainBinding8;
        FragmentContainerView fragmentContainerView;
        BiometricPrompt biometricPrompt;
        FrameLayout frameLayout;
        MainActivity mainActivity = this;
        PluginPopupGuard.INSTANCE.watchFragments(mainActivity);
        MainActivity mainActivity2 = this;
        RequestsHelperKt.initClient(MainActivityKt.getApp(), mainActivity2, false);
        RequestsHelperKt.initClient(MainActivityKt.getInsecureApp(), mainActivity2, true);
        final SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(mainActivity2);
        INSTANCE.setLastError(mainActivity2);
        SettingsJson settingsJson = new SettingsJson(false, 1, null);
        settingsJson.setEnableAdult(defaultSharedPreferences.getBoolean(getString(R.string.enable_nsfw_on_providers_key), false));
        MainAPI.INSTANCE.setSettingsForProvider(settingsJson);
        MainActivity mainActivity3 = this;
        CommonActivity.INSTANCE.loadThemes(mainActivity3);
        UIHelper.INSTANCE.enableEdgeToEdgeCompat(mainActivity3);
        UIHelper.INSTANCE.setNavigationBarColorCompat(mainActivity3, R.attr.primaryGrayBackground);
        CommonActivity.INSTANCE.updateLocale(mainActivity2);
        super.onCreate(savedInstanceState);
        try {
            if (AppContextUtils.INSTANCE.isCastApiAvailable(this)) {
                Task<CastContext> sharedInstance = CastContext.getSharedInstance(this, new Executor() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda11
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        runnable.run();
                    }
                });
                final Function1 function1 = new Function1() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return MainActivity.onCreate$lambda$1(this.f$0, (CastContext) obj3);
                    }
                };
                sharedInstance.addOnSuccessListener(new OnSuccessListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda3
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj3) {
                        function1.invoke(obj3);
                    }
                });
            }
        } catch (Throwable th) {
            ArchComponentExtKt.logError(th);
        }
        getWindow().setSoftInputMode(3);
        Globals.INSTANCE.updateTv(mainActivity2);
        ArchComponentExtKt.safe(new Function0() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainActivity.onCreate$lambda$3(this.f$0);
            }
        });
        try {
            i2 = 6;
            try {
                if (Globals.INSTANCE.isLayout(6)) {
                    try {
                        ActivityMainTvBinding activityMainTvBindingInflate = ActivityMainTvBinding.inflate(getLayoutInflater(), null, false);
                        Intrinsics.checkNotNullExpressionValue(activityMainTvBindingInflate, "inflate(...)");
                        setContentView(activityMainTvBindingInflate.getRoot());
                        Globals.INSTANCE.isLayout(2);
                        ImageView focusOutline = activityMainTvBindingInflate.focusOutline;
                        i = 1;
                        try {
                            Intrinsics.checkNotNullExpressionValue(focusOutline, "focusOutline");
                            focusOutline.setVisibility(8);
                            if (Globals.INSTANCE.isLayout(2)) {
                                i3 = 2;
                                final List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.home_preview_info_btt), Integer.valueOf(R.id.home_preview_hidden_next_focus), Integer.valueOf(R.id.home_preview_hidden_prev_focus), Integer.valueOf(R.id.result_play_movie_button), Integer.valueOf(R.id.result_play_series_button), Integer.valueOf(R.id.result_resume_series_button), Integer.valueOf(R.id.result_play_trailer_button), Integer.valueOf(R.id.result_bookmark_Button), Integer.valueOf(R.id.result_favorite_Button), Integer.valueOf(R.id.result_subscribe_Button), Integer.valueOf(R.id.result_search_Button), Integer.valueOf(R.id.result_episodes_show_button)});
                                activityMainTvBindingInflate.getRoot().getViewTreeObserver().addOnGlobalFocusChangeListener(new ViewTreeObserver.OnGlobalFocusChangeListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda5
                                    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
                                    public final void onGlobalFocusChanged(View view2, View view3) {
                                        MainActivity.onCreate$lambda$6(listListOf, view2, view3);
                                    }
                                });
                            } else {
                                i3 = 2;
                            }
                            activityMainBindingBind = ActivityMainBinding.bind(activityMainTvBindingInflate.getRoot());
                        } catch (Throwable th2) {
                            th = th2;
                            i3 = 2;
                            CommonActivity commonActivity = CommonActivity.INSTANCE;
                            int i8 = R.string.unable_to_inflate;
                            message = th.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            int i9 = i;
                            Object[] objArr = new Object[i9];
                            objArr[0] = message;
                            commonActivity.showToast(TextUtilKt.txt(i8, objArr), Integer.valueOf(i9));
                            activityMainBindingBind = null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i = 1;
                    }
                } else {
                    i3 = 2;
                    activityMainBindingBind = ActivityMainBinding.inflate(getLayoutInflater(), null, false);
                    Intrinsics.checkNotNullExpressionValue(activityMainBindingBind, "inflate(...)");
                    setContentView(activityMainBindingBind.getRoot());
                }
            } catch (Throwable th4) {
                th = th4;
                CommonActivity commonActivity2 = CommonActivity.INSTANCE;
                int i10 = R.string.unable_to_inflate;
                message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                int i11 = i;
                Object[] objArr2 = new Object[i11];
                objArr2[0] = message;
                commonActivity2.showToast(TextUtilKt.txt(i10, objArr2), Integer.valueOf(i11));
                activityMainBindingBind = null;
            }
        } catch (Throwable th5) {
            th = th5;
            i = 1;
            i2 = 6;
        }
        this.binding = activityMainBindingBind;
        if (activityMainBindingBind != null) {
            UIHelper uIHelper = UIHelper.INSTANCE;
            BottomNavigationView navView = activityMainBindingBind.navView;
            Intrinsics.checkNotNullExpressionValue(navView, "navView");
            UIHelper.fixSystemBarsPadding$default(uIHelper, navView, Integer.valueOf(R.dimen.nav_view_height), null, false, false, false, false, false, false, 372, null);
            UIHelper uIHelper2 = UIHelper.INSTANCE;
            NavigationRailView navRailView = activityMainBindingBind.navRailView;
            Intrinsics.checkNotNullExpressionValue(navRailView, "navRailView");
            UIHelper.fixSystemBarsPadding$default(uIHelper2, navRailView, null, Integer.valueOf(R.dimen.nav_rail_view_width), false, false, false, false, false, false, 434, null);
        }
        int toPx = UIHelper.INSTANCE.getToPx(defaultSharedPreferences.getInt(getString(R.string.overscan_key), 0));
        ActivityMainBinding activityMainBinding9 = this.binding;
        if (activityMainBinding9 != null && (frameLayout = activityMainBinding9.homeRoot) != null) {
            frameLayout.setPadding(toPx, toPx, toPx, toPx);
            Unit unit = Unit.INSTANCE;
        }
        UIHelper.INSTANCE.changeStatusBarState(mainActivity3, Globals.INSTANCE.isLayout(4));
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                if (!defaultSharedPreferences.getBoolean(getString(R.string.skip_startup_account_select_key), false)) {
                                    i4 = 1;
                                    if (DataStoreHelper.INSTANCE.getAccounts().length > 1) {
                                        i5 = 0;
                                    }
                                    if (Globals.INSTANCE.isLayout(i4) && BiometricAuthenticator.INSTANCE.isAuthEnabled(mainActivity2) && i5 != 0 && BiometricAuthenticator.INSTANCE.deviceHasPasswordPinLock(mainActivity2)) {
                                        BiometricAuthenticator.INSTANCE.startBiometricAuthentication(mainActivity, R.string.biometric_authentication_title, false);
                                        promptInfo = BiometricAuthenticator.INSTANCE.getPromptInfo();
                                        if (promptInfo != null && (biometricPrompt = BiometricAuthenticator.INSTANCE.getBiometricPrompt()) != null) {
                                            biometricPrompt.authenticate(promptInfo);
                                            Unit unit2 = Unit.INSTANCE;
                                        }
                                        activityMainBinding8 = this.binding;
                                        if (activityMainBinding8 != null && (fragmentContainerView = activityMainBinding8.navHostFragment) != null) {
                                            fragmentContainerView.setVisibility(4);
                                            Unit unit3 = Unit.INSTANCE;
                                        }
                                    }
                                    dataStore = DataStore.INSTANCE;
                                    String string4 = getString(R.string.jsdelivr_proxy_key);
                                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                    string3 = dataStore.getSharedPrefs(mainActivity2).getString(string4, null);
                                    if (string3 == null) {
                                        value = null;
                                    } else {
                                        value = dataStore.getMapper().readValue(string3, (Class<Object>) Boolean.class);
                                        Intrinsics.checkNotNullExpressionValue(value, "readValue(...)");
                                    }
                                    if (value == null && AppContextUtils.INSTANCE.isNetworkAvailable(mainActivity2)) {
                                        Coroutines.INSTANCE.main(this, new AnonymousClass9(null));
                                    }
                                    Coroutines.INSTANCE.ioSafe(this, new AnonymousClass10(null));
                                    if (PluginManager.INSTANCE.checkSafeModeFile()) {
                                        ArchComponentExtKt.safe(new Function0() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda6
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return MainActivity.onCreate$lambda$9();
                                            }
                                        });
                                    } else if (lastError == null) {
                                        Coroutines.INSTANCE.ioSafe(this, new AnonymousClass12(defaultSharedPreferences, null));
                                    } else {
                                        final AlertDialog.Builder builder = new AlertDialog.Builder(mainActivity2);
                                        builder.setTitle(R.string.safe_mode_title);
                                        builder.setMessage(R.string.safe_mode_description);
                                        builder.setPositiveButton(R.string.safe_mode_crash_info, new DialogInterface.OnClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda7
                                            @Override // android.content.DialogInterface.OnClickListener
                                            public final void onClick(DialogInterface dialogInterface, int i12) {
                                                MainActivity.onCreate$lambda$10$0(builder, dialogInterface, i12);
                                            }
                                        });
                                        builder.setNegativeButton("Ok", new DialogInterface.OnClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda8
                                            @Override // android.content.DialogInterface.OnClickListener
                                            public final void onClick(DialogInterface dialogInterface, int i12) {
                                                MainActivity.onCreate$lambda$10$1(dialogInterface, i12);
                                            }
                                        });
                                        AppContextUtils appContextUtils = AppContextUtils.INSTANCE;
                                        AlertDialog alertDialogShow = builder.show();
                                        Intrinsics.checkNotNullExpressionValue(alertDialogShow, "show(...)");
                                        AppContextUtils.setDefaultFocus$default(appContextUtils, alertDialogShow, 0, 1, null);
                                        Unit unit4 = Unit.INSTANCE;
                                    }
                                    MainActivity mainActivity4 = this;
                                    LifecycleKt.observe(mainActivity4, getViewModel().getWatchStatus(), new AnonymousClass14());
                                    LifecycleKt.observe(mainActivity4, getSyncViewModel().getUserData(), new AnonymousClass15());
                                    LifecycleKt.observeNullable(mainActivity4, getViewModel().getSubscribeStatus(), new AnonymousClass16());
                                    LifecycleKt.observeNullable(mainActivity4, getViewModel().getPage(), new Function1() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda9
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) {
                                            return MainActivity.onCreate$lambda$14(this.f$0, (Resource) obj3);
                                        }
                                    });
                                    Coroutines.INSTANCE.ioSafe(this, new AnonymousClass18(null));
                                    SearchResultBuilder.INSTANCE.updateCache(mainActivity2);
                                    Coroutines.INSTANCE.ioSafe(this, new AnonymousClass19(null));
                                    BackupUtils.INSTANCE.setUpBackup(mainActivity);
                                    CommonActivity.INSTANCE.init(mainActivity3);
                                    Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
                                    Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
                                    navController = ((NavHostFragment) fragmentFindFragmentById).getNavController();
                                    navController.addOnDestinationChangedListener(new NavController.OnDestinationChangedListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda10
                                        @Override // androidx.navigation.NavController.OnDestinationChangedListener
                                        public final void onDestinationChanged(NavController navController2, NavDestination navDestination, Bundle bundle) throws Exception {
                                            MainActivity.onCreate$lambda$15(this.f$0, defaultSharedPreferences, navController2, navDestination, bundle);
                                        }
                                    });
                                    colorStateListValueOf = ColorStateList.valueOf(UIHelper.INSTANCE.getResourceColor(mainActivity2, R.attr.colorPrimary, 0.1f));
                                    Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
                                    activityMainBinding = this.binding;
                                    if (activityMainBinding != null && (bottomNavigationView3 = activityMainBinding.navView) != null) {
                                        bottomNavigationView3.setItemRippleColor(colorStateListValueOf);
                                        bottomNavigationView3.setItemActiveIndicatorColor(colorStateListValueOf);
                                        BottomNavigationViewKt.setupWithNavController(bottomNavigationView3, navController);
                                        bottomNavigationView3.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda22
                                            @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
                                            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                                                return MainActivity.onCreate$lambda$16$0(this.f$0, navController, menuItem);
                                            }
                                        });
                                    }
                                    activityMainBinding2 = this.binding;
                                    if (activityMainBinding2 != null && (bottomNavigationView2 = activityMainBinding2.navView) != null) {
                                        WaveStyle.INSTANCE.styleNav(bottomNavigationView2);
                                        Unit unit5 = Unit.INSTANCE;
                                        Unit unit6 = Unit.INSTANCE;
                                    }
                                    activityMainBinding3 = this.binding;
                                    if (activityMainBinding3 != null && (navigationRailView4 = activityMainBinding3.navRailView) != null) {
                                        if (Globals.INSTANCE.isLayout(1)) {
                                            navigationRailView4.setItemRippleColor(colorStateListValueOf);
                                            navigationRailView4.setItemActiveIndicatorColor(colorStateListValueOf);
                                        } else {
                                            ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(UIHelper.INSTANCE.getResourceColor(mainActivity2, R.attr.textColor, 1.0f));
                                            Intrinsics.checkNotNullExpressionValue(colorStateListValueOf2, "valueOf(...)");
                                            ColorStateList colorStateListValueOf3 = ColorStateList.valueOf(UIHelper.INSTANCE.getResourceColor(mainActivity2, R.attr.textColor, 0.2f));
                                            Intrinsics.checkNotNullExpressionValue(colorStateListValueOf3, "valueOf(...)");
                                            navigationRailView4.setItemSpacing(UIHelper.INSTANCE.getToPx(12));
                                            navigationRailView4.setItemRippleColor(colorStateListValueOf3);
                                            navigationRailView4.setItemActiveIndicatorColor(colorStateListValueOf2);
                                        }
                                        BottomNavigationViewKt.setupWithNavController(navigationRailView4, navController);
                                        navigationRailView4.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda32
                                            @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
                                            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                                                return MainActivity.onCreate$lambda$18$0(this.f$0, navController, menuItem);
                                            }
                                        });
                                        linearLayout = (LinearLayout) navigationRailView4.findViewById(R.id.nav_footer_root);
                                        if (Globals.INSTANCE.isLayout(i2)) {
                                            final ImageView imageView = (ImageView) navigationRailView4.findViewById(R.id.nav_footer_profile_pic);
                                            cardView = (CardView) navigationRailView4.findViewById(R.id.nav_footer_profile_card);
                                            if (cardView != null) {
                                                cardView.setOnClickListener(new View.OnClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda33
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view2) {
                                                        MainActivity.onCreate$lambda$18$2(this.f$0, view2);
                                                    }
                                                });
                                                Unit unit7 = Unit.INSTANCE;
                                            }
                                            LifecycleKt.observe(navigationRailView4, ((HomeViewModel) new ViewModelProvider(this).get(HomeViewModel.class)).getCurrentAccount(), new Function1() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda34
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj3) {
                                                    return MainActivity.onCreate$lambda$18$3(imageView, linearLayout, (DataStoreHelper.Account) obj3);
                                                }
                                            });
                                        } else {
                                            Intrinsics.checkNotNull(linearLayout);
                                            linearLayout.setVisibility(8);
                                        }
                                    }
                                    activityMainBinding4 = this.binding;
                                    if (activityMainBinding4 != null) {
                                        navigationRailView = activityMainBinding4.navRailView;
                                    } else {
                                        navigationRailView = null;
                                    }
                                    if (navigationRailView != null) {
                                        activityMainBinding7 = this.binding;
                                        if (activityMainBinding7 != null && (navigationRailView3 = activityMainBinding7.navRailView) != null) {
                                            navigationRailView3.setLabelVisibilityMode(i3);
                                            Unit unit8 = Unit.INSTANCE;
                                        }
                                        viewFindViewById5 = navigationRailView.findViewById(R.id.navigation_settings);
                                        if (viewFindViewById5 != null) {
                                            viewFindViewById5.setNextFocusDownId(R.id.nav_footer_profile_card);
                                            Unit unit9 = Unit.INSTANCE;
                                        }
                                        c = 0;
                                        numArr = new Integer[]{Integer.valueOf(R.id.navigation_home), Integer.valueOf(R.id.navigation_search), Integer.valueOf(R.id.navigation_library), Integer.valueOf(R.id.navigation_downloads), Integer.valueOf(R.id.navigation_settings)};
                                        i7 = 0;
                                        num = null;
                                        view = null;
                                        for (i6 = 5; i7 < i6; i6 = 5) {
                                            num2 = numArr[i7];
                                            iIntValue = num2.intValue();
                                            viewFindViewById6 = navigationRailView.findViewById(iIntValue);
                                            if (viewFindViewById6 != null) {
                                                if (num != null) {
                                                    viewFindViewById6.setNextFocusUpId(num.intValue());
                                                    Unit unit10 = Unit.INSTANCE;
                                                    Unit unit11 = Unit.INSTANCE;
                                                }
                                                if (view != null) {
                                                    view.setNextFocusDownId(iIntValue);
                                                    Unit unit12 = Unit.INSTANCE;
                                                }
                                                num = num2;
                                                view = viewFindViewById6;
                                            }
                                            i7++;
                                        }
                                    } else {
                                        c = 0;
                                    }
                                    NavigationBarView[] navigationBarViewArr = new NavigationBarView[2];
                                    activityMainBinding5 = this.binding;
                                    if (activityMainBinding5 != null) {
                                        bottomNavigationView = activityMainBinding5.navView;
                                    } else {
                                        bottomNavigationView = null;
                                    }
                                    navigationBarViewArr[c] = bottomNavigationView;
                                    activityMainBinding6 = this.binding;
                                    if (activityMainBinding6 != null) {
                                        navigationRailView2 = activityMainBinding6.navRailView;
                                    } else {
                                        navigationRailView2 = null;
                                    }
                                    navigationBarViewArr[1] = navigationRailView2;
                                    for (NavigationBarView navigationBarView : CollectionsKt.listOf((Object[]) navigationBarViewArr)) {
                                        if (navigationBarView != null && (viewFindViewById4 = navigationBarView.findViewById(R.id.navigation_home)) != null) {
                                            viewFindViewById4.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda35
                                                @Override // android.view.View.OnLongClickListener
                                                public final boolean onLongClick(View view2) {
                                                    return MainActivity.onCreate$lambda$20(this.f$0, view2);
                                                }
                                            });
                                            Unit unit13 = Unit.INSTANCE;
                                        }
                                        if (navigationBarView != null && (viewFindViewById3 = navigationBarView.findViewById(R.id.navigation_library)) != null) {
                                            viewFindViewById3.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda36
                                                @Override // android.view.View.OnLongClickListener
                                                public final boolean onLongClick(View view2) {
                                                    return MainActivity.onCreate$lambda$21(this.f$0, view2);
                                                }
                                            });
                                            Unit unit14 = Unit.INSTANCE;
                                        }
                                        if (navigationBarView != null && (viewFindViewById2 = navigationBarView.findViewById(R.id.navigation_search)) != null) {
                                            viewFindViewById2.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda37
                                                @Override // android.view.View.OnLongClickListener
                                                public final boolean onLongClick(View view2) {
                                                    return MainActivity.onCreate$lambda$22(this.f$0, view2);
                                                }
                                            });
                                            Unit unit15 = Unit.INSTANCE;
                                        }
                                        if (navigationBarView == null && (viewFindViewById = navigationBarView.findViewById(R.id.navigation_downloads)) != null) {
                                            viewFindViewById.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda38
                                                @Override // android.view.View.OnLongClickListener
                                                public final boolean onLongClick(View view2) {
                                                    return MainActivity.onCreate$lambda$23(this.f$0, view2);
                                                }
                                            });
                                            Unit unit16 = Unit.INSTANCE;
                                        }
                                    }
                                    AppContextUtils.INSTANCE.loadCache(mainActivity3);
                                    AppContextUtils.INSTANCE.updateHasTrailers(mainActivity2);
                                    if (!UIHelper.INSTANCE.checkWrite(mainActivity2)) {
                                        UIHelper.INSTANCE.requestRW(mainActivity3);
                                        if (UIHelper.INSTANCE.checkWrite(mainActivity2)) {
                                            return;
                                        }
                                    }
                                    handleAppIntent(getIntent());
                                    new FcastManager().init(mainActivity2, c);
                                    APIRepository.INSTANCE.setDubStatusActive(AppContextUtils.INSTANCE.getApiDubstatusSettings(mainActivity2));
                                    AppContextUtils.INSTANCE.loadCache(this);
                                    FilesKt.deleteRecursively(new File(getFilesDir(), "exoplayer"));
                                    INSTANCE.deleteFileOnExit(new File(getCacheDir(), "exoplayer"));
                                    System.out.println((Object) "Loaded everything");
                                    Coroutines.INSTANCE.ioSafe(this, new AnonymousClass30(null));
                                    Coroutines.INSTANCE.main(this, new AnonymousClass31(null));
                                    dataStore2 = DataStore.INSTANCE;
                                    string2 = dataStore2.getSharedPrefs(mainActivity2).getString(DataStoreKt.USER_SELECTED_HOMEPAGE_API, null);
                                    if (string2 == null) {
                                        value2 = null;
                                    } else {
                                        value2 = dataStore2.getMapper().readValue(string2, (Class<Object>) String.class);
                                        Intrinsics.checkNotNullExpressionValue(value2, "readValue(...)");
                                    }
                                    str = (String) value2;
                                    if (str != null) {
                                        DataStoreHelper.INSTANCE.setCurrentHomePage(str);
                                        WaveStreamApp.INSTANCE.removeKey(DataStoreKt.USER_SELECTED_HOMEPAGE_API);
                                        Unit unit17 = Unit.INSTANCE;
                                        Unit unit18 = Unit.INSTANCE;
                                    }
                                    dataStore3 = DataStore.INSTANCE;
                                    obj = null;
                                    string = dataStore3.getSharedPrefs(this).getString(SetupFragmentLanguageKt.HAS_DONE_SETUP_KEY, null);
                                    if (string == null) {
                                        obj2 = false;
                                    } else {
                                        Object value3 = dataStore3.getMapper().readValue(string, (Class<Object>) Boolean.class);
                                        Intrinsics.checkNotNullExpressionValue(value3, "readValue(...)");
                                        obj2 = value3;
                                    }
                                    if (!Intrinsics.areEqual(obj2, (Object) true)) {
                                        navController.navigate(R.id.navigation_setup_language);
                                    } else if (PluginManager.INSTANCE.getPluginsOnline().length == 0 && PluginManager.INSTANCE.getPluginsLocal().length == 0) {
                                        navController.navigate(R.id.navigation_setup_extensions, SetupFragmentExtensions.INSTANCE.newInstance(false));
                                    }
                                    BackPressedCallbackHelper.INSTANCE.attachBackPressedCallback(mainActivity4, "MainActivityDefault", new Function1() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) {
                                            return MainActivity.onCreate$lambda$26(this.f$0, (BackPressedCallbackHelper.CallbackHelper) obj3);
                                        }
                                    });
                                    DownloadQueueManager.INSTANCE.init(mainActivity2);
                                }
                                i4 = 1;
                                string = dataStore3.getSharedPrefs(this).getString(SetupFragmentLanguageKt.HAS_DONE_SETUP_KEY, null);
                                if (string == null) {
                                    obj2 = false;
                                } else {
                                    Object value4 = dataStore3.getMapper().readValue(string, (Class<Object>) Boolean.class);
                                    Intrinsics.checkNotNullExpressionValue(value4, "readValue(...)");
                                    obj2 = value4;
                                }
                            } catch (Exception unused) {
                                obj2 = obj;
                            }
                            AppContextUtils.INSTANCE.loadCache(this);
                            FilesKt.deleteRecursively(new File(getFilesDir(), "exoplayer"));
                            INSTANCE.deleteFileOnExit(new File(getCacheDir(), "exoplayer"));
                        } catch (Exception e) {
                            ArchComponentExtKt.logError(e);
                        }
                        obj = null;
                    } catch (Exception unused2) {
                        obj = null;
                    }
                    dataStore3 = DataStore.INSTANCE;
                    if (!Intrinsics.areEqual(obj2, (Object) true)) {
                        navController.navigate(R.id.navigation_setup_language);
                    } else if (PluginManager.INSTANCE.getPluginsOnline().length == 0) {
                        navController.navigate(R.id.navigation_setup_extensions, SetupFragmentExtensions.INSTANCE.newInstance(false));
                    }
                } catch (Exception e2) {
                    ArchComponentExtKt.logError(e2);
                }
                string2 = dataStore2.getSharedPrefs(mainActivity2).getString(DataStoreKt.USER_SELECTED_HOMEPAGE_API, null);
                if (string2 == null) {
                    value2 = null;
                } else {
                    value2 = dataStore2.getMapper().readValue(string2, (Class<Object>) String.class);
                    Intrinsics.checkNotNullExpressionValue(value2, "readValue(...)");
                }
            } catch (Exception unused3) {
            }
            string3 = dataStore.getSharedPrefs(mainActivity2).getString(string4, null);
            if (string3 == null) {
                value = null;
            } else {
                value = dataStore.getMapper().readValue(string3, (Class<Object>) Boolean.class);
                Intrinsics.checkNotNullExpressionValue(value, "readValue(...)");
            }
        } catch (Exception unused4) {
        }
        i5 = i4;
        if (Globals.INSTANCE.isLayout(i4)) {
            BiometricAuthenticator.INSTANCE.startBiometricAuthentication(mainActivity, R.string.biometric_authentication_title, false);
            promptInfo = BiometricAuthenticator.INSTANCE.getPromptInfo();
            if (promptInfo != null) {
                biometricPrompt.authenticate(promptInfo);
                Unit unit19 = Unit.INSTANCE;
            }
            activityMainBinding8 = this.binding;
            if (activityMainBinding8 != null) {
                fragmentContainerView.setVisibility(4);
                Unit unit20 = Unit.INSTANCE;
            }
        }
        dataStore = DataStore.INSTANCE;
        String string5 = getString(R.string.jsdelivr_proxy_key);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        if (value == null) {
            Coroutines.INSTANCE.main(this, new AnonymousClass9(null));
        }
        Coroutines.INSTANCE.ioSafe(this, new AnonymousClass10(null));
        if (PluginManager.INSTANCE.checkSafeModeFile()) {
            ArchComponentExtKt.safe(new Function0() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivity.onCreate$lambda$9();
                }
            });
        } else if (lastError == null) {
            Coroutines.INSTANCE.ioSafe(this, new AnonymousClass12(defaultSharedPreferences, null));
        } else {
            final AlertDialog.Builder builder2 = new AlertDialog.Builder(mainActivity2);
            builder2.setTitle(R.string.safe_mode_title);
            builder2.setMessage(R.string.safe_mode_description);
            builder2.setPositiveButton(R.string.safe_mode_crash_info, new DialogInterface.OnClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda7
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i12) {
                    MainActivity.onCreate$lambda$10$0(builder2, dialogInterface, i12);
                }
            });
            builder2.setNegativeButton("Ok", new DialogInterface.OnClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda8
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i12) {
                    MainActivity.onCreate$lambda$10$1(dialogInterface, i12);
                }
            });
            AppContextUtils appContextUtils2 = AppContextUtils.INSTANCE;
            AlertDialog alertDialogShow2 = builder2.show();
            Intrinsics.checkNotNullExpressionValue(alertDialogShow2, "show(...)");
            AppContextUtils.setDefaultFocus$default(appContextUtils2, alertDialogShow2, 0, 1, null);
            Unit unit21 = Unit.INSTANCE;
        }
        MainActivity mainActivity5 = this;
        LifecycleKt.observe(mainActivity5, getViewModel().getWatchStatus(), new AnonymousClass14());
        LifecycleKt.observe(mainActivity5, getSyncViewModel().getUserData(), new AnonymousClass15());
        LifecycleKt.observeNullable(mainActivity5, getViewModel().getSubscribeStatus(), new AnonymousClass16());
        LifecycleKt.observeNullable(mainActivity5, getViewModel().getPage(), new Function1() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return MainActivity.onCreate$lambda$14(this.f$0, (Resource) obj3);
            }
        });
        Coroutines.INSTANCE.ioSafe(this, new AnonymousClass18(null));
        SearchResultBuilder.INSTANCE.updateCache(mainActivity2);
        Coroutines.INSTANCE.ioSafe(this, new AnonymousClass19(null));
        BackupUtils.INSTANCE.setUpBackup(mainActivity);
        CommonActivity.INSTANCE.init(mainActivity3);
        Fragment fragmentFindFragmentById2 = getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
        Intrinsics.checkNotNull(fragmentFindFragmentById2, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        navController = ((NavHostFragment) fragmentFindFragmentById2).getNavController();
        navController.addOnDestinationChangedListener(new NavController.OnDestinationChangedListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda10
            @Override // androidx.navigation.NavController.OnDestinationChangedListener
            public final void onDestinationChanged(NavController navController2, NavDestination navDestination, Bundle bundle) throws Exception {
                MainActivity.onCreate$lambda$15(this.f$0, defaultSharedPreferences, navController2, navDestination, bundle);
            }
        });
        colorStateListValueOf = ColorStateList.valueOf(UIHelper.INSTANCE.getResourceColor(mainActivity2, R.attr.colorPrimary, 0.1f));
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        activityMainBinding = this.binding;
        if (activityMainBinding != null) {
            bottomNavigationView3.setItemRippleColor(colorStateListValueOf);
            bottomNavigationView3.setItemActiveIndicatorColor(colorStateListValueOf);
            BottomNavigationViewKt.setupWithNavController(bottomNavigationView3, navController);
            bottomNavigationView3.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda22
                @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
                public final boolean onNavigationItemSelected(MenuItem menuItem) {
                    return MainActivity.onCreate$lambda$16$0(this.f$0, navController, menuItem);
                }
            });
        }
        activityMainBinding2 = this.binding;
        if (activityMainBinding2 != null) {
            WaveStyle.INSTANCE.styleNav(bottomNavigationView2);
            Unit unit22 = Unit.INSTANCE;
            Unit unit23 = Unit.INSTANCE;
        }
        activityMainBinding3 = this.binding;
        if (activityMainBinding3 != null) {
            if (Globals.INSTANCE.isLayout(1)) {
                navigationRailView4.setItemRippleColor(colorStateListValueOf);
                navigationRailView4.setItemActiveIndicatorColor(colorStateListValueOf);
            } else {
                ColorStateList colorStateListValueOf4 = ColorStateList.valueOf(UIHelper.INSTANCE.getResourceColor(mainActivity2, R.attr.textColor, 1.0f));
                Intrinsics.checkNotNullExpressionValue(colorStateListValueOf4, "valueOf(...)");
                ColorStateList colorStateListValueOf5 = ColorStateList.valueOf(UIHelper.INSTANCE.getResourceColor(mainActivity2, R.attr.textColor, 0.2f));
                Intrinsics.checkNotNullExpressionValue(colorStateListValueOf5, "valueOf(...)");
                navigationRailView4.setItemSpacing(UIHelper.INSTANCE.getToPx(12));
                navigationRailView4.setItemRippleColor(colorStateListValueOf5);
                navigationRailView4.setItemActiveIndicatorColor(colorStateListValueOf4);
            }
            BottomNavigationViewKt.setupWithNavController(navigationRailView4, navController);
            navigationRailView4.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda32
                @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
                public final boolean onNavigationItemSelected(MenuItem menuItem) {
                    return MainActivity.onCreate$lambda$18$0(this.f$0, navController, menuItem);
                }
            });
            linearLayout = (LinearLayout) navigationRailView4.findViewById(R.id.nav_footer_root);
            if (Globals.INSTANCE.isLayout(i2)) {
                final ImageView imageView2 = (ImageView) navigationRailView4.findViewById(R.id.nav_footer_profile_pic);
                cardView = (CardView) navigationRailView4.findViewById(R.id.nav_footer_profile_card);
                if (cardView != null) {
                    cardView.setOnClickListener(new View.OnClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda33
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            MainActivity.onCreate$lambda$18$2(this.f$0, view2);
                        }
                    });
                    Unit unit24 = Unit.INSTANCE;
                }
                LifecycleKt.observe(navigationRailView4, ((HomeViewModel) new ViewModelProvider(this).get(HomeViewModel.class)).getCurrentAccount(), new Function1() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return MainActivity.onCreate$lambda$18$3(imageView2, linearLayout, (DataStoreHelper.Account) obj3);
                    }
                });
            } else {
                Intrinsics.checkNotNull(linearLayout);
                linearLayout.setVisibility(8);
            }
        }
        activityMainBinding4 = this.binding;
        if (activityMainBinding4 != null) {
            navigationRailView = activityMainBinding4.navRailView;
        } else {
            navigationRailView = null;
        }
        if (navigationRailView != null) {
            activityMainBinding7 = this.binding;
            if (activityMainBinding7 != null) {
                navigationRailView3.setLabelVisibilityMode(i3);
                Unit unit25 = Unit.INSTANCE;
            }
            viewFindViewById5 = navigationRailView.findViewById(R.id.navigation_settings);
            if (viewFindViewById5 != null) {
                viewFindViewById5.setNextFocusDownId(R.id.nav_footer_profile_card);
                Unit unit26 = Unit.INSTANCE;
            }
            c = 0;
            numArr = new Integer[]{Integer.valueOf(R.id.navigation_home), Integer.valueOf(R.id.navigation_search), Integer.valueOf(R.id.navigation_library), Integer.valueOf(R.id.navigation_downloads), Integer.valueOf(R.id.navigation_settings)};
            i7 = 0;
            num = null;
            view = null;
            while (i7 < i6) {
                num2 = numArr[i7];
                iIntValue = num2.intValue();
                viewFindViewById6 = navigationRailView.findViewById(iIntValue);
                if (viewFindViewById6 != null) {
                    if (num != null) {
                        viewFindViewById6.setNextFocusUpId(num.intValue());
                        Unit unit110 = Unit.INSTANCE;
                        Unit unit111 = Unit.INSTANCE;
                    }
                    if (view != null) {
                        view.setNextFocusDownId(iIntValue);
                        Unit unit112 = Unit.INSTANCE;
                    }
                    num = num2;
                    view = viewFindViewById6;
                }
                i7++;
            }
        } else {
            c = 0;
        }
        NavigationBarView[] navigationBarViewArr2 = new NavigationBarView[2];
        activityMainBinding5 = this.binding;
        if (activityMainBinding5 != null) {
            bottomNavigationView = activityMainBinding5.navView;
        } else {
            bottomNavigationView = null;
        }
        navigationBarViewArr2[c] = bottomNavigationView;
        activityMainBinding6 = this.binding;
        if (activityMainBinding6 != null) {
            navigationRailView2 = activityMainBinding6.navRailView;
        } else {
            navigationRailView2 = null;
        }
        navigationBarViewArr2[1] = navigationRailView2;
        while (r0.hasNext()) {
            if (navigationBarView != null) {
                viewFindViewById4.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda35
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        return MainActivity.onCreate$lambda$20(this.f$0, view2);
                    }
                });
                Unit unit113 = Unit.INSTANCE;
            }
            if (navigationBarView != null) {
                viewFindViewById3.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda36
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        return MainActivity.onCreate$lambda$21(this.f$0, view2);
                    }
                });
                Unit unit114 = Unit.INSTANCE;
            }
            if (navigationBarView != null) {
                viewFindViewById2.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda37
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        return MainActivity.onCreate$lambda$22(this.f$0, view2);
                    }
                });
                Unit unit115 = Unit.INSTANCE;
            }
            if (navigationBarView == null) {
            }
        }
        AppContextUtils.INSTANCE.loadCache(mainActivity3);
        AppContextUtils.INSTANCE.updateHasTrailers(mainActivity2);
        if (!UIHelper.INSTANCE.checkWrite(mainActivity2)) {
            UIHelper.INSTANCE.requestRW(mainActivity3);
            if (UIHelper.INSTANCE.checkWrite(mainActivity2)) {
                return;
            }
        }
        handleAppIntent(getIntent());
        new FcastManager().init(mainActivity2, c);
        APIRepository.INSTANCE.setDubStatusActive(AppContextUtils.INSTANCE.getApiDubstatusSettings(mainActivity2));
        System.out.println((Object) "Loaded everything");
        Coroutines.INSTANCE.ioSafe(this, new AnonymousClass30(null));
        Coroutines.INSTANCE.main(this, new AnonymousClass31(null));
        dataStore2 = DataStore.INSTANCE;
        str = (String) value2;
        if (str != null) {
            DataStoreHelper.INSTANCE.setCurrentHomePage(str);
            WaveStreamApp.INSTANCE.removeKey(DataStoreKt.USER_SELECTED_HOMEPAGE_API);
            Unit unit116 = Unit.INSTANCE;
            Unit unit117 = Unit.INSTANCE;
        }
        BackPressedCallbackHelper.INSTANCE.attachBackPressedCallback(mainActivity5, "MainActivityDefault", new Function1() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return MainActivity.onCreate$lambda$26(this.f$0, (BackPressedCallbackHelper.CallbackHelper) obj3);
            }
        });
        DownloadQueueManager.INSTANCE.init(mainActivity2);
    }

// Method: onCreate$lambda$0(java.lang.Runnable): void (overload=0, repr=smali, evidence=ev_22889ce5e2c244e7537f8652b71d67a4afcc367fa579ff3e5105f3bc04a7e04e)
.method static final onCreate$lambda$0(Ljava/lang/Runnable;)V
    .registers 1

    .line 1277
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    return-void
.end method

// Method: onCreate$lambda$1(com.lagradost.cloudstream3.MainActivity, com.google.android.gms.cast.framework.CastContext): kotlin.Unit (overload=0, repr=java, evidence=ev_43b328e8c442285e97bd76e586d3ec9080bf35048b215a1a664ca094edcb7a6c)
    static final Unit onCreate$lambda$1(MainActivity mainActivity, CastContext castContext) {
        mainActivity.mSessionManager = castContext.getSessionManager();
        return Unit.INSTANCE;
    }

// Method: onCreate$lambda$10$0(androidx.appcompat.app.AlertDialog$Builder, android.content.DialogInterface, int): void (overload=0, repr=java, evidence=ev_a2f4b81cf1b7063ba4f78c1c1b3a14cbe757a8896ddb38347dfda9ff3ee619be)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$10$0(AlertDialog.Builder builder, DialogInterface dialogInterface, int i) {
        AlertDialog.Builder builder2 = new AlertDialog.Builder(builder.getContext());
        builder2.setTitle(R.string.safe_mode_title);
        builder2.setMessage(lastError);
        builder2.show();
    }

// Method: onCreate$lambda$10$1(android.content.DialogInterface, int): void (overload=0, repr=java, evidence=ev_b1575cab9f6959c2ad2b1d99a456773b0a7196a60ca1668f04a827beeb335d65)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$10$1(DialogInterface dialogInterface, int i) {
    }

// Method: onCreate$lambda$14(com.lagradost.cloudstream3.MainActivity, com.lagradost.cloudstream3.mvvm.Resource): kotlin.Unit (overload=0, repr=java, evidence=ev_8d0a387141238ca26b166468c8830ecf74f0fe4c59a36ccdf0ef59e486c22ae8)
    static final Unit onCreate$lambda$14(final MainActivity mainActivity, Resource resource) {
        if (resource == null) {
            mainActivity.hidePreviewPopupDialog();
            return Unit.INSTANCE;
        }
        if (resource instanceof Resource.Failure) {
            CommonActivity.showToast$default(CommonActivity.INSTANCE, R.string.error, (Integer) null, 2, (Object) null);
            mainActivity.getViewModel().clear();
            mainActivity.hidePreviewPopupDialog();
        } else if (resource instanceof Resource.Loading) {
            BottomResultviewPreviewBinding bottomResultviewPreviewBindingShowPreviewPopupDialog = mainActivity.showPreviewPopupDialog();
            FrameLayout resultviewPreviewLoading = bottomResultviewPreviewBindingShowPreviewPopupDialog.resultviewPreviewLoading;
            Intrinsics.checkNotNullExpressionValue(resultviewPreviewLoading, "resultviewPreviewLoading");
            resultviewPreviewLoading.setVisibility(0);
            LinearLayout resultviewPreviewResult = bottomResultviewPreviewBindingShowPreviewPopupDialog.resultviewPreviewResult;
            Intrinsics.checkNotNullExpressionValue(resultviewPreviewResult, "resultviewPreviewResult");
            resultviewPreviewResult.setVisibility(8);
            bottomResultviewPreviewBindingShowPreviewPopupDialog.resultviewPreviewLoadingShimmer.startShimmer();
        } else {
            if (!(resource instanceof Resource.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            final ResultData resultData = (ResultData) ((Resource.Success) resource).getValue();
            final BottomResultviewPreviewBinding bottomResultviewPreviewBindingShowPreviewPopupDialog2 = mainActivity.showPreviewPopupDialog();
            FrameLayout resultviewPreviewLoading2 = bottomResultviewPreviewBindingShowPreviewPopupDialog2.resultviewPreviewLoading;
            Intrinsics.checkNotNullExpressionValue(resultviewPreviewLoading2, "resultviewPreviewLoading");
            resultviewPreviewLoading2.setVisibility(8);
            LinearLayout resultviewPreviewResult2 = bottomResultviewPreviewBindingShowPreviewPopupDialog2.resultviewPreviewResult;
            Intrinsics.checkNotNullExpressionValue(resultviewPreviewResult2, "resultviewPreviewResult");
            resultviewPreviewResult2.setVisibility(0);
            bottomResultviewPreviewBindingShowPreviewPopupDialog2.resultviewPreviewLoadingShimmer.stopShimmer();
            bottomResultviewPreviewBindingShowPreviewPopupDialog2.resultviewPreviewTitle.setText(resultData.getTitle());
            TextUtilKt.setText(bottomResultviewPreviewBindingShowPreviewPopupDialog2.resultviewPreviewMetaType, resultData.getTypeText());
            TextUtilKt.setText(bottomResultviewPreviewBindingShowPreviewPopupDialog2.resultviewPreviewMetaYear, resultData.getYearText());
            TextUtilKt.setText(bottomResultviewPreviewBindingShowPreviewPopupDialog2.resultviewPreviewMetaDuration, resultData.getDurationText());
            TextUtilKt.setText(bottomResultviewPreviewBindingShowPreviewPopupDialog2.resultviewPreviewMetaRating, resultData.getRatingText());
            TextUtilKt.setTextHtml(bottomResultviewPreviewBindingShowPreviewPopupDialog2.resultviewPreviewDescription, resultData.getPlotText());
            if (Globals.INSTANCE.isLayout(1)) {
                ImageLoader imageLoader = ImageLoader.INSTANCE;
                ImageView resultviewPreviewPoster = bottomResultviewPreviewBindingShowPreviewPopupDialog2.resultviewPreviewPoster;
                Intrinsics.checkNotNullExpressionValue(resultviewPreviewPoster, "resultviewPreviewPoster");
                String posterImage = resultData.getPosterImage();
                if (posterImage == null) {
                    posterImage = resultData.getPosterBackgroundImage();
                }
                ImageLoader.loadImage$default(imageLoader, resultviewPreviewPoster, posterImage, resultData.getPosterHeaders(), (Function1) null, 4, (Object) null);
            } else {
                ImageLoader imageLoader2 = ImageLoader.INSTANCE;
                ImageView resultviewPreviewPoster2 = bottomResultviewPreviewBindingShowPreviewPopupDialog2.resultviewPreviewPoster;
                Intrinsics.checkNotNullExpressionValue(resultviewPreviewPoster2, "resultviewPreviewPoster");
                String posterBackgroundImage = resultData.getPosterBackgroundImage();
                if (posterBackgroundImage == null) {
                    posterBackgroundImage = resultData.getPosterImage();
                }
                ImageLoader.loadImage$default(imageLoader2, resultviewPreviewPoster2, posterBackgroundImage, resultData.getPosterHeaders(), (Function1) null, 4, (Object) null);
            }
            onCreate$setUserData(mainActivity, mainActivity.getSyncViewModel().getUserData().getValue());
            onCreate$setWatchStatus(mainActivity, mainActivity.getViewModel().getWatchStatus().getValue());
            onCreate$setSubscribeStatus(mainActivity, mainActivity.getViewModel().getSubscribeStatus().getValue());
            bottomResultviewPreviewBindingShowPreviewPopupDialog2.resultviewPreviewBookmark.setOnClickListener(new View.OnClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda17
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MainActivity.onCreate$lambda$14$1$0(this.f$0, view);
                }
            });
            LifecycleKt.observeNullable(mainActivity, mainActivity.getViewModel().getFavoriteStatus(), new Function1() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MainActivity.onCreate$lambda$14$1$1(bottomResultviewPreviewBindingShowPreviewPopupDialog2, (Boolean) obj);
                }
            });
            bottomResultviewPreviewBindingShowPreviewPopupDialog2.resultviewPreviewFavorite.setOnClickListener(new View.OnClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda19
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MainActivity.onCreate$lambda$14$1$2(this.f$0, view);
                }
            });
            if (Globals.INSTANCE.isLayout(1)) {
                bottomResultviewPreviewBindingShowPreviewPopupDialog2.resultviewPreviewDescription.setOnClickListener(new View.OnClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda20
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MainActivity.onCreate$lambda$14$1$3(resultData, view);
                    }
                });
            }
            bottomResultviewPreviewBindingShowPreviewPopupDialog2.resultviewPreviewMoreInfo.setOnClickListener(new View.OnClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda21
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MainActivity.onCreate$lambda$14$1$4(this.f$0, view);
                }
            });
        }
        return Unit.INSTANCE;
    }

// Method: onCreate$lambda$14$1$0(com.lagradost.cloudstream3.MainActivity, android.view.View): void (overload=0, repr=java, evidence=ev_2de8a4c5a728a2662909dd10687ff57c9e93d0a943f7683d10b7755e64e8409b)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$14$1$0(final MainActivity mainActivity, View view) {
        SyncWatchType status;
        SyncAPI.AbstractSyncStatus abstractSyncStatus;
        if (mainActivity.isLocalList) {
            WatchType value = mainActivity.getViewModel().getWatchStatus().getValue();
            if (value == null) {
                value = WatchType.NONE;
            }
            SingleSelectionHelper singleSelectionHelper = SingleSelectionHelper.INSTANCE;
            MainActivity mainActivity2 = mainActivity;
            EnumEntries<WatchType> entries = WatchType.getEntries();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
            Iterator<WatchType> it = entries.iterator();
            while (it.hasNext()) {
                arrayList.add(mainActivity.getString(it.next().getStringRes()));
            }
            List<String> list = CollectionsKt.toList(arrayList);
            int iOrdinal = value.ordinal();
            String string = mainActivity.getString(R.string.action_add_to_bookmarks);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            singleSelectionHelper.showBottomDialog(mainActivity2, list, iOrdinal, string, false, new Function0() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            }, new Function1() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MainActivity.onCreate$lambda$14$1$0$2(this.f$0, ((Integer) obj).intValue());
                }
            });
            return;
        }
        Resource<SyncAPI.AbstractSyncStatus> value2 = mainActivity.getSyncViewModel().getUserData().getValue();
        Resource.Success success = value2 instanceof Resource.Success ? (Resource.Success) value2 : null;
        if (success == null || (abstractSyncStatus = (SyncAPI.AbstractSyncStatus) success.getValue()) == null || (status = abstractSyncStatus.getStatus()) == null) {
            status = SyncWatchType.NONE;
        }
        SingleSelectionHelper singleSelectionHelper2 = SingleSelectionHelper.INSTANCE;
        MainActivity mainActivity3 = mainActivity;
        EnumEntries<SyncWatchType> entries2 = SyncWatchType.getEntries();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries2, 10));
        Iterator<SyncWatchType> it2 = entries2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(mainActivity.getString(it2.next().getStringRes()));
        }
        List<String> list2 = CollectionsKt.toList(arrayList2);
        int iOrdinal2 = status.ordinal();
        String string2 = mainActivity.getString(R.string.action_add_to_bookmarks);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        singleSelectionHelper2.showBottomDialog(mainActivity3, list2, iOrdinal2, string2, false, new Function0() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function1() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda28
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainActivity.onCreate$lambda$14$1$0$5(this.f$0, ((Integer) obj).intValue());
            }
        });
    }

// Method: onCreate$lambda$14$1$0$1(): kotlin.Unit (overload=0, repr=smali, evidence=ev_4c9c6b9434d26f581a95a9ff0e158dade80369f96603940eeddb0ae55459d550)
.method private static final onCreate$lambda$14$1$0$1()Lkotlin/Unit;
    .registers 1

    .line 1623
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

// Method: onCreate$lambda$14$1$0$2(com.lagradost.cloudstream3.MainActivity, int): kotlin.Unit (overload=0, repr=java, evidence=ev_54eb2ea587c07bb0237926853b5744aaf4406cb551dfa8b68a4104468744e0e1)
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$14$1$0$2(MainActivity mainActivity, int i) {
        ResultViewModel2.updateWatchStatus$default(mainActivity.getViewModel(), WatchType.getEntries().get(i), mainActivity, null, null, 12, null);
        return Unit.INSTANCE;
    }

// Method: onCreate$lambda$14$1$0$4(): kotlin.Unit (overload=0, repr=smali, evidence=ev_c0e516d8853cbf5ea180469da2a8c281e8c760d480e9d2d86ba4149b15010b23)
.method private static final onCreate$lambda$14$1$0$4()Lkotlin/Unit;
    .registers 1

    .line 1639
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

// Method: onCreate$lambda$14$1$0$5(com.lagradost.cloudstream3.MainActivity, int): kotlin.Unit (overload=0, repr=java, evidence=ev_3ae9bad4602876dcc4592d6c48a98fe3e47311325c4da62618ff9bb64c9a976d)
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$14$1$0$5(MainActivity mainActivity, int i) {
        mainActivity.getSyncViewModel().setStatus(SyncWatchType.getEntries().get(i).getInternalId());
        mainActivity.getSyncViewModel().publishUserData();
        return Unit.INSTANCE;
    }

// Method: onCreate$lambda$14$1$1(com.lagradost.cloudstream3.databinding.BottomResultviewPreviewBinding, java.lang.Boolean): kotlin.Unit (overload=0, repr=java, evidence=ev_48ed2c58a4bba8a93ec18ab9fee0b87cd67dd2b4e8d75819e9e58b2bb778b0f1)
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$14$1$1(BottomResultviewPreviewBinding bottomResultviewPreviewBinding, Boolean bool) {
        int i;
        ImageView resultviewPreviewFavorite = bottomResultviewPreviewBinding.resultviewPreviewFavorite;
        Intrinsics.checkNotNullExpressionValue(resultviewPreviewFavorite, "resultviewPreviewFavorite");
        resultviewPreviewFavorite.setVisibility(bool != null ? 0 : 8);
        if (bool == null) {
            return Unit.INSTANCE;
        }
        if (bool.booleanValue()) {
            i = R.drawable.ic_baseline_favorite_24;
        } else {
            i = R.drawable.ic_baseline_favorite_border_24;
        }
        bottomResultviewPreviewBinding.resultviewPreviewFavorite.setImageResource(i);
        return Unit.INSTANCE;
    }

// Method: onCreate$lambda$14$1$2(com.lagradost.cloudstream3.MainActivity, android.view.View): void (overload=0, repr=java, evidence=ev_f332fd95d18faf25b9b7e4cfa09ade328b90198622b27c5e58aa6aaa45264796)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$14$1$2(final MainActivity mainActivity, View view) {
        mainActivity.getViewModel().toggleFavoriteStatus(mainActivity, new Function1() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainActivity.onCreate$lambda$14$1$2$0(this.f$0, (Boolean) obj);
            }
        });
    }

// Method: onCreate$lambda$14$1$2$0(com.lagradost.cloudstream3.MainActivity, java.lang.Boolean): kotlin.Unit (overload=0, repr=java, evidence=ev_ea51ed37e3cdaa231020d66b26948a1c28738f25596c91b0dac519a8237f5c5a)
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$14$1$2$0(MainActivity mainActivity, Boolean bool) {
        int i;
        String strAsStringNull;
        ResultData resultData;
        if (bool == null) {
            return Unit.INSTANCE;
        }
        if (bool.booleanValue()) {
            i = R.string.favorite_added;
        } else {
            i = R.string.favorite_removed;
        }
        Resource<ResultData> value = mainActivity.getViewModel().getPage().getValue();
        Resource.Success success = value instanceof Resource.Success ? (Resource.Success) value : null;
        if ((success == null || (resultData = (ResultData) success.getValue()) == null || (strAsStringNull = resultData.getTitle()) == null) && (strAsStringNull = TextUtilKt.txt(R.string.no_data, new Object[0]).asStringNull(mainActivity)) == null) {
            strAsStringNull = "";
        }
        CommonActivity.INSTANCE.showToast(TextUtilKt.txt(i, strAsStringNull), (Integer) 0);
        return Unit.INSTANCE;
    }

// Method: onCreate$lambda$14$1$3(com.lagradost.cloudstream3.ui.result.ResultData, android.view.View): void (overload=0, repr=java, evidence=ev_6bf8139d7eeae1223e8da6b79d6577d02a1fbc742b1e62e1d717e182eafb59f6)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$14$1$3(ResultData resultData, View view) {
        Context context = view.getContext();
        if (context != null) {
            new AlertDialog.Builder(context, R.style.AlertDialogCustom).setMessage(AppContextUtils.INSTANCE.html(resultData.getPlotText().asString(context))).setTitle(resultData.getPlotHeaderText().asString(context)).show();
        }
    }

// Method: onCreate$lambda$14$1$4(com.lagradost.cloudstream3.MainActivity, android.view.View): void (overload=0, repr=java, evidence=ev_1e1cb1945f4079f607d1fc3803b5230fd68b364d417c014de2dfeaad03a96d6d)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$14$1$4(MainActivity mainActivity, View view) {
        mainActivity.getViewModel().clear();
        mainActivity.hidePreviewPopupDialog();
        SearchResponse searchResponse = mainActivity.lastPopup;
        if (searchResponse != null) {
            AppContextUtils.loadSearchResult$default(AppContextUtils.INSTANCE, mainActivity, searchResponse, 0, null, 6, null);
        }
    }

// Method: onCreate$lambda$15(com.lagradost.cloudstream3.MainActivity, android.content.SharedPreferences, androidx.navigation.NavController, androidx.navigation.NavDestination, android.os.Bundle): void (overload=0, repr=java, evidence=ev_6e728935aea33dd8dc0d7562b595ea3152808aadc466955bbb3bf23e396d4fd8)
    static final void onCreate$lambda$15(final MainActivity mainActivity, final SharedPreferences sharedPreferences, NavController navController, NavDestination navDestination, Bundle bundle) throws Exception {
        String str;
        Intrinsics.checkNotNullParameter(navController, "<unused var>");
        Intrinsics.checkNotNullParameter(navDestination, "navDestination");
        mainActivity.updateNavBar(navDestination);
        if (mainActivity.matchDestination(navDestination, R.id.navigation_search) && (str = nextSearchQuery) != null && !StringsKt.isBlank(str) && bundle != null) {
            bundle.putString(SearchFragment.SEARCH_QUERY, nextSearchQuery);
        }
        if (mainActivity.matchDestination(navDestination, R.id.navigation_home)) {
            BackPressedCallbackHelper.INSTANCE.attachBackPressedCallback(mainActivity, "MainActivity", new Function1() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MainActivity.onCreate$lambda$15$1(this.f$0, sharedPreferences, (BackPressedCallbackHelper.CallbackHelper) obj);
                }
            });
        } else {
            BackPressedCallbackHelper.INSTANCE.detachBackPressedCallback(mainActivity, "MainActivity");
        }
    }

// Method: onCreate$lambda$15$1(com.lagradost.cloudstream3.MainActivity, android.content.SharedPreferences, com.lagradost.cloudstream3.utils.BackPressedCallbackHelper$CallbackHelper): kotlin.Unit (overload=0, repr=java, evidence=ev_6fd00cd63fd1818e4d4dcbb0a7ffe1893ef975c579af05e64c061fa3fe7c298f)
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$15$1(MainActivity mainActivity, SharedPreferences sharedPreferences, BackPressedCallbackHelper.CallbackHelper attachBackPressedCallback) {
        Intrinsics.checkNotNullParameter(attachBackPressedCallback, "$this$attachBackPressedCallback");
        Intrinsics.checkNotNull(sharedPreferences);
        mainActivity.showConfirmExitDialog(sharedPreferences);
        return Unit.INSTANCE;
    }

// Method: onCreate$lambda$16$0(com.lagradost.cloudstream3.MainActivity, androidx.navigation.NavController, android.view.MenuItem): boolean (overload=0, repr=java, evidence=ev_c8949831fc6159a2bbe7905b2fea1d9689b8708f44cb8f2c79bba6a06039ffb4)
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$16$0(MainActivity mainActivity, NavController navController, MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return mainActivity.onNavDestinationSelected(item, navController);
    }

// Method: onCreate$lambda$18$0(com.lagradost.cloudstream3.MainActivity, androidx.navigation.NavController, android.view.MenuItem): boolean (overload=0, repr=java, evidence=ev_90cd61df8169b0154b2a6e6d1d1088b5cc604586d8da3b73904e153ffcb4a67a)
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$18$0(MainActivity mainActivity, NavController navController, MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return mainActivity.onNavDestinationSelected(item, navController);
    }

// Method: onCreate$lambda$18$2(com.lagradost.cloudstream3.MainActivity, android.view.View): void (overload=0, repr=java, evidence=ev_36266f99d00726910c63e33607cacfeb6884d0fd338c5ffe661a987dcb49985b)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$18$2(MainActivity mainActivity, View view) {
        AccountHelper.INSTANCE.showAccountSelectLinear(mainActivity);
    }

// Method: onCreate$lambda$18$3(android.widget.ImageView, android.widget.LinearLayout, com.lagradost.cloudstream3.utils.DataStoreHelper$Account): kotlin.Unit (overload=0, repr=java, evidence=ev_e5b4f4bcefa7d455db2bc42d5c8aaafde31381c5b562f29daaf6888f350645dd)
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$18$3(ImageView imageView, LinearLayout linearLayout, DataStoreHelper.Account account) {
        if (account != null) {
            if (imageView != null) {
                ImageLoader.loadImage$default(ImageLoader.INSTANCE, imageView, account.getImage(), (Function1) null, 2, (Object) null);
            }
            Intrinsics.checkNotNull(linearLayout);
            linearLayout.setVisibility(0);
        } else {
            Intrinsics.checkNotNull(linearLayout);
            linearLayout.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

// Method: onCreate$lambda$18$noFocus(android.view.View): void (overload=0, repr=java, evidence=ev_180362210b4b7d13e5bb0801047576d2a8eb7a853783a7fcf2839face552eeda)
    private static final void onCreate$lambda$18$noFocus(View view) {
        view.setTag(view.getContext().getString(R.string.tv_no_focus_tag));
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            Iterator<View> it = ViewGroupKt.getChildren(viewGroup).iterator();
            while (it.hasNext()) {
                onCreate$lambda$18$noFocus(it.next());
            }
        }
    }

// Method: onCreate$lambda$2(kotlin.jvm.functions.Function1, java.lang.Object): void (overload=0, repr=smali, evidence=ev_37f7f258f1a0397911e1672fa8ca167a1bb6e223444b682a4a55d2736ceb218b)
.method static final onCreate$lambda$2(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V
    .registers 2

    .line 1278
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

// Method: onCreate$lambda$20(com.lagradost.cloudstream3.MainActivity, android.view.View): boolean (overload=0, repr=java, evidence=ev_01c97a342b7845435e08bdf62c2eaf07f583109eecb8fce5d059fd01ab9eb1fc)
    static final boolean onCreate$lambda$20(MainActivity mainActivity, View view) {
        FrameLayout root;
        ActivityMainBinding activityMainBinding = mainActivity.binding;
        RecyclerView recyclerView = (activityMainBinding == null || (root = activityMainBinding.getRoot()) == null) ? null : (RecyclerView) root.findViewById(R.id.home_master_recycler);
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(0);
        }
        return recyclerView != null;
    }

// Method: onCreate$lambda$21(com.lagradost.cloudstream3.MainActivity, android.view.View): boolean (overload=0, repr=java, evidence=ev_2209015675b6021280d30d2a09a9a2b7b28674383f5eb4f582ffe722121b2a64)
    static final boolean onCreate$lambda$21(MainActivity mainActivity, View view) {
        FrameLayout root;
        ViewPager2 viewPager2;
        Sequence<View> children;
        ActivityMainBinding activityMainBinding = mainActivity.binding;
        if (activityMainBinding == null || (root = activityMainBinding.getRoot()) == null || (viewPager2 = (ViewPager2) root.findViewById(R.id.viewpager)) == null) {
            return false;
        }
        try {
            View view2 = ViewGroupKt.get(viewPager2, 0);
            RecyclerView recyclerView = view2 instanceof RecyclerView ? (RecyclerView) view2 : null;
            if (recyclerView != null && (children = ViewGroupKt.getChildren(recyclerView)) != null) {
                Iterator<View> it = children.iterator();
                while (it.hasNext()) {
                    RecyclerView recyclerView2 = (RecyclerView) it.next().findViewById(R.id.page_recyclerview);
                    if (recyclerView2 != null) {
                        recyclerView2.smoothScrollToPosition(0);
                    }
                }
                return true;
            }
            return false;
        } catch (IndexOutOfBoundsException unused) {
            return true;
        } catch (Throwable th) {
            ArchComponentExtKt.logError(th);
            return true;
        }
    }

// Method: onCreate$lambda$22(com.lagradost.cloudstream3.MainActivity, android.view.View): boolean (overload=0, repr=java, evidence=ev_ef741cfd106036118d39e31636bdd185e56fe1572077b1f1ada37805c0ae0b57)
    static final boolean onCreate$lambda$22(MainActivity mainActivity, View view) {
        FrameLayout root;
        RecyclerView recyclerView;
        Integer[] numArr = {Integer.valueOf(R.id.search_master_recycler), Integer.valueOf(R.id.search_autofit_results), Integer.valueOf(R.id.search_history_recycler)};
        for (int i = 0; i < 3; i++) {
            int iIntValue = numArr[i].intValue();
            ActivityMainBinding activityMainBinding = mainActivity.binding;
            if (activityMainBinding == null || (root = activityMainBinding.getRoot()) == null || (recyclerView = (RecyclerView) root.findViewById(iIntValue)) == null) {
                return false;
            }
            recyclerView.smoothScrollToPosition(0);
        }
        return true;
    }

// Method: onCreate$lambda$23(com.lagradost.cloudstream3.MainActivity, android.view.View): boolean (overload=0, repr=java, evidence=ev_dad9bd5c6e3e08d977e8a0a0e342ad6128cd79e6e2bbfc3d54cf58ebad58766e)
    static final boolean onCreate$lambda$23(MainActivity mainActivity, View view) {
        RecyclerView recyclerView;
        FrameLayout root;
        FrameLayout root2;
        ActivityMainBinding activityMainBinding = mainActivity.binding;
        if (activityMainBinding == null || (root2 = activityMainBinding.getRoot()) == null || (recyclerView = (RecyclerView) root2.findViewById(R.id.download_list)) == null) {
            ActivityMainBinding activityMainBinding2 = mainActivity.binding;
            recyclerView = (activityMainBinding2 == null || (root = activityMainBinding2.getRoot()) == null) ? null : (RecyclerView) root.findViewById(R.id.download_child_list);
        }
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(0);
        }
        return recyclerView != null;
    }

// Method: onCreate$lambda$26(com.lagradost.cloudstream3.MainActivity, com.lagradost.cloudstream3.utils.BackPressedCallbackHelper$CallbackHelper): kotlin.Unit (overload=0, repr=java, evidence=ev_a5167e82946e07784cf88214577a2cd624e8cdea5b99d0592757fbdee2c0ebf3)
    static final Unit onCreate$lambda$26(MainActivity mainActivity, BackPressedCallbackHelper.CallbackHelper attachBackPressedCallback) {
        Intrinsics.checkNotNullParameter(attachBackPressedCallback, "$this$attachBackPressedCallback");
        UIHelper.INSTANCE.setNavigationBarColorCompat(mainActivity, R.attr.primaryGrayBackground);
        CommonActivity.INSTANCE.updateLocale(mainActivity);
        attachBackPressedCallback.runDefault();
        return Unit.INSTANCE;
    }

// Method: onCreate$lambda$3(com.lagradost.cloudstream3.MainActivity): kotlin.Unit (overload=0, repr=java, evidence=ev_9935e27defd3998f7f0a0e88ef1a8bd7df62096bd4c665b21e084803a01a2be0)
    static final Unit onCreate$lambda$3(final MainActivity mainActivity) {
        DataStore dataStore = DataStore.INSTANCE;
        MainActivity mainActivity2 = mainActivity;
        Object obj = null;
        try {
            String string = dataStore.getSharedPrefs(mainActivity2).getString("VERSION_NAME", null);
            if (string != null) {
                Object value = dataStore.getMapper().readValue(string, (Class<Object>) String.class);
                Intrinsics.checkNotNullExpressionValue(value, "readValue(...)");
                obj = value;
            }
        } catch (Exception unused) {
        }
        String str = (String) obj;
        if (str == null) {
            str = "";
        }
        if (!Intrinsics.areEqual(BuildConfig.VERSION_NAME, str)) {
            DataStore.INSTANCE.setKey(mainActivity2, "VERSION_NAME", BuildConfig.VERSION_NAME);
            if (str.length() == 0) {
                return Unit.INSTANCE;
            }
            ArchComponentExtKt.safe(new Function0() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivity.onCreate$lambda$3$0(this.f$0);
                }
            });
            ArchComponentExtKt.safe(new Function0() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivity.onCreate$lambda$3$1(this.f$0);
                }
            });
        }
        return Unit.INSTANCE;
    }

// Method: onCreate$lambda$3$0(com.lagradost.cloudstream3.MainActivity): kotlinx.coroutines.Job (overload=0, repr=java, evidence=ev_2b55bbd1fbbb5e93a3e66d326e32c8157a714f63d2bee25136611bae9feabaa5)
    /* JADX INFO: Access modifiers changed from: private */
    public static final Job onCreate$lambda$3$0(MainActivity mainActivity) {
        return BackupUtils.INSTANCE.backup(mainActivity);
    }

// Method: onCreate$lambda$3$1(com.lagradost.cloudstream3.MainActivity): kotlin.Unit (overload=0, repr=java, evidence=ev_6dd7e2a1c1e8a2ad5f0050643b976ba58d0a711051ae1ccbf2094ba0b7924143)
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$3$1(MainActivity mainActivity) {
        PluginManager.INSTANCE.deleteAllOatFiles(mainActivity);
        return Unit.INSTANCE;
    }

// Method: onCreate$lambda$4(): void (overload=0, repr=smali, evidence=ev_c0fa9e0b00203215344d66fb88f3d0cd5ecfb49c955c3d661119d54ccacb69f6)
.method private static final onCreate$lambda$4()V
    .registers 3

    .line 1314
    sget-object v0, Lcom/lagradost/cloudstream3/MainActivity$TvFocus;->INSTANCE:Lcom/lagradost/cloudstream3/MainActivity$TvFocus;

    sget-object v1, Lcom/lagradost/cloudstream3/MainActivity$TvFocus;->INSTANCE:Lcom/lagradost/cloudstream3/MainActivity$TvFocus;

    invoke-virtual {v1}, Lcom/lagradost/cloudstream3/MainActivity$TvFocus;->getLastFocus()Ljava/lang/ref/WeakReference;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Lcom/lagradost/cloudstream3/MainActivity$TvFocus;->updateFocusView(Landroid/view/View;Z)V

    return-void
.end method

// Method: onCreate$lambda$5(android.view.View, android.view.View): void (overload=0, repr=smali, evidence=ev_479ca509e23a6eb5996d0da970365fac89232253a29a520eeb7ad3628c3dad9b)
.method private static final onCreate$lambda$5(Landroid/view/View;Landroid/view/View;)V
    .registers 5

    .line 1317
    sget-object p0, Lcom/lagradost/cloudstream3/MainActivity$TvFocus;->INSTANCE:Lcom/lagradost/cloudstream3/MainActivity$TvFocus;

    const/4 v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {p0, p1, v2, v0, v1}, Lcom/lagradost/cloudstream3/MainActivity$TvFocus;->updateFocusView$default(Lcom/lagradost/cloudstream3/MainActivity$TvFocus;Landroid/view/View;ZILjava/lang/Object;)V

    return-void
.end method

// Method: onCreate$lambda$6(java.util.List, android.view.View, android.view.View): void (overload=0, repr=java, evidence=ev_a8aa0468b5d7149c6706a8264b17b5fedf5b99874cb57fbf6a05d82d99007fda)
    static final void onCreate$lambda$6(List list, View view, View view2) {
        if (CollectionsKt.contains(list, view2 != null ? Integer.valueOf(view2.getId()) : null)) {
            return;
        }
        INSTANCE.centerView(view2);
    }

// Method: onCreate$lambda$9(): kotlin.Unit (overload=0, repr=java, evidence=ev_2365744cd4b06610292268a9f33af56215612cf84091523a8a9b5c42d02d214c)
    static final Unit onCreate$lambda$9() {
        CommonActivity.INSTANCE.showToast(R.string.safe_mode_file, (Integer) 1);
        return Unit.INSTANCE;
    }

// Method: onCreate$setSubscribeStatus(com.lagradost.cloudstream3.MainActivity, java.lang.Boolean): void (overload=0, repr=java, evidence=ev_604c65cd4249a6cee9e3bdded19355dfb323363a67963de7c4798eab1f78897c)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$setSubscribeStatus(final MainActivity mainActivity, Boolean bool) {
        final ImageView imageView;
        int i;
        BottomResultviewPreviewBinding bottomResultviewPreviewBinding = mainActivity.bottomPreviewBinding;
        if (bottomResultviewPreviewBinding == null || (imageView = bottomResultviewPreviewBinding.resultviewPreviewSubscribe) == null) {
            return;
        }
        if (bool != null) {
            if (bool.booleanValue()) {
                i = R.drawable.ic_baseline_notifications_active_24;
            } else {
                i = R.drawable.baseline_notifications_none_24;
            }
            imageView.setImageResource(i);
        }
        imageView.setVisibility(bool != null ? 0 : 8);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda31
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$setSubscribeStatus$lambda$13$0(this.f$0, imageView, view);
            }
        });
    }

// Method: onCreate$setSubscribeStatus$lambda$13$0(com.lagradost.cloudstream3.MainActivity, android.widget.ImageView, android.view.View): void (overload=0, repr=java, evidence=ev_3e3d21a8c9f53d56354e79d2a8f2ee3085bfe3af599c4026b769cf1dedf29b1d)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$setSubscribeStatus$lambda$13$0(final MainActivity mainActivity, final ImageView imageView, View view) {
        mainActivity.getViewModel().toggleSubscriptionStatus(imageView.getContext(), new Function1() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainActivity.onCreate$setSubscribeStatus$lambda$13$0$0(imageView, mainActivity, (Boolean) obj);
            }
        });
    }

// Method: onCreate$setSubscribeStatus$lambda$13$0$0(android.widget.ImageView, com.lagradost.cloudstream3.MainActivity, java.lang.Boolean): kotlin.Unit (overload=0, repr=java, evidence=ev_8457d605fa19a75ee62bc6468d4907a6ae6fd070717a79910571027cdb0a9d75)
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$setSubscribeStatus$lambda$13$0$0(ImageView imageView, MainActivity mainActivity, Boolean bool) {
        int i;
        String strAsStringNull;
        ResultData resultData;
        if (bool == null) {
            return Unit.INSTANCE;
        }
        if (bool.booleanValue()) {
            SubscriptionWorkManager.INSTANCE.enqueuePeriodicWork(imageView.getContext());
            i = R.string.subscription_new;
        } else {
            i = R.string.subscription_deleted;
        }
        Resource<ResultData> value = mainActivity.getViewModel().getPage().getValue();
        Resource.Success success = value instanceof Resource.Success ? (Resource.Success) value : null;
        if ((success == null || (resultData = (ResultData) success.getValue()) == null || (strAsStringNull = resultData.getTitle()) == null) && (strAsStringNull = TextUtilKt.txt(R.string.no_data, new Object[0]).asStringNull(imageView.getContext())) == null) {
            strAsStringNull = "";
        }
        CommonActivity.INSTANCE.showToast(TextUtilKt.txt(i, strAsStringNull), (Integer) 0);
        return Unit.INSTANCE;
    }

// Method: onCreate$setUserData(com.lagradost.cloudstream3.MainActivity, com.lagradost.cloudstream3.mvvm.Resource<? extends com.lagradost.cloudstream3.syncproviders.SyncAPI$AbstractSyncStatus>): void (overload=0, repr=java, evidence=ev_6d1f94f6f10890cf0f4badbd965a5cf32e970168999a8e2a9f26c668eee9f3ec)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$setUserData(MainActivity mainActivity, Resource<? extends SyncAPI.AbstractSyncStatus> resource) {
        BottomResultviewPreviewBinding bottomResultviewPreviewBinding;
        if (mainActivity.isLocalList || (bottomResultviewPreviewBinding = mainActivity.bottomPreviewBinding) == null) {
            return;
        }
        if (resource instanceof Resource.Success) {
            bottomResultviewPreviewBinding.resultviewPreviewBookmark.setEnabled(true);
            Resource.Success success = (Resource.Success) resource;
            bottomResultviewPreviewBinding.resultviewPreviewBookmark.setText(((SyncAPI.AbstractSyncStatus) success.getValue()).getStatus().getStringRes());
            bottomResultviewPreviewBinding.resultviewPreviewBookmark.setIconResource(((SyncAPI.AbstractSyncStatus) success.getValue()).getStatus().getIconRes());
            return;
        }
        if (resource instanceof Resource.Failure) {
            bottomResultviewPreviewBinding.resultviewPreviewBookmark.setEnabled(false);
            bottomResultviewPreviewBinding.resultviewPreviewBookmark.setIconResource(R.drawable.ic_baseline_bookmark_border_24);
            bottomResultviewPreviewBinding.resultviewPreviewBookmark.setText(((Resource.Failure) resource).getErrorString());
        } else {
            bottomResultviewPreviewBinding.resultviewPreviewBookmark.setEnabled(false);
            bottomResultviewPreviewBinding.resultviewPreviewBookmark.setIconResource(R.drawable.ic_baseline_bookmark_border_24);
            bottomResultviewPreviewBinding.resultviewPreviewBookmark.setText(R.string.loading);
        }
    }

// Method: onCreate$setWatchStatus(com.lagradost.cloudstream3.MainActivity, com.lagradost.cloudstream3.ui.WatchType): void (overload=0, repr=java, evidence=ev_bfeceb24c7616f4376f9ea32cca734b37738af7050b0a4676e2b5a2c4ded1346)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$setWatchStatus(MainActivity mainActivity, WatchType watchType) {
        BottomResultviewPreviewBinding bottomResultviewPreviewBinding;
        MaterialButton materialButton;
        if (!mainActivity.isLocalList || watchType == null || (bottomResultviewPreviewBinding = mainActivity.bottomPreviewBinding) == null || (materialButton = bottomResultviewPreviewBinding.resultviewPreviewBookmark) == null) {
            return;
        }
        materialButton.setIconResource(watchType.getIconRes());
        materialButton.setText(watchType.getStringRes());
    }

// Method: onCreateView(java.lang.String, android.content.Context, android.util.AttributeSet): android.view.View (overload=0, repr=java, evidence=ev_f85a944115be5d36706cf0bba37ed9f0b37623ba775554599b33cedf1bdc8edc)
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String name, Context context, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        MainActivity mainActivity = this;
        setViewModel((ResultViewModel2) new ViewModelProvider(mainActivity).get(ResultViewModel2.class));
        setSyncViewModel((SyncViewModel) new ViewModelProvider(mainActivity).get(SyncViewModel.class));
        return super.onCreateView(name, context, attrs);
    }

// Method: onDestroy(): void (overload=0, repr=java, evidence=ev_1a0dd63b50acc4b0b12788c14c56a2176cb0f5ef54b78e8fa245a819624ff723)
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() throws Exception {
        for (String str : INSTANCE.getFilesToDelete()) {
            if (FilesKt.deleteRecursively(new File(str))) {
                Log.d(TAG, "Deleted temporary file: " + str);
            } else {
                Log.d(TAG, "Failed to delete temporary file: " + str);
            }
        }
        INSTANCE.setFilesToDelete(SetsKt.emptySet());
        Intent intent = new Intent();
        intent.setAction("restart_service");
        intent.setClass(this, VideoDownloadRestartReceiver.class);
        sendBroadcast(intent);
        afterPluginsLoadedEvent.minusAssign(new AnonymousClass2(this));
        BackPressedCallbackHelper.INSTANCE.detachBackPressedCallback(this, "MainActivityDefault");
        super.onDestroy();
    }

// Method: onDialogDismissed(int): void (overload=0, repr=java, evidence=ev_3f74fed9ff6148779df567db91b4305d05471d0cd41c2063b02ce1ba122a59fa)
    @Override // com.jaredrummler.android.colorpicker.ColorPickerDialogListener
    public void onDialogDismissed(int dialogId) {
        CommonActivity.INSTANCE.getOnDialogDismissedEvent().invoke(Integer.valueOf(dialogId));
    }

// Method: onKeyDown(int, android.view.KeyEvent): boolean (overload=0, repr=java, evidence=ev_7965ba7705f2a10bf71756030f6e867f16960c0e74230baa2f816710a4e6b3ee)
    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        Boolean boolOnKeyDown = CommonActivity.INSTANCE.onKeyDown(this, keyCode, event);
        return boolOnKeyDown != null ? boolOnKeyDown.booleanValue() : super.onKeyDown(keyCode, event);
    }

// Method: onNavDestinationSelected(android.view.MenuItem, androidx.navigation.NavController): boolean (overload=0, repr=java, evidence=ev_7a30cea0203ab7a2d5f6b325e800b50667336137c4612197a7a659567a47c31d)
    private final boolean onNavDestinationSelected(MenuItem item, NavController navController) {
        Integer numValueOf;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastNavTime < 400) {
            return false;
        }
        this.lastNavTime = jCurrentTimeMillis;
        int itemId = item.getItemId();
        NavDestination currentDestination = navController.getCurrentDestination();
        if (currentDestination != null && currentDestination.getId() == itemId) {
            return false;
        }
        if (itemId == R.id.navigation_search || itemId == R.id.navigation_library) {
            numValueOf = Integer.valueOf(R.id.main_search);
        } else {
            numValueOf = itemId == R.id.navigation_downloads ? Integer.valueOf(R.id.download_appbar) : null;
        }
        if (numValueOf != null && Globals.INSTANCE.isLayout(6)) {
            ActivityMainBinding activityMainBinding = this.binding;
            NavigationRailView navigationRailView = activityMainBinding != null ? activityMainBinding.navRailView : null;
            if (navigationRailView != null) {
                navigationRailView.setNextFocusRightId(numValueOf.intValue());
                Integer[] numArr = {Integer.valueOf(R.id.navigation_downloads), Integer.valueOf(R.id.navigation_home), Integer.valueOf(R.id.navigation_search), Integer.valueOf(R.id.navigation_library), Integer.valueOf(R.id.navigation_settings)};
                for (int i = 0; i < 5; i++) {
                    View viewFindViewById = navigationRailView.findViewById(numArr[i].intValue());
                    if (viewFindViewById != null) {
                        viewFindViewById.setNextFocusRightId(numValueOf.intValue());
                    }
                }
            }
        }
        NavOptions.Builder popExitAnim = new NavOptions.Builder().setLaunchSingleTop(true).setRestoreState(true).setEnterAnim(R.anim.enter_anim).setExitAnim(R.anim.exit_anim).setPopEnterAnim(R.anim.pop_enter).setPopExitAnim(R.anim.pop_exit);
        if ((item.getOrder() & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            popExitAnim.setPopUpTo(NavGraph.INSTANCE.findStartDestination(navController.getGraph()).getId(), false, true);
        }
        try {
            navController.navigate(itemId, (Bundle) null, popExitAnim.build());
            NavDestination currentDestination2 = navController.getCurrentDestination();
            return currentDestination2 != null && matchDestination(currentDestination2, itemId);
        } catch (IllegalArgumentException e) {
            Log.e("NavigationError", "Failed to navigate: " + e.getMessage());
            return false;
        }
    }

// Method: onNewIntent(android.content.Intent): void (overload=0, repr=java, evidence=ev_e1fda035205c6f82400e72284a785c9a32d942d3d0b42d5048e8a4b0b7e63888)
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        handleAppIntent(intent);
        super.onNewIntent(intent);
    }

// Method: onPause(): void (overload=0, repr=java, evidence=ev_78a6c746a10c4c02e679d888a4016734c9432b9a2289b9c49c1961b37736b98b)
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        SessionManager sessionManager;
        super.onPause();
        this.gateHandler.removeCallbacks(this.gateRunnable);
        WaveStats.INSTANCE.onBackground();
        ApkInstaller.DelayedInstaller delayedInstaller = ApkInstaller.INSTANCE.getDelayedInstaller();
        if (delayedInstaller != null && delayedInstaller.startInstallation()) {
            Toast.makeText(this, R.string.update_started, 1).show();
        }
        try {
            if (!AppContextUtils.INSTANCE.isCastApiAvailable(this) || (sessionManager = this.mSessionManager) == null) {
                return;
            }
            sessionManager.removeSessionManagerListener(getMSessionManagerListener());
        } catch (Exception e) {
            ArchComponentExtKt.logError(e);
        }
    }

// Method: onResume(): void (overload=0, repr=java, evidence=ev_83fcd36014b059fdead3eea66ccc82f4925b07c5b8fec930cf32bb3173dff7c0)
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        SessionManager sessionManager;
        super.onResume();
        MainActivity mainActivity = this;
        WaveStats.INSTANCE.onForeground(mainActivity);
        MainActivity mainActivity2 = this;
        WaveAds.INSTANCE.warmUp(mainActivity2);
        scheduleGateCheck();
        long seq = RemoteConfig.INSTANCE.current(mainActivity).getSeq();
        applyRemoteConfig();
        Coroutines.INSTANCE.ioSafe(this, new AnonymousClass1(seq, null));
        afterPluginsLoadedEvent.plusAssign(new AnonymousClass2(this));
        CommonActivity.INSTANCE.setActivityInstance(mainActivity2);
        try {
            if (!AppContextUtils.INSTANCE.isCastApiAvailable(this) || (sessionManager = this.mSessionManager) == null) {
                return;
            }
            sessionManager.addSessionManagerListener(getMSessionManagerListener());
        } catch (Exception e) {
            ArchComponentExtKt.logError(e);
        }
    }

// Method: onUserLeaveHint(): void (overload=0, repr=java, evidence=ev_fd0c5405f2188221ee98a5156909424d8a9f71ab35161c9d48a8fa5f6b0a4212)
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        CommonActivity.INSTANCE.onUserLeaveHint(this);
    }

// Method: scheduleGateCheck(): void (overload=0, repr=java, evidence=ev_ee564fd82c406f1807293087de38a4258d8fc4a4545ec511fd8363bf8f1bada6)
    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleGateCheck() {
        this.gateHandler.removeCallbacks(this.gateRunnable);
        long jMsUntilNextGate = VerifyPrefs.INSTANCE.msUntilNextGate(this);
        if (jMsUntilNextGate <= 0) {
            this.gateLaunched = triggerAdGate();
        } else {
            this.gateHandler.postDelayed(this.gateRunnable, jMsUntilNextGate);
        }
    }

// Method: setBinding(com.lagradost.cloudstream3.databinding.ActivityMainBinding): void (overload=0, repr=java, evidence=ev_fea560780b34a644658902f7d346fb73d8d517f090362233da654da14815e5bc)
    public final void setBinding(ActivityMainBinding activityMainBinding) {
        this.binding = activityMainBinding;
    }

// Method: setLastPopup(com.lagradost.cloudstream3.SearchResponse): void (overload=0, repr=java, evidence=ev_30569f4ee8c86ecff38d855437680497546681d2e20981b9867e43c64a7ce9d2)
    public final void setLastPopup(SearchResponse searchResponse) {
        this.lastPopup = searchResponse;
    }

// Method: setLastPopupJob(kotlinx.coroutines.Job): void (overload=0, repr=java, evidence=ev_a8c4c4a27e5b0f0d88e3c32c1e5e8df20a4ee3bbcd7898fb6172bfa152d6235c)
    public final void setLastPopupJob(Job job) {
        this.lastPopupJob = job;
    }

// Method: setLocalList(boolean): void (overload=0, repr=java, evidence=ev_73fca41d54b525f008aef7ae98b8cd822e30e53f10f192c5bf656cb5ae199836)
    public final void setLocalList(boolean z) {
        this.isLocalList = z;
    }

// Method: setMSessionManager(com.google.android.gms.cast.framework.SessionManager): void (overload=0, repr=java, evidence=ev_3f31bc7b3419a057a69ef45ace854fb1e84902bd65dc81113a7e4250014ed99b)
    public final void setMSessionManager(SessionManager sessionManager) {
        this.mSessionManager = sessionManager;
    }

// Method: setSyncViewModel(com.lagradost.cloudstream3.ui.result.SyncViewModel): void (overload=0, repr=java, evidence=ev_470d0c6062e2452608cb0781127043d591be0c55aeb2c52d7ff12e5013a80a36)
    public final void setSyncViewModel(SyncViewModel syncViewModel) {
        Intrinsics.checkNotNullParameter(syncViewModel, "<set-?>");
        this.syncViewModel = syncViewModel;
    }

// Method: setViewModel(com.lagradost.cloudstream3.ui.result.ResultViewModel2): void (overload=0, repr=java, evidence=ev_7f197d68a45b91db262bd5ee1b766f57ecf4c14a214cb4527cc3640b251db4d6)
    public final void setViewModel(ResultViewModel2 resultViewModel2) {
        Intrinsics.checkNotNullParameter(resultViewModel2, "<set-?>");
        this.viewModel = resultViewModel2;
    }

// Method: showConfirmExitDialog(android.content.SharedPreferences): void (overload=0, repr=java, evidence=ev_a64fd0d4da8a0b724eb99237df048bf3feb932dd9405918e68635338ee5d6bf4)
    private final void showConfirmExitDialog(final SharedPreferences settingsManager) {
        int i = settingsManager.getInt(getString(R.string.confirm_exit_key), -1);
        if (i == 1 || (i == -1 && Globals.INSTANCE.isLayout(1))) {
            if (Globals.INSTANCE.isLayout(2)) {
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
            finish();
            return;
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.confirm_exit_dialog, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R.id.checkboxDontShowAgain);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        final CheckBox checkBox = (CheckBox) viewFindViewById;
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(viewInflate).setTitle(R.string.confirm_exit_dialog).setNegativeButton(R.string.no, new DialogInterface.OnClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda13
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                MainActivity.showConfirmExitDialog$lambda$0(dialogInterface, i2);
            }
        }).setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda14
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                MainActivity.showConfirmExitDialog$lambda$1(checkBox, settingsManager, this, dialogInterface, i2);
            }
        });
        AppContextUtils appContextUtils = AppContextUtils.INSTANCE;
        AlertDialog alertDialogShow = builder.show();
        Intrinsics.checkNotNullExpressionValue(alertDialogShow, "show(...)");
        AppContextUtils.setDefaultFocus$default(appContextUtils, alertDialogShow, 0, 1, null);
    }

// Method: showConfirmExitDialog$lambda$0(android.content.DialogInterface, int): void (overload=0, repr=java, evidence=ev_ac8e955698431de77f6a6169f7e28a2fb36c08d93355bd89f54b4cf2516d8c8d)
    static final void showConfirmExitDialog$lambda$0(DialogInterface dialogInterface, int i) {
    }

// Method: showConfirmExitDialog$lambda$1(android.widget.CheckBox, android.content.SharedPreferences, com.lagradost.cloudstream3.MainActivity, android.content.DialogInterface, int): void (overload=0, repr=java, evidence=ev_4bc6b0f1eb591acd284d5d8994cc90f646ff8d8bf35e84decdb9df8d06cf4ecc)
    static final void showConfirmExitDialog$lambda$1(CheckBox checkBox, SharedPreferences sharedPreferences, MainActivity mainActivity, DialogInterface dialogInterface, int i) {
        if (checkBox.isChecked()) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt(mainActivity.getString(R.string.confirm_exit_key), 1);
            editorEdit.commit();
        }
        if (Globals.INSTANCE.isLayout(2)) {
            System.exit(0);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
        mainActivity.finish();
    }

// Method: showPreviewPopupDialog(): com.lagradost.cloudstream3.databinding.BottomResultviewPreviewBinding (overload=0, repr=java, evidence=ev_e9c097269b38e77164ed2e3ec64638781e3bc04839e5c8efd48b893ea813a7d8)
    private final BottomResultviewPreviewBinding showPreviewPopupDialog() {
        BottomSheetDialog dialog;
        int i;
        BottomResultviewPreviewBinding bottomResultviewPreviewBinding = this.bottomPreviewBinding;
        if (bottomResultviewPreviewBinding != null) {
            return bottomResultviewPreviewBinding;
        }
        if (Globals.INSTANCE.isLayout(1)) {
            dialog = new BottomSheetDialog(this);
            i = R.layout.bottom_resultview_preview;
        } else {
            dialog = new Dialog(this, R.style.DialogHalfFullscreen);
            i = R.layout.bottom_resultview_preview_tv;
            Window window = dialog.getWindow();
            if (window != null) {
                window.setGravity(8388629);
            }
        }
        View viewInflate = getLayoutInflater().inflate(i, (ViewGroup) null, false);
        BottomResultviewPreviewBinding bottomResultviewPreviewBindingBind = BottomResultviewPreviewBinding.bind(viewInflate);
        Intrinsics.checkNotNullExpressionValue(bottomResultviewPreviewBindingBind, "bind(...)");
        this.bottomPreviewBinding = bottomResultviewPreviewBindingBind;
        dialog.setContentView(viewInflate);
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.lagradost.cloudstream3.MainActivity$$ExternalSyntheticLambda12
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                MainActivity.showPreviewPopupDialog$lambda$0$0(this.f$0, dialogInterface);
            }
        });
        dialog.setCanceledOnTouchOutside(true);
        dialog.show();
        this.bottomPreviewPopup = dialog;
        return bottomResultviewPreviewBindingBind;
    }

// Method: showPreviewPopupDialog$lambda$0$0(com.lagradost.cloudstream3.MainActivity, android.content.DialogInterface): void (overload=0, repr=java, evidence=ev_7db8d9e265ed85a22a7f151fb697a82d43fcf0693e16648e75c386a6b045d88b)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPreviewPopupDialog$lambda$0$0(MainActivity mainActivity, DialogInterface dialogInterface) {
        mainActivity.bottomPreviewPopup = null;
        mainActivity.bottomPreviewBinding = null;
        mainActivity.getViewModel().clear();
    }

// Method: triggerAdGate(): boolean (overload=0, repr=java, evidence=ev_58a3b3077552f1e4b1a04d1e8f88b59ab670a51fa6947a042b4a7fa3afebcbc0)
    private final boolean triggerAdGate() {
        MainActivity mainActivity = this;
        if (!VerifyPrefs.INSTANCE.isVerified(mainActivity)) {
            startActivity(new Intent(mainActivity, (Class<?>) AdLockActivity.class).addFlags(268468224));
            return true;
        }
        long jMsUntilNextGate = VerifyPrefs.INSTANCE.msUntilNextGate(mainActivity);
        if (jMsUntilNextGate <= 0) {
            return false;
        }
        this.gateHandler.postDelayed(this.gateRunnable, jMsUntilNextGate);
        return false;
    }

// Method: updateNavBar(androidx.navigation.NavDestination): void (overload=0, repr=java, evidence=ev_468d902d4286b4785d1e0bd2f05be34b982300c8ac794b8a32382e33c43f27b6)
    private final void updateNavBar(NavDestination destination) {
        LinearLayout linearLayout;
        UIHelper.INSTANCE.hideKeyboard(this);
        ActivityMainBinding activityMainBinding = this.binding;
        if (activityMainBinding != null && (linearLayout = activityMainBinding.castMiniControllerHolder) != null) {
            linearLayout.setVisibility(!CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.navigation_results_phone), Integer.valueOf(R.id.navigation_results_tv), Integer.valueOf(R.id.navigation_player)}).contains(Integer.valueOf(destination.getId())) ? 0 : 8);
        }
        boolean zContains = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.navigation_home), Integer.valueOf(R.id.navigation_search), Integer.valueOf(R.id.navigation_library), Integer.valueOf(R.id.navigation_downloads), Integer.valueOf(R.id.navigation_settings), Integer.valueOf(R.id.navigation_download_child), Integer.valueOf(R.id.navigation_download_queue), Integer.valueOf(R.id.navigation_subtitles), Integer.valueOf(R.id.navigation_chrome_subtitles), Integer.valueOf(R.id.navigation_settings_player), Integer.valueOf(R.id.navigation_settings_updates), Integer.valueOf(R.id.navigation_settings_ui), Integer.valueOf(R.id.navigation_settings_account), Integer.valueOf(R.id.navigation_settings_providers), Integer.valueOf(R.id.navigation_settings_general), Integer.valueOf(R.id.navigation_settings_extensions), Integer.valueOf(R.id.navigation_settings_plugins), Integer.valueOf(R.id.navigation_test_providers)}).contains(Integer.valueOf(destination.getId()));
        ActivityMainBinding activityMainBinding2 = this.binding;
        if (activityMainBinding2 != null) {
            NavigationRailView navRailView = activityMainBinding2.navRailView;
            Intrinsics.checkNotNullExpressionValue(navRailView, "navRailView");
            navRailView.setVisibility(zContains && Globals.INSTANCE.isLandscape() ? 0 : 8);
            BottomNavigationView navView = activityMainBinding2.navView;
            Intrinsics.checkNotNullExpressionValue(navView, "navView");
            navView.setVisibility(zContains && !Globals.INSTANCE.isLandscape() ? 0 : 8);
            FragmentContainerView fragmentContainerView = activityMainBinding2.navHostFragment;
            int dimensionPixelSize = fragmentContainerView.getResources().getDimensionPixelSize(R.dimen.nav_rail_view_width);
            ViewGroup.LayoutParams layoutParams = activityMainBinding2.navHostFragment.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (!zContains || !Globals.INSTANCE.isLandscape() || !Globals.INSTANCE.isLayout(6)) {
                dimensionPixelSize = 0;
            }
            marginLayoutParams.setMarginStart(dimensionPixelSize);
            fragmentContainerView.setLayoutParams(marginLayoutParams);
            int id = destination.getId();
            if (CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.navigation_downloads), Integer.valueOf(R.id.navigation_download_child), Integer.valueOf(R.id.navigation_download_queue)}).contains(Integer.valueOf(id))) {
                activityMainBinding2.navRailView.getMenu().findItem(R.id.navigation_downloads).setChecked(true);
                activityMainBinding2.navView.getMenu().findItem(R.id.navigation_downloads).setChecked(true);
            } else if (CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.navigation_settings), Integer.valueOf(R.id.navigation_subtitles), Integer.valueOf(R.id.navigation_chrome_subtitles), Integer.valueOf(R.id.navigation_settings_player), Integer.valueOf(R.id.navigation_settings_updates), Integer.valueOf(R.id.navigation_settings_ui), Integer.valueOf(R.id.navigation_settings_account), Integer.valueOf(R.id.navigation_settings_providers), Integer.valueOf(R.id.navigation_settings_general), Integer.valueOf(R.id.navigation_settings_extensions), Integer.valueOf(R.id.navigation_settings_plugins), Integer.valueOf(R.id.navigation_test_providers)}).contains(Integer.valueOf(id))) {
                activityMainBinding2.navRailView.getMenu().findItem(R.id.navigation_settings).setChecked(true);
                activityMainBinding2.navView.getMenu().findItem(R.id.navigation_settings).setChecked(true);
            }
        }
    }
