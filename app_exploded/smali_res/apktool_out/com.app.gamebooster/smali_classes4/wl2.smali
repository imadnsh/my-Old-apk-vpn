.class public Lwl2;
.super LDc;
.source "SourceFile"


# instance fields
.field public e:D

.field public f:D

.field public g:Lw41;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2

    invoke-direct {p0}, LDc;-><init>()V

    if-eqz p1, :cond_0

    const-string v0, "value"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    goto :goto_0

    :cond_0
    const-wide/high16 v0, 0x7ff8000000000000L    # Double.NaN

    :goto_0
    iput-wide v0, p0, Lwl2;->e:D

    if-eqz p1, :cond_1

    const-string v0, "offset"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    goto :goto_1

    :cond_1
    const-wide/16 v0, 0x0

    :goto_1
    iput-wide v0, p0, Lwl2;->f:D

    return-void
.end method


# virtual methods
.method public c()Ljava/lang/String;
    .locals 7

    iget v0, p0, LDc;->d:I

    iget-wide v1, p0, Lwl2;->e:D

    iget-wide v3, p0, Lwl2;->f:D

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "ValueAnimatedNode["

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "]: value: "

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v0, " offset: "

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public e()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final f()D
    .locals 4

    iget-wide v0, p0, Lwl2;->f:D

    iget-wide v2, p0, Lwl2;->e:D

    add-double/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Double;->isNaN(D)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LDc;->d()V

    :cond_0
    iget-wide v0, p0, Lwl2;->f:D

    iget-wide v2, p0, Lwl2;->e:D

    add-double/2addr v0, v2

    return-wide v0
.end method
