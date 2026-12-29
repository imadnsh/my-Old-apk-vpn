.class public final LFQ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LYd1;
.implements Lvv2;


# static fields
.field public static final o:Ljava/lang/String;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:I

.field public final c:LTu2;

.field public final d:LB42;

.field public final e:Lr11;

.field public final f:Ljava/lang/Object;

.field public g:I

.field public final h:LDQ1;

.field public final i:Lkp;

.field public j:Landroid/os/PowerManager$WakeLock;

.field public k:Z

.field public final l:LRZ1;

.field public final m:LKG;

.field public volatile n:LaB0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "DelayMetCommandHandler"

    invoke-static {v0}, Ly80;->l(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LFQ;->o:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;ILB42;LRZ1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LFQ;->a:Landroid/content/Context;

    iput p2, p0, LFQ;->b:I

    iput-object p3, p0, LFQ;->d:LB42;

    iget-object p1, p4, LRZ1;->a:LTu2;

    iput-object p1, p0, LFQ;->c:LTu2;

    iput-object p4, p0, LFQ;->l:LRZ1;

    iget-object p1, p3, LB42;->e:LZu2;

    iget-object p1, p1, LZu2;->j:Ljd2;

    iget-object p2, p3, LB42;->b:Lv62;

    check-cast p2, Lev2;

    iget-object p3, p2, Lev2;->a:LDQ1;

    iput-object p3, p0, LFQ;->h:LDQ1;

    iget-object p3, p2, Lev2;->d:Lkp;

    iput-object p3, p0, LFQ;->i:Lkp;

    iget-object p2, p2, Lev2;->b:LKG;

    iput-object p2, p0, LFQ;->m:LKG;

    new-instance p2, Lr11;

    invoke-direct {p2, p1}, Lr11;-><init>(Ljd2;)V

    iput-object p2, p0, LFQ;->e:Lr11;

    const/4 p1, 0x0

    iput-boolean p1, p0, LFQ;->k:Z

    iput p1, p0, LFQ;->g:I

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LFQ;->f:Ljava/lang/Object;

    return-void
.end method

.method public static a(LFQ;)V
    .locals 10

    iget v0, p0, LFQ;->b:I

    iget-object v1, p0, LFQ;->i:Lkp;

    iget-object v2, p0, LFQ;->a:Landroid/content/Context;

    iget-object v3, p0, LFQ;->d:LB42;

    iget-object v4, p0, LFQ;->c:LTu2;

    iget-object v5, v4, LTu2;->a:Ljava/lang/String;

    iget v6, p0, LFQ;->g:I

    sget-object v7, LFQ;->o:Ljava/lang/String;

    const/4 v8, 0x2

    if-ge v6, v8, :cond_1

    iput v8, p0, LFQ;->g:I

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object p0

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v8, "Stopping work for WorkSpec "

    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p0, v7, v6}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    new-instance p0, Landroid/content/Intent;

    const-class v6, Landroidx/work/impl/background/systemalarm/SystemAlarmService;

    invoke-direct {p0, v2, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v8, "ACTION_STOP_WORK"

    invoke-virtual {p0, v8}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {p0, v4}, LzA;->d(Landroid/content/Intent;LTu2;)V

    new-instance v8, LQf;

    const/4 v9, 0x3

    invoke-direct {v8, v3, p0, v0, v9}, LQf;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    invoke-virtual {v1, v8}, Lkp;->execute(Ljava/lang/Runnable;)V

    iget-object p0, v3, LB42;->d:Lrs1;

    invoke-virtual {p0, v5}, Lrs1;->e(Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_0

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object p0

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "WorkSpec "

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " needs to be rescheduled"

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v7, v5}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    new-instance p0, Landroid/content/Intent;

    invoke-direct {p0, v2, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v2, "ACTION_SCHEDULE_WORK"

    invoke-virtual {p0, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {p0, v4}, LzA;->d(Landroid/content/Intent;LTu2;)V

    new-instance v2, LQf;

    const/4 v4, 0x3

    invoke-direct {v2, v3, p0, v0, v4}, LQf;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    invoke-virtual {v1, v2}, Lkp;->execute(Ljava/lang/Runnable;)V

    return-void

    :cond_0
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object p0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Processor does not have WorkSpec "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ". No need to reschedule"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v7, v0}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object p0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Already stopped work for "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v7, v0}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static b(LFQ;)V
    .locals 7

    iget v0, p0, LFQ;->g:I

    if-nez v0, :cond_1

    const/4 v0, 0x1

    iput v0, p0, LFQ;->g:I

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    sget-object v1, LFQ;->o:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "onAllConstraintsMet for "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, LFQ;->c:LTu2;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, LFQ;->d:LB42;

    iget-object v0, v0, LB42;->d:Lrs1;

    iget-object v1, p0, LFQ;->l:LRZ1;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lrs1;->i(LRZ1;LpI1;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LFQ;->d:LB42;

    iget-object v0, v0, LB42;->c:Lxv2;

    iget-object v1, p0, LFQ;->c:LTu2;

    const-string v2, "Starting timer for "

    iget-object v3, v0, Lxv2;->d:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v4

    sget-object v5, Lxv2;->e:Ljava/lang/String;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v5, v2}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lxv2;->a(LTu2;)V

    new-instance v2, Lwv2;

    invoke-direct {v2, v0, v1}, Lwv2;-><init>(Lxv2;LTu2;)V

    iget-object v4, v0, Lxv2;->b:Ljava/util/HashMap;

    invoke-virtual {v4, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v4, v0, Lxv2;->c:Ljava/util/HashMap;

    invoke-virtual {v4, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p0, v0, Lxv2;->a:LO5;

    iget-object p0, p0, LO5;->b:Ljava/lang/Object;

    check-cast p0, Landroid/os/Handler;

    const-wide/32 v0, 0x927c0

    invoke-virtual {p0, v2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    monitor-exit v3

    return-void

    :catchall_0
    move-exception p0

    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_0
    invoke-virtual {p0}, LFQ;->c()V

    return-void

    :cond_1
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    sget-object v1, LFQ;->o:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Already started work for "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p0, p0, LFQ;->c:LTu2;

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, v1, p0}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final c()V
    .locals 5

    const-string v0, "Releasing wakelock "

    iget-object v1, p0, LFQ;->f:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, LFQ;->n:LaB0;

    if-eqz v2, :cond_0

    iget-object v2, p0, LFQ;->n:LaB0;

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v2, p0, LFQ;->d:LB42;

    iget-object v2, v2, LB42;->c:Lxv2;

    iget-object v3, p0, LFQ;->c:LTu2;

    invoke-virtual {v2, v3}, Lxv2;->a(LTu2;)V

    iget-object v2, p0, LFQ;->j:Landroid/os/PowerManager$WakeLock;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v2

    sget-object v3, LFQ;->o:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, LFQ;->j:Landroid/os/PowerManager$WakeLock;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, "for WorkSpec "

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, LFQ;->c:LTu2;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v3, v0}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, LFQ;->j:Landroid/os/PowerManager$WakeLock;

    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->release()V

    :cond_1
    monitor-exit v1

    return-void

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final d(Lpv2;LwE;)V
    .locals 1

    instance-of p1, p2, LuE;

    iget-object p2, p0, LFQ;->h:LDQ1;

    if-eqz p1, :cond_0

    new-instance p1, LEQ;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, LEQ;-><init>(LFQ;I)V

    invoke-virtual {p2, p1}, LDQ1;->execute(Ljava/lang/Runnable;)V

    return-void

    :cond_0
    new-instance p1, LEQ;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, LEQ;-><init>(LFQ;I)V

    invoke-virtual {p2, p1}, LDQ1;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final e()V
    .locals 5

    iget-object v0, p0, LFQ;->c:LTu2;

    iget-object v0, v0, LTu2;->a:Ljava/lang/String;

    iget-object v1, p0, LFQ;->a:Landroid/content/Context;

    const-string v2, " ("

    invoke-static {v0, v2}, LMm1;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget v3, p0, LFQ;->b:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, ")"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LWq2;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/os/PowerManager$WakeLock;

    move-result-object v1

    iput-object v1, p0, LFQ;->j:Landroid/os/PowerManager$WakeLock;

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v1

    sget-object v2, LFQ;->o:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Acquiring wakelock "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, LFQ;->j:Landroid/os/PowerManager$WakeLock;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, "for WorkSpec "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, LFQ;->j:Landroid/os/PowerManager$WakeLock;

    invoke-virtual {v1}, Landroid/os/PowerManager$WakeLock;->acquire()V

    iget-object v1, p0, LFQ;->d:LB42;

    iget-object v1, v1, LB42;->e:LZu2;

    iget-object v1, v1, LZu2;->c:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v1

    check-cast v1, Lsv2;

    invoke-virtual {v1, v0}, Lsv2;->l(Ljava/lang/String;)Lpv2;

    move-result-object v1

    if-nez v1, :cond_0

    iget-object v0, p0, LFQ;->h:LDQ1;

    new-instance v1, LEQ;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LEQ;-><init>(LFQ;I)V

    invoke-virtual {v0, v1}, LDQ1;->execute(Ljava/lang/Runnable;)V

    return-void

    :cond_0
    invoke-virtual {v1}, Lpv2;->b()Z

    move-result v3

    iput-boolean v3, p0, LFQ;->k:Z

    if-nez v3, :cond_1

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "No constraints for "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, LFQ;->h:LDQ1;

    new-instance v1, LEQ;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LEQ;-><init>(LFQ;I)V

    invoke-virtual {v0, v1}, LDQ1;->execute(Ljava/lang/Runnable;)V

    return-void

    :cond_1
    iget-object v0, p0, LFQ;->e:Lr11;

    iget-object v2, p0, LFQ;->m:LKG;

    invoke-static {v0, v1, v2, p0}, LJu2;->a(Lr11;Lpv2;LKG;LYd1;)LaB0;

    move-result-object v0

    iput-object v0, p0, LFQ;->n:LaB0;

    return-void
.end method

.method public final f(Z)V
    .locals 7

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "onExecuted "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, LFQ;->c:LTu2;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ", "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    sget-object v3, LFQ;->o:Ljava/lang/String;

    invoke-virtual {v0, v3, v1}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0}, LFQ;->c()V

    const-class v0, Landroidx/work/impl/background/systemalarm/SystemAlarmService;

    iget v1, p0, LFQ;->b:I

    iget-object v3, p0, LFQ;->d:LB42;

    iget-object v4, p0, LFQ;->i:Lkp;

    iget-object v5, p0, LFQ;->a:Landroid/content/Context;

    if-eqz p1, :cond_0

    new-instance p1, Landroid/content/Intent;

    invoke-direct {p1, v5, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v6, "ACTION_SCHEDULE_WORK"

    invoke-virtual {p1, v6}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {p1, v2}, LzA;->d(Landroid/content/Intent;LTu2;)V

    new-instance v2, LQf;

    const/4 v6, 0x3

    invoke-direct {v2, v3, p1, v1, v6}, LQf;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    invoke-virtual {v4, v2}, Lkp;->execute(Ljava/lang/Runnable;)V

    :cond_0
    iget-boolean p1, p0, LFQ;->k:Z

    if-eqz p1, :cond_1

    new-instance p1, Landroid/content/Intent;

    invoke-direct {p1, v5, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "ACTION_CONSTRAINTS_CHANGED"

    invoke-virtual {p1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    new-instance v0, LQf;

    const/4 v2, 0x3

    invoke-direct {v0, v3, p1, v1, v2}, LQf;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    invoke-virtual {v4, v0}, Lkp;->execute(Ljava/lang/Runnable;)V

    :cond_1
    return-void
.end method
