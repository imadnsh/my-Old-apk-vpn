package p000;

import android.content.Context;
import android.net.ConnectivityManager;
import java.util.HashSet;

/* renamed from: DN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0224DN implements InterfaceC8555zD {

    /* renamed from: a */
    public final Context f2628a;

    /* renamed from: b */
    public final C13205tH1 f2629b;

    public C0224DN(Context context, C13205tH1 c13205tH1) {
        this.f2628a = context.getApplicationContext();
        this.f2629b = c13205tH1;
    }

    @Override // p000.VN0
    public final void onDestroy() {
    }

    @Override // p000.VN0
    public final void onStart() {
        C11437iV1 m30293i = C11437iV1.m30293i(this.f2628a);
        C13205tH1 c13205tH1 = this.f2629b;
        synchronized (m30293i) {
            ((HashSet) m30293i.f47149d).add(c13205tH1);
            m30293i.m30304l();
        }
    }

    @Override // p000.VN0
    public final void onStop() {
        C11437iV1 m30293i = C11437iV1.m30293i(this.f2628a);
        C13205tH1 c13205tH1 = this.f2629b;
        synchronized (m30293i) {
            ((HashSet) m30293i.f47149d).remove(c13205tH1);
            if (m30293i.f47147b && ((HashSet) m30293i.f47149d).isEmpty()) {
                C12273ne0 c12273ne0 = (C12273ne0) m30293i.f47148c;
                ((ConnectivityManager) ((C13642vy2) c12273ne0.f53352c).get()).unregisterNetworkCallback((C1465W4) c12273ne0.f53353d);
                m30293i.f47147b = false;
            }
        }
    }
}
