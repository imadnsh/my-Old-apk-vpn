.class public Lc80;
.super Landroidx/fragment/app/i;
.source "SourceFile"


# instance fields
.field public final a:Landroid/os/Handler;

.field public final b:LW3;

.field public c:Lpo;

.field public d:I

.field public e:I

.field public f:Landroid/widget/ImageView;

.field public g:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Landroidx/fragment/app/i;-><init>()V

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lc80;->a:Landroid/os/Handler;

    new-instance v0, LW3;

    const/16 v1, 0x11

    invoke-direct {v0, p0, v1}, LW3;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lc80;->b:LW3;

    return-void
.end method


# virtual methods
.method public final i(I)I
    .locals 5

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v3, Landroid/util/TypedValue;

    invoke-direct {v3}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v0

    const/4 v4, 0x1

    invoke-virtual {v0, p1, v3, v4}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v0, v3, Landroid/util/TypedValue;->data:I

    filled-new-array {p1}, [I

    move-result-object p1

    invoke-virtual {v1, v0, p1}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object p1

    invoke-virtual {p1, v2, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v0

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return v0

    :cond_1
    :goto_0
    const-string p1, "FingerprintFragment"

    const-string v0, "Unable to get themed color. Context or activity is null."

    invoke-static {p1, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    return v2
.end method

.method public final onCancel(Landroid/content/DialogInterface;)V
    .locals 1

    invoke-super {p0, p1}, Landroidx/fragment/app/i;->onCancel(Landroid/content/DialogInterface;)V

    iget-object p1, p0, Lc80;->c:Lpo;

    iget-object v0, p1, Lpo;->u:Lu31;

    if-nez v0, :cond_0

    new-instance v0, Lu31;

    invoke-direct {v0}, LSP0;-><init>()V

    iput-object v0, p1, Lpo;->u:Lu31;

    :cond_0
    iget-object p1, p1, Lpo;->u:Lu31;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, v0}, Lpo;->f(Lu31;Ljava/lang/Object;)V

    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    invoke-super {p0, p1}, Landroidx/fragment/app/i;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Luo2;->getViewModelStore()Lto2;

    move-result-object v0

    invoke-interface {p1}, Lxj0;->getDefaultViewModelProviderFactory()Lro2;

    move-result-object v1

    invoke-interface {p1}, Lxj0;->getDefaultViewModelCreationExtras()LtH;

    move-result-object p1

    const-string v2, "store"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "factory"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "defaultCreationExtras"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LRQ1;

    invoke-direct {v2, v0, v1, p1}, LRQ1;-><init>(Lto2;Lro2;LtH;)V

    const-class p1, Lpo;

    invoke-static {p1}, Ls81;->K(Ljava/lang/Class;)LXD0;

    move-result-object p1

    invoke-interface {p1}, LXD0;->h()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    const-string v1, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0, p1}, LRQ1;->g(Ljava/lang/String;LXD0;)Lno2;

    move-result-object p1

    check-cast p1, Lpo;

    iput-object p1, p0, Lc80;->c:Lpo;

    iget-object v0, p1, Lpo;->w:Lu31;

    if-nez v0, :cond_1

    new-instance v0, Lu31;

    invoke-direct {v0}, LSP0;-><init>()V

    iput-object v0, p1, Lpo;->w:Lu31;

    :cond_1
    iget-object p1, p1, Lpo;->w:Lu31;

    new-instance v0, LZ70;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LZ70;-><init>(Landroidx/fragment/app/i;I)V

    invoke-virtual {p1, p0, v0}, LSP0;->d(LXN0;Lld1;)V

    iget-object p1, p0, Lc80;->c:Lpo;

    iget-object v0, p1, Lpo;->x:Lu31;

    if-nez v0, :cond_2

    new-instance v0, Lu31;

    invoke-direct {v0}, LSP0;-><init>()V

    iput-object v0, p1, Lpo;->x:Lu31;

    :cond_2
    iget-object p1, p1, Lpo;->x:Lu31;

    new-instance v0, LZ70;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LZ70;-><init>(Landroidx/fragment/app/i;I)V

    invoke-virtual {p1, p0, v0}, LSP0;->d(LXN0;Lld1;)V

    :goto_0
    invoke-static {}, Lb80;->a()I

    move-result p1

    invoke-virtual {p0, p1}, Lc80;->i(I)I

    move-result p1

    iput p1, p0, Lc80;->d:I

    const p1, 0x1010038

    invoke-virtual {p0, p1}, Lc80;->i(I)I

    move-result p1

    iput p1, p0, Lc80;->e:I

    return-void

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Local and anonymous classes can not be ViewModels"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 7

    new-instance p1, LO6;

    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p1, v0}, LO6;-><init>(Landroid/content/Context;)V

    iget-object v0, p0, Lc80;->c:Lpo;

    iget-object v0, v0, Lpo;->c:Llo;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v0, Llo;->a:Ljava/lang/CharSequence;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    invoke-virtual {p1, v0}, LO6;->setTitle(Ljava/lang/CharSequence;)LO6;

    invoke-virtual {p1}, LO6;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    const v2, 0x7f0d0162

    invoke-virtual {v0, v2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    const v2, 0x7f0a01a6

    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    const/16 v3, 0x8

    const/4 v4, 0x0

    if-eqz v2, :cond_3

    iget-object v5, p0, Lc80;->c:Lpo;

    iget-object v5, v5, Lpo;->c:Llo;

    if-eqz v5, :cond_1

    iget-object v5, v5, Llo;->b:Ljava/lang/CharSequence;

    goto :goto_1

    :cond_1
    move-object v5, v1

    :goto_1
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    goto :goto_2

    :cond_2
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_3
    :goto_2
    const v2, 0x7f0a01a3

    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    if-eqz v2, :cond_6

    iget-object v5, p0, Lc80;->c:Lpo;

    iget-object v5, v5, Lpo;->c:Llo;

    if-eqz v5, :cond_4

    iget-object v5, v5, Llo;->c:Ljava/lang/CharSequence;

    goto :goto_3

    :cond_4
    move-object v5, v1

    :goto_3
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_5

    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    goto :goto_4

    :cond_5
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_6
    :goto_4
    const v2, 0x7f0a01a5

    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ImageView;

    iput-object v2, p0, Lc80;->f:Landroid/widget/ImageView;

    const v2, 0x7f0a01a4

    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    iput-object v2, p0, Lc80;->g:Landroid/widget/TextView;

    iget-object v2, p0, Lc80;->c:Lpo;

    invoke-virtual {v2}, Lpo;->a()I

    move-result v2

    invoke-static {v2}, LFB1;->m0(I)Z

    move-result v2

    if-eqz v2, :cond_7

    const v1, 0x7f1300ab

    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    move-result-object v1

    goto :goto_5

    :cond_7
    iget-object v2, p0, Lc80;->c:Lpo;

    iget-object v3, v2, Lpo;->h:Ljava/lang/String;

    if-eqz v3, :cond_8

    move-object v1, v3

    goto :goto_5

    :cond_8
    iget-object v2, v2, Lpo;->c:Llo;

    if-eqz v2, :cond_a

    iget-object v1, v2, Llo;->d:Ljava/lang/CharSequence;

    if-eqz v1, :cond_9

    goto :goto_5

    :cond_9
    const-string v1, ""

    :cond_a
    :goto_5
    new-instance v2, Loo;

    invoke-direct {v2, p0}, Loo;-><init>(Lc80;)V

    iget-object v3, p1, LO6;->a:LK6;

    iput-object v1, v3, LK6;->i:Ljava/lang/CharSequence;

    iput-object v2, v3, LK6;->j:Landroid/content/DialogInterface$OnClickListener;

    invoke-virtual {p1, v0}, LO6;->setView(Landroid/view/View;)LO6;

    invoke-virtual {p1}, LO6;->create()LP6;

    move-result-object p1

    invoke-virtual {p1, v4}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    return-object p1
.end method

.method public final onPause()V
    .locals 2

    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    iget-object v0, p0, Lc80;->a:Landroid/os/Handler;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    return-void
.end method

.method public final onResume()V
    .locals 2

    invoke-super {p0}, Landroidx/fragment/app/o;->onResume()V

    iget-object v0, p0, Lc80;->c:Lpo;

    const/4 v1, 0x0

    iput v1, v0, Lpo;->v:I

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lpo;->d(I)V

    iget-object v0, p0, Lc80;->c:Lpo;

    const v1, 0x7f130103

    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lpo;->c(Ljava/lang/CharSequence;)V

    return-void
.end method
