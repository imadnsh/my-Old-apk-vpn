.class public final LZd2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld02;


# instance fields
.field public final a:Lmf2;

.field public final b:LOl1;

.field public final c:LOl1;

.field public final d:LOl1;

.field public final e:LOl1;

.field public final f:LKl1;

.field public g:Z

.field public final h:LOl1;

.field public i:Lpd;

.field public final j:LMl1;

.field public k:Z

.field public final l:LMY1;

.field public final synthetic m:Lde2;


# direct methods
.method public constructor <init>(Lde2;Ljava/lang/Object;Lpd;Lmf2;)V
    .locals 9

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZd2;->m:Lde2;

    iput-object p4, p0, LZd2;->a:Lmf2;

    invoke-static {p2}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LZd2;->b:LOl1;

    const/4 v0, 0x7

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object v0

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    iput-object v0, p0, LZd2;->c:LOl1;

    new-instance v3, Lj62;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Lf80;

    invoke-virtual {p1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v7

    move-object v6, p2

    move-object v8, p3

    move-object v5, p4

    invoke-direct/range {v3 .. v8}, Lj62;-><init>(Lid;Lmf2;Ljava/lang/Object;Ljava/lang/Object;Lpd;)V

    invoke-static {v3}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LZd2;->d:LOl1;

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LZd2;->e:LOl1;

    new-instance p1, LKl1;

    const/high16 p2, -0x40800000    # -1.0f

    invoke-direct {p1, p2}, LKl1;-><init>(F)V

    iput-object p1, p0, LZd2;->f:LKl1;

    invoke-static {v6}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LZd2;->h:LOl1;

    iput-object v8, p0, LZd2;->i:Lpd;

    invoke-virtual {p0}, LZd2;->b()Lj62;

    move-result-object p1

    invoke-virtual {p1}, Lj62;->d()J

    move-result-wide p1

    new-instance p3, LMl1;

    invoke-direct {p3, p1, p2}, LMl1;-><init>(J)V

    iput-object p3, p0, LZd2;->j:LMl1;

    sget-object p1, LOp2;->a:Ljava/lang/Object;

    invoke-interface {p1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    move-object p4, v5

    check-cast p4, Lnf2;

    iget-object p2, p4, Lnf2;->a:Lkotlin/jvm/functions/Function1;

    invoke-interface {p2, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lpd;

    invoke-virtual {p2}, Lpd;->b()I

    move-result p3

    const/4 p4, 0x0

    :goto_0
    if-ge p4, p3, :cond_0

    invoke-virtual {p2, p1, p4}, Lpd;->e(FI)V

    add-int/lit8 p4, p4, 0x1

    goto :goto_0

    :cond_0
    iget-object p1, p0, LZd2;->a:Lmf2;

    check-cast p1, Lnf2;

    iget-object p1, p1, Lnf2;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    :cond_1
    const/4 p1, 0x3

    invoke-static {v1, p1, v2}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object p1

    iput-object p1, p0, LZd2;->l:LMY1;

    return-void
.end method


# virtual methods
.method public final b()Lj62;
    .locals 1

    iget-object v0, p0, LZd2;->d:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj62;

    return-object v0
.end method

.method public final d()V
    .locals 4

    iget-object v0, p0, LZd2;->f:LKl1;

    invoke-virtual {v0}, LKl1;->h()F

    move-result v0

    const/high16 v1, -0x40800000    # -1.0f

    cmpg-float v0, v0, v1

    if-nez v0, :cond_1

    const/4 v0, 0x1

    iput-boolean v0, p0, LZd2;->k:Z

    invoke-virtual {p0}, LZd2;->b()Lj62;

    move-result-object v0

    iget-object v0, v0, Lj62;->c:Ljava/lang/Object;

    invoke-virtual {p0}, LZd2;->b()Lj62;

    move-result-object v1

    iget-object v1, v1, Lj62;->d:Ljava/lang/Object;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    iget-object v1, p0, LZd2;->h:LOl1;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LZd2;->b()Lj62;

    move-result-object v0

    iget-object v0, v0, Lj62;->c:Ljava/lang/Object;

    invoke-virtual {v1, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-virtual {p0}, LZd2;->b()Lj62;

    move-result-object v0

    const-wide/16 v2, 0x0

    invoke-virtual {v0, v2, v3}, Lj62;->f(J)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v1, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p0}, LZd2;->b()Lj62;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, Lj62;->b(J)Lpd;

    move-result-object v0

    iput-object v0, p0, LZd2;->i:Lpd;

    :cond_1
    return-void
.end method

.method public final e(Ljava/lang/Object;Z)V
    .locals 17

    move-object/from16 v0, p0

    iget-object v1, v0, LZd2;->m:Lde2;

    iget-object v2, v1, Lde2;->h:LOl1;

    iget-object v3, v0, LZd2;->b:LOl1;

    invoke-virtual {v3}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v4

    const/4 v5, 0x0

    invoke-static {v5, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    iget-object v5, v0, LZd2;->j:LMl1;

    iget-object v6, v0, LZd2;->d:LOl1;

    iget-object v8, v0, LZd2;->l:LMY1;

    if-eqz v4, :cond_0

    new-instance v7, Lj62;

    iget-object v1, v0, LZd2;->i:Lpd;

    invoke-virtual {v1}, Lpd;->c()Lpd;

    move-result-object v12

    iget-object v9, v0, LZd2;->a:Lmf2;

    move-object/from16 v11, p1

    move-object/from16 v10, p1

    invoke-direct/range {v7 .. v12}, Lj62;-><init>(Lid;Lmf2;Ljava/lang/Object;Ljava/lang/Object;Lpd;)V

    invoke-virtual {v6, v7}, LOl1;->setValue(Ljava/lang/Object;)V

    const/4 v1, 0x1

    iput-boolean v1, v0, LZd2;->g:Z

    invoke-virtual {v0}, LZd2;->b()Lj62;

    move-result-object v1

    invoke-virtual {v1}, Lj62;->d()J

    move-result-wide v1

    invoke-virtual {v5, v1, v2}, LMl1;->i(J)V

    return-void

    :cond_0
    iget-object v4, v0, LZd2;->c:LOl1;

    if-eqz p2, :cond_1

    iget-boolean v7, v0, LZd2;->k:Z

    if-nez v7, :cond_1

    invoke-virtual {v4}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lf80;

    instance-of v7, v7, LMY1;

    if-eqz v7, :cond_2

    invoke-virtual {v4}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v4

    move-object v8, v4

    check-cast v8, Lf80;

    goto :goto_0

    :cond_1
    invoke-virtual {v4}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v4

    move-object v8, v4

    check-cast v8, Lf80;

    :cond_2
    :goto_0
    invoke-virtual {v1}, Lde2;->e()J

    move-result-wide v9

    const-wide/16 v15, 0x0

    cmp-long v4, v9, v15

    if-gtz v4, :cond_3

    move-object v10, v8

    goto :goto_1

    :cond_3
    invoke-virtual {v1}, Lde2;->e()J

    move-result-wide v9

    new-instance v4, LMZ1;

    invoke-direct {v4, v8, v9, v10}, LMZ1;-><init>(Lf80;J)V

    move-object v10, v4

    :goto_1
    new-instance v9, Lj62;

    invoke-virtual {v3}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v13

    iget-object v14, v0, LZd2;->i:Lpd;

    iget-object v11, v0, LZd2;->a:Lmf2;

    move-object/from16 v12, p1

    invoke-direct/range {v9 .. v14}, Lj62;-><init>(Lid;Lmf2;Ljava/lang/Object;Ljava/lang/Object;Lpd;)V

    invoke-virtual {v6, v9}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v0}, LZd2;->b()Lj62;

    move-result-object v3

    invoke-virtual {v3}, Lj62;->d()J

    move-result-wide v3

    invoke-virtual {v5, v3, v4}, LMl1;->i(J)V

    const/4 v3, 0x0

    iput-boolean v3, v0, LZd2;->g:Z

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v2, v4}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v1}, Lde2;->g()Z

    move-result v4

    if-eqz v4, :cond_5

    iget-object v1, v1, Lde2;->i:LlX1;

    invoke-virtual {v1}, LlX1;->size()I

    move-result v4

    move-wide v5, v15

    :goto_2
    if-ge v3, v4, :cond_4

    invoke-virtual {v1, v3}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LZd2;

    iget-object v8, v7, LZd2;->j:LMl1;

    invoke-virtual {v8}, LMl1;->h()J

    move-result-wide v8

    invoke-static {v5, v6, v8, v9}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v5

    invoke-virtual {v7}, LZd2;->d()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_4
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v2, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_5
    return-void
.end method

.method public final f(Ljava/lang/Object;Ljava/lang/Object;Lf80;)V
    .locals 1

    iget-object v0, p0, LZd2;->b:LOl1;

    invoke-virtual {v0, p2}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, LZd2;->c:LOl1;

    invoke-virtual {v0, p3}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p0}, LZd2;->b()Lj62;

    move-result-object p3

    iget-object p3, p3, Lj62;->d:Ljava/lang/Object;

    invoke-static {p3, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_0

    invoke-virtual {p0}, LZd2;->b()Lj62;

    move-result-object p3

    iget-object p3, p3, Lj62;->c:Ljava/lang/Object;

    invoke-static {p3, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    return-void

    :cond_0
    const/4 p2, 0x0

    invoke-virtual {p0, p1, p2}, LZd2;->e(Ljava/lang/Object;Z)V

    return-void
.end method

.method public final g(Ljava/lang/Object;Lf80;)V
    .locals 7

    iget-boolean v0, p0, LZd2;->g:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LZd2;->b:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    iget-object v2, p0, LZd2;->f:LKl1;

    const/high16 v3, -0x40800000    # -1.0f

    if-eqz v1, :cond_1

    invoke-virtual {v2}, LKl1;->h()F

    move-result v1

    cmpg-float v1, v1, v3

    if-nez v1, :cond_1

    :goto_0
    return-void

    :cond_1
    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, LZd2;->c:LOl1;

    invoke-virtual {v0, p2}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v2}, LKl1;->h()F

    move-result p2

    const/high16 v0, -0x3fc00000    # -3.0f

    cmpg-float p2, p2, v0

    iget-object v1, p0, LZd2;->h:LOl1;

    if-nez p2, :cond_2

    move-object p2, p1

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p2

    :goto_1
    iget-object v4, p0, LZd2;->e:LOl1;

    invoke-virtual {v4}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    const/4 v6, 0x1

    xor-int/2addr v5, v6

    invoke-virtual {p0, p2, v5}, LZd2;->e(Ljava/lang/Object;Z)V

    invoke-virtual {v2}, LKl1;->h()F

    move-result p2

    cmpg-float p2, p2, v0

    const/4 v5, 0x0

    if-nez p2, :cond_3

    goto :goto_2

    :cond_3
    move v6, v5

    :goto_2
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {v4, p2}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v2}, LKl1;->h()F

    move-result p2

    const/4 v4, 0x0

    cmpl-float p2, p2, v4

    if-ltz p2, :cond_4

    invoke-virtual {p0}, LZd2;->b()Lj62;

    move-result-object p1

    invoke-virtual {p1}, Lj62;->d()J

    move-result-wide p1

    invoke-virtual {p0}, LZd2;->b()Lj62;

    move-result-object v0

    long-to-float p1, p1

    invoke-virtual {v2}, LKl1;->h()F

    move-result p2

    mul-float/2addr p2, p1

    float-to-long p1, p2

    invoke-virtual {v0, p1, p2}, Lj62;->f(J)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v1, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    goto :goto_3

    :cond_4
    invoke-virtual {v2}, LKl1;->h()F

    move-result p2

    cmpg-float p2, p2, v0

    if-nez p2, :cond_5

    invoke-virtual {v1, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_5
    :goto_3
    iput-boolean v5, p0, LZd2;->g:Z

    invoke-virtual {v2, v3}, LKl1;->i(F)V

    return-void
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LZd2;->h:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "current value: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LZd2;->h:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", target: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LZd2;->b:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", spec: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LZd2;->c:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lf80;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
