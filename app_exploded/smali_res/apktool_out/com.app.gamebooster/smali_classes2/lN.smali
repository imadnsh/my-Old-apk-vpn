.class public final LlN;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/os/Handler;

.field public final b:LkN;

.field public final synthetic c:LmN;


# direct methods
.method public constructor <init>(LmN;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LlN;->c:LmN;

    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, LlN;->a:Landroid/os/Handler;

    new-instance p1, LkN;

    invoke-direct {p1, p0}, LkN;-><init>(LlN;)V

    iput-object p1, p0, LlN;->b:LkN;

    return-void
.end method


# virtual methods
.method public a(Landroid/media/AudioTrack;)V
    .locals 3

    iget-object v0, p0, LlN;->a:Landroid/os/Handler;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, LuC;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, LuC;-><init>(Ljava/lang/Object;I)V

    iget-object v0, p0, LlN;->b:LkN;

    invoke-static {p1, v1, v0}, LxD;->p(Landroid/media/AudioTrack;LuC;LkN;)V

    return-void
.end method

.method public b(Landroid/media/AudioTrack;)V
    .locals 1

    iget-object v0, p0, LlN;->b:LkN;

    invoke-static {p1, v0}, LxD;->q(Landroid/media/AudioTrack;LkN;)V

    iget-object p1, p0, LlN;->a:Landroid/os/Handler;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    return-void
.end method
