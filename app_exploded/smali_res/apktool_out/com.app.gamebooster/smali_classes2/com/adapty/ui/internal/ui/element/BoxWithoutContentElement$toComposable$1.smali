.class final Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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
.field final synthetic $modifier:Lh11;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement;Lh11;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement$toComposable$1;->$modifier:Lh11;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement$toComposable$1;->invoke(LXB;I)V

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
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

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
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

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
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement;->getAlign$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Align;

    move-result-object p2

    invoke-static {p2}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toComposeAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Lp7;

    move-result-object p2

    .line 15
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement$toComposable$1;->$modifier:Lh11;

    invoke-interface {v3, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWidthSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v1

    instance-of v1, v1, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;

    const/high16 v3, 0x3f800000    # 1.0f

    if-eqz v1, :cond_4

    goto :goto_1

    .line 17
    :cond_4
    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v0

    .line 18
    :goto_1
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v1

    instance-of v1, v1, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;

    if-eqz v1, :cond_5

    goto :goto_2

    .line 19
    :cond_5
    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object v0

    :goto_2
    const/4 v1, 0x0

    .line 20
    invoke-static {v1, p2}, Lbq;->d(ZLp7;)LnX0;

    move-result-object p2

    .line 21
    iget-wide v3, p1, LfC;->T:J

    .line 22
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    .line 23
    invoke-virtual {p1}, LfC;->l()Lsn1;

    move-result-object v3

    .line 24
    invoke-static {p1, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    .line 25
    sget-object v4, LUB;->S8:LTB;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    sget-object v4, LTB;->b:LQC;

    .line 27
    invoke-virtual {p1}, LfC;->c0()V

    .line 28
    iget-boolean v5, p1, LfC;->S:Z

    if-eqz v5, :cond_6

    .line 29
    invoke-virtual {p1, v4}, LfC;->k(Lte0;)V

    goto :goto_3

    .line 30
    :cond_6
    invoke-virtual {p1}, LfC;->m0()V

    .line 31
    :goto_3
    sget-object v4, LTB;->f:LAb;

    .line 32
    invoke-static {p1, p2, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 33
    sget-object p2, LTB;->e:LAb;

    .line 34
    invoke-static {p1, v3, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 35
    sget-object p2, LTB;->g:LAb;

    .line 36
    iget-boolean v3, p1, LfC;->S:Z

    if-nez v3, :cond_7

    .line 37
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v3, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_8

    .line 38
    :cond_7
    invoke-static {v1, p1, v1, p2}, LLz;->s(ILfC;ILAb;)V

    .line 39
    :cond_8
    sget-object p2, LTB;->d:LAb;

    .line 40
    invoke-static {p1, v0, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 41
    invoke-virtual {p1, v2}, LfC;->p(Z)V

    return-void
.end method
