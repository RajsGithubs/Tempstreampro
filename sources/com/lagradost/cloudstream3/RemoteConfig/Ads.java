// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_142f7bdd5598cc50b38b65df3ef28d6b78eb4bbf711d9a7a4df1cbd792fa38fa
// Class: com.lagradost.cloudstream3.RemoteConfig.Ads

// --- Fields ---
// boolean admavenEnabled;
// int admavenEvery;
// int admavenMaxPerDay;
// java.lang.String baseUrl;
// com.lagradost.cloudstream3.RemoteConfig$AdPlacement beforePlay;
// java.lang.String buttonText;
// java.util.List<com.lagradost.cloudstream3.RemoteConfig$AdCode> codes;
// java.util.List<java.lang.String> directLinks;
// boolean enabled;
// long exitMinWatchMs;
// int maxPerDay;
// long minGapMs;
// long newUserMs;
// boolean phoneOnly;
// com.lagradost.cloudstream3.RemoteConfig$AdPlacement playerExit;
// int popCloseSeconds;
// boolean popInApp;
// int rolloutPercent;
// int skipSeconds;
// java.lang.String title;

// Method: <init>(boolean, boolean, long, int, int, java.lang.String, java.lang.String, java.lang.String, java.util.List<com.lagradost.cloudstream3.RemoteConfig$AdCode>, com.lagradost.cloudstream3.RemoteConfig$AdPlacement, com.lagradost.cloudstream3.RemoteConfig$AdPlacement, boolean, int, int, int, long, long, boolean, int, java.util.List<java.lang.String>): void (overload=0, repr=java, evidence=ev_95e94b9941f233efcd765428396df8f00112fbe95e00f0134523ee97d616b773)
        public Ads(boolean z, boolean z2, long j, int i, int i2, String baseUrl, String title, String buttonText, List<AdCode> codes, AdPlacement beforePlay, AdPlacement playerExit, boolean z3, int i3, int i4, int i5, long j2, long j3, boolean z4, int i6, List<String> directLinks) {
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(codes, "codes");
            Intrinsics.checkNotNullParameter(beforePlay, "beforePlay");
            Intrinsics.checkNotNullParameter(playerExit, "playerExit");
            Intrinsics.checkNotNullParameter(directLinks, "directLinks");
            this.enabled = z;
            this.phoneOnly = z2;
            this.minGapMs = j;
            this.maxPerDay = i;
            this.skipSeconds = i2;
            this.baseUrl = baseUrl;
            this.title = title;
            this.buttonText = buttonText;
            this.codes = codes;
            this.beforePlay = beforePlay;
            this.playerExit = playerExit;
            this.admavenEnabled = z3;
            this.admavenEvery = i3;
            this.admavenMaxPerDay = i4;
            this.rolloutPercent = i5;
            this.newUserMs = j2;
            this.exitMinWatchMs = j3;
            this.popInApp = z4;
            this.popCloseSeconds = i6;
            this.directLinks = directLinks;
        }

// Method: component1(): boolean (overload=0, repr=java, evidence=ev_894d91b043acab06271b2641f6403b1084c57772e61f5f339f7230118e2f82b0)
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

// Method: component10(): com.lagradost.cloudstream3.RemoteConfig$AdPlacement (overload=0, repr=java, evidence=ev_f34675735d2a437be2ed2bba110af2b10fd4142cdc2854f72a2d7b34568cf822)
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final AdPlacement getBeforePlay() {
            return this.beforePlay;
        }

// Method: component11(): com.lagradost.cloudstream3.RemoteConfig$AdPlacement (overload=0, repr=java, evidence=ev_fdb6cfabd58730d65440a80bbca92d0077b5bb313415035c30b70df18e7b8da7)
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final AdPlacement getPlayerExit() {
            return this.playerExit;
        }

// Method: component12(): boolean (overload=0, repr=java, evidence=ev_800350a06c5b0f10dfe91f92c93634f6790e1d06f8cfc6b11d5d158525ca7312)
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final boolean getAdmavenEnabled() {
            return this.admavenEnabled;
        }

// Method: component13(): int (overload=0, repr=java, evidence=ev_32bb8c94cc543f6dee58cd3dbd5eae66ce2fe2b58177fb7562bc4133798f8950)
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final int getAdmavenEvery() {
            return this.admavenEvery;
        }

// Method: component14(): int (overload=0, repr=java, evidence=ev_1eb55fadd5cc1a8ff7dd0b2e6fcf4aa445a835e52f9f62a831917f846eab1095)
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final int getAdmavenMaxPerDay() {
            return this.admavenMaxPerDay;
        }

