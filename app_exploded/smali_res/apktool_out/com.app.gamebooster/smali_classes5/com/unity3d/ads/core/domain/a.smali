.class public final synthetic Lcom/unity3d/ads/core/domain/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lcom/unity3d/ads/core/domain/AdRefresh;

.field public final synthetic b:Lcom/unity3d/ads/core/data/model/AdObject;


# direct methods
.method public synthetic constructor <init>(Lcom/unity3d/ads/core/domain/AdRefresh;Lcom/unity3d/ads/core/data/model/AdObject;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/a;->a:Lcom/unity3d/ads/core/domain/AdRefresh;

    iput-object p2, p0, Lcom/unity3d/ads/core/domain/a;->b:Lcom/unity3d/ads/core/data/model/AdObject;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/a;->b:Lcom/unity3d/ads/core/data/model/AdObject;

    check-cast p1, Ljava/lang/Throwable;

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/a;->a:Lcom/unity3d/ads/core/domain/AdRefresh;

    invoke-static {v1, v0, p1}, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$2;->d(Lcom/unity3d/ads/core/domain/AdRefresh;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Throwable;)LTi2;

    move-result-object p1

    return-object p1
.end method
