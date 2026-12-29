package p000;

/* renamed from: h60, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11216h60 {

    /* renamed from: a */
    public final int f46040a;

    /* renamed from: b */
    public final String f46041b;

    public C11216h60(int i, String str) {
        this.f46040a = i;
        this.f46041b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11216h60)) {
            return false;
        }
        C11216h60 c11216h60 = (C11216h60) obj;
        return this.f46040a == c11216h60.f46040a && AbstractC10379bz0.m10859k(this.f46041b, c11216h60.f46041b);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.f46040a) * 31;
        String str = this.f46041b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeatureFlagsHttpResponse(statusCode=");
        sb.append(this.f46040a);
        sb.append(", body=");
        return GD0.m2531m(sb, this.f46041b, ')');
    }
}
