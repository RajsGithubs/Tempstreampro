// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_8de7053ad7bd4470078974e0cc0c7e45f5a05d5fced3171ea446dbcd92116ed6
// Class: com.lagradost.cloudstream3.MainActivity.Companion

// Method: $r8$lambda$gc46CrIdPFER6Sjh0Egb5g3YtEY(java.lang.String): java.net.URI (overload=0, repr=smali, evidence=ev_2bf0a5c11125e094658c67346d9de9c668043148d91ad470a6f388eeacb6cf29)
.method public static synthetic $r8$lambda$gc46CrIdPFER6Sjh0Egb5g3YtEY(Ljava/lang/String;)Ljava/net/URI;
    .registers 1

    invoke-static {p0}, Lcom/lagradost/cloudstream3/MainActivity$Companion;->handleAppIntentUrl$lambda$0$safeURI$0(Ljava/lang/String;)Ljava/net/URI;

    move-result-object p0

    return-object p0
.end method

// Method: <init>(): void (overload=0, repr=java, evidence=ev_77d88a1effb77d155dbf17d209a8169b3f237f97ac79f414d2ea7e796c49a1f4)
        private Companion() {
        }

// Method: <init>(kotlin.jvm.internal.DefaultConstructorMarker): void (overload=1, repr=java, evidence=ev_757f46074e76b91fdaaecce404b3d8258079db7a02904d6a75fad4fb0855e1d4)
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\"J.\u00106\u001a\u00020\u000e2\b\u00107\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u00010\f2\u0006\u0010:\u001a\u00020\u000e2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010<J\u0010\u0010=\u001a\u00020\u00142\b\u0010>\u001a\u0004\u0018\u00010?R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0017\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R0\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u001a8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010#\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0'¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0'¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0'¢\u0006\b\n\u0000\u001a\u0004\b-\u0010)R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0'¢\u0006\b\n\u0000\u001a\u0004\b/\u0010)R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u000e0'¢\u0006\b\n\u0000\u001a\u0004\b1\u0010)R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u000e0'¢\u0006\b\n\u0000\u001a\u0004\b3\u0010)R\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\u000e0'¢\u0006\b\n\u0000\u001a\u0004\b5\u0010)¨\u0006@"}, d2 = {"Lcom/lagradost/cloudstream3/MainActivity$Companion;", "", "<init>", "()V", "activityResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "getActivityResultLauncher", "()Landroidx/activity/result/ActivityResultLauncher;", "setActivityResultLauncher", "(Landroidx/activity/result/ActivityResultLauncher;)V", "TAG", "", "ANIMATED_OUTLINE", "", "lastError", "getLastError", "()Ljava/lang/String;", "setLastError", "(Ljava/lang/String;)V", "", "context", "Landroid/content/Context;", "FILE_DELETE_KEY", MainActivity.API_NAME_EXTRA_KEY, ES6Iterator.VALUE_PROPERTY, "", "filesToDelete", "getFilesToDelete", "()Ljava/util/Set;", "setFilesToDelete", "(Ljava/util/Set;)V", "deleteFileOnExit", UtilsKt.SCHEME_FILE, "Ljava/io/File;", "nextSearchQuery", "getNextSearchQuery", "setNextSearchQuery", "afterPluginsLoadedEvent", "Lcom/lagradost/cloudstream3/utils/Event;", "getAfterPluginsLoadedEvent", "()Lcom/lagradost/cloudstream3/utils/Event;", "mainPluginsLoadedEvent", "getMainPluginsLoadedEvent", "afterRepositoryLoadedEvent", "getAfterRepositoryLoadedEvent", "bookmarksUpdatedEvent", "getBookmarksUpdatedEvent", "reloadHomeEvent", "getReloadHomeEvent", "reloadLibraryEvent", "getReloadLibraryEvent", "reloadAccountEvent", "getReloadAccountEvent", "handleAppIntentUrl", "activity", "Landroidx/fragment/app/FragmentActivity;", "str", "isWebview", "extraArgs", "Landroid/os/Bundle;", "centerView", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

// Method: centerView(android.view.View): void (overload=0, repr=java, evidence=ev_2dd9b396f723817eaa46a1909b09e31191f4e100854e6cf77d8c5c326a4cfce6)
        public final void centerView(View view) {
            if (view == null) {
                return;
            }
            try {
                Log.v(MainActivity.TAG, "centerView: " + view);
                Rect rect = new Rect(0, 0, 0, 0);
                view.getDrawingRect(rect);
                int iCenterX = rect.centerX();
                int iCenterY = rect.centerY();
                int iWidth = rect.width() / 2;
                int screenHeight = CommonActivity.INSTANCE.getScreenHeight() / 2;
                view.requestRectangleOnScreen(new Rect(iCenterX - iWidth, iCenterY - screenHeight, iCenterX + iWidth, iCenterY + screenHeight), false);
            } catch (Throwable unused) {
            }
        }

// Method: deleteFileOnExit(java.io.File): void (overload=0, repr=java, evidence=ev_d795db9c08de2b2cf3f9d2ad76d6c5296cac08e0a3afddad0357a0979eab714e)
        public final void deleteFileOnExit(File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            setFilesToDelete(SetsKt.plus(getFilesToDelete(), file.getPath()));
        }

// Method: getActivityResultLauncher(): androidx.activity.result.ActivityResultLauncher<android.content.Intent> (overload=0, repr=java, evidence=ev_9de677b6b40da2d630a218d0c3deea82d17b4e34693f4dc1692a5f00d505bae9)
        public final ActivityResultLauncher<Intent> getActivityResultLauncher() {
            return MainActivity.activityResultLauncher;
        }

// Method: getAfterPluginsLoadedEvent(): com.lagradost.cloudstream3.utils.Event<java.lang.Boolean> (overload=0, repr=java, evidence=ev_80a5e9835a01dc3e6ebe413425ca77b24f93ab459cc185bdcf833c2f4b97dd9a)
        public final Event<Boolean> getAfterPluginsLoadedEvent() {
            return MainActivity.afterPluginsLoadedEvent;
        }

// Method: getAfterRepositoryLoadedEvent(): com.lagradost.cloudstream3.utils.Event<java.lang.Boolean> (overload=0, repr=java, evidence=ev_cd119c73f396a70e2443faef6e158d1744fdc87cc75a37bc302fcee6c45e03b3)
        public final Event<Boolean> getAfterRepositoryLoadedEvent() {
            return MainActivity.afterRepositoryLoadedEvent;
        }

// Method: getBookmarksUpdatedEvent(): com.lagradost.cloudstream3.utils.Event<java.lang.Boolean> (overload=0, repr=java, evidence=ev_0e672ff461f33d75add9534f52936de356c4608e47088082e96f4a722a39bc50)
        public final Event<Boolean> getBookmarksUpdatedEvent() {
            return MainActivity.bookmarksUpdatedEvent;
        }

// Method: getFilesToDelete(): java.util.Set<java.lang.String> (overload=0, repr=java, evidence=ev_b32a4d922050aaae62cb5f7fb88e3e04dd96e0b58a5ac81f2edc673d1d7362da)
        /* JADX INFO: Access modifiers changed from: private */
        public final Set<String> getFilesToDelete() {
            Context context = WaveStreamApp.INSTANCE.getContext();
            Object obj = null;
            if (context != null) {
                DataStore dataStore = DataStore.INSTANCE;
                try {
                    String string = dataStore.getSharedPrefs(context).getString(MainActivity.FILE_DELETE_KEY, null);
                    if (string != null) {
                        Object value = dataStore.getMapper().readValue(string, (Class<Object>) Set.class);
                        Intrinsics.checkNotNullExpressionValue(value, "readValue(...)");
                        obj = value;
                    }
                } catch (Exception unused) {
                }
            }
            Set<String> set = (Set) obj;
            return set == null ? SetsKt.emptySet() : set;
        }

// Method: getLastError(): java.lang.String (overload=0, repr=java, evidence=ev_4e02bfeabbc52cdf51934255aab8e8dbf5b8d6e8bff4ff0d863dd829544f479f)
        public final String getLastError() {
            return MainActivity.lastError;
        }

// Method: getMainPluginsLoadedEvent(): com.lagradost.cloudstream3.utils.Event<java.lang.Boolean> (overload=0, repr=java, evidence=ev_f6f72760cc08c67ef1b2a994f4750c1bd07925689625b2a4bdb51dcd2aea8a5e)
        public final Event<Boolean> getMainPluginsLoadedEvent() {
            return MainActivity.mainPluginsLoadedEvent;
        }

// Method: getNextSearchQuery(): java.lang.String (overload=0, repr=java, evidence=ev_1869ecc40b6e66c9d3c2515f6a4ceaf26c0f964ed15539f8f099b8e425c69563)
        public final String getNextSearchQuery() {
            return MainActivity.nextSearchQuery;
        }

// Method: getReloadAccountEvent(): com.lagradost.cloudstream3.utils.Event<java.lang.Boolean> (overload=0, repr=java, evidence=ev_052f1f533f12a27c62d0ec7593f568897a49f3f8a08fac1b2c449b709a660ca6)
        public final Event<Boolean> getReloadAccountEvent() {
            return MainActivity.reloadAccountEvent;
        }

// Method: getReloadHomeEvent(): com.lagradost.cloudstream3.utils.Event<java.lang.Boolean> (overload=0, repr=java, evidence=ev_013718a775c5edd8cb9d29d6b699bf1910aaa5191e79032fa7bf3b077d48fdd4)
        public final Event<Boolean> getReloadHomeEvent() {
            return MainActivity.reloadHomeEvent;
        }

// Method: getReloadLibraryEvent(): com.lagradost.cloudstream3.utils.Event<java.lang.Boolean> (overload=0, repr=java, evidence=ev_15b731a5ccbd283dff4acae8a34c45bdcba82ac2ed963662e6cb9305f48d51f6)
        public final Event<Boolean> getReloadLibraryEvent() {
            return MainActivity.reloadLibraryEvent;
        }

// Method: handleAppIntentUrl(androidx.fragment.app.FragmentActivity, java.lang.String, boolean, android.os.Bundle): boolean (overload=0, repr=java, evidence=ev_09dd01747b7ccc9d4a788a06844cbed36b82e9fc2d3370a308e1ee23280e5147)
        public final boolean handleAppIntentUrl(FragmentActivity activity, String str, boolean isWebview, Bundle extraArgs) {
            String string;
            NavigationRailView navigationRailView;
            BottomNavigationView bottomNavigationView;
            String str2 = str;
            if (str2 != null && activity != null) {
                if (StringsKt.startsWith$default(str2, "https://cs.repo", false, 2, (Object) null)) {
                    String str3 = Utils.HTTPS + StringsKt.substringAfter$default(str2, "?", (String) null, 2, (Object) null);
                    System.out.println((Object) ("Repository url: " + str3));
                    AppContextUtils.INSTANCE.loadRepository(activity, str3);
                    return true;
                }
                if (StringsKt.contains$default((CharSequence) str2, (CharSequence) AccountManager.APP_STRING, false, 2, (Object) null)) {
                    for (AuthRepo authRepo : AccountManager.INSTANCE.getAllApis()) {
                        if (authRepo.isValidRedirectUrl(str2)) {
                            Coroutines.INSTANCE.ioSafe(activity, new MainActivity$Companion$handleAppIntentUrl$1$1(str2, authRepo, null));
                            return true;
                        }
                    }
                    if (Intrinsics.areEqual(str2, "cloudstreamapp:")) {
                        Coroutines.INSTANCE.ioSafe(activity, new MainActivity$Companion$handleAppIntentUrl$1$2(activity, null));
                    }
                } else {
                    URI uriHandleAppIntentUrl$lambda$0$safeURI = handleAppIntentUrl$lambda$0$safeURI(str2);
                    if (Intrinsics.areEqual(uriHandleAppIntentUrl$lambda$0$safeURI != null ? uriHandleAppIntentUrl$lambda$0$safeURI.getScheme() : null, AccountManager.APP_STRING_REPO)) {
                        AppContextUtils.INSTANCE.loadRepository(activity, StringsKt.replaceFirst$default(str2, AccountManager.APP_STRING_REPO, ProxyConfig.MATCH_HTTPS, false, 4, (Object) null));
                        return true;
                    }
                    URI uriHandleAppIntentUrl$lambda$0$safeURI2 = handleAppIntentUrl$lambda$0$safeURI(str2);
                    if (Intrinsics.areEqual(uriHandleAppIntentUrl$lambda$0$safeURI2 != null ? uriHandleAppIntentUrl$lambda$0$safeURI2.getScheme() : null, AccountManager.APP_STRING_SEARCH)) {
                        String strSubstringAfter$default = StringsKt.substringAfter$default(str2, "cloudstreamsearch://", (String) null, 2, (Object) null);
                        Companion companion = MainActivity.INSTANCE;
                        try {
                            strSubstringAfter$default = URLDecoder.decode(strSubstringAfter$default, C.UTF8_NAME);
                        } catch (Throwable th) {
                            ArchComponentExtKt.logError(th);
                        }
                        companion.setNextSearchQuery(strSubstringAfter$default);
                        if (activity != null && (bottomNavigationView = (BottomNavigationView) activity.findViewById(R.id.nav_view)) != null) {
                            bottomNavigationView.setSelectedItemId(R.id.navigation_search);
                        }
                        if (activity != null && (navigationRailView = (NavigationRailView) activity.findViewById(R.id.nav_rail_view)) != null) {
                            navigationRailView.setSelectedItemId(R.id.navigation_search);
                        }
                    } else {
                        URI uriHandleAppIntentUrl$lambda$0$safeURI3 = handleAppIntentUrl$lambda$0$safeURI(str2);
                        if (!Intrinsics.areEqual(uriHandleAppIntentUrl$lambda$0$safeURI3 != null ? uriHandleAppIntentUrl$lambda$0$safeURI3.getScheme() : null, AccountManager.APP_STRING_PLAYER)) {
                            URI uriHandleAppIntentUrl$lambda$0$safeURI4 = handleAppIntentUrl$lambda$0$safeURI(str2);
                            if (Intrinsics.areEqual(uriHandleAppIntentUrl$lambda$0$safeURI4 != null ? uriHandleAppIntentUrl$lambda$0$safeURI4.getScheme() : null, AccountManager.APP_STRING_RESUME_WATCHING)) {
                                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.substringAfter$default(str2, "cloudstreamcontinuewatching://", (String) null, 2, (Object) null));
                                if (intOrNull == null) {
                                    return false;
                                }
                                Coroutines.INSTANCE.ioSafe(activity, new MainActivity$Companion$handleAppIntentUrl$1$3(activity, intOrNull.intValue(), null));
                            } else {
                                if (StringsKt.startsWith$default(str2, AccountManager.APP_STRING_SHARE, false, 2, (Object) null)) {
                                    try {
                                        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.substringAfter$default(str2, "csshare:", (String) null, 2, (Object) null), new String[]{"?"}, false, 2, 2, (Object) null);
                                        AppContextUtils.loadResult$default(AppContextUtils.INSTANCE, activity, new String(MainAPIKt.base64DecodeArray((String) listSplit$default.get(1)), Charsets.UTF_8), new String(MainAPIKt.base64DecodeArray((String) listSplit$default.get(0)), Charsets.UTF_8), "", 0, 0, 24, null);
                                        return true;
                                    } catch (Exception unused) {
                                        CommonActivity.INSTANCE.showToast("Invalid Uri", (Integer) 0);
                                        return false;
                                    }
                                }
                                if (!isWebview) {
                                    if (StringsKt.startsWith$default(str2, DownloadFragmentKt.DOWNLOAD_NAVIGATE_TO, false, 2, (Object) null)) {
                                        UIHelper.navigate$default(UIHelper.INSTANCE, activity, R.id.navigation_downloads, null, null, 6, null);
                                        return true;
                                    }
                                    String str4 = (extraArgs == null || (string = extraArgs.getString(MainActivity.API_NAME_EXTRA_KEY)) == null || StringsKt.isBlank(string)) ? null : string;
                                    if (str4 != null) {
                                        AppContextUtils.loadResult$default(AppContextUtils.INSTANCE, activity, str2, str4, "", 0, 0, 24, null);
                                        return true;
                                    }
                                    synchronized (APIHolder.INSTANCE.getApis()) {
                                        for (MainAPI mainAPI : APIHolder.INSTANCE.getApis()) {
                                            if (StringsKt.startsWith$default(str2, mainAPI.getMainUrl(), false, 2, (Object) null)) {
                                                AppContextUtils.loadResult$default(AppContextUtils.INSTANCE, activity, str2, mainAPI.getName(), "", 0, 0, 24, null);
                                                return true;
                                            }
                                            str2 = str;
                                        }
                                        Unit unit = Unit.INSTANCE;
                                    }
                                }
                            }
                        } else {
                            Uri uri = Uri.parse(str2);
                            String queryParameter = uri.getQueryParameter("name");
                            String strDecode = URLDecoder.decode(uri.getAuthority(), C.UTF8_NAME);
                            int i = R.id.global_to_navigation_player;
                            GeneratorPlayer.Companion companion2 = GeneratorPlayer.INSTANCE;
                            Intrinsics.checkNotNull(strDecode);
                            UIHelper.navigate$default(UIHelper.INSTANCE, activity, i, GeneratorPlayer.Companion.newInstance$default(companion2, new LinkGenerator(CollectionsKt.listOf(new BasicLink(strDecode, queryParameter)), true, null, Integer.valueOf(strDecode.hashCode()), 4, null), 0, null, 4, null), null, 4, null);
                        }
                    }
                }
            }
            return false;
        }

