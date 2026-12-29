.class public final Lxk1;
.super LBo2;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LAo2;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lxk1;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lxk1;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LS92;LC71;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lxk1;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lxk1;->b:Ljava/lang/Object;

    iput-object p2, p0, Lxk1;->c:Ljava/lang/Object;

    return-void
.end method

.method private final a(I)V
    .locals 0

    return-void
.end method

.method private final b(I)V
    .locals 0

    return-void
.end method


# virtual methods
.method public final onPageScrollStateChanged(I)V
    .locals 3

    iget v0, p0, Lxk1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lxk1;->c:Ljava/lang/Object;

    check-cast v0, LC71;

    invoke-super {p0, p1}, LBo2;->onPageScrollStateChanged(I)V

    if-eqz p1, :cond_2

    const/4 v1, 0x1

    if-eq p1, v1, :cond_1

    const/4 v1, 0x2

    if-ne p1, v1, :cond_0

    const-string p1, "settling"

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Unsupported pageScrollState"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    const-string p1, "dragging"

    goto :goto_0

    :cond_2
    const-string p1, "idle"

    :goto_0
    iget-object v1, p0, Lxk1;->b:Ljava/lang/Object;

    check-cast v1, LS92;

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v2

    invoke-static {v1, v2}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v1

    if-eqz v1, :cond_3

    new-instance v2, Lyb0;

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v0

    invoke-direct {v2, v0, p1}, Lyb0;-><init>(ILjava/lang/String;)V

    invoke-interface {v1, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_3
    :pswitch_0
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onPageScrolled(IFI)V
    .locals 5

    iget v0, p0, Lxk1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LBo2;->onPageScrolled(IFI)V

    iget-object p3, p0, Lxk1;->b:Ljava/lang/Object;

    check-cast p3, LS92;

    iget-object v0, p0, Lxk1;->c:Ljava/lang/Object;

    check-cast v0, LC71;

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v1

    invoke-static {p3, v1}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object p3

    if-eqz p3, :cond_0

    new-instance v1, Lvk1;

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v0

    invoke-direct {v1, v0, p1, p2}, Lvk1;-><init>(IIF)V

    invoke-interface {p3, v1}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_0
    return-void

    :pswitch_0
    iget-object p3, p0, Lxk1;->b:Ljava/lang/Object;

    check-cast p3, Landroidx/recyclerview/widget/LinearLayoutManager;

    iget-object v0, p0, Lxk1;->c:Ljava/lang/Object;

    check-cast v0, LCo2;

    if-nez v0, :cond_1

    goto :goto_2

    :cond_1
    neg-float p2, p2

    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p3}, Landroidx/recyclerview/widget/l;->v()I

    move-result v1

    if-ge v0, v1, :cond_5

    invoke-virtual {p3, v0}, Landroidx/recyclerview/widget/l;->u(I)Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-static {v1}, Landroidx/recyclerview/widget/l;->H(Landroid/view/View;)I

    move-result v2

    sub-int/2addr v2, p1

    int-to-float v2, v2

    add-float/2addr v2, p2

    iget-object v3, p0, Lxk1;->c:Ljava/lang/Object;

    check-cast v3, LCo2;

    check-cast v3, Lbl1;

    iget v4, v3, Lbl1;->b:I

    iget-object v3, v3, Lbl1;->c:Ljava/lang/Object;

    check-cast v3, LGo2;

    int-to-float v4, v4

    mul-float/2addr v4, v2

    invoke-virtual {v3}, LGo2;->getOrientation()I

    move-result v2

    if-nez v2, :cond_3

    invoke-virtual {v3}, Landroid/view/View;->getLayoutDirection()I

    move-result v2

    const/4 v3, 0x1

    if-ne v2, v3, :cond_2

    neg-float v4, v4

    :cond_2
    invoke-virtual {v1, v4}, Landroid/view/View;->setTranslationX(F)V

    goto :goto_1

    :cond_3
    invoke-virtual {v1, v4}, Landroid/view/View;->setTranslationY(F)V

    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    sget-object p2, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {p3}, Landroidx/recyclerview/widget/l;->v()I

    move-result p2

    const-string p3, "/"

    const-string v1, " while transforming pages"

    const-string v2, "LayoutManager returned a null child at pos "

    invoke-static {v0, v2, p2, p3, v1}, LGD0;->g(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    :goto_2
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onPageSelected(I)V
    .locals 3

    iget v0, p0, Lxk1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lxk1;->b:Ljava/lang/Object;

    check-cast v0, LS92;

    iget-object v1, p0, Lxk1;->c:Ljava/lang/Object;

    check-cast v1, LC71;

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v2

    invoke-static {v0, v2}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v2, LmX;

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v1

    invoke-direct {v2, v1, p1}, LmX;-><init>(II)V

    invoke-interface {v0, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_0
    :pswitch_0
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
