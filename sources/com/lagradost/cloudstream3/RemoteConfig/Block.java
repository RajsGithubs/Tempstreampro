// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_cb4be0223ceedbe0c4cc33d948f231bc31c4f2ac8ba2ae6769eae28a28d9813e
// Class: com.lagradost.cloudstream3.RemoteConfig.Block

// --- Fields ---
// java.lang.String buttonText;
// java.lang.String buttonUrl;
// boolean enabled;
// java.lang.String message;
// java.lang.String title;

// Method: <init>(boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String): void (overload=0, repr=java, evidence=ev_7a5727651c2e3ed739b8cfceacad9416bb4127d56343218ed21e85de523df0ca)
        public Block(boolean z, String title, String message, String buttonText, String str) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            this.enabled = z;
            this.title = title;
            this.message = message;
            this.buttonText = buttonText;
            this.buttonUrl = str;
        }

// Method: component1(): boolean (overload=0, repr=java, evidence=ev_5e0f80f2b66407bcf73c676921dba943cf29f71c25b7db874463fa7523772ba5)
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

// Method: component2(): java.lang.String (overload=0, repr=java, evidence=ev_73ccc87046a66c46c2ee39d9229b3fe463f0a35943b935e22b7739c93448a97c)
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

// Method: component3(): java.lang.String (overload=0, repr=java, evidence=ev_62c409a18b596442c921fdef83cd73a3a38432430aa4add0c316bf9410475c56)
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

// Method: component4(): java.lang.String (overload=0, repr=java, evidence=ev_bc0c7c731324ce3d3e37aa3ad1c9b60321502e3964047c87ac955d536c85234d)
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getButtonText() {
            return this.buttonText;
        }

// Method: component5(): java.lang.String (overload=0, repr=java, evidence=ev_8f3b5ef77ff53df211678b4bd6e940ba3ca3571aa8cdafd5b4566879b786e33c)
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getButtonUrl() {
            return this.buttonUrl;
        }

// Method: copy(boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String): com.lagradost.cloudstream3.RemoteConfig$Block (overload=0, repr=java, evidence=ev_f96eb2cf919ec4df6dfdcac887ede8747de214c5855598a96a92b7ee6700ed27)
        public final Block copy(boolean enabled, String title, String message, String buttonText, String buttonUrl) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            return new Block(enabled, title, message, buttonText, buttonUrl);
        }

// Method: copy$default(com.lagradost.cloudstream3.RemoteConfig$Block, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.Object): com.lagradost.cloudstream3.RemoteConfig$Block (overload=0, repr=java, evidence=ev_c572077fa658f4a1a1f55906b19eaea2bd9e95c6642a1a0826ad7aa2ef93f593)
        public static /* synthetic */ Block copy$default(Block block, boolean z, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                z = block.enabled;
            }
            if ((i & 2) != 0) {
                str = block.title;
            }
            if ((i & 4) != 0) {
                str2 = block.message;
            }
            if ((i & 8) != 0) {
                str3 = block.buttonText;
            }
            if ((i & 16) != 0) {
                str4 = block.buttonUrl;
            }
            String str5 = str4;
            String str6 = str2;
            return block.copy(z, str, str6, str3, str5);
        }

// Method: equals(java.lang.Object): boolean (overload=0, repr=java, evidence=ev_144c9fa1a8b5de3256f9eb2959811689eba1b01c3acbf57b487fc45add145ee9)
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Block)) {
                return false;
            }
            Block block = (Block) other;
            return this.enabled == block.enabled && Intrinsics.areEqual(this.title, block.title) && Intrinsics.areEqual(this.message, block.message) && Intrinsics.areEqual(this.buttonText, block.buttonText) && Intrinsics.areEqual(this.buttonUrl, block.buttonUrl);
        }

// Method: getButtonText(): java.lang.String (overload=0, repr=java, evidence=ev_427bdb1961a274a7b20291b145bc730aa1253a35603d8a44131214263e23368e)
        public final String getButtonText() {
            return this.buttonText;
        }

// Method: getButtonUrl(): java.lang.String (overload=0, repr=java, evidence=ev_0670e5721e87ee1db911a7cb4a70158e0100d4e819d30388336c79d0c0875a1b)
        public final String getButtonUrl() {
            return this.buttonUrl;
        }

// Method: getEnabled(): boolean (overload=0, repr=java, evidence=ev_c3fcb4d32f3b9546abde4ba110acda00ffb32c1af2e8765957e42fb3f471baf1)
        public final boolean getEnabled() {
            return this.enabled;
        }

// Method: getMessage(): java.lang.String (overload=0, repr=java, evidence=ev_e23deb6aa0ca1573ea34d3c198eff5325d13f39d4597cabcd81af673dc0b2d16)
        public final String getMessage() {
            return this.message;
        }

// Method: getTitle(): java.lang.String (overload=0, repr=java, evidence=ev_e0b48fae8f372816f7b8c26031f5b5141b358f694e1e42f6cab0a61d692ae2b3)
        public final String getTitle() {
            return this.title;
        }

// Method: hashCode(): int (overload=0, repr=java, evidence=ev_c04801364bbb223a41833b94134a6455ddb13a0a99260a459e5871edc0e9cb1f)
        public int hashCode() {
            int iM = ((((((NextAiring$$ExternalSyntheticBackport0.m(this.enabled) * 31) + this.title.hashCode()) * 31) + this.message.hashCode()) * 31) + this.buttonText.hashCode()) * 31;
            String str = this.buttonUrl;
            return iM + (str == null ? 0 : str.hashCode());
        }

// Method: toString(): java.lang.String (overload=0, repr=java, evidence=ev_f40d1c5fb7d2c72a21dc818f880ae9288097a8bdfbb56277e8c49a9d0533a7d2)
        public String toString() {
            return "Block(enabled=" + this.enabled + ", title=" + this.title + ", message=" + this.message + ", buttonText=" + this.buttonText + ", buttonUrl=" + this.buttonUrl + ')';
        }