// Method: component15(): int (overload=0, repr=java, evidence=ev_07baaba1691c040f4bce4956beb804568477cd87d3fcce22e1463fdc01ace5f5)
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final int getRolloutPercent() {
            return this.rolloutPercent;
        }

// Method: component16(): long (overload=0, repr=java, evidence=ev_eb73652e648e60cf2dce430386292b8d62c7055f41d72af8dfebdd00ade6226f)
        /* JADX INFO: renamed from: component16, reason: from getter */
        public final long getNewUserMs() {
            return this.newUserMs;
        }

// Method: component17(): long (overload=0, repr=java, evidence=ev_3562b7b87e4f506279bd17d0ccaf41b4bd14fc443de7807156e62ad351e3c655)
        /* JADX INFO: renamed from: component17, reason: from getter */
        public final long getExitMinWatchMs() {
            return this.exitMinWatchMs;
        }

// Method: component18(): boolean (overload=0, repr=java, evidence=ev_d18730fc30e9d64d0e05df458fb3e7e62e44f0efebdd3e8fbff692b8163285aa)
        /* JADX INFO: renamed from: component18, reason: from getter */
        public final boolean getPopInApp() {
            return this.popInApp;
        }

// Method: component19(): int (overload=0, repr=java, evidence=ev_4539c67e2b2904bdd879b6a35dd02847e2b2d47f574e6d4a8dfb77626921d1fc)
        /* JADX INFO: renamed from: component19, reason: from getter */
        public final int getPopCloseSeconds() {
            return this.popCloseSeconds;
        }

// Method: component2(): boolean (overload=0, repr=java, evidence=ev_3b119c0c418117a61a84c519cea939721b5cdb080b708793d66154ce2cebb3c8)
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getPhoneOnly() {
            return this.phoneOnly;
        }

// Method: component20(): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_6f15d08e01912a59ceb6432b0d2492911d996723f41f195dd626f28c8f078079)
        public final List<String> component20() {
            return this.directLinks;
        }

// Method: component3(): long (overload=0, repr=java, evidence=ev_5699d383e356cced36cad9a8d9809b9dd64827f94733262357e6e8725a901846)
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getMinGapMs() {
            return this.minGapMs;
        }

// Method: component4(): int (overload=0, repr=java, evidence=ev_8588cca996347120f458bcdb79d35de605617c83c9deb144e182742172fa4924)
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getMaxPerDay() {
            return this.maxPerDay;
        }

// Method: component5(): int (overload=0, repr=java, evidence=ev_b0a92100277c6423bbfdf52ab90537385f2a1f06951135cca2665e20a59e4c03)
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getSkipSeconds() {
            return this.skipSeconds;
        }

// Method: component6(): java.lang.String (overload=0, repr=java, evidence=ev_7d05c9ab79d4fb4bde6b782e4d99078f988f69dc3be999f978f55e39fe94661c)
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getBaseUrl() {
            return this.baseUrl;
        }

// Method: component7(): java.lang.String (overload=0, repr=java, evidence=ev_9a1330a21c44ae674c880b072b6cbf67e4313dc1bc20ee8e6f4ed36f33514372)
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

// Method: component8(): java.lang.String (overload=0, repr=java, evidence=ev_cd7c9a5f086ef30662147d15a001d296579bb4589f18699c9dae87c590346c45)
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getButtonText() {
            return this.buttonText;
        }

// Method: component9(): java.util.List<com.lagradost.cloudstream3.RemoteConfig$AdCode> (overload=0, repr=java, evidence=ev_580d745ed0140f0d7d6103bbdc8451a56b0f16368cf2e89411852a48e816bd10)
        public final List<AdCode> component9() {
            return this.codes;
        }

