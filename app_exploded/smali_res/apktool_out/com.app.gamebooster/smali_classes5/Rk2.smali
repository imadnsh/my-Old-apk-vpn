.class public final LRk2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LCo0;

.field public final b:LYn0;

.field public final c:LeR1;

.field public final d:Ljm0;

.field public final e:LLq0;

.field public final f:Lqt1;

.field public final g:Ly22;

.field public final h:LoD;

.field public final i:Laf1;

.field public final j:Ljava/lang/String;

.field public final k:Ljava/lang/String;

.field public final l:Lcom/onesignal/common/AndroidUtils;

.field public final m:Lte0;


# direct methods
.method public constructor <init>(LCo0;LYn0;LeR1;Ljm0;LLq0;Lqt1;Ly22;LoD;Laf1;Ljava/lang/String;Ljava/lang/String;Lcom/onesignal/common/AndroidUtils;Lte0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LCo0;",
            "LYn0;",
            "LeR1;",
            "Ljm0;",
            "LLq0;",
            "Lqt1;",
            "Ly22;",
            "LoD;",
            "Laf1;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/onesignal/common/AndroidUtils;",
            "Lte0;",
            ")V"
        }
    .end annotation

    const-string v0, "preferencesService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "operationRepo"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "services"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "idManager"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "identityModelStore"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "propertiesModelStore"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "subscriptionModelStore"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configModel"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "oneSignalUtils"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "androidUtils"

    invoke-static {p12, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appContextProvider"

    invoke-static {p13, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LRk2;->a:LCo0;

    .line 3
    iput-object p2, p0, LRk2;->b:LYn0;

    .line 4
    iput-object p3, p0, LRk2;->c:LeR1;

    .line 5
    iput-object p4, p0, LRk2;->d:Ljm0;

    .line 6
    iput-object p5, p0, LRk2;->e:LLq0;

    .line 7
    iput-object p6, p0, LRk2;->f:Lqt1;

    .line 8
    iput-object p7, p0, LRk2;->g:Ly22;

    .line 9
    iput-object p8, p0, LRk2;->h:LoD;

    .line 10
    iput-object p9, p0, LRk2;->i:Laf1;

    .line 11
    iput-object p10, p0, LRk2;->j:Ljava/lang/String;

    .line 12
    iput-object p11, p0, LRk2;->k:Ljava/lang/String;

    .line 13
    iput-object p12, p0, LRk2;->l:Lcom/onesignal/common/AndroidUtils;

    .line 14
    iput-object p13, p0, LRk2;->m:Lte0;

    return-void
.end method

.method public synthetic constructor <init>(LCo0;LYn0;LeR1;Ljm0;LLq0;Lqt1;Ly22;LoD;Laf1;Ljava/lang/String;Ljava/lang/String;Lcom/onesignal/common/AndroidUtils;Lte0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 16

    move/from16 v0, p14

    and-int/lit8 v1, v0, 0x8

    if-eqz v1, :cond_0

    .line 15
    sget-object v1, Ljm0;->a:Ljm0;

    move-object v6, v1

    goto :goto_0

    :cond_0
    move-object/from16 v6, p4

    :goto_0
    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_1

    .line 16
    sget-object v1, Laf1;->a:Laf1;

    move-object v11, v1

    goto :goto_1

    :cond_1
    move-object/from16 v11, p9

    :goto_1
    and-int/lit16 v1, v0, 0x200

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    move-object v12, v2

    goto :goto_2

    :cond_2
    move-object/from16 v12, p10

    :goto_2
    and-int/lit16 v1, v0, 0x400

    if-eqz v1, :cond_3

    move-object v13, v2

    goto :goto_3

    :cond_3
    move-object/from16 v13, p11

    :goto_3
    and-int/lit16 v0, v0, 0x800

    if-eqz v0, :cond_4

    .line 17
    sget-object v0, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    move-object v14, v0

    :goto_4
    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    move-object/from16 v5, p3

    move-object/from16 v7, p5

    move-object/from16 v8, p6

    move-object/from16 v9, p7

    move-object/from16 v10, p8

    move-object/from16 v15, p13

    goto :goto_5

    :cond_4
    move-object/from16 v14, p12

    goto :goto_4

    .line 18
    :goto_5
    invoke-direct/range {v2 .. v15}, LRk2;-><init>(LCo0;LYn0;LeR1;Ljm0;LLq0;Lqt1;Ly22;LoD;Laf1;Ljava/lang/String;Ljava/lang/String;Lcom/onesignal/common/AndroidUtils;Lte0;)V

    return-void
.end method

.method public static a(LRk2;ZLgT0;I)V
    .locals 9

    and-int/lit8 v0, p3, 0x1

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move p1, v1

    :cond_0
    and-int/lit8 p3, p3, 0x2

    const/4 v0, 0x0

    if-eqz p3, :cond_1

    move-object p2, v0

    :cond_1
    const-string p3, "createAndSwitchToNewUser()"

    invoke-static {p3, v0}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object p3, p0, LRk2;->d:Ljm0;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljm0;->a()Ljava/lang/String;

    move-result-object p3

    new-instance v2, LKq0;

    invoke-direct {v2}, LKq0;-><init>()V

    const-string v3, "value"

    invoke-static {p3, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onesignal_id"

    const/16 v4, 0xc

    invoke-static {v2, v3, p3, v4}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    new-instance v3, Lpt1;

    invoke-direct {v3}, Lpt1;-><init>()V

    const-string v5, "onesignalId"

    invoke-static {v3, v5, p3, v4}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    if-eqz p2, :cond_2

    invoke-virtual {p2, v2, v3}, LgT0;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iget-object p3, p0, LRk2;->g:Ly22;

    invoke-virtual {p3}, Lc11;->f()Ljava/util/Collection;

    move-result-object p3

    check-cast p3, Ljava/lang/Iterable;

    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_3
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Lx22;

    invoke-virtual {v6}, LQ01;->getId()Ljava/lang/String;

    move-result-object v6

    iget-object v7, p0, LRk2;->h:LoD;

    invoke-virtual {v7}, LoD;->getPushSubscriptionId()Ljava/lang/String;

    move-result-object v7

    invoke-static {v6, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    goto :goto_0

    :cond_4
    move-object v5, v0

    :goto_0
    check-cast v5, Lx22;

    new-instance p3, Lx22;

    invoke-direct {p3}, Lx22;-><init>()V

    if-eqz v5, :cond_5

    invoke-virtual {v5}, LQ01;->getId()Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_6

    :cond_5
    iget-object v6, p0, LRk2;->d:Ljm0;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljm0;->a()Ljava/lang/String;

    move-result-object v6

    :cond_6
    invoke-virtual {p3, v6}, LQ01;->z(Ljava/lang/String;)V

    sget-object v6, LL22;->PUSH:LL22;

    invoke-virtual {p3, v6}, Lx22;->T(LL22;)V

    if-eqz v5, :cond_7

    invoke-virtual {v5}, Lx22;->getOptedIn()Z

    move-result v6

    goto :goto_1

    :cond_7
    const/4 v6, 0x1

    :goto_1
    invoke-virtual {p3, v6}, Lx22;->P(Z)V

    const-string v6, ""

    if-eqz v5, :cond_8

    invoke-virtual {v5}, Lx22;->getAddress()Ljava/lang/String;

    move-result-object v7

    if-nez v7, :cond_9

    :cond_8
    move-object v7, v6

    :cond_9
    const-string v8, "address"

    invoke-static {p3, v8, v7, v4}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    if-eqz v5, :cond_a

    invoke-virtual {v5}, Lx22;->getStatus()LK22;

    move-result-object v7

    if-nez v7, :cond_b

    :cond_a
    sget-object v7, LK22;->NO_PERMISSION:LK22;

    :cond_b
    invoke-virtual {p3, v7}, Lx22;->S(LK22;)V

    if-eqz v5, :cond_c

    invoke-virtual {v5}, Lx22;->getRemoteDisabledReason()I

    move-result v7

    goto :goto_2

    :cond_c
    move v7, v1

    :goto_2
    const-string v8, "remoteDisabledReason"

    invoke-static {p3, v8, v7, v0, v4}, LQ01;->B(LQ01;Ljava/lang/String;ILjava/lang/String;I)V

    if-eqz v5, :cond_d

    invoke-virtual {v5}, Lx22;->getRemoteDisableClearedByUser()Z

    move-result v1

    :cond_d
    iput-boolean v1, p3, Lx22;->e:Z

    iget-object v0, p0, LRk2;->i:Laf1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Laf1;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Lx22;->R(Ljava/lang/String;)V

    iget-object v0, p0, LRk2;->k:Ljava/lang/String;

    if-nez v0, :cond_e

    move-object v0, v6

    :cond_e
    invoke-virtual {p3, v0}, Lx22;->O(Ljava/lang/String;)V

    iget-object v0, p0, LRk2;->j:Ljava/lang/String;

    if-nez v0, :cond_f

    move-object v0, v6

    :cond_f
    invoke-virtual {p3, v0}, Lx22;->N(Ljava/lang/String;)V

    iget-object v0, p0, LRk2;->l:Lcom/onesignal/common/AndroidUtils;

    iget-object v1, p0, LRk2;->m:Lte0;

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Lcom/onesignal/common/AndroidUtils;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_10

    goto :goto_3

    :cond_10
    move-object v6, v0

    :goto_3
    invoke-virtual {p3, v6}, Lx22;->L(Ljava/lang/String;)V

    iget-object v0, p0, LRk2;->h:LoD;

    invoke-virtual {p3}, LQ01;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LoD;->L(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p3, p0, LRk2;->g:Ly22;

    const-string v0, "NO_PROPOGATE"

    invoke-virtual {p3, v0}, Lc11;->c(Ljava/lang/String;)V

    iget-object p3, p0, LRk2;->e:LLq0;

    const-string v1, "NORMAL"

    invoke-virtual {p3, v2, v1}, LmV1;->b(LQ01;Ljava/lang/String;)V

    iget-object p3, p0, LRk2;->f:Lqt1;

    invoke-virtual {p3, v3, v1}, LmV1;->b(LQ01;Ljava/lang/String;)V

    if-eqz p1, :cond_11

    iget-object p0, p0, LRk2;->g:Ly22;

    invoke-virtual {p0, v0, p2}, Ly22;->m(Ljava/lang/String;Ljava/util/ArrayList;)V

    return-void

    :cond_11
    iget-object p0, p0, LRk2;->g:Ly22;

    invoke-virtual {p0, v1, p2}, Ly22;->m(Ljava/lang/String;Ljava/util/ArrayList;)V

    return-void
.end method


# virtual methods
.method public final b(Z)V
    .locals 17

    move-object/from16 v0, p0

    const-string v1, "<this>"

    const/4 v2, 0x0

    iget-object v3, v0, LRk2;->e:LLq0;

    if-nez p1, :cond_1

    invoke-static {v3, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v4

    check-cast v4, LKq0;

    const-string v5, "onesignal_id"

    iget-object v4, v4, LQ01;->c:Ljava/util/Map;

    invoke-interface {v4, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "initWithContext: using cached user "

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v3

    check-cast v3, LKq0;

    invoke-virtual {v3}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_1
    :goto_0
    iget-object v4, v0, LRk2;->a:LCo0;

    invoke-static {v4, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "GT_PLAYER_ID"

    invoke-static {v1, v4}, LGa2;->S(Ljava/lang/String;LCo0;)Ljava/lang/String;

    move-result-object v5

    iget-object v6, v0, LRk2;->h:LoD;

    iget-object v7, v0, LRk2;->b:LYn0;

    const/4 v8, 0x0

    if-nez v5, :cond_2

    const-string v1, "initWithContext: creating new device-scoped user"

    invoke-static {v1, v2}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v1, 0x3

    invoke-static {v0, v8, v2, v1}, LRk2;->a(LRk2;ZLgT0;I)V

    new-instance v9, LoT0;

    invoke-virtual {v6}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LKq0;

    invoke-virtual {v1}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LKq0;

    invoke-virtual {v1}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v12

    const/16 v14, 0x8

    const/4 v15, 0x0

    const/4 v13, 0x0

    invoke-direct/range {v9 .. v15}, LoT0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-static {v7, v9}, LH02;->u(LYn0;LSf1;)V

    return-void

    :cond_2
    const-string v9, "initWithContext: creating user linked to subscription "

    invoke-virtual {v9, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v2}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    const-string v9, "ONESIGNAL_USERSTATE_SYNCVALYES_CURRENT_STATE"

    invoke-static {v9, v4}, LGa2;->S(Ljava/lang/String;LCo0;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_e

    new-instance v10, Lorg/json/JSONObject;

    invoke-direct {v10, v9}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    iget-object v9, v0, LRk2;->c:LeR1;

    const-class v11, LWl0;

    invoke-virtual {v9, v11}, LeR1;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LWl0;

    check-cast v9, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v9, v9, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    const-string v11, "configModel"

    invoke-static {v6, v11}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "subscriptionModelStore"

    iget-object v12, v0, LRk2;->g:Ly22;

    invoke-static {v12, v11}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "notification_types"

    invoke-static {v11, v10}, LLV1;->c0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Integer;

    move-result-object v11

    new-instance v13, Lx22;

    invoke-direct {v13}, Lx22;-><init>()V

    invoke-virtual {v13, v5}, LQ01;->z(Ljava/lang/String;)V

    sget-object v14, LL22;->PUSH:LL22;

    invoke-virtual {v13, v14}, Lx22;->T(LL22;)V

    sget-object v14, LK22;->NO_PERMISSION:LK22;

    invoke-virtual {v14}, LK22;->b()I

    move-result v14

    if-nez v11, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v8

    if-eq v8, v14, :cond_5

    :goto_1
    sget-object v8, LK22;->UNSUBSCRIBE:LK22;

    invoke-virtual {v8}, LK22;->b()I

    move-result v8

    if-nez v11, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v14

    if-eq v14, v8, :cond_5

    :goto_2
    const/4 v8, 0x1

    goto :goto_3

    :cond_5
    const/4 v8, 0x0

    :goto_3
    invoke-virtual {v13, v8}, Lx22;->P(Z)V

    const-string v8, "identifier"

    invoke-static {v8, v10}, LLV1;->f0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v8

    const-string v10, ""

    if-nez v8, :cond_6

    move-object v8, v10

    :cond_6
    const-string v14, "address"

    const/16 v15, 0xc

    invoke-static {v13, v14, v8, v15}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    if-eqz v11, :cond_a

    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    move-result v8

    sget-object v11, LK22;->Companion:LK22$a;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LK22;->values()[LK22;

    move-result-object v11

    array-length v14, v11

    const/4 v15, 0x0

    :goto_4
    if-ge v15, v14, :cond_8

    aget-object v16, v11, v15

    invoke-virtual/range {v16 .. v16}, LK22;->b()I

    move-result v2

    if-ne v2, v8, :cond_7

    goto :goto_5

    :cond_7
    add-int/lit8 v15, v15, 0x1

    const/4 v2, 0x0

    goto :goto_4

    :cond_8
    const/16 v16, 0x0

    :goto_5
    if-nez v16, :cond_9

    goto :goto_7

    :cond_9
    :goto_6
    move-object/from16 v2, v16

    goto :goto_8

    :cond_a
    :goto_7
    sget-object v16, LK22;->SUBSCRIBED:LK22;

    goto :goto_6

    :goto_8
    invoke-virtual {v13, v2}, Lx22;->S(LK22;)V

    sget-object v2, Laf1;->a:Laf1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Laf1;->a()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v13, v2}, Lx22;->R(Ljava/lang/String;)V

    iget-object v2, v0, LRk2;->k:Ljava/lang/String;

    if-nez v2, :cond_b

    move-object v2, v10

    :cond_b
    invoke-virtual {v13, v2}, Lx22;->O(Ljava/lang/String;)V

    iget-object v2, v0, LRk2;->j:Ljava/lang/String;

    if-nez v2, :cond_c

    move-object v2, v10

    :cond_c
    invoke-virtual {v13, v2}, Lx22;->N(Ljava/lang/String;)V

    sget-object v2, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, Lcom/onesignal/common/AndroidUtils;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_d

    goto :goto_9

    :cond_d
    move-object v10, v2

    :goto_9
    invoke-virtual {v13, v10}, Lx22;->L(Ljava/lang/String;)V

    invoke-virtual {v6, v5}, LoD;->L(Ljava/lang/String;)V

    const-string v2, "NO_PROPOGATE"

    invoke-virtual {v12, v13, v2}, Lc11;->a(LQ01;Ljava/lang/String;)V

    const/4 v8, 0x1

    goto :goto_a

    :cond_e
    const/4 v8, 0x0

    :goto_a
    const/4 v2, 0x2

    const/4 v9, 0x0

    invoke-static {v0, v8, v9, v2}, LRk2;->a(LRk2;ZLgT0;I)V

    new-instance v2, LkT0;

    invoke-virtual {v6}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v8

    check-cast v8, LKq0;

    invoke-virtual {v8}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v3

    check-cast v3, LKq0;

    invoke-virtual {v3}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v6, v8, v3, v5}, LkT0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v7, v2}, LH02;->u(LYn0;LSf1;)V

    const-string v2, "OneSignal"

    check-cast v4, Llr1;

    const/4 v9, 0x0

    invoke-virtual {v4, v9, v2, v1}, Llr1;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
