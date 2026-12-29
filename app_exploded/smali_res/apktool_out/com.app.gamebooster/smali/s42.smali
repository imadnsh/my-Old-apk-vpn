.class public final Ls42;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public g:LXl0;

.field public h:I

.field public final synthetic i:Lcom/onesignal/core/services/SyncJobService;

.field public final synthetic j:Landroid/app/job/JobParameters;


# direct methods
.method public constructor <init>(Lcom/onesignal/core/services/SyncJobService;Landroid/app/job/JobParameters;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/onesignal/core/services/SyncJobService;",
            "Landroid/app/job/JobParameters;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Ls42;->i:Lcom/onesignal/core/services/SyncJobService;

    iput-object p2, p0, Ls42;->j:Landroid/app/job/JobParameters;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, Ls42;

    iget-object v1, p0, Ls42;->i:Lcom/onesignal/core/services/SyncJobService;

    iget-object v2, p0, Ls42;->j:Landroid/app/job/JobParameters;

    invoke-direct {v0, v1, v2, p1}, Ls42;-><init>(Lcom/onesignal/core/services/SyncJobService;Landroid/app/job/JobParameters;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Ls42;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Ls42;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Ls42;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    const-string v0, "LollipopSyncRunnable:JobFinished needsJobReschedule: "

    sget-object v1, LTG;->a:LTG;

    iget v2, p0, Ls42;->h:I

    const/4 v3, 0x0

    iget-object v4, p0, Ls42;->j:Landroid/app/job/JobParameters;

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x2

    iget-object v7, p0, Ls42;->i:Lcom/onesignal/core/services/SyncJobService;

    const/4 v8, 0x0

    const/4 v9, 0x1

    if-eqz v2, :cond_2

    if-eq v2, v9, :cond_1

    if-ne v2, v6, :cond_0

    iget v1, p0, Ls42;->f:I

    iget-object v2, p0, Ls42;->g:LXl0;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget v2, p0, Ls42;->f:I

    :try_start_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception p1

    move v1, v2

    goto/16 :goto_4

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_2
    iput v8, p0, Ls42;->f:I

    iput v9, p0, Ls42;->h:I

    invoke-static {v7, p0}, Lre1;->h(Landroid/content/Context;LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    if-ne p1, v1, :cond_3

    goto :goto_2

    :cond_3
    move v2, v8

    :goto_0
    :try_start_3
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-nez p1, :cond_5

    if-eqz v2, :cond_4

    move v8, v9

    :cond_4
    invoke-virtual {v7, v4, v8}, Landroid/app/job/JobService;->jobFinished(Landroid/app/job/JobParameters;Z)V

    return-object v5

    :cond_5
    :try_start_4
    sget-object p1, Lre1;->a:Lre1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->e()LYo0;

    move-result-object p1

    const-class v10, LXl0;

    invoke-interface {p1, v10}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LXl0;

    iput-object p1, p0, Ls42;->g:LXl0;

    iput v2, p0, Ls42;->f:I

    iput v6, p0, Ls42;->h:I

    move-object v6, p1

    check-cast v6, Lzl;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v10, LDl;

    invoke-direct {v10, v6, v3}, LDl;-><init>(Lzl;LyF;)V

    invoke-static {v10, p0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v6
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    if-ne v6, v1, :cond_6

    goto :goto_1

    :cond_6
    move-object v6, v5

    :goto_1
    if-ne v6, v1, :cond_7

    :goto_2
    return-object v1

    :cond_7
    move v1, v2

    move-object v2, p1

    :goto_3
    :try_start_5
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object v0, v2

    check-cast v0, Lzl;

    iget-boolean v0, v0, Lzl;->c:Z

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v3}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object p1, v2

    check-cast p1, Lzl;

    iget-boolean v1, p1, Lzl;->c:Z

    check-cast v2, Lzl;

    iput-boolean v8, v2, Lzl;->c:Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    invoke-virtual {v7, v4, v1}, Landroid/app/job/JobService;->jobFinished(Landroid/app/job/JobParameters;Z)V

    return-object v5

    :catchall_2
    move-exception p1

    move v1, v8

    :goto_4
    if-eqz v1, :cond_8

    move v8, v9

    :cond_8
    invoke-virtual {v7, v4, v8}, Landroid/app/job/JobService;->jobFinished(Landroid/app/job/JobParameters;Z)V

    throw p1
.end method
