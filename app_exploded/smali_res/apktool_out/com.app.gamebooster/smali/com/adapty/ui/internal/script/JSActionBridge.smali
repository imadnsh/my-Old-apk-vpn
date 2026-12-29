.class public final Lcom/adapty/ui/internal/script/JSActionBridge;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ9\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\t2\"\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00060\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R(\u0010\u001c\u001a\u0004\u0018\u00010\u00162\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0018\u0010\u0019\"\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/adapty/ui/internal/script/JSActionBridge;",
        "",
        "LTi0;",
        "gson",
        "<init>",
        "(LTi0;)V",
        "LTi2;",
        "reset",
        "()V",
        "",
        "message",
        "onJsError",
        "(Ljava/lang/String;)V",
        "jsonString",
        "Lkotlin/Function3;",
        "onResult",
        "handleRpc",
        "(Ljava/lang/String;LHe0;)V",
        "LTi0;",
        "Lcom/adapty/ui/internal/script/ActionHandlerSubject;",
        "actionHandlerSubject",
        "Lcom/adapty/ui/internal/script/ActionHandlerSubject;",
        "Lcom/adapty/ui/internal/script/ActionHandler;",
        "value",
        "getActionHandler",
        "()Lcom/adapty/ui/internal/script/ActionHandler;",
        "setActionHandler",
        "(Lcom/adapty/ui/internal/script/ActionHandler;)V",
        "actionHandler",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

.field private final gson:LTi0;


# direct methods
.method public constructor <init>(LTi0;)V
    .locals 1

    const-string v0, "gson"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSActionBridge;->gson:LTi0;

    new-instance p1, Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    invoke-direct {p1}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    return-void
.end method


# virtual methods
.method public final getActionHandler()Lcom/adapty/ui/internal/script/ActionHandler;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->getHandler()Lcom/adapty/ui/internal/script/ActionHandler;

    move-result-object v0

    return-object v0
.end method

