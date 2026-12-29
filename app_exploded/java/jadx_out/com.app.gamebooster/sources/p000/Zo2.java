package p000;

import android.view.View;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class Zo2 {
    /* renamed from: a */
    public static final AQ1 m9066a(AQ1 aq1, C14084yj1 c14084yj1) {
        AbstractC10379bz0.m10865q(aq1, "<this>");
        AbstractC10379bz0.m10865q(c14084yj1, "module");
        if (!AbstractC10379bz0.m10859k(aq1.mo106b(), FQ1.f4232f)) {
            return aq1.isInline() ? m9066a(aq1.mo112h(0), c14084yj1) : aq1;
        }
        XD0 m6205C = R81.m6205C(aq1);
        if (m6205C == null) {
            return aq1;
        }
        c14084yj1.m36207j(m6205C, C12994s00.f56619a);
        return aq1;
    }

    /* renamed from: b */
    public static final HL1 m9067b(View view) {
        AbstractC10379bz0.m10865q(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(2131362654);
            HL1 hl1 = tag instanceof HL1 ? (HL1) tag : null;
            if (hl1 != null) {
                return hl1;
            }
            Object m8273b = Xo2.m8273b(view);
            view = m8273b instanceof View ? (View) m8273b : null;
        }
        return null;
    }

    /* renamed from: c */
    public static final void m9068c(View view, HL1 hl1) {
        AbstractC10379bz0.m10865q(view, "<this>");
        view.setTag(2131362654, hl1);
    }

    /* renamed from: d */
    public static final Qv2 m9069d(AbstractC13190tB0 abstractC13190tB0, AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "desc");
        QF0 mo106b = aq1.mo106b();
        if (mo106b instanceof AbstractC11169gq1) {
            return Qv2.f12787f;
        }
        if (AbstractC10379bz0.m10859k(mo106b, H12.f5432g)) {
            return Qv2.f12785d;
        }
        if (!AbstractC10379bz0.m10859k(mo106b, H12.f5433h)) {
            return Qv2.f12784c;
        }
        AQ1 m9066a = m9066a(aq1.mo112h(0), abstractC13190tB0.f57602b);
        QF0 mo106b2 = m9066a.mo106b();
        if ((mo106b2 instanceof AbstractC9607Rr1) || AbstractC10379bz0.m10859k(mo106b2, FQ1.f4233g)) {
            return Qv2.f12786e;
        }
        if (abstractC13190tB0.f57601a.f3193c) {
            return Qv2.f12785d;
        }
        throw C10987fk0.m29559d(m9066a);
    }
}
