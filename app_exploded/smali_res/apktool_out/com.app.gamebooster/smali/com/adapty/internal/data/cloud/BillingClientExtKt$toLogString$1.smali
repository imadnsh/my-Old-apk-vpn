.class final Lcom/adapty/internal/data/cloud/BillingClientExtKt$toLogString$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/data/cloud/BillingClientExtKt;->toLogString(Ljava/util/List;)Ljava/lang/String;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\u0008\u0004"
    }
    d2 = {
        "<anonymous>",
        "",
        "product",
        "Lcom/android/billingclient/api/UnfetchedProduct;",
        "invoke"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/adapty/internal/data/cloud/BillingClientExtKt$toLogString$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/internal/data/cloud/BillingClientExtKt$toLogString$1;

    invoke-direct {v0}, Lcom/adapty/internal/data/cloud/BillingClientExtKt$toLogString$1;-><init>()V

    sput-object v0, Lcom/adapty/internal/data/cloud/BillingClientExtKt$toLogString$1;->INSTANCE:Lcom/adapty/internal/data/cloud/BillingClientExtKt$toLogString$1;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Lcom/android/billingclient/api/UnfetchedProduct;)Ljava/lang/CharSequence;
    .locals 3

    const-string v0, "product"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/android/billingclient/api/UnfetchedProduct;->getStatusCode()I

    move-result v0

    const/4 v1, 0x2

    if-eq v0, v1, :cond_2

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    .line 3
    invoke-virtual {p1}, Lcom/android/billingclient/api/UnfetchedProduct;->getStatusCode()I

    move-result v0

    const-string v1, "UNKNOWN ("

    const-string v2, ")"

    .line 4
    invoke-static {v0, v1, v2}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 5
    :cond_0
    const-string v0, "NO_ELIGIBLE_OFFER"

    goto :goto_0

    .line 6
    :cond_1
    const-string v0, "PRODUCT_NOT_FOUND"

    goto :goto_0

    .line 7
    :cond_2
    const-string v0, "INVALID_PRODUCT_ID_FORMAT"

    .line 8
    :goto_0
    invoke-virtual {p1}, Lcom/android/billingclient/api/UnfetchedProduct;->getProductId()Ljava/lang/String;

    move-result-object p1

    const-string v1, ": "

    .line 9
    invoke-static {p1, v1, v0}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/android/billingclient/api/UnfetchedProduct;

    invoke-virtual {p0, p1}, Lcom/adapty/internal/data/cloud/BillingClientExtKt$toLogString$1;->invoke(Lcom/android/billingclient/api/UnfetchedProduct;)Ljava/lang/CharSequence;

    move-result-object p1

    return-object p1
.end method
