.class public final LlD1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;
.implements LwE0;


# instance fields
.field public a:I

.field public final b:I

.field public final synthetic c:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;


# direct methods
.method public constructor <init>(Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LlD1;->c:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    iget p1, p1, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->c:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, LlD1;->b:I

    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 2

    iget v0, p0, LlD1;->a:I

    iget v1, p0, LlD1;->b:I

    if-gt v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 3

    new-instance v0, LkD1;

    iget v1, p0, LlD1;->a:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, LlD1;->a:I

    sget-object v2, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->d:[LAV0;

    iget-object v2, p0, LlD1;->c:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    invoke-virtual {v2, v1}, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->b(I)I

    move-result v1

    invoke-direct {v0, v2, v1}, LkD1;-><init>(Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;I)V

    return-object v0
.end method

.method public final remove()V
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Operation is not supported for read-only collection"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
