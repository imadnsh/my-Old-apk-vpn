package p000;

import androidx.media3.common.MimeTypes;

/* renamed from: jp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7494jp implements InterfaceC12354o50 {

    /* renamed from: a */
    public final /* synthetic */ int f50381a;

    /* renamed from: b */
    public final InterfaceC12354o50 f50382b;

    public C7494jp(int i, byte b) {
        this.f50381a = i;
        switch (i) {
            case 1:
                this.f50382b = new XU1(35152, 2, MimeTypes.IMAGE_PNG);
                break;
            default:
                this.f50382b = new XU1(16973, 2, MimeTypes.IMAGE_BMP);
                break;
        }
    }

    /* renamed from: d */
    private final void m31780d() {
    }

    /* renamed from: f */
    private final void m31781f() {
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    public final int mo87a(InterfaceC12520p50 interfaceC12520p50, E80 e80) {
        switch (this.f50381a) {
            case 0:
                return ((XU1) this.f50382b).mo87a(interfaceC12520p50, e80);
            case 1:
                return ((XU1) this.f50382b).mo87a(interfaceC12520p50, e80);
            default:
                return this.f50382b.mo87a(interfaceC12520p50, e80);
        }
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        switch (this.f50381a) {
            case 0:
                return ((XU1) this.f50382b).mo88b(interfaceC12520p50);
            case 1:
                return ((XU1) this.f50382b).mo88b(interfaceC12520p50);
            default:
                return this.f50382b.mo88b(interfaceC12520p50);
        }
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        switch (this.f50381a) {
            case 0:
                ((XU1) this.f50382b).mo89c(j, j2);
                break;
            case 1:
                ((XU1) this.f50382b).mo89c(j, j2);
                break;
            default:
                this.f50382b.mo89c(j, j2);
                break;
        }
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        switch (this.f50381a) {
            case 0:
                ((XU1) this.f50382b).mo90l(interfaceC12846r50);
                break;
            case 1:
                ((XU1) this.f50382b).mo90l(interfaceC12846r50);
                break;
            default:
                this.f50382b.mo90l(interfaceC12846r50);
                break;
        }
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
        switch (this.f50381a) {
            case 0:
            case 1:
                break;
            default:
                this.f50382b.release();
                break;
        }
    }

    public C7494jp(int i) {
        this.f50381a = 2;
        if ((i & 1) != 0) {
            this.f50382b = new XU1(65496, 2, MimeTypes.IMAGE_JPEG);
        } else {
            this.f50382b = new C12701qB0();
        }
    }
}
