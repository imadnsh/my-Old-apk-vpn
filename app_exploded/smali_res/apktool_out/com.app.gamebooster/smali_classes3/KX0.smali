.class public abstract LKX0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(LXj;Ljava/lang/Object;)V
    .locals 1

    check-cast p1, Landroid/media/AudioDeviceInfo;

    check-cast p0, LmN;

    if-nez p1, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LJj;

    invoke-direct {v0, p1}, LJj;-><init>(Landroid/media/AudioDeviceInfo;)V

    :goto_0
    iput-object v0, p0, LmN;->c0:LJj;

    iget-object v0, p0, LmN;->y:LIj;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, LIj;->b(Landroid/media/AudioDeviceInfo;)V

    :cond_1
    iget-object p1, p0, LmN;->w:Landroid/media/AudioTrack;

    if-eqz p1, :cond_2

    iget-object p0, p0, LmN;->c0:LJj;

    invoke-static {p1, p0}, LbN;->a(Landroid/media/AudioTrack;LJj;)V

    :cond_2
    return-void
.end method
