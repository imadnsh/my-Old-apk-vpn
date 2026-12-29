.class public abstract LGa2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LwB;

.field public static final b:LwB;

.field public static final c:LwB;

.field public static final d:Lvy2;

.field public static final e:[Ljava/lang/StackTraceElement;

.field public static final f:LpV;

.field public static final g:LpV;

.field public static h:[J

.field public static i:[J

.field public static j:[J

.field public static k:Z


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 4

    new-instance v0, LEg;

    const/16 v1, 0x16

    invoke-direct {v0, v1}, LEg;-><init>(I)V

    new-instance v1, LwB;

    const/4 v2, 0x0

    const v3, 0x655fe26

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, LGa2;->a:LwB;

    new-instance v0, LEg;

    const/16 v1, 0x17

    invoke-direct {v0, v1}, LEg;-><init>(I)V

    new-instance v1, LwB;

    const v3, -0x49956b70

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, LGa2;->b:LwB;

    new-instance v0, LEg;

    const/16 v1, 0x18

    invoke-direct {v0, v1}, LEg;-><init>(I)V

    new-instance v1, LwB;

    const v3, -0x5a4b16de    # -3.1383E-16f

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, LGa2;->c:LwB;

    new-instance v0, LHT;

    const/16 v1, 0x18

    invoke-direct {v0, v1}, LHT;-><init>(I)V

    new-instance v1, Lvy2;

    invoke-direct {v1, v0}, Lvy2;-><init>(Ljava/lang/Object;)V

    sput-object v1, LGa2;->d:Lvy2;

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/StackTraceElement;

    sput-object v0, LGa2;->e:[Ljava/lang/StackTraceElement;

    new-instance v0, LpV;

    const-string v1, "NONE"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, LGa2;->f:LpV;

    new-instance v0, LpV;

    const-string v1, "PENDING"

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, LGa2;->g:LpV;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static A(Landroid/view/View;)LjC;
    .locals 12

    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v0, v0, LjC;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object p0

    const-string v0, "null cannot be cast to non-null type com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable"

    invoke-static {p0, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, LjC;

    return-object p0

    :cond_0
    new-instance v0, LjC;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "getContext(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    sget-object v3, Ls00;->a:Ls00;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    move-object v8, v3

    invoke-direct/range {v0 .. v11}, LjC;-><init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Ljava/util/List;LAs;Lvl;Lxp;Landroid/graphics/drawable/Drawable;Ljava/util/List;Lwh1;Lsr2;LEp;)V

    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    return-object v0
.end method

.method public static B(Landroid/view/View;)Lwh1;
    .locals 14

    invoke-static {p0}, LGa2;->A(Landroid/view/View;)LjC;

    move-result-object v0

    iget-object v1, v0, LjC;->i:Lwh1;

    if-nez v1, :cond_1

    invoke-static {}, LZI;->u()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, v0, LjC;->k:LEp;

    goto :goto_0

    :cond_0
    invoke-static {p0}, LGa2;->z(Landroid/view/View;)LAs;

    move-result-object v1

    iget-object v1, v1, LAs;->y:LEp;

    :goto_0
    new-instance v11, Lwh1;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    const-string v3, "getContext(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v3, Lyh1;->a:Lxh1;

    invoke-direct {v11, v2, v1}, Lwh1;-><init>(Landroid/content/Context;LEp;)V

    new-instance v2, LjC;

    iget-object v3, v0, LjC;->a:Landroid/content/Context;

    iget-object v4, v0, LjC;->b:Landroid/graphics/drawable/Drawable;

    iget-object v5, v0, LjC;->c:Ljava/util/List;

    iget-object v6, v0, LjC;->d:LAs;

    iget-object v7, v0, LjC;->e:Lvl;

    iget-object v8, v0, LjC;->f:Lxp;

    iget-object v9, v0, LjC;->g:Landroid/graphics/drawable/Drawable;

    iget-object v10, v0, LjC;->h:Ljava/util/List;

    iget-object v12, v0, LjC;->j:Lsr2;

    iget-object v13, v0, LjC;->k:LEp;

    invoke-direct/range {v2 .. v13}, LjC;-><init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Ljava/util/List;LAs;Lvl;Lxp;Landroid/graphics/drawable/Drawable;Ljava/util/List;Lwh1;Lsr2;LEp;)V

    invoke-virtual {p0, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    return-object v11

    :cond_1
    return-object v1
.end method

.method public static final C(LtI0;)Lo41;
    .locals 2

    invoke-virtual {p0}, LtI0;->getAnnotations()LUd;

    move-result-object p0

    sget-object v0, LFZ1;->r:LRc0;

    invoke-interface {p0, v0}, LUd;->Q(LRc0;)LId;

    move-result-object p0

    const/4 v0, 0x0

    if-nez p0, :cond_0

    goto :goto_2

    :cond_0
    invoke-interface {p0}, LId;->a()Ljava/util/Map;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    invoke-static {p0}, Ltz;->k1(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object p0

    instance-of v1, p0, Lw12;

    if-eqz v1, :cond_1

    check-cast p0, Lw12;

    goto :goto_0

    :cond_1
    move-object p0, v0

    :goto_0
    if-eqz p0, :cond_3

    iget-object p0, p0, LKD;->a:Ljava/lang/Object;

    check-cast p0, Ljava/lang/String;

    if-eqz p0, :cond_3

    invoke-static {p0}, Lo41;->f(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    move-object p0, v0

    :goto_1
    if-eqz p0, :cond_3

    invoke-static {p0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object p0

    return-object p0

    :cond_3
    :goto_2
    return-object v0
.end method

.method public static varargs D(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    .locals 6

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    array-length v2, p1

    mul-int/lit8 v2, v2, 0x10

    add-int/2addr v2, v1

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    array-length v3, p1

    if-ge v1, v3, :cond_1

    const-string v3, "%s"

    invoke-virtual {p0, v3, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    move-result v3

    const/4 v4, -0x1

    if-ne v3, v4, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p0, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v2, v1, 0x1

    aget-object v1, p1, v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    add-int/lit8 v1, v3, 0x2

    move v5, v2

    move v2, v1

    move v1, v5

    goto :goto_0

    :cond_1
    :goto_1
    invoke-virtual {p0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    array-length p0, p1

    if-ge v1, p0, :cond_3

    const-string p0, " ["

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 p0, v1, 0x1

    aget-object v1, p1, v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :goto_2
    array-length v1, p1

    if-ge p0, v1, :cond_2

    const-string v1, ", "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v1, p0, 0x1

    aget-object p0, p1, p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move p0, v1

    goto :goto_2

    :cond_2
    const/16 p0, 0x5d

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final E(Landroid/view/View;)Ljava/lang/Integer;
    .locals 2

    invoke-static {}, LZI;->u()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-static {p0}, LGa2;->F(Landroid/view/View;)LjC;

    move-result-object p0

    if-eqz p0, :cond_0

    iget-object p0, p0, LjC;->e:Lvl;

    goto :goto_0

    :cond_0
    move-object p0, v1

    :goto_0
    if-eqz p0, :cond_3

    iget p0, p0, Lvl;->h:I

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_1
    invoke-static {p0}, LGa2;->F(Landroid/view/View;)LjC;

    move-result-object p0

    if-eqz p0, :cond_2

    iget-object p0, p0, LjC;->d:LAs;

    goto :goto_1

    :cond_2
    move-object p0, v1

    :goto_1
    if-eqz p0, :cond_3

    iget p0, p0, LAs;->v:I

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_3
    return-object v1
.end method

.method public static F(Landroid/view/View;)LjC;
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object p0

    instance-of v0, p0, LjC;

    if-eqz v0, :cond_0

    check-cast p0, LjC;

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final G(LtI0;)Ljava/util/List;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LGa2;->V(LtI0;)Z

    invoke-static {p0}, LGa2;->s(LtI0;)I

    move-result v0

    if-nez v0, :cond_0

    sget-object p0, Ls00;->a:Ls00;

    return-object p0

    :cond_0
    invoke-virtual {p0}, LtI0;->l0()Ljava/util/List;

    move-result-object p0

    const/4 v1, 0x0

    invoke-interface {p0, v1, v0}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LIg2;

    invoke-virtual {v1}, LIg2;->b()LtI0;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method public static final I(Lzx;)Lgf0;
    .locals 3

    instance-of v0, p0, Ldx;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p0}, LhI0;->J(Lzx;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p0}, LIR;->h(LlM;)LSc0;

    move-result-object p0

    invoke-virtual {p0}, LSc0;->d()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p0}, LSc0;->c()Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    sget-object v0, Lif0;->c:Lif0;

    invoke-virtual {p0}, LSc0;->g()LRc0;

    move-result-object v1

    invoke-virtual {v1}, LRc0;->b()LRc0;

    move-result-object v1

    invoke-virtual {p0}, LSc0;->f()Lo41;

    move-result-object p0

    invoke-virtual {p0}, Lo41;->b()Ljava/lang/String;

    move-result-object p0

    const-string v2, "asString(...)"

    invoke-static {p0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0, v1, p0}, Lif0;->a(LRc0;Ljava/lang/String;)Lhf0;

    move-result-object p0

    if-eqz p0, :cond_3

    iget-object p0, p0, Lhf0;->a:Lgf0;

    return-object p0

    :cond_3
    :goto_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static K(Ljava/lang/Float;Ljava/lang/Float;)F
    .locals 1

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    move-result p0

    goto :goto_0

    :cond_0
    move p0, v0

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    goto :goto_1

    :cond_1
    move p1, v0

    :goto_1
    sub-float/2addr p0, p1

    cmpg-float p1, p0, v0

    if-gez p1, :cond_2

    return v0

    :cond_2
    return p0
.end method

.method public static L(I[Ljava/lang/String;)F
    .locals 2

    aget-object p0, p1, p0

    invoke-static {p0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result p0

    const/4 p1, 0x0

    cmpg-float p1, p0, p1

    if-ltz p1, :cond_0

    const/high16 p1, 0x3f800000    # 1.0f

    cmpl-float p1, p0, p1

    if-gtz p1, :cond_0

    return p0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Motion easing control point value must be between 0 and 1; instead got: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static final Q(LtI0;)LtI0;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LGa2;->V(LtI0;)Z

    invoke-virtual {p0}, LtI0;->getAnnotations()LUd;

    move-result-object v0

    sget-object v1, LFZ1;->p:LRc0;

    invoke-interface {v0, v1}, LUd;->Q(LRc0;)LId;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {p0}, LGa2;->s(LtI0;)I

    move-result v0

    invoke-virtual {p0}, LtI0;->l0()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LIg2;

    invoke-virtual {p0}, LIg2;->b()LtI0;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static synthetic S(Ljava/lang/String;LCo0;)Ljava/lang/String;
    .locals 2

    const-string v0, "OneSignal"

    check-cast p1, Llr1;

    const/4 v1, 0x0

    invoke-virtual {p1, v0, p0, v1}, Llr1;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final T(LtI0;)Ljava/util/List;
    .locals 4

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LGa2;->V(LtI0;)Z

    invoke-virtual {p0}, LtI0;->l0()Ljava/util/List;

    move-result-object v0

    invoke-static {p0}, LGa2;->s(LtI0;)I

    move-result v1

    invoke-static {p0}, LGa2;->V(LtI0;)Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    invoke-virtual {p0}, LtI0;->getAnnotations()LUd;

    move-result-object p0

    sget-object v2, LFZ1;->p:LRc0;

    invoke-interface {p0, v2}, LUd;->Q(LRc0;)LId;

    move-result-object p0

    if-eqz p0, :cond_0

    move p0, v3

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    add-int/2addr p0, v1

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    sub-int/2addr v1, v3

    invoke-interface {v0, p0, v1}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static final U(LxF0;)Z
    .locals 2

    instance-of v0, p0, LNE0;

    const/4 v1, 0x1

    if-eqz v0, :cond_3

    invoke-static {p0}, LK8;->I(LqF0;)Ljava/lang/reflect/Field;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/reflect/AccessibleObject;->isAccessible()Z

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    if-eqz v0, :cond_6

    invoke-interface {p0}, LqF0;->getGetter()LaF0;

    move-result-object v0

    invoke-static {v0}, LK8;->J(LtE0;)Ljava/lang/reflect/Method;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/reflect/AccessibleObject;->isAccessible()Z

    move-result v0

    goto :goto_1

    :cond_1
    move v0, v1

    :goto_1
    if-eqz v0, :cond_6

    check-cast p0, LNE0;

    invoke-interface {p0}, LNE0;->getSetter()LCE0;

    move-result-object p0

    invoke-static {p0}, LK8;->J(LtE0;)Ljava/lang/reflect/Method;

    move-result-object p0

    if-eqz p0, :cond_2

    invoke-virtual {p0}, Ljava/lang/reflect/AccessibleObject;->isAccessible()Z

    move-result p0

    goto :goto_2

    :cond_2
    move p0, v1

    :goto_2
    if-eqz p0, :cond_6

    goto :goto_5

    :cond_3
    invoke-static {p0}, LK8;->I(LqF0;)Ljava/lang/reflect/Field;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ljava/lang/reflect/AccessibleObject;->isAccessible()Z

    move-result v0

    goto :goto_3

    :cond_4
    move v0, v1

    :goto_3
    if-eqz v0, :cond_6

    invoke-interface {p0}, LqF0;->getGetter()LaF0;

    move-result-object p0

    invoke-static {p0}, LK8;->J(LtE0;)Ljava/lang/reflect/Method;

    move-result-object p0

    if-eqz p0, :cond_5

    invoke-virtual {p0}, Ljava/lang/reflect/AccessibleObject;->isAccessible()Z

    move-result p0

    goto :goto_4

    :cond_5
    move p0, v1

    :goto_4
    if-eqz p0, :cond_6

    :goto_5
    return v1

    :cond_6
    const/4 p0, 0x0

    return p0
.end method

.method public static final V(LtI0;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object p0

    invoke-interface {p0}, Lig2;->c()Lzx;

    move-result-object p0

    if-eqz p0, :cond_1

    invoke-static {p0}, LGa2;->I(Lzx;)Lgf0;

    move-result-object p0

    sget-object v0, Lcf0;->c:Lcf0;

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lff0;->c:Lff0;

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    :cond_0
    const/4 p0, 0x1

    return p0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method public static X(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    const-string v0, "("

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_0

    const-string p1, ")"

    invoke-virtual {p0, p1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final Z(LtI0;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object p0

    invoke-interface {p0}, Lig2;->c()Lzx;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-static {p0}, LGa2;->I(Lzx;)Lgf0;

    move-result-object p0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    sget-object v0, Lff0;->c:Lff0;

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public static final a(Lq82;LwB;LXB;I)V
    .locals 3

    check-cast p2, LfC;

    const v0, 0x7c0599e6

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    and-int/lit8 v1, p3, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p2, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit8 v1, v0, 0x13

    const/16 v2, 0x12

    if-eq v1, v2, :cond_4

    const/4 v1, 0x1

    goto :goto_3

    :cond_4
    const/4 v1, 0x0

    :goto_3
    and-int/lit8 v2, v0, 0x1

    invoke-virtual {p2, v2, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_5

    and-int/lit8 v0, v0, 0x7e

    invoke-static {p0, p1, p2, v0}, LZI;->a(Lq82;LwB;LXB;I)V

    goto :goto_4

    :cond_5
    invoke-virtual {p2}, LfC;->R()V

    :goto_4
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_6

    new-instance v0, LCA;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, p3, v1}, LCA;-><init>(Lq82;LwB;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_6
    return-void
.end method

.method public static b()LdR;
    .locals 2

    new-instance v0, LdR;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-direct {v0, v1, v1}, LdR;-><init>(FF)V

    return-object v0
.end method

.method public static b0(LpC0;)LPB0;
    .locals 2

    :try_start_0
    invoke-virtual {p0}, LpC0;->peek()LtC0;
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Lcom/google/gson/stream/MalformedJsonException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_1

    const/4 v0, 0x0

    :try_start_1
    sget-object v1, LXf2;->z:LKf2;

    invoke-virtual {v1, p0}, LKf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LPB0;
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Lcom/google/gson/stream/MalformedJsonException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    return-object p0

    :catch_0
    move-exception p0

    goto :goto_0

    :catch_1
    move-exception p0

    new-instance v0, Lcom/google/gson/JsonSyntaxException;

    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :catch_2
    move-exception p0

    new-instance v0, Lcom/google/gson/JsonIOException;

    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :catch_3
    move-exception p0

    new-instance v0, Lcom/google/gson/JsonSyntaxException;

    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :catch_4
    move-exception p0

    const/4 v0, 0x1

    :goto_0
    if-eqz v0, :cond_0

    sget-object p0, LcC0;->a:LcC0;

    return-object p0

    :cond_0
    new-instance v0, Lcom/google/gson/JsonSyntaxException;

    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public static final c(Lte0;Lh11;LSL0;LGL0;LXB;I)V
    .locals 9

    move-object v0, p4

    check-cast v0, LfC;

    const v2, 0x3ee63d6d

    invoke-virtual {v0, v2}, LfC;->a0(I)LfC;

    invoke-virtual {v0, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, p5

    invoke-virtual {v0, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    const/16 v3, 0x20

    goto :goto_1

    :cond_1
    const/16 v3, 0x10

    :goto_1
    or-int/2addr v2, v3

    invoke-virtual {v0, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x100

    goto :goto_2

    :cond_2
    const/16 v4, 0x80

    :goto_2
    or-int/2addr v2, v4

    invoke-virtual {v0, p3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    const/16 v6, 0x800

    goto :goto_3

    :cond_3
    const/16 v6, 0x400

    :goto_3
    or-int/2addr v2, v6

    and-int/lit16 v6, v2, 0x493

    const/16 v7, 0x492

    const/4 v8, 0x1

    if-eq v6, v7, :cond_4

    move v6, v8

    goto :goto_4

    :cond_4
    const/4 v6, 0x0

    :goto_4
    and-int/2addr v2, v8

    invoke-virtual {v0, v2, v6}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-static {p0, v0}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v7

    new-instance v3, LFL0;

    const/4 v8, 0x0

    move-object v5, p1

    move-object v4, p2

    move-object v6, p3

    invoke-direct/range {v3 .. v8}, LFL0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const v2, -0x379ecb6b

    invoke-static {v2, v3, v0}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v2

    const/4 v3, 0x6

    invoke-static {v2, v0, v3}, LsC2;->c(LwB;LXB;I)V

    goto :goto_5

    :cond_5
    invoke-virtual {v0}, LfC;->R()V

    :goto_5
    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_6

    new-instance v0, Lcn;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p5

    invoke-direct/range {v0 .. v5}, Lcn;-><init>(Lte0;Lh11;LSL0;LGL0;I)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_6
    return-void
.end method

.method public static final c0(Landroid/view/View;)V
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v0, v0, LjC;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LjC;

    iget-object v0, v0, LjC;->b:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    :cond_0
    return-void
.end method

.method public static final d(Ljava/lang/Object;)Lg02;
    .locals 1

    new-instance v0, Lg02;

    if-nez p0, :cond_0

    sget-object p0, LY51;->g:LpV;

    :cond_0
    invoke-direct {v0, p0}, Lg02;-><init>(Ljava/lang/Object;)V

    return-object v0
.end method

.method public static d0(Landroid/content/Context;II)I
    .locals 1

    invoke-static {p1, p0}, LK8;->f0(ILandroid/content/Context;)Landroid/util/TypedValue;

    move-result-object p0

    if-eqz p0, :cond_0

    iget p1, p0, Landroid/util/TypedValue;->type:I

    const/16 v0, 0x10

    if-ne p1, v0, :cond_0

    iget p0, p0, Landroid/util/TypedValue;->data:I

    return p0

    :cond_0
    return p2
.end method

.method public static final e(Ljava/lang/String;Lfh0;LE92;ILXB;II)V
    .locals 8

    check-cast p4, LfC;

    const v0, -0xb7f9811

    invoke-virtual {p4, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p4, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p5

    or-int/lit8 v0, v0, 0x30

    invoke-virtual {p4, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, 0x100

    goto :goto_1

    :cond_1
    const/16 v1, 0x80

    :goto_1
    or-int/2addr v0, v1

    and-int/lit8 v1, p6, 0x8

    if-eqz v1, :cond_2

    or-int/lit16 v0, v0, 0xc00

    goto :goto_3

    :cond_2
    and-int/lit16 v2, p5, 0xc00

    if-nez v2, :cond_4

    invoke-virtual {p4, p3}, LfC;->d(I)Z

    move-result v2

    if-eqz v2, :cond_3

    const/16 v2, 0x800

    goto :goto_2

    :cond_3
    const/16 v2, 0x400

    :goto_2
    or-int/2addr v0, v2

    :cond_4
    :goto_3
    and-int/lit16 v0, v0, 0x493

    const/16 v2, 0x492

    if-ne v0, v2, :cond_6

    invoke-virtual {p4}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_5

    :cond_5
    invoke-virtual {p4}, LfC;->R()V

    :goto_4
    move-object v3, p1

    move v5, p3

    goto/16 :goto_9

    :cond_6
    :goto_5
    invoke-virtual {p4}, LfC;->T()V

    and-int/lit8 v0, p5, 0x1

    if-eqz v0, :cond_8

    invoke-virtual {p4}, LfC;->y()Z

    move-result v0

    if-eqz v0, :cond_7

    goto :goto_6

    :cond_7
    invoke-virtual {p4}, LfC;->R()V

    goto :goto_7

    :cond_8
    :goto_6
    sget-object p1, Ldh0;->a:Ldh0;

    if-eqz v1, :cond_9

    const p3, 0x7fffffff

    :cond_9
    :goto_7
    invoke-virtual {p4}, LfC;->q()V

    sget-object v0, LT82;->b:LT82;

    const v1, -0x428332f6

    invoke-virtual {p4, v1}, LfC;->Z(I)V

    const v1, 0x7076b8d0

    invoke-virtual {p4, v1}, LfC;->Z(I)V

    iget-object v1, p4, LfC;->a:LG;

    instance-of v1, v1, Lxh;

    if-eqz v1, :cond_e

    invoke-virtual {p4}, LfC;->W()V

    iget-boolean v1, p4, LfC;->S:Z

    if-eqz v1, :cond_a

    new-instance v1, Lma;

    const/16 v2, 0xc

    invoke-direct {v1, v0, v2}, Lma;-><init>(Lte0;I)V

    invoke-virtual {p4, v1}, LfC;->k(Lte0;)V

    goto :goto_8

    :cond_a
    invoke-virtual {p4}, LfC;->m0()V

    :goto_8
    sget-object v0, LgK1;->J:LgK1;

    invoke-static {p4, p0, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LgK1;->K:LgK1;

    invoke-static {p4, p1, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LgK1;->L:LgK1;

    invoke-static {p4, p2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LgK1;->M:LgK1;

    iget-boolean v1, p4, LfC;->S:Z

    if-nez v1, :cond_b

    invoke-virtual {p4}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    :cond_b
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {p4, v1}, LfC;->j0(Ljava/lang/Object;)V

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {p4, v1, v0}, LfC;->b(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    :cond_c
    const/4 v0, 0x1

    invoke-virtual {p4, v0}, LfC;->p(Z)V

    const/4 v0, 0x0

    invoke-virtual {p4, v0}, LfC;->p(Z)V

    invoke-virtual {p4, v0}, LfC;->p(Z)V

    goto/16 :goto_4

    :goto_9
    invoke-virtual {p4}, LfC;->r()LND1;

    move-result-object p1

    if-eqz p1, :cond_d

    new-instance v1, Lor0;

    move-object v2, p0

    move-object v4, p2

    move v6, p5

    move v7, p6

    invoke-direct/range {v1 .. v7}, Lor0;-><init>(Ljava/lang/String;Lfh0;LE92;III)V

    iput-object v1, p1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_d
    return-void

    :cond_e
    invoke-static {}, Lrh0;->B()V

    const/4 p0, 0x0

    throw p0
.end method

.method public static e0(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;
    .locals 5

    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result p1

    if-nez p1, :cond_0

    return-object p2

    :cond_0
    iget p1, v0, Landroid/util/TypedValue;->type:I

    const/4 p2, 0x3

    if-ne p1, p2, :cond_6

    iget-object p1, v0, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "cubic-bezier"

    invoke-static {p1, v1}, LGa2;->X(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v3

    const-string v4, "path"

    if-nez v3, :cond_2

    invoke-static {p1, v4}, LGa2;->X(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_0

    :cond_1
    iget p1, v0, Landroid/util/TypedValue;->resourceId:I

    invoke-static {p0, p1}, Landroid/view/animation/AnimationUtils;->loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    move-result-object p0

    return-object p0

    :cond_2
    :goto_0
    invoke-static {p1, v1}, LGa2;->X(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_4

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p0

    sub-int/2addr p0, v2

    const/16 v0, 0xd

    invoke-virtual {p1, v0, p0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    const-string p1, ","

    invoke-virtual {p0, p1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    array-length p1, p0

    const/4 v0, 0x4

    if-ne p1, v0, :cond_3

    const/4 p1, 0x0

    invoke-static {p1, p0}, LGa2;->L(I[Ljava/lang/String;)F

    move-result p1

    invoke-static {v2, p0}, LGa2;->L(I[Ljava/lang/String;)F

    move-result v0

    const/4 v1, 0x2

    invoke-static {v1, p0}, LGa2;->L(I[Ljava/lang/String;)F

    move-result v1

    invoke-static {p2, p0}, LGa2;->L(I[Ljava/lang/String;)F

    move-result p0

    new-instance p2, Landroid/view/animation/PathInterpolator;

    invoke-direct {p2, p1, v0, v1, p0}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    return-object p2

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    array-length p0, p0

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    invoke-static {p1, v4}, LGa2;->X(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_5

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p0

    sub-int/2addr p0, v2

    const/4 p2, 0x5

    invoke-virtual {p1, p2, p0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Landroid/view/animation/PathInterpolator;

    new-instance p2, Landroid/graphics/Path;

    invoke-direct {p2}, Landroid/graphics/Path;-><init>()V

    invoke-static {p0}, LeM;->x(Ljava/lang/String;)[LLm1;

    move-result-object v0

    :try_start_0
    invoke-static {v0, p2}, LLm1;->b([LLm1;Landroid/graphics/Path;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-direct {p1, p2}, Landroid/view/animation/PathInterpolator;-><init>(Landroid/graphics/Path;)V

    return-object p1

    :catch_0
    move-exception p1

    new-instance p2, Ljava/lang/RuntimeException;

    const-string v0, "Error in parsing "

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p2, p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p2, "Invalid motion easing type: "

    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final f(LF92;)Z
    .locals 2

    iget-object p0, p0, LF92;->c:LVo1;

    if-eqz p0, :cond_0

    iget-object p0, p0, LVo1;->b:LBo1;

    if-eqz p0, :cond_0

    iget p0, p0, LBo1;->b:I

    new-instance v0, Lc00;

    invoke-direct {v0, p0}, Lc00;-><init>(I)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const/4 p0, 0x0

    const/4 v1, 0x1

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    iget v0, v0, Lc00;->a:I

    if-ne v0, v1, :cond_2

    move p0, v1

    :cond_2
    :goto_1
    xor-int/2addr p0, v1

    return p0
.end method

.method public static final f0(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 8

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Ljava/util/Collection;->size()I

    move-result v0

    const/4 v1, 0x1

    if-gt v0, v1, :cond_0

    return-object p0

    :cond_0
    new-instance v0, Ljava/util/LinkedList;

    invoke-direct {v0, p0}, Ljava/util/LinkedList;-><init>(Ljava/util/Collection;)V

    sget p0, LyW1;->c:I

    invoke-static {}, LZI;->n()LyW1;

    move-result-object p0

    :goto_0
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_5

    invoke-static {v0}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    sget v3, LyW1;->c:I

    invoke-static {}, LZI;->n()LyW1;

    move-result-object v3

    new-instance v4, LH;

    const/16 v5, 0x18

    invoke-direct {v4, v3, v5}, LH;-><init>(Ljava/lang/Object;I)V

    invoke-static {v2, v0, p1, v4}, LAj1;->g(Ljava/lang/Object;Ljava/util/LinkedList;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/util/ArrayList;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v4

    if-ne v4, v1, :cond_1

    invoke-virtual {v3}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-static {v2}, Ltz;->i1(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v2

    const-string v3, "single(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v2}, LyW1;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-static {v2, p1}, LAj1;->s(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    move-result-object v4

    invoke-interface {p1, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lkt;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {p1, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lkt;

    invoke-static {v5, v7}, LAj1;->k(Lkt;Lkt;)Z

    move-result v7

    if-nez v7, :cond_2

    invoke-virtual {v3, v6}, LyW1;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    invoke-virtual {v3}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_4

    invoke-virtual {p0, v3}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    :cond_4
    invoke-virtual {p0, v4}, LyW1;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_5
    return-object p0
.end method

.method public static g(LjW1;Ljava/util/List;LLC;)V
    .locals 5

    move-object v0, p1

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_3

    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LP7;

    invoke-virtual {p0, v2}, LjW1;->c(LP7;)I

    move-result v2

    invoke-virtual {p0, v2}, LjW1;->r(I)I

    move-result v3

    iget-object v4, p0, LjW1;->b:[I

    invoke-virtual {p0, v3, v4}, LjW1;->N(I[I)I

    move-result v3

    iget-object v4, p0, LjW1;->b:[I

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {p0, v2}, LjW1;->r(I)I

    move-result v2

    invoke-virtual {p0, v2, v4}, LjW1;->g(I[I)I

    move-result v2

    if-ge v3, v2, :cond_0

    invoke-virtual {p0, v3}, LjW1;->h(I)I

    move-result v2

    iget-object v3, p0, LjW1;->c:[Ljava/lang/Object;

    aget-object v2, v3, v2

    goto :goto_1

    :cond_0
    sget-object v2, LWB;->a:LZ81;

    :goto_1
    instance-of v3, v2, LND1;

    if-eqz v3, :cond_1

    check-cast v2, LND1;

    goto :goto_2

    :cond_1
    const/4 v2, 0x0

    :goto_2
    if-eqz v2, :cond_2

    iput-object p2, v2, LND1;->a:LLC;

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    return-void
.end method

.method public static final g0(LlU0;Z)V
    .locals 4

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LS92;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v1

    invoke-static {v0, v1}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v1

    if-eqz v1, :cond_0

    new-instance v2, LKd1;

    iget v0, v0, LS92;->b:I

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p0

    const/4 v3, 0x0

    invoke-direct {v2, v0, p0, v3, p1}, LKd1;-><init>(IIIZ)V

    invoke-interface {v1, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_0
    return-void
.end method

.method public static final h(LKU1;LAx;I)LjU;
    .locals 5

    const/4 v0, 0x0

    if-eqz p1, :cond_4

    invoke-static {p1}, LX10;->f(LlM;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p1}, LAx;->i()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    add-int/2addr v1, p2

    invoke-interface {p1}, LAx;->r()Z

    move-result v2

    if-nez v2, :cond_2

    invoke-virtual {p0}, LtI0;->l0()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-eq v1, v2, :cond_1

    invoke-static {p1}, LGR;->n(LlM;)Z

    move-result v1

    :cond_1
    new-instance v1, LjU;

    invoke-virtual {p0}, LtI0;->l0()Ljava/util/List;

    move-result-object v2

    invoke-virtual {p0}, LtI0;->l0()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p0

    invoke-interface {v2, p2, p0}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object p0

    invoke-direct {v1, p1, p0, v0}, LjU;-><init>(LAx;Ljava/util/List;LjU;)V

    return-object v1

    :cond_2
    invoke-virtual {p0}, LtI0;->l0()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2, p2, v1}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object p2

    new-instance v2, LjU;

    invoke-interface {p1}, LlM;->f()LlM;

    move-result-object v3

    instance-of v4, v3, LAx;

    if-eqz v4, :cond_3

    move-object v0, v3

    check-cast v0, LAx;

    :cond_3
    invoke-static {p0, v0, v1}, LGa2;->h(LKU1;LAx;I)LjU;

    move-result-object p0

    invoke-direct {v2, p1, p2, p0}, LjU;-><init>(LAx;Ljava/util/List;LjU;)V

    return-object v2

    :cond_4
    :goto_0
    return-object v0
.end method

.method public static final h0(Landroid/view/View;Ljava/lang/Integer;)V
    .locals 2

    const-string v0, "view"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v0, v0, LjC;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {}, LZI;->u()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-static {p0}, LGa2;->x(Landroid/view/View;)Lvl;

    move-result-object p0

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    :cond_2
    iget p1, p0, Lvl;->h:I

    if-eq p1, v1, :cond_3

    iput v1, p0, Lvl;->h:I

    iget-object p1, p0, Lvl;->l:Landroid/graphics/Paint;

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual {p0}, Lvl;->invalidateSelf()V

    :cond_3
    :goto_0
    return-void

    :cond_4
    invoke-static {p0}, LGa2;->z(Landroid/view/View;)LAs;

    move-result-object p0

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    :cond_5
    iput v1, p0, LAs;->v:I

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method

.method public static final i0(LTC1;Ljava/util/ArrayList;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, LZI;->u()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p0}, LGa2;->x(Landroid/view/View;)Lvl;

    move-result-object p0

    iget-object v0, p0, Lvl;->k:Ljava/util/List;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iput-object p1, p0, Lvl;->k:Ljava/util/List;

    invoke-virtual {p0}, Lvl;->invalidateSelf()V

    :cond_0
    return-void

    :cond_1
    invoke-static {p0}, LGa2;->z(Landroid/view/View;)LAs;

    move-result-object p0

    iput-object p1, p0, LAs;->w:Ljava/util/List;

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method

.method public static final j0(Landroid/view/View;LcT0;Ljava/lang/Integer;)V
    .locals 4

    const-string v0, "view"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "edge"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, LZI;->u()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    invoke-static {p0}, LGa2;->y(Landroid/view/View;)Lxp;

    move-result-object p0

    iget-object v0, p0, Lxp;->f:[Ljava/lang/Integer;

    if-nez v0, :cond_0

    invoke-static {}, LcT0;->values()[LcT0;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [Ljava/lang/Integer;

    :cond_0
    iput-object v0, p0, Lxp;->f:[Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aput-object p2, v0, p1

    iput-boolean v1, p0, Lxp;->m:Z

    invoke-virtual {p0}, Lxp;->invalidateSelf()V

    return-void

    :cond_1
    invoke-static {p0}, LGa2;->z(Landroid/view/View;)LAs;

    move-result-object p0

    invoke-virtual {p1}, LcT0;->a()I

    move-result p1

    const/high16 v0, 0x7fc00000    # Float.NaN

    if-nez p2, :cond_2

    move v2, v0

    goto :goto_0

    :cond_2
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    const v3, 0xffffff

    and-int/2addr v2, v3

    int-to-float v2, v2

    :goto_0
    if-nez p2, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    ushr-int/lit8 p2, p2, 0x18

    int-to-float v0, p2

    :goto_1
    iget-object p2, p0, LAs;->b:LOX1;

    if-nez p2, :cond_4

    new-instance p2, LOX1;

    const/4 v3, 0x0

    invoke-direct {p2, v3}, LOX1;-><init>(F)V

    iput-object p2, p0, LAs;->b:LOX1;

    :cond_4
    iget-object p2, p0, LAs;->b:LOX1;

    iget-object p2, p2, LOX1;->b:[F

    aget p2, p2, p1

    invoke-static {p2, v2}, LLV1;->u(FF)Z

    move-result p2

    if-nez p2, :cond_5

    iget-object p2, p0, LAs;->b:LOX1;

    invoke-virtual {p2, v2, p1}, LOX1;->b(FI)V

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    :cond_5
    iget-object p2, p0, LAs;->c:LOX1;

    if-nez p2, :cond_6

    new-instance p2, LOX1;

    const/high16 v2, 0x437f0000    # 255.0f

    invoke-direct {p2, v2}, LOX1;-><init>(F)V

    iput-object p2, p0, LAs;->c:LOX1;

    :cond_6
    iget-object p2, p0, LAs;->c:LOX1;

    iget-object p2, p2, LOX1;->b:[F

    aget p2, p2, p1

    invoke-static {p2, v0}, LLV1;->u(FF)Z

    move-result p2

    if-nez p2, :cond_7

    iget-object p2, p0, LAs;->c:LOX1;

    invoke-virtual {p2, v0, p1}, LOX1;->b(FI)V

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    :cond_7
    iput-boolean v1, p0, LAs;->t:Z

    return-void
.end method

.method public static k(Ljava/lang/Boolean;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0
.end method

.method public static final k0(Landroid/view/View;LDp;LhN0;)V
    .locals 3

    const-string v0, "view"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "corner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LGa2;->A(Landroid/view/View;)LjC;

    move-result-object v0

    iget-object v1, v0, LjC;->f:Lxp;

    iget-object v2, v0, LjC;->k:LEp;

    if-nez v2, :cond_0

    new-instance v2, LEp;

    invoke-direct {v2}, LEp;-><init>()V

    :cond_0
    iput-object v2, v0, LjC;->k:LEp;

    invoke-virtual {v2, p1, p2}, LEp;->e(LDp;LhN0;)V

    invoke-static {}, LZI;->u()Z

    move-result v2

    if-eqz v2, :cond_5

    instance-of p1, p0, Landroid/widget/ImageView;

    if-eqz p1, :cond_1

    invoke-static {p0}, LGa2;->x(Landroid/view/View;)Lvl;

    :cond_1
    iget-object p0, v0, LjC;->e:Lvl;

    if-eqz p0, :cond_2

    iget-object p1, v0, LjC;->k:LEp;

    iput-object p1, p0, Lvl;->b:LEp;

    :cond_2
    if-eqz v1, :cond_3

    iget-object p1, v0, LjC;->k:LEp;

    iput-object p1, v1, Lxp;->c:LEp;

    :cond_3
    if-eqz p0, :cond_4

    invoke-virtual {p0}, Lvl;->invalidateSelf()V

    :cond_4
    if-eqz v1, :cond_6

    invoke-virtual {v1}, Lxp;->invalidateSelf()V

    goto :goto_0

    :cond_5
    invoke-static {p0}, LGa2;->z(Landroid/view/View;)LAs;

    move-result-object p0

    iget-object v1, p0, LAs;->y:LEp;

    invoke-virtual {v1, p1}, LEp;->b(LDp;)LhN0;

    move-result-object v2

    invoke-static {p2, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    invoke-virtual {v1, p1, p2}, LEp;->e(LDp;LhN0;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, LAs;->t:Z

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    :cond_6
    :goto_0
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p1, 0x1c

    if-lt p0, p1, :cond_9

    iget-object p0, v0, LjC;->c:Ljava/util/List;

    check-cast p0, Ljava/lang/Iterable;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_7
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_8

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    instance-of v1, p2, LLh1;

    if-eqz v1, :cond_7

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_8
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_9

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LLh1;

    iget-object p2, v0, LjC;->k:LEp;

    iput-object p2, p1, LLh1;->f:LEp;

    goto :goto_2

    :cond_9
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p1, 0x1d

    if-lt p0, p1, :cond_c

    iget-object p0, v0, LjC;->h:Ljava/util/List;

    check-cast p0, Ljava/lang/Iterable;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_a
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_b

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    instance-of v1, p2, LPw0;

    if-eqz v1, :cond_a

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_b
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_c

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LPw0;

    iget-object p2, v0, LjC;->k:LEp;

    iput-object p2, p1, LPw0;->h:LEp;

    goto :goto_4

    :cond_c
    iget-object p0, v0, LjC;->i:Lwh1;

    if-eqz p0, :cond_d

    iget-object p1, v0, LjC;->k:LEp;

    iput-object p1, p0, Lwh1;->b:LEp;

    :cond_d
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method

.method public static l(ZLjava/lang/String;)V
    .locals 0

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final l0(Landroid/view/View;LGp;)V
    .locals 3

    const-string v0, "view"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, LZI;->u()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, LGa2;->y(Landroid/view/View;)Lxp;

    move-result-object p0

    iget-object v0, p0, Lxp;->e:Lwp;

    sget-object v1, Lxp;->z:[LqF0;

    const/4 v2, 0x0

    aget-object v1, v1, v2

    invoke-virtual {v0, p0, v1, p1}, Ljd1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-static {p0}, LGa2;->z(Landroid/view/View;)LAs;

    move-result-object p0

    iget-object v0, p0, LAs;->d:LGp;

    if-eq v0, p1, :cond_1

    iput-object p1, p0, LAs;->d:LGp;

    const/4 p1, 0x1

    iput-boolean p1, p0, LAs;->t:Z

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    :cond_1
    return-void
.end method

.method public static varargs m(ZLjava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-static {p1, p2}, LGa2;->D(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final m0(Landroid/view/View;LcT0;Ljava/lang/Float;)V
    .locals 12

    const-string v0, "view"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "edge"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LGa2;->A(Landroid/view/View;)LjC;

    move-result-object v0

    iget-object v1, v0, LjC;->f:Lxp;

    iget-object v2, v0, LjC;->j:Lsr2;

    const/16 v3, 0x8

    if-nez v2, :cond_0

    new-instance v2, Lsr2;

    invoke-direct {v2, v3}, Lsr2;-><init>(I)V

    :cond_0
    iput-object v2, v0, LjC;->j:Lsr2;

    iget-object v2, v2, Lsr2;->b:Ljava/lang/Object;

    check-cast v2, [Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    aput-object p2, v2, v4

    invoke-static {}, LZI;->u()Z

    move-result v2

    const/4 v4, 0x5

    const/4 v5, 0x4

    const/4 v6, 0x3

    const/4 v7, 0x2

    const/4 v8, 0x1

    if-eqz v2, :cond_9

    invoke-static {p0}, LGa2;->y(Landroid/view/View;)Lxp;

    move-result-object p0

    invoke-virtual {p1}, LcT0;->a()I

    move-result v2

    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result v9

    invoke-static {v9}, Lth0;->X(F)F

    move-result v9

    iget-object v10, p0, Lxp;->b:LOX1;

    if-eqz v10, :cond_1

    iget-object v11, v10, LOX1;->b:[F

    aget v11, v11, v2

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    goto :goto_0

    :cond_1
    const/4 v11, 0x0

    :goto_0
    if-nez v11, :cond_2

    const/4 v11, 0x0

    goto :goto_1

    :cond_2
    invoke-virtual {v11}, Ljava/lang/Float;->floatValue()F

    move-result v11

    invoke-static {v11, v9}, LLV1;->u(FF)Z

    move-result v11

    :goto_1
    if-nez v11, :cond_5

    if-eqz v10, :cond_3

    invoke-virtual {v10, v9, v2}, LOX1;->b(FI)V

    :cond_3
    if-eqz v2, :cond_4

    if-eq v2, v8, :cond_4

    if-eq v2, v7, :cond_4

    if-eq v2, v6, :cond_4

    if-eq v2, v5, :cond_4

    if-eq v2, v4, :cond_4

    if-eq v2, v3, :cond_4

    goto :goto_2

    :cond_4
    iput-boolean v8, p0, Lxp;->m:Z

    :goto_2
    invoke-virtual {p0}, Lxp;->invalidateSelf()V

    :cond_5
    iget-object p0, v0, LjC;->e:Lvl;

    if-eqz p0, :cond_6

    iget-object v2, v0, LjC;->j:Lsr2;

    iput-object v2, p0, Lvl;->c:Lsr2;

    :cond_6
    if-eqz v1, :cond_7

    iget-object v2, v0, LjC;->j:Lsr2;

    iput-object v2, v1, Lxp;->d:Lsr2;

    :cond_7
    if-eqz p0, :cond_8

    invoke-virtual {p0}, Lvl;->invalidateSelf()V

    :cond_8
    if-eqz v1, :cond_c

    invoke-virtual {v1}, Lxp;->invalidateSelf()V

    goto :goto_4

    :cond_9
    invoke-static {p0}, LGa2;->z(Landroid/view/View;)LAs;

    move-result-object p0

    invoke-virtual {p1}, LcT0;->a()I

    move-result v1

    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    invoke-static {v2}, Lth0;->X(F)F

    move-result v2

    iget-object v9, p0, LAs;->a:LOX1;

    if-nez v9, :cond_a

    new-instance v9, LOX1;

    const/16 v10, 0xc

    new-array v10, v10, [F

    fill-array-data v10, :array_0

    const/4 v11, 0x0

    invoke-direct {v9, v10, v11}, LOX1;-><init>([FF)V

    iput-object v9, p0, LAs;->a:LOX1;

    :cond_a
    iget-object v9, p0, LAs;->a:LOX1;

    iget-object v9, v9, LOX1;->b:[F

    aget v9, v9, v1

    invoke-static {v9, v2}, LLV1;->u(FF)Z

    move-result v9

    if-nez v9, :cond_c

    iget-object v9, p0, LAs;->a:LOX1;

    invoke-virtual {v9, v2, v1}, LOX1;->b(FI)V

    if-eqz v1, :cond_b

    if-eq v1, v8, :cond_b

    if-eq v1, v7, :cond_b

    if-eq v1, v6, :cond_b

    if-eq v1, v5, :cond_b

    if-eq v1, v4, :cond_b

    if-eq v1, v3, :cond_b

    goto :goto_3

    :cond_b
    iput-boolean v8, p0, LAs;->t:Z

    :goto_3
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    :cond_c
    :goto_4
    iget-object p0, v0, LjC;->j:Lsr2;

    if-nez p0, :cond_d

    new-instance p0, Lsr2;

    invoke-direct {p0, v3}, Lsr2;-><init>(I)V

    :cond_d
    iput-object p0, v0, LjC;->j:Lsr2;

    iget-object p0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast p0, [Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aput-object p2, p0, p1

    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p1, 0x1d

    if-lt p0, p1, :cond_10

    iget-object p0, v0, LjC;->h:Ljava/util/List;

    check-cast p0, Ljava/lang/Iterable;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_e
    :goto_5
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_f

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    instance-of v1, p2, LPw0;

    if-eqz v1, :cond_e

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_f
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_6
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_10

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LPw0;

    iget-object p2, v0, LjC;->j:Lsr2;

    iput-object p2, p1, LPw0;->g:Lsr2;

    goto :goto_6

    :cond_10
    return-void

    :array_0
    .array-data 4
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
    .end array-data
.end method

.method public static n(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final n0(Landroid/view/View;Ljava/util/List;)V
    .locals 21

    move-object/from16 v0, p0

    const-string v1, "view"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lbp2;->b(Landroid/view/View;)I

    move-result v1

    const/4 v2, 0x2

    if-eq v1, v2, :cond_0

    return-void

    :cond_0
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-static {v0}, LGa2;->A(Landroid/view/View;)LjC;

    move-result-object v1

    iget-object v2, v1, LjC;->j:Lsr2;

    iget-object v1, v1, LjC;->k:LEp;

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_7

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lgq;

    iget v15, v4, Lgq;->a:F

    iget v5, v4, Lgq;->b:F

    iget-object v7, v4, Lgq;->c:Ljava/lang/Integer;

    if-eqz v7, :cond_1

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    :goto_1
    move v14, v7

    goto :goto_2

    :cond_1
    const/high16 v7, -0x1000000

    goto :goto_1

    :goto_2
    iget-object v7, v4, Lgq;->d:Ljava/lang/Float;

    const/4 v8, 0x0

    if-eqz v7, :cond_2

    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v7

    move/from16 v17, v7

    goto :goto_3

    :cond_2
    move/from16 v17, v8

    :goto_3
    iget-object v7, v4, Lgq;->e:Ljava/lang/Float;

    if-eqz v7, :cond_3

    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v8

    :cond_3
    move/from16 v18, v8

    iget-object v4, v4, Lgq;->f:Ljava/lang/Boolean;

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    goto :goto_4

    :cond_4
    const/4 v4, 0x0

    :goto_4
    const-string v7, "getContext(...)"

    if-eqz v4, :cond_6

    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v9, 0x1d

    if-lt v8, v9, :cond_6

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v13

    invoke-static {v13, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v12, LPw0;

    move-object/from16 v20, v1

    move-object/from16 v19, v2

    move/from16 v16, v5

    invoke-direct/range {v12 .. v20}, LPw0;-><init>(Landroid/content/Context;IFFFFLsr2;LEp;)V

    move-object/from16 v1, v19

    move-object/from16 v19, v20

    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5
    :goto_5
    move-object v2, v1

    move-object/from16 v1, v19

    goto :goto_0

    :cond_6
    move-object/from16 v19, v1

    move-object v1, v2

    move/from16 v16, v5

    if-nez v4, :cond_5

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1c

    if-lt v2, v4, :cond_5

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v13

    invoke-static {v13, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v12, LLh1;

    invoke-direct/range {v12 .. v19}, LLh1;-><init>(Landroid/content/Context;IFFFFLEp;)V

    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_7
    invoke-static {v0}, LGa2;->A(Landroid/view/View;)LjC;

    move-result-object v1

    new-instance v3, LjC;

    iget-object v4, v1, LjC;->a:Landroid/content/Context;

    iget-object v5, v1, LjC;->b:Landroid/graphics/drawable/Drawable;

    iget-object v7, v1, LjC;->d:LAs;

    iget-object v8, v1, LjC;->e:Lvl;

    iget-object v9, v1, LjC;->f:Lxp;

    iget-object v10, v1, LjC;->g:Landroid/graphics/drawable/Drawable;

    iget-object v12, v1, LjC;->i:Lwh1;

    iget-object v13, v1, LjC;->j:Lsr2;

    iget-object v14, v1, LjC;->k:LEp;

    invoke-direct/range {v3 .. v14}, LjC;-><init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Ljava/util/List;LAs;Lvl;Lxp;Landroid/graphics/drawable/Drawable;Ljava/util/List;Lwh1;Lsr2;LEp;)V

    invoke-virtual {v0, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public static o(Z)V
    .locals 0

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    throw p0
.end method

.method public static final o0(LTC1;Landroid/graphics/drawable/Drawable;)V
    .locals 25

    move-object/from16 v0, p0

    const-string v1, "view"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, LZI;->u()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {v0}, LGa2;->A(Landroid/view/View;)LjC;

    move-result-object v0

    new-instance v1, LjC;

    iget-object v2, v0, LjC;->a:Landroid/content/Context;

    iget-object v3, v0, LjC;->b:Landroid/graphics/drawable/Drawable;

    iget-object v4, v0, LjC;->c:Ljava/util/List;

    iget-object v5, v0, LjC;->d:LAs;

    iget-object v6, v0, LjC;->e:Lvl;

    iget-object v7, v0, LjC;->f:Lxp;

    iget-object v9, v0, LjC;->h:Ljava/util/List;

    iget-object v10, v0, LjC;->i:Lwh1;

    iget-object v11, v0, LjC;->j:Lsr2;

    iget-object v12, v0, LjC;->k:LEp;

    move-object/from16 v8, p1

    invoke-direct/range {v1 .. v12}, LjC;-><init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Ljava/util/List;LAs;Lvl;Lxp;Landroid/graphics/drawable/Drawable;Ljava/util/List;Lwh1;Lsr2;LEp;)V

    return-void

    :cond_0
    invoke-static {v0}, LGa2;->A(Landroid/view/View;)LjC;

    move-result-object v1

    new-instance v13, LjC;

    iget-object v14, v1, LjC;->a:Landroid/content/Context;

    iget-object v15, v1, LjC;->b:Landroid/graphics/drawable/Drawable;

    iget-object v2, v1, LjC;->c:Ljava/util/List;

    iget-object v3, v1, LjC;->d:LAs;

    iget-object v4, v1, LjC;->e:Lvl;

    iget-object v5, v1, LjC;->f:Lxp;

    iget-object v6, v1, LjC;->h:Ljava/util/List;

    iget-object v7, v1, LjC;->i:Lwh1;

    iget-object v8, v1, LjC;->j:Lsr2;

    iget-object v1, v1, LjC;->k:LEp;

    move-object/from16 v20, p1

    move-object/from16 v24, v1

    move-object/from16 v16, v2

    move-object/from16 v17, v3

    move-object/from16 v18, v4

    move-object/from16 v19, v5

    move-object/from16 v21, v6

    move-object/from16 v22, v7

    move-object/from16 v23, v8

    invoke-direct/range {v13 .. v24}, LjC;-><init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Ljava/util/List;LAs;Lvl;Lxp;Landroid/graphics/drawable/Drawable;Ljava/util/List;Lwh1;Lsr2;LEp;)V

    invoke-virtual {v0, v13}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public static final p(Landroid/view/View;Landroid/graphics/Canvas;)V
    .locals 14

    const-string v0, "canvas"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, LZI;->u()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_18

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {p0, v0}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    invoke-static {p0}, LGa2;->F(Landroid/view/View;)LjC;

    move-result-object v2

    if-nez v2, :cond_0

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->clipRect(Landroid/graphics/Rect;)Z

    return-void

    :cond_0
    new-instance v3, Landroid/graphics/RectF;

    invoke-direct {v3}, Landroid/graphics/RectF;-><init>()V

    iget-object v4, v2, LjC;->j:Lsr2;

    const-string v5, "getContext(...)"

    if-eqz v4, :cond_1

    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    move-result v6

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v7

    invoke-static {v7, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4, v6, v7}, Lsr2;->V(ILandroid/content/Context;)Landroid/graphics/RectF;

    move-result-object v4

    goto :goto_0

    :cond_1
    move-object v4, v1

    :goto_0
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v6

    iget v6, v6, Landroid/graphics/Rect;->left:I

    int-to-float v6, v6

    const/4 v7, 0x0

    if-eqz v4, :cond_2

    iget v8, v4, Landroid/graphics/RectF;->left:F

    invoke-static {v8}, Lth0;->X(F)F

    move-result v8

    goto :goto_1

    :cond_2
    move v8, v7

    :goto_1
    add-float/2addr v6, v8

    iput v6, v3, Landroid/graphics/RectF;->left:F

    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v6

    iget v6, v6, Landroid/graphics/Rect;->top:I

    int-to-float v6, v6

    if-eqz v4, :cond_3

    iget v8, v4, Landroid/graphics/RectF;->top:F

    invoke-static {v8}, Lth0;->X(F)F

    move-result v8

    goto :goto_2

    :cond_3
    move v8, v7

    :goto_2
    add-float/2addr v6, v8

    iput v6, v3, Landroid/graphics/RectF;->top:F

    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v6

    iget v6, v6, Landroid/graphics/Rect;->right:I

    int-to-float v6, v6

    if-eqz v4, :cond_4

    iget v8, v4, Landroid/graphics/RectF;->right:F

    invoke-static {v8}, Lth0;->X(F)F

    move-result v8

    goto :goto_3

    :cond_4
    move v8, v7

    :goto_3
    sub-float/2addr v6, v8

    iput v6, v3, Landroid/graphics/RectF;->right:F

    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v6

    iget v6, v6, Landroid/graphics/Rect;->bottom:I

    int-to-float v6, v6

    if-eqz v4, :cond_5

    iget v7, v4, Landroid/graphics/RectF;->bottom:F

    invoke-static {v7}, Lth0;->X(F)F

    move-result v7

    :cond_5
    sub-float/2addr v6, v7

    iput v6, v3, Landroid/graphics/RectF;->bottom:F

    iget-object v6, v2, LjC;->k:LEp;

    if-eqz v6, :cond_17

    invoke-virtual {v6}, LEp;->c()Z

    move-result v6

    const/4 v7, 0x1

    if-ne v6, v7, :cond_17

    iget-object v6, v2, LjC;->k:LEp;

    if-eqz v6, :cond_6

    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    move-result v8

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v5

    invoke-virtual {v5}, Landroid/graphics/Rect;->width()I

    move-result v5

    int-to-float v5, v5

    invoke-static {v5}, Lth0;->W(F)F

    move-result v5

    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v2

    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    move-result v2

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    invoke-virtual {v6, v8, p0, v5, v2}, LEp;->d(ILandroid/content/Context;FF)LXC;

    move-result-object p0

    goto :goto_4

    :cond_6
    move-object p0, v1

    :goto_4
    new-instance v2, Landroid/graphics/Path;

    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    if-eqz p0, :cond_7

    iget-object v5, p0, LXC;->a:LAG;

    iget v5, v5, LAG;->a:F

    invoke-static {v5}, Lth0;->X(F)F

    move-result v5

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    goto :goto_5

    :cond_7
    move-object v5, v1

    :goto_5
    if-eqz v4, :cond_8

    iget v6, v4, Landroid/graphics/RectF;->left:F

    invoke-static {v6}, Lth0;->X(F)F

    move-result v6

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    goto :goto_6

    :cond_8
    move-object v6, v1

    :goto_6
    invoke-static {v5, v6}, LGa2;->K(Ljava/lang/Float;Ljava/lang/Float;)F

    move-result v5

    if-eqz p0, :cond_9

    iget-object v6, p0, LXC;->a:LAG;

    iget v6, v6, LAG;->b:F

    invoke-static {v6}, Lth0;->X(F)F

    move-result v6

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    goto :goto_7

    :cond_9
    move-object v6, v1

    :goto_7
    if-eqz v4, :cond_a

    iget v8, v4, Landroid/graphics/RectF;->top:F

    invoke-static {v8}, Lth0;->X(F)F

    move-result v8

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    goto :goto_8

    :cond_a
    move-object v8, v1

    :goto_8
    invoke-static {v6, v8}, LGa2;->K(Ljava/lang/Float;Ljava/lang/Float;)F

    move-result v6

    if-eqz p0, :cond_b

    iget-object v8, p0, LXC;->b:LAG;

    iget v8, v8, LAG;->a:F

    invoke-static {v8}, Lth0;->X(F)F

    move-result v8

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    goto :goto_9

    :cond_b
    move-object v8, v1

    :goto_9
    if-eqz v4, :cond_c

    iget v9, v4, Landroid/graphics/RectF;->right:F

    invoke-static {v9}, Lth0;->X(F)F

    move-result v9

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    goto :goto_a

    :cond_c
    move-object v9, v1

    :goto_a
    invoke-static {v8, v9}, LGa2;->K(Ljava/lang/Float;Ljava/lang/Float;)F

    move-result v8

    if-eqz p0, :cond_d

    iget-object v9, p0, LXC;->b:LAG;

    iget v9, v9, LAG;->b:F

    invoke-static {v9}, Lth0;->X(F)F

    move-result v9

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    goto :goto_b

    :cond_d
    move-object v9, v1

    :goto_b
    if-eqz v4, :cond_e

    iget v10, v4, Landroid/graphics/RectF;->top:F

    invoke-static {v10}, Lth0;->X(F)F

    move-result v10

    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    goto :goto_c

    :cond_e
    move-object v10, v1

    :goto_c
    invoke-static {v9, v10}, LGa2;->K(Ljava/lang/Float;Ljava/lang/Float;)F

    move-result v9

    if-eqz p0, :cond_f

    iget-object v10, p0, LXC;->d:LAG;

    iget v10, v10, LAG;->a:F

    invoke-static {v10}, Lth0;->X(F)F

    move-result v10

    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    goto :goto_d

    :cond_f
    move-object v10, v1

    :goto_d
    if-eqz v4, :cond_10

    iget v11, v4, Landroid/graphics/RectF;->right:F

    invoke-static {v11}, Lth0;->X(F)F

    move-result v11

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    goto :goto_e

    :cond_10
    move-object v11, v1

    :goto_e
    invoke-static {v10, v11}, LGa2;->K(Ljava/lang/Float;Ljava/lang/Float;)F

    move-result v10

    if-eqz p0, :cond_11

    iget-object v11, p0, LXC;->d:LAG;

    iget v11, v11, LAG;->b:F

    invoke-static {v11}, Lth0;->X(F)F

    move-result v11

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    goto :goto_f

    :cond_11
    move-object v11, v1

    :goto_f
    if-eqz v4, :cond_12

    iget v12, v4, Landroid/graphics/RectF;->bottom:F

    invoke-static {v12}, Lth0;->X(F)F

    move-result v12

    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    goto :goto_10

    :cond_12
    move-object v12, v1

    :goto_10
    invoke-static {v11, v12}, LGa2;->K(Ljava/lang/Float;Ljava/lang/Float;)F

    move-result v11

    if-eqz p0, :cond_13

    iget-object v12, p0, LXC;->c:LAG;

    iget v12, v12, LAG;->a:F

    invoke-static {v12}, Lth0;->X(F)F

    move-result v12

    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    goto :goto_11

    :cond_13
    move-object v12, v1

    :goto_11
    if-eqz v4, :cond_14

    iget v13, v4, Landroid/graphics/RectF;->left:F

    invoke-static {v13}, Lth0;->X(F)F

    move-result v13

    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v13

    goto :goto_12

    :cond_14
    move-object v13, v1

    :goto_12
    invoke-static {v12, v13}, LGa2;->K(Ljava/lang/Float;Ljava/lang/Float;)F

    move-result v12

    if-eqz p0, :cond_15

    iget-object p0, p0, LXC;->c:LAG;

    iget p0, p0, LAG;->b:F

    invoke-static {p0}, Lth0;->X(F)F

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    goto :goto_13

    :cond_15
    move-object p0, v1

    :goto_13
    if-eqz v4, :cond_16

    iget v1, v4, Landroid/graphics/RectF;->bottom:F

    invoke-static {v1}, Lth0;->X(F)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    :cond_16
    invoke-static {p0, v1}, LGa2;->K(Ljava/lang/Float;Ljava/lang/Float;)F

    move-result p0

    const/16 v1, 0x8

    new-array v1, v1, [F

    const/4 v4, 0x0

    aput v5, v1, v4

    aput v6, v1, v7

    const/4 v4, 0x2

    aput v8, v1, v4

    const/4 v4, 0x3

    aput v9, v1, v4

    const/4 v4, 0x4

    aput v10, v1, v4

    const/4 v4, 0x5

    aput v11, v1, v4

    const/4 v4, 0x6

    aput v12, v1, v4

    const/4 v4, 0x7

    aput p0, v1, v4

    sget-object p0, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v2, v3, v1, p0}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    iget p0, v0, Landroid/graphics/Rect;->left:I

    int-to-float p0, p0

    iget v0, v0, Landroid/graphics/Rect;->top:I

    int-to-float v0, v0

    invoke-virtual {v2, p0, v0}, Landroid/graphics/Path;->offset(FF)V

    invoke-virtual {p1, v2}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    return-void

    :cond_17
    iget p0, v0, Landroid/graphics/Rect;->left:I

    int-to-float p0, p0

    iget v0, v0, Landroid/graphics/Rect;->top:I

    int-to-float v0, v0

    invoke-virtual {v3, p0, v0}, Landroid/graphics/RectF;->offset(FF)V

    invoke-virtual {p1, v3}, Landroid/graphics/Canvas;->clipRect(Landroid/graphics/RectF;)Z

    return-void

    :cond_18
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {p0, v0}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    invoke-static {p0}, LGa2;->F(Landroid/view/View;)LjC;

    move-result-object p0

    if-eqz p0, :cond_19

    iget-object p0, p0, LjC;->d:LAs;

    goto :goto_14

    :cond_19
    move-object p0, v1

    :goto_14
    if-nez p0, :cond_1a

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->clipRect(Landroid/graphics/Rect;)Z

    return-void

    :cond_1a
    iget-object v2, p0, LAs;->y:LEp;

    invoke-virtual {v2}, LEp;->c()Z

    move-result v2

    if-eqz v2, :cond_1b

    invoke-virtual {p0}, LAs;->k()V

    new-instance v1, Landroid/graphics/Path;

    iget-object v2, p0, LAs;->e:Landroid/graphics/Path;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {v1, v2}, Landroid/graphics/Path;-><init>(Landroid/graphics/Path;)V

    :cond_1b
    if-eqz v1, :cond_1c

    iget p0, v0, Landroid/graphics/Rect;->left:I

    int-to-float p0, p0

    iget v0, v0, Landroid/graphics/Rect;->top:I

    int-to-float v0, v0

    invoke-virtual {v1, p0, v0}, Landroid/graphics/Path;->offset(FF)V

    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    return-void

    :cond_1c
    invoke-virtual {p0}, LAs;->e()Landroid/graphics/RectF;

    move-result-object v1

    new-instance v2, Landroid/graphics/RectF;

    iget v3, v1, Landroid/graphics/RectF;->left:F

    iget v4, v1, Landroid/graphics/RectF;->top:F

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v5

    invoke-virtual {v5}, Landroid/graphics/Rect;->width()I

    move-result v5

    int-to-float v5, v5

    iget v6, v1, Landroid/graphics/RectF;->right:F

    sub-float/2addr v5, v6

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object p0

    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    move-result p0

    int-to-float p0, p0

    iget v1, v1, Landroid/graphics/RectF;->bottom:F

    sub-float/2addr p0, v1

    invoke-direct {v2, v3, v4, v5, p0}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget p0, v0, Landroid/graphics/Rect;->left:I

    int-to-float p0, p0

    iget v0, v0, Landroid/graphics/Rect;->top:I

    int-to-float v0, v0

    invoke-virtual {v2, p0, v0}, Landroid/graphics/RectF;->offset(FF)V

    invoke-virtual {p1, v2}, Landroid/graphics/Canvas;->clipRect(Landroid/graphics/RectF;)Z

    return-void
.end method

.method public static final q(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    .locals 0

    if-eqz p0, :cond_1

    if-nez p1, :cond_0

    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    return-void

    :cond_0
    :try_start_0
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    invoke-static {p1, p0}, LC90;->h(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :cond_1
    return-void
.end method

.method public static final r(LAx;)Ljava/util/List;
    .locals 8

    invoke-interface {p0}, LAx;->i()Ljava/util/List;

    move-result-object v0

    const-string v1, "getDeclaredTypeParameters(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, LAx;->r()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-interface {p0}, LlM;->f()LlM;

    move-result-object v2

    instance-of v2, v2, Lkt;

    if-nez v2, :cond_0

    return-object v0

    :cond_0
    sget v2, LIR;->a:I

    sget-object v2, LHd;->E:LHd;

    invoke-static {p0, v2}, LuQ1;->m0(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)LpQ1;

    move-result-object v3

    const/4 v4, 0x1

    invoke-static {v3, v4}, LuQ1;->h0(LpQ1;I)LpQ1;

    move-result-object v3

    sget-object v5, LOF1;->u:LOF1;

    new-instance v6, LNX;

    invoke-direct {v6, v3, v5, v4}, LNX;-><init>(LpQ1;Lkotlin/jvm/functions/Function1;I)V

    sget-object v3, LOF1;->v:LOF1;

    invoke-static {v6, v3}, LuQ1;->i0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object v3

    sget-object v5, LOF1;->w:LOF1;

    new-instance v6, LU80;

    sget-object v7, LxQ1;->b:LxQ1;

    invoke-direct {v6, v3, v5, v7}, LU80;-><init>(LpQ1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    invoke-static {v6}, LuQ1;->r0(LpQ1;)Ljava/util/List;

    move-result-object v3

    invoke-static {p0, v2}, LuQ1;->m0(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)LpQ1;

    move-result-object v2

    invoke-static {v2, v4}, LuQ1;->h0(LpQ1;I)LpQ1;

    move-result-object v2

    invoke-interface {v2}, LpQ1;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    instance-of v6, v4, Ldx;

    if-eqz v6, :cond_1

    goto :goto_0

    :cond_2
    move-object v4, v5

    :goto_0
    check-cast v4, Ldx;

    if-eqz v4, :cond_3

    invoke-interface {v4}, Lzx;->o()Lig2;

    move-result-object v2

    if-eqz v2, :cond_3

    invoke-interface {v2}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v5

    :cond_3
    if-nez v5, :cond_4

    sget-object v5, Ls00;->a:Ls00;

    :cond_4
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {p0}, LAx;->i()Ljava/util/List;

    move-result-object p0

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :cond_5
    check-cast v3, Ljava/util/Collection;

    check-cast v5, Ljava/lang/Iterable;

    invoke-static {v5, v3}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LEg2;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v4

    new-instance v5, LGu;

    invoke-direct {v5, v3, p0, v4}, LGu;-><init>(LEg2;LAx;I)V

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_6
    check-cast v0, Ljava/util/Collection;

    invoke-static {v2, v0}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p0

    return-object p0
.end method

.method public static final r0(JJ)J
    .locals 7

    invoke-static {p0, p1}, Lv92;->f(J)I

    move-result v0

    invoke-static {p0, p1}, Lv92;->e(J)I

    move-result v1

    invoke-static {p2, p3}, Lv92;->f(J)I

    move-result v2

    invoke-static {p0, p1}, Lv92;->e(J)I

    move-result v3

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-ge v2, v3, :cond_0

    move v2, v5

    goto :goto_0

    :cond_0
    move v2, v4

    :goto_0
    invoke-static {p0, p1}, Lv92;->f(J)I

    move-result v3

    invoke-static {p2, p3}, Lv92;->e(J)I

    move-result v6

    if-ge v3, v6, :cond_1

    move v3, v5

    goto :goto_1

    :cond_1
    move v3, v4

    :goto_1
    and-int/2addr v2, v3

    if-eqz v2, :cond_9

    invoke-static {p2, p3}, Lv92;->f(J)I

    move-result v2

    invoke-static {p0, p1}, Lv92;->f(J)I

    move-result v3

    if-gt v2, v3, :cond_2

    move v2, v5

    goto :goto_2

    :cond_2
    move v2, v4

    :goto_2
    invoke-static {p0, p1}, Lv92;->e(J)I

    move-result v3

    invoke-static {p2, p3}, Lv92;->e(J)I

    move-result v6

    if-gt v3, v6, :cond_3

    move v3, v5

    goto :goto_3

    :cond_3
    move v3, v4

    :goto_3
    and-int/2addr v2, v3

    if-eqz v2, :cond_4

    invoke-static {p2, p3}, Lv92;->f(J)I

    move-result v0

    move v1, v0

    goto :goto_6

    :cond_4
    invoke-static {p0, p1}, Lv92;->f(J)I

    move-result v2

    invoke-static {p2, p3}, Lv92;->f(J)I

    move-result v3

    if-gt v2, v3, :cond_5

    move v2, v5

    goto :goto_4

    :cond_5
    move v2, v4

    :goto_4
    invoke-static {p2, p3}, Lv92;->e(J)I

    move-result v3

    invoke-static {p0, p1}, Lv92;->e(J)I

    move-result p0

    if-gt v3, p0, :cond_6

    move v4, v5

    :cond_6
    and-int p0, v2, v4

    if-eqz p0, :cond_7

    invoke-static {p2, p3}, Lv92;->d(J)I

    move-result p0

    :goto_5
    sub-int/2addr v1, p0

    goto :goto_6

    :cond_7
    invoke-static {p2, p3}, Lv92;->f(J)I

    move-result p0

    invoke-static {p2, p3}, Lv92;->e(J)I

    move-result p1

    if-ge v0, p1, :cond_8

    if-gt p0, v0, :cond_8

    invoke-static {p2, p3}, Lv92;->f(J)I

    move-result v0

    invoke-static {p2, p3}, Lv92;->d(J)I

    move-result p0

    goto :goto_5

    :cond_8
    invoke-static {p2, p3}, Lv92;->f(J)I

    move-result v1

    goto :goto_6

    :cond_9
    invoke-static {p2, p3}, Lv92;->f(J)I

    move-result p0

    if-le v1, p0, :cond_a

    invoke-static {p2, p3}, Lv92;->d(J)I

    move-result p0

    sub-int/2addr v0, p0

    invoke-static {p2, p3}, Lv92;->d(J)I

    move-result p0

    goto :goto_5

    :cond_a
    :goto_6
    invoke-static {v0, v1}, Lbv2;->g(II)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final s(LtI0;)I
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LtI0;->getAnnotations()LUd;

    move-result-object p0

    sget-object v0, LFZ1;->q:LRc0;

    invoke-interface {p0, v0}, LUd;->Q(LRc0;)LId;

    move-result-object p0

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return p0

    :cond_0
    invoke-interface {p0}, LId;->a()Ljava/util/Map;

    move-result-object p0

    sget-object v0, LGZ1;->e:Lo41;

    invoke-static {v0, p0}, LfW0;->h0(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LKD;

    const-string v0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue"

    invoke-static {p0, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, LIx0;

    iget-object p0, p0, LKD;->a:Ljava/lang/Object;

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result p0

    return p0
.end method

.method public static t(LPu1;)LBm2;
    .locals 2

    const-string v0, "table"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LPu1;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-nez v0, :cond_0

    sget-object p0, LBm2;->b:LBm2;

    return-object p0

    :cond_0
    new-instance v0, LBm2;

    iget-object p0, p0, LPu1;->b:Ljava/util/List;

    const-string v1, "getRequirementList(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, p0}, LBm2;-><init>(Ljava/util/List;)V

    return-object v0
.end method

.method public static final u(LhI0;LUd;LtI0;Ljava/util/List;Ljava/util/ArrayList;LtI0;Z)LKU1;
    .locals 9

    sget-object v0, LW81;->c:LTd;

    new-instance v1, Ljava/util/ArrayList;

    invoke-virtual {p4}, Ljava/util/ArrayList;->size()I

    move-result v2

    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result v3

    add-int/2addr v3, v2

    const/4 v2, 0x0

    const/4 v4, 0x1

    if-eqz p2, :cond_0

    move v5, v4

    goto :goto_0

    :cond_0
    move v5, v2

    :goto_0
    add-int/2addr v3, v5

    add-int/2addr v3, v4

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    move-object v3, p3

    check-cast v3, Ljava/lang/Iterable;

    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v3, v6}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LtI0;

    invoke-static {v6}, LUv2;->l(LtI0;)LIZ1;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    const/4 v3, 0x0

    if-eqz p2, :cond_2

    invoke-static {p2}, LUv2;->l(LtI0;)LIZ1;

    move-result-object v5

    goto :goto_2

    :cond_2
    move-object v5, v3

    :goto_2
    invoke-static {v1, v5}, Lbv2;->h(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    invoke-interface {p4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    move v6, v2

    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_4

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    add-int/lit8 v8, v6, 0x1

    if-ltz v6, :cond_3

    check-cast v7, LtI0;

    invoke-static {v7}, LUv2;->l(LtI0;)LIZ1;

    move-result-object v6

    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v6, v8

    goto :goto_3

    :cond_3
    invoke-static {}, LUv2;->p0()V

    throw v3

    :cond_4
    invoke-static {p5}, LUv2;->l(LtI0;)LIZ1;

    move-result-object p5

    invoke-virtual {v1, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p4}, Ljava/util/ArrayList;->size()I

    move-result p4

    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result p5

    add-int/2addr p5, p4

    if-nez p2, :cond_5

    move v4, v2

    :cond_5
    add-int/2addr p5, v4

    if-eqz p6, :cond_6

    invoke-virtual {p0, p5}, LhI0;->w(I)Ldx;

    move-result-object p4

    goto :goto_4

    :cond_6
    sget-object p4, LGZ1;->a:Lo41;

    new-instance p4, Ljava/lang/StringBuilder;

    const-string p6, "Function"

    invoke-direct {p4, p6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p4, p5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p0, p4}, LhI0;->k(Ljava/lang/String;)Ldx;

    move-result-object p4

    :goto_4
    if-eqz p2, :cond_9

    sget-object p2, LFZ1;->p:LRc0;

    invoke-interface {p1, p2}, LUd;->M(LRc0;)Z

    move-result p5

    if-eqz p5, :cond_7

    goto :goto_5

    :cond_7
    new-instance p5, Lsr;

    sget-object p6, Lt00;->a:Lt00;

    invoke-direct {p5, p0, p2, p6}, Lsr;-><init>(LhI0;LRc0;Ljava/util/Map;)V

    invoke-static {p1, p5}, Ltz;->e1(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_8

    move-object p1, v0

    goto :goto_5

    :cond_8
    new-instance p2, LWd;

    invoke-direct {p2, p1, v2}, LWd;-><init>(Ljava/util/List;I)V

    move-object p1, p2

    :cond_9
    :goto_5
    move-object p2, p3

    check-cast p2, Ljava/util/Collection;

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_c

    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result p2

    sget-object p3, LFZ1;->q:LRc0;

    invoke-interface {p1, p3}, LUd;->M(LRc0;)Z

    move-result p5

    if-eqz p5, :cond_a

    goto :goto_7

    :cond_a
    new-instance p5, Lsr;

    sget-object p6, LGZ1;->e:Lo41;

    new-instance v3, LIx0;

    invoke-direct {v3, p2}, LIx0;-><init>(I)V

    new-instance p2, Lkotlin/Pair;

    invoke-direct {p2, p6, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p2}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p2

    invoke-direct {p5, p0, p3, p2}, Lsr;-><init>(LhI0;LRc0;Ljava/util/Map;)V

    invoke-static {p1, p5}, Ltz;->e1(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object p0

    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_b

    goto :goto_6

    :cond_b
    new-instance v0, LWd;

    invoke-direct {v0, p0, v2}, LWd;-><init>(Ljava/util/List;I)V

    :goto_6
    move-object p1, v0

    :cond_c
    :goto_7
    invoke-static {p1}, Ls81;->k0(LUd;)Ldg2;

    move-result-object p0

    invoke-static {p0, p4, v1}, Lje0;->P(Ldg2;Ldx;Ljava/util/List;)LKU1;

    move-result-object p0

    return-object p0
.end method

.method public static v(Landroid/os/Bundle;Landroid/os/Bundle;)LxL1;
    .locals 3

    if-nez p0, :cond_0

    move-object p0, p1

    :cond_0
    if-nez p0, :cond_1

    new-instance p0, LxL1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance p1, LsN;

    sget-object v0, Lt00;->a:Lt00;

    invoke-direct {p1, v0}, LsN;-><init>(Ljava/util/Map;)V

    iput-object p1, p0, LxL1;->a:LsN;

    return-object p0

    :cond_1
    const-class p1, LxL1;

    invoke-virtual {p1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p0, p1}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    invoke-virtual {p0}, Landroid/os/BaseBundle;->size()I

    move-result p1

    new-instance v0, LGV0;

    invoke-direct {v0, p1}, LGV0;-><init>(I)V

    invoke-virtual {p0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    invoke-virtual {v0}, LGV0;->b()LGV0;

    move-result-object p0

    new-instance p1, LxL1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v0, LsN;

    invoke-direct {v0, p0}, LsN;-><init>(Ljava/util/Map;)V

    iput-object v0, p1, LxL1;->a:LsN;

    return-object p1
.end method

.method public static w(Ljava/io/File;)V
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Ljava/io/File;->getCanonicalFile()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    move-result v0

    if-eqz v0, :cond_1

    :goto_0
    return-void

    :cond_1
    new-instance v0, Ljava/io/IOException;

    const-string v1, "Unable to create parent directories of "

    invoke-static {p0, v1}, LxM;->d(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static x(Landroid/view/View;)Lvl;
    .locals 14

    invoke-static {p0}, LGa2;->A(Landroid/view/View;)LjC;

    move-result-object v0

    iget-object v1, v0, LjC;->e:Lvl;

    if-eqz v1, :cond_0

    return-object v1

    :cond_0
    new-instance v7, Lvl;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "getContext(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, LjC;->k:LEp;

    iget-object v3, v0, LjC;->j:Lsr2;

    invoke-direct {v7, v1, v2, v3}, Lvl;-><init>(Landroid/content/Context;LEp;Lsr2;)V

    new-instance v2, LjC;

    iget-object v3, v0, LjC;->a:Landroid/content/Context;

    iget-object v4, v0, LjC;->b:Landroid/graphics/drawable/Drawable;

    iget-object v5, v0, LjC;->c:Ljava/util/List;

    iget-object v6, v0, LjC;->d:LAs;

    iget-object v8, v0, LjC;->f:Lxp;

    iget-object v9, v0, LjC;->g:Landroid/graphics/drawable/Drawable;

    iget-object v10, v0, LjC;->h:Ljava/util/List;

    iget-object v11, v0, LjC;->i:Lwh1;

    iget-object v12, v0, LjC;->j:Lsr2;

    iget-object v13, v0, LjC;->k:LEp;

    invoke-direct/range {v2 .. v13}, LjC;-><init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Ljava/util/List;LAs;Lvl;Lxp;Landroid/graphics/drawable/Drawable;Ljava/util/List;Lwh1;Lsr2;LEp;)V

    invoke-virtual {p0, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    return-object v7
.end method

.method public static y(Landroid/view/View;)Lxp;
    .locals 17

    invoke-static/range {p0 .. p0}, LGa2;->A(Landroid/view/View;)LjC;

    move-result-object v0

    iget-object v1, v0, LjC;->f:Lxp;

    if-nez v1, :cond_0

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "getContext(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, LjC;->k:LEp;

    new-instance v3, LOX1;

    const/4 v4, 0x0

    invoke-direct {v3, v4}, LOX1;-><init>(F)V

    sget-object v4, LGp;->a:LW81;

    iget-object v4, v0, LjC;->j:Lsr2;

    new-instance v11, Lxp;

    invoke-direct {v11, v1, v3, v2, v4}, Lxp;-><init>(Landroid/content/Context;LOX1;LEp;Lsr2;)V

    new-instance v5, LjC;

    iget-object v6, v0, LjC;->a:Landroid/content/Context;

    iget-object v7, v0, LjC;->b:Landroid/graphics/drawable/Drawable;

    iget-object v8, v0, LjC;->c:Ljava/util/List;

    iget-object v9, v0, LjC;->d:LAs;

    iget-object v10, v0, LjC;->e:Lvl;

    iget-object v12, v0, LjC;->g:Landroid/graphics/drawable/Drawable;

    iget-object v13, v0, LjC;->h:Ljava/util/List;

    iget-object v14, v0, LjC;->i:Lwh1;

    iget-object v15, v0, LjC;->j:Lsr2;

    iget-object v0, v0, LjC;->k:LEp;

    move-object/from16 v16, v0

    invoke-direct/range {v5 .. v16}, LjC;-><init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Ljava/util/List;LAs;Lvl;Lxp;Landroid/graphics/drawable/Drawable;Ljava/util/List;Lwh1;Lsr2;LEp;)V

    move-object/from16 v0, p0

    invoke-virtual {v0, v5}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    return-object v11

    :cond_0
    return-object v1
.end method

.method public static z(Landroid/view/View;)LAs;
    .locals 14

    invoke-static {p0}, LGa2;->A(Landroid/view/View;)LjC;

    move-result-object v0

    iget-object v1, v0, LjC;->d:LAs;

    if-eqz v1, :cond_0

    return-object v1

    :cond_0
    new-instance v6, LAs;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v6, v1}, LAs;-><init>(Landroid/content/Context;)V

    new-instance v2, LjC;

    iget-object v3, v0, LjC;->a:Landroid/content/Context;

    iget-object v4, v0, LjC;->b:Landroid/graphics/drawable/Drawable;

    iget-object v5, v0, LjC;->c:Ljava/util/List;

    iget-object v7, v0, LjC;->e:Lvl;

    iget-object v8, v0, LjC;->f:Lxp;

    iget-object v9, v0, LjC;->g:Landroid/graphics/drawable/Drawable;

    iget-object v10, v0, LjC;->h:Ljava/util/List;

    iget-object v11, v0, LjC;->i:Lwh1;

    iget-object v12, v0, LjC;->j:Lsr2;

    iget-object v13, v0, LjC;->k:LEp;

    invoke-direct/range {v2 .. v13}, LjC;-><init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Ljava/util/List;LAs;Lvl;Lxp;Landroid/graphics/drawable/Drawable;Ljava/util/List;Lwh1;Lsr2;LEp;)V

    invoke-virtual {p0, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    return-object v6
.end method


# virtual methods
.method public abstract H()I
.end method

.method public abstract J()I
.end method

.method public abstract M()I
.end method

.method public abstract N()I
.end method

.method public abstract O(Landroid/view/View;)I
.end method

.method public abstract P(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)I
.end method

.method public abstract R()I
.end method

.method public abstract W(F)Z
.end method

.method public abstract Y(Landroid/view/View;)Z
.end method

.method public abstract a0(FF)Z
.end method

.method public abstract i(Landroid/view/ViewGroup$MarginLayoutParams;)I
.end method

.method public abstract j(I)F
.end method

.method public abstract p0(Landroid/view/View;F)Z
.end method

.method public abstract q0(Landroid/view/ViewGroup$MarginLayoutParams;II)V
.end method
