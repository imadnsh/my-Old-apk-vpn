.class public final Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/text/ComposeTextAttrs;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003Jw\u0010\u0015\u001a\u00020\u00142\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0008\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\n2\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u00082\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00082\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u0002`\u0012H\u0003\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J<\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u0002`\u0012H\u0003\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ&\u0010\u001b\u001a\u0004\u0018\u00010\u00182\n\u0008\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ!\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J3\u0010$\u001a\u0004\u0018\u00010#2\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u0002`\u0012H\u0003\u00a2\u0006\u0004\u0008$\u0010%J#\u0010*\u001a\u0004\u0018\u00010)2\u0008\u0010&\u001a\u0004\u0018\u00010#2\u0006\u0010(\u001a\u00020\'H\u0002\u00a2\u0006\u0004\u0008*\u0010+J9\u0010\u0015\u001a\u00020\u00142\u0006\u0010-\u001a\u00020,2\u0008\u0010/\u001a\u0004\u0018\u00010.2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u0002`\u0012H\u0007\u00a2\u0006\u0004\u0008\u0015\u00100J/\u0010\u0015\u001a\u00020\u00142\u0006\u00101\u001a\u00020.2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u0002`\u0012H\u0007\u00a2\u0006\u0004\u0008\u0015\u00102\u0082\u0002\u000f\n\u0002\u0008!\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u00063"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/adapty/ui/internal/utils/VisualValue;",
        "textColor",
        "backgroundColor",
        "fontAssetId",
        "",
        "fontSize",
        "",
        "underline",
        "strikethrough",
        "letterSpacing",
        "lineHeight",
        "",
        "",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "Lcom/adapty/ui/internal/mapping/element/Assets;",
        "assets",
        "Lcom/adapty/ui/internal/text/ComposeTextAttrs;",
        "from",
        "(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;ZZLjava/lang/Float;Ljava/lang/Float;Ljava/util/Map;LXB;II)Lcom/adapty/ui/internal/text/ComposeTextAttrs;",
        "visualValue",
        "Lzz;",
        "resolveColor-0byipLI",
        "(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/util/Map;LXB;I)Lzz;",
        "resolveColor",
        "",
        "color",
        "resolveColor-ijrfgN4",
        "(Ljava/lang/Integer;)Lzz;",
        "Lv72;",
        "resolveTextDecoration",
        "(ZZ)Lv72;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;",
        "resolveFontAsset",
        "(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/util/Map;LXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;",
        "font",
        "Landroid/content/Context;",
        "context",
        "Landroid/graphics/Typeface;",
        "resolveTypeface",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;Landroid/content/Context;)Landroid/graphics/Typeface;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;",
        "richTextAttrs",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "textElementAttrs",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/ComposeTextAttrs;",
        "elementAttrs",
        "(Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/ComposeTextAttrs;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;-><init>()V

    return-void
.end method

