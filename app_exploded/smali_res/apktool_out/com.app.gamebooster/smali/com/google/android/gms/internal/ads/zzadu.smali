.class public final Lcom/google/android/gms/internal/ads/zzadu;
.super Lcom/google/android/gms/internal/ads/zzwf;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/zzaej;


# static fields
.field private static final zzb:[I

.field private static zzc:Z

.field private static zzd:Z


# instance fields
.field private zzA:Lcom/google/android/gms/internal/ads/zzez;

.field private zzB:Z

.field private zzC:I

.field private zzD:I

.field private zzE:J

.field private zzF:I

.field private zzG:I

.field private zzH:I

.field private zzI:Lcom/google/android/gms/internal/ads/zznp;

.field private zzJ:J

.field private zzK:Z

.field private zzL:J

.field private zzM:I

.field private zzN:Lcom/google/android/gms/internal/ads/zzbv;

.field private zzO:Lcom/google/android/gms/internal/ads/zzbv;

.field private zzP:I

.field private zzQ:I

.field private zzR:Lcom/google/android/gms/internal/ads/zzaeh;

.field private zzS:J

.field private zzT:Z

.field private zzU:I

.field private final zze:Landroid/content/Context;

.field private final zzf:Z

.field private final zzg:Lcom/google/android/gms/internal/ads/zzafe;

.field private final zzh:Z

.field private final zzi:Lcom/google/android/gms/internal/ads/zzaek;

.field private final zzj:Lcom/google/android/gms/internal/ads/zzaei;

.field private final zzk:Lcom/google/android/gms/internal/ads/zzadl;

.field private final zzl:Lcom/google/android/gms/internal/ads/zzacz;

.field private final zzm:J

.field private final zzn:Lcom/google/android/gms/internal/ads/zzael;

.field private final zzo:Ljava/util/PriorityQueue;

.field private zzp:Lcom/google/android/gms/internal/ads/zzads;

.field private zzq:Z

.field private zzr:Z

.field private zzs:Z

.field private zzt:Z

.field private zzu:Lcom/google/android/gms/internal/ads/zzafk;

.field private zzv:Z

.field private zzw:I

.field private zzx:Ljava/util/List;

.field private zzy:Landroid/view/Surface;

.field private zzz:Lcom/google/android/gms/internal/ads/zzadw;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x9

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, Lcom/google/android/gms/internal/ads/zzadu;->zzb:[I

    return-void

    :array_0
    .array-data 4
        0x780
        0x640
        0x5a0
        0x500
        0x3c0
        0x356
        0x280
        0x21c
        0x1e0
    .end array-data
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/zzadr;)V
    .locals 13

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzadr;->zzg()Lcom/google/android/gms/internal/ads/zzvs;

    move-result-object v3

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzadr;->zzf()Lcom/google/android/gms/internal/ads/zzwh;

    move-result-object v4

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzadr;->zze()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v2, 0x2

    move-object v0, p0

    invoke-direct/range {v0 .. v6}, Lcom/google/android/gms/internal/ads/zzwf;-><init>(Landroid/content/Context;ILcom/google/android/gms/internal/ads/zzvs;Lcom/google/android/gms/internal/ads/zzwh;ZF)V

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzadr;->zze()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v8

    iput-object v8, v0, Lcom/google/android/gms/internal/ads/zzadu;->zze:Landroid/content/Context;

    const/4 v1, 0x0

    iput-object v1, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    new-instance v2, Lcom/google/android/gms/internal/ads/zzafe;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzadr;->zzh()Landroid/os/Handler;

    move-result-object v3

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzadr;->zzi()Lcom/google/android/gms/internal/ads/zzaff;

    move-result-object p1

    invoke-direct {v2, v3, p1}, Lcom/google/android/gms/internal/ads/zzafe;-><init>(Landroid/os/Handler;Lcom/google/android/gms/internal/ads/zzaff;)V

    iput-object v2, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzg:Lcom/google/android/gms/internal/ads/zzafe;

    iget-object p1, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-nez p1, :cond_0

    move p1, v2

    goto :goto_0

    :cond_0
    move p1, v3

    :goto_0
    iput-boolean p1, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzf:Z

    new-instance v7, Lcom/google/android/gms/internal/ads/zzaek;

    const-wide/16 v10, 0x0

    const/4 v12, 0x1

    move-object v9, v0

    invoke-direct/range {v7 .. v12}, Lcom/google/android/gms/internal/ads/zzaek;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/ads/zzaej;JZ)V

    iput-object v7, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzi:Lcom/google/android/gms/internal/ads/zzaek;

    const-wide/32 v4, 0xc350

    invoke-virtual {v7, v4, v5}, Lcom/google/android/gms/internal/ads/zzaek;->zza(J)V

    new-instance p1, Lcom/google/android/gms/internal/ads/zzaei;

    invoke-direct {p1}, Lcom/google/android/gms/internal/ads/zzaei;-><init>()V

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzj:Lcom/google/android/gms/internal/ads/zzaei;

    new-instance p1, Lcom/google/android/gms/internal/ads/zzadl;

    new-instance v4, Lcom/google/android/gms/internal/ads/zzadt;

    invoke-direct {v4, p0}, Lcom/google/android/gms/internal/ads/zzadt;-><init>(Lcom/google/android/gms/internal/ads/zzadu;)V

    invoke-direct {p1, v4}, Lcom/google/android/gms/internal/ads/zzadl;-><init>(Lcom/google/android/gms/internal/ads/zzadj;)V

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzk:Lcom/google/android/gms/internal/ads/zzadl;

    sget p1, Lcom/google/android/gms/internal/ads/zzal;->zza:I

    const-string p1, "NVIDIA"

    sget-object v4, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    iput-boolean p1, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzh:Z

    sget-object p1, Lcom/google/android/gms/internal/ads/zzez;->zza:Lcom/google/android/gms/internal/ads/zzez;

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzA:Lcom/google/android/gms/internal/ads/zzez;

    iput v2, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzC:I

    iput v3, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzD:I

    sget-object p1, Lcom/google/android/gms/internal/ads/zzbv;->zza:Lcom/google/android/gms/internal/ads/zzbv;

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzN:Lcom/google/android/gms/internal/ads/zzbv;

    iput v3, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzQ:I

    iput-object v1, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzO:Lcom/google/android/gms/internal/ads/zzbv;

    const/16 p1, -0x3e8

    iput p1, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzP:I

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v2, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzS:J

    new-instance p1, Lcom/google/android/gms/internal/ads/zzacz;

    invoke-direct {p1}, Lcom/google/android/gms/internal/ads/zzacz;-><init>()V

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzl:Lcom/google/android/gms/internal/ads/zzacz;

    new-instance p1, Ljava/util/PriorityQueue;

    invoke-direct {p1}, Ljava/util/PriorityQueue;-><init>()V

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzo:Ljava/util/PriorityQueue;

    const-wide/16 v2, -0x3a98

    iput-wide v2, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzm:J

    new-instance p1, Lcom/google/android/gms/internal/ads/zzael;

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-direct {p1, v2}, Lcom/google/android/gms/internal/ads/zzael;-><init>(F)V

    iput-object p1, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzn:Lcom/google/android/gms/internal/ads/zzael;

    iput-object v1, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzI:Lcom/google/android/gms/internal/ads/zznp;

    return-void
.end method

