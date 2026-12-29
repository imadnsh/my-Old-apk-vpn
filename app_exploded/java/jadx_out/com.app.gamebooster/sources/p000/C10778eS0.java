package p000;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: eS0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10778eS0 {

    /* renamed from: a */
    public final boolean f44096a;

    /* renamed from: b */
    public final int f44097b;

    /* renamed from: c */
    public final String f44098c;

    public C10778eS0(boolean z, int i, String str) {
        this.f44096a = z;
        this.f44097b = i;
        this.f44098c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10778eS0)) {
            return false;
        }
        C10778eS0 c10778eS0 = (C10778eS0) obj;
        return this.f44096a == c10778eS0.f44096a && this.f44097b == c10778eS0.f44097b && AbstractC10379bz0.m10859k(this.f44098c, c10778eS0.f44098c);
    }

    public final int hashCode() {
        int m2519a = GD0.m2519a(this.f44097b, Boolean.hashCode(this.f44096a) * 31, 31);
        String str = this.f44098c;
        return m2519a + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LogHttpResponse(success=");
        sb.append(this.f44096a);
        sb.append(", statusCode=");
        sb.append(this.f44097b);
        sb.append(", message=");
        return GD0.m2531m(sb, this.f44098c, ')');
    }

    public /* synthetic */ C10778eS0(boolean z, int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, i, (i2 & 4) != 0 ? null : str);
    }
}
