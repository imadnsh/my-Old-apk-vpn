.class final Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;
.super Ll11;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ll11;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0008\u0082\u0008\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\u0008\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000b*\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J$\u0010\u0014\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u0012J\u001a\u0010\u001d\u001a\u00020\u001c2\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u00d6\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u001f\u001a\u0004\u0008 \u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u001f\u001a\u0004\u0008!\u0010\u0012\u00a8\u0006\""
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;",
        "Ll11;",
        "Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;",
        "",
        "naturalWidth",
        "naturalHeight",
        "<init>",
        "(II)V",
        "create",
        "()Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;",
        "node",
        "LTi2;",
        "update",
        "(Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;)V",
        "Lcx0;",
        "inspectableProperties",
        "(Lcx0;)V",
        "component1",
        "()I",
        "component2",
        "copy",
        "(II)Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "I",
        "getNaturalWidth",
        "getNaturalHeight",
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
.field private final naturalHeight:I

.field private final naturalWidth:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalWidth:I

    iput p2, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalHeight:I

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;IIILjava/lang/Object;)Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    iget p1, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalWidth:I

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    iget p2, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalHeight:I

    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->copy(II)Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public bridge synthetic all(Lkotlin/jvm/functions/Function1;)Z
    .locals 0

    invoke-super {p0, p1}, Lf11;->all(Lkotlin/jvm/functions/Function1;)Z

    move-result p1

    return p1
.end method

.method public bridge synthetic any(Lkotlin/jvm/functions/Function1;)Z
    .locals 0

    invoke-super {p0, p1}, Lf11;->any(Lkotlin/jvm/functions/Function1;)Z

    move-result p1

    return p1
.end method

.method public final component1()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalWidth:I

    return v0
.end method

.method public final component2()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalHeight:I

    return v0
.end method

.method public final copy(II)Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;

    invoke-direct {v0, p1, p2}, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;-><init>(II)V

    return-object v0
.end method

.method public create()Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;
    .locals 3

    .line 2
    new-instance v0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalWidth:I

    iget v2, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalHeight:I

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;-><init>(II)V

    return-object v0
.end method

.method public bridge synthetic create()Lg11;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->create()Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;

    move-result-object v0

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalWidth:I

    iget v3, p1, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalWidth:I

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    iget v1, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalHeight:I

    iget p1, p1, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalHeight:I

    if-eq v1, p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public foldIn(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p2, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public foldOut(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p2, p0, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final getNaturalHeight()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalHeight:I

    return v0
.end method

.method public final getNaturalWidth()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalWidth:I

    return v0
.end method

.method public hashCode()I
    .locals 2

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalWidth:I

    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalHeight:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public inspectableProperties(Lcx0;)V
    .locals 2

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "imageIntrinsics"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalWidth:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v1, "naturalWidth"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalHeight:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v1, "naturalHeight"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic then(Lh11;)Lh11;
    .locals 0

    invoke-super {p0, p1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p1

    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalWidth:I

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalHeight:I

    const-string v2, ", naturalHeight="

    const-string v3, ")"

    const-string v4, "ImageIntrinsicsModifier(naturalWidth="

    invoke-static {v0, v4, v1, v2, v3}, LGD0;->g(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public update(Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;)V
    .locals 2

    const-string v0, "node"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;->getNaturalWidth()I

    move-result v0

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalWidth:I

    if-ne v0, v1, :cond_0

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;->getNaturalHeight()I

    move-result v0

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalHeight:I

    if-ne v0, v1, :cond_0

    return-void

    .line 3
    :cond_0
    iget v0, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalWidth:I

    invoke-virtual {p1, v0}, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;->setNaturalWidth(I)V

    .line 4
    iget v0, p0, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->naturalHeight:I

    invoke-virtual {p1, v0}, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;->setNaturalHeight(I)V

    .line 5
    invoke-static {p1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->G()V

    return-void
.end method

.method public bridge synthetic update(Lg11;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;->update(Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;)V

    return-void
.end method
