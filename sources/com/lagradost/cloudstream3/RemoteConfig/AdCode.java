// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_b59b5d392a7dc841897d72c27d92f269102c64446cb678afb871f03d71a7c69a
// Class: com.lagradost.cloudstream3.RemoteConfig.AdCode

// --- Fields ---
// java.lang.String html;
// java.lang.String id;
// java.lang.String name;

// Method: <init>(java.lang.String, java.lang.String, java.lang.String): void (overload=0, repr=java, evidence=ev_15d0d8bcf66889e481661bc84bbf82bafb7792bdd51e531ccd75a173b33f1f57)
        public AdCode(String id, String name, String html) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(html, "html");
            this.id = id;
            this.name = name;
            this.html = html;
        }

// Method: component1(): java.lang.String (overload=0, repr=java, evidence=ev_bb86744e7c18d87eb9f4443e05f6e588feea993fbd99a7bb77fa422cccccfd84)
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

// Method: component2(): java.lang.String (overload=0, repr=java, evidence=ev_74460a228fb6d417800930f8e9b84a1e525c80ba25b65525c682166cf9151fa0)
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

// Method: component3(): java.lang.String (overload=0, repr=java, evidence=ev_41e25608f74c084f5a99c0a277fcdfbf16562cbe8d9e7962f28ed99961ecf706)
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHtml() {
            return this.html;
        }

// Method: copy(java.lang.String, java.lang.String, java.lang.String): com.lagradost.cloudstream3.RemoteConfig$AdCode (overload=0, repr=java, evidence=ev_d3cf3955d4778898e47e0b3108e2130204c43de94b856f730aa2d82a8378c2c8)
        public final AdCode copy(String id, String name, String html) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(html, "html");
            return new AdCode(id, name, html);
        }

// Method: copy$default(com.lagradost.cloudstream3.RemoteConfig$AdCode, java.lang.String, java.lang.String, java.lang.String, int, java.lang.Object): com.lagradost.cloudstream3.RemoteConfig$AdCode (overload=0, repr=java, evidence=ev_47f87fac8f9e264b7aa3b10b831e7eb28c50de31224309684884aaa938f81ff4)
        public static /* synthetic */ AdCode copy$default(AdCode adCode, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = adCode.id;
            }
            if ((i & 2) != 0) {
                str2 = adCode.name;
            }
            if ((i & 4) != 0) {
                str3 = adCode.html;
            }
            return adCode.copy(str, str2, str3);
        }

// Method: equals(java.lang.Object): boolean (overload=0, repr=java, evidence=ev_3861a4f4800168efc4dc9055ed5e852c88a6c1b4475f469569eb6084ad77d236)
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdCode)) {
                return false;
            }
            AdCode adCode = (AdCode) other;
            return Intrinsics.areEqual(this.id, adCode.id) && Intrinsics.areEqual(this.name, adCode.name) && Intrinsics.areEqual(this.html, adCode.html);
        }

// Method: getHtml(): java.lang.String (overload=0, repr=java, evidence=ev_a294380c5e869cf4000c2f62c768f16f74bfa42f172719dbb02336c1d4dff354)
        public final String getHtml() {
            return this.html;
        }

// Method: getId(): java.lang.String (overload=0, repr=java, evidence=ev_3178948ec970bb0d62fc9d66a550f673a3ea51f6e58b3df1917e119d5eed2be7)
        public final String getId() {
            return this.id;
        }

// Method: getName(): java.lang.String (overload=0, repr=java, evidence=ev_13bbf983ed5b9419e86bbf244bc69949d1ef9d2046967dcf918ea43f5eb0e23b)
        public final String getName() {
            return this.name;
        }

// Method: hashCode(): int (overload=0, repr=java, evidence=ev_e00371eea6765e9b29754398bfee09f6631c2d6bca633a49ecde624180290323)
        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.html.hashCode();
        }

// Method: toString(): java.lang.String (overload=0, repr=java, evidence=ev_2ee620429ecc1b03f4ddf655dcabedd5a8ea388fdf90b485ea244a98589de590)
        public String toString() {
            return "AdCode(id=" + this.id + ", name=" + this.name + ", html=" + this.html + ')';
        }
