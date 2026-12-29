.class public final Lcom/unity3d/ads/BannerAd$Companion;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/unity3d/ads/BannerAd;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J%\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\tH\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/unity3d/ads/BannerAd$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/unity3d/ads/BannerConfiguration;",
        "configuration",
        "Lcom/unity3d/ads/UnityAdsError;",
        "notInitializedError",
        "(Lcom/unity3d/ads/BannerConfiguration;)Lcom/unity3d/ads/UnityAdsError;",
        "Lcom/unity3d/ads/LoadListener;",
        "Lcom/unity3d/ads/BannerAd;",
        "listener",
        "LTi2;",
        "load",
        "(Lcom/unity3d/ads/BannerConfiguration;Lcom/unity3d/ads/LoadListener;)V",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/unity3d/ads/BannerAd$Companion;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/unity3d/ads/LoadListener;Lcom/unity3d/ads/BannerConfiguration;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/unity3d/ads/BannerAd$Companion;->load$lambda$0(Lcom/unity3d/ads/LoadListener;Lcom/unity3d/ads/BannerConfiguration;)V

    return-void
.end method

.method public static final synthetic access$notInitializedError(Lcom/unity3d/ads/BannerAd$Companion;Lcom/unity3d/ads/BannerConfiguration;)Lcom/unity3d/ads/UnityAdsError;
    .locals 0

    invoke-direct {p0, p1}, Lcom/unity3d/ads/BannerAd$Companion;->notInitializedError(Lcom/unity3d/ads/BannerConfiguration;)Lcom/unity3d/ads/UnityAdsError;

    move-result-object p0

    return-object p0
.end method

.method private static final load$lambda$0(Lcom/unity3d/ads/LoadListener;Lcom/unity3d/ads/BannerConfiguration;)V
    .locals 1

    sget-object v0, Lcom/unity3d/ads/BannerAd;->Companion:Lcom/unity3d/ads/BannerAd$Companion;

    invoke-direct {v0, p1}, Lcom/unity3d/ads/BannerAd$Companion;->notInitializedError(Lcom/unity3d/ads/BannerConfiguration;)Lcom/unity3d/ads/UnityAdsError;

    move-result-object p1

    const/4 v0, 0x0

    invoke-interface {p0, v0, p1}, Lcom/unity3d/ads/LoadListener;->onAdLoaded(Ljava/lang/Object;Lcom/unity3d/ads/UnityAdsError;)V

    return-void
.end method

.method private final notInitializedError(Lcom/unity3d/ads/BannerConfiguration;)Lcom/unity3d/ads/UnityAdsError;
    .locals 3

    new-instance v0, Lcom/unity3d/ads/UnityAdsError;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Failed to load banner ad for placement: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/unity3d/ads/BannerConfiguration;->getPlacementId()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ". Verify that Unity Ads has been initialized."

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x0

    invoke-direct {v0, v1, p1}, Lcom/unity3d/ads/UnityAdsError;-><init>(ILjava/lang/String;)V

    return-object v0
.end method


# virtual methods
.method public final load(Lcom/unity3d/ads/BannerConfiguration;Lcom/unity3d/ads/LoadListener;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/BannerConfiguration;",
            "Lcom/unity3d/ads/LoadListener<",
            "Lcom/unity3d/ads/BannerAd;",
            ">;)V"
        }
    .end annotation

    const-string v0, "configuration"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/unity3d/services/core/properties/ClientProperties;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance v0, Ll;

    const/16 v1, 0x11

    invoke-direct {v0, v1, p2, p1}, Ll;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0}, Lcom/unity3d/services/core/misc/Utilities;->wrapCustomerListener(Ljava/lang/Runnable;)V

    return-void

    :cond_0
    sget-object v0, Lcom/unity3d/services/core/di/ServiceProvider;->INSTANCE:Lcom/unity3d/services/core/di/ServiceProvider;

    invoke-virtual {v0}, Lcom/unity3d/services/core/di/ServiceProvider;->getRegistry()Lcom/unity3d/services/core/di/IServicesRegistry;

    move-result-object v0

    new-instance v1, Lcom/unity3d/services/core/di/ServiceKey;

    const-class v2, LSG;

    sget-object v3, LIF1;->a:LJF1;

    invoke-virtual {v3, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    const-string v3, "load_scope"

    invoke-direct {v1, v3, v2}, Lcom/unity3d/services/core/di/ServiceKey;-><init>(Ljava/lang/String;LXD0;)V

    invoke-interface {v0, v1}, Lcom/unity3d/services/core/di/IServicesRegistry;->resolveService(Lcom/unity3d/services/core/di/ServiceKey;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LSG;

    new-instance v1, Lcom/unity3d/ads/BannerAd$Companion$load$2;

    const/4 v2, 0x0

    invoke-direct {v1, p2, p1, v2}, Lcom/unity3d/ads/BannerAd$Companion$load$2;-><init>(Lcom/unity3d/ads/LoadListener;Lcom/unity3d/ads/BannerConfiguration;LyF;)V

    const/4 p1, 0x3

    invoke-static {v0, v2, v2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method
