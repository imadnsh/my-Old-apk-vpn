package p000;

import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import androidx.media3.common.util.Assertions;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class RX0 {
    /* renamed from: a */
    public static void m6427a(HX0 hx0, C13451up1 c13451up1) {
        boolean equals;
        String stringId;
        LogSessionId unused;
        LogSessionId logSessionId = ((C13288tp1) Assertions.checkNotNull(c13451up1.f58668b)).f58013a;
        unused = LogSessionId.LOG_SESSION_ID_NONE;
        equals = logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE);
        if (equals) {
            return;
        }
        MediaFormat mediaFormat = hx0.f5837b;
        stringId = logSessionId.getStringId();
        mediaFormat.setString("log-session-id", stringId);
    }
}
