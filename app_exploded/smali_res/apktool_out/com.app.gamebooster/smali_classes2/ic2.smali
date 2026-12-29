.class final Lic2;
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
        "Lic2;",
        "Ll11;",
        "Ljc2;",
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
.field public final a:Z

.field public final b:Ls31;

.field public final c:Z

.field public final d:LqJ1;

.field public final e:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(ZLs31;ZLqJ1;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lic2;->a:Z

    iput-object p2, p0, Lic2;->b:Ls31;

    iput-boolean p3, p0, Lic2;->c:Z

    iput-object p4, p0, Lic2;->d:LqJ1;

    iput-object p5, p0, Lic2;->e:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 6

    new-instance v0, Ljc2;

    iget-object v4, p0, Lic2;->d:LqJ1;

    iget-object v5, p0, Lic2;->e:Lkotlin/jvm/functions/Function1;

    iget-boolean v1, p0, Lic2;->a:Z

    iget-object v2, p0, Lic2;->b:Ls31;

    iget-boolean v3, p0, Lic2;->c:Z

    invoke-direct/range {v0 .. v5}, Ljc2;-><init>(ZLs31;ZLqJ1;Lkotlin/jvm/functions/Function1;)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_1

    :cond_0
    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    const-class v0, Lic2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    if-eq v0, v1, :cond_2

    goto :goto_0

    :cond_2
    check-cast p1, Lic2;

    iget-boolean v0, p0, Lic2;->a:Z

    iget-boolean v1, p1, Lic2;->a:Z

    if-eq v0, v1, :cond_3

    goto :goto_0

    :cond_3
    iget-object v0, p0, Lic2;->b:Ls31;

    iget-object v1, p1, Lic2;->b:Ls31;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_0

    :cond_4
    iget-boolean v0, p0, Lic2;->c:Z

    iget-boolean v1, p1, Lic2;->c:Z

    if-eq v0, v1, :cond_5

    goto :goto_0

    :cond_5
    iget-object v0, p0, Lic2;->d:LqJ1;

    iget-object v1, p1, Lic2;->d:LqJ1;

    invoke-virtual {v0, v1}, LqJ1;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_0

    :cond_6
    iget-object v0, p0, Lic2;->e:Lkotlin/jvm/functions/Function1;

    iget-object p1, p1, Lic2;->e:Lkotlin/jvm/functions/Function1;

    if-eq v0, p1, :cond_7

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_7
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 4

    iget-boolean v0, p0, Lic2;->a:Z

    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    const/4 v2, 0x0

    iget-object v3, p0, Lic2;->b:Ls31;

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_0

    :cond_0
    move v3, v2

    :goto_0
    add-int/2addr v0, v3

    mul-int/lit16 v0, v0, 0x3c1

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget-boolean v2, p0, Lic2;->c:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget-object v2, p0, Lic2;->d:LqJ1;

    iget v2, v2, LqJ1;->a:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget-object v1, p0, Lic2;->e:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 2

    const-string v0, "toggleable"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object v0, p1, Lcx0;->c:Loi;

    const-string v1, "value"

    iget-object p1, p1, Lcx0;->b:Ljava/lang/Object;

    invoke-virtual {v0, p1, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "interactionSource"

    iget-object v1, p0, Lic2;->b:Ls31;

    invoke-virtual {v0, v1, p1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "indicationNodeFactory"

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean p1, p0, Lic2;->c:Z

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    const-string v1, "enabled"

    invoke-virtual {v0, p1, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "role"

    iget-object v1, p0, Lic2;->d:LqJ1;

    invoke-virtual {v0, v1, p1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "onValueChange"

    iget-object v1, p0, Lic2;->e:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0, v1, p1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 8

    move-object v0, p1

    check-cast v0, Ljc2;

    iget-boolean p1, v0, Ljc2;->z:Z

    iget-boolean v1, p0, Lic2;->a:Z

    if-eq p1, v1, :cond_0

    iput-boolean v1, v0, Ljc2;->z:Z

    invoke-static {v0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->H()V

    :cond_0
    iget-object p1, p0, Lic2;->e:Lkotlin/jvm/functions/Function1;

    iput-object p1, v0, Ljc2;->A:Lkotlin/jvm/functions/Function1;

    const/4 v5, 0x0

    iget-object v7, v0, Ljc2;->B:LKN1;

    iget-object v1, p0, Lic2;->b:Ls31;

    const/4 v2, 0x0

    const/4 v3, 0x0

    iget-boolean v4, p0, Lic2;->c:Z

    iget-object v6, p0, Lic2;->d:LqJ1;

    invoke-virtual/range {v0 .. v7}, Lj0;->F0(Ls31;LNu0;ZZLjava/lang/String;LqJ1;Lte0;)V

    return-void
.end method
