package p000;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.reflect.full.IllegalPropertyDelegateAccessException;

/* renamed from: xF0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC13852xF0 extends WD0 implements InterfaceC12711qF0 {

    /* renamed from: m */
    public static final Object f60239m = new Object();

    /* renamed from: g */
    public final AbstractC12872rE0 f60240g;

    /* renamed from: h */
    public final String f60241h;

    /* renamed from: i */
    public final String f60242i;

    /* renamed from: j */
    public final Object f60243j;

    /* renamed from: k */
    public final Object f60244k;

    /* renamed from: l */
    public final HF1 f60245l;

    public AbstractC13852xF0(AbstractC12872rE0 abstractC12872rE0, String str, String str2, InterfaceC14276zt1 interfaceC14276zt1, Object obj) {
        this.f60240g = abstractC12872rE0;
        this.f60241h = str;
        this.f60242i = str2;
        this.f60243j = obj;
        this.f60244k = AbstractC13019s81.m34079V(OM0.f10862b, new C12874rF0(this, 0));
        this.f60245l = AbstractC1609YI.m8541w(interfaceC14276zt1, new C12874rF0(this, 1));
    }

    public final boolean equals(Object obj) {
        AbstractC13852xF0 m30374c = AbstractC11481il2.m30374c(obj);
        return m30374c != null && AbstractC10379bz0.m10859k(this.f60240g, m30374c.f60240g) && AbstractC10379bz0.m10859k(this.f60241h, m30374c.f60241h) && AbstractC10379bz0.m10859k(this.f60242i, m30374c.f60242i) && AbstractC10379bz0.m10859k(this.f60243j, m30374c.f60243j);
    }

    @Override // p000.SD0
    public final String getName() {
        return this.f60241h;
    }

    public final int hashCode() {
        return this.f60242i.hashCode() + AbstractC13186t92.m34585c(this.f60240g.hashCode() * 31, 31, this.f60241h);
    }

    @Override // p000.InterfaceC12711qF0
    public final boolean isConst() {
        return mo7883p().isConst();
    }

    @Override // p000.InterfaceC12711qF0
    public final boolean isLateinit() {
        return mo7883p().mo914g0();
    }

    @Override // p000.SD0, p000.InterfaceC13198tE0
    public final boolean isSuspend() {
        return false;
    }

    @Override // p000.WD0
    /* renamed from: m */
    public final InterfaceC0059At mo7880m() {
        return mo29406w().mo7880m();
    }

    @Override // p000.WD0
    /* renamed from: n */
    public final AbstractC12872rE0 mo7881n() {
        return this.f60240g;
    }

    @Override // p000.WD0
    /* renamed from: o */
    public final InterfaceC0059At mo7882o() {
        mo29406w().getClass();
        return null;
    }

    @Override // p000.WD0
    /* renamed from: s */
    public final boolean mo7886s() {
        return this.f60243j != AbstractC7854ot.NO_RECEIVER;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: t */
    public final Member m35707t() {
        if (!mo7883p().mo919t()) {
            return null;
        }
        C7576kx c7576kx = AbstractC13211tK1.f57663a;
        IK1 m34638b = AbstractC13211tK1.m34638b(mo7883p());
        if (m34638b instanceof C12870rD0) {
            C12870rD0 c12870rD0 = (C12870rD0) m34638b;
            InterfaceC12681q41 interfaceC12681q41 = c12870rD0.f56017i;
            C14010yD0 c14010yD0 = c12870rD0.f56016h;
            if ((c14010yD0.f60973b & 16) == 16) {
                C13685wD0 c13685wD0 = c14010yD0.f60978g;
                int i = c13685wD0.f59603b;
                if ((i & 1) != 1 || (i & 2) != 2) {
                    return null;
                }
                return this.f60240g.m33786n(interfaceC12681q41.getString(c13685wD0.f59604c), interfaceC12681q41.getString(c13685wD0.f59605d));
            }
        }
        return (Field) this.f60244k.getValue();
    }

    public final String toString() {
        C0095BR c0095br = PF1.f11447a;
        return PF1.m5566c(mo7883p());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public final Object m35708u(Member member, Object obj) {
        try {
            Object obj2 = f60239m;
            if (obj == obj2 && mo7883p().mo899I() == null) {
                throw new RuntimeException("'" + this + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            Object m34118s = mo7886s() ? AbstractC13019s81.m34118s(this.f60243j, mo7883p()) : obj;
            if (m34118s == obj2) {
                m34118s = null;
            }
            if (!mo7886s()) {
                obj = null;
            }
            if (obj == obj2) {
                obj = null;
            }
            AccessibleObject accessibleObject = member instanceof AccessibleObject ? (AccessibleObject) member : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(AbstractC8978Ga2.m2681U(this));
            }
            if (member == 0) {
                return null;
            }
            if (member instanceof Field) {
                return ((Field) member).get(m34118s);
            }
            if (!(member instanceof Method)) {
                throw new AssertionError("delegate field/method " + member + " neither field nor method");
            }
            int length = ((Method) member).getParameterTypes().length;
            if (length == 0) {
                return ((Method) member).invoke(null, null);
            }
            if (length == 1) {
                Method method = (Method) member;
                if (m34118s == null) {
                    Class<?> cls = ((Method) member).getParameterTypes()[0];
                    AbstractC10379bz0.m10864p(cls, "get(...)");
                    m34118s = AbstractC11481il2.m30376e(cls);
                }
                return method.invoke(null, m34118s);
            }
            if (length != 2) {
                throw new AssertionError("delegate method " + member + " should take 0, 1, or 2 parameters");
            }
            Method method2 = (Method) member;
            if (obj == null) {
                Class<?> cls2 = ((Method) member).getParameterTypes()[1];
                AbstractC10379bz0.m10864p(cls2, "get(...)");
                obj = AbstractC11481il2.m30376e(cls2);
            }
            return method2.invoke(null, m34118s, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalPropertyDelegateAccessException("Cannot obtain the delegate of a non-accessible property. Use \"isAccessible = true\" to make the property accessible", e);
        }
    }

    @Override // p000.WD0
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public final InterfaceC14276zt1 mo7883p() {
        Object invoke = this.f60245l.invoke();
        AbstractC10379bz0.m10864p(invoke, "invoke(...)");
        return (InterfaceC14276zt1) invoke;
    }

    /* renamed from: w */
    public abstract AbstractC13363uF0 mo29406w();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC13852xF0(AbstractC12872rE0 abstractC12872rE0, String str, String str2, Object obj) {
        this(abstractC12872rE0, str, str2, null, obj);
        AbstractC10379bz0.m10865q(abstractC12872rE0, "container");
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(str2, InAppPurchaseMetaData.KEY_SIGNATURE);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbstractC13852xF0(p000.AbstractC12872rE0 r8, p000.InterfaceC14276zt1 r9) {
        /*
            r7 = this;
            java.lang.String r0 = "descriptor"
            p000.AbstractC10379bz0.m10865q(r9, r0)
            o41 r0 = r9.getName()
            java.lang.String r3 = r0.m32911b()
            java.lang.String r0 = "asString(...)"
            p000.AbstractC10379bz0.m10864p(r3, r0)
            IK1 r0 = p000.AbstractC13211tK1.m34638b(r9)
            java.lang.String r4 = r0.mo3505Q()
            java.lang.Object r6 = p000.AbstractC7854ot.NO_RECEIVER
            r1 = r7
            r2 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13852xF0.<init>(rE0, zt1):void");
    }
}
