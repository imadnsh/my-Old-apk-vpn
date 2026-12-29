.class public final synthetic LQz1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LxF;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LQz1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lr62;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LQz1;->a:I

    const-string v1, "task"

    packed-switch v0, :pswitch_data_0

    sget-object v0, Lr62;->g:Lr62;

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lr62;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Lr62;->j:Lr62;

    const-string v0, "null cannot be cast to non-null type com.facebook.react.runtime.internal.bolts.Task<TResult of com.facebook.react.runtime.internal.bolts.Task.Companion.cancelled>"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lr62;->f()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Lr62;->c()Ljava/lang/Exception;

    move-result-object p1

    invoke-static {p1}, La91;->i(Ljava/lang/Exception;)Lr62;

    move-result-object p1

    goto :goto_0

    :cond_1
    sget-object p1, Lr62;->g:Lr62;

    :goto_0
    return-object p1

    :pswitch_0
    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lr62;->d()Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_2

    check-cast p1, LTz1;

    iget-object p1, p1, LTz1;->a:Lcom/facebook/react/runtime/ReactInstance;

    return-object p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Required value was null."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
