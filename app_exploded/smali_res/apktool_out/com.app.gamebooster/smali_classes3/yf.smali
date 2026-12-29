.class public Lyf;
.super Landroid/widget/RadioButton;
.source "SourceFile"

# interfaces
.implements LZb2;


# instance fields
.field public final a:LYe;

.field public final b:LTe;

.field public final c:LUf;

.field public d:Ltf;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    invoke-static {p1}, LXb2;->a(Landroid/content/Context;)V

    const v0, 0x7f04048a

    invoke-direct {p0, p1, p2, v0}, Landroid/widget/RadioButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p0, p1}, LR92;->a(Landroid/view/View;Landroid/content/Context;)V

    new-instance p1, LYe;

    const/4 v1, 0x1

    invoke-direct {p1, p0, v1}, LYe;-><init>(Landroid/widget/TextView;I)V

    iput-object p1, p0, Lyf;->a:LYe;

    invoke-virtual {p1, p2, v0}, LYe;->g(Landroid/util/AttributeSet;I)V

    new-instance p1, LTe;

    invoke-direct {p1, p0}, LTe;-><init>(Landroid/view/View;)V

    iput-object p1, p0, Lyf;->b:LTe;

    invoke-virtual {p1, p2, v0}, LTe;->h(Landroid/util/AttributeSet;I)V

    new-instance p1, LUf;

    invoke-direct {p1, p0}, LUf;-><init>(Landroid/widget/TextView;)V

    iput-object p1, p0, Lyf;->c:LUf;

    invoke-virtual {p1, p2, v0}, LUf;->f(Landroid/util/AttributeSet;I)V

    invoke-direct {p0}, Lyf;->getEmojiTextViewHelper()Ltf;

    move-result-object p1

    invoke-virtual {p1, p2, v0}, Ltf;->b(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method private getEmojiTextViewHelper()Ltf;
    .locals 1

    iget-object v0, p0, Lyf;->d:Ltf;

    if-nez v0, :cond_0

    new-instance v0, Ltf;

    invoke-direct {v0, p0}, Ltf;-><init>(Landroid/widget/TextView;)V

    iput-object v0, p0, Lyf;->d:Ltf;

    :cond_0
    iget-object v0, p0, Lyf;->d:Ltf;

    return-object v0
.end method


# virtual methods
.method public final drawableStateChanged()V
    .locals 1

    invoke-super {p0}, Landroid/view/View;->drawableStateChanged()V

    iget-object v0, p0, Lyf;->b:LTe;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LTe;->a()V

    :cond_0
    iget-object v0, p0, Lyf;->c:LUf;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LUf;->b()V

    :cond_1
    return-void
.end method

.method public getSupportBackgroundTintList()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lyf;->b:LTe;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LTe;->d()Landroid/content/res/ColorStateList;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getSupportBackgroundTintMode()Landroid/graphics/PorterDuff$Mode;
    .locals 1

    iget-object v0, p0, Lyf;->b:LTe;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LTe;->e()Landroid/graphics/PorterDuff$Mode;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getSupportButtonTintList()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lyf;->a:LYe;

    if-eqz v0, :cond_0

    iget-object v0, v0, LYe;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/res/ColorStateList;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getSupportButtonTintMode()Landroid/graphics/PorterDuff$Mode;
    .locals 1

    iget-object v0, p0, Lyf;->a:LYe;

    if-eqz v0, :cond_0

    iget-object v0, v0, LYe;->c:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/PorterDuff$Mode;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getSupportCompoundDrawablesTintList()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lyf;->c:LUf;

    invoke-virtual {v0}, LUf;->d()Landroid/content/res/ColorStateList;

    move-result-object v0

    return-object v0
.end method

.method public getSupportCompoundDrawablesTintMode()Landroid/graphics/PorterDuff$Mode;
    .locals 1

    iget-object v0, p0, Lyf;->c:LUf;

    invoke-virtual {v0}, LUf;->e()Landroid/graphics/PorterDuff$Mode;

    move-result-object v0

    return-object v0
.end method

.method public setAllCaps(Z)V
    .locals 1

    invoke-super {p0, p1}, Landroid/widget/TextView;->setAllCaps(Z)V

    invoke-direct {p0}, Lyf;->getEmojiTextViewHelper()Ltf;

    move-result-object v0

    invoke-virtual {v0, p1}, Ltf;->c(Z)V

    return-void
.end method

.method public setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    invoke-super {p0, p1}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object p1, p0, Lyf;->b:LTe;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LTe;->j()V

    :cond_0
    return-void
.end method

.method public setBackgroundResource(I)V
    .locals 1

    invoke-super {p0, p1}, Landroid/view/View;->setBackgroundResource(I)V

    iget-object v0, p0, Lyf;->b:LTe;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LTe;->k(I)V

    :cond_0
    return-void
.end method

.method public setButtonDrawable(I)V
    .locals 1

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {p1, v0}, Lpe0;->y(ILandroid/content/Context;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p0, p1}, Lyf;->setButtonDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setButtonDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/widget/CompoundButton;->setButtonDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 2
    iget-object p1, p0, Lyf;->a:LYe;

    if-eqz p1, :cond_1

    .line 3
    iget-boolean v0, p1, LYe;->f:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p1, LYe;->f:Z

    return-void

    :cond_0
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p1, LYe;->f:Z

    .line 6
    invoke-virtual {p1}, LYe;->a()V

    :cond_1
    return-void
.end method

.method public final setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    iget-object p1, p0, Lyf;->c:LUf;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LUf;->b()V

    :cond_0
    return-void
.end method

.method public final setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/TextView;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    iget-object p1, p0, Lyf;->c:LUf;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LUf;->b()V

    :cond_0
    return-void
.end method

.method public setEmojiCompatEnabled(Z)V
    .locals 1

    invoke-direct {p0}, Lyf;->getEmojiTextViewHelper()Ltf;

    move-result-object v0

    invoke-virtual {v0, p1}, Ltf;->d(Z)V

    return-void
.end method

.method public setFilters([Landroid/text/InputFilter;)V
    .locals 1

    invoke-direct {p0}, Lyf;->getEmojiTextViewHelper()Ltf;

    move-result-object v0

    invoke-virtual {v0, p1}, Ltf;->a([Landroid/text/InputFilter;)[Landroid/text/InputFilter;

    move-result-object p1

    invoke-super {p0, p1}, Landroid/widget/TextView;->setFilters([Landroid/text/InputFilter;)V

    return-void
.end method

.method public setSupportBackgroundTintList(Landroid/content/res/ColorStateList;)V
    .locals 1

    iget-object v0, p0, Lyf;->b:LTe;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LTe;->n(Landroid/content/res/ColorStateList;)V

    :cond_0
    return-void
.end method

.method public setSupportBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1

    iget-object v0, p0, Lyf;->b:LTe;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LTe;->o(Landroid/graphics/PorterDuff$Mode;)V

    :cond_0
    return-void
.end method

.method public setSupportButtonTintList(Landroid/content/res/ColorStateList;)V
    .locals 1

    iget-object v0, p0, Lyf;->a:LYe;

    if-eqz v0, :cond_0

    iput-object p1, v0, LYe;->b:Ljava/lang/Object;

    const/4 p1, 0x1

    iput-boolean p1, v0, LYe;->d:Z

    invoke-virtual {v0}, LYe;->a()V

    :cond_0
    return-void
.end method

.method public setSupportButtonTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1

    iget-object v0, p0, Lyf;->a:LYe;

    if-eqz v0, :cond_0

    iput-object p1, v0, LYe;->c:Ljava/lang/Object;

    const/4 p1, 0x1

    iput-boolean p1, v0, LYe;->e:Z

    invoke-virtual {v0}, LYe;->a()V

    :cond_0
    return-void
.end method

.method public setSupportCompoundDrawablesTintList(Landroid/content/res/ColorStateList;)V
    .locals 1

    iget-object v0, p0, Lyf;->c:LUf;

    invoke-virtual {v0, p1}, LUf;->h(Landroid/content/res/ColorStateList;)V

    invoke-virtual {v0}, LUf;->b()V

    return-void
.end method

.method public setSupportCompoundDrawablesTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1

    iget-object v0, p0, Lyf;->c:LUf;

    invoke-virtual {v0, p1}, LUf;->i(Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {v0}, LUf;->b()V

    return-void
.end method
