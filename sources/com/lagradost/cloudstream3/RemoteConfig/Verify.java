// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_9ff731edb456c175dd66946f2f13bad95e5983b246a642595dd9c6e354ced3d3
// Class: com.lagradost.cloudstream3.RemoteConfig.Verify

// --- Fields ---
// boolean enabled;
// int gameMinScore;
// int gameMinTaps;
// boolean gameRequireResult;
// int gameSeconds;
// java.lang.String gameUrl;
// long graceMs;
// java.lang.String mode;
// java.lang.String openIn;
// long outagePassMs;
// int requiredAttempts;
// boolean skipForAdUsers;
// java.lang.String url;
// java.util.List<java.lang.String> urls;
// long validMs;

// Method: <init>(boolean, java.lang.String, java.util.List<java.lang.String>, long, long, long, int, java.lang.String, java.lang.String, java.lang.String, int, int, boolean, int, boolean): void (overload=0, repr=java, evidence=ev_30d9a6637d2eb3e275c5fd6d8bcb219789baadc16c5511af21d52fcffc5a91c9)
        public Verify(boolean z, String url, List<String> urls, long j, long j2, long j3, int i, String mode, String openIn, String str, int i2, int i3, boolean z2, int i4, boolean z3) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(urls, "urls");
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(openIn, "openIn");
            this.enabled = z;
            this.url = url;
            this.urls = urls;
            this.outagePassMs = j;
            this.validMs = j2;
            this.graceMs = j3;
            this.requiredAttempts = i;
            this.mode = mode;
            this.openIn = openIn;
            this.gameUrl = str;
            this.gameSeconds = i2;
            this.gameMinTaps = i3;
            this.gameRequireResult = z2;
            this.gameMinScore = i4;
            this.skipForAdUsers = z3;
        }

// Method: component1(): boolean (overload=0, repr=java, evidence=ev_df31de5d7669bc595c53fc11819ce7594b2890d27858eb9873829a22b829beff)
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

// Method: component10(): java.lang.String (overload=0, repr=java, evidence=ev_b3266db2d1330741f086279a7f9528228b878d21d4ecbe881595dcd32bce8046)
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getGameUrl() {
            return this.gameUrl;
        }

// Method: component11(): int (overload=0, repr=java, evidence=ev_08b35371215e0447c3df065a8a15b00f13215a6ac8c0dfa753994b0415db2896)
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final int getGameSeconds() {
            return this.gameSeconds;
        }

// Method: component12(): int (overload=0, repr=java, evidence=ev_a3e2962ec20d447c272687dac527141ca4f3ace0abde2280f9f3a6000c7391d1)
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final int getGameMinTaps() {
            return this.gameMinTaps;
        }

// Method: component13(): boolean (overload=0, repr=java, evidence=ev_b75c74752125dc6b6fba95d81f47d8718c219f330b2b1426bfad1ffa8562b169)
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final boolean getGameRequireResult() {
            return this.gameRequireResult;
        }

// Method: component14(): int (overload=0, repr=java, evidence=ev_5e3ebc19c98d6323dc86f433ec5d60de0102d76f9acb542dab5668cef76993ab)
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final int getGameMinScore() {
            return this.gameMinScore;
        }

// Method: component15(): boolean (overload=0, repr=java, evidence=ev_8321e7a78f6fe7f30e7e52136648749d0f7d5fcfbde1d725e8e9aa4ccce3451e)
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final boolean getSkipForAdUsers() {
            return this.skipForAdUsers;
        }

// Method: component2(): java.lang.String (overload=0, repr=java, evidence=ev_c36286437f6f7ca92e72bb46f74833a7735e8e3f493d0ae919719427ca43ddec)
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

// Method: component3(): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_392b24ce308be897933f81bcef1d87c1e9a6016fb97a97cb43c64104be11fdfc)
        public final List<String> component3() {
            return this.urls;
        }

