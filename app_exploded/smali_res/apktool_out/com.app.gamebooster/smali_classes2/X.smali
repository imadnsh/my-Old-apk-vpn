.class public final LX;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Z

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LDr1;

.field public final synthetic j:J

.field public final synthetic k:Ls31;

.field public final synthetic l:Lj0;


# direct methods
.method public constructor <init>(LDr1;JLs31;Lj0;LyF;)V
    .locals 0

    iput-object p1, p0, LX;->i:LDr1;

    iput-wide p2, p0, LX;->j:J

    iput-object p4, p0, LX;->k:Ls31;

    iput-object p5, p0, LX;->l:Lj0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 7

    new-instance v0, LX;

    iget-object v4, p0, LX;->k:Ls31;

    iget-object v5, p0, LX;->l:Lj0;

    iget-object v1, p0, LX;->i:LDr1;

    iget-wide v2, p0, LX;->j:J

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LX;-><init>(LDr1;JLs31;Lj0;LyF;)V

    iput-object p1, v0, LX;->h:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LX;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LX;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LX;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LX;->g:I

    iget-object v4, v0, LX;->l:Lj0;

    const/4 v9, 0x5

    const/4 v10, 0x4

    const/4 v11, 0x3

    const/4 v12, 0x2

    const/4 v13, 0x1

    iget-object v14, v0, LX;->k:Ls31;

    const/4 v15, 0x0

    if-eqz v2, :cond_5

    if-eq v2, v13, :cond_4

    if-eq v2, v12, :cond_3

    if-eq v2, v11, :cond_2

    if-eq v2, v10, :cond_1

    if-ne v2, v9, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_6

    :cond_2
    iget-object v2, v0, LX;->h:Ljava/lang/Object;

    check-cast v2, LGr1;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_3
    iget-boolean v2, v0, LX;->f:Z

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    iget-object v2, v0, LX;->h:Ljava/lang/Object;

    check-cast v2, LZA0;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v3, p1

    goto :goto_1

    :cond_5
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v2, v0, LX;->h:Ljava/lang/Object;

    check-cast v2, LSG;

    new-instance v3, LW;

    iget-object v7, v0, LX;->k:Ls31;

    const/4 v8, 0x0

    iget-wide v5, v0, LX;->j:J

    invoke-direct/range {v3 .. v8}, LW;-><init>(Lj0;JLs31;LyF;)V

    invoke-static {v2, v15, v15, v3, v11}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v2

    iput-object v2, v0, LX;->h:Ljava/lang/Object;

    iput v13, v0, LX;->g:I

    iget-object v3, v0, LX;->i:LDr1;

    invoke-virtual {v3, v0}, LDr1;->j(LAF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v1, :cond_6

    goto :goto_5

    :cond_6
    :goto_1
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    invoke-interface {v2}, LZA0;->isActive()Z

    move-result v5

    if-eqz v5, :cond_9

    iput-object v15, v0, LX;->h:Ljava/lang/Object;

    iput-boolean v3, v0, LX;->f:Z

    iput v12, v0, LX;->g:I

    invoke-static {v2, v0}, Luh0;->k(LZA0;LAF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_7

    goto :goto_5

    :cond_7
    move v2, v3

    :goto_2
    if-eqz v2, :cond_b

    new-instance v2, LFr1;

    iget-wide v5, v0, LX;->j:J

    invoke-direct {v2, v5, v6}, LFr1;-><init>(J)V

    new-instance v3, LGr1;

    invoke-direct {v3, v2}, LGr1;-><init>(LFr1;)V

    iput-object v3, v0, LX;->h:Ljava/lang/Object;

    iput v11, v0, LX;->g:I

    move-object v5, v14

    check-cast v5, Lt31;

    invoke-virtual {v5, v2, v0}, Lt31;->a(LRx0;LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_8

    goto :goto_5

    :cond_8
    move-object v2, v3

    :goto_3
    iput-object v15, v0, LX;->h:Ljava/lang/Object;

    iput v10, v0, LX;->g:I

    check-cast v14, Lt31;

    invoke-virtual {v14, v2, v0}, Lt31;->a(LRx0;LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_b

    goto :goto_5

    :cond_9
    iget-object v2, v4, Lj0;->n:LFr1;

    if-eqz v2, :cond_b

    if-eqz v3, :cond_a

    new-instance v3, LGr1;

    invoke-direct {v3, v2}, LGr1;-><init>(LFr1;)V

    goto :goto_4

    :cond_a
    new-instance v3, LEr1;

    invoke-direct {v3, v2}, LEr1;-><init>(LFr1;)V

    :goto_4
    iput-object v15, v0, LX;->h:Ljava/lang/Object;

    iput v9, v0, LX;->g:I

    check-cast v14, Lt31;

    invoke-virtual {v14, v3, v0}, Lt31;->a(LRx0;LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_b

    :goto_5
    return-object v1

    :cond_b
    :goto_6
    iput-object v15, v4, Lj0;->n:LFr1;

    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
