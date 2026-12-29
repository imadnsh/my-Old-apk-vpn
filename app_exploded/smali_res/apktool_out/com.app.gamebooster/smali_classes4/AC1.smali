.class public final LAC1;
.super LUy1;
.source "SourceFile"

# interfaces
.implements Law2;


# instance fields
.field public a0:I

.field public b0:Landroid/widget/EditText;

.field public c0:LwC1;

.field public d0:Ljava/lang/String;

.field public e0:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, LYM0;->a:[LYM0;

    return-void
.end method

.method public constructor <init>(LLC1;)V
    .locals 0

    invoke-direct {p0, p1}, LUy1;-><init>(LLC1;)V

    const/4 p1, -0x1

    iput p1, p0, LAC1;->a0:I

    const/4 p1, 0x1

    iput p1, p0, LUy1;->J:I

    invoke-virtual {p0, p0}, LfC1;->D(Law2;)V

    return-void
.end method


# virtual methods
.method public final a(LS92;)V
    .locals 3

    const-string v0, "themedContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LfC1;->d:LS92;

    new-instance p1, LvF;

    iget-object v0, p0, LfC1;->d:LS92;

    invoke-static {v0}, LR81;->m(Ljava/lang/Object;)V

    const v1, 0x7f14038f

    invoke-direct {p1, v0, v1}, LvF;-><init>(Landroid/content/Context;I)V

    new-instance v0, Landroid/widget/EditText;

    invoke-direct {v0, p1}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    sget-object p1, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v0}, Landroid/view/View;->getPaddingStart()I

    move-result p1

    int-to-float p1, p1

    iget-object v1, p0, LfC1;->r:LOX1;

    const/4 v2, 0x4

    invoke-virtual {v1, p1, v2}, LOX1;->b(FI)V

    invoke-virtual {p0}, LfC1;->F()V

    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    move-result p1

    int-to-float p1, p1

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v2}, LOX1;->b(FI)V

    invoke-virtual {p0}, LfC1;->F()V

    invoke-virtual {v0}, Landroid/view/View;->getPaddingEnd()I

    move-result p1

    int-to-float p1, p1

    const/4 v2, 0x5

    invoke-virtual {v1, p1, v2}, LOX1;->b(FI)V

    invoke-virtual {p0}, LfC1;->F()V

    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    move-result p1

    int-to-float p1, p1

    const/4 v2, 0x3

    invoke-virtual {v1, p1, v2}, LOX1;->b(FI)V

    invoke-virtual {p0}, LfC1;->F()V

    iput-object v0, p0, LAC1;->b0:Landroid/widget/EditText;

    const/4 p1, 0x0

    invoke-virtual {v0, p1, p1, p1, p1}, Landroid/view/View;->setPadding(IIII)V

    iget-object p1, p0, LAC1;->b0:Landroid/widget/EditText;

    if-eqz p1, :cond_0

    new-instance v0, Landroid/view/ViewGroup$LayoutParams;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_0
    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 1

    const-string v0, "data"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, LwC1;

    invoke-static {v0}, LR81;->k(Z)V

    check-cast p1, LwC1;

    iput-object p1, p0, LAC1;->c0:LwC1;

    invoke-virtual {p0}, LfC1;->k()V

    return-void
.end method

.method public final c(FI)V
    .locals 0

    invoke-super {p0, p1, p2}, LfC1;->c(FI)V

    invoke-virtual {p0}, LfC1;->t()V

    return-void
.end method

