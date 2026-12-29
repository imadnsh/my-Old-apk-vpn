.class public final LD22;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LXn0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LD22$a;
    }
.end annotation


# static fields
.field public static final synthetic k:I


# instance fields
.field public final a:Lgp0;

.field public final b:Lnm0;

.field public final c:LWl0;

.field public final d:Ly22;

.field public final e:LpD;

.field public final f:LQo0;

.field public final g:LM81;

.field public final h:Lcm0;

.field public final i:LQD0;

.field public final j:LQq0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LD22$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LD22$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lgp0;Lnm0;LWl0;Ly22;LpD;LQo0;LM81;Lcm0;LQD0;LQq0;)V
    .locals 1

    const-string v0, "_subscriptionBackend"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_deviceService"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_applicationService"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_subscriptionModelStore"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_buildUserService"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_newRecordState"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_consistencyManager"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_jwtTokenStore"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityVerificationService"

    invoke-static {p10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LD22;->a:Lgp0;

    iput-object p2, p0, LD22;->b:Lnm0;

    iput-object p3, p0, LD22;->c:LWl0;

    iput-object p4, p0, LD22;->d:Ly22;

    iput-object p5, p0, LD22;->e:LpD;

    iput-object p6, p0, LD22;->f:LQo0;

    iput-object p7, p0, LD22;->g:LM81;

    iput-object p8, p0, LD22;->h:Lcm0;

    iput-object p9, p0, LD22;->i:LQD0;

    iput-object p10, p0, LD22;->j:LQq0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;LyF;)Ljava/lang/Object;
    .locals 13

    instance-of v0, p2, LH22;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LH22;

    iget v1, v0, LH22;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LH22;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LH22;

    invoke-direct {v0, p0, p2}, LH22;-><init>(LD22;LyF;)V

    :goto_0
    iget-object p2, v0, LH22;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LH22;->j:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LH22;->g:LSf1;

    iget-object v0, v0, LH22;->f:LD22;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_e

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {p1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LSf1;

    iput-object p0, v0, LH22;->f:LD22;

    iput-object p2, v0, LH22;->g:LSf1;

    iput v3, v0, LH22;->j:I

    sget-object v2, LfS0;->DEBUG:LfS0;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "SubscriptionOperationExecutor(operations: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v5, 0x29

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v4}, LPS0;->d(LfS0;Ljava/lang/String;)V

    instance-of v2, p2, LnH;

    if-eqz v2, :cond_e

    sget-object v2, Ljm0;->a:Ljm0;

    move-object v3, p2

    check-cast v3, LnH;

    invoke-virtual {v3}, LnH;->getSubscriptionId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, Ljm0;->b(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_d

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_3

    goto :goto_1

    :cond_3
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LSf1;

    instance-of v4, v4, LTQ;

    if-eqz v4, :cond_4

    new-instance v5, LO20;

    sget-object v6, LP20;->SUCCESS:LP20;

    const/16 v10, 0xe

    const/4 v11, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-direct/range {v5 .. v11}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object p1, v5

    goto/16 :goto_d

    :cond_5
    :goto_1
    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v2

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->listIterator(I)Ljava/util/ListIterator;

    move-result-object p1

    :cond_6
    invoke-interface {p1}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-interface {p1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, LSf1;

    instance-of v4, v4, Lok2;

    if-eqz v4, :cond_6

    goto :goto_2

    :cond_7
    const/4 v2, 0x0

    :goto_2
    check-cast v2, Lok2;

    new-instance v4, Lok2;

    invoke-virtual {v3}, LnH;->getAppId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3}, LnH;->getOnesignalId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3}, LSf1;->getExternalId()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v3}, LnH;->getSubscriptionId()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v3}, LnH;->getType()LL22;

    move-result-object v9

    if-eqz v2, :cond_8

    invoke-virtual {v2}, Lok2;->getEnabled()Z

    move-result p1

    :goto_3
    move v10, p1

    goto :goto_4

    :cond_8
    invoke-virtual {v3}, LnH;->getEnabled()Z

    move-result p1

    goto :goto_3

    :goto_4
    if-eqz v2, :cond_a

    invoke-virtual {v2}, Lok2;->getAddress()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_9

    goto :goto_6

    :cond_9
    :goto_5
    move-object v11, p1

    goto :goto_7

    :cond_a
    :goto_6
    invoke-virtual {v3}, LnH;->getAddress()Ljava/lang/String;

    move-result-object p1

    goto :goto_5

    :goto_7
    if-eqz v2, :cond_c

    invoke-virtual {v2}, Lok2;->getStatus()LK22;

    move-result-object p1

    if-nez p1, :cond_b

    goto :goto_9

    :cond_b
    :goto_8
    move-object v12, p1

    goto :goto_a

    :cond_c
    :goto_9
    invoke-virtual {v3}, LnH;->getStatus()LK22;

    move-result-object p1

    goto :goto_8

    :goto_a
    invoke-direct/range {v4 .. v12}, Lok2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LL22;ZLjava/lang/String;LK22;)V

    invoke-static {v4}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {p0, v4, p1, v0}, LD22;->g(Lok2;Ljava/util/List;LAF;)Ljava/lang/Object;

    move-result-object p1

    goto/16 :goto_d

    :cond_d
    invoke-virtual {p0, v3, p1, v0}, LD22;->d(LnH;Ljava/util/List;LAF;)Ljava/lang/Object;

    move-result-object p1

    goto/16 :goto_d

    :cond_e
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_f

    goto :goto_c

    :cond_f
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_10
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_14

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LSf1;

    instance-of v4, v4, LTQ;

    if-eqz v4, :cond_10

    move-object v2, p1

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-gt v2, v3, :cond_13

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_11
    :goto_b
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_12

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, LTQ;

    if-eqz v4, :cond_11

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_b

    :cond_12
    invoke-static {v2}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LTQ;

    invoke-virtual {p0, p1, v0}, LD22;->e(LTQ;LAF;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_d

    :cond_13
    new-instance p2, Ljava/lang/Exception;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Only supports one operation! Attempted operations:\n"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_14
    :goto_c
    instance-of v2, p2, Lok2;

    if-eqz v2, :cond_15

    move-object v2, p2

    check-cast v2, Lok2;

    invoke-virtual {p0, v2, p1, v0}, LD22;->g(Lok2;Ljava/util/List;LAF;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_d

    :cond_15
    instance-of v2, p2, Lwd2;

    if-eqz v2, :cond_1e

    move-object v2, p1

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-gt v2, v3, :cond_1d

    move-object p1, p2

    check-cast p1, Lwd2;

    invoke-virtual {p0, p1, v0}, LD22;->f(Lwd2;LAF;)Ljava/lang/Object;

    move-result-object p1

    :goto_d
    if-ne p1, v1, :cond_16

    return-object v1

    :cond_16
    move-object v0, p2

    move-object p2, p1

    move-object p1, v0

    move-object v0, p0

    :goto_e
    move-object v1, p2

    check-cast v1, LO20;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v2, p1, LnH;

    if-eqz v2, :cond_17

    check-cast p1, LnH;

    invoke-virtual {p1}, LnH;->getSubscriptionId()Ljava/lang/String;

    move-result-object p1

    goto :goto_f

    :cond_17
    instance-of v2, p1, Lok2;

    if-eqz v2, :cond_1c

    check-cast p1, Lok2;

    invoke-virtual {p1}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object p1

    :goto_f
    iget-object v2, v1, LO20;->a:LP20;

    sget-object v3, LP20;->FAIL_RETRY:LP20;

    if-eq v2, v3, :cond_1c

    sget-object v3, LP20;->FAIL_UNAUTHORIZED:LP20;

    if-eq v2, v3, :cond_1c

    sget-object v3, LP20;->FAIL_PAUSE_OPREPO:LP20;

    if-ne v2, v3, :cond_18

    goto :goto_11

    :cond_18
    iget-object v1, v1, LO20;->b:Ljava/util/Map;

    if-eqz v1, :cond_1a

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_19

    goto :goto_10

    :cond_19
    move-object p1, v1

    :cond_1a
    :goto_10
    iget-object v0, v0, LD22;->d:Ly22;

    invoke-virtual {v0, p1}, Lc11;->e(Ljava/lang/String;)LQ01;

    move-result-object p1

    check-cast p1, Lx22;

    if-nez p1, :cond_1b

    goto :goto_11

    :cond_1b
    const/4 v0, 0x0

    iput-boolean v0, p1, Lx22;->e:Z

    :cond_1c
    :goto_11
    return-object p2

    :cond_1d
    new-instance p2, Ljava/lang/Exception;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "TransferSubscriptionOperation only supports one operation! Attempted operations:\n"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_1e
    new-instance p1, Ljava/lang/Exception;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unrecognized operation: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final b()Ljava/util/List;
    .locals 4

    const-string v0, "delete-subscription"

    const-string v1, "transfer-subscription"

    const-string v2, "create-subscription"

    const-string v3, "update-subscription"

    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final c(LL22;)LC22;
    .locals 1

    sget-object v0, LE22;->b:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v0, p1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_1

    const/4 v0, 0x2

    if-eq p1, v0, :cond_0

    sget-object p1, LC22;->Companion:LC22$a;

    iget-object v0, p0, LD22;->b:Lnm0;

    check-cast v0, LgT;

    invoke-virtual {v0}, LgT;->a()Llm0;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, LC22$a;->a(Llm0;)LC22;

    move-result-object p1

    return-object p1

    :cond_0
    sget-object p1, LC22;->EMAIL:LC22;

    return-object p1

    :cond_1
    sget-object p1, LC22;->SMS:LC22;

    return-object p1
.end method

.method public final d(LnH;Ljava/util/List;LAF;)Ljava/lang/Object;
    .locals 29

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v0, p2

    move-object/from16 v3, p3

    iget-object v4, v1, LD22;->c:LWl0;

    instance-of v5, v3, LF22;

    if-eqz v5, :cond_0

    move-object v5, v3

    check-cast v5, LF22;

    iget v6, v5, LF22;->k:I

    const/high16 v7, -0x80000000

    and-int v8, v6, v7

    if-eqz v8, :cond_0

    sub-int/2addr v6, v7

    iput v6, v5, LF22;->k:I

    :goto_0
    move-object v12, v5

    goto :goto_1

    :cond_0
    new-instance v5, LF22;

    invoke-direct {v5, v1, v3}, LF22;-><init>(LD22;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v3, v12, LF22;->i:Ljava/lang/Object;

    sget-object v5, LTG;->a:LTG;

    iget v6, v12, LF22;->k:I

    const/4 v13, 0x3

    const/4 v14, 0x2

    const/4 v15, 0x1

    if-eqz v6, :cond_4

    if-eq v6, v15, :cond_3

    if-eq v6, v14, :cond_2

    if-ne v6, v13, :cond_1

    iget-object v0, v12, LF22;->h:Ljava/lang/String;

    iget-object v2, v12, LF22;->g:LnH;

    iget-object v4, v12, LF22;->f:LD22;

    :goto_2
    :try_start_0
    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_b

    :catch_0
    move-exception v0

    goto/16 :goto_d

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v0, v12, LF22;->h:Ljava/lang/String;

    iget-object v2, v12, LF22;->g:LnH;

    iget-object v4, v12, LF22;->f:LD22;

    goto :goto_2

    :cond_3
    iget-object v2, v12, LF22;->g:LnH;

    iget-object v4, v12, LF22;->f:LD22;

    :try_start_1
    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_0

    goto/16 :goto_9

    :cond_4
    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    move-object v3, v0

    check-cast v3, Ljava/lang/Iterable;

    instance-of v6, v3, Ljava/util/Collection;

    if-eqz v6, :cond_5

    move-object v6, v3

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_5

    goto :goto_3

    :cond_5
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LSf1;

    instance-of v6, v6, LTQ;

    if-eqz v6, :cond_6

    new-instance v16, LO20;

    sget-object v17, LP20;->SUCCESS:LP20;

    const/16 v21, 0xe

    const/16 v22, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-direct/range {v16 .. v22}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v16

    :cond_7
    :goto_3
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    invoke-interface {v0, v3}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v0

    :cond_8
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v3

    move-object v6, v3

    check-cast v6, LSf1;

    instance-of v6, v6, Lok2;

    if-eqz v6, :cond_8

    goto :goto_4

    :cond_9
    const/4 v3, 0x0

    :goto_4
    check-cast v3, Lok2;

    if-eqz v3, :cond_a

    invoke-virtual {v3}, Lok2;->getEnabled()Z

    move-result v0

    goto :goto_5

    :cond_a
    invoke-virtual {v2}, LnH;->getEnabled()Z

    move-result v0

    :goto_5
    if-eqz v3, :cond_c

    invoke-virtual {v3}, Lok2;->getAddress()Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_b

    goto :goto_7

    :cond_b
    :goto_6
    move-object/from16 v19, v6

    goto :goto_8

    :cond_c
    :goto_7
    invoke-virtual {v2}, LnH;->getAddress()Ljava/lang/String;

    move-result-object v6

    goto :goto_6

    :goto_8
    if-eqz v3, :cond_d

    invoke-virtual {v3}, Lok2;->getStatus()LK22;

    move-result-object v3

    if-nez v3, :cond_e

    :cond_d
    invoke-virtual {v2}, LnH;->getStatus()LK22;

    move-result-object v3

    :cond_e
    :try_start_2
    new-instance v16, LA22;

    invoke-virtual {v2}, LnH;->getType()LL22;

    move-result-object v6

    invoke-virtual {v1, v6}, LD22;->c(LL22;)LC22;

    move-result-object v18

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v20

    invoke-virtual {v3}, LK22;->b()I

    move-result v0

    new-instance v3, Ljava/lang/Integer;

    invoke-direct {v3, v0}, Ljava/lang/Integer;-><init>(I)V

    sget-object v0, Laf1;->a:Laf1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Laf1;->a()Ljava/lang/String;

    move-result-object v22

    sget-object v23, Landroid/os/Build;->MODEL:Ljava/lang/String;

    sget-object v24, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    sget-object v0, LCJ1;->a:LCJ1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LCJ1;->a()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v25

    sget-object v0, LhT;->a:LhT;

    move-object v6, v4

    check-cast v6, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v6, v6, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v6}, LhT;->b(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v26

    move-object v0, v4

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v0, v0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0}, LhT;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v27

    sget-object v0, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    check-cast v4, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v4, v4, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, Lcom/onesignal/common/AndroidUtils;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v28

    const/16 v17, 0x0

    move-object/from16 v21, v3

    invoke-direct/range {v16 .. v28}, LA22;-><init>(Ljava/lang/String;LC22;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2}, LnH;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    iget-object v3, v1, LD22;->i:LQD0;

    iget-object v4, v1, LD22;->j:LQq0;

    invoke-static {v2, v0, v3, v4}, LW20;->a(LSf1;Ljava/lang/String;LQD0;LQq0;)LCz0;

    move-result-object v0

    iget-object v3, v1, LD22;->a:Lgp0;

    invoke-virtual {v2}, LnH;->getAppId()Ljava/lang/String;

    move-result-object v7

    iget-object v8, v0, LCz0;->a:Ljava/lang/String;

    iget-object v9, v0, LCz0;->b:Ljava/lang/String;

    iget-object v11, v0, LCz0;->c:Ljava/lang/String;

    iput-object v1, v12, LF22;->f:LD22;

    iput-object v2, v12, LF22;->g:LnH;

    iput v15, v12, LF22;->k:I

    move-object v6, v3

    check-cast v6, Lo22;

    move-object/from16 v10, v16

    invoke-virtual/range {v6 .. v12}, Lo22;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LA22;Ljava/lang/String;LAF;)Ljava/io/Serializable;

    move-result-object v3
    :try_end_2
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_2 .. :try_end_2} :catch_1

    if-ne v3, v5, :cond_f

    goto :goto_a

    :cond_f
    move-object v4, v1

    :goto_9
    :try_start_3
    check-cast v3, Lkotlin/Pair;

    if-nez v3, :cond_10

    new-instance v16, LO20;

    sget-object v17, LP20;->SUCCESS:LP20;

    const/16 v21, 0xe

    const/16 v22, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-direct/range {v16 .. v22}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v16

    :cond_10
    iget-object v0, v3, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v3, v3, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v3, LuK1;

    if-eqz v3, :cond_11

    iget-object v6, v4, LD22;->h:Lcm0;

    invoke-virtual {v2}, LnH;->getOnesignalId()Ljava/lang/String;

    move-result-object v7

    sget-object v8, Ltp0;->SUBSCRIPTION:Ltp0;

    iput-object v4, v12, LF22;->f:LD22;

    iput-object v2, v12, LF22;->g:LnH;

    iput-object v0, v12, LF22;->h:Ljava/lang/String;

    iput v14, v12, LF22;->k:I

    check-cast v6, LGD;

    invoke-virtual {v6, v7, v8, v3, v12}, LGD;->d(Ljava/lang/String;Ltp0;LuK1;LAF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v5, :cond_12

    goto :goto_a

    :cond_11
    iget-object v3, v4, LD22;->h:Lcm0;

    iput-object v4, v12, LF22;->f:LD22;

    iput-object v2, v12, LF22;->g:LnH;

    iput-object v0, v12, LF22;->h:Ljava/lang/String;

    iput v13, v12, LF22;->k:I

    check-cast v3, LGD;

    invoke-virtual {v3}, LGD;->c()V

    sget-object v3, LTi2;->a:LTi2;

    if-ne v3, v5, :cond_12

    :goto_a
    return-object v5

    :cond_12
    :goto_b
    iget-object v3, v4, LD22;->d:Ly22;

    iget-object v5, v4, LD22;->e:LpD;

    invoke-virtual {v2}, LnH;->getSubscriptionId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Lc11;->e(Ljava/lang/String;)LQ01;

    move-result-object v3

    check-cast v3, Lx22;

    if-eqz v3, :cond_13

    const-string v6, "id"

    const/16 v7, 0x8

    invoke-static {v3, v6, v0, v7}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    :cond_13
    invoke-virtual {v5}, LmV1;->a()LQ01;

    move-result-object v3

    check-cast v3, LoD;

    invoke-virtual {v3}, LoD;->getPushSubscriptionId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2}, LnH;->getSubscriptionId()Ljava/lang/String;

    move-result-object v6

    invoke-static {v3, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_14

    invoke-virtual {v5}, LmV1;->a()LQ01;

    move-result-object v3

    check-cast v3, LoD;

    invoke-virtual {v3, v0}, LoD;->L(Ljava/lang/String;)V

    :cond_14
    new-instance v5, LO20;

    sget-object v6, LP20;->SUCCESS:LP20;

    invoke-virtual {v2}, LnH;->getSubscriptionId()Ljava/lang/String;

    move-result-object v3

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v7}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v7

    const/16 v10, 0xc

    const/4 v11, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-direct/range {v5 .. v11}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    :try_end_3
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_3 .. :try_end_3} :catch_0

    return-object v5

    :goto_c
    move-object v4, v1

    goto :goto_d

    :catch_1
    move-exception v0

    goto :goto_c

    :goto_d
    sget-object v3, Lt81;->a:Lt81;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v3, v0, Lcom/onesignal/common/exceptions/BackendException;->a:I

    invoke-static {v3}, Lt81;->a(I)Lt81$a;

    move-result-object v5

    sget-object v6, LE22;->a:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v5, v6, v5

    if-eq v5, v15, :cond_1a

    if-eq v5, v14, :cond_19

    if-eq v5, v13, :cond_19

    const/4 v6, 0x4

    if-eq v5, v6, :cond_18

    const/4 v6, 0x5

    if-ne v5, v6, :cond_17

    const/16 v5, 0x194

    if-ne v3, v5, :cond_15

    iget-object v3, v4, LD22;->g:LM81;

    invoke-virtual {v2}, LnH;->getOnesignalId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, LM81;->b(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_15

    new-instance v5, LO20;

    sget-object v6, LP20;->FAIL_RETRY:LP20;

    const/4 v10, 0x6

    const/4 v11, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    iget-object v9, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v5 .. v11}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v5

    :cond_15
    iget-object v3, v4, LD22;->f:LQo0;

    invoke-virtual {v2}, LnH;->getAppId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2}, LnH;->getOnesignalId()Ljava/lang/String;

    move-result-object v2

    check-cast v3, LyD1;

    invoke-virtual {v3, v4, v2}, LyD1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v8

    if-nez v8, :cond_16

    new-instance v9, LO20;

    sget-object v10, LP20;->FAIL_NORETRY:LP20;

    const/16 v14, 0xe

    const/4 v15, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    invoke-direct/range {v9 .. v15}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v9

    :cond_16
    new-instance v5, LO20;

    sget-object v6, LP20;->FAIL_RETRY:LP20;

    const/4 v10, 0x2

    const/4 v11, 0x0

    const/4 v7, 0x0

    iget-object v9, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v5 .. v11}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v5

    :cond_17
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_18
    new-instance v2, LO20;

    sget-object v3, LP20;->FAIL_UNAUTHORIZED:LP20;

    const/4 v7, 0x6

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    iget-object v6, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v2 .. v8}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_e

    :cond_19
    new-instance v3, LO20;

    sget-object v4, LP20;->FAIL_NORETRY:LP20;

    const/16 v8, 0xe

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-direct/range {v3 .. v9}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v2, v3

    goto :goto_e

    :cond_1a
    new-instance v4, LO20;

    sget-object v5, LP20;->FAIL_RETRY:LP20;

    const/4 v9, 0x6

    const/4 v10, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    iget-object v8, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v4 .. v10}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v2, v4

    :goto_e
    return-object v2
