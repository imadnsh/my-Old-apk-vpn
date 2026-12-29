.class public final LAz;
.super LDc;
.source "SourceFile"


# instance fields
.field public final e:LL41;

.field public final f:Lcom/facebook/react/bridge/ReactApplicationContext;

.field public g:I

.field public h:I

.field public i:I

.field public j:I

.field public k:Lcom/facebook/react/bridge/ReadableMap;

.field public l:Z


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReadableMap;LL41;Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    invoke-direct {p0}, LDc;-><init>()V

    iput-object p2, p0, LAz;->e:LL41;

    iput-object p3, p0, LAz;->f:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {p0, p1}, LAz;->f(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method


# virtual methods
.method public final c()Ljava/lang/String;
    .locals 8

    iget v0, p0, LDc;->d:I

    iget v1, p0, LAz;->g:I

    iget v2, p0, LAz;->h:I

    iget v3, p0, LAz;->i:I

    iget v4, p0, LAz;->j:I

    const-string v5, "]: r: "

    const-string v6, "  g: "

    const-string v7, "ColorAnimatedNode["

    invoke-static {v0, v7, v1, v5, v6}, LGD0;->o(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " b: "

    const-string v5, " a: "

    invoke-static {v2, v3, v1, v5, v0}, LLz;->r(IILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final e()I
    .locals 12

    invoke-virtual {p0}, LAz;->g()V

    iget v0, p0, LAz;->g:I

    iget-object v1, p0, LAz;->e:LL41;

    invoke-virtual {v1, v0}, LL41;->i(I)LDc;

    move-result-object v0

    check-cast v0, Lwl2;

    iget v2, p0, LAz;->h:I

    invoke-virtual {v1, v2}, LL41;->i(I)LDc;

    move-result-object v2

    check-cast v2, Lwl2;

    iget v3, p0, LAz;->i:I

    invoke-virtual {v1, v3}, LL41;->i(I)LDc;

    move-result-object v3

    check-cast v3, Lwl2;

    iget v4, p0, LAz;->j:I

    invoke-virtual {v1, v4}, LL41;->i(I)LDc;

    move-result-object v1

    check-cast v1, Lwl2;

    const-wide/16 v4, 0x0

    if-eqz v0, :cond_0

    iget-wide v6, v0, Lwl2;->e:D

    goto :goto_0

    :cond_0
    move-wide v6, v4

    :goto_0
    if-eqz v2, :cond_1

    iget-wide v8, v2, Lwl2;->e:D

    goto :goto_1

    :cond_1
    move-wide v8, v4

    :goto_1
    if-eqz v3, :cond_2

    iget-wide v2, v3, Lwl2;->e:D

    goto :goto_2

    :cond_2
    move-wide v2, v4

    :goto_2
    if-eqz v1, :cond_3

    iget-wide v4, v1, Lwl2;->e:D

    :cond_3
    const/16 v0, 0xff

    int-to-double v10, v0

    mul-double/2addr v4, v10

    invoke-static {v4, v5}, Lfk0;->k0(D)I

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    const/4 v4, 0x0

    invoke-static {v4, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    shl-int/lit8 v1, v1, 0x18

    invoke-static {v6, v7}, Lfk0;->k0(D)I

    move-result v5

    invoke-static {v0, v5}, Ljava/lang/Math;->min(II)I

    move-result v5

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v5

    shl-int/lit8 v5, v5, 0x10

    or-int/2addr v1, v5

    invoke-static {v8, v9}, Lfk0;->k0(D)I

    move-result v5

    invoke-static {v0, v5}, Ljava/lang/Math;->min(II)I

    move-result v5

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v5

    shl-int/lit8 v5, v5, 0x8

    or-int/2addr v1, v5

    invoke-static {v2, v3}, Lfk0;->k0(D)I

    move-result v2

    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-static {v4, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    or-int/2addr v0, v1

    return v0
.end method

.method public final f(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 1

    const-string v0, "r"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, LAz;->g:I

    const-string v0, "g"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, LAz;->h:I

    const-string v0, "b"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, LAz;->i:I

    const-string v0, "a"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, LAz;->j:I

    const-string v0, "nativeColor"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object p1

    iput-object p1, p0, LAz;->k:Lcom/facebook/react/bridge/ReadableMap;

    const/4 p1, 0x0

    iput-boolean p1, p0, LAz;->l:Z

    invoke-virtual {p0}, LAz;->g()V

    return-void
.end method

.method public final g()V
    .locals 7

    iget-object v0, p0, LAz;->k:Lcom/facebook/react/bridge/ReadableMap;

    if-eqz v0, :cond_7

    iget-boolean v0, p0, LAz;->l:Z

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, LAz;->f:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p0}, Lgw2;->w(LDc;)Landroid/content/Context;

    move-result-object v0

    :goto_0
    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    iget-object v1, p0, LAz;->k:Lcom/facebook/react/bridge/ReadableMap;

    invoke-static {v1, v0}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iget v1, p0, LAz;->g:I

    iget-object v2, p0, LAz;->e:LL41;

    invoke-virtual {v2, v1}, LL41;->i(I)LDc;

    move-result-object v1

    check-cast v1, Lwl2;

    iget v3, p0, LAz;->h:I

    invoke-virtual {v2, v3}, LL41;->i(I)LDc;

    move-result-object v3

    check-cast v3, Lwl2;

    iget v4, p0, LAz;->i:I

    invoke-virtual {v2, v4}, LL41;->i(I)LDc;

    move-result-object v4

    check-cast v4, Lwl2;

    iget v5, p0, LAz;->j:I

    invoke-virtual {v2, v5}, LL41;->i(I)LDc;

    move-result-object v2

    check-cast v2, Lwl2;

    if-eqz v1, :cond_3

    invoke-static {v0}, Landroid/graphics/Color;->red(I)I

    move-result v5

    int-to-double v5, v5

    iput-wide v5, v1, Lwl2;->e:D

    :cond_3
    if-eqz v3, :cond_4

    invoke-static {v0}, Landroid/graphics/Color;->green(I)I

    move-result v1

    int-to-double v5, v1

    iput-wide v5, v3, Lwl2;->e:D

    :cond_4
    if-eqz v4, :cond_5

    invoke-static {v0}, Landroid/graphics/Color;->blue(I)I

    move-result v1

    int-to-double v5, v1

    iput-wide v5, v4, Lwl2;->e:D

    :cond_5
    if-eqz v2, :cond_6

    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    move-result v0

    int-to-double v0, v0

    const-wide v3, 0x406fe00000000000L    # 255.0

    div-double/2addr v0, v3

    iput-wide v0, v2, Lwl2;->e:D

    :cond_6
    const/4 v0, 0x1

    iput-boolean v0, p0, LAz;->l:Z

    :cond_7
    :goto_1
    return-void
.end method
