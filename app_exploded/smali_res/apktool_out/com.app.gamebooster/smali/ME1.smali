.class public final synthetic LME1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LQE1;


# direct methods
.method public synthetic constructor <init>(LQE1;I)V
    .locals 0

    iput p2, p0, LME1;->a:I

    iput-object p1, p0, LME1;->b:LQE1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    iget p1, p0, LME1;->a:I

    packed-switch p1, :pswitch_data_0

    iget-object p1, p0, LME1;->b:LQE1;

    iget-object p1, p1, LQE1;->a:LBS;

    invoke-interface {p1}, LBS;->g()V

    return-void

    :pswitch_0
    iget-object p1, p0, LME1;->b:LQE1;

    iget-object p1, p1, LQE1;->a:LBS;

    invoke-interface {p1}, LBS;->u()V

    return-void

    :pswitch_1
    iget-object p1, p0, LME1;->b:LQE1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
