// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_29593c89207e3a183208e9ddd3d7f47905f28aa1f49e5cb53c40ff519e70feec
// Class: com.lagradost.cloudstream3.VerifyPrefs

// --- Fields ---
// com.lagradost.cloudstream3.VerifyPrefs INSTANCE;
// java.lang.String KEY_ATTEMPTS = {"type":"string","value":"verify_attempts"};
// java.lang.String KEY_FIRST_LAUNCH_MS = {"type":"string","value":"first_launch_ms"};
// java.lang.String KEY_NONCE_CREATED_AT = {"type":"string","value":"nonce_created_at"};
// java.lang.String KEY_OUTAGE_UNTIL = {"type":"string","value":"outage_until"};
// java.lang.String KEY_PENDING_NONCE = {"type":"string","value":"pending_nonce"};
// java.lang.String KEY_VERIFIED_AT = {"type":"string","value":"verified_at"};
// long NONCE_VALID_MS = {"type":"long","value":"600000"};
// java.lang.String PREF_NAME = {"type":"string","value":"wavestream_verify"};

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_40b1bacaef4046f490144eb5d59c9c2e892c93245e4083e08739858dadd195ed)
.method static constructor <clinit>()V
    .registers 1

    new-instance v0, Lcom/lagradost/cloudstream3/VerifyPrefs;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/VerifyPrefs;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/VerifyPrefs;->INSTANCE:Lcom/lagradost/cloudstream3/VerifyPrefs;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=java, evidence=ev_186d93180c4d43a65ad04b1b6ce59ecd6f3981b2214e349ff489529fec7a95f7)
    private VerifyPrefs() {
    }

// Method: cfg(android.content.Context): com.lagradost.cloudstream3.RemoteConfig$Verify (overload=0, repr=java, evidence=ev_468f30f35e00550c58e2087c96eb131caea386f1d223d7eac7ed20de9a0e9d58)
    private final RemoteConfig.Verify cfg(Context ctx) {
        return RemoteConfig.INSTANCE.current(ctx).getVerify();
    }

// Method: generateAndStoreNonce(android.content.Context): java.lang.String (overload=0, repr=java, evidence=ev_e1f9cf72b1a810bf043f7d2a83928a0814ebcd83defe0002787e1198801e2b0f)
    public final String generateAndStoreNonce(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strReplace$default = StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
        prefs(ctx).edit().putString(KEY_PENDING_NONCE, strReplace$default).putLong(KEY_NONCE_CREATED_AT, System.currentTimeMillis()).apply();
        return strReplace$default;
    }

// Method: getAttempts(android.content.Context): int (overload=0, repr=java, evidence=ev_867c55d79c834a79ab1795e7e5f87ae6322534026d348065aeb1b18b7c8d3ddd)
    private final int getAttempts(Context ctx) {
        return prefs(ctx).getInt(KEY_ATTEMPTS, 0);
    }

// Method: grantOutagePass(android.content.Context): boolean (overload=0, repr=java, evidence=ev_28d4850680d016dd78fafed7f640ca840ab219fe4298599af4ef5049a356bbb5)
    public final boolean grantOutagePass(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        long outagePassMs = cfg(ctx).getOutagePassMs();
        if (outagePassMs <= 0) {
            return false;
        }
        prefs(ctx).edit().putLong(KEY_OUTAGE_UNTIL, System.currentTimeMillis() + outagePassMs).apply();
        return true;
    }

