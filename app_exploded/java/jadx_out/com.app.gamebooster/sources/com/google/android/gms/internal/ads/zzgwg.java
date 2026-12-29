package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzgwg extends zzgwm {
    final /* synthetic */ zzgvo zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgwg(zzgwo zzgwoVar, CharSequence charSequence, zzgvo zzgvoVar) {
        super(zzgwoVar, charSequence);
        this.zza = zzgvoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    public final int zzc(int i) {
        Matcher matcher = ((zzgvr) this.zza).zza;
        if (matcher.find(i)) {
            return matcher.start();
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    public final int zzd(int i) {
        return ((zzgvr) this.zza).zza.end();
    }
}
