.class public final Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1;->collect(LA90;LyF;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LA90;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\u0008\u0000\u0010\u0000\"\u0004\u0008\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "T",
        "R",
        "value",
        "LTi2;",
        "emit",
        "(Ljava/lang/Object;LyF;)Ljava/lang/Object;",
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
.field final synthetic $productPalMappings$inlined:Lcom/adapty/internal/data/models/ProductPALMappings;

.field final synthetic $this_unsafeFlow:LA90;

.field final synthetic $unsyncedValidateData$inlined:Ljava/util/Map;


# direct methods
.method public constructor <init>(LA90;Ljava/util/Map;Lcom/adapty/internal/data/models/ProductPALMappings;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1$2;->$this_unsafeFlow:LA90;

    iput-object p2, p0, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1$2;->$unsyncedValidateData$inlined:Ljava/util/Map;

    iput-object p3, p0, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1$2;->$productPalMappings$inlined:Lcom/adapty/internal/data/models/ProductPALMappings;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    instance-of v2, v1, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1$2$1;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1$2$1;

    iget v3, v2, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1$2$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1$2$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1$2$1;

    invoke-direct {v2, v0, v1}, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1$2$1;-><init>(Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1$2;LyF;)V

    :goto_0
    iget-object v1, v2, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1$2$1;->result:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1$2$1;->label:I

    const/4 v5, 0x1

    if-eqz v4, :cond_2

    if-ne v4, v5, :cond_1

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_b

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v1, v0, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1$2;->$this_unsafeFlow:LA90;

    move-object/from16 v4, p1

    check-cast v4, Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_3

    move v0, v5

    :goto_1
    const/4 v7, 0x0

    goto/16 :goto_a

    :cond_3
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    const/4 v6, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_b

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/android/billingclient/api/Purchase;

    invoke-virtual {v10}, Lcom/android/billingclient/api/Purchase;->getProducts()Ljava/util/List;

    move-result-object v14

    const-string v15, "currentPurchase.products"

    invoke-static {v14, v15}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v14}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    if-nez v14, :cond_4

    :goto_3
    move-object v9, v4

    const-wide/16 v19, 0x0

    goto/16 :goto_8

    :cond_4
    iget-object v15, v0, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1$2;->$unsyncedValidateData$inlined:Ljava/util/Map;

    invoke-interface {v15, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;

    if-nez v15, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {v15}, Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;->getBasePlanId()Ljava/lang/String;

    move-result-object v7

    const-wide/16 v19, 0x0

    invoke-static {v14, v7}, Lcom/adapty/internal/utils/UtilsKt;->combinedProductId(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    iget-object v9, v0, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1$2;->$productPalMappings$inlined:Lcom/adapty/internal/data/models/ProductPALMappings;

    invoke-virtual {v9}, Lcom/adapty/internal/data/models/ProductPALMappings;->getItems()Ljava/util/Map;

    move-result-object v9

    invoke-interface {v9, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/adapty/internal/data/models/ProductPALMappings$Item;

    if-eqz v8, :cond_9

    const-string v9, "nonsubscriptions"

    const-string v5, "uncategorised"

    const-string v0, "consumable"

    filled-new-array {v0, v9, v5}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v8}, Lcom/adapty/internal/data/models/ProductPALMappings$Item;->getProductType()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v0, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_4

    :cond_6
    const/4 v8, 0x0

    :goto_4
    if-eqz v8, :cond_9

    sget-object v0, LZX;->b:LYX;

    invoke-virtual {v8}, Lcom/adapty/internal/data/models/ProductPALMappings$Item;->getProductType()Ljava/lang/String;

    move-result-object v5

    move-object v9, v4

    invoke-static {v0, v5}, Lcom/adapty/internal/utils/UtilsKt;->fromProductType(LYX;Ljava/lang/String;)J

    move-result-wide v4

    new-instance v0, LZX;

    invoke-direct {v0, v4, v5}, LZX;-><init>(J)V

    cmp-long v4, v4, v19

    if-lez v4, :cond_7

    goto :goto_5

    :cond_7
    const/4 v0, 0x0

    :goto_5
    if-eqz v0, :cond_a

    iget-wide v4, v0, LZX;->a:J

    invoke-static {v4, v5}, LZX;->h(J)Z

    move-result v0

    if-eqz v0, :cond_8

    const-wide v4, 0x7fffffffffffffffL

    goto :goto_6

    :cond_8
    invoke-virtual {v10}, Lcom/android/billingclient/api/Purchase;->getPurchaseTime()J

    move-result-wide v21

    invoke-static {v4, v5}, LZX;->f(J)J

    move-result-wide v4

    add-long v4, v4, v21

    :goto_6
    cmp-long v0, v4, v17

    if-lez v0, :cond_a

    invoke-virtual {v15}, Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;->getOfferId()Ljava/lang/String;

    move-result-object v13

    move-object/from16 v0, p0

    move-wide/from16 v17, v4

    move-object v12, v7

    move-object v6, v8

    move-object v4, v9

    move-object/from16 v16, v10

    move-object v11, v14

    :goto_7
    const/4 v5, 0x1

    goto/16 :goto_2

    :cond_9
    move-object v9, v4

    :cond_a
    :goto_8
    move-object/from16 v0, p0

    move-object v4, v9

    goto :goto_7

    :cond_b
    if-eqz v6, :cond_d

    if-eqz v11, :cond_d

    if-nez v16, :cond_c

    goto :goto_9

    :cond_c
    new-instance v10, Lcom/adapty/internal/data/models/ProductPALMappings$ItemExtended;

    invoke-virtual {v6}, Lcom/adapty/internal/data/models/ProductPALMappings$Item;->getAccessLevelId()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v6}, Lcom/adapty/internal/data/models/ProductPALMappings$Item;->getProductType()Ljava/lang/String;

    move-result-object v15

    invoke-direct/range {v10 .. v18}, Lcom/adapty/internal/data/models/ProductPALMappings$ItemExtended;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/Purchase;J)V

    move-object v7, v10

    const/4 v0, 0x1

    goto :goto_a

    :cond_d
    :goto_9
    const/4 v0, 0x1

    goto/16 :goto_1

    :goto_a
    iput v0, v2, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1$2$1;->label:I

    invoke-interface {v1, v7, v2}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_e

    return-object v3

    :cond_e
    :goto_b
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
