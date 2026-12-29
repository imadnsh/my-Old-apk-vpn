.class public final synthetic Lm62;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LxF;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lu62;

.field public final synthetic c:LxF;

.field public final synthetic d:Ljava/util/concurrent/Executor;


# direct methods
.method public synthetic constructor <init>(Lu62;LxF;Ljava/util/concurrent/Executor;I)V
    .locals 0

    iput p4, p0, Lm62;->a:I

    iput-object p1, p0, Lm62;->b:Lu62;

    iput-object p2, p0, Lm62;->c:LxF;

    iput-object p3, p0, Lm62;->d:Ljava/util/concurrent/Executor;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lr62;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, Lm62;->a:I

    sget-object v1, LTi2;->a:LTi2;

    const-string v2, "task"

    iget-object v3, p0, Lm62;->d:Ljava/util/concurrent/Executor;

    iget-object v4, p0, Lm62;->c:LxF;

    iget-object v5, p0, Lm62;->b:Lu62;

    packed-switch v0, :pswitch_data_0

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lr62;->g:Lr62;

    :try_start_0
    new-instance v0, Lq62;

    const/4 v2, 0x0

    invoke-direct {v0, v4, p1, v5, v2}, Lq62;-><init>(LxF;Lr62;Lu62;I)V

    invoke-interface {v3, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    new-instance v0, Lcom/facebook/react/runtime/internal/bolts/ExecutorException;

    invoke-direct {v0, p1}, Lcom/facebook/react/runtime/internal/bolts/ExecutorException;-><init>(Ljava/lang/Exception;)V

    invoke-virtual {v5, v0}, Lu62;->d(Ljava/lang/Exception;)V

    :goto_0
    return-object v1

    :pswitch_0
    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lr62;->g:Lr62;

    invoke-static {v5, v4, p1, v3}, La91;->d(Lu62;LxF;Lr62;Ljava/util/concurrent/Executor;)V

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
