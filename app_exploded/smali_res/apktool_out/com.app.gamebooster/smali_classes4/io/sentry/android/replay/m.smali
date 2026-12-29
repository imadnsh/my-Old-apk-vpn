.class public final Lio/sentry/android/replay/m;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:J

.field public final b:Lio/sentry/android/replay/t;

.field public final c:Lio/sentry/protocol/w;

.field public final d:Lio/sentry/android/replay/capture/k;


# direct methods
.method public constructor <init>(JLio/sentry/android/replay/t;Lio/sentry/protocol/w;Lio/sentry/android/replay/capture/k;)V
    .locals 1

    const-string v0, "lifecycleState"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "replayId"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lio/sentry/android/replay/m;->a:J

    iput-object p3, p0, Lio/sentry/android/replay/m;->b:Lio/sentry/android/replay/t;

    iput-object p4, p0, Lio/sentry/android/replay/m;->c:Lio/sentry/protocol/w;

    iput-object p5, p0, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    return-void
.end method

.method public static a(Lio/sentry/android/replay/m;Lio/sentry/android/replay/t;Lio/sentry/protocol/w;Lio/sentry/android/replay/capture/k;I)Lio/sentry/android/replay/m;
    .locals 6

    iget-wide v1, p0, Lio/sentry/android/replay/m;->a:J

    and-int/lit8 v0, p4, 0x2

    if-eqz v0, :cond_0

    iget-object p1, p0, Lio/sentry/android/replay/m;->b:Lio/sentry/android/replay/t;

    :cond_0
    move-object v3, p1

    and-int/lit8 p1, p4, 0x4

    if-eqz p1, :cond_1

    iget-object p2, p0, Lio/sentry/android/replay/m;->c:Lio/sentry/protocol/w;

    :cond_1
    move-object v4, p2

    and-int/lit8 p1, p4, 0x8

    if-eqz p1, :cond_2

    iget-object p3, p0, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    :cond_2
    move-object v5, p3

    const-string p0, "lifecycleState"

    invoke-static {v3, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "replayId"

    invoke-static {v4, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lio/sentry/android/replay/m;

    invoke-direct/range {v0 .. v5}, Lio/sentry/android/replay/m;-><init>(JLio/sentry/android/replay/t;Lio/sentry/protocol/w;Lio/sentry/android/replay/capture/k;)V

    return-object v0
.end method


# virtual methods
.method public final b()Z
    .locals 2

    sget-object v0, Lio/sentry/android/replay/t;->STARTED:Lio/sentry/android/replay/t;

    iget-object v1, p0, Lio/sentry/android/replay/m;->b:Lio/sentry/android/replay/t;

    invoke-virtual {v1, v0}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v0

    if-ltz v0, :cond_0

    sget-object v0, Lio/sentry/android/replay/t;->STOPPED:Lio/sentry/android/replay/t;

    invoke-virtual {v1, v0}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v0

    if-gez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final c(JLio/sentry/protocol/w;)Z
    .locals 2

    const-string v0, "replayId"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lio/sentry/android/replay/m;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-wide v0, p0, Lio/sentry/android/replay/m;->a:J

    cmp-long p1, v0, p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lio/sentry/android/replay/m;->c:Lio/sentry/protocol/w;

    invoke-static {p1, p3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lio/sentry/android/replay/m;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lio/sentry/android/replay/m;

    iget-wide v3, p0, Lio/sentry/android/replay/m;->a:J

    iget-wide v5, p1, Lio/sentry/android/replay/m;->a:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lio/sentry/android/replay/m;->b:Lio/sentry/android/replay/t;

    iget-object v3, p1, Lio/sentry/android/replay/m;->b:Lio/sentry/android/replay/t;

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lio/sentry/android/replay/m;->c:Lio/sentry/protocol/w;

    iget-object v3, p1, Lio/sentry/android/replay/m;->c:Lio/sentry/protocol/w;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    iget-object p1, p1, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public final hashCode()I
    .locals 2

    iget-wide v0, p0, Lio/sentry/android/replay/m;->a:J

    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lio/sentry/android/replay/m;->b:Lio/sentry/android/replay/t;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, Lio/sentry/android/replay/m;->c:Lio/sentry/protocol/w;

    invoke-virtual {v0}, Lio/sentry/protocol/w;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ReplayState(generation="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, p0, Lio/sentry/android/replay/m;->a:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", lifecycleState="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/sentry/android/replay/m;->b:Lio/sentry/android/replay/t;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", replayId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/sentry/android/replay/m;->c:Lio/sentry/protocol/w;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", captureStrategy="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
