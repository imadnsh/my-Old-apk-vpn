package p000;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* renamed from: O8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ComponentCallbacks2C0944O8 implements ComponentCallbacks2 {

    /* renamed from: a */
    public final /* synthetic */ UH1 f10683a;

    public ComponentCallbacks2C0944O8(UH1 uh1) {
        this.f10683a = uh1;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        UH1 uh1 = this.f10683a;
        synchronized (uh1) {
            uh1.f15311a.m33131c();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        UH1 uh1 = this.f10683a;
        synchronized (uh1) {
            uh1.f15311a.m33131c();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        UH1 uh1 = this.f10683a;
        synchronized (uh1) {
            uh1.f15311a.m33131c();
        }
    }
}
