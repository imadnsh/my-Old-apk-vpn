package com.google.firebase.messaging;

import com.google.firebase.messaging.WithinAppServiceConnection;

/* renamed from: com.google.firebase.messaging.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC3068k implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f27389a;

    /* renamed from: b */
    public final /* synthetic */ Object f27390b;

    public /* synthetic */ RunnableC3068k(Object obj, int i) {
        this.f27389a = i;
        this.f27390b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f27389a) {
            case 0:
                ((SharedPreferencesQueue) this.f27390b).syncState();
                break;
            default:
                ((WithinAppServiceConnection.BindRequest) this.f27390b).lambda$arrangeTimeout$0();
                break;
        }
    }
}
