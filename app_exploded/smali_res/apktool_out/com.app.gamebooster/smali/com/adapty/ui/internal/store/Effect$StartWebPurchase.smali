.class public final Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/store/Effect;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/store/Effect;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "StartWebPurchase"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\u0008J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J)\u0010\u0012\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00052\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u000cR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000e\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;",
        "Lcom/adapty/ui/internal/store/Effect;",
        "product",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "flow",
        "Lcom/adapty/models/AdaptyFlow;",
        "openIn",
        "",
        "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;)V",
        "getFlow",
        "()Lcom/adapty/models/AdaptyFlow;",
        "getOpenIn",
        "()Ljava/lang/String;",
        "getProduct",
        "()Lcom/adapty/models/AdaptyPaywallProduct;",
        "component1",
        "component2",
        "component3",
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
.field private final flow:Lcom/adapty/models/AdaptyFlow;

.field private final openIn:Ljava/lang/String;

.field private final product:Lcom/adapty/models/AdaptyPaywallProduct;


# direct methods
.method public constructor <init>(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;)V
    .locals 1

    const-string v0, "product"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flow"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->product:Lcom/adapty/models/AdaptyPaywallProduct;

    iput-object p2, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->flow:Lcom/adapty/models/AdaptyFlow;

    iput-object p3, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->openIn:Ljava/lang/String;

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->product:Lcom/adapty/models/AdaptyPaywallProduct;

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    iget-object p2, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->flow:Lcom/adapty/models/AdaptyFlow;

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    iget-object p3, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->openIn:Ljava/lang/String;

    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->copy(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;)Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/adapty/models/AdaptyPaywallProduct;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->product:Lcom/adapty/models/AdaptyPaywallProduct;

    return-object v0
.end method

.method public final component2()Lcom/adapty/models/AdaptyFlow;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->flow:Lcom/adapty/models/AdaptyFlow;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->openIn:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;)Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;
    .locals 1

    const-string v0, "product"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flow"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;

    invoke-direct {v0, p1, p2, p3}, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;-><init>(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->product:Lcom/adapty/models/AdaptyPaywallProduct;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->product:Lcom/adapty/models/AdaptyPaywallProduct;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->flow:Lcom/adapty/models/AdaptyFlow;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->flow:Lcom/adapty/models/AdaptyFlow;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->openIn:Ljava/lang/String;

    iget-object p1, p1, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->openIn:Ljava/lang/String;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final getFlow()Lcom/adapty/models/AdaptyFlow;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->flow:Lcom/adapty/models/AdaptyFlow;

    return-object v0
.end method

.method public final getOpenIn()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->openIn:Ljava/lang/String;

    return-object v0
.end method

.method public final getProduct()Lcom/adapty/models/AdaptyPaywallProduct;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->product:Lcom/adapty/models/AdaptyPaywallProduct;

    return-object v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->product:Lcom/adapty/models/AdaptyPaywallProduct;

    invoke-virtual {v0}, Lcom/adapty/models/AdaptyPaywallProduct;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->flow:Lcom/adapty/models/AdaptyFlow;

    invoke-virtual {v1}, Lcom/adapty/models/AdaptyFlow;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->openIn:Ljava/lang/String;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    :goto_0
    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->product:Lcom/adapty/models/AdaptyPaywallProduct;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->flow:Lcom/adapty/models/AdaptyFlow;

    iget-object v2, p0, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->openIn:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "StartWebPurchase(product="

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", flow="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", openIn="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-static {v2, v0, v3}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
