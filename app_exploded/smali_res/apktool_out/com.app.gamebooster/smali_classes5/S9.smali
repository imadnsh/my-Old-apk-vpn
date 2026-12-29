.class public final LS9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldn0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS9$b;
    }
.end annotation


# static fields
.field public static final synthetic k:I


# instance fields
.field public final a:Len0;

.field public final b:Lkn0;

.field public final c:J

.field public final d:Lte0;

.field public final e:Landroid/os/Handler;

.field public final f:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final g:LZd;

.field public h:Ljava/lang/Thread;

.field public i:LR9;

.field public j:LR9;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LS9$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LS9$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Len0;Lkn0;JJJLte0;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Len0;",
            "Lkn0;",
            "JJJ",
            "Lte0;",
            ")V"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p9

    const-string v4, "crashReporter"

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "logger"

    invoke-static {v2, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "isAppInForeground"

    invoke-static {v3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object v1, v0, LS9;->a:Len0;

    .line 3
    iput-object v2, v0, LS9;->b:Lkn0;

    move-wide/from16 v8, p5

    .line 4
    iput-wide v8, v0, LS9;->c:J

    .line 5
    iput-object v3, v0, LS9;->d:Lte0;

    .line 6
    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v1, v0, LS9;->e:Landroid/os/Handler;

    .line 7
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v1, v0, LS9;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 8
    new-instance v5, LZd;

    .line 9
    new-instance v1, LPs;

    const/4 v2, 0x6

    invoke-direct {v1, v2}, LPs;-><init>(I)V

    const-wide/16 v12, 0x7d0

    const-wide/16 v14, 0x7530

    move-wide/from16 v6, p3

    move-wide/from16 v10, p7

    move-object/from16 v16, v1

    .line 10
    invoke-direct/range {v5 .. v16}, LZd;-><init>(JJJJJLL11;)V

    iput-object v5, v0, LS9;->g:LZd;

    return-void
.end method

.method public synthetic constructor <init>(Len0;Lkn0;JJJLte0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 12

    and-int/lit8 v0, p10, 0x4

    if-eqz v0, :cond_0

    const-wide/16 v0, 0x1388

    move-wide v5, v0

    goto :goto_0

    :cond_0
    move-wide v5, p3

    :goto_0
    and-int/lit8 v0, p10, 0x8

    if-eqz v0, :cond_1

    const-wide/16 v0, 0x7d0

    move-wide v7, v0

    goto :goto_1

    :cond_1
    move-wide/from16 v7, p5

    :goto_1
    and-int/lit8 v0, p10, 0x10

    if-eqz v0, :cond_2

    const-wide/16 v0, 0x2710

    move-wide v9, v0

    goto :goto_2

    :cond_2
    move-wide/from16 v9, p7

    :goto_2
    and-int/lit8 v0, p10, 0x20

    if-eqz v0, :cond_3

    .line 11
    sget-object v0, LS9$a;->i:LS9$a;

    move-object v11, v0

    :goto_3
    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    goto :goto_4

    :cond_3
    move-object/from16 v11, p9

    goto :goto_3

    .line 12
    :goto_4
    invoke-direct/range {v2 .. v11}, LS9;-><init>(Len0;Lkn0;JJJLte0;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 22

    move-object/from16 v1, p0

    iget-object v0, v1, LS9;->j:LR9;

    if-nez v0, :cond_0

    goto/16 :goto_6

    :cond_0
    iget-object v2, v1, LS9;->e:Landroid/os/Handler;

    invoke-virtual {v2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    iget-wide v4, v1, LS9;->c:J

    invoke-static {v4, v5}, Ljava/lang/Thread;->sleep(J)V

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v4

    sub-long/2addr v4, v2

    iget-object v2, v1, LS9;->b:Lkn0;

    :try_start_0
    iget-object v0, v1, LS9;->d:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "AndroidLogAnrDetector: could not resolve app state ("

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "), assuming foreground"

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    move-object v6, v2

    check-cast v6, LU9;

    invoke-virtual {v6, v0}, LU9;->a(Ljava/lang/String;)V

    const/4 v0, 0x1

    :goto_0
    iget-object v6, v1, LS9;->g:LZd;

    iget-wide v7, v6, LZd;->b:J

    iget-object v9, v6, LZd;->h:Ljava/util/concurrent/atomic/AtomicLong;

    iget-object v10, v6, LZd;->i:Ljava/util/concurrent/atomic/AtomicLong;

    iget-object v11, v6, LZd;->g:Ljava/util/concurrent/atomic/AtomicLong;

    iget-object v12, v6, LZd;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v13, 0x0

    invoke-virtual {v12, v13}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result v12

    if-nez v12, :cond_9

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v16

    invoke-virtual {v11}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    move-result-wide v18

    sub-long v14, v16, v18

    move-wide/from16 v16, v14

    iget-wide v13, v6, LZd;->d:J

    move-wide/from16 v18, v13

    iget-wide v12, v6, LZd;->a:J

    move-wide/from16 v20, v4

    iget-wide v3, v6, LZd;->c:J

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    move-wide v12, v3

    :goto_1
    sub-long v3, v20, v7

    cmp-long v3, v3, v18

    if-lez v3, :cond_2

    sget-object v0, LVo;->FROZEN_PROCESS:LVo;

    goto :goto_2

    :cond_2
    cmp-long v3, v16, v12

    if-gtz v3, :cond_3

    sget-object v0, LVo;->RESPONSIVE:LVo;

    goto :goto_2

    :cond_3
    if-eqz v0, :cond_4

    sget-object v0, LVo;->FOREGROUND_ANR:LVo;

    goto :goto_2

    :cond_4
    sget-object v0, LVo;->BACKGROUND_WARNING:LVo;

    :goto_2
    sget-object v3, Lae;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v3, v0

    const/4 v5, 0x1

    if-eq v0, v5, :cond_8

    const/4 v3, 0x2

    if-eq v0, v3, :cond_7

    const/4 v3, 0x3

    if-eq v0, v3, :cond_6

    const/4 v3, 0x4

    if-ne v0, v3, :cond_5

    move-wide/from16 v3, v16

    const/4 v12, 0x0

    invoke-virtual {v6, v3, v4, v10, v12}, LZd;->a(JLjava/util/concurrent/atomic/AtomicLong;Z)Lge;

    move-result-object v0

    goto :goto_3

    :cond_5
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_6
    move-wide/from16 v3, v16

    const/4 v5, 0x1

    invoke-virtual {v6, v3, v4, v9, v5}, LZd;->a(JLjava/util/concurrent/atomic/AtomicLong;Z)Lge;

    move-result-object v0

    goto :goto_3

    :cond_7
    const-wide/16 v3, 0x0

    invoke-virtual {v9, v3, v4}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    invoke-virtual {v10, v3, v4}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    sget-object v0, Lfe;->a:Lfe;

    goto :goto_3

    :cond_8
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v3

    invoke-virtual {v11, v3, v4}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    new-instance v0, Lee;

    move-wide/from16 v3, v20

    invoke-direct {v0, v3, v4, v7, v8}, Lee;-><init>(JJ)V

    goto :goto_3

    :cond_9
    :try_start_1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v3

    invoke-virtual {v11, v3, v4}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    const-wide/16 v3, 0x0

    invoke-virtual {v9, v3, v4}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    invoke-virtual {v10, v3, v4}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    sget-object v0, Lfe;->a:Lfe;

    :goto_3
    instance-of v3, v0, Lfe;

    if-nez v3, :cond_f

    instance-of v3, v0, Lee;

    if-eqz v3, :cond_a

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "AndroidLogAnrDetector: watchdog overslept "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    check-cast v0, Lee;

    iget-wide v4, v0, Lee;->a:J

    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v4, "ms (expected "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v4, v0, Lee;->b:J

    const-string v0, "ms); process was frozen, not blocked"

    invoke-static {v4, v5, v0, v3}, LGD0;->i(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    check-cast v2, LU9;

    invoke-virtual {v2, v0}, LU9;->a(Ljava/lang/String;)V

    goto/16 :goto_6

    :cond_a
    instance-of v3, v0, Lce;

    if-eqz v3, :cond_b

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "AndroidLogAnrDetector: block still ongoing ("

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    check-cast v0, Lce;

    iget-wide v4, v0, Lce;->a:J

    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v4, "ms), already reported "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v4, v0, Lce;->b:J

    const-string v0, "ms ago"

    invoke-static {v4, v5, v0, v3}, LGD0;->i(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    check-cast v2, LU9;

    invoke-virtual {v2, v0}, LU9;->a(Ljava/lang/String;)V

    goto/16 :goto_6

    :cond_b
    instance-of v3, v0, Lde;

    const-string v4, "getName(...)"

    iget-object v6, v1, LS9;->a:Len0;

    const-string v7, "getThread(...)"

    if-eqz v3, :cond_d

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v8, "AndroidLogAnrDetector: ANR detected! Main thread unresponsive for "

    invoke-direct {v3, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    check-cast v0, Lde;

    iget-wide v8, v0, Lde;->a:J

    const-string v10, "ms (foreground)"

    invoke-static {v8, v9, v10, v3}, LGD0;->i(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v3

    move-object v8, v2

    check-cast v8, LU9;

    invoke-virtual {v8, v3}, LU9;->c(Ljava/lang/String;)V

    iget-wide v9, v0, Lde;->a:J

    :try_start_2
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-static {v0, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v3}, LR81;->J([Ljava/lang/StackTraceElement;)Z

    move-result v7

    if-nez v7, :cond_c

    const-string v0, "AndroidLogAnrDetector: ANR not OneSignal-related, skipping report"

    check-cast v2, LU9;

    invoke-virtual {v2, v0}, LU9;->a(Ljava/lang/String;)V

    goto/16 :goto_6

    :catchall_2
    move-exception v0

    goto :goto_4

    :cond_c
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v7, "Application Not Responding: Main thread blocked for "

    invoke-direct {v4, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v7, "ms"

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance v7, LfH;

    const-string v9, "ApplicationNotRespondingException"

    invoke-static {v9, v4, v3}, LC90;->H(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/StackTraceElement;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v7, v0, v9, v4, v3}, LfH;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    check-cast v6, LLR0;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LkS0;->FATAL:LkS0;

    const/4 v5, 0x1

    invoke-virtual {v6, v7, v0, v5}, LLR0;->a(LfH;LkS0;Z)V

    const-string v0, "AndroidLogAnrDetector: ANR report saved"

    check-cast v2, LU9;

    invoke-virtual {v2, v0}, LU9;->c(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto/16 :goto_6

    :goto_4
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "AndroidLogAnrDetector: failed to report ANR: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v8, v0}, LU9;->b(Ljava/lang/String;)V

    goto :goto_6

    :cond_d
    instance-of v3, v0, Lbe;

    if-eqz v3, :cond_f

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "AndroidLogAnrDetector: main thread blocked "

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    check-cast v0, Lbe;

    iget-wide v8, v0, Lbe;->a:J

    const-string v5, "ms while backgrounded \u2014 warning, not ANR"

    invoke-static {v8, v9, v5, v3}, LGD0;->i(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v3

    move-object v5, v2

    check-cast v5, LU9;

    invoke-virtual {v5, v3}, LU9;->c(Ljava/lang/String;)V

    iget-wide v8, v0, Lbe;->a:J

    :try_start_3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-static {v0, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v3}, LR81;->J([Ljava/lang/StackTraceElement;)Z

    move-result v7

    if-nez v7, :cond_e

    const-string v0, "AndroidLogAnrDetector: background block not OneSignal-related, skipping"

    check-cast v2, LU9;

    invoke-virtual {v2, v0}, LU9;->a(Ljava/lang/String;)V

    goto :goto_6

    :catchall_3
    move-exception v0

    goto :goto_5

    :cond_e
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v3, v8, v9}, LC90;->n(Ljava/lang/String;[Ljava/lang/StackTraceElement;J)LfH;

    move-result-object v0

    check-cast v6, LLR0;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, LkS0;->WARN:LkS0;

    const/4 v12, 0x0

    invoke-virtual {v6, v0, v3, v12}, LLR0;->a(LfH;LkS0;Z)V

    const-string v0, "AndroidLogAnrDetector: background block warning recorded"

    check-cast v2, LU9;

    invoke-virtual {v2, v0}, LU9;->c(Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_6

    :goto_5
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "AndroidLogAnrDetector: failed to record background block: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, LU9;->b(Ljava/lang/String;)V

    :cond_f
    :goto_6
    return-void
.end method

.method public final b()V
    .locals 5

    iget-object v0, p0, LS9;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result v0

    iget-object v2, p0, LS9;->b:Lkn0;

    if-eqz v0, :cond_0

    const-string v0, "AndroidLogAnrDetector: already monitoring, skipping start"

    check-cast v2, LU9;

    invoke-virtual {v2, v0}, LU9;->d(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, p0, LS9;->g:LZd;

    iget-object v3, v0, LZd;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v0, v0, LZd;->g:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    new-instance v0, LR9;

    const/4 v3, 0x0

    invoke-direct {v0, p0, v3}, LR9;-><init>(LS9;I)V

    iput-object v0, p0, LS9;->j:LR9;

    new-instance v0, LR9;

    const/4 v3, 0x1

    invoke-direct {v0, p0, v3}, LR9;-><init>(LS9;I)V

    iput-object v0, p0, LS9;->i:LR9;

    new-instance v0, Ljava/lang/Thread;

    iget-object v3, p0, LS9;->i:LR9;

    const-string v4, "OneSignal-Log-ANR-Watchdog"

    invoke-direct {v0, v3, v4}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/Thread;->setDaemon(Z)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    iput-object v0, p0, LS9;->h:Ljava/lang/Thread;

    const-string v0, "AndroidLogAnrDetector: ANR detection started"

    check-cast v2, LU9;

    invoke-virtual {v2, v0}, LU9;->c(Ljava/lang/String;)V

    return-void
.end method

.method public final c()V
    .locals 4

    iget-object v0, p0, LS9;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result v0

    iget-object v1, p0, LS9;->b:Lkn0;

    if-nez v0, :cond_0

    const-string v0, "AndroidLogAnrDetector: not monitoring, skipping stop"

    check-cast v1, LU9;

    invoke-virtual {v1, v0}, LU9;->d(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, p0, LS9;->h:Ljava/lang/Thread;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_1
    const/4 v0, 0x0

    iput-object v0, p0, LS9;->h:Ljava/lang/Thread;

    iput-object v0, p0, LS9;->i:LR9;

    iget-object v2, p0, LS9;->j:LR9;

    if-eqz v2, :cond_2

    iget-object v3, p0, LS9;->e:Landroid/os/Handler;

    invoke-virtual {v3, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    :cond_2
    iput-object v0, p0, LS9;->j:LR9;

    const-string v0, "AndroidLogAnrDetector: ANR detection stopped"

    check-cast v1, LU9;

    invoke-virtual {v1, v0}, LU9;->c(Ljava/lang/String;)V

    return-void
.end method
