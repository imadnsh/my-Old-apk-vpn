.class final Landroidx/compose/foundation/layout/a;
.super Ll11;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ll11;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/a;",
        "Ll11;",
        "LyV1;",
        "foundation-layout"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:F

.field public final b:F

.field public final c:F

.field public final d:F

.field public final e:Z

.field public final f:LqL;


# direct methods
.method public constructor <init>(FFFFZ)V
    .locals 1

    sget-object v0, LqL;->A:LqL;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Landroidx/compose/foundation/layout/a;->a:F

    .line 3
    iput p2, p0, Landroidx/compose/foundation/layout/a;->b:F

    .line 4
    iput p3, p0, Landroidx/compose/foundation/layout/a;->c:F

    .line 5
    iput p4, p0, Landroidx/compose/foundation/layout/a;->d:F

    .line 6
    iput-boolean p5, p0, Landroidx/compose/foundation/layout/a;->e:Z

    .line 7
    iput-object v0, p0, Landroidx/compose/foundation/layout/a;->f:LqL;

    return-void
.end method

.method public synthetic constructor <init>(FFFFZI)V
    .locals 2

    and-int/lit8 v0, p6, 0x1

    const/high16 v1, 0x7fc00000    # Float.NaN

    if-eqz v0, :cond_0

    move p1, v1

    :cond_0
    and-int/lit8 v0, p6, 0x2

    if-eqz v0, :cond_1

    move p2, v1

    :cond_1
    and-int/lit8 v0, p6, 0x4

    if-eqz v0, :cond_2

    move p3, v1

    :cond_2
    and-int/lit8 p6, p6, 0x8

    if-eqz p6, :cond_3

    move p6, p5

    move p5, v1

    :goto_0
    move p4, p3

    move p3, p2

    move p2, p1

    move-object p1, p0

    goto :goto_1

    :cond_3
    move p6, p5

    move p5, p4

    goto :goto_0

    .line 8
    :goto_1
    invoke-direct/range {p1 .. p6}, Landroidx/compose/foundation/layout/a;-><init>(FFFFZ)V

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 2

    new-instance v0, LyV1;

    invoke-direct {v0}, Lg11;-><init>()V

    iget v1, p0, Landroidx/compose/foundation/layout/a;->a:F

    iput v1, v0, LyV1;->a:F

    iget v1, p0, Landroidx/compose/foundation/layout/a;->b:F

    iput v1, v0, LyV1;->b:F

    iget v1, p0, Landroidx/compose/foundation/layout/a;->c:F

    iput v1, v0, LyV1;->c:F

    iget v1, p0, Landroidx/compose/foundation/layout/a;->d:F

    iput v1, v0, LyV1;->d:F

    iget-boolean v1, p0, Landroidx/compose/foundation/layout/a;->e:Z

    iput-boolean v1, v0, LyV1;->e:Z

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, p1, Landroidx/compose/foundation/layout/a;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    check-cast p1, Landroidx/compose/foundation/layout/a;

    iget v0, p1, Landroidx/compose/foundation/layout/a;->a:F

    iget v1, p0, Landroidx/compose/foundation/layout/a;->a:F

    invoke-static {v1, v0}, LGV;->b(FF)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    iget v0, p0, Landroidx/compose/foundation/layout/a;->b:F

    iget v1, p1, Landroidx/compose/foundation/layout/a;->b:F

    invoke-static {v0, v1}, LGV;->b(FF)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    iget v0, p0, Landroidx/compose/foundation/layout/a;->c:F

    iget v1, p1, Landroidx/compose/foundation/layout/a;->c:F

    invoke-static {v0, v1}, LGV;->b(FF)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_0

    :cond_4
    iget v0, p0, Landroidx/compose/foundation/layout/a;->d:F

    iget v1, p1, Landroidx/compose/foundation/layout/a;->d:F

    invoke-static {v0, v1}, LGV;->b(FF)Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_0

    :cond_5
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/a;->e:Z

    iget-boolean p1, p1, Landroidx/compose/foundation/layout/a;->e:Z

    if-eq v0, p1, :cond_6

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_6
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 3

    iget v0, p0, Landroidx/compose/foundation/layout/a;->a:F

    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget v2, p0, Landroidx/compose/foundation/layout/a;->b:F

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget v2, p0, Landroidx/compose/foundation/layout/a;->c:F

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget v2, p0, Landroidx/compose/foundation/layout/a;->d:F

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget-boolean v1, p0, Landroidx/compose/foundation/layout/a;->e:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 0

    iget-object p1, p0, Landroidx/compose/foundation/layout/a;->f:LqL;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public final update(Lg11;)V
    .locals 1

    check-cast p1, LyV1;

    iget v0, p0, Landroidx/compose/foundation/layout/a;->a:F

    iput v0, p1, LyV1;->a:F

    iget v0, p0, Landroidx/compose/foundation/layout/a;->b:F

    iput v0, p1, LyV1;->b:F

    iget v0, p0, Landroidx/compose/foundation/layout/a;->c:F

    iput v0, p1, LyV1;->c:F

    iget v0, p0, Landroidx/compose/foundation/layout/a;->d:F

    iput v0, p1, LyV1;->d:F

    iget-boolean v0, p0, Landroidx/compose/foundation/layout/a;->e:Z

    iput-boolean v0, p1, LyV1;->e:Z

    return-void
.end method
