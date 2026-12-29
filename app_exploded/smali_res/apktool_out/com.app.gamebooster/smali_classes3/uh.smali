.class public final Luh;
.super Lid0;
.source "SourceFile"


# instance fields
.field public final synthetic a:Landroidx/fragment/app/x;

.field public final synthetic b:LSq2;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/x;LSq2;)V
    .locals 0

    iput-object p1, p0, Luh;->a:Landroidx/fragment/app/x;

    iput-object p2, p0, Luh;->b:LSq2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onFragmentDetached(Landroidx/fragment/app/x;Landroidx/fragment/app/o;)V
    .locals 3

    const-string p1, "fragmentDetached"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of p1, p2, Landroidx/fragment/app/i;

    if-eqz p1, :cond_2

    iget-object p1, p0, Luh;->a:Landroidx/fragment/app/x;

    iget-object p1, p1, Landroidx/fragment/app/x;->o:LHw0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p2, p1, LHw0;->c:Ljava/lang/Object;

    check-cast p2, Ljava/util/concurrent/CopyOnWriteArrayList;

    monitor-enter p2

    :try_start_0
    iget-object v0, p1, LHw0;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    iget-object v2, p1, LHw0;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v2, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldd0;

    iget-object v2, v2, Ldd0;->a:Lid0;

    if-ne v2, p0, :cond_0

    iget-object p1, p1, LHw0;->c:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(I)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    monitor-exit p2

    iget-object p1, p0, Luh;->b:LSq2;

    invoke-virtual {p1}, LSq2;->a()V

    return-void

    :goto_2
    monitor-exit p2

    throw p1

    :cond_2
    return-void
.end method
