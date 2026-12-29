package p000;

import android.media.MediaDrm;
import android.media.metrics.LogSessionId;
import androidx.media3.common.util.Assertions;

/* renamed from: Yd0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC9956Yd0 {
    /* renamed from: a */
    public static boolean m8645a(MediaDrm mediaDrm, String str) {
        boolean requiresSecureDecoder;
        requiresSecureDecoder = mediaDrm.requiresSecureDecoder(str);
        return requiresSecureDecoder;
    }

    /* renamed from: b */
    public static void m8646b(MediaDrm mediaDrm, byte[] bArr, C13451up1 c13451up1) {
        boolean equals;
        MediaDrm.PlaybackComponent playbackComponent;
        LogSessionId unused;
        LogSessionId logSessionId = ((C13288tp1) Assertions.checkNotNull(c13451up1.f58668b)).f58013a;
        unused = LogSessionId.LOG_SESSION_ID_NONE;
        equals = logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE);
        if (equals) {
            return;
        }
        playbackComponent = mediaDrm.getPlaybackComponent(bArr);
        AbstractC1151RE.m6298n(Assertions.checkNotNull(playbackComponent)).setLogSessionId(logSessionId);
    }
}
