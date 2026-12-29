package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class zzxa extends zzwt {
    private final HashMap zza = new HashMap();
    private Handler zzb;

    @Override // com.google.android.gms.internal.ads.zzwt
    public final void zzN() {
        for (zzwz zzwzVar : this.zza.values()) {
            zzwzVar.zza.zzr(zzwzVar.zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwt
    public void zza(zziu zziuVar) {
        this.zzb = zzfq.zzd(null);
    }

    @Override // com.google.android.gms.internal.ads.zzwt
    public final void zzc() {
        for (zzwz zzwzVar : this.zza.values()) {
            zzwzVar.zza.zzs(zzwzVar.zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwt
    public void zzd() {
        HashMap hashMap = this.zza;
        for (zzwz zzwzVar : hashMap.values()) {
            zzxv zzxvVar = zzwzVar.zza;
            zzxvVar.zzt(zzwzVar.zzb);
            zzwy zzwyVar = zzwzVar.zzc;
            zzxvVar.zzn(zzwyVar);
            zzxvVar.zzp(zzwyVar);
        }
        hashMap.clear();
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public void zzu() throws IOException {
        Iterator it = this.zza.values().iterator();
        while (it.hasNext()) {
            ((zzwz) it.next()).zza.zzu();
        }
    }

    public abstract void zzv(Object obj, zzxv zzxvVar, zzbf zzbfVar);

    public final void zzw(final Object obj, zzxv zzxvVar) {
        HashMap hashMap = this.zza;
        zzgvz.zza(!hashMap.containsKey(obj));
        zzxu zzxuVar = new zzxu() { // from class: com.google.android.gms.internal.ads.zzwx
            @Override // com.google.android.gms.internal.ads.zzxu
            public final /* synthetic */ void zza(zzxv zzxvVar2, zzbf zzbfVar) {
                zzxa.this.zzv(obj, zzxvVar2, zzbfVar);
            }
        };
        zzwy zzwyVar = new zzwy(this, obj);
        hashMap.put(obj, new zzwz(zzxvVar, zzxuVar, zzwyVar));
        Handler handler = this.zzb;
        handler.getClass();
        zzxvVar.zzm(handler, zzwyVar);
        Handler handler2 = this.zzb;
        handler2.getClass();
        zzxvVar.zzo(handler2, zzwyVar);
        zzxvVar.zzq(zzxuVar, zzk(), zzl());
        if (zzj()) {
            return;
        }
        zzxvVar.zzs(zzxuVar);
    }

    public int zzx(Object obj, int i) {
        return 0;
    }

    public zzxt zzy(Object obj, zzxt zzxtVar) {
        throw null;
    }

    public long zzz(Object obj, long j, zzxt zzxtVar) {
        return j;
    }
}
