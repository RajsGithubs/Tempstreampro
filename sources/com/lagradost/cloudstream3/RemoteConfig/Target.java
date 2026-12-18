// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_871ad8ff1986b410e9aff21ccd8ccee3af05f955add571551366421ca3a88ed6
// Class: com.lagradost.cloudstream3.RemoteConfig.Target

// --- Fields ---
// int maxVersion;
// int minVersion;
// java.lang.String platform;

// Method: <init>(int, int, java.lang.String): void (overload=0, repr=java, evidence=ev_4fc1315e454f1d465f170df578e855aa1aa57858cd56fd0f3d43c587aada9dd2)
        public Target(int i, int i2, String platform) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            this.minVersion = i;
            this.maxVersion = i2;
            this.platform = platform;
        }

// Method: component1(): int (overload=0, repr=java, evidence=ev_bc7c26ccbb60c2ca8d2b0c8c18d10b85a04aaffdfd0c15d622ce69a215c4ec2f)
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getMinVersion() {
            return this.minVersion;
        }

// Method: component2(): int (overload=0, repr=java, evidence=ev_066175ae72066c78830d149cef21ff6216e32e4783365c21c4f297e81a651d3d)
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMaxVersion() {
            return this.maxVersion;
        }

// Method: component3(): java.lang.String (overload=0, repr=java, evidence=ev_07ada74cd587bdb3c06dfc5f50e7d32110e95f93edd1855843465c1d769a8cea)
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPlatform() {
            return this.platform;
        }

// Method: copy(int, int, java.lang.String): com.lagradost.cloudstream3.RemoteConfig$Target (overload=0, repr=java, evidence=ev_9331b4ed12256301f7f069121b73fc2c43a2d69e7c7d964f23e5430b7aec96e0)
        public final Target copy(int minVersion, int maxVersion, String platform) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            return new Target(minVersion, maxVersion, platform);
        }

// Method: copy$default(com.lagradost.cloudstream3.RemoteConfig$Target, int, int, java.lang.String, int, java.lang.Object): com.lagradost.cloudstream3.RemoteConfig$Target (overload=0, repr=java, evidence=ev_aefc4bd022d4e06e2569158be94f487ce182ee28910fc246dc8015d75c874267)
        public static /* synthetic */ Target copy$default(Target target, int i, int i2, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = target.minVersion;
            }
            if ((i3 & 2) != 0) {
                i2 = target.maxVersion;
            }
            if ((i3 & 4) != 0) {
                str = target.platform;
            }
            return target.copy(i, i2, str);
        }

// Method: equals(java.lang.Object): boolean (overload=0, repr=java, evidence=ev_01375f9f2410066e5e0a14c39224b12406d6478dadb53d66b7130b55f5529d53)
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Target)) {
                return false;
            }
            Target target = (Target) other;
            return this.minVersion == target.minVersion && this.maxVersion == target.maxVersion && Intrinsics.areEqual(this.platform, target.platform);
        }

// Method: getMaxVersion(): int (overload=0, repr=java, evidence=ev_4853eff0016fc33ba8e6df300083e6d5516fa1116934e0aa5c833dd8caf6691c)
        public final int getMaxVersion() {
            return this.maxVersion;
        }

// Method: getMinVersion(): int (overload=0, repr=java, evidence=ev_a9f0a57fccfeaf88cbc0321c40c683eec8add904ded85d6557348a3b7231aa32)
        public final int getMinVersion() {
            return this.minVersion;
        }

// Method: getPlatform(): java.lang.String (overload=0, repr=java, evidence=ev_c9a505d68650d0898b6733024a5440e853e65981322d1b733c8f6db63d9dc161)
        public final String getPlatform() {
            return this.platform;
        }

// Method: hashCode(): int (overload=0, repr=java, evidence=ev_b5d1b085df6f4d438daa642b24e9be572d3fdb722a618a1fb3e4a7abb463ffd3)
        public int hashCode() {
            return (((this.minVersion * 31) + this.maxVersion) * 31) + this.platform.hashCode();
        }

// Method: matches(android.content.Context): boolean (overload=0, repr=java, evidence=ev_32b4ec59e3939559907531cbfc2faff83198f938aa750c70c09a2d7ef0c1fee3)
        public final boolean matches(Context ctx) {
            int i;
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            if (87 < this.minVersion || ((i = this.maxVersion) > 0 && 87 > i)) {
                return false;
            }
            String str = this.platform;
            if (Intrinsics.areEqual(str, "tv")) {
                return AdLockActivity.INSTANCE.isTvDevice(ctx);
            }
            return (Intrinsics.areEqual(str, HintConstants.AUTOFILL_HINT_PHONE) && AdLockActivity.INSTANCE.isTvDevice(ctx)) ? false : true;
        }

// Method: toString(): java.lang.String (overload=0, repr=java, evidence=ev_0eaf74b61e4b7e568e24b0385bb2bebd4f4d2717615cb1907d0e91222133d157)
        public String toString() {
            return "Target(minVersion=" + this.minVersion + ", maxVersion=" + this.maxVersion + ", platform=" + this.platform + ')';
        }
