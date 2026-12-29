.class public final LMh2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/util/ArrayList;

.field public final synthetic c:Ljava/util/ArrayDeque;

.field public final synthetic d:Ljava/util/ArrayList;

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:J

.field public final synthetic i:Lei2;


# direct methods
.method public constructor <init>(Lei2;ILjava/util/ArrayList;Ljava/util/ArrayDeque;Ljava/util/ArrayList;JJJJ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LMh2;->i:Lei2;

    iput p2, p0, LMh2;->a:I

    iput-object p3, p0, LMh2;->b:Ljava/util/ArrayList;

    iput-object p4, p0, LMh2;->c:Ljava/util/ArrayDeque;

    iput-object p5, p0, LMh2;->d:Ljava/util/ArrayList;

    iput-wide p6, p0, LMh2;->e:J

    iput-wide p8, p0, LMh2;->f:J

    iput-wide p10, p0, LMh2;->g:J

    iput-wide p12, p0, LMh2;->h:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    const-string v0, "delayBeforeBatchRunStart"

    const-string v1, "delayBeforeDispatchViewUpdates"

    iget-object v2, p0, LMh2;->i:Lei2;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iget v4, p0, LMh2;->a:I

    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "BatchId"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, ": "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, ""

    const-string v4, "DispatchUI"

    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lje0;->i(Ljava/lang/String;)V

    :try_start_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v3

    iget-object v5, p0, LMh2;->b:Ljava/util/ArrayList;

    if-eqz v5, :cond_1

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LRh2;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-interface {v6}, LRh2;->c()V
    :try_end_1
    .catch Lcom/facebook/react/bridge/RetryableMountingLayerException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v6

    :try_start_2
    sget-object v7, Lei2;->A:Ljava/lang/String;

    invoke-static {v7, v6}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :catchall_1
    move-exception v0

    goto/16 :goto_4

    :catch_0
    move-exception v0

    goto/16 :goto_3

    :catch_1
    move-exception v7

    invoke-interface {v6}, LRh2;->a()I

    move-result v8

    if-nez v8, :cond_0

    invoke-interface {v6}, LRh2;->b()V

    iget-object v7, v2, Lei2;->g:Ljava/util/ArrayList;

    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    sget-object v6, Lei2;->A:Ljava/lang/String;

    new-instance v8, Lcom/facebook/react/bridge/ReactNoCrashSoftException;

    invoke-direct {v8, v7}, Lcom/facebook/react/bridge/ReactNoCrashSoftException;-><init>(Ljava/lang/Throwable;)V

    invoke-static {v6, v8}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_1
    iget-object v5, p0, LMh2;->c:Ljava/util/ArrayDeque;

    if-eqz v5, :cond_2

    invoke-virtual {v5}, Ljava/util/ArrayDeque;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lai2;

    invoke-interface {v6}, Lai2;->execute()V

    goto :goto_1

    :cond_2
    iget-object v5, p0, LMh2;->d:Ljava/util/ArrayList;

    if-eqz v5, :cond_3

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lai2;

    invoke-interface {v6}, Lai2;->execute()V

    goto :goto_2

    :cond_3
    iget-boolean v5, v2, Lei2;->n:Z

    if-eqz v5, :cond_4

    iget-wide v5, v2, Lei2;->p:J

    const-wide/16 v7, 0x0

    cmp-long v5, v5, v7

    if-nez v5, :cond_4

    iget-wide v5, p0, LMh2;->e:J

    iput-wide v5, v2, Lei2;->p:J

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v5

    iput-wide v5, v2, Lei2;->q:J

    iget-wide v7, p0, LMh2;->f:J

    iput-wide v7, v2, Lei2;->r:J

    iget-wide v7, p0, LMh2;->g:J

    iput-wide v7, v2, Lei2;->s:J

    iput-wide v3, v2, Lei2;->t:J

    iput-wide v5, v2, Lei2;->u:J

    iget-wide v3, p0, LMh2;->h:J

    iput-wide v3, v2, Lei2;->x:J

    const/4 v3, 0x0

    invoke-static {v1, v3}, Lth0;->g(Ljava/lang/String;I)V

    invoke-static {v1, v3}, Lth0;->r(Ljava/lang/String;I)V

    invoke-static {v0, v3}, Lth0;->g(Ljava/lang/String;I)V

    invoke-static {v0, v3}, Lth0;->r(Ljava/lang/String;I)V

    :cond_4
    iget-object v0, v2, Lei2;->b:LN61;

    invoke-virtual {v0}, LN61;->clearLayoutAnimation()V

    iget-object v0, v2, Lei2;->k:LE91;

    if-eqz v0, :cond_5

    check-cast v0, LFT;

    invoke-virtual {v0}, LFT;->a()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :cond_5
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_3
    const/4 v1, 0x1

    :try_start_3
    iput-boolean v1, v2, Lei2;->m:Z

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method
