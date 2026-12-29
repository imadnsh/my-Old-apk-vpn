.class public final synthetic LK21;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lwb0;


# direct methods
.method public synthetic constructor <init>(Lwb0;I)V
    .locals 0

    iput p2, p0, LK21;->a:I

    iput-object p1, p0, LK21;->b:Lwb0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, LK21;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LK21;->b:Lwb0;

    iget-object v1, v0, Lwb0;->c:Ljava/lang/Object;

    check-cast v1, Lnz0;

    iget-object v0, v0, Lwb0;->f:Ljava/lang/Object;

    check-cast v0, LL21;

    if-eqz v0, :cond_0

    invoke-virtual {v1, v0}, Lnz0;->c(LL21;)V

    return-void

    :cond_0
    const-string v0, "observer"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    :pswitch_0
    iget-object v0, p0, LK21;->b:Lwb0;

    :try_start_0
    iget-object v1, v0, Lwb0;->g:Ljava/lang/Object;

    check-cast v1, Lsn0;

    if-eqz v1, :cond_2

    iget-object v2, v0, Lwb0;->h:Ljava/lang/Object;

    check-cast v2, LM21;

    iget-object v3, v0, Lwb0;->b:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-interface {v1, v2, v3}, Lsn0;->b(Lqn0;Ljava/lang/String;)I

    move-result v1

    iput v1, v0, Lwb0;->a:I

    iget-object v1, v0, Lwb0;->c:Ljava/lang/Object;

    check-cast v1, Lnz0;

    iget-object v0, v0, Lwb0;->f:Ljava/lang/Object;

    check-cast v0, LL21;

    if-eqz v0, :cond_1

    invoke-virtual {v1, v0}, Lnz0;->a(LL21;)V

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_0

    :cond_1
    const-string v0, "observer"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    const-string v1, "ROOM"

    const-string v2, "Cannot register multi-instance invalidation callback"

    invoke-static {v1, v2, v0}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_2
    :goto_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
