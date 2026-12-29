package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import java.util.UUID;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class S10 implements InterfaceC7815oX {

    /* renamed from: a */
    public final DrmSession$DrmSessionException f13588a;

    public S10(DrmSession$DrmSessionException drmSession$DrmSessionException) {
        this.f13588a = (DrmSession$DrmSessionException) Assertions.checkNotNull(drmSession$DrmSessionException);
    }

    @Override // p000.InterfaceC7815oX
    /* renamed from: a */
    public final UUID mo6566a() {
        return C1848C.UUID_NIL;
    }

    @Override // p000.InterfaceC7815oX
    /* renamed from: b */
    public final boolean mo6567b() {
        return false;
    }

    @Override // p000.InterfaceC7815oX
    /* renamed from: c */
    public final InterfaceC0410GH mo6568c() {
        return null;
    }

    @Override // p000.InterfaceC7815oX
    /* renamed from: d */
    public final void mo6569d(C8030rX c8030rX) {
    }

    @Override // p000.InterfaceC7815oX
    /* renamed from: e */
    public final void mo6570e(C8030rX c8030rX) {
    }

    @Override // p000.InterfaceC7815oX
    /* renamed from: f */
    public final boolean mo6571f(String str) {
        return false;
    }

    @Override // p000.InterfaceC7815oX
    public final DrmSession$DrmSessionException getError() {
        return this.f13588a;
    }

    @Override // p000.InterfaceC7815oX
    public final int getState() {
        return 1;
    }
}
