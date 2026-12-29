.class public final synthetic LqP1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/util/ListenerSet$Event;
.implements LM82;
.implements Ls50;
.implements LPp2;
.implements LOe0;
.implements Lcom/facebook/react/bridge/queue/QueueThreadExceptionHandler;
.implements Lokhttp3/logging/HttpLoggingInterceptor$Logger;


# static fields
.field public static final b:LqP1;

.field public static final c:LqP1;

.field public static final d:LqP1;

.field public static final e:LqP1;

.field public static final f:LqP1;


# instance fields
.field public final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LqP1;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, LqP1;-><init>(I)V

    sput-object v0, LqP1;->b:LqP1;

    new-instance v0, LqP1;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, LqP1;-><init>(I)V

    sput-object v0, LqP1;->c:LqP1;

    new-instance v0, LqP1;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, LqP1;-><init>(I)V

    sput-object v0, LqP1;->d:LqP1;

    new-instance v0, LqP1;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, LqP1;-><init>(I)V

    sput-object v0, LqP1;->e:LqP1;

    new-instance v0, LqP1;

    const/16 v1, 0xe

    invoke-direct {v0, v1}, LqP1;-><init>(I)V

    sput-object v0, LqP1;->f:LqP1;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LqP1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lwd;)LMd2;
    .locals 2

    new-instance v0, LMd2;

    sget-object v1, Lud1;->a:Ltd1;

    invoke-direct {v0, p1, v1}, LMd2;-><init>(Lwd;Lvd1;)V

    return-object v0
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 36

    move-object/from16 v0, p0

    iget v1, v0, LqP1;->a:I

    packed-switch v1, :pswitch_data_0

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, Lcom/applovin/impl/m5;

    invoke-static {v1}, Lcom/applovin/impl/c3;->x(Lcom/applovin/impl/m5;)Ljava/lang/Double;

    move-result-object v1

    return-object v1

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, Lcom/applovin/impl/m5;

    invoke-static {v1}, Lcom/applovin/impl/c3;->w(Lcom/applovin/impl/m5;)Lorg/json/JSONObject;

    move-result-object v1

    return-object v1

    :pswitch_2
    move-object/from16 v1, p1

    check-cast v1, Lcom/applovin/impl/m5;

    invoke-static {v1}, Lcom/applovin/impl/c3;->u(Lcom/applovin/impl/m5;)Lorg/json/JSONObject;

    move-result-object v1

    return-object v1

    :pswitch_3
    move-object/from16 v1, p1

    check-cast v1, Lcom/applovin/impl/m5;

    invoke-static {v1}, Lcom/applovin/impl/c3;->v(Lcom/applovin/impl/m5;)Ljava/lang/String;

    move-result-object v1

    return-object v1

    :pswitch_4
    move-object/from16 v1, p1

    check-cast v1, Lcom/applovin/impl/m5;

    invoke-static {v1}, Lcom/applovin/impl/c3;->y(Lcom/applovin/impl/m5;)Lorg/json/JSONObject;

    move-result-object v1

    return-object v1

    :pswitch_5
    move-object/from16 v1, p1

    check-cast v1, Lcom/applovin/impl/m5;

    invoke-static {v1}, Lcom/applovin/impl/sdk/ad/b;->r(Lcom/applovin/impl/m5;)Ljava/util/Map;

    move-result-object v1

    return-object v1

    :pswitch_6
    move-object/from16 v1, p1

    check-cast v1, Lcom/applovin/impl/m5;

    invoke-static {v1}, Lcom/applovin/impl/sdk/ad/b;->C(Lcom/applovin/impl/m5;)Lcom/applovin/impl/h1;

    move-result-object v1

    return-object v1

    :pswitch_7
    move-object/from16 v1, p1

    check-cast v1, Lcom/applovin/impl/m5;

    invoke-static {v1}, Lcom/applovin/impl/sdk/ad/b;->p(Lcom/applovin/impl/m5;)Lcom/applovin/impl/adview/l;

    move-result-object v1

    return-object v1

    :pswitch_8
    move-object/from16 v1, p1

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_6

    check-cast v1, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v1, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lov2;

    iget-object v5, v4, Lov2;->q:Ljava/util/ArrayList;

    iget-object v8, v4, Lov2;->b:LVu2;

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    const/4 v7, 0x0

    if-nez v6, :cond_0

    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LsJ;

    :goto_1
    move-object v11, v5

    goto :goto_2

    :cond_0
    sget-object v5, LsJ;->c:LsJ;

    goto :goto_1

    :goto_2
    new-instance v6, LWu2;

    iget-object v5, v4, Lov2;->a:Ljava/lang/String;

    invoke-static {v5}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    move-result-object v5

    const-string v9, "fromString(id)"

    invoke-static {v5, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v9, Ljava/util/HashSet;

    iget-object v10, v4, Lov2;->p:Ljava/util/ArrayList;

    invoke-direct {v9, v10}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    iget-object v10, v4, Lov2;->c:LsJ;

    const-string v12, "progress"

    invoke-static {v11, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget v14, v4, Lov2;->h:I

    iget v12, v4, Lov2;->m:I

    iget-object v13, v4, Lov2;->g:LpE;

    move-object/from16 v30, v3

    iget-wide v2, v4, Lov2;->d:J

    move-object/from16 v31, v8

    iget-wide v7, v4, Lov2;->e:J

    const-wide/16 v16, 0x0

    cmp-long v16, v7, v16

    if-eqz v16, :cond_1

    new-instance v15, LUu2;

    move-object/from16 v32, v1

    iget-wide v0, v4, Lov2;->f:J

    invoke-direct {v15, v7, v8, v0, v1}, LUu2;-><init>(JJ)V

    move-object v0, v15

    goto :goto_3

    :cond_1
    move-object/from16 v32, v1

    const/4 v0, 0x0

    :goto_3
    sget-object v1, LVu2;->a:LVu2;

    move-object/from16 v15, v31

    if-ne v15, v1, :cond_4

    sget-object v18, Lpv2;->x:Ljava/lang/String;

    const/16 v18, 0x1

    if-ne v15, v1, :cond_2

    if-lez v14, :cond_2

    move-object v1, v13

    move/from16 v13, v18

    :goto_4
    move-object/from16 v31, v15

    goto :goto_5

    :cond_2
    move-object v1, v13

    const/4 v13, 0x0

    goto :goto_4

    :goto_5
    iget v15, v4, Lov2;->i:I

    move-object/from16 v33, v0

    move-object/from16 v19, v1

    iget-wide v0, v4, Lov2;->j:J

    move-wide/from16 v20, v0

    iget-wide v0, v4, Lov2;->k:J

    move-wide/from16 v22, v0

    iget v0, v4, Lov2;->l:I

    if-eqz v16, :cond_3

    move/from16 v17, v18

    :goto_6
    move/from16 v16, v0

    goto :goto_7

    :cond_3
    const/16 v17, 0x0

    goto :goto_6

    :goto_7
    iget-wide v0, v4, Lov2;->f:J

    move-wide/from16 v24, v0

    iget-wide v0, v4, Lov2;->n:J

    move-wide/from16 v28, v0

    move-wide/from16 v26, v7

    move-object/from16 v1, v19

    move-wide/from16 v18, v22

    move-wide/from16 v22, v2

    move-wide/from16 v34, v20

    move/from16 v20, v16

    move/from16 v21, v17

    move-wide/from16 v16, v34

    invoke-static/range {v13 .. v29}, Lmv2;->a(ZIIJJIZJJJJ)J

    move-result-wide v2

    move-wide/from16 v15, v22

    :goto_8
    move-wide/from16 v18, v2

    goto :goto_9

    :cond_4
    move-object/from16 v33, v0

    move-object v1, v13

    move-object/from16 v31, v15

    move-wide v15, v2

    const-wide v2, 0x7fffffffffffffffL

    goto :goto_8

    :goto_9
    iget v0, v4, Lov2;->o:I

    move/from16 v20, v0

    move-object v7, v5

    move v13, v12

    move v12, v14

    move-object/from16 v8, v31

    move-object/from16 v17, v33

    move-object v14, v1

    invoke-direct/range {v6 .. v20}, LWu2;-><init>(Ljava/util/UUID;LVu2;Ljava/util/HashSet;LsJ;LsJ;IILpE;JLUu2;JI)V

    move-object/from16 v0, v30

    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object v3, v0

    move-object/from16 v1, v32

    move-object/from16 v0, p0

    goto/16 :goto_0

    :cond_5
    move-object v0, v3

    move-object v2, v0

    goto :goto_a

    :cond_6
    const/4 v2, 0x0

    :goto_a
    return-object v2

    nop

    :pswitch_data_0
    .packed-switch 0x13
        :pswitch_8
        :pswitch_0
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public e()[Lo50;
    .locals 9

    iget v0, p0, LqP1;->a:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lcr2;

    invoke-direct {v0}, Lcr2;-><init>()V

    new-array v1, v1, [Lo50;

    aput-object v0, v1, v2

    return-object v1

    :pswitch_0
    new-instance v3, Laf2;

    new-instance v7, Landroidx/media3/common/util/TimestampAdjuster;

    const-wide/16 v4, 0x0

    invoke-direct {v7, v4, v5}, Landroidx/media3/common/util/TimestampAdjuster;-><init>(J)V

    new-instance v8, LpQ;

    sget-object v0, Lns0;->b:Ljs0;

    sget-object v0, LgG1;->e:LgG1;

    invoke-direct {v8, v2, v0}, LpQ;-><init>(ILjava/util/List;)V

    const/4 v4, 0x1

    const/4 v5, 0x1

    sget-object v6, LRP;->b:LRP;

    invoke-direct/range {v3 .. v8}, Laf2;-><init>(IILRP;Landroidx/media3/common/util/TimestampAdjuster;LpQ;)V

    new-array v0, v1, [Lo50;

    aput-object v3, v0, v2

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x10
        :pswitch_0
    .end packed-switch
.end method

.method public handleException(Ljava/lang/Exception;)V
    .locals 1

    new-instance v0, Ljava/lang/RuntimeException;

    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Landroidx/media3/common/Player$Listener;

    invoke-interface {p1}, Landroidx/media3/common/Player$Listener;->onRenderedFirstFrame()V

    return-void
.end method

.method public log(Ljava/lang/String;)V
    .locals 0

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void
.end method
