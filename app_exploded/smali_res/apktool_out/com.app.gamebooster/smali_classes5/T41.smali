.class public LT41;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZ0;
.implements Lcom/adjust/sdk/OnDeeplinkResolvedListener;
.implements LW01;
.implements Lyi;
.implements LYH1;
.implements LIJ;
.implements LPc1;
.implements LUE;
.implements LDU1;
.implements Lr3;
.implements LDs1;
.implements LAS;
.implements LLn2;
.implements LZG;


# static fields
.field public static final c:LT41;


# instance fields
.field public final synthetic a:I

.field public b:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LT41;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LT41;-><init>(IZ)V

    sput-object v0, LT41;->c:LT41;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    iput p1, p0, LT41;->a:I

    sparse-switch p1, :sswitch_data_0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LT41;->b:Ljava/lang/Object;

    return-void

    .line 5
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance p1, Landroid/graphics/Region;

    invoke-direct {p1}, Landroid/graphics/Region;-><init>()V

    iput-object p1, p0, LT41;->b:Ljava/lang/Object;

    return-void

    .line 7
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance p1, LO5;

    const/16 v0, 0x16

    invoke-direct {p1, v0}, LO5;-><init>(I)V

    iput-object p1, p0, LT41;->b:Ljava/lang/Object;

    return-void

    .line 9
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    new-instance p1, LR01;

    const-wide/16 v0, 0x1f4

    .line 11
    invoke-direct {p1, v0, v1}, LXU0;-><init>(J)V

    .line 12
    iput-object p1, p0, LT41;->b:Ljava/lang/Object;

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x14 -> :sswitch_2
        0x15 -> :sswitch_1
        0x1b -> :sswitch_0
    .end sparse-switch
.end method

