.class final Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/ScreenHolderElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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


# direct methods
.method public constructor <init>(Lh11;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh11;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->$modifier:Lh11;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public static final synthetic access$invoke$lambda$2(LV31;Lcom/adapty/ui/internal/ui/NavigationEntry;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$2(LV31;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    return-void
.end method

.method public static final synthetic access$invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$invoke$lambda$8(LV31;Z)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$8(LV31;Z)V

    return-void
.end method

.method private static final invoke$lambda$1(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            ")",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/adapty/ui/internal/ui/NavigationEntry;

    return-object p0
.end method

.method private static final invoke$lambda$2(LV31;Lcom/adapty/ui/internal/ui/NavigationEntry;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            ")V"
        }
    .end annotation

    invoke-interface {p0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method private static final invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            ")",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/adapty/ui/internal/ui/NavigationEntry;

    return-object p0
.end method

.method private static final invoke$lambda$5(LV31;Lcom/adapty/ui/internal/ui/NavigationEntry;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            ")V"
        }
    .end annotation

    invoke-interface {p0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method private static final invoke$lambda$7(LV31;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            ")Z"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method

.method private static final invoke$lambda$8(LV31;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            "Z)V"
        }
    .end annotation

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p0, p1}, LV31;->setValue(Ljava/lang/Object;)V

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 19

    move-object/from16 v0, p0

    .line 2
    sget-object v1, LyV0;->b:LDn;

    and-int/lit8 v2, p2, 0xb

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    move-object/from16 v2, p1

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {v2}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalNavigatorEntry()Ldv1;

    move-result-object v2

    .line 5
    move-object/from16 v3, p1

    check-cast v3, LfC;

    invoke-virtual {v3, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    .line 6
    check-cast v2, Lcom/adapty/ui/internal/ui/NavigationEntry;

    .line 7
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalScreenBundle()Ldv1;

    move-result-object v4

    .line 8
    invoke-virtual {v3, v4}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v4

    .line 9
    move-object v9, v4

    check-cast v9, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    .line 10
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalNavigatorConfig()Ldv1;

    move-result-object v4

    .line 11
    invoke-virtual {v3, v4}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v4

    .line 12
    move-object v8, v4

    check-cast v8, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    .line 13
    invoke-static {}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->getLocalContentAlignment()Ldv1;

    move-result-object v4

    .line 14
    invoke-virtual {v3, v4}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v4

    .line 15
    check-cast v4, Lp7;

    .line 16
    invoke-static {}, Lcom/adapty/ui/internal/ui/event/EventDispatcherKt;->getLocalEventDispatcher()Ldv1;

    move-result-object v5

    .line 17
    invoke-virtual {v3, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    .line 18
    move-object v6, v5

    check-cast v6, Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    .line 19
    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    const/16 v17, 0x0

    .line 20
    sget-object v7, LWB;->a:LZ81;

    if-ne v5, v7, :cond_2

    .line 21
    invoke-static/range {v17 .. v17}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v5

    .line 22
    invoke-virtual {v3, v5}, LfC;->j0(Ljava/lang/Object;)V

    .line 23
    :cond_2
    move-object v15, v5

    check-cast v15, LV31;

    .line 24
    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v7, :cond_3

    .line 25
    invoke-static {v2}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v5

    .line 26
    invoke-virtual {v3, v5}, LfC;->j0(Ljava/lang/Object;)V

    .line 27
    :cond_3
    move-object v10, v5

    check-cast v10, LV31;

    .line 28
    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v7, :cond_4

    .line 29
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v5}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v5

    .line 30
    invoke-virtual {v3, v5}, LfC;->j0(Ljava/lang/Object;)V

    .line 31
    :cond_4
    move-object v14, v5

    check-cast v14, LV31;

    .line 32
    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v5

    invoke-static {v10}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v7

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v7

    invoke-static {v5, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5

    .line 33
    invoke-static {v10}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v5

    invoke-static {v15, v5}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$2(LV31;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    .line 34
    invoke-static {v10}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v5

    .line 35
    invoke-static {v5, v2, v8}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElementKt;->access$shouldPlayTransition(Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;)Z

    move-result v5

    invoke-static {v14, v5}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$8(LV31;Z)V

    .line 36
    invoke-static {v10, v2}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$5(LV31;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    .line 37
    :cond_5
    sget-object v2, LTC;->n:LD02;

    .line 38
    invoke-virtual {v3, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    .line 39
    sget-object v5, LbJ0;->b:LbJ0;

    const/4 v11, 0x0

    if-ne v2, v5, :cond_6

    const/4 v2, 0x1

    goto :goto_1

    :cond_6
    move v2, v11

    .line 40
    :goto_1
    invoke-static {v10}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v5

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getTransitionId()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_7

    if-eqz v8, :cond_7

    .line 41
    invoke-virtual {v8}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;->getTransitions()Ljava/util/Map;

    move-result-object v12

    invoke-static {v12, v5, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->getRtlAware(Ljava/util/Map;Ljava/lang/String;Z)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/ui/internal/ui/attributes/ScreenTransition;

    goto :goto_2

    :cond_7
    move-object/from16 v2, v17

    .line 42
    :goto_2
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->$modifier:Lh11;

    iget-object v13, v0, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 43
    invoke-static {v11, v1}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v12

    move-object/from16 p1, v8

    .line 44
    iget-wide v7, v3, LfC;->T:J

    .line 45
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    .line 46
    invoke-virtual {v3}, LfC;->l()Lsn1;

    move-result-object v8

    .line 47
    invoke-static {v3, v5}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v5

    .line 48
    sget-object v16, LUB;->S8:LTB;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    sget-object v11, LTB;->b:LQC;

    .line 50
    invoke-virtual {v3}, LfC;->c0()V

    .line 51
    iget-boolean v0, v3, LfC;->S:Z

    if-eqz v0, :cond_8

    .line 52
    invoke-virtual {v3, v11}, LfC;->k(Lte0;)V

    goto :goto_3

    .line 53
    :cond_8
    invoke-virtual {v3}, LfC;->m0()V

    .line 54
    :goto_3
    sget-object v0, LTB;->f:LAb;

    .line 55
    invoke-static {v3, v12, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 56
    sget-object v0, LTB;->e:LAb;

    .line 57
    invoke-static {v3, v8, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 58
    sget-object v0, LTB;->g:LAb;

    .line 59
    iget-boolean v8, v3, LfC;->S:Z

    if-nez v8, :cond_9

    .line 60
    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v8, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_a

    .line 61
    :cond_9
    invoke-static {v7, v3, v7, v0}, LLz;->s(ILfC;ILAb;)V

    .line 62
    :cond_a
    sget-object v0, LTB;->d:LAb;

    .line 63
    invoke-static {v3, v5, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 64
    invoke-static {v14}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$7(LV31;)Z

    move-result v0

    if-eqz v0, :cond_b

    if-eqz v2, :cond_b

    invoke-static {v15}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$1(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v0

    if-eqz v0, :cond_b

    const v0, 0x2aa0f19f

    invoke-virtual {v3, v0}, LfC;->Z(I)V

    .line 65
    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/ScreenTransition;->getOutgoing()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;->totalDurationMillis(Ljava/util/List;)J

    move-result-wide v7

    .line 66
    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/ScreenTransition;->getIncoming()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;->totalDurationMillis(Ljava/util/List;)J

    move-result-wide v11

    invoke-static {v7, v8, v11, v12}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v7

    move-object v5, v6

    .line 67
    invoke-static {v15}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$1(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v6

    .line 68
    invoke-static {v10}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v0

    move-object v12, v10

    move-wide v10, v7

    move-object v7, v5

    new-instance v5, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;

    const/4 v8, 0x0

    const/16 v16, 0x0

    move-object/from16 v18, v1

    move v1, v8

    move-object/from16 v8, p1

    invoke-direct/range {v5 .. v16}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$1;-><init>(Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/event/EventDispatcher;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;JLV31;Lkotlin/jvm/functions/Function1;LV31;LV31;LyF;)V

    invoke-static {v3, v0, v5}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 69
    invoke-virtual {v3, v1}, LfC;->p(Z)V

    goto :goto_4

    :cond_b
    move-object/from16 v8, p1

    move-object/from16 v18, v1

    move-object v7, v6

    move-object v12, v10

    const/4 v1, 0x0

    const v0, 0x2aa0fea5

    .line 70
    invoke-virtual {v3, v0}, LfC;->Z(I)V

    .line 71
    invoke-static {v14, v1}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$8(LV31;Z)V

    move-object v5, v7

    .line 72
    invoke-static {v15}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$1(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v7

    if-eqz v7, :cond_c

    .line 73
    invoke-static {v12}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v0

    move-object v6, v5

    new-instance v5, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;

    move-object v11, v13

    const/4 v13, 0x0

    move-object v10, v12

    move-object v12, v15

    invoke-direct/range {v5 .. v13}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$2;-><init>(Lcom/adapty/ui/internal/ui/event/EventDispatcher;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;LV31;Lkotlin/jvm/functions/Function1;LV31;LyF;)V

    move-object v13, v11

    move-object v12, v10

    invoke-static {v3, v0, v5}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 74
    :cond_c
    invoke-virtual {v3, v1}, LfC;->p(Z)V

    .line 75
    :goto_4
    invoke-static {v14}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$7(LV31;)Z

    move-result v0

    if-eqz v0, :cond_d

    if-eqz v2, :cond_d

    invoke-static {v15}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$1(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v0

    if-eqz v0, :cond_d

    const/4 v7, 0x1

    goto :goto_5

    :cond_d
    move v7, v1

    :goto_5
    const v0, -0x56ee30cb

    invoke-virtual {v3, v0}, LfC;->Z(I)V

    if-eqz v7, :cond_10

    .line 76
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/ScreenTransition;->isIncomingOnTop()Z

    move-result v0

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    if-eqz v0, :cond_e

    move v0, v6

    goto :goto_6

    :cond_e
    move v0, v5

    .line 77
    :goto_6
    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/ScreenTransition;->isIncomingOnTop()Z

    move-result v8

    if-eqz v8, :cond_f

    goto :goto_7

    :cond_f
    move v5, v6

    .line 78
    :goto_7
    invoke-static {v15}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$1(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v6

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    .line 79
    sget-object v8, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    .line 80
    new-instance v10, Lew2;

    invoke-direct {v10, v0}, Lew2;-><init>(F)V

    invoke-interface {v8, v10}, Lh11;->then(Lh11;)Lh11;

    move-result-object v0

    .line 81
    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/ScreenTransition;->getOutgoing()Ljava/util/List;

    move-result-object v10

    const/16 v11, 0x40

    invoke-static {v0, v10, v3, v11}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;->applyAnimations(Lh11;Ljava/util/List;LXB;I)Lh11;

    move-result-object v0

    .line 82
    new-instance v10, Lkotlin/Pair;

    invoke-direct {v10, v6, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 83
    invoke-static {v12}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v0

    .line 84
    new-instance v6, Lew2;

    invoke-direct {v6, v5}, Lew2;-><init>(F)V

    invoke-interface {v8, v6}, Lh11;->then(Lh11;)Lh11;

    move-result-object v5

    .line 85
    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/ScreenTransition;->getIncoming()Ljava/util/List;

    move-result-object v2

    invoke-static {v5, v2, v3, v11}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;->applyAnimations(Lh11;Ljava/util/List;LXB;I)Lh11;

    move-result-object v2

    .line 86
    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 87
    filled-new-array {v10, v5}, [Lkotlin/Pair;

    move-result-object v0

    .line 88
    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    goto :goto_8

    .line 89
    :cond_10
    invoke-static {v12}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1;->invoke$lambda$4(LV31;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v0

    .line 90
    new-instance v2, Lkotlin/Pair;

    sget-object v5, Le11;->a:Le11;

    invoke-direct {v2, v0, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 91
    invoke-static {v2}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    .line 92
    :goto_8
    invoke-virtual {v3, v1}, LfC;->p(Z)V

    .line 93
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_17

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lkotlin/Pair;

    .line 94
    iget-object v5, v2, Lkotlin/Pair;->a:Ljava/lang/Object;

    .line 95
    check-cast v5, Lcom/adapty/ui/internal/ui/NavigationEntry;

    .line 96
    iget-object v2, v2, Lkotlin/Pair;->b:Ljava/lang/Object;

    .line 97
    check-cast v2, Lh11;

    .line 98
    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getEpoch()J

    move-result-wide v10

    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    .line 99
    iget-object v10, v3, LfC;->G:LfW1;

    .line 100
    iget v11, v10, LfW1;->g:I

    .line 101
    iget v12, v10, LfW1;->h:I

    if-ge v11, v12, :cond_11

    iget-object v12, v10, LfW1;->b:[I

    invoke-virtual {v10, v11, v12}, LfW1;->p(I[I)Ljava/lang/Object;

    move-result-object v10

    goto :goto_a

    :cond_11
    move-object/from16 v10, v17

    .line 102
    :goto_a
    invoke-static {v10, v6, v8}, Lgw2;->z(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Long;)Ljava/lang/Object;

    move-result-object v10

    if-nez v10, :cond_12

    .line 103
    new-instance v10, LoB0;

    invoke-direct {v10, v6, v8}, LoB0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_12
    const v6, 0x2aa10e93

    .line 104
    invoke-virtual {v3, v6, v10}, LfC;->V(ILjava/lang/Object;)V

    if-eqz v7, :cond_13

    move-object v6, v4

    goto :goto_b

    :cond_13
    move-object/from16 v6, v18

    .line 105
    :goto_b
    invoke-static {v1, v6}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v6

    .line 106
    iget-wide v10, v3, LfC;->T:J

    .line 107
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    move-result v8

    .line 108
    invoke-virtual {v3}, LfC;->l()Lsn1;

    move-result-object v10

    .line 109
    invoke-static {v3, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    .line 110
    sget-object v11, LUB;->S8:LTB;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    sget-object v11, LTB;->b:LQC;

    .line 112
    invoke-virtual {v3}, LfC;->c0()V

    .line 113
    iget-boolean v12, v3, LfC;->S:Z

    if-eqz v12, :cond_14

    .line 114
    invoke-virtual {v3, v11}, LfC;->k(Lte0;)V

    goto :goto_c

    .line 115
    :cond_14
    invoke-virtual {v3}, LfC;->m0()V

    .line 116
    :goto_c
    sget-object v11, LTB;->f:LAb;

    .line 117
    invoke-static {v3, v6, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 118
    sget-object v6, LTB;->e:LAb;

    .line 119
    invoke-static {v3, v10, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 120
    sget-object v6, LTB;->g:LAb;

    .line 121
    iget-boolean v10, v3, LfC;->S:Z

    if-nez v10, :cond_15

    .line 122
    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v10, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_16

    .line 123
    :cond_15
    invoke-static {v8, v3, v8, v6}, LLz;->s(ILfC;ILAb;)V

    .line 124
    :cond_16
    sget-object v6, LTB;->d:LAb;

    .line 125
    invoke-static {v3, v2, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 126
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalScreenInstance()Ldv1;

    move-result-object v2

    .line 127
    invoke-virtual {v2, v5}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v2

    .line 128
    new-instance v6, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$3$1;

    invoke-direct {v6, v5, v9, v13}, Lcom/adapty/ui/internal/ui/element/ScreenHolderElement$toComposable$1$1$3$1;-><init>(Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;Lkotlin/jvm/functions/Function1;)V

    const v5, 0x250e2a3d

    invoke-static {v3, v5, v6}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v5

    const/16 v6, 0x38

    invoke-static {v2, v5, v3, v6}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    const/4 v2, 0x1

    .line 129
    invoke-virtual {v3, v2}, LfC;->p(Z)V

    .line 130
    invoke-virtual {v3, v1}, LfC;->p(Z)V

    goto/16 :goto_9

    :cond_17
    const/4 v2, 0x1

    .line 131
    invoke-virtual {v3, v2}, LfC;->p(Z)V

    return-void
.end method
