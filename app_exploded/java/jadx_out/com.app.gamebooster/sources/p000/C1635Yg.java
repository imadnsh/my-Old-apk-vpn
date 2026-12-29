package p000;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;

/* renamed from: Yg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1635Yg implements InterfaceC0344FG {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f18754a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC14273zs1 f18755b;

    public C1635Yg(AtomicReference atomicReference, InterfaceC14273zs1 interfaceC14273zs1) {
        this.f18754a = atomicReference;
        this.f18755b = interfaceC14273zs1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m8669a(kotlin.jvm.functions.Function2 r5, p000.AbstractC0017AF r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof p000.C1568Xg
            if (r0 == 0) goto L13
            r0 = r6
            Xg r0 = (p000.C1568Xg) r0
            int r1 = r0.f17869i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17869i = r1
            goto L18
        L13:
            Xg r0 = new Xg
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f17867g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f17869i
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2b:
            p000.AbstractC13426uh0.m34954S(r6)
            goto L68
        L2f:
            p000.AbstractC13426uh0.m34954S(r6)
            r0.f17866f = r5
            r0.f17869i = r3
            nu r6 = new nu
            yF r0 = p000.AbstractC10369bv2.m10803y(r0)
            r6.<init>(r3, r0)
            r6.m32863t()
            t7 r0 = new t7
            r2 = 8
            zs1 r3 = r4.f18755b
            r0.<init>(r3, r2)
            r6.m32865v(r0)
            java.util.concurrent.atomic.AtomicReference r0 = r4.f18754a
            java.lang.Object r0 = r0.getAndSet(r6)
            lu r0 = (p000.InterfaceC7640lu) r0
            if (r0 == 0) goto L5c
            r2 = 0
            r0.mo30169j(r2)
        L5c:
            ws1 r3 = (p000.C13786ws1) r3
            r3.mo30060l(r5)
            java.lang.Object r5 = r6.m32862s()
            if (r5 != r1) goto L68
            return
        L68:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1635Yg.m8669a(kotlin.jvm.functions.Function2, AF):void");
    }

    @Override // p000.InterfaceC0481HG
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0344FG get(InterfaceC0409GG interfaceC0409GG) {
        return AbstractC13032sC2.m34202z(this, interfaceC0409GG);
    }

    @Override // p000.InterfaceC0344FG
    public InterfaceC0409GG getKey() {
        return U81.f15234d;
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0481HG minusKey(InterfaceC0409GG interfaceC0409GG) {
        return AbstractC13032sC2.m34154H(this, interfaceC0409GG);
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0481HG plus(InterfaceC0481HG interfaceC0481HG) {
        return AbstractC13032sC2.m34158L(this, interfaceC0481HG);
    }
}
