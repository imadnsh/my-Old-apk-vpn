.class public final Lcom/adapty/ui/internal/ui/element/VStackElement;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/ui/element/UIElement;
.implements Lcom/adapty/ui/internal/ui/element/MultiContainer;


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0011\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B1\u0008\u0000\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ/\u0010\u0014\u001a\u00020\u0010*\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J+\u0010\u0019\u001a\u00020\u0017*\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0012H\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ1\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u001b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR(\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00038\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0004\u0010\u001e\u001a\u0004\u0008\u001f\u0010 \"\u0004\u0008!\u0010\"R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010#\u001a\u0004\u0008$\u0010%R\u001c\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010&\u001a\u0004\u0008\'\u0010(R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010)\u001a\u0004\u0008*\u0010+\u00a8\u0006,"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/VStackElement;",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "Lcom/adapty/ui/internal/ui/element/MultiContainer;",
        "",
        "content",
        "Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;",
        "align",
        "",
        "spacing",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "baseProps",
        "<init>",
        "(Ljava/util/List;Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/element/BaseProps;)V",
        "LbA;",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "",
        "heightBounded",
        "renderContent",
        "(LbA;Lkotlin/jvm/functions/Function1;ZLXB;I)V",
        "element",
        "Lh11;",
        "modifier",
        "fillModifierForFlexibleColumn",
        "(LbA;Lcom/adapty/ui/internal/ui/element/UIElement;Lh11;ZLXB;I)Lh11;",
        "Lkotlin/Function0;",
        "toComposable",
        "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;",
        "Ljava/util/List;",
        "getContent",
        "()Ljava/util/List;",
        "setContent",
        "(Ljava/util/List;)V",
        "Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;",
        "getAlign$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;",
        "Ljava/lang/Float;",
        "getSpacing$adapty_ui_release",
        "()Ljava/lang/Float;",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "getBaseProps",
        "()Lcom/adapty/ui/internal/ui/element/BaseProps;",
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


# static fields
.field public static final $stable:I


# instance fields
.field private final align:Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;

.field private final baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

.field private content:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;"
        }
    .end annotation
.end field

.field private final spacing:Ljava/lang/Float;


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/element/BaseProps;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;",
            "Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;",
            "Ljava/lang/Float;",
            "Lcom/adapty/ui/internal/ui/element/BaseProps;",
            ")V"
        }
    .end annotation

    const-string v0, "content"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "align"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "baseProps"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/VStackElement;->content:Ljava/util/List;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/VStackElement;->align:Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/VStackElement;->spacing:Ljava/lang/Float;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/VStackElement;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-void
.end method

.method public static final synthetic access$fillModifierForFlexibleColumn(Lcom/adapty/ui/internal/ui/element/VStackElement;LbA;Lcom/adapty/ui/internal/ui/element/UIElement;Lh11;ZLXB;I)Lh11;
    .locals 0

    invoke-direct/range {p0 .. p6}, Lcom/adapty/ui/internal/ui/element/VStackElement;->fillModifierForFlexibleColumn(LbA;Lcom/adapty/ui/internal/ui/element/UIElement;Lh11;ZLXB;I)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$renderContent(Lcom/adapty/ui/internal/ui/element/VStackElement;LbA;Lkotlin/jvm/functions/Function1;ZLXB;I)V
    .locals 0

    invoke-direct/range {p0 .. p5}, Lcom/adapty/ui/internal/ui/element/VStackElement;->renderContent(LbA;Lkotlin/jvm/functions/Function1;ZLXB;I)V

    return-void
.end method

