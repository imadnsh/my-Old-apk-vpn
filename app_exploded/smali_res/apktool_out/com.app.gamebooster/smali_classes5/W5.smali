.class public final synthetic LW5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/adapty/internal/crossplatform/ResultCallback;

.field public final synthetic c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;


# direct methods
.method public synthetic constructor <init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V
    .locals 0

    iput p3, p0, LW5;->a:I

    iput-object p1, p0, LW5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    iput-object p2, p0, LW5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)V
    .locals 2

    iget v0, p0, LW5;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LW5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;

    iget-object v1, p0, LW5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->r(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LW5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;

    iget-object v1, p0, LW5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->e(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LW5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, LTi2;

    iget-object v1, p0, LW5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->m(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;LTi2;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LW5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;

    iget-object v1, p0, LW5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->E(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V

    return-void

    :pswitch_3
    iget-object v0, p0, LW5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, LTi2;

    iget-object v1, p0, LW5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->i(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;LTi2;)V

    return-void

    :pswitch_4
    iget-object v0, p0, LW5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/errors/AdaptyError;

    iget-object v1, p0, LW5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->g(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void

    :pswitch_5
    iget-object v0, p0, LW5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    iget-object v1, p0, LW5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->z(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;)V

    return-void

    :pswitch_6
    iget-object v0, p0, LW5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;

    iget-object v1, p0, LW5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->b(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V

    return-void

    :pswitch_7
    iget-object v0, p0, LW5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, LTi2;

    iget-object v1, p0, LW5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->I(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;LTi2;)V

    return-void

    :pswitch_8
    iget-object v0, p0, LW5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;

    iget-object v1, p0, LW5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->k(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V

    return-void

    :pswitch_9
    iget-object v0, p0, LW5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, LTi2;

    iget-object v1, p0, LW5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->a(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;LTi2;)V

    return-void

    :pswitch_a
    iget-object v0, p0, LW5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/errors/AdaptyError;

    iget-object v1, p0, LW5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->f(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void

    :pswitch_b
    iget-object v0, p0, LW5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;

    iget-object v1, p0, LW5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->q(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
