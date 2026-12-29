package com.google.android.gms.internal.ads;

import java.util.Arrays;
import p000.AbstractC8323vk;
import p000.GD0;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzagc implements zzahr {
    public final int zza;
    public final int[] zzb;
    public final long[] zzc;
    public final long[] zzd;
    public final long[] zze;
    private final long zzf;

    public zzagc(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.zzb = iArr;
        this.zzc = jArr;
        this.zzd = jArr2;
        this.zze = jArr3;
        int length = iArr.length;
        this.zza = length;
        if (length <= 0) {
            this.zzf = 0L;
        } else {
            int i = length - 1;
            this.zzf = jArr2[i] + jArr3[i];
        }
    }

    public final String toString() {
        long[] jArr = this.zzd;
        long[] jArr2 = this.zze;
        long[] jArr3 = this.zzc;
        String arrays = Arrays.toString(this.zzb);
        String arrays2 = Arrays.toString(jArr3);
        String arrays3 = Arrays.toString(jArr2);
        String arrays4 = Arrays.toString(jArr);
        int i = this.zza;
        int length = String.valueOf(i).length();
        int length2 = String.valueOf(arrays).length();
        int length3 = String.valueOf(arrays2).length();
        StringBuilder sb = new StringBuilder(length + 26 + length2 + 10 + length3 + 9 + String.valueOf(arrays3).length() + 14 + String.valueOf(arrays4).length() + 1);
        MA2.m4664m(i, "ChunkIndex(length=", ", sizes=", arrays, sb);
        AbstractC8323vk.m35210u(sb, ", offsets=", arrays2, ", timeUs=", arrays3);
        return GD0.m2530l(", durationsUs=", arrays4, sb, ")");
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final long zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final boolean zzb() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final zzahp zzc(long j) {
        long[] jArr = this.zze;
        int zzo = zzfq.zzo(jArr, j, true, true);
        long j2 = jArr[zzo];
        long[] jArr2 = this.zzc;
        zzahs zzahsVar = new zzahs(j2, jArr2[zzo]);
        if (zzahsVar.zzb >= j || zzo == this.zza - 1) {
            return new zzahp(zzahsVar, zzahsVar);
        }
        int i = zzo + 1;
        return new zzahp(zzahsVar, new zzahs(jArr[i], jArr2[i]));
    }
}
