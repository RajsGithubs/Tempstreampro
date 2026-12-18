// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_fc4da9985dfd293cfed4ae02019c7bf14e21d0c4d63913ada4705300b7112245
// Class: com.lagradost.cloudstream3.WaveUpdater

// --- Fields ---
// com.lagradost.cloudstream3.WaveUpdater INSTANCE;
// java.lang.String KEY_PENDING_INSTALL = {"type":"string","value":"pending_after_permission"};
// java.lang.String KEY_SNOOZE_CODE = {"type":"string","value":"snooze_code"};
// java.lang.String KEY_SNOOZE_UNTIL = {"type":"string","value":"snooze_until"};
// java.lang.String PREFS = {"type":"string","value":"wavestream_update"};
// long SNOOZE_MS = {"type":"long","value":"43200000"};
// java.lang.String TAG = {"type":"string","value":"WaveUpdater"};
// com.lagradost.cloudstream3.OwnedDialog dialogRef;
// boolean downloading;

// Method: $r8$lambda$AzMG79RHY27URD2NqUQxWQ6EkbE(long, com.lagradost.cloudstream3.RemoteConfig$Update, android.widget.ProgressBar, android.widget.TextView): void (overload=0, repr=smali, evidence=ev_6443074914c8d3d1301fa490601bb6915ee8d3419eee5f29fa8bc9699ae8eb56)
.method public static synthetic $r8$lambda$AzMG79RHY27URD2NqUQxWQ6EkbE(JLcom/lagradost/cloudstream3/RemoteConfig$Update;Landroid/widget/ProgressBar;Landroid/widget/TextView;)V
    .registers 5

    invoke-static {p0, p1, p2, p3, p4}, Lcom/lagradost/cloudstream3/WaveUpdater;->startUpdate$lambda$5$0$0$0(JLcom/lagradost/cloudstream3/RemoteConfig$Update;Landroid/widget/ProgressBar;Landroid/widget/TextView;)V

    return-void
.end method

// Method: $r8$lambda$ZfjfGk6Iw6JaEL5yUJms9_yg6D8(android.app.Activity, android.view.View): void (overload=0, repr=smali, evidence=ev_f067e0fe2d40cb0f8d5b79ad194998a3366924ff9f4a1be592dad942a6a592a9)
.method public static synthetic $r8$lambda$ZfjfGk6Iw6JaEL5yUJms9_yg6D8(Landroid/app/Activity;Landroid/view/View;)V
    .registers 2

    invoke-static {p0, p1}, Lcom/lagradost/cloudstream3/WaveUpdater;->check$lambda$3$1(Landroid/app/Activity;Landroid/view/View;)V

    return-void
.end method

// Method: $r8$lambda$tUvH6eRowgTwI_lh3M_DRJbv9iA(com.lagradost.cloudstream3.RemoteConfig$Update, android.app.Activity, android.widget.ProgressBar, android.widget.TextView, long): kotlin.Unit (overload=0, repr=smali, evidence=ev_30ab1786fbf8212f38f47d328b83085de203ff4a9597ecd054b215055617a2c9)
.method public static synthetic $r8$lambda$tUvH6eRowgTwI_lh3M_DRJbv9iA(Lcom/lagradost/cloudstream3/RemoteConfig$Update;Landroid/app/Activity;Landroid/widget/ProgressBar;Landroid/widget/TextView;J)Lkotlin/Unit;
    .registers 6

    invoke-static/range {p0 .. p5}, Lcom/lagradost/cloudstream3/WaveUpdater;->startUpdate$lambda$5$0$0(Lcom/lagradost/cloudstream3/RemoteConfig$Update;Landroid/app/Activity;Landroid/widget/ProgressBar;Landroid/widget/TextView;J)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

