package p000;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HF0 implements InterfaceC14176zF0 {

    /* renamed from: a */
    public final InterfaceC14176zF0 f5588a;

    public HF0(InterfaceC14176zF0 interfaceC14176zF0) {
        AbstractC10379bz0.m10865q(interfaceC14176zF0, "origin");
        this.f5588a = interfaceC14176zF0;
    }

    @Override // p000.InterfaceC14176zF0
    /* renamed from: c */
    public final boolean mo491c() {
        return this.f5588a.mo491c();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        HF0 hf0 = obj instanceof HF0 ? (HF0) obj : null;
        InterfaceC14176zF0 interfaceC14176zF0 = hf0 != null ? hf0.f5588a : null;
        InterfaceC14176zF0 interfaceC14176zF02 = this.f5588a;
        if (!AbstractC10379bz0.m10859k(interfaceC14176zF02, interfaceC14176zF0)) {
            return false;
        }
        InterfaceC11728kE0 mo492f = interfaceC14176zF02.mo492f();
        if (mo492f instanceof XD0) {
            InterfaceC14176zF0 interfaceC14176zF03 = obj instanceof InterfaceC14176zF0 ? (InterfaceC14176zF0) obj : null;
            InterfaceC11728kE0 mo492f2 = interfaceC14176zF03 != null ? interfaceC14176zF03.mo492f() : null;
            if (mo492f2 != null && (mo492f2 instanceof XD0)) {
                return AbstractC13019s81.m34065H((XD0) mo492f).equals(AbstractC13019s81.m34065H((XD0) mo492f2));
            }
        }
        return false;
    }

    @Override // p000.InterfaceC14176zF0
    /* renamed from: f */
    public final InterfaceC11728kE0 mo492f() {
        return this.f5588a.mo492f();
    }

    @Override // p000.RD0
    public final List getAnnotations() {
        return this.f5588a.getAnnotations();
    }

    public final int hashCode() {
        return this.f5588a.hashCode();
    }

    @Override // p000.InterfaceC14176zF0
    /* renamed from: j */
    public final List mo493j() {
        return this.f5588a.mo493j();
    }

    public final String toString() {
        return "KTypeWrapper: " + this.f5588a;
    }
}
