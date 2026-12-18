// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_30f913facd046c18002e839d49f12ae3902f3b4ae52db90381c640f1a96844fb
// Class: com.lagradost.cloudstream3.AdLockActivity

// --- Fields ---
// com.lagradost.cloudstream3.AdLockActivity$Companion Companion;
// java.lang.String DEEP_LINK_HOST = {"type":"string","value":"verified"};
// java.lang.String DEEP_LINK_SCHEME = {"type":"string","value":"wavestream"};
// java.lang.String EXTRA_SHOW_ERROR = {"type":"string","value":"show_error"};
// java.lang.String TV_PIN = {"type":"string","value":"1111"};
// boolean checkingPage;
// boolean contentReady;

// --- Inner Classes ---
// com.lagradost.cloudstream3.AdLockActivity.Companion

// Method: $r8$lambda$4HUXDl1REWMpQ57XTu5uuH_3COs(com.lagradost.cloudstream3.AdLockActivity): void (overload=0, repr=smali, evidence=ev_a620dc9b360ef7eda9254d8195b60927c9345e9be574bd5b7752f2e2096de433)
.method public static synthetic $r8$lambda$4HUXDl1REWMpQ57XTu5uuH_3COs(Lcom/lagradost/cloudstream3/AdLockActivity;)V
    .registers 1

    invoke-static {p0}, Lcom/lagradost/cloudstream3/AdLockActivity;->onCreate$lambda$0$0(Lcom/lagradost/cloudstream3/AdLockActivity;)V

    return-void
.end method

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_a603cf7423d1929e9db34fc85aa1ccfe513ee61c667037636e933ad8dd51c3a3)
.method static constructor <clinit>()V
    .registers 2

    new-instance v0, Lcom/lagradost/cloudstream3/AdLockActivity$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/lagradost/cloudstream3/AdLockActivity$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/lagradost/cloudstream3/AdLockActivity;->Companion:Lcom/lagradost/cloudstream3/AdLockActivity$Companion;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=null, evidence=ev_dd36f2542557c7a516df57b3ff69a9ce7c700ffa4ca731aa05a0188e2f270250)
// [unavailable]

// Method: goToMain(): void (overload=0, repr=java, evidence=ev_35dea21d4782afd9d73d1e38812437b37b677d04d2a4f128f8cdfc522d765e6f)
    private final void goToMain() {
        startActivity(new Intent(this, (Class<?>) AccountSelectActivity.class).addFlags(268468224));
        finish();
    }

// Method: handleVerified(android.content.Intent): void (overload=0, repr=java, evidence=ev_b43460ab771d7ad68f51447cb4480633ddbbbaf226a6bb4cd63e2d723c9ee1f5)
    private final void handleVerified(Intent intent) {
        String queryParameter;
        Uri data = intent.getData();
        if (data == null || (queryParameter = data.getQueryParameter(BidResponsed.KEY_TOKEN)) == null) {
            queryParameter = "";
        }
        AdLockActivity adLockActivity = this;
        if (!VerifyPrefs.INSTANCE.validateAndConsumeToken(adLockActivity, queryParameter)) {
            if (!this.contentReady) {
                setContentView(R.layout.activity_adlock);
                this.contentReady = true;
            }
            showNormalPanel();
            return;
        }
        if (VerifyPrefs.INSTANCE.recordAttemptAndCheck(adLockActivity)) {
            VerifyPrefs.INSTANCE.setVerified(adLockActivity);
            startActivity(new Intent(adLockActivity, (Class<?>) CheerActivity.class).addFlags(268468224));
            finish();
        } else {
            if (!this.contentReady) {
                setContentView(R.layout.activity_adlock);
                this.contentReady = true;
            }
            showErrorPanel();
        }
    }

// Method: isVerifyDeepLink(android.content.Intent): boolean (overload=0, repr=java, evidence=ev_4dfbe84366ec749e4598c483344713627d5eff571ee990e96449cd6e39e6a6a4)
    private final boolean isVerifyDeepLink(Intent i) {
        Uri data;
        return i != null && (data = i.getData()) != null && Intrinsics.areEqual(data.getScheme(), DEEP_LINK_SCHEME) && Intrinsics.areEqual(data.getHost(), DEEP_LINK_HOST);
    }