// Method: $r8$lambda$tnJE4tGjRiKPqLwsTXUQkfyNnC8(androidx.appcompat.app.AlertDialog, android.app.Activity, com.lagradost.cloudstream3.RemoteConfig$Update, android.view.View): void (overload=0, repr=smali, evidence=ev_e68eabd0c92e7716feee7f9a12445acf46ca862820fe6a1561ebf0e73a5fa2f7)
.method public static synthetic $r8$lambda$tnJE4tGjRiKPqLwsTXUQkfyNnC8(Landroidx/appcompat/app/AlertDialog;Landroid/app/Activity;Lcom/lagradost/cloudstream3/RemoteConfig$Update;Landroid/view/View;)V
    .registers 4

    invoke-static {p0, p1, p2, p3}, Lcom/lagradost/cloudstream3/WaveUpdater;->check$lambda$3$0(Landroidx/appcompat/app/AlertDialog;Landroid/app/Activity;Lcom/lagradost/cloudstream3/RemoteConfig$Update;Landroid/view/View;)V

    return-void
.end method

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_ae263950495f70af2e39a9abfd81a294e2634951898a111e778ec1c4b847dc55)
.method static constructor <clinit>()V
    .registers 1

    new-instance v0, Lcom/lagradost/cloudstream3/WaveUpdater;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/WaveUpdater;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/WaveUpdater;->INSTANCE:Lcom/lagradost/cloudstream3/WaveUpdater;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=java, evidence=ev_79665ae789d44f9fbd84f47f35f49134aecece1b3da939aa3f826b53901dbdd6)
    private WaveUpdater() {
    }

// Method: apkFile(android.content.Context, int): java.io.File (overload=0, repr=java, evidence=ev_d34c7e08fcd092113fa4f23f8ba9f36a08f658d6d0d1a110180955e570cf4ba0)
    private final File apkFile(Context ctx, int code) {
        return new File(updatesDir(ctx), "wavestream-" + code + ".apk");
    }

// Method: available(com.lagradost.cloudstream3.RemoteConfig$Update): boolean (overload=0, repr=java, evidence=ev_dce88b208207a663f829ee2fae7072d36ea37bcc00f0be55d9100e847f280a0c)
    private final boolean available(RemoteConfig.Update u) {
        return u.getApkUrl() != null && u.getVersionCode() > 87;
    }

// Method: canInstall(android.content.Context): boolean (overload=0, repr=java, evidence=ev_b0cb0240ff1901102af6eea30ba1aba1257f312ca4a97ffa9e10a3feda2c2183)
    private final boolean canInstall(Context ctx) {
        return Build.VERSION.SDK_INT < 26 || ctx.getPackageManager().canRequestPackageInstalls();
    }

