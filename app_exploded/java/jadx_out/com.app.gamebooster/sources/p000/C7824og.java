package p000;

/* renamed from: og */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7824og {

    /* renamed from: a */
    public final String f54188a;

    /* renamed from: b */
    public final boolean f54189b;

    /* renamed from: c */
    public final boolean f54190c;

    public C7824og(String str, boolean z, boolean z2) {
        this.f54188a = str;
        this.f54189b = z;
        this.f54190c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7824og)) {
            return false;
        }
        C7824og c7824og = (C7824og) obj;
        return AbstractC10379bz0.m10859k(this.f54188a, c7824og.f54188a) && this.f54189b == c7824og.f54189b && this.f54190c == c7824og.f54190c;
    }

    public final int hashCode() {
        String str = this.f54188a;
        return Boolean.hashCode(this.f54190c) + AbstractC13186t92.m34587e((str == null ? 0 : str.hashCode()) * 31, 31, this.f54189b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppIdResolution(appId=");
        sb.append(this.f54188a);
        sb.append(", forceCreateUser=");
        sb.append(this.f54189b);
        sb.append(", failed=");
        return GD0.m2532n(sb, this.f54190c, ')');
    }
}