.method public static zzay(Lcom/google/android/gms/internal/ads/zzvy;Lcom/google/android/gms/internal/ads/zzv;)I
    .locals 11

    iget v0, p1, Lcom/google/android/gms/internal/ads/zzv;->zzw:I

    iget v1, p1, Lcom/google/android/gms/internal/ads/zzv;->zzx:I

    const/4 v2, -0x1

    if-eq v0, v2, :cond_7

    if-ne v1, v2, :cond_0

    goto/16 :goto_5

    :cond_0
    iget-object v3, p1, Lcom/google/android/gms/internal/ads/zzv;->zzp:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "video/dolby-vision"

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    const-string v5, "video/avc"

    const-string v6, "video/av01"

    const/4 v7, 0x2

    const/4 v8, 0x1

    const-string v9, "video/hevc"

    if-eqz v4, :cond_4

    invoke-static {p1}, Lcom/google/android/gms/internal/ads/zzdr;->zze(Lcom/google/android/gms/internal/ads/zzv;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_3

    iget-object p1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/16 v3, 0x200

    if-eq p1, v3, :cond_2

    if-eq p1, v8, :cond_2

    if-ne p1, v7, :cond_1

    goto :goto_0

    :cond_1
    const/16 v3, 0x400

    if-ne p1, v3, :cond_3

    move-object v3, v6

    goto :goto_1

    :cond_2
    :goto_0
    move-object v3, v5

    goto :goto_1

    :cond_3
    move-object v3, v9

    :cond_4
    :goto_1
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result p1

    const/4 v4, 0x3

    const/4 v10, 0x4

    sparse-switch p1, :sswitch_data_0

    goto :goto_2

    :sswitch_0
    const-string p1, "video/x-vnd.on2.vp9"

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    const/4 v7, 0x6

    goto :goto_3

    :sswitch_1
    const-string p1, "video/x-vnd.on2.vp8"

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    move v7, v4

    goto :goto_3

    :sswitch_2
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    const/4 v7, 0x5

    goto :goto_3

    :sswitch_3
    const-string p1, "video/mp4v-es"

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    move v7, v8

    goto :goto_3

    :sswitch_4
    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    move v7, v10

    goto :goto_3

    :sswitch_5
    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    goto :goto_3

    :sswitch_6
    const-string p1, "video/3gpp"

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    const/4 v7, 0x0

    goto :goto_3

    :cond_5
    :goto_2
    move v7, v2

    :goto_3
    packed-switch v7, :pswitch_data_0

    goto :goto_5

    :pswitch_0
    const/16 v10, 0x8

    goto :goto_4

    :pswitch_1
    sget p1, Lcom/google/android/gms/internal/ads/zzal;->zza:I

    sget-object p1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    const-string v3, "BRAVIA 4K 2015"

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    const-string v3, "Amazon"

    sget-object v4, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    const-string v3, "KFSOWI"

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    const-string v3, "AFTS"

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6

    iget-boolean p0, p0, Lcom/google/android/gms/internal/ads/zzvy;->zzf:Z

    if-nez p0, :cond_7

    :cond_6
    sget-object p0, Lcom/google/android/gms/internal/ads/zzfq;->zza:Ljava/lang/String;

    add-int/lit8 v0, v0, 0xf

    add-int/lit8 v1, v1, 0xf

    div-int/lit8 v0, v0, 0x10

    div-int/lit8 v1, v1, 0x10

    mul-int/2addr v1, v0

    mul-int/lit16 v1, v1, 0x300

    div-int/2addr v1, v10

    return v1

    :pswitch_2
    mul-int/2addr v0, v1

    mul-int/2addr v0, v4

    div-int/2addr v0, v10

    const/high16 p0, 0x200000

    invoke-static {p0, v0}, Ljava/lang/Math;->max(II)I

    move-result p0

    return p0

    :goto_4
    :pswitch_3
    mul-int/2addr v0, v1

    mul-int/2addr v0, v4

    div-int/2addr v0, v10

    return v0

    :cond_7
    :goto_5
    return v2

    nop

    :sswitch_data_0
    .sparse-switch
        -0x63306f58 -> :sswitch_6
        -0x631b55f6 -> :sswitch_5
        -0x63185e82 -> :sswitch_4
        0x46cdc642 -> :sswitch_3
        0x4f62373a -> :sswitch_2
        0x5f50bed8 -> :sswitch_1
        0x5f50bed9 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final zzbA(Lcom/google/android/gms/internal/ads/zzvy;)Z
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-nez v0, :cond_2

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzy:Landroid/view/Surface;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/Surface;->isValid()Z

    move-result v0

    if-nez v0, :cond_2

    :cond_0
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/zzadu;->zzbu(Lcom/google/android/gms/internal/ads/zzvy;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/ads/zzadu;->zzaE(Lcom/google/android/gms/internal/ads/zzvy;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    return p1

    :cond_2
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method private final zzbB(Lcom/google/android/gms/internal/ads/zzvy;)Landroid/view/Surface;
    .locals 2

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/zzafk;->zzk()Landroid/view/Surface;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzy:Landroid/view/Surface;

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/zzadu;->zzbu(Lcom/google/android/gms/internal/ads/zzvy;)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 p1, 0x0

    return-object p1

    :cond_2
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/ads/zzadu;->zzaE(Lcom/google/android/gms/internal/ads/zzvy;)Z

    move-result v0

    invoke-static {v0}, Lcom/google/android/gms/internal/ads/zzgvz;->zzh(Z)V

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzz:Lcom/google/android/gms/internal/ads/zzadw;

    if-eqz v0, :cond_3

    iget-boolean v1, p1, Lcom/google/android/gms/internal/ads/zzvy;->zzf:Z

    iget-boolean v0, v0, Lcom/google/android/gms/internal/ads/zzadw;->zza:Z

    if-eq v0, v1, :cond_3

    invoke-direct {p0}, Lcom/google/android/gms/internal/ads/zzadu;->zzbC()V

    :cond_3
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzz:Lcom/google/android/gms/internal/ads/zzadw;

    if-nez v0, :cond_4

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zze:Landroid/content/Context;

    iget-boolean p1, p1, Lcom/google/android/gms/internal/ads/zzvy;->zzf:Z

    invoke-static {v0, p1}, Lcom/google/android/gms/internal/ads/zzadw;->zzb(Landroid/content/Context;Z)Lcom/google/android/gms/internal/ads/zzadw;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzz:Lcom/google/android/gms/internal/ads/zzadw;

    :cond_4
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzz:Lcom/google/android/gms/internal/ads/zzadw;

    return-object p1
.end method

.method private final zzbC()V
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzz:Lcom/google/android/gms/internal/ads/zzadw;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzadw;->release()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzz:Lcom/google/android/gms/internal/ads/zzadw;

    :cond_0
    return-void
.end method

.method private final zzbD()V
    .locals 2

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzg:Lcom/google/android/gms/internal/ads/zzafe;

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzy:Landroid/view/Surface;

    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/zzafe;->zzg(Ljava/lang/Object;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzB:Z

    return-void
.end method

.method private final zzbE()V
    .locals 2

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzO:Lcom/google/android/gms/internal/ads/zzbv;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzg:Lcom/google/android/gms/internal/ads/zzafe;

    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/zzafe;->zzf(Lcom/google/android/gms/internal/ads/zzbv;)V

    :cond_0
    return-void
.end method

.method public static zzbo(Lcom/google/android/gms/internal/ads/zzvy;Lcom/google/android/gms/internal/ads/zzv;)I
    .locals 4

    iget v0, p1, Lcom/google/android/gms/internal/ads/zzv;->zzq:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_1

    iget-object p0, p1, Lcom/google/android/gms/internal/ads/zzv;->zzs:Ljava/util/List;

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p1

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v1, p1, :cond_0

    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [B

    array-length v3, v3

    add-int/2addr v2, v3

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    add-int/2addr v0, v2

    return v0

    :cond_1
    invoke-static {p0, p1}, Lcom/google/android/gms/internal/ads/zzadu;->zzay(Lcom/google/android/gms/internal/ads/zzvy;Lcom/google/android/gms/internal/ads/zzv;)I

    move-result p0

    return p0
.end method

.method public static synthetic zzbp(Lcom/google/android/gms/internal/ads/zzadu;)Lcom/google/android/gms/internal/ads/zznh;
    .locals 0

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzbe()Lcom/google/android/gms/internal/ads/zznh;

    move-result-object p0

    return-object p0
.end method

.method public static final zzbt(Ljava/lang/String;)Z
    .locals 12

    const-string v0, "OMX.google"

    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p0

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    return v0

    :cond_0
    const-class p0, Lcom/google/android/gms/internal/ads/zzadu;

    monitor-enter p0

    :try_start_0
    sget-boolean v1, Lcom/google/android/gms/internal/ads/zzadu;->zzc:Z

    if-eqz v1, :cond_1

    goto/16 :goto_6

    :cond_1
    sget v1, Lcom/google/android/gms/internal/ads/zzal;->zza:I

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    const/4 v3, -0x1

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x7

    const/4 v7, 0x4

    const/4 v8, 0x6

    const/4 v9, 0x5

    const/4 v10, 0x1

    if-gt v1, v2, :cond_3

    sget-object v2, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sparse-switch v11, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v11, "machuca"

    invoke-virtual {v2, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    move v2, v9

    goto :goto_1

    :sswitch_1
    const-string v11, "once"

    invoke-virtual {v2, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    move v2, v8

    goto :goto_1

    :sswitch_2
    const-string v11, "magnolia"

    invoke-virtual {v2, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    move v2, v7

    goto :goto_1

    :sswitch_3
    const-string v11, "aquaman"

    invoke-virtual {v2, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    move v2, v0

    goto :goto_1

    :sswitch_4
    const-string v11, "oneday"

    invoke-virtual {v2, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    move v2, v6

    goto :goto_1

    :sswitch_5
    const-string v11, "dangalUHD"

    invoke-virtual {v2, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    move v2, v5

    goto :goto_1

    :sswitch_6
    const-string v11, "dangalFHD"

    invoke-virtual {v2, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    move v2, v4

    goto :goto_1

    :sswitch_7
    const-string v11, "dangal"

    invoke-virtual {v2, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    move v2, v10

    goto :goto_1

    :cond_2
    :goto_0
    move v2, v3

    :goto_1
    packed-switch v2, :pswitch_data_0

    goto :goto_3

    :goto_2
    :pswitch_0
    move v0, v10

    goto/16 :goto_5

    :catchall_0
    move-exception v0

    goto/16 :goto_7

    :cond_3
    :goto_3
    const/16 v2, 0x1b

    if-gt v1, v2, :cond_4

    :try_start_1
    const-string v1, "HWEML"

    sget-object v2, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_2

    :cond_4
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    sparse-switch v2, :sswitch_data_1

    goto/16 :goto_4

    :sswitch_8
    const-string v2, "AFTEUFF014"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    move v3, v9

    goto :goto_4

    :sswitch_9
    const-string v2, "AFTSO001"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    const/16 v3, 0x8

    goto :goto_4

    :sswitch_a
    const-string v2, "AFTEU014"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    move v3, v7

    goto :goto_4

    :sswitch_b
    const-string v2, "AFTEU011"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    move v3, v4

    goto :goto_4

    :sswitch_c
    const-string v2, "AFTR"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    move v3, v5

    goto :goto_4

    :sswitch_d
    const-string v2, "AFTN"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    move v3, v10

    goto :goto_4

    :sswitch_e
    const-string v2, "AFTA"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    move v3, v0

    goto :goto_4

    :sswitch_f
    const-string v2, "AFTKMST12"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    move v3, v6

    goto :goto_4

    :sswitch_10
    const-string v2, "AFTJMST12"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    move v3, v8

    :cond_5
    :goto_4
    packed-switch v3, :pswitch_data_1

    :goto_5
    :try_start_2
    sput-boolean v0, Lcom/google/android/gms/internal/ads/zzadu;->zzd:Z

    sput-boolean v10, Lcom/google/android/gms/internal/ads/zzadu;->zzc:Z

    :goto_6
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    sget-boolean p0, Lcom/google/android/gms/internal/ads/zzadu;->zzd:Z

    return p0

    :goto_7
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x4fd0ea5f -> :sswitch_7
        -0x48b8f57f -> :sswitch_6
        -0x48b8bd30 -> :sswitch_5
        -0x3c588c8a -> :sswitch_4
        -0x2d5172e2 -> :sswitch_3
        -0x3de1850 -> :sswitch_2
        0x341e81 -> :sswitch_1
        0x31316ffa -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    :sswitch_data_1
    .sparse-switch
        -0x14d76e6c -> :sswitch_10
        -0x132295cd -> :sswitch_f
        0x1e9d52 -> :sswitch_e
        0x1e9d5f -> :sswitch_d
        0x1e9d63 -> :sswitch_c
        0x6a6b6031 -> :sswitch_b
        0x6a6b6034 -> :sswitch_a
        0x6b2deee6 -> :sswitch_9
        0x7e53ab34 -> :sswitch_8
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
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

.method public static final zzbu(Lcom/google/android/gms/internal/ads/zzvy;)Z
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x23

    if-lt v0, v1, :cond_0

    iget-boolean p0, p0, Lcom/google/android/gms/internal/ads/zzvy;->zzh:Z

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method private static zzbv(Landroid/content/Context;Lcom/google/android/gms/internal/ads/zzwh;Lcom/google/android/gms/internal/ads/zzv;ZZ)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/internal/ads/zzwj;
        }
    .end annotation

    iget-object v0, p2, Lcom/google/android/gms/internal/ads/zzv;->zzp:Ljava/lang/String;

    if-nez v0, :cond_0

    invoke-static {}, Lcom/google/android/gms/internal/ads/zzgzb;->zzi()Lcom/google/android/gms/internal/ads/zzgzb;

    move-result-object p0

    return-object p0

    :cond_0
    const-string v1, "video/dolby-vision"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p0}, Lcom/google/android/gms/internal/ads/zzadq;->zza(Landroid/content/Context;)Z

    move-result p0

    if-nez p0, :cond_1

    invoke-static {p1, p2, p3, p4}, Lcom/google/android/gms/internal/ads/zzwp;->zzd(Lcom/google/android/gms/internal/ads/zzwh;Lcom/google/android/gms/internal/ads/zzv;ZZ)Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    return-object p0

    :cond_1
    invoke-static {p1, p2, p3, p4}, Lcom/google/android/gms/internal/ads/zzwp;->zzc(Lcom/google/android/gms/internal/ads/zzwh;Lcom/google/android/gms/internal/ads/zzv;ZZ)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method private final zzbw(Ljava/lang/Object;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/internal/ads/zzjr;
        }
    .end annotation

    instance-of v0, p1, Landroid/view/Surface;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Landroid/view/Surface;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzy:Landroid/view/Surface;

    if-eq v0, p1, :cond_a

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzy:Landroid/view/Surface;

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzi:Lcom/google/android/gms/internal/ads/zzaek;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/zzaek;->zze(Landroid/view/Surface;)V

    :cond_1
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzB:Z

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzje;->zze()I

    move-result v2

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaK()Lcom/google/android/gms/internal/ads/zzvu;

    move-result-object v3

    if-eqz v3, :cond_6

    iget-object v4, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    const/4 v5, 0x1

    if-nez v4, :cond_2

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaN()Lcom/google/android/gms/internal/ads/zzvy;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {p0, v4}, Lcom/google/android/gms/internal/ads/zzadu;->zzbA(Lcom/google/android/gms/internal/ads/zzvy;)Z

    move-result v6

    if-eqz v6, :cond_5

    iget-boolean v6, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzq:Z

    if-nez v6, :cond_5

    invoke-direct {p0, v4}, Lcom/google/android/gms/internal/ads/zzadu;->zzbB(Lcom/google/android/gms/internal/ads/zzvy;)Landroid/view/Surface;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-interface {v3, v0}, Lcom/google/android/gms/internal/ads/zzvu;->zzn(Landroid/view/Surface;)V

    :cond_2
    :goto_1
    move v0, v5

    goto :goto_2

    :cond_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x23

    if-lt v0, v4, :cond_4

    invoke-interface {v3}, Lcom/google/android/gms/internal/ads/zzvu;->zzo()V

    goto :goto_1

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1

    :cond_5
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaO()V

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaG()V

    :cond_6
    :goto_2
    if-eqz p1, :cond_7

    invoke-direct {p0}, Lcom/google/android/gms/internal/ads/zzadu;->zzbE()V

    goto :goto_3

    :cond_7
    iput-object v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzO:Lcom/google/android/gms/internal/ads/zzbv;

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz p1, :cond_8

    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/zzafk;->zzq()V

    :cond_8
    :goto_3
    const/4 p1, 0x2

    if-ne v2, p1, :cond_b

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz p1, :cond_9

    invoke-interface {p1, v0}, Lcom/google/android/gms/internal/ads/zzafk;->zzw(Z)V

    return-void

    :cond_9
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzi:Lcom/google/android/gms/internal/ads/zzaek;

    invoke-virtual {p1, v0}, Lcom/google/android/gms/internal/ads/zzaek;->zzk(Z)V

    return-void

    :cond_a
    if-eqz p1, :cond_b

    invoke-direct {p0}, Lcom/google/android/gms/internal/ads/zzadu;->zzbE()V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzy:Landroid/view/Surface;

    if-eqz p1, :cond_b

    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzB:Z

    if-eqz v0, :cond_b

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzg:Lcom/google/android/gms/internal/ads/zzafe;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/zzafe;->zzg(Ljava/lang/Object;)V

    :cond_b
    return-void
.end method

.method private final zzbx(Lcom/google/android/gms/internal/ads/zzjc;)Z
    .locals 6

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzje;->zzcX()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_3

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzix;->zzd()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzje;->zzP()J

    move-result-wide v2

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v2, v4

    if-nez v0, :cond_1

    return v1

    :cond_1
    iget-wide v2, p1, Lcom/google/android/gms/internal/ads/zzjc;->zzd:J

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzbi()J

    move-result-wide v4

    sub-long/2addr v2, v4

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzje;->zzP()J

    move-result-wide v4

    sub-long/2addr v4, v2

    const-wide/32 v2, 0x186a0

    cmp-long p1, v4, v2

    if-gtz p1, :cond_2

    return v1

    :cond_2
    const/4 p1, 0x0

    return p1

    :cond_3
    :goto_0
    return v1
.end method

.method private final zzby(Lcom/google/android/gms/internal/ads/zzjc;)Z
    .locals 4

    iget-wide v0, p1, Lcom/google/android/gms/internal/ads/zzjc;->zzd:J

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzje;->zzH()J

    move-result-wide v2

    cmp-long p1, v0, v2

    if-gez p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method private final zzbz(JJLcom/google/android/gms/internal/ads/zzv;)V
    .locals 7

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzR:Lcom/google/android/gms/internal/ads/zzaeh;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaM()Landroid/media/MediaFormat;

    move-result-object v6

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-interface/range {v0 .. v6}, Lcom/google/android/gms/internal/ads/zzaeh;->zzcT(JJLcom/google/android/gms/internal/ads/zzv;Landroid/media/MediaFormat;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public final zzA(JZZ)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/internal/ads/zzjr;
        }
    .end annotation

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz v0, :cond_0

    if-nez p3, :cond_0

    const/4 v1, 0x1

    invoke-interface {v0, v1}, Lcom/google/android/gms/internal/ads/zzafk;->zzg(Z)V

    :cond_0
    if-eqz p4, :cond_1

    iput-wide p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzJ:J

    :cond_1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/google/android/gms/internal/ads/zzwf;->zzA(JZZ)V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-nez p1, :cond_2

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzi:Lcom/google/android/gms/internal/ads/zzaek;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzaek;->zzn()V

    :cond_2
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzn:Lcom/google/android/gms/internal/ads/zzael;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzael;->zzd()V

    :cond_3
    const/4 p1, 0x0

    if-eqz p3, :cond_5

    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz p2, :cond_4

    invoke-interface {p2, p1}, Lcom/google/android/gms/internal/ads/zzafk;->zzw(Z)V

    goto :goto_0

    :cond_4
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzi:Lcom/google/android/gms/internal/ads/zzaek;

    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/ads/zzaek;->zzk(Z)V

    :cond_5
    :goto_0
    iput p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzG:I

    return-void
.end method

.method public final zzB()V
    .locals 3

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzF:I

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzje;->zzM()Lcom/google/android/gms/internal/ads/zzdp;

    move-result-object v1

    invoke-interface {v1}, Lcom/google/android/gms/internal/ads/zzdp;->zzb()J

    move-result-wide v1

    iput-wide v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzE:J

    const-wide/16 v1, 0x0

    iput-wide v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzL:J

    iput v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzM:I

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/zzafk;->zza()V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzi:Lcom/google/android/gms/internal/ads/zzaek;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzaek;->zzc()V

    return-void
.end method

.method public final zzC()V
    .locals 7

    iget v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzF:I

    const/4 v1, 0x0

    if-lez v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzje;->zzM()Lcom/google/android/gms/internal/ads/zzdp;

    move-result-object v0

    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/zzdp;->zzb()J

    move-result-wide v2

    iget-wide v4, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzE:J

    sub-long v4, v2, v4

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzg:Lcom/google/android/gms/internal/ads/zzafe;

    iget v6, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzF:I

    invoke-virtual {v0, v6, v4, v5}, Lcom/google/android/gms/internal/ads/zzafe;->zzd(IJ)V

    iput v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzF:I

    iput-wide v2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzE:J

    :cond_0
    iget v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzM:I

    if-eqz v0, :cond_1

    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzg:Lcom/google/android/gms/internal/ads/zzafe;

    iget-wide v3, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzL:J

    invoke-virtual {v2, v3, v4, v0}, Lcom/google/android/gms/internal/ads/zzafe;->zze(JI)V

    const-wide/16 v2, 0x0

    iput-wide v2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzL:J

    iput v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzM:I

    :cond_1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/zzafk;->zzb()V

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzi:Lcom/google/android/gms/internal/ads/zzaek;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzaek;->zzd()V

    :goto_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzn:Lcom/google/android/gms/internal/ads/zzael;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzael;->zzd()V

    :cond_3
    return-void
.end method

.method public final zzD()V
    .locals 3

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzO:Lcom/google/android/gms/internal/ads/zzbv;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzB:Z

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzadu;->zzaR()Z

    move-result v0

    iput-boolean v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzK:Z

    :try_start_0
    invoke-super {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzD()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzg:Lcom/google/android/gms/internal/ads/zzafe;

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzwf;->zza:Lcom/google/android/gms/internal/ads/zzji;

    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/zzafe;->zzi(Lcom/google/android/gms/internal/ads/zzji;)V

    sget-object v1, Lcom/google/android/gms/internal/ads/zzbv;->zza:Lcom/google/android/gms/internal/ads/zzbv;

    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/zzafe;->zzf(Lcom/google/android/gms/internal/ads/zzbv;)V

    return-void

    :catchall_0
    move-exception v0

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzg:Lcom/google/android/gms/internal/ads/zzafe;

    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zzwf;->zza:Lcom/google/android/gms/internal/ads/zzji;

    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/zzafe;->zzi(Lcom/google/android/gms/internal/ads/zzji;)V

    sget-object v2, Lcom/google/android/gms/internal/ads/zzbv;->zza:Lcom/google/android/gms/internal/ads/zzbv;

    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/zzafe;->zzf(Lcom/google/android/gms/internal/ads/zzbv;)V

    throw v0
.end method

.method public final zzE()V
    .locals 4

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v2, 0x0

    :try_start_0
    invoke-super {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzE()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-boolean v2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzv:Z

    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzS:J

    iput-boolean v2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzt:Z

    invoke-direct {p0}, Lcom/google/android/gms/internal/ads/zzadu;->zzbC()V

    return-void

    :catchall_0
    move-exception v3

    iput-boolean v2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzv:Z

    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzS:J

    iput-boolean v2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzt:Z

    invoke-direct {p0}, Lcom/google/android/gms/internal/ads/zzadu;->zzbC()V

    throw v3
.end method

.method public final zzF()V
    .locals 2

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz v0, :cond_0

    iget-boolean v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzf:Z

    if-eqz v1, :cond_0

    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/zzafk;->zzx()V

    :cond_0
    return-void
.end method

.method public final zzV()Ljava/lang/String;
    .locals 1

    const-string v0, "MediaCodecVideoRenderer"

    return-object v0
.end method

.method public final zzX(J)Z
    .locals 6

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzbh()J

    move-result-wide v0

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v0, v2

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    iget-wide v4, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzJ:J

    cmp-long v0, p1, v4

    if-gez v0, :cond_1

    return v1

    :cond_1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzba()J

    move-result-wide v4

    cmp-long v0, v4, v2

    const/4 v2, 0x1

    if-nez v0, :cond_2

    return v2

    :cond_2
    cmp-long p1, p1, v4

    if-lez p1, :cond_3

    return v2

    :cond_3
    return v1
.end method

.method public final zzY(FF)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/internal/ads/zzjr;
        }
    .end annotation

    invoke-super {p0, p1, p2}, Lcom/google/android/gms/internal/ads/zzwf;->zzY(FF)V

    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz p2, :cond_0

    invoke-interface {p2, p1}, Lcom/google/android/gms/internal/ads/zzafk;->zzm(F)V

    goto :goto_0

    :cond_0
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzi:Lcom/google/android/gms/internal/ads/zzaek;

    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/ads/zzaek;->zzp(F)V

    :goto_0
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzn:Lcom/google/android/gms/internal/ads/zzael;

    if-eqz p2, :cond_1

    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/ads/zzael;->zzc(F)V

    :cond_1
    return-void
.end method

.method public final zzZ()V
    .locals 3

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz v0, :cond_2

    iget v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzw:I

    if-eqz v1, :cond_1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/zzafk;->zzt()V

    return-void

    :cond_1
    :goto_0
    const/4 v0, 0x0

    iput v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzw:I

    return-void

    :cond_2
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzi:Lcom/google/android/gms/internal/ads/zzaek;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzaek;->zzi()V

    return-void
.end method

.method public final zzaA(Lcom/google/android/gms/internal/ads/zzvu;IJ)V
    .locals 0

    const-string p3, "dropVideoBuffer"

    invoke-static {p3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    const/4 p3, 0x0

    invoke-interface {p1, p2, p3}, Lcom/google/android/gms/internal/ads/zzvu;->zzc(IZ)V

    invoke-static {}, Landroid/os/Trace;->endSection()V

    const/4 p1, 0x1

    invoke-virtual {p0, p3, p1}, Lcom/google/android/gms/internal/ads/zzadu;->zzaB(II)V

    return-void
.end method

.method public final zzaB(II)V
    .locals 2

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzwf;->zza:Lcom/google/android/gms/internal/ads/zzji;

    iget v1, v0, Lcom/google/android/gms/internal/ads/zzji;->zzh:I

    add-int/2addr v1, p1

    iput v1, v0, Lcom/google/android/gms/internal/ads/zzji;->zzh:I

    iget v1, v0, Lcom/google/android/gms/internal/ads/zzji;->zzg:I

    add-int/2addr p1, p2

    add-int/2addr v1, p1

    iput v1, v0, Lcom/google/android/gms/internal/ads/zzji;->zzg:I

    iget p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzF:I

    add-int/2addr p2, p1

    iput p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzF:I

    iget p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzG:I

    add-int/2addr p2, p1

    iput p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzG:I

    iget p1, v0, Lcom/google/android/gms/internal/ads/zzji;->zzi:I

    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, v0, Lcom/google/android/gms/internal/ads/zzji;->zzi:I

    return-void
.end method

.method public final zzaC(J)V
    .locals 3

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzwf;->zza:Lcom/google/android/gms/internal/ads/zzji;

    iget-wide v1, v0, Lcom/google/android/gms/internal/ads/zzji;->zzk:J

    add-long/2addr v1, p1

    iput-wide v1, v0, Lcom/google/android/gms/internal/ads/zzji;->zzk:J

    iget v1, v0, Lcom/google/android/gms/internal/ads/zzji;->zzl:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v0, Lcom/google/android/gms/internal/ads/zzji;->zzl:I

    iget-wide v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzL:J

    add-long/2addr v0, p1

    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzL:J

    iget p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzM:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzM:I

    return-void
.end method

.method public final zzaD(Lcom/google/android/gms/internal/ads/zzvu;IJJ)V
    .locals 0

    const-string p3, "releaseOutputBuffer"

    invoke-static {p3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    invoke-interface {p1, p2, p5, p6}, Lcom/google/android/gms/internal/ads/zzvu;->zzd(IJ)V

    invoke-static {}, Landroid/os/Trace;->endSection()V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzwf;->zza:Lcom/google/android/gms/internal/ads/zzji;

    iget p2, p1, Lcom/google/android/gms/internal/ads/zzji;->zze:I

    add-int/lit8 p2, p2, 0x1

    iput p2, p1, Lcom/google/android/gms/internal/ads/zzji;->zze:I

    const/4 p1, 0x0

    iput p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzG:I

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-nez p1, :cond_1

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzN:Lcom/google/android/gms/internal/ads/zzbv;

    sget-object p2, Lcom/google/android/gms/internal/ads/zzbv;->zza:Lcom/google/android/gms/internal/ads/zzbv;

    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/ads/zzbv;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzO:Lcom/google/android/gms/internal/ads/zzbv;

    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/ads/zzbv;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzO:Lcom/google/android/gms/internal/ads/zzbv;

    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzg:Lcom/google/android/gms/internal/ads/zzafe;

    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/ads/zzafe;->zzf(Lcom/google/android/gms/internal/ads/zzbv;)V

    :cond_0
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzi:Lcom/google/android/gms/internal/ads/zzaek;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzaek;->zzg()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzy:Landroid/view/Surface;

    if-eqz p1, :cond_1

    invoke-direct {p0}, Lcom/google/android/gms/internal/ads/zzadu;->zzbD()V

    :cond_1
    return-void
.end method

.method public final zzaE(Lcom/google/android/gms/internal/ads/zzvy;)Z
    .locals 2

    iget-object v0, p1, Lcom/google/android/gms/internal/ads/zzvy;->zza:Ljava/lang/String;

    invoke-static {v0}, Lcom/google/android/gms/internal/ads/zzadu;->zzbt(Ljava/lang/String;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    iget-boolean p1, p1, Lcom/google/android/gms/internal/ads/zzvy;->zzf:Z

    const/4 v0, 0x1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zze:Landroid/content/Context;

    invoke-static {p1}, Lcom/google/android/gms/internal/ads/zzadw;->zza(Landroid/content/Context;)Z

    move-result p1

    if-nez p1, :cond_0

    return v1

    :cond_0
    return v0

    :cond_1
    return v1
.end method

.method public final zzaI(Lcom/google/android/gms/internal/ads/zzvy;)Z
    .locals 0

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/ads/zzadu;->zzbA(Lcom/google/android/gms/internal/ads/zzvy;)Z

    move-result p1

    return p1
.end method

.method public final zzaQ()Z
    .locals 2

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaN()Lcom/google/android/gms/internal/ads/zzvy;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz v1, :cond_1

    if-eqz v0, :cond_1

    iget-object v0, v0, Lcom/google/android/gms/internal/ads/zzvy;->zza:Ljava/lang/String;

    const-string v1, "c2.mtk.avc.decoder"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    const-string v1, "c2.mtk.hevc.decoder"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    const-string v1, "c2.mtk.vp9.decoder"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    return v0

    :cond_1
    invoke-super {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaQ()Z

    move-result v0

    return v0
.end method

.method public final zzaR()Z
    .locals 12

    invoke-super {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaR()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaL()Lcom/google/android/gms/internal/ads/zzv;

    move-result-object v0

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzje;->zzP()J

    move-result-wide v2

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v6, v2, v4

    const/4 v7, 0x1

    if-eqz v6, :cond_1

    const-wide/16 v8, 0x1

    add-long/2addr v8, v2

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzbi()J

    move-result-wide v10

    add-long/2addr v10, v2

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaS()J

    move-result-wide v2

    add-long/2addr v2, v8

    const-wide v8, 0x7fffffffffffffffL

    sub-long/2addr v8, v10

    cmp-long v2, v2, v8

    if-lez v2, :cond_2

    :cond_1
    move v2, v7

    goto :goto_0

    :cond_2
    move v2, v1

    :goto_0
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzI:Lcom/google/android/gms/internal/ads/zznp;

    if-eqz v3, :cond_5

    iget-boolean v3, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzK:Z

    if-nez v3, :cond_5

    if-eqz v0, :cond_3

    iget v0, v0, Lcom/google/android/gms/internal/ads/zzv;->zzr:I

    if-gtz v0, :cond_5

    :cond_3
    if-nez v2, :cond_5

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzbg()J

    move-result-wide v2

    cmp-long v0, v2, v4

    if-eqz v0, :cond_4

    goto :goto_1

    :cond_4
    return v1

    :cond_5
    :goto_1
    return v7
.end method

.method public final zzaT()V
    .locals 1

    invoke-super {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaT()V

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzo:Ljava/util/PriorityQueue;

    invoke-virtual {v0}, Ljava/util/PriorityQueue;->clear()V

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzH:I

    iput v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzU:I

    iput-boolean v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzK:Z

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzl:Lcom/google/android/gms/internal/ads/zzacz;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzacz;->zzc()V

    :cond_0
    return-void
.end method

.method public final zzaV(Ljava/lang/Throwable;Lcom/google/android/gms/internal/ads/zzvy;)Lcom/google/android/gms/internal/ads/zzvw;
    .locals 2

    new-instance v0, Lcom/google/android/gms/internal/ads/zzadn;

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzy:Landroid/view/Surface;

    invoke-direct {v0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/zzadn;-><init>(Ljava/lang/Throwable;Lcom/google/android/gms/internal/ads/zzvy;Landroid/view/Surface;)V

    return-object v0
.end method

.method public final zzaW(Lcom/google/android/gms/internal/ads/zzv;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/internal/ads/zzjr;
        }
    .end annotation

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/zzafk;->zze()Z

    move-result v1

    if-nez v1, :cond_0

    :try_start_0
    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/ads/zzafk;->zzd(Lcom/google/android/gms/internal/ads/zzv;)Z
    :try_end_0
    .catch Lcom/google/android/gms/internal/ads/zzafj; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const/4 v1, 0x0

    const/16 v2, 0x1b58

    invoke-virtual {p0, v0, p1, v1, v2}, Lcom/google/android/gms/internal/ads/zzje;->zzQ(Ljava/lang/Throwable;Lcom/google/android/gms/internal/ads/zzv;ZI)Lcom/google/android/gms/internal/ads/zzjr;

    move-result-object p1

    throw p1

    :cond_0
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public final zzaX(Lcom/google/android/gms/internal/ads/zzjc;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/internal/ads/zzjr;
        }
    .end annotation

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaN()Lcom/google/android/gms/internal/ads/zzvy;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v0, Lcom/google/android/gms/internal/ads/zzvy;->zzb:Ljava/lang/String;

    iget-object v1, p1, Lcom/google/android/gms/internal/ads/zzjc;->zzc:Ljava/nio/ByteBuffer;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_5

    const-string v4, "video/av01"

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v1}, Ljava/nio/Buffer;->isReadOnly()Z

    move-result v5

    if-nez v5, :cond_4

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaL()Lcom/google/android/gms/internal/ads/zzv;

    move-result-object v5

    if-eqz v5, :cond_0

    iget-object v5, v5, Lcom/google/android/gms/internal/ads/zzv;->zzG:Lcom/google/android/gms/internal/ads/zzi;

    if-eqz v5, :cond_0

    iget v5, v5, Lcom/google/android/gms/internal/ads/zzi;->zzf:I

    const/16 v6, 0x8

    if-le v5, v6, :cond_0

    move v5, v2

    goto :goto_0

    :cond_0
    move v5, v3

    :goto_0
    const-string v6, "video/hevc"

    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    iget-boolean v6, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzt:Z

    if-eqz v6, :cond_2

    if-eqz v4, :cond_1

    invoke-static {v1}, Lcom/google/android/gms/internal/ads/zzacy;->zza(Ljava/nio/ByteBuffer;)V

    goto :goto_1

    :cond_1
    if-eqz v0, :cond_5

    invoke-static {v1}, Lcom/google/android/gms/internal/ads/zzadm;->zzb(Ljava/nio/ByteBuffer;)V

    goto :goto_2

    :cond_2
    if-eqz v5, :cond_4

    iget-boolean v5, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzr:Z

    if-eqz v5, :cond_4

    if-eqz v4, :cond_3

    invoke-static {v1}, Lcom/google/android/gms/internal/ads/zzacy;->zzb(Ljava/nio/ByteBuffer;)V

    goto :goto_1

    :cond_3
    if-eqz v0, :cond_5

    invoke-static {v1}, Lcom/google/android/gms/internal/ads/zzadm;->zza(Ljava/nio/ByteBuffer;)V

    goto :goto_2

    :cond_4
    if-eqz v4, :cond_5

    :goto_1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzl:Lcom/google/android/gms/internal/ads/zzacz;

    if-eqz v0, :cond_5

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzix;->zzc()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/zzacz;->zzb(Ljava/nio/ByteBuffer;)V

    :cond_5
    :goto_2
    iput v3, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzU:I

    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/ads/zzadu;->zzaY(Lcom/google/android/gms/internal/ads/zzjc;)I

    move-result p1

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_7

    and-int/lit8 p1, p1, 0x20

    if-nez p1, :cond_6

    goto :goto_3

    :cond_6
    return-void

    :cond_7
    :goto_3
    iget p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzH:I

    add-int/2addr p1, v2

    iput p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzH:I

    return-void
.end method

.method public final zzaY(Lcom/google/android/gms/internal/ads/zzjc;)I
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzI:Lcom/google/android/gms/internal/ads/zznp;

    if-eqz v0, :cond_0

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/ads/zzadu;->zzby(Lcom/google/android/gms/internal/ads/zzjc;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/ads/zzadu;->zzbx(Lcom/google/android/gms/internal/ads/zzjc;)Z

    move-result p1

    if-nez p1, :cond_0

    const/16 p1, 0x20

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final zzaZ(Lcom/google/android/gms/internal/ads/zzjc;)Z
    .locals 8

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/ads/zzadu;->zzbx(Lcom/google/android/gms/internal/ads/zzjc;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    :cond_0
    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/ads/zzadu;->zzby(Lcom/google/android/gms/internal/ads/zzjc;)Z

    move-result v0

    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzn:Lcom/google/android/gms/internal/ads/zzael;

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    iget-wide v4, p1, Lcom/google/android/gms/internal/ads/zzjc;->zzd:J

    invoke-virtual {v2, v4, v5}, Lcom/google/android/gms/internal/ads/zzael;->zzb(J)J

    move-result-wide v4

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v4, v6

    if-eqz v2, :cond_1

    iget-wide v6, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzm:J

    cmp-long v2, v4, v6

    if-gez v2, :cond_1

    move v2, v3

    goto :goto_0

    :cond_1
    move v2, v1

    :goto_0
    if-nez v0, :cond_2

    if-nez v2, :cond_2

    return v1

    :cond_2
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzix;->zze()Z

    move-result v2

    if-eqz v2, :cond_3

    return v1

    :cond_3
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzix;->zzf()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzjc;->zza()V

    :goto_1
    move v1, v3

    goto :goto_3

    :cond_4
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzl:Lcom/google/android/gms/internal/ads/zzacz;

    if-eqz v2, :cond_8

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaN()Lcom/google/android/gms/internal/ads/zzvy;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v4, Lcom/google/android/gms/internal/ads/zzvy;->zzb:Ljava/lang/String;

    const-string v5, "video/av01"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_8

    iget-object v4, p1, Lcom/google/android/gms/internal/ads/zzjc;->zzc:Ljava/nio/ByteBuffer;

    if-eqz v4, :cond_8

    if-nez v0, :cond_5

    iget v5, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzU:I

    if-gtz v5, :cond_6

    :cond_5
    move v5, v3

    goto :goto_2

    :cond_6
    move v5, v1

    :goto_2
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    invoke-virtual {v2, v4, v5}, Lcom/google/android/gms/internal/ads/zzacz;->zza(Ljava/nio/ByteBuffer;Z)I

    move-result v2

    if-nez v2, :cond_7

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzjc;->zza()V

    goto :goto_1

    :cond_7
    invoke-virtual {v4}, Ljava/nio/Buffer;->limit()I

    move-result v5

    if-eq v2, v5, :cond_8

    iget-object v5, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzp:Lcom/google/android/gms/internal/ads/zzads;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v5, v5, Lcom/google/android/gms/internal/ads/zzads;->zzc:I

    add-int/2addr v5, v2

    invoke-virtual {v4}, Ljava/nio/Buffer;->capacity()I

    move-result v4

    if-ge v5, v4, :cond_8

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzjc;->zzl()Z

    move-result v4

    if-nez v4, :cond_8

    iget-object v1, p1, Lcom/google/android/gms/internal/ads/zzjc;->zzc:Ljava/nio/ByteBuffer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    goto :goto_1

    :cond_8
    :goto_3
    if-eqz v1, :cond_a

    if-nez v0, :cond_9

    iget v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzU:I

    add-int/2addr v0, v3

    iput v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzU:I

    :cond_9
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzo:Ljava/util/PriorityQueue;

    iget-wide v2, p1, Lcom/google/android/gms/internal/ads/zzjc;->zzd:J

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    :cond_a
    return v1
.end method

.method public final zzaa(JJ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/internal/ads/zzjr;
        }
    .end annotation

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz v0, :cond_0

    :try_start_0
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/google/android/gms/internal/ads/zzafk;->zzv(JJ)V
    :try_end_0
    .catch Lcom/google/android/gms/internal/ads/zzafj; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    iget-object p2, p1, Lcom/google/android/gms/internal/ads/zzafj;->zza:Lcom/google/android/gms/internal/ads/zzv;

    const/4 p3, 0x0

    const/16 p4, 0x1b59

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/google/android/gms/internal/ads/zzje;->zzQ(Ljava/lang/Throwable;Lcom/google/android/gms/internal/ads/zzv;ZI)Lcom/google/android/gms/internal/ads/zzjr;

    move-result-object p1

    throw p1

    :cond_0
    :goto_0
    invoke-super {p0, p1, p2, p3, p4}, Lcom/google/android/gms/internal/ads/zzwf;->zzaa(JJ)V

    return-void
.end method

.method public final zzab()Z
    .locals 2

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzbc()Z

    move-result v0

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz v1, :cond_0

    invoke-interface {v1, v0}, Lcom/google/android/gms/internal/ads/zzafk;->zzh(Z)Z

    move-result v0

    return v0

    :cond_0
    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaK()Lcom/google/android/gms/internal/ads/zzvu;

    move-result-object v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x1

    return v0

    :cond_2
    :goto_0
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzi:Lcom/google/android/gms/internal/ads/zzaek;

    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/zzaek;->zzj(Z)Z

    move-result v0

    return v0
.end method

.method public final zzac()Z
    .locals 3

    invoke-super {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzac()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/zzafk;->zzj()Z

    move-result v0

    if-nez v0, :cond_0

    return v1

    :cond_0
    return v2

    :cond_1
    return v1
.end method

.method public final zzaf(Lcom/google/android/gms/internal/ads/zzwh;Lcom/google/android/gms/internal/ads/zzv;)I
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/internal/ads/zzwj;
        }
    .end annotation

    iget-object v0, p2, Lcom/google/android/gms/internal/ads/zzv;->zzp:Ljava/lang/String;

    invoke-static {v0}, Lcom/google/android/gms/internal/ads/zzas;->zzb(Ljava/lang/String;)Z

    move-result v1

    const/16 v2, 0x80

    if-nez v1, :cond_0

    return v2

    :cond_0
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zze:Landroid/content/Context;

    iget-object v3, p2, Lcom/google/android/gms/internal/ads/zzv;->zzt:Lcom/google/android/gms/internal/ads/zzq;

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v3, :cond_1

    move v3, v4

    goto :goto_0

    :cond_1
    move v3, v5

    :goto_0
    invoke-static {v1, p1, p2, v3, v5}, Lcom/google/android/gms/internal/ads/zzadu;->zzbv(Landroid/content/Context;Lcom/google/android/gms/internal/ads/zzwh;Lcom/google/android/gms/internal/ads/zzv;ZZ)Ljava/util/List;

    move-result-object v6

    if-eqz v3, :cond_2

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_2

    invoke-static {v1, p1, p2, v5, v5}, Lcom/google/android/gms/internal/ads/zzadu;->zzbv(Landroid/content/Context;Lcom/google/android/gms/internal/ads/zzwh;Lcom/google/android/gms/internal/ads/zzv;ZZ)Ljava/util/List;

    move-result-object v6

    :cond_2
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_3

    const/16 p1, 0x81

    return p1

    :cond_3
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/zzwf;->zzbl(Lcom/google/android/gms/internal/ads/zzv;)Z

    move-result v7

    if-nez v7, :cond_4

    const/16 p1, 0x82

    return p1

    :cond_4
    invoke-interface {v6, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/google/android/gms/internal/ads/zzvy;

    invoke-virtual {v7, v1, p2}, Lcom/google/android/gms/internal/ads/zzvy;->zzc(Landroid/content/Context;Lcom/google/android/gms/internal/ads/zzv;)Z

    move-result v8

    if-nez v8, :cond_6

    move v9, v4

    :goto_1
    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v10

    if-ge v9, v10, :cond_6

    invoke-interface {v6, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/google/android/gms/internal/ads/zzvy;

    invoke-virtual {v10, v1, p2}, Lcom/google/android/gms/internal/ads/zzvy;->zzc(Landroid/content/Context;Lcom/google/android/gms/internal/ads/zzv;)Z

    move-result v11

    if-eqz v11, :cond_5

    move v8, v4

    move v6, v5

    move-object v7, v10

    goto :goto_2

    :cond_5
    add-int/lit8 v9, v9, 0x1

    goto :goto_1

    :cond_6
    move v6, v4

    :goto_2
    if-eq v4, v8, :cond_7

    const/4 v9, 0x3

    goto :goto_3

    :cond_7
    const/4 v9, 0x4

    :goto_3
    invoke-virtual {v7, p2}, Lcom/google/android/gms/internal/ads/zzvy;->zze(Lcom/google/android/gms/internal/ads/zzv;)Z

    move-result v10

    if-eq v4, v10, :cond_8

    const/16 v10, 0x8

    goto :goto_4

    :cond_8
    const/16 v10, 0x10

    :goto_4
    iget-boolean v7, v7, Lcom/google/android/gms/internal/ads/zzvy;->zzg:Z

    if-eq v4, v7, :cond_9

    move v7, v5

    goto :goto_5

    :cond_9
    const/16 v7, 0x40

    :goto_5
    if-eq v4, v6, :cond_a

    move v2, v5

    :cond_a
    const-string v6, "video/dolby-vision"

    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-static {v1}, Lcom/google/android/gms/internal/ads/zzadq;->zza(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_b

    const/16 v2, 0x100

    :cond_b
    if-eqz v8, :cond_c

    invoke-static {v1, p1, p2, v3, v4}, Lcom/google/android/gms/internal/ads/zzadu;->zzbv(Landroid/content/Context;Lcom/google/android/gms/internal/ads/zzwh;Lcom/google/android/gms/internal/ads/zzv;ZZ)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_c

    invoke-static {v1, p1, p2}, Lcom/google/android/gms/internal/ads/zzwp;->zze(Landroid/content/Context;Ljava/util/List;Lcom/google/android/gms/internal/ads/zzv;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/internal/ads/zzvy;

    invoke-virtual {p1, v1, p2}, Lcom/google/android/gms/internal/ads/zzvy;->zzc(Landroid/content/Context;Lcom/google/android/gms/internal/ads/zzv;)Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/ads/zzvy;->zze(Lcom/google/android/gms/internal/ads/zzv;)Z

    move-result p1

    if-eqz p1, :cond_c

    const/16 v5, 0x20

    :cond_c
    or-int p1, v9, v10

    or-int/2addr p1, v5

    or-int/2addr p1, v7

    or-int/2addr p1, v2

    return p1
.end method

.method public final zzag(Lcom/google/android/gms/internal/ads/zzwh;Lcom/google/android/gms/internal/ads/zzv;Z)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/internal/ads/zzwj;
        }
    .end annotation

    iget-object p3, p0, Lcom/google/android/gms/internal/ads/zzadu;->zze:Landroid/content/Context;

    const/4 v0, 0x0

    invoke-static {p3, p1, p2, v0, v0}, Lcom/google/android/gms/internal/ads/zzadu;->zzbv(Landroid/content/Context;Lcom/google/android/gms/internal/ads/zzwh;Lcom/google/android/gms/internal/ads/zzv;ZZ)Ljava/util/List;

    move-result-object p1

    invoke-static {p3, p1, p2}, Lcom/google/android/gms/internal/ads/zzwp;->zze(Landroid/content/Context;Ljava/util/List;Lcom/google/android/gms/internal/ads/zzv;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final zzai(Lcom/google/android/gms/internal/ads/zzvy;Lcom/google/android/gms/internal/ads/zzv;Landroid/media/MediaCrypto;F)Lcom/google/android/gms/internal/ads/zzvr;
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p4

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzje;->zzJ()[Lcom/google/android/gms/internal/ads/zzv;

    move-result-object v4

    array-length v5, v4

    invoke-static/range {p1 .. p2}, Lcom/google/android/gms/internal/ads/zzadu;->zzbo(Lcom/google/android/gms/internal/ads/zzvy;Lcom/google/android/gms/internal/ads/zzv;)I

    move-result v6

    iget v7, v2, Lcom/google/android/gms/internal/ads/zzv;->zzx:I

    iget v8, v2, Lcom/google/android/gms/internal/ads/zzv;->zzw:I

    const/4 v11, -0x1

    const/4 v13, 0x1

    if-ne v5, v13, :cond_1

    if-eq v6, v11, :cond_0

    invoke-static/range {p1 .. p2}, Lcom/google/android/gms/internal/ads/zzadu;->zzay(Lcom/google/android/gms/internal/ads/zzvy;Lcom/google/android/gms/internal/ads/zzv;)I

    move-result v4

    if-eq v4, v11, :cond_0

    int-to-float v5, v6

    const/high16 v6, 0x3fc00000    # 1.5f

    mul-float/2addr v5, v6

    float-to-int v5, v5

    invoke-static {v5, v4}, Ljava/lang/Math;->min(II)I

    move-result v6

    :cond_0
    new-instance v4, Lcom/google/android/gms/internal/ads/zzads;

    invoke-direct {v4, v8, v7, v6}, Lcom/google/android/gms/internal/ads/zzads;-><init>(III)V

    goto/16 :goto_c

    :cond_1
    move v12, v7

    move v10, v8

    const/4 v14, 0x0

    const/4 v15, 0x0

    :goto_0
    if-ge v14, v5, :cond_6

    aget-object v9, v4, v14

    iget-object v13, v2, Lcom/google/android/gms/internal/ads/zzv;->zzG:Lcom/google/android/gms/internal/ads/zzi;

    if-eqz v13, :cond_2

    iget-object v11, v9, Lcom/google/android/gms/internal/ads/zzv;->zzG:Lcom/google/android/gms/internal/ads/zzi;

    if-nez v11, :cond_2

    invoke-virtual {v9}, Lcom/google/android/gms/internal/ads/zzv;->zza()Lcom/google/android/gms/internal/ads/zzt;

    move-result-object v9

    invoke-virtual {v9, v13}, Lcom/google/android/gms/internal/ads/zzt;->zzF(Lcom/google/android/gms/internal/ads/zzi;)Lcom/google/android/gms/internal/ads/zzt;

    invoke-virtual {v9}, Lcom/google/android/gms/internal/ads/zzt;->zzQ()Lcom/google/android/gms/internal/ads/zzv;

    move-result-object v9

    :cond_2
    invoke-virtual {v1, v2, v9}, Lcom/google/android/gms/internal/ads/zzvy;->zzf(Lcom/google/android/gms/internal/ads/zzv;Lcom/google/android/gms/internal/ads/zzv;)Lcom/google/android/gms/internal/ads/zzjj;

    move-result-object v11

    iget v11, v11, Lcom/google/android/gms/internal/ads/zzjj;->zzd:I

    if-eqz v11, :cond_5

    iget v11, v9, Lcom/google/android/gms/internal/ads/zzv;->zzw:I

    const/4 v13, -0x1

    if-eq v11, v13, :cond_4

    move-object/from16 v16, v4

    iget v4, v9, Lcom/google/android/gms/internal/ads/zzv;->zzx:I

    if-ne v4, v13, :cond_3

    :goto_1
    const/4 v4, 0x1

    goto :goto_2

    :cond_3
    const/4 v4, 0x0

    goto :goto_2

    :cond_4
    move-object/from16 v16, v4

    goto :goto_1

    :goto_2
    or-int/2addr v15, v4

    invoke-static {v10, v11}, Ljava/lang/Math;->max(II)I

    move-result v10

    iget v4, v9, Lcom/google/android/gms/internal/ads/zzv;->zzx:I

    invoke-static {v12, v4}, Ljava/lang/Math;->max(II)I

    move-result v12

    invoke-static {v1, v9}, Lcom/google/android/gms/internal/ads/zzadu;->zzbo(Lcom/google/android/gms/internal/ads/zzvy;Lcom/google/android/gms/internal/ads/zzv;)I

    move-result v4

    invoke-static {v6, v4}, Ljava/lang/Math;->max(II)I

    move-result v4

    move v6, v4

    goto :goto_3

    :cond_5
    move-object/from16 v16, v4

    const/4 v13, -0x1

    :goto_3
    add-int/lit8 v14, v14, 0x1

    move v11, v13

    move-object/from16 v4, v16

    const/4 v13, 0x1

    goto :goto_0

    :cond_6
    if-eqz v15, :cond_10

    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    invoke-static {v12}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    add-int/lit8 v4, v4, 0x2c

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    new-instance v9, Ljava/lang/StringBuilder;

    add-int/2addr v4, v5

    invoke-direct {v9, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v4, "Resolutions unknown. Codec max resolution: "

    const-string v5, "x"

    invoke-static {v10, v12, v4, v5, v9}, LMm1;->k(IILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v4

    const-string v9, "MediaCodecVideoRenderer"

    invoke-static {v9, v4}, Lcom/google/android/gms/internal/ads/zzeh;->zzc(Ljava/lang/String;Ljava/lang/String;)V

    if-le v7, v8, :cond_7

    const/4 v4, 0x1

    goto :goto_4

    :cond_7
    const/4 v4, 0x0

    :goto_4
    if-eqz v4, :cond_8

    move v11, v7

    :goto_5
    const/4 v13, 0x1

    goto :goto_6

    :cond_8
    move v11, v8

    goto :goto_5

    :goto_6
    if-eq v13, v4, :cond_9

    move v13, v7

    goto :goto_7

    :cond_9
    move v13, v8

    :goto_7
    sget-object v14, Lcom/google/android/gms/internal/ads/zzadu;->zzb:[I

    move-object/from16 v16, v14

    const/4 v15, 0x0

    :goto_8
    const/16 v14, 0x9

    if-ge v15, v14, :cond_a

    int-to-float v14, v13

    move/from16 v17, v14

    int-to-float v14, v11

    move/from16 v18, v14

    aget v14, v16, v15

    move/from16 v19, v15

    int-to-float v15, v14

    if-le v14, v11, :cond_a

    div-float v17, v17, v18

    mul-float v15, v15, v17

    float-to-int v15, v15

    if-gt v15, v13, :cond_b

    :cond_a
    const/4 v11, 0x0

    goto :goto_b

    :cond_b
    move/from16 v17, v11

    const/4 v11, 0x1

    if-eq v11, v4, :cond_c

    move/from16 v18, v13

    move v13, v14

    goto :goto_9

    :cond_c
    move/from16 v18, v13

    move v13, v15

    :goto_9
    if-ne v11, v4, :cond_d

    goto :goto_a

    :cond_d
    move v14, v15

    :goto_a
    invoke-virtual {v1, v13, v14}, Lcom/google/android/gms/internal/ads/zzvy;->zzi(II)Landroid/graphics/Point;

    move-result-object v11

    iget v13, v2, Lcom/google/android/gms/internal/ads/zzv;->zzA:F

    if-eqz v11, :cond_e

    float-to-double v13, v13

    iget v15, v11, Landroid/graphics/Point;->x:I

    move/from16 v20, v4

    iget v4, v11, Landroid/graphics/Point;->y:I

    invoke-virtual {v1, v15, v4, v13, v14}, Lcom/google/android/gms/internal/ads/zzvy;->zzg(IID)Z

    move-result v4

    if-eqz v4, :cond_f

    goto :goto_b

    :cond_e
    move/from16 v20, v4

    :cond_f
    add-int/lit8 v15, v19, 0x1

    move/from16 v11, v17

    move/from16 v13, v18

    move/from16 v4, v20

    goto :goto_8

    :goto_b
    if-eqz v11, :cond_10

    iget v4, v11, Landroid/graphics/Point;->x:I

    invoke-static {v10, v4}, Ljava/lang/Math;->max(II)I

    move-result v10

    iget v4, v11, Landroid/graphics/Point;->y:I

    invoke-static {v12, v4}, Ljava/lang/Math;->max(II)I

    move-result v12

    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/zzv;->zza()Lcom/google/android/gms/internal/ads/zzt;

    move-result-object v4

    invoke-virtual {v4, v10}, Lcom/google/android/gms/internal/ads/zzt;->zzv(I)Lcom/google/android/gms/internal/ads/zzt;

    invoke-virtual {v4, v12}, Lcom/google/android/gms/internal/ads/zzt;->zzw(I)Lcom/google/android/gms/internal/ads/zzt;

    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/zzt;->zzQ()Lcom/google/android/gms/internal/ads/zzv;

    move-result-object v4

    invoke-static {v1, v4}, Lcom/google/android/gms/internal/ads/zzadu;->zzay(Lcom/google/android/gms/internal/ads/zzvy;Lcom/google/android/gms/internal/ads/zzv;)I

    move-result v4

    invoke-static {v6, v4}, Ljava/lang/Math;->max(II)I

    move-result v6

    const/16 v4, 0x23

    invoke-static {v10, v4}, LMA2;->a(II)I

    move-result v11

    invoke-static {v12}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    new-instance v13, Ljava/lang/StringBuilder;

    add-int/2addr v11, v4

    invoke-direct {v13, v11}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v4, "Codec max resolution adjusted to: "

    invoke-static {v10, v12, v4, v5, v13}, LMm1;->k(IILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v9, v4}, Lcom/google/android/gms/internal/ads/zzeh;->zzc(Ljava/lang/String;Ljava/lang/String;)V

    :cond_10
    new-instance v4, Lcom/google/android/gms/internal/ads/zzads;

    invoke-direct {v4, v10, v12, v6}, Lcom/google/android/gms/internal/ads/zzads;-><init>(III)V

    :goto_c
    iget-object v5, v1, Lcom/google/android/gms/internal/ads/zzvy;->zzc:Ljava/lang/String;

    iput-object v4, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzp:Lcom/google/android/gms/internal/ads/zzads;

    iget-boolean v6, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzh:Z

    new-instance v9, Landroid/media/MediaFormat;

    invoke-direct {v9}, Landroid/media/MediaFormat;-><init>()V

    const-string v10, "mime"

    invoke-virtual {v9, v10, v5}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v5, "width"

    invoke-virtual {v9, v5, v8}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    const-string v5, "height"

    invoke-virtual {v9, v5, v7}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    iget-object v5, v2, Lcom/google/android/gms/internal/ads/zzv;->zzs:Ljava/util/List;

    invoke-static {v9, v5}, Lcom/google/android/gms/internal/ads/zzek;->zza(Landroid/media/MediaFormat;Ljava/util/List;)V

    iget v5, v2, Lcom/google/android/gms/internal/ads/zzv;->zzA:F

    const/high16 v7, -0x40800000    # -1.0f

    cmpl-float v8, v5, v7

    if-eqz v8, :cond_11

    const-string v8, "frame-rate"

    invoke-virtual {v9, v8, v5}, Landroid/media/MediaFormat;->setFloat(Ljava/lang/String;F)V

    :cond_11
    iget v5, v2, Lcom/google/android/gms/internal/ads/zzv;->zzB:I

    const-string v8, "rotation-degrees"

    invoke-static {v9, v8, v5}, Lcom/google/android/gms/internal/ads/zzek;->zzb(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    iget-object v5, v2, Lcom/google/android/gms/internal/ads/zzv;->zzG:Lcom/google/android/gms/internal/ads/zzi;

    if-eqz v5, :cond_12

    const-string v8, "color-transfer"

    iget v10, v5, Lcom/google/android/gms/internal/ads/zzi;->zzd:I

    invoke-static {v9, v8, v10}, Lcom/google/android/gms/internal/ads/zzek;->zzb(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    const-string v8, "color-standard"

    iget v10, v5, Lcom/google/android/gms/internal/ads/zzi;->zzb:I

    invoke-static {v9, v8, v10}, Lcom/google/android/gms/internal/ads/zzek;->zzb(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    const-string v8, "color-range"

    iget v10, v5, Lcom/google/android/gms/internal/ads/zzi;->zzc:I

    invoke-static {v9, v8, v10}, Lcom/google/android/gms/internal/ads/zzek;->zzb(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    iget-object v5, v5, Lcom/google/android/gms/internal/ads/zzi;->zze:[B

    if-eqz v5, :cond_12

    const-string v8, "hdr-static-info"

    invoke-static {v5}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v5

    invoke-virtual {v9, v8, v5}, Landroid/media/MediaFormat;->setByteBuffer(Ljava/lang/String;Ljava/nio/ByteBuffer;)V

    :cond_12
    iget-object v5, v2, Lcom/google/android/gms/internal/ads/zzv;->zzp:Ljava/lang/String;

    const-string v8, "video/dolby-vision"

    invoke-virtual {v8, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_13

    invoke-static {v2}, Lcom/google/android/gms/internal/ads/zzdr;->zze(Lcom/google/android/gms/internal/ads/zzv;)Landroid/util/Pair;

    move-result-object v5

    if-eqz v5, :cond_13

    iget-object v5, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    const-string v8, "profile"

    invoke-static {v9, v8, v5}, Lcom/google/android/gms/internal/ads/zzek;->zzb(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    :cond_13
    iget v5, v4, Lcom/google/android/gms/internal/ads/zzads;->zza:I

    const-string v8, "max-width"

    invoke-virtual {v9, v8, v5}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    iget v5, v4, Lcom/google/android/gms/internal/ads/zzads;->zzb:I

    const-string v8, "max-height"

    invoke-virtual {v9, v8, v5}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    iget v4, v4, Lcom/google/android/gms/internal/ads/zzads;->zzc:I

    const-string v5, "max-input-size"

    invoke-static {v9, v5, v4}, Lcom/google/android/gms/internal/ads/zzek;->zzb(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    const-string v4, "priority"

    const/4 v5, 0x0

    invoke-virtual {v9, v4, v5}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    cmpl-float v4, v3, v7

    if-eqz v4, :cond_14

    const-string v4, "operating-rate"

    invoke-virtual {v9, v4, v3}, Landroid/media/MediaFormat;->setFloat(Ljava/lang/String;F)V

    :cond_14
    if-eqz v6, :cond_15

    const-string v3, "no-post-process"

    const/4 v11, 0x1

    invoke-virtual {v9, v3, v11}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    const-string v3, "auto-frc"

    invoke-virtual {v9, v3, v5}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    :cond_15
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x23

    if-lt v3, v4, :cond_16

    iget v3, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzP:I

    neg-int v3, v3

    invoke-static {v5, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    const-string v4, "importance"

    invoke-virtual {v9, v4, v3}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    :cond_16
    invoke-virtual {v0, v9}, Lcom/google/android/gms/internal/ads/zzwf;->zzbk(Landroid/media/MediaFormat;)V

    invoke-direct/range {p0 .. p1}, Lcom/google/android/gms/internal/ads/zzadu;->zzbB(Lcom/google/android/gms/internal/ads/zzvy;)Landroid/view/Surface;

    move-result-object v3

    iget-object v4, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz v4, :cond_17

    iget-object v4, v0, Lcom/google/android/gms/internal/ads/zzadu;->zze:Landroid/content/Context;

    invoke-static {v4}, Lcom/google/android/gms/internal/ads/zzfq;->zzV(Landroid/content/Context;)Z

    move-result v4

    if-nez v4, :cond_17

    const-string v4, "allow-frame-drop"

    const/4 v5, 0x0

    invoke-virtual {v9, v4, v5}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    :cond_17
    const/4 v4, 0x0

    invoke-static {v1, v9, v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzvr;->zzb(Lcom/google/android/gms/internal/ads/zzvy;Landroid/media/MediaFormat;Lcom/google/android/gms/internal/ads/zzv;Landroid/view/Surface;Landroid/media/MediaCrypto;)Lcom/google/android/gms/internal/ads/zzvr;

    move-result-object v1

    return-object v1
.end method

.method public final zzaj(Lcom/google/android/gms/internal/ads/zzvy;Lcom/google/android/gms/internal/ads/zzv;Lcom/google/android/gms/internal/ads/zzv;Z)Lcom/google/android/gms/internal/ads/zzjj;
    .locals 8

    invoke-virtual {p1, p2, p3}, Lcom/google/android/gms/internal/ads/zzvy;->zzf(Lcom/google/android/gms/internal/ads/zzv;Lcom/google/android/gms/internal/ads/zzv;)Lcom/google/android/gms/internal/ads/zzjj;

    move-result-object v0

    iget v1, v0, Lcom/google/android/gms/internal/ads/zzjj;->zze:I

    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzp:Lcom/google/android/gms/internal/ads/zzads;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v3, p3, Lcom/google/android/gms/internal/ads/zzv;->zzw:I

    iget v4, v2, Lcom/google/android/gms/internal/ads/zzads;->zza:I

    if-gt v3, v4, :cond_0

    iget v3, p3, Lcom/google/android/gms/internal/ads/zzv;->zzx:I

    iget v4, v2, Lcom/google/android/gms/internal/ads/zzads;->zzb:I

    if-le v3, v4, :cond_1

    :cond_0
    or-int/lit16 v1, v1, 0x100

    :cond_1
    invoke-static {p1, p3}, Lcom/google/android/gms/internal/ads/zzadu;->zzbo(Lcom/google/android/gms/internal/ads/zzvy;Lcom/google/android/gms/internal/ads/zzv;)I

    move-result v3

    iget v2, v2, Lcom/google/android/gms/internal/ads/zzads;->zzc:I

    if-le v3, v2, :cond_2

    or-int/lit8 v1, v1, 0x40

    :cond_2
    iget v2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzD:I

    const/high16 v3, -0x80000000

    if-ne v2, v3, :cond_3

    goto :goto_0

    :cond_3
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1f

    if-ge v2, v3, :cond_6

    const/16 v3, 0x1e

    if-ne v2, v3, :cond_4

    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    const-string v3, "MiTV"

    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_6

    :cond_4
    iget v2, p2, Lcom/google/android/gms/internal/ads/zzv;->zzA:F

    const/high16 v3, -0x40800000    # -1.0f

    cmpl-float v4, v2, v3

    if-eqz v4, :cond_6

    iget v4, p3, Lcom/google/android/gms/internal/ads/zzv;->zzA:F

    cmpl-float v3, v4, v3

    if-eqz v3, :cond_6

    iget-boolean v3, p1, Lcom/google/android/gms/internal/ads/zzvy;->zzf:Z

    if-eqz v3, :cond_5

    if-nez p4, :cond_6

    :cond_5
    invoke-static {v4, v2}, Ljava/lang/Math;->max(FF)F

    move-result p4

    invoke-static {v4, v2}, Ljava/lang/Math;->min(FF)F

    move-result v2

    div-float/2addr p4, v2

    invoke-static {p4}, Ljava/lang/Math;->round(F)I

    move-result v2

    int-to-float v2, v2

    sub-float/2addr p4, v2

    invoke-static {p4}, Ljava/lang/Math;->abs(F)F

    move-result p4

    const v2, 0x3c23d70a    # 0.01f

    cmpl-float p4, p4, v2

    if-lez p4, :cond_6

    const/high16 p4, 0x10000

    or-int/2addr v1, p4

    :cond_6
    :goto_0
    iget-object v3, p1, Lcom/google/android/gms/internal/ads/zzvy;->zza:Ljava/lang/String;

    new-instance v2, Lcom/google/android/gms/internal/ads/zzjj;

    const/4 p1, 0x0

    if-eqz v1, :cond_7

    move v6, p1

    move v7, v1

    :goto_1
    move-object v4, p2

    move-object v5, p3

    goto :goto_2

    :cond_7
    iget p4, v0, Lcom/google/android/gms/internal/ads/zzjj;->zzd:I

    move v7, p1

    move v6, p4

    goto :goto_1

    :goto_2
    invoke-direct/range {v2 .. v7}, Lcom/google/android/gms/internal/ads/zzjj;-><init>(Ljava/lang/String;Lcom/google/android/gms/internal/ads/zzv;Lcom/google/android/gms/internal/ads/zzv;II)V

    return-object v2
.end method

.method public final zzal(FLcom/google/android/gms/internal/ads/zzv;[Lcom/google/android/gms/internal/ads/zzv;)F
    .locals 7

    const/4 v0, 0x0

    const/high16 v1, -0x40800000    # -1.0f

    move v2, v1

    :goto_0
    array-length v3, p3

    if-ge v0, v3, :cond_1

    aget-object v3, p3, v0

    iget v3, v3, Lcom/google/android/gms/internal/ads/zzv;->zzA:F

    cmpl-float v4, v3, v1

    if-eqz v4, :cond_0

    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    move-result v2

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    cmpl-float p3, v2, v1

    if-nez p3, :cond_2

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaK()Lcom/google/android/gms/internal/ads/zzvu;

    move-result-object p3

    if-eqz p3, :cond_2

    iget-object p3, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzk:Lcom/google/android/gms/internal/ads/zzadl;

    invoke-virtual {p3}, Lcom/google/android/gms/internal/ads/zzadl;->zzc()J

    move-result-wide v3

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v3, v5

    if-eqz v0, :cond_2

    invoke-virtual {p3}, Lcom/google/android/gms/internal/ads/zzadl;->zzc()J

    move-result-wide v2

    long-to-float p3, v2

    const v0, 0x4e6e6b28    # 1.0E9f

    div-float v2, v0, p3

    :cond_2
    cmpl-float p3, v2, v1

    if-nez p3, :cond_3

    move v2, v1

    goto :goto_1

    :cond_3
    mul-float/2addr v2, p1

    :goto_1
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzI:Lcom/google/android/gms/internal/ads/zznp;

    if-eqz p1, :cond_5

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaN()Lcom/google/android/gms/internal/ads/zzvy;

    move-result-object p1

    if-eqz p1, :cond_5

    iget p3, p2, Lcom/google/android/gms/internal/ads/zzv;->zzw:I

    iget p2, p2, Lcom/google/android/gms/internal/ads/zzv;->zzx:I

    invoke-virtual {p1, p3, p2}, Lcom/google/android/gms/internal/ads/zzvy;->zzh(II)F

    move-result p1

    cmpl-float p2, v2, v1

    if-eqz p2, :cond_4

    invoke-static {v2, p1}, Ljava/lang/Math;->max(FF)F

    move-result p1

    :cond_4
    return p1

    :cond_5
    return v2
.end method

.method public final zzam(Ljava/lang/String;Lcom/google/android/gms/internal/ads/zzvr;JJ)V
    .locals 1

    move-object p2, p1

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzg:Lcom/google/android/gms/internal/ads/zzafe;

    invoke-virtual/range {p1 .. p6}, Lcom/google/android/gms/internal/ads/zzafe;->zzb(Ljava/lang/String;JJ)V

    invoke-static {p2}, Lcom/google/android/gms/internal/ads/zzadu;->zzbt(Ljava/lang/String;)Z

    move-result p1

    iput-boolean p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzq:Z

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaN()Lcom/google/android/gms/internal/ads/zzvy;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p3, 0x1d

    const/4 p4, 0x1

    const/4 p5, 0x0

    if-lt p2, p3, :cond_1

    iget-object p2, p1, Lcom/google/android/gms/internal/ads/zzvy;->zzb:Ljava/lang/String;

    const-string p3, "video/x-vnd.on2.vp9"

    invoke-virtual {p3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzvy;->zzb()[Landroid/media/MediaCodecInfo$CodecProfileLevel;

    move-result-object p1

    array-length p2, p1

    move p3, p5

    :goto_0
    if-ge p3, p2, :cond_1

    aget-object p6, p1, p3

    iget p6, p6, Landroid/media/MediaCodecInfo$CodecProfileLevel;->profile:I

    const/16 v0, 0x4000

    if-ne p6, v0, :cond_0

    move p1, p4

    goto :goto_1

    :cond_0
    add-int/lit8 p3, p3, 0x1

    goto :goto_0

    :cond_1
    move p1, p5

    :goto_1
    iput-boolean p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzs:Z

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x25

    if-ge p1, p2, :cond_2

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaN()Lcom/google/android/gms/internal/ads/zzvy;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p1, Lcom/google/android/gms/internal/ads/zzvy;->zzb:Ljava/lang/String;

    const-string p2, "video/av01"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaN()Lcom/google/android/gms/internal/ads/zzvy;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p1, Lcom/google/android/gms/internal/ads/zzvy;->zzb:Ljava/lang/String;

    const-string p2, "video/hevc"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_2

    :cond_2
    move p4, p5

    :cond_3
    :goto_2
    iput-boolean p4, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzr:Z

    return-void
.end method

.method public final zzan(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzg:Lcom/google/android/gms/internal/ads/zzafe;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/zzafe;->zzh(Ljava/lang/String;)V

    return-void
.end method

.method public final zzao(Ljava/lang/Exception;)V
    .locals 2

    const-string v0, "MediaCodecVideoRenderer"

    const-string v1, "Video codec error"

    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/ads/zzeh;->zzf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzg:Lcom/google/android/gms/internal/ads/zzafe;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/zzafe;->zzj(Ljava/lang/Exception;)V

    return-void
.end method

.method public final zzap(Lcom/google/android/gms/internal/ads/zzme;)Lcom/google/android/gms/internal/ads/zzjj;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/internal/ads/zzjr;
        }
    .end annotation

    invoke-super {p0, p1}, Lcom/google/android/gms/internal/ads/zzwf;->zzap(Lcom/google/android/gms/internal/ads/zzme;)Lcom/google/android/gms/internal/ads/zzjj;

    move-result-object v0

    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzt:Z

    iget-object p1, p1, Lcom/google/android/gms/internal/ads/zzme;->zzb:Lcom/google/android/gms/internal/ads/zzv;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzg:Lcom/google/android/gms/internal/ads/zzafe;

    invoke-virtual {v1, p1, v0}, Lcom/google/android/gms/internal/ads/zzafe;->zzc(Lcom/google/android/gms/internal/ads/zzv;Lcom/google/android/gms/internal/ads/zzjj;)V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzn:Lcom/google/android/gms/internal/ads/zzael;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/zzael;->zzd()V

    :cond_0
    return-object v0
.end method

.method public final zzaq(Lcom/google/android/gms/internal/ads/zzv;Landroid/media/MediaFormat;)V
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaK()Lcom/google/android/gms/internal/ads/zzvu;

    move-result-object v3

    if-eqz v3, :cond_0

    iget v4, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzC:I

    invoke-interface {v3, v4}, Lcom/google/android/gms/internal/ads/zzvu;->zzq(I)V

    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "crop-right"

    invoke-virtual {v2, v3}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    move-result v4

    const-string v5, "crop-top"

    const-string v6, "crop-bottom"

    const-string v7, "crop-left"

    const/4 v8, 0x1

    const/4 v9, 0x0

    if-eqz v4, :cond_1

    invoke-virtual {v2, v7}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-virtual {v2, v6}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-virtual {v2, v5}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_1

    move v4, v8

    goto :goto_0

    :cond_1
    move v4, v9

    :goto_0
    if-eqz v4, :cond_2

    invoke-virtual {v2, v3}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result v3

    invoke-virtual {v2, v7}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result v7

    sub-int/2addr v3, v7

    add-int/2addr v3, v8

    goto :goto_1

    :cond_2
    const-string v3, "width"

    invoke-virtual {v2, v3}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result v3

    :goto_1
    if-eqz v4, :cond_3

    invoke-virtual {v2, v6}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result v4

    invoke-virtual {v2, v5}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result v2

    sub-int/2addr v4, v2

    add-int/2addr v4, v8

    goto :goto_2

    :cond_3
    const-string v4, "height"

    invoke-virtual {v2, v4}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result v4

    :goto_2
    iget v2, v1, Lcom/google/android/gms/internal/ads/zzv;->zzD:F

    iget v5, v1, Lcom/google/android/gms/internal/ads/zzv;->zzB:I

    const/16 v6, 0x5a

    if-eq v5, v6, :cond_4

    const/16 v6, 0x10e

    if-ne v5, v6, :cond_5

    :cond_4
    const/high16 v5, 0x3f800000    # 1.0f

    div-float v2, v5, v2

    move/from16 v17, v4

    move v4, v3

    move/from16 v3, v17

    :cond_5
    new-instance v5, Lcom/google/android/gms/internal/ads/zzbv;

    invoke-direct {v5, v3, v4, v2}, Lcom/google/android/gms/internal/ads/zzbv;-><init>(IIF)V

    iput-object v5, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzN:Lcom/google/android/gms/internal/ads/zzbv;

    iget-object v10, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz v10, :cond_9

    iget-boolean v5, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzT:Z

    if-eqz v5, :cond_9

    if-lez v3, :cond_8

    if-gtz v4, :cond_6

    goto :goto_3

    :cond_6
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/zzv;->zza()Lcom/google/android/gms/internal/ads/zzt;

    move-result-object v1

    invoke-virtual {v1, v3}, Lcom/google/android/gms/internal/ads/zzt;->zzv(I)Lcom/google/android/gms/internal/ads/zzt;

    invoke-virtual {v1, v4}, Lcom/google/android/gms/internal/ads/zzt;->zzw(I)Lcom/google/android/gms/internal/ads/zzt;

    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/zzt;->zzC(F)Lcom/google/android/gms/internal/ads/zzt;

    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/zzt;->zzQ()Lcom/google/android/gms/internal/ads/zzv;

    move-result-object v12

    iget v15, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzw:I

    iget-object v1, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzx:Ljava/util/List;

    if-nez v1, :cond_7

    invoke-static {}, Lcom/google/android/gms/internal/ads/zzgzb;->zzi()Lcom/google/android/gms/internal/ads/zzgzb;

    move-result-object v1

    :cond_7
    move-object/from16 v16, v1

    const/4 v11, 0x1

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzwf;->zzbj()J

    move-result-wide v13

    invoke-interface/range {v10 .. v16}, Lcom/google/android/gms/internal/ads/zzafk;->zzs(ILcom/google/android/gms/internal/ads/zzv;JILjava/util/List;)V

    const/4 v1, 0x2

    iput v1, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzw:I

    goto :goto_4

    :cond_8
    :goto_3
    return-void

    :cond_9
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzk:Lcom/google/android/gms/internal/ads/zzadl;

    iget v1, v1, Lcom/google/android/gms/internal/ads/zzv;->zzA:F

    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/zzadl;->zza(F)V

    :goto_4
    iput-boolean v9, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzT:Z

    return-void
.end method

.method public final zzar(JJJZZ)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/internal/ads/zzjr;
        }
    .end annotation

    iget-object p5, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz p5, :cond_0

    iget-boolean p5, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzf:Z

    if-eqz p5, :cond_0

    iget-wide p5, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzS:J

    neg-long p5, p5

    sub-long/2addr p3, p5

    :cond_0
    const-wide/32 p5, -0x7a120

    cmp-long p1, p1, p5

    const/4 p2, 0x0

    if-gez p1, :cond_6

    if-nez p7, :cond_6

    invoke-virtual {p0, p3, p4}, Lcom/google/android/gms/internal/ads/zzje;->zzS(J)I

    move-result p1

    if-nez p1, :cond_1

    goto :goto_2

    :cond_1
    iput-wide p3, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzJ:J

    iget-object p3, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzi:Lcom/google/android/gms/internal/ads/zzaek;

    iget-object p4, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzo:Ljava/util/PriorityQueue;

    invoke-virtual {p3}, Lcom/google/android/gms/internal/ads/zzaek;->zzl()Z

    move-result p3

    invoke-virtual {p4}, Ljava/util/PriorityQueue;->iterator()Ljava/util/Iterator;

    move-result-object p5

    move p6, p2

    move p7, p6

    :goto_0
    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzje;->zzH()J

    move-result-wide v2

    cmp-long v0, v0, v2

    if-ltz v0, :cond_2

    if-nez p3, :cond_2

    add-int/lit8 p6, p6, 0x1

    goto :goto_0

    :cond_2
    add-int/lit8 p7, p7, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {p4}, Ljava/util/PriorityQueue;->clear()V

    const/4 p3, 0x1

    if-eqz p8, :cond_4

    iget-object p4, p0, Lcom/google/android/gms/internal/ads/zzwf;->zza:Lcom/google/android/gms/internal/ads/zzji;

    iget p5, p4, Lcom/google/android/gms/internal/ads/zzji;->zzd:I

    add-int/2addr p5, p1

    iget p1, p4, Lcom/google/android/gms/internal/ads/zzji;->zzf:I

    iget p8, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzH:I

    add-int/2addr p1, p8

    iput p1, p4, Lcom/google/android/gms/internal/ads/zzji;->zzf:I

    add-int/2addr p5, p6

    add-int/2addr p5, p7

    iput p5, p4, Lcom/google/android/gms/internal/ads/zzji;->zzd:I

    goto :goto_1

    :cond_4
    iget-object p4, p0, Lcom/google/android/gms/internal/ads/zzwf;->zza:Lcom/google/android/gms/internal/ads/zzji;

    iget p5, p4, Lcom/google/android/gms/internal/ads/zzji;->zzj:I

    add-int/2addr p5, p3

    iput p5, p4, Lcom/google/android/gms/internal/ads/zzji;->zzj:I

    add-int/2addr p1, p6

    iget p4, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzH:I

    invoke-virtual {p0, p1, p4}, Lcom/google/android/gms/internal/ads/zzadu;->zzaB(II)V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzwf;->zza:Lcom/google/android/gms/internal/ads/zzji;

    iget p4, p1, Lcom/google/android/gms/internal/ads/zzji;->zzd:I

    add-int/2addr p4, p7

    iput p4, p1, Lcom/google/android/gms/internal/ads/zzji;->zzd:I

    :goto_1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaP()Z

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz p1, :cond_5

    invoke-interface {p1, p2}, Lcom/google/android/gms/internal/ads/zzafk;->zzg(Z)V

    :cond_5
    return p3

    :cond_6
    :goto_2
    return p2
.end method

.method public final zzas()V
    .locals 4

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/zzafk;->zzi()V

    iget-wide v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzS:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v0, v2

    if-nez v2, :cond_0

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzbj()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzS:J

    :cond_0
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    neg-long v0, v0

    invoke-interface {v2, v0, v1}, Lcom/google/android/gms/internal/ads/zzafk;->zzo(J)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzi:Lcom/google/android/gms/internal/ads/zzaek;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/zzaek;->zzb(I)V

    :goto_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzT:Z

    return-void
.end method

.method public final zzat(JJLcom/google/android/gms/internal/ads/zzvu;Ljava/nio/ByteBuffer;IIIJZZLcom/google/android/gms/internal/ads/zzv;)Z
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/internal/ads/zzjr;
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p5

    move/from16 v3, p7

    move-wide/from16 v6, p10

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/zzwf;->zzbi()J

    move-result-wide v4

    sub-long v4, v6, v4

    iget-object v0, v1, Lcom/google/android/gms/internal/ads/zzadu;->zzi:Lcom/google/android/gms/internal/ads/zzaek;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zzaek;->zzl()Z

    move-result v8

    const/4 v9, 0x0

    move v10, v9

    move v11, v10

    :goto_0
    iget-object v12, v1, Lcom/google/android/gms/internal/ads/zzadu;->zzo:Ljava/util/PriorityQueue;

    invoke-virtual {v12}, Ljava/util/PriorityQueue;->peek()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Long;

    const-wide/16 v14, 0x3e8

    if-eqz v13, :cond_1

    invoke-virtual {v13}, Ljava/lang/Long;->longValue()J

    move-result-wide v16

    cmp-long v16, v16, v6

    if-gez v16, :cond_1

    invoke-virtual {v12}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    iget-object v12, v1, Lcom/google/android/gms/internal/ads/zzadu;->zzk:Lcom/google/android/gms/internal/ads/zzadl;

    invoke-virtual {v13}, Ljava/lang/Long;->longValue()J

    move-result-wide v16

    mul-long v14, v14, v16

    invoke-virtual {v12, v14, v15}, Lcom/google/android/gms/internal/ads/zzadl;->zzb(J)V

    invoke-virtual {v13}, Ljava/lang/Long;->longValue()J

    move-result-wide v12

    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/zzje;->zzH()J

    move-result-wide v14

    cmp-long v12, v12, v14

    if-ltz v12, :cond_0

    if-nez v8, :cond_0

    add-int/lit8 v10, v10, 0x1

    goto :goto_0

    :cond_0
    add-int/lit8 v11, v11, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v1, v10, v9}, Lcom/google/android/gms/internal/ads/zzadu;->zzaB(II)V

    iget-object v8, v1, Lcom/google/android/gms/internal/ads/zzwf;->zza:Lcom/google/android/gms/internal/ads/zzji;

    iget v10, v8, Lcom/google/android/gms/internal/ads/zzji;->zzd:I

    add-int/2addr v10, v11

    iput v10, v8, Lcom/google/android/gms/internal/ads/zzji;->zzd:I

    iget-object v8, v1, Lcom/google/android/gms/internal/ads/zzadu;->zzk:Lcom/google/android/gms/internal/ads/zzadl;

    mul-long v10, v6, v14

    invoke-virtual {v8, v10, v11}, Lcom/google/android/gms/internal/ads/zzadl;->zzb(J)V

    iget-object v10, v1, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    const/4 v11, 0x1

    if-eqz v10, :cond_3

    if-eqz p12, :cond_2

    if-nez p13, :cond_2

    invoke-virtual {v1, v2, v3, v4, v5}, Lcom/google/android/gms/internal/ads/zzadu;->zzaz(Lcom/google/android/gms/internal/ads/zzvu;IJ)V

    return v11

    :cond_2
    new-instance v0, Lcom/google/android/gms/internal/ads/zzadp;

    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/zzadp;-><init>(Lcom/google/android/gms/internal/ads/zzadu;Lcom/google/android/gms/internal/ads/zzvu;IJ)V

    invoke-interface {v10, v6, v7, v0}, Lcom/google/android/gms/internal/ads/zzafk;->zzu(JLcom/google/android/gms/internal/ads/zzafi;)Z

    move-result v0

    return v0

    :cond_3
    move-object v2, v8

    move v3, v9

    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/zzwf;->zzbj()J

    move-result-wide v8

    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/zzadl;->zzc()J

    move-result-wide v12

    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/zzadl;->zzd()J

    move-result-wide v14

    iget-object v2, v1, Lcom/google/android/gms/internal/ads/zzadu;->zzj:Lcom/google/android/gms/internal/ads/zzaei;

    move-object v10, v1

    move-object v1, v0

    move-object v0, v10

    move/from16 v10, p12

    move/from16 v11, p13

    move-object/from16 v16, v2

    move/from16 v17, v3

    move-wide/from16 v18, v4

    move-wide v2, v6

    move-wide/from16 v4, p1

    move-wide/from16 v6, p3

    invoke-virtual/range {v1 .. v16}, Lcom/google/android/gms/internal/ads/zzaek;->zzm(JJJJZZJJLcom/google/android/gms/internal/ads/zzaei;)I

    move-result v1

    iget-object v4, v0, Lcom/google/android/gms/internal/ads/zzadu;->zzn:Lcom/google/android/gms/internal/ads/zzael;

    if-eqz v4, :cond_4

    const/4 v5, 0x5

    if-eq v1, v5, :cond_5

    const/4 v5, 0x4

    if-eq v1, v5, :cond_5

    invoke-virtual/range {v16 .. v16}, Lcom/google/android/gms/internal/ads/zzaei;->zza()J

    move-result-wide v5

    invoke-virtual {v4, v2, v3, v5, v6}, Lcom/google/android/gms/internal/ads/zzael;->zza(JJ)V

    :cond_4
    if-eqz v1, :cond_9

    const/4 v2, 0x1

    if-eq v1, v2, :cond_8

    const/4 v3, 0x2

    if-eq v1, v3, :cond_7

    const/4 v3, 0x3

    if-eq v1, v3, :cond_6

    :cond_5
    return v17

    :cond_6
    move-object/from16 v1, p5

    move/from16 v3, p7

    move-wide/from16 v4, v18

    invoke-virtual {v0, v1, v3, v4, v5}, Lcom/google/android/gms/internal/ads/zzadu;->zzaz(Lcom/google/android/gms/internal/ads/zzvu;IJ)V

    invoke-virtual/range {v16 .. v16}, Lcom/google/android/gms/internal/ads/zzaei;->zza()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Lcom/google/android/gms/internal/ads/zzadu;->zzaC(J)V

    return v2

    :cond_7
    move-object/from16 v1, p5

    move/from16 v3, p7

    move-wide/from16 v4, v18

    invoke-virtual {v0, v1, v3, v4, v5}, Lcom/google/android/gms/internal/ads/zzadu;->zzaA(Lcom/google/android/gms/internal/ads/zzvu;IJ)V

    invoke-virtual/range {v16 .. v16}, Lcom/google/android/gms/internal/ads/zzaei;->zza()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Lcom/google/android/gms/internal/ads/zzadu;->zzaC(J)V

    return v2

    :cond_8
    move-object/from16 v1, p5

    move/from16 v3, p7

    move-wide/from16 v4, v18

    invoke-virtual/range {v16 .. v16}, Lcom/google/android/gms/internal/ads/zzaei;->zzb()J

    move-result-wide v6

    invoke-virtual/range {v16 .. v16}, Lcom/google/android/gms/internal/ads/zzaei;->zza()J

    move-result-wide v8

    move-object/from16 p13, p14

    move-object/from16 p8, v0

    move-wide/from16 p9, v4

    move-wide/from16 p11, v6

    invoke-direct/range {p8 .. p13}, Lcom/google/android/gms/internal/ads/zzadu;->zzbz(JJLcom/google/android/gms/internal/ads/zzv;)V

    move-wide/from16 p13, p11

    move-wide/from16 p11, p9

    move-object/from16 p9, v1

    move/from16 p10, v3

    invoke-virtual/range {p8 .. p14}, Lcom/google/android/gms/internal/ads/zzadu;->zzaD(Lcom/google/android/gms/internal/ads/zzvu;IJJ)V

    move-object/from16 v1, p8

    invoke-virtual {v1, v8, v9}, Lcom/google/android/gms/internal/ads/zzadu;->zzaC(J)V

    return v2

    :cond_9
    move-object v1, v0

    move-wide/from16 v4, v18

    const/4 v2, 0x1

    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/zzje;->zzM()Lcom/google/android/gms/internal/ads/zzdp;

    move-result-object v0

    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/zzdp;->zzc()J

    move-result-wide v6

    move-object/from16 p13, p14

    move-object/from16 p8, v1

    move-wide/from16 p9, v4

    move-wide/from16 p11, v6

    invoke-direct/range {p8 .. p13}, Lcom/google/android/gms/internal/ads/zzadu;->zzbz(JJLcom/google/android/gms/internal/ads/zzv;)V

    move-wide/from16 p13, p11

    move-wide/from16 p11, p9

    move-object/from16 p9, p5

    move/from16 p10, p7

    invoke-virtual/range {p8 .. p14}, Lcom/google/android/gms/internal/ads/zzadu;->zzaD(Lcom/google/android/gms/internal/ads/zzvu;IJJ)V

    invoke-virtual/range {v16 .. v16}, Lcom/google/android/gms/internal/ads/zzaei;->zza()J

    move-result-wide v3

    invoke-virtual {v1, v3, v4}, Lcom/google/android/gms/internal/ads/zzadu;->zzaC(J)V

    return v2
.end method

.method public final zzau(Lcom/google/android/gms/internal/ads/zzjg;)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzg:Lcom/google/android/gms/internal/ads/zzafe;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/zzafe;->zzk(Lcom/google/android/gms/internal/ads/zzjg;)V

    return-void
.end method

.method public final zzav()V
    .locals 4

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/zzafk;->zzi()V

    return-void

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzbg()J

    move-result-wide v0

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v0, v2

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzbg()J

    :cond_1
    return-void
.end method

.method public final zzax(Lcom/google/android/gms/internal/ads/zzjc;)V
    .locals 8
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1d
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/internal/ads/zzjr;
        }
    .end annotation

    iget-object p1, p1, Lcom/google/android/gms/internal/ads/zzjc;->zze:Ljava/nio/ByteBuffer;

    if-nez p1, :cond_0

    goto/16 :goto_0

    :cond_0
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    move-result v0

    const/4 v1, 0x7

    if-lt v0, v1, :cond_4

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->get()B

    move-result v0

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v1

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v2

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->get()B

    move-result v3

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->get()B

    move-result v4

    const/4 v5, 0x0

    invoke-virtual {p1, v5}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    const/16 v6, -0x4b

    const/4 v7, 0x1

    if-ne v0, v6, :cond_2

    const/16 v0, 0x3c

    if-ne v1, v0, :cond_2

    if-ne v2, v7, :cond_2

    const/4 v0, 0x4

    if-ne v3, v0, :cond_2

    if-eqz v4, :cond_1

    if-ne v4, v7, :cond_2

    :cond_1
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzs:Z

    if-eqz v0, :cond_4

    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    move-result v0

    new-array v0, v0, [B

    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    invoke-virtual {p1, v5}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaK()Lcom/google/android/gms/internal/ads/zzvu;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    const-string v2, "hdr10-plus-info"

    invoke-virtual {v1, v2, v0}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    invoke-interface {p1, v1}, Lcom/google/android/gms/internal/ads/zzvu;->zzp(Landroid/os/Bundle;)V

    return-void

    :cond_2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x25

    if-lt v0, v1, :cond_4

    invoke-static {p1}, Lcom/google/android/gms/internal/ads/zzdr;->zzk(Ljava/nio/ByteBuffer;)Z

    move-result v0

    if-eqz v0, :cond_4

    const/4 v0, 0x5

    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    move-result v0

    new-array v1, v0, [B

    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    invoke-virtual {p1, v5}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    if-lez v0, :cond_3

    move v5, v7

    :cond_3
    iput-boolean v5, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzt:Z

    if-eqz v5, :cond_4

    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    const-string v0, "hdr-st2094-50-info"

    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaK()Lcom/google/android/gms/internal/ads/zzvu;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/ads/zzvu;->zzp(Landroid/os/Bundle;)V

    :cond_4
    :goto_0
    return-void
.end method

.method public final zzaz(Lcom/google/android/gms/internal/ads/zzvu;IJ)V
    .locals 0

    const-string p3, "skipVideoBuffer"

    invoke-static {p3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    const/4 p3, 0x0

    invoke-interface {p1, p2, p3}, Lcom/google/android/gms/internal/ads/zzvu;->zzc(IZ)V

    invoke-static {}, Landroid/os/Trace;->endSection()V

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzwf;->zza:Lcom/google/android/gms/internal/ads/zzji;

    iget p2, p1, Lcom/google/android/gms/internal/ads/zzji;->zzf:I

    add-int/lit8 p2, p2, 0x1

    iput p2, p1, Lcom/google/android/gms/internal/ads/zzji;->zzf:I

    return-void
.end method

.method public final zzbb(J)V
    .locals 0

    invoke-super {p0, p1, p2}, Lcom/google/android/gms/internal/ads/zzwf;->zzbb(J)V

    iget p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzH:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzH:I

    return-void
.end method

.method public final synthetic zzbq(F)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzi:Lcom/google/android/gms/internal/ads/zzaek;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/zzaek;->zzf(F)V

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzbf()V

    return-void
.end method

.method public final synthetic zzbr()V
    .locals 0

    invoke-direct {p0}, Lcom/google/android/gms/internal/ads/zzadu;->zzbD()V

    return-void
.end method

.method public final synthetic zzbs()Landroid/view/Surface;
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzy:Landroid/view/Surface;

    return-object v0
.end method

.method public final zzx(ILjava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/internal/ads/zzjr;
        }
    .end annotation

    const/4 v0, 0x1

    if-eq p1, v0, :cond_b

    const/4 v1, 0x7

    if-eq p1, v1, :cond_9

    const/16 v1, 0xa

    if-eq p1, v1, :cond_8

    const/4 v1, 0x4

    if-eq p1, v1, :cond_7

    const/4 v1, 0x5

    if-eq p1, v1, :cond_5

    const/16 v1, 0xd

    if-eq p1, v1, :cond_3

    const/16 v1, 0xe

    if-eq p1, v1, :cond_2

    const/4 v1, 0x0

    packed-switch p1, :pswitch_data_0

    invoke-super {p0, p1, p2}, Lcom/google/android/gms/internal/ads/zzwf;->zzx(ILjava/lang/Object;)V

    return-void

    :pswitch_0
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzI:Lcom/google/android/gms/internal/ads/zznp;

    if-nez p1, :cond_0

    move p1, v1

    goto :goto_0

    :cond_0
    move p1, v0

    :goto_0
    check-cast p2, Lcom/google/android/gms/internal/ads/zznp;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzI:Lcom/google/android/gms/internal/ads/zznp;

    if-nez p2, :cond_1

    move v0, v1

    :cond_1
    if-eq p1, v0, :cond_a

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzbf()V

    return-void

    :pswitch_1
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzy:Landroid/view/Surface;

    const/4 v1, 0x0

    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/ads/zzadu;->zzbw(Ljava/lang/Object;)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p2, Lcom/google/android/gms/internal/ads/zzadu;

    invoke-virtual {p2, v0, p1}, Lcom/google/android/gms/internal/ads/zzadu;->zzx(ILjava/lang/Object;)V

    return-void

    :pswitch_2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzP:I

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaK()Lcom/google/android/gms/internal/ads/zzvu;

    move-result-object p1

    if-eqz p1, :cond_a

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x23

    if-lt p2, v0, :cond_a

    new-instance p2, Landroid/os/Bundle;

    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    iget v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzP:I

    neg-int v0, v0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    const-string v1, "importance"

    invoke-virtual {p2, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    invoke-interface {p1, p2}, Lcom/google/android/gms/internal/ads/zzvu;->zzp(Landroid/os/Bundle;)V

    return-void

    :cond_2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p2, Lcom/google/android/gms/internal/ads/zzez;

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzez;->zza()I

    move-result p1

    if-eqz p1, :cond_a

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzez;->zzb()I

    move-result p1

    if-eqz p1, :cond_a

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzA:Lcom/google/android/gms/internal/ads/zzez;

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz p1, :cond_a

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzy:Landroid/view/Surface;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {p1, v0, p2}, Lcom/google/android/gms/internal/ads/zzafk;->zzp(Landroid/view/Surface;Lcom/google/android/gms/internal/ads/zzez;)V

    return-void

    :cond_3
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p2, Ljava/util/List;

    sget-object p1, Lcom/google/android/gms/internal/ads/zzbr;->zza:Lcom/google/android/gms/internal/ads/zzgzb;

    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz p1, :cond_a

    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/zzafk;->zze()Z

    move-result p2

    if-eqz p2, :cond_a

    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/zzafk;->zzf()V

    return-void

    :cond_4
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzx:Ljava/util/List;

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz p1, :cond_a

    invoke-interface {p1, p2}, Lcom/google/android/gms/internal/ads/zzafk;->zzn(Ljava/util/List;)V

    return-void

    :cond_5
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzD:I

    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz p2, :cond_6

    invoke-interface {p2, p1}, Lcom/google/android/gms/internal/ads/zzafk;->zzr(I)V

    return-void

    :cond_6
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzi:Lcom/google/android/gms/internal/ads/zzaek;

    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/ads/zzaek;->zzo(I)V

    return-void

    :cond_7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzC:I

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaK()Lcom/google/android/gms/internal/ads/zzvu;

    move-result-object p2

    if-eqz p2, :cond_a

    invoke-interface {p2, p1}, Lcom/google/android/gms/internal/ads/zzvu;->zzq(I)V

    return-void

    :cond_8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iget p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzQ:I

    if-eq p2, p1, :cond_a

    iput p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzQ:I

    return-void

    :cond_9
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p2, Lcom/google/android/gms/internal/ads/zzaeh;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzR:Lcom/google/android/gms/internal/ads/zzaeh;

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz p1, :cond_a

    invoke-interface {p1, p2}, Lcom/google/android/gms/internal/ads/zzafk;->zzl(Lcom/google/android/gms/internal/ads/zzaeh;)V

    :cond_a
    return-void

    :cond_b
    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/ads/zzadu;->zzbw(Ljava/lang/Object;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x10
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final zzy(ZZ)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/internal/ads/zzjr;
        }
    .end annotation

    invoke-super {p0, p1, p2}, Lcom/google/android/gms/internal/ads/zzwf;->zzy(ZZ)V

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzje;->zzK()Lcom/google/android/gms/internal/ads/zznl;

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzg:Lcom/google/android/gms/internal/ads/zzafe;

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzwf;->zza:Lcom/google/android/gms/internal/ads/zzji;

    invoke-virtual {p1, v0}, Lcom/google/android/gms/internal/ads/zzafe;->zza(Lcom/google/android/gms/internal/ads/zzji;)V

    iget-boolean p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzv:Z

    const/4 v0, 0x1

    if-nez p1, :cond_1

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzx:Ljava/util/List;

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-nez p1, :cond_0

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zze:Landroid/content/Context;

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzi:Lcom/google/android/gms/internal/ads/zzaek;

    new-instance v2, Lcom/google/android/gms/internal/ads/zzady;

    invoke-direct {v2, p1, v1}, Lcom/google/android/gms/internal/ads/zzady;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/ads/zzaek;)V

    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/ads/zzady;->zza(Z)Lcom/google/android/gms/internal/ads/zzady;

    iget-wide v3, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzm:J

    neg-long v3, v3

    invoke-virtual {v2, v3, v4}, Lcom/google/android/gms/internal/ads/zzady;->zzc(J)Lcom/google/android/gms/internal/ads/zzady;

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzje;->zzM()Lcom/google/android/gms/internal/ads/zzdp;

    move-result-object p1

    invoke-virtual {v2, p1}, Lcom/google/android/gms/internal/ads/zzady;->zzb(Lcom/google/android/gms/internal/ads/zzdp;)Lcom/google/android/gms/internal/ads/zzady;

    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/zzady;->zzd()Lcom/google/android/gms/internal/ads/zzaeg;

    move-result-object p1

    invoke-virtual {p1, v0}, Lcom/google/android/gms/internal/ads/zzaeg;->zza(I)V

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Lcom/google/android/gms/internal/ads/zzaeg;->zzb(I)Lcom/google/android/gms/internal/ads/zzafk;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    :cond_0
    iput-boolean v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzv:Z

    :cond_1
    xor-int/lit8 p1, p2, 0x1

    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    if-eqz p2, :cond_5

    new-instance v0, Lcom/google/android/gms/internal/ads/zzado;

    invoke-direct {v0, p0}, Lcom/google/android/gms/internal/ads/zzado;-><init>(Lcom/google/android/gms/internal/ads/zzadu;)V

    invoke-static {}, Lcom/google/android/gms/internal/ads/zzhey;->zza()Ljava/util/concurrent/Executor;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Lcom/google/android/gms/internal/ads/zzafk;->zzc(Lcom/google/android/gms/internal/ads/zzafh;Ljava/util/concurrent/Executor;)V

    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzR:Lcom/google/android/gms/internal/ads/zzaeh;

    if-eqz p2, :cond_2

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    invoke-interface {v0, p2}, Lcom/google/android/gms/internal/ads/zzafk;->zzl(Lcom/google/android/gms/internal/ads/zzaeh;)V

    :cond_2
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzy:Landroid/view/Surface;

    if-eqz p2, :cond_3

    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzA:Lcom/google/android/gms/internal/ads/zzez;

    sget-object v0, Lcom/google/android/gms/internal/ads/zzez;->zza:Lcom/google/android/gms/internal/ads/zzez;

    invoke-virtual {p2, v0}, Lcom/google/android/gms/internal/ads/zzez;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_3

    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzy:Landroid/view/Surface;

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzA:Lcom/google/android/gms/internal/ads/zzez;

    invoke-interface {p2, v0, v1}, Lcom/google/android/gms/internal/ads/zzafk;->zzp(Landroid/view/Surface;Lcom/google/android/gms/internal/ads/zzez;)V

    :cond_3
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    iget v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzD:I

    invoke-interface {p2, v0}, Lcom/google/android/gms/internal/ads/zzafk;->zzr(I)V

    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzbd()F

    move-result v0

    invoke-interface {p2, v0}, Lcom/google/android/gms/internal/ads/zzafk;->zzm(F)V

    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzx:Ljava/util/List;

    if-eqz p2, :cond_4

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzu:Lcom/google/android/gms/internal/ads/zzafk;

    invoke-interface {v0, p2}, Lcom/google/android/gms/internal/ads/zzafk;->zzn(Ljava/util/List;)V

    :cond_4
    iput p1, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzw:I

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzwf;->zzaF()V

    return-void

    :cond_5
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/zzadu;->zzi:Lcom/google/android/gms/internal/ads/zzaek;

    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/zzje;->zzM()Lcom/google/android/gms/internal/ads/zzdp;

    move-result-object v0

    invoke-virtual {p2, v0}, Lcom/google/android/gms/internal/ads/zzaek;->zzh(Lcom/google/android/gms/internal/ads/zzdp;)V

    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/ads/zzaek;->zzb(I)V

    return-void
.end method

.method public final zzz([Lcom/google/android/gms/internal/ads/zzv;JJLcom/google/android/gms/internal/ads/zzxt;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/internal/ads/zzjr;
        }
    .end annotation

    invoke-super/range {p0 .. p6}, Lcom/google/android/gms/internal/ads/zzwf;->zzz([Lcom/google/android/gms/internal/ads/zzv;JJLcom/google/android/gms/internal/ads/zzxt;)V

    move-object p1, p0

    iget-object p2, p1, Lcom/google/android/gms/internal/ads/zzadu;->zzn:Lcom/google/android/gms/internal/ads/zzael;

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/zzael;->zzd()V

    :cond_0
    return-void
.end method
