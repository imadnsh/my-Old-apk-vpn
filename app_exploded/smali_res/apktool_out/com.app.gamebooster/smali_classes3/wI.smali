.class public final LwI;
.super LHO1;
.source "SourceFile"


# instance fields
.field public k0:LCO1;

.field public l0:Landroid/view/View$OnClickListener;

.field public final m0:Lpu;


# direct methods
.method public constructor <init>(Landroid/content/Context;LaN1;)V
    .locals 1

    invoke-direct {p0, p1}, LHO1;-><init>(Landroid/content/Context;)V

    new-instance p1, LvI;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, LvI;-><init>(Ljava/lang/Object;I)V

    new-instance v0, Lpu;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p2, v0, Lpu;->c:Ljava/lang/Object;

    iput-object p1, v0, Lpu;->d:Ljava/lang/Object;

    const/4 p1, 0x1

    iput-boolean p1, v0, Lpu;->b:Z

    iput-object v0, p0, LwI;->m0:Lpu;

    new-instance p1, Lpv;

    const/4 p2, 0x2

    invoke-direct {p1, p0, p2}, Lpv;-><init>(Ljava/lang/Object;I)V

    invoke-super {p0, p1}, LHO1;->setOnSearchClickListener(Landroid/view/View$OnClickListener;)V

    new-instance p1, Lm;

    const/16 p2, 0xd

    invoke-direct {p1, p0, p2}, Lm;-><init>(Ljava/lang/Object;I)V

    invoke-super {p0, p1}, LHO1;->setOnCloseListener(LCO1;)V

    const p1, 0x7fffffff

    invoke-virtual {p0, p1}, LHO1;->setMaxWidth(I)V

    return-void
.end method


# virtual methods
.method public final getOverrideBackAction()Z
    .locals 1

    iget-object v0, p0, LwI;->m0:Lpu;

    iget-boolean v0, v0, Lpu;->b:Z

    return v0
.end method

.method public final onAttachedToWindow()V
    .locals 1

    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    iget-boolean v0, p0, LHO1;->P:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LwI;->m0:Lpu;

    invoke-virtual {v0}, Lpu;->c()V

    :cond_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    invoke-super {p0}, LHO1;->onDetachedFromWindow()V

    iget-object v0, p0, LwI;->m0:Lpu;

    iget-boolean v1, v0, Lpu;->a:Z

    if-eqz v1, :cond_0

    iget-object v1, v0, Lpu;->d:Ljava/lang/Object;

    check-cast v1, LvI;

    invoke-virtual {v1}, LMd1;->remove()V

    const/4 v1, 0x0

    iput-boolean v1, v0, Lpu;->a:Z

    :cond_0
    return-void
.end method

.method public setOnCloseListener(LCO1;)V
    .locals 0

    iput-object p1, p0, LwI;->k0:LCO1;

    return-void
.end method

.method public setOnSearchClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    iput-object p1, p0, LwI;->l0:Landroid/view/View$OnClickListener;

    return-void
.end method

.method public final setOverrideBackAction(Z)V
    .locals 1

    iget-object v0, p0, LwI;->m0:Lpu;

    iput-boolean p1, v0, Lpu;->b:Z

    return-void
.end method

.method public final setText(Ljava/lang/String;)V
    .locals 1

    const-string v0, "text"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LHO1;->r(Ljava/lang/String;)V

    return-void
.end method
