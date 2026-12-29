.class public final Lza2;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LnJ0;


# instance fields
.field public a:LSx0;

.field public b:Z

.field public c:Z

.field public d:LMb;

.field public e:LMb;

.field public f:F

.field public g:F


# virtual methods
.method public final getShouldAutoInvalidate()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 5

    invoke-static {p3, p4}, LqE;->h(J)I

    move-result v0

    invoke-interface {p2, v0}, LSy0;->c(I)I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    invoke-static {p3, p4}, LqE;->g(J)I

    move-result p3

    invoke-interface {p2, p3}, LSy0;->N(I)I

    move-result p3

    if-eqz p3, :cond_0

    move p3, v2

    goto :goto_0

    :cond_0
    move p3, v1

    :goto_0
    iget-boolean p4, p0, Lza2;->c:Z

    if-eqz p4, :cond_1

    sget p3, Lq42;->a:F

    goto :goto_2

    :cond_1
    if-nez p3, :cond_3

    iget-boolean p3, p0, Lza2;->b:Z

    if-eqz p3, :cond_2

    goto :goto_1

    :cond_2
    sget p3, Lp42;->b:F

    goto :goto_2

    :cond_3
    :goto_1
    sget p3, Lp42;->a:F

    :goto_2
    invoke-interface {p1, p3}, LcR;->f0(F)F

    move-result p3

    iget-object p4, p0, Lza2;->e:LMb;

    if-eqz p4, :cond_4

    invoke-virtual {p4}, LMb;->d()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/Number;

    invoke-virtual {p4}, Ljava/lang/Number;->floatValue()F

    move-result p4

    goto :goto_3

    :cond_4
    move p4, p3

    :goto_3
    float-to-int p4, p4

    if-ltz p4, :cond_5

    move v0, v2

    goto :goto_4

    :cond_5
    move v0, v1

    :goto_4
    if-ltz p4, :cond_6

    move v1, v2

    :cond_6
    and-int/2addr v0, v1

    if-nez v0, :cond_7

    const-string v0, "width and height must be >= 0"

    invoke-static {v0}, Luw0;->a(Ljava/lang/String;)V

    :cond_7
    invoke-static {p4, p4, p4, p4}, LtE;->h(IIII)J

    move-result-wide v0

    invoke-interface {p2, v0, v1}, LiX0;->P(J)Leo1;

    move-result-object p2

    sget v0, Lp42;->d:F

    invoke-interface {p1, p3}, LcR;->Y(F)F

    move-result v1

    sub-float/2addr v0, v1

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr v0, v1

    invoke-interface {p1, v0}, LcR;->f0(F)F

    move-result v0

    sget v1, Lp42;->c:F

    sget v2, Lp42;->a:F

    sub-float/2addr v1, v2

    sget v2, Lp42;->e:F

    sub-float/2addr v1, v2

    invoke-interface {p1, v1}, LcR;->f0(F)F

    move-result v1

    iget-boolean v2, p0, Lza2;->c:Z

    if-eqz v2, :cond_8

    iget-boolean v3, p0, Lza2;->b:Z

    if-eqz v3, :cond_8

    sget v0, Lq42;->e:F

    invoke-interface {p1, v0}, LcR;->f0(F)F

    move-result v0

    sub-float v0, v1, v0

    goto :goto_5

    :cond_8
    if-eqz v2, :cond_9

    iget-boolean v2, p0, Lza2;->b:Z

    if-nez v2, :cond_9

    sget v0, Lq42;->e:F

    invoke-interface {p1, v0}, LcR;->f0(F)F

    move-result v0

    goto :goto_5

    :cond_9
    iget-boolean v2, p0, Lza2;->b:Z

    if-eqz v2, :cond_a

    move v0, v1

    :cond_a
    :goto_5
    iget-object v1, p0, Lza2;->e:LMb;

    const/4 v2, 0x0

    if-eqz v1, :cond_b

    iget-object v1, v1, LMb;->e:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Float;

    goto :goto_6

    :cond_b
    move-object v1, v2

    :goto_6
    invoke-static {p3, v1}, Lbz0;->j(FLjava/lang/Float;)Z

    move-result v1

    const/4 v3, 0x3

    if-nez v1, :cond_c

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v1

    new-instance v4, Lva2;

    invoke-direct {v4, p0, p3, v2}, Lva2;-><init>(Lza2;FLyF;)V

    invoke-static {v1, v2, v2, v4, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_c
    iget-object v1, p0, Lza2;->d:LMb;

    if-eqz v1, :cond_d

    iget-object v1, v1, LMb;->e:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Float;

    goto :goto_7

    :cond_d
    move-object v1, v2

    :goto_7
    invoke-static {v0, v1}, Lbz0;->j(FLjava/lang/Float;)Z

    move-result v1

    if-nez v1, :cond_e

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v1

    new-instance v4, Lwa2;

    invoke-direct {v4, p0, v0, v2}, Lwa2;-><init>(Lza2;FLyF;)V

    invoke-static {v1, v2, v2, v4, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_e
    iget v1, p0, Lza2;->g:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_f

    iget v1, p0, Lza2;->f:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_f

    iput p3, p0, Lza2;->g:F

    iput v0, p0, Lza2;->f:F

    :cond_f
    new-instance p3, Lxa2;

    invoke-direct {p3, p2, p0, v0}, Lxa2;-><init>(Leo1;Lza2;F)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, p4, p4, p2, p3}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public final onAttach()V
    .locals 4

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v0

    new-instance v1, Lya2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lya2;-><init>(Lza2;LyF;)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method
