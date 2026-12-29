.class public final Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;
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
    name = "Selected"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;",
        "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;",
        "Lt5;",
        "ad",
        "<init>",
        "(Lt5;)V",
        "Lt5;",
        "getAd",
        "()Lt5;",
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


# direct methods
.method public constructor <init>(Lt5;)V
    .locals 1

    const-string v0, "ad"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;->ad:Lt5;

    return-void
.end method


# virtual methods
.method public final getAd()Lt5;
    .locals 1

    iget-object v0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;->ad:Lt5;

    return-object v0
.end method

.method public getPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;
    .locals 1

    invoke-static {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$DefaultImpls;->getPlayer(Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;)Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    return-object v0
.end method
