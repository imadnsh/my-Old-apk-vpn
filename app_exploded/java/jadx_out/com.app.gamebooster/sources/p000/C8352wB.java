package p000;

import java.util.ArrayList;
import kotlin.jvm.functions.Function2;

/* renamed from: wB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8352wB implements Function2, InterfaceC9040He0, InterfaceC9094Ie0, InterfaceC9148Je0, InterfaceC9202Ke0, InterfaceC9256Le0, InterfaceC9310Me0, InterfaceC9364Ne0, InterfaceC13417ue0, InterfaceC13580ve0, InterfaceC13743we0, InterfaceC13906xe0, InterfaceC14068ye0, InterfaceC14230ze0, InterfaceC8662Ae0, InterfaceC8716Be0, InterfaceC8770Ce0, InterfaceC8878Ee0, InterfaceC8932Fe0 {

    /* renamed from: a */
    public final int f59571a;

    /* renamed from: b */
    public final boolean f59572b;

    /* renamed from: c */
    public Object f59573c;

    /* renamed from: d */
    public ND1 f59574d;

    /* renamed from: e */
    public ArrayList f59575e;

    public C8352wB(Object obj, boolean z, int i) {
        this.f59571a = i;
        this.f59572b = z;
        this.f59573c = obj;
    }

    /* renamed from: a */
    public final Object m35332a(InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(this.f59571a);
        m35338h(c6548fC);
        int m2144P = i | (c6548fC.m29349f(this) ? FB1.m2144P(2, 0) : FB1.m2144P(1, 0));
        Object obj = this.f59573c;
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Cg2.m1340p(2, obj);
        Object invoke = ((Function2) obj).invoke(c6548fC, Integer.valueOf(m2144P));
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C8286vB(2, this, C8352wB.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8, 0);
        }
        return invoke;
    }

    /* renamed from: b */
    public final Object m35333b(Object obj, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(this.f59571a);
        m35338h(c6548fC);
        int m2144P = c6548fC.m29349f(this) ? FB1.m2144P(2, 1) : FB1.m2144P(1, 1);
        Object obj2 = this.f59573c;
        AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Cg2.m1340p(3, obj2);
        Object invoke = ((InterfaceC9040He0) obj2).invoke(obj, c6548fC, Integer.valueOf(m2144P | i));
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C8517yd(this, obj, i, 2);
        }
        return invoke;
    }

    /* renamed from: c */
    public final Object m35334c(final Object obj, final Boolean bool, final Object obj2, final Object obj3, final Object obj4, InterfaceC1537XB interfaceC1537XB, final int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(this.f59571a);
        m35338h(c6548fC);
        int m2144P = c6548fC.m29349f(this) ? FB1.m2144P(2, 6) : FB1.m2144P(1, 6);
        Object obj5 = this.f59573c;
        AbstractC10379bz0.m10863o(obj5, "null cannot be cast to non-null type kotlin.Function8<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"p4\")] kotlin.Any?, @[ParameterName(name = \"p5\")] kotlin.Any?, @[ParameterName(name = \"p6\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Cg2.m1340p(8, obj5);
        Object mo4761k = ((InterfaceC9310Me0) obj5).mo4761k(obj, bool, obj2, obj3, obj4, c6548fC, Integer.valueOf(i | m2144P));
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2() { // from class: tB
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    C8352wB.this.m35334c(obj, bool, obj2, obj3, obj4, (InterfaceC1537XB) obj6, Cg2.m1345r0(i) | 1);
                    return Ti2.f14964a;
                }
            };
        }
        return mo4761k;
    }

    /* renamed from: d */
    public final Object m35335d(Object obj, Object obj2, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(this.f59571a);
        m35338h(c6548fC);
        int m2144P = c6548fC.m29349f(this) ? FB1.m2144P(2, 2) : FB1.m2144P(1, 2);
        Object obj3 = this.f59573c;
        AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Cg2.m1340p(4, obj3);
        Object invoke = ((InterfaceC9094Ie0) obj3).invoke(obj, obj2, c6548fC, Integer.valueOf(m2144P | i));
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0712Ka(this, obj, obj2, i);
        }
        return invoke;
    }

    /* renamed from: f */
    public final Object m35336f(Object obj, Object obj2, Object obj3, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(this.f59571a);
        m35338h(c6548fC);
        int m2144P = c6548fC.m29349f(this) ? FB1.m2144P(2, 3) : FB1.m2144P(1, 3);
        Object obj4 = this.f59573c;
        AbstractC10379bz0.m10863o(obj4, "null cannot be cast to non-null type kotlin.Function5<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Cg2.m1340p(5, obj4);
        Object invoke = ((InterfaceC9148Je0) obj4).invoke(obj, obj2, obj3, c6548fC, Integer.valueOf(m2144P | i));
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C8220uB(i, 0, this, obj, obj2, obj3);
        }
        return invoke;
    }

    /* renamed from: g */
    public final Object m35337g(Object obj, Object obj2, Object obj3, Object obj4, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(this.f59571a);
        m35338h(c6548fC);
        int m2144P = c6548fC.m29349f(this) ? FB1.m2144P(2, 4) : FB1.m2144P(1, 4);
        Object obj5 = this.f59573c;
        AbstractC10379bz0.m10863o(obj5, "null cannot be cast to non-null type kotlin.Function6<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"p4\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Cg2.m1340p(6, obj5);
        Object invoke = ((InterfaceC9202Ke0) obj5).invoke(obj, obj2, obj3, obj4, c6548fC, Integer.valueOf(m2144P | i));
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C8085sB(this, obj, obj2, obj3, obj4, i);
        }
        return invoke;
    }

    /* renamed from: h */
    public final void m35338h(InterfaceC1537XB interfaceC1537XB) {
        C6548fC c6548fC;
        ND1 m29375x;
        if (!this.f59572b || (m29375x = (c6548fC = (C6548fC) interfaceC1537XB).m29375x()) == null) {
            return;
        }
        c6548fC.getClass();
        m29375x.f9983b |= 1;
        if (FB1.m2176z0(this.f59574d, m29375x)) {
            this.f59574d = m29375x;
            return;
        }
        ArrayList arrayList = this.f59575e;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.f59575e = arrayList2;
            arrayList2.add(m29375x);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (FB1.m2176z0((ND1) arrayList.get(i), m29375x)) {
                arrayList.set(i, m29375x);
                return;
            }
        }
        arrayList.add(m29375x);
    }

    /* renamed from: i */
    public final void m35339i(InterfaceC8986Ge0 interfaceC8986Ge0) {
        if (AbstractC10379bz0.m10859k(this.f59573c, interfaceC8986Ge0)) {
            return;
        }
        boolean z = this.f59573c == null;
        this.f59573c = interfaceC8986Ge0;
        if (z || !this.f59572b) {
            return;
        }
        ND1 nd1 = this.f59574d;
        if (nd1 != null) {
            C0752LC c0752lc = nd1.f9982a;
            if (c0752lc != null) {
                c0752lc.m4305r(nd1, null);
            }
            this.f59574d = null;
        }
        ArrayList arrayList = this.f59575e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ND1 nd12 = (ND1) arrayList.get(i);
                C0752LC c0752lc2 = nd12.f9982a;
                if (c0752lc2 != null) {
                    c0752lc2.m4305r(nd12, null);
                }
            }
            arrayList.clear();
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m35332a((InterfaceC1537XB) obj, ((Number) obj2).intValue());
    }

    @Override // p000.InterfaceC9310Me0
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ Object mo4761k(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, C6548fC c6548fC, Integer num) {
        return m35334c(obj, bool, obj2, obj3, obj4, c6548fC, num.intValue());
    }

    @Override // p000.InterfaceC9040He0
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m35333b(obj, (InterfaceC1537XB) obj2, ((Number) obj3).intValue());
    }

    @Override // p000.InterfaceC9094Ie0
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return m35335d(obj, obj2, (InterfaceC1537XB) obj3, ((Number) obj4).intValue());
    }

    @Override // p000.InterfaceC9148Je0
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m35336f(obj, obj2, obj3, (InterfaceC1537XB) obj4, ((Number) obj5).intValue());
    }

    @Override // p000.InterfaceC9202Ke0
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return m35337g(obj, obj2, obj3, obj4, (InterfaceC1537XB) obj5, ((Number) obj6).intValue());
    }
}
