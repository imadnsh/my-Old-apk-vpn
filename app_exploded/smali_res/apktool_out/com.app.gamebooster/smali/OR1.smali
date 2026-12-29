.class public final LOR1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:Ljava/lang/Object;

.field public g:I

.field public final synthetic h:Landroidx/glance/session/SessionWorker;

.field public final synthetic i:LOb2;


# direct methods
.method public constructor <init>(LyF;LOb2;Landroidx/glance/session/SessionWorker;)V
    .locals 0

    iput-object p3, p0, LOR1;->h:Landroidx/glance/session/SessionWorker;

    iput-object p2, p0, LOR1;->i:LOb2;

    const/4 p2, 0x1

    invoke-direct {p0, p2, p1}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, LOR1;

    iget-object v1, p0, LOR1;->h:Landroidx/glance/session/SessionWorker;

    iget-object v2, p0, LOR1;->i:LOb2;

    invoke-direct {v0, p1, v2, v1}, LOR1;-><init>(LyF;LOb2;Landroidx/glance/session/SessionWorker;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LOR1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LOR1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LOR1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget-object v6, p0, LOR1;->h:Landroidx/glance/session/SessionWorker;

    iget-object v0, v6, Landroidx/glance/session/SessionWorker;->e:Ljava/lang/String;

    sget-object v7, LTG;->a:LTG;

    iget v1, p0, LOR1;->g:I

    const/4 v8, 0x4

    const/4 v9, 0x3

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v10, 0x0

    if-eqz v1, :cond_4

    if-eq v1, v3, :cond_3

    if-eq v1, v2, :cond_2

    if-eq v1, v9, :cond_1

    if-eq v1, v8, :cond_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_0
    iget-object v0, p0, LOR1;->f:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_2
    iget-object v0, p0, LOR1;->f:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LVg;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_3

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v1, p1

    goto :goto_0

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v1, v6, Landroidx/glance/session/SessionWorker;->b:LrR1;

    new-instance v4, LNR1;

    invoke-direct {v4, v6, v10}, LNR1;-><init>(Landroidx/glance/session/SessionWorker;LyF;)V

    iput v3, p0, LOR1;->g:I

    check-cast v1, LwR1;

    invoke-virtual {v1, v4, p0}, LwR1;->a(Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v7, :cond_5

    goto/16 :goto_4

    :cond_5
    :goto_0
    check-cast v1, LVg;

    if-nez v1, :cond_7

    iget-object v1, v6, Landroidx/glance/session/SessionWorker;->a:Landroidx/work/WorkerParameters;

    iget v1, v1, Landroidx/work/WorkerParameters;->e:I

    if-eqz v1, :cond_6

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "SessionWorker attempted restart but Session is not available for "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "GlanceSessionWorker"

    invoke-static {v1, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0

    :cond_6
    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "No session available for key "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_7
    :try_start_1
    iget-object v0, p0, LOR1;->i:LOb2;

    invoke-virtual {v6}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    move-object v4, v3

    iget-object v3, v6, Landroidx/glance/session/SessionWorker;->c:LLb2;

    move-object v11, v4

    new-instance v4, Llm1;

    invoke-direct {v4, v6}, Llm1;-><init>(Landroidx/glance/session/SessionWorker;)V

    iput-object v1, p0, LOR1;->f:Ljava/lang/Object;

    iput v2, p0, LOR1;->g:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    move-object v5, p0

    move-object v2, v1

    move-object v1, v11

    :try_start_2
    invoke-static/range {v0 .. v5}, LY51;->f(LOb2;Landroid/content/Context;LVg;LLb2;Llm1;LAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-ne v0, v7, :cond_8

    goto :goto_4

    :cond_8
    move-object v1, v2

    :goto_1
    sget-object v0, Lr91;->a:Lr91;

    new-instance v2, LMR1;

    invoke-direct {v2, v6, v1, v10}, LMR1;-><init>(Landroidx/glance/session/SessionWorker;LVg;LyF;)V

    iput-object v10, p0, LOR1;->f:Ljava/lang/Object;

    iput v9, p0, LOR1;->g:I

    invoke-static {v0, v2, p0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v7, :cond_9

    goto :goto_4

    :cond_9
    :goto_2
    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0

    :catchall_1
    move-exception v0

    move-object v1, v2

    goto :goto_3

    :catchall_2
    move-exception v0

    move-object v2, v1

    :goto_3
    sget-object v2, Lr91;->a:Lr91;

    new-instance v3, LMR1;

    invoke-direct {v3, v6, v1, v10}, LMR1;-><init>(Landroidx/glance/session/SessionWorker;LVg;LyF;)V

    iput-object v0, p0, LOR1;->f:Ljava/lang/Object;

    iput v8, p0, LOR1;->g:I

    invoke-static {v2, v3, p0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v7, :cond_a

    :goto_4
    return-object v7

    :cond_a
    :goto_5
    throw v0
.end method