// Method: check(android.app.Activity, boolean): boolean (overload=0, repr=java, evidence=ev_834a29624bc28f26aa3576badf840544fb0119e7f9f56008e66e51fe6ee55149)
    public final boolean check(final Activity activity, boolean manual) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            return false;
        }
        Activity activity2 = activity;
        final RemoteConfig.Update update = RemoteConfig.INSTANCE.current(activity2).getUpdate();
        cleanupOldFiles(activity2);
        if (!available(update)) {
            if (manual) {
                Toast.makeText(activity2, R.string.no_update_found, 0).show();
            }
            return false;
        }
        if (!downloading && !isDialogShowing(activity)) {
            OwnedDialog ownedDialog = dialogRef;
            if (ownedDialog != null) {
                ownedDialog.dismiss();
            }
            boolean zIsForced = isForced(activity2, update);
            if (!zIsForced && !manual && RemoteConfig.INSTANCE.rolloutBucket(activity2) >= update.getRolloutPercent()) {
                return false;
            }
            final SharedPreferences sharedPreferencesPrefs = prefs(activity2);
            if (!zIsForced && !manual && sharedPreferencesPrefs.getInt(KEY_SNOOZE_CODE, -1) == update.getVersionCode() && System.currentTimeMillis() < sharedPreferencesPrefs.getLong(KEY_SNOOZE_UNTIL, 0L)) {
                return false;
            }
            if (sharedPreferencesPrefs.getBoolean(KEY_PENDING_INSTALL, false) && canInstall(activity2)) {
                sharedPreferencesPrefs.edit().remove(KEY_PENDING_INSTALL).apply();
                startUpdate(activity, update);
                return true;
            }
            StringBuilder sb = new StringBuilder();
            if (!StringsKt.isBlank(update.getChangelog())) {
                sb.append(StringsKt.trim((CharSequence) update.getChangelog()).toString());
            }
            if (update.getSize() > 0) {
                if (sb.length() > 0) {
                    sb.append("\n\n");
                }
                String str = String.format("Size: %.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(update.getSize() / 1000000.0d)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb.append(str);
            }
            String string = sb.toString();
            AlertDialog.Builder builder = new AlertDialog.Builder(activity2, R.style.AlertDialogCustom);
            String string2 = activity.getString(R.string.new_update_format);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{BuildConfig.VERSION_NAME, update.getVersionName()}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            AlertDialog.Builder title = builder.setTitle(str2);
            String str3 = string;
            if (StringsKt.isBlank(str3)) {
                str3 = null;
            }
            AlertDialog.Builder neutralButton = title.setMessage(str3).setCancelable(!zIsForced).setPositiveButton(R.string.update, (DialogInterface.OnClickListener) null).setNeutralButton("Download link", (DialogInterface.OnClickListener) null);
            if (!zIsForced) {
                neutralButton.setNegativeButton("Later", new DialogInterface.OnClickListener() { // from class: com.lagradost.cloudstream3.WaveUpdater$$ExternalSyntheticLambda12
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        sharedPreferencesPrefs.edit().putInt(WaveUpdater.KEY_SNOOZE_CODE, update.getVersionCode()).putLong(WaveUpdater.KEY_SNOOZE_UNTIL, System.currentTimeMillis() + WaveUpdater.SNOOZE_MS).apply();
                    }
                });
            }
            final AlertDialog alertDialogCreate = neutralButton.create();
            Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
            alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.lagradost.cloudstream3.WaveUpdater$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    WaveUpdater.check$lambda$3(alertDialogCreate, activity, update, dialogInterface);
                }
            });
            alertDialogCreate.show();
            dialogRef = new OwnedDialog(alertDialogCreate, activity);
        }
        return true;
    }

// Method: check$default(com.lagradost.cloudstream3.WaveUpdater, android.app.Activity, boolean, int, java.lang.Object): boolean (overload=0, repr=java, evidence=ev_63896fab97e96530a495537ce51b07e87b01671b12b2e4883e459fb140ee2751)
    public static /* synthetic */ boolean check$default(WaveUpdater waveUpdater, Activity activity, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return waveUpdater.check(activity, z);
    }

// Method: check$lambda$2(android.content.SharedPreferences, com.lagradost.cloudstream3.RemoteConfig$Update, android.content.DialogInterface, int): void (overload=0, repr=smali, evidence=ev_f3e7ad5a991c16870e314c1e35a6130b8743822ffb560a50d65c7f8c79d7afb1)
.method static final check$lambda$2(Landroid/content/SharedPreferences;Lcom/lagradost/cloudstream3/RemoteConfig$Update;Landroid/content/DialogInterface;I)V
    .registers 6

    .line 87
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string p2, "snooze_code"

    invoke-virtual {p1}, Lcom/lagradost/cloudstream3/RemoteConfig$Update;->getVersionCode()I

    move-result p1

    invoke-interface {p0, p2, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 88
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    const-wide/32 v0, 0x2932e00

    add-long/2addr p1, v0

    const-string p3, "snooze_until"

    invoke-interface {p0, p3, p1, p2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

// Method: check$lambda$3(androidx.appcompat.app.AlertDialog, android.app.Activity, com.lagradost.cloudstream3.RemoteConfig$Update, android.content.DialogInterface): void (overload=0, repr=java, evidence=ev_fb7c3cda6ca7c217c86f813202a6b8bc153f6020a4df6ec945a042b10110d1cd)
    static final void check$lambda$3(final AlertDialog alertDialog, final Activity activity, final RemoteConfig.Update update, DialogInterface dialogInterface) {
        alertDialog.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.lagradost.cloudstream3.WaveUpdater$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WaveUpdater.check$lambda$3$0(alertDialog, activity, update, view);
            }
        });
        alertDialog.getButton(-3).setOnClickListener(new View.OnClickListener() { // from class: com.lagradost.cloudstream3.WaveUpdater$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WaveUpdater.check$lambda$3$1(activity, view);
            }
        });
    }

