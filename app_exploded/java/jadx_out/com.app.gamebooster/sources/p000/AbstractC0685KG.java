package p000;

/* renamed from: KG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0685KG extends AbstractC7997r0 implements InterfaceC0083BF {

    /* renamed from: a */
    public static final C0610JG f7802a = new C0610JG(V81.f16064e, new C0301Eb(15));

    public AbstractC0685KG() {
        super(V81.f16064e);
    }

    /* renamed from: g0 */
    public abstract void mo3536g0(InterfaceC0481HG interfaceC0481HG, Runnable runnable);

    @Override // p000.AbstractC7997r0, p000.InterfaceC0481HG
    public final InterfaceC0344FG get(InterfaceC0409GG interfaceC0409GG) {
        InterfaceC0344FG interfaceC0344FG;
        AbstractC10379bz0.m10865q(interfaceC0409GG, "key");
        if (interfaceC0409GG instanceof C0610JG) {
            C0610JG c0610jg = (C0610JG) interfaceC0409GG;
            InterfaceC0409GG key = getKey();
            AbstractC10379bz0.m10865q(key, "key");
            if ((key == c0610jg || c0610jg.f6995b == key) && (interfaceC0344FG = (InterfaceC0344FG) c0610jg.f6994a.invoke(this)) != null) {
                return interfaceC0344FG;
            }
        } else if (V81.f16064e == interfaceC0409GG) {
            return this;
        }
        return null;
    }

    /* renamed from: h0 */
    public void mo3537h0(InterfaceC0481HG interfaceC0481HG, Runnable runnable) {
        AbstractC12602pe0.m33346U(this, interfaceC0481HG, runnable);
    }

    /* renamed from: i0 */
    public boolean mo4093i0(InterfaceC0481HG interfaceC0481HG) {
        return !(this instanceof Ii2);
    }

    /* renamed from: j0 */
    public AbstractC0685KG mo3538j0(int i) {
        AbstractC11621je0.m31684k(i);
        return new C11585jO0(this, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if (((p000.InterfaceC0344FG) r3.f6994a.invoke(r2)) == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        return p000.C12505p00.f54523a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
    
        if (p000.V81.f16064e == r3) goto L15;
     */
    @Override // p000.AbstractC7997r0, p000.InterfaceC0481HG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.InterfaceC0481HG minusKey(p000.InterfaceC0409GG r3) {
        /*
            r2 = this;
            java.lang.String r0 = "key"
            p000.AbstractC10379bz0.m10865q(r3, r0)
            boolean r1 = r3 instanceof p000.C0610JG
            if (r1 == 0) goto L25
            JG r3 = (p000.C0610JG) r3
            GG r1 = r2.getKey()
            p000.AbstractC10379bz0.m10865q(r1, r0)
            if (r1 == r3) goto L1a
            GG r0 = r3.f6995b
            if (r0 != r1) goto L19
            goto L1a
        L19:
            return r2
        L1a:
            kotlin.jvm.functions.Function1 r3 = r3.f6994a
            java.lang.Object r3 = r3.invoke(r2)
            FG r3 = (p000.InterfaceC0344FG) r3
            if (r3 == 0) goto L2c
            goto L29
        L25:
            V81 r0 = p000.V81.f16064e
            if (r0 != r3) goto L2c
        L29:
            p00 r3 = p000.C12505p00.f54523a
            return r3
        L2c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0685KG.minusKey(GG):HG");
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC6490eM.m29044M(this);
    }
}
