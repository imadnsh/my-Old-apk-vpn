.class public final LDH1;
.super LKQ;
.source "SourceFile"


# instance fields
.field public final c:Z

.field public final d:LPr0;

.field public final e:Lvs1;

.field public f:Z

.field public final g:LgB0;

.field public final synthetic h:LEH1;


# direct methods
.method public constructor <init>(LEH1;Ljm;Lvs1;ZLPr0;)V
    .locals 1

    iput-object p1, p0, LDH1;->h:LEH1;

    invoke-direct {p0, p2}, LKQ;-><init>(Ljm;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, LDH1;->f:Z

    iput-object p3, p0, LDH1;->e:Lvs1;

    check-cast p3, LDm;

    iget-object v0, p3, LDm;->a:LIr0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-boolean p4, p0, LDH1;->c:Z

    iput-object p5, p0, LDH1;->d:LPr0;

    new-instance p4, LQ71;

    invoke-direct {p4, p0}, LQ71;-><init>(Ljava/lang/Object;)V

    new-instance p5, LgB0;

    iget-object p1, p1, LEH1;->a:Ljava/util/concurrent/Executor;

    invoke-direct {p5, p1, p4}, LgB0;-><init>(Ljava/util/concurrent/Executor;LfB0;)V

    iput-object p5, p0, LDH1;->g:LgB0;

    new-instance p1, LCl0;

    const/4 p4, 0x3

    const/4 p5, 0x0

    invoke-direct {p1, p0, p5, p2, p4}, LCl0;-><init>(Ljava/lang/Object;ZLjava/lang/Object;I)V

    invoke-virtual {p3, p1}, LDm;->a(LEm;)V

    return-void
.end method


# virtual methods
.method public final h(ILjava/lang/Object;)V
    .locals 17

    move-object/from16 v0, p0

    move/from16 v1, p1

    move-object/from16 v2, p2

    check-cast v2, LF00;

    iget-boolean v3, v0, LDH1;->f:Z

    if-eqz v3, :cond_0

    goto/16 :goto_a

    :cond_0
    invoke-static {v1}, Ljm;->a(I)Z

    move-result v3

    const/4 v4, 0x1

    iget-object v5, v0, LKQ;->b:Ljm;

    if-nez v2, :cond_1

    if-eqz v3, :cond_13

    const/4 v1, 0x0

    invoke-virtual {v5, v4, v1}, Ljm;->g(ILjava/lang/Object;)V

    return-void

    :cond_1
    invoke-virtual {v2}, LF00;->H()V

    iget-object v6, v2, LF00;->b:Ler0;

    iget-object v7, v0, LDH1;->e:Lvs1;

    check-cast v7, LDm;

    iget-object v8, v7, LDm;->a:LIr0;

    iget-object v9, v7, LDm;->a:LIr0;

    iget-object v10, v0, LDH1;->d:LPr0;

    iget-boolean v11, v0, LDH1;->c:Z

    invoke-interface {v10, v6, v11}, LPr0;->createImageTranscoder(Ler0;Z)LOr0;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, LF00;->H()V

    iget-object v11, v2, LF00;->b:Ler0;

    sget-object v12, Ler0;->c:Ler0;

    const/4 v13, -0x2

    const/4 v14, 0x3

    const/4 v15, 0x0

    if-ne v11, v12, :cond_2

    move v12, v14

    goto :goto_5

    :cond_2
    invoke-virtual {v2}, LF00;->H()V

    iget-object v11, v2, LF00;->b:Ler0;

    invoke-interface {v10, v11}, LOr0;->d(Ler0;)Z

    move-result v11

    if-nez v11, :cond_4

    :cond_3
    const/4 v12, 0x2

    goto :goto_5

    :cond_4
    iget-object v11, v8, LIr0;->i:LLJ1;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v11, v2}, LrB0;->b(LLJ1;LF00;)I

    move-result v16

    if-nez v16, :cond_7

    iget v11, v11, LLJ1;->a:I

    if-eq v11, v13, :cond_5

    sget-object v11, LrB0;->a:Los0;

    invoke-virtual {v2}, LF00;->H()V

    iget v12, v2, LF00;->d:I

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-virtual {v11, v12}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    move-result v11

    goto :goto_0

    :cond_5
    iput v15, v2, LF00;->d:I

    move v11, v15

    :goto_0
    if-eqz v11, :cond_6

    goto :goto_1

    :cond_6
    move v11, v15

    goto :goto_2

    :cond_7
    :goto_1
    move v11, v4

    :goto_2
    if-nez v11, :cond_9

    iget-object v11, v8, LIr0;->i:LLJ1;

    iget-object v8, v8, LIr0;->h:LFH1;

    invoke-interface {v10, v2, v11, v8}, LOr0;->b(LF00;LLJ1;LFH1;)Z

    move-result v8

    if-eqz v8, :cond_8

    goto :goto_3

    :cond_8
    move v8, v15

    goto :goto_4

    :cond_9
    :goto_3
    move v8, v4

    :goto_4
    if-eqz v8, :cond_3

    move v12, v4

    :goto_5
    if-nez v3, :cond_a

    if-ne v12, v14, :cond_a

    goto/16 :goto_a

    :cond_a
    if-eq v12, v4, :cond_11

    sget-object v3, LDO;->a:Ler0;

    const/4 v7, -0x1

    if-eq v6, v3, :cond_f

    sget-object v3, LDO;->k:Ler0;

    if-ne v6, v3, :cond_b

    goto :goto_8

    :cond_b
    iget-object v3, v9, LIr0;->i:LLJ1;

    iget v3, v3, LLJ1;->a:I

    if-ne v3, v7, :cond_c

    move v6, v4

    goto :goto_6

    :cond_c
    move v6, v15

    :goto_6
    if-nez v6, :cond_10

    if-eq v3, v13, :cond_d

    goto :goto_7

    :cond_d
    move v4, v15

    :goto_7
    if-eqz v4, :cond_10

    if-eq v3, v7, :cond_e

    invoke-static {v2}, LF00;->c(LF00;)LF00;

    move-result-object v2

    if-eqz v2, :cond_10

    iput v3, v2, LF00;->c:I

    goto :goto_9

    :cond_e
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Rotation is set to use EXIF"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_f
    :goto_8
    iget-object v3, v9, LIr0;->i:LLJ1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, LF00;->H()V

    iget v3, v2, LF00;->c:I

    if-eqz v3, :cond_10

    invoke-virtual {v2}, LF00;->H()V

    iget v3, v2, LF00;->c:I

    if-eq v3, v7, :cond_10

    invoke-static {v2}, LF00;->c(LF00;)LF00;

    move-result-object v2

    if-eqz v2, :cond_10

    iput v15, v2, LF00;->c:I

    :cond_10
    :goto_9
    invoke-virtual {v5, v1, v2}, Ljm;->g(ILjava/lang/Object;)V

    return-void

    :cond_11
    iget-object v4, v0, LDH1;->g:LgB0;

    invoke-virtual {v4, v2, v1}, LgB0;->e(LF00;I)Z

    move-result v1

    if-nez v1, :cond_12

    goto :goto_a

    :cond_12
    if-nez v3, :cond_14

    invoke-virtual {v7}, LDm;->f()Z

    move-result v1

    if-eqz v1, :cond_13

    goto :goto_b

    :cond_13
    :goto_a
    return-void

    :cond_14
    :goto_b
    invoke-virtual {v4}, LgB0;->c()V

    return-void
