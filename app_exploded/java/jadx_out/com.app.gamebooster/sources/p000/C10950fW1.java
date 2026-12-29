package p000;

import androidx.media3.common.C1848C;
import java.util.ArrayList;

/* renamed from: fW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10950fW1 {

    /* renamed from: a */
    public final C11113gW1 f45013a;

    /* renamed from: b */
    public final int[] f45014b;

    /* renamed from: c */
    public final int f45015c;

    /* renamed from: d */
    public Object[] f45016d;

    /* renamed from: e */
    public final int f45017e;

    /* renamed from: f */
    public boolean f45018f;

    /* renamed from: g */
    public int f45019g;

    /* renamed from: h */
    public int f45020h;

    /* renamed from: i */
    public int f45021i;

    /* renamed from: j */
    public final C9078Hx0 f45022j;

    /* renamed from: k */
    public int f45023k;

    /* renamed from: l */
    public int f45024l;

    /* renamed from: m */
    public int f45025m;

    /* renamed from: n */
    public boolean f45026n;

    public C10950fW1(C11113gW1 c11113gW1) {
        this.f45013a = c11113gW1;
        this.f45014b = c11113gW1.f45627a;
        int i = c11113gW1.f45628b;
        this.f45015c = i;
        this.f45016d = c11113gW1.f45629c;
        this.f45017e = c11113gW1.f45630d;
        this.f45020h = i;
        this.f45021i = -1;
        this.f45022j = new C9078Hx0();
    }

    /* renamed from: a */
    public final C1009P7 m29451a(int i) {
        ArrayList arrayList = this.f45013a.f45635i;
        int m30313e = AbstractC11439iW1.m30313e(arrayList, i, this.f45015c);
        if (m30313e >= 0) {
            return (C1009P7) arrayList.get(m30313e);
        }
        C1009P7 c1009p7 = new C1009P7(i);
        arrayList.add(-(m30313e + 1), c1009p7);
        return c1009p7;
    }

    /* renamed from: b */
    public final Object m29452b(int i, int[] iArr) {
        int i2 = i * 5;
        int i3 = iArr[i2 + 1];
        if ((268435456 & i3) != 0) {
            return this.f45016d[i2 >= iArr.length ? iArr.length : iArr[i2 + 4] + Integer.bitCount(i3 >> 29)];
        }
        return C1472WB.f16785a;
    }

    /* renamed from: c */
    public final void m29453c() {
        this.f45018f = true;
        C11113gW1 c11113gW1 = this.f45013a;
        c11113gW1.getClass();
        if (this.f45013a != c11113gW1 || c11113gW1.f45631e <= 0) {
            AbstractC6613gC.m29747a("Unexpected reader close()");
        }
        c11113gW1.f45631e--;
        this.f45016d = new Object[0];
    }

    /* renamed from: d */
    public final boolean m29454d(int i) {
        return (this.f45014b[(i * 5) + 1] & 67108864) != 0;
    }

    /* renamed from: e */
    public final void m29455e() {
        if (this.f45023k == 0) {
            if (!(this.f45019g == this.f45020h)) {
                AbstractC6613gC.m29747a("endGroup() not called at the end of a group");
            }
            int i = (this.f45021i * 5) + 2;
            int[] iArr = this.f45014b;
            int i2 = iArr[i];
            this.f45021i = i2;
            int i3 = this.f45015c;
            this.f45020h = i2 < 0 ? i3 : AbstractC11439iW1.m30309a(i2, iArr) + i2;
            int m3383b = this.f45022j.m3383b();
            if (m3383b < 0) {
                this.f45024l = 0;
                this.f45025m = 0;
            } else {
                this.f45024l = m3383b;
                this.f45025m = i2 >= i3 - 1 ? this.f45017e : iArr[((i2 + 1) * 5) + 4];
            }
        }
    }

    /* renamed from: f */
    public final Object m29456f() {
        int i = this.f45019g;
        if (i < this.f45020h) {
            return m29452b(i, this.f45014b);
        }
        return 0;
    }

    /* renamed from: g */
    public final int m29457g() {
        int i = this.f45019g;
        if (i >= this.f45020h) {
            return 0;
        }
        return this.f45014b[i * 5];
    }

    /* renamed from: h */
    public final Object m29458h(int i, int i2) {
        int[] iArr = this.f45014b;
        int m30311c = AbstractC11439iW1.m30311c(i, iArr);
        int i3 = i + 1;
        int i4 = m30311c + i2;
        return i4 < (i3 < this.f45015c ? iArr[(i3 * 5) + 4] : this.f45017e) ? this.f45016d[i4] : C1472WB.f16785a;
    }

    /* renamed from: i */
    public final int m29459i(int i) {
        return this.f45014b[i * 5];
    }

    /* renamed from: j */
    public final boolean m29460j(int i) {
        return (this.f45014b[(i * 5) + 1] & C1848C.BUFFER_FLAG_FIRST_SAMPLE) != 0;
    }

    /* renamed from: k */
    public final boolean m29461k(int i) {
        return (this.f45014b[(i * 5) + 1] & C1848C.BUFFER_FLAG_LAST_SAMPLE) != 0;
    }

    /* renamed from: l */
    public final boolean m29462l(int i) {
        return (this.f45014b[(i * 5) + 1] & 1073741824) != 0;
    }

    /* renamed from: m */
    public final Object m29463m() {
        int i;
        if (this.f45023k > 0 || (i = this.f45024l) >= this.f45025m) {
            this.f45026n = false;
            return C1472WB.f16785a;
        }
        this.f45026n = true;
        Object[] objArr = this.f45016d;
        this.f45024l = i + 1;
        return objArr[i];
    }

    /* renamed from: n */
    public final Object m29464n(int i) {
        int i2 = i * 5;
        int[] iArr = this.f45014b;
        int i3 = iArr[i2 + 1] & 1073741824;
        if (i3 != 0) {
            return i3 != 0 ? this.f45016d[iArr[i2 + 4]] : C1472WB.f16785a;
        }
        return null;
    }

    /* renamed from: o */
    public final int m29465o(int i) {
        return this.f45014b[(i * 5) + 1] & 67108863;
    }

    /* renamed from: p */
    public final Object m29466p(int i, int[] iArr) {
        int i2 = i * 5;
        int i3 = iArr[i2 + 1];
        if ((536870912 & i3) == 0) {
            return null;
        }
        return this.f45016d[Integer.bitCount(i3 >> 30) + iArr[i2 + 4]];
    }

    /* renamed from: q */
    public final int m29467q(int i) {
        return this.f45014b[(i * 5) + 2];
    }

    /* renamed from: r */
    public final void m29468r(int i) {
        if (!(this.f45023k == 0)) {
            AbstractC6613gC.m29747a("Cannot reposition while in an empty region");
        }
        this.f45019g = i;
        int[] iArr = this.f45014b;
        int i2 = this.f45015c;
        int i3 = i < i2 ? iArr[(i * 5) + 2] : -1;
        if (i3 != this.f45021i) {
            this.f45021i = i3;
            if (i3 < 0) {
                this.f45020h = i2;
            } else {
                this.f45020h = AbstractC11439iW1.m30309a(i3, iArr) + i3;
            }
            this.f45024l = 0;
            this.f45025m = 0;
        }
    }

    /* renamed from: s */
    public final int m29469s() {
        if (!(this.f45023k == 0)) {
            AbstractC6613gC.m29747a("Cannot skip while in an empty region");
        }
        int i = this.f45019g;
        int[] iArr = this.f45014b;
        int i2 = (iArr[(i * 5) + 1] & 1073741824) == 0 ? iArr[(i * 5) + 1] & 67108863 : 1;
        this.f45019g = AbstractC11439iW1.m30309a(i, iArr) + i;
        return i2;
    }

    /* renamed from: t */
    public final void m29470t() {
        if (!(this.f45023k == 0)) {
            AbstractC6613gC.m29747a("Cannot skip the enclosing group while in an empty region");
        }
        this.f45019g = this.f45020h;
        this.f45024l = 0;
        this.f45025m = 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotReader(current=");
        sb.append(this.f45019g);
        sb.append(", key=");
        sb.append(m29457g());
        sb.append(", parent=");
        sb.append(this.f45021i);
        sb.append(", end=");
        return AbstractC8323vk.m35204o(sb, this.f45020h, ')');
    }

    /* renamed from: u */
    public final void m29471u() {
        if (this.f45023k <= 0) {
            int i = this.f45021i;
            int i2 = this.f45019g;
            int[] iArr = this.f45014b;
            if (!(iArr[(i2 * 5) + 2] == i)) {
                AbstractC9119Iq1.m3678a("Invalid slot table detected");
            }
            int i3 = this.f45024l;
            int i4 = this.f45025m;
            C9078Hx0 c9078Hx0 = this.f45022j;
            if (i3 == 0 && i4 == 0) {
                c9078Hx0.m3384c(-1);
            } else {
                c9078Hx0.m3384c(i3);
            }
            this.f45021i = i2;
            this.f45020h = AbstractC11439iW1.m30309a(i2, iArr) + i2;
            int i5 = i2 + 1;
            this.f45019g = i5;
            this.f45024l = AbstractC11439iW1.m30311c(i2, iArr);
            this.f45025m = i2 >= this.f45015c - 1 ? this.f45017e : iArr[(i5 * 5) + 4];
        }
    }
}