// Method: component4(): long (overload=0, repr=java, evidence=ev_a17414e2b6ed615b59d4adc88ef86dab9c2910cbfac517f8e1a79db7b27ce3b1)
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getOutagePassMs() {
            return this.outagePassMs;
        }

// Method: component5(): long (overload=0, repr=java, evidence=ev_40048adda13cc65fc97d248b14ea80b644c83b27c8db76fe98ea11f8273084ef)
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getValidMs() {
            return this.validMs;
        }

// Method: component6(): long (overload=0, repr=java, evidence=ev_23b45eba8f4dfdc438b122ba947b7d8e336e0fec74855616ca356192b50f9672)
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getGraceMs() {
            return this.graceMs;
        }

// Method: component7(): int (overload=0, repr=java, evidence=ev_1977bd0fbd992bc71350531b6b3f3f49e563339be03fc68fe55c0e0e0e1832ae)
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getRequiredAttempts() {
            return this.requiredAttempts;
        }

// Method: component8(): java.lang.String (overload=0, repr=java, evidence=ev_44f6a77c8f09f5b3af7032e09b5f7c479c319b80aadc62b930b89d143b84ea11)
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getMode() {
            return this.mode;
        }

// Method: component9(): java.lang.String (overload=0, repr=java, evidence=ev_f848bd96d9bbe2fcc81376310f54c10fdd5b1773828bb4179728ed2cc9f9afce)
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getOpenIn() {
            return this.openIn;
        }

// Method: copy(boolean, java.lang.String, java.util.List<java.lang.String>, long, long, long, int, java.lang.String, java.lang.String, java.lang.String, int, int, boolean, int, boolean): com.lagradost.cloudstream3.RemoteConfig$Verify (overload=0, repr=java, evidence=ev_769ee9bed2f96d7b07eade9d946d204b6f7d1a0900aa647810956cb506596266)
        public final Verify copy(boolean enabled, String url, List<String> urls, long outagePassMs, long validMs, long graceMs, int requiredAttempts, String mode, String openIn, String gameUrl, int gameSeconds, int gameMinTaps, boolean gameRequireResult, int gameMinScore, boolean skipForAdUsers) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(urls, "urls");
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(openIn, "openIn");
            return new Verify(enabled, url, urls, outagePassMs, validMs, graceMs, requiredAttempts, mode, openIn, gameUrl, gameSeconds, gameMinTaps, gameRequireResult, gameMinScore, skipForAdUsers);
        }

// Method: copy$default(com.lagradost.cloudstream3.RemoteConfig$Verify, boolean, java.lang.String, java.util.List, long, long, long, int, java.lang.String, java.lang.String, java.lang.String, int, int, boolean, int, boolean, int, java.lang.Object): com.lagradost.cloudstream3.RemoteConfig$Verify (overload=0, repr=java, evidence=ev_349193d3d8867fd2c0b9d65691e2a5be6d11456a397da7cd9e7fe29593058a8a)
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Verify copy$default(Verify verify, boolean z, String str, List list, long j, long j2, long j3, int i, String str2, String str3, String str4, int i2, int i3, boolean z2, int i4, boolean z3, int i5, Object obj) {
            boolean z4 = (i5 & 1) != 0 ? verify.enabled : z;
            return verify.copy(z4, (i5 & 2) != 0 ? verify.url : str, (i5 & 4) != 0 ? verify.urls : list, (i5 & 8) != 0 ? verify.outagePassMs : j, (i5 & 16) != 0 ? verify.validMs : j2, (i5 & 32) != 0 ? verify.graceMs : j3, (i5 & 64) != 0 ? verify.requiredAttempts : i, (i5 & 128) != 0 ? verify.mode : str2, (i5 & 256) != 0 ? verify.openIn : str3, (i5 & 512) != 0 ? verify.gameUrl : str4, (i5 & 1024) != 0 ? verify.gameSeconds : i2, (i5 & 2048) != 0 ? verify.gameMinTaps : i3, (i5 & 4096) != 0 ? verify.gameRequireResult : z2, (i5 & 8192) != 0 ? verify.gameMinScore : i4, (i5 & 16384) != 0 ? verify.skipForAdUsers : z3);
        }