// Method: handleAppIntentUrl$default(com.lagradost.cloudstream3.MainActivity$Companion, androidx.fragment.app.FragmentActivity, java.lang.String, boolean, android.os.Bundle, int, java.lang.Object): boolean (overload=0, repr=java, evidence=ev_7dca25ac1562b9f4ebd0060bf333bfe64c0adf094dd29da7e8bfeacf0cf69ae6)
        public static /* synthetic */ boolean handleAppIntentUrl$default(Companion companion, FragmentActivity fragmentActivity, String str, boolean z, Bundle bundle, int i, Object obj) {
            if ((i & 8) != 0) {
                bundle = null;
            }
            return companion.handleAppIntentUrl(fragmentActivity, str, z, bundle);
        }

// Method: handleAppIntentUrl$lambda$0$safeURI(java.lang.String): java.net.URI (overload=0, repr=java, evidence=ev_30ac1ae4c6924b67c0a829a88beb7e5c3170fc94b87874fb1d1dff9ab99d3c86)
        private static final URI handleAppIntentUrl$lambda$0$safeURI(final String str) {
            return (URI) ArchComponentExtKt.safe(new Function0() { // from class: com.lagradost.cloudstream3.MainActivity$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivity.Companion.handleAppIntentUrl$lambda$0$safeURI$0(str);
                }
            });
        }

