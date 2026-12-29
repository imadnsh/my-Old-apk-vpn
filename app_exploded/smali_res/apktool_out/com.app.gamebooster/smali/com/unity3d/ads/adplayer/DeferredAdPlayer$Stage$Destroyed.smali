.class public final Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Destroyed;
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
    name = "Destroyed"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Destroyed;",
        "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;",
        "<init>",
        "()V",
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


# static fields
.field public static final INSTANCE:Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Destroyed;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Destroyed;

    invoke-direct {v0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Destroyed;-><init>()V

    sput-object v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Destroyed;->INSTANCE:Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Destroyed;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;
    .locals 1

    invoke-static {p0}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$DefaultImpls;->getPlayer(Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;)Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v0

    return-object v0
.end method
