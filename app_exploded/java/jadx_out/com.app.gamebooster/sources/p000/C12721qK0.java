package p000;

/* renamed from: qK0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C12721qK0 extends AbstractC9071Ht1 implements InterfaceC10425cF0 {

    /* renamed from: b */
    public final /* synthetic */ int f55441b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12721qK0(int i, int i2, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i);
        this.f55441b = i2;
    }

    @Override // p000.AbstractC7854ot
    public final SD0 computeReflected() {
        return IF1.f6249a.mo3773g(this);
    }

    @Override // p000.InterfaceC10425cF0
    public final Object get() {
        switch (this.f55441b) {
            case 0:
                return ((InterfaceC10548d02) this.receiver).getValue();
            case 1:
                return ((InterfaceC10548d02) this.receiver).getValue();
            case 2:
                return ((InterfaceC10548d02) this.receiver).getValue();
            case 3:
                return this.receiver.getClass().getSimpleName();
            default:
                return ((InterfaceC10548d02) this.receiver).getValue();
        }
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        return get();
    }

    @Override // p000.InterfaceC12711qF0
    public final InterfaceC10262bF0 getGetter() {
        return ((InterfaceC10425cF0) getReflected()).getGetter();
    }
}
