package p000;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import androidx.media3.common.util.Assertions;

/* renamed from: cN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC2011cN {
    /* renamed from: a */
    public static void m11025a(AudioTrack audioTrack, C13451up1 c13451up1) {
        boolean equals;
        LogSessionId unused;
        LogSessionId logSessionId = ((C13288tp1) Assertions.checkNotNull(c13451up1.f58668b)).f58013a;
        unused = LogSessionId.LOG_SESSION_ID_NONE;
        equals = logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE);
        if (equals) {
            return;
        }
        audioTrack.setLogSessionId(logSessionId);
    }
}
