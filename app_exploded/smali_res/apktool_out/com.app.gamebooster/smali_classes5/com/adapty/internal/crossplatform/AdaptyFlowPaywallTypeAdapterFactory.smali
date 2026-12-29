.class public final Lcom/adapty/internal/crossplatform/AdaptyFlowPaywallTypeAdapterFactory;
.super Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/crossplatform/AdaptyFlowPaywallTypeAdapterFactory$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory<",
        "Lcom/adapty/models/AdaptyFlowPaywall;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u0000 \u00132\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J5\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00072\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0007H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ;\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00022\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00072\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0007H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/AdaptyFlowPaywallTypeAdapterFactory;",
        "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;",
        "Lcom/adapty/models/AdaptyFlowPaywall;",
        "<init>",
        "()V",
        "LpC0;",
        "in",
        "Lpf2;",
        "delegateAdapter",
        "LPB0;",
        "elementAdapter",
        "read",
        "(LpC0;Lpf2;Lpf2;)Lcom/adapty/models/AdaptyFlowPaywall;",
        "LHC0;",
        "out",
        "value",
        "LTi2;",
        "write",
        "(LHC0;Lcom/adapty/models/AdaptyFlowPaywall;Lpf2;Lpf2;)V",
        "Companion",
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


# static fields
.field public static final BASE_PLAN_ID:Ljava/lang/String; = "base_plan_id"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final Companion:Lcom/adapty/internal/crossplatform/AdaptyFlowPaywallTypeAdapterFactory$Companion;

