.class public final Lcom/google/android/gms/internal/ads/zzieb;
.super Lcom/google/android/gms/internal/ads/zzihc;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/zziij;


# static fields
.field private static final zzf:Lcom/google/android/gms/internal/ads/zzieb;


# instance fields
.field private zza:I

.field private zzb:Lcom/google/android/gms/internal/ads/zzifx;

.field private zzc:Ljava/lang/String;

.field private zzd:Lcom/google/android/gms/internal/ads/zziho;

.field private zze:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/google/android/gms/internal/ads/zzieb;

    invoke-direct {v0}, Lcom/google/android/gms/internal/ads/zzieb;-><init>()V

    sput-object v0, Lcom/google/android/gms/internal/ads/zzieb;->zzf:Lcom/google/android/gms/internal/ads/zzieb;

    const-class v1, Lcom/google/android/gms/internal/ads/zzieb;

    invoke-static {v1, v0}, Lcom/google/android/gms/internal/ads/zzihc;->zzbv(Ljava/lang/Class;Lcom/google/android/gms/internal/ads/zzihc;)V

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/android/gms/internal/ads/zzihc;-><init>()V

    sget-object v0, Lcom/google/android/gms/internal/ads/zzifx;->zza:Lcom/google/android/gms/internal/ads/zzifx;

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/zzieb;->zzb:Lcom/google/android/gms/internal/ads/zzifx;

    const-string v0, ""

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/zzieb;->zzc:Ljava/lang/String;

    invoke-static {}, Lcom/google/android/gms/internal/ads/zzihc;->zzbN()Lcom/google/android/gms/internal/ads/zziho;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/zzieb;->zzd:Lcom/google/android/gms/internal/ads/zziho;

    return-void
.end method

.method public static synthetic zza()Lcom/google/android/gms/internal/ads/zzieb;
    .locals 1

    sget-object v0, Lcom/google/android/gms/internal/ads/zzieb;->zzf:Lcom/google/android/gms/internal/ads/zzieb;

    return-object v0
.end method


# virtual methods
.method public final zzde(Lcom/google/android/gms/internal/ads/zzihb;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    const/4 p2, 0x2

    if-eq p1, p2, :cond_2

    const/4 p2, 0x3

    if-eq p1, p2, :cond_1

    const/4 p2, 0x4

    const/4 p3, 0x0

    if-eq p1, p2, :cond_0

    return-object p3

    :cond_0
    new-instance p1, Lcom/google/android/gms/internal/ads/zziea;

    invoke-direct {p1, p3}, Lcom/google/android/gms/internal/ads/zziea;-><init>([B)V

    return-object p1

    :cond_1
    new-instance p1, Lcom/google/android/gms/internal/ads/zzieb;

    invoke-direct {p1}, Lcom/google/android/gms/internal/ads/zzieb;-><init>()V

    return-object p1

    :cond_2
    const-string p1, "zze"

    const-string p2, "zzc"

    const-string p3, "zza"

    const-string v0, "zzb"

    const-string v1, "zzd"

    filled-new-array {p3, v0, v1, p1, p2}, [Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lcom/google/android/gms/internal/ads/zzieb;->zzf:Lcom/google/android/gms/internal/ads/zzieb;

    const-string p3, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u100a\u0000\u0002\u001c\u0003\u1007\u0002\u0004\u1008\u0001"

    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/ads/zzihc;->zzbx(Lcom/google/android/gms/internal/ads/zziii;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