.end method

.method public final e(LTQ;LAF;)Ljava/lang/Object;
    .locals 12

    instance-of v0, p2, LG22;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LG22;

    iget v1, v0, LG22;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LG22;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LG22;

    invoke-direct {v0, p0, p2}, LG22;-><init>(LD22;LyF;)V

    :goto_0
    iget-object p2, v0, LG22;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LG22;->j:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LG22;->g:LTQ;

    iget-object v1, v0, LG22;->f:LD22;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    move-object p2, v0

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LD22;->i:LQD0;

    iget-object v2, p0, LD22;->j:LQq0;

    invoke-static {p1, p2, v2}, LW20;->b(LSf1;LQD0;LQq0;)Ljava/lang/String;

    move-result-object p2

    :try_start_1
    iget-object v2, p0, LD22;->a:Lgp0;

    invoke-virtual {p1}, LTQ;->getAppId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1}, LTQ;->getSubscriptionId()Ljava/lang/String;

    move-result-object v5

    iput-object p0, v0, LG22;->f:LD22;

    iput-object p1, v0, LG22;->g:LTQ;

    iput v3, v0, LG22;->j:I

    check-cast v2, Lo22;

    invoke-virtual {v2, v4, v5, p2, v0}, Lo22;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p2
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_1

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    move-object v1, p0

    :goto_1
    :try_start_2
    iget-object p2, v1, LD22;->d:Ly22;

    invoke-virtual {p1}, LTQ;->getSubscriptionId()Ljava/lang/String;

    move-result-object v0

    const-string v2, "HYDRATE"

    invoke-virtual {p2, v0, v2}, Lc11;->k(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_2 .. :try_end_2} :catch_0

    new-instance v4, LO20;

    sget-object v5, LP20;->SUCCESS:LP20;

    const/16 v9, 0xe

    const/4 v10, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v4 .. v10}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v4

    :goto_2
    move-object v1, p0

    goto :goto_3

    :catch_1
    move-exception v0

    move-object p2, v0

    goto :goto_2

    :goto_3
    sget-object v0, Lt81;->a:Lt81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p2, Lcom/onesignal/common/exceptions/BackendException;->a:I

    invoke-static {v0}, Lt81;->a(I)Lt81$a;

    move-result-object v2

    sget-object v4, LE22;->a:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v2, v4, v2

    if-eq v2, v3, :cond_9

    const/4 v3, 0x4

    if-eq v2, v3, :cond_8

    const/4 v3, 0x5

    if-eq v2, v3, :cond_4

    new-instance v4, LO20;

    sget-object v5, LP20;->FAIL_NORETRY:LP20;

    const/16 v9, 0xe

    const/4 v10, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v4 .. v10}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto/16 :goto_5

    :cond_4
    const/16 v2, 0x194

    if-ne v0, v2, :cond_7

    invoke-virtual {p1}, LTQ;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LTQ;->getSubscriptionId()Ljava/lang/String;

    move-result-object p1

    filled-new-array {v0, p1}, [Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    instance-of v0, p1, Ljava/util/Collection;

    if-eqz v0, :cond_5

    move-object v0, p1

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_5

    goto :goto_4

    :cond_5
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_6
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iget-object v2, v1, LD22;->g:LM81;

    invoke-virtual {v2, v0}, LM81;->b(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_6

    new-instance v2, LO20;

    sget-object v3, LP20;->FAIL_RETRY:LP20;

    const/4 v7, 0x6

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    iget-object v6, p2, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v2 .. v8}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v4, v2

    goto :goto_5

    :cond_7
    :goto_4
    new-instance v3, LO20;

    sget-object v4, LP20;->SUCCESS:LP20;

    const/16 v8, 0xe

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-direct/range {v3 .. v9}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v4, v3

    goto :goto_5

    :cond_8
    new-instance v4, LO20;

    sget-object v5, LP20;->FAIL_UNAUTHORIZED:LP20;

    const/4 v9, 0x6

    const/4 v10, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    iget-object v8, p2, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v4 .. v10}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_5

    :cond_9
    new-instance v5, LO20;

    sget-object v6, LP20;->FAIL_RETRY:LP20;

    const/4 v10, 0x6

    const/4 v11, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    iget-object v9, p2, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v5 .. v11}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v4, v5

    :goto_5
    return-object v4
