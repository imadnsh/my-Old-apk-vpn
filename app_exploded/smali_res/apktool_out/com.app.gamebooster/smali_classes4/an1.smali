.class public final Lan1;
.super LW91;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ljava/lang/Class;J)V
    .locals 17

    sget-object v0, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    const-string v1, "repeatIntervalTimeUnit"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct/range {p0 .. p1}, LW91;-><init>(Ljava/lang/Class;)V

    move-object/from16 v1, p0

    iget-object v2, v1, LW91;->c:Ljava/lang/Object;

    check-cast v2, Lpv2;

    move-wide/from16 v3, p2

    invoke-virtual {v0, v3, v4}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v3

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lpv2;->x:Ljava/lang/String;

    const-wide/32 v5, 0xdbba0

    cmp-long v7, v3, v5

    const-string v8, "Interval duration lesser than minimum allowed value; Changed to 900000"

    if-gez v7, :cond_0

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v9

    invoke-virtual {v9, v0, v8}, Ly80;->m(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    if-gez v7, :cond_1

    move-wide v9, v5

    goto :goto_0

    :cond_1
    move-wide v9, v3

    :goto_0
    if-gez v7, :cond_2

    move-wide v11, v5

    goto :goto_1

    :cond_2
    move-wide v11, v3

    :goto_1
    cmp-long v3, v9, v5

    if-gez v3, :cond_3

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v4

    invoke-virtual {v4, v0, v8}, Ly80;->m(Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    if-gez v3, :cond_4

    goto :goto_2

    :cond_4
    move-wide v5, v9

    :goto_2
    iput-wide v5, v2, Lpv2;->h:J

    const-wide/32 v3, 0x493e0

    cmp-long v3, v11, v3

    if-gez v3, :cond_5

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v3

    const-string v4, "Flex duration lesser than minimum allowed value; Changed to 300000"

    invoke-virtual {v3, v0, v4}, Ly80;->m(Ljava/lang/String;Ljava/lang/String;)V

    :cond_5
    iget-wide v3, v2, Lpv2;->h:J

    cmp-long v3, v11, v3

    if-lez v3, :cond_6

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Flex duration greater than interval duration; Changed to "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v0, v4}, Ly80;->m(Ljava/lang/String;Ljava/lang/String;)V

    :cond_6
    const-wide/32 v13, 0x493e0

    iget-wide v3, v2, Lpv2;->h:J

    move-wide v15, v3

    invoke-static/range {v11 .. v16}, Lfk0;->s(JJJ)J

    move-result-wide v3

    iput-wide v3, v2, Lpv2;->i:J

    return-void
.end method


# virtual methods
.method public final c()Llv2;
    .locals 4

    iget-boolean v0, p0, LW91;->a:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LW91;->c:Ljava/lang/Object;

    check-cast v0, Lpv2;

    iget-object v0, v0, Lpv2;->j:LpE;

    iget-boolean v0, v0, LpE;->c:Z

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Cannot set backoff criteria on an idle mode job"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    iget-object v0, p0, LW91;->c:Ljava/lang/Object;

    check-cast v0, Lpv2;

    iget-boolean v1, v0, Lpv2;->q:Z

    if-nez v1, :cond_2

    new-instance v1, Lbn1;

    iget-object v2, p0, LW91;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/UUID;

    iget-object v3, p0, LW91;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashSet;

    invoke-direct {v1, v2, v0, v3}, Llv2;-><init>(Ljava/util/UUID;Lpv2;Ljava/util/LinkedHashSet;)V

    return-object v1

    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "PeriodicWorkRequests cannot be expedited"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final e()LW91;
    .locals 0

    return-object p0
.end method