// Method: check$lambda$3$0(androidx.appcompat.app.AlertDialog, android.app.Activity, com.lagradost.cloudstream3.RemoteConfig$Update, android.view.View): void (overload=0, repr=java, evidence=ev_a47a39e25cb423ab0c6a5ef5c45a5383beaafc3d4d59b84b2c2d96434264c58a)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void check$lambda$3$0(AlertDialog alertDialog, Activity activity, RemoteConfig.Update update, View view) {
        alertDialog.dismiss();
        INSTANCE.startUpdate(activity, update);
    }

// Method: check$lambda$3$1(android.app.Activity, android.view.View): void (overload=0, repr=java, evidence=ev_3dd891bf21d9a21847e8ac5fda1042b376fec049860a3dac20d86f8aa7ced59b)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void check$lambda$3$1(Activity activity, View view) {
        INSTANCE.openDirectLink(activity);
    }

// Method: cleanupOldFiles(android.content.Context): void (overload=0, repr=java, evidence=ev_8052d09d678712a1e071c7da3fb516b9ddc8104cc14894e1c27cd3eb4fa25b9c)
    private final void cleanupOldFiles(Context ctx) {
        List<String> groupValues;
        String str;
        File[] fileArrListFiles = updatesDir(ctx).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                Regex regex = new Regex("wavestream-(\\d+)\\.apk(\\.part)?");
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                MatchResult matchResultMatchEntire = regex.matchEntire(name);
                Integer intOrNull = (matchResultMatchEntire == null || (groupValues = matchResultMatchEntire.getGroupValues()) == null || (str = groupValues.get(1)) == null) ? null : StringsKt.toIntOrNull(str);
                if (intOrNull == null || intOrNull.intValue() <= 87) {
                    file.delete();
                }
            }
        }
    }

// Method: download(com.lagradost.cloudstream3.RemoteConfig$Update, java.io.File, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit>): void (overload=0, repr=java, evidence=ev_e856f199f7361a7a2ec4523ddde080fe4e9254244cc695a16575f191a14e829d)
    private final void download(RemoteConfig.Update u, File target, Function1<? super Long, Unit> onProgress) throws InterruptedException, IOException {
        File file = new File(target.getPath() + ".part");
        if (file.length() > u.getSize()) {
            file.delete();
        }
        List<String> apkUrls = u.getApkUrls();
        if (apkUrls.isEmpty()) {
            apkUrls = CollectionsKt.listOfNotNull(u.getApkUrl());
        }
        List<String> list = apkUrls;
        int i = 0;
        while (true) {
            if (u.getSize() > 0 && file.length() >= u.getSize()) {
                break;
            }
            try {
                downloadOnce(list.get(i % list.size()), file, onProgress);
                break;
            } catch (IOException e) {
                i++;
                if (i >= list.size() * 3) {
                    throw e;
                }
                Thread.sleep(((long) ((i / list.size()) + 1)) * 2000);
            }
        }
        if (u.getSize() > 0 && file.length() != u.getSize()) {
            file.delete();
            throw new IOException("size mismatch: " + file.length() + " != " + u.getSize());
        }
        if (!Intrinsics.areEqual(sha256(file), u.getSha256())) {
            file.delete();
            throw new SecurityException("sha256 mismatch");
        }
        if (target.exists()) {
            target.delete();
        }
        if (!file.renameTo(target)) {
            throw new IOException("rename failed");
        }
        if (Build.VERSION.SDK_INT < 24) {
            target.setReadable(true, false);
        }
    }

