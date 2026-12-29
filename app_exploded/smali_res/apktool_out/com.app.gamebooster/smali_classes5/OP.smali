.class public final LOP;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/g;Ljava/lang/Object;Landroid/view/ViewGroup;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LOP;->i:I

    .line 1
    iput-object p1, p0, LOP;->j:Ljava/lang/Object;

    iput-object p2, p0, LOP;->k:Ljava/lang/Object;

    iput-object p3, p0, LOP;->l:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, LOP;->i:I

    iput-object p1, p0, LOP;->j:Ljava/lang/Object;

    iput-object p2, p0, LOP;->l:Ljava/lang/Object;

    iput-object p3, p0, LOP;->k:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    iget v0, p0, LOP;->i:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LOP;->j:Ljava/lang/Object;

    check-cast v0, Lo0;

    iget-object v1, p0, LOP;->l:Ljava/lang/Object;

    check-cast v1, Lyn2;

    invoke-virtual {v0, v1}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    iget-object v1, p0, LOP;->k:Ljava/lang/Object;

    check-cast v1, Lzn2;

    const-string v2, "listener"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LFB1;->k0(Landroid/view/View;)Lsq1;

    move-result-object v0

    iget-object v0, v0, Lsq1;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LOP;->j:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/g;

    iget-object v1, v0, Landroidx/fragment/app/g;->c:Ljava/util/ArrayList;

    iget-object v2, v0, Landroidx/fragment/app/g;->f:LFd0;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    const-string v4, "FragmentManager"

    const/4 v5, 0x2

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LQP;

    iget-object v6, v6, Landroidx/fragment/app/f;->a:Landroidx/fragment/app/E;

    iget-boolean v6, v6, Landroidx/fragment/app/E;->g:Z

    if-nez v6, :cond_1

    invoke-static {v5}, Landroidx/fragment/app/x;->M(I)Z

    move-result v3

    if-eqz v3, :cond_2

    const-string v3, "Completing animating immediately"

    invoke-static {v4, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    new-instance v3, Lpu;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    const/4 v4, 0x0

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LQP;

    iget-object v1, v1, Landroidx/fragment/app/f;->a:Landroidx/fragment/app/E;

    iget-object v1, v1, Landroidx/fragment/app/E;->c:Landroidx/fragment/app/o;

    new-instance v4, LPP;

    const/4 v5, 0x0

    invoke-direct {v4, v0, v5}, LPP;-><init>(Ljava/lang/Object;I)V

    iget-object v0, p0, LOP;->k:Ljava/lang/Object;

    invoke-virtual {v2, v1, v0, v3, v4}, LFd0;->u(Landroidx/fragment/app/o;Ljava/lang/Object;Lpu;Ljava/lang/Runnable;)V

    invoke-virtual {v3}, Lpu;->a()V

    goto :goto_1

    :cond_3
    :goto_0
    invoke-static {v5}, Landroidx/fragment/app/x;->M(I)Z

    move-result v1

    if-eqz v1, :cond_4

    const-string v1, "Animating to start"

    invoke-static {v4, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_4
    iget-object v1, v0, Landroidx/fragment/app/g;->q:Ljava/lang/Object;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v3, p0, LOP;->l:Ljava/lang/Object;

    check-cast v3, Landroid/view/ViewGroup;

    new-instance v4, LYN;

    const/4 v5, 0x3

    invoke-direct {v4, v5, v0, v3}, LYN;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v1, v4}, LFd0;->d(Ljava/lang/Object;LYN;)V

    :goto_1
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1
    iget-object v0, p0, LOP;->j:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/g;

    iget-object v0, v0, Landroidx/fragment/app/g;->f:LFd0;

    iget-object v1, p0, LOP;->l:Ljava/lang/Object;

    check-cast v1, Landroid/view/ViewGroup;

    iget-object v2, p0, LOP;->k:Ljava/lang/Object;

    invoke-virtual {v0, v1, v2}, LFd0;->e(Landroid/view/ViewGroup;Ljava/lang/Object;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
