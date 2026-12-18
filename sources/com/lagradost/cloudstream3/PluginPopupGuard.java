// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_d3aa735194b7187f33463c314ebc9f573d9bf661c233fd1b50e8140bdbdf49f5
// Class: com.lagradost.cloudstream3.PluginPopupGuard

// --- Fields ---
// com.lagradost.cloudstream3.PluginPopupGuard INSTANCE;
// java.lang.String TAG = {"type":"string","value":"PluginPopupGuard"};
// boolean enabled;
// kotlin.Lazy global$delegate;
// j$.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Boolean> knownClasses;
// android.os.Handler main;

// --- Inner Classes ---
// com.lagradost.cloudstream3.PluginPopupGuard.AnonymousClass1

// Method: <clinit>(): void (overload=0, repr=smali, evidence=ev_b0f9db914eb2f33daa865f6e93e44792e7ce08b68f497a72b43f49c7bd862668)
.method static constructor <clinit>()V
    .registers 2

    new-instance v0, Lcom/lagradost/cloudstream3/PluginPopupGuard;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/PluginPopupGuard;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/PluginPopupGuard;->INSTANCE:Lcom/lagradost/cloudstream3/PluginPopupGuard;

    .line 19
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    sput-object v0, Lcom/lagradost/cloudstream3/PluginPopupGuard;->main:Landroid/os/Handler;

    .line 20
    new-instance v0, Lj$/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Lj$/util/concurrent/ConcurrentHashMap;-><init>()V

    sput-object v0, Lcom/lagradost/cloudstream3/PluginPopupGuard;->knownClasses:Lj$/util/concurrent/ConcurrentHashMap;

    const/4 v0, 0x1

    .line 24
    sput-boolean v0, Lcom/lagradost/cloudstream3/PluginPopupGuard;->enabled:Z

    .line 26
    new-instance v0, Lcom/lagradost/cloudstream3/PluginPopupGuard$$ExternalSyntheticLambda0;

    invoke-direct {v0}, Lcom/lagradost/cloudstream3/PluginPopupGuard$$ExternalSyntheticLambda0;-><init>()V

    invoke-static {v0}, Lkotlin/LazyKt;->lazy(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object v0

    sput-object v0, Lcom/lagradost/cloudstream3/PluginPopupGuard;->global$delegate:Lkotlin/Lazy;

    return-void
.end method

// Method: <init>(): void (overload=0, repr=java, evidence=ev_c8e12800784a8a40fbd8e2cd47997bb6e112b3668d170bc6c46394455e823102)
    private PluginPopupGuard() {
    }

// Method: calledFromPlugin(java.lang.ClassLoader): boolean (overload=0, repr=java, evidence=ev_45e61283a991d0735fbc7cdf1e1e8c7d5aabef3007921312aa2f180e45ba53da)
    private final boolean calledFromPlugin(ClassLoader appLoader) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        for (StackTraceElement stackTraceElement : stackTrace) {
            PluginPopupGuard pluginPopupGuard = INSTANCE;
            String className = stackTraceElement.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            if (pluginPopupGuard.isPluginClass(className, appLoader)) {
                return true;
            }
        }
        return false;
    }

// Method: getEnabled(): boolean (overload=0, repr=java, evidence=ev_1b28022d9989312f4cc052c825a071f65016d28173544dc630fa3d30045d89bf)
    public final boolean getEnabled() {
        return enabled;
    }

// Method: getGlobal(): java.lang.Object (overload=0, repr=java, evidence=ev_ed58da0b95d74843721d8b6e34630d9355680d3ace3c18f9780dae086103815e)
    private final Object getGlobal() {
        return global.getValue();
    }

