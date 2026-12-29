package p000;

import com.google.protobuf.AbstractC3086e;
import com.google.protobuf.AbstractC3090i;
import com.google.protobuf.AbstractC3092k;
import com.google.protobuf.C3088g;
import com.google.protobuf.C3089h;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: Yu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9991Yu1 {

    /* renamed from: c */
    public static final C9991Yu1 f18909c = new C9991Yu1();

    /* renamed from: b */
    public final ConcurrentHashMap f18911b = new ConcurrentHashMap();

    /* renamed from: a */
    public final Q71 f18910a = new Q71(1);

    /* renamed from: a */
    public final InterfaceC12399oM1 m8727a(Class cls) {
        InterfaceC12399oM1 m16731B;
        Class cls2;
        AbstractC12333ny0.m32878a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f18911b;
        InterfaceC12399oM1 interfaceC12399oM1 = (InterfaceC12399oM1) concurrentHashMap.get(cls);
        if (interfaceC12399oM1 != null) {
            return interfaceC12399oM1;
        }
        Q71 q71 = this.f18910a;
        q71.getClass();
        Class cls3 = AbstractC3090i.f27446a;
        if (!AbstractC3086e.class.isAssignableFrom(cls) && (cls2 = AbstractC3090i.f27446a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
        C11682jy1 mo1936a = ((C13395uV0) q71.f12243a).mo1936a(cls);
        int i = mo1936a.f50504d;
        ZZ0 zz0 = mo1936a.f50501a;
        if ((i & 2) == 2) {
            if (AbstractC3086e.class.isAssignableFrom(cls)) {
                m16731B = new C3089h(AbstractC3090i.f27448c, AbstractC10561d50.f43065a, zz0);
            } else {
                AbstractC3092k abstractC3092k = AbstractC3090i.f27447b;
                C10071a50 c10071a50 = AbstractC10561d50.f43066b;
                if (c10071a50 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                m16731B = new C3089h(abstractC3092k, c10071a50, zz0);
            }
        } else if (AbstractC3086e.class.isAssignableFrom(cls)) {
            m16731B = AbstractC0804Lz.m4582A(mo1936a.m31822a()) != 1 ? C3088g.m16731B(mo1936a, H81.f5500b, AbstractC10772eP0.f44084b, AbstractC3090i.f27448c, AbstractC10561d50.f43065a, WV0.f16991b) : C3088g.m16731B(mo1936a, H81.f5500b, AbstractC10772eP0.f44084b, AbstractC3090i.f27448c, null, WV0.f16991b);
        } else if (AbstractC0804Lz.m4582A(mo1936a.m31822a()) != 1) {
            E81 e81 = H81.f5499a;
            C10119aP0 c10119aP0 = AbstractC10772eP0.f44083a;
            AbstractC3092k abstractC3092k2 = AbstractC3090i.f27447b;
            C10071a50 c10071a502 = AbstractC10561d50.f43066b;
            if (c10071a502 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            m16731B = C3088g.m16731B(mo1936a, e81, c10119aP0, abstractC3092k2, c10071a502, WV0.f16990a);
        } else {
            m16731B = C3088g.m16731B(mo1936a, H81.f5499a, AbstractC10772eP0.f44083a, AbstractC3090i.f27447b, null, WV0.f16990a);
        }
        InterfaceC12399oM1 interfaceC12399oM12 = (InterfaceC12399oM1) concurrentHashMap.putIfAbsent(cls, m16731B);
        return interfaceC12399oM12 != null ? interfaceC12399oM12 : m16731B;
    }

    /* renamed from: b */
    public final InterfaceC12399oM1 m8728b(Object obj) {
        return m8727a(obj.getClass());
    }
}
