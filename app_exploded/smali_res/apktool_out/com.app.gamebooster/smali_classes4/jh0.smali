.class public final Ljh0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/RemoteViewsService$RemoteViewsFactory;


# instance fields
.field public final a:Landroidx/glance/appwidget/GlanceRemoteViewsService;

.field public final b:I

.field public final c:I

.field public final d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/glance/appwidget/GlanceRemoteViewsService;IILjava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ljh0;->a:Landroidx/glance/appwidget/GlanceRemoteViewsService;

    iput p2, p0, Ljh0;->b:I

    iput p3, p0, Ljh0;->c:I

    iput-object p4, p0, Ljh0;->d:Ljava/lang/String;

    return-void
.end method

.method public static final a(Ljh0;LLg;LAF;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p2, Lhh0;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lhh0;

    iget v1, v0, Lhh0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lhh0;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lhh0;

    invoke-direct {v0, p0, p2}, Lhh0;-><init>(Ljh0;LAF;)V

    :goto_0
    iget-object p2, v0, Lhh0;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lhh0;->i:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x3

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v2, :cond_4

    if-eq v2, v5, :cond_3

    const/4 p0, 0x2

    if-eq v2, p0, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    check-cast p2, LZA0;

    goto :goto_3

    :cond_3
    iget-object p0, v0, Lhh0;->f:Ljh0;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Ljh0;->a:Landroidx/glance/appwidget/GlanceRemoteViewsService;

    invoke-static {p2}, Landroid/appwidget/AppWidgetManager;->getInstance(Landroid/content/Context;)Landroid/appwidget/AppWidgetManager;

    move-result-object p2

    iget v2, p0, Ljh0;->b:I

    invoke-virtual {p2, v2}, Landroid/appwidget/AppWidgetManager;->getAppWidgetInfo(I)Landroid/appwidget/AppWidgetProviderInfo;

    move-result-object p2

    if-eqz p2, :cond_5

    iget-object p2, p2, Landroid/appwidget/AppWidgetProviderInfo;->provider:Landroid/content/ComponentName;

    if-eqz p2, :cond_5

    invoke-virtual {p2}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_5

    invoke-static {p2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {p2, v6}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object p2

    invoke-virtual {p2, v6}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    const-string v2, "null cannot be cast to non-null type androidx.glance.appwidget.GlanceAppWidgetReceiver"

    invoke-static {p2, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, Lch0;

    invoke-virtual {p2}, Lch0;->b()LLg0;

    move-result-object p2

    goto :goto_1

    :cond_5
    move-object p2, v6

    :goto_1
    if-eqz p2, :cond_7

    sget-object v2, LxR1;->a:LwR1;

    new-instance v7, Lih0;

    invoke-direct {v7, p0, p1, p2, v6}, Lih0;-><init>(Ljh0;LLg;LLg0;LyF;)V

    iput-object p0, v0, Lhh0;->f:Ljh0;

    iput v5, v0, Lhh0;->i:I

    invoke-virtual {v2, v7, v0}, LwR1;->a(Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_6

    goto :goto_4

    :cond_6
    :goto_2
    check-cast p2, LZA0;

    if-nez p2, :cond_8

    :cond_7
    sget-object p1, Landroidx/glance/appwidget/UnmanagedSessionReceiver;->a:La91;

    iget p0, p0, Ljh0;->b:I

    invoke-static {p0}, La91;->m(I)V

    move-object p2, v6

    :cond_8
    :goto_3
    if-eqz p2, :cond_9

    iput-object v6, v0, Lhh0;->f:Ljh0;

    iput v4, v0, Lhh0;->i:I

    invoke-interface {p2, v0}, LZA0;->C(LAF;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v1, :cond_9

    :goto_4
    return-object v1

    :cond_9
    return-object v3
.end method


# virtual methods
.method public final b()LAG1;
    .locals 5

    sget-object v0, Landroidx/glance/appwidget/GlanceRemoteViewsService;->a:LO5;

    iget v0, p0, Ljh0;->b:I

    iget v1, p0, Ljh0;->c:I

    iget-object v2, p0, Ljh0;->d:Ljava/lang/String;

    sget-object v3, Landroidx/glance/appwidget/GlanceRemoteViewsService;->a:LO5;

    monitor-enter v3

    :try_start_0
    iget-object v4, v3, LO5;->b:Ljava/lang/Object;

    check-cast v4, Ljava/util/LinkedHashMap;

    invoke-static {v0, v1, v2}, LO5;->p(IILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LAG1;

    if-nez v0, :cond_0

    sget-object v0, LAG1;->d:LAG1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v3

    return-object v0

    :goto_1
    monitor-exit v3

    throw v0
.end method

.method public final getCount()I
    .locals 1

    invoke-virtual {p0}, Ljh0;->b()LAG1;

    move-result-object v0

    iget-object v0, v0, LAG1;->a:[J

    array-length v0, v0

    return v0
.end method

.method public final getItemId(I)J
    .locals 3

    :try_start_0
    invoke-virtual {p0}, Ljh0;->b()LAG1;

    move-result-object v0

    iget-object v0, v0, LAG1;->a:[J

    aget-wide v1, v0, p1
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    return-wide v1

    :catch_0
    const-wide/16 v0, -0x1

    return-wide v0
.end method

.method public final bridge synthetic getLoadingView()Landroid/widget/RemoteViews;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final getViewAt(I)Landroid/widget/RemoteViews;
    .locals 2

    :try_start_0
    invoke-virtual {p0}, Ljh0;->b()LAG1;

    move-result-object v0

    iget-object v0, v0, LAG1;->b:[Landroid/widget/RemoteViews;

    aget-object p1, v0, p1
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    new-instance p1, Landroid/widget/RemoteViews;

    iget-object v0, p0, Ljh0;->a:Landroidx/glance/appwidget/GlanceRemoteViewsService;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    const v1, 0x7f0d01ee

    invoke-direct {p1, v0, v1}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    return-object p1
.end method

.method public final getViewTypeCount()I
    .locals 1

    invoke-virtual {p0}, Ljh0;->b()LAG1;

    move-result-object v0

    iget v0, v0, LAG1;->c:I

    return v0
.end method

.method public final hasStableIds()Z
    .locals 1

    invoke-virtual {p0}, Ljh0;->b()LAG1;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return v0
.end method

.method public final onCreate()V
    .locals 0

    return-void
.end method

.method public final onDataSetChanged()V
    .locals 2

    new-instance v0, Lgh0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lgh0;-><init>(Ljh0;LyF;)V

    invoke-static {v0}, Lth0;->U(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    return-void
.end method

.method public final onDestroy()V
    .locals 5

    sget-object v0, Landroidx/glance/appwidget/GlanceRemoteViewsService;->a:LO5;

    iget v0, p0, Ljh0;->b:I

    iget v1, p0, Ljh0;->c:I

    iget-object v2, p0, Ljh0;->d:Ljava/lang/String;

    sget-object v3, Landroidx/glance/appwidget/GlanceRemoteViewsService;->a:LO5;

    monitor-enter v3

    :try_start_0
    iget-object v4, v3, LO5;->b:Ljava/lang/Object;

    check-cast v4, Ljava/util/LinkedHashMap;

    invoke-static {v0, v1, v2}, LO5;->p(IILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v4, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v3

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v3

    throw v0
.end method
