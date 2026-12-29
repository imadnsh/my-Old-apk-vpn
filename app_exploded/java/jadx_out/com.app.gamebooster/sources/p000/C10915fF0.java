package p000;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;

/* renamed from: fF0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C10915fF0 extends AbstractC13852xF0 implements InterfaceC10425cF0 {

    /* renamed from: n */
    public final Object f44842n;

    /* renamed from: o */
    public final Object f44843o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10915fF0(AbstractC12872rE0 abstractC12872rE0, InterfaceC14276zt1 interfaceC14276zt1) {
        super(abstractC12872rE0, interfaceC14276zt1);
        AbstractC10379bz0.m10865q(interfaceC14276zt1, "descriptor");
        OM0 om0 = OM0.f10862b;
        this.f44842n = AbstractC13019s81.m34079V(om0, new C10589dF0(this, 0));
        this.f44843o = AbstractC13019s81.m34079V(om0, new C10589dF0(this, 1));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC10425cF0
    public final Object get() {
        return ((C10752eF0) this.f44842n.getValue()).call(new Object[0]);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC10425cF0
    public final Object getDelegate() {
        return this.f44843o.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC12711qF0
    public final InterfaceC10099aF0 getGetter() {
        return (C10752eF0) this.f44842n.getValue();
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        return get();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.AbstractC13852xF0
    /* renamed from: w */
    public final AbstractC13363uF0 mo29406w() {
        return (C10752eF0) this.f44842n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC12711qF0
    public final InterfaceC10262bF0 getGetter() {
        return (C10752eF0) this.f44842n.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10915fF0(AbstractC12872rE0 abstractC12872rE0, String str, String str2, Object obj) {
        super(abstractC12872rE0, str, str2, obj);
        AbstractC10379bz0.m10865q(abstractC12872rE0, "container");
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(str2, InAppPurchaseMetaData.KEY_SIGNATURE);
        OM0 om0 = OM0.f10862b;
        this.f44842n = AbstractC13019s81.m34079V(om0, new C10589dF0(this, 0));
        this.f44843o = AbstractC13019s81.m34079V(om0, new C10589dF0(this, 1));
    }
}
