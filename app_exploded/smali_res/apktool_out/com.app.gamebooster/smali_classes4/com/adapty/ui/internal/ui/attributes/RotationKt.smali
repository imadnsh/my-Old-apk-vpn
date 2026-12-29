.class public final Lcom/adapty/ui/internal/ui/attributes/RotationKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a \u0010\u0008\u001a\u00020\u0007*\u00020\u00062\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0001H\u0000\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/attributes/Rotation;",
        "LbJ0;",
        "layoutDirection",
        "",
        "degreesIn",
        "(Lcom/adapty/ui/internal/ui/attributes/Rotation;LbJ0;)F",
        "Lcom/adapty/ui/internal/ui/attributes/Point;",
        "LGd2;",
        "asTransformOrigin",
        "(Lcom/adapty/ui/internal/ui/attributes/Point;LbJ0;)J",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final asTransformOrigin(Lcom/adapty/ui/internal/ui/attributes/Point;LbJ0;)J
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "layoutDirection"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/Point;->Companion:Lcom/adapty/ui/internal/ui/attributes/Point$Companion;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Point$Companion;->getNormalizedCenter()Lcom/adapty/ui/internal/ui/attributes/Point;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/adapty/ui/internal/ui/attributes/Point;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget p0, LGd2;->c:I

    sget-wide p0, LGd2;->b:J

    return-wide p0

    :cond_0
    sget-object v0, LbJ0;->b:LbJ0;

    if-ne p1, v0, :cond_1

    const/high16 p1, 0x3f800000    # 1.0f

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/Point;->getX()F

    move-result v0

    sub-float/2addr p1, v0

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/Point;->getY()F

    move-result p0

    invoke-static {p1, p0}, Luh0;->e(FF)J

    move-result-wide p0

    return-wide p0

    :cond_1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/Point;->getX()F

    move-result p1

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/Point;->getY()F

    move-result p0

    invoke-static {p1, p0}, Luh0;->e(FF)J

    move-result-wide p0

    return-wide p0
.end method

.method public static synthetic asTransformOrigin$default(Lcom/adapty/ui/internal/ui/attributes/Point;LbJ0;ILjava/lang/Object;)J
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    sget-object p1, LbJ0;->a:LbJ0;

    :cond_0
    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/attributes/RotationKt;->asTransformOrigin(Lcom/adapty/ui/internal/ui/attributes/Point;LbJ0;)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final degreesIn(Lcom/adapty/ui/internal/ui/attributes/Rotation;LbJ0;)F
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "layoutDirection"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LbJ0;->b:LbJ0;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/Rotation;->getDegrees()F

    move-result p0

    if-ne p1, v0, :cond_0

    neg-float p0, p0

    :cond_0
    return p0
.end method
