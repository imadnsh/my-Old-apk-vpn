.class public final LEo1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHu0;


# instance fields
.field public final a:Z

.field public final b:F

.field public final c:LV31;


# direct methods
.method public constructor <init>(ZFLV31;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LEo1;->a:Z

    iput p2, p0, LEo1;->b:F

    iput-object p3, p0, LEo1;->c:LV31;

    return-void
.end method


# virtual methods
.method public final b(LSx0;LfC;)LIu0;
    .locals 11

    const v0, 0x3aef0613

    invoke-virtual {p2, v0}, LfC;->Y(I)V

    sget-object v0, LoJ1;->a:LD02;

    invoke-virtual {p2, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LnJ1;

    iget-object v1, p0, LEo1;->c:LV31;

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lzz;

    iget-wide v2, v2, Lzz;->a:J

    const-wide/16 v4, 0x10

    cmp-long v2, v2, v4

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    const v2, 0x2d79bafc

    invoke-virtual {p2, v2}, LfC;->Y(I)V

    invoke-virtual {p2, v3}, LfC;->p(Z)V

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lzz;

    iget-wide v1, v1, Lzz;->a:J

    goto :goto_0

    :cond_0
    const v1, 0x2d7a9cb4

    invoke-virtual {p2, v1}, LfC;->Y(I)V

    invoke-interface {v0, p2}, LnJ1;->b(LfC;)J

    move-result-wide v1

    invoke-virtual {p2, v3}, LfC;->p(Z)V

    :goto_0
    new-instance v4, Lzz;

    invoke-direct {v4, v1, v2}, Lzz;-><init>(J)V

    invoke-static {v4, p2}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v8

    invoke-interface {v0, p2}, LnJ1;->a(LfC;)LcJ1;

    move-result-object v0

    invoke-static {v0, p2}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v9

    const v0, 0x13be9e37

    invoke-virtual {p2, v0}, LfC;->Y(I)V

    sget-object v0, LP8;->f:LD02;

    invoke-virtual {p2, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-static {v0}, LGz0;->t(Landroid/view/View;)Landroid/view/ViewGroup;

    move-result-object v10

    invoke-virtual {p2, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p2, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p2, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LWB;->a:LZ81;

    if-nez v0, :cond_1

    if-ne v1, v2, :cond_2

    :cond_1
    new-instance v5, LDa;

    iget-boolean v6, p0, LEo1;->a:Z

    iget v7, p0, LEo1;->b:F

    invoke-direct/range {v5 .. v10}, LDa;-><init>(ZFLV31;LV31;Landroid/view/ViewGroup;)V

    invoke-virtual {p2, v5}, LfC;->j0(Ljava/lang/Object;)V

    move-object v1, v5

    :cond_2
    check-cast v1, LDa;

    invoke-virtual {p2, v3}, LfC;->p(Z)V

    invoke-virtual {p2, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p2, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_3

    if-ne v4, v2, :cond_4

    :cond_3
    new-instance v4, LbJ1;

    const/4 v0, 0x0

    invoke-direct {v4, p1, v1, v0}, LbJ1;-><init>(LSx0;LDa;LyF;)V

    invoke-virtual {p2, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_4
    check-cast v4, Lkotlin/jvm/functions/Function2;

    invoke-static {v1, p1, v4, p2}, LGz0;->i(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LXB;)V

    invoke-virtual {p2, v3}, LfC;->p(Z)V

    return-object v1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, p1, LEo1;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    check-cast p1, LEo1;

    iget-boolean v0, p1, LEo1;->a:Z

    iget-boolean v1, p0, LEo1;->a:Z

    if-eq v1, v0, :cond_2

    goto :goto_0

    :cond_2
    iget v0, p0, LEo1;->b:F

    iget v1, p1, LEo1;->b:F

    invoke-static {v0, v1}, LGV;->b(FF)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    iget-object v0, p0, LEo1;->c:LV31;

    iget-object p1, p1, LEo1;->c:LV31;

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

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
    .locals 3

    iget-boolean v0, p0, LEo1;->a:Z

    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget v2, p0, LEo1;->b:F

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget-object v1, p0, LEo1;->c:LV31;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method
