.class public final Lxn1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;
.implements LwE0;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lqn1;)V
    .locals 4

    const/4 v0, 0x0

    iput v0, p0, Lxn1;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x8

    .line 4
    new-array v1, v0, [LIe2;

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_0

    new-instance v3, LKe2;

    invoke-direct {v3, p0}, LKe2;-><init>(Lxn1;)V

    aput-object v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 5
    :cond_0
    new-instance v0, Lvn1;

    invoke-direct {v0, p1, v1}, Lvn1;-><init>(Lqn1;[LIe2;)V

    iput-object v0, p0, Lxn1;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>([Ljava/lang/Object;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lxn1;->a:I

    const-string v0, "array"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {p1}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object p1

    iput-object p1, p0, Lxn1;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 1

    iget v0, p0, Lxn1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lxn1;->b:Ljava/lang/Object;

    check-cast v0, Li1;

    invoke-virtual {v0}, Li1;->hasNext()Z

    move-result v0

    return v0

    :pswitch_0
    iget-object v0, p0, Lxn1;->b:Ljava/lang/Object;

    check-cast v0, Lvn1;

    iget-boolean v0, v0, Lun1;->c:Z

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final next()Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lxn1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lxn1;->b:Ljava/lang/Object;

    check-cast v0, Li1;

    invoke-virtual {v0}, Li1;->next()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lxn1;->b:Ljava/lang/Object;

    check-cast v0, Lvn1;

    invoke-virtual {v0}, Lvn1;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final remove()V
    .locals 1

    iget v0, p0, Lxn1;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    :pswitch_0
    iget-object v0, p0, Lxn1;->b:Ljava/lang/Object;

    check-cast v0, Lvn1;

    invoke-virtual {v0}, Lvn1;->remove()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
