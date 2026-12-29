package p000;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class KE0 extends C11730kF0 implements IE0 {

    /* renamed from: p */
    public final Object f7800p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KE0(AbstractC12872rE0 abstractC12872rE0, String str, String str2, Object obj) {
        super(abstractC12872rE0, str, str2, obj);
        AbstractC10379bz0.m10865q(abstractC12872rE0, "container");
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(str2, InAppPurchaseMetaData.KEY_SIGNATURE);
        this.f7800p = AbstractC13019s81.m34079V(OM0.f10862b, new C6733i2(this, 23));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.IE0
    /* renamed from: e */
    public final void mo1513e(Object obj, Object obj2) {
        ((JE0) this.f7800p.getValue()).call(obj, obj2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.NE0
    public final CE0 getSetter() {
        return (JE0) this.f7800p.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.IE0, p000.NE0
    public final HE0 getSetter() {
        return (JE0) this.f7800p.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KE0(AbstractC12872rE0 abstractC12872rE0, InterfaceC14276zt1 interfaceC14276zt1) {
        super(abstractC12872rE0, interfaceC14276zt1);
        AbstractC10379bz0.m10865q(interfaceC14276zt1, "descriptor");
        this.f7800p = AbstractC13019s81.m34079V(OM0.f10862b, new C6733i2(this, 23));
    }
}
