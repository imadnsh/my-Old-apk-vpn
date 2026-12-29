.class final Lcom/adapty/ui/internal/ui/element/LegacyColumnElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/LegacyColumnElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/LegacyColumnElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/LegacyColumnElement;Lh11;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/LegacyColumnElement;",
            "Lh11;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/LegacyColumnElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LegacyColumnElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/LegacyColumnElement$toComposable$1;->$modifier:Lh11;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/LegacyColumnElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/LegacyColumnElement$toComposable$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 8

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
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/LegacyColumnElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LegacyColumnElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/LegacyColumnElement;->getSpacing$adapty_ui_release()Ljava/lang/Float;

    move-result-object p2

    if-eqz p2, :cond_2

    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result p2

    .line 5
    new-instance v0, LGV;

    invoke-direct {v0, p2}, LGV;-><init>(F)V

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_1
    if-eqz v0, :cond_3

    .line 6
    sget-object p2, LLh;->a:LV81;

    .line 7
    iget p2, v0, LGV;->a:F

    .line 8
    invoke-static {p2}, LLh;->g(F)LJh;

    move-result-object p2

    goto :goto_2

    .line 9
    :cond_3
    sget-object p2, LLh;->c:LW81;

    .line 10
    :goto_2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/LegacyColumnElement$toComposable$1;->$modifier:Lh11;

    .line 11
    sget-object v1, LVy0;->a:LVy0;

    invoke-static {v0, v1}, Lgw2;->h0(Lh11;LVy0;)Lh11;

    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/LegacyColumnElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/LegacyColumnElement;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/LegacyColumnElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 13
    sget-object v3, LyV0;->n:LBn;

    const/4 v4, 0x0

    .line 14
    invoke-static {p2, v3, p1, v4}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object p2

    .line 15
    invoke-static {p1}, Lrh0;->y(LXB;)I

    move-result v3

    .line 16
    move-object v4, p1

    check-cast v4, LfC;

    .line 17
    invoke-virtual {v4}, LfC;->l()Lsn1;

    move-result-object v5

    .line 18
    invoke-static {p1, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    .line 19
    sget-object v6, LUB;->S8:LTB;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    sget-object v6, LTB;->b:LQC;

    .line 21
    invoke-virtual {v4}, LfC;->c0()V

    .line 22
    iget-boolean v7, v4, LfC;->S:Z

    if-eqz v7, :cond_4

    .line 23
    invoke-virtual {v4, v6}, LfC;->k(Lte0;)V

    goto :goto_3

    .line 24
    :cond_4
    invoke-virtual {v4}, LfC;->m0()V

    .line 25
    :goto_3
    sget-object v6, LTB;->f:LAb;

    .line 26
    invoke-static {p1, p2, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 27
    sget-object p2, LTB;->e:LAb;

    .line 28
    invoke-static {p1, v5, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 29
    sget-object p2, LTB;->g:LAb;

    .line 30
    iget-boolean v5, v4, LfC;->S:Z

    if-nez v5, :cond_5

    .line 31
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6

    .line 32
    :cond_5
    invoke-static {v3, v4, v3, p2}, LLz;->s(ILfC;ILAb;)V

    .line 33
    :cond_6
    sget-object p2, LTB;->d:LAb;

    .line 34
    invoke-static {p1, v0, p2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 35
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/LegacyColumnElement;->getItems$adapty_ui_release()Ljava/util/List;

    move-result-object p2

    check-cast p2, Ljava/lang/Iterable;

    .line 36
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_4
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/element/GridItem;

    .line 37
    new-instance v1, Lcom/adapty/ui/internal/ui/element/LegacyColumnElement$toComposable$1$1$1$1;

    sget-object v3, LdA;->a:LdA;

    const/4 v5, 0x6

    invoke-direct {v1, v0, v3, v2, v5}, Lcom/adapty/ui/internal/ui/element/LegacyColumnElement$toComposable$1$1$1$1;-><init>(Lcom/adapty/ui/internal/ui/element/GridItem;LbA;Lkotlin/jvm/functions/Function1;I)V

    const v3, 0x2cb155db

    invoke-static {p1, v3, v1}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v1

    const/16 v3, 0x180

    invoke-static {v0, v2, v1, p1, v3}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->withActiveAnimations(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto :goto_4

    :cond_7
    const/4 p1, 0x1

    .line 38
    invoke-virtual {v4, p1}, LfC;->p(Z)V

    return-void
.end method
