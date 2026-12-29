.class public final Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/onboardings/internal/serialization/JsonObjectParser;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/adapty/ui/onboardings/internal/serialization/JsonObjectParser<",
        "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J&\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\rR5\u0010\u0011\u001a \u0012\u0004\u0012\u00020\u000f\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00020\t0\u00100\u000e8\u0002X\u0082\u0004\u00f8\u0001\u0002\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012\u0082\u0002\u000f\n\u0002\u0008!\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;",
        "Lcom/adapty/ui/onboardings/internal/serialization/JsonObjectParser;",
        "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;",
        "Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;",
        "metaParamsParser",
        "<init>",
        "(Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;)V",
        "Lorg/json/JSONObject;",
        "input",
        "LjI1;",
        "parse-IoAF18A",
        "(Lorg/json/JSONObject;)Ljava/lang/Object;",
        "parse",
        "Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;",
        "",
        "",
        "Lkotlin/Function1;",
        "eventParsers",
        "Ljava/util/Map;",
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
.field private final eventParsers:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1;",
            ">;"
        }
    .end annotation
.end field

.field private final metaParamsParser:Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;)V
    .locals 9

    const-string v0, "metaParamsParser"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;->metaParamsParser:Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;

    new-instance p1, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser$eventParsers$1;

    invoke-direct {p1, p0}, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser$eventParsers$1;-><init>(Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;)V

    new-instance v0, Lkotlin/Pair;

    const-string v1, "onboarding_started"

    invoke-direct {v0, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p1, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser$eventParsers$2;

    invoke-direct {p1, p0}, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser$eventParsers$2;-><init>(Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;)V

    new-instance v1, Lkotlin/Pair;

    const-string v2, "screen_presented"

    invoke-direct {v1, v2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p1, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser$eventParsers$3;

    invoke-direct {p1, p0}, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser$eventParsers$3;-><init>(Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;)V

    new-instance v2, Lkotlin/Pair;

    const-string v3, "screen_completed"

    invoke-direct {v2, v3, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p1, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser$eventParsers$4;

    invoke-direct {p1, p0}, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser$eventParsers$4;-><init>(Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;)V

    new-instance v3, Lkotlin/Pair;

    const-string v4, "second_screen_presented"

    invoke-direct {v3, v4, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p1, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser$eventParsers$5;

    invoke-direct {p1, p0}, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser$eventParsers$5;-><init>(Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;)V

    new-instance v4, Lkotlin/Pair;

    const-string v5, "registration_screen_presented"

    invoke-direct {v4, v5, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p1, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser$eventParsers$6;

    invoke-direct {p1, p0}, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser$eventParsers$6;-><init>(Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;)V

    new-instance v5, Lkotlin/Pair;

    const-string v6, "products_screen_presented"

    invoke-direct {v5, v6, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p1, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser$eventParsers$7;

    invoke-direct {p1, p0}, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser$eventParsers$7;-><init>(Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;)V

    new-instance v6, Lkotlin/Pair;

    const-string v7, "user_email_collected"

    invoke-direct {v6, v7, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p1, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser$eventParsers$8;

    invoke-direct {p1, p0}, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser$eventParsers$8;-><init>(Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;)V

    new-instance v7, Lkotlin/Pair;

    const-string v8, "onboarding_completed"

    invoke-direct {v7, v8, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array/range {v0 .. v7}, [Lkotlin/Pair;

    move-result-object p1

    invoke-static {p1}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;->eventParsers:Ljava/util/Map;

    return-void
.end method

.method public static final synthetic access$getMetaParamsParser$p(Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;)Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;->metaParamsParser:Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;

    return-object p0
.end method


# virtual methods
.method public parse-IoAF18A(Lorg/json/JSONObject;)Ljava/lang/Object;
    .locals 3

    const-string v0, "input"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;->eventParsers:Ljava/util/Map;

    const-string v1, "name"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LjI1;

    iget-object p1, p1, LjI1;->a:Ljava/lang/Object;

    return-object p1

    :cond_0
    iget-object v0, p0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingEventsParser;->metaParamsParser:Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;

    const-string v2, "meta"

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    if-nez v2, :cond_1

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    :cond_1
    invoke-virtual {v0, v2}, Lcom/adapty/ui/onboardings/internal/serialization/MetaParamsParser;->parse-IoAF18A(Lorg/json/JSONObject;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, LiI1;

    if-nez v2, :cond_2

    check-cast v0, Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;

    new-instance v2, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$Unknown;

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "input.getString(\"name\")"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v2, v0, p1}, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$Unknown;-><init>(Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;Ljava/lang/String;)V

    return-object v2

    :cond_2
    return-object v0
.end method
