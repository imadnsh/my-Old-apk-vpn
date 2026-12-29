.class public final LEL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/io/Serializable;


# direct methods
.method public constructor <init>(LHK0;ILSG;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LEL;->i:I

    .line 2
    iput-object p1, p0, LEL;->k:Ljava/lang/Object;

    iput p2, p0, LEL;->j:I

    iput-object p3, p0, LEL;->l:Ljava/lang/Object;

    iput-object p4, p0, LEL;->m:Ljava/lang/Object;

    iput-object p5, p0, LEL;->n:Ljava/io/Serializable;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljb0;Ljb0;Ljava/lang/Object;ILc3;I)V
    .locals 0

    .line 1
    iput p6, p0, LEL;->i:I

    iput-object p1, p0, LEL;->k:Ljava/lang/Object;

    iput-object p2, p0, LEL;->l:Ljava/lang/Object;

    iput-object p3, p0, LEL;->m:Ljava/lang/Object;

    iput p4, p0, LEL;->j:I

    iput-object p5, p0, LEL;->n:Ljava/io/Serializable;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LEL;->i:I

    const/4 v1, 0x0

    iget-object v2, p0, LEL;->n:Ljava/io/Serializable;

    iget v3, p0, LEL;->j:I

    iget-object v4, p0, LEL;->m:Ljava/lang/Object;

    iget-object v5, p0, LEL;->l:Ljava/lang/Object;

    iget-object v6, p0, LEL;->k:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lyn;

    check-cast v6, Ljb0;

    check-cast v5, Ljb0;

    invoke-static {v5}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v0

    invoke-interface {v0}, LJj1;->getFocusOwner()LTa0;

    move-result-object v0

    check-cast v0, LVa0;

    invoke-virtual {v0}, LVa0;->f()Ljb0;

    move-result-object v0

    if-eq v6, v0, :cond_0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    goto :goto_0

    :cond_0
    check-cast v4, LiE1;

    check-cast v2, Lc3;

    invoke-static {v3, v2, v5, v4}, LY51;->N(ILc3;Ljb0;LiE1;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    if-nez v0, :cond_1

    invoke-interface {p1}, Lyn;->a()Z

    move-result p1

    if-nez p1, :cond_2

    :cond_1
    move-object v1, v2

    :cond_2
    :goto_0
    return-object v1

    :pswitch_0
    check-cast p1, Lyn;

    check-cast v6, Ljb0;

    check-cast v5, Ljb0;

    invoke-static {v5}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v0

    invoke-interface {v0}, LJj1;->getFocusOwner()LTa0;

    move-result-object v0

    check-cast v0, LVa0;

    invoke-virtual {v0}, LVa0;->f()Ljb0;

    move-result-object v0

    if-eq v6, v0, :cond_3

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    goto :goto_1

    :cond_3
    check-cast v4, Ljb0;

    check-cast v2, Lc3;

    invoke-static {v5, v4, v3, v2}, Lth0;->V(Ljb0;Ljb0;ILc3;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    if-nez v0, :cond_4

    invoke-interface {p1}, Lyn;->a()Z

    move-result p1

    if-nez p1, :cond_5

    :cond_4
    move-object v1, v2

    :cond_5
    :goto_1
    return-object v1

    :pswitch_1
    check-cast p1, LYP1;

    check-cast v6, LHK0;

    iget-object v0, v6, LHK0;->d:LzK0;

    iget-object v0, v0, LzK0;->b:LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    if-eq v0, v3, :cond_7

    invoke-virtual {v6}, LHK0;->g()LwK0;

    move-result-object v0

    iget-object v0, v0, LwK0;->m:Ljava/lang/Object;

    invoke-static {v0}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LxK0;

    if-eqz v0, :cond_6

    iget v0, v0, LxK0;->a:I

    if-ne v0, v3, :cond_6

    goto :goto_2

    :cond_6
    sget-object v0, Ls00;->a:Ls00;

    goto :goto_3

    :cond_7
    :goto_2
    check-cast v5, LSG;

    check-cast v4, Ljava/lang/String;

    check-cast v2, Ljava/lang/String;

    sget v0, LNL;->a:F

    new-instance v0, LLL;

    const/4 v1, 0x1

    invoke-direct {v0, v6, v5, v1}, LLL;-><init>(LHK0;LSG;I)V

    new-instance v1, LLL;

    const/4 v3, 0x0

    invoke-direct {v1, v6, v5, v3}, LLL;-><init>(LHK0;LSG;I)V

    new-instance v3, LgI;

    invoke-direct {v3, v4, v0}, LgI;-><init>(Ljava/lang/String;Lte0;)V

    new-instance v0, LgI;

    invoke-direct {v0, v2, v1}, LgI;-><init>(Ljava/lang/String;Lte0;)V

    filled-new-array {v3, v0}, [LgI;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    :goto_3
    sget-object v1, LWP1;->a:[LqF0;

    sget-object v1, LJP1;->x:LXP1;

    sget-object v2, LWP1;->a:[LqF0;

    const/16 v3, 0x1d

    aget-object v2, v2, v3

    invoke-interface {p1, v1, v0}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
