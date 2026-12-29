.class public final LVf1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LYn0;
.implements Lep0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LVf1$a;,
        LVf1$b;
    }
.end annotation


# instance fields
.field public final a:LUf1;

.field public final b:LpD;

.field public final c:LM81;

.field public final d:LQD0;

.field public final e:LQq0;

.field public final f:Lv42;

.field public final g:Ljava/util/LinkedHashMap;

.field public final h:Ljava/util/ArrayList;

.field public final i:LUq2;

.field public final j:LUq2;

.field public k:Z

.field public final l:LQA;

.field public m:I


# direct methods
.method public constructor <init>(Ljava/util/List;LUf1;LpD;Lkp0;LM81;LQD0;LQq0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LXn0;",
            ">;",
            "LUf1;",
            "LpD;",
            "Lkp0;",
            "LM81;",
            "LQD0;",
            "LQq0;",
            ")V"
        }
    .end annotation

    const-string v0, "executors"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_operationModelStore"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_time"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p4, "_newRecordState"

    invoke-static {p5, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p4, "_jwtTokenStore"

    invoke-static {p6, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p4, "_identityVerificationService"

    invoke-static {p7, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LVf1;->a:LUf1;

    iput-object p3, p0, LVf1;->b:LpD;

    iput-object p5, p0, LVf1;->c:LM81;

    iput-object p6, p0, LVf1;->d:LQD0;

    iput-object p7, p0, LVf1;->e:LQq0;

    sget-object p2, LVf1$c;->i:LVf1$c;

    invoke-static {p2}, Ls81;->U(Lte0;)Lv42;

    move-result-object p2

    iput-object p2, p0, LVf1;->f:Lv42;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, LVf1;->h:Ljava/util/ArrayList;

    new-instance p2, LUq2;

    invoke-direct {p2}, LUq2;-><init>()V

    iput-object p2, p0, LVf1;->i:LUq2;

    new-instance p2, LUq2;

    invoke-direct {p2}, LUq2;-><init>()V

    iput-object p2, p0, LVf1;->j:LUq2;

    invoke-static {}, LC90;->a()LQA;

    move-result-object p2

    iput-object p2, p0, LVf1;->l:LQA;

    new-instance p2, Ljava/util/LinkedHashMap;

    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LXn0;

    invoke-interface {p3}, LXn0;->b()Ljava/util/List;

    move-result-object p4

    invoke-interface {p4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p4

    :goto_0
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    move-result p5

    if-eqz p5, :cond_0

    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Ljava/lang/String;

    invoke-interface {p2, p5, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    iput-object p2, p0, LVf1;->g:Ljava/util/LinkedHashMap;

    return-void
.end method

.method public static final a(LVf1;LAF;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v2, v1, Ldg1;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Ldg1;

    iget v3, v2, Ldg1;->i:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Ldg1;->i:I

    goto :goto_0

    :cond_0
    new-instance v2, Ldg1;

    invoke-direct {v2, v0, v1}, Ldg1;-><init>(LVf1;LyF;)V

    :goto_0
    iget-object v1, v2, Ldg1;->g:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, Ldg1;->i:I

    const/4 v5, 0x4

    const/4 v6, 0x3

    const/4 v7, 0x2

    const/4 v8, 0x1

    if-eqz v4, :cond_5

    if-eq v4, v8, :cond_4

    if-eq v4, v7, :cond_3

    if-eq v4, v6, :cond_2

    if-ne v4, v5, :cond_1

    iget-object v0, v2, Ldg1;->f:LVf1;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    move v1, v5

    goto/16 :goto_c

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v0, v2, Ldg1;->f:LVf1;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_a

    :cond_3
    iget-object v0, v2, Ldg1;->f:LVf1;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_9

    :cond_4
    iget-object v0, v2, Ldg1;->f:LVf1;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_5
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    iput-object v0, v2, Ldg1;->f:LVf1;

    iput v8, v2, Ldg1;->i:I

    invoke-virtual {v0, v2}, LVf1;->k(LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_6

    goto/16 :goto_b

    :cond_6
    :goto_1
    iget v1, v0, LVf1;->m:I

    add-int/2addr v1, v8

    iput v1, v0, LVf1;->m:I

    :goto_2
    iget-boolean v1, v0, LVf1;->k:Z

    const/4 v4, 0x0

    if-eqz v1, :cond_7

    const-string v0, "OperationRepo is paused"

    invoke-static {v0, v4}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :cond_7
    iget v1, v0, LVf1;->m:I

    if-nez v1, :cond_8

    const/4 v1, 0x0

    goto :goto_3

    :cond_8
    add-int/lit8 v1, v1, -0x1

    :goto_3
    iget-object v9, v0, LVf1;->b:LpD;

    invoke-virtual {v9}, LmV1;->a()LQ01;

    move-result-object v9

    check-cast v9, LoD;

    invoke-virtual {v9}, LoD;->getUseIdentityVerification$com_onesignal_core()LND0;

    move-result-object v9

    sget-object v10, LND0;->UNKNOWN:LND0;

    if-ne v9, v10, :cond_9

    move-object v1, v4

    goto/16 :goto_8

    :cond_9
    iget-object v9, v0, LVf1;->e:LQq0;

    invoke-virtual {v9}, LQq0;->b()Z

    move-result v9

    iget-object v10, v0, LVf1;->e:LQq0;

    invoke-virtual {v10}, LQq0;->a()Z

    move-result v10

    iget-object v11, v0, LVf1;->h:Ljava/util/ArrayList;

    monitor-enter v11

    :try_start_0
    iget-object v12, v0, LVf1;->h:Ljava/util/ArrayList;

    invoke-virtual {v12}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_4
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_d

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object v14, v13

    check-cast v14, LVf1$b;

    iget-object v15, v14, LVf1$b;->a:LSf1;

    invoke-virtual {v15}, LSf1;->getCanStartExecute()Z

    move-result v15

    if-eqz v15, :cond_c

    iget-object v15, v0, LVf1;->c:LM81;

    iget-object v5, v14, LVf1$b;->a:LSf1;

    invoke-virtual {v5}, LSf1;->getApplyToRecordId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v15, v5}, LM81;->a(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_c

    iget v5, v14, LVf1$b;->c:I

    if-gt v5, v1, :cond_c

    if-eqz v9, :cond_e

    iget-object v5, v0, LVf1;->d:LQD0;

    iget-object v14, v14, LVf1$b;->a:LSf1;

    const-string v15, "op"

    invoke-static {v14, v15}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v10, :cond_e

    invoke-virtual {v14}, LSf1;->getRequiresJwt()Z

    move-result v15

    if-nez v15, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual {v14}, LSf1;->getExternalId()Ljava/lang/String;

    move-result-object v14

    if-nez v14, :cond_b

    goto :goto_5

    :cond_b
    invoke-virtual {v5, v14}, LQD0;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_c

    goto :goto_6

    :catchall_0
    move-exception v0

    goto/16 :goto_d

    :cond_c
    :goto_5
    const/4 v5, 0x4

    goto :goto_4

    :cond_d
    move-object v13, v4

    :cond_e
    :goto_6
    check-cast v13, LVf1$b;

    if-eqz v13, :cond_f

    iget-object v1, v0, LVf1;->h:Ljava/util/ArrayList;

    invoke-virtual {v1, v13}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {v0, v13}, LVf1;->h(LVf1$b;)Ljava/util/ArrayList;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_7

    :cond_f
    move-object v1, v4

    :goto_7
    monitor-exit v11

    :goto_8
    sget-object v5, LfS0;->DEBUG:LfS0;

    sget-object v9, LPS0;->a:LPS0;

    const-string v9, "level"

    invoke-static {v5, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v9, LPS0;->h:LfS0;

    invoke-virtual {v5, v9}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v9

    if-lt v9, v8, :cond_10

    sget-object v9, LPS0;->g:LfS0;

    invoke-virtual {v5, v9}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v5

    if-ge v5, v8, :cond_11

    :cond_10
    iget-object v5, v0, LVf1;->h:Ljava/util/ArrayList;

    monitor-enter v5

    :try_start_1
    iget-object v9, v0, LVf1;->h:Ljava/util/ArrayList;

    invoke-static {v9}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v5

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v10, "processQueueForever:ops:\n"

    invoke-direct {v5, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v10, "\nqueue("

    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v10

    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v10, "):\n"

    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v4}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_11
    if-eqz v1, :cond_14

    iput-object v0, v2, Ldg1;->f:LVf1;

    iput v7, v2, Ldg1;->i:I

    invoke-virtual {v0, v1, v2}, LVf1;->f(Ljava/util/ArrayList;LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_12

    goto :goto_b

    :cond_12
    :goto_9
    iget-object v1, v0, LVf1;->b:LpD;

    invoke-virtual {v1}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LoD;

    invoke-virtual {v1}, LoD;->getOpRepoPostWakeDelay()J

    move-result-wide v4

    iput-object v0, v2, Ldg1;->f:LVf1;

    iput v6, v2, Ldg1;->i:I

    invoke-static {v4, v5, v2}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_13

    goto :goto_b

    :cond_13
    :goto_a
    const/4 v5, 0x4

    goto/16 :goto_2

    :cond_14
    iput-object v0, v2, Ldg1;->f:LVf1;

    const/4 v1, 0x4

    iput v1, v2, Ldg1;->i:I

    invoke-virtual {v0, v2}, LVf1;->k(LAF;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v3, :cond_15

    :goto_b
    return-object v3

    :cond_15
    :goto_c
    iget v4, v0, LVf1;->m:I

    add-int/2addr v4, v8

    iput v4, v0, LVf1;->m:I

    move v5, v1

    goto/16 :goto_2

    :catchall_1
    move-exception v0

    monitor-exit v5

    throw v0

    :goto_d
    monitor-exit v11

    throw v0
.end method


# virtual methods
.method public final b(ILjava/lang/Integer;Lbg1;)Ljava/lang/Object;
    .locals 6

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "retryAfterSeconds: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    int-to-long v2, p2

    goto :goto_0

    :cond_0
    const-wide/16 v2, 0x0

    :goto_0
    int-to-long p1, p1

    iget-object v0, p0, LVf1;->b:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getOpRepoDefaultFailRetryBackoff()J

    move-result-wide v4

    mul-long/2addr v4, p1

    const/16 p1, 0x3e8

    int-to-long p1, p1

    mul-long/2addr v2, p1

    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->max(JJ)J

    move-result-wide p1

    const-wide/16 v2, 0x1

    cmp-long v0, p1, v2

    if-gez v0, :cond_1

    goto :goto_1

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Operations being delay for: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v2, " ms"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, LXf1;

    invoke-direct {v0, p0, v1}, LXf1;-><init>(LVf1;LyF;)V

    invoke-static {p1, p2, v0, p3}, LC90;->m0(JLkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_2

    return-object p1

    :cond_2
    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final c(JLAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p3, LYf1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LYf1;

    iget v1, v0, LYf1;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LYf1;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LYf1;

    invoke-direct {v0, p0, p3}, LYf1;-><init>(LVf1;LyF;)V

    :goto_0
    iget-object p3, v0, LYf1;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LYf1;->j:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-wide p1, v0, LYf1;->g:J

    iget-object v0, v0, LYf1;->f:LVf1;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v0, LYf1;->f:LVf1;

    iput-wide p1, v0, LYf1;->g:J

    iput v3, v0, LYf1;->j:I

    invoke-static {p1, p2, v0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    :goto_1
    iget-object p3, v0, LVf1;->h:Ljava/util/ArrayList;

    monitor-enter p3

    :try_start_0
    iget-object v1, v0, LVf1;->h:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_4

    iget-object v0, v0, LVf1;->i:LUq2;

    new-instance v1, LVf1$a;

    const/4 v2, 0x0

    invoke-direct {v1, v2, p1, p2}, LVf1$a;-><init>(ZJ)V

    invoke-virtual {v0, v1}, LUq2;->a(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_4
    :goto_2
    monitor-exit p3

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_3
    monitor-exit p3

    throw p1
.end method

.method public final d(Ljava/util/List;)V
    .locals 3

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LVf1$b;

    iget-object v1, v1, LVf1$b;->a:LSf1;

    invoke-virtual {v1}, LQ01;->getId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LVf1;->a:LUf1;

    invoke-static {v2, v1}, LIK1;->o0(Lmn0;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVf1$b;

    iget-object v0, v0, LVf1$b;->b:LUq2;

    if-eqz v0, :cond_1

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, LUq2;->a(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    return-void
.end method

.method public final e(LSf1;Z)V
    .locals 3

    invoke-virtual {p0, p1}, LVf1;->j(LSf1;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    sget-object v0, LfS0;->DEBUG:LfS0;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "OperationRepo.enqueue(operation: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", flush: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const/16 v2, 0x29

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, LPS0;->d(LfS0;Ljava/lang/String;)V

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "toString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, v0}, LQ01;->z(Ljava/lang/String;)V

    iget-object v0, p0, LVf1;->f:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LSG;

    new-instance v1, LZf1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, p2, v2}, LZf1;-><init>(LVf1;LSf1;ZLyF;)V

    const/4 p1, 0x3

    invoke-static {v0, v2, v2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public final f(Ljava/util/ArrayList;LAF;)Ljava/lang/Object;
    .locals 22

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v0, p2

    const-string v3, "Could not find executor for operation "

    instance-of v4, v0, Lbg1;

    if-eqz v4, :cond_0

    move-object v4, v0

    check-cast v4, Lbg1;

    iget v5, v4, Lbg1;->l:I

    const/high16 v6, -0x80000000

    and-int v7, v5, v6

    if-eqz v7, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, Lbg1;->l:I

    goto :goto_0

    :cond_0
    new-instance v4, Lbg1;

    invoke-direct {v4, v1, v0}, Lbg1;-><init>(LVf1;LyF;)V

    :goto_0
    iget-object v0, v4, Lbg1;->j:Ljava/lang/Object;

    sget-object v5, LTG;->a:LTG;

    iget v6, v4, Lbg1;->l:I

    const/4 v7, 0x3

    const/4 v8, 0x1

    const/4 v9, 0x2

    const/4 v10, 0x0

    if-eqz v6, :cond_4

    if-eq v6, v8, :cond_3

    if-eq v6, v9, :cond_2

    if-ne v6, v7, :cond_1

    iget-object v2, v4, Lbg1;->g:Ljava/util/List;

    check-cast v2, Ljava/util/List;

    iget-object v3, v4, Lbg1;->f:LVf1;

    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_1a

    :catchall_0
    move-exception v0

    goto/16 :goto_19

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v2, v4, Lbg1;->h:Ljava/lang/Object;

    check-cast v2, LO20;

    iget-object v3, v4, Lbg1;->g:Ljava/util/List;

    check-cast v3, Ljava/util/List;

    iget-object v6, v4, Lbg1;->f:LVf1;

    :try_start_1
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object v0, v2

    move-object v2, v3

    move-object v3, v6

    goto/16 :goto_17

    :catchall_1
    move-exception v0

    move-object v2, v3

    move-object v3, v6

    goto/16 :goto_19

    :cond_3
    iget-object v2, v4, Lbg1;->i:Ljava/util/ArrayList;

    iget-object v3, v4, Lbg1;->h:Ljava/lang/Object;

    check-cast v3, LVf1$b;

    iget-object v6, v4, Lbg1;->g:Ljava/util/List;

    check-cast v6, Ljava/util/List;

    iget-object v11, v4, Lbg1;->f:LVf1;

    :try_start_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    move-object/from16 v21, v3

    move-object v3, v2

    move-object v2, v6

    move-object/from16 v6, v21

    goto :goto_3

    :catchall_2
    move-exception v0

    move-object v2, v6

    :goto_1
    move-object v3, v11

    goto/16 :goto_19

    :cond_4
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_3
    invoke-static {v2}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVf1$b;

    iget-object v6, v1, LVf1;->g:Ljava/util/LinkedHashMap;

    iget-object v11, v0, LVf1$b;->a:LSf1;

    invoke-virtual {v11}, LSf1;->getName()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v6, v11}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LXn0;

    if-eqz v6, :cond_1a

    new-instance v3, Ljava/util/ArrayList;

    const/16 v11, 0xa

    invoke-static {v2, v11}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v11

    invoke-direct {v3, v11}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_2
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_5

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LVf1$b;

    iget-object v12, v12, LVf1$b;->a:LSf1;

    invoke-virtual {v3, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :catchall_3
    move-exception v0

    move-object v3, v1

    goto/16 :goto_19

    :cond_5
    iput-object v1, v4, Lbg1;->f:LVf1;

    iput-object v2, v4, Lbg1;->g:Ljava/util/List;

    iput-object v0, v4, Lbg1;->h:Ljava/lang/Object;

    iput-object v3, v4, Lbg1;->i:Ljava/util/ArrayList;

    iput v8, v4, Lbg1;->l:I

    invoke-interface {v6, v3, v4}, LXn0;->a(Ljava/util/List;LyF;)Ljava/lang/Object;

    move-result-object v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    if-ne v6, v5, :cond_6

    goto/16 :goto_18

    :cond_6
    move-object v11, v6

    move-object v6, v0

    move-object v0, v11

    move-object v11, v1

    :goto_3
    :try_start_4
    check-cast v0, LO20;

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "OperationRepo: execute response = "

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v13, v0, LO20;->a:LP20;

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v10}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v12, v0, LO20;->b:Ljava/util/Map;

    if-eqz v12, :cond_9

    move-object v12, v2

    check-cast v12, Ljava/lang/Iterable;

    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_4
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_7

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LVf1$b;

    iget-object v13, v13, LVf1$b;->a:LSf1;

    iget-object v14, v0, LO20;->b:Ljava/util/Map;

    invoke-virtual {v13, v14}, LSf1;->N(Ljava/util/Map;)V

    goto :goto_4

    :catchall_4
    move-exception v0

    goto/16 :goto_1

    :cond_7
    iget-object v12, v11, LVf1;->h:Ljava/util/ArrayList;

    monitor-enter v12
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    :try_start_5
    iget-object v13, v11, LVf1;->h:Ljava/util/ArrayList;

    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_5
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_8

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LVf1$b;

    iget-object v14, v14, LVf1$b;->a:LSf1;

    iget-object v15, v0, LO20;->b:Ljava/util/Map;

    invoke-virtual {v14, v15}, LSf1;->N(Ljava/util/Map;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    goto :goto_5

    :catchall_5
    move-exception v0

    goto :goto_7

    :cond_8
    :try_start_6
    monitor-exit v12

    iget-object v12, v0, LO20;->b:Ljava/util/Map;

    invoke-interface {v12}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v12

    check-cast v12, Ljava/lang/Iterable;

    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_6
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_9

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    iget-object v14, v11, LVf1;->c:LM81;

    const-string v15, "key"

    invoke-static {v13, v15}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v14, v14, LM81;->b:Ljava/util/LinkedHashMap;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v15

    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v15

    invoke-interface {v14, v13, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_6

    :goto_7
    monitor-exit v12

    throw v0

    :cond_9
    iget-object v12, v0, LO20;->a:LP20;

    sget-object v13, LWf1;->a:[I

    invoke-virtual {v12}, Ljava/lang/Enum;->ordinal()I

    move-result v12

    aget v12, v13, v12

    const/4 v13, 0x0

    packed-switch v12, :pswitch_data_0

    :cond_a
    :goto_8
    move v7, v13

    goto/16 :goto_13

    :pswitch_0
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "Operation execution failed with eventual retry, pausing the operation repo: "

    invoke-virtual {v6, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v10}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-boolean v8, v11, LVf1;->k:Z

    move-object v3, v2

    check-cast v3, Ljava/lang/Iterable;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_b
    :goto_9
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LVf1$b;

    iget-object v6, v6, LVf1$b;->b:LUq2;

    if-eqz v6, :cond_b

    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v6, v8}, LUq2;->a(Ljava/lang/Object;)V

    goto :goto_9

    :cond_c
    iget-object v3, v11, LVf1;->h:Ljava/util/ArrayList;

    monitor-enter v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    :try_start_7
    move-object v6, v2

    check-cast v6, Ljava/lang/Iterable;

    invoke-static {v6}, Ltz;->h1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v6

    check-cast v6, Ljava/lang/Iterable;

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_a
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_d

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LVf1$b;

    iget-object v12, v11, LVf1;->h:Ljava/util/ArrayList;

    new-instance v14, LVf1$b;

    iget-object v15, v8, LVf1$b;->a:LSf1;

    iget v7, v8, LVf1$b;->c:I

    iget v8, v8, LVf1$b;->d:I

    invoke-direct {v14, v15, v10, v7, v8}, LVf1$b;-><init>(LSf1;LUq2;II)V

    invoke-virtual {v12, v13, v14}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    const/4 v7, 0x3

    goto :goto_a

    :catchall_6
    move-exception v0

    goto :goto_b

    :cond_d
    :try_start_8
    monitor-exit v3

    goto :goto_8

    :goto_b
    monitor-exit v3

    throw v0

    :pswitch_1
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Operation execution failed, retrying: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v10}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v3, v11, LVf1;->h:Ljava/util/ArrayList;

    monitor-enter v3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    :try_start_9
    move-object v6, v2

    check-cast v6, Ljava/lang/Iterable;

    invoke-static {v6}, Ltz;->h1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v6

    check-cast v6, Ljava/lang/Iterable;

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    move v7, v13

    :goto_c
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_f

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LVf1$b;

    iget v14, v12, LVf1$b;->d:I

    add-int/2addr v14, v8

    iput v14, v12, LVf1$b;->d:I

    if-le v14, v7, :cond_e

    move v7, v14

    :cond_e
    iget-object v14, v11, LVf1;->h:Ljava/util/ArrayList;

    invoke-virtual {v14, v13, v12}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    goto :goto_c

    :catchall_7
    move-exception v0

    goto :goto_d

    :cond_f
    :try_start_a
    monitor-exit v3

    goto/16 :goto_13

    :goto_d
    monitor-exit v3

    throw v0

    :pswitch_2
    iget-object v3, v11, LVf1;->a:LUf1;

    iget-object v7, v6, LVf1$b;->a:LSf1;

    invoke-virtual {v7}, LQ01;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-static {v3, v7}, LIK1;->o0(Lmn0;Ljava/lang/String;)V

    iget-object v3, v6, LVf1$b;->b:LUq2;

    if-eqz v3, :cond_10

    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v3, v7}, LUq2;->a(Ljava/lang/Object;)V

    :cond_10
    iget-object v3, v11, LVf1;->h:Ljava/util/ArrayList;

    monitor-enter v3
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    :try_start_b
    move-object v7, v2

    check-cast v7, Ljava/lang/Iterable;

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_11
    :goto_e
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_12

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    move-object v14, v12

    check-cast v14, LVf1$b;

    invoke-static {v14, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_11

    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_e

    :catchall_8
    move-exception v0

    goto :goto_10

    :cond_12
    invoke-static {v8}, Ltz;->h1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v6

    check-cast v6, Ljava/lang/Iterable;

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_f
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_13

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LVf1$b;

    iget-object v8, v11, LVf1;->h:Ljava/util/ArrayList;

    invoke-virtual {v8, v13, v7}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_8

    goto :goto_f

    :cond_13
    :try_start_c
    monitor-exit v3

    goto/16 :goto_8

    :goto_10
    monitor-exit v3

    throw v0

    :pswitch_3
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Operation execution failed without retry: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v10}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v11, v2}, LVf1;->d(Ljava/util/List;)V

    goto/16 :goto_8

    :pswitch_4
    iget-object v7, v11, LVf1;->e:LQq0;

    invoke-virtual {v7}, LQq0;->b()Z

    move-result v7

    if-eqz v7, :cond_14

    iget-object v7, v11, LVf1;->d:LQD0;

    iget-object v8, v11, LVf1;->e:LQq0;

    invoke-virtual {v8}, LQq0;->a()Z

    move-result v8

    invoke-static {v11, v6, v2, v7, v8}, Lig1;->a(LVf1;LVf1$b;Ljava/util/List;LQD0;Z)Z

    move-result v6

    if-eqz v6, :cond_14

    goto/16 :goto_8

    :cond_14
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Operation execution failed without retry: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v10}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v11, v2}, LVf1;->d(Ljava/util/List;)V

    goto/16 :goto_8

    :pswitch_5
    move-object v3, v2

    check-cast v3, Ljava/lang/Iterable;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_11
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_15

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LVf1$b;

    iget-object v7, v11, LVf1;->a:LUf1;

    iget-object v6, v6, LVf1$b;->a:LSf1;

    invoke-virtual {v6}, LQ01;->getId()Ljava/lang/String;

    move-result-object v6

    invoke-static {v7, v6}, LIK1;->o0(Lmn0;Ljava/lang/String;)V

    goto :goto_11

    :cond_15
    move-object v3, v2

    check-cast v3, Ljava/lang/Iterable;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_16
    :goto_12
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_a

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LVf1$b;

    iget-object v6, v6, LVf1$b;->b:LUq2;

    if-eqz v6, :cond_16

    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v6, v7}, LUq2;->a(Ljava/lang/Object;)V

    goto :goto_12

    :goto_13
    iget-object v3, v0, LO20;->c:Ljava/util/List;

    if-eqz v3, :cond_18

    iget-object v3, v11, LVf1;->h:Ljava/util/ArrayList;

    monitor-enter v3
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    :try_start_d
    iget-object v6, v0, LO20;->c:Ljava/util/List;

    check-cast v6, Ljava/lang/Iterable;

    invoke-static {v6}, Ltz;->h1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_14
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_17

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v15, v8

    check-cast v15, LSf1;

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v8

    invoke-virtual {v8}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v8

    const-string v12, "toString(...)"

    invoke-static {v8, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v15, v8}, LQ01;->z(Ljava/lang/String;)V

    new-instance v14, LVf1$b;

    const/16 v19, 0xa

    const/16 v20, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-direct/range {v14 .. v20}, LVf1$b;-><init>(LSf1;LUq2;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iget-object v8, v11, LVf1;->h:Ljava/util/ArrayList;

    invoke-virtual {v8, v13, v14}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    iget-object v8, v11, LVf1;->a:LUf1;

    iget-object v12, v14, LVf1$b;->a:LSf1;

    invoke-static {v8, v12}, LIK1;->O(LUf1;LSf1;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_9

    goto :goto_14

    :catchall_9
    move-exception v0

    goto :goto_15

    :cond_17
    :try_start_e
    monitor-exit v3

    goto :goto_16

    :goto_15
    monitor-exit v3

    throw v0

    :cond_18
    :goto_16
    iget-object v3, v0, LO20;->d:Ljava/lang/Integer;

    iput-object v11, v4, Lbg1;->f:LVf1;

    move-object v6, v2

    check-cast v6, Ljava/util/List;

    iput-object v6, v4, Lbg1;->g:Ljava/util/List;

    iput-object v0, v4, Lbg1;->h:Ljava/lang/Object;

    iput-object v10, v4, Lbg1;->i:Ljava/util/ArrayList;

    iput v9, v4, Lbg1;->l:I

    invoke-virtual {v11, v7, v3, v4}, LVf1;->b(ILjava/lang/Integer;Lbg1;)Ljava/lang/Object;

    move-result-object v3
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    if-ne v3, v5, :cond_19

    goto :goto_18

    :cond_19
    move-object v3, v11

    :goto_17
    :try_start_f
    iget-object v0, v0, LO20;->b:Ljava/util/Map;

    if-eqz v0, :cond_1b

    iget-object v0, v3, LVf1;->b:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getOpRepoPostCreateDelay()J

    move-result-wide v6

    iput-object v3, v4, Lbg1;->f:LVf1;

    move-object v0, v2

    check-cast v0, Ljava/util/List;

    iput-object v0, v4, Lbg1;->g:Ljava/util/List;

    iput-object v10, v4, Lbg1;->h:Ljava/lang/Object;

    const/4 v0, 0x3

    iput v0, v4, Lbg1;->l:I

    invoke-virtual {v3, v6, v7, v4}, LVf1;->c(JLAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    if-ne v0, v5, :cond_1b

    :goto_18
    return-object v5

    :cond_1a
    :try_start_10
    new-instance v4, Ljava/lang/Exception;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, LVf1$b;->a:LSf1;

    invoke-virtual {v0}, LSf1;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v4, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v4
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_3

    :goto_19
    sget-object v4, LfS0;->ERROR:LfS0;

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Error attempting to execute operation: "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5, v0}, LPS0;->e(LfS0;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v3, v2}, LVf1;->d(Ljava/util/List;)V

    :cond_1b
    :goto_1a
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final g()V
    .locals 8

    new-instance v0, LVf1$a;

    const/4 v4, 0x2

    const/4 v5, 0x0

    const/4 v1, 0x1

    const-wide/16 v2, 0x0

    invoke-direct/range {v0 .. v5}, LVf1$a;-><init>(ZJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iget-object v1, p0, LVf1;->j:LUq2;

    invoke-virtual {v1, v0}, LUq2;->a(Ljava/lang/Object;)V

    new-instance v2, LVf1$a;

    const/4 v6, 0x2

    const/4 v7, 0x0

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    invoke-direct/range {v2 .. v7}, LVf1$a;-><init>(ZJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iget-object v0, p0, LVf1;->i:LUq2;

    invoke-virtual {v0, v2}, LUq2;->a(Ljava/lang/Object;)V

    return-void
.end method

.method public final h(LVf1$b;)Ljava/util/ArrayList;
    .locals 8

    filled-new-array {p1}, [LVf1$b;

    move-result-object v0

    invoke-static {v0}, LUv2;->V([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    iget-object p1, p1, LVf1$b;->a:LSf1;

    invoke-virtual {p1}, LSf1;->getGroupComparisonType()LJi0;

    move-result-object v1

    sget-object v2, LJi0;->NONE:LJi0;

    if-ne v1, v2, :cond_0

    goto/16 :goto_4

    :cond_0
    invoke-virtual {p1}, LSf1;->getGroupComparisonType()LJi0;

    move-result-object v1

    sget-object v2, LJi0;->CREATE:LJi0;

    if-ne v1, v2, :cond_1

    invoke-virtual {p1}, LSf1;->getCreateComparisonKey()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, LSf1;->getModifyComparisonKey()Ljava/lang/String;

    move-result-object v1

    :goto_0
    iget-object v2, p0, LVf1;->h:Ljava/util/ArrayList;

    invoke-static {v2}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_2
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_7

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LVf1$b;

    invoke-virtual {p1}, LSf1;->getGroupComparisonType()LJi0;

    move-result-object v5

    sget-object v6, LJi0;->CREATE:LJi0;

    if-ne v5, v6, :cond_3

    iget-object v5, v4, LVf1$b;->a:LSf1;

    invoke-virtual {v5}, LSf1;->getCreateComparisonKey()Ljava/lang/String;

    move-result-object v5

    goto :goto_2

    :cond_3
    iget-object v5, v4, LVf1$b;->a:LSf1;

    invoke-virtual {v5}, LSf1;->getModifyComparisonKey()Ljava/lang/String;

    move-result-object v5

    :goto_2
    const-string v6, ""

    invoke-static {v5, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    invoke-static {v1, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4

    goto :goto_3

    :cond_4
    new-instance p1, Ljava/lang/Exception;

    const-string v0, "Both comparison keys can not be blank!"

    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    :goto_3
    iget-object v6, v4, LVf1$b;->a:LSf1;

    invoke-virtual {v6}, LSf1;->getApplyToRecordId()Ljava/lang/String;

    move-result-object v6

    iget-object v7, p0, LVf1;->c:LM81;

    invoke-virtual {v7, v6}, LM81;->a(Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_6

    goto :goto_1

    :cond_6
    invoke-static {v5, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_7
    :goto_4
    return-object v0
.end method

.method public final i(LVf1$b;ZZLjava/lang/Integer;)V
    .locals 7

    iget-object v0, p0, LVf1;->h:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LVf1;->h:Ljava/util/ArrayList;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    :cond_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LVf1$b;

    iget-object v3, v3, LVf1$b;->a:LSf1;

    invoke-virtual {v3}, LQ01;->getId()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p1, LVf1$b;->a:LSf1;

    invoke-virtual {v4}, LQ01;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "OperationRepo: internalEnqueue - operation.id: "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, LVf1$b;->a:LSf1;

    invoke-virtual {p1}, LQ01;->getId()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " already exists in the queue."

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v2}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :cond_2
    :goto_0
    :try_start_1
    iget-object v1, p1, LVf1$b;->a:LSf1;

    instance-of v3, v1, LoT0;

    if-eqz v3, :cond_9

    iget-object v3, p0, LVf1;->h:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, LVf1$b;

    iget-object v5, v5, LVf1$b;->a:LSf1;

    instance-of v6, v5, LoT0;

    if-eqz v6, :cond_3

    check-cast v5, LoT0;

    invoke-virtual {v5}, LoT0;->getOnesignalId()Ljava/lang/String;

    move-result-object v5

    move-object v6, v1

    check-cast v6, LoT0;

    invoke-virtual {v6}, LoT0;->getOnesignalId()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    goto :goto_1

    :cond_4
    move-object v4, v2

    :goto_1
    check-cast v4, LVf1$b;

    if-eqz v4, :cond_9

    iget-object p2, v4, LVf1$b;->a:LSf1;

    const-string p4, "null cannot be cast to non-null type com.onesignal.user.internal.operations.LoginUserOperation"

    invoke-static {p2, p4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, LoT0;

    move-object p4, v1

    check-cast p4, LoT0;

    invoke-virtual {p4}, LoT0;->getExistingOnesignalId()Ljava/lang/String;

    move-result-object p4

    if-eqz p4, :cond_5

    sget-object v3, Ljm0;->a:Ljm0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p4}, Ljm0;->b(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_5

    invoke-virtual {p2}, LoT0;->getExistingOnesignalId()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_5

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "OperationRepo: internalEnqueue - merging existingOnesignalId="

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " into queued LoginUserOperation for onesignalId: "

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    check-cast v1, LoT0;

    invoke-virtual {v1}, LoT0;->getOnesignalId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x2e

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    const-string v1, "existingOnesignalId"

    const/16 v3, 0xc

    invoke-static {p2, v1, p4, v2, v3}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    goto :goto_2

    :cond_5
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p4, "OperationRepo: internalEnqueue - LoginUserOperation for onesignalId: "

    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    check-cast v1, LoT0;

    invoke-virtual {v1}, LoT0;->getOnesignalId()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p4, " already exists in the queue."

    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2, v2}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    iget-object p2, p1, LVf1$b;->b:LUq2;

    if-eqz p2, :cond_6

    iget-object p4, v4, LVf1$b;->b:LUq2;

    if-nez p4, :cond_6

    iput-object p2, v4, LVf1$b;->b:LUq2;

    goto :goto_3

    :cond_6
    if-eqz p2, :cond_7

    sget-object p4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p2, p4}, LUq2;->a(Ljava/lang/Object;)V

    :cond_7
    :goto_3
    if-nez p3, :cond_8

    iget-object p2, p0, LVf1;->a:LUf1;

    iget-object p1, p1, LVf1$b;->a:LSf1;

    invoke-virtual {p1}, LQ01;->getId()Ljava/lang/String;

    move-result-object p1

    invoke-static {p2, p1}, LIK1;->o0(Lmn0;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_8
    monitor-exit v0

    return-void

    :cond_9
    if-eqz p4, :cond_a

    :try_start_2
    iget-object v1, p0, LVf1;->h:Ljava/util/ArrayList;

    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result p4

    invoke-virtual {v1, p4, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    goto :goto_4

    :cond_a
    iget-object p4, p0, LVf1;->h:Ljava/util/ArrayList;

    invoke-virtual {p4, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_4
    if-eqz p3, :cond_b

    iget-object p3, p0, LVf1;->a:LUf1;

    iget-object p1, p1, LVf1$b;->a:LSf1;

    invoke-static {p3, p1}, LIK1;->N(Lmn0;LQ01;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_b
    monitor-exit v0

    iget-object p1, p0, LVf1;->i:LUq2;

    new-instance p3, LVf1$a;

    const-wide/16 v0, 0x0

    invoke-direct {p3, p2, v0, v1}, LVf1$a;-><init>(ZJ)V

    invoke-virtual {p1, p3}, LUq2;->a(Ljava/lang/Object;)V

    return-void

    :goto_5
    monitor-exit v0

    throw p1
.end method

.method public final j(LSf1;)Z
    .locals 3

    iget-object v0, p0, LVf1;->e:LQq0;

    invoke-virtual {v0}, LQq0;->b()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    instance-of v0, p1, LoT0;

    if-eqz v0, :cond_1

    :goto_0
    return v1

    :cond_1
    iget-object v0, p0, LVf1;->b:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getUseIdentityVerification$com_onesignal_core()LND0;

    move-result-object v0

    sget-object v2, LND0;->REQUIRED:LND0;

    if-ne v0, v2, :cond_2

    invoke-virtual {p1}, LSf1;->getExternalId()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 v1, 0x1

    :cond_2
    if-eqz v1, :cond_3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "OperationRepo: suppressing anonymous op under IV-required: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {p1, v0}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_3
    return v1
.end method

.method public final k(LAF;)Ljava/lang/Object;
    .locals 10

    instance-of v0, p1, Lgg1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lgg1;

    iget v1, v0, Lgg1;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lgg1;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, Lgg1;

    invoke-direct {v0, p0, p1}, Lgg1;-><init>(LVf1;LyF;)V

    :goto_0
    iget-object p1, v0, Lgg1;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lgg1;->k:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v2, v0, Lgg1;->g:LYE1;

    iget-object v4, v0, Lgg1;->f:LVf1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, Lgg1;->h:LYE1;

    iget-object v4, v0, Lgg1;->g:LYE1;

    iget-object v5, v0, Lgg1;->f:LVf1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v2, LYE1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object p0, v0, Lgg1;->f:LVf1;

    iput-object v2, v0, Lgg1;->g:LYE1;

    iput-object v2, v0, Lgg1;->h:LYE1;

    iput v4, v0, Lgg1;->k:I

    iget-object p1, p0, LVf1;->i:LUq2;

    iget-object p1, p1, LUq2;->a:Ljr;

    invoke-virtual {p1, v0}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto :goto_3

    :cond_4
    move-object v5, p0

    move-object v4, v2

    :goto_1
    iput-object p1, v2, LYE1;->a:Ljava/lang/Object;

    iget-object p1, v5, LVf1;->b:LpD;

    invoke-virtual {p1}, LmV1;->a()LQ01;

    move-result-object p1

    check-cast p1, LoD;

    invoke-virtual {p1}, LoD;->getOpRepoExecutionInterval()J

    move-result-wide v6

    iget-object p1, v4, LYE1;->a:Ljava/lang/Object;

    check-cast p1, LVf1$a;

    iget-wide v8, p1, LVf1$a;->b:J

    sub-long/2addr v6, v8

    move-object v2, v4

    move-object v4, v5

    :goto_2
    iget-object p1, v2, LYE1;->a:Ljava/lang/Object;

    check-cast p1, LVf1$a;

    iget-boolean p1, p1, LVf1$a;->a:Z

    if-nez p1, :cond_7

    new-instance p1, Lhg1;

    const/4 v5, 0x0

    invoke-direct {p1, v2, v4, v5}, Lhg1;-><init>(LYE1;LVf1;LyF;)V

    iput-object v4, v0, Lgg1;->f:LVf1;

    iput-object v2, v0, Lgg1;->g:LYE1;

    iput-object v5, v0, Lgg1;->h:LYE1;

    iput v3, v0, Lgg1;->k:I

    invoke-static {v6, v7, p1, v0}, LC90;->m0(JLkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_3
    return-object v1

    :cond_5
    :goto_4
    if-nez p1, :cond_6

    goto :goto_5

    :cond_6
    iget-object p1, v4, LVf1;->b:LpD;

    invoke-virtual {p1}, LmV1;->a()LQ01;

    move-result-object p1

    check-cast p1, LoD;

    invoke-virtual {p1}, LoD;->getOpRepoExecutionInterval()J

    move-result-wide v6

    goto :goto_2

    :cond_7
    :goto_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final start()V
    .locals 4

    const/4 v0, 0x0

    iput-boolean v0, p0, LVf1;->k:Z

    iget-object v0, p0, LVf1;->e:LQq0;

    new-instance v1, Leg1;

    invoke-direct {v1, p0}, Leg1;-><init>(LVf1;)V

    iget-object v2, v0, LQq0;->c:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iput-object v1, v0, LQq0;->d:Leg1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    iget-object v0, p0, LVf1;->f:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LSG;

    new-instance v1, Lfg1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lfg1;-><init>(LVf1;LyF;)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v2

    throw v0
.end method
