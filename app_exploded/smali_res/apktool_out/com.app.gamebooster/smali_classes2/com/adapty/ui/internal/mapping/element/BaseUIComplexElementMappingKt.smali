.class public final Lcom/adapty/ui/internal/mapping/element/BaseUIComplexElementMappingKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000f*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u000b2\u0006\u0010\u0011\u001a\u00020\u0001H\u0000\u001a\u0014\u0010\u0012\u001a\u00020\u0013*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u000bH\u0002\u001a\u0014\u0010\u0014\u001a\u00020\u0013*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u000bH\u0002\u001a\u0014\u0010\u0015\u001a\u00020\u0013*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u000bH\u0002\u001a:\u0010\u0016\u001a\u00020\u0017*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u000b2\u0006\u0010\u0018\u001a\u00020\u00192\u001c\u0010\u001a\u001a\u0018\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0014\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0014\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"*\u0010\u0008\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u000b8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\r\u00a8\u0006\u001d"
    }
    d2 = {
        "SHRINK_HEIGHT_ONLY",
        "",
        "SHRINK_WIDTH_ONLY",
        "horizontalContainerTypes",
        "",
        "",
        "multiContainerTypes",
        "verticalContainerTypes",
        "children",
        "",
        "",
        "",
        "getChildren",
        "(Ljava/util/Map;)Ljava/util/List;",
        "extractBasePropsWithShrinkInheritance",
        "Lkotlin/Pair;",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "inheritShrink",
        "hasChildren",
        "",
        "isHorizontalContainer",
        "isVerticalContainer",
        "toGridItem",
        "Lcom/adapty/ui/internal/ui/element/GridItem;",
        "dimAxis",
        "Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;",
        "childMapper",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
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


# static fields
.field private static final SHRINK_HEIGHT_ONLY:I = 0x2

.field private static final SHRINK_WIDTH_ONLY:I = 0x1

.field private static final horizontalContainerTypes:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final multiContainerTypes:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final verticalContainerTypes:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 5

    const-string v0, "legacy_row"

    const-string v1, "h_stack"

    const-string v2, "row"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/adapty/ui/internal/mapping/element/BaseUIComplexElementMappingKt;->horizontalContainerTypes:Ljava/util/Set;

    const-string v1, "legacy_column"

    const-string v2, "v_stack"

    const-string v3, "column"

    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    sput-object v1, Lcom/adapty/ui/internal/mapping/element/BaseUIComplexElementMappingKt;->verticalContainerTypes:Ljava/util/Set;

    new-instance v2, LEH0;

    const/4 v3, 0x3

    invoke-direct {v2, v3}, LEH0;-><init>(I)V

    check-cast v0, Ljava/util/Collection;

    const/4 v3, 0x0

    new-array v4, v3, [Ljava/lang/String;

    invoke-interface {v0, v4}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v2, v0}, LEH0;->b(Ljava/lang/Object;)V

    check-cast v1, Ljava/util/Collection;

    new-array v0, v3, [Ljava/lang/String;

    invoke-interface {v1, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v2, v0}, LEH0;->b(Ljava/lang/Object;)V

    const-string v0, "z_stack"

    invoke-virtual {v2, v0}, LEH0;->a(Ljava/lang/Object;)V

    iget-object v0, v2, LEH0;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    new-array v1, v1, [Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    const-string v1, "elements"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/adapty/ui/internal/mapping/element/BaseUIComplexElementMappingKt;->multiContainerTypes:Ljava/util/Set;

    return-void
.end method

.method public static final extractBasePropsWithShrinkInheritance(Ljava/util/Map;I)Lkotlin/Pair;
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;I)",
            "Lkotlin/Pair<",
            "Lcom/adapty/ui/internal/ui/element/BaseProps;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    const-string v0, "<this>"

    move-object/from16 v1, p0

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/BaseUIComplexElementMappingKt;->hasChildren(Ljava/util/Map;)Z

    move-result v0

    const/4 v2, 0x0

    if-nez v0, :cond_0

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->extractBaseProps(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v0

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v2

    :cond_0
    and-int/lit8 v0, p1, 0x1

    const/4 v3, 0x1

    if-eqz v0, :cond_1

    move v0, v3

    goto :goto_0

    :cond_1
    move v0, v2

    :goto_0
    and-int/lit8 v4, p1, 0x2

    if-eqz v4, :cond_2

    move v5, v3

    goto :goto_1

    :cond_2
    move v5, v2

    :goto_1
    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->extractBaseProps(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v6

    const/4 v7, 0x0

    if-nez v0, :cond_5

    if-nez v5, :cond_5

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWidthSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v0

    instance-of v0, v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Shrink;

    if-eqz v0, :cond_3

    or-int/lit8 v0, p1, 0x1

    goto :goto_2

    :cond_3
    move/from16 v0, p1

    :goto_2
    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v4

    instance-of v4, v4, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Shrink;

    if-eqz v4, :cond_4

    or-int/lit8 v0, v0, 0x2

    :cond_4
    :goto_3
    move-object v4, v7

    goto/16 :goto_9

    :cond_5
    const/4 v8, 0x0

    if-eqz v0, :cond_9

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWidthSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v0

    instance-of v9, v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;

    if-eqz v9, :cond_6

    move v0, v4

    :goto_4
    move-object v4, v7

    goto :goto_6

    :cond_6
    instance-of v4, v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Min;

    if-eqz v4, :cond_7

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/BaseUIComplexElementMappingKt;->isVerticalContainer(Ljava/util/Map;)Z

    move-result v4

    if-eqz v4, :cond_9

    new-instance v4, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Shrink;

    check-cast v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Min;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Min;->getValue$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v9

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Min;->getMaxValue$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v0

    sget-object v10, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->X:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-direct {v4, v9, v0, v10}, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Shrink;-><init>(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;)V

    :goto_5
    move/from16 v0, p1

    goto :goto_6

    :cond_7
    if-nez v0, :cond_8

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/BaseUIComplexElementMappingKt;->isVerticalContainer(Ljava/util/Map;)Z

    move-result v0

    if-eqz v0, :cond_9

    new-instance v4, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Shrink;

    new-instance v0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;

    invoke-direct {v0, v8}, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;-><init>(F)V

    sget-object v9, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->X:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-direct {v4, v0, v7, v9}, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Shrink;-><init>(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;)V

    goto :goto_5

    :cond_8
    instance-of v0, v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Shrink;

    if-eqz v0, :cond_9

    or-int/lit8 v0, p1, 0x1

    goto :goto_4

    :cond_9
    move/from16 v0, p1

    goto :goto_4

    :goto_6
    if-eqz v5, :cond_a

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v5

    instance-of v9, v5, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;

    if-eqz v9, :cond_b

    and-int/lit8 v0, v0, 0x1

    :cond_a
    :goto_7
    move-object v8, v7

    goto :goto_8

    :cond_b
    instance-of v9, v5, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Min;

    if-eqz v9, :cond_c

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/BaseUIComplexElementMappingKt;->isHorizontalContainer(Ljava/util/Map;)Z

    move-result v8

    if-eqz v8, :cond_a

    new-instance v8, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Shrink;

    check-cast v5, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Min;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Min;->getValue$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v9

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Min;->getMaxValue$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v5

    sget-object v10, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->Y:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-direct {v8, v9, v5, v10}, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Shrink;-><init>(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;)V

    goto :goto_8

    :cond_c
    if-nez v5, :cond_d

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/BaseUIComplexElementMappingKt;->isHorizontalContainer(Ljava/util/Map;)Z

    move-result v5

    if-eqz v5, :cond_a

    new-instance v5, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Shrink;

    new-instance v9, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;

    invoke-direct {v9, v8}, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;-><init>(F)V

    sget-object v8, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->Y:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-direct {v5, v9, v7, v8}, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Shrink;-><init>(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;)V

    move-object v8, v5

    goto :goto_8

    :cond_d
    instance-of v5, v5, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Shrink;

    if-eqz v5, :cond_a

    or-int/lit8 v0, v0, 0x2

    goto :goto_7

    :goto_8
    if-nez v4, :cond_e

    if-nez v8, :cond_e

    goto/16 :goto_3

    :cond_e
    if-nez v4, :cond_f

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWidthSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v4

    :cond_f
    if-nez v8, :cond_10

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v8

    :cond_10
    const/16 v19, 0xffc

    const/16 v20, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    move-object/from16 v21, v7

    move-object v7, v4

    move-object/from16 v4, v21

    invoke-static/range {v6 .. v20}, Lcom/adapty/ui/internal/ui/element/BaseProps;->copy$default(Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Shape;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/attributes/Offset;FLjava/lang/String;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;ILjava/lang/Object;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v6

    :goto_9
    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/BaseUIComplexElementMappingKt;->getChildren(Ljava/util/Map;)Ljava/util/List;

    move-result-object v1

    if-eqz v1, :cond_15

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v5

    if-le v5, v3, :cond_15

    check-cast v1, Ljava/lang/Iterable;

    instance-of v3, v1, Ljava/util/Collection;

    if-eqz v3, :cond_11

    move-object v3, v1

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_11

    goto :goto_c

    :cond_11
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_12
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_15

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    sget-object v5, Lcom/adapty/ui/internal/mapping/element/BaseUIComplexElementMappingKt;->multiContainerTypes:Ljava/util/Set;

    check-cast v5, Ljava/lang/Iterable;

    instance-of v7, v3, Ljava/util/Map;

    if-eqz v7, :cond_13

    move-object v7, v3

    check-cast v7, Ljava/util/Map;

    goto :goto_a

    :cond_13
    move-object v7, v4

    :goto_a
    if-eqz v7, :cond_14

    const-string v3, "type"

    invoke-interface {v7, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    goto :goto_b

    :cond_14
    move-object v7, v4

    :goto_b
    invoke-static {v5, v7}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_12

    goto :goto_d

    :cond_15
    :goto_c
    move v2, v0

    :goto_d
    new-instance v0, Lkotlin/Pair;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-direct {v0, v6, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0
.end method

.method private static final getChildren(Ljava/util/Map;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    const-string v0, "content"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/util/Map;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    check-cast v1, Ljava/util/Map;

    goto :goto_0

    :cond_0
    move-object v1, v3

    :goto_0
    if-eqz v1, :cond_1

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_1
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, Ljava/util/List;

    if-eqz v0, :cond_2

    check-cast p0, Ljava/util/List;

    return-object p0

    :cond_2
    return-object v3
.end method

.method private static final hasChildren(Ljava/util/Map;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)Z"
        }
    .end annotation

    const-string v0, "content"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v1, v1, Ljava/util/Map;

    if-nez v1, :cond_1

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of p0, p0, Ljava/util/Collection;

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method private static final isHorizontalContainer(Ljava/util/Map;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)Z"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/mapping/element/BaseUIComplexElementMappingKt;->horizontalContainerTypes:Ljava/util/Set;

    check-cast v0, Ljava/lang/Iterable;

    const-string v1, "type"

    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {v0, p0}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method private static final isVerticalContainer(Ljava/util/Map;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)Z"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/mapping/element/BaseUIComplexElementMappingKt;->verticalContainerTypes:Ljava/util/Set;

    check-cast v0, Ljava/lang/Iterable;

    const-string v1, "type"

    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {v0, p0}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public static final toGridItem(Ljava/util/Map;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;Lkotlin/jvm/functions/Function1;)Lcom/adapty/ui/internal/ui/element/GridItem;
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;",
            "Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;",
            "Lkotlin/jvm/functions/Function1;",
            ")",
            "Lcom/adapty/ui/internal/ui/element/GridItem;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const-string v3, "<this>"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "dimAxis"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "childMapper"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "fixed"

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    const/4 v6, 0x0

    if-eqz v3, :cond_0

    invoke-static {v3, v1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toDimSpec(Ljava/lang/Object;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;)Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v3

    goto :goto_0

    :cond_0
    move-object v3, v6

    :goto_0
    const-string v4, "content"

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Ljava/util/Map;

    if-eqz v5, :cond_1

    check-cast v4, Ljava/util/Map;

    goto :goto_1

    :cond_1
    move-object v4, v6

    :goto_1
    const/4 v7, 0x1

    if-eqz v4, :cond_8

    invoke-interface {v2, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/ui/internal/ui/element/UIElement;

    if-eqz v2, :cond_8

    invoke-static {v0}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toAlign(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/attributes/Align;

    move-result-object v4

    new-instance v5, Lcom/adapty/ui/internal/ui/element/BaseProps;

    const-string v8, "weight"

    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {v0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->toWeightOrNull(Ljava/lang/Object;)Ljava/lang/Float;

    move-result-object v0

    move-object v11, v0

    goto :goto_2

    :cond_2
    move-object v11, v6

    :goto_2
    const/16 v21, 0xffb

    const/16 v22, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object v8, v5

    invoke-direct/range {v8 .. v22}, Lcom/adapty/ui/internal/ui/element/BaseProps;-><init>(Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Shape;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/attributes/Offset;FLjava/lang/String;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v0, Lcom/adapty/ui/internal/ui/element/GridItem;

    move-object/from16 v23, v3

    move-object v3, v2

    move-object/from16 v2, v23

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/element/GridItem;-><init>(Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/element/UIElement;Lcom/adapty/ui/internal/ui/attributes/Align;Lcom/adapty/ui/internal/ui/element/BaseProps;)V

    sget-object v2, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->X:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    if-ne v1, v2, :cond_3

    move v1, v7

    goto :goto_3

    :cond_3
    const/4 v1, 0x0

    :goto_3
    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/GridItem;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v2

    if-eqz v1, :cond_4

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWidthSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v3

    if-nez v3, :cond_5

    :cond_4
    if-nez v1, :cond_6

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v1

    if-eqz v1, :cond_6

    :cond_5
    return-object v0

    :cond_6
    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWeight$adapty_ui_release()Ljava/lang/Float;

    move-result-object v1

    if-eqz v1, :cond_7

    return-object v0

    :cond_7
    const-string v0, "Either side or weight in GridItem must not be null"

    sget-object v1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v6, v0, v1, v7, v6}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object v0

    throw v0

    :cond_8
    const-string v0, "content in RowItem must not be null"

    sget-object v1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v6, v0, v1, v7, v6}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object v0

    throw v0
.end method