// Method: handleAppIntentUrl$lambda$0$safeURI$0(java.lang.String): java.net.URI (overload=0, repr=java, evidence=ev_01edd86097e891e0ba55e446137a190e70ff048e12cef9077e435177bd5a1016)
        /* JADX INFO: Access modifiers changed from: private */
        public static final URI handleAppIntentUrl$lambda$0$safeURI$0(String str) {
            return new URI(str);
        }

// Method: setActivityResultLauncher(androidx.activity.result.ActivityResultLauncher<android.content.Intent>): void (overload=0, repr=java, evidence=ev_a000cd038356403f51bbbc0cce2a21f84b958c6b19040ed03c88ab1c3000c918)
        public final void setActivityResultLauncher(ActivityResultLauncher<Intent> activityResultLauncher) {
            MainActivity.activityResultLauncher = activityResultLauncher;
        }

// Method: setFilesToDelete(java.util.Set<java.lang.String>): void (overload=0, repr=java, evidence=ev_d0b91e412049d44b8d49f5ca99714d484c0ff80042abd02aaae3524686ba44b8)
        /* JADX INFO: Access modifiers changed from: private */
        public final void setFilesToDelete(Set<String> set) {
            WaveStreamApp.INSTANCE.setKey(MainActivity.FILE_DELETE_KEY, set);
        }

// Method: setLastError(android.content.Context): void (overload=0, repr=java, evidence=ev_797c8465cf3f824b623775b5b9d24f0134377f5079cc66eac61c27210431829f)
        public final void setLastError(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (getLastError() != null) {
                return;
            }
            File filesDir = context.getFilesDir();
            Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
            File fileResolve = FilesKt.resolve(filesDir, "last_error");
            if (fileResolve.exists() && fileResolve.isFile()) {
                Charset charsetDefaultCharset = Charset.defaultCharset();
                Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
                setLastError(FilesKt.readText(fileResolve, charsetDefaultCharset));
                fileResolve.delete();
                return;
            }
            setLastError((String) null);
        }

// Method: setLastError(java.lang.String): void (overload=1, repr=java, evidence=ev_6d8d87c0fd2b71aa1b15a030782287688efcbf6c0e6c20a83b92190351659a5d)
        public final void setLastError(String str) {
            MainActivity.lastError = str;
        }

// Method: setNextSearchQuery(java.lang.String): void (overload=0, repr=java, evidence=ev_0f8920afd46649310a470dda240bf12a1643092ea16b49530b3abc92a05e53f8)
        public final void setNextSearchQuery(String str) {
            MainActivity.nextSearchQuery = str;
        }
