.class public Ly22;
.super LFU1;
.source "SourceFile"


# direct methods
.method public constructor <init>(LCo0;)V
    .locals 2

    const-string v0, "prefs"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Ly22$a;->i:Ly22$a;

    const-string v1, "subscriptions"

    invoke-direct {p0, v0, v1, p1}, LFU1;-><init>(Lte0;Ljava/lang/String;LCo0;)V

    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/String;Ljava/util/ArrayList;)V
    .locals 5

    const-string v0, "HYDRATE"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1, p2}, Lc11;->m(Ljava/lang/String;Ljava/util/ArrayList;)V

    return-void

    :cond_0
    monitor-enter p2

    :try_start_0
    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lx22;

    invoke-virtual {v1}, Lx22;->getType()LL22;

    move-result-object v2

    sget-object v3, LL22;->PUSH:LL22;

    if-ne v2, v3, :cond_1

    invoke-virtual {v1}, LQ01;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lc11;->e(Ljava/lang/String;)LQ01;

    move-result-object v0

    check-cast v0, Lx22;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lx22;->getSdk()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lx22;->R(Ljava/lang/String;)V

    invoke-virtual {v0}, Lx22;->getDeviceOS()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lx22;->O(Ljava/lang/String;)V

    invoke-virtual {v0}, Lx22;->getCarrier()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lx22;->N(Ljava/lang/String;)V

    invoke-virtual {v0}, Lx22;->getAppVersion()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lx22;->L(Ljava/lang/String;)V

    invoke-virtual {v0}, Lx22;->getStatus()LK22;

    move-result-object v2

    invoke-virtual {v1, v2}, Lx22;->S(LK22;)V

    invoke-virtual {v0}, Lx22;->getRemoteDisabledReason()I

    move-result v0

    const-string v2, "remoteDisabledReason"

    const/4 v3, 0x0

    const/16 v4, 0xc

    invoke-static {v1, v2, v0, v3, v4}, LQ01;->B(LQ01;Ljava/lang/String;ILjava/lang/String;I)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_2
    :goto_0
    invoke-super {p0, p1, p2}, Lc11;->m(Ljava/lang/String;Ljava/util/ArrayList;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p2

    return-void

    :goto_1
    monitor-exit p2

    throw p1
.end method

.method public final n(LQ01;Lorg/json/JSONObject;)Lorg/json/JSONObject;
    .locals 2

    check-cast p1, Lx22;

    const-string p1, "type"

    const-string v0, ""

    invoke-virtual {p2, p1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    sget-object v1, LL22;->PUSH:LL22;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    const-string p1, "address"

    invoke-virtual {p2, p1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_2

    sget-object v1, LRj1;->a:LRj1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LRj1;->b:LcG1;

    invoke-virtual {v1, v0}, LcG1;->c(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_2

    invoke-static {v0}, LRj1;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, p1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2
    :goto_0
    return-object p2
.end method
