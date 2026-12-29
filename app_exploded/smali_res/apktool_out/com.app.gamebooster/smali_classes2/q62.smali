.class public final synthetic Lq62;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LxF;

.field public final synthetic c:Lr62;

.field public final synthetic d:Lu62;


# direct methods
.method public synthetic constructor <init>(LxF;Lr62;Lu62;I)V
    .locals 0

    iput p4, p0, Lq62;->a:I

    iput-object p1, p0, Lq62;->b:LxF;

    iput-object p2, p0, Lq62;->c:Lr62;

    iput-object p3, p0, Lq62;->d:Lu62;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, Lq62;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lq62;->b:LxF;

    iget-object v1, p0, Lq62;->c:Lr62;

    iget-object v2, p0, Lq62;->d:Lu62;

    :try_start_0
    invoke-interface {v0, v1}, LxF;->a(Lr62;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr62;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {v2, v0}, Lu62;->e(Ljava/lang/Object;)V

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_0

    :cond_0
    new-instance v1, Lp62;

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Lp62;-><init>(Lu62;I)V

    invoke-static {v0, v1}, Lr62;->a(Lr62;LxF;)Lr62;
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :goto_0
    invoke-virtual {v2, v0}, Lu62;->d(Ljava/lang/Exception;)V

    goto :goto_1

    :catch_1
    invoke-virtual {v2}, Lu62;->c()V

    :goto_1
    return-void

    :pswitch_0
    iget-object v0, p0, Lq62;->b:LxF;

    iget-object v1, p0, Lq62;->c:Lr62;

    iget-object v2, p0, Lq62;->d:Lu62;

    :try_start_1
    invoke-interface {v0, v1}, LxF;->a(Lr62;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v2, v0}, Lu62;->e(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    goto :goto_2

    :catch_2
    move-exception v0

    invoke-virtual {v2, v0}, Lu62;->d(Ljava/lang/Exception;)V

    goto :goto_2

    :catch_3
    invoke-virtual {v2}, Lu62;->c()V

    :goto_2
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
