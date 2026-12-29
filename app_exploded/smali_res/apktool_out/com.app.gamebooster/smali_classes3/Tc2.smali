.class public final LTc2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lep0;
.implements LVl0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LTc2$a;
    }
.end annotation


# static fields
.field public static final m:LTc2$a;

.field public static n:I

.field public static o:Ljava/lang/Class;


# instance fields
.field public final a:LWl0;

.field public final b:LCo0;

.field public final c:LYn0;

.field public final d:LpD;

.field public final e:LLq0;

.field public f:LUc2;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/reflect/Method;

.field public i:Ljava/lang/reflect/Method;

.field public final j:Ljava/util/ArrayList;

.field public k:Z

.field public l:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LTc2$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LTc2$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, LTc2;->m:LTc2$a;

    const/16 v0, -0x63

    sput v0, LTc2;->n:I

    return-void
.end method

.method public constructor <init>(LWl0;LCo0;LYn0;LpD;LLq0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_prefs"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_operationRepo"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityModelStore"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTc2;->a:LWl0;

    iput-object p2, p0, LTc2;->b:LCo0;

    iput-object p3, p0, LTc2;->c:LYn0;

    iput-object p4, p0, LTc2;->d:LpD;

    iput-object p5, p0, LTc2;->e:LLq0;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LTc2;->j:Ljava/util/ArrayList;

    const/4 p1, 0x1

    iput-boolean p1, p0, LTc2;->k:Z

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 12

    const-string v0, "GTPlayerPurchases"

    iget-object v1, p0, LTc2;->b:LCo0;

    iget-object v2, p0, LTc2;->j:Ljava/util/ArrayList;

    iget-object v3, p0, LTc2;->e:LLq0;

    :try_start_0
    iget-object v4, p0, LTc2;->i:Ljava/lang/reflect/Method;

    if-nez v4, :cond_0

    sget-object v4, LTc2;->m:LTc2$a;

    sget-object v5, LTc2;->o:Ljava/lang/Class;

    invoke-static {v4, v5}, LTc2$a;->b(LTc2$a;Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    iput-object v4, p0, LTc2;->i:Ljava/lang/reflect/Method;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v5, 0x1

    invoke-virtual {v4, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto/16 :goto_3

    :cond_0
    :goto_0
    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    const-string v5, "ITEM_ID_LIST"

    invoke-virtual {v4, v5, p1}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    iget-object v5, p0, LTc2;->i:Ljava/lang/reflect/Method;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v6, p0, LTc2;->g:Ljava/lang/Object;

    const/4 v7, 0x3

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    iget-object v8, p0, LTc2;->a:LWl0;

    check-cast v8, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v8, v8, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v8}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v8

    const-string v9, "inapp"

    filled-new-array {v7, v8, v9, v4}, [Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v5, v6, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    const-string v5, "null cannot be cast to non-null type android.os.Bundle"

    invoke-static {v4, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Landroid/os/Bundle;

    const-string v5, "RESPONSE_CODE"

    invoke-virtual {v4, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v5

    if-nez v5, :cond_4

    const-string v5, "DETAILS_LIST"

    invoke-virtual {v4, v5}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v4

    new-instance v5, Ljava/util/LinkedHashMap;

    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    new-instance v7, Lorg/json/JSONObject;

    invoke-direct {v7, v6}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v6, "productId"

    invoke-virtual {v7, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v8, "price_currency_code"

    invoke-virtual {v7, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    new-instance v9, Ljava/math/BigDecimal;

    const-string v10, "price_amount_micros"

    invoke-virtual {v7, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-direct {v9, v7}, Ljava/math/BigDecimal;-><init>(Ljava/lang/String;)V

    new-instance v7, Ljava/math/BigDecimal;

    const v10, 0xf4240

    invoke-direct {v7, v10}, Ljava/math/BigDecimal;-><init>(I)V

    invoke-virtual {v9, v7}, Ljava/math/BigDecimal;->divide(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    move-result-object v7

    const-string v9, "divide(...)"

    invoke-static {v7, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v9, Ljv1;

    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {v9, v6, v8, v7}, Ljv1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;)V

    invoke-interface {v5, v6, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_1
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-interface {v5, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-virtual {v5, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_3
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_4

    iget-object p1, p0, LTc2;->c:LYn0;

    move-object v4, v3

    new-instance v3, LZc2;

    iget-object v5, p0, LTc2;->d:LpD;

    invoke-virtual {v5}, LmV1;->a()LQ01;

    move-result-object v5

    check-cast v5, LoD;

    invoke-virtual {v5}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4}, LmV1;->a()LQ01;

    move-result-object v6

    check-cast v6, LKq0;

    invoke-virtual {v6}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4}, LmV1;->a()LQ01;

    move-result-object v4

    check-cast v4, LKq0;

    invoke-virtual {v4}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v4

    iget-boolean v7, p0, LTc2;->k:Z

    new-instance v8, Ljava/math/BigDecimal;

    const/4 v10, 0x0

    invoke-direct {v8, v10}, Ljava/math/BigDecimal;-><init>(I)V

    move-object v11, v6

    move-object v6, v4

    move-object v4, v5

    move-object v5, v11

    invoke-direct/range {v3 .. v9}, LZc2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/math/BigDecimal;Ljava/util/List;)V

    invoke-static {p1, v3}, LH02;->u(LYn0;LSf1;)V

    invoke-virtual {v2, p2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    const-string p1, "purchaseTokens"

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    move-object v2, v1

    check-cast v2, Llr1;

    invoke-virtual {v2, p2, v0, p1}, Llr1;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "ExistingPurchases"

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    check-cast v1, Llr1;

    invoke-virtual {v1, p2, v0, p1}, Llr1;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    iput-boolean v10, p0, LTc2;->k:Z

    iput-boolean v10, p0, LTc2;->l:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_4
    return-void

    :goto_3
    const-string p2, "Failed to track IAP purchases"

    invoke-static {p2, p1}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final b()V
    .locals 4

    iget-object v0, p0, LTc2;->f:LUc2;

    if-nez v0, :cond_0

    new-instance v0, LUc2;

    invoke-direct {v0, p0}, LUc2;-><init>(LTc2;)V

    iput-object v0, p0, LTc2;->f:LUc2;

    new-instance v1, Landroid/content/Intent;

    const-string v2, "com.android.vending.billing.InAppBillingService.BIND"

    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v2, "com.android.vending"

    invoke-virtual {v1, v2}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    iget-object v2, p0, LTc2;->a:LWl0;

    check-cast v2, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v2, v2, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const/4 v3, 0x1

    invoke-virtual {v2, v1, v0, v3}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    return-void

    :cond_0
    iget-object v0, p0, LTc2;->g:Ljava/lang/Object;

    if-eqz v0, :cond_2

    iget-boolean v0, p0, LTc2;->l:Z

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, LeA1;

    const/16 v2, 0x19

    invoke-direct {v1, p0, v2}, LeA1;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :cond_2
    :goto_0
    return-void
.end method

.method public final g()V
    .locals 0

    return-void
.end method

.method public final p(Z)V
    .locals 0

    invoke-virtual {p0}, LTc2;->b()V

    return-void
.end method

.method public final start()V
    .locals 9

    const-string v0, "GTPlayerPurchases"

    iget-object v1, p0, LTc2;->b:LCo0;

    iget-object v2, p0, LTc2;->a:LWl0;

    check-cast v2, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v3, v2, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    sget-object v4, LTc2;->m:LTc2$a;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v4, LTc2;->n:I

    const/16 v5, -0x63

    if-ne v4, v5, :cond_0

    const-string v4, "com.android.vending.BILLING"

    invoke-virtual {v3, v4}, Landroid/content/Context;->checkCallingOrSelfPermission(Ljava/lang/String;)I

    move-result v3

    sput v3, LTc2;->n:I

    :cond_0
    const/4 v3, 0x0

    :try_start_0
    sget v4, LTc2;->n:I

    if-nez v4, :cond_1

    const-string v4, "com.android.vending.billing.IInAppBillingService"

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    sput-object v4, LTc2;->o:Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    sget v4, LTc2;->n:I

    if-nez v4, :cond_5

    :try_start_1
    const-string v4, "purchaseTokens"

    const-string v5, "[]"

    move-object v6, v1

    check-cast v6, Llr1;

    invoke-virtual {v6, v0, v4, v5}, Llr1;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    new-instance v5, Lorg/json/JSONArray;

    invoke-direct {v5, v4}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    move-result v4

    move v6, v3

    :goto_0
    if-ge v6, v4, :cond_2

    iget-object v7, p0, LTc2;->j:Ljava/util/ArrayList;

    invoke-virtual {v5, v6}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_2
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    move-result v4

    if-nez v4, :cond_3

    const/4 v3, 0x1

    :cond_3
    iput-boolean v3, p0, LTc2;->k:Z

    if-eqz v3, :cond_4

    const-string v3, "ExistingPurchases"

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    check-cast v1, Llr1;

    invoke-virtual {v1, v0, v3, v4}, Llr1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iput-boolean v0, p0, LTc2;->k:Z
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    :cond_4
    :goto_2
    invoke-virtual {v2, p0}, Lcom/onesignal/core/internal/application/impl/a;->b(LVl0;)V

    invoke-virtual {p0}, LTc2;->b()V

    :cond_5
    return-void

    :catchall_0
    sput v3, LTc2;->n:I

    return-void
.end method
