.class final Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;Lh11;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;",
            "Lh11;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1;->$modifier:Lh11;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 9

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

    :cond_1
    :goto_0
    const/4 p2, 0x0

    .line 4
    invoke-static {p1, p2}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->resolveState(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;

    move-result-object v0

    check-cast p1, LfC;

    const v1, 0x253e0c1c

    invoke-virtual {p1, v1}, LfC;->Z(I)V

    .line 5
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;->getSelected$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v1

    if-eqz v1, :cond_6

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;->isSelected$adapty_ui_release()Lcom/adapty/ui/internal/utils/OneWayBinding;

    move-result-object v1

    if-nez v1, :cond_2

    goto :goto_4

    .line 6
    :cond_2
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;->isSelected$adapty_ui_release()Lcom/adapty/ui/internal/utils/OneWayBinding;

    move-result-object v1

    const/16 v2, 0x40

    invoke-static {v0, v1, p1, v2}, Lcom/adapty/ui/internal/script/StateHandlerKt;->get(Lcom/adapty/ui/internal/script/StateAccessor;Lcom/adapty/ui/internal/utils/Binding;LXB;I)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/Boolean;

    if-eqz v1, :cond_3

    check-cast v0, Ljava/lang/Boolean;

    goto :goto_1

    :cond_3
    const/4 v0, 0x0

    :goto_1
    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_2

    :cond_4
    move v0, p2

    :goto_2
    if-eqz v0, :cond_5

    .line 7
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;->getSelected$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v0

    :goto_3
    move-object v8, v0

    goto :goto_5

    :cond_5
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;->getNormal$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v0

    goto :goto_3

    .line 8
    :cond_6
    :goto_4
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;->getNormal$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v0

    goto :goto_3

    .line 9
    :goto_5
    invoke-virtual {p1, p2}, LfC;->p(Z)V

    .line 10
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p2

    const/16 v0, 0x8

    invoke-static {p2, p1, v0}, Lcom/adapty/ui/internal/ui/PropProvidersKt;->rememberOpacityProvider(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/OpacityProvider;

    move-result-object v4

    .line 11
    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalScreenInstance()Ldv1;

    move-result-object p2

    .line 12
    invoke-virtual {p1, p2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p2

    .line 13
    move-object v7, p2

    check-cast v7, Lcom/adapty/ui/internal/ui/NavigationEntry;

    .line 14
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object p2

    .line 15
    sget-object v0, LWB;->a:LZ81;

    if-ne p2, v0, :cond_7

    .line 16
    invoke-static {p1}, Lvk;->d(LfC;)Lt31;

    move-result-object p2

    .line 17
    :cond_7
    move-object v2, p2

    check-cast v2, Ls31;

    .line 18
    invoke-static {}, Lcom/adapty/ui/internal/ui/PropProvidersKt;->getLocalOpacityProvider()Ldv1;

    move-result-object p2

    .line 19
    invoke-virtual {p2, v4}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object p2

    .line 20
    new-instance v1, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1;->$modifier:Lh11;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;

    invoke-direct/range {v1 .. v8}, Lcom/adapty/ui/internal/ui/element/LegacyButtonElement$toComposable$1$1;-><init>(Ls31;Lh11;Lcom/adapty/ui/internal/ui/element/OpacityProvider;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/LegacyButtonElement;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/element/UIElement;)V

    const v0, 0x52b8b7b6

    invoke-static {p1, v0, v1}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v0

    const/16 v1, 0x38

    invoke-static {p2, v0, p1, v1}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    return-void
.end method
