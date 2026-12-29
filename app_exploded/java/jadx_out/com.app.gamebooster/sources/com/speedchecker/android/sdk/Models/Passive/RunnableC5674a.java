package com.speedchecker.android.sdk.Models.Passive;

import android.os.Looper;

/* renamed from: com.speedchecker.android.sdk.Models.Passive.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC5674a implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ boolean f41260a;

    /* renamed from: b */
    public final /* synthetic */ PState f41261b;

    public RunnableC5674a(PState pState, boolean z) {
        this.f41261b = pState;
        this.f41260a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Looper.prepare();
        PState pState = this.f41261b;
        pState.listenersLooperForPState[0] = Looper.myLooper();
        pState._registerListenersForPState(this.f41260a);
        Looper.loop();
    }
}
