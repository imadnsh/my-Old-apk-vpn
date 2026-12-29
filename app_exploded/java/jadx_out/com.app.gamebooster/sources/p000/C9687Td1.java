package p000;

/* renamed from: Td1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9687Td1 implements InterfaceC7565ku {

    /* renamed from: a */
    public final AbstractC9309Md1 f14865a;

    /* renamed from: b */
    public final /* synthetic */ C9741Ud1 f14866b;

    public C9687Td1(C9741Ud1 c9741Ud1, AbstractC9309Md1 abstractC9309Md1) {
        AbstractC10379bz0.m10865q(abstractC9309Md1, "onBackPressedCallback");
        this.f14866b = c9741Ud1;
        this.f14865a = abstractC9309Md1;
    }

    @Override // p000.InterfaceC7565ku
    public final void cancel() {
        C9741Ud1 c9741Ud1 = this.f14866b;
        C1181Rh c1181Rh = c9741Ud1.f15601b;
        AbstractC9309Md1 abstractC9309Md1 = this.f14865a;
        c1181Rh.remove(abstractC9309Md1);
        if (AbstractC10379bz0.m10859k(c9741Ud1.f15602c, abstractC9309Md1)) {
            abstractC9309Md1.handleOnBackCancelled();
            c9741Ud1.f15602c = null;
        }
        abstractC9309Md1.removeCancellable(this);
        InterfaceC13254te0 enabledChangedCallback$activity_release = abstractC9309Md1.getEnabledChangedCallback$activity_release();
        if (enabledChangedCallback$activity_release != null) {
            enabledChangedCallback$activity_release.invoke();
        }
        abstractC9309Md1.setEnabledChangedCallback$activity_release(null);
    }
}
