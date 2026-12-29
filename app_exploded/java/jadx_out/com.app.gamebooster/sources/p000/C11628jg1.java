package p000;

/* renamed from: jg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11628jg1 extends QF0 {

    /* renamed from: f */
    public S80[] f50226f;

    /* renamed from: g */
    public int f50227g;

    /* renamed from: h */
    public int[] f50228h;

    /* renamed from: i */
    public int f50229i;

    /* renamed from: j */
    public Object[] f50230j;

    /* renamed from: k */
    public int f50231k;

    public C11628jg1() {
        super(21);
        this.f50226f = new S80[16];
        this.f50228h = new int[16];
        this.f50230j = new Object[16];
    }

    /* renamed from: W */
    public final void m31726W() {
        this.f50227g = 0;
        this.f50229i = 0;
        AbstractC7626li.m32298q0(0, this.f50231k, null, this.f50230j);
        this.f50231k = 0;
    }

    /* renamed from: X */
    public final void m31727X(InterfaceC8521yh interfaceC8521yh, C11602jW1 c11602jW1, C13366uG1 c13366uG1, InterfaceC9691Tf1 interfaceC9691Tf1) {
        if (m31729Z()) {
            C0997Ow c0997Ow = new C0997Ow(this, 2);
            C11628jg1 c11628jg1 = (C11628jg1) c0997Ow.f11263e;
            while (true) {
                S80 s80 = c11628jg1.f50226f[c0997Ow.f11260b];
                C1009P7 mo6662e = s80.mo6662e(c0997Ow);
                InterfaceC8521yh interfaceC8521yh2 = interfaceC8521yh;
                C11602jW1 c11602jW12 = c11602jW1;
                C13366uG1 c13366uG12 = c13366uG1;
                InterfaceC9691Tf1 interfaceC9691Tf12 = interfaceC9691Tf1;
                try {
                    s80.mo263c(c0997Ow, interfaceC8521yh2, c11602jW12, c13366uG12, interfaceC9691Tf12);
                    int i = c0997Ow.f11260b;
                    int i2 = c11628jg1.f50227g;
                    if (i < i2) {
                        S80 s802 = c11628jg1.f50226f[i];
                        c0997Ow.f11261c += s802.f13696b;
                        c0997Ow.f11262d += s802.f13697c;
                        int i3 = i + 1;
                        c0997Ow.f11260b = i3;
                        if (i3 >= i2) {
                            break;
                        }
                        interfaceC8521yh = interfaceC8521yh2;
                        c11602jW1 = c11602jW12;
                        c13366uG1 = c13366uG12;
                        interfaceC9691Tf1 = interfaceC9691Tf12;
                    } else {
                        break;
                    }
                } finally {
                }
            }
        }
        m31726W();
    }

    /* renamed from: Y */
    public final boolean m31728Y() {
        return this.f50227g == 0;
    }

    /* renamed from: Z */
    public final boolean m31729Z() {
        return this.f50227g != 0;
    }

    /* renamed from: a0 */
    public final void m31730a0(S80 s80) {
        int i = this.f50227g;
        S80[] s80Arr = this.f50226f;
        if (i == s80Arr.length) {
            S80[] s80Arr2 = new S80[(i > 1024 ? 1024 : i) + i];
            System.arraycopy(s80Arr, 0, s80Arr2, 0, i);
            this.f50226f = s80Arr2;
        }
        int i2 = this.f50229i;
        int i3 = s80.f13696b;
        int i4 = s80.f13697c;
        int i5 = i2 + i3;
        int[] iArr = this.f50228h;
        int length = iArr.length;
        if (i5 > length) {
            int i6 = (length > 1024 ? 1024 : length) + length;
            if (i6 >= i5) {
                i5 = i6;
            }
            int[] iArr2 = new int[i5];
            AbstractC7626li.m32288g0(0, 0, length, iArr, iArr2);
            this.f50228h = iArr2;
        }
        int i7 = this.f50231k + i4;
        Object[] objArr = this.f50230j;
        int length2 = objArr.length;
        if (i7 > length2) {
            int i8 = (length2 <= 1024 ? length2 : 1024) + length2;
            if (i8 >= i7) {
                i7 = i8;
            }
            Object[] objArr2 = new Object[i7];
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.f50230j = objArr2;
        }
        S80[] s80Arr3 = this.f50226f;
        int i9 = this.f50227g;
        this.f50227g = i9 + 1;
        s80Arr3[i9] = s80;
        this.f50229i += s80.f13696b;
        this.f50231k += i4;
    }
}
