.class public final LI11;
.super Lwl2;
.source "SourceFile"


# instance fields
.field public final h:LL41;

.field public final i:I

.field public final j:D


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReadableMap;LL41;)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lwl2;-><init>(Lcom/facebook/react/bridge/ReadableMap;)V

    iput-object p2, p0, LI11;->h:LL41;

    const-string p2, "input"

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result p2

    iput p2, p0, LI11;->i:I

    const-string p2, "modulus"

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide p1

    iput-wide p1, p0, LI11;->j:D

    return-void
.end method


# virtual methods
.method public final c()Ljava/lang/String;
    .locals 6

    iget v0, p0, LDc;->d:I

    invoke-super {p0}, Lwl2;->c()Ljava/lang/String;

    move-result-object v1

    const-string v2, "] inputNode: "

    const-string v3, " modulus: "

    const-string v4, "NativeAnimatedNodesManager["

    iget v5, p0, LI11;->i:I

    invoke-static {v0, v4, v5, v2, v3}, LGD0;->o(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-wide v2, p0, LI11;->j:D

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v2, " super: "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final d()V
    .locals 4

    iget-object v0, p0, LI11;->h:LL41;

    iget v1, p0, LI11;->i:I

    invoke-virtual {v0, v1}, LL41;->i(I)LDc;

    move-result-object v0

    instance-of v1, v0, Lwl2;

    if-eqz v1, :cond_0

    check-cast v0, Lwl2;

    invoke-virtual {v0}, Lwl2;->f()D

    move-result-wide v0

    iget-wide v2, p0, LI11;->j:D

    rem-double/2addr v0, v2

    add-double/2addr v0, v2

    rem-double/2addr v0, v2

    iput-wide v0, p0, Lwl2;->e:D

    return-void

    :cond_0
    new-instance v0, Lcom/facebook/react/bridge/JSApplicationCausedNativeException;

    const-string v1, "Illegal node ID set as an input for Animated.modulus node"

    invoke-direct {v0, v1}, Lcom/facebook/react/bridge/JSApplicationCausedNativeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
