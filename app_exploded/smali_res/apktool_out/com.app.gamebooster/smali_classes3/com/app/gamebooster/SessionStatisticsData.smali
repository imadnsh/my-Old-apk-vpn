.class public Lcom/app/gamebooster/SessionStatisticsData;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public app_id:I

.field public avg_ping:I

.field public bytes_recvd:J

.field public bytes_sent:J

.field public duration:I

.field public ended_at:J

.field public max_ping:I

.field public min_ping:I

.field public pkts_recvd:I

.field public pkts_sent:I

.field public session_id:Ljava/lang/String;

.field public started_at:J


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "-"

    iput-object v0, p0, Lcom/app/gamebooster/SessionStatisticsData;->session_id:Ljava/lang/String;

    const/4 v0, 0x0

    iput v0, p0, Lcom/app/gamebooster/SessionStatisticsData;->app_id:I

    iput v0, p0, Lcom/app/gamebooster/SessionStatisticsData;->duration:I

    const-wide/16 v1, 0x0

    iput-wide v1, p0, Lcom/app/gamebooster/SessionStatisticsData;->started_at:J

    iput-wide v1, p0, Lcom/app/gamebooster/SessionStatisticsData;->ended_at:J

    iput v0, p0, Lcom/app/gamebooster/SessionStatisticsData;->min_ping:I

    iput v0, p0, Lcom/app/gamebooster/SessionStatisticsData;->max_ping:I

    iput v0, p0, Lcom/app/gamebooster/SessionStatisticsData;->avg_ping:I

    iput v0, p0, Lcom/app/gamebooster/SessionStatisticsData;->pkts_sent:I

    iput v0, p0, Lcom/app/gamebooster/SessionStatisticsData;->pkts_recvd:I

    iput-wide v1, p0, Lcom/app/gamebooster/SessionStatisticsData;->bytes_sent:J

    iput-wide v1, p0, Lcom/app/gamebooster/SessionStatisticsData;->bytes_recvd:J

    return-void
.end method