// Method: launchVerifyPage(com.lagradost.cloudstream3.RemoteConfig$Verify, java.lang.String): void (overload=0, repr=java, evidence=ev_9853e13cd9152b642fa0a6d38e412786e763abd2e49c780a52067215a4614616)
    private final void launchVerifyPage(RemoteConfig.Verify cfg, String page) {
        AdLockActivity adLockActivity = this;
        String string = Uri.parse(page).buildUpon().appendQueryParameter("nonce", VerifyPrefs.INSTANCE.generateAndStoreNonce(adLockActivity)).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (cfg.getInApp() && WaveBrowserActivity.INSTANCE.open(adLockActivity, string, WaveBrowserActivity.MODE_PAGE)) {
            return;
        }
        WaveBrowserActivity.INSTANCE.openExternal(adLockActivity, string);
    }

// Method: m8412$r8$lambda$VwDFnsi2p5pDFhoQ7hEZW8LnrI(com.lagradost.cloudstream3.AdLockActivity): void (overload=0, repr=smali, evidence=ev_f994449af0444ff7ae95e83847337198da68a349a4b0f33fa776693da0f5d2b2)
.method public static synthetic $r8$lambda$VwDFnsi2p-5pDFhoQ7hEZW8LnrI(Lcom/lagradost/cloudstream3/AdLockActivity;)V
    .registers 1

    invoke-static {p0}, Lcom/lagradost/cloudstream3/AdLockActivity;->onCreate$lambda$2$0(Lcom/lagradost/cloudstream3/AdLockActivity;)V

    return-void
.end method

// Method: m8413$r8$lambda$iIhMk9vxhKAJbftJgNPnvmShoo(com.lagradost.cloudstream3.AdLockActivity, java.lang.String, com.lagradost.cloudstream3.RemoteConfig$Verify, boolean, java.util.List, java.util.List): void (overload=0, repr=smali, evidence=ev_0f76f2d1af8ad10a1a6637887980c03f6f5a5bf9a5078b9c9b2491b656b52495)
.method public static synthetic $r8$lambda$iIhMk9vxhKAJ-bftJgNPnvmShoo(Lcom/lagradost/cloudstream3/AdLockActivity;Ljava/lang/String;Lcom/lagradost/cloudstream3/RemoteConfig$Verify;ZLjava/util/List;Ljava/util/List;)V
    .registers 6

    invoke-static/range {p0 .. p5}, Lcom/lagradost/cloudstream3/AdLockActivity;->openVerifyPage$lambda$3$1(Lcom/lagradost/cloudstream3/AdLockActivity;Ljava/lang/String;Lcom/lagradost/cloudstream3/RemoteConfig$Verify;ZLjava/util/List;Ljava/util/List;)V

    return-void
.end method

// Method: onBackPressed(): void (overload=0, repr=java, evidence=ev_96a6f26128ffde7a1aef9bd086f1ebdc49081d81a1e644942e6df6ebc3563663)
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        finishAffinity();
    }

