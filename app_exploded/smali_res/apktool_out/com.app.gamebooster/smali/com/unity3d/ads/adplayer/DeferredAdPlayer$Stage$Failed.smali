.class public final Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Failed;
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
    name = "Failed"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Failed;",
        "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;",
        "cause",
        "",
        "<init>",
        "(Ljava/lang/Throwable;)V",
        "getCause",
        "()Ljava/lang/Throwable;",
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
.field private final cause:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;)V
    .locals 1

    const-string v0, "cause"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Failed;->cause:Ljava/lang/Throwable;

    return-void
.end method


# virtual methods
.method public final getCause()Ljava/lang/Throwable;
    .locals 1

    iget-object v0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Failed;->cause:Ljava/lang/Throwable;

    return-object v0
.end method

.method public getPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;
    .locals 1

    invoke-static {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$DefaultImpls;->getPlayer(Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;)Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    return-object v0
.end method
