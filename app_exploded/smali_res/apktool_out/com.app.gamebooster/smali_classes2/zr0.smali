.class public final Lzr0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LtN;

.field public final b:LyV0;

.field public final c:LwN;

.field public final d:Landroid/content/Context;

.field public final e:LBV;

.field public final f:LtU;

.field public final g:LfO;

.field public final h:LsN;

.field public final i:LX81;

.field public final j:LQJ;

.field public final k:LkU;

.field public final l:LY81;

.field public final m:LCg2;

.field public final n:Lig;

.field public final o:LGU1;

.field public final p:Ljava/util/Set;

.field public final q:Ly00;

.field public final r:Ly00;

.field public final s:Z

.field public final t:LkU;

.field public final u:Lne0;

.field public final v:Z

.field public final w:LTA1;

.field public final x:LW81;


# direct methods
.method public constructor <init>(Lyr0;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lpe0;->F()V

    iget-object v0, p1, Lyr0;->g:LiV1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lne0;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, LY81;

    const/16 v3, 0x19

    invoke-direct {v2, v3}, LY81;-><init>(I)V

    iput-object v2, v1, Lne0;->b:Ljava/lang/Object;

    iget-object v2, v0, LiV1;->c:Ljava/lang/Object;

    check-cast v2, LiU;

    iput-object v2, v1, Lne0;->c:Ljava/lang/Object;

    iget-object v2, v0, LiV1;->d:Ljava/lang/Object;

    check-cast v2, Lf91;

    iput-object v2, v1, Lne0;->d:Ljava/lang/Object;

    iget-boolean v0, v0, LiV1;->b:Z

    iput-boolean v0, v1, Lne0;->a:Z

    iput-object v1, p0, Lzr0;->u:Lne0;

    new-instance v0, LtN;

    iget-object v1, p1, Lyr0;->a:Landroid/content/Context;

    const-string v2, "activity"

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_6

    check-cast v1, Landroid/app/ActivityManager;

    invoke-direct {v0, v1}, LtN;-><init>(Landroid/app/ActivityManager;)V

    iput-object v0, p0, Lzr0;->a:LtN;

    new-instance v0, LyV0;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, LyV0;-><init>(I)V

    iput-object v0, p0, Lzr0;->b:LyV0;

    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    const-class v0, LwN;

    monitor-enter v0

    :try_start_0
    sget-object v1, LwN;->b:LwN;

    if-nez v1, :cond_0

    new-instance v1, LwN;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LwN;-><init>(I)V

    sput-object v1, LwN;->b:LwN;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :cond_0
    :goto_0
    sget-object v1, LwN;->b:LwN;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    const-string v0, "getInstance(...)"

    invoke-static {v1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v1, p0, Lzr0;->c:LwN;

    iget-object v0, p1, Lyr0;->a:Landroid/content/Context;

    if-eqz v0, :cond_5

    iput-object v0, p0, Lzr0;->d:Landroid/content/Context;

    iget-object v0, p1, Lyr0;->b:LBV;

    iput-object v0, p0, Lzr0;->e:LBV;

    new-instance v0, LfO;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lzr0;->g:LfO;

    const-class v0, LX81;

    monitor-enter v0

    :try_start_1
    sget-object v1, LX81;->b:LX81;

    if-nez v1, :cond_1

    new-instance v1, LX81;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LX81;-><init>(I)V

    sput-object v1, LX81;->b:LX81;

    goto :goto_1

    :catchall_1
    move-exception p1

    goto/16 :goto_2

    :cond_1
    :goto_1
    sget-object v1, LX81;->b:LX81;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v0

    const-string v0, "getInstance(...)"

    invoke-static {v1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v1, p0, Lzr0;->i:LX81;

    sget-object v0, LUv2;->e:LQJ;

    iput-object v0, p0, Lzr0;->j:LQJ;

    iget-object v0, p1, Lyr0;->a:Landroid/content/Context;

    invoke-static {}, Lpe0;->F()V

    new-instance v1, LjU;

    invoke-direct {v1, v0}, LjU;-><init>(Landroid/content/Context;)V

    new-instance v0, LkU;

    invoke-direct {v0, v1}, LkU;-><init>(LjU;)V

    iput-object v0, p0, Lzr0;->k:LkU;

    invoke-static {}, LY81;->r()LY81;

    move-result-object v1

    const-string v2, "getInstance(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v1, p0, Lzr0;->l:LY81;

    iget v1, p1, Lyr0;->f:I

    if-gez v1, :cond_2

    const/16 v1, 0x7530

    :cond_2
    invoke-static {}, Lpe0;->F()V

    iget-object v2, p1, Lyr0;->c:LHd1;

    if-nez v2, :cond_3

    new-instance v2, LEl0;

    invoke-direct {v2, v1}, LEl0;-><init>(I)V

    :cond_3
    iput-object v2, p0, Lzr0;->m:LCg2;

    new-instance v1, Lig;

    new-instance v2, LTh1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    new-instance v3, Lmq1;

    invoke-direct {v3, v2}, Lmq1;-><init>(LTh1;)V

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v3, v1, Lig;->a:Ljava/lang/Object;

    iput-object v1, p0, Lzr0;->n:Lig;

    new-instance v1, LGU1;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LGU1;-><init>(I)V

    iput-object v1, p0, Lzr0;->o:LGU1;

    iget-object v1, p1, Lyr0;->d:Ljava/util/HashSet;

    if-nez v1, :cond_4

    sget-object v1, Ly00;->a:Ly00;

    :cond_4
    iput-object v1, p0, Lzr0;->p:Ljava/util/Set;

    sget-object v1, Ly00;->a:Ly00;

    iput-object v1, p0, Lzr0;->q:Ly00;

    iput-object v1, p0, Lzr0;->r:Ly00;

    iget-boolean v1, p1, Lyr0;->e:Z

    iput-boolean v1, p0, Lzr0;->s:Z

    iput-object v0, p0, Lzr0;->t:LkU;

    iget-object v0, v3, Lmq1;->c:Lnq1;

    iget v0, v0, Lnq1;->d:I

    new-instance v1, LsN;

    invoke-direct {v1, v0}, LsN;-><init>(I)V

    iput-object v1, p0, Lzr0;->h:LsN;

    iget-boolean v0, p1, Lyr0;->h:Z

    iput-boolean v0, p0, Lzr0;->v:Z

    iget-object p1, p1, Lyr0;->i:LTA1;

    iput-object p1, p0, Lzr0;->w:LTA1;

    new-instance p1, LW81;

    const/16 v0, 0x11

    invoke-direct {p1, v0}, LW81;-><init>(I)V

    iput-object p1, p0, Lzr0;->x:LW81;

    new-instance p1, LtU;

    new-instance v0, LwN;

    const/16 v1, 0x14

    invoke-direct {v0, v1}, LwN;-><init>(I)V

    invoke-direct {p1, v0, p0}, LtU;-><init>(LwN;Lzr0;)V

    iput-object p1, p0, Lzr0;->f:LtU;

    invoke-static {}, Lpe0;->F()V

    return-void

    :goto_2
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p1

    :cond_5
    const-string p1, "Required value was null."

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_3
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw p1

    :cond_6
    const-string p1, "Required value was null."

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
