// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_bcece497081341bb68cd626846ae85c0f9e416824d3bd5319e02d537f7a42e24
// Class: com.lagradost.cloudstream3.RemoteConfig.Update

// --- Fields ---
// java.lang.String apkUrl;
// java.util.List<java.lang.String> apkUrls;
// java.lang.String changelog;
// int minVersionCode;
// int rolloutPercent;
// java.lang.String sha256;
// long size;
// int versionCode;
// java.lang.String versionName;

// Method: <init>(int, java.lang.String, int, java.lang.String, java.util.List<java.lang.String>, java.lang.String, long, java.lang.String, int): void (overload=0, repr=java, evidence=ev_514aee27b8bac916ae1c73cf8a6374cdadbe40f64a03b211d155cbef6143fd5d)
        public Update(int i, String versionName, int i2, String str, List<String> apkUrls, String sha256, long j, String changelog, int i3) {
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            Intrinsics.checkNotNullParameter(apkUrls, "apkUrls");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            Intrinsics.checkNotNullParameter(changelog, "changelog");
            this.versionCode = i;
            this.versionName = versionName;
            this.minVersionCode = i2;
            this.apkUrl = str;
            this.apkUrls = apkUrls;
            this.sha256 = sha256;
            this.size = j;
            this.changelog = changelog;
            this.rolloutPercent = i3;
        }

// Method: component1(): int (overload=0, repr=java, evidence=ev_15fe4414102006cfb57c62fd1cb81551ec4c440733466fd4c57623d2029aa5bc)
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getVersionCode() {
            return this.versionCode;
        }

// Method: component2(): java.lang.String (overload=0, repr=java, evidence=ev_accbdbda1834d69e7f563761cc875a76cbf2ed9606b85564c5aa4324477ffc1d)
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getVersionName() {
            return this.versionName;
        }

// Method: component3(): int (overload=0, repr=java, evidence=ev_02b589f6c55eceefa1226755ef93c17e8fef359e96981441317febf1d1745863)
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getMinVersionCode() {
            return this.minVersionCode;
        }

// Method: component4(): java.lang.String (overload=0, repr=java, evidence=ev_c8981bf36c21adb2d027481521cc58c3052d211bedda95a6572ae7bcfcd57260)
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getApkUrl() {
            return this.apkUrl;
        }

// Method: component5(): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_de4c4dde9b654e02f4947b71ad5dfbe667052550ab5a7d1f9b043eb14e6ab46c)
        public final List<String> component5() {
            return this.apkUrls;
        }

// Method: component6(): java.lang.String (overload=0, repr=java, evidence=ev_87e3d184491eaf1f465d72489b3de05cfe36ff029a9c0e90bf4654ca5a1068de)
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getSha256() {
            return this.sha256;
        }

// Method: component7(): long (overload=0, repr=java, evidence=ev_2e138a1dad24513ff156d68d8dec148e687121c8c952f65762d0e284835e656c)
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final long getSize() {
            return this.size;
        }

// Method: component8(): java.lang.String (overload=0, repr=java, evidence=ev_e488933f207a9b8d26f2d6bccc64b3fc7895d642644eb6424015cd447578c8f8)
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getChangelog() {
            return this.changelog;
        }

// Method: component9(): int (overload=0, repr=java, evidence=ev_d702c4570a8b4f6cfdcdce54d8feb36ce17f5f8a57485b9514f572168cf6de3d)
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getRolloutPercent() {
            return this.rolloutPercent;
        }

// Method: copy(int, java.lang.String, int, java.lang.String, java.util.List<java.lang.String>, java.lang.String, long, java.lang.String, int): com.lagradost.cloudstream3.RemoteConfig$Update (overload=0, repr=java, evidence=ev_264a3701833d9a2f3ae1c7009a4eb51af903889b78d9d8bb99ce09e71c9ed2c3)
        public final Update copy(int versionCode, String versionName, int minVersionCode, String apkUrl, List<String> apkUrls, String sha256, long size, String changelog, int rolloutPercent) {
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            Intrinsics.checkNotNullParameter(apkUrls, "apkUrls");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            Intrinsics.checkNotNullParameter(changelog, "changelog");
            return new Update(versionCode, versionName, minVersionCode, apkUrl, apkUrls, sha256, size, changelog, rolloutPercent);
        }

// Method: copy$default(com.lagradost.cloudstream3.RemoteConfig$Update, int, java.lang.String, int, java.lang.String, java.util.List, java.lang.String, long, java.lang.String, int, int, java.lang.Object): com.lagradost.cloudstream3.RemoteConfig$Update (overload=0, repr=java, evidence=ev_9ce363ab76361eb410fe4b2a762c0bc646b4e98722fcd3b1b10a7197eef59d6d)
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Update copy$default(Update update, int i, String str, int i2, String str2, List list, String str3, long j, String str4, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = update.versionCode;
            }
            if ((i4 & 2) != 0) {
                str = update.versionName;
            }
            if ((i4 & 4) != 0) {
                i2 = update.minVersionCode;
            }
            if ((i4 & 8) != 0) {
                str2 = update.apkUrl;
            }
            if ((i4 & 16) != 0) {
                list = update.apkUrls;
            }
            if ((i4 & 32) != 0) {
                str3 = update.sha256;
            }
            if ((i4 & 64) != 0) {
                j = update.size;
            }
            if ((i4 & 128) != 0) {
                str4 = update.changelog;
            }
            if ((i4 & 256) != 0) {
                i3 = update.rolloutPercent;
            }
            long j2 = j;
            List list2 = list;
            String str5 = str3;
            int i5 = i2;
            String str6 = str2;
            return update.copy(i, str, i5, str6, list2, str5, j2, str4, i3);
        }

