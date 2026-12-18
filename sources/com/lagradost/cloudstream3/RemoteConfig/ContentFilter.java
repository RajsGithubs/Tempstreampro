// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_9a8f59d67d9e5d1a0c74f5d444ed637156b8ae0c32388ea822779ab7e5079ef8
// Class: com.lagradost.cloudstream3.RemoteConfig.ContentFilter

// --- Fields ---
// boolean defaultHideAdult;
// java.util.List<java.lang.String> rowKeywords;
// java.util.List<java.lang.String> titleKeywords;

// Method: <init>(boolean, java.util.List<java.lang.String>, java.util.List<java.lang.String>): void (overload=0, repr=java, evidence=ev_11bfa892183386e94f6551031a70f8fa5e3daef363e5d1585c52086208f40d8b)
        public ContentFilter(boolean z, List<String> rowKeywords, List<String> titleKeywords) {
            Intrinsics.checkNotNullParameter(rowKeywords, "rowKeywords");
            Intrinsics.checkNotNullParameter(titleKeywords, "titleKeywords");
            this.defaultHideAdult = z;
            this.rowKeywords = rowKeywords;
            this.titleKeywords = titleKeywords;
        }

// Method: component1(): boolean (overload=0, repr=java, evidence=ev_a7ca910b158ffb9d0e61a86dcac8039b138226b885c8bd6ab8638c7346c55a37)
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getDefaultHideAdult() {
            return this.defaultHideAdult;
        }

// Method: component2(): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_cbccfb060e3f9446d6e79a9535dd2dbe9c8af64175db0f9ffbdf73fddf2ce5e5)
        public final List<String> component2() {
            return this.rowKeywords;
        }

// Method: component3(): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_d78c6dd7160bb337e20cce7fc13a735ce5321fe4ee59a72d426d4760cb12b24e)
        public final List<String> component3() {
            return this.titleKeywords;
        }

// Method: copy(boolean, java.util.List<java.lang.String>, java.util.List<java.lang.String>): com.lagradost.cloudstream3.RemoteConfig$ContentFilter (overload=0, repr=java, evidence=ev_1931477bf89287260922265f804dbea22b5af819b531784ab348a9b1d1051c7a)
        public final ContentFilter copy(boolean defaultHideAdult, List<String> rowKeywords, List<String> titleKeywords) {
            Intrinsics.checkNotNullParameter(rowKeywords, "rowKeywords");
            Intrinsics.checkNotNullParameter(titleKeywords, "titleKeywords");
            return new ContentFilter(defaultHideAdult, rowKeywords, titleKeywords);
        }

// Method: copy$default(com.lagradost.cloudstream3.RemoteConfig$ContentFilter, boolean, java.util.List, java.util.List, int, java.lang.Object): com.lagradost.cloudstream3.RemoteConfig$ContentFilter (overload=0, repr=java, evidence=ev_0520c1437cfe1f66da3c5fcc505ef3597ec38b4094cac9789072308adb8305b3)
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ContentFilter copy$default(ContentFilter contentFilter, boolean z, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = contentFilter.defaultHideAdult;
            }
            if ((i & 2) != 0) {
                list = contentFilter.rowKeywords;
            }
            if ((i & 4) != 0) {
                list2 = contentFilter.titleKeywords;
            }
            return contentFilter.copy(z, list, list2);
        }

// Method: equals(java.lang.Object): boolean (overload=0, repr=java, evidence=ev_2c3a339b407283cf462881c63982e51cd6f905d7f40836d8e955fb54f94449a5)
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContentFilter)) {
                return false;
            }
            ContentFilter contentFilter = (ContentFilter) other;
            return this.defaultHideAdult == contentFilter.defaultHideAdult && Intrinsics.areEqual(this.rowKeywords, contentFilter.rowKeywords) && Intrinsics.areEqual(this.titleKeywords, contentFilter.titleKeywords);
        }

// Method: getDefaultHideAdult(): boolean (overload=0, repr=java, evidence=ev_0be03e94628d4cda1ce792e4aae6fe91388a29e8fcfc3c3f62758a55377ca937)
        public final boolean getDefaultHideAdult() {
            return this.defaultHideAdult;
        }

// Method: getRowKeywords(): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_5aa031db380136d41ac1d575c6681fd2d60dd298ab722d046e4494ce612cf50c)
        public final List<String> getRowKeywords() {
            return this.rowKeywords;
        }

// Method: getTitleKeywords(): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_cd2be5acd707df63c780448c06ca9696fb3b8011a97882c64a3c7d2a08ff4cad)
        public final List<String> getTitleKeywords() {
            return this.titleKeywords;
        }

// Method: hashCode(): int (overload=0, repr=java, evidence=ev_c8ab32848e3f218ac2954fbaa73f364d14a77dab0457f11ccedb2af6f89dae8d)
        public int hashCode() {
            return (((NextAiring$$ExternalSyntheticBackport0.m(this.defaultHideAdult) * 31) + this.rowKeywords.hashCode()) * 31) + this.titleKeywords.hashCode();
        }

// Method: toString(): java.lang.String (overload=0, repr=java, evidence=ev_04ae9a58bf1d3c82d6ed340228acdfd26b474332d0fc9dda232559d26e6b0be7)
        public String toString() {
            return "ContentFilter(defaultHideAdult=" + this.defaultHideAdult + ", rowKeywords=" + this.rowKeywords + ", titleKeywords=" + this.titleKeywords + ')';
        }
