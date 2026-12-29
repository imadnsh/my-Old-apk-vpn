.class final Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->invoke(LXB;I)V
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
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $thumbColor:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    iput-wide p1, p0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1$2;->$thumbColor:J

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LbW1;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1$2;->invoke(LbW1;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LbW1;LXB;I)V
    .locals 3

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 p1, p3, 0x51

    const/16 p3, 0x10

    if-ne p1, p3, :cond_1

    .line 2
    move-object p1, p2

    check-cast p1, LfC;

    invoke-virtual {p1}, LfC;->A()Z

    move-result p3

    if-nez p3, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p1}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    sget-object p1, Le11;->a:Le11;

    .line 5
    invoke-static {}, Lcom/adapty/ui/internal/ui/element/SliderElementKt;->access$getThumbSize$p()F

    move-result p3

    invoke-static {p1, p3}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object p1

    .line 6
    invoke-static {}, Lcom/adapty/ui/internal/ui/element/SliderElementKt;->access$getThumbElevation$p()F

    move-result p3

    .line 7
    sget-object v0, LTJ1;->a:LSJ1;

    .line 8
    invoke-static {p1, p3, v0}, LIK1;->w0(Lh11;FLAS1;)Lh11;

    move-result-object p1

    .line 9
    iget-wide v1, p0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1$2;->$thumbColor:J

    invoke-static {p1, v1, v2, v0}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object p1

    const/4 p3, 0x0

    .line 10
    invoke-static {p1, p2, p3}, Lbq;->a(Lh11;LXB;I)V

    return-void
.end method
