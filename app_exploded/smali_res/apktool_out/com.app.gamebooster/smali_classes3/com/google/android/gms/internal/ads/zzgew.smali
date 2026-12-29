.class public final Lcom/google/android/gms/internal/ads/zzgew;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/zzgdn;


# instance fields
.field private final zza:LSG;

.field private final zzb:Lcom/google/android/gms/internal/ads/zzgvb;

.field private final zzc:Lkotlinx/coroutines/sync/Mutex;

.field private final zzd:Lkotlinx/coroutines/sync/Mutex;

.field private final zze:Lkotlinx/coroutines/sync/Mutex;

.field private zzf:Z

.field private zzg:Lcom/google/android/gms/internal/ads/zzgdl;

.field private zzh:Z

.field private final zzi:LTJ;

.field private final zzj:Lcom/google/android/gms/internal/ads/zzdyh;


# direct methods
.method public constructor <init>(LTJ;Lcom/google/android/gms/internal/ads/zzgdy;Lcom/google/android/gms/internal/ads/zzdyh;Lcom/google/android/gms/internal/ads/zzgdv;)V
    .locals 1

    const-string v0, "adQualityDataStore"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "coroutineScopeProvider"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dataPinger"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "clock"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzj:Lcom/google/android/gms/internal/ads/zzdyh;

    invoke-interface {p2}, Lcom/google/android/gms/internal/ads/zzgdy;->zza()LSG;

    move-result-object p2

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/zzgew;->zza:LSG;

    new-instance p2, Lcom/google/android/gms/internal/ads/zzgvb;

    invoke-direct {p2}, Lcom/google/android/gms/internal/ads/zzgvb;-><init>()V

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzb:Lcom/google/android/gms/internal/ads/zzgvb;

    new-instance p2, Lj41;

    invoke-direct {p2}, Lj41;-><init>()V

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzc:Lkotlinx/coroutines/sync/Mutex;

    new-instance p2, Lj41;

    invoke-direct {p2}, Lj41;-><init>()V

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzd:Lkotlinx/coroutines/sync/Mutex;

    new-instance p2, Lj41;

    invoke-direct {p2}, Lj41;-><init>()V

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/zzgew;->zze:Lkotlinx/coroutines/sync/Mutex;

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzi:LTJ;

    return-void
.end method