.field public static final IS_CONSUMABLE:Ljava/lang/String; = "is_consumable"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OFFER_ID:Ljava/lang/String; = "offer_id"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PRODUCTS:Ljava/lang/String; = "products"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final TYPE:Ljava/lang/String; = "type"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/crossplatform/AdaptyFlowPaywallTypeAdapterFactory$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyFlowPaywallTypeAdapterFactory$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/crossplatform/AdaptyFlowPaywallTypeAdapterFactory;->Companion:Lcom/adapty/internal/crossplatform/AdaptyFlowPaywallTypeAdapterFactory$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const-class v0, Lcom/adapty/models/AdaptyFlowPaywall;

    invoke-direct {p0, v0}, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public read(LpC0;Lpf2;Lpf2;)Lcom/adapty/models/AdaptyFlowPaywall;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LpC0;",
            "Lpf2;",
            "Lpf2;",
            ")",
            "Lcom/adapty/models/AdaptyFlowPaywall;"
        }
    .end annotation

    const-string v0, "is_consumable"

    const-string v1, "offer_id"

    const-string v2, "base_plan_id"

    const-string v3, "in"

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "delegateAdapter"

    invoke-static {p2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "elementAdapter"

    invoke-static {p3, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p3, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LPB0;

    invoke-virtual {p1}, LPB0;->j()LgC0;

    move-result-object p1

    .line 3
    :try_start_0
    const-string p3, "products"

    invoke-virtual {p1, p3}, LgC0;->u(Ljava/lang/String;)LzB0;

    move-result-object p3

    if-eqz p3, :cond_a

    .line 4
    iget-object p3, p3, LzB0;->a:Ljava/util/ArrayList;

    invoke-virtual {p3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p3

    .line 5
    :cond_0
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_a

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LPB0;

    .line 6
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    instance-of v4, v3, LgC0;

    const/4 v5, 0x0

    if-eqz v4, :cond_1

    goto :goto_1

    :cond_1
    move-object v3, v5

    :goto_1
    if-eqz v3, :cond_0

    .line 8
    invoke-virtual {v3}, LPB0;->j()LgC0;

    move-result-object v3

    .line 9
    invoke-virtual {v3, v2}, LgC0;->x(Ljava/lang/String;)LPB0;

    move-result-object v4

    if-eqz v4, :cond_3

    .line 10
    instance-of v6, v4, LlC0;

    if-eqz v6, :cond_2

    goto :goto_2

    :cond_2
    move-object v4, v5

    :goto_2
    if-eqz v4, :cond_3

    .line 11
    invoke-virtual {v4}, LPB0;->n()Ljava/lang/String;

    move-result-object v4

    goto :goto_3

    :catchall_0
    move-exception p3

    goto :goto_8

    :cond_3
    move-object v4, v5

    .line 12
    :goto_3
    invoke-virtual {v3, v1}, LgC0;->x(Ljava/lang/String;)LPB0;

    move-result-object v6

    if-eqz v6, :cond_5

    .line 13
    instance-of v7, v6, LlC0;

    if-eqz v7, :cond_4

    goto :goto_4

    :cond_4
    move-object v6, v5

    :goto_4
    if-eqz v6, :cond_5

    .line 14
    invoke-virtual {v6}, LPB0;->n()Ljava/lang/String;

    move-result-object v6

    goto :goto_5

    :cond_5
    move-object v6, v5

    .line 15
    :goto_5
    invoke-virtual {v3, v0}, LgC0;->x(Ljava/lang/String;)LPB0;

    move-result-object v7

    if-eqz v7, :cond_7

    .line 16
    instance-of v8, v7, LlC0;

    if-eqz v8, :cond_6

    goto :goto_6

    :cond_6
    move-object v7, v5

    :goto_6
    if-eqz v7, :cond_7

    .line 17
    invoke-virtual {v7}, LPB0;->b()Z

    move-result v5

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    .line 18
    :cond_7
    const-string v7, "type"

    new-instance v8, LgC0;

    invoke-direct {v8}, LgC0;-><init>()V

    if-eqz v5, :cond_8

    .line 19
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    goto :goto_7

    :cond_8
    const/4 v5, 0x0

    :goto_7
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    invoke-virtual {v8, v0, v5}, LgC0;->r(Ljava/lang/String;Ljava/lang/Boolean;)V

    if-eqz v4, :cond_9

    .line 20
    invoke-virtual {v8, v2, v4}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v6, :cond_9

    .line 21
    invoke-virtual {v8, v1, v6}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    :cond_9
    invoke-virtual {v3, v7, v8}, LgC0;->o(Ljava/lang/String;LPB0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 23
    :goto_8
    invoke-static {p3}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    .line 24
    :cond_a
    invoke-virtual {p2, p1}, Lpf2;->fromJsonTree(LPB0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/models/AdaptyFlowPaywall;

    return-object p1
.end method

.method public bridge synthetic read(LpC0;Lpf2;Lpf2;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/AdaptyFlowPaywallTypeAdapterFactory;->read(LpC0;Lpf2;Lpf2;)Lcom/adapty/models/AdaptyFlowPaywall;

    move-result-object p1

    return-object p1
.end method

.method public write(LHC0;Lcom/adapty/models/AdaptyFlowPaywall;Lpf2;Lpf2;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LHC0;",
            "Lcom/adapty/models/AdaptyFlowPaywall;",
            "Lpf2;",
            "Lpf2;",
            ")V"
        }
    .end annotation

    const-string v0, "out"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "delegateAdapter"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "elementAdapter"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p3, p2}, Lpf2;->toJsonTree(Ljava/lang/Object;)LPB0;

    move-result-object p2

    invoke-virtual {p2}, LPB0;->j()LgC0;

    move-result-object p2

    .line 3
    const-string p3, "products"

    invoke-virtual {p2, p3}, LgC0;->u(Ljava/lang/String;)LzB0;

    move-result-object p3

    if-eqz p3, :cond_8

    .line 4
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_0
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LPB0;

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    instance-of v1, v0, LgC0;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, v2

    :goto_1
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0}, LPB0;->j()LgC0;

    move-result-object v0

    .line 8
    const-string v1, "type"

    invoke-virtual {v0, v1}, LgC0;->x(Ljava/lang/String;)LPB0;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 9
    instance-of v3, v1, LgC0;

    if-eqz v3, :cond_2

    goto :goto_2

    :cond_2
    move-object v1, v2

    :goto_2
    if-eqz v1, :cond_0

    .line 10
    invoke-virtual {v1}, LPB0;->j()LgC0;

    move-result-object v1

    .line 11
    const-string v3, "is_consumable"

    invoke-virtual {v1, v3}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v4

    if-eqz v4, :cond_4

    .line 12
    instance-of v5, v4, LlC0;

    if-eqz v5, :cond_3

    goto :goto_3

    :cond_3
    move-object v4, v2

    :goto_3
    if-eqz v4, :cond_4

    .line 13
    invoke-virtual {v4}, LPB0;->b()Z

    move-result v4

    .line 14
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {v0, v3, v4}, LgC0;->r(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 15
    :cond_4
    const-string v3, "base_plan_id"

    invoke-virtual {v1, v3}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v4

    if-eqz v4, :cond_6

    .line 16
    instance-of v5, v4, LlC0;

    if-eqz v5, :cond_5

    goto :goto_4

    :cond_5
    move-object v4, v2

    :goto_4
    if-eqz v4, :cond_6

    .line 17
    invoke-virtual {v4}, LPB0;->n()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_6

    .line 18
    invoke-virtual {v0, v3, v4}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    :cond_6
    const-string v3, "offer_id"

    invoke-virtual {v1, v3}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 20
    instance-of v4, v1, LlC0;

    if-eqz v4, :cond_7

    move-object v2, v1

    :cond_7
    if-eqz v2, :cond_0

    .line 21
    invoke-virtual {v2}, LPB0;->n()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 22
    invoke-virtual {v0, v3, v1}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 23
    :cond_8
    invoke-virtual {p4, p1, p2}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic write(LHC0;Ljava/lang/Object;Lpf2;Lpf2;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/adapty/models/AdaptyFlowPaywall;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adapty/internal/crossplatform/AdaptyFlowPaywallTypeAdapterFactory;->write(LHC0;Lcom/adapty/models/AdaptyFlowPaywall;Lpf2;Lpf2;)V

    return-void
.end method
