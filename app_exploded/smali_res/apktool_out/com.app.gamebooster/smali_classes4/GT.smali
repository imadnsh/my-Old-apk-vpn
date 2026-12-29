.class public final LGT;
.super Lwl2;
.source "SourceFile"


# instance fields
.field public final h:LL41;

.field public final i:I

.field public final j:D

.field public final k:D

.field public l:D


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReadableMap;LL41;)V
    .locals 2

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lwl2;-><init>(Lcom/facebook/react/bridge/ReadableMap;)V

    iput-object p2, p0, LGT;->h:LL41;

    const-string p2, "input"

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result p2

    iput p2, p0, LGT;->i:I

    const-string p2, "min"

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    iput-wide v0, p0, LGT;->j:D

    const-string p2, "max"

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide p1

    iput-wide p1, p0, LGT;->k:D

    iget-wide p1, p0, LGT;->l:D

    iput-wide p1, p0, Lwl2;->e:D

    return-void
.end method


# virtual methods
.method public final c()Ljava/lang/String;
    .locals 8

    iget v0, p0, LDc;->d:I

    iget-wide v1, p0, LGT;->l:D

    invoke-super {p0}, Lwl2;->c()Ljava/lang/String;

    move-result-object v3

    const-string v4, "]: InputNodeTag: "

    const-string v5, " min: "

    const-string v6, "DiffClampAnimatedNode["

    iget v7, p0, LGT;->i:I

    invoke-static {v0, v6, v7, v4, v5}, LGD0;->o(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-wide v4, p0, LGT;->j:D

    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v4, " max: "

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v4, p0, LGT;->k:D

    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v4, " lastValue: "

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, " super: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final d()V
    .locals 4

    iget-object v0, p0, LGT;->h:LL41;

    iget v1, p0, LGT;->i:I

    invoke-virtual {v0, v1}, LL41;->i(I)LDc;

    move-result-object v0

    if-eqz v0, :cond_0

    instance-of v1, v0, Lwl2;

    if-eqz v1, :cond_0

    check-cast v0, Lwl2;

    invoke-virtual {v0}, Lwl2;->f()D

    move-result-wide v0

    iget-wide v2, p0, LGT;->l:D

    sub-double v2, v0, v2

    iput-wide v0, p0, LGT;->l:D

    iget-wide v0, p0, Lwl2;->e:D

    add-double/2addr v0, v2

    iget-wide v2, p0, LGT;->j:D

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(DD)D

    move-result-wide v0

    iget-wide v2, p0, LGT;->k:D

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(DD)D

    move-result-wide v0

    iput-wide v0, p0, Lwl2;->e:D

    return-void

    :cond_0
    new-instance v0, Lcom/facebook/react/bridge/JSApplicationCausedNativeException;

    const-string v1, "Illegal node ID set as an input for Animated.DiffClamp node"

    invoke-direct {v0, v1}, Lcom/facebook/react/bridge/JSApplicationCausedNativeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
