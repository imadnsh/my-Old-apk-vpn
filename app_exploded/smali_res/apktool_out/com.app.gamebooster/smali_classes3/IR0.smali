.class public final LIR0;
.super Landroid/app/Dialog;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/app/Activity;LTs;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LIR0;->a:I

    iput-object p2, p0, LIR0;->b:Ljava/lang/Object;

    const p2, 0x7f140306

    .line 5
    invoke-direct {p0, p1, p2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    return-void
.end method

.method public constructor <init>(Landroid/view/View;Landroid/app/Activity;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LIR0;->a:I

    const v0, 0x7f140305

    .line 1
    invoke-direct {p0, p2, v0}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 2
    iput-object p1, p0, LIR0;->b:Ljava/lang/Object;

    const/4 p2, 0x1

    .line 3
    invoke-virtual {p0, p2}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    if-eqz p1, :cond_0

    .line 4
    invoke-virtual {p0, p1}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 4

    iget v0, p0, LIR0;->a:I

    iget-object v1, p0, LIR0;->b:Ljava/lang/Object;

    const/high16 v2, -0x1000000

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object p1

    const-string v0, "Required value was null."

    if-eqz p1, :cond_1

    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v3, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {p1, v3}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    check-cast v1, LTs;

    iget-object p1, v1, LTs;->e:Ljava/lang/Object;

    check-cast p1, LQE1;

    if-eqz p1, :cond_0

    new-instance v0, LyZ;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LyZ;-><init>(I)V

    sget-object v1, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p1, v0}, Lpn2;->m(Landroid/view/View;LLd1;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    invoke-super {p0, p1}, Landroid/app/Dialog;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object p1

    if-eqz p1, :cond_2

    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v0, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {p1, v0}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_2
    check-cast v1, Landroid/view/View;

    if-eqz v1, :cond_3

    new-instance p1, LIG;

    const/16 v0, 0x11

    const/4 v2, 0x0

    invoke-direct {p1, v0, v2}, LIG;-><init>(IB)V

    new-instance v0, LFb;

    const/4 v2, 0x2

    invoke-direct {v0, p1, v2}, LFb;-><init>(Ljava/lang/Object;I)V

    sget-object p1, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {v1, v0}, Lpn2;->m(Landroid/view/View;LLd1;)V

    :cond_3
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 3

    iget v0, p0, LIR0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->onKeyUp(ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1

    :pswitch_0
    iget-object v0, p0, LIR0;->b:Ljava/lang/Object;

    check-cast v0, LTs;

    const-string v1, "event"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v1, 0x52

    if-ne p1, v1, :cond_0

    iget-object p1, v0, LTs;->b:Ljava/lang/Object;

    check-cast p1, LBS;

    invoke-interface {p1}, LBS;->x()V

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    iget-object v1, v0, LTs;->c:Ljava/lang/Object;

    check-cast v1, LCU1;

    invoke-virtual {p0}, Landroid/app/Dialog;->getCurrentFocus()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v1, p1, v2}, LCU1;->e(ILandroid/view/View;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v0, v0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LBS;

    invoke-interface {v0}, LBS;->u()V

    :cond_1
    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->onKeyUp(ILandroid/view/KeyEvent;)Z

    move-result p1

    :goto_0
    return p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
