.class public final LVg;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final c:Ljr;

.field public final d:LLg0;

.field public final e:LLg;

.field public final f:LmD;

.field public final g:LxV1;

.field public final h:Z

.field public final i:LOl1;

.field public final j:LOl1;

.field public k:Ljava/lang/Object;

.field public final l:LaB0;

.field public final m:Lg02;


# direct methods
.method public constructor <init>(LLg0;LLg;Landroid/os/Bundle;I)V
    .locals 5

    and-int/lit8 p4, p4, 0x4

    const/4 v0, 0x0

    if-eqz p4, :cond_0

    move-object p3, v0

    :cond_0
    sget-object p4, Loh0;->a:Loh0;

    invoke-virtual {p1}, LLg0;->b()LxV1;

    move-result-object v1

    iget v2, p2, LLg;->a:I

    invoke-static {v2}, Luh0;->p(I)Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v2, p0, LVg;->a:Ljava/lang/String;

    new-instance v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v3, 0x1

    invoke-direct {v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v2, p0, LVg;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x0

    const/4 v3, 0x6

    const v4, 0x7fffffff

    invoke-static {v4, v3, v2}, Luh0;->a(IILcr;)Ljr;

    move-result-object v2

    iput-object v2, p0, LVg;->c:Ljr;

    iput-object p1, p0, LVg;->d:LLg0;

    iput-object p2, p0, LVg;->e:LLg;

    iput-object p4, p0, LVg;->f:LmD;

    iput-object v1, p0, LVg;->g:LxV1;

    const/4 p1, 0x1

    iput-boolean p1, p0, LVg;->h:Z

    iget p1, p2, LLg;->a:I

    const/high16 p2, -0x80000000

    if-gt p2, p1, :cond_2

    const/4 p2, -0x1

    if-lt p1, p2, :cond_1

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "If the AppWidgetSession is not created for a bound widget, you must provide a lambda action receiver"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    :goto_0
    sget-object p1, LY81;->g:LY81;

    new-instance p2, LOl1;

    invoke-direct {p2, v0, p1}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    iput-object p2, p0, LVg;->i:LOl1;

    new-instance p2, LOl1;

    invoke-direct {p2, p3, p1}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    iput-object p2, p0, LVg;->j:LOl1;

    sget-object p1, Lt00;->a:Lt00;

    iput-object p1, p0, LVg;->k:Ljava/lang/Object;

    invoke-static {}, Luh0;->c()LaB0;

    move-result-object p1

    iput-object p1, p0, LVg;->l:LaB0;

    invoke-static {v0}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object p1

    iput-object p1, p0, LVg;->m:Lg02;

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/lang/Throwable;)V
    .locals 3

    const-string v0, "GlanceAppWidget"

    const-string v1, "Error in Glance App Widget"

    invoke-static {v0, v1, p2}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iget-boolean v0, p0, LVg;->h:Z

    if-eqz v0, :cond_0

    iget-object p2, p0, LVg;->e:LLg;

    iget p2, p2, LLg;->a:I

    iget-object v0, p0, LVg;->d:LLg0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Landroid/widget/RemoteViews;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    const v2, 0x7f0d0199

    invoke-direct {v0, v1, v2}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    invoke-static {p1}, Landroid/appwidget/AppWidgetManager;->getInstance(Landroid/content/Context;)Landroid/appwidget/AppWidgetManager;

    move-result-object p1

    invoke-virtual {p1, p2, v0}, Landroid/appwidget/AppWidgetManager;->updateAppWidget(ILandroid/widget/RemoteViews;)V

    return-void

    :cond_0
    throw p2
.end method

