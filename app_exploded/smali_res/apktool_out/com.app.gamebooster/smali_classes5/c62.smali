.class public abstract Lc62;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LuW;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LuW;

    const/4 v1, 0x3

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-direct {v0, v1, v3, v2}, LuW;-><init>(ILyF;I)V

    sput-object v0, Lc62;->a:LuW;

    return-void
.end method

.method public static final a(Lql;Lkm;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p1, LF52;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LF52;

    iget v1, v0, LF52;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LF52;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LF52;

    invoke-direct {v0, p1}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p1, v0, LF52;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LF52;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, LF52;->f:Lql;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :goto_1
    iput-object p0, v0, LF52;->f:Lql;

    iput v3, v0, LF52;->h:I

    invoke-static {p0, v0}, Lql;->D(Lql;Lkm;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_2
    check-cast p1, LLp1;

    iget-object v2, p1, LLp1;->a:Ljava/lang/Object;

    move-object v4, v2

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->size()I

    move-result v4

    const/4 v5, 0x0

    move v6, v5

    :goto_3
    if-ge v6, v4, :cond_4

    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LUp1;

    invoke-virtual {v7}, LUp1;->a()V

    add-int/lit8 v6, v6, 0x1

    goto :goto_3

    :cond_4
    iget-object p1, p1, LLp1;->a:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    :goto_4
    if-ge v5, v2, :cond_6

    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LUp1;

    iget-boolean v4, v4, LUp1;->d:Z

    if-eqz v4, :cond_5

    goto :goto_1

    :cond_5
    add-int/lit8 v5, v5, 0x1

    goto :goto_4

    :cond_6
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static final b(Lql;ZLNp1;Lkm;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p3, LD52;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LD52;

    iget v1, v0, LD52;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LD52;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LD52;

    invoke-direct {v0, p3}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p3, v0, LD52;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LD52;->j:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-boolean p0, v0, LD52;->h:Z

    iget-object p1, v0, LD52;->g:LNp1;

    iget-object p2, v0, LD52;->f:Lql;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    move-object v4, p1

    move p1, p0

    move-object p0, p2

    move-object p2, v4

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    :cond_3
    iput-object p0, v0, LD52;->f:Lql;

    iput-object p2, v0, LD52;->g:LNp1;

    iput-boolean p1, v0, LD52;->h:Z

    iput v3, v0, LD52;->j:I

    check-cast p0, LX32;

    invoke-virtual {p0, p2, v0}, LX32;->c(LNp1;Lkm;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_4

    return-object v1

    :cond_4
    :goto_1
    check-cast p3, LLp1;

    invoke-static {p3, p1}, Lc62;->e(LLp1;Z)Z

    move-result v2

    if-eqz v2, :cond_3

    iget-object p0, p3, LLp1;->a:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic c(Lql;LhI1;I)Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x1

    and-int/2addr p2, v0

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    sget-object p2, LNp1;->b:LNp1;

    invoke-static {p0, v0, p2, p1}, Lc62;->b(Lql;ZLNp1;Lkm;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static d(LYp1;Lkotlin/jvm/functions/Function1;LHe0;Lkotlin/jvm/functions/Function1;LyF;I)Ljava/lang/Object;
    .locals 7

    and-int/lit8 v0, p5, 0x2

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    :cond_0
    move-object v3, p1

    and-int/lit8 p1, p5, 0x4

    if-eqz p1, :cond_1

    sget-object p2, Lc62;->a:LuW;

    :cond_1
    move-object v2, p2

    new-instance v0, LX52;

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v5, p3

    invoke-direct/range {v0 .. v6}, LX52;-><init>(LYp1;LHe0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {v0, p4}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_2

    return-object p0

    :cond_2
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static e(LLp1;Z)Z
    .locals 4

    iget-object p0, p0, LLp1;->a:Ljava/lang/Object;

    move-object v0, p0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_2

    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LUp1;

    if-eqz p1, :cond_0

    invoke-static {v3}, LpY0;->f(LUp1;)Z

    move-result v3

    goto :goto_1

    :cond_0
    invoke-static {v3}, LpY0;->g(LUp1;)Z

    move-result v3

    :goto_1
    if-nez v3, :cond_1

    return v1

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    const/4 p0, 0x1

    return p0
.end method

.method public static f(LSG;LZA0;Lkotlin/jvm/functions/Function2;)LzZ1;
    .locals 3

    sget-object v0, LVG;->d:LVG;

    new-instance v1, LY52;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p2, v2}, LY52;-><init>(LZA0;Lkotlin/jvm/functions/Function2;LyF;)V

    const/4 p1, 0x1

    invoke-static {p0, v2, v0, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p0

    return-object p0
.end method

.method public static final g(Lql;LNp1;Lkm;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p2, LZ52;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LZ52;

    iget v1, v0, LZ52;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LZ52;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LZ52;

    invoke-direct {v0, p2}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p2, v0, LZ52;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LZ52;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, LZ52;->f:LYE1;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroidx/compose/ui/input/pointer/PointerEventTimeoutCancellationException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p2, LYE1;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    sget-object v2, LDT0;->a:LDT0;

    iput-object v2, p2, LYE1;->a:Ljava/lang/Object;

    :try_start_1
    check-cast p0, LX32;

    invoke-virtual {p0}, LX32;->m()LBn2;

    move-result-object v2

    invoke-interface {v2}, LBn2;->b()J

    move-result-wide v4

    new-instance v2, La62;

    const/4 v6, 0x0

    invoke-direct {v2, p1, p2, v6}, La62;-><init>(LNp1;LYE1;LyF;)V

    iput-object p2, v0, LZ52;->f:LYE1;

    iput v3, v0, LZ52;->h:I

    invoke-virtual {p0, v4, v5, v2, v0}, LX32;->t(JLkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catch Landroidx/compose/ui/input/pointer/PointerEventTimeoutCancellationException; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p0, v1, :cond_3

    return-object v1

    :cond_3
    move-object p0, p2

    :goto_1
    iget-object p0, p0, LYE1;->a:Ljava/lang/Object;

    return-object p0

    :catch_0
    sget-object p0, LFT0;->a:LFT0;

    return-object p0
.end method

.method public static final h(Lql;LNp1;Lkm;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p2

    instance-of v1, v0, Lb62;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Lb62;

    iget v2, v1, Lb62;->i:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lb62;->i:I

    goto :goto_0

    :cond_0
    new-instance v1, Lb62;

    invoke-direct {v1, v0}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object v0, v1, Lb62;->h:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, Lb62;->i:I

    const/4 v4, 0x2

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eqz v3, :cond_4

    if-eq v3, v6, :cond_3

    if-ne v3, v4, :cond_2

    iget-object v3, v1, Lb62;->g:LNp1;

    iget-object v7, v1, Lb62;->f:Lql;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    :cond_1
    move-object/from16 v16, v3

    move-object v3, v1

    move-object/from16 v1, v16

    goto/16 :goto_6

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    iget-object v3, v1, Lb62;->g:LNp1;

    iget-object v7, v1, Lb62;->f:Lql;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v0, p0

    move-object v3, v1

    move-object/from16 v1, p1

    :goto_1
    iput-object v0, v3, Lb62;->f:Lql;

    iput-object v1, v3, Lb62;->g:LNp1;

    iput v6, v3, Lb62;->i:I

    move-object v7, v0

    check-cast v7, LX32;

    invoke-virtual {v7, v1, v3}, LX32;->c(LNp1;Lkm;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_5

    goto :goto_5

    :cond_5
    move-object/from16 v16, v3

    move-object v3, v1

    move-object/from16 v1, v16

    :goto_2
    check-cast v0, LLp1;

    iget-object v0, v0, LLp1;->a:Ljava/lang/Object;

    move-object v8, v0

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->size()I

    move-result v8

    move v9, v5

    :goto_3
    if-ge v9, v8, :cond_c

    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LUp1;

    invoke-static {v10}, LpY0;->h(LUp1;)Z

    move-result v10

    if-nez v10, :cond_b

    move-object v8, v0

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->size()I

    move-result v8

    move v9, v5

    :goto_4
    if-ge v9, v8, :cond_7

    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LUp1;

    invoke-virtual {v10}, LUp1;->b()Z

    move-result v11

    if-nez v11, :cond_8

    move-object v11, v7

    check-cast v11, LX32;

    iget-object v12, v11, LX32;->f:LZ32;

    iget-wide v12, v12, LZ32;->k:J

    invoke-virtual {v11}, LX32;->k()J

    move-result-wide v14

    invoke-static {v10, v12, v13, v14, v15}, LpY0;->x(LUp1;JJ)Z

    move-result v10

    if-eqz v10, :cond_6

    goto :goto_8

    :cond_6
    add-int/lit8 v9, v9, 0x1

    goto :goto_4

    :cond_7
    sget-object v0, LNp1;->c:LNp1;

    iput-object v7, v1, Lb62;->f:Lql;

    iput-object v3, v1, Lb62;->g:LNp1;

    iput v4, v1, Lb62;->i:I

    check-cast v7, LX32;

    invoke-virtual {v7, v0, v1}, LX32;->c(LNp1;Lkm;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_1

    :goto_5
    return-object v2

    :goto_6
    check-cast v0, LLp1;

    iget-object v0, v0, LLp1;->a:Ljava/lang/Object;

    move-object v8, v0

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->size()I

    move-result v8

    move v9, v5

    :goto_7
    if-ge v9, v8, :cond_a

    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LUp1;

    invoke-virtual {v10}, LUp1;->b()Z

    move-result v10

    if-eqz v10, :cond_9

    :cond_8
    :goto_8
    const/4 v0, 0x0

    return-object v0

    :cond_9
    add-int/lit8 v9, v9, 0x1

    goto :goto_7

    :cond_a
    move-object v0, v7

    goto/16 :goto_1

    :cond_b
    add-int/lit8 v9, v9, 0x1

    goto :goto_3

    :cond_c
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
