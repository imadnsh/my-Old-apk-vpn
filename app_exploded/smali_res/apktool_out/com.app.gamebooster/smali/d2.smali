.class public final Ld2;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput p1, p0, Ld2;->a:I

    iput-object p2, p0, Ld2;->b:Ljava/lang/Object;

    iput-object p3, p0, Ld2;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    iget v0, p0, Ld2;->a:I

    const/16 v1, 0x24

    const/16 v2, 0x2e

    const/4 v3, 0x2

    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x1

    packed-switch v0, :pswitch_data_0

    check-cast p1, LOF0;

    iget-object p1, p1, LOF0;->a:Landroid/view/KeyEvent;

    iget-object v0, p0, Ld2;->b:Ljava/lang/Object;

    check-cast v0, LSa0;

    invoke-virtual {p1}, Landroid/view/InputEvent;->getDevice()Landroid/view/InputDevice;

    move-result-object v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v2, 0x201

    invoke-virtual {v1, v2}, Landroid/view/InputDevice;->supportsSource(I)Z

    move-result v2

    if-nez v2, :cond_1

    goto/16 :goto_0

    :cond_1
    invoke-virtual {v1}, Landroid/view/InputDevice;->isVirtual()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getSource()I

    move-result v1

    const v2, 0x2000001

    if-eq v1, v2, :cond_2

    goto :goto_0

    :cond_2
    invoke-static {p1}, LQF0;->F(Landroid/view/KeyEvent;)I

    move-result v1

    if-ne v1, v3, :cond_9

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getSource()I

    move-result v1

    const/16 v2, 0x101

    if-ne v1, v2, :cond_3

    goto :goto_0

    :cond_3
    const/16 v1, 0x13

    invoke-static {v1, p1}, LpY0;->d(ILandroid/view/KeyEvent;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/4 p1, 0x5

    check-cast v0, LVa0;

    invoke-virtual {v0, p1, v7}, LVa0;->g(IZ)Z

    move-result v6

    goto :goto_0

    :cond_4
    const/16 v1, 0x14

    invoke-static {v1, p1}, LpY0;->d(ILandroid/view/KeyEvent;)Z

    move-result v1

    if-eqz v1, :cond_5

    const/4 p1, 0x6

    check-cast v0, LVa0;

    invoke-virtual {v0, p1, v7}, LVa0;->g(IZ)Z

    move-result v6

    goto :goto_0

    :cond_5
    const/16 v1, 0x15

    invoke-static {v1, p1}, LpY0;->d(ILandroid/view/KeyEvent;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/4 p1, 0x3

    check-cast v0, LVa0;

    invoke-virtual {v0, p1, v7}, LVa0;->g(IZ)Z

    move-result v6

    goto :goto_0

    :cond_6
    const/16 v1, 0x16

    invoke-static {v1, p1}, LpY0;->d(ILandroid/view/KeyEvent;)Z

    move-result v1

    if-eqz v1, :cond_7

    check-cast v0, LVa0;

    invoke-virtual {v0, v4, v7}, LVa0;->g(IZ)Z

    move-result v6

    goto :goto_0

    :cond_7
    const/16 v0, 0x17

    invoke-static {v0, p1}, LpY0;->d(ILandroid/view/KeyEvent;)Z

    move-result p1

    if-eqz p1, :cond_9

    iget-object p1, p0, Ld2;->c:Ljava/lang/Object;

    check-cast p1, LeN0;

    iget-object p1, p1, LeN0;->c:LuX1;

    if-eqz p1, :cond_8

    check-cast p1, LPQ;

    invoke-virtual {p1}, LPQ;->b()V

    :cond_8
    move v6, v7

    :cond_9
    :goto_0
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, Lmt;

    iget-object v0, p0, Ld2;->b:Ljava/lang/Object;

    check-cast v0, LK8;

    iget-object v1, p0, Ld2;->c:Ljava/lang/Object;

    check-cast v1, Lmt;

    const-string v2, "second"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1, p1}, LK8;->x(Lmt;Lmt;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, [Ljava/lang/Object;

    const-string v0, "<destruct>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    aget-object p1, p1, v6

    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, Ld2;->b:Ljava/lang/Object;

    check-cast v0, LXw;

    iget-object v0, v0, LXw;->j:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LC20;

    iget-object v2, p0, Ld2;->c:Ljava/lang/Object;

    check-cast v2, LB20;

    invoke-virtual {v1, v2, p1}, LC20;->a(LB20;Ljava/lang/String;)V

    goto :goto_1

    :cond_a
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    iget-object v0, p0, Ld2;->b:Ljava/lang/Object;

    check-cast v0, LgL0;

    iget-object v3, v0, LlL0;->b:LTs;

    iget-object v4, p0, Ld2;->c:Ljava/lang/Object;

    check-cast v4, LTs;

    iget-object v6, v4, LTs;->b:Ljava/lang/Object;

    check-cast v6, LsA0;

    check-cast p1, LcL0;

    const-string v7, "request"

    invoke-static {p1, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v7, Lkx;

    iget-object v0, v0, LgL0;->o:LaL0;

    iget-object v8, v0, LVj1;->f:LRc0;

    iget-object v9, p1, LcL0;->a:Lo41;

    invoke-direct {v7, v8, v9}, Lkx;-><init>(LRc0;Lo41;)V

    iget-object p1, p1, LcL0;->b:LnF1;

    if-eqz p1, :cond_d

    iget-object v8, v6, LsA0;->c:Lty2;

    iget-object v9, v3, LTs;->b:Ljava/lang/Object;

    check-cast v9, LsA0;

    iget-object v9, v9, LsA0;->d:LbS;

    invoke-virtual {v9}, LbS;->c()LMR;

    move-result-object v9

    iget-object v9, v9, LMR;->c:Ljava/lang/Object;

    check-cast v9, LTA1;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Lo01;->g:Lo01;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v10, "metadataVersion"

    invoke-static {v9, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LnF1;->c()LRc0;

    move-result-object v9

    if-eqz v9, :cond_c

    iget-object v9, v9, LRc0;->a:LSc0;

    iget-object v9, v9, LSc0;->a:Ljava/lang/String;

    if-nez v9, :cond_b

    goto :goto_2

    :cond_b
    iget-object v8, v8, Lty2;->a:Ljava/lang/Object;

    check-cast v8, Ljava/lang/ClassLoader;

    invoke-static {v9, v8}, LsC2;->X(Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object v8

    if-eqz v8, :cond_c

    invoke-static {v8}, LLV1;->p(Ljava/lang/Class;)LEF1;

    move-result-object v8

    if-eqz v8, :cond_c

    new-instance v9, LT41;

    const/16 v10, 0x11

    invoke-direct {v9, v8, v10}, LT41;-><init>(Ljava/lang/Object;I)V

    goto :goto_3

    :cond_c
    :goto_2
    move-object v9, v5

    goto :goto_3

    :cond_d
    iget-object v8, v6, LsA0;->c:Lty2;

    iget-object v9, v3, LTs;->b:Ljava/lang/Object;

    check-cast v9, LsA0;

    iget-object v9, v9, LsA0;->d:LbS;

    invoke-virtual {v9}, LbS;->c()LMR;

    move-result-object v9

    iget-object v9, v9, LMR;->c:Ljava/lang/Object;

    check-cast v9, LTA1;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Lo01;->g:Lo01;

    invoke-virtual {v8, v7, v9}, Lty2;->e(Lkx;Lo01;)LT41;

    move-result-object v9

    :goto_3
    if-eqz v9, :cond_e

    iget-object v8, v9, LT41;->b:Ljava/lang/Object;

    check-cast v8, LEF1;

    goto :goto_4

    :cond_e
    move-object v8, v5

    :goto_4
    if-eqz v8, :cond_f

    iget-object v9, v8, LEF1;->a:Ljava/lang/Class;

    invoke-static {v9}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v9

    goto :goto_5

    :cond_f
    move-object v9, v5

    :goto_5
    if-eqz v9, :cond_10

    invoke-virtual {v9}, Lkx;->g()Z

    move-result v10

    if-nez v10, :cond_1c

    iget-boolean v9, v9, Lkx;->c:Z

    if-eqz v9, :cond_10

    goto/16 :goto_b

    :cond_10
    sget-object v9, LeL0;->i:LeL0;

    if-nez v8, :cond_11

    goto :goto_7

    :cond_11
    iget-object v10, v8, LEF1;->b:LjI0;

    iget-object v10, v10, LjI0;->a:LiI0;

    sget-object v11, LiI0;->e:LiI0;

    if-ne v10, v11, :cond_13

    iget-object v3, v3, LTs;->b:Ljava/lang/Object;

    check-cast v3, LsA0;

    iget-object v3, v3, LsA0;->d:LbS;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3, v8}, LbS;->g(LEF1;)LZw;

    move-result-object v10

    if-nez v10, :cond_12

    move-object v3, v5

    goto :goto_6

    :cond_12
    invoke-virtual {v3}, LbS;->c()LMR;

    move-result-object v3

    iget-object v3, v3, LMR;->t:Ljava/lang/Object;

    check-cast v3, Lix;

    iget-object v8, v8, LEF1;->a:Ljava/lang/Class;

    invoke-static {v8}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v8

    invoke-virtual {v3, v8, v10}, Lix;->a(Lkx;LZw;)Ldx;

    move-result-object v3

    :goto_6
    if-eqz v3, :cond_14

    new-instance v9, LdL0;

    invoke-direct {v9, v3}, LdL0;-><init>(Ldx;)V

    goto :goto_7

    :cond_13
    sget-object v9, LfL0;->i:LfL0;

    :cond_14
    :goto_7
    instance-of v3, v9, LdL0;

    if-eqz v3, :cond_15

    check-cast v9, LdL0;

    iget-object v5, v9, LdL0;->i:Ldx;

    goto/16 :goto_b

    :cond_15
    instance-of v3, v9, LfL0;

    if-eqz v3, :cond_16

    goto/16 :goto_b

    :cond_16
    instance-of v3, v9, LeL0;

    if-eqz v3, :cond_1d

    if-nez p1, :cond_19

    iget-object p1, v6, LsA0;->b:LOw2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v3, v7, Lkx;->a:LRc0;

    iget-object v7, v7, Lkx;->b:LRc0;

    iget-object v7, v7, LRc0;->a:LSc0;

    iget-object v7, v7, LSc0;->a:Ljava/lang/String;

    invoke-static {v7, v2, v1}, LE12;->r0(Ljava/lang/String;CC)Ljava/lang/String;

    move-result-object v1

    iget-object v7, v3, LRc0;->a:LSc0;

    invoke-virtual {v7}, LSc0;->c()Z

    move-result v7

    if-eqz v7, :cond_17

    goto :goto_8

    :cond_17
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, v3, LRc0;->a:LSc0;

    iget-object v3, v3, LSc0;->a:Ljava/lang/String;

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_8
    iget-object p1, p1, LOw2;->a:Ljava/lang/Object;

    check-cast p1, Ljava/lang/ClassLoader;

    invoke-static {v1, p1}, LsC2;->X(Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object p1

    if-eqz p1, :cond_18

    new-instance v1, LnF1;

    invoke-direct {v1, p1}, LnF1;-><init>(Ljava/lang/Class;)V

    move-object p1, v1

    goto :goto_9

    :cond_18
    move-object p1, v5

    :cond_19
    :goto_9
    sget-object v1, LiO0;->a:[LiO0;

    if-eqz p1, :cond_1a

    invoke-virtual {p1}, LnF1;->c()LRc0;

    move-result-object v1

    goto :goto_a

    :cond_1a
    move-object v1, v5

    :goto_a
    if-eqz v1, :cond_1c

    iget-object v2, v1, LRc0;->a:LSc0;

    invoke-virtual {v2}, LSc0;->c()Z

    move-result v2

    if-nez v2, :cond_1c

    invoke-virtual {v1}, LRc0;->b()LRc0;

    move-result-object v1

    iget-object v2, v0, LVj1;->f:LRc0;

    invoke-virtual {v1, v2}, LRc0;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    goto :goto_b

    :cond_1b
    new-instance v1, LUK0;

    invoke-direct {v1, v4, v0, p1, v5}, LUK0;-><init>(LTs;LlM;LnF1;Ldx;)V

    iget-object p1, v6, LsA0;->s:LTA1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v5, v1

    :cond_1c
    :goto_b
    return-object v5

    :cond_1d
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :pswitch_3
    iget-object v0, p0, Ld2;->b:Ljava/lang/Object;

    check-cast v0, LAU1;

    iget-object v1, p0, Ld2;->c:Ljava/lang/Object;

    check-cast v1, LYK0;

    check-cast p1, Lo41;

    const-string v2, "accessorName"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, LmM;->getName()Lo41;

    move-result-object v2

    invoke-static {v2, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1e

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    goto :goto_c

    :cond_1e
    invoke-virtual {v1, p1}, LYK0;->N(Lo41;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v1, p1}, LYK0;->O(Lo41;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-static {p1, v0}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p1

    :goto_c
    return-object p1

    :pswitch_4
    iget-object v0, p0, Ld2;->b:Ljava/lang/Object;

    check-cast v0, LYK0;

    iget-object v4, p0, Ld2;->c:Ljava/lang/Object;

    check-cast v4, LTs;

    move-object v10, p1

    check-cast v10, Lo41;

    const-string p1, "name"

    invoke-static {v10, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, v0, LYK0;->r:LvR0;

    iget-object v6, v0, LYK0;->n:Ldx;

    invoke-virtual {p1}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Set;

    invoke-interface {p1, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_21

    iget-object p1, v4, LTs;->b:Ljava/lang/Object;

    check-cast p1, LsA0;

    iget-object p1, p1, LsA0;->b:LOw2;

    invoke-static {v6}, LIR;->f(Lzx;)Lkx;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0, v10}, Lkx;->d(Lo41;)Lkx;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v3, v0, Lkx;->a:LRc0;

    iget-object v0, v0, Lkx;->b:LRc0;

    iget-object v0, v0, LRc0;->a:LSc0;

    iget-object v0, v0, LSc0;->a:Ljava/lang/String;

    invoke-static {v0, v2, v1}, LE12;->r0(Ljava/lang/String;CC)Ljava/lang/String;

    move-result-object v0

    iget-object v1, v3, LRc0;->a:LSc0;

    invoke-virtual {v1}, LSc0;->c()Z

    move-result v1

    if-eqz v1, :cond_1f

    goto :goto_d

    :cond_1f
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, v3, LRc0;->a:LSc0;

    iget-object v3, v3, LSc0;->a:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_d
    iget-object p1, p1, LOw2;->a:Ljava/lang/Object;

    check-cast p1, Ljava/lang/ClassLoader;

    invoke-static {v0, p1}, LsC2;->X(Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object p1

    if-eqz p1, :cond_20

    new-instance v0, LnF1;

    invoke-direct {v0, p1}, LnF1;-><init>(Ljava/lang/Class;)V

    goto :goto_e

    :cond_20
    move-object v0, v5

    :goto_e
    if-eqz v0, :cond_24

    new-instance p1, LUK0;

    invoke-direct {p1, v4, v6, v0, v5}, LUK0;-><init>(LTs;LlM;LnF1;Ldx;)V

    iget-object v0, v4, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    iget-object v0, v0, LsA0;->s:LTA1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v5, p1

    goto/16 :goto_f

    :cond_21
    iget-object p1, v0, LYK0;->s:LvR0;

    invoke-virtual {p1}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Set;

    invoke-interface {p1, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_23

    invoke-static {}, LUv2;->x()LXO0;

    move-result-object p1

    iget-object v0, v4, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    iget-object v0, v0, LsA0;->x:Ly42;

    check-cast v0, LsC;

    invoke-virtual {v0, v6, v10, p1, v4}, LsC;->c(Ldx;Lo41;LXO0;LTs;)V

    invoke-static {p1}, LUv2;->n(LXO0;)LXO0;

    move-result-object p1

    invoke-virtual {p1}, LH1;->a()I

    move-result v0

    if-eqz v0, :cond_24

    if-ne v0, v7, :cond_22

    invoke-static {p1}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    move-object v5, p1

    check-cast v5, Ldx;

    goto :goto_f

    :cond_22
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Multiple classes with same name are generated: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_23
    iget-object p1, v0, LYK0;->t:LvR0;

    invoke-virtual {p1}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    invoke-interface {p1, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LtF1;

    if-eqz p1, :cond_24

    iget-object v1, v4, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v2, v1, LsA0;->a:LV02;

    new-instance v5, LWK0;

    invoke-direct {v5, v0, v3}, LWK0;-><init>(LYK0;I)V

    check-cast v2, LyR0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v11, LvR0;

    invoke-direct {v11, v2, v5}, LuR0;-><init>(LyR0;Lte0;)V

    iget-object v8, v1, LsA0;->a:LV02;

    iget-object v9, v0, LYK0;->n:Ldx;

    invoke-static {v4, p1}, LY51;->M(LTs;LbA0;)LSK0;

    move-result-object v12

    iget-object v0, v1, LsA0;->j:LU81;

    invoke-virtual {v0, p1}, LU81;->m(LlA0;)LsK1;

    move-result-object v13

    invoke-static/range {v8 .. v13}, Ly10;->l0(LV02;Ldx;Lo41;LvR0;LUd;LIX1;)Ly10;

    move-result-object v5

    :cond_24
    :goto_f
    return-object v5

    :pswitch_5
    check-cast p1, Ljava/lang/Throwable;

    iget-object p1, p0, Ld2;->b:Ljava/lang/Object;

    check-cast p1, Lne0;

    iget-object v1, p1, Lne0;->b:Ljava/lang/Object;

    iget-object v0, p0, Ld2;->c:Ljava/lang/Object;

    check-cast v0, Lnu;

    monitor-enter v1

    :try_start_0
    iget-object p1, p1, Lne0;->c:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_0
    move-exception v0

    move-object p1, v0

    monitor-exit v1

    throw p1

    :pswitch_6
    move-object v5, p1

    check-cast v5, LTW1;

    sget-object p1, LVW1;->c:Ljava/lang/Object;

    monitor-enter p1

    :try_start_1
    sget-wide v3, LVW1;->e:J

    int-to-long v0, v7

    add-long/2addr v0, v3

    sput-wide v0, LVW1;->e:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit p1

    iget-object p1, p0, Ld2;->b:Ljava/lang/Object;

    move-object v6, p1

    check-cast v6, Lkotlin/jvm/functions/Function1;

    iget-object p1, p0, Ld2;->c:Ljava/lang/Object;

    move-object v7, p1

    check-cast v7, Lkotlin/jvm/functions/Function1;

    new-instance v2, LT31;

    invoke-direct/range {v2 .. v7}, LT31;-><init>(JLTW1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    return-object v2

    :catchall_1
    move-exception v0

    monitor-exit p1

    throw v0

    :pswitch_7
    check-cast p1, LfI1;

    iget-object v0, p0, Ld2;->b:Ljava/lang/Object;

    check-cast v0, Lkt1;

    const-string v1, "state"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LfI1;->d:LfI1;

    if-ne p1, v1, :cond_25

    invoke-interface {v0}, Lkt1;->e()V

    goto :goto_12

    :cond_25
    sget-object v1, LfI1;->h:LfI1;

    if-ne p1, v1, :cond_29

    iget-object p1, p0, Ld2;->c:Ljava/lang/Object;

    check-cast p1, Lexpo/modules/fetch/NativeRequest;

    iget-object p1, p1, Lexpo/modules/fetch/NativeRequest;->c:Lexpo/modules/fetch/NativeResponse;

    iget-object p1, p1, Lexpo/modules/fetch/NativeResponse;->h:Ljava/lang/Exception;

    if-eqz p1, :cond_28

    instance-of v1, p1, Lexpo/modules/kotlin/exception/CodedException;

    if-eqz v1, :cond_26

    check-cast p1, Lexpo/modules/kotlin/exception/CodedException;

    goto :goto_11

    :cond_26
    instance-of v1, p1, Lexpo/modules/core/errors/CodedException;

    if-eqz v1, :cond_27

    new-instance v1, Lexpo/modules/kotlin/exception/CodedException;

    check-cast p1, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p1}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {v1, v2, v3, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_10
    move-object p1, v1

    goto :goto_11

    :cond_27
    new-instance v1, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {v1, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_10

    :cond_28
    new-instance p1, Lexpo/modules/fetch/FetchUnknownException;

    invoke-direct {p1}, Lexpo/modules/fetch/FetchUnknownException;-><init>()V

    :goto_11
    invoke-interface {v0, p1}, Lkt1;->f(Lexpo/modules/kotlin/exception/CodedException;)V

    :cond_29
    :goto_12
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_8
    iget-object v0, p0, Ld2;->b:Ljava/lang/Object;

    check-cast v0, LTs;

    iget-object v1, p0, Ld2;->c:Ljava/lang/Object;

    move-object v7, v1

    check-cast v7, LXR;

    iget-object v1, v7, LXR;->l:LBL0;

    move-object v8, p1

    check-cast v8, Lo41;

    const-string p1, "name"

    invoke-static {v8, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, v0, LTs;->b:Ljava/lang/Object;

    check-cast p1, Ljava/util/LinkedHashMap;

    invoke-virtual {p1, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lfu1;

    if-eqz p1, :cond_2a

    iget-object v2, v1, LBL0;->a:Ljava/lang/Object;

    check-cast v2, LMR;

    iget-object v2, v2, LMR;->a:Ljava/lang/Object;

    move-object v6, v2

    check-cast v6, LyR0;

    iget-object v0, v0, LTs;->d:Ljava/lang/Object;

    move-object v9, v0

    check-cast v9, LvR0;

    new-instance v10, LNR;

    iget-object v0, v1, LBL0;->a:Ljava/lang/Object;

    check-cast v0, LMR;

    iget-object v0, v0, LMR;->a:Ljava/lang/Object;

    check-cast v0, LyR0;

    new-instance v1, Ln2;

    invoke-direct {v1, v4, v7, p1}, Ln2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {v10, v0, v1}, LNR;-><init>(LV02;Lte0;)V

    sget-object v11, LIX1;->j9:Ltd1;

    invoke-static/range {v6 .. v11}, Ly10;->l0(LV02;Ldx;Lo41;LvR0;LUd;LIX1;)Ly10;

    move-result-object v5

    :cond_2a
    return-object v5

    :pswitch_9
    check-cast p1, LOF0;

    iget-object p1, p1, LOF0;->a:Landroid/view/KeyEvent;

    iget-object v0, p0, Ld2;->b:Ljava/lang/Object;

    check-cast v0, LeN0;

    invoke-virtual {v0}, LeN0;->a()Loj0;

    move-result-object v0

    sget-object v1, Loj0;->b:Loj0;

    if-ne v0, v1, :cond_2b

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    if-ne v0, v4, :cond_2b

    invoke-static {p1}, LQF0;->F(Landroid/view/KeyEvent;)I

    move-result p1

    if-ne p1, v7, :cond_2b

    iget-object p1, p0, Ld2;->c:Ljava/lang/Object;

    check-cast p1, Lq82;

    invoke-virtual {p1, v5}, Lq82;->g(Lsd1;)V

    move v6, v7

    :cond_2b
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_a
    check-cast p1, Ljava/lang/Throwable;

    iget-object p1, p0, Ld2;->b:Ljava/lang/Object;

    check-cast p1, LRe;

    iget-object v0, p0, Ld2;->c:Ljava/lang/Object;

    check-cast v0, LU4;

    invoke-interface {p1, v0}, LRe;->e(LU4;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_b
    iget-object v0, p0, Ld2;->b:Ljava/lang/Object;

    check-cast v0, Ltg2;

    iget-object v1, p0, Ld2;->c:Ljava/lang/Object;

    check-cast v1, [LRA0;

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    if-eqz v0, :cond_2c

    iget-object v0, v0, Ltg2;->a:Ljava/util/LinkedHashMap;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LRA0;

    if-nez v0, :cond_2e

    :cond_2c
    if-ltz p1, :cond_2d

    array-length v0, v1

    if-ge p1, v0, :cond_2d

    aget-object v0, v1, p1

    goto :goto_13

    :cond_2d
    sget-object v0, LRA0;->e:LRA0;

    :cond_2e
    :goto_13
    return-object v0

    :pswitch_c
    iget-object v0, p0, Ld2;->b:Ljava/lang/Object;

    check-cast v0, LZT1;

    iget-object v1, v0, LZT1;->d:Ljava/lang/Object;

    check-cast v1, LTs;

    iget-object v2, p0, Ld2;->c:Ljava/lang/Object;

    check-cast v2, Le2;

    const-string v3, "$this$extractNullability"

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v2, Le2;->a:LxI0;

    check-cast p1, LId;

    instance-of v3, p1, LCq1;

    if-eqz v3, :cond_2f

    move-object v3, p1

    check-cast v3, LCq1;

    :cond_2f
    instance-of v3, p1, LRK0;

    if-eqz v3, :cond_30

    iget-object v3, v1, LTs;->b:Ljava/lang/Object;

    check-cast v3, LsA0;

    iget-object v3, v3, LsA0;->t:LyV0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v3, p1

    check-cast v3, LRK0;

    iget-boolean v3, v3, LRK0;->g:Z

    if-nez v3, :cond_34

    iget-object v0, v0, LZT1;->e:Ljava/lang/Object;

    check-cast v0, LMd;

    sget-object v3, LMd;->f:LMd;

    if-eq v0, v3, :cond_34

    :cond_30
    if-eqz v2, :cond_35

    check-cast v2, LtI0;

    sget-object v0, LhI0;->e:Lo41;

    invoke-virtual {v2}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->c()Lzx;

    move-result-object v0

    if-eqz v0, :cond_35

    invoke-static {v0}, LhI0;->s(Lzx;)LXr1;

    move-result-object v0

    if-eqz v0, :cond_35

    iget-object v0, v1, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    iget-object v0, v0, LsA0;->q:LOd;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LFZ1;->t:LRc0;

    invoke-static {p1, v0}, LOd;->c(Ljava/lang/Object;LRc0;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_31

    goto :goto_14

    :cond_31
    invoke-static {p1, v6}, LOd;->a(Ljava/lang/Object;Z)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_32

    goto :goto_14

    :cond_32
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_33
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_35

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v2, "TYPE"

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_33

    iget-object p1, v1, LTs;->b:Ljava/lang/Object;

    check-cast p1, LsA0;

    iget-object p1, p1, LsA0;->t:LyV0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_34
    move v6, v7

    :cond_35
    :goto_14
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
