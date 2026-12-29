package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzalb {
    private final zzey zza = new zzey(8);
    private int zzb;

    private final long zzb(zzagp zzagpVar) throws IOException {
        int i;
        zzey zzeyVar = this.zza;
        int i2 = 0;
        zzagpVar.zzi(zzeyVar.zzi(), 0, 1);
        int i3 = zzeyVar.zzi()[0] & 255;
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        int i4 = 128;
        int i5 = 0;
        while (true) {
            i = i5 + 1;
            if ((i3 & i4) != 0) {
                break;
            }
            i4 >>= 1;
            i5 = i;
        }
        int i6 = i3 & (~i4);
        zzagpVar.zzi(zzeyVar.zzi(), 1, i5);
        while (i2 < i5) {
            i2++;
            i6 = (zzeyVar.zzi()[i2] & 255) + (i6 << 8);
        }
        this.zzb += i;
        return i6;
    }

    public final boolean zza(zzagp zzagpVar) throws IOException {
        long zzo = zzagpVar.zzo();
        long j = 1024;
        if (zzo != -1 && zzo <= 1024) {
            j = zzo;
        }
        zzey zzeyVar = this.zza;
        zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
        this.zzb = 4;
        for (long zzz = zzeyVar.zzz(); zzz != 440786851; zzz = ((zzz << 8) & (-256)) | (zzeyVar.zzi()[0] & 255)) {
            int i = (int) j;
            int i2 = this.zzb + 1;
            this.zzb = i2;
            if (i2 == i) {
                return false;
            }
            zzagpVar.zzi(zzeyVar.zzi(), 0, 1);
        }
        long zzb = zzb(zzagpVar);
        long j2 = this.zzb;
        if (zzb != Long.MIN_VALUE) {
            long j3 = j2 + zzb;
            if (zzo == -1 || j3 < zzo) {
                while (true) {
                    long j4 = this.zzb;
                    if (j4 < j3) {
                        if (zzb(zzagpVar) == Long.MIN_VALUE) {
                            return false;
                        }
                        long zzb2 = zzb(zzagpVar);
                        if (zzb2 < 0) {
                            return false;
                        }
                        if (zzb2 != 0) {
                            int i3 = (int) zzb2;
                            zzagpVar.zzk(i3);
                            this.zzb += i3;
                        }
                    } else if (j4 == j3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
