.class public final LDp1;
.super LLc0;
.source "SourceFile"


# instance fields
.field public final b:Landroidx/media3/common/Timeline$Window;


# direct methods
.method public constructor <init>(Landroidx/media3/common/Timeline;)V
    .locals 0

    invoke-direct {p0, p1}, LLc0;-><init>(Landroidx/media3/common/Timeline;)V

    new-instance p1, Landroidx/media3/common/Timeline$Window;

    invoke-direct {p1}, Landroidx/media3/common/Timeline$Window;-><init>()V

    iput-object p1, p0, LDp1;->b:Landroidx/media3/common/Timeline$Window;

    return-void
.end method


# virtual methods
.method public final getPeriod(ILandroidx/media3/common/Timeline$Period;Z)Landroidx/media3/common/Timeline$Period;
    .locals 11

    iget-object v0, p0, LLc0;->a:Landroidx/media3/common/Timeline;

    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/common/Timeline;->getPeriod(ILandroidx/media3/common/Timeline$Period;Z)Landroidx/media3/common/Timeline$Period;

    move-result-object v1

    iget p1, v1, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    iget-object p3, p0, LDp1;->b:Landroidx/media3/common/Timeline$Window;

    invoke-virtual {p0, p1, p3}, Landroidx/media3/common/Timeline;->getWindow(ILandroidx/media3/common/Timeline$Window;)Landroidx/media3/common/Timeline$Window;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/media3/common/Timeline$Window;->isLive()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object v2, p2, Landroidx/media3/common/Timeline$Period;->id:Ljava/lang/Object;

    iget-object v3, p2, Landroidx/media3/common/Timeline$Period;->uid:Ljava/lang/Object;

    iget v4, p2, Landroidx/media3/common/Timeline$Period;->windowIndex:I

    iget-wide v5, p2, Landroidx/media3/common/Timeline$Period;->durationUs:J

    iget-wide v7, p2, Landroidx/media3/common/Timeline$Period;->positionInWindowUs:J

    sget-object v9, Landroidx/media3/common/AdPlaybackState;->NONE:Landroidx/media3/common/AdPlaybackState;

    const/4 v10, 0x1

    invoke-virtual/range {v1 .. v10}, Landroidx/media3/common/Timeline$Period;->set(Ljava/lang/Object;Ljava/lang/Object;IJJLandroidx/media3/common/AdPlaybackState;Z)Landroidx/media3/common/Timeline$Period;

    return-object v1

    :cond_0
    const/4 p1, 0x1

    iput-boolean p1, v1, Landroidx/media3/common/Timeline$Period;->isPlaceholder:Z

    return-object v1
.end method
