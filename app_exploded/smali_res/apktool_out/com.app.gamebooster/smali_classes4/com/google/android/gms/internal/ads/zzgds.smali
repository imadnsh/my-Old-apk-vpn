.class public final Lcom/google/android/gms/internal/ads/zzgds;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LKQ1;


# static fields
.field public static final zza:Lcom/google/android/gms/internal/ads/zzgds;

.field private static final zzb:Lcom/google/android/gms/internal/ads/zzgdp;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/google/android/gms/internal/ads/zzgds;

    invoke-direct {v0}, Lcom/google/android/gms/internal/ads/zzgds;-><init>()V

    sput-object v0, Lcom/google/android/gms/internal/ads/zzgds;->zza:Lcom/google/android/gms/internal/ads/zzgds;

    invoke-static {}, Lcom/google/android/gms/internal/ads/zzgdp;->zzd()Lcom/google/android/gms/internal/ads/zzgdp;

    move-result-object v0

    const-string v1, "getDefaultInstance(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sput-object v0, Lcom/google/android/gms/internal/ads/zzgds;->zzb:Lcom/google/android/gms/internal/ads/zzgdp;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final synthetic getDefaultValue()Ljava/lang/Object;
    .locals 1

    sget-object v0, Lcom/google/android/gms/internal/ads/zzgds;->zzb:Lcom/google/android/gms/internal/ads/zzgdp;

    return-object v0
.end method

.method public final readFrom(Ljava/io/InputStream;LyF;)Ljava/lang/Object;
    .locals 0

    :try_start_0
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/zzgdp;->zzc(Ljava/io/InputStream;)Lcom/google/android/gms/internal/ads/zzgdp;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    sget-object p1, Lcom/google/android/gms/internal/ads/zzgds;->zzb:Lcom/google/android/gms/internal/ads/zzgdp;

    return-object p1
.end method

.method public final synthetic writeTo(Ljava/lang/Object;Ljava/io/OutputStream;LyF;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lcom/google/android/gms/internal/ads/zzgdp;

    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/ads/zzifg;->zzaO(Ljava/io/OutputStream;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
