.class public final Lxb;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LEn2;


# direct methods
.method public synthetic constructor <init>(LEn2;I)V
    .locals 0

    iput p2, p0, Lxb;->i:I

    iput-object p1, p0, Lxb;->j:LEn2;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget v0, p0, Lxb;->i:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lxb;->j:LEn2;

    iget-object v1, v0, LEn2;->A:Landroid/view/View;

    invoke-virtual {v0}, LEn2;->getUpdateBlock()Lkotlin/jvm/functions/Function1;

    move-result-object v0

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lxb;->j:LEn2;

    iget-object v1, v0, LEn2;->A:Landroid/view/View;

    invoke-virtual {v0}, LEn2;->getResetBlock()Lkotlin/jvm/functions/Function1;

    move-result-object v0

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1
    iget-object v0, p0, Lxb;->j:LEn2;

    iget-object v1, v0, LEn2;->A:Landroid/view/View;

    invoke-virtual {v0}, LEn2;->getReleaseBlock()Lkotlin/jvm/functions/Function1;

    move-result-object v2

    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0}, LEn2;->o(LEn2;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_2
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iget-object v1, p0, Lxb;->j:LEn2;

    iget-object v1, v1, LEn2;->A:Landroid/view/View;

    invoke-virtual {v1, v0}, Landroid/view/View;->saveHierarchyState(Landroid/util/SparseArray;)V

    return-object v0

    :pswitch_3
    iget-object v0, p0, Lxb;->j:LEn2;

    iget-boolean v1, v0, Lyb;->e:Z

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lyb;->getView()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    if-ne v1, v0, :cond_0

    invoke-static {v0}, Lyb;->k(LEn2;)LMj1;

    move-result-object v1

    sget-object v2, Li3;->t:Li3;

    invoke-virtual {v0}, Lyb;->getUpdate()Lte0;

    move-result-object v3

    iget-object v1, v1, LMj1;->a:LnX1;

    invoke-virtual {v1, v0, v2, v3}, LnX1;->c(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lte0;)V

    :cond_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_4
    iget-object v0, p0, Lxb;->j:LEn2;

    invoke-virtual {v0}, Lyb;->getLayoutNode()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->E()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
