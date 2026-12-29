.class public final Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;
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
    name = "Custom"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0087\u0008\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0008J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0006H\u00c6\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000cJ:\u0010\u0019\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00062\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\nR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u000e\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000f\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\n\u00a8\u0006\""
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;",
        "Lcom/adapty/ui/internal/ui/event/DispatchedEvent;",
        "customId",
        "",
        "screenInstanceId",
        "sequence",
        "",
        "epoch",
        "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;)V",
        "getCustomId",
        "()Ljava/lang/String;",
        "getEpoch",
        "()Ljava/lang/Long;",
        "Ljava/lang/Long;",
        "eventKey",
        "getEventKey",
        "getScreenInstanceId",
        "getSequence",
        "()J",
        "transitionId",
        "getTransitionId",
        "component1",
        "component2",
        "component3",
        "component4",
        "copy",
        "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;)Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;",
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
.field private final customId:Ljava/lang/String;

.field private final epoch:Ljava/lang/Long;

.field private final screenInstanceId:Ljava/lang/String;

.field private final sequence:J


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;)V
    .locals 1

    const-string v0, "customId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->customId:Ljava/lang/String;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->screenInstanceId:Ljava/lang/String;

    iput-wide p3, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->sequence:J

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->epoch:Ljava/lang/Long;

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;ILjava/lang/Object;)Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;
    .locals 0

    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->customId:Ljava/lang/String;

    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->getScreenInstanceId()Ljava/lang/String;

    move-result-object p2

    :cond_1
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_2

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->getSequence()J

    move-result-wide p3

    :cond_2
    and-int/lit8 p6, p6, 0x8

    if-eqz p6, :cond_3

    iget-object p5, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->epoch:Ljava/lang/Long;

    :cond_3
    move-object p7, p5

    move-wide p5, p3

    move-object p3, p1

    move-object p4, p2

    move-object p2, p0

    invoke-virtual/range {p2 .. p7}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->copy(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;)Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->customId:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final component3()J
    .locals 2

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->getSequence()J

    move-result-wide v0

    return-wide v0
.end method

.method public final component4()Ljava/lang/Long;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->epoch:Ljava/lang/Long;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;)Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;
    .locals 7

    const-string v0, "customId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;

    move-object v2, p1

    move-object v3, p2

    move-wide v4, p3

    move-object v6, p5

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;-><init>(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;)V

    return-object v1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->customId:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->customId:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->getSequence()J

    move-result-wide v3

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->getSequence()J

    move-result-wide v5

    cmp-long v1, v3, v5

    if-eqz v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->epoch:Ljava/lang/Long;

    iget-object p1, p1, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->epoch:Ljava/lang/Long;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public final getCustomId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->customId:Ljava/lang/String;

    return-object v0
.end method

.method public final getEpoch()Ljava/lang/Long;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->epoch:Ljava/lang/Long;

    return-object v0
.end method

.method public getEventKey()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->customId:Ljava/lang/String;

    return-object v0
.end method

.method public getScreenInstanceId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->screenInstanceId:Ljava/lang/String;

    return-object v0
.end method

.method public getSequence()J
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->sequence:J

    return-wide v0
.end method

.method public getTransitionId()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public hashCode()I
    .locals 5

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->customId:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->getSequence()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->epoch:Ljava/lang/Long;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_1
    add-int/2addr v1, v2

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 8

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->customId:Ljava/lang/String;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->getSequence()J

    move-result-wide v2

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;->epoch:Ljava/lang/Long;

    const-string v5, ", screenInstanceId="

    const-string v6, ", sequence="

    const-string v7, "Custom(customId="

    invoke-static {v7, v0, v5, v1, v6}, Lt92;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", epoch="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
