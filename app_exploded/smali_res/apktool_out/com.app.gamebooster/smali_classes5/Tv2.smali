.class public final synthetic LTv2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/ironsource/Ya;


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/Ya;I)V
    .locals 0

    iput p2, p0, LTv2;->a:I

    iput-object p1, p0, LTv2;->b:Lcom/ironsource/Ya;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, LTv2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LTv2;->b:Lcom/ironsource/Ya;

    invoke-static {v0}, Lcom/ironsource/Ya;->c(Lcom/ironsource/Ya;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LTv2;->b:Lcom/ironsource/Ya;

    invoke-static {v0}, Lcom/ironsource/Ya;->d(Lcom/ironsource/Ya;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
