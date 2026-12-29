.class public final LOh0;
.super LLQ;
.source "SourceFile"

# interfaces
.implements LHW;


# instance fields
.field public final synthetic c:I

.field public final d:Ls9;

.field public final e:LTY;

.field public f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LZ32;Ls9;LTY;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LOh0;->c:I

    .line 1
    invoke-direct {p0}, LLQ;-><init>()V

    .line 2
    iput-object p2, p0, LOh0;->d:Ls9;

    .line 3
    iput-object p3, p0, LOh0;->e:LTY;

    .line 4
    invoke-virtual {p0, p1}, LLQ;->r0(LJQ;)V

    return-void
.end method

.method public constructor <init>(LZ32;Ls9;LTY;Lrk1;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LOh0;->c:I

    .line 5
    invoke-direct {p0}, LLQ;-><init>()V

    .line 6
    iput-object p2, p0, LOh0;->d:Ls9;

    .line 7
    iput-object p3, p0, LOh0;->e:LTY;

    .line 8
    iput-object p4, p0, LOh0;->f:Ljava/lang/Object;

    .line 9
    invoke-virtual {p0, p1}, LLQ;->r0(LJQ;)V

    return-void
.end method

.method public static u0(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z
    .locals 1

    const/4 v0, 0x0

    cmpg-float v0, p0, v0

    if-nez v0, :cond_0

    invoke-virtual {p1, p2}, Landroid/widget/EdgeEffect;->draw(Landroid/graphics/Canvas;)Z

    move-result p0

    return p0

    :cond_0
    invoke-virtual {p2}, Landroid/graphics/Canvas;->save()I

    move-result v0

    invoke-virtual {p2, p0}, Landroid/graphics/Canvas;->rotate(F)V

    invoke-virtual {p1, p2}, Landroid/widget/EdgeEffect;->draw(Landroid/graphics/Canvas;)Z

    move-result p0

    invoke-virtual {p2, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    return p0
.end method

.method public static v0(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z
    .locals 3

    invoke-virtual {p4}, Landroid/graphics/Canvas;->save()I

    move-result v0

    invoke-virtual {p4, p0}, Landroid/graphics/Canvas;->rotate(F)V

    const/16 p0, 0x20

    shr-long v1, p1, p0

    long-to-int p0, v1

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p0

    const-wide v1, 0xffffffffL

    and-long/2addr p1, v1

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    invoke-virtual {p4, p0, p1}, Landroid/graphics/Canvas;->translate(FF)V

    invoke-virtual {p3, p4}, Landroid/widget/EdgeEffect;->draw(Landroid/graphics/Canvas;)Z

    move-result p0

    invoke-virtual {p4, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    return p0
.end method


# virtual methods
.method public final draw(LKE;)V
    .locals 24

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    iget v0, v1, LOh0;->c:I

    packed-switch v0, :pswitch_data_0

    move-object v0, v2

    check-cast v0, LwJ0;

    iget-object v3, v0, LwJ0;->a:Lvu;

    invoke-interface {v3}, LIW;->b()J

    move-result-wide v4

    iget-object v6, v1, LOh0;->d:Ls9;

    invoke-virtual {v6, v4, v5}, Ls9;->i(J)V

    iget-object v4, v3, Lvu;->b:LHS;

    invoke-virtual {v4}, LHS;->B()Ltu;

    move-result-object v4

    invoke-static {v4}, Le8;->a(Ltu;)Landroid/graphics/Canvas;

    move-result-object v4

    iget-object v5, v6, Ls9;->d:LOl1;

    invoke-virtual {v5}, LOl1;->getValue()Ljava/lang/Object;

    invoke-interface {v3}, LIW;->b()J

    move-result-wide v7

    invoke-static {v7, v8}, LoV1;->e(J)Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-virtual {v0}, LwJ0;->a()V

    goto/16 :goto_19

    :cond_0
    invoke-virtual {v4}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    move-result v5

    iget-object v7, v1, LOh0;->e:LTY;

    if-nez v5, :cond_9

    iget-object v2, v7, LTY;->d:Landroid/widget/EdgeEffect;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Landroid/widget/EdgeEffect;->finish()V

    :cond_1
    iget-object v2, v7, LTY;->e:Landroid/widget/EdgeEffect;

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Landroid/widget/EdgeEffect;->finish()V

    :cond_2
    iget-object v2, v7, LTY;->f:Landroid/widget/EdgeEffect;

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Landroid/widget/EdgeEffect;->finish()V

    :cond_3
    iget-object v2, v7, LTY;->g:Landroid/widget/EdgeEffect;

    if-eqz v2, :cond_4

    invoke-virtual {v2}, Landroid/widget/EdgeEffect;->finish()V

    :cond_4
    iget-object v2, v7, LTY;->h:Landroid/widget/EdgeEffect;

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Landroid/widget/EdgeEffect;->finish()V

    :cond_5
    iget-object v2, v7, LTY;->i:Landroid/widget/EdgeEffect;

    if-eqz v2, :cond_6

    invoke-virtual {v2}, Landroid/widget/EdgeEffect;->finish()V

    :cond_6
    iget-object v2, v7, LTY;->j:Landroid/widget/EdgeEffect;

    if-eqz v2, :cond_7

    invoke-virtual {v2}, Landroid/widget/EdgeEffect;->finish()V

    :cond_7
    iget-object v2, v7, LTY;->k:Landroid/widget/EdgeEffect;

    if-eqz v2, :cond_8

    invoke-virtual {v2}, Landroid/widget/EdgeEffect;->finish()V

    :cond_8
    invoke-virtual {v0}, LwJ0;->a()V

    goto/16 :goto_19

    :cond_9
    sget v5, LZx;->a:F

    invoke-virtual {v0, v5}, LwJ0;->f0(F)F

    move-result v5

    iget-object v8, v7, LTY;->d:Landroid/widget/EdgeEffect;

    invoke-static {v8}, LTY;->f(Landroid/widget/EdgeEffect;)Z

    move-result v8

    if-nez v8, :cond_b

    iget-object v8, v7, LTY;->h:Landroid/widget/EdgeEffect;

    invoke-static {v8}, LTY;->g(Landroid/widget/EdgeEffect;)Z

    move-result v8

    if-nez v8, :cond_b

    iget-object v8, v7, LTY;->e:Landroid/widget/EdgeEffect;

    invoke-static {v8}, LTY;->f(Landroid/widget/EdgeEffect;)Z

    move-result v8

    if-nez v8, :cond_b

    iget-object v8, v7, LTY;->i:Landroid/widget/EdgeEffect;

    invoke-static {v8}, LTY;->g(Landroid/widget/EdgeEffect;)Z

    move-result v8

    if-eqz v8, :cond_a

    goto :goto_0

    :cond_a
    const/4 v8, 0x0

    goto :goto_1

    :cond_b
    :goto_0
    const/4 v8, 0x1

    :goto_1
    iget-object v11, v7, LTY;->f:Landroid/widget/EdgeEffect;

    invoke-static {v11}, LTY;->f(Landroid/widget/EdgeEffect;)Z

    move-result v11

    if-nez v11, :cond_d

    iget-object v11, v7, LTY;->j:Landroid/widget/EdgeEffect;

    invoke-static {v11}, LTY;->g(Landroid/widget/EdgeEffect;)Z

    move-result v11

    if-nez v11, :cond_d

    iget-object v11, v7, LTY;->g:Landroid/widget/EdgeEffect;

    invoke-static {v11}, LTY;->f(Landroid/widget/EdgeEffect;)Z

    move-result v11

    if-nez v11, :cond_d

    iget-object v11, v7, LTY;->k:Landroid/widget/EdgeEffect;

    invoke-static {v11}, LTY;->g(Landroid/widget/EdgeEffect;)Z

    move-result v11

    if-eqz v11, :cond_c

    goto :goto_2

    :cond_c
    const/4 v11, 0x0

    goto :goto_3

    :cond_d
    :goto_2
    const/4 v11, 0x1

    :goto_3
    if-eqz v8, :cond_e

    if-eqz v11, :cond_e

    invoke-virtual {v1}, LOh0;->w0()Landroid/graphics/RenderNode;

    move-result-object v12

    invoke-virtual {v4}, Landroid/graphics/Canvas;->getWidth()I

    move-result v13

    invoke-virtual {v4}, Landroid/graphics/Canvas;->getHeight()I

    move-result v14

    invoke-static {v12, v13, v14}, LBB1;->u(Landroid/graphics/RenderNode;II)V

    goto :goto_4

    :cond_e
    if-eqz v8, :cond_f

    invoke-virtual {v1}, LOh0;->w0()Landroid/graphics/RenderNode;

    move-result-object v12

    invoke-virtual {v4}, Landroid/graphics/Canvas;->getWidth()I

    move-result v13

    invoke-static {v5}, Lfk0;->l0(F)I

    move-result v14

    mul-int/lit8 v14, v14, 0x2

    add-int/2addr v14, v13

    invoke-virtual {v4}, Landroid/graphics/Canvas;->getHeight()I

    move-result v13

    invoke-static {v12, v14, v13}, LBB1;->u(Landroid/graphics/RenderNode;II)V

    goto :goto_4

    :cond_f
    if-eqz v11, :cond_35

    invoke-virtual {v1}, LOh0;->w0()Landroid/graphics/RenderNode;

    move-result-object v12

    invoke-virtual {v4}, Landroid/graphics/Canvas;->getWidth()I

    move-result v13

    invoke-virtual {v4}, Landroid/graphics/Canvas;->getHeight()I

    move-result v14

    invoke-static {v5}, Lfk0;->l0(F)I

    move-result v15

    mul-int/lit8 v15, v15, 0x2

    add-int/2addr v15, v14

    invoke-static {v12, v13, v15}, LBB1;->u(Landroid/graphics/RenderNode;II)V

    :goto_4
    invoke-virtual {v1}, LOh0;->w0()Landroid/graphics/RenderNode;

    move-result-object v12

    invoke-static {v12}, LBB1;->c(Landroid/graphics/RenderNode;)Landroid/graphics/RecordingCanvas;

    move-result-object v12

    iget-object v13, v7, LTY;->j:Landroid/widget/EdgeEffect;

    invoke-static {v13}, LTY;->g(Landroid/widget/EdgeEffect;)Z

    move-result v13

    const/high16 v14, 0x42b40000    # 90.0f

    if-eqz v13, :cond_11

    iget-object v13, v7, LTY;->j:Landroid/widget/EdgeEffect;

    if-nez v13, :cond_10

    sget-object v13, LFg1;->b:LFg1;

    invoke-virtual {v7, v13}, LTY;->a(LFg1;)Landroid/widget/EdgeEffect;

    move-result-object v13

    iput-object v13, v7, LTY;->j:Landroid/widget/EdgeEffect;

    :cond_10
    invoke-static {v14, v13, v12}, LOh0;->u0(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    invoke-virtual {v13}, Landroid/widget/EdgeEffect;->finish()V

    :cond_11
    iget-object v13, v7, LTY;->f:Landroid/widget/EdgeEffect;

    invoke-static {v13}, LTY;->f(Landroid/widget/EdgeEffect;)Z

    move-result v13

    const/high16 v15, 0x43870000    # 270.0f

    const-wide v16, 0xffffffffL

    const/16 v14, 0x1f

    if-eqz v13, :cond_16

    invoke-virtual {v7}, LTY;->c()Landroid/widget/EdgeEffect;

    move-result-object v13

    invoke-static {v15, v13, v12}, LOh0;->u0(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    move-result v18

    iget-object v15, v7, LTY;->f:Landroid/widget/EdgeEffect;

    invoke-static {v15}, LTY;->g(Landroid/widget/EdgeEffect;)Z

    move-result v15

    if-eqz v15, :cond_15

    invoke-virtual {v6}, Ls9;->c()J

    move-result-wide v19

    move v15, v11

    and-long v10, v19, v16

    long-to-int v10, v10

    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v10

    iget-object v11, v7, LTY;->j:Landroid/widget/EdgeEffect;

    if-nez v11, :cond_12

    sget-object v11, LFg1;->b:LFg1;

    invoke-virtual {v7, v11}, LTY;->a(LFg1;)Landroid/widget/EdgeEffect;

    move-result-object v11

    iput-object v11, v7, LTY;->j:Landroid/widget/EdgeEffect;

    :cond_12
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v9, v14, :cond_13

    invoke-static {v13}, Lwe;->c(Landroid/widget/EdgeEffect;)F

    move-result v13

    :goto_5
    move-object/from16 v21, v0

    const/4 v14, 0x1

    goto :goto_6

    :cond_13
    const/4 v13, 0x0

    goto :goto_5

    :goto_6
    int-to-float v0, v14

    sub-float/2addr v0, v10

    const/16 v10, 0x1f

    if-lt v9, v10, :cond_14

    invoke-static {v11, v13, v0}, Lwe;->d(Landroid/widget/EdgeEffect;FF)F

    goto :goto_7

    :cond_14
    invoke-virtual {v11, v13, v0}, Landroid/widget/EdgeEffect;->onPull(FF)V

    goto :goto_7

    :cond_15
    move-object/from16 v21, v0

    move v15, v11

    goto :goto_7

    :cond_16
    move-object/from16 v21, v0

    move v15, v11

    const/16 v18, 0x0

    :goto_7
    iget-object v0, v7, LTY;->h:Landroid/widget/EdgeEffect;

    invoke-static {v0}, LTY;->g(Landroid/widget/EdgeEffect;)Z

    move-result v0

    const/high16 v9, 0x43340000    # 180.0f

    if-eqz v0, :cond_18

    iget-object v0, v7, LTY;->h:Landroid/widget/EdgeEffect;

    if-nez v0, :cond_17

    sget-object v0, LFg1;->a:LFg1;

    invoke-virtual {v7, v0}, LTY;->a(LFg1;)Landroid/widget/EdgeEffect;

    move-result-object v0

    iput-object v0, v7, LTY;->h:Landroid/widget/EdgeEffect;

    :cond_17
    invoke-static {v9, v0, v12}, LOh0;->u0(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    :cond_18
    iget-object v0, v7, LTY;->d:Landroid/widget/EdgeEffect;

    invoke-static {v0}, LTY;->f(Landroid/widget/EdgeEffect;)Z

    move-result v0

    if-eqz v0, :cond_1f

    invoke-virtual {v7}, LTY;->e()Landroid/widget/EdgeEffect;

    move-result-object v0

    const/4 v11, 0x0

    invoke-static {v11, v0, v12}, LOh0;->u0(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    move-result v13

    if-nez v13, :cond_1a

    if-eqz v18, :cond_19

    goto :goto_8

    :cond_19
    const/4 v14, 0x0

    goto :goto_9

    :cond_1a
    :goto_8
    const/4 v14, 0x1

    :goto_9
    iget-object v11, v7, LTY;->d:Landroid/widget/EdgeEffect;

    invoke-static {v11}, LTY;->g(Landroid/widget/EdgeEffect;)Z

    move-result v11

    if-eqz v11, :cond_1e

    invoke-virtual {v6}, Ls9;->c()J

    move-result-wide v22

    const/16 v13, 0x20

    shr-long v10, v22, v13

    long-to-int v10, v10

    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v10

    iget-object v11, v7, LTY;->h:Landroid/widget/EdgeEffect;

    if-nez v11, :cond_1b

    sget-object v11, LFg1;->a:LFg1;

    invoke-virtual {v7, v11}, LTY;->a(LFg1;)Landroid/widget/EdgeEffect;

    move-result-object v11

    iput-object v11, v7, LTY;->h:Landroid/widget/EdgeEffect;

    :cond_1b
    move/from16 v22, v13

    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v9, 0x1f

    if-lt v13, v9, :cond_1c

    invoke-static {v0}, Lwe;->c(Landroid/widget/EdgeEffect;)F

    move-result v0

    goto :goto_a

    :cond_1c
    const/4 v0, 0x0

    :goto_a
    if-lt v13, v9, :cond_1d

    invoke-static {v11, v0, v10}, Lwe;->d(Landroid/widget/EdgeEffect;FF)F

    goto :goto_b

    :cond_1d
    invoke-virtual {v11, v0, v10}, Landroid/widget/EdgeEffect;->onPull(FF)V

    goto :goto_b

    :cond_1e
    const/16 v22, 0x20

    :goto_b
    move/from16 v18, v14

    goto :goto_c

    :cond_1f
    const/16 v22, 0x20

    :goto_c
    iget-object v0, v7, LTY;->k:Landroid/widget/EdgeEffect;

    invoke-static {v0}, LTY;->g(Landroid/widget/EdgeEffect;)Z

    move-result v0

    if-eqz v0, :cond_21

    iget-object v0, v7, LTY;->k:Landroid/widget/EdgeEffect;

    if-nez v0, :cond_20

    sget-object v0, LFg1;->b:LFg1;

    invoke-virtual {v7, v0}, LTY;->a(LFg1;)Landroid/widget/EdgeEffect;

    move-result-object v0

    iput-object v0, v7, LTY;->k:Landroid/widget/EdgeEffect;

    :cond_20
    const/high16 v9, 0x43870000    # 270.0f

    invoke-static {v9, v0, v12}, LOh0;->u0(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    :cond_21
    iget-object v0, v7, LTY;->g:Landroid/widget/EdgeEffect;

    invoke-static {v0}, LTY;->f(Landroid/widget/EdgeEffect;)Z

    move-result v0

    if-eqz v0, :cond_28

    invoke-virtual {v7}, LTY;->d()Landroid/widget/EdgeEffect;

    move-result-object v0

    const/high16 v9, 0x42b40000    # 90.0f

    invoke-static {v9, v0, v12}, LOh0;->u0(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    move-result v9

    if-nez v9, :cond_23

    if-eqz v18, :cond_22

    goto :goto_d

    :cond_22
    const/4 v14, 0x0

    goto :goto_e

    :cond_23
    :goto_d
    const/4 v14, 0x1

    :goto_e
    iget-object v9, v7, LTY;->g:Landroid/widget/EdgeEffect;

    invoke-static {v9}, LTY;->g(Landroid/widget/EdgeEffect;)Z

    move-result v9

    if-eqz v9, :cond_27

    invoke-virtual {v6}, Ls9;->c()J

    move-result-wide v9

    and-long v9, v9, v16

    long-to-int v9, v9

    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v9

    iget-object v10, v7, LTY;->k:Landroid/widget/EdgeEffect;

    if-nez v10, :cond_24

    sget-object v10, LFg1;->b:LFg1;

    invoke-virtual {v7, v10}, LTY;->a(LFg1;)Landroid/widget/EdgeEffect;

    move-result-object v10

    iput-object v10, v7, LTY;->k:Landroid/widget/EdgeEffect;

    :cond_24
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v13, 0x1f

    if-lt v11, v13, :cond_25

    invoke-static {v0}, Lwe;->c(Landroid/widget/EdgeEffect;)F

    move-result v0

    goto :goto_f

    :cond_25
    const/4 v0, 0x0

    :goto_f
    if-lt v11, v13, :cond_26

    invoke-static {v10, v0, v9}, Lwe;->d(Landroid/widget/EdgeEffect;FF)F

    goto :goto_10

    :cond_26
    invoke-virtual {v10, v0, v9}, Landroid/widget/EdgeEffect;->onPull(FF)V

    :cond_27
    :goto_10
    move/from16 v18, v14

    :cond_28
    iget-object v0, v7, LTY;->i:Landroid/widget/EdgeEffect;

    invoke-static {v0}, LTY;->g(Landroid/widget/EdgeEffect;)Z

    move-result v0

    if-eqz v0, :cond_2a

    iget-object v0, v7, LTY;->i:Landroid/widget/EdgeEffect;

    if-nez v0, :cond_29

    sget-object v0, LFg1;->a:LFg1;

    invoke-virtual {v7, v0}, LTY;->a(LFg1;)Landroid/widget/EdgeEffect;

    move-result-object v0

    iput-object v0, v7, LTY;->i:Landroid/widget/EdgeEffect;

    :cond_29
    const/4 v11, 0x0

    invoke-static {v11, v0, v12}, LOh0;->u0(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->finish()V

    goto :goto_11

    :cond_2a
    const/4 v11, 0x0

    :goto_11
    iget-object v0, v7, LTY;->e:Landroid/widget/EdgeEffect;

    invoke-static {v0}, LTY;->f(Landroid/widget/EdgeEffect;)Z

    move-result v0

    if-eqz v0, :cond_31

    invoke-virtual {v7}, LTY;->b()Landroid/widget/EdgeEffect;

    move-result-object v0

    const/high16 v9, 0x43340000    # 180.0f

    invoke-static {v9, v0, v12}, LOh0;->u0(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    move-result v9

    if-nez v9, :cond_2c

    if-eqz v18, :cond_2b

    goto :goto_12

    :cond_2b
    const/4 v10, 0x0

    goto :goto_13

    :cond_2c
    :goto_12
    const/4 v10, 0x1

    :goto_13
    iget-object v9, v7, LTY;->e:Landroid/widget/EdgeEffect;

    invoke-static {v9}, LTY;->g(Landroid/widget/EdgeEffect;)Z

    move-result v9

    if-eqz v9, :cond_30

    invoke-virtual {v6}, Ls9;->c()J

    move-result-wide v13

    shr-long v13, v13, v22

    long-to-int v9, v13

    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v9

    iget-object v13, v7, LTY;->i:Landroid/widget/EdgeEffect;

    if-nez v13, :cond_2d

    sget-object v13, LFg1;->a:LFg1;

    invoke-virtual {v7, v13}, LTY;->a(LFg1;)Landroid/widget/EdgeEffect;

    move-result-object v13

    iput-object v13, v7, LTY;->i:Landroid/widget/EdgeEffect;

    :cond_2d
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v14, 0x1f

    if-lt v7, v14, :cond_2e

    invoke-static {v0}, Lwe;->c(Landroid/widget/EdgeEffect;)F

    move-result v0

    :goto_14
    const/4 v11, 0x1

    goto :goto_15

    :cond_2e
    move v0, v11

    goto :goto_14

    :goto_15
    int-to-float v11, v11

    sub-float/2addr v11, v9

    if-lt v7, v14, :cond_2f

    invoke-static {v13, v0, v11}, Lwe;->d(Landroid/widget/EdgeEffect;FF)F

    goto :goto_16

    :cond_2f
    invoke-virtual {v13, v0, v11}, Landroid/widget/EdgeEffect;->onPull(FF)V

    :cond_30
    :goto_16
    move/from16 v18, v10

    :cond_31
    if-eqz v18, :cond_32

    invoke-virtual {v6}, Ls9;->d()V

    :cond_32
    if-eqz v15, :cond_33

    const/4 v11, 0x0

    goto :goto_17

    :cond_33
    move v11, v5

    :goto_17
    if-eqz v8, :cond_34

    const/4 v5, 0x0

    :cond_34
    invoke-virtual/range {v21 .. v21}, LwJ0;->getLayoutDirection()LbJ0;

    move-result-object v0

    new-instance v6, Ld8;

    invoke-direct {v6}, Ld8;-><init>()V

    iput-object v12, v6, Ld8;->a:Landroid/graphics/Canvas;

    invoke-interface {v3}, LIW;->b()J

    move-result-wide v7

    iget-object v9, v3, Lvu;->b:LHS;

    iget-object v10, v9, LHS;->c:Ljava/lang/Object;

    check-cast v10, Lvu;

    iget-object v10, v10, Lvu;->a:Luu;

    iget-object v12, v10, Luu;->a:LcR;

    iget-object v10, v10, Luu;->b:LbJ0;

    invoke-virtual {v9}, LHS;->B()Ltu;

    move-result-object v9

    iget-object v13, v3, Lvu;->b:LHS;

    invoke-virtual {v13}, LHS;->G()J

    move-result-wide v13

    iget-object v15, v3, Lvu;->b:LHS;

    iget-object v1, v15, LHS;->b:Ljava/lang/Object;

    check-cast v1, Lri0;

    invoke-virtual {v15, v2}, LHS;->T(LcR;)V

    invoke-virtual {v15, v0}, LHS;->U(LbJ0;)V

    invoke-virtual {v15, v6}, LHS;->S(Ltu;)V

    invoke-virtual {v15, v7, v8}, LHS;->V(J)V

    const/4 v0, 0x0

    iput-object v0, v15, LHS;->b:Ljava/lang/Object;

    invoke-virtual {v6}, Ld8;->n()V

    :try_start_0
    move-object v0, v2

    check-cast v0, LwJ0;

    iget-object v0, v0, LwJ0;->a:Lvu;

    iget-object v0, v0, Lvu;->b:LHS;

    iget-object v0, v0, LHS;->a:Ljava/lang/Object;

    check-cast v0, LQ71;

    invoke-virtual {v0, v11, v5}, LQ71;->I(FF)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-virtual/range {v21 .. v21}, LwJ0;->a()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    move-object v0, v2

    check-cast v0, LwJ0;

    iget-object v0, v0, LwJ0;->a:Lvu;

    iget-object v0, v0, Lvu;->b:LHS;

    iget-object v0, v0, LHS;->a:Ljava/lang/Object;

    check-cast v0, LQ71;

    neg-float v2, v11

    neg-float v5, v5

    invoke-virtual {v0, v2, v5}, LQ71;->I(FF)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {v6}, Ld8;->h()V

    iget-object v0, v3, Lvu;->b:LHS;

    invoke-virtual {v0, v12}, LHS;->T(LcR;)V

    invoke-virtual {v0, v10}, LHS;->U(LbJ0;)V

    invoke-virtual {v0, v9}, LHS;->S(Ltu;)V

    invoke-virtual {v0, v13, v14}, LHS;->V(J)V

    iput-object v1, v0, LHS;->b:Ljava/lang/Object;

    invoke-virtual/range {p0 .. p0}, LOh0;->w0()Landroid/graphics/RenderNode;

    move-result-object v0

    invoke-static {v0}, LBB1;->t(Landroid/graphics/RenderNode;)V

    invoke-virtual {v4}, Landroid/graphics/Canvas;->save()I

    move-result v0

    invoke-virtual {v4, v2, v5}, Landroid/graphics/Canvas;->translate(FF)V

    invoke-virtual/range {p0 .. p0}, LOh0;->w0()Landroid/graphics/RenderNode;

    move-result-object v1

    invoke-static {v4, v1}, LBB1;->s(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    invoke-virtual {v4, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    goto :goto_19

    :catchall_0
    move-exception v0

    goto :goto_18

    :catchall_1
    move-exception v0

    :try_start_3
    check-cast v2, LwJ0;

    iget-object v2, v2, LwJ0;->a:Lvu;

    iget-object v2, v2, Lvu;->b:LHS;

    iget-object v2, v2, LHS;->a:Ljava/lang/Object;

    check-cast v2, LQ71;

    neg-float v4, v11

    neg-float v5, v5

    invoke-virtual {v2, v4, v5}, LQ71;->I(FF)V

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_18
    invoke-virtual {v6}, Ld8;->h()V

    iget-object v2, v3, Lvu;->b:LHS;

    invoke-virtual {v2, v12}, LHS;->T(LcR;)V

    invoke-virtual {v2, v10}, LHS;->U(LbJ0;)V

    invoke-virtual {v2, v9}, LHS;->S(Ltu;)V

    invoke-virtual {v2, v13, v14}, LHS;->V(J)V

    iput-object v1, v2, LHS;->b:Ljava/lang/Object;

    throw v0

    :cond_35
    move-object/from16 v21, v0

    invoke-virtual/range {v21 .. v21}, LwJ0;->a()V

    :goto_19
    return-void

    :pswitch_0
    iget-object v0, v1, LOh0;->f:Ljava/lang/Object;

    check-cast v0, Lrk1;

    check-cast v2, LwJ0;

    iget-object v3, v2, LwJ0;->a:Lvu;

    invoke-interface {v3}, LIW;->b()J

    move-result-wide v4

    iget-object v6, v1, LOh0;->d:Ls9;

    invoke-virtual {v6, v4, v5}, Ls9;->i(J)V

    invoke-interface {v3}, LIW;->b()J

    move-result-wide v4

    invoke-static {v4, v5}, LoV1;->e(J)Z

    move-result v4

    if-eqz v4, :cond_36

    invoke-virtual {v2}, LwJ0;->a()V

    goto/16 :goto_1f

    :cond_36
    invoke-virtual {v2}, LwJ0;->a()V

    iget-object v4, v6, Ls9;->d:LOl1;

    invoke-virtual {v4}, LOl1;->getValue()Ljava/lang/Object;

    iget-object v4, v3, Lvu;->b:LHS;

    invoke-virtual {v4}, LHS;->B()Ltu;

    move-result-object v4

    invoke-static {v4}, Le8;->a(Ltu;)Landroid/graphics/Canvas;

    move-result-object v4

    iget-object v5, v1, LOh0;->e:LTY;

    iget-object v7, v5, LTY;->f:Landroid/widget/EdgeEffect;

    invoke-static {v7}, LTY;->f(Landroid/widget/EdgeEffect;)Z

    move-result v7

    const/16 v8, 0x20

    const-wide v9, 0xffffffffL

    const/4 v11, 0x0

    if-eqz v7, :cond_37

    invoke-virtual {v5}, LTY;->c()Landroid/widget/EdgeEffect;

    move-result-object v7

    invoke-interface {v3}, LIW;->b()J

    move-result-wide v12

    and-long/2addr v12, v9

    long-to-int v12, v12

    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v12

    neg-float v12, v12

    invoke-virtual {v2}, LwJ0;->getLayoutDirection()LbJ0;

    move-result-object v13

    move-object v14, v0

    check-cast v14, Ltk1;

    invoke-virtual {v14, v13}, Ltk1;->a(LbJ0;)F

    move-result v13

    invoke-virtual {v2, v13}, LwJ0;->f0(F)F

    move-result v13

    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v12

    int-to-long v14, v12

    invoke-static {v13}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v12

    int-to-long v12, v12

    shl-long/2addr v14, v8

    and-long/2addr v12, v9

    or-long/2addr v12, v14

    const/high16 v14, 0x43870000    # 270.0f

    invoke-static {v14, v12, v13, v7, v4}, LOh0;->v0(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    move-result v7

    goto :goto_1a

    :cond_37
    move v7, v11

    :goto_1a
    iget-object v12, v5, LTY;->d:Landroid/widget/EdgeEffect;

    invoke-static {v12}, LTY;->f(Landroid/widget/EdgeEffect;)Z

    move-result v12

    const/4 v13, 0x0

    if-eqz v12, :cond_3a

    invoke-virtual {v5}, LTY;->e()Landroid/widget/EdgeEffect;

    move-result-object v12

    move-object v15, v0

    check-cast v15, Ltk1;

    iget v15, v15, Ltk1;->b:F

    invoke-virtual {v2, v15}, LwJ0;->f0(F)F

    move-result v15

    move/from16 p1, v8

    invoke-static {v13}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v8

    move-wide/from16 v16, v9

    int-to-long v9, v8

    invoke-static {v15}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v8

    int-to-long v14, v8

    shl-long v8, v9, p1

    and-long v14, v14, v16

    or-long/2addr v8, v14

    invoke-static {v13, v8, v9, v12, v4}, LOh0;->v0(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    move-result v8

    if-nez v8, :cond_39

    if-eqz v7, :cond_38

    goto :goto_1b

    :cond_38
    move v7, v11

    goto :goto_1c

    :cond_39
    :goto_1b
    const/4 v7, 0x1

    goto :goto_1c

    :cond_3a
    move/from16 p1, v8

    move-wide/from16 v16, v9

    :goto_1c
    iget-object v8, v5, LTY;->g:Landroid/widget/EdgeEffect;

    invoke-static {v8}, LTY;->f(Landroid/widget/EdgeEffect;)Z

    move-result v8

    if-eqz v8, :cond_3d

    invoke-virtual {v5}, LTY;->d()Landroid/widget/EdgeEffect;

    move-result-object v8

    invoke-interface {v3}, LIW;->b()J

    move-result-wide v9

    shr-long v9, v9, p1

    long-to-int v9, v9

    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v9

    invoke-static {v9}, Lfk0;->l0(F)I

    move-result v9

    invoke-virtual {v2}, LwJ0;->getLayoutDirection()LbJ0;

    move-result-object v10

    move-object v12, v0

    check-cast v12, Ltk1;

    invoke-virtual {v12, v10}, Ltk1;->b(LbJ0;)F

    move-result v10

    int-to-float v9, v9

    neg-float v9, v9

    invoke-virtual {v2, v10}, LwJ0;->f0(F)F

    move-result v10

    add-float/2addr v10, v9

    invoke-static {v13}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v9

    int-to-long v12, v9

    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v9

    int-to-long v9, v9

    shl-long v12, v12, p1

    and-long v9, v9, v16

    or-long/2addr v9, v12

    const/high16 v12, 0x42b40000    # 90.0f

    invoke-static {v12, v9, v10, v8, v4}, LOh0;->v0(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    move-result v8

    if-nez v8, :cond_3c

    if-eqz v7, :cond_3b

    goto :goto_1d

    :cond_3b
    move v7, v11

    goto :goto_1e

    :cond_3c
    :goto_1d
    const/4 v7, 0x1

    :cond_3d
    :goto_1e
    iget-object v8, v5, LTY;->e:Landroid/widget/EdgeEffect;

    invoke-static {v8}, LTY;->f(Landroid/widget/EdgeEffect;)Z

    move-result v8

    if-eqz v8, :cond_40

    invoke-virtual {v5}, LTY;->b()Landroid/widget/EdgeEffect;

    move-result-object v5

    check-cast v0, Ltk1;

    iget v0, v0, Ltk1;->d:F

    invoke-virtual {v2, v0}, LwJ0;->f0(F)F

    move-result v0

    invoke-interface {v3}, LIW;->b()J

    move-result-wide v8

    shr-long v8, v8, p1

    long-to-int v2, v8

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    neg-float v2, v2

    invoke-interface {v3}, LIW;->b()J

    move-result-wide v8

    and-long v8, v8, v16

    long-to-int v3, v8

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    neg-float v3, v3

    add-float/2addr v3, v0

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v8, v0

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v2, v0

    shl-long v8, v8, p1

    and-long v2, v2, v16

    or-long/2addr v2, v8

    const/high16 v0, 0x43340000    # 180.0f

    invoke-static {v0, v2, v3, v5, v4}, LOh0;->v0(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    move-result v0

    if-nez v0, :cond_3e

    if-eqz v7, :cond_3f

    :cond_3e
    const/4 v11, 0x1

    :cond_3f
    move v7, v11

    :cond_40
    if-eqz v7, :cond_41

    invoke-virtual {v6}, Ls9;->d()V

    :cond_41
    :goto_1f
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public w0()Landroid/graphics/RenderNode;
    .locals 1

    iget-object v0, p0, LOh0;->f:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/RenderNode;

    if-nez v0, :cond_0

    invoke-static {}, LBB1;->d()Landroid/graphics/RenderNode;

    move-result-object v0

    iput-object v0, p0, LOh0;->f:Ljava/lang/Object;

    :cond_0
    return-object v0
.end method
