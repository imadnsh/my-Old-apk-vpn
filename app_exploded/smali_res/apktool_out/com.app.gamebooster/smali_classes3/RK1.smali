.class public final LRK1;
.super LA;
.source "SourceFile"


# instance fields
.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/uimanager/BaseViewManager;I)V
    .locals 0

    iput p2, p0, LRK1;->c:I

    invoke-direct {p0, p1}, LA;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;)V

    return-void
.end method


# virtual methods
.method public R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    iget v0, p0, LRK1;->c:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "name"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1, p2, p3}, LA;->R(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    iget-object p2, p0, LA;->b:Ljava/lang/Object;

    check-cast p2, Lcom/facebook/react/uimanager/BaseViewManager;

    check-cast p2, LQi2;

    if-nez p3, :cond_1

    const-string p3, ""

    goto :goto_0

    :cond_1
    check-cast p3, Ljava/lang/String;

    :goto_0
    invoke-interface {p2, p1, p3}, LQi2;->setName(Landroid/view/View;Ljava/lang/String;)V

    :goto_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
