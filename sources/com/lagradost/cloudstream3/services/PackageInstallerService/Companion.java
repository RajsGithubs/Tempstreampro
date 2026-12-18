// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_3475d127918a4217216e621497fb119d1b45f991bb91ea0f9240536dc9fe56f1
// Class: com.lagradost.cloudstream3.services.PackageInstallerService.Companion

// Method: <init>(): void (overload=0, repr=java, evidence=ev_2bfd2a19b0cb496a4075c4e4e7376839c88705ab9cf78c043d0374838541eba8)
        private Companion() {
        }

// Method: <init>(kotlin.jvm.internal.DefaultConstructorMarker): void (overload=1, repr=java, evidence=ev_4943cee5520368791bc2589c3aeb4238377ec7a24864aade8ae5b719f522bd1d)
    /* JADX INFO: compiled from: PackageInstallerService.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/lagradost/cloudstream3/services/PackageInstallerService$Companion;", "", "<init>", "()V", PackageInstallerService.EXTRA_URL, "", "UPDATE_CHANNEL_ID", "UPDATE_CHANNEL_NAME", "UPDATE_CHANNEL_DESCRIPTION", "UPDATE_NOTIFICATION_ID", "", "getIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "url", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

// Method: getIntent(android.content.Context, java.lang.String): android.content.Intent (overload=0, repr=java, evidence=ev_0997e97eea778f9dbd44fda087e926418d955572f6ae48f8b892918a430068e1)
        public final Intent getIntent(Context context, String url) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            Intent intentPutExtra = new Intent(context, (Class<?>) PackageInstallerService.class).putExtra(PackageInstallerService.EXTRA_URL, url);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }
