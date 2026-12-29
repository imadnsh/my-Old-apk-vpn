package p000;

import com.facebook.react.bridge.ReadableMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class F41 extends B41 {

    /* renamed from: b */
    public final /* synthetic */ int f3953b;

    /* renamed from: c */
    public final /* synthetic */ int f3954c;

    /* renamed from: d */
    public final /* synthetic */ ReadableMap f3955d;

    public /* synthetic */ F41(int i, ReadableMap readableMap, int i2) {
        this.f3953b = i2;
        this.f3954c = i;
        this.f3955d = readableMap;
    }

    @Override // p000.B41
    /* renamed from: a */
    public final void mo439a(L41 l41) {
        switch (this.f3953b) {
            case 0:
                AbstractC10379bz0.m10865q(l41, "animatedNodesManager");
                l41.m4245d(this.f3954c, this.f3955d);
                break;
            default:
                AbstractC10379bz0.m10865q(l41, "animatedNodesManager");
                l41.m4263v(this.f3954c, this.f3955d);
                break;
        }
    }
}
