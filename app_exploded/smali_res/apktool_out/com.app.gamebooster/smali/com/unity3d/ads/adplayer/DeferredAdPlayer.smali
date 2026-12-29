.class public final Lcom/unity3d/ads/adplayer/DeferredAdPlayer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/unity3d/ads/adplayer/AdPlayer;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u0006\n\u0002\u0008\u0003\n\u0002\u0010\u0012\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008\u0000\u0018\u00002\u00020\u0001:\u0001jBM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00124\u0010\u000b\u001a0\u0008\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00080\u0007\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006\u00a2\u0006\u0004\u0008\u000c\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J(\u0010\u0017\u001a\u00020\u00082\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u0014H\u0096@\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00082\u0006\u0010\u001c\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008\u001f\u0010\u0013J\u0018\u0010!\u001a\u00020\u00082\u0006\u0010 \u001a\u00020\u000fH\u0096@\u00a2\u0006\u0004\u0008!\u0010\"J\u0018\u0010$\u001a\u00020\u00082\u0006\u0010#\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0004\u0008$\u0010\"J\u0018\u0010&\u001a\u00020\u00082\u0006\u0010%\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0004\u0008&\u0010\"J\u0010\u0010\'\u001a\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008\'\u0010\u0013J\u0018\u0010*\u001a\u00020\u00082\u0006\u0010)\u001a\u00020(H\u0096@\u00a2\u0006\u0004\u0008*\u0010+J\u0018\u0010.\u001a\u00020\u00082\u0006\u0010-\u001a\u00020,H\u0096@\u00a2\u0006\u0004\u0008.\u0010/J\u0018\u00100\u001a\u00020\u00082\u0006\u0010-\u001a\u00020,H\u0096@\u00a2\u0006\u0004\u00080\u0010/J\u0018\u00101\u001a\u00020\u00082\u0006\u0010-\u001a\u00020,H\u0096@\u00a2\u0006\u0004\u00081\u0010/J\u0018\u00103\u001a\u00020\u00082\u0006\u00102\u001a\u00020\u0015H\u0096@\u00a2\u0006\u0004\u00083\u00104J\u0018\u00106\u001a\u00020\u00082\u0006\u00102\u001a\u000205H\u0096@\u00a2\u0006\u0004\u00086\u00107J\u0018\u00109\u001a\u00020\u00082\u0006\u00108\u001a\u00020\u0004H\u0082@\u00a2\u0006\u0004\u00089\u0010:J\u0017\u0010<\u001a\u00020\u00082\u0006\u0010;\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008<\u0010=J\u0017\u0010@\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020>H\u0002\u00a2\u0006\u0004\u0008@\u0010AJ\u0010\u0010B\u001a\u00020\u0001H\u0082@\u00a2\u0006\u0004\u0008B\u0010\u0013J\u000f\u0010C\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008C\u0010DR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010E\u001a\u0004\u0008F\u0010GRB\u0010\u000b\u001a0\u0008\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00080\u0007\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010HR\u001a\u0010J\u001a\u0008\u0012\u0004\u0012\u00020>0I8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008J\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008M\u0010NR \u0010Q\u001a\u0008\u0012\u0004\u0012\u00020P0O8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008Q\u0010R\u001a\u0004\u0008S\u0010TR \u0010V\u001a\u0008\u0012\u0004\u0012\u00020U0O8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008V\u0010R\u001a\u0004\u0008W\u0010TR \u0010Y\u001a\u0008\u0012\u0004\u0012\u00020X0O8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008Y\u0010R\u001a\u0004\u0008Z\u0010TR\u0013\u0010^\u001a\u0004\u0018\u00010[8F\u00a2\u0006\u0006\u001a\u0004\u0008\\\u0010]R\u0011\u0010_\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\u0008_\u0010`R\u0013\u0010c\u001a\u0004\u0018\u00010\u00048F\u00a2\u0006\u0006\u001a\u0004\u0008a\u0010bR\u0014\u0010e\u001a\u00020[8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008d\u0010]R\u0016\u0010g\u001a\u0004\u0018\u00010\u00018BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008f\u0010DR\u0016\u0010i\u001a\u0004\u0018\u00010\u00018BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008h\u0010D\u00a8\u0006k"
    }
    d2 = {
        "Lcom/unity3d/ads/adplayer/DeferredAdPlayer;",
        "Lcom/unity3d/ads/adplayer/AdPlayer;",
        "LSG;",
        "scope",
        "Lt5;",
        "initialResponse",
        "Lkotlin/Function3;",
        "Lkotlin/Function1;",
        "LTi2;",
        "LyF;",
        "",
        "loadAdViewer",
        "<init>",
        "(LSG;Lt5;LHe0;)V",
        "transform",
        "",
        "tryRefresh",
        "(Lkotlin/jvm/functions/Function1;)Z",
        "prepare",
        "(LyF;)Ljava/lang/Object;",
        "",
        "",
        "unityAdsShowOptions",
        "requestShow",
        "(Ljava/util/Map;LyF;)Ljava/lang/Object;",
        "dispatchShowCompleted",
        "()V",
        "Lcom/unity3d/ads/adplayer/ShowOptions;",
        "showOptions",
        "show",
        "(Lcom/unity3d/ads/adplayer/ShowOptions;)V",
        "destroy",
        "isMuted",
        "sendMuteChange",
        "(ZLyF;)Ljava/lang/Object;",
        "isVisible",
        "sendVisibilityChange",
        "isFocused",
        "sendFocusChange",
        "sendActivityDestroyed",
        "",
        "volume",
        "sendVolumeChange",
        "(DLyF;)Ljava/lang/Object;",
        "",
        "value",
        "sendUserConsentChange",
        "([BLyF;)Ljava/lang/Object;",
        "sendPrivacyFsmChange",
        "onAllowedPiiChange",
        "event",
        "onBroadcastEvent",
        "(Ljava/lang/String;LyF;)Ljava/lang/Object;",
        "Lcom/unity3d/services/ads/offerwall/OfferwallEvent;",
        "sendOfferwallEvent",
        "(Lcom/unity3d/services/ads/offerwall/OfferwallEvent;LyF;)Ljava/lang/Object;",
        "ad",
        "load",
        "(Lt5;LyF;)Ljava/lang/Object;",
        "player",
        "onWebViewCreated",
        "(Lcom/unity3d/ads/adplayer/AdPlayer;)V",
        "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;",
        "outcome",
        "finishLoading",
        "(Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;)Z",
        "awaitAdPlayer",
        "requireAdPlayer",
        "()Lcom/unity3d/ads/adplayer/AdPlayer;",
        "LSG;",
        "getScope",
        "()LSG;",
        "LHe0;",
        "LW31;",
        "stage",
        "LW31;",
        "LZA0;",
        "loading",
        "LZA0;",
        "Ly90;",
        "Lcom/unity3d/ads/core/data/model/ShowEvent;",
        "onShowEvent",
        "Ly90;",
        "getOnShowEvent",
        "()Ly90;",
        "Lcom/unity3d/ads/core/data/model/OfferwallShowEvent;",
        "onOfferwallEvent",
        "getOnOfferwallEvent",
        "Lcom/unity3d/ads/adplayer/model/LoadEvent;",
        "onLoadEvent",
        "getOnLoadEvent",
        "Lcom/unity3d/ads/adplayer/WebViewContainer;",
        "getCreatedWebViewContainer",
        "()Lcom/unity3d/ads/adplayer/WebViewContainer;",
        "createdWebViewContainer",
        "isCommittedToShow",
        "()Z",
        "getCurrentAd",
        "()Lt5;",
        "currentAd",
        "getWebViewContainer",
        "webViewContainer",
        "getCreatedAdPlayer",
        "createdAdPlayer",
        "getReadyToShowAdPlayer",
        "readyToShowAdPlayer",
        "Stage",
        "unity-ads_defaultRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final loadAdViewer:LHe0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LHe0;"
        }
    .end annotation
