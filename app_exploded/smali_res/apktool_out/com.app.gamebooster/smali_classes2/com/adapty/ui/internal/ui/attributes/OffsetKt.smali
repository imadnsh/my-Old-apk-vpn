.class public final Lcom/adapty/ui/internal/ui/attributes/OffsetKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/attributes/Offset;",
        "Lcom/adapty/ui/internal/ui/attributes/DpOffset;",
        "asDpOffset",
        "(Lcom/adapty/ui/internal/ui/attributes/Offset;LXB;I)Lcom/adapty/ui/internal/ui/attributes/DpOffset;",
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
.method public static final asDpOffset(Lcom/adapty/ui/internal/ui/attributes/Offset;LXB;I)Lcom/adapty/ui/internal/ui/attributes/DpOffset;
    .locals 3

    const-string p2, "<this>"

    invoke-static {p0, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LfC;

    const p2, -0x30309fc0

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    new-instance p2, Lcom/adapty/ui/internal/ui/attributes/DpOffset;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/Offset;->getY()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v0

    sget-object v1, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->Y:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    const/16 v2, 0x30

    invoke-static {v0, v1, p1, v2}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result v0

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/Offset;->getX()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object p0

    sget-object v1, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->X:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-static {p0, v1, p1, v2}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result p0

    invoke-direct {p2, v0, p0}, Lcom/adapty/ui/internal/ui/attributes/DpOffset;-><init>(FF)V

    const/4 p0, 0x0

    invoke-virtual {p1, p0}, LfC;->p(Z)V

    return-object p2
.end method
