package com.unity3d.coherence;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* renamed from: com.unity3d.coherence.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5798a extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ Coherence f41376a;

    public C5798a(Coherence coherence) {
        this.f41376a = coherence;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.f41376a.batteryIntent = intent;
    }
}
