// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_557cddc18e48d503d483349006fc2212fda44350850d844c580155db575420dd
// Class: com.lagradost.cloudstream3.WaveNotifyWorker.Companion

// Method: <init>(): void (overload=0, repr=java, evidence=ev_6c0ed77a47429803f315fdcdacb223a1c5d3a901fd656c3b2391dcb0ac8cd0d6)
        private Companion() {
        }

// Method: <init>(kotlin.jvm.internal.DefaultConstructorMarker): void (overload=1, repr=java, evidence=ev_45c412ae0eb8b1ed56f2feb229110f516c7c474d2c227b9373e4c4b57d3326a8)
    /* JADX INFO: compiled from: WaveNotifyWorker.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/lagradost/cloudstream3/WaveNotifyWorker$Companion;", "", "<init>", "()V", "WORK_NAME", "", "CHANNEL_ID", "PREFS", "KEY_LAST_ID", "NOTIFICATION_ID", "", "schedule", "", "context", "Landroid/content/Context;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

// Method: schedule(android.content.Context): void (overload=0, repr=java, evidence=ev_630d25fcd1b57f73b7c86ead37abf4b32b69136c8f6f839f98648a27ee636566)
        public final void schedule(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            WorkManager.INSTANCE.getInstance(context).enqueueUniquePeriodicWork("wavestream_notify", ExistingPeriodicWorkPolicy.KEEP, new PeriodicWorkRequest.Builder((Class<? extends ListenableWorker>) WaveNotifyWorker.class, 6L, TimeUnit.HOURS).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()).build());
        }
