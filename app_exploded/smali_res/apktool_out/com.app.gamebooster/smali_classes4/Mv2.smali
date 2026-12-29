.class public abstract LMv2;
.super LoC;
.source "SourceFile"


# instance fields
.field public final k:LtY0;


# direct methods
.method public constructor <init>(LtY0;)V
    .locals 0

    invoke-direct {p0}, LoC;-><init>()V

    iput-object p1, p0, LMv2;->k:LtY0;

    return-void
.end method


# virtual methods
.method public A(LrY0;)LrY0;
    .locals 0

    return-object p1
.end method

.method public abstract B(Landroidx/media3/common/Timeline;)V
.end method

.method public final C()V
    .locals 2

    const/4 v0, 0x0

    iget-object v1, p0, LMv2;->k:LtY0;

    invoke-virtual {p0, v0, v1}, LoC;->z(Ljava/lang/Object;LtY0;)V

    return-void
.end method

.method public D()V
    .locals 0

    invoke-virtual {p0}, LMv2;->C()V

    return-void
.end method

.method public final a()Landroidx/media3/common/MediaItem;
    .locals 1

    iget-object v0, p0, LMv2;->k:LtY0;

    invoke-interface {v0}, LtY0;->a()Landroidx/media3/common/MediaItem;

    move-result-object v0

    return-object v0
.end method

.method public b(Landroidx/media3/common/MediaItem;)V
    .locals 1

    iget-object v0, p0, LMv2;->k:LtY0;

    invoke-interface {v0, p1}, LtY0;->b(Landroidx/media3/common/MediaItem;)V

    return-void
.end method

.method public final e()Z
    .locals 1

    iget-object v0, p0, LMv2;->k:LtY0;

    invoke-interface {v0}, LtY0;->e()Z

    move-result v0

    return v0
.end method

.method public final f()Landroidx/media3/common/Timeline;
    .locals 1

    iget-object v0, p0, LMv2;->k:LtY0;

    invoke-interface {v0}, LtY0;->f()Landroidx/media3/common/Timeline;

    move-result-object v0

    return-object v0
.end method

.method public final p(Lud2;)V
    .locals 0

    iput-object p1, p0, LoC;->j:Lud2;

    invoke-static {}, Landroidx/media3/common/util/Util;->createHandlerForCurrentLooper()Landroid/os/Handler;

    move-result-object p1

    iput-object p1, p0, LoC;->i:Landroid/os/Handler;

    invoke-virtual {p0}, LMv2;->D()V

    return-void
.end method

.method public final v(Ljava/lang/Object;LrY0;)LrY0;
    .locals 0

    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p2}, LMv2;->A(LrY0;)LrY0;

    move-result-object p1

    return-object p1
.end method

.method public final w(JLjava/lang/Object;)J
    .locals 0

    check-cast p3, Ljava/lang/Void;

    return-wide p1
.end method

.method public final x(ILjava/lang/Object;)I
    .locals 0

    check-cast p2, Ljava/lang/Void;

    return p1
.end method

.method public final y(Ljava/lang/Object;LAm;Landroidx/media3/common/Timeline;)V
    .locals 0

    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p3}, LMv2;->B(Landroidx/media3/common/Timeline;)V

    return-void
.end method
