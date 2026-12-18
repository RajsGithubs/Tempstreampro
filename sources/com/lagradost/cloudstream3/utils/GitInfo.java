// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_10befc0bb23b63bc7ad1b9e35ee79899ab5bfc0f9a314443138264e616b4c4e9
// Class: com.lagradost.cloudstream3.utils.GitInfo

// --- Fields ---
// com.lagradost.cloudstream3.utils.GitInfo INSTANCE;

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_7cd6eea9c376c8e8d097c166049384afdf98c0103eb4c5171d4c99afc5c14f78)
.method static constructor <clinit>()V
    .registers 1

    new-instance v0, Lcom/lagradost/cloudstream3/utils/GitInfo;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/utils/GitInfo;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/utils/GitInfo;->INSTANCE:Lcom/lagradost/cloudstream3/utils/GitInfo;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=java, evidence=ev_e821546af3221ab1134cb1defb2db037cc6bbd53c0e74fd30bbf6ff46bb63e7f)
    private GitInfo() {
    }

// Method: currentCommitHash(android.content.Context): java.lang.String (overload=0, repr=java, evidence=ev_b6f5031ce9a73e884d946fa75679b1a0a771f009e09869c5f15d2ab8da553f0a)
    public final String currentCommitHash(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            InputStream inputStreamOpen = context.getAssets().open("git-hash.txt");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
            return StringsKt.trim((CharSequence) TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192))).toString();
        } catch (Exception unused) {
            return "";
        }
    }
