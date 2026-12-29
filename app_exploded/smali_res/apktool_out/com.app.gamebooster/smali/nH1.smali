.class public final LnH1;
.super LJm;
.source "SourceFile"


# instance fields
.field public A:Z

.field public final p:Landroid/content/Context;

.field public final q:LuH1;

.field public final r:Ljava/lang/Class;

.field public final s:Lvh0;

.field public t:Leg0;

.field public u:Ljava/lang/Object;

.field public v:Ljava/util/ArrayList;

.field public w:LnH1;

.field public x:LnH1;

.field public final y:Z

.field public z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LxH1;

    invoke-direct {v0}, LJm;-><init>()V

    sget-object v1, LnU;->c:LnU;

    invoke-virtual {v0, v1}, LJm;->d(LnU;)LJm;

    move-result-object v0

    check-cast v0, LxH1;

    invoke-virtual {v0}, LJm;->i()LJm;

    move-result-object v0

    check-cast v0, LxH1;

    invoke-virtual {v0}, LJm;->m()LJm;

    move-result-object v0

    check-cast v0, LxH1;

    return-void
.end method

.method public constructor <init>(Lcom/bumptech/glide/a;LuH1;Ljava/lang/Class;Landroid/content/Context;)V
    .locals 3

    invoke-direct {p0}, LJm;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, LnH1;->y:Z

    iput-object p2, p0, LnH1;->q:LuH1;

    iput-object p3, p0, LnH1;->r:Ljava/lang/Class;

    iput-object p4, p0, LnH1;->p:Landroid/content/Context;

    iget-object p4, p2, LuH1;->a:Lcom/bumptech/glide/a;

    iget-object p4, p4, Lcom/bumptech/glide/a;->c:Lvh0;

    iget-object p4, p4, Lvh0;->f:Lbi;

    invoke-virtual {p4, p3}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Leg0;

    if-nez v0, :cond_1

    invoke-virtual {p4}, Lbi;->entrySet()Ljava/util/Set;

    move-result-object p4

    check-cast p4, LVh;

    invoke-virtual {p4}, LVh;->iterator()Ljava/util/Iterator;

    move-result-object p4

    :cond_0
    :goto_0
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Class;

    invoke-virtual {v2, p3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Leg0;

    goto :goto_0

    :cond_1
    if-nez v0, :cond_2

    sget-object v0, Lvh0;->k:Leg0;

    :cond_2
    iput-object v0, p0, LnH1;->t:Leg0;

    iget-object p1, p1, Lcom/bumptech/glide/a;->c:Lvh0;

    iput-object p1, p0, LnH1;->s:Lvh0;

    iget-object p1, p2, LuH1;->i:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    if-nez p3, :cond_3

    invoke-virtual {p0}, LnH1;->q()LnH1;

    goto :goto_1

    :cond_3
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_4
    monitor-enter p2

    :try_start_0
    iget-object p1, p2, LuH1;->j:LxH1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p2

    invoke-virtual {p0, p1}, LnH1;->r(LJm;)LnH1;

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method


# virtual methods
.method public final bridge synthetic a(LJm;)LJm;
    .locals 0

    invoke-virtual {p0, p1}, LnH1;->r(LJm;)LnH1;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic b()LJm;
    .locals 1

    invoke-virtual {p0}, LnH1;->t()LnH1;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, LnH1;->t()LnH1;

    move-result-object v0

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, LnH1;

    if-eqz v0, :cond_0

    check-cast p1, LnH1;

    invoke-super {p0, p1}, LJm;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LnH1;->r:Ljava/lang/Class;

    iget-object v1, p1, LnH1;->r:Ljava/lang/Class;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LnH1;->t:Leg0;

    iget-object v1, p1, LnH1;->t:Leg0;

    invoke-virtual {v0, v1}, Leg0;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LnH1;->u:Ljava/lang/Object;

    iget-object v1, p1, LnH1;->u:Ljava/lang/Object;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LnH1;->v:Ljava/util/ArrayList;

    iget-object v1, p1, LnH1;->v:Ljava/util/ArrayList;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LnH1;->w:LnH1;

    iget-object v1, p1, LnH1;->w:LnH1;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LnH1;->x:LnH1;

    iget-object v1, p1, LnH1;->x:LnH1;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, LnH1;->y:Z

    iget-boolean v1, p1, LnH1;->y:Z

    if-ne v0, v1, :cond_0

    iget-boolean v0, p0, LnH1;->z:Z

    iget-boolean p1, p1, LnH1;->z:Z

    if-ne v0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 2

    invoke-super {p0}, LJm;->hashCode()I

    move-result v0

    iget-object v1, p0, LnH1;->r:Ljava/lang/Class;

    invoke-static {v0, v1}, Lfl2;->h(ILjava/lang/Object;)I

    move-result v0

    iget-object v1, p0, LnH1;->t:Leg0;

    invoke-static {v0, v1}, Lfl2;->h(ILjava/lang/Object;)I

    move-result v0

    iget-object v1, p0, LnH1;->u:Ljava/lang/Object;

    invoke-static {v0, v1}, Lfl2;->h(ILjava/lang/Object;)I

    move-result v0

    iget-object v1, p0, LnH1;->v:Ljava/util/ArrayList;

    invoke-static {v0, v1}, Lfl2;->h(ILjava/lang/Object;)I

    move-result v0

    iget-object v1, p0, LnH1;->w:LnH1;

    invoke-static {v0, v1}, Lfl2;->h(ILjava/lang/Object;)I

    move-result v0

    iget-object v1, p0, LnH1;->x:LnH1;

    invoke-static {v0, v1}, Lfl2;->h(ILjava/lang/Object;)I

    move-result v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lfl2;->h(ILjava/lang/Object;)I

    move-result v0

    iget-boolean v1, p0, LnH1;->y:Z

    invoke-static {v1, v0}, Lfl2;->g(II)I

    move-result v0

    iget-boolean v1, p0, LnH1;->z:Z

    invoke-static {v1, v0}, Lfl2;->g(II)I

    move-result v0

    return v0
.end method

.method public final q()LnH1;
    .locals 1

    iget-boolean v0, p0, LJm;->m:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LnH1;->t()LnH1;

    move-result-object v0

    invoke-virtual {v0}, LnH1;->q()LnH1;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-virtual {p0}, LJm;->j()V

    return-object p0
.end method

.method public final r(LJm;)LnH1;
    .locals 0

    invoke-static {p1}, LH02;->o(Ljava/lang/Object;)V

    invoke-super {p0, p1}, LJm;->a(LJm;)LJm;

    move-result-object p1

    check-cast p1, LnH1;

    return-object p1
.end method

.method public final s(Ljava/lang/Object;Lh62;LoH1;Leg0;Lbs1;IILJm;)LjH1;
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    move-object/from16 v1, p4

    move-object/from16 v7, p8

    iget-object v3, v0, LnH1;->x:LnH1;

    if-eqz v3, :cond_0

    new-instance v3, LP10;

    move-object/from16 v4, p3

    invoke-direct {v3, v2, v4}, LP10;-><init>(Ljava/lang/Object;LoH1;)V

    move-object v13, v3

    move-object/from16 v16, v13

    goto :goto_0

    :cond_0
    move-object/from16 v4, p3

    const/4 v3, 0x0

    move-object/from16 v16, v3

    move-object v13, v4

    :goto_0
    iget-object v3, v0, LnH1;->w:LnH1;

    if-eqz v3, :cond_8

    iget-boolean v4, v0, LnH1;->A:Z

    if-nez v4, :cond_7

    iget-object v4, v3, LnH1;->t:Leg0;

    iget-boolean v5, v3, LnH1;->y:Z

    if-eqz v5, :cond_1

    move-object/from16 v17, v1

    goto :goto_1

    :cond_1
    move-object/from16 v17, v4

    :goto_1
    const/16 v4, 0x8

    iget v3, v3, LJm;->a:I

    invoke-static {v3, v4}, LJm;->f(II)Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_2

    iget-object v3, v0, LnH1;->w:LnH1;

    iget-object v3, v3, LJm;->c:Lbs1;

    :goto_2
    move-object/from16 v18, v3

    goto :goto_3

    :cond_2
    invoke-virtual/range {p5 .. p5}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    if-eqz v3, :cond_5

    if-eq v3, v4, :cond_5

    const/4 v5, 0x2

    if-eq v3, v5, :cond_4

    const/4 v5, 0x3

    if-ne v3, v5, :cond_3

    sget-object v3, Lbs1;->c:Lbs1;

    goto :goto_2

    :cond_3
    new-instance v1, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "unknown priority: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, v0, LJm;->c:Lbs1;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_4
    sget-object v3, Lbs1;->b:Lbs1;

    goto :goto_2

    :cond_5
    sget-object v3, Lbs1;->a:Lbs1;

    goto :goto_2

    :goto_3
    iget-object v3, v0, LnH1;->w:LnH1;

    iget v5, v3, LJm;->f:I

    iget v3, v3, LJm;->e:I

    invoke-static/range {p6 .. p7}, Lfl2;->i(II)Z

    move-result v6

    if-eqz v6, :cond_6

    iget-object v6, v0, LnH1;->w:LnH1;

    iget v8, v6, LJm;->f:I

    iget v6, v6, LJm;->e:I

    invoke-static {v8, v6}, Lfl2;->i(II)Z

    move-result v6

    if-nez v6, :cond_6

    iget v5, v7, LJm;->f:I

    iget v3, v7, LJm;->e:I

    :cond_6
    move/from16 v19, v3

    move/from16 v20, v5

    new-instance v3, LDa2;

    invoke-direct {v3, v2, v13}, LDa2;-><init>(Ljava/lang/Object;LoH1;)V

    iget-object v2, v0, LnH1;->p:Landroid/content/Context;

    move-object v13, v3

    iget-object v3, v0, LnH1;->s:Lvh0;

    iget-object v5, v0, LnH1;->u:Ljava/lang/Object;

    iget-object v6, v0, LnH1;->r:Ljava/lang/Class;

    iget-object v12, v0, LnH1;->v:Ljava/util/ArrayList;

    iget-object v14, v3, Lvh0;->g:LS00;

    iget-object v15, v1, Leg0;->a:La91;

    new-instance v1, LWU1;

    move-object/from16 v4, p1

    move-object/from16 v11, p2

    move-object/from16 v10, p5

    move/from16 v8, p6

    move/from16 v9, p7

    invoke-direct/range {v1 .. v15}, LWU1;-><init>(Landroid/content/Context;Lvh0;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Class;LJm;IILbs1;Lh62;Ljava/util/ArrayList;LoH1;LS00;La91;)V

    move-object v10, v1

    const/4 v1, 0x1

    iput-boolean v1, v0, LnH1;->A:Z

    iget-object v1, v0, LnH1;->w:LnH1;

    move-object v9, v1

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object v4, v13

    move-object/from16 v5, v17

    move-object/from16 v6, v18

    move/from16 v8, v19

    move/from16 v7, v20

    invoke-virtual/range {v1 .. v9}, LnH1;->s(Ljava/lang/Object;Lh62;LoH1;Leg0;Lbs1;IILJm;)LjH1;

    move-result-object v1

    const/4 v2, 0x0

    iput-boolean v2, v0, LnH1;->A:Z

    iput-object v10, v13, LDa2;->c:LWU1;

    iput-object v1, v13, LDa2;->d:LjH1;

    move-object/from16 v7, p8

    goto :goto_4

    :cond_7
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_8
    iget-object v2, v0, LnH1;->p:Landroid/content/Context;

    iget-object v3, v0, LnH1;->s:Lvh0;

    iget-object v5, v0, LnH1;->u:Ljava/lang/Object;

    iget-object v6, v0, LnH1;->r:Ljava/lang/Class;

    iget-object v12, v0, LnH1;->v:Ljava/util/ArrayList;

    iget-object v14, v3, Lvh0;->g:LS00;

    iget-object v15, v1, Leg0;->a:La91;

    new-instance v1, LWU1;

    move-object/from16 v4, p1

    move-object/from16 v11, p2

    move-object/from16 v10, p5

    move/from16 v8, p6

    move/from16 v9, p7

    move-object/from16 v7, p8

    invoke-direct/range {v1 .. v15}, LWU1;-><init>(Landroid/content/Context;Lvh0;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Class;LJm;IILbs1;Lh62;Ljava/util/ArrayList;LoH1;LS00;La91;)V

    move-object v13, v1

    :goto_4
    if-nez v16, :cond_9

    return-object v13

    :cond_9
    iget-object v1, v0, LnH1;->x:LnH1;

    iget v2, v1, LJm;->f:I

    iget v1, v1, LJm;->e:I

    invoke-static/range {p6 .. p7}, Lfl2;->i(II)Z

    move-result v3

    if-eqz v3, :cond_a

    iget-object v3, v0, LnH1;->x:LnH1;

    iget v4, v3, LJm;->f:I

    iget v3, v3, LJm;->e:I

    invoke-static {v4, v3}, Lfl2;->i(II)Z

    move-result v3

    if-nez v3, :cond_a

    iget v2, v7, LJm;->f:I

    iget v1, v7, LJm;->e:I

    :cond_a
    move v8, v1

    move v7, v2

    iget-object v1, v0, LnH1;->x:LnH1;

    iget-object v5, v1, LnH1;->t:Leg0;

    iget-object v6, v1, LJm;->c:Lbs1;

    move-object v9, v1

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, v16

    invoke-virtual/range {v1 .. v9}, LnH1;->s(Ljava/lang/Object;Lh62;LoH1;Leg0;Lbs1;IILJm;)LjH1;

    move-result-object v1

    iput-object v13, v4, LP10;->c:LjH1;

    iput-object v1, v4, LP10;->d:LjH1;

    return-object v4
.end method

.method public final t()LnH1;
    .locals 3

    invoke-super {p0}, LJm;->b()LJm;

    move-result-object v0

    check-cast v0, LnH1;

    iget-object v1, v0, LnH1;->t:Leg0;

    invoke-virtual {v1}, Leg0;->a()Leg0;

    move-result-object v1

    iput-object v1, v0, LnH1;->t:Leg0;

    iget-object v1, v0, LnH1;->v:Ljava/util/ArrayList;

    if-eqz v1, :cond_0

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, v0, LnH1;->v:Ljava/util/ArrayList;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, LnH1;->v:Ljava/util/ArrayList;

    :cond_0
    iget-object v1, v0, LnH1;->w:LnH1;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, LnH1;->t()LnH1;

    move-result-object v1

    iput-object v1, v0, LnH1;->w:LnH1;

    :cond_1
    iget-object v1, v0, LnH1;->x:LnH1;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, LnH1;->t()LnH1;

    move-result-object v1

    iput-object v1, v0, LnH1;->x:LnH1;

    :cond_2
    return-object v0
.end method

.method public final u(Lh62;LJm;)V
    .locals 10

    invoke-static {p1}, LH02;->o(Ljava/lang/Object;)V

    iget-boolean v0, p0, LnH1;->z:Z

    if-eqz v0, :cond_5

    new-instance v2, Ljava/lang/Object;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iget-object v5, p0, LnH1;->t:Leg0;

    iget-object v6, p2, LJm;->c:Lbs1;

    iget v7, p2, LJm;->f:I

    iget v8, p2, LJm;->e:I

    const/4 v4, 0x0

    move-object v1, p0

    move-object v3, p1

    move-object v9, p2

    invoke-virtual/range {v1 .. v9}, LnH1;->s(Ljava/lang/Object;Lh62;LoH1;Leg0;Lbs1;IILJm;)LjH1;

    move-result-object p1

    invoke-interface {v3}, Lh62;->a()LjH1;

    move-result-object p2

    invoke-interface {p1, p2}, LjH1;->e(LjH1;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-boolean v0, v9, LJm;->d:Z

    if-nez v0, :cond_0

    invoke-interface {p2}, LjH1;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-string p1, "Argument must not be null"

    invoke-static {p2, p1}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2}, LjH1;->isRunning()Z

    move-result p1

    if-nez p1, :cond_1

    invoke-interface {p2}, LjH1;->j()V

    :cond_1
    return-void

    :cond_2
    :goto_0
    iget-object p2, v1, LnH1;->q:LuH1;

    invoke-virtual {p2, v3}, LuH1;->i(Lh62;)V

    invoke-interface {v3, p1}, Lh62;->g(LjH1;)V

    iget-object p2, v1, LnH1;->q:LuH1;

    monitor-enter p2

    :try_start_0
    iget-object v0, p2, LuH1;->f:Ll62;

    iget-object v0, v0, Ll62;->a:Ljava/util/Set;

    invoke-interface {v0, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    iget-object v0, p2, LuH1;->d:LiV1;

    const-string v2, "RequestTracker"

    iget-object v3, v0, LiV1;->c:Ljava/lang/Object;

    check-cast v3, Ljava/util/Set;

    invoke-interface {v3, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    iget-boolean v3, v0, LiV1;->b:Z

    if-nez v3, :cond_3

    invoke-interface {p1}, LjH1;->j()V

    goto :goto_1

    :cond_3
    invoke-interface {p1}, LjH1;->clear()V

    const/4 v3, 0x2

    invoke-static {v2, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v3

    if-eqz v3, :cond_4

    const-string v3, "Paused, delaying request"

    invoke-static {v2, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_4
    iget-object v0, v0, LiV1;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashSet;

    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    monitor-exit p2

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_5
    move-object v1, p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "You must call #load() before calling #into()"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final v(Landroid/widget/ImageView;)V
    .locals 4

    invoke-static {}, Lfl2;->a()V

    invoke-static {p1}, LH02;->o(Ljava/lang/Object;)V

    const/16 v0, 0x800

    iget v1, p0, LJm;->a:I

    invoke-static {v1, v0}, LJm;->f(II)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/widget/ImageView;->getScaleType()Landroid/widget/ImageView$ScaleType;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v0, LmH1;->a:[I

    invoke-virtual {p1}, Landroid/widget/ImageView;->getScaleType()Landroid/widget/ImageView$ScaleType;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    :pswitch_0
    invoke-virtual {p0}, LnH1;->t()LnH1;

    move-result-object v0

    sget-object v2, LCV;->c:LCV;

    new-instance v3, Lev;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v0, v2, v3}, LJm;->g(LCV;LLo;)LJm;

    move-result-object v0

    iput-boolean v1, v0, LJm;->n:Z

    goto :goto_1

    :pswitch_1
    invoke-virtual {p0}, LnH1;->t()LnH1;

    move-result-object v0

    sget-object v2, LCV;->b:LCV;

    new-instance v3, Ls80;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v0, v2, v3}, LJm;->g(LCV;LLo;)LJm;

    move-result-object v0

    iput-boolean v1, v0, LJm;->n:Z

    goto :goto_1

    :pswitch_2
    invoke-virtual {p0}, LnH1;->t()LnH1;

    move-result-object v0

    sget-object v2, LCV;->c:LCV;

    new-instance v3, Lev;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v0, v2, v3}, LJm;->g(LCV;LLo;)LJm;

    move-result-object v0

    iput-boolean v1, v0, LJm;->n:Z

    goto :goto_1

    :pswitch_3
    invoke-virtual {p0}, LnH1;->t()LnH1;

    move-result-object v0

    sget-object v1, LCV;->d:LCV;

    new-instance v2, Ldv;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v0, v1, v2}, LJm;->g(LCV;LLo;)LJm;

    move-result-object v0

    goto :goto_1

    :cond_0
    :goto_0
    move-object v0, p0

    :goto_1
    iget-object v1, p0, LnH1;->s:Lvh0;

    iget-object v1, v1, Lvh0;->c:LTA1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-class v1, Landroid/graphics/Bitmap;

    iget-object v2, p0, LnH1;->r:Ljava/lang/Class;

    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance v1, LCo;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, LCo;-><init>(Landroid/widget/ImageView;I)V

    goto :goto_2

    :cond_1
    const-class v1, Landroid/graphics/drawable/Drawable;

    invoke-virtual {v1, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_2

    new-instance v1, LCo;

    const/4 v2, 0x1

    invoke-direct {v1, p1, v2}, LCo;-><init>(Landroid/widget/ImageView;I)V

    :goto_2
    invoke-virtual {p0, v1, v0}, LnH1;->u(Lh62;LJm;)V

    return-void

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Unhandled class: "

    const-string v1, ", try .as*(Class).transcode(ResourceTranscoder)"

    invoke-static {v0, v1, v2}, LMm1;->r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final w(Ljava/lang/Object;)LnH1;
    .locals 1

    iget-boolean v0, p0, LJm;->m:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LnH1;->t()LnH1;

    move-result-object v0

    invoke-virtual {v0, p1}, LnH1;->w(Ljava/lang/Object;)LnH1;

    move-result-object p1

    return-object p1

    :cond_0
    iput-object p1, p0, LnH1;->u:Ljava/lang/Object;

    const/4 p1, 0x1

    iput-boolean p1, p0, LnH1;->z:Z

    invoke-virtual {p0}, LJm;->j()V

    return-object p0
.end method
