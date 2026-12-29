package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: r0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7997r0 implements InterfaceC0344FG {
    private final InterfaceC0409GG key;

    public AbstractC7997r0(InterfaceC0409GG interfaceC0409GG) {
        AbstractC10379bz0.m10865q(interfaceC0409GG, "key");
        this.key = interfaceC0409GG;
    }

    @Override // p000.InterfaceC0481HG
    public <R> R fold(R r, Function2 function2) {
        return (R) AbstractC13032sC2.m34201y(this, r, function2);
    }

    @Override // p000.InterfaceC0481HG
    public <E extends InterfaceC0344FG> E get(InterfaceC0409GG interfaceC0409GG) {
        return (E) AbstractC13032sC2.m34202z(this, interfaceC0409GG);
    }

    @Override // p000.InterfaceC0344FG
    public InterfaceC0409GG getKey() {
        return this.key;
    }

    @Override // p000.InterfaceC0481HG
    public InterfaceC0481HG minusKey(InterfaceC0409GG interfaceC0409GG) {
        return AbstractC13032sC2.m34154H(this, interfaceC0409GG);
    }

    @Override // p000.InterfaceC0481HG
    public InterfaceC0481HG plus(InterfaceC0481HG interfaceC0481HG) {
        return AbstractC13032sC2.m34158L(this, interfaceC0481HG);
    }
}