.end field

.field private volatile loading:LZA0;

.field private final onLoadEvent:Ly90;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly90;"
        }
    .end annotation
.end field

.field private final onOfferwallEvent:Ly90;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly90;"
        }
    .end annotation
.end field

.field private final onShowEvent:Ly90;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly90;"
        }
    .end annotation
.end field

.field private final scope:LSG;

.field private final stage:LW31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LW31;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LSG;Lt5;LHe0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSG;",
            "Lt5;",
            "LHe0;",
            ")V"
        }
    .end annotation

    const-string v0, "scope"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "initialResponse"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "loadAdViewer"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->scope:LSG;

    iput-object p3, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->loadAdViewer:LHe0;

    new-instance p1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;

    invoke-direct {p1, p2}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;-><init>(Lt5;)V

    invoke-static {p1}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object p1

    iput-object p1, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->stage:LW31;

    new-instance p1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$onShowEvent$1;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$onShowEvent$1;-><init>(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;LyF;)V

    new-instance p3, LfK;

    invoke-direct {p3, p1}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    iput-object p3, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->onShowEvent:Ly90;

    new-instance p1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$onOfferwallEvent$1;

    invoke-direct {p1, p0, p2}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$onOfferwallEvent$1;-><init>(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;LyF;)V

    new-instance p3, LfK;

    invoke-direct {p3, p1}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    iput-object p3, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->onOfferwallEvent:Ly90;

    new-instance p1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$onLoadEvent$1;

    invoke-direct {p1, p0, p2}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$onLoadEvent$1;-><init>(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;LyF;)V

    new-instance p2, LfK;

    invoke-direct {p2, p1}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    iput-object p2, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->onLoadEvent:Ly90;

    return-void
