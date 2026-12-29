package p000;

import java.util.Collection;
import java.util.LinkedHashSet;

/* renamed from: FR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0356FR extends AbstractC0677K8 {

    /* renamed from: w */
    public final /* synthetic */ O10 f4234w;

    /* renamed from: x */
    public final /* synthetic */ LinkedHashSet f4235x;

    /* renamed from: y */
    public final /* synthetic */ boolean f4236y;

    public C0356FR(O10 o10, LinkedHashSet linkedHashSet, boolean z) {
        this.f4234w = o10;
        this.f4235x = linkedHashSet;
        this.f4236y = z;
    }

    /* renamed from: G0 */
    public static /* synthetic */ void m2280G0(int i) {
        Object[] objArr = new Object[3];
        if (i == 1) {
            objArr[0] = "fromSuper";
        } else if (i == 2) {
            objArr[0] = "fromCurrent";
        } else if (i == 3) {
            objArr[0] = "member";
        } else if (i != 4) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "overridden";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
        if (i == 1 || i == 2) {
            objArr[2] = "conflict";
        } else if (i == 3 || i == 4) {
            objArr[2] = "setOverriddenDescriptors";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: n */
    public final void mo1938n(InterfaceC7703mt interfaceC7703mt) {
        if (interfaceC7703mt == null) {
            m2280G0(0);
            throw null;
        }
        C8673Aj1.m287r(interfaceC7703mt, new C0463H(this, 12));
        this.f4235x.add(interfaceC7703mt);
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: q0 */
    public final void mo2281q0(InterfaceC7703mt interfaceC7703mt, Collection collection) {
        if (interfaceC7703mt == null) {
            m2280G0(3);
            throw null;
        }
        if (!this.f4236y || interfaceC7703mt.mo908b() == 2) {
            interfaceC7703mt.mo915j0(collection);
        }
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: x */
    public final void mo1939x(InterfaceC7703mt interfaceC7703mt, InterfaceC7703mt interfaceC7703mt2) {
        if (interfaceC7703mt2 != null) {
            return;
        }
        m2280G0(2);
        throw null;
    }
}