// Method: equals(java.lang.Object): boolean (overload=0, repr=java, evidence=ev_1d61cdb5f90fea4ba900c2ef5b1d664c2781178d56073be185a2fd71ae8c49a9)
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Update)) {
                return false;
            }
            Update update = (Update) other;
            return this.versionCode == update.versionCode && Intrinsics.areEqual(this.versionName, update.versionName) && this.minVersionCode == update.minVersionCode && Intrinsics.areEqual(this.apkUrl, update.apkUrl) && Intrinsics.areEqual(this.apkUrls, update.apkUrls) && Intrinsics.areEqual(this.sha256, update.sha256) && this.size == update.size && Intrinsics.areEqual(this.changelog, update.changelog) && this.rolloutPercent == update.rolloutPercent;
        }

// Method: getApkUrl(): java.lang.String (overload=0, repr=java, evidence=ev_9781a2525eec6963fa7f63aa6e97b4df1091e0b11633047d7c2159f5af020892)
        public final String getApkUrl() {
            return this.apkUrl;
        }

// Method: getApkUrls(): java.util.List<java.lang.String> (overload=0, repr=java, evidence=ev_96f692737785ea3f295b1a9aafdea315b7d4cdc09bec390721690966f38d3a83)
        public final List<String> getApkUrls() {
            return this.apkUrls;
        }

// Method: getChangelog(): java.lang.String (overload=0, repr=java, evidence=ev_0238633aa2e4da3e465f0c80814c8f201737a02a72c5db6550d7e3543bc6a057)
        public final String getChangelog() {
            return this.changelog;
        }

// Method: getMinVersionCode(): int (overload=0, repr=java, evidence=ev_1862e0de65f201d66545d75b4d3cf19304262230e271ce673f09ee9c64c90ccb)
        public final int getMinVersionCode() {
            return this.minVersionCode;
        }

// Method: getRolloutPercent(): int (overload=0, repr=java, evidence=ev_407368d46842e40449b7937f1812494b0cecc63275cbc125ca016d621151dce1)
        public final int getRolloutPercent() {
            return this.rolloutPercent;
        }

// Method: getSha256(): java.lang.String (overload=0, repr=java, evidence=ev_0e46b46e871d18dba3705a35c955b6df91a4fd1c3349b00ecc5acbd4e29931ca)
        public final String getSha256() {
            return this.sha256;
        }

// Method: getSize(): long (overload=0, repr=java, evidence=ev_b0f2c0d042d38f553705e23227c2759a68e62bb1338304a7bd45f575e64b08a7)
        public final long getSize() {
            return this.size;
        }

// Method: getVersionCode(): int (overload=0, repr=java, evidence=ev_54a820dd1390ddca77b5c16a1919c6b3b2643f5de1f6f3596db71294083f53d3)
        public final int getVersionCode() {
            return this.versionCode;
        }

// Method: getVersionName(): java.lang.String (overload=0, repr=java, evidence=ev_e26d2711f543eab00515f3c8ab516d3bedc9f8d38a2920bb6810ca4a61a1d8c0)
        public final String getVersionName() {
            return this.versionName;
        }

// Method: hashCode(): int (overload=0, repr=java, evidence=ev_49c0c0f6126becd0f92441498c70ce2ee035cb43c72fe3d6be0744404a1d3575)
        public int hashCode() {
            int iHashCode = ((((this.versionCode * 31) + this.versionName.hashCode()) * 31) + this.minVersionCode) * 31;
            String str = this.apkUrl;
            return ((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.apkUrls.hashCode()) * 31) + this.sha256.hashCode()) * 31) + NextAiring$$ExternalSyntheticBackport0.m(this.size)) * 31) + this.changelog.hashCode()) * 31) + this.rolloutPercent;
        }

// Method: toString(): java.lang.String (overload=0, repr=java, evidence=ev_7236f5de64a9bdb4a817ea670f16fd11bc34c6e29836eb9b1f6524d3fc53bd0f)
        public String toString() {
            return "Update(versionCode=" + this.versionCode + ", versionName=" + this.versionName + ", minVersionCode=" + this.minVersionCode + ", apkUrl=" + this.apkUrl + ", apkUrls=" + this.apkUrls + ", sha256=" + this.sha256 + ", size=" + this.size + ", changelog=" + this.changelog + ", rolloutPercent=" + this.rolloutPercent + ')';
        }
