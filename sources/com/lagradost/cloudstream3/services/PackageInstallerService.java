// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_bde8f6bdddac82fb99aeeba0e7daa0fd18ba6fbc00e7802dd34f5d3eeaf635e4
// Class: com.lagradost.cloudstream3.services.PackageInstallerService

// --- Fields ---
// com.lagradost.cloudstream3.services.PackageInstallerService$Companion Companion;
// java.lang.String EXTRA_URL = {"type":"string","value":"EXTRA_URL"};
// java.lang.String UPDATE_CHANNEL_DESCRIPTION = {"type":"string","value":"App updates notification channel"};
// java.lang.String UPDATE_CHANNEL_ID = {"type":"string","value":"cloudstream3.updates"};
// java.lang.String UPDATE_CHANNEL_NAME = {"type":"string","value":"App Updates"};
// int UPDATE_NOTIFICATION_ID = {"type":"int","value":-68454136};
// kotlin.Lazy baseNotification$delegate;
// com.lagradost.cloudstream3.utils.ApkInstaller installer;
// kotlinx.coroutines.sync.Mutex updateLock;

// --- Inner Classes ---
// com.lagradost.cloudstream3.services.PackageInstallerService.Companion
// com.lagradost.cloudstream3.services.PackageInstallerService.WhenMappings
// com.lagradost.cloudstream3.services.PackageInstallerService.AnonymousClass1
// com.lagradost.cloudstream3.services.PackageInstallerService.AnonymousClass2
// com.lagradost.cloudstream3.services.PackageInstallerService.AnonymousClass1

