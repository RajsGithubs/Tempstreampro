// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_c9c9170547e218d3b7550bd91e6cfe4927d72f361784504d837efb3cc14dd316
// Class: com.lagradost.cloudstream3.utils.ApkInstaller

// --- Fields ---
// com.lagradost.cloudstream3.utils.ApkInstaller$Companion Companion;
// java.lang.String TAG = {"type":"string","value":"ApkInstaller"};
// com.lagradost.cloudstream3.utils.ApkInstaller$DelayedInstaller delayedInstaller;
// com.lagradost.cloudstream3.utils.ApkInstaller$installActionReceiver$1 installActionReceiver;
// boolean isReceiverRegistered;
// android.content.pm.PackageInstaller packageInstaller;
// com.lagradost.cloudstream3.services.PackageInstallerService service;

// --- Inner Classes ---
// com.lagradost.cloudstream3.utils.ApkInstaller.Companion
// com.lagradost.cloudstream3.utils.ApkInstaller.DelayedInstaller
// com.lagradost.cloudstream3.utils.ApkInstaller.InstallProgressStatus

// Method: <clinit>(): void (overload=0, repr=null, evidence=ev_b7c00e0381300870ca82050638b28cee1a833c703c91293f0fba698f37d8d8ca)
// [unavailable]

// Method: <init>(com.lagradost.cloudstream3.services.PackageInstallerService): void (overload=0, repr=java, evidence=ev_705b3e4e5bfc9a809843d5961eadffff6f98ca04d97a9b2276bf5b008c4ad889)
    /* JADX WARN: Type inference failed for: r2v3, types: [com.lagradost.cloudstream3.utils.ApkInstaller$installActionReceiver$1] */
    public ApkInstaller(PackageInstallerService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
        PackageInstaller packageInstaller = service.getPackageManager().getPackageInstaller();
        Intrinsics.checkNotNullExpressionValue(packageInstaller, "getPackageInstaller(...)");
        this.packageInstaller = packageInstaller;
        this.installActionReceiver = new BroadcastReceiver() { // from class: com.lagradost.cloudstream3.utils.ApkInstaller$installActionReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (intent.getIntExtra("android.content.pm.extra.STATUS", 1) == -1) {
                    Intent intent2 = (Intent) (Build.VERSION.SDK_INT < 33 ? intent.getParcelableExtra("android.intent.extra.INTENT") : intent.getParcelableExtra("android.intent.extra.INTENT", Intent.class));
                    if (intent2 != null) {
                        intent2.addFlags(268435456);
                    }
                    context.startActivity(intent2);
                }
            }
        };
        registerInstallActionReceiver();
    }

// Method: installApk(android.content.Context, java.io.InputStream, long, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit>, kotlin.jvm.functions.Function1<? super com.lagradost.cloudstream3.utils.ApkInstaller$InstallProgressStatus, kotlin.Unit>): void (overload=0, repr=java, evidence=ev_c6469518175ff2e3b71258b4c15d2a4f2fd484b99a332a55a4edeed083468499)
    public final void installApk(Context context, InputStream inputStream, long size, Function1<? super Integer, Unit> installProgress, Function1<? super InstallProgressStatus, Unit> installProgressStatus) {
        int i;
        Intent intent;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(installProgress, "installProgress");
        Intrinsics.checkNotNullParameter(installProgressStatus, "installProgressStatus");
        installProgressStatus.invoke(InstallProgressStatus.Preparing);
        Integer num = null;
        try {
            PackageInstaller.SessionParams sessionParams = new PackageInstaller.SessionParams(1);
            if (Build.VERSION.SDK_INT >= 31) {
                sessionParams.setRequireUserAction(2);
            }
            int iCreateSession = this.packageInstaller.createSession(sessionParams);
            Integer numValueOf = Integer.valueOf(iCreateSession);
            try {
                sessionParams.setSize(size);
                PackageInstaller packageInstaller = this.packageInstaller;
                numValueOf.getClass();
                PackageInstaller.Session sessionOpenSession = packageInstaller.openSession(iCreateSession);
                Intrinsics.checkNotNullExpressionValue(sessionOpenSession, "openSession(...)");
                installProgressStatus.invoke(InstallProgressStatus.Downloading);
                OutputStream outputStreamOpenWrite = sessionOpenSession.openWrite(context.getPackageName(), 0L, size);
                try {
                    OutputStream outputStream = outputStreamOpenWrite;
                    byte[] bArr = new byte[4096];
                    int i2 = inputStream.read(bArr);
                    while (true) {
                        i = 0;
                        if (i2 < 0) {
                            break;
                        }
                        outputStream.write(bArr, 0, i2);
                        i2 = inputStream.read(bArr);
                        installProgress.invoke(Integer.valueOf(i2));
                        e = e;
                        num = numValueOf;
                        ArchComponentExtKt.logError(e);
                        this.service.unregisterReceiver(this.installActionReceiver);
                        installProgressStatus.invoke(InstallProgressStatus.Failed);
                        if (num != null) {
                            this.packageInstaller.abandonSession(num.intValue());
                            return;
                        }
                        return;
                    }
                    sessionOpenSession.fsync(outputStream);
                    inputStream.close();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStreamOpenWrite, null);
                    if (Build.VERSION.SDK_INT >= 34) {
                        intent = new Intent(this.service, (Class<?>) PackageInstallerService.class).setAction(PackageInstallerKt.INSTALL_ACTION);
                    } else {
                        intent = new Intent(PackageInstallerKt.INSTALL_ACTION);
                    }
                    Intrinsics.checkNotNull(intent);
                    if (Build.VERSION.SDK_INT >= 34) {
                        i = 33554432;
                    } else if (Build.VERSION.SDK_INT >= 31) {
                        i = 67108864;
                    }
                    PackageInstallerService packageInstallerService = this.service;
                    numValueOf.getClass();
                    IntentSender intentSender = PendingIntent.getBroadcast(packageInstallerService, iCreateSession, intent, i).getIntentSender();
                    Intrinsics.checkNotNullExpressionValue(intentSender, "getIntentSender(...)");
                    installProgressStatus.invoke(InstallProgressStatus.Installing);
                    sessionOpenSession.commit(intentSender);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(outputStreamOpenWrite, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                e = e;
                num = numValueOf;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

// Method: registerInstallActionReceiver(): void (overload=0, repr=java, evidence=ev_7075fbd89d7c1f8fb6443077f2cc2f8b634c64f217ef325daedf5ff2a328e9d0)
    private final void registerInstallActionReceiver() {
        if (isReceiverRegistered) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(PackageInstallerKt.INSTALL_ACTION);
        Log.d(TAG, "Registering install action event receiver");
        Context context = WaveStreamApp.INSTANCE.getContext();
        if (context != null) {
            IntentHelpersKt.registerBroadcastReceiver(context, this.installActionReceiver, intentFilter);
        }
        isReceiverRegistered = true;
    }

// Method: unregisterInstallActionReceiver(): void (overload=0, repr=java, evidence=ev_709d6e5b35464d7bd105615182782cdf23e8481859618b8fc4b6a5e7e03627e9)
    public final void unregisterInstallActionReceiver() {
        if (isReceiverRegistered) {
            Log.d(TAG, "Unregistering install action event receiver");
            try {
                Context context = WaveStreamApp.INSTANCE.getContext();
                if (context != null) {
                    context.unregisterReceiver(this.installActionReceiver);
                }
            } catch (Exception e) {
                ArchComponentExtKt.logError(e);
            }
            isReceiverRegistered = false;
        }
    }
