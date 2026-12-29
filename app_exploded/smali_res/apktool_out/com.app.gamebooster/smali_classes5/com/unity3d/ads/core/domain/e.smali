.class public final synthetic Lcom/unity3d/ads/core/domain/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Lcom/unity3d/ads/core/data/model/Listeners;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/unity3d/ads/UnityAds$UnityAdsShowError;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/unity3d/ads/core/data/model/Listeners;Ljava/lang/String;Lcom/unity3d/ads/UnityAds$UnityAdsShowError;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/e;->a:Lcom/unity3d/ads/core/data/model/Listeners;

    iput-object p2, p0, Lcom/unity3d/ads/core/domain/e;->b:Ljava/lang/String;

    iput-object p3, p0, Lcom/unity3d/ads/core/domain/e;->c:Lcom/unity3d/ads/UnityAds$UnityAdsShowError;

    iput-object p4, p0, Lcom/unity3d/ads/core/domain/e;->d:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/e;->c:Lcom/unity3d/ads/UnityAds$UnityAdsShowError;

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/e;->d:Ljava/lang/String;

    iget-object v2, p0, Lcom/unity3d/ads/core/domain/e;->a:Lcom/unity3d/ads/core/data/model/Listeners;

    iget-object v3, p0, Lcom/unity3d/ads/core/domain/e;->b:Ljava/lang/String;

    invoke-static {v2, v3, v0, v1}, Lcom/unity3d/ads/core/domain/LegacyShowUseCase$showError$1;->d(Lcom/unity3d/ads/core/data/model/Listeners;Ljava/lang/String;Lcom/unity3d/ads/UnityAds$UnityAdsShowError;Ljava/lang/String;)LTi2;

    move-result-object v0

    return-object v0
.end method
