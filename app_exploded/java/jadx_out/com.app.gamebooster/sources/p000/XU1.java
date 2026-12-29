package p000;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class XU1 implements InterfaceC12354o50 {

    /* renamed from: a */
    public final int f17699a;

    /* renamed from: b */
    public final int f17700b;

    /* renamed from: c */
    public final String f17701c;

    /* renamed from: d */
    public int f17702d;

    /* renamed from: e */
    public int f17703e;

    /* renamed from: f */
    public InterfaceC12846r50 f17704f;

    /* renamed from: g */
    public Yc2 f17705g;

    public XU1(int i, int i2, String str) {
        this.f17699a = i;
        this.f17700b = i2;
        this.f17701c = str;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    public final int mo87a(InterfaceC12520p50 interfaceC12520p50, E80 e80) {
        int i = this.f17703e;
        if (i != 1) {
            if (i == 2) {
                return -1;
            }
            throw new IllegalStateException();
        }
        int mo3881d = ((Yc2) Assertions.checkNotNull(this.f17705g)).mo3881d(interfaceC12520p50, 1024, true);
        if (mo3881d != -1) {
            this.f17702d += mo3881d;
            return 0;
        }
        this.f17703e = 2;
        this.f17705g.mo3878a(0L, 1, this.f17702d, 0, null);
        this.f17702d = 0;
        return 0;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        int i = this.f17700b;
        int i2 = this.f17699a;
        Assertions.checkState((i2 == -1 || i == -1) ? false : true);
        ParsableByteArray parsableByteArray = new ParsableByteArray(i);
        ((C6756iO) interfaceC12520p50).mo5271a(parsableByteArray.getData(), 0, i, false);
        return parsableByteArray.readUnsignedShort() == i2;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        if (j == 0 || this.f17703e == 1) {
            this.f17703e = 1;
            this.f17702d = 0;
        }
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        this.f17704f = interfaceC12846r50;
        Yc2 mo4490n = interfaceC12846r50.mo4490n(1024, 4);
        this.f17705g = mo4490n;
        mo4490n.mo3880c(new Format.Builder().setSampleMimeType(this.f17701c).build());
        this.f17704f.mo4489k();
        this.f17704f.mo4487h(new C10458cV1());
        this.f17703e = 1;
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
    }
}
