package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function2;

/* renamed from: Yb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1628Yb {

    /* renamed from: a */
    public static final MY1 f18692a = AbstractC0677K8.m4049x0(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 7, null);

    static {
        Object obj = Op2.f11164a;
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
    }

    /* renamed from: a */
    public static final InterfaceC10548d02 m8641a(float f, InterfaceC1758aY interfaceC1758aY, String str, InterfaceC1537XB interfaceC1537XB, int i) {
        InterfaceC6771id interfaceC6771id;
        Float valueOf = Float.valueOf(0.01f);
        if (interfaceC1758aY == f18692a) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            c6548fC.m29337Y(1144089983);
            boolean m29343c = c6548fC.m29343c(0.01f);
            Object m29325L = c6548fC.m29325L();
            if (m29343c || m29325L == C1472WB.f16785a) {
                m29325L = AbstractC0677K8.m4049x0(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3, valueOf);
                c6548fC.m29358j0(m29325L);
            }
            c6548fC.m29367p(false);
            interfaceC6771id = (MY1) m29325L;
        } else {
            C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
            c6548fC2.m29337Y(1144199909);
            c6548fC2.m29367p(false);
            interfaceC6771id = interfaceC1758aY;
        }
        return m8642b(Float.valueOf(f), AbstractC13100sh0.f57139b, interfaceC6771id, valueOf, str, interfaceC1537XB, 24576, 0);
    }

    /* renamed from: b */
    public static final InterfaceC10548d02 m8642b(Object obj, InterfaceC12115mf2 interfaceC12115mf2, InterfaceC6771id interfaceC6771id, Float f, String str, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        if ((i2 & 8) != 0) {
            f = null;
        }
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        Object m29325L = c6548fC.m29325L();
        Object obj2 = C1472WB.f16785a;
        if (m29325L == obj2) {
            m29325L = AbstractC11621je0.m31648I(null);
            c6548fC.m29358j0(m29325L);
        }
        V31 v31 = (V31) m29325L;
        Object m29325L2 = c6548fC.m29325L();
        if (m29325L2 == obj2) {
            m29325L2 = new C0844Mb(obj, interfaceC12115mf2, f);
            c6548fC.m29358j0(m29325L2);
        }
        C0844Mb c0844Mb = (C0844Mb) m29325L2;
        V31 m31653N = AbstractC11621je0.m31653N(null, c6548fC);
        if (f != null && (interfaceC6771id instanceof MY1)) {
            MY1 my1 = (MY1) interfaceC6771id;
            if (!AbstractC10379bz0.m10859k(my1.f9396c, f)) {
                interfaceC6771id = new MY1(my1.f9394a, my1.f9395b, f);
            }
        }
        V31 m31653N2 = AbstractC11621je0.m31653N(interfaceC6771id, c6548fC);
        Object m29325L3 = c6548fC.m29325L();
        if (m29325L3 == obj2) {
            m29325L3 = AbstractC13426uh0.m34960a(-1, 6, null);
            c6548fC.m29358j0(m29325L3);
        }
        InterfaceC8203tv interfaceC8203tv = (InterfaceC8203tv) m29325L3;
        boolean m29353h = c6548fC.m29353h(interfaceC8203tv) | c6548fC.m29353h(obj);
        Object m29325L4 = c6548fC.m29325L();
        if (m29353h || m29325L4 == obj2) {
            m29325L4 = new C1401V9(2, interfaceC8203tv, obj);
            c6548fC.m29358j0(m29325L4);
        }
        AbstractC9028Gz0.m2891p((InterfaceC13254te0) m29325L4, c6548fC);
        boolean m29353h2 = c6548fC.m29353h(interfaceC8203tv) | c6548fC.m29353h(c0844Mb) | c6548fC.m29349f(m31653N2) | c6548fC.m29349f(m31653N);
        Object m29325L5 = c6548fC.m29325L();
        if (m29353h2 || m29325L5 == obj2) {
            Object c1563Xb = new C1563Xb(interfaceC8203tv, c0844Mb, m31653N2, m31653N, null);
            c6548fC.m29358j0(c1563Xb);
            m29325L5 = c1563Xb;
        }
        AbstractC9028Gz0.m2883h(c6548fC, interfaceC8203tv, (Function2) m29325L5);
        InterfaceC10548d02 interfaceC10548d02 = (InterfaceC10548d02) v31.getValue();
        return interfaceC10548d02 == null ? c0844Mb.f9412c : interfaceC10548d02;
    }
}