.end method

.method public final f(Lwd2;LAF;)Ljava/lang/Object;
    .locals 10

    instance-of v0, p2, LI22;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LI22;

    iget v1, v0, LI22;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LI22;->h:I

    :goto_0
    move-object v7, v0

    goto :goto_1

    :cond_0
    new-instance v0, LI22;

    invoke-direct {v0, p0, p2}, LI22;-><init>(LD22;LyF;)V

    goto :goto_0

    :goto_1
    iget-object p2, v7, LI22;->f:Ljava/lang/Object;

    sget-object v0, LTG;->a:LTG;

    iget v1, v7, LI22;->h:I

    const/4 v8, 0x1

    if-eqz v1, :cond_2

    if-ne v1, v8, :cond_1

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

    invoke-virtual {p1}, Lwd2;->getOnesignalId()Ljava/lang/String;

    move-result-object p2

    iget-object v1, p0, LD22;->i:LQD0;

    iget-object v2, p0, LD22;->j:LQq0;

    invoke-static {p1, p2, v1, v2}, LW20;->a(LSf1;Ljava/lang/String;LQD0;LQq0;)LCz0;

    move-result-object p2

    :try_start_1
    iget-object v1, p0, LD22;->a:Lgp0;

    invoke-virtual {p1}, Lwd2;->getAppId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lwd2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p2, LCz0;->a:Ljava/lang/String;

    iget-object v5, p2, LCz0;->b:Ljava/lang/String;

    iget-object v6, p2, LCz0;->c:Ljava/lang/String;

    iput v8, v7, LI22;->h:I

    check-cast v1, Lo22;

    invoke-virtual/range {v1 .. v7}, Lo22;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_2
    new-instance v1, LO20;

    sget-object v2, LP20;->SUCCESS:LP20;

    const/16 v6, 0xe

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v1 .. v7}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v1

    :goto_3
    sget-object p2, Lt81;->a:Lt81;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p2, p1, Lcom/onesignal/common/exceptions/BackendException;->a:I

    invoke-static {p2}, Lt81;->a(I)Lt81$a;

    move-result-object p2

    sget-object v0, LE22;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p2, v0, p2

    if-eq p2, v8, :cond_5

    const/4 v0, 0x4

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

