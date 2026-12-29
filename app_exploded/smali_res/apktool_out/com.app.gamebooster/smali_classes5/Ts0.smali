.class public final LTs0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:LPs0;

.field public final synthetic j:LVr2;


# direct methods
.method public constructor <init>(LPs0;LVr2;)V
    .locals 0

    iput-object p1, p0, LTs0;->i:LPs0;

    iput-object p2, p0, LTs0;->j:LVr2;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LTs0;->i:LPs0;

    iget-object v0, v0, LPs0;->i:Ljava/util/concurrent/atomic/AtomicReference;

    :cond_0
    iget-object v1, p0, LTs0;->j:LVr2;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v2

    if-eq v2, v1, :cond_0

    :goto_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
