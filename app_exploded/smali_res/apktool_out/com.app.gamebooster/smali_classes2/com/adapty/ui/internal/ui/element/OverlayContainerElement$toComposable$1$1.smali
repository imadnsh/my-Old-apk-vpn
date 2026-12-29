.class public final Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnX0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1;->invoke(LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final getMainIndex()I
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;->getBackgrounds$adapty_ui_release()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method private static final measure_3p2s80s$alignedConstraints(Lcom/adapty/ui/internal/ui/element/OverlayItem;II)J
    .locals 4

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/OverlayItem;->getContent$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v0

    invoke-interface {v0}, Lcom/adapty/ui/internal/ui/element/UIElement;->getLayoutRelevantProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWidthSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v0

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/OverlayItem;->getContent$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p0

    invoke-interface {p0}, Lcom/adapty/ui/internal/ui/element/UIElement;->getLayoutRelevantProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p0

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object p0

    instance-of v1, v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$FillMax;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move v0, v2

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    if-eqz v1, :cond_2

    move v1, p1

    goto :goto_2

    :cond_2
    move v1, v2

    :goto_2
    const v3, 0x7fffffff

    if-eqz v0, :cond_3

    goto :goto_3

    :cond_3
    move p1, v3

    :goto_3
    instance-of p0, p0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$FillMax;

    if-eqz p0, :cond_4

    move v2, p2

    :cond_4
    if-eqz p0, :cond_5

    goto :goto_4

    :cond_5
    move p2, v3

    :goto_4
    invoke-static {v1, p1, v2, p2}, LtE;->a(IIII)J

    move-result-wide p0

    return-wide p0
.end method

.method private static final measure_3p2s80s$placeAndOffset(Lcom/adapty/ui/internal/ui/element/OverlayItem;IILbJ0;LiX0;)Lkotlin/Pair;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/OverlayItem;",
            "II",
            "LbJ0;",
            "LiX0;",
            ")",
            "Lkotlin/Pair<",
            "Leo1;",
            "Lyx0;",
            ">;"
        }
    .end annotation

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1;->measure_3p2s80s$alignedConstraints(Lcom/adapty/ui/internal/ui/element/OverlayItem;II)J

    move-result-wide v0

    invoke-interface {p4, v0, v1}, LiX0;->P(J)Leo1;

    move-result-object p4

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/OverlayItem;->getAlign$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Align;

    move-result-object p0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toComposeAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Lp7;

    move-result-object v0

    iget p0, p4, Leo1;->a:I

    iget v1, p4, Leo1;->b:I

    int-to-long v2, p0

    const/16 p0, 0x20

    shl-long/2addr v2, p0

    int-to-long v4, v1

    const-wide v6, 0xffffffffL

    and-long/2addr v4, v6

    or-long v1, v2, v4

    int-to-long v3, p1

    shl-long p0, v3, p0

    int-to-long v3, p2

    and-long/2addr v3, v6

    or-long/2addr v3, p0

    move-object v5, p3

    invoke-interface/range {v0 .. v5}, Lp7;->a(JJLbJ0;)J

    move-result-wide p0

    new-instance p2, Lyx0;

    invoke-direct {p2, p0, p1}, Lyx0;-><init>(J)V

    new-instance p0, Lkotlin/Pair;

    invoke-direct {p0, p4, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p0
.end method


# virtual methods
.method public maxIntrinsicHeight(LTy0;Ljava/util/List;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTy0;",
            "Ljava/util/List<",
            "+",
            "LSy0;",
            ">;I)I"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "measurables"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1;->getMainIndex()I

    move-result p1

    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LSy0;

    invoke-interface {p1, p3}, LSy0;->c(I)I

    move-result p1

    return p1
.end method

.method public maxIntrinsicWidth(LTy0;Ljava/util/List;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTy0;",
            "Ljava/util/List<",
            "+",
            "LSy0;",
            ">;I)I"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "measurables"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1;->getMainIndex()I

    move-result p1

    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LSy0;

    invoke-interface {p1, p3}, LSy0;->N(I)I

    move-result p1

    return p1
.end method

.method public measure-3p2s80s(LpX0;Ljava/util/List;J)LoX0;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LpX0;",
            "Ljava/util/List<",
            "+",
            "LiX0;",
            ">;J)",
            "LoX0;"
        }
    .end annotation

    const-string v0, "$this$measure"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "measurables"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v0

    invoke-direct {p0}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1;->getMainIndex()I

    move-result v1

    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LiX0;

    invoke-interface {v1, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object p3

    iget p4, p3, Leo1;->a:I

    iget v1, p3, Leo1;->b:I

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;->getBackgrounds$adapty_ui_release()Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v2, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const/4 v5, 0x0

    move v6, v5

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    const/4 v8, 0x0

    if-eqz v7, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    add-int/lit8 v9, v6, 0x1

    if-ltz v6, :cond_0

    check-cast v7, Lcom/adapty/ui/internal/ui/element/OverlayItem;

    invoke-interface {p2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LiX0;

    invoke-static {v7, p4, v1, v0, v6}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1;->measure_3p2s80s$placeAndOffset(Lcom/adapty/ui/internal/ui/element/OverlayItem;IILbJ0;LiX0;)Lkotlin/Pair;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v6, v9

    goto :goto_0

    :cond_0
    invoke-static {}, LUv2;->p0()V

    throw v8

    :cond_1
    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement;->getOverlays$adapty_ui_release()Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    new-instance v6, Ljava/util/ArrayList;

    invoke-static {v2, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v6, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v7, v5, 0x1

    if-ltz v5, :cond_2

    check-cast v4, Lcom/adapty/ui/internal/ui/element/OverlayItem;

    invoke-direct {p0}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1;->getMainIndex()I

    move-result v9

    add-int/lit8 v9, v9, 0x1

    add-int/2addr v9, v5

    invoke-interface {p2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LiX0;

    invoke-static {v4, p4, v1, v0, v5}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1;->measure_3p2s80s$placeAndOffset(Lcom/adapty/ui/internal/ui/element/OverlayItem;IILbJ0;LiX0;)Lkotlin/Pair;

    move-result-object v4

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v5, v7

    goto :goto_1

    :cond_2
    invoke-static {}, LUv2;->p0()V

    throw v8

    :cond_3
    new-instance p2, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1$measure$1;

    invoke-direct {p2, v3, p3, v6}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1$measure$1;-><init>(Ljava/util/List;Leo1;Ljava/util/List;)V

    sget-object p3, Lt00;->a:Lt00;

    invoke-interface {p1, p4, v1, p3, p2}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public minIntrinsicHeight(LTy0;Ljava/util/List;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTy0;",
            "Ljava/util/List<",
            "+",
            "LSy0;",
            ">;I)I"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "measurables"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1;->getMainIndex()I

    move-result p1

    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LSy0;

    invoke-interface {p1, p3}, LSy0;->E(I)I

    move-result p1

    return p1
.end method

.method public minIntrinsicWidth(LTy0;Ljava/util/List;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTy0;",
            "Ljava/util/List<",
            "+",
            "LSy0;",
            ">;I)I"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "measurables"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/ui/internal/ui/element/OverlayContainerElement$toComposable$1$1;->getMainIndex()I

    move-result p1

    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LSy0;

    invoke-interface {p1, p3}, LSy0;->L(I)I

    move-result p1

    return p1
.end method
