package p000;

/* renamed from: Vj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC9807Vj1 extends AbstractC7800oM implements InterfaceC9753Uj1 {

    /* renamed from: f */
    public final C9576Rc0 f16453f;

    /* renamed from: g */
    public final String f16454g;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbstractC9807Vj1(p000.InterfaceC12998s11 r4, p000.C9576Rc0 r5) {
        /*
            r3 = this;
            java.lang.String r0 = "module"
            p000.AbstractC10379bz0.m10865q(r4, r0)
            java.lang.String r0 = "fqName"
            p000.AbstractC10379bz0.m10865q(r5, r0)
            Td r0 = p000.W81.f16751c
            Sc0 r1 = r5.f13237a
            boolean r2 = r1.m6760c()
            if (r2 == 0) goto L17
            o41 r1 = p000.C9630Sc0.f14000e
            goto L1b
        L17:
            o41 r1 = r1.m6762f()
        L1b:
            td1 r2 = p000.IX1.f6443j9
            r3.<init>(r4, r0, r1, r2)
            r3.f16453f = r5
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "package "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = " of "
            r0.append(r5)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.f16454g = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC9807Vj1.<init>(s11, Rc0):void");
    }

    @Override // p000.AbstractC7800oM, p000.InterfaceC7602lM
    /* renamed from: H0, reason: merged with bridge method [inline-methods] */
    public final InterfaceC12998s11 mo521f() {
        InterfaceC7602lM mo521f = super.mo521f();
        AbstractC10379bz0.m10863o(mo521f, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (InterfaceC12998s11) mo521f;
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: c0 */
    public final Object mo520c0(InterfaceC7884pM interfaceC7884pM, Object obj) {
        return interfaceC7884pM.mo5906t(this, obj);
    }

    @Override // p000.AbstractC7800oM, p000.InterfaceC7733nM
    public IX1 getSource() {
        return IX1.f6443j9;
    }

    @Override // p000.AbstractC7670mM, p000.AbstractC0000A
    public String toString() {
        return this.f16454g;
    }
}
