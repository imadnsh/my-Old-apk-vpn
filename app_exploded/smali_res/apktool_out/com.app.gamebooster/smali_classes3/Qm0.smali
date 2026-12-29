.class public abstract LQm0;
.super Landroid/os/Binder;
.source "SourceFile"

# interfaces
.implements LRm0;


# direct methods
.method public static f(Landroid/os/IBinder;)LRm0;
    .locals 2

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    sget-object v0, LRm0;->Z8:Ljava/lang/String;

    invoke-interface {p0, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    if-eqz v0, :cond_1

    instance-of v1, v0, LRm0;

    if-eqz v1, :cond_1

    check-cast v0, LRm0;

    return-object v0

    :cond_1
    new-instance v0, LPm0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p0, v0, LPm0;->a:Landroid/os/IBinder;

    return-object v0
.end method
