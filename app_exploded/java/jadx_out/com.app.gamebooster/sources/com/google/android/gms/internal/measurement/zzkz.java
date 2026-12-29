package com.google.android.gms.internal.measurement;

import p000.AbstractC1657Z0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzkz extends AbstractC1657Z0 {
    Object zza;

    public zzkz(Object obj, Runnable runnable) {
        this.zza = obj;
    }

    @Override // p000.AbstractC1657Z0
    public final void afterDone() {
        this.zza = null;
    }

    @Override // p000.AbstractC1657Z0
    public final String pendingToString() {
        Object obj = this.zza;
        return obj == null ? "" : obj.toString();
    }

    @Override // p000.AbstractC1657Z0
    public final boolean set(Object obj) {
        return super.set(obj);
    }

    @Override // p000.AbstractC1657Z0
    public final boolean setException(Throwable th) {
        return super.setException(th);
    }
}
