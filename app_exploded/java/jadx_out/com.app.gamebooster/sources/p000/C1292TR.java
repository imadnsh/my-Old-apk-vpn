package p000;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* renamed from: TR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1292TR extends AbstractC0677K8 {

    /* renamed from: w */
    public final /* synthetic */ int f14703w;

    /* renamed from: x */
    public final /* synthetic */ AbstractCollection f14704x;

    public /* synthetic */ C1292TR(AbstractCollection abstractCollection, int i) {
        this.f14703w = i;
        this.f14704x = abstractCollection;
    }

    /* renamed from: G0 */
    public static /* synthetic */ void m7002G0(int i) {
        Object[] objArr = new Object[3];
        if (i == 1) {
            objArr[0] = "fromSuper";
        } else if (i != 2) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "fromCurrent";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
        if (i == 1 || i == 2) {
            objArr[2] = "conflict";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: n */
    public final void mo1938n(InterfaceC7703mt interfaceC7703mt) {
        switch (this.f14703w) {
            case 0:
                AbstractC10379bz0.m10865q(interfaceC7703mt, "fakeOverride");
                C8673Aj1.m287r(interfaceC7703mt, null);
                ((ArrayList) this.f14704x).add(interfaceC7703mt);
                return;
            default:
                if (interfaceC7703mt == null) {
                    m7002G0(0);
                    throw null;
                }
                C8673Aj1.m287r(interfaceC7703mt, null);
                ((LinkedHashSet) this.f14704x).add(interfaceC7703mt);
                return;
        }
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: x */
    public final void mo1939x(InterfaceC7703mt interfaceC7703mt, InterfaceC7703mt interfaceC7703mt2) {
        switch (this.f14703w) {
            case 0:
                AbstractC10379bz0.m10865q(interfaceC7703mt2, "fromCurrent");
                if (interfaceC7703mt2 instanceof AbstractC9958Ye0) {
                    ((AbstractC9958Ye0) interfaceC7703mt2).m8662O0(C1752aS.f20054a, interfaceC7703mt);
                    return;
                }
                return;
            default:
                if (interfaceC7703mt2 != null) {
                    return;
                }
                m7002G0(2);
                throw null;
        }
    }
}
