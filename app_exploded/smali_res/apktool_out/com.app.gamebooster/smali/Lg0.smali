.class public abstract LLg0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LwR1;

.field public final b:LwV1;

.field public final c:LbK0;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, LxR1;->a:LwR1;

    iput-object v0, p0, LLg0;->a:LwR1;

    sget-object v0, LwV1;->a:LwV1;

    iput-object v0, p0, LLg0;->b:LwV1;

    sget-object v0, LbK0;->c:LbK0;

    iput-object v0, p0, LLg0;->c:LbK0;

    return-void
.end method

.method public static d(LLg0;Landroid/content/Context;ILAF;)Ljava/lang/Object;
    .locals 3

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LNc2;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    sget-object v0, LNc2;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "GlanceAppWidget::update"

    const/4 v1, 0x0

    sget-object v2, LOc2;->a:LOc2;

    invoke-virtual {v2, v0, v1}, LOc2;->a(Ljava/lang/String;I)V

    :cond_0
    new-instance v0, LLg;

    invoke-direct {v0, p2}, LLg;-><init>(I)V

    iget-object p2, p0, LLg0;->a:LwR1;

    new-instance v1, LKg0;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2, p0, p1}, LKg0;-><init>(LLg;LyF;LLg0;Landroid/content/Context;)V

    invoke-virtual {p2, v1, p3}, LwR1;->a(Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_1

    return-object p0

    :cond_1
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method


# virtual methods
.method public final a(Landroid/content/Context;ILAF;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p3, LGg0;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LGg0;

    iget v1, v0, LGg0;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LGg0;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, LGg0;

    invoke-direct {v0, p0, p3}, LGg0;-><init>(LLg0;LAF;)V

    :goto_0
    iget-object p3, v0, LGg0;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LGg0;->k:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x0

    packed-switch v2, :pswitch_data_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    iget-object p1, v0, LGg0;->f:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Throwable;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :pswitch_1
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_7

    :pswitch_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :pswitch_3
    iget p1, v0, LGg0;->h:I

    iget-object p2, v0, LGg0;->g:Landroid/content/Context;

    iget-object v2, v0, LGg0;->f:Ljava/lang/Object;

    check-cast v2, LLg0;

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p3

    goto/16 :goto_3

    :pswitch_4
    iget p2, v0, LGg0;->h:I

    iget-object p1, v0, LGg0;->g:Landroid/content/Context;

    iget-object v2, v0, LGg0;->f:Ljava/lang/Object;

    check-cast v2, LLg0;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :pswitch_5
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p3, LLg;

    invoke-direct {p3, p2}, LLg;-><init>(I)V

    new-instance v2, LHg0;

    invoke-direct {v2, p3, v4}, LHg0;-><init>(LLg;LyF;)V

    iput-object p0, v0, LGg0;->f:Ljava/lang/Object;

    iput-object p1, v0, LGg0;->g:Landroid/content/Context;

    iput p2, v0, LGg0;->h:I

    const/4 p3, 0x1

    iput p3, v0, LGg0;->k:I

    iget-object p3, p0, LLg0;->a:LwR1;

    invoke-virtual {p3, v2, v0}, LwR1;->a(Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_1

    goto/16 :goto_6

    :cond_1
    move-object v2, p0

    :goto_1
    :try_start_1
    iput-object v2, v0, LGg0;->f:Ljava/lang/Object;

    iput-object p1, v0, LGg0;->g:Landroid/content/Context;

    iput p2, v0, LGg0;->h:I

    const/4 p3, 0x2

    iput p3, v0, LGg0;->k:I

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v3, v1, :cond_2

    goto/16 :goto_6

    :cond_2
    move v7, p2

    move-object p2, p1

    move p1, v7

    :goto_2
    iget-object p3, v2, LLg0;->c:LbK0;

    if-eqz p3, :cond_5

    sget-object v2, Loh0;->a:Loh0;

    invoke-static {p1}, Luh0;->p(I)Ljava/lang/String;

    move-result-object p1

    iput-object v4, v0, LGg0;->f:Ljava/lang/Object;

    iput-object v4, v0, LGg0;->g:Landroid/content/Context;

    const/4 v4, 0x3

    iput v4, v0, LGg0;->k:I

    invoke-virtual {v2, p2, p3, p1, v0}, Loh0;->a(Landroid/content/Context;Lph0;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    goto :goto_6

    :catchall_1
    move-exception p3

    move v7, p2

    move-object p2, p1

    move p1, v7

    goto :goto_3

    :catch_0
    move v7, p2

    move-object p2, p1

    move p1, v7

    goto :goto_5

    :goto_3
    :try_start_2
    const-string v5, "GlanceAppWidget"

    const-string v6, "Error in user-provided deletion callback"

    invoke-static {v5, v6, p3}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    iget-object p3, v2, LLg0;->c:LbK0;

    if-eqz p3, :cond_5

    sget-object v2, Loh0;->a:Loh0;

    invoke-static {p1}, Luh0;->p(I)Ljava/lang/String;

    move-result-object p1

    iput-object v4, v0, LGg0;->f:Ljava/lang/Object;

    iput-object v4, v0, LGg0;->g:Landroid/content/Context;

    const/4 v4, 0x5

    iput v4, v0, LGg0;->k:I

    invoke-virtual {v2, p2, p3, p1, v0}, Loh0;->a(Landroid/content/Context;Lph0;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    goto :goto_6

    :catchall_2
    move-exception p3

    iget-object v2, v2, LLg0;->c:LbK0;

    if-eqz v2, :cond_4

    sget-object v3, Loh0;->a:Loh0;

    invoke-static {p1}, Luh0;->p(I)Ljava/lang/String;

    move-result-object p1

    iput-object p3, v0, LGg0;->f:Ljava/lang/Object;

    iput-object v4, v0, LGg0;->g:Landroid/content/Context;

    const/4 v4, 0x6

    iput v4, v0, LGg0;->k:I

    invoke-virtual {v3, p2, v2, p1, v0}, Loh0;->a(Landroid/content/Context;Lph0;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    goto :goto_6

    :cond_3
    move-object p1, p3

    :goto_4
    move-object p3, p1

    :cond_4
    throw p3

    :catch_1
    :goto_5
    iget-object p3, v2, LLg0;->c:LbK0;

    if-eqz p3, :cond_5

    sget-object v2, Loh0;->a:Loh0;

    invoke-static {p1}, Luh0;->p(I)Ljava/lang/String;

    move-result-object p1

    iput-object v4, v0, LGg0;->f:Ljava/lang/Object;

    iput-object v4, v0, LGg0;->g:Landroid/content/Context;

    const/4 v4, 0x4

    iput v4, v0, LGg0;->k:I

    invoke-virtual {v2, p2, p3, p1, v0}, Loh0;->a(Landroid/content/Context;Lph0;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_6
    return-object v1

    :cond_5
    :goto_7
    return-object v3

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public b()LxV1;
    .locals 1

    iget-object v0, p0, LLg0;->b:LwV1;

    return-object v0
.end method

.method public abstract c(Landroid/content/Context;LAF;)V
.end method
