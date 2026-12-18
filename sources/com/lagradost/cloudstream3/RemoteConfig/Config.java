// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_af4d9e6ab4b90ef5cc2d7fac84fa278fe5ca82b4caceb145700cafb4e75ec31d
// Class: com.lagradost.cloudstream3.RemoteConfig.Config

// --- Fields ---
// com.lagradost.cloudstream3.RemoteConfig$Ads ads;
// com.lagradost.cloudstream3.RemoteConfig$Announcement announcement;
// java.util.List<java.lang.String> apiBases;
// java.util.List<java.lang.String> apiMirrors;
// com.lagradost.cloudstream3.RemoteConfig$Banner banner;
// com.lagradost.cloudstream3.RemoteConfig$Block block;
// java.util.Set<java.lang.Integer> blockedVersions;
// com.lagradost.cloudstream3.RemoteConfig$ContentFilter contentFilter;
// java.util.List<com.lagradost.cloudstream3.RemoteConfig$DefaultSetting> defaults;
// int defaultsRev;
// com.lagradost.cloudstream3.RemoteConfig$ErrorHelp errorHelp;
// com.lagradost.cloudstream3.RemoteConfig$Extensions extensions;
// org.json.JSONObject flags;
// java.util.Map<java.lang.String, java.lang.String> providerArt;
// java.util.Map<java.lang.String, java.lang.String> providerIcons;
// long seq;
// java.lang.String telegramUrl;
// com.lagradost.cloudstream3.RemoteConfig$Update update;
// com.lagradost.cloudstream3.RemoteConfig$Verify verify;
// java.lang.String websiteUrl;

// Method: <init>(long, java.util.List<java.lang.String>, java.util.List<java.lang.String>, com.lagradost.cloudstream3.RemoteConfig$Ads, com.lagradost.cloudstream3.RemoteConfig$ContentFilter, com.lagradost.cloudstream3.RemoteConfig$Block, java.util.Set<java.lang.Integer>, com.lagradost.cloudstream3.RemoteConfig$Verify, java.lang.String, java.lang.String, com.lagradost.cloudstream3.RemoteConfig$Announcement, com.lagradost.cloudstream3.RemoteConfig$Update, com.lagradost.cloudstream3.RemoteConfig$Extensions, com.lagradost.cloudstream3.RemoteConfig$ErrorHelp, int, java.util.List<com.lagradost.cloudstream3.RemoteConfig$DefaultSetting>, com.lagradost.cloudstream3.RemoteConfig$Banner, java.util.Map<java.lang.String, java.lang.String>, java.util.Map<java.lang.String, java.lang.String>, org.json.JSONObject): void (overload=0, repr=java, evidence=ev_2894bb9da5c6caeaf70a3bee4feb10b67fcb3dd9b1164f259edd5b75dbe3562c)
        public Config(long j, List<String> apiBases, List<String> apiMirrors, Ads ads, ContentFilter contentFilter, Block block, Set<Integer> blockedVersions, Verify verify, String telegramUrl, String websiteUrl, Announcement announcement, Update update, Extensions extensions, ErrorHelp errorHelp, int i, List<DefaultSetting> defaults, Banner banner, Map<String, String> providerArt, Map<String, String> providerIcons, JSONObject flags) {
            Intrinsics.checkNotNullParameter(apiBases, "apiBases");
            Intrinsics.checkNotNullParameter(apiMirrors, "apiMirrors");
            Intrinsics.checkNotNullParameter(ads, "ads");
            Intrinsics.checkNotNullParameter(contentFilter, "contentFilter");
            Intrinsics.checkNotNullParameter(block, "block");
            Intrinsics.checkNotNullParameter(blockedVersions, "blockedVersions");
            Intrinsics.checkNotNullParameter(verify, "verify");
            Intrinsics.checkNotNullParameter(telegramUrl, "telegramUrl");
            Intrinsics.checkNotNullParameter(websiteUrl, "websiteUrl");
            Intrinsics.checkNotNullParameter(announcement, "announcement");
            Intrinsics.checkNotNullParameter(update, "update");
            Intrinsics.checkNotNullParameter(extensions, "extensions");
            Intrinsics.checkNotNullParameter(errorHelp, "errorHelp");
            Intrinsics.checkNotNullParameter(defaults, "defaults");
            Intrinsics.checkNotNullParameter(banner, "banner");
            Intrinsics.checkNotNullParameter(providerArt, "providerArt");
            Intrinsics.checkNotNullParameter(providerIcons, "providerIcons");
            Intrinsics.checkNotNullParameter(flags, "flags");
            this.seq = j;
            this.apiBases = apiBases;
            this.apiMirrors = apiMirrors;
            this.ads = ads;
            this.contentFilter = contentFilter;
            this.block = block;
            this.blockedVersions = blockedVersions;
            this.verify = verify;
            this.telegramUrl = telegramUrl;
            this.websiteUrl = websiteUrl;
            this.announcement = announcement;
            this.update = update;
            this.extensions = extensions;
            this.errorHelp = errorHelp;
            this.defaultsRev = i;
            this.defaults = defaults;
            this.banner = banner;
            this.providerArt = providerArt;
            this.providerIcons = providerIcons;
            this.flags = flags;
        }

