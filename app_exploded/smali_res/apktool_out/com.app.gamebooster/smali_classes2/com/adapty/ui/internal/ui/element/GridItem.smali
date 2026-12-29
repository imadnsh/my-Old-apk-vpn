.class public final Lcom/adapty/ui/internal/ui/element/GridItem;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/ui/element/UIElement;
.implements Lcom/adapty/ui/internal/ui/element/SingleContainer;


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B3\u0008\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0001\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ-\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u0011H\u0003\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J1\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u00112\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00120\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ5\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u0011*\u00020\u001c2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00120\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ5\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00120\u0011*\u00020\u001f2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00120\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008 \u0010!R\"\u0010\u0007\u001a\u00020\u00018\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010\"\u001a\u0004\u0008#\u0010$\"\u0004\u0008%\u0010&R\u001a\u0010\t\u001a\u00020\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\'\u001a\u0004\u0008(\u0010)R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010*\u001a\u0004\u0008+\u0010,\u00a8\u0006-"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/GridItem;",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "Lcom/adapty/ui/internal/ui/element/SingleContainer;",
        "Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;",
        "dimAxis",
        "Lcom/adapty/ui/internal/ui/attributes/DimSpec;",
        "sideSpec",
        "content",
        "Lcom/adapty/ui/internal/ui/attributes/Align;",
        "align",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "baseProps",
        "<init>",
        "(Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/element/UIElement;Lcom/adapty/ui/internal/ui/attributes/Align;Lcom/adapty/ui/internal/ui/element/BaseProps;)V",
        "",
        "horizontal",
        "vertical",
        "Lkotlin/Function0;",
        "LTi2;",
        "provideOverflowAnchors",
        "(ZZLkotlin/jvm/functions/Function2;LXB;I)V",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "dispatch",
        "Lh11;",
        "modifier",
        "toComposable",
        "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;",
        "LbA;",
        "toComposableInColumn",
        "(LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;",
        "LkK1;",
        "toComposableInRow",
        "(LkK1;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "getContent",
        "()Lcom/adapty/ui/internal/ui/element/UIElement;",
        "setContent",
        "(Lcom/adapty/ui/internal/ui/element/UIElement;)V",
        "Lcom/adapty/ui/internal/ui/attributes/Align;",
        "getAlign$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/Align;",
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
.field private final align:Lcom/adapty/ui/internal/ui/attributes/Align;

.field private final baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

