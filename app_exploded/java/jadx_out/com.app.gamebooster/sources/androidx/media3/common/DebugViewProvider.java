package androidx.media3.common;

import android.view.SurfaceView;
import androidx.media3.common.util.UnstableApi;
import p000.C1058Ps;

@UnstableApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface DebugViewProvider {
    public static final DebugViewProvider NONE = new C1058Ps(27);

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ SurfaceView lambda$static$0(int i, int i2) {
        return null;
    }

    SurfaceView getDebugPreviewSurfaceView(int i, int i2);
}
