package p000;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class GE0 extends C10915fF0 implements EE0 {

    /* renamed from: p */
    public final Object f4859p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GE0(AbstractC12872rE0 abstractC12872rE0, InterfaceC14276zt1 interfaceC14276zt1) {
        super(abstractC12872rE0, interfaceC14276zt1);
        AbstractC10379bz0.m10865q(interfaceC14276zt1, "descriptor");
        this.f4859p = AbstractC13019s81.m34079V(OM0.f10862b, new C6733i2(this, 22));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.NE0
    public final CE0 getSetter() {
        return (FE0) this.f4859p.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.EE0
    public final void set(Object obj) {
        ((FE0) this.f4859p.getValue()).call(obj);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.EE0, p000.NE0
    public final DE0 getSetter() {
        return (FE0) this.f4859p.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GE0(AbstractC12872rE0 abstractC12872rE0, String str, String str2, Object obj) {
        super(abstractC12872rE0, str, str2, obj);
        AbstractC10379bz0.m10865q(abstractC12872rE0, "container");
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(str2, InAppPurchaseMetaData.KEY_SIGNATURE);
        this.f4859p = AbstractC13019s81.m34079V(OM0.f10862b, new C6733i2(this, 22));
    }
}
