.class public final LYF1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LXn0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LYF1$a;
    }
.end annotation


# static fields
.field public static final synthetic j:I


# instance fields
.field public final a:Lnp0;

.field public final b:LLq0;

.field public final c:Lqt1;

.field public final d:Ly22;

.field public final e:LpD;

.field public final f:LQo0;

.field public final g:LM81;

.field public final h:LQD0;

.field public final i:LQq0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LYF1$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LYF1$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lnp0;LLq0;Lqt1;Ly22;LpD;LQo0;LM81;LQD0;LQq0;)V
    .locals 1

    const-string v0, "_userBackend"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityModelStore"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_propertiesModelStore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_subscriptionsModelStore"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_buildUserService"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_newRecordState"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_jwtTokenStore"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityVerificationService"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LYF1;->a:Lnp0;

    iput-object p2, p0, LYF1;->b:LLq0;

    iput-object p3, p0, LYF1;->c:Lqt1;

    iput-object p4, p0, LYF1;->d:Ly22;

    iput-object p5, p0, LYF1;->e:LpD;

    iput-object p6, p0, LYF1;->f:LQo0;

    iput-object p7, p0, LYF1;->g:LM81;

    iput-object p8, p0, LYF1;->h:LQD0;

    iput-object p9, p0, LYF1;->i:LQq0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;LyF;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LfS0;->DEBUG:LfS0;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "RefreshUserOperationExecutor(operation: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v2, 0x29

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, LPS0;->d(LfS0;Ljava/lang/String;)V

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LSf1;

    instance-of v1, v1, LXF1;

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    new-instance p2, Ljava/lang/Exception;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unrecognized operation(s)! Attempted operations:\n"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_2
    :goto_1
    invoke-static {p1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LSf1;

    instance-of v0, p1, LXF1;

    if-eqz v0, :cond_3

    check-cast p1, LXF1;

    check-cast p2, LAF;

    invoke-virtual {p0, p1, p2}, LYF1;->d(LXF1;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_3
    new-instance p2, Ljava/lang/Exception;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unrecognized operation: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final b()Ljava/util/List;
    .locals 1

    const-string v0, "refresh-user"

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final c(LXF1;LA22;Ljava/lang/String;)Lok2;
    .locals 11

    iget-object v1, p2, LA22;->d:Ljava/lang/Boolean;

    iget-object v2, p0, LYF1;->d:Ly22;

    invoke-virtual {v2, p3}, Lc11;->e(Ljava/lang/String;)LQ01;

    move-result-object v2

    check-cast v2, Lx22;

    const/4 v3, 0x0

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Lx22;->getType()LL22;

    move-result-object v5

    sget-object v6, LL22;->PUSH:LL22;

    if-eq v5, v6, :cond_0

    goto/16 :goto_4

    :cond_0
    sget-object v5, Lz22;->e:Lz22$a;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lz22$a;->a(Lx22;)Lkotlin/Pair;

    move-result-object v5

    iget-object v6, v5, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    iget-object v5, v5, Lkotlin/Pair;->b:Ljava/lang/Object;

    move-object v8, v5

    check-cast v8, LK22;

    iget-object v0, p2, LA22;->e:Ljava/lang/Integer;

    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    const/4 v7, 0x1

    const/4 v9, 0x0

    if-eqz v5, :cond_2

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v5

    goto :goto_0

    :cond_1
    move v5, v9

    :goto_0
    if-lez v5, :cond_2

    move v5, v7

    goto :goto_1

    :cond_2
    move v5, v9

    :goto_1
    sget-object v10, LK22;->Companion:LK22$a;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, LK22$a;->a(Ljava/lang/Integer;)LK22;

    move-result-object v10

    if-eqz v10, :cond_3

    move v10, v7

    goto :goto_2

    :cond_3
    move v10, v9

    :goto_2
    if-eqz v6, :cond_4

    if-nez v5, :cond_4

    if-nez v10, :cond_4

    goto :goto_3

    :cond_4
    move v7, v9

    :goto_3
    if-eqz v7, :cond_5

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v7, "RefreshUserOperationExecutor: push subscription "

    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, " diverged from server (server enabled="

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " notificationTypes="

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, "; local opted-in and SUBSCRIBED). Enqueuing follow-up update-subscription op to re-assert local truth via PATCH /subscriptions/{id}."

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v3}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Lok2;

    invoke-virtual {p1}, LXF1;->getAppId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LXF1;->getOnesignalId()Ljava/lang/String;

    move-result-object v3

    iget-object v5, p0, LYF1;->b:LLq0;

    invoke-virtual {v5}, LmV1;->a()LQ01;

    move-result-object v5

    check-cast v5, LKq0;

    invoke-virtual {v5}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v5

    move-object v7, v2

    move-object v2, v3

    move-object v3, v5

    invoke-virtual {v7}, Lx22;->getType()LL22;

    move-result-object v5

    invoke-virtual {v7}, Lx22;->getAddress()Ljava/lang/String;

    move-result-object v7

    move-object v4, p3

    invoke-direct/range {v0 .. v8}, Lok2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LL22;ZLjava/lang/String;LK22;)V

    return-object v0

    :cond_5
    :goto_4
    return-object v3
