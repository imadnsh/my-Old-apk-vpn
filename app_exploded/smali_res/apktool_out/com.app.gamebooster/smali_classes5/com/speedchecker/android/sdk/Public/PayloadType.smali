.class public final enum Lcom/speedchecker/android/sdk/Public/PayloadType;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/speedchecker/android/sdk/Public/PayloadType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum DVI4_16:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum DVI4_8:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum G722:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum G723_1:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum G723_2:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum G726_16:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum G726_24:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum G726_32:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum G726_40:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum G729:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum GSM:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum L16_2:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum LPC:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum OPUS_FB:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum OPUS_NB:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum OPUS_WB:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum PCMA:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum PCMU:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum SILK_MB:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum SILK_NB:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum SILK_SWB:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum SILK_WB:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field public static final enum UNKNOWN:Lcom/speedchecker/android/sdk/Public/PayloadType;


# instance fields
.field protected final bitsPerSample:F

.field protected final channels:I

.field protected final delayMs:I

.field protected final sampleRate:I

.field protected final value:I


# direct methods
.method private static synthetic $values()[Lcom/speedchecker/android/sdk/Public/PayloadType;
    .locals 24

    sget-object v1, Lcom/speedchecker/android/sdk/Public/PayloadType;->UNKNOWN:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v2, Lcom/speedchecker/android/sdk/Public/PayloadType;->PCMU:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v3, Lcom/speedchecker/android/sdk/Public/PayloadType;->GSM:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v4, Lcom/speedchecker/android/sdk/Public/PayloadType;->G723_1:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v5, Lcom/speedchecker/android/sdk/Public/PayloadType;->G723_2:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v6, Lcom/speedchecker/android/sdk/Public/PayloadType;->DVI4_8:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v7, Lcom/speedchecker/android/sdk/Public/PayloadType;->DVI4_16:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v8, Lcom/speedchecker/android/sdk/Public/PayloadType;->LPC:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v9, Lcom/speedchecker/android/sdk/Public/PayloadType;->PCMA:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v10, Lcom/speedchecker/android/sdk/Public/PayloadType;->G722:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v11, Lcom/speedchecker/android/sdk/Public/PayloadType;->L16_2:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v12, Lcom/speedchecker/android/sdk/Public/PayloadType;->G729:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v13, Lcom/speedchecker/android/sdk/Public/PayloadType;->G726_40:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v14, Lcom/speedchecker/android/sdk/Public/PayloadType;->G726_32:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v15, Lcom/speedchecker/android/sdk/Public/PayloadType;->G726_24:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v16, Lcom/speedchecker/android/sdk/Public/PayloadType;->G726_16:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v17, Lcom/speedchecker/android/sdk/Public/PayloadType;->OPUS_NB:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v18, Lcom/speedchecker/android/sdk/Public/PayloadType;->OPUS_WB:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v19, Lcom/speedchecker/android/sdk/Public/PayloadType;->OPUS_FB:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v20, Lcom/speedchecker/android/sdk/Public/PayloadType;->SILK_NB:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v21, Lcom/speedchecker/android/sdk/Public/PayloadType;->SILK_MB:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v22, Lcom/speedchecker/android/sdk/Public/PayloadType;->SILK_WB:Lcom/speedchecker/android/sdk/Public/PayloadType;

    sget-object v23, Lcom/speedchecker/android/sdk/Public/PayloadType;->SILK_SWB:Lcom/speedchecker/android/sdk/Public/PayloadType;

    filled-new-array/range {v1 .. v23}, [Lcom/speedchecker/android/sdk/Public/PayloadType;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 16

    new-instance v0, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/4 v6, -0x1

    const/4 v7, -0x1

    const-string v1, "UNKNOWN"

    const/4 v2, 0x0

    const/4 v3, -0x1

    const/4 v4, -0x1

    const/high16 v5, -0x40800000    # -1.0f

    invoke-direct/range {v0 .. v7}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v0, Lcom/speedchecker/android/sdk/Public/PayloadType;->UNKNOWN:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v1, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v7, 0x14

    const/4 v8, 0x1

    const-string v2, "PCMU"

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/16 v5, 0x1f40

    const/high16 v6, 0x41000000    # 8.0f

    invoke-direct/range {v1 .. v8}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v1, Lcom/speedchecker/android/sdk/Public/PayloadType;->PCMU:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v2, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v8, 0x14

    const/4 v9, 0x1

    const-string v3, "GSM"

    const/4 v4, 0x2

    const/4 v5, 0x3

    const/16 v6, 0x1f40

    const v7, 0x3fd33333    # 1.65f

    invoke-direct/range {v2 .. v9}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v2, Lcom/speedchecker/android/sdk/Public/PayloadType;->GSM:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v3, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v9, 0x1e

    const/4 v10, 0x1

    const-string v4, "G723_1"

    const/4 v6, 0x4

    const/16 v7, 0x1f40

    const v8, 0x3f49999a    # 0.7875f

    invoke-direct/range {v3 .. v10}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v3, Lcom/speedchecker/android/sdk/Public/PayloadType;->G723_1:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v4, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v10, 0x1e

    const/4 v11, 0x1

    const-string v5, "G723_2"

    const/16 v7, 0x3e9

    const/16 v8, 0x1f40

    const v9, 0x3f29999a    # 0.6625f

    invoke-direct/range {v4 .. v11}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v4, Lcom/speedchecker/android/sdk/Public/PayloadType;->G723_2:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v5, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v11, 0x14

    const/4 v12, 0x1

    const-string v6, "DVI4_8"

    const/4 v7, 0x5

    const/4 v8, 0x5

    const/16 v9, 0x1f40

    const/high16 v10, 0x40800000    # 4.0f

    invoke-direct/range {v5 .. v12}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v5, Lcom/speedchecker/android/sdk/Public/PayloadType;->DVI4_8:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v6, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v12, 0x14

    const/4 v13, 0x1

    const-string v7, "DVI4_16"

    const/4 v8, 0x6

    const/4 v9, 0x6

    const/16 v10, 0x3e80

    const/high16 v11, 0x40800000    # 4.0f

    invoke-direct/range {v6 .. v13}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v6, Lcom/speedchecker/android/sdk/Public/PayloadType;->DVI4_16:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v7, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v13, 0x14

    const/4 v14, 0x1

    const-string v8, "LPC"

    const/4 v9, 0x7

    const/4 v10, 0x7

    const/16 v11, 0x1f40

    const v12, 0x3f333333    # 0.7f

    invoke-direct/range {v7 .. v14}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v7, Lcom/speedchecker/android/sdk/Public/PayloadType;->LPC:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v8, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v14, 0x14

    const/4 v15, 0x1

    const-string v9, "PCMA"

    const/16 v10, 0x8

    const/16 v11, 0x8

    const/16 v12, 0x1f40

    const/high16 v13, 0x41000000    # 8.0f

    invoke-direct/range {v8 .. v15}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v8, Lcom/speedchecker/android/sdk/Public/PayloadType;->PCMA:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v0, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v6, 0x14

    const/4 v7, 0x1

    const-string v1, "G722"

    const/16 v2, 0x9

    const/16 v3, 0x9

    const/16 v4, 0x3e80

    const/high16 v5, 0x41000000    # 8.0f

    invoke-direct/range {v0 .. v7}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v0, Lcom/speedchecker/android/sdk/Public/PayloadType;->G722:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v1, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v7, 0x14

    const/4 v8, 0x1

    const-string v2, "L16_2"

    const/16 v3, 0xa

    const/16 v4, 0xb

    const v5, 0xac44

    const/high16 v6, 0x41800000    # 16.0f

    invoke-direct/range {v1 .. v8}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v1, Lcom/speedchecker/android/sdk/Public/PayloadType;->L16_2:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v2, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v8, 0x14

    const/4 v9, 0x1

    const-string v3, "G729"

    const/16 v5, 0x12

    const/16 v6, 0x1f40

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-direct/range {v2 .. v9}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v2, Lcom/speedchecker/android/sdk/Public/PayloadType;->G729:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v3, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v9, 0x14

    const/4 v10, 0x1

    const-string v4, "G726_40"

    const/16 v5, 0xc

    const/16 v6, 0x3ea

    const/16 v7, 0x1f40

    const/high16 v8, 0x40a00000    # 5.0f

    invoke-direct/range {v3 .. v10}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v3, Lcom/speedchecker/android/sdk/Public/PayloadType;->G726_40:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v4, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v10, 0x14

    const/4 v11, 0x1

    const-string v5, "G726_32"

    const/16 v6, 0xd

    const/16 v7, 0x3eb

    const/16 v8, 0x1f40

    const/high16 v9, 0x40800000    # 4.0f

    invoke-direct/range {v4 .. v11}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v4, Lcom/speedchecker/android/sdk/Public/PayloadType;->G726_32:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v5, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v11, 0x14

    const/4 v12, 0x1

    const-string v6, "G726_24"

    const/16 v7, 0xe

    const/16 v8, 0x3ec

    const/16 v9, 0x1f40

    const/high16 v10, 0x40400000    # 3.0f

    invoke-direct/range {v5 .. v12}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v5, Lcom/speedchecker/android/sdk/Public/PayloadType;->G726_24:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v6, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v12, 0x14

    const/4 v13, 0x1

    const-string v7, "G726_16"

    const/16 v8, 0xf

    const/16 v9, 0x3ed

    const/16 v10, 0x1f40

    const/high16 v11, 0x40000000    # 2.0f

    invoke-direct/range {v6 .. v13}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v6, Lcom/speedchecker/android/sdk/Public/PayloadType;->G726_16:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v7, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v13, 0x14

    const/4 v14, 0x1

    const-string v8, "OPUS_NB"

    const/16 v9, 0x10

    const/16 v10, 0x3ee

    const/16 v11, 0x1f40

    const/high16 v12, 0x3fa00000    # 1.25f

    invoke-direct/range {v7 .. v14}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v7, Lcom/speedchecker/android/sdk/Public/PayloadType;->OPUS_NB:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v8, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v14, 0x14

    const-string v9, "OPUS_WB"

    const/16 v10, 0x11

    const/16 v11, 0x3ef

    const/16 v12, 0x3e80

    const/high16 v13, 0x3f900000    # 1.125f

    invoke-direct/range {v8 .. v15}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v8, Lcom/speedchecker/android/sdk/Public/PayloadType;->OPUS_WB:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v0, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v6, 0x14

    const/4 v7, 0x1

    const-string v1, "OPUS_FB"

    const/16 v2, 0x12

    const/16 v3, 0x3f0

    const v4, 0xbb80

    const v5, 0x3f355326    # 0.7083f

    invoke-direct/range {v0 .. v7}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v0, Lcom/speedchecker/android/sdk/Public/PayloadType;->OPUS_FB:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v1, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v7, 0x14

    const/4 v8, 0x1

    const-string v2, "SILK_NB"

    const/16 v3, 0x13

    const/16 v4, 0x3f1

    const/16 v5, 0x1f40

    const/high16 v6, 0x3fc80000    # 1.5625f

    invoke-direct/range {v1 .. v8}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v1, Lcom/speedchecker/android/sdk/Public/PayloadType;->SILK_NB:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v2, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v8, 0x14

    const/4 v9, 0x1

    const-string v3, "SILK_MB"

    const/16 v4, 0x14

    const/16 v5, 0x3f2

    const/16 v6, 0x2ee0

    const v7, 0x3faa3d71    # 1.33f

    invoke-direct/range {v2 .. v9}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v2, Lcom/speedchecker/android/sdk/Public/PayloadType;->SILK_MB:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v3, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v9, 0x14

    const/4 v10, 0x1

    const-string v4, "SILK_WB"

    const/16 v5, 0x15

    const/16 v6, 0x3f2

    const/16 v7, 0x3e80

    const/high16 v8, 0x3f980000    # 1.1875f

    invoke-direct/range {v3 .. v10}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v3, Lcom/speedchecker/android/sdk/Public/PayloadType;->SILK_WB:Lcom/speedchecker/android/sdk/Public/PayloadType;

    new-instance v4, Lcom/speedchecker/android/sdk/Public/PayloadType;

    const/16 v10, 0x14

    const/4 v11, 0x1

    const-string v5, "SILK_SWB"

    const/16 v6, 0x16

    const/16 v7, 0x3f2

    const/16 v8, 0x5dc0

    const/high16 v9, 0x3fa00000    # 1.25f

    invoke-direct/range {v4 .. v11}, Lcom/speedchecker/android/sdk/Public/PayloadType;-><init>(Ljava/lang/String;IIIFII)V

    sput-object v4, Lcom/speedchecker/android/sdk/Public/PayloadType;->SILK_SWB:Lcom/speedchecker/android/sdk/Public/PayloadType;

    invoke-static {}, Lcom/speedchecker/android/sdk/Public/PayloadType;->$values()[Lcom/speedchecker/android/sdk/Public/PayloadType;

    move-result-object v0

    sput-object v0, Lcom/speedchecker/android/sdk/Public/PayloadType;->$VALUES:[Lcom/speedchecker/android/sdk/Public/PayloadType;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IIIFII)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIFII)V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lcom/speedchecker/android/sdk/Public/PayloadType;->value:I

    iput p4, p0, Lcom/speedchecker/android/sdk/Public/PayloadType;->sampleRate:I

    iput p7, p0, Lcom/speedchecker/android/sdk/Public/PayloadType;->channels:I

    iput p5, p0, Lcom/speedchecker/android/sdk/Public/PayloadType;->bitsPerSample:F

    iput p6, p0, Lcom/speedchecker/android/sdk/Public/PayloadType;->delayMs:I

    return-void
.end method

.method public static getByCodecValue(I)Lcom/speedchecker/android/sdk/Public/PayloadType;
    .locals 5

    invoke-static {}, Lcom/speedchecker/android/sdk/Public/PayloadType;->values()[Lcom/speedchecker/android/sdk/Public/PayloadType;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    invoke-virtual {v3}, Lcom/speedchecker/android/sdk/Public/PayloadType;->getValue()I

    move-result v4

    if-ne v4, p0, :cond_0

    return-object v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    sget-object p0, Lcom/speedchecker/android/sdk/Public/PayloadType;->UNKNOWN:Lcom/speedchecker/android/sdk/Public/PayloadType;

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/speedchecker/android/sdk/Public/PayloadType;
    .locals 1

    const-class v0, Lcom/speedchecker/android/sdk/Public/PayloadType;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/speedchecker/android/sdk/Public/PayloadType;

    return-object p0
.end method

.method public static values()[Lcom/speedchecker/android/sdk/Public/PayloadType;
    .locals 1

    sget-object v0, Lcom/speedchecker/android/sdk/Public/PayloadType;->$VALUES:[Lcom/speedchecker/android/sdk/Public/PayloadType;

    invoke-virtual {v0}, [Lcom/speedchecker/android/sdk/Public/PayloadType;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/speedchecker/android/sdk/Public/PayloadType;

    return-object v0
.end method


# virtual methods
.method public getBitsPerSample()F
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/PayloadType;->bitsPerSample:F

    return v0
.end method

.method public getChannels()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/PayloadType;->channels:I

    return v0
.end method

.method public getDelayMs()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/PayloadType;->delayMs:I

    return v0
.end method

.method public getSampleRate()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/PayloadType;->sampleRate:I

    return v0
.end method

.method public getValue()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/PayloadType;->value:I

    return v0
.end method
