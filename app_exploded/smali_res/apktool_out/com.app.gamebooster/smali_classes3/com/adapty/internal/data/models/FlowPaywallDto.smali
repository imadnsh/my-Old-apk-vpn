.class public final Lcom/adapty/internal/data/models/FlowPaywallDto;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0001\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00080\u0007j\u0008\u0012\u0004\u0012\u00020\u0008`\t\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\rR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\rR&\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00080\u0007j\u0008\u0012\u0004\u0012\u00020\u0008`\t8\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\rR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\r\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adapty/internal/data/models/FlowPaywallDto;",
        "",
        "name",
        "",
        "variationId",
        "id",
        "products",
        "Ljava/util/ArrayList;",
        "Lcom/adapty/internal/data/models/ProductDto;",
        "Lkotlin/collections/ArrayList;",
        "webPurchaseUrl",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V",
        "getId",
        "()Ljava/lang/String;",
        "getName",
        "getProducts",
        "()Ljava/util/ArrayList;",
        "getVariationId",
        "getWebPurchaseUrl",
        "adapty_release"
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
.field private final id:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "paywall_id"
    .end annotation
.end field

.field private final name:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "paywall_name"
    .end annotation
.end field

.field private final products:Ljava/util/ArrayList;
    .annotation runtime LJQ1;
        value = "products"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/adapty/internal/data/models/ProductDto;",
            ">;"
        }
    .end annotation
.end field

.field private final variationId:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "variation_id"
    .end annotation
.end field

.field private final webPurchaseUrl:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "web_purchase_url"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Lcom/adapty/internal/data/models/ProductDto;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "variationId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "id"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "products"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/data/models/FlowPaywallDto;->name:Ljava/lang/String;

    iput-object p2, p0, Lcom/adapty/internal/data/models/FlowPaywallDto;->variationId:Ljava/lang/String;

    iput-object p3, p0, Lcom/adapty/internal/data/models/FlowPaywallDto;->id:Ljava/lang/String;

    iput-object p4, p0, Lcom/adapty/internal/data/models/FlowPaywallDto;->products:Ljava/util/ArrayList;

    iput-object p5, p0, Lcom/adapty/internal/data/models/FlowPaywallDto;->webPurchaseUrl:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final getId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/data/models/FlowPaywallDto;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/data/models/FlowPaywallDto;->name:Ljava/lang/String;

    return-object v0
.end method

.method public final getProducts()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/adapty/internal/data/models/ProductDto;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/data/models/FlowPaywallDto;->products:Ljava/util/ArrayList;

    return-object v0
.end method

.method public final getVariationId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/data/models/FlowPaywallDto;->variationId:Ljava/lang/String;

    return-object v0
.end method

.method public final getWebPurchaseUrl()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/data/models/FlowPaywallDto;->webPurchaseUrl:Ljava/lang/String;

    return-object v0
.end method
