.class public final LL8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LOU;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LL8;->a:I

    iput-object p1, p0, LL8;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 3

    iget v0, p0, LL8;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LL8;->b:Ljava/lang/Object;

    check-cast v0, Lde2;

    invoke-virtual {v0}, Lde2;->i()V

    return-void

    :pswitch_0
    iget-object v0, p0, LL8;->b:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :pswitch_1
    iget-object v0, p0, LL8;->b:Ljava/lang/Object;

    check-cast v0, LOL0;

    const/4 v1, 0x1

    iput-boolean v1, v0, LOL0;->f:Z

    return-void

    :pswitch_2
    iget-object v0, p0, LL8;->b:Ljava/lang/Object;

    check-cast v0, LSL0;

    iget-object v1, v0, LSL0;->c:Lne0;

    if-eqz v1, :cond_0

    const/4 v2, 0x0

    iput-boolean v2, v1, Lne0;->a:Z

    :cond_0
    const/4 v1, 0x0

    iput-object v1, v0, LSL0;->c:Lne0;

    return-void

    :pswitch_3
    iget-object v0, p0, LL8;->b:Ljava/lang/Object;

    check-cast v0, LCL0;

    const/4 v1, 0x0

    iput-object v1, v0, LCL0;->d:LwB;

    return-void

    :pswitch_4
    iget-object v0, p0, LL8;->b:Ljava/lang/Object;

    check-cast v0, Lq82;

    invoke-virtual {v0}, Lq82;->o()V

    return-void

    :pswitch_5
    iget-object v0, p0, LL8;->b:Ljava/lang/Object;

    check-cast v0, Lbn;

    iget-object v0, v0, Lbn;->c:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LZm;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LZm;->close()V

    :cond_1
    return-void

    :pswitch_6
    iget-object v0, p0, LL8;->b:Ljava/lang/Object;

    check-cast v0, LYa;

    iget-object v1, v0, LYa;->e:LnX1;

    iget-object v2, v1, LnX1;->h:LWX0;

    if-eqz v2, :cond_2

    invoke-virtual {v2}, LWX0;->g()V

    :cond_2
    invoke-virtual {v1}, LnX1;->a()V

    iget-object v1, v0, LYa;->h:Landroid/view/ActionMode;

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Landroid/view/ActionMode;->finish()V

    :cond_3
    const/4 v1, 0x0

    iput-object v1, v0, LYa;->h:Landroid/view/ActionMode;

    return-void

    :pswitch_7
    iget-object v0, p0, LL8;->b:Ljava/lang/Object;

    check-cast v0, Lxq1;

    invoke-virtual {v0}, Lo0;->disposeComposition()V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    invoke-static {v0, v1}, LYo2;->g(Landroid/view/View;LXN0;)V

    iget-object v1, v0, Lxq1;->g:Landroid/view/WindowManager;

    invoke-interface {v1, v0}, Landroid/view/WindowManager;->removeViewImmediate(Landroid/view/View;)V

    return-void

    :pswitch_8
    iget-object v0, p0, LL8;->b:Ljava/lang/Object;

    check-cast v0, LET;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    iget-object v0, v0, LET;->g:LyT;

    invoke-virtual {v0}, Lo0;->disposeComposition()V

    return-void

    :pswitch_9
    iget-object v0, p0, LL8;->b:Ljava/lang/Object;

    check-cast v0, LSU;

    iget-object v0, v0, LSU;->b:LTU;

    invoke-virtual {v0}, LTU;->invoke()Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
