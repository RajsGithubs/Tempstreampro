// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_fbbd499efa14d3cccb76dc9302303fb811fcf488f0c36c3a8098e5c81170d414
// Class: com.lagradost.cloudstream3.RemoteUi

// --- Fields ---
// java.lang.String BANNER_TAG = {"type":"string","value":"wave_banner"};
// java.lang.String ERROR_HELP_TAG = {"type":"string","value":"wave_error_help"};
// com.lagradost.cloudstream3.RemoteUi INSTANCE;
// java.lang.String KEY_DISMISSED_BANNER = {"type":"string","value":"dismissed_banner"};
// java.lang.String KEY_SEEN_ANNOUNCEMENT = {"type":"string","value":"seen_announcement"};
// java.lang.String PREFS = {"type":"string","value":"wavestream_remote_ui"};
// com.lagradost.cloudstream3.OwnedDialog announcementRef;
// com.lagradost.cloudstream3.OwnedDialog blockRef;

// Method: $r8$lambda$2wg1GG0sGDagCyMOzrZZpmIFr6g(android.content.SharedPreferences, com.lagradost.cloudstream3.RemoteConfig$Banner, android.widget.FrameLayout, android.widget.LinearLayout, android.view.View): void (overload=0, repr=smali, evidence=ev_7bfe5fadb7e43d7ffe3b1b3b424ab2ce8192940f539ddbb7b8594ca4328cfc6e)
.method public static synthetic $r8$lambda$2wg1GG0sGDagCyMOzrZZpmIFr6g(Landroid/content/SharedPreferences;Lcom/lagradost/cloudstream3/RemoteConfig$Banner;Landroid/widget/FrameLayout;Landroid/widget/LinearLayout;Landroid/view/View;)V
    .registers 5

    invoke-static {p0, p1, p2, p3, p4}, Lcom/lagradost/cloudstream3/RemoteUi;->bindBanner$lambda$10$0(Landroid/content/SharedPreferences;Lcom/lagradost/cloudstream3/RemoteConfig$Banner;Landroid/widget/FrameLayout;Landroid/widget/LinearLayout;Landroid/view/View;)V

    return-void
.end method

// Method: $r8$lambda$fIMExmEJV61WuYqcrn7cKcs8mZw(com.lagradost.cloudstream3.RemoteConfig$Block, android.app.Activity, android.view.View): void (overload=0, repr=smali, evidence=ev_eb2949f8b0860c29ffb61060dca23ebe68822a9d2b8e2868adfcdd66f85289ec)
.method public static synthetic $r8$lambda$fIMExmEJV61WuYqcrn7cKcs8mZw(Lcom/lagradost/cloudstream3/RemoteConfig$Block;Landroid/app/Activity;Landroid/view/View;)V
    .registers 3

    invoke-static {p0, p1, p2}, Lcom/lagradost/cloudstream3/RemoteUi;->showBlockIfNeeded$lambda$1$0(Lcom/lagradost/cloudstream3/RemoteConfig$Block;Landroid/app/Activity;Landroid/view/View;)V

    return-void
.end method

// Method: $r8$lambda$x8TTgEduYxaDcoFLouDtmDvknE4(android.content.Context, java.lang.String, android.view.View): void (overload=0, repr=smali, evidence=ev_779df570eb3643964bed293666350d02daf28e24f07ecdca9fc650aafcf5ac67)
.method public static synthetic $r8$lambda$x8TTgEduYxaDcoFLouDtmDvknE4(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;)V
    .registers 3

    invoke-static {p0, p1, p2}, Lcom/lagradost/cloudstream3/RemoteUi;->bindErrorHelp$lambda$1$0(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;)V

    return-void
.end method

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_70982b16c9586eef7a455fd6780c7059c02ba45f9af61cb611c1023d1900660b)
.method static constructor <clinit>()V
    .registers 1

    new-instance v0, Lcom/lagradost/cloudstream3/RemoteUi;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/RemoteUi;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/RemoteUi;->INSTANCE:Lcom/lagradost/cloudstream3/RemoteUi;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=java, evidence=ev_5ead2a802ae87a7f8982e2d1e657e795c8a417913662138fdc707ed4621a1726)
    private RemoteUi() {
    }

