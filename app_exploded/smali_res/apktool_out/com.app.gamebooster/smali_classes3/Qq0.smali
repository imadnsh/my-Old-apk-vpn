.class public final LQq0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lep0;
.implements Ldp0;


# instance fields
.field public final a:Lsm0;

.field public final b:LpD;

.field public final c:Ljava/lang/Object;

.field public d:Leg1;


# direct methods
.method public constructor <init>(Lsm0;LpD;)V
    .locals 1

    const-string v0, "featureManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configModelStore"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQq0;->a:Lsm0;

    iput-object p2, p0, LQq0;->b:LpD;

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQq0;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 2

    iget-object v0, p0, LQq0;->b:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getUseIdentityVerification$com_onesignal_core()LND0;

    move-result-object v0

    sget-object v1, LND0;->REQUIRED:LND0;

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final b()Z
    .locals 2

    sget-object v0, LZ50;->SDK_IDENTITY_VERIFICATION:LZ50;

    iget-object v1, p0, LQq0;->a:Lsm0;

    check-cast v1, Lo60;

    invoke-virtual {v1, v0}, Lo60;->a(LZ50;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, LQq0;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public final c(LT01;Ljava/lang/String;)V
    .locals 1

    const-string v0, "args"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "tag"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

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

    move-result p2

    if-nez p2, :cond_0

    goto :goto_1

    :cond_0
    iget-object p2, p0, LQq0;->c:Ljava/lang/Object;

    monitor-enter p2

    :try_start_0
    iget-object v0, p0, LQq0;->d:Leg1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p2

    if-eqz v0, :cond_2

    invoke-virtual {p1}, LoD;->getUseIdentityVerification$com_onesignal_core()LND0;

    move-result-object p1

    sget-object p2, LND0;->REQUIRED:LND0;

    if-ne p1, p2, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v0, p1}, Leg1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    :goto_1
    return-void

    :catchall_0
    move-exception p1

    monitor-exit p2

    throw p1
.end method

.method public final start()V
    .locals 1

    iget-object v0, p0, LQq0;->b:LpD;

    invoke-virtual {v0, p0}, LmV1;->e(Ldp0;)V

    return-void
.end method
