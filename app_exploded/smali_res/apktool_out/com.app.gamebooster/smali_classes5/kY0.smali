.class public final LkY0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO7;


# instance fields
.field public A:Z

.field public final a:Landroid/content/Context;

.field public final b:LsP;

.field public final c:Landroid/media/metrics/PlaybackSession;

.field public final d:J

.field public final e:Landroidx/media3/common/Timeline$Window;

.field public final f:Landroidx/media3/common/Timeline$Period;

.field public final g:Ljava/util/HashMap;

.field public final h:Ljava/util/HashMap;

.field public i:Ljava/lang/String;

.field public j:Landroid/media/metrics/PlaybackMetrics$Builder;

.field public k:I

.field public l:I

.field public m:I

.field public n:Landroidx/media3/common/PlaybackException;

.field public o:LH9;

.field public p:LH9;

.field public q:LH9;

.field public r:Landroidx/media3/common/Format;

.field public s:Landroidx/media3/common/Format;

.field public t:Landroidx/media3/common/Format;

.field public u:Z

.field public v:I

.field public w:Z

.field public x:I

.field public y:I

.field public z:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/media/metrics/PlaybackSession;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, LkY0;->a:Landroid/content/Context;

    iput-object p2, p0, LkY0;->c:Landroid/media/metrics/PlaybackSession;

    new-instance p1, Landroidx/media3/common/Timeline$Window;

    invoke-direct {p1}, Landroidx/media3/common/Timeline$Window;-><init>()V

    iput-object p1, p0, LkY0;->e:Landroidx/media3/common/Timeline$Window;

    new-instance p1, Landroidx/media3/common/Timeline$Period;

    invoke-direct {p1}, Landroidx/media3/common/Timeline$Period;-><init>()V

    iput-object p1, p0, LkY0;->f:Landroidx/media3/common/Timeline$Period;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LkY0;->h:Ljava/util/HashMap;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LkY0;->g:Ljava/util/HashMap;

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide p1

    iput-wide p1, p0, LkY0;->d:J

    const/4 p1, 0x0

    iput p1, p0, LkY0;->l:I

    iput p1, p0, LkY0;->m:I

    new-instance p1, LsP;

    invoke-direct {p1}, LsP;-><init>()V

    iput-object p1, p0, LkY0;->b:LsP;

    iput-object p0, p1, LsP;->d:LkY0;

    return-void
.end method


# virtual methods
.method public final a(LH9;)Z
    .locals 2

    if-eqz p1, :cond_0

    iget-object p1, p1, LH9;->d:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, LkY0;->b:LsP;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, LsP;->f:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final b()V
    .locals 7

    iget-object v0, p0, LkY0;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    iget-boolean v2, p0, LkY0;->A:Z

    if-eqz v2, :cond_3

    iget v2, p0, LkY0;->z:I

    invoke-static {v0, v2}, LiY0;->v(Landroid/media/metrics/PlaybackMetrics$Builder;I)V

    iget-object v0, p0, LkY0;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    iget v2, p0, LkY0;->x:I

    invoke-static {v0, v2}, LiY0;->y(Landroid/media/metrics/PlaybackMetrics$Builder;I)V

    iget-object v0, p0, LkY0;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    iget v2, p0, LkY0;->y:I

    invoke-static {v0, v2}, LiY0;->B(Landroid/media/metrics/PlaybackMetrics$Builder;I)V

    iget-object v0, p0, LkY0;->g:Ljava/util/HashMap;

    iget-object v2, p0, LkY0;->i:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    iget-object v2, p0, LkY0;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    const-wide/16 v3, 0x0

    if-nez v0, :cond_0

    move-wide v5, v3

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    :goto_0
    invoke-static {v2, v5, v6}, LjY0;->p(Landroid/media/metrics/PlaybackMetrics$Builder;J)V

    iget-object v0, p0, LkY0;->h:Ljava/util/HashMap;

    iget-object v2, p0, LkY0;->i:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    iget-object v2, p0, LkY0;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    if-nez v0, :cond_1

    move-wide v5, v3

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    :goto_1
    invoke-static {v2, v5, v6}, LjY0;->A(Landroid/media/metrics/PlaybackMetrics$Builder;J)V

    iget-object v2, p0, LkY0;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    cmp-long v0, v5, v3

    if-lez v0, :cond_2

    const/4 v0, 0x1

    goto :goto_2

    :cond_2
    move v0, v1

    :goto_2
    invoke-static {v2, v0}, LjY0;->o(Landroid/media/metrics/PlaybackMetrics$Builder;I)V

    iget-object v0, p0, LkY0;->c:Landroid/media/metrics/PlaybackSession;

    iget-object v2, p0, LkY0;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    invoke-static {v2}, LjY0;->h(Landroid/media/metrics/PlaybackMetrics$Builder;)Landroid/media/metrics/PlaybackMetrics;

    move-result-object v2

    invoke-static {v0, v2}, LjY0;->q(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/PlaybackMetrics;)V

    :cond_3
    const/4 v0, 0x0

    iput-object v0, p0, LkY0;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    iput-object v0, p0, LkY0;->i:Ljava/lang/String;

    iput v1, p0, LkY0;->z:I

    iput v1, p0, LkY0;->x:I

    iput v1, p0, LkY0;->y:I

    iput-object v0, p0, LkY0;->r:Landroidx/media3/common/Format;

    iput-object v0, p0, LkY0;->s:Landroidx/media3/common/Format;

    iput-object v0, p0, LkY0;->t:Landroidx/media3/common/Format;

    iput-boolean v1, p0, LkY0;->A:Z

    return-void
