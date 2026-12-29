.class public final Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory$create$result$1;
.super Lpf2;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory;->create(LTi0;LRg2;)Lpf2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lpf2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "com/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory$create$result$1",
        "Lpf2;",
        "Lcom/adapty/internal/crossplatform/WebPaywallArgs;",
        "LHC0;",
        "out",
        "value",
        "LTi2;",
        "write",
        "(LHC0;Lcom/adapty/internal/crossplatform/WebPaywallArgs;)V",
        "LpC0;",
        "in",
        "read",
        "(LpC0;)Lcom/adapty/internal/crossplatform/WebPaywallArgs;",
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
.field final synthetic $elementAdapter:Lpf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpf2;"
        }
    .end annotation
.end field

.field final synthetic $paywallAdapter:Lpf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpf2;"
        }
    .end annotation
.end field

.field final synthetic $productAdapter:Lpf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpf2;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lpf2;Lpf2;Lpf2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lpf2;",
            "Lpf2;",
            "Lpf2;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    iput-object p2, p0, Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory$create$result$1;->$paywallAdapter:Lpf2;

    iput-object p3, p0, Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory$create$result$1;->$productAdapter:Lpf2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public read(LpC0;)Lcom/adapty/internal/crossplatform/WebPaywallArgs;
    .locals 4

    const-string v0, "in"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    invoke-virtual {v0, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LPB0;

    invoke-virtual {p1}, LPB0;->j()LgC0;

    move-result-object p1

    const/4 v0, 0x0

    .line 3
    :try_start_0
    const-string v1, "open_in"

    invoke-virtual {p1, v1}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LPB0;->n()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    move-object v1, v0

    .line 4
    :goto_0
    const-string v2, "browser_in_app"

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    sget-object v1, Lcom/adapty/models/AdaptyWebPresentation;->InAppBrowser:Lcom/adapty/models/AdaptyWebPresentation;

    goto :goto_2

    .line 5
    :cond_1
    const-string v2, "browser_out_app"

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object v1, Lcom/adapty/models/AdaptyWebPresentation;->ExternalBrowser:Lcom/adapty/models/AdaptyWebPresentation;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :cond_2
    move-object v1, v0

    goto :goto_2

    .line 6
    :goto_1
    invoke-static {v1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v1

    .line 7
    :goto_2
    instance-of v2, v1, LiI1;

    if-eqz v2, :cond_3

    move-object v1, v0

    .line 8
    :cond_3
    check-cast v1, Lcom/adapty/models/AdaptyWebPresentation;

    .line 9
    :try_start_1
    const-string v2, "paywall"

    invoke-virtual {p1, v2}, LgC0;->v(Ljava/lang/String;)LgC0;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v2

    invoke-static {v2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v2

    .line 10
    :goto_3
    instance-of v3, v2, LiI1;

    if-eqz v3, :cond_4

    move-object v2, v0

    .line 11
    :cond_4
    check-cast v2, LgC0;

    if-eqz v2, :cond_5

    .line 12
    new-instance p1, Lcom/adapty/internal/crossplatform/WebPaywallArgs$Paywall;

    .line 13
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory$create$result$1;->$paywallAdapter:Lpf2;

    invoke-virtual {v0, v2}, Lpf2;->fromJsonTree(LPB0;)Ljava/lang/Object;

    move-result-object v0

    const-string v2, "paywallAdapter.fromJsonTree(paywallJson)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/adapty/models/AdaptyFlowPaywall;

    .line 14
    invoke-direct {p1, v0, v1}, Lcom/adapty/internal/crossplatform/WebPaywallArgs$Paywall;-><init>(Lcom/adapty/models/AdaptyFlowPaywall;Lcom/adapty/models/AdaptyWebPresentation;)V

    return-object p1

    .line 15
    :cond_5
    :try_start_2
    const-string v2, "product"

    invoke-virtual {p1, v2}, LgC0;->v(Ljava/lang/String;)LgC0;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_4

    :catchall_2
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 16
    :goto_4
    instance-of v2, p1, LiI1;

    if-eqz v2, :cond_6

    move-object p1, v0

    .line 17
    :cond_6
    check-cast p1, LgC0;

    if-eqz p1, :cond_7

    .line 18
    new-instance v0, Lcom/adapty/internal/crossplatform/WebPaywallArgs$Product;

    .line 19
    iget-object v2, p0, Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory$create$result$1;->$productAdapter:Lpf2;

    invoke-virtual {v2, p1}, Lpf2;->fromJsonTree(LPB0;)Ljava/lang/Object;

    move-result-object p1

    const-string v2, "productAdapter.fromJsonTree(productJson)"

    invoke-static {p1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/adapty/models/AdaptyPaywallProduct;

    .line 20
    invoke-direct {v0, p1, v1}, Lcom/adapty/internal/crossplatform/WebPaywallArgs$Product;-><init>(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyWebPresentation;)V

    :cond_7
    return-object v0
.end method

.method public bridge synthetic read(LpC0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory$create$result$1;->read(LpC0;)Lcom/adapty/internal/crossplatform/WebPaywallArgs;

    move-result-object p1

    return-object p1
.end method

.method public write(LHC0;Lcom/adapty/internal/crossplatform/WebPaywallArgs;)V
    .locals 1

    .line 1
    const-string v0, "out"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "value"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic write(LHC0;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/adapty/internal/crossplatform/WebPaywallArgs;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory$create$result$1;->write(LHC0;Lcom/adapty/internal/crossplatform/WebPaywallArgs;)V

    return-void
.end method