.method public final handleRpc(Ljava/lang/String;LHe0;)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LHe0;",
            ")V"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v0, p2

    const-string v3, "title"

    const-string v4, "params"

    const-string v5, "method \'"

    const-string v6, "jsonString"

    invoke-static {v2, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "onResult"

    invoke-static {v0, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    new-instance v6, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$type$1;

    invoke-direct {v6}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$type$1;-><init>()V

    invoke-virtual {v6}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v6

    iget-object v7, v1, Lcom/adapty/ui/internal/script/JSActionBridge;->gson:LTi0;

    invoke-virtual {v7, v2, v6}, LTi0;->e(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v6

    const-string v7, "gson.fromJson(jsonString, type)"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Ljava/util/Map;

    const-string v7, "method"

    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    instance-of v8, v7, Ljava/lang/String;

    if-eqz v8, :cond_0

    check-cast v7, Ljava/lang/String;

    goto :goto_0

    :catch_0
    move-exception v0

    goto/16 :goto_45

    :cond_0
    const/4 v7, 0x0

    :goto_0
    if-nez v7, :cond_1

    goto/16 :goto_44

    :cond_1
    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    instance-of v10, v8, Ljava/util/Map;

    if-eqz v10, :cond_2

    check-cast v8, Ljava/util/Map;

    goto :goto_1

    :cond_2
    const/4 v8, 0x0

    :goto_1
    if-nez v8, :cond_3

    sget-object v8, Lt00;->a:Lt00;

    :cond_3
    const-string v10, "promiseId"

    invoke-interface {v6, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    instance-of v11, v10, Ljava/lang/String;

    if-eqz v11, :cond_4

    check-cast v10, Ljava/lang/String;

    goto :goto_2

    :cond_4
    const/4 v10, 0x0

    :goto_2
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    move-result v11
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string v12, "openIn"

    const-string v13, "id"

    const-string v14, "transitionId"

    const-string v15, "default"

    const-string v9, "navigatorId"

    move/from16 v16, v11

    const-string v11, "instanceId"

    move-object/from16 v17, v15

    const-string v15, "paywallId"

    const-string v2, "productId"

    const-string v0, "__callback_id__"

    sparse-switch v16, :sswitch_data_0

    goto/16 :goto_43

    :sswitch_0
    :try_start_1
    const-string v0, "SDK.closeScreen"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    goto/16 :goto_43

    :cond_5
    invoke-interface {v8, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_6

    check-cast v0, Ljava/lang/String;

    goto :goto_3

    :cond_6
    const/4 v0, 0x0

    :goto_3
    if-nez v0, :cond_7

    move-object/from16 v15, v17

    goto :goto_4

    :cond_7
    move-object v15, v0

    :goto_4
    invoke-interface {v8, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_8

    move-object v9, v0

    check-cast v9, Ljava/lang/String;

    goto :goto_5

    :cond_8
    const/4 v9, 0x0

    :goto_5
    if-nez v9, :cond_9

    const-string v9, "on_disappear"

    :cond_9
    iget-object v0, v1, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    new-instance v2, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$10;

    invoke-direct {v2, v15, v9}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$10;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->execute(Lkotlin/jvm/functions/Function1;)V

    return-void

    :sswitch_1
    const-string v0, "SDK.onSelectProduct"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    goto/16 :goto_43

    :cond_a
    invoke-interface {v8, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_b

    check-cast v0, Ljava/lang/String;

    goto :goto_6

    :cond_b
    const/4 v0, 0x0

    :goto_6
    if-nez v0, :cond_c

    goto/16 :goto_44

    :cond_c
    invoke-interface {v8, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Ljava/lang/String;

    if-eqz v3, :cond_d

    move-object v9, v2

    check-cast v9, Ljava/lang/String;

    goto :goto_7

    :cond_d
    const/4 v9, 0x0

    :goto_7
    iget-object v2, v1, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    new-instance v3, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$8;

    invoke-direct {v3, v0, v9}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$8;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->execute(Lkotlin/jvm/functions/Function1;)V

    return-void

    :sswitch_2
    const-string v2, "SDK.restorePurchases"

    invoke-virtual {v7, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_e

    goto/16 :goto_43

    :cond_e
    invoke-interface {v8, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_f

    move-object v9, v0

    check-cast v9, Ljava/lang/String;

    goto :goto_8

    :cond_f
    const/4 v9, 0x0

    :goto_8
    iget-object v0, v1, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    new-instance v2, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$6;

    invoke-direct {v2, v9}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$6;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->execute(Lkotlin/jvm/functions/Function1;)V

    return-void

    :sswitch_3
    const-string v0, "SDK.showAppRate"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_10

    goto/16 :goto_43

    :cond_10
    iget-object v0, v1, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    sget-object v2, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$16;->INSTANCE:Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$16;

    invoke-virtual {v0, v2}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->execute(Lkotlin/jvm/functions/Function1;)V

    return-void

    :sswitch_4
    const-string v2, "SDK.showAlertDialog"

    invoke-virtual {v7, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_11

    goto/16 :goto_43

    :cond_11
    invoke-interface {v8, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v4, v2, Ljava/lang/String;

    if-eqz v4, :cond_12

    check-cast v2, Ljava/lang/String;

    goto :goto_9

    :cond_12
    const/4 v2, 0x0

    :goto_9
    const-string v4, "message"

    invoke-interface {v8, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Ljava/lang/String;

    if-eqz v5, :cond_13

    check-cast v4, Ljava/lang/String;

    goto :goto_a

    :cond_13
    const/4 v4, 0x0

    :goto_a
    const-string v5, "actions"

    invoke-interface {v8, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    instance-of v6, v5, Ljava/util/List;

    if-eqz v6, :cond_14

    check-cast v5, Ljava/util/List;

    goto :goto_b

    :cond_14
    const/4 v5, 0x0

    :goto_b
    if-eqz v5, :cond_1e

    check-cast v5, Ljava/lang/Iterable;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_15
    :goto_c
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1f

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    instance-of v9, v7, Ljava/util/Map;

    if-eqz v9, :cond_16

    check-cast v7, Ljava/util/Map;

    goto :goto_d

    :cond_16
    const/4 v7, 0x0

    :goto_d
    if-nez v7, :cond_17

    const/4 v11, 0x0

    goto :goto_12

    :cond_17
    invoke-interface {v7, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    instance-of v10, v9, Ljava/lang/String;

    if-eqz v10, :cond_18

    check-cast v9, Ljava/lang/String;

    goto :goto_e

    :cond_18
    const/4 v9, 0x0

    :goto_e
    const-string v10, "style"

    invoke-interface {v7, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    instance-of v11, v10, Ljava/lang/String;

    if-eqz v11, :cond_19

    check-cast v10, Ljava/lang/String;

    goto :goto_f

    :cond_19
    const/4 v10, 0x0

    :goto_f
    const-string v11, "destructive"

    invoke-static {v10, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_1a

    sget-object v10, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction$Style;->DESTRUCTIVE:Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction$Style;

    goto :goto_10

    :cond_1a
    const-string v11, "cancel"

    invoke-static {v10, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_1b

    sget-object v10, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction$Style;->CANCEL:Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction$Style;

    goto :goto_10

    :cond_1b
    sget-object v10, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction$Style;->DEFAULT:Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction$Style;

    :goto_10
    const-string v11, "actionId"

    invoke-interface {v7, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    instance-of v11, v7, Ljava/lang/String;

    if-eqz v11, :cond_1c

    check-cast v7, Ljava/lang/String;

    goto :goto_11

    :cond_1c
    const/4 v7, 0x0

    :goto_11
    if-nez v7, :cond_1d

    move-object v7, v9

    :cond_1d
    new-instance v11, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;

    invoke-direct {v11, v9, v10, v7}, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;-><init>(Ljava/lang/String;Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction$Style;Ljava/lang/String;)V

    :goto_12
    if-eqz v11, :cond_15

    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_c

    :cond_1e
    sget-object v6, Ls00;->a:Ls00;

    :cond_1f
    invoke-interface {v8, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v3, v0, Ljava/lang/String;

    if-eqz v3, :cond_20

    move-object v9, v0

    check-cast v9, Ljava/lang/String;

    goto :goto_13

    :cond_20
    const/4 v9, 0x0

    :goto_13
    iget-object v0, v1, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    new-instance v3, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$17;

    invoke-direct {v3, v2, v4, v6, v9}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$17;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V

    invoke-virtual {v0, v3}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->execute(Lkotlin/jvm/functions/Function1;)V

    return-void

    :sswitch_5
    const-string v0, "SDK.moveScroll"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_21

    goto/16 :goto_43

    :cond_21
    invoke-interface {v8, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_22

    check-cast v0, Ljava/lang/String;

    goto :goto_14

    :cond_22
    const/4 v0, 0x0

    :goto_14
    if-nez v0, :cond_23

    goto/16 :goto_44

    :cond_23
    const-string v2, "kind"

    invoke-interface {v8, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Ljava/lang/String;

    if-eqz v3, :cond_24

    check-cast v2, Ljava/lang/String;

    goto :goto_15

    :cond_24
    const/4 v2, 0x0

    :goto_15
    if-nez v2, :cond_25

    goto/16 :goto_44

    :cond_25
    const-string v3, "value"

    invoke-interface {v8, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Ljava/lang/String;

    if-eqz v4, :cond_26

    move-object v9, v3

    check-cast v9, Ljava/lang/String;

    goto :goto_16

    :cond_26
    const/4 v9, 0x0

    :goto_16
    if-nez v9, :cond_27

    goto/16 :goto_44

    :cond_27
    iget-object v3, v1, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    new-instance v4, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$11;

    invoke-direct {v4, v0, v2, v9}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$11;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v3, v4}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->execute(Lkotlin/jvm/functions/Function1;)V

    return-void

    :sswitch_6
    const-string v2, "SDK.showRequestPermission"

    invoke-virtual {v7, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_28

    goto/16 :goto_43

    :cond_28
    const-string v2, "permission"

    invoke-interface {v8, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Ljava/lang/String;

    if-eqz v3, :cond_29

    check-cast v2, Ljava/lang/String;

    goto :goto_17

    :cond_29
    const/4 v2, 0x0

    :goto_17
    const-string v3, "customArgs"

    invoke-interface {v8, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Ljava/util/Map;

    if-eqz v4, :cond_2a

    check-cast v3, Ljava/util/Map;

    goto :goto_18

    :cond_2a
    const/4 v3, 0x0

    :goto_18
    if-eqz v3, :cond_2f

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_2b
    :goto_19
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2e

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    instance-of v7, v5, Ljava/lang/String;

    if-eqz v7, :cond_2c

    check-cast v5, Ljava/lang/String;

    goto :goto_1a

    :cond_2c
    const/4 v5, 0x0

    :goto_1a
    if-eqz v5, :cond_2d

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v6, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1b

    :cond_2d
    const/4 v7, 0x0

    :goto_1b
    if-eqz v7, :cond_2b

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_19

    :cond_2e
    invoke-static {v4}, LfW0;->t0(Ljava/util/ArrayList;)Ljava/util/Map;

    move-result-object v3

    goto :goto_1c

    :cond_2f
    const/4 v3, 0x0

    :goto_1c
    invoke-interface {v8, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v4, v0, Ljava/lang/String;

    if-eqz v4, :cond_30

    move-object v9, v0

    check-cast v9, Ljava/lang/String;

    goto :goto_1d

    :cond_30
    const/4 v9, 0x0

    :goto_1d
    iget-object v0, v1, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    new-instance v4, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$18;

    invoke-direct {v4, v2, v3, v9}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$18;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V

    invoke-virtual {v0, v4}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->execute(Lkotlin/jvm/functions/Function1;)V

    return-void

    :sswitch_7
    const-string v0, "SDK.changeFocus"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_31

    goto/16 :goto_43

    :cond_31
    invoke-interface {v8, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_32

    move-object v9, v0

    check-cast v9, Ljava/lang/String;

    goto :goto_1e

    :cond_32
    const/4 v9, 0x0

    :goto_1e
    iget-object v0, v1, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    new-instance v2, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$12;

    invoke-direct {v2, v9}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$12;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->execute(Lkotlin/jvm/functions/Function1;)V

    return-void

    :sswitch_8
    const-string v0, "SDK.sendAnalyticsEvent"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_33

    goto/16 :goto_43

    :cond_33
    const-string v0, "name"

    invoke-interface {v8, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_34

    move-object v9, v0

    check-cast v9, Ljava/lang/String;

    goto :goto_1f

    :cond_34
    const/4 v9, 0x0

    :goto_1f
    if-nez v9, :cond_35

    goto/16 :goto_44

    :cond_35
    iget-object v0, v1, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    new-instance v2, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$14;

    invoke-direct {v2, v9, v8}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$14;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    invoke-virtual {v0, v2}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->execute(Lkotlin/jvm/functions/Function1;)V

    return-void

    :sswitch_9
    const-string v0, "SDK.openUrl"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_36

    goto/16 :goto_43

    :cond_36
    const-string v0, "url"

    invoke-interface {v8, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_37

    check-cast v0, Ljava/lang/String;

    goto :goto_20

    :cond_37
    const/4 v0, 0x0

    :goto_20
    if-eqz v0, :cond_38

    new-instance v2, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$Url;

    invoke-direct {v2, v0}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$Url;-><init>(Ljava/lang/String;)V

    goto :goto_22

    :cond_38
    const-string v0, "stringId"

    invoke-interface {v8, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_39

    check-cast v0, Ljava/lang/String;

    goto :goto_21

    :cond_39
    const/4 v0, 0x0

    :goto_21
    if-eqz v0, :cond_6e

    new-instance v2, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;

    invoke-direct {v2, v0}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;-><init>(Ljava/lang/String;)V

    :goto_22
    invoke-interface {v8, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v3, v0, Ljava/lang/String;

    if-eqz v3, :cond_3a

    move-object v9, v0

    check-cast v9, Ljava/lang/String;

    goto :goto_23

    :cond_3a
    const/4 v9, 0x0

    :goto_23
    iget-object v0, v1, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    new-instance v3, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$2;

    invoke-direct {v3, v2, v9}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$2;-><init>(Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;Ljava/lang/String;)V

    invoke-virtual {v0, v3}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->execute(Lkotlin/jvm/functions/Function1;)V

    return-void

    :sswitch_a
    const-string v3, "SDK.webPurchaseProduct"

    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3b

    goto/16 :goto_43

    :cond_3b
    invoke-interface {v8, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Ljava/lang/String;

    if-eqz v3, :cond_3c

    check-cast v2, Ljava/lang/String;

    goto :goto_24

    :cond_3c
    const/4 v2, 0x0

    :goto_24
    if-nez v2, :cond_3d

    goto/16 :goto_44

    :cond_3d
    invoke-interface {v8, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Ljava/lang/String;

    if-eqz v4, :cond_3e

    check-cast v3, Ljava/lang/String;

    goto :goto_25

    :cond_3e
    const/4 v3, 0x0

    :goto_25
    invoke-interface {v8, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Ljava/lang/String;

    if-eqz v5, :cond_3f

    check-cast v4, Ljava/lang/String;

    goto :goto_26

    :cond_3f
    const/4 v4, 0x0

    :goto_26
    invoke-interface {v8, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v5, v0, Ljava/lang/String;

    if-eqz v5, :cond_40

    move-object v9, v0

    check-cast v9, Ljava/lang/String;

    goto :goto_27

    :cond_40
    const/4 v9, 0x0

    :goto_27
    iget-object v0, v1, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    new-instance v5, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$5;

    invoke-direct {v5, v2, v3, v4, v9}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$5;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v5}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->execute(Lkotlin/jvm/functions/Function1;)V

    return-void

    :sswitch_b
    const-string v3, "SDK.purchaseProduct"

    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_41

    goto/16 :goto_43

    :cond_41
    invoke-interface {v8, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Ljava/lang/String;

    if-eqz v3, :cond_42

    check-cast v2, Ljava/lang/String;

    goto :goto_28

    :cond_42
    const/4 v2, 0x0

    :goto_28
    if-nez v2, :cond_43

    goto/16 :goto_44

    :cond_43
    invoke-interface {v8, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Ljava/lang/String;

    if-eqz v4, :cond_44

    check-cast v3, Ljava/lang/String;

    goto :goto_29

    :cond_44
    const/4 v3, 0x0

    :goto_29
    invoke-interface {v8, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v4, v0, Ljava/lang/String;

    if-eqz v4, :cond_45

    move-object v9, v0

    check-cast v9, Ljava/lang/String;

    goto :goto_2a

    :cond_45
    const/4 v9, 0x0

    :goto_2a
    iget-object v0, v1, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    new-instance v4, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$4;

    invoke-direct {v4, v2, v3, v9}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$4;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v4}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->execute(Lkotlin/jvm/functions/Function1;)V

    return-void

    :sswitch_c
    const-string v0, "logMessageFromJS"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_46

    goto/16 :goto_43

    :cond_46
    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/util/List;

    if-eqz v2, :cond_47

    check-cast v0, Ljava/util/List;

    goto :goto_2b

    :cond_47
    const/4 v0, 0x0

    :goto_2b
    if-eqz v0, :cond_48

    const/4 v2, 0x0

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    goto :goto_2c

    :cond_48
    const/4 v2, 0x0

    :goto_2c
    instance-of v3, v2, Ljava/lang/String;

    if-eqz v3, :cond_49

    check-cast v2, Ljava/lang/String;

    goto :goto_2d

    :cond_49
    const/4 v2, 0x0

    :goto_2d
    if-eqz v0, :cond_4a

    const/4 v3, 0x1

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    goto :goto_2e

    :cond_4a
    const/4 v0, 0x0

    :goto_2e
    instance-of v3, v0, Ljava/lang/String;

    if-eqz v3, :cond_4b

    move-object v9, v0

    check-cast v9, Ljava/lang/String;

    goto :goto_2f

    :cond_4b
    const/4 v9, 0x0

    :goto_2f
    if-eqz v2, :cond_6e

    if-eqz v9, :cond_6e

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v9, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    const-string v3, "toLowerCase(...)"

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v3

    const v4, 0x3164ae

    if-eq v3, v4, :cond_50

    const v4, 0x379286

    if-eq v3, v4, :cond_4e

    const v4, 0x5c4d208

    if-eq v3, v4, :cond_4c

    goto :goto_30

    :cond_4c
    const-string v3, "error"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4d

    goto :goto_30

    :cond_4d
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    goto :goto_31

    :cond_4e
    const-string v3, "warn"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4f

    goto :goto_30

    :cond_4f
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    goto :goto_31

    :cond_50
    const-string v3, "info"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_51

    :goto_30
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    goto :goto_31

    :cond_51
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->INFO:Lcom/adapty/utils/AdaptyLogLevel;

    :goto_31
    new-instance v3, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$1;

    invoke-direct {v3, v2}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$1;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v3}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void

    :sswitch_d
    const-string v0, "SDK.openScreen"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_52

    goto/16 :goto_43

    :cond_52
    invoke-interface {v8, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_53

    check-cast v0, Ljava/lang/String;

    move-object v3, v0

    goto :goto_32

    :cond_53
    const/4 v3, 0x0

    :goto_32
    if-nez v3, :cond_54

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    sget-object v2, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$screenInstanceId$1$1;->INSTANCE:Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$screenInstanceId$1$1;

    invoke-static {v0, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void

    :cond_54
    const-string v0, "type"

    invoke-interface {v8, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_55

    check-cast v0, Ljava/lang/String;

    move-object v4, v0

    goto :goto_33

    :cond_55
    const/4 v4, 0x0

    :goto_33
    if-nez v4, :cond_56

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    sget-object v2, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$screenType$1$1;->INSTANCE:Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$screenType$1$1;

    invoke-static {v0, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void

    :cond_56
    const-string v0, "contextPath"

    invoke-interface {v8, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_57

    check-cast v0, Ljava/lang/String;

    move-object v5, v0

    goto :goto_34

    :cond_57
    const/4 v5, 0x0

    :goto_34
    invoke-interface {v8, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_58

    check-cast v0, Ljava/lang/String;

    goto :goto_35

    :cond_58
    const/4 v0, 0x0

    :goto_35
    if-nez v0, :cond_59

    move-object/from16 v6, v17

    goto :goto_36

    :cond_59
    move-object v6, v0

    :goto_36
    invoke-interface {v8, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_5a

    move-object v9, v0

    check-cast v9, Ljava/lang/String;

    move-object v7, v9

    goto :goto_37

    :cond_5a
    const/4 v7, 0x0

    :goto_37
    if-nez v7, :cond_5b

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    sget-object v2, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$transitionId$1$1;->INSTANCE:Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$transitionId$1$1;

    invoke-static {v0, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void

    :cond_5b
    iget-object v0, v1, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    new-instance v2, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$9;

    invoke-direct/range {v2 .. v7}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$9;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->execute(Lkotlin/jvm/functions/Function1;)V

    return-void

    :sswitch_e
    const-string v0, "SDK.sendEvents"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5c

    goto/16 :goto_43

    :cond_5c
    const-string v0, "events"

    invoke-interface {v8, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/util/List;

    if-eqz v2, :cond_5d

    check-cast v0, Ljava/util/List;

    goto :goto_38

    :cond_5d
    const/4 v0, 0x0

    :goto_38
    if-eqz v0, :cond_6e

    check-cast v0, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_5e
    :goto_39
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_60

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Ljava/lang/String;

    if-eqz v4, :cond_5f

    check-cast v3, Ljava/lang/String;

    goto :goto_3a

    :cond_5f
    const/4 v3, 0x0

    :goto_3a
    if-eqz v3, :cond_5e

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_39

    :cond_60
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_61

    goto/16 :goto_44

    :cond_61
    invoke-interface {v8, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v3, v0, Ljava/lang/String;

    if-eqz v3, :cond_62

    move-object v9, v0

    check-cast v9, Ljava/lang/String;

    goto :goto_3b

    :cond_62
    const/4 v9, 0x0

    :goto_3b
    iget-object v0, v1, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    new-instance v3, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$15;

    invoke-direct {v3, v9, v2}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$15;-><init>(Ljava/lang/String;Ljava/util/List;)V

    invoke-virtual {v0, v3}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->execute(Lkotlin/jvm/functions/Function1;)V

    return-void

    :sswitch_f
    const-string v0, "SDK.userCustomAction"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_63

    goto/16 :goto_43

    :cond_63
    const-string v0, "userCustomId"

    invoke-interface {v8, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_64

    move-object v9, v0

    check-cast v9, Ljava/lang/String;

    goto :goto_3c

    :cond_64
    const/4 v9, 0x0

    :goto_3c
    if-nez v9, :cond_65

    goto/16 :goto_44

    :cond_65
    iget-object v0, v1, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    new-instance v2, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$3;

    invoke-direct {v2, v9}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$3;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->execute(Lkotlin/jvm/functions/Function1;)V

    return-void

    :sswitch_10
    const-string v0, "SDK.setTimer"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_66

    goto :goto_43

    :cond_66
    invoke-interface {v8, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_67

    check-cast v0, Ljava/lang/String;

    goto :goto_3d

    :cond_67
    const/4 v0, 0x0

    :goto_3d
    if-nez v0, :cond_68

    goto/16 :goto_44

    :cond_68
    const-string v2, "endAt"

    invoke-interface {v8, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Ljava/lang/Number;

    if-eqz v3, :cond_69

    check-cast v2, Ljava/lang/Number;

    goto :goto_3e

    :cond_69
    const/4 v2, 0x0

    :goto_3e
    if-eqz v2, :cond_6a

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    goto :goto_3f

    :cond_6a
    const/4 v2, 0x0

    :goto_3f
    const-string v3, "duration"

    invoke-interface {v8, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Ljava/lang/Number;

    if-eqz v4, :cond_6b

    check-cast v3, Ljava/lang/Number;

    goto :goto_40

    :cond_6b
    const/4 v3, 0x0

    :goto_40
    if-eqz v3, :cond_6c

    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    goto :goto_41

    :cond_6c
    const/4 v3, 0x0

    :goto_41
    const-string v4, "behavior"

    invoke-interface {v8, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Ljava/lang/String;

    if-eqz v5, :cond_6d

    move-object v9, v4

    check-cast v9, Ljava/lang/String;

    goto :goto_42

    :cond_6d
    const/4 v9, 0x0

    :goto_42
    iget-object v4, v1, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    new-instance v5, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$13;

    invoke-direct {v5, v0, v2, v3, v9}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$13;-><init>(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V

    invoke-virtual {v4, v5}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->execute(Lkotlin/jvm/functions/Function1;)V

    return-void

    :sswitch_11
    const-string v0, "SDK.closeAll"

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6f

    :goto_43
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v2, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$19;

    invoke-direct {v2, v7}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$19;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    if-eqz v10, :cond_6e

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\' not found"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    move-object/from16 v2, p2

    const/4 v3, 0x0

    invoke-interface {v2, v10, v3, v0}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6e
    :goto_44
    return-void

    :cond_6f
    iget-object v0, v1, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    sget-object v2, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$7;->INSTANCE:Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$7;

    invoke-virtual {v0, v2}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->execute(Lkotlin/jvm/functions/Function1;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-void

    :goto_45
    sget-object v2, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v3, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$21;

    move-object/from16 v4, p1

    invoke-direct {v3, v4, v0}, Lcom/adapty/ui/internal/script/JSActionBridge$handleRpc$21;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    invoke-static {v2, v3}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x7db51023 -> :sswitch_11
        -0x6b1808a9 -> :sswitch_10
        -0x66aba03a -> :sswitch_f
        -0x630b7eeb -> :sswitch_e
        -0x544ee256 -> :sswitch_d
        -0x43939b8a -> :sswitch_c
        -0x42896926 -> :sswitch_b
        -0x393ea2f2 -> :sswitch_a
        -0x7205f0f -> :sswitch_9
        -0x345f150 -> :sswitch_8
        -0xa440cc -> :sswitch_7
        0x1b0c656d -> :sswitch_6
        0x38b5d852 -> :sswitch_5
        0x3daaa4b3 -> :sswitch_4
        0x4b2ab910 -> :sswitch_3
        0x520583f8 -> :sswitch_2
        0x5ab36ae0 -> :sswitch_1
        0x6cbbd0b0 -> :sswitch_0
    .end sparse-switch
.end method

.method public final onJsError(Ljava/lang/String;)V
    .locals 2

    const-string v0, "message"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    new-instance v1, Lcom/adapty/ui/internal/script/JSActionBridge$onJsError$1;

    invoke-direct {v1, p1}, Lcom/adapty/ui/internal/script/JSActionBridge$onJsError$1;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->execute(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final reset()V
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->reset()V

    return-void
.end method

.method public final setActionHandler(Lcom/adapty/ui/internal/script/ActionHandler;)V
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSActionBridge;->actionHandlerSubject:Lcom/adapty/ui/internal/script/ActionHandlerSubject;

    invoke-virtual {v0, p1}, Lcom/adapty/ui/internal/script/ActionHandlerSubject;->setHandler(Lcom/adapty/ui/internal/script/ActionHandler;)V

    return-void
.end method
