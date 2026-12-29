package p000;

import android.util.Log;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.ReactApplicationContext;
import fr.greweb.reactnativeviewshot.NativeRNViewShotSpec;
import java.io.File;
import java.io.FilenameFilter;

/* renamed from: Ux1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AsyncTaskC9781Ux1 extends GuardedAsyncTask implements FilenameFilter {

    /* renamed from: a */
    public final File f15890a;

    /* renamed from: b */
    public final File f15891b;

    public AsyncTaskC9781Ux1(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.f15890a = reactApplicationContext.getCacheDir();
        this.f15891b = reactApplicationContext.getExternalCacheDir();
    }

    /* renamed from: a */
    public final void m7540a(File file) {
        File[] listFiles = file.listFiles(this);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.delete()) {
                    Log.d(NativeRNViewShotSpec.NAME, "deleted file: " + file2.getAbsolutePath());
                }
            }
        }
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.startsWith("ReactNative-snapshot-image");
    }

    @Override // com.facebook.react.bridge.GuardedAsyncTask
    public final void doInBackgroundGuarded(Object[] objArr) {
        File file = this.f15890a;
        if (file != null) {
            m7540a(file);
        }
        File file2 = this.f15891b;
        if (file2 != null) {
            m7540a(file2);
        }
    }
}
