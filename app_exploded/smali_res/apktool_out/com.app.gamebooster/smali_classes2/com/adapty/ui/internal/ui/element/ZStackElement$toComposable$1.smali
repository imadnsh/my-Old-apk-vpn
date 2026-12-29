.class final Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/ZStackElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/ZStackElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/ZStackElement;Lh11;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/ZStackElement;",
            "Lh11;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ZStackElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1;->$modifier:Lh11;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1;->invoke(LXB;I)V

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

    .line 4
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ZStackElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/ZStackElement;->getAlign$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Align;

    move-result-object p2

    invoke-static {p2}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toComposeAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Lp7;

    move-result-object p2

    .line 5
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ZStackElement;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/ZStackElement;->getContent()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .line 6
    instance-of v1, v0, Ljava/util/Collection;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_2

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_1

    .line 7
    :cond_2
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/ui/element/UIElement;

    .line 8
    invoke-static {v1}, Lcom/adapty/ui/internal/ui/element/ZStackElementKt;->access$isHeightGreedy(Lcom/adapty/ui/internal/ui/element/UIElement;)Z

    move-result v1

    if-eqz v1, :cond_3

    move v3, v2

    .line 9
    :cond_4
    :goto_1
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/ZStackElement;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 10
    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1;->$modifier:Lh11;

    .line 11
    new-instance v5, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2;

    invoke-direct {v5, v3, p2}, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2;-><init>(ZLp7;)V

    .line 12
    invoke-static {p1}, Lrh0;->y(LXB;)I

    move-result p2

    .line 13
    move-object v3, p1

    check-cast v3, LfC;

    .line 14
    invoke-virtual {v3}, LfC;->l()Lsn1;

    move-result-object v6

    .line 15
    invoke-static {p1, v4}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v4

    .line 16
    sget-object v7, LUB;->S8:LTB;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    sget-object v7, LTB;->b:LQC;

    .line 18
    invoke-virtual {v3}, LfC;->c0()V

    .line 19
    iget-boolean v8, v3, LfC;->S:Z

    if-eqz v8, :cond_5

    .line 20
    invoke-virtual {v3, v7}, LfC;->k(Lte0;)V

    goto :goto_2

    .line 21
    :cond_5
    invoke-virtual {v3}, LfC;->m0()V

    .line 22
    :goto_2
    sget-object v7, LTB;->f:LAb;

    .line 23
    invoke-static {p1, v5, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 24
    sget-object v5, LTB;->e:LAb;

    .line 25
    invoke-static {p1, v6, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 26
    sget-object v5, LTB;->g:LAb;

    .line 27
    iget-boolean v6, v3, LfC;->S:Z

    if-nez v6, :cond_6

    .line 28
    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v6, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_7

    .line 29
    :cond_6
    invoke-static {p2, v3, p2, v5}, LLz;->s(ILfC;ILAb;)V

    .line 30
    :cond_7
    sget-object p2, LTB;->d:LAb;

    .line 31
    invoke-static {p1, v4, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 32
    invoke-static {}, Lcom/adapty/ui/internal/ui/attributes/DimSpecKt;->getLocalParentImposesHeight()Ldv1;

    move-result-object p2

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 33
    invoke-virtual {p2, v4}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object p2

    .line 34
    new-instance v4, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$1$1;

    invoke-direct {v4, v0, v1}, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$1$1;-><init>(Lcom/adapty/ui/internal/ui/element/ZStackElement;Lkotlin/jvm/functions/Function1;)V

    const v0, 0x4e204acd    # 6.7231418E8f

    invoke-static {p1, v0, v4}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v0

    const/16 v1, 0x38

    invoke-static {p2, v0, p1, v1}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    .line 35
    invoke-virtual {v3, v2}, LfC;->p(Z)V

    return-void
.end method
