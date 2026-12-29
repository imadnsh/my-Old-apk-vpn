.class public final Lik0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/ListIterator;
.implements LwE0;


# instance fields
.field public final synthetic a:I

.field public b:I

.field public c:I

.field public d:I

.field public final e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LWO0;I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lik0;->a:I

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    iput-object p1, p0, Lik0;->e:Ljava/lang/Object;

    .line 19
    iput p2, p0, Lik0;->b:I

    const/4 p2, -0x1

    .line 20
    iput p2, p0, Lik0;->c:I

    .line 21
    invoke-static {p1}, LWO0;->d(LWO0;)I

    move-result p1

    iput p1, p0, Lik0;->d:I

    return-void
.end method

.method public constructor <init>(LXO0;I)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lik0;->a:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Lik0;->e:Ljava/lang/Object;

    .line 6
    iput p2, p0, Lik0;->b:I

    const/4 p2, -0x1

    .line 7
    iput p2, p0, Lik0;->c:I

    .line 8
    invoke-static {p1}, LXO0;->d(LXO0;)I

    move-result p1

    iput p1, p0, Lik0;->d:I

    return-void
.end method

.method public constructor <init>(Lkk0;II)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lik0;->a:I

    and-int/lit8 p3, p3, 0x1

    if-eqz p3, :cond_0

    move p2, v0

    .line 1
    :cond_0
    iget-object p3, p1, Lkk0;->a:LE31;

    .line 2
    iget p3, p3, LE31;->b:I

    .line 3
    invoke-direct {p0, p1, p2, v0, p3}, Lik0;-><init>(Lkk0;III)V

    return-void
.end method

.method public constructor <init>(Lkk0;III)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lik0;->a:I

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lik0;->e:Ljava/lang/Object;

    .line 14
    iput p2, p0, Lik0;->b:I

    .line 15
    iput p3, p0, Lik0;->c:I

    .line 16
    iput p4, p0, Lik0;->d:I

    return-void
.end method

.method public constructor <init>(LlX1;I)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, Lik0;->a:I

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lik0;->e:Ljava/lang/Object;

    add-int/lit8 p2, p2, -0x1

    .line 10
    iput p2, p0, Lik0;->b:I

    const/4 p2, -0x1

    .line 11
    iput p2, p0, Lik0;->c:I

    .line 12
    invoke-static {p1}, LR81;->H(LlX1;)I

    move-result p1

    iput p1, p0, Lik0;->d:I

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    iget-object v0, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v0, LWO0;

    iget-object v0, v0, LWO0;->e:LXO0;

    invoke-static {v0}, LXO0;->d(LXO0;)I

    move-result v0

    iget v1, p0, Lik0;->d:I

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/util/ConcurrentModificationException;

    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw v0
.end method

.method public final add(Ljava/lang/Object;)V
    .locals 3

    iget v0, p0, Lik0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, Lik0;->c()V

    iget-object v0, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v0, LlX1;

    iget v1, p0, Lik0;->b:I

    add-int/lit8 v1, v1, 0x1

    invoke-virtual {v0, v1, p1}, LlX1;->add(ILjava/lang/Object;)V

    const/4 p1, -0x1

    iput p1, p0, Lik0;->c:I

    iget p1, p0, Lik0;->b:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lik0;->b:I

    invoke-static {v0}, LR81;->H(LlX1;)I

    move-result p1

    iput p1, p0, Lik0;->d:I

    return-void

    :pswitch_0
    invoke-virtual {p0}, Lik0;->b()V

    iget-object v0, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v0, LXO0;

    iget v1, p0, Lik0;->b:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lik0;->b:I

    invoke-virtual {v0, v1, p1}, LXO0;->add(ILjava/lang/Object;)V

    const/4 p1, -0x1

    iput p1, p0, Lik0;->c:I

    invoke-static {v0}, LXO0;->d(LXO0;)I

    move-result p1

    iput p1, p0, Lik0;->d:I

    return-void

    :pswitch_1
    invoke-virtual {p0}, Lik0;->a()V

    iget-object v0, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v0, LWO0;

    iget v1, p0, Lik0;->b:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lik0;->b:I

    invoke-virtual {v0, v1, p1}, LWO0;->add(ILjava/lang/Object;)V

    const/4 p1, -0x1

    iput p1, p0, Lik0;->c:I

    invoke-static {v0}, LWO0;->d(LWO0;)I

    move-result p1

    iput p1, p0, Lik0;->d:I

    return-void

    :pswitch_2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Operation is not supported for read-only collection"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public b()V
    .locals 2

    iget-object v0, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v0, LXO0;

    invoke-static {v0}, LXO0;->d(LXO0;)I

    move-result v0

    iget v1, p0, Lik0;->d:I

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/util/ConcurrentModificationException;

    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw v0
.end method

