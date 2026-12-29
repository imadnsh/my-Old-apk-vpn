package com.google.android.gms.internal.consent_sdk;

import p000.AbstractC9327Mm1;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzph extends zzpk {
    public zzph(byte[] bArr, int i, int i2) {
        super(bArr);
        zzpm.zzi(0, 47, bArr.length);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpk, com.google.android.gms.internal.consent_sdk.zzpm
    public final byte zza(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return ((zzpk) this).zza[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC9327Mm1.m4805l(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(GD0.m2526h(i, "Index > length: ", ", 47"));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpk, com.google.android.gms.internal.consent_sdk.zzpm
    public final byte zzb(int i) {
        return ((zzpk) this).zza[i];
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpk
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpk, com.google.android.gms.internal.consent_sdk.zzpm
    public final int zzd() {
        return 47;
    }
}
