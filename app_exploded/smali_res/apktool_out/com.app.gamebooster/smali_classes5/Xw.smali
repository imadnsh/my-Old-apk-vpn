.class public final LXw;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lmg2;

.field public b:Lte0;

.field public c:Lty2;

.field public final d:Ljava/util/LinkedHashMap;

.field public final e:Ljava/util/LinkedHashMap;

.field public final f:Ljava/util/LinkedHashMap;

.field public final g:Ljava/util/LinkedHashMap;

.field public final h:Ljava/util/LinkedHashMap;

.field public final i:Ljava/util/LinkedHashMap;

.field public final j:Ljava/util/ArrayList;

.field public k:Ljava/lang/String;

.field public final l:Ljava/util/ArrayList;

.field public final m:Ljava/lang/Object;

.field public final n:Ljava/lang/Object;

.field public o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lhg;Ljava/lang/String;LXD0;Lje;Lmg2;)V
    .locals 0

    .line 2
    invoke-direct {p0, p5}, LXw;-><init>(Lmg2;)V

    .line 3
    iput-object p2, p0, LXw;->k:Ljava/lang/String;

    .line 4
    iput-object p3, p0, LXw;->m:Ljava/lang/Object;

    .line 5
    iput-object p4, p0, LXw;->n:Ljava/lang/Object;

    .line 6
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LXw;->l:Ljava/util/ArrayList;

    return-void
.end method

.method public constructor <init>(Lmg2;)V
    .locals 1

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, LXw;->a:Lmg2;

    .line 9
    new-instance p1, LR71;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, LR71;-><init>(I)V

    iput-object p1, p0, LXw;->b:Lte0;

    .line 10
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LXw;->d:Ljava/util/LinkedHashMap;

    .line 11
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LXw;->e:Ljava/util/LinkedHashMap;

    .line 12
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LXw;->f:Ljava/util/LinkedHashMap;

    .line 13
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LXw;->g:Ljava/util/LinkedHashMap;

    .line 14
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LXw;->h:Ljava/util/LinkedHashMap;

    .line 15
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LXw;->i:Ljava/util/LinkedHashMap;

    .line 16
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LXw;->j:Ljava/util/ArrayList;

    return-void
.end method

