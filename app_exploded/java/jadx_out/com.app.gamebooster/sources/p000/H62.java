package p000;

import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class H62 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f5466a;

    /* renamed from: b */
    public final /* synthetic */ TestSuiteActivity f5467b;

    public /* synthetic */ H62(TestSuiteActivity testSuiteActivity, int i) {
        this.f5466a = i;
        this.f5467b = testSuiteActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5466a) {
            case 0:
                TestSuiteActivity.m22987a(this.f5467b);
                break;
            default:
                TestSuiteActivity.m22989b(this.f5467b);
                break;
        }
    }
}
