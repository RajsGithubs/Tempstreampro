// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_52265a196dc7ad96de7eadc07347b23d0e26242e90aa685bd4a7ee902a8b442d
// Class: com.lagradost.cloudstream3.RemoteConfig.DefaultSetting

// --- Fields ---
// java.lang.String key;
// java.lang.String type;
// java.lang.Object value;

// Method: <init>(java.lang.String, java.lang.String, java.lang.Object): void (overload=0, repr=java, evidence=ev_68d0adede1446a11da8baa60db9e396cd35ec86177ed2a0ff666bfe57b40e195)
        public DefaultSetting(String key, String type, Object value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(value, "value");
            this.key = key;
            this.type = type;
            this.value = value;
        }

// Method: component1(): java.lang.String (overload=0, repr=java, evidence=ev_cbf12fd4396c8aec9d2f454845deb0e3e3eee02561267d0122d8855239d92347)
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

// Method: component2(): java.lang.String (overload=0, repr=java, evidence=ev_285dbcf6b2391200ac8bc63a9e88653e01318d21d01dd120b0772ae97753d0c7)
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

// Method: component3(): java.lang.Object (overload=0, repr=java, evidence=ev_b97608bb4a28078b9c8879afe2177b549eebb13759d5f6f69ed02d12e152489d)
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Object getValue() {
            return this.value;
        }

// Method: copy(java.lang.String, java.lang.String, java.lang.Object): com.lagradost.cloudstream3.RemoteConfig$DefaultSetting (overload=0, repr=java, evidence=ev_7e6e6f0600d4e75ad0ffe090cd4517bb8b8d4842bb5ef7480c413e0ff6201ca0)
        public final DefaultSetting copy(String key, String type, Object value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(value, "value");
            return new DefaultSetting(key, type, value);
        }

// Method: copy$default(com.lagradost.cloudstream3.RemoteConfig$DefaultSetting, java.lang.String, java.lang.String, java.lang.Object, int, java.lang.Object): com.lagradost.cloudstream3.RemoteConfig$DefaultSetting (overload=0, repr=java, evidence=ev_399c7e02d8ba064089d50dc0d4127dae785823aea3b8ffa8c343888d3ad45326)
        public static /* synthetic */ DefaultSetting copy$default(DefaultSetting defaultSetting, String str, String str2, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                str = defaultSetting.key;
            }
            if ((i & 2) != 0) {
                str2 = defaultSetting.type;
            }
            if ((i & 4) != 0) {
                obj = defaultSetting.value;
            }
            return defaultSetting.copy(str, str2, obj);
        }

// Method: equals(java.lang.Object): boolean (overload=0, repr=java, evidence=ev_f81869723ae9376336bb1ff8de5402752da7d6973ae5d98b452fad15d9723261)
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DefaultSetting)) {
                return false;
            }
            DefaultSetting defaultSetting = (DefaultSetting) other;
            return Intrinsics.areEqual(this.key, defaultSetting.key) && Intrinsics.areEqual(this.type, defaultSetting.type) && Intrinsics.areEqual(this.value, defaultSetting.value);
        }

// Method: getKey(): java.lang.String (overload=0, repr=java, evidence=ev_0e08c38ac36c3d1d96b9c6a395c5ec68f467b3b0cf17dfa39abaec71544b8aa4)
        public final String getKey() {
            return this.key;
        }

// Method: getType(): java.lang.String (overload=0, repr=java, evidence=ev_13d6207c7282a6401ae68f0834f3eaa7da466938c466887a42f0eb48faefb253)
        public final String getType() {
            return this.type;
        }

// Method: getValue(): java.lang.Object (overload=0, repr=java, evidence=ev_bf5af16914c152da812e6ecde735a05503efdeb51a52773f82aa4248143db997)
        public final Object getValue() {
            return this.value;
        }

// Method: hashCode(): int (overload=0, repr=java, evidence=ev_f9f7e33d95668b35132bd51cfec910b281c5915b53233fbd9e4ee48bb42d66cd)
        public int hashCode() {
            return (((this.key.hashCode() * 31) + this.type.hashCode()) * 31) + this.value.hashCode();
        }

// Method: toString(): java.lang.String (overload=0, repr=java, evidence=ev_9b1931d717be2591acc8eda9cad02f08a0fd9ca80a2116841574707bcf845239)
        public String toString() {
            return "DefaultSetting(key=" + this.key + ", type=" + this.type + ", value=" + this.value + ')';
        }
