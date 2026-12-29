.class public final LCp;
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
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0081\u0008\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LCp;",
        "Ll11;",
        "LBp;",
        "foundation"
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

.field public final b:LRq;

.field public final c:LAS1;


# direct methods
.method public constructor <init>(FLRq;LAS1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LCp;->a:F

    iput-object p2, p0, LCp;->b:LRq;

    iput-object p3, p0, LCp;->c:LAS1;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 4

    new-instance v0, LBp;

    iget-object v1, p0, LCp;->b:LRq;

    iget-object v2, p0, LCp;->c:LAS1;

    iget v3, p0, LCp;->a:F

    invoke-direct {v0, v3, v1, v2}, LBp;-><init>(FLRq;LAS1;)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, p1, LCp;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    check-cast p1, LCp;

    iget v0, p0, LCp;->a:F

    iget v1, p1, LCp;->a:F

    invoke-static {v0, v1}, LGV;->b(FF)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    iget-object v0, p0, LCp;->b:LRq;

    iget-object v1, p1, LCp;->b:LRq;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    iget-object v0, p0, LCp;->c:LAS1;

    iget-object p1, p1, LCp;->c:LAS1;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_4
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 2

    iget v0, p0, LCp;->a:F

    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, LCp;->b:LRq;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, LCp;->c:LAS1;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    return v0
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 5

    const-string v0, "border"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object v0, p1, Lcx0;->c:Loi;

    new-instance v1, LGV;

    iget v2, p0, LCp;->a:F

    invoke-direct {v1, v2}, LGV;-><init>(F)V

    const-string v2, "width"

    invoke-virtual {v0, v1, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, LCp;->b:LRq;

    instance-of v2, v1, LAX1;

    if-eqz v2, :cond_0

    check-cast v1, LAX1;

    iget-wide v2, v1, LAX1;->a:J

    new-instance v4, Lzz;

    invoke-direct {v4, v2, v3}, Lzz;-><init>(J)V

    const-string v2, "color"

    invoke-virtual {v0, v4, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget-wide v1, v1, LAX1;->a:J

    new-instance v3, Lzz;

    invoke-direct {v3, v1, v2}, Lzz;-><init>(J)V

    iput-object v3, p1, Lcx0;->b:Ljava/lang/Object;

    goto :goto_0

    :cond_0
    const-string p1, "brush"

    invoke-virtual {v0, v1, p1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    const-string p1, "shape"

    iget-object v1, p0, LCp;->c:LAS1;

    invoke-virtual {v0, v1, p1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "BorderModifierNodeElement(width="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, LCp;->a:F

    invoke-static {v1}, LGV;->c(F)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", brush="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LCp;->b:LRq;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", shape="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LCp;->c:LAS1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final update(Lg11;)V
    .locals 3

    check-cast p1, LBp;

    iget v0, p1, LBp;->d:F

    iget-object v1, p1, LBp;->g:LIs;

    iget v2, p0, LCp;->a:F

    invoke-static {v0, v2}, LGV;->b(FF)Z

    move-result v0

    if-nez v0, :cond_0

    iput v2, p1, LBp;->d:F

    invoke-virtual {v1}, LIs;->r0()V

    :cond_0
    iget-object v0, p1, LBp;->e:LRq;

    iget-object v2, p0, LCp;->b:LRq;

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iput-object v2, p1, LBp;->e:LRq;

    invoke-virtual {v1}, LIs;->r0()V

    :cond_1
    iget-object v0, p1, LBp;->f:LAS1;

    iget-object v2, p0, LCp;->c:LAS1;

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    iput-object v2, p1, LBp;->f:LAS1;

    invoke-virtual {v1}, LIs;->r0()V

    invoke-static {p1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->H()V

    :cond_2
    return-void
.end method
