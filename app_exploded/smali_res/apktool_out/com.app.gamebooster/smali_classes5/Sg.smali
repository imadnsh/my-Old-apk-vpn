.class public final LSg;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LVg;

.field public final synthetic i:Landroid/content/Context;

.field public final synthetic j:LV31;


# direct methods
.method public constructor <init>(LVg;Landroid/content/Context;LV31;LyF;)V
    .locals 0

    iput-object p1, p0, LSg;->h:LVg;

    iput-object p2, p0, LSg;->i:Landroid/content/Context;

    iput-object p3, p0, LSg;->j:LV31;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, LSg;

    iget-object v1, p0, LSg;->i:Landroid/content/Context;

    iget-object v2, p0, LSg;->j:LV31;

    iget-object v3, p0, LSg;->h:LVg;

    invoke-direct {v0, v3, v1, v2, p2}, LSg;-><init>(LVg;Landroid/content/Context;LV31;LyF;)V

    iput-object p1, v0, LSg;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lts1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LSg;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LSg;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LSg;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LSg;->f:I

    iget-object v2, p0, LSg;->i:Landroid/content/Context;

    iget-object v3, p0, LSg;->h:LVg;

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v1, :cond_1

    if-ne v1, v4, :cond_0

    iget-object v0, p0, LSg;->g:Ljava/lang/Object;

    check-cast v0, Lts1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LSg;->g:Ljava/lang/Object;

    check-cast p1, Lts1;

    iget-object v1, v3, LVg;->i:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_3

    iget-object v1, v3, LVg;->d:LLg0;

    iget-object v1, v1, LLg0;->c:LbK0;

    if-eqz v1, :cond_3

    iget-object v6, v3, LVg;->f:LmD;

    iget-object v7, v3, LVg;->a:Ljava/lang/String;

    iput-object p1, p0, LSg;->g:Ljava/lang/Object;

    iput v4, p0, LSg;->f:I

    check-cast v6, Loh0;

    invoke-virtual {v6, v2, v1, v7, p0}, Loh0;->c(Landroid/content/Context;Lph0;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_2

    return-object v0

    :cond_2
    move-object v0, p1

    move-object p1, v1

    goto :goto_0

    :cond_3
    move-object v0, p1

    move-object p1, v5

    :goto_0
    iget-object v1, p0, LSg;->j:LV31;

    invoke-static {}, LVW1;->j()LOW1;

    move-result-object v6

    instance-of v7, v6, LT31;

    if-eqz v7, :cond_4

    check-cast v6, LT31;

    goto :goto_1

    :cond_4
    move-object v6, v5

    :goto_1
    if-eqz v6, :cond_b

    invoke-virtual {v6, v5, v5}, LT31;->C(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LT31;

    move-result-object v5

    if-eqz v5, :cond_b

    :try_start_0
    invoke-virtual {v5}, LOW1;->j()LOW1;

    move-result-object v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v7, v3, LVg;->e:LLg;

    iget-object v8, v3, LVg;->j:LOl1;

    iget v9, v7, LLg;->a:I

    const/high16 v10, -0x80000000

    const/4 v11, 0x0

    if-gt v10, v9, :cond_5

    const/4 v10, -0x1

    if-ge v9, v10, :cond_5

    move v11, v4

    :cond_5
    if-nez v11, :cond_9

    const-string v9, "appwidget"

    invoke-virtual {v2, v9}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v9

    const-string v10, "null cannot be cast to non-null type android.appwidget.AppWidgetManager"

    invoke-static {v9, v10}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v9, Landroid/appwidget/AppWidgetManager;

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    iget v10, v7, LLg;->a:I

    invoke-virtual {v9, v10}, Landroid/appwidget/AppWidgetManager;->getAppWidgetInfo(I)Landroid/appwidget/AppWidgetProviderInfo;

    move-result-object v10

    if-nez v10, :cond_6

    const-wide/16 v10, 0x0

    goto :goto_3

    :cond_6
    iget v11, v10, Landroid/appwidget/AppWidgetProviderInfo;->minWidth:I

    iget v12, v10, Landroid/appwidget/AppWidgetProviderInfo;->resizeMode:I

    and-int/2addr v4, v12

    const v12, 0x7fffffff

    if-eqz v4, :cond_7

    iget v4, v10, Landroid/appwidget/AppWidgetProviderInfo;->minResizeWidth:I

    goto :goto_2

    :cond_7
    move v4, v12

    :goto_2
    invoke-static {v11, v4}, Ljava/lang/Math;->min(II)I

    move-result v4

    iget v11, v10, Landroid/appwidget/AppWidgetProviderInfo;->minHeight:I

    iget v13, v10, Landroid/appwidget/AppWidgetProviderInfo;->resizeMode:I

    and-int/lit8 v13, v13, 0x2

    if-eqz v13, :cond_8

    iget v12, v10, Landroid/appwidget/AppWidgetProviderInfo;->minResizeHeight:I

    :cond_8
    invoke-static {v11, v12}, Ljava/lang/Math;->min(II)I

    move-result v10

    int-to-float v4, v4

    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr v4, v2

    int-to-float v10, v10

    div-float/2addr v10, v2

    invoke-static {v4, v10}, Lrh0;->b(FF)J

    move-result-wide v10

    :goto_3
    new-instance v2, LJV;

    invoke-direct {v2, v10, v11}, LJV;-><init>(J)V

    invoke-interface {v1, v2}, LV31;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v8}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/os/Bundle;

    if-nez v1, :cond_9

    iget v1, v7, LLg;->a:I

    invoke-virtual {v9, v1}, Landroid/appwidget/AppWidgetManager;->getAppWidgetOptions(I)Landroid/os/Bundle;

    move-result-object v1

    invoke-virtual {v8, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    goto :goto_4

    :catchall_0
    move-exception p1

    goto :goto_5

    :cond_9
    :goto_4
    if-eqz p1, :cond_a

    iget-object v1, v3, LVg;->i:LOl1;

    invoke-virtual {v1, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_a
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, p1}, Lts1;->setValue(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-static {v6}, LOW1;->q(LOW1;)V

    invoke-virtual {v5}, LT31;->w()LHP;

    move-result-object p1

    invoke-virtual {p1}, LHP;->k()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    invoke-virtual {v5}, LT31;->c()V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_1
    move-exception p1

    goto :goto_6

    :goto_5
    :try_start_3
    invoke-static {v6}, LOW1;->q(LOW1;)V

    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_6
    invoke-virtual {v5}, LT31;->c()V

    throw p1

    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot create a mutable snapshot of an read-only snapshot"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
