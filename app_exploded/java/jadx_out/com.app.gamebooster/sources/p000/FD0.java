package p000;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class FD0 {

    /* renamed from: a */
    public static final X40 f4107a;

    static {
        X40 x40 = new X40();
        x40.m8124a(ED0.f3233a);
        x40.m8124a(ED0.f3234b);
        x40.m8124a(ED0.f3235c);
        x40.m8124a(ED0.f3236d);
        x40.m8124a(ED0.f3237e);
        x40.m8124a(ED0.f3238f);
        x40.m8124a(ED0.f3239g);
        x40.m8124a(ED0.f3240h);
        x40.m8124a(ED0.f3241i);
        x40.m8124a(ED0.f3242j);
        x40.m8124a(ED0.f3243k);
        x40.m8124a(ED0.f3244l);
        x40.m8124a(ED0.f3245m);
        x40.m8124a(ED0.f3246n);
        f4107a = x40;
    }

    /* renamed from: a */
    public static C11400iD0 m2245a(C9935Xt1 c9935Xt1, InterfaceC12681q41 interfaceC12681q41, QU1 qu1) {
        String m34802X0;
        AbstractC10379bz0.m10865q(c9935Xt1, "proto");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        AbstractC10379bz0.m10865q(qu1, "typeTable");
        C9582Rf0 c9582Rf0 = ED0.f3233a;
        AbstractC10379bz0.m10864p(c9582Rf0, "constructorSignature");
        C13685wD0 c13685wD0 = (C13685wD0) C90.m1060L(c9935Xt1, c9582Rf0);
        String string = (c13685wD0 == null || (c13685wD0.f59603b & 1) != 1) ? "<init>" : interfaceC12681q41.getString(c13685wD0.f59604c);
        if (c13685wD0 == null || (c13685wD0.f59603b & 2) != 2) {
            List list = c9935Xt1.f18067e;
            AbstractC10379bz0.m10864p(list, "getValueParameterList(...)");
            List<C9235Ku1> list2 = list;
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
            for (C9235Ku1 c9235Ku1 : list2) {
                AbstractC10379bz0.m10862n(c9235Ku1);
                String m2249e = m2249e(AbstractC12602pe0.m33350Z(c9235Ku1, qu1), interfaceC12681q41);
                if (m2249e == null) {
                    return null;
                }
                arrayList.add(m2249e);
            }
            m34802X0 = AbstractC8207tz.m34802X0(arrayList, "", "(", ")V", null, 56);
        } else {
            m34802X0 = interfaceC12681q41.getString(c13685wD0.f59605d);
        }
        return new C11400iD0(string, m34802X0);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 java.lang.String, still in use, count: 2, list:
          (r4v2 java.lang.String) from 0x0052: IF  (r4v2 java.lang.String) == (null java.lang.String)  -> B:23:0x0054 A[HIDDEN]
          (r4v2 java.lang.String) from 0x0055: PHI (r4v3 java.lang.String) = (r4v2 java.lang.String), (r4v5 java.lang.String) binds: [B:20:0x0052, B:15:0x0043] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:114)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* renamed from: b */
    public static p000.C11237hD0 m2246b(p000.C13140su1 r4, p000.InterfaceC12681q41 r5, p000.QU1 r6, boolean r7) {
        /*
            java.lang.String r0 = "proto"
            p000.AbstractC10379bz0.m10865q(r4, r0)
            java.lang.String r0 = "nameResolver"
            p000.AbstractC10379bz0.m10865q(r5, r0)
            java.lang.String r0 = "typeTable"
            p000.AbstractC10379bz0.m10865q(r6, r0)
            Rf0 r0 = p000.ED0.f3236d
            java.lang.String r1 = "propertySignature"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            java.lang.Object r0 = p000.C90.m1060L(r4, r0)
            yD0 r0 = (p000.C14010yD0) r0
            r1 = 0
            if (r0 != 0) goto L20
            goto L54
        L20:
            int r2 = r0.f60973b
            r3 = 1
            r2 = r2 & r3
            if (r2 != r3) goto L29
            vD0 r0 = r0.f60974c
            goto L2a
        L29:
            r0 = r1
        L2a:
            if (r0 != 0) goto L2f
            if (r7 == 0) goto L2f
            goto L54
        L2f:
            if (r0 == 0) goto L39
            int r7 = r0.f58910b
            r7 = r7 & r3
            if (r7 != r3) goto L39
            int r7 = r0.f58911c
            goto L3b
        L39:
            int r7 = r4.f57339f
        L3b:
            if (r0 == 0) goto L4a
            int r2 = r0.f58910b
            r3 = 2
            r2 = r2 & r3
            if (r2 != r3) goto L4a
            int r4 = r0.f58912d
            java.lang.String r4 = r5.getString(r4)
            goto L55
        L4a:
            Cu1 r4 = p000.AbstractC12602pe0.m33345T(r4, r6)
            java.lang.String r4 = m2249e(r4, r5)
            if (r4 != 0) goto L55
        L54:
            return r1
        L55:
            hD0 r6 = new hD0
            java.lang.String r5 = r5.getString(r7)
            r6.<init>(r5, r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.FD0.m2246b(su1, q41, QU1, boolean):hD0");
    }

    /* renamed from: c */
    public static C11400iD0 m2247c(C11833ku1 c11833ku1, InterfaceC12681q41 interfaceC12681q41, QU1 qu1) {
        String m4595l;
        AbstractC10379bz0.m10865q(c11833ku1, "proto");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        AbstractC10379bz0.m10865q(qu1, "typeTable");
        C9582Rf0 c9582Rf0 = ED0.f3234b;
        AbstractC10379bz0.m10864p(c9582Rf0, "methodSignature");
        C13685wD0 c13685wD0 = (C13685wD0) C90.m1060L(c11833ku1, c9582Rf0);
        int i = (c13685wD0 == null || (c13685wD0.f59603b & 1) != 1) ? c11833ku1.f51211f : c13685wD0.f59604c;
        if (c13685wD0 == null || (c13685wD0.f59603b & 2) != 2) {
            List m7485T = Uv2.m7485T(AbstractC12602pe0.m33337L(c11833ku1, qu1));
            List list = c11833ku1.f51221p;
            AbstractC10379bz0.m10864p(list, "getValueParameterList(...)");
            List<C9235Ku1> list2 = list;
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
            for (C9235Ku1 c9235Ku1 : list2) {
                AbstractC10379bz0.m10862n(c9235Ku1);
                arrayList.add(AbstractC12602pe0.m33350Z(c9235Ku1, qu1));
            }
            ArrayList m34810f1 = AbstractC8207tz.m34810f1(arrayList, m7485T);
            ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(m34810f1, 10));
            Iterator it = m34810f1.iterator();
            while (it.hasNext()) {
                String m2249e = m2249e((C8803Cu1) it.next(), interfaceC12681q41);
                if (m2249e == null) {
                    return null;
                }
                arrayList2.add(m2249e);
            }
            String m2249e2 = m2249e(AbstractC12602pe0.m33344S(c11833ku1, qu1), interfaceC12681q41);
            if (m2249e2 == null) {
                return null;
            }
            m4595l = AbstractC0804Lz.m4595l(AbstractC8207tz.m34802X0(arrayList2, "", "(", ")", null, 56), m2249e2, new StringBuilder());
        } else {
            m4595l = interfaceC12681q41.getString(c13685wD0.f59605d);
        }
        return new C11400iD0(interfaceC12681q41.getString(i), m4595l);
    }

    /* renamed from: d */
    public static final boolean m2248d(C13140su1 c13140su1) {
        AbstractC10379bz0.m10865q(c13140su1, "proto");
        Q80 q80 = AbstractC10095aD0.f19887a;
        Object m5308i = c13140su1.m5308i(ED0.f3237e);
        AbstractC10379bz0.m10864p(m5308i, "getExtension(...)");
        return q80.mo5911d(((Number) m5308i).intValue()).booleanValue();
    }

    /* renamed from: e */
    public static String m2249e(C8803Cu1 c8803Cu1, InterfaceC12681q41 interfaceC12681q41) {
        if (c8803Cu1.m1415n()) {
            return AbstractC7858ox.m33102b(interfaceC12681q41.mo10614r(c8803Cu1.f2278i));
        }
        return null;
    }

    /* renamed from: f */
    public static final Pair m2250f(String[] strArr, String[] strArr2) {
        AbstractC10379bz0.m10865q(strArr2, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(AbstractC7981qo.m33690a(strArr));
        C11726kD0 m2251g = m2251g(byteArrayInputStream, strArr2);
        C13196tD0 c13196tD0 = C9773Ut1.f15789M;
        c13196tD0.getClass();
        C6534ez c6534ez = new C6534ez(byteArrayInputStream);
        AbstractC0200D1 abstractC0200D1 = (AbstractC0200D1) c13196tD0.mo8265a(c6534ez, f4107a);
        try {
            c6534ez.m29254a(0);
            if (abstractC0200D1.isInitialized()) {
                return new Pair(m2251g, (C9773Ut1) abstractC0200D1);
            }
            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(new UninitializedMessageException().getMessage());
            invalidProtocolBufferException.f51159a = abstractC0200D1;
            throw invalidProtocolBufferException;
        } catch (InvalidProtocolBufferException e) {
            e.f51159a = abstractC0200D1;
            throw e;
        }
    }

    /* renamed from: g */
    public static C11726kD0 m2251g(ByteArrayInputStream byteArrayInputStream, String[] strArr) {
        DD0 dd0 = (DD0) DD0.f2526h.m34610b(byteArrayInputStream, f4107a);
        AbstractC10379bz0.m10864p(dd0, "parseDelimitedFrom(...)");
        return new C11726kD0(dd0, strArr);
    }

    /* renamed from: h */
    public static final Pair m2252h(String[] strArr, String[] strArr2) {
        AbstractC10379bz0.m10865q(strArr, "data");
        AbstractC10379bz0.m10865q(strArr2, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(AbstractC7981qo.m33690a(strArr));
        C11726kD0 m2251g = m2251g(byteArrayInputStream, strArr2);
        C13196tD0 c13196tD0 = C12488ou1.f54389l;
        c13196tD0.getClass();
        C6534ez c6534ez = new C6534ez(byteArrayInputStream);
        AbstractC0200D1 abstractC0200D1 = (AbstractC0200D1) c13196tD0.mo8265a(c6534ez, f4107a);
        try {
            c6534ez.m29254a(0);
            if (abstractC0200D1.isInitialized()) {
                return new Pair(m2251g, (C12488ou1) abstractC0200D1);
            }
            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(new UninitializedMessageException().getMessage());
            invalidProtocolBufferException.f51159a = abstractC0200D1;
            throw invalidProtocolBufferException;
        } catch (InvalidProtocolBufferException e) {
            e.f51159a = abstractC0200D1;
            throw e;
        }
    }
}
