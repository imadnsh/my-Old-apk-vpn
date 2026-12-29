.class public final Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/store/PurchaseFlowState;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/store/PurchaseFlowState;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ObserverModeInitiated"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u000c\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;",
        "Lcom/adapty/ui/internal/store/PurchaseFlowState;",
        "product",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "callbackId",
        "",
        "(Lcom/adapty/models/AdaptyPaywallProduct;Ljava/lang/String;)V",
        "getCallbackId",
        "()Ljava/lang/String;",
        "getProduct",
        "()Lcom/adapty/models/AdaptyPaywallProduct;",
        "component1",
        "component2",
        "copy",
        "equals",
        "",
        "other",
        "",
        "hashCode",
        "",
        "toString",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final callbackId:Ljava/lang/String;

.field private final product:Lcom/adapty/models/AdaptyPaywallProduct;


# direct methods
.method public constructor <init>(Lcom/adapty/models/AdaptyPaywallProduct;Ljava/lang/String;)V
    .locals 1

    const-string v0, "product"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;->product:Lcom/adapty/models/AdaptyPaywallProduct;

    iput-object p2, p0, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;->callbackId:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adapty/models/AdaptyPaywallProduct;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;-><init>(Lcom/adapty/models/AdaptyPaywallProduct;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;Lcom/adapty/models/AdaptyPaywallProduct;Ljava/lang/String;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;->product:Lcom/adapty/models/AdaptyPaywallProduct;

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    iget-object p2, p0, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;->callbackId:Ljava/lang/String;

    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;->copy(Lcom/adapty/models/AdaptyPaywallProduct;Ljava/lang/String;)Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/adapty/models/AdaptyPaywallProduct;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;->product:Lcom/adapty/models/AdaptyPaywallProduct;

    return-object v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;->callbackId:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(Lcom/adapty/models/AdaptyPaywallProduct;Ljava/lang/String;)Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;
    .locals 1

    const-string v0, "product"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;

    invoke-direct {v0, p1, p2}, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;-><init>(Lcom/adapty/models/AdaptyPaywallProduct;Ljava/lang/String;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;->product:Lcom/adapty/models/AdaptyPaywallProduct;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;->product:Lcom/adapty/models/AdaptyPaywallProduct;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;->callbackId:Ljava/lang/String;

    iget-object p1, p1, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;->callbackId:Ljava/lang/String;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final getCallbackId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;->callbackId:Ljava/lang/String;

    return-object v0
.end method

.method public final getProduct()Lcom/adapty/models/AdaptyPaywallProduct;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;->product:Lcom/adapty/models/AdaptyPaywallProduct;

    return-object v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;->product:Lcom/adapty/models/AdaptyPaywallProduct;

    invoke-virtual {v0}, Lcom/adapty/models/AdaptyPaywallProduct;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;->callbackId:Ljava/lang/String;

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;->product:Lcom/adapty/models/AdaptyPaywallProduct;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;->callbackId:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "ObserverModeInitiated(product="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", callbackId="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