.end method

.method public final d(LXF1;LAF;)Ljava/lang/Object;
    .locals 25

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v0, p2

    const-string v3, "HYDRATE"

    instance-of v4, v0, LaG1;

    if-eqz v4, :cond_0

    move-object v4, v0

    check-cast v4, LaG1;

    iget v5, v4, LaG1;->j:I

    const/high16 v6, -0x80000000

    and-int v7, v5, v6

    if-eqz v7, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, LaG1;->j:I

    :goto_0
    move-object v10, v4

    goto :goto_1

    :cond_0
    new-instance v4, LaG1;

    invoke-direct {v4, v1, v0}, LaG1;-><init>(LYF1;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v0, v10, LaG1;->h:Ljava/lang/Object;

    sget-object v4, LTG;->a:LTG;

    iget v5, v10, LaG1;->j:I

    const/4 v12, 0x1

    if-eqz v5, :cond_2

    if-ne v5, v12, :cond_1

    iget-object v2, v10, LaG1;->g:LXF1;

    iget-object v4, v10, LaG1;->f:LYF1;

    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    goto/16 :goto_f

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {v2}, LXF1;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    iget-object v5, v1, LYF1;->h:LQD0;

    iget-object v6, v1, LYF1;->i:LQq0;

    invoke-static {v2, v0, v5, v6}, LW20;->a(LSf1;Ljava/lang/String;LQD0;LQq0;)LCz0;

    move-result-object v0

    :try_start_1
    iget-object v5, v1, LYF1;->a:Lnp0;

    invoke-virtual {v2}, LXF1;->getAppId()Ljava/lang/String;

    move-result-object v6

    iget-object v7, v0, LCz0;->a:Ljava/lang/String;

    iget-object v8, v0, LCz0;->b:Ljava/lang/String;

    iget-object v9, v0, LCz0;->c:Ljava/lang/String;

    iput-object v1, v10, LaG1;->f:LYF1;

    iput-object v2, v10, LaG1;->g:LXF1;

    iput v12, v10, LaG1;->j:I

    check-cast v5, LJk2;

    invoke-virtual/range {v5 .. v10}, LJk2;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_1

    if-ne v0, v4, :cond_3

    return-object v4

    :cond_3
    move-object v4, v1

    :goto_2
    :try_start_2
    check-cast v0, LoH;

    invoke-virtual {v2}, LXF1;->getOnesignalId()Ljava/lang/String;

    move-result-object v5

    iget-object v6, v4, LYF1;->b:LLq0;

    iget-object v7, v4, LYF1;->d:Ly22;

    invoke-virtual {v6}, LmV1;->a()LQ01;

    move-result-object v6

    check-cast v6, LKq0;

    invoke-virtual {v6}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_4

    new-instance v13, LO20;

    sget-object v14, LP20;->SUCCESS:LP20;

    const/16 v18, 0xe

    const/16 v19, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    invoke-direct/range {v13 .. v19}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v13

    :cond_4
    new-instance v5, LKq0;

    invoke-direct {v5}, LKq0;-><init>()V

    iget-object v6, v0, LoH;->a:Ljava/util/Map;

    iget-object v8, v0, LoH;->b:Lst1;

    invoke-interface {v6}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_5

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/Map$Entry;

    invoke-interface {v9}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v10

    invoke-interface {v9}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {v5, v10, v9}, LYV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_5
    new-instance v6, Lpt1;

    invoke-direct {v6}, Lpt1;-><init>()V

    invoke-virtual {v2}, LXF1;->getOnesignalId()Ljava/lang/String;

    move-result-object v9

    const-string v10, "value"

    invoke-static {v9, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "onesignalId"

    const/16 v13, 0xc

    invoke-static {v6, v10, v9, v13}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    iget-object v9, v8, Lst1;->d:Ljava/lang/String;

    if-eqz v9, :cond_6

    const-string v10, "country"

    invoke-static {v6, v10, v9, v13}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    :cond_6
    iget-object v9, v8, Lst1;->b:Ljava/lang/String;

    const/4 v10, 0x0

    if-eqz v9, :cond_7

    const-string v14, "language"

    invoke-static {v6, v14, v9, v10, v13}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    :cond_7
    iget-object v8, v8, Lst1;->a:Ljava/util/Map;

    if-eqz v8, :cond_9

    invoke-interface {v8}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_8
    :goto_4
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_9

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/Map$Entry;

    invoke-interface {v9}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v14

    if-eqz v14, :cond_8

    invoke-virtual {v6}, Lpt1;->getTags()LYV0;

    move-result-object v14

    invoke-interface {v9}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v15

    invoke-interface {v9}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v14, v15, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_9
    sget-object v8, LFb2;->a:LFb2;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/time/ZoneId;->systemDefault()Ljava/time/ZoneId;

    move-result-object v8

    invoke-virtual {v8}, Ljava/time/ZoneId;->getId()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    const-string v9, "timezone"

    invoke-static {v6, v9, v8, v10, v13}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    iget-object v8, v4, LYF1;->e:LpD;

    invoke-virtual {v8}, LmV1;->a()LQ01;

    move-result-object v8

    check-cast v8, LoD;

    invoke-virtual {v8}, LoD;->getPushSubscriptionId()Ljava/lang/String;

    move-result-object v8

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    iget-object v0, v0, LoH;->c:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move-object v14, v10

    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_19

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LA22;

    new-instance v10, Lx22;

    invoke-direct {v10}, Lx22;-><init>()V

    iget-object v11, v15, LA22;->a:Ljava/lang/String;

    invoke-static {v11}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v10, v11}, LQ01;->z(Ljava/lang/String;)V

    iget-object v11, v15, LA22;->c:Ljava/lang/String;
    :try_end_2
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_2 .. :try_end_2} :catch_0

    const-string v16, ""

    if-nez v11, :cond_a

    move-object/from16 v11, v16

    :cond_a
    :try_start_3
    const-string v12, "address"

    invoke-static {v10, v12, v11, v13}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v11, LK22;->Companion:LK22$a;

    iget-object v12, v15, LA22;->e:Ljava/lang/Integer;

    if-eqz v12, :cond_b

    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    move-result v12

    goto :goto_6

    :cond_b
    sget-object v12, LK22;->SUBSCRIBED:LK22;

    invoke-virtual {v12}, LK22;->b()I

    move-result v12

    :goto_6
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LK22;->values()[LK22;

    move-result-object v11

    array-length v13, v11

    const/16 v19, 0x0

    move-object/from16 v20, v0

    move/from16 v0, v19

    :goto_7
    if-ge v0, v13, :cond_d

    aget-object v21, v11, v0

    move/from16 v22, v0

    invoke-virtual/range {v21 .. v21}, LK22;->b()I

    move-result v0

    if-ne v0, v12, :cond_c

    goto :goto_8

    :cond_c
    add-int/lit8 v0, v22, 0x1

    goto :goto_7

    :cond_d
    const/16 v21, 0x0

    :goto_8
    if-nez v21, :cond_e

    sget-object v21, LK22;->SUBSCRIBED:LK22;

    :cond_e
    move-object/from16 v0, v21

    invoke-virtual {v10, v0}, Lx22;->S(LK22;)V

    iget-object v0, v15, LA22;->b:LC22;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    sget-object v11, LZF1;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v11, v0

    const/4 v11, 0x1

    if-eq v0, v11, :cond_10

    const/4 v11, 0x2

    if-eq v0, v11, :cond_f

    sget-object v0, LL22;->PUSH:LL22;

    goto :goto_9

    :cond_f
    sget-object v0, LL22;->SMS:LL22;

    goto :goto_9

    :cond_10
    sget-object v0, LL22;->EMAIL:LL22;

    :goto_9
    invoke-virtual {v10, v0}, Lx22;->T(LL22;)V

    invoke-virtual {v10}, Lx22;->getStatus()LK22;

    move-result-object v0

    sget-object v11, LK22;->UNSUBSCRIBE:LK22;

    if-eq v0, v11, :cond_12

    invoke-virtual {v10}, Lx22;->getStatus()LK22;

    move-result-object v0

    invoke-virtual {v0}, LK22;->b()I

    move-result v0

    new-instance v11, Ljava/lang/Integer;

    invoke-direct {v11, v0}, Ljava/lang/Integer;-><init>(I)V

    invoke-static {v11}, LK22$a;->a(Ljava/lang/Integer;)LK22;

    move-result-object v0

    if-eqz v0, :cond_11

    const/4 v11, 0x1

    goto :goto_a

    :cond_11
    move/from16 v11, v19

    :goto_a
    if-nez v11, :cond_12

    const/4 v0, 0x1

    goto :goto_b

    :cond_12
    move/from16 v0, v19

    :goto_b
    invoke-virtual {v10, v0}, Lx22;->P(Z)V

    iget-object v0, v15, LA22;->f:Ljava/lang/String;

    if-nez v0, :cond_13

    move-object/from16 v0, v16

    :cond_13
    invoke-virtual {v10, v0}, Lx22;->R(Ljava/lang/String;)V

    iget-object v0, v15, LA22;->h:Ljava/lang/String;

    if-nez v0, :cond_14

    move-object/from16 v0, v16

    :cond_14
    invoke-virtual {v10, v0}, Lx22;->O(Ljava/lang/String;)V

    iget-object v0, v15, LA22;->k:Ljava/lang/String;

    if-nez v0, :cond_15

    move-object/from16 v0, v16

    :cond_15
    invoke-virtual {v10, v0}, Lx22;->N(Ljava/lang/String;)V

    iget-object v0, v15, LA22;->l:Ljava/lang/String;

    if-nez v0, :cond_16

    move-object/from16 v0, v16

    :cond_16
    invoke-virtual {v10, v0}, Lx22;->L(Ljava/lang/String;)V

    invoke-virtual {v10}, Lx22;->getType()LL22;

    move-result-object v0

    sget-object v11, LL22;->PUSH:LL22;

    if-eq v0, v11, :cond_17

    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_c

    :cond_17
    iget-object v0, v15, LA22;->a:Ljava/lang/String;

    invoke-static {v0, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_18

    if-nez v14, :cond_18

    invoke-virtual {v4, v15, v8}, LYF1;->e(LA22;Ljava/lang/String;)V

    invoke-virtual {v4, v2, v15, v8}, LYF1;->c(LXF1;LA22;Ljava/lang/String;)Lok2;

    move-result-object v14

    :cond_18
    :goto_c
    move-object/from16 v0, v20

    const/4 v10, 0x0

    const/4 v12, 0x1

    const/16 v13, 0xc

    goto/16 :goto_5

    :cond_19
    if-eqz v8, :cond_1a

    invoke-virtual {v7, v8}, Lc11;->e(Ljava/lang/String;)LQ01;

    move-result-object v0

    check-cast v0, Lx22;

    if-eqz v0, :cond_1a

    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1a
    iget-object v0, v4, LYF1;->b:LLq0;

    invoke-virtual {v0, v5, v3}, LmV1;->b(LQ01;Ljava/lang/String;)V

    iget-object v0, v4, LYF1;->c:Lqt1;

    invoke-virtual {v0, v6, v3}, LmV1;->b(LQ01;Ljava/lang/String;)V

    invoke-virtual {v7, v3, v9}, Ly22;->m(Ljava/lang/String;Ljava/util/ArrayList;)V

    sget-object v19, LP20;->SUCCESS:LP20;

    if-eqz v14, :cond_1b

    invoke-static {v14}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v10

    move-object/from16 v21, v10

    goto :goto_d

    :cond_1b
    const/16 v21, 0x0

    :goto_d
    new-instance v18, LO20;

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0xa

    const/16 v24, 0x0

    invoke-direct/range {v18 .. v24}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    :try_end_3
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_3 .. :try_end_3} :catch_0

    return-object v18

    :goto_e
    move-object v4, v1

    goto :goto_f

    :catch_1
    move-exception v0

    goto :goto_e

    :goto_f
    sget-object v3, Lt81;->a:Lt81;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v3, v0, Lcom/onesignal/common/exceptions/BackendException;->a:I

    invoke-static {v3}, Lt81;->a(I)Lt81$a;

    move-result-object v5

    sget-object v6, LZF1;->b:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v5, v6, v5

    const/4 v11, 0x1

    if-eq v5, v11, :cond_20

    const/4 v11, 0x2

    if-eq v5, v11, :cond_1f

    const/4 v6, 0x3

    if-eq v5, v6, :cond_1c

    new-instance v7, LO20;

    sget-object v8, LP20;->FAIL_NORETRY:LP20;

    const/16 v12, 0xe

    const/4 v13, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-direct/range {v7 .. v13}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_11

    :cond_1c
    const/16 v5, 0x194

    if-ne v3, v5, :cond_1d

    iget-object v3, v4, LYF1;->g:LM81;

    invoke-virtual {v2}, LXF1;->getOnesignalId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, LM81;->b(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_1d

    new-instance v5, LO20;

    sget-object v6, LP20;->FAIL_RETRY:LP20;

    const/4 v10, 0x6

    const/4 v11, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    iget-object v9, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v5 .. v11}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v5

    :cond_1d
    iget-object v3, v4, LYF1;->f:LQo0;

    invoke-virtual {v2}, LXF1;->getAppId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2}, LXF1;->getOnesignalId()Ljava/lang/String;

    move-result-object v2

    check-cast v3, LyD1;

    invoke-virtual {v3, v4, v2}, LyD1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v8

    if-nez v8, :cond_1e

    new-instance v9, LO20;

    sget-object v10, LP20;->FAIL_NORETRY:LP20;

    const/16 v14, 0xe

    const/4 v15, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    invoke-direct/range {v9 .. v15}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_10

    :cond_1e
    new-instance v5, LO20;

    sget-object v6, LP20;->FAIL_RETRY:LP20;

    const/4 v10, 0x2

    const/4 v11, 0x0

    const/4 v7, 0x0

    iget-object v9, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v5 .. v11}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v9, v5

    :goto_10
    return-object v9

    :cond_1f
    new-instance v2, LO20;

    sget-object v3, LP20;->FAIL_UNAUTHORIZED:LP20;

    const/4 v7, 0x6

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    iget-object v6, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v2 .. v8}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v7, v2

    goto :goto_11

    :cond_20
    new-instance v3, LO20;

    sget-object v4, LP20;->FAIL_RETRY:LP20;

    const/4 v8, 0x6

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    iget-object v7, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v3 .. v9}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v7, v3

    :goto_11
    return-object v7
