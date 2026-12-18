// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_e752e8af9243cf2aa4bb4d21328bd1bffad708e77a4cad67bbc67e93af765c5a
// Class: com.lagradost.cloudstream3.OwnedDialog

// --- Fields ---
// androidx.appcompat.app.AlertDialog dialog;
// java.lang.ref.WeakReference<android.app.Activity> owner;

// Method: <init>(androidx.appcompat.app.AlertDialog, android.app.Activity): void (overload=0, repr=java, evidence=ev_17e4543a361d283bff775d4a6619fbc667c56d35df593d0dbecf99ead04baeb9)
    public OwnedDialog(AlertDialog dialog, Activity activity) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.dialog = dialog;
        this.owner = new WeakReference<>(activity);
    }

// Method: dismiss(): void (overload=0, repr=java, evidence=ev_3aaf6ed3c588b71bb33732b9af6b242e3b8f161060b6247c2e395e28870c2b44)
    public final void dismiss() {
        try {
            Result.Companion companion = Result.INSTANCE;
            OwnedDialog ownedDialog = this;
            this.dialog.dismiss();
            Result.m9002constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9002constructorimpl(ResultKt.createFailure(th));
        }
    }

// Method: isLiveFor(android.app.Activity): boolean (overload=0, repr=java, evidence=ev_63c2cb95c62ed86f481df4fb5217455001dea3cdacbcb8f068479209d2c2455d)
    public final boolean isLiveFor(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.owner.get() == activity && !activity.isFinishing() && !activity.isDestroyed() && this.dialog.isShowing();
    }
