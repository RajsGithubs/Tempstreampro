// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_a7b96f15972e31f730a8d9db1e591665aced93f49b151d83cec35ed5cb746844
// Class: com.lagradost.cloudstream3.RemoteConfig.Banner

// --- Fields ---
// java.lang.String buttonText;
// java.lang.String buttonUrl;
// boolean dismissible;
// boolean enabled;
// java.lang.String id;
// java.lang.String imageUrl;
// java.lang.String subtitle;
// com.lagradost.cloudstream3.RemoteConfig$Target target;
// java.lang.String title;

// Method: <init>(boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, com.lagradost.cloudstream3.RemoteConfig$Target): void (overload=0, repr=java, evidence=ev_e19ad064265aa46e08c83bda7b6463dcb4c272af23adb345d70325bbc0ab1bda)
        public Banner(boolean z, String id, String title, String subtitle, String str, String buttonText, String str2, boolean z2, Target target) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(target, "target");
            this.enabled = z;
            this.id = id;
            this.title = title;
            this.subtitle = subtitle;
            this.imageUrl = str;
            this.buttonText = buttonText;
            this.buttonUrl = str2;
            this.dismissible = z2;
            this.target = target;
        }

// Method: component1(): boolean (overload=0, repr=java, evidence=ev_9c91f6bdcc54f88e394542e1f13c6183c2cdfa925094483157753b2b3610f0f4)
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

// Method: component2(): java.lang.String (overload=0, repr=java, evidence=ev_5ea497f3214528327d08b0c8bcdb5542ee3485a3a907c238e90363b00d116ff3)
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

// Method: component3(): java.lang.String (overload=0, repr=java, evidence=ev_d7c5d98cdbb059804de148c2d98029a1219205ac8d187fc41a1baa5a96a16eb4)
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

// Method: component4(): java.lang.String (overload=0, repr=java, evidence=ev_4a5f82fec4b23f87b70e1ce28228083a8b0da41f1dff1fe7080b6c94380ae514)
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

// Method: component5(): java.lang.String (overload=0, repr=java, evidence=ev_09df2945c13719ff00512552673687408425f5afda9d6935ab74e6caf9fc9466)
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

// Method: component6(): java.lang.String (overload=0, repr=java, evidence=ev_feaf16ee5ac993cd845264ab8fa2a39a0efe9f754a3acb90edd3b14b4d6d0c82)
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getButtonText() {
            return this.buttonText;
        }

// Method: component7(): java.lang.String (overload=0, repr=java, evidence=ev_3d65c8c42c5d9a4b2311a5e3bc9883f10c8fc73696cb74eab18193a7c2d4494f)
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getButtonUrl() {
            return this.buttonUrl;
        }

// Method: component8(): boolean (overload=0, repr=java, evidence=ev_58aec720d77f35404f213ca7ab2eeb26eabda3ee2442773ddbf29ab16d52ea0c)
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getDismissible() {
            return this.dismissible;
        }

// Method: component9(): com.lagradost.cloudstream3.RemoteConfig$Target (overload=0, repr=java, evidence=ev_84ad531eab1038cc328a8a6874c7997cd96cc46221bf9d94eb56a585053734fe)
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Target getTarget() {
            return this.target;
        }

// Method: copy(boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, com.lagradost.cloudstream3.RemoteConfig$Target): com.lagradost.cloudstream3.RemoteConfig$Banner (overload=0, repr=java, evidence=ev_ba74b11814392b621c2752c710cf7cadea91dbbda2dc182c2e6fbf83cb90f119)
        public final Banner copy(boolean enabled, String id, String title, String subtitle, String imageUrl, String buttonText, String buttonUrl, boolean dismissible, Target target) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(target, "target");
            return new Banner(enabled, id, title, subtitle, imageUrl, buttonText, buttonUrl, dismissible, target);
        }

// Method: copy$default(com.lagradost.cloudstream3.RemoteConfig$Banner, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, com.lagradost.cloudstream3.RemoteConfig$Target, int, java.lang.Object): com.lagradost.cloudstream3.RemoteConfig$Banner (overload=0, repr=java, evidence=ev_cbd2634f928920a6f68b1f5812246550df3a81b27ab4713357f985f1caf9ffd9)
        public static /* synthetic */ Banner copy$default(Banner banner, boolean z, String str, String str2, String str3, String str4, String str5, String str6, boolean z2, Target target, int i, Object obj) {
            if ((i & 1) != 0) {
                z = banner.enabled;
            }
            if ((i & 2) != 0) {
                str = banner.id;
            }
            if ((i & 4) != 0) {
                str2 = banner.title;
            }
            if ((i & 8) != 0) {
                str3 = banner.subtitle;
            }
            if ((i & 16) != 0) {
                str4 = banner.imageUrl;
            }
            if ((i & 32) != 0) {
                str5 = banner.buttonText;
            }
            if ((i & 64) != 0) {
                str6 = banner.buttonUrl;
            }
            if ((i & 128) != 0) {
                z2 = banner.dismissible;
            }
            if ((i & 256) != 0) {
                target = banner.target;
            }
            boolean z3 = z2;
            Target target2 = target;
            String str7 = str5;
            String str8 = str6;
            String str9 = str4;
            String str10 = str2;
            return banner.copy(z, str, str10, str3, str9, str7, str8, z3, target2);
        }

