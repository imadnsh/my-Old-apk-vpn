package p000;

import java.util.Arrays;

/* renamed from: gc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11126gc0 implements InterfaceC10800ec0 {

    /* renamed from: a */
    public final float[] f45687a;

    /* renamed from: b */
    public final float[] f45688b;

    public C11126gc0(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.f45687a = fArr;
        this.f45688b = fArr2;
    }

    @Override // p000.InterfaceC10800ec0
    /* renamed from: a */
    public final float mo29162a(float f) {
        return W81.m7855j(f, this.f45688b, this.f45687a);
    }

    @Override // p000.InterfaceC10800ec0
    /* renamed from: b */
    public final float mo29163b(float f) {
        return W81.m7855j(f, this.f45687a, this.f45688b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C11126gc0)) {
            return false;
        }
        C11126gc0 c11126gc0 = (C11126gc0) obj;
        return Arrays.equals(this.f45687a, c11126gc0.f45687a) && Arrays.equals(this.f45688b, c11126gc0.f45688b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f45688b) + (Arrays.hashCode(this.f45687a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FontScaleConverter{fromSpValues=");
        String arrays = Arrays.toString(this.f45687a);
        AbstractC10379bz0.m10864p(arrays, "toString(...)");
        sb.append(arrays);
        sb.append(", toDpValues=");
        String arrays2 = Arrays.toString(this.f45688b);
        AbstractC10379bz0.m10864p(arrays2, "toString(...)");
        sb.append(arrays2);
        sb.append('}');
        return sb.toString();
    }
}
