.class public final Lcom/unity3d/ads/core/domain/LoadContext;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/LoadContext;",
        "",
        "LLa2;",
        "startTime",
        "<init>",
        "(LLa2;)V",
        "LLa2;",
        "getStartTime",
        "()LLa2;",
        "Lcom/unity3d/ads/core/data/model/AdObject;",
        "adObject",
        "Lcom/unity3d/ads/core/data/model/AdObject;",
        "getAdObject",
        "()Lcom/unity3d/ads/core/data/model/AdObject;",
        "setAdObject",
        "(Lcom/unity3d/ads/core/data/model/AdObject;)V",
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
.field private volatile adObject:Lcom/unity3d/ads/core/data/model/AdObject;

.field private final startTime:LLa2;


# direct methods
.method public constructor <init>(LLa2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/LoadContext;->startTime:LLa2;

    return-void
.end method


# virtual methods
.method public final getAdObject()Lcom/unity3d/ads/core/data/model/AdObject;
    .locals 1

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/LoadContext;->adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    return-object v0
.end method

.method public final getStartTime()LLa2;
    .locals 1

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/LoadContext;->startTime:LLa2;

    return-object v0
.end method

.method public final setAdObject(Lcom/unity3d/ads/core/data/model/AdObject;)V
    .locals 0

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/LoadContext;->adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    return-void
.end method
