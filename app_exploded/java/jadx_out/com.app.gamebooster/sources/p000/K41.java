package p000;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReadableMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class K41 extends B41 {

    /* renamed from: b */
    public final /* synthetic */ int f7602b;

    /* renamed from: c */
    public final /* synthetic */ int f7603c;

    /* renamed from: d */
    public final /* synthetic */ ReadableMap f7604d;

    /* renamed from: e */
    public final /* synthetic */ Callback f7605e;

    public K41(int i, ReadableMap readableMap, Callback callback, int i2) {
        this.f7602b = i;
        this.f7603c = i2;
        this.f7604d = readableMap;
        this.f7605e = callback;
    }

    @Override // p000.B41
    /* renamed from: a */
    public final void mo439a(L41 l41) {
        AbstractC10379bz0.m10865q(l41, "animatedNodesManager");
        l41.m4258q(this.f7602b, this.f7604d, this.f7605e, this.f7603c);
    }
}