// Method: component1(): long (overload=0, repr=java, evidence=ev_6af35e2f819c03905a2b1fc4841b3218442b3c64039ba9ab99cc9b2439d7cccd)
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getSeq() {
            return this.seq;
        }

// Method: component10(): java.lang.String (overload=0, repr=java, evidence=ev_31f5899e00e4cf4942b57a094b08e09f444186021b8051774c64248f75dd75ca)
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getWebsiteUrl() {
            return this.websiteUrl;
        }

// Method: component11(): com.lagradost.cloudstream3.RemoteConfig$Announcement (overload=0, repr=java, evidence=ev_d1f57e2e9be7adedbe7ca7a5253b2983a815189199ed59afe151d343810d651d)
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Announcement getAnnouncement() {
            return this.announcement;
        }

// Method: component12(): com.lagradost.cloudstream3.RemoteConfig$Update (overload=0, repr=java, evidence=ev_3462a5f89dd1d2743c19ae5118addd29e2b1c8933d5083bdb581500d0fbbb3eb)
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Update getUpdate() {
            return this.update;
        }

// Method: component13(): com.lagradost.cloudstream3.RemoteConfig$Extensions (overload=0, repr=java, evidence=ev_4a5ca2975adf55c39b0b05778e737d0ac9462190e12175c9089ec1e2964e18ea)
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Extensions getExtensions() {
            return this.extensions;
        }

// Method: component14(): com.lagradost.cloudstream3.RemoteConfig$ErrorHelp (overload=0, repr=java, evidence=ev_3cfdc6137726c486a849c0436fa004098f312826189f8af554c8d4ac26a3bdb8)
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final ErrorHelp getErrorHelp() {
            return this.errorHelp;
        }

// Method: component15(): int (overload=0, repr=java, evidence=ev_0708d367fe64e090a467d86f038e37b79ba9ba1b5483ab04c6af7574ca89c10e)
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final int getDefaultsRev() {
            return this.defaultsRev;
        }

// Method: component16(): java.util.List<com.lagradost.cloudstream3.RemoteConfig$DefaultSetting> (overload=0, repr=java, evidence=ev_dea613b69e3d8bcf905ded71e5777ca7d5948e24ec93e89b74dfacda663a3f01)
        public final List<DefaultSetting> component16() {
            return this.defaults;
        }

// Method: component17(): com.lagradost.cloudstream3.RemoteConfig$Banner (overload=0, repr=java, evidence=ev_a847389027db8a61a02940c6ecf5af3169ef00f443e6d957b2bba4c259e8f448)
        /* JADX INFO: renamed from: component17, reason: from getter */
        public final Banner getBanner() {
            return this.banner;
        }

// Method: component18(): java.util.Map<java.lang.String, java.lang.String> (overload=0, repr=java, evidence=ev_80c5683d50d3a9b0a20ee7ed273b55798722926d683bbe3152036e5d9a16c56d)
        public final Map<String, String> component18() {
            return this.providerArt;
        }

