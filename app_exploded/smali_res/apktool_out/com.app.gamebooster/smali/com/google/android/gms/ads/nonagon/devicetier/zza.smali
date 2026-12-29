.class public final Lcom/google/android/gms/ads/nonagon/devicetier/zza;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/zzipf;


# instance fields
.field private final zza:Lcom/google/android/gms/internal/ads/zzipo;


# direct methods
.method private constructor <init>(Lcom/google/android/gms/internal/ads/zzipo;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/ads/nonagon/devicetier/zza;->zza:Lcom/google/android/gms/internal/ads/zzipo;

    return-void
.end method

.method public static zza(Lcom/google/android/gms/internal/ads/zzipo;)Lcom/google/android/gms/ads/nonagon/devicetier/zza;
    .locals 1

    new-instance v0, Lcom/google/android/gms/ads/nonagon/devicetier/zza;

    invoke-direct {v0, p0}, Lcom/google/android/gms/ads/nonagon/devicetier/zza;-><init>(Lcom/google/android/gms/internal/ads/zzipo;)V

    return-object v0
.end method


# virtual methods
.method public final bridge synthetic zzb()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/google/android/gms/ads/nonagon/devicetier/zza;->zza:Lcom/google/android/gms/internal/ads/zzipo;

    check-cast v0, Lcom/google/android/gms/internal/ads/zzcox;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzcox;->zza()Landroid/content/Context;

    move-result-object v0

    new-instance v1, Lcom/google/android/gms/ads/nonagon/devicetier/DeviceTierManager;

    invoke-direct {v1, v0}, Lcom/google/android/gms/ads/nonagon/devicetier/DeviceTierManager;-><init>(Landroid/content/Context;)V

    return-object v1
.end method
