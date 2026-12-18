// Decompiled via REA (jadx-headless-mcp 0.8.0)
// Class Evidence ID: ev_2311003f0523c3476d41c0ccdaf7e30aeb76f42d31d8abc8c71fc54cc0f04364
// Class: com.lagradost.cloudstream3.WaveStreamAppKt

// Method: clearCacheOnVersionChange(android.content.Context): void (overload=0, repr=java, evidence=ev_69a4ed4570058d4e94e2f262d6cb86dcf782aae3babaa3c5224a44d7cb09c561)
/* JADX INFO: compiled from: WaveStreamApp.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¨\u0006\u0004"}, d2 = {"clearCacheOnVersionChange", "", "context", "Landroid/content/Context;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WaveStreamAppKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearCacheOnVersionChange(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("wavestream_build_guard", 0);
        if (sharedPreferences.getInt("version_code", -1) == 87) {
            return;
        }
        File[] fileArrListFiles = context.getCacheDir().listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                Intrinsics.checkNotNull(file);
                FilesKt.deleteRecursively(file);
            }
        }
        sharedPreferences.edit().putInt("version_code", 87).commit();
    }