.method private final zzA(LyF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p1, Lcom/google/android/gms/internal/ads/zzgee;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/google/android/gms/internal/ads/zzgee;

    iget v1, v0, Lcom/google/android/gms/internal/ads/zzgee;->zzd:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/google/android/gms/internal/ads/zzgee;->zzd:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/google/android/gms/internal/ads/zzgee;

    invoke-direct {v0, p0, p1}, Lcom/google/android/gms/internal/ads/zzgee;-><init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/zzgee;->zzb:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/google/android/gms/internal/ads/zzgee;->zzd:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, Lcom/google/android/gms/internal/ads/zzgee;->zza:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/zzgee;->zza:Ljava/lang/Object;

    check-cast v2, Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object p1, v2

    goto :goto_1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zze:Lkotlinx/coroutines/sync/Mutex;

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzgee;->zza:Ljava/lang/Object;

    iput v4, v0, Lcom/google/android/gms/internal/ads/zzgee;->zzd:I

    check-cast p1, Lj41;

    invoke-virtual {p1, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v2

    if-eq v2, v1, :cond_4

    :goto_1
    :try_start_1
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzi:LTJ;

    new-instance v4, Lcom/google/android/gms/internal/ads/zzgef;

    invoke-direct {v4, v5}, Lcom/google/android/gms/internal/ads/zzgef;-><init>(LyF;)V

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzgee;->zza:Ljava/lang/Object;

    iput v3, v0, Lcom/google/android/gms/internal/ads/zzgee;->zzd:I

    invoke-interface {v2, v4, v0}, LTJ;->a(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eq v0, v1, :cond_4

    move-object v6, v0

    move-object v0, p1

    move-object p1, v6

    :goto_2
    :try_start_2
    check-cast p1, Lcom/google/android/gms/internal/ads/zzgdp;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    check-cast v0, Lj41;

    invoke-virtual {v0, v5}, Lj41;->g(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_1
    move-exception v0

    move-object v6, v0

    move-object v0, p1

    move-object p1, v6

    :goto_3
    check-cast v0, Lj41;

    invoke-virtual {v0, v5}, Lj41;->g(Ljava/lang/Object;)V

    throw p1

    :cond_4
    return-object v1
.end method

.method private final zzB(JLyF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p3, Lcom/google/android/gms/internal/ads/zzged;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lcom/google/android/gms/internal/ads/zzged;

    iget v1, v0, Lcom/google/android/gms/internal/ads/zzged;->zze:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/google/android/gms/internal/ads/zzged;->zze:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/google/android/gms/internal/ads/zzged;

    invoke-direct {v0, p0, p3}, Lcom/google/android/gms/internal/ads/zzged;-><init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V

    :goto_0
    iget-object p3, v0, Lcom/google/android/gms/internal/ads/zzged;->zzc:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/google/android/gms/internal/ads/zzged;->zze:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-wide p1, v0, Lcom/google/android/gms/internal/ads/zzged;->zza:J

    iget-object v0, v0, Lcom/google/android/gms/internal/ads/zzged;->zzb:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzc:Lkotlinx/coroutines/sync/Mutex;

    iput-object p3, v0, Lcom/google/android/gms/internal/ads/zzged;->zzb:Ljava/lang/Object;

    iput-wide p1, v0, Lcom/google/android/gms/internal/ads/zzged;->zza:J

    iput v3, v0, Lcom/google/android/gms/internal/ads/zzged;->zze:I

    check-cast p3, Lj41;

    invoke-virtual {p3, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v1, :cond_5

    move-object v0, p3

    :goto_1
    const/4 p3, 0x0

    :try_start_0
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v2, "adQualityDataBuilder"

    if-eqz v1, :cond_4

    :try_start_1
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/zzgdl;->zzi()J

    move-result-wide v3

    sub-long/2addr p1, v3

    iget-object v3, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/zzgdl;->zzg()J

    move-result-wide v2

    sub-long/2addr p1, v2

    invoke-virtual {v1, p1, p2}, Lcom/google/android/gms/internal/ads/zzgdl;->zzb(J)Lcom/google/android/gms/internal/ads/zzgdl;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    check-cast v0, Lj41;

    invoke-virtual {v0, p3}, Lj41;->g(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_3
    :try_start_2
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw p3

    :cond_4
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_2
    check-cast v0, Lj41;

    invoke-virtual {v0, p3}, Lj41;->g(Ljava/lang/Object;)V

    throw p1

    :cond_5
    return-object v1
.end method

.method private final zzC(LyF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p1, Lcom/google/android/gms/internal/ads/zzgei;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/google/android/gms/internal/ads/zzgei;

    iget v1, v0, Lcom/google/android/gms/internal/ads/zzgei;->zze:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/google/android/gms/internal/ads/zzgei;->zze:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/google/android/gms/internal/ads/zzgei;

    invoke-direct {v0, p0, p1}, Lcom/google/android/gms/internal/ads/zzgei;-><init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/zzgei;->zzc:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/google/android/gms/internal/ads/zzgei;->zze:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v2, :cond_4

    if-eq v2, v5, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, Lcom/google/android/gms/internal/ads/zzgei;->zza:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/zzgei;->zzb:Ljava/lang/Object;

    check-cast v2, Lkotlinx/coroutines/sync/Mutex;

    iget-object v4, v0, Lcom/google/android/gms/internal/ads/zzgei;->zza:Ljava/lang/Object;

    check-cast v4, Lcom/google/android/gms/internal/ads/zzgdm;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/zzgei;->zza:Ljava/lang/Object;

    check-cast v2, Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzc:Lkotlinx/coroutines/sync/Mutex;

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzgei;->zza:Ljava/lang/Object;

    iput v5, v0, Lcom/google/android/gms/internal/ads/zzgei;->zze:I

    move-object v2, p1

    check-cast v2, Lj41;

    invoke-virtual {v2, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v1, :cond_6

    :goto_1
    :try_start_1
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzigw;->zzbm()Lcom/google/android/gms/internal/ads/zzihc;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/internal/ads/zzgdm;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    check-cast v2, Lj41;

    invoke-virtual {v2, v6}, Lj41;->g(Ljava/lang/Object;)V

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zzgew;->zze:Lkotlinx/coroutines/sync/Mutex;

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzgei;->zza:Ljava/lang/Object;

    iput-object v2, v0, Lcom/google/android/gms/internal/ads/zzgei;->zzb:Ljava/lang/Object;

    iput v4, v0, Lcom/google/android/gms/internal/ads/zzgei;->zze:I

    check-cast v2, Lj41;

    invoke-virtual {v2, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v1, :cond_6

    move-object v4, p1

    :goto_2
    :try_start_2
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzi:LTJ;

    new-instance v5, Lcom/google/android/gms/internal/ads/zzgej;

    invoke-direct {v5, v4, v6}, Lcom/google/android/gms/internal/ads/zzgej;-><init>(Lcom/google/android/gms/internal/ads/zzgdm;LyF;)V

    iput-object v2, v0, Lcom/google/android/gms/internal/ads/zzgei;->zza:Ljava/lang/Object;

    iput-object v6, v0, Lcom/google/android/gms/internal/ads/zzgei;->zzb:Ljava/lang/Object;

    iput v3, v0, Lcom/google/android/gms/internal/ads/zzgei;->zze:I

    invoke-interface {p1, v5, v0}, LTJ;->a(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-eq p1, v1, :cond_6

    move-object v0, v2

    :goto_3
    :try_start_3
    check-cast p1, Lcom/google/android/gms/internal/ads/zzgdp;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    check-cast v0, Lj41;

    invoke-virtual {v0, v6}, Lj41;->g(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_1
    move-exception p1

    move-object v0, v2

    :goto_4
    check-cast v0, Lj41;

    invoke-virtual {v0, v6}, Lj41;->g(Ljava/lang/Object;)V

    throw p1

    :catchall_2
    move-exception p1

    goto :goto_5

    :cond_5
    :try_start_4
    const-string p1, "adQualityDataBuilder"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v6
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :goto_5
    check-cast v2, Lj41;

    invoke-virtual {v2, v6}, Lj41;->g(Ljava/lang/Object;)V

    throw p1

    :cond_6
    return-object v1
.end method

.method private static final zzD(Lcom/google/android/gms/internal/ads/zzgdm;)Z
    .locals 9

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzgdm;->zzk()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzgdm;->zzl()I

    move-result v1

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzgdm;->zzm()I

    move-result v2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-le v1, v2, :cond_1

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzgdm;->zzd()Z

    move-result v1

    if-nez v1, :cond_1

    move v1, v3

    goto :goto_1

    :cond_1
    move v1, v4

    :goto_1
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v5

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzgdm;->zzi()J

    move-result-wide v7

    sub-long/2addr v7, v5

    const-wide/16 v5, 0x1388

    cmp-long p0, v7, v5

    if-lez p0, :cond_2

    move p0, v3

    goto :goto_2

    :cond_2
    move p0, v4

    :goto_2
    if-nez v1, :cond_4

    if-eqz p0, :cond_3

    goto :goto_3

    :cond_3
    return v4

    :cond_4
    :goto_3
    return v3
.end method

.method public static final synthetic zzh(Lcom/google/android/gms/internal/ads/zzgew;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/ads/zzgew;->zzs(LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic zzi(Lcom/google/android/gms/internal/ads/zzgew;Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/ads/zzgew;->zzt(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic zzj(Lcom/google/android/gms/internal/ads/zzgew;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/ads/zzgew;->zzu(LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic zzk(Lcom/google/android/gms/internal/ads/zzgew;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/ads/zzgew;->zzv(LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic zzl(Lcom/google/android/gms/internal/ads/zzgew;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/ads/zzgew;->zzw(LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic zzm(Lcom/google/android/gms/internal/ads/zzgew;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/ads/zzgew;->zzx(LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic zzn(Lcom/google/android/gms/internal/ads/zzgew;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/ads/zzgew;->zzy(LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic zzo(Lcom/google/android/gms/internal/ads/zzgew;Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 0

    const/4 p1, 0x0

    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/ads/zzgew;->zzz(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic zzp(Lcom/google/android/gms/internal/ads/zzgew;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/ads/zzgew;->zzA(LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic zzq(Lcom/google/android/gms/internal/ads/zzgew;JLyF;)Ljava/lang/Object;
    .locals 0

    const-wide/16 p1, 0x0

    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/gms/internal/ads/zzgew;->zzB(JLyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic zzr(Lcom/google/android/gms/internal/ads/zzgew;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/ads/zzgew;->zzC(LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final zzs(LyF;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p1, Lcom/google/android/gms/internal/ads/zzger;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/google/android/gms/internal/ads/zzger;

    iget v1, v0, Lcom/google/android/gms/internal/ads/zzger;->zzd:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/google/android/gms/internal/ads/zzger;->zzd:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/google/android/gms/internal/ads/zzger;

    invoke-direct {v0, p0, p1}, Lcom/google/android/gms/internal/ads/zzger;-><init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/zzger;->zzb:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/google/android/gms/internal/ads/zzger;->zzd:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v2, :cond_4

    if-eq v2, v5, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/zzger;->zza:Ljava/lang/Object;

    check-cast v2, Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    :cond_3
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/zzger;->zza:Ljava/lang/Object;

    check-cast v2, Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zze:Lkotlinx/coroutines/sync/Mutex;

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzger;->zza:Ljava/lang/Object;

    iput v5, v0, Lcom/google/android/gms/internal/ads/zzger;->zzd:I

    check-cast p1, Lj41;

    invoke-virtual {p1, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v2

    if-eq v2, v1, :cond_a

    move-object v2, p1

    :goto_1
    :try_start_1
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzi:LTJ;

    invoke-interface {p1}, LTJ;->getData()Ly90;

    move-result-object p1

    iput-object v2, v0, Lcom/google/android/gms/internal/ads/zzger;->zza:Ljava/lang/Object;

    iput v4, v0, Lcom/google/android/gms/internal/ads/zzger;->zzd:I

    invoke-static {p1, v0}, LC90;->E(Ly90;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v1, :cond_a

    :goto_2
    check-cast p1, Lcom/google/android/gms/internal/ads/zzgdp;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    check-cast v2, Lj41;

    invoke-virtual {v2, v6}, Lj41;->g(Ljava/lang/Object;)V

    if-eqz p1, :cond_9

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzgdp;->zza()I

    move-result v2

    if-nez v2, :cond_5

    goto :goto_4

    :cond_5
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzgdp;->zzb()Ljava/util/Map;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/google/android/gms/internal/ads/zzgdm;

    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/zzihc;->zzbp()Lcom/google/android/gms/internal/ads/zzigw;

    move-result-object v4

    const-string v7, "toBuilder(...)"

    invoke-static {v4, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Lcom/google/android/gms/internal/ads/zzgdl;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    const-string v7, "<get-value>(...)"

    invoke-static {v2, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lcom/google/android/gms/internal/ads/zzgdm;

    invoke-static {v2}, Lcom/google/android/gms/internal/ads/zzgew;->zzD(Lcom/google/android/gms/internal/ads/zzgdm;)Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-virtual {v4, v5}, Lcom/google/android/gms/internal/ads/zzgdl;->zzf(Z)Lcom/google/android/gms/internal/ads/zzgdl;

    :cond_6
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzj:Lcom/google/android/gms/internal/ads/zzdyh;

    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/zzigw;->zzbm()Lcom/google/android/gms/internal/ads/zzihc;

    move-result-object v4

    const-string v7, "build(...)"

    invoke-static {v4, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Lcom/google/android/gms/internal/ads/zzgdm;

    invoke-virtual {v2, v4}, Lcom/google/android/gms/internal/ads/zzdyh;->zza(Lcom/google/android/gms/internal/ads/zzgdm;)Z

    goto :goto_3

    :cond_7
    iput-object v6, v0, Lcom/google/android/gms/internal/ads/zzger;->zza:Ljava/lang/Object;

    iput v3, v0, Lcom/google/android/gms/internal/ads/zzger;->zzd:I

    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/ads/zzgew;->zzA(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_8

    goto :goto_6

    :cond_8
    return-object p1

    :cond_9
    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_5
    check-cast v2, Lj41;

    invoke-virtual {v2, v6}, Lj41;->g(Ljava/lang/Object;)V

    throw p1

    :cond_a
    :goto_6
    return-object v1
.end method

.method private final zzt(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p2, Lcom/google/android/gms/internal/ads/zzgel;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/google/android/gms/internal/ads/zzgel;

    iget v1, v0, Lcom/google/android/gms/internal/ads/zzgel;->zze:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/google/android/gms/internal/ads/zzgel;->zze:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/google/android/gms/internal/ads/zzgel;

    invoke-direct {v0, p0, p2}, Lcom/google/android/gms/internal/ads/zzgel;-><init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/google/android/gms/internal/ads/zzgel;->zzc:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/google/android/gms/internal/ads/zzgel;->zze:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-wide v1, v0, Lcom/google/android/gms/internal/ads/zzgel;->zzb:J

    iget-object p1, v0, Lcom/google/android/gms/internal/ads/zzgel;->zza:Ljava/lang/Object;

    check-cast p1, Lkotlinx/coroutines/sync/Mutex;

    iget-object v0, v0, Lcom/google/android/gms/internal/ads/zzgel;->zzf:Ljava/lang/String;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzc:Lkotlinx/coroutines/sync/Mutex;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzgel;->zzf:Ljava/lang/String;

    iput-object p2, v0, Lcom/google/android/gms/internal/ads/zzgel;->zza:Ljava/lang/Object;

    iput-wide v4, v0, Lcom/google/android/gms/internal/ads/zzgel;->zzb:J

    iput v3, v0, Lcom/google/android/gms/internal/ads/zzgel;->zze:I

    check-cast p2, Lj41;

    invoke-virtual {p2, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v1, :cond_4

    move-object v0, p1

    move-object p1, p2

    move-wide v1, v4

    :goto_1
    const/4 p2, 0x0

    :try_start_0
    iget-boolean v4, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzf:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object v5, LTi2;->a:LTi2;

    if-eqz v4, :cond_3

    :goto_2
    check-cast p1, Lj41;

    invoke-virtual {p1, p2}, Lj41;->g(Ljava/lang/Object;)V

    return-object v5

    :cond_3
    :try_start_1
    iput-boolean v3, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzf:Z

    invoke-static {}, Lcom/google/android/gms/internal/ads/zzgdm;->zzp()Lcom/google/android/gms/internal/ads/zzgdm;

    move-result-object v3

    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/zzihc;->zzbp()Lcom/google/android/gms/internal/ads/zzigw;

    move-result-object v3

    const-string v4, "toBuilder(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Lcom/google/android/gms/internal/ads/zzgdl;

    iput-object v3, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    invoke-virtual {v3, v0}, Lcom/google/android/gms/internal/ads/zzgdl;->zza(Ljava/lang/String;)Lcom/google/android/gms/internal/ads/zzgdl;

    invoke-virtual {v3, v1, v2}, Lcom/google/android/gms/internal/ads/zzgdl;->zzj(J)Lcom/google/android/gms/internal/ads/zzgdl;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    check-cast p1, Lj41;

    invoke-virtual {p1, p2}, Lj41;->g(Ljava/lang/Object;)V

    throw v0

    :cond_4
    return-object v1
.end method

.method private final zzu(LyF;)Ljava/lang/Object;
    .locals 10

    instance-of v0, p1, Lcom/google/android/gms/internal/ads/zzgeh;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/google/android/gms/internal/ads/zzgeh;

    iget v1, v0, Lcom/google/android/gms/internal/ads/zzgeh;->zze:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/google/android/gms/internal/ads/zzgeh;->zze:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/google/android/gms/internal/ads/zzgeh;

    invoke-direct {v0, p0, p1}, Lcom/google/android/gms/internal/ads/zzgeh;-><init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/zzgeh;->zzc:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/google/android/gms/internal/ads/zzgeh;->zze:I

    const/4 v3, 0x4

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v2, :cond_5

    if-eq v2, v6, :cond_4

    if-eq v2, v5, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_3
    iget-wide v5, v0, Lcom/google/android/gms/internal/ads/zzgeh;->zzb:J

    iget-object v2, v0, Lcom/google/android/gms/internal/ads/zzgeh;->zza:Ljava/lang/Object;

    check-cast v2, Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/zzgeh;->zza:Ljava/lang/Object;

    check-cast v2, Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_5
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzd:Lkotlinx/coroutines/sync/Mutex;

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzgeh;->zza:Ljava/lang/Object;

    iput v6, v0, Lcom/google/android/gms/internal/ads/zzgeh;->zze:I

    move-object v2, p1

    check-cast v2, Lj41;

    invoke-virtual {v2, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v1, :cond_a

    :goto_1
    :try_start_0
    iget-boolean p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzh:Z

    if-eqz p1, :cond_6

    sget-object p1, LTi2;->a:LTi2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v2, Lj41;

    invoke-virtual {v2, v7}, Lj41;->g(Ljava/lang/Object;)V

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_5

    :cond_6
    :try_start_1
    iput-boolean v6, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzh:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    check-cast v2, Lj41;

    invoke-virtual {v2, v7}, Lj41;->g(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzc:Lkotlinx/coroutines/sync/Mutex;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzgeh;->zza:Ljava/lang/Object;

    iput-wide v8, v0, Lcom/google/android/gms/internal/ads/zzgeh;->zzb:J

    iput v5, v0, Lcom/google/android/gms/internal/ads/zzgeh;->zze:I

    move-object v2, p1

    check-cast v2, Lj41;

    invoke-virtual {v2, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v1, :cond_a

    move-wide v5, v8

    :goto_2
    :try_start_2
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    if-eqz p1, :cond_9

    invoke-virtual {p1, v5, v6}, Lcom/google/android/gms/internal/ads/zzgdl;->zzo(J)Lcom/google/android/gms/internal/ads/zzgdl;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    check-cast v2, Lj41;

    invoke-virtual {v2, v7}, Lj41;->g(Ljava/lang/Object;)V

    iput-object v7, v0, Lcom/google/android/gms/internal/ads/zzgeh;->zza:Ljava/lang/Object;

    iput v4, v0, Lcom/google/android/gms/internal/ads/zzgeh;->zze:I

    invoke-direct {p0, v5, v6, v0}, Lcom/google/android/gms/internal/ads/zzgew;->zzB(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    goto :goto_6

    :cond_7
    :goto_3
    iput v3, v0, Lcom/google/android/gms/internal/ads/zzgeh;->zze:I

    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/ads/zzgew;->zzC(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_8

    goto :goto_6

    :cond_8
    return-object p1

    :catchall_1
    move-exception p1

    goto :goto_4

    :cond_9
    :try_start_3
    const-string p1, "adQualityDataBuilder"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v7
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_4
    check-cast v2, Lj41;

    invoke-virtual {v2, v7}, Lj41;->g(Ljava/lang/Object;)V

    throw p1

    :goto_5
    check-cast v2, Lj41;

    invoke-virtual {v2, v7}, Lj41;->g(Ljava/lang/Object;)V

    throw p1

    :cond_a
    :goto_6
    return-object v1
.end method

.method private final zzv(LyF;)Ljava/lang/Object;
    .locals 12

    instance-of v0, p1, Lcom/google/android/gms/internal/ads/zzgev;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/google/android/gms/internal/ads/zzgev;

    iget v1, v0, Lcom/google/android/gms/internal/ads/zzgev;->zze:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/google/android/gms/internal/ads/zzgev;->zze:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/google/android/gms/internal/ads/zzgev;

    invoke-direct {v0, p0, p1}, Lcom/google/android/gms/internal/ads/zzgev;-><init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/zzgev;->zzc:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/google/android/gms/internal/ads/zzgev;->zze:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x2

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    iget-wide v1, v0, Lcom/google/android/gms/internal/ads/zzgev;->zzb:J

    iget-object v0, v0, Lcom/google/android/gms/internal/ads/zzgev;->zza:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/zzgev;->zza:Ljava/lang/Object;

    check-cast v2, Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzd:Lkotlinx/coroutines/sync/Mutex;

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzgev;->zza:Ljava/lang/Object;

    iput v5, v0, Lcom/google/android/gms/internal/ads/zzgev;->zze:I

    move-object v2, p1

    check-cast v2, Lj41;

    invoke-virtual {v2, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v1, :cond_f

    :goto_1
    :try_start_0
    iget-boolean p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzh:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-nez p1, :cond_4

    check-cast v2, Lj41;

    invoke-virtual {v2, v6}, Lj41;->g(Ljava/lang/Object;)V

    return-object v3

    :cond_4
    const/4 p1, 0x0

    :try_start_1
    iput-boolean p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzh:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    check-cast v2, Lj41;

    invoke-virtual {v2, v6}, Lj41;->g(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzc:Lkotlinx/coroutines/sync/Mutex;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzgev;->zza:Ljava/lang/Object;

    iput-wide v7, v0, Lcom/google/android/gms/internal/ads/zzgev;->zzb:J

    iput v4, v0, Lcom/google/android/gms/internal/ads/zzgev;->zze:I

    check-cast p1, Lj41;

    invoke-virtual {p1, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v1, :cond_f

    move-object v0, p1

    move-wide v1, v7

    :goto_2
    :try_start_2
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const-string v4, "adQualityDataBuilder"

    if-eqz p1, :cond_e

    :try_start_3
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzgdl;->zzr()I

    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    const-string v7, "last(...)"

    if-lez p1, :cond_8

    :try_start_4
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    if-eqz p1, :cond_7

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzgdl;->zzq()Ljava/util/List;

    move-result-object p1

    const-string v8, "getAdClickTimestampsMsList(...)"

    invoke-static {p1, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v8

    sub-long v8, v1, v8

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    if-eqz p1, :cond_6

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzgdl;->zzt()Lcom/google/android/gms/internal/ads/zzgdl;

    const-wide/16 v10, 0x1388

    cmp-long p1, v8, v10

    if-gez p1, :cond_8

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzgdl;->zzc()I

    move-result v8

    add-int/2addr v8, v5

    invoke-virtual {p1, v8}, Lcom/google/android/gms/internal/ads/zzgdl;->zzd(I)Lcom/google/android/gms/internal/ads/zzgdl;

    goto :goto_3

    :catchall_0
    move-exception p1

    goto :goto_5

    :cond_5
    invoke-static {v4}, Lbz0;->d0(Ljava/lang/String;)V

    throw v6

    :cond_6
    invoke-static {v4}, Lbz0;->d0(Ljava/lang/String;)V

    throw v6

    :cond_7
    invoke-static {v4}, Lbz0;->d0(Ljava/lang/String;)V

    throw v6

    :cond_8
    :goto_3
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    if-eqz p1, :cond_d

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzgdl;->zzn()I

    move-result p1

    if-lez p1, :cond_b

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    if-eqz p1, :cond_a

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzgdl;->zzm()Ljava/util/List;

    move-result-object p1

    const-string v5, "getAppBackgroundTimestampsMsList(...)"

    invoke-static {p1, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v7

    sub-long v7, v1, v7

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    if-eqz p1, :cond_9

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzgdl;->zzg()J

    move-result-wide v9

    add-long/2addr v9, v7

    invoke-virtual {p1, v9, v10}, Lcom/google/android/gms/internal/ads/zzgdl;->zzh(J)Lcom/google/android/gms/internal/ads/zzgdl;

    goto :goto_4

    :cond_9
    invoke-static {v4}, Lbz0;->d0(Ljava/lang/String;)V

    throw v6

    :cond_a
    invoke-static {v4}, Lbz0;->d0(Ljava/lang/String;)V

    throw v6

    :cond_b
    :goto_4
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    if-eqz p1, :cond_c

    invoke-virtual {p1, v1, v2}, Lcom/google/android/gms/internal/ads/zzgdl;->zzp(J)Lcom/google/android/gms/internal/ads/zzgdl;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    check-cast v0, Lj41;

    invoke-virtual {v0, v6}, Lj41;->g(Ljava/lang/Object;)V

    return-object v3

    :cond_c
    :try_start_5
    invoke-static {v4}, Lbz0;->d0(Ljava/lang/String;)V

    throw v6

    :cond_d
    invoke-static {v4}, Lbz0;->d0(Ljava/lang/String;)V

    throw v6

    :cond_e
    invoke-static {v4}, Lbz0;->d0(Ljava/lang/String;)V

    throw v6
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_5
    check-cast v0, Lj41;

    invoke-virtual {v0, v6}, Lj41;->g(Ljava/lang/Object;)V

    throw p1

    :catchall_1
    move-exception p1

    check-cast v2, Lj41;

    invoke-virtual {v2, v6}, Lj41;->g(Ljava/lang/Object;)V

    throw p1

    :cond_f
    return-object v1
.end method

.method private final zzw(LyF;)Ljava/lang/Object;
    .locals 14

    instance-of v0, p1, Lcom/google/android/gms/internal/ads/zzgep;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/google/android/gms/internal/ads/zzgep;

    iget v1, v0, Lcom/google/android/gms/internal/ads/zzgep;->zze:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/google/android/gms/internal/ads/zzgep;->zze:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/google/android/gms/internal/ads/zzgep;

    invoke-direct {v0, p0, p1}, Lcom/google/android/gms/internal/ads/zzgep;-><init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/zzgep;->zzc:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/google/android/gms/internal/ads/zzgep;->zze:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x4

    const/4 v5, 0x3

    const/4 v6, 0x2

    const/4 v7, 0x1

    const/4 v8, 0x0

    if-eqz v2, :cond_5

    if-eq v2, v7, :cond_4

    if-eq v2, v6, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/zzgep;->zza:Ljava/lang/Object;

    check-cast v2, Lcom/google/android/gms/internal/ads/zzgdm;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_3
    iget-wide v6, v0, Lcom/google/android/gms/internal/ads/zzgep;->zzb:J

    iget-object v2, v0, Lcom/google/android/gms/internal/ads/zzgep;->zza:Ljava/lang/Object;

    check-cast v2, Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/zzgep;->zza:Ljava/lang/Object;

    check-cast v2, Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_5
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzc:Lkotlinx/coroutines/sync/Mutex;

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzgep;->zza:Ljava/lang/Object;

    iput v7, v0, Lcom/google/android/gms/internal/ads/zzgep;->zze:I

    move-object v2, p1

    check-cast v2, Lj41;

    invoke-virtual {v2, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v1, :cond_d

    :goto_1
    :try_start_0
    iget-boolean p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzf:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-nez p1, :cond_6

    check-cast v2, Lj41;

    invoke-virtual {v2, v8}, Lj41;->g(Ljava/lang/Object;)V

    return-object v3

    :cond_6
    const/4 p1, 0x0

    :try_start_1
    iput-boolean p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzf:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    check-cast v2, Lj41;

    invoke-virtual {v2, v8}, Lj41;->g(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzc:Lkotlinx/coroutines/sync/Mutex;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzgep;->zza:Ljava/lang/Object;

    iput-wide v9, v0, Lcom/google/android/gms/internal/ads/zzgep;->zzb:J

    iput v6, v0, Lcom/google/android/gms/internal/ads/zzgep;->zze:I

    move-object v2, p1

    check-cast v2, Lj41;

    invoke-virtual {v2, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v1, :cond_d

    move-wide v6, v9

    :goto_2
    :try_start_2
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const-string v9, "adQualityDataBuilder"

    if-eqz p1, :cond_c

    :try_start_3
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzgdl;->zzi()J

    move-result-wide v10

    sub-long v10, v6, v10

    iget-object v12, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    if-eqz v12, :cond_b

    invoke-virtual {v12}, Lcom/google/android/gms/internal/ads/zzgdl;->zzg()J

    move-result-wide v12

    sub-long/2addr v10, v12

    invoke-virtual {p1, v10, v11}, Lcom/google/android/gms/internal/ads/zzgdl;->zzb(J)Lcom/google/android/gms/internal/ads/zzgdl;

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    if-eqz p1, :cond_a

    invoke-virtual {p1, v6, v7}, Lcom/google/android/gms/internal/ads/zzgdl;->zzl(J)Lcom/google/android/gms/internal/ads/zzgdl;

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    if-eqz p1, :cond_9

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzigw;->zzbm()Lcom/google/android/gms/internal/ads/zzihc;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/internal/ads/zzgdm;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    check-cast v2, Lj41;

    invoke-virtual {v2, v8}, Lj41;->g(Ljava/lang/Object;)V

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzgep;->zza:Ljava/lang/Object;

    iput v5, v0, Lcom/google/android/gms/internal/ads/zzgep;->zze:I

    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/ads/zzgew;->zzC(LyF;)Ljava/lang/Object;

    move-result-object v2

    if-eq v2, v1, :cond_d

    move-object v2, p1

    :goto_3
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzj:Lcom/google/android/gms/internal/ads/zzdyh;

    invoke-virtual {p1, v2}, Lcom/google/android/gms/internal/ads/zzdyh;->zza(Lcom/google/android/gms/internal/ads/zzgdm;)Z

    move-result p1

    if-eqz p1, :cond_8

    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/zzgdm;->zza()Ljava/lang/String;

    move-result-object p1

    const-string v2, "getGwsQueryId(...)"

    invoke-static {p1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v8, v0, Lcom/google/android/gms/internal/ads/zzgep;->zza:Ljava/lang/Object;

    iput v4, v0, Lcom/google/android/gms/internal/ads/zzgep;->zze:I

    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/ads/zzgew;->zzz(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    goto :goto_5

    :cond_7
    return-object p1

    :cond_8
    return-object v3

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_9
    :try_start_4
    invoke-static {v9}, Lbz0;->d0(Ljava/lang/String;)V

    throw v8

    :cond_a
    invoke-static {v9}, Lbz0;->d0(Ljava/lang/String;)V

    throw v8

    :cond_b
    invoke-static {v9}, Lbz0;->d0(Ljava/lang/String;)V

    throw v8

    :cond_c
    invoke-static {v9}, Lbz0;->d0(Ljava/lang/String;)V

    throw v8
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_4
    check-cast v2, Lj41;

    invoke-virtual {v2, v8}, Lj41;->g(Ljava/lang/Object;)V

    throw p1

    :catchall_1
    move-exception p1

    check-cast v2, Lj41;

    invoke-virtual {v2, v8}, Lj41;->g(Ljava/lang/Object;)V

    throw p1

    :cond_d
    :goto_5
    return-object v1
.end method

.method private final zzx(LyF;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    instance-of v2, v0, Lcom/google/android/gms/internal/ads/zzget;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, Lcom/google/android/gms/internal/ads/zzget;

    iget v3, v2, Lcom/google/android/gms/internal/ads/zzget;->zze:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/google/android/gms/internal/ads/zzget;->zze:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/google/android/gms/internal/ads/zzget;

    invoke-direct {v2, v1, v0}, Lcom/google/android/gms/internal/ads/zzget;-><init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V

    :goto_0
    iget-object v0, v2, Lcom/google/android/gms/internal/ads/zzget;->zzc:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, Lcom/google/android/gms/internal/ads/zzget;->zze:I

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x4

    const/4 v7, 0x3

    const/4 v8, 0x2

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-eqz v4, :cond_5

    if-eq v4, v9, :cond_4

    if-eq v4, v8, :cond_3

    if-eq v4, v7, :cond_2

    if-ne v4, v6, :cond_1

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v4, v2, Lcom/google/android/gms/internal/ads/zzget;->zza:Ljava/lang/Object;

    check-cast v4, Lcom/google/android/gms/internal/ads/zzgdm;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_3
    iget-wide v11, v2, Lcom/google/android/gms/internal/ads/zzget;->zzb:J

    iget-object v4, v2, Lcom/google/android/gms/internal/ads/zzget;->zza:Ljava/lang/Object;

    check-cast v4, Lkotlinx/coroutines/sync/Mutex;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    iget-object v4, v2, Lcom/google/android/gms/internal/ads/zzget;->zza:Ljava/lang/Object;

    check-cast v4, Lkotlinx/coroutines/sync/Mutex;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_5
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v0, v1, Lcom/google/android/gms/internal/ads/zzgew;->zzc:Lkotlinx/coroutines/sync/Mutex;

    iput-object v0, v2, Lcom/google/android/gms/internal/ads/zzget;->zza:Ljava/lang/Object;

    iput v9, v2, Lcom/google/android/gms/internal/ads/zzget;->zze:I

    move-object v4, v0

    check-cast v4, Lj41;

    invoke-virtual {v4, v2}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v3, :cond_e

    :goto_1
    :try_start_0
    iget-boolean v0, v1, Lcom/google/android/gms/internal/ads/zzgew;->zzf:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-nez v0, :cond_6

    check-cast v4, Lj41;

    invoke-virtual {v4, v10}, Lj41;->g(Ljava/lang/Object;)V

    return-object v5

    :cond_6
    const/4 v0, 0x0

    :try_start_1
    iput-boolean v0, v1, Lcom/google/android/gms/internal/ads/zzgew;->zzf:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    check-cast v4, Lj41;

    invoke-virtual {v4, v10}, Lj41;->g(Ljava/lang/Object;)V

    iget-object v0, v1, Lcom/google/android/gms/internal/ads/zzgew;->zzc:Lkotlinx/coroutines/sync/Mutex;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    iput-object v0, v2, Lcom/google/android/gms/internal/ads/zzget;->zza:Ljava/lang/Object;

    iput-wide v11, v2, Lcom/google/android/gms/internal/ads/zzget;->zzb:J

    iput v8, v2, Lcom/google/android/gms/internal/ads/zzget;->zze:I

    move-object v4, v0

    check-cast v4, Lj41;

    invoke-virtual {v4, v2}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v3, :cond_e

    :goto_2
    :try_start_2
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const-string v8, "adQualityDataBuilder"

    if-eqz v0, :cond_d

    :try_start_3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzgdl;->zzi()J

    move-result-wide v13

    sub-long v13, v11, v13

    iget-object v15, v1, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    if-eqz v15, :cond_c

    invoke-virtual {v15}, Lcom/google/android/gms/internal/ads/zzgdl;->zzg()J

    move-result-wide v15

    sub-long/2addr v13, v15

    invoke-virtual {v0, v13, v14}, Lcom/google/android/gms/internal/ads/zzgdl;->zzb(J)Lcom/google/android/gms/internal/ads/zzgdl;

    iget-object v0, v1, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    if-eqz v0, :cond_b

    invoke-virtual {v0, v11, v12}, Lcom/google/android/gms/internal/ads/zzgdl;->zzk(J)Lcom/google/android/gms/internal/ads/zzgdl;

    iget-object v0, v1, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    if-eqz v0, :cond_a

    invoke-virtual {v0, v9}, Lcom/google/android/gms/internal/ads/zzgdl;->zze(Z)Lcom/google/android/gms/internal/ads/zzgdl;

    iget-object v0, v1, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzigw;->zzbm()Lcom/google/android/gms/internal/ads/zzihc;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/ads/zzgdm;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    check-cast v4, Lj41;

    invoke-virtual {v4, v10}, Lj41;->g(Ljava/lang/Object;)V

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object v0, v2, Lcom/google/android/gms/internal/ads/zzget;->zza:Ljava/lang/Object;

    iput v7, v2, Lcom/google/android/gms/internal/ads/zzget;->zze:I

    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/zzgew;->zzC(LyF;)Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v3, :cond_e

    move-object v4, v0

    :goto_3
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/zzgew;->zzj:Lcom/google/android/gms/internal/ads/zzdyh;

    invoke-virtual {v0, v4}, Lcom/google/android/gms/internal/ads/zzdyh;->zza(Lcom/google/android/gms/internal/ads/zzgdm;)Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/zzgdm;->zza()Ljava/lang/String;

    move-result-object v0

    const-string v4, "getGwsQueryId(...)"

    invoke-static {v0, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v10, v2, Lcom/google/android/gms/internal/ads/zzget;->zza:Ljava/lang/Object;

    iput v6, v2, Lcom/google/android/gms/internal/ads/zzget;->zze:I

    invoke-direct {v1, v0, v2}, Lcom/google/android/gms/internal/ads/zzgew;->zzz(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_7

    goto :goto_5

    :cond_7
    return-object v0

    :cond_8
    return-object v5

    :catchall_0
    move-exception v0

    goto :goto_4

    :cond_9
    :try_start_4
    invoke-static {v8}, Lbz0;->d0(Ljava/lang/String;)V

    throw v10

    :cond_a
    invoke-static {v8}, Lbz0;->d0(Ljava/lang/String;)V

    throw v10

    :cond_b
    invoke-static {v8}, Lbz0;->d0(Ljava/lang/String;)V

    throw v10

    :cond_c
    invoke-static {v8}, Lbz0;->d0(Ljava/lang/String;)V

    throw v10

    :cond_d
    invoke-static {v8}, Lbz0;->d0(Ljava/lang/String;)V

    throw v10
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_4
    check-cast v4, Lj41;

    invoke-virtual {v4, v10}, Lj41;->g(Ljava/lang/Object;)V

    throw v0

    :catchall_1
    move-exception v0

    check-cast v4, Lj41;

    invoke-virtual {v4, v10}, Lj41;->g(Ljava/lang/Object;)V

    throw v0

    :cond_e
    :goto_5
    return-object v3
.end method

.method private final zzy(LyF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p1, Lcom/google/android/gms/internal/ads/zzgen;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/google/android/gms/internal/ads/zzgen;

    iget v1, v0, Lcom/google/android/gms/internal/ads/zzgen;->zze:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/google/android/gms/internal/ads/zzgen;->zze:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/google/android/gms/internal/ads/zzgen;

    invoke-direct {v0, p0, p1}, Lcom/google/android/gms/internal/ads/zzgen;-><init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/zzgen;->zzc:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/google/android/gms/internal/ads/zzgen;->zze:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-wide v1, v0, Lcom/google/android/gms/internal/ads/zzgen;->zza:J

    iget-object v0, v0, Lcom/google/android/gms/internal/ads/zzgen;->zzb:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzc:Lkotlinx/coroutines/sync/Mutex;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzgen;->zzb:Ljava/lang/Object;

    iput-wide v4, v0, Lcom/google/android/gms/internal/ads/zzgen;->zza:J

    iput v3, v0, Lcom/google/android/gms/internal/ads/zzgen;->zze:I

    check-cast p1, Lj41;

    invoke-virtual {p1, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v1, :cond_4

    move-object v0, p1

    move-wide v1, v4

    :goto_1
    const/4 p1, 0x0

    :try_start_0
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzg:Lcom/google/android/gms/internal/ads/zzgdl;

    if-eqz v3, :cond_3

    invoke-virtual {v3, v1, v2}, Lcom/google/android/gms/internal/ads/zzgdl;->zzs(J)Lcom/google/android/gms/internal/ads/zzgdl;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v0, Lj41;

    invoke-virtual {v0, p1}, Lj41;->g(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_0
    move-exception v1

    goto :goto_2

    :cond_3
    :try_start_1
    const-string v1, "adQualityDataBuilder"

    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_2
    check-cast v0, Lj41;

    invoke-virtual {v0, p1}, Lj41;->g(Ljava/lang/Object;)V

    throw v1

    :cond_4
    return-object v1
.end method

.method private final zzz(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p2, Lcom/google/android/gms/internal/ads/zzgeb;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/google/android/gms/internal/ads/zzgeb;

    iget v1, v0, Lcom/google/android/gms/internal/ads/zzgeb;->zze:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/google/android/gms/internal/ads/zzgeb;->zze:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/google/android/gms/internal/ads/zzgeb;

    invoke-direct {v0, p0, p2}, Lcom/google/android/gms/internal/ads/zzgeb;-><init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/google/android/gms/internal/ads/zzgeb;->zzc:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/google/android/gms/internal/ads/zzgeb;->zze:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/google/android/gms/internal/ads/zzgeb;->zza:Ljava/lang/Object;

    check-cast p1, Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p2

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/zzgeb;->zzb:Ljava/lang/Object;

    check-cast p1, Lkotlinx/coroutines/sync/Mutex;

    iget-object v2, v0, Lcom/google/android/gms/internal/ads/zzgeb;->zza:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    move-object p2, p1

    move-object p1, v2

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzgew;->zze:Lkotlinx/coroutines/sync/Mutex;

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzgeb;->zza:Ljava/lang/Object;

    iput-object p2, v0, Lcom/google/android/gms/internal/ads/zzgeb;->zzb:Ljava/lang/Object;

    iput v4, v0, Lcom/google/android/gms/internal/ads/zzgeb;->zze:I

    check-cast p2, Lj41;

    invoke-virtual {p2, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v2

    if-eq v2, v1, :cond_4

    :goto_1
    :try_start_1
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzi:LTJ;

    new-instance v4, Lcom/google/android/gms/internal/ads/zzgec;

    invoke-direct {v4, p1, v5}, Lcom/google/android/gms/internal/ads/zzgec;-><init>(Ljava/lang/String;LyF;)V

    iput-object p2, v0, Lcom/google/android/gms/internal/ads/zzgeb;->zza:Ljava/lang/Object;

    iput-object v5, v0, Lcom/google/android/gms/internal/ads/zzgeb;->zzb:Ljava/lang/Object;

    iput v3, v0, Lcom/google/android/gms/internal/ads/zzgeb;->zze:I

    invoke-interface {v2, v4, v0}, LTJ;->a(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eq p1, v1, :cond_4

    move-object v6, p2

    move-object p2, p1

    move-object p1, v6

    :goto_2
    :try_start_2
    check-cast p2, Lcom/google/android/gms/internal/ads/zzgdp;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    check-cast p1, Lj41;

    invoke-virtual {p1, v5}, Lj41;->g(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_1
    move-exception p1

    move-object v6, p2

    move-object p2, p1

    move-object p1, v6

    :goto_3
    check-cast p1, Lj41;

    invoke-virtual {p1, v5}, Lj41;->g(Ljava/lang/Object;)V

    throw p2

    :cond_4
    return-object v1
.end method


# virtual methods
.method public final zza()V
    .locals 4

    new-instance v0, Lcom/google/android/gms/internal/ads/zzgeq;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/google/android/gms/internal/ads/zzgeq;-><init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V

    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zzgew;->zza:LSG;

    const/4 v3, 0x3

    invoke-static {v2, v1, v1, v0, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public final zzb(Ljava/lang/String;)V
    .locals 2

    const-string v0, "gwsQueryId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/google/android/gms/internal/ads/zzgek;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Lcom/google/android/gms/internal/ads/zzgek;-><init>(Lcom/google/android/gms/internal/ads/zzgew;Ljava/lang/String;LyF;)V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zza:LSG;

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzb:Lcom/google/android/gms/internal/ads/zzgvb;

    invoke-static {p1, v1, v0}, Lcom/google/android/gms/internal/ads/zzgve;->zza(LSG;Lcom/google/android/gms/internal/ads/zzgvb;Lkotlin/jvm/functions/Function2;)LuQ;

    return-void
.end method

.method public final zzc()V
    .locals 3

    new-instance v0, Lcom/google/android/gms/internal/ads/zzgeg;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/google/android/gms/internal/ads/zzgeg;-><init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zza:LSG;

    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzb:Lcom/google/android/gms/internal/ads/zzgvb;

    invoke-static {v1, v2, v0}, Lcom/google/android/gms/internal/ads/zzgve;->zza(LSG;Lcom/google/android/gms/internal/ads/zzgvb;Lkotlin/jvm/functions/Function2;)LuQ;

    return-void
.end method

.method public final zzd()V
    .locals 3

    new-instance v0, Lcom/google/android/gms/internal/ads/zzgeu;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/google/android/gms/internal/ads/zzgeu;-><init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zza:LSG;

    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzb:Lcom/google/android/gms/internal/ads/zzgvb;

    invoke-static {v1, v2, v0}, Lcom/google/android/gms/internal/ads/zzgve;->zza(LSG;Lcom/google/android/gms/internal/ads/zzgvb;Lkotlin/jvm/functions/Function2;)LuQ;

    return-void
.end method

.method public final zze()V
    .locals 3

    new-instance v0, Lcom/google/android/gms/internal/ads/zzgeo;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/google/android/gms/internal/ads/zzgeo;-><init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zza:LSG;

    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzb:Lcom/google/android/gms/internal/ads/zzgvb;

    invoke-static {v1, v2, v0}, Lcom/google/android/gms/internal/ads/zzgve;->zza(LSG;Lcom/google/android/gms/internal/ads/zzgvb;Lkotlin/jvm/functions/Function2;)LuQ;

    return-void
.end method

.method public final zzf()V
    .locals 3

    new-instance v0, Lcom/google/android/gms/internal/ads/zzges;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/google/android/gms/internal/ads/zzges;-><init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zza:LSG;

    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzb:Lcom/google/android/gms/internal/ads/zzgvb;

    invoke-static {v1, v2, v0}, Lcom/google/android/gms/internal/ads/zzgve;->zza(LSG;Lcom/google/android/gms/internal/ads/zzgvb;Lkotlin/jvm/functions/Function2;)LuQ;

    return-void
.end method

.method public final zzg()V
    .locals 3

    new-instance v0, Lcom/google/android/gms/internal/ads/zzgem;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/google/android/gms/internal/ads/zzgem;-><init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzgew;->zza:LSG;

    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zzgew;->zzb:Lcom/google/android/gms/internal/ads/zzgvb;

    invoke-static {v1, v2, v0}, Lcom/google/android/gms/internal/ads/zzgve;->zza(LSG;Lcom/google/android/gms/internal/ads/zzgvb;Lkotlin/jvm/functions/Function2;)LuQ;

    return-void
.end method
