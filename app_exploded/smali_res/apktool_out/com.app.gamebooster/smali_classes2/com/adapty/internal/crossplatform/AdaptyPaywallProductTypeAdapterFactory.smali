.class public final Lcom/adapty/internal/crossplatform/AdaptyPaywallProductTypeAdapterFactory;
.super Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/crossplatform/AdaptyPaywallProductTypeAdapterFactory$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory<",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u0000 \u00132\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J;\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00082\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0008H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ5\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00082\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0008H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/AdaptyPaywallProductTypeAdapterFactory;",
        "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "<init>",
        "()V",
        "LHC0;",
        "out",
        "value",
        "Lpf2;",
        "delegateAdapter",
        "LPB0;",
        "elementAdapter",
        "LTi2;",
        "write",
        "(LHC0;Lcom/adapty/models/AdaptyPaywallProduct;Lpf2;Lpf2;)V",
        "LpC0;",
        "in",
        "read",
        "(LpC0;Lpf2;Lpf2;)Lcom/adapty/models/AdaptyPaywallProduct;",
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
.field public static final ADAPTY_PRODUCT_ID:Ljava/lang/String; = "adapty_product_id"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final Companion:Lcom/adapty/internal/crossplatform/AdaptyPaywallProductTypeAdapterFactory$Companion;

.field public static final FLOW_PRODUCT_ID:Ljava/lang/String; = "flow_product_id"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PAYLOAD_DATA:Ljava/lang/String; = "payload_data"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PAYWALL_PRODUCT_INDEX:Ljava/lang/String; = "paywall_product_index"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/crossplatform/AdaptyPaywallProductTypeAdapterFactory$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyPaywallProductTypeAdapterFactory$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/crossplatform/AdaptyPaywallProductTypeAdapterFactory;->Companion:Lcom/adapty/internal/crossplatform/AdaptyPaywallProductTypeAdapterFactory$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const-class v0, Lcom/adapty/models/AdaptyPaywallProduct;

    invoke-direct {p0, v0}, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public read(LpC0;Lpf2;Lpf2;)Lcom/adapty/models/AdaptyPaywallProduct;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LpC0;",
            "Lpf2;",
            "Lpf2;",
            ")",
            "Lcom/adapty/models/AdaptyPaywallProduct;"
        }
    .end annotation

    const-string v0, "in"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "delegateAdapter"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "elementAdapter"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p3, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LPB0;

    invoke-virtual {p1}, LPB0;->j()LgC0;

    move-result-object p1

    .line 3
    const-string v0, "payload_data"

    invoke-virtual {p1, v0}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v1

    invoke-virtual {v1}, LPB0;->n()Ljava/lang/String;

    move-result-object v1

    const-string v2, "jsonObject.get(PAYLOAD_DATA).asString"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->fromBase64(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 4
    invoke-virtual {p3, v1}, Lpf2;->fromJson(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LPB0;

    invoke-virtual {p3}, LPB0;->j()LgC0;

    move-result-object p3

    .line 5
    new-instance v1, LlC0;

    const/4 v2, -0x1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-direct {v1, v2}, LlC0;-><init>(Ljava/lang/Number;)V

    const-string v2, "paywall_product_index"

    invoke-static {p1, p3, v2, v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->moveNode(LgC0;LgC0;Ljava/lang/String;LPB0;)V

    .line 6
    new-instance v1, LlC0;

    const-string v2, "unknown"

    invoke-direct {v1, v2}, LlC0;-><init>(Ljava/lang/String;)V

    const-string v2, "adapty_product_id"

    invoke-static {p1, p3, v2, v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->moveNode(LgC0;LgC0;Ljava/lang/String;LPB0;)V

    .line 7
    const-string v1, "flow_product_id"

    invoke-static {p1, p3, v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->moveNodeIfExists(LgC0;LgC0;Ljava/lang/String;)V

    .line 8
    invoke-virtual {p1, v0, p3}, LgC0;->o(Ljava/lang/String;LPB0;)V

    .line 9
    invoke-virtual {p2, p1}, Lpf2;->fromJsonTree(LPB0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/models/AdaptyPaywallProduct;

    return-object p1
.end method

.method public bridge synthetic read(LpC0;Lpf2;Lpf2;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/AdaptyPaywallProductTypeAdapterFactory;->read(LpC0;Lpf2;Lpf2;)Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object p1

    return-object p1
.end method

.method public write(LHC0;Lcom/adapty/models/AdaptyPaywallProduct;Lpf2;Lpf2;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LHC0;",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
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
    const-string p3, "payload_data"

    invoke-virtual {p2, p3}, LgC0;->v(Ljava/lang/String;)LgC0;

    move-result-object v0

    .line 4
    const-string v1, "payloadData"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LlC0;

    const/4 v2, -0x1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-direct {v1, v2}, LlC0;-><init>(Ljava/lang/Number;)V

    const-string v2, "paywall_product_index"

    invoke-static {v0, p2, v2, v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->moveNode(LgC0;LgC0;Ljava/lang/String;LPB0;)V

    .line 5
    new-instance v1, LlC0;

    const-string v2, "unknown"

    invoke-direct {v1, v2}, LlC0;-><init>(Ljava/lang/String;)V

    const-string v2, "adapty_product_id"

    invoke-static {v0, p2, v2, v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->moveNode(LgC0;LgC0;Ljava/lang/String;LPB0;)V

    .line 6
    const-string v1, "flow_product_id"

    invoke-static {v0, p2, v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->moveNodeIfExists(LgC0;LgC0;Ljava/lang/String;)V

    .line 7
    invoke-virtual {p4, v0}, Lpf2;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "elementAdapter.toJson(payloadData)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lcom/adapty/internal/crossplatform/UtilsKt;->toBase64(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 8
    invoke-virtual {p2, p3, v0}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    invoke-virtual {p4, p1, p2}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic write(LHC0;Ljava/lang/Object;Lpf2;Lpf2;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/adapty/models/AdaptyPaywallProduct;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adapty/internal/crossplatform/AdaptyPaywallProductTypeAdapterFactory;->write(LHC0;Lcom/adapty/models/AdaptyPaywallProduct;Lpf2;Lpf2;)V

    return-void
.end method
