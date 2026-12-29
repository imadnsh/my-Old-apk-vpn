.class public final Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$modifier$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LlJ0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;-><init>(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0008*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J)\u0010\n\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008\u0008\u0010\tJ#\u0010\u000f\u001a\u00020\r*\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J#\u0010\u0011\u001a\u00020\r*\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0010J#\u0010\u0013\u001a\u00020\r*\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000c2\u0006\u0010\u0012\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0010J#\u0010\u0014\u001a\u00020\r*\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000c2\u0006\u0010\u0012\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0010\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006\u0015"
    }
    d2 = {
        "com/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$modifier$1",
        "LlJ0;",
        "LpX0;",
        "LiX0;",
        "measurable",
        "LqE;",
        "constraints",
        "LoX0;",
        "measure-3p2s80s",
        "(LpX0;LiX0;J)LoX0;",
        "measure",
        "LTy0;",
        "LSy0;",
        "",
        "height",
        "minIntrinsicWidth",
        "(LTy0;LSy0;I)I",
        "maxIntrinsicWidth",
        "width",
        "minIntrinsicHeight",
        "maxIntrinsicHeight",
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
.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$modifier$1;->this$0:Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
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

.method public maxIntrinsicHeight(LTy0;LSy0;I)I
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "measurable"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2, p3}, LSy0;->c(I)I

    move-result p1

    return p1
.end method

.method public maxIntrinsicWidth(LTy0;LSy0;I)I
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "measurable"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2, p3}, LSy0;->N(I)I

    move-result p1

    return p1
.end method

.method public measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 8

    const-string v0, "$this$measure"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "measurable"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const v6, 0x7fffffff

    const/4 v7, 0x7

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-wide v1, p3

    invoke-static/range {v1 .. v7}, LqE;->a(JIIIII)J

    move-result-wide p3

    invoke-interface {p2, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget-object p3, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$modifier$1;->this$0:Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;

    invoke-static {p3}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->access$getIdealBottoms$p(Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;)[F

    move-result-object p3

    if-eqz p3, :cond_5

    array-length p4, p3

    if-nez p4, :cond_0

    const/4 p3, 0x0

    :cond_0
    if-eqz p3, :cond_5

    iget-object p4, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$modifier$1;->this$0:Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;

    invoke-static {v1, v2}, LqE;->g(J)I

    move-result v0

    const v3, 0x7fffffff

    if-ne v0, v3, :cond_1

    invoke-virtual {p4}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->getCap()I

    move-result p3

    goto :goto_1

    :cond_1
    array-length v0, p3

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    if-ge v3, v0, :cond_2

    aget v5, p3, v3

    invoke-static {v1, v2}, LqE;->g(J)I

    move-result v6

    int-to-float v6, v6

    const/high16 v7, 0x3f000000    # 0.5f

    add-float/2addr v6, v7

    cmpg-float v5, v5, v6

    if-gtz v5, :cond_2

    add-int/lit8 v4, v3, 0x1

    move v3, v4

    goto :goto_0

    :cond_2
    const/4 p3, 0x1

    if-ge v4, p3, :cond_3

    move v4, p3

    :cond_3
    invoke-virtual {p4}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->getCap()I

    move-result p3

    if-le v4, p3, :cond_4

    goto :goto_1

    :cond_4
    move p3, v4

    :goto_1
    invoke-virtual {p4}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->getMaxLines()LV31;

    move-result-object v0

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    if-eq p3, v0, :cond_5

    invoke-virtual {p4}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->getMaxLines()LV31;

    move-result-object p4

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-interface {p4, p3}, LV31;->setValue(Ljava/lang/Object;)V

    :cond_5
    iget p3, p2, Leo1;->a:I

    invoke-static {v1, v2}, LqE;->j(J)I

    move-result p4

    invoke-static {v1, v2}, LqE;->h(J)I

    move-result v0

    invoke-static {p3, p4, v0}, Lfk0;->r(III)I

    move-result p3

    iget p4, p2, Leo1;->b:I

    invoke-static {v1, v2}, LqE;->i(J)I

    move-result v0

    invoke-static {v1, v2}, LqE;->g(J)I

    move-result v1

    invoke-static {p4, v0, v1}, Lfk0;->r(III)I

    move-result p4

    new-instance v0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$modifier$1$measure$3;

    invoke-direct {v0, p2}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$modifier$1$measure$3;-><init>(Leo1;)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, p3, p4, p2, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public minIntrinsicHeight(LTy0;LSy0;I)I
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "measurable"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2, p3}, LSy0;->E(I)I

    move-result p1

    return p1
.end method

.method public minIntrinsicWidth(LTy0;LSy0;I)I
    .locals 1

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "measurable"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2, p3}, LSy0;->L(I)I

    move-result p1

    return p1
.end method

.method public bridge synthetic then(Lh11;)Lh11;
    .locals 0

    invoke-super {p0, p1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p1

    return-object p1
.end method
