.class public final LJA0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/String;

.field public static final b:Ljava/lang/String;

.field public static final c:Ljava/lang/String;

.field public static final d:Ljava/lang/String;

.field public static final e:Lkx;

.field public static final f:LRc0;

.field public static final g:Lkx;

.field public static final h:Ljava/util/HashMap;

.field public static final i:Ljava/util/HashMap;

.field public static final j:Ljava/util/HashMap;

.field public static final k:Ljava/util/HashMap;

.field public static final l:Ljava/util/HashMap;

.field public static final m:Ljava/util/HashMap;

.field public static final n:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Lcf0;->c:Lcf0;

    iget-object v2, v1, Lgf0;->a:LRc0;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v2, 0x2e

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v1, v1, Lgf0;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v0, LJA0;->a:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Ldf0;->c:Ldf0;

    iget-object v3, v1, Lgf0;->a:LRc0;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v1, v1, Lgf0;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v0, LJA0;->b:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Lff0;->c:Lff0;

    iget-object v3, v1, Lgf0;->a:LRc0;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v1, v1, Lgf0;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v0, LJA0;->c:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Lef0;->c:Lef0;

    iget-object v3, v1, Lgf0;->a:LRc0;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v1, v1, Lgf0;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v0, LJA0;->d:Ljava/lang/String;

    new-instance v0, LRc0;

    const-string v1, "kotlin.jvm.functions.FunctionN"

    invoke-direct {v0, v1}, LRc0;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lfk0;->t0(LRc0;)Lkx;

    move-result-object v0

    sput-object v0, LJA0;->e:Lkx;

    invoke-virtual {v0}, Lkx;->a()LRc0;

    move-result-object v0

    sput-object v0, LJA0;->f:LRc0;

    sget-object v0, LCZ1;->u:Lkx;

    sput-object v0, LJA0;->g:Lkx;

    const-class v0, Ljava/lang/Class;

    invoke-static {v0}, LJA0;->d(Ljava/lang/Class;)Lkx;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, LJA0;->h:Ljava/util/HashMap;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, LJA0;->i:Ljava/util/HashMap;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, LJA0;->j:Ljava/util/HashMap;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, LJA0;->k:Ljava/util/HashMap;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, LJA0;->l:Ljava/util/HashMap;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, LJA0;->m:Ljava/util/HashMap;

    sget-object v0, LFZ1;->B:LRc0;

    invoke-static {v0}, Lfk0;->t0(LRc0;)Lkx;

    move-result-object v0

    sget-object v1, LFZ1;->J:LRc0;

    new-instance v3, Lkx;

    iget-object v4, v0, Lkx;->a:LRc0;

    invoke-static {v1, v4}, Ls81;->h0(LRc0;LRc0;)LRc0;

    move-result-object v1

    const/4 v5, 0x0

    invoke-direct {v3, v4, v1, v5}, Lkx;-><init>(LRc0;LRc0;Z)V

    new-instance v6, LIA0;

    const-class v1, Ljava/lang/Iterable;

    invoke-static {v1}, LJA0;->d(Ljava/lang/Class;)Lkx;

    move-result-object v1

    invoke-direct {v6, v1, v0, v3}, LIA0;-><init>(Lkx;Lkx;Lkx;)V

    sget-object v0, LFZ1;->A:LRc0;

    invoke-static {v0}, Lfk0;->t0(LRc0;)Lkx;

    move-result-object v0

    sget-object v1, LFZ1;->I:LRc0;

    new-instance v3, Lkx;

    iget-object v4, v0, Lkx;->a:LRc0;

    invoke-static {v1, v4}, Ls81;->h0(LRc0;LRc0;)LRc0;

    move-result-object v1

    invoke-direct {v3, v4, v1, v5}, Lkx;-><init>(LRc0;LRc0;Z)V

    new-instance v7, LIA0;

    const-class v1, Ljava/util/Iterator;

    invoke-static {v1}, LJA0;->d(Ljava/lang/Class;)Lkx;

    move-result-object v1

    invoke-direct {v7, v1, v0, v3}, LIA0;-><init>(Lkx;Lkx;Lkx;)V

    sget-object v0, LFZ1;->C:LRc0;

    invoke-static {v0}, Lfk0;->t0(LRc0;)Lkx;

    move-result-object v0

    sget-object v1, LFZ1;->K:LRc0;

    new-instance v3, Lkx;

    iget-object v4, v0, Lkx;->a:LRc0;

    invoke-static {v1, v4}, Ls81;->h0(LRc0;LRc0;)LRc0;

    move-result-object v1

    invoke-direct {v3, v4, v1, v5}, Lkx;-><init>(LRc0;LRc0;Z)V

    new-instance v8, LIA0;

    const-class v1, Ljava/util/Collection;

    invoke-static {v1}, LJA0;->d(Ljava/lang/Class;)Lkx;

    move-result-object v1

    invoke-direct {v8, v1, v0, v3}, LIA0;-><init>(Lkx;Lkx;Lkx;)V

    sget-object v0, LFZ1;->D:LRc0;

    invoke-static {v0}, Lfk0;->t0(LRc0;)Lkx;

    move-result-object v0

    sget-object v1, LFZ1;->L:LRc0;

    new-instance v3, Lkx;

    iget-object v4, v0, Lkx;->a:LRc0;

    invoke-static {v1, v4}, Ls81;->h0(LRc0;LRc0;)LRc0;

    move-result-object v1

    invoke-direct {v3, v4, v1, v5}, Lkx;-><init>(LRc0;LRc0;Z)V

    new-instance v9, LIA0;

    const-class v1, Ljava/util/List;

    invoke-static {v1}, LJA0;->d(Ljava/lang/Class;)Lkx;

    move-result-object v1

    invoke-direct {v9, v1, v0, v3}, LIA0;-><init>(Lkx;Lkx;Lkx;)V

    sget-object v0, LFZ1;->F:LRc0;

    invoke-static {v0}, Lfk0;->t0(LRc0;)Lkx;

    move-result-object v0

    sget-object v1, LFZ1;->N:LRc0;

    new-instance v3, Lkx;

    iget-object v4, v0, Lkx;->a:LRc0;

    invoke-static {v1, v4}, Ls81;->h0(LRc0;LRc0;)LRc0;

    move-result-object v1

    invoke-direct {v3, v4, v1, v5}, Lkx;-><init>(LRc0;LRc0;Z)V

    new-instance v10, LIA0;

    const-class v1, Ljava/util/Set;

    invoke-static {v1}, LJA0;->d(Ljava/lang/Class;)Lkx;

    move-result-object v1

    invoke-direct {v10, v1, v0, v3}, LIA0;-><init>(Lkx;Lkx;Lkx;)V

    sget-object v0, LFZ1;->E:LRc0;

    invoke-static {v0}, Lfk0;->t0(LRc0;)Lkx;

    move-result-object v0

    sget-object v1, LFZ1;->M:LRc0;

    new-instance v3, Lkx;

    iget-object v4, v0, Lkx;->a:LRc0;

    invoke-static {v1, v4}, Ls81;->h0(LRc0;LRc0;)LRc0;

    move-result-object v1

    invoke-direct {v3, v4, v1, v5}, Lkx;-><init>(LRc0;LRc0;Z)V

    new-instance v11, LIA0;

    const-class v1, Ljava/util/ListIterator;

    invoke-static {v1}, LJA0;->d(Ljava/lang/Class;)Lkx;

    move-result-object v1

    invoke-direct {v11, v1, v0, v3}, LIA0;-><init>(Lkx;Lkx;Lkx;)V

    sget-object v0, LFZ1;->G:LRc0;

    invoke-static {v0}, Lfk0;->t0(LRc0;)Lkx;

    move-result-object v1

    sget-object v3, LFZ1;->O:LRc0;

    new-instance v4, Lkx;

    iget-object v12, v1, Lkx;->a:LRc0;

    invoke-static {v3, v12}, Ls81;->h0(LRc0;LRc0;)LRc0;

    move-result-object v3

    invoke-direct {v4, v12, v3, v5}, Lkx;-><init>(LRc0;LRc0;Z)V

    new-instance v12, LIA0;

    const-class v3, Ljava/util/Map;

    invoke-static {v3}, LJA0;->d(Ljava/lang/Class;)Lkx;

    move-result-object v3

    invoke-direct {v12, v3, v1, v4}, LIA0;-><init>(Lkx;Lkx;Lkx;)V

    invoke-static {v0}, Lfk0;->t0(LRc0;)Lkx;

    move-result-object v0

    sget-object v1, LFZ1;->H:LRc0;

    iget-object v1, v1, LRc0;->a:LSc0;

    invoke-virtual {v1}, LSc0;->f()Lo41;

    move-result-object v1

    invoke-virtual {v0, v1}, Lkx;->d(Lo41;)Lkx;

    move-result-object v0

    sget-object v1, LFZ1;->P:LRc0;

    new-instance v3, Lkx;

    iget-object v4, v0, Lkx;->a:LRc0;

    invoke-static {v1, v4}, Ls81;->h0(LRc0;LRc0;)LRc0;

    move-result-object v1

    invoke-direct {v3, v4, v1, v5}, Lkx;-><init>(LRc0;LRc0;Z)V

    new-instance v13, LIA0;

    const-class v1, Ljava/util/Map$Entry;

    invoke-static {v1}, LJA0;->d(Ljava/lang/Class;)Lkx;

    move-result-object v1

    invoke-direct {v13, v1, v0, v3}, LIA0;-><init>(Lkx;Lkx;Lkx;)V

    filled-new-array/range {v6 .. v13}, [LIA0;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LJA0;->n:Ljava/util/List;

    const-class v1, Ljava/lang/Object;

    sget-object v3, LFZ1;->a:LSc0;

    invoke-static {v1, v3}, LJA0;->c(Ljava/lang/Class;LSc0;)V

    const-class v1, Ljava/lang/String;

    sget-object v3, LFZ1;->f:LSc0;

    invoke-static {v1, v3}, LJA0;->c(Ljava/lang/Class;LSc0;)V

    const-class v1, Ljava/lang/CharSequence;

    sget-object v3, LFZ1;->e:LSc0;

    invoke-static {v1, v3}, LJA0;->c(Ljava/lang/Class;LSc0;)V

    const-class v1, Ljava/lang/Throwable;

    sget-object v3, LFZ1;->k:LRc0;

    invoke-static {v1, v3}, LJA0;->b(Ljava/lang/Class;LRc0;)V

    const-class v1, Ljava/lang/Cloneable;

    sget-object v3, LFZ1;->c:LSc0;

    invoke-static {v1, v3}, LJA0;->c(Ljava/lang/Class;LSc0;)V

    const-class v1, Ljava/lang/Number;

    sget-object v3, LFZ1;->i:LSc0;

    invoke-static {v1, v3}, LJA0;->c(Ljava/lang/Class;LSc0;)V

    const-class v1, Ljava/lang/Comparable;

    sget-object v3, LFZ1;->l:LRc0;

    invoke-static {v1, v3}, LJA0;->b(Ljava/lang/Class;LRc0;)V

    const-class v1, Ljava/lang/Enum;

    sget-object v3, LFZ1;->j:LSc0;

    invoke-static {v1, v3}, LJA0;->c(Ljava/lang/Class;LSc0;)V

    const-class v1, Ljava/lang/annotation/Annotation;

    sget-object v3, LFZ1;->s:LRc0;

    invoke-static {v1, v3}, LJA0;->b(Ljava/lang/Class;LRc0;)V

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LIA0;

    iget-object v3, v1, LIA0;->a:Lkx;

    iget-object v4, v1, LIA0;->b:Lkx;

    iget-object v1, v1, LIA0;->c:Lkx;

    invoke-static {v3, v4}, LJA0;->a(Lkx;Lkx;)V

    invoke-virtual {v1}, Lkx;->a()LRc0;

    move-result-object v6

    sget-object v7, LJA0;->i:Ljava/util/HashMap;

    iget-object v6, v6, LRc0;->a:LSc0;

    invoke-virtual {v7, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v3, LJA0;->l:Ljava/util/HashMap;

    invoke-virtual {v3, v1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v3, LJA0;->m:Ljava/util/HashMap;

    invoke-virtual {v3, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v4}, Lkx;->a()LRc0;

    move-result-object v3

    invoke-virtual {v1}, Lkx;->a()LRc0;

    move-result-object v4

    sget-object v6, LJA0;->j:Ljava/util/HashMap;

    invoke-virtual {v1}, Lkx;->a()LRc0;

    move-result-object v1

    iget-object v1, v1, LRc0;->a:LSc0;

    invoke-virtual {v6, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, LJA0;->k:Ljava/util/HashMap;

    iget-object v3, v3, LRc0;->a:LSc0;

    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    invoke-static {}, LnD0;->values()[LnD0;

    move-result-object v0

    array-length v1, v0

    move v3, v5

    :goto_1
    if-ge v3, v1, :cond_2

    aget-object v4, v0, v3

    iget-object v6, v4, LnD0;->d:LRc0;

    if-eqz v6, :cond_1

    new-instance v7, Lkx;

    invoke-virtual {v6}, LRc0;->b()LRc0;

    move-result-object v8

    iget-object v6, v6, LRc0;->a:LSc0;

    invoke-virtual {v6}, LSc0;->f()Lo41;

    move-result-object v6

    invoke-direct {v7, v8, v6}, Lkx;-><init>(LRc0;Lo41;)V

    invoke-virtual {v4}, LnD0;->d()LXr1;

    move-result-object v4

    const-string v6, "getPrimitiveType(...)"

    invoke-static {v4, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v6, LGZ1;->l:LRc0;

    iget-object v4, v4, LXr1;->a:Lo41;

    invoke-virtual {v6, v4}, LRc0;->a(Lo41;)LRc0;

    move-result-object v4

    new-instance v6, Lkx;

    invoke-virtual {v4}, LRc0;->b()LRc0;

    move-result-object v8

    iget-object v4, v4, LRc0;->a:LSc0;

    invoke-virtual {v4}, LSc0;->f()Lo41;

    move-result-object v4

    invoke-direct {v6, v8, v4}, Lkx;-><init>(LRc0;Lo41;)V

    invoke-static {v7, v6}, LJA0;->a(Lkx;Lkx;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    const/16 v0, 0xf

    invoke-static {v0}, LnD0;->a(I)V

    const/4 v0, 0x0

    throw v0

    :cond_2
    sget-object v0, LHA;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lkx;

    new-instance v3, LRc0;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v6, "kotlin.jvm.internal."

    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Lkx;->f()Lo41;

    move-result-object v6

    invoke-virtual {v6}, Lo41;->b()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "CompanionObject"

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v4, Lkx;

    invoke-virtual {v3}, LRc0;->b()LRc0;

    move-result-object v6

    iget-object v3, v3, LRc0;->a:LSc0;

    invoke-virtual {v3}, LSc0;->f()Lo41;

    move-result-object v3

    invoke-direct {v4, v6, v3}, Lkx;-><init>(LRc0;Lo41;)V

    sget-object v3, LfY1;->b:Lo41;

    invoke-virtual {v1, v3}, Lkx;->d(Lo41;)Lkx;

    move-result-object v1

    invoke-static {v4, v1}, LJA0;->a(Lkx;Lkx;)V

    goto :goto_2

    :cond_3
    move v0, v5

    :goto_3
    const/16 v1, 0x17

    if-ge v0, v1, :cond_4

    new-instance v1, LRc0;

    const-string v3, "kotlin.jvm.functions.Function"

    invoke-static {v0, v3}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v3, Lkx;

    invoke-virtual {v1}, LRc0;->b()LRc0;

    move-result-object v4

    iget-object v1, v1, LRc0;->a:LSc0;

    invoke-virtual {v1}, LSc0;->f()Lo41;

    move-result-object v1

    invoke-direct {v3, v4, v1}, Lkx;-><init>(LRc0;Lo41;)V

    new-instance v1, Lkx;

    sget-object v4, LGZ1;->l:LRc0;

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "Function"

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v6

    invoke-direct {v1, v4, v6}, Lkx;-><init>(LRc0;Lo41;)V

    invoke-static {v3, v1}, LJA0;->a(Lkx;Lkx;)V

    new-instance v1, LRc0;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v4, LJA0;->b:Ljava/lang/String;

    invoke-static {v0, v4, v3}, Lt92;->i(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, LRc0;-><init>(Ljava/lang/String;)V

    sget-object v3, LJA0;->g:Lkx;

    sget-object v4, LJA0;->i:Ljava/util/HashMap;

    iget-object v1, v1, LRc0;->a:LSc0;

    invoke-virtual {v4, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v0, v0, 0x1

    goto :goto_3

    :cond_4
    :goto_4
    const/16 v0, 0x16

    if-ge v5, v0, :cond_5

    sget-object v0, Lef0;->c:Lef0;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, v0, Lgf0;->a:LRc0;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v0, v0, Lgf0;->b:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, LRc0;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, LRc0;-><init>(Ljava/lang/String;)V

    sget-object v0, LJA0;->g:Lkx;

    sget-object v3, LJA0;->i:Ljava/util/HashMap;

    iget-object v1, v1, LRc0;->a:LSc0;

    invoke-virtual {v3, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v5, v5, 0x1

    goto :goto_4

    :cond_5
    new-instance v0, LRc0;

    const-string v1, "kotlin.concurrent.atomics.AtomicInt"

    invoke-direct {v0, v1}, LRc0;-><init>(Ljava/lang/String;)V

    const-class v1, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-static {v1}, LJA0;->d(Ljava/lang/Class;)Lkx;

    move-result-object v1

    sget-object v2, LJA0;->i:Ljava/util/HashMap;

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v2, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, LRc0;

    const-string v1, "kotlin.concurrent.atomics.AtomicLong"

    invoke-direct {v0, v1}, LRc0;-><init>(Ljava/lang/String;)V

    const-class v1, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-static {v1}, LJA0;->d(Ljava/lang/Class;)Lkx;

    move-result-object v1

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v2, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, LRc0;

    const-string v1, "kotlin.concurrent.atomics.AtomicBoolean"

    invoke-direct {v0, v1}, LRc0;-><init>(Ljava/lang/String;)V

    const-class v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-static {v1}, LJA0;->d(Ljava/lang/Class;)Lkx;

    move-result-object v1

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v2, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, LRc0;

    const-string v1, "kotlin.concurrent.atomics.AtomicReference"

    invoke-direct {v0, v1}, LRc0;-><init>(Ljava/lang/String;)V

    const-class v1, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-static {v1}, LJA0;->d(Ljava/lang/Class;)Lkx;

    move-result-object v1

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v2, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, LRc0;

    const-string v1, "kotlin.concurrent.atomics.AtomicIntArray"

    invoke-direct {v0, v1}, LRc0;-><init>(Ljava/lang/String;)V

    const-class v1, Ljava/util/concurrent/atomic/AtomicIntegerArray;

    invoke-static {v1}, LJA0;->d(Ljava/lang/Class;)Lkx;

    move-result-object v1

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v2, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, LRc0;

    const-string v1, "kotlin.concurrent.atomics.AtomicLongArray"

    invoke-direct {v0, v1}, LRc0;-><init>(Ljava/lang/String;)V

    const-class v1, Ljava/util/concurrent/atomic/AtomicLongArray;

    invoke-static {v1}, LJA0;->d(Ljava/lang/Class;)Lkx;

    move-result-object v1

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v2, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, LRc0;

    const-string v1, "kotlin.concurrent.atomics.AtomicArray"

    invoke-direct {v0, v1}, LRc0;-><init>(Ljava/lang/String;)V

    const-class v1, Ljava/util/concurrent/atomic/AtomicReferenceArray;

    invoke-static {v1}, LJA0;->d(Ljava/lang/Class;)Lkx;

    move-result-object v1

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v2, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LFZ1;->b:LSc0;

    invoke-virtual {v0}, LSc0;->g()LRc0;

    move-result-object v0

    const-class v1, Ljava/lang/Void;

    invoke-static {v1}, LJA0;->d(Ljava/lang/Class;)Lkx;

    move-result-object v1

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v2, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public static a(Lkx;Lkx;)V
    .locals 2

    invoke-virtual {p0}, Lkx;->a()LRc0;

    move-result-object v0

    iget-object v0, v0, LRc0;->a:LSc0;

    sget-object v1, LJA0;->h:Ljava/util/HashMap;

    invoke-virtual {v1, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Lkx;->a()LRc0;

    move-result-object p1

    sget-object v0, LJA0;->i:Ljava/util/HashMap;

    iget-object p1, p1, LRc0;->a:LSc0;

    invoke-virtual {v0, p1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public static b(Ljava/lang/Class;LRc0;)V
    .locals 2

    invoke-static {p0}, LJA0;->d(Ljava/lang/Class;)Lkx;

    move-result-object p0

    const-string v0, "topLevelFqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lkx;

    invoke-virtual {p1}, LRc0;->b()LRc0;

    move-result-object v1

    iget-object p1, p1, LRc0;->a:LSc0;

    invoke-virtual {p1}, LSc0;->f()Lo41;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Lkx;-><init>(LRc0;Lo41;)V

    invoke-static {p0, v0}, LJA0;->a(Lkx;Lkx;)V

    return-void
.end method

.method public static c(Ljava/lang/Class;LSc0;)V
    .locals 0

    invoke-virtual {p1}, LSc0;->g()LRc0;

    move-result-object p1

    invoke-static {p0, p1}, LJA0;->b(Ljava/lang/Class;LRc0;)V

    return-void
.end method

.method public static d(Ljava/lang/Class;)Lkx;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Ljava/lang/Class;->isArray()Z

    move-result v0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v0

    if-nez v0, :cond_1

    new-instance v0, LRc0;

    invoke-virtual {p0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p0

    const-string v1, "getCanonicalName(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, p0}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance p0, Lkx;

    invoke-virtual {v0}, LRc0;->b()LRc0;

    move-result-object v1

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v0}, LSc0;->f()Lo41;

    move-result-object v0

    invoke-direct {p0, v1, v0}, Lkx;-><init>(LRc0;Lo41;)V

    return-object p0

    :cond_1
    invoke-static {v0}, LJA0;->d(Ljava/lang/Class;)Lkx;

    move-result-object v0

    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object p0

    invoke-virtual {v0, p0}, Lkx;->d(Lo41;)Lkx;

    move-result-object p0

    return-object p0
.end method

.method public static e(LSc0;Ljava/lang/String;)Z
    .locals 2

    iget-object p0, p0, LSc0;->a:Ljava/lang/String;

    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    invoke-virtual {p0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    const-string p1, "substring(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 p1, 0x30

    invoke-static {p0, p1}, Lx12;->a1(Ljava/lang/String;C)Z

    move-result p1

    if-nez p1, :cond_1

    invoke-static {p0}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object p0

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    const/16 p1, 0x17

    if-lt p0, p1, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_1
    :goto_0
    return v0
.end method

.method public static f(LSc0;)Lkx;
    .locals 1

    const-string v0, "kotlinFqName"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LJA0;->a:Ljava/lang/String;

    invoke-static {p0, v0}, LJA0;->e(LSc0;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, LJA0;->c:Ljava/lang/String;

    invoke-static {p0, v0}, LJA0;->e(LSc0;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    :goto_0
    sget-object p0, LJA0;->e:Lkx;

    return-object p0

    :cond_1
    sget-object v0, LJA0;->b:Ljava/lang/String;

    invoke-static {p0, v0}, LJA0;->e(LSc0;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    sget-object v0, LJA0;->d:Ljava/lang/String;

    invoke-static {p0, v0}, LJA0;->e(LSc0;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    :goto_1
    sget-object p0, LJA0;->g:Lkx;

    return-object p0

    :cond_3
    sget-object v0, LJA0;->i:Ljava/util/HashMap;

    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lkx;

    return-object p0
.end method
