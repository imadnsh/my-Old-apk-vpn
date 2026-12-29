.class public final synthetic LU5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/utils/ResultCallback;
.implements Lcom/adapty/utils/ErrorCallback;
.implements Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/adapty/internal/crossplatform/ResultCallback;

.field public final synthetic c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;


# direct methods
.method public synthetic constructor <init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V
    .locals 0

    iput p3, p0, LU5;->a:I

    iput-object p1, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    iput-object p2, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onDialogAction(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    iget-object v1, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-static {v0, v1, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->x(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;)V

    return-void
.end method

.method public onResult(Lcom/adapty/errors/AdaptyError;)V
    .locals 2

    .line 1
    iget v0, p0, LU5;->a:I

    sparse-switch v0, :sswitch_data_0

    iget-object v0, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    iget-object v1, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-static {v0, v1, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->n(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void

    :sswitch_0
    iget-object v0, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    iget-object v1, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-static {v0, v1, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->C(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void

    :sswitch_1
    iget-object v0, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    iget-object v1, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-static {v0, v1, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->D(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void

    :sswitch_2
    iget-object v0, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    iget-object v1, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-static {v0, v1, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->u(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void

    :sswitch_3
    iget-object v0, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    iget-object v1, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-static {v0, v1, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->B(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void

    :sswitch_4
    iget-object v0, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    iget-object v1, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-static {v0, v1, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->d(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void

    :sswitch_5
    iget-object v0, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    iget-object v1, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-static {v0, v1, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->K(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void

    :sswitch_6
    iget-object v0, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    iget-object v1, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-static {v0, v1, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->A(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void

    :sswitch_7
    iget-object v0, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    iget-object v1, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-static {v0, v1, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->l(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x1 -> :sswitch_7
        0x2 -> :sswitch_6
        0x7 -> :sswitch_5
        0x8 -> :sswitch_4
        0x9 -> :sswitch_3
        0xb -> :sswitch_2
        0x10 -> :sswitch_1
        0x13 -> :sswitch_0
    .end sparse-switch
.end method

.method public onResult(Ljava/lang/Object;)V
    .locals 2

    .line 2
    iget v0, p0, LU5;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lcom/adapty/errors/AdaptyError;

    invoke-virtual {p0, p1}, LU5;->onResult(Lcom/adapty/errors/AdaptyError;)V

    return-void

    :pswitch_0
    check-cast p1, Lcom/adapty/errors/AdaptyError;

    invoke-virtual {p0, p1}, LU5;->onResult(Lcom/adapty/errors/AdaptyError;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    iget-object v1, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->s(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    iget-object v1, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->G(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void

    :pswitch_3
    check-cast p1, Lcom/adapty/errors/AdaptyError;

    invoke-virtual {p0, p1}, LU5;->onResult(Lcom/adapty/errors/AdaptyError;)V

    return-void

    :pswitch_4
    iget-object v0, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    iget-object v1, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->h(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void

    :pswitch_5
    iget-object v0, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    iget-object v1, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->H(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void

    :pswitch_6
    iget-object v0, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    iget-object v1, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->w(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void

    :pswitch_7
    iget-object v0, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    iget-object v1, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->c(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void

    :pswitch_8
    check-cast p1, Lcom/adapty/errors/AdaptyError;

    invoke-virtual {p0, p1}, LU5;->onResult(Lcom/adapty/errors/AdaptyError;)V

    return-void

    :pswitch_9
    iget-object v0, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    iget-object v1, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->t(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void

    :pswitch_a
    check-cast p1, Lcom/adapty/errors/AdaptyError;

    invoke-virtual {p0, p1}, LU5;->onResult(Lcom/adapty/errors/AdaptyError;)V

    return-void

    :pswitch_b
    check-cast p1, Lcom/adapty/errors/AdaptyError;

    invoke-virtual {p0, p1}, LU5;->onResult(Lcom/adapty/errors/AdaptyError;)V

    return-void

    :pswitch_c
    check-cast p1, Lcom/adapty/errors/AdaptyError;

    invoke-virtual {p0, p1}, LU5;->onResult(Lcom/adapty/errors/AdaptyError;)V

    return-void

    :pswitch_d
    iget-object v0, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    iget-object v1, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->F(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void

    :pswitch_e
    iget-object v0, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    iget-object v1, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->o(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void

    :pswitch_f
    iget-object v0, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    iget-object v1, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->y(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void

    :pswitch_10
    iget-object v0, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    iget-object v1, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->v(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void

    :pswitch_11
    check-cast p1, Lcom/adapty/errors/AdaptyError;

    invoke-virtual {p0, p1}, LU5;->onResult(Lcom/adapty/errors/AdaptyError;)V

    return-void

    :pswitch_12
    check-cast p1, Lcom/adapty/errors/AdaptyError;

    invoke-virtual {p0, p1}, LU5;->onResult(Lcom/adapty/errors/AdaptyError;)V

    return-void

    :pswitch_13
    iget-object v0, p0, LU5;->c:Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    iget-object v1, p0, LU5;->b:Lcom/adapty/internal/crossplatform/ResultCallback;

    invoke-static {v1, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->p(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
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
