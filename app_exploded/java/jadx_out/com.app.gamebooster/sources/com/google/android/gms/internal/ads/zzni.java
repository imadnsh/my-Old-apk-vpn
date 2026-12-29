package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface zzni extends zznd {
    String zzV();

    default long zzW(long j, long j2) {
        if (zze() != 1) {
            return 10000L;
        }
        if (zzab() || zzac()) {
            return C1848C.MICROS_PER_SECOND;
        }
        return 10000L;
    }

    default boolean zzX(long j) {
        return false;
    }

    default void zzY(float f, float f2) throws zzjr {
    }

    default void zzZ() {
    }

    int zza();

    void zzaa(long j, long j2) throws zzjr;

    boolean zzab();

    boolean zzac();

    zznk zzb();

    void zzc(int i, zzqn zzqnVar, zzdp zzdpVar);

    void zzcU() throws zzjr;

    void zzcV(zzv[] zzvVarArr, zzzm zzzmVar, long j, long j2, zzxt zzxtVar) throws zzjr;

    zzzm zzcW();

    boolean zzcX();

    zzmj zzd();

    int zze();

    void zzf(zznl zznlVar, zzv[] zzvVarArr, zzzm zzzmVar, long j, boolean z, boolean z2, long j2, long j3, zzxt zzxtVar) throws zzjr;

    long zzk();

    void zzl();

    boolean zzm();

    void zzn() throws IOException;

    void zzo(zzbf zzbfVar);

    void zzp(long j, boolean z) throws zzjr;

    void zzq();

    void zzr();

    void zzs();

    default void zzt() {
    }
}
