.class public abstract Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/internal/data/models/AnalyticsEvent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "CustomData"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00086\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u001b\u0008\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\r\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\n\u001a\u0004\u0008\u000b\u0010\u000cR(\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0008\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\n\u001a\u0004\u0008\u000f\u0010\u000c\u0082\u0001\u0007\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;",
        "",
        "",
        "eventName",
        "flowId",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "LTi2;",
        "resetFlowId",
        "()V",
        "Ljava/lang/String;",
        "getEventName",
        "()Ljava/lang/String;",
        "<set-?>",
        "sdkFlowId",
        "getSdkFlowId",
        "Companion",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIResponseData;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$InternalEventData;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData;",
        "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodResponseData;",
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


# static fields
.field public static final API_REQUEST_PREFIX:Ljava/lang/String; = "api_request_"

.field public static final API_RESPONSE_PREFIX:Ljava/lang/String; = "api_response_"

.field public static final Companion:Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData$Companion;

.field public static final GOOGLE_REQUEST_PREFIX:Ljava/lang/String; = "google_request_"

.field public static final GOOGLE_RESPONSE_PREFIX:Ljava/lang/String; = "google_response_"

.field public static final INTERNAL_PREFIX:Ljava/lang/String; = "internal_"

.field public static final SDK_REQUEST_PREFIX:Ljava/lang/String; = "sdk_request_"

.field public static final SDK_RESPONSE_PREFIX:Ljava/lang/String; = "sdk_response_"


# instance fields
.field private final eventName:Ljava/lang/String;

.field private sdkFlowId:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;->Companion:Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData$Companion;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;->eventName:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;->sdkFlowId:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final getEventName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;->eventName:Ljava/lang/String;

    return-object v0
.end method

.method public final getSdkFlowId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;->sdkFlowId:Ljava/lang/String;

    return-object v0
.end method

.method public final resetFlowId()V
    .locals 1

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;->sdkFlowId:Ljava/lang/String;

    return-void
.end method
