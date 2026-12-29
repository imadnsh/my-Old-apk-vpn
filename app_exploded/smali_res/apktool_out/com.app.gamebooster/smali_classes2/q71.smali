.class public final Lq71;
.super LT31;
.source "SourceFile"


# instance fields
.field public final o:LT31;

.field public p:Z


# direct methods
.method public constructor <init>(JLTW1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LT31;)V
    .locals 0

    invoke-direct/range {p0 .. p5}, LT31;-><init>(JLTW1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    move-object p1, p0

    iput-object p6, p1, Lq71;->o:LT31;

    invoke-virtual {p6}, LT31;->k()V

    return-void
.end method


# virtual methods
.method public final c()V
    .locals 1

    iget-boolean v0, p0, LOW1;->c:Z

    if-nez v0, :cond_0

    invoke-super {p0}, LT31;->c()V

    iget-boolean v0, p0, Lq71;->p:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Lq71;->p:Z

    iget-object v0, p0, Lq71;->o:LT31;

    invoke-virtual {v0}, LT31;->l()V

    :cond_0
    return-void
.end method

.method public final w()LHP;
    .locals 11

    iget-object v0, p0, Lq71;->o:LT31;

    iget-boolean v1, v0, LT31;->m:Z

    if-nez v1, :cond_0

    iget-boolean v1, v0, LOW1;->c:Z

    if-eqz v1, :cond_1

    :cond_0
    move-object v2, p0

    goto/16 :goto_7

    :cond_1
    iget-object v5, p0, LT31;->h:LP31;

    iget-wide v8, p0, LOW1;->b:J

    const/4 v1, 0x0

    if-eqz v5, :cond_2

    invoke-virtual {v0}, LOW1;->g()J

    move-result-wide v2

    iget-object v0, p0, Lq71;->o:LT31;

    invoke-virtual {v0}, LOW1;->d()LTW1;

    move-result-object v0

    invoke-static {v2, v3, p0, v0}, LVW1;->b(JLT31;LTW1;)Ljava/util/HashMap;

    move-result-object v0

    move-object v6, v0

    goto :goto_0

    :cond_2
    move-object v6, v1

    :goto_0
    sget-object v10, LVW1;->c:Ljava/lang/Object;

    monitor-enter v10

    :try_start_0
    invoke-static {p0}, LVW1;->c(LOW1;)V

    if-eqz v5, :cond_3

    iget v0, v5, LP31;->d:I

    if-nez v0, :cond_4

    :cond_3
    move-object v2, p0

    goto :goto_1

    :cond_4
    iget-object v0, p0, Lq71;->o:LT31;

    invoke-virtual {v0}, LOW1;->g()J

    move-result-wide v3

    iget-object v0, p0, Lq71;->o:LT31;

    invoke-virtual {v0}, LOW1;->d()LTW1;

    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    move-object v2, p0

    :try_start_1
    invoke-virtual/range {v2 .. v7}, LT31;->z(JLP31;Ljava/util/HashMap;LTW1;)LHP;

    move-result-object v0

    sget-object v3, LQW1;->A:LQW1;

    invoke-virtual {v0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v3, :cond_5

    monitor-exit v10

    return-object v0

    :cond_5
    :try_start_2
    iget-object v0, v2, Lq71;->o:LT31;

    invoke-virtual {v0}, LT31;->x()LP31;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-virtual {v0, v5}, LP31;->j(LP31;)V

    goto :goto_2

    :catchall_0
    move-exception v0

    goto/16 :goto_6

    :cond_6
    iget-object v0, v2, Lq71;->o:LT31;

    invoke-virtual {v0, v5}, LT31;->B(LP31;)V

    iput-object v1, v2, LT31;->h:LP31;

    goto :goto_2

    :catchall_1
    move-exception v0

    move-object v2, p0

    goto/16 :goto_6

    :goto_1
    invoke-virtual {p0}, LOW1;->a()V

    :goto_2
    iget-object v0, v2, Lq71;->o:LT31;

    invoke-virtual {v0}, LOW1;->g()J

    move-result-wide v0

    invoke-static {v0, v1, v8, v9}, Lbz0;->v(JJ)I

    move-result v0

    if-gez v0, :cond_7

    iget-object v0, v2, Lq71;->o:LT31;

    invoke-virtual {v0}, LT31;->v()V

    :cond_7
    iget-object v0, v2, Lq71;->o:LT31;

    invoke-virtual {v0}, LOW1;->d()LTW1;

    move-result-object v1

    invoke-virtual {v1, v8, v9}, LTW1;->b(J)LTW1;

    move-result-object v1

    iget-object v3, v2, LT31;->j:LTW1;

    invoke-virtual {v1, v3}, LTW1;->a(LTW1;)LTW1;

    move-result-object v1

    invoke-virtual {v0, v1}, LOW1;->r(LTW1;)V

    iget-object v0, v2, Lq71;->o:LT31;

    invoke-virtual {v0, v8, v9}, LT31;->A(J)V

    iget-object v0, v2, Lq71;->o:LT31;

    iget v1, v2, LOW1;->d:I

    const/4 v3, -0x1

    iput v3, v2, LOW1;->d:I

    if-ltz v1, :cond_8

    iget-object v3, v0, LT31;->k:[I

    const-string v4, "<this>"

    invoke-static {v3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v4, v3

    add-int/lit8 v5, v4, 0x1

    invoke-static {v3, v5}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v3

    aput v1, v3, v4

    iput-object v3, v0, LT31;->k:[I

    goto :goto_3

    :cond_8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_3
    iget-object v0, v2, Lq71;->o:LT31;

    iget-object v1, v2, LT31;->j:LTW1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    monitor-enter v10
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    iget-object v3, v0, LT31;->j:LTW1;

    invoke-virtual {v3, v1}, LTW1;->f(LTW1;)LTW1;

    move-result-object v1

    iput-object v1, v0, LT31;->j:LTW1;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    monitor-exit v10

    iget-object v0, v2, Lq71;->o:LT31;

    iget-object v1, v2, LT31;->k:[I

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    array-length v3, v1

    if-nez v3, :cond_9

    goto :goto_5

    :cond_9
    iget-object v3, v0, LT31;->k:[I

    array-length v4, v3

    if-nez v4, :cond_a

    goto :goto_4

    :cond_a
    array-length v4, v3

    array-length v5, v1

    add-int v6, v4, v5

    invoke-static {v3, v6}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v3

    const/4 v6, 0x0

    invoke-static {v1, v6, v3, v4, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    move-object v1, v3

    :goto_4
    iput-object v1, v0, LT31;->k:[I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_5
    monitor-exit v10

    const/4 v0, 0x1

    iput-boolean v0, v2, LT31;->m:Z

    iget-boolean v1, v2, Lq71;->p:Z

    if-nez v1, :cond_b

    iput-boolean v0, v2, Lq71;->p:Z

    iget-object v0, v2, Lq71;->o:LT31;

    invoke-virtual {v0}, LT31;->l()V

    :cond_b
    sget-object v0, LQW1;->A:LQW1;

    return-object v0

    :catchall_2
    move-exception v0

    :try_start_5
    monitor-exit v10

    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_6
    monitor-exit v10

    throw v0

    :goto_7
    new-instance v0, LPW1;

    invoke-direct {v0, p0}, LPW1;-><init>(LT31;)V

    return-object v0
.end method