// Method: component19(): java.util.Map<java.lang.String, java.lang.String> (overload=0, repr=java, evidence=ev_d4e0cab596cb09ead82bb37f816aa12f4b6b5b656c72233ff2d716a95d07a298)
        public final Map<String, String> component19() {
            return this.providerIcons;
        }

// Method: component2(): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_6abf8ca3e4c4ace088d46b9cd8490dee751cc1dbaf1377fc29f31975cb43a48f)
        public final List<String> component2() {
            return this.apiBases;
        }

// Method: component20(): org.json.JSONObject (overload=0, repr=java, evidence=ev_06ee26fb5f765d7dccb9f209a4413612844b5c90614f2cdbee17c5aba0551ad8)
        /* JADX INFO: renamed from: component20, reason: from getter */
        private final JSONObject getFlags() {
            return this.flags;
        }

// Method: component3(): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_7be19770d684ebf06142914dbe168b4db57380eea1caea2f8c49db961d89109c)
        public final List<String> component3() {
            return this.apiMirrors;
        }

// Method: component4(): com.lagradost.cloudstream3.RemoteConfig$Ads (overload=0, repr=java, evidence=ev_af1f2719b674c8cf97d4099e3611cc1c6fa6ee18f88b83de5533356b8c0c8463)
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Ads getAds() {
            return this.ads;
        }

// Method: component5(): com.lagradost.cloudstream3.RemoteConfig$ContentFilter (overload=0, repr=java, evidence=ev_08cb448480d8114299777181a574b6e2e267d9f91dc7f835f66fc4316027f25c)
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final ContentFilter getContentFilter() {
            return this.contentFilter;
        }

// Method: component6(): com.lagradost.cloudstream3.RemoteConfig$Block (overload=0, repr=java, evidence=ev_282db1a65323ffb38a38b95a8f7bc9c79e89684400fb1fd65ff3326420d85701)
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Block getBlock() {
            return this.block;
        }

// Method: component7(): java.util.Set<java.lang.Integer> (overload=0, repr=java, evidence=ev_9863cabd367d1d3c9659854127fc32d7692d30a48c0f764a640b721739a63baf)
        public final Set<Integer> component7() {
            return this.blockedVersions;
        }

// Method: component8(): com.lagradost.cloudstream3.RemoteConfig$Verify (overload=0, repr=java, evidence=ev_02f5a430762092b21c09d469521ef913579aa59280db941b85089abbf6875fef)
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Verify getVerify() {
            return this.verify;
        }

// Method: component9(): java.lang.String (overload=0, repr=java, evidence=ev_6862db553e260da91c6e2e83b9db6a79e44d24b53e514c3525f0e9fb112a41fc)
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getTelegramUrl() {
            return this.telegramUrl;
        }

