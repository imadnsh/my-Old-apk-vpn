.class public abstract LDs2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/reflect/Field;

.field public static final b:LST0;

.field public static final c:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    :try_start_0
    const-class v0, Landroid/graphics/Typeface;

    const-string v1, "native_instance"

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "WeightTypeface"

    invoke-static {v2, v1, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const/4 v0, 0x0

    :goto_0
    sput-object v0, LDs2;->a:Ljava/lang/reflect/Field;

    new-instance v0, LST0;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LST0;-><init>(I)V

    sput-object v0, LDs2;->b:LST0;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LDs2;->c:Ljava/lang/Object;

    return-void
.end method

.method public static a(LA;Landroid/content/Context;Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move/from16 v2, p3

    move/from16 v3, p4

    sget-object v4, LDs2;->a:Ljava/lang/reflect/Field;

    if-eqz v4, :cond_10

    shl-int/lit8 v6, v2, 0x1

    or-int/2addr v6, v3

    sget-object v7, LDs2;->c:Ljava/lang/Object;

    monitor-enter v7

    :try_start_0
    invoke-virtual {v4, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    move-result-wide v8
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    sget-object v4, LDs2;->b:LST0;

    invoke-virtual {v4, v8, v9}, LST0;->b(J)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Landroid/util/SparseArray;

    if-nez v10, :cond_0

    new-instance v10, Landroid/util/SparseArray;

    const/4 v11, 0x4

    invoke-direct {v10, v11}, Landroid/util/SparseArray;-><init>(I)V

    invoke-virtual {v4, v8, v9, v10}, LST0;->e(JLjava/lang/Object;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_8

    :cond_0
    invoke-virtual {v10, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/graphics/Typeface;

    if-eqz v4, :cond_1

    monitor-exit v7

    return-object v4

    :cond_1
    :goto_0
    invoke-static {v1}, LA;->D0(Landroid/graphics/Typeface;)J

    move-result-wide v8

    const-wide/16 v11, 0x0

    cmp-long v4, v8, v11

    if-nez v4, :cond_2

    const/4 v4, 0x0

    goto :goto_1

    :cond_2
    iget-object v4, v0, LA;->b:Ljava/lang/Object;

    check-cast v4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-virtual {v4, v8}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lbc0;

    :goto_1
    if-nez v4, :cond_3

    const/4 v5, 0x0

    const/4 v13, 0x0

    const/16 v20, 0x2

    goto/16 :goto_5

    :cond_3
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v16

    iget-object v14, v4, Lbc0;->a:[Lcc0;

    array-length v15, v14

    const v17, 0x7fffffff

    move-wide/from16 v21, v11

    move/from16 v5, v17

    const/4 v8, 0x0

    const/4 v11, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x2

    :goto_2
    if-ge v8, v15, :cond_7

    aget-object v12, v14, v8

    iget v13, v12, Lcc0;->b:I

    sub-int/2addr v13, v2

    invoke-static {v13}, Ljava/lang/Math;->abs(I)I

    move-result v13

    mul-int/lit8 v13, v13, 0x2

    iget-boolean v9, v12, Lcc0;->c:Z

    if-ne v9, v3, :cond_4

    const/4 v9, 0x0

    goto :goto_3

    :cond_4
    const/4 v9, 0x1

    :goto_3
    add-int/2addr v13, v9

    if-eqz v11, :cond_5

    if-le v5, v13, :cond_6

    :cond_5
    move-object v11, v12

    move v5, v13

    :cond_6
    add-int/lit8 v8, v8, 0x1

    goto :goto_2

    :cond_7
    if-nez v11, :cond_8

    move-object/from16 v5, v18

    const/4 v13, 0x0

    goto :goto_5

    :cond_8
    iget v5, v11, Lcc0;->f:I

    iget-object v8, v11, Lcc0;->a:Ljava/lang/String;

    sget-object v14, Lch2;->a:LA;

    const/16 v19, 0x0

    move-object/from16 v15, p1

    move/from16 v17, v5

    move-object/from16 v18, v8

    invoke-virtual/range {v14 .. v19}, LA;->z0(Landroid/content/Context;Landroid/content/res/Resources;ILjava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v5

    move-object/from16 v8, v16

    move/from16 v9, v17

    move-object/from16 v11, v18

    move/from16 v12, v19

    if-eqz v5, :cond_9

    const/4 v13, 0x0

    invoke-static {v8, v9, v11, v13, v12}, Lch2;->b(Landroid/content/res/Resources;ILjava/lang/String;II)Ljava/lang/String;

    move-result-object v8

    sget-object v9, Lch2;->b:LYU0;

    invoke-virtual {v9, v8, v5}, LYU0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_9
    const/4 v13, 0x0

    :goto_4
    invoke-static {v5}, LA;->D0(Landroid/graphics/Typeface;)J

    move-result-wide v8

    cmp-long v11, v8, v21

    if-eqz v11, :cond_a

    iget-object v0, v0, LA;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-virtual {v0, v8, v4}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a
    :goto_5
    if-nez v5, :cond_f

    const/16 v0, 0x258

    if-lt v2, v0, :cond_b

    const/4 v0, 0x1

    goto :goto_6

    :cond_b
    move v0, v13

    :goto_6
    if-nez v0, :cond_c

    if-nez v3, :cond_c

    move v8, v13

    goto :goto_7

    :cond_c
    if-nez v0, :cond_d

    move/from16 v8, v20

    goto :goto_7

    :cond_d
    if-nez v3, :cond_e

    const/4 v8, 0x1

    goto :goto_7

    :cond_e
    const/4 v8, 0x3

    :goto_7
    invoke-static {v1, v8}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    move-result-object v5

    :cond_f
    invoke-virtual {v10, v6, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    monitor-exit v7

    return-object v5

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/RuntimeException;

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :goto_8
    monitor-exit v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :cond_10
    const/16 v18, 0x0

    return-object v18
.end method
