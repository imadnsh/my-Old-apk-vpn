.class public final LTg;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Landroid/content/Context;

.field public final synthetic k:LVg;


# direct methods
.method public constructor <init>(LVg;Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LTg;->i:I

    .line 1
    iput-object p1, p0, LTg;->k:LVg;

    iput-object p2, p0, LTg;->j:Landroid/content/Context;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LVg;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LTg;->i:I

    .line 2
    iput-object p1, p0, LTg;->j:Landroid/content/Context;

    iput-object p2, p0, LTg;->k:LVg;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, LTg;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    goto :goto_1

    :cond_1
    :goto_0
    sget-object p2, LRC;->b:LD02;

    iget-object v0, p0, LTg;->j:Landroid/content/Context;

    invoke-virtual {p2, v0}, LD02;->a(Ljava/lang/Object;)Lfv1;

    move-result-object p2

    sget-object v1, LRC;->d:LD02;

    iget-object v2, p0, LTg;->k:LVg;

    iget-object v3, v2, LVg;->e:LLg;

    invoke-virtual {v1, v3}, LD02;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v1

    sget-object v3, LSC;->a:LYC;

    iget-object v4, v2, LVg;->j:LOl1;

    invoke-virtual {v4}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/os/Bundle;

    if-nez v4, :cond_2

    sget-object v4, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    :cond_2
    invoke-virtual {v3, v4}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v3

    sget-object v4, LRC;->c:LYC;

    iget-object v5, v2, LVg;->i:LOl1;

    invoke-virtual {v5}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v5}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v4

    filled-new-array {p2, v1, v3, v4}, [Lfv1;

    move-result-object p2

    new-instance v1, LTg;

    invoke-direct {v1, v2, v0}, LTg;-><init>(LVg;Landroid/content/Context;)V

    const v0, 0x64aba82f

    invoke-static {p1, v0, v1}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v0

    const/16 v1, 0x30

    invoke-static {p2, v0, p1, v1}, LGz0;->c([Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    sget-object v1, LTi2;->a:LTi2;

    if-ne p2, v0, :cond_4

    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {p2}, LfC;->R()V

    goto/16 :goto_5

    :cond_4
    :goto_2
    move-object v5, p1

    check-cast v5, LfC;

    const p1, 0x702cf9dc

    invoke-virtual {v5, p1}, LfC;->Z(I)V

    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LWB;->a:LZ81;

    if-ne p1, p2, :cond_5

    new-instance p1, LJV;

    const-wide/16 v2, 0x0

    invoke-direct {p1, v2, v3}, LJV;-><init>(J)V

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    invoke-virtual {v5, p1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    check-cast p1, LV31;

    const/4 v0, 0x0

    invoke-virtual {v5, v0}, LfC;->p(Z)V

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const v3, 0x702d0a3f

    invoke-virtual {v5, v3}, LfC;->Z(I)V

    iget-object v8, p0, LTg;->k:LVg;

    invoke-virtual {v5, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    iget-object v4, p0, LTg;->j:Landroid/content/Context;

    invoke-virtual {v5, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v3, v6

    invoke-virtual {v5, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v3, v6

    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    const/4 v9, 0x0

    if-nez v3, :cond_6

    if-ne v6, p2, :cond_7

    :cond_6
    new-instance v6, LSg;

    invoke-direct {v6, v8, v4, p1, v9}, LSg;-><init>(LVg;Landroid/content/Context;LV31;LyF;)V

    invoke-virtual {v5, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_7
    check-cast v6, Lkotlin/jvm/functions/Function2;

    invoke-virtual {v5, v0}, LfC;->p(Z)V

    invoke-static {v5, v2, v6}, Lje0;->K(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)LV31;

    move-result-object v2

    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_b

    const v2, -0x6a792d13

    invoke-virtual {v5, v2}, LfC;->Z(I)V

    const v2, 0x702da53e

    invoke-virtual {v5, v2}, LfC;->Z(I)V

    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, p2, :cond_8

    iget-object v2, v8, LVg;->d:LLg0;

    iget-object v3, v8, LVg;->e:LLg;

    new-instance v6, LZg;

    invoke-direct {v6, v3, v9, v2, v4}, LZg;-><init>(LLg;LyF;LLg0;Landroid/content/Context;)V

    new-instance v2, Lxv;

    const/4 v3, -0x2

    sget-object v4, Lcr;->a:Lcr;

    sget-object v7, Lp00;->a:Lp00;

    invoke-direct {v2, v6, v7, v3, v4}, Lxv;-><init>(Lkotlin/jvm/functions/Function2;LHG;ILcr;)V

    invoke-virtual {v5, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_8
    check-cast v2, Ly90;

    invoke-virtual {v5, v0}, LfC;->p(Z)V

    const/16 v6, 0x30

    const/4 v7, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v2 .. v7}, Lje0;->m(Ly90;Ljava/lang/Object;LHG;LXB;II)LV31;

    move-result-object v2

    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Lkotlin/jvm/functions/Function2;

    const v2, 0x702db35e

    invoke-virtual {v5, v2}, LfC;->Z(I)V

    if-nez v7, :cond_9

    goto :goto_3

    :cond_9
    iget-object v6, v8, LVg;->g:LxV1;

    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LJV;

    iget-wide v3, p1, LJV;->a:J

    const/4 v2, 0x0

    invoke-static/range {v2 .. v7}, Lgw2;->b(IJLXB;LxV1;Lkotlin/jvm/functions/Function2;)V

    move-object v9, v1

    :goto_3
    invoke-virtual {v5, v0}, LfC;->p(Z)V

    if-nez v9, :cond_a

    invoke-static {v5, v0}, LK8;->h(LXB;I)V

    :cond_a
    invoke-virtual {v5, v0}, LfC;->p(Z)V

    goto :goto_4

    :cond_b
    const p1, -0x6a75c3a0

    invoke-virtual {v5, p1}, LfC;->Z(I)V

    invoke-static {v5, v0}, LK8;->h(LXB;I)V

    invoke-virtual {v5, v0}, LfC;->p(Z)V

    :goto_4
    const p1, 0x702ddd43

    invoke-virtual {v5, p1}, LfC;->Z(I)V

    invoke-virtual {v5, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result p1

    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez p1, :cond_c

    if-ne v2, p2, :cond_d

    :cond_c
    new-instance v2, Lma;

    const/4 p1, 0x3

    invoke-direct {v2, v8, p1}, Lma;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v5, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_d
    check-cast v2, Lte0;

    invoke-virtual {v5, v0}, LfC;->p(Z)V

    invoke-static {v2, v5}, LGz0;->p(Lte0;LXB;)V

    :goto_5
    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
