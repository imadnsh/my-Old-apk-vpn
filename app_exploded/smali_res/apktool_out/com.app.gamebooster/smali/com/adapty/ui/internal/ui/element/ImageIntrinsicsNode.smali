.class final Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LnJ0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J)\u0010\u0010\u001a\u00020\r*\u00020\u00082\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u0003*\u00020\u00112\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u0003*\u00020\u00112\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0015J#\u0010\u0018\u001a\u00020\u0003*\u00020\u00112\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0015J#\u0010\u0019\u001a\u00020\u0003*\u00020\u00112\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0004\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001c\"\u0004\u0008\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u001a\u001a\u0004\u0008\u001f\u0010\u001c\"\u0004\u0008 \u0010\u001e\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006!"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;",
        "Lg11;",
        "LnJ0;",
        "",
        "naturalWidth",
        "naturalHeight",
        "<init>",
        "(II)V",
        "LpX0;",
        "LiX0;",
        "measurable",
        "LqE;",
        "constraints",
        "LoX0;",
        "measure-3p2s80s",
        "(LpX0;LiX0;J)LoX0;",
        "measure",
        "LTy0;",
        "LSy0;",
        "width",
        "minIntrinsicHeight",
        "(LTy0;LSy0;I)I",
        "maxIntrinsicHeight",
        "height",
        "minIntrinsicWidth",
        "maxIntrinsicWidth",
        "I",
        "getNaturalWidth",
        "()I",
        "setNaturalWidth",
        "(I)V",
        "getNaturalHeight",
        "setNaturalHeight",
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


# instance fields
.field private naturalHeight:I

.field private naturalWidth:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    invoke-direct {p0}, Lg11;-><init>()V

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;->naturalWidth:I

    iput p2, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;->naturalHeight:I

    return-void
.end method


# virtual methods
.method public final getNaturalHeight()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;->naturalHeight:I

    return v0
.end method

.method public final getNaturalWidth()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;->naturalWidth:I

    return v0
.end method

.method public maxIntrinsicHeight(LTy0;LSy0;I)I
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "measurable"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;->minIntrinsicHeight(LTy0;LSy0;I)I

    move-result p1

    return p1
.end method

.method public maxIntrinsicWidth(LTy0;LSy0;I)I
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "measurable"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;->minIntrinsicWidth(LTy0;LSy0;I)I

    move-result p1

    return p1
.end method

.method public measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 1

    const-string v0, "$this$measure"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "measurable"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget p3, p2, Leo1;->a:I

    iget p4, p2, Leo1;->b:I

    new-instance v0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode$measure$1;

    invoke-direct {v0, p2}, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode$measure$1;-><init>(Leo1;)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, p3, p4, p2, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public minIntrinsicHeight(LTy0;LSy0;I)I
    .locals 2

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "measurable"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget p1, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;->naturalWidth:I

    if-lez p1, :cond_1

    iget p2, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;->naturalHeight:I

    if-gtz p2, :cond_0

    goto :goto_0

    :cond_0
    int-to-long v0, p3

    int-to-long p2, p2

    mul-long/2addr v0, p2

    int-to-long p1, p1

    div-long/2addr v0, p1

    long-to-int p1, v0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public minIntrinsicWidth(LTy0;LSy0;I)I
    .locals 4

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "measurable"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget p1, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;->naturalWidth:I

    if-lez p1, :cond_1

    iget p2, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;->naturalHeight:I

    if-gtz p2, :cond_0

    goto :goto_0

    :cond_0
    int-to-long v0, p3

    int-to-long v2, p1

    mul-long/2addr v0, v2

    int-to-long p1, p2

    div-long/2addr v0, p1

    long-to-int p1, v0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public bridge synthetic onDensityChange()V
    .locals 0

    return-void
.end method

.method public bridge synthetic onLayoutDirectionChange()V
    .locals 0

    return-void
.end method

.method public final setNaturalHeight(I)V
    .locals 0

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;->naturalHeight:I

    return-void
.end method

.method public final setNaturalWidth(I)V
    .locals 0

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;->naturalWidth:I

    return-void
.end method
