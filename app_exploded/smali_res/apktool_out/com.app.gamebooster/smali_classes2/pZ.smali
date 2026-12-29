.class public final LpZ;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f:I


# instance fields
.field public final a:Z

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-wide v0, 0x4014666666666667L    # 5.1000000000000005

    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    move-result-wide v0

    long-to-int v0, v0

    sput v0, LpZ;->f:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 6

    const v0, 0x7f0401f5

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, LK8;->h0(Landroid/content/Context;IZ)Z

    move-result v0

    const v2, 0x7f0401f4

    invoke-static {v2, p1}, LK8;->f0(ILandroid/content/Context;)Landroid/util/TypedValue;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-static {p1, v2}, LLV1;->Y(Landroid/content/Context;Landroid/util/TypedValue;)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, v3

    :goto_0
    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    goto :goto_1

    :cond_1
    move v2, v1

    :goto_1
    const v4, 0x7f0401f3

    invoke-static {v4, p1}, LK8;->f0(ILandroid/content/Context;)Landroid/util/TypedValue;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-static {p1, v4}, LLV1;->Y(Landroid/content/Context;Landroid/util/TypedValue;)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    goto :goto_2

    :cond_2
    move-object v4, v3

    :goto_2
    if-eqz v4, :cond_3

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    goto :goto_3

    :cond_3
    move v4, v1

    :goto_3
    const v5, 0x7f04015a

    invoke-static {v5, p1}, LK8;->f0(ILandroid/content/Context;)Landroid/util/TypedValue;

    move-result-object v5

    if-eqz v5, :cond_4

    invoke-static {p1, v5}, LLV1;->Y(Landroid/content/Context;Landroid/util/TypedValue;)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    :cond_4
    if-eqz v3, :cond_5

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v1

    :cond_5
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean v0, p0, LpZ;->a:Z

    iput v2, p0, LpZ;->b:I

    iput v4, p0, LpZ;->c:I

    iput v1, p0, LpZ;->d:I

    iput p1, p0, LpZ;->e:F

    return-void
.end method
