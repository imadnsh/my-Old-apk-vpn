.class public final Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/ui/event/DispatchedEvent;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/event/DispatchedEvent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Lifecycle"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0087\u0008\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0008H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0008H\u00c6\u0003J=\u0010\u001a\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00052\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00082\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008H\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\r\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u0008X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u000cR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0014\u0010\u000f\u00a8\u0006\""
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;",
        "Lcom/adapty/ui/internal/ui/event/DispatchedEvent;",
        "phase",
        "Lcom/adapty/ui/internal/ui/event/LifecyclePhase;",
        "screenInstanceId",
        "",
        "transitionId",
        "sequence",
        "",
        "epoch",
        "(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;JJ)V",
        "getEpoch",
        "()J",
        "eventKey",
        "getEventKey",
        "()Ljava/lang/String;",
        "getPhase",
        "()Lcom/adapty/ui/internal/ui/event/LifecyclePhase;",
        "getScreenInstanceId",
        "getSequence",
        "getTransitionId",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "copy",
        "equals",
        "",
        "other",
        "",
        "hashCode",
        "",
        "toString",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I


# instance fields
.field private final epoch:J

.field private final phase:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

.field private final screenInstanceId:Ljava/lang/String;

.field private final sequence:J

.field private final transitionId:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;JJ)V
    .locals 1

    const-string v0, "phase"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "screenInstanceId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->phase:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->screenInstanceId:Ljava/lang/String;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->transitionId:Ljava/lang/String;

    iput-wide p4, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->sequence:J

    iput-wide p6, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->epoch:J

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;JJILjava/lang/Object;)Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;
    .locals 0

    and-int/lit8 p9, p8, 0x1

    if-eqz p9, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->phase:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    :cond_0
    and-int/lit8 p9, p8, 0x2

    if-eqz p9, :cond_1

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getScreenInstanceId()Ljava/lang/String;

    move-result-object p2

    :cond_1
    and-int/lit8 p9, p8, 0x4

    if-eqz p9, :cond_2

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getTransitionId()Ljava/lang/String;

    move-result-object p3

    :cond_2
    and-int/lit8 p9, p8, 0x8

    if-eqz p9, :cond_3

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getSequence()J

    move-result-wide p4

    :cond_3
    and-int/lit8 p8, p8, 0x10

    if-eqz p8, :cond_4

    iget-wide p6, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->epoch:J

    :cond_4
    move-wide p8, p6

    move-wide p6, p4

    move-object p4, p2

    move-object p5, p3

    move-object p2, p0

    move-object p3, p1

    invoke-virtual/range {p2 .. p9}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->copy(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;JJ)Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/adapty/ui/internal/ui/event/LifecyclePhase;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->phase:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    return-object v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getTransitionId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final component4()J
    .locals 2

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getSequence()J

    move-result-wide v0

    return-wide v0
.end method

.method public final component5()J
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->epoch:J

    return-wide v0
.end method

.method public final copy(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;JJ)Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;
    .locals 9

    const-string v0, "phase"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "screenInstanceId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-wide v5, p4

    move-wide v7, p6

    invoke-direct/range {v1 .. v8}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;-><init>(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;JJ)V

    return-object v1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->phase:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->phase:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getTransitionId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getTransitionId()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getSequence()J

    move-result-wide v3

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getSequence()J

    move-result-wide v5

    cmp-long v1, v3, v5

    if-eqz v1, :cond_5

    return v2

    :cond_5
    iget-wide v3, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->epoch:J

    iget-wide v5, p1, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->epoch:J

    cmp-long p1, v3, v5

    if-eqz p1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public final getEpoch()J
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->epoch:J

    return-wide v0
.end method

.method public getEventKey()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->phase:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->getKey()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getPhase()Lcom/adapty/ui/internal/ui/event/LifecyclePhase;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->phase:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    return-object v0
.end method

.method public getScreenInstanceId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->screenInstanceId:Ljava/lang/String;

    return-object v0
.end method

.method public getSequence()J
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->sequence:J

    return-wide v0
.end method

.method public getTransitionId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->transitionId:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 4

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->phase:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getTransitionId()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getTransitionId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    :goto_0
    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getSequence()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->epoch:J

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 9

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->phase:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getTransitionId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->getSequence()J

    move-result-wide v3

    iget-wide v5, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;->epoch:J

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "Lifecycle(phase="

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", screenInstanceId="

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", transitionId="

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", sequence="

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ", epoch="

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
