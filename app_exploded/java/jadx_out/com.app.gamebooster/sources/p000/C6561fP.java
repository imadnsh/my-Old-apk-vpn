package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;

/* renamed from: fP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6561fP implements InterfaceC12354o50 {

    /* renamed from: a */
    public final Format f44951a;

    public C6561fP(Format format) {
        this.f44951a = format;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    public final int mo87a(InterfaceC12520p50 interfaceC12520p50, E80 e80) {
        return interfaceC12520p50.mo5278h(Integer.MAX_VALUE) == -1 ? -1 : 0;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        return true;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        Yc2 mo4490n = interfaceC12846r50.mo4490n(0, 3);
        interfaceC12846r50.mo4487h(new C6649gl(C1848C.TIME_UNSET));
        interfaceC12846r50.mo4489k();
        Format format = this.f44951a;
        mo4490n.mo3880c(format.buildUpon().setSampleMimeType(MimeTypes.TEXT_UNKNOWN).setCodecs(format.sampleMimeType).build());
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
    }
}
