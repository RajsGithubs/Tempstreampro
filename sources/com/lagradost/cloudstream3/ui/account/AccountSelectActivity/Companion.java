// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_12e237a908e58f5247edda36fed09d66c3ee41d1e6bb84bb6888cba1a7419f2a
// Class: com.lagradost.cloudstream3.ui.account.AccountSelectActivity.Companion

// Method: <init>(): void (overload=0, repr=java, evidence=ev_0147bbe2dcf2434e1a2f8654d0baecf385c1b527363fb80a3c293570d5da0c08)
        private Companion() {
        }

// Method: <init>(kotlin.jvm.internal.DefaultConstructorMarker): void (overload=1, repr=java, evidence=ev_52e35cc3cff2493019688e7ec4ad3fa3939bb4b401b1c43989c0adba4075e03c)
    /* JADX INFO: compiled from: AccountSelectActivity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/lagradost/cloudstream3/ui/account/AccountSelectActivity$Companion;", "", "<init>", "()V", "hasLoggedIn", "", "getHasLoggedIn", "()Z", "setHasLoggedIn", "(Z)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

// Method: getHasLoggedIn(): boolean (overload=0, repr=java, evidence=ev_e9096c7ef5d256353192d8737336ab1f246d47ebe2ab54d52ea9dd3de925cefe)
        public final boolean getHasLoggedIn() {
            return AccountSelectActivity.hasLoggedIn;
        }

// Method: setHasLoggedIn(boolean): void (overload=0, repr=java, evidence=ev_59250a414d10ef10bd7f73e51d032806a8fb3a4dbca77fb0beeda3c69d39854c)
        public final void setHasLoggedIn(boolean z) {
            AccountSelectActivity.hasLoggedIn = z;
        }