.method public final g(Lok2;Ljava/util/List;LAF;)Ljava/lang/Object;
    .locals 27

    move-object/from16 v1, p0

    move-object/from16 v0, p3

    iget-object v2, v1, LD22;->c:LWl0;

    instance-of v3, v0, LJ22;

    if-eqz v3, :cond_0

    move-object v3, v0

    check-cast v3, LJ22;

    iget v4, v3, LJ22;->k:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, LJ22;->k:I

    :goto_0
    move-object v9, v3

    goto :goto_1

    :cond_0
    new-instance v3, LJ22;

    invoke-direct {v3, v1, v0}, LJ22;-><init>(LD22;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v0, v9, LJ22;->i:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v9, LJ22;->k:I

    const/4 v10, 0x3

    const/4 v11, 0x2

    const/4 v12, 0x1

    if-eqz v4, :cond_4

    if-eq v4, v12, :cond_3

    if-eq v4, v11, :cond_2

    if-ne v4, v10, :cond_1

    iget-object v2, v9, LJ22;->g:Lok2;

    iget-object v3, v9, LJ22;->f:LD22;

    :goto_2
    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_7

    :catch_0
    move-exception v0

    goto/16 :goto_9

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v2, v9, LJ22;->g:Lok2;

    iget-object v3, v9, LJ22;->f:LD22;

    goto :goto_2

    :cond_3
    iget-object v2, v9, LJ22;->h:Lok2;

    iget-object v4, v9, LJ22;->g:Lok2;

    iget-object v5, v9, LJ22;->f:LD22;

    :try_start_1
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_1

    move-object v13, v2

    move-object v2, v4

    goto/16 :goto_3

    :catch_1
    move-exception v0

    move-object v3, v5

    goto/16 :goto_9

    :cond_4
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static/range {p2 .. p2}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    const-string v4, "null cannot be cast to non-null type com.onesignal.user.internal.operations.UpdateSubscriptionOperation"

    invoke-static {v0, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v13, v0

    check-cast v13, Lok2;

    :try_start_2
    new-instance v14, LA22;

    invoke-virtual {v13}, Lok2;->getType()LL22;

    move-result-object v0

    invoke-virtual {v1, v0}, LD22;->c(LL22;)LC22;

    move-result-object v16

    invoke-virtual {v13}, Lok2;->getAddress()Ljava/lang/String;

    move-result-object v17

    invoke-virtual {v13}, Lok2;->getEnabled()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v18

    invoke-virtual {v13}, Lok2;->getStatus()LK22;

    move-result-object v0

    invoke-virtual {v0}, LK22;->b()I

    move-result v0

    new-instance v4, Ljava/lang/Integer;

    invoke-direct {v4, v0}, Ljava/lang/Integer;-><init>(I)V

    sget-object v0, Laf1;->a:Laf1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Laf1;->a()Ljava/lang/String;

    move-result-object v20

    sget-object v21, Landroid/os/Build;->MODEL:Ljava/lang/String;

    sget-object v22, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    sget-object v0, LCJ1;->a:LCJ1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LCJ1;->a()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v23

    sget-object v0, LhT;->a:LhT;

    move-object v5, v2

    check-cast v5, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v5, v5, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5}, LhT;->b(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v24

    move-object v0, v2

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v0, v0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0}, LhT;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v25

    sget-object v0, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    check-cast v2, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v2, v2, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lcom/onesignal/common/AndroidUtils;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v26

    const/4 v15, 0x0

    move-object/from16 v19, v4

    invoke-direct/range {v14 .. v26}, LA22;-><init>(Ljava/lang/String;LC22;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, v1, LD22;->i:LQD0;

    iget-object v2, v1, LD22;->j:LQq0;

    invoke-static {v13, v0, v2}, LW20;->b(LSf1;LQD0;LQq0;)Ljava/lang/String;

    move-result-object v8

    iget-object v0, v1, LD22;->a:Lgp0;

    invoke-virtual {v13}, Lok2;->getAppId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v13}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v6

    iput-object v1, v9, LJ22;->f:LD22;

    move-object/from16 v2, p1

    iput-object v2, v9, LJ22;->g:Lok2;

    iput-object v13, v9, LJ22;->h:Lok2;

    iput v12, v9, LJ22;->k:I

    move-object v4, v0

    check-cast v4, Lo22;

    move-object v7, v14

    invoke-virtual/range {v4 .. v9}, Lo22;->e(Ljava/lang/String;Ljava/lang/String;LA22;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_2 .. :try_end_2} :catch_3

    if-ne v0, v3, :cond_5

    goto :goto_6

    :cond_5
    move-object v5, v1

    :goto_3
    :try_start_3
    check-cast v0, LuK1;

    const/4 v4, 0x0

    if-eqz v0, :cond_6

    iget-object v6, v5, LD22;->h:Lcm0;

    invoke-virtual {v2}, Lok2;->getOnesignalId()Ljava/lang/String;

    move-result-object v2

    sget-object v7, Ltp0;->SUBSCRIPTION:Ltp0;

    iput-object v5, v9, LJ22;->f:LD22;

    iput-object v13, v9, LJ22;->g:Lok2;

    iput-object v4, v9, LJ22;->h:Lok2;

    iput v11, v9, LJ22;->k:I

    check-cast v6, LGD;

    invoke-virtual {v6, v2, v7, v0, v9}, LGD;->d(Ljava/lang/String;Ltp0;LuK1;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_7

    goto :goto_6

    :goto_4
    move-object v3, v5

    :goto_5
    move-object v2, v13

    goto :goto_9

    :catch_2
    move-exception v0

    goto :goto_4

    :cond_6
    iget-object v0, v5, LD22;->h:Lcm0;

    iput-object v5, v9, LJ22;->f:LD22;

    iput-object v13, v9, LJ22;->g:Lok2;

    iput-object v4, v9, LJ22;->h:Lok2;

    iput v10, v9, LJ22;->k:I

    check-cast v0, LGD;

    invoke-virtual {v0}, LGD;->c()V

    sget-object v0, LTi2;->a:LTi2;
    :try_end_3
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_3 .. :try_end_3} :catch_2

    if-ne v0, v3, :cond_7

    :goto_6
    return-object v3

    :cond_7
    :goto_7
    new-instance v4, LO20;

    sget-object v5, LP20;->SUCCESS:LP20;

    const/16 v9, 0xe

    const/4 v10, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v4 .. v10}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v4

    :goto_8
    move-object v3, v1

    goto :goto_5

    :catch_3
    move-exception v0

    goto :goto_8

    :goto_9
    sget-object v4, Lt81;->a:Lt81;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v4, v0, Lcom/onesignal/common/exceptions/BackendException;->a:I

    invoke-static {v4}, Lt81;->a(I)Lt81$a;

    move-result-object v5

    sget-object v6, LE22;->a:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v5, v6, v5

    if-eq v5, v12, :cond_12

    const/4 v6, 0x4

    if-eq v5, v6, :cond_11

    const/4 v6, 0x5

    if-eq v5, v6, :cond_8

    new-instance v7, LO20;

    sget-object v8, LP20;->FAIL_NORETRY:LP20;

    const/16 v12, 0xe

    const/4 v13, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-direct/range {v7 .. v13}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto/16 :goto_c

    :cond_8
    const/16 v5, 0x194

    if-ne v4, v5, :cond_b

    invoke-virtual {v2}, Lok2;->getOnesignalId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v5

    filled-new-array {v4, v5}, [Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    instance-of v5, v4, Ljava/util/Collection;

    if-eqz v5, :cond_9

    move-object v5, v4

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_9

    goto :goto_a

    :cond_9
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_a
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_b

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    iget-object v6, v3, LD22;->g:LM81;

    invoke-virtual {v6, v5}, LM81;->b(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_a

    new-instance v6, LO20;

    sget-object v7, LP20;->FAIL_RETRY:LP20;

    const/4 v11, 0x6

    const/4 v12, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    iget-object v10, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v6 .. v12}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v6

    :cond_b
    :goto_a
    sget-object v0, Ljm0;->a:Ljm0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljm0;->a()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v2}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v0

    iget-object v4, v3, LD22;->d:Ly22;

    iget-object v3, v3, LD22;->e:LpD;

    invoke-virtual {v4, v0}, Lc11;->e(Ljava/lang/String;)LQ01;

    move-result-object v4

    check-cast v4, Lx22;

    const/16 v5, 0x8

    if-eqz v4, :cond_c

    const-string v6, "id"

    invoke-static {v4, v6, v8, v5}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    :cond_c
    if-eqz v4, :cond_d

    const/4 v6, 0x0

    const-string v7, "HYDRATE"

    const-string v9, "remoteDisabledReason"

    invoke-static {v4, v9, v6, v7, v5}, LQ01;->B(LQ01;Ljava/lang/String;ILjava/lang/String;I)V

    :cond_d
    if-eqz v4, :cond_e

    sget-object v5, Lz22;->e:Lz22$a;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, Lz22$a;->a(Lx22;)Lkotlin/Pair;

    move-result-object v4

    goto :goto_b

    :cond_e
    sget-object v4, LK22;->Companion:LK22$a;

    invoke-virtual {v2}, Lok2;->getStatus()LK22;

    move-result-object v5

    invoke-virtual {v5}, LK22;->b()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5}, LK22$a;->a(Ljava/lang/Integer;)LK22;

    move-result-object v4

    if-eqz v4, :cond_f

    new-instance v4, Lkotlin/Pair;

    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    sget-object v6, LK22;->SUBSCRIBED:LK22;

    invoke-direct {v4, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_b

    :cond_f
    new-instance v4, Lkotlin/Pair;

    invoke-virtual {v2}, Lok2;->getEnabled()Z

    move-result v5

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    invoke-virtual {v2}, Lok2;->getStatus()LK22;

    move-result-object v6

    invoke-direct {v4, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_b
    iget-object v5, v4, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    iget-object v4, v4, Lkotlin/Pair;->b:Ljava/lang/Object;

    move-object v12, v4

    check-cast v12, LK22;

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v4

    check-cast v4, LoD;

    invoke-virtual {v4}, LoD;->getPushSubscriptionId()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_10

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0, v8}, LoD;->L(Ljava/lang/String;)V

    :cond_10
    new-instance v13, LO20;

    sget-object v14, LP20;->FAIL_NORETRY:LP20;

    new-instance v4, LnH;

    invoke-virtual {v2}, Lok2;->getAppId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2}, Lok2;->getOnesignalId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2}, LSf1;->getExternalId()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2}, Lok2;->getType()LL22;

    move-result-object v9

    invoke-virtual {v2}, Lok2;->getAddress()Ljava/lang/String;

    move-result-object v11

    invoke-direct/range {v4 .. v12}, LnH;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LL22;ZLjava/lang/String;LK22;)V

    invoke-static {v4}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v16

    const/16 v18, 0xa

    const/16 v19, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    invoke-direct/range {v13 .. v19}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v7, v13

    goto :goto_c

    :cond_11
    new-instance v2, LO20;

    sget-object v3, LP20;->FAIL_UNAUTHORIZED:LP20;

    const/4 v7, 0x6

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    iget-object v6, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v2 .. v8}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v7, v2

    goto :goto_c

    :cond_12
    new-instance v3, LO20;

    sget-object v4, LP20;->FAIL_RETRY:LP20;

    const/4 v8, 0x6

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    iget-object v7, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v3 .. v9}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v7, v3

    :goto_c
    return-object v7
.end method