// Method: copy(boolean, boolean, long, int, int, java.lang.String, java.lang.String, java.lang.String, java.util.List<com.lagradost.cloudstream3.RemoteConfig$AdCode>, com.lagradost.cloudstream3.RemoteConfig$AdPlacement, com.lagradost.cloudstream3.RemoteConfig$AdPlacement, boolean, int, int, int, long, long, boolean, int, java.util.List<java.lang.String>): com.lagradost.cloudstream3.RemoteConfig$Ads (overload=0, repr=java, evidence=ev_421b9d1a5558595e126ae328757d6201af0fb19dcb0cd720cf733aec19d90fdf)
        public final Ads copy(boolean enabled, boolean phoneOnly, long minGapMs, int maxPerDay, int skipSeconds, String baseUrl, String title, String buttonText, List<AdCode> codes, AdPlacement beforePlay, AdPlacement playerExit, boolean admavenEnabled, int admavenEvery, int admavenMaxPerDay, int rolloutPercent, long newUserMs, long exitMinWatchMs, boolean popInApp, int popCloseSeconds, List<String> directLinks) {
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(codes, "codes");
            Intrinsics.checkNotNullParameter(beforePlay, "beforePlay");
            Intrinsics.checkNotNullParameter(playerExit, "playerExit");
            Intrinsics.checkNotNullParameter(directLinks, "directLinks");
            return new Ads(enabled, phoneOnly, minGapMs, maxPerDay, skipSeconds, baseUrl, title, buttonText, codes, beforePlay, playerExit, admavenEnabled, admavenEvery, admavenMaxPerDay, rolloutPercent, newUserMs, exitMinWatchMs, popInApp, popCloseSeconds, directLinks);
        }

// Method: copy$default(com.lagradost.cloudstream3.RemoteConfig$Ads, boolean, boolean, long, int, int, java.lang.String, java.lang.String, java.lang.String, java.util.List, com.lagradost.cloudstream3.RemoteConfig$AdPlacement, com.lagradost.cloudstream3.RemoteConfig$AdPlacement, boolean, int, int, int, long, long, boolean, int, java.util.List, int, java.lang.Object): com.lagradost.cloudstream3.RemoteConfig$Ads (overload=0, repr=java, evidence=ev_0de7a355b8b7561634ddb8a95f7f1128341effc9ae2285646f4e01f938753ba8)
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Ads copy$default(Ads ads, boolean z, boolean z2, long j, int i, int i2, String str, String str2, String str3, List list, AdPlacement adPlacement, AdPlacement adPlacement2, boolean z3, int i3, int i4, int i5, long j2, long j3, boolean z4, int i6, List list2, int i7, Object obj) {
            List list3;
            boolean z5;
            boolean z6 = (i7 & 1) != 0 ? ads.enabled : z;
            boolean z7 = (i7 & 2) != 0 ? ads.phoneOnly : z2;
            long j4 = (i7 & 4) != 0 ? ads.minGapMs : j;
            int i8 = (i7 & 8) != 0 ? ads.maxPerDay : i;
            int i9 = (i7 & 16) != 0 ? ads.skipSeconds : i2;
            String str4 = (i7 & 32) != 0 ? ads.baseUrl : str;
            String str5 = (i7 & 64) != 0 ? ads.title : str2;
            String str6 = (i7 & 128) != 0 ? ads.buttonText : str3;
            List list4 = (i7 & 256) != 0 ? ads.codes : list;
            AdPlacement adPlacement3 = (i7 & 512) != 0 ? ads.beforePlay : adPlacement;
            AdPlacement adPlacement4 = (i7 & 1024) != 0 ? ads.playerExit : adPlacement2;
            boolean z8 = (i7 & 2048) != 0 ? ads.admavenEnabled : z3;
            int i10 = (i7 & 4096) != 0 ? ads.admavenEvery : i3;
            boolean z9 = z6;
            int i11 = (i7 & 8192) != 0 ? ads.admavenMaxPerDay : i4;
            int i12 = (i7 & 16384) != 0 ? ads.rolloutPercent : i5;
            long j5 = (i7 & 32768) != 0 ? ads.newUserMs : j2;
            long j6 = (i7 & 65536) != 0 ? ads.exitMinWatchMs : j3;
            boolean z10 = (i7 & 131072) != 0 ? ads.popInApp : z4;
            int i13 = (i7 & 262144) != 0 ? ads.popCloseSeconds : i6;
            if ((i7 & 524288) != 0) {
                z5 = z10;
                list3 = ads.directLinks;
            } else {
                list3 = list2;
                z5 = z10;
            }
            return ads.copy(z9, z7, j4, i8, i9, str4, str5, str6, list4, adPlacement3, adPlacement4, z8, i10, i11, i12, j5, j6, z5, i13, list3);
        }

