package com.google.android.gms.internal.play_billing;

import p000.AbstractC9327Mm1;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzec extends zzeg {
    private final int zzc;

    public zzec(byte[] bArr, int i, int i2) {
        super(bArr);
        zzei.zzh(0, i2, bArr.length);
        this.zzc = i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg, com.google.android.gms.internal.play_billing.zzei
    public final byte zza(int i) {
        int i2 = this.zzc;
        if (((i2 - (i + 1)) | i) >= 0) {
            return ((zzeg) this).zza[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC9327Mm1.m4805l(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(GD0.m2524f(i, "Index > length: ", i2, ", "));
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg, com.google.android.gms.internal.play_billing.zzei
    public final byte zzb(int i) {
        return ((zzeg) this).zza[i];
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg, com.google.android.gms.internal.play_billing.zzei
    public final int zzd() {
        return this.zzc;
    }
}