.method private final from(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;ZZLjava/lang/Float;Ljava/lang/Float;Ljava/util/Map;LXB;II)Lcom/adapty/ui/internal/text/ComposeTextAttrs;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/utils/VisualValue;",
            "Lcom/adapty/ui/internal/utils/VisualValue;",
            "Lcom/adapty/ui/internal/utils/VisualValue;",
            "Ljava/lang/Float;",
            "ZZ",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;",
            "LXB;",
            "II)",
            "Lcom/adapty/ui/internal/text/ComposeTextAttrs;"
        }
    .end annotation

    move-object/from16 v0, p9

    move/from16 v1, p12

    move-object/from16 v2, p10

    check-cast v2, LfC;

    const v3, -0x4b1c4762

    invoke-virtual {v2, v3}, LfC;->Z(I)V

    and-int/lit8 v3, v1, 0x40

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    move-object v3, v4

    goto :goto_0

    :cond_0
    move-object/from16 v3, p7

    :goto_0
    and-int/lit16 v1, v1, 0x80

    if-eqz v1, :cond_1

    move-object v1, v4

    goto :goto_1

    :cond_1
    move-object/from16 v1, p8

    .line 14
    :goto_1
    sget-object v5, LP8;->b:LD02;

    .line 15
    invoke-virtual {v2, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    .line 16
    check-cast v5, Landroid/content/Context;

    shr-int/lit8 v6, p11, 0x15

    and-int/lit16 v6, v6, 0x380

    or-int/lit8 v6, v6, 0x48

    move-object v7, p3

    .line 17
    invoke-direct {p0, p3, v0, v2, v6}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;->resolveFontAsset(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/util/Map;LXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;

    move-result-object v7

    .line 18
    invoke-direct {p0, v7, v5}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;->resolveTypeface(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;Landroid/content/Context;)Landroid/graphics/Typeface;

    move-result-object v5

    .line 19
    invoke-direct {p0, p1, v0, v2, v6}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;->resolveColor-0byipLI(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/util/Map;LXB;I)Lzz;

    move-result-object v8

    if-nez v8, :cond_3

    if-eqz v7, :cond_2

    invoke-virtual {v7}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->getColor$adapty_ui_release()Ljava/lang/Integer;

    move-result-object v8

    goto :goto_2

    :cond_2
    move-object v8, v4

    :goto_2
    invoke-direct {p0, v8}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;->resolveColor-ijrfgN4(Ljava/lang/Integer;)Lzz;

    move-result-object v8

    .line 20
    :cond_3
    invoke-direct {p0, p2, v0, v2, v6}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;->resolveColor-0byipLI(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/util/Map;LXB;I)Lzz;

    move-result-object v0

    if-nez p4, :cond_5

    if-eqz v7, :cond_4

    .line 21
    invoke-virtual {v7}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->getSize$adapty_ui_release()F

    move-result v6

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    goto :goto_3

    :cond_4
    move-object v6, v4

    goto :goto_3

    :cond_5
    move-object/from16 v6, p4

    :goto_3
    if-eqz v6, :cond_6

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v9

    invoke-static {v9}, Ljava/lang/Float;->isNaN(F)Z

    move-result v9

    if-nez v9, :cond_6

    move/from16 v9, p5

    move/from16 v10, p6

    goto :goto_4

    :cond_6
    move/from16 v9, p5

    move/from16 v10, p6

    move-object v6, v4

    .line 22
    :goto_4
    invoke-direct {p0, v9, v10}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;->resolveTextDecoration(ZZ)Lv72;

    move-result-object v9

    if-eqz v5, :cond_7

    .line 23
    new-instance v10, LK71;

    const/4 v11, 0x4

    invoke-direct {v10, v5, v11}, LK71;-><init>(Ljava/lang/Object;I)V

    .line 24
    new-instance v11, LbQ0;

    invoke-direct {v11, v10}, LbQ0;-><init>(LK71;)V

    goto :goto_5

    :cond_7
    move-object v11, v4

    :goto_5
    if-nez v3, :cond_9

    if-eqz v7, :cond_8

    .line 25
    invoke-virtual {v7}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->getLetterSpacing$adapty_ui_release()Ljava/lang/Float;

    move-result-object v3

    goto :goto_6

    :cond_8
    move-object v3, v4

    :cond_9
    :goto_6
    if-nez v1, :cond_a

    if-eqz v7, :cond_b

    .line 26
    invoke-virtual {v7}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->getLineHeight$adapty_ui_release()Ljava/lang/Float;

    move-result-object v4

    goto :goto_7

    :cond_a
    move-object v4, v1

    .line 27
    :cond_b
    :goto_7
    new-instance v1, Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    const/4 v7, 0x0

    move-object p3, v0

    move-object p1, v1

    move-object/from16 p8, v3

    move-object/from16 p9, v4

    move-object/from16 p7, v5

    move-object/from16 p4, v6

    move-object/from16 p10, v7

    move-object p2, v8

    move-object/from16 p5, v9

    move-object/from16 p6, v11

    invoke-direct/range {p1 .. p10}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;-><init>(Lzz;Lzz;Ljava/lang/Float;Lv72;LIb0;Landroid/graphics/Typeface;Ljava/lang/Float;Ljava/lang/Float;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v0, p1

    const/4 v1, 0x0

    .line 28
    invoke-virtual {v2, v1}, LfC;->p(Z)V

    return-object v0
.end method

.method private final resolveColor-0byipLI(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/util/Map;LXB;I)Lzz;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/utils/VisualValue;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;",
            "LXB;",
            "I)",
            "Lzz;"
        }
    .end annotation

    check-cast p3, LfC;

    const p4, 0x1fcc7b2d

    invoke-virtual {p3, p4}, LfC;->Z(I)V

    const/4 p4, 0x0

    const/4 v0, 0x0

    if-nez p1, :cond_0

    invoke-virtual {p3, p4}, LfC;->p(Z)V

    return-object v0

    :cond_0
    invoke-virtual {p1}, Lcom/adapty/ui/internal/utils/VisualValue;->getSource()Lcom/adapty/ui/internal/utils/StringSource;

    move-result-object v1

    invoke-static {v1, p3, p4}, Lcom/adapty/ui/internal/utils/AssetKt;->resolve(Lcom/adapty/ui/internal/utils/StringSource;LXB;I)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_1

    goto/16 :goto_4

    :cond_1
    invoke-virtual {p1}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v3

    invoke-interface {v3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_2

    goto :goto_0

    :cond_3
    move-object v2, v0

    :goto_0
    check-cast v2, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    if-nez v2, :cond_4

    goto/16 :goto_4

    :cond_4
    sget-object p1, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget p1, p1, v2

    const/4 v2, 0x1

    if-eq p1, v2, :cond_d

    const/4 v3, 0x2

    if-ne p1, v3, :cond_c

    const p1, -0x75aa5017

    invoke-virtual {p3, p1}, LfC;->Z(I)V

    const p1, -0x4792b755

    invoke-virtual {p3, p1}, LfC;->Z(I)V

    const/16 p1, 0x188

    invoke-static {p2, v1, v2, p3, p1}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v2

    if-eqz v2, :cond_6

    instance-of v4, v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-nez v4, :cond_5

    move-object v2, v0

    :cond_5
    check-cast v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    goto :goto_1

    :cond_6
    move-object v2, v0

    :goto_1
    invoke-static {p2, v1, p4, p3, p1}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object p1

    if-eqz p1, :cond_8

    instance-of p2, p1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-nez p2, :cond_7

    move-object p1, v0

    :cond_7
    check-cast p1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    goto :goto_2

    :cond_8
    move-object p1, v0

    :goto_2
    if-eqz v2, :cond_9

    if-eqz p1, :cond_9

    new-instance p2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {p2, v2, p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V

    goto :goto_3

    :cond_9
    if-eqz p1, :cond_a

    new-instance p2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {p2, p1, v0, v3, v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_3

    :cond_a
    move-object p2, v0

    :goto_3
    invoke-virtual {p3, p4}, LfC;->p(Z)V

    if-eqz p2, :cond_b

    sget-object p1, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->Companion:Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;

    invoke-virtual {p2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object p2

    check-cast p2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    invoke-virtual {p2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;->getValue$adapty_ui_release()I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;->resolveColor-ijrfgN4(Ljava/lang/Integer;)Lzz;

    move-result-object v0

    :cond_b
    invoke-virtual {p3, p4}, LfC;->p(Z)V

    goto :goto_4

    :cond_c
    const p1, -0x75aa6183

    invoke-virtual {p3, p1}, LfC;->Z(I)V

    invoke-virtual {p3, p4}, LfC;->p(Z)V

    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_d
    const p1, -0x75aa50c8

    invoke-virtual {p3, p1}, LfC;->Z(I)V

    invoke-virtual {p3, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result p1

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object p2

    if-nez p1, :cond_e

    sget-object p1, LWB;->a:LZ81;

    if-ne p2, p1, :cond_f

    :cond_e
    invoke-static {v1}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, LyB2;->e(I)J

    move-result-wide p1

    new-instance v0, Lzz;

    invoke-direct {v0, p1, p2}, Lzz;-><init>(J)V

    invoke-virtual {p3, v0}, LfC;->j0(Ljava/lang/Object;)V

    move-object p2, v0

    :cond_f
    check-cast p2, Lzz;

    iget-wide p1, p2, Lzz;->a:J

    invoke-virtual {p3, p4}, LfC;->p(Z)V

    new-instance v0, Lzz;

    invoke-direct {v0, p1, p2}, Lzz;-><init>(J)V

    :goto_4
    invoke-virtual {p3, p4}, LfC;->p(Z)V

    return-object v0
.end method

.method private final resolveColor-ijrfgN4(Ljava/lang/Integer;)Lzz;
    .locals 2

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-static {p1}, LyB2;->e(I)J

    move-result-wide v0

    new-instance p1, Lzz;

    invoke-direct {p1, v0, v1}, Lzz;-><init>(J)V

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method private final resolveFontAsset(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/util/Map;LXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/utils/VisualValue;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;",
            "LXB;",
            "I)",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;"
        }
    .end annotation

    check-cast p3, LfC;

    const p4, 0x56b7a291

    invoke-virtual {p3, p4}, LfC;->Z(I)V

    const/4 p4, 0x0

    const/4 v0, 0x0

    if-nez p1, :cond_0

    invoke-virtual {p3, v0}, LfC;->p(Z)V

    return-object p4

    :cond_0
    invoke-virtual {p1}, Lcom/adapty/ui/internal/utils/VisualValue;->getSource()Lcom/adapty/ui/internal/utils/StringSource;

    move-result-object p1

    invoke-static {p1, p3, v0}, Lcom/adapty/ui/internal/utils/AssetKt;->resolve(Lcom/adapty/ui/internal/utils/StringSource;LXB;I)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of p2, p1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;

    if-eqz p2, :cond_1

    move-object p4, p1

    check-cast p4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;

    :cond_1
    invoke-virtual {p3, v0}, LfC;->p(Z)V

    return-object p4
.end method

.method private final resolveTextDecoration(ZZ)Lv72;
    .locals 3

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_1

    sget-object p1, Lv72;->c:Lv72;

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    if-eqz p2, :cond_2

    goto :goto_2

    :cond_2
    move-object v0, v1

    :goto_2
    if-eqz v0, :cond_3

    sget-object p2, Lv72;->d:Lv72;

    goto :goto_3

    :cond_3
    move-object p2, v1

    :goto_3
    filled-new-array {p1, p2}, [Lv72;

    move-result-object p1

    invoke-static {p1}, Lli;->u0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    move-object p2, p1

    check-cast p2, Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-eqz v0, :cond_6

    const/4 v1, 0x1

    if-eq v0, v1, :cond_5

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result p1

    :goto_4
    if-ge v0, p1, :cond_4

    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lv72;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    iget v2, v2, Lv72;->a:I

    or-int/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_4

    :cond_4
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result p1

    new-instance p2, Lv72;

    invoke-direct {p2, p1}, Lv72;-><init>(I)V

    return-object p2

    :cond_5
    invoke-static {p1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lv72;

    return-object p1

    :cond_6
    return-object v1
.end method

.method private final resolveTypeface(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;Landroid/content/Context;)Landroid/graphics/Typeface;
    .locals 1

    if-eqz p1, :cond_0

    sget-object v0, Lcom/adapty/ui/internal/text/TypefaceHolder;->INSTANCE:Lcom/adapty/ui/internal/text/TypefaceHolder;

    invoke-virtual {v0, p2, p1}, Lcom/adapty/ui/internal/text/TypefaceHolder;->getOrPut(Landroid/content/Context;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;)Landroid/graphics/Typeface;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method


# virtual methods
.method public final from(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/ComposeTextAttrs;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;",
            "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;",
            "LXB;",
            "I)",
            "Lcom/adapty/ui/internal/text/ComposeTextAttrs;"
        }
    .end annotation

    const-string v0, "richTextAttrs"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "assets"

    move-object/from16 v10, p3

    invoke-static {v10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v11, p4

    check-cast v11, LfC;

    const v0, -0x218db1eb

    invoke-virtual {v11, v0}, LfC;->Z(I)V

    .line 1
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->getTextColor()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    if-eqz p2, :cond_1

    .line 2
    invoke-virtual/range {p2 .. p2}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->getTextColor$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v0

    :cond_0
    move-object v2, v0

    goto :goto_0

    :cond_1
    move-object v2, v1

    .line 3
    :goto_0
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->getBackground()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v3

    .line 4
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->getFontAssetId()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v4

    .line 5
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->getSize()Ljava/lang/Float;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    goto :goto_1

    :cond_2
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 6
    :goto_1
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    .line 7
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->getUnderline()Z

    move-result v6

    .line 8
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->getStrikethrough()Z

    move-result v7

    .line 9
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;->getLetterSpacing()Ljava/lang/Float;

    move-result-object p1

    if-nez p1, :cond_3

    if-eqz p2, :cond_4

    .line 10
    invoke-virtual/range {p2 .. p2}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->getLetterSpacing$adapty_ui_release()Ljava/lang/Float;

    move-result-object p1

    :cond_3
    move-object v8, p1

    goto :goto_2

    :cond_4
    move-object v8, v1

    :goto_2
    if-eqz p2, :cond_5

    .line 11
    invoke-virtual/range {p2 .. p2}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->getLineHeight$adapty_ui_release()Ljava/lang/Float;

    move-result-object v1

    :cond_5
    move-object v9, v1

    shl-int/lit8 p1, p5, 0x12

    const/high16 v0, 0x70000000

    and-int/2addr p1, v0

    const v0, 0x8000248

    or-int v12, p1, v0

    const/4 v13, 0x0

    move-object v1, p0

    .line 12
    invoke-direct/range {v1 .. v13}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;->from(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;ZZLjava/lang/Float;Ljava/lang/Float;Ljava/util/Map;LXB;II)Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    move-result-object p1

    const/4 v0, 0x0

    .line 13
    invoke-virtual {v11, v0}, LfC;->p(Z)V

    return-object p1
.end method

.method public final from(Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/ComposeTextAttrs;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;",
            "LXB;",
            "I)",
            "Lcom/adapty/ui/internal/text/ComposeTextAttrs;"
        }
    .end annotation

    const-string v0, "elementAttrs"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "assets"

    move-object/from16 v10, p2

    invoke-static {v10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v11, p3

    check-cast v11, LfC;

    const v0, 0x527ad46a

    invoke-virtual {v11, v0}, LfC;->Z(I)V

    .line 29
    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->getTextColor$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v2

    .line 30
    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->getBackground$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v3

    .line 31
    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->getFontId$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v4

    .line 32
    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->getFontSize$adapty_ui_release()Ljava/lang/Float;

    move-result-object v5

    .line 33
    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->getUnderline$adapty_ui_release()Z

    move-result v6

    .line 34
    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->getStrikethrough$adapty_ui_release()Z

    move-result v7

    .line 35
    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->getLetterSpacing$adapty_ui_release()Ljava/lang/Float;

    move-result-object v8

    .line 36
    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;->getLineHeight$adapty_ui_release()Ljava/lang/Float;

    move-result-object v9

    shl-int/lit8 p1, p4, 0x15

    const/high16 v0, 0x70000000

    and-int/2addr p1, v0

    const v0, 0x8000248

    or-int v12, p1, v0

    const/4 v13, 0x0

    move-object v1, p0

    .line 37
    invoke-direct/range {v1 .. v13}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;->from(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;ZZLjava/lang/Float;Ljava/lang/Float;Ljava/util/Map;LXB;II)Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    move-result-object p1

    const/4 v0, 0x0

    .line 38
    invoke-virtual {v11, v0}, LfC;->p(Z)V

    return-object p1
.end method
