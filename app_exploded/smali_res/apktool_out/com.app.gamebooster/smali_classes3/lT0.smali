.class public final LlT0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LXn0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LlT0$a;
    }
.end annotation


# static fields
.field public static final synthetic e:I


# instance fields
.field public final a:Lgp0;

.field public final b:LLq0;

.field public final c:Lqt1;

.field public final d:LQq0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LlT0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LlT0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lgp0;LLq0;Lqt1;LQq0;)V
    .locals 1

    const-string v0, "_subscriptionBackend"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityModelStore"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_propertiesModelStore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityVerificationService"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LlT0;->a:Lgp0;

    iput-object p2, p0, LlT0;->b:LLq0;

    iput-object p3, p0, LlT0;->c:Lqt1;

    iput-object p4, p0, LlT0;->d:LQq0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;LyF;)Ljava/lang/Object;
    .locals 9

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "LoginUserFromSubscriptionOperationExecutor(operation: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, LlT0;->d:LQq0;

    invoke-virtual {v0}, LQq0;->b()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v0}, LQq0;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p1, "LoginUserFromSubscriptionOperation is not supported when identity verification is enabled. Dropping."

    invoke-static {p1, v1}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v2, LO20;

    sget-object v3, LP20;->FAIL_NORETRY:LP20;

    const/16 v7, 0xe

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v2 .. v8}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v2

    :cond_0
    move-object v0, p1

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x1

    if-gt v0, v1, :cond_2

    invoke-static {p1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LSf1;

    instance-of v0, p1, LkT0;

    if-eqz v0, :cond_1

    check-cast p1, LkT0;

    check-cast p2, LAF;

    invoke-virtual {p0, p1, p2}, LlT0;->c(LkT0;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_1
    new-instance p2, Ljava/lang/Exception;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unrecognized operation: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_2
    new-instance p2, Ljava/lang/Exception;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Only supports one operation! Attempted operations:\n"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final b()Ljava/util/List;
    .locals 1

    const-string v0, "login-user-from-subscription"

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final c(LkT0;LAF;)Ljava/lang/Object;
    .locals 13

    const-string v0, "onesignal_id"

    const-string v1, "Subscription "

    instance-of v2, p2, LnT0;

    if-eqz v2, :cond_0

    move-object v2, p2

    check-cast v2, LnT0;

    iget v3, v2, LnT0;->j:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, LnT0;->j:I

    goto :goto_0

    :cond_0
    new-instance v2, LnT0;

    invoke-direct {v2, p0, p2}, LnT0;-><init>(LlT0;LyF;)V

    :goto_0
    iget-object p2, v2, LnT0;->h:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, LnT0;->j:I

    const/4 v5, 0x1

    if-eqz v4, :cond_2

    if-ne v4, v5, :cond_1

    iget-object p1, v2, LnT0;->g:LkT0;

    iget-object v2, v2, LnT0;->f:LlT0;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    move-object p1, v0

    goto/16 :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iget-object p2, p0, LlT0;->a:Lgp0;

    invoke-virtual {p1}, LkT0;->getAppId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1}, LkT0;->getSubscriptionId()Ljava/lang/String;

    move-result-object v6

    iput-object p0, v2, LnT0;->f:LlT0;

    iput-object p1, v2, LnT0;->g:LkT0;

    iput v5, v2, LnT0;->j:I

    check-cast p2, Lo22;

    invoke-virtual {p2, v4, v6, v2}, Lo22;->c(Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/io/Serializable;

    move-result-object p2

    if-ne p2, v3, :cond_3

    return-object v3

    :cond_3
    move-object v2, p0

    :goto_1
    check-cast p2, Ljava/util/Map;

    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    const/4 v3, 0x0

    if-nez p2, :cond_4

    move-object p2, v3

    :cond_4
    if-nez p2, :cond_5

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, LkT0;->getSubscriptionId()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " has no onesignal_id!"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v3}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v6, LO20;

    sget-object v7, LP20;->FAIL_NORETRY:LP20;

    const/16 v11, 0xe

    const/4 v12, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-direct/range {v6 .. v12}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v6

    :cond_5
    new-instance v8, Ljava/util/LinkedHashMap;

    invoke-direct {v8}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {p1}, LkT0;->getOnesignalId()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v8, v1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v2, LlT0;->b:LLq0;

    invoke-virtual {v1}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LKq0;

    iget-object v2, v2, LlT0;->c:Lqt1;

    invoke-virtual {v2}, LmV1;->a()LQ01;

    move-result-object v2

    check-cast v2, Lpt1;

    invoke-virtual {v1}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, LkT0;->getOnesignalId()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const/16 v4, 0x8

    if-eqz v3, :cond_6

    invoke-static {v1, v0, p2, v4}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    :cond_6
    invoke-virtual {v2}, Lpt1;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LkT0;->getOnesignalId()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    const-string v0, "onesignalId"

    invoke-static {v2, v0, p2, v4}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    :cond_7
    new-instance v6, LO20;

    sget-object v7, LP20;->SUCCESS:LP20;

    new-instance v0, LXF1;

    invoke-virtual {p1}, LkT0;->getAppId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LSf1;->getExternalId()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, v1, p2, p1}, LXF1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v9

    const/16 v11, 0x8

    const/4 v12, 0x0

    const/4 v10, 0x0

    invoke-direct/range {v6 .. v12}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_0

    return-object v6

    :goto_2
    sget-object p2, Lt81;->a:Lt81;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p1, Lcom/onesignal/common/exceptions/BackendException;->a:I

    invoke-static {p1}, Lt81;->a(I)Lt81$a;

    move-result-object p1

    sget-object p2, LmT0;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, p2, p1

    if-eq p1, v5, :cond_9

    const/4 p2, 0x2

    if-eq p1, p2, :cond_8

    new-instance v0, LO20;

    sget-object v1, LP20;->FAIL_NORETRY:LP20;

    const/16 v5, 0xe

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-direct/range {v0 .. v6}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_3

    :cond_8
    new-instance v1, LO20;

    sget-object v2, LP20;->FAIL_UNAUTHORIZED:LP20;

    const/16 v6, 0xe

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v1 .. v7}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v0, v1

    goto :goto_3

    :cond_9
    new-instance v2, LO20;

    sget-object v3, LP20;->FAIL_RETRY:LP20;

    const/16 v7, 0xe

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v2 .. v8}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v0, v2

    :goto_3
    return-object v0
.end method
