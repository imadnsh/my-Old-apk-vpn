package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.ParsableByteArray;

/* renamed from: r2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7999r2 implements InterfaceC12354o50 {

    /* renamed from: a */
    public final C8076s2 f55909a = new C8076s2();

    /* renamed from: b */
    public final ParsableByteArray f55910b = new ParsableByteArray(2786);

    /* renamed from: c */
    public boolean f55911c;

    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    public final int mo87a(InterfaceC12520p50 interfaceC12520p50, E80 e80) {
        ParsableByteArray parsableByteArray = this.f55910b;
        int read = interfaceC12520p50.read(parsableByteArray.getData(), 0, 2786);
        if (read == -1) {
            return -1;
        }
        parsableByteArray.setPosition(0);
        parsableByteArray.setLimit(read);
        boolean z = this.f55911c;
        C8076s2 c8076s2 = this.f55909a;
        if (!z) {
            c8076s2.f56642m = 0L;
            this.f55911c = true;
        }
        c8076s2.mo429a(parsableByteArray);
        return 0;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        C6756iO c6756iO;
        int m34548a;
        ParsableByteArray parsableByteArray = new ParsableByteArray(10);
        int i = 0;
        while (true) {
            c6756iO = (C6756iO) interfaceC12520p50;
            c6756iO.mo5271a(parsableByteArray.getData(), 0, 10, false);
            parsableByteArray.setPosition(0);
            if (parsableByteArray.readUnsignedInt24() != 4801587) {
                break;
            }
            parsableByteArray.skipBytes(3);
            int readSynchSafeInt = parsableByteArray.readSynchSafeInt();
            i += readSynchSafeInt + 10;
            c6756iO.m30285j(readSynchSafeInt, false);
        }
        c6756iO.f47094f = 0;
        c6756iO.m30285j(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            c6756iO.mo5271a(parsableByteArray.getData(), 0, 6, false);
            parsableByteArray.setPosition(0);
            if (parsableByteArray.readUnsignedShort() != 2935) {
                c6756iO.f47094f = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                c6756iO.m30285j(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] data = parsableByteArray.getData();
                if (data.length < 6) {
                    m34548a = -1;
                } else if (((data[5] & 248) >> 3) > 10) {
                    m34548a = ((((data[2] & 7) << 8) | (data[3] & 255)) + 1) * 2;
                } else {
                    byte b = data[4];
                    m34548a = AbstractC8142t2.m34548a((b & 192) >> 6, b & 63);
                }
                if (m34548a == -1) {
                    break;
                }
                c6756iO.m30285j(m34548a - 6, false);
            }
        }
        return false;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        this.f55911c = false;
        this.f55909a.mo430c();
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        this.f55909a.mo432e(interfaceC12846r50, new C1350UL(0, 1));
        interfaceC12846r50.mo4489k();
        interfaceC12846r50.mo4487h(new C6649gl(C1848C.TIME_UNSET));
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
    }
}
