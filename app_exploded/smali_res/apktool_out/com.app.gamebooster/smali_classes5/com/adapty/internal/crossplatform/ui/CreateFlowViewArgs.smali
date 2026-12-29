.class public final Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0012\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0008\u001a\u00020\t\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b\u0012\u0014\u0010\u000c\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\u0006\u0010\u0011\u001a\u00020\t\u00a2\u0006\u0002\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u0014R\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u0016R\u001f\u0010\u000c\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0017\u0010\u0016R\u0011\u0010\u0011\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0018\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001a\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001c\u0010\u001dR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001e\u0010\u001fR\u0011\u0010\u0008\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008 \u0010\u0019R\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008!\u0010\u0016\u00a8\u0006\""
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;",
        "",
        "flow",
        "Lcom/adapty/models/AdaptyFlow;",
        "locale",
        "",
        "loadTimeout",
        "Lcom/adapty/utils/TimeInterval;",
        "preloadProducts",
        "",
        "customTags",
        "",
        "customTimers",
        "customAssets",
        "Lcom/adapty/ui/AdaptyCustomAssets;",
        "productPurchaseParameters",
        "Lcom/adapty/models/AdaptyPurchaseParameters;",
        "enableSafeAreaPaddings",
        "(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;ZLjava/util/Map;Ljava/util/Map;Lcom/adapty/ui/AdaptyCustomAssets;Ljava/util/Map;Z)V",
        "getCustomAssets",
        "()Lcom/adapty/ui/AdaptyCustomAssets;",
        "getCustomTags",
        "()Ljava/util/Map;",
        "getCustomTimers",
        "getEnableSafeAreaPaddings",
        "()Z",
        "getFlow",
        "()Lcom/adapty/models/AdaptyFlow;",
        "getLoadTimeout",
        "()Lcom/adapty/utils/TimeInterval;",
        "getLocale",
        "()Ljava/lang/String;",
        "getPreloadProducts",
        "getProductPurchaseParameters",
        "crossplatform_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

.field private final customTags:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final customTimers:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final enableSafeAreaPaddings:Z

.field private final flow:Lcom/adapty/models/AdaptyFlow;

.field private final loadTimeout:Lcom/adapty/utils/TimeInterval;

.field private final locale:Ljava/lang/String;

.field private final preloadProducts:Z

.field private final productPurchaseParameters:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/models/AdaptyPurchaseParameters;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;ZLjava/util/Map;Ljava/util/Map;Lcom/adapty/ui/AdaptyCustomAssets;Ljava/util/Map;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/models/AdaptyFlow;",
            "Ljava/lang/String;",
            "Lcom/adapty/utils/TimeInterval;",
            "Z",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lcom/adapty/ui/AdaptyCustomAssets;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/models/AdaptyPurchaseParameters;",
            ">;Z)V"
        }
    .end annotation

    const-string v0, "flow"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->flow:Lcom/adapty/models/AdaptyFlow;

    iput-object p2, p0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->locale:Ljava/lang/String;

    iput-object p3, p0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->loadTimeout:Lcom/adapty/utils/TimeInterval;

    iput-boolean p4, p0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->preloadProducts:Z

    iput-object p5, p0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->customTags:Ljava/util/Map;

    iput-object p6, p0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->customTimers:Ljava/util/Map;

    iput-object p7, p0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    iput-object p8, p0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->productPurchaseParameters:Ljava/util/Map;

    iput-boolean p9, p0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->enableSafeAreaPaddings:Z

    return-void
.end method


# virtual methods
.method public final getCustomAssets()Lcom/adapty/ui/AdaptyCustomAssets;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    return-object v0
.end method

.method public final getCustomTags()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->customTags:Ljava/util/Map;

    return-object v0
.end method

.method public final getCustomTimers()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->customTimers:Ljava/util/Map;

    return-object v0
.end method

.method public final getEnableSafeAreaPaddings()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->enableSafeAreaPaddings:Z

    return v0
.end method

.method public final getFlow()Lcom/adapty/models/AdaptyFlow;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->flow:Lcom/adapty/models/AdaptyFlow;

    return-object v0
.end method

.method public final getLoadTimeout()Lcom/adapty/utils/TimeInterval;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->loadTimeout:Lcom/adapty/utils/TimeInterval;

    return-object v0
.end method

.method public final getLocale()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->locale:Ljava/lang/String;

    return-object v0
.end method

.method public final getPreloadProducts()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->preloadProducts:Z

    return v0
.end method

.method public final getProductPurchaseParameters()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/models/AdaptyPurchaseParameters;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->productPurchaseParameters:Ljava/util/Map;

    return-object v0
.end method
