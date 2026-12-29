package p000;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.lang.reflect.Member;

/* renamed from: kF0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C11730kF0 extends AbstractC13852xF0 implements InterfaceC11241hF0 {

    /* renamed from: n */
    public final Object f50713n;

    /* renamed from: o */
    public final Object f50714o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11730kF0(AbstractC12872rE0 abstractC12872rE0, String str, String str2, Object obj) {
        super(abstractC12872rE0, str, str2, obj);
        AbstractC10379bz0.m10865q(abstractC12872rE0, "container");
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(str2, InAppPurchaseMetaData.KEY_SIGNATURE);
        OM0 om0 = OM0.f10862b;
        this.f50713n = AbstractC13019s81.m34079V(om0, new C11404iF0(this, 0));
        this.f50714o = AbstractC13019s81.m34079V(om0, new C11404iF0(this, 1));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC11241hF0
    public final Object get(Object obj) {
        return ((C11567jF0) this.f50713n.getValue()).call(obj);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC11241hF0
    public final Object getDelegate(Object obj) {
        return m35708u((Member) this.f50714o.getValue(), obj);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC12711qF0
    public final InterfaceC10099aF0 getGetter() {
        return (C11567jF0) this.f50713n.getValue();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return get(obj);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.AbstractC13852xF0
    /* renamed from: w */
    public final AbstractC13363uF0 mo29406w() {
        return (C11567jF0) this.f50713n.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC12711qF0
    public final InterfaceC11078gF0 getGetter() {
        return (C11567jF0) this.f50713n.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11730kF0(AbstractC12872rE0 abstractC12872rE0, InterfaceC14276zt1 interfaceC14276zt1) {
        super(abstractC12872rE0, interfaceC14276zt1);
        AbstractC10379bz0.m10865q(interfaceC14276zt1, "descriptor");
        OM0 om0 = OM0.f10862b;
        this.f50713n = AbstractC13019s81.m34079V(om0, new C11404iF0(this, 0));
        this.f50714o = AbstractC13019s81.m34079V(om0, new C11404iF0(this, 1));
    }
}
