// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_cd0cffbac6346b37e7831353ee66fbb400065092b65fe0f95df84ce4739a219d
// Class: com.lagradost.cloudstream3.RemoteConfig.ErrorHelp

// --- Fields ---
// java.lang.String buttonText;
// java.lang.String buttonUrl;
// boolean enabled;
// java.lang.String message;
// boolean report;

// Method: <init>(boolean, java.lang.String, java.lang.String, java.lang.String, boolean): void (overload=0, repr=java, evidence=ev_c3d492c5b07355077a17b2ee24cf26f7d158a88dc27580aa96f504d7ba563de7)
        public ErrorHelp(boolean z, String message, String buttonText, String str, boolean z2) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            this.enabled = z;
            this.message = message;
            this.buttonText = buttonText;
            this.buttonUrl = str;
            this.report = z2;
        }

// Method: component1(): boolean (overload=0, repr=java, evidence=ev_439c25482bc702c26dd4d9beda13d75f33f76634a6940fab468706725f12e97a)
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

// Method: component2(): java.lang.String (overload=0, repr=java, evidence=ev_acd44ac569e6995f30fadc9e09ed50299944aa0e2d0a7b7aacc1770f7c70d03e)
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

// Method: component3(): java.lang.String (overload=0, repr=java, evidence=ev_4cb7a873cbd1676a194cc3088b78b770188ce3044372623bfeddf3786b60d853)
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getButtonText() {
            return this.buttonText;
        }

// Method: component4(): java.lang.String (overload=0, repr=java, evidence=ev_7083e04ec8205f9c719194f73bc03d40af35127f0a2d7650321f871c5bc4a918)
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getButtonUrl() {
            return this.buttonUrl;
        }

// Method: component5(): boolean (overload=0, repr=java, evidence=ev_1eb8d0df2c091e67366f178cd9af93e0d1d327851a7f3eb4317110761e9ab1a4)
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getReport() {
            return this.report;
        }

// Method: copy(boolean, java.lang.String, java.lang.String, java.lang.String, boolean): com.lagradost.cloudstream3.RemoteConfig$ErrorHelp (overload=0, repr=java, evidence=ev_c155a5bd4a2e2545d6a5a6e04a83b209d72330043de9087a23bc1390cd9949e0)
        public final ErrorHelp copy(boolean enabled, String message, String buttonText, String buttonUrl, boolean report) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            return new ErrorHelp(enabled, message, buttonText, buttonUrl, report);
        }

// Method: copy$default(com.lagradost.cloudstream3.RemoteConfig$ErrorHelp, boolean, java.lang.String, java.lang.String, java.lang.String, boolean, int, java.lang.Object): com.lagradost.cloudstream3.RemoteConfig$ErrorHelp (overload=0, repr=java, evidence=ev_1e83917d8b45048b5f4459ea2633fc4ff71ac8e43c9edaa22e07c488b384e510)
        public static /* synthetic */ ErrorHelp copy$default(ErrorHelp errorHelp, boolean z, String str, String str2, String str3, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = errorHelp.enabled;
            }
            if ((i & 2) != 0) {
                str = errorHelp.message;
            }
            if ((i & 4) != 0) {
                str2 = errorHelp.buttonText;
            }
            if ((i & 8) != 0) {
                str3 = errorHelp.buttonUrl;
            }
            if ((i & 16) != 0) {
                z2 = errorHelp.report;
            }
            boolean z3 = z2;
            String str4 = str2;
            return errorHelp.copy(z, str, str4, str3, z3);
        }

// Method: equals(java.lang.Object): boolean (overload=0, repr=java, evidence=ev_178a841c54a2af1bcb2485038896dd5ba928c49f0f00fddd86aa04ad05618566)
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorHelp)) {
                return false;
            }
            ErrorHelp errorHelp = (ErrorHelp) other;
            return this.enabled == errorHelp.enabled && Intrinsics.areEqual(this.message, errorHelp.message) && Intrinsics.areEqual(this.buttonText, errorHelp.buttonText) && Intrinsics.areEqual(this.buttonUrl, errorHelp.buttonUrl) && this.report == errorHelp.report;
        }

// Method: getButtonText(): java.lang.String (overload=0, repr=java, evidence=ev_69dd7514d77dd363fc7f243d697813c43c83047ad21da89b0393d84905d8dfa5)
        public final String getButtonText() {
            return this.buttonText;
        }

// Method: getButtonUrl(): java.lang.String (overload=0, repr=java, evidence=ev_9ecaedf8c789ea815d7726a8a7cea38c5c80c85aabc986dcd22b2fae87c72160)
        public final String getButtonUrl() {
            return this.buttonUrl;
        }

// Method: getEnabled(): boolean (overload=0, repr=java, evidence=ev_ec7f7d5c23e70737f9d2a12885bd39b3062ab208f0da8a22e1f113c5c00dd13e)
        public final boolean getEnabled() {
            return this.enabled;
        }

// Method: getMessage(): java.lang.String (overload=0, repr=java, evidence=ev_34c32b6d446244323841a419df1dfaf505a215baff2014ba619fd908b31e7229)
        public final String getMessage() {
            return this.message;
        }

// Method: getReport(): boolean (overload=0, repr=java, evidence=ev_464222e76172e3c6379249d455556afe81dfb725e2a04ff7035df28cf9cb5b36)
        public final boolean getReport() {
            return this.report;
        }

// Method: hashCode(): int (overload=0, repr=java, evidence=ev_50664359fe672d7c5703d53809b561fd0df9a3323e8646441e970bbb65b0d02e)
        public int hashCode() {
            int iM = ((((NextAiring$$ExternalSyntheticBackport0.m(this.enabled) * 31) + this.message.hashCode()) * 31) + this.buttonText.hashCode()) * 31;
            String str = this.buttonUrl;
            return ((iM + (str == null ? 0 : str.hashCode())) * 31) + NextAiring$$ExternalSyntheticBackport0.m(this.report);
        }

// Method: toString(): java.lang.String (overload=0, repr=java, evidence=ev_05b0289abbe5136ec7c9e3162c3404a67f7f5c3a29a4b5a160fea2d2d973d27c)
        public String toString() {
            return "ErrorHelp(enabled=" + this.enabled + ", message=" + this.message + ", buttonText=" + this.buttonText + ", buttonUrl=" + this.buttonUrl + ", report=" + this.report + ')';
        }
