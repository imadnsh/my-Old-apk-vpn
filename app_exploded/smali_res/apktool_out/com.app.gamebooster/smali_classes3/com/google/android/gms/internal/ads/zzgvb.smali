.class public final Lcom/google/android/gms/internal/ads/zzgvb;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final zza:Lkotlinx/coroutines/sync/Mutex;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lj41;

    invoke-direct {v0}, Lj41;-><init>()V

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/zzgvb;->zza:Lkotlinx/coroutines/sync/Mutex;

    return-void
.end method


# virtual methods
.method public final zza()Lkotlinx/coroutines/sync/Mutex;
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzgvb;->zza:Lkotlinx/coroutines/sync/Mutex;

    return-object v0
.end method
