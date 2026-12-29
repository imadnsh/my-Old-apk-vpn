package p000;

import com.ironsource.C3629T1;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: Rc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9576Rc0 {

    /* renamed from: c */
    public static final C9576Rc0 f13236c = new C9576Rc0("");

    /* renamed from: a */
    public final C9630Sc0 f13237a;

    /* renamed from: b */
    public transient C9576Rc0 f13238b;

    public C9576Rc0(String str) {
        AbstractC10379bz0.m10865q(str, "fqName");
        this.f13237a = new C9630Sc0(this, str);
    }

    /* renamed from: a */
    public final C9576Rc0 m6438a(C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return new C9576Rc0(this.f13237a.m6758a(c12352o41), this);
    }

    /* renamed from: b */
    public final C9576Rc0 m6439b() {
        C9576Rc0 c9576Rc0 = this.f13238b;
        if (c9576Rc0 != null) {
            return c9576Rc0;
        }
        C9630Sc0 c9630Sc0 = this.f13237a;
        if (c9630Sc0.m6760c()) {
            throw new IllegalStateException("root");
        }
        C9630Sc0 c9630Sc02 = c9630Sc0.f14003c;
        if (c9630Sc02 == null) {
            if (c9630Sc0.m6760c()) {
                throw new IllegalStateException("root");
            }
            c9630Sc0.m6759b();
            c9630Sc02 = c9630Sc0.f14003c;
            AbstractC10379bz0.m10862n(c9630Sc02);
        }
        C9576Rc0 c9576Rc02 = new C9576Rc0(c9630Sc02);
        this.f13238b = c9576Rc02;
        return c9576Rc02;
    }

    /* renamed from: c */
    public final boolean m6440c(C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c12352o41, C3629T1.f29871i);
        C9630Sc0 c9630Sc0 = this.f13237a;
        c9630Sc0.getClass();
        String str = c9630Sc0.f14001a;
        if (!c9630Sc0.m6760c()) {
            int m35596H0 = AbstractC13814x12.m35596H0(str, FilenameUtils.EXTENSION_SEPARATOR, 0, 6);
            if (m35596H0 == -1) {
                m35596H0 = str.length();
            }
            int i = m35596H0;
            String m32911b = c12352o41.m32911b();
            AbstractC10379bz0.m10864p(m32911b, "asString(...)");
            if (i == m32911b.length() && E12.m1729p0(0, 0, i, c9630Sc0.f14001a, m32911b, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C9576Rc0) {
            return AbstractC10379bz0.m10859k(this.f13237a, ((C9576Rc0) obj).f13237a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f13237a.f14001a.hashCode();
    }

    public final String toString() {
        return this.f13237a.toString();
    }

    public C9576Rc0(C9630Sc0 c9630Sc0) {
        this.f13237a = c9630Sc0;
    }

    public C9576Rc0(C9630Sc0 c9630Sc0, C9576Rc0 c9576Rc0) {
        this.f13237a = c9630Sc0;
        this.f13238b = c9576Rc0;
    }
}
