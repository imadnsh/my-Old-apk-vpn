.class final Lcom/adapty/internal/data/cloud/StoreManager$acknowledgeOrConsume$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/data/cloud/StoreManager;->acknowledgeOrConsume(Lcom/android/billingclient/api/Purchase;Lcom/adapty/internal/domain/models/PurchaseableProduct;)Ly90;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lte0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Ly90;",
        "LTi2;",
        "invoke",
        "()Ly90;",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $product:Lcom/adapty/internal/domain/models/PurchaseableProduct;

.field final synthetic $purchase:Lcom/android/billingclient/api/Purchase;

.field final synthetic this$0:Lcom/adapty/internal/data/cloud/StoreManager;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/domain/models/PurchaseableProduct;Lcom/adapty/internal/data/cloud/StoreManager;Lcom/android/billingclient/api/Purchase;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/StoreManager$acknowledgeOrConsume$1;->$product:Lcom/adapty/internal/domain/models/PurchaseableProduct;

    iput-object p2, p0, Lcom/adapty/internal/data/cloud/StoreManager$acknowledgeOrConsume$1;->this$0:Lcom/adapty/internal/data/cloud/StoreManager;

    iput-object p3, p0, Lcom/adapty/internal/data/cloud/StoreManager$acknowledgeOrConsume$1;->$purchase:Lcom/android/billingclient/api/Purchase;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/internal/data/cloud/StoreManager$acknowledgeOrConsume$1;->invoke()Ly90;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ly90;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/adapty/internal/data/cloud/StoreManager$acknowledgeOrConsume$1;->$product:Lcom/adapty/internal/domain/models/PurchaseableProduct;

    invoke-virtual {v0}, Lcom/adapty/internal/domain/models/PurchaseableProduct;->getType()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Lcom/adapty/internal/domain/models/ProductType$Consumable;->INSTANCE:Lcom/adapty/internal/domain/models/ProductType$Consumable;

    invoke-virtual {v1}, Lcom/adapty/internal/domain/models/ProductType$Consumable;->getNAME$adapty_release()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/adapty/internal/data/cloud/StoreManager$acknowledgeOrConsume$1;->this$0:Lcom/adapty/internal/data/cloud/StoreManager;

    invoke-static {v0}, Lcom/adapty/internal/data/cloud/StoreManager;->access$getStoreHelper$p(Lcom/adapty/internal/data/cloud/StoreManager;)Lcom/adapty/internal/data/cloud/StoreHelper;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/StoreManager$acknowledgeOrConsume$1;->$purchase:Lcom/android/billingclient/api/Purchase;

    invoke-virtual {v0, v1}, Lcom/adapty/internal/data/cloud/StoreHelper;->consumePurchase(Lcom/android/billingclient/api/Purchase;)Ly90;

    move-result-object v0

    return-object v0

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/adapty/internal/data/cloud/StoreManager$acknowledgeOrConsume$1;->this$0:Lcom/adapty/internal/data/cloud/StoreManager;

    invoke-static {v0}, Lcom/adapty/internal/data/cloud/StoreManager;->access$getStoreHelper$p(Lcom/adapty/internal/data/cloud/StoreManager;)Lcom/adapty/internal/data/cloud/StoreHelper;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/StoreManager$acknowledgeOrConsume$1;->$purchase:Lcom/android/billingclient/api/Purchase;

    invoke-virtual {v0, v1}, Lcom/adapty/internal/data/cloud/StoreHelper;->acknowledgePurchase(Lcom/android/billingclient/api/Purchase;)Ly90;

    move-result-object v0

    return-object v0
.end method
