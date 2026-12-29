.class public final Lok2;
.super LSf1;
.source "SourceFile"


# instance fields
.field public final e:LJi0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "update-subscription"

    invoke-direct {p0, v0}, LSf1;-><init>(Ljava/lang/String;)V

    .line 2
    sget-object v0, LJi0;->ALTER:LJi0;

    iput-object v0, p0, Lok2;->e:LJi0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LL22;ZLjava/lang/String;LK22;)V
    .locals 7

    const-string v0, "appId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "onesignalId"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "subscriptionId"

    invoke-static {p4, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "type"

    invoke-static {p5, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "address"

    invoke-static {p7, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "status"

    invoke-static {p8, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Lok2;-><init>()V

    const/16 v6, 0xc

    .line 4
    invoke-static {p0, v0, p1, v6}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    .line 5
    invoke-static {p0, v1, p2, v6}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    .line 6
    invoke-virtual {p0, p3}, LSf1;->L(Ljava/lang/String;)V

    .line 7
    invoke-static {p0, v2, p4, v6}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    .line 8
    invoke-virtual {p5}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object p1

    .line 9
    const-string p2, "NORMAL"

    const/4 p3, 0x0

    invoke-virtual {p0, v3, p2, p1, p3}, LQ01;->E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Z)V

    .line 10
    const-string p1, "enabled"

    invoke-static {p0, p1, p6, v6}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    .line 11
    invoke-static {p0, v4, p7, v6}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    .line 12
    invoke-virtual {p8}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object p1

    .line 13
    invoke-virtual {p0, v5, p2, p1, p3}, LQ01;->E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Z)V

    return-void
.end method


# virtual methods
.method public final N(Ljava/util/Map;)V
    .locals 3

    const-string v0, "map"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lok2;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0xc

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lok2;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v0, Ljava/lang/String;

    const-string v2, "onesignalId"

    invoke-static {p0, v2, v0, v1}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    :cond_0
    invoke-virtual {p0}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast p1, Ljava/lang/String;

    const-string v0, "subscriptionId"

    invoke-static {p0, v0, p1, v1}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    :cond_1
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

.method public final getAppId()Ljava/lang/String;
    .locals 2

    const-string v0, "appId"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getApplyToRecordId()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getCanStartExecute()Z
    .locals 2

    sget-object v0, Ljm0;->a:Ljm0;

    invoke-virtual {p0}, Lok2;->getOnesignalId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Ljm0;->b(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljm0;->b(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public getCreateComparisonKey()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Lok2;->getAppId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".User."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lok2;->getOnesignalId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getEnabled()Z
    .locals 2

    const-string v0, "enabled"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method

.method public getGroupComparisonType()LJi0;
    .locals 1

    iget-object v0, p0, Lok2;->e:LJi0;

    return-object v0
.end method

.method public getModifyComparisonKey()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Lok2;->getAppId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".User."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lok2;->getOnesignalId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".Subscription."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getOnesignalId()Ljava/lang/String;
    .locals 2

    const-string v0, "onesignalId"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getStatus()LK22;
    .locals 7

    const-string v0, "status"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->m(Ljava/lang/String;Lte0;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    instance-of v2, v0, LK22;

    if-eqz v2, :cond_1

    move-object v1, v0

    check-cast v1, Ljava/lang/Enum;

    goto :goto_1

    :cond_1
    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_3

    invoke-static {}, LK22;->values()[LK22;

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

    check-cast v1, LK22;

    :cond_4
    :goto_1
    check-cast v1, LK22;

    if-nez v1, :cond_5

    sget-object v0, LK22;->SUBSCRIBED:LK22;

    return-object v0

    :cond_5
    return-object v1
.end method

.method public final getSubscriptionId()Ljava/lang/String;
    .locals 2

    const-string v0, "subscriptionId"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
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
