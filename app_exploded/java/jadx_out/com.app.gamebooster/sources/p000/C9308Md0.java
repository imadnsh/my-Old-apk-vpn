package p000;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;

/* renamed from: Md0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9308Md0 {

    /* renamed from: a */
    public final Yc2 f9448a;

    /* renamed from: d */
    public C10152ad2 f9451d;

    /* renamed from: e */
    public C8567zP f9452e;

    /* renamed from: f */
    public int f9453f;

    /* renamed from: g */
    public int f9454g;

    /* renamed from: h */
    public int f9455h;

    /* renamed from: i */
    public int f9456i;

    /* renamed from: l */
    public boolean f9459l;

    /* renamed from: b */
    public final Sc2 f9449b = new Sc2();

    /* renamed from: c */
    public final ParsableByteArray f9450c = new ParsableByteArray();

    /* renamed from: j */
    public final ParsableByteArray f9457j = new ParsableByteArray(1);

    /* renamed from: k */
    public final ParsableByteArray f9458k = new ParsableByteArray();

    public C9308Md0(Yc2 yc2, C10152ad2 c10152ad2, C8567zP c8567zP) {
        this.f9448a = yc2;
        this.f9451d = c10152ad2;
        this.f9452e = c8567zP;
        this.f9451d = c10152ad2;
        this.f9452e = c8567zP;
        yc2.mo3880c(c10152ad2.f20188a.f11704f);
        m4760d();
    }

    /* renamed from: a */
    public final Rc2 m4757a() {
        if (!this.f9459l) {
            return null;
        }
        Sc2 sc2 = this.f9449b;
        int i = ((C8567zP) Util.castNonNull(sc2.f14006a)).f61813a;
        Rc2 rc2 = sc2.f14018m;
        if (rc2 == null) {
            rc2 = this.f9451d.f20188a.f11709k[i];
        }
        if (rc2 == null || !rc2.f13245a) {
            return null;
        }
        return rc2;
    }

    /* renamed from: b */
    public final boolean m4758b() {
        this.f9453f++;
        if (!this.f9459l) {
            return false;
        }
        int i = this.f9454g + 1;
        this.f9454g = i;
        int[] iArr = this.f9449b.f14012g;
        int i2 = this.f9455h;
        if (i != iArr[i2]) {
            return true;
        }
        this.f9455h = i2 + 1;
        this.f9454g = 0;
        return false;
    }

    /* renamed from: c */
    public final int m4759c(int i, int i2) {
        ParsableByteArray parsableByteArray;
        Rc2 m4757a = m4757a();
        if (m4757a == null) {
            return 0;
        }
        int i3 = m4757a.f13248d;
        Sc2 sc2 = this.f9449b;
        if (i3 != 0) {
            parsableByteArray = sc2.f14019n;
        } else {
            byte[] bArr = (byte[]) Util.castNonNull(m4757a.f13249e);
            int length = bArr.length;
            ParsableByteArray parsableByteArray2 = this.f9458k;
            parsableByteArray2.reset(bArr, length);
            i3 = bArr.length;
            parsableByteArray = parsableByteArray2;
        }
        boolean z = sc2.f14016k && sc2.f14017l[this.f9453f];
        boolean z2 = z || i2 != 0;
        ParsableByteArray parsableByteArray3 = this.f9457j;
        parsableByteArray3.getData()[0] = (byte) ((z2 ? 128 : 0) | i3);
        parsableByteArray3.setPosition(0);
        Yc2 yc2 = this.f9448a;
        yc2.mo3879b(parsableByteArray3, 1, 1);
        yc2.mo3879b(parsableByteArray, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        ParsableByteArray parsableByteArray4 = this.f9450c;
        if (!z) {
            parsableByteArray4.reset(8);
            byte[] data = parsableByteArray4.getData();
            data[0] = 0;
            data[1] = 1;
            data[2] = (byte) 0;
            data[3] = (byte) (i2 & 255);
            data[4] = (byte) ((i >> 24) & 255);
            data[5] = (byte) ((i >> 16) & 255);
            data[6] = (byte) ((i >> 8) & 255);
            data[7] = (byte) (i & 255);
            yc2.mo3879b(parsableByteArray4, 8, 1);
            return i3 + 9;
        }
        ParsableByteArray parsableByteArray5 = sc2.f14019n;
        int readUnsignedShort = parsableByteArray5.readUnsignedShort();
        parsableByteArray5.skipBytes(-2);
        int i4 = (readUnsignedShort * 6) + 2;
        if (i2 != 0) {
            parsableByteArray4.reset(i4);
            byte[] data2 = parsableByteArray4.getData();
            parsableByteArray5.readBytes(data2, 0, i4);
            int i5 = (((data2[2] & 255) << 8) | (data2[3] & 255)) + i2;
            data2[2] = (byte) ((i5 >> 8) & 255);
            data2[3] = (byte) (i5 & 255);
        } else {
            parsableByteArray4 = parsableByteArray5;
        }
        yc2.mo3879b(parsableByteArray4, i4, 1);
        return i3 + 1 + i4;
    }

    /* renamed from: d */
    public final void m4760d() {
        Sc2 sc2 = this.f9449b;
        sc2.f14009d = 0;
        sc2.f14021p = 0L;
        sc2.f14022q = false;
        sc2.f14016k = false;
        sc2.f14020o = false;
        sc2.f14018m = null;
        this.f9453f = 0;
        this.f9455h = 0;
        this.f9454g = 0;
        this.f9456i = 0;
        this.f9459l = false;
    }
}
