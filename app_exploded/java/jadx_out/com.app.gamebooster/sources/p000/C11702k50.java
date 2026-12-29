package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.Objects;

/* renamed from: k50, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11702k50 extends AbstractC0052Am {

    /* renamed from: h */
    public final long f50595h;

    /* renamed from: i */
    public MediaItem f50596i;

    public C11702k50(MediaItem mediaItem, long j) {
        this.f50596i = mediaItem;
        this.f50595h = j;
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: a */
    public final synchronized MediaItem mo4844a() {
        return this.f50596i;
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: b */
    public final synchronized void mo4845b(MediaItem mediaItem) {
        this.f50596i = mediaItem;
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: c */
    public final InterfaceC12094mY0 mo7024c(C12912rY0 c12912rY0, C1091QM c1091qm, long j) {
        MediaItem mo4844a = mo4844a();
        Assertions.checkNotNull(mo4844a.localConfiguration);
        Assertions.checkNotNull(mo4844a.localConfiguration.mimeType, "Externally loaded mediaItems require a MIME type.");
        MediaItem.LocalConfiguration localConfiguration = mo4844a.localConfiguration;
        return new C11539j50(localConfiguration.uri, localConfiguration.mimeType);
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: d */
    public final void mo7025d() {
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: g */
    public final boolean mo7026g(MediaItem mediaItem) {
        MediaItem.LocalConfiguration localConfiguration = mediaItem.localConfiguration;
        MediaItem.LocalConfiguration localConfiguration2 = (MediaItem.LocalConfiguration) Assertions.checkNotNull(mo4844a().localConfiguration);
        if (localConfiguration == null || !localConfiguration.uri.equals(localConfiguration2.uri) || !Objects.equals(localConfiguration.mimeType, localConfiguration2.mimeType)) {
            return false;
        }
        long j = localConfiguration.imageDurationMs;
        return j == C1848C.TIME_UNSET || Util.msToUs(j) == this.f50595h;
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: h */
    public final void mo7027h(InterfaceC12094mY0 interfaceC12094mY0) {
        ((C11539j50) interfaceC12094mY0).getClass();
    }

    @Override // p000.AbstractC0052Am
    /* renamed from: p */
    public final void mo306p(InterfaceC13416ud2 interfaceC13416ud2) {
        MediaItem mo4844a = mo4844a();
        long j = this.f50595h;
        m307q(new RU1(C1848C.TIME_UNSET, C1848C.TIME_UNSET, j, j, 0L, 0L, true, false, false, null, mo4844a, null));
    }

    @Override // p000.AbstractC0052Am
    /* renamed from: s */
    public final void mo309s() {
    }
}