// Method: onCreate(android.os.Bundle): void (overload=0, repr=java, evidence=ev_5cd5f843ea1075deed9ea5cc8299945eb3f6f7c9364cd6d3a759c2dce525be30)
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (isVerifyDeepLink(getIntent())) {
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            handleVerified(intent);
            return;
        }
        AdLockActivity adLockActivity = this;
        VerifyPrefs.INSTANCE.seedFirstLaunch(adLockActivity);
        if (RemoteUi.INSTANCE.showBlockIfNeeded(this)) {
            Thread thread = new Thread(new Runnable() { // from class: com.lagradost.cloudstream3.AdLockActivity$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    AdLockActivity.onCreate$lambda$0(this.f$0);
                }
            });
            thread.setDaemon(true);
            thread.start();
            return;
        }
        if (INSTANCE.isTvDevice(adLockActivity)) {
            VerifyPrefs.INSTANCE.setVerified(adLockActivity);
            goToMain();
            return;
        }
        if (VerifyPrefs.INSTANCE.isVerified(adLockActivity)) {
            goToMain();
            return;
        }
        setContentView(R.layout.activity_adlock);
        this.contentReady = true;
        if (getIntent().getBooleanExtra(EXTRA_SHOW_ERROR, false)) {
            showErrorPanel();
        } else {
            showNormalPanel();
        }
        Thread thread2 = new Thread(new Runnable() { // from class: com.lagradost.cloudstream3.AdLockActivity$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                AdLockActivity.onCreate$lambda$2(this.f$0);
            }
        });
        thread2.setDaemon(true);
        thread2.start();
    }

// Method: onCreate$lambda$0(com.lagradost.cloudstream3.AdLockActivity): void (overload=0, repr=java, evidence=ev_769a250ccce9cee921728ce09f80f473cbcb3550ecd58433a8e8057845cb56d1)
    static final void onCreate$lambda$0(final AdLockActivity adLockActivity) {
        RemoteConfig.INSTANCE.refresh(adLockActivity, true);
        adLockActivity.runOnUiThread(new Runnable() { // from class: com.lagradost.cloudstream3.AdLockActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AdLockActivity.onCreate$lambda$0$0(this.f$0);
            }
        });
    }

// Method: onCreate$lambda$0$0(com.lagradost.cloudstream3.AdLockActivity): void (overload=0, repr=java, evidence=ev_7aed313c9a3f9635d9ec82e6a1b0a0b69d1528468346258b4cdb7c2eb9813a6d)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0$0(AdLockActivity adLockActivity) {
        if (adLockActivity.isFinishing() || RemoteUi.INSTANCE.showBlockIfNeeded(adLockActivity)) {
            return;
        }
        adLockActivity.recreate();
    }

// Method: onCreate$lambda$2(com.lagradost.cloudstream3.AdLockActivity): void (overload=0, repr=java, evidence=ev_3e14e16dca81891aee24ee55874bb5519d15bd16e406688003131ae1cdeb91b2)
    static final void onCreate$lambda$2(final AdLockActivity adLockActivity) {
        RemoteConfig.INSTANCE.refresh(adLockActivity, true);
        adLockActivity.runOnUiThread(new Runnable() { // from class: com.lagradost.cloudstream3.AdLockActivity$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                AdLockActivity.onCreate$lambda$2$0(this.f$0);
            }
        });
    }

// Method: onCreate$lambda$2$0(com.lagradost.cloudstream3.AdLockActivity): void (overload=0, repr=java, evidence=ev_8fb1f89fe00c05e8a31ed1bc89e7513f1bd59ab63942b6f7f494b78189272052)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2$0(AdLockActivity adLockActivity) {
        if (adLockActivity.isFinishing() || adLockActivity.isDestroyed() || RemoteUi.INSTANCE.showBlockIfNeeded(adLockActivity) || !VerifyPrefs.INSTANCE.isVerified(adLockActivity)) {
            return;
        }
        adLockActivity.goToMain();
    }

// Method: onNewIntent(android.content.Intent): void (overload=0, repr=java, evidence=ev_8fd33ad2d5d2c8d5da719c3baedfc95dddca0eab381e051b4934f2281a194e59)
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        if (isVerifyDeepLink(intent)) {
            handleVerified(intent);
        }
    }

