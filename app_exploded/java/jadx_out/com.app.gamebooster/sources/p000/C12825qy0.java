package p000;

import android.content.Context;
import android.net.ConnectivityManager;

/* renamed from: qy0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12825qy0 implements W01, InterfaceC8722Bh0 {

    /* renamed from: a */
    public final Context f55866a;

    public /* synthetic */ C12825qy0(Context context) {
        this.f55866a = context;
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return new IY0(this.f55866a, 2);
    }

    @Override // p000.InterfaceC8722Bh0, javax.inject.Provider
    public Object get() {
        return (ConnectivityManager) this.f55866a.getSystemService("connectivity");
    }
}
