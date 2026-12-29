.class public final Ln10;
.super LWy0;
.source "SourceFile"


# instance fields
.field public b:Lde2;

.field public c:LVd2;

.field public d:LVd2;

.field public e:LVd2;

.field public f:Lo10;

.field public g:LP30;

.field public h:Lte0;

.field public i:Lf10;

.field public j:J

.field public k:Lp7;

.field public final l:Lm10;

.field public final m:Lm10;


# direct methods
.method public constructor <init>(Lde2;LVd2;LVd2;LVd2;Lo10;LP30;Lte0;Lf10;)V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, v0}, LWy0;-><init>(I)V

    iput-object p1, p0, Ln10;->b:Lde2;

    iput-object p2, p0, Ln10;->c:LVd2;

    iput-object p3, p0, Ln10;->d:LVd2;

    iput-object p4, p0, Ln10;->e:LVd2;

    iput-object p5, p0, Ln10;->f:Lo10;

    iput-object p6, p0, Ln10;->g:LP30;

    iput-object p7, p0, Ln10;->h:Lte0;

    iput-object p8, p0, Ln10;->i:Lf10;

    sget-wide p1, Led;->a:J

    iput-wide p1, p0, Ln10;->j:J

    const/4 p1, 0x0

    const/16 p2, 0xf

    invoke-static {p1, p1, p2}, LtE;->b(III)J

    new-instance p1, Lm10;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Lm10;-><init>(Ln10;I)V

    iput-object p1, p0, Ln10;->l:Lm10;

    new-instance p1, Lm10;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, Lm10;-><init>(Ln10;I)V

    iput-object p1, p0, Ln10;->m:Lm10;

    return-void
.end method


