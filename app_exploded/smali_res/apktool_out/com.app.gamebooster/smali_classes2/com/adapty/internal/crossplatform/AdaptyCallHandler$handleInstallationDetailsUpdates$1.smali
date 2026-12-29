.class public final Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleInstallationDetailsUpdates$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/listeners/OnInstallationDetailsListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleInstallationDetailsUpdates()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "com/adapty/internal/crossplatform/AdaptyCallHandler$handleInstallationDetailsUpdates$1",
        "Lcom/adapty/listeners/OnInstallationDetailsListener;",
        "Lcom/adapty/models/AdaptyInstallationDetails;",
        "details",
        "LTi2;",
        "onInstallationDetailsSuccess",
        "(Lcom/adapty/models/AdaptyInstallationDetails;)V",
        "Lcom/adapty/errors/AdaptyError;",
        "error",
        "onInstallationDetailsFailure",
        "(Lcom/adapty/errors/AdaptyError;)V",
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
.field final synthetic this$0:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleInstallationDetailsUpdates$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onInstallationDetailsFailure(Lcom/adapty/errors/AdaptyError;)V
    .locals 8

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleInstallationDetailsUpdates$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->getOnNewEvent()Ljava/util/Map;

    move-result-object v1

    iget-object v2, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleInstallationDetailsUpdates$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/internal/crossplatform/EventCallback;

    invoke-static {v2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v4

    new-instance v5, Lkotlin/Pair;

    const-string v6, "id"

    const-string v7, "on_installation_details_fail"

    invoke-direct {v5, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v5, v6}, [Lkotlin/Pair;

    move-result-object v5

    invoke-static {v5}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v5

    invoke-virtual {v4, v5}, Lcom/adapty/internal/crossplatform/SerializationHelper;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "serializationHelper.toJs\u2026                        )"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v3, v7, v4}, Lcom/adapty/internal/crossplatform/EventCallback;->invoke(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public onInstallationDetailsSuccess(Lcom/adapty/models/AdaptyInstallationDetails;)V
    .locals 8

    const-string v0, "details"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleInstallationDetailsUpdates$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->getOnNewEvent()Ljava/util/Map;

    move-result-object v1

    iget-object v2, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleInstallationDetailsUpdates$1;->this$0:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/internal/crossplatform/EventCallback;

    invoke-static {v2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v4

    new-instance v5, Lkotlin/Pair;

    const-string v6, "id"

    const-string v7, "on_installation_details_success"

    invoke-direct {v5, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v5, v6}, [Lkotlin/Pair;

    move-result-object v5

    invoke-static {v5}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v5

    invoke-virtual {v4, v5}, Lcom/adapty/internal/crossplatform/SerializationHelper;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "serializationHelper.toJs\u2026                        )"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v3, v7, v4}, Lcom/adapty/internal/crossplatform/EventCallback;->invoke(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    return-void
.end method