// Method: downloadOnce(java.lang.String, java.io.File, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit>): void (overload=0, repr=java, evidence=ev_db5f0ab47a29ba95c7f670a7242df6fcd7576bf03f96efbe8e7911ac12d3bcfe)
    private final void downloadOnce(String url, final File part, final Function1<? super Long, Unit> onProgress) throws IOException {
        final long length = part.length();
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("User-Agent", "WaveStream/1.0.21"));
        if (length > 0) {
            mapMutableMapOf.put("Range", "bytes=" + length + '-');
        }
        WaveHttp.INSTANCE.execute(WaveHttp.INSTANCE.get(url, mapMutableMapOf), true, new Function1() { // from class: com.lagradost.cloudstream3.WaveUpdater$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WaveUpdater.downloadOnce$lambda$0(length, onProgress, part, (Response) obj);
            }
        });
    }

// Method: downloadOnce$lambda$0(long, kotlin.jvm.functions.Function1, java.io.File, okhttp3.Response): kotlin.Unit (overload=0, repr=java, evidence=ev_98a3470b9402bc5af73d060857b752ae52b323892cfe16754d893237af320ea0)
    static final Unit downloadOnce$lambda$0(long j, Function1 function1, File file, Response res) throws IOException {
        Intrinsics.checkNotNullParameter(res, "res");
        int iCode = res.code();
        long j2 = 0;
        boolean z = iCode == 206 && j > 0;
        if (iCode != 200 && iCode != 206) {
            throw new IOException("HTTP " + iCode);
        }
        if (!z) {
            j = 0;
        }
        InputStream inputStreamByteStream = res.body().byteStream();
        try {
            InputStream inputStream = inputStreamByteStream;
            FileOutputStream fileOutputStream = new FileOutputStream(file, z);
            try {
                FileOutputStream fileOutputStream2 = fileOutputStream;
                byte[] bArr = new byte[65536];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i >= 0) {
                        fileOutputStream2.write(bArr, 0, i);
                        j += (long) i;
                        if (j - j2 > 262144) {
                            function1.invoke(Long.valueOf(j));
                            j2 = j;
                        }
                    } else {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStream, null);
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(inputStreamByteStream, null);
                        function1.invoke(Long.valueOf(j));
                        return Unit.INSTANCE;
                    }
                    try {
                        throw th;
                    } catch (Throwable th) {
                        CloseableKt.closeFinally(inputStreamByteStream, th);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

// Method: install(android.content.Context, java.io.File): void (overload=0, repr=java, evidence=ev_79ff4fb722f64fa2908126386384269011966cfe5019d5173b84604f2440b11b)
    private final void install(Context ctx, File apk) {
        Uri uriFromFile;
        if (Build.VERSION.SDK_INT >= 24) {
            uriFromFile = FileProvider.getUriForFile(ctx, "com.wavestream.app.provider", apk);
        } else {
            uriFromFile = Uri.fromFile(apk);
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uriFromFile, "application/vnd.android.package-archive");
        intent.addFlags(268435457);
        intent.putExtra("android.intent.extra.NOT_UNKNOWN_SOURCE", true);
        try {
            ctx.startActivity(intent);
        } catch (Exception e) {
            Log.e(TAG, "could not launch installer", e);
            Toast.makeText(ctx, R.string.update_notification_failed, 1).show();
            openDirectLink(ctx);
        }
    }

// Method: isDialogShowing(android.app.Activity): boolean (overload=0, repr=java, evidence=ev_faa8cc221ef376ca6a7850262fc7e04640aba23b30eb1cc72857bdcb0655ccd3)
    private final boolean isDialogShowing(Activity activity) {
        OwnedDialog ownedDialog = dialogRef;
        return ownedDialog != null && ownedDialog.isLiveFor(activity);
    }

// Method: isForced(android.content.Context, com.lagradost.cloudstream3.RemoteConfig$Update): boolean (overload=0, repr=java, evidence=ev_a7bdc135a8e70d540affdd60ed70503da6d8fb35f7c814222513f6ef2a24a782)
    private final boolean isForced(Context ctx, RemoteConfig.Update u) {
        return 87 < u.getMinVersionCode() || RemoteConfig.INSTANCE.current(ctx).isThisVersionBlocked();
    }

// Method: m8425$r8$lambda$M40vdcm6vZagD9l_GObF2zY0A(java.lang.Object, android.content.Context, java.io.File, android.app.Activity, androidx.appcompat.app.AlertDialog): void (overload=0, repr=smali, evidence=ev_5d9b9d311bfdad3128170bd7c08a31b7678f70b7b6a009387872994b648ab677)
.method public static synthetic $r8$lambda$-M40vdcm6vZagD9l_GObF-2zY0A(Ljava/lang/Object;Landroid/content/Context;Ljava/io/File;Landroid/app/Activity;Landroidx/appcompat/app/AlertDialog;)V
    .registers 5

    invoke-static {p0, p1, p2, p3, p4}, Lcom/lagradost/cloudstream3/WaveUpdater;->startUpdate$lambda$5$1(Ljava/lang/Object;Landroid/content/Context;Ljava/io/File;Landroid/app/Activity;Landroidx/appcompat/app/AlertDialog;)V

    return-void
.end method

// Method: openDirectLink(android.content.Context): void (overload=0, repr=java, evidence=ev_140bd8172a8eaec39efac79bb20a8452fc27fdc34c69c701bd900ea39c52d303)
    /* JADX INFO: Access modifiers changed from: private */
    public final void openDirectLink(Context ctx) {
        Object objM9002constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            WaveUpdater waveUpdater = this;
            ctx.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(WaveApi.INSTANCE.url(ctx, "/download"))).addFlags(268435456));
            objM9002constructorimpl = Result.m9002constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9002constructorimpl = Result.m9002constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9005exceptionOrNullimpl = Result.m9005exceptionOrNullimpl(objM9002constructorimpl);
        if (thM9005exceptionOrNullimpl != null) {
            Log.w(TAG, "no browser for direct link", thM9005exceptionOrNullimpl);
        }
    }

