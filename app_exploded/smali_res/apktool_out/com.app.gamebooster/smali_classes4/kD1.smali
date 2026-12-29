.class public final LkD1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LBV0;


# instance fields
.field public final a:I

.field public final synthetic b:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;


# direct methods
.method public constructor <init>(Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LkD1;->b:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    iput p2, p0, LkD1;->a:I

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    sget-object v0, LAV0;->f:LAV0;

    invoke-virtual {p0, v0}, LkD1;->g(LAV0;)V

    iget v0, p0, LkD1;->a:I

    add-int/lit8 v0, v0, 0x4

    iget-object v1, p0, LkD1;->b:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    iget-object v1, v1, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->a:Ljava/nio/ByteBuffer;

    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->getLong(I)J

    move-result-wide v0

    return-wide v0
.end method

.method public final b()D
    .locals 2

    sget-object v0, LAV0;->c:LAV0;

    invoke-virtual {p0, v0}, LkD1;->g(LAV0;)V

    iget v0, p0, LkD1;->a:I

    add-int/lit8 v0, v0, 0x4

    iget-object v1, p0, LkD1;->b:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    iget-object v1, v1, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->a:Ljava/nio/ByteBuffer;

    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->getDouble(I)D

    move-result-wide v0

    return-wide v0
.end method

.method public final c()Ljava/lang/String;
    .locals 2

    sget-object v0, LAV0;->d:LAV0;

    invoke-virtual {p0, v0}, LkD1;->g(LAV0;)V

    iget v0, p0, LkD1;->a:I

    add-int/lit8 v0, v0, 0x4

    sget-object v1, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->d:[LAV0;

    iget-object v1, p0, LkD1;->b:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    invoke-virtual {v1, v0}, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->j(I)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final d()I
    .locals 2

    sget-object v0, LAV0;->b:LAV0;

    invoke-virtual {p0, v0}, LkD1;->g(LAV0;)V

    iget v0, p0, LkD1;->a:I

    add-int/lit8 v0, v0, 0x4

    iget-object v1, p0, LkD1;->b:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    iget-object v1, v1, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->a:Ljava/nio/ByteBuffer;

    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v0

    return v0
.end method

.method public final e()LCV0;
    .locals 2

    sget-object v0, LAV0;->e:LAV0;

    invoke-virtual {p0, v0}, LkD1;->g(LAV0;)V

    iget v0, p0, LkD1;->a:I

    add-int/lit8 v0, v0, 0x4

    sget-object v1, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->d:[LAV0;

    iget-object v1, p0, LkD1;->b:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    invoke-virtual {v1, v0}, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->f(I)Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    move-result-object v0

    return-object v0
.end method

.method public final f()Z
    .locals 2

    sget-object v0, LAV0;->a:LAV0;

    invoke-virtual {p0, v0}, LkD1;->g(LAV0;)V

    iget v0, p0, LkD1;->a:I

    add-int/lit8 v0, v0, 0x4

    sget-object v1, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->d:[LAV0;

    iget-object v1, p0, LkD1;->b:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    iget-object v1, v1, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->a:Ljava/nio/ByteBuffer;

    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final g(LAV0;)V
    .locals 4

    invoke-virtual {p0}, LkD1;->getType()LAV0;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, LkD1;->getKey()I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Expected "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " for key: "

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " found "

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " instead."

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final getKey()I
    .locals 2

    iget v0, p0, LkD1;->a:I

    iget-object v1, p0, LkD1;->b:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    iget-object v1, v1, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->a:Ljava/nio/ByteBuffer;

    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->getShort(I)S

    move-result v0

    const v1, 0xffff

    and-int/2addr v0, v1

    return v0
.end method

.method public final getType()LAV0;
    .locals 4

    iget-object v0, p0, LkD1;->b:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    iget-object v0, v0, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->a:Ljava/nio/ByteBuffer;

    sget-object v1, LZI;->f:LIA1;

    check-cast v1, LJA1;

    invoke-virtual {v1}, LJA1;->enableAndroidTextMeasurementOptimizations()Z

    move-result v1

    const v2, 0xffff

    iget v3, p0, LkD1;->a:I

    if-eqz v1, :cond_0

    sget-object v1, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->d:[LAV0;

    add-int/lit8 v3, v3, 0x2

    invoke-virtual {v0, v3}, Ljava/nio/ByteBuffer;->getShort(I)S

    move-result v0

    and-int/2addr v0, v2

    aget-object v0, v1, v0

    return-object v0

    :cond_0
    invoke-static {}, LAV0;->values()[LAV0;

    move-result-object v1

    add-int/lit8 v3, v3, 0x2

    invoke-virtual {v0, v3}, Ljava/nio/ByteBuffer;->getShort(I)S

    move-result v0

    and-int/2addr v0, v2

    aget-object v0, v1, v0

    return-object v0
.end method
