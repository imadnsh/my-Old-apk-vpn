package com.google.android.gms.internal.ads;

import android.os.Handler;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzfze implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        Handler handler;
        Handler handler2;
        Runnable runnable;
        Handler handler3;
        Runnable runnable2;
        handler = zzfzh.zzc;
        if (handler != null) {
            handler2 = zzfzh.zzc;
            runnable = zzfzh.zzk;
            handler2.post(runnable);
            handler3 = zzfzh.zzc;
            runnable2 = zzfzh.zzl;
            handler3.postDelayed(runnable2, 200L);
        }
    }
}
