.class final Lcom/adapty/ui/internal/ui/StaticOffsetElement;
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
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u0082\u0008\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u001a\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\u0003H\u00c2\u0003\u00f8\u0001\u0001\u00f8\u0001\u0002\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0019\u0010\u000c\u001a\u00020\u0003H\u00c2\u0003\u00f8\u0001\u0001\u00f8\u0001\u0002\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\tJ\u000f\u0010\r\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J*\u0010\u0015\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001\u00f8\u0001\u0002\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0016H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019H\u00d6\u0001\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u00d6\u0003\u00a2\u0006\u0004\u0008\u001f\u0010 R\u001d\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00f8\u0001\u0000\u00f8\u0001\u0002\u00f8\u0001\u0001\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010!R\u001d\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004\u00f8\u0001\u0000\u00f8\u0001\u0002\u00f8\u0001\u0001\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010!\u0082\u0002\u000f\n\u0002\u0008\u0019\n\u0002\u0008!\n\u0005\u0008\u00a1\u001e0\u0001\u00a8\u0006\""
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/StaticOffsetElement;",
        "Ll11;",
        "Lcom/adapty/ui/internal/ui/StaticOffsetNode;",
        "LGV;",
        "offsetX",
        "offsetY",
        "<init>",
        "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "component1-D9Ej5fM",
        "()F",
        "component1",
        "component2-D9Ej5fM",
        "component2",
        "create",
        "()Lcom/adapty/ui/internal/ui/StaticOffsetNode;",
        "node",
        "LTi2;",
        "update",
        "(Lcom/adapty/ui/internal/ui/StaticOffsetNode;)V",
        "copy-YgX7TsA",
        "(FF)Lcom/adapty/ui/internal/ui/StaticOffsetElement;",
        "copy",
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
        "F",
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
.field private final offsetX:F

.field private final offsetY:F


# direct methods
.method private constructor <init>(FF)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->offsetX:F

    .line 4
    iput p2, p0, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->offsetY:F

    return-void
.end method

.method public synthetic constructor <init>(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adapty/ui/internal/ui/StaticOffsetElement;-><init>(FF)V

    return-void
.end method

.method private final component1-D9Ej5fM()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->offsetX:F

    return v0
.end method

.method private final component2-D9Ej5fM()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->offsetY:F

    return v0
.end method

.method public static synthetic copy-YgX7TsA$default(Lcom/adapty/ui/internal/ui/StaticOffsetElement;FFILjava/lang/Object;)Lcom/adapty/ui/internal/ui/StaticOffsetElement;
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    iget p1, p0, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->offsetX:F

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    iget p2, p0, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->offsetY:F

    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->copy-YgX7TsA(FF)Lcom/adapty/ui/internal/ui/StaticOffsetElement;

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

.method public final copy-YgX7TsA(FF)Lcom/adapty/ui/internal/ui/StaticOffsetElement;
    .locals 2

    new-instance v0, Lcom/adapty/ui/internal/ui/StaticOffsetElement;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p2, v1}, Lcom/adapty/ui/internal/ui/StaticOffsetElement;-><init>(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0
.end method

.method public create()Lcom/adapty/ui/internal/ui/StaticOffsetNode;
    .locals 4

    .line 2
    new-instance v0, Lcom/adapty/ui/internal/ui/StaticOffsetNode;

    iget v1, p0, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->offsetX:F

    iget v2, p0, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->offsetY:F

    const/4 v3, 0x0

    invoke-direct {v0, v1, v2, v3}, Lcom/adapty/ui/internal/ui/StaticOffsetNode;-><init>(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0
.end method

.method public bridge synthetic create()Lg11;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->create()Lcom/adapty/ui/internal/ui/StaticOffsetNode;

    move-result-object v0

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, p1, Lcom/adapty/ui/internal/ui/StaticOffsetElement;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/ui/StaticOffsetElement;

    iget v0, p0, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->offsetX:F

    iget v1, p1, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->offsetX:F

    invoke-static {v0, v1}, LGV;->b(FF)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    iget v0, p0, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->offsetY:F

    iget p1, p1, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->offsetY:F

    invoke-static {v0, p1}, LGV;->b(FF)Z

    move-result p1

    if-nez p1, :cond_3

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_3
    :goto_1
    const/4 p1, 0x1

    return p1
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
    .locals 2

    iget v0, p0, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->offsetX:F

    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->offsetY:F

    invoke-static {v1}, Ljava/lang/Float;->hashCode(F)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public bridge synthetic then(Lh11;)Lh11;
    .locals 0

    invoke-super {p0, p1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p1

    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    iget v0, p0, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->offsetX:F

    invoke-static {v0}, LGV;->c(F)Ljava/lang/String;

    move-result-object v0

    iget v1, p0, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->offsetY:F

    invoke-static {v1}, LGV;->c(F)Ljava/lang/String;

    move-result-object v1

    const-string v2, ", offsetY="

    const-string v3, ")"

    const-string v4, "StaticOffsetElement(offsetX="

    invoke-static {v4, v0, v2, v1, v3}, LLz;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public update(Lcom/adapty/ui/internal/ui/StaticOffsetNode;)V
    .locals 1

    const-string v0, "node"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget v0, p0, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->offsetX:F

    invoke-virtual {p1, v0}, Lcom/adapty/ui/internal/ui/StaticOffsetNode;->setOffsetX-0680j_4(F)V

    .line 3
    iget v0, p0, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->offsetY:F

    invoke-virtual {p1, v0}, Lcom/adapty/ui/internal/ui/StaticOffsetNode;->setOffsetY-0680j_4(F)V

    return-void
.end method

.method public bridge synthetic update(Lg11;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/ui/internal/ui/StaticOffsetNode;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/StaticOffsetElement;->update(Lcom/adapty/ui/internal/ui/StaticOffsetNode;)V

    return-void
.end method
