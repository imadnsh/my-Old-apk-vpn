.class public abstract LlL0;
.super LbZ0;
.source "SourceFile"


# static fields
.field public static final synthetic m:[LqF0;


# instance fields
.field public final b:LTs;

.field public final c:LlL0;

.field public final d:LqR0;

.field public final e:LvR0;

.field public final f:LsR0;

.field public final g:LwR0;

.field public final h:LsR0;

.field public final i:LvR0;

.field public final j:LvR0;

.field public final k:LvR0;

.field public final l:LsR0;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LFt1;

    const-class v1, LlL0;

    const-string v2, "functionNamesLazy"

    const-string v3, "getFunctionNamesLazy()Ljava/util/Set;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const-string v3, "propertyNamesLazy"

    const-string v5, "getPropertyNamesLazy()Ljava/util/Set;"

    invoke-static {v1, v3, v5, v4, v2}, LGD0;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LhF0;

    move-result-object v3

    const-string v5, "classNamesLazy"

    const-string v6, "getClassNamesLazy()Ljava/util/Set;"

    invoke-static {v1, v5, v6, v4, v2}, LGD0;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LhF0;

    move-result-object v1

    const/4 v2, 0x3

    new-array v2, v2, [LqF0;

    aput-object v0, v2, v4

    const/4 v0, 0x1

    aput-object v3, v2, v0

    const/4 v0, 0x2

    aput-object v1, v2, v0

    sput-object v2, LlL0;->m:[LqF0;

    return-void
.end method

.method public constructor <init>(LTs;LYK0;)V
    .locals 2

    const-string v0, "c"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LlL0;->b:LTs;

    iput-object p2, p0, LlL0;->c:LlL0;

    iget-object p1, p1, LTs;->b:Ljava/lang/Object;

    check-cast p1, LsA0;

    iget-object p1, p1, LsA0;->a:LV02;

    new-instance p2, LhL0;

    const/4 v0, 0x0

    invoke-direct {p2, p0, v0}, LhL0;-><init>(LlL0;I)V

    move-object v0, p1

    check-cast v0, LyR0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LqR0;

    invoke-direct {v1, v0, p2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v1, p0, LlL0;->d:LqR0;

    new-instance p2, LhL0;

    const/4 v0, 0x1

    invoke-direct {p2, p0, v0}, LhL0;-><init>(LlL0;I)V

    move-object v0, p1

    check-cast v0, LyR0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LvR0;

    invoke-direct {v1, v0, p2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v1, p0, LlL0;->e:LvR0;

    new-instance p2, LjL0;

    const/4 v0, 0x0

    invoke-direct {p2, p0, v0}, LjL0;-><init>(LlL0;I)V

    move-object v0, p1

    check-cast v0, LyR0;

    invoke-virtual {v0, p2}, LyR0;->b(Lkotlin/jvm/functions/Function1;)LsR0;

    move-result-object p2

    iput-object p2, p0, LlL0;->f:LsR0;

    new-instance p2, LjL0;

    const/4 v0, 0x1

    invoke-direct {p2, p0, v0}, LjL0;-><init>(LlL0;I)V

    move-object v0, p1

    check-cast v0, LyR0;

    invoke-virtual {v0, p2}, LyR0;->c(Lkotlin/jvm/functions/Function1;)LwR0;

    move-result-object p2

    iput-object p2, p0, LlL0;->g:LwR0;

    new-instance p2, LjL0;

    const/4 v0, 0x2

    invoke-direct {p2, p0, v0}, LjL0;-><init>(LlL0;I)V

    move-object v0, p1

    check-cast v0, LyR0;

    invoke-virtual {v0, p2}, LyR0;->b(Lkotlin/jvm/functions/Function1;)LsR0;

    move-result-object p2

    iput-object p2, p0, LlL0;->h:LsR0;

    new-instance p2, LhL0;

    const/4 v0, 0x2

    invoke-direct {p2, p0, v0}, LhL0;-><init>(LlL0;I)V

    move-object v0, p1

    check-cast v0, LyR0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LvR0;

    invoke-direct {v1, v0, p2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v1, p0, LlL0;->i:LvR0;

    new-instance p2, LhL0;

    const/4 v0, 0x3

    invoke-direct {p2, p0, v0}, LhL0;-><init>(LlL0;I)V

    move-object v0, p1

    check-cast v0, LyR0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LvR0;

    invoke-direct {v1, v0, p2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v1, p0, LlL0;->j:LvR0;

    new-instance p2, LhL0;

    const/4 v0, 0x4

    invoke-direct {p2, p0, v0}, LhL0;-><init>(LlL0;I)V

    move-object v0, p1

    check-cast v0, LyR0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LvR0;

    invoke-direct {v1, v0, p2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v1, p0, LlL0;->k:LvR0;

    new-instance p2, LjL0;

    const/4 v0, 0x3

    invoke-direct {p2, p0, v0}, LjL0;-><init>(LlL0;I)V

    check-cast p1, LyR0;

    invoke-virtual {p1, p2}, LyR0;->b(Lkotlin/jvm/functions/Function1;)LsR0;

    move-result-object p1

    iput-object p1, p0, LlL0;->l:LsR0;

    return-void
.end method

.method public static l(LwF1;LTs;)LtI0;
    .locals 4

    const-string v0, "method"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LwF1;->b()Ljava/lang/reflect/Member;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Method;

    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v0

    const-string v1, "getDeclaringClass(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Class;->isAnnotation()Z

    move-result v0

    sget-object v1, LSg2;->b:LSg2;

    const/4 v2, 0x0

    const/4 v3, 0x6

    invoke-static {v1, v0, v2, v3}, Lrh0;->O(LSg2;ZLpL0;I)LOA0;

    move-result-object v0

    iget-object p1, p1, LTs;->e:Ljava/lang/Object;

    check-cast p1, LjU;

    invoke-virtual {p0}, LwF1;->f()LAF1;

    move-result-object p0

    invoke-virtual {p1, p0, v0}, LjU;->y(LMA0;LOA0;)LtI0;

    move-result-object p0

    return-object p0
.end method

.method public static u(LTs;LYe0;Ljava/util/List;)LOp;
    .locals 21

    move-object/from16 v0, p0

    iget-object v1, v0, LTs;->e:Ljava/lang/Object;

    check-cast v1, LjU;

    iget-object v2, v0, LTs;->b:Ljava/lang/Object;

    check-cast v2, LsA0;

    iget-object v3, v2, LsA0;->o:Ls11;

    move-object/from16 v4, p2

    check-cast v4, Ljava/lang/Iterable;

    invoke-static {v4}, Ltz;->z1(Ljava/lang/Iterable;)Lni;

    move-result-object v4

    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v4, v6}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v4}, Lni;->iterator()Ljava/util/Iterator;

    move-result-object v4

    const/4 v6, 0x0

    move v7, v6

    :goto_0
    move-object v8, v4

    check-cast v8, LFX;

    iget-object v9, v8, LFX;->b:Ljava/util/Iterator;

    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_7

    invoke-virtual {v8}, LFX;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LGu0;

    iget v12, v8, LGu0;->a:I

    iget-object v8, v8, LGu0;->b:Ljava/lang/Object;

    check-cast v8, LCF1;

    invoke-static {v0, v8}, LY51;->M(LTs;LbA0;)LSK0;

    move-result-object v13

    sget-object v9, LSg2;->b:LSg2;

    const/4 v10, 0x7

    const/4 v11, 0x0

    invoke-static {v9, v6, v11, v10}, Lrh0;->O(LSg2;ZLpL0;I)LOA0;

    move-result-object v9

    iget-boolean v10, v8, LCF1;->d:Z

    iget-object v14, v8, LCF1;->a:LAF1;

    const/4 v15, 0x1

    if-eqz v10, :cond_2

    instance-of v10, v14, LhF1;

    if-eqz v10, :cond_0

    check-cast v14, LhF1;

    goto :goto_1

    :cond_0
    move-object v14, v11

    :goto_1
    if-eqz v14, :cond_1

    invoke-virtual {v1, v14, v9, v15}, LjU;->x(LhF1;LOA0;Z)Llk2;

    move-result-object v9

    invoke-interface {v3}, Ls11;->e()LhI0;

    move-result-object v10

    invoke-virtual {v10, v9}, LhI0;->f(LtI0;)LtI0;

    move-result-object v10

    new-instance v14, Lkotlin/Pair;

    invoke-direct {v14, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance v0, Ljava/lang/AssertionError;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Vararg parameter should be an array: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :cond_2
    invoke-virtual {v1, v14, v9}, LjU;->y(LMA0;LOA0;)LtI0;

    move-result-object v9

    new-instance v14, Lkotlin/Pair;

    invoke-direct {v14, v9, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_2
    iget-object v9, v14, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v9, LtI0;

    iget-object v10, v14, Lkotlin/Pair;->b:Ljava/lang/Object;

    move-object/from16 v19, v10

    check-cast v19, LtI0;

    invoke-virtual/range {p1 .. p1}, LmM;->getName()Lo41;

    move-result-object v10

    invoke-virtual {v10}, Lo41;->b()Ljava/lang/String;

    move-result-object v10

    const-string v14, "equals"

    invoke-static {v10, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_3

    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    move-result v10

    if-ne v10, v15, :cond_3

    invoke-interface {v3}, Ls11;->e()LhI0;

    move-result-object v10

    invoke-virtual {v10}, LhI0;->p()LKU1;

    move-result-object v10

    invoke-virtual {v10, v9}, LtI0;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_3

    const-string v10, "other"

    invoke-static {v10}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v10

    :goto_3
    move-object v15, v9

    move-object v14, v10

    goto :goto_4

    :cond_3
    iget-object v10, v8, LCF1;->c:Ljava/lang/String;

    if-eqz v10, :cond_4

    invoke-static {v10}, Lo41;->d(Ljava/lang/String;)Lo41;

    move-result-object v11

    :cond_4
    if-nez v11, :cond_5

    move v7, v15

    :cond_5
    if-nez v11, :cond_6

    new-instance v10, Ljava/lang/StringBuilder;

    const-string v11, "p"

    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v10

    goto :goto_3

    :cond_6
    move-object v15, v9

    move-object v14, v11

    :goto_4
    new-instance v9, LMl2;

    iget-object v10, v2, LsA0;->j:LU81;

    invoke-virtual {v10, v8}, LU81;->m(LlA0;)LsK1;

    move-result-object v20

    const/4 v11, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    move-object/from16 v10, p1

    invoke-direct/range {v9 .. v20}, LMl2;-><init>(Lkt;LMl2;ILUd;Lo41;LtI0;ZZZLtI0;LIX1;)V

    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :cond_7
    invoke-static {v5}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    new-instance v1, LOp;

    const/4 v2, 0x3

    invoke-direct {v1, v0, v7, v2}, LOp;-><init>(Ljava/lang/Object;ZI)V

    return-object v1
.end method


# virtual methods
.method public final a()Ljava/util/Set;
    .locals 2

    sget-object v0, LlL0;->m:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v1, p0, LlL0;->i:LvR0;

    invoke-static {v1, v0}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    return-object v0
.end method

.method public b(Lo41;LT81;)Ljava/util/Collection;
    .locals 0

    const-string p2, "name"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LlL0;->g()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    sget-object p1, Ls00;->a:Ls00;

    return-object p1

    :cond_0
    iget-object p2, p0, LlL0;->l:LsR0;

    invoke-virtual {p2, p1}, LsR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    return-object p1
.end method

.method public c(Lo41;LfU0;)Ljava/util/Collection;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "location"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LlL0;->a()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    sget-object p1, Ls00;->a:Ls00;

    return-object p1

    :cond_0
    iget-object p2, p0, LlL0;->h:LsR0;

    invoke-virtual {p2, p1}, LsR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    return-object p1
.end method

.method public d(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 0

    const-string p2, "kindFilter"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LlL0;->d:LqR0;

    invoke-virtual {p1}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    return-object p1
.end method

.method public final f()Ljava/util/Set;
    .locals 2

    sget-object v0, LlL0;->m:[LqF0;

    const/4 v1, 0x2

    aget-object v0, v0, v1

    iget-object v1, p0, LlL0;->k:LvR0;

    invoke-static {v1, v0}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    return-object v0
.end method

.method public final g()Ljava/util/Set;
    .locals 2

    sget-object v0, LlL0;->m:[LqF0;

    const/4 v1, 0x1

    aget-object v0, v0, v1

    iget-object v1, p0, LlL0;->j:LvR0;

    invoke-static {v1, v0}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    return-object v0
.end method

.method public abstract h(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Set;
.end method

.method public abstract i(LyR;LC10;)Ljava/util/Set;
.end method

.method public j(Lo41;Ljava/util/ArrayList;)V
    .locals 0

    const-string p2, "name"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public abstract k()LsM;
.end method

.method public abstract m(Ljava/util/LinkedHashSet;Lo41;)V
.end method

.method public abstract n(Lo41;Ljava/util/ArrayList;)V
.end method

.method public abstract o(LyR;)Ljava/util/Set;
.end method

.method public abstract p()LhK0;
.end method

.method public abstract q()LlM;
.end method

.method public r(LoA0;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public abstract s(LwF1;Ljava/util/ArrayList;LtI0;Ljava/util/List;)LkL0;
.end method

.method public final t(LwF1;)LoA0;
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "method"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, LlL0;->b:LTs;

    invoke-static {v2, v1}, LY51;->M(LTs;LbA0;)LSK0;

    move-result-object v3

    invoke-virtual {v0}, LlL0;->q()LlM;

    move-result-object v4

    invoke-virtual {v1}, LvF1;->c()Lo41;

    move-result-object v5

    iget-object v6, v2, LTs;->b:Ljava/lang/Object;

    check-cast v6, LsA0;

    iget-object v6, v6, LsA0;->j:LU81;

    invoke-virtual {v6, v1}, LU81;->m(LlA0;)LsK1;

    move-result-object v6

    iget-object v7, v0, LlL0;->e:LvR0;

    invoke-virtual {v7}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LsM;

    invoke-virtual {v1}, LvF1;->c()Lo41;

    move-result-object v8

    invoke-interface {v7, v8}, LsM;->e(Lo41;)LzF1;

    move-result-object v7

    const/4 v8, 0x0

    if-eqz v7, :cond_0

    invoke-virtual {v1}, LwF1;->g()Ljava/util/List;

    move-result-object v7

    check-cast v7, Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_0

    const/4 v7, 0x1

    goto :goto_0

    :cond_0
    move v7, v8

    :goto_0
    invoke-static {v4, v3, v5, v6, v7}, LoA0;->W0(LlM;LSK0;Lo41;LsK1;Z)LoA0;

    move-result-object v9

    const-string v3, "<this>"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v2, LTs;->d:Ljava/lang/Object;

    iget-object v4, v2, LTs;->b:Ljava/lang/Object;

    check-cast v4, LsA0;

    new-instance v5, LCK0;

    invoke-direct {v5, v2, v9, v1, v8}, LCK0;-><init>(LTs;LnM;LQA0;I)V

    new-instance v2, LTs;

    invoke-direct {v2, v4, v5, v3}, LTs;-><init>(LsA0;LGg2;Lkotlin/Lazy;)V

    invoke-virtual {v1}, LwF1;->getTypeParameters()Ljava/util/ArrayList;

    move-result-object v3

    new-instance v4, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v3, v5}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LBF1;

    iget-object v6, v2, LTs;->c:Ljava/lang/Object;

    check-cast v6, LGg2;

    invoke-interface {v6, v5}, LGg2;->h(LBF1;)LEg2;

    move-result-object v5

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, LwF1;->g()Ljava/util/List;

    move-result-object v3

    invoke-static {v2, v9, v3}, LlL0;->u(LTs;LYe0;Ljava/util/List;)LOp;

    move-result-object v3

    invoke-static {v1, v2}, LlL0;->l(LwF1;LTs;)LtI0;

    move-result-object v5

    iget-object v6, v3, LOp;->c:Ljava/lang/Object;

    check-cast v6, Ljava/util/List;

    invoke-virtual {v0, v1, v4, v5, v6}, LlL0;->s(LwF1;Ljava/util/ArrayList;LtI0;Ljava/util/List;)LkL0;

    move-result-object v4

    iget-object v5, v4, LkL0;->d:Ljava/util/List;

    invoke-virtual {v0}, LlL0;->p()LhK0;

    move-result-object v11

    iget-object v13, v4, LkL0;->c:Ljava/util/ArrayList;

    iget-object v14, v4, LkL0;->b:Ljava/util/List;

    iget-object v15, v4, LkL0;->a:LtI0;

    sget-object v4, LN01;->a:LZ81;

    invoke-virtual {v1}, LwF1;->b()Ljava/lang/reflect/Member;

    move-result-object v6

    check-cast v6, Ljava/lang/reflect/Method;

    invoke-virtual {v6}, Ljava/lang/reflect/Method;->getModifiers()I

    move-result v6

    invoke-static {v6}, Ljava/lang/reflect/Modifier;->isAbstract(I)Z

    move-result v6

    invoke-virtual {v1}, LwF1;->b()Ljava/lang/reflect/Member;

    move-result-object v7

    check-cast v7, Ljava/lang/reflect/Method;

    invoke-virtual {v7}, Ljava/lang/reflect/Method;->getModifiers()I

    move-result v7

    invoke-static {v7}, Ljava/lang/reflect/Modifier;->isFinal(I)Z

    move-result v7

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v6, :cond_2

    sget-object v4, LN01;->e:LN01;

    :goto_2
    move-object/from16 v16, v4

    goto :goto_3

    :cond_2
    if-nez v7, :cond_3

    sget-object v4, LN01;->d:LN01;

    goto :goto_2

    :cond_3
    sget-object v4, LN01;->b:LN01;

    goto :goto_2

    :goto_3
    invoke-virtual {v1}, LvF1;->e()LO3;

    move-result-object v1

    invoke-static {v1}, LpY0;->K(LO3;)LJR;

    move-result-object v17

    sget-object v18, Lt00;->a:Lt00;

    const/4 v10, 0x0

    sget-object v12, Ls00;->a:Ls00;

    invoke-virtual/range {v9 .. v18}, LoA0;->V0(LhK0;LhK0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LtI0;LN01;LJR;Ljava/util/Map;)LAU1;

    iget-boolean v1, v3, LOp;->b:Z

    invoke-virtual {v9, v8, v1}, LoA0;->X0(ZZ)V

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_4

    return-object v9

    :cond_4
    iget-object v1, v2, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v1, v1, LsA0;->e:Lbz2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ljava/lang/UnsupportedOperationException;

    const-string v2, "Should not be called"

    invoke-direct {v1, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Lazy scope for "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LlL0;->q()LlM;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
