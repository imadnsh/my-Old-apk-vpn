.class public final Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/onboardings/internal/serialization/Deserializer;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/adapty/ui/onboardings/internal/serialization/Deserializer<",
        "Lcom/adapty/ui/onboardings/internal/util/OneOf<",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;",
        "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0000\u0018\u0000 \u00132\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ2\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0011R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\u0012\u0082\u0002\u000f\n\u0002\u0008!\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;",
        "Lcom/adapty/ui/onboardings/internal/serialization/Deserializer;",
        "Lcom/adapty/ui/onboardings/internal/util/OneOf;",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;",
        "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;",
        "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;",
        "actionsParser",
        "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonEventParser;",
        "commonEventsParser",
        "<init>",
        "(Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonEventParser;)V",
        "",
        "input",
        "LjI1;",
        "deserialize-IoAF18A",
        "(Ljava/lang/String;)Ljava/lang/Object;",
        "deserialize",
        "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;",
        "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonEventParser;",
        "Companion",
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


# static fields
.field public static final Companion:Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer$Companion;

.field private static final actionTypes:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final eventTypes:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final actionsParser:Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;

.field private final commonEventsParser:Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonEventParser;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;->Companion:Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer$Companion;

    const-string v0, "custom"

    const-string v1, "onboarding_loaded"

    const-string v2, "state_updated"

    const-string v3, "open_paywall"

    const-string v4, "close"

    filled-new-array {v2, v3, v4, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;->actionTypes:Ljava/util/Set;

    const-string v0, "analytics"

    invoke-static {v0}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;->eventTypes:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>(Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonEventParser;)V
    .locals 1

    const-string v0, "actionsParser"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "commonEventsParser"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;->actionsParser:Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;

    iput-object p2, p0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;->commonEventsParser:Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonEventParser;

    return-void
.end method


# virtual methods
.method public deserialize-IoAF18A(Ljava/lang/String;)Ljava/lang/Object;
    .locals 4

    const-string v0, "Failed to parse the type \'"

    const-string v1, "input"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v2, "type"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    sget-object v3, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;->actionTypes:Ljava/util/Set;

    invoke-interface {v3, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    iget-object v0, p0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;->actionsParser:Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;

    invoke-virtual {v0, v1}, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingActionsParser;->parse-IoAF18A(Lorg/json/JSONObject;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, LiI1;

    if-nez v1, :cond_0

    check-cast v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;

    new-instance v1, Lcom/adapty/ui/onboardings/internal/util/OneOf$First;

    invoke-direct {v1, v0}, Lcom/adapty/ui/onboardings/internal/util/OneOf$First;-><init>(Ljava/lang/Object;)V

    move-object v0, v1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    check-cast v0, Lcom/adapty/ui/onboardings/internal/util/OneOf;

    goto :goto_2

    :cond_1
    sget-object v3, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;->eventTypes:Ljava/util/Set;

    invoke-interface {v3, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    iget-object v0, p0, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;->commonEventsParser:Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonEventParser;

    invoke-virtual {v0, v1}, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonEventParser;->parse-IoAF18A(Lorg/json/JSONObject;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, LiI1;

    if-nez v1, :cond_2

    check-cast v0, Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;

    new-instance v1, Lcom/adapty/ui/onboardings/internal/util/OneOf$Second;

    invoke-direct {v1, v0}, Lcom/adapty/ui/onboardings/internal/util/OneOf$Second;-><init>(Ljava/lang/Object;)V

    move-object v0, v1

    :cond_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    check-cast v0, Lcom/adapty/ui/onboardings/internal/util/OneOf;

    goto :goto_2

    :cond_3
    new-instance v1, Ljava/lang/IllegalArgumentException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\' in root"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_2
    invoke-static {v0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v1

    if-eqz v1, :cond_4

    sget-object v2, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v3, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer$deserialize$2$1;

    invoke-direct {v3, v1, p1}, Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer$deserialize$2$1;-><init>(Ljava/lang/Throwable;Ljava/lang/String;)V

    invoke-static {v2, v3}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :cond_4
    return-object v0
.end method