# virtual methods
.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 24

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, Ln10;->b:Lde2;

    invoke-virtual {v2}, Lde2;->c()Ljava/lang/Object;

    move-result-object v2

    iget-object v3, v0, Ln10;->b:Lde2;

    iget-object v3, v3, Lde2;->d:LOl1;

    invoke-virtual {v3}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v3

    const/4 v4, 0x0

    if-ne v2, v3, :cond_0

    iput-object v4, v0, Ln10;->k:Lp7;

    goto :goto_0

    :cond_0
    iget-object v2, v0, Ln10;->k:Lp7;

    if-nez v2, :cond_2

    invoke-virtual {v0}, Ln10;->t0()Lp7;

    move-result-object v2

    if-nez v2, :cond_1

    sget-object v2, LyV0;->b:LDn;

    :cond_1
    iput-object v2, v0, Ln10;->k:Lp7;

    :cond_2
    :goto_0
    invoke-interface {v1}, LTy0;->z()Z

    move-result v2

    sget-object v3, Lt00;->a:Lt00;

    const-wide v5, 0xffffffffL

    const/16 v7, 0x20

    if-eqz v2, :cond_3

    invoke-interface/range {p2 .. p4}, LiX0;->P(J)Leo1;

    move-result-object v2

    iget v4, v2, Leo1;->a:I

    iget v8, v2, Leo1;->b:I

    int-to-long v9, v4

    shl-long/2addr v9, v7

    int-to-long v11, v8

    and-long/2addr v11, v5

    or-long v8, v9, v11

    iput-wide v8, v0, Ln10;->j:J

    shr-long v10, v8, v7

    long-to-int v4, v10

    and-long/2addr v5, v8

    long-to-int v5, v5

    new-instance v6, Lk8;

    const/4 v7, 0x3

    invoke-direct {v6, v2, v7}, Lk8;-><init>(Leo1;I)V

    invoke-interface {v1, v4, v5, v3, v6}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v1

    return-object v1

    :cond_3
    iget-object v2, v0, Ln10;->h:Lte0;

    invoke-interface {v2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_e

    iget-object v2, v0, Ln10;->i:Lf10;

    iget-object v8, v2, Lf10;->a:LVd2;

    iget-object v9, v2, Lf10;->b:LVd2;

    iget-object v10, v2, Lf10;->c:Lde2;

    iget-object v11, v2, Lf10;->d:Lo10;

    iget-object v12, v2, Lf10;->e:LP30;

    iget-object v2, v2, Lf10;->f:LVd2;

    if-eqz v8, :cond_4

    new-instance v13, Lg10;

    const/4 v14, 0x0

    invoke-direct {v13, v11, v12, v14}, Lg10;-><init>(Lo10;LP30;I)V

    new-instance v14, Lg10;

    const/4 v15, 0x1

    invoke-direct {v14, v11, v12, v15}, Lg10;-><init>(Lo10;LP30;I)V

    invoke-virtual {v8, v13, v14}, LVd2;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LUd2;

    move-result-object v8

    goto :goto_1

    :cond_4
    move-object v8, v4

    :goto_1
    if-eqz v9, :cond_5

    new-instance v13, Lg10;

    const/4 v14, 0x2

    invoke-direct {v13, v11, v12, v14}, Lg10;-><init>(Lo10;LP30;I)V

    new-instance v14, Lg10;

    const/4 v15, 0x3

    invoke-direct {v14, v11, v12, v15}, Lg10;-><init>(Lo10;LP30;I)V

    invoke-virtual {v9, v13, v14}, LVd2;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LUd2;

    move-result-object v9

    goto :goto_2

    :cond_5
    move-object v9, v4

    :goto_2
    invoke-virtual {v10}, Lde2;->c()Ljava/lang/Object;

    move-result-object v10

    sget-object v13, Ld10;->a:Ld10;

    if-ne v10, v13, :cond_6

    iget-object v10, v12, LP30;->a:Lee2;

    goto :goto_3

    :cond_6
    iget-object v10, v12, LP30;->a:Lee2;

    :goto_3
    if-eqz v2, :cond_7

    sget-object v10, LqL;->t:LqL;

    new-instance v13, Lc3;

    const/4 v14, 0x5

    invoke-direct {v13, v4, v11, v12, v14}, Lc3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v2, v10, v13}, LVd2;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LUd2;

    move-result-object v2

    goto :goto_4

    :cond_7
    move-object v2, v4

    :goto_4
    new-instance v10, Lc3;

    const/4 v11, 0x4

    invoke-direct {v10, v8, v9, v2, v11}, Lc3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface/range {p2 .. p4}, LiX0;->P(J)Leo1;

    move-result-object v11

    iget v2, v11, Leo1;->a:I

    iget v8, v11, Leo1;->b:I

    int-to-long v12, v2

    shl-long/2addr v12, v7

    int-to-long v8, v8

    and-long/2addr v8, v5

    or-long/2addr v8, v12

    iget-wide v12, v0, Ln10;->j:J

    sget-wide v14, Led;->a:J

    invoke-static {v12, v13, v14, v15}, LGx0;->a(JJ)Z

    move-result v2

    if-nez v2, :cond_8

    iget-wide v12, v0, Ln10;->j:J

    goto :goto_5

    :cond_8
    move-wide v12, v8

    :goto_5
    iget-object v2, v0, Ln10;->c:LVd2;

    if-eqz v2, :cond_9

    new-instance v4, Ll10;

    const/4 v14, 0x0

    invoke-direct {v4, v0, v12, v13, v14}, Ll10;-><init>(Ln10;JI)V

    iget-object v14, v0, Ln10;->l:Lm10;

    invoke-virtual {v2, v14, v4}, LVd2;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LUd2;

    move-result-object v4

    :cond_9
    if-eqz v4, :cond_a

    invoke-virtual {v4}, LUd2;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LGx0;

    iget-wide v8, v2, LGx0;->a:J

    :cond_a
    move-wide/from16 v14, p3

    invoke-static {v14, v15, v8, v9}, LtE;->d(JJ)J

    move-result-wide v17

    iget-object v2, v0, Ln10;->d:LVd2;

    const-wide/16 v8, 0x0

    if-eqz v2, :cond_b

    sget-object v4, LqL;->u:LqL;

    new-instance v14, Ll10;

    const/4 v15, 0x1

    invoke-direct {v14, v0, v12, v13, v15}, Ll10;-><init>(Ln10;JI)V

    invoke-virtual {v2, v4, v14}, LVd2;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LUd2;

    move-result-object v2

    invoke-virtual {v2}, LUd2;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lyx0;

    iget-wide v14, v2, Lyx0;->a:J

    move-wide/from16 v20, v14

    goto :goto_6

    :cond_b
    move-wide/from16 v20, v8

    :goto_6
    iget-object v2, v0, Ln10;->e:LVd2;

    if-eqz v2, :cond_c

    new-instance v4, Ll10;

    const/4 v14, 0x2

    invoke-direct {v4, v0, v12, v13, v14}, Ll10;-><init>(Ln10;JI)V

    iget-object v14, v0, Ln10;->m:Lm10;

    invoke-virtual {v2, v14, v4}, LVd2;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LUd2;

    move-result-object v2

    invoke-virtual {v2}, LUd2;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lyx0;

    iget-wide v14, v2, Lyx0;->a:J

    goto :goto_7

    :cond_c
    move-wide v14, v8

    :goto_7
    iget-object v2, v0, Ln10;->k:Lp7;

    if-eqz v2, :cond_d

    sget-object v19, LbJ0;->a:LbJ0;

    move-wide/from16 v22, v14

    move-wide v15, v12

    move-wide/from16 v12, v22

    move-object v14, v2

    invoke-interface/range {v14 .. v19}, Lp7;->a(JJLbJ0;)J

    move-result-wide v8

    goto :goto_8

    :cond_d
    move-wide v12, v14

    :goto_8
    invoke-static {v8, v9, v12, v13}, Lyx0;->c(JJ)J

    move-result-wide v12

    shr-long v7, v17, v7

    long-to-int v2, v7

    and-long v4, v17, v5

    long-to-int v4, v4

    move-object/from16 v16, v10

    new-instance v10, Lk10;

    move-wide/from16 v14, v20

    invoke-direct/range {v10 .. v16}, Lk10;-><init>(Leo1;JJLc3;)V

    invoke-interface {v1, v2, v4, v3, v10}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v1

    return-object v1

    :cond_e
    move-wide/from16 v14, p3

    invoke-interface/range {p2 .. p4}, LiX0;->P(J)Leo1;

    move-result-object v2

    iget v4, v2, Leo1;->a:I

    iget v5, v2, Leo1;->b:I

    new-instance v6, Lk8;

    const/4 v7, 0x4

    invoke-direct {v6, v2, v7}, Lk8;-><init>(Leo1;I)V

    invoke-interface {v1, v4, v5, v3, v6}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v1

    return-object v1
