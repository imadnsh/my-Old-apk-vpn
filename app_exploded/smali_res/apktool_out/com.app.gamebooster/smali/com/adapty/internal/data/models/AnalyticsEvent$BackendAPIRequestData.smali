.class public abstract Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;
.super Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/internal/data/models/AnalyticsEvent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "BackendAPIRequestData"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetNetConfig;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$Validate;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$Restore;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$CreateProfile;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$UpdateProfile;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetProfile;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackPaywall;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackPaywallVariations;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackFlowVariations;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackFlow;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackFlowBuilder;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackPaywallBuilder;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackOnboarding;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackOnboardingVariations;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetUntargetedPaywallVariations;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetPaywall;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetPaywallVariations;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetPaywallBuilder;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFlow;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFlowVariations;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFlowBuilder;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetUntargetedOnboardingVariations;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetUntargetedFlowVariations;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetOnboarding;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetOnboardingVariations;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetCrossPlacementInfo;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$SetVariationId;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$RegisterInstall;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$ReportTransaction;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$SetAttribution;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$SetIntegrationId;,
        Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetProducts;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00086\u0018\u00002\u00020\u0001: \u0005\u0006\u0007\u0008\t\n\u000b\u000c\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$B\u000f\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004\u0082\u0001 %&\'()*+,-./0123456789:;<=>?@ABCD\u00a8\u0006E"
    }
    d2 = {
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;",
        "methodName",
        "",
        "(Ljava/lang/String;)V",
        "CreateProfile",
        "GetCrossPlacementInfo",
        "GetFallbackFlow",
        "GetFallbackFlowBuilder",
        "GetFallbackFlowVariations",
        "GetFallbackOnboarding",
        "GetFallbackOnboardingVariations",
        "GetFallbackPaywall",
        "GetFallbackPaywallBuilder",
        "GetFallbackPaywallVariations",
        "GetFlow",
        "GetFlowBuilder",
        "GetFlowVariations",
        "GetNetConfig",
        "GetOnboarding",
        "GetOnboardingVariations",
        "GetPaywall",
        "GetPaywallBuilder",
        "GetPaywallVariations",
        "GetProducts",
        "GetProfile",
        "GetUntargetedFlowVariations",
        "GetUntargetedOnboardingVariations",
        "GetUntargetedPaywallVariations",
        "RegisterInstall",
        "ReportTransaction",
        "Restore",
        "SetAttribution",
        "SetIntegrationId",
        "SetVariationId",
        "UpdateProfile",
        "Validate",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$CreateProfile;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetCrossPlacementInfo;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackFlow;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackFlowBuilder;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackFlowVariations;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackOnboarding;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackOnboardingVariations;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackPaywall;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackPaywallBuilder;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFallbackPaywallVariations;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFlow;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFlowBuilder;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetFlowVariations;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetNetConfig;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetOnboarding;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetOnboardingVariations;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetPaywall;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetPaywallBuilder;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetPaywallVariations;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetProducts;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetProfile;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetUntargetedFlowVariations;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetUntargetedOnboardingVariations;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$GetUntargetedPaywallVariations;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$RegisterInstall;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$ReportTransaction;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$Restore;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$SetAttribution;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$SetIntegrationId;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$SetVariationId;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$UpdateProfile;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData$Validate;",
        "adapty_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 2
    const-string v0, "api_request_"

    .line 3
    invoke-static {v0, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, v0, v0}, Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;-><init>(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;-><init>(Ljava/lang/String;)V

    return-void
.end method
