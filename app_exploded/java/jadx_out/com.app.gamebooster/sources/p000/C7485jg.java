package p000;

import com.ironsource.C5126m4;

/* renamed from: jg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7485jg {

    /* renamed from: a */
    public final String f50186a;

    /* renamed from: b */
    public final String f50187b;

    /* renamed from: c */
    public final String f50188c;

    public C7485jg(String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(str2, C5126m4.i.f35933K0);
        this.f50186a = str;
        this.f50187b = str2;
        this.f50188c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7485jg)) {
            return false;
        }
        C7485jg c7485jg = (C7485jg) obj;
        return AbstractC10379bz0.m10859k(this.f50186a, c7485jg.f50186a) && AbstractC10379bz0.m10859k(this.f50187b, c7485jg.f50187b) && AbstractC10379bz0.m10859k(this.f50188c, c7485jg.f50188c);
    }

    public final int hashCode() {
        return this.f50188c.hashCode() + AbstractC13186t92.m34585c(this.f50186a.hashCode() * 31, 31, this.f50187b);
    }

    public final String toString() {
        return AbstractC0804Lz.m4595l(this.f50188c, ")", AbstractC13186t92.m34593k("AppData(name=", this.f50186a, ", icon=", this.f50187b, ", packageName="));
    }
}
