.class public final Ll6;
.super Lwl2;
.source "SourceFile"


# instance fields
.field public final synthetic h:I

.field public final i:LL41;

.field public final j:[I


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReadableMap;LL41;I)V
    .locals 2

    iput p3, p0, Ll6;->h:I

    packed-switch p3, :pswitch_data_0

    const/4 p3, 0x0

    invoke-direct {p0, p3}, Lwl2;-><init>(Lcom/facebook/react/bridge/ReadableMap;)V

    iput-object p2, p0, Ll6;->i:LL41;

    const-string p2, "input"

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p1

    const/4 p2, 0x0

    if-nez p1, :cond_0

    new-array p1, p2, [I

    goto :goto_1

    :cond_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result p3

    new-array v0, p3, [I

    :goto_0
    if-ge p2, p3, :cond_1

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v1

    aput v1, v0, p2

    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_1
    move-object p1, v0

    :goto_1
    iput-object p1, p0, Ll6;->j:[I

    return-void

    :pswitch_0
    const/4 p3, 0x0

    invoke-direct {p0, p3}, Lwl2;-><init>(Lcom/facebook/react/bridge/ReadableMap;)V

    iput-object p2, p0, Ll6;->i:LL41;

    const-string p2, "input"

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p1

    const/4 p2, 0x0

    if-nez p1, :cond_2

    new-array p1, p2, [I

    goto :goto_3

    :cond_2
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result p3

    new-array v0, p3, [I

    :goto_2
    if-ge p2, p3, :cond_3

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v1

    aput v1, v0, p2

    add-int/lit8 p2, p2, 0x1

    goto :goto_2

    :cond_3
    move-object p1, v0

    :goto_3
    iput-object p1, p0, Ll6;->j:[I

    return-void

    :pswitch_1
    const/4 p3, 0x0

    invoke-direct {p0, p3}, Lwl2;-><init>(Lcom/facebook/react/bridge/ReadableMap;)V

    iput-object p2, p0, Ll6;->i:LL41;

    const-string p2, "input"

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p1

    const/4 p2, 0x0

    if-nez p1, :cond_4

    new-array p1, p2, [I

    goto :goto_5

    :cond_4
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result p3

    new-array v0, p3, [I

    :goto_4
    if-ge p2, p3, :cond_5

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v1

    aput v1, v0, p2

    add-int/lit8 p2, p2, 0x1

    goto :goto_4

    :cond_5
    move-object p1, v0

    :goto_5
    iput-object p1, p0, Ll6;->j:[I

    return-void

    :pswitch_2
    const/4 p3, 0x0

    invoke-direct {p0, p3}, Lwl2;-><init>(Lcom/facebook/react/bridge/ReadableMap;)V

    iput-object p2, p0, Ll6;->i:LL41;

    const-string p2, "input"

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p1

    const/4 p2, 0x0

    if-nez p1, :cond_6

    new-array p1, p2, [I

    goto :goto_7

    :cond_6
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result p3

    new-array v0, p3, [I

    :goto_6
    if-ge p2, p3, :cond_7

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v1

    aput v1, v0, p2

    add-int/lit8 p2, p2, 0x1

    goto :goto_6

    :cond_7
    move-object p1, v0

    :goto_7
    iput-object p1, p0, Ll6;->j:[I

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final c()Ljava/lang/String;
    .locals 5

    iget v0, p0, Ll6;->h:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, LDc;->d:I

    invoke-super {p0}, Lwl2;->c()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "SubtractionAnimatedNode["

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "]: input nodes: "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Ll6;->j:[I

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " - super: "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget v0, p0, LDc;->d:I

    invoke-super {p0}, Lwl2;->c()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "MultiplicationAnimatedNode["

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "]: input nodes: "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Ll6;->j:[I

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " - super: "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget v0, p0, LDc;->d:I

    invoke-super {p0}, Lwl2;->c()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "DivisionAnimatedNode["

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "]: input nodes: "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Ll6;->j:[I

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " - super: "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_2
    iget v0, p0, LDc;->d:I

    iget-object v1, p0, Ll6;->j:[I

    const/16 v2, 0x3f

    invoke-static {v2, v1}, Lli;->D0(I[I)Ljava/lang/String;

    move-result-object v1

    invoke-super {p0}, Lwl2;->c()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "AdditionAnimatedNode["

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "]: input nodes: "

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " - super: "

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final d()V
    .locals 9

    iget v0, p0, Ll6;->h:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ll6;->j:[I

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_2

    iget-object v3, p0, Ll6;->i:LL41;

    aget v4, v0, v2

    invoke-virtual {v3, v4}, LL41;->i(I)LDc;

    move-result-object v3

    if-eqz v3, :cond_1

    instance-of v4, v3, Lwl2;

    if-eqz v4, :cond_1

    check-cast v3, Lwl2;

    invoke-virtual {v3}, Lwl2;->f()D

    move-result-wide v3

    if-nez v2, :cond_0

    iput-wide v3, p0, Lwl2;->e:D

    goto :goto_1

    :cond_0
    iget-wide v5, p0, Lwl2;->e:D

    sub-double/2addr v5, v3

    iput-wide v5, p0, Lwl2;->e:D

    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    new-instance v0, Lcom/facebook/react/bridge/JSApplicationCausedNativeException;

    const-string v1, "Illegal node ID set as an input for Animated.subtract node"

    invoke-direct {v0, v1}, Lcom/facebook/react/bridge/JSApplicationCausedNativeException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    return-void

    :pswitch_0
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    iput-wide v0, p0, Lwl2;->e:D

    iget-object v0, p0, Ll6;->j:[I

    array-length v1, v0

    const/4 v2, 0x0

    :goto_2
    if-ge v2, v1, :cond_4

    iget-object v3, p0, Ll6;->i:LL41;

    aget v4, v0, v2

    invoke-virtual {v3, v4}, LL41;->i(I)LDc;

    move-result-object v3

    if-eqz v3, :cond_3

    instance-of v4, v3, Lwl2;

    if-eqz v4, :cond_3

    check-cast v3, Lwl2;

    invoke-virtual {v3}, Lwl2;->f()D

    move-result-wide v3

    iget-wide v5, p0, Lwl2;->e:D

    mul-double/2addr v5, v3

    iput-wide v5, p0, Lwl2;->e:D

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_3
    new-instance v0, Lcom/facebook/react/bridge/JSApplicationCausedNativeException;

    const-string v1, "Illegal node ID set as an input for Animated.multiply node"

    invoke-direct {v0, v1}, Lcom/facebook/react/bridge/JSApplicationCausedNativeException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    return-void

    :pswitch_1
    iget-object v0, p0, Ll6;->j:[I

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_3
    if-ge v2, v1, :cond_8

    aget v4, v0, v2

    add-int/lit8 v5, v3, 0x1

    iget-object v6, p0, Ll6;->i:LL41;

    invoke-virtual {v6, v4}, LL41;->i(I)LDc;

    move-result-object v4

    if-eqz v4, :cond_7

    instance-of v6, v4, Lwl2;

    if-eqz v6, :cond_7

    check-cast v4, Lwl2;

    iget-wide v6, v4, Lwl2;->e:D

    if-nez v3, :cond_5

    iput-wide v6, p0, Lwl2;->e:D

    goto :goto_4

    :cond_5
    const-wide/16 v3, 0x0

    cmpg-double v3, v6, v3

    if-eqz v3, :cond_6

    iget-wide v3, p0, Lwl2;->e:D

    div-double/2addr v3, v6

    iput-wide v3, p0, Lwl2;->e:D

    :goto_4
    add-int/lit8 v2, v2, 0x1

    move v3, v5

    goto :goto_3

    :cond_6
    new-instance v0, Lcom/facebook/react/bridge/JSApplicationCausedNativeException;

    iget v1, p0, LDc;->d:I

    const-string v2, "Detected a division by zero in Animated.divide node with Animated ID "

    invoke-static {v1, v2}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/facebook/react/bridge/JSApplicationCausedNativeException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7
    new-instance v0, Lcom/facebook/react/bridge/JSApplicationCausedNativeException;

    iget v1, p0, LDc;->d:I

    const-string v2, "Illegal node ID set as an input for Animated.divide node with Animated ID "

    invoke-static {v1, v2}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/facebook/react/bridge/JSApplicationCausedNativeException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8
    return-void

    :pswitch_2
    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lwl2;->e:D

    iget-object v2, p0, Ll6;->j:[I

    array-length v3, v2

    const/4 v4, 0x0

    move-wide v5, v0

    :goto_5
    if-ge v4, v3, :cond_a

    aget v7, v2, v4

    iget-object v8, p0, Ll6;->i:LL41;

    invoke-virtual {v8, v7}, LL41;->i(I)LDc;

    move-result-object v7

    instance-of v8, v7, Lwl2;

    if-eqz v8, :cond_9

    check-cast v7, Lwl2;

    invoke-virtual {v7}, Lwl2;->f()D

    move-result-wide v7

    add-double/2addr v5, v7

    add-int/lit8 v4, v4, 0x1

    goto :goto_5

    :cond_9
    new-instance v0, Lcom/facebook/react/bridge/JSApplicationCausedNativeException;

    const-string v1, "Illegal node ID set as an input for Animated.Add node"

    invoke-direct {v0, v1}, Lcom/facebook/react/bridge/JSApplicationCausedNativeException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_a
    add-double/2addr v0, v5

    iput-wide v0, p0, Lwl2;->e:D

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
