.class public final Lcom/google/android/gms/internal/ads/zzgve;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final zza(LSG;Lcom/google/android/gms/internal/ads/zzgvb;Lkotlin/jvm/functions/Function2;)LuQ;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "coroutineSequence"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "block"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LVG;->d:LVG;

    new-instance v1, Lcom/google/android/gms/internal/ads/zzgvd;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p2, v2}, Lcom/google/android/gms/internal/ads/zzgvd;-><init>(Lcom/google/android/gms/internal/ads/zzgvb;Lkotlin/jvm/functions/Function2;LyF;)V

    sget-object p1, Lp00;->a:Lp00;

    invoke-static {p0, p1}, LK8;->T(LSG;LHG;)LHG;

    move-result-object p0

    sget-object p1, LVG;->a:LVG;

    new-instance p1, LvQ;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, Lq0;-><init>(LHG;Z)V

    invoke-virtual {p1, v0, p1, v1}, Lq0;->i0(LVG;Lq0;Lkotlin/jvm/functions/Function2;)V

    return-object p1
.end method

.method public static final synthetic zzb(Lkotlinx/coroutines/sync/Mutex;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-static {p0, p1}, Lcom/google/android/gms/internal/ads/zzgve;->zzc(Lkotlinx/coroutines/sync/Mutex;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static final zzc(Lkotlinx/coroutines/sync/Mutex;LyF;)Ljava/lang/Object;
    .locals 2

    sget-object v0, Lcom/google/android/gms/internal/ads/zzgvc;->zza:Lcom/google/android/gms/internal/ads/zzgvc;

    invoke-static {v0, p0, p1}, Lbv2;->Q(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p0

    sget-object v0, LTG;->a:LTG;

    if-eq p0, v0, :cond_0

    invoke-static {p1}, Lbv2;->y(LyF;)LyF;

    move-result-object p0

    sget-object v1, LTi2;->a:LTi2;

    invoke-interface {p0, v1}, LyF;->resumeWith(Ljava/lang/Object;)V

    :cond_0
    const-string p0, "frame"

    invoke-static {p1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
