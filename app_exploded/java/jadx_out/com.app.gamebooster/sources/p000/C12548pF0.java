package p000;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;

/* renamed from: pF0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C12548pF0 extends AbstractC13852xF0 implements InterfaceC12056mF0 {

    /* renamed from: n */
    public final Object f54680n;

    /* renamed from: o */
    public final Object f54681o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12548pF0(AbstractC12872rE0 abstractC12872rE0, String str, String str2) {
        super(abstractC12872rE0, str, str2, AbstractC7854ot.NO_RECEIVER);
        AbstractC10379bz0.m10865q(abstractC12872rE0, "container");
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(str2, InAppPurchaseMetaData.KEY_SIGNATURE);
        OM0 om0 = OM0.f10862b;
        this.f54680n = AbstractC13019s81.m34079V(om0, new C12219nF0(this, 0));
        this.f54681o = AbstractC13019s81.m34079V(om0, new C12219nF0(this, 1));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC12711qF0
    public final InterfaceC10099aF0 getGetter() {
        return (C12384oF0) this.f54680n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C12384oF0) this.f54680n.getValue()).call(obj, obj2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.AbstractC13852xF0
    /* renamed from: w */
    public final AbstractC13363uF0 mo29406w() {
        return (C12384oF0) this.f54680n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC12711qF0
    public final InterfaceC11893lF0 getGetter() {
        return (C12384oF0) this.f54680n.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12548pF0(AbstractC12872rE0 abstractC12872rE0, InterfaceC14276zt1 interfaceC14276zt1) {
        super(abstractC12872rE0, interfaceC14276zt1);
        AbstractC10379bz0.m10865q(interfaceC14276zt1, "descriptor");
        OM0 om0 = OM0.f10862b;
        this.f54680n = AbstractC13019s81.m34079V(om0, new C12219nF0(this, 0));
        this.f54681o = AbstractC13019s81.m34079V(om0, new C12219nF0(this, 1));
    }
}
