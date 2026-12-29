.class public final Lcom/adapty/internal/crossplatform/AdaptyProductTypeTypeAdapterFactory$create$result$1;
.super Lpf2;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/AdaptyProductTypeTypeAdapterFactory;->create(LTi0;LRg2;)Lpf2;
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
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "com/adapty/internal/crossplatform/AdaptyProductTypeTypeAdapterFactory$create$result$1",
        "Lpf2;",
        "Lcom/adapty/internal/domain/models/ProductType;",
        "LHC0;",
        "out",
        "value",
        "LTi2;",
        "write",
        "(LHC0;Lcom/adapty/internal/domain/models/ProductType;)V",
        "LpC0;",
        "in",
        "read",
        "(LpC0;)Lcom/adapty/internal/domain/models/ProductType;",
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


# direct methods
.method public constructor <init>(Lpf2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lpf2;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/AdaptyProductTypeTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public read(LpC0;)Lcom/adapty/internal/domain/models/ProductType;
    .locals 4

    const-string v0, "in"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyProductTypeTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    invoke-virtual {v0, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LPB0;

    invoke-virtual {p1}, LPB0;->j()LgC0;

    move-result-object p1

    .line 3
    const-string v0, "base_plan_id"

    invoke-virtual {p1, v0}, LgC0;->x(Ljava/lang/String;)LPB0;

    move-result-object v0

    .line 4
    instance-of v1, v0, LlC0;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, LlC0;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, LlC0;->n()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_1
    move-object v0, v2

    .line 5
    :goto_1
    const-string v1, "offer_id"

    invoke-virtual {p1, v1}, LgC0;->x(Ljava/lang/String;)LPB0;

    move-result-object v1

    .line 6
    instance-of v3, v1, LlC0;

    if-eqz v3, :cond_2

    check-cast v1, LlC0;

    goto :goto_2

    :cond_2
    move-object v1, v2

    :goto_2
    if-eqz v1, :cond_3

    invoke-virtual {v1}, LlC0;->n()Ljava/lang/String;

    move-result-object v1

    goto :goto_3

    :cond_3
    move-object v1, v2

    .line 7
    :goto_3
    const-string v3, "is_consumable"

    invoke-virtual {p1, v3}, LgC0;->x(Ljava/lang/String;)LPB0;

    move-result-object p1

    .line 8
    instance-of v3, p1, LlC0;

    if-eqz v3, :cond_4

    check-cast p1, LlC0;

    goto :goto_4

    :cond_4
    move-object p1, v2

    :goto_4
    if-eqz p1, :cond_5

    invoke-virtual {p1}, LlC0;->b()Z

    move-result p1

    goto :goto_5

    :cond_5
    const/4 p1, 0x0

    :goto_5
    if-eqz v0, :cond_6

    .line 9
    new-instance v2, Lcom/adapty/internal/domain/models/BackendProduct$SubscriptionData;

    invoke-direct {v2, v0, v1}, Lcom/adapty/internal/domain/models/BackendProduct$SubscriptionData;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    :cond_6
    if-eqz v2, :cond_7

    .line 10
    new-instance p1, Lcom/adapty/internal/domain/models/ProductType$Subscription;

    invoke-direct {p1, v2}, Lcom/adapty/internal/domain/models/ProductType$Subscription;-><init>(Lcom/adapty/internal/domain/models/BackendProduct$SubscriptionData;)V

    return-object p1

    :cond_7
    if-eqz p1, :cond_8

    .line 11
    sget-object p1, Lcom/adapty/internal/domain/models/ProductType$Consumable;->INSTANCE:Lcom/adapty/internal/domain/models/ProductType$Consumable;

    return-object p1

    .line 12
    :cond_8
    sget-object p1, Lcom/adapty/internal/domain/models/ProductType$NonConsumable;->INSTANCE:Lcom/adapty/internal/domain/models/ProductType$NonConsumable;

    return-object p1
.end method

.method public bridge synthetic read(LpC0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/AdaptyProductTypeTypeAdapterFactory$create$result$1;->read(LpC0;)Lcom/adapty/internal/domain/models/ProductType;

    move-result-object p1

    return-object p1
.end method

.method public write(LHC0;Lcom/adapty/internal/domain/models/ProductType;)V
    .locals 4

    const-string v0, "out"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, LgC0;

    invoke-direct {v0}, LgC0;-><init>()V

    .line 3
    instance-of v1, p2, Lcom/adapty/internal/domain/models/ProductType$Subscription;

    if-eqz v1, :cond_0

    .line 4
    move-object v1, p2

    check-cast v1, Lcom/adapty/internal/domain/models/ProductType$Subscription;

    invoke-virtual {v1}, Lcom/adapty/internal/domain/models/ProductType$Subscription;->getSubscriptionData()Lcom/adapty/internal/domain/models/BackendProduct$SubscriptionData;

    move-result-object v1

    .line 5
    const-string v2, "base_plan_id"

    invoke-virtual {v1}, Lcom/adapty/internal/domain/models/BackendProduct$SubscriptionData;->getBasePlanId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {v1}, Lcom/adapty/internal/domain/models/BackendProduct$SubscriptionData;->getOfferId()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 7
    const-string v2, "offer_id"

    invoke-virtual {v0, v2, v1}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    :cond_0
    instance-of p2, p2, Lcom/adapty/internal/domain/models/ProductType$Consumable;

    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    const-string v1, "is_consumable"

    invoke-virtual {v0, v1, p2}, LgC0;->r(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 9
    iget-object p2, p0, Lcom/adapty/internal/crossplatform/AdaptyProductTypeTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    invoke-virtual {p2, p1, v0}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic write(LHC0;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/adapty/internal/domain/models/ProductType;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyProductTypeTypeAdapterFactory$create$result$1;->write(LHC0;Lcom/adapty/internal/domain/models/ProductType;)V

    return-void
.end method
