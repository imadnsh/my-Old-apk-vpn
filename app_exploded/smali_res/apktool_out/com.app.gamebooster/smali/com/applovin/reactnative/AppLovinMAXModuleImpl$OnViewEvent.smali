.class Lcom/applovin/reactnative/AppLovinMAXModuleImpl$OnViewEvent;
.super Ld20;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/applovin/reactnative/AppLovinMAXModuleImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OnViewEvent"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ld20;"
    }
.end annotation


# instance fields
.field private final eventName:Ljava/lang/String;

.field private final payload:Lcom/facebook/react/bridge/WritableMap;

.field final synthetic this$0:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;


# direct methods
.method public constructor <init>(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;IILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 0

    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl$OnViewEvent;->this$0:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-direct {p0, p2, p3}, Ld20;-><init>(II)V

    iput-object p4, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl$OnViewEvent;->eventName:Ljava/lang/String;

    iput-object p5, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl$OnViewEvent;->payload:Lcom/facebook/react/bridge/WritableMap;

    return-void
.end method


# virtual methods
.method public getEventData()Lcom/facebook/react/bridge/WritableMap;
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl$OnViewEvent;->payload:Lcom/facebook/react/bridge/WritableMap;

    return-object v0
.end method

.method public getEventName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl$OnViewEvent;->eventName:Ljava/lang/String;

    return-object v0
.end method
