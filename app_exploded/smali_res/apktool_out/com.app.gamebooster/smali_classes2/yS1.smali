.class public final LyS1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/hardware/SensorEventListener;


# instance fields
.field public final a:LCS;

.field public b:F

.field public c:F

.field public d:F

.field public e:Landroid/hardware/SensorManager;

.field public f:J

.field public g:I

.field public h:J


# direct methods
.method public constructor <init>(LCS;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LyS1;->a:LCS;

    return-void
.end method


# virtual methods
.method public final onAccuracyChanged(Landroid/hardware/Sensor;I)V
    .locals 0

    const-string p2, "sensor"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final onSensorChanged(Landroid/hardware/SensorEvent;)V
    .locals 8

    const-string v0, "sensorEvent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-wide v0, p1, Landroid/hardware/SensorEvent;->timestamp:J

    iget-wide v2, p0, LyS1;->f:J

    sub-long v2, v0, v2

    sget-wide v4, LzS1;->a:J

    cmp-long v2, v2, v4

    if-gez v2, :cond_0

    goto/16 :goto_1

    :cond_0
    iget-object v2, p1, Landroid/hardware/SensorEvent;->values:[F

    const/4 v3, 0x0

    aget v4, v2, v3

    const/4 v5, 0x1

    aget v6, v2, v5

    const/4 v7, 0x2

    aget v2, v2, v7

    const v7, 0x411ce80a

    sub-float/2addr v2, v7

    iput-wide v0, p0, LyS1;->f:J

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v0

    const v1, 0x4150af7e

    cmpl-float v0, v0, v1

    const/4 v7, 0x0

    if-lez v0, :cond_1

    iget v0, p0, LyS1;->b:F

    mul-float/2addr v0, v4

    cmpg-float v0, v0, v7

    if-gtz v0, :cond_1

    iget-wide v0, p1, Landroid/hardware/SensorEvent;->timestamp:J

    iput-wide v0, p0, LyS1;->h:J

    iget v0, p0, LyS1;->g:I

    add-int/2addr v0, v5

    iput v0, p0, LyS1;->g:I

    iput v4, p0, LyS1;->b:F

    goto :goto_0

    :cond_1
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    move-result v0

    cmpl-float v0, v0, v1

    if-lez v0, :cond_2

    iget v0, p0, LyS1;->c:F

    mul-float/2addr v0, v6

    cmpg-float v0, v0, v7

    if-gtz v0, :cond_2

    iget-wide v0, p1, Landroid/hardware/SensorEvent;->timestamp:J

    iput-wide v0, p0, LyS1;->h:J

    iget v0, p0, LyS1;->g:I

    add-int/2addr v0, v5

    iput v0, p0, LyS1;->g:I

    iput v6, p0, LyS1;->c:F

    goto :goto_0

    :cond_2
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    move-result v0

    cmpl-float v0, v0, v1

    if-lez v0, :cond_3

    iget v0, p0, LyS1;->d:F

    mul-float/2addr v0, v2

    cmpg-float v0, v0, v7

    if-gtz v0, :cond_3

    iget-wide v0, p1, Landroid/hardware/SensorEvent;->timestamp:J

    iput-wide v0, p0, LyS1;->h:J

    iget v0, p0, LyS1;->g:I

    add-int/2addr v0, v5

    iput v0, p0, LyS1;->g:I

    iput v2, p0, LyS1;->d:F

    :cond_3
    :goto_0
    iget-wide v0, p1, Landroid/hardware/SensorEvent;->timestamp:J

    iget p1, p0, LyS1;->g:I

    const/16 v2, 0x10

    if-lt p1, v2, :cond_4

    iput v3, p0, LyS1;->g:I

    iput v7, p0, LyS1;->b:F

    iput v7, p0, LyS1;->c:F

    iput v7, p0, LyS1;->d:F

    iget-object p1, p0, LyS1;->a:LCS;

    iget-object p1, p1, LCS;->a:Lqq;

    invoke-virtual {p1}, LJS;->x()V

    :cond_4
    iget-wide v4, p0, LyS1;->h:J

    sub-long/2addr v0, v4

    long-to-float p1, v0

    sget v0, LzS1;->b:F

    cmpl-float p1, p1, v0

    if-lez p1, :cond_5

    iput v3, p0, LyS1;->g:I

    iput v7, p0, LyS1;->b:F

    iput v7, p0, LyS1;->c:F

    iput v7, p0, LyS1;->d:F

    :cond_5
    :goto_1
    return-void
.end method
