.class public final Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/onboardings/internal/serialization/JsonObjectParser;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/adapty/ui/onboardings/internal/serialization/JsonObjectParser<",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0000\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J&\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0010\u0082\u0002\u000f\n\u0002\u0008!\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;",
        "Lcom/adapty/ui/onboardings/internal/serialization/JsonObjectParser;",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;",
        "Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;",
        "metaParamsParser",
        "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingStateUpdatedParamsParser;",
        "stateUpdatedParamsParser",
        "<init>",
        "(Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;Lcom/adapty/ui/onboardings/internal/serialization/OnboardingStateUpdatedParamsParser;)V",
        "Lorg/json/JSONObject;",
        "input",
        "LjI1;",
        "parse-IoAF18A",
        "(Lorg/json/JSONObject;)Ljava/lang/Object;",
        "parse",
        "Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;",
        "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingStateUpdatedParamsParser;",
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
.field private final metaParamsParser:Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;

.field private final stateUpdatedParamsParser:Lcom/adapty/ui/onboardings/internal/serialization/OnboardingStateUpdatedParamsParser;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;Lcom/adapty/ui/onboardings/internal/serialization/OnboardingStateUpdatedParamsParser;)V
    .locals 1

    const-string v0, "metaParamsParser"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "stateUpdatedParamsParser"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;->metaParamsParser:Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;

    iput-object p2, p0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;->stateUpdatedParamsParser:Lcom/adapty/ui/onboardings/internal/serialization/OnboardingStateUpdatedParamsParser;

    return-void
.end method


# virtual methods
.method public parse-IoAF18A(Lorg/json/JSONObject;)Ljava/lang/Object;
    .locals 8

    const-string v0, "type"

    const-string v1, "Unknown action type: "

    const-string v2, "input"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v4, "input.getString(\"action_id\")"

    const-string v5, "action_id"

    const-string v6, "input.getJSONObject(\"meta\")"

    const-string v7, "meta"

    sparse-switch v3, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    :try_start_1
    const-string v3, "onboarding_loaded"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;

    iget-object v1, p0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;->metaParamsParser:Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;

    invoke-virtual {p1, v7}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    invoke-static {p1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;->parse-IoAF18A(Lorg/json/JSONObject;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    check-cast p1, Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;

    invoke-direct {v0, p1}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;-><init>(Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;)V

    return-object v0

    :catchall_0
    move-exception p1

    goto/16 :goto_1

    :sswitch_1
    const-string v3, "close"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCloseAction;

    invoke-virtual {p1, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;->metaParamsParser:Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;

    invoke-virtual {p1, v7}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    invoke-static {p1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;->parse-IoAF18A(Lorg/json/JSONObject;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    check-cast p1, Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;

    invoke-direct {v0, v1, p1}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCloseAction;-><init>(Ljava/lang/String;Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;)V

    return-object v0

    :sswitch_2
    const-string v3, "open_paywall"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingOpenPaywallAction;

    invoke-virtual {p1, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;->metaParamsParser:Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;

    invoke-virtual {p1, v7}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    invoke-static {p1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;->parse-IoAF18A(Lorg/json/JSONObject;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    check-cast p1, Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;

    invoke-direct {v0, v1, p1}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingOpenPaywallAction;-><init>(Ljava/lang/String;Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;)V

    return-object v0

    :sswitch_3
    const-string v3, "state_updated"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;

    const-string v1, "element_id"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "input.getString(\"element_id\")"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;->metaParamsParser:Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;

    invoke-virtual {p1, v7}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v3

    invoke-static {v3, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;->parse-IoAF18A(Lorg/json/JSONObject;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    check-cast v2, Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;

    iget-object v3, p0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;->stateUpdatedParamsParser:Lcom/adapty/ui/onboardings/internal/serialization/OnboardingStateUpdatedParamsParser;

    invoke-virtual {v3, p1}, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingStateUpdatedParamsParser;->parse-IoAF18A(Lorg/json/JSONObject;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    check-cast p1, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams;

    invoke-direct {v0, v1, v2, p1}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;-><init>(Ljava/lang/String;Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams;)V

    return-object v0

    :sswitch_4
    const-string v3, "custom"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCustomAction;

    invoke-virtual {p1, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;->metaParamsParser:Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;

    invoke-virtual {p1, v7}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    invoke-static {p1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;->parse-IoAF18A(Lorg/json/JSONObject;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    check-cast p1, Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;

    invoke-direct {v0, v1, p1}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCustomAction;-><init>(Ljava/lang/String;Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;)V

    return-object v0

    :cond_0
    :goto_0
    new-instance v2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_1
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    return-object p1

    nop

    :sswitch_data_0
    .sparse-switch
        -0x5069748f -> :sswitch_4
        -0x451fd4f3 -> :sswitch_3
        -0x11d96e83 -> :sswitch_2
        0x5a5ddf8 -> :sswitch_1
        0x44b9f2a9 -> :sswitch_0
    .end sparse-switch
.end method
