// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_9b612e623cb8e110e22aba7ed26c4e23cb9b6d75e5f71fa3cae5647ff524fa5d
// Class: com.lagradost.cloudstream3.utils.ApkInstaller.Companion

// Method: <init>(): void (overload=0, repr=java, evidence=ev_28cc411a4d1e307cbd9a9655169a8126624ce11cc897c911dee2b24e0504a210)
        private Companion() {
        }

// Method: <init>(kotlin.jvm.internal.DefaultConstructorMarker): void (overload=1, repr=java, evidence=ev_575388b467cc155b7e78ef329a923c63ff10a4e2faeeab84c3e410a8ed7cc313)
    /* JADX INFO: compiled from: PackageInstaller.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0018\u00010\u0005R\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/lagradost/cloudstream3/utils/ApkInstaller$Companion;", "", "<init>", "()V", "delayedInstaller", "Lcom/lagradost/cloudstream3/utils/ApkInstaller$DelayedInstaller;", "Lcom/lagradost/cloudstream3/utils/ApkInstaller;", "getDelayedInstaller", "()Lcom/lagradost/cloudstream3/utils/ApkInstaller$DelayedInstaller;", "setDelayedInstaller", "(Lcom/lagradost/cloudstream3/utils/ApkInstaller$DelayedInstaller;)V", "isReceiverRegistered", "", "TAG", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

// Method: getDelayedInstaller(): com.lagradost.cloudstream3.utils.ApkInstaller$DelayedInstaller (overload=0, repr=java, evidence=ev_632fb8992d047b71fa04f498b9391a043dbc9f577fdcf34a77a203d6c96369c0)
        public final DelayedInstaller getDelayedInstaller() {
            return ApkInstaller.delayedInstaller;
        }

// Method: setDelayedInstaller(com.lagradost.cloudstream3.utils.ApkInstaller$DelayedInstaller): void (overload=0, repr=java, evidence=ev_55967e7375ebfcb46d2d3ab5580a43bd3f9b0293ff62fad0bdffd79ec9be92ce)
        public final void setDelayedInstaller(DelayedInstaller delayedInstaller) {
            ApkInstaller.delayedInstaller = delayedInstaller;
        }
