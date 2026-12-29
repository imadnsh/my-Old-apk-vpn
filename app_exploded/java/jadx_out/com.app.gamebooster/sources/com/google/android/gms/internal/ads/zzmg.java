package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface zzmg {
    default void zza(zzqn zzqnVar) {
        throw new IllegalStateException("onPrepared not implemented");
    }

    default void zzb(zzmf zzmfVar, zzzx zzzxVar, zzabk[] zzabkVarArr) {
        throw new IllegalStateException("onTracksSelected not implemented");
    }

    default void zzc(zzqn zzqnVar) {
        throw new IllegalStateException("onStopped not implemented");
    }

    default void zzd(zzqn zzqnVar) {
        throw new IllegalStateException("onReleased not implemented");
    }

    zzabv zze(zzqn zzqnVar);

    default long zzf(zzqn zzqnVar) {
        throw new IllegalStateException("getBackBufferDurationUs not implemented");
    }

    default boolean zzg(zzqn zzqnVar) {
        throw new IllegalStateException("retainBackBufferFromKeyframe not implemented");
    }

    default boolean zzh(zzmf zzmfVar) {
        long j = zzmfVar.zzd;
        throw null;
    }

    default boolean zzi(zzmf zzmfVar) {
        zzbf zzbfVar = zzmfVar.zzb;
        throw null;
    }

    default boolean zzj(zzqn zzqnVar, zzbf zzbfVar, zzxt zzxtVar, long j) {
        zzeh.zzc("LoadControl", "shouldContinuePreloading needs to be implemented when playlist preloading is enabled");
        return false;
    }
}
