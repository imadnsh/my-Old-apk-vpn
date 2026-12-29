.class public final Lcom/adapty/ui/internal/store/JsEffectHandler;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/store/EffectHandler;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J/\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\u00082\u0014\u0010\u000c\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00082\u0006\u0010\u0010\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J+\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u001c\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/JsEffectHandler;",
        "Lcom/adapty/ui/internal/store/EffectHandler;",
        "LSG;",
        "scope",
        "Lcom/adapty/ui/internal/script/StateHandler;",
        "stateHandler",
        "<init>",
        "(LSG;Lcom/adapty/ui/internal/script/StateHandler;)V",
        "",
        "func",
        "",
        "",
        "params",
        "Lcom/adapty/ui/internal/store/Message$JSCallback;",
        "sdkActionToJSCallback",
        "(Ljava/lang/String;Ljava/util/Map;)Lcom/adapty/ui/internal/store/Message$JSCallback;",
        "value",
        "jsonString",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "Lcom/adapty/ui/internal/store/Effect;",
        "effect",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "handle",
        "(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V",
        "LSG;",
        "Lcom/adapty/ui/internal/script/StateHandler;",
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
.field private final scope:LSG;

.field private final stateHandler:Lcom/adapty/ui/internal/script/StateHandler;


# direct methods
.method public constructor <init>(LSG;Lcom/adapty/ui/internal/script/StateHandler;)V
    .locals 1

    const-string v0, "scope"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "stateHandler"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler;->scope:LSG;

    iput-object p2, p0, Lcom/adapty/ui/internal/store/JsEffectHandler;->stateHandler:Lcom/adapty/ui/internal/script/StateHandler;

    return-void
.end method

.method public static final synthetic access$getStateHandler$p(Lcom/adapty/ui/internal/store/JsEffectHandler;)Lcom/adapty/ui/internal/script/StateHandler;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/store/JsEffectHandler;->stateHandler:Lcom/adapty/ui/internal/script/StateHandler;

    return-object p0
.end method

