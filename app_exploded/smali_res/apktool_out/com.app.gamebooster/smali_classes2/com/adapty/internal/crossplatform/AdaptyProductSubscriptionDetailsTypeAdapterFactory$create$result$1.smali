.class public final Lcom/adapty/internal/crossplatform/AdaptyProductSubscriptionDetailsTypeAdapterFactory$create$result$1;
.super Lpf2;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/AdaptyProductSubscriptionDetailsTypeAdapterFactory;->create(LTi0;LRg2;)Lpf2;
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
        "com/adapty/internal/crossplatform/AdaptyProductSubscriptionDetailsTypeAdapterFactory$create$result$1",
        "Lpf2;",
        "Lcom/adapty/models/AdaptyProductSubscriptionDetails;",
        "LHC0;",
        "out",
        "value",
        "LTi2;",
        "write",
        "(LHC0;Lcom/adapty/models/AdaptyProductSubscriptionDetails;)V",
        "LpC0;",
        "in",
        "read",
        "(LpC0;)Lcom/adapty/models/AdaptyProductSubscriptionDetails;",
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
.field final synthetic $delegateAdapter:Lpf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpf2;"
        }
    .end annotation
.end field

.field final synthetic $elementAdapter:Lpf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpf2;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lpf2;Lpf2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lpf2;",
            "Lpf2;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/AdaptyProductSubscriptionDetailsTypeAdapterFactory$create$result$1;->$delegateAdapter:Lpf2;

    iput-object p2, p0, Lcom/adapty/internal/crossplatform/AdaptyProductSubscriptionDetailsTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public read(LpC0;)Lcom/adapty/models/AdaptyProductSubscriptionDetails;
    .locals 1

    const-string v0, "in"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyProductSubscriptionDetailsTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    invoke-virtual {v0, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LPB0;

    invoke-virtual {p1}, LPB0;->j()LgC0;

    move-result-object p1

    .line 3
    const-string v0, "offer"

    invoke-virtual {p1, v0}, LgC0;->x(Ljava/lang/String;)LPB0;

    .line 4
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyProductSubscriptionDetailsTypeAdapterFactory$create$result$1;->$delegateAdapter:Lpf2;

    invoke-virtual {v0, p1}, Lpf2;->fromJsonTree(LPB0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/models/AdaptyProductSubscriptionDetails;

    return-object p1
.end method

.method public bridge synthetic read(LpC0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/AdaptyProductSubscriptionDetailsTypeAdapterFactory$create$result$1;->read(LpC0;)Lcom/adapty/models/AdaptyProductSubscriptionDetails;

    move-result-object p1

    return-object p1
.end method

.method public write(LHC0;Lcom/adapty/models/AdaptyProductSubscriptionDetails;)V
    .locals 4

    const-string v0, "out"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyProductSubscriptionDetailsTypeAdapterFactory$create$result$1;->$delegateAdapter:Lpf2;

    invoke-virtual {v0, p2}, Lpf2;->toJsonTree(Ljava/lang/Object;)LPB0;

    move-result-object p2

    invoke-virtual {p2}, LPB0;->j()LgC0;

    move-result-object p2

    .line 3
    const-string v0, "introductory_offer_phases"

    invoke-virtual {p2, v0}, LgC0;->x(Ljava/lang/String;)LPB0;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 4
    instance-of v1, v0, LzB0;

    if-eqz v1, :cond_1

    move-object v1, v0

    check-cast v1, LzB0;

    .line 5
    iget-object v1, v1, LzB0;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    .line 6
    :cond_0
    const-string v1, "offer_id"

    invoke-virtual {p2, v1}, LgC0;->x(Ljava/lang/String;)LPB0;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 7
    new-instance v2, LgC0;

    invoke-direct {v2}, LgC0;-><init>()V

    .line 8
    const-string v3, "id"

    invoke-virtual {v2, v3, v1}, LgC0;->o(Ljava/lang/String;LPB0;)V

    .line 9
    const-string v1, "type"

    const-string v3, "introductory"

    invoke-virtual {v2, v1, v3}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    new-instance v1, LgC0;

    invoke-direct {v1}, LgC0;-><init>()V

    .line 11
    const-string v3, "phases"

    invoke-virtual {v1, v3, v0}, LgC0;->o(Ljava/lang/String;LPB0;)V

    .line 12
    const-string v0, "offer_identifier"

    invoke-virtual {v1, v0, v2}, LgC0;->o(Ljava/lang/String;LPB0;)V

    .line 13
    const-string v0, "offer_tags"

    invoke-static {p2, v1, v0}, Lcom/adapty/internal/crossplatform/UtilsKt;->moveNodeIfExists(LgC0;LgC0;Ljava/lang/String;)V

    .line 14
    const-string v0, "offer"

    invoke-virtual {p2, v0, v1}, LgC0;->o(Ljava/lang/String;LPB0;)V

    .line 15
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyProductSubscriptionDetailsTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    invoke-virtual {v0, p1, p2}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic write(LHC0;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/adapty/models/AdaptyProductSubscriptionDetails;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyProductSubscriptionDetailsTypeAdapterFactory$create$result$1;->write(LHC0;Lcom/adapty/models/AdaptyProductSubscriptionDetails;)V

    return-void
.end method
