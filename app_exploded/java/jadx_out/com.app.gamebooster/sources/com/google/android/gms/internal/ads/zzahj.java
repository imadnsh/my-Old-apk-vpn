package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzahj {
    private final zzey zza = new zzey(10);

    private final boolean zzb(zzagp zzagpVar, int i) throws IOException {
        int i2;
        int i3 = 0;
        do {
            int i4 = i3 % 10;
            if (i4 == 0) {
                if (i3 != 0) {
                    zzey zzeyVar = this.zza;
                    System.arraycopy(zzeyVar.zzi(), 10, zzeyVar.zzi(), 0, 9);
                }
                i2 = 0;
            } else {
                i2 = i4;
            }
            int i5 = i3 != 0 ? 1 : 10;
            try {
                zzey zzeyVar2 = this.zza;
                int i6 = i4 + 10;
                zzagpVar.zzi(zzeyVar2.zzi(), i6 - i5, i5);
                zzeyVar2.zzh(i2);
                zzeyVar2.zzf(i6);
                if (zzeyVar2.zzq() != 4801587) {
                    if (zzahm.zza(zzeyVar2.zzr()) != -1) {
                        break;
                    }
                } else {
                    zzeyVar2.zzk(3);
                    if (zzakf.zza(zzeyVar2.zzs())) {
                        this.zza.zzh(i2);
                        return true;
                    }
                }
                if (i3 == 0) {
                    zzeyVar2.zzc(20);
                }
                i3++;
            } catch (EOFException unused) {
            }
        } while (i3 <= i);
        return false;
    }

    public final zzap zza(zzagp zzagpVar, zzakc zzakcVar, int i) throws IOException {
        zzap zzapVar = null;
        int i2 = 0;
        while (true) {
            if (!zzb(zzagpVar, i)) {
                break;
            }
            zzey zzeyVar = this.zza;
            int zzg = zzeyVar.zzg();
            zzeyVar.zzk(6);
            int zzG = zzeyVar.zzG();
            int i3 = zzG + 10;
            if (zzagpVar.zzo() != -1 && zzagpVar.zzm() + zzG > zzagpVar.zzo()) {
                long zzo = zzagpVar.zzo();
                StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 59 + String.valueOf(zzo).length());
                sb.append("Skipping ID3 tag with tagLength=");
                sb.append(i3);
                sb.append(" greater than input length=");
                sb.append(zzo);
                zzeh.zzc("Id3Peeker", sb.toString());
                break;
            }
            if (zzapVar == null) {
                byte[] bArr = new byte[i3];
                System.arraycopy(zzeyVar.zzi(), zzg, bArr, 0, 10);
                zzagpVar.zzi(bArr, 10, zzG);
                zzapVar = zzakf.zzb(bArr, i3, zzakcVar, new zzajq());
            } else {
                zzagpVar.zzk(zzG);
            }
            i2 += i3;
        }
        zzagpVar.zzl();
        zzagpVar.zzk(i2);
        return zzapVar;
    }
}
