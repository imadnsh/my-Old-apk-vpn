.class public final Lzk2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ld01;

.field public final c:LH20;

.field public final d:LbB0;

.field public final e:Ljava/util/concurrent/Executor;

.field public final f:Lu42;

.field public final g:LBy;

.field public final h:LBy;

.field public final i:LOx;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ld01;LH20;LbB0;Ljava/util/concurrent/Executor;Lu42;LBy;LBy;LOx;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lzk2;->a:Landroid/content/Context;

    iput-object p2, p0, Lzk2;->b:Ld01;

    iput-object p3, p0, Lzk2;->c:LH20;

    iput-object p4, p0, Lzk2;->d:LbB0;

    iput-object p5, p0, Lzk2;->e:Ljava/util/concurrent/Executor;

    iput-object p6, p0, Lzk2;->f:Lu42;

    iput-object p7, p0, Lzk2;->g:LBy;

    iput-object p8, p0, Lzk2;->h:LBy;

    iput-object p9, p0, Lzk2;->i:LOx;

    return-void
.end method


# virtual methods
.method public final a(LXk;I)V
    .locals 45

    move-object/from16 v1, p0

    move-object/from16 v3, p1

    iget-object v2, v3, LXk;->b:[B

    iget-object v0, v1, Lzk2;->b:Ld01;

    iget-object v4, v3, LXk;->a:Ljava/lang/String;

    invoke-virtual {v0, v4}, Ld01;->a(Ljava/lang/String;)Lue2;

    move-result-object v4

    const-wide/16 v5, 0x0

    move-wide v7, v5

    move-object v6, v4

    move-wide v4, v7

    :goto_0
    new-instance v0, Lxk2;

    const/4 v9, 0x0

    invoke-direct {v0, v1, v3, v9}, Lxk2;-><init>(Lzk2;LXk;I)V

    iget-object v10, v1, Lzk2;->f:Lu42;

    check-cast v10, LAK1;

    invoke-virtual {v10, v0}, LAK1;->p(Lt42;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_20

    new-instance v0, Lxk2;

    const/4 v11, 0x1

    invoke-direct {v0, v1, v3, v11}, Lxk2;-><init>(Lzk2;LXk;I)V

    invoke-virtual {v10, v0}, LAK1;->p(Lt42;)Ljava/lang/Object;

    move-result-object v0

    move-object v12, v0

    check-cast v12, Ljava/lang/Iterable;

    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x3

    const-wide/16 v14, -0x1

    if-nez v6, :cond_1

    const-string v8, "Uploader"

    const-string v9, "Unknown backend for %s, deleting event batch for it..."

    invoke-static {v3, v8, v9}, Ls81;->w(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v8, LHk;

    invoke-direct {v8, v0, v14, v15}, LHk;-><init>(IJ)V

    move-object/from16 v31, v2

    move-wide/from16 v32, v4

    :goto_1
    const/4 v1, 0x2

    goto/16 :goto_11

    :cond_1
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_2
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_2

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v13, v17

    check-cast v13, LTk;

    iget-object v13, v13, LTk;->c:LMk;

    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_2
    const-string v13, "proto"

    if-eqz v2, :cond_3

    iget-object v7, v1, Lzk2;->i:LOx;

    invoke-static {v7}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v11, LWX0;

    const/16 v0, 0x1a

    invoke-direct {v11, v7, v0}, LWX0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v10, v11}, LAK1;->p(Lt42;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LWx;

    new-instance v7, LXx2;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    new-instance v11, Ljava/util/HashMap;

    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    iput-object v11, v7, LXx2;->f:Ljava/lang/Object;

    iget-object v11, v1, Lzk2;->g:LBy;

    invoke-interface {v11}, LBy;->b()J

    move-result-wide v18

    invoke-static/range {v18 .. v19}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v11

    iput-object v11, v7, LXx2;->d:Ljava/lang/Object;

    iget-object v11, v1, Lzk2;->h:LBy;

    invoke-interface {v11}, LBy;->b()J

    move-result-wide v18

    invoke-static/range {v18 .. v19}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v11

    iput-object v11, v7, LXx2;->e:Ljava/lang/Object;

    const-string v11, "GDT_CLIENT_METRICS"

    iput-object v11, v7, LXx2;->a:Ljava/lang/Object;

    new-instance v11, LH00;

    new-instance v14, LL00;

    invoke-direct {v14, v13}, LL00;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, LTu1;->a:Lcom/google/firebase/encoders/proto/ProtobufEncoder;

    invoke-virtual {v15, v0}, Lcom/google/firebase/encoders/proto/ProtobufEncoder;->encode(Ljava/lang/Object;)[B

    move-result-object v0

    invoke-direct {v11, v14, v0}, LH00;-><init>(LL00;[B)V

    iput-object v11, v7, LXx2;->c:Ljava/lang/Object;

    invoke-virtual {v7}, LXx2;->C()LMk;

    move-result-object v0

    move-object v7, v6

    check-cast v7, LRu;

    invoke-virtual {v7, v0}, LRu;->a(LMk;)LMk;

    move-result-object v0

    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    move-object v0, v6

    check-cast v0, LRu;

    new-instance v7, Ljava/util/HashMap;

    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_3
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_5

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LMk;

    iget-object v14, v11, LMk;->a:Ljava/lang/String;

    invoke-virtual {v7, v14}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_4

    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v15, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v7, v14, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_4
    invoke-virtual {v7, v14}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/util/List;

    invoke-interface {v14, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_5
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v7}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    const-string v14, "CctTransportBackend"

    if-eqz v11, :cond_10

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/Map$Entry;

    invoke-interface {v11}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v21

    move-object/from16 v15, v21

    check-cast v15, Ljava/util/List;

    invoke-interface {v15, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LMk;

    sget-object v21, LKv1;->a:LKv1;

    iget-object v9, v0, LRu;->f:LBy;

    invoke-interface {v9}, LBy;->b()J

    move-result-wide v23

    iget-object v9, v0, LRu;->e:LBy;

    invoke-interface {v9}, LBy;->b()J

    move-result-wide v25

    const-string v9, "sdk-version"

    invoke-virtual {v15, v9}, LMk;->b(Ljava/lang/String;)I

    move-result v9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v28

    const-string v9, "model"

    invoke-virtual {v15, v9}, LMk;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v29

    const-string v9, "hardware"

    invoke-virtual {v15, v9}, LMk;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v30

    const-string v9, "device"

    invoke-virtual {v15, v9}, LMk;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v31

    const-string v9, "product"

    invoke-virtual {v15, v9}, LMk;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v32

    const-string v9, "os-uild"

    invoke-virtual {v15, v9}, LMk;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v33

    const-string v9, "manufacturer"

    invoke-virtual {v15, v9}, LMk;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v34

    const-string v9, "fingerprint"

    invoke-virtual {v15, v9}, LMk;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v35

    const-string v9, "country"

    invoke-virtual {v15, v9}, LMk;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v37

    const-string v9, "locale"

    invoke-virtual {v15, v9}, LMk;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v36

    const-string v9, "mcc_mnc"

    invoke-virtual {v15, v9}, LMk;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v38

    const-string v9, "application_build"

    invoke-virtual {v15, v9}, LMk;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v39

    new-instance v27, LGk;

    invoke-direct/range {v27 .. v39}, LGk;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v9, v27

    new-instance v15, LJk;

    invoke-direct {v15, v9}, LJk;-><init>(LGk;)V

    :try_start_0
    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-static {v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    move-object/from16 v28, v9

    const/16 v29, 0x0

    goto :goto_5

    :catch_0
    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    move-object/from16 v29, v9

    const/16 v28, 0x0

    :goto_5
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v11}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/List;

    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_6
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v20

    if-eqz v20, :cond_f

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v20

    move-object/from16 v1, v20

    check-cast v1, LMk;

    move-object/from16 v31, v2

    iget-object v2, v1, LMk;->c:LH00;

    iget-object v3, v2, LH00;->a:LL00;

    iget-object v2, v2, LH00;->b:[B

    move-wide/from16 v32, v4

    new-instance v4, LL00;

    invoke-direct {v4, v13}, LL00;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v4}, LL00;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    new-instance v3, LOk;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iput-object v2, v3, LOk;->e:Ljava/lang/Object;

    goto :goto_7

    :cond_6
    new-instance v4, LL00;

    const-string v5, "json"

    invoke-direct {v4, v5}, LL00;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v4}, LL00;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_e

    new-instance v3, Ljava/lang/String;

    const-string v4, "UTF-8"

    invoke-static {v4}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object v4

    invoke-direct {v3, v2, v4}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    new-instance v2, LOk;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v3, v2, LOk;->f:Ljava/lang/Object;

    move-object v3, v2

    :goto_7
    iget-wide v4, v1, LMk;->d:J

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    iput-object v2, v3, LOk;->a:Ljava/lang/Object;

    iget-wide v4, v1, LMk;->e:J

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    iput-object v2, v3, LOk;->b:Ljava/lang/Object;

    const-string v2, "tz-offset"

    iget-object v4, v1, LMk;->f:Ljava/util/Map;

    invoke-interface {v4, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_7

    const-wide/16 v4, 0x0

    goto :goto_8

    :cond_7
    invoke-static {v2}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    :goto_8
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    iput-object v2, v3, LOk;->c:Ljava/lang/Object;

    const-string v2, "net-type"

    invoke-virtual {v1, v2}, LMk;->b(Ljava/lang/String;)I

    move-result v2

    sget-object v4, LO71;->a:Landroid/util/SparseArray;

    invoke-virtual {v4, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LO71;

    const-string v4, "mobile-subtype"

    invoke-virtual {v1, v4}, LMk;->b(Ljava/lang/String;)I

    move-result v4

    sget-object v5, LN71;->a:Landroid/util/SparseArray;

    invoke-virtual {v5, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LN71;

    new-instance v5, LSk;

    invoke-direct {v5, v2, v4}, LSk;-><init>(LO71;LN71;)V

    iput-object v5, v3, LOk;->g:Ljava/lang/Object;

    iget-object v1, v1, LMk;->b:Ljava/lang/Integer;

    if-eqz v1, :cond_8

    iput-object v1, v3, LOk;->d:Ljava/lang/Object;

    :cond_8
    iget-object v1, v3, LOk;->a:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Long;

    if-nez v1, :cond_9

    const-string v1, " eventTimeMs"

    goto :goto_9

    :cond_9
    const-string v1, ""

    :goto_9
    iget-object v2, v3, LOk;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Long;

    if-nez v2, :cond_a

    const-string v2, " eventUptimeMs"

    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_a
    iget-object v2, v3, LOk;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Long;

    if-nez v2, :cond_b

    const-string v2, " timezoneOffsetSeconds"

    invoke-static {v1, v2}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_b
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_d

    new-instance v34, LPk;

    iget-object v1, v3, LOk;->a:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v35

    iget-object v1, v3, LOk;->d:Ljava/lang/Object;

    move-object/from16 v37, v1

    check-cast v37, Ljava/lang/Integer;

    iget-object v1, v3, LOk;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v38

    iget-object v1, v3, LOk;->e:Ljava/lang/Object;

    move-object/from16 v40, v1

    check-cast v40, [B

    iget-object v1, v3, LOk;->f:Ljava/lang/Object;

    move-object/from16 v41, v1

    check-cast v41, Ljava/lang/String;

    iget-object v1, v3, LOk;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v42

    iget-object v1, v3, LOk;->g:Ljava/lang/Object;

    move-object/from16 v44, v1

    check-cast v44, LSk;

    invoke-direct/range {v34 .. v44}, LPk;-><init>(JLjava/lang/Integer;J[BLjava/lang/String;JLP71;)V

    move-object/from16 v1, v34

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_c
    :goto_a
    move-object/from16 v1, p0

    move-object/from16 v3, p1

    move-object/from16 v2, v31

    move-wide/from16 v4, v32

    goto/16 :goto_6

    :cond_d
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "Missing required properties:"

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_e
    const-string v1, "TRuntime."

    invoke-virtual {v1, v14}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x5

    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v4

    if-eqz v4, :cond_c

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Received event of unsupported encoding "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ". Skipping..."

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_a

    :cond_f
    move-object/from16 v31, v2

    move-wide/from16 v32, v4

    new-instance v22, LQk;

    move-object/from16 v30, v9

    move-object/from16 v27, v15

    invoke-direct/range {v22 .. v30}, LQk;-><init>(JJLJk;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/ArrayList;)V

    move-object/from16 v1, v22

    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v1, p0

    move-object/from16 v3, p1

    const/4 v9, 0x0

    goto/16 :goto_4

    :cond_10
    move-object/from16 v31, v2

    move-wide/from16 v32, v4

    const/4 v2, 0x5

    new-instance v1, LIk;

    invoke-direct {v1, v8}, LIk;-><init>(Ljava/util/ArrayList;)V

    iget-object v3, v0, LRu;->d:Ljava/net/URL;

    if-eqz v31, :cond_12

    :try_start_1
    invoke-static/range {v31 .. v31}, Lys;->a([B)Lys;

    move-result-object v4

    iget-object v5, v4, Lys;->b:Ljava/lang/String;

    if-eqz v5, :cond_11

    goto :goto_b

    :cond_11
    const/4 v5, 0x0

    :goto_b
    iget-object v4, v4, Lys;->a:Ljava/lang/String;

    if-eqz v4, :cond_13

    invoke-static {v4}, LRu;->b(Ljava/lang/String;)Ljava/net/URL;

    move-result-object v3
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_d

    :catch_1
    new-instance v0, LHk;

    const/4 v1, 0x3

    const-wide/16 v2, -0x1

    invoke-direct {v0, v1, v2, v3}, LHk;-><init>(IJ)V

    :goto_c
    move-object v8, v0

    goto/16 :goto_1

    :cond_12
    const/4 v5, 0x0

    :cond_13
    :goto_d
    :try_start_2
    new-instance v4, LHS;

    invoke-direct {v4, v3, v1, v5}, LHS;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lm;

    const/4 v3, 0x6

    invoke-direct {v1, v0, v3}, Lm;-><init>(Ljava/lang/Object;I)V

    move v15, v2

    :cond_14
    invoke-virtual {v1, v4}, Lm;->e(LHS;)LQu;

    move-result-object v0

    iget-object v2, v0, LQu;->c:Ljava/lang/Object;

    check-cast v2, Ljava/net/URL;

    if-eqz v2, :cond_15

    const-string v3, "Following redirect to: %s"

    invoke-static {v2, v14, v3}, Ls81;->w(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v3, LHS;

    iget-object v5, v4, LHS;->b:Ljava/lang/Object;

    check-cast v5, LIk;

    iget-object v4, v4, LHS;->c:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    invoke-direct {v3, v2, v5, v4}, LHS;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v4, v3

    goto :goto_e

    :cond_15
    const/4 v4, 0x0

    :goto_e
    if-eqz v4, :cond_16

    add-int/lit8 v15, v15, -0x1

    const/4 v2, 0x1

    if-ge v15, v2, :cond_14

    :cond_16
    iget v1, v0, LQu;->b:I

    const/16 v2, 0xc8

    if-ne v1, v2, :cond_17

    iget-wide v0, v0, LQu;->a:J

    new-instance v2, LHk;

    const/4 v3, 0x1

    invoke-direct {v2, v3, v0, v1}, LHk;-><init>(IJ)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    move-object v8, v2

    goto/16 :goto_1

    :catch_2
    move-exception v0

    goto :goto_10

    :cond_17
    const/16 v0, 0x1f4

    if-ge v1, v0, :cond_18

    const/16 v0, 0x194

    if-ne v1, v0, :cond_19

    :cond_18
    const-wide/16 v2, -0x1

    goto :goto_f

    :cond_19
    const/16 v0, 0x190

    if-ne v1, v0, :cond_1a

    :try_start_3
    new-instance v0, LHk;
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3

    const/4 v1, 0x4

    const-wide/16 v2, -0x1

    :try_start_4
    invoke-direct {v0, v1, v2, v3}, LHk;-><init>(IJ)V

    goto :goto_c

    :catch_3
    move-exception v0

    const-wide/16 v2, -0x1

    goto :goto_10

    :cond_1a
    const-wide/16 v2, -0x1

    new-instance v0, LHk;

    const/4 v1, 0x3

    invoke-direct {v0, v1, v2, v3}, LHk;-><init>(IJ)V

    goto :goto_c

    :goto_f
    new-instance v0, LHk;

    const/4 v1, 0x2

    invoke-direct {v0, v1, v2, v3}, LHk;-><init>(IJ)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2

    goto :goto_c

    :goto_10
    const-string v1, "Could not make request to the backend"

    invoke-static {v14, v1, v0}, Ls81;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    new-instance v0, LHk;

    const/4 v1, 0x2

    const-wide/16 v2, -0x1

    invoke-direct {v0, v1, v2, v3}, LHk;-><init>(IJ)V

    move-object v8, v0

    :goto_11
    iget v0, v8, LHk;->a:I

    if-ne v0, v1, :cond_1b

    new-instance v0, Lyk2;

    move-object/from16 v1, p0

    move-object/from16 v3, p1

    move-object v2, v12

    move-wide/from16 v4, v32

    invoke-direct/range {v0 .. v5}, Lyk2;-><init>(Lzk2;Ljava/lang/Iterable;LXk;J)V

    invoke-virtual {v10, v0}, LAK1;->p(Lt42;)Ljava/lang/Object;

    const/4 v2, 0x1

    add-int/lit8 v0, p2, 0x1

    iget-object v4, v1, Lzk2;->d:LbB0;

    invoke-virtual {v4, v3, v0, v2}, LbB0;->a(LXk;IZ)V

    return-void

    :cond_1b
    move-object/from16 v1, p0

    move-object/from16 v3, p1

    move-object v7, v12

    move-wide/from16 v4, v32

    const/4 v2, 0x1

    new-instance v9, Lzg;

    const/16 v11, 0x17

    invoke-direct {v9, v11, v1, v7}, Lzg;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v10, v9}, LAK1;->p(Lt42;)Ljava/lang/Object;

    if-ne v0, v2, :cond_1c

    iget-wide v7, v8, LHk;->b:J

    invoke-static {v4, v5, v7, v8}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v4

    if-eqz v31, :cond_1f

    new-instance v0, LWX0;

    const/16 v2, 0x1c

    invoke-direct {v0, v1, v2}, LWX0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v10, v0}, LAK1;->p(Lt42;)Ljava/lang/Object;

    goto :goto_13

    :cond_1c
    const/4 v2, 0x4

    if-ne v0, v2, :cond_1f

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_12
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1e

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LTk;

    iget-object v7, v7, LTk;->c:LMk;

    iget-object v7, v7, LMk;->a:Ljava/lang/String;

    invoke-virtual {v0, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_1d

    const/16 v17, 0x1

    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v0, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_12

    :cond_1d
    const/16 v17, 0x1

    invoke-virtual {v0, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    add-int/lit8 v8, v8, 0x1

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v0, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_12

    :cond_1e
    new-instance v2, Lzg;

    const/16 v7, 0x18

    invoke-direct {v2, v7, v1, v0}, Lzg;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v10, v2}, LAK1;->p(Lt42;)Ljava/lang/Object;

    :cond_1f
    :goto_13
    move-object/from16 v2, v31

    const-wide/16 v7, 0x0

    goto/16 :goto_0

    :cond_20
    new-instance v0, LjD;

    invoke-direct {v0, v1, v4, v5, v3}, LjD;-><init>(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v10, v0}, LAK1;->p(Lt42;)Ljava/lang/Object;

    return-void
.end method
