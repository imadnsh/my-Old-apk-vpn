.class public abstract Lwp2;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(BIZ)B
    .locals 1

    const/4 v0, 0x1

    if-eqz p2, :cond_0

    shl-int p1, v0, p1

    or-int/2addr p0, p1

    :goto_0
    int-to-byte p0, p0

    return p0

    :cond_0
    shl-int p1, v0, p1

    or-int/2addr p0, p1

    xor-int/2addr p0, p1

    goto :goto_0
.end method

.method public static b(J[BII)V
    .locals 5

    sget-object v0, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    const/4 v1, 0x0

    :goto_0
    sub-int v2, p4, p3

    if-gt v1, v2, :cond_1

    const-wide/16 v3, 0x100

    rem-long v3, p0, v3

    long-to-int v3, v3

    int-to-byte v3, v3

    sget-object v4, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    sub-int v4, v1, p3

    sub-int/2addr v2, v4

    goto :goto_1

    :cond_0
    add-int v2, v1, p3

    :goto_1
    aput-byte v3, p2, v2

    const/16 v2, 0x8

    shr-long/2addr p0, v2

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static final c(Landroid/graphics/Rect;)Lcom/facebook/react/bridge/WritableMap;
    .locals 4

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    iget v1, p0, Landroid/graphics/Rect;->left:I

    int-to-float v1, v1

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    float-to-double v1, v1

    const-string v3, "x"

    invoke-interface {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v1, p0, Landroid/graphics/Rect;->top:I

    int-to-float v1, v1

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    float-to-double v1, v1

    const-string/jumbo v3, "y"

    invoke-interface {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    move-result v1

    int-to-float v1, v1

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    float-to-double v1, v1

    const-string v3, "width"

    invoke-interface {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    move-result p0

    int-to-float p0, p0

    invoke-static {p0}, Lth0;->W(F)F

    move-result p0

    float-to-double v1, p0

    const-string p0, "height"

    invoke-interface {v0, p0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    return-object v0
.end method

.method public static d(I[BI)J
    .locals 6

    sget-object v0, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    :goto_0
    sub-int v4, p2, p0

    if-gt v3, v4, :cond_1

    const/16 v5, 0x8

    shl-long/2addr v1, v5

    sget-object v5, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    add-int v4, v3, p0

    aget-byte v4, p1, v4

    :goto_1
    and-int/lit16 v4, v4, 0xff

    int-to-long v4, v4

    goto :goto_2

    :cond_0
    sub-int v5, v3, p0

    sub-int/2addr v4, v5

    aget-byte v4, p1, v4

    goto :goto_1

    :goto_2
    add-long/2addr v1, v4

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    return-wide v1
.end method
