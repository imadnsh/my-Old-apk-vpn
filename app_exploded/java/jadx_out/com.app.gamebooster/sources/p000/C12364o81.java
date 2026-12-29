package p000;

import android.content.Context;
import android.net.ConnectivityManager;

/* renamed from: o81, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12364o81 extends AbstractC7457jE {

    /* renamed from: f */
    public final ConnectivityManager f53776f;

    /* renamed from: g */
    public final C1465W4 f53777g;

    public C12364o81(Context context, C10859ev2 c10859ev2) {
        super(context, c10859ev2);
        Object systemService = ((Context) this.f49883b).getSystemService("connectivity");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f53776f = (ConnectivityManager) systemService;
        this.f53777g = new C1465W4(this, 1);
    }

    @Override // p000.AbstractC7457jE
    /* renamed from: g */
    public final Object mo31453g() {
        return AbstractC12530p81.m33147a(this.f53776f);
    }

    @Override // p000.AbstractC7457jE
    /* renamed from: i */
    public final void mo31455i() {
        try {
            C13996y80.m35989h().m35991e(AbstractC12530p81.f54601a, "Registering network callback");
            J71.m3743a(this.f53776f, this.f53777g);
        } catch (IllegalArgumentException e) {
            C13996y80.m35989h().m35993g(AbstractC12530p81.f54601a, "Received exception while registering network callback", e);
        } catch (SecurityException e2) {
            C13996y80.m35989h().m35993g(AbstractC12530p81.f54601a, "Received exception while registering network callback", e2);
        }
    }

    @Override // p000.AbstractC7457jE
    /* renamed from: j */
    public final void mo31456j() {
        try {
            C13996y80.m35989h().m35991e(AbstractC12530p81.f54601a, "Unregistering network callback");
            H71.m2976c(this.f53776f, this.f53777g);
        } catch (IllegalArgumentException e) {
            C13996y80.m35989h().m35993g(AbstractC12530p81.f54601a, "Received exception while unregistering network callback", e);
        } catch (SecurityException e2) {
            C13996y80.m35989h().m35993g(AbstractC12530p81.f54601a, "Received exception while unregistering network callback", e2);
        }
    }
}
