.class final Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/TimerElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/TimerElement;Lkotlin/jvm/functions/Function1;Lh11;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/TimerElement;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->$modifier:Lh11;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public static final synthetic access$invoke$lambda$1(Ld02;)I
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->invoke$lambda$1(Ld02;)I

    move-result p0

    return p0
.end method

.method public static final synthetic access$invoke$lambda$3(Ld02;)J
    .locals 2

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->invoke$lambda$3(Ld02;)J

    move-result-wide v0

    return-wide v0
.end method

.method public static final synthetic access$invoke$lambda$6(Ly31;J)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->invoke$lambda$6(Ly31;J)V

    return-void
.end method

.method private static final invoke$lambda$1(Ld02;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld02;",
            ")I"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result p0

    return p0
.end method

.method private static final invoke$lambda$3(Ld02;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld02;",
            ")J"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    return-wide v0
.end method

.method private static final invoke$lambda$5(Ly31;)J
    .locals 2

    check-cast p0, LMl1;

    invoke-virtual {p0}, LMl1;->h()J

    move-result-wide v0

    return-wide v0
.end method

.method private static final invoke$lambda$6(Ly31;J)V
    .locals 0

    check-cast p0, LMl1;

    invoke-virtual {p0, p1, p2}, LMl1;->i(J)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 16

    move-object/from16 v0, p0

    and-int/lit8 v1, p2, 0xb

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    .line 2
    move-object/from16 v1, p1

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {v1}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalTexts()Ldv1;

    move-result-object v1

    .line 5
    move-object/from16 v5, p1

    check-cast v5, LfC;

    invoke-virtual {v5, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    .line 6
    check-cast v1, Ljava/util/Map;

    .line 7
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalTimerCommands()Ldv1;

    move-result-object v2

    .line 8
    invoke-virtual {v5, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    .line 9
    check-cast v2, Ljava/util/Map;

    .line 10
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/TimerElement;->getId$adapty_ui_release()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Lcom/adapty/ui/internal/store/TimerSetCommand;

    .line 11
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalScreenInstance()Ldv1;

    move-result-object v2

    .line 12
    invoke-virtual {v5, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    .line 13
    move-object v10, v2

    check-cast v10, Lcom/adapty/ui/internal/ui/NavigationEntry;

    .line 14
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/TimerElement;->getFormat$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TimerElement$Format;

    move-result-object v2

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;

    .line 15
    invoke-virtual {v5, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v5, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v2, v4

    .line 16
    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    .line 17
    sget-object v12, LWB;->a:LZ81;

    if-nez v2, :cond_2

    if-ne v4, v12, :cond_3

    .line 18
    :cond_2
    new-instance v2, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$updatesPerSecond$2$1;

    invoke-direct {v2, v3, v1}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$updatesPerSecond$2$1;-><init>(Lcom/adapty/ui/internal/ui/element/TimerElement;Ljava/util/Map;)V

    invoke-static {v2}, Lje0;->t(Lte0;)LrR;

    move-result-object v4

    .line 19
    invoke-virtual {v5, v4}, LfC;->j0(Ljava/lang/Object;)V

    .line 20
    :cond_3
    check-cast v4, Ld02;

    .line 21
    invoke-static {v4}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->invoke$lambda$1(Ld02;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 22
    invoke-virtual {v5, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    .line 23
    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_4

    if-ne v2, v12, :cond_5

    .line 24
    :cond_4
    new-instance v1, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$tickIntervalMs$2$1;

    invoke-direct {v1, v4}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$tickIntervalMs$2$1;-><init>(Ld02;)V

    invoke-static {v1}, Lje0;->t(Lte0;)LrR;

    move-result-object v2

    .line 25
    invoke-virtual {v5, v2}, LfC;->j0(Ljava/lang/Object;)V

    .line 26
    :cond_5
    move-object v1, v2

    check-cast v1, Ld02;

    if-eqz v8, :cond_6

    .line 27
    invoke-virtual {v8}, Lcom/adapty/ui/internal/store/TimerSetCommand;->getEndAtSeconds()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    goto :goto_1

    :cond_6
    const/4 v2, 0x0

    :goto_1
    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    .line 28
    invoke-virtual {v5, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    .line 29
    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_7

    if-ne v4, v12, :cond_8

    .line 30
    :cond_7
    new-instance v4, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$timerMillis$2$1;

    invoke-direct {v4, v8}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$timerMillis$2$1;-><init>(Lcom/adapty/ui/internal/store/TimerSetCommand;)V

    .line 31
    invoke-virtual {v5, v4}, LfC;->j0(Ljava/lang/Object;)V

    .line 32
    :cond_8
    check-cast v4, Lte0;

    const/16 v6, 0x8

    const/4 v7, 0x6

    const/4 v3, 0x0

    .line 33
    invoke-static/range {v2 .. v7}, LC90;->X([Ljava/lang/Object;LKL1;Lte0;LXB;II)Ljava/lang/Object;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Ly31;

    if-eqz v8, :cond_9

    .line 34
    invoke-virtual {v8}, Lcom/adapty/ui/internal/store/TimerSetCommand;->getEndAtSeconds()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    goto :goto_2

    :cond_9
    const/4 v2, 0x0

    :goto_2
    invoke-static {v1}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->invoke$lambda$3(Ld02;)J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    iget-object v9, v0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    move-object v11, v10

    iget-object v10, v0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;

    move-object v6, v8

    move-object v8, v1

    filled-new-array/range {v6 .. v11}, [Ljava/lang/Object;

    move-result-object v1

    const/4 v4, 0x0

    move v13, v4

    move v15, v13

    :goto_3
    const/4 v14, 0x6

    if-ge v13, v14, :cond_a

    .line 35
    aget-object v14, v1, v13

    invoke-virtual {v5, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v15, v14

    add-int/lit8 v13, v13, 0x1

    goto :goto_3

    .line 36
    :cond_a
    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v15, :cond_b

    if-ne v1, v12, :cond_c

    :cond_b
    move-object v12, v8

    move-object v8, v9

    move-object v9, v10

    move-object v10, v11

    move-object v11, v7

    move-object v7, v6

    .line 37
    new-instance v6, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;

    const/4 v13, 0x0

    invoke-direct/range {v6 .. v13}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$1$1;-><init>(Lcom/adapty/ui/internal/store/TimerSetCommand;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/TimerElement;Lcom/adapty/ui/internal/ui/NavigationEntry;Ly31;Ld02;LyF;)V

    move-object v7, v11

    .line 38
    invoke-virtual {v5, v6}, LfC;->j0(Ljava/lang/Object;)V

    move-object v1, v6

    .line 39
    :cond_c
    check-cast v1, Lkotlin/jvm/functions/Function2;

    .line 40
    invoke-static {v2, v3, v1, v5}, LGz0;->i(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LXB;)V

    .line 41
    invoke-static {v7}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->invoke$lambda$5(Ly31;)J

    move-result-wide v1

    const-wide/16 v8, 0x3e8

    div-long/2addr v1, v8

    .line 42
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/TimerElement;->getFormat$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TimerElement$Format;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/TimerElement$Format;->getFormatItemsDesc()Ljava/util/List;

    move-result-object v3

    .line 43
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    move v6, v4

    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    const/4 v9, -0x1

    if-eqz v8, :cond_e

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    .line 44
    check-cast v8, Lcom/adapty/ui/internal/ui/element/TimerElement$FormatItem;

    .line 45
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/element/TimerElement$FormatItem;->getFromSeconds()J

    move-result-wide v10

    cmp-long v8, v10, v1

    if-gtz v8, :cond_d

    goto :goto_5

    :cond_d
    add-int/lit8 v6, v6, 0x1

    goto :goto_4

    :cond_e
    move v6, v9

    :goto_5
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    if-eq v6, v9, :cond_f

    move-object v14, v1

    goto :goto_6

    :cond_f
    const/4 v14, 0x0

    :goto_6
    if-eqz v14, :cond_10

    .line 46
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v1

    goto :goto_7

    .line 47
    :cond_10
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/TimerElement;->getFormat$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TimerElement$Format;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/TimerElement$Format;->getFormatItemsDesc()Ljava/util/List;

    move-result-object v1

    invoke-static {v1}, LUv2;->H(Ljava/util/List;)I

    move-result v1

    .line 48
    :goto_7
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/TimerElement;->getFormat$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TimerElement$Format;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/TimerElement$Format;->getFormatItemsDesc()Ljava/util/List;

    move-result-object v2

    invoke-static {v1, v2}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/ui/element/TimerElement$FormatItem;

    if-nez v1, :cond_11

    goto :goto_8

    .line 49
    :cond_11
    invoke-static {v7}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->invoke$lambda$5(Ly31;)J

    move-result-wide v2

    long-to-double v2, v2

    const-wide v6, 0x408f400000000000L    # 1000.0

    div-double/2addr v2, v6

    .line 50
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/TimerElement$FormatItem;->getStringId()Lcom/adapty/ui/internal/text/StringId;

    move-result-object v1

    invoke-static {v1, v2, v3}, Lcom/adapty/ui/internal/ui/element/TimerElementKt;->access$injectTimerTag(Lcom/adapty/ui/internal/text/StringId;D)Lcom/adapty/ui/internal/text/StringId;

    move-result-object v1

    .line 51
    invoke-static {v5, v4}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getResolveText(LXB;I)LIe0;

    move-result-object v2

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->getAttributes()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    move-result-object v3

    const/16 v4, 0x40

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v2, v1, v3, v5, v4}, LIe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/text/StringWrapper;

    if-nez v1, :cond_12

    :goto_8
    return-void

    .line 52
    :cond_12
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;

    .line 53
    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->getAttributes()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    move-result-object v3

    .line 54
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->getTextAlign()Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    move-result-object v4

    .line 55
    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/TimerElement;->getMaxRows$adapty_ui_release()Ljava/lang/Integer;

    move-result-object v6

    .line 56
    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TimerElement;

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/element/TimerElement;->getOnOverflowMode$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

    move-result-object v7

    move-object v10, v5

    move-object v5, v6

    move-object v6, v7

    .line 57
    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->$modifier:Lh11;

    .line 58
    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 59
    new-instance v9, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$2;

    invoke-direct {v9, v1}, Lcom/adapty/ui/internal/ui/element/TimerElement$toComposable$1$2;-><init>(Lcom/adapty/ui/internal/text/StringWrapper;)V

    const/16 v11, 0x8

    const/4 v12, 0x0

    invoke-virtual/range {v2 .. v12}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->renderTextInternal(Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lh11;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;II)V

    return-void
.end method
