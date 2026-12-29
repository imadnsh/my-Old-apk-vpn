package p000;

import java.time.LocalDate;
import java.util.Locale;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: QL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1090QL implements InterfaceC1023PL {

    /* renamed from: a */
    public final C8754Bx0 f12409a;

    /* renamed from: b */
    public final C6722ht f12410b;

    /* renamed from: c */
    public final C9433Ol1 f12411c;

    /* renamed from: d */
    public final C9433Ol1 f12412d;

    /* renamed from: e */
    public final C9433Ol1 f12413e;

    /* renamed from: f */
    public final C9433Ol1 f12414f;

    public C1090QL(Long l, Long l2, C8754Bx0 c8754Bx0, int i, InterfaceC11588jP1 interfaceC11588jP1, Locale locale) {
        C7498jt m30135d;
        C6525et c6525et;
        this.f12409a = c8754Bx0;
        C6722ht c6722ht = new C6722ht(locale);
        this.f12410b = c6722ht;
        this.f12411c = AbstractC11621je0.m31648I(interfaceC11588jP1);
        if (l2 != null) {
            m30135d = c6722ht.mo29856a(l2.longValue());
            int i2 = m30135d.f50446a;
            if (!c8754Bx0.m941h(i2)) {
                throw new IllegalArgumentException(("The initial display month's year (" + i2 + ") is out of the years range of " + c8754Bx0 + FilenameUtils.EXTENSION_SEPARATOR).toString());
            }
        } else {
            C6525et mo29857b = c6722ht.mo29857b();
            m30135d = c6722ht.m30135d(LocalDate.of(mo29857b.f44444a, mo29857b.f44445b, 1));
        }
        this.f12412d = AbstractC11621je0.m31648I(m30135d);
        if (l != null) {
            c6525et = this.f12410b.m30134c(l.longValue());
            int i3 = c6525et.f44444a;
            if (!c8754Bx0.m941h(i3)) {
                throw new IllegalArgumentException(("The provided initial date's year (" + i3 + ") is out of the years range of " + c8754Bx0 + FilenameUtils.EXTENSION_SEPARATOR).toString());
            }
        } else {
            c6525et = null;
        }
        this.f12413e = AbstractC11621je0.m31648I(c6525et);
        this.f12414f = AbstractC11621je0.m31648I(new C0770LU(i));
    }

    /* renamed from: a */
    public final int m6002a() {
        return ((C0770LU) this.f12414f.getValue()).f8702a;
    }

    /* renamed from: b */
    public final Long m6003b() {
        C6525et c6525et = (C6525et) this.f12413e.getValue();
        if (c6525et != null) {
            return Long.valueOf(c6525et.f44447d);
        }
        return null;
    }

    /* renamed from: c */
    public final void m6004c(long j) {
        C7498jt mo29856a = this.f12410b.mo29856a(j);
        int i = mo29856a.f50446a;
        C8754Bx0 c8754Bx0 = this.f12409a;
        if (c8754Bx0.m941h(i)) {
            this.f12412d.setValue(mo29856a);
            return;
        }
        throw new IllegalArgumentException(("The display month's year (" + i + ") is out of the years range of " + c8754Bx0 + FilenameUtils.EXTENSION_SEPARATOR).toString());
    }
}
