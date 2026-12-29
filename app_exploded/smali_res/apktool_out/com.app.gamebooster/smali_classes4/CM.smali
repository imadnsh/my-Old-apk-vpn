.class public final synthetic LCM;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LfB0;
.implements Landroidx/media3/common/util/ListenerSet$Event;
.implements LPj2;
.implements Lt42;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p2, p0, LCM;->b:Ljava/lang/Object;

    iput-object p3, p0, LCM;->c:Ljava/lang/Object;

    iput p1, p0, LCM;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/media3/common/Player$PositionInfo;Landroidx/media3/common/Player$PositionInfo;I)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p3, p0, LCM;->a:I

    iput-object p1, p0, LCM;->b:Ljava/lang/Object;

    iput-object p2, p0, LCM;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LCM;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/reflect/Method;

    iget-object v1, p0, LCM;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Class;

    iget v2, p0, LCM;->a:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v1, v2}, [Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public c(LF00;I)V
    .locals 23

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v0, p2

    iget-object v3, v1, LCM;->b:Ljava/lang/Object;

    move-object v4, v3

    check-cast v4, LEM;

    iget-object v3, v1, LCM;->c:Ljava/lang/Object;

    check-cast v3, LFM;

    iget v5, v1, LCM;->a:I

    iget-object v14, v4, LEM;->c:Lvs1;

    if-eqz v2, :cond_10

    move-object v6, v14

    check-cast v6, LDm;

    iget-object v7, v6, LDm;->a:LIr0;

    const-string v8, "image_format"

    invoke-virtual {v2}, LF00;->H()V

    iget-object v9, v2, LF00;->b:Ler0;

    iget-object v9, v9, Ler0;->a:Ljava/lang/String;

    invoke-virtual {v6, v9, v8}, LDm;->h(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v8, v7, LIr0;->b:Landroid/net/Uri;

    const/4 v15, 0x0

    if-eqz v8, :cond_0

    invoke-virtual {v8}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v8

    goto :goto_0

    :cond_0
    move-object v8, v15

    :goto_0
    iput-object v8, v2, LF00;->k:Ljava/lang/String;

    iget-object v8, v7, LIr0;->q:LBV;

    if-nez v8, :cond_1

    iget-object v8, v3, LFM;->e:LBV;

    :cond_1
    const/16 v9, 0x10

    invoke-static {v0, v9}, Ljm;->l(II)Z

    move-result v9

    sget-object v10, LBV;->a:LBV;

    if-eq v8, v10, :cond_2

    sget-object v10, LBV;->b:LBV;

    if-ne v8, v10, :cond_4

    if-nez v9, :cond_4

    :cond_2
    iget-boolean v3, v3, LFM;->f:Z

    if-nez v3, :cond_3

    iget-object v3, v7, LIr0;->b:Landroid/net/Uri;

    invoke-static {v3}, LCk2;->c(Landroid/net/Uri;)Z

    move-result v3

    if-nez v3, :cond_4

    :cond_3
    iget-object v3, v7, LIr0;->i:LLJ1;

    const-string v8, "getRotationOptions(...)"

    invoke-static {v3, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v7, v7, LIr0;->h:LFH1;

    invoke-static {v3, v7, v2, v5}, Lpe0;->v(LLJ1;LFH1;LF00;I)I

    move-result v3

    iput v3, v2, LF00;->g:I

    :cond_4
    iget-object v3, v6, LDm;->l:Lzr0;

    iget-object v3, v3, Lzr0;->u:Lne0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v3, v4, LEM;->i:I

    const-string v5, "x"

    const-string v7, "unknown"

    iget-object v8, v4, LEM;->f:Lar0;

    const-string v9, "DecodeProducer"

    iget-object v10, v4, LEM;->e:Lys1;

    invoke-virtual {v2}, LF00;->H()V

    iget-object v11, v2, LF00;->b:Ler0;

    sget-object v12, LDO;->a:Ler0;

    if-eq v11, v12, :cond_5

    invoke-static {v0}, Ljm;->b(I)Z

    move-result v11

    if-eqz v11, :cond_5

    goto/16 :goto_10

    :cond_5
    iget-boolean v11, v4, LEM;->g:Z

    if-nez v11, :cond_10

    invoke-static {v2}, LF00;->G(LF00;)Z

    move-result v11

    if-nez v11, :cond_6

    goto/16 :goto_10

    :cond_6
    invoke-virtual {v2}, LF00;->H()V

    iget-object v11, v2, LF00;->b:Ler0;

    sget-object v12, LDO;->c:Ler0;

    invoke-static {v11, v12}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_7

    invoke-virtual {v2}, LF00;->H()V

    iget v11, v2, LF00;->e:I

    int-to-long v12, v11

    invoke-virtual {v2}, LF00;->H()V

    iget v11, v2, LF00;->f:I

    move-wide/from16 v17, v12

    int-to-long v11, v11

    iget-object v13, v8, Lar0;->a:Landroid/graphics/Bitmap$Config;

    invoke-static {v13}, LNo;->b(Landroid/graphics/Bitmap$Config;)I

    move-result v13

    mul-long v11, v11, v17

    move-wide/from16 v17, v11

    int-to-long v11, v13

    mul-long v11, v11, v17

    const-wide/32 v17, 0x6400000

    cmp-long v11, v11, v17

    if-lez v11, :cond_7

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {v2}, LF00;->H()V

    iget v3, v2, LF00;->e:I

    invoke-virtual {v2}, LF00;->H()V

    iget v2, v2, LF00;->f:I

    iget-object v5, v8, Lar0;->a:Landroid/graphics/Bitmap$Config;

    const-string v6, "Image is too big to attempt decoding: w = "

    const-string v7, ", h = "

    const-string v8, ", pixel config = "

    invoke-static {v3, v6, v2, v7, v8}, LGD0;->o(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ", max bitmap size = 104857600"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-interface {v10, v14, v9, v0, v15}, Lys1;->h(Lvs1;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V

    const/4 v2, 0x1

    invoke-virtual {v4, v2}, LEM;->p(Z)V

    iget-object v2, v4, LKQ;->b:Ljm;

    invoke-virtual {v2, v0}, Ljm;->e(Ljava/lang/Throwable;)V

    return-void

    :cond_7
    invoke-virtual {v2}, LF00;->H()V

    iget-object v8, v2, LF00;->b:Ler0;

    const-string v11, "getImageFormat(...)"

    invoke-static {v8, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v8, v8, Ler0;->a:Ljava/lang/String;

    invoke-virtual {v2}, LF00;->H()V

    iget v11, v2, LF00;->e:I

    invoke-virtual {v2}, LF00;->H()V

    iget v12, v2, LF00;->f:I

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    iget v12, v2, LF00;->g:I

    invoke-static {v12}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v13

    invoke-static {v0}, Ljm;->a(I)Z

    move-result v12

    if-eqz v12, :cond_8

    const/16 v15, 0x8

    invoke-static {v0, v15}, Ljm;->l(II)Z

    move-result v15

    if-nez v15, :cond_8

    const/4 v15, 0x1

    goto :goto_1

    :cond_8
    const/4 v15, 0x0

    :goto_1
    const/4 v1, 0x4

    invoke-static {v0, v1}, Ljm;->l(II)Z

    move-result v1

    iget-object v6, v6, LDm;->a:LIr0;

    iget-object v6, v6, LIr0;->h:LFH1;

    if-eqz v6, :cond_9

    iget v7, v6, LFH1;->a:I

    iget v6, v6, LFH1;->b:I

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    :cond_9
    :try_start_0
    iget-object v5, v4, LEM;->h:LgB0;

    monitor-enter v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move v6, v1

    :try_start_1
    iget-wide v0, v5, LgB0;->i:J

    move-wide/from16 v17, v0

    iget-wide v0, v5, LgB0;->h:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    sub-long v17, v17, v0

    :try_start_2
    monitor-exit v5

    move-object v0, v14

    check-cast v0, LDm;

    iget-object v0, v0, LDm;->a:LIr0;

    iget-object v0, v0, LIr0;->b:Landroid/net/Uri;

    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v0, "toString(...)"

    invoke-static {v1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez v15, :cond_b

    if-eqz v6, :cond_a

    goto :goto_2

    :cond_a
    invoke-virtual {v4, v2}, LEM;->n(LF00;)I

    move-result v0

    goto :goto_3

    :catchall_0
    move-exception v0

    goto/16 :goto_f

    :cond_b
    :goto_2
    invoke-virtual {v2}, LF00;->p()I

    move-result v0

    :goto_3
    if-nez v15, :cond_d

    if-eqz v6, :cond_c

    goto :goto_4

    :cond_c
    invoke-virtual {v4}, LEM;->o()Lts0;

    move-result-object v5

    goto :goto_5

    :cond_d
    :goto_4
    sget-object v5, Lts0;->d:Lts0;

    :goto_5
    invoke-interface {v10, v14, v9}, Lys1;->k(Lvs1;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V
    :try_end_3
    .catch Lcom/facebook/imagepipeline/decoder/DecodeException; {:try_start_3 .. :try_end_3} :catch_5
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_4
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    iget-object v6, v4, LEM;->j:LFM;

    iget-object v6, v6, LFM;->c:Lcr0;
    :try_end_4
    .catch Lcom/facebook/imagepipeline/decoder/DecodeException; {:try_start_4 .. :try_end_4} :catch_5
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :try_start_5
    iget-object v15, v4, LEM;->f:Lar0;
    :try_end_5
    .catch Lcom/facebook/imagepipeline/decoder/DecodeException; {:try_start_5 .. :try_end_5} :catch_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :try_start_6
    invoke-interface {v6, v2, v0, v5, v15}, Lcr0;->d(LF00;ILMv1;Lar0;)LVy;

    move-result-object v1
    :try_end_6
    .catch Lcom/facebook/imagepipeline/decoder/DecodeException; {:try_start_6 .. :try_end_6} :catch_5
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :try_start_7
    iget v0, v2, LF00;->g:I
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    const/4 v6, 0x1

    if-eq v0, v6, :cond_e

    or-int/lit8 v0, p2, 0x10

    move-object v6, v5

    move-object v5, v1

    move-object v1, v10

    move-object v10, v8

    move-object v8, v6

    :goto_6
    move-object v15, v9

    move v9, v12

    move-object v12, v7

    move-wide/from16 v6, v17

    goto :goto_7

    :cond_e
    move-object v0, v5

    move-object v5, v1

    move-object v1, v10

    move-object v10, v8

    move-object v8, v0

    move/from16 v0, p2

    goto :goto_6

    :goto_7
    :try_start_8
    invoke-virtual/range {v4 .. v13}, LEM;->m(LVy;JLMv1;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lss0;

    move-result-object v6

    invoke-interface {v1, v14, v15, v6}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    invoke-virtual {v4, v2, v5, v3}, LEM;->q(LF00;LVy;I)V

    iget-object v1, v4, LEM;->j:LFM;

    iget-object v1, v1, LFM;->i:LT41;

    iget-object v1, v1, LT41;->b:Ljava/lang/Object;

    move-object/from16 v18, v1

    check-cast v18, LO5;

    if-nez v5, :cond_f

    const/4 v15, 0x0

    goto :goto_8

    :cond_f
    sget-object v17, LAN;->e:LX81;

    invoke-virtual/range {v18 .. v18}, LO5;->h()V

    new-instance v15, LAN;

    const/16 v20, 0x1

    move-object/from16 v16, v5

    const/16 v19, 0x0

    invoke-direct/range {v15 .. v20}, LAN;-><init>(Ljava/lang/Object;LYH1;LXy;Ljava/lang/Throwable;Z)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    :goto_8
    :try_start_9
    invoke-static {v0}, Ljm;->a(I)Z

    move-result v1

    invoke-virtual {v4, v1}, LEM;->p(Z)V

    iget-object v1, v4, LKQ;->b:Ljm;

    invoke-virtual {v1, v0, v15}, Ljm;->g(ILjava/lang/Object;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    :try_start_a
    invoke-static {v15}, LAN;->h(LAN;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    invoke-virtual {v2}, LF00;->close()V

    return-void

    :catchall_1
    move-exception v0

    :try_start_b
    invoke-static {v15}, LAN;->h(LAN;)V

    throw v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    :catch_0
    move-exception v0

    move-object v6, v5

    move-object v5, v1

    move-object v1, v10

    move-object v10, v8

    move-object v8, v6

    move-object v15, v9

    move v9, v12

    const/16 v16, 0x1

    move-object v12, v7

    move-wide/from16 v6, v17

    move-object v3, v1

    move-object/from16 v18, v4

    move-wide/from16 v21, v6

    goto/16 :goto_e

    :catch_1
    move-exception v0

    move-object v1, v10

    move-object v3, v1

    :goto_9
    move-object v15, v9

    goto :goto_d

    :catch_2
    move-exception v0

    move-object v3, v10

    goto :goto_9

    :catch_3
    move-exception v0

    move-object v15, v9

    move-object v3, v10

    goto :goto_d

    :goto_a
    move-object/from16 v18, v4

    :goto_b
    move-wide/from16 v21, v6

    :goto_c
    move-object/from16 v5, v19

    goto :goto_e

    :catch_4
    move-exception v0

    move-object v15, v9

    move-object v3, v10

    :goto_d
    move v9, v12

    const/16 v16, 0x1

    const/16 v19, 0x0

    move-object v12, v7

    move-object v10, v8

    move-wide/from16 v6, v17

    move-object v8, v5

    goto :goto_a

    :catch_5
    move-exception v0

    move-object v15, v9

    move-object v3, v10

    move v9, v12

    const/16 v16, 0x1

    const/16 v19, 0x0

    move-object v12, v7

    move-object v10, v8

    move-wide/from16 v6, v17

    move-object v8, v5

    :try_start_c
    iget-object v5, v0, Lcom/facebook/imagepipeline/decoder/DecodeException;->a:LF00;

    move-object/from16 v17, v0

    iget-object v0, v4, LEM;->d:Ljava/lang/String;

    const-string v2, "%s, {uri: %s, firstEncodedBytes: %s, length: %d}"
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_8
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    move-object/from16 v18, v4

    :try_start_d
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    move-object/from16 v20, v5

    invoke-virtual/range {v20 .. v20}, LF00;->h()Ljava/lang/String;

    move-result-object v5

    invoke-virtual/range {v20 .. v20}, LF00;->p()I

    move-result v20
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_7
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    move-wide/from16 v21, v6

    :try_start_e
    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    filled-new-array {v4, v1, v5, v6}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v0, v2, v1}, Lv50;->u(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    throw v17
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_6
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    :catch_6
    move-exception v0

    goto :goto_c

    :catch_7
    move-exception v0

    goto :goto_b

    :catch_8
    move-exception v0

    goto :goto_a

    :goto_e
    :try_start_f
    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    move/from16 v2, v16

    move-object/from16 v4, v18

    move-wide/from16 v6, v21

    invoke-virtual/range {v4 .. v13}, LEM;->m(LVy;JLMv1;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lss0;

    move-result-object v1

    invoke-interface {v3, v14, v15, v0, v1}, Lys1;->h(Lvs1;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V

    invoke-virtual {v4, v2}, LEM;->p(Z)V

    iget-object v1, v4, LKQ;->b:Ljm;

    invoke-virtual {v1, v0}, Ljm;->e(Ljava/lang/Throwable;)V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    invoke-virtual/range {p1 .. p1}, LF00;->close()V

    return-void

    :catchall_2
    move-exception v0

    :try_start_10
    monitor-exit v5
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_2

    :try_start_11
    throw v0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_0

    :goto_f
    invoke-virtual/range {p1 .. p1}, LF00;->close()V

    throw v0

    :cond_10
    :goto_10
    return-void
.end method

.method public execute()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, LCM;->b:Ljava/lang/Object;

    check-cast v0, Lzk2;

    iget-object v1, p0, LCM;->c:Ljava/lang/Object;

    check-cast v1, LXk;

    iget-object v0, v0, Lzk2;->d:LbB0;

    iget v2, p0, LCM;->a:I

    add-int/lit8 v2, v2, 0x1

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v2, v3}, LbB0;->a(LXk;IZ)V

    const/4 v0, 0x0

    return-object v0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 3

    iget-object v0, p0, LCM;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/Player$PositionInfo;

    iget-object v1, p0, LCM;->c:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/Player$PositionInfo;

    check-cast p1, Landroidx/media3/common/Player$Listener;

    iget v2, p0, LCM;->a:I

    invoke-static {v2, v0, v1, p1}, Landroidx/media3/common/SimpleBasePlayer;->H(ILandroidx/media3/common/Player$PositionInfo;Landroidx/media3/common/Player$PositionInfo;Landroidx/media3/common/Player$Listener;)V

    return-void
.end method