.method public final g(Lcom/facebook/yoga/YogaNodeJNIBase;FLbw2;FLbw2;)J
    .locals 3

    iget-object p1, p0, LAC1;->b0:Landroid/widget/EditText;

    if-eqz p1, :cond_3

    iget-object v0, p0, LAC1;->c0:LwC1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v2, v0, LwC1;->a:Landroid/text/SpannableStringBuilder;

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget v2, v0, LwC1;->b:F

    invoke-virtual {p1, v1, v2}, Landroid/widget/TextView;->setTextSize(IF)V

    iget v1, v0, LwC1;->c:I

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setMinLines(I)V

    iget v1, v0, LwC1;->d:I

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setMaxLines(I)V

    iget v1, v0, LwC1;->e:I

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setInputType(I)V

    iget-object v1, v0, LwC1;->g:Ljava/lang/CharSequence;

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    iget v0, v0, LwC1;->f:I

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setBreakStrategy(I)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, LUy1;->A:LU62;

    invoke-virtual {v0}, LU62;->a()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p1, v1, v0}, Landroid/widget/TextView;->setTextSize(IF)V

    iget v0, p0, LUy1;->H:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_1

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setLines(I)V

    :cond_1
    invoke-virtual {p1}, Landroid/widget/TextView;->getBreakStrategy()I

    move-result v0

    iget v1, p0, LUy1;->J:I

    if-eq v0, v1, :cond_2

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setBreakStrategy(I)V

    :cond_2
    :goto_0
    iget-object v0, p0, LAC1;->e0:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    invoke-static {p2, p3}, Lth0;->y(FLbw2;)I

    move-result p2

    invoke-static {p4, p5}, Lth0;->y(FLbw2;)I

    move-result p3

    invoke-virtual {p1, p2, p3}, Landroid/view/View;->measure(II)V

    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    move-result p2

    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    move-result p1

    int-to-float p2, p2

    int-to-float p1, p1

    invoke-static {p2, p1}, Lhp2;->b(FF)J

    move-result-wide p1

    return-wide p1

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Required value was null."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final s()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final setMostRecentEventCount(I)V
    .locals 0
    .annotation runtime LwB1;
        name = "mostRecentEventCount"
    .end annotation

    iput p1, p0, LAC1;->a0:I

    return-void
.end method

.method public final setPlaceholder(Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "placeholder"
    .end annotation

    iput-object p1, p0, LAC1;->e0:Ljava/lang/String;

    invoke-virtual {p0}, LfC1;->t()V

    return-void
.end method

.method public final setText(Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "text"
    .end annotation

    iput-object p1, p0, LAC1;->d0:Ljava/lang/String;

    invoke-virtual {p0}, LfC1;->t()V

    return-void
.end method

.method public final setTextBreakStrategy(Ljava/lang/String;)V
    .locals 3

    const/4 v0, 0x0

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v1

    const v2, -0x72ba92f8

    if-eq v1, v2, :cond_3

    const v2, -0x35c7ce4e    # -3017836.5f

    if-eq v1, v2, :cond_2

    const v2, 0x141440fd

    if-eq v1, v2, :cond_0

    goto :goto_0

    :cond_0
    const-string v1, "highQuality"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 p1, 0x1

    iput p1, p0, LUy1;->J:I

    return-void

    :cond_2
    const-string v1, "simple"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto :goto_0

    :cond_3
    const-string v1, "balanced"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    :goto_0
    const-string v1, "Invalid textBreakStrategy: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "ReactNative"

    invoke-static {v1, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    iput v0, p0, LUy1;->J:I

    return-void

    :cond_4
    const/4 p1, 0x2

    iput p1, p0, LUy1;->J:I

    return-void

    :cond_5
    iput v0, p0, LUy1;->J:I

    return-void
.end method

.method public final u(Lei2;)V
    .locals 13

    const-string v0, "uiViewOperationQueue"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LAC1;->a0:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    new-instance v2, LFC1;

    iget-object v0, p0, LAC1;->d0:Ljava/lang/String;

    const/4 v1, 0x0

    const/4 v3, 0x0

    invoke-virtual {p0, p0, v0, v3, v1}, LUy1;->J(LUy1;Ljava/lang/String;ZLO61;)Landroid/text/SpannableStringBuilder;

    move-result-object v0

    iget v4, p0, LAC1;->a0:I

    iget-boolean v5, p0, LUy1;->Y:Z

    invoke-virtual {p0, v3}, LfC1;->p(I)F

    move-result v6

    const/4 v1, 0x1

    invoke-virtual {p0, v1}, LfC1;->p(I)F

    move-result v7

    const/4 v1, 0x2

    invoke-virtual {p0, v1}, LfC1;->p(I)F

    move-result v8

    const/4 v1, 0x3

    invoke-virtual {p0, v1}, LfC1;->p(I)F

    move-result v9

    iget v10, p0, LUy1;->I:I

    iget v11, p0, LUy1;->J:I

    iget v12, p0, LUy1;->K:I

    move-object v3, v0

    invoke-direct/range {v2 .. v12}, LFC1;-><init>(Landroid/text/Spannable;IZFFFFIII)V

    iget v0, p0, LfC1;->a:I

    iget-object v1, p1, Lei2;->h:Ljava/util/ArrayList;

    new-instance v3, Lci2;

    const/4 v4, 0x1

    invoke-direct {v3, p1, v0, v2, v4}, Lci2;-><init>(Lei2;ILjava/lang/Object;I)V

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method
