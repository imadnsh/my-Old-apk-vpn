.class public final Lsb;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LEn2;

.field public final synthetic k:Landroidx/compose/ui/node/LayoutNode;


# direct methods
.method public synthetic constructor <init>(LEn2;Landroidx/compose/ui/node/LayoutNode;I)V
    .locals 0

    iput p3, p0, Lsb;->i:I

    iput-object p1, p0, Lsb;->j:LEn2;

    iput-object p2, p0, Lsb;->k:Landroidx/compose/ui/node/LayoutNode;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, Lsb;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LYI0;

    iget-object v0, p0, Lsb;->k:Landroidx/compose/ui/node/LayoutNode;

    iget-object v1, p0, Lsb;->j:LEn2;

    invoke-static {v1, v0}, Lje0;->d(LEn2;Landroidx/compose/ui/node/LayoutNode;)V

    iget-object v0, v1, Lyb;->c:LJj1;

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    const/4 v2, 0x1

    iput-boolean v2, v0, Landroidx/compose/ui/platform/AndroidComposeView;->G:Z

    iget-object v0, v1, Lyb;->n:[I

    const/4 v3, 0x0

    aget v4, v0, v3

    aget v5, v0, v2

    invoke-virtual {v1}, Lyb;->getView()Landroid/view/View;

    move-result-object v6

    invoke-virtual {v6, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    iget-wide v6, v1, Lyb;->o:J

    invoke-interface {p1}, LYI0;->o()J

    move-result-wide v8

    iput-wide v8, v1, Lyb;->o:J

    iget-object p1, v1, Lyb;->p:LQt2;

    if-eqz p1, :cond_1

    aget v3, v0, v3

    if-ne v4, v3, :cond_0

    aget v0, v0, v2

    if-ne v5, v0, :cond_0

    invoke-static {v6, v7, v8, v9}, LGx0;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    invoke-virtual {v1, p1}, Lyb;->n(LQt2;)LQt2;

    move-result-object p1

    invoke-virtual {p1}, LQt2;->f()Landroid/view/WindowInsets;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {v1}, Lyb;->getView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/view/View;->dispatchApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Ldo1;

    iget-object p1, p0, Lsb;->j:LEn2;

    iget-object v0, p0, Lsb;->k:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {p1, v0}, Lje0;->d(LEn2;Landroidx/compose/ui/node/LayoutNode;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, LJj1;

    instance-of v0, p1, Landroidx/compose/ui/platform/AndroidComposeView;

    if-eqz v0, :cond_2

    check-cast p1, Landroidx/compose/ui/platform/AndroidComposeView;

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    :goto_0
    iget-object v0, p0, Lsb;->j:LEn2;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui()LDb;

    move-result-object v1

    invoke-virtual {v1}, LDb;->getHolderToLayoutNode()Ljava/util/HashMap;

    move-result-object v1

    iget-object v2, p0, Lsb;->k:Landroidx/compose/ui/node/LayoutNode;

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui()LDb;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui()LDb;

    move-result-object v1

    invoke-virtual {v1}, LDb;->getLayoutNodeToHolder()Ljava/util/HashMap;

    move-result-object v1

    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    new-instance v1, Lo8;

    invoke-direct {v1, p1, v2, p1}, Lo8;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/platform/AndroidComposeView;)V

    invoke-static {v0, v1}, Lxn2;->q(Landroid/view/View;LC2;)V

    :cond_3
    invoke-virtual {v0}, Lyb;->getView()Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    if-eq p1, v0, :cond_4

    invoke-virtual {v0}, Lyb;->getView()Landroid/view/View;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    :cond_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
