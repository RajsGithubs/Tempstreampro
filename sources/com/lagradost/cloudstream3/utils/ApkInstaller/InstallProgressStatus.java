// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_efed94492ef3f92173cec404a646f23465e96d345b69fe4eba9af714f6c3a39b
// Class: com.lagradost.cloudstream3.utils.ApkInstaller.InstallProgressStatus

// kotlin.enums.EnumEntries $ENTRIES;
// com.lagradost.cloudstream3.utils.ApkInstaller$InstallProgressStatus[] $VALUES;
// com.lagradost.cloudstream3.utils.ApkInstaller$InstallProgressStatus Downloading;
// com.lagradost.cloudstream3.utils.ApkInstaller$InstallProgressStatus Failed;
// com.lagradost.cloudstream3.utils.ApkInstaller$InstallProgressStatus Installing;
// com.lagradost.cloudstream3.utils.ApkInstaller$InstallProgressStatus Preparing;

// Method: $values(): com.lagradost.cloudstream3.utils.ApkInstaller$InstallProgressStatus[] (overload=0, repr=smali, evidence=ev_eb9ef361028be172804b854833487a97e90219c522e3ada71e74f33c05ff141a)
.method private static final synthetic $values()[Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;
    .registers 3

    const/4 v0, 0x4

    new-array v0, v0, [Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    sget-object v1, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;->Preparing:Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;->Downloading:Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;->Installing:Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;->Failed:Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    return-object v0
.end method

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_4e92ea18a36d53eb2e3b91d5192b4c34cf73f020ec1ae8b5e8514ee6468da979)
.method static constructor <clinit>()V
    .registers 3

    .line 52
    new-instance v0, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    const-string v1, "Preparing"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;->Preparing:Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    .line 53
    new-instance v0, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    const-string v1, "Downloading"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;->Downloading:Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    .line 54
    new-instance v0, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    const-string v1, "Installing"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;->Installing:Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    .line 55
    new-instance v0, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    const-string v1, "Failed"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;->Failed:Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    invoke-static {}, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;->$values()[Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;->$VALUES:[Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    check-cast v0, [Ljava/lang/Enum;

    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->enumEntries([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-void
.end method

// Method: <init>(java.lang.String, int): void (overload=0, repr=smali, evidence=ev_8cc09130ee3864ef0f84010b7948bd42d663af9308d1af0976aea0a9092f55c9)
.method private constructor <init>(Ljava/lang/String;I)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 51
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

// Method: getEntries(): kotlin.enums.EnumEntries<com.lagradost.cloudstream3.utils.ApkInstaller$InstallProgressStatus> (overload=0, repr=java, evidence=ev_67ffdf5a005dedb6a89a98e8f9971cefd540c5d5434b4385fd35601e8cbe155d)
        public static EnumEntries<InstallProgressStatus> getEntries() {
            return $ENTRIES;
        }

// Method: valueOf(java.lang.String): com.lagradost.cloudstream3.utils.ApkInstaller$InstallProgressStatus (overload=0, repr=smali, evidence=ev_e356aca09770a1ee5303f48e1a674a8403dcbea16ab765e7b40acfb8223ae0f1)
.method public static valueOf(Ljava/lang/String;)Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;
    .registers 2

    const-class v0, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    return-object p0
.end method

// Method: values(): com.lagradost.cloudstream3.utils.ApkInstaller$InstallProgressStatus[] (overload=0, repr=smali, evidence=ev_aec36fb448336026c8b1bcb2e2ded6d4696010087c32e93278f5a59dedc5b109)
.method public static values()[Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;
    .registers 1

    sget-object v0, Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;->$VALUES:[Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/lagradost/cloudstream3/utils/ApkInstaller$InstallProgressStatus;

    return-object v0
.end method
