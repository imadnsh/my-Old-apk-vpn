.class public final LQc2;
.super LSf1;
.source "SourceFile"


# instance fields
.field public final e:LJi0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "custom-event"

    invoke-direct {p0, v0}, LSf1;-><init>(Ljava/lang/String;)V

    .line 2
    sget-object v0, LJi0;->NONE:LJi0;

    iput-object v0, p0, LQc2;->e:LJi0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V
    .locals 4

    const-string v0, "appId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "onesignalId"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "eventName"

    invoke-static {p6, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, LQc2;-><init>()V

    const/16 v3, 0xc

    .line 4
    invoke-static {p0, v0, p1, v3}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    .line 5
    invoke-static {p0, v1, p2, v3}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    .line 6
    invoke-virtual {p0, p3}, LSf1;->L(Ljava/lang/String;)V

    .line 7
    const-string p1, "timeStamp"

    invoke-static {p0, p1, p4, p5}, LQ01;->D(LQ01;Ljava/lang/String;J)V

    .line 8
    invoke-static {p0, v2, p6, v3}, LQ01;->w(LQ01;Ljava/lang/String;Ljava/lang/Object;I)V

    .line 9
    const-string p1, "eventProperties"

    const/4 p2, 0x0

    invoke-static {p0, p1, p7, p2, v3}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final N(Ljava/util/Map;)V
    .locals 2

    const-string v0, "map"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LQc2;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LQc2;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast p1, Ljava/lang/String;

    const-string v0, "onesignalId"

    const/16 v1, 0xc

    invoke-static {p0, v0, p1, v1}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    :cond_0
    return-void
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

    invoke-virtual {p0}, LQc2;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getCanStartExecute()Z
    .locals 2

    sget-object v0, Ljm0;->a:Ljm0;

    invoke-virtual {p0}, LQc2;->getOnesignalId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Ljm0;->b(Ljava/lang/String;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public getCreateComparisonKey()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, LQc2;->getAppId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".User."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LQc2;->getOnesignalId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".CustomEvent."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LQc2;->getEventName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getEventName()Ljava/lang/String;
    .locals 2

    const-string v0, "eventName"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getEventProperties()Ljava/lang/String;
    .locals 1

    const-string v0, "eventProperties"

    invoke-static {p0, v0}, LQ01;->r(LQ01;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getGroupComparisonType()LJi0;
    .locals 1

    iget-object v0, p0, LQc2;->e:LJi0;

    return-object v0
.end method

.method public getModifyComparisonKey()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, LQc2;->getAppId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".User."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LQc2;->getOnesignalId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".CustomEvent."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LQc2;->getEventName()Ljava/lang/String;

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

.method public final getTimeStamp()J
    .locals 2

    const-string v0, "timeStamp"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->l(Ljava/lang/String;Lte0;)J

    move-result-wide v0

    return-wide v0
.end method
