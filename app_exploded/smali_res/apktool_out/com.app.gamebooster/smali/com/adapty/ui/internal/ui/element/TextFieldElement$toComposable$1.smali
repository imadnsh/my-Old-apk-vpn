.class final Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/TextFieldElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/TextFieldElement;Lkotlin/jvm/functions/Function1;Lh11;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/TextFieldElement;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->$modifier:Lh11;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public static final synthetic access$invoke$lambda$1(LV31;)LB82;
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->invoke$lambda$1(LV31;)LB82;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$invoke$lambda$17(LV31;)Z
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->invoke$lambda$17(LV31;)Z

    move-result p0

    return p0
.end method

.method public static final synthetic access$invoke$lambda$18(LV31;Z)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->invoke$lambda$18(LV31;Z)V

    return-void
.end method

.method public static final synthetic access$invoke$lambda$2(LV31;LB82;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->invoke$lambda$2(LV31;LB82;)V

    return-void
.end method

.method public static final synthetic access$invoke$lambda$6(LV31;)Z
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->invoke$lambda$6(LV31;)Z

    move-result p0

    return p0
.end method

.method public static final synthetic access$invoke$lambda$7(LV31;Z)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->invoke$lambda$7(LV31;Z)V

    return-void
.end method

.method private static final invoke$lambda$1(LV31;)LB82;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            ")",
            "LB82;"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LB82;

    return-object p0
.end method

.method private static final invoke$lambda$17(LV31;)Z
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

.method private static final invoke$lambda$18(LV31;Z)V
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

.method private static final invoke$lambda$2(LV31;LB82;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            "LB82;",
            ")V"
        }
    .end annotation

    invoke-interface {p0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method private static final invoke$lambda$6(LV31;)Z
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

.method private static final invoke$lambda$7(LV31;Z)V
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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 54

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    and-int/lit8 v2, p2, 0xb

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    .line 2
    move-object v2, v1

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_0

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

    move-result-object v3

    .line 5
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalScreenInstance()Ldv1;

    move-result-object v4

    .line 6
    check-cast v1, LfC;

    invoke-virtual {v1, v4}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v4

    .line 7
    move-object v9, v4

    check-cast v9, Lcom/adapty/ui/internal/ui/NavigationEntry;

    .line 8
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalUiEnabled()Ldv1;

    move-result-object v4

    .line 9
    invoke-virtual {v1, v4}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v4

    .line 10
    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    .line 11
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v5

    const/16 v6, 0x40

    invoke-static {v3, v5, v1, v6}, Lcom/adapty/ui/internal/script/StateHandlerKt;->get(Lcom/adapty/ui/internal/script/StateAccessor;Lcom/adapty/ui/internal/utils/Binding;LXB;I)Ljava/lang/Object;

    move-result-object v5

    instance-of v7, v5, Ljava/lang/String;

    const/4 v8, 0x0

    if-eqz v7, :cond_2

    check-cast v5, Ljava/lang/String;

    goto :goto_1

    :cond_2
    move-object v5, v8

    :goto_1
    if-nez v5, :cond_3

    const-string v5, ""

    .line 12
    :cond_3
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    .line 13
    sget-object v10, LWB;->a:LZ81;

    if-ne v7, v10, :cond_4

    .line 14
    new-instance v7, LB82;

    const-wide/16 v11, 0x0

    const/4 v13, 0x6

    invoke-direct {v7, v5, v11, v12, v13}, LB82;-><init>(Ljava/lang/String;JI)V

    invoke-static {v7}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v7

    .line 15
    invoke-virtual {v1, v7}, LfC;->j0(Ljava/lang/Object;)V

    .line 16
    :cond_4
    check-cast v7, LV31;

    .line 17
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    if-ne v11, v10, :cond_5

    .line 18
    new-instance v11, LRh;

    invoke-direct {v11}, LRh;-><init>()V

    .line 19
    invoke-virtual {v1, v11}, LfC;->j0(Ljava/lang/Object;)V

    .line 20
    :cond_5
    check-cast v11, LRh;

    .line 21
    new-instance v12, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;

    invoke-direct {v12, v11, v5, v7, v8}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;-><init>(LRh;Ljava/lang/String;LV31;LyF;)V

    invoke-static {v1, v5, v12}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 22
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v5

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getFocusId$adapty_ui_release()Ljava/lang/String;

    move-result-object v15

    const v5, -0x207f6f2c

    invoke-virtual {v1, v5}, LfC;->Z(I)V

    if-eqz v15, :cond_8

    .line 23
    invoke-virtual {v1, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    .line 24
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v5, :cond_6

    if-ne v12, v10, :cond_7

    .line 25
    :cond_6
    new-instance v12, LZa0;

    invoke-direct {v12}, LZa0;-><init>()V

    .line 26
    invoke-virtual {v1, v12}, LfC;->j0(Ljava/lang/Object;)V

    .line 27
    :cond_7
    check-cast v12, LZa0;

    goto :goto_2

    :cond_8
    move-object v12, v8

    .line 28
    :goto_2
    invoke-virtual {v1, v2}, LfC;->p(Z)V

    .line 29
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalFocusCommand()Ldv1;

    move-result-object v5

    .line 30
    invoke-virtual {v1, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    .line 31
    check-cast v5, Lcom/adapty/ui/internal/store/FocusCommand;

    .line 32
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v13

    if-ne v13, v10, :cond_9

    .line 33
    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v13}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v13

    .line 34
    invoke-virtual {v1, v13}, LfC;->j0(Ljava/lang/Object;)V

    .line 35
    :cond_9
    check-cast v13, LV31;

    const v14, -0x207f6e6e

    invoke-virtual {v1, v14}, LfC;->Z(I)V

    if-eqz v15, :cond_d

    if-eqz v12, :cond_d

    if-eqz v5, :cond_a

    .line 36
    invoke-virtual {v5}, Lcom/adapty/ui/internal/store/FocusCommand;->getFocusId()Ljava/lang/String;

    move-result-object v14

    goto :goto_3

    :cond_a
    move-object v14, v8

    :goto_3
    invoke-static {v14, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_d

    .line 37
    iget-object v14, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 38
    invoke-virtual {v1, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v16

    .line 39
    invoke-virtual {v1, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v17

    or-int v16, v16, v17

    .line 40
    invoke-virtual {v1, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v17

    or-int v16, v16, v17

    .line 41
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v16, :cond_b

    if-ne v6, v10, :cond_c

    .line 42
    :cond_b
    new-instance v6, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$2$1;

    invoke-direct {v6, v14, v12, v15, v8}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$2$1;-><init>(Lkotlin/jvm/functions/Function1;LZa0;Ljava/lang/String;LyF;)V

    .line 43
    invoke-virtual {v1, v6}, LfC;->j0(Ljava/lang/Object;)V

    .line 44
    :cond_c
    check-cast v6, Lkotlin/jvm/functions/Function2;

    .line 45
    invoke-static {v1, v5, v6}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 46
    :cond_d
    invoke-virtual {v1, v2}, LfC;->p(Z)V

    .line 47
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalCurrentFocusId()Ldv1;

    move-result-object v5

    .line 48
    invoke-virtual {v1, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    .line 49
    move-object v14, v5

    check-cast v14, Ljava/lang/String;

    const v5, -0x207f6ca0

    invoke-virtual {v1, v5}, LfC;->Z(I)V

    if-eqz v15, :cond_12

    if-eqz v12, :cond_12

    .line 50
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v10, :cond_e

    .line 51
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v5}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v5

    .line 52
    invoke-virtual {v1, v5}, LfC;->j0(Ljava/lang/Object;)V

    .line 53
    :cond_e
    check-cast v5, LV31;

    .line 54
    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    filled-new-array {v5, v14, v15, v6, v12}, [Ljava/lang/Object;

    move-result-object v16

    move/from16 v17, v2

    move-object/from16 p2, v8

    move/from16 v8, v17

    :goto_4
    const/4 v2, 0x5

    if-ge v8, v2, :cond_f

    .line 55
    aget-object v2, v16, v8

    invoke-virtual {v1, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    or-int v17, v17, v2

    add-int/lit8 v8, v8, 0x1

    goto :goto_4

    .line 56
    :cond_f
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v17, :cond_10

    if-ne v2, v10, :cond_11

    :cond_10
    move-object/from16 v17, v12

    goto :goto_5

    :cond_11
    move-object v8, v12

    move-object v12, v2

    move-object v2, v13

    goto :goto_6

    .line 57
    :goto_5
    new-instance v12, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$3$1;

    move-object/from16 v16, v6

    move-object v2, v13

    move-object v13, v5

    invoke-direct/range {v12 .. v17}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$3$1;-><init>(LV31;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/ui/internal/ui/element/TextFieldElement;LZa0;)V

    move-object/from16 v8, v17

    .line 58
    invoke-virtual {v1, v12}, LfC;->j0(Ljava/lang/Object;)V

    .line 59
    :goto_6
    check-cast v12, Lte0;

    .line 60
    invoke-static {v12, v1}, LGz0;->p(Lte0;LXB;)V

    :goto_7
    const/4 v5, 0x0

    goto :goto_8

    :cond_12
    move-object/from16 p2, v8

    move-object v8, v12

    move-object v2, v13

    goto :goto_7

    .line 61
    :goto_8
    invoke-virtual {v1, v5}, LfC;->p(Z)V

    .line 62
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getValidation$adapty_ui_release()Lcom/adapty/ui/internal/utils/OneWayBinding;

    move-result-object v5

    const v6, -0x207f6a95

    invoke-virtual {v1, v6}, LfC;->Z(I)V

    if-nez v5, :cond_13

    move-object/from16 v3, p2

    :goto_9
    const/4 v5, 0x0

    goto :goto_c

    :cond_13
    const/16 v12, 0x40

    .line 63
    invoke-static {v3, v5, v1, v12}, Lcom/adapty/ui/internal/script/StateHandlerKt;->get(Lcom/adapty/ui/internal/script/StateAccessor;Lcom/adapty/ui/internal/utils/Binding;LXB;I)Ljava/lang/Object;

    move-result-object v3

    .line 64
    instance-of v5, v3, Ljava/lang/Boolean;

    if-eqz v5, :cond_14

    check-cast v3, Ljava/lang/Boolean;

    goto :goto_a

    :cond_14
    move-object/from16 v3, p2

    :goto_a
    if-eqz v3, :cond_15

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    goto :goto_b

    :cond_15
    const/4 v3, 0x1

    .line 65
    :goto_b
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    goto :goto_9

    .line 66
    :goto_c
    invoke-virtual {v1, v5}, LfC;->p(Z)V

    if-eqz v3, :cond_16

    .line 67
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    goto :goto_d

    :cond_16
    const/4 v3, 0x1

    :goto_d
    if-nez v3, :cond_17

    .line 68
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getInvalidAttributes$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    move-result-object v3

    if-eqz v3, :cond_17

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getInvalidAttributes$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    move-result-object v3

    :goto_e
    const/4 v5, 0x0

    goto :goto_f

    :cond_17
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getAttributes$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    move-result-object v3

    goto :goto_e

    .line 69
    :goto_f
    invoke-static {v1, v5}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->resolveAssets(LXB;I)Ljava/util/Map;

    move-result-object v12

    .line 70
    sget-object v5, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->Companion:Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;

    const/16 v13, 0x1c8

    invoke-virtual {v5, v3, v12, v1, v13}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;->from(Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    move-result-object v3

    .line 71
    invoke-virtual {v3}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getFontSize()Ljava/lang/Float;

    move-result-object v14

    if-eqz v14, :cond_18

    invoke-virtual {v14}, Ljava/lang/Float;->floatValue()F

    move-result v14

    goto :goto_10

    :cond_18
    const/high16 v14, 0x41700000    # 15.0f

    .line 72
    :goto_10
    sget-object v15, LV82;->a:LYC;

    .line 73
    invoke-virtual {v1, v15}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v16

    .line 74
    move-object/from16 v19, v16

    check-cast v19, LF92;

    .line 75
    new-instance v34, LVo1;

    invoke-direct/range {v34 .. v34}, LVo1;-><init>()V

    const/16 p1, 0x1

    .line 76
    invoke-virtual {v3}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTextColor-QN2ZGVo()Lzz;

    move-result-object v6

    move/from16 v17, v14

    if-eqz v6, :cond_19

    .line 77
    iget-wide v13, v6, Lzz;->a:J

    :goto_11
    move-wide/from16 v20, v13

    goto :goto_12

    .line 78
    :cond_19
    sget-object v6, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->Companion:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Companion;

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Companion;->getDEFAULT_TEXT_COLOR-0d7_KjU()J

    move-result-wide v13

    goto :goto_11

    .line 79
    :goto_12
    invoke-virtual {v3}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getFontFamily()LIb0;

    move-result-object v24

    const-wide v13, 0x100000000L

    move/from16 v6, v17

    .line 80
    invoke-static {v6, v13, v14}, LyB2;->Q(FJ)J

    move-result-wide v22

    .line 81
    invoke-virtual {v3}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getLineHeight()Ljava/lang/Float;

    move-result-object v17

    if-eqz v17, :cond_1a

    move-object/from16 v36, v3

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Float;->floatValue()F

    move-result v3

    .line 82
    invoke-static {v3, v13, v14}, LyB2;->Q(FJ)J

    move-result-wide v25

    :goto_13
    move-wide/from16 v31, v25

    goto :goto_14

    :cond_1a
    move-object/from16 v36, v3

    .line 83
    sget-wide v25, LM92;->c:J

    goto :goto_13

    .line 84
    :goto_14
    invoke-virtual/range {v36 .. v36}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTextDecoration()Lv72;

    move-result-object v29

    .line 85
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getTextAlign$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    move-result-object v3

    invoke-static {v3}, Lcom/adapty/ui/internal/ui/attributes/TextAlignKt;->toComposeTextAlign(Lcom/adapty/ui/internal/ui/attributes/TextAlign;)I

    move-result v30

    .line 86
    invoke-virtual/range {v36 .. v36}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getLetterSpacing()Ljava/lang/Float;

    move-result-object v3

    if-eqz v3, :cond_1b

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    .line 87
    invoke-static {v3, v13, v14}, LyB2;->Q(FJ)J

    move-result-wide v25

    goto :goto_15

    .line 88
    :cond_1b
    sget-wide v25, LM92;->c:J

    :goto_15
    const/16 v33, 0x0

    const v35, 0xbd6f5c

    const-wide/16 v27, 0x0

    .line 89
    invoke-static/range {v19 .. v35}, LF92;->e(LF92;JJLIb0;JJLv72;IJLrO0;LVo1;I)LF92;

    move-result-object v3

    const/4 v13, 0x0

    .line 90
    invoke-static {v1, v13}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getResolveText(LXB;I)LIe0;

    move-result-object v14

    .line 91
    iget-object v13, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v13}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getPlaceholder$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;

    move-result-object v13

    move-object/from16 v21, v3

    const v3, -0x207f6623

    invoke-virtual {v1, v3}, LfC;->Z(I)V

    if-nez v13, :cond_1c

    move-object/from16 v13, p2

    :goto_16
    const/4 v5, 0x0

    goto/16 :goto_1e

    :cond_1c
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    .line 92
    invoke-virtual {v13}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;->getAttributes$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    move-result-object v13

    move-object/from16 v17, v3

    const/16 v3, 0x1c8

    invoke-virtual {v5, v13, v12, v1, v3}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;->from(Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    move-result-object v3

    .line 93
    invoke-virtual {v3}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getFontSize()Ljava/lang/Float;

    move-result-object v5

    if-eqz v5, :cond_1d

    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    move-result v5

    goto :goto_17

    :cond_1d
    move v5, v6

    .line 94
    :goto_17
    invoke-virtual {v1, v15}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    .line 95
    move-object/from16 v37, v6

    check-cast v37, LF92;

    .line 96
    new-instance v52, LVo1;

    invoke-direct/range {v52 .. v52}, LVo1;-><init>()V

    .line 97
    invoke-virtual {v3}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTextColor-QN2ZGVo()Lzz;

    move-result-object v6

    if-eqz v6, :cond_1e

    .line 98
    iget-wide v12, v6, Lzz;->a:J

    :goto_18
    move-wide/from16 v38, v12

    goto :goto_19

    .line 99
    :cond_1e
    sget-object v6, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->Companion:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Companion;

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Companion;->getDEFAULT_TEXT_COLOR-0d7_KjU()J

    move-result-wide v12

    goto :goto_18

    .line 100
    :goto_19
    invoke-virtual {v3}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getFontFamily()LIb0;

    move-result-object v42

    const-wide v12, 0x100000000L

    .line 101
    invoke-static {v5, v12, v13}, LyB2;->Q(FJ)J

    move-result-wide v40

    .line 102
    invoke-virtual {v3}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getLineHeight()Ljava/lang/Float;

    move-result-object v5

    if-eqz v5, :cond_1f

    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    move-result v5

    .line 103
    invoke-static {v5, v12, v13}, LyB2;->Q(FJ)J

    move-result-wide v5

    :goto_1a
    move-wide/from16 v49, v5

    goto :goto_1b

    .line 104
    :cond_1f
    sget-wide v5, LM92;->c:J

    goto :goto_1a

    .line 105
    :goto_1b
    invoke-virtual {v3}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTextDecoration()Lv72;

    move-result-object v47

    .line 106
    invoke-virtual/range {v17 .. v17}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getTextAlign$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    move-result-object v5

    invoke-static {v5}, Lcom/adapty/ui/internal/ui/attributes/TextAlignKt;->toComposeTextAlign(Lcom/adapty/ui/internal/ui/attributes/TextAlign;)I

    move-result v48

    .line 107
    invoke-virtual {v3}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getLetterSpacing()Ljava/lang/Float;

    move-result-object v3

    if-eqz v3, :cond_20

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    .line 108
    invoke-static {v3, v12, v13}, LyB2;->Q(FJ)J

    move-result-wide v5

    :goto_1c
    move-wide/from16 v43, v5

    goto :goto_1d

    .line 109
    :cond_20
    sget-wide v5, LM92;->c:J

    goto :goto_1c

    :goto_1d
    const/16 v51, 0x0

    const v53, 0xbd6f5c

    const-wide/16 v45, 0x0

    .line 110
    invoke-static/range {v37 .. v53}, LF92;->e(LF92;JJLIb0;JJLv72;IJLrO0;LVo1;I)LF92;

    move-result-object v3

    move-object v13, v3

    goto/16 :goto_16

    .line 111
    :goto_1e
    invoke-virtual {v1, v5}, LfC;->p(Z)V

    .line 112
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v10, :cond_21

    .line 113
    invoke-static/range {p2 .. p2}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v3

    .line 114
    invoke-virtual {v1, v3}, LfC;->j0(Ljava/lang/Object;)V

    .line 115
    :cond_21
    move-object v15, v3

    check-cast v15, LV31;

    .line 116
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getPlaceholder$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;

    move-result-object v3

    if-eqz v3, :cond_22

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;->getOnOverflow$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

    move-result-object v3

    goto :goto_1f

    :cond_22
    move-object/from16 v3, p2

    :goto_1f
    if-eqz v13, :cond_23

    .line 117
    iget-object v5, v13, LF92;->a:LPX1;

    .line 118
    iget-wide v5, v5, LPX1;->b:J

    .line 119
    new-instance v12, LM92;

    invoke-direct {v12, v5, v6}, LM92;-><init>(J)V

    goto :goto_20

    :cond_23
    move-object/from16 v12, p2

    .line 120
    :goto_20
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getMaxLines$adapty_ui_release()Ljava/lang/Integer;

    move-result-object v5

    .line 121
    sget-object v6, LTC;->h:LD02;

    .line 122
    invoke-virtual {v1, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LcR;

    .line 123
    invoke-interface {v6}, LcR;->d0()F

    move-result v6

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    filled-new-array {v3, v12, v5, v6}, [Ljava/lang/Object;

    move-result-object v3

    .line 124
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    move-object/from16 v16, v3

    const/4 v6, 0x0

    const/4 v12, 0x0

    :goto_21
    const/4 v3, 0x4

    if-ge v6, v3, :cond_24

    .line 125
    aget-object v3, v16, v6

    invoke-virtual {v1, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v12, v3

    add-int/lit8 v6, v6, 0x1

    goto :goto_21

    .line 126
    :cond_24
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v12, :cond_25

    if-ne v6, v10, :cond_26

    :cond_25
    move-object/from16 v6, p2

    goto :goto_22

    :cond_26
    move/from16 v22, v4

    goto :goto_26

    .line 127
    :goto_22
    invoke-interface {v15, v6}, LV31;->setValue(Ljava/lang/Object;)V

    if-eqz v13, :cond_27

    .line 128
    iget-object v6, v13, LF92;->a:LPX1;

    move/from16 v22, v4

    .line 129
    iget-wide v3, v6, LPX1;->b:J

    .line 130
    invoke-static {v3, v4}, LM92;->c(J)F

    move-result v3

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    goto :goto_23

    :cond_27
    move/from16 v22, v4

    const/4 v3, 0x0

    .line 131
    :goto_23
    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getPlaceholder$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;

    move-result-object v4

    if-eqz v4, :cond_28

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;->getOnOverflow$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

    move-result-object v4

    goto :goto_24

    :cond_28
    const/4 v4, 0x0

    :goto_24
    sget-object v5, Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;->SCALE:Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

    if-ne v4, v5, :cond_29

    if-eqz v3, :cond_29

    .line 132
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v4

    const v5, 0x3dcccccd    # 0.1f

    mul-float/2addr v4, v5

    const-wide v5, 0x100000000L

    .line 133
    invoke-static {v4, v5, v6}, LyB2;->Q(FJ)J

    move-result-wide v24

    .line 134
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    .line 135
    invoke-static {v3, v5, v6}, LyB2;->Q(FJ)J

    move-result-wide v26

    .line 136
    new-instance v3, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$phAutoSize$1$1;

    invoke-direct {v3, v15}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$phAutoSize$1$1;-><init>(LV31;)V

    const/16 v31, 0x4

    const/16 v32, 0x0

    sget-object v23, LV62;->a:LV62;

    const-wide/16 v28, 0x0

    move-object/from16 v30, v3

    invoke-static/range {v23 .. v32}, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSizeKt;->ScaleDownToFit-hd-i97E$default(LV62;JJJLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;

    move-result-object v3

    goto :goto_25

    :cond_29
    const/4 v3, 0x0

    .line 137
    :goto_25
    invoke-virtual {v1, v3}, LfC;->j0(Ljava/lang/Object;)V

    move-object v6, v3

    .line 138
    :goto_26
    move-object/from16 v16, v6

    check-cast v16, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;

    .line 139
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getKeyboardOptions$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;

    move-result-object v3

    .line 140
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v10, :cond_2a

    .line 141
    new-instance v4, LAq;

    invoke-direct {v4}, LAq;-><init>()V

    .line 142
    invoke-virtual {v1, v4}, LfC;->j0(Ljava/lang/Object;)V

    .line 143
    :cond_2a
    check-cast v4, Lxq;

    .line 144
    sget-object v5, LXt2;->w:Ljava/util/WeakHashMap;

    invoke-static {v1}, Lyj1;->g(LfC;)LXt2;

    move-result-object v5

    .line 145
    iget-object v5, v5, LXt2;->c:LHb;

    .line 146
    iget-object v5, v5, LHb;->d:LOl1;

    .line 147
    invoke-virtual {v5}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v10, :cond_2b

    .line 149
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v6}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v6

    .line 150
    invoke-virtual {v1, v6}, LfC;->j0(Ljava/lang/Object;)V

    .line 151
    :cond_2b
    check-cast v6, LV31;

    .line 152
    invoke-static {v6}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->invoke$lambda$17(LV31;)Z

    move-result v17

    invoke-static/range {v17 .. v17}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v12

    move-object/from16 v17, v3

    new-instance v3, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;

    move-object/from16 v20, v7

    const/4 v7, 0x0

    invoke-direct {v3, v6, v4, v7}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;-><init>(LV31;Lxq;LyF;)V

    invoke-static {v12, v5, v3, v1}, LGz0;->i(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LXB;)V

    const v3, -0x207f5df9

    invoke-virtual {v1, v3}, LfC;->Z(I)V

    .line 153
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->isEditor$adapty_ui_release()Z

    move-result v3

    if-nez v3, :cond_2c

    move/from16 v3, p1

    move-object/from16 v5, v17

    const/4 v7, 0x0

    move/from16 v17, v3

    goto/16 :goto_29

    .line 154
    :cond_2c
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getMinLines$adapty_ui_release()Ljava/lang/Integer;

    move-result-object v3

    if-eqz v3, :cond_2f

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getMaxLines$adapty_ui_release()Ljava/lang/Integer;

    move-result-object v3

    if-eqz v3, :cond_2f

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getMinLines$adapty_ui_release()Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getMaxLines$adapty_ui_release()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-le v3, v5, :cond_2f

    .line 155
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    .line 156
    invoke-virtual {v1, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    .line 157
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v5, :cond_2d

    if-ne v7, v10, :cond_2e

    .line 158
    :cond_2d
    new-instance v7, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$5$1;

    const/4 v5, 0x0

    invoke-direct {v7, v3, v5}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$5$1;-><init>(Lcom/adapty/ui/internal/ui/element/TextFieldElement;LyF;)V

    .line 159
    invoke-virtual {v1, v7}, LfC;->j0(Ljava/lang/Object;)V

    .line 160
    :cond_2e
    check-cast v7, Lkotlin/jvm/functions/Function2;

    .line 161
    sget-object v3, LTi2;->a:LTi2;

    invoke-static {v1, v3, v7}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 162
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getMaxLines$adapty_ui_release()Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    .line 163
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getMaxLines$adapty_ui_release()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    :goto_27
    move-object/from16 v7, v17

    move/from16 v17, v5

    move-object v5, v7

    const/4 v7, 0x0

    goto :goto_29

    .line 164
    :cond_2f
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getMinLines$adapty_ui_release()Ljava/lang/Integer;

    move-result-object v3

    if-eqz v3, :cond_30

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    goto :goto_28

    :cond_30
    move/from16 v3, p1

    .line 165
    :goto_28
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getMaxLines$adapty_ui_release()Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_31

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    goto :goto_27

    :cond_31
    const v5, 0x7fffffff

    goto :goto_27

    .line 166
    :goto_29
    invoke-virtual {v1, v7}, LfC;->p(Z)V

    .line 167
    invoke-static/range {v20 .. v20}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->invoke$lambda$1(LV31;)LB82;

    move-result-object v23

    .line 168
    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->isEditor$adapty_ui_release()Z

    move-result v7

    xor-int/lit8 v24, v7, 0x1

    .line 169
    new-instance v12, LAX1;

    invoke-virtual/range {v36 .. v36}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTextColor-QN2ZGVo()Lzz;

    move-result-object v7

    if-eqz v7, :cond_32

    move-object/from16 v25, v13

    move-object/from16 p2, v14

    .line 170
    iget-wide v13, v7, Lzz;->a:J

    goto :goto_2a

    :cond_32
    move-object/from16 v25, v13

    move-object/from16 p2, v14

    .line 171
    sget-wide v13, Lzz;->b:J

    .line 172
    :goto_2a
    invoke-direct {v12, v13, v14}, LAX1;-><init>(J)V

    .line 173
    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getSecureEntry$adapty_ui_release()Z

    move-result v7

    if-eqz v7, :cond_33

    new-instance v7, Lim1;

    .line 174
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    :goto_2b
    move-object/from16 v26, v7

    goto :goto_2c

    .line 175
    :cond_33
    sget-object v7, LTA1;->h:LqP1;

    goto :goto_2b

    :goto_2c
    if-eqz v5, :cond_34

    .line 176
    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;->getKeyboardType$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    move-result-object v7

    if-eqz v7, :cond_34

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->toCompose-PjHm6EE()I

    move-result v7

    goto :goto_2d

    :cond_34
    move/from16 v7, p1

    :goto_2d
    if-eqz v5, :cond_35

    .line 177
    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;->getSubmitButton$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;

    move-result-object v13

    if-eqz v13, :cond_35

    invoke-virtual {v13}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;->toCompose-eUduSuo()I

    move-result v13

    goto :goto_2e

    .line 178
    :cond_35
    iget-object v13, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v13}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->isEditor$adapty_ui_release()Z

    move-result v13

    if-eqz v13, :cond_36

    move/from16 v13, p1

    goto :goto_2e

    :cond_36
    const/4 v13, 0x7

    :goto_2e
    if-eqz v5, :cond_37

    .line 179
    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;->getAutoCapitalization$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    move-result-object v14

    if-eqz v14, :cond_37

    invoke-virtual {v14}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;->toCompose-IUNYP9k()I

    move-result v14

    :goto_2f
    move/from16 p1, v3

    goto :goto_30

    :cond_37
    const/4 v14, 0x0

    goto :goto_2f

    .line 180
    :goto_30
    new-instance v3, LDG0;

    move-object/from16 v27, v5

    const/16 v5, 0x72

    invoke-direct {v3, v14, v7, v13, v5}, LDG0;-><init>(IIII)V

    .line 181
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 182
    invoke-virtual {v1, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    .line 183
    invoke-virtual {v1, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v13, v14

    .line 184
    invoke-virtual {v1, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v13, v14

    .line 185
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v14

    if-nez v13, :cond_38

    if-ne v14, v10, :cond_39

    .line 186
    :cond_38
    new-instance v14, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$6$1;

    invoke-direct {v14, v5, v7, v9}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$6$1;-><init>(Lcom/adapty/ui/internal/ui/element/TextFieldElement;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    .line 187
    invoke-virtual {v1, v14}, LfC;->j0(Ljava/lang/Object;)V

    .line 188
    :cond_39
    move-object/from16 v29, v14

    check-cast v29, Lkotlin/jvm/functions/Function1;

    .line 189
    new-instance v28, LdG0;

    move-object/from16 v30, v29

    move-object/from16 v31, v29

    move-object/from16 v32, v29

    move-object/from16 v33, v29

    move-object/from16 v34, v29

    invoke-direct/range {v28 .. v34}, LdG0;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 190
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->$modifier:Lh11;

    const/high16 v7, 0x3f800000    # 1.0f

    .line 191
    invoke-static {v5, v7}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v5

    .line 192
    invoke-static {v5, v4}, LQF0;->p(Lh11;Lxq;)Lh11;

    move-result-object v4

    .line 193
    sget-object v5, Le11;->a:Le11;

    if-eqz v27, :cond_3a

    invoke-virtual/range {v27 .. v27}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;->getContentType$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    move-result-object v7

    if-eqz v7, :cond_3a

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->toCompose$adapty_ui_release()LiF;

    move-result-object v7

    if-eqz v7, :cond_3a

    new-instance v13, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$7$1;

    invoke-direct {v13, v7}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$7$1;-><init>(LiF;)V

    const/4 v7, 0x0

    .line 194
    invoke-static {v5, v7, v13}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v13

    if-nez v13, :cond_3b

    goto :goto_31

    :cond_3a
    const/4 v7, 0x0

    :goto_31
    move-object v13, v5

    .line 195
    :cond_3b
    invoke-interface {v4, v13}, Lh11;->then(Lh11;)Lh11;

    move-result-object v4

    if-eqz v8, :cond_3d

    .line 196
    invoke-static {v5, v8}, LFB1;->b0(Lh11;LZa0;)Lh11;

    move-result-object v8

    if-nez v8, :cond_3c

    goto :goto_32

    :cond_3c
    move-object v5, v8

    :cond_3d
    :goto_32
    invoke-interface {v4, v5}, Lh11;->then(Lh11;)Lh11;

    move-result-object v4

    .line 197
    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    filled-new-array {v6, v5, v8, v2}, [Ljava/lang/Object;

    move-result-object v13

    move-object/from16 v19, v3

    move v14, v7

    :goto_33
    const/4 v3, 0x4

    if-ge v7, v3, :cond_3e

    .line 198
    aget-object v3, v13, v7

    invoke-virtual {v1, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v14, v3

    add-int/lit8 v7, v7, 0x1

    goto :goto_33

    .line 199
    :cond_3e
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v14, :cond_3f

    if-ne v3, v10, :cond_40

    .line 200
    :cond_3f
    new-instance v3, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$9$1;

    invoke-direct {v3, v5, v8, v6, v2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$9$1;-><init>(Lcom/adapty/ui/internal/ui/element/TextFieldElement;Lkotlin/jvm/functions/Function1;LV31;LV31;)V

    .line 201
    invoke-virtual {v1, v3}, LfC;->j0(Ljava/lang/Object;)V

    .line 202
    :cond_40
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 203
    invoke-static {v4, v3}, LR81;->M(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v2

    .line 204
    new-instance v5, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$10;

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    move-object v7, v11

    move-object/from16 v10, v20

    invoke-direct/range {v5 .. v10}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$10;-><init>(Lcom/adapty/ui/internal/ui/element/TextFieldElement;LRh;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;LV31;)V

    move-object/from16 v18, v10

    .line 205
    new-instance v11, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;

    move-object v3, v12

    iget-object v12, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    move-object/from16 v14, p2

    move-object/from16 v13, v25

    invoke-direct/range {v11 .. v18}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;-><init>(Lcom/adapty/ui/internal/ui/element/TextFieldElement;LF92;LIe0;LV31;Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;ILV31;)V

    move/from16 v13, v17

    const v4, 0x65081c38

    invoke-static {v1, v4, v11}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v4

    move-object/from16 v9, v21

    const/16 v21, 0x0

    move/from16 v8, v22

    const/16 v22, 0x3010

    const/16 v16, 0x0

    const/16 v17, 0x0

    move/from16 v14, p1

    move-object/from16 v20, v1

    move-object v7, v2

    move-object/from16 v18, v3

    move-object v6, v5

    move-object/from16 v10, v19

    move-object/from16 v5, v23

    move/from16 v12, v24

    move-object/from16 v15, v26

    move-object/from16 v11, v28

    move-object/from16 v19, v4

    .line 206
    invoke-static/range {v5 .. v22}, Len;->a(LB82;Lkotlin/jvm/functions/Function1;Lh11;ZLF92;LDG0;LdG0;ZIILPp2;Lkotlin/jvm/functions/Function1;Ls31;LAX1;LwB;LXB;II)V

    return-void
.end method
