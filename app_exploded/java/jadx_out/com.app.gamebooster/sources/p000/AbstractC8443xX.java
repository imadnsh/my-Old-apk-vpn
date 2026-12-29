package p000;

import android.media.MediaDrm;
import androidx.media3.common.util.Util;

/* renamed from: xX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8443xX {
    /* renamed from: a */
    public static boolean m35771a(Throwable th) {
        return th instanceof MediaDrm.MediaDrmStateException;
    }

    /* renamed from: b */
    public static int m35772b(Throwable th) {
        return Util.getErrorCodeForMediaDrmErrorCode(Util.getErrorCodeFromPlatformDiagnosticsInfo(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
    }
}
