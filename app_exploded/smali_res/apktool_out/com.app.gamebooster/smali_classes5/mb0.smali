.class public final Lmb0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# static fields
.field public static final b:Lmb0;

.field public static final c:Lmb0;

.field public static final d:Lmb0;

.field public static final e:Lmb0;

.field public static final f:Lmb0;

.field public static final g:Lmb0;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, Lmb0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lmb0;-><init>(I)V

    sput-object v0, Lmb0;->b:Lmb0;

    new-instance v0, Lmb0;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lmb0;-><init>(I)V

    sput-object v0, Lmb0;->c:Lmb0;

    new-instance v0, Lmb0;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lmb0;-><init>(I)V

    sput-object v0, Lmb0;->d:Lmb0;

    new-instance v0, Lmb0;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lmb0;-><init>(I)V

    sput-object v0, Lmb0;->e:Lmb0;

    new-instance v0, Lmb0;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Lmb0;-><init>(I)V

    sput-object v0, Lmb0;->f:Lmb0;

    new-instance v0, Lmb0;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, Lmb0;-><init>(I)V

    sput-object v0, Lmb0;->g:Lmb0;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lmb0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(LlM;)I
    .locals 1

    if-eqz p0, :cond_8

    sget v0, LGR;->a:I

    sget-object v0, Lmx;->d:Lmx;

    invoke-static {p0, v0}, LGR;->m(LlM;Lmx;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 p0, 0x8

    return p0

    :cond_0
    instance-of v0, p0, LzE;

    if-eqz v0, :cond_1

    const/4 p0, 0x7

    return p0

    :cond_1
    instance-of v0, p0, Lzt1;

    if-eqz v0, :cond_3

    check-cast p0, Lzt1;

    invoke-interface {p0}, Lkt;->I()LhK0;

    move-result-object p0

    if-nez p0, :cond_2

    const/4 p0, 0x6

    return p0

    :cond_2
    const/4 p0, 0x5

    return p0

    :cond_3
    instance-of v0, p0, LWe0;

    if-eqz v0, :cond_5

    check-cast p0, LWe0;

    invoke-interface {p0}, Lkt;->I()LhK0;

    move-result-object p0

    if-nez p0, :cond_4

    const/4 p0, 0x4

    return p0

    :cond_4
    const/4 p0, 0x3

    return p0

    :cond_5
    instance-of v0, p0, Ldx;

    if-eqz v0, :cond_6

    const/4 p0, 0x2

    return p0

    :cond_6
    instance-of p0, p0, Lag2;

    if-eqz p0, :cond_7

    const/4 p0, 0x1

    return p0

    :cond_7
    const/4 p0, 0x0

    return p0

    :cond_8
    const/16 p0, 0x24

    invoke-static {p0}, LGR;->a(I)V

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 8

    iget v0, p0, Lmb0;->a:I

    const/4 v1, 0x1

    const/4 v2, -0x1

    const/4 v3, 0x0

    packed-switch v0, :pswitch_data_0

    check-cast p1, Landroid/view/View;

    check-cast p2, Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result p1

    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    move-result p2

    sub-int/2addr p1, p2

    return p1

    :pswitch_0
    check-cast p2, LTj1;

    sget-object v0, LB11;->a:Ljava/lang/Object;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    sget-object v0, LIF1;->a:LJF1;

    invoke-virtual {v0, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-interface {p2}, LXD0;->h()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, LB11;->a(Ljava/lang/String;)I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    check-cast p1, LTj1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {v0, p1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p1

    invoke-interface {p1}, LXD0;->h()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LB11;->a(Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p2, p1}, LHP;->q(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    move-result p1

    return p1

    :pswitch_1
    check-cast p1, Lkotlin/Pair;

    iget-object p1, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Integer;

    check-cast p2, Lkotlin/Pair;

    iget-object p2, p2, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast p2, Ljava/lang/Integer;

    invoke-static {p1, p2}, LHP;->q(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    move-result p1

    return p1

    :pswitch_2
    check-cast p1, Lkotlin/Pair;

    iget-object p1, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Integer;

    check-cast p2, Lkotlin/Pair;

    iget-object p2, p2, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast p2, Ljava/lang/Integer;

    invoke-static {p1, p2}, LHP;->q(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    move-result p1

    return p1

    :pswitch_3
    check-cast p1, LCX1;

    check-cast p2, LCX1;

    iget p1, p1, LCX1;->b:I

    iget p2, p2, LCX1;->b:I

    sub-int/2addr p1, p2

    return p1

    :pswitch_4
    check-cast p1, Ljava/lang/Comparable;

    check-cast p2, Ljava/lang/Comparable;

    invoke-interface {p1, p2}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    move-result p1

    return p1

    :pswitch_5
    check-cast p1, LJR;

    check-cast p2, LJR;

    sget-object v0, LrE0;->a:LcG1;

    invoke-static {p1, p2}, LKR;->b(LJR;LJR;)Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v3

    :cond_0
    return v3

    :pswitch_6
    check-cast p1, LVE0;

    check-cast p1, LYE0;

    invoke-virtual {p1}, LYE0;->getName()Ljava/lang/String;

    move-result-object p1

    check-cast p2, LVE0;

    check-cast p2, LYE0;

    invoke-virtual {p2}, LYE0;->getName()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, LHP;->q(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    move-result p1

    return p1

    :pswitch_7
    check-cast p1, Ljava/lang/reflect/Method;

    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p1

    check-cast p2, Ljava/lang/reflect/Method;

    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, LHP;->q(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    move-result p1

    return p1

    :pswitch_8
    check-cast p1, Lwf0;

    check-cast p2, Lwf0;

    iget-object v0, p1, Lwf0;->d:Landroidx/recyclerview/widget/RecyclerView;

    if-nez v0, :cond_1

    move v4, v1

    goto :goto_0

    :cond_1
    move v4, v3

    :goto_0
    iget-object v5, p2, Lwf0;->d:Landroidx/recyclerview/widget/RecyclerView;

    if-nez v5, :cond_2

    move v5, v1

    goto :goto_1

    :cond_2
    move v5, v3

    :goto_1
    if-eq v4, v5, :cond_3

    if-nez v0, :cond_4

    goto :goto_2

    :cond_3
    iget-boolean v0, p1, Lwf0;->a:Z

    iget-boolean v4, p2, Lwf0;->a:Z

    if-eq v0, v4, :cond_5

    if-eqz v0, :cond_8

    :cond_4
    move v1, v2

    goto :goto_2

    :cond_5
    iget v0, p2, Lwf0;->b:I

    iget v1, p1, Lwf0;->b:I

    sub-int v1, v0, v1

    if-eqz v1, :cond_6

    goto :goto_2

    :cond_6
    iget p1, p1, Lwf0;->c:I

    iget p2, p2, Lwf0;->c:I

    sub-int v1, p1, p2

    if-eqz v1, :cond_7

    goto :goto_2

    :cond_7
    move v1, v3

    :cond_8
    :goto_2
    return v1

    :pswitch_9
    check-cast p2, LTj1;

    sget-object v0, LB11;->a:Ljava/lang/Object;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    sget-object v0, LIF1;->a:LJF1;

    invoke-virtual {v0, p2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-interface {p2}, LXD0;->h()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, LB11;->a(Ljava/lang/String;)I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    check-cast p1, LTj1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {v0, p1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p1

    invoke-interface {p1}, LXD0;->h()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LB11;->a(Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p2, p1}, LHP;->q(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    move-result p1

    return p1

    :pswitch_a
    check-cast p1, Landroidx/compose/ui/node/LayoutNode;

    check-cast p2, Landroidx/compose/ui/node/LayoutNode;

    iget v0, p1, Landroidx/compose/ui/node/LayoutNode;->q:I

    iget v1, p2, Landroidx/compose/ui/node/LayoutNode;->q:I

    invoke-static {v0, v1}, Lbz0;->u(II)I

    move-result v0

    if-eqz v0, :cond_9

    goto :goto_3

    :cond_9
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result p1

    invoke-virtual {p2}, Ljava/lang/Object;->hashCode()I

    move-result p2

    invoke-static {p1, p2}, Lbz0;->u(II)I

    move-result v0

    :goto_3
    return v0

    :pswitch_b
    check-cast p1, LPN;

    check-cast p2, LPN;

    invoke-virtual {p1}, LPN;->a()J

    move-result-wide v4

    invoke-virtual {p2}, LPN;->a()J

    move-result-wide p1

    cmp-long v0, v4, p1

    if-gez v0, :cond_a

    move v1, v2

    goto :goto_4

    :cond_a
    cmp-long p1, p1, v4

    if-nez p1, :cond_b

    move v1, v3

    :cond_b
    :goto_4
    return v1

    :pswitch_c
    check-cast p1, Landroid/view/View;

    check-cast p2, Landroid/view/View;

    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p1}, Lpn2;->g(Landroid/view/View;)F

    move-result p1

    invoke-static {p2}, Lpn2;->g(Landroid/view/View;)F

    move-result p2

    cmpl-float v0, p1, p2

    if-lez v0, :cond_c

    move v1, v2

    goto :goto_5

    :cond_c
    cmpg-float p1, p1, p2

    if-gez p1, :cond_d

    goto :goto_5

    :cond_d
    move v1, v3

    :goto_5
    return v1

    :pswitch_d
    check-cast p1, Ldx;

    invoke-static {p1}, LIR;->g(LlM;)LRc0;

    move-result-object p1

    iget-object p1, p1, LRc0;->a:LSc0;

    iget-object p1, p1, LSc0;->a:Ljava/lang/String;

    check-cast p2, Ldx;

    invoke-static {p2}, LIR;->g(LlM;)LRc0;

    move-result-object p2

    iget-object p2, p2, LRc0;->a:LSc0;

    iget-object p2, p2, LSc0;->a:Ljava/lang/String;

    invoke-static {p1, p2}, LHP;->q(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    move-result p1

    return p1

    :pswitch_e
    check-cast p1, Lvd;

    iget p1, p1, Lvd;->b:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    check-cast p2, Lvd;

    iget p2, p2, Lvd;->b:I

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-static {p1, p2}, LHP;->q(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    move-result p1

    return p1

    :pswitch_f
    check-cast p1, Lvd;

    iget p1, p1, Lvd;->b:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    check-cast p2, Lvd;

    iget p2, p2, Lvd;->b:I

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-static {p1, p2}, LHP;->q(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    move-result p1

    return p1

    :pswitch_10
    check-cast p1, [I

    check-cast p2, [I

    aget p1, p1, v3

    aget p2, p2, v3

    sub-int/2addr p1, p2

    return p1

    :pswitch_11
    check-cast p1, Ljava/lang/reflect/Field;

    invoke-virtual {p1}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object p1

    check-cast p2, Ljava/lang/reflect/Field;

    invoke-virtual {p2}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, LHP;->q(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    move-result p1

    return p1

    :pswitch_12
    check-cast p1, Lkotlin/Pair;

    check-cast p2, Lkotlin/Pair;

    iget-object v0, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v0, LiE1;

    iget v0, v0, LiE1;->b:F

    iget-object v1, p2, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v1, LiE1;

    iget v1, v1, LiE1;->b:F

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-eqz v0, :cond_e

    goto :goto_6

    :cond_e
    iget-object p1, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast p1, LiE1;

    iget p1, p1, LiE1;->d:F

    iget-object p2, p2, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast p2, LiE1;

    iget p2, p2, LiE1;->d:F

    invoke-static {p1, p2}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    :goto_6
    return v0

    :pswitch_13
    check-cast p1, LQP1;

    check-cast p2, LQP1;

    invoke-virtual {p1}, LQP1;->h()LiE1;

    move-result-object p1

    invoke-virtual {p2}, LQP1;->h()LiE1;

    move-result-object p2

    iget v0, p2, LiE1;->c:F

    iget v1, p1, LiE1;->c:F

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-eqz v0, :cond_f

    goto :goto_7

    :cond_f
    iget v0, p1, LiE1;->b:F

    iget v1, p2, LiE1;->b:F

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-eqz v0, :cond_10

    goto :goto_7

    :cond_10
    iget v0, p1, LiE1;->d:F

    iget v1, p2, LiE1;->d:F

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-eqz v0, :cond_11

    goto :goto_7

    :cond_11
    iget p2, p2, LiE1;->a:F

    iget p1, p1, LiE1;->a:F

    invoke-static {p2, p1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    :goto_7
    return v0

    :pswitch_14
    check-cast p1, Landroidx/compose/ui/node/LayoutNode;

    check-cast p2, Landroidx/compose/ui/node/LayoutNode;

    iget v0, p2, Landroidx/compose/ui/node/LayoutNode;->q:I

    iget v1, p1, Landroidx/compose/ui/node/LayoutNode;->q:I

    invoke-static {v0, v1}, Lbz0;->u(II)I

    move-result v0

    if-eqz v0, :cond_12

    goto :goto_8

    :cond_12
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result p1

    invoke-virtual {p2}, Ljava/lang/Object;->hashCode()I

    move-result p2

    invoke-static {p1, p2}, Lbz0;->u(II)I

    move-result v0

    :goto_8
    return v0

    :pswitch_15
    check-cast p1, LlM;

    check-cast p2, LlM;

    invoke-static {p2}, Lmb0;->a(LlM;)I

    move-result v0

    invoke-static {p1}, Lmb0;->a(LlM;)I

    move-result v1

    sub-int/2addr v0, v1

    if-eqz v0, :cond_13

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_9

    :cond_13
    sget-object v0, Lmx;->d:Lmx;

    invoke-static {p1, v0}, LGR;->m(LlM;Lmx;)Z

    move-result v1

    if-eqz v1, :cond_14

    invoke-static {p2, v0}, LGR;->m(LlM;Lmx;)Z

    move-result v0

    if-eqz v0, :cond_14

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_9

    :cond_14
    invoke-interface {p1}, LlM;->getName()Lo41;

    move-result-object p1

    invoke-interface {p2}, LlM;->getName()Lo41;

    move-result-object p2

    iget-object p1, p1, Lo41;->a:Ljava/lang/String;

    iget-object p2, p2, Lo41;->a:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_15

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_9

    :cond_15
    const/4 p1, 0x0

    :goto_9
    if-eqz p1, :cond_16

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v3

    :cond_16
    return v3

    :pswitch_16
    check-cast p1, LQP1;

    check-cast p2, LQP1;

    invoke-virtual {p1}, LQP1;->h()LiE1;

    move-result-object p1

    invoke-virtual {p2}, LQP1;->h()LiE1;

    move-result-object p2

    iget v0, p1, LiE1;->a:F

    iget v1, p2, LiE1;->a:F

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-eqz v0, :cond_17

    goto :goto_a

    :cond_17
    iget v0, p1, LiE1;->b:F

    iget v1, p2, LiE1;->b:F

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-eqz v0, :cond_18

    goto :goto_a

    :cond_18
    iget v0, p1, LiE1;->d:F

    iget v1, p2, LiE1;->d:F

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-eqz v0, :cond_19

    goto :goto_a

    :cond_19
    iget p1, p1, LiE1;->c:F

    iget p2, p2, LiE1;->c:F

    invoke-static {p1, p2}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    :goto_a
    return v0

    :pswitch_17
    check-cast p1, Ljb0;

    check-cast p2, Ljb0;

    invoke-static {p1}, Laz0;->v(Ljb0;)Z

    move-result v0

    if-eqz v0, :cond_24

    invoke-static {p2}, Laz0;->v(Ljb0;)Z

    move-result v0

    if-nez v0, :cond_1a

    goto/16 :goto_e

    :cond_1a
    invoke-static {p1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    invoke-static {p2}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p2

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1b

    goto/16 :goto_f

    :cond_1b
    const/16 v0, 0x10

    new-array v2, v0, [Landroidx/compose/ui/node/LayoutNode;

    move v4, v3

    :goto_b
    if-eqz p1, :cond_1e

    add-int/lit8 v5, v4, 0x1

    array-length v6, v2

    if-ge v6, v5, :cond_1c

    array-length v6, v2

    mul-int/lit8 v7, v6, 0x2

    invoke-static {v5, v7}, Ljava/lang/Math;->max(II)I

    move-result v5

    new-array v5, v5, [Ljava/lang/Object;

    invoke-static {v2, v3, v5, v3, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    move-object v2, v5

    :cond_1c
    if-eqz v4, :cond_1d

    const/4 v5, 0x0

    add-int/2addr v5, v1

    add-int/lit8 v6, v4, 0x0

    invoke-static {v2, v3, v2, v5, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_1d
    aput-object p1, v2, v3

    add-int/lit8 v4, v4, 0x1

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    goto :goto_b

    :cond_1e
    new-array p1, v0, [Landroidx/compose/ui/node/LayoutNode;

    move v0, v3

    :goto_c
    if-eqz p2, :cond_21

    add-int/lit8 v5, v0, 0x1

    array-length v6, p1

    if-ge v6, v5, :cond_1f

    array-length v6, p1

    mul-int/lit8 v7, v6, 0x2

    invoke-static {v5, v7}, Ljava/lang/Math;->max(II)I

    move-result v5

    new-array v5, v5, [Ljava/lang/Object;

    invoke-static {p1, v3, v5, v3, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    move-object p1, v5

    :cond_1f
    if-eqz v0, :cond_20

    const/4 v5, 0x0

    add-int/2addr v5, v1

    add-int/lit8 v6, v0, 0x0

    invoke-static {p1, v3, p1, v5, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_20
    aput-object p2, p1, v3

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p2

    goto :goto_c

    :cond_21
    sub-int/2addr v4, v1

    sub-int/2addr v0, v1

    invoke-static {v4, v0}, Ljava/lang/Math;->min(II)I

    move-result p2

    if-ltz p2, :cond_23

    :goto_d
    aget-object v0, v2, v3

    aget-object v1, p1, v3

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_22

    aget-object p2, v2, v3

    check-cast p2, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->x()I

    move-result p2

    aget-object p1, p1, v3

    check-cast p1, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->x()I

    move-result p1

    invoke-static {p2, p1}, Lbz0;->u(II)I

    move-result v1

    goto :goto_10

    :cond_22
    if-eq v3, p2, :cond_23

    add-int/lit8 v3, v3, 0x1

    goto :goto_d

    :cond_23
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Could not find a common ancestor between the two FocusModifiers."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_24
    :goto_e
    invoke-static {p1}, Laz0;->v(Ljb0;)Z

    move-result p1

    if-eqz p1, :cond_25

    move v1, v2

    goto :goto_10

    :cond_25
    invoke-static {p2}, Laz0;->v(Ljb0;)Z

    move-result p1

    if-eqz p1, :cond_26

    goto :goto_10

    :cond_26
    :goto_f
    move v1, v3

    :goto_10
    return v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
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