// Method: $r8$lambda$mYvFtdFv2H3uEIM9LjiTr2jGXkc(com.lagradost.cloudstream3.services.PackageInstallerService, com.lagradost.cloudstream3.utils.ApkInstaller$InstallProgressStatus): kotlin.Unit (overload=0, repr=smali, evidence=ev_ade263202a943e52d5c20ec8fd7b5edc26d270fc6c22827cb0fd04161edb3bb9)
.method public static synthetic $r8$lambda$mYvFtdFv2H3uEIM9LjiTr2jGXkc(Lcom/lagradost/cloudstream3/services/PackageInstallerService;Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;)Lkotlin/Unit;
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/services/PackageInstallerService;->downloadUpdate$lambda$0$1(Lcom/lagradost/cloudstream3/services/PackageInstallerService;Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

// Method: <clinit>(): void (overload=0, repr=null, evidence=ev_f2c446078c916a2add1ed330b4dd3a0e81d33567c2b8bd6803d81535a8ec862b)
// [unavailable]

// Method: <init>(): void (overload=0, repr=null, evidence=ev_2abddd13439759658a1768f930d3039f523f860a28771e34cc5abcac0c7bd05d)
// [unavailable]

// Method: baseNotification_delegate$lambda$0(com.lagradost.cloudstream3.services.PackageInstallerService): androidx.core.app.NotificationCompat$Builder (overload=0, repr=java, evidence=ev_27f9cd5343235ac2c716ec04310393451e6f95e3999d8820273c5bc7aa34a763)
    static final NotificationCompat.Builder baseNotification_delegate$lambda$0(PackageInstallerService packageInstallerService) {
        PackageInstallerService packageInstallerService2 = packageInstallerService;
        return new NotificationCompat.Builder(packageInstallerService2, UPDATE_CHANNEL_ID).setAutoCancel(false).setColorized(true).setOnlyAlertOnce(true).setSilent(true).setPriority(0).setColor(UIHelper.INSTANCE.colorFromAttribute(packageInstallerService2, R.attr.colorPrimary)).setContentTitle(packageInstallerService.getString(R.string.update_notification_downloading)).setContentIntent(PendingIntentCompat.getActivity(packageInstallerService2, 0, new Intent(packageInstallerService2, (Class<?>) MainActivity.class), 0, false)).setSmallIcon(R.drawable.rdload);
    }

// Method: downloadUpdate(java.lang.String, kotlin.coroutines.Continuation<? super java.lang.Boolean>): java.lang.Object (overload=0, repr=java, evidence=ev_161ba8867e8285ea583faedc9a91c661594a2f8d23432a71dc94c2d1537b6486)
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x0108 A[Catch: all -> 0x0122, TRY_LEAVE, TryCatch #0 {all -> 0x0122, blocks: (B:33:0x00ea, B:35:0x0108, B:29:0x00e2), top: B:47:0x00e2 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final Object downloadUpdate(String str, Continuation<? super Boolean> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object obj;
        String str2;
        int i;
        Requests app2;
        AnonymousClass1 anonymousClass2;
        InputStream inputStreamByteStream;
        final long jContentLength;
        final Ref.IntRef intRef;
        ApkInstaller apkInstaller;
        ?? r3 = "Downloading update: ";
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
        Object obj2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        boolean z = false;
        Object obj3 = null;
        try {
            try {
                try {
                    try {
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            Log.d("PackageInstallerService", "Downloading update: " + str);
                            Coroutines.INSTANCE.ioSafe(this, new AnonymousClass2(null));
                            Mutex mutex = this.updateLock;
                            anonymousClass1.L$0 = str;
                            anonymousClass1.L$1 = mutex;
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (mutex.lock(null, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str2 = str;
                            r3 = mutex;
                            i = 0;
                        } else {
                            if (i2 == 1) {
                                i = anonymousClass1.I$0;
                                Mutex mutex2 = (Mutex) anonymousClass1.L$1;
                                str2 = (String) anonymousClass1.L$0;
                                ResultKt.throwOnFailure(obj2);
                                r3 = mutex2;
                            } else {
                                if (i2 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                int i3 = anonymousClass1.I$1;
                                int i4 = anonymousClass1.I$0;
                                Mutex mutex3 = (Mutex) anonymousClass1.L$1;
                                ResultKt.throwOnFailure(obj2);
                                obj = null;
                                r3 = mutex3;
                            }
                            ResponseBody body = ((NiceResponse) obj2).getBody();
                            inputStreamByteStream = body.byteStream();
                            this.installer = new ApkInstaller(this);
                            jContentLength = body.contentLength();
                            intRef = new Ref.IntRef();
                            apkInstaller = this.installer;
                            if (apkInstaller != null) {
                                apkInstaller.installApk(this, inputStreamByteStream, jContentLength, new Function1() { // from class: com.lagradost.cloudstream3.services.PackageInstallerService$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        return PackageInstallerService.downloadUpdate$lambda$0$0(intRef, jContentLength, this, ((Integer) obj4).intValue());
                                    }
                                }, new Function1() { // from class: com.lagradost.cloudstream3.services.PackageInstallerService$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        return PackageInstallerService.downloadUpdate$lambda$0$1(this.f$0, (ApkInstaller.InstallProgressStatus) obj4);
                                    }
                                });
                                Unit unit = Unit.INSTANCE;
                            }
                            r3.unlock(obj);
                            return Boxing.boxBoolean(true);
                        }
                        Object obj4 = Requests.get$default(app2, str2, null, null, null, null, false, 0, null, 0L, null, false, null, anonymousClass2, 4094, null);
                        if (obj4 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = obj4;
                        r3 = r3;
                        ResponseBody body2 = ((NiceResponse) obj2).getBody();
                        inputStreamByteStream = body2.byteStream();
                        this.installer = new ApkInstaller(this);
                        jContentLength = body2.contentLength();
                        intRef = new Ref.IntRef();
                        apkInstaller = this.installer;
                        if (apkInstaller != null) {
                            apkInstaller.installApk(this, inputStreamByteStream, jContentLength, new Function1() { // from class: com.lagradost.cloudstream3.services.PackageInstallerService$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    return PackageInstallerService.downloadUpdate$lambda$0$0(intRef, jContentLength, this, ((Integer) obj5).intValue());
                                }
                            }, new Function1() { // from class: com.lagradost.cloudstream3.services.PackageInstallerService$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    return PackageInstallerService.downloadUpdate$lambda$0$1(this.f$0, (ApkInstaller.InstallProgressStatus) obj5);
                                }
                            });
                            Unit unit2 = Unit.INSTANCE;
                        }
                        r3.unlock(obj);
                        return Boxing.boxBoolean(true);
                    } catch (Throwable th) {
                        th = th;
                        r3.unlock(obj);
                        throw th;
                    }
                    updateNotificationProgress(0.0f, ApkInstaller.InstallProgressStatus.Downloading);
                    app2 = MainActivityKt.getApp();
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    anonymousClass1.L$1 = r3;
                    anonymousClass1.I$0 = i;
                    anonymousClass1.I$1 = 0;
                    anonymousClass1.label = 2;
                    z = false;
                    obj3 = null;
                    anonymousClass2 = anonymousClass1;
                    obj = null;
                } catch (Exception e) {
                    e = e;
                    ArchComponentExtKt.logError(e);
                    updateNotificationProgress(0.0f, ApkInstaller.InstallProgressStatus.Failed);
                    return Boxing.boxBoolean(false);
                }
            } catch (Exception e2) {
                e = e2;
                ArchComponentExtKt.logError(e);
                updateNotificationProgress(0.0f, ApkInstaller.InstallProgressStatus.Failed);
                return Boxing.boxBoolean(false);
            }
        } catch (Throwable th2) {
            th = th2;
            obj = obj3;
        }
    }

