.class public final LQd;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final b:LhI0;


# direct methods
.method public synthetic constructor <init>(LhI0;I)V
    .locals 0

    iput p2, p0, LQd;->a:I

    iput-object p1, p0, LQd;->b:LhI0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, LQd;->a:I

    iget-object v1, p0, LQd;->b:LhI0;

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lo41;

    invoke-virtual {v1}, LhI0;->l()Lt11;

    move-result-object v0

    sget-object v1, LGZ1;->l:LRc0;

    invoke-virtual {v0, v1}, Lt11;->L(LRc0;)Lck1;

    move-result-object v0

    check-cast v0, LBM0;

    iget-object v0, v0, LBM0;->h:LDM0;

    if-eqz v0, :cond_2

    sget-object v2, LT81;->a:LT81;

    invoke-virtual {v0, p1, v2}, LDM0;->e(Lo41;LfU0;)Lzx;

    move-result-object v0

    if-eqz v0, :cond_1

    instance-of v1, v0, Ldx;

    if-eqz v1, :cond_0

    check-cast v0, Ldx;

    return-object v0

    :cond_0
    new-instance v1, Ljava/lang/AssertionError;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Must be a class descriptor "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, ", but was "

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v1

    :cond_1
    new-instance v0, Ljava/lang/AssertionError;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Built-in class "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, LRc0;->a(Lo41;)LRc0;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " is not found"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :cond_2
    const/16 p1, 0xb

    invoke-static {p1}, LhI0;->a(I)V

    const/4 p1, 0x0

    throw p1

    :pswitch_0
    check-cast p1, Ls11;

    const-string v0, "module"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Ls11;->e()LhI0;

    move-result-object p1

    sget-object v0, LRl2;->c:LRl2;

    invoke-virtual {v1}, LhI0;->v()LKU1;

    move-result-object v0

    invoke-virtual {p1, v0}, LhI0;->h(Llk2;)LKU1;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
