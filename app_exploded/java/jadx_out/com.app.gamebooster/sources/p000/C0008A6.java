package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;

/* renamed from: A6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0008A6 implements InterfaceC12354o50 {

    /* renamed from: c */
    public final ParsableByteArray f62c;

    /* renamed from: d */
    public final ParsableBitArray f63d;

    /* renamed from: e */
    public InterfaceC12846r50 f64e;

    /* renamed from: f */
    public long f65f;

    /* renamed from: h */
    public boolean f67h;

    /* renamed from: i */
    public boolean f68i;

    /* renamed from: a */
    public final C0074B6 f60a = new C0074B6(0, null, true);

    /* renamed from: b */
    public final ParsableByteArray f61b = new ParsableByteArray(2048);

    /* renamed from: g */
    public long f66g = -1;

    public C0008A6(int i) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(10);
        this.f62c = parsableByteArray;
        this.f63d = new ParsableBitArray(parsableByteArray.getData());
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    public final int mo87a(InterfaceC12520p50 interfaceC12520p50, E80 e80) {
        Assertions.checkStateNotNull(this.f64e);
        interfaceC12520p50.getLength();
        ParsableByteArray parsableByteArray = this.f61b;
        int read = interfaceC12520p50.read(parsableByteArray.getData(), 0, 2048);
        boolean z = read == -1;
        if (!this.f68i) {
            this.f64e.mo4487h(new C6649gl(C1848C.TIME_UNSET));
            this.f68i = true;
        }
        if (z) {
            return -1;
        }
        parsableByteArray.setPosition(0);
        parsableByteArray.setLimit(read);
        boolean z2 = this.f67h;
        C0074B6 c0074b6 = this.f60a;
        if (!z2) {
            c0074b6.f845t = this.f65f;
            this.f67h = true;
        }
        c0074b6.mo429a(parsableByteArray);
        return 0;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        int i = 0;
        while (true) {
            ParsableByteArray parsableByteArray = this.f62c;
            interfaceC12520p50.mo5274d(0, parsableByteArray.getData(), 10);
            parsableByteArray.setPosition(0);
            if (parsableByteArray.readUnsignedInt24() != 4801587) {
                break;
            }
            parsableByteArray.skipBytes(3);
            int readSynchSafeInt = parsableByteArray.readSynchSafeInt();
            i += readSynchSafeInt + 10;
            interfaceC12520p50.mo5276f(readSynchSafeInt);
        }
        interfaceC12520p50.mo5272b();
        interfaceC12520p50.mo5276f(i);
        if (this.f66g == -1) {
            this.f66g = i;
        }
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        do {
            ParsableByteArray parsableByteArray2 = this.f62c;
            C6756iO c6756iO = (C6756iO) interfaceC12520p50;
            c6756iO.mo5271a(parsableByteArray2.getData(), 0, 2, false);
            parsableByteArray2.setPosition(0);
            if ((parsableByteArray2.readUnsignedShort() & 65526) == 65520) {
                i3++;
                if (i3 >= 4 && i4 > 188) {
                    return true;
                }
                c6756iO.mo5271a(parsableByteArray2.getData(), 0, 4, false);
                ParsableBitArray parsableBitArray = this.f63d;
                parsableBitArray.setPosition(14);
                int readBits = parsableBitArray.readBits(13);
                if (readBits <= 6) {
                    i2++;
                    c6756iO.f47094f = 0;
                    c6756iO.m30285j(i2, false);
                } else {
                    c6756iO.m30285j(readBits - 6, false);
                    i4 += readBits;
                }
            } else {
                i2++;
                c6756iO.f47094f = 0;
                c6756iO.m30285j(i2, false);
            }
            i3 = 0;
            i4 = 0;
        } while (i2 - i < 8192);
        return false;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        this.f67h = false;
        this.f60a.mo430c();
        this.f65f = j2;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        this.f64e = interfaceC12846r50;
        this.f60a.mo432e(interfaceC12846r50, new C1350UL(0, 1));
        interfaceC12846r50.mo4489k();
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
    }
}
