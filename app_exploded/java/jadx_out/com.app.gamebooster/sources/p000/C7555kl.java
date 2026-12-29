package p000;

import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.ParsableByteArray;

/* renamed from: kl */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7555kl implements InterfaceC12354o50 {

    /* renamed from: a */
    public final /* synthetic */ int f51104a;

    /* renamed from: b */
    public final ParsableByteArray f51105b;

    /* renamed from: c */
    public final XU1 f51106c;

    public C7555kl(int i) {
        this.f51104a = i;
        switch (i) {
            case 1:
                this.f51105b = new ParsableByteArray(4);
                this.f51106c = new XU1(-1, -1, MimeTypes.IMAGE_HEIF);
                break;
            case 2:
                this.f51105b = new ParsableByteArray(4);
                this.f51106c = new XU1(-1, -1, MimeTypes.IMAGE_WEBP);
                break;
            default:
                this.f51105b = new ParsableByteArray(4);
                this.f51106c = new XU1(-1, -1, MimeTypes.IMAGE_AVIF);
                break;
        }
    }

    /* renamed from: d */
    private final void m32038d() {
    }

    /* renamed from: f */
    private final void m32039f() {
    }

    /* renamed from: g */
    private final void m32040g() {
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    public final int mo87a(InterfaceC12520p50 interfaceC12520p50, E80 e80) {
        switch (this.f51104a) {
        }
        return this.f51106c.mo87a(interfaceC12520p50, e80);
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        switch (this.f51104a) {
            case 0:
                C6756iO c6756iO = (C6756iO) interfaceC12520p50;
                c6756iO.m30285j(4, false);
                ParsableByteArray parsableByteArray = this.f51105b;
                parsableByteArray.reset(4);
                c6756iO.mo5271a(parsableByteArray.getData(), 0, 4, false);
                if (parsableByteArray.readUnsignedInt() == 1718909296) {
                    parsableByteArray.reset(4);
                    c6756iO.mo5271a(parsableByteArray.getData(), 0, 4, false);
                    if (parsableByteArray.readUnsignedInt() == 1635150182) {
                    }
                }
                break;
            case 1:
                C6756iO c6756iO2 = (C6756iO) interfaceC12520p50;
                c6756iO2.m30285j(4, false);
                ParsableByteArray parsableByteArray2 = this.f51105b;
                parsableByteArray2.reset(4);
                c6756iO2.mo5271a(parsableByteArray2.getData(), 0, 4, false);
                if (parsableByteArray2.readUnsignedInt() == 1718909296) {
                    parsableByteArray2.reset(4);
                    c6756iO2.mo5271a(parsableByteArray2.getData(), 0, 4, false);
                    if (parsableByteArray2.readUnsignedInt() == 1751476579) {
                    }
                }
                break;
            default:
                ParsableByteArray parsableByteArray3 = this.f51105b;
                parsableByteArray3.reset(4);
                C6756iO c6756iO3 = (C6756iO) interfaceC12520p50;
                c6756iO3.mo5271a(parsableByteArray3.getData(), 0, 4, false);
                if (parsableByteArray3.readUnsignedInt() == 1380533830) {
                    c6756iO3.m30285j(4, false);
                    parsableByteArray3.reset(4);
                    c6756iO3.mo5271a(parsableByteArray3.getData(), 0, 4, false);
                    if (parsableByteArray3.readUnsignedInt() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        switch (this.f51104a) {
            case 0:
                this.f51106c.mo89c(j, j2);
                break;
            case 1:
                this.f51106c.mo89c(j, j2);
                break;
            default:
                this.f51106c.mo89c(j, j2);
                break;
        }
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        switch (this.f51104a) {
            case 0:
                this.f51106c.mo90l(interfaceC12846r50);
                break;
            case 1:
                this.f51106c.mo90l(interfaceC12846r50);
                break;
            default:
                this.f51106c.mo90l(interfaceC12846r50);
                break;
        }
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
        int i = this.f51104a;
    }
}
