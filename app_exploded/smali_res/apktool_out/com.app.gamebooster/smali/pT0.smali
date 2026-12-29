.class public final LpT0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LXn0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LpT0$a;
    }
.end annotation


# static fields
.field public static final synthetic m:I


# instance fields
.field public final a:LNq0;

.field public final b:LWl0;

.field public final c:Lnm0;

.field public final d:Lnp0;

.field public final e:LLq0;

.field public final f:Lqt1;

.field public final g:Ly22;

.field public final h:LpD;

.field public final i:LYm0;

.field public final j:LQD0;

.field public final k:LQq0;

.field public final l:Lcm0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LpT0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LpT0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LNq0;LWl0;Lnm0;Lnp0;LLq0;Lqt1;Ly22;LpD;LYm0;LQD0;LQq0;Lcm0;)V
    .locals 1

    const-string v0, "_identityOperationExecutor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_application"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_deviceService"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_userBackend"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityModelStore"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_propertiesModelStore"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_subscriptionsModelStore"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_languageContext"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_jwtTokenStore"

    invoke-static {p10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityVerificationService"

    invoke-static {p11, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_consistencyManager"

    invoke-static {p12, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LpT0;->a:LNq0;

    iput-object p2, p0, LpT0;->b:LWl0;

    iput-object p3, p0, LpT0;->c:Lnm0;

    iput-object p4, p0, LpT0;->d:Lnp0;

    iput-object p5, p0, LpT0;->e:LLq0;

    iput-object p6, p0, LpT0;->f:Lqt1;

    iput-object p7, p0, LpT0;->g:Ly22;

    iput-object p8, p0, LpT0;->h:LpD;

    iput-object p9, p0, LpT0;->i:LYm0;

    iput-object p10, p0, LpT0;->j:LQD0;

    iput-object p11, p0, LpT0;->k:LQq0;

    iput-object p12, p0, LpT0;->l:Lcm0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;LyF;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "LoginUserOperationExecutor(operation: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {p1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LSf1;

    instance-of v1, v0, LoT0;

    if-eqz v1, :cond_0

    check-cast v0, LoT0;

    invoke-static {p1}, Ltz;->N0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    check-cast p2, LAF;

    invoke-virtual {p0, v0, p1, p2}, LpT0;->d(LoT0;Ljava/util/List;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/Exception;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v1, "Unrecognized operation: "

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final b()Ljava/util/List;
    .locals 1

    const-string v0, "login-user"

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final c(LoT0;Ljava/util/List;LAF;)Ljava/lang/Object;
    .locals 29

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p3

    const-string v3, "onesignal_id"

    instance-of v4, v2, LrT0;

    if-eqz v4, :cond_0

    move-object v4, v2

    check-cast v4, LrT0;

    iget v5, v4, LrT0;->l:I

    const/high16 v6, -0x80000000

    and-int v7, v5, v6

    if-eqz v7, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, LrT0;->l:I

    :goto_0
    move-object v11, v4

    goto :goto_1

    :cond_0
    new-instance v4, LrT0;

    invoke-direct {v4, v1, v2}, LrT0;-><init>(LpT0;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v2, v11, LrT0;->j:Ljava/lang/Object;

    sget-object v4, LTG;->a:LTG;

    iget v5, v11, LrT0;->l:I

    const/4 v12, 0x1

    const/4 v13, 0x2

    if-eqz v5, :cond_3

    if-eq v5, v12, :cond_2

    if-ne v5, v13, :cond_1

    iget-object v0, v11, LrT0;->i:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v3, v11, LrT0;->h:Ljava/lang/Object;

    check-cast v3, Ljava/util/Map;

    iget-object v4, v11, LrT0;->g:Ljava/lang/Object;

    check-cast v4, Ljava/util/Map;

    iget-object v5, v11, LrT0;->f:Ljava/lang/Object;

    check-cast v5, LoT0;

    :try_start_0
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v10, 0x0

    goto/16 :goto_14

    :catch_0
    move-exception v0

    goto/16 :goto_17

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v0, v11, LrT0;->i:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v5, v11, LrT0;->h:Ljava/lang/Object;

    check-cast v5, Ljava/util/Map;

    iget-object v6, v11, LrT0;->g:Ljava/lang/Object;

    check-cast v6, LoT0;

    iget-object v7, v11, LrT0;->f:Ljava/lang/Object;

    check-cast v7, LpT0;

    :try_start_1
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_0

    move-object/from16 v28, v2

    move-object v2, v0

    move-object v0, v6

    move-object v6, v7

    move-object v7, v5

    move-object/from16 v5, v28

    goto/16 :goto_b

    :cond_3
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v9, Ljava/util/LinkedHashMap;

    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    sget-object v2, LFb2;->a:LFb2;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/time/ZoneId;->systemDefault()Ljava/time/ZoneId;

    move-result-object v2

    invoke-virtual {v2}, Ljava/time/ZoneId;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    const-string v5, "timezone_id"

    invoke-interface {v9, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v1, LpT0;->i:LYm0;

    check-cast v2, LGI0;

    invoke-virtual {v2}, LGI0;->a()Ljava/lang/String;

    move-result-object v2

    const-string v5, "language"

    invoke-interface {v9, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, LSf1;->getExternalId()Ljava/lang/String;

    move-result-object v2

    sget-object v5, Lt00;->a:Lt00;

    if-eqz v2, :cond_4

    invoke-static {v5}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v2

    invoke-virtual {v0}, LSf1;->getExternalId()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    const-string v7, "external_id"

    invoke-interface {v2, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v7, v2

    goto :goto_2

    :cond_4
    move-object v7, v5

    :goto_2
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_e

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LSf1;

    instance-of v8, v6, LnH;

    if-eqz v8, :cond_8

    check-cast v6, LnH;

    invoke-static {v5}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v5

    invoke-virtual {v6}, LnH;->getType()LL22;

    move-result-object v8

    sget-object v10, LqT0;->c:[I

    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    move-result v8

    aget v8, v10, v8

    if-eq v8, v12, :cond_6

    if-eq v8, v13, :cond_5

    sget-object v8, LC22;->Companion:LC22$a;

    iget-object v10, v1, LpT0;->c:Lnm0;

    check-cast v10, LgT;

    invoke-virtual {v10}, LgT;->a()Llm0;

    move-result-object v10

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v10}, LC22$a;->a(Llm0;)LC22;

    move-result-object v8

    :goto_4
    move-object/from16 v17, v8

    goto :goto_5

    :cond_5
    sget-object v8, LC22;->EMAIL:LC22;

    goto :goto_4

    :cond_6
    sget-object v8, LC22;->SMS:LC22;

    goto :goto_4

    :goto_5
    sget-object v8, Ljm0;->a:Ljm0;

    invoke-virtual {v6}, LnH;->getSubscriptionId()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v10}, Ljm0;->b(Ljava/lang/String;)Z

    move-result v8

    if-nez v8, :cond_7

    invoke-virtual {v6}, LnH;->getSubscriptionId()Ljava/lang/String;

    move-result-object v8

    move-object/from16 v16, v8

    goto :goto_6

    :cond_7
    const/16 v16, 0x0

    :goto_6
    invoke-virtual {v6}, LnH;->getSubscriptionId()Ljava/lang/String;

    move-result-object v8

    new-instance v15, LA22;

    invoke-virtual {v6}, LnH;->getAddress()Ljava/lang/String;

    move-result-object v18

    invoke-virtual {v6}, LnH;->getEnabled()Z

    move-result v10

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v19

    invoke-virtual {v6}, LnH;->getStatus()LK22;

    move-result-object v6

    invoke-virtual {v6}, LK22;->b()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v20

    sget-object v6, Laf1;->a:Laf1;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Laf1;->a()Ljava/lang/String;

    move-result-object v21

    sget-object v22, Landroid/os/Build;->MODEL:Ljava/lang/String;

    sget-object v23, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    sget-object v6, LCJ1;->a:LCJ1;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LCJ1;->a()Z

    move-result v6

    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v24

    sget-object v6, LhT;->a:LhT;

    iget-object v10, v1, LpT0;->b:LWl0;

    check-cast v10, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v13, v10, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v13}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v13}, LhT;->b(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v25

    iget-object v6, v10, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v6}, LhT;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v26

    sget-object v6, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    iget-object v10, v10, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v10}, Lcom/onesignal/common/AndroidUtils;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v27

    invoke-direct/range {v15 .. v27}, LA22;-><init>(Ljava/lang/String;LC22;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v5, v8, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_7
    const/4 v13, 0x2

    goto/16 :goto_3

    :cond_8
    instance-of v8, v6, Lwd2;

    if-eqz v8, :cond_a

    check-cast v6, Lwd2;

    invoke-static {v5}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v8

    invoke-virtual {v6}, Lwd2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v10

    invoke-interface {v8, v10}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_9

    invoke-virtual {v6}, Lwd2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v10

    new-instance v15, LA22;

    invoke-virtual {v6}, Lwd2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v16

    invoke-virtual {v6}, Lwd2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v13

    invoke-interface {v5, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    invoke-static {v13}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v13, LA22;

    iget-object v13, v13, LA22;->b:LC22;

    invoke-virtual {v6}, Lwd2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v14

    invoke-interface {v5, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    invoke-static {v14}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v14, LA22;

    iget-object v14, v14, LA22;->c:Ljava/lang/String;

    invoke-virtual {v6}, Lwd2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v12

    invoke-interface {v5, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    invoke-static {v12}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v12, LA22;

    iget-object v12, v12, LA22;->d:Ljava/lang/Boolean;

    move-object/from16 p2, v2

    invoke-virtual {v6}, Lwd2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v5, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v2, LA22;

    iget-object v2, v2, LA22;->e:Ljava/lang/Integer;

    move-object/from16 v20, v2

    invoke-virtual {v6}, Lwd2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v5, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v2, LA22;

    iget-object v2, v2, LA22;->f:Ljava/lang/String;

    move-object/from16 v21, v2

    invoke-virtual {v6}, Lwd2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v5, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v2, LA22;

    iget-object v2, v2, LA22;->g:Ljava/lang/String;

    move-object/from16 v22, v2

    invoke-virtual {v6}, Lwd2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v5, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v2, LA22;

    iget-object v2, v2, LA22;->h:Ljava/lang/String;

    move-object/from16 v23, v2

    invoke-virtual {v6}, Lwd2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v5, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v2, LA22;

    iget-object v2, v2, LA22;->i:Ljava/lang/Boolean;

    move-object/from16 v24, v2

    invoke-virtual {v6}, Lwd2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v5, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v2, LA22;

    iget-object v2, v2, LA22;->j:Ljava/lang/Integer;

    move-object/from16 v25, v2

    invoke-virtual {v6}, Lwd2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v5, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v2, LA22;

    iget-object v2, v2, LA22;->k:Ljava/lang/String;

    invoke-virtual {v6}, Lwd2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v5, LA22;

    iget-object v5, v5, LA22;->l:Ljava/lang/String;

    move-object/from16 v26, v2

    move-object/from16 v27, v5

    move-object/from16 v19, v12

    move-object/from16 v17, v13

    move-object/from16 v18, v14

    invoke-direct/range {v15 .. v27}, LA22;-><init>(Ljava/lang/String;LC22;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v8, v10, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_8

    :cond_9
    move-object/from16 p2, v2

    invoke-virtual {v6}, Lwd2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v2

    new-instance v12, LA22;

    invoke-virtual {v6}, Lwd2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v13

    const/16 v25, 0xffe

    const/16 v26, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-direct/range {v12 .. v26}, LA22;-><init>(Ljava/lang/String;LC22;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-interface {v8, v2, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_8
    move-object/from16 v2, p2

    move-object v5, v8

    :goto_9
    const/4 v12, 0x1

    goto/16 :goto_7

    :cond_a
    move-object/from16 p2, v2

    instance-of v2, v6, Lok2;

    if-eqz v2, :cond_c

    check-cast v6, Lok2;

    invoke-static {v5}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v2

    invoke-virtual {v6}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v8

    invoke-interface {v2, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_b

    invoke-virtual {v6}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v8

    new-instance v12, LA22;

    invoke-virtual {v6}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v10

    invoke-interface {v5, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v10, LA22;

    iget-object v13, v10, LA22;->a:Ljava/lang/String;

    invoke-virtual {v6}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v10

    invoke-interface {v5, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v10, LA22;

    iget-object v14, v10, LA22;->b:LC22;

    invoke-virtual {v6}, Lok2;->getAddress()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v6}, Lok2;->getEnabled()Z

    move-result v10

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v16

    invoke-virtual {v6}, Lok2;->getStatus()LK22;

    move-result-object v10

    invoke-virtual {v10}, LK22;->b()I

    move-result v10

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v17

    invoke-virtual {v6}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v10

    invoke-interface {v5, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v10, LA22;

    iget-object v10, v10, LA22;->f:Ljava/lang/String;

    move-object/from16 v18, v6

    invoke-virtual/range {v18 .. v18}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v6, LA22;

    iget-object v6, v6, LA22;->g:Ljava/lang/String;

    move-object/from16 v19, v6

    invoke-virtual/range {v18 .. v18}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v6, LA22;

    iget-object v6, v6, LA22;->h:Ljava/lang/String;

    move-object/from16 v20, v6

    invoke-virtual/range {v18 .. v18}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v6, LA22;

    iget-object v6, v6, LA22;->i:Ljava/lang/Boolean;

    move-object/from16 v21, v6

    invoke-virtual/range {v18 .. v18}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v6, LA22;

    iget-object v6, v6, LA22;->j:Ljava/lang/Integer;

    move-object/from16 v22, v6

    invoke-virtual/range {v18 .. v18}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v6, LA22;

    iget-object v6, v6, LA22;->k:Ljava/lang/String;

    move-object/from16 v23, v6

    invoke-virtual/range {v18 .. v18}, Lok2;->getSubscriptionId()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v5, LA22;

    iget-object v5, v5, LA22;->l:Ljava/lang/String;

    move-object/from16 v24, v5

    move-object/from16 v18, v10

    invoke-direct/range {v12 .. v24}, LA22;-><init>(Ljava/lang/String;LC22;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v2, v8, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_b
    move-object v5, v2

    const/4 v12, 0x1

    const/4 v13, 0x2

    move-object/from16 v2, p2

    goto/16 :goto_3

    :cond_c
    instance-of v2, v6, LTQ;

    if-eqz v2, :cond_d

    check-cast v6, LTQ;

    invoke-static {v5}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v5

    invoke-virtual {v6}, LTQ;->getSubscriptionId()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v5, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v2, p2

    goto/16 :goto_9

    :cond_d
    new-instance v0, Ljava/lang/Exception;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Unrecognized operation: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_e
    :try_start_2
    invoke-static {v5}, LfW0;->r0(Ljava/util/Map;)Ljava/util/List;

    move-result-object v2

    iget-object v5, v1, LpT0;->j:LQD0;

    iget-object v6, v1, LpT0;->k:LQq0;

    invoke-static {v0, v5, v6}, LW20;->b(LSf1;LQD0;LQq0;)Ljava/lang/String;

    move-result-object v10

    iget-object v5, v1, LpT0;->d:Lnp0;

    invoke-virtual {v0}, LoT0;->getAppId()Ljava/lang/String;

    move-result-object v6

    move-object v8, v2

    check-cast v8, Ljava/lang/Iterable;

    new-instance v12, Ljava/util/ArrayList;

    const/16 v13, 0xa

    invoke-static {v8, v13}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v13

    invoke-direct {v12, v13}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_a
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_f

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lkotlin/Pair;

    iget-object v13, v13, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v13, LA22;

    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_a

    :cond_f
    iput-object v1, v11, LrT0;->f:Ljava/lang/Object;

    iput-object v0, v11, LrT0;->g:Ljava/lang/Object;

    iput-object v7, v11, LrT0;->h:Ljava/lang/Object;

    iput-object v2, v11, LrT0;->i:Ljava/lang/Object;

    const/4 v8, 0x1

    iput v8, v11, LrT0;->l:I

    check-cast v5, LJk2;

    move-object v8, v12

    invoke-virtual/range {v5 .. v11}, LJk2;->a(Ljava/lang/String;Ljava/util/Map;Ljava/util/ArrayList;Ljava/util/LinkedHashMap;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v4, :cond_10

    goto/16 :goto_13

    :cond_10
    move-object v6, v1

    :goto_b
    check-cast v5, LoH;

    new-instance v8, Ljava/util/LinkedHashMap;

    invoke-direct {v8}, Ljava/util/LinkedHashMap;-><init>()V

    iget-object v9, v5, LoH;->a:Ljava/util/Map;

    invoke-interface {v9, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v9, Ljava/lang/String;

    invoke-virtual {v0}, LoT0;->getOnesignalId()Ljava/lang/String;

    move-result-object v10

    invoke-interface {v8, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v10, v6, LpT0;->e:LLq0;

    iget-object v12, v6, LpT0;->h:LpD;

    invoke-virtual {v10}, LmV1;->a()LQ01;

    move-result-object v10

    check-cast v10, LKq0;

    iget-object v13, v6, LpT0;->f:Lqt1;

    invoke-virtual {v13}, LmV1;->a()LQ01;

    move-result-object v13

    check-cast v13, Lpt1;

    invoke-virtual {v10}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v0}, LoT0;->getOnesignalId()Ljava/lang/String;

    move-result-object v15

    invoke-static {v14, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    const/16 v15, 0x8

    if-eqz v14, :cond_11

    invoke-static {v10, v3, v9, v15}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    :cond_11
    invoke-virtual {v13}, Lpt1;->getOnesignalId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0}, LoT0;->getOnesignalId()Ljava/lang/String;

    move-result-object v10

    invoke-static {v3, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_12

    const-string v3, "onesignalId"

    invoke-static {v13, v3, v9, v15}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    :cond_12
    iget-object v3, v5, LoH;->c:Ljava/util/List;

    check-cast v3, Ljava/lang/Iterable;

    invoke-static {v3}, Ltz;->x1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v3

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_1f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lkotlin/Pair;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_d
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_14

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    move-object v15, v14

    check-cast v15, LA22;

    iget-object v15, v15, LA22;->a:Ljava/lang/String;

    iget-object v1, v10, Lkotlin/Pair;->a:Ljava/lang/Object;

    invoke-static {v15, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_13

    goto :goto_e

    :cond_13
    move-object/from16 v1, p0

    const/16 v15, 0x8

    goto :goto_d

    :cond_14
    const/4 v14, 0x0

    :goto_e
    check-cast v14, LA22;

    if-nez v14, :cond_18

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_16

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object v14, v13

    check-cast v14, LA22;

    iget-object v15, v14, LA22;->c:Ljava/lang/String;

    move-object/from16 p2, v1

    iget-object v1, v10, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v1, LA22;

    iget-object v1, v1, LA22;->c:Ljava/lang/String;

    invoke-static {v15, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_15

    iget-object v1, v14, LA22;->c:Ljava/lang/String;

    if-eqz v1, :cond_15

    invoke-static {v1}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_17

    :cond_15
    move-object/from16 v1, p2

    goto :goto_f

    :cond_16
    const/4 v13, 0x0

    :cond_17
    move-object v14, v13

    check-cast v14, LA22;

    :cond_18
    if-nez v14, :cond_1b

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_19
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_1a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object v14, v13

    check-cast v14, LA22;

    iget-object v14, v14, LA22;->b:LC22;

    iget-object v15, v10, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v15, LA22;

    iget-object v15, v15, LA22;->b:LC22;

    if-ne v14, v15, :cond_19

    goto :goto_10

    :cond_1a
    const/4 v13, 0x0

    :goto_10
    move-object v14, v13

    check-cast v14, LA22;

    :cond_1b
    if-eqz v14, :cond_1e

    iget-object v1, v14, LA22;->a:Ljava/lang/String;

    iget-object v10, v10, Lkotlin/Pair;->a:Ljava/lang/Object;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v8, v10, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v12}, LmV1;->a()LQ01;

    move-result-object v13

    check-cast v13, LoD;

    invoke-virtual {v13}, LoD;->getPushSubscriptionId()Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_1c

    invoke-virtual {v12}, LmV1;->a()LQ01;

    move-result-object v13

    check-cast v13, LoD;

    invoke-virtual {v13, v1}, LoD;->L(Ljava/lang/String;)V

    :cond_1c
    iget-object v13, v6, LpT0;->g:Ly22;

    check-cast v10, Ljava/lang/String;

    invoke-virtual {v13, v10}, Lc11;->e(Ljava/lang/String;)LQ01;

    move-result-object v10

    check-cast v10, Lx22;

    if-eqz v10, :cond_1d

    const-string v13, "id"

    const/16 v15, 0x8

    invoke-static {v10, v13, v1, v15}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    :goto_11
    const/4 v10, 0x0

    goto :goto_12

    :cond_1d
    const/16 v15, 0x8

    goto :goto_11

    :cond_1e
    const/16 v15, 0x8

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "LoginUserOperationExecutor.createUser response is missing subscription data for "

    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v10, v10, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v10, Ljava/lang/String;

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v10, 0x0

    invoke-static {v1, v10}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_12
    invoke-static {v3}, LCg2;->k(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v1

    invoke-interface {v1, v14}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    move-object/from16 v1, p0

    goto/16 :goto_c

    :cond_1f
    const/4 v10, 0x0

    iget-object v1, v6, LpT0;->k:LQq0;

    invoke-virtual {v1}, LQq0;->b()Z

    move-result v1

    if-eqz v1, :cond_21

    iget-object v1, v5, LoH;->d:LuK1;

    if-eqz v1, :cond_21

    iget-object v2, v6, LpT0;->l:Lcm0;

    sget-object v3, Ltp0;->USER:Ltp0;

    iput-object v0, v11, LrT0;->f:Ljava/lang/Object;

    iput-object v7, v11, LrT0;->g:Ljava/lang/Object;

    iput-object v8, v11, LrT0;->h:Ljava/lang/Object;

    iput-object v9, v11, LrT0;->i:Ljava/lang/Object;

    const/4 v5, 0x2

    iput v5, v11, LrT0;->l:I

    check-cast v2, LGD;

    invoke-virtual {v2, v9, v3, v1, v11}, LGD;->d(Ljava/lang/String;Ltp0;LuK1;LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v4, :cond_20

    :goto_13
    return-object v4

    :cond_20
    move-object v5, v0

    move-object v4, v7

    move-object v3, v8

    move-object v0, v9

    :goto_14
    move-object v9, v0

    move-object v13, v3

    move-object v7, v4

    move-object v0, v5

    goto :goto_15

    :cond_21
    move-object v13, v8

    :goto_15
    invoke-interface {v7}, Ljava/util/Map;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_22

    new-instance v1, LXF1;

    invoke-virtual {v0}, LoT0;->getAppId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, LSf1;->getExternalId()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v2, v9, v0}, LXF1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v14

    goto :goto_16

    :cond_22
    move-object v14, v10

    :goto_16
    new-instance v11, LO20;

    sget-object v12, LP20;->SUCCESS:LP20;

    const/16 v16, 0x8

    const/16 v17, 0x0

    const/4 v15, 0x0

    invoke-direct/range {v11 .. v17}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    :try_end_2
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_2 .. :try_end_2} :catch_0

    return-object v11

    :goto_17
    sget-object v1, Lt81;->a:Lt81;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v1, v0, Lcom/onesignal/common/exceptions/BackendException;->a:I

    invoke-static {v1}, Lt81;->a(I)Lt81$a;

    move-result-object v1

    sget-object v2, LqT0;->b:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v2, v1

    const/4 v8, 0x1

    if-eq v1, v8, :cond_24

    const/4 v5, 0x2

    if-eq v1, v5, :cond_23

    new-instance v6, LO20;

    sget-object v7, LP20;->FAIL_PAUSE_OPREPO:LP20;

    const/16 v11, 0xe

    const/4 v12, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-direct/range {v6 .. v12}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_18

    :cond_23
    new-instance v7, LO20;

    sget-object v8, LP20;->FAIL_UNAUTHORIZED:LP20;

    const/4 v12, 0x6

    const/4 v13, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    iget-object v11, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v7 .. v13}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v6, v7

    goto :goto_18

    :cond_24
    new-instance v1, LO20;

    move-object v2, v1

    sget-object v1, LP20;->FAIL_RETRY:LP20;

    const/4 v5, 0x6

    const/4 v6, 0x0

    move-object v3, v2

    const/4 v2, 0x0

    move-object v4, v3

    const/4 v3, 0x0

    iget-object v0, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    move-object/from16 v28, v4

    move-object v4, v0

    move-object/from16 v0, v28

    invoke-direct/range {v0 .. v6}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v6, v0

    :goto_18
    return-object v6
.end method

.method public final d(LoT0;Ljava/util/List;LAF;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    instance-of v4, v3, LsT0;

    if-eqz v4, :cond_0

    move-object v4, v3

    check-cast v4, LsT0;

    iget v5, v4, LsT0;->k:I

    const/high16 v6, -0x80000000

    and-int v7, v5, v6

    if-eqz v7, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, LsT0;->k:I

    goto :goto_0

    :cond_0
    new-instance v4, LsT0;

    invoke-direct {v4, v0, v3}, LsT0;-><init>(LpT0;LyF;)V

    :goto_0
    iget-object v3, v4, LsT0;->i:Ljava/lang/Object;

    sget-object v5, LTG;->a:LTG;

    iget v6, v4, LsT0;->k:I

    const/4 v7, 0x4

    const/4 v8, 0x3

    const/4 v9, 0x1

    const/4 v10, 0x2

    if-eqz v6, :cond_5

    if-eq v6, v9, :cond_4

    if-eq v6, v10, :cond_3

    if-eq v6, v8, :cond_2

    if-ne v6, v7, :cond_1

    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_3
    iget-object v1, v4, LsT0;->h:Ljava/util/List;

    check-cast v1, Ljava/util/List;

    iget-object v2, v4, LsT0;->g:LoT0;

    iget-object v6, v4, LsT0;->f:LpT0;

    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v20, v2

    move-object v2, v1

    move-object/from16 v1, v20

    goto/16 :goto_3

    :cond_4
    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_5
    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    move-object v3, v2

    check-cast v3, Ljava/lang/Iterable;

    instance-of v6, v3, Ljava/util/Collection;

    if-eqz v6, :cond_6

    move-object v6, v3

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_6

    goto :goto_1

    :cond_6
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_8

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LSf1;

    instance-of v11, v6, LnH;

    if-nez v11, :cond_9

    instance-of v6, v6, Lwd2;

    if-eqz v6, :cond_7

    goto :goto_2

    :cond_8
    :goto_1
    invoke-virtual {v1}, LSf1;->getExternalId()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_9

    new-instance v11, LO20;

    sget-object v12, LP20;->FAIL_NORETRY:LP20;

    const/16 v16, 0xe

    const/16 v17, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    invoke-direct/range {v11 .. v17}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v11

    :cond_9
    :goto_2
    invoke-virtual {v1}, LoT0;->getExistingOnesignalId()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_13

    invoke-virtual {v1}, LSf1;->getExternalId()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_13

    iget-object v3, v0, LpT0;->k:LQq0;

    invoke-virtual {v3}, LQq0;->a()Z

    move-result v3

    if-eqz v3, :cond_a

    goto/16 :goto_4

    :cond_a
    new-instance v11, LZR1;

    invoke-virtual {v1}, LoT0;->getAppId()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v1}, LoT0;->getExistingOnesignalId()Ljava/lang/String;

    move-result-object v13

    invoke-static {v13}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, LSf1;->getExternalId()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v1}, LSf1;->getExternalId()Ljava/lang/String;

    move-result-object v16

    invoke-static/range {v16 .. v16}, Lbz0;->n(Ljava/lang/Object;)V

    const-string v15, "external_id"

    invoke-direct/range {v11 .. v16}, LZR1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v11}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    iput-object v0, v4, LsT0;->f:LpT0;

    iput-object v1, v4, LsT0;->g:LoT0;

    move-object v6, v2

    check-cast v6, Ljava/util/List;

    iput-object v6, v4, LsT0;->h:Ljava/util/List;

    iput v10, v4, LsT0;->k:I

    iget-object v6, v0, LpT0;->a:LNq0;

    invoke-virtual {v6, v3, v4}, LNq0;->a(Ljava/util/List;LyF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v5, :cond_b

    goto/16 :goto_5

    :cond_b
    move-object v6, v0

    :goto_3
    check-cast v3, LO20;

    iget-object v11, v3, LO20;->a:LP20;

    sget-object v12, LqT0;->a:[I

    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    move-result v11

    aget v11, v12, v11

    if-eq v11, v9, :cond_10

    const/16 v9, 0x22

    const/4 v12, 0x0

    if-eq v11, v10, :cond_e

    if-eq v11, v8, :cond_c

    new-instance v13, LO20;

    iget-object v14, v3, LO20;->a:LP20;

    const/16 v18, 0xe

    const/16 v19, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    invoke-direct/range {v13 .. v19}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v13

    :cond_c
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v8, "LoginUserOperationExecutor encountered error. Attempt to recover by switching to user with \"external_id\": \""

    invoke-direct {v3, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, LSf1;->getExternalId()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v12}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object v12, v4, LsT0;->f:LpT0;

    iput-object v12, v4, LsT0;->g:LoT0;

    iput-object v12, v4, LsT0;->h:Ljava/util/List;

    iput v7, v4, LsT0;->k:I

    invoke-virtual {v6, v1, v2, v4}, LpT0;->c(LoT0;Ljava/util/List;LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v5, :cond_d

    goto/16 :goto_5

    :cond_d
    return-object v1

    :cond_e
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v7, "LoginUserOperationExecutor now handling 409 response with \"code\": \"user-2\" by switching to user with \"external_id\": \""

    invoke-direct {v3, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, LSf1;->getExternalId()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v12}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object v12, v4, LsT0;->f:LpT0;

    iput-object v12, v4, LsT0;->g:LoT0;

    iput-object v12, v4, LsT0;->h:Ljava/util/List;

    iput v8, v4, LsT0;->k:I

    invoke-virtual {v6, v1, v2, v4}, LpT0;->c(LoT0;Ljava/util/List;LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v5, :cond_f

    goto :goto_5

    :cond_f
    return-object v1

    :cond_10
    invoke-virtual {v1}, LoT0;->getExistingOnesignalId()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v3, v6, LpT0;->e:LLq0;

    iget-object v4, v6, LpT0;->f:Lqt1;

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v3

    check-cast v3, LKq0;

    invoke-virtual {v3}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1}, LoT0;->getOnesignalId()Ljava/lang/String;

    move-result-object v5

    invoke-static {v3, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const/16 v5, 0x8

    if-eqz v3, :cond_11

    iget-object v3, v6, LpT0;->e:LLq0;

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v3

    const-string v6, "onesignal_id"

    invoke-static {v3, v6, v2, v5}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    :cond_11
    invoke-virtual {v4}, LmV1;->a()LQ01;

    move-result-object v3

    check-cast v3, Lpt1;

    invoke-virtual {v3}, Lpt1;->getOnesignalId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1}, LoT0;->getOnesignalId()Ljava/lang/String;

    move-result-object v6

    invoke-static {v3, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_12

    invoke-virtual {v4}, LmV1;->a()LQ01;

    move-result-object v3

    const-string v4, "onesignalId"

    invoke-static {v3, v4, v2, v5}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    :cond_12
    new-instance v6, LO20;

    sget-object v7, LP20;->SUCCESS_STARTING_ONLY:LP20;

    invoke-virtual {v1}, LoT0;->getOnesignalId()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, LLz;->p(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v8

    const/16 v11, 0xc

    const/4 v12, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-direct/range {v6 .. v12}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v6

    :cond_13
    :goto_4
    iput v9, v4, LsT0;->k:I

    invoke-virtual {v0, v1, v2, v4}, LpT0;->c(LoT0;Ljava/util/List;LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v5, :cond_14

    :goto_5
    return-object v5

    :cond_14
    return-object v1
.end method
