.class public final synthetic LK9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LdI;Lvd1;LB82;LeN0;LAX1;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, LK9;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LK9;->c:Ljava/lang/Object;

    iput-object p2, p0, LK9;->d:Ljava/lang/Object;

    iput-object p3, p0, LK9;->b:Ljava/lang/Object;

    iput-object p4, p0, LK9;->e:Ljava/lang/Object;

    iput-object p5, p0, LK9;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p6, p0, LK9;->a:I

    iput-object p1, p0, LK9;->b:Ljava/lang/Object;

    iput-object p2, p0, LK9;->c:Ljava/lang/Object;

    iput-object p3, p0, LK9;->d:Ljava/lang/Object;

    iput-object p4, p0, LK9;->e:Ljava/lang/Object;

    iput-object p5, p0, LK9;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    move-object/from16 v0, p0

    iget v1, v0, LK9;->a:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x1

    iget-object v6, v0, LK9;->f:Ljava/lang/Object;

    iget-object v7, v0, LK9;->e:Ljava/lang/Object;

    iget-object v8, v0, LK9;->b:Ljava/lang/Object;

    iget-object v9, v0, LK9;->d:Ljava/lang/Object;

    iget-object v10, v0, LK9;->c:Ljava/lang/Object;

    packed-switch v1, :pswitch_data_0

    check-cast v10, LdI;

    check-cast v9, Lvd1;

    check-cast v8, LB82;

    check-cast v7, LeN0;

    check-cast v6, LAX1;

    move-object/from16 v1, p1

    check-cast v1, LKE;

    check-cast v1, LwJ0;

    invoke-virtual {v1}, LwJ0;->a()V

    iget-object v11, v1, LwJ0;->a:Lvu;

    iget-object v10, v10, LdI;->c:LKl1;

    invoke-virtual {v10}, LKl1;->h()F

    move-result v10

    const/4 v12, 0x0

    cmpg-float v13, v10, v12

    if-nez v13, :cond_0

    goto/16 :goto_a

    :cond_0
    iget-wide v13, v8, LB82;->b:J

    sget v8, Lv92;->c:I

    const/16 v8, 0x20

    shr-long/2addr v13, v8

    long-to-int v13, v13

    invoke-interface {v9, v13}, Lvd1;->N(I)I

    move-result v9

    invoke-virtual {v7}, LeN0;->d()Lf92;

    move-result-object v7

    if-eqz v7, :cond_1

    iget-object v7, v7, Lf92;->a:Le92;

    invoke-virtual {v7, v9}, Le92;->c(I)LiE1;

    move-result-object v7

    goto :goto_0

    :cond_1
    new-instance v7, LiE1;

    invoke-direct {v7, v12, v12, v12, v12}, LiE1;-><init>(FFFF)V

    :goto_0
    sget v9, LH72;->a:F

    invoke-virtual {v1, v9}, LwJ0;->f0(F)F

    move-result v1

    float-to-double v12, v1

    invoke-static {v12, v13}, Ljava/lang/Math;->floor(D)D

    move-result-wide v12

    double-to-float v1, v12

    const/high16 v9, 0x3f800000    # 1.0f

    cmpg-float v12, v1, v9

    if-gez v12, :cond_2

    move v1, v9

    :cond_2
    iget v9, v7, LiE1;->a:F

    const/4 v12, 0x2

    int-to-float v13, v12

    div-float v13, v1, v13

    add-float/2addr v9, v13

    invoke-interface {v11}, LIW;->b()J

    move-result-wide v14

    shr-long/2addr v14, v8

    long-to-int v14, v14

    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v14

    sub-float/2addr v14, v13

    cmpl-float v15, v9, v14

    if-lez v15, :cond_3

    move v9, v14

    :cond_3
    cmpg-float v14, v9, v13

    if-gez v14, :cond_4

    goto :goto_1

    :cond_4
    move v13, v9

    :goto_1
    float-to-int v9, v1

    rem-int/2addr v9, v12

    if-ne v9, v5, :cond_5

    float-to-double v12, v13

    invoke-static {v12, v13}, Ljava/lang/Math;->floor(D)D

    move-result-wide v12

    double-to-float v9, v12

    const/high16 v12, 0x3f000000    # 0.5f

    add-float/2addr v9, v12

    goto :goto_2

    :cond_5
    float-to-double v12, v13

    invoke-static {v12, v13}, Ljava/lang/Math;->rint(D)D

    move-result-wide v12

    double-to-float v9, v12

    :goto_2
    iget v12, v7, LiE1;->b:F

    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v13

    int-to-long v13, v13

    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v12

    move/from16 p1, v8

    move v15, v9

    int-to-long v8, v12

    shl-long v12, v13, p1

    const-wide v16, 0xffffffffL

    and-long v8, v8, v16

    or-long v19, v12, v8

    iget v7, v7, LiE1;->d:F

    invoke-static {v15}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v8

    int-to-long v8, v8

    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v7

    int-to-long v12, v7

    shl-long v7, v8, p1

    and-long v12, v12, v16

    or-long v21, v7, v12

    iget-object v7, v11, Lvu;->a:Luu;

    iget-object v7, v7, Luu;->c:Ltu;

    iget-object v8, v11, Lvu;->d:Laa;

    if-nez v8, :cond_6

    invoke-static {}, LH02;->e()Laa;

    move-result-object v8

    invoke-virtual {v8, v5}, Laa;->n(I)V

    iput-object v8, v11, Lvu;->d:Laa;

    :cond_6
    invoke-interface {v11}, LIW;->b()J

    move-result-wide v11

    invoke-virtual {v6, v11, v12, v8, v10}, LAX1;->applyTo-Pq9zytI(JLfl1;F)V

    iget-object v6, v8, Laa;->b:Ljava/lang/Object;

    check-cast v6, Landroid/graphics/Paint;

    iget-object v9, v8, Laa;->d:Ljava/lang/Object;

    check-cast v9, LDz;

    invoke-static {v9, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_7

    invoke-virtual {v8, v3}, Laa;->h(LDz;)V

    :cond_7
    iget v3, v8, Laa;->a:I

    const/4 v9, 0x3

    if-ne v3, v9, :cond_8

    goto :goto_3

    :cond_8
    invoke-virtual {v8, v9}, Laa;->f(I)V

    :goto_3
    invoke-virtual {v6}, Landroid/graphics/Paint;->getStrokeWidth()F

    move-result v3

    cmpg-float v3, v3, v1

    if-nez v3, :cond_9

    goto :goto_4

    :cond_9
    invoke-virtual {v8, v1}, Laa;->m(F)V

    :goto_4
    invoke-virtual {v6}, Landroid/graphics/Paint;->getStrokeMiter()F

    move-result v1

    const/high16 v3, 0x40800000    # 4.0f

    cmpg-float v1, v1, v3

    if-nez v1, :cond_a

    goto :goto_5

    :cond_a
    iget-object v1, v8, Laa;->b:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Paint;

    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setStrokeMiter(F)V

    :goto_5
    invoke-virtual {v8}, Laa;->c()I

    move-result v1

    if-nez v1, :cond_b

    goto :goto_6

    :cond_b
    invoke-virtual {v8, v4}, Laa;->k(I)V

    :goto_6
    invoke-virtual {v8}, Laa;->d()I

    move-result v1

    if-nez v1, :cond_c

    goto :goto_7

    :cond_c
    invoke-virtual {v8, v4}, Laa;->l(I)V

    :goto_7
    invoke-virtual {v6}, Landroid/graphics/Paint;->isFilterBitmap()Z

    move-result v1

    if-ne v1, v5, :cond_d

    :goto_8
    move-object/from16 v18, v7

    move-object/from16 v23, v8

    goto :goto_9

    :cond_d
    invoke-virtual {v8, v5}, Laa;->i(I)V

    goto :goto_8

    :goto_9
    invoke-interface/range {v18 .. v23}, Ltu;->k(JJLfl1;)V

    :goto_a
    return-object v2

    :pswitch_0
    check-cast v8, LcT;

    check-cast v10, LYE1;

    check-cast v9, LVE1;

    check-cast v7, LlO1;

    check-cast v6, LTE1;

    move-object/from16 v1, p1

    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    iget-object v2, v8, LcT;->f:Ljava/lang/Object;

    check-cast v2, Ljr;

    invoke-static {v2}, LcT;->g(Ljr;)Li21;

    move-result-object v2

    if-eqz v2, :cond_e

    invoke-virtual {v8, v2}, LcT;->h(Li21;)V

    iget-object v3, v10, LYE1;->a:Ljava/lang/Object;

    check-cast v3, Li21;

    invoke-virtual {v3, v2}, Li21;->a(Li21;)Li21;

    move-result-object v3

    iput-object v3, v10, LYE1;->a:Ljava/lang/Object;

    iget-wide v10, v3, Li21;->a:J

    invoke-virtual {v7, v10, v11}, LlO1;->e(J)J

    move-result-wide v10

    invoke-virtual {v7, v10, v11}, LlO1;->i(J)F

    move-result v3

    iput v3, v9, LVE1;->a:F

    sub-float/2addr v3, v1

    invoke-static {v3}, Lh21;->a(F)Z

    move-result v1

    xor-int/2addr v1, v5

    iput-boolean v1, v6, LTE1;->a:Z

    :cond_e
    if-eqz v2, :cond_f

    move v4, v5

    :cond_f
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    return-object v1

    :pswitch_1
    check-cast v8, LB82;

    check-cast v10, LQ9;

    check-cast v9, LZr0;

    check-cast v7, LIb;

    check-cast v6, Lkotlin/jvm/functions/Function1;

    move-object/from16 v1, p1

    check-cast v1, LfN0;

    iget-object v4, v10, LQ9;->a:LXM0;

    iput-object v8, v1, LfN0;->h:LB82;

    iput-object v9, v1, LfN0;->i:LZr0;

    iput-object v7, v1, LfN0;->c:Lkotlin/jvm/functions/Function1;

    iput-object v6, v1, LfN0;->d:Lkotlin/jvm/functions/Function1;

    if-eqz v4, :cond_10

    iget-object v5, v4, LXM0;->b:LeN0;

    goto :goto_b

    :cond_10
    move-object v5, v3

    :goto_b
    iput-object v5, v1, LfN0;->e:LeN0;

    if-eqz v4, :cond_11

    iget-object v5, v4, LXM0;->c:Lq82;

    goto :goto_c

    :cond_11
    move-object v5, v3

    :goto_c
    iput-object v5, v1, LfN0;->f:Lq82;

    if-eqz v4, :cond_12

    sget-object v3, LTC;->s:LD02;

    invoke-static {v4, v3}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LBn2;

    :cond_12
    iput-object v3, v1, LfN0;->g:LBn2;

    return-object v2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
