package p000;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: Hy0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9080Hy0 implements InterfaceC11466ig2, InterfaceC11629jg2 {

    /* renamed from: a */
    public AbstractC13206tI0 f6114a;

    /* renamed from: b */
    public final LinkedHashSet f6115b;

    /* renamed from: c */
    public final int f6116c;

    public C9080Hy0(AbstractCollection abstractCollection) {
        AbstractC10379bz0.m10865q(abstractCollection, "typesToIntersect");
        abstractCollection.isEmpty();
        LinkedHashSet linkedHashSet = new LinkedHashSet(abstractCollection);
        this.f6115b = linkedHashSet;
        this.f6116c = linkedHashSet.hashCode();
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: b */
    public final Collection mo1042b() {
        return this.f6115b;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: c */
    public final InterfaceC8602zx mo1043c() {
        return null;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: d */
    public final boolean mo1044d() {
        return false;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: e */
    public final AbstractC11247hI0 mo1045e() {
        AbstractC11247hI0 mo1045e = ((AbstractC13206tI0) this.f6115b.iterator().next()).mo362r0().mo1045e();
        AbstractC10379bz0.m10864p(mo1045e, "getBuiltIns(...)");
        return mo1045e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9080Hy0)) {
            return false;
        }
        return AbstractC10379bz0.m10859k(this.f6115b, ((C9080Hy0) obj).f6115b);
    }

    /* renamed from: f */
    public final KU1 m3389f() {
        C10651dg2.f43522b.getClass();
        return AbstractC11621je0.m31658S(C10651dg2.f43523c, this, C12994s00.f56619a, false, H02.m2943r("member scope for intersection type", this.f6115b), new C0463H(this, 14));
    }

    /* renamed from: g */
    public final String m3390g(Function1 function1) {
        AbstractC10379bz0.m10865q(function1, "getProperTypeRelatedToStringify");
        return AbstractC8207tz.m34802X0(AbstractC8207tz.m34819o1(new W70(function1, 1), this.f6115b), " & ", "{", "}", new C9100Ih0(function1, 1), 24);
    }

    @Override // p000.InterfaceC11466ig2
    public final List getParameters() {
        return C12994s00.f56619a;
    }

    public final int hashCode() {
        return this.f6116c;
    }

    public final String toString() {
        return m3390g(C10.f1516f);
    }
}
