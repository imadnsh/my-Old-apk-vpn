.class public final Ld3;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;LGe0;II)V
    .locals 0

    .line 1
    iput p5, p0, Ld3;->i:I

    iput-object p1, p0, Ld3;->j:Ljava/lang/Object;

    iput-object p2, p0, Ld3;->k:Ljava/lang/Object;

    iput-object p3, p0, Ld3;->l:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Ld3;->i:I

    iput-object p1, p0, Ld3;->j:Ljava/lang/Object;

    iput-object p2, p0, Ld3;->k:Ljava/lang/Object;

    iput-object p3, p0, Ld3;->l:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v1, p0

    iget v0, v1, Ld3;->i:I

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x1

    packed-switch v0, :pswitch_data_0

    move-object/from16 v0, p1

    check-cast v0, Lio/sentry/android/replay/i;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    const-string v4, "$this$onScreenshotRecorded"

    invoke-static {v0, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, v1, Ld3;->j:Ljava/lang/Object;

    check-cast v4, Lio/sentry/android/replay/ReplayIntegration;

    iget-object v4, v4, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v1, Ld3;->k:Ljava/lang/Object;

    check-cast v4, Landroid/graphics/Bitmap;

    iget-object v5, v1, Ld3;->l:Ljava/lang/Object;

    check-cast v5, LYE1;

    iget-object v5, v5, LYE1;->a:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    const-string v6, "bitmap"

    invoke-static {v4, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Lio/sentry/android/replay/i;->g()Ljava/io/File;

    move-result-object v6

    if-eqz v6, :cond_3

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v6

    if-eqz v6, :cond_0

    goto :goto_2

    :cond_0
    invoke-virtual {v0}, Lio/sentry/android/replay/i;->g()Ljava/io/File;

    move-result-object v6

    if-eqz v6, :cond_1

    invoke-virtual {v6}, Ljava/io/File;->mkdirs()Z

    :cond_1
    new-instance v6, Ljava/io/File;

    invoke-virtual {v0}, Lio/sentry/android/replay/i;->g()Ljava/io/File;

    move-result-object v7

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v9, ".jpg"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-direct {v6, v7, v8}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v6}, Ljava/io/File;->createNewFile()Z

    monitor-enter v4

    :try_start_0
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v7, :cond_2

    :goto_0
    monitor-exit v4

    goto :goto_2

    :cond_2
    :try_start_1
    new-instance v7, Ljava/io/FileOutputStream;

    invoke-direct {v7, v6}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    sget-object v8, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    iget-object v9, v0, Lio/sentry/android/replay/i;->a:Lio/sentry/U2;

    invoke-virtual {v9}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v9

    iget-object v9, v9, Lio/sentry/Y2;->h:Lio/sentry/X2;

    iget v9, v9, Lio/sentry/X2;->screenshotQuality:I

    invoke-virtual {v4, v8, v9, v7}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    invoke-virtual {v7}, Ljava/io/OutputStream;->flush()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    invoke-virtual {v7}, Ljava/io/FileOutputStream;->close()V

    invoke-virtual {v0, v6, v2, v3, v5}, Lio/sentry/android/replay/i;->c(Ljava/io/File;JLjava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object v2, v0

    :try_start_4
    throw v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :catchall_2
    move-exception v0

    :try_start_5
    invoke-static {v7, v2}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_1
    monitor-exit v4

    throw v0

    :cond_3
    :goto_2
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :cond_4
    const-string v0, "options"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    :pswitch_0
    move-object/from16 v0, p1

    check-cast v0, LXB;

    move-object/from16 v6, p2

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v6

    and-int/2addr v4, v6

    if-ne v4, v2, :cond_6

    move-object v2, v0

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v4

    if-nez v4, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {v2}, LfC;->R()V

    goto/16 :goto_5

    :cond_6
    :goto_3
    sget-object v2, Le11;->a:Le11;

    const-string v4, "Container"

    invoke-static {v2, v4}, LHP;->E(Lh11;Ljava/lang/Object;)Lh11;

    move-result-object v2

    new-instance v6, LM72;

    iget-object v4, v1, Ld3;->j:Ljava/lang/Object;

    move-object v7, v4

    check-cast v7, LV31;

    const-class v8, LV31;

    const-string v9, "value"

    const-string v10, "getValue()Ljava/lang/Object;"

    const/4 v11, 0x0

    invoke-direct/range {v6 .. v11}, LHt1;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    iget-object v4, v1, Ld3;->k:Ljava/lang/Object;

    check-cast v4, Lrk1;

    sget v7, LIh1;->a:F

    new-instance v7, Le3;

    const/16 v8, 0xf

    invoke-direct {v7, v8, v6, v4}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v2, v7}, Luh0;->t(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v2

    iget-object v4, v1, Ld3;->l:Ljava/lang/Object;

    check-cast v4, LwB;

    sget-object v6, LyV0;->b:LDn;

    invoke-static {v5, v6}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v6

    invoke-static {v0}, Lrh0;->y(LXB;)I

    move-result v7

    move-object v8, v0

    check-cast v8, LfC;

    invoke-virtual {v8}, LfC;->l()Lsn1;

    move-result-object v9

    invoke-static {v0, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    sget-object v10, LUB;->S8:LTB;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, LTB;->b:LQC;

    invoke-virtual {v8}, LfC;->c0()V

    iget-boolean v11, v8, LfC;->S:Z

    if-eqz v11, :cond_7

    invoke-virtual {v8, v10}, LfC;->k(Lte0;)V

    goto :goto_4

    :cond_7
    invoke-virtual {v8}, LfC;->m0()V

    :goto_4
    sget-object v10, LTB;->f:LAb;

    invoke-static {v0, v6, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v6, LTB;->e:LAb;

    invoke-static {v0, v9, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v6, LTB;->g:LAb;

    iget-boolean v9, v8, LfC;->S:Z

    if-nez v9, :cond_8

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v9, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_9

    :cond_8
    invoke-static {v7, v8, v7, v6}, LLz;->s(ILfC;ILAb;)V

    :cond_9
    sget-object v6, LTB;->d:LAb;

    invoke-static {v0, v2, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v4, v0, v2}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v8, v5}, LfC;->p(Z)V

    :goto_5
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1
    move-object/from16 v10, p1

    check-cast v10, LXB;

    move-object/from16 v0, p2

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    and-int/2addr v0, v4

    if-ne v0, v2, :cond_b

    move-object v0, v10

    check-cast v0, LfC;

    invoke-virtual {v0}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual {v0}, LfC;->R()V

    goto/16 :goto_a

    :cond_b
    :goto_6
    sget-object v0, LLh;->f:LHh;

    iget-object v2, v1, Ld3;->j:Ljava/lang/Object;

    check-cast v2, LwB;

    iget-object v6, v1, Ld3;->k:Ljava/lang/Object;

    check-cast v6, Lkotlin/jvm/functions/Function2;

    iget-object v7, v1, Ld3;->l:Ljava/lang/Object;

    check-cast v7, LwB;

    sget-object v8, Le11;->a:Le11;

    sget-object v9, LyV0;->n:LBn;

    const/4 v11, 0x6

    invoke-static {v0, v9, v10, v11}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v0

    invoke-static {v10}, Lrh0;->y(LXB;)I

    move-result v9

    move-object v12, v10

    check-cast v12, LfC;

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v13

    invoke-static {v10, v8}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v14

    sget-object v15, LUB;->S8:LTB;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, LTB;->b:LQC;

    invoke-virtual {v12}, LfC;->c0()V

    move/from16 p1, v11

    iget-boolean v11, v12, LfC;->S:Z

    if-eqz v11, :cond_c

    invoke-virtual {v12, v15}, LfC;->k(Lte0;)V

    goto :goto_7

    :cond_c
    invoke-virtual {v12}, LfC;->m0()V

    :goto_7
    sget-object v11, LTB;->f:LAb;

    invoke-static {v10, v0, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->e:LAb;

    invoke-static {v10, v13, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v13, LTB;->g:LAb;

    iget-boolean v4, v12, LfC;->S:Z

    if-nez v4, :cond_d

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_e

    :cond_d
    invoke-static {v9, v12, v9, v13}, LLz;->s(ILfC;ILAb;)V

    :cond_e
    sget-object v4, LTB;->d:LAb;

    invoke-static {v10, v14, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v5, LdA;->a:LdA;

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-virtual {v5, v8, v9, v3}, LdA;->b(Lh11;FZ)Lh11;

    move-result-object v9

    sget-object v14, LyV0;->b:LDn;

    invoke-static {v3, v14}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v1

    invoke-static {v10}, Lrh0;->y(LXB;)I

    move-result v3

    move-object/from16 p2, v6

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v6

    invoke-static {v10, v9}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v9

    invoke-virtual {v12}, LfC;->c0()V

    move-object/from16 v17, v7

    iget-boolean v7, v12, LfC;->S:Z

    if-eqz v7, :cond_f

    invoke-virtual {v12, v15}, LfC;->k(Lte0;)V

    goto :goto_8

    :cond_f
    invoke-virtual {v12}, LfC;->m0()V

    :goto_8
    invoke-static {v10, v1, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v10, v6, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-boolean v1, v12, LfC;->S:Z

    if-nez v1, :cond_10

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v1, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    :cond_10
    invoke-static {v3, v12, v3, v13}, LLz;->s(ILfC;ILAb;)V

    :cond_11
    invoke-static {v10, v9, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v2, v5, v10, v1}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v1, 0x1

    invoke-virtual {v12, v1}, LfC;->p(Z)V

    sget-object v1, LyV0;->p:LBn;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, LVk0;

    invoke-direct {v2, v1}, LVk0;-><init>(LBn;)V

    invoke-interface {v8, v2}, Lh11;->then(Lh11;)Lh11;

    sget-object v1, LaL;->a:Ltk1;

    invoke-static {v2, v1}, LH02;->G(Lh11;Lrk1;)Lh11;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v2, v14}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v2

    invoke-static {v10}, Lrh0;->y(LXB;)I

    move-result v3

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v5

    invoke-static {v10, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    invoke-virtual {v12}, LfC;->c0()V

    iget-boolean v6, v12, LfC;->S:Z

    if-eqz v6, :cond_12

    invoke-virtual {v12, v15}, LfC;->k(Lte0;)V

    goto :goto_9

    :cond_12
    invoke-virtual {v12}, LfC;->m0()V

    :goto_9
    invoke-static {v10, v2, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v10, v5, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-boolean v0, v12, LfC;->S:Z

    if-nez v0, :cond_13

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_14

    :cond_13
    invoke-static {v3, v12, v3, v13}, LLz;->s(ILfC;ILAb;)V

    :cond_14
    invoke-static {v10, v1, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget v0, LDT;->a:I

    const/16 v0, 0x1a

    invoke-static {v10, v0}, LMz;->c(LXB;I)J

    move-result-wide v6

    const/16 v0, 0xa

    invoke-static {v10, v0}, Lsh2;->a(LXB;I)LF92;

    move-result-object v8

    new-instance v0, LX6;

    move-object/from16 v1, p2

    move-object/from16 v2, v17

    const/4 v3, 0x3

    invoke-direct {v0, v1, v2, v3}, LX6;-><init>(Lkotlin/jvm/functions/Function2;LwB;I)V

    const v1, 0x264973ca

    invoke-static {v1, v0, v10}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v9

    const/16 v11, 0x180

    invoke-static/range {v6 .. v11}, Lrh0;->e(JLF92;Lkotlin/jvm/functions/Function2;LXB;I)V

    const/4 v1, 0x1

    invoke-virtual {v12, v1}, LfC;->p(Z)V

    invoke-virtual {v12, v1}, LfC;->p(Z)V

    :goto_a
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_2
    move-object/from16 v0, p1

    check-cast v0, LXB;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-object/from16 v1, p0

    iget-object v2, v1, Ld3;->j:Ljava/lang/Object;

    check-cast v2, LJj1;

    iget-object v3, v1, Ld3;->k:Ljava/lang/Object;

    check-cast v3, Lob;

    iget-object v4, v1, Ld3;->l:Ljava/lang/Object;

    check-cast v4, Lkotlin/jvm/functions/Function2;

    const/16 v16, 0x1

    invoke-static/range {v16 .. v16}, LCg2;->r0(I)I

    move-result v5

    invoke-static {v2, v3, v4, v0, v5}, LTC;->a(LJj1;Lob;Lkotlin/jvm/functions/Function2;LXB;I)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_3
    move-object/from16 v0, p1

    check-cast v0, LXB;

    move-object/from16 v3, p2

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    and-int/lit8 v4, v3, 0x3

    if-eq v4, v2, :cond_15

    const/4 v2, 0x1

    :goto_b
    const/16 v16, 0x1

    goto :goto_c

    :cond_15
    const/4 v2, 0x0

    goto :goto_b

    :goto_c
    and-int/lit8 v3, v3, 0x1

    check-cast v0, LfC;

    invoke-virtual {v0, v3, v2}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_16

    iget-object v2, v1, Ld3;->j:Ljava/lang/Object;

    check-cast v2, Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object v3, v1, Ld3;->k:Ljava/lang/Object;

    check-cast v3, Lob;

    iget-object v4, v1, Ld3;->l:Ljava/lang/Object;

    check-cast v4, Lkotlin/jvm/functions/Function2;

    const/4 v5, 0x0

    invoke-static {v2, v3, v4, v0, v5}, LTC;->a(LJj1;Lob;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto :goto_d

    :cond_16
    invoke-virtual {v0}, LfC;->R()V

    :goto_d
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_4
    move-object/from16 v0, p1

    check-cast v0, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    iget-object v2, v1, Ld3;->j:Ljava/lang/Object;

    check-cast v2, LXN0;

    iget-object v3, v1, Ld3;->k:Ljava/lang/Object;

    check-cast v3, Lkotlin/jvm/functions/Function1;

    iget-object v4, v1, Ld3;->l:Ljava/lang/Object;

    check-cast v4, Lte0;

    const/16 v16, 0x1

    invoke-static/range {v16 .. v16}, LCg2;->r0(I)I

    move-result v5

    invoke-static {v2, v3, v4, v0, v5}, LyB2;->h(LXN0;Lkotlin/jvm/functions/Function1;Lte0;LXB;I)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
