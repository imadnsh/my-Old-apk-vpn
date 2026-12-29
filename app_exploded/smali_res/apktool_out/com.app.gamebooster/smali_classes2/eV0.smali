.class public final LeV0;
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
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LeV0;",
        "Ll11;",
        "LhV0;",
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
.field public final a:LZV;

.field public final b:Lt82;

.field public final c:Lxo1;


# direct methods
.method public constructor <init>(LZV;Lt82;Lxo1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LeV0;->a:LZV;

    iput-object p2, p0, LeV0;->b:Lt82;

    iput-object p3, p0, LeV0;->c:Lxo1;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 4

    new-instance v0, LhV0;

    iget-object v1, p0, LeV0;->a:LZV;

    iget-object v2, p0, LeV0;->b:Lt82;

    iget-object v3, p0, LeV0;->c:Lxo1;

    invoke-direct {v0, v1, v2, v3}, LhV0;-><init>(LZV;Lt82;Lxo1;)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    instance-of v0, p1, LeV0;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    check-cast p1, LeV0;

    iget-object p1, p1, LeV0;->a:LZV;

    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 6

    iget-object v0, p0, LeV0;->a:LZV;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit16 v0, v0, 0x3c1

    const/high16 v1, 0x7fc00000    # Float.NaN

    const/16 v2, 0x1f

    invoke-static {v1, v0, v2}, LxM;->b(FII)I

    move-result v0

    const/4 v3, 0x1

    invoke-static {v0, v2, v3}, Lt92;->e(IIZ)I

    move-result v0

    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    invoke-static {v0, v2, v4, v5}, LMm1;->f(IIJ)I

    move-result v0

    invoke-static {v1, v0, v2}, LxM;->b(FII)I

    move-result v0

    invoke-static {v1, v0, v2}, LxM;->b(FII)I

    move-result v0

    invoke-static {v0, v2, v3}, Lt92;->e(IIZ)I

    move-result v0

    iget-object v1, p0, LeV0;->b:Lt82;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/2addr v1, v2

    iget-object v0, p0, LeV0;->c:Lxo1;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    return v0
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 4

    const-string v0, "magnifier"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    const-string v0, "sourceCenter"

    iget-object v1, p0, LeV0;->a:LZV;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "magnifierCenter"

    const/4 v1, 0x0

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const/high16 v0, 0x7fc00000    # Float.NaN

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    const-string v2, "zoom"

    invoke-virtual {p1, v1, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LJV;

    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    invoke-direct {v1, v2, v3}, LJV;-><init>(J)V

    const-string v2, "size"

    invoke-virtual {p1, v1, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LGV;

    invoke-direct {v1, v0}, LGV;-><init>(F)V

    const-string v2, "cornerRadius"

    invoke-virtual {p1, v1, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LGV;

    invoke-direct {v1, v0}, LGV;-><init>(F)V

    const-string v0, "elevation"

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "clippingEnabled"

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 8

    check-cast p1, LhV0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p1, LhV0;->c:Lxo1;

    iget-object v1, p1, LhV0;->d:Landroid/view/View;

    iget-object v2, p1, LhV0;->e:LcR;

    iget-object v3, p0, LeV0;->a:LZV;

    iput-object v3, p1, LhV0;->a:LZV;

    iget-object v3, p0, LeV0;->b:Lt82;

    iput-object v3, p1, LhV0;->b:Lt82;

    iget-object v3, p0, LeV0;->c:Lxo1;

    iput-object v3, p1, LhV0;->c:Lxo1;

    invoke-static {p1}, LH02;->U(LJQ;)Landroid/view/View;

    move-result-object v4

    invoke-static {p1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v5

    iget-object v5, v5, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    iget-object v6, p1, LhV0;->f:Lwo1;

    if-eqz v6, :cond_2

    sget-object v6, LiV0;->a:LXP1;

    const/high16 v6, 0x7fc00000    # Float.NaN

    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    move-result v7

    if-eqz v7, :cond_0

    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    move-result v7

    if-eqz v7, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v3}, Lxo1;->b()Z

    move-result v7

    if-eqz v7, :cond_1

    :goto_0
    invoke-static {v6, v6}, LGV;->b(FF)Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-static {v6, v6}, LGV;->b(FF)Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v4, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {v5, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    invoke-virtual {p1}, LhV0;->s0()V

    :cond_2
    invoke-virtual {p1}, LhV0;->t0()V

    return-void
.end method
