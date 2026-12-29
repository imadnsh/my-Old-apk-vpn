.class public final Ldj1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, Ldj1;

    const/4 v1, 0x1

    invoke-direct {v0, v1, p1}, LP32;-><init>(ILyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Ldj1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Ldj1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Ldj1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 32

    sget-object v0, LTG;->a:LTG;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    sget-object v0, LeH;->a:[LeH;

    const/4 v1, 0x0

    const/4 v3, 0x1

    :try_start_0
    new-instance v0, Ljava/io/File;

    const-string v4, "/sys/devices/system/cpu"

    invoke-direct {v0, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    new-instance v4, Lzs;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v0, v4}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    array-length v5, v0

    move v6, v1

    :goto_0
    if-ge v6, v5, :cond_1

    aget-object v7, v0, v6

    invoke-virtual {v7}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v7

    const-string v8, "getName(...)"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "cpu"

    invoke-static {v7, v8}, Lx12;->R0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v7

    if-eqz v7, :cond_0

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_2

    const/4 v4, 0x0

    goto :goto_2

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Comparable;

    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Comparable;

    invoke-interface {v4, v5}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    move-result v6

    if-gez v6, :cond_3

    move-object v4, v5

    goto :goto_1

    :cond_4
    :goto_2
    check-cast v4, Ljava/lang/Integer;

    goto :goto_3

    :cond_5
    const/4 v4, 0x0

    :goto_3
    if-eqz v4, :cond_6

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v0

    add-int/2addr v0, v3

    :goto_4
    move v4, v0

    goto :goto_5

    :cond_6
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_4

    :catch_0
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    move-result v0

    goto :goto_4

    :goto_5
    new-array v5, v4, [I

    new-array v6, v4, [I

    new-array v7, v4, [I

    move v0, v1

    :goto_6
    if-ge v0, v4, :cond_9

    const-string v8, "/cpufreq"

    const-string v9, "/sys/devices/system/cpu/cpu"

    invoke-static {v0, v9, v8}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    new-instance v9, Ljava/io/File;

    const-string v10, "cpuinfo_min_freq"

    invoke-direct {v9, v8, v10}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v9}, LH02;->Q(Ljava/io/File;)I

    move-result v9

    aput v9, v5, v0

    new-instance v9, Ljava/io/File;

    const-string v10, "cpuinfo_max_freq"

    invoke-direct {v9, v8, v10}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v9}, LH02;->Q(Ljava/io/File;)I

    move-result v9

    aput v9, v6, v0

    new-instance v9, Ljava/io/File;

    const-string v10, "scaling_cur_freq"

    invoke-direct {v9, v8, v10}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v9}, LH02;->Q(Ljava/io/File;)I

    move-result v9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    if-eqz v9, :cond_7

    goto :goto_7

    :cond_7
    const/4 v10, 0x0

    :goto_7
    if-eqz v10, :cond_8

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v8

    goto :goto_8

    :cond_8
    new-instance v9, Ljava/io/File;

    const-string v10, "cpuinfo_cur_freq"

    invoke-direct {v9, v8, v10}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v9}, LH02;->Q(Ljava/io/File;)I

    move-result v8

    :goto_8
    aput v8, v7, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_6

    :cond_9
    const/4 v11, -0x1

    :try_start_1
    new-instance v0, Ljava/util/ArrayList;

    const/16 v14, 0x10

    invoke-direct {v0, v14}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v14, Ljava/io/RandomAccessFile;

    const-string v15, "/proc/stat"

    const-string v2, "r"

    invoke-direct {v14, v15, v2}, Ljava/io/RandomAccessFile;-><init>(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    move v2, v1

    :goto_9
    :try_start_2
    invoke-virtual {v14}, Ljava/io/RandomAccessFile;->readLine()Ljava/lang/String;

    move-result-object v15

    if-nez v15, :cond_b

    :cond_a
    move/from16 v16, v3

    const-wide/high16 v17, 0x4059000000000000L    # 100.0

    goto :goto_c

    :cond_b
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    move-result v16
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    if-lez v16, :cond_a

    move/from16 v16, v3

    :try_start_3
    invoke-virtual {v15, v1}, Ljava/lang/String;->charAt(I)C

    move-result v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    const-wide/high16 v17, 0x4059000000000000L    # 100.0

    const/16 v9, 0x63

    if-ne v3, v9, :cond_d

    if-nez v2, :cond_c

    move/from16 v2, v16

    move v3, v2

    goto :goto_9

    :cond_c
    :try_start_4
    invoke-virtual {v0, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    move/from16 v3, v16

    goto :goto_9

    :catchall_0
    move-exception v0

    :goto_a
    move-object v1, v0

    goto/16 :goto_18

    :catchall_1
    move-exception v0

    :goto_b
    const-wide/high16 v17, 0x4059000000000000L    # 100.0

    goto :goto_a

    :cond_d
    :goto_c
    :try_start_5
    invoke-virtual {v14}, Ljava/io/RandomAccessFile;->close()V

    new-array v2, v4, [J

    move v3, v1

    :goto_d
    const-wide/high16 v9, -0x8000000000000000L

    if-ge v3, v4, :cond_e

    aput-wide v9, v2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_d

    :catch_1
    move-exception v0

    goto/16 :goto_19

    :cond_e
    new-array v3, v4, [J

    new-array v14, v4, [J

    new-array v15, v4, [D

    invoke-static {v0}, Ltz;->H0(Ljava/util/List;)LHI1;

    move-result-object v0

    invoke-virtual {v0}, LHI1;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move-wide/from16 v19, v9

    :cond_f
    :goto_e
    move-object v9, v0

    check-cast v9, LGI1;

    iget-object v9, v9, LGI1;->b:Ljava/lang/Object;

    check-cast v9, Ljava/util/ListIterator;

    invoke-interface {v9}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v10

    const-wide/16 v21, 0x0

    if-eqz v10, :cond_16

    invoke-interface {v9}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    const-string v10, " "

    filled-new-array {v10}, [Ljava/lang/String;

    move-result-object v10

    const/4 v12, 0x6

    invoke-static {v9, v10, v12}, Lx12;->X0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    move-result-object v9

    invoke-interface {v9, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/CharSequence;

    const-string v12, "<this>"

    invoke-static {v10, v12}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v10}, Ljava/lang/CharSequence;->length()I

    move-result v12

    const/4 v13, 0x3

    if-ge v13, v12, :cond_10

    invoke-interface {v10, v13}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v10

    invoke-static {v10}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object v10

    goto :goto_f

    :cond_10
    const/4 v10, 0x0

    :goto_f
    if-eqz v10, :cond_f

    invoke-virtual {v10}, Ljava/lang/Character;->charValue()C

    move-result v10

    add-int/lit8 v10, v10, -0x30

    const/4 v12, 0x7

    new-array v1, v12, [J

    const/4 v8, 0x0

    :goto_10
    if-ge v8, v12, :cond_15

    add-int/lit8 v12, v8, 0x1

    invoke-static {v12, v9}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v25

    check-cast v25, Ljava/lang/String;

    if-eqz v25, :cond_11

    invoke-static/range {v25 .. v25}, Lx12;->n1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v25

    invoke-virtual/range {v25 .. v25}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v25

    if-eqz v25, :cond_11

    invoke-static/range {v25 .. v25}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v25

    goto :goto_11

    :cond_11
    move-wide/from16 v25, v21

    :goto_11
    aput-wide v25, v1, v8

    if-eq v8, v13, :cond_14

    const/4 v13, 0x4

    if-eq v8, v13, :cond_13

    aget-wide v28, v2, v10

    cmp-long v8, v28, v19

    if-nez v8, :cond_12

    move-wide/from16 v28, v21

    :cond_12
    add-long v28, v28, v25

    aput-wide v28, v2, v10

    goto :goto_12

    :cond_13
    aput-wide v25, v14, v10

    goto :goto_12

    :cond_14
    aput-wide v25, v3, v10

    :goto_12
    move v8, v12

    const/4 v12, 0x7

    const/4 v13, 0x3

    goto :goto_10

    :cond_15
    const/4 v1, 0x0

    goto/16 :goto_e

    :cond_16
    sget-object v0, LGa2;->j:[J

    sget-object v1, LGa2;->h:[J

    sget-object v8, LGa2;->i:[J

    add-int/lit8 v9, v4, -0x1

    :goto_13
    if-ge v11, v9, :cond_1b

    if-eqz v0, :cond_19

    if-eqz v1, :cond_19

    aget-wide v12, v2, v9

    cmp-long v10, v12, v19

    if-eqz v10, :cond_19

    aget-wide v12, v3, v9

    aget-wide v24, v1, v9

    cmp-long v10, v12, v24

    if-gez v10, :cond_17

    aput-wide v24, v3, v9

    :cond_17
    if-eqz v8, :cond_18

    aget-wide v12, v14, v9

    aget-wide v24, v8, v9

    cmp-long v10, v12, v24

    if-gez v10, :cond_18

    aput-wide v24, v14, v9

    :cond_18
    aget-wide v12, v2, v9

    aget-wide v24, v14, v9

    add-long v24, v12, v24

    aget-wide v26, v3, v9

    add-long v24, v24, v26

    aget-wide v26, v0, v9

    aget-wide v28, v1, v9

    add-long v28, v26, v28

    move-wide/from16 v30, v12

    sub-long v11, v24, v28

    move-wide/from16 v24, v11

    sub-long v10, v30, v26

    cmp-long v12, v24, v21

    if-nez v12, :cond_1a

    :cond_19
    move-object v12, v14

    goto :goto_14

    :cond_1a
    long-to-double v10, v10

    mul-double v10, v10, v17

    move-object v12, v14

    move-wide/from16 v13, v24

    long-to-double v13, v13

    div-double/2addr v10, v13

    goto :goto_15

    :goto_14
    const-wide/16 v10, 0x0

    :goto_15
    aput-wide v10, v15, v9

    add-int/lit8 v9, v9, -0x1

    move-object v14, v12

    const/4 v11, -0x1

    goto :goto_13

    :cond_1b
    move-object v12, v14

    sput-object v3, LGa2;->h:[J

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v1, 0x0

    :goto_16
    if-ge v1, v4, :cond_1d

    aget-wide v8, v2, v1

    cmp-long v3, v8, v19

    if-nez v3, :cond_1c

    move-wide/from16 v8, v21

    :cond_1c
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_16

    :cond_1d
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    new-array v1, v1, [J

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v2, 0x0

    :goto_17
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v8

    add-int/lit8 v3, v2, 0x1

    aput-wide v8, v1, v2

    move v2, v3

    goto :goto_17

    :cond_1e
    sput-object v1, LGa2;->j:[J

    sput-object v12, LGa2;->i:[J

    new-instance v0, LK71;

    const/16 v1, 0x8

    invoke-direct {v0, v15, v1}, LK71;-><init>(Ljava/lang/Object;I)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    move-object v2, v0

    goto :goto_1a

    :catchall_2
    move-exception v0

    move/from16 v16, v3

    goto/16 :goto_b

    :goto_18
    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    :catchall_3
    move-exception v0

    :try_start_7
    invoke-static {v14, v1}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1

    :catch_2
    move-exception v0

    move/from16 v16, v3

    const-wide/high16 v17, 0x4059000000000000L    # 100.0

    :goto_19
    invoke-virtual {v0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    const/4 v2, 0x0

    :goto_1a
    if-nez v2, :cond_21

    new-array v0, v4, [D

    add-int/lit8 v4, v4, -0x1

    const/4 v10, -0x1

    :goto_1b
    if-ge v10, v4, :cond_20

    aget v1, v7, v4

    aget v2, v5, v4

    aget v3, v6, v4

    if-gt v3, v2, :cond_1f

    const-wide/16 v8, 0x0

    goto :goto_1c

    :cond_1f
    sub-int/2addr v1, v2

    int-to-double v8, v1

    mul-double v8, v8, v17

    sub-int/2addr v3, v2

    int-to-double v1, v3

    div-double/2addr v8, v1

    :goto_1c
    aput-wide v8, v0, v4

    add-int/lit8 v4, v4, -0x1

    goto :goto_1b

    :cond_20
    new-instance v2, LK71;

    const/16 v1, 0x8

    invoke-direct {v2, v0, v1}, LK71;-><init>(Ljava/lang/Object;I)V

    :cond_21
    iget-object v0, v2, LK71;->b:Ljava/lang/Object;

    check-cast v0, [D

    array-length v1, v0

    new-array v2, v1, [I

    const/4 v3, 0x0

    :goto_1d
    if-ge v3, v1, :cond_23

    sget-object v4, LeH;->a:[LeH;

    aget v4, v6, v3

    if-lez v4, :cond_22

    aget v5, v7, v3

    int-to-double v8, v5

    int-to-double v4, v4

    div-double/2addr v8, v4

    goto :goto_1e

    :cond_22
    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    :goto_1e
    aget-wide v4, v0, v3

    mul-double/2addr v4, v8

    invoke-static {v4, v5}, Lfk0;->k0(D)I

    move-result v4

    aput v4, v2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_1d

    :cond_23
    if-nez v1, :cond_24

    const/4 v1, 0x0

    goto :goto_20

    :cond_24
    const/4 v0, 0x0

    const/16 v23, 0x0

    :goto_1f
    if-ge v0, v1, :cond_25

    aget v3, v2, v0

    add-int v23, v23, v3

    add-int/lit8 v0, v0, 0x1

    goto :goto_1f

    :cond_25
    div-int v1, v23, v1

    :goto_20
    const/16 v0, 0x3c

    if-gt v1, v0, :cond_26

    const v0, 0x7f0600ea

    goto :goto_21

    :cond_26
    const/16 v0, 0x55

    if-gt v1, v0, :cond_27

    const v0, 0x7f0604ab

    goto :goto_21

    :cond_27
    const v0, 0x7f060469

    :goto_21
    new-instance v2, Lvj1;

    const-string v3, "%"

    invoke-static {v1, v3}, Lvk;->i(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/16 v10, 0x23

    const/4 v3, 0x0

    const/4 v4, 0x0

    const-string v5, "CPU "

    const-string v6, "CPU"

    const/4 v8, 0x0

    invoke-direct/range {v2 .. v10}, Lvj1;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;I)V

    return-object v2
.end method