// Method: equals(java.lang.Object): boolean (overload=0, repr=java, evidence=ev_dc10773a781a82ebffbdd5db4e0fe5d41b893546549cc966bc71150750597dd2)
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Ads)) {
                return false;
            }
            Ads ads = (Ads) other;
            return this.enabled == ads.enabled && this.phoneOnly == ads.phoneOnly && this.minGapMs == ads.minGapMs && this.maxPerDay == ads.maxPerDay && this.skipSeconds == ads.skipSeconds && Intrinsics.areEqual(this.baseUrl, ads.baseUrl) && Intrinsics.areEqual(this.title, ads.title) && Intrinsics.areEqual(this.buttonText, ads.buttonText) && Intrinsics.areEqual(this.codes, ads.codes) && Intrinsics.areEqual(this.beforePlay, ads.beforePlay) && Intrinsics.areEqual(this.playerExit, ads.playerExit) && this.admavenEnabled == ads.admavenEnabled && this.admavenEvery == ads.admavenEvery && this.admavenMaxPerDay == ads.admavenMaxPerDay && this.rolloutPercent == ads.rolloutPercent && this.newUserMs == ads.newUserMs && this.exitMinWatchMs == ads.exitMinWatchMs && this.popInApp == ads.popInApp && this.popCloseSeconds == ads.popCloseSeconds && Intrinsics.areEqual(this.directLinks, ads.directLinks);
        }

// Method: getAdmavenEnabled(): boolean (overload=0, repr=java, evidence=ev_9d4f936d8d4cbf5d5027ce52e9370dec6ddc47958c7b3ef36bf10a262b76bc9b)
        public final boolean getAdmavenEnabled() {
            return this.admavenEnabled;
        }

// Method: getAdmavenEvery(): int (overload=0, repr=java, evidence=ev_e462584e42b248e81aab47594b356f7ea543f345b4e0b6d32480f5fad697c7b3)
        public final int getAdmavenEvery() {
            return this.admavenEvery;
        }

// Method: getAdmavenMaxPerDay(): int (overload=0, repr=java, evidence=ev_7b449ead04e0886b0a7d88bc120e21ef418f90a4a2bff971d55debb425c450ca)
        public final int getAdmavenMaxPerDay() {
            return this.admavenMaxPerDay;
        }

// Method: getBaseUrl(): java.lang.String (overload=0, repr=java, evidence=ev_4356b7cdf9a88280459e2d76f12a676f59618e1a39c9640a2dc3358c37254466)
        public final String getBaseUrl() {
            return this.baseUrl;
        }

// Method: getBeforePlay(): com.lagradost.cloudstream3.RemoteConfig$AdPlacement (overload=0, repr=java, evidence=ev_5ced7cc27e949d95a12da926dd3b97cf8d537a3fd71474baa27417780a746b4e)
        public final AdPlacement getBeforePlay() {
            return this.beforePlay;
        }

// Method: getButtonText(): java.lang.String (overload=0, repr=java, evidence=ev_b6037f7aa8143803f4fa2752b726d2f320478a1d98dea83f34ff015a85bd2f54)
        public final String getButtonText() {
            return this.buttonText;
        }

// Method: getCodes(): java.util.List<com.lagradost.cloudstream3.RemoteConfig$AdCode> (overload=0, repr=java, evidence=ev_b97873f454d6f567b7466ddf2fc5c2f3b2c17f948ede051f60f9f60965386495)
        public final List<AdCode> getCodes() {
            return this.codes;
        }

// Method: getDirectLinks(): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_10eaad9e4c957764027f22ccda0b9b8a1975ba16335cf0713f087dd8bba84020)
        public final List<String> getDirectLinks() {
            return this.directLinks;
        }

// Method: getEnabled(): boolean (overload=0, repr=java, evidence=ev_5a646f8e54fa256462ccd297738ba9b3e1942d1f8af3aad7a0501665afec17c0)
        public final boolean getEnabled() {
            return this.enabled;
        }

// Method: getExitMinWatchMs(): long (overload=0, repr=java, evidence=ev_327e1bea3ed87299a8c45a736251c71e553a1c5f406583af34a3e917563bdcfb)
        public final long getExitMinWatchMs() {
            return this.exitMinWatchMs;
        }

// Method: getMaxPerDay(): int (overload=0, repr=java, evidence=ev_b15f380178f784902c6fb678f6d5532fcd16b8f809498fa87d35a748b911629a)
        public final int getMaxPerDay() {
            return this.maxPerDay;
        }

// Method: getMinGapMs(): long (overload=0, repr=java, evidence=ev_4f19138f132b03a0b09092fa9e9847f93e62458d988b533c543aae43402ef19b)
        public final long getMinGapMs() {
            return this.minGapMs;
        }

// Method: getNewUserMs(): long (overload=0, repr=java, evidence=ev_6fd6c89161826dd850e758a31e342c15d8a9dcbaa4cc83a3a51da9728f547424)
        public final long getNewUserMs() {
            return this.newUserMs;
        }

