.class public final LMX;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;
.implements LwE0;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/util/Iterator;

.field public c:I

.field public d:Ljava/lang/Object;

.field public final synthetic e:LpQ1;


# direct methods
.method public constructor <init>(LNX;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LMX;->a:I

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    iput-object p1, p0, LMX;->e:LpQ1;

    .line 17
    iget-object p1, p1, LNX;->b:LpQ1;

    .line 18
    invoke-interface {p1}, LpQ1;->iterator()Ljava/util/Iterator;

    move-result-object p1

    iput-object p1, p0, LMX;->b:Ljava/util/Iterator;

    const/4 p1, -0x1

    .line 19
    iput p1, p0, LMX;->c:I

    return-void
.end method

.method public constructor <init>(LNX;B)V
    .locals 0

    const/4 p2, 0x3

    iput p2, p0, LMX;->a:I

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    iput-object p1, p0, LMX;->e:LpQ1;

    .line 12
    iget-object p1, p1, LNX;->b:LpQ1;

    .line 13
    invoke-interface {p1}, LpQ1;->iterator()Ljava/util/Iterator;

    move-result-object p1

    iput-object p1, p0, LMX;->b:Ljava/util/Iterator;

    const/4 p1, -0x1

    .line 14
    iput p1, p0, LMX;->c:I

    return-void
.end method

.method public constructor <init>(LU70;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LMX;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LMX;->e:LpQ1;

    .line 3
    iget-object p1, p1, LU70;->a:LpQ1;

    .line 4
    invoke-interface {p1}, LpQ1;->iterator()Ljava/util/Iterator;

    move-result-object p1

    iput-object p1, p0, LMX;->b:Ljava/util/Iterator;

    const/4 p1, -0x1

    .line 5
    iput p1, p0, LMX;->c:I

    return-void
.end method

.method public constructor <init>(LU80;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LMX;->a:I

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, LMX;->e:LpQ1;

    .line 8
    iget-object p1, p1, LU80;->a:LpQ1;

    .line 9
    invoke-interface {p1}, LpQ1;->iterator()Ljava/util/Iterator;

    move-result-object p1

    iput-object p1, p0, LMX;->b:Ljava/util/Iterator;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 4

    iget-object v0, p0, LMX;->e:LpQ1;

    check-cast v0, LU70;

    :cond_0
    iget-object v1, p0, LMX;->b:Ljava/util/Iterator;

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    iget-object v2, v0, LU70;->c:Lkotlin/jvm/functions/Function1;

    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    iget-boolean v3, v0, LU70;->b:Z

    if-ne v2, v3, :cond_0

    iput-object v1, p0, LMX;->d:Ljava/lang/Object;

    const/4 v0, 0x1

    iput v0, p0, LMX;->c:I

    return-void

    :cond_1
    const/4 v0, 0x0

    iput v0, p0, LMX;->c:I

    return-void
.end method

.method public b()V
    .locals 2

    iget-object v0, p0, LMX;->b:Ljava/util/Iterator;

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, LMX;->e:LpQ1;

    check-cast v1, LNX;

    iget-object v1, v1, LNX;->c:Lkotlin/jvm/functions/Function1;

    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    iput v1, p0, LMX;->c:I

    iput-object v0, p0, LMX;->d:Ljava/lang/Object;

    return-void

    :cond_0
    const/4 v0, 0x0

    iput v0, p0, LMX;->c:I

    return-void
.end method

.method public c()V
    .locals 2

    :cond_0
    iget-object v0, p0, LMX;->b:Ljava/util/Iterator;

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, LMX;->e:LpQ1;

    check-cast v1, LNX;

    iget-object v1, v1, LNX;->c:Lkotlin/jvm/functions/Function1;

    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_0

    iput-object v0, p0, LMX;->d:Ljava/lang/Object;

    const/4 v0, 0x1

    iput v0, p0, LMX;->c:I

    return-void

    :cond_1
    const/4 v0, 0x0

    iput v0, p0, LMX;->c:I

    return-void
.end method

.method public d()Z
    .locals 4

    iget-object v0, p0, LMX;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/Iterator;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    iput v1, p0, LMX;->c:I

    return v1

    :cond_0
    iget-object v0, p0, LMX;->b:Ljava/util/Iterator;

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    iget-object v2, p0, LMX;->e:LpQ1;

    check-cast v2, LU80;

    iget-object v3, v2, LU80;->c:Lkotlin/jvm/functions/Function1;

    iget-object v2, v2, LU80;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {v2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-interface {v3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Iterator;

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    iput-object v0, p0, LMX;->d:Ljava/lang/Object;

    iput v1, p0, LMX;->c:I

    return v1

    :cond_1
    const/4 v0, 0x2

    iput v0, p0, LMX;->c:I

    const/4 v0, 0x0

    iput-object v0, p0, LMX;->d:Ljava/lang/Object;

    const/4 v0, 0x0

    return v0
.end method

.method public final hasNext()Z
    .locals 2

    iget v0, p0, LMX;->a:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, LMX;->c:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, LMX;->b()V

    :cond_0
    iget v0, p0, LMX;->c:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    return v1

    :pswitch_0
    iget v0, p0, LMX;->c:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_2

    goto :goto_1

    :cond_2
    const/4 v1, 0x2

    if-ne v0, v1, :cond_3

    const/4 v1, 0x0

    goto :goto_1

    :cond_3
    invoke-virtual {p0}, LMX;->d()Z

    move-result v1

    :goto_1
    return v1

    :pswitch_1
    iget v0, p0, LMX;->c:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_4

    invoke-virtual {p0}, LMX;->a()V

    :cond_4
    iget v0, p0, LMX;->c:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_5

    goto :goto_2

    :cond_5
    const/4 v1, 0x0

    :goto_2
    return v1

    :pswitch_2
    iget v0, p0, LMX;->c:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_6

    invoke-virtual {p0}, LMX;->c()V

    :cond_6
    iget v0, p0, LMX;->c:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_8

    iget-object v0, p0, LMX;->b:Ljava/util/Iterator;

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    goto :goto_3

    :cond_7
    const/4 v1, 0x0

    :cond_8
    :goto_3
    return v1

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

    iget v0, p0, LMX;->a:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, LMX;->c:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, LMX;->b()V

    :cond_0
    iget v0, p0, LMX;->c:I

    if-eqz v0, :cond_1

    iget-object v0, p0, LMX;->d:Ljava/lang/Object;

    const/4 v2, 0x0

    iput-object v2, p0, LMX;->d:Ljava/lang/Object;

    iput v1, p0, LMX;->c:I

    return-object v0

    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_0
    iget v0, p0, LMX;->c:I

    const/4 v1, 0x2

    if-eq v0, v1, :cond_4

    if-nez v0, :cond_3

    invoke-virtual {p0}, LMX;->d()Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :cond_3
    :goto_0
    const/4 v0, 0x0

    iput v0, p0, LMX;->c:I

    iget-object v0, p0, LMX;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/Iterator;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_4
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_1
    iget v0, p0, LMX;->c:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_5

    invoke-virtual {p0}, LMX;->a()V

    :cond_5
    iget v0, p0, LMX;->c:I

    if-eqz v0, :cond_6

    iget-object v0, p0, LMX;->d:Ljava/lang/Object;

    const/4 v2, 0x0

    iput-object v2, p0, LMX;->d:Ljava/lang/Object;

    iput v1, p0, LMX;->c:I

    return-object v0

    :cond_6
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_2
    iget v0, p0, LMX;->c:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_7

    invoke-virtual {p0}, LMX;->c()V

    :cond_7
    iget v0, p0, LMX;->c:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_8

    iget-object v0, p0, LMX;->d:Ljava/lang/Object;

    const/4 v1, 0x0

    iput-object v1, p0, LMX;->d:Ljava/lang/Object;

    const/4 v1, 0x0

    iput v1, p0, LMX;->c:I

    goto :goto_1

    :cond_8
    iget-object v0, p0, LMX;->b:Ljava/util/Iterator;

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    :goto_1
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final remove()V
    .locals 2

    iget v0, p0, LMX;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Operation is not supported for read-only collection"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Operation is not supported for read-only collection"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Operation is not supported for read-only collection"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_2
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Operation is not supported for read-only collection"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
