.class public final LNq0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LXn0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LNq0$a;
    }
.end annotation


# instance fields
.field public final a:LAm0;

.field public final b:LLq0;

.field public final c:LQo0;

.field public final d:LM81;

.field public final e:LQD0;

.field public final f:LQq0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LNq0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LNq0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LAm0;LLq0;LQo0;LM81;LQD0;LQq0;)V
    .locals 1

    const-string v0, "_identityBackend"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityModelStore"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_buildUserService"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_newRecordState"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_jwtTokenStore"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityVerificationService"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LNq0;->a:LAm0;

    iput-object p2, p0, LNq0;->b:LLq0;

    iput-object p3, p0, LNq0;->c:LQo0;

    iput-object p4, p0, LNq0;->d:LM81;

    iput-object p5, p0, LNq0;->e:LQD0;

    iput-object p6, p0, LNq0;->f:LQq0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;LyF;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    instance-of v3, v2, LPq0;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, LPq0;

    iget v4, v3, LPq0;->j:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, LPq0;->j:I

    :goto_0
    move-object v10, v3

    goto :goto_1

    :cond_0
    new-instance v3, LPq0;

    invoke-direct {v3, v1, v2}, LPq0;-><init>(LNq0;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v2, v10, LPq0;->h:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v10, LPq0;->j:I

    const/16 v11, 0x8

    const/4 v12, 0x0

    const/4 v15, 0x4

    const/4 v6, 0x1

    const/4 v7, 0x2

    if-eqz v4, :cond_3

    if-eq v4, v6, :cond_2

    if-ne v4, v7, :cond_1

    iget-object v3, v10, LPq0;->g:LSf1;

    iget-object v4, v10, LPq0;->f:LNq0;

    :try_start_0
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_0 .. :try_end_0} :catch_0

    move v15, v6

    move v14, v7

    const/4 v13, 0x3

    goto/16 :goto_c

    :catch_0
    move-exception v0

    move v15, v6

    move v14, v7

    const/4 v13, 0x3

    goto/16 :goto_e

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v3, v10, LPq0;->g:LSf1;

    iget-object v4, v10, LPq0;->f:LNq0;

    :try_start_1
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_1

    move v12, v6

    move v14, v7

    const/4 v13, 0x3

    goto/16 :goto_6

    :catch_1
    move-exception v0

    move v12, v6

    move v14, v7

    const/4 v13, 0x3

    goto/16 :goto_9

    :cond_3
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "IdentityOperationExecutor(operations: "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v4, 0x29

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v12}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object v2, v0

    check-cast v2, Ljava/lang/Iterable;

    instance-of v4, v2, Ljava/util/Collection;

    if-eqz v4, :cond_4

    move-object v8, v2

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_4

    goto :goto_3

    :cond_4
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_5
    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_7

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LSf1;

    instance-of v5, v9, LZR1;

    if-nez v5, :cond_5

    instance-of v5, v9, LRQ;

    if-eqz v5, :cond_6

    goto :goto_2

    :cond_6
    new-instance v2, Ljava/lang/Exception;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Unrecognized operation(s)! Attempted operations:\n"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_7
    :goto_3
    if-eqz v4, :cond_8

    move-object v5, v2

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_8

    goto :goto_5

    :cond_8
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_9
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_c

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LSf1;

    instance-of v8, v8, LZR1;

    if-eqz v8, :cond_9

    if-eqz v4, :cond_a

    move-object v4, v2

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_a

    goto :goto_5

    :cond_a
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_c

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LSf1;

    instance-of v4, v4, LRQ;

    if-nez v4, :cond_b

    goto :goto_4

    :cond_b
    new-instance v0, Ljava/lang/Exception;

    const-string v2, "Can\'t process SetAliasOperation and DeleteAliasOperation at the same time."

    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_c
    :goto_5
    invoke-static {v0}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, LSf1;

    instance-of v0, v2, LZR1;

    iget-object v4, v1, LNq0;->a:LAm0;

    iget-object v5, v1, LNq0;->f:LQq0;

    iget-object v8, v1, LNq0;->e:LQD0;

    if-eqz v0, :cond_15

    move-object v0, v2

    check-cast v0, LZR1;

    invoke-virtual {v0}, LZR1;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0, v8, v5}, LW20;->a(LSf1;Ljava/lang/String;LQD0;LQq0;)LCz0;

    move-result-object v0

    :try_start_2
    move-object v5, v2

    check-cast v5, LZR1;

    invoke-virtual {v5}, LZR1;->getAppId()Ljava/lang/String;

    move-result-object v5

    iget-object v8, v0, LCz0;->a:Ljava/lang/String;
    :try_end_2
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_2 .. :try_end_2} :catch_6

    move v9, v7

    :try_start_3
    iget-object v7, v0, LCz0;->b:Ljava/lang/String;

    move-object v12, v2

    check-cast v12, LZR1;

    invoke-virtual {v12}, LZR1;->getLabel()Ljava/lang/String;

    move-result-object v12

    move-object/from16 v16, v2

    check-cast v16, LZR1;
    :try_end_3
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_3 .. :try_end_3} :catch_5

    :try_start_4
    invoke-virtual/range {v16 .. v16}, LZR1;->getValue()Ljava/lang/String;

    move-result-object v9

    new-instance v13, Lkotlin/Pair;

    invoke-direct {v13, v12, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v13}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v9

    iget-object v0, v0, LCz0;->c:Ljava/lang/String;

    iput-object v1, v10, LPq0;->f:LNq0;

    iput-object v2, v10, LPq0;->g:LSf1;

    iput v6, v10, LPq0;->j:I

    check-cast v4, LJq0;
    :try_end_4
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_4 .. :try_end_4} :catch_4

    move v12, v6

    move-object v6, v8

    move-object v8, v9

    const/4 v13, 0x3

    const/4 v14, 0x2

    move-object v9, v0

    :try_start_5
    invoke-virtual/range {v4 .. v10}, LJq0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;LAF;)Ljava/io/Serializable;

    move-result-object v0
    :try_end_5
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_5 .. :try_end_5} :catch_3

    if-ne v0, v3, :cond_d

    goto/16 :goto_b

    :cond_d
    move-object v4, v1

    move-object v3, v2

    :goto_6
    :try_start_6
    iget-object v0, v4, LNq0;->b:LLq0;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LKq0;

    invoke-virtual {v0}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    move-object v2, v3

    check-cast v2, LZR1;

    invoke-virtual {v2}, LZR1;->getOnesignalId()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1d

    iget-object v0, v4, LNq0;->b:LLq0;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    move-object v2, v3

    check-cast v2, LZR1;

    invoke-virtual {v2}, LZR1;->getLabel()Ljava/lang/String;

    move-result-object v2

    move-object v5, v3

    check-cast v5, LZR1;

    invoke-virtual {v5}, LZR1;->getValue()Ljava/lang/String;

    move-result-object v5

    invoke-static {v0, v2, v5, v11}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V
    :try_end_6
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_6 .. :try_end_6} :catch_2

    goto/16 :goto_11

    :catch_2
    move-exception v0

    goto :goto_9

    :catch_3
    move-exception v0

    :goto_7
    move-object v4, v1

    move-object v3, v2

    goto :goto_9

    :catch_4
    move-exception v0

    move v12, v6

    const/4 v13, 0x3

    const/4 v14, 0x2

    goto :goto_7

    :catch_5
    move-exception v0

    move v12, v6

    move v14, v9

    :goto_8
    const/4 v13, 0x3

    goto :goto_7

    :catch_6
    move-exception v0

    move v12, v6

    move v14, v7

    goto :goto_8

    :goto_9
    sget-object v2, Lt81;->a:Lt81;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v2, v0, Lcom/onesignal/common/exceptions/BackendException;->a:I

    invoke-static {v2}, Lt81;->a(I)Lt81$a;

    move-result-object v5

    sget-object v6, LOq0;->a:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v5, v6, v5

    if-eq v5, v12, :cond_14

    if-eq v5, v14, :cond_13

    if-eq v5, v13, :cond_12

    if-eq v5, v15, :cond_11

    const/4 v6, 0x5

    if-ne v5, v6, :cond_10

    const/16 v5, 0x194

    if-ne v2, v5, :cond_e

    iget-object v2, v4, LNq0;->d:LM81;

    move-object v5, v3

    check-cast v5, LZR1;

    invoke-virtual {v5}, LZR1;->getOnesignalId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, LM81;->b(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_e

    new-instance v5, LO20;

    sget-object v6, LP20;->FAIL_RETRY:LP20;

    const/4 v10, 0x6

    const/4 v11, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    iget-object v9, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v5 .. v11}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v5

    :cond_e
    iget-object v2, v4, LNq0;->c:LQo0;

    check-cast v3, LZR1;

    invoke-virtual {v3}, LZR1;->getAppId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3}, LZR1;->getOnesignalId()Ljava/lang/String;

    move-result-object v3

    check-cast v2, LyD1;

    invoke-virtual {v2, v4, v3}, LyD1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v8

    if-nez v8, :cond_f

    new-instance v9, LO20;

    sget-object v10, LP20;->FAIL_NORETRY:LP20;

    const/16 v14, 0xe

    const/4 v15, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    invoke-direct/range {v9 .. v15}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v9

    :cond_f
    new-instance v5, LO20;

    sget-object v6, LP20;->FAIL_RETRY:LP20;

    const/4 v10, 0x2

    const/4 v11, 0x0

    const/4 v7, 0x0

    iget-object v9, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v5 .. v11}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v5

    :cond_10
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_11
    new-instance v2, LO20;

    sget-object v3, LP20;->FAIL_UNAUTHORIZED:LP20;

    const/4 v7, 0x6

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    iget-object v6, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v2 .. v8}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_a

    :cond_12
    new-instance v3, LO20;

    sget-object v4, LP20;->FAIL_CONFLICT:LP20;

    const/4 v8, 0x6

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    iget-object v7, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v3 .. v9}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v2, v3

    goto :goto_a

    :cond_13
    new-instance v4, LO20;

    sget-object v5, LP20;->FAIL_NORETRY:LP20;

    const/16 v9, 0xe

    const/4 v10, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v4 .. v10}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v2, v4

    goto :goto_a

    :cond_14
    new-instance v5, LO20;

    sget-object v6, LP20;->FAIL_RETRY:LP20;

    const/4 v10, 0x6

    const/4 v11, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    iget-object v9, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v5 .. v11}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v2, v5

    :goto_a
    return-object v2

    :cond_15
    move v14, v7

    const/4 v13, 0x3

    instance-of v0, v2, LRQ;

    if-eqz v0, :cond_1d

    move-object v0, v2

    check-cast v0, LRQ;

    invoke-virtual {v0}, LRQ;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0, v8, v5}, LW20;->a(LSf1;Ljava/lang/String;LQD0;LQq0;)LCz0;

    move-result-object v0

    :try_start_7
    move-object v5, v2

    check-cast v5, LRQ;

    invoke-virtual {v5}, LRQ;->getAppId()Ljava/lang/String;

    move-result-object v5
    :try_end_7
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_7 .. :try_end_7} :catch_b

    move v7, v6

    :try_start_8
    iget-object v6, v0, LCz0;->a:Ljava/lang/String;
    :try_end_8
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_8 .. :try_end_8} :catch_a

    move v8, v7

    :try_start_9
    iget-object v7, v0, LCz0;->b:Ljava/lang/String;

    move-object v9, v2

    check-cast v9, LRQ;

    invoke-virtual {v9}, LRQ;->getLabel()Ljava/lang/String;

    move-result-object v9

    iget-object v0, v0, LCz0;->c:Ljava/lang/String;

    iput-object v1, v10, LPq0;->f:LNq0;

    iput-object v2, v10, LPq0;->g:LSf1;

    iput v14, v10, LPq0;->j:I

    check-cast v4, LJq0;
    :try_end_9
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_9 .. :try_end_9} :catch_9

    move v15, v8

    move-object v8, v9

    move-object v9, v0

    :try_start_a
    invoke-virtual/range {v4 .. v10}, LJq0;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_a
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_a .. :try_end_a} :catch_8

    if-ne v0, v3, :cond_16

    :goto_b
    return-object v3

    :cond_16
    move-object v4, v1

    move-object v3, v2

    :goto_c
    :try_start_b
    iget-object v0, v4, LNq0;->b:LLq0;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LKq0;

    invoke-virtual {v0}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    move-object v2, v3

    check-cast v2, LRQ;

    invoke-virtual {v2}, LRQ;->getOnesignalId()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1d

    iget-object v0, v4, LNq0;->b:LLq0;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    move-object v2, v3

    check-cast v2, LRQ;

    invoke-virtual {v2}, LRQ;->getLabel()Ljava/lang/String;

    move-result-object v2

    const-string v5, "HYDRATE"

    invoke-static {v0, v2, v12, v5, v11}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    :try_end_b
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_b .. :try_end_b} :catch_7

    goto/16 :goto_11

    :catch_7
    move-exception v0

    goto :goto_e

    :catch_8
    move-exception v0

    :goto_d
    move-object v4, v1

    move-object v3, v2

    goto :goto_e

    :catch_9
    move-exception v0

    move v15, v8

    goto :goto_d

    :catch_a
    move-exception v0

    move v15, v7

    goto :goto_d

    :catch_b
    move-exception v0

    move v15, v6

    goto :goto_d

    :goto_e
    sget-object v2, Lt81;->a:Lt81;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v2, v0, Lcom/onesignal/common/exceptions/BackendException;->a:I

    invoke-static {v2}, Lt81;->a(I)Lt81$a;

    move-result-object v5

    sget-object v6, LOq0;->a:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v5, v6, v5

    if-eq v5, v15, :cond_1c

    if-eq v5, v14, :cond_1b

    if-eq v5, v13, :cond_1a

    const/4 v6, 0x4

    if-eq v5, v6, :cond_19

    const/4 v6, 0x5

    if-ne v5, v6, :cond_18

    const/16 v5, 0x194

    if-ne v2, v5, :cond_17

    iget-object v2, v4, LNq0;->d:LM81;

    check-cast v3, LRQ;

    invoke-virtual {v3}, LRQ;->getOnesignalId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, LM81;->b(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_17

    new-instance v3, LO20;

    sget-object v4, LP20;->FAIL_RETRY:LP20;

    const/4 v8, 0x6

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    iget-object v7, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v3 .. v9}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_f

    :cond_17
    new-instance v4, LO20;

    sget-object v5, LP20;->SUCCESS:LP20;

    const/16 v9, 0xe

    const/4 v10, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v4 .. v10}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v3, v4

    :goto_f
    return-object v3

    :cond_18
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_19
    new-instance v2, LO20;

    sget-object v3, LP20;->FAIL_UNAUTHORIZED:LP20;

    const/4 v7, 0x6

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    iget-object v6, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v2 .. v8}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_10

    :cond_1a
    new-instance v3, LO20;

    sget-object v4, LP20;->SUCCESS:LP20;

    const/16 v8, 0xe

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-direct/range {v3 .. v9}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v2, v3

    goto :goto_10

    :cond_1b
    new-instance v4, LO20;

    sget-object v5, LP20;->FAIL_NORETRY:LP20;

    const/16 v9, 0xe

    const/4 v10, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v4 .. v10}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v2, v4

    goto :goto_10

    :cond_1c
    new-instance v5, LO20;

    sget-object v6, LP20;->FAIL_RETRY:LP20;

    const/4 v10, 0x6

    const/4 v11, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    iget-object v9, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v5 .. v11}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v2, v5

    :goto_10
    return-object v2

    :cond_1d
    :goto_11
    new-instance v3, LO20;

    sget-object v4, LP20;->SUCCESS:LP20;

    const/16 v8, 0xe

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-direct/range {v3 .. v9}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v3
.end method

.method public final b()Ljava/util/List;
    .locals 2

    const-string v0, "set-alias"

    const-string v1, "delete-alias"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
