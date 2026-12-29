package p000;

import androidx.media3.common.C1848C;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* renamed from: xG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C13855xG1 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f60249a;

    public /* synthetic */ C13855xG1(int i) {
        this.f60249a = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2 = null;
        r9 = null;
        JO0 jo0 = null;
        r9 = null;
        KO0 ko0 = null;
        r9 = null;
        Dk2 dk2 = null;
        r9 = null;
        C14256zm2 c14256zm2 = null;
        r9 = null;
        PX1 px1 = null;
        r9 = null;
        C12787ql1 c12787ql1 = null;
        r9 = null;
        C11879l92 c11879l92 = null;
        r9 = null;
        PX1 px12 = null;
        int i = 0;
        switch (this.f60249a) {
            case 0:
                V31 v31 = (V31) obj;
                if (!(v31 instanceof ZW1)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                ZW1 zw1 = (ZW1) v31;
                if (zw1.getValue() != null) {
                    Object value = zw1.getValue();
                    AbstractC10379bz0.m10862n(value);
                    obj2 = ((Function1) B82.f881d.f11465b).invoke(value);
                }
                InterfaceC10299bX1 mo4178c = zw1.mo4178c();
                AbstractC10379bz0.m10863o(mo4178c, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver?>");
                return new C9433Ol1(obj2, mo4178c);
            case 1:
                return new C12887rL1((Map) obj);
            case 2:
                return obj;
            case 3:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj3 = list.get(0);
                Function1 function1 = (Function1) PL1.f11501i.f11465b;
                Boolean bool = Boolean.FALSE;
                PX1 px13 = (AbstractC10379bz0.m10859k(obj3, bool) || obj3 == null) ? null : (PX1) function1.invoke(obj3);
                Object obj4 = list.get(1);
                PX1 px14 = (AbstractC10379bz0.m10859k(obj4, bool) || obj4 == null) ? null : (PX1) function1.invoke(obj4);
                Object obj5 = list.get(2);
                PX1 px15 = (AbstractC10379bz0.m10859k(obj5, bool) || obj5 == null) ? null : (PX1) function1.invoke(obj5);
                Object obj6 = list.get(3);
                if (!AbstractC10379bz0.m10859k(obj6, bool) && obj6 != null) {
                    px12 = (PX1) function1.invoke(obj6);
                }
                return new C11879l92(px13, px14, px15, px12);
            case 4:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                Object obj7 = list2.get(1);
                List list3 = (AbstractC10379bz0.m10859k(obj7, Boolean.FALSE) || obj7 == null) ? null : (List) ((Function1) PL1.f11494b.f11465b).invoke(obj7);
                Object obj8 = list2.get(0);
                String str = obj8 != null ? (String) obj8 : null;
                AbstractC10379bz0.m10862n(str);
                return new C8380wd(list3, str);
            case 5:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C13506v72(((Integer) obj).intValue());
            case 6:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
                List list4 = (List) obj;
                return new E82(((Number) list4.get(0)).floatValue(), ((Number) list4.get(1)).floatValue());
            case 7:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list5 = (List) obj;
                Object obj9 = list5.get(0);
                N92[] n92Arr = M92.f9202b;
                Function1 function12 = PL1.f11516x.f10859b;
                Boolean bool2 = Boolean.FALSE;
                AbstractC10379bz0.m10859k(obj9, bool2);
                M92 m92 = obj9 != null ? (M92) function12.invoke(obj9) : null;
                AbstractC10379bz0.m10862n(m92);
                long j = m92.f9204a;
                Object obj10 = list5.get(1);
                AbstractC10379bz0.m10859k(obj10, bool2);
                M92 m922 = obj10 != null ? (M92) function12.invoke(obj10) : null;
                AbstractC10379bz0.m10862n(m922);
                return new F82(j, m922.f9204a);
            case 8:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C12432oc0(((Integer) obj).intValue());
            case 9:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Float");
                return new C1377Um(((Float) obj).floatValue());
            case 10:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list6 = (List) obj;
                Object obj11 = list6.get(0);
                Integer num = obj11 != null ? (Integer) obj11 : null;
                AbstractC10379bz0.m10862n(num);
                int intValue = num.intValue();
                Object obj12 = list6.get(1);
                Integer num2 = obj12 != null ? (Integer) obj12 : null;
                AbstractC10379bz0.m10862n(num2);
                return new C13512v92(AbstractC10369bv2.m10785g(intValue, num2.intValue()));
            case 11:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list7 = (List) obj;
                Object obj13 = list7.get(0);
                int i2 = C8604zz.f62155h;
                Boolean bool3 = Boolean.FALSE;
                AbstractC10379bz0.m10859k(obj13, bool3);
                C8604zz c8604zz = obj13 != null ? AbstractC10379bz0.m10859k(obj13, Boolean.FALSE) ? new C8604zz(C8604zz.f62154g) : new C8604zz(AbstractC14007yB2.m36028e(((Integer) obj13).intValue())) : null;
                AbstractC10379bz0.m10862n(c8604zz);
                long j2 = c8604zz.f62156a;
                Object obj14 = list7.get(1);
                OL1 ol1 = PL1.f11518z;
                AbstractC10379bz0.m10859k(obj14, bool3);
                C13089sd1 c13089sd1 = obj14 != null ? (C13089sd1) ol1.f10859b.invoke(obj14) : null;
                AbstractC10379bz0.m10862n(c13089sd1);
                long j3 = c13089sd1.f57104a;
                Object obj15 = list7.get(2);
                Float f = obj15 != null ? (Float) obj15 : null;
                AbstractC10379bz0.m10862n(f);
                return new C13064sS1(j2, j3, f.floatValue());
            case 12:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Int");
                return new J62(((Integer) obj).intValue());
            case 13:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list8 = (List) obj;
                Object obj16 = list8.get(0);
                String str2 = obj16 != null ? (String) obj16 : null;
                AbstractC10379bz0.m10862n(str2);
                Object obj17 = list8.get(1);
                PH1 ph1 = PL1.f11502j;
                if (!AbstractC10379bz0.m10859k(obj17, Boolean.FALSE) && obj17 != null) {
                    c11879l92 = (C11879l92) ((Function1) ph1.f11465b).invoke(obj17);
                }
                return new KO0(str2, c11879l92);
            case 14:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C14157z72(((Integer) obj).intValue());
            case 15:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C9108Il0(((Integer) obj).intValue());
            case 16:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list9 = (List) obj;
                ArrayList arrayList = new ArrayList(list9.size());
                int size = list9.size();
                while (i < size) {
                    Object obj18 = list9.get(i);
                    C8315vd c8315vd = (AbstractC10379bz0.m10859k(obj18, Boolean.FALSE) || obj18 == null) ? null : (C8315vd) ((Function1) PL1.f11495c.f11465b).invoke(obj18);
                    AbstractC10379bz0.m10862n(c8315vd);
                    arrayList.add(c8315vd);
                    i++;
                }
                return arrayList;
            case 17:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C11289hc0(((Integer) obj).intValue());
            case 18:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C11452ic0(((Integer) obj).intValue());
            case 19:
                Boolean bool4 = Boolean.FALSE;
                if (AbstractC10379bz0.m10859k(obj, bool4)) {
                    return new M92(M92.f9203c);
                }
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list10 = (List) obj;
                Object obj19 = list10.get(0);
                Float f2 = obj19 != null ? (Float) obj19 : null;
                AbstractC10379bz0.m10862n(f2);
                float floatValue = f2.floatValue();
                Object obj20 = list10.get(1);
                OL1 ol12 = PL1.f11517y;
                AbstractC10379bz0.m10859k(obj20, bool4);
                N92 n92 = obj20 != null ? (N92) ol12.f10859b.invoke(obj20) : null;
                AbstractC10379bz0.m10862n(n92);
                return new M92(AbstractC14007yB2.m36013Q(floatValue, n92.f9949a));
            case 20:
                return AbstractC10379bz0.m10859k(obj, 0) ? new N92(8589934592L) : AbstractC10379bz0.m10859k(obj, 1) ? new N92(4294967296L) : new N92(0L);
            case 21:
                if (AbstractC10379bz0.m10859k(obj, Boolean.FALSE)) {
                    return new C13089sd1(9205357640488583168L);
                }
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list11 = (List) obj;
                Object obj21 = list11.get(0);
                Float f3 = obj21 != null ? (Float) obj21 : null;
                AbstractC10379bz0.m10862n(f3);
                float floatValue2 = f3.floatValue();
                Object obj22 = list11.get(1);
                AbstractC10379bz0.m10862n(obj22 != null ? (Float) obj22 : null);
                return new C13089sd1((Float.floatToRawIntBits(floatValue2) << 32) | (Float.floatToRawIntBits(r9.floatValue()) & 4294967295L));
            case 22:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list12 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list12.size());
                int size2 = list12.size();
                while (i < size2) {
                    Object obj23 = list12.get(i);
                    IQ0 iq0 = (AbstractC10379bz0.m10859k(obj23, Boolean.FALSE) || obj23 == null) ? null : (IQ0) ((Function1) PL1.f11488B.f11465b).invoke(obj23);
                    AbstractC10379bz0.m10862n(iq0);
                    arrayList2.add(iq0);
                    i++;
                }
                return new JQ0(arrayList2);
            case 23:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.String");
                String str3 = (String) obj;
                AbstractC13448uo1.f58660a.getClass();
                Locale forLanguageTag = Locale.forLanguageTag(str3);
                if (AbstractC10379bz0.m10859k(forLanguageTag.toLanguageTag(), C1848C.LANGUAGE_UNDETERMINED)) {
                    AbstractC6925S.m30751h("Locale", "The language tag " + str3 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                }
                return new IQ0(forLanguageTag);
            case 24:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list13 = (List) obj;
                Object obj24 = list13.get(0);
                String str4 = obj24 != null ? (String) obj24 : null;
                AbstractC10379bz0.m10862n(str4);
                Object obj25 = list13.get(1);
                return new JO0(str4, (AbstractC10379bz0.m10859k(obj25, Boolean.FALSE) || obj25 == null) ? null : (C11879l92) ((Function1) PL1.f11502j.f11465b).invoke(obj25), null);
            case 25:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list14 = (List) obj;
                Object obj26 = list14.get(0);
                float f4 = C12402oO0.f53963b;
                OL1 ol13 = PL1.f11490D;
                Boolean bool5 = Boolean.FALSE;
                AbstractC10379bz0.m10859k(obj26, bool5);
                C12402oO0 c12402oO0 = obj26 != null ? (C12402oO0) ol13.f10859b.invoke(obj26) : null;
                AbstractC10379bz0.m10862n(c12402oO0);
                float f5 = c12402oO0.f53966a;
                Object obj27 = list14.get(1);
                OL1 ol14 = PL1.f11491E;
                AbstractC10379bz0.m10859k(obj27, bool5);
                C12729qO0 c12729qO0 = obj27 != null ? (C12729qO0) ol14.f10859b.invoke(obj27) : null;
                AbstractC10379bz0.m10862n(c12729qO0);
                int i3 = c12729qO0.f55500a;
                Object obj28 = list14.get(2);
                OL1 ol15 = PL1.f11492F;
                AbstractC10379bz0.m10859k(obj28, bool5);
                C12566pO0 c12566pO0 = obj28 != null ? (C12566pO0) ol15.f10859b.invoke(obj28) : null;
                AbstractC10379bz0.m10862n(c12566pO0);
                return new C12892rO0(f5, i3, c12566pO0.f54790a);
            case 26:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Float");
                float floatValue3 = ((Float) obj).floatValue();
                C12402oO0.m32982a(floatValue3);
                return new C12402oO0(floatValue3);
            case 27:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C12729qO0(((Integer) obj).intValue());
            case 28:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list15 = (List) obj;
                Object obj29 = list15.get(0);
                EnumC0911Nd enumC0911Nd = obj29 != null ? (EnumC0911Nd) obj29 : null;
                AbstractC10379bz0.m10862n(enumC0911Nd);
                Object obj30 = list15.get(2);
                Integer num3 = obj30 != null ? (Integer) obj30 : null;
                AbstractC10379bz0.m10862n(num3);
                int intValue2 = num3.intValue();
                Object obj31 = list15.get(3);
                Integer num4 = obj31 != null ? (Integer) obj31 : null;
                AbstractC10379bz0.m10862n(num4);
                int intValue3 = num4.intValue();
                Object obj32 = list15.get(4);
                String str5 = obj32 != null ? (String) obj32 : null;
                AbstractC10379bz0.m10862n(str5);
                switch (enumC0911Nd.ordinal()) {
                    case 0:
                        Object obj33 = list15.get(1);
                        PH1 ph12 = PL1.f11500h;
                        if (!AbstractC10379bz0.m10859k(obj33, Boolean.FALSE) && obj33 != null) {
                            c12787ql1 = (C12787ql1) ((Function1) ph12.f11465b).invoke(obj33);
                        }
                        AbstractC10379bz0.m10862n(c12787ql1);
                        return new C8315vd(str5, intValue2, intValue3, c12787ql1);
                    case 1:
                        Object obj34 = list15.get(1);
                        PH1 ph13 = PL1.f11501i;
                        if (!AbstractC10379bz0.m10859k(obj34, Boolean.FALSE) && obj34 != null) {
                            px1 = (PX1) ((Function1) ph13.f11465b).invoke(obj34);
                        }
                        AbstractC10379bz0.m10862n(px1);
                        return new C8315vd(str5, intValue2, intValue3, px1);
                    case 2:
                        Object obj35 = list15.get(1);
                        PH1 ph14 = PL1.f11496d;
                        if (!AbstractC10379bz0.m10859k(obj35, Boolean.FALSE) && obj35 != null) {
                            c14256zm2 = (C14256zm2) ((Function1) ph14.f11465b).invoke(obj35);
                        }
                        AbstractC10379bz0.m10862n(c14256zm2);
                        return new C8315vd(str5, intValue2, intValue3, c14256zm2);
                    case 3:
                        Object obj36 = list15.get(1);
                        PH1 ph15 = PL1.f11497e;
                        if (!AbstractC10379bz0.m10859k(obj36, Boolean.FALSE) && obj36 != null) {
                            dk2 = (Dk2) ((Function1) ph15.f11465b).invoke(obj36);
                        }
                        AbstractC10379bz0.m10862n(dk2);
                        return new C8315vd(str5, intValue2, intValue3, dk2);
                    case 4:
                        Object obj37 = list15.get(1);
                        PH1 ph16 = PL1.f11498f;
                        if (!AbstractC10379bz0.m10859k(obj37, Boolean.FALSE) && obj37 != null) {
                            ko0 = (KO0) ((Function1) ph16.f11465b).invoke(obj37);
                        }
                        AbstractC10379bz0.m10862n(ko0);
                        return new C8315vd(str5, intValue2, intValue3, ko0);
                    case 5:
                        Object obj38 = list15.get(1);
                        PH1 ph17 = PL1.f11499g;
                        if (!AbstractC10379bz0.m10859k(obj38, Boolean.FALSE) && obj38 != null) {
                            jo0 = (JO0) ((Function1) ph17.f11465b).invoke(obj38);
                        }
                        AbstractC10379bz0.m10862n(jo0);
                        return new C8315vd(str5, intValue2, intValue3, jo0);
                    case 6:
                        Object obj39 = list15.get(1);
                        String str6 = obj39 != null ? (String) obj39 : null;
                        AbstractC10379bz0.m10862n(str6);
                        return new C8315vd(str5, intValue2, intValue3, new C12673q12(str6));
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            default:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C12566pO0(((Integer) obj).intValue());
        }
    }
}
