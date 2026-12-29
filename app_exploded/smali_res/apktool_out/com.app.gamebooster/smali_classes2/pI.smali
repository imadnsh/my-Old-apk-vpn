.class public final LpI;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LXn0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LpI$a;
    }
.end annotation


# instance fields
.field public final a:Ldm0;

.field public final b:LWl0;

.field public final c:Lnm0;

.field public final d:LQD0;

.field public final e:LQq0;

.field public final f:Lv42;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LpI$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LpI$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Ldm0;LWl0;Lnm0;LQD0;LQq0;)V
    .locals 1

    const-string v0, "customEventBackendService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "applicationService"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deviceService"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "jwtTokenStore"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "identityVerificationService"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LpI;->a:Ldm0;

    iput-object p2, p0, LpI;->b:LWl0;

    iput-object p3, p0, LpI;->c:Lnm0;

    iput-object p4, p0, LpI;->d:LQD0;

    iput-object p5, p0, LpI;->e:LQq0;

    new-instance p1, LpI$b;

    invoke-direct {p1, p0}, LpI$b;-><init>(LpI;)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LpI;->f:Lv42;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;LyF;)Ljava/lang/Object;
    .locals 13

    instance-of v0, p2, LrI;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LrI;

    iget v1, v0, LrI;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LrI;->h:I

    :goto_0
    move-object v11, v0

    goto :goto_1

    :cond_0
    new-instance v0, LrI;

    invoke-direct {v0, p0, p2}, LrI;-><init>(LpI;LyF;)V

    goto :goto_0

    :goto_1
    iget-object p2, v11, LrI;->f:Ljava/lang/Object;

    sget-object v0, LTG;->a:LTG;

    iget v1, v11, LrI;->h:I

    const/4 v12, 0x1

    if-eqz v1, :cond_2

    if-ne v1, v12, :cond_1

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    move-object p1, v0

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {p1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LSf1;

    :try_start_1
    instance-of p2, p1, LQc2;

    if-eqz p2, :cond_3

    iget-object p2, p0, LpI;->d:LQD0;

    iget-object v1, p0, LpI;->e:LQq0;

    invoke-static {p1, p2, v1}, LW20;->b(LSf1;LQD0;LQq0;)Ljava/lang/String;

    move-result-object v10

    iget-object p2, p0, LpI;->a:Ldm0;

    move-object v1, p1

    check-cast v1, LQc2;

    invoke-virtual {v1}, LQc2;->getAppId()Ljava/lang/String;

    move-result-object v2

    move-object v1, p1

    check-cast v1, LQc2;

    invoke-virtual {v1}, LQc2;->getOnesignalId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, LSf1;->getExternalId()Ljava/lang/String;

    move-result-object v4

    move-object v1, p1

    check-cast v1, LQc2;

    invoke-virtual {v1}, LQc2;->getTimeStamp()J

    move-result-wide v5

    move-object v1, p1

    check-cast v1, LQc2;

    invoke-virtual {v1}, LQc2;->getEventName()Ljava/lang/String;

    move-result-object v7

    check-cast p1, LQc2;

    invoke-virtual {p1}, LQc2;->getEventProperties()Ljava/lang/String;

    move-result-object v8

    iget-object p1, p0, LpI;->f:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    move-object v9, p1

    check-cast v9, LoI;

    iput v12, v11, LrI;->h:I

    move-object v1, p2

    check-cast v1, LmI;

    invoke-virtual/range {v1 .. v11}, LmI;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;LoI;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_2
    new-instance v0, LO20;

    sget-object v1, LP20;->SUCCESS:LP20;

    const/16 v5, 0xe

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-direct/range {v0 .. v6}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0

    :goto_3
    sget-object p2, Lt81;->a:Lt81;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p2, p1, Lcom/onesignal/common/exceptions/BackendException;->a:I

    invoke-static {p2}, Lt81;->a(I)Lt81$a;

    move-result-object p2

    sget-object v0, LqI;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p2, v0, p2

    if-eq p2, v12, :cond_5

    const/4 v0, 0x2

    if-eq p2, v0, :cond_4

    new-instance v1, LO20;

    sget-object v2, LP20;->FAIL_NORETRY:LP20;

    const/16 v6, 0xe

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v1 .. v7}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_4

    :cond_4
    new-instance v2, LO20;

    sget-object v3, LP20;->FAIL_UNAUTHORIZED:LP20;

    const/4 v7, 0x6

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    iget-object v6, p1, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v2 .. v8}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v1, v2

    goto :goto_4

    :cond_5
    new-instance v3, LO20;

    sget-object v4, LP20;->FAIL_RETRY:LP20;

    const/4 v8, 0x6

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    iget-object v7, p1, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v3 .. v9}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v1, v3

    :goto_4
    return-object v1
.end method

.method public final b()Ljava/util/List;
    .locals 1

    const-string v0, "custom-event"

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
