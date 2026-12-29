.class public abstract LW91;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Z

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, LW91;->a:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;)V
    .locals 35

    move-object/from16 v0, p0

    .line 1
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v1

    const-string v2, "randomUUID()"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v1, v0, LW91;->b:Ljava/lang/Object;

    .line 3
    new-instance v3, Lpv2;

    iget-object v1, v0, LW91;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/UUID;

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v1, "id.toString()"

    invoke-static {v4, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v6

    const/16 v18, 0x0

    const/16 v28, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v10, 0x0

    const-wide/16 v12, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v19, 0x0

    const-wide/16 v21, 0x0

    const-wide/16 v23, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v29, 0x0

    const-wide/16 v30, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const v34, 0x7ffffa

    .line 4
    invoke-direct/range {v3 .. v34}, Lpv2;-><init>(Ljava/lang/String;LVu2;Ljava/lang/String;Ljava/lang/String;LsJ;LsJ;JJJLpE;IIJJJJZIIJIII)V

    .line 5
    iput-object v3, v0, LW91;->c:Ljava/lang/Object;

    .line 6
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    .line 7
    new-instance v2, Ljava/util/LinkedHashSet;

    const/4 v3, 0x1

    invoke-static {v3}, LgW0;->e0(I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/LinkedHashSet;-><init>(I)V

    invoke-static {v1, v2}, Lli;->N0([Ljava/lang/Object;Ljava/util/LinkedHashSet;)V

    .line 8
    iput-object v2, v0, LW91;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public abstract a(LTs;)V
.end method

.method public b()Llv2;
    .locals 41

    move-object/from16 v0, p0

    invoke-virtual {v0}, LW91;->c()Llv2;

    move-result-object v1

    iget-object v2, v0, LW91;->c:Ljava/lang/Object;

    check-cast v2, Lpv2;

    iget-object v2, v2, Lpv2;->j:LpE;

    invoke-virtual {v2}, LpE;->a()Z

    move-result v3

    if-nez v3, :cond_1

    iget-boolean v3, v2, LpE;->d:Z

    if-nez v3, :cond_1

    iget-boolean v3, v2, LpE;->b:Z

    if-nez v3, :cond_1

    iget-boolean v2, v2, LpE;->c:Z

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v2, 0x1

    :goto_1
    iget-object v3, v0, LW91;->c:Ljava/lang/Object;

    check-cast v3, Lpv2;

    iget-boolean v4, v3, Lpv2;->q:Z

    if-eqz v4, :cond_4

    if-nez v2, :cond_3

    iget-wide v2, v3, Lpv2;->g:J

    const-wide/16 v4, 0x0

    cmp-long v2, v2, v4

    if-gtz v2, :cond_2

    goto :goto_2

    :cond_2
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Expedited jobs cannot be delayed"

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_3
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Expedited jobs only support network and storage constraints"

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_4
    :goto_2
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v2

    const-string v3, "randomUUID()"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v2, v0, LW91;->b:Ljava/lang/Object;

    new-instance v4, Lpv2;

    invoke-virtual {v2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v2, "id.toString()"

    invoke-static {v5, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, LW91;->c:Ljava/lang/Object;

    check-cast v2, Lpv2;

    const-string v3, "other"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v7, v2, Lpv2;->c:Ljava/lang/String;

    iget-object v6, v2, Lpv2;->b:LVu2;

    iget-object v8, v2, Lpv2;->d:Ljava/lang/String;

    new-instance v9, LsJ;

    iget-object v3, v2, Lpv2;->e:LsJ;

    invoke-direct {v9, v3}, LsJ;-><init>(LsJ;)V

    new-instance v10, LsJ;

    iget-object v3, v2, Lpv2;->f:LsJ;

    invoke-direct {v10, v3}, LsJ;-><init>(LsJ;)V

    iget-wide v11, v2, Lpv2;->g:J

    iget-wide v13, v2, Lpv2;->h:J

    move-object v15, v4

    iget-wide v3, v2, Lpv2;->i:J

    move-object/from16 v36, v1

    new-instance v1, LpE;

    move-wide/from16 v16, v3

    iget-object v3, v2, Lpv2;->j:LpE;

    invoke-direct {v1, v3}, LpE;-><init>(LpE;)V

    iget v3, v2, Lpv2;->k:I

    iget v4, v2, Lpv2;->l:I

    move/from16 v18, v3

    move/from16 v19, v4

    iget-wide v3, v2, Lpv2;->m:J

    move-wide/from16 v20, v3

    iget-wide v3, v2, Lpv2;->n:J

    move-wide/from16 v22, v3

    iget-wide v3, v2, Lpv2;->o:J

    move-wide/from16 v24, v3

    iget-wide v3, v2, Lpv2;->p:J

    move-object/from16 v26, v1

    iget-boolean v1, v2, Lpv2;->q:Z

    move/from16 v28, v1

    iget v1, v2, Lpv2;->r:I

    move/from16 v29, v1

    iget v1, v2, Lpv2;->s:I

    move-wide/from16 v30, v3

    iget-wide v3, v2, Lpv2;->u:J

    move/from16 v27, v1

    iget v1, v2, Lpv2;->v:I

    iget v2, v2, Lpv2;->w:I

    const/high16 v35, 0x80000

    move/from16 v33, v1

    move/from16 v34, v2

    move-wide/from16 v37, v3

    move-object v4, v15

    move-wide/from16 v15, v16

    move-object/from16 v17, v26

    move-wide/from16 v39, v30

    move/from16 v30, v27

    move-wide/from16 v31, v37

    move-wide/from16 v26, v39

    invoke-direct/range {v4 .. v35}, Lpv2;-><init>(Ljava/lang/String;LVu2;Ljava/lang/String;Ljava/lang/String;LsJ;LsJ;JJJLpE;IIJJJJZIIJIII)V

    move-object v15, v4

    iput-object v15, v0, LW91;->c:Ljava/lang/Object;

    return-object v36
.end method

.method public abstract c()Llv2;
.end method

.method public abstract d()Ljava/lang/String;
.end method

.method public abstract e()LW91;
.end method

.method public f()LW91;
    .locals 10

    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    const-string v1, "backoffPolicy"

    const/4 v2, 0x1

    invoke-static {v2, v1}, LxM;->r(ILjava/lang/String;)V

    const-string v1, "timeUnit"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-boolean v2, p0, LW91;->a:Z

    iget-object v1, p0, LW91;->c:Ljava/lang/Object;

    check-cast v1, Lpv2;

    iput v2, v1, Lpv2;->l:I

    const-wide/16 v2, 0x2710

    invoke-virtual {v0, v2, v3}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v4

    sget-object v0, Lpv2;->x:Ljava/lang/String;

    const-wide/32 v6, 0x112a880

    cmp-long v6, v4, v6

    if-lez v6, :cond_0

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v6

    const-string v7, "Backoff delay duration exceeds maximum value"

    invoke-virtual {v6, v0, v7}, Ly80;->m(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    cmp-long v2, v4, v2

    if-gez v2, :cond_1

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v2

    const-string v3, "Backoff delay duration less than minimum value"

    invoke-virtual {v2, v0, v3}, Ly80;->m(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    const-wide/16 v6, 0x2710

    const-wide/32 v8, 0x112a880

    invoke-static/range {v4 .. v9}, Lfk0;->s(JJJ)J

    move-result-wide v2

    iput-wide v2, v1, Lpv2;->m:J

    move-object v0, p0

    check-cast v0, Lan1;

    return-object v0
.end method

.method public g(JLjava/util/concurrent/TimeUnit;)LW91;
    .locals 2

    const-string v0, "timeUnit"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LW91;->c:Ljava/lang/Object;

    check-cast v0, Lpv2;

    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide p1

    iput-wide p1, v0, Lpv2;->g:J

    const-wide p1, 0x7fffffffffffffffL

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    sub-long/2addr p1, v0

    iget-object p3, p0, LW91;->c:Ljava/lang/Object;

    check-cast p3, Lpv2;

    iget-wide v0, p3, Lpv2;->g:J

    cmp-long p1, p1, v0

    if-lez p1, :cond_0

    invoke-virtual {p0}, LW91;->e()LW91;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "The given initial delay is too large and will cause an overflow!"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public h(LsJ;)LW91;
    .locals 1

    const-string v0, "inputData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LW91;->c:Ljava/lang/Object;

    check-cast v0, Lpv2;

    iput-object p1, v0, Lpv2;->e:LsJ;

    invoke-virtual {p0}, LW91;->e()LW91;

    move-result-object p1

    return-object p1
.end method
