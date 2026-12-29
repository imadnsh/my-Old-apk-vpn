.class public final synthetic LX42;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/ironsource/Ta;


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/Ta;I)V
    .locals 0

    iput p2, p0, LX42;->a:I

    iput-object p1, p0, LX42;->b:Lcom/ironsource/Ta;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, LX42;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LX42;->b:Lcom/ironsource/Ta;

    invoke-static {v0}, Lcom/ironsource/Ta;->e(Lcom/ironsource/Ta;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LX42;->b:Lcom/ironsource/Ta;

    invoke-static {v0}, Lcom/ironsource/Ta;->n(Lcom/ironsource/Ta;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LX42;->b:Lcom/ironsource/Ta;

    invoke-static {v0}, Lcom/ironsource/Ta;->t(Lcom/ironsource/Ta;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LX42;->b:Lcom/ironsource/Ta;

    invoke-static {v0}, Lcom/ironsource/Ta;->h(Lcom/ironsource/Ta;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
