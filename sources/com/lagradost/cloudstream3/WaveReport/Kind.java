// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_b8325179180eca1d7214e10a288d92ee3a5f0bc657d9d5b935529b0872f273b0
// Class: com.lagradost.cloudstream3.WaveReport.Kind

// kotlin.enums.EnumEntries $ENTRIES;
// com.lagradost.cloudstream3.WaveReport$Kind[] $VALUES;
// com.lagradost.cloudstream3.WaveReport$Kind HOME;
// com.lagradost.cloudstream3.WaveReport$Kind NO_LINKS;
// com.lagradost.cloudstream3.WaveReport$Kind PLAYER;
// java.lang.String wire;

// Method: $values(): com.lagradost.cloudstream3.WaveReport$Kind[] (overload=0, repr=smali, evidence=ev_ff8382f8f6dfa58ee653840ba214e0f0cff79812ca32b76344133211d7a88a27)
.method private static final synthetic $values()[Lcom/lagradost/cloudstream3/WaveReport$Kind;
    .registers 3

    const/4 v0, 0x3

    new-array v0, v0, [Lcom/lagradost/cloudstream3/WaveReport$Kind;

    sget-object v1, Lcom/lagradost/cloudstream3/WaveReport$Kind;->HOME:Lcom/lagradost/cloudstream3/WaveReport$Kind;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lcom/lagradost/cloudstream3/WaveReport$Kind;->NO_LINKS:Lcom/lagradost/cloudstream3/WaveReport$Kind;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lcom/lagradost/cloudstream3/WaveReport$Kind;->PLAYER:Lcom/lagradost/cloudstream3/WaveReport$Kind;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    return-object v0
.end method

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_00122962f4fb1e4369d5bef5af84ab7ab84033f6dd43bee0b6f37c2e17623a27)
.method static constructor <clinit>()V
    .registers 4

    .line 15
    new-instance v0, Lcom/lagradost/cloudstream3/WaveReport$Kind;

    const/4 v1, 0x0

    const-string v2, "home"

    const-string v3, "HOME"

    invoke-direct {v0, v3, v1, v2}, Lcom/lagradost/cloudstream3/WaveReport$Kind;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/lagradost/cloudstream3/WaveReport$Kind;->HOME:Lcom/lagradost/cloudstream3/WaveReport$Kind;

    new-instance v0, Lcom/lagradost/cloudstream3/WaveReport$Kind;

    const/4 v1, 0x1

    const-string v2, "no_links"

    const-string v3, "NO_LINKS"

    invoke-direct {v0, v3, v1, v2}, Lcom/lagradost/cloudstream3/WaveReport$Kind;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/lagradost/cloudstream3/WaveReport$Kind;->NO_LINKS:Lcom/lagradost/cloudstream3/WaveReport$Kind;

    new-instance v0, Lcom/lagradost/cloudstream3/WaveReport$Kind;

    const/4 v1, 0x2

    const-string v2, "player"

    const-string v3, "PLAYER"

    invoke-direct {v0, v3, v1, v2}, Lcom/lagradost/cloudstream3/WaveReport$Kind;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/lagradost/cloudstream3/WaveReport$Kind;->PLAYER:Lcom/lagradost/cloudstream3/WaveReport$Kind;

    invoke-static {}, Lcom/lagradost/cloudstream3/WaveReport$Kind;->$values()[Lcom/lagradost/cloudstream3/WaveReport$Kind;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/WaveReport$Kind;->$VALUES:[Lcom/lagradost/cloudstream3/WaveReport$Kind;

    check-cast v0, [Ljava/lang/Enum;

    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->enumEntries([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/WaveReport$Kind;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-void
.end method

// Method: <init>(java.lang.String, int, java.lang.String): void (overload=0, repr=java, evidence=ev_8e7f844e7c6423dc957fe153ad7bfe8df3d3ae4abbdce097c2a05a4a868b29c5)
        Kind(String str) {
            this.wire = str;
        }

// Method: getEntries(): kotlin.enums.EnumEntries<com.lagradost.cloudstream3.WaveReport$Kind> (overload=0, repr=java, evidence=ev_5f8968529520d6cb5fb517b36a48503200e0717ef2c231d5e5bfc6c940297a83)
        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }

// Method: getWire(): java.lang.String (overload=0, repr=java, evidence=ev_ab46604bc077eb21bec075155fa5865aa8e30674d9675ab9283a674aa966a382)
        public final String getWire() {
            return this.wire;
        }

// Method: valueOf(java.lang.String): com.lagradost.cloudstream3.WaveReport$Kind (overload=0, repr=smali, evidence=ev_b908be47c8d08778d8e4b7a1413f9b978632e73186ede03b041a2909491cdb0d)
.method public static valueOf(Ljava/lang/String;)Lcom/lagradost/cloudstream3/WaveReport$Kind;
    .registers 2

    const-class v0, Lcom/lagradost/cloudstream3/WaveReport$Kind;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/lagradost/cloudstream3/WaveReport$Kind;

    return-object p0
.end method

// Method: values(): com.lagradost.cloudstream3.WaveReport$Kind[] (overload=0, repr=smali, evidence=ev_6ce67b56735d6a8fb92a448ed087adc88e74807701eee89303c650b4953b82e5)
.method public static values()[Lcom/lagradost/cloudstream3/WaveReport$Kind;
    .registers 1

    sget-object v0, Lcom/lagradost/cloudstream3/WaveReport$Kind;->$VALUES:[Lcom/lagradost/cloudstream3/WaveReport$Kind;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/lagradost/cloudstream3/WaveReport$Kind;

    return-object v0
.end method
