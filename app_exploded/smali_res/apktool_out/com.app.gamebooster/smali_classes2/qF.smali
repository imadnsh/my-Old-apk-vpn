.class public final synthetic LqF;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LqF;->a:I

    iput-object p2, p0, LqF;->b:Ljava/lang/Object;

    iput-object p3, p0, LqF;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lte0;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 2
    const/4 v0, 0x6

    iput v0, p0, LqF;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LqF;->c:Ljava/lang/Object;

    iput-object p2, p0, LqF;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    iget v0, p0, LqF;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LqF;->b:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, LqF;->c:Ljava/lang/Object;

    check-cast v1, Ls31;

    check-cast p1, Lh11;

    move-object p1, p2

    check-cast p1, LXB;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p1, LfC;

    const v2, -0x620472b

    invoke-virtual {p1, v2}, LfC;->Y(I)V

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, LWB;->a:LZ81;

    if-ne v2, v3, :cond_0

    invoke-static {p1}, LGz0;->H(LXB;)LSG;

    move-result-object v2

    invoke-virtual {p1, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_0
    check-cast v2, LSG;

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v3, :cond_1

    const/4 v4, 0x0

    invoke-static {v4}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v4

    invoke-virtual {p1, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    check-cast v4, LV31;

    invoke-static {v0, p1}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v0

    invoke-virtual {p1, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_2

    if-ne v6, v3, :cond_3

    :cond_2
    new-instance v6, LUN1;

    const/4 v5, 0x2

    invoke-direct {v6, v5, v4, v1}, LUN1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_3
    check-cast v6, Lkotlin/jvm/functions/Function1;

    invoke-static {v1, v6, p1}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    invoke-virtual {p1, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {p1, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual {p1, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_4

    if-ne v6, v3, :cond_5

    :cond_4
    new-instance v6, La82;

    invoke-direct {v6, v2, v4, v1, v0}, La82;-><init>(LSG;LV31;Ls31;LV31;)V

    invoke-virtual {p1, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    check-cast v6, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    sget-object v0, Le11;->a:Le11;

    invoke-static {v0, v1, v6}, LS32;->a(Lh11;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Lh11;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, LfC;->p(Z)V

    return-object v0

    :pswitch_0
    iget-object v0, p0, LqF;->b:Ljava/lang/Object;

    check-cast v0, Landroid/text/Spannable;

    iget-object v1, p0, LqF;->c:Ljava/lang/Object;

    check-cast v1, Lga;

    check-cast p1, LPX1;

    move-object v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    move-object/from16 v3, p3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    new-instance v4, LLb0;

    iget-object v5, p1, LPX1;->f:LIb0;

    iget-object v6, p1, LPX1;->c:Loc0;

    if-nez v6, :cond_6

    sget-object v6, Loc0;->e:Loc0;

    :cond_6
    iget-object v7, p1, LPX1;->d:Lhc0;

    if-eqz v7, :cond_7

    iget v7, v7, Lhc0;->a:I

    goto :goto_0

    :cond_7
    const/4 v7, 0x0

    :goto_0
    iget-object p1, p1, LPX1;->e:Lic0;

    if-eqz p1, :cond_8

    iget p1, p1, Lic0;->a:I

    goto :goto_1

    :cond_8
    const p1, 0xffff

    :goto_1
    iget-object v1, v1, Lga;->a:Lha;

    iget-object v8, v1, Lha;->e:LHb0;

    check-cast v8, LJb0;

    invoke-virtual {v8, v5, v6, v7, p1}, LJb0;->b(LIb0;Loc0;II)Lmh2;

    move-result-object p1

    instance-of v5, p1, Llh2;

    const-string v6, "null cannot be cast to non-null type android.graphics.Typeface"

    if-nez v5, :cond_9

    new-instance v5, LpI1;

    iget-object v7, v1, Lha;->j:LpI1;

    invoke-direct {v5, p1, v7}, LpI1;-><init>(Lmh2;LpI1;)V

    iput-object v5, v1, Lha;->j:LpI1;

    iget-object p1, v5, LpI1;->d:Ljava/lang/Object;

    invoke-static {p1, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Landroid/graphics/Typeface;

    goto :goto_2

    :cond_9
    check-cast p1, Llh2;

    iget-object p1, p1, Llh2;->a:Ljava/lang/Object;

    invoke-static {p1, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Landroid/graphics/Typeface;

    :goto_2
    const/4 v1, 0x1

    invoke-direct {v4, p1, v1}, LLb0;-><init>(Ljava/lang/Object;I)V

    const/16 p1, 0x21

    invoke-interface {v0, v4, v2, v3, p1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    iget-object v0, p0, LqF;->c:Ljava/lang/Object;

    check-cast v0, Lte0;

    iget-object v1, p0, LqF;->b:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/functions/Function1;

    check-cast p1, Lh11;

    move-object p1, p2

    check-cast p1, LXB;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p1, LfC;

    const v2, 0x2d4acc1b

    invoke-virtual {p1, v2}, LfC;->Y(I)V

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, LWB;->a:LZ81;

    if-ne v2, v3, :cond_a

    invoke-static {v0}, Lje0;->t(Lte0;)LrR;

    move-result-object v2

    invoke-virtual {p1, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_a
    check-cast v2, Ld02;

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_b

    new-instance v0, LMb;

    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lsd1;

    iget-wide v4, v4, Lsd1;->a:J

    new-instance v6, Lsd1;

    invoke-direct {v6, v4, v5}, Lsd1;-><init>(J)V

    sget-object v4, LGP1;->b:Lnf2;

    sget-wide v7, LGP1;->c:J

    new-instance v5, Lsd1;

    invoke-direct {v5, v7, v8}, Lsd1;-><init>(J)V

    const/16 v7, 0x8

    invoke-direct {v0, v6, v4, v5, v7}, LMb;-><init>(Ljava/lang/Object;Lmf2;Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_b
    check-cast v0, LMb;

    invoke-virtual {p1, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_c

    if-ne v5, v3, :cond_d

    :cond_c
    new-instance v5, LFP1;

    const/4 v4, 0x0

    invoke-direct {v5, v2, v0, v4}, LFP1;-><init>(Ld02;LMb;LyF;)V

    invoke-virtual {p1, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_d
    check-cast v5, Lkotlin/jvm/functions/Function2;

    sget-object v2, LTi2;->a:LTi2;

    invoke-static {p1, v2, v5}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-object v0, v0, LMb;->c:Ljd;

    invoke-virtual {p1, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_e

    if-ne v4, v3, :cond_f

    :cond_e
    new-instance v4, LDP1;

    const/4 v2, 0x0

    invoke-direct {v4, v0, v2}, LDP1;-><init>(Ld02;I)V

    invoke-virtual {p1, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_f
    check-cast v4, Lte0;

    invoke-interface {v1, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh11;

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, LfC;->p(Z)V

    return-object v0

    :pswitch_2
    iget-object v0, p0, LqF;->b:Ljava/lang/Object;

    check-cast v0, LwB;

    iget-object v1, p0, LqF;->c:Ljava/lang/Object;

    move-object v2, v1

    check-cast v2, Ljava/lang/String;

    check-cast p1, LcA;

    move-object v6, p2

    check-cast v6, LXB;

    move-object/from16 v1, p3

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "$this$Column"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v6, v1}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x6

    int-to-float v0, v0

    invoke-static {v0}, LsC2;->U(F)Lfh0;

    move-result-object v0

    invoke-static {v0, v6, p1}, Lbz0;->d(Lfh0;LXB;I)V

    sget-object p1, LLD1;->a:Lu80;

    const/4 v0, 0x3

    invoke-static {p1, v0}, LHs2;->c(LIz;I)LE92;

    move-result-object v4

    const/16 v7, 0xc00

    const/4 v8, 0x2

    const/4 v3, 0x0

    const/4 v5, 0x1

    invoke-static/range {v2 .. v8}, LGa2;->e(Ljava/lang/String;Lfh0;LE92;ILXB;II)V

    goto/16 :goto_3

    :pswitch_3
    iget-object v0, p0, LqF;->b:Ljava/lang/Object;

    check-cast v0, LXk1;

    iget-object v1, p0, LqF;->c:Ljava/lang/Object;

    check-cast v1, LbJ0;

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    move-object v2, p2

    check-cast v2, Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    move-object/from16 v3, p3

    check-cast v3, Ljava/lang/Float;

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    invoke-static {v0, p1}, LsC2;->G(LXk1;F)Z

    move-result v4

    invoke-virtual {v0}, LXk1;->l()LKk1;

    move-result-object v5

    iget-object v5, v5, LKk1;->e:LFg1;

    sget-object v6, LFg1;->a:LFg1;

    const/4 v7, 0x0

    const/4 v8, 0x1

    if-ne v5, v6, :cond_10

    goto :goto_4

    :cond_10
    sget-object v5, LbJ0;->a:LbJ0;

    if-ne v1, v5, :cond_11

    goto :goto_4

    :cond_11
    if-nez v4, :cond_12

    move v4, v8

    goto :goto_4

    :cond_12
    move v4, v7

    :goto_4
    invoke-virtual {v0}, LXk1;->l()LKk1;

    move-result-object v1

    iget v1, v1, LKk1;->b:I

    const/4 v5, 0x0

    if-nez v1, :cond_13

    move v6, v5

    goto :goto_5

    :cond_13
    invoke-static {v0}, LsC2;->t(LXk1;)F

    move-result v6

    int-to-float v1, v1

    div-float/2addr v6, v1

    :goto_5
    float-to-int v1, v6

    int-to-float v1, v1

    sub-float v1, v6, v1

    iget-object v9, v0, LXk1;->q:LcR;

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result v10

    sget v11, LKW1;->a:F

    invoke-interface {v9, v11}, LcR;->f0(F)F

    move-result v9

    cmpg-float v9, v10, v9

    const/4 v10, 0x2

    if-gez v9, :cond_14

    goto :goto_6

    :cond_14
    cmpl-float p1, p1, v5

    if-lez p1, :cond_15

    move v7, v8

    goto :goto_6

    :cond_15
    move v7, v10

    :goto_6
    if-nez v7, :cond_18

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result p1

    const/high16 v1, 0x3f000000    # 0.5f

    cmpl-float p1, p1, v1

    if-lez p1, :cond_16

    if-eqz v4, :cond_1c

    goto :goto_7

    :cond_16
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    move-result p1

    iget-object v1, v0, LXk1;->q:LcR;

    sget v5, LZk1;->a:F

    invoke-interface {v1, v5}, LcR;->f0(F)F

    move-result v1

    invoke-virtual {v0}, LXk1;->n()I

    move-result v5

    int-to-float v5, v5

    const/high16 v6, 0x40000000    # 2.0f

    div-float/2addr v5, v6

    invoke-static {v1, v5}, Ljava/lang/Math;->min(FF)F

    move-result v1

    invoke-virtual {v0}, LXk1;->n()I

    move-result v0

    int-to-float v0, v0

    div-float/2addr v1, v0

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v0

    cmpl-float p1, p1, v0

    if-ltz p1, :cond_17

    if-eqz v4, :cond_19

    goto :goto_8

    :cond_17
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    move-result p1

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v0

    cmpg-float p1, p1, v0

    if-gez p1, :cond_19

    goto :goto_8

    :cond_18
    if-ne v7, v8, :cond_1a

    :cond_19
    :goto_7
    move v2, v3

    goto :goto_8

    :cond_1a
    if-ne v7, v10, :cond_1b

    goto :goto_8

    :cond_1b
    move v2, v5

    :cond_1c
    :goto_8
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1

    :pswitch_4
    iget-object v0, p0, LqF;->b:Ljava/lang/Object;

    check-cast v0, LHu0;

    iget-object v1, p0, LqF;->c:Ljava/lang/Object;

    check-cast v1, LSx0;

    check-cast p1, Lh11;

    move-object p1, p2

    check-cast p1, LXB;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p1, LfC;

    const v2, -0x15193045

    invoke-virtual {p1, v2}, LfC;->Y(I)V

    invoke-interface {v0, v1, p1}, LHu0;->b(LSx0;LfC;)LIu0;

    move-result-object v0

    invoke-virtual {p1, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_1d

    sget-object v1, LWB;->a:LZ81;

    if-ne v2, v1, :cond_1e

    :cond_1d
    new-instance v2, LKu0;

    invoke-direct {v2, v0}, LKu0;-><init>(LIu0;)V

    invoke-virtual {p1, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1e
    check-cast v2, LKu0;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LfC;->p(Z)V

    return-object v2

    :pswitch_5
    iget-object v0, p0, LqF;->b:Ljava/lang/Object;

    check-cast v0, LAh0;

    iget-object v1, p0, LqF;->c:Ljava/lang/Object;

    check-cast v1, LJs2;

    check-cast p1, LcA;

    move-object v5, p2

    check-cast v5, LXB;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "$this$Column"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LyG;

    const/4 v3, 0x1

    invoke-direct {v2, v1, v3}, LyG;-><init>(Ljava/lang/Object;I)V

    const v3, -0x45e8262b

    invoke-static {v3, v2, v5}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v4

    const/16 v6, 0xc00

    const/4 v7, 0x3

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-static/range {v2 .. v7}, Ls81;->f(Lfh0;ILwB;LXB;II)V

    iget-object v0, v0, LAh0;->a:Ljava/util/Map;

    const-string v2, "ggDays"

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_1f

    const-string v2, "GG Days"

    :cond_1f
    sget-object v3, LrJ;->a:Lu80;

    const/4 v4, 0x4

    invoke-static {v3, v4}, LHs2;->c(LIz;I)LE92;

    move-result-object v4

    const/4 v7, 0x0

    const/16 v8, 0xa

    const/4 v3, 0x0

    move-object v6, v5

    const/4 v5, 0x0

    invoke-static/range {v2 .. v8}, LGa2;->e(Ljava/lang/String;Lfh0;LE92;ILXB;II)V

    move-object v5, v6

    invoke-virtual {p1}, LcA;->a()Lfh0;

    move-result-object p1

    const/4 v2, 0x0

    invoke-static {p1, v5, v2}, Lbz0;->d(Lfh0;LXB;I)V

    invoke-virtual {v1}, LJs2;->a()I

    move-result p1

    invoke-virtual {v1}, LJs2;->b()Z

    move-result v1

    const-string v3, "weekLetters"

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_20

    const-string v0, "M,T,W,T,F,S,S"

    :cond_20
    const-string v3, ","

    filled-new-array {v3}, [Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x6

    invoke-static {v0, v3, v4}, Lx12;->X0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    const/4 v4, 0x7

    if-ne v3, v4, :cond_21

    goto :goto_9

    :cond_21
    const-string v11, "S"

    const-string v12, "S"

    const-string v6, "M"

    const-string v7, "T"

    const-string v8, "W"

    const-string v9, "T"

    const-string v10, "F"

    filled-new-array/range {v6 .. v12}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    :goto_9
    invoke-static {p1, v1, v0, v5, v2}, LrJ;->c(IZLjava/util/List;LXB;I)V

    goto/16 :goto_3

    :pswitch_6
    iget-object v0, p0, LqF;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, p0, LqF;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    check-cast p1, LlK1;

    move-object v6, p2

    check-cast v6, LXB;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "$this$Row"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v2, 0x0

    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_23

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v9, v2, 0x1

    if-ltz v2, :cond_22

    check-cast v3, Ljava/lang/String;

    invoke-virtual {p1}, LlK1;->a()Lfh0;

    move-result-object v4

    new-instance v5, LlJ;

    invoke-direct {v5, v2, v3, v1}, LlJ;-><init>(ILjava/lang/String;Ljava/util/ArrayList;)V

    const v2, -0x7dea4a41

    invoke-static {v2, v5, v6}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v5

    const/16 v7, 0xc00

    const/4 v8, 0x2

    const/4 v3, 0x0

    move-object v2, v4

    const/4 v4, 0x1

    invoke-static/range {v2 .. v8}, LLV1;->c(Lfh0;IILwB;LXB;II)V

    move v2, v9

    goto :goto_a

    :cond_22
    invoke-static {}, LUv2;->p0()V

    const/4 p1, 0x0

    throw p1

    :cond_23
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_7
    iget-object v0, p0, LqF;->b:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, LqF;->c:Ljava/lang/Object;

    check-cast v1, LnF;

    check-cast p1, LbA;

    move-object p1, p2

    check-cast p1, LXB;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    and-int/lit8 v3, v2, 0x11

    const/16 v4, 0x10

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eq v3, v4, :cond_24

    move v3, v6

    goto :goto_b

    :cond_24
    move v3, v5

    :goto_b
    and-int/2addr v2, v6

    check-cast p1, LfC;

    invoke-virtual {p1, v2, v3}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_26

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, LWB;->a:LZ81;

    if-ne v2, v3, :cond_25

    new-instance v2, LoF;

    invoke-direct {v2}, LoF;-><init>()V

    invoke-virtual {p1, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_25
    check-cast v2, LoF;

    iget-object v3, v2, LoF;->a:LlX1;

    invoke-virtual {v3}, LlX1;->clear()V

    invoke-interface {v0, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v2, v1, p1, v5}, LoF;->a(LnF;LXB;I)V

    goto :goto_c

    :cond_26
    invoke-virtual {p1}, LfC;->R()V

    :goto_c
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
