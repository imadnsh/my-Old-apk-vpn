package p000;

import androidx.glance.appwidget.protobuf.AbstractC1834a;
import androidx.glance.appwidget.protobuf.AbstractC1838e;
import androidx.glance.appwidget.protobuf.AbstractC1842i;
import androidx.glance.appwidget.protobuf.AbstractC1843j;
import androidx.glance.appwidget.protobuf.C1840g;
import androidx.glance.appwidget.protobuf.C1841h;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: Xu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9937Xu1 {

    /* renamed from: c */
    public static final C9937Xu1 f18102c = new C9937Xu1();

    /* renamed from: b */
    public final ConcurrentHashMap f18104b = new ConcurrentHashMap();

    /* renamed from: a */
    public final K71 f18103a = new K71(1);

    /* renamed from: a */
    public final InterfaceC12234nM1 m8303a(Class cls) {
        InterfaceC12234nM1 m9973z;
        Class cls2;
        AbstractC12170my0.m32558a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f18104b;
        InterfaceC12234nM1 interfaceC12234nM1 = (InterfaceC12234nM1) concurrentHashMap.get(cls);
        if (interfaceC12234nM1 != null) {
            return interfaceC12234nM1;
        }
        K71 k71 = this.f18103a;
        k71.getClass();
        Class cls3 = AbstractC1842i.f21135a;
        if (!AbstractC1838e.class.isAssignableFrom(cls) && (cls2 = AbstractC1842i.f21135a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
        C11519iy1 mo1573a = ((C13232tV0) k71.f7670b).mo1573a(cls);
        int i = mo1573a.f49663d;
        AbstractC1834a abstractC1834a = mo1573a.f49660a;
        if ((i & 2) == 2) {
            if (AbstractC1838e.class.isAssignableFrom(cls)) {
                m9973z = new C1841h(AbstractC1842i.f21138d, AbstractC10397c50.f22251a, abstractC1834a);
            } else {
                AbstractC1843j abstractC1843j = AbstractC1842i.f21136b;
                Z40 z40 = AbstractC10397c50.f22252b;
                if (z40 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                m9973z = new C1841h(abstractC1843j, z40, abstractC1834a);
            }
        } else if (AbstractC1838e.class.isAssignableFrom(cls)) {
            m9973z = (mo1573a.f49663d & 1) == 1 ? C1840g.m9973z(mo1573a, G81.f4791b, AbstractC10935fP0.f44953b, AbstractC1842i.f21138d, AbstractC10397c50.f22251a, VV0.f16292b) : C1840g.m9973z(mo1573a, G81.f4791b, AbstractC10935fP0.f44953b, AbstractC1842i.f21138d, null, VV0.f16292b);
        } else if ((mo1573a.f49663d & 1) == 1) {
            D81 d81 = G81.f4790a;
            C10282bP0 c10282bP0 = AbstractC10935fP0.f44952a;
            AbstractC1843j abstractC1843j2 = AbstractC1842i.f21136b;
            Z40 z402 = AbstractC10397c50.f22252b;
            if (z402 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            m9973z = C1840g.m9973z(mo1573a, d81, c10282bP0, abstractC1843j2, z402, VV0.f16291a);
        } else {
            m9973z = C1840g.m9973z(mo1573a, G81.f4790a, AbstractC10935fP0.f44952a, AbstractC1842i.f21137c, null, VV0.f16291a);
        }
        InterfaceC12234nM1 interfaceC12234nM12 = (InterfaceC12234nM1) concurrentHashMap.putIfAbsent(cls, m9973z);
        return interfaceC12234nM12 != null ? interfaceC12234nM12 : m9973z;
    }
}
