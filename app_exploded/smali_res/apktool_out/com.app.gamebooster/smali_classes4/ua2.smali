.class final Lua2;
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
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0082\u0008\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "Lua2;",
        "Ll11;",
        "Lza2;",
        "material3_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:LSx0;

.field public final b:Z


# direct methods
.method public constructor <init>(LSx0;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lua2;->a:LSx0;

    iput-boolean p2, p0, Lua2;->b:Z

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 2

    new-instance v0, Lza2;

    invoke-direct {v0}, Lg11;-><init>()V

    iget-object v1, p0, Lua2;->a:LSx0;

    iput-object v1, v0, Lza2;->a:LSx0;

    iget-boolean v1, p0, Lua2;->b:Z

    iput-boolean v1, v0, Lza2;->b:Z

    const/high16 v1, 0x7fc00000    # Float.NaN

    iput v1, v0, Lza2;->f:F

    iput v1, v0, Lza2;->g:F

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lua2;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lua2;

    iget-object v1, p0, Lua2;->a:LSx0;

    iget-object v3, p1, Lua2;->a:LSx0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-boolean v1, p0, Lua2;->b:Z

    iget-boolean p1, p1, Lua2;->b:Z

    if-eq v1, p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, Lua2;->a:LSx0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lua2;->b:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 2

    const-string v0, "switchThumb"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    const-string v0, "interactionSource"

    iget-object v1, p0, Lua2;->a:LSx0;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Lua2;->b:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v1, "checked"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ThumbElement(interactionSource="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lua2;->a:LSx0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", checked="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lua2;->b:Z

    const/16 v2, 0x29

    invoke-static {v0, v1, v2}, LGD0;->n(Ljava/lang/StringBuilder;ZC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final update(Lg11;)V
    .locals 2

    check-cast p1, Lza2;

    iget-object v0, p0, Lua2;->a:LSx0;

    iput-object v0, p1, Lza2;->a:LSx0;

    iget-boolean v0, p1, Lza2;->b:Z

    iget-boolean v1, p0, Lua2;->b:Z

    if-eq v0, v1, :cond_0

    invoke-static {p1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->G()V

    :cond_0
    iput-boolean v1, p1, Lza2;->b:Z

    iget-object v0, p1, Lza2;->e:LMb;

    if-nez v0, :cond_1

    iget v0, p1, Lza2;->g:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_1

    iget v0, p1, Lza2;->g:F

    invoke-static {v0}, Lrh0;->a(F)LMb;

    move-result-object v0

    iput-object v0, p1, Lza2;->e:LMb;

    :cond_1
    iget-object v0, p1, Lza2;->d:LMb;

    if-nez v0, :cond_2

    iget v0, p1, Lza2;->f:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_2

    iget v0, p1, Lza2;->f:F

    invoke-static {v0}, Lrh0;->a(F)LMb;

    move-result-object v0

    iput-object v0, p1, Lza2;->d:LMb;

    :cond_2
    return-void
.end method