// Method: copy(long, java.util.List<java.lang.String>, java.util.List<java.lang.String>, com.lagradost.cloudstream3.RemoteConfig$Ads, com.lagradost.cloudstream3.RemoteConfig$ContentFilter, com.lagradost.cloudstream3.RemoteConfig$Block, java.util.Set<java.lang.Integer>, com.lagradost.cloudstream3.RemoteConfig$Verify, java.lang.String, java.lang.String, com.lagradost.cloudstream3.RemoteConfig$Announcement, com.lagradost.cloudstream3.RemoteConfig$Update, com.lagradost.cloudstream3.RemoteConfig$Extensions, com.lagradost.cloudstream3.RemoteConfig$ErrorHelp, int, java.util.List<com.lagradost.cloudstream3.RemoteConfig$DefaultSetting>, com.lagradost.cloudstream3.RemoteConfig$Banner, java.util.Map<java.lang.String, java.lang.String>, java.util.Map<java.lang.String, java.lang.String>, org.json.JSONObject): com.lagradost.cloudstream3.RemoteConfig$Config (overload=0, repr=java, evidence=ev_595cf48ddf5fb0759d1f0eacf1e1245c7765dd89b813fc743f20e84a02907deb)
        public final Config copy(long seq, List<String> apiBases, List<String> apiMirrors, Ads ads, ContentFilter contentFilter, Block block, Set<Integer> blockedVersions, Verify verify, String telegramUrl, String websiteUrl, Announcement announcement, Update update, Extensions extensions, ErrorHelp errorHelp, int defaultsRev, List<DefaultSetting> defaults, Banner banner, Map<String, String> providerArt, Map<String, String> providerIcons, JSONObject flags) {
            Intrinsics.checkNotNullParameter(apiBases, "apiBases");
            Intrinsics.checkNotNullParameter(apiMirrors, "apiMirrors");
            Intrinsics.checkNotNullParameter(ads, "ads");
            Intrinsics.checkNotNullParameter(contentFilter, "contentFilter");
            Intrinsics.checkNotNullParameter(block, "block");
            Intrinsics.checkNotNullParameter(blockedVersions, "blockedVersions");
            Intrinsics.checkNotNullParameter(verify, "verify");
            Intrinsics.checkNotNullParameter(telegramUrl, "telegramUrl");
            Intrinsics.checkNotNullParameter(websiteUrl, "websiteUrl");
            Intrinsics.checkNotNullParameter(announcement, "announcement");
            Intrinsics.checkNotNullParameter(update, "update");
            Intrinsics.checkNotNullParameter(extensions, "extensions");
            Intrinsics.checkNotNullParameter(errorHelp, "errorHelp");
            Intrinsics.checkNotNullParameter(defaults, "defaults");
            Intrinsics.checkNotNullParameter(banner, "banner");
            Intrinsics.checkNotNullParameter(providerArt, "providerArt");
            Intrinsics.checkNotNullParameter(providerIcons, "providerIcons");
            Intrinsics.checkNotNullParameter(flags, "flags");
            return new Config(seq, apiBases, apiMirrors, ads, contentFilter, block, blockedVersions, verify, telegramUrl, websiteUrl, announcement, update, extensions, errorHelp, defaultsRev, defaults, banner, providerArt, providerIcons, flags);
        }

// Method: copy$default(com.lagradost.cloudstream3.RemoteConfig$Config, long, java.util.List, java.util.List, com.lagradost.cloudstream3.RemoteConfig$Ads, com.lagradost.cloudstream3.RemoteConfig$ContentFilter, com.lagradost.cloudstream3.RemoteConfig$Block, java.util.Set, com.lagradost.cloudstream3.RemoteConfig$Verify, java.lang.String, java.lang.String, com.lagradost.cloudstream3.RemoteConfig$Announcement, com.lagradost.cloudstream3.RemoteConfig$Update, com.lagradost.cloudstream3.RemoteConfig$Extensions, com.lagradost.cloudstream3.RemoteConfig$ErrorHelp, int, java.util.List, com.lagradost.cloudstream3.RemoteConfig$Banner, java.util.Map, java.util.Map, org.json.JSONObject, int, java.lang.Object): com.lagradost.cloudstream3.RemoteConfig$Config (overload=0, repr=java, evidence=ev_c508307932726c6e5178adfc120766f41c8edc462fbe4e387c321fa60f47d07a)
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Config copy$default(Config config, long j, List list, List list2, Ads ads, ContentFilter contentFilter, Block block, Set set, Verify verify, String str, String str2, Announcement announcement, Update update, Extensions extensions, ErrorHelp errorHelp, int i, List list3, Banner banner, Map map, Map map2, JSONObject jSONObject, int i2, Object obj) {
            JSONObject jSONObject2;
            Map map3;
            long j2 = (i2 & 1) != 0 ? config.seq : j;
            List list4 = (i2 & 2) != 0 ? config.apiBases : list;
            List list5 = (i2 & 4) != 0 ? config.apiMirrors : list2;
            Ads ads2 = (i2 & 8) != 0 ? config.ads : ads;
            ContentFilter contentFilter2 = (i2 & 16) != 0 ? config.contentFilter : contentFilter;
            Block block2 = (i2 & 32) != 0 ? config.block : block;
            Set set2 = (i2 & 64) != 0 ? config.blockedVersions : set;
            Verify verify2 = (i2 & 128) != 0 ? config.verify : verify;
            String str3 = (i2 & 256) != 0 ? config.telegramUrl : str;
            String str4 = (i2 & 512) != 0 ? config.websiteUrl : str2;
            Announcement announcement2 = (i2 & 1024) != 0 ? config.announcement : announcement;
            Update update2 = (i2 & 2048) != 0 ? config.update : update;
            Extensions extensions2 = (i2 & 4096) != 0 ? config.extensions : extensions;
            long j3 = j2;
            ErrorHelp errorHelp2 = (i2 & 8192) != 0 ? config.errorHelp : errorHelp;
            int i3 = (i2 & 16384) != 0 ? config.defaultsRev : i;
            List list6 = (i2 & 32768) != 0 ? config.defaults : list3;
            Banner banner2 = (i2 & 65536) != 0 ? config.banner : banner;
            Map map4 = (i2 & 131072) != 0 ? config.providerArt : map;
            Map map5 = (i2 & 262144) != 0 ? config.providerIcons : map2;
            if ((i2 & 524288) != 0) {
                map3 = map5;
                jSONObject2 = config.flags;
            } else {
                jSONObject2 = jSONObject;
                map3 = map5;
            }
            return config.copy(j3, list4, list5, ads2, contentFilter2, block2, set2, verify2, str3, str4, announcement2, update2, extensions2, errorHelp2, i3, list6, banner2, map4, map3, jSONObject2);
        }