.method public c()V
    .locals 2

    iget-object v0, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v0, LlX1;

    invoke-static {v0}, LR81;->H(LlX1;)I

    move-result v0

    iget v1, p0, Lik0;->d:I

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/util/ConcurrentModificationException;

    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw v0
.end method

.method public final hasNext()Z
    .locals 3

    iget v0, p0, Lik0;->a:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, Lik0;->b:I

    iget-object v1, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v1, LlX1;

    invoke-virtual {v1}, LlX1;->size()I

    move-result v1

    const/4 v2, 0x1

    sub-int/2addr v1, v2

    if-ge v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    return v2

    :pswitch_0
    iget v0, p0, Lik0;->b:I

    iget-object v1, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v1, LXO0;

    iget v1, v1, LXO0;->b:I

    if-ge v0, v1, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    return v0

    :pswitch_1
    iget v0, p0, Lik0;->b:I

    iget-object v1, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v1, LWO0;

    iget v1, v1, LWO0;->c:I

    if-ge v0, v1, :cond_2

    const/4 v0, 0x1

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_2
    return v0

    :pswitch_2
    iget v0, p0, Lik0;->b:I

    iget v1, p0, Lik0;->d:I

    if-ge v0, v1, :cond_3

    const/4 v0, 0x1

    goto :goto_3

    :cond_3
    const/4 v0, 0x0

    :goto_3
    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final hasPrevious()Z
    .locals 2

    iget v0, p0, Lik0;->a:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, Lik0;->b:I

    if-ltz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0

    :pswitch_0
    iget v0, p0, Lik0;->b:I

    if-lez v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    return v0

    :pswitch_1
    iget v0, p0, Lik0;->b:I

    if-lez v0, :cond_2

    const/4 v0, 0x1

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_2
    return v0

    :pswitch_2
    iget v0, p0, Lik0;->b:I

    iget v1, p0, Lik0;->c:I

    if-le v0, v1, :cond_3

    const/4 v0, 0x1

    goto :goto_3

    :cond_3
    const/4 v0, 0x0

    :goto_3
    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final next()Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lik0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, Lik0;->c()V

    iget v0, p0, Lik0;->b:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lik0;->c:I

    iget-object v1, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v1, LlX1;

    invoke-virtual {v1}, LlX1;->size()I

    move-result v2

    invoke-static {v0, v2}, LR81;->i(II)V

    invoke-virtual {v1, v0}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v1

    iput v0, p0, Lik0;->b:I

    return-object v1

    :pswitch_0
    invoke-virtual {p0}, Lik0;->b()V

    iget v0, p0, Lik0;->b:I

    iget-object v1, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v1, LXO0;

    iget v2, v1, LXO0;->b:I

    if-ge v0, v2, :cond_0

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, Lik0;->b:I

    iput v0, p0, Lik0;->c:I

    iget-object v1, v1, LXO0;->a:[Ljava/lang/Object;

    aget-object v0, v1, v0

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_1
    invoke-virtual {p0}, Lik0;->a()V

    iget v0, p0, Lik0;->b:I

    iget-object v1, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v1, LWO0;

    iget v2, v1, LWO0;->c:I

    if-ge v0, v2, :cond_1

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, Lik0;->b:I

    iput v0, p0, Lik0;->c:I

    iget-object v2, v1, LWO0;->a:[Ljava/lang/Object;

    iget v1, v1, LWO0;->b:I

    add-int/2addr v1, v0

    aget-object v0, v2, v1

    return-object v0

    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_2
    iget-object v0, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v0, Lkk0;

    iget-object v0, v0, Lkk0;->a:LE31;

    iget v1, p0, Lik0;->b:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lik0;->b:I

    invoke-virtual {v0, v1}, LE31;->f(I)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lg11;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final nextIndex()I
    .locals 2

    iget v0, p0, Lik0;->a:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, Lik0;->b:I

    add-int/lit8 v0, v0, 0x1

    return v0

    :pswitch_0
    iget v0, p0, Lik0;->b:I

    return v0

    :pswitch_1
    iget v0, p0, Lik0;->b:I

    return v0

    :pswitch_2
    iget v0, p0, Lik0;->b:I

    iget v1, p0, Lik0;->c:I

    sub-int/2addr v0, v1

    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final previous()Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lik0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, Lik0;->c()V

    iget v0, p0, Lik0;->b:I

    iget-object v1, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v1, LlX1;

    invoke-virtual {v1}, LlX1;->size()I

    move-result v2

    invoke-static {v0, v2}, LR81;->i(II)V

    iget v0, p0, Lik0;->b:I

    iput v0, p0, Lik0;->c:I

    invoke-virtual {v1, v0}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v0

    iget v1, p0, Lik0;->b:I

    add-int/lit8 v1, v1, -0x1

    iput v1, p0, Lik0;->b:I

    return-object v0

    :pswitch_0
    invoke-virtual {p0}, Lik0;->b()V

    iget v0, p0, Lik0;->b:I

    if-lez v0, :cond_0

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lik0;->b:I

    iput v0, p0, Lik0;->c:I

    iget-object v1, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v1, LXO0;

    iget-object v1, v1, LXO0;->a:[Ljava/lang/Object;

    aget-object v0, v1, v0

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_1
    invoke-virtual {p0}, Lik0;->a()V

    iget v0, p0, Lik0;->b:I

    if-lez v0, :cond_1

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lik0;->b:I

    iput v0, p0, Lik0;->c:I

    iget-object v1, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v1, LWO0;

    iget-object v2, v1, LWO0;->a:[Ljava/lang/Object;

    iget v1, v1, LWO0;->b:I

    add-int/2addr v1, v0

    aget-object v0, v2, v1

    return-object v0

    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_2
    iget-object v0, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v0, Lkk0;

    iget-object v0, v0, Lkk0;->a:LE31;

    iget v1, p0, Lik0;->b:I

    add-int/lit8 v1, v1, -0x1

    iput v1, p0, Lik0;->b:I

    invoke-virtual {v0, v1}, LE31;->f(I)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lg11;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final previousIndex()I
    .locals 2

    iget v0, p0, Lik0;->a:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, Lik0;->b:I

    return v0

    :pswitch_0
    iget v0, p0, Lik0;->b:I

    :goto_0
    add-int/lit8 v0, v0, -0x1

    return v0

    :pswitch_1
    iget v0, p0, Lik0;->b:I

    goto :goto_0

    :pswitch_2
    iget v0, p0, Lik0;->b:I

    iget v1, p0, Lik0;->c:I

    sub-int/2addr v0, v1

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final remove()V
    .locals 3

    iget v0, p0, Lik0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, Lik0;->c()V

    iget-object v0, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v0, LlX1;

    iget v1, p0, Lik0;->c:I

    invoke-virtual {v0, v1}, LlX1;->remove(I)Ljava/lang/Object;

    iget v1, p0, Lik0;->b:I

    const/4 v2, -0x1

    add-int/2addr v1, v2

    iput v1, p0, Lik0;->b:I

    iput v2, p0, Lik0;->c:I

    invoke-static {v0}, LR81;->H(LlX1;)I

    move-result v0

    iput v0, p0, Lik0;->d:I

    return-void

    :pswitch_0
    iget-object v0, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v0, LXO0;

    invoke-virtual {p0}, Lik0;->b()V

    iget v1, p0, Lik0;->c:I

    const/4 v2, -0x1

    if-eq v1, v2, :cond_0

    invoke-virtual {v0, v1}, LXO0;->b(I)Ljava/lang/Object;

    iget v1, p0, Lik0;->c:I

    iput v1, p0, Lik0;->b:I

    iput v2, p0, Lik0;->c:I

    invoke-static {v0}, LXO0;->d(LXO0;)I

    move-result v0

    iput v0, p0, Lik0;->d:I

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Call next() or previous() before removing element from the iterator."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_1
    iget-object v0, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v0, LWO0;

    invoke-virtual {p0}, Lik0;->a()V

    iget v1, p0, Lik0;->c:I

    const/4 v2, -0x1

    if-eq v1, v2, :cond_1

    invoke-virtual {v0, v1}, LWO0;->b(I)Ljava/lang/Object;

    iget v1, p0, Lik0;->c:I

    iput v1, p0, Lik0;->b:I

    iput v2, p0, Lik0;->c:I

    invoke-static {v0}, LWO0;->d(LWO0;)I

    move-result v0

    iput v0, p0, Lik0;->d:I

    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Call next() or previous() before removing element from the iterator."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_2
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Operation is not supported for read-only collection"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final set(Ljava/lang/Object;)V
    .locals 2

    iget v0, p0, Lik0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v0, LlX1;

    invoke-virtual {p0}, Lik0;->c()V

    iget v1, p0, Lik0;->c:I

    if-ltz v1, :cond_0

    invoke-virtual {v0, v1, p1}, LlX1;->set(ILjava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0}, LR81;->H(LlX1;)I

    move-result p1

    iput p1, p0, Lik0;->d:I

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    invoke-virtual {p0}, Lik0;->b()V

    iget v0, p0, Lik0;->c:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_1

    iget-object v1, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v1, LXO0;

    invoke-virtual {v1, v0, p1}, LXO0;->set(ILjava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Call next() or previous() before replacing element from the iterator."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_1
    invoke-virtual {p0}, Lik0;->a()V

    iget v0, p0, Lik0;->c:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_2

    iget-object v1, p0, Lik0;->e:Ljava/lang/Object;

    check-cast v1, LWO0;

    invoke-virtual {v1, v0, p1}, LWO0;->set(ILjava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Call next() or previous() before replacing element from the iterator."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Operation is not supported for read-only collection"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
