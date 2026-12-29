.class public final Lcom/unity3d/ads/core/domain/AndroidGetSafeguardedInitializationPolicy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/unity3d/ads/core/domain/GetSafeguardedInitializationPolicy;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/AndroidGetSafeguardedInitializationPolicy;",
        "Lcom/unity3d/ads/core/domain/GetSafeguardedInitializationPolicy;",
        "<init>",
        "()V",
        "Lk51;",
        "requestPolicy",
        "invoke",
        "(Lk51;)Lk51;",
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


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public invoke(Lk51;)Lk51;
    .locals 5

    const-string v0, "requestPolicy"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/google/protobuf/e;->toBuilder()LHf0;

    move-result-object p1

    const-string v0, "toBuilder(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lj51;

    invoke-virtual {p1}, Lj51;->b()Lm51;

    move-result-object v1

    const-string v2, "getRetryPolicy(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Lcom/google/protobuf/e;->toBuilder()LHf0;

    move-result-object v1

    invoke-static {v1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ll51;

    invoke-virtual {v1}, Ll51;->b()I

    move-result v2

    const/16 v3, 0x1388

    if-ge v2, v3, :cond_0

    move v2, v3

    :cond_0
    invoke-virtual {v1, v2}, Ll51;->g(I)V

    invoke-virtual {v1}, Ll51;->f()I

    move-result v2

    const/4 v3, 0x0

    if-gez v2, :cond_1

    move v2, v3

    :cond_1
    invoke-virtual {v1, v2}, Ll51;->k(I)V

    invoke-virtual {v1}, Ll51;->d()I

    move-result v2

    if-gez v2, :cond_2

    goto :goto_0

    :cond_2
    move v3, v2

    :goto_0
    invoke-virtual {v1, v3}, Ll51;->i(I)V

    invoke-virtual {v1}, Ll51;->e()F

    move-result v2

    const v3, 0x3dcccccd    # 0.1f

    cmpg-float v4, v2, v3

    if-gez v4, :cond_3

    move v2, v3

    :cond_3
    invoke-virtual {v1, v2}, Ll51;->j(F)V

    invoke-virtual {v1}, Ll51;->c()F

    move-result v2

    const/4 v3, 0x0

    const/high16 v4, 0x42c80000    # 100.0f

    invoke-static {v2, v3, v4}, Lfk0;->q(FFF)F

    move-result v2

    invoke-virtual {v1, v2}, Ll51;->h(F)V

    invoke-virtual {v1}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object v1

    const-string v2, "build(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Lm51;

    invoke-virtual {p1, v1}, Lj51;->d(Lm51;)V

    invoke-virtual {p1}, Lj51;->c()Lo51;

    move-result-object v1

    const-string v3, "getTimeoutPolicy(...)"

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Lcom/google/protobuf/e;->toBuilder()LHf0;

    move-result-object v1

    invoke-static {v1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ln51;

    invoke-virtual {v1}, Ln51;->b()I

    move-result v0

    const/16 v3, 0x3e8

    if-ge v0, v3, :cond_4

    move v0, v3

    :cond_4
    invoke-virtual {v1, v0}, Ln51;->f(I)V

    invoke-virtual {v1}, Ln51;->d()I

    move-result v0

    if-ge v0, v3, :cond_5

    move v0, v3

    :cond_5
    invoke-virtual {v1, v0}, Ln51;->h(I)V

    invoke-virtual {v1}, Ln51;->e()I

    move-result v0

    if-ge v0, v3, :cond_6

    move v0, v3

    :cond_6
    invoke-virtual {v1, v0}, Ln51;->i(I)V

    invoke-virtual {v1}, Ln51;->c()I

    move-result v0

    if-ge v0, v3, :cond_7

    goto :goto_1

    :cond_7
    move v3, v0

    :goto_1
    invoke-virtual {v1, v3}, Ln51;->g(I)V

    invoke-virtual {v1}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object v0

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lo51;

    invoke-virtual {p1, v0}, Lj51;->e(Lo51;)V

    invoke-virtual {p1}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object p1

    invoke-static {p1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lk51;

    return-object p1
.end method
