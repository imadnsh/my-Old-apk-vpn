.class final Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1;->invoke(LXB;I)V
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

.field final synthetic $enabled:Z

.field final synthetic $interactionSource:Ls31;

.field final synthetic $modifier:Lh11;

.field final synthetic $opacityProvider:Lcom/adapty/ui/internal/ui/element/OpacityProvider;

.field final synthetic $screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/ButtonElement;


# direct methods
.method public constructor <init>(ZLh11;Ls31;Lcom/adapty/ui/internal/ui/element/OpacityProvider;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/ButtonElement;Lcom/adapty/ui/internal/ui/NavigationEntry;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lh11;",
            "Ls31;",
            "Lcom/adapty/ui/internal/ui/element/OpacityProvider;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/ui/element/ButtonElement;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            ")V"
        }
    .end annotation

    iput-boolean p1, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->$enabled:Z

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->$modifier:Lh11;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->$interactionSource:Ls31;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->$opacityProvider:Lcom/adapty/ui/internal/ui/element/OpacityProvider;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/ButtonElement;

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->invoke(LXB;I)V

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
    iget-boolean p2, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->$enabled:Z

    if-eqz p2, :cond_2

    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->$modifier:Lh11;

    goto :goto_1

    :cond_2
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->$modifier:Lh11;

    const v0, 0x3ecccccd    # 0.4f

    invoke-static {p2, v0}, Lsh0;->n(Lh11;F)Lh11;

    move-result-object p2

    .line 5
    :goto_1
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->$interactionSource:Ls31;

    const/16 v1, 0x36

    sget-object v2, Le11;->a:Le11;

    invoke-static {v2, v0, p1, v1}, Lcom/adapty/ui/internal/ui/PressFeedbackKt;->buttonPressDim(Lh11;LSx0;LXB;I)Lh11;

    move-result-object v0

    .line 6
    invoke-interface {v0, p2}, Lh11;->then(Lh11;)Lh11;

    move-result-object v1

    .line 7
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->$opacityProvider:Lcom/adapty/ui/internal/ui/element/OpacityProvider;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/OpacityProvider;->getAlpha()Ld02;

    move-result-object p2

    invoke-interface {p2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    move-result p2

    const/4 v0, 0x0

    cmpl-float p2, p2, v0

    const/4 v0, 0x0

    const/4 v8, 0x1

    if-lez p2, :cond_3

    iget-boolean p2, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->$enabled:Z

    if-eqz p2, :cond_3

    move v4, v8

    goto :goto_2

    :cond_3
    move v4, v0

    .line 8
    :goto_2
    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->$interactionSource:Ls31;

    .line 9
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/ButtonElement;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    .line 10
    check-cast p1, LfC;

    invoke-virtual {p1, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    .line 11
    invoke-virtual {p1, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v6, v7

    .line 12
    invoke-virtual {p1, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v6, v7

    .line 13
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_4

    .line 14
    sget-object v6, LWB;->a:LZ81;

    if-ne v7, v6, :cond_5

    .line 15
    :cond_4
    new-instance v7, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1$1$1;

    invoke-direct {v7, p2, v3, v5}, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1$1$1;-><init>(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/ButtonElement;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    .line 16
    invoke-virtual {p1, v7}, LfC;->j0(Ljava/lang/Object;)V

    .line 17
    :cond_5
    move-object v6, v7

    check-cast v6, Lte0;

    const/16 v7, 0x18

    const/4 v3, 0x0

    const/4 v5, 0x0

    .line 18
    invoke-static/range {v1 .. v7}, Ls81;->p(Lh11;Ls31;LHu0;ZLqJ1;Lte0;I)Lh11;

    move-result-object p2

    .line 19
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/ButtonElement;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 20
    sget-object v3, LyV0;->b:LDn;

    .line 21
    invoke-static {v0, v3}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v0

    .line 22
    iget-wide v3, p1, LfC;->T:J

    .line 23
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    .line 24
    invoke-virtual {p1}, LfC;->l()Lsn1;

    move-result-object v4

    .line 25
    invoke-static {p1, p2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p2

    .line 26
    sget-object v5, LUB;->S8:LTB;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    sget-object v5, LTB;->b:LQC;

    .line 28
    invoke-virtual {p1}, LfC;->c0()V

    .line 29
    iget-boolean v6, p1, LfC;->S:Z

    if-eqz v6, :cond_6

    .line 30
    invoke-virtual {p1, v5}, LfC;->k(Lte0;)V

    goto :goto_3

    .line 31
    :cond_6
    invoke-virtual {p1}, LfC;->m0()V

    .line 32
    :goto_3
    sget-object v5, LTB;->f:LAb;

    .line 33
    invoke-static {p1, v0, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 34
    sget-object v0, LTB;->e:LAb;

    .line 35
    invoke-static {p1, v4, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 36
    sget-object v0, LTB;->g:LAb;

    .line 37
    iget-boolean v4, p1, LfC;->S:Z

    if-nez v4, :cond_7

    .line 38
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_8

    .line 39
    :cond_7
    invoke-static {v3, p1, v3, v0}, LLz;->s(ILfC;ILAb;)V

    .line 40
    :cond_8
    sget-object v0, LTB;->d:LAb;

    .line 41
    invoke-static {p1, p2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 42
    invoke-static {}, Lcom/adapty/ui/internal/ui/PropProvidersKt;->getLocalOpacityProvider()Ldv1;

    move-result-object p2

    const/4 v0, 0x0

    .line 43
    invoke-virtual {p2, v0}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object p2

    .line 44
    new-instance v0, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1$2$1;

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/element/ButtonElement$toComposable$1$1$2$1;-><init>(Lcom/adapty/ui/internal/ui/element/ButtonElement;Lkotlin/jvm/functions/Function1;)V

    const v1, -0x2a819a24

    invoke-static {p1, v1, v0}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v0

    const/16 v1, 0x38

    invoke-static {p2, v0, p1, v1}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    .line 45
    invoke-virtual {p1, v8}, LfC;->p(Z)V

    return-void
.end method
