.class public final LvI;
.super LMd1;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LvI;->a:I

    iput-object p1, p0, LvI;->b:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LMd1;-><init>(Z)V

    return-void
.end method


# virtual methods
.method public final handleOnBackPressed()V
    .locals 2

    iget v0, p0, LvI;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LvI;->b:Ljava/lang/Object;

    check-cast v0, LV9;

    invoke-virtual {v0}, LV9;->invoke()Ljava/lang/Object;

    return-void

    :pswitch_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LMd1;->setEnabled(Z)V

    iget-object v0, p0, LvI;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/ReactActivity;

    invoke-virtual {v0}, Lcom/facebook/react/ReactActivity;->onBackPressed()V

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, LMd1;->setEnabled(Z)V

    return-void

    :pswitch_1
    iget-object v0, p0, LvI;->b:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :pswitch_2
    iget-object v0, p0, LvI;->b:Ljava/lang/Object;

    check-cast v0, LwI;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LHO1;->setIconified(Z)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
