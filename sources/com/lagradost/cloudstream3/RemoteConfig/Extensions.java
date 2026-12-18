// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_0c8577e29bd0d1a24e07b2f11f6bfc638f6083a5f62be617520df7cc08cb5ef8
// Class: com.lagradost.cloudstream3.RemoteConfig.Extensions

// --- Fields ---
// boolean autoDownload;
// java.lang.String defaultProvider;
// java.util.Set<java.lang.String> disabled;
// java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> repos;

// Method: <init>(java.util.Set<java.lang.String>, java.lang.String, boolean, java.util.List<kotlin.Pair<java.lang.String, java.lang.String>>): void (overload=0, repr=java, evidence=ev_f14b3ee52c5820960278ef2b317d581e475cce265209b95103ef4a86f45c777c)
        public Extensions(Set<String> disabled, String str, boolean z, List<Pair<String, String>> repos) {
            Intrinsics.checkNotNullParameter(disabled, "disabled");
            Intrinsics.checkNotNullParameter(repos, "repos");
            this.disabled = disabled;
            this.defaultProvider = str;
            this.autoDownload = z;
            this.repos = repos;
        }

// Method: component1(): java.util.Set<java.lang.String> (overload=0, repr=java, evidence=ev_2eeb8e36fda99b8f17d5168bca4a8dc8880d003e1b5ee40eeccabd99a25d1a43)
        public final Set<String> component1() {
            return this.disabled;
        }

// Method: component2(): java.lang.String (overload=0, repr=java, evidence=ev_0ebc32b4093d72ab155b1ec0adad7d93f4b8d474f7f7eb85aad6d1ea2c8ac7bc)
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDefaultProvider() {
            return this.defaultProvider;
        }

// Method: component3(): boolean (overload=0, repr=java, evidence=ev_2f9bb14006f0a61aadd7d13d88623a27120742aecc9a7ad214b3b5dd24f5b523)
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getAutoDownload() {
            return this.autoDownload;
        }

// Method: component4(): java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> (overload=0, repr=java, evidence=ev_4943ecdd9783a9f73ad0e1473f87fb4ad48fb167a80a0c1f9b0da1d4ba3341d0)
        public final List<Pair<String, String>> component4() {
            return this.repos;
        }

// Method: copy(java.util.Set<java.lang.String>, java.lang.String, boolean, java.util.List<kotlin.Pair<java.lang.String, java.lang.String>>): com.lagradost.cloudstream3.RemoteConfig$Extensions (overload=0, repr=java, evidence=ev_4bc0d8c87e4c8046ab7310babd00a1bac3c320311ac7000f1facbd57d29fb945)
        public final Extensions copy(Set<String> disabled, String defaultProvider, boolean autoDownload, List<Pair<String, String>> repos) {
            Intrinsics.checkNotNullParameter(disabled, "disabled");
            Intrinsics.checkNotNullParameter(repos, "repos");
            return new Extensions(disabled, defaultProvider, autoDownload, repos);
        }

// Method: copy$default(com.lagradost.cloudstream3.RemoteConfig$Extensions, java.util.Set, java.lang.String, boolean, java.util.List, int, java.lang.Object): com.lagradost.cloudstream3.RemoteConfig$Extensions (overload=0, repr=java, evidence=ev_f0c88eb0fa8badd68e5d8cd8076384a192cee3ad2ba4aadd93730c976764a92b)
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Extensions copy$default(Extensions extensions, Set set, String str, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                set = extensions.disabled;
            }
            if ((i & 2) != 0) {
                str = extensions.defaultProvider;
            }
            if ((i & 4) != 0) {
                z = extensions.autoDownload;
            }
            if ((i & 8) != 0) {
                list = extensions.repos;
            }
            return extensions.copy(set, str, z, list);
        }

// Method: equals(java.lang.Object): boolean (overload=0, repr=java, evidence=ev_4d586ada3cb961f1fd181d1d5de9bd2f23adaf931afa13287aca6bebe1b756f4)
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Extensions)) {
                return false;
            }
            Extensions extensions = (Extensions) other;
            return Intrinsics.areEqual(this.disabled, extensions.disabled) && Intrinsics.areEqual(this.defaultProvider, extensions.defaultProvider) && this.autoDownload == extensions.autoDownload && Intrinsics.areEqual(this.repos, extensions.repos);
        }

// Method: getAutoDownload(): boolean (overload=0, repr=java, evidence=ev_85398315a502f9fc0f87aca52737940eb1a10385e67fa0033001b876368c90c9)
        public final boolean getAutoDownload() {
            return this.autoDownload;
        }

// Method: getDefaultProvider(): java.lang.String (overload=0, repr=java, evidence=ev_501381461d4e75a02e6c6747506df77310f31802bfc225dd1bd0de00941a6ae7)
        public final String getDefaultProvider() {
            return this.defaultProvider;
        }

// Method: getDisabled(): java.util.Set<java.lang.String> (overload=0, repr=java, evidence=ev_651d0458fb9c92eb60b21bbc45bbc42ced1bbdc95f3fe19c5d927d8c8e461e32)
        public final Set<String> getDisabled() {
            return this.disabled;
        }

// Method: getRepos(): java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> (overload=0, repr=java, evidence=ev_6b3accb0cccffe6149f0fb4c961e0368a9d290b74878c635563a3e39964330f0)
        public final List<Pair<String, String>> getRepos() {
            return this.repos;
        }

// Method: hashCode(): int (overload=0, repr=java, evidence=ev_0dc316766d2aac092a24f73a35f20922f923bcb13ec3a9604f3039858cddb378)
        public int hashCode() {
            int iHashCode = this.disabled.hashCode() * 31;
            String str = this.defaultProvider;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + NextAiring$$ExternalSyntheticBackport0.m(this.autoDownload)) * 31) + this.repos.hashCode();
        }

// Method: toString(): java.lang.String (overload=0, repr=java, evidence=ev_84648197c67f81cb1402ba5adeeb80f8c807df4de77a5ee485f0390b01b86e28)
        public String toString() {
            return "Extensions(disabled=" + this.disabled + ", defaultProvider=" + this.defaultProvider + ", autoDownload=" + this.autoDownload + ", repos=" + this.repos + ')';
        }
