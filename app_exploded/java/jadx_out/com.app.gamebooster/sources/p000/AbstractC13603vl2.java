package p000;

/* renamed from: vl2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC13603vl2 {

    /* renamed from: a */
    public static final C8661Ad1 f59330a = new C8661Ad1(C13415ud1.f58569a, 0, 0);

    /* renamed from: a */
    public static final Md2 m35216a(Pp2 pp2, C8380wd c8380wd) {
        Md2 mo5711a = pp2.mo5711a(c8380wd);
        int length = c8380wd.f59823b.length();
        C8380wd c8380wd2 = mo5711a.f9460a;
        InterfaceC13578vd1 interfaceC13578vd1 = mo5711a.f9461b;
        int length2 = c8380wd2.f59823b.length();
        int min = Math.min(length, 100);
        for (int i = 0; i < min; i++) {
            m35217b(interfaceC13578vd1.mo238N(i), length2, i);
        }
        m35217b(interfaceC13578vd1.mo238N(length), length2, length);
        int min2 = Math.min(length2, 100);
        for (int i2 = 0; i2 < min2; i2++) {
            m35218c(interfaceC13578vd1.mo237A(i2), length, i2);
        }
        m35218c(interfaceC13578vd1.mo237A(length2), length, length2);
        return new Md2(c8380wd2, new C8661Ad1(interfaceC13578vd1, c8380wd.f59823b.length(), c8380wd2.f59823b.length()));
    }

    /* renamed from: b */
    public static final void m35217b(int i, int i2, int i3) {
        boolean z = false;
        if (i >= 0 && i <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder m2533o = GD0.m2533o(i3, "OffsetMapping.originalToTransformed returned invalid mapping: ", i, " -> ", " is not in range of transformed text [0, ");
        m2533o.append(i2);
        m2533o.append(']');
        AbstractC13634vw0.m35246c(m2533o.toString());
    }

    /* renamed from: c */
    public static final void m35218c(int i, int i2, int i3) {
        boolean z = false;
        if (i >= 0 && i <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder m2533o = GD0.m2533o(i3, "OffsetMapping.transformedToOriginal returned invalid mapping: ", i, " -> ", " is not in range of original text [0, ");
        m2533o.append(i2);
        m2533o.append(']');
        AbstractC13634vw0.m35246c(m2533o.toString());
    }
}
