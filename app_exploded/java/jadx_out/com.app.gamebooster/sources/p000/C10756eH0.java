package p000;

/* renamed from: eH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10756eH0 extends AbstractC13693wH0 {

    /* renamed from: a */
    public final String f44000a;

    /* renamed from: b */
    public final int f44001b;

    /* renamed from: c */
    public final String f44002c;

    public C10756eH0(String str, int i) {
        AbstractC10379bz0.m10865q(str, "className");
        this.f44000a = str;
        this.f44001b = i;
        if (i <= 0) {
            throw new IllegalArgumentException("ArrayKClassValue must have at least one dimension. For regular X::class argument, use KClassValue.");
        }
        StringBuilder sb = new StringBuilder("ArrayKClassValue(");
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("kotlin/Array<");
        }
        sb.append(this.f44000a);
        int i3 = this.f44001b;
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(">");
        }
        sb.append(")");
        this.f44002c = sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10756eH0)) {
            return false;
        }
        C10756eH0 c10756eH0 = (C10756eH0) obj;
        return AbstractC10379bz0.m10859k(this.f44000a, c10756eH0.f44000a) && this.f44001b == c10756eH0.f44001b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f44001b) + (this.f44000a.hashCode() * 31);
    }

    public final String toString() {
        return this.f44002c;
    }
}
