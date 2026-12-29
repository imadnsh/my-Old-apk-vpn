.class final Lcom/google/android/gms/internal/ads/zziil;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/zziiz;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/google/android/gms/internal/ads/zziiz<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final zza:[I

.field private static final zzb:Lsun/misc/Unsafe;


# instance fields
.field private final zzc:[I

.field private final zzd:[Ljava/lang/Object;

.field private final zze:I

.field private final zzf:I

.field private final zzg:Lcom/google/android/gms/internal/ads/zziii;

.field private final zzh:Z

.field private final zzi:Z

.field private final zzj:[I

.field private final zzk:I

.field private final zzl:I

.field private final zzm:Lcom/google/android/gms/internal/ads/zzijk;

.field private final zzn:Lcom/google/android/gms/internal/ads/zzign;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/4 v0, 0x0

    new-array v0, v0, [I

    sput-object v0, Lcom/google/android/gms/internal/ads/zziil;->zza:[I

    invoke-static {}, Lcom/google/android/gms/internal/ads/zzijr;->zzn()Lsun/misc/Unsafe;

    move-result-object v0

    sput-object v0, Lcom/google/android/gms/internal/ads/zziil;->zzb:Lsun/misc/Unsafe;

    return-void
.end method

.method private constructor <init>([I[Ljava/lang/Object;IILcom/google/android/gms/internal/ads/zziii;Z[IIILcom/google/android/gms/internal/ads/zziio;Lcom/google/android/gms/internal/ads/zzihy;Lcom/google/android/gms/internal/ads/zzijk;Lcom/google/android/gms/internal/ads/zzign;Lcom/google/android/gms/internal/ads/zziie;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/zziil;->zzc:[I

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/zziil;->zzd:[Ljava/lang/Object;

    iput p3, p0, Lcom/google/android/gms/internal/ads/zziil;->zze:I

    iput p4, p0, Lcom/google/android/gms/internal/ads/zziil;->zzf:I

    instance-of p1, p5, Lcom/google/android/gms/internal/ads/zzihc;

    iput-boolean p1, p0, Lcom/google/android/gms/internal/ads/zziil;->zzi:Z

    const/4 p1, 0x0

    if-eqz p13, :cond_0

    instance-of p2, p5, Lcom/google/android/gms/internal/ads/zzigy;

    if-eqz p2, :cond_0

    const/4 p1, 0x1

    :cond_0
    iput-boolean p1, p0, Lcom/google/android/gms/internal/ads/zziil;->zzh:Z

    iput-object p7, p0, Lcom/google/android/gms/internal/ads/zziil;->zzj:[I

    iput p8, p0, Lcom/google/android/gms/internal/ads/zziil;->zzk:I

    iput p9, p0, Lcom/google/android/gms/internal/ads/zziil;->zzl:I

    iput-object p12, p0, Lcom/google/android/gms/internal/ads/zziil;->zzm:Lcom/google/android/gms/internal/ads/zzijk;

    iput-object p13, p0, Lcom/google/android/gms/internal/ads/zziil;->zzn:Lcom/google/android/gms/internal/ads/zzign;

    iput-object p5, p0, Lcom/google/android/gms/internal/ads/zziil;->zzg:Lcom/google/android/gms/internal/ads/zziii;

    return-void
.end method

.method private final zzA(I)I
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zziil;->zzc:[I

    add-int/lit8 p1, p1, 0x1

    aget p1, v0, p1

    return p1
.end method

.method private final zzB(I)I
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zziil;->zzc:[I

    add-int/lit8 p1, p1, 0x2

    aget p1, v0, p1

    return p1
.end method

.method private static zzC(I)Z
    .locals 1

    const/high16 v0, 0x20000000

    and-int/2addr p0, v0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method private static zzD(Ljava/lang/Object;)Z
    .locals 1

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return p0

    :cond_0
    instance-of v0, p0, Lcom/google/android/gms/internal/ads/zzihc;

    if-eqz v0, :cond_1

    check-cast p0, Lcom/google/android/gms/internal/ads/zzihc;

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzihc;->zzaX()Z

    move-result p0

    return p0

    :cond_1
    const/4 p0, 0x1

    return p0
.end method

.method private static zzE(Ljava/lang/Object;)V
    .locals 2

    invoke-static {p0}, Lcom/google/android/gms/internal/ads/zziil;->zzD(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    const-string v1, "Mutating immutable message: "

    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private static zzF(Ljava/lang/Object;J)I
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    return p0
.end method

.method private static zzG(Ljava/lang/Object;J)J
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Long;

    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    move-result-wide p0

    return-wide p0
.end method

.method private final zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z
    .locals 0

    invoke-direct {p0, p1, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result p1

    invoke-direct {p0, p2, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result p2

    if-ne p1, p2, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method private final zzI(Ljava/lang/Object;IIII)Z
    .locals 1

    const v0, 0xfffff

    if-ne p3, v0, :cond_0

    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result p1

    return p1

    :cond_0
    and-int p1, p4, p5

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method private final zzJ(Ljava/lang/Object;I)Z
    .locals 7

    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/ads/zziil;->zzB(I)I

    move-result v0

    const v1, 0xfffff

    and-int v2, v0, v1

    int-to-long v2, v2

    const-wide/32 v4, 0xfffff

    cmp-long v4, v2, v4

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-nez v4, :cond_14

    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result p2

    and-int v0, p2, v1

    ushr-int/lit8 p2, p2, 0x14

    and-int/lit16 p2, p2, 0xff

    int-to-long v0, v0

    const-wide/16 v2, 0x0

    packed-switch p2, :pswitch_data_0

    invoke-direct {p0}, Lcom/google/android/gms/internal/ads/zziil;->zzQ()Z

    move-result p1

    return p1

    :pswitch_0
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    return v6

    :cond_0
    return v5

    :pswitch_1
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide p1

    cmp-long p1, p1, v2

    if-eqz p1, :cond_1

    return v6

    :cond_1
    return v5

    :pswitch_2
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result p1

    if-eqz p1, :cond_2

    return v6

    :cond_2
    return v5

    :pswitch_3
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide p1

    cmp-long p1, p1, v2

    if-eqz p1, :cond_3

    return v6

    :cond_3
    return v5

    :pswitch_4
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result p1

    if-eqz p1, :cond_4

    return v6

    :cond_4
    return v5

    :pswitch_5
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result p1

    if-eqz p1, :cond_5

    return v6

    :cond_5
    return v5

    :pswitch_6
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result p1

    if-eqz p1, :cond_6

    return v6

    :cond_6
    return v5

    :pswitch_7
    sget-object p2, Lcom/google/android/gms/internal/ads/zzifx;->zza:Lcom/google/android/gms/internal/ads/zzifx;

    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/ads/zzifx;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    return v6

    :cond_7
    return v5

    :pswitch_8
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_8

    return v6

    :cond_8
    return v5

    :pswitch_9
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p1

    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_a

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_9

    return v6

    :cond_9
    return v5

    :cond_a
    instance-of p2, p1, Lcom/google/android/gms/internal/ads/zzifx;

    if-eqz p2, :cond_c

    sget-object p2, Lcom/google/android/gms/internal/ads/zzifx;->zza:Lcom/google/android/gms/internal/ads/zzifx;

    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/ads/zzifx;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_b

    return v6

    :cond_b
    return v5

    :cond_c
    invoke-direct {p0}, Lcom/google/android/gms/internal/ads/zziil;->zzQ()Z

    move-result p1

    return p1

    :pswitch_a
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzf(Ljava/lang/Object;J)Z

    move-result p1

    return p1

    :pswitch_b
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result p1

    if-eqz p1, :cond_d

    return v6

    :cond_d
    return v5

    :pswitch_c
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide p1

    cmp-long p1, p1, v2

    if-eqz p1, :cond_e

    return v6

    :cond_e
    return v5

    :pswitch_d
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result p1

    if-eqz p1, :cond_f

    return v6

    :cond_f
    return v5

    :pswitch_e
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide p1

    cmp-long p1, p1, v2

    if-eqz p1, :cond_10

    return v6

    :cond_10
    return v5

    :pswitch_f
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide p1

    cmp-long p1, p1, v2

    if-eqz p1, :cond_11

    return v6

    :cond_11
    return v5

    :pswitch_10
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzh(Ljava/lang/Object;J)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    if-eqz p1, :cond_12

    return v6

    :cond_12
    return v5

    :pswitch_11
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzj(Ljava/lang/Object;J)D

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    move-result-wide p1

    cmp-long p1, p1, v2

    if-eqz p1, :cond_13

    return v6

    :cond_13
    return v5

    :cond_14
    ushr-int/lit8 p2, v0, 0x14

    shl-int p2, v6, p2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result p1

    and-int/2addr p1, p2

    if-eqz p1, :cond_15

    return v6

    :cond_15
    return v5

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final zzK(Ljava/lang/Object;I)V
    .locals 4

    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/ads/zziil;->zzB(I)I

    move-result p2

    const v0, 0xfffff

    and-int/2addr v0, p2

    int-to-long v0, v0

    const-wide/32 v2, 0xfffff

    cmp-long v2, v0, v2

    if-nez v2, :cond_0

    return-void

    :cond_0
    ushr-int/lit8 p2, p2, 0x14

    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v2

    const/4 v3, 0x1

    shl-int p2, v3, p2

    or-int/2addr p2, v2

    invoke-static {p1, v0, v1, p2}, Lcom/google/android/gms/internal/ads/zzijr;->zzc(Ljava/lang/Object;JI)V

    return-void
.end method

.method private final zzL(Ljava/lang/Object;II)Z
    .locals 2

    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzB(I)I

    move-result p3

    const v0, 0xfffff

    and-int/2addr p3, v0

    int-to-long v0, p3

    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result p1

    if-ne p1, p2, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method private final zzM(Ljava/lang/Object;Ljava/lang/Object;I)Z
    .locals 2

    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzB(I)I

    move-result p3

    const v0, 0xfffff

    and-int/2addr p3, v0

    int-to-long v0, p3

    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result p1

    invoke-static {p2, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result p2

    if-ne p1, p2, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method private final zzN(Ljava/lang/Object;II)V
    .locals 2

    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzB(I)I

    move-result p3

    const v0, 0xfffff

    and-int/2addr p3, v0

    int-to-long v0, p3

    invoke-static {p1, v0, v1, p2}, Lcom/google/android/gms/internal/ads/zzijr;->zzc(Ljava/lang/Object;JI)V

    return-void
.end method

.method private final zzO(I)I
    .locals 1

    iget v0, p0, Lcom/google/android/gms/internal/ads/zziil;->zze:I

    if-lt p1, v0, :cond_0

    iget v0, p0, Lcom/google/android/gms/internal/ads/zziil;->zzf:I

    if-gt p1, v0, :cond_0

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzP(II)I

    move-result p1

    return p1

    :cond_0
    const/4 p1, -0x1

    return p1
.end method

.method private final zzP(II)I
    .locals 6

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zziil;->zzc:[I

    array-length v1, v0

    div-int/lit8 v1, v1, 0x3

    const/4 v2, -0x1

    add-int/2addr v1, v2

    :goto_0
    if-gt p2, v1, :cond_2

    add-int v3, v1, p2

    ushr-int/lit8 v3, v3, 0x1

    mul-int/lit8 v4, v3, 0x3

    aget v5, v0, v4

    if-ne p1, v5, :cond_0

    return v4

    :cond_0
    if-ge p1, v5, :cond_1

    add-int/lit8 v1, v3, -0x1

    goto :goto_0

    :cond_1
    add-int/lit8 p2, v3, 0x1

    goto :goto_0

    :cond_2
    return v2
.end method

.method private zzQ()Z
    .locals 1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0
.end method

.method private static final zzR([BIILcom/google/android/gms/internal/ads/zzijx;Ljava/lang/Class;Lcom/google/android/gms/internal/ads/zzifl;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    sget-object v0, Lcom/google/android/gms/internal/ads/zzijx;->zza:Lcom/google/android/gms/internal/ads/zzijx;

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    const/4 v0, 0x1

    packed-switch p3, :pswitch_data_0

    :pswitch_0
    new-instance p0, Ljava/lang/RuntimeException;

    const-string p1, "unsupported field type."

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0

    :pswitch_1
    invoke-static {p0, p1, p5}, Lcom/google/android/gms/internal/ads/zzifm;->zzd([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result p0

    iget-wide p1, p5, Lcom/google/android/gms/internal/ads/zzifl;->zzb:J

    ushr-long p3, p1, v0

    const-wide/16 v0, 0x1

    and-long/2addr p1, v0

    neg-long p1, p1

    xor-long/2addr p1, p3

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p5, Lcom/google/android/gms/internal/ads/zzifl;->zzc:Ljava/lang/Object;

    return p0

    :pswitch_2
    invoke-static {p0, p1, p5}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result p0

    iget p1, p5, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    ushr-int/lit8 p2, p1, 0x1

    and-int/2addr p1, v0

    neg-int p1, p1

    xor-int/2addr p1, p2

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p5, Lcom/google/android/gms/internal/ads/zzifl;->zzc:Ljava/lang/Object;

    return p0

    :pswitch_3
    invoke-static {p0, p1, p5}, Lcom/google/android/gms/internal/ads/zzifm;->zzh([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result p0

    return p0

    :pswitch_4
    invoke-static {}, Lcom/google/android/gms/internal/ads/zziis;->zza()Lcom/google/android/gms/internal/ads/zziis;

    move-result-object p3

    invoke-virtual {p3, p4}, Lcom/google/android/gms/internal/ads/zziis;->zzb(Ljava/lang/Class;)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object p3

    invoke-static {p3, p0, p1, p2, p5}, Lcom/google/android/gms/internal/ads/zzifm;->zzi(Lcom/google/android/gms/internal/ads/zziiz;[BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result p0

    return p0

    :pswitch_5
    invoke-static {p0, p1, p5}, Lcom/google/android/gms/internal/ads/zzifm;->zzg([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result p0

    return p0

    :pswitch_6
    invoke-static {p0, p1, p5}, Lcom/google/android/gms/internal/ads/zzifm;->zzd([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result p0

    iget-wide p1, p5, Lcom/google/android/gms/internal/ads/zzifl;->zzb:J

    const-wide/16 p3, 0x0

    cmp-long p1, p1, p3

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, p5, Lcom/google/android/gms/internal/ads/zzifl;->zzc:Ljava/lang/Object;

    return p0

    :pswitch_7
    add-int/lit8 p2, p1, 0x4

    invoke-static {p0, p1}, Lcom/google/android/gms/internal/ads/zzifm;->zze([BI)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    iput-object p0, p5, Lcom/google/android/gms/internal/ads/zzifl;->zzc:Ljava/lang/Object;

    return p2

    :pswitch_8
    add-int/lit8 p2, p1, 0x8

    invoke-static {p0, p1}, Lcom/google/android/gms/internal/ads/zzifm;->zzf([BI)J

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    iput-object p0, p5, Lcom/google/android/gms/internal/ads/zzifl;->zzc:Ljava/lang/Object;

    return p2

    :pswitch_9
    invoke-static {p0, p1, p5}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result p0

    iget p1, p5, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p5, Lcom/google/android/gms/internal/ads/zzifl;->zzc:Ljava/lang/Object;

    return p0

    :pswitch_a
    invoke-static {p0, p1, p5}, Lcom/google/android/gms/internal/ads/zzifm;->zzd([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result p0

    iget-wide p1, p5, Lcom/google/android/gms/internal/ads/zzifl;->zzb:J

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p5, Lcom/google/android/gms/internal/ads/zzifl;->zzc:Ljava/lang/Object;

    return p0

    :pswitch_b
    add-int/lit8 p2, p1, 0x4

    invoke-static {p0, p1}, Lcom/google/android/gms/internal/ads/zzifm;->zze([BI)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    iput-object p0, p5, Lcom/google/android/gms/internal/ads/zzifl;->zzc:Ljava/lang/Object;

    return p2

    :pswitch_c
    add-int/lit8 p2, p1, 0x8

    invoke-static {p0, p1}, Lcom/google/android/gms/internal/ads/zzifm;->zzf([BI)J

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p0

    iput-object p0, p5, Lcom/google/android/gms/internal/ads/zzifl;->zzc:Ljava/lang/Object;

    return p2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_0
        :pswitch_4
        :pswitch_3
        :pswitch_9
        :pswitch_9
        :pswitch_7
        :pswitch_8
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method private static final zzS(ILjava/lang/Object;Lcom/google/android/gms/internal/ads/zzigi;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    instance-of v0, p1, Ljava/lang/String;

    if-eqz v0, :cond_0

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p2, p0, p1}, Lcom/google/android/gms/internal/ads/zzigi;->zzm(ILjava/lang/String;)V

    return-void

    :cond_0
    check-cast p1, Lcom/google/android/gms/internal/ads/zzifx;

    invoke-virtual {p2, p0, p1}, Lcom/google/android/gms/internal/ads/zzigi;->zzn(ILcom/google/android/gms/internal/ads/zzifx;)V

    return-void
.end method

.method public static zzh(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/zzijl;
    .locals 2

    check-cast p0, Lcom/google/android/gms/internal/ads/zzihc;

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzihc;->zzt:Lcom/google/android/gms/internal/ads/zzijl;

    invoke-static {}, Lcom/google/android/gms/internal/ads/zzijl;->zza()Lcom/google/android/gms/internal/ads/zzijl;

    move-result-object v1

    if-ne v0, v1, :cond_0

    invoke-static {}, Lcom/google/android/gms/internal/ads/zzijl;->zzb()Lcom/google/android/gms/internal/ads/zzijl;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/zzihc;->zzt:Lcom/google/android/gms/internal/ads/zzijl;

    :cond_0
    return-object v0
.end method

.method public static zzm(Ljava/lang/Class;Lcom/google/android/gms/internal/ads/zziig;Lcom/google/android/gms/internal/ads/zziio;Lcom/google/android/gms/internal/ads/zzihy;Lcom/google/android/gms/internal/ads/zzijk;Lcom/google/android/gms/internal/ads/zzign;Lcom/google/android/gms/internal/ads/zziie;)Lcom/google/android/gms/internal/ads/zziil;
    .locals 33

    move-object/from16 v0, p1

    sget-object v1, Lcom/google/android/gms/internal/ads/zziil;->zzb:Lsun/misc/Unsafe;

    if-eqz v1, :cond_37

    instance-of v2, v0, Lcom/google/android/gms/internal/ads/zziiu;

    if-eqz v2, :cond_36

    check-cast v0, Lcom/google/android/gms/internal/ads/zziiu;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zziiu;->zzd()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    const/4 v4, 0x0

    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const v6, 0xd800

    if-lt v5, v6, :cond_0

    const/4 v5, 0x1

    :goto_0
    add-int/lit8 v8, v5, 0x1

    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    move-result v5

    if-lt v5, v6, :cond_1

    move v5, v8

    goto :goto_0

    :cond_0
    const/4 v8, 0x1

    :cond_1
    add-int/lit8 v5, v8, 0x1

    invoke-virtual {v2, v8}, Ljava/lang/String;->charAt(I)C

    move-result v8

    if-lt v8, v6, :cond_3

    and-int/lit16 v8, v8, 0x1fff

    const/16 v10, 0xd

    :goto_1
    add-int/lit8 v11, v5, 0x1

    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    move-result v5

    if-lt v5, v6, :cond_2

    and-int/lit16 v5, v5, 0x1fff

    shl-int/2addr v5, v10

    or-int/2addr v8, v5

    add-int/lit8 v10, v10, 0xd

    move v5, v11

    goto :goto_1

    :cond_2
    shl-int/2addr v5, v10

    or-int/2addr v8, v5

    move v5, v11

    :cond_3
    if-nez v8, :cond_4

    sget-object v8, Lcom/google/android/gms/internal/ads/zziil;->zza:[I

    move v12, v4

    move v13, v12

    move v14, v13

    move/from16 v16, v14

    move/from16 v18, v16

    move-object/from16 v17, v8

    move/from16 v8, v18

    goto/16 :goto_a

    :cond_4
    add-int/lit8 v8, v5, 0x1

    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    move-result v5

    if-lt v5, v6, :cond_6

    and-int/lit16 v5, v5, 0x1fff

    const/16 v10, 0xd

    :goto_2
    add-int/lit8 v11, v8, 0x1

    invoke-virtual {v2, v8}, Ljava/lang/String;->charAt(I)C

    move-result v8

    if-lt v8, v6, :cond_5

    and-int/lit16 v8, v8, 0x1fff

    shl-int/2addr v8, v10

    or-int/2addr v5, v8

    add-int/lit8 v10, v10, 0xd

    move v8, v11

    goto :goto_2

    :cond_5
    shl-int/2addr v8, v10

    or-int/2addr v5, v8

    move v8, v11

    :cond_6
    add-int/lit8 v10, v8, 0x1

    invoke-virtual {v2, v8}, Ljava/lang/String;->charAt(I)C

    move-result v8

    if-lt v8, v6, :cond_8

    and-int/lit16 v8, v8, 0x1fff

    const/16 v11, 0xd

    :goto_3
    add-int/lit8 v12, v10, 0x1

    invoke-virtual {v2, v10}, Ljava/lang/String;->charAt(I)C

    move-result v10

    if-lt v10, v6, :cond_7

    and-int/lit16 v10, v10, 0x1fff

    shl-int/2addr v10, v11

    or-int/2addr v8, v10

    add-int/lit8 v11, v11, 0xd

    move v10, v12

    goto :goto_3

    :cond_7
    shl-int/2addr v10, v11

    or-int/2addr v8, v10

    move v10, v12

    :cond_8
    add-int/lit8 v11, v10, 0x1

    invoke-virtual {v2, v10}, Ljava/lang/String;->charAt(I)C

    move-result v10

    if-lt v10, v6, :cond_a

    and-int/lit16 v10, v10, 0x1fff

    const/16 v12, 0xd

    :goto_4
    add-int/lit8 v13, v11, 0x1

    invoke-virtual {v2, v11}, Ljava/lang/String;->charAt(I)C

    move-result v11

    if-lt v11, v6, :cond_9

    and-int/lit16 v11, v11, 0x1fff

    shl-int/2addr v11, v12

    or-int/2addr v10, v11

    add-int/lit8 v12, v12, 0xd

    move v11, v13

    goto :goto_4

    :cond_9
    shl-int/2addr v11, v12

    or-int/2addr v10, v11

    move v11, v13

    :cond_a
    add-int/lit8 v12, v11, 0x1

    invoke-virtual {v2, v11}, Ljava/lang/String;->charAt(I)C

    move-result v11

    if-lt v11, v6, :cond_c

    and-int/lit16 v11, v11, 0x1fff

    const/16 v13, 0xd

    :goto_5
    add-int/lit8 v14, v12, 0x1

    invoke-virtual {v2, v12}, Ljava/lang/String;->charAt(I)C

    move-result v12

    if-lt v12, v6, :cond_b

    and-int/lit16 v12, v12, 0x1fff

    shl-int/2addr v12, v13

    or-int/2addr v11, v12

    add-int/lit8 v13, v13, 0xd

    move v12, v14

    goto :goto_5

    :cond_b
    shl-int/2addr v12, v13

    or-int/2addr v11, v12

    move v12, v14

    :cond_c
    add-int/lit8 v13, v12, 0x1

    invoke-virtual {v2, v12}, Ljava/lang/String;->charAt(I)C

    move-result v12

    if-lt v12, v6, :cond_e

    and-int/lit16 v12, v12, 0x1fff

    const/16 v14, 0xd

    :goto_6
    add-int/lit8 v15, v13, 0x1

    invoke-virtual {v2, v13}, Ljava/lang/String;->charAt(I)C

    move-result v13

    if-lt v13, v6, :cond_d

    and-int/lit16 v13, v13, 0x1fff

    shl-int/2addr v13, v14

    or-int/2addr v12, v13

    add-int/lit8 v14, v14, 0xd

    move v13, v15

    goto :goto_6

    :cond_d
    shl-int/2addr v13, v14

    or-int/2addr v12, v13

    move v13, v15

    :cond_e
    add-int/lit8 v14, v13, 0x1

    invoke-virtual {v2, v13}, Ljava/lang/String;->charAt(I)C

    move-result v13

    if-lt v13, v6, :cond_10

    and-int/lit16 v13, v13, 0x1fff

    const/16 v15, 0xd

    :goto_7
    add-int/lit8 v16, v14, 0x1

    invoke-virtual {v2, v14}, Ljava/lang/String;->charAt(I)C

    move-result v14

    if-lt v14, v6, :cond_f

    and-int/lit16 v14, v14, 0x1fff

    shl-int/2addr v14, v15

    or-int/2addr v13, v14

    add-int/lit8 v15, v15, 0xd

    move/from16 v14, v16

    goto :goto_7

    :cond_f
    shl-int/2addr v14, v15

    or-int/2addr v13, v14

    move/from16 v14, v16

    :cond_10
    add-int/lit8 v15, v14, 0x1

    invoke-virtual {v2, v14}, Ljava/lang/String;->charAt(I)C

    move-result v14

    if-lt v14, v6, :cond_12

    :goto_8
    add-int/lit8 v14, v15, 0x1

    invoke-virtual {v2, v15}, Ljava/lang/String;->charAt(I)C

    move-result v15

    if-lt v15, v6, :cond_11

    move v15, v14

    goto :goto_8

    :cond_11
    move v15, v14

    :cond_12
    add-int/lit8 v14, v15, 0x1

    invoke-virtual {v2, v15}, Ljava/lang/String;->charAt(I)C

    move-result v15

    if-lt v15, v6, :cond_14

    and-int/lit16 v15, v15, 0x1fff

    const/16 v16, 0xd

    :goto_9
    add-int/lit8 v17, v14, 0x1

    invoke-virtual {v2, v14}, Ljava/lang/String;->charAt(I)C

    move-result v14

    if-lt v14, v6, :cond_13

    and-int/lit16 v14, v14, 0x1fff

    shl-int v14, v14, v16

    or-int/2addr v15, v14

    add-int/lit8 v16, v16, 0xd

    move/from16 v14, v17

    goto :goto_9

    :cond_13
    shl-int v14, v14, v16

    or-int/2addr v15, v14

    move/from16 v14, v17

    :cond_14
    add-int v16, v15, v13

    add-int v4, v16, v5

    add-int v16, v5, v5

    add-int v16, v16, v8

    new-array v8, v4, [I

    move v4, v5

    move-object/from16 v17, v8

    move v8, v13

    move v5, v14

    move/from16 v18, v15

    move v13, v10

    move v14, v11

    :goto_a
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zziiu;->zze()[Ljava/lang/Object;

    move-result-object v10

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zziiu;->zzb()Lcom/google/android/gms/internal/ads/zziii;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v11

    add-int v19, v18, v8

    add-int v8, v12, v12

    const/4 v15, 0x3

    mul-int/2addr v12, v15

    new-array v12, v12, [I

    new-array v8, v8, [Ljava/lang/Object;

    move/from16 v22, v18

    move/from16 v21, v19

    const/4 v9, 0x0

    const/16 v20, 0x0

    :goto_b
    if-ge v5, v3, :cond_35

    add-int/lit8 v23, v5, 0x1

    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    move-result v5

    if-lt v5, v6, :cond_16

    and-int/lit16 v5, v5, 0x1fff

    move/from16 v15, v23

    const/16 v23, 0xd

    :goto_c
    add-int/lit8 v25, v15, 0x1

    invoke-virtual {v2, v15}, Ljava/lang/String;->charAt(I)C

    move-result v15

    if-lt v15, v6, :cond_15

    and-int/lit16 v15, v15, 0x1fff

    shl-int v15, v15, v23

    or-int/2addr v5, v15

    add-int/lit8 v23, v23, 0xd

    move/from16 v15, v25

    goto :goto_c

    :cond_15
    shl-int v15, v15, v23

    or-int/2addr v5, v15

    move/from16 v15, v25

    goto :goto_d

    :cond_16
    move/from16 v15, v23

    :goto_d
    add-int/lit8 v23, v15, 0x1

    invoke-virtual {v2, v15}, Ljava/lang/String;->charAt(I)C

    move-result v15

    if-lt v15, v6, :cond_18

    and-int/lit16 v15, v15, 0x1fff

    move/from16 v7, v23

    const/16 v23, 0xd

    :goto_e
    add-int/lit8 v26, v7, 0x1

    invoke-virtual {v2, v7}, Ljava/lang/String;->charAt(I)C

    move-result v7

    if-lt v7, v6, :cond_17

    and-int/lit16 v7, v7, 0x1fff

    shl-int v7, v7, v23

    or-int/2addr v15, v7

    add-int/lit8 v23, v23, 0xd

    move/from16 v7, v26

    goto :goto_e

    :cond_17
    shl-int v7, v7, v23

    or-int/2addr v15, v7

    move/from16 v7, v26

    goto :goto_f

    :cond_18
    move/from16 v7, v23

    :goto_f
    and-int/lit16 v6, v15, 0x400

    if-eqz v6, :cond_19

    add-int/lit8 v6, v20, 0x1

    aput v9, v17, v20

    move/from16 v20, v6

    :cond_19
    and-int/lit16 v6, v15, 0xff

    move-object/from16 v26, v0

    and-int/lit16 v0, v15, 0x800

    move/from16 v27, v0

    const/16 v0, 0x33

    if-lt v6, v0, :cond_23

    add-int/lit8 v0, v7, 0x1

    invoke-virtual {v2, v7}, Ljava/lang/String;->charAt(I)C

    move-result v7

    move/from16 v28, v0

    const v0, 0xd800

    if-lt v7, v0, :cond_1b

    and-int/lit16 v7, v7, 0x1fff

    move/from16 v31, v28

    move/from16 v28, v7

    move/from16 v7, v31

    const/16 v31, 0xd

    :goto_10
    add-int/lit8 v32, v7, 0x1

    invoke-virtual {v2, v7}, Ljava/lang/String;->charAt(I)C

    move-result v7

    if-lt v7, v0, :cond_1a

    and-int/lit16 v0, v7, 0x1fff

    shl-int v0, v0, v31

    or-int v28, v28, v0

    add-int/lit8 v31, v31, 0xd

    move/from16 v7, v32

    const v0, 0xd800

    goto :goto_10

    :cond_1a
    shl-int v0, v7, v31

    or-int v7, v28, v0

    move/from16 v0, v32

    goto :goto_11

    :cond_1b
    move/from16 v0, v28

    :goto_11
    move/from16 v28, v0

    add-int/lit8 v0, v6, -0x33

    move/from16 v31, v3

    const/16 v3, 0x9

    if-eq v0, v3, :cond_1c

    const/16 v3, 0x11

    if-ne v0, v3, :cond_1d

    :cond_1c
    const/4 v0, 0x3

    const/4 v3, 0x1

    goto :goto_13

    :cond_1d
    const/16 v3, 0xc

    if-ne v0, v3, :cond_20

    invoke-virtual/range {v26 .. v26}, Lcom/google/android/gms/internal/ads/zziiu;->zzc()I

    move-result v0

    const/4 v3, 0x1

    if-eq v0, v3, :cond_1f

    if-eqz v27, :cond_1e

    goto :goto_12

    :cond_1e
    const/4 v0, 0x0

    goto :goto_14

    :cond_1f
    :goto_12
    add-int/lit8 v0, v16, 0x1

    move/from16 v25, v0

    const/4 v0, 0x3

    invoke-static {v9, v0, v3}, LMA2;->v(III)I

    move-result v24

    aget-object v16, v10, v16

    aput-object v16, v8, v24

    move/from16 v16, v25

    :cond_20
    move/from16 v0, v27

    goto :goto_14

    :goto_13
    add-int/lit8 v29, v16, 0x1

    invoke-static {v9, v0, v3}, LMA2;->v(III)I

    move-result v30

    aget-object v0, v10, v16

    aput-object v0, v8, v30

    move/from16 v0, v27

    move/from16 v16, v29

    :goto_14
    add-int/2addr v7, v7

    aget-object v3, v10, v7

    move/from16 v27, v0

    instance-of v0, v3, Ljava/lang/reflect/Field;

    if-eqz v0, :cond_21

    check-cast v3, Ljava/lang/reflect/Field;

    :goto_15
    move v0, v4

    goto :goto_16

    :cond_21
    check-cast v3, Ljava/lang/String;

    invoke-static {v11, v3}, Lcom/google/android/gms/internal/ads/zziil;->zzn(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    aput-object v3, v10, v7

    add-int/lit8 v0, v21, 0x1

    aput v9, v17, v21

    move/from16 v21, v0

    goto :goto_15

    :goto_16
    invoke-virtual {v1, v3}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v3

    long-to-int v3, v3

    add-int/lit8 v7, v7, 0x1

    aget-object v4, v10, v7

    move/from16 v32, v0

    instance-of v0, v4, Ljava/lang/reflect/Field;

    if-eqz v0, :cond_22

    check-cast v4, Ljava/lang/reflect/Field;

    :goto_17
    move v0, v3

    goto :goto_18

    :cond_22
    check-cast v4, Ljava/lang/String;

    invoke-static {v11, v4}, Lcom/google/android/gms/internal/ads/zziil;->zzn(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v4

    aput-object v4, v10, v7

    goto :goto_17

    :goto_18
    invoke-virtual {v1, v4}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v3

    long-to-int v3, v3

    move-object/from16 v25, v2

    move/from16 v7, v28

    const/4 v2, 0x0

    const v29, 0xd800

    move/from16 v28, v16

    move/from16 v16, v5

    move v5, v3

    move v3, v0

    move/from16 v0, v27

    goto/16 :goto_23

    :cond_23
    move/from16 v31, v3

    move/from16 v32, v4

    add-int/lit8 v0, v16, 0x1

    aget-object v3, v10, v16

    check-cast v3, Ljava/lang/String;

    invoke-static {v11, v3}, Lcom/google/android/gms/internal/ads/zziil;->zzn(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    const/16 v4, 0x9

    if-eq v6, v4, :cond_24

    const/16 v4, 0x11

    if-ne v6, v4, :cond_25

    :cond_24
    move/from16 v28, v0

    const/4 v0, 0x1

    const/4 v4, 0x3

    goto/16 :goto_1e

    :cond_25
    const/16 v4, 0x1b

    if-eq v6, v4, :cond_2d

    const/16 v4, 0x31

    if-ne v6, v4, :cond_26

    add-int/lit8 v16, v16, 0x2

    move/from16 v28, v0

    const/4 v0, 0x1

    const/4 v4, 0x3

    goto/16 :goto_1d

    :cond_26
    const/16 v4, 0xc

    if-eq v6, v4, :cond_2a

    const/16 v4, 0x1e

    if-eq v6, v4, :cond_2a

    const/16 v4, 0x2c

    if-ne v6, v4, :cond_27

    goto :goto_19

    :cond_27
    const/16 v4, 0x32

    if-ne v6, v4, :cond_29

    add-int/lit8 v4, v16, 0x2

    add-int/lit8 v28, v22, 0x1

    aput v9, v17, v22

    div-int/lit8 v22, v9, 0x3

    aget-object v0, v10, v0

    add-int v22, v22, v22

    aput-object v0, v8, v22

    if-eqz v27, :cond_28

    add-int/lit8 v22, v22, 0x1

    add-int/lit8 v0, v16, 0x3

    aget-object v4, v10, v4

    aput-object v4, v8, v22

    move/from16 v16, v5

    move/from16 v22, v28

    move/from16 v28, v0

    const/4 v0, 0x1

    goto :goto_1f

    :cond_28
    move/from16 v16, v5

    move/from16 v22, v28

    const/4 v0, 0x1

    const/16 v27, 0x0

    move/from16 v28, v4

    goto :goto_1f

    :cond_29
    move/from16 v28, v0

    const/4 v0, 0x1

    const/4 v4, 0x3

    goto :goto_1c

    :cond_2a
    :goto_19
    invoke-virtual/range {v26 .. v26}, Lcom/google/android/gms/internal/ads/zziiu;->zzc()I

    move-result v4

    move/from16 v28, v0

    const/4 v0, 0x1

    if-eq v4, v0, :cond_2c

    if-eqz v27, :cond_2b

    goto :goto_1a

    :cond_2b
    move/from16 v16, v5

    const/16 v27, 0x0

    goto :goto_1f

    :cond_2c
    :goto_1a
    add-int/lit8 v16, v16, 0x2

    const/4 v4, 0x3

    invoke-static {v9, v4, v0}, LMA2;->v(III)I

    move-result v24

    aget-object v25, v10, v28

    aput-object v25, v8, v24

    :goto_1b
    move/from16 v28, v16

    :goto_1c
    move/from16 v16, v5

    goto :goto_1f

    :cond_2d
    move/from16 v28, v0

    const/4 v0, 0x1

    const/4 v4, 0x3

    add-int/lit8 v16, v16, 0x2

    :goto_1d
    invoke-static {v9, v4, v0}, LMA2;->v(III)I

    move-result v24

    aget-object v25, v10, v28

    aput-object v25, v8, v24

    goto :goto_1b

    :goto_1e
    invoke-static {v9, v4, v0}, LMA2;->v(III)I

    move-result v16

    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v24

    aput-object v24, v8, v16

    goto :goto_1c

    :goto_1f
    invoke-virtual {v1, v3}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v4

    long-to-int v3, v4

    and-int/lit16 v4, v15, 0x1000

    const v5, 0xfffff

    if-eqz v4, :cond_31

    const/16 v4, 0x11

    if-gt v6, v4, :cond_31

    add-int/lit8 v4, v7, 0x1

    invoke-virtual {v2, v7}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const v7, 0xd800

    if-lt v5, v7, :cond_2f

    and-int/lit16 v5, v5, 0x1fff

    const/16 v23, 0xd

    :goto_20
    add-int/lit8 v25, v4, 0x1

    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    if-lt v4, v7, :cond_2e

    and-int/lit16 v4, v4, 0x1fff

    shl-int v4, v4, v23

    or-int/2addr v5, v4

    add-int/lit8 v23, v23, 0xd

    move/from16 v4, v25

    goto :goto_20

    :cond_2e
    shl-int v4, v4, v23

    or-int/2addr v5, v4

    move/from16 v4, v25

    :cond_2f
    add-int v23, v32, v32

    div-int/lit8 v25, v5, 0x20

    add-int v25, v25, v23

    aget-object v0, v10, v25

    instance-of v7, v0, Ljava/lang/reflect/Field;

    if-eqz v7, :cond_30

    check-cast v0, Ljava/lang/reflect/Field;

    :goto_21
    move-object/from16 v25, v2

    move/from16 v30, v3

    goto :goto_22

    :cond_30
    check-cast v0, Ljava/lang/String;

    invoke-static {v11, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzn(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    aput-object v0, v10, v25

    goto :goto_21

    :goto_22
    invoke-virtual {v1, v0}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v2

    long-to-int v3, v2

    rem-int/lit8 v5, v5, 0x20

    move v7, v4

    move v2, v5

    move/from16 v0, v27

    const v29, 0xd800

    move v5, v3

    move/from16 v3, v30

    goto :goto_23

    :cond_31
    move-object/from16 v25, v2

    move/from16 v30, v3

    const v29, 0xd800

    move/from16 v0, v27

    const/4 v2, 0x0

    :goto_23
    add-int/lit8 v4, v9, 0x1

    aput v16, v12, v9

    add-int/lit8 v16, v9, 0x2

    move/from16 v27, v0

    and-int/lit16 v0, v15, 0x200

    if-eqz v0, :cond_32

    const/high16 v0, 0x20000000

    goto :goto_24

    :cond_32
    const/4 v0, 0x0

    :goto_24
    and-int/lit16 v15, v15, 0x100

    if-eqz v15, :cond_33

    const/high16 v15, 0x10000000

    goto :goto_25

    :cond_33
    const/4 v15, 0x0

    :goto_25
    if-eqz v27, :cond_34

    const/high16 v27, -0x80000000

    goto :goto_26

    :cond_34
    const/16 v27, 0x0

    :goto_26
    shl-int/lit8 v6, v6, 0x14

    or-int/2addr v0, v15

    or-int v0, v0, v27

    or-int/2addr v0, v6

    or-int/2addr v0, v3

    aput v0, v12, v4

    add-int/lit8 v9, v9, 0x3

    shl-int/lit8 v0, v2, 0x14

    or-int/2addr v0, v5

    aput v0, v12, v16

    move v5, v7

    move-object/from16 v2, v25

    move-object/from16 v0, v26

    move/from16 v16, v28

    move/from16 v6, v29

    move/from16 v3, v31

    move/from16 v4, v32

    const/4 v15, 0x3

    goto/16 :goto_b

    :cond_35
    move-object/from16 v26, v0

    new-instance v10, Lcom/google/android/gms/internal/ads/zziil;

    invoke-virtual/range {v26 .. v26}, Lcom/google/android/gms/internal/ads/zziiu;->zzb()Lcom/google/android/gms/internal/ads/zziii;

    move-result-object v15

    const/16 v16, 0x0

    move-object/from16 v20, p2

    move-object/from16 v21, p3

    move-object/from16 v22, p4

    move-object/from16 v23, p5

    move-object/from16 v24, p6

    move-object v11, v12

    move-object v12, v8

    invoke-direct/range {v10 .. v24}, Lcom/google/android/gms/internal/ads/zziil;-><init>([I[Ljava/lang/Object;IILcom/google/android/gms/internal/ads/zziii;Z[IIILcom/google/android/gms/internal/ads/zziio;Lcom/google/android/gms/internal/ads/zzihy;Lcom/google/android/gms/internal/ads/zzijk;Lcom/google/android/gms/internal/ads/zzign;Lcom/google/android/gms/internal/ads/zziie;)V

    return-object v10

    :cond_36
    check-cast v0, Lcom/google/android/gms/internal/ads/zzijf;

    const/4 v0, 0x0

    throw v0

    :cond_37
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode."

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private static zzn(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    .locals 6

    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception v0

    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    move-result-object v1

    array-length v2, v1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_1

    aget-object v4, v1, v3

    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    return-object v4

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    new-instance v2, Ljava/lang/RuntimeException;

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-static {v1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const/16 v3, 0xb

    invoke-static {v3, p1}, LMA2;->f(ILjava/lang/String;)I

    move-result v3

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v4

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    add-int/2addr v3, v4

    add-int/lit8 v3, v3, 0x1d

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v4

    new-instance v5, Ljava/lang/StringBuilder;

    add-int/2addr v3, v4

    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v3, "Field "

    const-string v4, " for "

    invoke-static {v5, v3, p1, v4, p0}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string p0, " not found. Known fields are "

    invoke-static {p0, v1, v5}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v2, p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2
.end method

.method private final zzo(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 5

    invoke-direct {p0, p2, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result v0

    const v1, 0xfffff

    and-int/2addr v0, v1

    sget-object v1, Lcom/google/android/gms/internal/ads/zziil;->zzb:Lsun/misc/Unsafe;

    int-to-long v2, v0

    invoke-virtual {v1, p2, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object p2

    invoke-direct {p0, p1, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v4

    if-nez v4, :cond_2

    invoke-static {v0}, Lcom/google/android/gms/internal/ads/zziil;->zzD(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    invoke-virtual {v1, p1, v2, v3, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-interface {p2}, Lcom/google/android/gms/internal/ads/zziiz;->zza()Ljava/lang/Object;

    move-result-object v4

    invoke-interface {p2, v4, v0}, Lcom/google/android/gms/internal/ads/zziiz;->zzd(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, p1, v2, v3, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :goto_0
    invoke-direct {p0, p1, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    return-void

    :cond_2
    invoke-virtual {v1, p1, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p3

    invoke-static {p3}, Lcom/google/android/gms/internal/ads/zziil;->zzD(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_3

    invoke-interface {p2}, Lcom/google/android/gms/internal/ads/zziiz;->zza()Ljava/lang/Object;

    move-result-object v4

    invoke-interface {p2, v4, p3}, Lcom/google/android/gms/internal/ads/zziiz;->zzd(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, p1, v2, v3, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    move-object p3, v4

    :cond_3
    invoke-interface {p2, p3, v0}, Lcom/google/android/gms/internal/ads/zziiz;->zzd(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :cond_4
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zziil;->zzc:[I

    new-instance v0, Ljava/lang/IllegalStateException;

    aget p1, p1, p3

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    const/16 p3, 0x26

    invoke-static {p1, p3}, LMA2;->a(II)I

    move-result p3

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    add-int/2addr p3, v1

    invoke-direct {v2, p3}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string p3, "Source subfield "

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " is present but null: "

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private final zzp(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 6

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zziil;->zzc:[I

    aget v1, v0, p3

    invoke-direct {p0, p2, v1, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v2

    if-nez v2, :cond_0

    return-void

    :cond_0
    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result v2

    const v3, 0xfffff

    and-int/2addr v2, v3

    sget-object v3, Lcom/google/android/gms/internal/ads/zziil;->zzb:Lsun/misc/Unsafe;

    int-to-long v4, v2

    invoke-virtual {v3, p2, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_4

    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object p2

    invoke-direct {p0, p1, v1, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-static {v2}, Lcom/google/android/gms/internal/ads/zziil;->zzD(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {v3, p1, v4, v5, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-interface {p2}, Lcom/google/android/gms/internal/ads/zziiz;->zza()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p2, v0, v2}, Lcom/google/android/gms/internal/ads/zziiz;->zzd(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, p1, v4, v5, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :goto_0
    invoke-direct {p0, p1, v1, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    return-void

    :cond_2
    invoke-virtual {v3, p1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p3

    invoke-static {p3}, Lcom/google/android/gms/internal/ads/zziil;->zzD(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    invoke-interface {p2}, Lcom/google/android/gms/internal/ads/zziiz;->zza()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p2, v0, p3}, Lcom/google/android/gms/internal/ads/zziiz;->zzd(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, p1, v4, v5, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    move-object p3, v0

    :cond_3
    invoke-interface {p2, p3, v2}, Lcom/google/android/gms/internal/ads/zziiz;->zzd(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    aget p3, v0, p3

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    const/16 v0, 0x26

    invoke-static {p3, v0}, LMA2;->a(II)I

    move-result v0

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    add-int/2addr v0, v1

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v0, "Source subfield "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, " is present but null: "

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final zzq(I)Lcom/google/android/gms/internal/ads/zziiz;
    .locals 3

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zziil;->zzd:[Ljava/lang/Object;

    div-int/lit8 p1, p1, 0x3

    add-int/2addr p1, p1

    aget-object v1, v0, p1

    check-cast v1, Lcom/google/android/gms/internal/ads/zziiz;

    if-eqz v1, :cond_0

    return-object v1

    :cond_0
    add-int/lit8 v1, p1, 0x1

    invoke-static {}, Lcom/google/android/gms/internal/ads/zziis;->zza()Lcom/google/android/gms/internal/ads/zziis;

    move-result-object v2

    aget-object v1, v0, v1

    check-cast v1, Ljava/lang/Class;

    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/zziis;->zzb(Ljava/lang/Class;)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v1

    aput-object v1, v0, p1

    return-object v1
.end method

.method private final zzr(I)Ljava/lang/Object;
    .locals 1

    div-int/lit8 p1, p1, 0x3

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zziil;->zzd:[Ljava/lang/Object;

    add-int/2addr p1, p1

    aget-object p1, v0, p1

    return-object p1
.end method

.method private final zzs(I)Lcom/google/android/gms/internal/ads/zzihi;
    .locals 1

    div-int/lit8 p1, p1, 0x3

    add-int/2addr p1, p1

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zziil;->zzd:[Ljava/lang/Object;

    add-int/lit8 p1, p1, 0x1

    aget-object p1, v0, p1

    check-cast p1, Lcom/google/android/gms/internal/ads/zzihi;

    return-object p1
.end method

.method private final zzt(Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 3

    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v0

    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result v1

    const v2, 0xfffff

    and-int/2addr v1, v2

    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result p2

    if-nez p2, :cond_0

    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/zziiz;->zza()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    int-to-long v1, v1

    sget-object p2, Lcom/google/android/gms/internal/ads/zziil;->zzb:Lsun/misc/Unsafe;

    invoke-virtual {p2, p1, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lcom/google/android/gms/internal/ads/zziil;->zzD(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    return-object p1

    :cond_1
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/zziiz;->zza()Ljava/lang/Object;

    move-result-object p2

    if-eqz p1, :cond_2

    invoke-interface {v0, p2, p1}, Lcom/google/android/gms/internal/ads/zziiz;->zzd(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_2
    return-object p2
.end method

.method private final zzu(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 3

    sget-object v0, Lcom/google/android/gms/internal/ads/zziil;->zzb:Lsun/misc/Unsafe;

    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result v1

    const v2, 0xfffff

    and-int/2addr v1, v2

    int-to-long v1, v1

    invoke-virtual {v0, p1, v1, v2, p3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    return-void
.end method

.method private final zzv(Ljava/lang/Object;II)Ljava/lang/Object;
    .locals 3

    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v0

    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result p2

    if-nez p2, :cond_0

    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/zziiz;->zza()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    sget-object p2, Lcom/google/android/gms/internal/ads/zziil;->zzb:Lsun/misc/Unsafe;

    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result p3

    const v1, 0xfffff

    and-int/2addr p3, v1

    int-to-long v1, p3

    invoke-virtual {p2, p1, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lcom/google/android/gms/internal/ads/zziil;->zzD(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    return-object p1

    :cond_1
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/zziiz;->zza()Ljava/lang/Object;

    move-result-object p2

    if-eqz p1, :cond_2

    invoke-interface {v0, p2, p1}, Lcom/google/android/gms/internal/ads/zziiz;->zzd(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_2
    return-object p2
.end method

.method private final zzw(Ljava/lang/Object;IILjava/lang/Object;)V
    .locals 3

    sget-object v0, Lcom/google/android/gms/internal/ads/zziil;->zzb:Lsun/misc/Unsafe;

    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result v1

    const v2, 0xfffff

    and-int/2addr v1, v2

    int-to-long v1, v1

    invoke-virtual {v0, p1, v1, v2, p4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    return-void
.end method

.method private final zzx(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/android/gms/internal/ads/zzijk;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget-object p4, p0, Lcom/google/android/gms/internal/ads/zziil;->zzc:[I

    aget p4, p4, p2

    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result v0

    const v1, 0xfffff

    and-int/2addr v0, v1

    int-to-long v0, v0

    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/ads/zziil;->zzs(I)Lcom/google/android/gms/internal/ads/zzihi;

    move-result-object v0

    if-nez v0, :cond_1

    :goto_0
    return-object p3

    :cond_1
    check-cast p1, Lcom/google/android/gms/internal/ads/zziid;

    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/ads/zziil;->zzr(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/google/android/gms/internal/ads/zziic;

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zziic;->zze()Lcom/google/android/gms/internal/ads/zziib;

    move-result-object p2

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-interface {v0, v2}, Lcom/google/android/gms/internal/ads/zzihi;->zza(I)Z

    move-result v2

    if-nez v2, :cond_2

    if-nez p3, :cond_3

    invoke-static {p5}, Lcom/google/android/gms/internal/ads/zzijm;->zzj(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/zzijl;

    move-result-object p3

    :cond_3
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zziic;->zzc(Lcom/google/android/gms/internal/ads/zziib;Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v2

    sget-object v3, Lcom/google/android/gms/internal/ads/zzifx;->zza:Lcom/google/android/gms/internal/ads/zzifx;

    new-array v3, v2, [B

    new-instance v4, Lcom/google/android/gms/internal/ads/zzigd;

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct {v4, v3, v5, v2, v6}, Lcom/google/android/gms/internal/ads/zzigd;-><init>([BIILcom/google/android/gms/internal/ads/zzige;)V

    :try_start_0
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v4, p2, v2, v1}, Lcom/google/android/gms/internal/ads/zziic;->zzb(Lcom/google/android/gms/internal/ads/zzigh;Lcom/google/android/gms/internal/ads/zziib;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-static {v4, v3}, Lcom/google/android/gms/internal/ads/zzift;->zza(Lcom/google/android/gms/internal/ads/zzigh;[B)Lcom/google/android/gms/internal/ads/zzifx;

    move-result-object v1

    move-object v2, p3

    check-cast v2, Lcom/google/android/gms/internal/ads/zzijl;

    shl-int/lit8 v3, p4, 0x3

    or-int/lit8 v3, v3, 0x2

    invoke-virtual {v2, v3, v1}, Lcom/google/android/gms/internal/ads/zzijl;->zzk(ILjava/lang/Object;)V

    invoke-interface {p1}, Ljava/util/Iterator;->remove()V

    goto :goto_1

    :catch_0
    move-exception p1

    new-instance p2, Ljava/lang/RuntimeException;

    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :cond_4
    return-object p3
.end method

.method private static zzy(Ljava/lang/Object;ILcom/google/android/gms/internal/ads/zziiz;)Z
    .locals 2

    const v0, 0xfffff

    and-int/2addr p1, v0

    int-to-long v0, p1

    invoke-static {p0, v0, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p0

    invoke-interface {p2, p0}, Lcom/google/android/gms/internal/ads/zziiz;->zzl(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method private final zzz(Ljava/lang/Object;ILcom/google/android/gms/internal/ads/zzigc;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    invoke-static {p2}, Lcom/google/android/gms/internal/ads/zziil;->zzC(I)Z

    move-result v0

    const v1, 0xfffff

    and-int/2addr p2, v1

    int-to-long v1, p2

    if-eqz v0, :cond_0

    invoke-virtual {p3}, Lcom/google/android/gms/internal/ads/zzigc;->zzn()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, v1, v2, p2}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    return-void

    :cond_0
    iget-boolean p2, p0, Lcom/google/android/gms/internal/ads/zziil;->zzi:Z

    if-eqz p2, :cond_1

    invoke-virtual {p3}, Lcom/google/android/gms/internal/ads/zzigc;->zzm()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, v1, v2, p2}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    return-void

    :cond_1
    invoke-virtual {p3}, Lcom/google/android/gms/internal/ads/zzigc;->zzq()Lcom/google/android/gms/internal/ads/zzifx;

    move-result-object p2

    invoke-static {p1, v1, v2, p2}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final zza()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zziil;->zzg:Lcom/google/android/gms/internal/ads/zziii;

    check-cast v0, Lcom/google/android/gms/internal/ads/zzihc;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzihc;->zzbg()Lcom/google/android/gms/internal/ads/zzihc;

    move-result-object v0

    return-object v0
.end method

.method public final zzb(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 6

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zziil;->zzc:[I

    array-length v2, v2

    const v3, 0xfffff

    if-ge v1, v2, :cond_3

    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result v2

    ushr-int/lit8 v4, v2, 0x14

    and-int/lit16 v4, v4, 0xff

    const/16 v5, 0x32

    if-le v4, v5, :cond_0

    const/16 v5, 0x45

    if-ge v4, v5, :cond_0

    goto/16 :goto_2

    :cond_0
    and-int/2addr v2, v3

    int-to-long v2, v2

    packed-switch v4, :pswitch_data_0

    goto/16 :goto_2

    :pswitch_0
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzM(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v4, v2}, Lcom/google/android/gms/internal/ads/zzija;->zzD(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    goto/16 :goto_2

    :pswitch_1
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v4, v2}, Lcom/google/android/gms/internal/ads/zzija;->zzD(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    goto :goto_1

    :pswitch_2
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v4, v2}, Lcom/google/android/gms/internal/ads/zzija;->zzD(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    :goto_1
    if-nez v2, :cond_1

    goto/16 :goto_3

    :pswitch_3
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v4, v2}, Lcom/google/android/gms/internal/ads/zzija;->zzD(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    goto/16 :goto_2

    :pswitch_4
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v2

    cmp-long v2, v4, v2

    if-nez v2, :cond_2

    goto/16 :goto_2

    :pswitch_5
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v2

    if-ne v4, v2, :cond_2

    goto/16 :goto_2

    :pswitch_6
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v2

    cmp-long v2, v4, v2

    if-nez v2, :cond_2

    goto/16 :goto_2

    :pswitch_7
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v2

    if-ne v4, v2, :cond_2

    goto/16 :goto_2

    :pswitch_8
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v2

    if-ne v4, v2, :cond_2

    goto/16 :goto_2

    :pswitch_9
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v2

    if-ne v4, v2, :cond_2

    goto/16 :goto_2

    :pswitch_a
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v4, v2}, Lcom/google/android/gms/internal/ads/zzija;->zzD(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    goto/16 :goto_2

    :pswitch_b
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v4, v2}, Lcom/google/android/gms/internal/ads/zzija;->zzD(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    goto/16 :goto_2

    :pswitch_c
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v4, v2}, Lcom/google/android/gms/internal/ads/zzija;->zzD(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    goto/16 :goto_2

    :pswitch_d
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzf(Ljava/lang/Object;J)Z

    move-result v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzf(Ljava/lang/Object;J)Z

    move-result v2

    if-ne v4, v2, :cond_2

    goto/16 :goto_2

    :pswitch_e
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v2

    if-ne v4, v2, :cond_2

    goto/16 :goto_2

    :pswitch_f
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v2

    cmp-long v2, v4, v2

    if-nez v2, :cond_2

    goto :goto_2

    :pswitch_10
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v2

    if-ne v4, v2, :cond_2

    goto :goto_2

    :pswitch_11
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v2

    cmp-long v2, v4, v2

    if-nez v2, :cond_2

    goto :goto_2

    :pswitch_12
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v2

    cmp-long v2, v4, v2

    if-nez v2, :cond_2

    goto :goto_2

    :pswitch_13
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzh(Ljava/lang/Object;J)F

    move-result v4

    invoke-static {v4}, Ljava/lang/Float;->floatToIntBits(F)I

    move-result v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzh(Ljava/lang/Object;J)F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    move-result v2

    if-ne v4, v2, :cond_2

    goto :goto_2

    :pswitch_14
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzH(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzj(Ljava/lang/Object;J)D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    move-result-wide v4

    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzj(Ljava/lang/Object;J)D

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Double;->doubleToLongBits(D)J

    move-result-wide v2

    cmp-long v2, v4, v2

    if-nez v2, :cond_2

    :cond_1
    :goto_2
    add-int/lit8 v1, v1, 0x3

    goto/16 :goto_0

    :cond_2
    :goto_3
    return v0

    :cond_3
    iget v1, p0, Lcom/google/android/gms/internal/ads/zziil;->zzl:I

    :goto_4
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zziil;->zzj:[I

    array-length v4, v2

    if-ge v1, v4, :cond_7

    aget v2, v2, v1

    invoke-direct {p0, p1, p2, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzM(Ljava/lang/Object;Ljava/lang/Object;I)Z

    move-result v4

    if-nez v4, :cond_4

    return v0

    :cond_4
    invoke-direct {p0, p1, v0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v4

    if-eqz v4, :cond_5

    goto :goto_5

    :cond_5
    invoke-direct {p0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result v2

    and-int/2addr v2, v3

    int-to-long v4, v2

    invoke-static {p1, v4, v5}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v2

    invoke-static {p2, v4, v5}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v2, v4}, Lcom/google/android/gms/internal/ads/zzija;->zzD(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    return v0

    :cond_6
    :goto_5
    add-int/lit8 v1, v1, 0x1

    goto :goto_4

    :cond_7
    move-object v1, p1

    check-cast v1, Lcom/google/android/gms/internal/ads/zzihc;

    iget-object v1, v1, Lcom/google/android/gms/internal/ads/zzihc;->zzt:Lcom/google/android/gms/internal/ads/zzijl;

    move-object v2, p2

    check-cast v2, Lcom/google/android/gms/internal/ads/zzihc;

    iget-object v2, v2, Lcom/google/android/gms/internal/ads/zzihc;->zzt:Lcom/google/android/gms/internal/ads/zzijl;

    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/zzijl;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    return v0

    :cond_8
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/zziil;->zzh:Z

    if-eqz v0, :cond_9

    check-cast p1, Lcom/google/android/gms/internal/ads/zzigy;

    iget-object p1, p1, Lcom/google/android/gms/internal/ads/zzigy;->zza:Lcom/google/android/gms/internal/ads/zzigr;

    check-cast p2, Lcom/google/android/gms/internal/ads/zzigy;

    iget-object p2, p2, Lcom/google/android/gms/internal/ads/zzigy;->zza:Lcom/google/android/gms/internal/ads/zzigr;

    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/ads/zzigr;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_9
    const/4 p1, 0x1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final zzc(Ljava/lang/Object;)I
    .locals 8

    const/4 v0, 0x0

    move v1, v0

    move v2, v1

    :goto_0
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/zziil;->zzc:[I

    array-length v3, v3

    const v4, 0xfffff

    if-ge v1, v3, :cond_3

    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result v3

    ushr-int/lit8 v5, v3, 0x14

    and-int/lit16 v5, v5, 0xff

    const/16 v6, 0x32

    if-le v5, v6, :cond_0

    const/16 v6, 0x45

    if-lt v5, v6, :cond_2

    :cond_0
    and-int/2addr v3, v4

    int-to-long v3, v3

    const/16 v6, 0x25

    const/16 v7, 0x20

    packed-switch v5, :pswitch_data_0

    goto/16 :goto_5

    :pswitch_0
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    :goto_1
    add-int/2addr v2, v3

    goto/16 :goto_5

    :pswitch_1
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_1

    :pswitch_2
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v6

    :cond_1
    :goto_2
    add-int/2addr v2, v6

    goto/16 :goto_5

    :pswitch_3
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v3

    sget-object v5, Lcom/google/android/gms/internal/ads/zzihp;->zza:[B

    :goto_3
    ushr-long v5, v3, v7

    xor-long/2addr v3, v5

    long-to-int v3, v3

    :goto_4
    add-int/2addr v2, v3

    goto/16 :goto_5

    :pswitch_4
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v3

    goto :goto_4

    :pswitch_5
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v3

    sget-object v5, Lcom/google/android/gms/internal/ads/zzihp;->zza:[B

    goto :goto_3

    :pswitch_6
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v3

    goto :goto_4

    :pswitch_7
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v3

    goto :goto_4

    :pswitch_8
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v3

    goto :goto_4

    :pswitch_9
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_1

    :pswitch_a
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v6

    goto :goto_2

    :pswitch_b
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v3

    goto :goto_1

    :pswitch_c
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzf(Ljava/lang/Object;J)Z

    move-result v3

    invoke-static {v3}, Lcom/google/android/gms/internal/ads/zzihp;->zzb(Z)I

    move-result v3

    goto/16 :goto_1

    :pswitch_d
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v3

    goto :goto_4

    :pswitch_e
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v3

    sget-object v5, Lcom/google/android/gms/internal/ads/zzihp;->zza:[B

    goto :goto_3

    :pswitch_f
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v3

    goto :goto_4

    :pswitch_10
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v3

    sget-object v5, Lcom/google/android/gms/internal/ads/zzihp;->zza:[B

    goto :goto_3

    :pswitch_11
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v3

    sget-object v5, Lcom/google/android/gms/internal/ads/zzihp;->zza:[B

    goto/16 :goto_3

    :pswitch_12
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzh(Ljava/lang/Object;J)F

    move-result v3

    invoke-static {v3}, Ljava/lang/Float;->floatToIntBits(F)I

    move-result v3

    goto/16 :goto_1

    :pswitch_13
    mul-int/lit8 v2, v2, 0x35

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzj(Ljava/lang/Object;J)D

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    move-result-wide v3

    sget-object v5, Lcom/google/android/gms/internal/ads/zzihp;->zza:[B

    goto/16 :goto_3

    :cond_2
    :goto_5
    add-int/lit8 v1, v1, 0x3

    goto/16 :goto_0

    :cond_3
    iget v1, p0, Lcom/google/android/gms/internal/ads/zziil;->zzl:I

    :goto_6
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/zziil;->zzj:[I

    array-length v5, v3

    if-ge v1, v5, :cond_5

    aget v3, v3, v1

    invoke-direct {p0, p1, v0, v3}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-nez v5, :cond_4

    mul-int/lit8 v2, v2, 0x35

    invoke-direct {p0, v3}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result v3

    and-int/2addr v3, v4

    int-to-long v5, v3

    invoke-static {p1, v5, v6}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    add-int/2addr v3, v2

    move v2, v3

    :cond_4
    add-int/lit8 v1, v1, 0x1

    goto :goto_6

    :cond_5
    mul-int/lit8 v2, v2, 0x35

    move-object v0, p1

    check-cast v0, Lcom/google/android/gms/internal/ads/zzihc;

    iget-object v0, v0, Lcom/google/android/gms/internal/ads/zzihc;->zzt:Lcom/google/android/gms/internal/ads/zzijl;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzijl;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    iget-boolean v1, p0, Lcom/google/android/gms/internal/ads/zziil;->zzh:Z

    if-eqz v1, :cond_6

    mul-int/lit8 v0, v0, 0x35

    check-cast p1, Lcom/google/android/gms/internal/ads/zzigy;

    iget-object p1, p1, Lcom/google/android/gms/internal/ads/zzigy;->zza:Lcom/google/android/gms/internal/ads/zzigr;

    iget-object p1, p1, Lcom/google/android/gms/internal/ads/zzigr;->zza:Lcom/google/android/gms/internal/ads/zzije;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzije;->hashCode()I

    move-result p1

    add-int/2addr v0, p1

    :cond_6
    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final zzd(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 8

    invoke-static {p1}, Lcom/google/android/gms/internal/ads/zziil;->zzE(Ljava/lang/Object;)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zziil;->zzc:[I

    array-length v2, v1

    if-ge v0, v2, :cond_4

    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result v2

    const v3, 0xfffff

    and-int/2addr v3, v2

    ushr-int/lit8 v2, v2, 0x14

    aget v1, v1, v0

    and-int/lit16 v2, v2, 0xff

    int-to-long v3, v3

    packed-switch v2, :pswitch_data_0

    goto/16 :goto_2

    :pswitch_0
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzp(Ljava/lang/Object;Ljava/lang/Object;I)V

    goto/16 :goto_2

    :pswitch_1
    invoke-direct {p0, p2, v1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v2

    invoke-static {p1, v3, v4, v2}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, p1, v1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_2

    :pswitch_2
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzp(Ljava/lang/Object;Ljava/lang/Object;I)V

    goto/16 :goto_2

    :pswitch_3
    invoke-direct {p0, p2, v1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v2

    invoke-static {p1, v3, v4, v2}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, p1, v1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_2

    :pswitch_4
    sget v1, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v1

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/google/android/gms/internal/ads/zziie;->zzb(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    goto/16 :goto_2

    :pswitch_5
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/android/gms/internal/ads/zziho;

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/google/android/gms/internal/ads/zziho;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v5

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v6

    if-lez v5, :cond_1

    if-lez v6, :cond_1

    invoke-interface {v1}, Lcom/google/android/gms/internal/ads/zziho;->zza()Z

    move-result v7

    if-nez v7, :cond_0

    add-int/2addr v6, v5

    invoke-interface {v1, v6}, Lcom/google/android/gms/internal/ads/zziho;->zzh(I)Lcom/google/android/gms/internal/ads/zziho;

    move-result-object v1

    :cond_0
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1
    if-gtz v5, :cond_2

    goto :goto_1

    :cond_2
    move-object v2, v1

    :goto_1
    invoke-static {p1, v3, v4, v2}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    goto/16 :goto_2

    :pswitch_6
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzo(Ljava/lang/Object;Ljava/lang/Object;I)V

    goto/16 :goto_2

    :pswitch_7
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v1

    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/android/gms/internal/ads/zzijr;->zze(Ljava/lang/Object;JJ)V

    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_2

    :pswitch_8
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v1

    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzc(Ljava/lang/Object;JI)V

    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_2

    :pswitch_9
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v1

    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/android/gms/internal/ads/zzijr;->zze(Ljava/lang/Object;JJ)V

    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_2

    :pswitch_a
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v1

    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzc(Ljava/lang/Object;JI)V

    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_2

    :pswitch_b
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v1

    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzc(Ljava/lang/Object;JI)V

    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_2

    :pswitch_c
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v1

    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzc(Ljava/lang/Object;JI)V

    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_2

    :pswitch_d
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v1

    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_2

    :pswitch_e
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzo(Ljava/lang/Object;Ljava/lang/Object;I)V

    goto/16 :goto_2

    :pswitch_f
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v1

    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_2

    :pswitch_10
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzf(Ljava/lang/Object;J)Z

    move-result v1

    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzg(Ljava/lang/Object;JZ)V

    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_2

    :pswitch_11
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v1

    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzc(Ljava/lang/Object;JI)V

    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto :goto_2

    :pswitch_12
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v1

    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/android/gms/internal/ads/zzijr;->zze(Ljava/lang/Object;JJ)V

    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto :goto_2

    :pswitch_13
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzb(Ljava/lang/Object;J)I

    move-result v1

    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzc(Ljava/lang/Object;JI)V

    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto :goto_2

    :pswitch_14
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v1

    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/android/gms/internal/ads/zzijr;->zze(Ljava/lang/Object;JJ)V

    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto :goto_2

    :pswitch_15
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzd(Ljava/lang/Object;J)J

    move-result-wide v1

    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/android/gms/internal/ads/zzijr;->zze(Ljava/lang/Object;JJ)V

    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto :goto_2

    :pswitch_16
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzh(Ljava/lang/Object;J)F

    move-result v1

    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzi(Ljava/lang/Object;JF)V

    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto :goto_2

    :pswitch_17
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzj(Ljava/lang/Object;J)D

    move-result-wide v1

    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/android/gms/internal/ads/zzijr;->zzk(Ljava/lang/Object;JD)V

    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    :cond_3
    :goto_2
    add-int/lit8 v0, v0, 0x3

    goto/16 :goto_0

    :cond_4
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zziil;->zzm:Lcom/google/android/gms/internal/ads/zzijk;

    invoke-static {v0, p1, p2}, Lcom/google/android/gms/internal/ads/zzija;->zzF(Lcom/google/android/gms/internal/ads/zzijk;Ljava/lang/Object;Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/zziil;->zzh:Z

    if-eqz v0, :cond_5

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zziil;->zzn:Lcom/google/android/gms/internal/ads/zzign;

    invoke-static {v0, p1, p2}, Lcom/google/android/gms/internal/ads/zzija;->zzE(Lcom/google/android/gms/internal/ads/zzign;Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_5
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final zze(Ljava/lang/Object;)I
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    sget-object v6, Lcom/google/android/gms/internal/ads/zziil;->zzb:Lsun/misc/Unsafe;

    const/4 v7, 0x0

    const v8, 0xfffff

    move v2, v7

    move v4, v2

    move v9, v4

    move v3, v8

    :goto_0
    iget-object v5, v0, Lcom/google/android/gms/internal/ads/zziil;->zzc:[I

    array-length v10, v5

    if-ge v2, v10, :cond_1c

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result v10

    ushr-int/lit8 v11, v10, 0x14

    aget v12, v5, v2

    add-int/lit8 v13, v2, 0x2

    aget v5, v5, v13

    and-int v13, v5, v8

    and-int/lit16 v11, v11, 0xff

    const/16 v14, 0x11

    const/4 v15, 0x1

    if-gt v11, v14, :cond_2

    if-eq v13, v3, :cond_1

    if-ne v13, v8, :cond_0

    move v4, v7

    goto :goto_1

    :cond_0
    int-to-long v3, v13

    invoke-virtual {v6, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v3

    move v4, v3

    :goto_1
    move v3, v13

    :cond_1
    ushr-int/lit8 v5, v5, 0x14

    shl-int v5, v15, v5

    goto :goto_2

    :cond_2
    move v5, v7

    :goto_2
    and-int/2addr v10, v8

    sget-object v13, Lcom/google/android/gms/internal/ads/zzigs;->zzJ:Lcom/google/android/gms/internal/ads/zzigs;

    invoke-virtual {v13}, Lcom/google/android/gms/internal/ads/zzigs;->zza()I

    move-result v13

    if-lt v11, v13, :cond_3

    sget-object v13, Lcom/google/android/gms/internal/ads/zzigs;->zzW:Lcom/google/android/gms/internal/ads/zzigs;

    invoke-virtual {v13}, Lcom/google/android/gms/internal/ads/zzigs;->zza()I

    :cond_3
    int-to-long v13, v10

    const/16 v8, 0x160

    const/16 v16, 0x3f

    const/16 v10, 0x9

    packed-switch v11, :pswitch_data_0

    goto/16 :goto_24

    :pswitch_0
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/android/gms/internal/ads/zziii;

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v8

    invoke-static {v12, v5, v8}, Lcom/google/android/gms/internal/ads/zzija;->zzB(ILcom/google/android/gms/internal/ads/zziii;Lcom/google/android/gms/internal/ads/zziiz;)I

    move-result v5

    :goto_3
    add-int/2addr v9, v5

    goto/16 :goto_24

    :pswitch_1
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v5, v12, 0x3

    invoke-static {v1, v13, v14}, Lcom/google/android/gms/internal/ads/zziil;->zzG(Ljava/lang/Object;J)J

    move-result-wide v11

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v5

    mul-int/2addr v5, v10

    add-long v13, v11, v11

    shr-long v11, v11, v16

    xor-long/2addr v11, v13

    invoke-static {v11, v12}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v11

    :goto_4
    mul-int/2addr v11, v10

    sub-int/2addr v8, v5

    ushr-int/lit8 v5, v8, 0x6

    rsub-int v8, v11, 0x280

    :goto_5
    ushr-int/lit8 v8, v8, 0x6

    add-int/2addr v5, v8

    :goto_6
    add-int/2addr v9, v5

    goto/16 :goto_24

    :pswitch_2
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v5, v12, 0x3

    invoke-static {v1, v13, v14}, Lcom/google/android/gms/internal/ads/zziil;->zzF(Ljava/lang/Object;J)I

    move-result v11

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v5

    mul-int/2addr v5, v10

    add-int v12, v11, v11

    shr-int/lit8 v11, v11, 0x1f

    xor-int/2addr v11, v12

    invoke-static {v11}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v11

    :goto_7
    mul-int/2addr v11, v10

    rsub-int v5, v5, 0x160

    ushr-int/lit8 v5, v5, 0x6

    sub-int/2addr v8, v11

    goto :goto_5

    :pswitch_3
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v5, v12, 0x3

    invoke-static {v5, v10, v8}, Lvk;->a(III)I

    move-result v5

    :goto_8
    ushr-int/lit8 v5, v5, 0x6

    add-int/lit8 v5, v5, 0x8

    goto :goto_6

    :pswitch_4
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v5, v12, 0x3

    invoke-static {v5, v10, v8}, Lvk;->a(III)I

    move-result v5

    :goto_9
    ushr-int/lit8 v5, v5, 0x6

    add-int/lit8 v5, v5, 0x4

    goto :goto_6

    :pswitch_5
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v5, v12, 0x3

    invoke-static {v1, v13, v14}, Lcom/google/android/gms/internal/ads/zziil;->zzF(Ljava/lang/Object;J)I

    move-result v11

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v5

    mul-int/2addr v5, v10

    int-to-long v11, v11

    invoke-static {v11, v12}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v11

    goto :goto_4

    :pswitch_6
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v5, v12, 0x3

    invoke-static {v1, v13, v14}, Lcom/google/android/gms/internal/ads/zziil;->zzF(Ljava/lang/Object;J)I

    move-result v11

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v5

    mul-int/2addr v5, v10

    invoke-static {v11}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v11

    goto :goto_7

    :pswitch_7
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v5, v12, 0x3

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/google/android/gms/internal/ads/zzifx;

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v5

    mul-int/2addr v5, v10

    invoke-virtual {v11}, Lcom/google/android/gms/internal/ads/zzifx;->zzb()I

    move-result v11

    invoke-static {v11, v10, v8}, Lvk;->a(III)I

    move-result v10

    :goto_a
    ushr-int/lit8 v10, v10, 0x6

    add-int/2addr v10, v11

    sub-int/2addr v8, v5

    ushr-int/lit8 v5, v8, 0x6

    add-int/2addr v5, v10

    goto/16 :goto_6

    :pswitch_8
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v5, v12, 0x3

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v11

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v12

    sget v13, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    check-cast v11, Lcom/google/android/gms/internal/ads/zzifg;

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v5

    mul-int/2addr v5, v10

    invoke-virtual {v11, v12}, Lcom/google/android/gms/internal/ads/zzifg;->zzaT(Lcom/google/android/gms/internal/ads/zziiz;)I

    move-result v11

    invoke-static {v11, v10, v8}, Lvk;->a(III)I

    move-result v10

    goto :goto_a

    :pswitch_9
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v5, v12, 0x3

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v11

    instance-of v12, v11, Lcom/google/android/gms/internal/ads/zzifx;

    if-eqz v12, :cond_4

    check-cast v11, Lcom/google/android/gms/internal/ads/zzifx;

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v5

    mul-int/2addr v5, v10

    invoke-virtual {v11}, Lcom/google/android/gms/internal/ads/zzifx;->zzb()I

    move-result v11

    invoke-static {v11, v10, v8}, Lvk;->a(III)I

    move-result v10

    goto :goto_a

    :cond_4
    check-cast v11, Ljava/lang/String;

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v5

    mul-int/2addr v5, v10

    invoke-static {v11}, Lcom/google/android/gms/internal/ads/zzijw;->zzc(Ljava/lang/String;)I

    move-result v11

    invoke-static {v11, v10, v8}, Lvk;->a(III)I

    move-result v10

    goto :goto_a

    :pswitch_a
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v5, v12, 0x3

    invoke-static {v5, v10, v8}, Lvk;->a(III)I

    move-result v5

    ushr-int/lit8 v5, v5, 0x6

    add-int/2addr v5, v15

    goto/16 :goto_6

    :pswitch_b
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v5, v12, 0x3

    invoke-static {v5, v10, v8}, Lvk;->a(III)I

    move-result v5

    goto/16 :goto_9

    :pswitch_c
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v5, v12, 0x3

    invoke-static {v5, v10, v8}, Lvk;->a(III)I

    move-result v5

    goto/16 :goto_8

    :pswitch_d
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v5, v12, 0x3

    invoke-static {v1, v13, v14}, Lcom/google/android/gms/internal/ads/zziil;->zzF(Ljava/lang/Object;J)I

    move-result v11

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v5

    mul-int/2addr v5, v10

    int-to-long v11, v11

    invoke-static {v11, v12}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v11

    goto/16 :goto_4

    :pswitch_e
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v5, v12, 0x3

    invoke-static {v1, v13, v14}, Lcom/google/android/gms/internal/ads/zziil;->zzG(Ljava/lang/Object;J)J

    move-result-wide v11

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v5

    mul-int/2addr v5, v10

    invoke-static {v11, v12}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v11

    goto/16 :goto_4

    :pswitch_f
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v5, v12, 0x3

    invoke-static {v1, v13, v14}, Lcom/google/android/gms/internal/ads/zziil;->zzG(Ljava/lang/Object;J)J

    move-result-wide v11

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v5

    mul-int/2addr v5, v10

    invoke-static {v11, v12}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v11

    goto/16 :goto_4

    :pswitch_10
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v5, v12, 0x3

    invoke-static {v5, v10, v8}, Lvk;->a(III)I

    move-result v5

    goto/16 :goto_9

    :pswitch_11
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v5, v12, 0x3

    invoke-static {v5, v10, v8}, Lvk;->a(III)I

    move-result v5

    goto/16 :goto_8

    :pswitch_12
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzr(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v5, Lcom/google/android/gms/internal/ads/zziid;

    check-cast v8, Lcom/google/android/gms/internal/ads/zziic;

    invoke-virtual {v5}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_5

    move v10, v7

    goto :goto_c

    :cond_5
    invoke-virtual {v5}, Lcom/google/android/gms/internal/ads/zziid;->entrySet()Ljava/util/Set;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v5

    move v10, v7

    :goto_b
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_6

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/Map$Entry;

    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v13

    invoke-interface {v11}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v11

    invoke-virtual {v8, v12, v13, v11}, Lcom/google/android/gms/internal/ads/zziic;->zzd(ILjava/lang/Object;Ljava/lang/Object;)I

    move-result v11

    add-int/2addr v10, v11

    goto :goto_b

    :cond_6
    :goto_c
    add-int/2addr v9, v10

    goto/16 :goto_24

    :pswitch_13
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v8

    sget v10, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v10

    if-nez v10, :cond_7

    move v13, v7

    goto :goto_e

    :cond_7
    move v11, v7

    move v13, v11

    :goto_d
    if-ge v11, v10, :cond_8

    invoke-interface {v5, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lcom/google/android/gms/internal/ads/zziii;

    invoke-static {v12, v14, v8}, Lcom/google/android/gms/internal/ads/zzija;->zzB(ILcom/google/android/gms/internal/ads/zziii;Lcom/google/android/gms/internal/ads/zziiz;)I

    move-result v14

    add-int/2addr v13, v14

    add-int/lit8 v11, v11, 0x1

    goto :goto_d

    :cond_8
    :goto_e
    add-int/2addr v9, v13

    goto/16 :goto_24

    :pswitch_14
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v5}, Lcom/google/android/gms/internal/ads/zzija;->zzu(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_1b

    shl-int/lit8 v11, v12, 0x3

    invoke-static {v11}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v11

    mul-int/2addr v11, v10

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v12

    mul-int/2addr v12, v10

    rsub-int v10, v11, 0x160

    ushr-int/lit8 v10, v10, 0x6

    sub-int/2addr v8, v12

    ushr-int/lit8 v8, v8, 0x6

    invoke-static {v10, v8, v5, v9}, LLz;->y(IIII)I

    move-result v9

    goto/16 :goto_24

    :pswitch_15
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v5}, Lcom/google/android/gms/internal/ads/zzija;->zzy(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_1b

    shl-int/lit8 v11, v12, 0x3

    invoke-static {v11}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v11

    mul-int/2addr v11, v10

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v12

    mul-int/2addr v12, v10

    rsub-int v10, v11, 0x160

    ushr-int/lit8 v10, v10, 0x6

    sub-int/2addr v8, v12

    ushr-int/lit8 v8, v8, 0x6

    invoke-static {v10, v8, v5, v9}, LLz;->y(IIII)I

    move-result v9

    goto/16 :goto_24

    :pswitch_16
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget v11, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    mul-int/lit8 v5, v5, 0x8

    if-lez v5, :cond_1b

    shl-int/lit8 v11, v12, 0x3

    invoke-static {v11}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v11

    mul-int/2addr v11, v10

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v12

    mul-int/2addr v12, v10

    rsub-int v10, v11, 0x160

    ushr-int/lit8 v10, v10, 0x6

    sub-int/2addr v8, v12

    ushr-int/lit8 v8, v8, 0x6

    invoke-static {v10, v8, v5, v9}, LLz;->y(IIII)I

    move-result v9

    goto/16 :goto_24

    :pswitch_17
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget v11, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    mul-int/lit8 v5, v5, 0x4

    if-lez v5, :cond_1b

    shl-int/lit8 v11, v12, 0x3

    invoke-static {v11}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v11

    mul-int/2addr v11, v10

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v12

    mul-int/2addr v12, v10

    rsub-int v10, v11, 0x160

    ushr-int/lit8 v10, v10, 0x6

    sub-int/2addr v8, v12

    ushr-int/lit8 v8, v8, 0x6

    invoke-static {v10, v8, v5, v9}, LLz;->y(IIII)I

    move-result v9

    goto/16 :goto_24

    :pswitch_18
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v5}, Lcom/google/android/gms/internal/ads/zzija;->zzv(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_1b

    shl-int/lit8 v11, v12, 0x3

    invoke-static {v11}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v11

    mul-int/2addr v11, v10

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v12

    mul-int/2addr v12, v10

    rsub-int v10, v11, 0x160

    ushr-int/lit8 v10, v10, 0x6

    sub-int/2addr v8, v12

    ushr-int/lit8 v8, v8, 0x6

    invoke-static {v10, v8, v5, v9}, LLz;->y(IIII)I

    move-result v9

    goto/16 :goto_24

    :pswitch_19
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v5}, Lcom/google/android/gms/internal/ads/zzija;->zzx(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_1b

    shl-int/lit8 v11, v12, 0x3

    invoke-static {v11}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v11

    mul-int/2addr v11, v10

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v12

    mul-int/2addr v12, v10

    rsub-int v10, v11, 0x160

    ushr-int/lit8 v10, v10, 0x6

    sub-int/2addr v8, v12

    ushr-int/lit8 v8, v8, 0x6

    invoke-static {v10, v8, v5, v9}, LLz;->y(IIII)I

    move-result v9

    goto/16 :goto_24

    :pswitch_1a
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget v11, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    if-lez v5, :cond_1b

    shl-int/lit8 v11, v12, 0x3

    invoke-static {v11}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v11

    mul-int/2addr v11, v10

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v12

    mul-int/2addr v12, v10

    rsub-int v10, v11, 0x160

    ushr-int/lit8 v10, v10, 0x6

    sub-int/2addr v8, v12

    ushr-int/lit8 v8, v8, 0x6

    invoke-static {v10, v8, v5, v9}, LLz;->y(IIII)I

    move-result v9

    goto/16 :goto_24

    :pswitch_1b
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget v11, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    mul-int/lit8 v5, v5, 0x4

    if-lez v5, :cond_1b

    shl-int/lit8 v11, v12, 0x3

    invoke-static {v11}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v11

    mul-int/2addr v11, v10

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v12

    mul-int/2addr v12, v10

    rsub-int v10, v11, 0x160

    ushr-int/lit8 v10, v10, 0x6

    sub-int/2addr v8, v12

    ushr-int/lit8 v8, v8, 0x6

    invoke-static {v10, v8, v5, v9}, LLz;->y(IIII)I

    move-result v9

    goto/16 :goto_24

    :pswitch_1c
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget v11, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    mul-int/lit8 v5, v5, 0x8

    if-lez v5, :cond_1b

    shl-int/lit8 v11, v12, 0x3

    invoke-static {v11}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v11

    mul-int/2addr v11, v10

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v12

    mul-int/2addr v12, v10

    rsub-int v10, v11, 0x160

    ushr-int/lit8 v10, v10, 0x6

    sub-int/2addr v8, v12

    ushr-int/lit8 v8, v8, 0x6

    invoke-static {v10, v8, v5, v9}, LLz;->y(IIII)I

    move-result v9

    goto/16 :goto_24

    :pswitch_1d
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v5}, Lcom/google/android/gms/internal/ads/zzija;->zzw(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_1b

    shl-int/lit8 v11, v12, 0x3

    invoke-static {v11}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v11

    mul-int/2addr v11, v10

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v12

    mul-int/2addr v12, v10

    rsub-int v10, v11, 0x160

    ushr-int/lit8 v10, v10, 0x6

    sub-int/2addr v8, v12

    ushr-int/lit8 v8, v8, 0x6

    invoke-static {v10, v8, v5, v9}, LLz;->y(IIII)I

    move-result v9

    goto/16 :goto_24

    :pswitch_1e
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v5}, Lcom/google/android/gms/internal/ads/zzija;->zzt(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_1b

    shl-int/lit8 v11, v12, 0x3

    invoke-static {v11}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v11

    mul-int/2addr v11, v10

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v12

    mul-int/2addr v12, v10

    rsub-int v10, v11, 0x160

    ushr-int/lit8 v10, v10, 0x6

    sub-int/2addr v8, v12

    ushr-int/lit8 v8, v8, 0x6

    invoke-static {v10, v8, v5, v9}, LLz;->y(IIII)I

    move-result v9

    goto/16 :goto_24

    :pswitch_1f
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v5}, Lcom/google/android/gms/internal/ads/zzija;->zzs(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_1b

    shl-int/lit8 v11, v12, 0x3

    invoke-static {v11}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v11

    mul-int/2addr v11, v10

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v12

    mul-int/2addr v12, v10

    rsub-int v10, v11, 0x160

    ushr-int/lit8 v10, v10, 0x6

    sub-int/2addr v8, v12

    ushr-int/lit8 v8, v8, 0x6

    invoke-static {v10, v8, v5, v9}, LLz;->y(IIII)I

    move-result v9

    goto/16 :goto_24

    :pswitch_20
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget v11, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    mul-int/lit8 v5, v5, 0x4

    if-lez v5, :cond_1b

    shl-int/lit8 v11, v12, 0x3

    invoke-static {v11}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v11

    mul-int/2addr v11, v10

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v12

    mul-int/2addr v12, v10

    rsub-int v10, v11, 0x160

    ushr-int/lit8 v10, v10, 0x6

    sub-int/2addr v8, v12

    ushr-int/lit8 v8, v8, 0x6

    invoke-static {v10, v8, v5, v9}, LLz;->y(IIII)I

    move-result v9

    goto/16 :goto_24

    :pswitch_21
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget v11, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    mul-int/lit8 v5, v5, 0x8

    if-lez v5, :cond_1b

    shl-int/lit8 v11, v12, 0x3

    invoke-static {v11}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v11

    mul-int/2addr v11, v10

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v12

    mul-int/2addr v12, v10

    rsub-int v10, v11, 0x160

    ushr-int/lit8 v10, v10, 0x6

    sub-int/2addr v8, v12

    ushr-int/lit8 v8, v8, 0x6

    invoke-static {v10, v8, v5, v9}, LLz;->y(IIII)I

    move-result v9

    goto/16 :goto_24

    :pswitch_22
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget v11, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v11

    if-nez v11, :cond_9

    :goto_f
    move v11, v7

    goto :goto_11

    :cond_9
    shl-int/lit8 v12, v12, 0x3

    invoke-static {v5}, Lcom/google/android/gms/internal/ads/zzija;->zzu(Ljava/util/List;)I

    move-result v5

    invoke-static {v12, v10, v8}, Lvk;->a(III)I

    move-result v8

    :goto_10
    ushr-int/lit8 v8, v8, 0x6

    mul-int/2addr v11, v8

    add-int/2addr v11, v5

    :cond_a
    :goto_11
    add-int/2addr v9, v11

    goto/16 :goto_24

    :pswitch_23
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget v11, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v11

    if-nez v11, :cond_b

    goto :goto_f

    :cond_b
    shl-int/lit8 v12, v12, 0x3

    invoke-static {v5}, Lcom/google/android/gms/internal/ads/zzija;->zzy(Ljava/util/List;)I

    move-result v5

    invoke-static {v12, v10, v8}, Lvk;->a(III)I

    move-result v8

    goto :goto_10

    :pswitch_24
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v12, v5, v7}, Lcom/google/android/gms/internal/ads/zzija;->zzA(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_3

    :pswitch_25
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v12, v5, v7}, Lcom/google/android/gms/internal/ads/zzija;->zzz(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_3

    :pswitch_26
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget v11, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v11

    if-nez v11, :cond_c

    goto :goto_f

    :cond_c
    shl-int/lit8 v12, v12, 0x3

    invoke-static {v5}, Lcom/google/android/gms/internal/ads/zzija;->zzv(Ljava/util/List;)I

    move-result v5

    invoke-static {v12, v10, v8}, Lvk;->a(III)I

    move-result v8

    goto :goto_10

    :pswitch_27
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget v11, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v11

    if-nez v11, :cond_d

    goto :goto_f

    :cond_d
    shl-int/lit8 v12, v12, 0x3

    invoke-static {v5}, Lcom/google/android/gms/internal/ads/zzija;->zzx(Ljava/util/List;)I

    move-result v5

    invoke-static {v12, v10, v8}, Lvk;->a(III)I

    move-result v8

    goto :goto_10

    :pswitch_28
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget v11, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v11

    if-nez v11, :cond_e

    goto/16 :goto_f

    :cond_e
    shl-int/lit8 v12, v12, 0x3

    invoke-static {v12, v10, v8}, Lvk;->a(III)I

    move-result v12

    ushr-int/lit8 v12, v12, 0x6

    mul-int/2addr v11, v12

    move v12, v7

    :goto_12
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v13

    if-ge v12, v13, :cond_a

    invoke-interface {v5, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lcom/google/android/gms/internal/ads/zzifx;

    invoke-virtual {v13}, Lcom/google/android/gms/internal/ads/zzifx;->zzb()I

    move-result v13

    invoke-static {v13, v10, v8}, Lvk;->a(III)I

    move-result v14

    ushr-int/lit8 v14, v14, 0x6

    add-int/2addr v14, v13

    add-int/2addr v11, v14

    add-int/lit8 v12, v12, 0x1

    goto :goto_12

    :pswitch_29
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v11

    sget v13, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v13

    if-nez v13, :cond_f

    :goto_13
    move v12, v7

    goto :goto_15

    :cond_f
    shl-int/lit8 v12, v12, 0x3

    invoke-static {v12, v10, v8}, Lvk;->a(III)I

    move-result v12

    ushr-int/lit8 v12, v12, 0x6

    mul-int/2addr v12, v13

    move v14, v7

    :goto_14
    if-ge v14, v13, :cond_10

    invoke-interface {v5, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lcom/google/android/gms/internal/ads/zzifg;

    invoke-virtual {v15, v11}, Lcom/google/android/gms/internal/ads/zzifg;->zzaT(Lcom/google/android/gms/internal/ads/zziiz;)I

    move-result v15

    invoke-static {v15, v10, v8}, Lvk;->a(III)I

    move-result v16

    ushr-int/lit8 v16, v16, 0x6

    add-int v16, v16, v15

    add-int v12, v16, v12

    add-int/lit8 v14, v14, 0x1

    goto :goto_14

    :cond_10
    :goto_15
    add-int/2addr v9, v12

    goto/16 :goto_24

    :pswitch_2a
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget v11, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v11

    if-nez v11, :cond_11

    goto :goto_13

    :cond_11
    shl-int/lit8 v12, v12, 0x3

    invoke-static {v12}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v12

    mul-int/2addr v12, v10

    instance-of v13, v5, Lcom/google/android/gms/internal/ads/zzihx;

    rsub-int v12, v12, 0x160

    ushr-int/lit8 v12, v12, 0x6

    mul-int/2addr v12, v11

    if-eqz v13, :cond_13

    check-cast v5, Lcom/google/android/gms/internal/ads/zzihx;

    move v13, v7

    :goto_16
    if-ge v13, v11, :cond_10

    invoke-interface {v5}, Lcom/google/android/gms/internal/ads/zzihx;->zzc()Ljava/lang/Object;

    move-result-object v14

    instance-of v15, v14, Lcom/google/android/gms/internal/ads/zzifx;

    if-eqz v15, :cond_12

    check-cast v14, Lcom/google/android/gms/internal/ads/zzifx;

    invoke-virtual {v14}, Lcom/google/android/gms/internal/ads/zzifx;->zzb()I

    move-result v14

    invoke-static {v14, v10, v8}, Lvk;->a(III)I

    move-result v15

    :goto_17
    ushr-int/lit8 v15, v15, 0x6

    add-int/2addr v15, v14

    add-int/2addr v15, v12

    move v12, v15

    goto :goto_18

    :cond_12
    check-cast v14, Ljava/lang/String;

    invoke-static {v14}, Lcom/google/android/gms/internal/ads/zzijw;->zzc(Ljava/lang/String;)I

    move-result v14

    invoke-static {v14, v10, v8}, Lvk;->a(III)I

    move-result v15

    goto :goto_17

    :goto_18
    add-int/lit8 v13, v13, 0x1

    goto :goto_16

    :cond_13
    move v13, v7

    :goto_19
    if-ge v13, v11, :cond_10

    invoke-interface {v5, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    instance-of v15, v14, Lcom/google/android/gms/internal/ads/zzifx;

    if-eqz v15, :cond_14

    check-cast v14, Lcom/google/android/gms/internal/ads/zzifx;

    invoke-virtual {v14}, Lcom/google/android/gms/internal/ads/zzifx;->zzb()I

    move-result v14

    invoke-static {v14, v10, v8}, Lvk;->a(III)I

    move-result v15

    :goto_1a
    ushr-int/lit8 v15, v15, 0x6

    add-int/2addr v15, v14

    add-int/2addr v15, v12

    move v12, v15

    goto :goto_1b

    :cond_14
    check-cast v14, Ljava/lang/String;

    invoke-static {v14}, Lcom/google/android/gms/internal/ads/zzijw;->zzc(Ljava/lang/String;)I

    move-result v14

    invoke-static {v14, v10, v8}, Lvk;->a(III)I

    move-result v15

    goto :goto_1a

    :goto_1b
    add-int/lit8 v13, v13, 0x1

    goto :goto_19

    :pswitch_2b
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget v11, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    if-nez v5, :cond_15

    move v8, v7

    goto :goto_1c

    :cond_15
    shl-int/lit8 v11, v12, 0x3

    invoke-static {v11, v10, v8}, Lvk;->a(III)I

    move-result v8

    ushr-int/lit8 v8, v8, 0x6

    add-int/2addr v8, v15

    mul-int/2addr v8, v5

    :goto_1c
    add-int/2addr v9, v8

    goto/16 :goto_24

    :pswitch_2c
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v12, v5, v7}, Lcom/google/android/gms/internal/ads/zzija;->zzz(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_3

    :pswitch_2d
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v12, v5, v7}, Lcom/google/android/gms/internal/ads/zzija;->zzA(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_3

    :pswitch_2e
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget v11, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v11

    if-nez v11, :cond_16

    goto/16 :goto_f

    :cond_16
    shl-int/lit8 v12, v12, 0x3

    invoke-static {v5}, Lcom/google/android/gms/internal/ads/zzija;->zzw(Ljava/util/List;)I

    move-result v5

    invoke-static {v12, v10, v8}, Lvk;->a(III)I

    move-result v8

    goto/16 :goto_10

    :pswitch_2f
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget v11, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v11

    if-nez v11, :cond_17

    goto/16 :goto_f

    :cond_17
    shl-int/lit8 v12, v12, 0x3

    invoke-static {v5}, Lcom/google/android/gms/internal/ads/zzija;->zzt(Ljava/util/List;)I

    move-result v5

    invoke-static {v12, v10, v8}, Lvk;->a(III)I

    move-result v8

    goto/16 :goto_10

    :pswitch_30
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget v11, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v11

    if-nez v11, :cond_18

    move v5, v7

    goto/16 :goto_3

    :cond_18
    shl-int/lit8 v11, v12, 0x3

    invoke-static {v5}, Lcom/google/android/gms/internal/ads/zzija;->zzs(Ljava/util/List;)I

    move-result v12

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    invoke-static {v11, v10, v8}, Lvk;->a(III)I

    move-result v8

    ushr-int/lit8 v8, v8, 0x6

    mul-int/2addr v5, v8

    add-int/2addr v5, v12

    goto/16 :goto_3

    :pswitch_31
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v12, v5, v7}, Lcom/google/android/gms/internal/ads/zzija;->zzz(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_3

    :pswitch_32
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v12, v5, v7}, Lcom/google/android/gms/internal/ads/zzija;->zzA(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_3

    :pswitch_33
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/android/gms/internal/ads/zziii;

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v8

    invoke-static {v12, v5, v8}, Lcom/google/android/gms/internal/ads/zzija;->zzB(ILcom/google/android/gms/internal/ads/zziii;Lcom/google/android/gms/internal/ads/zziiz;)I

    move-result v5

    goto/16 :goto_3

    :pswitch_34
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v0, v12, 0x3

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v11

    invoke-static {v0}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v0

    mul-int/2addr v0, v10

    add-long v13, v11, v11

    shr-long v11, v11, v16

    xor-long/2addr v11, v13

    invoke-static {v11, v12}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v5

    :goto_1d
    mul-int/2addr v5, v10

    sub-int/2addr v8, v0

    ushr-int/lit8 v0, v8, 0x6

    rsub-int v5, v5, 0x280

    ushr-int/lit8 v5, v5, 0x6

    :goto_1e
    add-int/2addr v0, v5

    :goto_1f
    add-int/2addr v9, v0

    :cond_19
    move-object/from16 v0, p0

    goto/16 :goto_24

    :pswitch_35
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v0, v12, 0x3

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v5

    invoke-static {v0}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v0

    mul-int/2addr v0, v10

    add-int v11, v5, v5

    shr-int/lit8 v5, v5, 0x1f

    xor-int/2addr v5, v11

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v5

    :goto_20
    mul-int/2addr v5, v10

    rsub-int v0, v0, 0x160

    ushr-int/lit8 v0, v0, 0x6

    sub-int/2addr v8, v5

    ushr-int/lit8 v5, v8, 0x6

    goto :goto_1e

    :pswitch_36
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v0, v12, 0x3

    invoke-static {v0, v10, v8}, Lvk;->a(III)I

    move-result v0

    :goto_21
    ushr-int/lit8 v0, v0, 0x6

    add-int/lit8 v0, v0, 0x8

    goto :goto_1f

    :pswitch_37
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v0, v12, 0x3

    invoke-static {v0, v10, v8}, Lvk;->a(III)I

    move-result v0

    :goto_22
    ushr-int/lit8 v0, v0, 0x6

    add-int/lit8 v0, v0, 0x4

    goto :goto_1f

    :pswitch_38
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v0, v12, 0x3

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v5

    invoke-static {v0}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v0

    mul-int/2addr v0, v10

    int-to-long v11, v5

    invoke-static {v11, v12}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v5

    goto :goto_1d

    :pswitch_39
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v0, v12, 0x3

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v5

    invoke-static {v0}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v0

    mul-int/2addr v0, v10

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v5

    goto :goto_20

    :pswitch_3a
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v0, v12, 0x3

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/android/gms/internal/ads/zzifx;

    invoke-static {v0}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v0

    mul-int/2addr v0, v10

    invoke-virtual {v5}, Lcom/google/android/gms/internal/ads/zzifx;->zzb()I

    move-result v5

    invoke-static {v5, v10, v8}, Lvk;->a(III)I

    move-result v10

    :goto_23
    ushr-int/lit8 v10, v10, 0x6

    add-int/2addr v10, v5

    sub-int/2addr v8, v0

    ushr-int/lit8 v0, v8, 0x6

    add-int/2addr v0, v10

    goto/16 :goto_1f

    :pswitch_3b
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v5, v12, 0x3

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v11

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v12

    sget v13, Lcom/google/android/gms/internal/ads/zzija;->zza:I

    check-cast v11, Lcom/google/android/gms/internal/ads/zzifg;

    invoke-static {v5}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v5

    mul-int/2addr v5, v10

    invoke-virtual {v11, v12}, Lcom/google/android/gms/internal/ads/zzifg;->zzaT(Lcom/google/android/gms/internal/ads/zziiz;)I

    move-result v11

    invoke-static {v11, v10, v8}, Lvk;->a(III)I

    move-result v10

    goto/16 :goto_a

    :pswitch_3c
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v0, v12, 0x3

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    instance-of v11, v5, Lcom/google/android/gms/internal/ads/zzifx;

    if-eqz v11, :cond_1a

    check-cast v5, Lcom/google/android/gms/internal/ads/zzifx;

    invoke-static {v0}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v0

    mul-int/2addr v0, v10

    invoke-virtual {v5}, Lcom/google/android/gms/internal/ads/zzifx;->zzb()I

    move-result v5

    invoke-static {v5, v10, v8}, Lvk;->a(III)I

    move-result v10

    goto :goto_23

    :cond_1a
    check-cast v5, Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v0

    mul-int/2addr v0, v10

    invoke-static {v5}, Lcom/google/android/gms/internal/ads/zzijw;->zzc(Ljava/lang/String;)I

    move-result v5

    invoke-static {v5, v10, v8}, Lvk;->a(III)I

    move-result v10

    goto :goto_23

    :pswitch_3d
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v0, v12, 0x3

    invoke-static {v0, v10, v8}, Lvk;->a(III)I

    move-result v0

    ushr-int/lit8 v0, v0, 0x6

    add-int/2addr v0, v15

    goto/16 :goto_1f

    :pswitch_3e
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v0, v12, 0x3

    invoke-static {v0, v10, v8}, Lvk;->a(III)I

    move-result v0

    goto/16 :goto_22

    :pswitch_3f
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v0, v12, 0x3

    invoke-static {v0, v10, v8}, Lvk;->a(III)I

    move-result v0

    goto/16 :goto_21

    :pswitch_40
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v0, v12, 0x3

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v5

    invoke-static {v0}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v0

    mul-int/2addr v0, v10

    int-to-long v11, v5

    invoke-static {v11, v12}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v5

    goto/16 :goto_1d

    :pswitch_41
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v0, v12, 0x3

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v11

    invoke-static {v0}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v0

    mul-int/2addr v0, v10

    invoke-static {v11, v12}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v5

    goto/16 :goto_1d

    :pswitch_42
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v0, v12, 0x3

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v11

    invoke-static {v0}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v0

    mul-int/2addr v0, v10

    invoke-static {v11, v12}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v5

    goto/16 :goto_1d

    :pswitch_43
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v0, v12, 0x3

    invoke-static {v0, v10, v8}, Lvk;->a(III)I

    move-result v0

    goto/16 :goto_22

    :pswitch_44
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_1b

    shl-int/lit8 v1, v12, 0x3

    invoke-static {v1, v10, v8}, Lvk;->a(III)I

    move-result v1

    ushr-int/lit8 v1, v1, 0x6

    add-int/lit8 v1, v1, 0x8

    add-int/2addr v9, v1

    :cond_1b
    :goto_24
    add-int/lit8 v2, v2, 0x3

    move-object/from16 v1, p1

    const v8, 0xfffff

    goto/16 :goto_0

    :cond_1c
    move-object/from16 v1, p1

    check-cast v1, Lcom/google/android/gms/internal/ads/zzihc;

    iget-object v1, v1, Lcom/google/android/gms/internal/ads/zzihc;->zzt:Lcom/google/android/gms/internal/ads/zzijl;

    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/zzijl;->zzi()I

    move-result v1

    add-int/2addr v1, v9

    iget-boolean v2, v0, Lcom/google/android/gms/internal/ads/zziil;->zzh:Z

    if-eqz v2, :cond_1e

    move-object/from16 v2, p1

    check-cast v2, Lcom/google/android/gms/internal/ads/zzigy;

    iget-object v2, v2, Lcom/google/android/gms/internal/ads/zzigy;->zza:Lcom/google/android/gms/internal/ads/zzigr;

    iget-object v2, v2, Lcom/google/android/gms/internal/ads/zzigr;->zza:Lcom/google/android/gms/internal/ads/zzije;

    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/zzije;->size()I

    move-result v3

    move v4, v7

    :goto_25
    if-ge v7, v3, :cond_1d

    invoke-virtual {v2, v7}, Lcom/google/android/gms/internal/ads/zzije;->zzb(I)Ljava/util/Map$Entry;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Lcom/google/android/gms/internal/ads/zzijb;

    invoke-virtual {v6}, Lcom/google/android/gms/internal/ads/zzijb;->zza()Lcom/google/android/gms/internal/ads/zzigq;

    move-result-object v6

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v6, v5}, Lcom/google/android/gms/internal/ads/zzigr;->zzh(Lcom/google/android/gms/internal/ads/zzigq;Ljava/lang/Object;)I

    move-result v5

    add-int/2addr v4, v5

    add-int/lit8 v7, v7, 0x1

    goto :goto_25

    :cond_1d
    add-int/2addr v1, v4

    :cond_1e
    return v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final zzf(Ljava/lang/Object;Lcom/google/android/gms/internal/ads/zzigi;)V
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v6, p2

    iget-boolean v2, v0, Lcom/google/android/gms/internal/ads/zziil;->zzh:Z

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Lcom/google/android/gms/internal/ads/zzigy;

    iget-object v2, v2, Lcom/google/android/gms/internal/ads/zzigy;->zza:Lcom/google/android/gms/internal/ads/zzigr;

    iget-object v3, v2, Lcom/google/android/gms/internal/ads/zzigr;->zza:Lcom/google/android/gms/internal/ads/zzije;

    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/zzije;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_0

    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/zzigr;->zzc()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    move-object v8, v2

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    const/4 v8, 0x0

    :goto_0
    iget-object v9, v0, Lcom/google/android/gms/internal/ads/zziil;->zzc:[I

    sget-object v10, Lcom/google/android/gms/internal/ads/zziil;->zzb:Lsun/misc/Unsafe;

    const v11, 0xfffff

    move v4, v11

    const/4 v2, 0x0

    const/4 v5, 0x0

    :goto_1
    array-length v13, v9

    if-ge v2, v13, :cond_9

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result v13

    ushr-int/lit8 v14, v13, 0x14

    aget v15, v9, v2

    and-int/lit16 v14, v14, 0xff

    const/16 v7, 0x11

    if-gt v14, v7, :cond_3

    add-int/lit8 v7, v2, 0x2

    aget v7, v9, v7

    const/16 v16, 0x1

    and-int v12, v7, v11

    if-eq v12, v4, :cond_2

    if-ne v12, v11, :cond_1

    const/4 v5, 0x0

    goto :goto_2

    :cond_1
    int-to-long v4, v12

    invoke-virtual {v10, v1, v4, v5}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v4

    move v5, v4

    :goto_2
    move v4, v12

    :cond_2
    ushr-int/lit8 v7, v7, 0x14

    shl-int v7, v16, v7

    move/from16 v17, v7

    move-object v7, v3

    move v3, v4

    move v4, v5

    move/from16 v5, v17

    goto :goto_3

    :cond_3
    const/16 v16, 0x1

    move-object v7, v3

    move v3, v4

    move v4, v5

    const/4 v5, 0x0

    :goto_3
    if-eqz v7, :cond_5

    invoke-interface {v7}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lcom/google/android/gms/internal/ads/zzigz;

    iget v12, v12, Lcom/google/android/gms/internal/ads/zzigz;->zza:I

    if-gt v12, v15, :cond_5

    iget-object v12, v0, Lcom/google/android/gms/internal/ads/zziil;->zzn:Lcom/google/android/gms/internal/ads/zzign;

    invoke-virtual {v12, v6, v7}, Lcom/google/android/gms/internal/ads/zzign;->zza(Lcom/google/android/gms/internal/ads/zzigi;Ljava/util/Map$Entry;)V

    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_4

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/Map$Entry;

    goto :goto_3

    :cond_4
    const/4 v7, 0x0

    goto :goto_3

    :cond_5
    and-int v12, v13, v11

    int-to-long v12, v12

    packed-switch v14, :pswitch_data_0

    :cond_6
    :goto_4
    const/4 v14, 0x0

    goto/16 :goto_6

    :pswitch_0
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v12

    invoke-virtual {v6, v15, v5, v12}, Lcom/google/android/gms/internal/ads/zzigi;->zzs(ILjava/lang/Object;Lcom/google/android/gms/internal/ads/zziiz;)V

    goto :goto_4

    :pswitch_1
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-static {v1, v12, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzG(Ljava/lang/Object;J)J

    move-result-wide v12

    invoke-virtual {v6, v15, v12, v13}, Lcom/google/android/gms/internal/ads/zzigi;->zzq(IJ)V

    goto :goto_4

    :pswitch_2
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-static {v1, v12, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzF(Ljava/lang/Object;J)I

    move-result v5

    invoke-virtual {v6, v15, v5}, Lcom/google/android/gms/internal/ads/zzigi;->zzp(II)V

    goto :goto_4

    :pswitch_3
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-static {v1, v12, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzG(Ljava/lang/Object;J)J

    move-result-wide v12

    invoke-virtual {v6, v15, v12, v13}, Lcom/google/android/gms/internal/ads/zzigi;->zzd(IJ)V

    goto :goto_4

    :pswitch_4
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-static {v1, v12, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzF(Ljava/lang/Object;J)I

    move-result v5

    invoke-virtual {v6, v15, v5}, Lcom/google/android/gms/internal/ads/zzigi;->zzb(II)V

    goto :goto_4

    :pswitch_5
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-static {v1, v12, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzF(Ljava/lang/Object;J)I

    move-result v5

    invoke-virtual {v6, v15, v5}, Lcom/google/android/gms/internal/ads/zzigi;->zzg(II)V

    goto :goto_4

    :pswitch_6
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-static {v1, v12, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzF(Ljava/lang/Object;J)I

    move-result v5

    invoke-virtual {v6, v15, v5}, Lcom/google/android/gms/internal/ads/zzigi;->zzo(II)V

    goto :goto_4

    :pswitch_7
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/android/gms/internal/ads/zzifx;

    invoke-virtual {v6, v15, v5}, Lcom/google/android/gms/internal/ads/zzigi;->zzn(ILcom/google/android/gms/internal/ads/zzifx;)V

    goto :goto_4

    :pswitch_8
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v12

    invoke-virtual {v6, v15, v5, v12}, Lcom/google/android/gms/internal/ads/zzigi;->zzr(ILjava/lang/Object;Lcom/google/android/gms/internal/ads/zziiz;)V

    goto/16 :goto_4

    :pswitch_9
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v15, v5, v6}, Lcom/google/android/gms/internal/ads/zziil;->zzS(ILjava/lang/Object;Lcom/google/android/gms/internal/ads/zzigi;)V

    goto/16 :goto_4

    :pswitch_a
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-static {v1, v12, v13}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    invoke-virtual {v6, v15, v5}, Lcom/google/android/gms/internal/ads/zzigi;->zzl(IZ)V

    goto/16 :goto_4

    :pswitch_b
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-static {v1, v12, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzF(Ljava/lang/Object;J)I

    move-result v5

    invoke-virtual {v6, v15, v5}, Lcom/google/android/gms/internal/ads/zzigi;->zzk(II)V

    goto/16 :goto_4

    :pswitch_c
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-static {v1, v12, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzG(Ljava/lang/Object;J)J

    move-result-wide v12

    invoke-virtual {v6, v15, v12, v13}, Lcom/google/android/gms/internal/ads/zzigi;->zzj(IJ)V

    goto/16 :goto_4

    :pswitch_d
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-static {v1, v12, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzF(Ljava/lang/Object;J)I

    move-result v5

    invoke-virtual {v6, v15, v5}, Lcom/google/android/gms/internal/ads/zzigi;->zzi(II)V

    goto/16 :goto_4

    :pswitch_e
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-static {v1, v12, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzG(Ljava/lang/Object;J)J

    move-result-wide v12

    invoke-virtual {v6, v15, v12, v13}, Lcom/google/android/gms/internal/ads/zzigi;->zzh(IJ)V

    goto/16 :goto_4

    :pswitch_f
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-static {v1, v12, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzG(Ljava/lang/Object;J)J

    move-result-wide v12

    invoke-virtual {v6, v15, v12, v13}, Lcom/google/android/gms/internal/ads/zzigi;->zzc(IJ)V

    goto/16 :goto_4

    :pswitch_10
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-static {v1, v12, v13}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Float;

    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    move-result v5

    invoke-virtual {v6, v15, v5}, Lcom/google/android/gms/internal/ads/zzigi;->zze(IF)V

    goto/16 :goto_4

    :pswitch_11
    invoke-direct {v0, v1, v15, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-static {v1, v12, v13}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Double;

    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v12

    invoke-virtual {v6, v15, v12, v13}, Lcom/google/android/gms/internal/ads/zzigi;->zzf(ID)V

    goto/16 :goto_4

    :pswitch_12
    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_6

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzr(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lcom/google/android/gms/internal/ads/zziic;

    invoke-virtual {v12}, Lcom/google/android/gms/internal/ads/zziic;->zze()Lcom/google/android/gms/internal/ads/zziib;

    move-result-object v12

    check-cast v5, Lcom/google/android/gms/internal/ads/zziid;

    invoke-virtual {v6, v15, v12, v5}, Lcom/google/android/gms/internal/ads/zzigi;->zzM(ILcom/google/android/gms/internal/ads/zziib;Ljava/util/Map;)V

    goto/16 :goto_4

    :pswitch_13
    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v13

    invoke-static {v5, v12, v6, v13}, Lcom/google/android/gms/internal/ads/zzija;->zzr(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Lcom/google/android/gms/internal/ads/zziiz;)V

    goto/16 :goto_4

    :pswitch_14
    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    move/from16 v14, v16

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zze(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_4

    :pswitch_15
    move/from16 v14, v16

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzj(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_4

    :pswitch_16
    move/from16 v14, v16

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzg(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_4

    :pswitch_17
    move/from16 v14, v16

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzl(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_4

    :pswitch_18
    move/from16 v14, v16

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzm(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_4

    :pswitch_19
    move/from16 v14, v16

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzi(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_4

    :pswitch_1a
    move/from16 v14, v16

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzn(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_4

    :pswitch_1b
    move/from16 v14, v16

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzk(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_4

    :pswitch_1c
    move/from16 v14, v16

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzf(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_4

    :pswitch_1d
    move/from16 v14, v16

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzh(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_4

    :pswitch_1e
    move/from16 v14, v16

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzd(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_4

    :pswitch_1f
    move/from16 v14, v16

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzc(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_4

    :pswitch_20
    move/from16 v14, v16

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzb(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_4

    :pswitch_21
    move/from16 v14, v16

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zza(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_4

    :pswitch_22
    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    const/4 v14, 0x0

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zze(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_6

    :pswitch_23
    const/4 v14, 0x0

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzj(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_6

    :pswitch_24
    const/4 v14, 0x0

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzg(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_6

    :pswitch_25
    const/4 v14, 0x0

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzl(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_6

    :pswitch_26
    const/4 v14, 0x0

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzm(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_6

    :pswitch_27
    const/4 v14, 0x0

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzi(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_6

    :pswitch_28
    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6}, Lcom/google/android/gms/internal/ads/zzija;->zzp(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;)V

    goto/16 :goto_4

    :pswitch_29
    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v13

    invoke-static {v5, v12, v6, v13}, Lcom/google/android/gms/internal/ads/zzija;->zzq(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Lcom/google/android/gms/internal/ads/zziiz;)V

    goto/16 :goto_4

    :pswitch_2a
    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6}, Lcom/google/android/gms/internal/ads/zzija;->zzo(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;)V

    goto/16 :goto_4

    :pswitch_2b
    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    const/4 v14, 0x0

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzn(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_6

    :pswitch_2c
    const/4 v14, 0x0

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzk(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_6

    :pswitch_2d
    const/4 v14, 0x0

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzf(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_6

    :pswitch_2e
    const/4 v14, 0x0

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzh(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_6

    :pswitch_2f
    const/4 v14, 0x0

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzd(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_6

    :pswitch_30
    const/4 v14, 0x0

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzc(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_6

    :pswitch_31
    const/4 v14, 0x0

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zzb(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_6

    :pswitch_32
    const/4 v14, 0x0

    aget v5, v9, v2

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/List;

    invoke-static {v5, v12, v6, v14}, Lcom/google/android/gms/internal/ads/zzija;->zza(ILjava/util/List;Lcom/google/android/gms/internal/ads/zzigi;Z)V

    goto/16 :goto_6

    :pswitch_33
    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_8

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v12

    invoke-virtual {v6, v15, v5, v12}, Lcom/google/android/gms/internal/ads/zzigi;->zzs(ILjava/lang/Object;Lcom/google/android/gms/internal/ads/zziiz;)V

    goto/16 :goto_6

    :pswitch_34
    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v12

    invoke-virtual {v6, v15, v12, v13}, Lcom/google/android/gms/internal/ads/zzigi;->zzq(IJ)V

    :cond_7
    :goto_5
    move-object/from16 v0, p0

    goto/16 :goto_6

    :pswitch_35
    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    invoke-virtual {v6, v15, v0}, Lcom/google/android/gms/internal/ads/zzigi;->zzp(II)V

    goto :goto_5

    :pswitch_36
    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v12

    invoke-virtual {v6, v15, v12, v13}, Lcom/google/android/gms/internal/ads/zzigi;->zzd(IJ)V

    goto :goto_5

    :pswitch_37
    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    invoke-virtual {v6, v15, v0}, Lcom/google/android/gms/internal/ads/zzigi;->zzb(II)V

    goto :goto_5

    :pswitch_38
    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    invoke-virtual {v6, v15, v0}, Lcom/google/android/gms/internal/ads/zzigi;->zzg(II)V

    goto :goto_5

    :pswitch_39
    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    invoke-virtual {v6, v15, v0}, Lcom/google/android/gms/internal/ads/zzigi;->zzo(II)V

    goto :goto_5

    :pswitch_3a
    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/ads/zzifx;

    invoke-virtual {v6, v15, v0}, Lcom/google/android/gms/internal/ads/zzigi;->zzn(ILcom/google/android/gms/internal/ads/zzifx;)V

    goto :goto_5

    :pswitch_3b
    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_8

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v12

    invoke-virtual {v6, v15, v5, v12}, Lcom/google/android/gms/internal/ads/zzigi;->zzr(ILjava/lang/Object;Lcom/google/android/gms/internal/ads/zziiz;)V

    goto/16 :goto_6

    :pswitch_3c
    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v15, v0, v6}, Lcom/google/android/gms/internal/ads/zziil;->zzS(ILjava/lang/Object;Lcom/google/android/gms/internal/ads/zzigi;)V

    goto/16 :goto_5

    :pswitch_3d
    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-static {v1, v12, v13}, Lcom/google/android/gms/internal/ads/zzijr;->zzf(Ljava/lang/Object;J)Z

    move-result v0

    invoke-virtual {v6, v15, v0}, Lcom/google/android/gms/internal/ads/zzigi;->zzl(IZ)V

    goto/16 :goto_5

    :pswitch_3e
    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    invoke-virtual {v6, v15, v0}, Lcom/google/android/gms/internal/ads/zzigi;->zzk(II)V

    goto/16 :goto_5

    :pswitch_3f
    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v12

    invoke-virtual {v6, v15, v12, v13}, Lcom/google/android/gms/internal/ads/zzigi;->zzj(IJ)V

    goto/16 :goto_5

    :pswitch_40
    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    invoke-virtual {v6, v15, v0}, Lcom/google/android/gms/internal/ads/zzigi;->zzi(II)V

    goto/16 :goto_5

    :pswitch_41
    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v12

    invoke-virtual {v6, v15, v12, v13}, Lcom/google/android/gms/internal/ads/zzigi;->zzh(IJ)V

    goto/16 :goto_5

    :pswitch_42
    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {v10, v1, v12, v13}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v12

    invoke-virtual {v6, v15, v12, v13}, Lcom/google/android/gms/internal/ads/zzigi;->zzc(IJ)V

    goto/16 :goto_5

    :pswitch_43
    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-static {v1, v12, v13}, Lcom/google/android/gms/internal/ads/zzijr;->zzh(Ljava/lang/Object;J)F

    move-result v0

    invoke-virtual {v6, v15, v0}, Lcom/google/android/gms/internal/ads/zzigi;->zze(IF)V

    goto/16 :goto_5

    :pswitch_44
    const/4 v14, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_8

    invoke-static {v1, v12, v13}, Lcom/google/android/gms/internal/ads/zzijr;->zzj(Ljava/lang/Object;J)D

    move-result-wide v12

    invoke-virtual {v6, v15, v12, v13}, Lcom/google/android/gms/internal/ads/zzigi;->zzf(ID)V

    :cond_8
    :goto_6
    add-int/lit8 v2, v2, 0x3

    move v5, v4

    move v4, v3

    move-object v3, v7

    goto/16 :goto_1

    :cond_9
    :goto_7
    if-eqz v3, :cond_b

    iget-object v2, v0, Lcom/google/android/gms/internal/ads/zziil;->zzn:Lcom/google/android/gms/internal/ads/zzign;

    invoke-virtual {v2, v6, v3}, Lcom/google/android/gms/internal/ads/zzign;->zza(Lcom/google/android/gms/internal/ads/zzigi;Ljava/util/Map$Entry;)V

    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_a

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Ljava/util/Map$Entry;

    goto :goto_7

    :cond_a
    const/4 v3, 0x0

    goto :goto_7

    :cond_b
    check-cast v1, Lcom/google/android/gms/internal/ads/zzihc;

    iget-object v1, v1, Lcom/google/android/gms/internal/ads/zzihc;->zzt:Lcom/google/android/gms/internal/ads/zzijl;

    invoke-virtual {v1, v6}, Lcom/google/android/gms/internal/ads/zzijl;->zzg(Lcom/google/android/gms/internal/ads/zzigi;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final zzg(Ljava/lang/Object;Lcom/google/android/gms/internal/ads/zzigc;Lcom/google/android/gms/internal/ads/zzigm;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lcom/google/android/gms/internal/ads/zziil;->zzE(Ljava/lang/Object;)V

    iget-object v5, p0, Lcom/google/android/gms/internal/ads/zziil;->zzm:Lcom/google/android/gms/internal/ads/zzijk;

    const/4 v0, 0x0

    move-object v6, v5

    move-object v5, v0

    :goto_0
    :try_start_0
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzb()I

    move-result v2

    invoke-direct {p0, v2}, Lcom/google/android/gms/internal/ads/zziil;->zzO(I)I

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_8

    const/4 v7, 0x0

    if-gez v1, :cond_8

    const v1, 0x7fffffff

    if-ne v2, v1, :cond_1

    iget p2, p0, Lcom/google/android/gms/internal/ads/zziil;->zzk:I

    move-object v4, v5

    :goto_1
    iget p3, p0, Lcom/google/android/gms/internal/ads/zziil;->zzl:I

    if-ge p2, p3, :cond_0

    iget-object p3, p0, Lcom/google/android/gms/internal/ads/zziil;->zzj:[I

    aget v3, p3, p2

    move-object v5, v6

    move-object v6, p1

    move-object v1, p0

    move-object v2, p1

    invoke-direct/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zziil;->zzx(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/android/gms/internal/ads/zzijk;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v6, v5

    add-int/lit8 p2, p2, 0x1

    goto :goto_1

    :cond_0
    move-object v1, p0

    move-object v2, p1

    goto/16 :goto_12

    :cond_1
    move-object v1, p0

    :try_start_1
    iget-boolean v3, v1, Lcom/google/android/gms/internal/ads/zziil;->zzh:Z

    if-nez v3, :cond_2

    move-object v2, v0

    goto :goto_2

    :cond_2
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/zziil;->zzg:Lcom/google/android/gms/internal/ads/zziii;

    invoke-virtual {p3, v3, v2}, Lcom/google/android/gms/internal/ads/zzigm;->zzd(Lcom/google/android/gms/internal/ads/zziii;I)Lcom/google/android/gms/internal/ads/zziha;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_2
    if-nez v2, :cond_7

    if-nez v5, :cond_3

    :try_start_2
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/zzijm;->zzj(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/zzijl;

    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object v5, v2

    goto :goto_3

    :catchall_0
    move-exception v0

    move-object p2, v0

    move-object v2, p1

    goto/16 :goto_14

    :cond_3
    :goto_3
    :try_start_3
    invoke-virtual {v6, v5, p2, v7}, Lcom/google/android/gms/internal/ads/zzijk;->zzh(Ljava/lang/Object;Lcom/google/android/gms/internal/ads/zzigc;I)Z

    move-result v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-nez v2, :cond_5

    iget p2, v1, Lcom/google/android/gms/internal/ads/zziil;->zzk:I

    move-object v4, v5

    :goto_4
    iget p3, v1, Lcom/google/android/gms/internal/ads/zziil;->zzl:I

    if-ge p2, p3, :cond_4

    iget-object p3, v1, Lcom/google/android/gms/internal/ads/zziil;->zzj:[I

    aget v3, p3, p2

    move-object v5, v6

    move-object v6, p1

    move-object v2, p1

    invoke-direct/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zziil;->zzx(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/android/gms/internal/ads/zzijk;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object p1, v1

    move-object v3, v2

    move-object v6, v5

    add-int/lit8 p2, p2, 0x1

    move-object p1, v3

    goto :goto_4

    :cond_4
    move-object v3, p1

    :goto_5
    move-object v2, v3

    goto/16 :goto_12

    :cond_5
    move-object v3, p1

    move-object p1, v1

    :cond_6
    :goto_6
    move-object p1, v3

    goto :goto_0

    :catchall_1
    move-exception v0

    move-object v3, p1

    move-object p1, v1

    move-object p2, v0

    :goto_7
    move-object v2, v3

    goto/16 :goto_14

    :cond_7
    move-object v3, p1

    move-object p1, v1

    :try_start_4
    move-object p2, v3

    check-cast p2, Lcom/google/android/gms/internal/ads/zzigy;

    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :cond_8
    move-object v3, p1

    move-object p1, p0

    :try_start_5
    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_7

    ushr-int/lit8 v8, v4, 0x14

    and-int/lit16 v8, v8, 0xff

    const v9, 0xfffff

    packed-switch v8, :pswitch_data_0

    if-nez v5, :cond_9

    :try_start_6
    invoke-static {v3}, Lcom/google/android/gms/internal/ads/zzijm;->zzj(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/zzijl;

    move-result-object v1

    move-object v5, v1

    :cond_9
    invoke-virtual {v6, v5, p2, v7}, Lcom/google/android/gms/internal/ads/zzijk;->zzh(Ljava/lang/Object;Lcom/google/android/gms/internal/ads/zzigc;I)Z

    move-result v1
    :try_end_6
    .catch Lcom/google/android/gms/internal/ads/zziht; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    if-nez v1, :cond_6

    iget p2, p1, Lcom/google/android/gms/internal/ads/zziil;->zzk:I

    move-object v4, v5

    :goto_8
    iget p3, p1, Lcom/google/android/gms/internal/ads/zziil;->zzl:I

    if-ge p2, p3, :cond_a

    iget-object p3, p1, Lcom/google/android/gms/internal/ads/zziil;->zzj:[I

    aget p3, p3, p2

    move-object v5, v6

    move-object v6, v3

    move-object v1, p1

    move-object v2, v3

    move v3, p3

    invoke-direct/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zziil;->zzx(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/android/gms/internal/ads/zzijk;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v3, v2

    move-object v6, v5

    add-int/lit8 p2, p2, 0x1

    goto :goto_8

    :cond_a
    move-object v1, p1

    goto :goto_5

    :catchall_2
    move-exception v0

    move-object p2, v0

    move-object v1, p1

    goto :goto_7

    :catch_0
    move-object v2, v3

    goto/16 :goto_e

    :pswitch_0
    :try_start_7
    invoke-direct {p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzv(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/google/android/gms/internal/ads/zziii;

    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v8

    invoke-virtual {p2, v4, v8, p3}, Lcom/google/android/gms/internal/ads/zzigc;->zzp(Ljava/lang/Object;Lcom/google/android/gms/internal/ads/zziiz;Lcom/google/android/gms/internal/ads/zzigm;)V

    invoke-direct {p0, v3, v2, v1, v4}, Lcom/google/android/gms/internal/ads/zziil;->zzw(Ljava/lang/Object;IILjava/lang/Object;)V

    :goto_9
    move-object v2, v3

    goto/16 :goto_c

    :pswitch_1
    and-int/2addr v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzw()J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    int-to-long v9, v4

    invoke-static {v3, v9, v10, v8}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    goto :goto_9

    :pswitch_2
    and-int/2addr v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzv()I

    move-result v8

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    int-to-long v9, v4

    invoke-static {v3, v9, v10, v8}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    goto :goto_9

    :pswitch_3
    and-int/2addr v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzu()J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    int-to-long v9, v4

    invoke-static {v3, v9, v10, v8}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    goto :goto_9

    :pswitch_4
    and-int/2addr v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzt()I

    move-result v8

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    int-to-long v9, v4

    invoke-static {v3, v9, v10, v8}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    goto :goto_9

    :pswitch_5
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzs()I

    move-result v8

    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzs(I)Lcom/google/android/gms/internal/ads/zzihi;

    move-result-object v10

    if-eqz v10, :cond_c

    invoke-interface {v10, v8}, Lcom/google/android/gms/internal/ads/zzihi;->zza(I)Z

    move-result v10

    if-eqz v10, :cond_b

    goto :goto_a

    :cond_b
    invoke-static {v3, v2, v8, v5, v6}, Lcom/google/android/gms/internal/ads/zzija;->zzH(Ljava/lang/Object;IILjava/lang/Object;Lcom/google/android/gms/internal/ads/zzijk;)Ljava/lang/Object;

    move-result-object v5

    goto/16 :goto_6

    :cond_c
    :goto_a
    and-int/2addr v4, v9

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    int-to-long v9, v4

    invoke-static {v3, v9, v10, v8}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    goto :goto_9

    :pswitch_6
    and-int/2addr v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzr()I

    move-result v8

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    int-to-long v9, v4

    invoke-static {v3, v9, v10, v8}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    goto :goto_9

    :pswitch_7
    and-int/2addr v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzq()Lcom/google/android/gms/internal/ads/zzifx;

    move-result-object v8

    int-to-long v9, v4

    invoke-static {v3, v9, v10, v8}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_9

    :pswitch_8
    invoke-direct {p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzv(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/google/android/gms/internal/ads/zziii;

    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v8

    invoke-virtual {p2, v4, v8, p3}, Lcom/google/android/gms/internal/ads/zzigc;->zzo(Ljava/lang/Object;Lcom/google/android/gms/internal/ads/zziiz;Lcom/google/android/gms/internal/ads/zzigm;)V

    invoke-direct {p0, v3, v2, v1, v4}, Lcom/google/android/gms/internal/ads/zziil;->zzw(Ljava/lang/Object;IILjava/lang/Object;)V

    goto/16 :goto_9

    :pswitch_9
    invoke-direct {p0, v3, v4, p2}, Lcom/google/android/gms/internal/ads/zziil;->zzz(Ljava/lang/Object;ILcom/google/android/gms/internal/ads/zzigc;)V

    invoke-direct {p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_9

    :pswitch_a
    and-int/2addr v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzl()Z

    move-result v8

    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v8

    int-to-long v9, v4

    invoke-static {v3, v9, v10, v8}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_9

    :pswitch_b
    and-int/2addr v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzk()I

    move-result v8

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    int-to-long v9, v4

    invoke-static {v3, v9, v10, v8}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_9

    :pswitch_c
    and-int/2addr v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzj()J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    int-to-long v9, v4

    invoke-static {v3, v9, v10, v8}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_9

    :pswitch_d
    and-int/2addr v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzi()I

    move-result v8

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    int-to-long v9, v4

    invoke-static {v3, v9, v10, v8}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_9

    :pswitch_e
    and-int/2addr v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzg()J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    int-to-long v9, v4

    invoke-static {v3, v9, v10, v8}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_9

    :pswitch_f
    and-int/2addr v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzh()J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    int-to-long v9, v4

    invoke-static {v3, v9, v10, v8}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_9

    :pswitch_10
    and-int/2addr v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzf()F

    move-result v8

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    int-to-long v9, v4

    invoke-static {v3, v9, v10, v8}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_9

    :pswitch_11
    and-int/2addr v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zze()D

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v8

    int-to-long v9, v4

    invoke-static {v3, v9, v10, v8}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzN(Ljava/lang/Object;II)V

    goto/16 :goto_9

    :pswitch_12
    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzr(I)Ljava/lang/Object;

    move-result-object v2

    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result v1

    and-int/2addr v1, v9

    int-to-long v8, v1

    invoke-static {v3, v8, v9}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_d

    invoke-static {}, Lcom/google/android/gms/internal/ads/zziid;->zza()Lcom/google/android/gms/internal/ads/zziid;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/zziid;->zzc()Lcom/google/android/gms/internal/ads/zziid;

    move-result-object v1

    invoke-static {v3, v8, v9, v1}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_b

    :cond_d
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/zziie;->zza(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_e

    invoke-static {}, Lcom/google/android/gms/internal/ads/zziid;->zza()Lcom/google/android/gms/internal/ads/zziid;

    move-result-object v4

    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/zziid;->zzc()Lcom/google/android/gms/internal/ads/zziid;

    move-result-object v4

    invoke-static {v4, v1}, Lcom/google/android/gms/internal/ads/zziie;->zzb(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v3, v8, v9, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    move-object v1, v4

    :cond_e
    :goto_b
    check-cast v1, Lcom/google/android/gms/internal/ads/zziid;

    check-cast v2, Lcom/google/android/gms/internal/ads/zziic;

    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/zziic;->zze()Lcom/google/android/gms/internal/ads/zziib;

    move-result-object v2

    invoke-virtual {p2, v1, v2, p3}, Lcom/google/android/gms/internal/ads/zzigc;->zzP(Ljava/util/Map;Lcom/google/android/gms/internal/ads/zziib;Lcom/google/android/gms/internal/ads/zzigm;)V

    goto/16 :goto_9

    :pswitch_13
    and-int v2, v4, v9

    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v1

    int-to-long v8, v2

    invoke-static {v3, v8, v9}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v2

    invoke-virtual {p2, v2, v1, p3}, Lcom/google/android/gms/internal/ads/zzigc;->zzH(Ljava/util/List;Lcom/google/android/gms/internal/ads/zziiz;Lcom/google/android/gms/internal/ads/zzigm;)V

    goto/16 :goto_9

    :pswitch_14
    and-int v1, v4, v9

    int-to-long v1, v1

    invoke-static {v3, v1, v2}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzO(Ljava/util/List;)V

    goto/16 :goto_9

    :pswitch_15
    and-int v1, v4, v9

    int-to-long v1, v1

    invoke-static {v3, v1, v2}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzN(Ljava/util/List;)V

    goto/16 :goto_9

    :pswitch_16
    and-int v1, v4, v9

    int-to-long v1, v1

    invoke-static {v3, v1, v2}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzM(Ljava/util/List;)V

    goto/16 :goto_9

    :pswitch_17
    and-int v1, v4, v9

    int-to-long v1, v1

    invoke-static {v3, v1, v2}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzL(Ljava/util/List;)V
    :try_end_7
    .catch Lcom/google/android/gms/internal/ads/zziht; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    goto/16 :goto_9

    :pswitch_18
    and-int/2addr v4, v9

    int-to-long v8, v4

    :try_start_8
    invoke-static {v3, v8, v9}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v4

    invoke-virtual {p2, v4}, Lcom/google/android/gms/internal/ads/zzigc;->zzK(Ljava/util/List;)V
    :try_end_8
    .catch Lcom/google/android/gms/internal/ads/zziht; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    move v8, v1

    move-object v1, v3

    move-object v3, v4

    :try_start_9
    invoke-direct {p0, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzs(I)Lcom/google/android/gms/internal/ads/zzihi;

    move-result-object v4

    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zzija;->zzG(Ljava/lang/Object;ILjava/util/List;Lcom/google/android/gms/internal/ads/zzihi;Ljava/lang/Object;Lcom/google/android/gms/internal/ads/zzijk;)Ljava/lang/Object;

    move-result-object v5
    :try_end_9
    .catch Lcom/google/android/gms/internal/ads/zziht; {:try_start_9 .. :try_end_9} :catch_1
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    move-object v2, v1

    :goto_c
    move-object p1, v2

    goto/16 :goto_0

    :catchall_3
    move-exception v0

    move-object v2, v1

    goto/16 :goto_f

    :catch_1
    move-object v2, v1

    goto/16 :goto_e

    :catchall_4
    move-exception v0

    move-object v2, v3

    goto/16 :goto_f

    :pswitch_19
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    :try_start_a
    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzJ(Ljava/util/List;)V

    goto :goto_c

    :pswitch_1a
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzE(Ljava/util/List;)V

    goto :goto_c

    :pswitch_1b
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzD(Ljava/util/List;)V

    goto :goto_c

    :pswitch_1c
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzC(Ljava/util/List;)V

    goto :goto_c

    :pswitch_1d
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzB(Ljava/util/List;)V

    goto :goto_c

    :pswitch_1e
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzz(Ljava/util/List;)V

    goto :goto_c

    :pswitch_1f
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzA(Ljava/util/List;)V

    goto :goto_c

    :pswitch_20
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzy(Ljava/util/List;)V

    goto :goto_c

    :pswitch_21
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzx(Ljava/util/List;)V

    goto :goto_c

    :pswitch_22
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzO(Ljava/util/List;)V

    goto/16 :goto_c

    :pswitch_23
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzN(Ljava/util/List;)V

    goto/16 :goto_c

    :pswitch_24
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzM(Ljava/util/List;)V

    goto/16 :goto_c

    :pswitch_25
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzL(Ljava/util/List;)V
    :try_end_a
    .catch Lcom/google/android/gms/internal/ads/zziht; {:try_start_a .. :try_end_a} :catch_2
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    goto/16 :goto_c

    :pswitch_26
    move v8, v1

    move-object v1, v3

    and-int v3, v4, v9

    int-to-long v3, v3

    :try_start_b
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    invoke-virtual {p2, v3}, Lcom/google/android/gms/internal/ads/zzigc;->zzK(Ljava/util/List;)V

    invoke-direct {p0, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzs(I)Lcom/google/android/gms/internal/ads/zzihi;

    move-result-object v4

    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zzija;->zzG(Ljava/lang/Object;ILjava/util/List;Lcom/google/android/gms/internal/ads/zzihi;Ljava/lang/Object;Lcom/google/android/gms/internal/ads/zzijk;)Ljava/lang/Object;

    move-result-object v5
    :try_end_b
    .catch Lcom/google/android/gms/internal/ads/zziht; {:try_start_b .. :try_end_b} :catch_1
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    move-object v2, v1

    goto/16 :goto_c

    :pswitch_27
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    :try_start_c
    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzJ(Ljava/util/List;)V

    goto/16 :goto_c

    :pswitch_28
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzI(Ljava/util/List;)V

    goto/16 :goto_c

    :pswitch_29
    move v8, v1

    move-object v2, v3

    invoke-direct {p0, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v1

    and-int v3, v4, v9

    int-to-long v3, v3

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v3

    invoke-virtual {p2, v3, v1, p3}, Lcom/google/android/gms/internal/ads/zzigc;->zzG(Ljava/util/List;Lcom/google/android/gms/internal/ads/zziiz;Lcom/google/android/gms/internal/ads/zzigm;)V

    goto/16 :goto_c

    :pswitch_2a
    move-object v2, v3

    invoke-static {v4}, Lcom/google/android/gms/internal/ads/zziil;->zzC(I)Z

    move-result v1

    if-eqz v1, :cond_f

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    const/4 v3, 0x1

    invoke-virtual {p2, v1, v3}, Lcom/google/android/gms/internal/ads/zzigc;->zzF(Ljava/util/List;Z)V

    goto/16 :goto_c

    :cond_f
    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1, v7}, Lcom/google/android/gms/internal/ads/zzigc;->zzF(Ljava/util/List;Z)V

    goto/16 :goto_c

    :pswitch_2b
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzE(Ljava/util/List;)V

    goto/16 :goto_c

    :pswitch_2c
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzD(Ljava/util/List;)V

    goto/16 :goto_c

    :pswitch_2d
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzC(Ljava/util/List;)V

    goto/16 :goto_c

    :pswitch_2e
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzB(Ljava/util/List;)V

    goto/16 :goto_c

    :pswitch_2f
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzz(Ljava/util/List;)V

    goto/16 :goto_c

    :pswitch_30
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzA(Ljava/util/List;)V

    goto/16 :goto_c

    :pswitch_31
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzy(Ljava/util/List;)V

    goto/16 :goto_c

    :pswitch_32
    move-object v2, v3

    and-int v1, v4, v9

    int-to-long v3, v1

    invoke-static {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzihy;->zza(Ljava/lang/Object;J)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/zzigc;->zzx(Ljava/util/List;)V

    goto/16 :goto_c

    :pswitch_33
    move v8, v1

    move-object v2, v3

    invoke-direct {p0, v2, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzt(Ljava/lang/Object;I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/android/gms/internal/ads/zziii;

    invoke-direct {p0, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v3

    invoke-virtual {p2, v1, v3, p3}, Lcom/google/android/gms/internal/ads/zzigc;->zzp(Ljava/lang/Object;Lcom/google/android/gms/internal/ads/zziiz;Lcom/google/android/gms/internal/ads/zzigm;)V

    invoke-direct {p0, v2, v8, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzu(Ljava/lang/Object;ILjava/lang/Object;)V

    goto/16 :goto_c

    :pswitch_34
    move v8, v1

    move-object v2, v3

    and-int v1, v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzw()J

    move-result-wide v3

    int-to-long v9, v1

    invoke-static {v2, v9, v10, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zze(Ljava/lang/Object;JJ)V

    invoke-direct {p0, v2, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_c

    :pswitch_35
    move v8, v1

    move-object v2, v3

    and-int v1, v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzv()I

    move-result v3

    int-to-long v9, v1

    invoke-static {v2, v9, v10, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzc(Ljava/lang/Object;JI)V

    invoke-direct {p0, v2, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_c

    :pswitch_36
    move v8, v1

    move-object v2, v3

    and-int v1, v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzu()J

    move-result-wide v3

    int-to-long v9, v1

    invoke-static {v2, v9, v10, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zze(Ljava/lang/Object;JJ)V

    invoke-direct {p0, v2, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_c

    :pswitch_37
    move v8, v1

    move-object v2, v3

    and-int v1, v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzt()I

    move-result v3

    int-to-long v9, v1

    invoke-static {v2, v9, v10, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzc(Ljava/lang/Object;JI)V

    invoke-direct {p0, v2, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_c

    :pswitch_38
    move v8, v1

    move v1, v2

    move-object v2, v3

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzs()I

    move-result v3

    invoke-direct {p0, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzs(I)Lcom/google/android/gms/internal/ads/zzihi;

    move-result-object v10

    if-eqz v10, :cond_11

    invoke-interface {v10, v3}, Lcom/google/android/gms/internal/ads/zzihi;->zza(I)Z

    move-result v10

    if-eqz v10, :cond_10

    goto :goto_d

    :cond_10
    invoke-static {v2, v1, v3, v5, v6}, Lcom/google/android/gms/internal/ads/zzija;->zzH(Ljava/lang/Object;IILjava/lang/Object;Lcom/google/android/gms/internal/ads/zzijk;)Ljava/lang/Object;

    move-result-object v5

    goto/16 :goto_c

    :cond_11
    :goto_d
    and-int v1, v4, v9

    int-to-long v9, v1

    invoke-static {v2, v9, v10, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzc(Ljava/lang/Object;JI)V

    invoke-direct {p0, v2, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_c

    :pswitch_39
    move v8, v1

    move-object v2, v3

    and-int v1, v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzr()I

    move-result v3

    int-to-long v9, v1

    invoke-static {v2, v9, v10, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzc(Ljava/lang/Object;JI)V

    invoke-direct {p0, v2, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_c

    :pswitch_3a
    move v8, v1

    move-object v2, v3

    and-int v1, v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzq()Lcom/google/android/gms/internal/ads/zzifx;

    move-result-object v3

    int-to-long v9, v1

    invoke-static {v2, v9, v10, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzm(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-direct {p0, v2, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_c

    :pswitch_3b
    move v8, v1

    move-object v2, v3

    invoke-direct {p0, v2, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzt(Ljava/lang/Object;I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/android/gms/internal/ads/zziii;

    invoke-direct {p0, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v3

    invoke-virtual {p2, v1, v3, p3}, Lcom/google/android/gms/internal/ads/zzigc;->zzo(Ljava/lang/Object;Lcom/google/android/gms/internal/ads/zziiz;Lcom/google/android/gms/internal/ads/zzigm;)V

    invoke-direct {p0, v2, v8, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzu(Ljava/lang/Object;ILjava/lang/Object;)V

    goto/16 :goto_c

    :pswitch_3c
    move v8, v1

    move-object v2, v3

    invoke-direct {p0, v2, v4, p2}, Lcom/google/android/gms/internal/ads/zziil;->zzz(Ljava/lang/Object;ILcom/google/android/gms/internal/ads/zzigc;)V

    invoke-direct {p0, v2, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_c

    :pswitch_3d
    move v8, v1

    move-object v2, v3

    and-int v1, v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzl()Z

    move-result v3

    int-to-long v9, v1

    invoke-static {v2, v9, v10, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzg(Ljava/lang/Object;JZ)V

    invoke-direct {p0, v2, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_c

    :pswitch_3e
    move v8, v1

    move-object v2, v3

    and-int v1, v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzk()I

    move-result v3

    int-to-long v9, v1

    invoke-static {v2, v9, v10, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzc(Ljava/lang/Object;JI)V

    invoke-direct {p0, v2, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_c

    :pswitch_3f
    move v8, v1

    move-object v2, v3

    and-int v1, v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzj()J

    move-result-wide v3

    int-to-long v9, v1

    invoke-static {v2, v9, v10, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zze(Ljava/lang/Object;JJ)V

    invoke-direct {p0, v2, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_c

    :pswitch_40
    move v8, v1

    move-object v2, v3

    and-int v1, v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzi()I

    move-result v3

    int-to-long v9, v1

    invoke-static {v2, v9, v10, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzc(Ljava/lang/Object;JI)V

    invoke-direct {p0, v2, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_c

    :pswitch_41
    move v8, v1

    move-object v2, v3

    and-int v1, v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzg()J

    move-result-wide v3

    int-to-long v9, v1

    invoke-static {v2, v9, v10, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zze(Ljava/lang/Object;JJ)V

    invoke-direct {p0, v2, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_c

    :pswitch_42
    move v8, v1

    move-object v2, v3

    and-int v1, v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzh()J

    move-result-wide v3

    int-to-long v9, v1

    invoke-static {v2, v9, v10, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zze(Ljava/lang/Object;JJ)V

    invoke-direct {p0, v2, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_c

    :pswitch_43
    move v8, v1

    move-object v2, v3

    and-int v1, v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zzf()F

    move-result v3

    int-to-long v9, v1

    invoke-static {v2, v9, v10, v3}, Lcom/google/android/gms/internal/ads/zzijr;->zzi(Ljava/lang/Object;JF)V

    invoke-direct {p0, v2, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V

    goto/16 :goto_c

    :pswitch_44
    move v8, v1

    move-object v2, v3

    and-int v1, v4, v9

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzigc;->zze()D

    move-result-wide v3

    int-to-long v9, v1

    invoke-static {v2, v9, v10, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzk(Ljava/lang/Object;JD)V

    invoke-direct {p0, v2, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzK(Ljava/lang/Object;I)V
    :try_end_c
    .catch Lcom/google/android/gms/internal/ads/zziht; {:try_start_c .. :try_end_c} :catch_2
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    goto/16 :goto_c

    :catch_2
    :goto_e
    if-nez v5, :cond_12

    :try_start_d
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/zzijm;->zzj(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/zzijl;

    move-result-object v1
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    move-object v5, v1

    goto :goto_10

    :catchall_5
    move-exception v0

    :goto_f
    move-object p2, v0

    move-object v1, p1

    goto :goto_14

    :cond_12
    :goto_10
    :try_start_e
    invoke-virtual {v6, v5, p2, v7}, Lcom/google/android/gms/internal/ads/zzijk;->zzh(Ljava/lang/Object;Lcom/google/android/gms/internal/ads/zzigc;I)Z

    move-result v1
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_6

    if-nez v1, :cond_15

    iget p2, p1, Lcom/google/android/gms/internal/ads/zziil;->zzk:I

    move-object v4, v5

    :goto_11
    iget p3, p1, Lcom/google/android/gms/internal/ads/zziil;->zzl:I

    if-ge p2, p3, :cond_13

    iget-object p3, p1, Lcom/google/android/gms/internal/ads/zziil;->zzj:[I

    aget v3, p3, p2

    move-object v5, v6

    move-object v6, v2

    move-object v1, p1

    invoke-direct/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zziil;->zzx(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/android/gms/internal/ads/zzijk;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v6, v5

    add-int/lit8 p2, p2, 0x1

    goto :goto_11

    :cond_13
    move-object v1, p1

    :goto_12
    if-eqz v4, :cond_14

    check-cast v4, Lcom/google/android/gms/internal/ads/zzijl;

    move-object p1, v2

    check-cast p1, Lcom/google/android/gms/internal/ads/zzihc;

    iput-object v4, p1, Lcom/google/android/gms/internal/ads/zzihc;->zzt:Lcom/google/android/gms/internal/ads/zzijl;

    :cond_14
    return-void

    :cond_15
    move-object v1, p1

    goto/16 :goto_c

    :catchall_6
    move-exception v0

    move-object v1, p1

    :goto_13
    move-object p2, v0

    goto :goto_14

    :catchall_7
    move-exception v0

    move-object v1, p1

    move-object v2, v3

    goto :goto_13

    :catchall_8
    move-exception v0

    move-object v1, p0

    move-object v2, p1

    goto :goto_13

    :goto_14
    iget p1, v1, Lcom/google/android/gms/internal/ads/zziil;->zzk:I

    move-object v4, v5

    :goto_15
    iget p3, v1, Lcom/google/android/gms/internal/ads/zziil;->zzl:I

    if-ge p1, p3, :cond_16

    iget-object p3, v1, Lcom/google/android/gms/internal/ads/zziil;->zzj:[I

    aget v3, p3, p1

    move-object v5, v6

    move-object v6, v2

    invoke-direct/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zziil;->zzx(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/android/gms/internal/ads/zzijk;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 p1, p1, 0x1

    move-object v1, p0

    move-object v6, v5

    goto :goto_15

    :cond_16
    if-eqz v4, :cond_17

    check-cast v4, Lcom/google/android/gms/internal/ads/zzijl;

    move-object p1, v2

    check-cast p1, Lcom/google/android/gms/internal/ads/zzihc;

    iput-object v4, p1, Lcom/google/android/gms/internal/ads/zzihc;->zzt:Lcom/google/android/gms/internal/ads/zzijl;

    :cond_17
    throw p2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final zzi(Ljava/lang/Object;[BIIILcom/google/android/gms/internal/ads/zzifl;)I
    .locals 32
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p4

    move-object/from16 v6, p6

    invoke-static {v2}, Lcom/google/android/gms/internal/ads/zziil;->zzE(Ljava/lang/Object;)V

    sget-object v1, Lcom/google/android/gms/internal/ads/zziil;->zzb:Lsun/misc/Unsafe;

    const/4 v12, -0x1

    move/from16 v5, p3

    move v7, v12

    const/4 v8, 0x0

    const v9, 0xfffff

    const/4 v14, 0x0

    const/4 v15, 0x0

    :goto_0
    const/16 v16, 0x0

    const-string v11, "Failed to parse the message."

    if-ge v5, v4, :cond_70

    add-int/lit8 v15, v5, 0x1

    aget-byte v5, v3, v5

    if-gez v5, :cond_0

    invoke-static {v5, v3, v15, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzb(I[BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v15

    iget v5, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    :cond_0
    move v6, v15

    move v15, v5

    ushr-int/lit8 v5, v15, 0x3

    const v17, 0xfffff

    const/4 v13, 0x3

    if-le v5, v7, :cond_2

    div-int/2addr v8, v13

    iget v7, v0, Lcom/google/android/gms/internal/ads/zziil;->zze:I

    if-lt v5, v7, :cond_1

    iget v7, v0, Lcom/google/android/gms/internal/ads/zziil;->zzf:I

    if-gt v5, v7, :cond_1

    invoke-direct {v0, v5, v8}, Lcom/google/android/gms/internal/ads/zziil;->zzP(II)I

    move-result v7

    goto :goto_1

    :cond_1
    move v7, v12

    goto :goto_1

    :cond_2
    invoke-direct {v0, v5}, Lcom/google/android/gms/internal/ads/zziil;->zzO(I)I

    move-result v7

    :goto_1
    if-ne v7, v12, :cond_3

    move/from16 v10, p5

    move-object v12, v3

    move v3, v6

    move-object/from16 v21, v11

    move/from16 v18, v14

    const/4 v8, 0x0

    move-object v14, v2

    move v11, v5

    move v2, v15

    move-object v15, v1

    move-object/from16 v1, p6

    goto/16 :goto_4f

    :cond_3
    and-int/lit8 v8, v15, 0x7

    iget-object v12, v0, Lcom/google/android/gms/internal/ads/zziil;->zzc:[I

    add-int/lit8 v18, v7, 0x1

    aget v13, v12, v18

    ushr-int/lit8 v3, v13, 0x14

    and-int v4, v13, v17

    and-int/lit16 v3, v3, 0xff

    move/from16 v18, v5

    int-to-long v4, v4

    move-wide/from16 v19, v4

    const/16 v4, 0x11

    const-wide/16 v21, 0x1

    const-wide/16 v23, 0x0

    const-string v5, ""

    move-object/from16 v25, v12

    const/4 v12, 0x1

    if-gt v3, v4, :cond_14

    add-int/lit8 v4, v7, 0x2

    aget v4, v25, v4

    ushr-int/lit8 v25, v4, 0x14

    shl-int v25, v12, v25

    and-int v4, v4, v17

    move/from16 v27, v12

    if-eq v4, v9, :cond_6

    move/from16 v12, v17

    move/from16 v28, v13

    if-eq v9, v12, :cond_4

    int-to-long v12, v9

    invoke-virtual {v1, v2, v12, v13, v14}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    const v12, 0xfffff

    :cond_4
    if-ne v4, v12, :cond_5

    const/4 v9, 0x0

    goto :goto_2

    :cond_5
    int-to-long v12, v4

    invoke-virtual {v1, v2, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v9

    :goto_2
    move v12, v4

    move v14, v9

    goto :goto_3

    :cond_6
    move/from16 v28, v13

    move v12, v9

    :goto_3
    packed-switch v3, :pswitch_data_0

    const/4 v3, 0x3

    if-ne v8, v3, :cond_7

    or-int v14, v14, v25

    invoke-direct {v0, v2, v7}, Lcom/google/android/gms/internal/ads/zziil;->zzt(Ljava/lang/Object;I)Ljava/lang/Object;

    move-result-object v3

    shl-int/lit8 v4, v18, 0x3

    or-int/lit8 v8, v4, 0x4

    invoke-direct {v0, v7}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v4

    move-object/from16 v5, p2

    move-object/from16 v9, p6

    move v13, v7

    move/from16 v7, p4

    invoke-static/range {v3 .. v9}, Lcom/google/android/gms/internal/ads/zzifm;->zzl(Ljava/lang/Object;Lcom/google/android/gms/internal/ads/zziiz;[BIIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v4

    move-object v7, v5

    invoke-direct {v0, v2, v13, v3}, Lcom/google/android/gms/internal/ads/zziil;->zzu(Ljava/lang/Object;ILjava/lang/Object;)V

    move v5, v4

    move-object v3, v7

    move-object v6, v9

    :goto_4
    move v9, v12

    move v8, v13

    move/from16 v7, v18

    :goto_5
    const/4 v12, -0x1

    move/from16 v4, p4

    goto/16 :goto_0

    :cond_7
    move v13, v7

    move-object/from16 p3, v2

    move-object v2, v1

    move-object/from16 v1, p3

    move-object/from16 v7, p2

    move/from16 p3, v14

    move/from16 v19, v15

    move-object/from16 v15, p6

    goto/16 :goto_16

    :pswitch_0
    move-object/from16 v9, p6

    move v4, v6

    move v13, v7

    move-object/from16 v7, p2

    if-nez v8, :cond_8

    or-int v14, v14, v25

    invoke-static {v7, v4, v9}, Lcom/google/android/gms/internal/ads/zzifm;->zzd([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v8

    iget-wide v3, v9, Lcom/google/android/gms/internal/ads/zzifl;->zzb:J

    ushr-long v5, v3, v27

    and-long v3, v3, v21

    neg-long v3, v3

    xor-long/2addr v5, v3

    move-wide/from16 v3, v19

    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move-object/from16 v30, v2

    move-object v2, v1

    move-object/from16 v1, v30

    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    move/from16 v4, p4

    move-object v3, v7

    move v5, v8

    :goto_6
    move-object v6, v9

    move v9, v12

    move v8, v13

    move/from16 v7, v18

    :goto_7
    const/4 v12, -0x1

    goto/16 :goto_0

    :cond_8
    move-object/from16 v30, v2

    move-object v2, v1

    move-object/from16 v1, v30

    :cond_9
    move v6, v4

    :goto_8
    move/from16 p3, v14

    move/from16 v19, v15

    move-object v15, v9

    goto/16 :goto_16

    :pswitch_1
    move-object v4, v2

    move-object v2, v1

    move-object v1, v4

    move-object/from16 v9, p6

    move v4, v6

    move v13, v7

    move-wide/from16 v5, v19

    move-object/from16 v7, p2

    if-nez v8, :cond_9

    or-int v14, v14, v25

    invoke-static {v7, v4, v9}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    iget v4, v9, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    ushr-int/lit8 v8, v4, 0x1

    and-int/lit8 v4, v4, 0x1

    neg-int v4, v4

    xor-int/2addr v4, v8

    invoke-virtual {v2, v1, v5, v6, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :goto_9
    move-object v4, v2

    move-object v2, v1

    move-object v1, v4

    move/from16 v4, p4

    move v5, v3

    :goto_a
    move-object v3, v7

    goto :goto_6

    :pswitch_2
    move-object v4, v2

    move-object v2, v1

    move-object v1, v4

    move-object/from16 v9, p6

    move v4, v6

    move v13, v7

    move-wide/from16 v5, v19

    move-object/from16 v7, p2

    if-nez v8, :cond_9

    invoke-static {v7, v4, v9}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    iget v4, v9, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    invoke-direct {v0, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzs(I)Lcom/google/android/gms/internal/ads/zzihi;

    move-result-object v8

    const/high16 v11, -0x80000000

    and-int v11, v28, v11

    if-eqz v11, :cond_a

    if-eqz v8, :cond_a

    invoke-interface {v8, v4}, Lcom/google/android/gms/internal/ads/zzihi;->zza(I)Z

    move-result v8

    if-eqz v8, :cond_b

    :cond_a
    move/from16 p3, v3

    goto :goto_c

    :cond_b
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/zziil;->zzh(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/zzijl;

    move-result-object v5

    move/from16 p3, v3

    int-to-long v3, v4

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v5, v15, v3}, Lcom/google/android/gms/internal/ads/zzijl;->zzk(ILjava/lang/Object;)V

    :goto_b
    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    move/from16 v5, p3

    move/from16 v4, p4

    goto :goto_a

    :goto_c
    or-int v14, v14, v25

    invoke-virtual {v2, v1, v5, v6, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_b

    :pswitch_3
    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    move-object/from16 v9, p6

    move v4, v6

    move v13, v7

    move-wide/from16 v5, v19

    const/4 v3, 0x2

    move-object/from16 v7, p2

    if-ne v8, v3, :cond_9

    or-int v14, v14, v25

    invoke-static {v7, v4, v9}, Lcom/google/android/gms/internal/ads/zzifm;->zzh([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    iget-object v4, v9, Lcom/google/android/gms/internal/ads/zzifl;->zzc:Ljava/lang/Object;

    invoke-virtual {v2, v1, v5, v6, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_9

    :pswitch_4
    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    move-object/from16 v9, p6

    move v4, v6

    move v13, v7

    const/4 v3, 0x2

    move-object/from16 v7, p2

    if-ne v8, v3, :cond_c

    or-int v14, v14, v25

    move-object v3, v1

    invoke-direct {v0, v3, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzt(Ljava/lang/Object;I)Ljava/lang/Object;

    move-result-object v1

    move-object v5, v2

    invoke-direct {v0, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v2

    move-object v6, v7

    move-object v7, v3

    move-object v3, v6

    move-object v6, v9

    move-object v9, v5

    move/from16 v5, p4

    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzk(Ljava/lang/Object;Lcom/google/android/gms/internal/ads/zziiz;[BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    move-object v4, v3

    move-object v3, v1

    move-object v1, v4

    move-object v4, v6

    invoke-direct {v0, v7, v13, v3}, Lcom/google/android/gms/internal/ads/zziil;->zzu(Ljava/lang/Object;ILjava/lang/Object;)V

    move-object v3, v1

    move v5, v2

    move-object v2, v7

    move-object v1, v9

    goto/16 :goto_4

    :cond_c
    move-object v6, v7

    move-object v7, v1

    move-object v1, v6

    move v6, v4

    move-object/from16 p3, v7

    move-object v7, v1

    move-object/from16 v1, p3

    goto/16 :goto_8

    :pswitch_5
    move-object/from16 v4, p6

    move-object v9, v1

    move v13, v7

    move/from16 p3, v14

    const/4 v3, 0x2

    move-object/from16 v1, p2

    move-object v7, v2

    move-wide/from16 v30, v19

    move/from16 v19, v15

    move-wide/from16 v14, v30

    if-ne v8, v3, :cond_f

    or-int v2, p3, v25

    invoke-static/range {v28 .. v28}, Lcom/google/android/gms/internal/ads/zziil;->zzC(I)Z

    move-result v3

    if-eqz v3, :cond_d

    invoke-static {v1, v6, v4}, Lcom/google/android/gms/internal/ads/zzifm;->zzg([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    :goto_d
    move v5, v3

    goto :goto_e

    :cond_d
    array-length v3, v1

    invoke-static {v1, v6, v3, v4}, Lcom/google/android/gms/internal/ads/zzifm;->zzc([BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    iget v6, v4, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-nez v6, :cond_e

    iput-object v5, v4, Lcom/google/android/gms/internal/ads/zzifl;->zzc:Ljava/lang/Object;

    goto :goto_d

    :cond_e
    new-instance v5, Ljava/lang/String;

    sget-object v8, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v5, v1, v3, v6, v8}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    iput-object v5, v4, Lcom/google/android/gms/internal/ads/zzifl;->zzc:Ljava/lang/Object;

    add-int/2addr v3, v6

    goto :goto_d

    :goto_e
    iget-object v3, v4, Lcom/google/android/gms/internal/ads/zzifl;->zzc:Ljava/lang/Object;

    invoke-virtual {v9, v7, v14, v15, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :goto_f
    move-object v3, v1

    move v14, v2

    :goto_10
    move-object v6, v4

    move-object v2, v7

    move-object v1, v9

    move v9, v12

    move v8, v13

    move/from16 v7, v18

    move/from16 v15, v19

    goto/16 :goto_5

    :cond_f
    move-object v2, v7

    move-object v7, v1

    move-object v1, v2

    move-object v15, v4

    :goto_11
    move-object v2, v9

    goto/16 :goto_16

    :pswitch_6
    move-object/from16 v4, p6

    move-object v9, v1

    move v13, v7

    move/from16 p3, v14

    move-object/from16 v1, p2

    move-object v7, v2

    move-wide/from16 v30, v19

    move/from16 v19, v15

    move-wide/from16 v14, v30

    if-nez v8, :cond_f

    or-int v2, p3, v25

    invoke-static {v1, v6, v4}, Lcom/google/android/gms/internal/ads/zzifm;->zzd([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v5

    move/from16 p3, v2

    iget-wide v2, v4, Lcom/google/android/gms/internal/ads/zzifl;->zzb:J

    cmp-long v2, v2, v23

    if-eqz v2, :cond_10

    move/from16 v2, v27

    goto :goto_12

    :cond_10
    const/4 v2, 0x0

    :goto_12
    invoke-static {v7, v14, v15, v2}, Lcom/google/android/gms/internal/ads/zzijr;->zzg(Ljava/lang/Object;JZ)V

    move/from16 v14, p3

    move-object v3, v1

    goto :goto_10

    :pswitch_7
    move-object/from16 v4, p6

    move-object v9, v1

    move v13, v7

    move/from16 p3, v14

    move-object/from16 v1, p2

    move-object v7, v2

    const/4 v2, 0x5

    move-wide/from16 v30, v19

    move/from16 v19, v15

    move-wide/from16 v14, v30

    if-ne v8, v2, :cond_f

    add-int/lit8 v5, v6, 0x4

    or-int v2, p3, v25

    invoke-static {v1, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zze([BI)I

    move-result v3

    invoke-virtual {v9, v7, v14, v15, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_f

    :pswitch_8
    move-object/from16 v4, p6

    move-object v9, v1

    move v13, v7

    move/from16 p3, v14

    move-object/from16 v1, p2

    move-object v7, v2

    move/from16 v2, v27

    move-wide/from16 v30, v19

    move/from16 v19, v15

    move-wide/from16 v14, v30

    if-ne v8, v2, :cond_11

    add-int/lit8 v8, v6, 0x8

    or-int v11, p3, v25

    invoke-static {v1, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzf([BI)J

    move-result-wide v5

    move-wide/from16 v30, v14

    move-object v15, v4

    move-wide/from16 v3, v30

    move-object v2, v7

    move-object v7, v1

    move-object v1, v9

    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move/from16 v4, p4

    move-object v3, v7

    move v5, v8

    move v14, v11

    :goto_13
    move v9, v12

    move v8, v13

    move-object v6, v15

    move/from16 v7, v18

    move/from16 v15, v19

    goto/16 :goto_7

    :cond_11
    move-object v15, v4

    move-object v2, v7

    move-object v7, v1

    move-object v1, v2

    goto/16 :goto_11

    :pswitch_9
    move v13, v7

    move/from16 p3, v14

    move-wide/from16 v3, v19

    move-object/from16 v7, p2

    move/from16 v19, v15

    move-object/from16 v15, p6

    if-nez v8, :cond_12

    or-int v14, p3, v25

    invoke-static {v7, v6, v15}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v5

    iget v6, v15, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    invoke-virtual {v1, v2, v3, v4, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :goto_14
    move/from16 v4, p4

    move-object v3, v7

    goto :goto_13

    :cond_12
    move-object/from16 v30, v2

    move-object v2, v1

    move-object/from16 v1, v30

    goto/16 :goto_16

    :pswitch_a
    move v13, v7

    move/from16 p3, v14

    move-wide/from16 v3, v19

    move-object/from16 v7, p2

    move/from16 v19, v15

    move-object/from16 v15, p6

    if-nez v8, :cond_12

    or-int v14, p3, v25

    invoke-static {v7, v6, v15}, Lcom/google/android/gms/internal/ads/zzifm;->zzd([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v8

    iget-wide v5, v15, Lcom/google/android/gms/internal/ads/zzifl;->zzb:J

    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move-object/from16 v30, v2

    move-object v2, v1

    move-object/from16 v1, v30

    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    move/from16 v4, p4

    move-object v3, v7

    move v5, v8

    goto :goto_13

    :pswitch_b
    move-object/from16 p3, v2

    move-object v2, v1

    move-object/from16 v1, p3

    move v13, v7

    move/from16 p3, v14

    move-wide/from16 v3, v19

    const/4 v5, 0x5

    move-object/from16 v7, p2

    move/from16 v19, v15

    move-object/from16 v15, p6

    if-ne v8, v5, :cond_13

    add-int/lit8 v5, v6, 0x4

    or-int v14, p3, v25

    invoke-static {v7, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zze([BI)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    invoke-static {v1, v3, v4, v6}, Lcom/google/android/gms/internal/ads/zzijr;->zzi(Ljava/lang/Object;JF)V

    :goto_15
    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    goto :goto_14

    :pswitch_c
    move-object/from16 p3, v2

    move-object v2, v1

    move-object/from16 v1, p3

    move v13, v7

    move/from16 p3, v14

    move-wide/from16 v3, v19

    move/from16 v5, v27

    move-object/from16 v7, p2

    move/from16 v19, v15

    move-object/from16 v15, p6

    if-ne v8, v5, :cond_13

    add-int/lit8 v5, v6, 0x8

    or-int v14, p3, v25

    invoke-static {v7, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzf([BI)J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v8

    invoke-static {v1, v3, v4, v8, v9}, Lcom/google/android/gms/internal/ads/zzijr;->zzk(Ljava/lang/Object;JD)V

    goto :goto_15

    :cond_13
    :goto_16
    move/from16 v10, p5

    move-object v14, v1

    move v3, v6

    move-object/from16 v21, v11

    move v9, v12

    move v8, v13

    move-object v1, v15

    move/from16 v11, v18

    move/from16 v18, p3

    move-object v15, v2

    move-object v12, v7

    move/from16 v2, v19

    goto/16 :goto_4f

    :cond_14
    move-object v4, v2

    move-object v2, v1

    move-object v1, v4

    move v4, v6

    move/from16 v28, v13

    move v13, v7

    move-wide/from16 v6, v19

    move/from16 v19, v15

    move-object/from16 v15, p6

    const/16 v12, 0x1b

    if-ne v3, v12, :cond_18

    const/4 v12, 0x2

    if-ne v8, v12, :cond_17

    invoke-virtual {v2, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/google/android/gms/internal/ads/zziho;

    invoke-interface {v3}, Lcom/google/android/gms/internal/ads/zziho;->zza()Z

    move-result v5

    if-nez v5, :cond_16

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    if-nez v5, :cond_15

    const/16 v5, 0xa

    goto :goto_17

    :cond_15
    add-int/2addr v5, v5

    :goto_17
    invoke-interface {v3, v5}, Lcom/google/android/gms/internal/ads/zziho;->zzh(I)Lcom/google/android/gms/internal/ads/zziho;

    move-result-object v3

    invoke-virtual {v2, v1, v6, v7, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :cond_16
    move-object v6, v3

    invoke-direct {v0, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v1

    move-object/from16 v12, p1

    move-object/from16 v3, p2

    move/from16 v5, p4

    move-object v7, v15

    move-object v15, v2

    move/from16 v2, v19

    invoke-static/range {v1 .. v7}, Lcom/google/android/gms/internal/ads/zzifm;->zzo(Lcom/google/android/gms/internal/ads/zziiz;I[BIILcom/google/android/gms/internal/ads/zziho;Lcom/google/android/gms/internal/ads/zzifl;)I

    move-result v1

    move/from16 v4, p4

    move-object/from16 v6, p6

    move v5, v1

    move v8, v13

    move-object v1, v15

    move/from16 v7, v18

    move v15, v2

    move-object v2, v12

    goto/16 :goto_7

    :cond_17
    move-object v15, v2

    move/from16 v3, p4

    move-object/from16 v5, p6

    move v12, v4

    move/from16 v20, v9

    move-object v10, v11

    move/from16 v28, v18

    move/from16 v9, v19

    move-object/from16 v4, p2

    move/from16 v18, v14

    move-object v14, v1

    goto/16 :goto_43

    :cond_18
    move-object v12, v1

    move-object v15, v2

    move/from16 v2, v19

    const/16 v1, 0x31

    const-string v2, "Protocol message had invalid UTF-8."

    if-gt v3, v1, :cond_54

    move/from16 v20, v9

    move/from16 v1, v28

    int-to-long v9, v1

    invoke-virtual {v15, v12, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/android/gms/internal/ads/zziho;

    invoke-interface {v1}, Lcom/google/android/gms/internal/ads/zziho;->zza()Z

    move-result v25

    if-nez v25, :cond_19

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v25

    move/from16 v28, v4

    add-int v4, v25, v25

    invoke-interface {v1, v4}, Lcom/google/android/gms/internal/ads/zziho;->zzh(I)Lcom/google/android/gms/internal/ads/zziho;

    move-result-object v1

    invoke-virtual {v15, v12, v6, v7, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :goto_18
    move-object v7, v1

    goto :goto_19

    :cond_19
    move/from16 v28, v4

    goto :goto_18

    :goto_19
    const-string v1, "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."

    packed-switch v3, :pswitch_data_1

    const/4 v3, 0x3

    if-ne v8, v3, :cond_1b

    and-int/lit8 v1, v19, -0x8

    or-int/lit8 v5, v1, 0x4

    invoke-direct {v0, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v1

    move-object/from16 v2, p2

    move/from16 v4, p4

    move-object/from16 v6, p6

    move/from16 v9, v19

    move/from16 v3, v28

    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzj(Lcom/google/android/gms/internal/ads/zziiz;[BIIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v8

    move v10, v3

    iget-object v3, v6, Lcom/google/android/gms/internal/ads/zzifl;->zzc:Ljava/lang/Object;

    invoke-interface {v7, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_1a
    if-ge v8, v4, :cond_1a

    invoke-static {v2, v8, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    move-object/from16 p3, v1

    iget v1, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-ne v9, v1, :cond_1a

    move-object/from16 v1, p3

    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzj(Lcom/google/android/gms/internal/ads/zziiz;[BIIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v8

    iget-object v3, v6, Lcom/google/android/gms/internal/ads/zzifl;->zzc:Ljava/lang/Object;

    invoke-interface {v7, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1a

    :cond_1a
    move v5, v8

    move v12, v10

    move-object/from16 v19, v11

    move-object/from16 v29, v15

    move/from16 v28, v18

    move v10, v4

    move-object v11, v6

    :goto_1b
    move/from16 v18, v14

    move-object v4, v2

    goto/16 :goto_3f

    :cond_1b
    move-object/from16 v4, p2

    move/from16 v10, p4

    move-object/from16 v29, v15

    move/from16 v9, v19

    move/from16 v12, v28

    move-object/from16 v19, v11

    move/from16 v28, v18

    move-object/from16 v11, p6

    :goto_1c
    move/from16 v18, v14

    goto/16 :goto_3e

    :pswitch_d
    move-object/from16 v2, p2

    move/from16 v4, p4

    move-object/from16 v6, p6

    move/from16 v9, v19

    move/from16 v10, v28

    const/4 v3, 0x2

    if-ne v8, v3, :cond_1e

    check-cast v7, Lcom/google/android/gms/internal/ads/zziia;

    array-length v3, v2

    invoke-static {v2, v10, v3, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzc([BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    iget v5, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    add-int/2addr v5, v3

    :goto_1d
    if-ge v3, v5, :cond_1c

    invoke-static {v2, v3, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzd([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    move-object/from16 v19, v11

    iget-wide v11, v6, Lcom/google/android/gms/internal/ads/zzifl;->zzb:J

    const/16 v27, 0x1

    ushr-long v23, v11, v27

    and-long v11, v11, v21

    neg-long v11, v11

    xor-long v11, v23, v11

    invoke-virtual {v7, v11, v12}, Lcom/google/android/gms/internal/ads/zziia;->zzd(J)V

    move-object/from16 v12, p1

    move-object/from16 v11, v19

    goto :goto_1d

    :cond_1c
    move-object/from16 v19, v11

    if-ne v3, v5, :cond_1d

    :goto_1e
    move v5, v3

    :goto_1f
    move-object v11, v6

    move v12, v10

    move-object/from16 v29, v15

    move/from16 v28, v18

    move v10, v4

    goto :goto_1b

    :cond_1d
    new-instance v2, Lcom/google/android/gms/internal/ads/zzihu;

    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/ads/zzihu;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_1e
    move-object/from16 v19, v11

    if-nez v8, :cond_20

    check-cast v7, Lcom/google/android/gms/internal/ads/zziia;

    invoke-static {v2, v10, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzd([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v1

    iget-wide v11, v6, Lcom/google/android/gms/internal/ads/zzifl;->zzb:J

    const/16 v27, 0x1

    ushr-long v23, v11, v27

    and-long v11, v11, v21

    neg-long v11, v11

    xor-long v11, v23, v11

    invoke-virtual {v7, v11, v12}, Lcom/google/android/gms/internal/ads/zziia;->zzd(J)V

    :goto_20
    if-ge v1, v4, :cond_1f

    invoke-static {v2, v1, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    iget v5, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-ne v9, v5, :cond_1f

    invoke-static {v2, v3, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzd([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v1

    iget-wide v11, v6, Lcom/google/android/gms/internal/ads/zzifl;->zzb:J

    const/16 v27, 0x1

    ushr-long v23, v11, v27

    and-long v11, v11, v21

    neg-long v11, v11

    xor-long v11, v23, v11

    invoke-virtual {v7, v11, v12}, Lcom/google/android/gms/internal/ads/zziia;->zzd(J)V

    goto :goto_20

    :cond_1f
    move v5, v1

    goto :goto_1f

    :cond_20
    move-object v11, v6

    move v12, v10

    move-object/from16 v29, v15

    move/from16 v28, v18

    move v10, v4

    :goto_21
    move/from16 v18, v14

    move-object v4, v2

    goto/16 :goto_3e

    :pswitch_e
    move-object/from16 v2, p2

    move/from16 v4, p4

    move-object/from16 v6, p6

    move/from16 v9, v19

    move/from16 v10, v28

    const/4 v3, 0x2

    move-object/from16 v19, v11

    if-ne v8, v3, :cond_23

    check-cast v7, Lcom/google/android/gms/internal/ads/zzihd;

    array-length v3, v2

    invoke-static {v2, v10, v3, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzc([BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    iget v5, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    add-int/2addr v5, v3

    :goto_22
    if-ge v3, v5, :cond_21

    invoke-static {v2, v3, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    iget v8, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    ushr-int/lit8 v11, v8, 0x1

    const/16 v27, 0x1

    and-int/lit8 v8, v8, 0x1

    neg-int v8, v8

    xor-int/2addr v8, v11

    invoke-virtual {v7, v8}, Lcom/google/android/gms/internal/ads/zzihd;->zzi(I)V

    goto :goto_22

    :cond_21
    if-ne v3, v5, :cond_22

    goto/16 :goto_1e

    :cond_22
    new-instance v2, Lcom/google/android/gms/internal/ads/zzihu;

    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/ads/zzihu;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_23
    if-nez v8, :cond_20

    check-cast v7, Lcom/google/android/gms/internal/ads/zzihd;

    invoke-static {v2, v10, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v1

    iget v3, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    ushr-int/lit8 v5, v3, 0x1

    const/16 v27, 0x1

    and-int/lit8 v3, v3, 0x1

    neg-int v3, v3

    xor-int/2addr v3, v5

    invoke-virtual {v7, v3}, Lcom/google/android/gms/internal/ads/zzihd;->zzi(I)V

    :goto_23
    if-ge v1, v4, :cond_1f

    invoke-static {v2, v1, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    iget v5, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-ne v9, v5, :cond_1f

    invoke-static {v2, v3, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v1

    iget v3, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    ushr-int/lit8 v5, v3, 0x1

    const/16 v27, 0x1

    and-int/lit8 v3, v3, 0x1

    neg-int v3, v3

    xor-int/2addr v3, v5

    invoke-virtual {v7, v3}, Lcom/google/android/gms/internal/ads/zzihd;->zzi(I)V

    goto :goto_23

    :pswitch_f
    move-object/from16 v2, p2

    move/from16 v4, p4

    move-object/from16 v6, p6

    move/from16 v9, v19

    move/from16 v10, v28

    const/4 v3, 0x2

    move-object/from16 v19, v11

    if-ne v8, v3, :cond_24

    invoke-static {v2, v10, v7, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzn([BILcom/google/android/gms/internal/ads/zziho;Lcom/google/android/gms/internal/ads/zzifl;)I

    move-result v1

    move-object v5, v7

    move v11, v9

    move v12, v10

    move v8, v1

    move-object v9, v2

    move v10, v4

    move-object v7, v6

    goto :goto_24

    :cond_24
    if-nez v8, :cond_25

    move-object v5, v7

    move v1, v9

    move v3, v10

    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzm(I[BIILcom/google/android/gms/internal/ads/zziho;Lcom/google/android/gms/internal/ads/zzifl;)I

    move-result v7

    move v11, v1

    move v12, v3

    move v1, v7

    move-object v9, v2

    move v10, v4

    move-object v7, v6

    move v8, v1

    :goto_24
    invoke-direct {v0, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzs(I)Lcom/google/android/gms/internal/ads/zzihi;

    move-result-object v4

    move-object v3, v5

    const/4 v5, 0x0

    iget-object v6, v0, Lcom/google/android/gms/internal/ads/zziil;->zzm:Lcom/google/android/gms/internal/ads/zzijk;

    move-object/from16 v1, p1

    move/from16 v2, v18

    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zzija;->zzG(Ljava/lang/Object;ILjava/util/List;Lcom/google/android/gms/internal/ads/zzihi;Ljava/lang/Object;Lcom/google/android/gms/internal/ads/zzijk;)Ljava/lang/Object;

    move/from16 v28, v2

    move v5, v8

    move-object v4, v9

    move v9, v11

    move/from16 v18, v14

    move-object/from16 v29, v15

    move-object v11, v7

    goto/16 :goto_3f

    :cond_25
    move v11, v9

    move v12, v10

    move-object/from16 v29, v15

    move/from16 v28, v18

    move v10, v4

    move-object v11, v6

    goto/16 :goto_21

    :pswitch_10
    move/from16 v3, v19

    move-object/from16 v19, v11

    move v11, v3

    move-object/from16 v9, p2

    move/from16 v10, p4

    move-object v5, v7

    move/from16 v12, v28

    const/4 v3, 0x2

    move-object/from16 v7, p6

    if-ne v8, v3, :cond_29

    array-length v1, v9

    invoke-static {v9, v12, v1, v7}, Lcom/google/android/gms/internal/ads/zzifm;->zzc([BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v1

    iget v2, v7, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-nez v2, :cond_26

    sget-object v2, Lcom/google/android/gms/internal/ads/zzifx;->zza:Lcom/google/android/gms/internal/ads/zzifx;

    invoke-interface {v5, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_26

    :cond_26
    invoke-static {v9, v1, v2}, Lcom/google/android/gms/internal/ads/zzifx;->zzt([BII)Lcom/google/android/gms/internal/ads/zzifx;

    move-result-object v3

    invoke-interface {v5, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_25
    add-int/2addr v1, v2

    :goto_26
    if-ge v1, v10, :cond_28

    invoke-static {v9, v1, v7}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    iget v3, v7, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-ne v11, v3, :cond_28

    array-length v1, v9

    invoke-static {v9, v2, v1, v7}, Lcom/google/android/gms/internal/ads/zzifm;->zzc([BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v1

    iget v2, v7, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-nez v2, :cond_27

    sget-object v2, Lcom/google/android/gms/internal/ads/zzifx;->zza:Lcom/google/android/gms/internal/ads/zzifx;

    invoke-interface {v5, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_26

    :cond_27
    invoke-static {v9, v1, v2}, Lcom/google/android/gms/internal/ads/zzifx;->zzt([BII)Lcom/google/android/gms/internal/ads/zzifx;

    move-result-object v3

    invoke-interface {v5, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_25

    :cond_28
    move v5, v1

    move-object v4, v9

    move v9, v11

    move-object/from16 v29, v15

    move/from16 v28, v18

    move-object v11, v7

    move/from16 v18, v14

    goto/16 :goto_3f

    :cond_29
    move-object v4, v9

    move v9, v11

    move-object/from16 v29, v15

    move/from16 v28, v18

    move-object v11, v7

    goto/16 :goto_1c

    :pswitch_11
    move/from16 v3, v19

    move-object/from16 v19, v11

    move v11, v3

    move-object/from16 v9, p2

    move/from16 v10, p4

    move-object v5, v7

    move/from16 v12, v28

    const/4 v3, 0x2

    move-object/from16 v7, p6

    if-ne v8, v3, :cond_29

    invoke-direct {v0, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v1

    move-object v6, v5

    move-object v3, v9

    move v5, v10

    move v2, v11

    move v4, v12

    move/from16 v11, v18

    invoke-static/range {v1 .. v7}, Lcom/google/android/gms/internal/ads/zzifm;->zzo(Lcom/google/android/gms/internal/ads/zziiz;I[BIILcom/google/android/gms/internal/ads/zziho;Lcom/google/android/gms/internal/ads/zzifl;)I

    move-result v1

    move-object v6, v7

    move-object v7, v3

    move v9, v2

    move-object v4, v7

    move/from16 v28, v11

    move/from16 v18, v14

    move-object/from16 v29, v15

    move v5, v1

    :goto_27
    move-object v11, v6

    goto/16 :goto_3f

    :pswitch_12
    move/from16 v4, p4

    move-object/from16 v6, p6

    move-wide/from16 v25, v9

    move/from16 v1, v19

    move/from16 v9, v28

    const/4 v3, 0x2

    move-object v10, v7

    move-object/from16 v19, v11

    move/from16 v11, v18

    move-object/from16 v7, p2

    if-ne v8, v3, :cond_33

    const-wide/32 v21, 0x20000000

    and-long v21, v25, v21

    cmp-long v3, v21, v23

    if-nez v3, :cond_2d

    array-length v2, v7

    invoke-static {v7, v9, v2, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzc([BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    iget v3, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-nez v3, :cond_2a

    invoke-interface {v10, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move/from16 v18, v14

    goto :goto_29

    :cond_2a
    new-instance v8, Ljava/lang/String;

    move/from16 v18, v14

    sget-object v14, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v8, v7, v2, v3, v14}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    invoke-interface {v10, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_28
    add-int/2addr v2, v3

    :goto_29
    if-ge v2, v4, :cond_2c

    invoke-static {v7, v2, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    iget v8, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-ne v1, v8, :cond_2c

    array-length v2, v7

    invoke-static {v7, v3, v2, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzc([BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    iget v3, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-nez v3, :cond_2b

    invoke-interface {v10, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_29

    :cond_2b
    new-instance v8, Ljava/lang/String;

    sget-object v14, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v8, v7, v2, v3, v14}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    invoke-interface {v10, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_28

    :cond_2c
    move v5, v2

    move v10, v4

    move-object v4, v7

    move v12, v9

    move/from16 v28, v11

    move-object/from16 v29, v15

    move v9, v1

    goto :goto_27

    :cond_2d
    move/from16 v18, v14

    array-length v3, v7

    invoke-static {v7, v9, v3, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzc([BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    iget v8, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-nez v8, :cond_2e

    invoke-interface {v10, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move/from16 v28, v11

    goto :goto_2a

    :cond_2e
    add-int v14, v3, v8

    invoke-static {v7, v3, v14}, Lcom/google/android/gms/internal/ads/zzijw;->zzb([BII)Z

    move-result v21

    if-eqz v21, :cond_32

    move/from16 p3, v14

    new-instance v14, Ljava/lang/String;

    move/from16 v28, v11

    sget-object v11, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v14, v7, v3, v8, v11}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    invoke-interface {v10, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move/from16 v3, p3

    :goto_2a
    if-ge v3, v4, :cond_31

    invoke-static {v7, v3, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v8

    iget v11, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-ne v1, v11, :cond_31

    array-length v3, v7

    invoke-static {v7, v8, v3, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzc([BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    iget v8, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-nez v8, :cond_2f

    invoke-interface {v10, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2a

    :cond_2f
    add-int v11, v3, v8

    invoke-static {v7, v3, v11}, Lcom/google/android/gms/internal/ads/zzijw;->zzb([BII)Z

    move-result v14

    if-eqz v14, :cond_30

    new-instance v14, Ljava/lang/String;

    move/from16 v21, v1

    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v14, v7, v3, v8, v1}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    invoke-interface {v10, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move v3, v11

    move/from16 v1, v21

    goto :goto_2a

    :cond_30
    new-instance v1, Lcom/google/android/gms/internal/ads/zzihu;

    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/zzihu;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_31
    move/from16 v21, v1

    move v5, v3

    move v10, v4

    move-object v11, v6

    move-object v4, v7

    move v12, v9

    move-object/from16 v29, v15

    move/from16 v9, v21

    goto/16 :goto_3f

    :cond_32
    new-instance v1, Lcom/google/android/gms/internal/ads/zzihu;

    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/zzihu;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_33
    move/from16 v28, v11

    move/from16 v18, v14

    move v10, v4

    move-object v11, v6

    move-object v4, v7

    move v12, v9

    move-object/from16 v29, v15

    move v9, v1

    goto/16 :goto_3e

    :pswitch_13
    move/from16 v4, p4

    move-object/from16 v6, p6

    move-object v10, v7

    move/from16 v2, v19

    move/from16 v9, v28

    const/4 v3, 0x2

    move-object/from16 v7, p2

    move-object/from16 v19, v11

    move/from16 v28, v18

    move/from16 v18, v14

    if-ne v8, v3, :cond_37

    move-object v3, v10

    check-cast v3, Lcom/google/android/gms/internal/ads/zzifn;

    array-length v5, v7

    invoke-static {v7, v9, v5, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzc([BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v5

    iget v8, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    add-int/2addr v8, v5

    :goto_2b
    if-ge v5, v8, :cond_35

    invoke-static {v7, v5, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzd([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v5

    iget-wide v10, v6, Lcom/google/android/gms/internal/ads/zzifl;->zzb:J

    cmp-long v10, v10, v23

    if-eqz v10, :cond_34

    const/4 v10, 0x1

    goto :goto_2c

    :cond_34
    const/4 v10, 0x0

    :goto_2c
    invoke-virtual {v3, v10}, Lcom/google/android/gms/internal/ads/zzifn;->zzg(Z)V

    goto :goto_2b

    :cond_35
    if-ne v5, v8, :cond_36

    :goto_2d
    move v10, v4

    move-object v11, v6

    move-object v4, v7

    move v12, v9

    move-object/from16 v29, v15

    move v9, v2

    goto/16 :goto_3f

    :cond_36
    new-instance v2, Lcom/google/android/gms/internal/ads/zzihu;

    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/ads/zzihu;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_37
    if-nez v8, :cond_3b

    move-object v1, v10

    check-cast v1, Lcom/google/android/gms/internal/ads/zzifn;

    invoke-static {v7, v9, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzd([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    iget-wide v10, v6, Lcom/google/android/gms/internal/ads/zzifl;->zzb:J

    cmp-long v5, v10, v23

    if-eqz v5, :cond_38

    const/4 v5, 0x1

    goto :goto_2e

    :cond_38
    const/4 v5, 0x0

    :goto_2e
    invoke-virtual {v1, v5}, Lcom/google/android/gms/internal/ads/zzifn;->zzg(Z)V

    :goto_2f
    if-ge v3, v4, :cond_3a

    invoke-static {v7, v3, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v5

    iget v8, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-ne v2, v8, :cond_3a

    invoke-static {v7, v5, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzd([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    iget-wide v10, v6, Lcom/google/android/gms/internal/ads/zzifl;->zzb:J

    cmp-long v5, v10, v23

    if-eqz v5, :cond_39

    const/4 v5, 0x1

    goto :goto_30

    :cond_39
    const/4 v5, 0x0

    :goto_30
    invoke-virtual {v1, v5}, Lcom/google/android/gms/internal/ads/zzifn;->zzg(Z)V

    goto :goto_2f

    :cond_3a
    move v5, v3

    goto :goto_2d

    :cond_3b
    move v10, v4

    move-object v11, v6

    move-object v4, v7

    move v12, v9

    move-object/from16 v29, v15

    move v9, v2

    goto/16 :goto_3e

    :pswitch_14
    move/from16 v4, p4

    move-object/from16 v6, p6

    move-object v10, v7

    move/from16 v2, v19

    move/from16 v9, v28

    const/4 v3, 0x2

    move-object/from16 v7, p2

    move-object/from16 v19, v11

    move/from16 v28, v18

    move/from16 v18, v14

    if-ne v8, v3, :cond_3e

    move-object v3, v10

    check-cast v3, Lcom/google/android/gms/internal/ads/zzihd;

    array-length v5, v7

    invoke-static {v7, v9, v5, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzc([BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v5

    iget v8, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    add-int v10, v5, v8

    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/zzihd;->size()I

    move-result v11

    div-int/lit8 v8, v8, 0x4

    add-int/2addr v8, v11

    invoke-virtual {v3, v8}, Lcom/google/android/gms/internal/ads/zzihd;->zzj(I)V

    :goto_31
    if-ge v5, v10, :cond_3c

    invoke-static {v7, v5}, Lcom/google/android/gms/internal/ads/zzifm;->zze([BI)I

    move-result v8

    invoke-virtual {v3, v8}, Lcom/google/android/gms/internal/ads/zzihd;->zzi(I)V

    add-int/lit8 v5, v5, 0x4

    goto :goto_31

    :cond_3c
    if-ne v5, v10, :cond_3d

    goto/16 :goto_2d

    :cond_3d
    new-instance v2, Lcom/google/android/gms/internal/ads/zzihu;

    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/ads/zzihu;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_3e
    const/4 v5, 0x5

    if-ne v8, v5, :cond_3b

    add-int/lit8 v1, v9, 0x4

    move-object v3, v10

    check-cast v3, Lcom/google/android/gms/internal/ads/zzihd;

    invoke-static {v7, v9}, Lcom/google/android/gms/internal/ads/zzifm;->zze([BI)I

    move-result v5

    invoke-virtual {v3, v5}, Lcom/google/android/gms/internal/ads/zzihd;->zzi(I)V

    :goto_32
    if-ge v1, v4, :cond_3f

    invoke-static {v7, v1, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v5

    iget v8, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-ne v2, v8, :cond_3f

    invoke-static {v7, v5}, Lcom/google/android/gms/internal/ads/zzifm;->zze([BI)I

    move-result v1

    invoke-virtual {v3, v1}, Lcom/google/android/gms/internal/ads/zzihd;->zzi(I)V

    add-int/lit8 v1, v5, 0x4

    goto :goto_32

    :cond_3f
    :goto_33
    move v5, v1

    goto/16 :goto_2d

    :pswitch_15
    move/from16 v4, p4

    move-object/from16 v6, p6

    move-object v10, v7

    move/from16 v2, v19

    move/from16 v9, v28

    const/4 v3, 0x2

    move-object/from16 v7, p2

    move-object/from16 v19, v11

    move/from16 v28, v18

    move/from16 v18, v14

    if-ne v8, v3, :cond_42

    move-object v3, v10

    check-cast v3, Lcom/google/android/gms/internal/ads/zziia;

    array-length v5, v7

    invoke-static {v7, v9, v5, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzc([BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v5

    iget v8, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    add-int v10, v5, v8

    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/zziia;->size()I

    move-result v11

    div-int/lit8 v8, v8, 0x8

    add-int/2addr v8, v11

    invoke-virtual {v3, v8}, Lcom/google/android/gms/internal/ads/zziia;->zzi(I)V

    :goto_34
    if-ge v5, v10, :cond_40

    invoke-static {v7, v5}, Lcom/google/android/gms/internal/ads/zzifm;->zzf([BI)J

    move-result-wide v11

    invoke-virtual {v3, v11, v12}, Lcom/google/android/gms/internal/ads/zziia;->zzd(J)V

    add-int/lit8 v5, v5, 0x8

    goto :goto_34

    :cond_40
    if-ne v5, v10, :cond_41

    goto/16 :goto_2d

    :cond_41
    new-instance v2, Lcom/google/android/gms/internal/ads/zzihu;

    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/ads/zzihu;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_42
    const/4 v5, 0x1

    if-ne v8, v5, :cond_3b

    add-int/lit8 v1, v9, 0x8

    move-object v3, v10

    check-cast v3, Lcom/google/android/gms/internal/ads/zziia;

    invoke-static {v7, v9}, Lcom/google/android/gms/internal/ads/zzifm;->zzf([BI)J

    move-result-wide v10

    invoke-virtual {v3, v10, v11}, Lcom/google/android/gms/internal/ads/zziia;->zzd(J)V

    :goto_35
    if-ge v1, v4, :cond_3f

    invoke-static {v7, v1, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v5

    iget v8, v6, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-ne v2, v8, :cond_3f

    invoke-static {v7, v5}, Lcom/google/android/gms/internal/ads/zzifm;->zzf([BI)J

    move-result-wide v10

    invoke-virtual {v3, v10, v11}, Lcom/google/android/gms/internal/ads/zziia;->zzd(J)V

    add-int/lit8 v1, v5, 0x8

    goto :goto_35

    :pswitch_16
    move/from16 v4, p4

    move-object/from16 v6, p6

    move-object v10, v7

    move/from16 v2, v19

    move/from16 v9, v28

    const/4 v3, 0x2

    move-object/from16 v7, p2

    move-object/from16 v19, v11

    move/from16 v28, v18

    move/from16 v18, v14

    if-ne v8, v3, :cond_43

    invoke-static {v7, v9, v10, v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzn([BILcom/google/android/gms/internal/ads/zziho;Lcom/google/android/gms/internal/ads/zzifl;)I

    move-result v1

    goto :goto_33

    :cond_43
    if-nez v8, :cond_44

    move v1, v2

    move-object v2, v7

    move v3, v9

    move-object v5, v10

    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzm(I[BIILcom/google/android/gms/internal/ads/zziho;Lcom/google/android/gms/internal/ads/zzifl;)I

    move-result v5

    move v9, v1

    move v12, v3

    move v10, v4

    move-object v11, v6

    move-object v4, v2

    :goto_36
    move-object/from16 v29, v15

    goto/16 :goto_3f

    :cond_44
    move v10, v4

    move-object v11, v6

    move-object v4, v7

    move v12, v9

    move v9, v2

    :cond_45
    move-object/from16 v29, v15

    goto/16 :goto_3e

    :pswitch_17
    move-object/from16 v4, p2

    move/from16 v10, p4

    move-object v5, v7

    move/from16 v9, v19

    move/from16 v12, v28

    const/4 v3, 0x2

    move-object/from16 v19, v11

    move/from16 v28, v18

    move-object/from16 v11, p6

    move/from16 v18, v14

    if-ne v8, v3, :cond_48

    move-object v7, v5

    check-cast v7, Lcom/google/android/gms/internal/ads/zziia;

    array-length v2, v4

    invoke-static {v4, v12, v2, v11}, Lcom/google/android/gms/internal/ads/zzifm;->zzc([BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    iget v3, v11, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    add-int/2addr v3, v2

    :goto_37
    if-ge v2, v3, :cond_46

    invoke-static {v4, v2, v11}, Lcom/google/android/gms/internal/ads/zzifm;->zzd([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    iget-wide v5, v11, Lcom/google/android/gms/internal/ads/zzifl;->zzb:J

    invoke-virtual {v7, v5, v6}, Lcom/google/android/gms/internal/ads/zziia;->zzd(J)V

    goto :goto_37

    :cond_46
    if-ne v2, v3, :cond_47

    :goto_38
    move v5, v2

    goto :goto_36

    :cond_47
    new-instance v2, Lcom/google/android/gms/internal/ads/zzihu;

    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/ads/zzihu;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_48
    if-nez v8, :cond_45

    move-object v7, v5

    check-cast v7, Lcom/google/android/gms/internal/ads/zziia;

    invoke-static {v4, v12, v11}, Lcom/google/android/gms/internal/ads/zzifm;->zzd([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v1

    iget-wide v2, v11, Lcom/google/android/gms/internal/ads/zzifl;->zzb:J

    invoke-virtual {v7, v2, v3}, Lcom/google/android/gms/internal/ads/zziia;->zzd(J)V

    :goto_39
    if-ge v1, v10, :cond_49

    invoke-static {v4, v1, v11}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    iget v3, v11, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-ne v9, v3, :cond_49

    invoke-static {v4, v2, v11}, Lcom/google/android/gms/internal/ads/zzifm;->zzd([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v1

    iget-wide v2, v11, Lcom/google/android/gms/internal/ads/zzifl;->zzb:J

    invoke-virtual {v7, v2, v3}, Lcom/google/android/gms/internal/ads/zziia;->zzd(J)V

    goto :goto_39

    :cond_49
    move v5, v1

    goto :goto_36

    :pswitch_18
    move-object/from16 v4, p2

    move/from16 v10, p4

    move-object v5, v7

    move/from16 v9, v19

    move/from16 v12, v28

    const/4 v3, 0x2

    move-object/from16 v19, v11

    move/from16 v28, v18

    move-object/from16 v11, p6

    move/from16 v18, v14

    if-ne v8, v3, :cond_4c

    move-object v7, v5

    check-cast v7, Lcom/google/android/gms/internal/ads/zzigt;

    array-length v2, v4

    invoke-static {v4, v12, v2, v11}, Lcom/google/android/gms/internal/ads/zzifm;->zzc([BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    iget v3, v11, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    add-int v5, v2, v3

    invoke-virtual {v7}, Lcom/google/android/gms/internal/ads/zzigt;->size()I

    move-result v6

    div-int/lit8 v3, v3, 0x4

    add-int/2addr v3, v6

    invoke-virtual {v7, v3}, Lcom/google/android/gms/internal/ads/zzigt;->zzi(I)V

    :goto_3a
    if-ge v2, v5, :cond_4a

    invoke-static {v4, v2}, Lcom/google/android/gms/internal/ads/zzifm;->zze([BI)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    invoke-virtual {v7, v3}, Lcom/google/android/gms/internal/ads/zzigt;->zzg(F)V

    add-int/lit8 v2, v2, 0x4

    goto :goto_3a

    :cond_4a
    if-ne v2, v5, :cond_4b

    goto :goto_38

    :cond_4b
    new-instance v2, Lcom/google/android/gms/internal/ads/zzihu;

    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/ads/zzihu;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_4c
    const/4 v2, 0x5

    if-ne v8, v2, :cond_45

    add-int/lit8 v6, v12, 0x4

    move-object v7, v5

    check-cast v7, Lcom/google/android/gms/internal/ads/zzigt;

    invoke-static {v4, v12}, Lcom/google/android/gms/internal/ads/zzifm;->zze([BI)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    invoke-virtual {v7, v1}, Lcom/google/android/gms/internal/ads/zzigt;->zzg(F)V

    :goto_3b
    if-ge v6, v10, :cond_4d

    invoke-static {v4, v6, v11}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v1

    iget v2, v11, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-ne v9, v2, :cond_4d

    invoke-static {v4, v1}, Lcom/google/android/gms/internal/ads/zzifm;->zze([BI)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    invoke-virtual {v7, v2}, Lcom/google/android/gms/internal/ads/zzigt;->zzg(F)V

    add-int/lit8 v6, v1, 0x4

    goto :goto_3b

    :cond_4d
    move v5, v6

    goto/16 :goto_36

    :pswitch_19
    move-object/from16 v4, p2

    move/from16 v10, p4

    move-object v5, v7

    move/from16 v9, v19

    move/from16 v12, v28

    const/4 v3, 0x2

    move-object/from16 v19, v11

    move/from16 v28, v18

    move-object/from16 v11, p6

    move/from16 v18, v14

    if-ne v8, v3, :cond_50

    move-object v7, v5

    check-cast v7, Lcom/google/android/gms/internal/ads/zzigj;

    array-length v2, v4

    invoke-static {v4, v12, v2, v11}, Lcom/google/android/gms/internal/ads/zzifm;->zzc([BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    iget v3, v11, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    add-int v5, v2, v3

    invoke-virtual {v7}, Lcom/google/android/gms/internal/ads/zzigj;->size()I

    move-result v6

    div-int/lit8 v3, v3, 0x8

    add-int/2addr v3, v6

    invoke-virtual {v7, v3}, Lcom/google/android/gms/internal/ads/zzigj;->zzi(I)V

    :goto_3c
    if-ge v2, v5, :cond_4e

    invoke-static {v4, v2}, Lcom/google/android/gms/internal/ads/zzifm;->zzf([BI)J

    move-result-wide v21

    move-object/from16 v29, v15

    invoke-static/range {v21 .. v22}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v14

    invoke-virtual {v7, v14, v15}, Lcom/google/android/gms/internal/ads/zzigj;->zzg(D)V

    add-int/lit8 v2, v2, 0x8

    move-object/from16 v15, v29

    goto :goto_3c

    :cond_4e
    move-object/from16 v29, v15

    if-ne v2, v5, :cond_4f

    move v5, v2

    goto :goto_3f

    :cond_4f
    new-instance v2, Lcom/google/android/gms/internal/ads/zzihu;

    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/ads/zzihu;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_50
    move-object/from16 v29, v15

    const/4 v2, 0x1

    if-ne v8, v2, :cond_52

    add-int/lit8 v6, v12, 0x8

    move-object v7, v5

    check-cast v7, Lcom/google/android/gms/internal/ads/zzigj;

    invoke-static {v4, v12}, Lcom/google/android/gms/internal/ads/zzifm;->zzf([BI)J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v1

    invoke-virtual {v7, v1, v2}, Lcom/google/android/gms/internal/ads/zzigj;->zzg(D)V

    :goto_3d
    if-ge v6, v10, :cond_51

    invoke-static {v4, v6, v11}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v1

    iget v2, v11, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-ne v9, v2, :cond_51

    invoke-static {v4, v1}, Lcom/google/android/gms/internal/ads/zzifm;->zzf([BI)J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v2

    invoke-virtual {v7, v2, v3}, Lcom/google/android/gms/internal/ads/zzigj;->zzg(D)V

    add-int/lit8 v6, v1, 0x8

    goto :goto_3d

    :cond_51
    move v5, v6

    goto :goto_3f

    :cond_52
    :goto_3e
    move v5, v12

    :goto_3f
    if-eq v5, v12, :cond_53

    move-object/from16 v2, p1

    move-object v3, v4

    move v15, v9

    move v4, v10

    move-object v6, v11

    move v8, v13

    move/from16 v14, v18

    move/from16 v9, v20

    move/from16 v7, v28

    move-object/from16 v1, v29

    goto/16 :goto_7

    :cond_53
    move-object/from16 v14, p1

    move/from16 v10, p5

    move-object v12, v4

    move v3, v5

    move v2, v9

    move-object v1, v11

    move v8, v13

    move-object/from16 v21, v19

    move/from16 v9, v20

    move/from16 v11, v28

    move-object/from16 v15, v29

    goto/16 :goto_4f

    :cond_54
    move/from16 v10, p4

    move v12, v4

    move/from16 v20, v9

    move-object/from16 v29, v15

    move/from16 v9, v19

    move/from16 v1, v28

    move-object/from16 v4, p2

    move-object/from16 v19, v11

    move/from16 v28, v18

    move-object/from16 v11, p6

    move/from16 v18, v14

    const/16 v14, 0x32

    if-ne v3, v14, :cond_5f

    const/4 v14, 0x2

    if-ne v8, v14, :cond_5e

    invoke-direct {v0, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzr(I)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v14, p1

    move-object/from16 v15, v29

    invoke-virtual {v15, v14, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lcom/google/android/gms/internal/ads/zziie;->zza(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_55

    invoke-static {}, Lcom/google/android/gms/internal/ads/zziid;->zza()Lcom/google/android/gms/internal/ads/zziid;

    move-result-object v3

    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/zziid;->zzc()Lcom/google/android/gms/internal/ads/zziid;

    move-result-object v3

    invoke-static {v3, v2}, Lcom/google/android/gms/internal/ads/zziie;->zzb(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v15, v14, v6, v7, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    move-object v2, v3

    :cond_55
    check-cast v1, Lcom/google/android/gms/internal/ads/zziic;

    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/zziic;->zze()Lcom/google/android/gms/internal/ads/zziib;

    move-result-object v7

    move-object v8, v2

    check-cast v8, Lcom/google/android/gms/internal/ads/zziid;

    invoke-static {v4, v12, v10, v11}, Lcom/google/android/gms/internal/ads/zzifm;->zzc([BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v1

    iget v2, v11, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    add-int/2addr v2, v1

    iget-object v3, v7, Lcom/google/android/gms/internal/ads/zziib;->zzb:Ljava/lang/Object;

    iget-object v5, v7, Lcom/google/android/gms/internal/ads/zziib;->zzd:Ljava/lang/Object;

    move-object v6, v5

    :goto_40
    if-ge v1, v2, :cond_5b

    move/from16 p3, v2

    add-int/lit8 v2, v1, 0x1

    aget-byte v1, v4, v1

    if-gez v1, :cond_56

    invoke-static {v1, v4, v2, v11}, Lcom/google/android/gms/internal/ads/zzifm;->zzb(I[BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    iget v1, v11, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    :cond_56
    move/from16 v21, v2

    ushr-int/lit8 v2, v1, 0x3

    move-object/from16 v22, v3

    and-int/lit8 v3, v1, 0x7

    const/4 v4, 0x1

    if-eq v2, v4, :cond_59

    const/4 v4, 0x2

    if-eq v2, v4, :cond_57

    move-object/from16 v4, p2

    move v3, v10

    move/from16 v2, v21

    move-object/from16 v10, v22

    move-object/from16 v21, v5

    move-object v5, v11

    move/from16 v11, p3

    goto/16 :goto_42

    :cond_57
    iget-object v4, v7, Lcom/google/android/gms/internal/ads/zziib;->zzc:Lcom/google/android/gms/internal/ads/zzijx;

    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/zzijx;->zzb()I

    move-result v2

    if-ne v3, v2, :cond_58

    move-object v2, v5

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    move/from16 v1, v21

    move-object/from16 v21, v2

    move v2, v1

    move-object/from16 v1, p2

    move v3, v10

    move-object v6, v11

    move-object/from16 v10, v22

    move/from16 v11, p3

    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zziil;->zzR([BIILcom/google/android/gms/internal/ads/zzijx;Ljava/lang/Class;Lcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    move-object v4, v6

    iget-object v6, v4, Lcom/google/android/gms/internal/ads/zzifl;->zzc:Ljava/lang/Object;

    move v1, v2

    move-object v3, v10

    move v2, v11

    move-object/from16 v5, v21

    move/from16 v10, p4

    move-object v11, v4

    move-object/from16 v4, p2

    goto :goto_40

    :cond_58
    move-object v4, v11

    move/from16 v2, v21

    move-object/from16 v10, v22

    move/from16 v11, p3

    move-object/from16 v21, v5

    move/from16 v3, p4

    move-object v5, v4

    move-object/from16 v4, p2

    goto :goto_42

    :cond_59
    move/from16 v11, p3

    move/from16 v2, v21

    move-object/from16 v10, v22

    move-object/from16 v21, v5

    iget-object v4, v7, Lcom/google/android/gms/internal/ads/zziib;->zza:Lcom/google/android/gms/internal/ads/zzijx;

    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/zzijx;->zzb()I

    move-result v5

    if-ne v3, v5, :cond_5a

    const/4 v5, 0x0

    move-object/from16 v1, p2

    move/from16 v3, p4

    move-object v10, v6

    move-object/from16 v6, p6

    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zziil;->zzR([BIILcom/google/android/gms/internal/ads/zzijx;Ljava/lang/Class;Lcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    move-object v4, v1

    move-object v5, v6

    iget-object v1, v5, Lcom/google/android/gms/internal/ads/zzifl;->zzc:Ljava/lang/Object;

    move-object v6, v10

    move v10, v3

    move-object v3, v1

    move v1, v2

    :goto_41
    move v2, v11

    move-object v11, v5

    move-object/from16 v5, v21

    goto/16 :goto_40

    :cond_5a
    move-object/from16 v4, p2

    move/from16 v3, p4

    move-object/from16 v5, p6

    :goto_42
    invoke-static {v1, v4, v2, v3, v5}, Lcom/google/android/gms/internal/ads/zzifm;->zzq(I[BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v1

    move-object v2, v10

    move v10, v3

    move-object v3, v2

    goto :goto_41

    :cond_5b
    move v5, v10

    move-object v10, v3

    move v3, v5

    move-object v5, v11

    move v11, v2

    if-ne v1, v11, :cond_5d

    invoke-interface {v8, v10, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eq v11, v12, :cond_5c

    move-object v1, v4

    move v4, v3

    move-object v3, v1

    move-object v6, v5

    move v5, v11

    move v8, v13

    move-object v2, v14

    move-object v1, v15

    move/from16 v14, v18

    move/from16 v7, v28

    const/4 v12, -0x1

    move v15, v9

    move/from16 v9, v20

    goto/16 :goto_0

    :cond_5c
    move/from16 v10, p5

    move-object v12, v4

    move-object v1, v5

    move v2, v9

    move v3, v11

    move v8, v13

    move-object/from16 v21, v19

    move/from16 v9, v20

    move/from16 v11, v28

    goto/16 :goto_4f

    :cond_5d
    new-instance v1, Lcom/google/android/gms/internal/ads/zzihu;

    move-object/from16 v10, v19

    invoke-direct {v1, v10}, Lcom/google/android/gms/internal/ads/zzihu;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_5e
    move-object/from16 v14, p1

    move v3, v10

    move-object v5, v11

    move-object/from16 v10, v19

    move-object/from16 v15, v29

    :goto_43
    move-object v1, v5

    move v2, v9

    move-object/from16 v21, v10

    move v3, v12

    move v8, v13

    move/from16 v9, v20

    move/from16 v11, v28

    move/from16 v10, p5

    move-object v12, v4

    goto/16 :goto_4f

    :cond_5f
    move-object/from16 v14, p1

    move-object/from16 v10, v19

    move-object/from16 v15, v29

    add-int/lit8 v11, v13, 0x2

    aget v11, v25, v11

    const v17, 0xfffff

    and-int v11, v11, v17

    move/from16 v19, v3

    int-to-long v3, v11

    packed-switch v19, :pswitch_data_2

    move-object/from16 v1, p6

    move v5, v9

    move-object/from16 v21, v10

    move/from16 v19, v13

    move/from16 v11, v28

    :goto_44
    move v13, v12

    move-object/from16 v12, p2

    goto/16 :goto_4c

    :pswitch_1a
    const/4 v3, 0x3

    if-ne v8, v3, :cond_60

    and-int/lit8 v1, v9, -0x8

    or-int/lit8 v6, v1, 0x4

    move/from16 v11, v28

    invoke-direct {v0, v14, v11, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzv(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v1

    invoke-direct {v0, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v2

    move-object/from16 v3, p2

    move/from16 v5, p4

    move-object/from16 v7, p6

    move v4, v12

    invoke-static/range {v1 .. v7}, Lcom/google/android/gms/internal/ads/zzifm;->zzl(Ljava/lang/Object;Lcom/google/android/gms/internal/ads/zziiz;[BIIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    move-object v5, v3

    move-object v3, v1

    move-object v1, v5

    move-object v5, v7

    invoke-direct {v0, v14, v11, v13, v3}, Lcom/google/android/gms/internal/ads/zziil;->zzw(Ljava/lang/Object;IILjava/lang/Object;)V

    :goto_45
    move-object/from16 v21, v10

    move/from16 v19, v13

    move v13, v12

    move-object v12, v1

    move-object v1, v5

    :goto_46
    move v5, v9

    goto/16 :goto_4d

    :cond_60
    move/from16 v11, v28

    move-object/from16 v1, p6

    move v5, v9

    move-object/from16 v21, v10

    move/from16 v19, v13

    goto :goto_44

    :pswitch_1b
    move-object/from16 v1, p2

    move-object/from16 v5, p6

    move/from16 v11, v28

    if-nez v8, :cond_61

    invoke-static {v1, v12, v5}, Lcom/google/android/gms/internal/ads/zzifm;->zzd([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    move/from16 v19, v9

    iget-wide v8, v5, Lcom/google/android/gms/internal/ads/zzifl;->zzb:J

    const/16 v27, 0x1

    ushr-long v23, v8, v27

    and-long v8, v8, v21

    neg-long v8, v8

    xor-long v8, v23, v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-virtual {v15, v14, v6, v7, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v15, v14, v3, v4, v11}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :goto_47
    move/from16 v21, v12

    move-object v12, v1

    move-object v1, v5

    move/from16 v5, v19

    move/from16 v19, v13

    move/from16 v13, v21

    move-object/from16 v21, v10

    goto/16 :goto_4d

    :cond_61
    move-object/from16 v21, v10

    move/from16 v19, v13

    move v13, v12

    move-object v12, v1

    move-object v1, v5

    :cond_62
    move v5, v9

    goto/16 :goto_4c

    :pswitch_1c
    move-object/from16 v1, p2

    move-object/from16 v5, p6

    move/from16 v19, v9

    move/from16 v11, v28

    if-nez v8, :cond_63

    invoke-static {v1, v12, v5}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    iget v8, v5, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    ushr-int/lit8 v9, v8, 0x1

    const/16 v27, 0x1

    and-int/lit8 v8, v8, 0x1

    neg-int v8, v8

    xor-int/2addr v8, v9

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v15, v14, v6, v7, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v15, v14, v3, v4, v11}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_47

    :cond_63
    move/from16 v21, v12

    move-object v12, v1

    move-object v1, v5

    move/from16 v5, v19

    move/from16 v19, v13

    move/from16 v13, v21

    move-object/from16 v21, v10

    goto/16 :goto_4c

    :pswitch_1d
    move-object/from16 v1, p2

    move-object/from16 v5, p6

    move/from16 v19, v9

    move/from16 v11, v28

    if-nez v8, :cond_63

    invoke-static {v1, v12, v5}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    iget v8, v5, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    invoke-direct {v0, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzs(I)Lcom/google/android/gms/internal/ads/zzihi;

    move-result-object v9

    if-eqz v9, :cond_64

    invoke-interface {v9, v8}, Lcom/google/android/gms/internal/ads/zzihi;->zza(I)Z

    move-result v9

    if-eqz v9, :cond_65

    :cond_64
    move/from16 v9, v19

    goto :goto_48

    :cond_65
    invoke-static {v14}, Lcom/google/android/gms/internal/ads/zziil;->zzh(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/zzijl;

    move-result-object v3

    int-to-long v6, v8

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    move/from16 v9, v19

    invoke-virtual {v3, v9, v4}, Lcom/google/android/gms/internal/ads/zzijl;->zzk(ILjava/lang/Object;)V

    goto/16 :goto_45

    :goto_48
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v15, v14, v6, v7, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v15, v14, v3, v4, v11}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_45

    :pswitch_1e
    move-object/from16 v1, p2

    move-object/from16 v5, p6

    move/from16 v11, v28

    const/4 v2, 0x2

    if-ne v8, v2, :cond_61

    invoke-static {v1, v12, v5}, Lcom/google/android/gms/internal/ads/zzifm;->zzh([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    iget-object v8, v5, Lcom/google/android/gms/internal/ads/zzifl;->zzc:Ljava/lang/Object;

    invoke-virtual {v15, v14, v6, v7, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v15, v14, v3, v4, v11}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_45

    :pswitch_1f
    move-object/from16 v1, p2

    move-object/from16 v5, p6

    move/from16 v11, v28

    const/4 v2, 0x2

    if-ne v8, v2, :cond_66

    invoke-direct {v0, v14, v11, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzv(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v1

    invoke-direct {v0, v13}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v2

    move-object/from16 v3, p2

    move-object v6, v5

    move v4, v12

    move/from16 v5, p4

    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzk(Ljava/lang/Object;Lcom/google/android/gms/internal/ads/zziiz;[BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    move-object v12, v3

    invoke-direct {v0, v14, v11, v13, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzw(Ljava/lang/Object;IILjava/lang/Object;)V

    move-object/from16 v1, p6

    move v5, v9

    move-object/from16 v21, v10

    move/from16 v19, v13

    move v13, v4

    goto/16 :goto_4d

    :cond_66
    move v4, v12

    move-object v12, v1

    move-object/from16 v1, p6

    move v5, v9

    move-object/from16 v21, v10

    move/from16 v19, v13

    move v13, v4

    goto/16 :goto_4c

    :pswitch_20
    move-object/from16 v21, v10

    move/from16 v19, v13

    move/from16 v11, v28

    const/4 v10, 0x2

    move/from16 v28, v1

    move v13, v12

    move-object/from16 v12, p2

    move-object/from16 v1, p6

    if-ne v8, v10, :cond_62

    array-length v8, v12

    invoke-static {v12, v13, v8, v1}, Lcom/google/android/gms/internal/ads/zzifm;->zzc([BIILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v8

    iget v10, v1, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    if-nez v10, :cond_67

    invoke-virtual {v15, v14, v6, v7, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_4a

    :cond_67
    add-int v5, v8, v10

    const/high16 v22, 0x20000000

    and-int v22, v28, v22

    if-eqz v22, :cond_69

    invoke-static {v12, v8, v5}, Lcom/google/android/gms/internal/ads/zzijw;->zzb([BII)Z

    move-result v22

    if-eqz v22, :cond_68

    goto :goto_49

    :cond_68
    new-instance v1, Lcom/google/android/gms/internal/ads/zzihu;

    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/zzihu;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_69
    :goto_49
    new-instance v2, Ljava/lang/String;

    move/from16 p3, v5

    sget-object v5, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v2, v12, v8, v10, v5}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    invoke-virtual {v15, v14, v6, v7, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    move/from16 v8, p3

    :goto_4a
    invoke-virtual {v15, v14, v3, v4, v11}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    move v2, v8

    goto/16 :goto_46

    :pswitch_21
    move-object/from16 v1, p6

    move-object/from16 v21, v10

    move/from16 v19, v13

    move/from16 v11, v28

    move v13, v12

    move-object/from16 v12, p2

    if-nez v8, :cond_62

    invoke-static {v12, v13, v1}, Lcom/google/android/gms/internal/ads/zzifm;->zzd([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    move v5, v9

    iget-wide v8, v1, Lcom/google/android/gms/internal/ads/zzifl;->zzb:J

    cmp-long v8, v8, v23

    if-eqz v8, :cond_6a

    const/16 v27, 0x1

    goto :goto_4b

    :cond_6a
    const/16 v27, 0x0

    :goto_4b
    invoke-static/range {v27 .. v27}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v8

    invoke-virtual {v15, v14, v6, v7, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v15, v14, v3, v4, v11}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_4d

    :pswitch_22
    move-object/from16 v1, p6

    move v5, v9

    move-object/from16 v21, v10

    move/from16 v19, v13

    move/from16 v11, v28

    const/4 v2, 0x5

    move v13, v12

    move-object/from16 v12, p2

    if-ne v8, v2, :cond_6b

    add-int/lit8 v2, v13, 0x4

    invoke-static {v12, v13}, Lcom/google/android/gms/internal/ads/zzifm;->zze([BI)I

    move-result v8

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v15, v14, v6, v7, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v15, v14, v3, v4, v11}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_4d

    :pswitch_23
    move-object/from16 v1, p6

    move v5, v9

    move-object/from16 v21, v10

    move/from16 v19, v13

    move/from16 v11, v28

    const/4 v2, 0x1

    move v13, v12

    move-object/from16 v12, p2

    if-ne v8, v2, :cond_6b

    add-int/lit8 v2, v13, 0x8

    invoke-static {v12, v13}, Lcom/google/android/gms/internal/ads/zzifm;->zzf([BI)J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-virtual {v15, v14, v6, v7, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v15, v14, v3, v4, v11}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_4d

    :pswitch_24
    move-object/from16 v1, p6

    move v5, v9

    move-object/from16 v21, v10

    move/from16 v19, v13

    move/from16 v11, v28

    move v13, v12

    move-object/from16 v12, p2

    if-nez v8, :cond_6b

    invoke-static {v12, v13, v1}, Lcom/google/android/gms/internal/ads/zzifm;->zza([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    iget v8, v1, Lcom/google/android/gms/internal/ads/zzifl;->zza:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v15, v14, v6, v7, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v15, v14, v3, v4, v11}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_4d

    :pswitch_25
    move-object/from16 v1, p6

    move v5, v9

    move-object/from16 v21, v10

    move/from16 v19, v13

    move/from16 v11, v28

    move v13, v12

    move-object/from16 v12, p2

    if-nez v8, :cond_6b

    invoke-static {v12, v13, v1}, Lcom/google/android/gms/internal/ads/zzifm;->zzd([BILcom/google/android/gms/internal/ads/zzifl;)I

    move-result v2

    iget-wide v8, v1, Lcom/google/android/gms/internal/ads/zzifl;->zzb:J

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-virtual {v15, v14, v6, v7, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v15, v14, v3, v4, v11}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_4d

    :pswitch_26
    move-object/from16 v1, p6

    move v5, v9

    move-object/from16 v21, v10

    move/from16 v19, v13

    move/from16 v11, v28

    const/4 v2, 0x5

    move v13, v12

    move-object/from16 v12, p2

    if-ne v8, v2, :cond_6b

    add-int/lit8 v2, v13, 0x4

    invoke-static {v12, v13}, Lcom/google/android/gms/internal/ads/zzifm;->zze([BI)I

    move-result v8

    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v8

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v15, v14, v6, v7, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v15, v14, v3, v4, v11}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_4d

    :pswitch_27
    move-object/from16 v1, p6

    move v5, v9

    move-object/from16 v21, v10

    move/from16 v19, v13

    move/from16 v11, v28

    const/4 v2, 0x1

    move v13, v12

    move-object/from16 v12, p2

    if-ne v8, v2, :cond_6b

    add-int/lit8 v2, v13, 0x8

    invoke-static {v12, v13}, Lcom/google/android/gms/internal/ads/zzifm;->zzf([BI)J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v8

    invoke-virtual {v15, v14, v6, v7, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v15, v14, v3, v4, v11}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_4d

    :cond_6b
    :goto_4c
    move v2, v13

    :goto_4d
    if-eq v2, v13, :cond_6c

    move/from16 v4, p4

    move-object v6, v1

    move v7, v11

    move-object v3, v12

    move-object v1, v15

    move/from16 v8, v19

    move/from16 v9, v20

    const/4 v12, -0x1

    move v15, v5

    move v5, v2

    :goto_4e
    move-object v2, v14

    move/from16 v14, v18

    goto/16 :goto_0

    :cond_6c
    move/from16 v10, p5

    move v3, v2

    move v2, v5

    move/from16 v8, v19

    move/from16 v9, v20

    :goto_4f
    if-ne v2, v10, :cond_6d

    if-eqz v10, :cond_6d

    move/from16 v7, p4

    move v6, v3

    move-object v1, v15

    move v15, v2

    const v12, 0xfffff

    move/from16 v2, v18

    goto/16 :goto_52

    :cond_6d
    iget-boolean v4, v0, Lcom/google/android/gms/internal/ads/zziil;->zzh:Z

    if-eqz v4, :cond_6f

    iget-object v4, v1, Lcom/google/android/gms/internal/ads/zzifl;->zzd:Lcom/google/android/gms/internal/ads/zzigm;

    sget v5, Lcom/google/android/gms/internal/ads/zzigm;->zzb:I

    sget v5, Lcom/google/android/gms/internal/ads/zzifk;->zza:I

    sget-object v5, Lcom/google/android/gms/internal/ads/zzigm;->zza:Lcom/google/android/gms/internal/ads/zzigm;

    if-eq v4, v5, :cond_6f

    iget-object v5, v0, Lcom/google/android/gms/internal/ads/zziil;->zzg:Lcom/google/android/gms/internal/ads/zziii;

    invoke-virtual {v4, v5, v11}, Lcom/google/android/gms/internal/ads/zzigm;->zzd(Lcom/google/android/gms/internal/ads/zziii;I)Lcom/google/android/gms/internal/ads/zziha;

    move-result-object v4

    if-nez v4, :cond_6e

    invoke-static {v14}, Lcom/google/android/gms/internal/ads/zziil;->zzh(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/zzijl;

    move-result-object v5

    move/from16 v4, p4

    move-object v6, v1

    move v1, v2

    move-object v2, v12

    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzp(I[BIILcom/google/android/gms/internal/ads/zzijl;Lcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    move/from16 v7, p4

    :goto_50
    move v2, v1

    move v5, v3

    goto :goto_51

    :cond_6e
    move-object v1, v14

    check-cast v1, Lcom/google/android/gms/internal/ads/zzigy;

    throw v16

    :cond_6f
    invoke-static {v14}, Lcom/google/android/gms/internal/ads/zziil;->zzh(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/zzijl;

    move-result-object v5

    move/from16 v4, p4

    move-object/from16 v6, p6

    move v1, v2

    move-object/from16 v2, p2

    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zzifm;->zzp(I[BIILcom/google/android/gms/internal/ads/zzijl;Lcom/google/android/gms/internal/ads/zzifl;)I

    move-result v3

    move v7, v4

    goto :goto_50

    :goto_51
    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move v4, v7

    move v7, v11

    move-object v1, v15

    const/4 v12, -0x1

    move v15, v2

    goto :goto_4e

    :cond_70
    move/from16 v10, p5

    move v7, v4

    move/from16 v20, v9

    move-object/from16 v21, v11

    move/from16 v18, v14

    move-object v14, v2

    move v6, v5

    move/from16 v2, v18

    const v12, 0xfffff

    :goto_52
    if-eq v9, v12, :cond_71

    int-to-long v3, v9

    invoke-virtual {v1, v14, v3, v4, v2}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :cond_71
    iget v1, v0, Lcom/google/android/gms/internal/ads/zziil;->zzk:I

    move v8, v1

    move-object/from16 v3, v16

    :goto_53
    iget v1, v0, Lcom/google/android/gms/internal/ads/zziil;->zzl:I

    if-ge v8, v1, :cond_72

    iget-object v1, v0, Lcom/google/android/gms/internal/ads/zziil;->zzj:[I

    iget-object v4, v0, Lcom/google/android/gms/internal/ads/zziil;->zzm:Lcom/google/android/gms/internal/ads/zzijk;

    aget v2, v1, v8

    move-object/from16 v5, p1

    move-object v1, v14

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zziil;->zzx(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/android/gms/internal/ads/zzijk;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/google/android/gms/internal/ads/zzijl;

    add-int/lit8 v8, v8, 0x1

    move-object/from16 v0, p0

    move-object/from16 v14, p1

    goto :goto_53

    :cond_72
    if-eqz v3, :cond_73

    move-object/from16 v0, p1

    check-cast v0, Lcom/google/android/gms/internal/ads/zzihc;

    iput-object v3, v0, Lcom/google/android/gms/internal/ads/zzihc;->zzt:Lcom/google/android/gms/internal/ads/zzijl;

    :cond_73
    if-nez v10, :cond_75

    if-ne v6, v7, :cond_74

    goto :goto_54

    :cond_74
    new-instance v0, Lcom/google/android/gms/internal/ads/zzihu;

    move-object/from16 v1, v21

    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/zzihu;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_75
    move-object/from16 v1, v21

    if-gt v6, v7, :cond_76

    if-ne v15, v10, :cond_76

    :goto_54
    return v6

    :cond_76
    new-instance v0, Lcom/google/android/gms/internal/ads/zzihu;

    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/zzihu;-><init>(Ljava/lang/String;)V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_9
        :pswitch_2
        :pswitch_7
        :pswitch_8
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x12
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_16
        :pswitch_f
        :pswitch_14
        :pswitch_15
        :pswitch_e
        :pswitch_d
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_16
        :pswitch_f
        :pswitch_14
        :pswitch_15
        :pswitch_e
        :pswitch_d
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x33
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_24
        :pswitch_1d
        :pswitch_22
        :pswitch_23
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
    .end packed-switch
.end method

.method public final zzj(Ljava/lang/Object;[BIILcom/google/android/gms/internal/ads/zzifl;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    move-object v6, p5

    invoke-virtual/range {v0 .. v6}, Lcom/google/android/gms/internal/ads/zziil;->zzi(Ljava/lang/Object;[BIIILcom/google/android/gms/internal/ads/zzifl;)I

    return-void
.end method

.method public final zzk(Ljava/lang/Object;)V
    .locals 7

    invoke-static {p1}, Lcom/google/android/gms/internal/ads/zziil;->zzD(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_2

    :cond_0
    instance-of v0, p1, Lcom/google/android/gms/internal/ads/zzihc;

    if-eqz v0, :cond_1

    move-object v0, p1

    check-cast v0, Lcom/google/android/gms/internal/ads/zzihc;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzihc;->zzbq()V

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzihc;->zzbb()V

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzihc;->zzaY()V

    :cond_1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zziil;->zzc:[I

    const/4 v1, 0x0

    :goto_0
    array-length v2, v0

    if-ge v1, v2, :cond_5

    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result v2

    const v3, 0xfffff

    and-int/2addr v3, v2

    ushr-int/lit8 v2, v2, 0x14

    and-int/lit16 v2, v2, 0xff

    int-to-long v3, v3

    const/16 v5, 0x9

    if-eq v2, v5, :cond_3

    const/16 v5, 0x3c

    if-eq v2, v5, :cond_2

    const/16 v5, 0x44

    if-eq v2, v5, :cond_2

    packed-switch v2, :pswitch_data_0

    goto :goto_1

    :pswitch_0
    sget-object v2, Lcom/google/android/gms/internal/ads/zziil;->zzb:Lsun/misc/Unsafe;

    invoke-virtual {v2, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_4

    move-object v6, v5

    check-cast v6, Lcom/google/android/gms/internal/ads/zziid;

    invoke-virtual {v6}, Lcom/google/android/gms/internal/ads/zziid;->zzd()V

    invoke-virtual {v2, p1, v3, v4, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_1

    :pswitch_1
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/google/android/gms/internal/ads/zziho;

    invoke-interface {v2}, Lcom/google/android/gms/internal/ads/zziho;->zzb()V

    goto :goto_1

    :cond_2
    aget v2, v0, v1

    invoke-direct {p0, p1, v2, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v2

    sget-object v5, Lcom/google/android/gms/internal/ads/zziil;->zzb:Lsun/misc/Unsafe;

    invoke-virtual {v5, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v2, v3}, Lcom/google/android/gms/internal/ads/zziiz;->zzk(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    :pswitch_2
    invoke-direct {p0, p1, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzJ(Ljava/lang/Object;I)Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v2

    sget-object v5, Lcom/google/android/gms/internal/ads/zziil;->zzb:Lsun/misc/Unsafe;

    invoke-virtual {v5, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v2, v3}, Lcom/google/android/gms/internal/ads/zziiz;->zzk(Ljava/lang/Object;)V

    :cond_4
    :goto_1
    add-int/lit8 v1, v1, 0x3

    goto :goto_0

    :cond_5
    move-object v0, p1

    check-cast v0, Lcom/google/android/gms/internal/ads/zzihc;

    iget-object v0, v0, Lcom/google/android/gms/internal/ads/zzihc;->zzt:Lcom/google/android/gms/internal/ads/zzijl;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzijl;->zzd()V

    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/zziil;->zzh:Z

    if-eqz v0, :cond_6

    check-cast p1, Lcom/google/android/gms/internal/ads/zzigy;

    iget-object p1, p1, Lcom/google/android/gms/internal/ads/zzigy;->zza:Lcom/google/android/gms/internal/ads/zzigr;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzigr;->zzb()V

    :cond_6
    :goto_2
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x11
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final zzl(Ljava/lang/Object;)Z
    .locals 14

    const/4 v0, 0x0

    const v1, 0xfffff

    move v2, v0

    move v4, v2

    move v3, v1

    :goto_0
    iget v5, p0, Lcom/google/android/gms/internal/ads/zziil;->zzk:I

    const/4 v6, 0x1

    if-ge v2, v5, :cond_c

    iget-object v5, p0, Lcom/google/android/gms/internal/ads/zziil;->zzj:[I

    aget v9, v5, v2

    invoke-direct {p0, v9}, Lcom/google/android/gms/internal/ads/zziil;->zzA(I)I

    move-result v5

    iget-object v13, p0, Lcom/google/android/gms/internal/ads/zziil;->zzc:[I

    add-int/lit8 v7, v9, 0x2

    aget v7, v13, v7

    and-int v8, v7, v1

    ushr-int/lit8 v7, v7, 0x14

    shl-int v12, v6, v7

    if-eq v8, v3, :cond_1

    if-eq v8, v1, :cond_0

    int-to-long v3, v8

    sget-object v6, Lcom/google/android/gms/internal/ads/zziil;->zzb:Lsun/misc/Unsafe;

    invoke-virtual {v6, p1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v4

    :cond_0
    move v11, v4

    move v10, v8

    goto :goto_1

    :cond_1
    move v10, v3

    move v11, v4

    :goto_1
    const/high16 v3, 0x10000000

    and-int/2addr v3, v5

    move-object v7, p0

    move-object v8, p1

    if-eqz v3, :cond_3

    invoke-direct/range {v7 .. v12}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_2

    :cond_2
    return v0

    :cond_3
    :goto_2
    ushr-int/lit8 p1, v5, 0x14

    and-int/lit16 p1, p1, 0xff

    const/16 v3, 0x9

    if-eq p1, v3, :cond_a

    const/16 v3, 0x11

    if-eq p1, v3, :cond_a

    const/16 v3, 0x1b

    if-eq p1, v3, :cond_8

    const/16 v3, 0x3c

    if-eq p1, v3, :cond_7

    const/16 v3, 0x44

    if-eq p1, v3, :cond_7

    const/16 v3, 0x31

    if-eq p1, v3, :cond_8

    const/16 v3, 0x32

    if-eq p1, v3, :cond_4

    goto/16 :goto_4

    :cond_4
    and-int p1, v5, v1

    int-to-long v3, p1

    invoke-static {v8, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/internal/ads/zziid;

    invoke-virtual {p1}, Ljava/util/HashMap;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_b

    invoke-direct {p0, v9}, Lcom/google/android/gms/internal/ads/zziil;->zzr(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/google/android/gms/internal/ads/zziic;

    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/zziic;->zze()Lcom/google/android/gms/internal/ads/zziib;

    move-result-object v3

    iget-object v3, v3, Lcom/google/android/gms/internal/ads/zziib;->zzc:Lcom/google/android/gms/internal/ads/zzijx;

    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/zzijx;->zza()Lcom/google/android/gms/internal/ads/zzijy;

    move-result-object v3

    sget-object v4, Lcom/google/android/gms/internal/ads/zzijy;->zzi:Lcom/google/android/gms/internal/ads/zzijy;

    if-ne v3, v4, :cond_b

    invoke-virtual {p1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v3, 0x0

    :cond_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_b

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_6

    invoke-static {}, Lcom/google/android/gms/internal/ads/zziis;->zza()Lcom/google/android/gms/internal/ads/zziis;

    move-result-object v3

    move-object v5, v4

    check-cast v5, Lcom/google/android/gms/internal/ads/zzihc;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    invoke-virtual {v3, v5}, Lcom/google/android/gms/internal/ads/zziis;->zzb(Ljava/lang/Class;)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v3

    :cond_6
    invoke-interface {v3, v4}, Lcom/google/android/gms/internal/ads/zziiz;->zzl(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_5

    return v0

    :cond_7
    aget p1, v13, v9

    invoke-direct {p0, v8, p1, v9}, Lcom/google/android/gms/internal/ads/zziil;->zzL(Ljava/lang/Object;II)Z

    move-result p1

    if-eqz p1, :cond_b

    invoke-direct {p0, v9}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object p1

    invoke-static {v8, v5, p1}, Lcom/google/android/gms/internal/ads/zziil;->zzy(Ljava/lang/Object;ILcom/google/android/gms/internal/ads/zziiz;)Z

    move-result p1

    if-nez p1, :cond_b

    return v0

    :cond_8
    and-int p1, v5, v1

    int-to-long v3, p1

    invoke-static {v8, v3, v4}, Lcom/google/android/gms/internal/ads/zzijr;->zzl(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_b

    invoke-direct {p0, v9}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object v3

    move v4, v0

    :goto_3
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v5

    if-ge v4, v5, :cond_b

    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v3, v5}, Lcom/google/android/gms/internal/ads/zziiz;->zzl(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9

    return v0

    :cond_9
    add-int/lit8 v4, v4, 0x1

    goto :goto_3

    :cond_a
    invoke-direct/range {v7 .. v12}, Lcom/google/android/gms/internal/ads/zziil;->zzI(Ljava/lang/Object;IIII)Z

    move-result p1

    if-eqz p1, :cond_b

    invoke-direct {p0, v9}, Lcom/google/android/gms/internal/ads/zziil;->zzq(I)Lcom/google/android/gms/internal/ads/zziiz;

    move-result-object p1

    invoke-static {v8, v5, p1}, Lcom/google/android/gms/internal/ads/zziil;->zzy(Ljava/lang/Object;ILcom/google/android/gms/internal/ads/zziiz;)Z

    move-result p1

    if-nez p1, :cond_b

    return v0

    :cond_b
    :goto_4
    add-int/lit8 v2, v2, 0x1

    move-object p1, v8

    move v3, v10

    move v4, v11

    goto/16 :goto_0

    :cond_c
    move-object v7, p0

    move-object v8, p1

    iget-boolean p1, v7, Lcom/google/android/gms/internal/ads/zziil;->zzh:Z

    if-eqz p1, :cond_d

    move-object p1, v8

    check-cast p1, Lcom/google/android/gms/internal/ads/zzigy;

    iget-object p1, p1, Lcom/google/android/gms/internal/ads/zzigy;->zza:Lcom/google/android/gms/internal/ads/zzigr;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzigr;->zzd()Z

    move-result p1

    if-nez p1, :cond_d

    return v0

    :cond_d
    return v6
.end method
