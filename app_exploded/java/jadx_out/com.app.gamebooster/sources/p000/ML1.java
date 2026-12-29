package p000;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class ML1 implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f9300a;

    public /* synthetic */ ML1(int i) {
        this.f9300a = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EnumC0911Nd enumC0911Nd;
        Object m5605a;
        int i = 1;
        switch (this.f9300a) {
            case 0:
                C13512v92 c13512v92 = (C13512v92) obj2;
                return Uv2.m7510j(Integer.valueOf((int) (c13512v92.f58877a >> 32)), Integer.valueOf((int) (4294967295L & c13512v92.f58877a)));
            case 1:
                LL1 ll1 = (LL1) obj;
                C13064sS1 c13064sS1 = (C13064sS1) obj2;
                return Uv2.m7510j(PL1.m5605a(new C8604zz(c13064sS1.f57002a), PL1.f11510r, ll1), PL1.m5605a(new C13089sd1(c13064sS1.f57003b), PL1.f11518z, ll1), Float.valueOf(c13064sS1.f57004c));
            case 2:
                return Integer.valueOf(((J62) obj2).f6844a);
            case 3:
                return Integer.valueOf(((C14157z72) obj2).f61640a);
            case 4:
                return Integer.valueOf(((C9108Il0) obj2).f6578a);
            case 5:
                return Integer.valueOf(((C11289hc0) obj2).f46402a);
            case 6:
                return Integer.valueOf(((C11452ic0) obj2).f47208a);
            case 7:
                M92 m92 = (M92) obj2;
                return m92 != null ? M92.m4647a(m92.f9204a, M92.f9203c) : false ? Boolean.FALSE : Uv2.m7510j(Float.valueOf(M92.m4649c(m92.f9204a)), PL1.m5605a(new N92(M92.m4648b(m92.f9204a)), PL1.f11517y, (LL1) obj));
            case 8:
                JO0 jo0 = (JO0) obj2;
                return Uv2.m7510j(jo0.f7086a, PL1.m5605a(jo0.f7087b, PL1.f11502j, (LL1) obj));
            case 9:
                long j = ((N92) obj2).f9949a;
                if (N92.m4900a(j, 8589934592L)) {
                    return 0;
                }
                if (N92.m4900a(j, 4294967296L)) {
                    return 1;
                }
                return Boolean.FALSE;
            case 10:
                C13089sd1 c13089sd1 = (C13089sd1) obj2;
                return c13089sd1 != null ? C13089sd1.m34277b(c13089sd1.f57104a, 9205357640488583168L) : false ? Boolean.FALSE : Uv2.m7510j(Float.valueOf(Float.intBitsToFloat((int) (c13089sd1.f57104a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (4294967295L & c13089sd1.f57104a))));
            case 11:
                LL1 ll12 = (LL1) obj;
                C8315vd c8315vd = (C8315vd) obj2;
                Object obj3 = c8315vd.f59219a;
                if (obj3 instanceof C12787ql1) {
                    enumC0911Nd = EnumC0911Nd.f10303a;
                } else if (obj3 instanceof PX1) {
                    enumC0911Nd = EnumC0911Nd.f10304b;
                } else if (obj3 instanceof C14256zm2) {
                    enumC0911Nd = EnumC0911Nd.f10305c;
                } else if (obj3 instanceof Dk2) {
                    enumC0911Nd = EnumC0911Nd.f10306d;
                } else if (obj3 instanceof KO0) {
                    enumC0911Nd = EnumC0911Nd.f10307e;
                } else if (obj3 instanceof JO0) {
                    enumC0911Nd = EnumC0911Nd.f10308f;
                } else {
                    if (!(obj3 instanceof C12673q12)) {
                        throw new UnsupportedOperationException();
                    }
                    enumC0911Nd = EnumC0911Nd.f10309g;
                }
                switch (enumC0911Nd.ordinal()) {
                    case 0:
                        AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                        m5605a = PL1.m5605a((C12787ql1) obj3, PL1.f11500h, ll12);
                        break;
                    case 1:
                        AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                        m5605a = PL1.m5605a((PX1) obj3, PL1.f11501i, ll12);
                        break;
                    case 2:
                        AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                        m5605a = PL1.m5605a((C14256zm2) obj3, PL1.f11496d, ll12);
                        break;
                    case 3:
                        AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                        m5605a = PL1.m5605a((Dk2) obj3, PL1.f11497e, ll12);
                        break;
                    case 4:
                        AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                        m5605a = PL1.m5605a((KO0) obj3, PL1.f11498f, ll12);
                        break;
                    case 5:
                        AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                        m5605a = PL1.m5605a((JO0) obj3, PL1.f11499g, ll12);
                        break;
                    case 6:
                        AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation");
                        m5605a = ((C12673q12) obj3).f55271a;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                return Uv2.m7510j(enumC0911Nd, m5605a, Integer.valueOf(c8315vd.f59220b), Integer.valueOf(c8315vd.f59221c), c8315vd.f59222d);
            case 12:
                LL1 ll13 = (LL1) obj;
                List list = ((JQ0) obj2).f7132a;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList.add(PL1.m5605a((IQ0) list.get(i2), PL1.f11488B, ll13));
                }
                return arrayList;
            case 13:
                return ((IQ0) obj2).f6358a.toLanguageTag();
            case 14:
                LL1 ll14 = (LL1) obj;
                C12892rO0 c12892rO0 = (C12892rO0) obj2;
                return Uv2.m7510j(PL1.m5605a(new C12402oO0(c12892rO0.f56108a), PL1.f11490D, ll14), PL1.m5605a(new C12729qO0(c12892rO0.f56109b), PL1.f11491E, ll14), PL1.m5605a(new C12566pO0(c12892rO0.f56110c), PL1.f11492F, ll14));
            case 15:
                return Float.valueOf(((C12402oO0) obj2).f53966a);
            case 16:
                return Integer.valueOf(((C12729qO0) obj2).f55500a);
            case 17:
                return Integer.valueOf(((C12566pO0) obj2).f54790a);
            case 18:
                return ((C14256zm2) obj2).f62027a;
            case 19:
                LL1 ll15 = (LL1) obj;
                C12787ql1 c12787ql1 = (C12787ql1) obj2;
                Object m5605a2 = PL1.m5605a(new J62(c12787ql1.f55748a), PL1.f11511s, ll15);
                Object m5605a3 = PL1.m5605a(new C14157z72(c12787ql1.f55749b), PL1.f11512t, ll15);
                Object m5605a4 = PL1.m5605a(new M92(c12787ql1.f55750c), PL1.f11516x, ll15);
                F82 f82 = c12787ql1.f55751d;
                F82 f822 = F82.f4046c;
                Object m5605a5 = PL1.m5605a(f82, PL1.f11505m, ll15);
                Object m5605a6 = PL1.m5605a(c12787ql1.f55752e, AbstractC13263th0.f57918d, ll15);
                C12892rO0 c12892rO02 = c12787ql1.f55753f;
                C12892rO0 c12892rO03 = C12892rO0.f56107d;
                return Uv2.m7510j(m5605a2, m5605a3, m5605a4, m5605a5, m5605a6, PL1.m5605a(c12892rO02, PL1.f11489C, ll15), PL1.m5605a(new C12074mO0(c12787ql1.f55754g), AbstractC13263th0.f57920f, ll15), PL1.m5605a(new C9108Il0(c12787ql1.f55755h), PL1.f11513u, ll15), PL1.m5605a(c12787ql1.f55756i, AbstractC13263th0.f57921g, ll15));
            case 20:
                return ((Dk2) obj2).f2876a;
            case 21:
                LL1 ll16 = (LL1) obj;
                PX1 px1 = (PX1) obj2;
                C8604zz c8604zz = new C8604zz(px1.f11631a.mo1047b());
                OL1 ol1 = PL1.f11510r;
                Object m5605a7 = PL1.m5605a(c8604zz, ol1, ll16);
                M92 m922 = new M92(px1.f11632b);
                OL1 ol12 = PL1.f11516x;
                Object m5605a8 = PL1.m5605a(m922, ol12, ll16);
                C12432oc0 c12432oc0 = px1.f11633c;
                C12432oc0 c12432oc02 = C12432oc0.f54092b;
                Object m5605a9 = PL1.m5605a(c12432oc0, PL1.f11506n, ll16);
                Object m5605a10 = PL1.m5605a(px1.f11634d, PL1.f11514v, ll16);
                Object m5605a11 = PL1.m5605a(px1.f11635e, PL1.f11515w, ll16);
                String str = px1.f11637g;
                Object m5605a12 = PL1.m5605a(new M92(px1.f11638h), ol12, ll16);
                Object m5605a13 = PL1.m5605a(px1.f11639i, PL1.f11507o, ll16);
                Object m5605a14 = PL1.m5605a(px1.f11640j, PL1.f11504l, ll16);
                JQ0 jq0 = px1.f11641k;
                JQ0 jq02 = JQ0.f7131c;
                Object m5605a15 = PL1.m5605a(jq0, PL1.f11487A, ll16);
                Object m5605a16 = PL1.m5605a(new C8604zz(px1.f11642l), ol1, ll16);
                Object m5605a17 = PL1.m5605a(px1.f11643m, PL1.f11503k, ll16);
                C13064sS1 c13064sS12 = px1.f11644n;
                C13064sS1 c13064sS13 = C13064sS1.f57001d;
                return Uv2.m7510j(m5605a7, m5605a8, m5605a9, m5605a10, m5605a11, -1, str, m5605a12, m5605a13, m5605a14, m5605a15, m5605a16, m5605a17, PL1.m5605a(c13064sS12, PL1.f11509q, ll16));
            case 22:
                LL1 ll17 = (LL1) obj;
                C11879l92 c11879l92 = (C11879l92) obj2;
                PX1 px12 = c11879l92.f51384a;
                PH1 ph1 = PL1.f11501i;
                return Uv2.m7510j(PL1.m5605a(px12, ph1, ll17), PL1.m5605a(c11879l92.f51385b, ph1, ll17), PL1.m5605a(c11879l92.f51386c, ph1, ll17), PL1.m5605a(c11879l92.f51387d, ph1, ll17));
            case 23:
                C8737Bo1 c8737Bo1 = (C8737Bo1) obj2;
                Boolean valueOf = Boolean.valueOf(c8737Bo1.f1301a);
                PH1 ph12 = PL1.f11493a;
                return Uv2.m7510j(valueOf, PL1.m5605a(new C10382c00(c8737Bo1.f1302b), AbstractC13263th0.f57919e, (LL1) obj));
            case 24:
                return Integer.valueOf(((C10382c00) obj2).f22207a);
            case 25:
                return Integer.valueOf(((C12074mO0) obj2).f52452a);
            case 26:
                C12205n92 c12205n92 = (C12205n92) obj2;
                return Uv2.m7510j(PL1.m5605a(new C12042m92(c12205n92.f52965a), AbstractC13263th0.f57922h, (LL1) obj), Boolean.valueOf(c12205n92.f52966b));
            case 27:
                return Integer.valueOf(((C12042m92) obj2).f52158a);
            case 28:
                return Integer.valueOf(((HN1) obj2).f5679a.m4510h());
            default:
                XD0 xd0 = (XD0) obj;
                List list2 = (List) obj2;
                AbstractC10379bz0.m10865q(xd0, "clazz");
                AbstractC10379bz0.m10865q(list2, "types");
                ArrayList m33265H = AbstractC12586pY0.m33265H(AbstractC12586pY0.f54873d, list2, true);
                AbstractC10379bz0.m10862n(m33265H);
                return AbstractC12586pY0.m33298z(xd0, m33265H, new C7803oP(list2, i));
        }
    }
}
