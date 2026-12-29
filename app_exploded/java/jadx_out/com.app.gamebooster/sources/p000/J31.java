package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class J31 extends M31 implements EE0 {
    @Override // p000.AbstractC7854ot
    public SD0 computeReflected() {
        return IF1.f6249a.mo3771e(this);
    }

    @Override // p000.InterfaceC10425cF0
    public Object getDelegate() {
        return ((EE0) getReflected()).getDelegate();
    }

    @Override // p000.InterfaceC13254te0
    public Object invoke() {
        return get();
    }

    @Override // p000.InterfaceC12711qF0
    public InterfaceC10262bF0 getGetter() {
        return ((EE0) getReflected()).getGetter();
    }

    @Override // p000.NE0
    public DE0 getSetter() {
        return ((EE0) getReflected()).getSetter();
    }
}
