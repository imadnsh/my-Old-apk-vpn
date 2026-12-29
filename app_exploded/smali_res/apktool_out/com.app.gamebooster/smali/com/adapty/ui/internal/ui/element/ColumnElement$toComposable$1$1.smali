.class final Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1;->invoke(LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "LHe0;"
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

.field final synthetic $verticalArrangement:LKh;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/ColumnElement;


# direct methods
.method public constructor <init>(LKh;Lcom/adapty/ui/internal/ui/element/ColumnElement;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKh;",
            "Lcom/adapty/ui/internal/ui/element/ColumnElement;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1;->$verticalArrangement:LKh;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/ColumnElement;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljq;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1;->invoke(Ljq;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ljq;LXB;I)V
    .locals 9

    const-string v0, "$this$BoxWithConstraints"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v0, p3, 0xe

    if-nez v0, :cond_1

    move-object v0, p2

    check-cast v0, LfC;

    invoke-virtual {v0, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr p3, v0

    :cond_1
    and-int/lit8 p3, p3, 0x5b

    const/16 v0, 0x12

    if-ne p3, v0, :cond_3

    .line 2
    move-object p3, p2

    check-cast p3, LfC;

    invoke-virtual {p3}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    .line 3
    :cond_2
    invoke-virtual {p3}, LfC;->R()V

    return-void

    .line 4
    :cond_3
    :goto_1
    check-cast p1, Lkq;

    .line 5
    iget-wide v0, p1, Lkq;->b:J

    .line 6
    invoke-static {v0, v1}, LqE;->g(J)I

    move-result p1

    const p3, 0x7fffffff

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eq p1, p3, :cond_4

    move v4, v1

    goto :goto_2

    :cond_4
    move v4, v0

    .line 7
    :goto_2
    sget-object p1, Le11;->a:Le11;

    const/high16 p3, 0x3f800000    # 1.0f

    .line 8
    invoke-static {p1, p3}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object p1

    .line 9
    invoke-static {p1, p3}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object p1

    .line 10
    iget-object p3, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1;->$verticalArrangement:LKh;

    .line 11
    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/ColumnElement;

    iget-object v7, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 12
    sget-object v3, LyV0;->n:LBn;

    .line 13
    invoke-static {p3, v3, p2, v0}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object p3

    .line 14
    invoke-static {p2}, Lrh0;->y(LXB;)I

    move-result v0

    .line 15
    move-object v8, p2

    check-cast v8, LfC;

    .line 16
    invoke-virtual {v8}, LfC;->l()Lsn1;

    move-result-object v3

    .line 17
    invoke-static {p2, p1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p1

    .line 18
    sget-object v5, LUB;->S8:LTB;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    sget-object v5, LTB;->b:LQC;

    .line 20
    invoke-virtual {v8}, LfC;->c0()V

    .line 21
    iget-boolean v6, v8, LfC;->S:Z

    if-eqz v6, :cond_5

    .line 22
    invoke-virtual {v8, v5}, LfC;->k(Lte0;)V

    goto :goto_3

    .line 23
    :cond_5
    invoke-virtual {v8}, LfC;->m0()V

    .line 24
    :goto_3
    sget-object v5, LTB;->f:LAb;

    .line 25
    invoke-static {p2, p3, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 26
    sget-object p3, LTB;->e:LAb;

    .line 27
    invoke-static {p2, v3, p3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 28
    sget-object p3, LTB;->g:LAb;

    .line 29
    iget-boolean v3, v8, LfC;->S:Z

    if-nez v3, :cond_6

    .line 30
    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    .line 31
    :cond_6
    invoke-static {v0, v8, v0, p3}, LLz;->s(ILfC;ILAb;)V

    .line 32
    :cond_7
    sget-object p3, LTB;->d:LAb;

    .line 33
    invoke-static {p2, p1, p3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 34
    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/ColumnElement;->getItems$adapty_ui_release()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    .line 35
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    move-object v3, p3

    check-cast v3, Lcom/adapty/ui/internal/ui/element/GridItem;

    .line 36
    new-instance v2, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1$1$1$1;

    sget-object v5, LdA;->a:LdA;

    const/4 v6, 0x6

    invoke-direct/range {v2 .. v7}, Lcom/adapty/ui/internal/ui/element/ColumnElement$toComposable$1$1$1$1$1;-><init>(Lcom/adapty/ui/internal/ui/element/GridItem;ZLbA;ILkotlin/jvm/functions/Function1;)V

    const p3, -0x66dd4f7

    invoke-static {p2, p3, v2}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object p3

    const/16 v0, 0x180

    invoke-static {v3, v7, p3, p2, v0}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->withActiveAnimations(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto :goto_4

    .line 37
    :cond_8
    invoke-virtual {v8, v1}, LfC;->p(Z)V

    return-void
.end method
