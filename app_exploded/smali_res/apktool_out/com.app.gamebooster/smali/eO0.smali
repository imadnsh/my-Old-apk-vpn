.class public abstract LeO0;
.super Landroid/app/Service;
.source "SourceFile"

# interfaces
.implements LXN0;


# instance fields
.field public final a:LpI1;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    new-instance v0, LpI1;

    invoke-direct {v0, p0}, LpI1;-><init>(LeO0;)V

    iput-object v0, p0, LeO0;->a:LpI1;

    return-void
.end method


# virtual methods
.method public final getLifecycle()LHN0;
    .locals 1

    iget-object v0, p0, LeO0;->a:LpI1;

    iget-object v0, v0, LpI1;->b:Ljava/lang/Object;

    check-cast v0, LZN0;

    return-object v0
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 1

    const-string v0, "intent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LeO0;->a:LpI1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LEN0;->ON_START:LEN0;

    invoke-virtual {p1, v0}, LpI1;->o(LEN0;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public onCreate()V
    .locals 2

    iget-object v0, p0, LeO0;->a:LpI1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LEN0;->ON_CREATE:LEN0;

    invoke-virtual {v0, v1}, LpI1;->o(LEN0;)V

    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    return-void
.end method

.method public onDestroy()V
    .locals 2

    iget-object v0, p0, LeO0;->a:LpI1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LEN0;->ON_STOP:LEN0;

    invoke-virtual {v0, v1}, LpI1;->o(LEN0;)V

    sget-object v1, LEN0;->ON_DESTROY:LEN0;

    invoke-virtual {v0, v1}, LpI1;->o(LEN0;)V

    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    return-void
.end method

.method public final onStart(Landroid/content/Intent;I)V
    .locals 2

    iget-object v0, p0, LeO0;->a:LpI1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LEN0;->ON_START:LEN0;

    invoke-virtual {v0, v1}, LpI1;->o(LEN0;)V

    invoke-super {p0, p1, p2}, Landroid/app/Service;->onStart(Landroid/content/Intent;I)V

    return-void
.end method
