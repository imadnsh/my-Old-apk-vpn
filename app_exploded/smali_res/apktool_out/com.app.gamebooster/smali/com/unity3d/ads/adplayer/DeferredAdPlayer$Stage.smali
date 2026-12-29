.class interface abstract Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/unity3d/ads/adplayer/DeferredAdPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Stage"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$DefaultImpls;,
        Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Destroyed;,
        Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Failed;,
        Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;,
        Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Ready;,
        Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008r\u0018\u00002\u00020\u0001:\u0005\u0006\u0007\u0008\t\nR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0004\u0010\u0005\u0082\u0001\u0005\u000b\u000c\r\u000e\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;",
        "",
        "player",
        "Lcom/unity3d/ads/adplayer/AdPlayer;",
        "getPlayer",
        "()Lcom/unity3d/ads/adplayer/AdPlayer;",
        "Selected",
        "Loading",
        "Ready",
        "Failed",
        "Destroyed",
        "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Destroyed;",
        "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Failed;",
        "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;",
        "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Ready;",
        "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;",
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


# virtual methods
.method public abstract getPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;
.end method
