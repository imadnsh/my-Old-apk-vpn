.class public abstract Lpy2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lcom/speedchecker/android/sdk/Public/PayloadType;->G723_2:Lcom/speedchecker/android/sdk/Public/PayloadType;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/PayloadType;->getValue()I

    move-result v0

    sput v0, Lpy2;->a:I

    return-void
.end method

.method public static a()Ljava/lang/String;
    .locals 6

    new-instance v0, Ljava/util/Random;

    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    move-result v1

    add-int/lit8 v1, v1, 0x5

    new-array v2, v1, [B

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_0

    invoke-virtual {v0}, Ljava/util/Random;->nextFloat()F

    move-result v4

    const/high16 v5, 0x41c80000    # 25.0f

    mul-float/2addr v4, v5

    const/high16 v5, 0x42c20000    # 97.0f

    add-float/2addr v4, v5

    float-to-int v4, v4

    int-to-byte v4, v4

    aput-byte v4, v2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, v2}, Ljava/lang/String;-><init>([B)V

    return-object v0
.end method