// Method: bindBanner(android.widget.FrameLayout): void (overload=0, repr=java, evidence=ev_4d0769c8a14f6b4bffe8b119ecb10bfdb8961e3eb6be27b66f6f8ca3fb01ef7a)
    public final void bindBanner(final FrameLayout root) {
        Object objM9002constructorimpl;
        Intrinsics.checkNotNullParameter(root, "root");
        final Context context = root.getContext();
        RemoteConfig remoteConfig = RemoteConfig.INSTANCE;
        Intrinsics.checkNotNull(context);
        final RemoteConfig.Banner banner = remoteConfig.current(context).getBanner();
        final SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
        View viewFindViewWithTag = root.findViewWithTag(BANNER_TAG);
        if (!banner.getEnabled() || !banner.getTarget().matches(context) || (banner.getDismissible() && Intrinsics.areEqual(sharedPreferences.getString(KEY_DISMISSED_BANNER, null), banner.getId()))) {
            if (viewFindViewWithTag != null) {
                root.removeView(viewFindViewWithTag);
                return;
            }
            return;
        }
        if (viewFindViewWithTag == null || !Intrinsics.areEqual(viewFindViewWithTag.getTag(R.id.home_root), banner.getId())) {
            if (viewFindViewWithTag != null) {
                root.removeView(viewFindViewWithTag);
            }
            float f = context.getResources().getDisplayMetrics().density;
            final LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setTag(BANNER_TAG);
            linearLayout.setTag(R.id.home_root, banner.getId());
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            linearLayout.setPadding(bindBanner$dp(f, 12), bindBanner$dp(f, 10), bindBanner$dp(f, 8), bindBanner$dp(f, 10));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(bindBanner$dp(f, 14));
            gradientDrawable.setColor(-266592472);
            gradientDrawable.setStroke(bindBanner$dp(f, 1), -12758790);
            linearLayout.setBackground(gradientDrawable);
            linearLayout.setElevation(bindBanner$dp(f, 6));
            linearLayout.setClickable(true);
            linearLayout.setFocusable(true);
            String imageUrl = banner.getImageUrl();
            if (imageUrl != null) {
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(bindBanner$dp(f, 52), bindBanner$dp(f, 52));
                layoutParams.setMarginEnd(bindBanner$dp(f, 12));
                Unit unit = Unit.INSTANCE;
                linearLayout.addView(imageView, layoutParams);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ImageLoader.loadImage$default(ImageLoader.INSTANCE, imageView, imageUrl, (Map) null, (Function1) null, 6, (Object) null);
                    objM9002constructorimpl = Result.m9002constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9002constructorimpl = Result.m9002constructorimpl(ResultKt.createFailure(th));
                }
                Result.m9001boximpl(objM9002constructorimpl);
            }
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(1);
            if (!StringsKt.isBlank(banner.getTitle())) {
                TextView textView = new TextView(context);
                textView.setText(banner.getTitle());
                textView.setTextColor(-1);
                textView.setTextSize(15.0f);
                textView.setTypeface(textView.getTypeface(), 1);
                linearLayout2.addView(textView);
            }
            String subtitle = banner.getSubtitle();
            String buttonText = banner.getButtonText();
            if (banner.getButtonUrl() == null) {
                buttonText = null;
            }
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{subtitle, buttonText != null ? buttonText + " →" : null});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listListOf) {
                String str = (String) obj;
                if (!(str == null || StringsKt.isBlank(str))) {
                    arrayList.add(obj);
                }
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "  ", null, null, 0, null, null, 62, null);
            if (!StringsKt.isBlank(strJoinToString$default)) {
                TextView textView2 = new TextView(context);
                textView2.setText(strJoinToString$default);
                textView2.setTextColor(-4670004);
                textView2.setTextSize(13.0f);
                linearLayout2.addView(textView2);
            }
            linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (banner.getDismissible()) {
                TextView textView3 = new TextView(context);
                textView3.setText("✕");
                textView3.setTextColor(-4670004);
                textView3.setTextSize(18.0f);
                textView3.setPadding(bindBanner$dp(f, 12), bindBanner$dp(f, 4), bindBanner$dp(f, 8), bindBanner$dp(f, 4));
                textView3.setFocusable(true);
                textView3.setOnClickListener(new View.OnClickListener() { // from class: com.lagradost.cloudstream3.RemoteUi$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RemoteUi.bindBanner$lambda$10$0(sharedPreferences, banner, root, linearLayout, view);
                    }
                });
                linearLayout.addView(textView3);
            }
            final String buttonUrl = banner.getButtonUrl();
            if (buttonUrl != null) {
                linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.lagradost.cloudstream3.RemoteUi$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RemoteUi.bindBanner$lambda$11$0(context, buttonUrl, view);
                    }
                });
            }
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 80);
            layoutParams2.setMargins(bindBanner$dp(f, 12), bindBanner$dp(f, 12), bindBanner$dp(f, 12), bindBanner$dp(f, 84));
            Unit unit2 = Unit.INSTANCE;
            root.addView(linearLayout, layoutParams2);
        }
    }

