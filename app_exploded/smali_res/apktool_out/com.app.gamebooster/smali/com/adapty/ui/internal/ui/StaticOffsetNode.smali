.class final Lcom/adapty/ui/internal/ui/StaticOffsetNode;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LnJ0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001a\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J)\u0010\u0010\u001a\u00020\r*\u00020\u00082\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR+\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0004\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015R+\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u0011\u001a\u0004\u0008\u0016\u0010\u0013\"\u0004\u0008\u0017\u0010\u0015\u0082\u0002\u000f\n\u0002\u0008\u0019\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008!\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/StaticOffsetNode;",
        "Lg11;",
        "LnJ0;",
        "LGV;",
        "offsetX",
        "offsetY",
        "<init>",
        "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "LpX0;",
        "LiX0;",
        "measurable",
        "LqE;",
        "constraints",
        "LoX0;",
        "measure-3p2s80s",
        "(LpX0;LiX0;J)LoX0;",
        "measure",
        "F",
        "getOffsetX-D9Ej5fM",
        "()F",
        "setOffsetX-0680j_4",
        "(F)V",
        "getOffsetY-D9Ej5fM",
        "setOffsetY-0680j_4",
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
.field private offsetX:F

.field private offsetY:F


# direct methods
.method private constructor <init>(FF)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lg11;-><init>()V

    .line 3
    iput p1, p0, Lcom/adapty/ui/internal/ui/StaticOffsetNode;->offsetX:F

    .line 4
    iput p2, p0, Lcom/adapty/ui/internal/ui/StaticOffsetNode;->offsetY:F

    return-void
.end method

.method public synthetic constructor <init>(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adapty/ui/internal/ui/StaticOffsetNode;-><init>(FF)V

    return-void
.end method


# virtual methods
.method public final getOffsetX-D9Ej5fM()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/StaticOffsetNode;->offsetX:F

    return v0
.end method

.method public final getOffsetY-D9Ej5fM()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/StaticOffsetNode;->offsetY:F

    return v0
.end method

.method public bridge synthetic maxIntrinsicHeight(LTy0;LSy0;I)I
    .locals 0

    invoke-super {p0, p1, p2, p3}, LnJ0;->maxIntrinsicHeight(LTy0;LSy0;I)I

    move-result p1

    return p1
.end method

.method public bridge synthetic maxIntrinsicWidth(LTy0;LSy0;I)I
    .locals 0

    invoke-super {p0, p1, p2, p3}, LnJ0;->maxIntrinsicWidth(LTy0;LSy0;I)I

    move-result p1

    return p1
.end method

.method public measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 3

    const-string v0, "$this$measure"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "measurable"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget p3, p0, Lcom/adapty/ui/internal/ui/StaticOffsetNode;->offsetX:F

    invoke-interface {p1, p3}, LcR;->G(F)I

    move-result p3

    iget p4, p0, Lcom/adapty/ui/internal/ui/StaticOffsetNode;->offsetY:F

    invoke-interface {p1, p4}, LcR;->G(F)I

    move-result p4

    iget v0, p2, Leo1;->a:I

    iget v1, p2, Leo1;->b:I

    new-instance v2, Lcom/adapty/ui/internal/ui/StaticOffsetNode$measure$1;

    invoke-direct {v2, p2, p3, p4}, Lcom/adapty/ui/internal/ui/StaticOffsetNode$measure$1;-><init>(Leo1;II)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, v0, v1, p2, v2}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic minIntrinsicHeight(LTy0;LSy0;I)I
    .locals 0

    invoke-super {p0, p1, p2, p3}, LnJ0;->minIntrinsicHeight(LTy0;LSy0;I)I

    move-result p1

    return p1
.end method

.method public bridge synthetic minIntrinsicWidth(LTy0;LSy0;I)I
    .locals 0

    invoke-super {p0, p1, p2, p3}, LnJ0;->minIntrinsicWidth(LTy0;LSy0;I)I

    move-result p1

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

.method public final setOffsetX-0680j_4(F)V
    .locals 0

    iput p1, p0, Lcom/adapty/ui/internal/ui/StaticOffsetNode;->offsetX:F

    return-void
.end method

.method public final setOffsetY-0680j_4(F)V
    .locals 0

    iput p1, p0, Lcom/adapty/ui/internal/ui/StaticOffsetNode;->offsetY:F

    return-void
.end method
