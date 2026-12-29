.class public final synthetic LFx;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LFx;->a:I

    iput-object p1, p0, LFx;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onFocusChange(Landroid/view/View;Z)V
    .locals 3

    iget p1, p0, LFx;->a:I

    packed-switch p1, :pswitch_data_0

    iget-object p1, p0, LFx;->b:Ljava/lang/Object;

    check-cast p1, LvO1;

    iget v0, p1, LvO1;->m:I

    if-eqz p2, :cond_0

    new-instance p2, Lr52;

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v1

    const/16 v2, 0x15

    invoke-direct {p2, v0, v1, v2}, Lr52;-><init>(III)V

    goto :goto_0

    :cond_0
    new-instance p2, Lr52;

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v1

    const/16 v2, 0x13

    invoke-direct {p2, v0, v1, v2}, Lr52;-><init>(III)V

    :goto_0
    invoke-virtual {p1, p2}, LvO1;->r(Ld20;)V

    return-void

    :pswitch_0
    iget-object p1, p0, LFx;->b:Ljava/lang/Object;

    check-cast p1, LQX;

    iput-boolean p2, p1, LQX;->l:Z

    invoke-virtual {p1}, LR00;->q()V

    if-nez p2, :cond_1

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LQX;->t(Z)V

    iput-boolean p2, p1, LQX;->m:Z

    :cond_1
    return-void

    :pswitch_1
    iget-object p1, p0, LFx;->b:Ljava/lang/Object;

    check-cast p1, LIx;

    invoke-virtual {p1}, LIx;->u()Z

    move-result p2

    invoke-virtual {p1, p2}, LIx;->t(Z)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
