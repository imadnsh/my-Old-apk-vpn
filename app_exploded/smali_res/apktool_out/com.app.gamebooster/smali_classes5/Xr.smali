.class public abstract LXr;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LRh;

.field public b:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    packed-switch p1, :pswitch_data_0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, LRh;

    invoke-direct {p1}, LRh;-><init>()V

    iput-object p1, p0, LXr;->a:LRh;

    return-void

    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, LRh;

    invoke-direct {p1}, LRh;-><init>()V

    iput-object p1, p0, LXr;->a:LRh;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public a([C)V
    .locals 3

    const-string v0, "array"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    monitor-enter p0

    :try_start_0
    iget v0, p0, LXr;->b:I

    array-length v1, p1

    add-int/2addr v1, v0

    sget v2, Lei;->a:I

    if-ge v1, v2, :cond_0

    array-length v1, p1

    add-int/2addr v0, v1

    iput v0, p0, LXr;->b:I

    iget-object v0, p0, LXr;->a:LRh;

    invoke-virtual {v0, p1}, LRh;->addLast(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p0

    return-void

    :goto_1
    monitor-exit p0

    throw p1
.end method

.method public b(I)[C
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LXr;->a:LRh;

    invoke-virtual {v0}, LRh;->isEmpty()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v0, v2

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, LRh;->removeLast()Ljava/lang/Object;

    move-result-object v0

    :goto_0
    check-cast v0, [C

    if-eqz v0, :cond_1

    iget v1, p0, LXr;->b:I

    array-length v2, v0

    sub-int/2addr v1, v2

    iput v1, p0, LXr;->b:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v2, v0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_1
    monitor-exit p0

    if-nez v2, :cond_2

    new-array p1, p1, [C

    return-object p1

    :cond_2
    return-object v2

    :goto_2
    monitor-exit p0

    throw p1
.end method