.method private final fillModifierForFlexibleColumn(LbA;Lcom/adapty/ui/internal/ui/element/UIElement;Lh11;ZLXB;I)Lh11;
    .locals 2

    check-cast p5, LfC;

    const v0, -0x11a64965

    invoke-virtual {p5, v0}, LfC;->Z(I)V

    shr-int/lit8 p6, p6, 0x3

    and-int/lit8 p6, p6, 0xe

    invoke-interface {p2, p5, p6}, Lcom/adapty/ui/internal/ui/element/UIElement;->layoutRelevantPropsResolved(LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWeight$adapty_ui_release()Ljava/lang/Float;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result p2

    invoke-static {p1, p3, p2}, LbA;->a(LbA;Lh11;F)Lh11;

    move-result-object p3

    goto :goto_1

    :cond_0
    const v0, 0x26c293c5

    invoke-virtual {p5, v0}, LfC;->Z(I)V

    invoke-static {p2, p5, p6}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->fillsColumnMainAxisResolved(Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Z

    move-result p2

    if-eqz p2, :cond_1

    if-eqz p4, :cond_1

    const/4 p2, 0x1

    goto :goto_0

    :cond_1
    move p2, v1

    :goto_0
    invoke-virtual {p5, v1}, LfC;->p(Z)V

    if-eqz p2, :cond_2

    const/high16 p2, 0x3f800000    # 1.0f

    invoke-static {p1, p3, p2}, LbA;->a(LbA;Lh11;F)Lh11;

    move-result-object p3

    :cond_2
    :goto_1
    invoke-virtual {p5, v1}, LfC;->p(Z)V

    return-object p3
.end method

.method private final renderContent(LbA;Lkotlin/jvm/functions/Function1;ZLXB;I)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LbA;",
            "Lkotlin/jvm/functions/Function1;",
            "Z",
            "LXB;",
            "I)V"
        }
    .end annotation

    move/from16 v5, p5

    move-object/from16 v0, p4

    check-cast v0, LfC;

    const v1, -0x5152a27d

    invoke-virtual {v0, v1}, LfC;->a0(I)LfC;

    and-int/lit8 v1, v5, 0xe

    if-nez v1, :cond_1

    invoke-virtual {v0, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v5

    goto :goto_1

    :cond_1
    move v1, v5

    :goto_1
    and-int/lit8 v2, v5, 0x70

    if-nez v2, :cond_3

    invoke-virtual {v0, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v1, v2

    :cond_3
    and-int/lit16 v2, v5, 0x380

    if-nez v2, :cond_5

    invoke-virtual {v0, p3}, LfC;->g(Z)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x100

    goto :goto_3

    :cond_4
    const/16 v2, 0x80

    :goto_3
    or-int/2addr v1, v2

    :cond_5
    and-int/lit16 v2, v5, 0x1c00

    if-nez v2, :cond_7

    invoke-virtual {v0, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    const/16 v2, 0x800

    goto :goto_4

    :cond_6
    const/16 v2, 0x400

    :goto_4
    or-int/2addr v1, v2

    :cond_7
    move v9, v1

    and-int/lit16 v1, v9, 0x16db

    const/16 v2, 0x492

    if-ne v1, v2, :cond_9

    invoke-virtual {v0}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual {v0}, LfC;->R()V

    goto :goto_6

    :cond_9
    :goto_5
    invoke-static {}, Lcom/adapty/ui/internal/ui/attributes/DimSpecKt;->getLocalParentImposesHeight()Ldv1;

    move-result-object v1

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1, v2}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v1

    new-instance v6, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1;

    move-object v7, p0

    move-object v10, p1

    move-object v8, p2

    move v11, p3

    invoke-direct/range {v6 .. v11}, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$1;-><init>(Lcom/adapty/ui/internal/ui/element/VStackElement;Lkotlin/jvm/functions/Function1;ILbA;Z)V

    const v2, -0x75a80f3d

    invoke-static {v0, v2, v6}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v2

    const/16 v3, 0x38

    invoke-static {v1, v2, v0, v3}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    :goto_6
    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v6

    if-nez v6, :cond_a

    return-void

    :cond_a
    new-instance v0, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$2;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/element/VStackElement$renderContent$2;-><init>(Lcom/adapty/ui/internal/ui/element/VStackElement;LbA;Lkotlin/jvm/functions/Function1;ZI)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method


# virtual methods
.method public anyLayoutVariant(Lkotlin/jvm/functions/Function1;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")Z"
        }
    .end annotation

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->anyLayoutVariant(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;)Z

    move-result p1

    return p1
.end method

.method public final getAlign$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/VStackElement;->align:Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;

    return-object v0
.end method

.method public getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/VStackElement;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-object v0
.end method

.method public bridge synthetic getContent()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/VStackElement;->getContent()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public getContent()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/VStackElement;->content:Ljava/util/List;

    return-object v0
.end method

.method public getLayoutRelevantProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->getLayoutRelevantProps(Lcom/adapty/ui/internal/ui/element/UIElement;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v0

    return-object v0
.end method

.method public final getSpacing$adapty_ui_release()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/VStackElement;->spacing:Ljava/lang/Float;

    return-object v0
.end method

.method public layoutRelevantPropsResolved(LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->layoutRelevantPropsResolved(Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setContent(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/VStackElement;->setContent(Ljava/util/List;)V

    return-void
.end method

.method public setContent(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/VStackElement;->content:Ljava/util/List;

    return-void
.end method

.method public toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    const-string v0, "dispatch"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "modifier"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;

    invoke-direct {v0, p0, p2, p1}, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;-><init>(Lcom/adapty/ui/internal/ui/element/VStackElement;Lh11;Lkotlin/jvm/functions/Function1;)V

    new-instance p1, LwB;

    const/4 p2, 0x1

    const v1, 0x3cdc3656

    invoke-direct {p1, v0, p2, v1}, LwB;-><init>(Ljava/lang/Object;ZI)V

    return-object p1
.end method

.method public toComposableInColumn(LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LbA;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->toComposableInColumn(Lcom/adapty/ui/internal/ui/element/UIElement;LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;

    move-result-object p1

    return-object p1
.end method

.method public toComposableInRow(LkK1;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LkK1;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->toComposableInRow(Lcom/adapty/ui/internal/ui/element/UIElement;LkK1;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;

    move-result-object p1

    return-object p1
.end method
