package p000;

import android.os.Handler;
import android.view.SurfaceView;
import android.window.SurfaceSyncGroup;

/* renamed from: Cp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8793Cp1 {

    /* renamed from: a */
    public SurfaceSyncGroup f2232a;

    /* renamed from: a */
    public void m1403a() {
        SurfaceSyncGroup surfaceSyncGroup = this.f2232a;
        if (surfaceSyncGroup != null) {
            surfaceSyncGroup.markSyncReady();
            this.f2232a = null;
        }
    }

    /* renamed from: b */
    public void m1404b(Handler handler, SurfaceView surfaceView, Runnable runnable) {
        handler.post(new RunnableC0400G7(this, surfaceView, runnable, 29));
    }
}
