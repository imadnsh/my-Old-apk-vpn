.class final Lcom/google/android/gms/internal/ads/zzhol;
.super Lcom/google/android/gms/internal/ads/zzhon;
.source "SourceFile"


# instance fields
.field final synthetic zza:Lcom/google/android/gms/internal/ads/zzhom;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/google/android/gms/internal/ads/zzhom;)V
    .locals 0

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/zzhol;->zza:Lcom/google/android/gms/internal/ads/zzhom;

    const/4 p2, 0x0

    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/ads/zzhon;-><init>(Ljava/lang/String;[B)V

    return-void
.end method


# virtual methods
.method public final zza(Lcom/google/android/gms/internal/ads/zzhgx;Lcom/google/android/gms/internal/ads/zzhhg;)Lcom/google/android/gms/internal/ads/zzhgc;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzhol;->zza:Lcom/google/android/gms/internal/ads/zzhom;

    invoke-interface {v0, p1, p2}, Lcom/google/android/gms/internal/ads/zzhom;->zza(Lcom/google/android/gms/internal/ads/zzhgx;Lcom/google/android/gms/internal/ads/zzhhg;)Lcom/google/android/gms/internal/ads/zzhgc;

    move-result-object p1

    return-object p1
.end method
