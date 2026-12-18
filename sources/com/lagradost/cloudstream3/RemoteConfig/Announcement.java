// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_29882ba1e7c04b1da7c78e068ef57236ae2a26c43fbb57a3719f35e5f05e94f7
// Class: com.lagradost.cloudstream3.RemoteConfig.Announcement

// --- Fields ---
// java.lang.String buttonText;
// java.lang.String buttonUrl;
// boolean enabled;
// java.lang.String id;
// java.lang.String message;
// boolean notify;
// boolean showOnce;
// com.lagradost.cloudstream3.RemoteConfig$Target target;
// java.lang.String title;

// Method: <init>(boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, com.lagradost.cloudstream3.RemoteConfig$Target): void (overload=0, repr=java, evidence=ev_a30d0ac6d8f84581c426be5838c6eaadf5d12e70f8d222b441d0ccb957adc28f)
        public Announcement(boolean z, String id, String title, String message, String buttonText, String str, boolean z2, boolean z3, Target target) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(target, "target");
            this.enabled = z;
            this.id = id;
            this.title = title;
            this.message = message;
            this.buttonText = buttonText;
            this.buttonUrl = str;
            this.showOnce = z2;
            this.notify = z3;
            this.target = target;
        }

// Method: component1(): boolean (overload=0, repr=java, evidence=ev_600f10a3110b9d01d20a17ada94b1a0c24c2668f8888822b0fd32905e2e95cfa)
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

// Method: component2(): java.lang.String (overload=0, repr=java, evidence=ev_8b777214e00ce50c90f7b8dfcd11141b5cb9bbb1c13926b0f446c9131bee0a40)
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

// Method: component3(): java.lang.String (overload=0, repr=java, evidence=ev_e632f3850c0989c97cc2626c2b1b2d3a4a2b14a5026ac1353f5863eef921a84d)
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

// Method: component4(): java.lang.String (overload=0, repr=java, evidence=ev_128fe61084ec590407957d00344a085f99e156d4330bc2e273be02c5b428150f)
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

// Method: component5(): java.lang.String (overload=0, repr=java, evidence=ev_e50133564d0dfae452e96e80e941554a4e5cbfebe2fae1db37f15eb9c3f839b0)
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getButtonText() {
            return this.buttonText;
        }

// Method: component6(): java.lang.String (overload=0, repr=java, evidence=ev_7fceae97466c4d801d3423e91b7df84cce6d653b6e370cb17c8d930b06a1d5a6)
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getButtonUrl() {
            return this.buttonUrl;
        }

// Method: component7(): boolean (overload=0, repr=java, evidence=ev_b4f51e980efcaf7e09e27cc0551df8a2b3929f0cc877e8759a7324c680a0529b)
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getShowOnce() {
            return this.showOnce;
        }

// Method: component8(): boolean (overload=0, repr=java, evidence=ev_93b5b65f856491933a2ad2a2f3b4afcf7ceb7dcfc531ee087245f1e9543848e7)
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getNotify() {
            return this.notify;
        }

// Method: component9(): com.lagradost.cloudstream3.RemoteConfig$Target (overload=0, repr=java, evidence=ev_6c27259e6d086851eab02e91384c80a63e96ff303cadb9cf5e7d372512560f4a)
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Target getTarget() {
            return this.target;
        }

// Method: copy(boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, com.lagradost.cloudstream3.RemoteConfig$Target): com.lagradost.cloudstream3.RemoteConfig$Announcement (overload=0, repr=java, evidence=ev_994e5ac0d7b8478712fe8679bffd5472b73fa80911603969bc41c6a008697a3a)
        public final Announcement copy(boolean enabled, String id, String title, String message, String buttonText, String buttonUrl, boolean showOnce, boolean notify, Target target) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(target, "target");
            return new Announcement(enabled, id, title, message, buttonText, buttonUrl, showOnce, notify, target);
        }

// Method: copy$default(com.lagradost.cloudstream3.RemoteConfig$Announcement, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, com.lagradost.cloudstream3.RemoteConfig$Target, int, java.lang.Object): com.lagradost.cloudstream3.RemoteConfig$Announcement (overload=0, repr=java, evidence=ev_b936b9d6c25bab8745461fb47551c6fd2f6a430e53beffd82612800f5436f7d0)
        public static /* synthetic */ Announcement copy$default(Announcement announcement, boolean z, String str, String str2, String str3, String str4, String str5, boolean z2, boolean z3, Target target, int i, Object obj) {
            if ((i & 1) != 0) {
                z = announcement.enabled;
            }
            if ((i & 2) != 0) {
                str = announcement.id;
            }
            if ((i & 4) != 0) {
                str2 = announcement.title;
            }
            if ((i & 8) != 0) {
                str3 = announcement.message;
            }
            if ((i & 16) != 0) {
                str4 = announcement.buttonText;
            }
            if ((i & 32) != 0) {
                str5 = announcement.buttonUrl;
            }
            if ((i & 64) != 0) {
                z2 = announcement.showOnce;
            }
            if ((i & 128) != 0) {
                z3 = announcement.notify;
            }
            if ((i & 256) != 0) {
                target = announcement.target;
            }
            boolean z4 = z3;
            Target target2 = target;
            String str6 = str5;
            boolean z5 = z2;
            String str7 = str4;
            String str8 = str2;
            return announcement.copy(z, str, str8, str3, str7, str6, z5, z4, target2);
        }

