.class public abstract LKW1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x190

    int-to-float v0, v0

    sput v0, LKW1;->a:F

    return-void
.end method

.method public static final a(LFN1;FLjd;LkM;Lkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;
    .locals 10

    instance-of v0, p5, LIW1;

    if-eqz v0, :cond_0

    move-object v0, p5

    check-cast v0, LIW1;

    iget v1, v0, LIW1;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LIW1;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LIW1;

    invoke-direct {v0, p5}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p5, v0, LIW1;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LIW1;->j:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget p1, v0, LIW1;->f:F

    iget-object p0, v0, LIW1;->h:LVE1;

    iget-object p2, v0, LIW1;->g:Ljd;

    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v6, LVE1;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p2}, Ljd;->b()Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Ljava/lang/Number;

    invoke-virtual {p5}, Ljava/lang/Number;->floatValue()F

    move-result p5

    const/4 v2, 0x0

    cmpg-float p5, p5, v2

    if-nez p5, :cond_3

    move p5, v3

    goto :goto_1

    :cond_3
    const/4 p5, 0x0

    :goto_1
    xor-int/2addr p5, v3

    new-instance v4, LHW1;

    const/4 v9, 0x0

    move-object v7, p0

    move v5, p1

    move-object v8, p4

    invoke-direct/range {v4 .. v9}, LHW1;-><init>(FLVE1;LFN1;Lkotlin/jvm/functions/Function1;I)V

    iput-object p2, v0, LIW1;->g:Ljd;

    iput-object v6, v0, LIW1;->h:LVE1;

    iput v5, v0, LIW1;->f:F

    iput v3, v0, LIW1;->j:I

    invoke-static {p2, p3, p5, v4, v0}, LeM;->h(Ljd;LkM;ZLkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v1, :cond_4

    return-object v1

    :cond_4
    move p1, v5

    move-object p0, v6

    :goto_2
    new-instance p3, Lfd;

    iget p0, p0, LVE1;->a:F

    sub-float/2addr p1, p0

    new-instance p0, Ljava/lang/Float;

    invoke-direct {p0, p1}, Ljava/lang/Float;-><init>(F)V

    invoke-direct {p3, p0, p2}, Lfd;-><init>(Ljava/lang/Float;Ljd;)V

    return-object p3
.end method

.method public static final b(LFN1;FFLjd;LMY1;Lkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;
    .locals 16

    move/from16 v0, p1

    move-object/from16 v1, p6

    instance-of v2, v1, LJW1;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, LJW1;

    iget v3, v2, LJW1;->k:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, LJW1;->k:I

    :goto_0
    move-object v8, v2

    goto :goto_1

    :cond_0
    new-instance v2, LJW1;

    invoke-direct {v2, v1}, LAF;-><init>(LyF;)V

    goto :goto_0

    :goto_1
    iget-object v1, v8, LJW1;->j:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v8, LJW1;->k:I

    const/4 v9, 0x0

    const/4 v4, 0x1

    if-eqz v3, :cond_2

    if-ne v3, v4, :cond_1

    iget v0, v8, LJW1;->g:F

    iget v2, v8, LJW1;->f:F

    iget-object v3, v8, LJW1;->i:LVE1;

    iget-object v4, v8, LJW1;->h:Ljd;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    move v1, v0

    move v0, v2

    goto :goto_3

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v12, LVE1;

    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    invoke-virtual/range {p3 .. p3}, Ljd;->b()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    new-instance v3, Ljava/lang/Float;

    invoke-direct {v3, v0}, Ljava/lang/Float;-><init>(F)V

    invoke-virtual/range {p3 .. p3}, Ljd;->b()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    cmpg-float v5, v5, v9

    if-nez v5, :cond_3

    move v5, v4

    goto :goto_2

    :cond_3
    const/4 v5, 0x0

    :goto_2
    xor-int/lit8 v6, v5, 0x1

    new-instance v10, LHW1;

    const/4 v15, 0x1

    move-object/from16 v13, p0

    move/from16 v11, p2

    move-object/from16 v14, p5

    invoke-direct/range {v10 .. v15}, LHW1;-><init>(FLVE1;LFN1;Lkotlin/jvm/functions/Function1;I)V

    move-object v5, v3

    move-object/from16 v3, p3

    iput-object v3, v8, LJW1;->h:Ljd;

    iput-object v12, v8, LJW1;->i:LVE1;

    iput v0, v8, LJW1;->f:F

    iput v1, v8, LJW1;->g:F

    iput v4, v8, LJW1;->k:I

    move-object v4, v5

    move-object v7, v10

    move-object/from16 v5, p4

    invoke-static/range {v3 .. v8}, LeM;->i(Ljd;Ljava/lang/Float;Lid;ZLkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v2, :cond_4

    return-object v2

    :cond_4
    move-object/from16 v4, p3

    move-object v3, v12

    :goto_3
    invoke-virtual {v4}, Ljd;->b()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {v2, v1}, LKW1;->d(FF)F

    move-result v1

    new-instance v2, Lfd;

    iget v3, v3, LVE1;->a:F

    sub-float/2addr v0, v3

    new-instance v3, Ljava/lang/Float;

    invoke-direct {v3, v0}, Ljava/lang/Float;-><init>(F)V

    const/16 v0, 0x1d

    invoke-static {v4, v9, v1, v0}, LLV1;->o(Ljd;FFI)Ljd;

    move-result-object v0

    invoke-direct {v2, v3, v0}, Lfd;-><init>(Ljava/lang/Float;Ljd;)V

    return-object v2
.end method

.method public static final c(Lhd;LFN1;Lkotlin/jvm/functions/Function1;F)V
    .locals 1

    :try_start_0
    invoke-interface {p1, p3}, LFN1;->a(F)F

    move-result p1
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    invoke-virtual {p0}, Lhd;->a()V

    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sub-float/2addr p3, p1

    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    move-result p1

    const/high16 p2, 0x3f000000    # 0.5f

    cmpl-float p1, p1, p2

    if-lez p1, :cond_0

    invoke-virtual {p0}, Lhd;->a()V

    :cond_0
    return-void
.end method

.method public static final d(FF)F
    .locals 2

    const/4 v0, 0x0

    cmpg-float v1, p1, v0

    if-nez v1, :cond_0

    return v0

    :cond_0
    cmpl-float v0, p1, v0

    if-lez v0, :cond_1

    cmpl-float v0, p0, p1

    if-lez v0, :cond_2

    goto :goto_0

    :cond_1
    cmpg-float v0, p0, p1

    if-gez v0, :cond_2

    :goto_0
    return p1

    :cond_2
    return p0
.end method
