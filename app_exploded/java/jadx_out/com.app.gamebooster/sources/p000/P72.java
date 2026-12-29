package p000;

import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class P72 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f11354i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC10548d02 f11355j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P72(Zd2 zd2, int i) {
        super(0);
        this.f11354i = i;
        this.f11355j = zd2;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f11354i) {
            case 0:
                return Boolean.valueOf(((Number) this.f11355j.getValue()).floatValue() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            default:
                return Boolean.valueOf(((Number) this.f11355j.getValue()).floatValue() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
    }
}
