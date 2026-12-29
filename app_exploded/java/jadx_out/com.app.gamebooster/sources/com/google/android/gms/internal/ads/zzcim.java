package com.google.android.gms.internal.ads;

import android.os.Looper;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzcim implements Runnable {
    public zzcim(zzcio zzcioVar) {
        Objects.requireNonNull(zzcioVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Looper.myLooper().quit();
    }
}
