package androidx.lifecycle;

import android.os.Handler;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C13316ty2;
import p000.EN0;
import p000.HN0;
import p000.RunnableC12416oV0;
import p000.XN0;
import p000.ZN0;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m32050d2 = {"Landroidx/lifecycle/ProcessLifecycleOwner;", "LXN0;", "<init>", "()V", "Ig", "lifecycle-process_release"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ProcessLifecycleOwner implements XN0 {

    /* renamed from: i */
    public static final ProcessLifecycleOwner f21152i = new ProcessLifecycleOwner();

    /* renamed from: a */
    public int f21153a;

    /* renamed from: b */
    public int f21154b;

    /* renamed from: e */
    public Handler f21157e;

    /* renamed from: c */
    public boolean f21155c = true;

    /* renamed from: d */
    public boolean f21156d = true;

    /* renamed from: f */
    public final ZN0 f21158f = new ZN0(this, true);

    /* renamed from: g */
    public final RunnableC12416oV0 f21159g = new RunnableC12416oV0(this, 22);

    /* renamed from: h */
    public final C13316ty2 f21160h = new C13316ty2(this);

    private ProcessLifecycleOwner() {
    }

    /* renamed from: a */
    public final void m10056a() {
        int i = this.f21154b + 1;
        this.f21154b = i;
        if (i == 1) {
            if (this.f21155c) {
                this.f21158f.m8953e(EN0.ON_RESUME);
                this.f21155c = false;
            } else {
                Handler handler = this.f21157e;
                AbstractC10379bz0.m10862n(handler);
                handler.removeCallbacks(this.f21159g);
            }
        }
    }

    @Override // p000.XN0
    public final HN0 getLifecycle() {
        return this.f21158f;
    }
}
