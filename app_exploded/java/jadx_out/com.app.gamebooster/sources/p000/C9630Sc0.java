package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: Sc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9630Sc0 {

    /* renamed from: e */
    public static final C12352o41 f14000e = C12352o41.m32910g("<root>");

    /* renamed from: a */
    public final String f14001a;

    /* renamed from: b */
    public transient C9576Rc0 f14002b;

    /* renamed from: c */
    public transient C9630Sc0 f14003c;

    /* renamed from: d */
    public transient C12352o41 f14004d;

    static {
        AbstractC10379bz0.m10864p(Pattern.compile("\\."), "compile(...)");
    }

    public C9630Sc0(C9576Rc0 c9576Rc0, String str) {
        AbstractC10379bz0.m10865q(str, "fqName");
        this.f14001a = str;
        this.f14002b = c9576Rc0;
    }

    /* renamed from: e */
    public static final List m6757e(C9630Sc0 c9630Sc0) {
        if (c9630Sc0.m6760c()) {
            return new ArrayList();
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
        List m6757e = m6757e(c9630Sc02);
        m6757e.add(c9630Sc0.m6762f());
        return m6757e;
    }

    /* renamed from: a */
    public final C9630Sc0 m6758a(C12352o41 c12352o41) {
        String str;
        AbstractC10379bz0.m10865q(c12352o41, "name");
        if (m6760c()) {
            str = c12352o41.m32911b();
        } else {
            str = this.f14001a + FilenameUtils.EXTENSION_SEPARATOR + c12352o41.m32911b();
        }
        AbstractC10379bz0.m10862n(str);
        return new C9630Sc0(str, this, c12352o41);
    }

    /* renamed from: b */
    public final void m6759b() {
        String str = this.f14001a;
        int length = str.length() - 1;
        boolean z = false;
        while (true) {
            if (length < 0) {
                length = -1;
                break;
            }
            char charAt = str.charAt(length);
            if (charAt == '.' && !z) {
                break;
            }
            if (charAt == '`') {
                z = !z;
            } else if (charAt == '\\') {
                length--;
            }
            length--;
        }
        if (length < 0) {
            this.f14004d = C12352o41.m32907d(str);
            this.f14003c = C9576Rc0.f13236c.f13237a;
            return;
        }
        String substring = str.substring(length + 1);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        this.f14004d = C12352o41.m32907d(substring);
        String substring2 = str.substring(0, length);
        AbstractC10379bz0.m10864p(substring2, "substring(...)");
        this.f14003c = new C9630Sc0(substring2);
    }

    /* renamed from: c */
    public final boolean m6760c() {
        return this.f14001a.length() == 0;
    }

    /* renamed from: d */
    public final boolean m6761d() {
        return this.f14002b != null || AbstractC13814x12.m35596H0(this.f14001a, '<', 0, 6) < 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C9630Sc0) {
            return AbstractC10379bz0.m10859k(this.f14001a, ((C9630Sc0) obj).f14001a);
        }
        return false;
    }

    /* renamed from: f */
    public final C12352o41 m6762f() {
        C12352o41 c12352o41 = this.f14004d;
        if (c12352o41 != null) {
            return c12352o41;
        }
        if (m6760c()) {
            throw new IllegalStateException("root");
        }
        m6759b();
        C12352o41 c12352o412 = this.f14004d;
        AbstractC10379bz0.m10862n(c12352o412);
        return c12352o412;
    }

    /* renamed from: g */
    public final C9576Rc0 m6763g() {
        C9576Rc0 c9576Rc0 = this.f14002b;
        if (c9576Rc0 != null) {
            return c9576Rc0;
        }
        C9576Rc0 c9576Rc02 = new C9576Rc0(this);
        this.f14002b = c9576Rc02;
        return c9576Rc02;
    }

    public final int hashCode() {
        return this.f14001a.hashCode();
    }

    public final String toString() {
        if (!m6760c()) {
            return this.f14001a;
        }
        String m32911b = f14000e.m32911b();
        AbstractC10379bz0.m10864p(m32911b, "asString(...)");
        return m32911b;
    }

    public C9630Sc0(String str) {
        this.f14001a = str;
    }

    public C9630Sc0(String str, C9630Sc0 c9630Sc0, C12352o41 c12352o41) {
        this.f14001a = str;
        this.f14003c = c9630Sc0;
        this.f14004d = c12352o41;
    }
}
