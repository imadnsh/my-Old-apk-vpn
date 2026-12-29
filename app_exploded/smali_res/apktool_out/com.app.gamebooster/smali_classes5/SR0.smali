.class public final LSR0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lln0;

.field public final b:Ljn0;

.field public final c:Lfn0;

.field public final d:Lkn0;


# direct methods
.method public constructor <init>(Lln0;Ljn0;Lfn0;Lkn0;)V
    .locals 1

    const-string v0, "platformProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "remote"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fileStore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "logger"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSR0;->a:Lln0;

    iput-object p2, p0, LSR0;->b:Ljn0;

    iput-object p3, p0, LSR0;->c:Lfn0;

    iput-object p4, p0, LSR0;->d:Lkn0;

    return-void
.end method


# virtual methods
.method public final a(LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p1, LNR0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LNR0;

    iget v1, v0, LNR0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LNR0;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LNR0;

    invoke-direct {v0, p0, p1}, LNR0;-><init>(LSR0;LyF;)V

    :goto_0
    iget-object p1, v0, LNR0;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LNR0;->i:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v5, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, LNR0;->f:LSR0;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    iget-object v2, v0, LNR0;->f:LSR0;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v0, LNR0;->f:LSR0;

    iput v5, v0, LNR0;->i:I

    invoke-virtual {p0, v0}, LSR0;->c(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    goto :goto_3

    :cond_5
    move-object v2, p0

    :goto_1
    iget-object p1, v2, LSR0;->a:Lln0;

    check-cast p1, LKS0;

    iget-wide v5, p1, LKS0;->v:J

    iput-object v2, v0, LNR0;->f:LSR0;

    iput v4, v0, LNR0;->i:I

    invoke-static {v5, v6, v0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    goto :goto_3

    :cond_6
    :goto_2
    const/4 p1, 0x0

    iput-object p1, v0, LNR0;->f:LSR0;

    iput v3, v0, LNR0;->i:I

    invoke-virtual {v2, v0}, LSR0;->c(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    :goto_3
    return-object v1

    :cond_7
    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final b(LAF;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p1, LOR0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LOR0;

    iget v1, v0, LOR0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LOR0;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LOR0;

    invoke-direct {v0, p0, p1}, LOR0;-><init>(LSR0;LyF;)V

    :goto_0
    iget-object p1, v0, LOR0;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LOR0;->i:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object v0, v0, LOR0;->f:LSR0;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_3

    :catch_1
    move-exception p1

    goto :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LSR0;->a:Lln0;

    check-cast p1, LKS0;

    iget-wide v5, p1, LKS0;->v:J

    :try_start_1
    iget-object p1, p0, LSR0;->c:Lfn0;

    iput-object p0, v0, LOR0;->f:LSR0;

    iput v4, v0, LOR0;->i:I

    check-cast p1, Ld70;

    sget-object v2, LJU;->a:LAP;

    sget-object v2, LIO;->b:LIO;

    new-instance v4, Lf70;

    const/4 v7, 0x0

    invoke-direct {v4, p1, v5, v6, v7}, Lf70;-><init>(Ld70;JLyF;)V

    invoke-static {v2, v4, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    :goto_1
    :try_start_2
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    if-lez p1, :cond_4

    iget-object v0, v0, LSR0;->d:Lkn0;

    const-string v1, "LogCrashUploader: purged "

    const-string v2, " unrecognized/legacy crash file(s)"

    invoke-static {p1, v1, v2}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    check-cast v0, LU9;

    invoke-virtual {v0, p1}, LU9;->c(Ljava/lang/String;)V

    return-object v3

    :cond_4
    iget-object p1, v0, LSR0;->d:Lkn0;

    const-string v0, "LogCrashUploader: no unrecognized/legacy crash files to purge"

    check-cast p1, LU9;

    invoke-virtual {p1, v0}, LU9;->a(Ljava/lang/String;)V

    return-object v3

    :goto_2
    move-object v0, p0

    goto :goto_3

    :catch_2
    move-exception p1

    goto :goto_2

    :goto_3
    iget-object v0, v0, LSR0;->d:Lkn0;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "LogCrashUploader: failed to purge unrecognized files: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    check-cast v0, LU9;

    invoke-virtual {v0, p1}, LU9;->b(Ljava/lang/String;)V

    return-object v3

    :goto_4
    throw p1
.end method

.method public final c(LAF;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    instance-of v2, v0, LPR0;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, LPR0;

    iget v3, v2, LPR0;->m:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, LPR0;->m:I

    goto :goto_0

    :cond_0
    new-instance v2, LPR0;

    invoke-direct {v2, v1, v0}, LPR0;-><init>(LSR0;LyF;)V

    :goto_0
    iget-object v0, v2, LPR0;->k:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, LPR0;->m:I

    sget-object v5, LTi2;->a:LTi2;

    const/4 v7, 0x3

    const/4 v8, 0x2

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-eqz v4, :cond_4

    if-eq v4, v10, :cond_3

    if-eq v4, v8, :cond_2

    if-ne v4, v7, :cond_1

    iget v4, v2, LPR0;->j:I

    iget-object v11, v2, LPR0;->h:Ljava/util/Iterator;

    iget-object v12, v2, LPR0;->g:Ljava/util/List;

    check-cast v12, Ljava/util/List;

    iget-object v13, v2, LPR0;->f:LSR0;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    move/from16 v16, v10

    move-object v14, v13

    move-object v13, v12

    move-object v12, v11

    goto/16 :goto_9

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget v4, v2, LPR0;->j:I

    iget-object v11, v2, LPR0;->i:La12;

    iget-object v12, v2, LPR0;->h:Ljava/util/Iterator;

    iget-object v13, v2, LPR0;->g:Ljava/util/List;

    check-cast v13, Ljava/util/List;

    iget-object v14, v2, LPR0;->f:LSR0;

    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move/from16 v16, v10

    goto/16 :goto_4

    :catch_0
    move-exception v0

    move/from16 v16, v10

    goto/16 :goto_5

    :catch_1
    move-exception v0

    goto/16 :goto_a

    :cond_3
    iget-object v4, v2, LPR0;->f:LSR0;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v0, v1, LSR0;->a:Lln0;

    check-cast v0, LKS0;

    iget-wide v11, v0, LKS0;->v:J

    iput-object v1, v2, LPR0;->f:LSR0;

    iput v10, v2, LPR0;->m:I

    iget-object v0, v1, LSR0;->c:Lfn0;

    check-cast v0, Ld70;

    sget-object v4, LJU;->a:LAP;

    sget-object v4, LIO;->b:LIO;

    new-instance v13, Lh70;

    invoke-direct {v13, v0, v11, v12, v9}, Lh70;-><init>(Ld70;JLyF;)V

    invoke-static {v4, v13, v2}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_5

    goto/16 :goto_8

    :cond_5
    move-object v4, v1

    :goto_1
    check-cast v0, Ljava/util/List;

    move-object v11, v0

    check-cast v11, Ljava/lang/Iterable;

    sget-object v15, LQR0;->i:LQR0;

    const/16 v16, 0x1e

    const-string v12, "; "

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-static/range {v11 .. v16}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v11

    iget-object v12, v4, LSR0;->d:Lkn0;

    new-instance v13, Ljava/lang/StringBuilder;

    const-string v14, "LogCrashUploader: readable reports count="

    invoke-direct {v13, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v14

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v14

    if-eqz v14, :cond_6

    const-string v11, ""

    goto :goto_2

    :cond_6
    const-string v14, " ["

    const/16 v15, 0x5d

    invoke-static {v15, v14, v11}, LMm1;->j(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    :goto_2
    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    check-cast v12, LU9;

    invoke-virtual {v12, v11}, LU9;->a(Ljava/lang/String;)V

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v11

    move-object v13, v0

    move-object v14, v4

    move-object v12, v11

    const/4 v4, 0x0

    :goto_3
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v11, v0

    check-cast v11, La12;

    iget-object v0, v14, LSR0;->d:Lkn0;

    new-instance v15, Ljava/lang/StringBuilder;

    const-string v6, "LogCrashUploader: posting id="

    invoke-direct {v15, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v6, v11, La12;->a:Ljava/lang/String;

    move/from16 v16, v10

    iget-object v10, v11, La12;->b:[B

    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " bytes="

    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    array-length v6, v10

    const-string v7, " (OTLP/protobuf payload)"

    invoke-static {v6, v7, v15}, LLz;->g(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v6

    check-cast v0, LU9;

    invoke-virtual {v0, v6}, LU9;->a(Ljava/lang/String;)V

    :try_start_1
    iget-object v0, v14, LSR0;->b:Ljn0;

    iput-object v14, v2, LPR0;->f:LSR0;

    move-object v6, v13

    check-cast v6, Ljava/util/List;

    iput-object v6, v2, LPR0;->g:Ljava/util/List;

    iput-object v12, v2, LPR0;->h:Ljava/util/Iterator;

    iput-object v11, v2, LPR0;->i:La12;

    iput v4, v2, LPR0;->j:I

    iput v8, v2, LPR0;->m:I

    check-cast v0, LoS0;

    invoke-virtual {v0, v10, v2}, LoS0;->e([BLAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_7

    goto/16 :goto_8

    :cond_7
    :goto_4
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    goto :goto_6

    :catch_2
    move-exception v0

    :goto_5
    iget-object v6, v14, LSR0;->d:Lkn0;

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v10, "LogCrashUploader: export threw for "

    invoke-direct {v7, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v10, v11, La12;->a:Ljava/lang/String;

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, ": "

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    check-cast v6, LU9;

    invoke-virtual {v6, v0}, LU9;->b(Ljava/lang/String;)V

    const/4 v0, 0x0

    :goto_6
    iget-object v6, v14, LSR0;->d:Lkn0;

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v10, "LogCrashUploader: done id="

    invoke-direct {v7, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v10, v11, La12;->a:Ljava/lang/String;

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, " success="

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    check-cast v6, LU9;

    invoke-virtual {v6, v7}, LU9;->a(Ljava/lang/String;)V

    if-eqz v0, :cond_a

    iget-object v0, v14, LSR0;->c:Lfn0;

    iget-object v6, v11, La12;->a:Ljava/lang/String;

    iput-object v14, v2, LPR0;->f:LSR0;

    move-object v7, v13

    check-cast v7, Ljava/util/List;

    iput-object v7, v2, LPR0;->g:Ljava/util/List;

    iput-object v12, v2, LPR0;->h:Ljava/util/Iterator;

    iput-object v9, v2, LPR0;->i:La12;

    iput v4, v2, LPR0;->j:I

    const/4 v7, 0x3

    iput v7, v2, LPR0;->m:I

    check-cast v0, Ld70;

    sget-object v10, LJU;->a:LAP;

    sget-object v10, LIO;->b:LIO;

    new-instance v11, Le70;

    invoke-direct {v11, v0, v6, v9}, Le70;-><init>(Ld70;Ljava/lang/String;LyF;)V

    invoke-static {v10, v11, v2}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0

    sget-object v6, LTG;->a:LTG;

    if-ne v0, v6, :cond_8

    goto :goto_7

    :cond_8
    move-object v0, v5

    :goto_7
    if-ne v0, v3, :cond_9

    :goto_8
    return-object v3

    :cond_9
    :goto_9
    add-int/lit8 v4, v4, 0x1

    move/from16 v10, v16

    goto/16 :goto_3

    :goto_a
    throw v0

    :cond_a
    iget-object v0, v14, LSR0;->d:Lkn0;

    const-string v2, "LogCrashUploader: pass complete sent="

    const-string v3, " of "

    invoke-static {v4, v2, v3}, LMm1;->u(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    check-cast v0, LU9;

    invoke-virtual {v0, v2}, LU9;->a(Ljava/lang/String;)V

    return-object v5
.end method

.method public final d(LAF;)Ljava/lang/Object;
    .locals 12

    instance-of v0, p1, LRR0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LRR0;

    iget v1, v0, LRR0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LRR0;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LRR0;

    invoke-direct {v0, p0, p1}, LRR0;-><init>(LSR0;LyF;)V

    :goto_0
    iget-object p1, v0, LRR0;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LRR0;->i:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x4

    const/4 v5, 0x3

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eqz v2, :cond_5

    if-eq v2, v7, :cond_4

    if-eq v2, v6, :cond_3

    if-eq v2, v5, :cond_2

    if-eq v2, v4, :cond_1

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v0, v0, LRR0;->f:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_3
    iget-object v2, v0, LRR0;->f:Ljava/lang/Object;

    check-cast v2, LSR0;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto/16 :goto_2

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_5
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LSR0;->a:Lln0;

    check-cast p1, LKS0;

    iget-object v2, p1, LKS0;->x:Lv42;

    invoke-virtual {v2}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iget-object v8, p1, LKS0;->w:Lv42;

    invoke-virtual {v8}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    iget-object v9, p0, LSR0;->d:Lkn0;

    if-eqz v8, :cond_9

    if-eqz v2, :cond_9

    const-string v10, "NONE"

    invoke-virtual {v2, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_6

    goto :goto_4

    :cond_6
    check-cast v9, LU9;

    const-string v7, "LogCrashUploader: starting"

    invoke-virtual {v9, v7}, LU9;->c(Ljava/lang/String;)V

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "LogCrashUploader: path="

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v8, p1, LKS0;->u:Lv42;

    invoke-virtual {v8}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, " minFileAgeMs="

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v10, p1, LKS0;->v:J

    invoke-virtual {v7, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p1, " level="

    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v9, p1}, LU9;->a(Ljava/lang/String;)V

    :try_start_1
    iput-object p0, v0, LRR0;->f:Ljava/lang/Object;

    iput v6, v0, LRR0;->i:I

    invoke-virtual {p0, v0}, LSR0;->a(LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p1, v1, :cond_7

    goto :goto_5

    :cond_7
    move-object v2, p0

    :goto_1
    const/4 p1, 0x0

    iput-object p1, v0, LRR0;->f:Ljava/lang/Object;

    iput v5, v0, LRR0;->i:I

    invoke-virtual {v2, v0}, LSR0;->b(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_a

    goto :goto_5

    :catchall_1
    move-exception p1

    move-object v2, p0

    :goto_2
    iput-object p1, v0, LRR0;->f:Ljava/lang/Object;

    iput v4, v0, LRR0;->i:I

    invoke-virtual {v2, v0}, LSR0;->b(LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_8

    goto :goto_5

    :cond_8
    move-object v0, p1

    :goto_3
    throw v0

    :cond_9
    :goto_4
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v4, "LogCrashUploader: remote logging disabled (enabled: "

    invoke-direct {p1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v4, ", level: "

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x29

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    check-cast v9, LU9;

    invoke-virtual {v9, p1}, LU9;->c(Ljava/lang/String;)V

    iput v7, v0, LRR0;->i:I

    invoke-virtual {p0, v0}, LSR0;->b(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_a

    :goto_5
    return-object v1

    :cond_a
    return-object v3
.end method
