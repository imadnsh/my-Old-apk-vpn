package com.google.android.gms.internal.ads;

import com.google.firebase.analytics.FirebaseAnalytics;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzgwf extends zzgwm {
    final /* synthetic */ zzgvn zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgwf(zzgwo zzgwoVar, CharSequence charSequence, zzgvn zzgvnVar) {
        super(zzgwoVar, charSequence);
        this.zza = zzgvnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    public final int zzc(int i) {
        CharSequence charSequence = ((zzgwm) this).zzb;
        int length = charSequence.length();
        zzgvz.zzm(i, length, FirebaseAnalytics.Param.INDEX);
        while (i < length) {
            if (this.zza.zzb(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    public final int zzd(int i) {
        return i + 1;
    }
}