.end method

.method public final c(Landroidx/media3/common/Timeline;LrY0;)V
    .locals 7

    iget-object v0, p0, LkY0;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    iget-object p2, p2, LrY0;->a:Ljava/lang/Object;

    invoke-virtual {p1, p2}, Landroidx/media3/common/Timeline;->getIndexOfPeriod(Ljava/lang/Object;)I

    move-result p2

    const/4 v1, -0x1

    if-ne p2, v1, :cond_1

    :goto_0
    return-void

    :cond_1
    iget-object v1, p0, LkY0;->f:Landroidx/media3/common/Timeline$Period;

    invoke-virtual {p1, p2, v1}, Landroidx/media3/common/Timeline;->getPeriod(ILandroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    iget p2, v1, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    iget-object v1, p0, LkY0;->e:Landroidx/media3/common/Timeline$Window;

    invoke-virtual {p1, p2, v1}, Landroidx/media3/common/Timeline;->getWindow(ILandroidx/media3/common/Timeline$Window;)Landroidx/media3/common/Timeline$Window;

    iget-object p1, v1, Landroidx/media3/common/Timeline$Window;->mediaItem:Landroidx/media3/common/MediaItem;

    iget-object p1, p1, Landroidx/media3/common/MediaItem;->localConfiguration:Landroidx/media3/common/MediaItem$LocalConfiguration;

    const/4 p2, 0x2

    const/4 v2, 0x1

    if-nez p1, :cond_2

    const/4 p1, 0x0

    goto :goto_1

    :cond_2
    iget-object v3, p1, Landroidx/media3/common/MediaItem$LocalConfiguration;->uri:Landroid/net/Uri;

    iget-object p1, p1, Landroidx/media3/common/MediaItem$LocalConfiguration;->mimeType:Ljava/lang/String;

    invoke-static {v3, p1}, Landroidx/media3/common/util/Util;->inferContentTypeForUriAndMimeType(Landroid/net/Uri;Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_5

    if-eq p1, v2, :cond_4

    if-eq p1, p2, :cond_3

    move p1, v2

    goto :goto_1

    :cond_3
    const/4 p1, 0x4

    goto :goto_1

    :cond_4
    const/4 p1, 0x5

    goto :goto_1

    :cond_5
    const/4 p1, 0x3

    :goto_1
    invoke-static {v0, p1}, LjY0;->z(Landroid/media/metrics/PlaybackMetrics$Builder;I)V

    iget-wide v3, v1, Landroidx/media3/common/Timeline$Window;->durationUs:J

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p1, v3, v5

    if-eqz p1, :cond_6

    iget-boolean p1, v1, Landroidx/media3/common/Timeline$Window;->isPlaceholder:Z

    if-nez p1, :cond_6

    iget-boolean p1, v1, Landroidx/media3/common/Timeline$Window;->isDynamic:Z

    if-nez p1, :cond_6

    invoke-virtual {v1}, Landroidx/media3/common/Timeline$Window;->isLive()Z

    move-result p1

    if-nez p1, :cond_6

    invoke-virtual {v1}, Landroidx/media3/common/Timeline$Window;->getDurationMs()J

    move-result-wide v3

    invoke-static {v0, v3, v4}, LjY0;->D(Landroid/media/metrics/PlaybackMetrics$Builder;J)V

    :cond_6
    invoke-virtual {v1}, Landroidx/media3/common/Timeline$Window;->isLive()Z

    move-result p1

    if-eqz p1, :cond_7

    goto :goto_2

    :cond_7
    move p2, v2

    :goto_2
    invoke-static {v0, p2}, LjY0;->C(Landroid/media/metrics/PlaybackMetrics$Builder;I)V

    iput-boolean v2, p0, LkY0;->A:Z

    return-void
.end method

.method public final d(LN7;Ljava/lang/String;)V
    .locals 0

    iget-object p1, p1, LN7;->d:LrY0;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LrY0;->b()Z

    move-result p1

    if-nez p1, :cond_2

    :cond_0
    iget-object p1, p0, LkY0;->i:Ljava/lang/String;

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, LkY0;->b()V

    :cond_2
    :goto_0
    iget-object p1, p0, LkY0;->g:Ljava/util/HashMap;

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, LkY0;->h:Ljava/util/HashMap;

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final e(IJLandroidx/media3/common/Format;I)V
    .locals 2

    invoke-static {p1}, LiY0;->k(I)Landroid/media/metrics/TrackChangeEvent$Builder;

    move-result-object p1

    iget-wide v0, p0, LkY0;->d:J

    sub-long/2addr p2, v0

    invoke-static {p1, p2, p3}, LjY0;->m(Landroid/media/metrics/TrackChangeEvent$Builder;J)Landroid/media/metrics/TrackChangeEvent$Builder;

    move-result-object p1

    const/4 p2, 0x1

    if-eqz p4, :cond_d

    invoke-static {p1}, LiY0;->q(Landroid/media/metrics/TrackChangeEvent$Builder;)V

    const/4 p3, 0x2

    if-eq p5, p2, :cond_1

    const/4 v0, 0x3

    if-eq p5, p3, :cond_2

    if-eq p5, v0, :cond_0

    move v0, p2

    goto :goto_0

    :cond_0
    const/4 v0, 0x4

    goto :goto_0

    :cond_1
    move v0, p3

    :cond_2
    :goto_0
    invoke-static {p1, v0}, LiY0;->r(Landroid/media/metrics/TrackChangeEvent$Builder;I)V

    iget-object p5, p4, Landroidx/media3/common/Format;->containerMimeType:Ljava/lang/String;

    if-eqz p5, :cond_3

    invoke-static {p1, p5}, LiY0;->s(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)V

    :cond_3
    iget-object p5, p4, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    if-eqz p5, :cond_4

    invoke-static {p1, p5}, LiY0;->x(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)V

    :cond_4
    iget-object p5, p4, Landroidx/media3/common/Format;->codecs:Ljava/lang/String;

    if-eqz p5, :cond_5

    invoke-static {p1, p5}, LiY0;->A(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)V

    :cond_5
    iget p5, p4, Landroidx/media3/common/Format;->bitrate:I

    const/4 v0, -0x1

    if-eq p5, v0, :cond_6

    invoke-static {p1, p5}, LiY0;->w(Landroid/media/metrics/TrackChangeEvent$Builder;I)V

    :cond_6
    iget p5, p4, Landroidx/media3/common/Format;->width:I

    if-eq p5, v0, :cond_7

    invoke-static {p1, p5}, LiY0;->z(Landroid/media/metrics/TrackChangeEvent$Builder;I)V

    :cond_7
    iget p5, p4, Landroidx/media3/common/Format;->height:I

    if-eq p5, v0, :cond_8

    invoke-static {p1, p5}, LiY0;->C(Landroid/media/metrics/TrackChangeEvent$Builder;I)V

    :cond_8
    iget p5, p4, Landroidx/media3/common/Format;->channelCount:I

    if-eq p5, v0, :cond_9

    invoke-static {p1, p5}, LiY0;->D(Landroid/media/metrics/TrackChangeEvent$Builder;I)V

    :cond_9
    iget p5, p4, Landroidx/media3/common/Format;->sampleRate:I

    if-eq p5, v0, :cond_a

    invoke-static {p1, p5}, LjY0;->s(Landroid/media/metrics/TrackChangeEvent$Builder;I)V

    :cond_a
    iget-object p5, p4, Landroidx/media3/common/Format;->language:Ljava/lang/String;

    if-eqz p5, :cond_c

    const-string v0, "-"

    invoke-static {p5, v0}, Landroidx/media3/common/util/Util;->split(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p5

    const/4 v0, 0x0

    aget-object v0, p5, v0

    array-length v1, p5

    if-lt v1, p3, :cond_b

    aget-object p3, p5, p2

    goto :goto_1

    :cond_b
    const/4 p3, 0x0

    :goto_1
    invoke-static {v0, p3}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object p3

    iget-object p5, p3, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast p5, Ljava/lang/String;

    invoke-static {p1, p5}, LjY0;->t(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)V

    iget-object p3, p3, Landroid/util/Pair;->second:Ljava/lang/Object;

    if-eqz p3, :cond_c

    check-cast p3, Ljava/lang/String;

    invoke-static {p1, p3}, LjY0;->B(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)V

    :cond_c
    iget p3, p4, Landroidx/media3/common/Format;->frameRate:F

    const/high16 p4, -0x40800000    # -1.0f

    cmpl-float p4, p3, p4

    if-eqz p4, :cond_e

    invoke-static {p1, p3}, LRE;->w(Landroid/media/metrics/TrackChangeEvent$Builder;F)V

    goto :goto_2

    :cond_d
    invoke-static {p1}, LRE;->v(Landroid/media/metrics/TrackChangeEvent$Builder;)V

    :cond_e
    :goto_2
    iput-boolean p2, p0, LkY0;->A:Z

    iget-object p2, p0, LkY0;->c:Landroid/media/metrics/PlaybackSession;

    invoke-static {p1}, LiY0;->l(Landroid/media/metrics/TrackChangeEvent$Builder;)Landroid/media/metrics/TrackChangeEvent;

    move-result-object p1

    invoke-static {p2, p1}, LiY0;->p(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/TrackChangeEvent;)V

    return-void
.end method
