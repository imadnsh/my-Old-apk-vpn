.class public final LF10;
.super Lgx;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lo41;)V
    .locals 15

    sget-object v0, LX10;->a:LX10;

    sget-object v2, LX10;->b:LJ10;

    sget-object v4, LN01;->d:LN01;

    sget-object v5, Lmx;->a:Lmx;

    sget-object v7, LyR0;->e:LpR0;

    sget-object v6, Ls00;->a:Ls00;

    move-object v1, p0

    move-object/from16 v3, p1

    invoke-direct/range {v1 .. v7}, Lgx;-><init>(LlM;Lo41;LN01;Lmx;Ljava/util/Collection;LV02;)V

    sget-object v11, LW81;->c:LTd;

    new-instance v8, LYw;

    const/4 v10, 0x0

    const/4 v13, 0x1

    const/4 v12, 0x1

    sget-object v14, LIX1;->j9:Ltd1;

    move-object v9, p0

    invoke-direct/range {v8 .. v14}, LYw;-><init>(Ldx;LzE;LUd;ZILIX1;)V

    move-object v0, v8

    sget-object v2, LKR;->d:LJR;

    invoke-virtual {v0, v6, v2}, LYw;->V0(Ljava/util/List;LJR;)V

    sget-object v2, LR10;->f:LR10;

    invoke-virtual {v0}, LmM;->getName()Lo41;

    move-result-object v3

    iget-object v3, v3, Lo41;->a:Ljava/lang/String;

    const-string v4, ""

    filled-new-array {v3, v4}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, LX10;->b(LR10;[Ljava/lang/String;)LQ10;

    move-result-object v10

    new-instance v8, LT10;

    sget-object v11, LW10;->v:LW10;

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/String;

    invoke-static {v11, v3}, LX10;->d(LW10;[Ljava/lang/String;)LV10;

    move-result-object v9

    new-array v14, v2, [Ljava/lang/String;

    const/4 v13, 0x0

    move-object v12, v6

    invoke-direct/range {v8 .. v14}, LT10;-><init>(Lig2;LQ10;LW10;Ljava/util/List;Z[Ljava/lang/String;)V

    iput-object v8, v0, LYe0;->h:LtI0;

    invoke-static {v0}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    invoke-virtual {p0, v10, v2, v0}, Lgx;->l0(LaZ0;Ljava/util/Set;LYw;)V

    return-void
.end method


# virtual methods
.method public final D(LOg2;LzI0;)LaZ0;
    .locals 1

    sget-object p2, LR10;->f:LR10;

    invoke-virtual {p0}, LO;->getName()Lo41;

    move-result-object v0

    iget-object v0, v0, Lo41;->a:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    filled-new-array {v0, p1}, [Ljava/lang/String;

    move-result-object p1

    invoke-static {p2, p1}, LX10;->b(LR10;[Ljava/lang/String;)LQ10;

    move-result-object p1

    return-object p1
.end method

.method public final Y(LQg2;)Ldx;
    .locals 1

    const-string v0, "substitutor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public final c(LQg2;)LnM;
    .locals 1

    const-string v0, "substitutor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, LO;->getName()Lo41;

    move-result-object v0

    invoke-virtual {v0}, Lo41;->b()Ljava/lang/String;

    move-result-object v0

    const-string v1, "asString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