// Method: global_delegate$lambda$0(): java.lang.Object (overload=0, repr=java, evidence=ev_e99ee7451c5a88276836a4eb8c62f003b5e27f840807b055ca8f171332a4b4dc)
    static final Object global_delegate$lambda$0() {
        Object objM9002constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9002constructorimpl = Result.m9002constructorimpl(Class.forName("android.view.WindowManagerGlobal").getMethod("getInstance", null).invoke(null, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9002constructorimpl = Result.m9002constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9008isFailureimpl(objM9002constructorimpl)) {
            return null;
        }
        return objM9002constructorimpl;
    }

// Method: isPluginClass(java.lang.String, java.lang.ClassLoader): boolean (overload=0, repr=java, evidence=ev_e95d9019d4c08746a65b88576cf3860661845c00a0532f655d2ccc9b0b6e50f2)
    public final boolean isPluginClass(String name, ClassLoader appLoader) {
        boolean z;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(appLoader, "appLoader");
        ConcurrentHashMap<String, Boolean> concurrentHashMap = knownClasses;
        Boolean bool = concurrentHashMap.get(name);
        if (bool == null) {
            try {
                appLoader.loadClass(name);
                z = false;
            } catch (Throwable unused) {
                z = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            Boolean boolPutIfAbsent = concurrentHashMap.putIfAbsent(name, boolValueOf);
            bool = boolPutIfAbsent == null ? boolValueOf : boolPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(bool, "getOrPut(...)");
        return bool.booleanValue();
    }

// Method: onWindowServiceRequested(android.app.Activity): void (overload=0, repr=java, evidence=ev_ed7aeadfbbc7446e4c66f518ae93f6422a0aa5dc66b534b2d2ce32f760ccc53a)
    public final void onWindowServiceRequested(final Activity activity) {
        final Set<String> setRootNames;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (enabled && Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            ClassLoader classLoader = activity.getClassLoader();
            Intrinsics.checkNotNullExpressionValue(classLoader, "getClassLoader(...)");
            if (calledFromPlugin(classLoader) && (setRootNames = rootNames()) != null) {
                main.postAtFrontOfQueue(new Runnable() { // from class: com.lagradost.cloudstream3.PluginPopupGuard$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        PluginPopupGuard.onWindowServiceRequested$lambda$0(setRootNames, activity);
                    }
                });
            }
        }
    }

// Method: onWindowServiceRequested$lambda$0(java.util.Set, android.app.Activity): void (overload=0, repr=java, evidence=ev_a377c4cd1f065af907c0df52f377eb01f636f94faa70a599989ad7d64494c1b2)
    static final void onWindowServiceRequested$lambda$0(Set set, Activity activity) {
        Object objM9002constructorimpl;
        Set<String> setRootNames = INSTANCE.rootNames();
        if (setRootNames == null) {
            return;
        }
        Iterator it = SetsKt.minus((Set) setRootNames, (Iterable) set).iterator();
        while (it.hasNext()) {
            View viewRootView = INSTANCE.rootView((String) it.next());
            if (viewRootView != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    activity.getWindowManager().removeViewImmediate(viewRootView);
                    objM9002constructorimpl = Result.m9002constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9002constructorimpl = Result.m9002constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9009isSuccessimpl(objM9002constructorimpl)) {
                    Log.i(TAG, "Removed a popup opened by an extension");
                }
            }
        }
    }

// Method: rootNames(): java.util.Set<java.lang.String> (overload=0, repr=java, evidence=ev_a1387f359aac57a59a848a98f6957ea73270ffeb3e0324d7bda6270a2c77cd4b)
    private final Set<String> rootNames() {
        Object objM9002constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginPopupGuard pluginPopupGuard = this;
            Object global2 = getGlobal();
            Intrinsics.checkNotNull(global2);
            Object objInvoke = global2.getClass().getMethod("getViewRootNames", null).invoke(getGlobal(), null);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            objM9002constructorimpl = Result.m9002constructorimpl(ArraysKt.toSet((String[]) objInvoke));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9002constructorimpl = Result.m9002constructorimpl(ResultKt.createFailure(th));
        }
        return (Set) (Result.m9008isFailureimpl(objM9002constructorimpl) ? null : objM9002constructorimpl);
    }

// Method: rootView(java.lang.String): android.view.View (overload=0, repr=java, evidence=ev_4609e631ec5bdb540aae93ac555992b660ec78c78f70aa55438d320e8ea54d7e)
    private final View rootView(String name) {
        Object objM9002constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginPopupGuard pluginPopupGuard = this;
            Object global2 = getGlobal();
            Intrinsics.checkNotNull(global2);
            Object objInvoke = global2.getClass().getMethod("getRootView", String.class).invoke(getGlobal(), name);
            objM9002constructorimpl = Result.m9002constructorimpl(objInvoke instanceof View ? (View) objInvoke : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9002constructorimpl = Result.m9002constructorimpl(ResultKt.createFailure(th));
        }
        return (View) (Result.m9008isFailureimpl(objM9002constructorimpl) ? null : objM9002constructorimpl);
    }

// Method: selfCheck(): void (overload=0, repr=java, evidence=ev_02c562b39237556b8d556848b7b199ceacca18c1e4aa7e6ac3cefde00451db6f)
    public final void selfCheck() {
        StringBuilder sb = new StringBuilder("available=");
        sb.append(rootNames() != null);
        Log.i(TAG, sb.toString());
    }

// Method: setEnabled(boolean): void (overload=0, repr=java, evidence=ev_3272f08ebba334b40214bfe3aed0a180263d75d75a973cf401b1e4faccc2818a)
    public final void setEnabled(boolean z) {
        enabled = z;
    }

// Method: watchFragments(androidx.fragment.app.FragmentActivity): void (overload=0, repr=java, evidence=ev_e0cf08f3d8d9e2f185b880edd63a82424b0b49f775b4f7fbfb08526e13bcef09)
    public final void watchFragments(final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.getSupportFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: com.lagradost.cloudstream3.PluginPopupGuard.watchFragments.1
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public void onFragmentAttached(FragmentManager fm, Fragment f, Context context) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(context, "context");
                if (PluginPopupGuard.INSTANCE.getEnabled()) {
                    PluginPopupGuard pluginPopupGuard = PluginPopupGuard.INSTANCE;
                    String name = f.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    ClassLoader classLoader = activity.getClassLoader();
                    Intrinsics.checkNotNullExpressionValue(classLoader, "getClassLoader(...)");
                    if (pluginPopupGuard.isPluginClass(name, classLoader)) {
                        Log.i(PluginPopupGuard.TAG, "Removed extension fragment " + f.getClass().getSimpleName());
                        DialogFragment dialogFragment = f instanceof DialogFragment ? (DialogFragment) f : null;
                        if (dialogFragment != null) {
                            dialogFragment.setShowsDialog(false);
                            dialogFragment.dismissAllowingStateLoss();
                        } else {
                            fm.beginTransaction().remove(f).commitAllowingStateLoss();
                        }
                    }
                }
            }
        }, true);
    }
