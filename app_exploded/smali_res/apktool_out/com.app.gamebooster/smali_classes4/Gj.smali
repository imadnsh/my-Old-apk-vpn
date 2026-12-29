.class public final LGj;
.super Landroid/media/AudioDeviceCallback;
.source "SourceFile"


# instance fields
.field public final synthetic a:LIj;


# direct methods
.method public constructor <init>(LIj;)V
    .locals 0

    iput-object p1, p0, LGj;->a:LIj;

    invoke-direct {p0}, Landroid/media/AudioDeviceCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAudioDevicesAdded([Landroid/media/AudioDeviceInfo;)V
    .locals 3

    iget-object p1, p0, LGj;->a:LIj;

    iget-object v0, p1, LIj;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    iget-object v1, p1, LIj;->j:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/AudioAttributes;

    iget-object v2, p1, LIj;->i:Ljava/lang/Object;

    check-cast v2, LJj;

    invoke-static {v0, v1, v2}, LEj;->c(Landroid/content/Context;Landroidx/media3/common/AudioAttributes;LJj;)LEj;

    move-result-object v0

    invoke-virtual {p1, v0}, LIj;->a(LEj;)V

    return-void
.end method

.method public final onAudioDevicesRemoved([Landroid/media/AudioDeviceInfo;)V
    .locals 3

    iget-object v0, p0, LGj;->a:LIj;

    iget-object v1, v0, LIj;->i:Ljava/lang/Object;

    check-cast v1, LJj;

    invoke-static {p1, v1}, Landroidx/media3/common/util/Util;->contains([Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    iput-object p1, v0, LIj;->i:Ljava/lang/Object;

    :cond_0
    iget-object p1, v0, LIj;->b:Ljava/lang/Object;

    check-cast p1, Landroid/content/Context;

    iget-object v1, v0, LIj;->j:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/AudioAttributes;

    iget-object v2, v0, LIj;->i:Ljava/lang/Object;

    check-cast v2, LJj;

    invoke-static {p1, v1, v2}, LEj;->c(Landroid/content/Context;Landroidx/media3/common/AudioAttributes;LJj;)LEj;

    move-result-object p1

    invoke-virtual {v0, p1}, LIj;->a(LEj;)V

    return-void
.end method
