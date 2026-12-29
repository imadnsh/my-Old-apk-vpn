package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final /* synthetic */ class zzbqj implements zzgvq {
    static final /* synthetic */ zzbqj zza = new zzbqj();

    private /* synthetic */ zzbqj() {
    }

    @Override // com.google.android.gms.internal.ads.zzgvq
    public final /* synthetic */ Object apply(Object obj) {
        Throwable th = (Throwable) obj;
        zzbqs zzbqsVar = zzbqr.zza;
        if (!((Boolean) zzblr.zzi.zze()).booleanValue()) {
            return "failure_click_attok";
        }
        com.google.android.gms.ads.internal.zzt.zzh().zzh(th, "prepareClickUrl.attestation1");
        return "failure_click_attok";
    }
}
