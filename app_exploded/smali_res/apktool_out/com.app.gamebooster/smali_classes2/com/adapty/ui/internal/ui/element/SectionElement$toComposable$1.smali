.class final Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/SectionElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/SectionElement;


# direct methods
.method public constructor <init>(Lh11;Lcom/adapty/ui/internal/ui/element/SectionElement;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh11;",
            "Lcom/adapty/ui/internal/ui/element/SectionElement;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1;->$modifier:Lh11;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/SectionElement;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1;->invoke(LXB;I)V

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
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1;->$modifier:Lh11;

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/SectionElement;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 5
    sget-object v2, LyV0;->b:LDn;

    const/4 v3, 0x0

    .line 6
    invoke-static {v3, v2}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v2

    .line 7
    invoke-static {p1}, Lrh0;->y(LXB;)I

    move-result v3

    .line 8
    move-object v4, p1

    check-cast v4, LfC;

    .line 9
    invoke-virtual {v4}, LfC;->l()Lsn1;

    move-result-object v5

    .line 10
    invoke-static {p1, p2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p2

    .line 11
    sget-object v6, LUB;->S8:LTB;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    sget-object v6, LTB;->b:LQC;

    .line 13
    invoke-virtual {v4}, LfC;->c0()V

    .line 14
    iget-boolean v7, v4, LfC;->S:Z

    if-eqz v7, :cond_2

    .line 15
    invoke-virtual {v4, v6}, LfC;->k(Lte0;)V

    goto :goto_1

    .line 16
    :cond_2
    invoke-virtual {v4}, LfC;->m0()V

    .line 17
    :goto_1
    sget-object v6, LTB;->f:LAb;

    .line 18
    invoke-static {p1, v2, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 19
    sget-object v2, LTB;->e:LAb;

    .line 20
    invoke-static {p1, v5, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 21
    sget-object v2, LTB;->g:LAb;

    .line 22
    iget-boolean v5, v4, LfC;->S:Z

    if-nez v5, :cond_3

    .line 23
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_4

    .line 24
    :cond_3
    invoke-static {v3, v4, v3, v2}, LLz;->s(ILfC;ILAb;)V

    .line 25
    :cond_4
    sget-object v2, LTB;->d:LAb;

    .line 26
    invoke-static {p1, p2, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 27
    new-instance p2, Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1$1$1;

    invoke-direct {p2, v0, v1}, Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1$1$1;-><init>(Lcom/adapty/ui/internal/ui/element/SectionElement;Lkotlin/jvm/functions/Function1;)V

    const v1, -0x4f0b0bf

    invoke-static {p1, v1, p2}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object p2

    const/4 v1, 0x6

    invoke-static {v0, p2, p1, v1}, Lcom/adapty/ui/internal/ui/element/SectionElement;->access$renderSection(Lcom/adapty/ui/internal/ui/element/SectionElement;LHe0;LXB;I)V

    const/4 p1, 0x1

    .line 28
    invoke-virtual {v4, p1}, LfC;->p(Z)V

    return-void
.end method