// Method: prefs(android.content.Context): android.content.SharedPreferences (overload=0, repr=java, evidence=ev_291da117acb2ee35dec5f973a44a14b82d0aa099d0f289c8f416f571c09d8973)
    private final SharedPreferences prefs(Context ctx) {
        return ctx.getSharedPreferences(PREFS, 0);
    }

// Method: sha256(java.io.File): java.lang.String (overload=0, repr=java, evidence=ev_07bb2aa730cbaca7be1e7b0c701dc7b0a8d3d282dadec0b3c997d58c92a9967f)
    private final String sha256(File f) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(f);
        try {
            FileInputStream fileInputStream2 = fileInputStream;
            byte[] bArr = new byte[65536];
            while (true) {
                int i = fileInputStream2.read(bArr);
                if (i >= 0) {
                    messageDigest.update(bArr, 0, i);
                } else {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileInputStream, null);
                    byte[] bArrDigest = messageDigest.digest();
                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.lagradost.cloudstream3.WaveUpdater$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WaveUpdater.sha256$lambda$1(((Byte) obj).byteValue());
                        }
                    }, 30, (Object) null);
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

// Method: sha256$lambda$1(byte): java.lang.CharSequence (overload=0, repr=java, evidence=ev_453ad73ea59f369a1ffd436120279da2999600c6684c758d350dcd81bea0eb36)
    static final CharSequence sha256$lambda$1(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

// Method: startUpdate(android.app.Activity, com.lagradost.cloudstream3.RemoteConfig$Update): void (overload=0, repr=java, evidence=ev_9480c282631ae3c98b814c7ec7d0a6997bda0a08c64d58d9682feccc1a3cd33e)
    private final void startUpdate(final Activity activity, final RemoteConfig.Update u) {
        Activity activity2 = activity;
        if (!canInstall(activity2)) {
            prefs(activity2).edit().putBoolean(KEY_PENDING_INSTALL, true).apply();
            AlertDialog alertDialogCreate = new AlertDialog.Builder(activity2, R.style.AlertDialogCustom).setTitle(R.string.update_install_permission_title).setMessage(R.string.update_install_permission_msg).setCancelable(!isForced(activity2, u)).setPositiveButton(R.string.update_open_settings, new DialogInterface.OnClickListener() { // from class: com.lagradost.cloudstream3.WaveUpdater$$ExternalSyntheticLambda4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    WaveUpdater.startUpdate$lambda$0(activity, dialogInterface, i);
                }
            }).setNeutralButton("Download link", new DialogInterface.OnClickListener() { // from class: com.lagradost.cloudstream3.WaveUpdater$$ExternalSyntheticLambda5
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    WaveUpdater.INSTANCE.openDirectLink(activity);
                }
            }).create();
            Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
            alertDialogCreate.show();
            dialogRef = new OwnedDialog(alertDialogCreate, activity);
            return;
        }
        final File fileApkFile = apkFile(activity2, u.getVersionCode());
        final ProgressBar progressBar = new ProgressBar(activity2, null, android.R.attr.progressBarStyleHorizontal);
        progressBar.setMax(1000);
        progressBar.setIndeterminate(u.getSize() <= 0);
        final TextView textView = new TextView(activity2);
        textView.setGravity(GravityCompat.END);
        textView.setText("0%");
        int i = (int) (20.0f * activity.getResources().getDisplayMetrics().density);
        LinearLayout linearLayout = new LinearLayout(activity2);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(i, i / 2, i, 0);
        linearLayout.addView(progressBar);
        linearLayout.addView(textView);
        final AlertDialog alertDialogCreate2 = new AlertDialog.Builder(activity2, R.style.AlertDialogCustom).setTitle(R.string.update_notification_downloading).setView(linearLayout).setCancelable(false).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate2, "create(...)");
        alertDialogCreate2.show();
        dialogRef = new OwnedDialog(alertDialogCreate2, activity);
        downloading = true;
        final Context applicationContext = activity.getApplicationContext();
        Thread thread = new Thread(new Runnable() { // from class: com.lagradost.cloudstream3.WaveUpdater$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                WaveUpdater.startUpdate$lambda$5(activity, fileApkFile, u, progressBar, textView, applicationContext, alertDialogCreate2);
            }
        });
        thread.setName("wave-update");
        thread.setDaemon(true);
        thread.start();
    }

