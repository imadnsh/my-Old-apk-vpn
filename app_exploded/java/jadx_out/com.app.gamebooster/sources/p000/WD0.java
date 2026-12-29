package p000;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.reflect.full.IllegalCallableAccessException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class WD0 implements SD0, EF0 {

    /* renamed from: a */
    public final HF1 f16801a = AbstractC1609YI.m8541w(null, new TD0(this, 0));

    /* renamed from: b */
    public final HF1 f16802b = AbstractC1609YI.m8541w(null, new TD0(this, 1));

    /* renamed from: c */
    public final HF1 f16803c = AbstractC1609YI.m8541w(null, new TD0(this, 2));

    /* renamed from: d */
    public final HF1 f16804d = AbstractC1609YI.m8541w(null, new TD0(this, 3));

    /* renamed from: e */
    public final HF1 f16805e = AbstractC1609YI.m8541w(null, new TD0(this, 4));

    /* renamed from: f */
    public final Object f16806f = AbstractC13019s81.m34079V(OM0.f10862b, new TD0(this, 5));

    /* renamed from: a */
    public static Object m7879a(BF0 bf0) {
        Class m34065H = AbstractC13019s81.m34065H(AbstractC14007yB2.m36047x(bf0));
        if (m34065H.isArray()) {
            Object newInstance = Array.newInstance(m34065H.getComponentType(), 0);
            AbstractC10379bz0.m10864p(newInstance, "run(...)");
            return newInstance;
        }
        throw new C12554pI0("Cannot instantiate the default empty array of type " + m34065H.getSimpleName() + ", because it is not an array type");
    }

    @Override // p000.SD0
    public final Object call(Object... objArr) {
        AbstractC10379bz0.m10865q(objArr, "args");
        try {
            return mo7880m().call(objArr);
        } catch (IllegalAccessException e) {
            throw new IllegalCallableAccessException(e);
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.SD0
    public final Object callBy(Map map) {
        boolean z;
        Object m7879a;
        AbstractC10379bz0.m10865q(map, "args");
        boolean z2 = false;
        if (m7885r()) {
            List<VE0> parameters = getParameters();
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(parameters, 10));
            for (VE0 ve0 : parameters) {
                if (map.containsKey(ve0)) {
                    m7879a = map.get(ve0);
                    if (m7879a == null) {
                        throw new IllegalArgumentException("Annotation argument value cannot be null (" + ve0 + ')');
                    }
                } else {
                    YE0 ye0 = (YE0) ve0;
                    if (ye0.m8483m()) {
                        m7879a = null;
                    } else {
                        if (!ye0.m8484n()) {
                            throw new IllegalArgumentException("No argument provided for a required parameter: " + ye0);
                        }
                        m7879a = m7879a(ye0.m8482k());
                    }
                }
                arrayList.add(m7879a);
            }
            InterfaceC0059At mo7882o = mo7882o();
            if (mo7882o != null) {
                try {
                    return mo7882o.call(arrayList.toArray(new Object[0]));
                } catch (IllegalAccessException e) {
                    throw new IllegalCallableAccessException(e);
                }
            }
            throw new C12554pI0("This callable does not support a default call: " + mo7883p());
        }
        List<VE0> parameters2 = getParameters();
        if (parameters2.isEmpty()) {
            try {
                return mo7880m().call(isSuspend() ? new InterfaceC8489yF[]{null} : new InterfaceC8489yF[0]);
            } catch (IllegalAccessException e2) {
                throw new IllegalCallableAccessException(e2);
            }
        }
        int size = (isSuspend() ? 1 : 0) + parameters2.size();
        Object[] objArr = (Object[]) ((Object[]) this.f16805e.invoke()).clone();
        if (isSuspend()) {
            objArr[parameters2.size()] = null;
        }
        boolean booleanValue = ((Boolean) this.f16806f.getValue()).booleanValue();
        int i = 0;
        for (VE0 ve02 : parameters2) {
            int m7884q = booleanValue ? m7884q(ve02) : 1;
            if (map.containsKey(ve02)) {
                objArr[((YE0) ve02).f18425b] = map.get(ve02);
            } else {
                YE0 ye02 = (YE0) ve02;
                if (ye02.m8483m()) {
                    if (booleanValue) {
                        int i2 = i + m7884q;
                        for (int i3 = i; i3 < i2; i3++) {
                            int i4 = (i3 / 32) + size;
                            Object obj = objArr[i4];
                            AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Int");
                            objArr[i4] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i3 % 32)));
                        }
                        z = true;
                    } else {
                        z = true;
                        int i5 = (i / 32) + size;
                        Object obj2 = objArr[i5];
                        AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.Int");
                        objArr[i5] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i % 32)));
                    }
                    z2 = z;
                } else if (!ye02.m8484n()) {
                    throw new IllegalArgumentException("No argument provided for a required parameter: " + ye02);
                }
            }
            if (((YE0) ve02).f18426c == UE0.f15297c) {
                i += m7884q;
            }
        }
        if (!z2) {
            try {
                InterfaceC0059At mo7880m = mo7880m();
                Object[] copyOf = Arrays.copyOf(objArr, size);
                AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
                return mo7880m.call(copyOf);
            } catch (IllegalAccessException e3) {
                throw new IllegalCallableAccessException(e3);
            }
        }
        InterfaceC0059At mo7882o2 = mo7882o();
        if (mo7882o2 != null) {
            try {
                return mo7882o2.call(objArr);
            } catch (IllegalAccessException e4) {
                throw new IllegalCallableAccessException(e4);
            }
        }
        throw new C12554pI0("This callable does not support a default call: " + mo7883p());
    }

    @Override // p000.RD0
    public final List getAnnotations() {
        Object invoke = this.f16801a.invoke();
        AbstractC10379bz0.m10864p(invoke, "invoke(...)");
        return (List) invoke;
    }

    @Override // p000.SD0
    public final List getParameters() {
        Object invoke = this.f16802b.invoke();
        AbstractC10379bz0.m10864p(invoke, "invoke(...)");
        return (List) invoke;
    }

    @Override // p000.SD0
    public final InterfaceC14176zF0 getReturnType() {
        Object invoke = this.f16803c.invoke();
        AbstractC10379bz0.m10864p(invoke, "invoke(...)");
        return (InterfaceC14176zF0) invoke;
    }

    @Override // p000.SD0
    public final List getTypeParameters() {
        Object invoke = this.f16804d.invoke();
        AbstractC10379bz0.m10864p(invoke, "invoke(...)");
        return (List) invoke;
    }

    @Override // p000.SD0
    public final JF0 getVisibility() {
        C0621JR visibility = mo7883p().getVisibility();
        AbstractC10379bz0.m10864p(visibility, "getVisibility(...)");
        C9576Rc0 c9576Rc0 = AbstractC11481il2.f47301a;
        if (visibility.equals(AbstractC0696KR.f7910e)) {
            return JF0.f6989a;
        }
        if (visibility.equals(AbstractC0696KR.f7908c)) {
            return JF0.f6990b;
        }
        if (visibility.equals(AbstractC0696KR.f7909d)) {
            return JF0.f6991c;
        }
        if (visibility.equals(AbstractC0696KR.f7906a) || visibility.equals(AbstractC0696KR.f7907b)) {
            return JF0.f6992d;
        }
        return null;
    }

    @Override // p000.SD0
    public final boolean isAbstract() {
        return mo7883p().mo916k() == N01.f9828e;
    }

    @Override // p000.SD0
    public final boolean isFinal() {
        return mo7883p().mo916k() == N01.f9825b;
    }

    @Override // p000.SD0
    public final boolean isOpen() {
        return mo7883p().mo916k() == N01.f9827d;
    }

    /* renamed from: m */
    public abstract InterfaceC0059At mo7880m();

    /* renamed from: n */
    public abstract AbstractC12872rE0 mo7881n();

    /* renamed from: o */
    public abstract InterfaceC0059At mo7882o();

    /* renamed from: p */
    public abstract InterfaceC7703mt mo7883p();

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: q */
    public final int m7884q(VE0 ve0) {
        if (!((Boolean) this.f16806f.getValue()).booleanValue()) {
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before");
        }
        YE0 ye0 = (YE0) ve0;
        if (!AbstractC11481il2.m30379h(ye0.m8482k())) {
            return 1;
        }
        ArrayList m34069L = AbstractC13019s81.m34069L(AbstractC12776qh2.m33645k(ye0.m8482k().f928a));
        AbstractC10379bz0.m10862n(m34069L);
        return m34069L.size();
    }

    /* renamed from: r */
    public final boolean m7885r() {
        return AbstractC10379bz0.m10859k(getName(), "<init>") && mo7881n().mo6978a().isAnnotation();
    }

    /* renamed from: s */
    public abstract boolean mo7886s();
}