// Method: openVerifyPage(): void (overload=0, repr=java, evidence=ev_8de25845bb7e6c007c115cd421f961eae03617745a9a0784f039ad67e4b4fce9)
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void openVerifyPage() {
        AdLockActivity adLockActivity = this;
        final RemoteConfig.Verify verify = RemoteConfig.INSTANCE.current(adLockActivity).getVerify();
        if (verify.isGame()) {
            WaveBrowserActivity.Companion companion = WaveBrowserActivity.INSTANCE;
            String gameUrl = verify.getGameUrl();
            Intrinsics.checkNotNull(gameUrl);
            if (companion.open(adLockActivity, gameUrl, WaveBrowserActivity.MODE_GAME)) {
                return;
            }
        }
        if (this.checkingPage) {
            return;
        }
        this.checkingPage = true;
        final List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new TextView[]{findViewById(R.id.btn_verify_now), findViewById(R.id.btn_try_again)});
        List<TextView> list = listListOfNotNull;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((TextView) it.next()).getText());
        }
        final ArrayList arrayList2 = arrayList;
        for (TextView textView : list) {
            textView.setEnabled(false);
            textView.setAlpha(0.6f);
            textView.setText(getString(R.string.verify_checking));
        }
        Thread thread = new Thread(new Runnable() { // from class: com.lagradost.cloudstream3.AdLockActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AdLockActivity.openVerifyPage$lambda$3(verify, this, listListOfNotNull, arrayList2);
            }
        });
        thread.setDaemon(true);
        thread.start();
    }

// Method: openVerifyPage$lambda$3(com.lagradost.cloudstream3.RemoteConfig$Verify, com.lagradost.cloudstream3.AdLockActivity, java.util.List, java.util.List): void (overload=0, repr=java, evidence=ev_2f09f9226ccffc4929005eea70aa9838a7105ef47065a1552ccea0147efa4954)
    static final void openVerifyPage$lambda$3(final RemoteConfig.Verify verify, final AdLockActivity adLockActivity, final List list, final List list2) {
        Object next;
        Iterator<T> it = verify.getUrls().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!WaveHttp.INSTANCE.reachable((String) next));
        final String str = (String) next;
        final boolean z = str != null || WaveHttp.INSTANCE.internetWorks();
        adLockActivity.runOnUiThread(new Runnable() { // from class: com.lagradost.cloudstream3.AdLockActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AdLockActivity.openVerifyPage$lambda$3$1(this.f$0, str, verify, z, list, list2);
            }
        });
    }

// Method: openVerifyPage$lambda$3$1(com.lagradost.cloudstream3.AdLockActivity, java.lang.String, com.lagradost.cloudstream3.RemoteConfig$Verify, boolean, java.util.List, java.util.List): void (overload=0, repr=java, evidence=ev_dbc4a5bbf0cb07bc1f52be9fd46f868a3a08799574a52b1e88de56a016094e7e)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void openVerifyPage$lambda$3$1(AdLockActivity adLockActivity, String str, RemoteConfig.Verify verify, boolean z, List list, List list2) {
        adLockActivity.checkingPage = false;
        if (adLockActivity.isFinishing() || adLockActivity.isDestroyed()) {
            return;
        }
        openVerifyPage$restoreButtons(list, list2);
        if (str != null) {
            adLockActivity.launchVerifyPage(verify, str);
            return;
        }
        if (z) {
            AdLockActivity adLockActivity2 = adLockActivity;
            if (VerifyPrefs.INSTANCE.grantOutagePass(adLockActivity2)) {
                Toast.makeText(adLockActivity2, R.string.verify_outage_pass, 1).show();
                adLockActivity.goToMain();
                return;
            }
        }
        adLockActivity.launchVerifyPage(verify, verify.getUrl());
    }

// Method: openVerifyPage$restoreButtons(java.util.List<? extends android.widget.TextView>, java.util.List<? extends java.lang.CharSequence>): void (overload=0, repr=java, evidence=ev_85d8c6e8a294adba3e58466b2fffa48b25e1e95b3260b4e4084950d5bf46cbc7)
    private static final void openVerifyPage$restoreButtons(List<? extends TextView> list, List<? extends CharSequence> list2) {
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TextView textView = (TextView) obj;
            textView.setEnabled(true);
            textView.setAlpha(1.0f);
            textView.setText(list2.get(i));
            i = i2;
        }
    }