// Method: bindBanner$dp(float, int): int (overload=0, repr=java, evidence=ev_fb4b4d38f4fbd40f96b53c92f1b57d5aa758d70326678e036aa731012915a2ed)
    private static final int bindBanner$dp(float f, int i) {
        return (int) (i * f);
    }

// Method: bindBanner$lambda$10$0(android.content.SharedPreferences, com.lagradost.cloudstream3.RemoteConfig$Banner, android.widget.FrameLayout, android.widget.LinearLayout, android.view.View): void (overload=0, repr=java, evidence=ev_72acb6fd569f069af8e082ed441def8d9be908edbe557dcb6fbf891b5a845f6b)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindBanner$lambda$10$0(SharedPreferences sharedPreferences, RemoteConfig.Banner banner, FrameLayout frameLayout, LinearLayout linearLayout, View view) {
        sharedPreferences.edit().putString(KEY_DISMISSED_BANNER, banner.getId()).apply();
        frameLayout.removeView(linearLayout);
    }

// Method: bindBanner$lambda$11$0(android.content.Context, java.lang.String, android.view.View): void (overload=0, repr=java, evidence=ev_725b0ef82550ed41ee85f0821b444a5f7e447e6c1dcd4aeda35ea1c954674530)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindBanner$lambda$11$0(Context context, String str, View view) {
        RemoteUi remoteUi = INSTANCE;
        Intrinsics.checkNotNull(context);
        remoteUi.openUrl(context, str);
    }

// Method: bindErrorHelp(android.view.ViewGroup, boolean): void (overload=0, repr=java, evidence=ev_9b6989249e2357e4f744dfc9fd9b10691b589f55606564e5a24060c807c49811)
    public final void bindErrorHelp(ViewGroup container, boolean show) {
        String message;
        Intrinsics.checkNotNullParameter(container, "container");
        final Context context = container.getContext();
        RemoteConfig remoteConfig = RemoteConfig.INSTANCE;
        Intrinsics.checkNotNull(context);
        RemoteConfig.ErrorHelp errorHelp = remoteConfig.current(context).getErrorHelp();
        TextView textView = (TextView) container.findViewWithTag(ERROR_HELP_TAG);
        if (!show || !errorHelp.getEnabled() || StringsKt.isBlank(errorHelp.getMessage())) {
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        if (textView == null) {
            int i = (int) (12.0f * context.getResources().getDisplayMetrics().density);
            textView = new TextView(context);
            textView.setTag(ERROR_HELP_TAG);
            textView.setGravity(17);
            textView.setPadding(i, i, i, i);
            textView.setFocusable(true);
            container.addView(textView, new ViewGroup.LayoutParams(-1, -2));
        }
        final String buttonUrl = errorHelp.getButtonUrl();
        if (buttonUrl != null) {
            message = errorHelp.getMessage() + "\n\n" + errorHelp.getButtonText() + " →";
        } else {
            message = errorHelp.getMessage();
        }
        textView.setText(message);
        textView.setOnClickListener(buttonUrl != null ? new View.OnClickListener() { // from class: com.lagradost.cloudstream3.RemoteUi$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RemoteUi.bindErrorHelp$lambda$1$0(context, buttonUrl, view);
            }
        } : null);
        textView.setVisibility(0);
    }

// Method: bindErrorHelp$lambda$1$0(android.content.Context, java.lang.String, android.view.View): void (overload=0, repr=java, evidence=ev_390c5e9b27f17edfbf29671e529c8a22cbdcef606c358a1c9bb0806bb964ce92)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindErrorHelp$lambda$1$0(Context context, String str, View view) {
        RemoteUi remoteUi = INSTANCE;
        Intrinsics.checkNotNull(context);
        remoteUi.openUrl(context, str);
    }