// Method: startUpdate$lambda$0(android.app.Activity, android.content.DialogInterface, int): void (overload=0, repr=java, evidence=ev_f7500b730fd52ee32b2b5baf42c9740593f6864ab703323829e1a46cb7fdee4d)
    static final void startUpdate$lambda$0(Activity activity, DialogInterface dialogInterface, int i) {
        try {
            Result.Companion companion = Result.INSTANCE;
            activity.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + activity.getPackageName())));
            Result.m9002constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9002constructorimpl(ResultKt.createFailure(th));
        }
    }

// Method: startUpdate$lambda$1(android.app.Activity, android.content.DialogInterface, int): void (overload=0, repr=smali, evidence=ev_a1e7fa49d8e3d30dacfb67112c4b78164f83f1aad40ad699e942416d4a170e41)
.method static final startUpdate$lambda$1(Landroid/app/Activity;Landroid/content/DialogInterface;I)V
    .registers 3

    .line 130
    sget-object p1, Lcom/lagradost/cloudstream3/WaveUpdater;->INSTANCE:Lcom/lagradost/cloudstream3/WaveUpdater;

    check-cast p0, Landroid/content/Context;

    invoke-direct {p1, p0}, Lcom/lagradost/cloudstream3/WaveUpdater;->openDirectLink(Landroid/content/Context;)V

    return-void
.end method

