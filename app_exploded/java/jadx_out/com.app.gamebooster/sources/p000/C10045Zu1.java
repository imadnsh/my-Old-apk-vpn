package p000;

import androidx.datastore.preferences.protobuf.AbstractC1790a;
import androidx.datastore.preferences.protobuf.AbstractC1794e;
import androidx.datastore.preferences.protobuf.AbstractC1798i;
import androidx.datastore.preferences.protobuf.AbstractC1799j;
import androidx.datastore.preferences.protobuf.C1796g;
import androidx.datastore.preferences.protobuf.C1797h;
import androidx.datastore.preferences.protobuf.C1801l;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: Zu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10045Zu1 {

    /* renamed from: c */
    public static final C10045Zu1 f19683c = new C10045Zu1();

    /* renamed from: b */
    public final ConcurrentHashMap f19685b = new ConcurrentHashMap();

    /* renamed from: a */
    public final C13893xZ1 f19684a = new C13893xZ1(1);

    /* renamed from: a */
    public final InterfaceC12563pM1 m9091a(Class cls) {
        InterfaceC12563pM1 m9699w;
        Class cls2;
        AbstractC12662py0.m33457a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f19685b;
        InterfaceC12563pM1 interfaceC12563pM1 = (InterfaceC12563pM1) concurrentHashMap.get(cls);
        if (interfaceC12563pM1 != null) {
            return interfaceC12563pM1;
        }
        C13893xZ1 c13893xZ1 = this.f19684a;
        c13893xZ1.getClass();
        Class cls3 = AbstractC1798i.f20922a;
        if (!AbstractC1794e.class.isAssignableFrom(cls) && (cls2 = AbstractC1798i.f20922a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        C11845ky1 mo2329a = ((C13558vV0) c13893xZ1.f60442b).mo2329a(cls);
        int i = mo2329a.f51288d;
        AbstractC1790a abstractC1790a = mo2329a.f51285a;
        if ((i & 2) == 2) {
            if (AbstractC1794e.class.isAssignableFrom(cls)) {
                m9699w = new C1797h(AbstractC1798i.f20924c, AbstractC10724e50.f43818a, abstractC1790a);
            } else {
                AbstractC1799j abstractC1799j = AbstractC1798i.f20923b;
                C10234b50 c10234b50 = AbstractC10724e50.f43819b;
                if (c10234b50 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                m9699w = new C1797h(abstractC1799j, c10234b50, abstractC1790a);
            }
        } else if (AbstractC1794e.class.isAssignableFrom(cls)) {
            C10234b50 c10234b502 = null;
            F81 f81 = I81.f6205b;
            C11098gP0 c11098gP0 = AbstractC11261hP0.f46258b;
            C1801l c1801l = AbstractC1798i.f20924c;
            if (AbstractC0804Lz.m4582A(mo2329a.m32116a()) != 1) {
                c10234b502 = AbstractC10724e50.f43818a;
            }
            C10234b50 c10234b503 = c10234b502;
            UV0 uv0 = XV0.f17709b;
            int[] iArr = C1796g.f20904n;
            if (!(mo2329a instanceof C11845ky1)) {
                mo2329a.getClass();
                throw new ClassCastException();
            }
            m9699w = C1796g.m9699w(mo2329a, f81, c11098gP0, c1801l, c10234b503, uv0);
        } else {
            C10234b50 c10234b504 = null;
            F81 f812 = I81.f6204a;
            C11098gP0 c11098gP02 = AbstractC11261hP0.f46257a;
            AbstractC1799j abstractC1799j2 = AbstractC1798i.f20923b;
            if (AbstractC0804Lz.m4582A(mo2329a.m32116a()) != 1 && (c10234b504 = AbstractC10724e50.f43819b) == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            C10234b50 c10234b505 = c10234b504;
            UV0 uv02 = XV0.f17708a;
            int[] iArr2 = C1796g.f20904n;
            if (!(mo2329a instanceof C11845ky1)) {
                mo2329a.getClass();
                throw new ClassCastException();
            }
            m9699w = C1796g.m9699w(mo2329a, f812, c11098gP02, abstractC1799j2, c10234b505, uv02);
        }
        InterfaceC12563pM1 interfaceC12563pM12 = (InterfaceC12563pM1) concurrentHashMap.putIfAbsent(cls, m9699w);
        return interfaceC12563pM12 != null ? interfaceC12563pM12 : m9699w;
    }
}