// Method: equals(java.lang.Object): boolean (overload=0, repr=java, evidence=ev_afce8b2e06b543861ced538521b5f9f79c32bb3ac198dca9edfa9f5ee5c6f5ce)
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return this.seq == config.seq && Intrinsics.areEqual(this.apiBases, config.apiBases) && Intrinsics.areEqual(this.apiMirrors, config.apiMirrors) && Intrinsics.areEqual(this.ads, config.ads) && Intrinsics.areEqual(this.contentFilter, config.contentFilter) && Intrinsics.areEqual(this.block, config.block) && Intrinsics.areEqual(this.blockedVersions, config.blockedVersions) && Intrinsics.areEqual(this.verify, config.verify) && Intrinsics.areEqual(this.telegramUrl, config.telegramUrl) && Intrinsics.areEqual(this.websiteUrl, config.websiteUrl) && Intrinsics.areEqual(this.announcement, config.announcement) && Intrinsics.areEqual(this.update, config.update) && Intrinsics.areEqual(this.extensions, config.extensions) && Intrinsics.areEqual(this.errorHelp, config.errorHelp) && this.defaultsRev == config.defaultsRev && Intrinsics.areEqual(this.defaults, config.defaults) && Intrinsics.areEqual(this.banner, config.banner) && Intrinsics.areEqual(this.providerArt, config.providerArt) && Intrinsics.areEqual(this.providerIcons, config.providerIcons) && Intrinsics.areEqual(this.flags, config.flags);
        }

// Method: flag(java.lang.String, boolean): boolean (overload=0, repr=java, evidence=ev_19360b8055ea1f90183994b1880507d12758061836df2500f332777babbbb745)
        public final boolean flag(String name, boolean z) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.flags.optBoolean(name, z);
        }

// Method: flag$default(com.lagradost.cloudstream3.RemoteConfig$Config, java.lang.String, boolean, int, java.lang.Object): boolean (overload=0, repr=java, evidence=ev_086af60ef49613365769f9a1ea83b52eb2a0887b551bac4f63716a1233b840c6)
        public static /* synthetic */ boolean flag$default(Config config, String str, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return config.flag(str, z);
        }

// Method: flagString(java.lang.String, java.lang.String): java.lang.String (overload=0, repr=java, evidence=ev_2acc3f4e6dcefa390a694461b3855200517f120997e49a8366cc49f9f78746a3)
        public final String flagString(String name, String str) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(str, "default");
            String strOptString = this.flags.optString(name, str);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return strOptString;
        }

// Method: flagString$default(com.lagradost.cloudstream3.RemoteConfig$Config, java.lang.String, java.lang.String, int, java.lang.Object): java.lang.String (overload=0, repr=java, evidence=ev_fde80fdbf933523cfb3591c9a19c398e1646b0ce01e83f77b68ca00095aa2535)
        public static /* synthetic */ String flagString$default(Config config, String str, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = "";
            }
            return config.flagString(str, str2);
        }

