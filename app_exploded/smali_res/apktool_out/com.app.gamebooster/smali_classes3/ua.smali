.class public final Lua;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lxq1;


# direct methods
.method public synthetic constructor <init>(Lxq1;I)V
    .locals 0

    iput p2, p0, Lua;->i:I

    iput-object p1, p0, Lua;->j:Lxq1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lua;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lte0;

    iget-object v0, p0, Lua;->j:Lxq1;

    invoke-virtual {v0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v2

    if-ne v1, v2, :cond_1

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v1, Lj;

    const/4 v2, 0x7

    invoke-direct {v1, p1, v2}, Lj;-><init>(Lte0;I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_2
    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, LGx0;

    iget-wide v0, p1, LGx0;->a:J

    new-instance p1, LGx0;

    invoke-direct {p1, v0, v1}, LGx0;-><init>(J)V

    iget-object v0, p0, Lua;->j:Lxq1;

    invoke-virtual {v0, p1}, Lxq1;->setPopupContentSize-fhxjrPA(LGx0;)V

    invoke-virtual {v0}, Lxq1;->i()V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, LYI0;

    invoke-interface {p1}, LYI0;->T()LYI0;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v0, p0, Lua;->j:Lxq1;

    invoke-virtual {v0, p1}, Lxq1;->h(LYI0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
