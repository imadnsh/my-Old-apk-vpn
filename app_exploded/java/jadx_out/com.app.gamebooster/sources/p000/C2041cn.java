package p000;

import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.ironsource.C5126m4;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: cn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C2041cn implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f22770a;

    /* renamed from: b */
    public final /* synthetic */ Object f22771b;

    /* renamed from: c */
    public final /* synthetic */ Object f22772c;

    /* renamed from: d */
    public final /* synthetic */ Object f22773d;

    /* renamed from: e */
    public final /* synthetic */ Object f22774e;

    public /* synthetic */ C2041cn(InterfaceC13254te0 interfaceC13254te0, InterfaceC11202h11 interfaceC11202h11, SL0 sl0, GL0 gl0, int i) {
        this.f22770a = 2;
        this.f22772c = interfaceC13254te0;
        this.f22771b = interfaceC11202h11;
        this.f22773d = sl0;
        this.f22774e = gl0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f22770a;
        Ti2 ti2 = Ti2.f14964a;
        Object obj3 = this.f22774e;
        Object obj4 = this.f22773d;
        Object obj5 = this.f22772c;
        Object obj6 = this.f22771b;
        int i2 = 1;
        switch (i) {
            case 0:
                InterfaceC11202h11 interfaceC11202h11 = (InterfaceC11202h11) obj6;
                V31 v31 = (V31) obj5;
                C8352wB c8352wB = (C8352wB) obj4;
                C1974bn c1974bn = (C1974bn) obj3;
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                int intValue = ((Integer) obj2).intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    Object m29325L = c6548fC.m29325L();
                    Z81 z81 = C1472WB.f16785a;
                    if (m29325L == z81) {
                        m29325L = new C2026cb(v31, i2);
                        c6548fC.m29358j0(m29325L);
                    }
                    InterfaceC11202h11 m6216N = R81.m6216N(interfaceC11202h11, (Function1) m29325L);
                    InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(true, C14046yV0.f61191b);
                    int hashCode = Long.hashCode(c6548fC.f44763T);
                    InterfaceC13119sn1 m29361l = c6548fC.m29361l();
                    InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m6216N);
                    InterfaceC1340UB.f15274S8.getClass();
                    C1081QC c1081qc = C1276TB.f14533b;
                    c6548fC.m29344c0();
                    if (c6548fC.f44762S) {
                        c6548fC.m29359k(c1081qc);
                    } else {
                        c6548fC.m29364m0();
                    }
                    C90.m1074Z(c6548fC, m10735d, C1276TB.f14537f);
                    C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
                    C90.m1064P(c6548fC, Integer.valueOf(hashCode), C1276TB.f14538g);
                    C90.m1070V(c6548fC, C1276TB.f14539h);
                    C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
                    c8352wB.invoke(c6548fC, 0);
                    Object m29325L2 = c6548fC.m29325L();
                    if (m29325L2 == z81) {
                        m29325L2 = new C1761ab(v31, 1);
                        c6548fC.m29358j0(m29325L2);
                    }
                    c1974bn.m10727b((InterfaceC13254te0) m29325L2, c6548fC, 6);
                    c6548fC.m29367p(true);
                } else {
                    c6548fC.m29330R();
                }
                return ti2;
            case 1:
                ((Integer) obj2).getClass();
                AbstractC12843r40.m33752d((InterfaceC11202h11) obj6, (N30) obj5, (EnumC9153Jg1) obj4, (Function1) obj3, (InterfaceC1537XB) obj, Cg2.m1345r0(1));
                return ti2;
            case 2:
                ((Integer) obj2).getClass();
                AbstractC8978Ga2.m2688c((InterfaceC13254te0) obj5, (InterfaceC11202h11) obj6, (SL0) obj4, (GL0) obj3, (InterfaceC1537XB) obj, Cg2.m1345r0(1));
                return ti2;
            case 3:
                ((Integer) obj2).getClass();
                AbstractC13019s81.m34088c((String) obj6, (Integer) obj5, (String) obj4, (InterfaceC13254te0) obj3, (InterfaceC1537XB) obj, Cg2.m1345r0(1));
                return ti2;
            default:
                ReactHostImpl reactHostImpl = (ReactHostImpl) obj6;
                String str = (String) obj5;
                String str2 = (String) obj3;
                C12851r62 c12851r62 = (C12851r62) obj;
                String str3 = (String) obj2;
                AtomicInteger atomicInteger = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                AbstractC10379bz0.m10865q(str3, C5126m4.i.f35991t);
                ReactInstance reactInstance = (ReactInstance) c12851r62.m33764d();
                ReactInstance reactInstance2 = reactHostImpl.f26814l;
                String concat = "Stage: ".concat(str3);
                String m35212w = AbstractC8323vk.m35212w(str, " reason: ", (String) obj4);
                if (c12851r62.m33766f()) {
                    Exception m33763c = c12851r62.m33763c();
                    if (m33763c == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    reactHostImpl.m16226i(str2, AbstractC0804Lz.m4595l(". ", m35212w, AbstractC8432xM.m35725k(str, ": ReactInstance task faulted. ", concat, ". ", AbstractC8323vk.m35202m("Fault reason: ", m33763c.getMessage()))), null);
                } else if (c12851r62.m33765e()) {
                    reactHostImpl.m16226i(str2, str + ": ReactInstance task cancelled. " + concat + ". " + m35212w, null);
                } else {
                    if (reactInstance != null) {
                        if (reactInstance2 == null || reactInstance.equals(reactInstance2)) {
                            return reactInstance;
                        }
                        reactHostImpl.m16226i(str2, str + ": Detected two different ReactInstances. Returning old. " + concat + ". " + m35212w, null);
                        return reactInstance;
                    }
                    reactHostImpl.m16226i(str2, str + ": ReactInstance task returned null. " + concat + ". " + m35212w, null);
                }
                return reactInstance2;
        }
    }

    public /* synthetic */ C2041cn(Object obj, Object obj2, Object obj3, InterfaceC8986Ge0 interfaceC8986Ge0, int i, int i2) {
        this.f22770a = i2;
        this.f22771b = obj;
        this.f22772c = obj2;
        this.f22773d = obj3;
        this.f22774e = interfaceC8986Ge0;
    }

    public /* synthetic */ C2041cn(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f22770a = i;
        this.f22771b = obj;
        this.f22772c = obj2;
        this.f22773d = obj3;
        this.f22774e = obj4;
    }
}
