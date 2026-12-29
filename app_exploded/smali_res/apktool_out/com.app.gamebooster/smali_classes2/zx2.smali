.class public final Lzx2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/ironsource/sdk/controller/k$a;

.field public final b:Lcom/ironsource/sdk/controller/k$b;


# direct methods
.method public constructor <init>()V
    .locals 2

    new-instance v0, Lcom/ironsource/sdk/controller/k$a;

    invoke-direct {v0}, Lcom/ironsource/sdk/controller/k$a;-><init>()V

    new-instance v1, Lcom/ironsource/sdk/controller/k$b;

    invoke-direct {v1}, Lcom/ironsource/sdk/controller/k$b;-><init>()V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lzx2;->a:Lcom/ironsource/sdk/controller/k$a;

    iput-object v1, p0, Lzx2;->b:Lcom/ironsource/sdk/controller/k$b;

    return-void
.end method

.method public static synthetic d(Lcom/ironsource/O5;Lcom/ironsource/G9;)V
    .locals 1

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-static {p0, p1, v0}, Lzx2;->e(Lcom/ironsource/O5;Lcom/ironsource/G9;Ljava/util/LinkedHashMap;)V

    return-void
.end method

.method public static e(Lcom/ironsource/O5;Lcom/ironsource/G9;Ljava/util/LinkedHashMap;)V
    .locals 3

    const-string v0, "strategy:"

    :try_start_0
    const-string v1, "ext1"

    invoke-virtual {p1}, Lcom/ironsource/G9;->c()I

    move-result p1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p1, Lcom/ironsource/N5;

    new-instance v0, Lorg/json/JSONObject;

    invoke-static {p2}, LfW0;->u0(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p2

    invoke-direct {v0, p2}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    invoke-direct {p1, p0, v0}, Lcom/ironsource/N5;-><init>(Lcom/ironsource/O5;Lorg/json/JSONObject;)V

    sget-object p0, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {p0}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object p0

    invoke-interface {p0}, Lcom/ironsource/Y7;->q()Lcom/ironsource/O1;

    move-result-object p0

    invoke-virtual {p0, p1}, Lcom/ironsource/B3;->a(Lcom/ironsource/N5;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p0

    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object p1

    invoke-virtual {p1, p0}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    return-void
.end method

.method public static safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Landroid/app/Activity;Landroid/content/Intent;I)V
    .locals 1
    .param p0, "p0"    # Landroid/app/Activity;
    .param p1, "p1"    # Landroid/content/Intent;
    .param p2, "p2"    # I

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    return-void
.end method

.method public static safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Landroid/app/Activity;Landroid/content/Intent;)V
    .locals 1
    .param p0, "p0"    # Landroid/app/Activity;
    .param p1, "p1"    # Landroid/content/Intent;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Lcom/ironsource/E9;)Ljp2;
    .locals 5

    const-string v0, "reason"

    const-string v1, "context"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    sget-object v1, Lcom/ironsource/O5;->c7:Lcom/ironsource/O5;

    invoke-virtual {p2}, Lcom/ironsource/E9;->g()Lcom/ironsource/G9;

    move-result-object v2

    invoke-static {v1, v2}, Lzx2;->d(Lcom/ironsource/O5;Lcom/ironsource/G9;)V

    invoke-virtual {p2}, Lcom/ironsource/E9;->h()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    const-string p1, "storeUrl is empty"

    sget-object v1, Lcom/ironsource/O5;->e7:Lcom/ironsource/O5;

    invoke-virtual {p2}, Lcom/ironsource/E9;->g()Lcom/ironsource/G9;

    move-result-object v2

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3}, [Lkotlin/Pair;

    move-result-object v3

    invoke-static {v3}, LfW0;->l0([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object v3

    invoke-static {v1, v2, v3}, Lzx2;->e(Lcom/ironsource/O5;Lcom/ironsource/G9;Ljava/util/LinkedHashMap;)V

    new-instance v1, Lvw2;

    invoke-direct {v1, p1}, Lvw2;-><init>(Ljava/lang/String;)V

    return-object v1

    :catch_0
    move-exception p1

    goto/16 :goto_0

    :cond_0
    instance-of v1, p1, Landroid/app/Activity;

    if-nez v1, :cond_1

    const-string p1, "context is not an Activity"

    sget-object v1, Lcom/ironsource/O5;->e7:Lcom/ironsource/O5;

    invoke-virtual {p2}, Lcom/ironsource/E9;->g()Lcom/ironsource/G9;

    move-result-object v2

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3}, [Lkotlin/Pair;

    move-result-object v3

    invoke-static {v3}, LfW0;->l0([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object v3

    invoke-static {v1, v2, v3}, Lzx2;->e(Lcom/ironsource/O5;Lcom/ironsource/G9;Ljava/util/LinkedHashMap;)V

    new-instance v1, Lvw2;

    invoke-direct {v1, p1}, Lvw2;-><init>(Ljava/lang/String;)V

    return-object v1

    :cond_1
    invoke-virtual {p0, p2}, Lzx2;->c(Lcom/ironsource/E9;)Landroid/content/Intent;

    move-result-object v1

    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    move-result-object v2

    if-eqz v2, :cond_4

    invoke-virtual {p2}, Lcom/ironsource/E9;->g()Lcom/ironsource/G9;

    move-result-object v2

    sget-object v3, Lhx2;->a:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v2, v3, v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v3, 0x1

    sget-object v4, Lww2;->c:Lww2;

    if-eq v2, v3, :cond_3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_2

    :try_start_1
    check-cast p1, Landroid/app/Activity;

    iget-object v2, p0, Lzx2;->b:Lcom/ironsource/sdk/controller/k$b;

    invoke-interface {v2, p1}, Lcom/ironsource/h;->a(Landroid/content/Context;)Landroid/content/Intent;

    move-result-object v2

    const-string v3, "inline_store_intent"

    invoke-virtual {v2, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    invoke-static {p1, v2}, Lzx2;->safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Landroid/app/Activity;Landroid/content/Intent;)V

    sget-object p1, Lcom/ironsource/O5;->f7:Lcom/ironsource/O5;

    sget-object v1, Lcom/ironsource/G9;->c:Lcom/ironsource/G9;

    invoke-static {p1, v1}, Lzx2;->d(Lcom/ironsource/O5;Lcom/ironsource/G9;)V

    return-object v4

    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_3
    check-cast p1, Landroid/app/Activity;

    const v2, 0x2f5394fa

    invoke-static {p1, v1, v2}, Lzx2;->safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Landroid/app/Activity;Landroid/content/Intent;I)V

    sget-object p1, Lcom/ironsource/O5;->d7:Lcom/ironsource/O5;

    sget-object v1, Lcom/ironsource/G9;->d:Lcom/ironsource/G9;

    invoke-static {p1, v1}, Lzx2;->d(Lcom/ironsource/O5;Lcom/ironsource/G9;)V

    return-object v4

    :cond_4
    const-string p1, "Failed to resolve for packageManager"

    sget-object v1, Lcom/ironsource/O5;->e7:Lcom/ironsource/O5;

    invoke-virtual {p2}, Lcom/ironsource/E9;->g()Lcom/ironsource/G9;

    move-result-object v2

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3}, [Lkotlin/Pair;

    move-result-object v3

    invoke-static {v3}, LfW0;->l0([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object v3

    invoke-static {v1, v2, v3}, Lzx2;->e(Lcom/ironsource/O5;Lcom/ironsource/G9;Ljava/util/LinkedHashMap;)V

    new-instance v1, Lvw2;

    invoke-direct {v1, p1}, Lvw2;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object v1

    :goto_0
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v1

    invoke-virtual {v1, p1}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Failed to open inline store: "

    invoke-static {v2, v1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    sget-object v2, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    sget-object p1, Lcom/ironsource/O5;->e7:Lcom/ironsource/O5;

    invoke-virtual {p2}, Lcom/ironsource/E9;->g()Lcom/ironsource/G9;

    move-result-object p2

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LfW0;->l0([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object v0

    invoke-static {p1, p2, v0}, Lzx2;->e(Lcom/ironsource/O5;Lcom/ironsource/G9;Ljava/util/LinkedHashMap;)V

    new-instance p1, Lvw2;

    invoke-direct {p1, v1}, Lvw2;-><init>(Ljava/lang/String;)V

    return-object p1
.end method

.method public final b(Landroid/content/Context;Lcom/ironsource/G9;)Ljp2;
    .locals 4

    const-string v0, "reason"

    const-string v1, "context"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "strategy"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    sget-object v1, Lcom/ironsource/O5;->i7:Lcom/ironsource/O5;

    invoke-static {v1, p2}, Lzx2;->d(Lcom/ironsource/O5;Lcom/ironsource/G9;)V

    instance-of v1, p1, Landroid/app/Activity;

    if-nez v1, :cond_0

    const-string p1, "context is not an Activity"

    sget-object v1, Lcom/ironsource/O5;->k7:Lcom/ironsource/O5;

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2}, [Lkotlin/Pair;

    move-result-object v2

    invoke-static {v2}, LfW0;->l0([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object v2

    invoke-static {v1, p2, v2}, Lzx2;->e(Lcom/ironsource/O5;Lcom/ironsource/G9;Ljava/util/LinkedHashMap;)V

    new-instance v1, Lvw2;

    invoke-direct {v1, p1}, Lvw2;-><init>(Ljava/lang/String;)V

    return-object v1

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_0
    sget-object v1, Lhx2;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v1, v1, v2

    const/4 v2, 0x1

    if-eq v1, v2, :cond_2

    const/4 v3, 0x2

    if-ne v1, v3, :cond_1

    new-instance v1, Landroid/content/Intent;

    const-class v3, Lcom/unity3d/ironsourceads/internal/services/InlineStoreActivity;

    invoke-direct {v1, p1, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    goto :goto_0

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_2
    new-instance v1, Landroid/content/Intent;

    const-class v3, Lcom/ironsource/sdk/controller/ControllerActivity;

    invoke-direct {v1, p1, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    :goto_0
    const/high16 v3, 0x24000000

    invoke-virtual {v1, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    const-string v3, "destroy_inline_store"

    invoke-virtual {v1, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    check-cast p1, Landroid/app/Activity;

    invoke-static {p1, v1}, Lzx2;->safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Landroid/app/Activity;Landroid/content/Intent;)V

    sget-object p1, Lcom/ironsource/O5;->j7:Lcom/ironsource/O5;

    invoke-static {p1, p2}, Lzx2;->d(Lcom/ironsource/O5;Lcom/ironsource/G9;)V

    sget-object p1, Lww2;->c:Lww2;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :goto_1
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v1

    invoke-virtual {v1, p1}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Failed to destroy inline store: "

    invoke-static {v2, v1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    sget-object v2, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    sget-object p1, Lcom/ironsource/O5;->k7:Lcom/ironsource/O5;

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LfW0;->l0([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object v0

    invoke-static {p1, p2, v0}, Lzx2;->e(Lcom/ironsource/O5;Lcom/ironsource/G9;Ljava/util/LinkedHashMap;)V

    new-instance p1, Lvw2;

    invoke-direct {p1, v1}, Lvw2;-><init>(Ljava/lang/String;)V

    return-object p1
.end method

.method public final c(Lcom/ironsource/E9;)Landroid/content/Intent;
    .locals 5

    iget-object v0, p0, Lzx2;->a:Lcom/ironsource/sdk/controller/k$a;

    invoke-interface {v0}, Lcom/ironsource/g;->a()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {p1}, Lcom/ironsource/E9;->f()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p1}, Lcom/ironsource/E9;->h()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    invoke-virtual {p1}, Lcom/ironsource/E9;->e()Lorg/json/JSONObject;

    move-result-object p1

    if-eqz p1, :cond_6

    invoke-virtual {p1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Ljava/lang/String;

    if-eqz v4, :cond_0

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v0, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto :goto_0

    :cond_0
    instance-of v4, v3, Ljava/lang/Boolean;

    if-eqz v4, :cond_1

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    invoke-virtual {v0, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    goto :goto_0

    :cond_1
    instance-of v4, v3, Ljava/lang/Integer;

    if-eqz v4, :cond_2

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    invoke-virtual {v0, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    goto :goto_0

    :cond_2
    instance-of v4, v3, Ljava/lang/Long;

    if-eqz v4, :cond_3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    invoke-virtual {v0, v2, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    goto :goto_0

    :cond_3
    instance-of v4, v3, Ljava/lang/Float;

    if-eqz v4, :cond_4

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-virtual {v0, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;F)Landroid/content/Intent;

    goto :goto_0

    :cond_4
    instance-of v4, v3, Ljava/lang/Double;

    if-eqz v4, :cond_5

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v3

    invoke-virtual {v0, v2, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;D)Landroid/content/Intent;

    goto :goto_0

    :cond_5
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto :goto_0

    :cond_6
    return-object v0
.end method
