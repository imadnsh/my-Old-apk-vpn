.class public final synthetic LZ42;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LoN0;

.field public final synthetic c:Lcom/ironsource/Ta;


# direct methods
.method public synthetic constructor <init>(LoN0;Lcom/ironsource/Ta;I)V
    .locals 0

    iput p3, p0, LZ42;->a:I

    iput-object p1, p0, LZ42;->b:LoN0;

    iput-object p2, p0, LZ42;->c:Lcom/ironsource/Ta;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LZ42;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZ42;->b:LoN0;

    iget-object v1, p0, LZ42;->c:Lcom/ironsource/Ta;

    invoke-static {v0, v1}, Lcom/ironsource/Ta;->j(LoN0;Lcom/ironsource/Ta;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LZ42;->b:LoN0;

    iget-object v1, p0, LZ42;->c:Lcom/ironsource/Ta;

    invoke-static {v0, v1}, Lcom/ironsource/Ta;->r(LoN0;Lcom/ironsource/Ta;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LZ42;->b:LoN0;

    iget-object v1, p0, LZ42;->c:Lcom/ironsource/Ta;

    invoke-static {v0, v1}, Lcom/ironsource/Ta;->i(LoN0;Lcom/ironsource/Ta;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LZ42;->b:LoN0;

    iget-object v1, p0, LZ42;->c:Lcom/ironsource/Ta;

    invoke-static {v0, v1}, Lcom/ironsource/Ta;->l(LoN0;Lcom/ironsource/Ta;)V

    return-void

    :pswitch_3
    iget-object v0, p0, LZ42;->b:LoN0;

    iget-object v1, p0, LZ42;->c:Lcom/ironsource/Ta;

    invoke-static {v0, v1}, Lcom/ironsource/Ta;->k(LoN0;Lcom/ironsource/Ta;)V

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
