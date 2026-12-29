.class public final LBZ1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LGX0;


# instance fields
.field public final a:Landroidx/media3/common/util/Clock;

.field public b:Z

.field public c:J

.field public d:J

.field public e:Landroidx/media3/common/PlaybackParameters;


# direct methods
.method public constructor <init>(Landroidx/media3/common/util/Clock;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBZ1;->a:Landroidx/media3/common/util/Clock;

    sget-object p1, Landroidx/media3/common/PlaybackParameters;->DEFAULT:Landroidx/media3/common/PlaybackParameters;

    iput-object p1, p0, LBZ1;->e:Landroidx/media3/common/PlaybackParameters;

    return-void
.end method


# virtual methods
.method public final a(J)V
    .locals 0

    iput-wide p1, p0, LBZ1;->c:J

    iget-boolean p1, p0, LBZ1;->b:Z

    if-eqz p1, :cond_0

    iget-object p1, p0, LBZ1;->a:Landroidx/media3/common/util/Clock;

    invoke-interface {p1}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide p1

    iput-wide p1, p0, LBZ1;->d:J

    :cond_0
    return-void
.end method

.method public final g()J
    .locals 7

    iget-wide v0, p0, LBZ1;->c:J

    iget-boolean v2, p0, LBZ1;->b:Z

    if-eqz v2, :cond_1

    iget-object v2, p0, LBZ1;->a:Landroidx/media3/common/util/Clock;

    invoke-interface {v2}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v2

    iget-wide v4, p0, LBZ1;->d:J

    sub-long/2addr v2, v4

    iget-object v4, p0, LBZ1;->e:Landroidx/media3/common/PlaybackParameters;

    iget v5, v4, Landroidx/media3/common/PlaybackParameters;->speed:F

    const/high16 v6, 0x3f800000    # 1.0f

    cmpl-float v5, v5, v6

    if-nez v5, :cond_0

    invoke-static {v2, v3}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v2

    :goto_0
    add-long/2addr v2, v0

    return-wide v2

    :cond_0
    invoke-virtual {v4, v2, v3}, Landroidx/media3/common/PlaybackParameters;->getMediaTimeUsForPlayoutTimeMs(J)J

    move-result-wide v2

    goto :goto_0

    :cond_1
    return-wide v0
.end method

.method public final getPlaybackParameters()Landroidx/media3/common/PlaybackParameters;
    .locals 1

    iget-object v0, p0, LBZ1;->e:Landroidx/media3/common/PlaybackParameters;

    return-object v0
.end method

.method public final setPlaybackParameters(Landroidx/media3/common/PlaybackParameters;)V
    .locals 2

    iget-boolean v0, p0, LBZ1;->b:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LBZ1;->g()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, LBZ1;->a(J)V

    :cond_0
    iput-object p1, p0, LBZ1;->e:Landroidx/media3/common/PlaybackParameters;

    return-void
.end method
