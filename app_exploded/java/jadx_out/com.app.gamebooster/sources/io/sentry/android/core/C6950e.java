package io.sentry.android.core;

import io.sentry.InterfaceC6816I1;
import io.sentry.InterfaceC7168f0;

/* renamed from: io.sentry.android.core.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C6950e implements InterfaceC6816I1 {

    /* renamed from: a */
    public final /* synthetic */ int f47925a;

    /* renamed from: b */
    public final /* synthetic */ String f47926b;

    public /* synthetic */ C6950e(String str, int i) {
        this.f47925a = i;
        this.f47926b = str;
    }

    @Override // io.sentry.InterfaceC6816I1
    /* renamed from: h */
    public final void mo10650h(InterfaceC7168f0 interfaceC7168f0) {
        int i = this.f47925a;
        String str = this.f47926b;
        switch (i) {
            case 0:
                int i2 = ActivityLifecycleIntegration.f47641v;
                interfaceC7168f0.mo30466M(str);
                break;
            case 1:
                interfaceC7168f0.mo30461H(str);
                break;
            default:
                interfaceC7168f0.mo30459F(str);
                break;
        }
    }
}
