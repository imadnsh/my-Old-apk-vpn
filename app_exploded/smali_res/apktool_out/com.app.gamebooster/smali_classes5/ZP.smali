.class public final LZP;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/LongSupplier;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/time/Clock;

.field public c:J

.field public d:J

.field public e:J


# direct methods
.method public constructor <init>(I)V
    .locals 4

    iput p1, p0, LZP;->a:I

    packed-switch p1, :pswitch_data_0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, -0x1

    iput-wide v0, p0, LZP;->c:J

    new-instance p1, Ljava/util/SplittableRandom;

    invoke-direct {p1}, Ljava/util/SplittableRandom;-><init>()V

    invoke-virtual {p1}, Ljava/util/SplittableRandom;->nextLong()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Math;->abs(J)J

    move-result-wide v0

    const-wide/16 v2, 0x2710

    rem-long/2addr v0, v2

    iput-wide v0, p0, LZP;->d:J

    add-long/2addr v0, v2

    iput-wide v0, p0, LZP;->e:J

    invoke-static {}, Ljava/time/Clock;->systemUTC()Ljava/time/Clock;

    move-result-object p1

    iput-object p1, p0, LZP;->b:Ljava/time/Clock;

    return-void

    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, -0x1

    iput-wide v0, p0, LZP;->c:J

    new-instance p1, Ljava/util/SplittableRandom;

    invoke-direct {p1}, Ljava/util/SplittableRandom;-><init>()V

    invoke-virtual {p1}, Ljava/util/SplittableRandom;->nextLong()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Math;->abs(J)J

    move-result-wide v0

    const-wide/32 v2, 0x27100

    rem-long/2addr v0, v2

    iput-wide v0, p0, LZP;->d:J

    add-long/2addr v0, v2

    iput-wide v0, p0, LZP;->e:J

    invoke-static {}, Ljava/time/Clock;->systemUTC()Ljava/time/Clock;

    move-result-object p1

    iput-object p1, p0, LZP;->b:Ljava/time/Clock;

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final getAsLong()J
    .locals 11

    iget v0, p0, LZP;->a:I

    packed-switch v0, :pswitch_data_0

    iget-wide v0, p0, LZP;->d:J

    const-wide/16 v2, 0x1

    add-long/2addr v0, v2

    iput-wide v0, p0, LZP;->d:J

    iget-object v0, p0, LZP;->b:Ljava/time/Clock;

    invoke-virtual {v0}, Ljava/time/Clock;->millis()J

    move-result-wide v0

    const-wide/16 v2, 0x10

    add-long v4, v0, v2

    rem-long/2addr v0, v2

    sub-long/2addr v4, v0

    iget-wide v0, p0, LZP;->c:J

    sub-long/2addr v0, v4

    invoke-static {v0, v1}, Ljava/lang/Math;->abs(J)J

    move-result-wide v0

    const-wide/16 v6, 0x3e8

    cmp-long v0, v6, v0

    if-lez v0, :cond_0

    iget-wide v0, p0, LZP;->c:J

    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v4

    :cond_0
    iget-wide v0, p0, LZP;->c:J

    cmp-long v0, v4, v0

    const-wide/32 v6, 0x27100

    if-nez v0, :cond_1

    iget-wide v0, p0, LZP;->d:J

    iget-wide v8, p0, LZP;->e:J

    cmp-long v8, v0, v8

    if-ltz v8, :cond_2

    add-long/2addr v4, v2

    rem-long/2addr v0, v6

    iput-wide v0, p0, LZP;->d:J

    add-long/2addr v0, v6

    iput-wide v0, p0, LZP;->e:J

    goto :goto_0

    :cond_1
    iget-wide v0, p0, LZP;->d:J

    rem-long/2addr v0, v6

    iput-wide v0, p0, LZP;->d:J

    add-long/2addr v0, v6

    iput-wide v0, p0, LZP;->e:J

    :cond_2
    :goto_0
    iput-wide v4, p0, LZP;->c:J

    const-wide/16 v0, 0x2710

    mul-long/2addr v4, v0

    iget-wide v0, p0, LZP;->d:J

    add-long/2addr v4, v0

    return-wide v4

    :pswitch_0
    iget-wide v0, p0, LZP;->d:J

    const-wide/16 v2, 0x1

    add-long/2addr v0, v2

    iput-wide v0, p0, LZP;->d:J

    iget-object v0, p0, LZP;->b:Ljava/time/Clock;

    invoke-virtual {v0}, Ljava/time/Clock;->millis()J

    move-result-wide v0

    iget-wide v4, p0, LZP;->c:J

    sub-long/2addr v4, v0

    invoke-static {v4, v5}, Ljava/lang/Math;->abs(J)J

    move-result-wide v4

    const-wide/16 v6, 0x3e8

    cmp-long v4, v6, v4

    if-lez v4, :cond_3

    iget-wide v4, p0, LZP;->c:J

    invoke-static {v4, v5, v0, v1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    :cond_3
    iget-wide v4, p0, LZP;->c:J

    cmp-long v4, v0, v4

    const-wide/16 v5, 0x2710

    if-nez v4, :cond_4

    iget-wide v7, p0, LZP;->d:J

    iget-wide v9, p0, LZP;->e:J

    cmp-long v4, v7, v9

    if-ltz v4, :cond_5

    add-long/2addr v0, v2

    rem-long/2addr v7, v5

    iput-wide v7, p0, LZP;->d:J

    add-long/2addr v7, v5

    iput-wide v7, p0, LZP;->e:J

    goto :goto_1

    :cond_4
    iget-wide v2, p0, LZP;->d:J

    rem-long/2addr v2, v5

    iput-wide v2, p0, LZP;->d:J

    add-long/2addr v2, v5

    iput-wide v2, p0, LZP;->e:J

    :cond_5
    :goto_1
    iput-wide v0, p0, LZP;->c:J

    mul-long/2addr v0, v5

    iget-wide v2, p0, LZP;->d:J

    add-long/2addr v0, v2

    return-wide v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