.method public constructor <init>(Ln11;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, LXw;-><init>(Ln11;Z)V

    return-void
.end method

.method public constructor <init>(Ln11;Z)V
    .locals 0

    const/4 p2, 0x0

    .line 17
    invoke-direct {p0, p2}, LXw;-><init>(Lmg2;)V

    .line 18
    iput-object p1, p0, LXw;->m:Ljava/lang/Object;

    .line 19
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LXw;->n:Ljava/lang/Object;

    .line 20
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LXw;->o:Ljava/lang/Object;

    .line 21
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LXw;->l:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)LEi;
    .locals 2

    new-instance v0, LEi;

    iget-object v1, p0, LXw;->a:Lmg2;

    invoke-direct {v0, p1, v1}, LEi;-><init>(Ljava/lang/String;Lmg2;)V

    iget-object v1, p0, LXw;->g:Ljava/util/LinkedHashMap;

    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final varargs b([Ljava/lang/String;)V
    .locals 2

    new-instance v0, Lty2;

    invoke-static {p1}, Lli;->a0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/String;

    invoke-interface {p1, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/String;

    invoke-direct {v0, p1}, Lty2;-><init>([Ljava/lang/String;)V

    iput-object v0, p0, LXw;->c:Lty2;

    return-void
.end method

.method public c()Lcx;
    .locals 16

    move-object/from16 v0, p0

    iget-object v1, v0, LXw;->n:Ljava/lang/Object;

    check-cast v1, Lje;

    iget-object v2, v0, LXw;->m:Ljava/lang/Object;

    check-cast v2, LXD0;

    sget-object v3, LIF1;->a:LJF1;

    const-class v4, LTi2;

    invoke-virtual {v3, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const-string v5, "<this>"

    const/4 v7, 0x0

    if-nez v3, :cond_0

    invoke-static {v2, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-class v8, Lexpo/modules/kotlin/sharedobjects/SharedObject;

    invoke-static {v2}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v8

    if-eqz v8, :cond_0

    const/4 v8, 0x1

    goto :goto_0

    :cond_0
    move v8, v7

    :goto_0
    if-nez v3, :cond_1

    invoke-static {v2, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-class v5, Lexpo/modules/kotlin/sharedobjects/SharedRef;

    invoke-static {v2}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v5, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v2, 0x1

    goto :goto_1

    :cond_1
    move v2, v7

    :goto_1
    iget-object v5, v0, LXw;->c:Lty2;

    const/4 v9, 0x0

    if-eqz v5, :cond_4

    if-eqz v8, :cond_4

    sget-object v5, LVw;->b:LVw;

    new-instance v8, Lkotlin/Pair;

    const-string v10, "__expo_onStartListeningToEvent"

    invoke-direct {v8, v10, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v5, LWw;->b:LWw;

    new-instance v10, Lkotlin/Pair;

    const-string v11, "__expo_onStopListeningToEvent"

    invoke-direct {v10, v11, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v8, v10}, [Lkotlin/Pair;

    move-result-object v5

    invoke-static {v5}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_4

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lkotlin/Pair;

    iget-object v10, v8, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v10, Ljava/lang/String;

    iget-object v8, v8, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v8, LtE0;

    new-instance v11, Lr42;

    sget-object v12, Lme;->a:LGV0;

    new-instance v12, Lkotlin/Pair;

    sget-object v13, LIF1;->a:LJF1;

    const-class v14, Ljava/lang/String;

    invoke-virtual {v13, v14}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v15

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v12, v15, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v6, Lme;->a:LGV0;

    invoke-virtual {v6, v12}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lje;

    if-nez v6, :cond_2

    sget-object v6, Lhh;->k:Lhh;

    new-instance v12, Lje;

    new-instance v15, LqL0;

    invoke-virtual {v13, v14}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v14

    invoke-direct {v15, v14, v7, v6}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v12, v15, v9}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v6, v12

    :cond_2
    filled-new-array {v1, v6}, [Lje;

    move-result-object v6

    sget-object v12, LvI1;->a:Ljava/util/LinkedHashMap;

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v14

    invoke-virtual {v12, v14}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LuI1;

    if-nez v14, :cond_3

    new-instance v14, LuI1;

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v15

    invoke-direct {v14, v15}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v13

    invoke-interface {v12, v13, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    new-instance v12, Lk0;

    const/16 v13, 0xd

    invoke-direct {v12, v8, v13}, Lk0;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v11, v10, v6, v14, v12}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    iput-boolean v7, v11, Lhe;->e:Z

    iget-object v6, v0, LXw;->d:Ljava/util/LinkedHashMap;

    invoke-interface {v6, v10, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :cond_4
    invoke-virtual {v0}, LXw;->e()LRc1;

    move-result-object v5

    new-instance v6, Ljava/util/ArrayList;

    const/16 v8, 0xa

    iget-object v10, v0, LXw;->l:Ljava/util/ArrayList;

    invoke-static {v10, v8}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v8

    invoke-direct {v6, v8}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-nez v10, :cond_c

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-nez v8, :cond_5

    goto :goto_4

    :cond_5
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    :goto_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_6

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LRc1;

    check-cast v9, LRc1;

    invoke-virtual {v9, v8}, LRc1;->b(LRc1;)LRc1;

    move-result-object v9

    goto :goto_3

    :cond_6
    :goto_4
    check-cast v9, LRc1;

    invoke-virtual {v5, v9}, LRc1;->b(LRc1;)LRc1;

    move-result-object v5

    invoke-virtual {v5}, LRc1;->a()LaD;

    move-result-object v6

    :goto_5
    invoke-virtual {v6}, LaD;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_7

    invoke-virtual {v6}, LaD;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lhe;

    iget-object v9, v1, Lje;->a:LzF0;

    iput-object v9, v8, Lhe;->d:LzF0;

    const/4 v9, 0x1

    iput-boolean v9, v8, Lhe;->c:Z

    goto :goto_5

    :cond_7
    if-nez v3, :cond_9

    iget-object v3, v0, LXw;->o:Ljava/lang/Object;

    check-cast v3, Lr42;

    if-nez v3, :cond_9

    if-eqz v2, :cond_8

    goto :goto_6

    :cond_8
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "constructor cannot be null"

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_9
    :goto_6
    iget-object v3, v0, LXw;->o:Ljava/lang/Object;

    check-cast v3, Lr42;

    if-nez v3, :cond_b

    new-instance v3, Lr42;

    new-array v6, v7, [Lje;

    sget-object v7, LvI1;->a:Ljava/util/LinkedHashMap;

    sget-object v8, LIF1;->a:LJF1;

    invoke-virtual {v8, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    invoke-virtual {v7, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LuI1;

    if-nez v9, :cond_a

    new-instance v9, LuI1;

    invoke-virtual {v8, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct {v9, v10}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v8, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    invoke-interface {v7, v4, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a
    new-instance v4, LEb;

    const/16 v7, 0x9

    invoke-direct {v4, v7}, LEb;-><init>(I)V

    const-string v7, "constructor"

    invoke-direct {v3, v7, v6, v9, v4}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    :cond_b
    const/4 v9, 0x1

    iput-boolean v9, v3, Lhe;->c:Z

    iget-object v1, v1, Lje;->a:LzF0;

    iput-object v1, v3, Lhe;->d:LzF0;

    new-instance v1, Lcx;

    iget-object v4, v0, LXw;->k:Ljava/lang/String;

    invoke-direct {v1, v4, v3, v5, v2}, Lcx;-><init>(Ljava/lang/String;Lr42;LRc1;Z)V

    return-object v1

    :cond_c
    invoke-static {v8}, LGD0;->d(Ljava/util/Iterator;)Ljava/lang/ClassCastException;

    move-result-object v1

    throw v1
.end method

.method public d()Lq11;
    .locals 7

    iget-object v0, p0, LXw;->k:Ljava/lang/String;

    if-nez v0, :cond_0

    iget-object v0, p0, LXw;->m:Ljava/lang/Object;

    check-cast v0, Ln11;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    :cond_0
    :goto_0
    move-object v2, v0

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    goto :goto_0

    :goto_1
    new-instance v1, Lq11;

    if-eqz v2, :cond_2

    invoke-virtual {p0}, LXw;->e()LRc1;

    move-result-object v3

    iget-object v0, p0, LXw;->n:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Ljava/util/LinkedHashMap;

    iget-object v0, p0, LXw;->o:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Ljava/util/LinkedHashMap;

    iget-object v6, p0, LXw;->l:Ljava/util/ArrayList;

    invoke-direct/range {v1 .. v6}, Lq11;-><init>(Ljava/lang/String;LRc1;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;)V

    return-object v1

    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Required value was null."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final e()LRc1;
    .locals 11

    sget-object v0, LB20;->e:Lv10;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    iget-object v2, p0, LXw;->f:Ljava/util/LinkedHashMap;

    if-eqz v1, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LB20;

    iget-object v3, v1, LB20;->a:Ljava/lang/String;

    invoke-interface {v2, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_0

    iget-object v5, v1, LB20;->a:Ljava/lang/String;

    const-class v3, Lkt1;

    const-class v4, Ljava/lang/String;

    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    const/4 v6, 0x0

    if-eqz v3, :cond_1

    new-instance v3, LIi;

    new-array v4, v6, [Lje;

    new-instance v6, LBs;

    const/4 v7, 0x2

    invoke-direct {v6, v7, p0, v1}, LBs;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {v3, v5, v4, v6}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function2;)V

    goto/16 :goto_2

    :cond_1
    sget-object v3, Lme;->a:LGV0;

    new-instance v3, Lkotlin/Pair;

    sget-object v7, LIF1;->a:LJF1;

    invoke-virtual {v7, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v3, v8, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v8, Lme;->a:LGV0;

    invoke-virtual {v8, v3}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lje;

    if-nez v3, :cond_2

    sget-object v3, Lh61;->e:Lh61;

    new-instance v8, Lje;

    new-instance v9, LqL0;

    invoke-virtual {v7, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    invoke-direct {v9, v7, v6, v3}, LqL0;-><init>(LXD0;ZLte0;)V

    iget-object v3, p0, LXw;->a:Lmg2;

    invoke-direct {v8, v9, v3}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v3, v8

    :cond_2
    filled-new-array {v3}, [Lje;

    move-result-object v6

    new-instance v7, Ld2;

    const/16 v3, 0xb

    invoke-direct {v7, v3, p0, v1}, Ld2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const-class v3, LTi2;

    invoke-virtual {v3, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v4, Lmp;

    const/4 v8, 0x0

    const/4 v9, 0x3

    invoke-direct/range {v4 .. v9}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_1
    move-object v3, v4

    goto :goto_2

    :cond_3
    sget-object v1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    invoke-virtual {v3, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    new-instance v4, Lmp;

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-direct/range {v4 .. v9}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_4
    sget-object v1, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    invoke-virtual {v3, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    new-instance v4, Lmp;

    const/4 v8, 0x0

    const/4 v9, 0x1

    invoke-direct/range {v4 .. v9}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_5
    sget-object v1, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    invoke-virtual {v3, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    new-instance v4, Lmp;

    const/4 v8, 0x0

    const/4 v9, 0x2

    invoke-direct/range {v4 .. v9}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_6
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    new-instance v4, Lmp;

    const/4 v8, 0x0

    const/4 v9, 0x4

    invoke-direct/range {v4 .. v9}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_7
    new-instance v1, LIi;

    invoke-direct {v1, v5, v6, v7}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    move-object v3, v1

    :goto_2
    invoke-interface {v2, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_0

    :cond_8
    new-instance v0, Ljava/util/LinkedHashMap;

    iget-object v1, p0, LXw;->g:Ljava/util/LinkedHashMap;

    invoke-interface {v1}, Ljava/util/Map;->size()I

    move-result v3

    invoke-static {v3}, LgW0;->e0(I)I

    move-result v3

    invoke-direct {v0, v3}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LEi;

    iget-object v3, v3, LEi;->c:LM32;

    if-eqz v3, :cond_9

    invoke-interface {v0, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_9
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Required value was null."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_a
    invoke-static {v2, v0}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v0

    invoke-static {v0}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v4

    iget-object v2, p0, LXw;->b:Lte0;

    new-instance v0, Ljava/util/LinkedHashMap;

    iget-object v1, p0, LXw;->e:Ljava/util/LinkedHashMap;

    invoke-interface {v1}, Ljava/util/Map;->size()I

    move-result v3

    invoke-static {v3}, LgW0;->e0(I)I

    move-result v3

    invoke-direct {v0, v3}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_e

    iget-object v1, p0, LXw;->d:Ljava/util/LinkedHashMap;

    invoke-static {v1, v0}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v3

    iget-object v5, p0, LXw;->c:Lty2;

    new-instance v6, Ljava/util/LinkedHashMap;

    iget-object v0, p0, LXw;->h:Ljava/util/LinkedHashMap;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v1

    invoke-static {v1}, LgW0;->e0(I)I

    move-result v1

    invoke-direct {v6, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_b

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lxt1;

    new-instance v8, Lwt1;

    iget-object v9, v1, Lxt1;->a:Ljava/lang/String;

    iget-object v1, v1, Lxt1;->b:Lr42;

    invoke-direct {v8, v9, v1}, Lwt1;-><init>(Ljava/lang/String;Lr42;)V

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_b
    new-instance v7, Ljava/util/LinkedHashMap;

    iget-object v0, p0, LXw;->i:Ljava/util/LinkedHashMap;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v1

    invoke-static {v1}, LgW0;->e0(I)I

    move-result v1

    invoke-direct {v7, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v8

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LJD;

    iget-object v9, v1, LJD;->a:Ljava/lang/String;

    iget-object v1, v1, LJD;->b:Lte0;

    if-eqz v1, :cond_c

    new-instance v10, LID;

    invoke-direct {v10, v9, v1}, LID;-><init>(Ljava/lang/String;Lte0;)V

    invoke-interface {v7, v8, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_5

    :cond_c
    const-string v0, "The constant \'"

    const-string v1, "\' doesn\'t have getter."

    invoke-static {v0, v9, v1}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_d
    new-instance v1, LRc1;

    invoke-direct/range {v1 .. v7}, LRc1;-><init>(Lte0;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Lty2;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;)V

    return-object v1

    :cond_e
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0
.end method

.method public final f()Ljava/util/LinkedHashMap;
    .locals 1

    iget-object v0, p0, LXw;->f:Ljava/util/LinkedHashMap;

    return-object v0
.end method

.method public final g()Lmg2;
    .locals 1

    iget-object v0, p0, LXw;->a:Lmg2;

    return-object v0
.end method

.method public h()Lje;
    .locals 1

    iget-object v0, p0, LXw;->n:Ljava/lang/Object;

    check-cast v0, Lje;

    return-object v0
.end method

.method public final i()Ljava/util/LinkedHashMap;
    .locals 1

    iget-object v0, p0, LXw;->h:Ljava/util/LinkedHashMap;

    return-object v0
.end method

.method public j(LTn2;)V
    .locals 3

    iget-object v0, p0, LXw;->n:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    iget-object v1, p1, LTn2;->a:Ljava/lang/String;

    if-eqz v1, :cond_1

    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    const-string p1, "The module definition defines more than one view with name "

    const-string v0, "."

    invoke-static {p1, v1, v0}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    const-string v1, "DEFAULT_MODULE_VIEW"

    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    return-void
.end method