// Method: startUpdate$lambda$5(android.app.Activity, java.io.File, com.lagradost.cloudstream3.RemoteConfig$Update, android.widget.ProgressBar, android.widget.TextView, android.content.Context, androidx.appcompat.app.AlertDialog): void (overload=0, repr=java, evidence=ev_030b0819e6143b19abdd305e9857c3c9bc37f758b577055e007d823f12da13c0)
    static final void startUpdate$lambda$5(final Activity activity, final File file, final RemoteConfig.Update update, final ProgressBar progressBar, final TextView textView, final Context context, final AlertDialog alertDialog) {
        Object objM9002constructorimpl;
        WaveUpdater waveUpdater = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (!file.exists() || file.length() != update.getSize() || !Intrinsics.areEqual(waveUpdater.sha256(file), update.getSha256())) {
                waveUpdater.download(update, file, new Function1() { // from class: com.lagradost.cloudstream3.WaveUpdater$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WaveUpdater.startUpdate$lambda$5$0$0(update, activity, progressBar, textView, ((Long) obj).longValue());
                    }
                });
            }
            objM9002constructorimpl = Result.m9002constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9002constructorimpl = Result.m9002constructorimpl(ResultKt.createFailure(th));
        }
        final Object obj = objM9002constructorimpl;
        downloading = false;
        activity.runOnUiThread(new Runnable() { // from class: com.lagradost.cloudstream3.WaveUpdater$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                WaveUpdater.startUpdate$lambda$5$1(obj, context, file, activity, alertDialog);
            }
        });
    }

// Method: startUpdate$lambda$5$0$0(com.lagradost.cloudstream3.RemoteConfig$Update, android.app.Activity, android.widget.ProgressBar, android.widget.TextView, long): kotlin.Unit (overload=0, repr=java, evidence=ev_c0a2ac431369a29704c21394857da8fb26f6e9ac1419fcbb2a431889bebff27f)
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startUpdate$lambda$5$0$0(final RemoteConfig.Update update, Activity activity, final ProgressBar progressBar, final TextView textView, final long j) {
        if (update.getSize() > 0) {
            activity.runOnUiThread(new Runnable() { // from class: com.lagradost.cloudstream3.WaveUpdater$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    WaveUpdater.startUpdate$lambda$5$0$0$0(j, update, progressBar, textView);
                }
            });
        }
        return Unit.INSTANCE;
    }

// Method: startUpdate$lambda$5$0$0$0(long, com.lagradost.cloudstream3.RemoteConfig$Update, android.widget.ProgressBar, android.widget.TextView): void (overload=0, repr=java, evidence=ev_32202c290617c97de11aa447b9e113f2a864561d6e9b35f52121a51d57786740)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void startUpdate$lambda$5$0$0$0(long j, RemoteConfig.Update update, ProgressBar progressBar, TextView textView) {
        int iCoerceIn = RangesKt.coerceIn((int) ((j * 1000) / update.getSize()), 0, 1000);
        progressBar.setProgress(iCoerceIn);
        StringBuilder sb = new StringBuilder();
        sb.append(iCoerceIn / 10);
        sb.append('%');
        textView.setText(sb.toString());
    }

// Method: startUpdate$lambda$5$1(java.lang.Object, android.content.Context, java.io.File, android.app.Activity, androidx.appcompat.app.AlertDialog): void (overload=0, repr=java, evidence=ev_fa8ab088be4d7558595750690d19712890cb8848810aa88b619a7d7ec8bc6a3c)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void startUpdate$lambda$5$1(Object obj, Context context, File file, Activity activity, AlertDialog alertDialog) {
        try {
            Result.Companion companion = Result.INSTANCE;
            alertDialog.dismiss();
            Result.m9002constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9002constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9009isSuccessimpl(obj)) {
            WaveUpdater waveUpdater = INSTANCE;
            Intrinsics.checkNotNull(context);
            waveUpdater.install(context, file);
        } else {
            Log.w(TAG, "update download failed", Result.m9005exceptionOrNullimpl(obj));
            Toast.makeText(context, R.string.download_failed, 1).show();
            if (activity.isFinishing()) {
                return;
            }
            INSTANCE.check(activity, true);
        }
    }

// Method: updatesDir(android.content.Context): java.io.File (overload=0, repr=java, evidence=ev_b921232c1e6e71791d921cd5841f8e0b1fc7d7ee86886ce15a4f5d04b8634b80)
    private final File updatesDir(Context ctx) {
        File cacheDir;
        if (Build.VERSION.SDK_INT >= 24 || (cacheDir = ctx.getExternalFilesDir(null)) == null) {
            cacheDir = ctx.getCacheDir();
        }
        File file = new File(cacheDir, "updates");
        file.mkdirs();
        return file;
    }
