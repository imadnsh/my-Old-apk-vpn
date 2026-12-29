package p000;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: k92, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11716k92 {

    /* renamed from: a */
    public final C9433Ol1 f50665a = AbstractC11621je0.m31648I(null);

    /* renamed from: b */
    public C8380wd f50666b;

    /* renamed from: c */
    public final C11930lX1 f50667c;

    public C11716k92(C8380wd c8380wd) {
        T72 t72 = new T72(5);
        c8380wd.getClass();
        C8248ud c8248ud = new C8248ud(c8380wd);
        ArrayList arrayList = c8248ud.f58567c;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            List list = (List) t72.invoke(((C8184td) arrayList.get(i)).m34667a(Integer.MIN_VALUE));
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                C8315vd c8315vd = (C8315vd) list.get(i2);
                Object obj = c8315vd.f59219a;
                arrayList3.add(new C8184td(c8315vd.f59222d, c8315vd.f59220b, c8315vd.f59221c, obj));
            }
            AbstractC8539yz.m36252x0(arrayList3, arrayList2);
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
        this.f50666b = c8248ud.m34934e();
        this.f50667c = new C11930lX1();
    }

    /* renamed from: c */
    public static C8315vd m31883c(C8315vd c8315vd, C10738e92 c10738e92) {
        int m6608c = c10738e92.f43866b.m6608c(r3.f13602f - 1, false);
        if (c8315vd.f59220b < m6608c) {
            return C8315vd.m35176a(c8315vd, null, Math.min(c8315vd.f59221c, m6608c), 11);
        }
        return null;
    }

    /* renamed from: a */
    public final void m31884a(InterfaceC1537XB interfaceC1537XB, int i) {
        char c;
        boolean z;
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1154651354);
        char c2 = 2;
        int i3 = (c6548fC.m29353h(this) ? 4 : 2) | i;
        boolean z2 = false;
        if (c6548fC.m29327O(i3 & 1, (i3 & 3) != 2)) {
            C7819ob c7819ob = (C7819ob) c6548fC.m29357j(AbstractC1277TC.f14561r);
            C8380wd c8380wd = this.f50666b;
            List m35483a = c8380wd.m35483a(c8380wd.f59823b.length());
            int size = m35483a.size();
            int i4 = 0;
            while (i4 < size) {
                C8315vd c8315vd = (C8315vd) m35483a.get(i4);
                int i5 = c8315vd.f59220b;
                Object obj = c8315vd.f59219a;
                if (i5 != c8315vd.f59221c) {
                    c6548fC.m29337Y(725478935);
                    Object m29325L = c6548fC.m29325L();
                    Z81 z81 = C1472WB.f16785a;
                    if (m29325L == z81) {
                        m29325L = AbstractC8323vk.m35193d(c6548fC);
                    }
                    InterfaceC13004s31 interfaceC13004s31 = (InterfaceC13004s31) m29325L;
                    c = c2;
                    InterfaceC11202h11 m1307W = Cg2.m1307W(C10713e11.f43760a, new UN1(5, this, c8315vd));
                    Object m29325L2 = c6548fC.m29325L();
                    if (m29325L2 == z81) {
                        m29325L2 = new T72(6);
                        c6548fC.m29358j0(m29325L2);
                    }
                    InterfaceC11202h11 m33626V = AbstractC12776qh2.m33626V(NP1.m4973c(m1307W, z2, (Function1) m29325L2).then(new C13675w92(new C8585zg(21, this, c8315vd))), interfaceC13004s31);
                    InterfaceC9657Sp1.f14148a.getClass();
                    InterfaceC11202h11 m7234G = U51.m7234G(m33626V, AbstractC14007yB2.f60962f);
                    boolean m29353h = c6548fC.m29353h(this) | c6548fC.m29349f(c8315vd) | c6548fC.m29353h(c7819ob);
                    Object m29325L3 = c6548fC.m29325L();
                    if (m29353h || m29325L3 == z81) {
                        m29325L3 = new C11547j72(this, c8315vd, c7819ob);
                        c6548fC.m29358j0(m29325L3);
                    }
                    AbstractC1977bq.m10732a(AbstractC13019s81.m34119t(m7234G, interfaceC13004s31, (InterfaceC13254te0) m29325L3), c6548fC, 0);
                    LO0 lo0 = (LO0) obj;
                    C11879l92 mo3795b = lo0.mo3795b();
                    if (mo3795b == null) {
                        z = false;
                        i2 = 716130110;
                    } else if (mo3795b.f51384a == null && mo3795b.f51385b == null && mo3795b.f51386c == null && mo3795b.f51387d == null) {
                        i2 = 716130110;
                        z = false;
                    } else {
                        c6548fC.m29337Y(726303039);
                        Object m29325L4 = c6548fC.m29325L();
                        if (m29325L4 == z81) {
                            m29325L4 = new NO0(interfaceC13004s31);
                            c6548fC.m29358j0(m29325L4);
                        }
                        NO0 no0 = (NO0) m29325L4;
                        Object m29325L5 = c6548fC.m29325L();
                        if (m29325L5 == z81) {
                            m29325L5 = new C11390i92(no0, null);
                            c6548fC.m29358j0(m29325L5);
                        }
                        AbstractC9028Gz0.m2883h(c6548fC, Ti2.f14964a, (Function2) m29325L5);
                        C9271Ll1 c9271Ll1 = no0.f10110b;
                        C9271Ll1 c9271Ll12 = no0.f10110b;
                        Boolean valueOf = Boolean.valueOf((c9271Ll1.m4510h() & 2) != 0);
                        Boolean valueOf2 = Boolean.valueOf((c9271Ll12.m4510h() & 1) != 0);
                        Boolean valueOf3 = Boolean.valueOf((c9271Ll12.m4510h() & 4) != 0);
                        C11879l92 mo3795b2 = lo0.mo3795b();
                        PX1 px1 = mo3795b2 != null ? mo3795b2.f51384a : null;
                        C11879l92 mo3795b3 = lo0.mo3795b();
                        PX1 px12 = mo3795b3 != null ? mo3795b3.f51385b : null;
                        C11879l92 mo3795b4 = lo0.mo3795b();
                        PX1 px13 = mo3795b4 != null ? mo3795b4.f51386c : null;
                        C11879l92 mo3795b5 = lo0.mo3795b();
                        Object[] objArr = {valueOf, valueOf2, valueOf3, px1, px12, px13, mo3795b5 != null ? mo3795b5.f51387d : null};
                        boolean m29353h2 = c6548fC.m29353h(this) | c6548fC.m29349f(c8315vd);
                        Object m29325L6 = c6548fC.m29325L();
                        if (m29353h2 || m29325L6 == z81) {
                            m29325L6 = new UN1(this, c8315vd, no0);
                            c6548fC.m29358j0(m29325L6);
                        }
                        m31885b(objArr, (Function1) m29325L6, c6548fC, (i3 << 6) & 896);
                        z = false;
                        c6548fC.m29367p(z);
                    }
                    c6548fC.m29337Y(i2);
                    c6548fC.m29367p(z);
                } else {
                    c = c2;
                    z = z2;
                    c6548fC.m29337Y(716130110);
                }
                c6548fC.m29367p(z);
                i4++;
                z2 = z;
                c2 = c;
            }
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C2025ca(this, i, 18);
        }
    }

    /* renamed from: b */
    public final void m31885b(Object[] objArr, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-2083052099);
        int i2 = (i & 48) == 0 ? (c6548fC.m29353h(function1) ? 32 : 16) | i : i;
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29353h(this) ? 256 : 128;
        }
        c6548fC.m29334V(-358306546, Integer.valueOf(objArr.length));
        int i3 = i2 | (c6548fC.m29345d(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i3 |= c6548fC.m29353h(obj) ? 4 : 0;
        }
        c6548fC.m29367p(false);
        if ((i3 & 14) == 0) {
            i3 |= 2;
        }
        if (c6548fC.m29327O(i3 & 1, (i3 & 147) != 146)) {
            EH0 eh0 = new EH0(2);
            eh0.m1848a(function1);
            eh0.m1849b(objArr);
            ArrayList arrayList = eh0.f3269a;
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean m29353h = c6548fC.m29353h(this) | ((i3 & 112) == 32);
            Object m29325L = c6548fC.m29325L();
            if (m29353h || m29325L == C1472WB.f16785a) {
                m29325L = new C7492jn(this, function1, 1);
                c6548fC.m29358j0(m29325L);
            }
            AbstractC9028Gz0.m2879f(array, (Function1) m29325L, c6548fC);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0712Ka(this, objArr, function1, i, 11);
        }
    }
}