// Method: showErrorPanel(): void (overload=0, repr=java, evidence=ev_2e1d21d09b55344daa9d7901711a815e5b02f1738f2d79cf5f5fc76724b682c9)
    private final void showErrorPanel() {
        findViewById(R.id.panel_normal).setVisibility(8);
        findViewById(R.id.panel_error).setVisibility(0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((TextView) findViewById(R.id.error_code)).setText("ERR_VERIFY_" + ((int) ((jCurrentTimeMillis % 9000) + 1000)) + '_' + ((int) ((jCurrentTimeMillis % 99) + 10)));
        ((TextView) findViewById(R.id.btn_try_again)).setOnClickListener(new View.OnClickListener() { // from class: com.lagradost.cloudstream3.AdLockActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.openVerifyPage();
            }
        });
    }

// Method: showErrorPanel$lambda$0(com.lagradost.cloudstream3.AdLockActivity, android.view.View): void (overload=0, repr=smali, evidence=ev_ae5b472d754ff94787d6f661d3857fa0910ab8a670b3c50a805371a89e30659e)
.method static final showErrorPanel$lambda$0(Lcom/lagradost/cloudstream3/AdLockActivity;Landroid/view/View;)V
    .registers 2

    .line 178
    invoke-direct {p0}, Lcom/lagradost/cloudstream3/AdLockActivity;->openVerifyPage()V

    return-void
.end method

// Method: showNormalPanel(): void (overload=0, repr=java, evidence=ev_382464f01b30ffa97e34c6511f6802748f9ab58673f91a5c9a93f8405a773028)
    private final void showNormalPanel() {
        findViewById(R.id.panel_normal).setVisibility(0);
        findViewById(R.id.panel_error).setVisibility(8);
        ((TextView) findViewById(R.id.btn_verify_now)).setOnClickListener(new View.OnClickListener() { // from class: com.lagradost.cloudstream3.AdLockActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.openVerifyPage();
            }
        });
    }

// Method: showNormalPanel$lambda$0(com.lagradost.cloudstream3.AdLockActivity, android.view.View): void (overload=0, repr=smali, evidence=ev_d7aaff2b7c45b27c3f2354f57d438a2553f6a4fcd8355d53924940446dbc1f12)
.method static final showNormalPanel$lambda$0(Lcom/lagradost/cloudstream3/AdLockActivity;Landroid/view/View;)V
    .registers 2

    .line 165
    invoke-direct {p0}, Lcom/lagradost/cloudstream3/AdLockActivity;->openVerifyPage()V

    return-void
.end method

// Method: showTvPanel(): void (overload=0, repr=java, evidence=ev_cff34af0f3b7dda841d6e47a41307647c8a3a504dda301aaf26d6ba9e81c956e)
    private final void showTvPanel() {
        findViewById(R.id.panel_tv).setVisibility(0);
        findViewById(R.id.panel_normal).setVisibility(8);
        findViewById(R.id.panel_error).setVisibility(8);
        final EditText editText = (EditText) findViewById(R.id.tv_pin_input);
        final TextView textView = (TextView) findViewById(R.id.tv_pin_error);
        editText.requestFocus();
        ((TextView) findViewById(R.id.btn_tv_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.lagradost.cloudstream3.AdLockActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AdLockActivity.showTvPanel$lambda$0(editText, this, textView, view);
            }
        });
    }

// Method: showTvPanel$lambda$0(android.widget.EditText, com.lagradost.cloudstream3.AdLockActivity, android.widget.TextView, android.view.View): void (overload=0, repr=java, evidence=ev_e14668e02d836ff6c960904ff8d5ca73bbd1c55656c5328ce4911a1740406552)
    static final void showTvPanel$lambda$0(EditText editText, AdLockActivity adLockActivity, TextView textView, View view) {
        if (Intrinsics.areEqual(editText.getText().toString(), TV_PIN)) {
            VerifyPrefs.INSTANCE.setVerified(adLockActivity);
            adLockActivity.goToMain();
        } else {
            textView.setVisibility(0);
            editText.getText().clear();
            editText.requestFocus();
        }
    }
