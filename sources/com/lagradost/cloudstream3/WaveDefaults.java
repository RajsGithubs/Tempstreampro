// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_409aef6808721cc09c25fea40a178a874d2bc043a7442f902a18b4afb37f677f
// Class: com.lagradost.cloudstream3.WaveDefaults

// --- Fields ---
// java.lang.String APPLIED_PREFIX = {"type":"string","value":"applied_"};
// com.lagradost.cloudstream3.WaveDefaults INSTANCE;
// java.lang.String KEY_REV = {"type":"string","value":"rev"};
// java.lang.String PREFS = {"type":"string","value":"wavestream_defaults"};

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_8ff6f57c144fcce6d84549ee67fcd2fcd50e2b12b8f46a0930865630eb99fe14)
.method static constructor <clinit>()V
    .registers 1

    new-instance v0, Lcom/lagradost/cloudstream3/WaveDefaults;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/WaveDefaults;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/WaveDefaults;->INSTANCE:Lcom/lagradost/cloudstream3/WaveDefaults;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=java, evidence=ev_5f84e9627d16f7aa67cebe95b73cb1eef93c121d81bd0113ff6538053549db7f)
    private WaveDefaults() {
    }

// Method: apply(android.content.Context): void (overload=0, repr=java, evidence=ev_786cc92d722b4fcd1d2c0e20cc12d8c5fc6f5b25193e6674dfb50d9d367bb84d)
    public final void apply(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        RemoteConfig.Config configCurrent = RemoteConfig.INSTANCE.current(ctx);
        if (configCurrent.getDefaults().isEmpty()) {
            return;
        }
        SharedPreferences sharedPreferences = ctx.getSharedPreferences(PREFS, 0);
        if (sharedPreferences.getInt(KEY_REV, -1) == configCurrent.getDefaultsRev()) {
            return;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(ctx);
        Map<String, ?> all = defaultSharedPreferences.getAll();
        SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        for (RemoteConfig.DefaultSetting defaultSetting : configCurrent.getDefaults()) {
            Object obj = all.get(defaultSetting.getKey());
            String string = sharedPreferences.getString(APPLIED_PREFIX + defaultSetting.getKey(), null);
            if (obj == null || Intrinsics.areEqual(obj.toString(), string)) {
                String type = defaultSetting.getType();
                int iHashCode = type.hashCode();
                if (iHashCode == -891985903) {
                    if (type.equals(TypedValues.Custom.S_STRING)) {
                        if (obj == null || (obj instanceof String)) {
                            String key = defaultSetting.getKey();
                            Object value = defaultSetting.getValue();
                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                            editorEdit.putString(key, (String) value);
                        }
                    }
                    editorEdit2.putString(APPLIED_PREFIX + defaultSetting.getKey(), defaultSetting.getValue().toString());
                } else if (iHashCode == 104431) {
                    if (type.equals("int")) {
                        if (obj == null || (obj instanceof Integer)) {
                            String key2 = defaultSetting.getKey();
                            Object value2 = defaultSetting.getValue();
                            Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Int");
                            editorEdit.putInt(key2, ((Integer) value2).intValue());
                        }
                    }
                    editorEdit2.putString(APPLIED_PREFIX + defaultSetting.getKey(), defaultSetting.getValue().toString());
                } else {
                    if (iHashCode == 3029738 && type.equals("bool")) {
                        if (obj == null || (obj instanceof Boolean)) {
                            String key3 = defaultSetting.getKey();
                            Object value3 = defaultSetting.getValue();
                            Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Boolean");
                            editorEdit.putBoolean(key3, ((Boolean) value3).booleanValue());
                        }
                    }
                    editorEdit2.putString(APPLIED_PREFIX + defaultSetting.getKey(), defaultSetting.getValue().toString());
                }
            }
        }
        editorEdit2.putInt(KEY_REV, configCurrent.getDefaultsRev());
        editorEdit.apply();
        editorEdit2.apply();
    }