.method public static final synthetic access$jsonString(Lcom/adapty/ui/internal/store/JsEffectHandler;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/store/JsEffectHandler;->jsonString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private final jsonString(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    const-string v0, "\\"

    const-string v1, "\\\\"

    invoke-static {p1, v0, v1}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "\\\""

    const-string v1, "\""

    invoke-static {p1, v1, v0}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1, v1}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final sdkActionToJSCallback(Ljava/lang/String;Ljava/util/Map;)Lcom/adapty/ui/internal/store/Message$JSCallback;
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/adapty/ui/internal/store/Message$JSCallback;"
        }
    .end annotation

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v2

    const-string v3, "openIn"

    const-string v4, "id"

    const-string v5, "transitionId"

    const-string v6, "default"

    const-string v7, "navigatorId"

    const-string v8, "instanceId"

    const-string v9, "paywallId"

    const-string v10, "productId"

    const/4 v11, 0x0

    sparse-switch v2, :sswitch_data_0

    goto/16 :goto_1c

    :sswitch_0
    const-string v2, "SDK.closeScreen"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_1c

    :cond_0
    invoke-interface {v1, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_1

    check-cast v0, Ljava/lang/String;

    goto :goto_0

    :cond_1
    move-object v0, v11

    :goto_0
    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    move-object v6, v0

    :goto_1
    invoke-interface {v1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/String;

    if-eqz v1, :cond_3

    move-object v11, v0

    check-cast v11, Ljava/lang/String;

    :cond_3
    if-nez v11, :cond_4

    const-string v11, "on_disappear"

    :cond_4
    new-instance v0, Lcom/adapty/ui/internal/store/Message$JSCallback$CloseScreen;

    invoke-direct {v0, v6, v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$CloseScreen;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0

    :sswitch_1
    const-string v2, "SDK.onSelectProduct"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    goto/16 :goto_1c

    :cond_5
    invoke-interface {v1, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_6

    check-cast v0, Ljava/lang/String;

    goto :goto_2

    :cond_6
    move-object v0, v11

    :goto_2
    if-nez v0, :cond_7

    return-object v11

    :cond_7
    invoke-interface {v1, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/lang/String;

    if-eqz v2, :cond_8

    move-object v11, v1

    check-cast v11, Ljava/lang/String;

    :cond_8
    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$SelectProduct;

    invoke-direct {v1, v0, v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$SelectProduct;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v1

    :sswitch_2
    const-string v1, "SDK.restorePurchases"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    goto/16 :goto_1c

    :cond_9
    new-instance v0, Lcom/adapty/ui/internal/store/Message$JSCallback$RestorePurchases;

    const/4 v1, 0x1

    invoke-direct {v0, v11, v1, v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$RestorePurchases;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0

    :sswitch_3
    const-string v1, "SDK.showAppRate"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    goto/16 :goto_1c

    :cond_a
    sget-object v0, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAppRate;->INSTANCE:Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAppRate;

    return-object v0

    :sswitch_4
    const-string v2, "SDK.moveScroll"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    goto/16 :goto_1c

    :cond_b
    invoke-interface {v1, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_c

    check-cast v0, Ljava/lang/String;

    goto :goto_3

    :cond_c
    move-object v0, v11

    :goto_3
    if-nez v0, :cond_d

    return-object v11

    :cond_d
    const-string v2, "kind"

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Ljava/lang/String;

    if-eqz v3, :cond_e

    check-cast v2, Ljava/lang/String;

    goto :goto_4

    :cond_e
    move-object v2, v11

    :goto_4
    if-nez v2, :cond_f

    return-object v11

    :cond_f
    const-string v3, "value"

    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v3, v1, Ljava/lang/String;

    if-eqz v3, :cond_10

    check-cast v1, Ljava/lang/String;

    goto :goto_5

    :cond_10
    move-object v1, v11

    :goto_5
    if-nez v1, :cond_11

    return-object v11

    :cond_11
    new-instance v3, Lcom/adapty/ui/internal/store/Message$JSCallback$MoveScroll;

    invoke-direct {v3, v0, v2, v1}, Lcom/adapty/ui/internal/store/Message$JSCallback$MoveScroll;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v3

    :sswitch_5
    const-string v2, "SDK.changeFocus"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_12

    goto/16 :goto_1c

    :cond_12
    new-instance v0, Lcom/adapty/ui/internal/store/Message$JSCallback$ChangeFocus;

    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/lang/String;

    if-eqz v2, :cond_13

    move-object v11, v1

    check-cast v11, Ljava/lang/String;

    :cond_13
    invoke-direct {v0, v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$ChangeFocus;-><init>(Ljava/lang/String;)V

    return-object v0

    :sswitch_6
    const-string v2, "SDK.sendAnalyticsEvent"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_14

    goto/16 :goto_1c

    :cond_14
    const-string v0, "name"

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_15

    check-cast v0, Ljava/lang/String;

    goto :goto_6

    :cond_15
    move-object v0, v11

    :goto_6
    if-nez v0, :cond_16

    return-object v11

    :cond_16
    new-instance v2, Lcom/adapty/ui/internal/store/Message$JSCallback$SendAnalyticsEvent;

    invoke-direct {v2, v0, v1}, Lcom/adapty/ui/internal/store/Message$JSCallback$SendAnalyticsEvent;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    return-object v2

    :sswitch_7
    const-string v2, "SDK.openUrl"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_17

    goto/16 :goto_1c

    :cond_17
    const-string v0, "url"

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_18

    check-cast v0, Ljava/lang/String;

    goto :goto_7

    :cond_18
    move-object v0, v11

    :goto_7
    if-eqz v0, :cond_19

    new-instance v2, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$Url;

    invoke-direct {v2, v0}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$Url;-><init>(Ljava/lang/String;)V

    goto :goto_9

    :cond_19
    const-string v0, "stringId"

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_1a

    check-cast v0, Ljava/lang/String;

    goto :goto_8

    :cond_1a
    move-object v0, v11

    :goto_8
    if-eqz v0, :cond_1c

    new-instance v2, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;

    invoke-direct {v2, v0}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;-><init>(Ljava/lang/String;)V

    :goto_9
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/String;

    if-eqz v1, :cond_1b

    move-object v11, v0

    check-cast v11, Ljava/lang/String;

    :cond_1b
    new-instance v0, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl;

    invoke-direct {v0, v2, v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl;-><init>(Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;Ljava/lang/String;)V

    return-object v0

    :cond_1c
    return-object v11

    :sswitch_8
    const-string v2, "SDK.webPurchaseProduct"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1d

    goto/16 :goto_1c

    :cond_1d
    invoke-interface {v1, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_1e

    check-cast v0, Ljava/lang/String;

    move-object v13, v0

    goto :goto_a

    :cond_1e
    move-object v13, v11

    :goto_a
    if-nez v13, :cond_1f

    return-object v11

    :cond_1f
    invoke-interface {v1, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_20

    check-cast v0, Ljava/lang/String;

    move-object v14, v0

    goto :goto_b

    :cond_20
    move-object v14, v11

    :goto_b
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/String;

    if-eqz v1, :cond_21

    move-object v11, v0

    check-cast v11, Ljava/lang/String;

    :cond_21
    move-object v15, v11

    new-instance v12, Lcom/adapty/ui/internal/store/Message$JSCallback$WebPurchaseProduct;

    const/16 v17, 0x8

    const/16 v18, 0x0

    const/16 v16, 0x0

    invoke-direct/range {v12 .. v18}, Lcom/adapty/ui/internal/store/Message$JSCallback$WebPurchaseProduct;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v12

    :sswitch_9
    const-string v2, "SDK.purchaseProduct"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_22

    goto/16 :goto_1c

    :cond_22
    invoke-interface {v1, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_23

    check-cast v0, Ljava/lang/String;

    move-object v2, v0

    goto :goto_c

    :cond_23
    move-object v2, v11

    :goto_c
    if-nez v2, :cond_24

    return-object v11

    :cond_24
    invoke-interface {v1, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/String;

    if-eqz v1, :cond_25

    move-object v11, v0

    check-cast v11, Ljava/lang/String;

    :cond_25
    move-object v3, v11

    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$PurchaseProduct;

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/internal/store/Message$JSCallback$PurchaseProduct;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v1

    :sswitch_a
    const-string v2, "SDK.openScreen"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_26

    goto/16 :goto_1c

    :cond_26
    invoke-interface {v1, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_27

    check-cast v0, Ljava/lang/String;

    move-object v13, v0

    goto :goto_d

    :cond_27
    move-object v13, v11

    :goto_d
    if-nez v13, :cond_28

    return-object v11

    :cond_28
    const-string v0, "type"

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_29

    check-cast v0, Ljava/lang/String;

    move-object v14, v0

    goto :goto_e

    :cond_29
    move-object v14, v11

    :goto_e
    if-nez v14, :cond_2a

    return-object v11

    :cond_2a
    const-string v0, "contextPath"

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_2b

    check-cast v0, Ljava/lang/String;

    move-object v15, v0

    goto :goto_f

    :cond_2b
    move-object v15, v11

    :goto_f
    invoke-interface {v1, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_2c

    check-cast v0, Ljava/lang/String;

    goto :goto_10

    :cond_2c
    move-object v0, v11

    :goto_10
    if-nez v0, :cond_2d

    move-object/from16 v16, v6

    goto :goto_11

    :cond_2d
    move-object/from16 v16, v0

    :goto_11
    invoke-interface {v1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/String;

    if-eqz v1, :cond_2e

    check-cast v0, Ljava/lang/String;

    move-object/from16 v17, v0

    goto :goto_12

    :cond_2e
    move-object/from16 v17, v11

    :goto_12
    if-nez v17, :cond_2f

    return-object v11

    :cond_2f
    new-instance v0, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenScreen;

    new-instance v12, Lcom/adapty/ui/internal/ui/NavigationEntry;

    const/16 v20, 0x20

    const/16 v21, 0x0

    const-wide/16 v18, 0x0

    invoke-direct/range {v12 .. v21}, Lcom/adapty/ui/internal/ui/NavigationEntry;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {v0, v12}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenScreen;-><init>(Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    return-object v0

    :sswitch_b
    const-string v2, "SDK.sendEvents"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_30

    goto/16 :goto_1c

    :cond_30
    const-string v0, "events"

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/util/List;

    if-eqz v2, :cond_31

    check-cast v0, Ljava/util/List;

    goto :goto_13

    :cond_31
    move-object v0, v11

    :goto_13
    if-eqz v0, :cond_37

    check-cast v0, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_32
    :goto_14
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_34

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Ljava/lang/String;

    if-eqz v4, :cond_33

    check-cast v3, Ljava/lang/String;

    goto :goto_15

    :cond_33
    move-object v3, v11

    :goto_15
    if-eqz v3, :cond_32

    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_14

    :cond_34
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_35

    return-object v11

    :cond_35
    new-instance v0, Lcom/adapty/ui/internal/store/Message$JSCallback$SendEvents;

    invoke-interface {v1, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v3, v1, Ljava/lang/String;

    if-eqz v3, :cond_36

    move-object v11, v1

    check-cast v11, Ljava/lang/String;

    :cond_36
    invoke-direct {v0, v11, v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$SendEvents;-><init>(Ljava/lang/String;Ljava/util/List;)V

    return-object v0

    :cond_37
    return-object v11

    :sswitch_c
    const-string v2, "SDK.userCustomAction"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_38

    goto/16 :goto_1c

    :cond_38
    const-string v0, "userCustomId"

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/String;

    if-eqz v1, :cond_39

    check-cast v0, Ljava/lang/String;

    goto :goto_16

    :cond_39
    move-object v0, v11

    :goto_16
    if-nez v0, :cond_3a

    return-object v11

    :cond_3a
    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$CustomAction;

    invoke-direct {v1, v0}, Lcom/adapty/ui/internal/store/Message$JSCallback$CustomAction;-><init>(Ljava/lang/String;)V

    return-object v1

    :sswitch_d
    const-string v2, "SDK.setTimer"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3b

    goto :goto_1c

    :cond_3b
    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_3c

    check-cast v0, Ljava/lang/String;

    goto :goto_17

    :cond_3c
    move-object v0, v11

    :goto_17
    if-nez v0, :cond_3d

    return-object v11

    :cond_3d
    const-string v2, "endAt"

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Ljava/lang/Number;

    if-eqz v3, :cond_3e

    check-cast v2, Ljava/lang/Number;

    goto :goto_18

    :cond_3e
    move-object v2, v11

    :goto_18
    if-eqz v2, :cond_3f

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    goto :goto_19

    :cond_3f
    move-object v2, v11

    :goto_19
    const-string v3, "duration"

    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Ljava/lang/Number;

    if-eqz v4, :cond_40

    check-cast v3, Ljava/lang/Number;

    goto :goto_1a

    :cond_40
    move-object v3, v11

    :goto_1a
    if-eqz v3, :cond_41

    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    goto :goto_1b

    :cond_41
    move-object v3, v11

    :goto_1b
    const-string v4, "behavior"

    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v4, v1, Ljava/lang/String;

    if-eqz v4, :cond_42

    move-object v11, v1

    check-cast v11, Ljava/lang/String;

    :cond_42
    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;

    invoke-direct {v1, v0, v2, v3, v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;-><init>(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V

    return-object v1

    :sswitch_e
    const-string v1, "SDK.closeAll"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_43

    :goto_1c
    return-object v11

    :cond_43
    sget-object v0, Lcom/adapty/ui/internal/store/Message$JSCallback$CloseAll;->INSTANCE:Lcom/adapty/ui/internal/store/Message$JSCallback$CloseAll;

    return-object v0

    :sswitch_data_0
    .sparse-switch
        -0x7db51023 -> :sswitch_e
        -0x6b1808a9 -> :sswitch_d
        -0x66aba03a -> :sswitch_c
        -0x630b7eeb -> :sswitch_b
        -0x544ee256 -> :sswitch_a
        -0x42896926 -> :sswitch_9
        -0x393ea2f2 -> :sswitch_8
        -0x7205f0f -> :sswitch_7
        -0x345f150 -> :sswitch_6
        -0xa440cc -> :sswitch_5
        0x38b5d852 -> :sswitch_4
        0x4b2ab910 -> :sswitch_3
        0x520583f8 -> :sswitch_2
        0x5ab36ae0 -> :sswitch_1
        0x6cbbd0b0 -> :sswitch_0
    .end sparse-switch
.end method


# virtual methods
.method public handle(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/store/Effect;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    const-string v0, "effect"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatch"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$ExecuteJSActions;

    const/4 v1, 0x3

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    move-object v3, p1

    check-cast v3, Lcom/adapty/ui/internal/store/Effect$ExecuteJSActions;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/Effect$ExecuteJSActions;->getActions()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/ui/internal/ui/element/Action;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/Action;->getFunc$adapty_ui_release()Ljava/lang/String;

    move-result-object v5

    const-string v6, "SDK."

    const/4 v7, 0x0

    invoke-static {v5, v6, v7}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/Action;->getScope$adapty_ui_release()Lcom/adapty/ui/internal/utils/Scope;

    move-result-object v5

    sget-object v6, Lcom/adapty/ui/internal/utils/Scope;->Global:Lcom/adapty/ui/internal/utils/Scope;

    if-ne v5, v6, :cond_0

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/Action;->getFunc$adapty_ui_release()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/Action;->getParams$adapty_ui_release()Ljava/util/Map;

    move-result-object v6

    invoke-direct {p0, v5, v6}, Lcom/adapty/ui/internal/store/JsEffectHandler;->sdkActionToJSCallback(Ljava/lang/String;Ljava/util/Map;)Lcom/adapty/ui/internal/store/Message$JSCallback;

    move-result-object v5

    goto :goto_1

    :cond_0
    move-object v5, v2

    :goto_1
    if-eqz v5, :cond_1

    invoke-interface {p2, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_d

    iget-object p2, p0, Lcom/adapty/ui/internal/store/JsEffectHandler;->scope:LSG;

    new-instance v3, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;

    invoke-direct {v3, v0, p0, p1, v2}, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$1;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/store/JsEffectHandler;Lcom/adapty/ui/internal/store/Effect;LyF;)V

    invoke-static {p2, v2, v2, v3, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    :cond_3
    instance-of p2, p1, Lcom/adapty/ui/internal/store/Effect$SetJSValue;

    if-eqz p2, :cond_4

    iget-object p2, p0, Lcom/adapty/ui/internal/store/JsEffectHandler;->scope:LSG;

    new-instance v0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$2;

    invoke-direct {v0, p0, p1, v2}, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$2;-><init>(Lcom/adapty/ui/internal/store/JsEffectHandler;Lcom/adapty/ui/internal/store/Effect;LyF;)V

    invoke-static {p2, v2, v2, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    :cond_4
    instance-of p2, p1, Lcom/adapty/ui/internal/store/Effect$RefreshStateCache;

    if-eqz p2, :cond_5

    iget-object p1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler;->scope:LSG;

    new-instance p2, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$3;

    invoke-direct {p2, p0, v2}, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$3;-><init>(Lcom/adapty/ui/internal/store/JsEffectHandler;LyF;)V

    invoke-static {p1, v2, v2, p2, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    :cond_5
    instance-of p2, p1, Lcom/adapty/ui/internal/store/Effect$InvokeTimerCallback;

    if-eqz p2, :cond_6

    iget-object p2, p0, Lcom/adapty/ui/internal/store/JsEffectHandler;->scope:LSG;

    new-instance v0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$4;

    invoke-direct {v0, p0, p1, v2}, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$4;-><init>(Lcom/adapty/ui/internal/store/JsEffectHandler;Lcom/adapty/ui/internal/store/Effect;LyF;)V

    invoke-static {p2, v2, v2, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    :cond_6
    instance-of p2, p1, Lcom/adapty/ui/internal/store/Effect$InvokeJSPurchaseCallback;

    if-eqz p2, :cond_7

    iget-object p2, p0, Lcom/adapty/ui/internal/store/JsEffectHandler;->scope:LSG;

    new-instance v0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$5;

    invoke-direct {v0, p0, p1, v2}, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$5;-><init>(Lcom/adapty/ui/internal/store/JsEffectHandler;Lcom/adapty/ui/internal/store/Effect;LyF;)V

    invoke-static {p2, v2, v2, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    :cond_7
    instance-of p2, p1, Lcom/adapty/ui/internal/store/Effect$InvokeJSRestoreCallback;

    if-eqz p2, :cond_8

    iget-object p2, p0, Lcom/adapty/ui/internal/store/JsEffectHandler;->scope:LSG;

    new-instance v0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$6;

    invoke-direct {v0, p0, p1, v2}, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$6;-><init>(Lcom/adapty/ui/internal/store/JsEffectHandler;Lcom/adapty/ui/internal/store/Effect;LyF;)V

    invoke-static {p2, v2, v2, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    :cond_8
    instance-of p2, p1, Lcom/adapty/ui/internal/store/Effect$InvokeJSAlertCallback;

    if-eqz p2, :cond_9

    iget-object p2, p0, Lcom/adapty/ui/internal/store/JsEffectHandler;->scope:LSG;

    new-instance v0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$7;

    invoke-direct {v0, p0, p1, v2}, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$7;-><init>(Lcom/adapty/ui/internal/store/JsEffectHandler;Lcom/adapty/ui/internal/store/Effect;LyF;)V

    invoke-static {p2, v2, v2, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    :cond_9
    instance-of p2, p1, Lcom/adapty/ui/internal/store/Effect$InvokeJSPermissionCallback;

    if-eqz p2, :cond_a

    iget-object p2, p0, Lcom/adapty/ui/internal/store/JsEffectHandler;->scope:LSG;

    new-instance v0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$8;

    invoke-direct {v0, p0, p1, v2}, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$8;-><init>(Lcom/adapty/ui/internal/store/JsEffectHandler;Lcom/adapty/ui/internal/store/Effect;LyF;)V

    invoke-static {p2, v2, v2, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    :cond_a
    instance-of p2, p1, Lcom/adapty/ui/internal/store/Effect$UpdateJSProducts;

    if-eqz p2, :cond_b

    iget-object p2, p0, Lcom/adapty/ui/internal/store/JsEffectHandler;->scope:LSG;

    new-instance v0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$9;

    invoke-direct {v0, p1, p0, v2}, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$9;-><init>(Lcom/adapty/ui/internal/store/Effect;Lcom/adapty/ui/internal/store/JsEffectHandler;LyF;)V

    invoke-static {p2, v2, v2, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    :cond_b
    instance-of p2, p1, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent;

    if-eqz p2, :cond_c

    iget-object p2, p0, Lcom/adapty/ui/internal/store/JsEffectHandler;->scope:LSG;

    new-instance v0, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;

    invoke-direct {v0, p1, p0, v2}, Lcom/adapty/ui/internal/store/JsEffectHandler$handle$10;-><init>(Lcom/adapty/ui/internal/store/Effect;Lcom/adapty/ui/internal/store/JsEffectHandler;LyF;)V

    invoke-static {p2, v2, v2, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    :cond_c
    instance-of p1, p1, Lcom/adapty/ui/internal/store/Effect$ClearActionHandler;

    if-eqz p1, :cond_d

    iget-object p1, p0, Lcom/adapty/ui/internal/store/JsEffectHandler;->stateHandler:Lcom/adapty/ui/internal/script/StateHandler;

    invoke-interface {p1, v2}, Lcom/adapty/ui/internal/script/StateHandler;->setActionHandler(Lcom/adapty/ui/internal/script/ActionHandler;)V

    :cond_d
    return-void
.end method
