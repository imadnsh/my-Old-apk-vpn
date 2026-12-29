.class public final synthetic LaB;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPN0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput p1, p0, LaB;->a:I

    iput-object p2, p0, LaB;->b:Ljava/lang/Object;

    iput-object p3, p0, LaB;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onStateChanged(LXN0;LEN0;)V
    .locals 2

    iget p1, p0, LaB;->a:I

    iget-object v0, p0, LaB;->c:Ljava/lang/Object;

    iget-object v1, p0, LaB;->b:Ljava/lang/Object;

    packed-switch p1, :pswitch_data_0

    check-cast v1, LtZ0;

    check-cast v0, LJZ0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, LEN0;->ON_DESTROY:LEN0;

    if-ne p2, p1, :cond_0

    invoke-virtual {v1, v0}, LtZ0;->b(LJZ0;)V

    :cond_0
    return-void

    :pswitch_0
    check-cast v1, LUd1;

    check-cast v0, Landroidx/activity/ComponentActivity;

    sget p1, Landroidx/activity/ComponentActivity;->a:I

    const-string p1, "$dispatcher"

    invoke-static {v1, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, LEN0;->ON_CREATE:LEN0;

    if-ne p2, p1, :cond_1

    sget-object p1, LbB;->a:LbB;

    invoke-virtual {p1, v0}, LbB;->a(Landroid/app/Activity;)Landroid/window/OnBackInvokedDispatcher;

    move-result-object p1

    const-string p2, "invoker"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, v1, LUd1;->e:Landroid/window/OnBackInvokedDispatcher;

    iget-boolean p1, v1, LUd1;->g:Z

    invoke-virtual {v1, p1}, LUd1;->e(Z)V

    :cond_1
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
