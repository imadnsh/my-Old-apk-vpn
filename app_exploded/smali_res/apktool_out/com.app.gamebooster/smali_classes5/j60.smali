.class public final Lj60;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lep0;
.implements LVl0;
.implements Ldp0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lj60$a;
    }
.end annotation


# static fields
.field public static final synthetic f:I


# instance fields
.field public final a:LWl0;

.field public final b:LpD;

.field public final c:Lqm0;

.field public d:LzZ1;

.field public e:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lj60$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lj60$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LWl0;LpD;Lqm0;)V
    .locals 1

    const-string v0, "applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configModelStore"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "featureFlagsBackend"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj60;->a:LWl0;

    iput-object p2, p0, Lj60;->b:LpD;

    iput-object p3, p0, Lj60;->c:Lqm0;

    return-void
.end method

.method public static final a(Lj60;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 4

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p2, Lk60;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lk60;

    iget v1, v0, Lk60;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lk60;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lk60;

    invoke-direct {v0, p0, p2}, Lk60;-><init>(Lj60;LyF;)V

    :goto_0
    iget-object p2, v0, Lk60;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lk60;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lk60;->f:Lj60;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lj60;->c:Lqm0;

    iput-object p0, v0, Lk60;->f:Lj60;

    iput v3, v0, Lk60;->i:I

    check-cast p2, La60;

    invoke-virtual {p2, p1, v0}, La60;->a(Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p2, LCG1;

    iget-boolean p1, p2, LCG1;->a:Z

    sget-object v0, LTi2;->a:LTi2;

    if-nez p1, :cond_4

    goto :goto_2

    :cond_4
    iget-object p1, p2, LCG1;->b:LDG1;

    if-nez p1, :cond_5

    goto :goto_2

    :cond_5
    iget-object p2, p1, LDG1;->a:Ljava/util/List;

    iget-object p0, p0, Lj60;->b:LpD;

    invoke-virtual {p0}, LmV1;->a()LQ01;

    move-result-object p0

    check-cast p0, LoD;

    iget-object p1, p1, LDG1;->b:Ljava/lang/String;

    invoke-virtual {p0}, LoD;->getSdkRemoteFeatureFlags()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v1

    move-object v2, p2

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v2}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-virtual {p0}, LoD;->getSdkRemoteFeatureFlagMetadata()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    :goto_2
    return-object v0

    :cond_6
    const-string v1, "sdkRemoteFeatureFlags"

    const/16 v2, 0x8

    invoke-static {p0, v1, p2, v2}, LQ01;->C(LQ01;Ljava/lang/String;Ljava/util/List;I)V

    const-string p2, "sdkRemoteFeatureFlagMetadata"

    const-string v1, "REMOTE_FEATURE_FLAGS"

    invoke-static {p0, p2, p1, v1, v2}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    return-object v0
.end method


# virtual methods
.method public final b()V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lj60;->b:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_1

    iget-object v0, p0, Lj60;->d:LzZ1;

    if-eqz v0, :cond_0

    invoke-virtual {v0, v2}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    iput-object v2, p0, Lj60;->d:LzZ1;

    iput-object v2, p0, Lj60;->e:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_1
    :try_start_1
    iget-object v1, p0, Lj60;->e:Ljava/lang/String;

    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v1, :cond_2

    monitor-exit p0

    return-void

    :cond_2
    :try_start_2
    iget-object v1, p0, Lj60;->d:LzZ1;

    if-eqz v1, :cond_3

    invoke-virtual {v1, v2}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_3
    iput-object v0, p0, Lj60;->e:Ljava/lang/String;

    sget-object v0, LAe1;->a:LAe1;

    new-instance v1, Ln60;

    invoke-direct {v1, p0, v2}, Ln60;-><init>(Lj60;LyF;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, LAe1;->b(Lkotlin/jvm/functions/Function1;)LzZ1;

    move-result-object v0

    iput-object v0, p0, Lj60;->d:LzZ1;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-void

    :goto_1
    monitor-exit p0

    throw v0
.end method

.method public final c(LT01;Ljava/lang/String;)V
    .locals 1

    const-string v0, "args"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tag"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, LT01;->c:Ljava/lang/String;

    const-string p2, "appId"

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lj60;->a:LWl0;

    check-cast p1, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {p1}, Lcom/onesignal/core/internal/application/impl/a;->e()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Lj60;->b()V

    :cond_1
    :goto_0
    return-void
.end method

.method public final g()V
    .locals 1

    new-instance v0, Lm60;

    invoke-direct {v0, p0}, Lm60;-><init>(Lj60;)V

    invoke-static {v0}, LLV1;->Z(Lte0;)V

    return-void
.end method

.method public final h(LQ01;Ljava/lang/String;)V
    .locals 1

    check-cast p1, LoD;

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tag"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "HYDRATE"

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "NORMAL"

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LoD;->getAppId()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_1

    iget-object p1, p0, Lj60;->a:LWl0;

    check-cast p1, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {p1}, Lcom/onesignal/core/internal/application/impl/a;->e()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Lj60;->b()V

    :cond_1
    :goto_0
    return-void
.end method

.method public final p(Z)V
    .locals 0

    new-instance p1, Ll60;

    invoke-direct {p1, p0}, Ll60;-><init>(Lj60;)V

    invoke-static {p1}, LLV1;->Z(Lte0;)V

    return-void
.end method

.method public final start()V
    .locals 1

    iget-object v0, p0, Lj60;->a:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v0, p0}, Lcom/onesignal/core/internal/application/impl/a;->b(LVl0;)V

    iget-object v0, p0, Lj60;->b:LpD;

    invoke-virtual {v0, p0}, LmV1;->e(Ldp0;)V

    return-void
.end method
