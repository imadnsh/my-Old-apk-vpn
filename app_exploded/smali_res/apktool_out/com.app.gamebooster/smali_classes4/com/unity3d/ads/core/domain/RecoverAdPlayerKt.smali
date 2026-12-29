.class public final Lcom/unity3d/ads/core/domain/RecoverAdPlayerKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0002\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0000\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "isRenderProcessGone",
        "",
        "Lcom/unity3d/ads/adplayer/AdPlayer;",
        "(Lcom/unity3d/ads/adplayer/AdPlayer;)Z",
        "unity-ads_defaultRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final isRenderProcessGone(Lcom/unity3d/ads/adplayer/AdPlayer;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;

    if-eqz v0, :cond_1

    check-cast p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;

    invoke-virtual {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->getCreatedWebViewContainer()Lcom/unity3d/ads/adplayer/WebViewContainer;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-interface {p0}, Lcom/unity3d/ads/adplayer/WebViewContainer;->isRenderProcessGone()Le02;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-interface {p0}, Le02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    const/4 v0, 0x1

    if-ne p0, v0, :cond_0

    return v0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    invoke-interface {p0}, Lcom/unity3d/ads/adplayer/AdPlayer;->getWebViewContainer()Lcom/unity3d/ads/adplayer/WebViewContainer;

    move-result-object p0

    invoke-interface {p0}, Lcom/unity3d/ads/adplayer/WebViewContainer;->isRenderProcessGone()Le02;

    move-result-object p0

    invoke-interface {p0}, Le02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method
