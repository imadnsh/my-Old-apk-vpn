.class final Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/BoxElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/BoxElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/BoxElement;Lh11;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/BoxElement;",
            "Lh11;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/BoxElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1;->$modifier:Lh11;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 11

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
    invoke-static {}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->getLocalOverflowAnchorHorizontal()Ldv1;

    move-result-object p2

    .line 5
    check-cast p1, LfC;

    invoke-virtual {p1, p2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p2

    .line 6
    check-cast p2, Ll7;

    .line 7
    invoke-static {}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->getLocalOverflowAnchorVertical()Ldv1;

    move-result-object v0

    .line 8
    invoke-virtual {p1, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    .line 9
    check-cast v0, Ln7;

    .line 10
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/BoxElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/BoxElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWidthSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v1

    instance-of v1, v1, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;

    const/4 v2, 0x1

    sget-object v3, Le11;->a:Le11;

    if-eqz v1, :cond_2

    .line 11
    invoke-static {v3, p2, v2}, Landroidx/compose/foundation/layout/b;->u(Lh11;Ll7;Z)Lh11;

    move-result-object v3

    .line 12
    :cond_2
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/BoxElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/BoxElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p2

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object p2

    instance-of p2, p2, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;

    if-eqz p2, :cond_3

    .line 13
    invoke-static {v3, v0, v2}, Landroidx/compose/foundation/layout/b;->r(Lh11;Ln7;Z)Lh11;

    move-result-object v3

    .line 14
    :cond_3
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/BoxElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/BoxElement;->getAlign$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Align;

    move-result-object p2

    invoke-static {p2}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toComposeAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Lp7;

    move-result-object p2

    .line 15
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/BoxElement;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/BoxElement;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/BoxElement;

    .line 16
    invoke-virtual {p1, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    .line 17
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    const/4 v5, 0x0

    if-nez v0, :cond_4

    .line 18
    sget-object v0, LWB;->a:LZ81;

    if-ne v4, v0, :cond_6

    .line 19
    :cond_4
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/BoxElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v0

    instance-of v0, v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;

    if-eqz v0, :cond_5

    .line 20
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/BoxElement;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v0

    instance-of v0, v0, Lcom/adapty/ui/internal/ui/element/BoxElement;

    if-eqz v0, :cond_5

    .line 21
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/BoxElement;->getContent()Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object v0

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->hugBoxChainEndsInText(Lcom/adapty/ui/internal/ui/element/UIElement;)Z

    move-result v0

    if-eqz v0, :cond_5

    move v0, v2

    goto :goto_1

    :cond_5
    move v0, v5

    .line 22
    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    .line 23
    invoke-virtual {p1, v4}, LfC;->j0(Ljava/lang/Object;)V

    .line 24
    :cond_6
    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    .line 25
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1;->$modifier:Lh11;

    invoke-interface {v3, v1}, Lh11;->then(Lh11;)Lh11;

    move-result-object v1

    .line 26
    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/BoxElement;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 27
    invoke-static {v5, p2}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v6

    .line 28
    iget-wide v7, p1, LfC;->T:J

    .line 29
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    .line 30
    invoke-virtual {p1}, LfC;->l()Lsn1;

    move-result-object v8

    .line 31
    invoke-static {p1, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    .line 32
    sget-object v9, LUB;->S8:LTB;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    sget-object v9, LTB;->b:LQC;

    .line 34
    invoke-virtual {p1}, LfC;->c0()V

    .line 35
    iget-boolean v10, p1, LfC;->S:Z

    if-eqz v10, :cond_7

    .line 36
    invoke-virtual {p1, v9}, LfC;->k(Lte0;)V

    goto :goto_2

    .line 37
    :cond_7
    invoke-virtual {p1}, LfC;->m0()V

    .line 38
    :goto_2
    sget-object v9, LTB;->f:LAb;

    .line 39
    invoke-static {p1, v6, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 40
    sget-object v6, LTB;->e:LAb;

    .line 41
    invoke-static {p1, v8, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 42
    sget-object v6, LTB;->g:LAb;

    .line 43
    iget-boolean v8, p1, LfC;->S:Z

    if-nez v8, :cond_8

    .line 44
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_9

    .line 45
    :cond_8
    invoke-static {v7, p1, v7, v6}, LLz;->s(ILfC;ILAb;)V

    .line 46
    :cond_9
    sget-object v6, LTB;->d:LAb;

    .line 47
    invoke-static {p1, v1, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 48
    invoke-static {}, LUv2;->x()LXO0;

    move-result-object v1

    .line 49
    invoke-static {}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->getLocalContentAlignment()Ldv1;

    move-result-object v6

    .line 50
    invoke-virtual {v6, p2}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v6

    .line 51
    invoke-virtual {v1, v6}, LXO0;->add(Ljava/lang/Object;)Z

    .line 52
    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/BoxElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v6

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWidthSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v6

    if-eqz v6, :cond_a

    .line 53
    invoke-static {}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->getLocalOverflowAnchorHorizontal()Ldv1;

    move-result-object v6

    invoke-static {p2}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toHorizontalAlignmentOrCenter(Lp7;)Ll7;

    move-result-object v7

    .line 54
    invoke-virtual {v6, v7}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v6

    .line 55
    invoke-virtual {v1, v6}, LXO0;->add(Ljava/lang/Object;)Z

    .line 56
    :cond_a
    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/BoxElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v6

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v6

    if-eqz v6, :cond_b

    .line 57
    invoke-static {}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->getLocalOverflowAnchorVertical()Ldv1;

    move-result-object v6

    invoke-static {p2}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toVerticalAlignmentOrCenter(Lp7;)Ln7;

    move-result-object v7

    .line 58
    invoke-virtual {v6, v7}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v6

    .line 59
    invoke-virtual {v1, v6}, LXO0;->add(Ljava/lang/Object;)Z

    .line 60
    :cond_b
    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/BoxElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v6

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v6

    instance-of v6, v6, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;

    if-nez v6, :cond_c

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/BoxElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v6

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v6

    instance-of v6, v6, Lcom/adapty/ui/internal/ui/attributes/DimSpec$FillMax;

    if-eqz v6, :cond_d

    .line 61
    :cond_c
    invoke-static {}, Lcom/adapty/ui/internal/ui/attributes/DimSpecKt;->getLocalParentImposesHeight()Ldv1;

    move-result-object v6

    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 62
    invoke-virtual {v6, v7}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v6

    .line 63
    invoke-virtual {v1, v6}, LXO0;->add(Ljava/lang/Object;)Z

    .line 64
    :cond_d
    invoke-static {v1}, LUv2;->n(LXO0;)LXO0;

    move-result-object v1

    .line 65
    new-array v5, v5, [Lfv1;

    invoke-virtual {v1, v5}, LXO0;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    .line 66
    check-cast v1, [Lfv1;

    array-length v5, v1

    invoke-static {v1, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Lfv1;

    .line 67
    new-instance v5, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1$1$1;

    invoke-direct {v5, v0, p2, v3, v4}, Lcom/adapty/ui/internal/ui/element/BoxElement$toComposable$1$1$1;-><init>(ZLp7;Lcom/adapty/ui/internal/ui/element/BoxElement;Lkotlin/jvm/functions/Function1;)V

    const p2, 0x7f100570

    invoke-static {p1, p2, v5}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object p2

    const/16 v0, 0x38

    .line 68
    invoke-static {v1, p2, p1, v0}, LGz0;->c([Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    .line 69
    invoke-virtual {p1, v2}, LfC;->p(Z)V

    return-void
.end method
