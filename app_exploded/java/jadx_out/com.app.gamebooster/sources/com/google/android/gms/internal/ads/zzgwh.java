package com.google.android.gms.internal.ads;

import com.vungle.ads.internal.protos.Sdk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzgwh extends zzgwm {
    public zzgwh(zzgwo zzgwoVar, CharSequence charSequence, int i) {
        super(zzgwoVar, charSequence);
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    public final int zzc(int i) {
        CharSequence charSequence = ((zzgwm) this).zzb;
        int i2 = i + Sdk.SDKError.Reason.VUNGLE_OIT_CREATION_ERROR_VALUE;
        if (i2 < charSequence.length()) {
            return i2;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    public final int zzd(int i) {
        return i;
    }
}