// Method: downloadUpdate$lambda$0$0(kotlin.jvm.internal.Ref$IntRef, long, com.lagradost.cloudstream3.services.PackageInstallerService, int): kotlin.Unit (overload=0, repr=java, evidence=ev_f30814e35a3a8b9b75551d69471742ff700afff82ebd064a013bd527ac959451)
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit downloadUpdate$lambda$0$0(Ref.IntRef intRef, long j, PackageInstallerService packageInstallerService, int i) {
        intRef.element += i;
        if (j == 0) {
            return Unit.INSTANCE;
        }
        packageInstallerService.updateNotificationProgress(intRef.element / j, ApkInstaller.InstallProgressStatus.Downloading);
        return Unit.INSTANCE;
    }

// Method: downloadUpdate$lambda$0$1(com.lagradost.cloudstream3.services.PackageInstallerService, com.lagradost.cloudstream3.utils.ApkInstaller$InstallProgressStatus): kotlin.Unit (overload=0, repr=java, evidence=ev_4b544dce6bb2f693c3072d5d9a64ef59161bfec404b994052e2cde413fc301cb)
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit downloadUpdate$lambda$0$1(PackageInstallerService packageInstallerService, ApkInstaller.InstallProgressStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        packageInstallerService.updateNotificationProgress(0.0f, status);
        return Unit.INSTANCE;
    }

// Method: getBaseNotification(): androidx.core.app.NotificationCompat$Builder (overload=0, repr=java, evidence=ev_1e6779580ec98a027209f121095e3e4c7249e25dc86c3b729e10d75845b367b4)
    private final NotificationCompat.Builder getBaseNotification() {
        return (NotificationCompat.Builder) this.baseNotification.getValue();
    }

// Method: m8445$r8$lambda$pdGV3hG9nCF7nqYsBuSXS2nm1U(kotlin.jvm.internal.Ref$IntRef, long, com.lagradost.cloudstream3.services.PackageInstallerService, int): kotlin.Unit (overload=0, repr=smali, evidence=ev_83dc58402250f0af40fc0b9df95a135a3bdd87c5c66b8994782915665226b186)
.method public static synthetic $r8$lambda$pdGV3hG9n-CF7nqYsBuSXS2nm1U(Lkotlin/jvm/internal/Ref$IntRef;JLcom/lagradost/cloudstream3/services/PackageInstallerService;I)Lkotlin/Unit;
    .registers 5

    invoke-static {p0, p1, p2, p3, p4}, Lcom/lagradost/cloudstream3/services/PackageInstallerService;->downloadUpdate$lambda$0$0(Lkotlin/jvm/internal/Ref$IntRef;JLcom/lagradost/cloudstream3/services/PackageInstallerService;I)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

