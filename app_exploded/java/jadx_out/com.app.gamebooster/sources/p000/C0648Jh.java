package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Jh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0648Jh implements InterfaceC0573Ih, InterfaceC0719Kh {

    /* renamed from: a */
    public final float f7336a;

    /* renamed from: b */
    public final boolean f7337b;

    /* renamed from: c */
    public final Function2 f7338c;

    /* renamed from: d */
    public final float f7339d;

    public C0648Jh(float f, boolean z, C0307Eg c0307Eg) {
        this.f7336a = f;
        this.f7337b = z;
        this.f7338c = c0307Eg;
        this.f7339d = f;
    }

    @Override // p000.InterfaceC0573Ih, p000.InterfaceC0719Kh
    /* renamed from: d */
    public final float mo3274d() {
        return this.f7339d;
    }

    @Override // p000.InterfaceC0573Ih
    /* renamed from: e */
    public final void mo3275e(InterfaceC2015cR interfaceC2015cR, int i, int[] iArr, EnumC10270bJ0 enumC10270bJ0, int[] iArr2) {
        int i2;
        int i3;
        if (iArr.length == 0) {
            return;
        }
        int mo1649G = interfaceC2015cR.mo1649G(this.f7336a);
        boolean z = this.f7337b && enumC10270bJ0 == EnumC10270bJ0.f21743b;
        V81 v81 = AbstractC0785Lh.f8811a;
        if (z) {
            i2 = 0;
            i3 = 0;
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i4 = iArr[length];
                int min = Math.min(i2, i - i4);
                iArr2[length] = min;
                i3 = Math.min(mo1649G, (i - min) - i4);
                i2 = iArr2[length] + i4 + i3;
            }
        } else {
            int length2 = iArr.length;
            int i5 = 0;
            i2 = 0;
            i3 = 0;
            int i6 = 0;
            while (i5 < length2) {
                int i7 = iArr[i5];
                int min2 = Math.min(i2, i - i7);
                iArr2[i6] = min2;
                int min3 = Math.min(mo1649G, (i - min2) - i7);
                int i8 = iArr2[i6] + i7 + min3;
                i5++;
                i3 = min3;
                i2 = i8;
                i6++;
            }
        }
        int i9 = i2 - i3;
        Function2 function2 = this.f7338c;
        if (function2 == null || i9 >= i) {
            return;
        }
        int intValue = ((Number) function2.invoke(Integer.valueOf(i - i9), enumC10270bJ0)).intValue();
        int length3 = iArr2.length;
        for (int i10 = 0; i10 < length3; i10++) {
            iArr2[i10] = iArr2[i10] + intValue;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0648Jh)) {
            return false;
        }
        C0648Jh c0648Jh = (C0648Jh) obj;
        return C0432GV.m2636b(this.f7336a, c0648Jh.f7336a) && this.f7337b == c0648Jh.f7337b && AbstractC10379bz0.m10859k(this.f7338c, c0648Jh.f7338c);
    }

    @Override // p000.InterfaceC0719Kh
    /* renamed from: f */
    public final void mo3276f(InterfaceC2015cR interfaceC2015cR, int i, int[] iArr, int[] iArr2) {
        mo3275e(interfaceC2015cR, i, iArr, EnumC10270bJ0.f21742a, iArr2);
    }

    public final int hashCode() {
        int m34587e = AbstractC13186t92.m34587e(Float.hashCode(this.f7336a) * 31, 31, this.f7337b);
        Function2 function2 = this.f7338c;
        return m34587e + (function2 == null ? 0 : function2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7337b ? "" : "Absolute");
        sb.append("Arrangement#spacedAligned(");
        sb.append((Object) C0432GV.m2637c(this.f7336a));
        sb.append(", ");
        sb.append(this.f7338c);
        sb.append(')');
        return sb.toString();
    }
}
