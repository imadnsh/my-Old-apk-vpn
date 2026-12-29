.class public final LsM0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LLW1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LdO1;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LXk1;LqF;LNk1;)V
    .locals 0

    const/4 p3, 0x1

    iput p3, p0, LsM0;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LsM0;->b:LdO1;

    iput-object p2, p0, LsM0;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LxM0;LMW1;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LsM0;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LsM0;->b:LdO1;

    iput-object p2, p0, LsM0;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(F)F
    .locals 18

    move-object/from16 v0, p0

    move/from16 v1, p1

    iget v2, v0, LsM0;->a:I

    packed-switch v2, :pswitch_data_0

    iget-object v2, v0, LsM0;->b:LdO1;

    check-cast v2, LXk1;

    invoke-virtual {v2}, LXk1;->l()LKk1;

    move-result-object v3

    iget-object v3, v3, LKk1;->n:LMW1;

    invoke-virtual {v2}, LXk1;->l()LKk1;

    move-result-object v4

    iget-object v4, v4, LKk1;->a:Ljava/util/List;

    move-object v5, v4

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v5

    const/high16 v7, 0x7f800000    # Float.POSITIVE_INFINITY

    const/4 v8, 0x0

    move v10, v7

    const/high16 v9, -0x800000    # Float.NEGATIVE_INFINITY

    :goto_0
    const/4 v11, 0x0

    if-ge v8, v5, :cond_2

    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LqX0;

    invoke-virtual {v2}, LXk1;->l()LKk1;

    move-result-object v13

    invoke-static {v13}, LUv2;->I(LKk1;)I

    move-result v13

    invoke-virtual {v2}, LXk1;->l()LKk1;

    move-result-object v14

    iget v14, v14, LKk1;->f:I

    neg-int v14, v14

    invoke-virtual {v2}, LXk1;->l()LKk1;

    move-result-object v15

    iget v15, v15, LKk1;->d:I

    const/high16 v16, -0x800000    # Float.NEGATIVE_INFINITY

    invoke-virtual {v2}, LXk1;->l()LKk1;

    move-result-object v6

    iget v6, v6, LKk1;->b:I

    iget v12, v12, LqX0;->j:I

    invoke-virtual {v2}, LXk1;->m()I

    invoke-interface {v3, v13, v6, v14, v15}, LMW1;->h(IIII)I

    move-result v6

    int-to-float v6, v6

    int-to-float v12, v12

    sub-float/2addr v12, v6

    cmpg-float v6, v12, v11

    if-gtz v6, :cond_0

    cmpl-float v6, v12, v9

    if-lez v6, :cond_0

    move v9, v12

    :cond_0
    cmpl-float v6, v12, v11

    if-ltz v6, :cond_1

    cmpg-float v6, v12, v10

    if-gez v6, :cond_1

    move v10, v12

    :cond_1
    add-int/lit8 v8, v8, 0x1

    goto :goto_0

    :cond_2
    const/high16 v16, -0x800000    # Float.NEGATIVE_INFINITY

    cmpg-float v3, v9, v16

    if-nez v3, :cond_3

    move v9, v10

    :cond_3
    cmpg-float v3, v10, v7

    if-nez v3, :cond_4

    move v10, v9

    :cond_4
    invoke-virtual {v2}, LXk1;->d()Z

    move-result v3

    if-nez v3, :cond_6

    invoke-static {v2, v1}, LsC2;->G(LXk1;F)Z

    move-result v3

    if-eqz v3, :cond_5

    move v9, v11

    move v10, v9

    goto :goto_1

    :cond_5
    move v10, v11

    :cond_6
    :goto_1
    invoke-virtual {v2}, LXk1;->c()Z

    move-result v3

    if-nez v3, :cond_7

    invoke-static {v2, v1}, LsC2;->G(LXk1;F)Z

    move-result v2

    move v9, v11

    if-nez v2, :cond_7

    move v10, v9

    :cond_7
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    iget-object v4, v0, LsM0;->c:Ljava/lang/Object;

    check-cast v4, LqF;

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v4, v1, v5, v6}, LqF;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    cmpg-float v4, v1, v2

    if-nez v4, :cond_8

    goto :goto_2

    :cond_8
    cmpg-float v4, v1, v3

    if-nez v4, :cond_9

    goto :goto_2

    :cond_9
    cmpg-float v4, v1, v11

    if-nez v4, :cond_a

    goto :goto_2

    :cond_a
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Final Snapping Offset Should Be one of "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v2, ", "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v2, " or 0.0"

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lvw0;->c(Ljava/lang/String;)V

    :goto_2
    cmpg-float v2, v1, v7

    if-nez v2, :cond_b

    goto :goto_3

    :cond_b
    cmpg-float v2, v1, v16

    if-nez v2, :cond_c

    goto :goto_3

    :cond_c
    move v11, v1

    :goto_3
    return v11

    :pswitch_0
    iget-object v2, v0, LsM0;->b:LdO1;

    check-cast v2, LxM0;

    invoke-virtual {v2}, LxM0;->h()LoM0;

    move-result-object v3

    iget-object v3, v3, LoM0;->k:Ljava/lang/Object;

    iget-object v4, v0, LsM0;->c:Ljava/lang/Object;

    check-cast v4, LMW1;

    move-object v5, v3

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v5

    const/4 v9, 0x0

    const/high16 v10, -0x800000    # Float.NEGATIVE_INFINITY

    const/high16 v11, 0x7f800000    # Float.POSITIVE_INFINITY

    :goto_4
    const/4 v12, 0x0

    const/4 v13, 0x1

    if-ge v9, v5, :cond_11

    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LpM0;

    instance-of v15, v14, LIL0;

    if-eqz v15, :cond_d

    move-object v15, v14

    check-cast v15, LIL0;

    goto :goto_5

    :cond_d
    const/4 v15, 0x0

    :goto_5
    if-eqz v15, :cond_e

    invoke-interface {v15}, LIL0;->e()Z

    move-result v15

    if-ne v15, v13, :cond_e

    const/high16 v16, -0x800000    # Float.NEGATIVE_INFINITY

    const/high16 v17, 0x7f800000    # Float.POSITIVE_INFINITY

    goto :goto_6

    :cond_e
    invoke-virtual {v2}, LxM0;->h()LoM0;

    move-result-object v13

    invoke-static {v13}, LyB2;->C(LoM0;)I

    move-result v13

    invoke-virtual {v2}, LxM0;->h()LoM0;

    move-result-object v15

    iget v15, v15, LoM0;->l:I

    neg-int v15, v15

    const/high16 v16, -0x800000    # Float.NEGATIVE_INFINITY

    invoke-virtual {v2}, LxM0;->h()LoM0;

    move-result-object v6

    iget v6, v6, LoM0;->p:I

    const/high16 v17, 0x7f800000    # Float.POSITIVE_INFINITY

    iget v7, v14, LpM0;->m:I

    iget v14, v14, LpM0;->l:I

    invoke-virtual {v2}, LxM0;->h()LoM0;

    move-result-object v8

    iget v8, v8, LoM0;->n:I

    invoke-interface {v4, v13, v7, v15, v6}, LMW1;->h(IIII)I

    move-result v6

    int-to-float v6, v6

    int-to-float v7, v14

    sub-float/2addr v7, v6

    cmpg-float v6, v7, v12

    if-gtz v6, :cond_f

    cmpl-float v6, v7, v10

    if-lez v6, :cond_f

    move v10, v7

    :cond_f
    cmpl-float v6, v7, v12

    if-ltz v6, :cond_10

    cmpg-float v6, v7, v11

    if-gez v6, :cond_10

    move v11, v7

    :cond_10
    :goto_6
    add-int/lit8 v9, v9, 0x1

    goto :goto_4

    :cond_11
    const/high16 v16, -0x800000    # Float.NEGATIVE_INFINITY

    const/high16 v17, 0x7f800000    # Float.POSITIVE_INFINITY

    iget-object v2, v2, LxM0;->f:LOl1;

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LoM0;

    iget-object v2, v2, LoM0;->i:LcR;

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v3

    sget v4, LKW1;->a:F

    invoke-interface {v2, v4}, LcR;->f0(F)F

    move-result v2

    cmpg-float v2, v3, v2

    const/4 v3, 0x2

    if-gez v2, :cond_12

    const/4 v8, 0x0

    goto :goto_7

    :cond_12
    cmpl-float v1, v1, v12

    if-lez v1, :cond_13

    move v8, v13

    goto :goto_7

    :cond_13
    move v8, v3

    :goto_7
    if-nez v8, :cond_14

    invoke-static {v11}, Ljava/lang/Math;->abs(F)F

    move-result v1

    invoke-static {v10}, Ljava/lang/Math;->abs(F)F

    move-result v2

    cmpg-float v1, v1, v2

    if-gtz v1, :cond_17

    goto :goto_8

    :cond_14
    if-ne v8, v13, :cond_15

    :goto_8
    move v10, v11

    goto :goto_9

    :cond_15
    if-ne v8, v3, :cond_16

    goto :goto_9

    :cond_16
    move v10, v12

    :cond_17
    :goto_9
    cmpg-float v1, v10, v17

    if-nez v1, :cond_18

    goto :goto_a

    :cond_18
    cmpg-float v1, v10, v16

    if-nez v1, :cond_19

    goto :goto_a

    :cond_19
    move v12, v10

    :goto_a
    return v12

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(FF)F
    .locals 13

    iget v0, p0, LsM0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LsM0;->b:LdO1;

    check-cast v0, LXk1;

    invoke-virtual {v0}, LXk1;->n()I

    move-result v1

    iget-object v2, v0, LXk1;->p:LOl1;

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LKk1;

    iget v2, v2, LKk1;->c:I

    add-int/2addr v2, v1

    const/4 v1, 0x0

    if-nez v2, :cond_0

    goto :goto_2

    :cond_0
    cmpg-float v1, p1, v1

    const/4 v3, 0x1

    if-gez v1, :cond_1

    iget v1, v0, LXk1;->e:I

    add-int/2addr v1, v3

    goto :goto_0

    :cond_1
    iget v1, v0, LXk1;->e:I

    :goto_0
    int-to-float v4, v2

    div-float/2addr p2, v4

    float-to-int p2, p2

    add-int/2addr p2, v1

    invoke-virtual {v0}, LXk1;->m()I

    move-result v4

    const/4 v5, 0x0

    invoke-static {p2, v5, v4}, Lfk0;->r(III)I

    move-result p2

    invoke-virtual {v0}, LXk1;->n()I

    iget-object v4, v0, LXk1;->p:LOl1;

    invoke-virtual {v4}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LKk1;

    iget v4, v4, LKk1;->c:I

    int-to-long v6, v1

    int-to-long v3, v3

    sub-long v8, v6, v3

    const-wide/16 v10, 0x0

    cmp-long v12, v8, v10

    if-gez v12, :cond_2

    move-wide v8, v10

    :cond_2
    long-to-int v8, v8

    add-long/2addr v6, v3

    const-wide/32 v3, 0x7fffffff

    cmp-long v9, v6, v3

    if-lez v9, :cond_3

    move-wide v6, v3

    :cond_3
    long-to-int v3, v6

    invoke-static {p2, v8, v3}, Lfk0;->r(III)I

    move-result p2

    invoke-virtual {v0}, LXk1;->m()I

    move-result v0

    invoke-static {p2, v5, v0}, Lfk0;->r(III)I

    move-result p2

    sub-int/2addr p2, v1

    mul-int/2addr p2, v2

    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    move-result p2

    sub-int/2addr p2, v2

    if-gez p2, :cond_4

    goto :goto_1

    :cond_4
    move v5, p2

    :goto_1
    if-nez v5, :cond_5

    int-to-float v1, v5

    goto :goto_2

    :cond_5
    int-to-float p2, v5

    invoke-static {p1}, Ljava/lang/Math;->signum(F)F

    move-result p1

    mul-float v1, p1, p2

    :goto_2
    return v1

    :pswitch_0
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result p1

    iget-object v0, p0, LsM0;->b:LdO1;

    check-cast v0, LxM0;

    invoke-virtual {v0}, LxM0;->h()LoM0;

    move-result-object v0

    iget-object v1, v0, LoM0;->k:Ljava/lang/Object;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_6

    goto :goto_4

    :cond_6
    iget-object v0, v0, LoM0;->k:Ljava/lang/Object;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LpM0;

    iget v3, v3, LpM0;->m:I

    add-int/2addr v2, v3

    goto :goto_3

    :cond_7
    div-int/2addr v2, v1

    :goto_4
    int-to-float v0, v2

    sub-float/2addr p1, v0

    const/4 v0, 0x0

    cmpg-float v1, p1, v0

    if-gez v1, :cond_8

    move p1, v0

    :cond_8
    invoke-static {p2}, Ljava/lang/Math;->signum(F)F

    move-result p2

    mul-float/2addr p2, p1

    return p2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
