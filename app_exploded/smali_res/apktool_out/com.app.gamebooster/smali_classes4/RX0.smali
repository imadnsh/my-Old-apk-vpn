.class public abstract LRX0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(LHX0;Lup1;)V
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

    iget-object p0, p0, LHX0;->b:Landroid/media/MediaFormat;

    const-string v0, "log-session-id"

    invoke-static {p1}, LRE;->s(Landroid/media/metrics/LogSessionId;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-void
.end method
