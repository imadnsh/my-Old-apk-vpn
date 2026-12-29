.class public final Lio/sentry/android/core/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/F;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lio/sentry/android/core/SentryAndroidOptions;

.field public final c:Lio/sentry/android/core/T;

.field public final d:Lio/sentry/l2;

.field public final e:Lio/sentry/cache/g;

.field public final f:Ljava/util/List;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/sentry/android/core/J;

    invoke-direct {v0, p0}, Lio/sentry/android/core/J;-><init>(Lio/sentry/android/core/L;)V

    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/android/core/L;->f:Ljava/util/List;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_0

    move-object p1, v0

    :cond_0
    iput-object p1, p0, Lio/sentry/android/core/L;->a:Landroid/content/Context;

    iput-object p3, p0, Lio/sentry/android/core/L;->b:Lio/sentry/android/core/SentryAndroidOptions;

    iput-object p2, p0, Lio/sentry/android/core/L;->c:Lio/sentry/android/core/T;

    invoke-virtual {p3}, Lio/sentry/U2;->findPersistingScopeObserver()Lio/sentry/cache/g;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/android/core/L;->e:Lio/sentry/cache/g;

    new-instance p1, Lio/sentry/W1;

    const/4 p2, 0x1

    invoke-direct {p1, p3, p2}, Lio/sentry/W1;-><init>(Ljava/lang/Object;I)V

    new-instance p2, Lio/sentry/l2;

    invoke-direct {p2, p1}, Lio/sentry/l2;-><init>(Lio/sentry/W1;)V

    iput-object p2, p0, Lio/sentry/android/core/L;->d:Lio/sentry/l2;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;Lio/sentry/android/core/K;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Lio/sentry/android/core/K;->CURRENT:Lio/sentry/android/core/K;

    if-eq p4, v0, :cond_2

    sget-object v0, Lio/sentry/android/core/K;->PERSISTED_WITH_CURRENT_FALLBACK:Lio/sentry/android/core/K;

    if-ne p4, v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object p3, Lio/sentry/android/core/K;->NONE:Lio/sentry/android/core/K;

    if-ne p4, p3, :cond_1

    const/4 p1, 0x0

    return-object p1

    :cond_1
    iget-object p3, p0, Lio/sentry/android/core/L;->b:Lio/sentry/android/core/SentryAndroidOptions;

    const-string p4, ".options-cache"

    invoke-static {p3, p4, p1, p2}, Lio/sentry/cache/a;->c(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_2
    :goto_0
    return-object p3
.end method

.method public final b(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;Lio/sentry/android/core/K;)Ljava/lang/Object;
    .locals 2

    sget-object v0, Lio/sentry/android/core/K;->CURRENT:Lio/sentry/android/core/K;

    if-ne p4, v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, Lio/sentry/android/core/K;->NONE:Lio/sentry/android/core/K;

    if-ne p4, v0, :cond_1

    const/4 p1, 0x0

    return-object p1

    :cond_1
    iget-object v0, p0, Lio/sentry/android/core/L;->b:Lio/sentry/android/core/SentryAndroidOptions;

    const-string v1, ".options-cache"

    invoke-static {v0, v1, p1, p2}, Lio/sentry/cache/a;->c(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_3

    sget-object p2, Lio/sentry/android/core/K;->PERSISTED:Lio/sentry/android/core/K;

    if-ne p4, p2, :cond_2

    goto :goto_1

    :cond_2
    :goto_0
    return-object p3

    :cond_3
    :goto_1
    return-object p1
.end method

.method public final d(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lio/sentry/android/core/L;->e:Lio/sentry/cache/g;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-virtual {v0, p1, p2, p3}, Lio/sentry/cache/g;->p(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final f(Lio/sentry/k2;)V
    .locals 5

    iget-object v0, p1, Lio/sentry/Y1;->f:Ljava/lang/String;

    iget-object p1, p1, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    if-eqz v0, :cond_1

    :try_start_0
    invoke-virtual {p1}, Lio/sentry/protocol/e;->e()Lio/sentry/protocol/a;

    move-result-object v1

    if-nez v1, :cond_0

    new-instance v1, Lio/sentry/protocol/a;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    :cond_0
    const/16 v2, 0x40

    invoke-virtual {v0, v2}, Ljava/lang/String;->indexOf(I)I

    move-result v2

    add-int/lit8 v2, v2, 0x1

    const/16 v3, 0x2b

    invoke-virtual {v0, v3}, Ljava/lang/String;->indexOf(I)I

    move-result v4

    invoke-virtual {v0, v2, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v3}, Ljava/lang/String;->indexOf(I)I

    move-result v3

    add-int/lit8 v3, v3, 0x1

    invoke-virtual {v0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v3

    iput-object v2, v1, Lio/sentry/protocol/a;->f:Ljava/lang/String;

    iput-object v3, v1, Lio/sentry/protocol/a;->g:Ljava/lang/String;

    invoke-virtual {p1, v1}, Lio/sentry/protocol/e;->o(Lio/sentry/protocol/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    iget-object p1, p0, Lio/sentry/android/core/L;->b:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v2, "Failed to parse release from scope cache: %s"

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1, v1, v2, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public final g(Lio/sentry/k2;Lio/sentry/L;)Lio/sentry/k2;
    .locals 42

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    const-string v0, "sentry:typeCheckHint"

    move-object/from16 v3, p2

    invoke-virtual {v3, v0}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    instance-of v0, v3, Lio/sentry/hints/b;

    const/4 v4, 0x0

    iget-object v5, v1, Lio/sentry/android/core/L;->b:Lio/sentry/android/core/SentryAndroidOptions;

    if-nez v0, :cond_0

    invoke-virtual {v5}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v5, "The event is not Backfillable, but has been passed to BackfillingEventProcessor, skipping."

    new-array v4, v4, [Ljava/lang/Object;

    invoke-interface {v0, v3, v5, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v2

    :cond_0
    move-object v6, v3

    check-cast v6, Lio/sentry/hints/b;

    iget-object v0, v1, Lio/sentry/android/core/L;->f:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lio/sentry/android/core/J;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v9, v3, Lio/sentry/hints/a;

    if-eqz v9, :cond_1

    goto :goto_0

    :cond_2
    const/4 v7, 0x0

    :goto_0
    const-string v9, "anr_background"

    const-string v10, "main"

    const-string v11, "ANR"

    if-eqz v7, :cond_c

    move-object v0, v3

    check-cast v0, Lio/sentry/hints/b;

    instance-of v13, v0, Lio/sentry/hints/a;

    if-eqz v13, :cond_3

    check-cast v0, Lio/sentry/hints/a;

    invoke-interface {v0}, Lio/sentry/hints/a;->e()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v9, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_1

    :cond_3
    move v0, v4

    :goto_1
    iget-object v13, v7, Lio/sentry/android/core/J;->a:Lio/sentry/android/core/L;

    iget-object v14, v2, Lio/sentry/Y1;->h:Ljava/lang/String;

    if-nez v14, :cond_4

    const-string v14, "java"

    iput-object v14, v2, Lio/sentry/Y1;->h:Ljava/lang/String;

    :cond_4
    invoke-virtual {v2}, Lio/sentry/k2;->d()Ljava/util/ArrayList;

    move-result-object v14

    if-eqz v14, :cond_5

    goto/16 :goto_6

    :cond_5
    new-instance v14, Lio/sentry/protocol/o;

    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    invoke-interface {v6}, Lio/sentry/hints/b;->a()Z

    move-result v15

    if-nez v15, :cond_6

    const-string v15, "HistoricalAppExitInfo"

    iput-object v15, v14, Lio/sentry/protocol/o;->a:Ljava/lang/String;

    goto :goto_2

    :cond_6
    const-string v15, "AppExitInfo"

    iput-object v15, v14, Lio/sentry/protocol/o;->a:Ljava/lang/String;

    :goto_2
    if-eqz v0, :cond_7

    const-string v0, "Background ANR"

    goto :goto_3

    :cond_7
    move-object v0, v11

    :goto_3
    new-instance v15, Lio/sentry/android/core/ApplicationNotResponding;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v8

    invoke-direct {v15, v0, v8}, Lio/sentry/android/core/ApplicationNotResponding;-><init>(Ljava/lang/String;Ljava/lang/Thread;)V

    invoke-virtual {v2}, Lio/sentry/k2;->e()Ljava/util/ArrayList;

    move-result-object v0

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_9

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lio/sentry/protocol/E;

    iget-object v12, v8, Lio/sentry/protocol/E;->c:Ljava/lang/String;

    if-eqz v12, :cond_8

    invoke-virtual {v12, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_8

    goto :goto_4

    :cond_9
    const/4 v8, 0x0

    :goto_4
    if-nez v8, :cond_a

    new-instance v8, Lio/sentry/protocol/E;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/sentry/protocol/C;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, v8, Lio/sentry/protocol/E;->i:Lio/sentry/protocol/C;

    :cond_a
    iget-object v0, v13, Lio/sentry/android/core/L;->d:Lio/sentry/l2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v8, Lio/sentry/protocol/E;->i:Lio/sentry/protocol/C;

    if-nez v0, :cond_b

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(I)V

    goto :goto_5

    :cond_b
    new-instance v12, Ljava/util/ArrayList;

    const/4 v13, 0x1

    invoke-direct {v12, v13}, Ljava/util/ArrayList;-><init>(I)V

    iget-object v8, v8, Lio/sentry/protocol/E;->a:Ljava/lang/Long;

    iget-object v0, v0, Lio/sentry/protocol/C;->a:Ljava/util/List;

    invoke-static {v15, v14, v8, v0, v13}, Lio/sentry/l2;->c(Ljava/lang/Throwable;Lio/sentry/protocol/o;Ljava/lang/Long;Ljava/util/List;Z)Lio/sentry/protocol/v;

    move-result-object v0

    invoke-virtual {v12, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object v0, v12

    :goto_5
    new-instance v8, Lio/sentry/J0;

    invoke-direct {v8, v0}, Lio/sentry/J0;-><init>(Ljava/util/List;)V

    iput-object v8, v2, Lio/sentry/k2;->t:Lio/sentry/J0;

    :cond_c
    :goto_6
    iget-object v8, v2, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    invoke-virtual {v8}, Lio/sentry/protocol/e;->h()Lio/sentry/protocol/q;

    move-result-object v0

    iget-object v12, v1, Lio/sentry/android/core/L;->a:Landroid/content/Context;

    invoke-static {v12, v5}, Lio/sentry/android/core/Y;->c(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/Y;

    move-result-object v13

    iget-object v13, v13, Lio/sentry/android/core/Y;->g:Lio/sentry/protocol/q;

    invoke-virtual {v8, v13}, Lio/sentry/protocol/e;->t(Lio/sentry/protocol/q;)V

    if-eqz v0, :cond_e

    iget-object v13, v0, Lio/sentry/protocol/q;->a:Ljava/lang/String;

    if-eqz v13, :cond_d

    invoke-virtual {v13}, Ljava/lang/String;->isEmpty()Z

    move-result v14

    if-nez v14, :cond_d

    new-instance v14, Ljava/lang/StringBuilder;

    const-string v15, "os_"

    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v13}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v13

    sget-object v15, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v13, v15}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    goto :goto_7

    :cond_d
    const-string v13, "os_1"

    :goto_7
    invoke-virtual {v8, v0, v13}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    :cond_e
    invoke-virtual {v8}, Lio/sentry/protocol/e;->f()Lio/sentry/protocol/h;

    move-result-object v0

    const-string v13, "Error getting installationId."

    iget-object v14, v1, Lio/sentry/android/core/L;->c:Lio/sentry/android/core/T;

    if-nez v0, :cond_13

    new-instance v15, Lio/sentry/protocol/h;

    invoke-direct {v15}, Ljava/lang/Object;-><init>()V

    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    iput-object v0, v15, Lio/sentry/protocol/h;->b:Ljava/lang/String;

    sget-object v0, Landroid/os/Build;->BRAND:Ljava/lang/String;

    iput-object v0, v15, Lio/sentry/protocol/h;->c:Ljava/lang/String;

    invoke-virtual {v5}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    invoke-static {v0}, Lio/sentry/android/core/S;->l(Lio/sentry/ILogger;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, v15, Lio/sentry/protocol/h;->d:Ljava/lang/String;

    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    iput-object v0, v15, Lio/sentry/protocol/h;->e:Ljava/lang/String;

    sget-object v0, Landroid/os/Build;->ID:Ljava/lang/String;

    iput-object v0, v15, Lio/sentry/protocol/h;->f:Ljava/lang/String;

    sget-object v0, Landroid/os/Build;->SUPPORTED_ABIS:[Ljava/lang/String;

    iput-object v0, v15, Lio/sentry/protocol/h;->g:[Ljava/lang/String;

    invoke-virtual {v5}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    invoke-static {v12, v0}, Lio/sentry/android/core/S;->m(Landroid/content/Context;Lio/sentry/ILogger;)Landroid/app/ActivityManager$MemoryInfo;

    move-result-object v0

    move-object/from16 v17, v5

    if-eqz v0, :cond_f

    iget-wide v4, v0, Landroid/app/ActivityManager$MemoryInfo;->totalMem:J

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, v15, Lio/sentry/protocol/h;->m:Ljava/lang/Long;

    :cond_f
    invoke-virtual {v14}, Lio/sentry/android/core/T;->b()Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, v15, Lio/sentry/protocol/h;->l:Ljava/lang/Boolean;

    invoke-virtual/range {v17 .. v17}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    :try_start_0
    invoke-virtual {v12}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object/from16 v19, v3

    goto :goto_8

    :catchall_0
    move-exception v0

    sget-object v5, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    move-object/from16 v19, v3

    const-string v3, "Error getting DisplayMetrics."

    invoke-interface {v4, v5, v3, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v0, 0x0

    :goto_8
    if-eqz v0, :cond_10

    iget v3, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v15, Lio/sentry/protocol/h;->u:Ljava/lang/Integer;

    iget v3, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v15, Lio/sentry/protocol/h;->v:Ljava/lang/Integer;

    iget v3, v0, Landroid/util/DisplayMetrics;->density:F

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    iput-object v3, v15, Lio/sentry/protocol/h;->w:Ljava/lang/Float;

    iget v0, v0, Landroid/util/DisplayMetrics;->densityDpi:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, v15, Lio/sentry/protocol/h;->x:Ljava/lang/Integer;

    :cond_10
    iget-object v0, v15, Lio/sentry/protocol/h;->A:Ljava/lang/String;

    if-nez v0, :cond_11

    :try_start_1
    invoke-static {v12}, Lio/sentry/android/core/e0;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_9

    :catchall_1
    move-exception v0

    invoke-virtual/range {v17 .. v17}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v3, v4, v13, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v0, 0x0

    :goto_9
    iput-object v0, v15, Lio/sentry/protocol/h;->A:Ljava/lang/String;

    :cond_11
    sget-object v0, Lio/sentry/android/core/internal/util/f;->c:Lio/sentry/android/core/internal/util/f;

    invoke-virtual {v0}, Lio/sentry/android/core/internal/util/f;->a()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_12

    invoke-static {v0}, Ljava/util/Collections;->max(Ljava/util/Collection;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->doubleValue()D

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    iput-object v3, v15, Lio/sentry/protocol/h;->F:Ljava/lang/Double;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, v15, Lio/sentry/protocol/h;->E:Ljava/lang/Integer;

    :cond_12
    invoke-virtual {v8, v15}, Lio/sentry/protocol/e;->q(Lio/sentry/protocol/h;)V

    goto :goto_a

    :cond_13
    move-object/from16 v19, v3

    move-object/from16 v17, v5

    :goto_a
    instance-of v0, v6, Lio/sentry/hints/a;

    if-eqz v0, :cond_14

    move-object v0, v6

    check-cast v0, Lio/sentry/hints/a;

    invoke-interface {v0}, Lio/sentry/hints/a;->b()Ljava/lang/Long;

    move-result-object v0

    :goto_b
    move-object v3, v0

    goto :goto_c

    :cond_14
    instance-of v0, v6, Lio/sentry/hints/g;

    if-eqz v0, :cond_15

    move-object v0, v6

    check-cast v0, Lio/sentry/hints/g;

    check-cast v0, Lio/sentry/android/core/R0;

    iget-wide v3, v0, Lio/sentry/android/core/R0;->d:J

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    goto :goto_b

    :cond_15
    const/4 v3, 0x0

    :goto_c
    const-string v0, ".options-cache"

    const-string v4, "app-last-update-time.json"

    const-class v5, Ljava/lang/String;

    move-object/from16 v15, v17

    invoke-static {v15, v0, v4, v5}, Lio/sentry/cache/a;->c(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_16

    move-object/from16 v17, v3

    move-object/from16 v22, v6

    move-object/from16 v21, v10

    move-object/from16 v20, v11

    :goto_d
    const/4 v0, 0x0

    goto :goto_e

    :cond_16
    :try_start_2
    invoke-static {v0}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v0
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_0

    move-object/from16 v17, v3

    move-object/from16 v22, v6

    move-object/from16 v21, v10

    move-object/from16 v20, v11

    goto :goto_e

    :catch_0
    move-exception v0

    invoke-virtual {v15}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    move-object/from16 v17, v3

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    move-object/from16 v20, v11

    const-string v11, "Failed to read options cache generation."

    move-object/from16 v22, v6

    move-object/from16 v21, v10

    const/4 v10, 0x0

    new-array v6, v10, [Ljava/lang/Object;

    invoke-interface {v4, v3, v0, v11, v6}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_d

    :goto_e
    invoke-static {v12, v14}, Lio/sentry/android/core/S;->o(Landroid/content/Context;Lio/sentry/android/core/T;)Landroid/content/pm/PackageInfo;

    move-result-object v3

    const-wide/16 v10, 0x0

    if-nez v3, :cond_17

    move-wide v3, v10

    goto :goto_f

    :cond_17
    iget-wide v3, v3, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    :goto_f
    if-eqz v17, :cond_19

    cmp-long v6, v3, v10

    if-lez v6, :cond_19

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Long;->longValue()J

    move-result-wide v23

    cmp-long v6, v3, v23

    if-gtz v6, :cond_19

    if-eqz v0, :cond_18

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v10

    cmp-long v0, v10, v3

    if-nez v0, :cond_18

    sget-object v0, Lio/sentry/android/core/K;->PERSISTED_WITH_CURRENT_FALLBACK:Lio/sentry/android/core/K;

    goto :goto_10

    :cond_18
    sget-object v0, Lio/sentry/android/core/K;->CURRENT:Lio/sentry/android/core/K;

    :goto_10
    move-object v3, v0

    goto :goto_11

    :cond_19
    if-nez v0, :cond_1a

    sget-object v0, Lio/sentry/android/core/K;->PERSISTED:Lio/sentry/android/core/K;

    goto :goto_10

    :cond_1a
    if-eqz v17, :cond_1b

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    cmp-long v3, v3, v10

    if-lez v3, :cond_1b

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Long;->longValue()J

    move-result-wide v10

    cmp-long v0, v3, v10

    if-gtz v0, :cond_1b

    sget-object v0, Lio/sentry/android/core/K;->PERSISTED:Lio/sentry/android/core/K;

    goto :goto_10

    :cond_1b
    sget-object v0, Lio/sentry/android/core/K;->NONE:Lio/sentry/android/core/K;

    goto :goto_10

    :goto_11
    invoke-interface/range {v22 .. v22}, Lio/sentry/hints/b;->a()Z

    move-result v0

    const-string v4, "environment.json"

    const-string v6, "release.json"

    if-nez v0, :cond_1e

    iget-object v0, v2, Lio/sentry/Y1;->f:Ljava/lang/String;

    if-nez v0, :cond_1c

    invoke-virtual {v15}, Lio/sentry/U2;->getRelease()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v6, v5, v0, v3}, Lio/sentry/android/core/L;->b(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;Lio/sentry/android/core/K;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iput-object v0, v2, Lio/sentry/Y1;->f:Ljava/lang/String;

    :cond_1c
    iget-object v0, v2, Lio/sentry/Y1;->g:Ljava/lang/String;

    if-nez v0, :cond_1d

    invoke-virtual {v15}, Lio/sentry/U2;->getEnvironment()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v4, v5, v0, v3}, Lio/sentry/android/core/L;->b(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;Lio/sentry/android/core/K;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iput-object v0, v2, Lio/sentry/Y1;->g:Ljava/lang/String;

    :cond_1d
    invoke-virtual {v1, v2, v3}, Lio/sentry/android/core/L;->i(Lio/sentry/k2;Lio/sentry/android/core/K;)V

    invoke-virtual/range {p0 .. p1}, Lio/sentry/android/core/L;->f(Lio/sentry/k2;)V

    invoke-virtual {v15}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v4, "The event is Backfillable, but should not be enriched, skipping."

    const/4 v10, 0x0

    new-array v5, v10, [Ljava/lang/Object;

    invoke-interface {v0, v3, v4, v5}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v2

    :cond_1e
    iget-object v0, v2, Lio/sentry/Y1;->d:Lio/sentry/protocol/r;

    if-nez v0, :cond_1f

    const-string v0, "request.json"

    const-class v10, Lio/sentry/protocol/r;

    invoke-virtual {v1, v15, v0, v10}, Lio/sentry/android/core/L;->d(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/protocol/r;

    iput-object v0, v2, Lio/sentry/Y1;->d:Lio/sentry/protocol/r;

    :cond_1f
    iget-object v0, v2, Lio/sentry/Y1;->i:Lio/sentry/protocol/I;

    if-nez v0, :cond_20

    const-string v0, "user.json"

    const-class v10, Lio/sentry/protocol/I;

    invoke-virtual {v1, v15, v0, v10}, Lio/sentry/android/core/L;->d(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/protocol/I;

    iput-object v0, v2, Lio/sentry/Y1;->i:Lio/sentry/protocol/I;

    :cond_20
    const-string v10, "tags.json"

    const-class v11, Ljava/util/Map;

    invoke-virtual {v1, v15, v10, v11}, Lio/sentry/android/core/L;->d(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    if-nez v0, :cond_21

    move-object/from16 v17, v7

    goto :goto_13

    :cond_21
    move-object/from16 v17, v7

    iget-object v7, v2, Lio/sentry/Y1;->e:Ljava/util/AbstractMap;

    if-nez v7, :cond_22

    new-instance v7, Ljava/util/HashMap;

    invoke-direct {v7, v0}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    invoke-virtual {v2, v7}, Lio/sentry/Y1;->c(Ljava/util/Map;)V

    goto :goto_13

    :cond_22
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_12
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_24

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/Map$Entry;

    move-object/from16 v23, v0

    iget-object v0, v2, Lio/sentry/Y1;->e:Ljava/util/AbstractMap;

    move-object/from16 v24, v7

    invoke-interface/range {v24 .. v24}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    invoke-interface {v0, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_23

    invoke-interface/range {v24 .. v24}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-interface/range {v24 .. v24}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v2, v0, v7}, Lio/sentry/Y1;->b(Ljava/lang/String;Ljava/lang/String;)V

    :cond_23
    move-object/from16 v0, v23

    goto :goto_12

    :cond_24
    :goto_13
    iget-object v0, v2, Lio/sentry/Y1;->m:Ljava/util/List;

    const-class v7, Ljava/util/List;

    if-eqz v0, :cond_25

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_25

    goto :goto_14

    :cond_25
    const-string v0, "breadcrumbs.json"

    invoke-virtual {v1, v15, v0, v7}, Lio/sentry/android/core/L;->d(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_26

    :goto_14
    move-object/from16 v23, v9

    goto :goto_15

    :cond_26
    move-object/from16 v23, v9

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v9, v2, Lio/sentry/Y1;->m:Ljava/util/List;

    :goto_15
    const-string v0, "extras.json"

    invoke-virtual {v1, v15, v0, v11}, Lio/sentry/android/core/L;->d(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    if-nez v0, :cond_27

    goto :goto_16

    :cond_27
    iget-object v9, v2, Lio/sentry/Y1;->o:Ljava/util/AbstractMap;

    if-nez v9, :cond_29

    new-instance v9, Ljava/util/HashMap;

    invoke-direct {v9, v0}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0, v9}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    iput-object v0, v2, Lio/sentry/Y1;->o:Ljava/util/AbstractMap;

    :cond_28
    :goto_16
    move-object/from16 v26, v13

    goto :goto_19

    :cond_29
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_17
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_28

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/Map$Entry;

    move-object/from16 v24, v0

    iget-object v0, v2, Lio/sentry/Y1;->o:Ljava/util/AbstractMap;

    move-object/from16 v25, v9

    invoke-interface/range {v25 .. v25}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v9

    invoke-interface {v0, v9}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2a

    iget-object v0, v2, Lio/sentry/Y1;->o:Ljava/util/AbstractMap;

    invoke-interface/range {v25 .. v25}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    move-object/from16 v26, v13

    invoke-interface/range {v25 .. v25}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v13

    invoke-interface {v0, v9, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_18

    :cond_2a
    move-object/from16 v26, v13

    :goto_18
    move-object/from16 v0, v24

    move-object/from16 v13, v26

    goto :goto_17

    :goto_19
    const-string v0, "contexts.json"

    const-class v9, Lio/sentry/protocol/e;

    invoke-virtual {v1, v15, v0, v9}, Lio/sentry/android/core/L;->d(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/protocol/e;

    if-nez v0, :cond_2b

    goto :goto_1c

    :cond_2b
    new-instance v9, Lio/sentry/protocol/e;

    invoke-direct {v9, v0}, Lio/sentry/protocol/e;-><init>(Lio/sentry/protocol/e;)V

    iget-object v0, v9, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_2e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/Map$Entry;

    invoke-interface {v9}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v13

    move-object/from16 v24, v0

    const-string v0, "trace"

    move-object/from16 v25, v9

    invoke-interface/range {v25 .. v25}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2d

    instance-of v0, v13, Lio/sentry/h3;

    if-eqz v0, :cond_2d

    :cond_2c
    :goto_1b
    move-object/from16 v0, v24

    goto :goto_1a

    :cond_2d
    invoke-interface/range {v25 .. v25}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v8, v0}, Lio/sentry/protocol/e;->b(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2c

    invoke-interface/range {v25 .. v25}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v8, v13, v0}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    goto :goto_1b

    :cond_2e
    :goto_1c
    const-string v0, "transaction.json"

    invoke-virtual {v1, v15, v0, v5}, Lio/sentry/android/core/L;->d(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iget-object v9, v2, Lio/sentry/k2;->v:Ljava/lang/String;

    if-nez v9, :cond_2f

    iput-object v0, v2, Lio/sentry/k2;->v:Ljava/lang/String;

    :cond_2f
    const-string v0, "fingerprint.json"

    invoke-virtual {v1, v15, v0, v7}, Lio/sentry/android/core/L;->d(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    iget-object v7, v2, Lio/sentry/k2;->w:Ljava/util/List;

    if-nez v7, :cond_31

    if-eqz v0, :cond_30

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    goto :goto_1d

    :cond_30
    const/4 v7, 0x0

    :goto_1d
    iput-object v7, v2, Lio/sentry/k2;->w:Ljava/util/List;

    :cond_31
    const-string v0, "level.json"

    const-class v7, Lio/sentry/t2;

    invoke-virtual {v1, v15, v0, v7}, Lio/sentry/android/core/L;->d(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/t2;

    iget-object v7, v2, Lio/sentry/k2;->u:Lio/sentry/t2;

    if-nez v7, :cond_32

    iput-object v0, v2, Lio/sentry/k2;->u:Lio/sentry/t2;

    :cond_32
    const-string v0, "trace.json"

    const-class v7, Lio/sentry/h3;

    invoke-virtual {v1, v15, v0, v7}, Lio/sentry/android/core/L;->d(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/h3;

    invoke-virtual {v8}, Lio/sentry/protocol/e;->j()Lio/sentry/h3;

    move-result-object v7

    if-nez v7, :cond_33

    if-eqz v0, :cond_33

    invoke-virtual {v8, v0}, Lio/sentry/protocol/e;->x(Lio/sentry/h3;)V

    :cond_33
    const-string v0, "replay.json"

    invoke-virtual {v1, v15, v0, v5}, Lio/sentry/android/core/L;->d(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v15}, Lio/sentry/U2;->getCacheDirPath()Ljava/lang/String;

    move-result-object v9

    if-nez v9, :cond_34

    move-object/from16 v24, v10

    move-object/from16 v25, v11

    goto/16 :goto_23

    :cond_34
    new-instance v13, Ljava/io/File;

    move-object/from16 v24, v10

    const-string v10, "replay_"

    move-object/from16 v25, v11

    invoke-static {v10, v7}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-direct {v13, v9, v11}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v13}, Ljava/io/File;->exists()Z

    move-result v11

    if-nez v11, :cond_3c

    invoke-virtual {v15}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v7

    iget-object v7, v7, Lio/sentry/Y2;->g:Ljava/lang/Double;

    if-nez v7, :cond_35

    const/4 v7, 0x0

    goto :goto_1e

    :cond_35
    invoke-virtual {v7}, Ljava/lang/Double;->toString()Ljava/lang/String;

    move-result-object v7

    :goto_1e
    const-string v11, "replay-error-sample-rate.json"

    invoke-virtual {v1, v11, v5, v7, v3}, Lio/sentry/android/core/L;->b(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;Lio/sentry/android/core/K;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    if-nez v7, :cond_36

    goto/16 :goto_23

    :cond_36
    :try_start_3
    invoke-static {v7}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v27

    invoke-static {}, Lio/sentry/util/o;->a()Lio/sentry/util/l;

    move-result-object v7

    invoke-virtual {v7}, Lio/sentry/util/l;->c()D

    move-result-wide v29

    cmpg-double v7, v27, v29

    if-gez v7, :cond_37

    invoke-virtual {v15}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v7, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v9, "Not capturing replay for ANR %s due to not being sampled."

    iget-object v10, v2, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    filled-new-array {v10}, [Ljava/lang/Object;

    move-result-object v10

    invoke-interface {v0, v7, v9, v10}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto/16 :goto_23

    :catchall_2
    move-exception v0

    goto :goto_21

    :cond_37
    new-instance v7, Ljava/io/File;

    invoke-direct {v7, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v7

    if-eqz v7, :cond_3b

    array-length v9, v7

    const-wide/high16 v27, -0x8000000000000000L

    const/4 v11, 0x0

    const/4 v13, 0x0

    :goto_1f
    if-ge v13, v9, :cond_3a

    aget-object v29, v7, v13

    invoke-virtual/range {v29 .. v29}, Ljava/io/File;->isDirectory()Z

    move-result v30

    if-eqz v30, :cond_38

    move-object/from16 v30, v7

    invoke-virtual/range {v29 .. v29}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_39

    invoke-virtual/range {v29 .. v29}, Ljava/io/File;->lastModified()J

    move-result-wide v31

    cmp-long v7, v31, v27

    if-lez v7, :cond_39

    invoke-virtual/range {v29 .. v29}, Ljava/io/File;->lastModified()J

    move-result-wide v31

    iget-object v7, v2, Lio/sentry/k2;->p:Ljava/util/Date;

    invoke-virtual {v7}, Ljava/util/Date;->getTime()J

    move-result-wide v33

    cmp-long v7, v31, v33

    if-gtz v7, :cond_39

    invoke-virtual/range {v29 .. v29}, Ljava/io/File;->lastModified()J

    move-result-wide v27

    invoke-virtual/range {v29 .. v29}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v7

    const/4 v11, 0x7

    invoke-virtual {v7, v11}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v11

    goto :goto_20

    :cond_38
    move-object/from16 v30, v7

    :cond_39
    :goto_20
    add-int/lit8 v13, v13, 0x1

    move-object/from16 v7, v30

    goto :goto_1f

    :cond_3a
    move-object v7, v11

    goto :goto_22

    :cond_3b
    const/4 v7, 0x0

    goto :goto_22

    :goto_21
    invoke-virtual {v15}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v7

    sget-object v9, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v10, "Error parsing replay sample rate."

    invoke-interface {v7, v9, v10, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_23

    :cond_3c
    :goto_22
    if-nez v7, :cond_3d

    goto :goto_23

    :cond_3d
    sget-object v9, Lio/sentry/cache/g;->f:Ljava/nio/charset/Charset;

    const-string v9, ".scope-cache"

    invoke-static {v15, v7, v9, v0}, Lio/sentry/cache/a;->d(Lio/sentry/U2;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "replay_id"

    invoke-virtual {v8, v7, v0}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    :goto_23
    iget-object v0, v2, Lio/sentry/Y1;->f:Ljava/lang/String;

    if-nez v0, :cond_3e

    invoke-virtual {v15}, Lio/sentry/U2;->getRelease()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v6, v5, v0, v3}, Lio/sentry/android/core/L;->b(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;Lio/sentry/android/core/K;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iput-object v0, v2, Lio/sentry/Y1;->f:Ljava/lang/String;

    :cond_3e
    iget-object v0, v2, Lio/sentry/Y1;->g:Ljava/lang/String;

    if-nez v0, :cond_3f

    invoke-virtual {v15}, Lio/sentry/U2;->getEnvironment()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v4, v5, v0, v3}, Lio/sentry/android/core/L;->b(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;Lio/sentry/android/core/K;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iput-object v0, v2, Lio/sentry/Y1;->g:Ljava/lang/String;

    :cond_3f
    invoke-virtual {v1, v2, v3}, Lio/sentry/android/core/L;->i(Lio/sentry/k2;Lio/sentry/android/core/K;)V

    iget-object v0, v2, Lio/sentry/Y1;->n:Lio/sentry/protocol/f;

    if-nez v0, :cond_40

    new-instance v0, Lio/sentry/protocol/f;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    :cond_40
    iget-object v4, v0, Lio/sentry/protocol/f;->b:Ljava/util/List;

    if-nez v4, :cond_41

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0, v4}, Lio/sentry/protocol/f;->b(Ljava/util/List;)V

    :cond_41
    iget-object v4, v0, Lio/sentry/protocol/f;->b:Ljava/util/List;

    const-string v6, "proguard"

    const-string v7, "proguard-uuid.json"

    if-eqz v4, :cond_43

    invoke-virtual {v15}, Lio/sentry/U2;->getProguardUuid()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v1, v7, v5, v9, v3}, Lio/sentry/android/core/L;->a(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;Lio/sentry/android/core/K;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    if-eqz v9, :cond_42

    new-instance v10, Lio/sentry/protocol/DebugImage;

    invoke-direct {v10}, Lio/sentry/protocol/DebugImage;-><init>()V

    invoke-virtual {v10, v6}, Lio/sentry/protocol/DebugImage;->setType(Ljava/lang/String;)V

    invoke-virtual {v10, v9}, Lio/sentry/protocol/DebugImage;->setUuid(Ljava/lang/String;)V

    invoke-interface {v4, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_42
    iput-object v0, v2, Lio/sentry/Y1;->n:Lio/sentry/protocol/f;

    :cond_43
    iget-object v0, v2, Lio/sentry/Y1;->c:Lio/sentry/protocol/u;

    if-nez v0, :cond_44

    const-class v0, Lio/sentry/protocol/u;

    invoke-virtual {v15}, Lio/sentry/U2;->getSdkVersion()Lio/sentry/protocol/u;

    move-result-object v4

    const-string v9, "sdk-version.json"

    invoke-virtual {v1, v9, v0, v4, v3}, Lio/sentry/android/core/L;->a(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;Lio/sentry/android/core/K;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/protocol/u;

    iput-object v0, v2, Lio/sentry/Y1;->c:Lio/sentry/protocol/u;

    :cond_44
    invoke-virtual {v8}, Lio/sentry/protocol/e;->e()Lio/sentry/protocol/a;

    move-result-object v0

    if-nez v0, :cond_45

    new-instance v0, Lio/sentry/protocol/a;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    :cond_45
    move-object v4, v0

    sget-object v0, Lio/sentry/android/core/S;->c:Lvy2;

    invoke-virtual {v0, v12}, Lvy2;->g(Landroid/content/Context;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iput-object v0, v4, Lio/sentry/protocol/a;->e:Ljava/lang/String;

    invoke-static {v12, v14}, Lio/sentry/android/core/S;->o(Landroid/content/Context;Lio/sentry/android/core/T;)Landroid/content/pm/PackageInfo;

    move-result-object v0

    if-eqz v0, :cond_46

    iget-object v0, v0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    iput-object v0, v4, Lio/sentry/protocol/a;->a:Ljava/lang/String;

    :cond_46
    :try_start_4
    invoke-static {v12, v15}, Lio/sentry/android/core/Y;->c(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/Y;

    move-result-object v0

    iget-object v0, v0, Lio/sentry/android/core/Y;->f:LOp;

    if-eqz v0, :cond_47

    iget-boolean v9, v0, LOp;->b:Z

    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v9

    iput-object v9, v4, Lio/sentry/protocol/a;->l:Ljava/lang/Boolean;

    iget-object v0, v0, LOp;->c:Ljava/lang/Object;

    check-cast v0, [Ljava/lang/String;

    if-eqz v0, :cond_47

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iput-object v0, v4, Lio/sentry/protocol/a;->m:Ljava/util/List;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    goto :goto_24

    :catchall_3
    move-exception v0

    invoke-virtual {v15}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v9

    sget-object v10, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v11, "Error getting split apks info."

    invoke-interface {v9, v10, v11, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_47
    :goto_24
    invoke-virtual {v8, v4}, Lio/sentry/protocol/e;->o(Lio/sentry/protocol/a;)V

    invoke-virtual/range {p0 .. p1}, Lio/sentry/android/core/L;->f(Lio/sentry/k2;)V

    invoke-virtual {v15}, Lio/sentry/U2;->getTags()Ljava/util/Map;

    move-result-object v0

    move-object/from16 v4, v24

    move-object/from16 v9, v25

    invoke-virtual {v1, v4, v9, v0, v3}, Lio/sentry/android/core/L;->b(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;Lio/sentry/android/core/K;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    if-nez v0, :cond_48

    goto :goto_26

    :cond_48
    iget-object v4, v2, Lio/sentry/Y1;->e:Ljava/util/AbstractMap;

    if-nez v4, :cond_49

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4, v0}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    invoke-virtual {v2, v4}, Lio/sentry/Y1;->c(Ljava/util/Map;)V

    goto :goto_26

    :cond_49
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4a
    :goto_25
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4b

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    iget-object v9, v2, Lio/sentry/Y1;->e:Ljava/util/AbstractMap;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v10

    invoke-interface {v9, v10}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_4a

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v2, v9, v4}, Lio/sentry/Y1;->b(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_25

    :cond_4b
    :goto_26
    iget-object v0, v2, Lio/sentry/Y1;->i:Lio/sentry/protocol/I;

    if-nez v0, :cond_4c

    new-instance v0, Lio/sentry/protocol/I;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, v2, Lio/sentry/Y1;->i:Lio/sentry/protocol/I;

    :cond_4c
    move-object v4, v0

    iget-object v0, v4, Lio/sentry/protocol/I;->b:Ljava/lang/String;

    if-nez v0, :cond_4d

    :try_start_5
    invoke-static {v12}, Lio/sentry/android/core/e0;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    goto :goto_27

    :catchall_4
    move-exception v0

    invoke-virtual {v15}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v9

    sget-object v10, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    move-object/from16 v11, v26

    invoke-interface {v9, v10, v11, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v0, 0x0

    :goto_27
    iput-object v0, v4, Lio/sentry/protocol/I;->b:Ljava/lang/String;

    :cond_4d
    iget-object v0, v4, Lio/sentry/protocol/I;->d:Ljava/lang/String;

    if-nez v0, :cond_4e

    invoke-virtual {v15}, Lio/sentry/U2;->isSendDefaultPii()Z

    move-result v0

    if-eqz v0, :cond_4e

    const-string v0, "{{auto}}"

    iput-object v0, v4, Lio/sentry/protocol/I;->d:Ljava/lang/String;

    :cond_4e
    :try_start_6
    invoke-static {v12, v15}, Lio/sentry/android/core/Y;->c(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/Y;

    move-result-object v0

    iget-object v0, v0, Lio/sentry/android/core/Y;->e:LvJ1;

    if-eqz v0, :cond_50

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    const-string v9, "isSideLoaded"

    iget-boolean v10, v0, LvJ1;->a:Z

    invoke-static {v10}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v4, v9, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v0, LvJ1;->b:Ljava/lang/String;

    if-eqz v0, :cond_4f

    const-string v9, "installerStore"

    invoke-virtual {v4, v9, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4f
    invoke-virtual {v4}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_28
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_50

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v2, v9, v4}, Lio/sentry/Y1;->b(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    goto :goto_28

    :catchall_5
    move-exception v0

    invoke-virtual {v15}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    sget-object v9, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v10, "Error getting side loaded info."

    invoke-interface {v4, v9, v10, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_50
    if-eqz v17, :cond_80

    move-object/from16 v0, v19

    check-cast v0, Lio/sentry/hints/b;

    instance-of v4, v0, Lio/sentry/hints/a;

    if-eqz v4, :cond_51

    check-cast v0, Lio/sentry/hints/a;

    invoke-interface {v0}, Lio/sentry/hints/a;->e()Ljava/lang/String;

    move-result-object v0

    move-object/from16 v4, v23

    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    move v10, v0

    :goto_29
    move-object/from16 v4, v17

    goto :goto_2a

    :cond_51
    const/4 v10, 0x0

    goto :goto_29

    :goto_2a
    iget-object v4, v4, Lio/sentry/android/core/J;->a:Lio/sentry/android/core/L;

    iget-object v9, v4, Lio/sentry/android/core/L;->b:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v9}, Lio/sentry/android/core/SentryAndroidOptions;->isAnrProfilingEnabled()Z

    move-result v0

    if-eqz v0, :cond_72

    const-string v11, "Could not delete ANR profile file"

    if-eqz v10, :cond_52

    goto/16 :goto_45

    :cond_52
    invoke-virtual {v9}, Lio/sentry/U2;->getCacheDirPath()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_53

    goto/16 :goto_45

    :cond_53
    new-instance v12, Ljava/io/File;

    invoke-direct {v12, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    move-object/from16 v13, v22

    instance-of v0, v13, Lio/sentry/hints/a;

    if-nez v0, :cond_54

    goto/16 :goto_45

    :cond_54
    move-object v0, v13

    check-cast v0, Lio/sentry/hints/a;

    invoke-interface {v0}, Lio/sentry/hints/a;->b()Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_55

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    goto :goto_2b

    :cond_55
    iget-object v0, v2, Lio/sentry/k2;->p:Ljava/util/Date;

    if-eqz v0, :cond_72

    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    move-result-wide v13

    :goto_2b
    :try_start_7
    invoke-static {v12}, Lio/sentry/android/core/anr/e;->b(Ljava/io/File;)V

    new-instance v0, Ljava/io/File;

    const-string v15, "anr_profile_old"

    invoke-direct {v0, v12, v15}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_c

    :try_start_8
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v15

    if-eqz v15, :cond_56

    invoke-virtual {v9}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v15

    sget-object v1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_b

    move/from16 v17, v10

    :try_start_9
    const-string v10, "Reading ANR profile"
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_a

    move-object/from16 v22, v8

    move-object/from16 v19, v12

    const/4 v12, 0x0

    :try_start_a
    new-array v8, v12, [Ljava/lang/Object;

    invoke-interface {v15, v1, v10, v8}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    new-instance v1, Lio/sentry/android/core/anr/d;

    invoke-direct {v1, v9, v0}, Lio/sentry/android/core/anr/d;-><init>(Lio/sentry/U2;Ljava/io/File;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_9

    :try_start_b
    new-instance v8, LXU0;

    iget-object v0, v1, Lio/sentry/android/core/anr/d;->a:Lio/sentry/cache/tape/f;

    invoke-virtual {v0}, Lio/sentry/cache/tape/f;->i0()Ljava/util/List;

    move-result-object v0

    invoke-direct {v8, v0}, LXU0;-><init>(Ljava/util/List;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_7

    :try_start_c
    invoke-virtual {v1}, Lio/sentry/android/core/anr/d;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    const/4 v10, 0x0

    goto :goto_31

    :catchall_6
    move-exception v0

    goto :goto_32

    :goto_2c
    move-object v8, v0

    goto :goto_2d

    :catchall_7
    move-exception v0

    goto :goto_2c

    :goto_2d
    :try_start_d
    invoke-virtual {v1}, Lio/sentry/android/core/anr/d;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_8

    goto :goto_2e

    :catchall_8
    move-exception v0

    :try_start_e
    invoke-virtual {v8, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2e
    throw v8

    :catchall_9
    move-exception v0

    :goto_2f
    const/4 v8, 0x0

    goto :goto_32

    :catchall_a
    move-exception v0

    move-object/from16 v22, v8

    :goto_30
    move-object/from16 v19, v12

    goto :goto_2f

    :catchall_b
    move-exception v0

    move-object/from16 v22, v8

    move/from16 v17, v10

    goto :goto_30

    :cond_56
    move-object/from16 v22, v8

    move/from16 v17, v10

    move-object/from16 v19, v12

    invoke-virtual {v9}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v8, "No ANR profile file found"

    const/4 v10, 0x0

    new-array v12, v10, [Ljava/lang/Object;

    invoke-interface {v0, v1, v8, v12}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    const/4 v8, 0x0

    :goto_31
    invoke-static/range {v19 .. v19}, Lio/sentry/android/core/anr/e;->a(Ljava/io/File;)Z

    move-result v0

    if-nez v0, :cond_57

    invoke-virtual {v9}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    new-array v12, v10, [Ljava/lang/Object;

    invoke-interface {v0, v1, v11, v12}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_33

    :catchall_c
    move-exception v0

    move-object/from16 v22, v8

    move/from16 v17, v10

    goto :goto_30

    :goto_32
    :try_start_f
    invoke-virtual {v9}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v10, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v12, "Could not retrieve ANR profile"

    invoke-interface {v1, v10, v12, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_d

    invoke-static/range {v19 .. v19}, Lio/sentry/android/core/anr/e;->a(Ljava/io/File;)Z

    move-result v0

    if-nez v0, :cond_57

    invoke-virtual {v9}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    const/4 v12, 0x0

    new-array v1, v12, [Ljava/lang/Object;

    invoke-interface {v0, v10, v11, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_57
    :goto_33
    if-nez v8, :cond_58

    move-object v1, v2

    move-object/from16 v32, v9

    :goto_34
    move-object/from16 v4, v22

    goto/16 :goto_46

    :cond_58
    iget-object v0, v8, LXU0;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v9}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v10, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v11, "ANR profile found"

    const/4 v12, 0x0

    new-array v15, v12, [Ljava/lang/Object;

    invoke-interface {v1, v10, v11, v15}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    iget-wide v10, v8, LXU0;->a:J

    cmp-long v1, v13, v10

    if-ltz v1, :cond_59

    iget-wide v10, v8, LXU0;->b:J

    cmp-long v1, v13, v10

    if-lez v1, :cond_5a

    :cond_59
    move-object v1, v2

    move-object/from16 v32, v9

    move-object/from16 v4, v22

    const/4 v2, 0x0

    goto/16 :goto_44

    :cond_5a
    sget-object v1, Lio/sentry/android/core/anr/c;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_5b

    move-object/from16 v30, v0

    move-object/from16 v32, v9

    :goto_35
    const/4 v0, 0x0

    goto/16 :goto_3b

    :cond_5b
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_5c
    :goto_36
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_61

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lio/sentry/android/core/anr/f;

    iget-object v11, v10, Lio/sentry/android/core/anr/f;->a:[Ljava/lang/StackTraceElement;

    array-length v12, v11

    const/4 v15, 0x2

    if-ge v12, v15, :cond_5d

    goto :goto_36

    :cond_5d
    array-length v12, v11

    const/16 v16, 0x1

    add-int/lit8 v12, v12, -0x1

    const/4 v15, 0x0

    :goto_37
    if-ltz v12, :cond_5c

    aget-object v19, v11, v12

    move-object/from16 v30, v0

    invoke-virtual/range {v19 .. v19}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    move-result-object v0

    sget-object v19, Lio/sentry/android/core/anr/c;->a:Ljava/util/ArrayList;

    invoke-virtual/range {v19 .. v19}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v19

    :goto_38
    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->hasNext()Z

    move-result v23

    if-eqz v23, :cond_5f

    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v23

    move-object/from16 v31, v8

    move-object/from16 v8, v23

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v0, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_5e

    goto :goto_39

    :cond_5e
    move-object/from16 v8, v31

    goto :goto_38

    :cond_5f
    move-object/from16 v31, v8

    add-int/lit8 v15, v15, 0x1

    :goto_39
    array-length v0, v11

    sub-int/2addr v0, v12

    int-to-float v8, v15

    int-to-float v0, v0

    div-float v29, v8, v0

    new-instance v0, Lio/sentry/android/core/anr/b;

    array-length v8, v11

    const/16 v16, 0x1

    add-int/lit8 v8, v8, -0x1

    invoke-direct {v0, v11, v12, v8}, Lio/sentry/android/core/anr/b;-><init>([Ljava/lang/StackTraceElement;II)V

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lio/sentry/android/core/anr/a;

    if-nez v8, :cond_60

    new-instance v23, Lio/sentry/android/core/anr/a;

    iget-object v8, v10, Lio/sentry/android/core/anr/f;->a:[Ljava/lang/StackTraceElement;

    move-object/from16 v32, v9

    array-length v9, v8

    add-int/lit8 v26, v9, -0x1

    move-object/from16 v24, v8

    iget-wide v8, v10, Lio/sentry/android/core/anr/f;->b:J

    move-wide/from16 v27, v8

    move/from16 v25, v12

    invoke-direct/range {v23 .. v29}, Lio/sentry/android/core/anr/a;-><init>([Ljava/lang/StackTraceElement;IIJF)V

    move-object/from16 v8, v23

    invoke-virtual {v1, v0, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v19, v1

    move-object v12, v10

    goto :goto_3a

    :cond_60
    move-object/from16 v32, v9

    move/from16 v25, v12

    move-object v9, v1

    iget-wide v0, v10, Lio/sentry/android/core/anr/f;->b:J

    move-object/from16 v19, v9

    move-object v12, v10

    iget-wide v9, v8, Lio/sentry/android/core/anr/a;->g:J

    invoke-static {v9, v10, v0, v1}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v9

    iput-wide v9, v8, Lio/sentry/android/core/anr/a;->g:J

    iget-wide v9, v8, Lio/sentry/android/core/anr/a;->h:J

    invoke-static {v9, v10, v0, v1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    iput-wide v0, v8, Lio/sentry/android/core/anr/a;->h:J

    iget v0, v8, Lio/sentry/android/core/anr/a;->f:I

    const/16 v16, 0x1

    add-int/lit8 v0, v0, 0x1

    iput v0, v8, Lio/sentry/android/core/anr/a;->f:I

    :goto_3a
    add-int/lit8 v0, v25, -0x1

    move-object v10, v12

    move-object/from16 v1, v19

    move-object/from16 v8, v31

    move-object/from16 v9, v32

    move v12, v0

    move-object/from16 v0, v30

    goto/16 :goto_37

    :cond_61
    move-object/from16 v30, v0

    move-object/from16 v19, v1

    move-object/from16 v32, v9

    invoke-virtual/range {v19 .. v19}, Ljava/util/HashMap;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_62

    goto/16 :goto_35

    :cond_62
    invoke-virtual/range {v19 .. v19}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v0

    new-instance v1, Lio/sentry/android/core/M0;

    const/4 v8, 0x1

    invoke-direct {v1, v8}, Lio/sentry/android/core/M0;-><init>(I)V

    invoke-static {v0, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/core/anr/a;

    :goto_3b
    if-nez v0, :cond_63

    move-object v1, v2

    goto/16 :goto_34

    :cond_63
    new-instance v1, Lio/sentry/protocol/profiling/a;

    invoke-direct {v1}, Lio/sentry/protocol/profiling/a;-><init>()V

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    new-instance v9, Ljava/util/HashMap;

    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    new-instance v11, Ljava/util/HashMap;

    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    invoke-virtual/range {v30 .. v30}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_3c
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    const-wide v23, 0x408f400000000000L    # 1000.0

    move-object/from16 v19, v12

    const-string v12, "0"

    if-eqz v15, :cond_6b

    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lio/sentry/android/core/anr/f;

    iget-object v2, v15, Lio/sentry/android/core/anr/f;->a:[Ljava/lang/StackTraceElement;

    move-object/from16 v25, v0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    move-object/from16 v26, v6

    array-length v6, v2

    move-object/from16 v27, v2

    const/4 v2, 0x0

    :goto_3d
    if-ge v2, v6, :cond_67

    aget-object v28, v27, v2

    move/from16 v29, v2

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    move/from16 v30, v6

    invoke-virtual/range {v28 .. v28}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "#"

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v31, v3

    invoke-virtual/range {v28 .. v28}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v28 .. v28}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v28 .. v28}, Ljava/lang/StackTraceElement;->getLineNumber()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v9, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    if-nez v3, :cond_66

    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    new-instance v6, Lio/sentry/protocol/A;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    move-object/from16 v33, v5

    invoke-virtual/range {v28 .. v28}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v6, Lio/sentry/protocol/A;->d:Ljava/lang/String;

    invoke-virtual/range {v28 .. v28}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v6, Lio/sentry/protocol/A;->e:Ljava/lang/String;

    invoke-virtual/range {v28 .. v28}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v6, Lio/sentry/protocol/A;->f:Ljava/lang/String;

    invoke-virtual/range {v28 .. v28}, Ljava/lang/StackTraceElement;->getLineNumber()I

    move-result v5

    if-lez v5, :cond_64

    invoke-virtual/range {v28 .. v28}, Ljava/lang/StackTraceElement;->getLineNumber()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    goto :goto_3e

    :cond_64
    const/4 v5, 0x0

    :goto_3e
    iput-object v5, v6, Lio/sentry/protocol/A;->g:Ljava/lang/Integer;

    invoke-virtual/range {v28 .. v28}, Ljava/lang/StackTraceElement;->isNativeMethod()Z

    move-result v5

    if-eqz v5, :cond_65

    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v5, v6, Lio/sentry/protocol/A;->m:Ljava/lang/Boolean;

    :cond_65
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v9, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3f

    :cond_66
    move-object/from16 v33, v5

    :goto_3f
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v29, 0x1

    move/from16 v6, v30

    move-object/from16 v3, v31

    move-object/from16 v5, v33

    goto/16 :goto_3d

    :cond_67
    move-object/from16 v31, v3

    move-object/from16 v33, v5

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_40
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_69

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result v6

    if-lez v6, :cond_68

    const-string v6, ","

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_68
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    goto :goto_40

    :cond_69
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v11, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    if-nez v3, :cond_6a

    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v11, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6a
    new-instance v0, Lio/sentry/protocol/profiling/b;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-wide v5, v15, Lio/sentry/android/core/anr/f;->b:J

    long-to-double v5, v5

    div-double v5, v5, v23

    iput-wide v5, v0, Lio/sentry/protocol/profiling/b;->a:D

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iput v2, v0, Lio/sentry/protocol/profiling/b;->b:I

    iput-object v12, v0, Lio/sentry/protocol/profiling/b;->c:Ljava/lang/String;

    iget-object v2, v1, Lio/sentry/protocol/profiling/a;->a:Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object/from16 v2, p1

    move-object/from16 v12, v19

    move-object/from16 v0, v25

    move-object/from16 v6, v26

    move-object/from16 v3, v31

    move-object/from16 v5, v33

    goto/16 :goto_3c

    :cond_6b
    move-object/from16 v25, v0

    move-object/from16 v31, v3

    move-object/from16 v33, v5

    move-object/from16 v26, v6

    iget-object v0, v1, Lio/sentry/protocol/profiling/a;->a:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_6c

    iget-object v0, v1, Lio/sentry/protocol/profiling/a;->a:Ljava/util/List;

    const/4 v2, 0x0

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/protocol/profiling/b;

    new-instance v2, Lio/sentry/protocol/profiling/b;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iget-wide v5, v0, Lio/sentry/protocol/profiling/b;->a:D

    iput-wide v5, v2, Lio/sentry/protocol/profiling/b;->a:D

    iget v3, v0, Lio/sentry/protocol/profiling/b;->b:I

    iput v3, v2, Lio/sentry/protocol/profiling/b;->b:I

    iget-object v3, v0, Lio/sentry/protocol/profiling/b;->c:Ljava/lang/String;

    iput-object v3, v2, Lio/sentry/protocol/profiling/b;->c:Ljava/lang/String;

    iget-object v3, v0, Lio/sentry/protocol/profiling/b;->d:Ljava/util/AbstractMap;

    invoke-static {v3}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v3

    iput-object v3, v2, Lio/sentry/protocol/profiling/b;->d:Ljava/util/AbstractMap;

    iget-wide v5, v0, Lio/sentry/protocol/profiling/b;->a:D

    const-wide v27, 0x3fa0e5604189374cL    # 0.033

    add-double v5, v5, v27

    iput-wide v5, v2, Lio/sentry/protocol/profiling/b;->a:D

    iget-object v0, v1, Lio/sentry/protocol/profiling/a;->a:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_6c
    iput-object v8, v1, Lio/sentry/protocol/profiling/a;->c:Ljava/util/List;

    iput-object v10, v1, Lio/sentry/protocol/profiling/a;->b:Ljava/util/List;

    new-instance v0, Lio/sentry/protocol/profiling/c;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v2, v21

    iput-object v2, v0, Lio/sentry/protocol/profiling/c;->a:Ljava/lang/String;

    const/4 v2, 0x5

    iput v2, v0, Lio/sentry/protocol/profiling/c;->b:I

    invoke-static {v12, v0}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v0

    iput-object v0, v1, Lio/sentry/protocol/profiling/a;->d:Ljava/util/Map;

    new-instance v34, Lio/sentry/u1;

    new-instance v35, Lio/sentry/protocol/w;

    invoke-direct/range {v35 .. v35}, Ljava/lang/Object;-><init>()V

    new-instance v36, Lio/sentry/protocol/w;

    invoke-direct/range {v36 .. v36}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    const/4 v10, 0x0

    invoke-direct {v0, v10}, Ljava/util/HashMap;-><init>(I)V

    long-to-double v2, v13

    div-double v2, v2, v23

    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v39

    const-string v40, "android"

    iget-object v2, v4, Lio/sentry/android/core/L;->b:Lio/sentry/android/core/SentryAndroidOptions;

    const/16 v37, 0x0

    move-object/from16 v38, v0

    move-object/from16 v41, v2

    invoke-direct/range {v34 .. v41}, Lio/sentry/u1;-><init>(Lio/sentry/protocol/w;Lio/sentry/protocol/w;Ljava/io/File;Ljava/util/AbstractMap;Ljava/lang/Double;Ljava/lang/String;Lio/sentry/U2;)V

    move-object/from16 v0, v34

    iput-object v1, v0, Lio/sentry/u1;->n:Lio/sentry/protocol/profiling/a;

    invoke-virtual/range {v32 .. v32}, Lio/sentry/U2;->getProguardUuid()Ljava/lang/String;

    move-result-object v1

    move-object/from16 v2, v31

    move-object/from16 v3, v33

    invoke-virtual {v4, v7, v3, v1, v2}, Lio/sentry/android/core/L;->a(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;Lio/sentry/android/core/K;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_6d

    const/4 v2, 0x0

    goto :goto_41

    :cond_6d
    new-instance v2, Lio/sentry/protocol/f;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    new-instance v3, Lio/sentry/protocol/DebugImage;

    invoke-direct {v3}, Lio/sentry/protocol/DebugImage;-><init>()V

    move-object/from16 v5, v26

    invoke-virtual {v3, v5}, Lio/sentry/protocol/DebugImage;->setType(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Lio/sentry/protocol/DebugImage;->setUuid(Ljava/lang/String;)V

    invoke-static {v3}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v2, v1}, Lio/sentry/protocol/f;->b(Ljava/util/List;)V

    :goto_41
    iput-object v2, v0, Lio/sentry/u1;->a:Lio/sentry/protocol/f;

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v1

    invoke-interface {v1, v0}, Lio/sentry/h0;->k(Lio/sentry/u1;)Lio/sentry/protocol/w;

    move-result-object v1

    sget-object v2, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-virtual {v2, v1}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6e

    const/4 v0, 0x0

    :goto_42
    move-object/from16 v1, v25

    goto :goto_43

    :cond_6e
    iget-object v0, v0, Lio/sentry/u1;->b:Lio/sentry/protocol/w;

    goto :goto_42

    :goto_43
    iget-object v2, v1, Lio/sentry/android/core/anr/a;->c:[Ljava/lang/StackTraceElement;

    iget v3, v1, Lio/sentry/android/core/anr/a;->d:I

    iget v1, v1, Lio/sentry/android/core/anr/a;->e:I

    const/16 v16, 0x1

    add-int/lit8 v1, v1, 0x1

    invoke-static {v2, v3, v1}, Ljava/util/Arrays;->copyOfRange([Ljava/lang/Object;II)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/StackTraceElement;

    array-length v2, v1

    if-lez v2, :cond_70

    const/16 v18, 0x0

    aget-object v2, v1, v18

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "."

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Lio/sentry/android/core/ApplicationNotResponding;

    invoke-direct {v3, v2}, Lio/sentry/android/core/ApplicationNotResponding;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/Throwable;->setStackTrace([Ljava/lang/StackTraceElement;)V

    new-instance v1, Lio/sentry/protocol/o;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    move-object/from16 v2, v20

    iput-object v2, v1, Lio/sentry/protocol/o;->a:Ljava/lang/String;

    new-instance v6, Lio/sentry/exception/ExceptionMechanismException;

    const/4 v2, 0x0

    const/4 v10, 0x0

    invoke-direct {v6, v1, v3, v2, v10}, Lio/sentry/exception/ExceptionMechanismException;-><init>(Lio/sentry/protocol/o;Ljava/lang/Throwable;Ljava/lang/Thread;Z)V

    iget-object v5, v4, Lio/sentry/android/core/L;->d:Lio/sentry/l2;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v7, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v1, -0x1

    invoke-direct {v7, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    new-instance v8, Ljava/util/HashSet;

    invoke-direct {v8}, Ljava/util/HashSet;-><init>()V

    new-instance v9, Ljava/util/ArrayDeque;

    invoke-direct {v9}, Ljava/util/ArrayDeque;-><init>()V

    const/4 v10, 0x0

    invoke-virtual/range {v5 .. v10}, Lio/sentry/l2;->a(Ljava/lang/Throwable;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/HashSet;Ljava/util/ArrayDeque;Ljava/lang/String;)V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v9}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance v3, Lio/sentry/J0;

    invoke-direct {v3, v1}, Lio/sentry/J0;-><init>(Ljava/util/List;)V

    move-object/from16 v1, p1

    iput-object v3, v1, Lio/sentry/k2;->t:Lio/sentry/J0;

    if-eqz v0, :cond_6f

    new-instance v3, Lio/sentry/v1;

    invoke-direct {v3, v0}, Lio/sentry/v1;-><init>(Lio/sentry/protocol/w;)V

    const-string v0, "profile"

    move-object/from16 v4, v22

    invoke-virtual {v4, v3, v0}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    goto :goto_47

    :cond_6f
    move-object/from16 v4, v22

    goto :goto_47

    :cond_70
    move-object/from16 v1, p1

    goto/16 :goto_34

    :goto_44
    invoke-virtual/range {v32 .. v32}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v5, "ANR profile found, but doesn\'t match"

    const/4 v10, 0x0

    new-array v6, v10, [Ljava/lang/Object;

    invoke-interface {v0, v3, v5, v6}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_47

    :catchall_d
    move-exception v0

    move-object/from16 v32, v9

    invoke-static/range {v19 .. v19}, Lio/sentry/android/core/anr/e;->a(Ljava/io/File;)Z

    move-result v1

    if-nez v1, :cond_71

    invoke-virtual/range {v32 .. v32}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v2, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const/4 v10, 0x0

    new-array v3, v10, [Ljava/lang/Object;

    invoke-interface {v1, v2, v11, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_71
    throw v0

    :cond_72
    :goto_45
    move-object v1, v2

    move-object v4, v8

    move-object/from16 v32, v9

    move/from16 v17, v10

    :goto_46
    const/4 v2, 0x0

    :goto_47
    iget-object v0, v1, Lio/sentry/k2;->w:Ljava/util/List;

    if-eqz v0, :cond_73

    :goto_48
    const/16 v16, 0x1

    goto/16 :goto_4d

    :cond_73
    invoke-virtual/range {v32 .. v32}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableAnrFingerprinting()Z

    move-result v0

    const-string v3, "foreground-anr"

    const-string v5, "background-anr"

    if-eqz v0, :cond_7c

    invoke-virtual {v1}, Lio/sentry/k2;->d()Ljava/util/ArrayList;

    move-result-object v0

    if-eqz v0, :cond_7c

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_74

    goto/16 :goto_4b

    :cond_74
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_75
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_79

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lio/sentry/protocol/v;

    iget-object v6, v6, Lio/sentry/protocol/v;->e:Lio/sentry/protocol/C;

    if-eqz v6, :cond_75

    iget-object v6, v6, Lio/sentry/protocol/C;->a:Ljava/util/List;

    if-eqz v6, :cond_75

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_75

    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_76
    :goto_49
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_75

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lio/sentry/protocol/A;

    iget-object v8, v7, Lio/sentry/protocol/A;->k:Ljava/lang/Boolean;

    if-eqz v8, :cond_77

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    if-eqz v8, :cond_77

    goto :goto_4b

    :cond_77
    iget-object v7, v7, Lio/sentry/protocol/A;->f:Ljava/lang/String;

    if-eqz v7, :cond_76

    sget-object v8, Lio/sentry/android/core/anr/c;->a:Ljava/util/ArrayList;

    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_78
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_7c

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-virtual {v7, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_78

    goto :goto_49

    :cond_79
    if-eqz v17, :cond_7a

    move-object v3, v5

    :cond_7a
    const-string v0, "system-frames-only-anr"

    filled-new-array {v0, v3}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_7b

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    goto :goto_4a

    :cond_7b
    move-object v8, v2

    :goto_4a
    iput-object v8, v1, Lio/sentry/k2;->w:Ljava/util/List;

    goto/16 :goto_48

    :cond_7c
    :goto_4b
    if-eqz v17, :cond_7d

    move-object v3, v5

    :cond_7d
    const-string v0, "{{ default }}"

    filled-new-array {v0, v3}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_7e

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    goto :goto_4c

    :cond_7e
    move-object v8, v2

    :goto_4c
    iput-object v8, v1, Lio/sentry/k2;->w:Ljava/util/List;

    goto/16 :goto_48

    :goto_4d
    xor-int/lit8 v0, v17, 0x1

    invoke-virtual {v4}, Lio/sentry/protocol/e;->e()Lio/sentry/protocol/a;

    move-result-object v2

    if-nez v2, :cond_7f

    new-instance v2, Lio/sentry/protocol/a;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v4, v2}, Lio/sentry/protocol/e;->o(Lio/sentry/protocol/a;)V

    :cond_7f
    iget-object v3, v2, Lio/sentry/protocol/a;->k:Ljava/lang/Boolean;

    if-nez v3, :cond_81

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, v2, Lio/sentry/protocol/a;->k:Ljava/lang/Boolean;

    goto :goto_4e

    :cond_80
    move-object v1, v2

    :cond_81
    :goto_4e
    return-object v1
.end method

.method public final h(Lio/sentry/protocol/F;Lio/sentry/L;)Lio/sentry/protocol/F;
    .locals 0

    return-object p1
.end method

.method public final i(Lio/sentry/k2;Lio/sentry/android/core/K;)V
    .locals 4

    iget-object v0, p1, Lio/sentry/Y1;->l:Ljava/lang/String;

    iget-object v1, p0, Lio/sentry/android/core/L;->b:Lio/sentry/android/core/SentryAndroidOptions;

    if-nez v0, :cond_0

    const-class v0, Ljava/lang/String;

    invoke-virtual {v1}, Lio/sentry/U2;->getDist()Ljava/lang/String;

    move-result-object v2

    const-string v3, "dist.json"

    invoke-virtual {p0, v3, v0, v2, p2}, Lio/sentry/android/core/L;->b(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;Lio/sentry/android/core/K;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    iput-object p2, p1, Lio/sentry/Y1;->l:Ljava/lang/String;

    :cond_0
    iget-object p2, p1, Lio/sentry/Y1;->l:Ljava/lang/String;

    if-nez p2, :cond_1

    iget-object p2, p1, Lio/sentry/Y1;->f:Ljava/lang/String;

    if-eqz p2, :cond_1

    const/16 v0, 0x2b

    :try_start_0
    invoke-virtual {p2, v0}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lio/sentry/Y1;->l:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v1, "Failed to parse release from scope cache: %s"

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p2

    invoke-interface {p1, v0, v1, p2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_1
    return-void
.end method
