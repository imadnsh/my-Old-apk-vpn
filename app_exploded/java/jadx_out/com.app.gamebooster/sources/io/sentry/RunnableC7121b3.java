package io.sentry;

/* renamed from: io.sentry.b3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC7121b3 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f48577a;

    /* renamed from: b */
    public final /* synthetic */ C7161d3 f48578b;

    public /* synthetic */ RunnableC7121b3(C7161d3 c7161d3, int i) {
        this.f48577a = i;
        this.f48578b = c7161d3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48577a) {
            case 0:
                C7161d3 c7161d3 = this.f48578b;
                EnumC7236l3 status = c7161d3.getStatus();
                if (status == null) {
                    status = EnumC7236l3.OK;
                }
                c7161d3.mo31092v(status, null);
                c7161d3.f48677l.set(false);
                break;
            default:
                C7161d3 c7161d32 = this.f48578b;
                EnumC7236l3 status2 = c7161d32.getStatus();
                if (status2 == null) {
                    status2 = EnumC7236l3.DEADLINE_EXCEEDED;
                }
                c7161d32.mo31074d(status2, c7161d32.f48683r.f49192g != null, null);
                c7161d32.f48678m.set(false);
                break;
        }
    }
}
