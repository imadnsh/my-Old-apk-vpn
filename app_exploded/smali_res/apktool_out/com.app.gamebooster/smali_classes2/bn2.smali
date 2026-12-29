.class public final synthetic Lbn2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:J

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(LhJ1;IJ)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lbn2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbn2;->b:Ljava/lang/Object;

    iput p2, p0, Lbn2;->d:I

    iput-wide p3, p0, Lbn2;->c:J

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;IIJ)V
    .locals 0

    .line 2
    iput p3, p0, Lbn2;->a:I

    iput-object p1, p0, Lbn2;->b:Ljava/lang/Object;

    iput-wide p4, p0, Lbn2;->c:J

    iput p2, p0, Lbn2;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, Lbn2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lbn2;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;

    iget-object v1, v0, Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;->b:Lio/sentry/M1;

    if-eqz v1, :cond_0

    new-instance v1, Lio/sentry/g;

    iget-wide v2, p0, Lbn2;->c:J

    invoke-direct {v1, v2, v3}, Lio/sentry/g;-><init>(J)V

    const-string v2, "system"

    iput-object v2, v1, Lio/sentry/g;->e:Ljava/lang/String;

    const-string v2, "device.event"

    iput-object v2, v1, Lio/sentry/g;->g:Ljava/lang/String;

    const-string v2, "Low memory"

    iput-object v2, v1, Lio/sentry/g;->d:Ljava/lang/String;

    const-string v2, "action"

    const-string v3, "LOW_MEMORY"

    invoke-virtual {v1, v3, v2}, Lio/sentry/g;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "level"

    iget v3, p0, Lbn2;->d:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v1, v3, v2}, Lio/sentry/g;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    iput-object v2, v1, Lio/sentry/g;->i:Lio/sentry/t2;

    iget-object v0, v0, Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;->b:Lio/sentry/M1;

    sget-object v2, Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;->e:Lio/sentry/L;

    invoke-virtual {v0, v1, v2}, Lio/sentry/M1;->h(Lio/sentry/g;Lio/sentry/L;)V

    :cond_0
    return-void

    :pswitch_0
    iget-object v0, p0, Lbn2;->b:Ljava/lang/Object;

    check-cast v0, LhJ1;

    iget-object v0, v0, LhJ1;->b:Ljava/lang/Object;

    check-cast v0, Len2;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Len2;

    iget-wide v1, p0, Lbn2;->c:J

    iget v3, p0, Lbn2;->d:I

    invoke-interface {v0, v1, v2, v3}, Len2;->onVideoFrameProcessingOffset(JI)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lbn2;->b:Ljava/lang/Object;

    check-cast v0, LhJ1;

    iget-object v0, v0, LhJ1;->b:Ljava/lang/Object;

    check-cast v0, Len2;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Len2;

    iget v1, p0, Lbn2;->d:I

    iget-wide v2, p0, Lbn2;->c:J

    invoke-interface {v0, v1, v2, v3}, Len2;->onDroppedFrames(IJ)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