// Method: getAds(): com.lagradost.cloudstream3.RemoteConfig$Ads (overload=0, repr=java, evidence=ev_6392866cc57dd4fbe7ea90399f9c395cc5c57cb15c2ea6d29f172ae948aa7e22)
        public final Ads getAds() {
            return this.ads;
        }

// Method: getAnnouncement(): com.lagradost.cloudstream3.RemoteConfig$Announcement (overload=0, repr=java, evidence=ev_b1d7bc036728b30dcc5379f4fa32027ffe93624b62a45311fa047b4dd713873d)
        public final Announcement getAnnouncement() {
            return this.announcement;
        }

// Method: getApiBases(): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_cbfa60107c371542a78aa91a696928a11fab853d1d1dd4fc728af4cc0eb367d0)
        public final List<String> getApiBases() {
            return this.apiBases;
        }

// Method: getApiMirrors(): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_322acc4f9ede0b6c744cdec571cecb8abc6eeb48dd75445967724c9c2bcd8a49)
        public final List<String> getApiMirrors() {
            return this.apiMirrors;
        }

// Method: getBanner(): com.lagradost.cloudstream3.RemoteConfig$Banner (overload=0, repr=java, evidence=ev_6c0b052ebd31068e1c62b2e14645164a081e87faa8d3611557fd7e9d19882bd7)
        public final Banner getBanner() {
            return this.banner;
        }

// Method: getBlock(): com.lagradost.cloudstream3.RemoteConfig$Block (overload=0, repr=java, evidence=ev_cf959bd4d0c4ceeb1ecb0e2d1ae31297cad4499c8e56ffd9f8c20724e7797045)
        public final Block getBlock() {
            return this.block;
        }

// Method: getBlockedVersions(): java.util.Set<java.lang.Integer> (overload=0, repr=java, evidence=ev_ccf41602e89dc7ff994a838f9fc5312f9ede6a842283d3a8e08cd106a788c902)
        public final Set<Integer> getBlockedVersions() {
            return this.blockedVersions;
        }

// Method: getContentFilter(): com.lagradost.cloudstream3.RemoteConfig$ContentFilter (overload=0, repr=java, evidence=ev_414d740d7ac83a33a75f943cba0572dec79788b1601bdf7615d2ebd776c97931)
        public final ContentFilter getContentFilter() {
            return this.contentFilter;
        }

// Method: getDefaults(): java.util.List<com.lagradost.cloudstream3.RemoteConfig$DefaultSetting> (overload=0, repr=java, evidence=ev_3ce3f0cc4324c1fdd799b6ab033c136dfa22ca7acf5160efec7e2dd36ef7fdba)
        public final List<DefaultSetting> getDefaults() {
            return this.defaults;
        }

// Method: getDefaultsRev(): int (overload=0, repr=java, evidence=ev_be914b068e24ea259de2a4c117cb300249c236a599dd7a5a40251d874acd2836)
        public final int getDefaultsRev() {
            return this.defaultsRev;
        }

// Method: getErrorHelp(): com.lagradost.cloudstream3.RemoteConfig$ErrorHelp (overload=0, repr=java, evidence=ev_e050fb61445e6e3bc9e49cfbf7b151310e48c5088f5794780361385975288ac9)
        public final ErrorHelp getErrorHelp() {
            return this.errorHelp;
        }

// Method: getExtensions(): com.lagradost.cloudstream3.RemoteConfig$Extensions (overload=0, repr=java, evidence=ev_9984248680fc464103862603a760631ff0187c3da0cc74a4ee81351a4c0f9d0c)
        public final Extensions getExtensions() {
            return this.extensions;
        }

// Method: getProviderArt(): java.util.Map<java.lang.String, java.lang.String> (overload=0, repr=java, evidence=ev_ce603929254093be790eb1b1b236914f28e1ed2c4b17856b32c9bb9a0778dbd0)
        public final Map<String, String> getProviderArt() {
            return this.providerArt;
        }