// Method: m8422$r8$lambda$rWc6LZpmKSiO2jm_DB05LImUTc(android.content.Context, java.lang.String, android.view.View): void (overload=0, repr=smali, evidence=ev_c47ac4942cc2908f661eed0dc85a43e72b29e69cb0b157a0e3f9893c0f82a05f)
.method public static synthetic $r8$lambda$rWc6LZpmKSiO2jm_DB0-5LImUTc(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;)V
    .registers 3

    invoke-static {p0, p1, p2}, Lcom/lagradost/cloudstream3/RemoteUi;->bindBanner$lambda$11$0(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;)V

    return-void
.end method

// Method: openUrl(android.content.Context, java.lang.String): void (overload=0, repr=java, evidence=ev_2aba22b1919cbf788a3683653254d0ba9ffeea905c0df7b452f4d4e326a44efb)
    private final void openUrl(Context ctx, String url) {
        try {
            Result.Companion companion = Result.INSTANCE;
            RemoteUi remoteUi = this;
            ctx.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)).addFlags(268435456));
            Result.m9002constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9002constructorimpl(ResultKt.createFailure(th));
        }
    }

// Method: showAnnouncementIfNeeded(android.app.Activity): void (overload=0, repr=java, evidence=ev_103823355741c8f7a8198c24e5819efe45420f7fc17c5f242a94d445e09e22f4)
    public final void showAnnouncementIfNeeded(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Activity activity2 = activity;
        final RemoteConfig.Announcement announcement = RemoteConfig.INSTANCE.current(activity2).getAnnouncement();
        if (announcement.getEnabled() && announcement.getTarget().matches(activity2) && !activity.isFinishing()) {
            OwnedDialog ownedDialog = announcementRef;
            if (ownedDialog == null || !ownedDialog.isLiveFor(activity)) {
                final SharedPreferences sharedPreferences = activity.getSharedPreferences(PREFS, 0);
                if (announcement.getShowOnce() && Intrinsics.areEqual(sharedPreferences.getString(KEY_SEEN_ANNOUNCEMENT, null), announcement.getId())) {
                    return;
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(activity2, R.style.AlertDialogCustom);
                String title = announcement.getTitle();
                AlertDialog alertDialogCreate = builder.setTitle(StringsKt.isBlank(title) ? null : title).setMessage(announcement.getMessage()).setPositiveButton(announcement.getButtonText(), new DialogInterface.OnClickListener() { // from class: com.lagradost.cloudstream3.RemoteUi$$ExternalSyntheticLambda4
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        RemoteUi.showAnnouncementIfNeeded$lambda$1(announcement, activity, dialogInterface, i);
                    }
                }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.lagradost.cloudstream3.RemoteUi$$ExternalSyntheticLambda5
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        sharedPreferences.edit().putString(RemoteUi.KEY_SEEN_ANNOUNCEMENT, announcement.getId()).apply();
                    }
                }).create();
                Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
                alertDialogCreate.show();
                announcementRef = new OwnedDialog(alertDialogCreate, activity);
            }
        }
    }

// Method: showAnnouncementIfNeeded$lambda$1(com.lagradost.cloudstream3.RemoteConfig$Announcement, android.app.Activity, android.content.DialogInterface, int): void (overload=0, repr=java, evidence=ev_eba13e0eae07184801893cb45f458f9e04cf34267aedb34033a2eeca55a03a40)
    static final void showAnnouncementIfNeeded$lambda$1(RemoteConfig.Announcement announcement, Activity activity, DialogInterface dialogInterface, int i) {
        String buttonUrl = announcement.getButtonUrl();
        if (buttonUrl != null) {
            INSTANCE.openUrl(activity, buttonUrl);
        }
    }

// Method: showAnnouncementIfNeeded$lambda$2(android.content.SharedPreferences, com.lagradost.cloudstream3.RemoteConfig$Announcement, android.content.DialogInterface): void (overload=0, repr=smali, evidence=ev_27a23b138824eb9a6135969e66e1aa0a9616be67de290cfd348d0daebf25ec0d)
.method static final showAnnouncementIfNeeded$lambda$2(Landroid/content/SharedPreferences;Lcom/lagradost/cloudstream3/RemoteConfig$Announcement;Landroid/content/DialogInterface;)V
    .registers 3

    .line 200
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string p2, "seen_announcement"

    invoke-virtual {p1}, Lcom/lagradost/cloudstream3/RemoteConfig$Announcement;->getId()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p2, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

