package com.google.android.gms.internal.measurement;

import java.util.WeakHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzvx extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final /* bridge */ /* synthetic */ Object initialValue() {
        WeakHashMap weakHashMap;
        WeakHashMap weakHashMap2;
        zzwq zzwqVar = new zzwq(zzrn.zza(Thread.currentThread()));
        Thread currentThread = Thread.currentThread();
        weakHashMap = zzvy.zze;
        synchronized (weakHashMap) {
            weakHashMap2 = zzvy.zze;
            weakHashMap2.put(currentThread, zzwqVar);
        }
        return zzwqVar;
    }
}
