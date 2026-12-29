package p000;

/* renamed from: er0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10845er0 {

    /* renamed from: c */
    public static final C10845er0 f44427c = new C10845er0("UNKNOWN", null);

    /* renamed from: a */
    public final String f44428a;

    /* renamed from: b */
    public final String f44429b;

    public C10845er0(String str, String str2) {
        this.f44428a = str;
        this.f44429b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10845er0)) {
            return false;
        }
        C10845er0 c10845er0 = (C10845er0) obj;
        return AbstractC10379bz0.m10859k(this.f44428a, c10845er0.f44428a) && AbstractC10379bz0.m10859k(this.f44429b, c10845er0.f44429b);
    }

    public final int hashCode() {
        int hashCode = this.f44428a.hashCode() * 31;
        String str = this.f44429b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return this.f44428a;
    }
}
