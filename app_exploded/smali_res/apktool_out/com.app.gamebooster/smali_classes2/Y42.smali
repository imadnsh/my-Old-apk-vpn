.class public final synthetic LY42;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/ironsource/Ta;

.field public final synthetic c:Lcom/ironsource/Qa;


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/Ta;Lcom/ironsource/Qa;I)V
    .locals 0

    iput p3, p0, LY42;->a:I

    iput-object p1, p0, LY42;->b:Lcom/ironsource/Ta;

    iput-object p2, p0, LY42;->c:Lcom/ironsource/Qa;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LY42;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LY42;->b:Lcom/ironsource/Ta;

    iget-object v1, p0, LY42;->c:Lcom/ironsource/Qa;

    invoke-static {v0, v1}, Lcom/ironsource/Ta;->p(Lcom/ironsource/Ta;Lcom/ironsource/Qa;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LY42;->b:Lcom/ironsource/Ta;

    iget-object v1, p0, LY42;->c:Lcom/ironsource/Qa;

    invoke-static {v0, v1}, Lcom/ironsource/Ta;->g(Lcom/ironsource/Ta;Lcom/ironsource/Qa;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
