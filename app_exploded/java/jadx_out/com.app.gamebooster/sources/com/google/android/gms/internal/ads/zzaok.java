package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzaok implements zzaia {
    private final zzaia zza;
    private final zzaof zzb;
    private zzaoh zzg;
    private zzv zzh;
    private boolean zzi;
    private int zzd = 0;
    private int zze = 0;
    private byte[] zzf = zzfq.zzb;
    private final zzey zzc = new zzey();

    public zzaok(zzaia zzaiaVar, zzaof zzaofVar) {
        this.zza = zzaiaVar;
        this.zzb = zzaofVar;
    }

    private final void zzi(int i) {
        int length = this.zzf.length;
        int i2 = this.zze;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.zzd;
        int max = Math.max(i3 + i3, i + i3);
        byte[] bArr = this.zzf;
        byte[] bArr2 = max <= bArr.length ? bArr : new byte[max];
        System.arraycopy(bArr, this.zzd, bArr2, 0, i3);
        this.zzd = 0;
        this.zze = i3;
        this.zzf = bArr2;
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zzD(zzv zzvVar) {
        String str = zzvVar.zzp;
        str.getClass();
        zzgvz.zza(zzas.zzf(str) == 3);
        if (!zzvVar.equals(this.zzh)) {
            this.zzh = zzvVar;
            zzaof zzaofVar = this.zzb;
            this.zzg = zzaofVar.zza(zzvVar) ? zzaofVar.zzc(zzvVar) : null;
        }
        if (this.zzg == null) {
            this.zza.zzD(zzvVar);
            return;
        }
        zzaia zzaiaVar = this.zza;
        zzt zza = zzvVar.zza();
        zza.zzo(MimeTypes.APPLICATION_MEDIA3_CUES);
        zza.zzk(str);
        zza.zzt(Long.MAX_VALUE);
        zza.zzO(this.zzb.zzb(zzvVar));
        zzaiaVar.zzD(zza.zzQ());
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final int zzb(zzj zzjVar, int i, boolean z, int i2) throws IOException {
        if (this.zzg == null) {
            return this.zza.zzb(zzjVar, i, z, 0);
        }
        zzi(i);
        int zza = zzjVar.zza(this.zzf, this.zze, i);
        if (zza != -1) {
            this.zze += zza;
            return zza;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zzd(zzey zzeyVar, int i, int i2) {
        if (this.zzg == null) {
            this.zza.zzd(zzeyVar, i, i2);
            return;
        }
        zzi(i);
        zzeyVar.zzm(this.zzf, this.zze, i);
        this.zze += i;
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zze(final long j, final int i, int i2, int i3, zzahz zzahzVar) {
        if (this.zzg == null) {
            this.zza.zze(j, i, i2, i3, zzahzVar);
            return;
        }
        zzgvz.zzb(zzahzVar == null, "DRM on subtitles is not supported");
        int i4 = (this.zze - i3) - i2;
        try {
            this.zzg.zza(this.zzf, i4, i2, zzaog.zza(), new zzdu() { // from class: com.google.android.gms.internal.ads.zzaoj
                @Override // com.google.android.gms.internal.ads.zzdu
                public final /* synthetic */ void zza(Object obj) {
                    zzaok.this.zzg(j, i, (zzanz) obj);
                }
            });
        } catch (RuntimeException e) {
            if (!this.zzi) {
                throw e;
            }
            zzeh.zzd("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", e);
        }
        int i5 = i4 + i2;
        this.zzd = i5;
        if (i5 == this.zze) {
            this.zzd = 0;
            this.zze = 0;
        }
    }

    public final void zzf(boolean z) {
        this.zzi = true;
    }

    public final /* synthetic */ void zzg(long j, int i, zzanz zzanzVar) {
        this.zzh.getClass();
        zzgzb zzgzbVar = zzanzVar.zza;
        long j2 = zzanzVar.zzc;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(zzgzbVar.size());
        Iterator<E> it = zzgzbVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzcy) it.next()).zzb());
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j2);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        zzey zzeyVar = this.zzc;
        int length = marshall.length;
        zzeyVar.zzb(marshall, length);
        zzaia zzaiaVar = this.zza;
        zzaiaVar.zzc(zzeyVar, length);
        long j3 = zzanzVar.zzb;
        if (j3 == C1848C.TIME_UNSET) {
            zzgvz.zzh(this.zzh.zzu == Long.MAX_VALUE);
        } else {
            long j4 = this.zzh.zzu;
            j = j4 == Long.MAX_VALUE ? j + j3 : j3 + j4;
        }
        zzaiaVar.zze(j, i | 1, length, 0, null);
    }
}
