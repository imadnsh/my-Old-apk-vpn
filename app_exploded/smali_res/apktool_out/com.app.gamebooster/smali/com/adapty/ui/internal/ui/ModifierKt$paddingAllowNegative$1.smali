.class final Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/ModifierKt;->paddingAllowNegative-qDBjuR0(Lh11;FFFF)Lh11;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "LHe0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0008\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n\u00a2\u0006\u0004\u0008\u0006\u0010\u0007"
    }
    d2 = {
        "LpX0;",
        "LiX0;",
        "measurable",
        "LqE;",
        "constraints",
        "LoX0;",
        "invoke-3p2s80s",
        "(LpX0;LiX0;J)LoX0;",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $bottom:F

.field final synthetic $end:F

.field final synthetic $start:F

.field final synthetic $top:F


# direct methods
.method public constructor <init>(FFFF)V
    .locals 0

    iput p1, p0, Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1;->$start:F

    iput p2, p0, Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1;->$top:F

    iput p3, p0, Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1;->$end:F

    iput p4, p0, Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1;->$bottom:F

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, LpX0;

    check-cast p2, LiX0;

    check-cast p3, LqE;

    iget-wide v0, p3, LqE;->a:J

    invoke-virtual {p0, p1, p2, v0, v1}, Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1;->invoke-3p2s80s(LpX0;LiX0;J)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public final invoke-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 6

    const-string v0, "$this$layout"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "measurable"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1;->$start:F

    invoke-interface {p1, v0}, LcR;->G(F)I

    move-result v0

    iget v1, p0, Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1;->$top:F

    invoke-interface {p1, v1}, LcR;->G(F)I

    move-result v1

    iget v2, p0, Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1;->$end:F

    invoke-interface {p1, v2}, LcR;->G(F)I

    move-result v2

    iget v3, p0, Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1;->$bottom:F

    invoke-interface {p1, v3}, LcR;->G(F)I

    move-result v3

    add-int/2addr v2, v0

    add-int/2addr v3, v1

    neg-int v4, v2

    neg-int v5, v3

    invoke-static {v4, v5, p3, p4}, LtE;->i(IIJ)J

    move-result-wide v4

    invoke-interface {p2, v4, v5}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget v4, p2, Leo1;->a:I

    add-int/2addr v4, v2

    invoke-static {v4, p3, p4}, LtE;->g(IJ)I

    move-result v2

    iget v4, p2, Leo1;->b:I

    add-int/2addr v4, v3

    invoke-static {v4, p3, p4}, LtE;->f(IJ)I

    move-result p3

    new-instance p4, Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1$1;

    invoke-direct {p4, p2, v0, v1}, Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1$1;-><init>(Leo1;II)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, v2, p3, p2, p4}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method
