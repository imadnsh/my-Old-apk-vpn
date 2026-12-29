.class public abstract Lce2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# static fields
.field public static final C:[Landroid/animation/Animator;

.field public static final D:[I

.field public static final E:Lxh1;

.field public static final F:Ljava/lang/ThreadLocal;


# instance fields
.field public A:LWd2;

.field public B:J

.field public final a:Ljava/lang/String;

.field public b:J

.field public c:J

.field public d:Landroid/animation/TimeInterpolator;

.field public final e:Ljava/util/ArrayList;

.field public final f:Ljava/util/ArrayList;

.field public g:Ljava/util/ArrayList;

.field public h:LRQ1;

.field public i:LRQ1;

.field public j:Lle2;

.field public final k:[I

.field public l:Ljava/util/ArrayList;

.field public m:Ljava/util/ArrayList;

.field public n:[Lae2;

.field public final o:Ljava/util/ArrayList;

.field public p:[Landroid/animation/Animator;

.field public q:I

.field public r:Z

.field public s:Z

.field public t:Lce2;

.field public u:Ljava/util/ArrayList;

.field public v:Ljava/util/ArrayList;

.field public w:Ly80;

.field public x:Laz0;

.field public y:Lxh1;

.field public z:J


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/4 v0, 0x0

    new-array v0, v0, [Landroid/animation/Animator;

    sput-object v0, Lce2;->C:[Landroid/animation/Animator;

    const/4 v0, 0x3

    const/4 v1, 0x4

    const/4 v2, 0x2

    const/4 v3, 0x1

    filled-new-array {v2, v3, v0, v1}, [I

    move-result-object v0

    sput-object v0, Lce2;->D:[I

    new-instance v0, Lxh1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lce2;->E:Lxh1;

    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    sput-object v0, Lce2;->F:Ljava/lang/ThreadLocal;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lce2;->a:Ljava/lang/String;

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lce2;->b:J

    iput-wide v0, p0, Lce2;->c:J

    const/4 v0, 0x0

    iput-object v0, p0, Lce2;->d:Landroid/animation/TimeInterpolator;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lce2;->e:Ljava/util/ArrayList;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lce2;->f:Ljava/util/ArrayList;

    iput-object v0, p0, Lce2;->g:Ljava/util/ArrayList;

    new-instance v1, LRQ1;

    invoke-direct {v1}, LRQ1;-><init>()V

    iput-object v1, p0, Lce2;->h:LRQ1;

    new-instance v1, LRQ1;

    invoke-direct {v1}, LRQ1;-><init>()V

    iput-object v1, p0, Lce2;->i:LRQ1;

    iput-object v0, p0, Lce2;->j:Lle2;

    sget-object v1, Lce2;->D:[I

    iput-object v1, p0, Lce2;->k:[I

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lce2;->o:Ljava/util/ArrayList;

    sget-object v1, Lce2;->C:[Landroid/animation/Animator;

    iput-object v1, p0, Lce2;->p:[Landroid/animation/Animator;

    const/4 v1, 0x0

    iput v1, p0, Lce2;->q:I

    iput-boolean v1, p0, Lce2;->r:Z

    iput-boolean v1, p0, Lce2;->s:Z

    iput-object v0, p0, Lce2;->t:Lce2;

    iput-object v0, p0, Lce2;->u:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lce2;->v:Ljava/util/ArrayList;

    sget-object v0, Lce2;->E:Lxh1;

    iput-object v0, p0, Lce2;->y:Lxh1;

    return-void
.end method

.method public static c(LRQ1;Landroid/view/View;Lne2;)V
    .locals 4

    iget-object v0, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast v0, Lbi;

    iget-object v1, p0, LRQ1;->d:Ljava/lang/Object;

    check-cast v1, Lbi;

    iget-object v2, p0, LRQ1;->b:Ljava/lang/Object;

    check-cast v2, Landroid/util/SparseArray;

    iget-object p0, p0, LRQ1;->c:Ljava/lang/Object;

    check-cast p0, LST0;

    invoke-virtual {v0, p1, p2}, LcU1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p2

    const/4 v0, 0x0

    if-ltz p2, :cond_1

    invoke-virtual {v2, p2}, Landroid/util/SparseArray;->indexOfKey(I)I

    move-result v3

    if-ltz v3, :cond_0

    invoke-virtual {v2, p2, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v2, p2, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :cond_1
    :goto_0
    sget-object p2, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p1}, Lpn2;->f(Landroid/view/View;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_3

    invoke-virtual {v1, p2}, LcU1;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {v1, p2, v0}, LcU1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_2
    invoke-virtual {v1, p2, p1}, LcU1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    :goto_1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p2

    instance-of p2, p2, Landroid/widget/ListView;

    if-eqz p2, :cond_5

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p2

    check-cast p2, Landroid/widget/ListView;

    invoke-virtual {p2}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object v1

    invoke-interface {v1}, Landroid/widget/Adapter;->hasStableIds()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-virtual {p2, p1}, Landroid/widget/AdapterView;->getPositionForView(Landroid/view/View;)I

    move-result v1

    invoke-virtual {p2, v1}, Landroid/widget/AdapterView;->getItemIdAtPosition(I)J

    move-result-wide v1

    invoke-virtual {p0, v1, v2}, LST0;->c(J)I

    move-result p2

    if-ltz p2, :cond_4

    invoke-virtual {p0, v1, v2}, LST0;->b(J)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    if-eqz p1, :cond_5

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/view/View;->setHasTransientState(Z)V

    invoke-virtual {p0, v1, v2, v0}, LST0;->e(JLjava/lang/Object;)V

    return-void

    :cond_4
    const/4 p2, 0x1

    invoke-virtual {p1, p2}, Landroid/view/View;->setHasTransientState(Z)V

    invoke-virtual {p0, v1, v2, p1}, LST0;->e(JLjava/lang/Object;)V

    :cond_5
    return-void
.end method

.method public static q()Lbi;
    .locals 3

    sget-object v0, Lce2;->F:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lbi;

    if-nez v1, :cond_0

    new-instance v1, Lbi;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LcU1;-><init>(I)V

    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    :cond_0
    return-object v1
.end method

.method public static x(Lne2;Lne2;Ljava/lang/String;)Z
    .locals 0

    iget-object p0, p0, Lne2;->a:Ljava/util/HashMap;

    invoke-virtual {p0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    iget-object p1, p1, Lne2;->a:Ljava/util/HashMap;

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p0, :cond_0

    if-nez p1, :cond_0

    const/4 p0, 0x0

    return p0

    :cond_0
    const/4 p2, 0x1

    if-eqz p0, :cond_2

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    xor-int/2addr p0, p2

    return p0

    :cond_2
    :goto_0
    return p2
.end method


# virtual methods
.method public A()V
    .locals 10

    invoke-static {}, Lce2;->q()Lbi;

    move-result-object v0

    const-wide/16 v1, 0x0

    iput-wide v1, p0, Lce2;->z:J

    const/4 v3, 0x0

    :goto_0
    iget-object v4, p0, Lce2;->v:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    if-ge v3, v4, :cond_4

    iget-object v4, p0, Lce2;->v:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/animation/Animator;

    invoke-virtual {v0, v4}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LTd2;

    if-eqz v4, :cond_3

    if-eqz v5, :cond_3

    iget-object v5, v5, LTd2;->f:Landroid/animation/Animator;

    iget-wide v6, p0, Lce2;->c:J

    cmp-long v8, v6, v1

    if-ltz v8, :cond_0

    invoke-virtual {v5, v6, v7}, Landroid/animation/Animator;->setDuration(J)Landroid/animation/Animator;

    :cond_0
    iget-wide v6, p0, Lce2;->b:J

    cmp-long v8, v6, v1

    if-ltz v8, :cond_1

    invoke-virtual {v5}, Landroid/animation/Animator;->getStartDelay()J

    move-result-wide v8

    add-long/2addr v8, v6

    invoke-virtual {v5, v8, v9}, Landroid/animation/Animator;->setStartDelay(J)V

    :cond_1
    iget-object v6, p0, Lce2;->d:Landroid/animation/TimeInterpolator;

    if-eqz v6, :cond_2

    invoke-virtual {v5, v6}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    :cond_2
    iget-object v5, p0, Lce2;->o:Ljava/util/ArrayList;

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-wide v5, p0, Lce2;->z:J

    invoke-virtual {v4}, Landroid/animation/Animator;->getTotalDuration()J

    move-result-wide v7

    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v4

    iput-wide v4, p0, Lce2;->z:J

    :cond_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_4
    iget-object v0, p0, Lce2;->v:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    return-void
.end method

.method public B(Lae2;)Lce2;
    .locals 1

    iget-object v0, p0, Lce2;->u:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lce2;->t:Lce2;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Lce2;->B(Lae2;)Lce2;

    :cond_1
    iget-object p1, p0, Lce2;->u:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-nez p1, :cond_2

    const/4 p1, 0x0

    iput-object p1, p0, Lce2;->u:Ljava/util/ArrayList;

    :cond_2
    :goto_0
    return-object p0
.end method

.method public C(Landroid/view/View;)V
    .locals 1

    iget-object v0, p0, Lce2;->f:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public D(Landroid/view/View;)V
    .locals 4

    iget-boolean p1, p0, Lce2;->r:Z

    if-eqz p1, :cond_2

    iget-boolean p1, p0, Lce2;->s:Z

    const/4 v0, 0x0

    if-nez p1, :cond_1

    iget-object p1, p0, Lce2;->o:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    iget-object v2, p0, Lce2;->p:[Landroid/animation/Animator;

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Landroid/animation/Animator;

    sget-object v2, Lce2;->C:[Landroid/animation/Animator;

    iput-object v2, p0, Lce2;->p:[Landroid/animation/Animator;

    add-int/lit8 v1, v1, -0x1

    :goto_0
    if-ltz v1, :cond_0

    aget-object v2, p1, v1

    const/4 v3, 0x0

    aput-object v3, p1, v1

    invoke-virtual {v2}, Landroid/animation/Animator;->resume()V

    add-int/lit8 v1, v1, -0x1

    goto :goto_0

    :cond_0
    iput-object p1, p0, Lce2;->p:[Landroid/animation/Animator;

    sget-object p1, LqP1;->f:LqP1;

    invoke-virtual {p0, p0, p1, v0}, Lce2;->y(Lce2;LqP1;Z)V

    :cond_1
    iput-boolean v0, p0, Lce2;->r:Z

    :cond_2
    return-void
.end method

.method public E()V
    .locals 8

    invoke-virtual {p0}, Lce2;->M()V

    invoke-static {}, Lce2;->q()Lbi;

    move-result-object v0

    iget-object v1, p0, Lce2;->v:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/animation/Animator;

    invoke-virtual {v0, v2}, LcU1;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {p0}, Lce2;->M()V

    if-eqz v2, :cond_0

    new-instance v3, LSd2;

    invoke-direct {v3, p0, v0}, LSd2;-><init>(Lce2;Lbi;)V

    invoke-virtual {v2, v3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    iget-wide v3, p0, Lce2;->c:J

    const-wide/16 v5, 0x0

    cmp-long v7, v3, v5

    if-ltz v7, :cond_1

    invoke-virtual {v2, v3, v4}, Landroid/animation/Animator;->setDuration(J)Landroid/animation/Animator;

    :cond_1
    iget-wide v3, p0, Lce2;->b:J

    cmp-long v5, v3, v5

    if-ltz v5, :cond_2

    invoke-virtual {v2}, Landroid/animation/Animator;->getStartDelay()J

    move-result-wide v5

    add-long/2addr v5, v3

    invoke-virtual {v2, v5, v6}, Landroid/animation/Animator;->setStartDelay(J)V

    :cond_2
    iget-object v3, p0, Lce2;->d:Landroid/animation/TimeInterpolator;

    if-eqz v3, :cond_3

    invoke-virtual {v2, v3}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    :cond_3
    new-instance v3, Lv3;

    const/4 v4, 0x6

    invoke-direct {v3, p0, v4}, Lv3;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v2, v3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    invoke-virtual {v2}, Landroid/animation/Animator;->start()V

    goto :goto_0

    :cond_4
    iget-object v0, p0, Lce2;->v:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {p0}, Lce2;->m()V

    return-void
.end method

.method public F(JJ)V
    .locals 18

    move-object/from16 v0, p0

    move-wide/from16 v1, p1

    iget-wide v3, v0, Lce2;->z:J

    cmp-long v5, v1, p3

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-gez v5, :cond_0

    move v5, v7

    goto :goto_0

    :cond_0
    move v5, v6

    :goto_0
    const-wide/16 v8, 0x0

    cmp-long v10, p3, v8

    if-gez v10, :cond_1

    cmp-long v11, v1, v8

    if-gez v11, :cond_2

    :cond_1
    cmp-long v11, p3, v3

    if-lez v11, :cond_3

    cmp-long v11, v1, v3

    if-gtz v11, :cond_3

    :cond_2
    iput-boolean v6, v0, Lce2;->s:Z

    sget-object v11, LqP1;->b:LqP1;

    invoke-virtual {v0, v0, v11, v5}, Lce2;->y(Lce2;LqP1;Z)V

    :cond_3
    iget-object v11, v0, Lce2;->o:Ljava/util/ArrayList;

    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    move-result v12

    iget-object v13, v0, Lce2;->p:[Landroid/animation/Animator;

    invoke-virtual {v11, v13}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v11

    check-cast v11, [Landroid/animation/Animator;

    sget-object v13, Lce2;->C:[Landroid/animation/Animator;

    iput-object v13, v0, Lce2;->p:[Landroid/animation/Animator;

    :goto_1
    if-ge v6, v12, :cond_4

    aget-object v13, v11, v6

    const/4 v14, 0x0

    aput-object v14, v11, v6

    invoke-virtual {v13}, Landroid/animation/Animator;->getTotalDuration()J

    move-result-wide v14

    move-wide/from16 v16, v3

    invoke-static {v8, v9, v1, v2}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v3

    invoke-static {v3, v4, v14, v15}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v3

    check-cast v13, Landroid/animation/AnimatorSet;

    invoke-virtual {v13, v3, v4}, Landroid/animation/AnimatorSet;->setCurrentPlayTime(J)V

    add-int/lit8 v6, v6, 0x1

    move-wide/from16 v3, v16

    goto :goto_1

    :cond_4
    move-wide/from16 v16, v3

    iput-object v11, v0, Lce2;->p:[Landroid/animation/Animator;

    cmp-long v3, v1, v16

    if-lez v3, :cond_5

    cmp-long v4, p3, v16

    if-lez v4, :cond_6

    :cond_5
    cmp-long v1, v1, v8

    if-gez v1, :cond_8

    if-ltz v10, :cond_8

    :cond_6
    if-lez v3, :cond_7

    iput-boolean v7, v0, Lce2;->s:Z

    :cond_7
    sget-object v1, LqP1;->c:LqP1;

    invoke-virtual {v0, v0, v1, v5}, Lce2;->y(Lce2;LqP1;Z)V

    :cond_8
    return-void
.end method

.method public G(J)V
    .locals 0

    iput-wide p1, p0, Lce2;->c:J

    return-void
.end method

.method public H(Laz0;)V
    .locals 0

    iput-object p1, p0, Lce2;->x:Laz0;

    return-void
.end method

.method public I(Landroid/animation/TimeInterpolator;)V
    .locals 0

    iput-object p1, p0, Lce2;->d:Landroid/animation/TimeInterpolator;

    return-void
.end method

.method public J(Lxh1;)V
    .locals 0

    if-nez p1, :cond_0

    sget-object p1, Lce2;->E:Lxh1;

    iput-object p1, p0, Lce2;->y:Lxh1;

    return-void

    :cond_0
    iput-object p1, p0, Lce2;->y:Lxh1;

    return-void
.end method

.method public K(Ly80;)V
    .locals 0

    iput-object p1, p0, Lce2;->w:Ly80;

    return-void
.end method

.method public L(J)V
    .locals 0

    iput-wide p1, p0, Lce2;->b:J

    return-void
.end method

.method public final M()V
    .locals 2

    iget v0, p0, Lce2;->q:I

    if-nez v0, :cond_0

    sget-object v0, LqP1;->b:LqP1;

    const/4 v1, 0x0

    invoke-virtual {p0, p0, v0, v1}, Lce2;->y(Lce2;LqP1;Z)V

    iput-boolean v1, p0, Lce2;->s:Z

    :cond_0
    iget v0, p0, Lce2;->q:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lce2;->q:I

    return-void
.end method

.method public N(Ljava/lang/String;)Ljava/lang/String;
    .locals 7

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "@"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ": "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lce2;->c:J

    const-wide/16 v3, -0x1

    cmp-long p1, v1, v3

    const-string v1, ") "

    if-eqz p1, :cond_0

    const-string p1, "dur("

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v5, p0, Lce2;->c:J

    invoke-virtual {v0, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    iget-wide v5, p0, Lce2;->b:J

    cmp-long p1, v5, v3

    if-eqz p1, :cond_1

    const-string p1, "dly("

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, p0, Lce2;->b:J

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    iget-object p1, p0, Lce2;->d:Landroid/animation/TimeInterpolator;

    if-eqz p1, :cond_2

    const-string p1, "interp("

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, Lce2;->d:Landroid/animation/TimeInterpolator;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_2
    iget-object p1, p0, Lce2;->e:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    iget-object v2, p0, Lce2;->f:Ljava/util/ArrayList;

    if-gtz v1, :cond_3

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-lez v1, :cond_8

    :cond_3
    const-string v1, "tgts("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    const-string v3, ", "

    const/4 v4, 0x0

    if-lez v1, :cond_5

    move v1, v4

    :goto_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v5

    if-ge v1, v5, :cond_5

    if-lez v1, :cond_4

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_4
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_5
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-lez p1, :cond_7

    :goto_1
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-ge v4, p1, :cond_7

    if-lez v4, :cond_6

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_6
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_7
    const-string p1, ")"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_8
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public a(Lae2;)V
    .locals 1

    iget-object v0, p0, Lce2;->u:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lce2;->u:Ljava/util/ArrayList;

    :cond_0
    iget-object v0, p0, Lce2;->u:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public b(Landroid/view/View;)V
    .locals 1

    iget-object v0, p0, Lce2;->f:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public cancel()V
    .locals 4

    iget-object v0, p0, Lce2;->o:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    iget-object v2, p0, Lce2;->p:[Landroid/animation/Animator;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Landroid/animation/Animator;

    sget-object v2, Lce2;->C:[Landroid/animation/Animator;

    iput-object v2, p0, Lce2;->p:[Landroid/animation/Animator;

    add-int/lit8 v1, v1, -0x1

    :goto_0
    if-ltz v1, :cond_0

    aget-object v2, v0, v1

    const/4 v3, 0x0

    aput-object v3, v0, v1

    invoke-virtual {v2}, Landroid/animation/Animator;->cancel()V

    add-int/lit8 v1, v1, -0x1

    goto :goto_0

    :cond_0
    iput-object v0, p0, Lce2;->p:[Landroid/animation/Animator;

    sget-object v0, LqP1;->d:LqP1;

    const/4 v1, 0x0

    invoke-virtual {p0, p0, v0, v1}, Lce2;->y(Lce2;LqP1;Z)V

    return-void
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lce2;->j()Lce2;

    move-result-object v0

    return-object v0
.end method

.method public abstract d(Lne2;)V
.end method

.method public final e(Landroid/view/View;Z)V
    .locals 4

    if-nez p1, :cond_0

    goto :goto_4

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    iget-object v0, p0, Lce2;->g:Ljava/util/ArrayList;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_2

    iget-object v3, p0, Lce2;->g:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Class;

    invoke-virtual {v3, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_4

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v0, v0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_5

    new-instance v0, Lne2;

    invoke-direct {v0, p1}, Lne2;-><init>(Landroid/view/View;)V

    if-eqz p2, :cond_3

    invoke-virtual {p0, v0}, Lce2;->g(Lne2;)V

    goto :goto_1

    :cond_3
    invoke-virtual {p0, v0}, Lce2;->d(Lne2;)V

    :goto_1
    iget-object v2, v0, Lne2;->c:Ljava/util/ArrayList;

    invoke-virtual {v2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0, v0}, Lce2;->f(Lne2;)V

    if-eqz p2, :cond_4

    iget-object v2, p0, Lce2;->h:LRQ1;

    invoke-static {v2, p1, v0}, Lce2;->c(LRQ1;Landroid/view/View;Lne2;)V

    goto :goto_2

    :cond_4
    iget-object v2, p0, Lce2;->i:LRQ1;

    invoke-static {v2, p1, v0}, Lce2;->c(LRQ1;Landroid/view/View;Lne2;)V

    :cond_5
    :goto_2
    instance-of v0, p1, Landroid/view/ViewGroup;

    if-eqz v0, :cond_6

    check-cast p1, Landroid/view/ViewGroup;

    :goto_3
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    if-ge v1, v0, :cond_6

    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {p0, v0, p2}, Lce2;->e(Landroid/view/View;Z)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    :cond_6
    :goto_4
    return-void
.end method

.method public f(Lne2;)V
    .locals 6

    iget-object v0, p0, Lce2;->w:Ly80;

    if-eqz v0, :cond_2

    iget-object v0, p1, Lne2;->a:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, p0, Lce2;->w:Ly80;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Ly80;->e:[Ljava/lang/String;

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    const/4 v4, 0x2

    if-ge v3, v4, :cond_2

    aget-object v5, v1, v3

    invoke-virtual {v0, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1

    iget-object v1, p0, Lce2;->w:Ly80;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p1, Lne2;->b:Landroid/view/View;

    const-string v1, "android:visibility:visibility"

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    if-nez v1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    :cond_0
    const-string v3, "android:visibilityPropagation:visibility"

    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-array v1, v4, [I

    invoke-virtual {p1, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    aget v3, v1, v2

    invoke-virtual {p1}, Landroid/view/View;->getTranslationX()F

    move-result v5

    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    move-result v5

    add-int/2addr v5, v3

    aput v5, v1, v2

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v3

    div-int/2addr v3, v4

    add-int/2addr v3, v5

    aput v3, v1, v2

    const/4 v2, 0x1

    aget v3, v1, v2

    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    move-result v5

    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    move-result v5

    add-int/2addr v5, v3

    aput v5, v1, v2

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    div-int/2addr p1, v4

    add-int/2addr p1, v5

    aput p1, v1, v2

    const-string p1, "android:visibilityPropagation:center"

    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public abstract g(Lne2;)V
.end method

.method public final h(Landroid/view/ViewGroup;Z)V
    .locals 7

    invoke-virtual {p0, p2}, Lce2;->i(Z)V

    iget-object v0, p0, Lce2;->e:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    iget-object v2, p0, Lce2;->f:Ljava/util/ArrayList;

    if-gtz v1, :cond_1

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-lez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1, p2}, Lce2;->e(Landroid/view/View;Z)V

    return-void

    :cond_1
    :goto_0
    const/4 v1, 0x0

    move v3, v1

    :goto_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v4

    if-ge v3, v4, :cond_5

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    invoke-virtual {p1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    if-eqz v4, :cond_4

    new-instance v5, Lne2;

    invoke-direct {v5, v4}, Lne2;-><init>(Landroid/view/View;)V

    if-eqz p2, :cond_2

    invoke-virtual {p0, v5}, Lce2;->g(Lne2;)V

    goto :goto_2

    :cond_2
    invoke-virtual {p0, v5}, Lce2;->d(Lne2;)V

    :goto_2
    iget-object v6, v5, Lne2;->c:Ljava/util/ArrayList;

    invoke-virtual {v6, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0, v5}, Lce2;->f(Lne2;)V

    if-eqz p2, :cond_3

    iget-object v6, p0, Lce2;->h:LRQ1;

    invoke-static {v6, v4, v5}, Lce2;->c(LRQ1;Landroid/view/View;Lne2;)V

    goto :goto_3

    :cond_3
    iget-object v6, p0, Lce2;->i:LRQ1;

    invoke-static {v6, v4, v5}, Lce2;->c(LRQ1;Landroid/view/View;Lne2;)V

    :cond_4
    :goto_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_5
    :goto_4
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-ge v1, p1, :cond_8

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    new-instance v0, Lne2;

    invoke-direct {v0, p1}, Lne2;-><init>(Landroid/view/View;)V

    if-eqz p2, :cond_6

    invoke-virtual {p0, v0}, Lce2;->g(Lne2;)V

    goto :goto_5

    :cond_6
    invoke-virtual {p0, v0}, Lce2;->d(Lne2;)V

    :goto_5
    iget-object v3, v0, Lne2;->c:Ljava/util/ArrayList;

    invoke-virtual {v3, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0, v0}, Lce2;->f(Lne2;)V

    if-eqz p2, :cond_7

    iget-object v3, p0, Lce2;->h:LRQ1;

    invoke-static {v3, p1, v0}, Lce2;->c(LRQ1;Landroid/view/View;Lne2;)V

    goto :goto_6

    :cond_7
    iget-object v3, p0, Lce2;->i:LRQ1;

    invoke-static {v3, p1, v0}, Lce2;->c(LRQ1;Landroid/view/View;Lne2;)V

    :goto_6
    add-int/lit8 v1, v1, 0x1

    goto :goto_4

    :cond_8
    return-void
.end method

.method public final i(Z)V
    .locals 0

    if-eqz p1, :cond_0

    iget-object p1, p0, Lce2;->h:LRQ1;

    iget-object p1, p1, LRQ1;->a:Ljava/lang/Object;

    check-cast p1, Lbi;

    invoke-virtual {p1}, LcU1;->clear()V

    iget-object p1, p0, Lce2;->h:LRQ1;

    iget-object p1, p1, LRQ1;->b:Ljava/lang/Object;

    check-cast p1, Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    iget-object p1, p0, Lce2;->h:LRQ1;

    iget-object p1, p1, LRQ1;->c:Ljava/lang/Object;

    check-cast p1, LST0;

    invoke-virtual {p1}, LST0;->a()V

    return-void

    :cond_0
    iget-object p1, p0, Lce2;->i:LRQ1;

    iget-object p1, p1, LRQ1;->a:Ljava/lang/Object;

    check-cast p1, Lbi;

    invoke-virtual {p1}, LcU1;->clear()V

    iget-object p1, p0, Lce2;->i:LRQ1;

    iget-object p1, p1, LRQ1;->b:Ljava/lang/Object;

    check-cast p1, Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    iget-object p1, p0, Lce2;->i:LRQ1;

    iget-object p1, p1, LRQ1;->c:Ljava/lang/Object;

    check-cast p1, LST0;

    invoke-virtual {p1}, LST0;->a()V

    return-void
.end method

.method public j()Lce2;
    .locals 2

    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lce2;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, v0, Lce2;->v:Ljava/util/ArrayList;

    new-instance v1, LRQ1;

    invoke-direct {v1}, LRQ1;-><init>()V

    iput-object v1, v0, Lce2;->h:LRQ1;

    new-instance v1, LRQ1;

    invoke-direct {v1}, LRQ1;-><init>()V

    iput-object v1, v0, Lce2;->i:LRQ1;

    const/4 v1, 0x0

    iput-object v1, v0, Lce2;->l:Ljava/util/ArrayList;

    iput-object v1, v0, Lce2;->m:Ljava/util/ArrayList;

    iput-object v1, v0, Lce2;->A:LWd2;

    iput-object p0, v0, Lce2;->t:Lce2;

    iput-object v1, v0, Lce2;->u:Ljava/util/ArrayList;
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/RuntimeException;

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method

.method public k(Landroid/view/ViewGroup;Lne2;Lne2;)Landroid/animation/Animator;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public l(Landroid/view/ViewGroup;LRQ1;LRQ1;Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 30

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-static {}, Lce2;->q()Lbi;

    move-result-object v2

    new-instance v3, Landroid/util/SparseIntArray;

    invoke-direct {v3}, Landroid/util/SparseIntArray;-><init>()V

    invoke-virtual/range {p4 .. p4}, Ljava/util/ArrayList;->size()I

    move-result v4

    invoke-virtual {v0}, Lce2;->p()Lce2;

    move-result-object v5

    iget-object v5, v5, Lce2;->A:LWd2;

    if-eqz v5, :cond_0

    const/4 v5, 0x1

    goto :goto_0

    :cond_0
    const/4 v5, 0x0

    :goto_0
    const-wide v8, 0x7fffffffffffffffL

    const/4 v10, 0x0

    :goto_1
    if-ge v10, v4, :cond_23

    move-object/from16 v11, p4

    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lne2;

    move-object/from16 v13, p5

    invoke-virtual {v13, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lne2;

    const/16 p2, 0x0

    if-eqz v12, :cond_1

    iget-object v6, v12, Lne2;->c:Ljava/util/ArrayList;

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1

    const/4 v12, 0x0

    :cond_1
    if-eqz v14, :cond_2

    iget-object v6, v14, Lne2;->c:Ljava/util/ArrayList;

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_2

    const/4 v14, 0x0

    :cond_2
    if-nez v12, :cond_4

    if-nez v14, :cond_4

    :cond_3
    move/from16 v18, v4

    move/from16 v19, v5

    move/from16 v21, v10

    goto/16 :goto_16

    :cond_4
    if-eqz v12, :cond_5

    if-eqz v14, :cond_5

    invoke-virtual {v0, v12, v14}, Lce2;->v(Lne2;Lne2;)Z

    move-result v6

    if-eqz v6, :cond_3

    :cond_5
    invoke-virtual {v0, v1, v12, v14}, Lce2;->k(Landroid/view/ViewGroup;Lne2;Lne2;)Landroid/animation/Animator;

    move-result-object v6

    if-eqz v6, :cond_3

    iget-object v15, v0, Lce2;->a:Ljava/lang/String;

    if-eqz v14, :cond_a

    const/16 v17, 0x1

    iget-object v7, v14, Lne2;->b:Landroid/view/View;

    move/from16 v18, v4

    invoke-virtual {v0}, Lce2;->r()[Ljava/lang/String;

    move-result-object v4

    move/from16 v19, v5

    if-eqz v4, :cond_9

    array-length v5, v4

    if-lez v5, :cond_9

    new-instance v5, Lne2;

    invoke-direct {v5, v7}, Lne2;-><init>(Landroid/view/View;)V

    move-object/from16 v20, v6

    move/from16 v21, v10

    move-object/from16 v6, p3

    iget-object v10, v6, LRQ1;->a:Ljava/lang/Object;

    check-cast v10, Lbi;

    invoke-virtual {v10, v7}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lne2;

    if-eqz v10, :cond_6

    move/from16 v6, p2

    :goto_2
    array-length v11, v4

    if-ge v6, v11, :cond_6

    aget-object v11, v4, v6

    move-object/from16 v22, v4

    iget-object v4, v10, Lne2;->a:Ljava/util/HashMap;

    invoke-virtual {v4, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move/from16 v23, v6

    iget-object v6, v5, Lne2;->a:Ljava/util/HashMap;

    invoke-virtual {v6, v11, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v6, v23, 0x1

    move-object/from16 v4, v22

    goto :goto_2

    :cond_6
    iget v4, v2, LcU1;->c:I

    move/from16 v6, p2

    :goto_3
    if-ge v6, v4, :cond_8

    invoke-virtual {v2, v6}, LcU1;->f(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Landroid/animation/Animator;

    invoke-virtual {v2, v10}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LTd2;

    iget-object v11, v10, LTd2;->c:Lne2;

    if-eqz v11, :cond_7

    iget-object v11, v10, LTd2;->a:Landroid/view/View;

    if-ne v11, v7, :cond_7

    iget-object v11, v10, LTd2;->b:Ljava/lang/String;

    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_7

    iget-object v10, v10, LTd2;->c:Lne2;

    invoke-virtual {v10, v5}, Lne2;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_7

    const/4 v6, 0x0

    goto :goto_5

    :cond_7
    add-int/lit8 v6, v6, 0x1

    goto :goto_3

    :cond_8
    move-object/from16 v6, v20

    goto :goto_5

    :cond_9
    move-object/from16 v20, v6

    move/from16 v21, v10

    move-object/from16 v6, v20

    goto :goto_4

    :cond_a
    move/from16 v18, v4

    move/from16 v19, v5

    move-object/from16 v20, v6

    move/from16 v21, v10

    const/16 v17, 0x1

    iget-object v7, v12, Lne2;->b:Landroid/view/View;

    :goto_4
    const/4 v5, 0x0

    :goto_5
    if-eqz v6, :cond_22

    iget-object v4, v0, Lce2;->w:Ly80;

    if-eqz v4, :cond_20

    if-nez v12, :cond_b

    if-nez v14, :cond_b

    const-wide/16 v10, 0x0

    goto/16 :goto_15

    :cond_b
    const-wide/16 v22, 0x0

    iget-object v10, v0, Lce2;->x:Laz0;

    if-nez v10, :cond_c

    const/4 v10, 0x0

    goto :goto_6

    :cond_c
    invoke-virtual {v10}, Laz0;->A()Landroid/graphics/Rect;

    move-result-object v10

    :goto_6
    if-eqz v14, :cond_10

    const/16 v16, 0x8

    if-nez v12, :cond_d

    move-object/from16 v24, v10

    goto :goto_7

    :cond_d
    iget-object v11, v12, Lne2;->a:Ljava/util/HashMap;

    move-object/from16 v24, v10

    const-string v10, "android:visibilityPropagation:visibility"

    invoke-virtual {v11, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Integer;

    if-nez v10, :cond_e

    goto :goto_7

    :cond_e
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v16

    :goto_7
    if-nez v16, :cond_f

    goto :goto_8

    :cond_f
    move-object v12, v14

    move/from16 v10, v17

    goto :goto_9

    :cond_10
    move-object/from16 v24, v10

    :goto_8
    const/4 v10, -0x1

    :goto_9
    const-string v11, "android:visibilityPropagation:center"

    if-nez v12, :cond_11

    goto :goto_a

    :cond_11
    iget-object v14, v12, Lne2;->a:Ljava/util/HashMap;

    invoke-virtual {v14, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, [I

    if-nez v14, :cond_12

    :goto_a
    const/4 v14, -0x1

    goto :goto_b

    :cond_12
    aget v14, v14, p2

    :goto_b
    if-nez v12, :cond_13

    goto :goto_c

    :cond_13
    iget-object v12, v12, Lne2;->a:Ljava/util/HashMap;

    invoke-virtual {v12, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, [I

    if-nez v11, :cond_14

    :goto_c
    const/4 v11, -0x1

    goto :goto_d

    :cond_14
    aget v11, v11, v17

    :goto_d
    const/4 v12, 0x2

    move/from16 v16, v11

    new-array v11, v12, [I

    invoke-virtual {v1, v11}, Landroid/view/View;->getLocationOnScreen([I)V

    aget v20, v11, p2

    invoke-virtual {v1}, Landroid/view/View;->getTranslationX()F

    move-result v25

    invoke-static/range {v25 .. v25}, Ljava/lang/Math;->round(F)I

    move-result v25

    add-int v25, v25, v20

    aget v11, v11, v17

    invoke-virtual {v1}, Landroid/view/View;->getTranslationY()F

    move-result v20

    invoke-static/range {v20 .. v20}, Ljava/lang/Math;->round(F)I

    move-result v20

    add-int v20, v20, v11

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v11

    add-int v11, v11, v25

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v26

    add-int v26, v26, v20

    if-eqz v24, :cond_15

    invoke-virtual/range {v24 .. v24}, Landroid/graphics/Rect;->centerX()I

    move-result v12

    invoke-virtual/range {v24 .. v24}, Landroid/graphics/Rect;->centerY()I

    move-result v24

    goto :goto_e

    :cond_15
    add-int v24, v25, v11

    div-int/lit8 v24, v24, 0x2

    add-int v27, v20, v26

    div-int/lit8 v12, v27, 0x2

    move/from16 v29, v24

    move/from16 v24, v12

    move/from16 v12, v29

    :goto_e
    iget v1, v4, Ly80;->b:I

    move/from16 v27, v11

    const v11, 0x800003

    move/from16 v28, v12

    if-ne v1, v11, :cond_19

    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getLayoutDirection()I

    move-result v1

    move/from16 v11, v17

    if-ne v1, v11, :cond_17

    :cond_16
    const/4 v1, 0x5

    goto :goto_10

    :cond_17
    :goto_f
    const/4 v1, 0x3

    :cond_18
    :goto_10
    const/4 v12, 0x3

    goto :goto_11

    :cond_19
    move/from16 v11, v17

    const v12, 0x800005

    if-ne v1, v12, :cond_18

    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getLayoutDirection()I

    move-result v1

    if-ne v1, v11, :cond_16

    goto :goto_f

    :goto_11
    if-eq v1, v12, :cond_1d

    const/4 v12, 0x5

    if-eq v1, v12, :cond_1c

    const/16 v12, 0x30

    if-eq v1, v12, :cond_1b

    const/16 v12, 0x50

    if-eq v1, v12, :cond_1a

    move/from16 v12, p2

    goto :goto_13

    :cond_1a
    sub-int v1, v16, v20

    sub-int v12, v28, v14

    invoke-static {v12}, Ljava/lang/Math;->abs(I)I

    move-result v12

    :goto_12
    add-int/2addr v12, v1

    goto :goto_13

    :cond_1b
    sub-int v26, v26, v16

    sub-int v12, v28, v14

    invoke-static {v12}, Ljava/lang/Math;->abs(I)I

    move-result v1

    add-int v12, v1, v26

    goto :goto_13

    :cond_1c
    sub-int v14, v14, v25

    sub-int v24, v24, v16

    invoke-static/range {v24 .. v24}, Ljava/lang/Math;->abs(I)I

    move-result v1

    add-int v12, v1, v14

    goto :goto_13

    :cond_1d
    sub-int v1, v27, v14

    sub-int v24, v24, v16

    invoke-static/range {v24 .. v24}, Ljava/lang/Math;->abs(I)I

    move-result v12

    goto :goto_12

    :goto_13
    int-to-float v1, v12

    iget v4, v4, Ly80;->b:I

    const/4 v12, 0x3

    if-eq v4, v12, :cond_1e

    const/4 v12, 0x5

    if-eq v4, v12, :cond_1e

    const v12, 0x800003

    if-eq v4, v12, :cond_1e

    const v12, 0x800005

    if-eq v4, v12, :cond_1e

    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getHeight()I

    move-result v4

    goto :goto_14

    :cond_1e
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getWidth()I

    move-result v4

    :goto_14
    int-to-float v4, v4

    div-float/2addr v1, v4

    iget-wide v11, v0, Lce2;->c:J

    cmp-long v4, v11, v22

    if-gez v4, :cond_1f

    const-wide/16 v11, 0x12c

    :cond_1f
    move-wide/from16 v22, v11

    int-to-long v10, v10

    mul-long v10, v10, v22

    long-to-float v4, v10

    const/high16 v10, 0x40400000    # 3.0f

    div-float/2addr v4, v10

    mul-float/2addr v4, v1

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v1

    int-to-long v10, v1

    :goto_15
    iget-object v1, v0, Lce2;->v:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    long-to-int v4, v10

    invoke-virtual {v3, v1, v4}, Landroid/util/SparseIntArray;->put(II)V

    invoke-static {v10, v11, v8, v9}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v8

    :cond_20
    new-instance v1, LTd2;

    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getWindowId()Landroid/view/WindowId;

    move-result-object v4

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v7, v1, LTd2;->a:Landroid/view/View;

    iput-object v15, v1, LTd2;->b:Ljava/lang/String;

    iput-object v5, v1, LTd2;->c:Lne2;

    iput-object v4, v1, LTd2;->d:Landroid/view/WindowId;

    iput-object v0, v1, LTd2;->e:Lce2;

    iput-object v6, v1, LTd2;->f:Landroid/animation/Animator;

    if-eqz v19, :cond_21

    new-instance v4, Landroid/animation/AnimatorSet;

    invoke-direct {v4}, Landroid/animation/AnimatorSet;-><init>()V

    invoke-virtual {v4, v6}, Landroid/animation/AnimatorSet;->play(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    move-object v6, v4

    :cond_21
    invoke-virtual {v2, v6, v1}, LcU1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v0, Lce2;->v:Ljava/util/ArrayList;

    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_22
    :goto_16
    add-int/lit8 v10, v21, 0x1

    move-object/from16 v1, p1

    move/from16 v4, v18

    move/from16 v5, v19

    goto/16 :goto_1

    :cond_23
    const/16 p2, 0x0

    invoke-virtual {v3}, Landroid/util/SparseIntArray;->size()I

    move-result v1

    if-eqz v1, :cond_24

    move/from16 v6, p2

    :goto_17
    invoke-virtual {v3}, Landroid/util/SparseIntArray;->size()I

    move-result v1

    if-ge v6, v1, :cond_24

    invoke-virtual {v3, v6}, Landroid/util/SparseIntArray;->keyAt(I)I

    move-result v1

    iget-object v4, v0, Lce2;->v:Ljava/util/ArrayList;

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/animation/Animator;

    invoke-virtual {v2, v1}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LTd2;

    invoke-virtual {v3, v6}, Landroid/util/SparseIntArray;->valueAt(I)I

    move-result v4

    int-to-long v4, v4

    sub-long/2addr v4, v8

    iget-object v7, v1, LTd2;->f:Landroid/animation/Animator;

    invoke-virtual {v7}, Landroid/animation/Animator;->getStartDelay()J

    move-result-wide v10

    add-long/2addr v10, v4

    iget-object v1, v1, LTd2;->f:Landroid/animation/Animator;

    invoke-virtual {v1, v10, v11}, Landroid/animation/Animator;->setStartDelay(J)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_17

    :cond_24
    return-void
.end method

.method public final m()V
    .locals 4

    iget v0, p0, Lce2;->q:I

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    iput v0, p0, Lce2;->q:I

    if-nez v0, :cond_4

    sget-object v0, LqP1;->c:LqP1;

    const/4 v2, 0x0

    invoke-virtual {p0, p0, v0, v2}, Lce2;->y(Lce2;LqP1;Z)V

    move v0, v2

    :goto_0
    iget-object v3, p0, Lce2;->h:LRQ1;

    iget-object v3, v3, LRQ1;->c:Ljava/lang/Object;

    check-cast v3, LST0;

    invoke-virtual {v3}, LST0;->g()I

    move-result v3

    if-ge v0, v3, :cond_1

    iget-object v3, p0, Lce2;->h:LRQ1;

    iget-object v3, v3, LRQ1;->c:Ljava/lang/Object;

    check-cast v3, LST0;

    invoke-virtual {v3, v0}, LST0;->h(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    if-eqz v3, :cond_0

    invoke-virtual {v3, v2}, Landroid/view/View;->setHasTransientState(Z)V

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    move v0, v2

    :goto_1
    iget-object v3, p0, Lce2;->i:LRQ1;

    iget-object v3, v3, LRQ1;->c:Ljava/lang/Object;

    check-cast v3, LST0;

    invoke-virtual {v3}, LST0;->g()I

    move-result v3

    if-ge v0, v3, :cond_3

    iget-object v3, p0, Lce2;->i:LRQ1;

    iget-object v3, v3, LRQ1;->c:Ljava/lang/Object;

    check-cast v3, LST0;

    invoke-virtual {v3, v0}, LST0;->h(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    if-eqz v3, :cond_2

    invoke-virtual {v3, v2}, Landroid/view/View;->setHasTransientState(Z)V

    :cond_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_3
    iput-boolean v1, p0, Lce2;->s:Z

    :cond_4
    return-void
.end method

.method public n()V
    .locals 3

    iget-object v0, p0, Lce2;->g:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    :cond_0
    const-class v1, Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    iput-object v0, p0, Lce2;->g:Ljava/util/ArrayList;

    return-void
.end method

.method public final o(Landroid/view/View;Z)Lne2;
    .locals 4

    iget-object v0, p0, Lce2;->j:Lle2;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1, p2}, Lce2;->o(Landroid/view/View;Z)Lne2;

    move-result-object p1

    return-object p1

    :cond_0
    if-eqz p2, :cond_1

    iget-object v0, p0, Lce2;->l:Ljava/util/ArrayList;

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lce2;->m:Ljava/util/ArrayList;

    :goto_0
    if-nez v0, :cond_2

    goto :goto_4

    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_1
    if-ge v2, v1, :cond_5

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lne2;

    if-nez v3, :cond_3

    goto :goto_4

    :cond_3
    iget-object v3, v3, Lne2;->b:Landroid/view/View;

    if-ne v3, p1, :cond_4

    goto :goto_2

    :cond_4
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_5
    const/4 v2, -0x1

    :goto_2
    if-ltz v2, :cond_7

    if-eqz p2, :cond_6

    iget-object p1, p0, Lce2;->m:Ljava/util/ArrayList;

    goto :goto_3

    :cond_6
    iget-object p1, p0, Lce2;->l:Ljava/util/ArrayList;

    :goto_3
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lne2;

    return-object p1

    :cond_7
    :goto_4
    const/4 p1, 0x0

    return-object p1
.end method

.method public final p()Lce2;
    .locals 1

    iget-object v0, p0, Lce2;->j:Lle2;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lce2;->p()Lce2;

    move-result-object v0

    return-object v0

    :cond_0
    return-object p0
.end method

.method public r()[Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final s(Landroid/view/View;Z)Lne2;
    .locals 1

    iget-object v0, p0, Lce2;->j:Lle2;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1, p2}, Lce2;->s(Landroid/view/View;Z)Lne2;

    move-result-object p1

    return-object p1

    :cond_0
    if-eqz p2, :cond_1

    iget-object p2, p0, Lce2;->h:LRQ1;

    goto :goto_0

    :cond_1
    iget-object p2, p0, Lce2;->i:LRQ1;

    :goto_0
    iget-object p2, p2, LRQ1;->a:Ljava/lang/Object;

    check-cast p2, Lbi;

    invoke-virtual {p2, p1}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lne2;

    return-object p1
.end method

.method public t()Z
    .locals 1

    iget-object v0, p0, Lce2;->o:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, ""

    invoke-virtual {p0, v0}, Lce2;->N(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public u()Z
    .locals 1

    instance-of v0, p0, Lmv;

    return v0
.end method

.method public v(Lne2;Lne2;)Z
    .locals 5

    const/4 v0, 0x0

    if-eqz p1, :cond_3

    if-eqz p2, :cond_3

    invoke-virtual {p0}, Lce2;->r()[Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    array-length v2, v1

    move v3, v0

    :goto_0
    if-ge v3, v2, :cond_3

    aget-object v4, v1, v3

    invoke-static {p1, p2, v4}, Lce2;->x(Lne2;Lne2;Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    iget-object v1, p1, Lne2;->a:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {p1, p2, v2}, Lce2;->x(Lne2;Lne2;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_2

    :goto_1
    const/4 p1, 0x1

    return p1

    :cond_3
    return v0
.end method

.method public final w(Landroid/view/View;)Z
    .locals 6

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v0

    iget-object v1, p0, Lce2;->g:Ljava/util/ArrayList;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_1

    iget-object v4, p0, Lce2;->g:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Class;

    invoke-virtual {v4, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    return v2

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lce2;->e:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v3

    iget-object v4, p0, Lce2;->f:Ljava/util/ArrayList;

    const/4 v5, 0x1

    if-nez v3, :cond_2

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-nez v3, :cond_2

    return v5

    :cond_2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    invoke-virtual {v4, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_1

    :cond_3
    return v2

    :cond_4
    :goto_1
    return v5
.end method

.method public final y(Lce2;LqP1;Z)V
    .locals 5

    iget-object v0, p0, Lce2;->t:Lce2;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1, p2, p3}, Lce2;->y(Lce2;LqP1;Z)V

    :cond_0
    iget-object p3, p0, Lce2;->u:Ljava/util/ArrayList;

    if-eqz p3, :cond_3

    invoke-virtual {p3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p3

    if-nez p3, :cond_3

    iget-object p3, p0, Lce2;->u:Ljava/util/ArrayList;

    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    move-result p3

    iget-object v0, p0, Lce2;->n:[Lae2;

    if-nez v0, :cond_1

    new-array v0, p3, [Lae2;

    :cond_1
    const/4 v1, 0x0

    iput-object v1, p0, Lce2;->n:[Lae2;

    iget-object v2, p0, Lce2;->u:Ljava/util/ArrayList;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lae2;

    const/4 v2, 0x0

    :goto_0
    if-ge v2, p3, :cond_2

    aget-object v3, v0, v2

    iget v4, p2, LqP1;->a:I

    packed-switch v4, :pswitch_data_0

    invoke-interface {v3}, Lae2;->c()V

    goto :goto_1

    :pswitch_0
    invoke-interface {v3}, Lae2;->a()V

    goto :goto_1

    :pswitch_1
    invoke-interface {v3, p1}, Lae2;->d(Lce2;)V

    goto :goto_1

    :pswitch_2
    invoke-interface {v3, p1}, Lae2;->g(Lce2;)V

    goto :goto_1

    :pswitch_3
    invoke-interface {v3, p1}, Lae2;->b(Lce2;)V

    :goto_1
    aput-object v1, v0, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    iput-object v0, p0, Lce2;->n:[Lae2;

    :cond_3
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public z(Landroid/view/View;)V
    .locals 4

    iget-boolean p1, p0, Lce2;->s:Z

    if-nez p1, :cond_1

    iget-object p1, p0, Lce2;->o:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    iget-object v1, p0, Lce2;->p:[Landroid/animation/Animator;

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Landroid/animation/Animator;

    sget-object v1, Lce2;->C:[Landroid/animation/Animator;

    iput-object v1, p0, Lce2;->p:[Landroid/animation/Animator;

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    :goto_0
    if-ltz v0, :cond_0

    aget-object v2, p1, v0

    const/4 v3, 0x0

    aput-object v3, p1, v0

    invoke-virtual {v2}, Landroid/animation/Animator;->pause()V

    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_0
    iput-object p1, p0, Lce2;->p:[Landroid/animation/Animator;

    sget-object p1, LqP1;->e:LqP1;

    const/4 v0, 0x0

    invoke-virtual {p0, p0, p1, v0}, Lce2;->y(Lce2;LqP1;Z)V

    iput-boolean v1, p0, Lce2;->r:Z

    :cond_1
    return-void
.end method
