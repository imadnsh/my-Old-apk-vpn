package p000;

import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* renamed from: xO0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13870xO0 extends AbstractC12738qS1 {

    /* renamed from: a */
    public final List f60350a;

    /* renamed from: b */
    public final List f60351b;

    /* renamed from: c */
    public final long f60352c;

    /* renamed from: d */
    public final long f60353d;

    public C13870xO0(List list, ArrayList arrayList, long j, long j2) {
        this.f60350a = list;
        this.f60351b = arrayList;
        this.f60352c = j;
        this.f60353d = j2;
    }

    @Override // p000.AbstractC12738qS1
    /* renamed from: createShader-uvyYCjk */
    public final Shader mo36438createShaderuvyYCjk(long j) {
        long j2 = this.f60352c;
        int i = (int) (j2 >> 32);
        if (Float.intBitsToFloat(i) == Float.POSITIVE_INFINITY) {
            i = (int) (j >> 32);
        }
        float intBitsToFloat = Float.intBitsToFloat(i);
        int i2 = (int) (j2 & 4294967295L);
        if (Float.intBitsToFloat(i2) == Float.POSITIVE_INFINITY) {
            i2 = (int) (j & 4294967295L);
        }
        float intBitsToFloat2 = Float.intBitsToFloat(i2);
        long j3 = this.f60353d;
        int i3 = (int) (j3 >> 32);
        if (Float.intBitsToFloat(i3) == Float.POSITIVE_INFINITY) {
            i3 = (int) (j >> 32);
        }
        float intBitsToFloat3 = Float.intBitsToFloat(i3);
        int i4 = (int) (j3 & 4294967295L);
        if (Float.intBitsToFloat(i4) == Float.POSITIVE_INFINITY) {
            i4 = (int) (j & 4294967295L);
        }
        float intBitsToFloat4 = Float.intBitsToFloat(i4);
        return FB1.m2132G((Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L), this.f60350a, this.f60351b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13870xO0)) {
            return false;
        }
        C13870xO0 c13870xO0 = (C13870xO0) obj;
        return this.f60350a.equals(c13870xO0.f60350a) && AbstractC10379bz0.m10859k(this.f60351b, c13870xO0.f60351b) && C13089sd1.m34277b(this.f60352c, c13870xO0.f60352c) && C13089sd1.m34277b(this.f60353d, c13870xO0.f60353d);
    }

    @Override // p000.AbstractC1191Rq
    /* renamed from: getIntrinsicSize-NH-jbRc */
    public final long mo36437getIntrinsicSizeNHjbRc() {
        float f;
        float intBitsToFloat;
        float intBitsToFloat2;
        long j = this.f60352c;
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        boolean isInfinite = Float.isInfinite(intBitsToFloat3);
        float f2 = Float.NaN;
        long j2 = this.f60353d;
        if (!isInfinite && !Float.isNaN(intBitsToFloat3)) {
            float intBitsToFloat4 = Float.intBitsToFloat((int) (j2 >> 32));
            if (!Float.isInfinite(intBitsToFloat4) && !Float.isNaN(intBitsToFloat4)) {
                f = Math.abs(Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32)));
                intBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
                if (!Float.isInfinite(intBitsToFloat) && !Float.isNaN(intBitsToFloat)) {
                    intBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
                    if (!Float.isInfinite(intBitsToFloat2) && !Float.isNaN(intBitsToFloat2)) {
                        f2 = Math.abs(Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L)));
                    }
                }
                return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
            }
        }
        f = Float.NaN;
        intBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        if (!Float.isInfinite(intBitsToFloat)) {
            intBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
            if (!Float.isInfinite(intBitsToFloat2)) {
                f2 = Math.abs(Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L)));
            }
        }
        return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
    }

    public final int hashCode() {
        int hashCode = this.f60350a.hashCode() * 31;
        List list = this.f60351b;
        return Integer.hashCode(0) + AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f((hashCode + (list != null ? list.hashCode() : 0)) * 31, 31, this.f60352c), 31, this.f60353d);
    }

    public final String toString() {
        String str;
        long j = this.f60352c;
        String str2 = "";
        if (((((j & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0) {
            str = "start=" + ((Object) C13089sd1.m34284i(j)) + ", ";
        } else {
            str = "";
        }
        long j2 = this.f60353d;
        if (((((j2 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0) {
            str2 = "end=" + ((Object) C13089sd1.m34284i(j2)) + ", ";
        }
        return "LinearGradient(colors=" + this.f60350a + ", stops=" + this.f60351b + ", " + str + str2 + "tileMode=" + ((Object) "Clamp") + ')';
    }
}
