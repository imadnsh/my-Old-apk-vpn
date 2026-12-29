.class final Lcom/adapty/ui/internal/ui/ClipToShapeElement;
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
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u0082\u0008\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003H\u00c2\u0003\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u00d6\u0003\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u001c\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/ClipToShapeElement;",
        "Ll11;",
        "Lcom/adapty/ui/internal/ui/ClipToShapeNode;",
        "LAS1;",
        "shape",
        "<init>",
        "(LAS1;)V",
        "component1",
        "()LAS1;",
        "create",
        "()Lcom/adapty/ui/internal/ui/ClipToShapeNode;",
        "node",
        "LTi2;",
        "update",
        "(Lcom/adapty/ui/internal/ui/ClipToShapeNode;)V",
        "copy",
        "(LAS1;)Lcom/adapty/ui/internal/ui/ClipToShapeElement;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "LAS1;",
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
.field private final shape:LAS1;


# direct methods
.method public constructor <init>(LAS1;)V
    .locals 1

    const-string v0, "shape"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ClipToShapeElement;->shape:LAS1;

    return-void
.end method

.method private final component1()LAS1;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/ClipToShapeElement;->shape:LAS1;

    return-object v0
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/ui/ClipToShapeElement;LAS1;ILjava/lang/Object;)Lcom/adapty/ui/internal/ui/ClipToShapeElement;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/ClipToShapeElement;->shape:LAS1;

    :cond_0
    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/ClipToShapeElement;->copy(LAS1;)Lcom/adapty/ui/internal/ui/ClipToShapeElement;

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

.method public final copy(LAS1;)Lcom/adapty/ui/internal/ui/ClipToShapeElement;
    .locals 1

    const-string v0, "shape"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/ui/ClipToShapeElement;

    invoke-direct {v0, p1}, Lcom/adapty/ui/internal/ui/ClipToShapeElement;-><init>(LAS1;)V

    return-object v0
.end method

.method public create()Lcom/adapty/ui/internal/ui/ClipToShapeNode;
    .locals 2

    .line 2
    new-instance v0, Lcom/adapty/ui/internal/ui/ClipToShapeNode;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/ClipToShapeElement;->shape:LAS1;

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/ui/ClipToShapeNode;-><init>(LAS1;)V

    return-object v0
.end method

.method public bridge synthetic create()Lg11;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/ClipToShapeElement;->create()Lcom/adapty/ui/internal/ui/ClipToShapeNode;

    move-result-object v0

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/ui/ClipToShapeElement;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/ui/ClipToShapeElement;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/ClipToShapeElement;->shape:LAS1;

    iget-object p1, p1, Lcom/adapty/ui/internal/ui/ClipToShapeElement;->shape:LAS1;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    return v2

    :cond_2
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

.method public hashCode()I
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/ClipToShapeElement;->shape:LAS1;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public bridge synthetic then(Lh11;)Lh11;
    .locals 0

    invoke-super {p0, p1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p1

    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/ClipToShapeElement;->shape:LAS1;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "ClipToShapeElement(shape="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public update(Lcom/adapty/ui/internal/ui/ClipToShapeNode;)V
    .locals 1

    const-string v0, "node"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/ClipToShapeElement;->shape:LAS1;

    invoke-virtual {p1, v0}, Lcom/adapty/ui/internal/ui/ClipToShapeNode;->setShape(LAS1;)V

    return-void
.end method

.method public bridge synthetic update(Lg11;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/ui/internal/ui/ClipToShapeNode;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/ClipToShapeElement;->update(Lcom/adapty/ui/internal/ui/ClipToShapeNode;)V

    return-void
.end method