.method public final b(Landroid/content/Context;LIZ;LAF;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    const-string v4, "No app widget info for "

    instance-of v5, v3, LQg;

    if-eqz v5, :cond_0

    move-object v5, v3

    check-cast v5, LQg;

    iget v6, v5, LQg;->k:I

    const/high16 v7, -0x80000000

    and-int v8, v6, v7

    if-eqz v8, :cond_0

    sub-int/2addr v6, v7

    iput v6, v5, LQg;->k:I

    goto :goto_0

    :cond_0
    new-instance v5, LQg;

    invoke-direct {v5, v1, v3}, LQg;-><init>(LVg;LAF;)V

    :goto_0
    iget-object v3, v5, LQg;->i:Ljava/lang/Object;

    sget-object v6, LTG;->a:LTG;

    iget v7, v5, LQg;->k:I

    const/4 v8, 0x5

    const/4 v9, 0x4

    const/4 v10, 0x3

    const/4 v11, 0x2

    const/4 v12, 0x1

    if-eqz v7, :cond_4

    if-eq v7, v12, :cond_3

    if-eq v7, v11, :cond_2

    if-eq v7, v10, :cond_2

    if-eq v7, v9, :cond_2

    if-eq v7, v8, :cond_1

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget-object v0, v5, LQg;->f:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_2
    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_3
    iget-object v0, v5, LQg;->h:LIZ;

    iget-object v2, v5, LQg;->g:Landroid/content/Context;

    iget-object v7, v5, LQg;->f:Ljava/lang/Object;

    check-cast v7, LVg;

    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    move-object v12, v2

    goto :goto_1

    :cond_4
    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {v2}, LK8;->w0(LzZ;)Z

    move-result v3

    if-eqz v3, :cond_5

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_5
    const-string v3, "null cannot be cast to non-null type androidx.glance.appwidget.RemoteViewsRoot"

    invoke-static {v2, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v3, v2

    check-cast v3, LKG1;

    iget-object v3, v1, LVg;->e:LLg;

    iget v3, v3, LLg;->a:I

    iput-object v1, v5, LQg;->f:Ljava/lang/Object;

    iput-object v0, v5, LQg;->g:Landroid/content/Context;

    iput-object v2, v5, LQg;->h:LIZ;

    iput v12, v5, LQg;->k:I

    sget-object v7, LXI0;->g:LeZ;

    invoke-virtual {v7, v0, v3, v5}, LeZ;->x(Landroid/content/Context;ILAF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v6, :cond_6

    goto/16 :goto_6

    :cond_6
    move-object v12, v0

    move-object v7, v1

    move-object v0, v2

    :goto_1
    move-object v15, v3

    check-cast v15, LXI0;

    const-string v2, "appwidget"

    invoke-virtual {v12, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    const-string v3, "null cannot be cast to non-null type android.appwidget.AppWidgetManager"

    invoke-static {v2, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Landroid/appwidget/AppWidgetManager;

    const/4 v3, 0x0

    :try_start_0
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v13, v7, LVg;->e:LLg;

    :try_start_1
    iget v14, v13, LLg;->a:I

    invoke-virtual {v2, v14}, Landroid/appwidget/AppWidgetManager;->getAppWidgetInfo(I)Landroid/appwidget/AppWidgetProviderInfo;

    move-result-object v14

    if-eqz v14, :cond_9

    iget-object v4, v14, Landroid/appwidget/AppWidgetProviderInfo;->provider:Landroid/content/ComponentName;

    move-object v14, v0

    check-cast v14, LKG1;

    invoke-static {v14}, LLV1;->O(LKG1;)V

    invoke-static {v0}, LLV1;->m0(LIZ;)Ljava/util/LinkedHashMap;

    move-result-object v14

    iput-object v14, v7, LVg;->k:Ljava/lang/Object;

    move-object v14, v13

    iget v13, v14, LLg;->a:I

    move-object/from16 v16, v14

    move-object v14, v0

    check-cast v14, LKG1;

    invoke-virtual {v15, v0}, LXI0;->a(LIZ;)I

    move-result v0

    move-object/from16 v17, v16

    move/from16 v16, v0

    move-object/from16 v0, v17

    move-object/from16 v17, v4

    invoke-static/range {v12 .. v17}, Lje0;->d0(Landroid/content/Context;ILKG1;LXI0;ILandroid/content/ComponentName;)Landroid/widget/RemoteViews;

    move-result-object v4

    iget-boolean v13, v7, LVg;->h:Z

    if-eqz v13, :cond_7

    iget v0, v0, LLg;->a:I

    invoke-virtual {v2, v0, v4}, Landroid/appwidget/AppWidgetManager;->updateAppWidget(ILandroid/widget/RemoteViews;)V

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_4

    :cond_7
    :goto_2
    iget-object v0, v7, LVg;->m:Lg02;

    invoke-virtual {v0, v4}, Lg02;->j(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iput-object v3, v5, LQg;->f:Ljava/lang/Object;

    iput-object v3, v5, LQg;->g:Landroid/content/Context;

    iput-object v3, v5, LQg;->h:LIZ;

    iput v11, v5, LQg;->k:I

    invoke-virtual {v15, v5}, LXI0;->b(LQg;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_8

    goto :goto_6

    :cond_8
    :goto_3
    invoke-static {}, LNc2;->a()V

    goto :goto_7

    :cond_9
    move-object v0, v13

    :try_start_2
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v0, v0, LLg;->a:I

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_4
    :try_start_3
    invoke-virtual {v7, v12, v0}, LVg;->a(Landroid/content/Context;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    iput-object v3, v5, LQg;->f:Ljava/lang/Object;

    iput-object v3, v5, LQg;->g:Landroid/content/Context;

    iput-object v3, v5, LQg;->h:LIZ;

    iput v9, v5, LQg;->k:I

    invoke-virtual {v15, v5}, LXI0;->b(LQg;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_8

    goto :goto_6

    :catchall_1
    move-exception v0

    iput-object v0, v5, LQg;->f:Ljava/lang/Object;

    iput-object v3, v5, LQg;->g:Landroid/content/Context;

    iput-object v3, v5, LQg;->h:LIZ;

    iput v8, v5, LQg;->k:I

    invoke-virtual {v15, v5}, LXI0;->b(LQg;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v6, :cond_a

    goto :goto_6

    :cond_a
    :goto_5
    invoke-static {}, LNc2;->a()V

    throw v0

    :catch_0
    iput-object v3, v5, LQg;->f:Ljava/lang/Object;

    iput-object v3, v5, LQg;->g:Landroid/content/Context;

    iput-object v3, v5, LQg;->h:LIZ;

    iput v10, v5, LQg;->k:I

    invoke-virtual {v15, v5}, LXI0;->b(LQg;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_8

    :goto_6
    return-object v6

    :goto_7
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final c(Landroid/content/Context;Ljava/lang/Object;LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p3, LRg;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LRg;

    iget v1, v0, LRg;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LRg;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LRg;

    invoke-direct {v0, p0, p3}, LRg;-><init>(LVg;LAF;)V

    :goto_0
    iget-object p3, v0, LRg;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LRg;->i:I

    sget-object v3, LTi2;->a:LTi2;

    const-string v4, "Cannot create a mutable snapshot of an read-only snapshot"

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v2, :cond_2

    if-ne v2, v5, :cond_1

    iget-object p1, v0, LRg;->f:LVg;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    instance-of p3, p2, LOg;

    iget-object v2, p0, LVg;->a:Ljava/lang/String;

    if-eqz p3, :cond_7

    iget-object p2, p0, LVg;->d:LLg0;

    iget-object p2, p2, LLg0;->c:LbK0;

    if-eqz p2, :cond_4

    iput-object p0, v0, LRg;->f:LVg;

    iput v5, v0, LRg;->i:I

    iget-object p3, p0, LVg;->f:LmD;

    check-cast p3, Loh0;

    invoke-virtual {p3, p1, p2, v2, v0}, Loh0;->c(Landroid/content/Context;Lph0;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_3

    return-object v1

    :cond_3
    move-object p1, p0

    goto :goto_1

    :cond_4
    move-object p1, p0

    move-object p3, v6

    :goto_1
    invoke-static {}, LVW1;->j()LOW1;

    move-result-object p2

    instance-of v0, p2, LT31;

    if-eqz v0, :cond_5

    check-cast p2, LT31;

    goto :goto_2

    :cond_5
    move-object p2, v6

    :goto_2
    if-eqz p2, :cond_6

    invoke-virtual {p2, v6, v6}, LT31;->C(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LT31;

    move-result-object p2

    if-eqz p2, :cond_6

    :try_start_0
    invoke-virtual {p2}, LOW1;->j()LOW1;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object p1, p1, LVg;->i:LOl1;

    invoke-virtual {p1, p3}, LOl1;->setValue(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-static {v0}, LOW1;->q(LOW1;)V

    invoke-virtual {p2}, LT31;->w()LHP;

    move-result-object p1

    invoke-virtual {p1}, LHP;->k()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {p2}, LT31;->c()V

    return-object v3

    :catchall_0
    move-exception p1

    goto :goto_3

    :catchall_1
    move-exception p1

    :try_start_3
    invoke-static {v0}, LOW1;->q(LOW1;)V

    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_3
    invoke-virtual {p2}, LT31;->c()V

    throw p1

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    instance-of p1, p2, LNg;

    if-eqz p1, :cond_a

    invoke-static {}, LVW1;->j()LOW1;

    move-result-object p1

    instance-of p3, p1, LT31;

    if-eqz p3, :cond_8

    check-cast p1, LT31;

    goto :goto_4

    :cond_8
    move-object p1, v6

    :goto_4
    if-eqz p1, :cond_9

    invoke-virtual {p1, v6, v6}, LT31;->C(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LT31;

    move-result-object p1

    if-eqz p1, :cond_9

    :try_start_4
    invoke-virtual {p1}, LOW1;->j()LOW1;

    move-result-object p3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :try_start_5
    check-cast p2, LNg;

    iget-object p2, p2, LNg;->a:Landroid/os/Bundle;

    iget-object v0, p0, LVg;->j:LOl1;

    invoke-virtual {v0, p2}, LOl1;->setValue(Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    :try_start_6
    invoke-static {p3}, LOW1;->q(LOW1;)V

    invoke-virtual {p1}, LT31;->w()LHP;

    move-result-object p2

    invoke-virtual {p2}, LHP;->k()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    invoke-virtual {p1}, LT31;->c()V

    return-object v3

    :catchall_2
    move-exception p2

    goto :goto_5

    :catchall_3
    move-exception p2

    :try_start_7
    invoke-static {p3}, LOW1;->q(LOW1;)V

    throw p2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :goto_5
    invoke-virtual {p1}, LT31;->c()V

    throw p2

    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_a
    instance-of p1, p2, LMg;

    if-eqz p1, :cond_f

    invoke-static {}, LVW1;->j()LOW1;

    move-result-object p1

    instance-of p3, p1, LT31;

    if-eqz p3, :cond_b

    check-cast p1, LT31;

    goto :goto_6

    :cond_b
    move-object p1, v6

    :goto_6
    if-eqz p1, :cond_e

    invoke-virtual {p1, v6, v6}, LT31;->C(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LT31;

    move-result-object p1

    if-eqz p1, :cond_e

    :try_start_8
    invoke-virtual {p1}, LOW1;->j()LOW1;

    move-result-object p3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    :try_start_9
    iget-object v0, p0, LVg;->k:Ljava/lang/Object;

    move-object v1, p2

    check-cast v1, LMg;

    iget-object v1, v1, LMg;->a:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_d

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_c

    move-object v6, v3

    goto :goto_7

    :cond_c
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LFI0;

    throw v6
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    :catchall_4
    move-exception p2

    goto :goto_8

    :cond_d
    :goto_7
    :try_start_a
    invoke-static {p3}, LOW1;->q(LOW1;)V

    invoke-virtual {p1}, LT31;->w()LHP;

    move-result-object p3

    invoke-virtual {p3}, LHP;->k()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    invoke-virtual {p1}, LT31;->c()V

    if-nez v6, :cond_10

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p3, "Triggering Action("

    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    check-cast p2, LMg;

    iget-object p2, p2, LMg;->a:Ljava/lang/String;

    const-string p3, ") for session("

    const-string v0, ") failed"

    invoke-static {p1, p2, p3, v2, v0}, LxM;->h(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "AppWidgetSession"

    invoke-static {p2, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    new-instance p2, Ljava/lang/Integer;

    invoke-direct {p2, p1}, Ljava/lang/Integer;-><init>(I)V

    return-object v3

    :catchall_5
    move-exception p2

    goto :goto_9

    :goto_8
    :try_start_b
    invoke-static {p3}, LOW1;->q(LOW1;)V

    throw p2
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    :goto_9
    invoke-virtual {p1}, LT31;->c()V

    throw p2

    :cond_e
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_f
    instance-of p1, p2, LPg;

    if-eqz p1, :cond_11

    check-cast p2, LPg;

    iget-object p1, p2, LPg;->a:LaB0;

    invoke-virtual {p1}, LnB0;->isActive()Z

    move-result p2

    if-eqz p2, :cond_10

    invoke-virtual {p1, v3}, LnB0;->T(Ljava/lang/Object;)Z

    :cond_10
    return-object v3

    :cond_11
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "Sent unrecognized event type "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " to AppWidgetSession"

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final d(Landroid/content/Context;Lc3;LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p3, LiR1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LiR1;

    iget v1, v0, LiR1;->l:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LiR1;->l:I

    goto :goto_0

    :cond_0
    new-instance v0, LiR1;

    invoke-direct {v0, p0, p3}, LiR1;-><init>(LVg;LAF;)V

    :goto_0
    iget-object p3, v0, LiR1;->j:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LiR1;->l:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v4, :cond_3

    if-ne v2, v3, :cond_2

    iget-object p1, v0, LiR1;->i:Ler;

    iget-object p2, v0, LiR1;->h:Lkotlin/jvm/functions/Function1;

    iget-object v2, v0, LiR1;->g:Landroid/content/Context;

    iget-object v5, v0, LiR1;->f:LVg;

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lkotlinx/coroutines/channels/ClosedReceiveChannelException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_1
    move-object p3, v2

    move-object v2, p1

    move-object p1, p3

    move-object p3, v5

    goto :goto_1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    iget-object p1, v0, LiR1;->i:Ler;

    iget-object p2, v0, LiR1;->h:Lkotlin/jvm/functions/Function1;

    iget-object v2, v0, LiR1;->g:Landroid/content/Context;

    iget-object v5, v0, LiR1;->f:LVg;

    :try_start_1
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Lkotlinx/coroutines/channels/ClosedReceiveChannelException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :cond_4
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_2
    iget-object p3, p0, LVg;->c:Ljr;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Ler;

    invoke-direct {v2, p3}, Ler;-><init>(Ljr;)V

    move-object p3, p0

    :goto_1
    iput-object p3, v0, LiR1;->f:LVg;

    iput-object p1, v0, LiR1;->g:Landroid/content/Context;

    iput-object p2, v0, LiR1;->h:Lkotlin/jvm/functions/Function1;

    iput-object v2, v0, LiR1;->i:Ler;

    iput v4, v0, LiR1;->l:I

    invoke-virtual {v2, v0}, Ler;->a(LAF;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v1, :cond_5

    goto :goto_3

    :cond_5
    move-object v6, v2

    move-object v2, p1

    move-object p1, v6

    move-object v6, v5

    move-object v5, p3

    move-object p3, v6

    :goto_2
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    if-eqz p3, :cond_6

    invoke-virtual {p1}, Ler;->c()Ljava/lang/Object;

    move-result-object p3

    invoke-interface {p2, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v5, v0, LiR1;->f:LVg;

    iput-object v2, v0, LiR1;->g:Landroid/content/Context;

    iput-object p2, v0, LiR1;->h:Lkotlin/jvm/functions/Function1;

    iput-object p1, v0, LiR1;->i:Ler;

    iput v3, v0, LiR1;->l:I

    invoke-virtual {v5, v2, p3, v0}, LVg;->c(Landroid/content/Context;Ljava/lang/Object;LAF;)Ljava/lang/Object;

    move-result-object p3
    :try_end_2
    .catch Lkotlinx/coroutines/channels/ClosedReceiveChannelException; {:try_start_2 .. :try_end_2} :catch_0

    if-ne p3, v1, :cond_1

    :goto_3
    return-object v1

    :catch_0
    :cond_6
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final e(Ljava/lang/Object;LAF;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LVg;->c:Ljr;

    invoke-interface {v0, p2, p1}, LhQ1;->b(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final f(LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p1, LUg;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LUg;

    iget v1, v0, LUg;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LUg;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LUg;

    invoke-direct {v0, p0, p1}, LUg;-><init>(LVg;LAF;)V

    :goto_0
    iget-object p1, v0, LUg;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LUg;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, LUg;->f:LPg;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, LPg;

    new-instance v2, LaB0;

    iget-object v4, p0, LVg;->l:LaB0;

    invoke-direct {v2, v4}, LaB0;-><init>(LZA0;)V

    invoke-direct {p1, v2}, LPg;-><init>(LaB0;)V

    iput-object p1, v0, LUg;->f:LPg;

    iput v3, v0, LUg;->i:I

    invoke-virtual {p0, p1, v0}, LVg;->e(Ljava/lang/Object;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p1

    :goto_1
    iget-object p1, v0, LPg;->a:LaB0;

    return-object p1
.end method
