.class final Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->withActiveAnimations(Lcom/adapty/ui/internal/ui/element/BaseProps;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;I)V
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
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $$dirty:I

.field final synthetic $baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

.field final synthetic $content:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/BaseProps;Lkotlin/jvm/functions/Function2;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/BaseProps;",
            "Lkotlin/jvm/functions/Function2;",
            "I)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$2;->$baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$2;->$content:Lkotlin/jvm/functions/Function2;

    iput p3, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$2;->$$dirty:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$2;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 6

    and-int/lit8 p2, p2, 0xb

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    .line 2
    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$2;->$baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getUiEnabled$adapty_ui_release()Lcom/adapty/ui/internal/utils/OneWayBinding;

    move-result-object p2

    .line 5
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalUiEnabled()Ldv1;

    move-result-object v0

    .line 6
    check-cast p1, LfC;

    invoke-virtual {p1, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const v1, -0x2dad009a

    invoke-virtual {p1, v1}, LfC;->Z(I)V

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz p2, :cond_3

    .line 8
    invoke-static {p1, v2}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->resolveState(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;

    move-result-object v3

    const/16 v4, 0x40

    invoke-static {v3, p2, p1, v4}, Lcom/adapty/ui/internal/script/StateHandlerKt;->get(Lcom/adapty/ui/internal/script/StateAccessor;Lcom/adapty/ui/internal/utils/Binding;LXB;I)Ljava/lang/Object;

    move-result-object p2

    instance-of v3, p2, Ljava/lang/Boolean;

    if-eqz v3, :cond_2

    check-cast p2, Ljava/lang/Boolean;

    goto :goto_1

    :cond_2
    const/4 p2, 0x0

    :goto_1
    if-eqz p2, :cond_3

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    goto :goto_2

    :cond_3
    move p2, v1

    .line 9
    :goto_2
    invoke-virtual {p1, v2}, LfC;->p(Z)V

    const v3, -0x2dacfff5

    .line 10
    invoke-virtual {p1, v3}, LfC;->Z(I)V

    .line 11
    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$2;->$baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    invoke-static {v3}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->hasOpacityAnimation(Lcom/adapty/ui/internal/ui/element/BaseProps;)Z

    move-result v3

    if-eqz v3, :cond_6

    .line 12
    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$2;->$baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    const/16 v4, 0x8

    invoke-static {v3, p1, v4}, Lcom/adapty/ui/internal/ui/PropProvidersKt;->rememberOpacityProvider(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/OpacityProvider;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/OpacityProvider;->getAlpha()Ld02;

    move-result-object v3

    .line 13
    invoke-virtual {p1, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    .line 14
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_4

    .line 15
    sget-object v4, LWB;->a:LZ81;

    if-ne v5, v4, :cond_5

    .line 16
    :cond_4
    new-instance v4, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$2$visible$1$1;

    invoke-direct {v4, v3}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$2$visible$1$1;-><init>(Ld02;)V

    invoke-static {v4}, Lje0;->t(Lte0;)LrR;

    move-result-object v5

    .line 17
    invoke-virtual {p1, v5}, LfC;->j0(Ljava/lang/Object;)V

    .line 18
    :cond_5
    check-cast v5, Ld02;

    .line 19
    invoke-interface {v5}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    goto :goto_3

    .line 20
    :cond_6
    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$2;->$baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getOpacity$adapty_ui_release()F

    move-result v3

    const/4 v4, 0x0

    cmpl-float v3, v3, v4

    if-lez v3, :cond_7

    move v3, v1

    goto :goto_3

    :cond_7
    move v3, v2

    .line 21
    :goto_3
    invoke-virtual {p1, v2}, LfC;->p(Z)V

    if-eqz v0, :cond_8

    if-eqz p2, :cond_8

    if-eqz v3, :cond_8

    goto :goto_4

    :cond_8
    move v1, v2

    :goto_4
    if-eq v1, v0, :cond_9

    const p2, -0x2dacfe9d

    .line 22
    invoke-virtual {p1, p2}, LfC;->Z(I)V

    .line 23
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalUiEnabled()Ldv1;

    move-result-object p2

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    .line 24
    invoke-virtual {p2, v0}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object p2

    .line 25
    new-instance v0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$2$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$2;->$content:Lkotlin/jvm/functions/Function2;

    iget v3, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$2;->$$dirty:I

    invoke-direct {v0, v1, v3}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$2$1;-><init>(Lkotlin/jvm/functions/Function2;I)V

    const v1, 0x5124cfae

    invoke-static {p1, v1, v0}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v0

    const/16 v1, 0x38

    .line 26
    invoke-static {p2, v0, p1, v1}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    .line 27
    invoke-virtual {p1, v2}, LfC;->p(Z)V

    return-void

    :cond_9
    const p2, -0x2dacfde2

    .line 28
    invoke-virtual {p1, p2}, LfC;->Z(I)V

    .line 29
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$2;->$content:Lkotlin/jvm/functions/Function2;

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$withActiveAnimations$2;->$$dirty:I

    shr-int/lit8 v0, v0, 0x6

    and-int/lit8 v0, v0, 0xe

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p2, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    invoke-virtual {p1, v2}, LfC;->p(Z)V

    return-void
.end method
