.class public final LW92;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lus1;


# instance fields
.field public final synthetic a:I

.field public final b:Lus1;

.field public final c:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(LEH1;Lqa2;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LW92;->a:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LW92;->b:Lus1;

    .line 6
    iput-object p2, p0, LW92;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lus1;LHU1;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LW92;->a:I

    const-string v0, "inputProducer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threadHandoffProducerQueue"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LW92;->b:Lus1;

    .line 3
    iput-object p2, p0, LW92;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final b(Ljm;Lvs1;)V
    .locals 3

    iget v0, p0, LW92;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Llq;

    invoke-direct {v0, p0, p1, p2}, Llq;-><init>(LW92;Ljm;Lvs1;)V

    iget-object p1, p0, LW92;->b:Lus1;

    check-cast p1, LEH1;

    invoke-virtual {p1, v0, p2}, LEH1;->b(Ljm;Lvs1;)V

    return-void

    :pswitch_0
    const-string v0, "consumer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lpe0;->F()V

    move-object v0, p2

    check-cast v0, LDm;

    iget-object v1, v0, LDm;->c:Lys1;

    iget-object v2, v0, LDm;->l:Lzr0;

    iget-object v2, v2, Lzr0;->u:Lne0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, LyQ0;

    invoke-direct {v2, p1, v1, p2, p0}, LyQ0;-><init>(Ljm;Lys1;Lvs1;LW92;)V

    new-instance p1, LCl0;

    const/4 p2, 0x4

    invoke-direct {p1, p2, v2, p0}, LCl0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, p1}, LDm;->a(LEm;)V

    iget-object p1, p0, LW92;->c:Ljava/lang/Object;

    check-cast p1, LHU1;

    monitor-enter p1

    :try_start_0
    iget-object p2, p1, LHU1;->a:Ljava/lang/Object;

    check-cast p2, Ljava/util/concurrent/Executor;

    invoke-interface {p2, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
