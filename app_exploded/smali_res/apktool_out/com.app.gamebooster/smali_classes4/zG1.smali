.class public final LzG1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LSG;
.implements LvG1;


# static fields
.field public static final d:Lsu;


# instance fields
.field public final a:LHG;

.field public final b:LzG1;

.field public volatile c:LHG;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lsu;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lsu;-><init>(I)V

    sput-object v0, LzG1;->d:Lsu;

    return-void
.end method

.method public constructor <init>(LHG;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LzG1;->a:LHG;

    iput-object p0, p0, LzG1;->b:LzG1;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget-object v0, p0, LzG1;->b:LzG1;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LzG1;->c:LHG;

    if-nez v1, :cond_0

    sget-object v1, LzG1;->d:Lsu;

    iput-object v1, p0, LzG1;->c:LHG;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    new-instance v2, Lyc0;

    invoke-direct {v2}, Lyc0;-><init>()V

    invoke-static {v1, v2}, Luh0;->j(LHG;Ljava/util/concurrent/CancellationException;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0

    throw v1
.end method

.method public final b()V
    .locals 0

    return-void
.end method

.method public final d()V
    .locals 0

    invoke-virtual {p0}, LzG1;->a()V

    return-void
.end method

.method public final f()V
    .locals 0

    invoke-virtual {p0}, LzG1;->a()V

    return-void
.end method

.method public final getCoroutineContext()LHG;
    .locals 5

    iget-object v0, p0, LzG1;->c:LHG;

    if-eqz v0, :cond_0

    sget-object v1, LzG1;->d:Lsu;

    if-ne v0, v1, :cond_4

    :cond_0
    iget-object v0, p0, LzG1;->a:LHG;

    sget-object v1, LJC;->b:LTA1;

    invoke-interface {v0, v1}, LHG;->get(LGG;)LFG;

    move-result-object v0

    check-cast v0, LJC;

    if-eqz v0, :cond_1

    new-instance v1, LyG1;

    invoke-direct {v1, v0, p0}, LyG1;-><init>(LJC;LzG1;)V

    goto :goto_0

    :cond_1
    sget-object v1, Lp00;->a:Lp00;

    :goto_0
    iget-object v0, p0, LzG1;->b:LzG1;

    monitor-enter v0

    :try_start_0
    iget-object v2, p0, LzG1;->c:LHG;

    if-nez v2, :cond_2

    iget-object v2, p0, LzG1;->a:LHG;

    sget-object v3, LV81;->h:LV81;

    invoke-interface {v2, v3}, LHG;->get(LGG;)LFG;

    move-result-object v3

    check-cast v3, LZA0;

    new-instance v4, LaB0;

    invoke-direct {v4, v3}, LaB0;-><init>(LZA0;)V

    invoke-interface {v2, v4}, LHG;->plus(LHG;)LHG;

    move-result-object v2

    sget-object v3, Lp00;->a:Lp00;

    invoke-interface {v2, v3}, LHG;->plus(LHG;)LHG;

    move-result-object v2

    invoke-interface {v2, v1}, LHG;->plus(LHG;)LHG;

    move-result-object v1

    goto :goto_1

    :catchall_0
    move-exception v1

    goto :goto_2

    :cond_2
    sget-object v3, LzG1;->d:Lsu;

    if-ne v2, v3, :cond_3

    iget-object v2, p0, LzG1;->a:LHG;

    sget-object v3, LV81;->h:LV81;

    invoke-interface {v2, v3}, LHG;->get(LGG;)LFG;

    move-result-object v3

    check-cast v3, LZA0;

    new-instance v4, LaB0;

    invoke-direct {v4, v3}, LaB0;-><init>(LZA0;)V

    new-instance v3, Lyc0;

    invoke-direct {v3}, Lyc0;-><init>()V

    invoke-virtual {v4, v3}, LnB0;->t(Ljava/lang/Object;)Z

    invoke-interface {v2, v4}, LHG;->plus(LHG;)LHG;

    move-result-object v2

    sget-object v3, Lp00;->a:Lp00;

    invoke-interface {v2, v3}, LHG;->plus(LHG;)LHG;

    move-result-object v2

    invoke-interface {v2, v1}, LHG;->plus(LHG;)LHG;

    move-result-object v1

    goto :goto_1

    :cond_3
    move-object v1, v2

    :goto_1
    iput-object v1, p0, LzG1;->c:LHG;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    move-object v0, v1

    :cond_4
    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object v0

    :goto_2
    monitor-exit v0

    throw v1
.end method
