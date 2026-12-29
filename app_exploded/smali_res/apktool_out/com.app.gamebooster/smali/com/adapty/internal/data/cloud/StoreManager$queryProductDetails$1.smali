.class final Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.data.cloud.StoreManager$queryProductDetails$1"
    f = "StoreManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/data/cloud/StoreManager;->queryProductDetails(Ljava/util/List;J)Ly90;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "Lkotlin/jvm/functions/Function2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0007\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u00040\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0007\u0010\u0008"
    }
    d2 = {
        "Lcom/adapty/internal/data/cloud/ProductDetailsResult;",
        "subsResult",
        "Ly90;",
        "Lkotlin/Pair;",
        "",
        "Lcom/android/billingclient/api/ProductDetails;",
        "Lcom/android/billingclient/api/UnfetchedProduct;",
        "<anonymous>",
        "(Lcom/adapty/internal/data/cloud/ProductDetailsResult;)Ly90;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $maxAttemptCount:J

.field final synthetic $productList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/adapty/internal/data/cloud/StoreManager;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/data/cloud/StoreManager;Ljava/util/List;JLyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/data/cloud/StoreManager;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;J",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;->this$0:Lcom/adapty/internal/data/cloud/StoreManager;

    iput-object p2, p0, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;->$productList:Ljava/util/List;

    iput-wide p3, p0, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;->$maxAttemptCount:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;->this$0:Lcom/adapty/internal/data/cloud/StoreManager;

    iget-object v2, p0, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;->$productList:Ljava/util/List;

    iget-wide v3, p0, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;->$maxAttemptCount:J

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;-><init>(Lcom/adapty/internal/data/cloud/StoreManager;Ljava/util/List;JLyF;)V

    iput-object p1, v0, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;->L$0:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Lcom/adapty/internal/data/cloud/ProductDetailsResult;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/data/cloud/ProductDetailsResult;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, Lcom/adapty/internal/data/cloud/ProductDetailsResult;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;->invoke(Lcom/adapty/internal/data/cloud/ProductDetailsResult;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v0, p0, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;->label:I

    if-nez v0, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/internal/data/cloud/ProductDetailsResult;

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;->this$0:Lcom/adapty/internal/data/cloud/StoreManager;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;->$productList:Ljava/util/List;

    const-string v2, "inapp"

    iget-wide v3, p0, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;->$maxAttemptCount:J

    invoke-static {v0, v1, v2, v3, v4}, Lcom/adapty/internal/data/cloud/StoreManager;->access$queryProductDetailsForType(Lcom/adapty/internal/data/cloud/StoreManager;Ljava/util/List;Ljava/lang/String;J)Ly90;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1;->this$0:Lcom/adapty/internal/data/cloud/StoreManager;

    new-instance v2, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1$invokeSuspend$$inlined$map$1;

    invoke-direct {v2, v0, v1, p1}, Lcom/adapty/internal/data/cloud/StoreManager$queryProductDetails$1$invokeSuspend$$inlined$map$1;-><init>(Ly90;Lcom/adapty/internal/data/cloud/StoreManager;Lcom/adapty/internal/data/cloud/ProductDetailsResult;)V

    return-object v2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
