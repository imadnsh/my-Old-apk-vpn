.class public final Lcom/unity3d/ads/core/domain/work/DiagnosticEventRequestWorkModifier;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0018\u0010\u0008\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/work/DiagnosticEventRequestWorkModifier;",
        "",
        "Lcom/unity3d/ads/core/data/repository/SessionRepository;",
        "sessionRepository",
        "<init>",
        "(Lcom/unity3d/ads/core/data/repository/SessionRepository;)V",
        "Lnj2;",
        "universalRequest",
        "invoke",
        "(Lnj2;)Lnj2;",
        "Lcom/unity3d/ads/core/data/repository/SessionRepository;",
        "unity-ads_defaultRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/core/data/repository/SessionRepository;)V
    .locals 1

    const-string v0, "sessionRepository"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/work/DiagnosticEventRequestWorkModifier;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    return-void
.end method


# virtual methods
.method public final invoke(Lnj2;)Lnj2;
    .locals 11

    const-string v0, "universalRequest"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/google/protobuf/e;->toBuilder()LHf0;

    move-result-object v0

    const-string v1, "toBuilder(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lij2;

    invoke-virtual {v0}, Lij2;->b()Lkj2;

    move-result-object v2

    const-string v3, "getPayload(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Lcom/google/protobuf/e;->toBuilder()LHf0;

    move-result-object v2

    invoke-static {v2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljj2;

    invoke-virtual {v2}, Ljj2;->b()LpT;

    move-result-object v3

    const-string v4, "getDiagnosticEventRequest(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3}, Lcom/google/protobuf/e;->toBuilder()LHf0;

    move-result-object v3

    invoke-static {v3, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, LoT;

    new-instance v4, LRX;

    invoke-virtual {v3}, LoT;->d()Ljava/util/List;

    move-result-object v5

    const-string v6, "getBatchList(...)"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v4, v5}, LRX;-><init>(Ljava/util/List;)V

    new-instance v5, Ljava/util/ArrayList;

    const/16 v7, 0xa

    invoke-static {v4, v7}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v4}, LRX;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    move-object v7, v4

    check-cast v7, Ltj2;

    iget-object v7, v7, Ltj2;->b:Ljava/util/Iterator;

    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    const-string v9, "build(...)"

    if-eqz v8, :cond_0

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LnT;

    invoke-virtual {v7}, Lcom/google/protobuf/e;->toBuilder()LHf0;

    move-result-object v7

    invoke-static {v7, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, LkT;

    invoke-virtual {v7}, LkT;->c()Ljava/util/Map;

    move-result-object v8

    const-string v10, "getStringTagsMap(...)"

    invoke-static {v8, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lnj2;->i()Lmj2;

    move-result-object v8

    invoke-virtual {v8}, Lmj2;->m()Lus;

    move-result-object v8

    iget-object v10, p0, Lcom/unity3d/ads/core/domain/work/DiagnosticEventRequestWorkModifier;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-interface {v10}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->getSessionToken()Lus;

    move-result-object v10

    invoke-static {v8, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    invoke-static {v8}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v8

    const-string v10, "value"

    invoke-static {v8, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7, v8}, LkT;->e(Ljava/lang/String;)V

    invoke-virtual {v7}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object v7

    invoke-static {v7, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, LnT;

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-virtual {v3}, LoT;->d()Ljava/util/List;

    move-result-object p1

    invoke-static {p1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3}, LoT;->c()V

    invoke-virtual {v3}, LoT;->d()Ljava/util/List;

    move-result-object p1

    invoke-static {p1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v5}, LoT;->b(Ljava/lang/Iterable;)V

    invoke-virtual {v3}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object p1

    invoke-static {p1, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LpT;

    invoke-virtual {v2, p1}, Ljj2;->h(LpT;)V

    invoke-virtual {v2}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object p1

    invoke-static {p1, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lkj2;

    invoke-virtual {v0, p1}, Lij2;->d(Lkj2;)V

    invoke-virtual {v0}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object p1

    invoke-static {p1, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lnj2;

    return-object p1
.end method
