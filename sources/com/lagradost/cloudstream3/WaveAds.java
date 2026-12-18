// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_ec436bed9df5594a0663dde2025a222b933a0ddf9e0e347a904ceec5c9aa5df9
// Class: com.lagradost.cloudstream3.WaveAds

// --- Fields ---
// long AD_OPEN_MAX_MS = {"type":"long","value":"300000"};
// java.lang.String BEFORE_PLAY = {"type":"string","value":"before_play"};
// com.lagradost.cloudstream3.WaveAds INSTANCE;
// java.lang.String PLAYER_EXIT = {"type":"string","value":"player_exit"};
// java.lang.String PREFS = {"type":"string","value":"wavestream_ads"};
// java.lang.String TAG = {"type":"string","value":"WaveAds"};
// long adOpenAt;
// long playerOpenedAt;

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_b78791d9e3cf27387b19daea0546015c15e331b0dbace3c9b0cb540b8b43be56)
.method static constructor <clinit>()V
    .registers 1

    new-instance v0, Lcom/lagradost/cloudstream3/WaveAds;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/WaveAds;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/WaveAds;->INSTANCE:Lcom/lagradost/cloudstream3/WaveAds;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=java, evidence=ev_f49eab69efcd26d6cdff560c64f1496d02692103fcbc5a9d17d6cf2af44694bb)
    private WaveAds() {
    }

// Method: adGroup(android.content.Context): java.lang.String (overload=0, repr=java, evidence=ev_ab2c0ede906702698a0fb80ed6dcb4395d33a87a1eef689a54d650128c9c181d)
    public final String adGroup(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            RemoteConfig.Ads ads = RemoteConfig.INSTANCE.current(ctx).getAds();
            if (!ads.getEnabled()) {
                return null;
            }
            if (ads.getPhoneOnly() && AdLockActivity.INSTANCE.isTvDevice(ctx)) {
                return null;
            }
            return inRollout(ctx, ads) ? "a" : "n";
        } catch (Throwable unused) {
            return null;
        }
    }

// Method: flushOfflineSkips(android.content.Context): void (overload=0, repr=java, evidence=ev_1d2e72ba9f2655ff0be61dbd2e612a9cf308f62c931d1adfea6780481bf9be2c)
    private final void flushOfflineSkips(Context ctx) {
        SharedPreferences sharedPreferencesPrefs = prefs(ctx);
        for (String str : CollectionsKt.listOf((Object[]) new String[]{BEFORE_PLAY, PLAYER_EXIT})) {
            int i = sharedPreferencesPrefs.getInt("offline_" + str, 0);
            if (i > 0) {
                sharedPreferencesPrefs.edit().putInt("offline_" + str, 0).apply();
                for (int i2 = 0; i2 < i; i2++) {
                    WaveStats.INSTANCE.ad(ctx, WaveStats.INSTANCE.newBreakId(), str, "skip_offline");
                }
            }
        }
    }

// Method: inRollout(android.content.Context, com.lagradost.cloudstream3.RemoteConfig$Ads): boolean (overload=0, repr=java, evidence=ev_7ffc0fe822ffc6cfb60af79c09c8cec8eb1b0e4f0f0c41eab75588e3ac1262a3)
    private final boolean inRollout(Context ctx, RemoteConfig.Ads cfg) {
        return ((RemoteConfig.INSTANCE.rolloutBucket(ctx) * 37) + 11) % 100 < cfg.getRolloutPercent();
    }

// Method: installedAt(android.content.Context): long (overload=0, repr=java, evidence=ev_1593e7ecb9b095efa724a24835ccc8241739b0c3b370db32166bab62b8170365)
    private final long installedAt(Context ctx) {
        try {
            return ctx.getPackageManager().getPackageInfo(ctx.getPackageName(), 0).firstInstallTime;
        } catch (Throwable unused) {
            return 0L;
        }
    }

// Method: isOnline(android.content.Context): boolean (overload=0, repr=java, evidence=ev_b2b93e1ce3ceb6f16dc6871facea24d38e2e72ffe542c9e318e605fe887cbcba)
    private final boolean isOnline(Context ctx) {
        try {
            Object systemService = ctx.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            return networkCapabilities != null && networkCapabilities.hasCapability(12);
        } catch (Throwable unused) {
            return true;
        }
    }

