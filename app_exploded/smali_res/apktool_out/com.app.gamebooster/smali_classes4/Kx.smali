.class final LKx;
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
        "LKx;",
        "Ll11;",
        "LMx;",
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
.field public final a:Ls31;

.field public final b:LNu0;

.field public final c:Z

.field public final d:Z

.field public final e:Ljava/lang/String;

.field public final f:LqJ1;

.field public final g:Lte0;


# direct methods
.method public constructor <init>(Ls31;LNu0;ZZLjava/lang/String;LqJ1;Lte0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LKx;->a:Ls31;

    iput-object p2, p0, LKx;->b:LNu0;

    iput-boolean p3, p0, LKx;->c:Z

    iput-boolean p4, p0, LKx;->d:Z

    iput-object p5, p0, LKx;->e:Ljava/lang/String;

    iput-object p6, p0, LKx;->f:LqJ1;

    iput-object p7, p0, LKx;->g:Lte0;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 8

    new-instance v0, LMx;

    iget-object v6, p0, LKx;->f:LqJ1;

    iget-object v7, p0, LKx;->g:Lte0;

    iget-object v1, p0, LKx;->a:Ls31;

    iget-object v2, p0, LKx;->b:LNu0;

    iget-boolean v3, p0, LKx;->c:Z

    iget-boolean v4, p0, LKx;->d:Z

    iget-object v5, p0, LKx;->e:Ljava/lang/String;

    invoke-direct/range {v0 .. v7}, Lj0;-><init>(Ls31;LNu0;ZZLjava/lang/String;LqJ1;Lte0;)V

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
    const-class v0, LKx;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    if-eq v0, v1, :cond_2

    goto :goto_0

    :cond_2
    check-cast p1, LKx;

    iget-object v0, p0, LKx;->a:Ls31;

    iget-object v1, p1, LKx;->a:Ls31;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    iget-object v0, p0, LKx;->b:LNu0;

    iget-object v1, p1, LKx;->b:LNu0;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_0

    :cond_4
    iget-boolean v0, p0, LKx;->c:Z

    iget-boolean v1, p1, LKx;->c:Z

    if-eq v0, v1, :cond_5

    goto :goto_0

    :cond_5
    iget-boolean v0, p0, LKx;->d:Z

    iget-boolean v1, p1, LKx;->d:Z

    if-eq v0, v1, :cond_6

    goto :goto_0

    :cond_6
    iget-object v0, p0, LKx;->e:Ljava/lang/String;

    iget-object v1, p1, LKx;->e:Ljava/lang/String;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    goto :goto_0

    :cond_7
    iget-object v0, p0, LKx;->f:LqJ1;

    iget-object v1, p1, LKx;->f:LqJ1;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_0

    :cond_8
    iget-object v0, p0, LKx;->g:Lte0;

    iget-object p1, p1, LKx;->g:Lte0;

    if-eq v0, p1, :cond_9

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_9
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 4

    const/4 v0, 0x0

    iget-object v1, p0, LKx;->a:Ls31;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    goto :goto_0

    :cond_0
    move v1, v0

    :goto_0
    const/16 v2, 0x1f

    mul-int/2addr v1, v2

    iget-object v3, p0, LKx;->b:LNu0;

    if-eqz v3, :cond_1

    invoke-interface {v3}, LNu0;->hashCode()I

    move-result v3

    goto :goto_1

    :cond_1
    move v3, v0

    :goto_1
    add-int/2addr v1, v3

    mul-int/2addr v1, v2

    iget-boolean v3, p0, LKx;->c:Z

    invoke-static {v1, v2, v3}, Lt92;->e(IIZ)I

    move-result v1

    iget-boolean v3, p0, LKx;->d:Z

    invoke-static {v1, v2, v3}, Lt92;->e(IIZ)I

    move-result v1

    iget-object v3, p0, LKx;->e:Ljava/lang/String;

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v3

    goto :goto_2

    :cond_2
    move v3, v0

    :goto_2
    add-int/2addr v1, v3

    mul-int/2addr v1, v2

    iget-object v3, p0, LKx;->f:LqJ1;

    if-eqz v3, :cond_3

    iget v0, v3, LqJ1;->a:I

    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    move-result v0

    :cond_3
    add-int/2addr v1, v0

    mul-int/2addr v1, v2

    iget-object v0, p0, LKx;->g:Lte0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    return v0
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 2

    const-string v0, "clickable"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    iget-boolean v0, p0, LKx;->d:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v1, "enabled"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onClick"

    iget-object v1, p0, LKx;->g:Lte0;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onClickLabel"

    iget-object v1, p0, LKx;->e:Ljava/lang/String;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "role"

    iget-object v1, p0, LKx;->f:LqJ1;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "interactionSource"

    iget-object v1, p0, LKx;->a:Ls31;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "indicationNodeFactory"

    iget-object v1, p0, LKx;->b:LNu0;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 8

    move-object v0, p1

    check-cast v0, LMx;

    iget-object v6, p0, LKx;->f:LqJ1;

    iget-object v7, p0, LKx;->g:Lte0;

    iget-object v1, p0, LKx;->a:Ls31;

    iget-object v2, p0, LKx;->b:LNu0;

    iget-boolean v3, p0, LKx;->c:Z

    iget-boolean v4, p0, LKx;->d:Z

    iget-object v5, p0, LKx;->e:Ljava/lang/String;

    invoke-virtual/range {v0 .. v7}, Lj0;->F0(Ls31;LNu0;ZZLjava/lang/String;LqJ1;Lte0;)V

    return-void
.end method
