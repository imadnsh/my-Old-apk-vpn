.class public final LrD;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public g:I

.field public h:I

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:LqD;


# direct methods
.method public constructor <init>(Ljava/lang/String;LqD;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LqD;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LrD;->i:Ljava/lang/String;

    iput-object p2, p0, LrD;->j:LqD;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, LrD;

    iget-object v1, p0, LrD;->i:Ljava/lang/String;

    iget-object v2, p0, LrD;->j:LqD;

    invoke-direct {v0, v1, v2, p1}, LrD;-><init>(Ljava/lang/String;LqD;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LrD;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LrD;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LrD;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v1, p0

    const-string v2, "appId"

    const-string v3, "value"

    sget-object v4, LTG;->a:LTG;

    iget v0, v1, LrD;->h:I

    sget-object v5, LTi2;->a:LTi2;

    iget-object v6, v1, LrD;->i:Ljava/lang/String;

    iget-object v8, v1, LrD;->j:LqD;

    const/4 v9, 0x2

    const/4 v10, 0x1

    const/4 v11, 0x0

    if-eqz v0, :cond_2

    if-eq v0, v10, :cond_1

    if-ne v0, v9, :cond_0

    iget v0, v1, LrD;->g:I

    iget v12, v1, LrD;->f:I

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move/from16 v16, v10

    move-object v10, v11

    const/4 v7, 0x0

    goto/16 :goto_9

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget v12, v1, LrD;->g:I

    iget v13, v1, LrD;->f:I

    :try_start_0
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_0 .. :try_end_0} :catch_0

    move-object/from16 v0, p1

    goto :goto_1

    :catch_0
    move-exception v0

    const/4 v7, 0x0

    goto/16 :goto_7

    :cond_2
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v12, "ConfigModelListener: fetching parameters for appId: "

    invoke-direct {v0, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v11}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v12, 0x0

    const/4 v13, 0x0

    :goto_0
    :try_start_1
    iget-object v0, v8, LqD;->b:Ldo0;

    iget-object v14, v8, LqD;->c:Lip0;

    check-cast v14, Lw22;

    iget-object v14, v14, Lw22;->e:Lq22;

    invoke-virtual {v14}, Lq22;->a()LGo0;

    move-result-object v14

    check-cast v14, Li22;

    invoke-virtual {v14}, Li22;->a()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v15

    if-nez v15, :cond_3

    move-object v14, v11

    :cond_3
    iput v13, v1, LrD;->f:I

    iput v12, v1, LrD;->g:I

    iput v10, v1, LrD;->h:I

    check-cast v0, LIl1;

    invoke-virtual {v0, v6, v14, v1}, LIl1;->a(Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_4

    goto/16 :goto_8

    :cond_4
    :goto_1
    check-cast v0, LJl1;

    new-instance v14, LoD;

    invoke-direct {v14}, LoD;-><init>()V

    iget-object v15, v8, LqD;->a:LpD;

    invoke-virtual {v15}, LmV1;->a()LQ01;

    move-result-object v15

    invoke-virtual {v14, v15, v11}, LQ01;->u(LQ01;Ljava/lang/String;)V

    const-string v15, "isInitializedWithRemote"

    const/16 v7, 0xc

    invoke-static {v14, v15, v10, v7}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    invoke-static {v6, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v14, v2, v6, v7}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    iget-object v15, v0, LJl1;->d:Lorg/json/JSONArray;

    const-string v9, "notificationChannels"

    if-eqz v15, :cond_5

    invoke-virtual {v15}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v15

    goto :goto_2

    :cond_5
    move-object v15, v11

    :goto_2
    invoke-static {v14, v9, v15, v11, v7}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    iget-object v9, v0, LJl1;->a:Ljava/lang/String;

    const-string v15, "googleProjectNumber"

    invoke-static {v14, v15, v9, v11, v7}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    const-string v9, "dashboardSenderAppId"

    invoke-static {v14, v9, v6, v11, v7}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-virtual {v14}, LoD;->getFcmParams()Lt50;

    move-result-object v9

    iget-object v15, v0, LJl1;->o:Lu50;

    iget-object v15, v15, Lu50;->a:Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v10, "projectId"

    invoke-static {v9, v10, v15, v11, v7}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-virtual {v14}, LoD;->getFcmParams()Lt50;

    move-result-object v9

    iget-object v10, v0, LJl1;->o:Lu50;

    iget-object v10, v10, Lu50;->b:Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9, v2, v10, v11, v7}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-virtual {v14}, LoD;->getFcmParams()Lt50;

    move-result-object v9

    iget-object v10, v0, LJl1;->o:Lu50;

    iget-object v10, v10, Lu50;->c:Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v15, "apiKey"

    invoke-static {v9, v15, v10, v11, v7}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v9, LND0;->Companion:LND0$a;

    iget-object v10, v0, LJl1;->c:Ljava/lang/Boolean;

    if-eqz v10, :cond_6

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto :goto_3

    :cond_6
    const/4 v10, 0x0

    :goto_3
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v10}, LND0$a;->a(Ljava/lang/Boolean;)LND0;

    move-result-object v9

    invoke-static {v9, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "useIdentityVerification"

    sget-object v15, LnD;->a:[I

    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    move-result v9

    aget v9, v15, v9

    const/4 v15, 0x1

    if-eq v9, v15, :cond_9

    const/4 v15, 0x2

    if-eq v9, v15, :cond_8

    const/4 v15, 0x3

    if-ne v9, v15, :cond_7

    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    goto :goto_4

    :cond_7
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_8
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto :goto_4

    :cond_9
    move-object v9, v11

    :goto_4
    invoke-static {v14, v10, v9}, LQ01;->G(LQ01;Ljava/lang/String;Ljava/lang/Boolean;)V

    iget-object v9, v0, LJl1;->b:Ljava/lang/Boolean;

    if-eqz v9, :cond_a

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    const-string v10, "enterprise"

    invoke-static {v14, v10, v9, v7}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    :cond_a
    iget-object v9, v0, LJl1;->e:Ljava/lang/Boolean;

    if-eqz v9, :cond_b

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    const-string v10, "firebaseAnalytics"

    invoke-static {v14, v10, v9, v7}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    :cond_b
    iget-object v9, v0, LJl1;->f:Ljava/lang/Boolean;

    if-eqz v9, :cond_c

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    const-string v10, "restoreTTLFilter"

    invoke-static {v14, v10, v9, v7}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    :cond_c
    iget-object v9, v0, LJl1;->g:Ljava/lang/Boolean;

    if-eqz v9, :cond_d

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    const-string v10, "clearGroupOnSummaryClick"

    invoke-static {v14, v10, v9, v7}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    :cond_d
    iget-object v9, v0, LJl1;->h:Ljava/lang/Boolean;

    if-eqz v9, :cond_e

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    const-string v10, "receiveReceiptEnabled"

    invoke-static {v14, v10, v9, v7}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    :cond_e
    iget-object v9, v0, LJl1;->i:Ljava/lang/Boolean;

    if-eqz v9, :cond_f

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    const-string v10, "disableGMSMissingPrompt"

    invoke-static {v14, v10, v9, v7}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    :cond_f
    iget-object v9, v0, LJl1;->j:Ljava/lang/Boolean;

    if-eqz v9, :cond_10

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    const-string v10, "unsubscribeWhenNotificationsDisabled"

    invoke-static {v14, v10, v9, v7}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    :cond_10
    iget-object v9, v0, LJl1;->k:Ljava/lang/Boolean;

    if-eqz v9, :cond_11

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    const-string v10, "locationShared"

    invoke-static {v14, v10, v9, v7}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    :cond_11
    iget-object v9, v0, LJl1;->l:Ljava/lang/Boolean;

    if-eqz v9, :cond_12

    const-string v10, "consentRequired"

    invoke-static {v14, v10, v9}, LQ01;->G(LQ01;Ljava/lang/String;Ljava/lang/Boolean;)V

    :cond_12
    iget-object v9, v0, LJl1;->m:Ljava/lang/Long;

    if-eqz v9, :cond_13

    invoke-virtual {v9}, Ljava/lang/Number;->longValue()J

    move-result-wide v9

    const-string v15, "opRepoExecutionInterval"

    invoke-static {v14, v15, v9, v10}, LQ01;->D(LQ01;Ljava/lang/String;J)V

    :cond_13
    iget-object v9, v0, LJl1;->n:Lov0;

    iget-object v9, v9, Lov0;->b:Ljava/lang/Integer;

    if-eqz v9, :cond_14

    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    move-result v9

    invoke-virtual {v14}, LoD;->getInfluenceParams()Lkv0;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v15, "notificationLimit"

    invoke-static {v10, v15, v9, v11, v7}, LQ01;->B(LQ01;Ljava/lang/String;ILjava/lang/String;I)V

    :cond_14
    iget-object v9, v0, LJl1;->n:Lov0;

    iget-object v9, v9, Lov0;->a:Ljava/lang/Integer;

    if-eqz v9, :cond_15

    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    move-result v9

    invoke-virtual {v14}, LoD;->getInfluenceParams()Lkv0;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v15, "indirectNotificationAttributionWindow"

    invoke-static {v10, v15, v9, v11, v7}, LQ01;->B(LQ01;Ljava/lang/String;ILjava/lang/String;I)V

    :cond_15
    iget-object v9, v0, LJl1;->n:Lov0;

    iget-object v9, v9, Lov0;->d:Ljava/lang/Integer;

    if-eqz v9, :cond_16

    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    move-result v9

    invoke-virtual {v14}, LoD;->getInfluenceParams()Lkv0;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v15, "iamLimit"

    invoke-static {v10, v15, v9, v11, v7}, LQ01;->B(LQ01;Ljava/lang/String;ILjava/lang/String;I)V

    :cond_16
    iget-object v9, v0, LJl1;->n:Lov0;

    iget-object v9, v9, Lov0;->c:Ljava/lang/Integer;

    if-eqz v9, :cond_17

    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    move-result v9

    invoke-virtual {v14}, LoD;->getInfluenceParams()Lkv0;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v15, "indirectIAMAttributionWindow"

    invoke-static {v10, v15, v9, v11, v7}, LQ01;->B(LQ01;Ljava/lang/String;ILjava/lang/String;I)V

    :cond_17
    iget-object v9, v0, LJl1;->n:Lov0;

    iget-object v9, v9, Lov0;->e:Ljava/lang/Boolean;

    if-eqz v9, :cond_18

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    invoke-virtual {v14}, LoD;->getInfluenceParams()Lkv0;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v15, "isDirectEnabled"

    invoke-static {v10, v15, v9, v7}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    :cond_18
    iget-object v9, v0, LJl1;->n:Lov0;

    iget-object v9, v9, Lov0;->f:Ljava/lang/Boolean;

    if-eqz v9, :cond_19

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    invoke-virtual {v14}, LoD;->getInfluenceParams()Lkv0;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v15, "isIndirectEnabled"

    invoke-static {v10, v15, v9, v7}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    :cond_19
    iget-object v9, v0, LJl1;->n:Lov0;

    iget-object v9, v9, Lov0;->g:Ljava/lang/Boolean;

    if-eqz v9, :cond_1a

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    invoke-virtual {v14}, LoD;->getInfluenceParams()Lkv0;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v15, "isUnattributedEnabled"

    invoke-static {v10, v15, v9, v7}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    :cond_1a
    invoke-virtual {v14}, LoD;->getRemoteLoggingParams()LFG1;

    move-result-object v9

    iget-object v10, v0, LJl1;->p:LGG1;

    iget-object v10, v10, LGG1;->a:LfS0;

    const-string v15, "logLevel"

    const-string v11, "NORMAL"

    if-eqz v10, :cond_1b

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v10}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v10
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_0

    :goto_5
    const/4 v7, 0x0

    goto :goto_6

    :cond_1b
    const/4 v10, 0x0

    goto :goto_5

    :goto_6
    :try_start_2
    invoke-virtual {v9, v15, v11, v10, v7}, LQ01;->E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Z)V

    invoke-virtual {v14}, LoD;->getRemoteLoggingParams()LFG1;

    move-result-object v9

    iget-object v0, v0, LJl1;->p:LGG1;

    iget-boolean v0, v0, LGG1;->b:Z

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v10, "isEnabled"

    const/16 v11, 0xc

    invoke-static {v9, v10, v0, v11}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    iget-object v0, v8, LqD;->a:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getSdkRemoteFeatureFlags()Ljava/util/List;

    move-result-object v0

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "sdkRemoteFeatureFlags"

    const/16 v11, 0xc

    invoke-static {v14, v9, v0, v11}, LQ01;->C(LQ01;Ljava/lang/String;Ljava/util/List;I)V

    iget-object v0, v8, LqD;->a:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getSdkRemoteFeatureFlagMetadata()Ljava/lang/String;

    move-result-object v0

    const-string v9, "sdkRemoteFeatureFlagMetadata"

    const/4 v10, 0x0

    const/16 v11, 0xc

    invoke-static {v14, v9, v0, v10, v11}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    iget-object v0, v8, LqD;->a:LpD;

    const-string v9, "HYDRATE"

    invoke-virtual {v0, v14, v9}, LmV1;->b(LQ01;Ljava/lang/String;)V
    :try_end_2
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_2 .. :try_end_2} :catch_1

    const/4 v9, 0x2

    const/4 v10, 0x0

    const/4 v12, 0x1

    const/16 v16, 0x1

    goto :goto_a

    :catch_1
    move-exception v0

    :goto_7
    iget v0, v0, Lcom/onesignal/common/exceptions/BackendException;->a:I

    const/16 v9, 0x193

    if-ne v0, v9, :cond_1c

    sget-object v0, LPS0;->a:LPS0;

    sget-object v0, LfS0;->FATAL:LfS0;

    const-string v2, "403 error getting OneSignal params, omitting further retries!"

    const/4 v10, 0x0

    invoke-static {v0, v2, v10}, LPS0;->e(LfS0;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v5

    :cond_1c
    mul-int/lit16 v0, v13, 0x2710

    add-int/lit16 v0, v0, 0x7530

    const v9, 0x15f90

    if-le v0, v9, :cond_1d

    move v0, v9

    :cond_1d
    new-instance v9, Ljava/lang/StringBuilder;

    const-string v10, "Failed to get Android parameters, trying again in "

    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    div-int/lit16 v10, v0, 0x3e8

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v10, " seconds."

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x0

    invoke-static {v9, v10}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    int-to-long v14, v0

    iput v13, v1, LrD;->f:I

    iput v12, v1, LrD;->g:I

    const/4 v9, 0x2

    iput v9, v1, LrD;->h:I

    invoke-static {v14, v15, v1}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_1e

    :goto_8
    return-object v4

    :cond_1e
    move v0, v12

    move v12, v13

    const/16 v16, 0x1

    :goto_9
    add-int/lit8 v12, v12, 0x1

    move v13, v12

    move v12, v0

    :goto_a
    if-eqz v12, :cond_1f

    return-object v5

    :cond_1f
    move-object v11, v10

    move/from16 v10, v16

    goto/16 :goto_0
.end method
