.class final Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/GridItem;->toComposableInColumn(LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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

.field final synthetic $this_toComposableInColumn:LbA;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/GridItem;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/GridItem;Lh11;Lkotlin/jvm/functions/Function1;LbA;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/GridItem;",
            "Lh11;",
            "Lkotlin/jvm/functions/Function1;",
            "LbA;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1;->this$0:Lcom/adapty/ui/internal/ui/element/GridItem;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1;->$modifier:Lh11;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1;->$this_toComposableInColumn:LbA;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 10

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
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1;->this$0:Lcom/adapty/ui/internal/ui/element/GridItem;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/GridItem;->getAlign$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Align;

    move-result-object p2

    invoke-static {p2}, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->toComposeAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Lp7;

    move-result-object p2

    .line 5
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1;->$modifier:Lh11;

    const/high16 v1, 0x3f800000    # 1.0f

    .line 6
    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1;->this$0:Lcom/adapty/ui/internal/ui/element/GridItem;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1;->$this_toComposableInColumn:LbA;

    const/4 v4, 0x0

    .line 8
    invoke-static {v4, p2}, Lbq;->d(ZLp7;)LnX0;

    move-result-object p2

    .line 9
    invoke-static {p1}, Lrh0;->y(LXB;)I

    move-result v5

    .line 10
    move-object v7, p1

    check-cast v7, LfC;

    .line 11
    invoke-virtual {v7}, LfC;->l()Lsn1;

    move-result-object v6

    .line 12
    invoke-static {p1, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    .line 13
    sget-object v8, LUB;->S8:LTB;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    sget-object v8, LTB;->b:LQC;

    .line 15
    invoke-virtual {v7}, LfC;->c0()V

    .line 16
    iget-boolean v9, v7, LfC;->S:Z

    if-eqz v9, :cond_2

    .line 17
    invoke-virtual {v7, v8}, LfC;->k(Lte0;)V

    goto :goto_1

    .line 18
    :cond_2
    invoke-virtual {v7}, LfC;->m0()V

    .line 19
    :goto_1
    sget-object v8, LTB;->f:LAb;

    .line 20
    invoke-static {p1, p2, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 21
    sget-object p2, LTB;->e:LAb;

    .line 22
    invoke-static {p1, v6, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 23
    sget-object p2, LTB;->g:LAb;

    .line 24
    iget-boolean v6, v7, LfC;->S:Z

    if-nez v6, :cond_3

    .line 25
    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v6, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4

    .line 26
    :cond_3
    invoke-static {v5, v7, v5, p2}, LLz;->s(ILfC;ILAb;)V

    .line 27
    :cond_4
    sget-object p2, LTB;->d:LAb;

    .line 28
    invoke-static {p1, v0, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 29
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/GridItem;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p2

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object p2

    const/4 v0, 0x1

    if-nez p2, :cond_5

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/GridItem;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p2

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWeight$adapty_ui_release()Ljava/lang/Float;

    move-result-object p2

    if-eqz p2, :cond_6

    :cond_5
    move v4, v0

    .line 30
    :cond_6
    new-instance p2, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1;

    invoke-direct {p2, v1, v2, v3}, Lcom/adapty/ui/internal/ui/element/GridItem$toComposableInColumn$1$1$1;-><init>(Lcom/adapty/ui/internal/ui/element/GridItem;Lkotlin/jvm/functions/Function1;LbA;)V

    const v2, 0x712fb95f

    invoke-static {p1, v2, p2}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object p2

    const/16 v6, 0x186

    const/4 v2, 0x1

    move-object v5, p1

    move v3, v4

    move-object v4, p2

    .line 31
    invoke-static/range {v1 .. v6}, Lcom/adapty/ui/internal/ui/element/GridItem;->access$provideOverflowAnchors(Lcom/adapty/ui/internal/ui/element/GridItem;ZZLkotlin/jvm/functions/Function2;LXB;I)V

    .line 32
    invoke-virtual {v7, v0}, LfC;->p(Z)V

    return-void
.end method
