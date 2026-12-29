package p000;

import com.facebook.react.bridge.Callback;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class H41 extends B41 {

    /* renamed from: b */
    public final /* synthetic */ int f5455b;

    /* renamed from: c */
    public final /* synthetic */ int f5456c;

    /* renamed from: d */
    public final /* synthetic */ Object f5457d;

    public /* synthetic */ H41(int i, Object obj, int i2) {
        this.f5455b = i2;
        this.f5456c = i;
        this.f5457d = obj;
    }

    @Override // p000.B41
    /* renamed from: a */
    public final void mo439a(L41 l41) {
        switch (this.f5455b) {
            case 0:
                AbstractC10379bz0.m10865q(l41, "animatedNodesManager");
                l41.m4251j(this.f5456c, (Callback) this.f5457d);
                break;
            default:
                AbstractC10379bz0.m10865q(l41, "animatedNodesManager");
                l41.m4259r(this.f5456c, (C13659w41) this.f5457d);
                break;
        }
    }
}
