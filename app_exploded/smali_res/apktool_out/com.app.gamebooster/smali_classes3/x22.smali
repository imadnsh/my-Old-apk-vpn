.class public final Lx22;
.super LQ01;
.source "SourceFile"


# instance fields
.field public volatile e:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-direct {p0, v0, v0, v1, v0}, LQ01;-><init>(LQ01;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method


# virtual methods
.method public final L(Ljava/lang/String;)V
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appVersion"

    const/16 v1, 0xc

    invoke-static {p0, v0, p1, v1}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public final N(Ljava/lang/String;)V
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "carrier"

    const/16 v1, 0xc

    invoke-static {p0, v0, p1, v1}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public final O(Ljava/lang/String;)V
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deviceOS"

    const/16 v1, 0xc

    invoke-static {p0, v0, p1, v1}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public final P(Z)V
    .locals 2

    const-string v0, "optedIn"

    const/16 v1, 0xc

    invoke-static {p0, v0, p1, v1}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    return-void
.end method

.method public final R(Ljava/lang/String;)V
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sdk"

    const/16 v1, 0xc

    invoke-static {p0, v0, p1, v1}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public final S(LK22;)V
    .locals 3

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {p1}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "status"

    const-string v2, "NORMAL"

    invoke-virtual {p0, v1, v2, p1, v0}, LQ01;->E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Z)V

    return-void
.end method

.method public final T(LL22;)V
    .locals 3

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {p1}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "type"

    const-string v2, "NORMAL"

    invoke-virtual {p0, v1, v2, p1, v0}, LQ01;->E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Z)V

    return-void
.end method

.method public final getAddress()Ljava/lang/String;
    .locals 2

    const-string v0, "address"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getAppVersion()Ljava/lang/String;
    .locals 2

    const-string v0, "appVersion"

    sget-object v1, Lx22$a;->i:Lx22$a;

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getCarrier()Ljava/lang/String;
    .locals 2

    const-string v0, "carrier"

    sget-object v1, Lx22$b;->i:Lx22$b;

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getDeviceOS()Ljava/lang/String;
    .locals 2

    const-string v0, "deviceOS"

    sget-object v1, Lx22$c;->i:Lx22$c;

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getOptedIn()Z
    .locals 2

    const-string v0, "optedIn"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method

.method public final getRemoteDisableClearedByUser()Z
    .locals 1

    iget-boolean v0, p0, Lx22;->e:Z

    return v0
.end method

.method public final getRemoteDisabledReason()I
    .locals 2

    const-string v0, "remoteDisabledReason"

    sget-object v1, Lx22$e;->i:Lx22$e;

    invoke-virtual {p0, v0, v1}, LQ01;->g(Ljava/lang/String;Lte0;)I

    move-result v0

    return v0
.end method

.method public final getSdk()Ljava/lang/String;
    .locals 2

    const-string v0, "sdk"

    sget-object v1, Lx22$f;->i:Lx22$f;

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getStatus()LK22;
    .locals 7

    iget-object v0, p0, LQ01;->c:Ljava/util/Map;

    const-string v1, "status"

    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-nez v0, :cond_1

    sget-object v0, LK22;->SUBSCRIBED:LK22;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v3

    :goto_0
    const-string v4, "NORMAL"

    invoke-virtual {p0, v1, v4, v0, v2}, LQ01;->E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Z)V

    :cond_1
    invoke-virtual {p0, v1, v3}, LQ01;->m(Ljava/lang/String;Lte0;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    instance-of v1, v0, LK22;

    if-eqz v1, :cond_3

    move-object v3, v0

    check-cast v3, Ljava/lang/Enum;

    goto :goto_2

    :cond_3
    instance-of v1, v0, Ljava/lang/String;

    if-eqz v1, :cond_5

    invoke-static {}, LK22;->values()[LK22;

    move-result-object v1

    array-length v4, v1

    :goto_1
    if-ge v2, v4, :cond_6

    aget-object v5, v1, v2

    invoke-virtual {v5}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    move-object v3, v5

    goto :goto_2

    :cond_4
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_5
    move-object v3, v0

    check-cast v3, LK22;

    :cond_6
    :goto_2
    check-cast v3, LK22;

    if-nez v3, :cond_7

    sget-object v0, LK22;->SUBSCRIBED:LK22;

    return-object v0

    :cond_7
    return-object v3
.end method

.method public final getType()LL22;
    .locals 7

    const-string v0, "type"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->m(Ljava/lang/String;Lte0;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    instance-of v2, v0, LL22;

    if-eqz v2, :cond_1

    move-object v1, v0

    check-cast v1, Ljava/lang/Enum;

    goto :goto_1

    :cond_1
    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_3

    invoke-static {}, LL22;->values()[LL22;

    move-result-object v2

    array-length v3, v2

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v3, :cond_4

    aget-object v5, v2, v4

    invoke-virtual {v5}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    move-object v1, v5

    goto :goto_1

    :cond_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_3
    move-object v1, v0

    check-cast v1, LL22;

    :cond_4
    :goto_1
    if-eqz v1, :cond_5

    check-cast v1, LL22;

    return-object v1

    :cond_5
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "null cannot be cast to non-null type com.onesignal.user.internal.subscriptions.SubscriptionType"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final isDisabledInternally()Z
    .locals 2

    const-string v0, "isDisabledInternally"

    sget-object v1, Lx22$d;->i:Lx22$d;

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method
