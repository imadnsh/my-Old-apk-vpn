.class public final synthetic LZA2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/ironsource/x6;


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/x6;I)V
    .locals 0

    iput p2, p0, LZA2;->a:I

    iput-object p1, p0, LZA2;->b:Lcom/ironsource/x6;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, LZA2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZA2;->b:Lcom/ironsource/x6;

    invoke-static {v0}, Lcom/ironsource/x6;->U(Lcom/ironsource/x6;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LZA2;->b:Lcom/ironsource/x6;

    invoke-static {v0}, Lcom/ironsource/x6;->O(Lcom/ironsource/x6;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LZA2;->b:Lcom/ironsource/x6;

    invoke-static {v0}, Lcom/ironsource/x6;->R(Lcom/ironsource/x6;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LZA2;->b:Lcom/ironsource/x6;

    invoke-static {v0}, Lcom/ironsource/x6;->L(Lcom/ironsource/x6;)V

    return-void

    :pswitch_3
    iget-object v0, p0, LZA2;->b:Lcom/ironsource/x6;

    invoke-static {v0}, Lcom/ironsource/x6;->T(Lcom/ironsource/x6;)V

    return-void

    :pswitch_4
    iget-object v0, p0, LZA2;->b:Lcom/ironsource/x6;

    invoke-static {v0}, Lcom/ironsource/x6;->Q(Lcom/ironsource/x6;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
