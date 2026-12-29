.class final Lcom/google/android/gms/internal/ads/zzgeo;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field zza:I

.field final synthetic zzb:Lcom/google/android/gms/internal/ads/zzgew;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/zzgeo;->zzb:Lcom/google/android/gms/internal/ads/zzgew;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, Lcom/google/android/gms/internal/ads/zzgeo;

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzgeo;->zzb:Lcom/google/android/gms/internal/ads/zzgew;

    invoke-direct {p1, v0, p2}, Lcom/google/android/gms/internal/ads/zzgeo;-><init>(Lcom/google/android/gms/internal/ads/zzgew;LyF;)V

    return-object p1
.end method

.method public final bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/google/android/gms/internal/ads/zzgeo;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/internal/ads/zzgeo;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/ads/zzgeo;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/google/android/gms/internal/ads/zzgeo;->zza:I

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzgeo;->zzb:Lcom/google/android/gms/internal/ads/zzgew;

    const/4 v1, 0x1

    iput v1, p0, Lcom/google/android/gms/internal/ads/zzgeo;->zza:I

    invoke-static {p1, p0}, Lcom/google/android/gms/internal/ads/zzgew;->zzl(Lcom/google/android/gms/internal/ads/zzgew;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