// Method: equals(java.lang.Object): boolean (overload=0, repr=java, evidence=ev_bc6df88e26391bf0cdcc847a3e9ef5a2a495fc219637fec39675324d3346ec8f)
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Banner)) {
                return false;
            }
            Banner banner = (Banner) other;
            return this.enabled == banner.enabled && Intrinsics.areEqual(this.id, banner.id) && Intrinsics.areEqual(this.title, banner.title) && Intrinsics.areEqual(this.subtitle, banner.subtitle) && Intrinsics.areEqual(this.imageUrl, banner.imageUrl) && Intrinsics.areEqual(this.buttonText, banner.buttonText) && Intrinsics.areEqual(this.buttonUrl, banner.buttonUrl) && this.dismissible == banner.dismissible && Intrinsics.areEqual(this.target, banner.target);
        }

// Method: getButtonText(): java.lang.String (overload=0, repr=java, evidence=ev_d764377f6a3c15f9e558aba534575656c29fb108bb494fff6cb20ddea96e7bab)
        public final String getButtonText() {
            return this.buttonText;
        }

// Method: getButtonUrl(): java.lang.String (overload=0, repr=java, evidence=ev_8c9e38c7fb33d3fb4f5c83031f7c4d873cf092bbedaa823b7851e7e3fbc5d0a3)
        public final String getButtonUrl() {
            return this.buttonUrl;
        }

// Method: getDismissible(): boolean (overload=0, repr=java, evidence=ev_868bb540acd79882569da6e5eb0d64da41c9b3c636214074b95e936d6132f587)
        public final boolean getDismissible() {
            return this.dismissible;
        }

// Method: getEnabled(): boolean (overload=0, repr=java, evidence=ev_9ffc8843df548f464659242db3b0ef904f2f8c146e2f4321a8aeafaf390eb2f8)
        public final boolean getEnabled() {
            return this.enabled;
        }

// Method: getId(): java.lang.String (overload=0, repr=java, evidence=ev_11389e2f12a57145806836bd2f6cba8b689fab6a402a581b4651ab00f114b8ef)
        public final String getId() {
            return this.id;
        }

// Method: getImageUrl(): java.lang.String (overload=0, repr=java, evidence=ev_0bacfef37941a6c356a427782b18621e4aa65e684233c82f2db6f9dcb34cc7a1)
        public final String getImageUrl() {
            return this.imageUrl;
        }

// Method: getSubtitle(): java.lang.String (overload=0, repr=java, evidence=ev_9144c3269a8cdefa848eeb9380f6ba71dc293f2c9a46301172c2885bb32c2e21)
        public final String getSubtitle() {
            return this.subtitle;
        }

// Method: getTarget(): com.lagradost.cloudstream3.RemoteConfig$Target (overload=0, repr=java, evidence=ev_bd41284c0e5589e352983c5731901e4fc9752706a693312ac59cced37df9bf98)
        public final Target getTarget() {
            return this.target;
        }

// Method: getTitle(): java.lang.String (overload=0, repr=java, evidence=ev_13ca5da3435f832cd0b02bec94c21d641f0ab07f7fbff2d7edee6107b586dd26)
        public final String getTitle() {
            return this.title;
        }

// Method: hashCode(): int (overload=0, repr=java, evidence=ev_23b402b16e98dff8df730f388bf197c3dac14a07d7296d3e8d59ea15c29ca472)
        public int hashCode() {
            int iM = ((((((NextAiring$$ExternalSyntheticBackport0.m(this.enabled) * 31) + this.id.hashCode()) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31;
            String str = this.imageUrl;
            int iHashCode = (((iM + (str == null ? 0 : str.hashCode())) * 31) + this.buttonText.hashCode()) * 31;
            String str2 = this.buttonUrl;
            return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + NextAiring$$ExternalSyntheticBackport0.m(this.dismissible)) * 31) + this.target.hashCode();
        }

// Method: toString(): java.lang.String (overload=0, repr=java, evidence=ev_80f94df05141d745f1f1d4b31fcfd61ccfda2920732d8e640949c7679c20978c)
        public String toString() {
            return "Banner(enabled=" + this.enabled + ", id=" + this.id + ", title=" + this.title + ", subtitle=" + this.subtitle + ", imageUrl=" + this.imageUrl + ", buttonText=" + this.buttonText + ", buttonUrl=" + this.buttonUrl + ", dismissible=" + this.dismissible + ", target=" + this.target + ')';
        }