// Method: maybeShow(android.app.Activity, java.lang.String): boolean (overload=0, repr=java, evidence=ev_7e43058d51360af59da9bfbde97cdbb81083bebf384db99691eacc914dcd883f)
    /* JADX WARN: Code duplicated, block: B:118:0x02b4 A[Catch: all -> 0x032a, TryCatch #0 {all -> 0x032a, blocks: (B:8:0x0022, B:11:0x0037, B:13:0x003d, B:16:0x004a, B:18:0x0052, B:20:0x005b, B:23:0x0062, B:26:0x006d, B:28:0x0075, B:31:0x0085, B:33:0x008f, B:34:0x0096, B:36:0x00a0, B:38:0x00a6, B:40:0x00b2, B:42:0x00be, B:44:0x00c4, B:45:0x00c6, B:48:0x0103, B:51:0x0118, B:55:0x0138, B:57:0x0149, B:61:0x0152, B:63:0x015c, B:65:0x016a, B:67:0x0174, B:69:0x0180, B:71:0x0192, B:75:0x019e, B:77:0x01c9, B:80:0x01d1, B:82:0x01e9, B:85:0x0209, B:87:0x0213, B:89:0x021c, B:91:0x0222, B:94:0x022b, B:96:0x0233, B:98:0x023d, B:102:0x0269, B:104:0x0279, B:106:0x027f, B:108:0x0294, B:110:0x029a, B:112:0x02a4, B:118:0x02b4, B:120:0x02be, B:132:0x030e, B:122:0x02dd, B:125:0x02f4, B:127:0x0300, B:123:0x02e6, B:19:0x0057), top: B:137:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x02be A[Catch: all -> 0x032a, TryCatch #0 {all -> 0x032a, blocks: (B:8:0x0022, B:11:0x0037, B:13:0x003d, B:16:0x004a, B:18:0x0052, B:20:0x005b, B:23:0x0062, B:26:0x006d, B:28:0x0075, B:31:0x0085, B:33:0x008f, B:34:0x0096, B:36:0x00a0, B:38:0x00a6, B:40:0x00b2, B:42:0x00be, B:44:0x00c4, B:45:0x00c6, B:48:0x0103, B:51:0x0118, B:55:0x0138, B:57:0x0149, B:61:0x0152, B:63:0x015c, B:65:0x016a, B:67:0x0174, B:69:0x0180, B:71:0x0192, B:75:0x019e, B:77:0x01c9, B:80:0x01d1, B:82:0x01e9, B:85:0x0209, B:87:0x0213, B:89:0x021c, B:91:0x0222, B:94:0x022b, B:96:0x0233, B:98:0x023d, B:102:0x0269, B:104:0x0279, B:106:0x027f, B:108:0x0294, B:110:0x029a, B:112:0x02a4, B:118:0x02b4, B:120:0x02be, B:132:0x030e, B:122:0x02dd, B:125:0x02f4, B:127:0x0300, B:123:0x02e6, B:19:0x0057), top: B:137:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02dd A[Catch: all -> 0x032a, TryCatch #0 {all -> 0x032a, blocks: (B:8:0x0022, B:11:0x0037, B:13:0x003d, B:16:0x004a, B:18:0x0052, B:20:0x005b, B:23:0x0062, B:26:0x006d, B:28:0x0075, B:31:0x0085, B:33:0x008f, B:34:0x0096, B:36:0x00a0, B:38:0x00a6, B:40:0x00b2, B:42:0x00be, B:44:0x00c4, B:45:0x00c6, B:48:0x0103, B:51:0x0118, B:55:0x0138, B:57:0x0149, B:61:0x0152, B:63:0x015c, B:65:0x016a, B:67:0x0174, B:69:0x0180, B:71:0x0192, B:75:0x019e, B:77:0x01c9, B:80:0x01d1, B:82:0x01e9, B:85:0x0209, B:87:0x0213, B:89:0x021c, B:91:0x0222, B:94:0x022b, B:96:0x0233, B:98:0x023d, B:102:0x0269, B:104:0x0279, B:106:0x027f, B:108:0x0294, B:110:0x029a, B:112:0x02a4, B:118:0x02b4, B:120:0x02be, B:132:0x030e, B:122:0x02dd, B:125:0x02f4, B:127:0x0300, B:123:0x02e6, B:19:0x0057), top: B:137:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x02e6 A[Catch: all -> 0x032a, TryCatch #0 {all -> 0x032a, blocks: (B:8:0x0022, B:11:0x0037, B:13:0x003d, B:16:0x004a, B:18:0x0052, B:20:0x005b, B:23:0x0062, B:26:0x006d, B:28:0x0075, B:31:0x0085, B:33:0x008f, B:34:0x0096, B:36:0x00a0, B:38:0x00a6, B:40:0x00b2, B:42:0x00be, B:44:0x00c4, B:45:0x00c6, B:48:0x0103, B:51:0x0118, B:55:0x0138, B:57:0x0149, B:61:0x0152, B:63:0x015c, B:65:0x016a, B:67:0x0174, B:69:0x0180, B:71:0x0192, B:75:0x019e, B:77:0x01c9, B:80:0x01d1, B:82:0x01e9, B:85:0x0209, B:87:0x0213, B:89:0x021c, B:91:0x0222, B:94:0x022b, B:96:0x0233, B:98:0x023d, B:102:0x0269, B:104:0x0279, B:106:0x027f, B:108:0x0294, B:110:0x029a, B:112:0x02a4, B:118:0x02b4, B:120:0x02be, B:132:0x030e, B:122:0x02dd, B:125:0x02f4, B:127:0x0300, B:123:0x02e6, B:19:0x0057), top: B:137:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x030e A[Catch: all -> 0x032a, TRY_LEAVE, TryCatch #0 {all -> 0x032a, blocks: (B:8:0x0022, B:11:0x0037, B:13:0x003d, B:16:0x004a, B:18:0x0052, B:20:0x005b, B:23:0x0062, B:26:0x006d, B:28:0x0075, B:31:0x0085, B:33:0x008f, B:34:0x0096, B:36:0x00a0, B:38:0x00a6, B:40:0x00b2, B:42:0x00be, B:44:0x00c4, B:45:0x00c6, B:48:0x0103, B:51:0x0118, B:55:0x0138, B:57:0x0149, B:61:0x0152, B:63:0x015c, B:65:0x016a, B:67:0x0174, B:69:0x0180, B:71:0x0192, B:75:0x019e, B:77:0x01c9, B:80:0x01d1, B:82:0x01e9, B:85:0x0209, B:87:0x0213, B:89:0x021c, B:91:0x0222, B:94:0x022b, B:96:0x0233, B:98:0x023d, B:102:0x0269, B:104:0x0279, B:106:0x027f, B:108:0x0294, B:110:0x029a, B:112:0x02a4, B:118:0x02b4, B:120:0x02be, B:132:0x030e, B:122:0x02dd, B:125:0x02f4, B:127:0x0300, B:123:0x02e6, B:19:0x0057), top: B:137:0x0022 }] */
    public final boolean maybeShow(Activity activity, String placement) {
        int i;
        String str;
        boolean z;
        boolean z2;
        int i2;
        Intrinsics.checkNotNullParameter(placement, "placement");
        if (activity == null || activity.isFinishing()) {
            return false;
        }
        try {
            RemoteConfig.Ads ads = RemoteConfig.INSTANCE.current(activity).getAds();
            if (!ads.getEnabled()) {
                return false;
            }
            if (ads.getPhoneOnly() && AdLockActivity.INSTANCE.isTvDevice(activity)) {
                return false;
            }
            RemoteConfig.AdPlacement beforePlay = Intrinsics.areEqual(placement, BEFORE_PLAY) ? ads.getBeforePlay() : ads.getPlayerExit();
            if (!beforePlay.getEnabled() || !inRollout(activity, ads)) {
                return false;
            }
            if (adOpenAt != 0 && System.currentTimeMillis() - adOpenAt < 300000) {
                return false;
            }
            boolean zIsOnline = isOnline(activity);
            if (zIsOnline) {
                flushOfflineSkips(activity);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (Intrinsics.areEqual(placement, PLAYER_EXIT) && playerOpenedAt != 0 && jCurrentTimeMillis - playerOpenedAt < ads.getExitMinWatchMs()) {
                playerOpenedAt = 0L;
                skipped(activity, placement, "skip_short");
                return false;
            }
            if (Intrinsics.areEqual(placement, PLAYER_EXIT)) {
                playerOpenedAt = 0L;
            }
            SharedPreferences sharedPreferencesPrefs = prefs(activity);
            int i3 = sharedPreferencesPrefs.getInt("count_" + placement, 0) + 1;
            boolean z3 = false;
            sharedPreferencesPrefs.edit().putInt("count_" + placement, i3).apply();
            if (i3 % beforePlay.getEvery() != 0) {
                return false;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (jCurrentTimeMillis2 - sharedPreferencesPrefs.getLong("last_shown", 0L) < ads.getMinGapMs()) {
                return false;
            }
            String str2 = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date(jCurrentTimeMillis2));
            if (Intrinsics.areEqual(sharedPreferencesPrefs.getString("day", ""), str2)) {
                i = sharedPreferencesPrefs.getInt("day_count", 0);
                z3 = false;
            } else {
                i = 0;
            }
            if (i >= ads.getMaxPerDay()) {
                return z3;
            }
            if (!zIsOnline) {
                skipped(activity, placement, "skip_offline");
                return z3;
            }
            long jInstalledAt = installedAt(activity);
            if (jInstalledAt > 0 && jCurrentTimeMillis2 - jInstalledAt < ads.getNewUserMs()) {
                skipped(activity, placement, "skip_new");
                return false;
            }
            String strNewBreakId = WaveStats.INSTANCE.newBreakId();
            if (Intrinsics.areEqual(beforePlay.getNetwork(), "direct")) {
                List<String> directLinks = ads.getDirectLinks();
                if (directLinks.isEmpty()) {
                    return false;
                }
                int i4 = sharedPreferencesPrefs.getInt("direct_turn", 0);
                sharedPreferencesPrefs.edit().putInt("direct_turn", i4 + 1).apply();
                boolean zOpenDirect = WaveAdActivity.INSTANCE.openDirect(activity, ads, placement, strNewBreakId, directLinks.get(i4 % directLinks.size()));
                if (zOpenDirect) {
                    adOpenAt = ads.getPopInApp() ? jCurrentTimeMillis2 : 0L;
                    sharedPreferencesPrefs.edit().putLong("last_shown", jCurrentTimeMillis2).putString("day", str2).putInt("day_count", i + 1).apply();
                }
                return zOpenDirect;
            }
            int i5 = i;
            RemoteConfig.AdPlacement adPlacement = beforePlay;
            if (Intrinsics.areEqual(beforePlay.getNetwork(), "video")) {
                int i6 = Intrinsics.areEqual(sharedPreferencesPrefs.getString("sdk_day", ""), str2) ? sharedPreferencesPrefs.getInt("sdk_day_count", 0) : 0;
                if (ads.getAdmavenEnabled() && i6 < ads.getAdmavenMaxPerDay()) {
                    if (!AdMavenBridge.INSTANCE.show(activity, ads, strNewBreakId, placement)) {
                        WaveStats.INSTANCE.ad(activity, strNewBreakId, placement, "sdk_nofill");
                        return false;
                    }
                    WaveStats.INSTANCE.ad(activity, strNewBreakId, placement, "sdk");
                    adOpenAt = jCurrentTimeMillis2;
                    sharedPreferencesPrefs.edit().putString("sdk_day", str2).putInt("sdk_day_count", i6 + 1).putLong("last_shown", jCurrentTimeMillis2).putString("day", str2).putInt("day_count", i5 + 1).apply();
                    return true;
                }
                return false;
            }
            SharedPreferences sharedPreferences = sharedPreferencesPrefs;
            if (Intrinsics.areEqual(adPlacement.getNetwork(), "admaven") && ads.getAdmavenEnabled()) {
                str = "day";
                int i7 = sharedPreferences.getInt("sdk_count", 0);
                int i8 = Intrinsics.areEqual(sharedPreferences.getString("sdk_day", ""), str2) ? sharedPreferences.getInt("sdk_day_count", 0) : 0;
                int i9 = i7 + 1;
                if (i9 % ads.getAdmavenEvery() == 0) {
                    z2 = i8 < ads.getAdmavenMaxPerDay();
                    if (z2) {
                        i2 = i8;
                        if (AdMavenBridge.INSTANCE.show(activity, ads, strNewBreakId, placement)) {
                            sharedPreferences = sharedPreferences;
                            WaveStats.INSTANCE.ad(activity, strNewBreakId, placement, "sdk");
                            sharedPreferences.edit().putInt("sdk_count", i9).putString("sdk_day", str2).putInt("sdk_day_count", i2 + 1).apply();
                        }
                        if (z) {
                            adOpenAt = jCurrentTimeMillis2;
                            sharedPreferences.edit().putLong("last_shown", jCurrentTimeMillis2).putString(str, str2).putInt("day_count", i5 + 1).apply();
                        }
                        return z;
                    }
                    if (z2) {
                        WaveStats.INSTANCE.ad(activity, strNewBreakId, placement, "sdk_nofill");
                    } else {
                        sharedPreferences.edit().putInt("sdk_count", i9).apply();
                    }
                } else {
                    sharedPreferences = sharedPreferences;
                }
                sharedPreferences = sharedPreferences;
                if (z2) {
                    i2 = i8;
                    if (AdMavenBridge.INSTANCE.show(activity, ads, strNewBreakId, placement)) {
                        sharedPreferences = sharedPreferences;
                        WaveStats.INSTANCE.ad(activity, strNewBreakId, placement, "sdk");
                        sharedPreferences.edit().putInt("sdk_count", i9).putString("sdk_day", str2).putInt("sdk_day_count", i2 + 1).apply();
                    }
                    if (z) {
                        adOpenAt = jCurrentTimeMillis2;
                        sharedPreferences.edit().putLong("last_shown", jCurrentTimeMillis2).putString(str, str2).putInt("day_count", i5 + 1).apply();
                    }
                    return z;
                }
                if (z2) {
                    WaveStats.INSTANCE.ad(activity, strNewBreakId, placement, "sdk_nofill");
                } else {
                    sharedPreferences.edit().putInt("sdk_count", i9).apply();
                }
            } else {
                str = "day";
            }
            z = !ads.getCodes().isEmpty() && WaveAdActivity.INSTANCE.open(activity, placement, strNewBreakId);
            if (z) {
                adOpenAt = jCurrentTimeMillis2;
                sharedPreferences.edit().putLong("last_shown", jCurrentTimeMillis2).putString(str, str2).putInt("day_count", i5 + 1).apply();
            }
            return z;
        } catch (Throwable th) {
            Log.w(TAG, "ad check failed", th);
            return false;
        }
    }

// Method: onAdClosed(): void (overload=0, repr=java, evidence=ev_18f9d71f6c44723679ac8623bbbfa53e0c279a139b9d1a782282b704f9b9aeb5)
    public final void onAdClosed() {
        adOpenAt = 0L;
        if (playerOpenedAt != 0) {
            playerOpenedAt = System.currentTimeMillis();
        }
    }

// Method: onPlayerExit(android.app.Activity): boolean (overload=0, repr=java, evidence=ev_70e97348ad3aa71fd89171d96069785c7eeaf4f7dca7ac9327fe1a86bf5609e6)
    public final boolean onPlayerExit(Activity activity) {
        return maybeShow(activity, PLAYER_EXIT);
    }

// Method: onPlayerStart(android.app.Activity): boolean (overload=0, repr=java, evidence=ev_0b247416b2f5160d44ec9f4bc0fa537e7ac1a0e7182fa42cb954c6d4b1b98f80)
    public final boolean onPlayerStart(Activity activity) {
        playerOpenedAt = System.currentTimeMillis();
        return maybeShow(activity, BEFORE_PLAY);
    }

// Method: prefs(android.content.Context): android.content.SharedPreferences (overload=0, repr=java, evidence=ev_38bd358b90991526013ef685bfce40247c082fee42151a37a09e7fdefc45c01d)
    private final SharedPreferences prefs(Context ctx) {
        return ctx.getApplicationContext().getSharedPreferences(PREFS, 0);
    }

// Method: skipped(android.content.Context, java.lang.String, java.lang.String): void (overload=0, repr=java, evidence=ev_fe84aa0519c2453b3a2cfc1bcdadba451cd55ba1e8d1f789734c396959faed54)
    private final void skipped(Context ctx, String placement, String step) {
        SharedPreferences sharedPreferencesPrefs = prefs(ctx);
        if (Intrinsics.areEqual(step, "skip_offline")) {
            sharedPreferencesPrefs.edit().putInt("offline_" + placement, RangesKt.coerceAtMost(sharedPreferencesPrefs.getInt("offline_" + placement, 0) + 1, 50)).apply();
            return;
        }
        WaveStats.INSTANCE.ad(ctx, WaveStats.INSTANCE.newBreakId(), placement, step);
    }

// Method: warmUp(android.app.Activity): void (overload=0, repr=java, evidence=ev_918d9abba58c76ea11dda57f1f788ae6207a20fc8fa71eaa855e8385112b06cb)
    public final void warmUp(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            AdMavenBridge.INSTANCE.warmUp(activity, RemoteConfig.INSTANCE.current(activity).getAds());
        } catch (Throwable th) {
            Log.w(TAG, "warm-up failed", th);
        }
    }
