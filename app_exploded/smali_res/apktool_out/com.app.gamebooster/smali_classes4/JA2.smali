.class public final synthetic LJA2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/ironsource/qe;


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/qe;I)V
    .locals 0

    iput p2, p0, LJA2;->a:I

    iput-object p1, p0, LJA2;->b:Lcom/ironsource/qe;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, LJA2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LJA2;->b:Lcom/ironsource/qe;

    invoke-static {v0}, Lcom/ironsource/qe;->g(Lcom/ironsource/qe;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LJA2;->b:Lcom/ironsource/qe;

    invoke-static {v0}, Lcom/ironsource/qe;->i(Lcom/ironsource/qe;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LJA2;->b:Lcom/ironsource/qe;

    invoke-static {v0}, Lcom/ironsource/qe;->k(Lcom/ironsource/qe;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LJA2;->b:Lcom/ironsource/qe;

    invoke-static {v0}, Lcom/ironsource/qe;->f(Lcom/ironsource/qe;)V

    return-void

    :pswitch_3
    iget-object v0, p0, LJA2;->b:Lcom/ironsource/qe;

    invoke-static {v0}, Lcom/ironsource/qe;->h(Lcom/ironsource/qe;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
