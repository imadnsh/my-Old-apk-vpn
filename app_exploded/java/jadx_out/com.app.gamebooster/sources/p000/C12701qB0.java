package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;

/* renamed from: qB0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12701qB0 implements InterfaceC12354o50 {

    /* renamed from: b */
    public InterfaceC12846r50 f55379b;

    /* renamed from: c */
    public int f55380c;

    /* renamed from: d */
    public int f55381d;

    /* renamed from: e */
    public int f55382e;

    /* renamed from: g */
    public C10389c21 f55384g;

    /* renamed from: h */
    public InterfaceC12520p50 f55385h;

    /* renamed from: i */
    public OZ1 f55386i;

    /* renamed from: j */
    public C13816x21 f55387j;

    /* renamed from: a */
    public final ParsableByteArray f55378a = new ParsableByteArray(6);

    /* renamed from: f */
    public long f55383f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x018d  */
    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo87a(p000.InterfaceC12520p50 r26, p000.E80 r27) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12701qB0.mo87a(p50, E80):int");
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        C6756iO c6756iO = (C6756iO) interfaceC12520p50;
        if (m33499f(c6756iO) == 65496) {
            int m33499f = m33499f(c6756iO);
            this.f55381d = m33499f;
            ParsableByteArray parsableByteArray = this.f55378a;
            if (m33499f == 65504) {
                parsableByteArray.reset(2);
                c6756iO.mo5271a(parsableByteArray.getData(), 0, 2, false);
                c6756iO.m30285j(parsableByteArray.readUnsignedShort() - 2, false);
                this.f55381d = m33499f(c6756iO);
            }
            if (this.f55381d == 65505) {
                c6756iO.m30285j(2, false);
                parsableByteArray.reset(6);
                c6756iO.mo5271a(parsableByteArray.getData(), 0, 6, false);
                if (parsableByteArray.readUnsignedInt() == 1165519206 && parsableByteArray.readUnsignedShort() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        if (j == 0) {
            this.f55380c = 0;
            this.f55387j = null;
        } else if (this.f55380c == 5) {
            ((C13816x21) Assertions.checkNotNull(this.f55387j)).mo89c(j, j2);
        }
    }

    /* renamed from: d */
    public final void m33498d() {
        ((InterfaceC12846r50) Assertions.checkNotNull(this.f55379b)).mo4489k();
        this.f55379b.mo4487h(new C6649gl(C1848C.TIME_UNSET));
        this.f55380c = 6;
    }

    /* renamed from: f */
    public final int m33499f(C6756iO c6756iO) {
        ParsableByteArray parsableByteArray = this.f55378a;
        parsableByteArray.reset(2);
        c6756iO.mo5271a(parsableByteArray.getData(), 0, 2, false);
        return parsableByteArray.readUnsignedShort();
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        this.f55379b = interfaceC12846r50;
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
        C13816x21 c13816x21 = this.f55387j;
        if (c13816x21 != null) {
            c13816x21.getClass();
        }
    }
}
