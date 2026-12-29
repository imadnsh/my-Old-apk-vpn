.class public Lpo;
.super Lno2;
.source "SourceFile"


# instance fields
.field public a:Ljava/util/concurrent/Executor;

.field public b:LK8;

.field public c:Llo;

.field public d:LTs;

.field public e:LHS;

.field public f:Lgz2;

.field public g:Loo;

.field public h:Ljava/lang/String;

.field public i:I

.field public j:Z

.field public k:Z

.field public l:Z

.field public m:Z

.field public n:Z

.field public o:Lu31;

.field public p:Lu31;

.field public q:Lu31;

.field public r:Lu31;

.field public s:Lu31;

.field public t:Z

.field public u:Lu31;

.field public v:I

.field public w:Lu31;

.field public x:Lu31;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lno2;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lpo;->i:I

    const/4 v1, 0x1

    iput-boolean v1, p0, Lpo;->t:Z

    iput v0, p0, Lpo;->v:I

    return-void
.end method

.method public static f(Lu31;Ljava/lang/Object;)V
    .locals 2

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v1

    if-ne v0, v1, :cond_0

    invoke-virtual {p0, p1}, Lu31;->i(Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Lu31;->j(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 2

    iget-object v0, p0, Lpo;->c:Llo;

    if-eqz v0, :cond_2

    iget-object v1, p0, Lpo;->d:LTs;

    iget v0, v0, Llo;->f:I

    if-eqz v0, :cond_0

    return v0

    :cond_0
    if-eqz v1, :cond_1

    const/16 v0, 0xf

    return v0

    :cond_1
    const/16 v0, 0xff

    return v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public final b(LUn;)V
    .locals 1

    iget-object v0, p0, Lpo;->p:Lu31;

    if-nez v0, :cond_0

    new-instance v0, Lu31;

    invoke-direct {v0}, LSP0;-><init>()V

    iput-object v0, p0, Lpo;->p:Lu31;

    :cond_0
    iget-object v0, p0, Lpo;->p:Lu31;

    invoke-static {v0, p1}, Lpo;->f(Lu31;Ljava/lang/Object;)V

    return-void
.end method

.method public final c(Ljava/lang/CharSequence;)V
    .locals 1

    iget-object v0, p0, Lpo;->x:Lu31;

    if-nez v0, :cond_0

    new-instance v0, Lu31;

    invoke-direct {v0}, LSP0;-><init>()V

    iput-object v0, p0, Lpo;->x:Lu31;

    :cond_0
    iget-object v0, p0, Lpo;->x:Lu31;

    invoke-static {v0, p1}, Lpo;->f(Lu31;Ljava/lang/Object;)V

    return-void
.end method

.method public final d(I)V
    .locals 1

    iget-object v0, p0, Lpo;->w:Lu31;

    if-nez v0, :cond_0

    new-instance v0, Lu31;

    invoke-direct {v0}, LSP0;-><init>()V

    iput-object v0, p0, Lpo;->w:Lu31;

    :cond_0
    iget-object v0, p0, Lpo;->w:Lu31;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {v0, p1}, Lpo;->f(Lu31;Ljava/lang/Object;)V

    return-void
.end method

.method public final e(Z)V
    .locals 1

    iget-object v0, p0, Lpo;->s:Lu31;

    if-nez v0, :cond_0

    new-instance v0, Lu31;

    invoke-direct {v0}, LSP0;-><init>()V

    iput-object v0, p0, Lpo;->s:Lu31;

    :cond_0
    iget-object v0, p0, Lpo;->s:Lu31;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-static {v0, p1}, Lpo;->f(Lu31;Ljava/lang/Object;)V

    return-void
.end method
