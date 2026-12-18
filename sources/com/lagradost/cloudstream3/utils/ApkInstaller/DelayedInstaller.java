// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_aee3064663950c1c44744cd957bf808cc4413636ab9775166273c7484d629e77
// Class: com.lagradost.cloudstream3.utils.ApkInstaller.DelayedInstaller

// android.content.IntentSender intent;
// android.content.pm.PackageInstaller$Session session;
// com.lagradost.cloudstream3.utils.ApkInstaller this$0;

// Method: <init>(com.lagradost.cloudstream3.utils.ApkInstaller, android.content.pm.PackageInstaller$Session, android.content.IntentSender): void (overload=0, repr=java, evidence=ev_edcaba8f1ae12082479b6492e66c049baa0d4ec5c8dc9f4dbe8d3a12a78d48c0)
        public DelayedInstaller(ApkInstaller apkInstaller, PackageInstaller.Session session, IntentSender intent) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(intent, "intent");
            this.this$0 = apkInstaller;
            this.session = session;
            this.intent = intent;
        }

// Method: startInstallation(): boolean (overload=0, repr=java, evidence=ev_0c99770b53233434cb36fb32e4c65b2572cb06c9c0c942ef91d5167a26303e02)
        public final boolean startInstallation() {
            boolean z;
            try {
                this.session.commit(this.intent);
                z = true;
            } catch (Exception e) {
                ArchComponentExtKt.logError(e);
                z = false;
            }
            ApkInstaller.INSTANCE.setDelayedInstaller(null);
            return z;
        }
