package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Optional;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzaxe {
    public final zzavz zza;
    public final zzaxa zzb;
    public final zzawx zzc;
    public final zzaws zzd;

    public zzaxe(zzavz zzavzVar, zzaxa zzaxaVar, zzaws zzawsVar) {
        int[] iArr = {343945053, 300943123, 276960570, 1098387973, 1376531620, 1545514151, 271059426, 857490000, 454333378};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        this.zza = zzavzVar;
        this.zzb = zzaxaVar;
        this.zzd = zzawsVar;
        this.zzc = new zzawx(MA2.m4671t((i2 & (~i)) | i3, (i & i4) | i5, i6, i7) ^ (i8 % 454333378));
    }

    public final Optional zza() {
        zzavt zzavtVar;
        try {
            ArrayDeque arrayDeque = this.zzc.zza;
            if (arrayDeque.isEmpty()) {
                throw new zzaww();
            }
            zzawu zzawuVar = (zzawu) arrayDeque.pop();
            long j = zzawuVar.zza;
            long j2 = zzawuVar.zzb;
            long j3 = zzawuVar.zzc;
            zzaxa zzaxaVar = this.zzb;
            if (zzaxaVar.zzb < j2) {
                return Optional.of(zzavt.zzG);
            }
            this.zzd.zza(j);
            if (j3 == 0) {
                while (zzaxaVar.zzb > j2) {
                    zzaxaVar.zzc();
                }
            }
            return Optional.empty();
        } catch (zzawq e) {
            e = e;
            throw new AssertionError(zzawl.zza("CEiv6BFfPnitUE+D"), e);
        } catch (zzawr e2) {
            e = e2;
            throw new AssertionError(zzawl.zza("CEiv6BFfPnitUE+D"), e);
        } catch (zzaww unused) {
            zzavtVar = zzavt.zzw;
            return Optional.of(zzavtVar);
        } catch (zzawy unused2) {
            zzavtVar = zzavt.zzG;
            return Optional.of(zzavtVar);
        }
    }
}
