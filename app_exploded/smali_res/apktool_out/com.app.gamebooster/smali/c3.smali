.class public final Lc3;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lc3;->i:I

    iput-object p1, p0, Lc3;->j:Ljava/lang/Object;

    iput-object p2, p0, Lc3;->k:Ljava/lang/Object;

    iput-object p3, p0, Lc3;->l:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Ljb0;LVa0;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    const/4 v0, 0x6

    iput v0, p0, Lc3;->i:I

    .line 1
    iput-object p1, p0, Lc3;->j:Ljava/lang/Object;

    iput-object p2, p0, Lc3;->k:Ljava/lang/Object;

    check-cast p3, LEI0;

    iput-object p3, p0, Lc3;->l:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, Lc3;->i:I

    packed-switch v0, :pswitch_data_0

    iget-object p1, p0, Lc3;->j:Ljava/lang/Object;

    check-cast p1, LOb2;

    invoke-virtual {p1}, LOb2;->a()J

    move-result-wide v0

    iget-object v2, p0, Lc3;->k:Ljava/lang/Object;

    check-cast v2, LLb2;

    iget-wide v3, v2, LLb2;->b:J

    invoke-static {v0, v1, v3, v4}, LZX;->d(JJ)I

    move-result v0

    if-gez v0, :cond_2

    iget-wide v0, v2, LLb2;->b:J

    iget-object v2, p1, LOb2;->b:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v3, LMb2;

    invoke-direct {v3, v0, v1}, LMb2;-><init>(J)V

    :goto_0
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v3, v0}, LMb2;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    :cond_0
    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v0, :cond_0

    goto :goto_0

    :cond_2
    :goto_1
    new-instance v0, LWR1;

    iget-object v1, p0, Lc3;->l:Ljava/lang/Object;

    check-cast v1, LWx0;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LWR1;-><init>(LWx0;LyF;)V

    const/4 v1, 0x3

    invoke-static {p1, v2, v2, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Ljb0;

    iget-object v0, p0, Lc3;->j:Ljava/lang/Object;

    check-cast v0, Ljb0;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    const/4 p1, 0x0

    goto :goto_2

    :cond_3
    iget-object v0, p0, Lc3;->k:Ljava/lang/Object;

    check-cast v0, LVa0;

    iget-object v0, v0, LVa0;->c:Ljb0;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, Lc3;->l:Ljava/lang/Object;

    check-cast v0, LEI0;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    :goto_2
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Focus search landed at the root."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_1
    check-cast p1, Ld10;

    iget-object v0, p0, Lc3;->l:Ljava/lang/Object;

    check-cast v0, LP30;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    const/4 v1, 0x0

    if-eqz p1, :cond_7

    const/4 v2, 0x1

    if-eq p1, v2, :cond_6

    const/4 v2, 0x2

    if-ne p1, v2, :cond_5

    iget-object p1, v0, LP30;->a:Lee2;

    goto :goto_3

    :cond_5
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_6
    iget-object p1, p0, Lc3;->j:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, LGd2;

    goto :goto_3

    :cond_7
    iget-object p1, v0, LP30;->a:Lee2;

    :goto_3
    if-eqz v1, :cond_8

    iget-wide v0, v1, LGd2;->a:J

    goto :goto_4

    :cond_8
    sget-wide v0, LGd2;->b:J

    :goto_4
    new-instance p1, LGd2;

    invoke-direct {p1, v0, v1}, LGd2;-><init>(J)V

    return-object p1

    :pswitch_2
    check-cast p1, Lvi0;

    iget-object v0, p0, Lc3;->k:Ljava/lang/Object;

    check-cast v0, Ld02;

    iget-object v1, p0, Lc3;->j:Ljava/lang/Object;

    check-cast v1, Ld02;

    const/high16 v2, 0x3f800000    # 1.0f

    if-eqz v1, :cond_9

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    goto :goto_5

    :cond_9
    move v1, v2

    :goto_5
    check-cast p1, LBI1;

    invoke-virtual {p1, v1}, LBI1;->c(F)V

    if-eqz v0, :cond_a

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    goto :goto_6

    :cond_a
    move v1, v2

    :goto_6
    invoke-virtual {p1, v1}, LBI1;->o(F)V

    if-eqz v0, :cond_b

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v2

    :cond_b
    invoke-virtual {p1, v2}, LBI1;->q(F)V

    iget-object v0, p0, Lc3;->l:Ljava/lang/Object;

    check-cast v0, Ld02;

    if-eqz v0, :cond_c

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGd2;

    iget-wide v0, v0, LGd2;->a:J

    goto :goto_7

    :cond_c
    sget-wide v0, LGd2;->b:J

    :goto_7
    invoke-virtual {p1, v0, v1}, LBI1;->x(J)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_3
    check-cast p1, Lze2;

    move-object v0, p1

    check-cast v0, LNV;

    iget-object v1, p0, Lc3;->k:Ljava/lang/Object;

    check-cast v1, LNV;

    invoke-static {v1}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v1

    invoke-interface {v1}, LJj1;->getDragAndDropManager()LLV;

    move-result-object v1

    check-cast v1, Lm9;

    iget-object v1, v1, Lm9;->b:Lgi;

    invoke-virtual {v1, v0}, Lgi;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_d

    iget-object v1, p0, Lc3;->l:Ljava/lang/Object;

    check-cast v1, LOw2;

    invoke-static {v1}, Lth0;->A(LOw2;)J

    move-result-wide v1

    invoke-static {v0, v1, v2}, Lsh0;->g(LNV;J)Z

    move-result v0

    if-eqz v0, :cond_d

    iget-object v0, p0, Lc3;->j:Ljava/lang/Object;

    check-cast v0, LYE1;

    iput-object p1, v0, LYE1;->a:Ljava/lang/Object;

    sget-object p1, Lye2;->c:Lye2;

    goto :goto_8

    :cond_d
    sget-object p1, Lye2;->a:Lye2;

    :goto_8
    return-object p1

    :pswitch_4
    check-cast p1, LPU;

    iget-object p1, p0, Lc3;->j:Ljava/lang/Object;

    check-cast p1, LlX1;

    iget-object v0, p0, Lc3;->l:Ljava/lang/Object;

    check-cast v0, Lqc;

    new-instance v1, Lb3;

    const/4 v2, 0x1

    iget-object v3, p0, Lc3;->k:Ljava/lang/Object;

    invoke-direct {v1, p1, v3, v0, v2}, Lb3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object v1

    :pswitch_5
    check-cast p1, LIW;

    iget-object v0, p0, Lc3;->j:Ljava/lang/Object;

    check-cast v0, LEn2;

    iget-object v1, p0, Lc3;->k:Ljava/lang/Object;

    check-cast v1, Landroidx/compose/ui/node/LayoutNode;

    iget-object v2, p0, Lc3;->l:Ljava/lang/Object;

    check-cast v2, LEn2;

    invoke-interface {p1}, LIW;->h0()LHS;

    move-result-object p1

    invoke-virtual {p1}, LHS;->B()Ltu;

    move-result-object p1

    invoke-virtual {v0}, Lyb;->getView()Landroid/view/View;

    move-result-object v3

    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    move-result v3

    const/16 v4, 0x8

    if-eq v3, v4, :cond_10

    const/4 v3, 0x1

    iput-boolean v3, v0, Lyb;->y:Z

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    instance-of v3, v1, Landroidx/compose/ui/platform/AndroidComposeView;

    if-eqz v3, :cond_e

    check-cast v1, Landroidx/compose/ui/platform/AndroidComposeView;

    goto :goto_9

    :cond_e
    const/4 v1, 0x0

    :goto_9
    if-eqz v1, :cond_f

    invoke-static {p1}, Le8;->a(Ltu;)Landroid/graphics/Canvas;

    move-result-object p1

    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui()LDb;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2, p1}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    :cond_f
    const/4 p1, 0x0

    iput-boolean p1, v0, Lyb;->y:Z

    :cond_10
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_6
    check-cast p1, LPU;

    iget-object p1, p0, Lc3;->k:Ljava/lang/Object;

    check-cast p1, Lkotlin/jvm/functions/Function1;

    new-instance v0, La3;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, La3;-><init>(Ljava/lang/Object;I)V

    iget-object p1, p0, Lc3;->j:Ljava/lang/Object;

    check-cast p1, LXN0;

    invoke-interface {p1}, LXN0;->getLifecycle()LHN0;

    move-result-object v1

    invoke-virtual {v1, v0}, LHN0;->a(LWN0;)V

    iget-object v1, p0, Lc3;->l:Ljava/lang/Object;

    check-cast v1, Lte0;

    new-instance v2, Lb3;

    const/4 v3, 0x0

    invoke-direct {v2, v1, p1, v0, v3}, Lb3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object v2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
