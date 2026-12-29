.class final Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/TextProgressElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\u000b\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LTi2;",
        "invoke",
        "(LXB;I)V",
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
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $modifier:Lh11;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/TextProgressElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/TextProgressElement;Lkotlin/jvm/functions/Function1;Lh11;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/TextProgressElement;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextProgressElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->$modifier:Lh11;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public static final synthetic access$invoke$lambda$1(Lm31;)F
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->invoke$lambda$1(Lm31;)F

    move-result p0

    return p0
.end method

.method public static final synthetic access$invoke$lambda$2(Lm31;F)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->invoke$lambda$2(Lm31;F)V

    return-void
.end method

.method private static final invoke$lambda$1(Lm31;)F
    .locals 0

    check-cast p0, LKl1;

    invoke-virtual {p0}, LKl1;->h()F

    move-result p0

    return p0
.end method

.method private static final invoke$lambda$2(Lm31;F)V
    .locals 0

    check-cast p0, LKl1;

    invoke-virtual {p0, p1}, LKl1;->i(F)V

    return-void
.end method

.method private static final invoke$lambda$3(Ld02;)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld02;",
            ")F"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    move-result p0

    return p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    and-int/lit8 v2, p2, 0xb

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    .line 2
    move-object v2, v1

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v4

    if-nez v4, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {v2}, LfC;->R()V

    return-void

    :cond_1
    :goto_0
    const/4 v2, 0x0

    .line 4
    invoke-static {v1, v2}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->resolveState(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;

    move-result-object v4

    .line 5
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalScreenInstance()Ldv1;

    move-result-object v5

    .line 6
    move-object v14, v1

    check-cast v14, LfC;

    invoke-virtual {v14, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    .line 7
    move-object v10, v1

    check-cast v10, Lcom/adapty/ui/internal/ui/NavigationEntry;

    .line 8
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextProgressElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->getValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/OneWayBinding;

    move-result-object v1

    const/16 v13, 0x40

    invoke-static {v4, v1, v14, v13}, Lcom/adapty/ui/internal/script/StateHandlerKt;->get(Lcom/adapty/ui/internal/script/StateAccessor;Lcom/adapty/ui/internal/utils/Binding;LXB;I)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lcom/adapty/ui/internal/script/StateHandlerKt;->toJsFloat(Ljava/lang/Object;)Ljava/lang/Float;

    move-result-object v1

    const/4 v4, 0x0

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    goto :goto_1

    :cond_2
    move v1, v4

    .line 9
    :goto_1
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextProgressElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->getMax$adapty_ui_release()F

    move-result v5

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextProgressElement;

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->getMin$adapty_ui_release()F

    move-result v6

    sub-float/2addr v5, v6

    cmpl-float v6, v5, v4

    if-lez v6, :cond_3

    .line 10
    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextProgressElement;

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->getMin$adapty_ui_release()F

    move-result v6

    sub-float v6, v1, v6

    div-float/2addr v6, v5

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v6, v4, v5}, Lfk0;->q(FFF)F

    move-result v4

    .line 11
    :cond_3
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextProgressElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->getSkipAnimationOnOverflow$adapty_ui_release()Z

    move-result v5

    const/4 v15, 0x1

    if-eqz v5, :cond_5

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextProgressElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->getMin$adapty_ui_release()F

    move-result v5

    cmpg-float v5, v1, v5

    if-ltz v5, :cond_4

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextProgressElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->getMax$adapty_ui_release()F

    move-result v5

    cmpl-float v5, v1, v5

    if-lez v5, :cond_5

    :cond_4
    move v11, v15

    goto :goto_2

    :cond_5
    move v11, v2

    .line 12
    :goto_2
    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    .line 13
    sget-object v12, LWB;->a:LZ81;

    if-ne v5, v12, :cond_6

    .line 14
    new-instance v5, LKl1;

    invoke-direct {v5, v1}, LKl1;-><init>(F)V

    .line 15
    invoke-virtual {v14, v5}, LfC;->j0(Ljava/lang/Object;)V

    .line 16
    :cond_6
    move-object v6, v5

    check-cast v6, Lm31;

    if-eqz v11, :cond_7

    .line 17
    new-instance v3, LNW1;

    .line 18
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    goto :goto_3

    .line 19
    :cond_7
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextProgressElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->getDurationMillis$adapty_ui_release()I

    move-result v5

    .line 20
    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextProgressElement;

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->getInterpolator$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    move-result-object v7

    invoke-static {v7}, Lcom/adapty/ui/internal/ui/attributes/AnimationKt;->toEasing(Lcom/adapty/ui/internal/ui/attributes/Interpolator;)LNY;

    move-result-object v7

    .line 21
    invoke-static {v5, v2, v7, v3}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v3

    .line 22
    :goto_3
    const-string v5, "text_progress"

    const/16 v7, 0xc40

    .line 23
    invoke-static {v4, v3, v5, v14, v7}, LYb;->a(FLaY;Ljava/lang/String;LXB;I)Ld02;

    move-result-object v3

    .line 24
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextProgressElement;

    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v8

    iget-object v9, v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    filled-new-array/range {v5 .. v10}, [Ljava/lang/Object;

    move-result-object v5

    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextProgressElement;

    move v8, v2

    move/from16 v16, v8

    move/from16 p1, v13

    :goto_4
    const/4 v13, 0x6

    if-ge v8, v13, :cond_8

    .line 25
    aget-object v13, v5, v8

    invoke-virtual {v14, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    or-int v16, v16, v13

    add-int/lit8 v8, v8, 0x1

    goto :goto_4

    .line 26
    :cond_8
    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v16, :cond_9

    if-ne v5, v12, :cond_a

    .line 27
    :cond_9
    new-instance v5, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1$1$1;

    const/4 v12, 0x0

    move v8, v11

    move-object v11, v6

    move v6, v1

    invoke-direct/range {v5 .. v12}, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1$1$1;-><init>(FLcom/adapty/ui/internal/ui/element/TextProgressElement;ZLkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;Lm31;LyF;)V

    .line 28
    invoke-virtual {v14, v5}, LfC;->j0(Ljava/lang/Object;)V

    .line 29
    :cond_a
    check-cast v5, Lkotlin/jvm/functions/Function2;

    .line 30
    invoke-static {v14, v4, v5}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 31
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextProgressElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->getFormat$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextProgressElement$Format;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/TextProgressElement$Format;->getFormatItemsDesc()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 32
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextProgressElement;

    .line 33
    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v1, v6}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 34
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .line 35
    check-cast v6, Lcom/adapty/ui/internal/ui/element/TextProgressElement$FormatItem;

    .line 36
    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/TextProgressElement$FormatItem;->getStringId()Lcom/adapty/ui/internal/text/StringId;

    move-result-object v7

    .line 37
    instance-of v8, v7, Lcom/adapty/ui/internal/text/StringId$Str;

    if-eqz v8, :cond_c

    .line 38
    check-cast v7, Lcom/adapty/ui/internal/text/StringId$Str;

    invoke-virtual {v7}, Lcom/adapty/ui/internal/text/StringId$Str;->getTagValues$adapty_ui_release()Ljava/util/Map;

    move-result-object v8

    if-eqz v8, :cond_b

    invoke-static {v8}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v8

    goto :goto_6

    :cond_b
    new-instance v8, Ljava/util/LinkedHashMap;

    invoke-direct {v8}, Ljava/util/LinkedHashMap;-><init>()V

    .line 39
    :goto_6
    new-instance v9, Lcom/adapty/ui/internal/text/TagValueSource$Literal;

    invoke-static {v3}, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->invoke$lambda$3(Ld02;)F

    move-result v10

    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    invoke-static {}, Lcom/adapty/ui/internal/ui/element/TextProgressElementKt;->access$getDEFAULT_PERCENT_CONVERTER$p()Lcom/adapty/ui/internal/text/ConverterSpec;

    move-result-object v11

    invoke-direct {v9, v10, v11}, Lcom/adapty/ui/internal/text/TagValueSource$Literal;-><init>(Ljava/lang/Object;Lcom/adapty/ui/internal/text/ConverterSpec;)V

    const-string v10, "PERCENT"

    invoke-interface {v8, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    new-instance v9, Lcom/adapty/ui/internal/text/StringId$Str;

    invoke-virtual {v7}, Lcom/adapty/ui/internal/text/StringId$Str;->getSource$adapty_ui_release()Lcom/adapty/ui/internal/utils/StringSource;

    move-result-object v7

    invoke-direct {v9, v7, v8}, Lcom/adapty/ui/internal/text/StringId$Str;-><init>(Lcom/adapty/ui/internal/utils/StringSource;Ljava/util/Map;)V

    move-object v7, v9

    .line 41
    :cond_c
    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/TextProgressElement$FormatItem;->getFromValue()D

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v6

    invoke-static {v14, v2}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getResolveText(LXB;I)LIe0;

    move-result-object v8

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->getAttributes()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    move-result-object v9

    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-interface {v8, v7, v9, v14, v10}, LIe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    .line 42
    new-instance v8, Lkotlin/Pair;

    invoke-direct {v8, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 43
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    .line 44
    :cond_d
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_e

    goto :goto_7

    :cond_e
    const/4 v5, 0x0

    :goto_7
    if-nez v5, :cond_f

    goto :goto_a

    .line 45
    :cond_f
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v1

    move v4, v2

    :goto_8
    if-ge v4, v1, :cond_11

    .line 46
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lkotlin/Pair;

    .line 47
    iget-object v6, v6, Lkotlin/Pair;->a:Ljava/lang/Object;

    .line 48
    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v6

    invoke-static {v3}, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->invoke$lambda$3(Ld02;)F

    move-result v8

    float-to-double v8, v8

    cmpg-double v6, v6, v8

    if-gtz v6, :cond_10

    move v2, v4

    goto :goto_9

    :cond_10
    add-int/lit8 v4, v4, 0x1

    goto :goto_8

    .line 49
    :cond_11
    :goto_9
    invoke-static {v2, v5}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lkotlin/Pair;

    if-eqz v1, :cond_13

    .line 50
    iget-object v1, v1, Lkotlin/Pair;->b:Ljava/lang/Object;

    .line 51
    check-cast v1, Lcom/adapty/ui/internal/text/StringWrapper;

    if-nez v1, :cond_12

    goto :goto_a

    .line 52
    :cond_12
    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextProgressElement;

    .line 53
    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->getAttributes()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    move-result-object v7

    .line 54
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextProgressElement;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->getTextAlign()Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    move-result-object v8

    .line 55
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    .line 56
    sget-object v10, Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;->SCALE:Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

    .line 57
    iget-object v11, v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->$modifier:Lh11;

    .line 58
    iget-object v12, v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 59
    new-instance v13, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1$2;

    invoke-direct {v13, v1}, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1$2;-><init>(Lcom/adapty/ui/internal/text/StringWrapper;)V

    const/16 v15, 0xd88

    const/16 v16, 0x0

    invoke-virtual/range {v6 .. v16}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->renderTextInternal(Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lh11;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;II)V

    :cond_13
    :goto_a
    return-void
.end method