.end method

.method public static final synthetic access$awaitAdPlayer(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->awaitAdPlayer(LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getLoadAdViewer$p(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;)LHe0;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->loadAdViewer:LHe0;

    return-object p0
.end method

.method public static final synthetic access$getLoading$p(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;)LZA0;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->loading:LZA0;

    return-object p0
.end method

.method public static final synthetic access$getStage$p(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;)LW31;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->stage:LW31;

    return-object p0
.end method

.method public static final synthetic access$load(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;Lt5;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->load(Lt5;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$onWebViewCreated(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;Lcom/unity3d/ads/adplayer/AdPlayer;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->onWebViewCreated(Lcom/unity3d/ads/adplayer/AdPlayer;)V

    return-void
.end method

.method public static final synthetic access$requireAdPlayer(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;)Lcom/unity3d/ads/adplayer/AdPlayer;
    .locals 0

    invoke-direct {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->requireAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$setLoading$p(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;LZA0;)V
    .locals 0

    iput-object p1, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->loading:LZA0;

    return-void
.end method

.method private final awaitAdPlayer(LyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$awaitAdPlayer$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$awaitAdPlayer$1;

    iget v1, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$awaitAdPlayer$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$awaitAdPlayer$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$awaitAdPlayer$1;

    invoke-direct {v0, p0, p1}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$awaitAdPlayer$1;-><init>(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$awaitAdPlayer$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$awaitAdPlayer$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->stage:LW31;

    new-instance v2, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$awaitAdPlayer$settled$1;

    const/4 v4, 0x0

    invoke-direct {v2, v4}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$awaitAdPlayer$settled$1;-><init>(LyF;)V

    iput v3, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$awaitAdPlayer$1;->label:I

    invoke-static {p1, v2, v0}, LC90;->D(Ly90;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;

    instance-of v0, p1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Ready;

    if-eqz v0, :cond_4

    check-cast p1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Ready;

    invoke-virtual {p1}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Ready;->getPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object p1

    return-object p1

    :cond_4
    instance-of v0, p1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Failed;

    if-eqz v0, :cond_5

    check-cast p1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Failed;

    invoke-virtual {p1}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Failed;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    throw p1

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "AdPlayer was destroyed"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final finishLoading(Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;)Z
    .locals 5

    iget-object v0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->stage:LW31;

    :cond_0
    move-object v1, v0

    check-cast v1, Lg02;

    invoke-virtual {v1}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;

    instance-of v4, v3, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;

    if-eqz v4, :cond_1

    move-object v3, p1

    :cond_1
    invoke-virtual {v1, v2, v3}, Lg02;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    instance-of p1, v2, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;

    return p1
.end method

.method private final getCreatedAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;
    .locals 1

    iget-object v0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->stage:LW31;

    check-cast v0, Lg02;

    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;

    invoke-interface {v0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;->getPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    return-object v0
.end method

.method private final getReadyToShowAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;
    .locals 3

    iget-object v0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->stage:LW31;

    check-cast v0, Lg02;

    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Ready;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Ready;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Ready;->getPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    return-object v0

    :cond_1
    return-object v2
.end method

.method private final load(Lt5;LyF;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt5;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$load$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$load$1;

    iget v1, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$load$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$load$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$load$1;

    invoke-direct {v0, p0, p2}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$load$1;-><init>(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$load$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$load$1;->label:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_6

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    invoke-static {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->access$getLoadAdViewer$p(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;)LHe0;

    move-result-object p2

    new-instance v2, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$load$outcome$1$1;

    invoke-direct {v2, p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$load$outcome$1$1;-><init>(Ljava/lang/Object;)V

    iput v5, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$load$1;->label:I

    invoke-interface {p2, p1, v2, v0}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p2, v1, :cond_4

    goto :goto_5

    :goto_1
    :try_start_2
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p2

    :cond_4
    :goto_2
    invoke-static {p2}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p1

    if-nez p1, :cond_5

    check-cast p2, Lcom/unity3d/ads/adplayer/AdPlayer;

    new-instance p1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Ready;

    invoke-direct {p1, p2}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Ready;-><init>(Lcom/unity3d/ads/adplayer/AdPlayer;)V

    goto :goto_3

    :catch_1
    move-exception p1

    goto :goto_7

    :cond_5
    new-instance p2, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Failed;

    invoke-direct {p2, p1}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Failed;-><init>(Ljava/lang/Throwable;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1

    move-object p1, p2

    :goto_3
    invoke-direct {p0, p1}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->finishLoading(Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;)Z

    move-result p2

    if-nez p2, :cond_7

    instance-of p2, p1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Ready;

    if-eqz p2, :cond_6

    check-cast p1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Ready;

    goto :goto_4

    :cond_6
    const/4 p1, 0x0

    :goto_4
    if-eqz p1, :cond_7

    invoke-virtual {p1}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Ready;->getPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object p1

    if-eqz p1, :cond_7

    iput v4, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$load$1;->label:I

    invoke-interface {p1, v0}, Lcom/unity3d/ads/adplayer/AdPlayer;->destroy(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    :goto_5
    return-object v1

    :cond_7
    return-object v3

    :goto_6
    :try_start_3
    throw p1
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1

    :goto_7
    new-instance p2, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Failed;

    invoke-direct {p2, p1}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Failed;-><init>(Ljava/lang/Throwable;)V

    invoke-direct {p0, p2}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->finishLoading(Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;)Z

    throw p1
.end method

.method private final onWebViewCreated(Lcom/unity3d/ads/adplayer/AdPlayer;)V
    .locals 5

    iget-object v0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->stage:LW31;

    :cond_0
    move-object v1, v0

    check-cast v1, Lg02;

    invoke-virtual {v1}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;

    instance-of v4, v3, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;

    if-eqz v4, :cond_1

    new-instance v4, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;

    check-cast v3, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;

    invoke-virtual {v3}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;->getAd()Lt5;

    move-result-object v3

    invoke-direct {v4, v3, p1}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;-><init>(Lt5;Lcom/unity3d/ads/adplayer/AdPlayer;)V

    move-object v3, v4

    :cond_1
    invoke-virtual {v1, v2, v3}, Lg02;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void
.end method

.method private final requireAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;
    .locals 2

    invoke-direct {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->getReadyToShowAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "AdPlayer was not prepared before use"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public destroy(LyF;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$destroy$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$destroy$1;

    iget v1, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$destroy$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$destroy$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$destroy$1;

    invoke-direct {v0, p0, p1}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$destroy$1;-><init>(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$destroy$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$destroy$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->stage:LW31;

    :cond_4
    move-object v2, p1

    check-cast v2, Lg02;

    invoke-virtual {v2}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;

    sget-object v7, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Destroyed;->INSTANCE:Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Destroyed;

    invoke-virtual {v2, v5, v7}, Lg02;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    iget-object p1, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->loading:LZA0;

    if-eqz p1, :cond_5

    const/4 v2, 0x0

    invoke-interface {p1, v2}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_5
    invoke-interface {v6}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;->getPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object p1

    if-eqz p1, :cond_6

    iput v4, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$destroy$1;->label:I

    invoke-interface {p1, v0}, Lcom/unity3d/ads/adplayer/AdPlayer;->destroy(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    goto :goto_2

    :cond_6
    :goto_1
    iput v3, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$destroy$1;->label:I

    invoke-static {p0, v0}, Lcom/unity3d/ads/adplayer/AdPlayer$DefaultImpls;->destroy(Lcom/unity3d/ads/adplayer/AdPlayer;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    :goto_2
    return-object v1

    :cond_7
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public dispatchShowCompleted()V
    .locals 1

    invoke-direct {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->requireAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    invoke-interface {v0}, Lcom/unity3d/ads/adplayer/AdPlayer;->dispatchShowCompleted()V

    return-void
.end method

.method public final getCreatedWebViewContainer()Lcom/unity3d/ads/adplayer/WebViewContainer;
    .locals 1

    invoke-direct {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->getCreatedAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/unity3d/ads/adplayer/AdPlayer;->getWebViewContainer()Lcom/unity3d/ads/adplayer/WebViewContainer;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final getCurrentAd()Lt5;
    .locals 3

    iget-object v0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->stage:LW31;

    check-cast v0, Lg02;

    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;->getAd()Lt5;

    move-result-object v0

    return-object v0

    :cond_1
    return-object v2
.end method

.method public getOnLoadEvent()Ly90;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->onLoadEvent:Ly90;

    return-object v0
.end method

.method public getOnOfferwallEvent()Ly90;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->onOfferwallEvent:Ly90;

    return-object v0
.end method

.method public getOnShowEvent()Ly90;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->onShowEvent:Ly90;

    return-object v0
.end method

.method public getScope()LSG;
    .locals 1

    iget-object v0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->scope:LSG;

    return-object v0
.end method

.method public getWebViewContainer()Lcom/unity3d/ads/adplayer/WebViewContainer;
    .locals 2

    invoke-direct {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->getCreatedAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/unity3d/ads/adplayer/AdPlayer;->getWebViewContainer()Lcom/unity3d/ads/adplayer/WebViewContainer;

    move-result-object v0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "AdPlayer was not prepared before use"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final isCommittedToShow()Z
    .locals 1

    iget-object v0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->stage:LW31;

    check-cast v0, Lg02;

    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public onAllowedPiiChange([BLyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-direct {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->getCreatedAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    sget-object v1, LTi2;->a:LTi2;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, Lcom/unity3d/ads/adplayer/AdPlayer;->onAllowedPiiChange([BLyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    return-object v1
.end method

.method public onBroadcastEvent(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-direct {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->getCreatedAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    sget-object v1, LTi2;->a:LTi2;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, Lcom/unity3d/ads/adplayer/AdPlayer;->onBroadcastEvent(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    return-object v1
.end method

.method public prepare(LyF;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$1;

    iget v1, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$1;

    invoke-direct {v0, p0, p1}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$1;-><init>(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$1;->label:I

    const/4 v3, 0x1

    const/4 v4, 0x2

    if-eqz v2, :cond_3

    if-eq v2, v3, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->stage:LW31;

    :cond_4
    move-object v2, p1

    check-cast v2, Lg02;

    invoke-virtual {v2}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;

    instance-of v7, v6, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;

    const/4 v8, 0x0

    if-eqz v7, :cond_5

    new-instance v9, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;

    move-object v10, v6

    check-cast v10, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;

    invoke-virtual {v10}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;->getAd()Lt5;

    move-result-object v10

    invoke-direct {v9, v10, v8, v4, v8}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;-><init>(Lt5;Lcom/unity3d/ads/adplayer/AdPlayer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_1

    :cond_5
    move-object v9, v6

    :goto_1
    invoke-virtual {v2, v5, v9}, Lg02;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    if-eqz v7, :cond_6

    new-instance p1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;

    invoke-direct {p1, p0, v6, v8}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;-><init>(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;LyF;)V

    iput v3, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$1;->label:I

    invoke-static {p1, v0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    goto :goto_3

    :cond_6
    :goto_2
    iput v4, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$1;->label:I

    invoke-direct {p0, v0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->awaitAdPlayer(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    :goto_3
    return-object v1

    :cond_7
    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public requestShow(Ljava/util/Map;LyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$requestShow$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$requestShow$1;

    iget v1, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$requestShow$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$requestShow$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$requestShow$1;

    invoke-direct {v0, p0, p2}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$requestShow$1;-><init>(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$requestShow$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$requestShow$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$requestShow$1;->L$0:Ljava/lang/Object;

    check-cast p1, Ljava/util/Map;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p1, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$requestShow$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$requestShow$1;->label:I

    invoke-virtual {p0, v0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->prepare(LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    invoke-direct {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->requireAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object p2

    const/4 v2, 0x0

    iput-object v2, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$requestShow$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$requestShow$1;->label:I

    invoke-interface {p2, p1, v0}, Lcom/unity3d/ads/adplayer/AdPlayer;->requestShow(Ljava/util/Map;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public sendActivityDestroyed(LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-direct {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->getCreatedAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    sget-object v1, LTi2;->a:LTi2;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/unity3d/ads/adplayer/AdPlayer;->sendActivityDestroyed(LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LTG;->a:LTG;

    if-ne p1, v0, :cond_0

    return-object p1

    :cond_0
    return-object v1
.end method

.method public sendFocusChange(ZLyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-direct {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->getCreatedAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    sget-object v1, LTi2;->a:LTi2;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, Lcom/unity3d/ads/adplayer/AdPlayer;->sendFocusChange(ZLyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    return-object v1
.end method

.method public sendMuteChange(ZLyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-direct {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->getCreatedAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    sget-object v1, LTi2;->a:LTi2;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, Lcom/unity3d/ads/adplayer/AdPlayer;->sendMuteChange(ZLyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    return-object v1
.end method

.method public sendOfferwallEvent(Lcom/unity3d/services/ads/offerwall/OfferwallEvent;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/services/ads/offerwall/OfferwallEvent;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-direct {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->getCreatedAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    sget-object v1, LTi2;->a:LTi2;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, Lcom/unity3d/ads/adplayer/AdPlayer;->sendOfferwallEvent(Lcom/unity3d/services/ads/offerwall/OfferwallEvent;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    return-object v1
.end method

.method public sendPrivacyFsmChange([BLyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-direct {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->getCreatedAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    sget-object v1, LTi2;->a:LTi2;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, Lcom/unity3d/ads/adplayer/AdPlayer;->sendPrivacyFsmChange([BLyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    return-object v1
.end method

.method public sendUserConsentChange([BLyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-direct {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->getCreatedAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    sget-object v1, LTi2;->a:LTi2;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, Lcom/unity3d/ads/adplayer/AdPlayer;->sendUserConsentChange([BLyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    return-object v1
.end method

.method public sendVisibilityChange(ZLyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-direct {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->getCreatedAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    sget-object v1, LTi2;->a:LTi2;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, Lcom/unity3d/ads/adplayer/AdPlayer;->sendVisibilityChange(ZLyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    return-object v1
.end method

.method public sendVolumeChange(DLyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(D",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-direct {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->getCreatedAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    sget-object v1, LTi2;->a:LTi2;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2, p3}, Lcom/unity3d/ads/adplayer/AdPlayer;->sendVolumeChange(DLyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    return-object v1
.end method

.method public show(Lcom/unity3d/ads/adplayer/ShowOptions;)V
    .locals 1

    const-string v0, "showOptions"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->requireAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/unity3d/ads/adplayer/AdPlayer;->show(Lcom/unity3d/ads/adplayer/ShowOptions;)V

    return-void
.end method

.method public final tryRefresh(Lkotlin/jvm/functions/Function1;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")Z"
        }
    .end annotation

    const-string v0, "transform"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->stage:LW31;

    :cond_0
    move-object v1, v0

    check-cast v1, Lg02;

    invoke-virtual {v1}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;

    instance-of v4, v3, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;

    if-eqz v4, :cond_1

    new-instance v5, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;

    check-cast v3, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;

    invoke-virtual {v3}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;->getAd()Lt5;

    move-result-object v3

    invoke-interface {p1, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lt5;

    invoke-direct {v5, v3}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;-><init>(Lt5;)V

    move-object v3, v5

    :cond_1
    invoke-virtual {v1, v2, v3}, Lg02;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return v4
.end method