.method public synthetic constructor <init>(IZ)V
    .locals 0

    .line 1
    iput p1, p0, LT41;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LTA1;)V
    .locals 2

    const/16 v0, 0x8

    iput v0, p0, LT41;->a:I

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    new-instance v0, LO5;

    const/16 v1, 0x9

    invoke-direct {v0, p1, v1}, LO5;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, LT41;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/view/ContentInfo;)V
    .locals 1

    const/16 v0, 0xa

    iput v0, p0, LT41;->a:I

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {p1}, LRE;->r(Ljava/lang/Object;)Landroid/view/ContentInfo;

    move-result-object p1

    iput-object p1, p0, LT41;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LT41;->a:I

    iput-object p1, p0, LT41;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final k(LT41;Ljava/lang/String;ZLAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p3, Ll81;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Ll81;

    iget v1, v0, Ll81;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Ll81;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Ll81;

    invoke-direct {v0, p0, p3}, Ll81;-><init>(LT41;LAF;)V

    :goto_0
    iget-object p3, v0, Ll81;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Ll81;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Ll81;->f:Ljava/lang/String;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p0, p0, LT41;->b:Ljava/lang/Object;

    check-cast p0, LO5;

    iput-object p1, v0, Ll81;->f:Ljava/lang/String;

    iput v3, v0, Ll81;->i:I

    invoke-virtual {p0, p1, p2, v0}, LO5;->s(Ljava/lang/String;ZLAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p3, Lel0;

    if-nez p3, :cond_4

    const/4 p0, 0x0

    return-object p0

    :cond_4
    new-instance p0, Lg81;

    iget-wide v0, p3, Lel0;->a:D

    iget-object p2, p3, Lel0;->b:Ljava/lang/String;

    invoke-direct {p0, v0, v1, p1, p2}, Lg81;-><init>(DLjava/lang/String;Ljava/lang/String;)V

    return-object p0
.end method

.method public static o(Ljava/util/List;IILjava/lang/String;Ljava/lang/String;)LSn1;
    .locals 26

    move-object/from16 v0, p0

    move/from16 v13, p1

    const-string v1, "latencies"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "host"

    move-object/from16 v15, p3

    invoke-static {v15, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LSn1;

    invoke-static {v0}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Double;

    const-wide/16 v3, 0x0

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v5

    goto :goto_0

    :cond_0
    move-wide v5, v3

    :goto_0
    const-wide/high16 v7, 0x4024000000000000L    # 10.0

    mul-double/2addr v5, v7

    invoke-static {v5, v6}, Ljava/lang/Math;->rint(D)D

    move-result-wide v5

    div-double/2addr v5, v7

    if-gtz v13, :cond_1

    move-wide v9, v3

    goto :goto_1

    :cond_1
    sub-int v9, v13, p2

    if-gez v9, :cond_2

    const/4 v9, 0x0

    :cond_2
    int-to-double v9, v9

    int-to-double v11, v13

    div-double/2addr v9, v11

    const-wide/high16 v11, 0x4059000000000000L    # 100.0

    mul-double/2addr v9, v11

    :goto_1
    mul-double/2addr v9, v7

    invoke-static {v9, v10}, Ljava/lang/Math;->rint(D)D

    move-result-wide v9

    div-double/2addr v9, v7

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v11

    const/4 v12, 0x2

    if-ge v11, v12, :cond_3

    move-wide v11, v3

    goto :goto_2

    :cond_3
    const/4 v11, 0x1

    invoke-static {v11, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v16

    invoke-static {v12, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v11

    sub-double v16, v16, v11

    invoke-static/range {v16 .. v17}, Ljava/lang/Math;->abs(D)D

    move-result-wide v11

    :goto_2
    mul-double/2addr v11, v7

    invoke-static {v11, v12}, Ljava/lang/Math;->rint(D)D

    move-result-wide v11

    div-double/2addr v11, v7

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v14

    const/4 v2, 0x3

    const/16 v17, 0x0

    if-ge v14, v2, :cond_4

    :goto_3
    move-object v4, v1

    move-wide/from16 v22, v7

    :goto_4
    const/4 v7, 0x0

    goto/16 :goto_7

    :cond_4
    move-object v2, v0

    check-cast v2, Ljava/lang/Iterable;

    move-object v14, v2

    check-cast v14, Ljava/util/List;

    invoke-static {v14}, Ltz;->J0(Ljava/util/List;)D

    move-result-wide v18

    cmpg-double v14, v18, v3

    if-gtz v14, :cond_5

    goto :goto_3

    :cond_5
    new-instance v14, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v2, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v14, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v20

    move-wide/from16 v22, v7

    sub-double v7, v20, v18

    move-object v4, v1

    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    invoke-static {v7, v8, v0, v1}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v14, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v0, p0

    move-object v1, v4

    move-wide/from16 v7, v22

    goto :goto_5

    :cond_6
    move-object v4, v1

    move-wide/from16 v22, v7

    invoke-static {v14}, Ltz;->J0(Ljava/util/List;)D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v0

    const-wide/high16 v7, 0x4008000000000000L    # 3.0

    mul-double/2addr v0, v7

    add-double v0, v0, v18

    instance-of v3, v2, Ljava/util/Collection;

    if-eqz v3, :cond_7

    move-object v3, v2

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_7

    goto :goto_4

    :cond_7
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const/16 v16, 0x0

    :cond_8
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_a

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v7

    cmpl-double v3, v7, v0

    if-lez v3, :cond_8

    add-int/lit8 v16, v16, 0x1

    if-ltz v16, :cond_9

    goto :goto_6

    :cond_9
    invoke-static {}, LUv2;->o0()V

    throw v17

    :cond_a
    move/from16 v7, v16

    :goto_7
    invoke-static/range {p0 .. p0}, Lsh0;->J(Ljava/util/List;)Z

    move-result v8

    move-object/from16 v0, p0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-nez v2, :cond_b

    move-object/from16 p0, v0

    move-object/from16 v0, v17

    goto :goto_9

    :cond_b
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v2

    :goto_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_c

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/Number;

    move-object/from16 p0, v0

    move-object/from16 v16, v1

    invoke-virtual {v14}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->min(DD)D

    move-result-wide v2

    move-object/from16 v0, p0

    move-object/from16 v1, v16

    goto :goto_8

    :cond_c
    move-object/from16 p0, v0

    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    :goto_9
    if-eqz v0, :cond_d

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    goto :goto_a

    :cond_d
    const-wide/16 v0, 0x0

    :goto_a
    mul-double v0, v0, v22

    invoke-static {v0, v1}, Ljava/lang/Math;->rint(D)D

    move-result-wide v0

    div-double v0, v0, v22

    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_e

    move-wide/from16 v18, v0

    goto :goto_c

    :cond_e
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v16

    move-wide/from16 v18, v0

    move-wide/from16 v0, v16

    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    move-object/from16 p0, v2

    invoke-virtual {v3}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v2

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(DD)D

    move-result-wide v0

    move-object/from16 v2, p0

    goto :goto_b

    :cond_f
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v17

    :goto_c
    if-eqz v17, :cond_10

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    goto :goto_d

    :cond_10
    const-wide/16 v0, 0x0

    :goto_d
    mul-double v0, v0, v22

    invoke-static {v0, v1}, Ljava/lang/Math;->rint(D)D

    move-result-wide v0

    div-double v0, v0, v22

    move-wide/from16 v24, v11

    move-wide v11, v0

    move-wide v1, v5

    move-wide/from16 v5, v24

    move/from16 v14, p2

    move-object/from16 v16, p4

    move-object v0, v4

    move-wide v3, v9

    move-wide/from16 v9, v18

    invoke-direct/range {v0 .. v16}, LSn1;-><init>(DDDIZDDIILjava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

.method public static u(LTn1;)Ljava/lang/String;
    .locals 3

    const-string v0, "data"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    iget-object v1, p0, LTn1;->a:LSn1;

    invoke-static {v1}, LT41;->v(LSn1;)Lorg/json/JSONObject;

    move-result-object v1

    const-string v2, "google"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget-object v1, p0, LTn1;->b:LSn1;

    invoke-static {v1}, LT41;->v(LSn1;)Lorg/json/JSONObject;

    move-result-object v1

    const-string v2, "cloudflare"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget-object p0, p0, LTn1;->c:LSn1;

    const-string v1, "gateway"

    if-eqz p0, :cond_0

    invoke-static {p0}, LT41;->v(LSn1;)Lorg/json/JSONObject;

    move-result-object p0

    invoke-virtual {v0, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_0

    :cond_0
    sget-object p0, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    invoke-virtual {v0, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "toString(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static v(LSn1;)Lorg/json/JSONObject;
    .locals 4

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const-string v1, "latency"

    iget-wide v2, p0, LSn1;->a:D

    invoke-virtual {v0, v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v1, "packetLoss"

    iget-wide v2, p0, LSn1;->b:D

    invoke-virtual {v0, v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v1, "jitter"

    iget-wide v2, p0, LSn1;->c:D

    invoke-virtual {v0, v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v1, "spikes"

    iget v2, p0, LSn1;->d:I

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "isLatestSpike"

    iget-boolean v2, p0, LSn1;->e:Z

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "minLatency"

    iget-wide v2, p0, LSn1;->f:D

    invoke-virtual {v0, v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v1, "maxLatency"

    iget-wide v2, p0, LSn1;->g:D

    invoke-virtual {v0, v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v1, "packetsSent"

    iget v2, p0, LSn1;->h:I

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "packetsReceived"

    iget v2, p0, LSn1;->i:I

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "host"

    iget-object v2, p0, LSn1;->j:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "protocol"

    iget-object p0, p0, LSn1;->k:Ljava/lang/String;

    invoke-virtual {v0, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-object v0
.end method


# virtual methods
.method public A(LnF1;)Ldx;
    .locals 4

    const-string v0, "javaClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LnF1;->c()LRc0;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v1, LiO0;->a:[LiO0;

    :cond_0
    iget-object v1, p1, LnF1;->a:Ljava/lang/Class;

    invoke-virtual {v1}, Ljava/lang/Class;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    new-instance v3, LnF1;

    invoke-direct {v3, v1}, LnF1;-><init>(Ljava/lang/Class;)V

    goto :goto_0

    :cond_1
    move-object v3, v2

    :goto_0
    if-eqz v3, :cond_4

    invoke-virtual {p0, v3}, LT41;->A(LnF1;)Ldx;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-interface {v0}, Ldx;->M()LaZ0;

    move-result-object v0

    goto :goto_1

    :cond_2
    move-object v0, v2

    :goto_1
    if-eqz v0, :cond_3

    invoke-virtual {p1}, LnF1;->e()Lo41;

    move-result-object p1

    sget-object v1, LT81;->h:LT81;

    invoke-interface {v0, p1, v1}, LGH1;->e(Lo41;LfU0;)Lzx;

    move-result-object p1

    goto :goto_2

    :cond_3
    move-object p1, v2

    :goto_2
    instance-of v0, p1, Ldx;

    if-eqz v0, :cond_6

    check-cast p1, Ldx;

    return-object p1

    :cond_4
    if-nez v0, :cond_5

    goto :goto_3

    :cond_5
    iget-object v1, p0, LT41;->b:Ljava/lang/Object;

    check-cast v1, LbL0;

    invoke-virtual {v0}, LRc0;->b()LRc0;

    move-result-object v0

    invoke-virtual {v1, v0}, LbL0;->c(LRc0;)LaL0;

    move-result-object v0

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LaL0;

    if-eqz v0, :cond_6

    iget-object v0, v0, LaL0;->k:LmD0;

    iget-object v0, v0, LmD0;->d:LgL0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, LnF1;->e()Lo41;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, LgL0;->v(Lo41;LnF1;)Ldx;

    move-result-object p1

    return-object p1

    :cond_6
    :goto_3
    return-object v2
.end method

.method public B()V
    .locals 3

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    if-nez v0, :cond_0

    goto :goto_2

    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->isInEditMode()Z

    move-result v1

    if-nez v1, :cond_2

    invoke-virtual {v0}, Landroid/view/View;->onCheckIsTextEditor()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->findFocus()Landroid/view/View;

    move-result-object v1

    goto :goto_1

    :cond_2
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    move-object v1, v0

    :goto_1
    if-nez v1, :cond_3

    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    const v1, 0x1020002

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    :cond_3
    if-eqz v1, :cond_4

    invoke-virtual {v1}, Landroid/view/View;->hasWindowFocus()Z

    move-result v0

    if-eqz v0, :cond_4

    new-instance v0, LvX1;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LvX1;-><init>(Landroid/view/View;I)V

    invoke-virtual {v1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    :cond_4
    :goto_2
    return-void
.end method

.method public G(LTs;)LV01;
    .locals 2

    new-instance p1, Lzi;

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/res/AssetManager;

    const/4 v1, 0x0

    invoke-direct {p1, v1, v0, p0}, Lzi;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    return-object p1
.end method

.method public a(Ljava/lang/Object;)V
    .locals 1

    check-cast p1, Landroid/graphics/Bitmap;

    :try_start_0
    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Lso;

    invoke-virtual {v0, p1}, Lso;->a(Landroid/graphics/Bitmap;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    return-void

    :catchall_0
    move-exception v0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    throw v0
.end method

.method public b()V
    .locals 0

    return-void
.end method

.method public c(LpZ0;Z)V
    .locals 2

    instance-of v0, p1, LT12;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LT12;

    iget-object v0, v0, LT12;->z:LpZ0;

    invoke-virtual {v0}, LpZ0;->k()LpZ0;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LpZ0;->c(Z)V

    :cond_0
    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, LK3;

    iget-object v0, v0, LK3;->e:LHZ0;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1, p2}, LHZ0;->c(LpZ0;Z)V

    :cond_1
    return-void
.end method

.method public d()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Ljava/nio/ByteBuffer;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    return-object v0
.end method

.method public e()V
    .locals 2

    const-string v0, "DIAGNOSTIC_PROFILE_IS_COMPRESSED"

    const-string v1, "ProfileInstaller"

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public f(ILjava/lang/Object;)V
    .locals 3

    packed-switch p1, :pswitch_data_0

    :pswitch_0
    const-string v0, ""

    goto :goto_0

    :pswitch_1
    const-string v0, "RESULT_DELETE_SKIP_FILE_SUCCESS"

    goto :goto_0

    :pswitch_2
    const-string v0, "RESULT_INSTALL_SKIP_FILE_SUCCESS"

    goto :goto_0

    :pswitch_3
    const-string v0, "RESULT_PARSE_EXCEPTION"

    goto :goto_0

    :pswitch_4
    const-string v0, "RESULT_IO_EXCEPTION"

    goto :goto_0

    :pswitch_5
    const-string v0, "RESULT_BASELINE_PROFILE_NOT_FOUND"

    goto :goto_0

    :pswitch_6
    const-string v0, "RESULT_DESIRED_FORMAT_UNSUPPORTED"

    goto :goto_0

    :pswitch_7
    const-string v0, "RESULT_NOT_WRITABLE"

    goto :goto_0

    :pswitch_8
    const-string v0, "RESULT_UNSUPPORTED_ART_VERSION"

    goto :goto_0

    :pswitch_9
    const-string v0, "RESULT_ALREADY_INSTALLED"

    goto :goto_0

    :pswitch_a
    const-string v0, "RESULT_INSTALL_SUCCESS"

    :goto_0
    const/4 v1, 0x6

    const-string v2, "ProfileInstaller"

    if-eq p1, v1, :cond_0

    const/4 v1, 0x7

    if-eq p1, v1, :cond_0

    const/16 v1, 0x8

    if-eq p1, v1, :cond_0

    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    :cond_0
    check-cast p2, Ljava/lang/Throwable;

    invoke-static {v2, v0, p2}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_1
    iget-object p2, p0, LT41;->b:Ljava/lang/Object;

    check-cast p2, Landroidx/profileinstaller/ProfileInstallReceiver;

    invoke-virtual {p2, p1}, Landroid/content/BroadcastReceiver;->setResultCode(I)V

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public g()Landroid/view/ContentInfo;
    .locals 1

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/ContentInfo;

    return-object v0
.end method

.method public getSource()I
    .locals 1

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/ContentInfo;

    invoke-static {v0}, LRE;->C(Landroid/view/ContentInfo;)I

    move-result v0

    return v0
.end method

.method public h()Landroid/content/ClipData;
    .locals 1

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/ContentInfo;

    invoke-static {v0}, LRE;->d(Landroid/view/ContentInfo;)Landroid/content/ClipData;

    move-result-object v0

    return-object v0
.end method

.method public i(Landroid/content/res/AssetManager;Ljava/lang/String;)LyJ;
    .locals 2

    new-instance v0, LV60;

    const/4 v1, 0x1

    invoke-direct {v0, p1, p2, v1}, LV60;-><init>(Landroid/content/res/AssetManager;Ljava/lang/String;I)V

    return-object v0
.end method

.method public j()I
    .locals 1

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/ContentInfo;

    invoke-static {v0}, LRE;->b(Landroid/view/ContentInfo;)I

    move-result v0

    return v0
.end method

.method public l(IILp50;)V
    .locals 24

    move/from16 v0, p1

    move/from16 v1, p2

    move-object/from16 v2, p0

    move-object/from16 v3, p3

    iget-object v4, v2, LT41;->b:Ljava/lang/Object;

    move-object v5, v4

    check-cast v5, LZW0;

    iget-object v4, v5, LZW0;->b:LSl2;

    iget-object v6, v5, LZW0;->c:Landroid/util/SparseArray;

    iget-object v7, v5, LZW0;->k:Landroidx/media3/common/util/ParsableByteArray;

    iget-object v8, v5, LZW0;->i:Landroidx/media3/common/util/ParsableByteArray;

    const/16 v9, 0xa1

    const/16 v10, 0xa3

    const/4 v11, 0x0

    const/4 v12, 0x2

    const/4 v13, 0x4

    const/4 v14, 0x1

    const/4 v15, 0x0

    if-eq v0, v9, :cond_b

    if-eq v0, v10, :cond_b

    const/16 v4, 0xa5

    if-eq v0, v4, :cond_8

    const/16 v4, 0x41ed

    if-eq v0, v4, :cond_5

    const/16 v4, 0x4255

    if-eq v0, v4, :cond_4

    const/16 v4, 0x47e2

    if-eq v0, v4, :cond_3

    const/16 v4, 0x53ab

    if-eq v0, v4, :cond_2

    const/16 v4, 0x63a2

    if-eq v0, v4, :cond_1

    const/16 v4, 0x7672

    if-ne v0, v4, :cond_0

    invoke-virtual {v5, v0}, LZW0;->f(I)V

    iget-object v0, v5, LZW0;->w:LYW0;

    new-array v4, v1, [B

    iput-object v4, v0, LYW0;->w:[B

    invoke-interface {v3, v4, v15, v1}, Lp50;->readFully([BII)V

    return-void

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Unexpected id: "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v11}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_1
    invoke-virtual {v5, v0}, LZW0;->f(I)V

    iget-object v0, v5, LZW0;->w:LYW0;

    new-array v4, v1, [B

    iput-object v4, v0, LYW0;->k:[B

    invoke-interface {v3, v4, v15, v1}, Lp50;->readFully([BII)V

    return-void

    :cond_2
    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v0

    invoke-static {v0, v15}, Ljava/util/Arrays;->fill([BB)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v0

    rsub-int/lit8 v4, v1, 0x4

    invoke-interface {v3, v0, v4, v1}, Lp50;->readFully([BII)V

    invoke-virtual {v7, v15}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v0

    long-to-int v0, v0

    iput v0, v5, LZW0;->y:I

    return-void

    :cond_3
    new-array v4, v1, [B

    invoke-interface {v3, v4, v15, v1}, Lp50;->readFully([BII)V

    invoke-virtual {v5, v0}, LZW0;->f(I)V

    iget-object v0, v5, LZW0;->w:LYW0;

    new-instance v1, LXc2;

    invoke-direct {v1, v14, v4, v15, v15}, LXc2;-><init>(I[BII)V

    iput-object v1, v0, LYW0;->j:LXc2;

    return-void

    :cond_4
    invoke-virtual {v5, v0}, LZW0;->f(I)V

    iget-object v0, v5, LZW0;->w:LYW0;

    new-array v4, v1, [B

    iput-object v4, v0, LYW0;->i:[B

    invoke-interface {v3, v4, v15, v1}, Lp50;->readFully([BII)V

    return-void

    :cond_5
    invoke-virtual {v5, v0}, LZW0;->f(I)V

    iget-object v0, v5, LZW0;->w:LYW0;

    iget v4, v0, LYW0;->g:I

    const v5, 0x64767643

    if-eq v4, v5, :cond_7

    const v5, 0x64766343

    if-ne v4, v5, :cond_6

    goto :goto_0

    :cond_6
    invoke-interface {v3, v1}, Lp50;->i(I)V

    return-void

    :cond_7
    :goto_0
    new-array v4, v1, [B

    iput-object v4, v0, LYW0;->O:[B

    invoke-interface {v3, v4, v15, v1}, Lp50;->readFully([BII)V

    return-void

    :cond_8
    iget v0, v5, LZW0;->I:I

    if-eq v0, v12, :cond_9

    goto/16 :goto_12

    :cond_9
    iget v0, v5, LZW0;->O:I

    invoke-virtual {v6, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LYW0;

    iget v4, v5, LZW0;->R:I

    iget-object v5, v5, LZW0;->p:Landroidx/media3/common/util/ParsableByteArray;

    if-ne v4, v13, :cond_a

    const-string v4, "V_VP9"

    iget-object v0, v0, LYW0;->b:Ljava/lang/String;

    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-virtual {v5, v1}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v5}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v0

    invoke-interface {v3, v0, v15, v1}, Lp50;->readFully([BII)V

    return-void

    :cond_a
    invoke-interface {v3, v1}, Lp50;->i(I)V

    return-void

    :cond_b
    iget v7, v5, LZW0;->I:I

    const/16 v9, 0x8

    if-nez v7, :cond_c

    invoke-virtual {v4, v3, v15, v14, v9}, LSl2;->h(Lp50;ZZI)J

    move-result-wide v10

    long-to-int v10, v10

    iput v10, v5, LZW0;->O:I

    iget v4, v4, LSl2;->b:I

    iput v4, v5, LZW0;->P:I

    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v10, v5, LZW0;->K:J

    iput v14, v5, LZW0;->I:I

    invoke-virtual {v8, v15}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    :cond_c
    iget v4, v5, LZW0;->O:I

    invoke-virtual {v6, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, LYW0;

    if-nez v6, :cond_d

    iget v0, v5, LZW0;->P:I

    sub-int v0, v1, v0

    invoke-interface {v3, v0}, Lp50;->i(I)V

    iput v15, v5, LZW0;->I:I

    return-void

    :cond_d
    iget-object v4, v6, LYW0;->Y:LYc2;

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget v4, v5, LZW0;->I:I

    if-ne v4, v14, :cond_22

    const/4 v4, 0x3

    invoke-virtual {v5, v3, v4}, LZW0;->j(Lp50;I)V

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v10

    aget-byte v10, v10, v12

    and-int/lit8 v10, v10, 0x6

    shr-int/2addr v10, v14

    const/16 v11, 0xff

    if-nez v10, :cond_10

    iput v14, v5, LZW0;->M:I

    iget-object v10, v5, LZW0;->N:[I

    if-nez v10, :cond_e

    new-array v10, v14, [I

    goto :goto_1

    :cond_e
    array-length v13, v10

    if-lt v13, v14, :cond_f

    goto :goto_1

    :cond_f
    array-length v10, v10

    mul-int/2addr v10, v12

    invoke-static {v10, v14}, Ljava/lang/Math;->max(II)I

    move-result v10

    new-array v10, v10, [I

    :goto_1
    iput-object v10, v5, LZW0;->N:[I

    iget v13, v5, LZW0;->P:I

    sub-int/2addr v1, v13

    sub-int/2addr v1, v4

    aput v1, v10, v15

    :goto_2
    move/from16 v17, v14

    move/from16 v19, v15

    goto/16 :goto_b

    :cond_10
    invoke-virtual {v5, v3, v13}, LZW0;->j(Lp50;I)V

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v17

    aget-byte v7, v17, v4

    and-int/2addr v7, v11

    add-int/2addr v7, v14

    iput v7, v5, LZW0;->M:I

    move/from16 v17, v13

    iget-object v13, v5, LZW0;->N:[I

    if-nez v13, :cond_11

    new-array v13, v7, [I

    goto :goto_3

    :cond_11
    array-length v9, v13

    if-lt v9, v7, :cond_12

    goto :goto_3

    :cond_12
    array-length v9, v13

    mul-int/2addr v9, v12

    invoke-static {v9, v7}, Ljava/lang/Math;->max(II)I

    move-result v7

    new-array v13, v7, [I

    :goto_3
    iput-object v13, v5, LZW0;->N:[I

    if-ne v10, v12, :cond_13

    iget v4, v5, LZW0;->P:I

    sub-int/2addr v1, v4

    add-int/lit8 v1, v1, -0x4

    iget v4, v5, LZW0;->M:I

    div-int/2addr v1, v4

    invoke-static {v13, v15, v4, v1}, Ljava/util/Arrays;->fill([IIII)V

    goto :goto_2

    :cond_13
    if-ne v10, v14, :cond_16

    move v4, v15

    move v7, v4

    move/from16 v13, v17

    :goto_4
    iget v9, v5, LZW0;->M:I

    sub-int/2addr v9, v14

    if-ge v4, v9, :cond_15

    iget-object v9, v5, LZW0;->N:[I

    aput v15, v9, v4

    :goto_5
    add-int/lit8 v9, v13, 0x1

    invoke-virtual {v5, v3, v9}, LZW0;->j(Lp50;I)V

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v10

    aget-byte v10, v10, v13

    and-int/2addr v10, v11

    iget-object v13, v5, LZW0;->N:[I

    aget v16, v13, v4

    add-int v16, v16, v10

    aput v16, v13, v4

    if-eq v10, v11, :cond_14

    add-int v7, v7, v16

    add-int/lit8 v4, v4, 0x1

    move v13, v9

    goto :goto_4

    :cond_14
    move v13, v9

    goto :goto_5

    :cond_15
    iget-object v4, v5, LZW0;->N:[I

    iget v10, v5, LZW0;->P:I

    sub-int/2addr v1, v10

    sub-int/2addr v1, v13

    sub-int/2addr v1, v7

    aput v1, v4, v9

    goto :goto_2

    :cond_16
    if-ne v10, v4, :cond_21

    move v4, v15

    move v7, v4

    move/from16 v13, v17

    :goto_6
    iget v9, v5, LZW0;->M:I

    sub-int/2addr v9, v14

    if-ge v4, v9, :cond_1e

    iget-object v9, v5, LZW0;->N:[I

    aput v15, v9, v4

    add-int/lit8 v9, v13, 0x1

    invoke-virtual {v5, v3, v9}, LZW0;->j(Lp50;I)V

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v10

    aget-byte v10, v10, v13

    if-eqz v10, :cond_1d

    move/from16 v17, v14

    move v10, v15

    :goto_7
    const/16 v14, 0x8

    if-ge v10, v14, :cond_19

    rsub-int/lit8 v14, v10, 0x7

    shl-int v14, v17, v14

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v19

    aget-byte v19, v19, v13

    and-int v19, v19, v14

    if-eqz v19, :cond_18

    move/from16 v19, v15

    add-int v15, v9, v10

    invoke-virtual {v5, v3, v15}, LZW0;->j(Lp50;I)V

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v20

    aget-byte v13, v20, v13

    and-int/2addr v13, v11

    not-int v14, v14

    and-int/2addr v13, v14

    int-to-long v13, v13

    :goto_8
    if-ge v9, v15, :cond_17

    const/16 v18, 0x8

    shl-long v13, v13, v18

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v20

    add-int/lit8 v21, v9, 0x1

    aget-byte v9, v20, v9

    and-int/2addr v9, v11

    move-wide/from16 v22, v13

    int-to-long v12, v9

    or-long v13, v22, v12

    move/from16 v9, v21

    const/4 v12, 0x2

    goto :goto_8

    :cond_17
    if-lez v4, :cond_1a

    mul-int/lit8 v10, v10, 0x7

    add-int/lit8 v10, v10, 0x6

    const-wide/16 v21, 0x1

    shl-long v9, v21, v10

    sub-long v9, v9, v21

    sub-long/2addr v13, v9

    goto :goto_9

    :cond_18
    move/from16 v19, v15

    add-int/lit8 v10, v10, 0x1

    const/4 v12, 0x2

    goto :goto_7

    :cond_19
    move/from16 v19, v15

    const-wide/16 v13, 0x0

    move v15, v9

    :cond_1a
    :goto_9
    const-wide/32 v9, -0x80000000

    cmp-long v9, v13, v9

    if-ltz v9, :cond_1c

    const-wide/32 v9, 0x7fffffff

    cmp-long v9, v13, v9

    if-gtz v9, :cond_1c

    long-to-int v9, v13

    iget-object v10, v5, LZW0;->N:[I

    if-nez v4, :cond_1b

    goto :goto_a

    :cond_1b
    add-int/lit8 v12, v4, -0x1

    aget v12, v10, v12

    add-int/2addr v9, v12

    :goto_a
    aput v9, v10, v4

    add-int/2addr v7, v9

    add-int/lit8 v4, v4, 0x1

    move v13, v15

    move/from16 v14, v17

    move/from16 v15, v19

    const/4 v12, 0x2

    goto/16 :goto_6

    :cond_1c
    const-string v0, "EBML lacing sample size out of range."

    const/4 v1, 0x0

    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_1d
    const/4 v1, 0x0

    const-string v0, "No valid varint length mask found"

    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_1e
    move/from16 v17, v14

    move/from16 v19, v15

    iget-object v4, v5, LZW0;->N:[I

    iget v10, v5, LZW0;->P:I

    sub-int/2addr v1, v10

    sub-int/2addr v1, v13

    sub-int/2addr v1, v7

    aput v1, v4, v9

    :goto_b
    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v1

    aget-byte v1, v1, v19

    const/16 v18, 0x8

    shl-int/lit8 v1, v1, 0x8

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v4

    aget-byte v4, v4, v17

    and-int/2addr v4, v11

    or-int/2addr v1, v4

    iget-wide v9, v5, LZW0;->D:J

    int-to-long v11, v1

    invoke-virtual {v5, v11, v12}, LZW0;->m(J)J

    move-result-wide v11

    add-long/2addr v11, v9

    iput-wide v11, v5, LZW0;->J:J

    iget v1, v6, LYW0;->d:I

    const/4 v4, 0x2

    if-eq v1, v4, :cond_20

    const/16 v7, 0xa3

    if-ne v0, v7, :cond_1f

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v1

    aget-byte v1, v1, v4

    const/16 v8, 0x80

    and-int/2addr v1, v8

    if-ne v1, v8, :cond_1f

    goto :goto_c

    :cond_1f
    move/from16 v1, v19

    goto :goto_d

    :cond_20
    :goto_c
    move/from16 v1, v17

    :goto_d
    iput v1, v5, LZW0;->Q:I

    iput v4, v5, LZW0;->I:I

    move/from16 v1, v19

    iput v1, v5, LZW0;->L:I

    :goto_e
    const/16 v7, 0xa3

    goto :goto_f

    :cond_21
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unexpected lacing value: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_22
    move/from16 v17, v14

    goto :goto_e

    :goto_f
    if-ne v0, v7, :cond_24

    :goto_10
    iget v0, v5, LZW0;->L:I

    iget v1, v5, LZW0;->M:I

    if-ge v0, v1, :cond_23

    iget-object v1, v5, LZW0;->N:[I

    aget v0, v1, v0

    const/4 v1, 0x0

    invoke-virtual {v5, v3, v6, v0, v1}, LZW0;->n(Lp50;LYW0;IZ)I

    move-result v10

    iget-wide v0, v5, LZW0;->J:J

    iget v4, v5, LZW0;->L:I

    iget v7, v6, LYW0;->e:I

    mul-int/2addr v4, v7

    div-int/lit16 v4, v4, 0x3e8

    int-to-long v7, v4

    add-long/2addr v7, v0

    iget v9, v5, LZW0;->Q:I

    const/4 v11, 0x0

    invoke-virtual/range {v5 .. v11}, LZW0;->g(LYW0;JIII)V

    iget v0, v5, LZW0;->L:I

    add-int/lit8 v0, v0, 0x1

    iput v0, v5, LZW0;->L:I

    goto :goto_10

    :cond_23
    const/4 v1, 0x0

    iput v1, v5, LZW0;->I:I

    return-void

    :cond_24
    :goto_11
    iget v0, v5, LZW0;->L:I

    iget v1, v5, LZW0;->M:I

    if-ge v0, v1, :cond_25

    iget-object v1, v5, LZW0;->N:[I

    aget v4, v1, v0

    move/from16 v7, v17

    invoke-virtual {v5, v3, v6, v4, v7}, LZW0;->n(Lp50;LYW0;IZ)I

    move-result v4

    aput v4, v1, v0

    iget v0, v5, LZW0;->L:I

    add-int/2addr v0, v7

    iput v0, v5, LZW0;->L:I

    goto :goto_11

    :cond_25
    :goto_12
    return-void
.end method

.method public lock()V
    .locals 1

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    return-void
.end method

.method public m(Landroidx/datastore/core/CorruptionException;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public n(Landroid/view/View;)Z
    .locals 3

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, LkX;

    invoke-static {p1}, LkX;->k(Landroid/view/View;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0, p1}, LkX;->f(Landroid/view/View;)I

    move-result v1

    const/4 v2, 0x2

    if-eq v1, v2, :cond_0

    invoke-virtual {v0, p1}, LkX;->b(Landroid/view/View;)V

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public onDeeplinkResolved(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/Callback;

    if-eqz v0, :cond_0

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 1

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, LnA1;

    iget-object v0, v0, LnA1;->q:Lcom/facebook/react/bridge/ReactInstanceManagerInspectorTarget;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactInstanceManagerInspectorTarget;->sendDebuggerResumeCommand()V

    :cond_0
    return-void
.end method

.method public p(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 1

    const-string v0, "message"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LxS0;->e:LxS0;

    invoke-virtual {p0, v0, p1, p2}, LT41;->t(LxS0;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public q()Landroid/content/SharedPreferences;
    .locals 3

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/SharedPreferences;

    if-nez v0, :cond_0

    sget-object v0, La61;->h:Landroid/content/Context;

    const-string v1, "io.invertase.firebase"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    iput-object v0, p0, LT41;->b:Ljava/lang/Object;

    :cond_0
    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/SharedPreferences;

    return-object v0
.end method

.method public r()V
    .locals 3

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "input_method"

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/inputmethod/InputMethodManager;

    invoke-virtual {v0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v0

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    :cond_0
    return-void
.end method

.method public s(IJ)V
    .locals 9

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, LZW0;

    const/16 v1, 0x5031

    const/4 v2, 0x0

    const-string v3, " not supported"

    if-eq p1, v1, :cond_13

    const/16 v1, 0x5032

    const-wide/16 v4, 0x1

    if-eq p1, v1, :cond_11

    const/4 v1, 0x0

    const/4 v6, 0x3

    const/4 v7, 0x2

    const/4 v8, 0x1

    sparse-switch p1, :sswitch_data_0

    const/4 v1, -0x1

    packed-switch p1, :pswitch_data_0

    goto/16 :goto_0

    :pswitch_0
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    long-to-int p2, p2

    iput p2, p1, LYW0;->D:I

    return-void

    :pswitch_1
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    long-to-int p2, p2

    iput p2, p1, LYW0;->C:I

    return-void

    :pswitch_2
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    iput-boolean v8, p1, LYW0;->y:Z

    long-to-int p1, p2

    invoke-static {p1}, Landroidx/media3/common/ColorInfo;->isoColorPrimariesToColorSpace(I)I

    move-result p1

    if-eq p1, v1, :cond_14

    iget-object p2, v0, LZW0;->w:LYW0;

    iput p1, p2, LYW0;->z:I

    return-void

    :pswitch_3
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    long-to-int p1, p2

    invoke-static {p1}, Landroidx/media3/common/ColorInfo;->isoTransferCharacteristicsToColorTransfer(I)I

    move-result p1

    if-eq p1, v1, :cond_14

    iget-object p2, v0, LZW0;->w:LYW0;

    iput p1, p2, LYW0;->A:I

    return-void

    :pswitch_4
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    long-to-int p1, p2

    if-eq p1, v8, :cond_1

    if-eq p1, v7, :cond_0

    goto/16 :goto_0

    :cond_0
    iget-object p1, v0, LZW0;->w:LYW0;

    iput v8, p1, LYW0;->B:I

    return-void

    :cond_1
    iget-object p1, v0, LZW0;->w:LYW0;

    iput v7, p1, LYW0;->B:I

    return-void

    :sswitch_0
    iput-wide p2, v0, LZW0;->t:J

    return-void

    :sswitch_1
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    long-to-int p2, p2

    iput p2, p1, LYW0;->e:I

    return-void

    :sswitch_2
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    long-to-int p1, p2

    if-eqz p1, :cond_5

    if-eq p1, v8, :cond_4

    if-eq p1, v7, :cond_3

    if-eq p1, v6, :cond_2

    goto/16 :goto_0

    :cond_2
    iget-object p1, v0, LZW0;->w:LYW0;

    iput v6, p1, LYW0;->s:I

    return-void

    :cond_3
    iget-object p1, v0, LZW0;->w:LYW0;

    iput v7, p1, LYW0;->s:I

    return-void

    :cond_4
    iget-object p1, v0, LZW0;->w:LYW0;

    iput v8, p1, LYW0;->s:I

    return-void

    :cond_5
    iget-object p1, v0, LZW0;->w:LYW0;

    iput v1, p1, LYW0;->s:I

    return-void

    :sswitch_3
    iput-wide p2, v0, LZW0;->T:J

    return-void

    :sswitch_4
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    long-to-int p2, p2

    iput p2, p1, LYW0;->Q:I

    return-void

    :sswitch_5
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    iput-wide p2, p1, LYW0;->T:J

    return-void

    :sswitch_6
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    iput-wide p2, p1, LYW0;->S:J

    return-void

    :sswitch_7
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    long-to-int p2, p2

    iput p2, p1, LYW0;->f:I

    return-void

    :sswitch_8
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    iput-boolean v8, p1, LYW0;->y:Z

    long-to-int p2, p2

    iput p2, p1, LYW0;->o:I

    return-void

    :sswitch_9
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    cmp-long p2, p2, v4

    if-nez p2, :cond_6

    move v1, v8

    :cond_6
    iput-boolean v1, p1, LYW0;->V:Z

    return-void

    :sswitch_a
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    long-to-int p2, p2

    iput p2, p1, LYW0;->q:I

    return-void

    :sswitch_b
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    long-to-int p2, p2

    iput p2, p1, LYW0;->r:I

    return-void

    :sswitch_c
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    long-to-int p2, p2

    iput p2, p1, LYW0;->p:I

    return-void

    :sswitch_d
    long-to-int p2, p2

    invoke-virtual {v0, p1}, LZW0;->f(I)V

    if-eqz p2, :cond_a

    if-eq p2, v8, :cond_9

    if-eq p2, v6, :cond_8

    const/16 p1, 0xf

    if-eq p2, p1, :cond_7

    goto/16 :goto_0

    :cond_7
    iget-object p1, v0, LZW0;->w:LYW0;

    iput v6, p1, LYW0;->x:I

    return-void

    :cond_8
    iget-object p1, v0, LZW0;->w:LYW0;

    iput v8, p1, LYW0;->x:I

    return-void

    :cond_9
    iget-object p1, v0, LZW0;->w:LYW0;

    iput v7, p1, LYW0;->x:I

    return-void

    :cond_a
    iget-object p1, v0, LZW0;->w:LYW0;

    iput v1, p1, LYW0;->x:I

    return-void

    :sswitch_e
    iget-wide v1, v0, LZW0;->s:J

    add-long/2addr p2, v1

    iput-wide p2, v0, LZW0;->z:J

    return-void

    :sswitch_f
    cmp-long p1, p2, v4

    if-nez p1, :cond_b

    goto/16 :goto_0

    :cond_b
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "AESSettingsCipherMode "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object p1

    throw p1

    :sswitch_10
    const-wide/16 v0, 0x5

    cmp-long p1, p2, v0

    if-nez p1, :cond_c

    goto/16 :goto_0

    :cond_c
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "ContentEncAlgo "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object p1

    throw p1

    :sswitch_11
    cmp-long p1, p2, v4

    if-nez p1, :cond_d

    goto/16 :goto_0

    :cond_d
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "EBMLReadVersion "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object p1

    throw p1

    :sswitch_12
    cmp-long p1, p2, v4

    if-ltz p1, :cond_e

    const-wide/16 v0, 0x2

    cmp-long p1, p2, v0

    if-gtz p1, :cond_e

    goto/16 :goto_0

    :cond_e
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "DocTypeReadVersion "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object p1

    throw p1

    :sswitch_13
    const-wide/16 v0, 0x3

    cmp-long p1, p2, v0

    if-nez p1, :cond_f

    goto/16 :goto_0

    :cond_f
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "ContentCompAlgo "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object p1

    throw p1

    :sswitch_14
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    long-to-int p2, p2

    iput p2, p1, LYW0;->g:I

    return-void

    :sswitch_15
    iput-boolean v8, v0, LZW0;->S:Z

    return-void

    :sswitch_16
    iget-boolean v1, v0, LZW0;->G:Z

    if-nez v1, :cond_14

    invoke-virtual {v0, p1}, LZW0;->d(I)V

    iget-object p1, v0, LZW0;->F:Landroidx/media3/common/util/LongArray;

    invoke-virtual {p1, p2, p3}, Landroidx/media3/common/util/LongArray;->add(J)V

    iput-boolean v8, v0, LZW0;->G:Z

    return-void

    :sswitch_17
    long-to-int p1, p2

    iput p1, v0, LZW0;->R:I

    return-void

    :sswitch_18
    invoke-virtual {v0, p2, p3}, LZW0;->m(J)J

    move-result-wide p1

    iput-wide p1, v0, LZW0;->D:J

    return-void

    :sswitch_19
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    long-to-int p2, p2

    iput p2, p1, LYW0;->c:I

    return-void

    :sswitch_1a
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    long-to-int p2, p2

    iput p2, p1, LYW0;->n:I

    return-void

    :sswitch_1b
    invoke-virtual {v0, p1}, LZW0;->d(I)V

    iget-object p1, v0, LZW0;->E:Landroidx/media3/common/util/LongArray;

    invoke-virtual {v0, p2, p3}, LZW0;->m(J)J

    move-result-wide p2

    invoke-virtual {p1, p2, p3}, Landroidx/media3/common/util/LongArray;->add(J)V

    return-void

    :sswitch_1c
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    long-to-int p2, p2

    iput p2, p1, LYW0;->m:I

    return-void

    :sswitch_1d
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    long-to-int p2, p2

    iput p2, p1, LYW0;->P:I

    return-void

    :sswitch_1e
    invoke-virtual {v0, p2, p3}, LZW0;->m(J)J

    move-result-wide p1

    iput-wide p1, v0, LZW0;->K:J

    return-void

    :sswitch_1f
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    cmp-long p2, p2, v4

    if-nez p2, :cond_10

    move v1, v8

    :cond_10
    iput-boolean v1, p1, LYW0;->W:Z

    return-void

    :sswitch_20
    invoke-virtual {v0, p1}, LZW0;->f(I)V

    iget-object p1, v0, LZW0;->w:LYW0;

    long-to-int p2, p2

    iput p2, p1, LYW0;->d:I

    return-void

    :cond_11
    cmp-long p1, p2, v4

    if-nez p1, :cond_12

    goto :goto_0

    :cond_12
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "ContentEncodingScope "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object p1

    throw p1

    :cond_13
    const-wide/16 v0, 0x0

    cmp-long p1, p2, v0

    if-nez p1, :cond_15

    :cond_14
    :goto_0
    return-void

    :cond_15
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "ContentEncodingOrder "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object p1

    throw p1

    :sswitch_data_0
    .sparse-switch
        0x83 -> :sswitch_20
        0x88 -> :sswitch_1f
        0x9b -> :sswitch_1e
        0x9f -> :sswitch_1d
        0xb0 -> :sswitch_1c
        0xb3 -> :sswitch_1b
        0xba -> :sswitch_1a
        0xd7 -> :sswitch_19
        0xe7 -> :sswitch_18
        0xee -> :sswitch_17
        0xf1 -> :sswitch_16
        0xfb -> :sswitch_15
        0x41e7 -> :sswitch_14
        0x4254 -> :sswitch_13
        0x4285 -> :sswitch_12
        0x42f7 -> :sswitch_11
        0x47e1 -> :sswitch_10
        0x47e8 -> :sswitch_f
        0x53ac -> :sswitch_e
        0x53b8 -> :sswitch_d
        0x54b0 -> :sswitch_c
        0x54b2 -> :sswitch_b
        0x54ba -> :sswitch_a
        0x55aa -> :sswitch_9
        0x55b2 -> :sswitch_8
        0x55ee -> :sswitch_7
        0x56aa -> :sswitch_6
        0x56bb -> :sswitch_5
        0x6264 -> :sswitch_4
        0x75a2 -> :sswitch_3
        0x7671 -> :sswitch_2
        0x23e383 -> :sswitch_1
        0x2ad7b1 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x55b9
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public t(LxS0;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 2

    sget-object v0, LxS0;->b:Lbz2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lbz2;->F(LxS0;)I

    move-result v0

    const/4 v1, 0x4

    if-lt v0, v1, :cond_0

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LcS0;

    invoke-virtual {v1, p1, p2, p3}, LcS0;->a(LxS0;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    iget v0, p0, LT41;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ContentInfoCompat{"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LT41;->b:Ljava/lang/Object;

    check-cast v1, Landroid/view/ContentInfo;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_0
    .end packed-switch
.end method

.method public unlock()V
    .locals 1

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    return-void
.end method

.method public w()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Class;

    :try_start_0
    sget-object v1, LQj2;->a:LQj2;

    invoke-virtual {v1, v0}, LQj2;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v1

    new-instance v2, Ljava/lang/RuntimeException;

    const-string v3, "Unable to create instance of "

    const-string v4, ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem."

    invoke-static {v3, v4, v0}, LMm1;->r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2
.end method

.method public x(LpZ0;)Z
    .locals 3

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, LK3;

    iget-object v1, v0, LK3;->c:LpZ0;

    const/4 v2, 0x0

    if-ne p1, v1, :cond_0

    return v2

    :cond_0
    move-object v1, p1

    check-cast v1, LT12;

    iget-object v1, v1, LT12;->A:LvZ0;

    iget v1, v1, LvZ0;->a:I

    iput v1, v0, LK3;->y:I

    iget-object v0, v0, LK3;->e:LHZ0;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, LHZ0;->x(LpZ0;)Z

    move-result p1

    return p1

    :cond_1
    return v2
.end method

.method public y(Landroid/view/View;IZ)V
    .locals 1

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/autofill/AutofillManager;

    invoke-virtual {v0, p1, p2, p3}, Landroid/view/autofill/AutofillManager;->notifyViewVisibilityChanged(Landroid/view/View;IZ)V

    return-void
.end method

.method public z(Ljava/lang/Object;Z)V
    .locals 1

    check-cast p1, LOs;

    iget-object v0, p0, LT41;->b:Ljava/lang/Object;

    check-cast v0, LTs;

    monitor-enter v0

    if-eqz p2, :cond_0

    :try_start_0
    iget-object p2, v0, LTs;->e:Ljava/lang/Object;

    check-cast p2, Ljava/util/LinkedHashSet;

    invoke-virtual {p2, p1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    iget-object p2, v0, LTs;->e:Ljava/lang/Object;

    check-cast p2, Ljava/util/LinkedHashSet;

    invoke-virtual {p2, p1}, Ljava/util/AbstractCollection;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
