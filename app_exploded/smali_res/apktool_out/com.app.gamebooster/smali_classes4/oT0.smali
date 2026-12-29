.class public final LoT0;
.super LSf1;
.source "SourceFile"


# instance fields
.field public final e:Ljava/lang/String;

.field public final f:LJi0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "login-user"

    invoke-direct {p0, v0}, LSf1;-><init>(Ljava/lang/String;)V

    .line 2
    const-string v0, ""

    iput-object v0, p0, LoT0;->e:Ljava/lang/String;

    .line 3
    sget-object v0, LJi0;->CREATE:LJi0;

    iput-object v0, p0, LoT0;->f:LJi0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    const-string v0, "appId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "onesignalId"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, LoT0;-><init>()V

    const/16 v2, 0xc

    .line 5
    invoke-static {p0, v0, p1, v2}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    .line 6
    invoke-static {p0, v1, p2, v2}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    .line 7
    invoke-virtual {p0, p3}, LSf1;->L(Ljava/lang/String;)V

    .line 8
    const-string p1, "existingOnesignalId"

    const/4 p2, 0x0

    invoke-static {p0, p1, p4, p2, v2}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 9
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, LoT0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final N(Ljava/util/Map;)V
    .locals 3

    const-string v0, "map"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LoT0;->getExistingOnesignalId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LoT0;->getExistingOnesignalId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast p1, Ljava/lang/String;

    const/4 v0, 0x0

    const/16 v1, 0xc

    const-string v2, "existingOnesignalId"

    invoke-static {p0, v2, p1, v0, v1}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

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

    invoke-virtual {p0}, LoT0;->getExistingOnesignalId()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, LoT0;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public getCanStartExecute()Z
    .locals 2

    invoke-virtual {p0}, LoT0;->getExistingOnesignalId()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    sget-object v0, Ljm0;->a:Ljm0;

    invoke-virtual {p0}, LoT0;->getExistingOnesignalId()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Ljm0;->b(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public getCreateComparisonKey()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, LoT0;->getAppId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".User."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LoT0;->getOnesignalId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getExistingOnesignalId()Ljava/lang/String;
    .locals 1

    const-string v0, "existingOnesignalId"

    invoke-static {p0, v0}, LQ01;->r(LQ01;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getGroupComparisonType()LJi0;
    .locals 1

    iget-object v0, p0, LoT0;->f:LJi0;

    return-object v0
.end method

.method public getModifyComparisonKey()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LoT0;->e:Ljava/lang/String;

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
