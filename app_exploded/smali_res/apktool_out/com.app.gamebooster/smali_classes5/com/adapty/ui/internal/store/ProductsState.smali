.class public final Lcom/adapty/ui/internal/store/ProductsState;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0008\u000c\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0080\u0008\u0018\u00002\u00020\u0001B1\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0008\u0002\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00040\t\u00a2\u0006\u0002\u0010\nJ\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00040\tH\u00c6\u0003J9\u0010\u0014\u001a\u00020\u00002\u0014\u0008\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00072\u000e\u0008\u0002\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00040\tH\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0004H\u00d6\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u000cR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00040\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/ProductsState;",
        "",
        "items",
        "",
        "",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "loadingStatus",
        "Lcom/adapty/ui/internal/store/LoadingStatus;",
        "pendingSelectedProductIds",
        "",
        "(Ljava/util/Map;Lcom/adapty/ui/internal/store/LoadingStatus;Ljava/util/Set;)V",
        "getItems",
        "()Ljava/util/Map;",
        "getLoadingStatus",
        "()Lcom/adapty/ui/internal/store/LoadingStatus;",
        "getPendingSelectedProductIds",
        "()Ljava/util/Set;",
        "component1",
        "component2",
        "component3",
        "copy",
        "equals",
        "",
        "other",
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


# instance fields
.field private final items:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;"
        }
    .end annotation
.end field

.field private final loadingStatus:Lcom/adapty/ui/internal/store/LoadingStatus;

.field private final pendingSelectedProductIds:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/Map;Lcom/adapty/ui/internal/store/LoadingStatus;Ljava/util/Set;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;",
            "Lcom/adapty/ui/internal/store/LoadingStatus;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "items"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "loadingStatus"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "pendingSelectedProductIds"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/adapty/ui/internal/store/ProductsState;->items:Ljava/util/Map;

    .line 3
    iput-object p2, p0, Lcom/adapty/ui/internal/store/ProductsState;->loadingStatus:Lcom/adapty/ui/internal/store/LoadingStatus;

    .line 4
    iput-object p3, p0, Lcom/adapty/ui/internal/store/ProductsState;->pendingSelectedProductIds:Ljava/util/Set;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/Map;Lcom/adapty/ui/internal/store/LoadingStatus;Ljava/util/Set;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    .line 5
    sget-object p3, Ly00;->a:Ly00;

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/ui/internal/store/ProductsState;-><init>(Ljava/util/Map;Lcom/adapty/ui/internal/store/LoadingStatus;Ljava/util/Set;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/store/ProductsState;Ljava/util/Map;Lcom/adapty/ui/internal/store/LoadingStatus;Ljava/util/Set;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/ProductsState;
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/store/ProductsState;->items:Ljava/util/Map;

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    iget-object p2, p0, Lcom/adapty/ui/internal/store/ProductsState;->loadingStatus:Lcom/adapty/ui/internal/store/LoadingStatus;

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    iget-object p3, p0, Lcom/adapty/ui/internal/store/ProductsState;->pendingSelectedProductIds:Ljava/util/Set;

    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/store/ProductsState;->copy(Ljava/util/Map;Lcom/adapty/ui/internal/store/LoadingStatus;Ljava/util/Set;)Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ProductsState;->items:Ljava/util/Map;

    return-object v0
.end method

.method public final component2()Lcom/adapty/ui/internal/store/LoadingStatus;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ProductsState;->loadingStatus:Lcom/adapty/ui/internal/store/LoadingStatus;

    return-object v0
.end method

.method public final component3()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ProductsState;->pendingSelectedProductIds:Ljava/util/Set;

    return-object v0
.end method

.method public final copy(Ljava/util/Map;Lcom/adapty/ui/internal/store/LoadingStatus;Ljava/util/Set;)Lcom/adapty/ui/internal/store/ProductsState;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;",
            "Lcom/adapty/ui/internal/store/LoadingStatus;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/adapty/ui/internal/store/ProductsState;"
        }
    .end annotation

    const-string v0, "items"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "loadingStatus"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "pendingSelectedProductIds"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/store/ProductsState;

    invoke-direct {v0, p1, p2, p3}, Lcom/adapty/ui/internal/store/ProductsState;-><init>(Ljava/util/Map;Lcom/adapty/ui/internal/store/LoadingStatus;Ljava/util/Set;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/store/ProductsState;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/store/ProductsState;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/ProductsState;->items:Ljava/util/Map;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/ProductsState;->items:Ljava/util/Map;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/adapty/ui/internal/store/ProductsState;->loadingStatus:Lcom/adapty/ui/internal/store/LoadingStatus;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/ProductsState;->loadingStatus:Lcom/adapty/ui/internal/store/LoadingStatus;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/adapty/ui/internal/store/ProductsState;->pendingSelectedProductIds:Ljava/util/Set;

    iget-object p1, p1, Lcom/adapty/ui/internal/store/ProductsState;->pendingSelectedProductIds:Ljava/util/Set;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final getItems()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ProductsState;->items:Ljava/util/Map;

    return-object v0
.end method

.method public final getLoadingStatus()Lcom/adapty/ui/internal/store/LoadingStatus;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ProductsState;->loadingStatus:Lcom/adapty/ui/internal/store/LoadingStatus;

    return-object v0
.end method

.method public final getPendingSelectedProductIds()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ProductsState;->pendingSelectedProductIds:Ljava/util/Set;

    return-object v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ProductsState;->items:Ljava/util/Map;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/adapty/ui/internal/store/ProductsState;->loadingStatus:Lcom/adapty/ui/internal/store/LoadingStatus;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ProductsState;->pendingSelectedProductIds:Ljava/util/Set;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ProductsState;->items:Ljava/util/Map;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/ProductsState;->loadingStatus:Lcom/adapty/ui/internal/store/LoadingStatus;

    iget-object v2, p0, Lcom/adapty/ui/internal/store/ProductsState;->pendingSelectedProductIds:Ljava/util/Set;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "ProductsState(items="

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", loadingStatus="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", pendingSelectedProductIds="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
