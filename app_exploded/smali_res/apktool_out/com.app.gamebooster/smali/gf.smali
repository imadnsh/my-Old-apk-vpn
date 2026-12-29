.class public final synthetic Lgf;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/window/OnBackInvokedCallback;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, Lgf;->a:I

    iput-object p1, p0, Lgf;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onBackInvoked()V
    .locals 1

    iget v0, p0, Lgf;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lgf;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/ui/l;

    invoke-static {v0}, Lcom/vungle/ads/internal/ui/l;->b(Lcom/vungle/ads/internal/ui/l;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lgf;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    return-void

    :pswitch_1
    iget-object v0, p0, Lgf;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    invoke-static {v0}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Lgf;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/sdk/controller/ControllerActivity;

    invoke-static {v0}, Lcom/ironsource/sdk/controller/ControllerActivity;->c(Lcom/ironsource/sdk/controller/ControllerActivity;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Lgf;->b:Ljava/lang/Object;

    check-cast v0, Lof;

    invoke-virtual {v0}, Lof;->E()Z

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
