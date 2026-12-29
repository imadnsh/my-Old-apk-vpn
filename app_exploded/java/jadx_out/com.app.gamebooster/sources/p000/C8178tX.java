package p000;

import android.os.Looper;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;

/* renamed from: tX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8178tX implements InterfaceC8308vX {
    @Override // p000.InterfaceC8308vX
    /* renamed from: b */
    public final void mo9252b(Looper looper, C13451up1 c13451up1) {
    }

    @Override // p000.InterfaceC8308vX
    /* renamed from: c */
    public final InterfaceC7815oX mo9253c(C8030rX c8030rX, Format format) {
        if (format.drmInitData == null) {
            return null;
        }
        return new S10(new DrmSession$DrmSessionException(new UnsupportedDrmException(), PlaybackException.ERROR_CODE_DRM_SCHEME_UNSUPPORTED));
    }

    @Override // p000.InterfaceC8308vX
    /* renamed from: d */
    public final int mo9254d(Format format) {
        return format.drmInitData != null ? 1 : 0;
    }
}