// Method: equals(java.lang.Object): boolean (overload=0, repr=java, evidence=ev_1e5e45c540f220e8e9afb36b72d0b0f297fd4ebd92008f31faadcabaf146dfcd)
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Verify)) {
                return false;
            }
            Verify verify = (Verify) other;
            return this.enabled == verify.enabled && Intrinsics.areEqual(this.url, verify.url) && Intrinsics.areEqual(this.urls, verify.urls) && this.outagePassMs == verify.outagePassMs && this.validMs == verify.validMs && this.graceMs == verify.graceMs && this.requiredAttempts == verify.requiredAttempts && Intrinsics.areEqual(this.mode, verify.mode) && Intrinsics.areEqual(this.openIn, verify.openIn) && Intrinsics.areEqual(this.gameUrl, verify.gameUrl) && this.gameSeconds == verify.gameSeconds && this.gameMinTaps == verify.gameMinTaps && this.gameRequireResult == verify.gameRequireResult && this.gameMinScore == verify.gameMinScore && this.skipForAdUsers == verify.skipForAdUsers;
        }

// Method: getEnabled(): boolean (overload=0, repr=java, evidence=ev_93732633fe9e16256d1e85aff7717ef249e14696fed490b58e4894c52b932ac0)
        public final boolean getEnabled() {
            return this.enabled;
        }

// Method: getGameMinScore(): int (overload=0, repr=java, evidence=ev_6752952d9435e19ab7d621a6712776b4135f842ef8fc9adbdcff39ee53179a03)
        public final int getGameMinScore() {
            return this.gameMinScore;
        }

// Method: getGameMinTaps(): int (overload=0, repr=java, evidence=ev_6b973c19492aff4ef3df2ec609f6c72ba253682f97a0e2411d8d282f2bcc0088)
        public final int getGameMinTaps() {
            return this.gameMinTaps;
        }

// Method: getGameRequireResult(): boolean (overload=0, repr=java, evidence=ev_fee4a1942ee9a1dc749cf9234f7b68b8f3e7ee2ef1c2bcb92db79874501395d6)
        public final boolean getGameRequireResult() {
            return this.gameRequireResult;
        }

// Method: getGameSeconds(): int (overload=0, repr=java, evidence=ev_9631d7e9fda6387a06fd9124f085c81b274043f2f13ed74d0e4997b64d715bb8)
        public final int getGameSeconds() {
            return this.gameSeconds;
        }

// Method: getGameUrl(): java.lang.String (overload=0, repr=java, evidence=ev_6ca365c69a8566324241a777b22640b82010392bfd058522bb881f7fb7036e47)
        public final String getGameUrl() {
            return this.gameUrl;
        }

// Method: getGraceMs(): long (overload=0, repr=java, evidence=ev_c04facdbad598a353a0d7b67e41abe302c8ec3df679e4f7427bc515712153eaf)
        public final long getGraceMs() {
            return this.graceMs;
        }

// Method: getInApp(): boolean (overload=0, repr=java, evidence=ev_58e133acf91327e01e9a13b5fa62a93d4fe76ec393586f1d23b339aba7f5b563)
        public final boolean getInApp() {
            return Intrinsics.areEqual(this.openIn, "inapp");
        }

// Method: getMode(): java.lang.String (overload=0, repr=java, evidence=ev_c30931a449d80d57ae6dd34aacd7d96f60a5e4dbcf0fd4ca6bca52ab21b2ed57)
        public final String getMode() {
            return this.mode;
        }

// Method: getOpenIn(): java.lang.String (overload=0, repr=java, evidence=ev_fbdc52ff13fefa2bbba899729a20c0cbc0b65d3f5f2a54891bbb892ebf3f98a3)
        public final String getOpenIn() {
            return this.openIn;
        }

