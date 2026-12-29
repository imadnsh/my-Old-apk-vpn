.class final Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->invoke(LXB;I)V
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

.field final synthetic $horizontalAlignment:Ll7;

.field final synthetic $verticalArrangement:LKh;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;


# direct methods
.method public constructor <init>(LKh;Ll7;Lcom/adapty/ui/internal/ui/element/VStackElement;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKh;",
            "Ll7;",
            "Lcom/adapty/ui/internal/ui/element/VStackElement;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$1;->$verticalArrangement:LKh;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$1;->$horizontalAlignment:Ll7;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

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

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$1;->invoke(Ljq;LXB;I)V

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

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eq p1, p3, :cond_4

    move v5, v0

    goto :goto_2

    :cond_4
    move v5, v1

    .line 7
    :goto_2
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$1;->$verticalArrangement:LKh;

    .line 8
    iget-object p3, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$1;->$horizontalAlignment:Ll7;

    .line 9
    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/VStackElement;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 10
    invoke-static {p1, p3, p2, v1}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object p1

    .line 11
    invoke-static {p2}, Lrh0;->y(LXB;)I

    move-result p3

    .line 12
    move-object v1, p2

    check-cast v1, LfC;

    .line 13
    invoke-virtual {v1}, LfC;->l()Lsn1;

    move-result-object v3

    .line 14
    sget-object v6, Le11;->a:Le11;

    invoke-static {p2, v6}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v6

    .line 15
    sget-object v7, LUB;->S8:LTB;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    sget-object v7, LTB;->b:LQC;

    .line 17
    invoke-virtual {v1}, LfC;->c0()V

    .line 18
    iget-boolean v8, v1, LfC;->S:Z

    if-eqz v8, :cond_5

    .line 19
    invoke-virtual {v1, v7}, LfC;->k(Lte0;)V

    goto :goto_3

    .line 20
    :cond_5
    invoke-virtual {v1}, LfC;->m0()V

    .line 21
    :goto_3
    sget-object v7, LTB;->f:LAb;

    .line 22
    invoke-static {p2, p1, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 23
    sget-object p1, LTB;->e:LAb;

    .line 24
    invoke-static {p2, v3, p1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 25
    sget-object p1, LTB;->g:LAb;

    .line 26
    iget-boolean v3, v1, LfC;->S:Z

    if-nez v3, :cond_6

    .line 27
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v3, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    .line 28
    :cond_6
    invoke-static {p3, v1, p3, p1}, LLz;->s(ILfC;ILAb;)V

    .line 29
    :cond_7
    sget-object p1, LTB;->d:LAb;

    .line 30
    invoke-static {p2, v6, p1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 31
    sget-object v3, LdA;->a:LdA;

    const/4 v7, 0x6

    move-object v6, p2

    .line 32
    invoke-static/range {v2 .. v7}, Lcom/adapty/ui/internal/ui/element/VStackElement;->access$renderContent(Lcom/adapty/ui/internal/ui/element/VStackElement;LbA;Lkotlin/jvm/functions/Function1;ZLXB;I)V

    .line 33
    invoke-virtual {v1, v0}, LfC;->p(Z)V

    return-void
.end method
