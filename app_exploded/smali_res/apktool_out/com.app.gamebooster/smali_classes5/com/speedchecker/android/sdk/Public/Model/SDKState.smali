.class public Lcom/speedchecker/android/sdk/Public/Model/SDKState;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field lastConfigSpeedTestTimestamp:Ljava/lang/Long;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getLastConfigSpeedTestTimestamp()Ljava/lang/Long;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/Model/SDKState;->lastConfigSpeedTestTimestamp:Ljava/lang/Long;

    return-object v0
.end method

.method public setLastConfigSpeedTestTimestamp(Ljava/lang/Long;)V
    .locals 4

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-gez v0, :cond_0

    const/4 p1, 0x0

    :cond_0
    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/SDKState;->lastConfigSpeedTestTimestamp:Ljava/lang/Long;

    return-void
.end method