.end method

.method public final e(LA22;Ljava/lang/String;)V
    .locals 5

    iget-object v0, p0, LYF1;->d:Ly22;

    invoke-virtual {v0, p2}, Lc11;->e(Ljava/lang/String;)LQ01;

    move-result-object v0

    check-cast v0, Lx22;

    iget-object p1, p1, LA22;->e:Ljava/lang/Integer;

    if-eqz v0, :cond_5

    if-nez p1, :cond_0

    goto :goto_3

    :cond_0
    sget-object v1, LK22;->Companion:LK22$a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LK22$a;->a(Ljava/lang/Integer;)LK22;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_0

    :cond_1
    move p1, v2

    :goto_0
    const/4 v1, 0x0

    if-nez p1, :cond_2

    iput-boolean v2, v0, Lx22;->e:Z

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, Lx22;->getRemoteDisableClearedByUser()Z

    move-result v2

    if-eqz v2, :cond_3

    const-string p1, "RefreshUserOperationExecutor: keeping an opt-in over a stale remote disable report"

    invoke-static {p1, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_3
    :goto_1
    invoke-virtual {v0}, Lx22;->getRemoteDisabledReason()I

    move-result v2

    if-eq v2, p1, :cond_5

    const-string v2, " for push subscription "

    if-eqz p1, :cond_4

    const-string v3, "RefreshUserOperationExecutor: recording remote disable "

    invoke-static {p1, v3, v2, p2}, LxM;->c(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    goto :goto_2

    :cond_4
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "RefreshUserOperationExecutor: clearing remote disable "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lx22;->getRemoteDisabledReason()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    :goto_2
    invoke-static {p2, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    const-string p2, "NORMAL"

    const/16 v1, 0x8

    const-string v2, "remoteDisabledReason"

    invoke-static {v0, v2, p1, p2, v1}, LQ01;->B(LQ01;Ljava/lang/String;ILjava/lang/String;I)V

    :cond_5
    :goto_3
    return-void
.end method
