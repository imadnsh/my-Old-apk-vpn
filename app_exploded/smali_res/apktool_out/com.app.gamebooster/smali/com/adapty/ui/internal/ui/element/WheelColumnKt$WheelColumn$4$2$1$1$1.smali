.class final Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->invoke(LOK0;ILXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $alpha:F

.field final synthetic $angleX:F

.field final synthetic $cylinderScale:F

.field final synthetic $yCompression:F


# direct methods
.method public constructor <init>(FFFF)V
    .locals 0

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1$1$1;->$angleX:F

    iput p2, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1$1$1;->$yCompression:F

    iput p3, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1$1$1;->$cylinderScale:F

    iput p4, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1$1$1;->$alpha:F

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lvi0;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1$1$1;->invoke(Lvi0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Lvi0;)V
    .locals 3

    const-string v0, "$this$graphicsLayer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget v0, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1$1$1;->$angleX:F

    check-cast p1, LBI1;

    invoke-virtual {p1, v0}, LBI1;->m(F)V

    .line 3
    iget-object v0, p1, LBI1;->q:LcR;

    invoke-interface {v0}, LcR;->getDensity()F

    move-result v0

    const/high16 v1, 0x41000000    # 8.0f

    mul-float/2addr v0, v1

    .line 4
    invoke-virtual {p1, v0}, LBI1;->j(F)V

    .line 5
    iget v0, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1$1$1;->$yCompression:F

    invoke-virtual {p1, v0}, LBI1;->y(F)V

    .line 6
    iget v0, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1$1$1;->$cylinderScale:F

    const/high16 v1, 0x3f800000    # 1.0f

    sub-float v0, v1, v0

    const v2, 0x3e19999a    # 0.15f

    mul-float/2addr v0, v2

    sub-float/2addr v1, v0

    invoke-virtual {p1, v1}, LBI1;->o(F)V

    .line 7
    iget v0, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1$1$1;->$alpha:F

    invoke-virtual {p1, v0}, LBI1;->c(F)V

    return-void
.end method
