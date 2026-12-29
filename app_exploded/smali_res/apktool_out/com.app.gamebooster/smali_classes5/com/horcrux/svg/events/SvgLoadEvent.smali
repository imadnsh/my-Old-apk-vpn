.class public Lcom/horcrux/svg/events/SvgLoadEvent;
.super Ld20;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ld20;"
    }
.end annotation


# static fields
.field public static final EVENT_NAME:Ljava/lang/String; = "topLoad"


# instance fields
.field private final height:F

.field private final uri:Ljava/lang/String;

.field private final width:F


# direct methods
.method public constructor <init>(IILcom/facebook/react/bridge/ReactContext;Ljava/lang/String;FF)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ld20;-><init>(II)V

    const-string p1, "context"

    invoke-static {p3, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 p1, 0x1c

    and-int/lit8 p1, p1, 0x10

    if-eqz p1, :cond_0

    sget-object p1, LZq0;->a:LZq0;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    const-string p2, "cacheControl"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-static {p4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_1

    invoke-static {p3, p4}, LRH1;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    invoke-static {p3, p4}, LRH1;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    :cond_1
    :goto_1
    iput-object p4, p0, Lcom/horcrux/svg/events/SvgLoadEvent;->uri:Ljava/lang/String;

    iput p5, p0, Lcom/horcrux/svg/events/SvgLoadEvent;->width:F

    iput p6, p0, Lcom/horcrux/svg/events/SvgLoadEvent;->height:F

    return-void
.end method


# virtual methods
.method public dispatch(Lcom/facebook/react/uimanager/events/RCTEventEmitter;)V
    .locals 3

    invoke-virtual {p0}, Ld20;->getViewTag()I

    move-result v0

    invoke-virtual {p0}, Lcom/horcrux/svg/events/SvgLoadEvent;->getEventName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Lcom/horcrux/svg/events/SvgLoadEvent;->getEventData()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-interface {p1, v0, v1, v2}, Lcom/facebook/react/uimanager/events/RCTEventEmitter;->receiveEvent(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public getCoalescingKey()S
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public getEventData()Lcom/facebook/react/bridge/WritableMap;
    .locals 4

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    iget v1, p0, Lcom/horcrux/svg/events/SvgLoadEvent;->width:F

    float-to-double v1, v1

    const-string v3, "width"

    invoke-interface {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v1, p0, Lcom/horcrux/svg/events/SvgLoadEvent;->height:F

    float-to-double v1, v1

    const-string v3, "height"

    invoke-interface {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v1, "uri"

    iget-object v2, p0, Lcom/horcrux/svg/events/SvgLoadEvent;->uri:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "source"

    invoke-interface {v1, v2, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-object v1
.end method

.method public getEventName()Ljava/lang/String;
    .locals 1

    const-string v0, "topLoad"

    return-object v0
.end method
