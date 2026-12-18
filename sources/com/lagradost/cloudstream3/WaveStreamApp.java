// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_b6694de9a2c3e1f0e69b07f5bd1afc8fbf0b6a310d9917bc40f5090431889858
// Class: com.lagradost.cloudstream3.WaveStreamApp

// --- Fields ---
// com.lagradost.cloudstream3.WaveStreamApp$Companion Companion;
// java.lang.ref.WeakReference<android.content.Context> _context;
// com.lagradost.cloudstream3.ExceptionHandler exceptionHandler;

// --- Inner Classes ---
// com.lagradost.cloudstream3.WaveStreamApp.Companion

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_8029ed0347cba6b5612694cbd96eb65a998574747a076001d06279f868085ea4)
.method static constructor <clinit>()V
    .registers 2

    new-instance v0, Lcom/lagradost/cloudstream3/WaveStreamApp$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/lagradost/cloudstream3/WaveStreamApp$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/lagradost/cloudstream3/WaveStreamApp;->Companion:Lcom/lagradost/cloudstream3/WaveStreamApp$Companion;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=null, evidence=ev_df921ca76a37e77993d3af98ff92bb57c764c3447c06786bd459ce4c76a16587)
// [unavailable]

// Method: attachBaseContext(android.content.Context): void (overload=0, repr=java, evidence=ev_3ad826743c26f11b6dbc124c97bc943d19f4dba6c984e861e6a4ef121b20bed6)
    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
        INSTANCE.setContext(base);
    }

// Method: newImageLoader(android.content.Context): coil3.ImageLoader (overload=0, repr=java, evidence=ev_4cfa5bd5ba8eda39670663992cbe8cf70f37e9e5dbd84f6a9698cb8962599886)
    @Override // coil3.SingletonImageLoader.Factory
    public ImageLoader newImageLoader(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        com.lagradost.cloudstream3.utils.ImageLoader imageLoader = com.lagradost.cloudstream3.utils.ImageLoader.INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return imageLoader.buildImageLoader$app(applicationContext);
    }

// Method: onCreate(): void (overload=0, repr=java, evidence=ev_1e9250deb1ffa5e72f5729ee5a7126c5d4554d1519b58d1c90ac54e9a3a23cb8)
    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        WaveStreamAppKt.clearCacheOnVersionChange(this);
        Thread thread = new Thread(new Runnable() { // from class: com.lagradost.cloudstream3.WaveStreamApp$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                RemoteConfig.INSTANCE.refresh(this.f$0, true);
            }
        });
        thread.setDaemon(true);
        thread.start();
        try {
            Result.Companion companion = Result.INSTANCE;
            WaveStreamApp waveStreamApp = this;
            WaveNotifyWorker.INSTANCE.schedule(this);
            Result.m9002constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9002constructorimpl(ResultKt.createFailure(th));
        }
        File filesDir = getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        ExceptionHandler exceptionHandler2 = new ExceptionHandler(FilesKt.resolve(filesDir, "last_error"), new Function0() { // from class: com.lagradost.cloudstream3.WaveStreamApp$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WaveStreamApp.onCreate$lambda$3(this.f$0);
            }
        });
        exceptionHandler = exceptionHandler2;
        Thread.setDefaultUncaughtExceptionHandler(exceptionHandler2);
        AppDebug.INSTANCE.setDebug(false);
    }

// Method: onCreate$lambda$0(com.lagradost.cloudstream3.WaveStreamApp): void (overload=0, repr=smali, evidence=ev_e69f1ed3a174c656fcfb964692cd2cb05d244933db2bb1bde97aebc6108f7487)
.method static final onCreate$lambda$0(Lcom/lagradost/cloudstream3/WaveStreamApp;)V
    .registers 3

    .line 101
    sget-object v0, Lcom/lagradost/cloudstream3/RemoteConfig;->INSTANCE:Lcom/lagradost/cloudstream3/RemoteConfig;

    check-cast p0, Landroid/content/Context;

    const/4 v1, 0x1

    invoke-virtual {v0, p0, v1}, Lcom/lagradost/cloudstream3/RemoteConfig;->refresh(Landroid/content/Context;Z)Z

    return-void
.end method

// Method: onCreate$lambda$3(com.lagradost.cloudstream3.WaveStreamApp): kotlin.Unit (overload=0, repr=java, evidence=ev_01f24b7ff91d2ed56bee9a01e43785af0f0e5ed84370efa35ec14e2d175adf45)
    static final Unit onCreate$lambda$3(WaveStreamApp waveStreamApp) {
        Companion companion = INSTANCE;
        Context context = companion.getContext();
        Intrinsics.checkNotNull(context);
        PackageManager packageManager = context.getPackageManager();
        Context context2 = companion.getContext();
        Intrinsics.checkNotNull(context2);
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(context2.getPackageName());
        Intrinsics.checkNotNull(launchIntentForPackage);
        waveStreamApp.startActivity(Intent.makeRestartActivityTask(launchIntentForPackage.getComponent()));
        return Unit.INSTANCE;
    }