// Method: hmacSha256(java.lang.String, java.lang.String): java.lang.String (overload=0, repr=java, evidence=ev_8a48d15fd58d7b2352029908246d551c36ae799d961fffebb0be135af479d976)
    private final String hmacSha256(String key, String data) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        byte[] bytes = key.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
        byte[] bytes2 = data.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        byte[] bArrDoFinal = mac.doFinal(bytes2);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return ArraysKt.joinToString$default(bArrDoFinal, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.lagradost.cloudstream3.VerifyPrefs$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VerifyPrefs.hmacSha256$lambda$0(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

// Method: hmacSha256$lambda$0(byte): java.lang.CharSequence (overload=0, repr=java, evidence=ev_5e6843432dce9d453b3f54a1103c7a83f0524e5793fc9d5452fe760e3821438e)
    static final CharSequence hmacSha256$lambda$0(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

// Method: isVerified(android.content.Context): boolean (overload=0, repr=java, evidence=ev_944d559a107aa6ff27372fc9da04059e1de54600ee967a16bc785744918c57b8)
    public final boolean isVerified(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (notRequired(ctx)) {
            return true;
        }
        SharedPreferences sharedPreferencesPrefs = prefs(ctx);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = sharedPreferencesPrefs.getLong(KEY_FIRST_LAUNCH_MS, 0L);
        if ((j > 0 && jCurrentTimeMillis - j < cfg(ctx).getGraceMs()) || jCurrentTimeMillis < sharedPreferencesPrefs.getLong(KEY_OUTAGE_UNTIL, 0L)) {
            return true;
        }
        long j2 = sharedPreferencesPrefs.getLong(KEY_VERIFIED_AT, 0L);
        if (j2 == 0) {
            return false;
        }
        boolean z = jCurrentTimeMillis - j2 < cfg(ctx).getValidMs();
        if (!z) {
            resetAttempts(ctx);
        }
        return z;
    }

// Method: msUntilNextGate(android.content.Context): long (overload=0, repr=java, evidence=ev_830a6b8919e542590ca135710b19db0150d5c677041775dcdd5a6aaf57eece22)
    public final long msUntilNextGate(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (notRequired(ctx)) {
            return 1800000L;
        }
        SharedPreferences sharedPreferencesPrefs = prefs(ctx);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = sharedPreferencesPrefs.getLong(KEY_FIRST_LAUNCH_MS, 0L);
        if (j > 0) {
            long graceMs = cfg(ctx).getGraceMs() - (jCurrentTimeMillis - j);
            if (graceMs > 0) {
                return graceMs;
            }
        }
        long j2 = sharedPreferencesPrefs.getLong(KEY_OUTAGE_UNTIL, 0L) - jCurrentTimeMillis;
        if (j2 > 0) {
            return j2;
        }
        long j3 = sharedPreferencesPrefs.getLong(KEY_VERIFIED_AT, 0L);
        if (j3 > 0) {
            long validMs = cfg(ctx).getValidMs() - (jCurrentTimeMillis - j3);
            if (validMs > 0) {
                return validMs;
            }
        }
        return 0L;
    }

// Method: notRequired(android.content.Context): boolean (overload=0, repr=java, evidence=ev_2c6593b999d52ee3adbe7320127af37a1567d7a89b4e6aabeadeac43fe6f89fc)
    private final boolean notRequired(Context ctx) {
        RemoteConfig.Verify verifyCfg = cfg(ctx);
        if (verifyCfg.getEnabled()) {
            return verifyCfg.getSkipForAdUsers() && Intrinsics.areEqual(WaveAds.INSTANCE.adGroup(ctx), "a");
        }
        return true;
    }

// Method: prefs(android.content.Context): android.content.SharedPreferences (overload=0, repr=java, evidence=ev_2caff87d8395414ee9e8af224314992607c299b8f76a2487791f42c0e9ed4662)
    private final SharedPreferences prefs(Context ctx) {
        SharedPreferences sharedPreferences = ctx.getSharedPreferences(PREF_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

// Method: recordAttemptAndCheck(android.content.Context): boolean (overload=0, repr=java, evidence=ev_36a8133b9e98c6785d82f48abb567e6fc55320d49c01a808e00f09111f71474c)
    public final boolean recordAttemptAndCheck(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        int attempts = getAttempts(ctx) + 1;
        prefs(ctx).edit().putInt(KEY_ATTEMPTS, attempts).apply();
        return attempts >= cfg(ctx).getRequiredAttempts();
    }

// Method: remainingMs(android.content.Context): long (overload=0, repr=java, evidence=ev_d76cedb279d7a319e8479e474db51a4e1608fc8de52ff057280c0d27cf5058de)
    public final long remainingMs(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return RangesKt.coerceAtLeast(cfg(ctx).getValidMs() - (System.currentTimeMillis() - prefs(ctx).getLong(KEY_VERIFIED_AT, 0L)), 0L);
    }

// Method: reset(android.content.Context): void (overload=0, repr=java, evidence=ev_a748b3fe05fcf9feb0f6eba9cc63a3daa34584f14dc9372a125a916b8b465ed9)
    public final void reset(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        prefs(ctx).edit().remove(KEY_VERIFIED_AT).remove(KEY_OUTAGE_UNTIL).remove(KEY_ATTEMPTS).remove(KEY_PENDING_NONCE).remove(KEY_NONCE_CREATED_AT).apply();
    }

// Method: resetAttempts(android.content.Context): void (overload=0, repr=java, evidence=ev_529d7d2f4b0f13ed882897396e384d3981176f0a705892e380a2a4cd9be1310e)
    private final void resetAttempts(Context ctx) {
        prefs(ctx).edit().putInt(KEY_ATTEMPTS, 0).apply();
    }

// Method: seedFirstLaunch(android.content.Context): void (overload=0, repr=java, evidence=ev_622ccc21ab014a0172ac14268ecf709f3f87437deaf9283d6ea6e263c9aed95b)
    public final void seedFirstLaunch(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        SharedPreferences sharedPreferencesPrefs = prefs(ctx);
        if (sharedPreferencesPrefs.getLong(KEY_FIRST_LAUNCH_MS, 0L) == 0) {
            sharedPreferencesPrefs.edit().putLong(KEY_FIRST_LAUNCH_MS, System.currentTimeMillis()).apply();
        }
    }

// Method: setVerified(android.content.Context): void (overload=0, repr=java, evidence=ev_7f6d775b752afca3bd3c9c98e22663b67940870e87e169228633eb7aa92bfe9b)
    public final void setVerified(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        prefs(ctx).edit().putLong(KEY_VERIFIED_AT, System.currentTimeMillis()).putInt(KEY_ATTEMPTS, 0).apply();
    }

// Method: signingKey(): java.lang.String (overload=0, repr=java, evidence=ev_a8e3bb6db01b319ba30833791759857cf4bce232b9ddbed1ffc37c88855d5f89)
    private final String signingKey() {
        return "&hZ2$crzKY69QQkCiY5SDOVgbN5PN@hVqOB5fjRK";
    }

// Method: validateAndConsumeToken(android.content.Context, java.lang.String): boolean (overload=0, repr=java, evidence=ev_2d4beb5b902dbfc7f5d662982ed38aaf53f876b53359e79cf7883c6480bca35d)
    public final boolean validateAndConsumeToken(Context ctx, String token) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(token, "token");
        SharedPreferences sharedPreferencesPrefs = prefs(ctx);
        String string = sharedPreferencesPrefs.getString(KEY_PENDING_NONCE, null);
        long j = sharedPreferencesPrefs.getLong(KEY_NONCE_CREATED_AT, 0L);
        sharedPreferencesPrefs.edit().remove(KEY_PENDING_NONCE).remove(KEY_NONCE_CREATED_AT).apply();
        String str = string;
        if (str == null || StringsKt.isBlank(str) || StringsKt.isBlank(token) || System.currentTimeMillis() - j > 600000) {
            return false;
        }
        return Intrinsics.areEqual(token, hmacSha256(signingKey(), string));
    }
