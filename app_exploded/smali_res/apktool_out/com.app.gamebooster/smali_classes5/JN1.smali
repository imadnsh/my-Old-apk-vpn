.class final LJN1;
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
        "LJN1;",
        "Ll11;",
        "LLN1;",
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
.field public final a:LdO1;

.field public final b:LFg1;

.field public final c:Z

.field public final d:Z

.field public final e:La90;

.field public final f:Ls31;

.field public final g:LJq;

.field public final h:Z

.field public final i:Ls9;


# direct methods
.method public constructor <init>(Ls9;LJq;La90;Ls31;LFg1;LdO1;ZZZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p6, p0, LJN1;->a:LdO1;

    iput-object p5, p0, LJN1;->b:LFg1;

    iput-boolean p7, p0, LJN1;->c:Z

    iput-boolean p8, p0, LJN1;->d:Z

    iput-object p3, p0, LJN1;->e:La90;

    iput-object p4, p0, LJN1;->f:Ls31;

    iput-object p2, p0, LJN1;->g:LJq;

    iput-boolean p9, p0, LJN1;->h:Z

    iput-object p1, p0, LJN1;->i:Ls9;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 2

    new-instance v0, LLN1;

    invoke-direct {v0}, LLQ;-><init>()V

    iget-object v1, p0, LJN1;->a:LdO1;

    iput-object v1, v0, LLN1;->c:LdO1;

    iget-object v1, p0, LJN1;->b:LFg1;

    iput-object v1, v0, LLN1;->d:LFg1;

    iget-boolean v1, p0, LJN1;->c:Z

    iput-boolean v1, v0, LLN1;->e:Z

    iget-boolean v1, p0, LJN1;->d:Z

    iput-boolean v1, v0, LLN1;->f:Z

    iget-object v1, p0, LJN1;->e:La90;

    iput-object v1, v0, LLN1;->g:La90;

    iget-object v1, p0, LJN1;->f:Ls31;

    iput-object v1, v0, LLN1;->h:Ls31;

    iget-object v1, p0, LJN1;->g:LJq;

    iput-object v1, v0, LLN1;->i:LJq;

    iget-boolean v1, p0, LJN1;->h:Z

    iput-boolean v1, v0, LLN1;->j:Z

    iget-object v1, p0, LJN1;->i:Ls9;

    iput-object v1, v0, LLN1;->k:Ls9;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto/16 :goto_0

    :cond_0
    if-eqz p1, :cond_b

    const-class v0, LJN1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    if-eq v0, v1, :cond_1

    goto :goto_1

    :cond_1
    check-cast p1, LJN1;

    iget-object v0, p0, LJN1;->a:LdO1;

    iget-object v1, p1, LJN1;->a:LdO1;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    iget-object v0, p0, LJN1;->b:LFg1;

    iget-object v1, p1, LJN1;->b:LFg1;

    if-eq v0, v1, :cond_3

    goto :goto_1

    :cond_3
    iget-boolean v0, p0, LJN1;->c:Z

    iget-boolean v1, p1, LJN1;->c:Z

    if-eq v0, v1, :cond_4

    goto :goto_1

    :cond_4
    iget-boolean v0, p0, LJN1;->d:Z

    iget-boolean v1, p1, LJN1;->d:Z

    if-eq v0, v1, :cond_5

    goto :goto_1

    :cond_5
    iget-object v0, p0, LJN1;->e:La90;

    iget-object v1, p1, LJN1;->e:La90;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_1

    :cond_6
    iget-object v0, p0, LJN1;->f:Ls31;

    iget-object v1, p1, LJN1;->f:Ls31;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    goto :goto_1

    :cond_7
    iget-object v0, p0, LJN1;->g:LJq;

    iget-object v1, p1, LJN1;->g:LJq;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_1

    :cond_8
    iget-boolean v0, p0, LJN1;->h:Z

    iget-boolean v1, p1, LJN1;->h:Z

    if-eq v0, v1, :cond_9

    goto :goto_1

    :cond_9
    iget-object v0, p0, LJN1;->i:Ls9;

    iget-object p1, p1, LJN1;->i:Ls9;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_a

    goto :goto_1

    :cond_a
    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_b
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, LJN1;->a:LdO1;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, LJN1;->b:LFg1;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-boolean v0, p0, LJN1;->c:Z

    invoke-static {v2, v1, v0}, Lt92;->e(IIZ)I

    move-result v0

    iget-boolean v2, p0, LJN1;->d:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    const/4 v2, 0x0

    iget-object v3, p0, LJN1;->e:La90;

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_0

    :cond_0
    move v3, v2

    :goto_0
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-object v3, p0, LJN1;->f:Ls31;

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_1

    :cond_1
    move v3, v2

    :goto_1
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-object v3, p0, LJN1;->g:LJq;

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_2

    :cond_2
    move v3, v2

    :goto_2
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-boolean v3, p0, LJN1;->h:Z

    invoke-static {v0, v1, v3}, Lt92;->e(IIZ)I

    move-result v0

    iget-object v1, p0, LJN1;->i:Ls9;

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :cond_3
    add-int/2addr v0, v2

    return v0
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 2

    const-string v0, "scrollableArea"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    const-string v0, "state"

    iget-object v1, p0, LJN1;->a:LdO1;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "orientation"

    iget-object v1, p0, LJN1;->b:LFg1;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, LJN1;->h:Z

    if-nez v0, :cond_0

    const-string v0, "overscrollEffect"

    iget-object v1, p0, LJN1;->i:Ls9;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_0
    iget-boolean v0, p0, LJN1;->c:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v1, "enabled"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, LJN1;->d:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v1, "reverseScrolling"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flingBehavior"

    iget-object v1, p0, LJN1;->e:La90;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "interactionSource"

    iget-object v1, p0, LJN1;->f:Ls31;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bringIntoViewSpec"

    iget-object v1, p0, LJN1;->g:LJq;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 10

    move-object v0, p1

    check-cast v0, LLN1;

    iget-object v4, p0, LJN1;->f:Ls31;

    iget-object v2, p0, LJN1;->g:LJq;

    iget-object v1, p0, LJN1;->i:Ls9;

    iget-object v3, p0, LJN1;->e:La90;

    iget-object v5, p0, LJN1;->b:LFg1;

    iget-object v6, p0, LJN1;->a:LdO1;

    iget-boolean v7, p0, LJN1;->h:Z

    iget-boolean v8, p0, LJN1;->c:Z

    iget-boolean v9, p0, LJN1;->d:Z

    invoke-virtual/range {v0 .. v9}, LLN1;->w0(Ls9;LJq;La90;Ls31;LFg1;LdO1;ZZZ)V

    return-void
.end method
