.class public final Lpk2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LXn0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lpk2$a;
    }
.end annotation


# instance fields
.field public final a:Lnp0;

.field public final b:LLq0;

.field public final c:Lqt1;

.field public final d:LQo0;

.field public final e:LM81;

.field public final f:Lcm0;

.field public final g:LQD0;

.field public final h:LQq0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lpk2$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lpk2$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lnp0;LLq0;Lqt1;LQo0;LM81;Lcm0;LQD0;LQq0;)V
    .locals 1

    const-string v0, "_userBackend"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityModelStore"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_propertiesModelStore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_buildUserService"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_newRecordState"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_consistencyManager"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_jwtTokenStore"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityVerificationService"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lpk2;->a:Lnp0;

    iput-object p2, p0, Lpk2;->b:LLq0;

    iput-object p3, p0, Lpk2;->c:Lqt1;

    iput-object p4, p0, Lpk2;->d:LQo0;

    iput-object p5, p0, Lpk2;->e:LM81;

    iput-object p6, p0, Lpk2;->f:Lcm0;

    iput-object p7, p0, Lpk2;->g:LQD0;

    iput-object p8, p0, Lpk2;->h:LQq0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;LyF;)Ljava/lang/Object;
    .locals 32

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    instance-of v3, v2, Lrk2;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, Lrk2;

    iget v4, v3, Lrk2;->l:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Lrk2;->l:I

    :goto_0
    move-object v12, v3

    goto :goto_1

    :cond_0
    new-instance v3, Lrk2;

    invoke-direct {v3, v1, v2}, Lrk2;-><init>(Lpk2;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v2, v12, Lrk2;->j:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v12, Lrk2;->l:I

    const/4 v13, 0x3

    const/4 v14, 0x2

    const/4 v15, 0x0

    const/4 v5, 0x1

    if-eqz v4, :cond_4

    if-eq v4, v5, :cond_3

    if-eq v4, v14, :cond_2

    if-ne v4, v13, :cond_1

    iget-object v3, v12, Lrk2;->i:Ljava/lang/String;

    iget-object v4, v12, Lrk2;->h:Ljava/lang/String;

    iget-object v0, v12, Lrk2;->g:Ljava/util/List;

    check-cast v0, Ljava/util/List;

    iget-object v6, v12, Lrk2;->f:Lpk2;

    :goto_2
    :try_start_0
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception v0

    move v13, v5

    goto/16 :goto_1c

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v3, v12, Lrk2;->i:Ljava/lang/String;

    iget-object v4, v12, Lrk2;->h:Ljava/lang/String;

    iget-object v0, v12, Lrk2;->g:Ljava/util/List;

    check-cast v0, Ljava/util/List;

    iget-object v6, v12, Lrk2;->f:Lpk2;

    goto :goto_2

    :goto_3
    move v13, v5

    goto/16 :goto_19

    :cond_3
    iget-object v4, v12, Lrk2;->i:Ljava/lang/String;

    iget-object v6, v12, Lrk2;->h:Ljava/lang/String;

    iget-object v0, v12, Lrk2;->g:Ljava/util/List;

    check-cast v0, Ljava/util/List;

    iget-object v7, v12, Lrk2;->f:Lpk2;

    :try_start_1
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_1

    move-object v15, v4

    move v13, v5

    move-object v4, v6

    move-object v6, v7

    goto/16 :goto_16

    :catch_1
    move-exception v0

    move-object v3, v4

    move v13, v5

    move-object v4, v6

    move-object v6, v7

    goto/16 :goto_1c

    :cond_4
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    sget-object v2, LfS0;->DEBUG:LfS0;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v6, "UpdateUserOperationExecutor(operation: "

    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v6, 0x29

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v4}, LPS0;->d(LfS0;Ljava/lang/String;)V

    new-instance v16, Lst1;

    const/16 v23, 0x3f

    const/16 v24, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    invoke-direct/range {v16 .. v24}, Lst1;-><init>(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v17, Lot1;

    const/16 v22, 0xf

    const/16 v23, 0x0

    invoke-direct/range {v17 .. v23}, Lot1;-><init>(Ljava/lang/Long;Ljava/lang/Integer;Ljava/math/BigDecimal;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const/4 v4, 0x0

    move v9, v4

    move-object v4, v15

    move-object v6, v4

    move-object/from16 v8, v16

    move-object/from16 v10, v17

    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_24

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LSf1;

    instance-of v11, v7, LgS1;

    const-string v13, "operation"

    iget-object v14, v8, Lst1;->a:Ljava/util/Map;

    if-eqz v11, :cond_8

    if-nez v6, :cond_5

    move-object v4, v7

    check-cast v4, LgS1;

    invoke-virtual {v4}, LgS1;->getAppId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4}, LgS1;->getOnesignalId()Ljava/lang/String;

    move-result-object v4

    :cond_5
    sget-object v11, LDt1;->a:LDt1;

    check-cast v7, LgS1;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7, v13}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v14, :cond_6

    invoke-static {v14}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v11

    goto :goto_5

    :cond_6
    move-object v11, v15

    :goto_5
    if-nez v11, :cond_7

    new-instance v11, Ljava/util/LinkedHashMap;

    invoke-direct {v11}, Ljava/util/LinkedHashMap;-><init>()V

    :cond_7
    invoke-virtual {v7}, LgS1;->getKey()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v7}, LgS1;->getValue()Ljava/lang/String;

    move-result-object v7

    invoke-interface {v11, v13, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v17, Lst1;

    iget-object v7, v8, Lst1;->e:Ljava/lang/Double;

    iget-object v13, v8, Lst1;->f:Ljava/lang/Double;

    iget-object v14, v8, Lst1;->b:Ljava/lang/String;

    move/from16 v24, v5

    iget-object v5, v8, Lst1;->c:Ljava/lang/String;

    iget-object v8, v8, Lst1;->d:Ljava/lang/String;

    move-object/from16 v20, v5

    move-object/from16 v22, v7

    move-object/from16 v21, v8

    move-object/from16 v18, v11

    move-object/from16 v23, v13

    move-object/from16 v19, v14

    invoke-direct/range {v17 .. v23}, Lst1;-><init>(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V

    :goto_6
    move-object/from16 v8, v17

    :goto_7
    move/from16 v5, v24

    :goto_8
    const/4 v13, 0x3

    const/4 v14, 0x2

    goto :goto_4

    :cond_8
    move/from16 v24, v5

    instance-of v5, v7, LWQ;

    if-eqz v5, :cond_c

    if-nez v6, :cond_9

    move-object v4, v7

    check-cast v4, LWQ;

    invoke-virtual {v4}, LWQ;->getAppId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4}, LWQ;->getOnesignalId()Ljava/lang/String;

    move-result-object v4

    :cond_9
    sget-object v5, LDt1;->a:LDt1;

    check-cast v7, LWQ;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7, v13}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v14, :cond_a

    invoke-static {v14}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v5

    goto :goto_9

    :cond_a
    move-object v5, v15

    :goto_9
    if-nez v5, :cond_b

    new-instance v5, Ljava/util/LinkedHashMap;

    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    :cond_b
    invoke-virtual {v7}, LWQ;->getKey()Ljava/lang/String;

    move-result-object v7

    invoke-interface {v5, v7, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v17, Lst1;

    iget-object v7, v8, Lst1;->e:Ljava/lang/Double;

    iget-object v11, v8, Lst1;->f:Ljava/lang/Double;

    iget-object v13, v8, Lst1;->b:Ljava/lang/String;

    iget-object v14, v8, Lst1;->c:Ljava/lang/String;

    iget-object v8, v8, Lst1;->d:Ljava/lang/String;

    move-object/from16 v18, v5

    move-object/from16 v22, v7

    move-object/from16 v21, v8

    move-object/from16 v23, v11

    move-object/from16 v19, v13

    move-object/from16 v20, v14

    invoke-direct/range {v17 .. v23}, Lst1;-><init>(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V

    goto :goto_6

    :cond_c
    instance-of v5, v7, LdS1;

    if-eqz v5, :cond_18

    if-nez v6, :cond_d

    move-object v4, v7

    check-cast v4, LdS1;

    invoke-virtual {v4}, LdS1;->getAppId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4}, LdS1;->getOnesignalId()Ljava/lang/String;

    move-result-object v4

    :cond_d
    sget-object v5, LDt1;->a:LDt1;

    check-cast v7, LdS1;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7, v13}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7}, LdS1;->getProperty()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v11

    sparse-switch v11, :sswitch_data_0

    goto/16 :goto_e

    :sswitch_0
    const-string v11, "locationLongitude"

    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_e

    goto/16 :goto_e

    :cond_e
    new-instance v17, Lst1;

    invoke-virtual {v7}, LdS1;->getValue()Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_f

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_f

    invoke-static {v5}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v13

    invoke-static {v13, v14}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    move-object/from16 v23, v5

    goto :goto_a

    :cond_f
    move-object/from16 v23, v15

    :goto_a
    iget-object v5, v8, Lst1;->a:Ljava/util/Map;

    iget-object v7, v8, Lst1;->b:Ljava/lang/String;

    iget-object v11, v8, Lst1;->c:Ljava/lang/String;

    iget-object v13, v8, Lst1;->d:Ljava/lang/String;

    iget-object v8, v8, Lst1;->e:Ljava/lang/Double;

    move-object/from16 v18, v5

    move-object/from16 v19, v7

    move-object/from16 v22, v8

    move-object/from16 v20, v11

    move-object/from16 v21, v13

    invoke-direct/range {v17 .. v23}, Lst1;-><init>(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V

    goto/16 :goto_6

    :sswitch_1
    const-string v11, "country"

    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_10

    goto/16 :goto_e

    :cond_10
    new-instance v17, Lst1;

    invoke-virtual {v7}, LdS1;->getValue()Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_11

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    move-object/from16 v21, v5

    goto :goto_b

    :cond_11
    move-object/from16 v21, v15

    :goto_b
    iget-object v5, v8, Lst1;->e:Ljava/lang/Double;

    iget-object v7, v8, Lst1;->f:Ljava/lang/Double;

    iget-object v11, v8, Lst1;->a:Ljava/util/Map;

    iget-object v13, v8, Lst1;->b:Ljava/lang/String;

    iget-object v8, v8, Lst1;->c:Ljava/lang/String;

    move-object/from16 v22, v5

    move-object/from16 v23, v7

    move-object/from16 v20, v8

    move-object/from16 v18, v11

    move-object/from16 v19, v13

    invoke-direct/range {v17 .. v23}, Lst1;-><init>(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V

    goto/16 :goto_6

    :sswitch_2
    const-string v11, "locationLatitude"

    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12

    goto/16 :goto_e

    :cond_12
    new-instance v17, Lst1;

    invoke-virtual {v7}, LdS1;->getValue()Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_13

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_13

    invoke-static {v5}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v13

    invoke-static {v13, v14}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    move-object/from16 v22, v5

    goto :goto_c

    :cond_13
    move-object/from16 v22, v15

    :goto_c
    iget-object v5, v8, Lst1;->f:Ljava/lang/Double;

    iget-object v7, v8, Lst1;->a:Ljava/util/Map;

    iget-object v11, v8, Lst1;->b:Ljava/lang/String;

    iget-object v13, v8, Lst1;->c:Ljava/lang/String;

    iget-object v8, v8, Lst1;->d:Ljava/lang/String;

    move-object/from16 v23, v5

    move-object/from16 v18, v7

    move-object/from16 v21, v8

    move-object/from16 v19, v11

    move-object/from16 v20, v13

    invoke-direct/range {v17 .. v23}, Lst1;-><init>(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V

    goto/16 :goto_6

    :sswitch_3
    const-string v11, "language"

    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_15

    new-instance v17, Lst1;

    invoke-virtual {v7}, LdS1;->getValue()Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_14

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    move-object/from16 v19, v5

    goto :goto_d

    :cond_14
    move-object/from16 v19, v15

    :goto_d
    iget-object v5, v8, Lst1;->e:Ljava/lang/Double;

    iget-object v7, v8, Lst1;->f:Ljava/lang/Double;

    iget-object v11, v8, Lst1;->a:Ljava/util/Map;

    iget-object v13, v8, Lst1;->c:Ljava/lang/String;

    iget-object v8, v8, Lst1;->d:Ljava/lang/String;

    move-object/from16 v22, v5

    move-object/from16 v23, v7

    move-object/from16 v21, v8

    move-object/from16 v18, v11

    move-object/from16 v20, v13

    invoke-direct/range {v17 .. v23}, Lst1;-><init>(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V

    goto/16 :goto_6

    :sswitch_4
    const-string v11, "timezone"

    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_16

    :cond_15
    :goto_e
    new-instance v17, Lst1;

    iget-object v5, v8, Lst1;->e:Ljava/lang/Double;

    iget-object v7, v8, Lst1;->f:Ljava/lang/Double;

    iget-object v11, v8, Lst1;->a:Ljava/util/Map;

    iget-object v13, v8, Lst1;->b:Ljava/lang/String;

    iget-object v14, v8, Lst1;->c:Ljava/lang/String;

    iget-object v8, v8, Lst1;->d:Ljava/lang/String;

    move-object/from16 v22, v5

    move-object/from16 v23, v7

    move-object/from16 v21, v8

    move-object/from16 v18, v11

    move-object/from16 v19, v13

    move-object/from16 v20, v14

    invoke-direct/range {v17 .. v23}, Lst1;-><init>(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V

    goto/16 :goto_6

    :cond_16
    new-instance v25, Lst1;

    invoke-virtual {v7}, LdS1;->getValue()Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_17

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    move-object/from16 v28, v5

    goto :goto_f

    :cond_17
    move-object/from16 v28, v15

    :goto_f
    iget-object v5, v8, Lst1;->e:Ljava/lang/Double;

    iget-object v7, v8, Lst1;->f:Ljava/lang/Double;

    iget-object v11, v8, Lst1;->a:Ljava/util/Map;

    iget-object v13, v8, Lst1;->b:Ljava/lang/String;

    iget-object v8, v8, Lst1;->d:Ljava/lang/String;

    move-object/from16 v30, v5

    move-object/from16 v31, v7

    move-object/from16 v29, v8

    move-object/from16 v26, v11

    move-object/from16 v27, v13

    invoke-direct/range {v25 .. v31}, Lst1;-><init>(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V

    move-object/from16 v8, v25

    goto/16 :goto_7

    :cond_18
    instance-of v5, v7, Lid2;

    iget-object v11, v10, Lot1;->d:Ljava/util/List;

    iget-object v13, v10, Lot1;->c:Ljava/math/BigDecimal;

    iget-object v14, v10, Lot1;->a:Ljava/lang/Long;

    iget-object v10, v10, Lot1;->b:Ljava/lang/Integer;

    if-eqz v5, :cond_1b

    if-nez v6, :cond_19

    check-cast v7, Lid2;

    invoke-virtual {v7}, Lid2;->getAppId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v7}, Lid2;->getOnesignalId()Ljava/lang/String;

    move-result-object v4

    :cond_19
    if-eqz v10, :cond_1a

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_10

    :cond_1a
    move/from16 v5, v24

    :goto_10
    new-instance v10, Lot1;

    new-instance v7, Ljava/lang/Integer;

    invoke-direct {v7, v5}, Ljava/lang/Integer;-><init>(I)V

    invoke-direct {v10, v14, v7, v13, v11}, Lot1;-><init>(Ljava/lang/Long;Ljava/lang/Integer;Ljava/math/BigDecimal;Ljava/util/List;)V

    move/from16 v5, v24

    move v9, v5

    goto/16 :goto_8

    :cond_1b
    instance-of v5, v7, Lhd2;

    if-eqz v5, :cond_1e

    if-nez v6, :cond_1c

    move-object v4, v7

    check-cast v4, Lhd2;

    invoke-virtual {v4}, Lhd2;->getAppId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4}, Lhd2;->getOnesignalId()Ljava/lang/String;

    move-result-object v4

    :cond_1c
    if-eqz v14, :cond_1d

    invoke-virtual {v14}, Ljava/lang/Long;->longValue()J

    move-result-wide v17

    check-cast v7, Lhd2;

    invoke-virtual {v7}, Lhd2;->getSessionTime()J

    move-result-wide v19

    add-long v19, v19, v17

    :goto_11
    move-object/from16 p1, v4

    move-wide/from16 v4, v19

    goto :goto_12

    :cond_1d
    check-cast v7, Lhd2;

    invoke-virtual {v7}, Lhd2;->getSessionTime()J

    move-result-wide v19

    goto :goto_11

    :goto_12
    new-instance v7, Lot1;

    new-instance v14, Ljava/lang/Long;

    invoke-direct {v14, v4, v5}, Ljava/lang/Long;-><init>(J)V

    invoke-direct {v7, v14, v10, v13, v11}, Lot1;-><init>(Ljava/lang/Long;Ljava/lang/Integer;Ljava/math/BigDecimal;Ljava/util/List;)V

    move-object/from16 v4, p1

    move-object v10, v7

    goto/16 :goto_7

    :cond_1e
    instance-of v5, v7, LZc2;

    if-eqz v5, :cond_23

    if-nez v6, :cond_1f

    move-object v4, v7

    check-cast v4, LZc2;

    invoke-virtual {v4}, LZc2;->getAppId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4}, LZc2;->getOnesignalId()Ljava/lang/String;

    move-result-object v4

    :cond_1f
    if-eqz v13, :cond_20

    move-object v5, v7

    check-cast v5, LZc2;

    invoke-virtual {v5}, LZc2;->getAmountSpent()Ljava/math/BigDecimal;

    move-result-object v5

    invoke-virtual {v13, v5}, Ljava/math/BigDecimal;->add(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    move-result-object v5

    const-string v13, "add(...)"

    invoke-static {v5, v13}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_13

    :cond_20
    move-object v5, v7

    check-cast v5, LZc2;

    invoke-virtual {v5}, LZc2;->getAmountSpent()Ljava/math/BigDecimal;

    move-result-object v5

    :goto_13
    if-eqz v11, :cond_21

    check-cast v11, Ljava/util/Collection;

    invoke-static {v11}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v11

    goto :goto_14

    :cond_21
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    :goto_14
    check-cast v7, LZc2;

    invoke-virtual {v7}, LZc2;->getPurchases()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_15
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_22

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljv1;

    new-instance v15, Lkv1;

    move-object/from16 p1, v2

    invoke-virtual {v13}, Ljv1;->getSku()Ljava/lang/String;

    move-result-object v2

    move-object/from16 v18, v4

    invoke-virtual {v13}, Ljv1;->getIso()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v13}, Ljv1;->getAmount()Ljava/math/BigDecimal;

    move-result-object v13

    invoke-direct {v15, v2, v4, v13}, Lkv1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;)V

    invoke-interface {v11, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object/from16 v2, p1

    move-object/from16 v4, v18

    const/4 v15, 0x0

    goto :goto_15

    :cond_22
    move-object/from16 p1, v2

    move-object/from16 v18, v4

    new-instance v2, Lot1;

    invoke-direct {v2, v14, v10, v5, v11}, Lot1;-><init>(Ljava/lang/Long;Ljava/lang/Integer;Ljava/math/BigDecimal;Ljava/util/List;)V

    move-object v10, v2

    move/from16 v5, v24

    const/4 v13, 0x3

    const/4 v14, 0x2

    const/4 v15, 0x0

    move-object/from16 v2, p1

    goto/16 :goto_4

    :cond_23
    new-instance v0, Ljava/lang/Exception;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Unrecognized operation: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_24
    move/from16 v24, v5

    if-eqz v6, :cond_30

    if-eqz v4, :cond_30

    invoke-static {v0}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LSf1;

    iget-object v5, v1, Lpk2;->g:LQD0;

    iget-object v7, v1, Lpk2;->h:LQq0;

    invoke-static {v2, v4, v5, v7}, LW20;->a(LSf1;Ljava/lang/String;LQD0;LQq0;)LCz0;

    move-result-object v2

    :try_start_2
    iget-object v5, v1, Lpk2;->a:Lnp0;

    iget-object v7, v2, LCz0;->a:Ljava/lang/String;

    move-object v11, v7

    iget-object v7, v2, LCz0;->b:Ljava/lang/String;

    iget-object v2, v2, LCz0;->c:Ljava/lang/String;

    iput-object v1, v12, Lrk2;->f:Lpk2;

    iput-object v0, v12, Lrk2;->g:Ljava/util/List;

    iput-object v6, v12, Lrk2;->h:Ljava/lang/String;

    iput-object v4, v12, Lrk2;->i:Ljava/lang/String;
    :try_end_2
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_2 .. :try_end_2} :catch_6

    move/from16 v13, v24

    :try_start_3
    iput v13, v12, Lrk2;->l:I

    check-cast v5, LJk2;
    :try_end_3
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_3 .. :try_end_3} :catch_5

    move-object v15, v4

    move-object v4, v5

    move-object v5, v6

    move-object v6, v11

    move-object v11, v2

    :try_start_4
    invoke-virtual/range {v4 .. v12}, LJk2;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lst1;ZLot1;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object v2
    :try_end_4
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_4 .. :try_end_4} :catch_4

    if-ne v2, v3, :cond_25

    goto :goto_18

    :cond_25
    move-object v6, v1

    move-object v4, v5

    :goto_16
    :try_start_5
    check-cast v2, LuK1;

    if-eqz v2, :cond_27

    iget-object v5, v6, Lpk2;->f:Lcm0;

    sget-object v7, Ltp0;->USER:Ltp0;

    iput-object v6, v12, Lrk2;->f:Lpk2;

    move-object v8, v0

    check-cast v8, Ljava/util/List;

    iput-object v8, v12, Lrk2;->g:Ljava/util/List;

    iput-object v4, v12, Lrk2;->h:Ljava/lang/String;

    iput-object v15, v12, Lrk2;->i:Ljava/lang/String;

    const/4 v8, 0x2

    iput v8, v12, Lrk2;->l:I

    check-cast v5, LGD;

    invoke-virtual {v5, v15, v7, v2, v12}, LGD;->d(Ljava/lang/String;Ltp0;LuK1;LAF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v3, :cond_26

    goto :goto_18

    :cond_26
    move-object v3, v15

    goto :goto_19

    :goto_17
    move-object v3, v15

    goto/16 :goto_1c

    :catch_2
    move-exception v0

    goto :goto_17

    :cond_27
    iget-object v2, v6, Lpk2;->f:Lcm0;

    iput-object v6, v12, Lrk2;->f:Lpk2;

    move-object v5, v0

    check-cast v5, Ljava/util/List;

    iput-object v5, v12, Lrk2;->g:Ljava/util/List;

    iput-object v4, v12, Lrk2;->h:Ljava/lang/String;

    iput-object v15, v12, Lrk2;->i:Ljava/lang/String;

    const/4 v5, 0x3

    iput v5, v12, Lrk2;->l:I

    check-cast v2, LGD;

    invoke-virtual {v2}, LGD;->c()V

    sget-object v2, LTi2;->a:LTi2;
    :try_end_5
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_5 .. :try_end_5} :catch_2

    if-ne v2, v3, :cond_26

    :goto_18
    return-object v3

    :goto_19
    :try_start_6
    iget-object v2, v6, Lpk2;->b:LLq0;

    iget-object v5, v6, Lpk2;->c:Lqt1;

    invoke-virtual {v2}, LmV1;->a()LQ01;

    move-result-object v2

    check-cast v2, LKq0;

    invoke-virtual {v2}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_30

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_28
    :goto_1a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_30

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LSf1;

    instance-of v7, v2, LgS1;

    const/16 v8, 0x8

    if-eqz v7, :cond_29

    invoke-virtual {v5}, LmV1;->a()LQ01;

    move-result-object v7

    check-cast v7, Lpt1;

    invoke-virtual {v7}, Lpt1;->getTags()LYV0;

    move-result-object v7

    move-object v9, v2

    check-cast v9, LgS1;

    invoke-virtual {v9}, LgS1;->getKey()Ljava/lang/String;

    move-result-object v9

    check-cast v2, LgS1;

    invoke-virtual {v2}, LgS1;->getValue()Ljava/lang/String;

    move-result-object v2

    invoke-static {v7, v9, v2, v8}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    goto :goto_1a

    :catch_3
    move-exception v0

    goto :goto_1c

    :cond_29
    instance-of v7, v2, LWQ;

    if-eqz v7, :cond_2a

    invoke-virtual {v5}, LmV1;->a()LQ01;

    move-result-object v7

    check-cast v7, Lpt1;

    invoke-virtual {v7}, Lpt1;->getTags()LYV0;

    move-result-object v7

    check-cast v2, LWQ;

    invoke-virtual {v2}, LWQ;->getKey()Ljava/lang/String;

    move-result-object v2

    const-string v9, "HYDRATE"

    const/4 v10, 0x0

    invoke-static {v7, v2, v10, v9, v8}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    goto :goto_1a

    :cond_2a
    const/4 v10, 0x0

    instance-of v7, v2, LdS1;

    if-eqz v7, :cond_28

    invoke-virtual {v5}, LmV1;->a()LQ01;

    move-result-object v7

    move-object v9, v2

    check-cast v9, LdS1;

    invoke-virtual {v9}, LdS1;->getProperty()Ljava/lang/String;

    move-result-object v9

    check-cast v2, LdS1;

    invoke-virtual {v2}, LdS1;->getValue()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v7, v9, v2, v8}, LQ01;->F(LQ01;Ljava/lang/String;Ljava/lang/Object;I)V
    :try_end_6
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_6 .. :try_end_6} :catch_3

    goto :goto_1a

    :catch_4
    move-exception v0

    :goto_1b
    move-object v6, v1

    move-object v4, v5

    goto/16 :goto_17

    :catch_5
    move-exception v0

    move-object v15, v4

    move-object v5, v6

    goto :goto_1b

    :catch_6
    move-exception v0

    move-object v15, v4

    move-object v5, v6

    move/from16 v13, v24

    goto :goto_1b

    :goto_1c
    sget-object v2, Lt81;->a:Lt81;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v2, v0, Lcom/onesignal/common/exceptions/BackendException;->a:I

    invoke-static {v2}, Lt81;->a(I)Lt81$a;

    move-result-object v5

    sget-object v7, Lqk2;->a:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v5, v7, v5

    if-eq v5, v13, :cond_2f

    const/4 v8, 0x2

    if-eq v5, v8, :cond_2e

    const/4 v7, 0x3

    if-eq v5, v7, :cond_2b

    new-instance v8, LO20;

    sget-object v9, LP20;->FAIL_NORETRY:LP20;

    const/16 v13, 0xe

    const/4 v14, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    invoke-direct/range {v8 .. v14}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_1d

    :cond_2b
    const/16 v5, 0x194

    if-ne v2, v5, :cond_2c

    iget-object v2, v6, Lpk2;->e:LM81;

    invoke-virtual {v2, v3}, LM81;->b(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_2c

    new-instance v7, LO20;

    sget-object v8, LP20;->FAIL_RETRY:LP20;

    const/4 v12, 0x6

    const/4 v13, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    iget-object v11, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v7 .. v13}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v7

    :cond_2c
    iget-object v2, v6, Lpk2;->d:LQo0;

    check-cast v2, LyD1;

    invoke-virtual {v2, v4, v3}, LyD1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v8

    if-nez v8, :cond_2d

    new-instance v9, LO20;

    sget-object v10, LP20;->FAIL_NORETRY:LP20;

    const/16 v14, 0xe

    const/4 v15, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    invoke-direct/range {v9 .. v15}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v9

    :cond_2d
    new-instance v5, LO20;

    sget-object v6, LP20;->FAIL_RETRY:LP20;

    const/4 v10, 0x2

    const/4 v11, 0x0

    const/4 v7, 0x0

    iget-object v9, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v5 .. v11}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v5

    :cond_2e
    new-instance v6, LO20;

    sget-object v7, LP20;->FAIL_UNAUTHORIZED:LP20;

    const/4 v11, 0x6

    const/4 v12, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    iget-object v10, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v6 .. v12}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v8, v6

    goto :goto_1d

    :cond_2f
    new-instance v7, LO20;

    sget-object v8, LP20;->FAIL_RETRY:LP20;

    const/4 v12, 0x6

    const/4 v13, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    iget-object v11, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    invoke-direct/range {v7 .. v13}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v8, v7

    :goto_1d
    return-object v8

    :cond_30
    new-instance v9, LO20;

    sget-object v10, LP20;->SUCCESS:LP20;

    const/16 v14, 0xe

    const/4 v15, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    invoke-direct/range {v9 .. v15}, LO20;-><init>(LP20;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v9

    :sswitch_data_0
    .sparse-switch
        -0x7bc0b807 -> :sswitch_4
        -0x602d6ca8 -> :sswitch_3
        -0x4a56d4bf -> :sswitch_2
        0x39175796 -> :sswitch_1
        0x6c62657a -> :sswitch_0
    .end sparse-switch
.end method

.method public final b()Ljava/util/List;
    .locals 6

    const-string v4, "track-session-end"

    const-string v5, "track-purchase"

    const-string v0, "set-tag"

    const-string v1, "delete-tag"

    const-string v2, "set-property"

    const-string v3, "track-session-start"

    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
