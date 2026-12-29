.class public final LlG0;
.super LTC1;
.source "SourceFile"


# instance fields
.field public final a:LS92;


# direct methods
.method public constructor <init>(LS92;)V
    .locals 0

    invoke-direct {p0, p1}, LTC1;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, LlG0;->a:LS92;

    return-void
.end method


# virtual methods
.method public final onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 1

    iget-object v0, p0, LlG0;->a:LS92;

    invoke-static {v0}, LJV1;->a(LS92;)I

    move-result v0

    invoke-super {p0, v0}, LTC1;->setBackgroundColor(I)V

    invoke-super {p0, p1}, Landroid/view/View;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object p1

    const-string v0, "onApplyWindowInsets(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public final onAttachedToWindow()V
    .locals 1

    invoke-super {p0}, LTC1;->onAttachedToWindow()V

    iget-object v0, p0, LlG0;->a:LS92;

    invoke-static {v0}, LJV1;->a(LS92;)I

    move-result v0

    invoke-super {p0, v0}, LTC1;->setBackgroundColor(I)V

    return-void
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    const-string v0, "newConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Landroid/view/View;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    iget-object p1, p0, LlG0;->a:LS92;

    invoke-static {p1}, LJV1;->a(LS92;)I

    move-result p1

    invoke-super {p0, p1}, LTC1;->setBackgroundColor(I)V

    return-void
.end method

.method public setBackgroundColor(I)V
    .locals 0

    return-void
.end method