// Method: showBlockIfNeeded(android.app.Activity): boolean (overload=0, repr=java, evidence=ev_bd4ae5b8bb242ed6f6a0fc7da7406fb4af323aa8d8df7dbf71c25306a45c5de4)
    public final boolean showBlockIfNeeded(final Activity activity) {
        final RemoteConfig.Block block;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Activity activity2 = activity;
        RemoteConfig.Config configCurrent = RemoteConfig.INSTANCE.current(activity2);
        boolean z = configCurrent.getUpdate().getApkUrl() != null && configCurrent.getUpdate().getVersionCode() > 87;
        if (!configCurrent.getBlock().getEnabled() && configCurrent.isThisVersionBlocked() && !z) {
            block = new RemoteConfig.Block(true, "Update required", "Is version mein problem hai. Kripya naya version install karein.", "Telegram", configCurrent.getTelegramUrl());
        } else {
            block = configCurrent.getBlock();
        }
        OwnedDialog ownedDialog = blockRef;
        if (!block.getEnabled()) {
            if (ownedDialog != null) {
                ownedDialog.dismiss();
            }
            blockRef = null;
            return false;
        }
        if (activity.isFinishing() || activity.isDestroyed() || (ownedDialog != null && ownedDialog.isLiveFor(activity))) {
            return true;
        }
        if (ownedDialog != null) {
            ownedDialog.dismiss();
        }
        AlertDialog.Builder negativeButton = new AlertDialog.Builder(activity2, R.style.AlertDialogCustom).setTitle(block.getTitle()).setMessage(block.getMessage()).setCancelable(false).setNegativeButton("Exit", new DialogInterface.OnClickListener() { // from class: com.lagradost.cloudstream3.RemoteUi$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                activity.finishAffinity();
            }
        });
        if (block.getButtonUrl() != null) {
            negativeButton.setPositiveButton(block.getButtonText(), (DialogInterface.OnClickListener) null);
        }
        final AlertDialog alertDialogCreate = negativeButton.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.lagradost.cloudstream3.RemoteUi$$ExternalSyntheticLambda7
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                RemoteUi.showBlockIfNeeded$lambda$1(alertDialogCreate, block, activity, dialogInterface);
            }
        });
        alertDialogCreate.show();
        blockRef = new OwnedDialog(alertDialogCreate, activity);
        return true;
    }

// Method: showBlockIfNeeded$lambda$0(android.app.Activity, android.content.DialogInterface, int): void (overload=0, repr=smali, evidence=ev_03531416b09f2299b63e75952beeb1e9bedfd2c1bfedb4d0c48428d386c53183)
.method static final showBlockIfNeeded$lambda$0(Landroid/app/Activity;Landroid/content/DialogInterface;I)V
    .registers 3

    .line 80
    invoke-virtual {p0}, Landroid/app/Activity;->finishAffinity()V

    return-void
.end method

// Method: showBlockIfNeeded$lambda$1(androidx.appcompat.app.AlertDialog, com.lagradost.cloudstream3.RemoteConfig$Block, android.app.Activity, android.content.DialogInterface): void (overload=0, repr=java, evidence=ev_f2b10852ed43d35a4b2a4796ab5bc6f5c87d55e10ed9a75a8fcbbec5cd03044c)
    static final void showBlockIfNeeded$lambda$1(AlertDialog alertDialog, final RemoteConfig.Block block, final Activity activity, DialogInterface dialogInterface) {
        Button button = alertDialog.getButton(-1);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.lagradost.cloudstream3.RemoteUi$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RemoteUi.showBlockIfNeeded$lambda$1$0(block, activity, view);
                }
            });
        }
    }

// Method: showBlockIfNeeded$lambda$1$0(com.lagradost.cloudstream3.RemoteConfig$Block, android.app.Activity, android.view.View): void (overload=0, repr=java, evidence=ev_07d32f5a0cda69a414f6b6765a18f5984b2b53c6c9cfa0120f0f21a49ded667b)
    /* JADX INFO: Access modifiers changed from: private */
    public static final void showBlockIfNeeded$lambda$1$0(RemoteConfig.Block block, Activity activity, View view) {
        String buttonUrl = block.getButtonUrl();
        if (buttonUrl != null) {
            INSTANCE.openUrl(activity, buttonUrl);
        }
    }