.end method

.method public final onAttach()V
    .locals 2

    invoke-super {p0}, Lg11;->onAttach()V

    sget-wide v0, Led;->a:J

    iput-wide v0, p0, Ln10;->j:J

    return-void
.end method

.method public final t0()Lp7;
    .locals 3

    iget-object v0, p0, Ln10;->b:Lde2;

    invoke-virtual {v0}, Lde2;->f()LXd2;

    move-result-object v0

    sget-object v1, Ld10;->a:Ld10;

    sget-object v2, Ld10;->b:Ld10;

    invoke-interface {v0, v1, v2}, LXd2;->b(Ljava/lang/Enum;Ljava/lang/Enum;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Ln10;->f:Lo10;

    iget-object v0, v0, Lo10;->a:Lee2;

    iget-object v0, v0, Lee2;->c:Lrv;

    if-eqz v0, :cond_1

    iget-object v0, v0, Lrv;->a:Lp7;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-object v0

    :cond_1
    :goto_0
    iget-object v0, p0, Ln10;->g:LP30;

    iget-object v0, v0, LP30;->a:Lee2;

    iget-object v0, v0, Lee2;->c:Lrv;

    if-eqz v0, :cond_5

    iget-object v0, v0, Lrv;->a:Lp7;

    return-object v0

    :cond_2
    iget-object v0, p0, Ln10;->g:LP30;

    iget-object v0, v0, LP30;->a:Lee2;

    iget-object v0, v0, Lee2;->c:Lrv;

    if-eqz v0, :cond_4

    iget-object v0, v0, Lrv;->a:Lp7;

    if-nez v0, :cond_3

    goto :goto_1

    :cond_3
    return-object v0

    :cond_4
    :goto_1
    iget-object v0, p0, Ln10;->f:Lo10;

    iget-object v0, v0, Lo10;->a:Lee2;

    iget-object v0, v0, Lee2;->c:Lrv;

    if-eqz v0, :cond_5

    iget-object v0, v0, Lrv;->a:Lp7;

    return-object v0

    :cond_5
    const/4 v0, 0x0

    return-object v0
.end method