.end method

.method public final m(LF00;LFH1;Ly80;Ljava/lang/String;)Lss0;
    .locals 5

    const-string v0, "x"

    iget-object v1, p0, LDH1;->e:Lvs1;

    move-object v2, v1

    check-cast v2, LDm;

    iget-object v2, v2, LDm;->c:Lys1;

    const-string v3, "ResizeAndRotateProducer"

    invoke-interface {v2, v1, v3}, Lys1;->j(Lvs1;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, LF00;->H()V

    iget v2, p1, LF00;->e:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, LF00;->H()V

    iget v2, p1, LF00;->f:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    if-eqz p2, :cond_1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget v3, p2, LFH1;->a:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p2, p2, LFH1;->b:I

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    :cond_1
    const-string p2, "Unspecified"

    :goto_0
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v2, "Image format"

    invoke-virtual {p1}, LF00;->H()V

    iget-object p1, p1, LF00;->b:Ler0;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "Original size"

    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "Requested size"

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "queueTime"

    iget-object p2, p0, LDH1;->g:LgB0;

    monitor-enter p2

    :try_start_0
    iget-wide v1, p2, LgB0;->i:J

    iget-wide v3, p2, LgB0;->h:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sub-long/2addr v1, v3

    monitor-exit p2

    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "Transcoder id"

    invoke-virtual {v0, p1, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "Transcoding result"

    invoke-static {p3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p1, Lss0;

    invoke-direct {p1, v0}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    return-object p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
