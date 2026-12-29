.class public final Lcom/google/android/gms/internal/ads/zzgea;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final zza(Ljava/util/concurrent/ExecutorService;)Lcom/google/android/gms/internal/ads/zzgdy;
    .locals 1

    const-string v0, "executorService"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/google/android/gms/internal/ads/zzgdz;

    invoke-direct {v0, p0}, Lcom/google/android/gms/internal/ads/zzgdz;-><init>(Ljava/util/concurrent/ExecutorService;)V

    return-object v0
.end method
