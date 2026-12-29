package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.view.View;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfxq extends zzfxt {

    @SuppressLint({"StaticFieldLeak"})
    private static final zzfxq zzb = new zzfxq();

    private zzfxq() {
    }

    public static zzfxq zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfxt
    public final boolean zzb() {
        Iterator it = zzfxr.zza().zzf().iterator();
        while (it.hasNext()) {
            View zzi = ((zzfwk) it.next()).zzi();
            if (zzi != null && zzi.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfxt
    public final void zzc(boolean z) {
        Iterator it = zzfxr.zza().zze().iterator();
        while (it.hasNext()) {
            ((zzfwk) it.next()).zzg().zzf(z);
        }
    }
}
