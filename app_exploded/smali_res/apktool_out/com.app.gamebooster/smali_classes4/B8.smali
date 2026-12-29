.class public final LB8;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LC8;


# direct methods
.method public synthetic constructor <init>(LC8;I)V
    .locals 0

    iput p2, p0, LB8;->i:I

    iput-object p1, p0, LB8;->j:LC8;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, LB8;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LEN1;

    iget-object v0, p1, LEN1;->b:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LB8;->j:LC8;

    iget-object v1, v0, LC8;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->getSnapshotObserver()LMj1;

    move-result-object v1

    iget-object v2, v0, LC8;->N:LB8;

    new-instance v3, Lf3;

    const/4 v4, 0x3

    invoke-direct {v3, v4, p1, v0}, Lf3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object v0, v1, LMj1;->a:LnX1;

    invoke-virtual {v0, p1, v2, v3}, LnX1;->c(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lte0;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Landroid/view/accessibility/AccessibilityEvent;

    iget-object v0, p0, LB8;->j:LC8;

    iget-object v1, v0, LC8;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    iget-object v0, v0, LC8;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-interface {v1, v0, p1}, Landroid/view/ViewParent;->requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
