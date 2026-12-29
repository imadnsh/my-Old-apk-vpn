.class public final LaP;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LGX0;


# instance fields
.field public final a:LBZ1;

.field public final b:LZO;

.field public c:LTG1;

.field public d:LGX0;

.field public e:Z

.field public f:Z


# direct methods
.method public constructor <init>(LZO;Landroidx/media3/common/util/Clock;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LaP;->b:LZO;

    new-instance p1, LBZ1;

    invoke-direct {p1, p2}, LBZ1;-><init>(Landroidx/media3/common/util/Clock;)V

    iput-object p1, p0, LaP;->a:LBZ1;

    const/4 p1, 0x1

    iput-boolean p1, p0, LaP;->e:Z

    return-void
.end method


# virtual methods
.method public final d()Z
    .locals 1

    iget-boolean v0, p0, LaP;->e:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LaP;->a:LBZ1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return v0

    :cond_0
    iget-object v0, p0, LaP;->d:LGX0;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGX0;

    invoke-interface {v0}, LGX0;->d()Z

    move-result v0

    return v0
.end method

.method public final g()J
    .locals 2

    iget-boolean v0, p0, LaP;->e:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LaP;->a:LBZ1;

    invoke-virtual {v0}, LBZ1;->g()J

    move-result-wide v0

    return-wide v0

    :cond_0
    iget-object v0, p0, LaP;->d:LGX0;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGX0;

    invoke-interface {v0}, LGX0;->g()J

    move-result-wide v0

    return-wide v0
.end method

.method public final getPlaybackParameters()Landroidx/media3/common/PlaybackParameters;
    .locals 1

    iget-object v0, p0, LaP;->d:LGX0;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LGX0;->getPlaybackParameters()Landroidx/media3/common/PlaybackParameters;

    move-result-object v0

    return-object v0

    :cond_0
    iget-object v0, p0, LaP;->a:LBZ1;

    iget-object v0, v0, LBZ1;->e:Landroidx/media3/common/PlaybackParameters;

    return-object v0
.end method

.method public final setPlaybackParameters(Landroidx/media3/common/PlaybackParameters;)V
    .locals 1

    iget-object v0, p0, LaP;->d:LGX0;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, LGX0;->setPlaybackParameters(Landroidx/media3/common/PlaybackParameters;)V

    iget-object p1, p0, LaP;->d:LGX0;

    invoke-interface {p1}, LGX0;->getPlaybackParameters()Landroidx/media3/common/PlaybackParameters;

    move-result-object p1

    :cond_0
    iget-object v0, p0, LaP;->a:LBZ1;

    invoke-virtual {v0, p1}, LBZ1;->setPlaybackParameters(Landroidx/media3/common/PlaybackParameters;)V

    return-void
.end method
