.class public final LWM;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ7;


# instance fields
.field public final a:Landroidx/media3/common/util/Clock;

.field public final b:Landroidx/media3/common/Timeline$Period;

.field public final c:Landroidx/media3/common/Timeline$Window;

.field public final d:LVM;

.field public final e:Landroid/util/SparseArray;

.field public f:Landroidx/media3/common/util/ListenerSet;

.field public g:Landroidx/media3/common/Player;

.field public h:Landroidx/media3/common/util/HandlerWrapper;

.field public i:Z


# direct methods
.method public constructor <init>(Landroidx/media3/common/util/Clock;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/util/Clock;

    iput-object v0, p0, LWM;->a:Landroidx/media3/common/util/Clock;

    new-instance v0, Landroidx/media3/common/util/ListenerSet;

    invoke-static {}, Landroidx/media3/common/util/Util;->getCurrentOrMainLooper()Landroid/os/Looper;

    move-result-object v1

    new-instance v2, LRM;

    const/16 v3, 0x15

    invoke-direct {v2, v3}, LRM;-><init>(I)V

    invoke-direct {v0, v1, p1, v2}, Landroidx/media3/common/util/ListenerSet;-><init>(Landroid/os/Looper;Landroidx/media3/common/util/Clock;Landroidx/media3/common/util/ListenerSet$IterationFinishedEvent;)V

    iput-object v0, p0, LWM;->f:Landroidx/media3/common/util/ListenerSet;

    new-instance p1, Landroidx/media3/common/Timeline$Period;

    invoke-direct {p1}, Landroidx/media3/common/Timeline$Period;-><init>()V

    iput-object p1, p0, LWM;->b:Landroidx/media3/common/Timeline$Period;

    new-instance v0, Landroidx/media3/common/Timeline$Window;

    invoke-direct {v0}, Landroidx/media3/common/Timeline$Window;-><init>()V

    iput-object v0, p0, LWM;->c:Landroidx/media3/common/Timeline$Window;

    new-instance v0, LVM;

    invoke-direct {v0, p1}, LVM;-><init>(Landroidx/media3/common/Timeline$Period;)V

    iput-object v0, p0, LWM;->d:LVM;

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, LWM;->e:Landroid/util/SparseArray;

    return-void
.end method


# virtual methods
.method public final C(ILrY0;LYP0;LhY0;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LWM;->g(ILrY0;)LN7;

    move-result-object p1

    new-instance p2, LSM;

    const/16 p3, 0x12

    invoke-direct {p2, p3}, LSM;-><init>(I)V

    const/16 p3, 0x3e9

    invoke-virtual {p0, p1, p3, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final H(ILrY0;)V
    .locals 1

    invoke-virtual {p0, p1, p2}, LWM;->g(ILrY0;)LN7;

    move-result-object p1

    new-instance p2, LSM;

    const/16 v0, 0x14

    invoke-direct {p2, v0}, LSM;-><init>(I)V

    const/16 v0, 0x403

    invoke-virtual {p0, p1, v0, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final a()LN7;
    .locals 1

    iget-object v0, p0, LWM;->d:LVM;

    iget-object v0, v0, LVM;->d:LrY0;

    invoke-virtual {p0, v0}, LWM;->c(LrY0;)LN7;

    move-result-object v0

    return-object v0
.end method

.method public final b(ILrY0;Ljava/lang/Exception;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LWM;->g(ILrY0;)LN7;

    move-result-object p1

    new-instance p2, LSM;

    const/16 p3, 0x11

    invoke-direct {p2, p3}, LSM;-><init>(I)V

    const/16 p3, 0x400

    invoke-virtual {p0, p1, p3, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final c(LrY0;)LN7;
    .locals 3

    iget-object v0, p0, LWM;->g:Landroidx/media3/common/Player;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x0

    if-nez p1, :cond_0

    move-object v1, v0

    goto :goto_0

    :cond_0
    iget-object v1, p0, LWM;->d:LVM;

    iget-object v1, v1, LVM;->c:LlG1;

    invoke-virtual {v1, p1}, LlG1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/common/Timeline;

    :goto_0
    if-eqz p1, :cond_2

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    iget-object v0, p1, LrY0;->a:Ljava/lang/Object;

    iget-object v2, p0, LWM;->b:Landroidx/media3/common/Timeline$Period;

    invoke-virtual {v1, v0, v2}, Landroidx/media3/common/Timeline;->getPeriodByUid(Ljava/lang/Object;Landroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    move-result-object v0

    iget v0, v0, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    invoke-virtual {p0, v1, v0, p1}, LWM;->f(Landroidx/media3/common/Timeline;ILrY0;)LN7;

    move-result-object p1

    return-object p1

    :cond_2
    :goto_1
    iget-object p1, p0, LWM;->g:Landroidx/media3/common/Player;

    invoke-interface {p1}, Landroidx/media3/common/Player;->getCurrentMediaItemIndex()I

    move-result p1

    iget-object v1, p0, LWM;->g:Landroidx/media3/common/Player;

    invoke-interface {v1}, Landroidx/media3/common/Player;->getCurrentTimeline()Landroidx/media3/common/Timeline;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/media3/common/Timeline;->getWindowCount()I

    move-result v2

    if-ge p1, v2, :cond_3

    goto :goto_2

    :cond_3
    sget-object v1, Landroidx/media3/common/Timeline;->EMPTY:Landroidx/media3/common/Timeline;

    :goto_2
    invoke-virtual {p0, v1, p1, v0}, LWM;->f(Landroidx/media3/common/Timeline;ILrY0;)LN7;

    move-result-object p1

    return-object p1
.end method

.method public final d(ILrY0;LhY0;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LWM;->g(ILrY0;)LN7;

    move-result-object p1

    new-instance p2, LSM;

    const/16 p3, 0x13

    invoke-direct {p2, p3}, LSM;-><init>(I)V

    const/16 p3, 0x3ed

    invoke-virtual {p0, p1, p3, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final e(ILrY0;I)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LWM;->g(ILrY0;)LN7;

    move-result-object p1

    new-instance p2, LSM;

    const/16 p3, 0x10

    invoke-direct {p2, p3}, LSM;-><init>(I)V

    const/16 p3, 0x3fe

    invoke-virtual {p0, p1, p3, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final f(Landroidx/media3/common/Timeline;ILrY0;)LN7;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v4, p1

    move/from16 v5, p2

    invoke-virtual {v4}, Landroidx/media3/common/Timeline;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    move-object v6, v1

    goto :goto_0

    :cond_0
    move-object/from16 v6, p3

    :goto_0
    iget-object v1, v0, LWM;->a:Landroidx/media3/common/util/Clock;

    invoke-interface {v1}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v2

    iget-object v1, v0, LWM;->g:Landroidx/media3/common/Player;

    invoke-interface {v1}, Landroidx/media3/common/Player;->getCurrentTimeline()Landroidx/media3/common/Timeline;

    move-result-object v1

    invoke-virtual {v4, v1}, Landroidx/media3/common/Timeline;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, v0, LWM;->g:Landroidx/media3/common/Player;

    invoke-interface {v1}, Landroidx/media3/common/Player;->getCurrentMediaItemIndex()I

    move-result v1

    if-ne v5, v1, :cond_1

    const/4 v1, 0x1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    const-wide/16 v7, 0x0

    if-eqz v6, :cond_2

    invoke-virtual {v6}, LrY0;->b()Z

    move-result v9

    if-eqz v9, :cond_2

    if-eqz v1, :cond_5

    iget-object v1, v0, LWM;->g:Landroidx/media3/common/Player;

    invoke-interface {v1}, Landroidx/media3/common/Player;->getCurrentAdGroupIndex()I

    move-result v1

    iget v9, v6, LrY0;->b:I

    if-ne v1, v9, :cond_5

    iget-object v1, v0, LWM;->g:Landroidx/media3/common/Player;

    invoke-interface {v1}, Landroidx/media3/common/Player;->getCurrentAdIndexInAdGroup()I

    move-result v1

    iget v9, v6, LrY0;->c:I

    if-ne v1, v9, :cond_5

    iget-object v1, v0, LWM;->g:Landroidx/media3/common/Player;

    invoke-interface {v1}, Landroidx/media3/common/Player;->getCurrentPosition()J

    move-result-wide v7

    goto :goto_2

    :cond_2
    if-eqz v1, :cond_3

    iget-object v1, v0, LWM;->g:Landroidx/media3/common/Player;

    invoke-interface {v1}, Landroidx/media3/common/Player;->getContentPosition()J

    move-result-wide v7

    goto :goto_2

    :cond_3
    invoke-virtual {v4}, Landroidx/media3/common/Timeline;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_2

    :cond_4
    iget-object v1, v0, LWM;->c:Landroidx/media3/common/Timeline$Window;

    invoke-virtual {v4, v5, v1}, Landroidx/media3/common/Timeline;->getWindow(ILandroidx/media3/common/Timeline$Window;)Landroidx/media3/common/Timeline$Window;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/media3/common/Timeline$Window;->getDefaultPositionMs()J

    move-result-wide v7

    :cond_5
    :goto_2
    iget-object v1, v0, LWM;->d:LVM;

    iget-object v11, v1, LVM;->d:LrY0;

    new-instance v1, LN7;

    iget-object v9, v0, LWM;->g:Landroidx/media3/common/Player;

    invoke-interface {v9}, Landroidx/media3/common/Player;->getCurrentTimeline()Landroidx/media3/common/Timeline;

    move-result-object v9

    iget-object v10, v0, LWM;->g:Landroidx/media3/common/Player;

    invoke-interface {v10}, Landroidx/media3/common/Player;->getCurrentMediaItemIndex()I

    move-result v10

    iget-object v12, v0, LWM;->g:Landroidx/media3/common/Player;

    invoke-interface {v12}, Landroidx/media3/common/Player;->getCurrentPosition()J

    move-result-wide v12

    iget-object v14, v0, LWM;->g:Landroidx/media3/common/Player;

    invoke-interface {v14}, Landroidx/media3/common/Player;->getTotalBufferedDuration()J

    move-result-wide v14

    invoke-direct/range {v1 .. v15}, LN7;-><init>(JLandroidx/media3/common/Timeline;ILrY0;JLandroidx/media3/common/Timeline;ILrY0;JJ)V

    return-object v1
.end method

.method public final g(ILrY0;)LN7;
    .locals 1

    iget-object v0, p0, LWM;->g:Landroidx/media3/common/Player;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p2, :cond_1

    iget-object v0, p0, LWM;->d:LVM;

    iget-object v0, v0, LVM;->c:LlG1;

    invoke-virtual {v0, p2}, LlG1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/Timeline;

    if-eqz v0, :cond_0

    invoke-virtual {p0, p2}, LWM;->c(LrY0;)LN7;

    move-result-object p1

    return-object p1

    :cond_0
    sget-object v0, Landroidx/media3/common/Timeline;->EMPTY:Landroidx/media3/common/Timeline;

    invoke-virtual {p0, v0, p1, p2}, LWM;->f(Landroidx/media3/common/Timeline;ILrY0;)LN7;

    move-result-object p1

    return-object p1

    :cond_1
    iget-object p2, p0, LWM;->g:Landroidx/media3/common/Player;

    invoke-interface {p2}, Landroidx/media3/common/Player;->getCurrentTimeline()Landroidx/media3/common/Timeline;

    move-result-object p2

    invoke-virtual {p2}, Landroidx/media3/common/Timeline;->getWindowCount()I

    move-result v0

    if-ge p1, v0, :cond_2

    goto :goto_0

    :cond_2
    sget-object p2, Landroidx/media3/common/Timeline;->EMPTY:Landroidx/media3/common/Timeline;

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, p2, p1, v0}, LWM;->f(Landroidx/media3/common/Timeline;ILrY0;)LN7;

    move-result-object p1

    return-object p1
.end method

.method public final h()LN7;
    .locals 1

    iget-object v0, p0, LWM;->d:LVM;

    iget-object v0, v0, LVM;->f:LrY0;

    invoke-virtual {p0, v0}, LWM;->c(LrY0;)LN7;

    move-result-object v0

    return-object v0
.end method

.method public final i(ILrY0;LYP0;LhY0;Ljava/io/IOException;Z)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LWM;->g(ILrY0;)LN7;

    move-result-object p2

    new-instance p1, Lm;

    invoke-direct/range {p1 .. p6}, Lm;-><init>(LN7;LYP0;LhY0;Ljava/io/IOException;Z)V

    const/16 p3, 0x3eb

    invoke-virtual {p0, p2, p3, p1}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final j(ILrY0;)V
    .locals 1

    invoke-virtual {p0, p1, p2}, LWM;->g(ILrY0;)LN7;

    move-result-object p1

    new-instance p2, LSM;

    const/16 v0, 0x15

    invoke-direct {p2, v0}, LSM;-><init>(I)V

    const/16 v0, 0x401

    invoke-virtual {p0, p1, v0, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V
    .locals 1

    iget-object v0, p0, LWM;->e:Landroid/util/SparseArray;

    invoke-virtual {v0, p2, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    iget-object p1, p0, LWM;->f:Landroidx/media3/common/util/ListenerSet;

    invoke-virtual {p1, p2, p3}, Landroidx/media3/common/util/ListenerSet;->sendEvent(ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final l(ILrY0;)V
    .locals 1

    invoke-virtual {p0, p1, p2}, LWM;->g(ILrY0;)LN7;

    move-result-object p1

    new-instance p2, LSM;

    const/16 v0, 0x16

    invoke-direct {p2, v0}, LSM;-><init>(I)V

    const/16 v0, 0x3ff

    invoke-virtual {p0, p1, v0, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final m(Landroidx/media3/common/Player;Landroid/os/Looper;)V
    .locals 3

    iget-object v0, p0, LWM;->g:Landroidx/media3/common/Player;

    if-eqz v0, :cond_1

    iget-object v0, p0, LWM;->d:LVM;

    iget-object v0, v0, LVM;->b:Lns0;

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/Player;

    iput-object v0, p0, LWM;->g:Landroidx/media3/common/Player;

    iget-object v0, p0, LWM;->a:Landroidx/media3/common/util/Clock;

    const/4 v1, 0x0

    invoke-interface {v0, p2, v1}, Landroidx/media3/common/util/Clock;->createHandler(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroidx/media3/common/util/HandlerWrapper;

    move-result-object v0

    iput-object v0, p0, LWM;->h:Landroidx/media3/common/util/HandlerWrapper;

    iget-object v0, p0, LWM;->f:Landroidx/media3/common/util/ListenerSet;

    new-instance v1, Lzg;

    const/4 v2, 0x5

    invoke-direct {v1, v2, p0, p1}, Lzg;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, p2, v1}, Landroidx/media3/common/util/ListenerSet;->copy(Landroid/os/Looper;Landroidx/media3/common/util/ListenerSet$IterationFinishedEvent;)Landroidx/media3/common/util/ListenerSet;

    move-result-object p1

    iput-object p1, p0, LWM;->f:Landroidx/media3/common/util/ListenerSet;

    return-void
.end method

.method public final onAudioAttributesChanged(Landroidx/media3/common/AudioAttributes;)V
    .locals 2

    invoke-virtual {p0}, LWM;->h()LN7;

    move-result-object p1

    new-instance v0, LRM;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, LRM;-><init>(I)V

    const/16 v1, 0x14

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onAudioSessionIdChanged(I)V
    .locals 2

    invoke-virtual {p0}, LWM;->h()LN7;

    move-result-object p1

    new-instance v0, LRM;

    const/16 v1, 0x1d

    invoke-direct {v0, v1}, LRM;-><init>(I)V

    const/16 v1, 0x15

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onAvailableCommandsChanged(Landroidx/media3/common/Player$Commands;)V
    .locals 2

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance v0, LRM;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LRM;-><init>(I)V

    const/16 v1, 0xd

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onCues(Landroidx/media3/common/text/CueGroup;)V
    .locals 2

    .line 3
    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    .line 4
    new-instance v0, LRM;

    const/16 v1, 0x1b

    invoke-direct {v0, v1}, LRM;-><init>(I)V

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onCues(Ljava/util/List;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object v0

    .line 2
    new-instance v1, Lm;

    const/16 v2, 0xf

    invoke-direct {v1, v0, p1, v2}, Lm;-><init>(LN7;Ljava/lang/Object;I)V

    const/16 p1, 0x1b

    invoke-virtual {p0, v0, p1, v1}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onDeviceInfoChanged(Landroidx/media3/common/DeviceInfo;)V
    .locals 2

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance v0, LRM;

    const/16 v1, 0x19

    invoke-direct {v0, v1}, LRM;-><init>(I)V

    const/16 v1, 0x1d

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onDeviceVolumeChanged(IZ)V
    .locals 1

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance p2, LRM;

    const/16 v0, 0x13

    invoke-direct {p2, v0}, LRM;-><init>(I)V

    const/16 v0, 0x1e

    invoke-virtual {p0, p1, v0, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onEvents(Landroidx/media3/common/Player;Landroidx/media3/common/Player$Events;)V
    .locals 0

    return-void
.end method

.method public final onIsLoadingChanged(Z)V
    .locals 2

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance v0, LPs;

    const/16 v1, 0x1d

    invoke-direct {v0, v1}, LPs;-><init>(I)V

    const/4 v1, 0x3

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onIsPlayingChanged(Z)V
    .locals 2

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance v0, LRM;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, LRM;-><init>(I)V

    const/4 v1, 0x7

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onLoadingChanged(Z)V
    .locals 0

    return-void
.end method

.method public final onMaxSeekToPreviousPositionChanged(J)V
    .locals 1

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance p2, LSM;

    const/16 v0, 0x17

    invoke-direct {p2, v0}, LSM;-><init>(I)V

    const/16 v0, 0x12

    invoke-virtual {p0, p1, v0, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onMediaItemTransition(Landroidx/media3/common/MediaItem;I)V
    .locals 1

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance p2, LRM;

    const/4 v0, 0x3

    invoke-direct {p2, v0}, LRM;-><init>(I)V

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onMediaMetadataChanged(Landroidx/media3/common/MediaMetadata;)V
    .locals 2

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance v0, LSM;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LSM;-><init>(I)V

    const/16 v1, 0xe

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onMetadata(Landroidx/media3/common/Metadata;)V
    .locals 2

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance v0, LRM;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, LRM;-><init>(I)V

    const/16 v1, 0x1c

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onPlayWhenReadyChanged(ZI)V
    .locals 1

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance p2, LRM;

    const/16 v0, 0x14

    invoke-direct {p2, v0}, LRM;-><init>(I)V

    const/4 v0, 0x5

    invoke-virtual {p0, p1, v0, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onPlaybackParametersChanged(Landroidx/media3/common/PlaybackParameters;)V
    .locals 2

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance v0, LPs;

    const/16 v1, 0x1c

    invoke-direct {v0, v1}, LPs;-><init>(I)V

    const/16 v1, 0xc

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onPlaybackStateChanged(I)V
    .locals 2

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance v0, LRM;

    const/16 v1, 0x18

    invoke-direct {v0, v1}, LRM;-><init>(I)V

    const/4 v1, 0x4

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onPlaybackSuppressionReasonChanged(I)V
    .locals 2

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance v0, LRM;

    const/16 v1, 0xf

    invoke-direct {v0, v1}, LRM;-><init>(I)V

    const/4 v1, 0x6

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onPlayerError(Landroidx/media3/common/PlaybackException;)V
    .locals 3

    instance-of v0, p1, Landroidx/media3/exoplayer/ExoPlaybackException;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Landroidx/media3/exoplayer/ExoPlaybackException;

    iget-object v0, v0, Landroidx/media3/exoplayer/ExoPlaybackException;->f:LrY0;

    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, LWM;->c(LrY0;)LN7;

    move-result-object v0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object v0

    :goto_0
    new-instance v1, Lm;

    const/16 v2, 0x10

    invoke-direct {v1, v0, p1, v2}, Lm;-><init>(LN7;Ljava/lang/Object;I)V

    const/16 p1, 0xa

    invoke-virtual {p0, v0, p1, v1}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onPlayerErrorChanged(Landroidx/media3/common/PlaybackException;)V
    .locals 2

    instance-of v0, p1, Landroidx/media3/exoplayer/ExoPlaybackException;

    if-eqz v0, :cond_0

    check-cast p1, Landroidx/media3/exoplayer/ExoPlaybackException;

    iget-object p1, p1, Landroidx/media3/exoplayer/ExoPlaybackException;->f:LrY0;

    if-eqz p1, :cond_0

    invoke-virtual {p0, p1}, LWM;->c(LrY0;)LN7;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    :goto_0
    new-instance v0, LRM;

    const/16 v1, 0x12

    invoke-direct {v0, v1}, LRM;-><init>(I)V

    const/16 v1, 0xa

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onPlayerStateChanged(ZI)V
    .locals 1

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance p2, LRM;

    const/16 v0, 0x9

    invoke-direct {p2, v0}, LRM;-><init>(I)V

    const/4 v0, -0x1

    invoke-virtual {p0, p1, v0, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onPlaylistMetadataChanged(Landroidx/media3/common/MediaMetadata;)V
    .locals 2

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance v0, LSM;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LSM;-><init>(I)V

    const/16 v1, 0xf

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onPositionDiscontinuity(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onPositionDiscontinuity(Landroidx/media3/common/Player$PositionInfo;Landroidx/media3/common/Player$PositionInfo;I)V
    .locals 5

    const/4 v0, 0x1

    if-ne p3, v0, :cond_0

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LWM;->i:Z

    .line 3
    :cond_0
    iget-object v0, p0, LWM;->g:Landroidx/media3/common/Player;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/Player;

    .line 4
    iget-object v1, p0, LWM;->d:LVM;

    iget-object v2, v1, LVM;->b:Lns0;

    .line 5
    iget-object v3, v1, LVM;->e:LrY0;

    iget-object v4, v1, LVM;->a:Landroidx/media3/common/Timeline$Period;

    .line 6
    invoke-static {v0, v2, v3, v4}, LVM;->b(Landroidx/media3/common/Player;Lns0;LrY0;Landroidx/media3/common/Timeline$Period;)LrY0;

    move-result-object v0

    iput-object v0, v1, LVM;->d:LrY0;

    .line 7
    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object v0

    .line 8
    new-instance v1, LTM;

    invoke-direct {v1, v0, p3, p1, p2}, LTM;-><init>(LN7;ILandroidx/media3/common/Player$PositionInfo;Landroidx/media3/common/Player$PositionInfo;)V

    const/16 p1, 0xb

    invoke-virtual {p0, v0, p1, v1}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onRenderedFirstFrame()V
    .locals 0

    return-void
.end method

.method public final onRepeatModeChanged(I)V
    .locals 2

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance v0, LSM;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LSM;-><init>(I)V

    const/16 v1, 0x8

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onSeekBackIncrementChanged(J)V
    .locals 1

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance p2, LSM;

    const/16 v0, 0xd

    invoke-direct {p2, v0}, LSM;-><init>(I)V

    const/16 v0, 0x10

    invoke-virtual {p0, p1, v0, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onSeekForwardIncrementChanged(J)V
    .locals 1

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance p2, LSM;

    const/16 v0, 0x1a

    invoke-direct {p2, v0}, LSM;-><init>(I)V

    const/16 v0, 0x11

    invoke-virtual {p0, p1, v0, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onShuffleModeEnabledChanged(Z)V
    .locals 2

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance v0, LSM;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, LSM;-><init>(I)V

    const/16 v1, 0x9

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onSkipSilenceEnabledChanged(Z)V
    .locals 2

    invoke-virtual {p0}, LWM;->h()LN7;

    move-result-object p1

    new-instance v0, LRM;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LRM;-><init>(I)V

    const/16 v1, 0x17

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onSurfaceSizeChanged(II)V
    .locals 1

    invoke-virtual {p0}, LWM;->h()LN7;

    move-result-object p1

    new-instance p2, LSM;

    const/16 v0, 0xb

    invoke-direct {p2, v0}, LSM;-><init>(I)V

    const/16 v0, 0x18

    invoke-virtual {p0, p1, v0, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onTimelineChanged(Landroidx/media3/common/Timeline;I)V
    .locals 3

    iget-object p1, p0, LWM;->g:Landroidx/media3/common/Player;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/common/Player;

    iget-object p2, p0, LWM;->d:LVM;

    iget-object v0, p2, LVM;->b:Lns0;

    iget-object v1, p2, LVM;->e:LrY0;

    iget-object v2, p2, LVM;->a:Landroidx/media3/common/Timeline$Period;

    invoke-static {p1, v0, v1, v2}, LVM;->b(Landroidx/media3/common/Player;Lns0;LrY0;Landroidx/media3/common/Timeline$Period;)LrY0;

    move-result-object v0

    iput-object v0, p2, LVM;->d:LrY0;

    invoke-interface {p1}, Landroidx/media3/common/Player;->getCurrentTimeline()Landroidx/media3/common/Timeline;

    move-result-object p1

    invoke-virtual {p2, p1}, LVM;->d(Landroidx/media3/common/Timeline;)V

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance p2, LRM;

    const/4 v0, 0x2

    invoke-direct {p2, v0}, LRM;-><init>(I)V

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onTrackSelectionParametersChanged(Landroidx/media3/common/TrackSelectionParameters;)V
    .locals 2

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance v0, LSM;

    const/16 v1, 0x18

    invoke-direct {v0, v1}, LSM;-><init>(I)V

    const/16 v1, 0x13

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onTracksChanged(Landroidx/media3/common/Tracks;)V
    .locals 2

    invoke-virtual {p0}, LWM;->a()LN7;

    move-result-object p1

    new-instance v0, LRM;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, LRM;-><init>(I)V

    const/4 v1, 0x2

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onVideoSizeChanged(Landroidx/media3/common/VideoSize;)V
    .locals 3

    invoke-virtual {p0}, LWM;->h()LN7;

    move-result-object v0

    new-instance v1, Lm;

    const/16 v2, 0x11

    invoke-direct {v1, v0, p1, v2}, Lm;-><init>(LN7;Ljava/lang/Object;I)V

    const/16 p1, 0x19

    invoke-virtual {p0, v0, p1, v1}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final onVolumeChanged(F)V
    .locals 2

    invoke-virtual {p0}, LWM;->h()LN7;

    move-result-object p1

    new-instance v0, LRM;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LRM;-><init>(I)V

    const/16 v1, 0x16

    invoke-virtual {p0, p1, v1, v0}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final v(ILrY0;LhY0;)V
    .locals 1

    invoke-virtual {p0, p1, p2}, LWM;->g(ILrY0;)LN7;

    move-result-object p1

    new-instance p2, Lzg;

    const/4 v0, 0x6

    invoke-direct {p2, v0, p1, p3}, Lzg;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const/16 p3, 0x3ec

    invoke-virtual {p0, p1, p3, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final w(ILrY0;LYP0;LhY0;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LWM;->g(ILrY0;)LN7;

    move-result-object p1

    new-instance p2, LSM;

    const/16 p3, 0xe

    invoke-direct {p2, p3}, LSM;-><init>(I)V

    const/16 p3, 0x3e8

    invoke-virtual {p0, p1, p3, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method

.method public final z(ILrY0;LYP0;LhY0;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LWM;->g(ILrY0;)LN7;

    move-result-object p1

    new-instance p2, LSM;

    const/16 p3, 0xf

    invoke-direct {p2, p3}, LSM;-><init>(I)V

    const/16 p3, 0x3ea

    invoke-virtual {p0, p1, p3, p2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void
.end method