.field private content:Lcom/adapty/ui/internal/ui/element/UIElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/element/UIElement;Lcom/adapty/ui/internal/ui/attributes/Align;Lcom/adapty/ui/internal/ui/element/BaseProps;)V
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    const-string v4, "dimAxis"

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "content"

    invoke-static {v2, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "align"

    invoke-static {v3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "baseProps"

    move-object/from16 v5, p5

    invoke-static {v5, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v2, v0, Lcom/adapty/ui/internal/ui/element/GridItem;->content:Lcom/adapty/ui/internal/ui/element/UIElement;

    iput-object v3, v0, Lcom/adapty/ui/internal/ui/element/GridItem;->align:Lcom/adapty/ui/internal/ui/attributes/Align;

    sget-object v2, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->X:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    if-ne v1, v2, :cond_0

    const/16 v18, 0xffe

    const/16 v19, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    move-object/from16 v6, p2

    invoke-static/range {v5 .. v19}, Lcom/adapty/ui/internal/ui/element/BaseProps;->copy$default(Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Shape;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/attributes/Offset;FLjava/lang/String;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;ILjava/lang/Object;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/16 v18, 0xffd

    const/16 v19, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    move-object/from16 v7, p2

    move-object/from16 v5, p5

    invoke-static/range {v5 .. v19}, Lcom/adapty/ui/internal/ui/element/BaseProps;->copy$default(Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Shape;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/attributes/Offset;FLjava/lang/String;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;ILjava/lang/Object;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v1

    :goto_0
    iput-object v1, v0, Lcom/adapty/ui/internal/ui/element/GridItem;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-void
.end method

.method public static final synthetic access$provideOverflowAnchors(Lcom/adapty/ui/internal/ui/element/GridItem;ZZLkotlin/jvm/functions/Function2;LXB;I)V
    .locals 0

    invoke-direct/range {p0 .. p5}, Lcom/adapty/ui/internal/ui/element/GridItem;->provideOverflowAnchors(ZZLkotlin/jvm/functions/Function2;LXB;I)V

    return-void
.end method

.method private final provideOverflowAnchors(ZZLkotlin/jvm/functions/Function2;LXB;I)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Lkotlin/jvm/functions/Function2;",
            "LXB;",
            "I)V"
        }
    .end annotation

    check-cast p4, LfC;

    const v0, 0x678351e8

    invoke-virtual {p4, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p5, 0xe

    if-nez v0, :cond_1

    invoke-virtual {p4, p1}, LfC;->g(Z)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p5

    goto :goto_1

    :cond_1
    move v0, p5

    :goto_1
    and-int/lit8 v1, p5, 0x70

    if-nez v1, :cond_3

    invoke-virtual {p4, p2}, LfC;->g(Z)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p5, 0x380

    if-nez v1, :cond_5

    invoke-virtual {p4, p3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, p5, 0x1c00

    if-nez v1, :cond_7

    invoke-virtual {p4, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/16 v1, 0x800

    goto :goto_4

    :cond_6
    const/16 v1, 0x400

    :goto_4
    or-int/2addr v0, v1

    :cond_7
    and-int/lit16 v1, v0, 0x16db

    const/16 v2, 0x492

    if-ne v1, v2, :cond_9

    invoke-virtual {p4}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual {p4}, LfC;->R()V

    goto :goto_6

    :cond_9
    :goto_5
    invoke-static {}, LUv2;->x()LXO0;

    move-result-object v1

    invoke-static {}, Lcom/adapty/ui/internal/ui/attributes/DimSpecKt;->getLocalParentImposesHeight()Ldv1;

    move-result-object v2

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v2, v3}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v2

    invoke-virtual {v1, v2}, LXO0;->add(Ljava/lang/Object;)Z

    if-eqz p1, :cond_a

    invoke-static {}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->getLocalOverflowAnchorHorizontal()Ldv1;

    move-result-object v2

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/GridItem;->align:Lcom/adapty/ui/internal/ui/attributes/Align;

    invoke-static {v3}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toComposeHorizontalAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Ll7;

    move-result-object v3

    invoke-virtual {v2, v3}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v2

    invoke-virtual {v1, v2}, LXO0;->add(Ljava/lang/Object;)Z

    :cond_a
    if-eqz p2, :cond_b

    invoke-static {}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->getLocalOverflowAnchorVertical()Ldv1;

    move-result-object v2

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/GridItem;->align:Lcom/adapty/ui/internal/ui/attributes/Align;

    invoke-static {v3}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toComposeVerticalAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Ln7;

    move-result-object v3

    invoke-virtual {v2, v3}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v2

    invoke-virtual {v1, v2}, LXO0;->add(Ljava/lang/Object;)Z

    :cond_b
    invoke-static {v1}, LUv2;->n(LXO0;)LXO0;

    move-result-object v1

    const/4 v2, 0x0

    new-array v2, v2, [Lfv1;

    invoke-virtual {v1, v2}, LXO0;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Lfv1;

    array-length v2, v1

    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Lfv1;

    shr-int/lit8 v0, v0, 0x3

    and-int/lit8 v0, v0, 0x70

    or-int/lit8 v0, v0, 0x8

    invoke-static {v1, p3, p4, v0}, LGz0;->c([Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    :goto_6
    invoke-virtual {p4}, LfC;->r()LND1;

    move-result-object p4

    if-nez p4, :cond_c

    return-void

    :cond_c
    new-instance v0, Lcom/adapty/ui/internal/ui/element/GridItem$provideOverflowAnchors$1;

    move-object v1, p0

    move v2, p1

    move v3, p2

    move-object v4, p3

    move v5, p5

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/element/GridItem$provideOverflowAnchors$1;-><init>(Lcom/adapty/ui/internal/ui/element/GridItem;ZZLkotlin/jvm/functions/Function2;I)V

    iput-object v0, p4, LND1;->d:Lkotlin/jvm/functions/Function2;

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

.method public final getAlign$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Align;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/GridItem;->align:Lcom/adapty/ui/internal/ui/attributes/Align;

    return-object v0
.end method

.method public getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/GridItem;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-object v0
.end method

.method public getContent()Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/GridItem;->content:Lcom/adapty/ui/internal/ui/element/UIElement;

    return-object v0
.end method

.method public bridge synthetic getContent()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/GridItem;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v0

    return-object v0
.end method

.method public getLayoutRelevantProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->getLayoutRelevantProps(Lcom/adapty/ui/internal/ui/element/UIElement;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v0

    return-object v0
.end method

.method public layoutRelevantPropsResolved(LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->layoutRelevantPropsResolved(Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p1

    return-object p1
.end method

.method public setContent(Lcom/adapty/ui/internal/ui/element/UIElement;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/GridItem;->content:Lcom/adapty/ui/internal/ui/element/UIElement;

    return-void
.end method

.method public bridge synthetic setContent(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/ui/internal/ui/element/UIElement;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/GridItem;->setContent(Lcom/adapty/ui/internal/ui/element/UIElement;)V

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

    new-instance v0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposable$1;

    invoke-direct {v0, p0, p2, p1}, Lcom/adapty/ui/internal/ui/element/GridItem$toComposable$1;-><init>(Lcom/adapty/ui/internal/ui/element/GridItem;Lh11;Lkotlin/jvm/functions/Function1;)V

    new-instance p1, LwB;

    const/4 p2, 0x1

    const v1, -0x537c0166

    invoke-direct {p1, v0, p2, v1}, LwB;-><init>(Ljava/lang/Object;ZI)V

    return-object p1
.end method

.method public toComposableInColumn(LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 1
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

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatch"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "modifier"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1;

    invoke-direct {v0, p0, p3, p2, p1}, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1;-><init>(Lcom/adapty/ui/internal/ui/element/GridItem;Lh11;Lkotlin/jvm/functions/Function1;LbA;)V

    new-instance p1, LwB;

    const/4 p2, 0x1

    const p3, 0x78e3b1cf

    invoke-direct {p1, v0, p2, p3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    return-object p1
.end method

.method public toComposableInRow(LkK1;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 1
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

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatch"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "modifier"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInRow$1;

    invoke-direct {v0, p0, p3, p1, p2}, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInRow$1;-><init>(Lcom/adapty/ui/internal/ui/element/GridItem;Lh11;LkK1;Lkotlin/jvm/functions/Function1;)V

    new-instance p1, LwB;

    const/4 p2, 0x1

    const p3, 0x69f748e9

    invoke-direct {p1, v0, p2, p3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    return-object p1
.end method