// Method: getProviderIcons(): java.util.Map<java.lang.String, java.lang.String> (overload=0, repr=java, evidence=ev_dd8cc0f9958a594ed4bcb6979e47176b626a7d43f439f43a165731a888afc2d1)
        public final Map<String, String> getProviderIcons() {
            return this.providerIcons;
        }

// Method: getSeq(): long (overload=0, repr=java, evidence=ev_ca7f6e8f91cf1923e35cc6d588c1f8cbf9672ab7c3b9fb409d67baba030f0933)
        public final long getSeq() {
            return this.seq;
        }

// Method: getTelegramUrl(): java.lang.String (overload=0, repr=java, evidence=ev_750aa4e36770a4f8c7810861d47e47cd4081de8ea729479d1c0b7213b9565481)
        public final String getTelegramUrl() {
            return this.telegramUrl;
        }

// Method: getUpdate(): com.lagradost.cloudstream3.RemoteConfig$Update (overload=0, repr=java, evidence=ev_5aa56a74fc2473d8684657b57731929577d1d1fee5a9be4122f1d7fab1ccc203)
        public final Update getUpdate() {
            return this.update;
        }

// Method: getVerify(): com.lagradost.cloudstream3.RemoteConfig$Verify (overload=0, repr=java, evidence=ev_99add34bf97339356b0e7c8df063107d0139c221678020ead744950f0204fc3b)
        public final Verify getVerify() {
            return this.verify;
        }

// Method: getWebsiteUrl(): java.lang.String (overload=0, repr=java, evidence=ev_7df3fa863d53446e891b8fddbc5163447877b0a2033067af7239c14284ee7619)
        public final String getWebsiteUrl() {
            return this.websiteUrl;
        }

// Method: hashCode(): int (overload=0, repr=java, evidence=ev_c7ebb0229e4e8a414a5b02e66709e91ccf17798e6156bb023337362aa8acf40e)
        public int hashCode() {
            return (((((((((((((((((((((((((((((((((((((NextAiring$$ExternalSyntheticBackport0.m(this.seq) * 31) + this.apiBases.hashCode()) * 31) + this.apiMirrors.hashCode()) * 31) + this.ads.hashCode()) * 31) + this.contentFilter.hashCode()) * 31) + this.block.hashCode()) * 31) + this.blockedVersions.hashCode()) * 31) + this.verify.hashCode()) * 31) + this.telegramUrl.hashCode()) * 31) + this.websiteUrl.hashCode()) * 31) + this.announcement.hashCode()) * 31) + this.update.hashCode()) * 31) + this.extensions.hashCode()) * 31) + this.errorHelp.hashCode()) * 31) + this.defaultsRev) * 31) + this.defaults.hashCode()) * 31) + this.banner.hashCode()) * 31) + this.providerArt.hashCode()) * 31) + this.providerIcons.hashCode()) * 31) + this.flags.hashCode();
        }

// Method: isThisVersionBlocked(): boolean (overload=0, repr=java, evidence=ev_a261023be9cae23eafe9db42699a96821944fd9949537956fb535fa19b17ffb1)
        public final boolean isThisVersionBlocked() {
            return this.blockedVersions.contains(87);
        }

// Method: toString(): java.lang.String (overload=0, repr=java, evidence=ev_a128400d66cc5d1f43add300414e09d82d2cf4e144d27caa44632b246413a3b3)
        public String toString() {
            return "Config(seq=" + this.seq + ", apiBases=" + this.apiBases + ", apiMirrors=" + this.apiMirrors + ", ads=" + this.ads + ", contentFilter=" + this.contentFilter + ", block=" + this.block + ", blockedVersions=" + this.blockedVersions + ", verify=" + this.verify + ", telegramUrl=" + this.telegramUrl + ", websiteUrl=" + this.websiteUrl + ", announcement=" + this.announcement + ", update=" + this.update + ", extensions=" + this.extensions + ", errorHelp=" + this.errorHelp + ", defaultsRev=" + this.defaultsRev + ", defaults=" + this.defaults + ", banner=" + this.banner + ", providerArt=" + this.providerArt + ", providerIcons=" + this.providerIcons + ", flags=" + this.flags + ')';
        }
