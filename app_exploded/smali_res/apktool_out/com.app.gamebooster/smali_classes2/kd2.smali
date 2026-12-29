.class public final Lkd2;
.super LDc;
.source "SourceFile"


# instance fields
.field public final e:LL41;

.field public final f:Lcom/facebook/react/bridge/JavaOnlyMap;

.field public final g:I

.field public final h:I

.field public final i:I


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReadableMap;LL41;)V
    .locals 1

    invoke-direct {p0}, LDc;-><init>()V

    iput-object p2, p0, Lkd2;->e:LL41;

    sget-object p2, Lcom/facebook/react/bridge/JavaOnlyMap;->Companion:Lcom/facebook/react/bridge/JavaOnlyMap$Companion;

    const-string v0, "animationConfig"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v0

    invoke-virtual {p2, v0}, Lcom/facebook/react/bridge/JavaOnlyMap$Companion;->deepClone(Lcom/facebook/react/bridge/ReadableMap;)Lcom/facebook/react/bridge/JavaOnlyMap;

    move-result-object p2

    iput-object p2, p0, Lkd2;->f:Lcom/facebook/react/bridge/JavaOnlyMap;

    const-string p2, "animationId"

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Lkd2;->g:I

    const-string p2, "toValue"

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Lkd2;->h:I

    const-string p2, "value"

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result p1

    iput p1, p0, Lkd2;->i:I

    return-void
.end method


# virtual methods
.method public final c()Ljava/lang/String;
    .locals 5

    iget v0, p0, LDc;->d:I

    const-string v1, "]: animationID: "

    const-string v2, " toValueNode: "

    const-string v3, "TrackingAnimatedNode["

    iget v4, p0, Lkd2;->g:I

    invoke-static {v0, v3, v4, v1, v2}, LGD0;->o(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " valueNode: "

    const-string v2, " animationConfig: "

    iget v3, p0, Lkd2;->h:I

    iget v4, p0, Lkd2;->i:I

    invoke-static {v3, v4, v1, v2, v0}, LLz;->r(IILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    iget-object v1, p0, Lkd2;->f:Lcom/facebook/react/bridge/JavaOnlyMap;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final d()V
    .locals 7

    iget v0, p0, Lkd2;->h:I

    iget-object v1, p0, Lkd2;->e:LL41;

    invoke-virtual {v1, v0}, LL41;->i(I)LDc;

    move-result-object v0

    instance-of v2, v0, Lwl2;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    check-cast v0, Lwl2;

    goto :goto_0

    :cond_0
    move-object v0, v3

    :goto_0
    const-string v2, "toValue"

    iget-object v4, p0, Lkd2;->f:Lcom/facebook/react/bridge/JavaOnlyMap;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lwl2;->f()D

    move-result-wide v5

    invoke-virtual {v4, v2, v5, v6}, Lcom/facebook/react/bridge/JavaOnlyMap;->putDouble(Ljava/lang/String;D)V

    goto :goto_1

    :cond_1
    invoke-virtual {v4, v2}, Lcom/facebook/react/bridge/JavaOnlyMap;->putNull(Ljava/lang/String;)V

    :goto_1
    iget v0, p0, Lkd2;->g:I

    iget v2, p0, Lkd2;->i:I

    invoke-virtual {v1, v0, v4, v3, v2}, LL41;->q(ILcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;I)V

    return-void
.end method
