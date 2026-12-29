package p000;

import com.ironsource.C5126m4;
import java.io.Serializable;
import kotlin.jvm.functions.Function2;

/* renamed from: uA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8219uA implements InterfaceC0481HG, Serializable {

    /* renamed from: a */
    public final InterfaceC0481HG f58224a;

    /* renamed from: b */
    public final InterfaceC0344FG f58225b;

    public C8219uA(InterfaceC0344FG interfaceC0344FG, InterfaceC0481HG interfaceC0481HG) {
        AbstractC10379bz0.m10865q(interfaceC0481HG, "left");
        AbstractC10379bz0.m10865q(interfaceC0344FG, "element");
        this.f58224a = interfaceC0481HG;
        this.f58225b = interfaceC0344FG;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8219uA) {
            C8219uA c8219uA = (C8219uA) obj;
            c8219uA.getClass();
            int i = 2;
            C8219uA c8219uA2 = c8219uA;
            int i2 = 2;
            while (true) {
                InterfaceC0481HG interfaceC0481HG = c8219uA2.f58224a;
                c8219uA2 = interfaceC0481HG instanceof C8219uA ? (C8219uA) interfaceC0481HG : null;
                if (c8219uA2 == null) {
                    break;
                }
                i2++;
            }
            C8219uA c8219uA3 = this;
            while (true) {
                InterfaceC0481HG interfaceC0481HG2 = c8219uA3.f58224a;
                c8219uA3 = interfaceC0481HG2 instanceof C8219uA ? (C8219uA) interfaceC0481HG2 : null;
                if (c8219uA3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                C8219uA c8219uA4 = this;
                while (true) {
                    InterfaceC0344FG interfaceC0344FG = c8219uA4.f58225b;
                    if (!AbstractC10379bz0.m10859k(c8219uA.get(interfaceC0344FG.getKey()), interfaceC0344FG)) {
                        z = false;
                        break;
                    }
                    InterfaceC0481HG interfaceC0481HG3 = c8219uA4.f58224a;
                    if (!(interfaceC0481HG3 instanceof C8219uA)) {
                        AbstractC10379bz0.m10863o(interfaceC0481HG3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                        InterfaceC0344FG interfaceC0344FG2 = (InterfaceC0344FG) interfaceC0481HG3;
                        z = AbstractC10379bz0.m10859k(c8219uA.get(interfaceC0344FG2.getKey()), interfaceC0344FG2);
                        break;
                    }
                    c8219uA4 = (C8219uA) interfaceC0481HG3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000.InterfaceC0481HG
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(this.f58224a.fold(obj, function2), this.f58225b);
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0344FG get(InterfaceC0409GG interfaceC0409GG) {
        AbstractC10379bz0.m10865q(interfaceC0409GG, "key");
        C8219uA c8219uA = this;
        while (true) {
            InterfaceC0344FG interfaceC0344FG = c8219uA.f58225b.get(interfaceC0409GG);
            if (interfaceC0344FG != null) {
                return interfaceC0344FG;
            }
            InterfaceC0481HG interfaceC0481HG = c8219uA.f58224a;
            if (!(interfaceC0481HG instanceof C8219uA)) {
                return interfaceC0481HG.get(interfaceC0409GG);
            }
            c8219uA = (C8219uA) interfaceC0481HG;
        }
    }

    public final int hashCode() {
        return this.f58225b.hashCode() + this.f58224a.hashCode();
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0481HG minusKey(InterfaceC0409GG interfaceC0409GG) {
        AbstractC10379bz0.m10865q(interfaceC0409GG, "key");
        InterfaceC0344FG interfaceC0344FG = this.f58225b;
        InterfaceC0344FG interfaceC0344FG2 = interfaceC0344FG.get(interfaceC0409GG);
        InterfaceC0481HG interfaceC0481HG = this.f58224a;
        if (interfaceC0344FG2 != null) {
            return interfaceC0481HG;
        }
        InterfaceC0481HG minusKey = interfaceC0481HG.minusKey(interfaceC0409GG);
        return minusKey == interfaceC0481HG ? this : minusKey == C12505p00.f54523a ? interfaceC0344FG : new C8219uA(interfaceC0344FG, minusKey);
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0481HG plus(InterfaceC0481HG interfaceC0481HG) {
        AbstractC10379bz0.m10865q(interfaceC0481HG, "context");
        return interfaceC0481HG == C12505p00.f54523a ? this : (InterfaceC0481HG) interfaceC0481HG.fold(this, new C0307Eg(28));
    }

    public final String toString() {
        return GD0.m2531m(new StringBuilder(C5126m4.j.f36037d), (String) fold("", new C0307Eg(19)), ']');
    }
}