// Method: getPhoneOnly(): boolean (overload=0, repr=java, evidence=ev_e0351f95993522dbe01f2791e1c8895a540755a1c2e27534e032c747bcbf20b6)
        public final boolean getPhoneOnly() {
            return this.phoneOnly;
        }

// Method: getPlayerExit(): com.lagradost.cloudstream3.RemoteConfig$AdPlacement (overload=0, repr=java, evidence=ev_4c993820aa81a3df276e628464f680efff3c55e1e9cb9fbd791036b24d953d56)
        public final AdPlacement getPlayerExit() {
            return this.playerExit;
        }

// Method: getPopCloseSeconds(): int (overload=0, repr=java, evidence=ev_2c4efac171d855a3868e45a4296c6707d22cc697481c91da0d03f54dfbe6718f)
        public final int getPopCloseSeconds() {
            return this.popCloseSeconds;
        }

// Method: getPopInApp(): boolean (overload=0, repr=java, evidence=ev_545ee416654174ea0fedda25b20a2e7ab2062f84f12b425c045a26bc8eb1a423)
        public final boolean getPopInApp() {
            return this.popInApp;
        }

// Method: getRolloutPercent(): int (overload=0, repr=java, evidence=ev_744dbf6ea965d3bf30d3b3cad9966837d1d8a7d5c5f9a959cdb54839f62bc970)
        public final int getRolloutPercent() {
            return this.rolloutPercent;
        }

// Method: getSkipSeconds(): int (overload=0, repr=java, evidence=ev_e5bc9ba07c3eec77328f5b7c89d1f1eb8043e0442b2f8ab84d64e6fffc959d09)
        public final int getSkipSeconds() {
            return this.skipSeconds;
        }

// Method: getTitle(): java.lang.String (overload=0, repr=java, evidence=ev_5f07726a4aaf01cfca8c039c7cc96744b002a1308ba070975dcea184e0c33010)
        public final String getTitle() {
            return this.title;
        }

// Method: hashCode(): int (overload=0, repr=java, evidence=ev_ce3f032d201e8c07f37aae3ec3b9fa4072a8783dba31b2c3ced6ecd09d02080a)
        public int hashCode() {
            return (((((((((((((((((((((((((((((((((((((NextAiring$$ExternalSyntheticBackport0.m(this.enabled) * 31) + NextAiring$$ExternalSyntheticBackport0.m(this.phoneOnly)) * 31) + NextAiring$$ExternalSyntheticBackport0.m(this.minGapMs)) * 31) + this.maxPerDay) * 31) + this.skipSeconds) * 31) + this.baseUrl.hashCode()) * 31) + this.title.hashCode()) * 31) + this.buttonText.hashCode()) * 31) + this.codes.hashCode()) * 31) + this.beforePlay.hashCode()) * 31) + this.playerExit.hashCode()) * 31) + NextAiring$$ExternalSyntheticBackport0.m(this.admavenEnabled)) * 31) + this.admavenEvery) * 31) + this.admavenMaxPerDay) * 31) + this.rolloutPercent) * 31) + NextAiring$$ExternalSyntheticBackport0.m(this.newUserMs)) * 31) + NextAiring$$ExternalSyntheticBackport0.m(this.exitMinWatchMs)) * 31) + NextAiring$$ExternalSyntheticBackport0.m(this.popInApp)) * 31) + this.popCloseSeconds) * 31) + this.directLinks.hashCode();
        }

// Method: toString(): java.lang.String (overload=0, repr=java, evidence=ev_c8692be0ac86883f841de95e617b962e1fa1250c14b1029ebda0eece8c27b20a)
        public String toString() {
            return "Ads(enabled=" + this.enabled + ", phoneOnly=" + this.phoneOnly + ", minGapMs=" + this.minGapMs + ", maxPerDay=" + this.maxPerDay + ", skipSeconds=" + this.skipSeconds + ", baseUrl=" + this.baseUrl + ", title=" + this.title + ", buttonText=" + this.buttonText + ", codes=" + this.codes + ", beforePlay=" + this.beforePlay + ", playerExit=" + this.playerExit + ", admavenEnabled=" + this.admavenEnabled + ", admavenEvery=" + this.admavenEvery + ", admavenMaxPerDay=" + this.admavenMaxPerDay + ", rolloutPercent=" + this.rolloutPercent + ", newUserMs=" + this.newUserMs + ", exitMinWatchMs=" + this.exitMinWatchMs + ", popInApp=" + this.popInApp + ", popCloseSeconds=" + this.popCloseSeconds + ", directLinks=" + this.directLinks + ')';
        }
