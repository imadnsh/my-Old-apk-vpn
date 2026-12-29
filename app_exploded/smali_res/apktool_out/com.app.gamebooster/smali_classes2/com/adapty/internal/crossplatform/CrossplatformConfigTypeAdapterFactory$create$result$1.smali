.class public final Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory$create$result$1;
.super Lpf2;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory;->create(LTi0;LRg2;)Lpf2;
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
        "com/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory$create$result$1",
        "Lpf2;",
        "Lcom/adapty/internal/crossplatform/CrossplatformConfig;",
        "LHC0;",
        "out",
        "value",
        "LTi2;",
        "write",
        "(LHC0;Lcom/adapty/internal/crossplatform/CrossplatformConfig;)V",
        "LpC0;",
        "in",
        "read",
        "(LpC0;)Lcom/adapty/internal/crossplatform/CrossplatformConfig;",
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
.field final synthetic $delegateConfigAdapter:Lpf2;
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

.field final synthetic $gson:LTi0;

.field final synthetic this$0:Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory;


# direct methods
.method public constructor <init>(Lpf2;Lpf2;Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory;LTi0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lpf2;",
            "Lpf2;",
            "Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory;",
            "LTi0;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory$create$result$1;->$delegateConfigAdapter:Lpf2;

    iput-object p2, p0, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    iput-object p3, p0, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory;

    iput-object p4, p0, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory$create$result$1;->$gson:LTi0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public read(LpC0;)Lcom/adapty/internal/crossplatform/CrossplatformConfig;
    .locals 5

    const-string v0, "in"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    invoke-virtual {v0, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LPB0;

    invoke-virtual {p1}, LPB0;->j()LgC0;

    move-result-object p1

    .line 3
    new-instance v0, LgC0;

    invoke-direct {v0}, LgC0;-><init>()V

    const-string v1, "base_config"

    invoke-virtual {p1, v1, v0}, LgC0;->o(Ljava/lang/String;LPB0;)V

    .line 4
    const-string v1, "api_key"

    invoke-static {p1, v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->removeNode(LgC0;Ljava/lang/String;)Lkotlin/Pair;

    move-result-object v1

    .line 5
    iget-object v2, v1, Lkotlin/Pair;->b:Ljava/lang/Object;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    move-object v1, v3

    :goto_0
    if-nez v1, :cond_1

    return-object v3

    .line 6
    :cond_1
    invoke-static {v0, v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->addNodeIfNotEmpty(LgC0;Lkotlin/Pair;)V

    .line 7
    new-instance v2, LlC0;

    .line 8
    iget-object v1, v1, Lkotlin/Pair;->b:Ljava/lang/Object;

    .line 9
    check-cast v1, LPB0;

    invoke-virtual {v1}, LPB0;->n()Ljava/lang/String;

    move-result-object v1

    const-string v3, "apiKeyNode.second.asString"

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "."

    filled-new-array {v3}, [Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x6

    invoke-static {v1, v3, v4}, Lx12;->X0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    move-result-object v1

    const/4 v3, 0x0

    invoke-static {v3, v1}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_2

    const-string v1, ""

    :cond_2
    invoke-direct {v2, v1}, LlC0;-><init>(Ljava/lang/String;)V

    .line 10
    new-instance v1, Lkotlin/Pair;

    const-string v3, "api_key_prefix"

    invoke-direct {v1, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 11
    invoke-static {v0, v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->addNodeIfNotEmpty(LgC0;Lkotlin/Pair;)V

    .line 12
    const-string v1, "customer_user_id"

    invoke-static {p1, v0, v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->moveNodeIfExists(LgC0;LgC0;Ljava/lang/String;)V

    .line 13
    new-instance v1, LlC0;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v1, v2}, LlC0;-><init>(Ljava/lang/Boolean;)V

    const-string v3, "observer_mode"

    invoke-static {p1, v0, v3, v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->moveNode(LgC0;LgC0;Ljava/lang/String;LPB0;)V

    .line 14
    new-instance v1, LlC0;

    invoke-direct {v1, v2}, LlC0;-><init>(Ljava/lang/Boolean;)V

    const-string v3, "ip_address_collection_disabled"

    invoke-static {p1, v0, v3, v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->moveNode(LgC0;LgC0;Ljava/lang/String;LPB0;)V

    .line 15
    const-string v1, "customer_identity_parameters"

    invoke-static {p1, v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->removeNode(LgC0;Ljava/lang/String;)Lkotlin/Pair;

    move-result-object v1

    .line 16
    iget-object v1, v1, Lkotlin/Pair;->b:Ljava/lang/Object;

    .line 17
    check-cast v1, LPB0;

    .line 18
    instance-of v3, v1, LgC0;

    if-eqz v3, :cond_3

    .line 19
    check-cast v1, LgC0;

    const-string v3, "obfuscated_account_id"

    invoke-static {v1, v3}, Lcom/adapty/internal/crossplatform/UtilsKt;->removeNode(LgC0;Ljava/lang/String;)Lkotlin/Pair;

    move-result-object v1

    .line 20
    const-string v3, "gp_obfuscated_account_id"

    invoke-static {v1, v3}, Lkotlin/Pair;->a(Lkotlin/Pair;Ljava/lang/String;)Lkotlin/Pair;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->addNodeIfNotEmpty(LgC0;Lkotlin/Pair;)V

    .line 21
    :cond_3
    const-string v1, "google_adid_collection_disabled"

    invoke-static {p1, v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->removeNode(LgC0;Ljava/lang/String;)Lkotlin/Pair;

    move-result-object v1

    .line 22
    const-string v3, "ad_id_collection_disabled"

    invoke-static {v1, v3}, Lkotlin/Pair;->a(Lkotlin/Pair;Ljava/lang/String;)Lkotlin/Pair;

    move-result-object v1

    new-instance v3, LlC0;

    invoke-direct {v3, v2}, LlC0;-><init>(Ljava/lang/Boolean;)V

    invoke-static {v0, v1, v3}, Lcom/adapty/internal/crossplatform/UtilsKt;->addNode(LgC0;Lkotlin/Pair;LPB0;)V

    .line 23
    const-string v1, "google_enable_pending_prepaid_plans"

    invoke-static {p1, v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->removeNode(LgC0;Ljava/lang/String;)Lkotlin/Pair;

    move-result-object v1

    .line 24
    const-string v3, "enable_pending_prepaid_plans"

    invoke-static {v1, v3}, Lkotlin/Pair;->a(Lkotlin/Pair;Ljava/lang/String;)Lkotlin/Pair;

    move-result-object v1

    new-instance v3, LlC0;

    invoke-direct {v3, v2}, LlC0;-><init>(Ljava/lang/Boolean;)V

    invoke-static {v0, v1, v3}, Lcom/adapty/internal/crossplatform/UtilsKt;->addNode(LgC0;Lkotlin/Pair;LPB0;)V

    .line 25
    const-string v1, "google_local_access_level_allowed"

    invoke-static {p1, v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->removeNode(LgC0;Ljava/lang/String;)Lkotlin/Pair;

    move-result-object v1

    .line 26
    const-string v3, "allow_local_p_a_l"

    invoke-static {v1, v3}, Lkotlin/Pair;->a(Lkotlin/Pair;Ljava/lang/String;)Lkotlin/Pair;

    move-result-object v1

    new-instance v3, LlC0;

    invoke-direct {v3, v2}, LlC0;-><init>(Ljava/lang/Boolean;)V

    invoke-static {v0, v1, v3}, Lcom/adapty/internal/crossplatform/UtilsKt;->addNode(LgC0;Lkotlin/Pair;LPB0;)V

    .line 27
    new-instance v1, LlC0;

    const-string v2, "default"

    invoke-direct {v1, v2}, LlC0;-><init>(Ljava/lang/String;)V

    const-string v2, "server_cluster"

    invoke-static {p1, v0, v2, v1}, Lcom/adapty/internal/crossplatform/UtilsKt;->moveNode(LgC0;LgC0;Ljava/lang/String;LPB0;)V

    .line 28
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory;

    invoke-static {v0}, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory;->access$getHasAdaptyUi$p(Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 29
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory$create$result$1;->$gson:LTi0;

    .line 30
    iget-object v1, p0, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory;

    const-class v2, Lcom/adapty/internal/crossplatform/CrossplatformConfigWithUi;

    .line 31
    invoke-static {v2}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object v2

    .line 32
    invoke-virtual {v0, v1, v2}, LTi0;->h(Lqf2;LRg2;)Lpf2;

    move-result-object v0

    .line 33
    invoke-virtual {v0, p1}, Lpf2;->fromJsonTree(LPB0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/crossplatform/CrossplatformConfig;

    return-object p1

    .line 34
    :cond_4
    const-string v0, "media_cache"

    invoke-virtual {p1, v0}, LgC0;->x(Ljava/lang/String;)LPB0;

    .line 35
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory$create$result$1;->$delegateConfigAdapter:Lpf2;

    invoke-virtual {v0, p1}, Lpf2;->fromJsonTree(LPB0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/crossplatform/CrossplatformConfig;

    return-object p1
.end method

.method public bridge synthetic read(LpC0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory$create$result$1;->read(LpC0;)Lcom/adapty/internal/crossplatform/CrossplatformConfig;

    move-result-object p1

    return-object p1
.end method

.method public write(LHC0;Lcom/adapty/internal/crossplatform/CrossplatformConfig;)V
    .locals 1

    const-string v0, "out"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory$create$result$1;->$delegateConfigAdapter:Lpf2;

    invoke-virtual {v0, p1, p2}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic write(LHC0;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/adapty/internal/crossplatform/CrossplatformConfig;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory$create$result$1;->write(LHC0;Lcom/adapty/internal/crossplatform/CrossplatformConfig;)V

    return-void
.end method