// Method: getOutagePassMs(): long (overload=0, repr=java, evidence=ev_05bbd41c1afcb89ecff279ddd49d3c1b82c4172509f3b5f2702c31d6189f70f2)
        public final long getOutagePassMs() {
            return this.outagePassMs;
        }

// Method: getRequiredAttempts(): int (overload=0, repr=java, evidence=ev_dabaecadf61e4398e19732ec64e7f0e3b0824ee24a5be8fbcd892b2ee2dcb773)
        public final int getRequiredAttempts() {
            return this.requiredAttempts;
        }

// Method: getSkipForAdUsers(): boolean (overload=0, repr=java, evidence=ev_39e17d335c7e79bdd1146d3fcc7fc4685f085f2ec96170ff05db7e28d9a082b3)
        public final boolean getSkipForAdUsers() {
            return this.skipForAdUsers;
        }

// Method: getUrl(): java.lang.String (overload=0, repr=java, evidence=ev_2163b6bc5f75deaaebe1eec06437d3bac6213537886caf5eb6127770fc31bf68)
        public final String getUrl() {
            return this.url;
        }

// Method: getUrls(): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_0677a315b46e09a6f1247e8641eb6eceafde492ae0913e206dcd61f466830e7d)
        public final List<String> getUrls() {
            return this.urls;
        }

// Method: getValidMs(): long (overload=0, repr=java, evidence=ev_b242b97e23ec107e96832bf128beb812130cea64e26f0cd1da7636dfa220e22e)
        public final long getValidMs() {
            return this.validMs;
        }

// Method: hashCode(): int (overload=0, repr=java, evidence=ev_5356ea558ab0bca122d892cc9fc3ceef54d87a9c92bb714a93e0874714d407f9)
        public int hashCode() {
            int iM = ((((((((((((((((NextAiring$$ExternalSyntheticBackport0.m(this.enabled) * 31) + this.url.hashCode()) * 31) + this.urls.hashCode()) * 31) + NextAiring$$ExternalSyntheticBackport0.m(this.outagePassMs)) * 31) + NextAiring$$ExternalSyntheticBackport0.m(this.validMs)) * 31) + NextAiring$$ExternalSyntheticBackport0.m(this.graceMs)) * 31) + this.requiredAttempts) * 31) + this.mode.hashCode()) * 31) + this.openIn.hashCode()) * 31;
            String str = this.gameUrl;
            return ((((((((((iM + (str == null ? 0 : str.hashCode())) * 31) + this.gameSeconds) * 31) + this.gameMinTaps) * 31) + NextAiring$$ExternalSyntheticBackport0.m(this.gameRequireResult)) * 31) + this.gameMinScore) * 31) + NextAiring$$ExternalSyntheticBackport0.m(this.skipForAdUsers);
        }

// Method: isGame(): boolean (overload=0, repr=java, evidence=ev_b2df4f91576f94a1e6fc38d71453a316b7bab973a66359d65c867593624978a4)
        public final boolean isGame() {
            return Intrinsics.areEqual(this.mode, WaveBrowserActivity.MODE_GAME) && this.gameUrl != null;
        }

// Method: toString(): java.lang.String (overload=0, repr=java, evidence=ev_18449b1e4068acaabb113380a561f0b956545310f19a4887e5f6fab4aac2e42b)
        public String toString() {
            return "Verify(enabled=" + this.enabled + ", url=" + this.url + ", urls=" + this.urls + ", outagePassMs=" + this.outagePassMs + ", validMs=" + this.validMs + ", graceMs=" + this.graceMs + ", requiredAttempts=" + this.requiredAttempts + ", mode=" + this.mode + ", openIn=" + this.openIn + ", gameUrl=" + this.gameUrl + ", gameSeconds=" + this.gameSeconds + ", gameMinTaps=" + this.gameMinTaps + ", gameRequireResult=" + this.gameRequireResult + ", gameMinScore=" + this.gameMinScore + ", skipForAdUsers=" + this.skipForAdUsers + ')';
        }
