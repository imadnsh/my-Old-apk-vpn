package p000;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.io.ByteArrayInputStream;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class KF1 extends JF1 {
    /* renamed from: m */
    public static AbstractC12872rE0 m4092m(AbstractC7854ot abstractC7854ot) {
        InterfaceC12217nE0 owner = abstractC7854ot.getOwner();
        return owner instanceof AbstractC12872rE0 ? (AbstractC12872rE0) owner : C12339o00.f53692b;
    }

    @Override // p000.JF1
    /* renamed from: a */
    public final InterfaceC13198tE0 mo3767a(AbstractC10156af0 abstractC10156af0) {
        AbstractC12872rE0 m4092m = m4092m(abstractC10156af0);
        String name = abstractC10156af0.getName();
        String signature = abstractC10156af0.getSignature();
        Object boundReceiver = abstractC10156af0.getBoundReceiver();
        AbstractC10379bz0.m10865q(m4092m, "container");
        AbstractC10379bz0.m10865q(name, "name");
        AbstractC10379bz0.m10865q(signature, InAppPurchaseMetaData.KEY_SIGNATURE);
        return new C13524vE0(m4092m, name, signature, null, boundReceiver);
    }

    @Override // p000.JF1
    /* renamed from: b */
    public final XD0 mo3768b(Class cls) {
        return AbstractC1647Ys.m8703a(cls);
    }

    @Override // p000.JF1
    /* renamed from: c */
    public final InterfaceC12217nE0 mo3769c(Class cls) {
        C9076Hw0 c9076Hw0 = AbstractC1647Ys.f18860a;
        AbstractC10379bz0.m10865q(cls, "jClass");
        return (InterfaceC12217nE0) AbstractC1647Ys.f18861b.m3335A(cls);
    }

    @Override // p000.JF1
    /* renamed from: d */
    public final InterfaceC14176zF0 mo3770d(InterfaceC14176zF0 interfaceC14176zF0) {
        AbstractC10379bz0.m10865q(interfaceC14176zF0, "type");
        AbstractC13206tI0 abstractC13206tI0 = ((BF0) interfaceC14176zF0).f928a;
        if (!(abstractC13206tI0 instanceof KU1)) {
            throw new IllegalArgumentException(("Non-simple type cannot be a mutable collection type: " + interfaceC14176zF0).toString());
        }
        InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
        InterfaceC6464dx interfaceC6464dx = mo1043c instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo1043c : null;
        if (interfaceC6464dx == null) {
            throw new IllegalArgumentException("Non-class type cannot be a mutable collection type: " + interfaceC14176zF0);
        }
        KU1 ku1 = (KU1) abstractC13206tI0;
        String str = JA0.f6870a;
        C9576Rc0 c9576Rc0 = (C9576Rc0) JA0.f6880k.get(AbstractC0557IR.m3547h(interfaceC6464dx));
        if (c9576Rc0 == null) {
            throw new IllegalArgumentException("Not a readonly collection: " + interfaceC6464dx);
        }
        InterfaceC11466ig2 mo2811o = AbstractC0557IR.m3544e(interfaceC6464dx).m30014j(c9576Rc0).mo2811o();
        AbstractC10379bz0.m10864p(mo2811o, "getTypeConstructor(...)");
        C10651dg2 mo361o0 = ku1.mo361o0();
        List mo360l0 = ku1.mo360l0();
        boolean mo363t0 = ku1.mo363t0();
        AbstractC10379bz0.m10865q(mo361o0, "annotations");
        AbstractC10379bz0.m10865q(mo360l0, "arguments");
        return new BF0(AbstractC11621je0.m31656Q(mo361o0, mo2811o, mo360l0, mo363t0), null);
    }

    @Override // p000.JF1
    /* renamed from: e */
    public final EE0 mo3771e(J31 j31) {
        return new GE0(m4092m(j31), j31.getName(), j31.getSignature(), j31.getBoundReceiver());
    }

    @Override // p000.JF1
    /* renamed from: f */
    public final IE0 mo3772f(L31 l31) {
        return new KE0(m4092m(l31), l31.getName(), l31.getSignature(), l31.getBoundReceiver());
    }

    @Override // p000.JF1
    /* renamed from: g */
    public final InterfaceC10425cF0 mo3773g(C12721qK0 c12721qK0) {
        return new C10915fF0(m4092m(c12721qK0), c12721qK0.getName(), c12721qK0.getSignature(), c12721qK0.getBoundReceiver());
    }

    @Override // p000.JF1
    /* renamed from: h */
    public final InterfaceC11241hF0 mo3774h(AbstractC8909Et1 abstractC8909Et1) {
        return new C11730kF0(m4092m(abstractC8909Et1), abstractC8909Et1.getName(), abstractC8909Et1.getSignature(), abstractC8909Et1.getBoundReceiver());
    }

    @Override // p000.JF1
    /* renamed from: i */
    public final InterfaceC12056mF0 mo3775i(C9017Gt1 c9017Gt1) {
        return new C12548pF0(m4092m(c9017Gt1), c9017Gt1.getName(), c9017Gt1.getSignature());
    }

    @Override // p000.JF1
    /* renamed from: j */
    public final String mo3776j(InterfaceC9526Qe0 interfaceC9526Qe0) {
        C13524vE0 m30373b;
        Metadata metadata = (Metadata) interfaceC9526Qe0.getClass().getAnnotation(Metadata.class);
        C13524vE0 c13524vE0 = null;
        if (metadata != null) {
            String[] m32049d1 = metadata.m32049d1();
            if (m32049d1.length == 0) {
                m32049d1 = null;
            }
            if (m32049d1 != null) {
                String[] m32050d2 = metadata.m32050d2();
                X40 x40 = FD0.f4107a;
                AbstractC10379bz0.m10865q(m32050d2, "strings");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(AbstractC7981qo.m33690a(m32049d1));
                X40 x402 = FD0.f4107a;
                C11726kD0 m2251g = FD0.m2251g(byteArrayInputStream, m32050d2);
                X40 x403 = FD0.f4107a;
                C13196tD0 c13196tD0 = C11833ku1.f51206z;
                c13196tD0.getClass();
                C6534ez c6534ez = new C6534ez(byteArrayInputStream);
                AbstractC0200D1 abstractC0200D1 = (AbstractC0200D1) c13196tD0.mo8265a(c6534ez, x403);
                try {
                    c6534ez.m29254a(0);
                    if (!abstractC0200D1.isInitialized()) {
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(new UninitializedMessageException().getMessage());
                        invalidProtocolBufferException.f51159a = abstractC0200D1;
                        throw invalidProtocolBufferException;
                    }
                    C11833ku1 c11833ku1 = (C11833ku1) abstractC0200D1;
                    C12340o01 c12340o01 = new C12340o01(metadata.m32052mv(), (metadata.m32054xi() & 8) != 0);
                    Class<?> cls = interfaceC9526Qe0.getClass();
                    C9127Iu1 c9127Iu1 = c11833ku1.f51222q;
                    AbstractC10379bz0.m10864p(c9127Iu1, "getTypeTable(...)");
                    c13524vE0 = new C13524vE0(C12339o00.f53692b, (AU1) AbstractC11481il2.m30377f(cls, c11833ku1, m2251g, new QU1(c9127Iu1), c12340o01, GF1.f4866b));
                } catch (InvalidProtocolBufferException e) {
                    e.f51159a = abstractC0200D1;
                    throw e;
                }
            }
        }
        if (c13524vE0 == null || (m30373b = AbstractC11481il2.m30373b(c13524vE0)) == null) {
            return super.mo3776j(interfaceC9526Qe0);
        }
        C0095BR c0095br = PF1.f11447a;
        InterfaceC9850We0 mo7883p = m30373b.mo7883p();
        StringBuilder sb = new StringBuilder();
        PF1.m5564a(mo7883p, sb);
        List mo1413z = mo7883p.mo1413z();
        AbstractC10379bz0.m10864p(mo1413z, "getValueParameters(...)");
        AbstractC8207tz.m34801W0(mo1413z, sb, ", ", "(", ")", OF1.f10744c, 48);
        sb.append(" -> ");
        AbstractC13206tI0 returnType = mo7883p.getReturnType();
        AbstractC10379bz0.m10862n(returnType);
        sb.append(PF1.m5567d(returnType));
        return sb.toString();
    }

    @Override // p000.JF1
    /* renamed from: k */
    public final String mo3777k(EI0 ei0) {
        return mo3776j(ei0);
    }

    @Override // p000.JF1
    /* renamed from: l */
    public final InterfaceC14176zF0 mo3778l(XD0 xd0, List list, boolean z) {
        if (!(xd0 instanceof InterfaceC1387Uw)) {
            return AbstractC10369bv2.m10796r(xd0, list, z, Collections.EMPTY_LIST);
        }
        Class mo6978a = ((InterfaceC1387Uw) xd0).mo6978a();
        C9076Hw0 c9076Hw0 = AbstractC1647Ys.f18860a;
        AbstractC10379bz0.m10865q(mo6978a, "jClass");
        AbstractC10379bz0.m10865q(list, "arguments");
        if (list.isEmpty()) {
            return z ? (InterfaceC14176zF0) AbstractC1647Ys.f18863d.m3335A(mo6978a) : (InterfaceC14176zF0) AbstractC1647Ys.f18862c.m3335A(mo6978a);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) AbstractC1647Ys.f18864e.m3335A(mo6978a);
        Pair pair = new Pair(list, Boolean.valueOf(z));
        Object obj = concurrentHashMap.get(pair);
        if (obj == null) {
            BF0 m10796r = AbstractC10369bv2.m10796r(AbstractC1647Ys.m8703a(mo6978a), list, z, C12994s00.f56619a);
            Object putIfAbsent = concurrentHashMap.putIfAbsent(pair, m10796r);
            obj = putIfAbsent == null ? m10796r : putIfAbsent;
        }
        return (InterfaceC14176zF0) obj;
    }
}
