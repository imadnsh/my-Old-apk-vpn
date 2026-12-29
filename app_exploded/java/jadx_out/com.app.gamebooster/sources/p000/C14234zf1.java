package p000;

import java.util.ArrayList;

/* renamed from: zf1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14234zf1 extends S80 {

    /* renamed from: d */
    public static final C14234zf1 f61924d = new C14234zf1(1, 0, 2);

    @Override // p000.S80
    /* renamed from: c */
    public final void mo263c(C0997Ow c0997Ow, InterfaceC8521yh interfaceC8521yh, C11602jW1 c11602jW1, C13366uG1 c13366uG1, InterfaceC9691Tf1 interfaceC9691Tf1) {
        C1009P7 c1009p7;
        int m31564c;
        int m5448e = c0997Ow.m5448e(0);
        if (c11602jW1.f50057n != 0) {
            AbstractC6613gC.m29747a("Cannot move a group while inserting");
        }
        if (m5448e < 0) {
            AbstractC6613gC.m29747a("Parameter offset is out of bounds");
        }
        if (m5448e == 0) {
            return;
        }
        int i = c11602jW1.f50063t;
        int i2 = c11602jW1.f50065v;
        int i3 = c11602jW1.f50064u;
        int i4 = i;
        while (m5448e > 0) {
            i4 += c11602jW1.f50045b[(c11602jW1.m31578r(i4) * 5) + 3];
            if (i4 > i3) {
                AbstractC6613gC.m29747a("Parameter offset is out of bounds");
            }
            m5448e--;
        }
        int i5 = c11602jW1.f50045b[(c11602jW1.m31578r(i4) * 5) + 3];
        int m31568g = c11602jW1.m31568g(c11602jW1.m31578r(c11602jW1.f50063t), c11602jW1.f50045b);
        int m31568g2 = c11602jW1.m31568g(c11602jW1.m31578r(i4), c11602jW1.f50045b);
        int i6 = i4 + i5;
        int m31568g3 = c11602jW1.m31568g(c11602jW1.m31578r(i6), c11602jW1.f50045b);
        int i7 = m31568g3 - m31568g2;
        c11602jW1.m31584x(i7, Math.max(c11602jW1.f50063t - 1, 0));
        c11602jW1.m31583w(i5);
        int[] iArr = c11602jW1.f50045b;
        int m31578r = c11602jW1.m31578r(i6) * 5;
        AbstractC7626li.m32288g0(c11602jW1.m31578r(i) * 5, m31578r, (i5 * 5) + m31578r, iArr, iArr);
        if (i7 > 0) {
            Object[] objArr = c11602jW1.f50046c;
            int m31569h = c11602jW1.m31569h(m31568g2 + i7);
            System.arraycopy(objArr, m31569h, objArr, m31568g, c11602jW1.m31569h(m31568g3 + i7) - m31569h);
        }
        int i8 = m31568g2 + i7;
        int i9 = i8 - m31568g;
        int i10 = c11602jW1.f50054k;
        int i11 = c11602jW1.f50055l;
        int length = c11602jW1.f50046c.length;
        int i12 = c11602jW1.f50056m;
        int i13 = i + i5;
        int i14 = i;
        while (i14 < i13) {
            int m31578r2 = c11602jW1.m31578r(i14);
            int i15 = i9;
            int[] iArr2 = iArr;
            iArr2[(m31578r2 * 5) + 4] = C11602jW1.m31539i(C11602jW1.m31539i(c11602jW1.m31568g(m31578r2, iArr) - i15, i12 < m31578r2 ? 0 : i10, i11, length), c11602jW1.f50054k, c11602jW1.f50055l, c11602jW1.f50046c.length);
            i14++;
            i9 = i15;
            iArr = iArr2;
            i10 = i10;
        }
        int i16 = i6 + i5;
        int m31576p = c11602jW1.m31576p();
        int m30310b = AbstractC11439iW1.m30310b(c11602jW1.f50047d, i6, m31576p);
        ArrayList arrayList = new ArrayList();
        if (m30310b >= 0) {
            while (m30310b < c11602jW1.f50047d.size() && (m31564c = c11602jW1.m31564c((c1009p7 = (C1009P7) c11602jW1.f50047d.get(m30310b)))) >= i6 && m31564c < i16) {
                arrayList.add(c1009p7);
            }
        }
        int i17 = i - i6;
        int size = arrayList.size();
        for (int i18 = 0; i18 < size; i18++) {
            C1009P7 c1009p72 = (C1009P7) arrayList.get(i18);
            int m31564c2 = c11602jW1.m31564c(c1009p72) + i17;
            if (m31564c2 >= c11602jW1.f50050g) {
                c1009p72.f11348a = -(m31576p - m31564c2);
            } else {
                c1009p72.f11348a = m31564c2;
            }
            c11602jW1.f50047d.add(AbstractC11439iW1.m30310b(c11602jW1.f50047d, m31564c2, m31576p), c1009p72);
        }
        if (c11602jW1.m31549I(i6, i5)) {
            AbstractC6613gC.m29747a("Unexpectedly removed anchors");
        }
        c11602jW1.m31573m(i2, c11602jW1.f50064u, i);
        if (i7 > 0) {
            c11602jW1.m31550J(i8, i7, i6 - 1);
        }
    }
}
