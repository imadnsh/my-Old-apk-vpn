.class public final LD3;
.super LHc0;
.source "SourceFile"


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Landroid/view/View;


# direct methods
.method public constructor <init>(LH3;LH3;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LD3;->j:I

    .line 3
    iput-object p1, p0, LD3;->k:Landroid/view/View;

    invoke-direct {p0, p2}, LHc0;-><init>(Landroid/view/View;)V

    return-void
.end method

.method public constructor <init>(Landroidx/appcompat/view/menu/ActionMenuItemView;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LD3;->j:I

    .line 1
    iput-object p1, p0, LD3;->k:Landroid/view/View;

    .line 2
    invoke-direct {p0, p1}, LHc0;-><init>(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public final b()LUT1;
    .locals 1

    iget v0, p0, LD3;->j:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LD3;->k:Landroid/view/View;

    check-cast v0, LH3;

    iget-object v0, v0, LH3;->d:LK3;

    iget-object v0, v0, LK3;->t:LF3;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, LCZ0;->a()LAZ0;

    move-result-object v0

    :goto_0
    return-object v0

    :pswitch_0
    iget-object v0, p0, LD3;->k:Landroid/view/View;

    check-cast v0, Landroidx/appcompat/view/menu/ActionMenuItemView;

    iget-object v0, v0, Landroidx/appcompat/view/menu/ActionMenuItemView;->m:LE3;

    if-eqz v0, :cond_1

    check-cast v0, LG3;

    iget-object v0, v0, LG3;->a:LK3;

    iget-object v0, v0, LK3;->u:LF3;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LCZ0;->a()LAZ0;

    move-result-object v0

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final c()Z
    .locals 2

    iget v0, p0, LD3;->j:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LD3;->k:Landroid/view/View;

    check-cast v0, LH3;

    iget-object v0, v0, LH3;->d:LK3;

    invoke-virtual {v0}, LK3;->n()Z

    const/4 v0, 0x1

    return v0

    :pswitch_0
    iget-object v0, p0, LD3;->k:Landroid/view/View;

    check-cast v0, Landroidx/appcompat/view/menu/ActionMenuItemView;

    iget-object v1, v0, Landroidx/appcompat/view/menu/ActionMenuItemView;->k:LoZ0;

    if-eqz v1, :cond_0

    iget-object v0, v0, Landroidx/appcompat/view/menu/ActionMenuItemView;->h:LvZ0;

    invoke-interface {v1, v0}, LoZ0;->c(LvZ0;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LD3;->b()LUT1;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, LUT1;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public d()Z
    .locals 2

    iget v0, p0, LD3;->j:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, LHc0;->d()Z

    move-result v0

    return v0

    :pswitch_0
    iget-object v0, p0, LD3;->k:Landroid/view/View;

    check-cast v0, LH3;

    iget-object v0, v0, LH3;->d:LK3;

    iget-object v1, v0, LK3;->v:Lpf0;

    if-eqz v1, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, LK3;->l()Z

    const/4 v0, 0x1

    :goto_0
    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
