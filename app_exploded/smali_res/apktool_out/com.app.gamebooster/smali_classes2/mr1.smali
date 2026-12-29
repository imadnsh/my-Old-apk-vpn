.class public final Lmr1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:J

.field public g:I

.field public final synthetic h:Llr1;


# direct methods
.method public constructor <init>(Llr1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llr1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lmr1;->h:Llr1;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, Lmr1;

    iget-object v1, p0, Lmr1;->h:Llr1;

    invoke-direct {v0, v1, p1}, Lmr1;-><init>(Llr1;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lmr1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lmr1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lmr1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lmr1;->g:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v4, 0x2

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v4, :cond_0

    iget-wide v5, p0, Lmr1;->f:J

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_7

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-wide v5, p0, Lmr1;->f:J

    :try_start_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto/16 :goto_5

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    const-string p1, "OneSignal: PreferencesService write loop running"

    invoke-static {p1, v2}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object p1, p0, Lmr1;->h:Llr1;

    iget-object p1, p1, Llr1;->b:Lkp0;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    :cond_3
    :goto_0
    :try_start_2
    iget-object p1, p0, Lmr1;->h:Llr1;

    iget-object p1, p1, Llr1;->c:Ljava/lang/Object;

    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_e

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v7, p0, Lmr1;->h:Llr1;

    iget-object v7, v7, Llr1;->c:Ljava/lang/Object;

    invoke-interface {v7, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v7, Ljava/util/Map;

    iget-object v8, p0, Lmr1;->h:Llr1;

    sget v9, Llr1;->f:I

    monitor-enter v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const/4 v9, 0x0

    :try_start_3
    iget-object v10, v8, Llr1;->a:LWl0;

    check-cast v10, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v10, v10, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v10, v1, v9}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_2

    :catchall_1
    move-object v1, v2

    :goto_2
    :try_start_4
    monitor-exit v8

    if-nez v1, :cond_5

    iget-object v1, p0, Lmr1;->h:Llr1;

    iget-boolean v1, v1, Llr1;->e:Z

    if-nez v1, :cond_4

    const-string v1, "OneSignal: PreferencesService app context unavailable, deferring writes"

    invoke-static {v1, v2}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v1, p0, Lmr1;->h:Llr1;

    iput-boolean v3, v1, Llr1;->e:Z

    :cond_4
    iget-object v1, p0, Lmr1;->h:Llr1;

    iget-object v1, v1, Llr1;->d:LSq2;

    invoke-virtual {v1}, LSq2;->a()V

    goto :goto_1

    :cond_5
    iget-object v8, p0, Lmr1;->h:Llr1;

    iget-boolean v8, v8, Llr1;->e:Z

    if-eqz v8, :cond_6

    const-string v8, "OneSignal: PreferencesService app context is now available, resuming writes"

    invoke-static {v8, v2}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v8, p0, Lmr1;->h:Llr1;

    iput-boolean v9, v8, Llr1;->e:Z

    :cond_6
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    monitor-enter v7
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :try_start_5
    invoke-interface {v7}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_7
    :goto_3
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_d

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-interface {v7, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    instance-of v11, v10, Ljava/lang/String;

    if-eqz v11, :cond_8

    check-cast v10, Ljava/lang/String;

    invoke-interface {v1, v9, v10}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    goto :goto_3

    :catchall_2
    move-exception p1

    goto :goto_4

    :cond_8
    instance-of v11, v10, Ljava/lang/Boolean;

    if-eqz v11, :cond_9

    check-cast v10, Ljava/lang/Boolean;

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    invoke-interface {v1, v9, v10}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    goto :goto_3

    :cond_9
    instance-of v11, v10, Ljava/lang/Integer;

    if-eqz v11, :cond_a

    check-cast v10, Ljava/lang/Integer;

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    invoke-interface {v1, v9, v10}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    goto :goto_3

    :cond_a
    instance-of v11, v10, Ljava/lang/Long;

    if-eqz v11, :cond_b

    check-cast v10, Ljava/lang/Long;

    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    move-result-wide v10

    invoke-interface {v1, v9, v10, v11}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    goto :goto_3

    :cond_b
    instance-of v11, v10, Ljava/util/Set;

    if-eqz v11, :cond_c

    check-cast v10, Ljava/util/Set;

    invoke-interface {v1, v9, v10}, Landroid/content/SharedPreferences$Editor;->putStringSet(Ljava/lang/String;Ljava/util/Set;)Landroid/content/SharedPreferences$Editor;

    goto :goto_3

    :cond_c
    if-nez v10, :cond_7

    invoke-interface {v1, v9}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    goto :goto_3

    :cond_d
    invoke-interface {v7}, Ljava/util/Map;->clear()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :try_start_6
    monitor-exit v7

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    goto/16 :goto_1

    :goto_4
    monitor-exit v7

    throw p1

    :cond_e
    iget-object p1, p0, Lmr1;->h:Llr1;

    iget-object p1, p1, Llr1;->b:Lkp0;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    sub-long/2addr v5, v7

    const/16 p1, 0xc8

    int-to-long v9, p1

    add-long/2addr v5, v9

    const-wide/16 v9, 0x0

    cmp-long p1, v5, v9

    if-lez p1, :cond_f

    :try_start_7
    iput-wide v7, p0, Lmr1;->f:J

    iput v3, p0, Lmr1;->g:I

    invoke-static {v5, v6, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    if-ne p1, v0, :cond_f

    goto :goto_6

    :catchall_3
    move-exception p1

    move-wide v5, v7

    goto :goto_7

    :cond_f
    move-wide v5, v7

    :goto_5
    :try_start_8
    iget-object p1, p0, Lmr1;->h:Llr1;

    iget-object p1, p1, Llr1;->d:LSq2;

    iput-wide v5, p0, Lmr1;->f:J

    iput v4, p0, Lmr1;->g:I

    iget-object p1, p1, LSq2;->a:Ljr;

    invoke-virtual {p1, p0}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    if-ne p1, v0, :cond_3

    :goto_6
    return-object v0

    :goto_7
    sget-object v1, LfS0;->ERROR:LfS0;

    const-string v7, "Error with Preference work loop"

    invoke-static {v1, v7, p1}, LPS0;->e(LfS0;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto/16 :goto_0
.end method
