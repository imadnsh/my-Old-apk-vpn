.class public final LeY0;
.super LUX0;
.source "SourceFile"


# static fields
.field public static final k1:[I

.field public static l1:Z

.field public static m1:Z


# instance fields
.field public final E0:Landroid/content/Context;

.field public final F0:Z

.field public final G0:LhJ1;

.field public final H0:I

.field public final I0:Z

.field public final J0:LVm2;

.field public final K0:LBU;

.field public L0:LcY0;

.field public M0:Z

.field public N0:Z

.field public O0:LCC;

.field public P0:Z

.field public Q0:Ljava/util/List;

.field public R0:Landroid/view/Surface;

.field public S0:Llo1;

.field public T0:Landroidx/media3/common/util/Size;

.field public U0:Z

.field public V0:I

.field public W0:J

.field public X0:I

.field public Y0:I

.field public Z0:I

.field public a1:J

.field public b1:I

.field public c1:J

.field public d1:Landroidx/media3/common/VideoSize;

.field public e1:Landroidx/media3/common/VideoSize;

.field public f1:I

.field public g1:Z

.field public h1:I

.field public i1:LdY0;

.field public j1:LUm2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x9

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, LeY0;->k1:[I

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

.method public constructor <init>(Landroid/content/Context;LIX0;Landroid/os/Handler;Len2;)V
    .locals 2

    const/4 v0, 0x2

    const/high16 v1, 0x41f00000    # 30.0f

    invoke-direct {p0, v0, p2, v1}, LUX0;-><init>(ILIX0;F)V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, LeY0;->E0:Landroid/content/Context;

    const/16 p2, 0x32

    iput p2, p0, LeY0;->H0:I

    new-instance p2, LhJ1;

    invoke-direct {p2, p3, p4}, LhJ1;-><init>(Landroid/os/Handler;Len2;)V

    iput-object p2, p0, LeY0;->G0:LhJ1;

    const/4 p2, 0x1

    iput-boolean p2, p0, LeY0;->F0:Z

    new-instance p3, LVm2;

    invoke-direct {p3, p1, p0}, LVm2;-><init>(Landroid/content/Context;LeY0;)V

    iput-object p3, p0, LeY0;->J0:LVm2;

    new-instance p1, LBU;

    invoke-direct {p1}, LBU;-><init>()V

    iput-object p1, p0, LeY0;->K0:LBU;

    const-string p1, "NVIDIA"

    sget-object p3, Landroidx/media3/common/util/Util;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    iput-boolean p1, p0, LeY0;->I0:Z

    sget-object p1, Landroidx/media3/common/util/Size;->UNKNOWN:Landroidx/media3/common/util/Size;

    iput-object p1, p0, LeY0;->T0:Landroidx/media3/common/util/Size;

    iput p2, p0, LeY0;->V0:I

    sget-object p1, Landroidx/media3/common/VideoSize;->UNKNOWN:Landroidx/media3/common/VideoSize;

    iput-object p1, p0, LeY0;->d1:Landroidx/media3/common/VideoSize;

    const/4 p1, 0x0

    iput p1, p0, LeY0;->h1:I

    const/4 p1, 0x0

    iput-object p1, p0, LeY0;->e1:Landroidx/media3/common/VideoSize;

    const/16 p1, -0x3e8

    iput p1, p0, LeY0;->f1:I

    return-void
.end method

.method public static u0(Ljava/lang/String;)Z
    .locals 17

    const-string v0, "OMX.google"

    move-object/from16 v1, p0

    invoke-virtual {v1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    :cond_0
    const-class v2, LeY0;

    monitor-enter v2

    :try_start_0
    sget-boolean v0, LeY0;->l1:Z

    if-nez v0, :cond_a2

    sget v0, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v3, 0x1c

    const/4 v4, 0x7

    const/4 v5, 0x6

    const/4 v6, 0x5

    const/4 v7, 0x4

    const/4 v8, 0x3

    const/4 v9, 0x2

    const/4 v10, -0x1

    const/4 v11, 0x1

    if-gt v0, v3, :cond_a

    sget-object v12, Landroidx/media3/common/util/Util;->DEVICE:Ljava/lang/String;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v12}, Ljava/lang/String;->hashCode()I

    move-result v13

    sparse-switch v13, :sswitch_data_0

    :goto_0
    move v12, v10

    goto/16 :goto_1

    :sswitch_0
    const-string v13, "machuca"

    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_1

    goto :goto_0

    :cond_1
    move v12, v4

    goto :goto_1

    :sswitch_1
    const-string v13, "once"

    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_2

    goto :goto_0

    :cond_2
    move v12, v5

    goto :goto_1

    :sswitch_2
    const-string v13, "magnolia"

    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_3

    goto :goto_0

    :cond_3
    move v12, v6

    goto :goto_1

    :sswitch_3
    const-string v13, "aquaman"

    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_4

    goto :goto_0

    :cond_4
    move v12, v7

    goto :goto_1

    :sswitch_4
    const-string v13, "oneday"

    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_5

    goto :goto_0

    :cond_5
    move v12, v8

    goto :goto_1

    :sswitch_5
    const-string v13, "dangalUHD"

    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_6

    goto :goto_0

    :cond_6
    move v12, v9

    goto :goto_1

    :sswitch_6
    const-string v13, "dangalFHD"

    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_7

    goto :goto_0

    :cond_7
    move v12, v11

    goto :goto_1

    :sswitch_7
    const-string v13, "dangal"

    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_8

    goto :goto_0

    :cond_8
    move v12, v1

    :goto_1
    packed-switch v12, :pswitch_data_0

    goto :goto_3

    :cond_9
    :goto_2
    :pswitch_0
    move v1, v11

    goto/16 :goto_8

    :cond_a
    :goto_3
    const/16 v12, 0x1b

    if-gt v0, v12, :cond_b

    :try_start_1
    const-string v13, "HWEML"

    sget-object v14, Landroidx/media3/common/util/Util;->DEVICE:Ljava/lang/String;

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_b

    goto :goto_2

    :cond_b
    sget-object v13, Landroidx/media3/common/util/Util;->MODEL:Ljava/lang/String;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v13}, Ljava/lang/String;->hashCode()I

    move-result v14

    const/16 v15, 0x8

    sparse-switch v14, :sswitch_data_1

    :goto_4
    move v14, v10

    goto/16 :goto_5

    :sswitch_8
    const-string v14, "AFTEUFF014"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_c

    goto :goto_4

    :cond_c
    move v14, v15

    goto/16 :goto_5

    :sswitch_9
    const-string v14, "AFTSO001"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_d

    goto :goto_4

    :cond_d
    move v14, v4

    goto :goto_5

    :sswitch_a
    const-string v14, "AFTEU014"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_e

    goto :goto_4

    :cond_e
    move v14, v5

    goto :goto_5

    :sswitch_b
    const-string v14, "AFTEU011"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_f

    goto :goto_4

    :cond_f
    move v14, v6

    goto :goto_5

    :sswitch_c
    const-string v14, "AFTR"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_10

    goto :goto_4

    :cond_10
    move v14, v7

    goto :goto_5

    :sswitch_d
    const-string v14, "AFTN"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_11

    goto :goto_4

    :cond_11
    move v14, v8

    goto :goto_5

    :sswitch_e
    const-string v14, "AFTA"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_12

    goto :goto_4

    :cond_12
    move v14, v9

    goto :goto_5

    :sswitch_f
    const-string v14, "AFTKMST12"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_13

    goto :goto_4

    :cond_13
    move v14, v11

    goto :goto_5

    :sswitch_10
    const-string v14, "AFTJMST12"

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_14

    goto :goto_4

    :cond_14
    move v14, v1

    :goto_5
    packed-switch v14, :pswitch_data_1

    const/16 v14, 0x1a

    if-gt v0, v14, :cond_a1

    :try_start_2
    sget-object v0, Landroidx/media3/common/util/Util;->DEVICE:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v16

    sparse-switch v16, :sswitch_data_2

    :goto_6
    move v3, v10

    goto/16 :goto_7

    :sswitch_11
    const-string v3, "HWWAS-H"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    goto :goto_6

    :cond_15
    const/16 v3, 0x8b

    goto/16 :goto_7

    :sswitch_12
    const-string v3, "HWVNS-H"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_16

    goto :goto_6

    :cond_16
    const/16 v3, 0x8a

    goto/16 :goto_7

    :sswitch_13
    const-string v3, "ELUGA_Prim"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_17

    goto :goto_6

    :cond_17
    const/16 v3, 0x89

    goto/16 :goto_7

    :sswitch_14
    const-string v3, "ELUGA_Note"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_18

    goto :goto_6

    :cond_18
    const/16 v3, 0x88

    goto/16 :goto_7

    :sswitch_15
    const-string v3, "ASUS_X00AD_2"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_19

    goto :goto_6

    :cond_19
    const/16 v3, 0x87

    goto/16 :goto_7

    :sswitch_16
    const-string v3, "HWCAM-H"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1a

    goto :goto_6

    :cond_1a
    const/16 v3, 0x86

    goto/16 :goto_7

    :sswitch_17
    const-string v3, "HWBLN-H"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1b

    goto :goto_6

    :cond_1b
    const/16 v3, 0x85

    goto/16 :goto_7

    :sswitch_18
    const-string v3, "DM-01K"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1c

    goto :goto_6

    :cond_1c
    const/16 v3, 0x84

    goto/16 :goto_7

    :sswitch_19
    const-string v3, "BRAVIA_ATV3_4K"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1d

    goto :goto_6

    :cond_1d
    const/16 v3, 0x83

    goto/16 :goto_7

    :sswitch_1a
    const-string v3, "Infinix-X572"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1e

    goto/16 :goto_6

    :cond_1e
    const/16 v3, 0x82

    goto/16 :goto_7

    :sswitch_1b
    const-string v3, "PB2-670M"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1f

    goto/16 :goto_6

    :cond_1f
    const/16 v3, 0x81

    goto/16 :goto_7

    :sswitch_1c
    const-string v3, "santoni"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_20

    goto/16 :goto_6

    :cond_20
    const/16 v3, 0x80

    goto/16 :goto_7

    :sswitch_1d
    const-string v3, "iball8735_9806"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_21

    goto/16 :goto_6

    :cond_21
    const/16 v3, 0x7f

    goto/16 :goto_7

    :sswitch_1e
    const-string v3, "CPH1715"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_22

    goto/16 :goto_6

    :cond_22
    const/16 v3, 0x7e

    goto/16 :goto_7

    :sswitch_1f
    const-string v3, "CPH1609"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_23

    goto/16 :goto_6

    :cond_23
    const/16 v3, 0x7d

    goto/16 :goto_7

    :sswitch_20
    const-string v3, "woods_f"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_24

    goto/16 :goto_6

    :cond_24
    const/16 v3, 0x7c

    goto/16 :goto_7

    :sswitch_21
    const-string v3, "htc_e56ml_dtul"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_25

    goto/16 :goto_6

    :cond_25
    const/16 v3, 0x7b

    goto/16 :goto_7

    :sswitch_22
    const-string v3, "EverStar_S"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_26

    goto/16 :goto_6

    :cond_26
    const/16 v3, 0x7a

    goto/16 :goto_7

    :sswitch_23
    const-string v3, "hwALE-H"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_27

    goto/16 :goto_6

    :cond_27
    const/16 v3, 0x79

    goto/16 :goto_7

    :sswitch_24
    const-string v3, "itel_S41"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_28

    goto/16 :goto_6

    :cond_28
    const/16 v3, 0x78

    goto/16 :goto_7

    :sswitch_25
    const-string v3, "LS-5017"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_29

    goto/16 :goto_6

    :cond_29
    const/16 v3, 0x77

    goto/16 :goto_7

    :sswitch_26
    const-string v3, "panell_d"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2a

    goto/16 :goto_6

    :cond_2a
    const/16 v3, 0x76

    goto/16 :goto_7

    :sswitch_27
    const-string v3, "j2xlteins"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2b

    goto/16 :goto_6

    :cond_2b
    const/16 v3, 0x75

    goto/16 :goto_7

    :sswitch_28
    const-string v3, "A7000plus"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2c

    goto/16 :goto_6

    :cond_2c
    const/16 v3, 0x74

    goto/16 :goto_7

    :sswitch_29
    const-string v3, "manning"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2d

    goto/16 :goto_6

    :cond_2d
    const/16 v3, 0x73

    goto/16 :goto_7

    :sswitch_2a
    const-string v3, "GIONEE_WBL7519"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2e

    goto/16 :goto_6

    :cond_2e
    const/16 v3, 0x72

    goto/16 :goto_7

    :sswitch_2b
    const-string v3, "GIONEE_WBL7365"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2f

    goto/16 :goto_6

    :cond_2f
    const/16 v3, 0x71

    goto/16 :goto_7

    :sswitch_2c
    const-string v3, "GIONEE_WBL5708"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_30

    goto/16 :goto_6

    :cond_30
    const/16 v3, 0x70

    goto/16 :goto_7

    :sswitch_2d
    const-string v3, "QM16XE_U"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_31

    goto/16 :goto_6

    :cond_31
    const/16 v3, 0x6f

    goto/16 :goto_7

    :sswitch_2e
    const-string v3, "Pixi5-10_4G"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_32

    goto/16 :goto_6

    :cond_32
    const/16 v3, 0x6e

    goto/16 :goto_7

    :sswitch_2f
    const-string v3, "TB3-850M"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_33

    goto/16 :goto_6

    :cond_33
    const/16 v3, 0x6d

    goto/16 :goto_7

    :sswitch_30
    const-string v3, "TB3-850F"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_34

    goto/16 :goto_6

    :cond_34
    const/16 v3, 0x6c

    goto/16 :goto_7

    :sswitch_31
    const-string v3, "TB3-730X"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_35

    goto/16 :goto_6

    :cond_35
    const/16 v3, 0x6b

    goto/16 :goto_7

    :sswitch_32
    const-string v3, "TB3-730F"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_36

    goto/16 :goto_6

    :cond_36
    const/16 v3, 0x6a

    goto/16 :goto_7

    :sswitch_33
    const-string v3, "A7020a48"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_37

    goto/16 :goto_6

    :cond_37
    const/16 v3, 0x69

    goto/16 :goto_7

    :sswitch_34
    const-string v3, "A7010a48"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_38

    goto/16 :goto_6

    :cond_38
    const/16 v3, 0x68

    goto/16 :goto_7

    :sswitch_35
    const-string v3, "griffin"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_39

    goto/16 :goto_6

    :cond_39
    const/16 v3, 0x67

    goto/16 :goto_7

    :sswitch_36
    const-string v3, "marino_f"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3a

    goto/16 :goto_6

    :cond_3a
    const/16 v3, 0x66

    goto/16 :goto_7

    :sswitch_37
    const-string v3, "CPY83_I00"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3b

    goto/16 :goto_6

    :cond_3b
    const/16 v3, 0x65

    goto/16 :goto_7

    :sswitch_38
    const-string v3, "A2016a40"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3c

    goto/16 :goto_6

    :cond_3c
    const/16 v3, 0x64

    goto/16 :goto_7

    :sswitch_39
    const-string v3, "le_x6"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3d

    goto/16 :goto_6

    :cond_3d
    const/16 v3, 0x63

    goto/16 :goto_7

    :sswitch_3a
    const-string v3, "l5460"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3e

    goto/16 :goto_6

    :cond_3e
    const/16 v3, 0x62

    goto/16 :goto_7

    :sswitch_3b
    const-string v3, "i9031"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3f

    goto/16 :goto_6

    :cond_3f
    const/16 v3, 0x61

    goto/16 :goto_7

    :sswitch_3c
    const-string v3, "X3_HK"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_40

    goto/16 :goto_6

    :cond_40
    const/16 v3, 0x60

    goto/16 :goto_7

    :sswitch_3d
    const-string v3, "V23GB"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_41

    goto/16 :goto_6

    :cond_41
    const/16 v3, 0x5f

    goto/16 :goto_7

    :sswitch_3e
    const-string v3, "Q4310"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_42

    goto/16 :goto_6

    :cond_42
    const/16 v3, 0x5e

    goto/16 :goto_7

    :sswitch_3f
    const-string v3, "Q4260"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_43

    goto/16 :goto_6

    :cond_43
    const/16 v3, 0x5d

    goto/16 :goto_7

    :sswitch_40
    const-string v3, "PRO7S"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_44

    goto/16 :goto_6

    :cond_44
    const/16 v3, 0x5c

    goto/16 :goto_7

    :sswitch_41
    const-string v3, "F3311"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_45

    goto/16 :goto_6

    :cond_45
    const/16 v3, 0x5b

    goto/16 :goto_7

    :sswitch_42
    const-string v3, "F3215"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_46

    goto/16 :goto_6

    :cond_46
    const/16 v3, 0x5a

    goto/16 :goto_7

    :sswitch_43
    const-string v3, "F3213"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_47

    goto/16 :goto_6

    :cond_47
    const/16 v3, 0x59

    goto/16 :goto_7

    :sswitch_44
    const-string v3, "F3211"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_48

    goto/16 :goto_6

    :cond_48
    const/16 v3, 0x58

    goto/16 :goto_7

    :sswitch_45
    const-string v3, "F3116"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_49

    goto/16 :goto_6

    :cond_49
    const/16 v3, 0x57

    goto/16 :goto_7

    :sswitch_46
    const-string v3, "F3113"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4a

    goto/16 :goto_6

    :cond_4a
    const/16 v3, 0x56

    goto/16 :goto_7

    :sswitch_47
    const-string v3, "F3111"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4b

    goto/16 :goto_6

    :cond_4b
    const/16 v3, 0x55

    goto/16 :goto_7

    :sswitch_48
    const-string v3, "E5643"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4c

    goto/16 :goto_6

    :cond_4c
    const/16 v3, 0x54

    goto/16 :goto_7

    :sswitch_49
    const-string v3, "A1601"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4d

    goto/16 :goto_6

    :cond_4d
    const/16 v3, 0x53

    goto/16 :goto_7

    :sswitch_4a
    const-string v3, "Aura_Note_2"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4e

    goto/16 :goto_6

    :cond_4e
    const/16 v3, 0x52

    goto/16 :goto_7

    :sswitch_4b
    const-string v3, "602LV"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4f

    goto/16 :goto_6

    :cond_4f
    const/16 v3, 0x51

    goto/16 :goto_7

    :sswitch_4c
    const-string v3, "601LV"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_50

    goto/16 :goto_6

    :cond_50
    const/16 v3, 0x50

    goto/16 :goto_7

    :sswitch_4d
    const-string v3, "MEIZU_M5"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_51

    goto/16 :goto_6

    :cond_51
    const/16 v3, 0x4f

    goto/16 :goto_7

    :sswitch_4e
    const-string v3, "p212"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_52

    goto/16 :goto_6

    :cond_52
    const/16 v3, 0x4e

    goto/16 :goto_7

    :sswitch_4f
    const-string v3, "mido"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_53

    goto/16 :goto_6

    :cond_53
    const/16 v3, 0x4d

    goto/16 :goto_7

    :sswitch_50
    const-string v3, "kate"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_54

    goto/16 :goto_6

    :cond_54
    const/16 v3, 0x4c

    goto/16 :goto_7

    :sswitch_51
    const-string v3, "fugu"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_55

    goto/16 :goto_6

    :cond_55
    const/16 v3, 0x4b

    goto/16 :goto_7

    :sswitch_52
    const-string v3, "XE2X"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_56

    goto/16 :goto_6

    :cond_56
    const/16 v3, 0x4a

    goto/16 :goto_7

    :sswitch_53
    const-string v3, "Q427"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_57

    goto/16 :goto_6

    :cond_57
    const/16 v3, 0x49

    goto/16 :goto_7

    :sswitch_54
    const-string v3, "Q350"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_58

    goto/16 :goto_6

    :cond_58
    const/16 v3, 0x48

    goto/16 :goto_7

    :sswitch_55
    const-string v3, "P681"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_59

    goto/16 :goto_6

    :cond_59
    const/16 v3, 0x47

    goto/16 :goto_7

    :sswitch_56
    const-string v3, "F04J"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5a

    goto/16 :goto_6

    :cond_5a
    const/16 v3, 0x46

    goto/16 :goto_7

    :sswitch_57
    const-string v3, "F04H"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5b

    goto/16 :goto_6

    :cond_5b
    const/16 v3, 0x45

    goto/16 :goto_7

    :sswitch_58
    const-string v3, "F03H"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5c

    goto/16 :goto_6

    :cond_5c
    const/16 v3, 0x44

    goto/16 :goto_7

    :sswitch_59
    const-string v3, "F02H"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5d

    goto/16 :goto_6

    :cond_5d
    const/16 v3, 0x43

    goto/16 :goto_7

    :sswitch_5a
    const-string v3, "F01J"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5e

    goto/16 :goto_6

    :cond_5e
    const/16 v3, 0x42

    goto/16 :goto_7

    :sswitch_5b
    const-string v3, "F01H"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5f

    goto/16 :goto_6

    :cond_5f
    const/16 v3, 0x41

    goto/16 :goto_7

    :sswitch_5c
    const-string v3, "1714"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_60

    goto/16 :goto_6

    :cond_60
    const/16 v3, 0x40

    goto/16 :goto_7

    :sswitch_5d
    const-string v3, "1713"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_61

    goto/16 :goto_6

    :cond_61
    const/16 v3, 0x3f

    goto/16 :goto_7

    :sswitch_5e
    const-string v3, "1601"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_62

    goto/16 :goto_6

    :cond_62
    const/16 v3, 0x3e

    goto/16 :goto_7

    :sswitch_5f
    const-string v3, "flo"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_63

    goto/16 :goto_6

    :cond_63
    const/16 v3, 0x3d

    goto/16 :goto_7

    :sswitch_60
    const-string v3, "deb"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_64

    goto/16 :goto_6

    :cond_64
    const/16 v3, 0x3c

    goto/16 :goto_7

    :sswitch_61
    const-string v3, "cv3"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_65

    goto/16 :goto_6

    :cond_65
    const/16 v3, 0x3b

    goto/16 :goto_7

    :sswitch_62
    const-string v3, "cv1"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_66

    goto/16 :goto_6

    :cond_66
    const/16 v3, 0x3a

    goto/16 :goto_7

    :sswitch_63
    const-string v3, "Z80"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_67

    goto/16 :goto_6

    :cond_67
    const/16 v3, 0x39

    goto/16 :goto_7

    :sswitch_64
    const-string v3, "QX1"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_68

    goto/16 :goto_6

    :cond_68
    const/16 v3, 0x38

    goto/16 :goto_7

    :sswitch_65
    const-string v3, "PLE"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_69

    goto/16 :goto_6

    :cond_69
    const/16 v3, 0x37

    goto/16 :goto_7

    :sswitch_66
    const-string v3, "P85"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6a

    goto/16 :goto_6

    :cond_6a
    const/16 v3, 0x36

    goto/16 :goto_7

    :sswitch_67
    const-string v3, "MX6"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6b

    goto/16 :goto_6

    :cond_6b
    const/16 v3, 0x35

    goto/16 :goto_7

    :sswitch_68
    const-string v3, "M5c"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6c

    goto/16 :goto_6

    :cond_6c
    const/16 v3, 0x34

    goto/16 :goto_7

    :sswitch_69
    const-string v3, "M04"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6d

    goto/16 :goto_6

    :cond_6d
    const/16 v3, 0x33

    goto/16 :goto_7

    :sswitch_6a
    const-string v3, "JGZ"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6e

    goto/16 :goto_6

    :cond_6e
    const/16 v3, 0x32

    goto/16 :goto_7

    :sswitch_6b
    const-string v3, "mh"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6f

    goto/16 :goto_6

    :cond_6f
    const/16 v3, 0x31

    goto/16 :goto_7

    :sswitch_6c
    const-string v3, "b5"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_70

    goto/16 :goto_6

    :cond_70
    const/16 v3, 0x30

    goto/16 :goto_7

    :sswitch_6d
    const-string v3, "V5"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_71

    goto/16 :goto_6

    :cond_71
    const/16 v3, 0x2f

    goto/16 :goto_7

    :sswitch_6e
    const-string v3, "V1"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_72

    goto/16 :goto_6

    :cond_72
    const/16 v3, 0x2e

    goto/16 :goto_7

    :sswitch_6f
    const-string v3, "Q5"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_73

    goto/16 :goto_6

    :cond_73
    const/16 v3, 0x2d

    goto/16 :goto_7

    :sswitch_70
    const-string v3, "C1"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_74

    goto/16 :goto_6

    :cond_74
    const/16 v3, 0x2c

    goto/16 :goto_7

    :sswitch_71
    const-string v3, "woods_fn"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_75

    goto/16 :goto_6

    :cond_75
    const/16 v3, 0x2b

    goto/16 :goto_7

    :sswitch_72
    const-string v3, "ELUGA_A3_Pro"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_76

    goto/16 :goto_6

    :cond_76
    const/16 v3, 0x2a

    goto/16 :goto_7

    :sswitch_73
    const-string v3, "Z12_PRO"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_77

    goto/16 :goto_6

    :cond_77
    const/16 v3, 0x29

    goto/16 :goto_7

    :sswitch_74
    const-string v3, "BLACK-1X"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_78

    goto/16 :goto_6

    :cond_78
    const/16 v3, 0x28

    goto/16 :goto_7

    :sswitch_75
    const-string v3, "taido_row"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_79

    goto/16 :goto_6

    :cond_79
    const/16 v3, 0x27

    goto/16 :goto_7

    :sswitch_76
    const-string v3, "Pixi4-7_3G"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7a

    goto/16 :goto_6

    :cond_7a
    const/16 v3, 0x26

    goto/16 :goto_7

    :sswitch_77
    const-string v3, "GIONEE_GBL7360"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7b

    goto/16 :goto_6

    :cond_7b
    const/16 v3, 0x25

    goto/16 :goto_7

    :sswitch_78
    const-string v3, "GiONEE_CBL7513"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7c

    goto/16 :goto_6

    :cond_7c
    const/16 v3, 0x24

    goto/16 :goto_7

    :sswitch_79
    const-string v3, "OnePlus5T"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7d

    goto/16 :goto_6

    :cond_7d
    const/16 v3, 0x23

    goto/16 :goto_7

    :sswitch_7a
    const-string v3, "whyred"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7e

    goto/16 :goto_6

    :cond_7e
    const/16 v3, 0x22

    goto/16 :goto_7

    :sswitch_7b
    const-string v3, "watson"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7f

    goto/16 :goto_6

    :cond_7f
    const/16 v3, 0x21

    goto/16 :goto_7

    :sswitch_7c
    const-string v3, "SVP-DTV15"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_80

    goto/16 :goto_6

    :cond_80
    const/16 v3, 0x20

    goto/16 :goto_7

    :sswitch_7d
    const-string v3, "A7000-a"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_81

    goto/16 :goto_6

    :cond_81
    const/16 v3, 0x1f

    goto/16 :goto_7

    :sswitch_7e
    const-string v3, "nicklaus_f"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_82

    goto/16 :goto_6

    :cond_82
    const/16 v3, 0x1e

    goto/16 :goto_7

    :sswitch_7f
    const-string v3, "tcl_eu"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_83

    goto/16 :goto_6

    :cond_83
    const/16 v3, 0x1d

    goto/16 :goto_7

    :sswitch_80
    const-string v4, "ELUGA_Ray_X"

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a0

    goto/16 :goto_6

    :sswitch_81
    const-string v3, "s905x018"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_84

    goto/16 :goto_6

    :cond_84
    move v3, v12

    goto/16 :goto_7

    :sswitch_82
    const-string v3, "A10-70L"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_85

    goto/16 :goto_6

    :cond_85
    move v3, v14

    goto/16 :goto_7

    :sswitch_83
    const-string v3, "A10-70F"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_86

    goto/16 :goto_6

    :cond_86
    const/16 v3, 0x19

    goto/16 :goto_7

    :sswitch_84
    const-string v3, "namath"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_87

    goto/16 :goto_6

    :cond_87
    const/16 v3, 0x18

    goto/16 :goto_7

    :sswitch_85
    const-string v3, "Slate_Pro"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_88

    goto/16 :goto_6

    :cond_88
    const/16 v3, 0x17

    goto/16 :goto_7

    :sswitch_86
    const-string v3, "iris60"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_89

    goto/16 :goto_6

    :cond_89
    const/16 v3, 0x16

    goto/16 :goto_7

    :sswitch_87
    const-string v3, "BRAVIA_ATV2"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8a

    goto/16 :goto_6

    :cond_8a
    const/16 v3, 0x15

    goto/16 :goto_7

    :sswitch_88
    const-string v3, "GiONEE_GBL7319"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8b

    goto/16 :goto_6

    :cond_8b
    const/16 v3, 0x14

    goto/16 :goto_7

    :sswitch_89
    const-string v3, "panell_dt"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8c

    goto/16 :goto_6

    :cond_8c
    const/16 v3, 0x13

    goto/16 :goto_7

    :sswitch_8a
    const-string v3, "panell_ds"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8d

    goto/16 :goto_6

    :cond_8d
    const/16 v3, 0x12

    goto/16 :goto_7

    :sswitch_8b
    const-string v3, "panell_dl"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8e

    goto/16 :goto_6

    :cond_8e
    const/16 v3, 0x11

    goto/16 :goto_7

    :sswitch_8c
    const-string v3, "vernee_M5"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8f

    goto/16 :goto_6

    :cond_8f
    const/16 v3, 0x10

    goto/16 :goto_7

    :sswitch_8d
    const-string v3, "pacificrim"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_90

    goto/16 :goto_6

    :cond_90
    const/16 v3, 0xf

    goto/16 :goto_7

    :sswitch_8e
    const-string v3, "Phantom6"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_91

    goto/16 :goto_6

    :cond_91
    const/16 v3, 0xe

    goto/16 :goto_7

    :sswitch_8f
    const-string v3, "ComioS1"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_92

    goto/16 :goto_6

    :cond_92
    const/16 v3, 0xd

    goto/16 :goto_7

    :sswitch_90
    const-string v3, "XT1663"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_93

    goto/16 :goto_6

    :cond_93
    const/16 v3, 0xc

    goto/16 :goto_7

    :sswitch_91
    const-string v3, "RAIJIN"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_94

    goto/16 :goto_6

    :cond_94
    const/16 v3, 0xb

    goto/16 :goto_7

    :sswitch_92
    const-string v3, "AquaPowerM"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_95

    goto/16 :goto_6

    :cond_95
    const/16 v3, 0xa

    goto/16 :goto_7

    :sswitch_93
    const-string v3, "PGN611"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_96

    goto/16 :goto_6

    :cond_96
    const/16 v3, 0x9

    goto/16 :goto_7

    :sswitch_94
    const-string v3, "PGN610"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_97

    goto/16 :goto_6

    :cond_97
    move v3, v15

    goto/16 :goto_7

    :sswitch_95
    const-string v3, "PGN528"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_98

    goto/16 :goto_6

    :cond_98
    move v3, v4

    goto :goto_7

    :sswitch_96
    const-string v3, "NX573J"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_99

    goto/16 :goto_6

    :cond_99
    move v3, v5

    goto :goto_7

    :sswitch_97
    const-string v3, "NX541J"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9a

    goto/16 :goto_6

    :cond_9a
    move v3, v6

    goto :goto_7

    :sswitch_98
    const-string v3, "CP8676_I02"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9b

    goto/16 :goto_6

    :cond_9b
    move v3, v7

    goto :goto_7

    :sswitch_99
    const-string v3, "K50a40"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9c

    goto/16 :goto_6

    :cond_9c
    move v3, v8

    goto :goto_7

    :sswitch_9a
    const-string v3, "GIONEE_SWW1631"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9d

    goto/16 :goto_6

    :cond_9d
    move v3, v9

    goto :goto_7

    :sswitch_9b
    const-string v3, "GIONEE_SWW1627"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9e

    goto/16 :goto_6

    :cond_9e
    move v3, v11

    goto :goto_7

    :sswitch_9c
    const-string v3, "GIONEE_SWW1609"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9f

    goto/16 :goto_6

    :cond_9f
    move v3, v1

    :cond_a0
    :goto_7
    packed-switch v3, :pswitch_data_2

    const-string v0, "JSN-L21"

    invoke-virtual {v13, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    :cond_a1
    :goto_8
    :try_start_3
    sput-boolean v1, LeY0;->m1:Z

    sput-boolean v11, LeY0;->l1:Z

    goto :goto_9

    :catchall_0
    move-exception v0

    goto :goto_a

    :cond_a2
    :goto_9
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    sget-boolean v0, LeY0;->m1:Z

    return v0

    :goto_a
    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw v0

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

    :sswitch_data_2
    .sparse-switch
        -0x7fd6c3bd -> :sswitch_9c
        -0x7fd6c381 -> :sswitch_9b
        -0x7fd6c368 -> :sswitch_9a
        -0x7d026749 -> :sswitch_99
        -0x78929d6a -> :sswitch_98
        -0x75f50a1e -> :sswitch_97
        -0x75f4fe9d -> :sswitch_96
        -0x736f875c -> :sswitch_95
        -0x736f83c2 -> :sswitch_94
        -0x736f83c1 -> :sswitch_93
        -0x7327ce1c -> :sswitch_92
        -0x705c574b -> :sswitch_91
        -0x651ebb62 -> :sswitch_90
        -0x6423293b -> :sswitch_8f
        -0x604f5117 -> :sswitch_8e
        -0x5f691e13 -> :sswitch_8d
        -0x5ca40cc4 -> :sswitch_8c
        -0x58520ec1 -> :sswitch_8b
        -0x58520eba -> :sswitch_8a
        -0x58520eb9 -> :sswitch_89
        -0x4eaed329 -> :sswitch_88
        -0x4892fb4f -> :sswitch_87
        -0x465b3df3 -> :sswitch_86
        -0x43e6c939 -> :sswitch_85
        -0x3ec0fcc5 -> :sswitch_84
        -0x3b33cca0 -> :sswitch_83
        -0x3b33cc9a -> :sswitch_82
        -0x398ae3f6 -> :sswitch_81
        -0x391f0fb4 -> :sswitch_80
        -0x346837ae -> :sswitch_7f
        -0x323788e3 -> :sswitch_7e
        -0x30f57652 -> :sswitch_7d
        -0x2f88a116 -> :sswitch_7c
        -0x2f61ed98 -> :sswitch_7b
        -0x2efd0837 -> :sswitch_7a
        -0x2e9e9441 -> :sswitch_79
        -0x2247b8b1 -> :sswitch_78
        -0x1f0fa2b7 -> :sswitch_77
        -0x19af3b41 -> :sswitch_76
        -0x114fad3e -> :sswitch_75
        -0x10dae90b -> :sswitch_74
        -0x1084b7b7 -> :sswitch_73
        -0xa5988e9 -> :sswitch_72
        -0x35f9fbf -> :sswitch_71
        0x84e -> :sswitch_70
        0xa04 -> :sswitch_6f
        0xa9b -> :sswitch_6e
        0xa9f -> :sswitch_6d
        0xc13 -> :sswitch_6c
        0xd9b -> :sswitch_6b
        0x11ebd -> :sswitch_6a
        0x12711 -> :sswitch_69
        0x127db -> :sswitch_68
        0x12beb -> :sswitch_67
        0x1334d -> :sswitch_66
        0x135c9 -> :sswitch_65
        0x13aea -> :sswitch_64
        0x158d2 -> :sswitch_63
        0x1821e -> :sswitch_62
        0x18220 -> :sswitch_61
        0x18401 -> :sswitch_60
        0x18c69 -> :sswitch_5f
        0x1716e6 -> :sswitch_5e
        0x171ac8 -> :sswitch_5d
        0x171ac9 -> :sswitch_5c
        0x208c61 -> :sswitch_5b
        0x208c63 -> :sswitch_5a
        0x208c80 -> :sswitch_59
        0x208c9f -> :sswitch_58
        0x208cbe -> :sswitch_57
        0x208cc0 -> :sswitch_56
        0x252f5f -> :sswitch_55
        0x25981d -> :sswitch_54
        0x259b88 -> :sswitch_53
        0x290a13 -> :sswitch_52
        0x3021fd -> :sswitch_51
        0x321e47 -> :sswitch_50
        0x332327 -> :sswitch_4f
        0x33ab63 -> :sswitch_4e
        0x27691fb -> :sswitch_4d
        0x30f8881 -> :sswitch_4c
        0x30f8c42 -> :sswitch_4b
        0x349f581 -> :sswitch_4a
        0x3ab0ea7 -> :sswitch_49
        0x3e53ea5 -> :sswitch_48
        0x3f25a44 -> :sswitch_47
        0x3f25a46 -> :sswitch_46
        0x3f25a49 -> :sswitch_45
        0x3f25e05 -> :sswitch_44
        0x3f25e07 -> :sswitch_43
        0x3f25e09 -> :sswitch_42
        0x3f261c6 -> :sswitch_41
        0x48dce49 -> :sswitch_40
        0x48dd589 -> :sswitch_3f
        0x48dd8af -> :sswitch_3e
        0x4d36832 -> :sswitch_3d
        0x4f0b0e7 -> :sswitch_3c
        0x5e2479e -> :sswitch_3b
        0x60acc05 -> :sswitch_3a
        0x6214744 -> :sswitch_39
        0x9d91379 -> :sswitch_38
        0xadc0551 -> :sswitch_37
        0xea056b3 -> :sswitch_36
        0x1121dbc3 -> :sswitch_35
        0x1255818c -> :sswitch_34
        0x1263990d -> :sswitch_33
        0x12d90f3a -> :sswitch_32
        0x12d90f4c -> :sswitch_31
        0x12d98b1b -> :sswitch_30
        0x12d98b22 -> :sswitch_2f
        0x1844c711 -> :sswitch_2e
        0x1e3e8044 -> :sswitch_2d
        0x2f5336ed -> :sswitch_2c
        0x2f54115e -> :sswitch_2b
        0x2f541849 -> :sswitch_2a
        0x31cf010e -> :sswitch_29
        0x36ad82f4 -> :sswitch_28
        0x391a0b61 -> :sswitch_27
        0x3f3728cd -> :sswitch_26
        0x448ec687 -> :sswitch_25
        0x46260f63 -> :sswitch_24
        0x4c505106 -> :sswitch_23
        0x4de67084 -> :sswitch_22
        0x506ac5a9 -> :sswitch_21
        0x5abad9cd -> :sswitch_20
        0x64d2e6e9 -> :sswitch_1f
        0x64d2eac5 -> :sswitch_1e
        0x65e4085b -> :sswitch_1d
        0x6f373556 -> :sswitch_1c
        0x719f1dcb -> :sswitch_1b
        0x75d9a0f0 -> :sswitch_1a
        0x7796d144 -> :sswitch_19
        0x785bcb26 -> :sswitch_18
        0x78fc0e50 -> :sswitch_17
        0x790521fb -> :sswitch_16
        0x7933207f -> :sswitch_15
        0x7a05a409 -> :sswitch_14
        0x7a0696bd -> :sswitch_13
        0x7a16dfe7 -> :sswitch_12
        0x7a1f0e95 -> :sswitch_11
    .end sparse-switch

    :pswitch_data_2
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
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static v0(LNX0;Landroidx/media3/common/Format;)I
    .locals 10

    iget v0, p1, Landroidx/media3/common/Format;->width:I

    iget v1, p1, Landroidx/media3/common/Format;->height:I

    const/4 v2, -0x1

    if-eq v0, v2, :cond_c

    if-ne v1, v2, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-object v3, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    const-string v4, "video/dolby-vision"

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    const-string v5, "video/avc"

    const/4 v6, 0x1

    const-string v7, "video/hevc"

    const/4 v8, 0x2

    if-eqz v4, :cond_3

    invoke-static {p1}, LaY0;->d(Landroidx/media3/common/Format;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object p1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/16 v3, 0x200

    if-eq p1, v3, :cond_1

    if-eq p1, v6, :cond_1

    if-ne p1, v8, :cond_2

    :cond_1
    move-object v3, v5

    goto :goto_0

    :cond_2
    move-object v3, v7

    :cond_3
    :goto_0
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result p1

    const/4 v4, 0x4

    const/4 v9, 0x3

    sparse-switch p1, :sswitch_data_0

    :goto_1
    move v6, v2

    goto :goto_2

    :sswitch_0
    const-string p1, "video/x-vnd.on2.vp9"

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    goto :goto_1

    :cond_4
    const/4 v6, 0x6

    goto :goto_2

    :sswitch_1
    const-string p1, "video/x-vnd.on2.vp8"

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    goto :goto_1

    :cond_5
    const/4 v6, 0x5

    goto :goto_2

    :sswitch_2
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    goto :goto_1

    :cond_6
    move v6, v4

    goto :goto_2

    :sswitch_3
    const-string p1, "video/mp4v-es"

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    goto :goto_1

    :cond_7
    move v6, v9

    goto :goto_2

    :sswitch_4
    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    goto :goto_1

    :cond_8
    move v6, v8

    goto :goto_2

    :sswitch_5
    const-string p1, "video/av01"

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_a

    goto :goto_1

    :sswitch_6
    const-string p1, "video/3gpp"

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9

    goto :goto_1

    :cond_9
    const/4 v6, 0x0

    :cond_a
    :goto_2
    packed-switch v6, :pswitch_data_0

    goto :goto_3

    :pswitch_0
    mul-int/2addr v0, v1

    mul-int/2addr v0, v9

    div-int/lit8 v0, v0, 0x8

    return v0

    :pswitch_1
    sget-object p1, Landroidx/media3/common/util/Util;->MODEL:Ljava/lang/String;

    const-string v3, "BRAVIA 4K 2015"

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_c

    const-string v3, "Amazon"

    sget-object v5, Landroidx/media3/common/util/Util;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_b

    const-string v3, "KFSOWI"

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_c

    const-string v3, "AFTS"

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_b

    iget-boolean p0, p0, LNX0;->f:Z

    if-eqz p0, :cond_b

    goto :goto_3

    :cond_b
    const/16 p0, 0x10

    invoke-static {v0, p0}, Landroidx/media3/common/util/Util;->ceilDivide(II)I

    move-result p1

    invoke-static {v1, p0}, Landroidx/media3/common/util/Util;->ceilDivide(II)I

    move-result p0

    mul-int/2addr p0, p1

    mul-int/lit16 p0, p0, 0x300

    div-int/2addr p0, v4

    return p0

    :pswitch_2
    mul-int/2addr v0, v1

    mul-int/2addr v0, v9

    div-int/2addr v0, v4

    const/high16 p0, 0x200000

    invoke-static {p0, v0}, Ljava/lang/Math;->max(II)I

    move-result p0

    return p0

    :pswitch_3
    mul-int/2addr v0, v1

    mul-int/2addr v0, v9

    div-int/2addr v0, v4

    return v0

    :cond_c
    :goto_3
    return v2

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
        :pswitch_2
        :pswitch_3
        :pswitch_1
        :pswitch_3
        :pswitch_0
    .end packed-switch
.end method

.method public static w0(Landroid/content/Context;LVX0;Landroidx/media3/common/Format;ZZ)Ljava/util/List;
    .locals 3

    iget-object v0, p2, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    if-nez v0, :cond_0

    sget-object p0, Lns0;->b:Ljs0;

    sget-object p0, LgG1;->e:LgG1;

    return-object p0

    :cond_0
    sget v1, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v2, 0x1a

    if-lt v1, v2, :cond_2

    const-string v1, "video/dolby-vision"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {p0}, LbY0;->a(Landroid/content/Context;)Z

    move-result p0

    if-nez p0, :cond_2

    invoke-static {p2}, LaY0;->b(Landroidx/media3/common/Format;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_1

    sget-object p0, Lns0;->b:Ljs0;

    sget-object p0, LgG1;->e:LgG1;

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0, p3, p4}, LaY0;->e(Ljava/lang/String;ZZ)Ljava/util/List;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    return-object p0

    :cond_2
    invoke-static {p1, p2, p3, p4}, LaY0;->g(LVX0;Landroidx/media3/common/Format;ZZ)LgG1;

    move-result-object p0

    return-object p0
.end method

.method public static x0(LNX0;Landroidx/media3/common/Format;)I
    .locals 3

    iget v0, p1, Landroidx/media3/common/Format;->maxInputSize:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_1

    iget-object p0, p1, Landroidx/media3/common/Format;->initializationData:Ljava/util/List;

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p0

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    if-ge v0, p0, :cond_0

    iget-object v2, p1, Landroidx/media3/common/Format;->initializationData:Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    array-length v2, v2

    add-int/2addr v1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    iget p0, p1, Landroidx/media3/common/Format;->maxInputSize:I

    add-int/2addr p0, v1

    return p0

    :cond_1
    invoke-static {p0, p1}, LeY0;->v0(LNX0;Landroidx/media3/common/Format;)I

    move-result p0

    return p0
.end method


# virtual methods
.method public final A0()V
    .locals 4

    iget-boolean v0, p0, LeY0;->g1:Z

    if-eqz v0, :cond_2

    sget v0, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v1, 0x17

    if-ge v0, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, LUX0;->K:LJX0;

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    new-instance v2, LdY0;

    invoke-direct {v2, p0, v1}, LdY0;-><init>(LeY0;LJX0;)V

    iput-object v2, p0, LeY0;->i1:LdY0;

    const/16 v2, 0x21

    if-lt v0, v2, :cond_2

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    const-string v2, "tunnel-peek"

    const/4 v3, 0x1

    invoke-virtual {v0, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    invoke-interface {v1, v0}, LJX0;->b(Landroid/os/Bundle;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public final B(LNX0;Landroidx/media3/common/Format;Landroidx/media3/common/Format;)LLM;
    .locals 8

    invoke-virtual {p1, p2, p3}, LNX0;->b(Landroidx/media3/common/Format;Landroidx/media3/common/Format;)LLM;

    move-result-object v0

    iget v1, v0, LLM;->e:I

    iget-object v2, p0, LeY0;->L0:LcY0;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LcY0;

    iget v3, p3, Landroidx/media3/common/Format;->width:I

    iget v4, v2, LcY0;->a:I

    if-gt v3, v4, :cond_0

    iget v3, p3, Landroidx/media3/common/Format;->height:I

    iget v4, v2, LcY0;->b:I

    if-le v3, v4, :cond_1

    :cond_0
    or-int/lit16 v1, v1, 0x100

    :cond_1
    invoke-static {p1, p3}, LeY0;->x0(LNX0;Landroidx/media3/common/Format;)I

    move-result v3

    iget v2, v2, LcY0;->c:I

    if-le v3, v2, :cond_2

    or-int/lit8 v1, v1, 0x40

    :cond_2
    move v7, v1

    new-instance v2, LLM;

    iget-object v3, p1, LNX0;->a:Ljava/lang/String;

    if-eqz v7, :cond_3

    const/4 p1, 0x0

    :goto_0
    move v6, p1

    move-object v4, p2

    move-object v5, p3

    goto :goto_1

    :cond_3
    iget p1, v0, LLM;->d:I

    goto :goto_0

    :goto_1
    invoke-direct/range {v2 .. v7}, LLM;-><init>(Ljava/lang/String;Landroidx/media3/common/Format;Landroidx/media3/common/Format;II)V

    return-object v2
.end method

.method public final B0()V
    .locals 3

    iget-object v0, p0, LeY0;->R0:Landroid/view/Surface;

    iget-object v1, p0, LeY0;->S0:Llo1;

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    iput-object v2, p0, LeY0;->R0:Landroid/view/Surface;

    :cond_0
    if-eqz v1, :cond_1

    invoke-virtual {v1}, Llo1;->release()V

    iput-object v2, p0, LeY0;->S0:Llo1;

    :cond_1
    return-void
.end method

.method public final C(Ljava/lang/IllegalStateException;LNX0;)Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;
    .locals 2

    new-instance v0, Landroidx/media3/exoplayer/video/MediaCodecVideoDecoderException;

    iget-object v1, p0, LeY0;->R0:Landroid/view/Surface;

    invoke-direct {v0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;-><init>(Ljava/lang/IllegalStateException;LNX0;)V

    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroid/view/Surface;->isValid()Z

    :cond_0
    return-object v0
.end method

.method public final C0(LJX0;I)V
    .locals 9

    const-string v0, "releaseOutputBuffer"

    invoke-static {v0}, Landroidx/media3/common/util/TraceUtil;->beginSection(Ljava/lang/String;)V

    const/4 v0, 0x1

    invoke-interface {p1, p2, v0}, LJX0;->l(IZ)V

    invoke-static {}, Landroidx/media3/common/util/TraceUtil;->endSection()V

    iget-object p1, p0, LUX0;->z0:LIM;

    iget p2, p1, LIM;->e:I

    add-int/2addr p2, v0

    iput p2, p1, LIM;->e:I

    const/4 p1, 0x0

    iput p1, p0, LeY0;->Y0:I

    iget-object p2, p0, LeY0;->O0:LCC;

    if-nez p2, :cond_2

    iget-object p2, p0, LeY0;->d1:Landroidx/media3/common/VideoSize;

    invoke-virtual {p0, p2}, LeY0;->z0(Landroidx/media3/common/VideoSize;)V

    iget-object p2, p0, LeY0;->J0:LVm2;

    iget v1, p2, LVm2;->d:I

    const/4 v2, 0x3

    if-eq v1, v2, :cond_0

    move p1, v0

    :cond_0
    iput v2, p2, LVm2;->d:I

    iget-object v1, p2, LVm2;->k:Landroidx/media3/common/util/Clock;

    invoke-interface {v1}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v1

    invoke-static {v1, v2}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v1

    iput-wide v1, p2, LVm2;->f:J

    if-eqz p1, :cond_2

    iget-object v5, p0, LeY0;->R0:Landroid/view/Surface;

    if-eqz v5, :cond_2

    iget-object v4, p0, LeY0;->G0:LhJ1;

    iget-object p1, v4, LhJ1;->a:Ljava/lang/Object;

    check-cast p1, Landroid/os/Handler;

    if-eqz p1, :cond_1

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v6

    new-instance v3, Lcn2;

    const/4 v8, 0x0

    invoke-direct/range {v3 .. v8}, Lcn2;-><init>(Ljava/lang/Object;Ljava/lang/Object;JI)V

    invoke-virtual {p1, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_1
    iput-boolean v0, p0, LeY0;->U0:Z

    :cond_2
    return-void
.end method

.method public final D0(LJX0;IJ)V
    .locals 8

    const-string v0, "releaseOutputBuffer"

    invoke-static {v0}, Landroidx/media3/common/util/TraceUtil;->beginSection(Ljava/lang/String;)V

    invoke-interface {p1, p2, p3, p4}, LJX0;->i(IJ)V

    invoke-static {}, Landroidx/media3/common/util/TraceUtil;->endSection()V

    iget-object p1, p0, LUX0;->z0:LIM;

    iget p2, p1, LIM;->e:I

    const/4 p3, 0x1

    add-int/2addr p2, p3

    iput p2, p1, LIM;->e:I

    const/4 p1, 0x0

    iput p1, p0, LeY0;->Y0:I

    iget-object p2, p0, LeY0;->O0:LCC;

    if-nez p2, :cond_2

    iget-object p2, p0, LeY0;->d1:Landroidx/media3/common/VideoSize;

    invoke-virtual {p0, p2}, LeY0;->z0(Landroidx/media3/common/VideoSize;)V

    iget-object p2, p0, LeY0;->J0:LVm2;

    iget p4, p2, LVm2;->d:I

    const/4 v0, 0x3

    if-eq p4, v0, :cond_0

    move p1, p3

    :cond_0
    iput v0, p2, LVm2;->d:I

    iget-object p4, p2, LVm2;->k:Landroidx/media3/common/util/Clock;

    invoke-interface {p4}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v0

    invoke-static {v0, v1}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v0

    iput-wide v0, p2, LVm2;->f:J

    if-eqz p1, :cond_2

    iget-object v4, p0, LeY0;->R0:Landroid/view/Surface;

    if-eqz v4, :cond_2

    iget-object v3, p0, LeY0;->G0:LhJ1;

    iget-object p1, v3, LhJ1;->a:Ljava/lang/Object;

    check-cast p1, Landroid/os/Handler;

    if-eqz p1, :cond_1

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v5

    new-instance v2, Lcn2;

    const/4 v7, 0x0

    invoke-direct/range {v2 .. v7}, Lcn2;-><init>(Ljava/lang/Object;Ljava/lang/Object;JI)V

    invoke-virtual {p1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_1
    iput-boolean p3, p0, LeY0;->U0:Z

    :cond_2
    return-void
.end method

.method public final E0(LNX0;)Z
    .locals 2

    sget v0, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v1, 0x17

    if-lt v0, v1, :cond_1

    iget-boolean v0, p0, LeY0;->g1:Z

    if-nez v0, :cond_1

    iget-object v0, p1, LNX0;->a:Ljava/lang/String;

    invoke-static {v0}, LeY0;->u0(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-boolean p1, p1, LNX0;->f:Z

    if-eqz p1, :cond_0

    iget-object p1, p0, LeY0;->E0:Landroid/content/Context;

    invoke-static {p1}, Llo1;->a(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_1

    :cond_0
    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public final F0(LJX0;I)V
    .locals 1

    const-string v0, "skipVideoBuffer"

    invoke-static {v0}, Landroidx/media3/common/util/TraceUtil;->beginSection(Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-interface {p1, p2, v0}, LJX0;->l(IZ)V

    invoke-static {}, Landroidx/media3/common/util/TraceUtil;->endSection()V

    iget-object p1, p0, LUX0;->z0:LIM;

    iget p2, p1, LIM;->f:I

    add-int/lit8 p2, p2, 0x1

    iput p2, p1, LIM;->f:I

    return-void
.end method

.method public final G0(II)V
    .locals 2

    iget-object v0, p0, LUX0;->z0:LIM;

    iget v1, v0, LIM;->h:I

    add-int/2addr v1, p1

    iput v1, v0, LIM;->h:I

    add-int/2addr p1, p2

    iget p2, v0, LIM;->g:I

    add-int/2addr p2, p1

    iput p2, v0, LIM;->g:I

    iget p2, p0, LeY0;->X0:I

    add-int/2addr p2, p1

    iput p2, p0, LeY0;->X0:I

    iget p2, p0, LeY0;->Y0:I

    add-int/2addr p2, p1

    iput p2, p0, LeY0;->Y0:I

    iget p1, v0, LIM;->i:I

    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, v0, LIM;->i:I

    iget p1, p0, LeY0;->H0:I

    if-lez p1, :cond_0

    iget p2, p0, LeY0;->X0:I

    if-lt p2, p1, :cond_0

    invoke-virtual {p0}, LeY0;->y0()V

    :cond_0
    return-void
.end method

.method public final H0(J)V
    .locals 3

    iget-object v0, p0, LUX0;->z0:LIM;

    iget-wide v1, v0, LIM;->k:J

    add-long/2addr v1, p1

    iput-wide v1, v0, LIM;->k:J

    iget v1, v0, LIM;->l:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v0, LIM;->l:I

    iget-wide v0, p0, LeY0;->a1:J

    add-long/2addr v0, p1

    iput-wide v0, p0, LeY0;->a1:J

    iget p1, p0, LeY0;->b1:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, LeY0;->b1:I

    return-void
.end method

.method public final K(LJM;)I
    .locals 4

    sget v0, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    iget-boolean v0, p0, LeY0;->g1:Z

    if-eqz v0, :cond_0

    iget-wide v0, p1, LJM;->g:J

    iget-wide v2, p0, LIm;->l:J

    cmp-long p1, v0, v2

    if-gez p1, :cond_0

    const/16 p1, 0x20

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final L()Z
    .locals 2

    iget-boolean v0, p0, LeY0;->g1:Z

    if-eqz v0, :cond_0

    sget v0, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v1, 0x17

    if-ge v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final M(F[Landroidx/media3/common/Format;)F
    .locals 6

    array-length v0, p2

    const/high16 v1, -0x40800000    # -1.0f

    const/4 v2, 0x0

    move v3, v1

    :goto_0
    if-ge v2, v0, :cond_1

    aget-object v4, p2, v2

    iget v4, v4, Landroidx/media3/common/Format;->frameRate:F

    cmpl-float v5, v4, v1

    if-eqz v5, :cond_0

    invoke-static {v3, v4}, Ljava/lang/Math;->max(FF)F

    move-result v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    cmpl-float p2, v3, v1

    if-nez p2, :cond_2

    return v1

    :cond_2
    mul-float/2addr v3, p1

    return v3
.end method

.method public final N(LVX0;Landroidx/media3/common/Format;Z)Ljava/util/ArrayList;
    .locals 2

    iget-object v0, p0, LeY0;->E0:Landroid/content/Context;

    iget-boolean v1, p0, LeY0;->g1:Z

    invoke-static {v0, p1, p2, p3, v1}, LeY0;->w0(Landroid/content/Context;LVX0;Landroidx/media3/common/Format;ZZ)Ljava/util/List;

    move-result-object p1

    sget-object p3, LaY0;->a:Ljava/util/regex/Pattern;

    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance p1, LWX0;

    const/4 v0, 0x0

    invoke-direct {p1, p2, v0}, LWX0;-><init>(Ljava/lang/Object;I)V

    new-instance p2, LNA;

    const/4 v0, 0x3

    invoke-direct {p2, p1, v0}, LNA;-><init>(Ljava/lang/Object;I)V

    invoke-static {p3, p2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    return-object p3
.end method

.method public final P(LNX0;Landroidx/media3/common/Format;Landroid/media/MediaCrypto;F)LHX0;
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    move-object/from16 v4, p2

    move/from16 v1, p4

    iget-object v3, v0, LeY0;->S0:Llo1;

    if-eqz v3, :cond_0

    iget-boolean v3, v3, Llo1;->a:Z

    iget-boolean v5, v2, LNX0;->f:Z

    if-eq v3, v5, :cond_0

    invoke-virtual {v0}, LeY0;->B0()V

    :cond_0
    iget-object v3, v2, LNX0;->c:Ljava/lang/String;

    iget-object v5, v0, LIm;->j:[Landroidx/media3/common/Format;

    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [Landroidx/media3/common/Format;

    iget v6, v4, Landroidx/media3/common/Format;->width:I

    iget v7, v4, Landroidx/media3/common/Format;->height:I

    invoke-static/range {p1 .. p2}, LeY0;->x0(LNX0;Landroidx/media3/common/Format;)I

    move-result v8

    array-length v9, v5

    const/4 v10, 0x1

    const/4 v12, -0x1

    if-ne v9, v10, :cond_2

    if-eq v8, v12, :cond_1

    invoke-static/range {p1 .. p2}, LeY0;->v0(LNX0;Landroidx/media3/common/Format;)I

    move-result v5

    if-eq v5, v12, :cond_1

    int-to-float v8, v8

    const/high16 v9, 0x3fc00000    # 1.5f

    mul-float/2addr v8, v9

    float-to-int v8, v8

    invoke-static {v8, v5}, Ljava/lang/Math;->min(II)I

    move-result v8

    :cond_1
    new-instance v5, LcY0;

    invoke-direct {v5, v6, v7, v8}, LcY0;-><init>(III)V

    goto/16 :goto_f

    :cond_2
    array-length v9, v5

    const/4 v13, 0x0

    const/4 v14, 0x0

    :goto_0
    if-ge v13, v9, :cond_7

    aget-object v15, v5, v13

    iget-object v10, v4, Landroidx/media3/common/Format;->colorInfo:Landroidx/media3/common/ColorInfo;

    if-eqz v10, :cond_3

    iget-object v10, v15, Landroidx/media3/common/Format;->colorInfo:Landroidx/media3/common/ColorInfo;

    if-nez v10, :cond_3

    invoke-virtual {v15}, Landroidx/media3/common/Format;->buildUpon()Landroidx/media3/common/Format$Builder;

    move-result-object v10

    iget-object v15, v4, Landroidx/media3/common/Format;->colorInfo:Landroidx/media3/common/ColorInfo;

    invoke-virtual {v10, v15}, Landroidx/media3/common/Format$Builder;->setColorInfo(Landroidx/media3/common/ColorInfo;)Landroidx/media3/common/Format$Builder;

    move-result-object v10

    invoke-virtual {v10}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v15

    :cond_3
    invoke-virtual {v2, v4, v15}, LNX0;->b(Landroidx/media3/common/Format;Landroidx/media3/common/Format;)LLM;

    move-result-object v10

    iget v10, v10, LLM;->d:I

    if-eqz v10, :cond_6

    iget v10, v15, Landroidx/media3/common/Format;->width:I

    if-eq v10, v12, :cond_5

    iget v11, v15, Landroidx/media3/common/Format;->height:I

    if-ne v11, v12, :cond_4

    goto :goto_1

    :cond_4
    const/4 v11, 0x0

    goto :goto_2

    :cond_5
    :goto_1
    const/4 v11, 0x1

    :goto_2
    or-int/2addr v14, v11

    invoke-static {v6, v10}, Ljava/lang/Math;->max(II)I

    move-result v6

    iget v10, v15, Landroidx/media3/common/Format;->height:I

    invoke-static {v7, v10}, Ljava/lang/Math;->max(II)I

    move-result v7

    invoke-static {v2, v15}, LeY0;->x0(LNX0;Landroidx/media3/common/Format;)I

    move-result v10

    invoke-static {v8, v10}, Ljava/lang/Math;->max(II)I

    move-result v8

    :cond_6
    add-int/lit8 v13, v13, 0x1

    const/4 v10, 0x1

    goto :goto_0

    :cond_7
    if-eqz v14, :cond_16

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v9, "Resolutions unknown. Codec max resolution: "

    invoke-direct {v5, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v9, "x"

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v10, "MediaCodecVideoRenderer"

    invoke-static {v10, v5}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    iget v5, v4, Landroidx/media3/common/Format;->height:I

    iget v11, v4, Landroidx/media3/common/Format;->width:I

    if-le v5, v11, :cond_8

    const/4 v12, 0x1

    goto :goto_3

    :cond_8
    const/4 v12, 0x0

    :goto_3
    if-eqz v12, :cond_9

    move v13, v5

    goto :goto_4

    :cond_9
    move v13, v11

    :goto_4
    if-eqz v12, :cond_a

    move v5, v11

    :cond_a
    int-to-float v11, v5

    int-to-float v14, v13

    div-float/2addr v11, v14

    const/4 v14, 0x0

    :goto_5
    const/16 v15, 0x9

    if-ge v14, v15, :cond_15

    sget-object v15, LeY0;->k1:[I

    aget v15, v15, v14

    move/from16 v16, v11

    int-to-float v11, v15

    mul-float v11, v11, v16

    float-to-int v11, v11

    if-le v15, v13, :cond_15

    if-gt v11, v5, :cond_b

    goto/16 :goto_d

    :cond_b
    move/from16 v17, v5

    sget v5, Landroidx/media3/common/util/Util;->SDK_INT:I

    move/from16 v18, v12

    const/16 v12, 0x15

    if-lt v5, v12, :cond_11

    if-eqz v18, :cond_c

    move v5, v11

    goto :goto_6

    :cond_c
    move v5, v15

    :goto_6
    if-eqz v18, :cond_d

    goto :goto_7

    :cond_d
    move v15, v11

    :goto_7
    iget-object v11, v2, LNX0;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    if-nez v11, :cond_e

    :goto_8
    move/from16 v19, v13

    const/4 v15, 0x0

    goto :goto_9

    :cond_e
    invoke-virtual {v11}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getVideoCapabilities()Landroid/media/MediaCodecInfo$VideoCapabilities;

    move-result-object v11

    if-nez v11, :cond_f

    goto :goto_8

    :cond_f
    invoke-virtual {v11}, Landroid/media/MediaCodecInfo$VideoCapabilities;->getWidthAlignment()I

    move-result v12

    invoke-virtual {v11}, Landroid/media/MediaCodecInfo$VideoCapabilities;->getHeightAlignment()I

    move-result v11

    move/from16 v19, v13

    new-instance v13, Landroid/graphics/Point;

    invoke-static {v5, v12}, Landroidx/media3/common/util/Util;->ceilDivide(II)I

    move-result v5

    mul-int/2addr v5, v12

    invoke-static {v15, v11}, Landroidx/media3/common/util/Util;->ceilDivide(II)I

    move-result v12

    mul-int/2addr v12, v11

    invoke-direct {v13, v5, v12}, Landroid/graphics/Point;-><init>(II)V

    move-object v15, v13

    :goto_9
    iget v5, v4, Landroidx/media3/common/Format;->frameRate:F

    if-eqz v15, :cond_10

    iget v11, v15, Landroid/graphics/Point;->x:I

    iget v12, v15, Landroid/graphics/Point;->y:I

    move/from16 v20, v14

    float-to-double v13, v5

    invoke-virtual {v2, v11, v12, v13, v14}, LNX0;->f(IID)Z

    move-result v5

    if-eqz v5, :cond_14

    goto :goto_e

    :cond_10
    move/from16 v20, v14

    goto :goto_c

    :cond_11
    move/from16 v19, v13

    move/from16 v20, v14

    const/16 v5, 0x10

    :try_start_0
    invoke-static {v15, v5}, Landroidx/media3/common/util/Util;->ceilDivide(II)I

    move-result v12

    mul-int/2addr v12, v5

    invoke-static {v11, v5}, Landroidx/media3/common/util/Util;->ceilDivide(II)I

    move-result v11

    mul-int/2addr v11, v5

    mul-int v5, v12, v11

    invoke-static {}, LaY0;->j()I

    move-result v13

    if-gt v5, v13, :cond_14

    new-instance v5, Landroid/graphics/Point;

    if-eqz v18, :cond_12

    move v13, v11

    goto :goto_a

    :cond_12
    move v13, v12

    :goto_a
    if-eqz v18, :cond_13

    goto :goto_b

    :cond_13
    move v12, v11

    :goto_b
    invoke-direct {v5, v13, v12}, Landroid/graphics/Point;-><init>(II)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil$DecoderQueryException; {:try_start_0 .. :try_end_0} :catch_0

    move-object v15, v5

    goto :goto_e

    :cond_14
    :goto_c
    add-int/lit8 v14, v20, 0x1

    move/from16 v11, v16

    move/from16 v5, v17

    move/from16 v12, v18

    move/from16 v13, v19

    goto/16 :goto_5

    :catch_0
    :cond_15
    :goto_d
    const/4 v15, 0x0

    :goto_e
    if-eqz v15, :cond_16

    iget v5, v15, Landroid/graphics/Point;->x:I

    invoke-static {v6, v5}, Ljava/lang/Math;->max(II)I

    move-result v6

    iget v5, v15, Landroid/graphics/Point;->y:I

    invoke-static {v7, v5}, Ljava/lang/Math;->max(II)I

    move-result v7

    invoke-virtual {v4}, Landroidx/media3/common/Format;->buildUpon()Landroidx/media3/common/Format$Builder;

    move-result-object v5

    invoke-virtual {v5, v6}, Landroidx/media3/common/Format$Builder;->setWidth(I)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    invoke-virtual {v5, v7}, Landroidx/media3/common/Format$Builder;->setHeight(I)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    invoke-virtual {v5}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v5

    invoke-static {v2, v5}, LeY0;->v0(LNX0;Landroidx/media3/common/Format;)I

    move-result v5

    invoke-static {v8, v5}, Ljava/lang/Math;->max(II)I

    move-result v8

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v11, "Codec max resolution adjusted to: "

    invoke-direct {v5, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v10, v5}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    :cond_16
    new-instance v5, LcY0;

    invoke-direct {v5, v6, v7, v8}, LcY0;-><init>(III)V

    :goto_f
    iput-object v5, v0, LeY0;->L0:LcY0;

    iget-boolean v6, v0, LeY0;->g1:Z

    if-eqz v6, :cond_17

    iget v6, v0, LeY0;->h1:I

    goto :goto_10

    :cond_17
    const/4 v6, 0x0

    :goto_10
    new-instance v7, Landroid/media/MediaFormat;

    invoke-direct {v7}, Landroid/media/MediaFormat;-><init>()V

    const-string v8, "mime"

    invoke-virtual {v7, v8, v3}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "width"

    iget v8, v4, Landroidx/media3/common/Format;->width:I

    invoke-virtual {v7, v3, v8}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    const-string v3, "height"

    iget v8, v4, Landroidx/media3/common/Format;->height:I

    invoke-virtual {v7, v3, v8}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    iget-object v3, v4, Landroidx/media3/common/Format;->initializationData:Ljava/util/List;

    invoke-static {v7, v3}, Landroidx/media3/common/util/MediaFormatUtil;->setCsdBuffers(Landroid/media/MediaFormat;Ljava/util/List;)V

    const-string v3, "frame-rate"

    iget v8, v4, Landroidx/media3/common/Format;->frameRate:F

    invoke-static {v7, v3, v8}, Landroidx/media3/common/util/MediaFormatUtil;->maybeSetFloat(Landroid/media/MediaFormat;Ljava/lang/String;F)V

    const-string v3, "rotation-degrees"

    iget v8, v4, Landroidx/media3/common/Format;->rotationDegrees:I

    invoke-static {v7, v3, v8}, Landroidx/media3/common/util/MediaFormatUtil;->maybeSetInteger(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    iget-object v3, v4, Landroidx/media3/common/Format;->colorInfo:Landroidx/media3/common/ColorInfo;

    invoke-static {v7, v3}, Landroidx/media3/common/util/MediaFormatUtil;->maybeSetColorInfo(Landroid/media/MediaFormat;Landroidx/media3/common/ColorInfo;)V

    const-string v3, "video/dolby-vision"

    iget-object v8, v4, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_18

    invoke-static {v4}, LaY0;->d(Landroidx/media3/common/Format;)Landroid/util/Pair;

    move-result-object v3

    if-eqz v3, :cond_18

    iget-object v3, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    const-string v8, "profile"

    invoke-static {v7, v8, v3}, Landroidx/media3/common/util/MediaFormatUtil;->maybeSetInteger(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    :cond_18
    const-string v3, "max-width"

    iget v8, v5, LcY0;->a:I

    invoke-virtual {v7, v3, v8}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    const-string v3, "max-height"

    iget v8, v5, LcY0;->b:I

    invoke-virtual {v7, v3, v8}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    const-string v3, "max-input-size"

    iget v5, v5, LcY0;->c:I

    invoke-static {v7, v3, v5}, Landroidx/media3/common/util/MediaFormatUtil;->maybeSetInteger(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    sget v3, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v5, 0x17

    if-lt v3, v5, :cond_19

    const-string v5, "priority"

    const/4 v8, 0x0

    invoke-virtual {v7, v5, v8}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    const/high16 v5, -0x40800000    # -1.0f

    cmpl-float v5, v1, v5

    if-eqz v5, :cond_19

    const-string v5, "operating-rate"

    invoke-virtual {v7, v5, v1}, Landroid/media/MediaFormat;->setFloat(Ljava/lang/String;F)V

    :cond_19
    iget-boolean v1, v0, LeY0;->I0:Z

    if-eqz v1, :cond_1a

    const-string v1, "no-post-process"

    const/4 v5, 0x1

    invoke-virtual {v7, v1, v5}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    const-string v1, "auto-frc"

    const/4 v8, 0x0

    invoke-virtual {v7, v1, v8}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    goto :goto_11

    :cond_1a
    const/4 v5, 0x1

    :goto_11
    if-eqz v6, :cond_1b

    const-string v1, "tunneled-playback"

    invoke-virtual {v7, v1, v5}, Landroid/media/MediaFormat;->setFeatureEnabled(Ljava/lang/String;Z)V

    const-string v1, "audio-session-id"

    invoke-virtual {v7, v1, v6}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    :cond_1b
    const/16 v1, 0x23

    if-lt v3, v1, :cond_1c

    iget v1, v0, LeY0;->f1:I

    neg-int v1, v1

    const/4 v8, 0x0

    invoke-static {v8, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    const-string v3, "importance"

    invoke-virtual {v7, v3, v1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    :cond_1c
    iget-object v1, v0, LeY0;->R0:Landroid/view/Surface;

    if-nez v1, :cond_1f

    invoke-virtual/range {p0 .. p1}, LeY0;->E0(LNX0;)Z

    move-result v1

    if-eqz v1, :cond_1e

    iget-object v1, v0, LeY0;->S0:Llo1;

    if-nez v1, :cond_1d

    iget-object v1, v0, LeY0;->E0:Landroid/content/Context;

    iget-boolean v3, v2, LNX0;->f:Z

    invoke-static {v1, v3}, Llo1;->b(Landroid/content/Context;Z)Llo1;

    move-result-object v1

    iput-object v1, v0, LeY0;->S0:Llo1;

    :cond_1d
    iget-object v1, v0, LeY0;->S0:Llo1;

    iput-object v1, v0, LeY0;->R0:Landroid/view/Surface;

    goto :goto_12

    :cond_1e
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    throw v1

    :cond_1f
    :goto_12
    iget-object v1, v0, LeY0;->O0:LCC;

    if-eqz v1, :cond_20

    iget-object v1, v1, LCC;->a:Landroid/content/Context;

    invoke-static {v1}, Landroidx/media3/common/util/Util;->isFrameDropAllowedOnSurfaceInput(Landroid/content/Context;)Z

    move-result v1

    if-nez v1, :cond_20

    const-string v1, "allow-frame-drop"

    const/4 v8, 0x0

    invoke-virtual {v7, v1, v8}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    :cond_20
    iget-object v1, v0, LeY0;->O0:LCC;

    if-eqz v1, :cond_21

    invoke-virtual {v1}, LCC;->c()Z

    move-result v3

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v1, v1, LCC;->e:Landroidx/media3/common/VideoFrameProcessor;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/common/VideoFrameProcessor;

    invoke-interface {v1}, Landroidx/media3/common/VideoFrameProcessor;->getInputSurface()Landroid/view/Surface;

    move-result-object v1

    :goto_13
    move-object v5, v1

    goto :goto_14

    :cond_21
    iget-object v1, v0, LeY0;->R0:Landroid/view/Surface;

    goto :goto_13

    :goto_14
    new-instance v1, LHX0;

    move-object/from16 v6, p3

    move-object v3, v7

    invoke-direct/range {v1 .. v6}, LHX0;-><init>(LNX0;Landroid/media/MediaFormat;Landroidx/media3/common/Format;Landroid/view/Surface;Landroid/media/MediaCrypto;)V

    return-object v1
.end method

.method public final Q(LJM;)V
    .locals 7

    iget-boolean v0, p0, LeY0;->N0:Z

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p1, LJM;->h:Ljava/nio/ByteBuffer;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/nio/ByteBuffer;

    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    move-result v0

    const/4 v1, 0x7

    if-lt v0, v1, :cond_2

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

    if-ne v0, v6, :cond_2

    const/16 v0, 0x3c

    if-ne v1, v0, :cond_2

    const/4 v0, 0x1

    if-ne v2, v0, :cond_2

    const/4 v1, 0x4

    if-ne v3, v1, :cond_2

    if-eqz v4, :cond_1

    if-ne v4, v0, :cond_2

    :cond_1
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    move-result v0

    new-array v0, v0, [B

    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    invoke-virtual {p1, v5}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    iget-object p1, p0, LUX0;->K:LJX0;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LJX0;

    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    const-string v2, "hdr10-plus-info"

    invoke-virtual {v1, v2, v0}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    invoke-interface {p1, v1}, LJX0;->b(Landroid/os/Bundle;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public final V(Ljava/lang/Exception;)V
    .locals 4

    const-string v0, "MediaCodecVideoRenderer"

    const-string v1, "Video codec error"

    invoke-static {v0, v1, p1}, Landroidx/media3/common/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, LeY0;->G0:LhJ1;

    iget-object v1, v0, LhJ1;->a:Ljava/lang/Object;

    check-cast v1, Landroid/os/Handler;

    if-eqz v1, :cond_0

    new-instance v2, LQI1;

    const/16 v3, 0x1c

    invoke-direct {v2, v3, v0, p1}, LQI1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public final W(JJLjava/lang/String;)V
    .locals 9

    iget-object v7, p0, LeY0;->G0:LhJ1;

    iget-object v0, v7, LhJ1;->a:Ljava/lang/Object;

    move-object v8, v0

    check-cast v8, Landroid/os/Handler;

    if-eqz v8, :cond_0

    new-instance v0, LSj;

    const/4 v4, 0x1

    move-wide v1, p1

    move-wide v5, p3

    move-object v3, p5

    invoke-direct/range {v0 .. v7}, LSj;-><init>(JLjava/lang/String;IJLjava/lang/Object;)V

    invoke-virtual {v8, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    move-object v3, p5

    :goto_0
    invoke-static {v3}, LeY0;->u0(Ljava/lang/String;)Z

    move-result p1

    iput-boolean p1, p0, LeY0;->M0:Z

    iget-object p1, p0, LUX0;->R:LNX0;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LNX0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget p2, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 p3, 0x1d

    const/4 p4, 0x0

    if-lt p2, p3, :cond_4

    const-string p2, "video/x-vnd.on2.vp9"

    iget-object p3, p1, LNX0;->b:Ljava/lang/String;

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_4

    iget-object p1, p1, LNX0;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    if-eqz p1, :cond_1

    iget-object p1, p1, Landroid/media/MediaCodecInfo$CodecCapabilities;->profileLevels:[Landroid/media/MediaCodecInfo$CodecProfileLevel;

    if-nez p1, :cond_2

    :cond_1
    new-array p1, p4, [Landroid/media/MediaCodecInfo$CodecProfileLevel;

    :cond_2
    array-length p2, p1

    move p3, p4

    :goto_1
    if-ge p3, p2, :cond_4

    aget-object p5, p1, p3

    iget p5, p5, Landroid/media/MediaCodecInfo$CodecProfileLevel;->profile:I

    const/16 v0, 0x4000

    if-ne p5, v0, :cond_3

    const/4 p4, 0x1

    goto :goto_2

    :cond_3
    add-int/lit8 p3, p3, 0x1

    goto :goto_1

    :cond_4
    :goto_2
    iput-boolean p4, p0, LeY0;->N0:Z

    invoke-virtual {p0}, LeY0;->A0()V

    return-void
.end method

.method public final X(Ljava/lang/String;)V
    .locals 4

    iget-object v0, p0, LeY0;->G0:LhJ1;

    iget-object v1, v0, LhJ1;->a:Ljava/lang/Object;

    check-cast v1, Landroid/os/Handler;

    if-eqz v1, :cond_0

    new-instance v2, LQI1;

    const/16 v3, 0x1d

    invoke-direct {v2, v3, v0, p1}, LQI1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public final Y(Lgz2;)LLM;
    .locals 5

    invoke-super {p0, p1}, LUX0;->Y(Lgz2;)LLM;

    move-result-object v0

    iget-object p1, p1, Lgz2;->c:Ljava/lang/Object;

    check-cast p1, Landroidx/media3/common/Format;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/common/Format;

    iget-object v1, p0, LeY0;->G0:LhJ1;

    iget-object v2, v1, LhJ1;->a:Ljava/lang/Object;

    check-cast v2, Landroid/os/Handler;

    if-eqz v2, :cond_0

    new-instance v3, Lqs1;

    const/16 v4, 0xb

    invoke-direct {v3, v1, p1, v0, v4}, Lqs1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-object v0
.end method

.method public final Z(Landroidx/media3/common/Format;Landroid/media/MediaFormat;)V
    .locals 9

    iget-object v0, p0, LUX0;->K:LJX0;

    if-eqz v0, :cond_0

    iget v1, p0, LeY0;->V0:I

    invoke-interface {v0, v1}, LJX0;->setVideoScalingMode(I)V

    :cond_0
    iget-boolean v0, p0, LeY0;->g1:Z

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    iget p2, p1, Landroidx/media3/common/Format;->width:I

    iget v0, p1, Landroidx/media3/common/Format;->height:I

    goto :goto_3

    :cond_1
    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "crop-right"

    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    move-result v3

    const-string v4, "crop-top"

    const-string v5, "crop-bottom"

    const-string v6, "crop-left"

    if-eqz v3, :cond_2

    invoke-virtual {p2, v6}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {p2, v5}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {p2, v4}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_2

    move v3, v2

    goto :goto_0

    :cond_2
    move v3, v1

    :goto_0
    if-eqz v3, :cond_3

    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {p2, v6}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result v6

    sub-int/2addr v0, v6

    add-int/2addr v0, v2

    goto :goto_1

    :cond_3
    const-string v0, "width"

    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result v0

    :goto_1
    if-eqz v3, :cond_4

    invoke-virtual {p2, v5}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result v3

    invoke-virtual {p2, v4}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result p2

    sub-int/2addr v3, p2

    add-int/2addr v3, v2

    move p2, v3

    goto :goto_2

    :cond_4
    const-string v3, "height"

    invoke-virtual {p2, v3}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result p2

    :goto_2
    move v8, v0

    move v0, p2

    move p2, v8

    :goto_3
    iget v3, p1, Landroidx/media3/common/Format;->pixelWidthHeightRatio:F

    sget v4, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v5, 0x15

    if-lt v4, v5, :cond_7

    iget v6, p1, Landroidx/media3/common/Format;->rotationDegrees:I

    const/16 v7, 0x5a

    if-eq v6, v7, :cond_5

    const/16 v7, 0x10e

    if-ne v6, v7, :cond_6

    :cond_5
    const/high16 v6, 0x3f800000    # 1.0f

    div-float v3, v6, v3

    move v6, v0

    move v0, p2

    move p2, v6

    :cond_6
    move v6, v1

    goto :goto_4

    :cond_7
    iget-object v6, p0, LeY0;->O0:LCC;

    if-nez v6, :cond_6

    iget v6, p1, Landroidx/media3/common/Format;->rotationDegrees:I

    :goto_4
    new-instance v7, Landroidx/media3/common/VideoSize;

    invoke-direct {v7, p2, v0, v6, v3}, Landroidx/media3/common/VideoSize;-><init>(IIIF)V

    iput-object v7, p0, LeY0;->d1:Landroidx/media3/common/VideoSize;

    iget-object v7, p0, LeY0;->O0:LCC;

    if-eqz v7, :cond_d

    invoke-virtual {p1}, Landroidx/media3/common/Format;->buildUpon()Landroidx/media3/common/Format$Builder;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroidx/media3/common/Format$Builder;->setWidth(I)Landroidx/media3/common/Format$Builder;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroidx/media3/common/Format$Builder;->setHeight(I)Landroidx/media3/common/Format$Builder;

    move-result-object p1

    invoke-virtual {p1, v6}, Landroidx/media3/common/Format$Builder;->setRotationDegrees(I)Landroidx/media3/common/Format$Builder;

    move-result-object p1

    invoke-virtual {p1, v3}, Landroidx/media3/common/Format$Builder;->setPixelWidthHeightRatio(F)Landroidx/media3/common/Format$Builder;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object p1

    invoke-virtual {v7}, LCC;->c()Z

    move-result p2

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object p2, v7, LCC;->p:LDC;

    iget-object p2, p2, LDC;->c:LVm2;

    iget v0, p1, Landroidx/media3/common/Format;->frameRate:F

    invoke-virtual {p2, v0}, LVm2;->f(F)V

    const/4 p2, 0x0

    if-ge v4, v5, :cond_9

    iget v0, p1, Landroidx/media3/common/Format;->rotationDegrees:I

    const/4 v3, -0x1

    if-eq v0, v3, :cond_9

    if-eqz v0, :cond_9

    iget-object v3, v7, LCC;->d:Landroidx/media3/common/Effect;

    if-eqz v3, :cond_8

    iget-object v3, v7, LCC;->f:Landroidx/media3/common/Format;

    if-eqz v3, :cond_8

    iget v3, v3, Landroidx/media3/common/Format;->rotationDegrees:I

    if-eq v3, v0, :cond_a

    :cond_8
    int-to-float v0, v0

    :try_start_0
    invoke-static {}, Laz0;->E()V

    sget-object v3, Laz0;->g:Ljava/lang/reflect/Constructor;

    invoke-virtual {v3, p2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    sget-object v4, Laz0;->h:Ljava/lang/reflect/Method;

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v4, v3, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Laz0;->i:Ljava/lang/reflect/Method;

    invoke-virtual {v0, v3, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/media3/common/Effect;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    iput-object p2, v7, LCC;->d:Landroidx/media3/common/Effect;

    goto :goto_5

    :catch_0
    move-exception p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :cond_9
    iput-object p2, v7, LCC;->d:Landroidx/media3/common/Effect;

    :cond_a
    :goto_5
    iput v2, v7, LCC;->g:I

    iput-object p1, v7, LCC;->f:Landroidx/media3/common/Format;

    iget-boolean p1, v7, LCC;->l:Z

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    if-nez p1, :cond_b

    invoke-virtual {v7}, LCC;->d()V

    iput-boolean v2, v7, LCC;->l:Z

    iput-wide v3, v7, LCC;->m:J

    return-void

    :cond_b
    iget-wide p1, v7, LCC;->k:J

    cmp-long p1, p1, v3

    if-eqz p1, :cond_c

    move v1, v2

    :cond_c
    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-wide p1, v7, LCC;->k:J

    iput-wide p1, v7, LCC;->m:J

    return-void

    :cond_d
    iget-object p2, p0, LeY0;->J0:LVm2;

    iget p1, p1, Landroidx/media3/common/Format;->frameRate:F

    invoke-virtual {p2, p1}, LVm2;->f(F)V

    return-void
.end method

.method public final b()V
    .locals 3

    iget-object v0, p0, LeY0;->O0:LCC;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iget-object v0, v0, LCC;->p:LDC;

    iget-object v0, v0, LDC;->c:LVm2;

    iget v2, v0, LVm2;->d:I

    if-nez v2, :cond_1

    iput v1, v0, LVm2;->d:I

    return-void

    :cond_0
    iget-object v0, p0, LeY0;->J0:LVm2;

    iget v2, v0, LVm2;->d:I

    if-nez v2, :cond_1

    iput v1, v0, LVm2;->d:I

    :cond_1
    return-void
.end method

.method public final b0(J)V
    .locals 0

    invoke-super {p0, p1, p2}, LUX0;->b0(J)V

    iget-boolean p1, p0, LeY0;->g1:Z

    if-nez p1, :cond_0

    iget p1, p0, LeY0;->Z0:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, LeY0;->Z0:I

    :cond_0
    return-void
.end method

.method public final c0()V
    .locals 6

    iget-object v0, p0, LeY0;->O0:LCC;

    if-eqz v0, :cond_1

    iget-object v1, p0, LUX0;->A0:LTX0;

    iget-wide v1, v1, LTX0;->c:J

    iget-boolean v3, v0, LCC;->i:Z

    iget-wide v4, v0, LCC;->h:J

    cmp-long v4, v4, v1

    if-nez v4, :cond_0

    const/4 v4, 0x0

    goto :goto_0

    :cond_0
    const/4 v4, 0x1

    :goto_0
    or-int/2addr v3, v4

    iput-boolean v3, v0, LCC;->i:Z

    iput-wide v1, v0, LCC;->h:J

    goto :goto_1

    :cond_1
    iget-object v0, p0, LeY0;->J0:LVm2;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, LVm2;->c(I)V

    :goto_1
    invoke-virtual {p0}, LeY0;->A0()V

    return-void
.end method

.method public final d0(LJM;)V
    .locals 12

    iget-boolean v0, p0, LeY0;->g1:Z

    const/4 v1, 0x1

    if-nez v0, :cond_0

    iget v2, p0, LeY0;->Z0:I

    add-int/2addr v2, v1

    iput v2, p0, LeY0;->Z0:I

    :cond_0
    sget v2, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v3, 0x17

    if-ge v2, v3, :cond_4

    if-eqz v0, :cond_4

    iget-wide v2, p1, LJM;->g:J

    invoke-virtual {p0, v2, v3}, LUX0;->t0(J)V

    iget-object p1, p0, LeY0;->d1:Landroidx/media3/common/VideoSize;

    invoke-virtual {p0, p1}, LeY0;->z0(Landroidx/media3/common/VideoSize;)V

    iget-object p1, p0, LUX0;->z0:LIM;

    iget v0, p1, LIM;->e:I

    add-int/2addr v0, v1

    iput v0, p1, LIM;->e:I

    iget-object p1, p0, LeY0;->J0:LVm2;

    iget v0, p1, LVm2;->d:I

    const/4 v4, 0x3

    if-eq v0, v4, :cond_1

    move v0, v1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    iput v4, p1, LVm2;->d:I

    iget-object v4, p1, LVm2;->k:Landroidx/media3/common/util/Clock;

    invoke-interface {v4}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v4

    invoke-static {v4, v5}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v4

    iput-wide v4, p1, LVm2;->f:J

    if-eqz v0, :cond_3

    iget-object v8, p0, LeY0;->R0:Landroid/view/Surface;

    if-eqz v8, :cond_3

    iget-object v7, p0, LeY0;->G0:LhJ1;

    iget-object p1, v7, LhJ1;->a:Ljava/lang/Object;

    check-cast p1, Landroid/os/Handler;

    if-eqz p1, :cond_2

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v9

    new-instance v6, Lcn2;

    const/4 v11, 0x0

    invoke-direct/range {v6 .. v11}, Lcn2;-><init>(Ljava/lang/Object;Ljava/lang/Object;JI)V

    invoke-virtual {p1, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_2
    iput-boolean v1, p0, LeY0;->U0:Z

    :cond_3
    invoke-virtual {p0, v2, v3}, LeY0;->b0(J)V

    :cond_4
    return-void
.end method

.method public final e0(Landroidx/media3/common/Format;)V
    .locals 3

    iget-object v0, p0, LeY0;->O0:LCC;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LCC;->c()Z

    move-result v0

    if-nez v0, :cond_0

    :try_start_0
    iget-object v0, p0, LeY0;->O0:LCC;

    invoke-virtual {v0, p1}, LCC;->b(Landroidx/media3/common/Format;)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    const/16 v1, 0x1b58

    const/4 v2, 0x0

    invoke-virtual {p0, v0, p1, v2, v1}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object p1

    throw p1

    :cond_0
    return-void
.end method

.method public final g0(JJLJX0;Ljava/nio/ByteBuffer;IIIJZZLandroidx/media3/common/Format;)Z
    .locals 20

    move-object/from16 v1, p0

    move-object/from16 v0, p5

    move/from16 v2, p7

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, v1, LUX0;->A0:LTX0;

    iget-wide v4, v3, LTX0;->c:J

    sub-long v14, p10, v4

    iget-wide v10, v3, LTX0;->b:J

    iget-object v13, v1, LeY0;->K0:LBU;

    iget-object v3, v1, LeY0;->J0:LVm2;

    move-wide/from16 v6, p1

    move-wide/from16 v8, p3

    move-wide/from16 v4, p10

    move/from16 v12, p13

    invoke-virtual/range {v3 .. v13}, LVm2;->a(JJJJZLBU;)I

    move-result v3

    const/4 v6, 0x4

    if-ne v3, v6, :cond_1

    :cond_0
    :goto_0
    const/4 v6, 0x0

    goto/16 :goto_7

    :cond_1
    const/4 v13, 0x1

    if-eqz p12, :cond_2

    if-nez p13, :cond_2

    invoke-virtual {v1, v0, v2}, LeY0;->F0(LJX0;I)V

    return v13

    :cond_2
    iget-object v6, v1, LeY0;->R0:Landroid/view/Surface;

    iget-object v8, v1, LeY0;->S0:Llo1;

    const-wide/16 v9, 0x7530

    iget-object v11, v1, LeY0;->K0:LBU;

    if-ne v6, v8, :cond_3

    iget-object v6, v1, LeY0;->O0:LCC;

    if-nez v6, :cond_3

    iget-wide v3, v11, LBU;->a:J

    cmp-long v3, v3, v9

    if-gez v3, :cond_0

    invoke-virtual {v1, v0, v2}, LeY0;->F0(LJX0;I)V

    iget-wide v2, v11, LBU;->a:J

    invoke-virtual {v1, v2, v3}, LeY0;->H0(J)V

    return v13

    :cond_3
    iget-object v6, v1, LeY0;->O0:LCC;

    const-wide/16 v16, 0x3e8

    if-eqz v6, :cond_d

    move-wide/from16 v9, p1

    move/from16 p6, v13

    move-wide/from16 v13, p3

    :try_start_0
    invoke-virtual {v6, v9, v10, v13, v14}, LCC;->e(JJ)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v3, v1, LeY0;->O0:LCC;

    iget-object v6, v3, LCC;->p:LDC;

    iget-object v9, v6, LDC;->d:Lan2;

    invoke-virtual {v3}, LCC;->c()Z

    move-result v10

    invoke-static {v10}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget v10, v3, LCC;->b:I

    const/4 v11, -0x1

    if-eq v10, v11, :cond_4

    move/from16 v11, p6

    goto :goto_1

    :cond_4
    const/4 v11, 0x0

    :goto_1
    invoke-static {v11}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-wide v11, v3, LCC;->m:J

    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v15, v11, v13

    if-eqz v15, :cond_6

    iget v6, v6, LDC;->m:I

    if-nez v6, :cond_5

    iget-wide v7, v9, Lan2;->j:J

    cmp-long v15, v7, v13

    if-eqz v15, :cond_5

    cmp-long v7, v7, v11

    if-ltz v7, :cond_5

    invoke-virtual {v3}, LCC;->d()V

    iput-wide v13, v3, LCC;->m:J

    goto :goto_3

    :cond_5
    :goto_2
    move-wide v3, v13

    goto :goto_4

    :cond_6
    :goto_3
    iget-object v7, v3, LCC;->e:Landroidx/media3/common/VideoFrameProcessor;

    invoke-static {v7}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/media3/common/VideoFrameProcessor;

    invoke-interface {v7}, Landroidx/media3/common/VideoFrameProcessor;->getPendingInputFrameCount()I

    move-result v7

    if-lt v7, v10, :cond_7

    goto :goto_2

    :cond_7
    iget-object v7, v3, LCC;->e:Landroidx/media3/common/VideoFrameProcessor;

    invoke-static {v7}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/media3/common/VideoFrameProcessor;

    invoke-interface {v7}, Landroidx/media3/common/VideoFrameProcessor;->registerInputFrame()Z

    move-result v7

    if-nez v7, :cond_8

    goto :goto_2

    :cond_8
    iget-boolean v7, v3, LCC;->i:Z

    if-eqz v7, :cond_9

    iget-wide v7, v3, LCC;->h:J

    iget-object v9, v9, Lan2;->e:Landroidx/media3/common/util/TimedValueQueue;

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    invoke-virtual {v9, v4, v5, v7}, Landroidx/media3/common/util/TimedValueQueue;->add(JLjava/lang/Object;)V

    const/4 v6, 0x0

    iput-boolean v6, v3, LCC;->i:Z

    :cond_9
    iput-wide v4, v3, LCC;->k:J

    if-eqz p13, :cond_a

    iput-wide v4, v3, LCC;->j:J

    :cond_a
    mul-long v3, v4, v16

    :goto_4
    cmp-long v5, v3, v13

    if-nez v5, :cond_b

    goto/16 :goto_0

    :cond_b
    sget v5, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v6, 0x15

    if-lt v5, v6, :cond_c

    invoke-virtual {v1, v0, v2, v3, v4}, LeY0;->D0(LJX0;IJ)V

    return p6

    :cond_c
    invoke-virtual {v1, v0, v2}, LeY0;->C0(LJX0;I)V

    return p6

    :catch_0
    move-exception v0

    iget-object v2, v0, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;->a:Landroidx/media3/common/Format;

    const/16 v3, 0x1b59

    const/4 v6, 0x0

    invoke-virtual {v1, v0, v2, v6, v3}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object v0

    throw v0

    :cond_d
    move-wide/from16 p8, v9

    move/from16 p6, v13

    move-wide/from16 v18, v14

    if-eqz v3, :cond_17

    move/from16 v4, p6

    if-eq v3, v4, :cond_11

    const/4 v4, 0x2

    if-eq v3, v4, :cond_10

    const/4 v4, 0x3

    if-eq v3, v4, :cond_f

    const/4 v0, 0x5

    if-ne v3, v0, :cond_e

    goto/16 :goto_0

    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_f
    invoke-virtual {v1, v0, v2}, LeY0;->F0(LJX0;I)V

    iget-wide v2, v11, LBU;->a:J

    invoke-virtual {v1, v2, v3}, LeY0;->H0(J)V

    const/4 v4, 0x1

    return v4

    :cond_10
    const/4 v4, 0x1

    const-string v3, "dropVideoBuffer"

    invoke-static {v3}, Landroidx/media3/common/util/TraceUtil;->beginSection(Ljava/lang/String;)V

    const/4 v6, 0x0

    invoke-interface {v0, v2, v6}, LJX0;->l(IZ)V

    invoke-static {}, Landroidx/media3/common/util/TraceUtil;->endSection()V

    invoke-virtual {v1, v6, v4}, LeY0;->G0(II)V

    iget-wide v2, v11, LBU;->a:J

    invoke-virtual {v1, v2, v3}, LeY0;->H0(J)V

    return v4

    :cond_11
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJX0;

    iget-wide v9, v11, LBU;->b:J

    iget-wide v3, v11, LBU;->a:J

    sget v5, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v7, 0x15

    if-lt v5, v7, :cond_14

    iget-wide v5, v1, LeY0;->c1:J

    cmp-long v5, v9, v5

    if-nez v5, :cond_12

    invoke-virtual {v1, v0, v2}, LeY0;->F0(LJX0;I)V

    goto :goto_5

    :cond_12
    iget-object v6, v1, LeY0;->j1:LUm2;

    if-eqz v6, :cond_13

    iget-object v12, v1, LUX0;->M:Landroid/media/MediaFormat;

    move-object/from16 v11, p14

    move-wide/from16 v7, v18

    invoke-interface/range {v6 .. v12}, LUm2;->onVideoFrameAboutToBeRendered(JJLandroidx/media3/common/Format;Landroid/media/MediaFormat;)V

    :cond_13
    invoke-virtual {v1, v0, v2, v9, v10}, LeY0;->D0(LJX0;IJ)V

    :goto_5
    invoke-virtual {v1, v3, v4}, LeY0;->H0(J)V

    iput-wide v9, v1, LeY0;->c1:J

    const/4 v4, 0x1

    return v4

    :cond_14
    move-wide/from16 v7, v18

    cmp-long v5, v3, p8

    if-gez v5, :cond_0

    const-wide/16 v11, 0x2af8

    cmp-long v5, v3, v11

    if-lez v5, :cond_15

    const-wide/16 v11, 0x2710

    sub-long v11, v3, v11

    :try_start_1
    div-long v11, v11, v16

    invoke-static {v11, v12}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_6

    :catch_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    const/4 v6, 0x0

    return v6

    :cond_15
    :goto_6
    iget-object v6, v1, LeY0;->j1:LUm2;

    if-eqz v6, :cond_16

    iget-object v12, v1, LUX0;->M:Landroid/media/MediaFormat;

    move-object/from16 v11, p14

    invoke-interface/range {v6 .. v12}, LUm2;->onVideoFrameAboutToBeRendered(JJLandroidx/media3/common/Format;Landroid/media/MediaFormat;)V

    :cond_16
    invoke-virtual {v1, v0, v2}, LeY0;->C0(LJX0;I)V

    invoke-virtual {v1, v3, v4}, LeY0;->H0(J)V

    const/4 v4, 0x1

    return v4

    :goto_7
    return v6

    :cond_17
    const/16 v7, 0x15

    invoke-virtual {v1}, LIm;->m()Landroidx/media3/common/util/Clock;

    move-result-object v3

    invoke-interface {v3}, Landroidx/media3/common/util/Clock;->nanoTime()J

    move-result-wide v9

    iget-object v6, v1, LeY0;->j1:LUm2;

    if-eqz v6, :cond_18

    iget-object v12, v1, LUX0;->M:Landroid/media/MediaFormat;

    move v3, v7

    move-object v4, v11

    move-wide/from16 v7, v18

    move-object/from16 v11, p14

    invoke-interface/range {v6 .. v12}, LUm2;->onVideoFrameAboutToBeRendered(JJLandroidx/media3/common/Format;Landroid/media/MediaFormat;)V

    goto :goto_8

    :cond_18
    move v3, v7

    move-object v4, v11

    :goto_8
    sget v5, Landroidx/media3/common/util/Util;->SDK_INT:I

    if-lt v5, v3, :cond_19

    invoke-virtual {v1, v0, v2, v9, v10}, LeY0;->D0(LJX0;IJ)V

    goto :goto_9

    :cond_19
    invoke-virtual {v1, v0, v2}, LeY0;->C0(LJX0;I)V

    :goto_9
    iget-wide v2, v4, LBU;->a:J

    invoke-virtual {v1, v2, v3}, LeY0;->H0(J)V

    const/4 v4, 0x1

    return v4
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    const-string v0, "MediaCodecVideoRenderer"

    return-object v0
.end method

.method public final h(FF)V
    .locals 6

    invoke-super {p0, p1, p2}, LUX0;->h(FF)V

    iget-object p2, p0, LeY0;->O0:LCC;

    const-wide/16 v0, -0x1

    const-wide/16 v2, 0x0

    const/4 v4, 0x0

    if-eqz p2, :cond_2

    iget-object p2, p2, LCC;->p:LDC;

    iget-object p2, p2, LDC;->d:Lan2;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v5, 0x0

    cmpl-float v5, p1, v5

    if-lez v5, :cond_0

    const/4 v5, 0x1

    goto :goto_0

    :cond_0
    move v5, v4

    :goto_0
    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    iget-object p2, p2, Lan2;->b:LVm2;

    iget v5, p2, LVm2;->j:F

    cmpl-float v5, p1, v5

    if-nez v5, :cond_1

    goto :goto_1

    :cond_1
    iput p1, p2, LVm2;->j:F

    iget-object p2, p2, LVm2;->b:LZm2;

    iput p1, p2, LZm2;->i:F

    iput-wide v2, p2, LZm2;->m:J

    iput-wide v0, p2, LZm2;->p:J

    iput-wide v0, p2, LZm2;->n:J

    invoke-virtual {p2, v4}, LZm2;->d(Z)V

    return-void

    :cond_2
    iget-object p2, p0, LeY0;->J0:LVm2;

    iget v5, p2, LVm2;->j:F

    cmpl-float v5, p1, v5

    if-nez v5, :cond_3

    :goto_1
    return-void

    :cond_3
    iput p1, p2, LVm2;->j:F

    iget-object p2, p2, LVm2;->b:LZm2;

    iput p1, p2, LZm2;->i:F

    iput-wide v2, p2, LZm2;->m:J

    iput-wide v0, p2, LZm2;->p:J

    iput-wide v0, p2, LZm2;->n:J

    invoke-virtual {p2, v4}, LZm2;->d(Z)V

    return-void
.end method

.method public final handleMessage(ILjava/lang/Object;)V
    .locals 10

    iget-object v0, p0, LeY0;->J0:LVm2;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eq p1, v2, :cond_a

    const/4 v3, 0x7

    if-eq p1, v3, :cond_9

    const/16 v3, 0xa

    if-eq p1, v3, :cond_8

    const/16 v3, 0x10

    if-eq p1, v3, :cond_6

    const/4 v1, 0x4

    if-eq p1, v1, :cond_5

    const/4 v1, 0x5

    if-eq p1, v1, :cond_3

    const/16 v0, 0xd

    if-eq p1, v0, :cond_1

    const/16 v0, 0xe

    if-eq p1, v0, :cond_0

    const/16 v0, 0xb

    if-ne p1, v0, :cond_16

    check-cast p2, LSG1;

    iput-object p2, p0, LUX0;->F:LSG1;

    return-void

    :cond_0
    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/common/util/Size;

    invoke-virtual {p1}, Landroidx/media3/common/util/Size;->getWidth()I

    move-result p2

    if-eqz p2, :cond_16

    invoke-virtual {p1}, Landroidx/media3/common/util/Size;->getHeight()I

    move-result p2

    if-eqz p2, :cond_16

    iput-object p1, p0, LeY0;->T0:Landroidx/media3/common/util/Size;

    iget-object p2, p0, LeY0;->O0:LCC;

    if-eqz p2, :cond_16

    iget-object v0, p0, LeY0;->R0:Landroid/view/Surface;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/Surface;

    invoke-virtual {p2, v0, p1}, LCC;->f(Landroid/view/Surface;Landroidx/media3/common/util/Size;)V

    return-void

    :cond_1
    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    iput-object p1, p0, LeY0;->Q0:Ljava/util/List;

    iget-object p2, p0, LeY0;->O0:LCC;

    if-eqz p2, :cond_16

    iget-object v0, p2, LCC;->c:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    goto/16 :goto_4

    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {p2}, LCC;->d()V

    return-void

    :cond_3
    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iget-object p2, v0, LVm2;->b:LZm2;

    iget v0, p2, LZm2;->j:I

    if-ne v0, p1, :cond_4

    goto/16 :goto_4

    :cond_4
    iput p1, p2, LZm2;->j:I

    invoke-virtual {p2, v2}, LZm2;->d(Z)V

    return-void

    :cond_5
    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, LeY0;->V0:I

    iget-object p2, p0, LUX0;->K:LJX0;

    if-eqz p2, :cond_16

    invoke-interface {p2, p1}, LJX0;->setVideoScalingMode(I)V

    return-void

    :cond_6
    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, LeY0;->f1:I

    iget-object p1, p0, LUX0;->K:LJX0;

    if-nez p1, :cond_7

    goto/16 :goto_4

    :cond_7
    sget p2, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v0, 0x23

    if-lt p2, v0, :cond_16

    new-instance p2, Landroid/os/Bundle;

    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    iget v0, p0, LeY0;->f1:I

    neg-int v0, v0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    const-string v1, "importance"

    invoke-virtual {p2, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    invoke-interface {p1, p2}, LJX0;->b(Landroid/os/Bundle;)V

    return-void

    :cond_8
    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iget p2, p0, LeY0;->h1:I

    if-eq p2, p1, :cond_16

    iput p1, p0, LeY0;->h1:I

    iget-boolean p1, p0, LeY0;->g1:Z

    if-eqz p1, :cond_16

    invoke-virtual {p0}, LUX0;->i0()V

    return-void

    :cond_9
    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LUm2;

    iput-object p1, p0, LeY0;->j1:LUm2;

    iget-object p2, p0, LeY0;->O0:LCC;

    if-eqz p2, :cond_16

    iget-object p2, p2, LCC;->p:LDC;

    iput-object p1, p2, LDC;->i:LUm2;

    return-void

    :cond_a
    instance-of p1, p2, Landroid/view/Surface;

    const/4 v3, 0x0

    if-eqz p1, :cond_b

    check-cast p2, Landroid/view/Surface;

    goto :goto_0

    :cond_b
    move-object p2, v3

    :goto_0
    if-nez p2, :cond_d

    iget-object p1, p0, LeY0;->S0:Llo1;

    if-eqz p1, :cond_c

    move-object p2, p1

    goto :goto_1

    :cond_c
    iget-object p1, p0, LUX0;->R:LNX0;

    if-eqz p1, :cond_d

    invoke-virtual {p0, p1}, LeY0;->E0(LNX0;)Z

    move-result v4

    if-eqz v4, :cond_d

    iget-object p2, p0, LeY0;->E0:Landroid/content/Context;

    iget-boolean p1, p1, LNX0;->f:Z

    invoke-static {p2, p1}, Llo1;->b(Landroid/content/Context;Z)Llo1;

    move-result-object p2

    iput-object p2, p0, LeY0;->S0:Llo1;

    :cond_d
    :goto_1
    iget-object p1, p0, LeY0;->R0:Landroid/view/Surface;

    iget-object v5, p0, LeY0;->G0:LhJ1;

    if-eq p1, p2, :cond_14

    iput-object p2, p0, LeY0;->R0:Landroid/view/Surface;

    iget-object p1, p0, LeY0;->O0:LCC;

    if-nez p1, :cond_e

    invoke-virtual {v0, p2}, LVm2;->g(Landroid/view/Surface;)V

    :cond_e
    iput-boolean v1, p0, LeY0;->U0:Z

    iget p1, p0, LIm;->h:I

    iget-object v1, p0, LUX0;->K:LJX0;

    if-eqz v1, :cond_10

    iget-object v4, p0, LeY0;->O0:LCC;

    if-nez v4, :cond_10

    sget v4, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v6, 0x17

    if-lt v4, v6, :cond_f

    if-eqz p2, :cond_f

    iget-boolean v4, p0, LeY0;->M0:Z

    if-nez v4, :cond_f

    invoke-interface {v1, p2}, LJX0;->h(Landroid/view/Surface;)V

    goto :goto_2

    :cond_f
    invoke-virtual {p0}, LUX0;->i0()V

    invoke-virtual {p0}, LUX0;->T()V

    :cond_10
    :goto_2
    if-eqz p2, :cond_12

    iget-object v1, p0, LeY0;->S0:Llo1;

    if-eq p2, v1, :cond_12

    iget-object p2, p0, LeY0;->e1:Landroidx/media3/common/VideoSize;

    if-eqz p2, :cond_11

    invoke-virtual {v5, p2}, LhJ1;->m(Landroidx/media3/common/VideoSize;)V

    :cond_11
    const/4 p2, 0x2

    if-ne p1, p2, :cond_13

    iput-boolean v2, v0, LVm2;->i:Z

    iget-object p1, v0, LVm2;->k:Landroidx/media3/common/util/Clock;

    invoke-interface {p1}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide p1

    const-wide/16 v1, 0x1388

    add-long/2addr p1, v1

    iput-wide p1, v0, LVm2;->h:J

    goto :goto_3

    :cond_12
    iput-object v3, p0, LeY0;->e1:Landroidx/media3/common/VideoSize;

    iget-object p1, p0, LeY0;->O0:LCC;

    if-eqz p1, :cond_13

    iget-object p1, p1, LCC;->p:LDC;

    sget-object p2, Landroidx/media3/common/util/Size;->UNKNOWN:Landroidx/media3/common/util/Size;

    invoke-virtual {p2}, Landroidx/media3/common/util/Size;->getWidth()I

    move-result v0

    invoke-virtual {p2}, Landroidx/media3/common/util/Size;->getHeight()I

    move-result p2

    invoke-virtual {p1, v3, v0, p2}, LDC;->a(Landroid/view/Surface;II)V

    iput-object v3, p1, LDC;->l:Landroid/util/Pair;

    :cond_13
    :goto_3
    invoke-virtual {p0}, LeY0;->A0()V

    return-void

    :cond_14
    if-eqz p2, :cond_16

    iget-object p1, p0, LeY0;->S0:Llo1;

    if-eq p2, p1, :cond_16

    iget-object p1, p0, LeY0;->e1:Landroidx/media3/common/VideoSize;

    if-eqz p1, :cond_15

    invoke-virtual {v5, p1}, LhJ1;->m(Landroidx/media3/common/VideoSize;)V

    :cond_15
    iget-object v6, p0, LeY0;->R0:Landroid/view/Surface;

    if-eqz v6, :cond_16

    iget-boolean p1, p0, LeY0;->U0:Z

    if-eqz p1, :cond_16

    iget-object p1, v5, LhJ1;->a:Ljava/lang/Object;

    check-cast p1, Landroid/os/Handler;

    if-eqz p1, :cond_16

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v7

    new-instance v4, Lcn2;

    const/4 v9, 0x0

    invoke-direct/range {v4 .. v9}, Lcn2;-><init>(Ljava/lang/Object;Ljava/lang/Object;JI)V

    invoke-virtual {p1, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_16
    :goto_4
    return-void
.end method

.method public final isEnded()Z
    .locals 7

    iget-boolean v0, p0, LUX0;->v0:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LeY0;->O0:LCC;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LCC;->c()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-wide v1, v0, LCC;->j:J

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v5, v1, v3

    if-eqz v5, :cond_1

    iget-object v0, v0, LCC;->p:LDC;

    iget v5, v0, LDC;->m:I

    if-nez v5, :cond_1

    iget-object v0, v0, LDC;->d:Lan2;

    iget-wide v5, v0, Lan2;->j:J

    cmp-long v0, v5, v3

    if-eqz v0, :cond_1

    cmp-long v0, v5, v1

    if-ltz v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final isReady()Z
    .locals 4

    invoke-super {p0}, LUX0;->isReady()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    iget-object v0, p0, LeY0;->O0:LCC;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LCC;->c()Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v0, v0, LCC;->p:LDC;

    iget v2, v0, LDC;->m:I

    if-nez v2, :cond_1

    iget-object v0, v0, LDC;->d:Lan2;

    iget-object v0, v0, Lan2;->b:LVm2;

    invoke-virtual {v0, v1}, LVm2;->b(Z)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    move v0, v1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_4

    iget-object v2, p0, LeY0;->S0:Llo1;

    if-eqz v2, :cond_2

    iget-object v3, p0, LeY0;->R0:Landroid/view/Surface;

    if-eq v3, v2, :cond_3

    :cond_2
    iget-object v2, p0, LUX0;->K:LJX0;

    if-eqz v2, :cond_3

    iget-boolean v2, p0, LeY0;->g1:Z

    if-eqz v2, :cond_4

    :cond_3
    return v1

    :cond_4
    iget-object v1, p0, LeY0;->J0:LVm2;

    invoke-virtual {v1, v0}, LVm2;->b(Z)Z

    move-result v0

    return v0
.end method

.method public final j(JJ)V
    .locals 1

    invoke-super {p0, p1, p2, p3, p4}, LUX0;->j(JJ)V

    iget-object v0, p0, LeY0;->O0:LCC;

    if-eqz v0, :cond_0

    :try_start_0
    invoke-virtual {v0, p1, p2, p3, p4}, LCC;->e(JJ)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const/16 p2, 0x1b59

    const/4 p3, 0x0

    iget-object p4, p1, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;->a:Landroidx/media3/common/Format;

    invoke-virtual {p0, p1, p4, p3, p2}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object p1

    throw p1

    :cond_0
    return-void
.end method

.method public final k0()V
    .locals 1

    invoke-super {p0}, LUX0;->k0()V

    const/4 v0, 0x0

    iput v0, p0, LeY0;->Z0:I

    return-void
.end method

.method public final o0(LNX0;)Z
    .locals 1

    iget-object v0, p0, LeY0;->R0:Landroid/view/Surface;

    if-nez v0, :cond_1

    invoke-virtual {p0, p1}, LeY0;->E0(LNX0;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public final p()V
    .locals 6

    iget-object v0, p0, LeY0;->G0:LhJ1;

    const/4 v1, 0x0

    iput-object v1, p0, LeY0;->e1:Landroidx/media3/common/VideoSize;

    iget-object v2, p0, LeY0;->O0:LCC;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    iget-object v2, v2, LCC;->p:LDC;

    iget-object v2, v2, LDC;->c:LVm2;

    invoke-virtual {v2, v3}, LVm2;->c(I)V

    goto :goto_0

    :cond_0
    iget-object v2, p0, LeY0;->J0:LVm2;

    invoke-virtual {v2, v3}, LVm2;->c(I)V

    :goto_0
    invoke-virtual {p0}, LeY0;->A0()V

    iput-boolean v3, p0, LeY0;->U0:Z

    iput-object v1, p0, LeY0;->i1:LdY0;

    :try_start_0
    invoke-super {p0}, LUX0;->p()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v1, p0, LUX0;->z0:LIM;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    monitor-enter v1

    monitor-exit v1

    iget-object v2, v0, LhJ1;->a:Ljava/lang/Object;

    check-cast v2, Landroid/os/Handler;

    if-eqz v2, :cond_1

    new-instance v3, Ldn2;

    const/4 v4, 0x1

    invoke-direct {v3, v0, v1, v4}, Ldn2;-><init>(LhJ1;LIM;I)V

    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_1
    sget-object v1, Landroidx/media3/common/VideoSize;->UNKNOWN:Landroidx/media3/common/VideoSize;

    invoke-virtual {v0, v1}, LhJ1;->m(Landroidx/media3/common/VideoSize;)V

    return-void

    :catchall_0
    move-exception v1

    iget-object v2, p0, LUX0;->z0:LIM;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    monitor-enter v2

    monitor-exit v2

    iget-object v3, v0, LhJ1;->a:Ljava/lang/Object;

    check-cast v3, Landroid/os/Handler;

    if-eqz v3, :cond_2

    new-instance v4, Ldn2;

    const/4 v5, 0x1

    invoke-direct {v4, v0, v2, v5}, Ldn2;-><init>(LhJ1;LIM;I)V

    invoke-virtual {v3, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_2
    sget-object v2, Landroidx/media3/common/VideoSize;->UNKNOWN:Landroidx/media3/common/VideoSize;

    invoke-virtual {v0, v2}, LhJ1;->m(Landroidx/media3/common/VideoSize;)V

    throw v1
.end method

.method public final q(ZZ)V
    .locals 6

    new-instance p1, LIM;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUX0;->z0:LIM;

    invoke-virtual {p0}, LIm;->n()LVG1;

    move-result-object p1

    iget-boolean p1, p1, LVG1;->b:Z

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p1, :cond_1

    iget v2, p0, LeY0;->h1:I

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    move v2, v0

    goto :goto_1

    :cond_1
    :goto_0
    move v2, v1

    :goto_1
    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-boolean v2, p0, LeY0;->g1:Z

    if-eq v2, p1, :cond_2

    iput-boolean p1, p0, LeY0;->g1:Z

    invoke-virtual {p0}, LUX0;->i0()V

    :cond_2
    iget-object p1, p0, LUX0;->z0:LIM;

    iget-object v2, p0, LeY0;->G0:LhJ1;

    iget-object v3, v2, LhJ1;->a:Ljava/lang/Object;

    check-cast v3, Landroid/os/Handler;

    if-eqz v3, :cond_3

    new-instance v4, Ldn2;

    const/4 v5, 0x0

    invoke-direct {v4, v2, p1, v5}, Ldn2;-><init>(LhJ1;LIM;I)V

    invoke-virtual {v3, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_3
    iget-boolean p1, p0, LeY0;->P0:Z

    iget-object v2, p0, LeY0;->J0:LVm2;

    if-nez p1, :cond_8

    iget-object p1, p0, LeY0;->Q0:Ljava/util/List;

    if-nez p1, :cond_4

    iget-boolean p1, p0, LeY0;->F0:Z

    if-nez p1, :cond_7

    :cond_4
    iget-object p1, p0, LeY0;->O0:LCC;

    if-nez p1, :cond_7

    new-instance p1, LvC;

    iget-object v3, p0, LeY0;->E0:Landroid/content/Context;

    invoke-direct {p1, v3, v2}, LvC;-><init>(Landroid/content/Context;LVm2;)V

    invoke-virtual {p0}, LIm;->m()Landroidx/media3/common/util/Clock;

    move-result-object v3

    iput-object v3, p1, LvC;->e:Landroidx/media3/common/util/Clock;

    iget-boolean v3, p1, LvC;->f:Z

    xor-int/2addr v3, v1

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v3, p1, LvC;->d:LAC;

    if-nez v3, :cond_6

    iget-object v3, p1, LvC;->c:LzC;

    if-nez v3, :cond_5

    new-instance v3, LzC;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iput-object v3, p1, LvC;->c:LzC;

    :cond_5
    new-instance v3, LAC;

    iget-object v4, p1, LvC;->c:LzC;

    invoke-direct {v3, v4}, LAC;-><init>(Landroidx/media3/common/VideoFrameProcessor$Factory;)V

    iput-object v3, p1, LvC;->d:LAC;

    :cond_6
    new-instance v3, LDC;

    invoke-direct {v3, p1}, LDC;-><init>(LvC;)V

    iput-boolean v1, p1, LvC;->f:Z

    iget-object p1, v3, LDC;->b:LCC;

    iput-object p1, p0, LeY0;->O0:LCC;

    :cond_7
    iput-boolean v1, p0, LeY0;->P0:Z

    :cond_8
    iget-object p1, p0, LeY0;->O0:LCC;

    if-eqz p1, :cond_f

    new-instance v2, LQ71;

    invoke-direct {v2, p0}, LQ71;-><init>(Ljava/lang/Object;)V

    iput-object v2, p1, LCC;->n:Lfn2;

    sget-object v2, LWT;->a:LWT;

    iput-object v2, p1, LCC;->o:Ljava/util/concurrent/Executor;

    iget-object v2, p0, LeY0;->j1:LUm2;

    if-eqz v2, :cond_9

    iget-object p1, p1, LCC;->p:LDC;

    iput-object v2, p1, LDC;->i:LUm2;

    :cond_9
    iget-object p1, p0, LeY0;->R0:Landroid/view/Surface;

    if-eqz p1, :cond_a

    iget-object p1, p0, LeY0;->T0:Landroidx/media3/common/util/Size;

    sget-object v2, Landroidx/media3/common/util/Size;->UNKNOWN:Landroidx/media3/common/util/Size;

    invoke-virtual {p1, v2}, Landroidx/media3/common/util/Size;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_a

    iget-object p1, p0, LeY0;->O0:LCC;

    iget-object v2, p0, LeY0;->R0:Landroid/view/Surface;

    iget-object v3, p0, LeY0;->T0:Landroidx/media3/common/util/Size;

    invoke-virtual {p1, v2, v3}, LCC;->f(Landroid/view/Surface;Landroidx/media3/common/util/Size;)V

    :cond_a
    iget-object p1, p0, LeY0;->O0:LCC;

    iget v2, p0, LUX0;->I:F

    iget-object p1, p1, LCC;->p:LDC;

    iget-object p1, p1, LDC;->d:Lan2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v3, 0x0

    cmpl-float v3, v2, v3

    if-lez v3, :cond_b

    goto :goto_2

    :cond_b
    move v1, v0

    :goto_2
    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    iget-object p1, p1, Lan2;->b:LVm2;

    iget v1, p1, LVm2;->j:F

    cmpl-float v1, v2, v1

    if-nez v1, :cond_c

    goto :goto_3

    :cond_c
    iput v2, p1, LVm2;->j:F

    iget-object p1, p1, LVm2;->b:LZm2;

    iput v2, p1, LZm2;->i:F

    const-wide/16 v1, 0x0

    iput-wide v1, p1, LZm2;->m:J

    const-wide/16 v1, -0x1

    iput-wide v1, p1, LZm2;->p:J

    iput-wide v1, p1, LZm2;->n:J

    invoke-virtual {p1, v0}, LZm2;->d(Z)V

    :goto_3
    iget-object p1, p0, LeY0;->Q0:Ljava/util/List;

    if-eqz p1, :cond_e

    iget-object v0, p0, LeY0;->O0:LCC;

    iget-object v1, v0, LCC;->c:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d

    goto :goto_4

    :cond_d
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v0}, LCC;->d()V

    :cond_e
    :goto_4
    iget-object p1, p0, LeY0;->O0:LCC;

    iget-object p1, p1, LCC;->p:LDC;

    iget-object p1, p1, LDC;->c:LVm2;

    iput p2, p1, LVm2;->d:I

    return-void

    :cond_f
    invoke-virtual {p0}, LIm;->m()Landroidx/media3/common/util/Clock;

    move-result-object p1

    iput-object p1, v2, LVm2;->k:Landroidx/media3/common/util/Clock;

    iput p2, v2, LVm2;->d:I

    return-void
.end method

.method public final q0(LVX0;Landroidx/media3/common/Format;)I
    .locals 12

    iget-object v0, p2, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v0}, Landroidx/media3/common/MimeTypes;->isVideo(Ljava/lang/String;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    invoke-static {v1, v1, v1, v1}, LUG1;->c(IIII)I

    move-result p1

    return p1

    :cond_0
    iget-object v0, p2, Landroidx/media3/common/Format;->drmInitData:Landroidx/media3/common/DrmInitData;

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    move v0, v2

    goto :goto_0

    :cond_1
    move v0, v1

    :goto_0
    iget-object v3, p0, LeY0;->E0:Landroid/content/Context;

    invoke-static {v3, p1, p2, v0, v1}, LeY0;->w0(Landroid/content/Context;LVX0;Landroidx/media3/common/Format;ZZ)Ljava/util/List;

    move-result-object v4

    if-eqz v0, :cond_2

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-static {v3, p1, p2, v1, v1}, LeY0;->w0(Landroid/content/Context;LVX0;Landroidx/media3/common/Format;ZZ)Ljava/util/List;

    move-result-object v4

    :cond_2
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-static {v2, v1, v1, v1}, LUG1;->c(IIII)I

    move-result p1

    return p1

    :cond_3
    iget v5, p2, Landroidx/media3/common/Format;->cryptoType:I

    if-eqz v5, :cond_5

    const/4 v6, 0x2

    if-ne v5, v6, :cond_4

    goto :goto_1

    :cond_4
    invoke-static {v6, v1, v1, v1}, LUG1;->c(IIII)I

    move-result p1

    return p1

    :cond_5
    :goto_1
    invoke-interface {v4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LNX0;

    invoke-virtual {v5, p2}, LNX0;->d(Landroidx/media3/common/Format;)Z

    move-result v6

    if-nez v6, :cond_7

    move v7, v2

    :goto_2
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v8

    if-ge v7, v8, :cond_7

    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LNX0;

    invoke-virtual {v8, p2}, LNX0;->d(Landroidx/media3/common/Format;)Z

    move-result v9

    if-eqz v9, :cond_6

    move v4, v1

    move v6, v2

    move-object v5, v8

    goto :goto_3

    :cond_6
    add-int/lit8 v7, v7, 0x1

    goto :goto_2

    :cond_7
    move v4, v2

    :goto_3
    const/4 v7, 0x3

    if-eqz v6, :cond_8

    const/4 v8, 0x4

    goto :goto_4

    :cond_8
    move v8, v7

    :goto_4
    invoke-virtual {v5, p2}, LNX0;->e(Landroidx/media3/common/Format;)Z

    move-result v9

    if-eqz v9, :cond_9

    const/16 v9, 0x10

    goto :goto_5

    :cond_9
    const/16 v9, 0x8

    :goto_5
    iget-boolean v5, v5, LNX0;->g:Z

    if-eqz v5, :cond_a

    const/16 v5, 0x40

    goto :goto_6

    :cond_a
    move v5, v1

    :goto_6
    if-eqz v4, :cond_b

    const/16 v4, 0x80

    goto :goto_7

    :cond_b
    move v4, v1

    :goto_7
    sget v10, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v11, 0x1a

    if-lt v10, v11, :cond_c

    const-string v10, "video/dolby-vision"

    iget-object v11, p2, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_c

    invoke-static {v3}, LbY0;->a(Landroid/content/Context;)Z

    move-result v10

    if-nez v10, :cond_c

    const/16 v4, 0x100

    :cond_c
    if-eqz v6, :cond_d

    invoke-static {v3, p1, p2, v0, v2}, LeY0;->w0(Landroid/content/Context;LVX0;Landroidx/media3/common/Format;ZZ)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_d

    sget-object v0, LaY0;->a:Ljava/util/regex/Pattern;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance p1, LWX0;

    invoke-direct {p1, p2, v1}, LWX0;-><init>(Ljava/lang/Object;I)V

    new-instance v2, LNA;

    invoke-direct {v2, p1, v7}, LNA;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LNX0;

    invoke-virtual {p1, p2}, LNX0;->d(Landroidx/media3/common/Format;)Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-virtual {p1, p2}, LNX0;->e(Landroidx/media3/common/Format;)Z

    move-result p1

    if-eqz p1, :cond_d

    const/16 v1, 0x20

    :cond_d
    or-int p1, v8, v9

    or-int/2addr p1, v1

    or-int/2addr p1, v5

    or-int/2addr p1, v4

    return p1
.end method

.method public final r(JZ)V
    .locals 8

    iget-object v0, p0, LeY0;->O0:LCC;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0, v1}, LCC;->a(Z)V

    iget-object v0, p0, LeY0;->O0:LCC;

    iget-object v3, p0, LUX0;->A0:LTX0;

    iget-wide v3, v3, LTX0;->c:J

    iget-boolean v5, v0, LCC;->i:Z

    iget-wide v6, v0, LCC;->h:J

    cmp-long v6, v6, v3

    if-nez v6, :cond_0

    move v6, v2

    goto :goto_0

    :cond_0
    move v6, v1

    :goto_0
    or-int/2addr v5, v6

    iput-boolean v5, v0, LCC;->i:Z

    iput-wide v3, v0, LCC;->h:J

    :cond_1
    invoke-super {p0, p1, p2, p3}, LUX0;->r(JZ)V

    iget-object p1, p0, LeY0;->O0:LCC;

    iget-object p2, p0, LeY0;->J0:LVm2;

    if-nez p1, :cond_2

    iget-object p1, p2, LVm2;->b:LZm2;

    const-wide/16 v3, 0x0

    iput-wide v3, p1, LZm2;->m:J

    const-wide/16 v3, -0x1

    iput-wide v3, p1, LZm2;->p:J

    iput-wide v3, p1, LZm2;->n:J

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v3, p2, LVm2;->g:J

    iput-wide v3, p2, LVm2;->e:J

    invoke-virtual {p2, v1}, LVm2;->c(I)V

    iput-wide v3, p2, LVm2;->h:J

    :cond_2
    if-eqz p3, :cond_3

    iput-boolean v2, p2, LVm2;->i:Z

    iget-object p1, p2, LVm2;->k:Landroidx/media3/common/util/Clock;

    invoke-interface {p1}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v0

    const-wide/16 v3, 0x1388

    add-long/2addr v0, v3

    iput-wide v0, p2, LVm2;->h:J

    :cond_3
    invoke-virtual {p0}, LeY0;->A0()V

    iput v2, p0, LeY0;->Y0:I

    return-void
.end method

.method public final s()V
    .locals 4

    iget-object v0, p0, LeY0;->O0:LCC;

    if-eqz v0, :cond_3

    iget-boolean v1, p0, LeY0;->F0:Z

    if-eqz v1, :cond_3

    iget-object v0, v0, LCC;->p:LDC;

    iget v1, v0, LDC;->n:I

    const/4 v2, 0x2

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, v0, LDC;->j:Landroidx/media3/common/util/HandlerWrapper;

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    invoke-interface {v1, v3}, Landroidx/media3/common/util/HandlerWrapper;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    :cond_1
    iget-object v1, v0, LDC;->k:Landroidx/media3/common/PreviewingVideoGraph;

    if-eqz v1, :cond_2

    invoke-interface {v1}, Landroidx/media3/common/VideoGraph;->release()V

    :cond_2
    iput-object v3, v0, LDC;->l:Landroid/util/Pair;

    iput v2, v0, LDC;->n:I

    :cond_3
    :goto_0
    return-void
.end method

.method public final t()V
    .locals 4

    const/4 v0, 0x0

    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {p0}, LUX0;->D()V

    invoke-virtual {p0}, LUX0;->i0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v2, p0, LUX0;->E:LoX;

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v2, v1}, LoX;->d(LrX;)V

    :goto_0
    iput-object v1, p0, LUX0;->E:LoX;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iput-boolean v0, p0, LeY0;->P0:Z

    iget-object v0, p0, LeY0;->S0:Llo1;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LeY0;->B0()V

    :cond_1
    return-void

    :catchall_0
    move-exception v1

    goto :goto_1

    :catchall_1
    move-exception v2

    :try_start_2
    iget-object v3, p0, LUX0;->E:LoX;

    if-eqz v3, :cond_2

    invoke-interface {v3, v1}, LoX;->d(LrX;)V

    :cond_2
    iput-object v1, p0, LUX0;->E:LoX;

    throw v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_1
    iput-boolean v0, p0, LeY0;->P0:Z

    iget-object v0, p0, LeY0;->S0:Llo1;

    if-eqz v0, :cond_3

    invoke-virtual {p0}, LeY0;->B0()V

    :cond_3
    throw v1
.end method

.method public final u()V
    .locals 3

    const/4 v0, 0x0

    iput v0, p0, LeY0;->X0:I

    invoke-virtual {p0}, LIm;->m()Landroidx/media3/common/util/Clock;

    move-result-object v1

    invoke-interface {v1}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v1

    iput-wide v1, p0, LeY0;->W0:J

    const-wide/16 v1, 0x0

    iput-wide v1, p0, LeY0;->a1:J

    iput v0, p0, LeY0;->b1:I

    iget-object v0, p0, LeY0;->O0:LCC;

    if-eqz v0, :cond_0

    iget-object v0, v0, LCC;->p:LDC;

    iget-object v0, v0, LDC;->c:LVm2;

    invoke-virtual {v0}, LVm2;->d()V

    return-void

    :cond_0
    iget-object v0, p0, LeY0;->J0:LVm2;

    invoke-virtual {v0}, LVm2;->d()V

    return-void
.end method

.method public final v()V
    .locals 7

    invoke-virtual {p0}, LeY0;->y0()V

    iget v2, p0, LeY0;->b1:I

    if-eqz v2, :cond_1

    iget-wide v4, p0, LeY0;->a1:J

    iget-object v1, p0, LeY0;->G0:LhJ1;

    iget-object v0, v1, LhJ1;->a:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, Landroid/os/Handler;

    if-eqz v6, :cond_0

    new-instance v0, Lbn2;

    const/4 v3, 0x1

    invoke-direct/range {v0 .. v5}, Lbn2;-><init>(Ljava/lang/Object;IIJ)V

    invoke-virtual {v6, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    const-wide/16 v0, 0x0

    iput-wide v0, p0, LeY0;->a1:J

    const/4 v0, 0x0

    iput v0, p0, LeY0;->b1:I

    :cond_1
    iget-object v0, p0, LeY0;->O0:LCC;

    if-eqz v0, :cond_2

    iget-object v0, v0, LCC;->p:LDC;

    iget-object v0, v0, LDC;->c:LVm2;

    invoke-virtual {v0}, LVm2;->e()V

    return-void

    :cond_2
    iget-object v0, p0, LeY0;->J0:LVm2;

    invoke-virtual {v0}, LVm2;->e()V

    return-void
.end method

.method public final y0()V
    .locals 8

    iget v0, p0, LeY0;->X0:I

    if-lez v0, :cond_1

    invoke-virtual {p0}, LIm;->m()Landroidx/media3/common/util/Clock;

    move-result-object v0

    invoke-interface {v0}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v0

    iget-wide v2, p0, LeY0;->W0:J

    sub-long v2, v0, v2

    iget v4, p0, LeY0;->X0:I

    iget-object v5, p0, LeY0;->G0:LhJ1;

    iget-object v6, v5, LhJ1;->a:Ljava/lang/Object;

    check-cast v6, Landroid/os/Handler;

    if-eqz v6, :cond_0

    new-instance v7, Lbn2;

    invoke-direct {v7, v5, v4, v2, v3}, Lbn2;-><init>(LhJ1;IJ)V

    invoke-virtual {v6, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    const/4 v2, 0x0

    iput v2, p0, LeY0;->X0:I

    iput-wide v0, p0, LeY0;->W0:J

    :cond_1
    return-void
.end method

.method public final z0(Landroidx/media3/common/VideoSize;)V
    .locals 1

    sget-object v0, Landroidx/media3/common/VideoSize;->UNKNOWN:Landroidx/media3/common/VideoSize;

    invoke-virtual {p1, v0}, Landroidx/media3/common/VideoSize;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, LeY0;->e1:Landroidx/media3/common/VideoSize;

    invoke-virtual {p1, v0}, Landroidx/media3/common/VideoSize;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iput-object p1, p0, LeY0;->e1:Landroidx/media3/common/VideoSize;

    iget-object v0, p0, LeY0;->G0:LhJ1;

    invoke-virtual {v0, p1}, LhJ1;->m(Landroidx/media3/common/VideoSize;)V

    :cond_0
    return-void
.end method
