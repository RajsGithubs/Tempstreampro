// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_ac5a6e1e3da82996a9efa806ebdaa5743cd58ff79dde58d41a3bdcf002561099
// Class: com.lagradost.cloudstream3.RemoteConfig.AdPlacement

// --- Fields ---
// boolean enabled;
// int every;
// java.lang.String network;

// Method: <init>(boolean, int, java.lang.String): void (overload=0, repr=java, evidence=ev_53c80f42bb4f41b9f589b357ed4692999f7ff7152b0885b9deb2d09c5be26d77)
        public AdPlacement(boolean z, int i, String network) {
            Intrinsics.checkNotNullParameter(network, "network");
            this.enabled = z;
            this.every = i;
            this.network = network;
        }

// Method: component1(): boolean (overload=0, repr=java, evidence=ev_70802efe71edd535d5b36da7ab610e5ed06c495b0f7f613bf440b4a909375a41)
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

// Method: component2(): int (overload=0, repr=java, evidence=ev_a7e47105a58c91a65c99fdb869698894aaf5c8209c636ce09287e00337ac3f64)
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getEvery() {
            return this.every;
        }

// Method: component3(): java.lang.String (overload=0, repr=java, evidence=ev_ee68ce0b8b9c1cefa50b01c4da1894a2716517658d6cc47f7a9cb8008177fe48)
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getNetwork() {
            return this.network;
        }

// Method: copy(boolean, int, java.lang.String): com.lagradost.cloudstream3.RemoteConfig$AdPlacement (overload=0, repr=java, evidence=ev_a06763d201a1d152aaea28e339730fccdcda170f684294554b0f2f78af29dc48)
        public final AdPlacement copy(boolean enabled, int every, String network) {
            Intrinsics.checkNotNullParameter(network, "network");
            return new AdPlacement(enabled, every, network);
        }

// Method: copy$default(com.lagradost.cloudstream3.RemoteConfig$AdPlacement, boolean, int, java.lang.String, int, java.lang.Object): com.lagradost.cloudstream3.RemoteConfig$AdPlacement (overload=0, repr=java, evidence=ev_f79dca6eadfe9dbb558bc5f4af267125ee6feabbfdb1592be0fb1d3110453090)
        public static /* synthetic */ AdPlacement copy$default(AdPlacement adPlacement, boolean z, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = adPlacement.enabled;
            }
            if ((i2 & 2) != 0) {
                i = adPlacement.every;
            }
            if ((i2 & 4) != 0) {
                str = adPlacement.network;
            }
            return adPlacement.copy(z, i, str);
        }

// Method: equals(java.lang.Object): boolean (overload=0, repr=java, evidence=ev_a5d780caa63a0748ddc23b6c7710abeb75f94a36c4cee01b7baf2e7893c6cdd9)
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdPlacement)) {
                return false;
            }
            AdPlacement adPlacement = (AdPlacement) other;
            return this.enabled == adPlacement.enabled && this.every == adPlacement.every && Intrinsics.areEqual(this.network, adPlacement.network);
        }

// Method: getEnabled(): boolean (overload=0, repr=java, evidence=ev_f159ba7c35360f9d322c6b906dfd7f8feebd22c412b38b0b7ca1d6718de98397)
        public final boolean getEnabled() {
            return this.enabled;
        }

// Method: getEvery(): int (overload=0, repr=java, evidence=ev_ba69e4258dbd6ac52c4b388cdb0c746ce91f22a5669974d144ce3a65cdf96036)
        public final int getEvery() {
            return this.every;
        }

// Method: getNetwork(): java.lang.String (overload=0, repr=java, evidence=ev_cb373a968621793c4ad9d718f2a71f8d78b446fcbd7f57bc0a16fc288bcfa7ff)
        public final String getNetwork() {
            return this.network;
        }

// Method: hashCode(): int (overload=0, repr=java, evidence=ev_56b78eedca6572612a2ed7c2a0b4e9d5764235c84d669dc8bf936284bf5362bd)
        public int hashCode() {
            return (((NextAiring$$ExternalSyntheticBackport0.m(this.enabled) * 31) + this.every) * 31) + this.network.hashCode();
        }

// Method: toString(): java.lang.String (overload=0, repr=java, evidence=ev_2d10672f98cd291bc18636e96b74f50b6a28dd76abac8ef73a0b88cedfec2021)
        public String toString() {
            return "AdPlacement(enabled=" + this.enabled + ", every=" + this.every + ", network=" + this.network + ')';
        }
