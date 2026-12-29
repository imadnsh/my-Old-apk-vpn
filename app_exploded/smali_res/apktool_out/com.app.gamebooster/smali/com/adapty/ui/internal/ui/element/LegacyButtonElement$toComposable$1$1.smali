.class final Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1;->invoke(LXB;I)V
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
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $interactionSource:Ls31;

.field final synthetic $item:Lcom/adapty/ui/internal/ui/element/UIElement;

.field final synthetic $modifier:Lh11;

.field final synthetic $opacityProvider:Lcom/adapty/ui/internal/ui/element/OpacityProvider;

.field final synthetic $screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;


# direct methods
.method public constructor <init>(Ls31;Lh11;Lcom/adapty/ui/internal/ui/element/OpacityProvider;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/element/UIElement;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls31;",
            "Lh11;",
            "Lcom/adapty/ui/internal/ui/element/OpacityProvider;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;->$interactionSource:Ls31;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;->$modifier:Lh11;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;->$opacityProvider:Lcom/adapty/ui/internal/ui/element/OpacityProvider;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;->$item:Lcom/adapty/ui/internal/ui/element/UIElement;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 13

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
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;->$interactionSource:Ls31;

    const/16 v0, 0x36

    sget-object v1, Le11;->a:Le11;

    invoke-static {v1, p2, p1, v0}, Lcom/adapty/ui/internal/ui/PressFeedbackKt;->buttonPressDim(Lh11;LSx0;LXB;I)Lh11;

    move-result-object p2

    .line 5
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;->$modifier:Lh11;

    invoke-interface {p2, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p2

    .line 6
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;->$opacityProvider:Lcom/adapty/ui/internal/ui/element/OpacityProvider;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;->$interactionSource:Ls31;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;->$item:Lcom/adapty/ui/internal/ui/element/UIElement;

    .line 7
    sget-object v6, LyV0;->b:LDn;

    const/4 v8, 0x0

    .line 8
    invoke-static {v8, v6}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v6

    .line 9
    invoke-static {p1}, Lrh0;->y(LXB;)I

    move-result v7

    .line 10
    move-object v9, p1

    check-cast v9, LfC;

    .line 11
    invoke-virtual {v9}, LfC;->l()Lsn1;

    move-result-object v10

    .line 12
    invoke-static {p1, p2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p2

    .line 13
    sget-object v11, LUB;->S8:LTB;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    sget-object v11, LTB;->b:LQC;

    .line 15
    invoke-virtual {v9}, LfC;->c0()V

    .line 16
    iget-boolean v12, v9, LfC;->S:Z

    if-eqz v12, :cond_2

    .line 17
    invoke-virtual {v9, v11}, LfC;->k(Lte0;)V

    goto :goto_1

    .line 18
    :cond_2
    invoke-virtual {v9}, LfC;->m0()V

    .line 19
    :goto_1
    sget-object v11, LTB;->f:LAb;

    .line 20
    invoke-static {p1, v6, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 21
    sget-object v6, LTB;->e:LAb;

    .line 22
    invoke-static {p1, v10, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 23
    sget-object v6, LTB;->g:LAb;

    .line 24
    iget-boolean v10, v9, LfC;->S:Z

    if-nez v10, :cond_3

    .line 25
    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v10, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_4

    .line 26
    :cond_3
    invoke-static {v7, v9, v7, v6}, LLz;->s(ILfC;ILAb;)V

    .line 27
    :cond_4
    sget-object v6, LTB;->d:LAb;

    .line 28
    invoke-static {p1, p2, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 29
    sget-object p2, LTA1;->b:LTA1;

    .line 30
    invoke-static {}, Lcom/adapty/ui/internal/ui/PropProvidersKt;->getLocalOpacityProvider()Ldv1;

    move-result-object v6

    const/4 v7, 0x0

    .line 31
    invoke-virtual {v6, v7}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v6

    .line 32
    new-instance v7, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1$1$1;

    invoke-direct {v7, v5, v1}, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1$1$1;-><init>(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;)V

    const v5, 0x76ba797c

    invoke-static {p1, v5, v7}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v5

    const/16 v7, 0x38

    invoke-static {v6, v5, p1, v7}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    .line 33
    invoke-virtual {p2}, LTA1;->o()Lh11;

    move-result-object p2

    .line 34
    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/OpacityProvider;->getAlpha()Ld02;

    move-result-object v0

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    const/4 v5, 0x0

    cmpl-float v0, v0, v5

    const/4 v10, 0x1

    if-lez v0, :cond_5

    move-object v0, v4

    move v4, v10

    goto :goto_2

    :cond_5
    move-object v0, v4

    move v4, v8

    .line 35
    :goto_2
    invoke-virtual {v9, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    .line 36
    invoke-virtual {v9, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    .line 37
    invoke-virtual {v9, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    .line 38
    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_6

    .line 39
    sget-object v5, LWB;->a:LZ81;

    if-ne v6, v5, :cond_7

    .line 40
    :cond_6
    new-instance v6, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1$1$2$1;

    invoke-direct {v6, v1, v3, v0}, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1$1$2$1;-><init>(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    .line 41
    invoke-virtual {v9, v6}, LfC;->j0(Ljava/lang/Object;)V

    .line 42
    :cond_7
    check-cast v6, Lte0;

    const/16 v7, 0x18

    const/4 v3, 0x0

    const/4 v5, 0x0

    move-object v1, p2

    .line 43
    invoke-static/range {v1 .. v7}, Ls81;->p(Lh11;Ls31;LHu0;ZLqJ1;Lte0;I)Lh11;

    move-result-object p2

    .line 44
    invoke-static {p2, p1, v8}, Lbq;->a(Lh11;LXB;I)V

    .line 45
    invoke-virtual {v9, v10}, LfC;->p(Z)V

    return-void
.end method
