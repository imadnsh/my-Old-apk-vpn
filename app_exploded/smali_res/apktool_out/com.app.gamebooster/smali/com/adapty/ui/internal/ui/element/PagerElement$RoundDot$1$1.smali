.class final Lcom/adapty/ui/internal/ui/element/PagerElement$RoundDot$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/PagerElement;->RoundDot(Lcom/adapty/ui/internal/ui/attributes/ComposeFill;Lh11;LXB;I)V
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
.field final synthetic $fill:Lcom/adapty/ui/internal/ui/attributes/ComposeFill;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/attributes/ComposeFill;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$RoundDot$1$1;->$fill:Lcom/adapty/ui/internal/ui/attributes/ComposeFill;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LIW;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/PagerElement$RoundDot$1$1;->invoke(LIW;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LIW;)V
    .locals 9

    const-string v0, "$this$Canvas"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$RoundDot$1$1;->$fill:Lcom/adapty/ui/internal/ui/attributes/ComposeFill;

    .line 3
    instance-of v3, v2, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;

    if-eqz v3, :cond_0

    check-cast v2, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;->getColor-0d7_KjU()J

    move-result-wide v2

    const/4 v7, 0x0

    const/16 v8, 0x7e

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    move-object v1, p1

    invoke-static/range {v1 .. v8}, LIW;->g(LIW;JFJII)V

    return-void

    .line 4
    :cond_0
    instance-of v1, v2, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;

    if-eqz v1, :cond_1

    check-cast v2, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;->getShader()LRq;

    move-result-object v2

    .line 5
    invoke-interface {p1}, LIW;->b()J

    move-result-wide v3

    invoke-static {v3, v4}, LoV1;->c(J)F

    move-result v1

    const/high16 v3, 0x40000000    # 2.0f

    div-float v3, v1, v3

    .line 6
    invoke-interface {p1}, LIW;->k0()J

    move-result-wide v4

    .line 7
    sget-object v6, LG70;->a:LG70;

    move-object v1, p1

    .line 8
    invoke-interface/range {v1 .. v6}, LIW;->H(LRq;FJLJW;)V

    return-void

    .line 9
    :cond_1
    sget-wide v2, Lzz;->g:J

    const/4 v7, 0x0

    const/16 v8, 0x7e

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    move-object v1, p1

    .line 10
    invoke-static/range {v1 .. v8}, LIW;->g(LIW;JFJII)V

    return-void
.end method
