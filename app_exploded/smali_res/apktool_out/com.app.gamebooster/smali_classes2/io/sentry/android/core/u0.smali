.class public final Lio/sentry/android/core/u0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/F;


# instance fields
.field public final a:LOk;

.field public final b:Lio/sentry/android/core/SentryAndroidOptions;

.field public final c:Lio/sentry/util/a;


# direct methods
.method public constructor <init>(Lio/sentry/android/core/SentryAndroidOptions;LOk;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/sentry/util/a;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/u0;->c:Lio/sentry/util/a;

    iput-object p1, p0, Lio/sentry/android/core/u0;->b:Lio/sentry/android/core/SentryAndroidOptions;

    iput-object p2, p0, Lio/sentry/android/core/u0;->a:LOk;

    return-void
.end method

.method public static a(Lio/sentry/android/core/performance/g;Lio/sentry/protocol/F;)V
    .locals 11

    iget-object v0, p0, Lio/sentry/android/core/performance/g;->a:Lio/sentry/android/core/performance/f;

    sget-object v1, Lio/sentry/android/core/performance/f;->COLD:Lio/sentry/android/core/performance/f;

    if-eq v0, v1, :cond_0

    goto/16 :goto_2

    :cond_0
    iget-object v0, p1, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    iget-object p1, p1, Lio/sentry/protocol/F;->s:Ljava/util/ArrayList;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->j()Lio/sentry/h3;

    move-result-object v0

    if-nez v0, :cond_1

    goto/16 :goto_2

    :cond_1
    iget-object v1, v0, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/sentry/protocol/z;

    iget-object v4, v3, Lio/sentry/protocol/z;->f:Ljava/lang/String;

    const-string v5, "app.start.cold"

    invoke-virtual {v4, v5}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_2

    iget-object v2, v3, Lio/sentry/protocol/z;->d:Lio/sentry/j3;

    goto :goto_0

    :cond_3
    const/4 v2, 0x0

    :goto_0
    const-string v3, "app.start"

    if-nez v2, :cond_4

    iget-object v4, v0, Lio/sentry/h3;->e:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    iget-object v2, v0, Lio/sentry/h3;->b:Lio/sentry/j3;

    :cond_4
    iget-object v0, v0, Lio/sentry/h3;->e:Ljava/lang/String;

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    new-instance v3, Lio/sentry/android/core/performance/h;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iget-object v4, p0, Lio/sentry/android/core/performance/g;->d:Lio/sentry/android/core/performance/h;

    iget-wide v5, v4, Lio/sentry/android/core/performance/h;->b:J

    iget-wide v7, v4, Lio/sentry/android/core/performance/h;->c:J

    sget-wide v9, Lio/sentry/android/core/performance/g;->y:J

    const-string v4, "Process Initialization"

    iput-object v4, v3, Lio/sentry/android/core/performance/h;->a:Ljava/lang/String;

    iput-wide v5, v3, Lio/sentry/android/core/performance/h;->b:J

    iput-wide v7, v3, Lio/sentry/android/core/performance/h;->c:J

    iput-wide v9, v3, Lio/sentry/android/core/performance/h;->d:J

    invoke-virtual {v3}, Lio/sentry/android/core/performance/h;->d()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-virtual {v3}, Lio/sentry/android/core/performance/h;->a()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Math;->abs(J)J

    move-result-wide v4

    const-wide/16 v6, 0x2710

    cmp-long v4, v4, v6

    if-gtz v4, :cond_5

    const-string v4, "process.load"

    invoke-static {v3, v2, v1, v4, v0}, Lio/sentry/android/core/u0;->i(Lio/sentry/android/core/performance/h;Lio/sentry/j3;Lio/sentry/protocol/w;Ljava/lang/String;Z)Lio/sentry/protocol/z;

    move-result-object v3

    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5
    new-instance v3, Ljava/util/ArrayList;

    iget-object v4, p0, Lio/sentry/android/core/performance/g;->g:Ljava/util/HashMap;

    invoke-virtual {v4}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {v3}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_6

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/sentry/android/core/performance/h;

    const-string v5, "contentprovider.load"

    invoke-static {v4, v2, v1, v5, v0}, Lio/sentry/android/core/u0;->i(Lio/sentry/android/core/performance/h;Lio/sentry/j3;Lio/sentry/protocol/w;Ljava/lang/String;Z)Lio/sentry/protocol/z;

    move-result-object v4

    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_6
    iget-object p0, p0, Lio/sentry/android/core/performance/g;->f:Lio/sentry/android/core/performance/h;

    invoke-virtual {p0}, Lio/sentry/android/core/performance/h;->e()Z

    move-result v3

    if-eqz v3, :cond_7

    const-string v3, "application.load"

    invoke-static {p0, v2, v1, v3, v0}, Lio/sentry/android/core/u0;->i(Lio/sentry/android/core/performance/h;Lio/sentry/j3;Lio/sentry/protocol/w;Ljava/lang/String;Z)Lio/sentry/protocol/z;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7
    :goto_2
    return-void
.end method

.method public static b(Lio/sentry/protocol/F;)Z
    .locals 4

    iget-object v0, p0, Lio/sentry/protocol/F;->s:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/protocol/z;

    iget-object v2, v1, Lio/sentry/protocol/z;->f:Ljava/lang/String;

    const-string v3, "app.start.cold"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_2

    iget-object v1, v1, Lio/sentry/protocol/z;->f:Ljava/lang/String;

    const-string v2, "app.start.warm"

    invoke-virtual {v1, v2}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_1
    iget-object p0, p0, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    invoke-virtual {p0}, Lio/sentry/protocol/e;->j()Lio/sentry/h3;

    move-result-object p0

    if-eqz p0, :cond_3

    iget-object p0, p0, Lio/sentry/h3;->e:Ljava/lang/String;

    const-string v0, "app.start"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    :cond_2
    :goto_0
    const/4 p0, 0x1

    return p0

    :cond_3
    const/4 p0, 0x0

    return p0
.end method

.method public static d(Lio/sentry/protocol/F;Ljava/lang/String;)V
    .locals 5

    iget-object v0, p0, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->j()Lio/sentry/h3;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v1, v0, Lio/sentry/h3;->j:Ljava/util/Map;

    const-string v2, "app.vitals.start.type"

    invoke-interface {v1, v2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v0, Lio/sentry/h3;->j:Ljava/util/Map;

    const-string v1, "app.vitals.start.screen"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iget-object p0, p0, Lio/sentry/protocol/F;->s:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/sentry/protocol/z;

    iget-object v4, v3, Lio/sentry/protocol/z;->k:Ljava/util/Map;

    if-nez v4, :cond_2

    new-instance v4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v4}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v4, v3, Lio/sentry/protocol/z;->k:Ljava/util/Map;

    :cond_2
    invoke-interface {v4, v2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v0, :cond_1

    invoke-interface {v4, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_3
    :goto_1
    return-void
.end method

.method public static f(Lio/sentry/protocol/F;)V
    .locals 11

    iget-object p0, p0, Lio/sentry/protocol/F;->s:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    move-object v2, v1

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/sentry/protocol/z;

    const-string v4, "ui.load.initial_display"

    iget-object v5, v3, Lio/sentry/protocol/z;->f:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    move-object v1, v3

    goto :goto_0

    :cond_1
    const-string v4, "ui.load.full_display"

    iget-object v5, v3, Lio/sentry/protocol/z;->f:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    move-object v2, v3

    :cond_2
    :goto_0
    if-eqz v1, :cond_0

    if-eqz v2, :cond_0

    :cond_3
    if-nez v1, :cond_4

    if-nez v2, :cond_4

    goto/16 :goto_5

    :cond_4
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_5
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_10

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/protocol/z;

    if-eq v0, v1, :cond_5

    if-ne v0, v2, :cond_6

    goto :goto_1

    :cond_6
    iget-object v3, v0, Lio/sentry/protocol/z;->k:Ljava/util/Map;

    iget-object v4, v0, Lio/sentry/protocol/z;->a:Ljava/lang/Double;

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eqz v3, :cond_8

    const-string v7, "thread.name"

    invoke-interface {v3, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_8

    const-string v7, "main"

    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_7

    goto :goto_2

    :cond_7
    move v3, v5

    goto :goto_3

    :cond_8
    :goto_2
    move v3, v6

    :goto_3
    if-eqz v1, :cond_a

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v7

    iget-object v9, v1, Lio/sentry/protocol/z;->a:Ljava/lang/Double;

    invoke-virtual {v9}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v9

    cmpl-double v9, v7, v9

    if-ltz v9, :cond_a

    iget-object v9, v1, Lio/sentry/protocol/z;->b:Ljava/lang/Double;

    if-eqz v9, :cond_9

    invoke-virtual {v9}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v9

    cmpg-double v7, v7, v9

    if-gtz v7, :cond_a

    :cond_9
    if-eqz v3, :cond_a

    move v3, v6

    goto :goto_4

    :cond_a
    move v3, v5

    :goto_4
    if-eqz v2, :cond_c

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v7

    iget-object v4, v2, Lio/sentry/protocol/z;->a:Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v9

    cmpl-double v4, v7, v9

    if-ltz v4, :cond_c

    iget-object v4, v2, Lio/sentry/protocol/z;->b:Ljava/lang/Double;

    if-eqz v4, :cond_b

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v9

    cmpg-double v4, v7, v9

    if-gtz v4, :cond_c

    :cond_b
    move v5, v6

    :cond_c
    if-nez v3, :cond_d

    if-eqz v5, :cond_5

    :cond_d
    iget-object v4, v0, Lio/sentry/protocol/z;->k:Ljava/util/Map;

    if-nez v4, :cond_e

    new-instance v4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v4}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v4, v0, Lio/sentry/protocol/z;->k:Ljava/util/Map;

    :cond_e
    if-eqz v3, :cond_f

    const-string v0, "ui.contributes_to_ttid"

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v4, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_f
    if-eqz v5, :cond_5

    const-string v0, "ui.contributes_to_ttfd"

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v4, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_1

    :cond_10
    :goto_5
    return-void
.end method

.method public static i(Lio/sentry/android/core/performance/h;Lio/sentry/j3;Lio/sentry/protocol/w;Ljava/lang/String;Z)Lio/sentry/protocol/z;
    .locals 13

    new-instance v12, Ljava/util/HashMap;

    const/4 v0, 0x2

    invoke-direct {v12, v0}, Ljava/util/HashMap;-><init>(I)V

    sget-wide v0, Lio/sentry/android/core/internal/util/e;->b:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    const-string v1, "thread.id"

    invoke-virtual {v12, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "thread.name"

    const-string v1, "main"

    invoke-virtual {v12, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-nez p4, :cond_0

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const-string v1, "ui.contributes_to_ttid"

    invoke-virtual {v12, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ui.contributes_to_ttfd"

    invoke-virtual {v12, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    new-instance v0, Lio/sentry/protocol/z;

    iget-wide v1, p0, Lio/sentry/android/core/performance/h;->b:J

    long-to-double v1, v1

    const-wide v3, 0x408f400000000000L    # 1000.0

    div-double/2addr v1, v3

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    invoke-virtual {p0}, Lio/sentry/android/core/performance/h;->d()Z

    move-result v2

    if-eqz v2, :cond_1

    iget-wide v5, p0, Lio/sentry/android/core/performance/h;->b:J

    invoke-virtual {p0}, Lio/sentry/android/core/performance/h;->a()J

    move-result-wide v7

    add-long/2addr v7, v5

    goto :goto_0

    :cond_1
    const-wide/16 v7, 0x0

    :goto_0
    long-to-double v5, v7

    div-double/2addr v5, v3

    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    new-instance v4, Lio/sentry/j3;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    iget-object v7, p0, Lio/sentry/android/core/performance/h;->a:Ljava/lang/String;

    sget-object v8, Lio/sentry/l3;->OK:Lio/sentry/l3;

    new-instance v10, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v10}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    new-instance v11, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v11}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    const-string v9, "auto.ui"

    move-object v5, p1

    move-object v3, p2

    move-object/from16 v6, p3

    invoke-direct/range {v0 .. v12}, Lio/sentry/protocol/z;-><init>(Ljava/lang/Double;Ljava/lang/Double;Lio/sentry/protocol/w;Lio/sentry/j3;Lio/sentry/j3;Ljava/lang/String;Ljava/lang/String;Lio/sentry/l3;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V

    return-object v0
.end method


# virtual methods
.method public final g(Lio/sentry/k2;Lio/sentry/L;)Lio/sentry/k2;
    .locals 0

    return-object p1
.end method

.method public final h(Lio/sentry/protocol/F;Lio/sentry/L;)Lio/sentry/protocol/F;
    .locals 12

    iget-object p2, p0, Lio/sentry/android/core/u0;->b:Lio/sentry/android/core/SentryAndroidOptions;

    iget-object v0, p0, Lio/sentry/android/core/u0;->c:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    invoke-virtual {p2}, Lio/sentry/U2;->isTracingEnabled()Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v1, :cond_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-object p1

    :cond_0
    :try_start_1
    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v1

    invoke-static {p1}, Lio/sentry/android/core/u0;->b(Lio/sentry/protocol/F;)Z

    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-object v3, p1, Lio/sentry/protocol/F;->t:Ljava/util/HashMap;

    iget-object v4, p1, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    if-eqz v2, :cond_d

    :try_start_2
    invoke-virtual {v4}, Lio/sentry/protocol/e;->j()Lio/sentry/h3;

    move-result-object v2

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eqz v2, :cond_1

    const-string v7, "app.start"

    iget-object v8, v2, Lio/sentry/h3;->e:Ljava/lang/String;

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_1

    move v7, v6

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_9

    :cond_1
    move v7, v5

    :goto_0
    if-eqz v2, :cond_2

    if-eqz v7, :cond_2

    iget-object v2, v2, Lio/sentry/h3;->j:Ljava/util/Map;

    const-string v8, "app.vitals.start.screen"

    invoke-interface {v2, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    move v2, v6

    goto :goto_1

    :cond_2
    move v2, v5

    :goto_1
    iget-boolean v8, v1, Lio/sentry/android/core/performance/g;->m:Z

    if-eqz v8, :cond_4

    if-nez v2, :cond_3

    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v9, v1, Lio/sentry/android/core/performance/g;->b:Ljava/lang/Boolean;

    invoke-virtual {v8, v9}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_4

    :cond_3
    move v8, v6

    goto :goto_2

    :cond_4
    move v8, v5

    :goto_2
    if-eqz v8, :cond_a

    if-eqz v2, :cond_6

    iget-object p2, v1, Lio/sentry/android/core/performance/g;->d:Lio/sentry/android/core/performance/h;

    invoke-virtual {p2}, Lio/sentry/android/core/performance/h;->d()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-virtual {p2}, Lio/sentry/android/core/performance/h;->e()Z

    move-result v2

    if-eqz v2, :cond_5

    goto :goto_3

    :cond_5
    iget-object p2, v1, Lio/sentry/android/core/performance/g;->e:Lio/sentry/android/core/performance/h;

    goto :goto_3

    :cond_6
    invoke-virtual {v1, p2}, Lio/sentry/android/core/performance/g;->b(Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/performance/h;

    move-result-object p2

    :goto_3
    invoke-virtual {p2}, Lio/sentry/android/core/performance/h;->a()J

    move-result-wide v8

    iget-object p2, v1, Lio/sentry/android/core/performance/g;->x:Lio/sentry/internal/debugmeta/c;

    iget-object p2, p2, Lio/sentry/internal/debugmeta/c;->b:Ljava/lang/Object;

    check-cast p2, Lio/sentry/util/a;

    invoke-virtual {p2}, Lio/sentry/util/a;->c()V

    invoke-virtual {p2}, Lio/sentry/util/a;->close()V

    const-wide/16 v10, 0x0

    cmp-long p2, v8, v10

    if-eqz p2, :cond_7

    move v5, v6

    :cond_7
    if-eqz v5, :cond_a

    if-eqz v5, :cond_9

    new-instance p2, Lio/sentry/protocol/n;

    long-to-float v2, v8

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    sget-object v5, Lio/sentry/P0;->MILLISECOND:Lio/sentry/P0;

    invoke-virtual {v5}, Lio/sentry/P0;->apiName()Ljava/lang/String;

    move-result-object v5

    invoke-direct {p2, v2, v5}, Lio/sentry/protocol/n;-><init>(Ljava/lang/Number;Ljava/lang/String;)V

    iget-object v2, v1, Lio/sentry/android/core/performance/g;->a:Lio/sentry/android/core/performance/f;

    sget-object v5, Lio/sentry/android/core/performance/f;->COLD:Lio/sentry/android/core/performance/f;

    if-ne v2, v5, :cond_8

    const-string v2, "app_start_cold"

    goto :goto_4

    :cond_8
    const-string v2, "app_start_warm"

    :goto_4
    invoke-virtual {v3, v2, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_9
    invoke-static {v1, p1}, Lio/sentry/android/core/u0;->a(Lio/sentry/android/core/performance/g;Lio/sentry/protocol/F;)V

    invoke-virtual {v1}, Lio/sentry/android/core/performance/g;->d()V

    :cond_a
    invoke-virtual {v4}, Lio/sentry/protocol/e;->e()Lio/sentry/protocol/a;

    move-result-object p2

    if-nez p2, :cond_b

    new-instance p2, Lio/sentry/protocol/a;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v4, p2}, Lio/sentry/protocol/e;->o(Lio/sentry/protocol/a;)V

    :cond_b
    iget-object v1, v1, Lio/sentry/android/core/performance/g;->a:Lio/sentry/android/core/performance/f;

    sget-object v2, Lio/sentry/android/core/performance/f;->COLD:Lio/sentry/android/core/performance/f;

    if-ne v1, v2, :cond_c

    const-string v1, "cold"

    goto :goto_5

    :cond_c
    const-string v1, "warm"

    :goto_5
    iput-object v1, p2, Lio/sentry/protocol/a;->j:Ljava/lang/String;

    if-eqz v7, :cond_d

    invoke-static {p1, v1}, Lio/sentry/android/core/u0;->d(Lio/sentry/protocol/F;Ljava/lang/String;)V

    :cond_d
    invoke-static {p1}, Lio/sentry/android/core/u0;->f(Lio/sentry/protocol/F;)V

    iget-object p2, p1, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    invoke-virtual {v4}, Lio/sentry/protocol/e;->j()Lio/sentry/h3;

    move-result-object v1

    if-eqz p2, :cond_f

    if-eqz v1, :cond_f

    iget-object v1, v1, Lio/sentry/h3;->e:Ljava/lang/String;

    const-string v2, "ui.load"

    invoke-virtual {v1, v2}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_f

    iget-object v1, p0, Lio/sentry/android/core/u0;->a:LOk;

    iget-object v2, v1, LOk;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/ConcurrentHashMap;

    iget-object v4, v1, LOk;->f:Ljava/lang/Object;

    check-cast v4, Lio/sentry/util/a;

    invoke-virtual {v4}, Lio/sentry/util/a;->c()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-virtual {v1}, LOk;->e()Z

    move-result v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-nez v1, :cond_e

    :try_start_4
    invoke-virtual {v4}, Lio/sentry/util/a;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    const/4 p2, 0x0

    goto :goto_6

    :cond_e
    :try_start_5
    invoke-virtual {v2, p2}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    invoke-virtual {v2, p2}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    invoke-virtual {v4}, Lio/sentry/util/a;->close()V

    move-object p2, v1

    :goto_6
    if-eqz p2, :cond_f

    invoke-virtual {v3, p2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    goto :goto_8

    :catchall_1
    move-exception p1

    :try_start_7
    invoke-virtual {v4}, Lio/sentry/util/a;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    goto :goto_7

    :catchall_2
    move-exception p2

    :try_start_8
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_7
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    :cond_f
    :goto_8
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-object p1

    :goto_9
    :try_start_9
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    goto :goto_a

    :catchall_3
    move-exception p2

    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_a
    throw p1
.end method
