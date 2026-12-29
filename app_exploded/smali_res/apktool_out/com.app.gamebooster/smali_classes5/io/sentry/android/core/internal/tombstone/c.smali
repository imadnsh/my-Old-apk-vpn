.class public final Lio/sentry/android/core/internal/tombstone/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public final a:Ljava/io/InputStream;

.field public final b:Ljava/util/List;

.field public final c:Ljava/util/List;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/util/HashMap;


# direct methods
.method public constructor <init>(Ljava/io/InputStream;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/internal/tombstone/c;->e:Ljava/util/HashMap;

    iput-object p1, p0, Lio/sentry/android/core/internal/tombstone/c;->a:Ljava/io/InputStream;

    iput-object p2, p0, Lio/sentry/android/core/internal/tombstone/c;->b:Ljava/util/List;

    iput-object p3, p0, Lio/sentry/android/core/internal/tombstone/c;->c:Ljava/util/List;

    iput-object p4, p0, Lio/sentry/android/core/internal/tombstone/c;->d:Ljava/lang/String;

    const-string p1, "SIGILL"

    const-string p2, "IllegalInstruction"

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "SIGTRAP"

    const-string p2, "Trap"

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "SIGABRT"

    const-string p2, "Abort"

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "SIGBUS"

    const-string p2, "BusError"

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "SIGFPE"

    const-string p2, "FloatingPointException"

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "SIGSEGV"

    const-string p2, "Segfault"

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final c()Lio/sentry/k2;
    .locals 36

    move-object/from16 v0, p0

    iget-object v1, v0, Lio/sentry/android/core/internal/tombstone/c;->a:Ljava/io/InputStream;

    if-eqz v1, :cond_42

    new-instance v2, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v2}, Ljava/io/ByteArrayOutputStream;-><init>()V

    const/16 v3, 0x2000

    new-array v3, v3, [B

    :goto_0
    invoke-virtual {v1, v3}, Ljava/io/InputStream;->read([B)I

    move-result v4

    const/4 v5, -0x1

    const/4 v6, 0x0

    if-eq v4, v5, :cond_0

    invoke-virtual {v2, v3, v6, v4}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    goto :goto_0

    :cond_0
    new-instance v1, LSl2;

    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v2

    invoke-direct {v1, v2}, LSl2;-><init>([B)V

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    new-instance v7, Ljava/util/HashMap;

    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    const-string v12, ""

    move v11, v6

    move v13, v11

    move v14, v13

    move-object/from16 v16, v12

    const/4 v15, 0x0

    :goto_1
    invoke-virtual {v1}, LSl2;->g()I

    move-result v18

    const-wide/16 v19, 0x0

    if-eqz v18, :cond_25

    ushr-int/lit8 v6, v18, 0x3

    move-object/from16 v21, v12

    and-int/lit8 v12, v18, 0x7

    move/from16 v18, v14

    const/16 v22, 0x6

    packed-switch v6, :pswitch_data_0

    :pswitch_0
    invoke-virtual {v1, v12}, LSl2;->j(I)V

    move-object/from16 v25, v1

    goto/16 :goto_7

    :pswitch_1
    const/4 v14, 0x2

    invoke-static {v6, v14, v12}, LSl2;->b(III)V

    invoke-virtual {v1}, LSl2;->e()LSl2;

    move-result-object v6

    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    :goto_2
    invoke-virtual {v6}, LSl2;->g()I

    move-result v14

    if-eqz v14, :cond_7

    move-object/from16 v25, v1

    ushr-int/lit8 v1, v14, 0x3

    and-int/lit8 v14, v14, 0x7

    const/4 v0, 0x1

    if-eq v1, v0, :cond_6

    const/4 v0, 0x2

    if-eq v1, v0, :cond_1

    invoke-virtual {v6, v14}, LSl2;->j(I)V

    move-object/from16 v19, v6

    goto :goto_5

    :cond_1
    invoke-static {v1, v0, v14}, LSl2;->b(III)V

    invoke-virtual {v6}, LSl2;->e()LSl2;

    move-result-object v1

    :goto_3
    invoke-virtual {v1}, LSl2;->g()I

    move-result v14

    if-eqz v14, :cond_5

    ushr-int/lit8 v0, v14, 0x3

    and-int/lit8 v14, v14, 0x7

    move-object/from16 v19, v6

    const/4 v6, 0x1

    if-eq v0, v6, :cond_4

    const/4 v6, 0x2

    if-eq v0, v6, :cond_3

    const/4 v6, 0x3

    if-eq v0, v6, :cond_2

    invoke-virtual {v1, v14}, LSl2;->j(I)V

    goto :goto_4

    :cond_2
    const/4 v6, 0x0

    invoke-static {v0, v6, v14}, LSl2;->b(III)V

    invoke-virtual {v1}, LSl2;->i()J

    goto :goto_4

    :cond_3
    const/4 v6, 0x0

    invoke-static {v0, v6, v14}, LSl2;->b(III)V

    invoke-virtual {v1}, LSl2;->i()J

    goto :goto_4

    :cond_4
    const/4 v6, 0x2

    invoke-static {v0, v6, v14}, LSl2;->b(III)V

    invoke-virtual {v1}, LSl2;->e()LSl2;

    move-result-object v0

    invoke-static {v0}, Lpe0;->p(LSl2;)LIl;

    :goto_4
    move-object/from16 v6, v19

    const/4 v0, 0x2

    goto :goto_3

    :cond_5
    move-object/from16 v19, v6

    new-instance v0, LTh1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v12, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_5
    const/4 v0, 0x0

    goto :goto_6

    :cond_6
    move-object/from16 v19, v6

    const/4 v0, 0x0

    invoke-static {v1, v0, v14}, LSl2;->b(III)V

    invoke-virtual/range {v19 .. v19}, LSl2;->i()J

    :goto_6
    move-object/from16 v0, p0

    move-object/from16 v6, v19

    move-object/from16 v1, v25

    goto :goto_2

    :cond_7
    move-object/from16 v25, v1

    const/4 v0, 0x0

    invoke-static {v12}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    :cond_8
    :goto_7
    move-object/from16 v27, v3

    :cond_9
    :goto_8
    move/from16 v14, v18

    goto/16 :goto_21

    :pswitch_2
    move-object/from16 v25, v1

    const/4 v0, 0x0

    const/4 v14, 0x2

    invoke-static {v6, v14, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->e()LSl2;

    move-result-object v1

    invoke-static {v1, v7}, Lpe0;->r(LSl2;Ljava/util/HashMap;)V

    goto :goto_7

    :pswitch_3
    move-object/from16 v25, v1

    const/4 v0, 0x0

    invoke-static {v6, v0, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->i()J

    move-result-wide v0

    long-to-int v0, v0

    invoke-static/range {v22 .. v22}, LLz;->B(I)[I

    move-result-object v1

    array-length v6, v1

    const/4 v12, 0x0

    :goto_9
    if-ge v12, v6, :cond_8

    aget v14, v1, v12

    invoke-static {v14}, LLz;->A(I)I

    move-result v14

    if-ne v14, v0, :cond_a

    goto :goto_7

    :cond_a
    add-int/lit8 v12, v12, 0x1

    goto :goto_9

    :pswitch_4
    move-object/from16 v25, v1

    const/4 v0, 0x0

    invoke-static {v6, v0, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->c()Z

    goto :goto_7

    :pswitch_5
    move-object/from16 v25, v1

    const/4 v0, 0x0

    invoke-static {v6, v0, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->i()J

    move-result-wide v0

    long-to-int v11, v0

    goto :goto_7

    :pswitch_6
    move-object/from16 v25, v1

    const/4 v14, 0x2

    invoke-static {v6, v14, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->e()LSl2;

    move-result-object v0

    :goto_a
    invoke-virtual {v0}, LSl2;->g()I

    move-result v1

    if-eqz v1, :cond_d

    ushr-int/lit8 v6, v1, 0x3

    and-int/lit8 v1, v1, 0x7

    const/4 v12, 0x1

    if-eq v6, v12, :cond_c

    if-eq v6, v14, :cond_b

    invoke-virtual {v0, v1}, LSl2;->j(I)V

    goto :goto_b

    :cond_b
    invoke-static {v6, v14, v1}, LSl2;->b(III)V

    invoke-virtual {v0}, LSl2;->d()[B

    goto :goto_b

    :cond_c
    invoke-static {v6, v14, v1}, LSl2;->b(III)V

    invoke-virtual {v0}, LSl2;->d()[B

    :goto_b
    const/4 v14, 0x2

    goto :goto_a

    :cond_d
    new-instance v0, LX81;

    const/16 v1, 0x11

    invoke-direct {v0, v1}, LX81;-><init>(I)V

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_7

    :pswitch_7
    move-object/from16 v25, v1

    const/4 v0, 0x0

    invoke-static {v6, v0, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->i()J

    goto/16 :goto_7

    :pswitch_8
    move-object/from16 v25, v1

    const/4 v14, 0x2

    invoke-static {v6, v14, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->e()LSl2;

    move-result-object v0

    :goto_c
    invoke-virtual {v0}, LSl2;->g()I

    move-result v1

    if-eqz v1, :cond_12

    ushr-int/lit8 v6, v1, 0x3

    and-int/lit8 v1, v1, 0x7

    const/4 v12, 0x1

    if-eq v6, v12, :cond_11

    if-eq v6, v14, :cond_10

    const/4 v12, 0x3

    if-eq v6, v12, :cond_f

    const/4 v12, 0x4

    if-eq v6, v12, :cond_e

    invoke-virtual {v0, v1}, LSl2;->j(I)V

    goto :goto_d

    :cond_e
    const/4 v12, 0x0

    invoke-static {v6, v12, v1}, LSl2;->b(III)V

    invoke-virtual {v0}, LSl2;->i()J

    goto :goto_d

    :cond_f
    const/4 v12, 0x0

    invoke-static {v6, v14, v1}, LSl2;->b(III)V

    invoke-virtual {v0}, LSl2;->f()Ljava/lang/String;

    goto :goto_d

    :cond_10
    const/4 v12, 0x0

    invoke-static {v6, v14, v1}, LSl2;->b(III)V

    invoke-virtual {v0}, LSl2;->f()Ljava/lang/String;

    goto :goto_d

    :cond_11
    const/4 v12, 0x0

    invoke-static {v6, v12, v1}, LSl2;->b(III)V

    invoke-virtual {v0}, LSl2;->i()J

    :goto_d
    const/4 v14, 0x2

    goto :goto_c

    :cond_12
    new-instance v0, LX81;

    const/16 v1, 0x17

    invoke-direct {v0, v1}, LX81;-><init>(I)V

    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_7

    :pswitch_9
    move-object/from16 v25, v1

    const/4 v14, 0x2

    invoke-static {v6, v14, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->e()LSl2;

    move-result-object v0

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    :goto_e
    invoke-virtual {v0}, LSl2;->g()I

    move-result v6

    if-eqz v6, :cond_16

    ushr-int/lit8 v12, v6, 0x3

    and-int/lit8 v6, v6, 0x7

    const/4 v14, 0x1

    if-eq v12, v14, :cond_15

    const/4 v14, 0x2

    if-eq v12, v14, :cond_13

    invoke-virtual {v0, v6}, LSl2;->j(I)V

    move-object/from16 v19, v0

    move v0, v14

    goto/16 :goto_12

    :cond_13
    invoke-static {v12, v14, v6}, LSl2;->b(III)V

    invoke-virtual {v0}, LSl2;->e()LSl2;

    move-result-object v6

    :goto_f
    invoke-virtual {v6}, LSl2;->g()I

    move-result v12

    if-eqz v12, :cond_14

    ushr-int/lit8 v14, v12, 0x3

    and-int/lit8 v12, v12, 0x7

    packed-switch v14, :pswitch_data_1

    invoke-virtual {v6, v12}, LSl2;->j(I)V

    move-object/from16 v19, v0

    :goto_10
    const/4 v0, 0x2

    goto :goto_11

    :pswitch_a
    move-object/from16 v19, v0

    const/4 v0, 0x2

    invoke-static {v14, v0, v12}, LSl2;->b(III)V

    invoke-virtual {v6}, LSl2;->f()Ljava/lang/String;

    goto :goto_11

    :pswitch_b
    move-object/from16 v19, v0

    const/4 v0, 0x2

    invoke-static {v14, v0, v12}, LSl2;->b(III)V

    invoke-virtual {v6}, LSl2;->f()Ljava/lang/String;

    goto :goto_10

    :pswitch_c
    move-object/from16 v19, v0

    const/4 v0, 0x0

    invoke-static {v14, v0, v12}, LSl2;->b(III)V

    invoke-virtual {v6}, LSl2;->i()J

    goto :goto_10

    :pswitch_d
    move-object/from16 v19, v0

    const/4 v0, 0x0

    invoke-static {v14, v0, v12}, LSl2;->b(III)V

    invoke-virtual {v6}, LSl2;->i()J

    goto :goto_10

    :pswitch_e
    move-object/from16 v19, v0

    const/4 v0, 0x0

    invoke-static {v14, v0, v12}, LSl2;->b(III)V

    invoke-virtual {v6}, LSl2;->i()J

    goto :goto_10

    :pswitch_f
    move-object/from16 v19, v0

    const/4 v0, 0x2

    invoke-static {v14, v0, v12}, LSl2;->b(III)V

    invoke-virtual {v6}, LSl2;->f()Ljava/lang/String;

    :goto_11
    move-object/from16 v0, v19

    goto :goto_f

    :cond_14
    move-object/from16 v19, v0

    const/4 v0, 0x2

    new-instance v6, LTA1;

    const/16 v12, 0x1b

    invoke-direct {v6, v12}, LTA1;-><init>(I)V

    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_12

    :cond_15
    move-object/from16 v19, v0

    const/4 v0, 0x2

    invoke-static {v12, v0, v6}, LSl2;->b(III)V

    invoke-virtual/range {v19 .. v19}, LSl2;->f()Ljava/lang/String;

    :goto_12
    move-object/from16 v0, v19

    goto/16 :goto_e

    :cond_16
    new-instance v0, LO5;

    invoke-direct {v0, v1}, LO5;-><init>(Ljava/util/ArrayList;)V

    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_7

    :pswitch_10
    move-object/from16 v25, v1

    const/4 v0, 0x2

    invoke-static {v6, v0, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->e()LSl2;

    move-result-object v0

    move-wide/from16 v29, v19

    move-wide/from16 v32, v29

    move-wide/from16 v34, v32

    move-object/from16 v27, v21

    move-object/from16 v28, v27

    const/16 v31, 0x0

    :goto_13
    invoke-virtual {v0}, LSl2;->g()I

    move-result v1

    if-eqz v1, :cond_17

    ushr-int/lit8 v6, v1, 0x3

    and-int/lit8 v1, v1, 0x7

    packed-switch v6, :pswitch_data_2

    invoke-virtual {v0, v1}, LSl2;->j(I)V

    goto :goto_13

    :pswitch_11
    const/4 v12, 0x0

    invoke-static {v6, v12, v1}, LSl2;->b(III)V

    invoke-virtual {v0}, LSl2;->i()J

    goto :goto_13

    :pswitch_12
    const/4 v12, 0x0

    const/4 v14, 0x2

    invoke-static {v6, v14, v1}, LSl2;->b(III)V

    invoke-virtual {v0}, LSl2;->f()Ljava/lang/String;

    move-result-object v28

    goto :goto_13

    :pswitch_13
    const/4 v12, 0x0

    const/4 v14, 0x2

    invoke-static {v6, v14, v1}, LSl2;->b(III)V

    invoke-virtual {v0}, LSl2;->f()Ljava/lang/String;

    move-result-object v27

    goto :goto_13

    :pswitch_14
    const/4 v12, 0x0

    invoke-static {v6, v12, v1}, LSl2;->b(III)V

    invoke-virtual {v0}, LSl2;->c()Z

    goto :goto_13

    :pswitch_15
    const/4 v12, 0x0

    invoke-static {v6, v12, v1}, LSl2;->b(III)V

    invoke-virtual {v0}, LSl2;->c()Z

    goto :goto_13

    :pswitch_16
    const/4 v12, 0x0

    invoke-static {v6, v12, v1}, LSl2;->b(III)V

    invoke-virtual {v0}, LSl2;->c()Z

    move-result v1

    move/from16 v31, v1

    goto :goto_13

    :pswitch_17
    const/4 v12, 0x0

    invoke-static {v6, v12, v1}, LSl2;->b(III)V

    invoke-virtual {v0}, LSl2;->i()J

    move-result-wide v19

    move-wide/from16 v34, v19

    goto :goto_13

    :pswitch_18
    const/4 v12, 0x0

    invoke-static {v6, v12, v1}, LSl2;->b(III)V

    invoke-virtual {v0}, LSl2;->i()J

    move-result-wide v19

    move-wide/from16 v32, v19

    goto :goto_13

    :pswitch_19
    const/4 v12, 0x0

    invoke-static {v6, v12, v1}, LSl2;->b(III)V

    invoke-virtual {v0}, LSl2;->i()J

    move-result-wide v19

    move-wide/from16 v29, v19

    goto :goto_13

    :cond_17
    new-instance v26, LiZ0;

    invoke-direct/range {v26 .. v35}, LiZ0;-><init>(Ljava/lang/String;Ljava/lang/String;JZJJ)V

    move-object/from16 v0, v26

    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_7

    :pswitch_1a
    move-object/from16 v25, v1

    const/4 v14, 0x2

    invoke-static {v6, v14, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->e()LSl2;

    move-result-object v0

    invoke-static {v0, v5}, Lpe0;->r(LSl2;Ljava/util/HashMap;)V

    goto/16 :goto_7

    :pswitch_1b
    move-object/from16 v25, v1

    const/4 v14, 0x2

    invoke-static {v6, v14, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->e()LSl2;

    move-result-object v0

    :goto_14
    invoke-virtual {v0}, LSl2;->g()I

    move-result v1

    if-eqz v1, :cond_22

    ushr-int/lit8 v6, v1, 0x3

    and-int/lit8 v1, v1, 0x7

    const/4 v12, 0x1

    if-eq v6, v12, :cond_21

    if-eq v6, v14, :cond_19

    invoke-virtual {v0, v1}, LSl2;->j(I)V

    :cond_18
    move-object/from16 v19, v0

    move-object/from16 v27, v3

    goto/16 :goto_1c

    :cond_19
    invoke-static {v6, v14, v1}, LSl2;->b(III)V

    invoke-virtual {v0}, LSl2;->e()LSl2;

    move-result-object v1

    :goto_15
    invoke-virtual {v1}, LSl2;->g()I

    move-result v6

    if-eqz v6, :cond_18

    ushr-int/lit8 v12, v6, 0x3

    and-int/lit8 v6, v6, 0x7

    move-object/from16 v19, v0

    const/4 v0, 0x1

    if-eq v12, v0, :cond_1e

    if-eq v12, v14, :cond_1c

    const/4 v0, 0x3

    if-eq v12, v0, :cond_1a

    invoke-virtual {v1, v6}, LSl2;->j(I)V

    move-object/from16 v26, v1

    move-object/from16 v27, v3

    goto/16 :goto_1b

    :cond_1a
    invoke-static {v12, v14, v6}, LSl2;->b(III)V

    invoke-virtual {v1}, LSl2;->e()LSl2;

    move-result-object v6

    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    :goto_16
    invoke-virtual {v6}, LSl2;->g()I

    move-result v20

    if-eqz v20, :cond_1b

    ushr-int/lit8 v0, v20, 0x3

    move-object/from16 v26, v1

    and-int/lit8 v1, v20, 0x7

    packed-switch v0, :pswitch_data_3

    invoke-virtual {v6, v1}, LSl2;->j(I)V

    move-object/from16 v27, v3

    goto :goto_17

    :pswitch_1c
    move-object/from16 v27, v3

    const/4 v3, 0x2

    invoke-static {v0, v3, v1}, LSl2;->b(III)V

    invoke-virtual {v6}, LSl2;->e()LSl2;

    move-result-object v0

    invoke-static {v0}, Lpe0;->p(LSl2;)LIl;

    move-result-object v0

    invoke-virtual {v14, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_17

    :pswitch_1d
    move-object/from16 v27, v3

    const/4 v3, 0x0

    invoke-static {v0, v3, v1}, LSl2;->b(III)V

    invoke-virtual {v6}, LSl2;->i()J

    goto :goto_18

    :pswitch_1e
    move-object/from16 v27, v3

    const/4 v3, 0x2

    invoke-static {v0, v3, v1}, LSl2;->b(III)V

    invoke-virtual {v6}, LSl2;->e()LSl2;

    move-result-object v0

    invoke-static {v0}, Lpe0;->p(LSl2;)LIl;

    move-result-object v0

    invoke-virtual {v12, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_17
    const/4 v3, 0x0

    goto :goto_18

    :pswitch_1f
    move-object/from16 v27, v3

    const/4 v3, 0x0

    invoke-static {v0, v3, v1}, LSl2;->b(III)V

    invoke-virtual {v6}, LSl2;->i()J

    goto :goto_18

    :pswitch_20
    move-object/from16 v27, v3

    const/4 v3, 0x0

    invoke-static {v0, v3, v1}, LSl2;->b(III)V

    invoke-virtual {v6}, LSl2;->i()J

    goto :goto_18

    :pswitch_21
    move-object/from16 v27, v3

    const/4 v3, 0x0

    invoke-static {v0, v3, v1}, LSl2;->b(III)V

    invoke-virtual {v6}, LSl2;->i()J

    :goto_18
    move-object/from16 v1, v26

    move-object/from16 v3, v27

    const/4 v0, 0x3

    goto :goto_16

    :cond_1b
    move-object/from16 v26, v1

    move-object/from16 v27, v3

    const/4 v3, 0x0

    invoke-static {v12}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    invoke-static {v14}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    goto :goto_1b

    :cond_1c
    move-object/from16 v26, v1

    move-object/from16 v27, v3

    const/4 v3, 0x0

    invoke-static {v12, v3, v6}, LSl2;->b(III)V

    invoke-virtual/range {v26 .. v26}, LSl2;->i()J

    move-result-wide v0

    long-to-int v0, v0

    invoke-static/range {v22 .. v22}, LLz;->B(I)[I

    move-result-object v1

    array-length v3, v1

    const/4 v6, 0x0

    :goto_19
    if-ge v6, v3, :cond_20

    aget v12, v1, v6

    invoke-static {v12}, LLz;->A(I)I

    move-result v12

    if-ne v12, v0, :cond_1d

    goto :goto_1b

    :cond_1d
    add-int/lit8 v6, v6, 0x1

    goto :goto_19

    :cond_1e
    move-object/from16 v26, v1

    move-object/from16 v27, v3

    const/4 v0, 0x0

    invoke-static {v12, v0, v6}, LSl2;->b(III)V

    invoke-virtual/range {v26 .. v26}, LSl2;->i()J

    move-result-wide v0

    long-to-int v0, v0

    const/16 v23, 0x2

    invoke-static/range {v23 .. v23}, LLz;->B(I)[I

    move-result-object v1

    array-length v3, v1

    const/4 v6, 0x0

    :goto_1a
    if-ge v6, v3, :cond_20

    aget v12, v1, v6

    invoke-static {v12}, LLz;->A(I)I

    move-result v12

    if-ne v12, v0, :cond_1f

    goto :goto_1b

    :cond_1f
    add-int/lit8 v6, v6, 0x1

    goto :goto_1a

    :cond_20
    :goto_1b
    move-object/from16 v0, v19

    move-object/from16 v1, v26

    move-object/from16 v3, v27

    const/4 v14, 0x2

    goto/16 :goto_15

    :cond_21
    move-object/from16 v19, v0

    move-object/from16 v27, v3

    invoke-static {v6, v14, v1}, LSl2;->b(III)V

    invoke-virtual/range {v19 .. v19}, LSl2;->f()Ljava/lang/String;

    :goto_1c
    move-object/from16 v0, v19

    move-object/from16 v3, v27

    goto/16 :goto_14

    :cond_22
    move-object/from16 v27, v3

    new-instance v0, LU81;

    const/16 v1, 0xf

    invoke-direct {v0, v1}, LU81;-><init>(I)V

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_8

    :pswitch_22
    move-object/from16 v25, v1

    move-object/from16 v27, v3

    const/4 v14, 0x2

    invoke-static {v6, v14, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->f()Ljava/lang/String;

    move-result-object v16

    goto/16 :goto_8

    :pswitch_23
    move-object/from16 v25, v1

    move-object/from16 v27, v3

    const/4 v14, 0x2

    invoke-static {v6, v14, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->e()LSl2;

    move-result-object v0

    move-object/from16 v6, v21

    move-object v12, v6

    const/4 v1, 0x0

    const/4 v3, 0x0

    :goto_1d
    invoke-virtual {v0}, LSl2;->g()I

    move-result v14

    if-eqz v14, :cond_23

    ushr-int/lit8 v15, v14, 0x3

    and-int/lit8 v14, v14, 0x7

    packed-switch v15, :pswitch_data_4

    invoke-virtual {v0, v14}, LSl2;->j(I)V

    move-object/from16 v19, v0

    :goto_1e
    const/16 v23, 0x2

    goto/16 :goto_1f

    :pswitch_24
    move-object/from16 v19, v0

    const/4 v0, 0x2

    invoke-static {v15, v0, v14}, LSl2;->b(III)V

    invoke-virtual/range {v19 .. v19}, LSl2;->e()LSl2;

    move-result-object v0

    invoke-static {v0}, Lpe0;->q(LSl2;)LY81;

    goto :goto_1e

    :pswitch_25
    move-object/from16 v19, v0

    const/4 v0, 0x0

    invoke-static {v15, v0, v14}, LSl2;->b(III)V

    invoke-virtual/range {v19 .. v19}, LSl2;->i()J

    goto :goto_1e

    :pswitch_26
    move-object/from16 v19, v0

    const/4 v0, 0x0

    invoke-static {v15, v0, v14}, LSl2;->b(III)V

    invoke-virtual/range {v19 .. v19}, LSl2;->c()Z

    goto :goto_1e

    :pswitch_27
    move-object/from16 v19, v0

    const/4 v0, 0x0

    invoke-static {v15, v0, v14}, LSl2;->b(III)V

    invoke-virtual/range {v19 .. v19}, LSl2;->i()J

    goto :goto_1e

    :pswitch_28
    move-object/from16 v19, v0

    const/4 v0, 0x0

    invoke-static {v15, v0, v14}, LSl2;->b(III)V

    invoke-virtual/range {v19 .. v19}, LSl2;->i()J

    goto :goto_1e

    :pswitch_29
    move-object/from16 v19, v0

    const/4 v0, 0x0

    invoke-static {v15, v0, v14}, LSl2;->b(III)V

    invoke-virtual/range {v19 .. v19}, LSl2;->c()Z

    goto :goto_1e

    :pswitch_2a
    move-object/from16 v19, v0

    const/4 v0, 0x0

    const/4 v12, 0x2

    invoke-static {v15, v12, v14}, LSl2;->b(III)V

    invoke-virtual/range {v19 .. v19}, LSl2;->f()Ljava/lang/String;

    move-result-object v14

    move/from16 v23, v12

    move-object v12, v14

    goto :goto_1f

    :pswitch_2b
    move-object/from16 v19, v0

    const/4 v0, 0x0

    const/16 v23, 0x2

    invoke-static {v15, v0, v14}, LSl2;->b(III)V

    invoke-virtual/range {v19 .. v19}, LSl2;->i()J

    move-result-wide v14

    long-to-int v3, v14

    goto :goto_1f

    :pswitch_2c
    move-object/from16 v19, v0

    const/4 v0, 0x0

    const/4 v6, 0x2

    invoke-static {v15, v6, v14}, LSl2;->b(III)V

    invoke-virtual/range {v19 .. v19}, LSl2;->f()Ljava/lang/String;

    move-result-object v14

    move/from16 v23, v6

    move-object v6, v14

    goto :goto_1f

    :pswitch_2d
    move-object/from16 v19, v0

    const/4 v0, 0x0

    const/16 v23, 0x2

    invoke-static {v15, v0, v14}, LSl2;->b(III)V

    invoke-virtual/range {v19 .. v19}, LSl2;->i()J

    move-result-wide v0

    long-to-int v0, v0

    move v1, v0

    :goto_1f
    move-object/from16 v0, v19

    goto/16 :goto_1d

    :cond_23
    new-instance v15, Laj;

    invoke-direct {v15, v1, v6, v3, v12}, Laj;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    goto/16 :goto_8

    :pswitch_2e
    move-object/from16 v25, v1

    move-object/from16 v27, v3

    const/4 v14, 0x2

    invoke-static {v6, v14, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->f()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_8

    :pswitch_2f
    move-object/from16 v25, v1

    move-object/from16 v27, v3

    const/4 v14, 0x2

    invoke-static {v6, v14, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->f()Ljava/lang/String;

    goto/16 :goto_8

    :pswitch_30
    move-object/from16 v25, v1

    move-object/from16 v27, v3

    const/4 v0, 0x0

    invoke-static {v6, v0, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->i()J

    goto/16 :goto_8

    :pswitch_31
    move-object/from16 v25, v1

    move-object/from16 v27, v3

    const/4 v0, 0x0

    invoke-static {v6, v0, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->i()J

    move-result-wide v0

    long-to-int v14, v0

    goto :goto_21

    :pswitch_32
    move-object/from16 v25, v1

    move-object/from16 v27, v3

    const/4 v0, 0x0

    invoke-static {v6, v0, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->i()J

    move-result-wide v0

    long-to-int v13, v0

    goto/16 :goto_8

    :pswitch_33
    move-object/from16 v25, v1

    move-object/from16 v27, v3

    const/4 v14, 0x2

    invoke-static {v6, v14, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->f()Ljava/lang/String;

    goto/16 :goto_8

    :pswitch_34
    move-object/from16 v25, v1

    move-object/from16 v27, v3

    const/4 v14, 0x2

    invoke-static {v6, v14, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->f()Ljava/lang/String;

    goto/16 :goto_8

    :pswitch_35
    move-object/from16 v25, v1

    move-object/from16 v27, v3

    const/4 v14, 0x2

    invoke-static {v6, v14, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->f()Ljava/lang/String;

    goto/16 :goto_8

    :pswitch_36
    move-object/from16 v25, v1

    move-object/from16 v27, v3

    const/4 v0, 0x0

    invoke-static {v6, v0, v12}, LSl2;->b(III)V

    invoke-virtual/range {v25 .. v25}, LSl2;->i()J

    move-result-wide v0

    long-to-int v0, v0

    invoke-static/range {v22 .. v22}, LLz;->B(I)[I

    move-result-object v1

    array-length v3, v1

    const/4 v6, 0x0

    :goto_20
    if-ge v6, v3, :cond_9

    aget v12, v1, v6

    invoke-static {v12}, LLz;->A(I)I

    move-result v12

    if-ne v12, v0, :cond_24

    goto/16 :goto_8

    :cond_24
    add-int/lit8 v6, v6, 0x1

    goto :goto_20

    :goto_21
    move-object/from16 v0, p0

    move-object/from16 v12, v21

    move-object/from16 v1, v25

    move-object/from16 v3, v27

    const/4 v6, 0x0

    goto/16 :goto_1

    :cond_25
    move-object/from16 v27, v3

    move-object/from16 v21, v12

    move/from16 v18, v14

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    invoke-static/range {v27 .. v27}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    invoke-static {v4}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    invoke-static {v5}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v1

    invoke-static {v7}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    invoke-static {v8}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    invoke-static {v9}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    invoke-static {v10}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    new-instance v3, Lio/sentry/k2;

    invoke-direct {v3}, Lio/sentry/k2;-><init>()V

    sget-object v4, Lio/sentry/t2;->FATAL:Lio/sentry/t2;

    iput-object v4, v3, Lio/sentry/k2;->u:Lio/sentry/t2;

    const-string v4, "native"

    iput-object v4, v3, Lio/sentry/Y1;->h:Ljava/lang/String;

    new-instance v4, Lio/sentry/protocol/p;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    const-string v5, " "

    invoke-static {v5, v0}, Ljava/lang/String;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object v0

    const-string v5, ")"

    const-string v6, " ("

    if-eqz v15, :cond_27

    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/String;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_26

    const-string v7, ": "

    move-object/from16 v12, v16

    invoke-virtual {v12, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    goto :goto_22

    :cond_26
    move-object/from16 v12, v21

    :goto_22
    iget-object v7, v15, Laj;->d:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    iget v8, v15, Laj;->b:I

    iget-object v9, v15, Laj;->e:Ljava/lang/Object;

    check-cast v9, Ljava/lang/String;

    iget v10, v15, Laj;->c:I

    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v12, "Fatal signal "

    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, "), "

    invoke-static {v10, v7, v9, v6, v14}, LxM;->s(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    const-string v7, "), pid = "

    invoke-static {v13, v7, v6, v0, v14}, LMA2;->m(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    invoke-virtual {v14, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v4, Lio/sentry/protocol/p;->a:Ljava/lang/String;

    goto :goto_23

    :cond_27
    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "Fatal exit pid = "

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v4, Lio/sentry/protocol/p;->a:Ljava/lang/String;

    :goto_23
    iput-object v4, v3, Lio/sentry/k2;->q:Lio/sentry/protocol/p;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const/4 v4, 0x0

    :goto_24
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_32

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LiZ0;

    iget-boolean v6, v5, LiZ0;->d:Z

    iget-wide v7, v5, LiZ0;->b:J

    iget-wide v9, v5, LiZ0;->a:J

    move-object v12, v1

    move-object v14, v2

    iget-wide v1, v5, LiZ0;->c:J

    move/from16 v16, v6

    iget-object v6, v5, LiZ0;->f:Ljava/lang/String;

    iget-object v5, v5, LiZ0;->e:Ljava/lang/String;

    if-nez v16, :cond_29

    :cond_28
    move-object/from16 v16, v12

    goto :goto_25

    :cond_29
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    move-result v16

    if-nez v16, :cond_28

    move-object/from16 v16, v12

    const-string v12, "/dev/"

    invoke-virtual {v5, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_2a

    goto :goto_25

    :cond_2a
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    move-result v12

    if-nez v12, :cond_2e

    if-eqz v4, :cond_2b

    iget-object v12, v4, Lio/sentry/android/core/internal/tombstone/b;->a:Ljava/lang/String;

    invoke-virtual {v12, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_2b

    iget-object v12, v4, Lio/sentry/android/core/internal/tombstone/b;->b:Ljava/lang/String;

    invoke-virtual {v12, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_2b

    iget-wide v5, v4, Lio/sentry/android/core/internal/tombstone/b;->d:J

    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v5

    iput-wide v5, v4, Lio/sentry/android/core/internal/tombstone/b;->d:J

    iput-wide v9, v4, Lio/sentry/android/core/internal/tombstone/b;->e:J

    iput-wide v7, v4, Lio/sentry/android/core/internal/tombstone/b;->f:J

    iput-wide v1, v4, Lio/sentry/android/core/internal/tombstone/b;->g:J

    goto :goto_25

    :cond_2b
    if-eqz v4, :cond_2c

    invoke-virtual {v4}, Lio/sentry/android/core/internal/tombstone/b;->a()Lio/sentry/protocol/DebugImage;

    move-result-object v4

    if-eqz v4, :cond_2c

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2c
    new-instance v4, Lio/sentry/android/core/internal/tombstone/b;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    iput-object v5, v4, Lio/sentry/android/core/internal/tombstone/b;->a:Ljava/lang/String;

    iput-object v6, v4, Lio/sentry/android/core/internal/tombstone/b;->b:Ljava/lang/String;

    iput-wide v9, v4, Lio/sentry/android/core/internal/tombstone/b;->c:J

    iput-wide v7, v4, Lio/sentry/android/core/internal/tombstone/b;->d:J

    iput-wide v9, v4, Lio/sentry/android/core/internal/tombstone/b;->e:J

    iput-wide v7, v4, Lio/sentry/android/core/internal/tombstone/b;->f:J

    iput-wide v1, v4, Lio/sentry/android/core/internal/tombstone/b;->g:J

    :cond_2d
    :goto_25
    move/from16 v17, v13

    goto :goto_27

    :cond_2e
    if-eqz v4, :cond_2d

    move v6, v13

    int-to-long v12, v11

    move/from16 v17, v6

    iget-object v6, v4, Lio/sentry/android/core/internal/tombstone/b;->a:Ljava/lang/String;

    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_31

    iget-wide v5, v4, Lio/sentry/android/core/internal/tombstone/b;->f:J

    cmp-long v21, v9, v5

    if-ltz v21, :cond_31

    move-wide/from16 v21, v5

    iget-wide v5, v4, Lio/sentry/android/core/internal/tombstone/b;->g:J

    cmp-long v23, v1, v5

    if-gez v23, :cond_2f

    goto :goto_27

    :cond_2f
    move-wide/from16 v23, v5

    iget-wide v5, v4, Lio/sentry/android/core/internal/tombstone/b;->e:J

    sub-long v5, v21, v5

    sub-long v21, v9, v21

    add-long v5, v23, v5

    sub-long v5, v1, v5

    sub-long v21, v21, v5

    cmp-long v5, v12, v19

    if-lez v5, :cond_30

    goto :goto_26

    :cond_30
    const-wide/16 v12, 0x1000

    :goto_26
    const-wide/16 v5, 0x4000

    invoke-static {v12, v13, v5, v6}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v5

    neg-long v12, v5

    cmp-long v12, v21, v12

    if-ltz v12, :cond_31

    cmp-long v5, v21, v5

    if-gtz v5, :cond_31

    iget-wide v5, v4, Lio/sentry/android/core/internal/tombstone/b;->d:J

    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v5

    iput-wide v5, v4, Lio/sentry/android/core/internal/tombstone/b;->d:J

    iput-wide v9, v4, Lio/sentry/android/core/internal/tombstone/b;->e:J

    iput-wide v7, v4, Lio/sentry/android/core/internal/tombstone/b;->f:J

    iput-wide v1, v4, Lio/sentry/android/core/internal/tombstone/b;->g:J

    :cond_31
    :goto_27
    move-object v2, v14

    move-object/from16 v1, v16

    move/from16 v13, v17

    goto/16 :goto_24

    :cond_32
    move-object/from16 v16, v1

    move/from16 v17, v13

    if-eqz v4, :cond_33

    invoke-virtual {v4}, Lio/sentry/android/core/internal/tombstone/b;->a()Lio/sentry/protocol/DebugImage;

    move-result-object v1

    if-eqz v1, :cond_33

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_33
    new-instance v1, Lio/sentry/protocol/f;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v1, v0}, Lio/sentry/protocol/f;->b(Ljava/util/List;)V

    iput-object v1, v3, Lio/sentry/Y1;->n:Lio/sentry/protocol/f;

    new-instance v0, Lio/sentry/protocol/v;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    if-eqz v15, :cond_34

    iget-object v1, v15, Laj;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iput-object v1, v0, Lio/sentry/protocol/v;->a:Ljava/lang/String;

    move-object/from16 v2, p0

    iget-object v4, v2, Lio/sentry/android/core/internal/tombstone/c;->e:Ljava/util/HashMap;

    invoke-virtual {v4, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iput-object v1, v0, Lio/sentry/protocol/v;->b:Ljava/lang/String;

    new-instance v1, Lio/sentry/protocol/o;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    sget-object v4, Lio/sentry/android/core/internal/tombstone/a;->TOMBSTONE:Lio/sentry/android/core/internal/tombstone/a;

    invoke-virtual {v4}, Lio/sentry/android/core/internal/tombstone/a;->getValue()Ljava/lang/String;

    move-result-object v4

    iput-object v4, v1, Lio/sentry/protocol/o;->a:Ljava/lang/String;

    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object v4, v1, Lio/sentry/protocol/o;->d:Ljava/lang/Boolean;

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v4, v1, Lio/sentry/protocol/o;->g:Ljava/lang/Boolean;

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    iget v5, v15, Laj;->b:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const-string v6, "number"

    invoke-virtual {v4, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v15, Laj;->d:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    const-string v6, "name"

    invoke-virtual {v4, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget v5, v15, Laj;->c:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const-string v6, "code"

    invoke-virtual {v4, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v15, Laj;->e:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    const-string v6, "code_name"

    invoke-virtual {v4, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5, v4}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    iput-object v5, v1, Lio/sentry/protocol/o;->e:Ljava/util/AbstractMap;

    iput-object v1, v0, Lio/sentry/protocol/v;->f:Lio/sentry/protocol/o;

    :goto_28
    move/from16 v6, v18

    goto :goto_29

    :cond_34
    move-object/from16 v2, p0

    goto :goto_28

    :goto_29
    int-to-long v4, v6

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    iput-object v1, v0, Lio/sentry/protocol/v;->d:Ljava/lang/Long;

    new-instance v1, Ljava/util/ArrayList;

    const/4 v12, 0x1

    invoke-direct {v1, v12}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v0, Lio/sentry/J0;

    invoke-direct {v0, v1}, Lio/sentry/J0;-><init>(Ljava/util/List;)V

    iput-object v0, v3, Lio/sentry/k2;->t:Lio/sentry/J0;

    invoke-virtual {v3}, Lio/sentry/k2;->d()Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/protocol/v;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {v16 .. v16}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_2a
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_41

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Llc2;

    new-instance v8, Lio/sentry/protocol/E;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    int-to-long v9, v5

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    iput-object v5, v8, Lio/sentry/protocol/E;->a:Ljava/lang/Long;

    iget-object v5, v7, Llc2;->b:Ljava/lang/String;

    iput-object v5, v8, Lio/sentry/protocol/E;->c:Ljava/lang/String;

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    iget-object v9, v7, Llc2;->f:Ljava/util/List;

    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_2b
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    const-string v11, "0x%x"

    if-eqz v10, :cond_3d

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LIl;

    iget-object v13, v10, LIl;->d:Ljava/lang/String;

    iget-wide v14, v10, LIl;->b:J

    iget-object v12, v10, LIl;->c:Ljava/lang/String;

    move-object/from16 v16, v4

    const-string v4, "libart.so"

    invoke-virtual {v13, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_35

    :goto_2c
    move-object/from16 v4, v16

    :goto_2d
    const/4 v12, 0x1

    goto :goto_2b

    :cond_35
    const-string v4, "<anonymous"

    invoke-virtual {v13, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_36

    invoke-virtual {v12}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_36

    goto :goto_2c

    :cond_36
    new-instance v4, Lio/sentry/protocol/A;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    iput-object v13, v4, Lio/sentry/protocol/A;->l:Ljava/lang/String;

    iput-object v12, v4, Lio/sentry/protocol/A;->e:Ljava/lang/String;

    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v18

    move-object/from16 v19, v9

    filled-new-array/range {v18 .. v18}, [Ljava/lang/Object;

    move-result-object v9

    invoke-static {v11, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    iput-object v9, v4, Lio/sentry/protocol/A;->q:Ljava/lang/String;

    iget-object v9, v10, LIl;->e:Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_37

    iget-wide v9, v10, LIl;->a:J

    cmp-long v18, v14, v9

    if-ltz v18, :cond_37

    sub-long/2addr v14, v9

    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    filled-new-array {v9}, [Ljava/lang/Object;

    move-result-object v9

    invoke-static {v11, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    iput-object v9, v4, Lio/sentry/protocol/A;->o:Ljava/lang/String;

    :cond_37
    invoke-virtual {v12}, Ljava/lang/String;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_38

    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto :goto_2e

    :cond_38
    iget-object v9, v2, Lio/sentry/android/core/internal/tombstone/c;->b:Ljava/util/List;

    iget-object v10, v2, Lio/sentry/android/core/internal/tombstone/c;->c:Ljava/util/List;

    invoke-static {v12, v9, v10}, Lio/sentry/W1;->j(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Ljava/lang/Boolean;

    move-result-object v9

    :goto_2e
    iget-object v10, v2, Lio/sentry/android/core/internal/tombstone/c;->d:Ljava/lang/String;

    if-eqz v10, :cond_39

    invoke-virtual {v13, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_39

    const/4 v10, 0x1

    goto :goto_2f

    :cond_39
    const/4 v10, 0x0

    :goto_2f
    if-eqz v9, :cond_3a

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    if-nez v9, :cond_3b

    :cond_3a
    if-eqz v10, :cond_3c

    :cond_3b
    const/4 v9, 0x1

    goto :goto_30

    :cond_3c
    const/4 v9, 0x0

    :goto_30
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v9

    iput-object v9, v4, Lio/sentry/protocol/A;->k:Ljava/lang/Boolean;

    const/4 v12, 0x0

    invoke-virtual {v5, v12, v4}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    move-object/from16 v4, v16

    move-object/from16 v9, v19

    goto/16 :goto_2d

    :cond_3d
    move-object/from16 v16, v4

    const/4 v12, 0x0

    new-instance v4, Lio/sentry/protocol/C;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    iput-object v5, v4, Lio/sentry/protocol/C;->a:Ljava/util/List;

    sget-object v5, Lio/sentry/protocol/B;->NONE:Lio/sentry/protocol/B;

    iput-object v5, v4, Lio/sentry/protocol/C;->d:Lio/sentry/protocol/B;

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    iget-object v9, v7, Llc2;->c:Ljava/util/List;

    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_31
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_3e

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LeG1;

    iget-object v13, v10, LeG1;->a:Ljava/lang/String;

    iget-wide v14, v10, LeG1;->b:J

    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v10

    filled-new-array {v10}, [Ljava/lang/Object;

    move-result-object v10

    invoke-static {v11, v10}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v5, v13, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_31

    :cond_3e
    iput-object v5, v4, Lio/sentry/protocol/C;->b:Ljava/util/AbstractMap;

    iput-object v4, v8, Lio/sentry/protocol/E;->i:Lio/sentry/protocol/C;

    iget v5, v7, Llc2;->a:I

    if-ne v6, v5, :cond_3f

    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v7, v8, Lio/sentry/protocol/E;->e:Ljava/lang/Boolean;

    iput-object v4, v0, Lio/sentry/protocol/v;->e:Lio/sentry/protocol/C;

    :cond_3f
    move/from16 v13, v17

    if-ne v13, v5, :cond_40

    const-string v4, "main"

    iput-object v4, v8, Lio/sentry/protocol/E;->c:Ljava/lang/String;

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v4, v8, Lio/sentry/protocol/E;->h:Ljava/lang/Boolean;

    :cond_40
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move/from16 v17, v13

    move-object/from16 v4, v16

    const/4 v12, 0x1

    goto/16 :goto_2a

    :cond_41
    new-instance v0, Lio/sentry/J0;

    invoke-direct {v0, v1}, Lio/sentry/J0;-><init>(Ljava/util/List;)V

    iput-object v0, v3, Lio/sentry/k2;->s:Lio/sentry/J0;

    return-object v3

    :cond_42
    move-object v2, v0

    new-instance v0, Ljava/io/IOException;

    const-string v1, "No InputStream provided; use parse(Tombstone) instead."

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_23
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_22
        :pswitch_1b
        :pswitch_1a
        :pswitch_10
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x1
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
    .end packed-switch

    :pswitch_data_3
    .packed-switch 0x1
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
    .end packed-switch

    :pswitch_data_4
    .packed-switch 0x1
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
    .end packed-switch
.end method

.method public final close()V
    .locals 1

    iget-object v0, p0, Lio/sentry/android/core/internal/tombstone/c;->a:Ljava/io/InputStream;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    :cond_0
    return-void
.end method
