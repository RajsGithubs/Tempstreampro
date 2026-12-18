// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_b4c8733048153abb0a4fb2f38ab78c4f387a1beb4692d633fa159a00b069863c
// Class: com.lagradost.cloudstream3.WaveNotifyWorker

// --- Fields ---
// java.lang.String CHANNEL_ID = {"type":"string","value":"wavestream.news"};
// com.lagradost.cloudstream3.WaveNotifyWorker$Companion Companion;
// java.lang.String KEY_LAST_ID = {"type":"string","value":"last_notified_id"};
// int NOTIFICATION_ID = {"type":"int","value":23166};
// java.lang.String PREFS = {"type":"string","value":"wavestream_notify"};
// java.lang.String WORK_NAME = {"type":"string","value":"wavestream_notify"};

// --- Inner Classes ---
// com.lagradost.cloudstream3.WaveNotifyWorker.Companion

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_2a8f9792a174064ff22256df10c1b1c05d0a4093d530222a20b17d2af38a30d4)
.method static constructor <clinit>()V
    .registers 2

    new-instance v0, Lcom/lagradost/cloudstream3/WaveNotifyWorker$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/lagradost/cloudstream3/WaveNotifyWorker$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/lagradost/cloudstream3/WaveNotifyWorker;->Companion:Lcom/lagradost/cloudstream3/WaveNotifyWorker$Companion;

    return-void
.end method

// Method: <init>(android.content.Context, androidx.work.WorkerParameters): void (overload=0, repr=java, evidence=ev_1fc0b33fa8d4d5c1a13e9b97e652a116fcd9c35d461f85a75fb00876b0818249)
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaveNotifyWorker(Context context, WorkerParameters params) {
        super(context, params);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
    }

// Method: doWork(kotlin.coroutines.Continuation<? super androidx.work.ListenableWorker$Result>): java.lang.Object (overload=0, repr=java, evidence=ev_3957948ec77d918983fa810d9e62fb442a8bd8fd8951fe4b8a3e6df78571911a)
    @Override // androidx.work.CoroutineWorker
    public Object doWork(Continuation<? super ListenableWorker.Result> continuation) {
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        RemoteConfig.INSTANCE.refresh(applicationContext, true);
        RemoteConfig.Announcement announcement = RemoteConfig.INSTANCE.current(applicationContext).getAnnouncement();
        if (!announcement.getEnabled() || !announcement.getNotify() || StringsKt.isBlank(announcement.getId()) || !announcement.getTarget().matches(applicationContext)) {
            ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
            Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
            return resultSuccess;
        }
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("wavestream_notify", 0);
        if (Intrinsics.areEqual(sharedPreferences.getString(KEY_LAST_ID, null), announcement.getId())) {
            ListenableWorker.Result resultSuccess2 = ListenableWorker.Result.success();
            Intrinsics.checkNotNullExpressionValue(resultSuccess2, "success(...)");
            return resultSuccess2;
        }
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(applicationContext, "android.permission.POST_NOTIFICATIONS") != 0) {
            ListenableWorker.Result resultSuccess3 = ListenableWorker.Result.success();
            Intrinsics.checkNotNullExpressionValue(resultSuccess3, "success(...)");
            return resultSuccess3;
        }
        AppContextUtils.INSTANCE.createNotificationChannel(applicationContext, CHANNEL_ID, "News", "Announcements from WaveStream");
        Intent launchIntentForPackage = applicationContext.getPackageManager().getLaunchIntentForPackage(applicationContext.getPackageName());
        NotificationCompat.Builder smallIcon = new NotificationCompat.Builder(applicationContext, CHANNEL_ID).setSmallIcon(R.drawable.ic_wavestream_monochrome);
        String title = announcement.getTitle();
        if (StringsKt.isBlank(title)) {
            title = "WaveStream";
        }
        Notification notificationBuild = smallIcon.setContentTitle(title).setContentText(announcement.getMessage()).setStyle(new NotificationCompat.BigTextStyle().bigText(announcement.getMessage())).setAutoCancel(true).setContentIntent(launchIntentForPackage != null ? PendingIntentCompat.getActivity(applicationContext, 0, launchIntentForPackage, 0, false) : null).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        try {
            Result.Companion companion = Result.INSTANCE;
            WaveNotifyWorker waveNotifyWorker = this;
            NotificationManagerCompat.from(applicationContext).notify(NOTIFICATION_ID, notificationBuild);
            Result.m9002constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9002constructorimpl(ResultKt.createFailure(th));
        }
        sharedPreferences.edit().putString(KEY_LAST_ID, announcement.getId()).apply();
        ListenableWorker.Result resultSuccess4 = ListenableWorker.Result.success();
        Intrinsics.checkNotNullExpressionValue(resultSuccess4, "success(...)");
        return resultSuccess4;
    }
