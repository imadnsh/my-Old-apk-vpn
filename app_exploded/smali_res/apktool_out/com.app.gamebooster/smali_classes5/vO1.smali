.class public final LvO1;
.super LTC1;
.source "SourceFile"


# instance fields
.field public a:LuO1;

.field public b:LpO1;

.field public c:Ljava/lang/Integer;

.field public d:Ljava/lang/Integer;

.field public e:Ljava/lang/Integer;

.field public f:Ljava/lang/Integer;

.field public g:Ljava/lang/String;

.field public h:Z

.field public i:Z

.field public j:Z

.field public k:LpI1;

.field public l:Z

.field public final m:I


# direct methods
.method public constructor <init>(LS92;)V
    .locals 0

    invoke-direct {p0, p1}, LTC1;-><init>(Landroid/content/Context;)V

    sget-object p1, LuO1;->a:LtO1;

    iput-object p1, p0, LvO1;->a:LuO1;

    sget-object p1, LpO1;->a:LpO1;

    iput-object p1, p0, LvO1;->b:LpO1;

    const-string p1, ""

    iput-object p1, p0, LvO1;->g:Ljava/lang/String;

    const/4 p1, 0x1

    iput-boolean p1, p0, LvO1;->h:Z

    iput-boolean p1, p0, LvO1;->j:Z

    invoke-static {p0}, LLV1;->F(Landroid/view/View;)I

    move-result p1

    iput p1, p0, LvO1;->m:I

    return-void
.end method

.method private final getHeaderConfig()LcN1;
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, LhN1;

    if-eqz v1, :cond_0

    check-cast v0, LhN1;

    invoke-virtual {v0}, LhN1;->getConfig()LcN1;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method private final getScreenStackFragment()LaN1;
    .locals 1

    invoke-direct {p0}, LvO1;->getHeaderConfig()LcN1;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LcN1;->getScreenFragment()LaN1;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public static i(LvO1;LwI;)V
    .locals 3

    const-string v0, "newSearchView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LvO1;->k:LpI1;

    if-nez v0, :cond_0

    new-instance v0, LpI1;

    const/4 v1, 0x3

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LpI1;-><init>(IZ)V

    iput-object p1, v0, LpI1;->b:Ljava/lang/Object;

    iput-object v0, p0, LvO1;->k:LpI1;

    :cond_0
    invoke-virtual {p0}, LvO1;->s()V

    iget-boolean p1, p0, LvO1;->i:Z

    if-eqz p1, :cond_1

    invoke-direct {p0}, LvO1;->getScreenStackFragment()LaN1;

    move-result-object p0

    if-eqz p0, :cond_1

    iget-object p0, p0, LaN1;->n:LwI;

    if-eqz p0, :cond_1

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LHO1;->setIconified(Z)V

    invoke-virtual {p0}, Landroid/view/View;->requestFocusFromTouch()Z

    :cond_1
    return-void
.end method

