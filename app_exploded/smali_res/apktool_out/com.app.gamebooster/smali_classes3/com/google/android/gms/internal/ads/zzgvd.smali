.class public final Lcom/google/android/gms/internal/ads/zzgvd;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field zza:Ljava/lang/Object;

.field zzb:I

.field final synthetic zzc:Lcom/google/android/gms/internal/ads/zzgvb;

.field final synthetic zzd:Lkotlin/jvm/functions/Function2;

.field private synthetic zze:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/zzgvb;Lkotlin/jvm/functions/Function2;LyF;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/zzgvd;->zzc:Lcom/google/android/gms/internal/ads/zzgvb;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/zzgvd;->zzd:Lkotlin/jvm/functions/Function2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, Lcom/google/android/gms/internal/ads/zzgvd;

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzgvd;->zzc:Lcom/google/android/gms/internal/ads/zzgvb;

    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zzgvd;->zzd:Lkotlin/jvm/functions/Function2;

    invoke-direct {v0, v1, v2, p2}, Lcom/google/android/gms/internal/ads/zzgvd;-><init>(Lcom/google/android/gms/internal/ads/zzgvb;Lkotlin/jvm/functions/Function2;LyF;)V

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzgvd;->zze:Ljava/lang/Object;

    return-object v0
.end method

.method public final bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/google/android/gms/internal/ads/zzgvd;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/internal/ads/zzgvd;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/ads/zzgvd;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/google/android/gms/internal/ads/zzgvd;->zzb:I

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    if-eq v1, v2, :cond_0

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzgvd;->zze:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzgvd;->zza:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/functions/Function2;

    iget-object v4, p0, Lcom/google/android/gms/internal/ads/zzgvd;->zze:Ljava/lang/Object;

    check-cast v4, Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object p1, v4

    goto :goto_0

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgvd;->zze:Ljava/lang/Object;

    check-cast p1, LSG;

    invoke-interface {p1}, LSG;->getCoroutineContext()LHG;

    move-result-object p1

    invoke-static {p1}, Luh0;->v(LHG;)V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgvd;->zzc:Lcom/google/android/gms/internal/ads/zzgvb;

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzgvd;->zzd:Lkotlin/jvm/functions/Function2;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzgvb;->zza()Lkotlinx/coroutines/sync/Mutex;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/zzgvd;->zze:Ljava/lang/Object;

    iput-object v1, p0, Lcom/google/android/gms/internal/ads/zzgvd;->zza:Ljava/lang/Object;

    iput v2, p0, Lcom/google/android/gms/internal/ads/zzgvd;->zzb:I

    invoke-static {p1, p0}, Lcom/google/android/gms/internal/ads/zzgve;->zzb(Lkotlinx/coroutines/sync/Mutex;LyF;)Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v0, :cond_2

    :goto_0
    :try_start_1
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/zzgvd;->zze:Ljava/lang/Object;

    iput-object v3, p0, Lcom/google/android/gms/internal/ads/zzgvd;->zza:Ljava/lang/Object;

    const/4 v4, 0x2

    iput v4, p0, Lcom/google/android/gms/internal/ads/zzgvd;->zzb:I

    invoke-static {v1, p0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eq v1, v0, :cond_2

    move-object v0, p1

    move-object p1, v1

    :goto_1
    invoke-static {v0, v3, v2, v3}, Lkotlinx/coroutines/sync/Mutex;->unlock$default(Lkotlinx/coroutines/sync/Mutex;Ljava/lang/Object;ILjava/lang/Object;)V

    return-object p1

    :catchall_1
    move-exception v0

    move-object v5, v0

    move-object v0, p1

    move-object p1, v5

    :goto_2
    invoke-static {v0, v3, v2, v3}, Lkotlinx/coroutines/sync/Mutex;->unlock$default(Lkotlinx/coroutines/sync/Mutex;Ljava/lang/Object;ILjava/lang/Object;)V

    throw p1

    :cond_2
    return-object v0
.end method
