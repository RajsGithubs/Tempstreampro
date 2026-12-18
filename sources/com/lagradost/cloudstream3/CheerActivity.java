// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_3a56e768d04278607ca3d128761c95ea8ff4fe11415e8aee2ce3e94b6642d027
// Class: com.lagradost.cloudstream3.CheerActivity

// Method: <init>(): void (overload=0, repr=smali, evidence=ev_34c5c8870dfdb5989d08805ccde469c44c8b3598789b6f85918097c5c7e256c3)
.method public constructor <init>()V
    .registers 1

    .line 11
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    return-void
.end method

// Method: goToMain(): void (overload=0, repr=java, evidence=ev_8a932313d6933ef5cffeb42999a87b1f1096a58f82a85ab184bfff4424a9b721)
    /* JADX INFO: Access modifiers changed from: private */
    public final void goToMain() {
        startActivity(new Intent(this, (Class<?>) AccountSelectActivity.class).addFlags(268468224));
        finish();
    }

// Method: onBackPressed(): void (overload=0, repr=java, evidence=ev_87e53ab0a7abd62c93cd98b9385b1b8e2c777ef2735244e47f53ca3f99432f83)
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        goToMain();
    }

// Method: onCreate(android.os.Bundle): void (overload=0, repr=java, evidence=ev_67e1677c6bbba69a7a07058def16d0b35bb3b51a4266b51641bfe426a6bd24a0)
/* JADX INFO: compiled from: CheerActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0017J\b\u0010\t\u001a\u00020\u0005H\u0002¨\u0006\n"}, d2 = {"Lcom/lagradost/cloudstream3/CheerActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onBackPressed", "goToMain", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CheerActivity extends AppCompatActivity {
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cheer);
        View viewFindViewById = findViewById(R.id.cheer_icon_wrap);
        TextView textView = (TextView) findViewById(R.id.cheer_heading);
        TextView textView2 = (TextView) findViewById(R.id.cheer_sub);
        TextView textView3 = (TextView) findViewById(R.id.btn_start_watching);
        viewFindViewById.setScaleX(0.0f);
        viewFindViewById.setScaleY(0.0f);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        textView3.setAlpha(0.0f);
        viewFindViewById.animate().scaleX(1.0f).scaleY(1.0f).setDuration(450L).setStartDelay(150L).setInterpolator(new OvershootInterpolator(1.6f)).start();
        textView.animate().alpha(1.0f).translationYBy(-14.0f).setDuration(380L).setStartDelay(480L).start();
        textView2.animate().alpha(1.0f).translationYBy(-10.0f).setDuration(340L).setStartDelay(660L).start();
        textView3.animate().alpha(1.0f).setDuration(300L).setStartDelay(860L).start();
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.lagradost.cloudstream3.CheerActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.goToMain();
            }
        });
    }

// Method: onCreate$lambda$0(com.lagradost.cloudstream3.CheerActivity, android.view.View): void (overload=0, repr=smali, evidence=ev_c89b2317c21e27467b2488f3f41b1a3b523154fb6608ae61b1d8b3180ae04a10)
.method static final onCreate$lambda$0(Lcom/lagradost/cloudstream3/CheerActivity;Landroid/view/View;)V
    .registers 2

    .line 60
    invoke-direct {p0}, Lcom/lagradost/cloudstream3/CheerActivity;->goToMain()V

    return-void
.end method
