.class public final Lap1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/Player$Listener;
.implements LIa2;
.implements Landroid/view/View$OnClickListener;
.implements Landroid/widget/PopupWindow$OnDismissListener;


# instance fields
.field public final synthetic a:Lnp1;


# direct methods
.method public constructor <init>(Lnp1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lap1;->a:Lnp1;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    iget-object v0, p0, Lap1;->a:Lnp1;

    iget-object v1, v0, Lnp1;->j0:Landroidx/media3/common/Player;

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    iget-object v2, v0, Lnp1;->a:Lsp1;

    invoke-virtual {v2}, Lsp1;->g()V

    iget-object v2, v0, Lnp1;->n:Landroid/widget/ImageView;

    if-ne v2, p1, :cond_1

    const/16 p1, 0x9

    invoke-interface {v1, p1}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result p1

    if-eqz p1, :cond_b

    invoke-interface {v1}, Landroidx/media3/common/Player;->seekToNext()V

    return-void

    :cond_1
    iget-object v2, v0, Lnp1;->m:Landroid/widget/ImageView;

    if-ne v2, p1, :cond_2

    const/4 p1, 0x7

    invoke-interface {v1, p1}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result p1

    if-eqz p1, :cond_b

    invoke-interface {v1}, Landroidx/media3/common/Player;->seekToPrevious()V

    return-void

    :cond_2
    iget-object v2, v0, Lnp1;->p:Landroid/view/View;

    if-ne v2, p1, :cond_3

    invoke-interface {v1}, Landroidx/media3/common/Player;->getPlaybackState()I

    move-result p1

    const/4 v0, 0x4

    if-eq p1, v0, :cond_b

    const/16 p1, 0xc

    invoke-interface {v1, p1}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result p1

    if-eqz p1, :cond_b

    invoke-interface {v1}, Landroidx/media3/common/Player;->seekForward()V

    return-void

    :cond_3
    iget-object v2, v0, Lnp1;->q:Landroid/view/View;

    if-ne v2, p1, :cond_4

    const/16 p1, 0xb

    invoke-interface {v1, p1}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result p1

    if-eqz p1, :cond_b

    invoke-interface {v1}, Landroidx/media3/common/Player;->seekBack()V

    return-void

    :cond_4
    iget-object v2, v0, Lnp1;->o:Landroid/widget/ImageView;

    if-ne v2, p1, :cond_5

    iget-boolean p1, v0, Lnp1;->o0:Z

    invoke-static {v1, p1}, Landroidx/media3/common/util/Util;->handlePlayPauseButtonAction(Landroidx/media3/common/Player;Z)Z

    return-void

    :cond_5
    iget-object v2, v0, Lnp1;->t:Landroid/widget/ImageView;

    if-ne v2, p1, :cond_6

    const/16 p1, 0xf

    invoke-interface {v1, p1}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result p1

    if-eqz p1, :cond_b

    invoke-interface {v1}, Landroidx/media3/common/Player;->getRepeatMode()I

    move-result p1

    iget v0, v0, Lnp1;->t0:I

    invoke-static {p1, v0}, Landroidx/media3/common/util/RepeatModeUtil;->getNextRepeatMode(II)I

    move-result p1

    invoke-interface {v1, p1}, Landroidx/media3/common/Player;->setRepeatMode(I)V

    return-void

    :cond_6
    iget-object v2, v0, Lnp1;->u:Landroid/widget/ImageView;

    if-ne v2, p1, :cond_7

    const/16 p1, 0xe

    invoke-interface {v1, p1}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result p1

    if-eqz p1, :cond_b

    invoke-interface {v1}, Landroidx/media3/common/Player;->getShuffleModeEnabled()Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    invoke-interface {v1, p1}, Landroidx/media3/common/Player;->setShuffleModeEnabled(Z)V

    return-void

    :cond_7
    iget-object v1, v0, Lnp1;->z:Landroid/view/View;

    if-ne v1, p1, :cond_8

    iget-object p1, v0, Lnp1;->a:Lsp1;

    invoke-virtual {p1}, Lsp1;->f()V

    iget-object p1, v0, Lnp1;->f:Lgp1;

    iget-object v1, v0, Lnp1;->z:Landroid/view/View;

    invoke-virtual {v0, p1, v1}, Lnp1;->e(Landroidx/recyclerview/widget/j;Landroid/view/View;)V

    return-void

    :cond_8
    iget-object v1, v0, Lnp1;->A:Landroid/view/View;

    if-ne v1, p1, :cond_9

    iget-object p1, v0, Lnp1;->a:Lsp1;

    invoke-virtual {p1}, Lsp1;->f()V

    iget-object p1, v0, Lnp1;->g:Ldp1;

    iget-object v1, v0, Lnp1;->A:Landroid/view/View;

    invoke-virtual {v0, p1, v1}, Lnp1;->e(Landroidx/recyclerview/widget/j;Landroid/view/View;)V

    return-void

    :cond_9
    iget-object v1, v0, Lnp1;->B:Landroid/view/View;

    if-ne v1, p1, :cond_a

    iget-object p1, v0, Lnp1;->a:Lsp1;

    invoke-virtual {p1}, Lsp1;->f()V

    iget-object p1, v0, Lnp1;->i:LZo1;

    iget-object v1, v0, Lnp1;->B:Landroid/view/View;

    invoke-virtual {v0, p1, v1}, Lnp1;->e(Landroidx/recyclerview/widget/j;Landroid/view/View;)V

    return-void

    :cond_a
    iget-object v1, v0, Lnp1;->w:Landroid/widget/ImageView;

    if-ne v1, p1, :cond_b

    iget-object p1, v0, Lnp1;->a:Lsp1;

    invoke-virtual {p1}, Lsp1;->f()V

    iget-object p1, v0, Lnp1;->h:Lip1;

    iget-object v1, v0, Lnp1;->w:Landroid/widget/ImageView;

    invoke-virtual {v0, p1, v1}, Lnp1;->e(Landroidx/recyclerview/widget/j;Landroid/view/View;)V

    :cond_b
    :goto_0
    return-void
.end method

.method public final onDismiss()V
    .locals 2

    iget-object v0, p0, Lap1;->a:Lnp1;

    iget-boolean v1, v0, Lnp1;->z0:Z

    if-eqz v1, :cond_0

    iget-object v0, v0, Lnp1;->a:Lsp1;

    invoke-virtual {v0}, Lsp1;->g()V

    :cond_0
    return-void
.end method

.method public final onEvents(Landroidx/media3/common/Player;Landroidx/media3/common/Player$Events;)V
    .locals 4

    const/4 p1, 0x4

    const/4 v0, 0x5

    const/16 v1, 0xd

    filled-new-array {p1, v0, v1}, [I

    move-result-object v2

    invoke-virtual {p2, v2}, Landroidx/media3/common/Player$Events;->containsAny([I)Z

    move-result v2

    iget-object v3, p0, Lap1;->a:Lnp1;

    if-eqz v2, :cond_0

    invoke-virtual {v3}, Lnp1;->m()V

    :cond_0
    const/4 v2, 0x7

    filled-new-array {p1, v0, v2, v1}, [I

    move-result-object p1

    invoke-virtual {p2, p1}, Landroidx/media3/common/Player$Events;->containsAny([I)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {v3}, Lnp1;->o()V

    :cond_1
    const/16 p1, 0x8

    filled-new-array {p1, v1}, [I

    move-result-object p1

    invoke-virtual {p2, p1}, Landroidx/media3/common/Player$Events;->containsAny([I)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-virtual {v3}, Lnp1;->p()V

    :cond_2
    const/16 p1, 0x9

    filled-new-array {p1, v1}, [I

    move-result-object p1

    invoke-virtual {p2, p1}, Landroidx/media3/common/Player$Events;->containsAny([I)Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-virtual {v3}, Lnp1;->r()V

    :cond_3
    new-array p1, v2, [I

    fill-array-data p1, :array_0

    invoke-virtual {p2, p1}, Landroidx/media3/common/Player$Events;->containsAny([I)Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-virtual {v3}, Lnp1;->l()V

    :cond_4
    const/16 p1, 0xb

    const/4 v0, 0x0

    filled-new-array {p1, v0, v1}, [I

    move-result-object p1

    invoke-virtual {p2, p1}, Landroidx/media3/common/Player$Events;->containsAny([I)Z

    move-result p1

    if-eqz p1, :cond_5

    invoke-virtual {v3}, Lnp1;->s()V

    :cond_5
    const/16 p1, 0xc

    filled-new-array {p1, v1}, [I

    move-result-object p1

    invoke-virtual {p2, p1}, Landroidx/media3/common/Player$Events;->containsAny([I)Z

    move-result p1

    if-eqz p1, :cond_6

    invoke-virtual {v3}, Lnp1;->n()V

    :cond_6
    const/4 p1, 0x2

    filled-new-array {p1, v1}, [I

    move-result-object p1

    invoke-virtual {p2, p1}, Landroidx/media3/common/Player$Events;->containsAny([I)Z

    move-result p1

    if-eqz p1, :cond_7

    invoke-virtual {v3}, Lnp1;->t()V

    :cond_7
    return-void

    nop

    :array_0
    .array-data 4
        0x8
        0x9
        0xb
        0x0
        0x10
        0x11
        0xd
    .end array-data
.end method
