.class public final Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Loading"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0008\u001a\u0004\u0008\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;",
        "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;",
        "Lt5;",
        "ad",
        "Lcom/unity3d/ads/adplayer/AdPlayer;",
        "player",
        "<init>",
        "(Lt5;Lcom/unity3d/ads/adplayer/AdPlayer;)V",
        "Lt5;",
        "getAd",
        "()Lt5;",
        "Lcom/unity3d/ads/adplayer/AdPlayer;",
        "getPlayer",
        "()Lcom/unity3d/ads/adplayer/AdPlayer;",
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
.field private final ad:Lt5;

.field private final player:Lcom/unity3d/ads/adplayer/AdPlayer;


# direct methods
.method public constructor <init>(Lt5;Lcom/unity3d/ads/adplayer/AdPlayer;)V
    .locals 1

    const-string v0, "ad"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;->ad:Lt5;

    iput-object p2, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;->player:Lcom/unity3d/ads/adplayer/AdPlayer;

    return-void
.end method

.method public synthetic constructor <init>(Lt5;Lcom/unity3d/ads/adplayer/AdPlayer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;-><init>(Lt5;Lcom/unity3d/ads/adplayer/AdPlayer;)V

    return-void
.end method


# virtual methods
.method public final getAd()Lt5;
    .locals 1

    iget-object v0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;->ad:Lt5;

    return-object v0
.end method

.method public getPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;
    .locals 1

    iget-object v0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;->player:Lcom/unity3d/ads/adplayer/AdPlayer;

    return-object v0
.end method
