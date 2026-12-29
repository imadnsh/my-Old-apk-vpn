.class public final LMu2;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Landroid/content/Context;Ljava/util/concurrent/Executor;LCy;Z)Landroidx/work/impl/WorkDatabase;
    .locals 3

    const-string v0, "context"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "queryExecutor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "clock"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    const-class v1, Landroidx/work/impl/WorkDatabase;

    if-eqz p3, :cond_0

    new-instance p3, LsJ1;

    const/4 v2, 0x0

    invoke-direct {p3, p0, v1, v2}, LsJ1;-><init>(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)V

    iput-boolean v0, p3, LsJ1;->j:Z

    goto :goto_0

    :cond_0
    const-string p3, "androidx.work.workdb"

    invoke-static {p0, v1, p3}, LQF0;->w(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)LsJ1;

    move-result-object p3

    new-instance v1, LBI0;

    invoke-direct {v1, p0}, LBI0;-><init>(Landroid/content/Context;)V

    iput-object v1, p3, LsJ1;->i:LBI0;

    :goto_0
    iput-object p1, p3, LsJ1;->g:Ljava/util/concurrent/Executor;

    new-instance p1, LDx;

    invoke-direct {p1, p2}, LDx;-><init>(LCy;)V

    iget-object p2, p3, LsJ1;->d:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-array p1, v0, [Lp01;

    sget-object p2, Lr01;->h:Lr01;

    const/4 v1, 0x0

    aput-object p2, p1, v1

    invoke-virtual {p3, p1}, LsJ1;->a([Lp01;)V

    new-instance p1, LBH1;

    const/4 p2, 0x2

    const/4 v2, 0x3

    invoke-direct {p1, p0, p2, v2}, LBH1;-><init>(Landroid/content/Context;II)V

    new-array p2, v0, [Lp01;

    aput-object p1, p2, v1

    invoke-virtual {p3, p2}, LsJ1;->a([Lp01;)V

    new-array p1, v0, [Lp01;

    sget-object p2, Lr01;->i:Lr01;

    aput-object p2, p1, v1

    invoke-virtual {p3, p1}, LsJ1;->a([Lp01;)V

    new-array p1, v0, [Lp01;

    sget-object p2, Lr01;->j:Lr01;

    aput-object p2, p1, v1

    invoke-virtual {p3, p1}, LsJ1;->a([Lp01;)V

    new-instance p1, LBH1;

    const/4 p2, 0x5

    const/4 v2, 0x6

    invoke-direct {p1, p0, p2, v2}, LBH1;-><init>(Landroid/content/Context;II)V

    new-array p2, v0, [Lp01;

    aput-object p1, p2, v1

    invoke-virtual {p3, p2}, LsJ1;->a([Lp01;)V

    new-array p1, v0, [Lp01;

    sget-object p2, Lr01;->k:Lr01;

    aput-object p2, p1, v1

    invoke-virtual {p3, p1}, LsJ1;->a([Lp01;)V

    new-array p1, v0, [Lp01;

    sget-object p2, Lr01;->l:Lr01;

    aput-object p2, p1, v1

    invoke-virtual {p3, p1}, LsJ1;->a([Lp01;)V

    new-array p1, v0, [Lp01;

    sget-object p2, Lr01;->m:Lr01;

    aput-object p2, p1, v1

    invoke-virtual {p3, p1}, LsJ1;->a([Lp01;)V

    new-instance p1, LBH1;

    invoke-direct {p1, p0}, LBH1;-><init>(Landroid/content/Context;)V

    new-array p2, v0, [Lp01;

    aput-object p1, p2, v1

    invoke-virtual {p3, p2}, LsJ1;->a([Lp01;)V

    new-instance p1, LBH1;

    const/16 p2, 0xa

    const/16 v2, 0xb

    invoke-direct {p1, p0, p2, v2}, LBH1;-><init>(Landroid/content/Context;II)V

    new-array p0, v0, [Lp01;

    aput-object p1, p0, v1

    invoke-virtual {p3, p0}, LsJ1;->a([Lp01;)V

    new-array p0, v0, [Lp01;

    sget-object p1, Lr01;->d:Lr01;

    aput-object p1, p0, v1

    invoke-virtual {p3, p0}, LsJ1;->a([Lp01;)V

    new-array p0, v0, [Lp01;

    sget-object p1, Lr01;->e:Lr01;

    aput-object p1, p0, v1

    invoke-virtual {p3, p0}, LsJ1;->a([Lp01;)V

    new-array p0, v0, [Lp01;

    sget-object p1, Lr01;->f:Lr01;

    aput-object p1, p0, v1

    invoke-virtual {p3, p0}, LsJ1;->a([Lp01;)V

    new-array p0, v0, [Lp01;

    sget-object p1, Lr01;->g:Lr01;

    aput-object p1, p0, v1

    invoke-virtual {p3, p0}, LsJ1;->a([Lp01;)V

    iput-boolean v1, p3, LsJ1;->m:Z

    iput-boolean v0, p3, LsJ1;->n:Z

    invoke-virtual {p3}, LsJ1;->b()LuJ1;

    move-result-object p0

    check-cast p0, Landroidx/work/impl/WorkDatabase;

    return-object p0
.end method