// Method: equals(java.lang.Object): boolean (overload=0, repr=java, evidence=ev_10d8bf995497222e9a7e87c302820dbe39a35b561ac79aa5f32a2be8e4882033)
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Announcement)) {
                return false;
            }
            Announcement announcement = (Announcement) other;
            return this.enabled == announcement.enabled && Intrinsics.areEqual(this.id, announcement.id) && Intrinsics.areEqual(this.title, announcement.title) && Intrinsics.areEqual(this.message, announcement.message) && Intrinsics.areEqual(this.buttonText, announcement.buttonText) && Intrinsics.areEqual(this.buttonUrl, announcement.buttonUrl) && this.showOnce == announcement.showOnce && this.notify == announcement.notify && Intrinsics.areEqual(this.target, announcement.target);
        }

// Method: getButtonText(): java.lang.String (overload=0, repr=java, evidence=ev_d168224c6172c7b7f6cc43961bc7170fd43377bf68c0b72eb3e7a8c5cf79f0c1)
        public final String getButtonText() {
            return this.buttonText;
        }

// Method: getButtonUrl(): java.lang.String (overload=0, repr=java, evidence=ev_f87b3c8c957f3a9dbc13d98caffc596624e6912243eb802cd141377d8e01e010)
        public final String getButtonUrl() {
            return this.buttonUrl;
        }

// Method: getEnabled(): boolean (overload=0, repr=java, evidence=ev_b0eb3c741519dfb4a92ebec78a571f26fc500bdf446e14fc27ef8287a0446525)
        public final boolean getEnabled() {
            return this.enabled;
        }

// Method: getId(): java.lang.String (overload=0, repr=java, evidence=ev_ed0529e6bb1da40a51bf93bf9d7a8afa83e2debcc4fc70dec77ff0d89415f959)
        public final String getId() {
            return this.id;
        }

// Method: getMessage(): java.lang.String (overload=0, repr=java, evidence=ev_3f6e94309998595cfb7b31d17abb5683e96cff470014fcde3887d380ea78eb0e)
        public final String getMessage() {
            return this.message;
        }

// Method: getNotify(): boolean (overload=0, repr=java, evidence=ev_f4c7189ea07219db43a7864a2948242f77919f84ab1aa9ed90a801c86efb52c2)
        public final boolean getNotify() {
            return this.notify;
        }

// Method: getShowOnce(): boolean (overload=0, repr=java, evidence=ev_2a1f02358366f86e4dd5003f6b4b529b53f8947779880ea69ba02ec711b6403b)
        public final boolean getShowOnce() {
            return this.showOnce;
        }

// Method: getTarget(): com.lagradost.cloudstream3.RemoteConfig$Target (overload=0, repr=java, evidence=ev_3a790e33e5de222f44740c8b1c5b1bb7a9c19d4961df5d3ab755a9b20a3137a3)
        public final Target getTarget() {
            return this.target;
        }

// Method: getTitle(): java.lang.String (overload=0, repr=java, evidence=ev_05f7e77f12a3c7cd10970bee2a1c30df99714bd78910de76aaf393a22fed2277)
        public final String getTitle() {
            return this.title;
        }

// Method: hashCode(): int (overload=0, repr=java, evidence=ev_675385564f3e374b8a5f3e496a617fc1f3f51ff78491771ffb1b290ca340d2e5)
        public int hashCode() {
            int iM = ((((((((NextAiring$$ExternalSyntheticBackport0.m(this.enabled) * 31) + this.id.hashCode()) * 31) + this.title.hashCode()) * 31) + this.message.hashCode()) * 31) + this.buttonText.hashCode()) * 31;
            String str = this.buttonUrl;
            return ((((((iM + (str == null ? 0 : str.hashCode())) * 31) + NextAiring$$ExternalSyntheticBackport0.m(this.showOnce)) * 31) + NextAiring$$ExternalSyntheticBackport0.m(this.notify)) * 31) + this.target.hashCode();
        }

// Method: toString(): java.lang.String (overload=0, repr=java, evidence=ev_891606777f11237d68448deb517c6b0f47ded3dbb8552876cb246bda9f5966c1)
        public String toString() {
            return "Announcement(enabled=" + this.enabled + ", id=" + this.id + ", title=" + this.title + ", message=" + this.message + ", buttonText=" + this.buttonText + ", buttonUrl=" + this.buttonUrl + ", showOnce=" + this.showOnce + ", notify=" + this.notify + ", target=" + this.target + ')';
        }
