.class public final synthetic Lg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/ironsource/A;


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/A;I)V
    .locals 0

    iput p2, p0, Lg;->a:I

    iput-object p1, p0, Lg;->b:Lcom/ironsource/A;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, Lg;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lg;->b:Lcom/ironsource/A;

    invoke-static {v0}, Lcom/ironsource/A;->g(Lcom/ironsource/A;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lg;->b:Lcom/ironsource/A;

    invoke-static {v0}, Lcom/ironsource/A;->r(Lcom/ironsource/A;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lg;->b:Lcom/ironsource/A;

    invoke-static {v0}, Lcom/ironsource/A;->s(Lcom/ironsource/A;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
