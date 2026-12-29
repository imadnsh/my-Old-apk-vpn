.class public final synthetic Ln62;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LxF;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, Ln62;->a:I

    iput-object p1, p0, Ln62;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lr62;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, Ln62;->a:I

    const-string v1, "null cannot be cast to non-null type com.facebook.react.runtime.internal.bolts.Task<TResult of com.facebook.react.runtime.internal.bolts.Task.Companion.cancelled>"

    const-string v2, "task"

    iget-object v3, p0, Ln62;->b:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    check-cast v3, Ljava/lang/Exception;

    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Lr62;->g:Lr62;

    invoke-static {v3}, La91;->i(Ljava/lang/Exception;)Lr62;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast v3, LxF;

    sget-object v0, Lr62;->g:Lr62;

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lr62;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Lr62;->j:Lr62;

    invoke-static {p1, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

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
    sget-object v0, LU51;->d:Lv9;

    invoke-virtual {p1, v3, v0}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object p1

    :goto_0
    return-object p1

    :pswitch_1
    check-cast v3, LxF;

    sget-object v0, Lr62;->g:Lr62;

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lr62;->e()Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object p1, Lr62;->j:Lr62;

    invoke-static {p1, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, Lr62;->f()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Lr62;->c()Ljava/lang/Exception;

    move-result-object p1

    invoke-static {p1}, La91;->i(Ljava/lang/Exception;)Lr62;

    move-result-object p1

    goto :goto_1

    :cond_3
    invoke-static {p1, v3}, Lr62;->a(Lr62;LxF;)Lr62;

    move-result-object p1

    :goto_1
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
