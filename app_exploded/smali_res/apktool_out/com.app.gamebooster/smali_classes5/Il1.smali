.class public final LIl1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldo0;


# instance fields
.field public final a:Lym0;


# direct methods
.method public constructor <init>(Lym0;)V
    .locals 1

    const-string v0, "_http"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LIl1;->a:Lym0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 31

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    instance-of v4, v3, Lzl1;

    if-eqz v4, :cond_0

    move-object v4, v3

    check-cast v4, Lzl1;

    iget v5, v4, Lzl1;->i:I

    const/high16 v6, -0x80000000

    and-int v7, v5, v6

    if-eqz v7, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, Lzl1;->i:I

    goto :goto_0

    :cond_0
    new-instance v4, Lzl1;

    invoke-direct {v4, v1, v3}, Lzl1;-><init>(LIl1;LyF;)V

    :goto_0
    iget-object v3, v4, Lzl1;->g:Ljava/lang/Object;

    sget-object v5, LTG;->a:LTG;

    iget v6, v4, Lzl1;->i:I

    const/4 v7, 0x1

    if-eqz v6, :cond_2

    if-ne v6, v7, :cond_1

    iget-object v0, v4, Lzl1;->f:LIl1;

    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    sget-object v3, LfS0;->DEBUG:LfS0;

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v8, "ParamsBackendService.fetchParams(appId: "

    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, ", subscriptionId: "

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v8, 0x29

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v3, v6}, LPS0;->d(LfS0;Ljava/lang/String;)V

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v6, "apps/"

    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "/android_params.js"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    if-eqz v2, :cond_3

    sget-object v3, Ljm0;->a:Ljm0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Ljm0;->b(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_3

    const-string v3, "?player_id="

    invoke-static {v0, v3, v2}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_3
    new-instance v8, LAg1;

    const/16 v14, 0x1e

    const/4 v15, 0x0

    const-string v9, "CACHE_KEY_REMOTE_PARAMS"

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    invoke-direct/range {v8 .. v15}, LAg1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v1, v4, Lzl1;->f:LIl1;

    iput v7, v4, Lzl1;->i:I

    iget-object v2, v1, LIl1;->a:Lym0;

    check-cast v2, Ltl0;

    invoke-virtual {v2, v0, v8, v4}, Ltl0;->d(Ljava/lang/String;LAg1;LAF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v5, :cond_4

    return-object v5

    :cond_4
    move-object v0, v1

    :goto_1
    check-cast v3, LBl0;

    invoke-virtual {v3}, LBl0;->a()Z

    move-result v2

    iget-object v4, v3, LBl0;->c:Ljava/lang/Integer;

    iget-object v5, v3, LBl0;->b:Ljava/lang/String;

    iget v3, v3, LBl0;->a:I

    if-eqz v2, :cond_9

    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    if-nez v5, :cond_5

    const-string v6, ""

    goto :goto_2

    :catch_0
    move-exception v0

    goto/16 :goto_5

    :cond_5
    move-object v6, v5

    :goto_2
    invoke-direct {v2, v6}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    new-instance v3, LYE1;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    new-instance v4, LAl1;

    invoke-direct {v4, v3, v0}, LAl1;-><init>(LYE1;LIl1;)V

    const-string v0, "outcomes"

    invoke-static {v2, v0, v4}, LLV1;->t(Lorg/json/JSONObject;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    new-instance v0, LYE1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v4, LBl1;

    invoke-direct {v4, v0}, LBl1;-><init>(LYE1;)V

    const-string v5, "fcm"

    invoke-static {v2, v5, v4}, LLV1;->t(Lorg/json/JSONObject;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    new-instance v4, LYE1;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    new-instance v5, LCl1;

    invoke-direct {v5, v4}, LCl1;-><init>(LYE1;)V

    const-string v6, "logging_config"

    invoke-static {v2, v6, v5}, LLV1;->t(Lorg/json/JSONObject;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    new-instance v7, LJl1;

    const-string v5, "android_sender_id"

    invoke-static {v5, v2}, LLV1;->f0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v8

    const-string v5, "enterp"

    invoke-static {v5, v2}, LLV1;->a0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Boolean;

    move-result-object v9

    const-string v5, "jwt_required"

    invoke-static {v5, v2}, LLV1;->a0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Boolean;

    move-result-object v10

    const-string v5, "chnl_lst"

    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v11

    const-string v5, "fba"

    invoke-static {v5, v2}, LLV1;->a0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Boolean;

    move-result-object v12

    const-string v5, "restore_ttl_filter"

    invoke-static {v5, v2}, LLV1;->a0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Boolean;

    move-result-object v13

    const-string v5, "clear_group_on_summary_click"

    invoke-static {v5, v2}, LLV1;->a0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Boolean;

    move-result-object v14

    const-string v5, "receive_receipts_enable"

    invoke-static {v5, v2}, LLV1;->a0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Boolean;

    move-result-object v15

    const-string v5, "disable_gms_missing_prompt"

    invoke-static {v5, v2}, LLV1;->a0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Boolean;

    move-result-object v16

    const-string v5, "unsubscribe_on_notifications_disabled"

    invoke-static {v5, v2}, LLV1;->a0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Boolean;

    move-result-object v17

    const-string v5, "location_shared"

    invoke-static {v5, v2}, LLV1;->a0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Boolean;

    move-result-object v18

    const-string v5, "requires_user_privacy_consent"

    invoke-static {v5, v2}, LLV1;->a0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Boolean;

    move-result-object v19

    const-string v5, "oprepo_execution_interval"

    invoke-static {v5, v2}, LLV1;->e0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Long;

    move-result-object v20

    iget-object v2, v3, LYE1;->a:Ljava/lang/Object;

    check-cast v2, Lov0;

    if-nez v2, :cond_6

    new-instance v21, Lov0;

    const/16 v29, 0x7f

    const/16 v30, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    invoke-direct/range {v21 .. v30}, Lov0;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_3

    :cond_6
    move-object/from16 v21, v2

    :goto_3
    iget-object v0, v0, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Lu50;

    if-nez v0, :cond_7

    new-instance v22, Lu50;

    const/16 v26, 0x7

    const/16 v27, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    invoke-direct/range {v22 .. v27}, Lu50;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_4

    :cond_7
    move-object/from16 v22, v0

    :goto_4
    iget-object v0, v4, LYE1;->a:Ljava/lang/Object;

    check-cast v0, LGG1;

    if-nez v0, :cond_8

    new-instance v0, LGG1;

    const/4 v2, 0x0

    const/4 v3, 0x3

    const/4 v4, 0x0

    invoke-direct {v0, v4, v2, v3, v4}, LGG1;-><init>(LfS0;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    :cond_8
    move-object/from16 v23, v0

    invoke-direct/range {v7 .. v23}, LJl1;-><init>(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lorg/json/JSONArray;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Lov0;Lu50;LGG1;)V

    return-object v7

    :goto_5
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v6, "ParamsBackendService.fetchParams: malformed (non-JSON) response payload, will retry. status="

    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Lcom/onesignal/common/exceptions/BackendException;

    invoke-direct {v0, v3, v5, v4}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    throw v0

    :cond_9
    new-instance v0, Lcom/onesignal/common/exceptions/BackendException;

    invoke-direct {v0, v3, v5, v4}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    throw v0
.end method
