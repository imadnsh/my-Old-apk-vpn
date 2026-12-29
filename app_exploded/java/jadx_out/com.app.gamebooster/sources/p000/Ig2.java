package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class Ig2 {
    /* renamed from: a */
    public abstract Rl2 mo3230a();

    /* renamed from: b */
    public abstract AbstractC13206tI0 mo3231b();

    /* renamed from: c */
    public abstract boolean mo3232c();

    /* renamed from: d */
    public abstract Ig2 mo3233d(C14182zI0 c14182zI0);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ig2)) {
            return false;
        }
        Ig2 ig2 = (Ig2) obj;
        return mo3232c() == ig2.mo3232c() && mo3230a() == ig2.mo3230a() && mo3231b().equals(ig2.mo3231b());
    }

    public final int hashCode() {
        int hashCode = mo3230a().hashCode();
        if (Ug2.m7399l(mo3231b())) {
            return (hashCode * 31) + 19;
        }
        return (hashCode * 31) + (mo3232c() ? 17 : mo3231b().hashCode());
    }

    public final String toString() {
        if (mo3232c()) {
            return "*";
        }
        if (mo3230a() == Rl2.f13333c) {
            return mo3231b().toString();
        }
        return mo3230a() + " " + mo3231b();
    }
}
