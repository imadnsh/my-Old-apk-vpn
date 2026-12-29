.class public abstract Lz0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final g:Lx0;

.field public static final h:Ljava/lang/NullPointerException;

.field public static final i:Ljava/util/concurrent/atomic/AtomicLong;


# instance fields
.field public a:Ljava/lang/Object;

.field public b:LIr0;

.field public c:LIr0;

.field public d:LIF;

.field public e:Z

.field public f:LYW;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lx0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lz0;->g:Lx0;

    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "No image request was specified!"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    sput-object v0, Lz0;->h:Ljava/lang/NullPointerException;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    sput-object v0, Lz0;->i:Ljava/util/concurrent/atomic/AtomicLong;

    return-void
.end method


# virtual methods
.method public final a()Lao1;
    .locals 12

    iget-object v0, p0, Lz0;->b:LIr0;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    iget-object v0, p0, Lz0;->c:LIr0;

    if-eqz v0, :cond_0

    iput-object v0, p0, Lz0;->b:LIr0;

    iput-object v1, p0, Lz0;->c:LIr0;

    :cond_0
    invoke-static {}, Lpe0;->F()V

    move-object v0, p0

    check-cast v0, Lbo1;

    invoke-static {}, Lpe0;->F()V

    :try_start_0
    iget-object v2, v0, Lz0;->f:LYW;

    sget-object v3, Lz0;->i:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v3

    instance-of v4, v2, Lao1;

    if-eqz v4, :cond_1

    check-cast v2, Lao1;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_2

    :cond_1
    iget-object v2, v0, Lbo1;->k:LOk;

    iget-object v4, v2, LOk;->a:Ljava/lang/Object;

    move-object v6, v4

    check-cast v6, Landroid/content/res/Resources;

    iget-object v4, v2, LOk;->b:Ljava/lang/Object;

    move-object v7, v4

    check-cast v7, LyQ;

    iget-object v4, v2, LOk;->c:Ljava/lang/Object;

    move-object v8, v4

    check-cast v8, LqN;

    iget-object v4, v2, LOk;->d:Ljava/lang/Object;

    move-object v9, v4

    check-cast v9, La91;

    iget-object v4, v2, LOk;->e:Ljava/lang/Object;

    move-object v10, v4

    check-cast v10, Lxi2;

    iget-object v4, v2, LOk;->f:Ljava/lang/Object;

    move-object v11, v4

    check-cast v11, LdZ0;

    new-instance v5, Lao1;

    invoke-direct/range {v5 .. v11}, Lao1;-><init>(Landroid/content/res/Resources;LyQ;LqN;La91;Lxi2;LdZ0;)V

    iget-object v2, v2, LOk;->g:Ljava/lang/Object;

    check-cast v2, LiU;

    if-eqz v2, :cond_2

    iget-object v2, v2, LiU;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    iput-boolean v2, v5, Lao1;->x:Z

    :cond_2
    move-object v2, v5

    :goto_0
    invoke-virtual {v0, v2, v3}, Lz0;->c(Lao1;Ljava/lang/String;)Lm32;

    move-result-object v4

    iget-object v5, v0, Lz0;->b:LIr0;

    iget-object v6, v0, Lbo1;->j:Lxr0;

    iget-object v6, v6, Lxr0;->h:LwN;

    if-eqz v6, :cond_4

    if-eqz v5, :cond_4

    iget-object v7, v5, LIr0;->p:LDq1;

    if-eqz v7, :cond_3

    iget-object v7, v0, Lz0;->a:Ljava/lang/Object;

    invoke-virtual {v6, v5, v7}, LwN;->H(LIr0;Ljava/lang/Object;)LEo;

    move-result-object v5

    goto :goto_1

    :cond_3
    iget-object v7, v0, Lz0;->a:Ljava/lang/Object;

    invoke-virtual {v6, v5, v7}, LwN;->E(LIr0;Ljava/lang/Object;)LEo;

    move-result-object v5

    goto :goto_1

    :cond_4
    move-object v5, v1

    :goto_1
    iget-object v0, v0, Lz0;->a:Ljava/lang/Object;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lpe0;->F()V

    invoke-virtual {v2, v0, v3}, Lw0;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    iput-boolean v0, v2, Lw0;->o:Z

    iput-object v4, v2, Lao1;->w:Lm32;

    invoke-virtual {v2, v1}, Lao1;->r(LVy;)V

    iput-object v5, v2, Lao1;->v:LEo;

    invoke-virtual {v2, v1}, Lao1;->r(LVy;)V

    invoke-static {}, Lpe0;->F()V

    monitor-enter v2

    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Lpe0;->F()V

    iget-object v0, p0, Lz0;->d:LIF;

    if-eqz v0, :cond_5

    invoke-virtual {v2, v0}, Lw0;->a(LIF;)V

    :cond_5
    iget-boolean v0, p0, Lz0;->e:Z

    if-eqz v0, :cond_6

    sget-object v0, Lz0;->g:Lx0;

    invoke-virtual {v2, v0}, Lw0;->a(LIF;)V

    :cond_6
    invoke-static {}, Lpe0;->F()V

    return-object v2

    :goto_2
    invoke-static {}, Lpe0;->F()V

    throw v0
.end method

.method public final b()V
    .locals 2

    const/4 v0, 0x0

    iput-object v0, p0, Lz0;->a:Ljava/lang/Object;

    iput-object v0, p0, Lz0;->b:LIr0;

    iput-object v0, p0, Lz0;->c:LIr0;

    iput-object v0, p0, Lz0;->d:LIF;

    const/4 v1, 0x0

    iput-boolean v1, p0, Lz0;->e:Z

    iput-object v0, p0, Lz0;->f:LYW;

    return-void
.end method

.method public final c(Lao1;Ljava/lang/String;)Lm32;
    .locals 12

    iget-object v4, p0, Lz0;->b:LIr0;

    const/4 v6, 0x1

    if-eqz v4, :cond_0

    iget-object v5, p0, Lz0;->a:Ljava/lang/Object;

    new-instance v0, Ly0;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v0 .. v6}, Ly0;-><init>(Lz0;LYW;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;I)V

    goto :goto_0

    :cond_0
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    iget-object p1, v1, Lz0;->c:LIr0;

    if-eqz p1, :cond_1

    new-instance p1, Ljava/util/ArrayList;

    const/4 p2, 0x2

    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v9, v1, Lz0;->c:LIr0;

    iget-object v10, v1, Lz0;->a:Ljava/lang/Object;

    new-instance v5, Ly0;

    move-object v7, v2

    move-object v8, v3

    move v11, v6

    move-object v6, v1

    invoke-direct/range {v5 .. v11}, Ly0;-><init>(Lz0;LYW;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v0, LAu0;

    invoke-direct {v0, p1}, LAu0;-><init>(Ljava/util/ArrayList;)V

    :cond_1
    if-nez v0, :cond_2

    new-instance p1, LQJ;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, LQJ;-><init>(I)V

    return-object p1

    :cond_2
    return-object v0
.end method
