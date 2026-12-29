.class public abstract LcN;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Landroid/media/AudioTrack;Lup1;)V
    .locals 1

    iget-object p1, p1, Lup1;->b:Ltp1;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ltp1;

    iget-object p1, p1, Ltp1;->a:Landroid/media/metrics/LogSessionId;

    invoke-static {}, LRE;->o()Landroid/media/metrics/LogSessionId;

    invoke-static {p1}, LRE;->B(Landroid/media/metrics/LogSessionId;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p0, p1}, LRE;->t(Landroid/media/AudioTrack;Landroid/media/metrics/LogSessionId;)V

    :cond_0
    return-void
.end method