.method public static k(LvO1;)V
    .locals 4

    new-instance v0, Lr52;

    iget v1, p0, LvO1;->m:I

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v2

    const/16 v3, 0x14

    invoke-direct {v0, v1, v2, v3}, Lr52;-><init>(III)V

    invoke-virtual {p0, v0}, LvO1;->r(Ld20;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LvO1;->setToolbarElementsVisibility(I)V

    return-void
.end method

.method public static l(LvO1;)V
    .locals 4

    new-instance v0, Lr52;

    iget v1, p0, LvO1;->m:I

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v2

    const/16 v3, 0x16

    invoke-direct {v0, v1, v2, v3}, Lr52;-><init>(III)V

    invoke-virtual {p0, v0}, LvO1;->r(Ld20;)V

    const/16 v0, 0x8

    invoke-direct {p0, v0}, LvO1;->setToolbarElementsVisibility(I)V

    return-void
.end method

.method private final setSearchViewListeners(LHO1;)V
    .locals 2

    new-instance v0, LO5;

    const/16 v1, 0x1c

    invoke-direct {v0, p0, v1}, LO5;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, LHO1;->setOnQueryTextListener(LDO1;)V

    new-instance v0, LFx;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, LFx;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, LHO1;->setOnQueryTextFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    new-instance v0, LWX0;

    const/16 v1, 0xd

    invoke-direct {v0, p0, v1}, LWX0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, LHO1;->setOnCloseListener(LCO1;)V

    new-instance v0, Lpv;

    const/16 v1, 0x13

    invoke-direct {v0, p0, v1}, Lpv;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, LHO1;->setOnSearchClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private final setToolbarElementsVisibility(I)V
    .locals 5

    invoke-direct {p0}, LvO1;->getHeaderConfig()LcN1;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LcN1;->getConfigSubviewsCount()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    if-ltz v0, :cond_4

    :goto_1
    invoke-direct {p0}, LvO1;->getHeaderConfig()LcN1;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    iget-object v2, v2, LcN1;->g:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    const-string v4, "get(...)"

    invoke-static {v2, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, LhN1;

    goto :goto_2

    :cond_1
    move-object v2, v3

    :goto_2
    if-eqz v2, :cond_2

    invoke-virtual {v2}, LhN1;->getType()LgN1;

    move-result-object v3

    :cond_2
    sget-object v4, LgN1;->e:LgN1;

    if-eq v3, v4, :cond_3

    if-eqz v2, :cond_3

    invoke-virtual {v2, p1}, Landroid/view/View;->setVisibility(I)V

    :cond_3
    if-eq v1, v0, :cond_4

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_4
    return-void
.end method


# virtual methods
.method public final getAutoCapitalize()LpO1;
    .locals 1

    iget-object v0, p0, LvO1;->b:LpO1;

    return-object v0
.end method

.method public final getAutoFocus()Z
    .locals 1

    iget-boolean v0, p0, LvO1;->i:Z

    return v0
.end method

.method public final getHeaderIconColor()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, LvO1;->e:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getHintTextColor()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, LvO1;->f:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getInputType()LuO1;
    .locals 1

    iget-object v0, p0, LvO1;->a:LuO1;

    return-object v0
.end method

.method public final getPlaceholder()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LvO1;->g:Ljava/lang/String;

    return-object v0
.end method

.method public final getShouldOverrideBackButton()Z
    .locals 1

    iget-boolean v0, p0, LvO1;->h:Z

    return v0
.end method

.method public final getShouldShowHintSearchIcon()Z
    .locals 1

    iget-boolean v0, p0, LvO1;->j:Z

    return v0
.end method

.method public final getTextColor()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, LvO1;->c:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getTintColor()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, LvO1;->d:Ljava/lang/Integer;

    return-object v0
.end method

.method public final m()V
    .locals 1

    invoke-direct {p0}, LvO1;->getScreenStackFragment()LaN1;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, LaN1;->n:LwI;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LHO1;->clearFocus()V

    :cond_0
    return-void
.end method

.method public final n()V
    .locals 2

    invoke-direct {p0}, LvO1;->getScreenStackFragment()LaN1;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, LaN1;->n:LwI;

    if-eqz v0, :cond_0

    const-string v1, ""

    invoke-virtual {v0, v1}, LHO1;->r(Ljava/lang/String;)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LHO1;->setIconified(Z)V

    :cond_0
    return-void
.end method

.method public final o()V
    .locals 2

    invoke-direct {p0}, LvO1;->getScreenStackFragment()LaN1;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, LaN1;->n:LwI;

    if-eqz v0, :cond_0

    const-string v1, ""

    invoke-virtual {v0, v1}, LHO1;->r(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 3

    invoke-super {p0}, LTC1;->onAttachedToWindow()V

    invoke-direct {p0}, LvO1;->getScreenStackFragment()LaN1;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, LjV0;

    const/16 v2, 0x1a

    invoke-direct {v1, p0, v2}, LjV0;-><init>(Ljava/lang/Object;I)V

    iput-object v1, v0, LaN1;->o:LjV0;

    :cond_0
    return-void
.end method

.method public final p()V
    .locals 2

    invoke-direct {p0}, LvO1;->getScreenStackFragment()LaN1;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, LaN1;->n:LwI;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LHO1;->setIconified(Z)V

    invoke-virtual {v0}, Landroid/view/View;->requestFocusFromTouch()Z

    :cond_0
    return-void
.end method

.method public final q(Ljava/lang/String;)V
    .locals 1

    if-eqz p1, :cond_0

    invoke-direct {p0}, LvO1;->getScreenStackFragment()LaN1;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, LaN1;->n:LwI;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LwI;->setText(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final r(Ld20;)V
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v1

    invoke-static {v0, v1}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_0
    return-void
.end method

.method public final s()V
    .locals 5

    invoke-direct {p0}, LvO1;->getScreenStackFragment()LaN1;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v0, LaN1;->n:LwI;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_d

    iget-boolean v2, p0, LvO1;->l:Z

    if-nez v2, :cond_1

    invoke-direct {p0, v0}, LvO1;->setSearchViewListeners(LHO1;)V

    const/4 v2, 0x1

    iput-boolean v2, p0, LvO1;->l:Z

    :cond_1
    iget-object v2, p0, LvO1;->a:LuO1;

    iget-object v3, p0, LvO1;->b:LpO1;

    invoke-virtual {v2, v3}, LuO1;->a(LpO1;)I

    move-result v2

    invoke-virtual {v0, v2}, LHO1;->setInputType(I)V

    iget-object v2, p0, LvO1;->k:LpI1;

    if-eqz v2, :cond_5

    iget-object v3, p0, LvO1;->c:Ljava/lang/Integer;

    iget-object v4, v2, LpI1;->c:Ljava/lang/Object;

    check-cast v4, Ljava/lang/Integer;

    if-eqz v3, :cond_4

    if-nez v4, :cond_3

    invoke-virtual {v2}, LpI1;->k()Landroid/widget/EditText;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Landroid/widget/TextView;->getTextColors()Landroid/content/res/ColorStateList;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    :cond_2
    iput-object v1, v2, LpI1;->c:Ljava/lang/Object;

    :cond_3
    invoke-virtual {v2}, LpI1;->k()Landroid/widget/EditText;

    move-result-object v1

    if-eqz v1, :cond_5

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_1

    :cond_4
    if-eqz v4, :cond_5

    invoke-virtual {v2}, LpI1;->k()Landroid/widget/EditText;

    move-result-object v1

    if-eqz v1, :cond_5

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    :cond_5
    :goto_1
    iget-object v1, p0, LvO1;->k:LpI1;

    if-eqz v1, :cond_8

    iget-object v2, p0, LvO1;->d:Ljava/lang/Integer;

    iget-object v3, v1, LpI1;->d:Ljava/lang/Object;

    check-cast v3, Landroid/graphics/drawable/Drawable;

    const v4, 0x7f0a02ca

    if-eqz v2, :cond_7

    if-nez v3, :cond_6

    iget-object v3, v1, LpI1;->b:Ljava/lang/Object;

    check-cast v3, LwI;

    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    invoke-virtual {v3}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v3

    iput-object v3, v1, LpI1;->d:Ljava/lang/Object;

    :cond_6
    iget-object v1, v1, LpI1;->b:Ljava/lang/Object;

    check-cast v1, LwI;

    invoke-virtual {v1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundColor(I)V

    goto :goto_2

    :cond_7
    if-eqz v3, :cond_8

    iget-object v1, v1, LpI1;->b:Ljava/lang/Object;

    check-cast v1, LwI;

    invoke-virtual {v1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    :cond_8
    :goto_2
    iget-object v1, p0, LvO1;->k:LpI1;

    if-eqz v1, :cond_9

    iget-object v2, p0, LvO1;->e:Ljava/lang/Integer;

    iget-object v1, v1, LpI1;->b:Ljava/lang/Object;

    check-cast v1, LwI;

    if-eqz v2, :cond_9

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const v3, 0x7f0a02c5

    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/ImageView;

    invoke-virtual {v3, v2}, Landroid/widget/ImageView;->setColorFilter(I)V

    const v3, 0x7f0a02c6

    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ImageView;

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setColorFilter(I)V

    :cond_9
    iget-object v1, p0, LvO1;->k:LpI1;

    if-eqz v1, :cond_a

    iget-object v2, p0, LvO1;->f:Ljava/lang/Integer;

    if-eqz v2, :cond_a

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    invoke-virtual {v1}, LpI1;->k()Landroid/widget/EditText;

    move-result-object v1

    if-eqz v1, :cond_a

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setHintTextColor(I)V

    :cond_a
    iget-object v1, p0, LvO1;->k:LpI1;

    if-eqz v1, :cond_c

    iget-object v2, p0, LvO1;->g:Ljava/lang/String;

    iget-boolean v3, p0, LvO1;->j:Z

    const-string v4, "placeholder"

    invoke-static {v2, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v3, :cond_b

    iget-object v1, v1, LpI1;->b:Ljava/lang/Object;

    check-cast v1, LwI;

    invoke-virtual {v1, v2}, LHO1;->setQueryHint(Ljava/lang/CharSequence;)V

    goto :goto_3

    :cond_b
    invoke-virtual {v1}, LpI1;->k()Landroid/widget/EditText;

    move-result-object v1

    if-eqz v1, :cond_c

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    :cond_c
    :goto_3
    iget-boolean v1, p0, LvO1;->h:Z

    invoke-virtual {v0, v1}, LwI;->setOverrideBackAction(Z)V

    :cond_d
    return-void
.end method

.method public final setAutoCapitalize(LpO1;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LvO1;->b:LpO1;

    return-void
.end method

.method public final setAutoFocus(Z)V
    .locals 0

    iput-boolean p1, p0, LvO1;->i:Z

    return-void
.end method

.method public final setHeaderIconColor(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, LvO1;->e:Ljava/lang/Integer;

    return-void
.end method

.method public final setHintTextColor(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, LvO1;->f:Ljava/lang/Integer;

    return-void
.end method

.method public final setInputType(LuO1;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LvO1;->a:LuO1;

    return-void
.end method

.method public final setPlaceholder(Ljava/lang/String;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LvO1;->g:Ljava/lang/String;

    return-void
.end method

.method public final setShouldOverrideBackButton(Z)V
    .locals 0

    iput-boolean p1, p0, LvO1;->h:Z

    return-void
.end method

.method public final setShouldShowHintSearchIcon(Z)V
    .locals 0

    iput-boolean p1, p0, LvO1;->j:Z

    return-void
.end method

.method public final setTextColor(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, LvO1;->c:Ljava/lang/Integer;

    return-void
.end method

.method public final setTintColor(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, LvO1;->d:Ljava/lang/Integer;

    return-void
.end method