// Method: onBind(android.content.Intent): android.os.IBinder (overload=0, repr=java, evidence=ev_a29f21c566fd52a94c0881f8e19088e22b95ef1475836ccef261d3609d5883a0)
    @Override // android.app.Service
    public IBinder onBind(Intent i) {
        return null;
    }

// Method: onCreate(): void (overload=0, repr=java, evidence=ev_10894d026502afccd5a10e8f410096bf30dff917891d4977c7483a4cc2e1ae89)
    @Override // android.app.Service
    public void onCreate() {
        AppContextUtils.INSTANCE.createNotificationChannel(this, UPDATE_CHANNEL_ID, UPDATE_CHANNEL_NAME, UPDATE_CHANNEL_DESCRIPTION);
        if (Build.VERSION.SDK_INT >= 29) {
            startForeground(UPDATE_NOTIFICATION_ID, getBaseNotification().build(), 1);
        } else {
            startForeground(UPDATE_NOTIFICATION_ID, getBaseNotification().build());
        }
    }

// Method: onDestroy(): void (overload=0, repr=java, evidence=ev_1d63df6c4bd0dbe53ac073328838d80f7be539110112a6d1f8006084a74162da)
    @Override // android.app.Service
    public void onDestroy() {
        ApkInstaller apkInstaller = this.installer;
        if (apkInstaller != null) {
            apkInstaller.unregisterInstallActionReceiver();
        }
        this.installer = null;
        stopSelf();
        super.onDestroy();
    }

// Method: onStartCommand(android.content.Intent, int, int): int (overload=0, repr=java, evidence=ev_b85bb796e9765557a3dce954943565c8daff473b901575268b3b108210120031)
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String stringExtra;
        if (intent != null && (stringExtra = intent.getStringExtra(EXTRA_URL)) != null) {
            Coroutines.INSTANCE.ioSafe(this, new AnonymousClass1(stringExtra, null));
        }
        return 2;
    }

// Method: onTimeout(int): void (overload=0, repr=java, evidence=ev_7d23fba52905d3303dfa1b5ffb642668d4769b31eb6fdb8a862a7d0e1663b9e1)
    @Override // android.app.Service
    public void onTimeout(int reason) {
        stopSelf();
        Log.e("PackageInstallerService", "Service stopped due to timeout: " + reason);
    }

// Method: updateNotificationProgress(float, com.lagradost.cloudstream3.utils.ApkInstaller$InstallProgressStatus): void (overload=0, repr=java, evidence=ev_c135e08c80741e8c08aae2658a2dc78c42e82d6966015dbe4f24017837485013)
    private final void updateNotificationProgress(float percentage, ApkInstaller.InstallProgressStatus state) {
        int i;
        int i2 = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i2 == 1) {
            i = R.string.update_notification_installing;
        } else if (i2 == 2 || i2 == 3) {
            i = R.string.update_notification_downloading;
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.string.update_notification_failed;
        }
        NotificationCompat.Builder contentTitle = getBaseNotification().setContentTitle(getString(i));
        if (state == ApkInstaller.InstallProgressStatus.Failed) {
            contentTitle.setSmallIcon(R.drawable.rderror);
            contentTitle.setAutoCancel(true);
        } else {
            contentTitle.setProgress(10000, MathKt.roundToInt(10000.0f * percentage), state != ApkInstaller.InstallProgressStatus.Downloading);
        }
        Notification notificationBuild = contentTitle.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).notify(state == ApkInstaller.InstallProgressStatus.Failed ? -68454135 : UPDATE_NOTIFICATION_ID, notificationBuild);
    }
