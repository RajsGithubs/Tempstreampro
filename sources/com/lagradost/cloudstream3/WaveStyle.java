// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_e7b73a197ef72003f7ea122c8c6ebdb4d870c366628115aaa92739de98a10c4b
// Class: com.lagradost.cloudstream3.WaveStyle

// --- Fields ---
// java.lang.String FLAG = {"type":"string","value":"new_style"};
// com.lagradost.cloudstream3.WaveStyle INSTANCE;
// java.lang.Boolean decided;

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_e4c9dabba0db323696c5aedcd445c6bd0adbccb65c243449dc6f4e390c81363c)
.method static constructor <clinit>()V
    .registers 1

    new-instance v0, Lcom/lagradost/cloudstream3/WaveStyle;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/WaveStyle;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/WaveStyle;->INSTANCE:Lcom/lagradost/cloudstream3/WaveStyle;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=java, evidence=ev_cdee2fd3f584684c391514e7322d0bda5b2f3c8aaf3f5d2d77dee55c1763f161)
    private WaveStyle() {
    }

// Method: defaultAccent(android.content.Context): java.lang.String (overload=0, repr=java, evidence=ev_cef27c321e4e97c4146c1692a6d2eb62fd54bdffe1591f2dd4ef8667b0f96a1f)
    public final String defaultAccent(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return isEnabled(ctx) ? "White" : "Normal";
    }

// Method: defaultTheme(android.content.Context): java.lang.String (overload=0, repr=java, evidence=ev_922ce21837f11b3d1016148779ee36d691b6c0c2b77e4b9b376331084654e82d)
    public final String defaultTheme(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return isEnabled(ctx) ? "Amoled" : "AmoledLight";
    }

// Method: isEnabled(android.content.Context): boolean (overload=0, repr=java, evidence=ev_8850bd10377f5ede9a285ba696e5b3c78e6c1fd2bd5f8e4f3152e54d4f15ff30)
    public final boolean isEnabled(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Boolean bool = decided;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zFlag = RemoteConfig.INSTANCE.current(ctx).flag(FLAG, true);
        decided = Boolean.valueOf(zFlag);
        return zFlag;
    }

// Method: styleNav(com.google.android.material.navigation.NavigationBarView): void (overload=0, repr=java, evidence=ev_c728ddcf4a17299193fdc3ad59187fee99cfff734b6518b1454825cf4f4719d5)
    public final void styleNav(NavigationBarView nav) {
        Intrinsics.checkNotNullParameter(nav, "nav");
        Context context = nav.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (isEnabled(context)) {
            ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{android.R.attr.state_checked}, new int[0]}, new int[]{-1, Color.rgb(125, 125, 125)});
            nav.setItemIconTintList(colorStateList);
            nav.setItemTextColor(colorStateList);
            nav.setItemActiveIndicatorEnabled(false);
            nav.setLabelVisibilityMode(1);
            nav.setBackgroundColor(-16777216);
        }
    }
