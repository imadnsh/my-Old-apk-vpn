package p000;

/* renamed from: kF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7522kF extends AbstractC0000A implements DD1 {

    /* renamed from: c */
    public final /* synthetic */ int f50710c = 0;

    /* renamed from: d */
    public final C12352o41 f50711d;

    /* renamed from: e */
    public final InterfaceC7733nM f50712e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C7522kF(InterfaceC7564kt interfaceC7564kt, AbstractC13206tI0 abstractC13206tI0, C12352o41 c12352o41) {
        super(abstractC13206tI0);
        AbstractC10379bz0.m10865q(abstractC13206tI0, "receiverType");
        this.f50712e = (AbstractC7800oM) interfaceC7564kt;
        this.f50711d = c12352o41;
    }

    /* renamed from: F0 */
    public final C12352o41 m31900F0() {
        switch (this.f50710c) {
        }
        return this.f50711d;
    }

    @Override // p000.AbstractC0000A
    public final String toString() {
        switch (this.f50710c) {
            case 0:
                return getType() + ": Ctx { " + ((InterfaceC6464dx) this.f50712e) + " }";
            default:
                return "Cxt { " + ((AbstractC7800oM) this.f50712e) + " }";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7522kF(InterfaceC6464dx interfaceC6464dx, AbstractC13206tI0 abstractC13206tI0, C12352o41 c12352o41) {
        super(abstractC13206tI0);
        AbstractC10379bz0.m10865q(abstractC13206tI0, "receiverType");
        this.f50712e = interfaceC6464dx;
        this.f50711d = c12352o41;
    }
}
