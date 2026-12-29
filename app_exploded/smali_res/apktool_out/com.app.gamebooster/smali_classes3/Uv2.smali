.class public abstract LUv2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LWL1;


# static fields
.field public static volatile a:Ljava/lang/Integer; = null

.field public static final b:LwB;

.field public static final c:[F

.field public static final d:[LAQ1;

.field public static final e:LQJ;

.field public static f:Z = true


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 4

    new-instance v0, LEg;

    const/16 v1, 0x1b

    invoke-direct {v0, v1}, LEg;-><init>(I)V

    new-instance v1, LwB;

    const/4 v2, 0x0

    const v3, -0x2db51752

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, LUv2;->b:LwB;

    const/16 v0, 0x8

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    sput-object v0, LUv2;->c:[F

    new-array v0, v2, [LAQ1;

    sput-object v0, LUv2;->d:[LAQ1;

    new-instance v0, LQJ;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LQJ;-><init>(I)V

    sput-object v0, LUv2;->e:LQJ;

    return-void

    :array_0
    .array-data 4
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data
.end method

.method public static A(JLjava/lang/String;Ljava/util/Locale;Ljava/util/Map;)Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "P:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p4, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_0

    invoke-static {p2, p3}, Ljava/time/format/DateTimeFormatter;->ofPattern(Ljava/lang/String;Ljava/util/Locale;)Ljava/time/format/DateTimeFormatter;

    move-result-object p2

    invoke-static {p3}, Ljava/time/format/DecimalStyle;->of(Ljava/util/Locale;)Ljava/time/format/DecimalStyle;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/time/format/DateTimeFormatter;->withDecimalStyle(Ljava/time/format/DecimalStyle;)Ljava/time/format/DateTimeFormatter;

    move-result-object v1

    invoke-interface {p4, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    const-string p2, "null cannot be cast to non-null type java.time.format.DateTimeFormatter"

    invoke-static {v1, p2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/time/format/DateTimeFormatter;

    invoke-static {p0, p1}, Ljava/time/Instant;->ofEpochMilli(J)Ljava/time/Instant;

    move-result-object p0

    sget-object p1, Lht;->d:Ljava/time/ZoneId;

    invoke-virtual {p0, p1}, Ljava/time/Instant;->atZone(Ljava/time/ZoneId;)Ljava/time/ZonedDateTime;

    move-result-object p0

    invoke-virtual {p0}, Ljava/time/ZonedDateTime;->toLocalDate()Ljava/time/LocalDate;

    move-result-object p0

    invoke-virtual {p0, v1}, Ljava/time/LocalDate;->format(Ljava/time/format/DateTimeFormatter;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static B([B)I
    .locals 5

    array-length v0, p0

    const/4 v1, 0x0

    const/4 v2, 0x1

    const/4 v3, 0x4

    if-lt v0, v3, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    array-length v4, p0

    if-eqz v0, :cond_1

    aget-byte v0, p0, v1

    aget-byte v1, p0, v2

    const/4 v2, 0x2

    aget-byte v2, p0, v2

    const/4 v3, 0x3

    aget-byte p0, p0, v3

    shl-int/lit8 v0, v0, 0x18

    and-int/lit16 v1, v1, 0xff

    shl-int/lit8 v1, v1, 0x10

    or-int/2addr v0, v1

    and-int/lit16 v1, v2, 0xff

    shl-int/lit8 v1, v1, 0x8

    or-int/2addr v0, v1

    and-int/lit16 p0, p0, 0xff

    or-int/2addr p0, v0

    return p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    filled-new-array {v0, v1}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "array too small: %s < %s"

    invoke-static {v1, v0}, LyB2;->K(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static C(Lo41;Ldx;)LMl2;
    .locals 3

    const/4 v0, 0x0

    if-eqz p0, :cond_4

    if-eqz p1, :cond_3

    invoke-interface {p1}, Ldx;->d()Ljava/util/Collection;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v2, 0x1

    if-eq v1, v2, :cond_0

    return-object v0

    :cond_0
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LYw;

    check-cast p1, LYe0;

    invoke-virtual {p1}, LYe0;->z()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LMl2;

    move-object v2, v1

    check-cast v2, LmM;

    invoke-virtual {v2}, LmM;->getName()Lo41;

    move-result-object v2

    invoke-virtual {v2, p0}, Lo41;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    return-object v1

    :cond_2
    return-object v0

    :cond_3
    const/16 p0, 0x14

    invoke-static {p0}, LUv2;->a(I)V

    throw v0

    :cond_4
    const/16 p0, 0x13

    invoke-static {p0}, LUv2;->a(I)V

    throw v0
.end method

.method public static final D(LsF0;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object p0

    iget-object v0, p0, LxF0;->j:Ljava/lang/Object;

    invoke-virtual {p0}, LxF0;->v()Lzt1;

    move-result-object p0

    invoke-static {v0, p0}, Ls81;->s(Ljava/lang/Object;Lmt;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final E(LtI0;)LhI0;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object p0

    invoke-interface {p0}, Lig2;->e()LhI0;

    move-result-object p0

    const-string v0, "getBuiltIns(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static G()Ljava/util/Set;
    .locals 3

    :try_start_0
    const-string v0, "android.text.EmojiConsistency"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "getEmojiConsistencySet"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v0, v2, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    return-object v0

    :cond_0
    check-cast v0, Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    instance-of v2, v2, [I

    if-nez v2, :cond_1

    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    return-object v0

    :catchall_0
    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    return-object v0
.end method

.method public static H(Ljava/util/List;)I
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p0

    add-int/lit8 p0, p0, -0x1

    return p0
.end method

.method public static final I(LKk1;)I
    .locals 4

    iget-object v0, p0, LKk1;->e:LFg1;

    sget-object v1, LFg1;->a:LFg1;

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, LKk1;->e()J

    move-result-wide v0

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    :goto_0
    long-to-int p0, v0

    return p0

    :cond_0
    invoke-virtual {p0}, LKk1;->e()J

    move-result-wide v0

    const/16 p0, 0x20

    shr-long/2addr v0, p0

    goto :goto_0
.end method

.method public static final J(LEg2;)LtI0;
    .locals 6

    invoke-interface {p0}, LEg2;->getUpperBounds()Ljava/util/List;

    move-result-object v0

    const-string v1, "getUpperBounds(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    invoke-interface {p0}, LEg2;->getUpperBounds()Ljava/util/List;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, LtI0;

    invoke-virtual {v4}, LtI0;->r0()Lig2;

    move-result-object v4

    invoke-interface {v4}, Lig2;->c()Lzx;

    move-result-object v4

    instance-of v5, v4, Ldx;

    if-eqz v5, :cond_1

    move-object v3, v4

    check-cast v3, Ldx;

    :cond_1
    if-nez v3, :cond_2

    goto :goto_0

    :cond_2
    invoke-interface {v3}, Ldx;->b()Lmx;

    move-result-object v4

    sget-object v5, Lmx;->b:Lmx;

    if-eq v4, v5, :cond_0

    invoke-interface {v3}, Ldx;->b()Lmx;

    move-result-object v3

    sget-object v4, Lmx;->e:Lmx;

    if-eq v3, v4, :cond_0

    move-object v3, v2

    :cond_3
    check-cast v3, LtI0;

    if-nez v3, :cond_4

    invoke-interface {p0}, LEg2;->getUpperBounds()Ljava/util/List;

    move-result-object p0

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    const-string v0, "first(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, LtI0;

    return-object p0

    :cond_4
    return-object v3
.end method

.method public static final M(LEg2;Lig2;Ljava/util/Set;)Z
    .locals 3

    const-string v0, "typeParameter"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, LEg2;->getUpperBounds()Ljava/util/List;

    move-result-object v0

    const-string v1, "getUpperBounds(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    instance-of v1, v0, Ljava/util/Collection;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LtI0;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {p0}, Lzx;->h()LKU1;

    move-result-object v2

    invoke-virtual {v2}, LtI0;->r0()Lig2;

    move-result-object v2

    invoke-static {v1, v2, p2}, LUv2;->u(LtI0;Lig2;Ljava/util/Set;)Z

    move-result v2

    if-eqz v2, :cond_1

    if-eqz p1, :cond_2

    invoke-virtual {v1}, LtI0;->r0()Lig2;

    move-result-object v1

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    :cond_2
    const/4 p0, 0x1

    return p0

    :cond_3
    :goto_0
    const/4 p0, 0x0

    return p0
.end method

.method public static synthetic N(LEg2;Lig2;I)Z
    .locals 1

    and-int/lit8 p2, p2, 0x2

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    move-object p1, v0

    :cond_0
    invoke-static {p0, p1, v0}, LUv2;->M(LEg2;Lig2;Ljava/util/Set;)Z

    move-result p0

    return p0
.end method

.method public static O([IIII)I
    .locals 1

    :goto_0
    if-ge p2, p3, :cond_1

    aget v0, p0, p2

    if-ne v0, p1, :cond_0

    return p2

    :cond_0
    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_1
    const/4 p0, -0x1

    return p0
.end method

.method public static final P(LzF0;)LXD0;
    .locals 3

    invoke-interface {p0}, LzF0;->f()LkE0;

    move-result-object p0

    instance-of v0, p0, LXD0;

    if-eqz v0, :cond_0

    check-cast p0, LXD0;

    return-object p0

    :cond_0
    instance-of v0, p0, LCF0;

    if-eqz v0, :cond_1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Captured type parameter "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " from generic non-reified function. Such functionality cannot be supported because "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " is erased, either specify serializer explicitly or make calling function inline with reified "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 p0, 0x2e

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Only KClass supported as classifier, got "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final Q(Ljava/io/BufferedReader;)LpQ1;
    .locals 2

    new-instance v0, Loi;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Loi;-><init>(Ljava/lang/Object;I)V

    new-instance p0, LQD;

    invoke-direct {p0, v0}, LQD;-><init>(LpQ1;)V

    return-object p0
.end method

.method public static R(Ljava/lang/Object;)Ljava/util/List;
    .locals 1

    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    const-string v0, "singletonList(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static varargs S([Ljava/lang/Object;)Ljava/util/List;
    .locals 1

    const-string v0, "elements"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v0, p0

    if-lez v0, :cond_0

    invoke-static {p0}, Lli;->a0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_0
    sget-object p0, Ls00;->a:Ls00;

    return-object p0
.end method

.method public static T(Ljava/lang/Object;)Ljava/util/List;
    .locals 0

    if-eqz p0, :cond_0

    invoke-static {p0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_0
    sget-object p0, Ls00;->a:Ls00;

    return-object p0
.end method

.method public static final U(LtI0;)Llk2;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    invoke-static {p0, v0}, LUg2;->g(LtI0;Z)Llk2;

    move-result-object p0

    const-string v0, "makeNullable(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static varargs V([Ljava/lang/Object;)Ljava/util/ArrayList;
    .locals 3

    const-string v0, "elements"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v0, p0

    if-nez v0, :cond_0

    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    return-object p0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    new-instance v1, LMh;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LMh;-><init>([Ljava/lang/Object;Z)V

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    return-object v0
.end method

.method public static final W(Landroid/view/ViewGroup;Landroid/view/MotionEvent;)V
    .locals 1

    invoke-static {p0}, Lfk0;->L(Landroid/view/View;)LDJ1;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p0, p1}, LDJ1;->b(Landroid/view/View;Landroid/view/MotionEvent;)V

    :cond_0
    return-void
.end method

.method public static final X(Landroid/view/ViewGroup;Landroid/view/MotionEvent;)V
    .locals 1

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lfk0;->L(Landroid/view/View;)LDJ1;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p0, p1}, LDJ1;->a(Landroid/view/View;Landroid/view/MotionEvent;)V

    :cond_0
    return-void
.end method

.method public static final Y(Ljava/util/List;)Ljava/util/List;
    .locals 2

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    return-object p0

    :cond_0
    const/4 v0, 0x0

    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_1
    sget-object p0, Ls00;->a:Ls00;

    return-object p0
.end method

.method public static Z(Ljava/lang/String;)LJU1;
    .locals 17

    move-object/from16 v0, p0

    const-string v1, "json"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    new-instance v2, LJU1;

    const-string v0, "country"

    const-string v3, ""

    invoke-virtual {v1, v0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v4, "optString(...)"

    invoke-static {v0, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "city"

    invoke-virtual {v1, v5, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "address"

    const/4 v5, 0x0

    invoke-virtual {v1, v4, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v4

    const-string v6, "port"

    invoke-virtual {v1, v6, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v6

    const-string v7, "protocol"

    invoke-virtual {v1, v7, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v7

    const-string v8, "fs_id"

    const/4 v9, -0x1

    invoke-virtual {v1, v8, v9}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v8

    const-string v9, "session_time"

    invoke-virtual {v1, v9, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v9

    const-string v10, "last_rtt"

    invoke-virtual {v1, v10, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v10

    const-string v11, "jitter"

    invoke-virtual {v1, v11, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v11

    const-string v12, "estimated_ping"

    invoke-virtual {v1, v12, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v12

    const-string v13, "last_fs_activity"

    const-wide/16 v14, 0x0

    invoke-virtual {v1, v13, v14, v15}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    move-result-wide v13

    const-string v15, "estimated_packet_loss"

    invoke-virtual {v1, v15}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    move-result v16

    if-eqz v16, :cond_0

    const/4 v15, 0x0

    :goto_0
    move-object/from16 p0, v0

    goto :goto_1

    :cond_0
    invoke-virtual {v1, v15}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;)D

    move-result-wide v15

    invoke-static/range {v15 .. v16}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v15

    goto :goto_0

    :goto_1
    const-string v0, "estimated_packet_loss_confidence"

    invoke-virtual {v1, v0, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v16

    move v5, v4

    move-object v4, v3

    move-object/from16 v3, p0

    invoke-direct/range {v2 .. v16}, LJU1;-><init>(Ljava/lang/String;Ljava/lang/String;IIIIIIIIJLjava/lang/Double;I)V

    return-object v2
.end method

.method public static synthetic a(I)V
    .locals 7

    const/16 v0, 0x12

    if-eq p0, v0, :cond_0

    const-string v1, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    goto :goto_0

    :cond_0
    const-string v1, "@NotNull method %s.%s must not return null"

    :goto_0
    const/4 v2, 0x2

    if-eq p0, v0, :cond_1

    const/4 v3, 0x3

    goto :goto_1

    :cond_1
    move v3, v2

    :goto_1
    new-array v3, v3, [Ljava/lang/Object;

    const-string v4, "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils"

    const/4 v5, 0x0

    packed-switch p0, :pswitch_data_0

    :pswitch_0
    const-string v6, "name"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_1
    const-string v6, "annotationClass"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_2
    aput-object v4, v3, v5

    goto :goto_2

    :pswitch_3
    const-string v6, "overridingUtil"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_4
    const-string v6, "errorReporter"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_5
    const-string v6, "classDescriptor"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_6
    const-string v6, "membersFromCurrent"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_7
    const-string v6, "membersFromSupertypes"

    aput-object v6, v3, v5

    :goto_2
    const-string v5, "resolveOverrides"

    const/4 v6, 0x1

    if-eq p0, v0, :cond_2

    aput-object v4, v3, v6

    goto :goto_3

    :cond_2
    aput-object v5, v3, v6

    :goto_3
    packed-switch p0, :pswitch_data_1

    const-string v4, "resolveOverridesForNonStaticMembers"

    aput-object v4, v3, v2

    goto :goto_4

    :pswitch_8
    const-string v4, "getAnnotationParameterByName"

    aput-object v4, v3, v2

    goto :goto_4

    :pswitch_9
    aput-object v5, v3, v2

    goto :goto_4

    :pswitch_a
    const-string v4, "resolveOverridesForStaticMembers"

    aput-object v4, v3, v2

    :goto_4
    :pswitch_b
    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    if-eq p0, v0, :cond_3

    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    goto :goto_5

    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    :goto_5
    throw p0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x6
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_b
        :pswitch_8
        :pswitch_8
    .end packed-switch
.end method

.method public static final a0(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, ".preferences_pb"

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, LpY0;->m(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object p0

    return-object p0
.end method

.method public static final b(Lwd;Lh11;LF92;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;LW62;LXB;II)V
    .locals 21

    move-object/from16 v1, p0

    move/from16 v7, p6

    move-object/from16 v4, p10

    check-cast v4, LfC;

    const v0, -0x5013ac4b

    invoke-virtual {v4, v0}, LfC;->a0(I)LfC;

    invoke-virtual {v4, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    move v0, v3

    :goto_0
    or-int v0, p11, v0

    move-object/from16 v6, p1

    invoke-virtual {v4, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    const/16 v5, 0x20

    goto :goto_1

    :cond_1
    const/16 v5, 0x10

    :goto_1
    or-int/2addr v0, v5

    move-object/from16 v5, p2

    invoke-virtual {v4, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    const/16 v8, 0x100

    goto :goto_2

    :cond_2
    const/16 v8, 0x80

    :goto_2
    or-int/2addr v0, v8

    move-object/from16 v8, p3

    invoke-virtual {v4, v8}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_3

    const/16 v9, 0x800

    goto :goto_3

    :cond_3
    const/16 v9, 0x400

    :goto_3
    or-int/2addr v0, v9

    const/high16 v9, 0x30000

    or-int/2addr v0, v9

    invoke-virtual {v4, v7}, LfC;->d(I)Z

    move-result v9

    if-eqz v9, :cond_4

    const/high16 v9, 0x100000

    goto :goto_4

    :cond_4
    const/high16 v9, 0x80000

    :goto_4
    or-int/2addr v0, v9

    const/high16 v9, 0xc00000

    or-int/2addr v9, v0

    move/from16 v14, p12

    and-int/lit16 v10, v14, 0x100

    if-eqz v10, :cond_5

    const/high16 v9, 0x6c00000

    or-int/2addr v0, v9

    move v9, v0

    move-object/from16 v0, p8

    goto :goto_6

    :cond_5
    move-object/from16 v0, p8

    invoke-virtual {v4, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_6

    const/high16 v11, 0x4000000

    goto :goto_5

    :cond_6
    const/high16 v11, 0x2000000

    :goto_5
    or-int/2addr v9, v11

    :goto_6
    const/high16 v11, 0x30000000

    or-int/2addr v9, v11

    move-object/from16 v13, p9

    invoke-virtual {v4, v13}, LfC;->h(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_7

    const/4 v12, 0x4

    goto :goto_7

    :cond_7
    move v12, v3

    :goto_7
    const/16 v15, 0x8

    or-int/2addr v12, v15

    const v15, 0x12492493

    and-int/2addr v15, v9

    move/from16 p10, v11

    const v11, 0x12492492

    move/from16 v16, v9

    const/4 v9, 0x0

    move/from16 v17, v10

    if-ne v15, v11, :cond_9

    and-int/lit8 v11, v12, 0x3

    if-eq v11, v3, :cond_8

    goto :goto_8

    :cond_8
    move v11, v9

    goto :goto_9

    :cond_9
    :goto_8
    const/4 v11, 0x1

    :goto_9
    and-int/lit8 v15, v16, 0x1

    invoke-virtual {v4, v15, v11}, LfC;->O(IZ)Z

    move-result v11

    if-eqz v11, :cond_16

    if-eqz v17, :cond_a

    sget-object v0, Lt00;->a:Lt00;

    :cond_a
    move-object v15, v0

    const/4 v11, 0x1

    invoke-static {v11, v7}, LGz0;->f0(II)V

    sget-object v0, LHP1;->a:LYC;

    invoke-virtual {v4, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_15

    const v0, 0x5eb28b71

    invoke-virtual {v4, v0}, LfC;->Y(I)V

    invoke-virtual {v4, v9}, LfC;->p(Z)V

    sget-object v0, LAd;->a:Lkotlin/Pair;

    iget-object v0, v1, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    iget-object v10, v1, Lwd;->a:Ljava/util/List;

    if-eqz v10, :cond_d

    move-object/from16 v18, v10

    check-cast v18, Ljava/util/Collection;

    invoke-interface/range {v18 .. v18}, Ljava/util/Collection;->size()I

    move-result v11

    move v3, v9

    :goto_a
    if-ge v3, v11, :cond_d

    invoke-interface {v10, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v19

    move-object/from16 v2, v19

    check-cast v2, Lvd;

    iget-object v9, v2, Lvd;->a:Ljava/lang/Object;

    instance-of v9, v9, Lq12;

    if-eqz v9, :cond_b

    iget-object v9, v2, Lvd;->d:Ljava/lang/String;

    const-string v1, "androidx.compose.foundation.text.inlineContent"

    invoke-virtual {v1, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_b

    iget v1, v2, Lvd;->b:I

    iget v2, v2, Lvd;->c:I

    const/4 v9, 0x0

    invoke-static {v9, v0, v1, v2}, Lxd;->b(IIII)Z

    move-result v1

    if-eqz v1, :cond_c

    const/4 v3, 0x1

    goto :goto_b

    :cond_b
    const/4 v9, 0x0

    :cond_c
    add-int/lit8 v3, v3, 0x1

    move-object/from16 v1, p0

    goto :goto_a

    :cond_d
    move v3, v9

    :goto_b
    invoke-static/range {p0 .. p0}, Luh0;->A(Lwd;)Z

    move-result v0

    sget-object v1, LTC;->k:LD02;

    invoke-virtual {v4, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, LHb0;

    const/4 v10, 0x1

    if-nez v3, :cond_f

    if-nez v0, :cond_f

    const v0, 0x5eb64fb6

    invoke-virtual {v4, v0}, LfC;->Y(I)V

    and-int/lit8 v0, v16, 0xe

    or-int/lit16 v0, v0, 0xc00

    shr-int/lit8 v1, v16, 0x3

    and-int/lit8 v1, v1, 0x70

    or-int/2addr v0, v1

    const/4 v3, 0x0

    move-object v1, v5

    move v5, v0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v5}, Lmn;->a(Lwd;LF92;LHb0;Ljava/util/List;LXB;I)V

    move v5, v10

    const/4 v10, 0x0

    const/4 v12, 0x0

    move/from16 v19, v9

    const/4 v9, 0x0

    const/4 v11, 0x0

    move-object/from16 v1, p0

    move-object v14, v4

    move-object v0, v6

    move v6, v7

    move-object v3, v8

    move-object/from16 p5, v15

    const/4 v7, 0x1

    const/4 v15, 0x1

    move/from16 v4, p4

    move-object v8, v2

    move-object/from16 v2, p2

    invoke-static/range {v0 .. v13}, LUv2;->n0(Lh11;Lwd;LF92;Lkotlin/jvm/functions/Function1;IZIILHb0;Ljava/util/List;Lkotlin/jvm/functions/Function1;LHz;Lkotlin/jvm/functions/Function1;LW62;)Lh11;

    move-result-object v8

    move/from16 v17, v5

    move/from16 v20, v7

    sget-object v0, Li9;->f:Li9;

    iget-wide v1, v14, LfC;->T:J

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    invoke-static {v14, v8}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    invoke-virtual {v14}, LfC;->l()Lsn1;

    move-result-object v3

    sget-object v4, LUB;->S8:LTB;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, LTB;->b:LQC;

    invoke-virtual {v14}, LfC;->c0()V

    iget-boolean v5, v14, LfC;->S:Z

    if-eqz v5, :cond_e

    invoke-virtual {v14, v4}, LfC;->k(Lte0;)V

    goto :goto_c

    :cond_e
    invoke-virtual {v14}, LfC;->m0()V

    :goto_c
    sget-object v4, LTB;->f:LAb;

    invoke-static {v14, v0, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->e:LAb;

    invoke-static {v14, v3, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->h:Li3;

    invoke-static {v14, v0}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v0, LTB;->d:LAb;

    invoke-static {v14, v2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget-object v1, LTB;->g:LAb;

    invoke-static {v14, v0, v1}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {v14, v15}, LfC;->p(Z)V

    const/4 v9, 0x0

    invoke-virtual {v14, v9}, LfC;->p(Z)V

    move-object/from16 v0, p5

    move-object v4, v14

    goto/16 :goto_e

    :cond_f
    move-object v8, v2

    move-object v14, v4

    move/from16 v17, v10

    move-object/from16 p5, v15

    const/4 v15, 0x1

    const/16 v20, 0x1

    const v0, 0x5ec5cfb6

    invoke-virtual {v14, v0}, LfC;->Y(I)V

    and-int/lit8 v0, v16, 0xe

    const/4 v1, 0x4

    if-ne v0, v1, :cond_10

    move v9, v15

    goto :goto_d

    :cond_10
    const/4 v9, 0x0

    :goto_d
    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LWB;->a:LZ81;

    if-nez v9, :cond_11

    if-ne v0, v1, :cond_12

    :cond_11
    invoke-static/range {p0 .. p0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    invoke-virtual {v14, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_12
    check-cast v0, LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lwd;

    invoke-virtual {v14, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_13

    if-ne v5, v1, :cond_14

    :cond_13
    new-instance v5, Lcb;

    const/4 v1, 0x2

    invoke-direct {v5, v0, v1}, Lcb;-><init>(LV31;I)V

    invoke-virtual {v14, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_14
    move-object v9, v5

    check-cast v9, Lkotlin/jvm/functions/Function1;

    shr-int/lit8 v0, v16, 0x3

    and-int/lit16 v0, v0, 0x38e

    shr-int/lit8 v1, v16, 0xc

    const v4, 0xe000

    and-int/2addr v1, v4

    or-int/2addr v0, v1

    shl-int/lit8 v1, v16, 0x9

    const/high16 v5, 0x70000

    and-int/2addr v1, v5

    or-int/2addr v0, v1

    shl-int/lit8 v1, v16, 0x6

    const/high16 v5, 0xd80000

    or-int/2addr v0, v5

    const/high16 v5, 0xe000000

    and-int/2addr v1, v5

    or-int/2addr v0, v1

    or-int v0, v0, p10

    shl-int/lit8 v1, v12, 0xc

    and-int/2addr v1, v4

    const/16 v4, 0x180

    or-int v13, v4, v1

    move-object/from16 v5, p2

    move/from16 v6, p4

    move-object/from16 v4, p5

    move/from16 v7, p6

    move-object/from16 v10, p9

    move v12, v0

    move-object v1, v2

    move-object v11, v14

    move-object/from16 v0, p1

    move-object/from16 v2, p3

    invoke-static/range {v0 .. v13}, LUv2;->e(Lh11;Lwd;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;LF92;IILHb0;Lkotlin/jvm/functions/Function1;LW62;LXB;II)V

    move-object v0, v4

    move-object v4, v11

    const/4 v9, 0x0

    invoke-virtual {v4, v9}, LfC;->p(Z)V

    :goto_e
    move/from16 v6, v17

    move/from16 v8, v20

    :goto_f
    move-object v9, v0

    goto :goto_10

    :cond_15
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :cond_16
    invoke-virtual {v4}, LfC;->R()V

    move/from16 v6, p5

    move/from16 v8, p7

    goto :goto_f

    :goto_10
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object v13

    if-eqz v13, :cond_17

    new-instance v0, Lin;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move/from16 v7, p6

    move-object/from16 v10, p9

    move/from16 v11, p11

    move/from16 v12, p12

    invoke-direct/range {v0 .. v12}, Lin;-><init>(Lwd;Lh11;LF92;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;LW62;II)V

    iput-object v0, v13, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_17
    return-void
.end method

.method public static b0(Landroidx/media3/common/util/ParsableByteArray;)LQz0;
    .locals 10

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt24()I

    move-result v0

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v1

    int-to-long v1, v1

    int-to-long v3, v0

    add-long/2addr v1, v3

    div-int/lit8 v0, v0, 0x12

    new-array v3, v0, [J

    new-array v4, v0, [J

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v0, :cond_1

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableByteArray;->readLong()J

    move-result-wide v6

    const-wide/16 v8, -0x1

    cmp-long v8, v6, v8

    if-nez v8, :cond_0

    invoke-static {v3, v5}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v3

    invoke-static {v4, v5}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v4

    goto :goto_1

    :cond_0
    aput-wide v6, v3, v5

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableByteArray;->readLong()J

    move-result-wide v6

    aput-wide v6, v4, v5

    const/4 v6, 0x2

    invoke-virtual {p0, v6}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v0

    int-to-long v5, v0

    sub-long/2addr v1, v5

    long-to-int v0, v1

    invoke-virtual {p0, v0}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    new-instance p0, LQz0;

    invoke-direct {p0, v3, v4}, LQz0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p0
.end method

.method public static final c(Ljava/lang/String;Lh11;LF92;Lkotlin/jvm/functions/Function1;IZIILW62;LXB;II)V
    .locals 22

    move-object/from16 v1, p0

    move-object/from16 v2, p2

    move/from16 v7, p6

    move-object/from16 v0, p8

    move/from16 v14, p10

    move/from16 v15, p11

    move-object/from16 v9, p9

    check-cast v9, LfC;

    const v3, -0x3e089999

    invoke-virtual {v9, v3}, LfC;->a0(I)LfC;

    and-int/lit8 v3, v14, 0x6

    if-nez v3, :cond_1

    invoke-virtual {v9, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v14

    goto :goto_1

    :cond_1
    move v3, v14

    :goto_1
    and-int/lit8 v5, v15, 0x2

    if-eqz v5, :cond_3

    or-int/lit8 v3, v3, 0x30

    :cond_2
    move-object/from16 v8, p1

    goto :goto_3

    :cond_3
    and-int/lit8 v8, v14, 0x30

    if-nez v8, :cond_2

    move-object/from16 v8, p1

    invoke-virtual {v9, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_4

    const/16 v10, 0x20

    goto :goto_2

    :cond_4
    const/16 v10, 0x10

    :goto_2
    or-int/2addr v3, v10

    :goto_3
    and-int/lit16 v10, v14, 0x180

    if-nez v10, :cond_6

    invoke-virtual {v9, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_5

    const/16 v10, 0x100

    goto :goto_4

    :cond_5
    const/16 v10, 0x80

    :goto_4
    or-int/2addr v3, v10

    :cond_6
    and-int/lit8 v10, v15, 0x8

    if-eqz v10, :cond_8

    or-int/lit16 v3, v3, 0xc00

    :cond_7
    move-object/from16 v11, p3

    goto :goto_6

    :cond_8
    and-int/lit16 v11, v14, 0xc00

    if-nez v11, :cond_7

    move-object/from16 v11, p3

    invoke-virtual {v9, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_9

    const/16 v12, 0x800

    goto :goto_5

    :cond_9
    const/16 v12, 0x400

    :goto_5
    or-int/2addr v3, v12

    :goto_6
    and-int/lit8 v12, v15, 0x10

    if-eqz v12, :cond_b

    or-int/lit16 v3, v3, 0x6000

    :cond_a
    move/from16 v13, p4

    goto :goto_8

    :cond_b
    and-int/lit16 v13, v14, 0x6000

    if-nez v13, :cond_a

    move/from16 v13, p4

    invoke-virtual {v9, v13}, LfC;->d(I)Z

    move-result v16

    if-eqz v16, :cond_c

    const/16 v16, 0x4000

    goto :goto_7

    :cond_c
    const/16 v16, 0x2000

    :goto_7
    or-int v3, v3, v16

    :goto_8
    and-int/lit8 v16, v15, 0x20

    const/high16 v17, 0x30000

    if-eqz v16, :cond_d

    or-int v3, v3, v17

    move/from16 v4, p5

    goto :goto_a

    :cond_d
    and-int v17, v14, v17

    move/from16 v4, p5

    if-nez v17, :cond_f

    invoke-virtual {v9, v4}, LfC;->g(Z)Z

    move-result v17

    if-eqz v17, :cond_e

    const/high16 v17, 0x20000

    goto :goto_9

    :cond_e
    const/high16 v17, 0x10000

    :goto_9
    or-int v3, v3, v17

    :cond_f
    :goto_a
    const/high16 v17, 0x180000

    and-int v17, v14, v17

    if-nez v17, :cond_11

    invoke-virtual {v9, v7}, LfC;->d(I)Z

    move-result v17

    if-eqz v17, :cond_10

    const/high16 v17, 0x100000

    goto :goto_b

    :cond_10
    const/high16 v17, 0x80000

    :goto_b
    or-int v3, v3, v17

    :cond_11
    and-int/lit16 v6, v15, 0x80

    const/high16 v18, 0xc00000

    if-eqz v6, :cond_13

    or-int v3, v3, v18

    :cond_12
    move/from16 v18, v3

    move/from16 v3, p7

    goto :goto_d

    :cond_13
    and-int v18, v14, v18

    if-nez v18, :cond_12

    move/from16 v18, v3

    move/from16 v3, p7

    invoke-virtual {v9, v3}, LfC;->d(I)Z

    move-result v19

    if-eqz v19, :cond_14

    const/high16 v19, 0x800000

    goto :goto_c

    :cond_14
    const/high16 v19, 0x400000

    :goto_c
    or-int v18, v18, v19

    :goto_d
    and-int/lit16 v3, v15, 0x100

    move/from16 v19, v3

    const/4 v3, 0x0

    const/high16 v20, 0x6000000

    if-eqz v19, :cond_15

    or-int v18, v18, v20

    goto :goto_f

    :cond_15
    and-int v19, v14, v20

    if-nez v19, :cond_17

    invoke-virtual {v9, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_16

    const/high16 v19, 0x4000000

    goto :goto_e

    :cond_16
    const/high16 v19, 0x2000000

    :goto_e
    or-int v18, v18, v19

    :cond_17
    :goto_f
    and-int/lit16 v3, v15, 0x200

    const/high16 v20, 0x30000000

    if-eqz v3, :cond_18

    :goto_10
    or-int v18, v18, v20

    goto :goto_12

    :cond_18
    and-int v20, v14, v20

    if-nez v20, :cond_1b

    const/high16 v20, 0x40000000    # 2.0f

    and-int v20, v14, v20

    if-nez v20, :cond_19

    invoke-virtual {v9, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v20

    goto :goto_11

    :cond_19
    invoke-virtual {v9, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v20

    :goto_11
    if-eqz v20, :cond_1a

    const/high16 v20, 0x20000000

    goto :goto_10

    :cond_1a
    const/high16 v20, 0x10000000

    goto :goto_10

    :cond_1b
    :goto_12
    const v20, 0x12492493

    and-int v0, v18, v20

    move/from16 v20, v3

    const v3, 0x12492492

    move/from16 v21, v10

    const/4 v10, 0x0

    if-eq v0, v3, :cond_1c

    const/4 v0, 0x1

    goto :goto_13

    :cond_1c
    move v0, v10

    :goto_13
    and-int/lit8 v3, v18, 0x1

    invoke-virtual {v9, v3, v0}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_30

    if-eqz v5, :cond_1d

    sget-object v0, Le11;->a:Le11;

    move-object v8, v0

    :cond_1d
    if-eqz v21, :cond_1e

    const/16 v21, 0x0

    goto :goto_14

    :cond_1e
    move-object/from16 v21, p3

    :goto_14
    if-eqz v12, :cond_1f

    const/4 v13, 0x1

    :cond_1f
    if-eqz v16, :cond_20

    const/4 v12, 0x1

    goto :goto_15

    :cond_20
    move v12, v4

    :goto_15
    if-eqz v6, :cond_21

    const/4 v0, 0x1

    goto :goto_16

    :cond_21
    move/from16 v0, p7

    :goto_16
    move/from16 v16, v13

    if-eqz v20, :cond_22

    const/4 v13, 0x0

    goto :goto_17

    :cond_22
    move-object/from16 v13, p8

    :goto_17
    invoke-static {v0, v7}, LGz0;->f0(II)V

    sget-object v3, LHP1;->a:LYC;

    invoke-virtual {v9, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_2f

    const v3, 0x1546143f    # 4.0001753E-26f

    invoke-virtual {v9, v3}, LfC;->Y(I)V

    invoke-virtual {v9, v10}, LfC;->p(Z)V

    sget-object v3, LTC;->k:LD02;

    invoke-virtual {v9, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    move-object v5, v3

    check-cast v5, LHb0;

    and-int/lit8 v3, v18, 0xe

    shr-int/lit8 v4, v18, 0x3

    and-int/lit8 v4, v4, 0x70

    or-int/2addr v3, v4

    sget-object v4, Lmn;->a:LD02;

    invoke-virtual {v9, v4}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/concurrent/Executor;

    if-eqz v4, :cond_2b

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v6

    invoke-static {v6}, Lmn;->b(I)Z

    move-result v6

    if-eqz v6, :cond_2b

    const v6, 0x4ac2b5df    # 6380271.5f

    invoke-virtual {v9, v6}, LfC;->Y(I)V

    sget-object v6, LTC;->n:LD02;

    invoke-virtual {v9, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LbJ0;

    sget-object v11, LTC;->h:LD02;

    invoke-virtual {v9, v11}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LcR;

    and-int/lit8 v19, v3, 0x70

    xor-int/lit8 v10, v19, 0x30

    move/from16 v19, v0

    const/16 v0, 0x20

    if-le v10, v0, :cond_23

    :try_start_0
    invoke-virtual {v9, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_24

    :cond_23
    and-int/lit8 v10, v3, 0x30

    if-ne v10, v0, :cond_25

    :cond_24
    const/4 v0, 0x1

    goto :goto_18

    :cond_25
    const/4 v0, 0x0

    :goto_18
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v10

    invoke-virtual {v9, v10}, LfC;->d(I)Z

    move-result v10

    or-int/2addr v0, v10

    and-int/lit8 v10, v3, 0xe

    xor-int/lit8 v10, v10, 0x6

    move/from16 p1, v0

    const/4 v0, 0x4

    if-le v10, v0, :cond_26

    invoke-virtual {v9, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_27

    :cond_26
    and-int/lit8 v3, v3, 0x6

    if-ne v3, v0, :cond_28

    :cond_27
    const/4 v0, 0x1

    goto :goto_19

    :cond_28
    const/4 v0, 0x0

    :goto_19
    or-int v0, p1, v0

    invoke-virtual {v9, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v9, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_2a

    sget-object v0, LWB;->a:LZ81;

    if-ne v3, v0, :cond_29

    goto :goto_1a

    :cond_29
    move-object v10, v4

    goto :goto_1b

    :cond_2a
    :goto_1a
    new-instance v0, Lvg;

    move-object v2, v6

    const/4 v6, 0x3

    move-object v3, v1

    move-object v10, v4

    move-object v4, v11

    move-object/from16 v1, p2

    invoke-direct/range {v0 .. v6}, Lvg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v9, v0}, LfC;->j0(Ljava/lang/Object;)V

    move-object v3, v0

    :goto_1b
    check-cast v3, Ljava/lang/Runnable;

    invoke-interface {v10, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const/4 v0, 0x0

    :goto_1c
    invoke-virtual {v9, v0}, LfC;->p(Z)V

    goto :goto_1d

    :cond_2b
    move/from16 v19, v0

    move v0, v10

    const v1, 0x4a909e87    # 4738883.5f

    invoke-virtual {v9, v1}, LfC;->Y(I)V

    goto :goto_1c

    :goto_1d
    const/4 v11, 0x0

    if-nez v21, :cond_2c

    if-eqz v13, :cond_2d

    :cond_2c
    move-object/from16 v1, p0

    move-object v10, v8

    move-object v8, v11

    move v5, v12

    move/from16 v4, v16

    move/from16 v7, v19

    goto :goto_1e

    :cond_2d
    const v1, 0x1554c093

    invoke-virtual {v9, v1}, LfC;->Y(I)V

    invoke-virtual {v9, v0}, LfC;->p(Z)V

    new-instance v0, Landroidx/compose/foundation/text/modifiers/TextStringSimpleElement;

    move-object/from16 v1, p0

    move-object/from16 v2, p2

    move-object v3, v5

    move v6, v7

    move-object v10, v8

    move-object v8, v11

    move v5, v12

    move/from16 v4, v16

    move/from16 v7, v19

    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/text/modifiers/TextStringSimpleElement;-><init>(Ljava/lang/String;LF92;LHb0;IZIILHz;)V

    invoke-interface {v10, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object v0

    move-object v1, v0

    move-object v14, v9

    move-object v0, v10

    move-object/from16 v3, v21

    goto :goto_1f

    :goto_1e
    const v2, 0x154aedf1

    invoke-virtual {v9, v2}, LfC;->Y(I)V

    new-instance v2, Lwd;

    invoke-direct {v2, v1}, Lwd;-><init>(Ljava/lang/String;)V

    sget-object v3, LTC;->k:LD02;

    invoke-virtual {v9, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LHb0;

    move/from16 v20, v0

    move-object v0, v10

    const/4 v10, 0x0

    const/4 v12, 0x0

    move-object v6, v9

    const/4 v9, 0x0

    move-object v1, v2

    move-object v14, v6

    move-object v11, v8

    move/from16 v15, v20

    move-object/from16 v2, p2

    move/from16 v6, p6

    move-object v8, v3

    move-object/from16 v3, v21

    invoke-static/range {v0 .. v13}, LUv2;->n0(Lh11;Lwd;LF92;Lkotlin/jvm/functions/Function1;IZIILHb0;Ljava/util/List;Lkotlin/jvm/functions/Function1;LHz;Lkotlin/jvm/functions/Function1;LW62;)Lh11;

    move-result-object v1

    invoke-virtual {v14, v15}, LfC;->p(Z)V

    :goto_1f
    sget-object v2, Li9;->f:Li9;

    iget-wide v8, v14, LfC;->T:J

    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v6

    invoke-static {v14, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    invoke-virtual {v14}, LfC;->l()Lsn1;

    move-result-object v8

    sget-object v9, LUB;->S8:LTB;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, LTB;->b:LQC;

    invoke-virtual {v14}, LfC;->c0()V

    iget-boolean v10, v14, LfC;->S:Z

    if-eqz v10, :cond_2e

    invoke-virtual {v14, v9}, LfC;->k(Lte0;)V

    goto :goto_20

    :cond_2e
    invoke-virtual {v14}, LfC;->m0()V

    :goto_20
    sget-object v9, LTB;->f:LAb;

    invoke-static {v14, v2, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->e:LAb;

    invoke-static {v14, v8, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->h:Li3;

    invoke-static {v14, v2}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v2, LTB;->d:LAb;

    invoke-static {v14, v1, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    sget-object v2, LTB;->g:LAb;

    invoke-static {v14, v1, v2}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    const/4 v1, 0x1

    invoke-virtual {v14, v1}, LfC;->p(Z)V

    move-object v2, v0

    move v6, v5

    move v8, v7

    move-object v9, v13

    move v5, v4

    move-object v4, v3

    goto :goto_21

    :cond_2f
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :cond_30
    move-object v14, v9

    invoke-virtual {v14}, LfC;->R()V

    move-object/from16 v9, p8

    move v6, v4

    move-object v2, v8

    move v5, v13

    move-object/from16 v4, p3

    move/from16 v8, p7

    :goto_21
    invoke-virtual {v14}, LfC;->r()LND1;

    move-result-object v12

    if-eqz v12, :cond_31

    new-instance v0, Lfn;

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    move/from16 v7, p6

    move/from16 v10, p10

    move/from16 v11, p11

    invoke-direct/range {v0 .. v11}, Lfn;-><init>(Ljava/lang/String;Lh11;LF92;Lkotlin/jvm/functions/Function1;IZIILW62;II)V

    iput-object v0, v12, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_31
    return-void
.end method

.method public static final c0(Ljava/io/Reader;)Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/io/StringWriter;

    invoke-direct {v0}, Ljava/io/StringWriter;-><init>()V

    const/16 v1, 0x2000

    new-array v1, v1, [C

    invoke-virtual {p0, v1}, Ljava/io/Reader;->read([C)I

    move-result v2

    :goto_0
    if-ltz v2, :cond_0

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v3, v2}, Ljava/io/Writer;->write([CII)V

    invoke-virtual {p0, v1}, Ljava/io/Reader;->read([C)I

    move-result v2

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "toString(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final d(Ljava/lang/String;Lh11;LF92;IZIILXB;I)V
    .locals 21

    move/from16 v8, p8

    move-object/from16 v0, p7

    check-cast v0, LfC;

    const v1, -0x46bd8e2e

    invoke-virtual {v0, v1}, LfC;->a0(I)LfC;

    and-int/lit8 v1, v8, 0x6

    move-object/from16 v9, p0

    if-nez v1, :cond_1

    invoke-virtual {v0, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v8

    goto :goto_1

    :cond_1
    move v1, v8

    :goto_1
    and-int/lit8 v2, v8, 0x30

    move-object/from16 v10, p1

    if-nez v2, :cond_3

    invoke-virtual {v0, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v1, v2

    :cond_3
    and-int/lit16 v2, v8, 0x180

    move-object/from16 v11, p2

    if-nez v2, :cond_5

    invoke-virtual {v0, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x100

    goto :goto_3

    :cond_4
    const/16 v2, 0x80

    :goto_3
    or-int/2addr v1, v2

    :cond_5
    and-int/lit16 v2, v8, 0xc00

    if-nez v2, :cond_7

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    const/16 v2, 0x800

    goto :goto_4

    :cond_6
    const/16 v2, 0x400

    :goto_4
    or-int/2addr v1, v2

    :cond_7
    and-int/lit16 v2, v8, 0x6000

    move/from16 v13, p3

    if-nez v2, :cond_9

    invoke-virtual {v0, v13}, LfC;->d(I)Z

    move-result v2

    if-eqz v2, :cond_8

    const/16 v2, 0x4000

    goto :goto_5

    :cond_8
    const/16 v2, 0x2000

    :goto_5
    or-int/2addr v1, v2

    :cond_9
    const/high16 v2, 0x30000

    and-int/2addr v2, v8

    move/from16 v14, p4

    if-nez v2, :cond_b

    invoke-virtual {v0, v14}, LfC;->g(Z)Z

    move-result v2

    if-eqz v2, :cond_a

    const/high16 v2, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v2, 0x10000

    :goto_6
    or-int/2addr v1, v2

    :cond_b
    const/high16 v2, 0x180000

    and-int/2addr v2, v8

    move/from16 v15, p5

    if-nez v2, :cond_d

    invoke-virtual {v0, v15}, LfC;->d(I)Z

    move-result v2

    if-eqz v2, :cond_c

    const/high16 v2, 0x100000

    goto :goto_7

    :cond_c
    const/high16 v2, 0x80000

    :goto_7
    or-int/2addr v1, v2

    :cond_d
    const/high16 v2, 0xc00000

    and-int/2addr v2, v8

    move/from16 v7, p6

    if-nez v2, :cond_f

    invoke-virtual {v0, v7}, LfC;->d(I)Z

    move-result v2

    if-eqz v2, :cond_e

    const/high16 v2, 0x800000

    goto :goto_8

    :cond_e
    const/high16 v2, 0x400000

    :goto_8
    or-int/2addr v1, v2

    :cond_f
    const/high16 v2, 0x6000000

    or-int/2addr v1, v2

    const v2, 0x2492493

    and-int/2addr v2, v1

    const v3, 0x2492492

    if-eq v2, v3, :cond_10

    const/4 v2, 0x1

    goto :goto_9

    :cond_10
    const/4 v2, 0x0

    :goto_9
    and-int/lit8 v3, v1, 0x1

    invoke-virtual {v0, v3, v2}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_11

    const v2, 0xffffffe

    and-int v19, v1, v2

    const/16 v20, 0x200

    const/4 v12, 0x0

    const/16 v17, 0x0

    move-object/from16 v18, v0

    move/from16 v16, v7

    invoke-static/range {v9 .. v20}, LUv2;->c(Ljava/lang/String;Lh11;LF92;Lkotlin/jvm/functions/Function1;IZIILW62;LXB;II)V

    goto :goto_a

    :cond_11
    move-object/from16 v18, v0

    invoke-virtual/range {v18 .. v18}, LfC;->R()V

    :goto_a
    invoke-virtual/range {v18 .. v18}, LfC;->r()LND1;

    move-result-object v9

    if-eqz v9, :cond_12

    new-instance v0, Lhn;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    invoke-direct/range {v0 .. v8}, Lhn;-><init>(Ljava/lang/String;Lh11;LF92;IZIII)V

    iput-object v0, v9, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_12
    return-void
.end method

.method public static final d0(LtI0;LUd;)LtI0;
    .locals 1

    invoke-virtual {p0}, LtI0;->getAnnotations()LUd;

    move-result-object v0

    invoke-interface {v0}, LUd;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, LUd;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    invoke-virtual {p0}, LtI0;->v0()Llk2;

    move-result-object v0

    invoke-virtual {p0}, LtI0;->o0()Ldg2;

    move-result-object p0

    invoke-static {p0, p1}, Ls81;->d0(Ldg2;LUd;)Ldg2;

    move-result-object p0

    invoke-virtual {v0, p0}, Llk2;->y0(Ldg2;)Llk2;

    move-result-object p0

    return-object p0
.end method

.method public static final e(Lh11;Lwd;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;LF92;IILHb0;Lkotlin/jvm/functions/Function1;LW62;LXB;II)V
    .locals 28

    move-object/from16 v2, p1

    move-object/from16 v6, p2

    move/from16 v7, p3

    move-object/from16 v8, p4

    move-object/from16 v11, p10

    move/from16 v9, p12

    move/from16 v10, p13

    move-object/from16 v4, p11

    check-cast v4, LfC;

    const v0, -0x7e46da9f

    invoke-virtual {v4, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v9, 0x6

    move-object/from16 v13, p0

    if-nez v0, :cond_1

    invoke-virtual {v4, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v9

    goto :goto_1

    :cond_1
    move v0, v9

    :goto_1
    and-int/lit8 v3, v9, 0x30

    if-nez v3, :cond_3

    invoke-virtual {v4, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x20

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v0, v3

    :cond_3
    and-int/lit16 v3, v9, 0x180

    if-nez v3, :cond_5

    invoke-virtual {v4, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0x100

    goto :goto_3

    :cond_4
    const/16 v3, 0x80

    :goto_3
    or-int/2addr v0, v3

    :cond_5
    and-int/lit16 v3, v9, 0xc00

    const/16 v16, 0x400

    const/16 v17, 0x800

    if-nez v3, :cond_7

    invoke-virtual {v4, v7}, LfC;->g(Z)Z

    move-result v3

    if-eqz v3, :cond_6

    move/from16 v3, v17

    goto :goto_4

    :cond_6
    move/from16 v3, v16

    :goto_4
    or-int/2addr v0, v3

    :cond_7
    and-int/lit16 v3, v9, 0x6000

    const/16 v18, 0x2000

    const/16 v19, 0x4000

    if-nez v3, :cond_9

    invoke-virtual {v4, v8}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8

    move/from16 v3, v19

    goto :goto_5

    :cond_8
    move/from16 v3, v18

    :goto_5
    or-int/2addr v0, v3

    :cond_9
    const/high16 v3, 0x30000

    and-int/2addr v3, v9

    if-nez v3, :cond_b

    move-object/from16 v3, p5

    invoke-virtual {v4, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_a

    const/high16 v20, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v20, 0x10000

    :goto_6
    or-int v0, v0, v20

    goto :goto_7

    :cond_b
    move-object/from16 v3, p5

    :goto_7
    const/high16 v20, 0x180000

    and-int v20, v9, v20

    move/from16 v15, p6

    if-nez v20, :cond_d

    invoke-virtual {v4, v15}, LfC;->d(I)Z

    move-result v21

    if-eqz v21, :cond_c

    const/high16 v21, 0x100000

    goto :goto_8

    :cond_c
    const/high16 v21, 0x80000

    :goto_8
    or-int v0, v0, v21

    :cond_d
    const/high16 v21, 0xc00000

    and-int v21, v9, v21

    const/4 v12, 0x1

    if-nez v21, :cond_f

    invoke-virtual {v4, v12}, LfC;->g(Z)Z

    move-result v21

    if-eqz v21, :cond_e

    const/high16 v21, 0x800000

    goto :goto_9

    :cond_e
    const/high16 v21, 0x400000

    :goto_9
    or-int v0, v0, v21

    :cond_f
    const/high16 v21, 0x6000000

    and-int v21, v9, v21

    move/from16 v12, p7

    if-nez v21, :cond_11

    invoke-virtual {v4, v12}, LfC;->d(I)Z

    move-result v23

    if-eqz v23, :cond_10

    const/high16 v23, 0x4000000

    goto :goto_a

    :cond_10
    const/high16 v23, 0x2000000

    :goto_a
    or-int v0, v0, v23

    :cond_11
    const/high16 v23, 0x30000000

    and-int v23, v9, v23

    const/4 v1, 0x1

    if-nez v23, :cond_13

    invoke-virtual {v4, v1}, LfC;->d(I)Z

    move-result v23

    if-eqz v23, :cond_12

    const/high16 v23, 0x20000000

    goto :goto_b

    :cond_12
    const/high16 v23, 0x10000000

    :goto_b
    or-int v0, v0, v23

    :cond_13
    and-int/lit8 v23, v10, 0x6

    move-object/from16 v1, p8

    if-nez v23, :cond_15

    invoke-virtual {v4, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v25

    if-eqz v25, :cond_14

    const/16 v25, 0x4

    goto :goto_c

    :cond_14
    const/16 v25, 0x2

    :goto_c
    or-int v25, v10, v25

    goto :goto_d

    :cond_15
    move/from16 v25, v10

    :goto_d
    and-int/lit8 v26, v10, 0x30

    const/4 v5, 0x0

    if-nez v26, :cond_17

    invoke-virtual {v4, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v26

    if-eqz v26, :cond_16

    const/16 v27, 0x20

    goto :goto_e

    :cond_16
    const/16 v27, 0x10

    :goto_e
    or-int v25, v25, v27

    :cond_17
    and-int/lit16 v5, v10, 0x180

    const/4 v14, 0x0

    if-nez v5, :cond_19

    invoke-virtual {v4, v14}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_18

    const/16 v20, 0x100

    goto :goto_f

    :cond_18
    const/16 v20, 0x80

    :goto_f
    or-int v25, v25, v20

    :cond_19
    and-int/lit16 v5, v10, 0xc00

    if-nez v5, :cond_1b

    move-object/from16 v5, p9

    invoke-virtual {v4, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_1a

    move/from16 v16, v17

    :cond_1a
    or-int v25, v25, v16

    goto :goto_10

    :cond_1b
    move-object/from16 v5, p9

    :goto_10
    and-int/lit16 v14, v10, 0x6000

    if-nez v14, :cond_1e

    const v14, 0x8000

    and-int/2addr v14, v10

    if-nez v14, :cond_1c

    invoke-virtual {v4, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v14

    goto :goto_11

    :cond_1c
    invoke-virtual {v4, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v14

    :goto_11
    if-eqz v14, :cond_1d

    move/from16 v18, v19

    :cond_1d
    or-int v25, v25, v18

    :cond_1e
    move/from16 v14, v25

    const v16, 0x12492493

    move/from16 v17, v0

    and-int v0, v17, v16

    const v1, 0x12492492

    if-ne v0, v1, :cond_20

    and-int/lit16 v0, v14, 0x2493

    const/16 v1, 0x2492

    if-eq v0, v1, :cond_1f

    goto :goto_12

    :cond_1f
    const/4 v0, 0x0

    goto :goto_13

    :cond_20
    :goto_12
    const/4 v0, 0x1

    :goto_13
    and-int/lit8 v1, v17, 0x1

    invoke-virtual {v4, v1, v0}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_46

    invoke-static {v2}, Luh0;->A(Lwd;)Z

    move-result v0

    sget-object v1, LWB;->a:LZ81;

    if-eqz v0, :cond_24

    const v0, 0x8ae5063

    invoke-virtual {v4, v0}, LfC;->Y(I)V

    and-int/lit8 v0, v17, 0x70

    const/16 v7, 0x20

    if-ne v0, v7, :cond_21

    const/4 v0, 0x1

    goto :goto_14

    :cond_21
    const/4 v0, 0x0

    :goto_14
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v0, :cond_22

    if-ne v7, v1, :cond_23

    :cond_22
    new-instance v7, Lk92;

    invoke-direct {v7, v2}, Lk92;-><init>(Lwd;)V

    invoke-virtual {v4, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_23
    check-cast v7, Lk92;

    const/4 v0, 0x0

    invoke-virtual {v4, v0}, LfC;->p(Z)V

    goto :goto_15

    :cond_24
    const/4 v0, 0x0

    const v7, 0x8af50dc

    invoke-virtual {v4, v7}, LfC;->Y(I)V

    invoke-virtual {v4, v0}, LfC;->p(Z)V

    const/4 v7, 0x0

    :goto_15
    invoke-static {v2}, Luh0;->A(Lwd;)Z

    move-result v0

    if-eqz v0, :cond_28

    const v0, 0x8b25723

    invoke-virtual {v4, v0}, LfC;->Y(I)V

    and-int/lit8 v0, v17, 0x70

    const/16 v3, 0x20

    if-ne v0, v3, :cond_25

    const/4 v0, 0x1

    goto :goto_16

    :cond_25
    const/4 v0, 0x0

    :goto_16
    invoke-virtual {v4, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_26

    if-ne v3, v1, :cond_27

    :cond_26
    new-instance v3, LV9;

    const/4 v0, 0x4

    invoke-direct {v3, v0, v7, v2}, LV9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v4, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_27
    check-cast v3, Lte0;

    const/4 v0, 0x0

    invoke-virtual {v4, v0}, LfC;->p(Z)V

    :goto_17
    move-object/from16 v16, v3

    goto :goto_19

    :cond_28
    const v0, 0x8b3d321

    invoke-virtual {v4, v0}, LfC;->Y(I)V

    and-int/lit8 v0, v17, 0x70

    const/16 v3, 0x20

    if-ne v0, v3, :cond_29

    const/4 v0, 0x1

    goto :goto_18

    :cond_29
    const/4 v0, 0x0

    :goto_18
    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_2a

    if-ne v3, v1, :cond_2b

    :cond_2a
    new-instance v3, LV7;

    const/16 v0, 0x15

    invoke-direct {v3, v2, v0}, LV7;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v4, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2b
    check-cast v3, Lte0;

    const/4 v0, 0x0

    invoke-virtual {v4, v0}, LfC;->p(Z)V

    goto :goto_17

    :goto_19
    if-eqz p3, :cond_33

    if-eqz v8, :cond_32

    sget-object v0, LAd;->a:Lkotlin/Pair;

    invoke-interface {v8}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2c

    goto/16 :goto_1d

    :cond_2c
    iget-object v0, v2, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    iget-object v3, v2, Lwd;->a:Ljava/util/List;

    if-eqz v3, :cond_2e

    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    invoke-direct {v2, v5}, Ljava/util/ArrayList;-><init>(I)V

    move-object v5, v3

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v5

    const/4 v9, 0x0

    :goto_1a
    if-ge v9, v5, :cond_2f

    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v18

    move-object/from16 v19, v3

    move-object/from16 v3, v18

    check-cast v3, Lvd;

    move/from16 v18, v5

    iget-object v5, v3, Lvd;->a:Ljava/lang/Object;

    move/from16 v24, v9

    iget v9, v3, Lvd;->c:I

    iget v10, v3, Lvd;->b:I

    iget-object v11, v3, Lvd;->d:Ljava/lang/String;

    instance-of v5, v5, Lq12;

    if-eqz v5, :cond_2d

    const-string v5, "androidx.compose.foundation.text.inlineContent"

    invoke-virtual {v5, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2d

    const/4 v5, 0x0

    invoke-static {v5, v0, v10, v9}, Lxd;->b(IIII)Z

    move-result v27

    if-eqz v27, :cond_2d

    new-instance v5, Lvd;

    iget-object v3, v3, Lvd;->a:Ljava/lang/Object;

    move/from16 v27, v0

    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation"

    invoke-static {v3, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Lq12;

    iget-object v0, v3, Lq12;->a:Ljava/lang/String;

    invoke-direct {v5, v11, v10, v9, v0}, Lvd;-><init>(Ljava/lang/String;IILjava/lang/Object;)V

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1b

    :cond_2d
    move/from16 v27, v0

    :goto_1b
    add-int/lit8 v9, v24, 0x1

    move-object/from16 v11, p10

    move/from16 v10, p13

    move/from16 v5, v18

    move-object/from16 v3, v19

    move/from16 v0, v27

    goto :goto_1a

    :cond_2e
    sget-object v2, Ls00;->a:Ls00;

    :cond_2f
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    move-object v5, v2

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v5

    const/4 v9, 0x0

    :goto_1c
    if-ge v9, v5, :cond_31

    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lvd;

    iget-object v11, v10, Lvd;->a:Ljava/lang/Object;

    move-object/from16 v18, v2

    iget v2, v10, Lvd;->c:I

    iget v10, v10, Lvd;->b:I

    invoke-interface {v8, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lzw0;

    move/from16 v19, v5

    if-eqz v11, :cond_30

    new-instance v5, Lvd;

    iget-object v8, v11, Lzw0;->a:Lho1;

    invoke-direct {v5, v8, v10, v2}, Lvd;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v5, Lvd;

    iget-object v8, v11, Lzw0;->b:LwB;

    invoke-direct {v5, v8, v10, v2}, Lvd;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_30
    add-int/lit8 v9, v9, 0x1

    move-object/from16 v8, p4

    move-object/from16 v2, v18

    move/from16 v5, v19

    goto :goto_1c

    :cond_31
    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1e

    :cond_32
    :goto_1d
    sget-object v2, LAd;->a:Lkotlin/Pair;

    :goto_1e
    const/4 v0, 0x0

    goto :goto_1f

    :cond_33
    new-instance v2, Lkotlin/Pair;

    const/4 v0, 0x0

    invoke-direct {v2, v0, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_1f
    iget-object v3, v2, Lkotlin/Pair;->a:Ljava/lang/Object;

    move-object/from16 v18, v3

    check-cast v18, Ljava/util/List;

    iget-object v2, v2, Lkotlin/Pair;->b:Ljava/lang/Object;

    move-object v8, v2

    check-cast v8, Ljava/util/List;

    if-eqz p3, :cond_35

    const v2, 0x8b8a5ec

    invoke-virtual {v4, v2}, LfC;->Y(I)V

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_34

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v2

    invoke-virtual {v4, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_34
    check-cast v2, LV31;

    const/4 v5, 0x0

    invoke-virtual {v4, v5}, LfC;->p(Z)V

    move-object v9, v2

    goto :goto_20

    :cond_35
    const/4 v5, 0x0

    const v2, 0x8b9fcbc    # 1.11937E-33f

    invoke-virtual {v4, v2}, LfC;->Y(I)V

    invoke-virtual {v4, v5}, LfC;->p(Z)V

    move-object v9, v0

    :goto_20
    if-eqz p3, :cond_38

    const v0, 0x8bb68fd

    invoke-virtual {v4, v0}, LfC;->Y(I)V

    invoke-virtual {v4, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_36

    if-ne v2, v1, :cond_37

    :cond_36
    new-instance v2, Lcb;

    const/4 v0, 0x3

    invoke-direct {v2, v9, v0}, Lcb;-><init>(LV31;I)V

    invoke-virtual {v4, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_37
    move-object v5, v2

    check-cast v5, Lkotlin/jvm/functions/Function1;

    const/4 v2, 0x0

    invoke-virtual {v4, v2}, LfC;->p(Z)V

    move-object/from16 v19, v5

    goto :goto_21

    :cond_38
    const/4 v2, 0x0

    const v3, 0x8bc7ffc

    invoke-virtual {v4, v3}, LfC;->Y(I)V

    invoke-virtual {v4, v2}, LfC;->p(Z)V

    move-object/from16 v19, v0

    :goto_21
    shr-int/lit8 v0, v17, 0x3

    and-int/lit8 v10, v0, 0xe

    shr-int/lit8 v0, v17, 0xc

    and-int/lit8 v0, v0, 0x70

    or-int/2addr v0, v10

    shl-int/lit8 v2, v14, 0x6

    and-int/lit16 v2, v2, 0x380

    or-int v5, v0, v2

    move-object/from16 v0, p1

    move-object/from16 v2, p8

    move-object v14, v1

    move/from16 v11, v17

    move-object/from16 v3, v18

    const/16 v23, 0x1

    move-object/from16 v1, p5

    invoke-static/range {v0 .. v5}, Lmn;->a(Lwd;LF92;LHb0;Ljava/util/List;LXB;I)V

    move-object v2, v0

    invoke-interface/range {v16 .. v16}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lwd;

    invoke-virtual {v4, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    and-int/lit16 v3, v11, 0x380

    const/16 v5, 0x100

    if-ne v3, v5, :cond_39

    const/4 v3, 0x1

    goto :goto_22

    :cond_39
    const/4 v3, 0x0

    :goto_22
    or-int/2addr v1, v3

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_3a

    if-ne v3, v14, :cond_3b

    :cond_3a
    new-instance v3, Ljn;

    const/4 v5, 0x0

    invoke-direct {v3, v7, v6, v5}, Ljn;-><init>(Lk92;Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v4, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_3b
    check-cast v3, Lkotlin/jvm/functions/Function1;

    move-object/from16 v11, p5

    move-object/from16 v17, p8

    move-object/from16 v21, p9

    move-object/from16 v22, p10

    move v1, v10

    move-object v5, v14

    move/from16 v16, v23

    const/4 v14, 0x1

    const/16 v20, 0x0

    move-object v10, v0

    move-object v0, v9

    move-object v9, v13

    move v13, v15

    move v15, v12

    move-object v12, v3

    const/4 v3, 0x2

    invoke-static/range {v9 .. v22}, LUv2;->n0(Lh11;Lwd;LF92;Lkotlin/jvm/functions/Function1;IZIILHb0;Ljava/util/List;Lkotlin/jvm/functions/Function1;LHz;Lkotlin/jvm/functions/Function1;LW62;)Lh11;

    move-result-object v10

    if-nez p3, :cond_3e

    const v0, 0x8ce8017

    invoke-virtual {v4, v0}, LfC;->Y(I)V

    invoke-virtual {v4, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_3d

    if-ne v3, v5, :cond_3c

    goto :goto_23

    :cond_3c
    const/4 v5, 0x0

    goto :goto_24

    :cond_3d
    :goto_23
    new-instance v3, Lkn;

    const/4 v5, 0x0

    invoke-direct {v3, v7, v5}, Lkn;-><init>(Lk92;I)V

    invoke-virtual {v4, v3}, LfC;->j0(Ljava/lang/Object;)V

    :goto_24
    check-cast v3, Lte0;

    new-instance v0, LUO0;

    invoke-direct {v0, v3, v5}, LUO0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v4, v5}, LfC;->p(Z)V

    goto :goto_25

    :cond_3e
    const v9, 0x8d13291

    invoke-virtual {v4, v9}, LfC;->Y(I)V

    invoke-virtual {v4, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v9, :cond_3f

    if-ne v11, v5, :cond_40

    :cond_3f
    new-instance v11, Lkn;

    const/4 v9, 0x1

    invoke-direct {v11, v7, v9}, Lkn;-><init>(Lk92;I)V

    invoke-virtual {v4, v11}, LfC;->j0(Ljava/lang/Object;)V

    :cond_40
    check-cast v11, Lte0;

    invoke-virtual {v4, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v9, :cond_41

    if-ne v12, v5, :cond_42

    :cond_41
    new-instance v12, Lab;

    invoke-direct {v12, v0, v3}, Lab;-><init>(LV31;I)V

    invoke-virtual {v4, v12}, LfC;->j0(Ljava/lang/Object;)V

    :cond_42
    check-cast v12, Lte0;

    new-instance v0, Lva;

    const/4 v9, 0x1

    invoke-direct {v0, v9, v11, v12}, Lva;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const/4 v5, 0x0

    invoke-virtual {v4, v5}, LfC;->p(Z)V

    :goto_25
    iget-wide v11, v4, LfC;->T:J

    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    invoke-virtual {v4}, LfC;->l()Lsn1;

    move-result-object v5

    invoke-static {v4, v10}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v9

    sget-object v10, LUB;->S8:LTB;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, LTB;->b:LQC;

    invoke-virtual {v4}, LfC;->c0()V

    iget-boolean v11, v4, LfC;->S:Z

    if-eqz v11, :cond_43

    invoke-virtual {v4, v10}, LfC;->k(Lte0;)V

    goto :goto_26

    :cond_43
    invoke-virtual {v4}, LfC;->m0()V

    :goto_26
    sget-object v10, LTB;->f:LAb;

    invoke-static {v4, v0, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->e:LAb;

    invoke-static {v4, v5, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget-object v3, LTB;->g:LAb;

    invoke-static {v4, v0, v3}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->h:Li3;

    invoke-static {v4, v0}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v0, LTB;->d:LAb;

    invoke-static {v4, v9, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    if-nez v7, :cond_44

    const v0, -0x19d78e09

    invoke-virtual {v4, v0}, LfC;->Y(I)V

    const/4 v5, 0x0

    :goto_27
    invoke-virtual {v4, v5}, LfC;->p(Z)V

    goto :goto_28

    :cond_44
    const/4 v5, 0x0

    const v0, -0x115988b6

    invoke-virtual {v4, v0}, LfC;->Y(I)V

    invoke-virtual {v7, v4, v5}, Lk92;->a(LXB;I)V

    goto :goto_27

    :goto_28
    if-nez v8, :cond_45

    const v0, -0x19d6c7af

    invoke-virtual {v4, v0}, LfC;->Y(I)V

    :goto_29
    invoke-virtual {v4, v5}, LfC;->p(Z)V

    const/4 v9, 0x1

    goto :goto_2a

    :cond_45
    const v0, -0x19d6c7ae

    invoke-virtual {v4, v0}, LfC;->Y(I)V

    invoke-static {v2, v8, v4, v1}, LAd;->a(Lwd;Ljava/util/List;LXB;I)V

    goto :goto_29

    :goto_2a
    invoke-virtual {v4, v9}, LfC;->p(Z)V

    goto :goto_2b

    :cond_46
    invoke-virtual {v4}, LfC;->R()V

    :goto_2b
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object v14

    if-eqz v14, :cond_47

    new-instance v0, Lgn;

    move-object/from16 v1, p0

    move/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v7, p6

    move/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move/from16 v12, p12

    move/from16 v13, p13

    move-object v3, v6

    move-object/from16 v6, p5

    invoke-direct/range {v0 .. v13}, Lgn;-><init>(Lh11;Lwd;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;LF92;IILHb0;Lkotlin/jvm/functions/Function1;LW62;II)V

    iput-object v0, v14, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_47
    return-void
.end method

.method public static final e0(LtI0;)Llk2;
    .locals 10

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LtI0;->v0()Llk2;

    move-result-object p0

    instance-of v0, p0, LW80;

    const/4 v1, 0x2

    const/16 v2, 0xa

    const-string v3, "getParameters(...)"

    const/4 v4, 0x0

    if-eqz v0, :cond_6

    move-object v0, p0

    check-cast v0, LW80;

    iget-object v5, v0, LW80;->b:LKU1;

    invoke-virtual {v5}, LtI0;->r0()Lig2;

    move-result-object v6

    invoke-interface {v6}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_2

    invoke-virtual {v5}, LtI0;->r0()Lig2;

    move-result-object v6

    invoke-interface {v6}, Lig2;->c()Lzx;

    move-result-object v6

    if-nez v6, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {v5}, LtI0;->r0()Lig2;

    move-result-object v6

    invoke-interface {v6}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v6

    invoke-static {v6, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Ljava/lang/Iterable;

    new-instance v7, Ljava/util/ArrayList;

    invoke-static {v6, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v8

    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_1

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LEg2;

    new-instance v9, LIZ1;

    invoke-direct {v9, v8}, LIZ1;-><init>(LEg2;)V

    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-static {v5, v7, v4, v1}, Lqh2;->k0(LKU1;Ljava/util/List;Ldg2;I)LKU1;

    move-result-object v5

    :cond_2
    :goto_1
    iget-object v0, v0, LW80;->c:LKU1;

    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v6

    invoke-interface {v6}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_5

    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v6

    invoke-interface {v6}, Lig2;->c()Lzx;

    move-result-object v6

    if-nez v6, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v6

    invoke-interface {v6}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v6

    invoke-static {v6, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    invoke-static {v6, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LEg2;

    new-instance v7, LIZ1;

    invoke-direct {v7, v6}, LIZ1;-><init>(LEg2;)V

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_4
    invoke-static {v0, v3, v4, v1}, Lqh2;->k0(LKU1;Ljava/util/List;Ldg2;I)LKU1;

    move-result-object v0

    :cond_5
    :goto_3
    invoke-static {v5, v0}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object v0

    goto :goto_5

    :cond_6
    instance-of v0, p0, LKU1;

    if-eqz v0, :cond_a

    move-object v0, p0

    check-cast v0, LKU1;

    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v5

    invoke-interface {v5}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_9

    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v5

    invoke-interface {v5}, Lig2;->c()Lzx;

    move-result-object v5

    if-nez v5, :cond_7

    goto :goto_5

    :cond_7
    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v5

    invoke-interface {v5}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v5

    invoke-static {v5, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    invoke-static {v5, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LEg2;

    new-instance v6, LIZ1;

    invoke-direct {v6, v5}, LIZ1;-><init>(LEg2;)V

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_8
    invoke-static {v0, v3, v4, v1}, Lqh2;->k0(LKU1;Ljava/util/List;Ldg2;I)LKU1;

    move-result-object v0

    :cond_9
    :goto_5
    invoke-static {v0, p0}, Lgw2;->H(Llk2;LtI0;)Llk2;

    move-result-object p0

    return-object p0

    :cond_a
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method

.method public static final f(Lh11;LxM0;Lrk1;ZLa90;ZLs9;Ll7;LKh;Ln7;LIh;Lkotlin/jvm/functions/Function1;LXB;III)V
    .locals 36

    move-object/from16 v1, p0

    move-object/from16 v3, p1

    move-object/from16 v5, p2

    move/from16 v4, p3

    move/from16 v0, p5

    move-object/from16 v14, p11

    move/from16 v15, p13

    move/from16 v2, p14

    move/from16 v6, p15

    move-object/from16 v7, p12

    check-cast v7, LfC;

    const v8, 0x37213af3

    invoke-virtual {v7, v8}, LfC;->a0(I)LfC;

    and-int/lit8 v8, v15, 0x6

    if-nez v8, :cond_1

    invoke-virtual {v7, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_0

    const/4 v8, 0x4

    goto :goto_0

    :cond_0
    const/4 v8, 0x2

    :goto_0
    or-int/2addr v8, v15

    goto :goto_1

    :cond_1
    move v8, v15

    :goto_1
    and-int/lit8 v11, v15, 0x30

    if-nez v11, :cond_3

    invoke-virtual {v7, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_2

    const/16 v11, 0x20

    goto :goto_2

    :cond_2
    const/16 v11, 0x10

    :goto_2
    or-int/2addr v8, v11

    :cond_3
    and-int/lit16 v11, v15, 0x180

    const/16 v16, 0x80

    if-nez v11, :cond_5

    invoke-virtual {v7, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_4

    const/16 v11, 0x100

    goto :goto_3

    :cond_4
    move/from16 v11, v16

    :goto_3
    or-int/2addr v8, v11

    :cond_5
    and-int/lit16 v11, v15, 0xc00

    const/4 v9, 0x0

    const/16 v18, 0x400

    if-nez v11, :cond_7

    invoke-virtual {v7, v9}, LfC;->g(Z)Z

    move-result v11

    if-eqz v11, :cond_6

    const/16 v11, 0x800

    goto :goto_4

    :cond_6
    move/from16 v11, v18

    :goto_4
    or-int/2addr v8, v11

    :cond_7
    and-int/lit16 v11, v15, 0x6000

    if-nez v11, :cond_9

    invoke-virtual {v7, v4}, LfC;->g(Z)Z

    move-result v11

    if-eqz v11, :cond_8

    const/16 v11, 0x4000

    goto :goto_5

    :cond_8
    const/16 v11, 0x2000

    :goto_5
    or-int/2addr v8, v11

    :cond_9
    const/high16 v11, 0x30000

    and-int/2addr v11, v15

    if-nez v11, :cond_b

    move-object/from16 v11, p4

    invoke-virtual {v7, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_a

    const/high16 v20, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v20, 0x10000

    :goto_6
    or-int v8, v8, v20

    goto :goto_7

    :cond_b
    move-object/from16 v11, p4

    :goto_7
    const/high16 v20, 0x180000

    and-int v21, v15, v20

    if-nez v21, :cond_d

    invoke-virtual {v7, v0}, LfC;->g(Z)Z

    move-result v21

    if-eqz v21, :cond_c

    const/high16 v21, 0x100000

    goto :goto_8

    :cond_c
    const/high16 v21, 0x80000

    :goto_8
    or-int v8, v8, v21

    :cond_d
    const/high16 v21, 0xc00000

    and-int v22, v15, v21

    move-object/from16 v9, p6

    if-nez v22, :cond_f

    invoke-virtual {v7, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_e

    const/high16 v23, 0x800000

    goto :goto_9

    :cond_e
    const/high16 v23, 0x400000

    :goto_9
    or-int v8, v8, v23

    :cond_f
    const/high16 v23, 0x6000000

    and-int v24, v15, v23

    if-nez v24, :cond_10

    const/high16 v24, 0x2000000

    or-int v8, v8, v24

    :cond_10
    and-int/lit16 v12, v6, 0x200

    const/high16 v25, 0x30000000

    if-eqz v12, :cond_11

    or-int v8, v8, v25

    move-object/from16 v13, p7

    goto :goto_b

    :cond_11
    and-int v26, v15, v25

    move-object/from16 v13, p7

    if-nez v26, :cond_13

    invoke-virtual {v7, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v27

    if-eqz v27, :cond_12

    const/high16 v27, 0x20000000

    goto :goto_a

    :cond_12
    const/high16 v27, 0x10000000

    :goto_a
    or-int v8, v8, v27

    :cond_13
    :goto_b
    and-int/lit16 v10, v6, 0x400

    if-eqz v10, :cond_14

    or-int/lit8 v28, v2, 0x6

    move/from16 v29, v28

    move/from16 v28, v8

    move-object/from16 v8, p8

    goto :goto_d

    :cond_14
    and-int/lit8 v28, v2, 0x6

    if-nez v28, :cond_16

    move/from16 v28, v8

    move-object/from16 v8, p8

    invoke-virtual {v7, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v29

    if-eqz v29, :cond_15

    const/16 v29, 0x4

    goto :goto_c

    :cond_15
    const/16 v29, 0x2

    :goto_c
    or-int v29, v2, v29

    goto :goto_d

    :cond_16
    move/from16 v28, v8

    move-object/from16 v8, p8

    move/from16 v29, v2

    :goto_d
    and-int/lit16 v8, v6, 0x800

    if-eqz v8, :cond_17

    or-int/lit8 v29, v29, 0x30

    move/from16 v30, v8

    :goto_e
    move/from16 v8, v29

    goto :goto_10

    :cond_17
    and-int/lit8 v30, v2, 0x30

    if-nez v30, :cond_19

    move/from16 v30, v8

    move-object/from16 v8, p9

    invoke-virtual {v7, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v31

    if-eqz v31, :cond_18

    const/16 v19, 0x20

    goto :goto_f

    :cond_18
    const/16 v19, 0x10

    :goto_f
    or-int v29, v29, v19

    goto :goto_e

    :cond_19
    move/from16 v30, v8

    move-object/from16 v8, p9

    goto :goto_e

    :goto_10
    and-int/lit16 v9, v6, 0x1000

    if-eqz v9, :cond_1b

    or-int/lit16 v8, v8, 0x180

    :cond_1a
    move-object/from16 v6, p10

    goto :goto_11

    :cond_1b
    and-int/lit16 v6, v2, 0x180

    if-nez v6, :cond_1a

    move-object/from16 v6, p10

    invoke-virtual {v7, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_1c

    const/16 v16, 0x100

    :cond_1c
    or-int v8, v8, v16

    :goto_11
    and-int/lit16 v6, v2, 0xc00

    if-nez v6, :cond_1e

    invoke-virtual {v7, v14}, LfC;->h(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1d

    const/16 v18, 0x800

    :cond_1d
    or-int v8, v8, v18

    :cond_1e
    const v6, 0x12492493

    and-int v6, v28, v6

    const v2, 0x12492492

    const/16 v16, 0x1

    if-ne v6, v2, :cond_20

    and-int/lit16 v2, v8, 0x493

    const/16 v6, 0x492

    if-eq v2, v6, :cond_1f

    goto :goto_12

    :cond_1f
    const/4 v2, 0x0

    goto :goto_13

    :cond_20
    :goto_12
    move/from16 v2, v16

    :goto_13
    and-int/lit8 v6, v28, 0x1

    invoke-virtual {v7, v6, v2}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_57

    invoke-virtual {v7}, LfC;->T()V

    and-int/lit8 v2, v15, 0x1

    const v6, -0xe000001

    const/16 v18, 0x0

    if-eqz v2, :cond_22

    invoke-virtual {v7}, LfC;->y()Z

    move-result v2

    if-eqz v2, :cond_21

    goto :goto_14

    :cond_21
    invoke-virtual {v7}, LfC;->R()V

    and-int v2, v28, v6

    move-object/from16 v6, p8

    move v9, v8

    move-object v12, v13

    move-object/from16 v13, p9

    move-object/from16 v8, p10

    goto :goto_18

    :cond_22
    :goto_14
    and-int v2, v28, v6

    if-eqz v12, :cond_23

    move-object/from16 v13, v18

    :cond_23
    if-eqz v10, :cond_24

    move-object/from16 v6, v18

    goto :goto_15

    :cond_24
    move-object/from16 v6, p8

    :goto_15
    if-eqz v30, :cond_25

    move-object/from16 v10, v18

    goto :goto_16

    :cond_25
    move-object/from16 v10, p9

    :goto_16
    if-eqz v9, :cond_26

    move v9, v8

    move-object v12, v13

    move-object/from16 v8, v18

    :goto_17
    move-object v13, v10

    goto :goto_18

    :cond_26
    move v9, v8

    move-object v12, v13

    move-object/from16 v8, p10

    goto :goto_17

    :goto_18
    invoke-virtual {v7}, LfC;->q()V

    shr-int/lit8 v19, v2, 0x3

    and-int/lit8 v10, v19, 0xe

    shr-int/lit8 v28, v9, 0x6

    and-int/lit8 v28, v28, 0x70

    or-int v28, v10, v28

    move/from16 p7, v2

    invoke-static {v14, v7}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v2

    and-int/lit8 v29, v28, 0xe

    move/from16 p8, v9

    xor-int/lit8 v9, v29, 0x6

    move/from16 p9, v10

    const/4 v10, 0x4

    if-le v9, v10, :cond_27

    invoke-virtual {v7, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_28

    :cond_27
    and-int/lit8 v9, v28, 0x6

    if-ne v9, v10, :cond_29

    :cond_28
    move/from16 v9, v16

    goto :goto_19

    :cond_29
    const/4 v9, 0x0

    :goto_19
    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    sget-object v14, LWB;->a:LZ81;

    if-nez v9, :cond_2a

    if-ne v10, v14, :cond_2b

    :cond_2a
    new-instance v9, LPK0;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    new-instance v10, LLl1;

    const v11, 0x7fffffff

    invoke-direct {v10, v11}, LLl1;-><init>(I)V

    iput-object v10, v9, LPK0;->a:LLl1;

    new-instance v10, LLl1;

    invoke-direct {v10, v11}, LLl1;-><init>(I)V

    iput-object v10, v9, LPK0;->b:LLl1;

    sget-object v10, LeZ;->h:LeZ;

    new-instance v11, Lab;

    const/16 v15, 0x9

    invoke-direct {v11, v2, v15}, Lab;-><init>(LV31;I)V

    invoke-static {v11, v10}, Lje0;->u(Lte0;LbX1;)LrR;

    move-result-object v2

    new-instance v11, Lrl;

    const/4 v15, 0x5

    invoke-direct {v11, v2, v3, v9, v15}, Lrl;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v11, v10}, Lje0;->u(Lte0;LbX1;)LrR;

    move-result-object v32

    new-instance v28, LqK0;

    const/16 v29, 0x0

    const/16 v30, 0x2

    const-class v31, Ld02;

    const-string v33, "value"

    const-string v34, "getValue()Ljava/lang/Object;"

    invoke-direct/range {v28 .. v34}, LqK0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v10, v28

    invoke-virtual {v7, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2b
    move-object v2, v10

    check-cast v2, LcF0;

    shr-int/lit8 v9, p7, 0x9

    and-int/lit8 v10, v9, 0x70

    or-int v10, p9, v10

    and-int/lit8 v11, v10, 0xe

    xor-int/lit8 v11, v11, 0x6

    const/4 v15, 0x4

    if-le v11, v15, :cond_2c

    invoke-virtual {v7, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_2d

    :cond_2c
    and-int/lit8 v11, v10, 0x6

    if-ne v11, v15, :cond_2e

    :cond_2d
    move/from16 v11, v16

    goto :goto_1a

    :cond_2e
    const/4 v11, 0x0

    :goto_1a
    and-int/lit8 v27, v10, 0x70

    xor-int/lit8 v15, v27, 0x30

    move-object/from16 p9, v2

    const/16 v2, 0x20

    if-le v15, v2, :cond_2f

    invoke-virtual {v7, v4}, LfC;->g(Z)Z

    move-result v15

    if-nez v15, :cond_30

    :cond_2f
    and-int/lit8 v10, v10, 0x30

    if-ne v10, v2, :cond_31

    :cond_30
    move/from16 v2, v16

    goto :goto_1b

    :cond_31
    const/4 v2, 0x0

    :goto_1b
    or-int/2addr v2, v11

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v2, :cond_32

    if-ne v10, v14, :cond_33

    :cond_32
    new-instance v10, LbM0;

    invoke-direct {v10, v3, v4}, LbM0;-><init>(LxM0;Z)V

    invoke-virtual {v7, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_33
    move-object v15, v10

    check-cast v15, LZL0;

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v14, :cond_34

    invoke-static {v7}, LGz0;->H(LXB;)LSG;

    move-result-object v2

    invoke-virtual {v7, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_34
    check-cast v2, LSG;

    sget-object v10, LTC;->g:LD02;

    invoke-virtual {v7, v10}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lqi0;

    sget-object v11, LTC;->v:LYC;

    invoke-virtual {v7, v11}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Boolean;

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v11

    if-nez v11, :cond_35

    sget-object v18, LS02;->a:Lxh1;

    :cond_35
    move-object/from16 v11, v18

    const v18, 0xfff0

    and-int v18, p7, v18

    const/high16 v27, 0x380000

    and-int v9, v9, v27

    or-int v9, v18, v9

    shl-int/lit8 v18, p8, 0x12

    const/high16 v29, 0x1c00000

    and-int v30, v18, v29

    or-int v9, v9, v30

    const/high16 v30, 0xe000000

    and-int v18, v18, v30

    or-int v9, v9, v18

    shl-int/lit8 v18, p8, 0x1b

    const/high16 v31, 0x70000000

    and-int v18, v18, v31

    or-int v9, v9, v18

    and-int/lit8 v18, v9, 0x70

    move-object/from16 p7, v2

    xor-int/lit8 v2, v18, 0x30

    const/16 v0, 0x20

    if-le v2, v0, :cond_36

    invoke-virtual {v7, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_37

    :cond_36
    and-int/lit8 v2, v9, 0x30

    if-ne v2, v0, :cond_38

    :cond_37
    move/from16 v0, v16

    goto :goto_1c

    :cond_38
    const/4 v0, 0x0

    :goto_1c
    and-int/lit16 v2, v9, 0x380

    xor-int/lit16 v2, v2, 0x180

    move/from16 p8, v0

    const/16 v0, 0x100

    if-le v2, v0, :cond_39

    invoke-virtual {v7, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3a

    :cond_39
    and-int/lit16 v2, v9, 0x180

    if-ne v2, v0, :cond_3b

    :cond_3a
    move/from16 v0, v16

    goto :goto_1d

    :cond_3b
    const/4 v0, 0x0

    :goto_1d
    or-int v0, p8, v0

    and-int/lit16 v2, v9, 0x1c00

    xor-int/lit16 v2, v2, 0xc00

    move/from16 p8, v0

    const/16 v0, 0x800

    if-le v2, v0, :cond_3c

    const/4 v2, 0x0

    invoke-virtual {v7, v2}, LfC;->g(Z)Z

    move-result v17

    if-nez v17, :cond_3d

    :cond_3c
    and-int/lit16 v2, v9, 0xc00

    if-ne v2, v0, :cond_3e

    :cond_3d
    move/from16 v2, v16

    goto :goto_1e

    :cond_3e
    const/4 v2, 0x0

    :goto_1e
    or-int v0, p8, v2

    const v2, 0xe000

    and-int/2addr v2, v9

    xor-int/lit16 v2, v2, 0x6000

    move/from16 p8, v0

    const/16 v0, 0x4000

    if-le v2, v0, :cond_3f

    invoke-virtual {v7, v4}, LfC;->g(Z)Z

    move-result v2

    if-nez v2, :cond_40

    :cond_3f
    and-int/lit16 v2, v9, 0x6000

    if-ne v2, v0, :cond_41

    :cond_40
    move/from16 v2, v16

    goto :goto_1f

    :cond_41
    const/4 v2, 0x0

    :goto_1f
    or-int v0, p8, v2

    const/4 v2, 0x0

    invoke-virtual {v7, v2}, LfC;->d(I)Z

    move-result v17

    or-int v0, v0, v17

    and-int v17, v9, v27

    xor-int v2, v17, v20

    move/from16 p8, v0

    const/high16 v0, 0x100000

    if-le v2, v0, :cond_42

    invoke-virtual {v7, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_43

    :cond_42
    and-int v2, v9, v20

    if-ne v2, v0, :cond_44

    :cond_43
    move/from16 v2, v16

    goto :goto_20

    :cond_44
    const/4 v2, 0x0

    :goto_20
    or-int v0, p8, v2

    and-int v2, v9, v29

    xor-int v2, v2, v21

    move/from16 p8, v0

    const/high16 v0, 0x800000

    if-le v2, v0, :cond_45

    invoke-virtual {v7, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_46

    :cond_45
    and-int v2, v9, v21

    if-ne v2, v0, :cond_47

    :cond_46
    move/from16 v2, v16

    goto :goto_21

    :cond_47
    const/4 v2, 0x0

    :goto_21
    or-int v0, p8, v2

    and-int v2, v9, v30

    xor-int v2, v2, v23

    move/from16 p8, v0

    const/high16 v0, 0x4000000

    if-le v2, v0, :cond_48

    invoke-virtual {v7, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_49

    :cond_48
    and-int v2, v9, v23

    if-ne v2, v0, :cond_4a

    :cond_49
    move/from16 v2, v16

    goto :goto_22

    :cond_4a
    const/4 v2, 0x0

    :goto_22
    or-int v0, p8, v2

    and-int v2, v9, v31

    xor-int v2, v2, v25

    move/from16 p8, v0

    const/high16 v0, 0x20000000

    if-le v2, v0, :cond_4b

    invoke-virtual {v7, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4c

    :cond_4b
    and-int v2, v9, v25

    if-ne v2, v0, :cond_4d

    :cond_4c
    move/from16 v2, v16

    goto :goto_23

    :cond_4d
    const/4 v2, 0x0

    :goto_23
    or-int v0, p8, v2

    invoke-virtual {v7, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v7, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_4f

    if-ne v2, v14, :cond_4e

    goto :goto_24

    :cond_4e
    move-object/from16 v11, p9

    move-object v10, v6

    move-object v0, v7

    move-object/from16 v18, v8

    move-object/from16 p7, v15

    const/4 v15, 0x4

    goto :goto_25

    :cond_4f
    :goto_24
    new-instance v2, LnM0;

    move-object/from16 v9, p7

    move-object v0, v7

    move-object/from16 p7, v15

    const/4 v15, 0x4

    move-object v7, v6

    move-object/from16 v6, p9

    invoke-direct/range {v2 .. v13}, LnM0;-><init>(LxM0;ZLrk1;LcF0;LKh;LIh;LSG;Lqi0;Lxh1;Ll7;Ln7;)V

    move-object v11, v6

    move-object v10, v7

    move-object/from16 v18, v8

    invoke-virtual {v0, v2}, LfC;->j0(Ljava/lang/Object;)V

    :goto_25
    move-object/from16 v17, v2

    check-cast v17, LGL0;

    if-eqz p3, :cond_50

    sget-object v2, LFg1;->a:LFg1;

    :goto_26
    move-object v4, v2

    goto :goto_27

    :cond_50
    sget-object v2, LFg1;->b:LFg1;

    goto :goto_26

    :goto_27
    if-eqz p5, :cond_56

    const v2, -0x7bcec0e8

    invoke-virtual {v0, v2}, LfC;->Y(I)V

    and-int/lit8 v2, v19, 0xe

    xor-int/lit8 v2, v2, 0x6

    if-le v2, v15, :cond_51

    invoke-virtual {v0, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_52

    :cond_51
    and-int/lit8 v2, v19, 0x6

    if-ne v2, v15, :cond_53

    :cond_52
    move/from16 v9, v16

    :goto_28
    const/4 v2, 0x0

    goto :goto_29

    :cond_53
    const/4 v9, 0x0

    goto :goto_28

    :goto_29
    invoke-virtual {v0, v2}, LfC;->d(I)Z

    move-result v5

    or-int v2, v9, v5

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_54

    if-ne v5, v14, :cond_55

    :cond_54
    new-instance v5, LhM0;

    invoke-direct {v5, v3}, LhM0;-><init>(LxM0;)V

    invoke-virtual {v0, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_55
    check-cast v5, LhM0;

    iget-object v2, v3, LxM0;->o:LxZ1;

    invoke-static {v5, v2, v4}, Lje0;->D(LwL0;LxZ1;LFg1;)Lh11;

    move-result-object v2

    const/4 v5, 0x0

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    goto :goto_2a

    :cond_56
    const/4 v5, 0x0

    const v2, -0x7bc835d1

    invoke-virtual {v0, v2}, LfC;->Y(I)V

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    sget-object v2, Le11;->a:Le11;

    :goto_2a
    iget-object v5, v3, LxM0;->l:LEK0;

    invoke-interface {v1, v5}, Lh11;->then(Lh11;)Lh11;

    move-result-object v5

    iget-object v6, v3, LxM0;->m:Lpl;

    invoke-interface {v5, v6}, Lh11;->then(Lh11;)Lh11;

    move-result-object v5

    move/from16 v6, p5

    move-object/from16 v7, p7

    invoke-static {v5, v11, v7, v4, v6}, Lrh0;->E(Lh11;LcF0;LZL0;LFg1;Z)Lh11;

    move-result-object v5

    invoke-interface {v5, v2}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    iget-object v5, v3, LxM0;->n:LBL0;

    iget-object v5, v5, LBL0;->i:Ljava/lang/Object;

    check-cast v5, Lh11;

    invoke-interface {v2, v5}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    iget-object v8, v3, LxM0;->g:Lt31;

    const/4 v9, 0x0

    move-object/from16 v7, p4

    move-object/from16 v5, p6

    invoke-static/range {v2 .. v9}, Laz0;->G(Lh11;LdO1;LFg1;Ls9;ZLa90;Lt31;Lzk1;)Lh11;

    move-result-object v2

    move-object v8, v3

    iget-object v4, v8, LxM0;->p:LSL0;

    const/4 v7, 0x0

    move-object v6, v0

    move-object v3, v2

    move-object v2, v11

    move-object/from16 v5, v17

    invoke-static/range {v2 .. v7}, LGa2;->c(Lte0;Lh11;LSL0;LGL0;LXB;I)V

    move-object v9, v10

    move-object v10, v13

    move-object/from16 v11, v18

    goto :goto_2b

    :cond_57
    move-object v8, v3

    move-object v0, v7

    invoke-virtual {v0}, LfC;->R()V

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object v12, v13

    :goto_2b
    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_58

    move-object v2, v0

    new-instance v0, LlM0;

    move-object/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v13, p13

    move/from16 v14, p14

    move/from16 v15, p15

    move-object/from16 v35, v2

    move-object v2, v8

    move-object v8, v12

    move-object/from16 v12, p11

    invoke-direct/range {v0 .. v15}, LlM0;-><init>(Lh11;LxM0;Lrk1;ZLa90;ZLs9;Ll7;LKh;Ln7;LIh;Lkotlin/jvm/functions/Function1;III)V

    move-object/from16 v2, v35

    iput-object v0, v2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_58
    return-void
.end method

.method public static f0(Lo41;Ljava/util/Collection;Ljava/util/Collection;Ldx;LO10;LAj1;Z)Ljava/util/LinkedHashSet;
    .locals 2

    const/4 v0, 0x0

    if-eqz p0, :cond_4

    if-eqz p1, :cond_3

    if-eqz p3, :cond_2

    if-eqz p4, :cond_1

    if-eqz p5, :cond_0

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    move-object v1, p4

    move-object p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    move-object p0, p5

    new-instance p5, LFR;

    invoke-direct {p5, v1, v0, p6}, LFR;-><init>(LO10;Ljava/util/LinkedHashSet;Z)V

    invoke-virtual/range {p0 .. p5}, LAj1;->h(Lo41;Ljava/util/Collection;Ljava/util/Collection;Ldx;LK8;)V

    return-object v0

    :cond_0
    const/16 p0, 0x11

    invoke-static {p0}, LUv2;->a(I)V

    throw v0

    :cond_1
    const/16 p0, 0x10

    invoke-static {p0}, LUv2;->a(I)V

    throw v0

    :cond_2
    const/16 p0, 0xf

    invoke-static {p0}, LUv2;->a(I)V

    throw v0

    :cond_3
    const/16 p0, 0xd

    invoke-static {p0}, LUv2;->a(I)V

    throw v0

    :cond_4
    const/16 p0, 0xc

    invoke-static {p0}, LUv2;->a(I)V

    throw v0
.end method

.method public static final g(JJ)LiE1;
    .locals 8

    new-instance v0, LiE1;

    const/16 v1, 0x20

    shr-long v2, p0, v1

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    const-wide v4, 0xffffffffL

    and-long/2addr p0, v4

    long-to-int p0, p0

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    shr-long v6, p2, v1

    long-to-int v1, v6

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    add-float/2addr v1, v2

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p0

    and-long/2addr p2, v4

    long-to-int p2, p2

    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p2

    add-float/2addr p2, p0

    invoke-direct {v0, v3, p1, v1, p2}, LiE1;-><init>(FFFF)V

    return-object v0
.end method

.method public static g0(Lo41;Ljava/util/AbstractCollection;Ljava/util/Collection;Ldx;LO10;LAj1;)Ljava/util/LinkedHashSet;
    .locals 8

    const/4 v0, 0x0

    if-eqz p0, :cond_3

    if-eqz p3, :cond_2

    if-eqz p4, :cond_1

    if-eqz p5, :cond_0

    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-static/range {v1 .. v7}, LUv2;->f0(Lo41;Ljava/util/Collection;Ljava/util/Collection;Ldx;LO10;LAj1;Z)Ljava/util/LinkedHashSet;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x5

    invoke-static {p0}, LUv2;->a(I)V

    throw v0

    :cond_1
    const/4 p0, 0x4

    invoke-static {p0}, LUv2;->a(I)V

    throw v0

    :cond_2
    const/4 p0, 0x3

    invoke-static {p0}, LUv2;->a(I)V

    throw v0

    :cond_3
    const/4 p0, 0x0

    invoke-static {p0}, LUv2;->a(I)V

    throw v0
.end method

.method public static final h(LsF0;Z)LAt;
    .locals 6

    sget-object v0, LrE0;->a:LcG1;

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object v1

    iget-object v1, v1, LxF0;->i:Ljava/lang/String;

    invoke-virtual {v0, v1}, LcG1;->c(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p0, Lra2;->a:Lra2;

    return-object p0

    :cond_0
    sget-object v0, LtK1;->a:Lkx;

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object v0

    invoke-virtual {v0}, LxF0;->v()Lzt1;

    move-result-object v0

    invoke-static {v0}, LtK1;->b(Lzt1;)LIK1;

    move-result-object v0

    instance-of v1, v0, LrD0;

    const/4 v2, 0x0

    if-eqz v1, :cond_e

    check-cast v0, LrD0;

    iget-object v1, v0, LrD0;->i:Lq41;

    iget-object v0, v0, LrD0;->h:LyD0;

    const/4 v3, 0x0

    if-eqz p1, :cond_2

    invoke-virtual {v0}, LyD0;->g()Z

    move-result v4

    if-eqz v4, :cond_1

    iget-object v0, v0, LyD0;->e:LwD0;

    goto :goto_0

    :cond_1
    move-object v0, v3

    goto :goto_0

    :cond_2
    iget v4, v0, LyD0;->b:I

    const/16 v5, 0x8

    and-int/2addr v4, v5

    if-ne v4, v5, :cond_1

    iget-object v0, v0, LyD0;->f:LwD0;

    :goto_0
    if-eqz v0, :cond_3

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object v3

    iget-object v3, v3, LxF0;->g:LrE0;

    iget v4, v0, LwD0;->c:I

    invoke-interface {v1, v4}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v4

    iget v0, v0, LwD0;->d:I

    invoke-interface {v1, v0}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v4, v0}, LrE0;->n(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v3

    :cond_3
    if-nez v3, :cond_8

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object v0

    invoke-virtual {v0}, LxF0;->v()Lzt1;

    move-result-object v0

    invoke-static {v0}, Lxw0;->e(LPl2;)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object v0

    invoke-virtual {v0}, LxF0;->v()Lzt1;

    move-result-object v0

    invoke-interface {v0}, LQY0;->getVisibility()LJR;

    move-result-object v0

    sget-object v1, LKR;->d:LJR;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object p1

    invoke-virtual {p1}, LxF0;->v()Lzt1;

    move-result-object p1

    invoke-interface {p1}, LlM;->f()LlM;

    move-result-object p1

    invoke-static {p1}, Ls81;->l0(LlM;)Ljava/lang/Class;

    move-result-object p1

    if-eqz p1, :cond_5

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object v0

    invoke-virtual {v0}, LxF0;->v()Lzt1;

    move-result-object v0

    invoke-static {p1, v0}, Ls81;->G(Ljava/lang/Class;Lmt;)Ljava/lang/reflect/Method;

    move-result-object p1

    invoke-virtual {p0}, LsF0;->s()Z

    move-result v0

    if-eqz v0, :cond_4

    new-instance v0, Lvy0;

    invoke-static {p0}, LUv2;->D(LsF0;)Ljava/lang/Object;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lvy0;-><init>(Ljava/lang/Object;Ljava/lang/reflect/Method;)V

    goto/16 :goto_3

    :cond_4
    new-instance v0, Lwy0;

    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v1

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, p1, v1}, Lxy0;-><init>(Ljava/lang/reflect/Method;Ljava/util/List;)V

    goto/16 :goto_3

    :cond_5
    new-instance p1, LpI0;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Underlying property of inline class "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, " should have a field"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, LpI0;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object v0

    iget-object v0, v0, LxF0;->k:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Field;

    if-eqz v0, :cond_7

    invoke-static {p0, p1, v0}, LUv2;->s(LsF0;ZLjava/lang/reflect/Field;)LRt;

    move-result-object v0

    goto/16 :goto_3

    :cond_7
    new-instance p1, LpI0;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "No accessors or field is found for property "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, LpI0;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getModifiers()I

    move-result p1

    invoke-static {p1}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result p1

    if-nez p1, :cond_a

    invoke-virtual {p0}, LsF0;->s()Z

    move-result p1

    if-eqz p1, :cond_9

    new-instance p1, LLt;

    invoke-static {p0}, LUv2;->D(LsF0;)Ljava/lang/Object;

    move-result-object v0

    invoke-direct {p1, v0, v3}, LLt;-><init>(Ljava/lang/Object;Ljava/lang/reflect/Method;)V

    :goto_1
    move-object v0, p1

    goto/16 :goto_3

    :cond_9
    new-instance p1, LPt;

    invoke-direct {p1, v3, v2}, LPt;-><init>(Ljava/lang/reflect/Method;I)V

    goto :goto_1

    :cond_a
    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object p1

    invoke-virtual {p1}, LxF0;->v()Lzt1;

    move-result-object p1

    invoke-interface {p1}, Lrd;->getAnnotations()LUd;

    move-result-object p1

    sget-object v0, Lil2;->a:LRc0;

    invoke-interface {p1, v0}, LUd;->M(LRc0;)Z

    move-result p1

    if-eqz p1, :cond_c

    invoke-virtual {p0}, LsF0;->s()Z

    move-result p1

    if-eqz p1, :cond_b

    new-instance p1, LMt;

    invoke-direct {p1, v3}, LMt;-><init>(Ljava/lang/reflect/Method;)V

    goto :goto_1

    :cond_b
    new-instance p1, LPt;

    const/4 v0, 0x1

    invoke-direct {p1, v3, v0}, LPt;-><init>(Ljava/lang/reflect/Method;I)V

    goto :goto_1

    :cond_c
    invoke-virtual {p0}, LsF0;->s()Z

    move-result p1

    if-eqz p1, :cond_d

    new-instance p1, LNt;

    invoke-static {p0}, LUv2;->D(LsF0;)Ljava/lang/Object;

    move-result-object v0

    invoke-direct {p1, v3, v2, v0}, LNt;-><init>(Ljava/lang/reflect/Method;ZLjava/lang/Object;)V

    goto :goto_1

    :cond_d
    new-instance p1, LPt;

    const/4 v0, 0x2

    invoke-direct {p1, v3, v0}, LPt;-><init>(Ljava/lang/reflect/Method;I)V

    goto :goto_1

    :cond_e
    instance-of v1, v0, LpD0;

    if-eqz v1, :cond_f

    check-cast v0, LpD0;

    iget-object v0, v0, LpD0;->f:Ljava/lang/reflect/Field;

    invoke-static {p0, p1, v0}, LUv2;->s(LsF0;ZLjava/lang/reflect/Field;)LRt;

    move-result-object v0

    goto :goto_3

    :cond_f
    instance-of v1, v0, LqD0;

    if-eqz v1, :cond_13

    if-eqz p1, :cond_10

    check-cast v0, LqD0;

    iget-object p1, v0, LqD0;->f:Ljava/lang/reflect/Method;

    goto :goto_2

    :cond_10
    check-cast v0, LqD0;

    iget-object p1, v0, LqD0;->g:Ljava/lang/reflect/Method;

    if-eqz p1, :cond_12

    :goto_2
    invoke-virtual {p0}, LsF0;->s()Z

    move-result v0

    if-eqz v0, :cond_11

    new-instance v0, LLt;

    invoke-static {p0}, LUv2;->D(LsF0;)Ljava/lang/Object;

    move-result-object v1

    invoke-direct {v0, v1, p1}, LLt;-><init>(Ljava/lang/Object;Ljava/lang/reflect/Method;)V

    goto :goto_3

    :cond_11
    new-instance v0, LPt;

    invoke-direct {v0, p1, v2}, LPt;-><init>(Ljava/lang/reflect/Method;I)V

    :goto_3
    invoke-virtual {p0}, LsF0;->t()Ltt1;

    move-result-object p0

    invoke-static {p0, v0, v2}, Ls81;->v(Lmt;LAt;Z)LAt;

    move-result-object p0

    return-object p0

    :cond_12
    new-instance p0, LpI0;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "No source found for setter of Java method property: "

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, LqD0;->f:Ljava/lang/reflect/Method;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LpI0;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_13
    instance-of v1, v0, LsD0;

    if-eqz v1, :cond_18

    if-eqz p1, :cond_14

    check-cast v0, LsD0;

    iget-object p1, v0, LsD0;->f:LgD0;

    goto :goto_4

    :cond_14
    check-cast v0, LsD0;

    iget-object p1, v0, LsD0;->g:LgD0;

    if-eqz p1, :cond_17

    :goto_4
    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object v0

    iget-object v0, v0, LxF0;->g:LrE0;

    iget-object p1, p1, LgD0;->c:LiD0;

    iget-object v1, p1, LiD0;->f:Ljava/lang/String;

    iget-object p1, p1, LiD0;->g:Ljava/lang/String;

    invoke-virtual {v0, v1, p1}, LrE0;->n(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object p1

    if-eqz p1, :cond_16

    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getModifiers()I

    move-result v0

    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    invoke-virtual {p0}, LsF0;->s()Z

    move-result v0

    if-eqz v0, :cond_15

    new-instance v0, LLt;

    invoke-static {p0}, LUv2;->D(LsF0;)Ljava/lang/Object;

    move-result-object p0

    invoke-direct {v0, p0, p1}, LLt;-><init>(Ljava/lang/Object;Ljava/lang/reflect/Method;)V

    return-object v0

    :cond_15
    new-instance p0, LPt;

    invoke-direct {p0, p1, v2}, LPt;-><init>(Ljava/lang/reflect/Method;I)V

    return-object p0

    :cond_16
    new-instance p1, LpI0;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "No accessor found for property "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, LpI0;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_17
    new-instance p1, LpI0;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "No setter found for property "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, LpI0;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_18
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method

.method public static h0(Lo41;Ljava/util/Collection;Ljava/util/AbstractCollection;LUK0;LO10;LAj1;)Ljava/util/LinkedHashSet;
    .locals 8

    const/4 v0, 0x0

    if-eqz p0, :cond_4

    if-eqz p1, :cond_3

    if-eqz p3, :cond_2

    if-eqz p4, :cond_1

    if-eqz p5, :cond_0

    const/4 v7, 0x1

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-static/range {v1 .. v7}, LUv2;->f0(Lo41;Ljava/util/Collection;Ljava/util/Collection;Ldx;LO10;LAj1;Z)Ljava/util/LinkedHashSet;

    move-result-object p0

    return-object p0

    :cond_0
    const/16 p0, 0xb

    invoke-static {p0}, LUv2;->a(I)V

    throw v0

    :cond_1
    const/16 p0, 0xa

    invoke-static {p0}, LUv2;->a(I)V

    throw v0

    :cond_2
    const/16 p0, 0x9

    invoke-static {p0}, LUv2;->a(I)V

    throw v0

    :cond_3
    const/4 p0, 0x7

    invoke-static {p0}, LUv2;->a(I)V

    throw v0

    :cond_4
    const/4 p0, 0x6

    invoke-static {p0}, LUv2;->a(I)V

    throw v0
.end method

.method public static final i(Ljava/util/List;Lte0;)Ljava/util/ArrayList;
    .locals 9

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_3

    new-instance p1, Ljava/util/ArrayList;

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    move-object v0, p0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_2

    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LiX0;

    invoke-interface {v3}, LSy0;->t()Ljava/lang/Object;

    move-result-object v4

    const-string v5, "null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier"

    invoke-static {v4, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Lw92;

    iget-object v4, v4, Lw92;->a:Lzg;

    iget-object v5, v4, Lzg;->b:Ljava/lang/Object;

    check-cast v5, Lk92;

    iget-object v4, v4, Lzg;->c:Ljava/lang/Object;

    check-cast v4, Lvd;

    iget-object v5, v5, Lk92;->a:LOl1;

    invoke-virtual {v5}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Le92;

    if-nez v5, :cond_0

    new-instance v4, Lh92;

    const/4 v5, 0x0

    invoke-direct {v4, v5}, Lh92;-><init>(I)V

    new-instance v5, LAd1;

    invoke-direct {v5, v1, v1, v4}, LAd1;-><init>(IILjava/lang/Object;)V

    goto :goto_1

    :cond_0
    invoke-static {v4, v5}, Lk92;->c(Lvd;Le92;)Lvd;

    move-result-object v4

    if-nez v4, :cond_1

    new-instance v4, Lh92;

    const/4 v5, 0x1

    invoke-direct {v4, v5}, Lh92;-><init>(I)V

    new-instance v5, LAd1;

    invoke-direct {v5, v1, v1, v4}, LAd1;-><init>(IILjava/lang/Object;)V

    goto :goto_1

    :cond_1
    iget v6, v4, Lvd;->b:I

    iget v4, v4, Lvd;->c:I

    invoke-virtual {v5, v6, v4}, Le92;->i(II)Lia;

    move-result-object v4

    invoke-virtual {v4}, Lia;->d()LiE1;

    move-result-object v4

    invoke-static {v4}, LIK1;->u0(LiE1;)LCx0;

    move-result-object v4

    iget v5, v4, LCx0;->c:I

    iget v6, v4, LCx0;->a:I

    sub-int/2addr v5, v6

    iget v6, v4, LCx0;->d:I

    iget v7, v4, LCx0;->b:I

    sub-int/2addr v6, v7

    new-instance v7, LKN1;

    const/16 v8, 0xa

    invoke-direct {v7, v4, v8}, LKN1;-><init>(Ljava/lang/Object;I)V

    new-instance v4, LAd1;

    invoke-direct {v4, v5, v6, v7}, LAd1;-><init>(IILjava/lang/Object;)V

    move-object v5, v4

    :goto_1
    iget v4, v5, LAd1;->a:I

    iget v6, v5, LAd1;->b:I

    invoke-static {v4, v4, v6, v6}, LY51;->A(IIII)J

    move-result-wide v6

    invoke-interface {v3, v6, v7}, LiX0;->P(J)Leo1;

    move-result-object v3

    new-instance v4, Lkotlin/Pair;

    iget-object v5, v5, LAd1;->c:Ljava/lang/Object;

    check-cast v5, Lte0;

    invoke-direct {v4, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_0

    :cond_2
    return-object p1

    :cond_3
    const/4 p0, 0x0

    return-object p0
.end method

.method public static i0(J)I
    .locals 2

    const-wide/32 v0, 0x7fffffff

    cmp-long v0, p0, v0

    if-lez v0, :cond_0

    const p0, 0x7fffffff

    return p0

    :cond_0
    const-wide/32 v0, -0x80000000

    cmp-long v0, p0, v0

    if-gez v0, :cond_1

    const/high16 p0, -0x80000000

    return p0

    :cond_1
    long-to-int p0, p0

    return p0
.end method

.method public static varargs j([Ljava/lang/Object;)Ljava/util/ArrayList;
    .locals 3

    const-string v0, "elements"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v0, p0

    if-nez v0, :cond_0

    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    return-object p0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    new-instance v1, LMh;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LMh;-><init>([Ljava/lang/Object;Z)V

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    return-object v0
.end method

.method public static final j0(LXD0;)V
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lkotlinx/serialization/SerializationException;

    invoke-interface {p0}, LXD0;->i()Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_0

    const-string p0, "<local class name not available>"

    :cond_0
    const-string v1, "Serializer for class \'"

    const-string v2, "\' is not found.\nPlease ensure that class is marked as \'@Serializable\' and that the serialization compiler plugin is applied.\n"

    invoke-static {v1, p0, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static varargs k([I)Ljava/util/List;
    .locals 3

    array-length v0, p0

    if-nez v0, :cond_0

    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    return-object p0

    :cond_0
    new-instance v0, Liz0;

    const/4 v1, 0x0

    array-length v2, p0

    invoke-direct {v0, p0, v1, v2}, Liz0;-><init>([III)V

    return-object v0
.end method

.method public static final k0(Landroid/text/TextPaint;F)V
    .locals 2

    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    cmpg-float v1, p1, v0

    if-gez v1, :cond_0

    move p1, v0

    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    cmpl-float v1, p1, v0

    if-lez v1, :cond_1

    move p1, v0

    :cond_1
    const/16 v0, 0xff

    int-to-float v0, v0

    mul-float/2addr p1, v0

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    :cond_2
    return-void
.end method

.method public static final l(LtI0;)LIZ1;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LIZ1;

    invoke-direct {v0, p0}, LIZ1;-><init>(LtI0;)V

    return-object v0
.end method

.method public static final l0(LXB;I)Ljava/lang/String;
    .locals 1

    sget-object v0, LP8;->c:LYC;

    check-cast p0, LfC;

    invoke-virtual {p0, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/content/res/Resources;

    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static m(Ljava/util/ArrayList;Ljava/lang/Comparable;)I
    .locals 4

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const-string v1, "<this>"

    invoke-static {p0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v1

    const-string v2, ")."

    if-ltz v0, :cond_4

    if-gt v0, v1, :cond_3

    add-int/lit8 v0, v0, -0x1

    const/4 v1, 0x0

    :goto_0
    if-gt v1, v0, :cond_2

    add-int v2, v1, v0

    ushr-int/lit8 v2, v2, 0x1

    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Comparable;

    invoke-static {v3, p1}, LHP;->q(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    move-result v3

    if-gez v3, :cond_0

    add-int/lit8 v1, v2, 0x1

    goto :goto_0

    :cond_0
    if-lez v3, :cond_1

    add-int/lit8 v0, v2, -0x1

    goto :goto_0

    :cond_1
    return v2

    :cond_2
    add-int/lit8 v1, v1, 0x1

    neg-int p0, v1

    return p0

    :cond_3
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    const-string p1, "toIndex ("

    const-string v3, ") is greater than size ("

    invoke-static {v0, p1, v1, v3, v2}, LGD0;->g(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "fromIndex (0) is greater than toIndex ("

    invoke-static {v0, p1, v2}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static m0(Landroid/view/ViewGroup;Z)V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    invoke-static {p0, p1}, LIg;->B(Landroid/view/ViewGroup;Z)V

    return-void

    :cond_0
    sget-boolean v0, LUv2;->f:Z

    if-eqz v0, :cond_1

    :try_start_0
    invoke-static {p0, p1}, LIg;->B(Landroid/view/ViewGroup;Z)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    const/4 p0, 0x0

    sput-boolean p0, LUv2;->f:Z

    :cond_1
    return-void
.end method

.method public static n(LXO0;)LXO0;
    .locals 1

    invoke-virtual {p0}, LXO0;->l()V

    const/4 v0, 0x1

    iput-boolean v0, p0, LXO0;->c:Z

    iget v0, p0, LXO0;->b:I

    if-lez v0, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LXO0;->d:LXO0;

    return-object p0
.end method

.method public static final n0(Lh11;Lwd;LF92;Lkotlin/jvm/functions/Function1;IZIILHb0;Ljava/util/List;Lkotlin/jvm/functions/Function1;LHz;Lkotlin/jvm/functions/Function1;LW62;)Lh11;
    .locals 14

    new-instance v0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;

    move-object v1, p1

    move-object/from16 v2, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move-object/from16 v3, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v11, p11

    move-object/from16 v13, p12

    move-object/from16 v12, p13

    invoke-direct/range {v0 .. v13}, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;-><init>(Lwd;LF92;LHb0;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;LHz;LW62;Lkotlin/jvm/functions/Function1;)V

    sget-object p1, Le11;->a:Le11;

    invoke-interface {p0, p1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final o(LAQ1;)Ljava/util/Set;
    .locals 4

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, LWs;

    if-eqz v0, :cond_0

    check-cast p0, LWs;

    invoke-interface {p0}, LWs;->a()Ljava/util/Set;

    move-result-object p0

    return-object p0

    :cond_0
    new-instance v0, Ljava/util/HashSet;

    invoke-interface {p0}, LAQ1;->e()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(I)V

    invoke-interface {p0}, LAQ1;->e()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    invoke-interface {p0, v2}, LAQ1;->f(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method public static o0()V
    .locals 2

    new-instance v0, Ljava/lang/ArithmeticException;

    const-string v1, "Count overflow has happened."

    invoke-direct {v0, v1}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static p(Lcom/facebook/react/bridge/ReactApplicationContext;)I
    .locals 23

    move-object/from16 v0, p0

    new-instance v1, Landroid/app/ActivityManager$MemoryInfo;

    invoke-direct {v1}, Landroid/app/ActivityManager$MemoryInfo;-><init>()V

    const-string v2, "activity"

    invoke-virtual {v0, v2}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/app/ActivityManager;

    invoke-virtual {v3, v1}, Landroid/app/ActivityManager;->getMemoryInfo(Landroid/app/ActivityManager$MemoryInfo;)V

    iget-wide v3, v1, Landroid/app/ActivityManager$MemoryInfo;->totalMem:J

    const-wide/16 v5, -0x1

    cmp-long v1, v3, v5

    const-wide v7, 0x80000000L

    const-wide/32 v9, 0x60000000

    const-wide/32 v11, 0x40000000

    const/4 v13, 0x1

    const/16 v14, 0x7db

    const/16 v15, 0x7d9

    const/16 v16, 0x7da

    const/16 v17, 0x7de

    const/16 v18, 0x7dc

    const/16 v19, 0x7dd

    if-nez v1, :cond_16

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-static {}, LC90;->O()I

    move-result v3

    const/4 v4, -0x1

    const/16 v20, 0x7d8

    if-ge v3, v13, :cond_0

    move v3, v4

    move-wide/from16 v21, v5

    goto :goto_0

    :cond_0
    if-ne v3, v13, :cond_1

    move-wide/from16 v21, v5

    move/from16 v3, v20

    goto :goto_0

    :cond_1
    move-wide/from16 v21, v5

    const/4 v5, 0x3

    if-gt v3, v5, :cond_2

    move v3, v14

    goto :goto_0

    :cond_2
    move/from16 v3, v18

    :goto_0
    if-eq v3, v4, :cond_3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    invoke-static {}, LC90;->J()I

    move-result v3

    int-to-long v5, v3

    cmp-long v3, v5, v21

    if-nez v3, :cond_4

    move v3, v4

    goto :goto_1

    :cond_4
    const-wide/32 v21, 0x80e80

    cmp-long v3, v5, v21

    if-gtz v3, :cond_5

    move/from16 v3, v20

    goto :goto_1

    :cond_5
    const-wide/32 v21, 0x975e0

    cmp-long v3, v5, v21

    if-gtz v3, :cond_6

    move v3, v15

    goto :goto_1

    :cond_6
    const-wide/32 v21, 0xf9060

    cmp-long v3, v5, v21

    if-gtz v3, :cond_7

    move/from16 v3, v16

    goto :goto_1

    :cond_7
    const-wide/32 v21, 0x129da0

    cmp-long v3, v5, v21

    if-gtz v3, :cond_8

    move v3, v14

    goto :goto_1

    :cond_8
    const-wide/32 v21, 0x173180

    cmp-long v3, v5, v21

    if-gtz v3, :cond_9

    move/from16 v3, v18

    goto :goto_1

    :cond_9
    const-wide/32 v21, 0x1ed2a0

    cmp-long v3, v5, v21

    if-gtz v3, :cond_a

    move/from16 v3, v19

    goto :goto_1

    :cond_a
    move/from16 v3, v17

    :goto_1
    if-eq v3, v4, :cond_b

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_b
    new-instance v3, Landroid/app/ActivityManager$MemoryInfo;

    invoke-direct {v3}, Landroid/app/ActivityManager$MemoryInfo;-><init>()V

    invoke-virtual {v0, v2}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/ActivityManager;

    invoke-virtual {v0, v3}, Landroid/app/ActivityManager;->getMemoryInfo(Landroid/app/ActivityManager$MemoryInfo;)V

    iget-wide v2, v3, Landroid/app/ActivityManager$MemoryInfo;->totalMem:J

    const-wide/16 v5, 0x0

    cmp-long v0, v2, v5

    if-gtz v0, :cond_c

    move v14, v4

    goto :goto_2

    :cond_c
    const-wide/32 v5, 0xc000000

    cmp-long v0, v2, v5

    if-gtz v0, :cond_d

    move/from16 v14, v20

    goto :goto_2

    :cond_d
    const-wide/32 v5, 0x12200000

    cmp-long v0, v2, v5

    if-gtz v0, :cond_e

    move v14, v15

    goto :goto_2

    :cond_e
    const-wide/32 v5, 0x20000000

    cmp-long v0, v2, v5

    if-gtz v0, :cond_f

    move/from16 v14, v16

    goto :goto_2

    :cond_f
    cmp-long v0, v2, v11

    if-gtz v0, :cond_10

    goto :goto_2

    :cond_10
    cmp-long v0, v2, v9

    if-gtz v0, :cond_11

    move/from16 v14, v18

    goto :goto_2

    :cond_11
    cmp-long v0, v2, v7

    if-gtz v0, :cond_12

    move/from16 v14, v19

    goto :goto_2

    :cond_12
    move/from16 v14, v17

    :goto_2
    if-eq v14, v4, :cond_13

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_13
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_14

    return v4

    :cond_14
    invoke-static {v1}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v0

    and-int/2addr v0, v13

    if-ne v0, v13, :cond_15

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v0

    div-int/lit8 v0, v0, 0x2

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    return v0

    :cond_15
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v0

    div-int/lit8 v0, v0, 0x2

    add-int/lit8 v2, v0, -0x1

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    sub-int/2addr v0, v1

    div-int/lit8 v0, v0, 0x2

    add-int/2addr v0, v3

    return v0

    :cond_16
    const-wide/32 v0, 0x30000000

    cmp-long v0, v3, v0

    if-gtz v0, :cond_18

    invoke-static {}, LC90;->O()I

    move-result v0

    if-gt v0, v13, :cond_17

    return v15

    :cond_17
    return v16

    :cond_18
    cmp-long v0, v3, v11

    if-gtz v0, :cond_19

    invoke-static {}, LC90;->J()I

    move-result v0

    const v1, 0x13d620

    if-ge v0, v1, :cond_1a

    return v14

    :cond_19
    cmp-long v0, v3, v9

    if-gtz v0, :cond_1b

    invoke-static {}, LC90;->J()I

    move-result v0

    const v1, 0x1b7740

    if-ge v0, v1, :cond_1c

    :cond_1a
    return v18

    :cond_1b
    cmp-long v0, v3, v7

    if-gtz v0, :cond_1d

    :cond_1c
    return v19

    :cond_1d
    const-wide v0, 0xc0000000L

    cmp-long v0, v3, v0

    if-gtz v0, :cond_1e

    return v17

    :cond_1e
    const-wide v0, 0x140000000L

    cmp-long v0, v3, v0

    if-gtz v0, :cond_1f

    const/16 v0, 0x7df

    return v0

    :cond_1f
    const/16 v0, 0x7e0

    return v0
.end method

.method public static p0()V
    .locals 2

    new-instance v0, Ljava/lang/ArithmeticException;

    const-string v1, "Index overflow has happened."

    invoke-direct {v0, v1}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static q(J)I
    .locals 3

    long-to-int v0, p0

    int-to-long v1, v0

    cmp-long v1, v1, p0

    if-nez v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const-string v2, "Out of range: %s"

    invoke-static {p0, p1, v2, v1}, LCg2;->s(JLjava/lang/String;Z)V

    return v0
.end method

.method public static final q0(Ljava/lang/String;LXD0;)V
    .locals 5

    const-string v0, "baseClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "in the polymorphic scope of \'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-interface {p1}, LXD0;->i()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x27

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lkotlinx/serialization/SerializationException;

    if-nez p0, :cond_0

    const-string p0, "Class discriminator was missing and no default serializers were registered "

    const/16 p1, 0x2e

    invoke-static {p1, p0, v0}, LMm1;->j(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    goto :goto_0

    :cond_0
    const-string v2, "\' is not found "

    const-string v3, ".\nCheck if class with serial name \'"

    const-string v4, "Serializer for subclass \'"

    invoke-static {v4, p0, v2, v0, v3}, Lt92;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, "\' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class \'"

    const-string v3, "\' has to be \'@Serializable\', and the base class \'"

    invoke-static {v0, p0, v2, p0, v3}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p1}, LXD0;->i()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "\' has to be sealed and \'@Serializable\'."

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    :goto_0
    invoke-direct {v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public static final r(Ljava/util/List;)[LAQ1;
    .locals 1

    move-object v0, p0

    check-cast v0, Ljava/util/Collection;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 p0, 0x0

    :cond_1
    if-eqz p0, :cond_3

    check-cast p0, Ljava/util/Collection;

    const/4 v0, 0x0

    new-array v0, v0, [LAQ1;

    invoke-interface {p0, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [LAQ1;

    if-nez p0, :cond_2

    goto :goto_0

    :cond_2
    return-object p0

    :cond_3
    :goto_0
    sget-object p0, LUv2;->d:[LAQ1;

    return-object p0
.end method

.method public static r0(Ljava/util/Collection;)[I
    .locals 4

    instance-of v0, p0, Liz0;

    if-eqz v0, :cond_0

    check-cast p0, Liz0;

    iget-object v0, p0, Liz0;->a:[I

    iget v1, p0, Liz0;->b:I

    iget p0, p0, Liz0;->c:I

    invoke-static {v0, v1, p0}, Ljava/util/Arrays;->copyOfRange([III)[I

    move-result-object p0

    return-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Collection;->toArray()[Ljava/lang/Object;

    move-result-object p0

    array-length v0, p0

    new-array v1, v0, [I

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_1

    aget-object v3, p0, v2

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    aput v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-object v1
.end method

.method public static final s(LsF0;ZLjava/lang/reflect/Field;)LRt;
    .locals 4

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object v0

    invoke-virtual {v0}, LxF0;->v()Lzt1;

    move-result-object v0

    invoke-interface {v0}, LlM;->f()LlM;

    move-result-object v1

    const-string v2, "getContainingDeclaration(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, LGR;->l(LlM;)Z

    move-result v2

    const/4 v3, 0x1

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v1}, LlM;->f()LlM;

    move-result-object v1

    sget-object v2, Lmx;->b:Lmx;

    invoke-static {v1, v2}, LGR;->m(LlM;Lmx;)Z

    move-result v2

    if-nez v2, :cond_1

    sget-object v2, Lmx;->e:Lmx;

    invoke-static {v1, v2}, LGR;->m(LlM;Lmx;)Z

    move-result v1

    if-eqz v1, :cond_3

    :cond_1
    instance-of v1, v0, LjS;

    if-eqz v1, :cond_2

    check-cast v0, LjS;

    iget-object v0, v0, LjS;->B:Lsu1;

    invoke-static {v0}, LFD0;->d(Lsu1;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    :goto_0
    invoke-virtual {p2}, Ljava/lang/reflect/Field;->getModifiers()I

    move-result v0

    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v0

    if-nez v0, :cond_7

    :cond_3
    :goto_1
    const-string v0, "field"

    if-eqz p1, :cond_5

    invoke-virtual {p0}, LsF0;->s()Z

    move-result p1

    if-eqz p1, :cond_4

    new-instance p1, LDt;

    invoke-static {p0}, LUv2;->D(LsF0;)Ljava/lang/Object;

    move-result-object p0

    invoke-direct {p1, p2, p0}, LDt;-><init>(Ljava/lang/reflect/Field;Ljava/lang/Object;)V

    return-object p1

    :cond_4
    new-instance p0, LFt;

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    invoke-direct {p0, p2, v3, p1}, LFt;-><init>(Ljava/lang/reflect/Field;ZI)V

    return-object p0

    :cond_5
    invoke-virtual {p0}, LsF0;->s()Z

    move-result p1

    if-eqz p1, :cond_6

    new-instance p1, LHt;

    invoke-static {p0}, LUv2;->t(LsF0;)Z

    move-result v0

    invoke-static {p0}, LUv2;->D(LsF0;)Ljava/lang/Object;

    move-result-object p0

    invoke-direct {p1, p2, v0, p0}, LHt;-><init>(Ljava/lang/reflect/Field;ZLjava/lang/Object;)V

    return-object p1

    :cond_6
    new-instance p1, LJt;

    invoke-static {p0}, LUv2;->t(LsF0;)Z

    move-result p0

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p1, p2, p0, v3, v0}, LJt;-><init>(Ljava/lang/reflect/Field;ZZI)V

    return-object p1

    :cond_7
    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object v0

    invoke-virtual {v0}, LxF0;->v()Lzt1;

    move-result-object v0

    invoke-interface {v0}, Lrd;->getAnnotations()LUd;

    move-result-object v0

    sget-object v1, Lil2;->a:LRc0;

    invoke-interface {v0, v1}, LUd;->M(LRc0;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_b

    if-eqz p1, :cond_9

    invoke-virtual {p0}, LsF0;->s()Z

    move-result p0

    if-eqz p0, :cond_8

    new-instance p0, LEt;

    invoke-direct {p0, p2, v1}, LGt;-><init>(Ljava/lang/reflect/Field;Z)V

    return-object p0

    :cond_8
    new-instance p0, LFt;

    const/4 p1, 0x1

    invoke-direct {p0, p2, v3, p1}, LFt;-><init>(Ljava/lang/reflect/Field;ZI)V

    return-object p0

    :cond_9
    invoke-virtual {p0}, LsF0;->s()Z

    move-result p1

    if-eqz p1, :cond_a

    new-instance p1, LIt;

    invoke-static {p0}, LUv2;->t(LsF0;)Z

    move-result p0

    invoke-direct {p1, p2, p0, v1}, LKt;-><init>(Ljava/lang/reflect/Field;ZZ)V

    return-object p1

    :cond_a
    new-instance p1, LJt;

    invoke-static {p0}, LUv2;->t(LsF0;)Z

    move-result p0

    const/4 v0, 0x1

    invoke-direct {p1, p2, p0, v3, v0}, LJt;-><init>(Ljava/lang/reflect/Field;ZZI)V

    return-object p1

    :cond_b
    if-eqz p1, :cond_c

    new-instance p0, LFt;

    const/4 p1, 0x2

    invoke-direct {p0, p2, v1, p1}, LFt;-><init>(Ljava/lang/reflect/Field;ZI)V

    return-object p0

    :cond_c
    new-instance p1, LJt;

    invoke-static {p0}, LUv2;->t(LsF0;)Z

    move-result p0

    const/4 v0, 0x2

    invoke-direct {p1, p2, p0, v1, v0}, LJt;-><init>(Ljava/lang/reflect/Field;ZZI)V

    return-object p1
.end method

.method public static final s0(F)Ljava/lang/String;
    .locals 5

    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p0, "NaN"

    return-object p0

    :cond_0
    invoke-static {p0}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, 0x0

    cmpg-float p0, p0, v0

    if-gez p0, :cond_1

    const-string p0, "-Infinity"

    return-object p0

    :cond_1
    const-string p0, "Infinity"

    return-object p0

    :cond_2
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    const/high16 v1, 0x41200000    # 10.0f

    float-to-double v1, v1

    int-to-double v3, v0

    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v1

    double-to-float v1, v1

    mul-float/2addr p0, v1

    float-to-int v2, p0

    int-to-float v3, v2

    sub-float/2addr p0, v3

    const/high16 v3, 0x3f000000    # 0.5f

    cmpl-float p0, p0, v3

    if-ltz p0, :cond_3

    add-int/lit8 v2, v2, 0x1

    :cond_3
    int-to-float p0, v2

    div-float/2addr p0, v1

    if-lez v0, :cond_4

    invoke-static {p0}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_4
    float-to-int p0, p0

    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final t(LsF0;)Z
    .locals 0

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object p0

    invoke-virtual {p0}, LxF0;->v()Lzt1;

    move-result-object p0

    invoke-interface {p0}, LBl2;->getType()LtI0;

    move-result-object p0

    invoke-static {p0}, LUg2;->e(LtI0;)Z

    move-result p0

    xor-int/lit8 p0, p0, 0x1

    return p0
.end method

.method public static final u(LtI0;Lig2;Ljava/util/Set;)Z
    .locals 5

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_5

    :cond_0
    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->c()Lzx;

    move-result-object v0

    instance-of v1, v0, LAx;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    check-cast v0, LAx;

    goto :goto_0

    :cond_1
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_2

    invoke-interface {v0}, LAx;->i()Ljava/util/List;

    move-result-object v0

    goto :goto_1

    :cond_2
    move-object v0, v2

    :goto_1
    invoke-virtual {p0}, LtI0;->l0()Ljava/util/List;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    invoke-static {p0}, Ltz;->z1(Ljava/lang/Iterable;)Lni;

    move-result-object p0

    instance-of v1, p0, Ljava/util/Collection;

    const/4 v3, 0x0

    if-eqz v1, :cond_3

    move-object v1, p0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_3

    goto :goto_6

    :cond_3
    invoke-virtual {p0}, Lni;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_4
    move-object v1, p0

    check-cast v1, LFX;

    iget-object v4, v1, LFX;->b:Ljava/util/Iterator;

    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-virtual {v1}, LFX;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LGu0;

    iget v4, v1, LGu0;->a:I

    iget-object v1, v1, LGu0;->b:Ljava/lang/Object;

    check-cast v1, LIg2;

    if-eqz v0, :cond_5

    invoke-static {v4, v0}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LEg2;

    goto :goto_2

    :cond_5
    move-object v4, v2

    :goto_2
    if-eqz v4, :cond_6

    if-eqz p2, :cond_6

    invoke-interface {p2, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    goto :goto_3

    :cond_6
    invoke-virtual {v1}, LIg2;->c()Z

    move-result v4

    if-eqz v4, :cond_7

    :goto_3
    move v1, v3

    goto :goto_4

    :cond_7
    invoke-virtual {v1}, LIg2;->b()LtI0;

    move-result-object v1

    const-string v4, "getType(...)"

    invoke-static {v1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, p1, p2}, LUv2;->u(LtI0;Lig2;Ljava/util/Set;)Z

    move-result v1

    :goto_4
    if-eqz v1, :cond_4

    :goto_5
    const/4 p0, 0x1

    return p0

    :cond_8
    :goto_6
    return v3
.end method

.method public static v(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;
    .locals 3

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_9

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_0

    invoke-interface {v0}, Lcom/facebook/react/bridge/WritableArray;->pushNull()V

    goto :goto_0

    :cond_0
    instance-of v2, v1, Ljava/lang/String;

    if-eqz v2, :cond_1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/WritableArray;->pushString(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    instance-of v2, v1, Ljava/lang/Integer;

    if-eqz v2, :cond_2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/WritableArray;->pushInt(I)V

    goto :goto_0

    :cond_2
    instance-of v2, v1, Ljava/lang/Long;

    if-eqz v2, :cond_3

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->intValue()I

    move-result v1

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/WritableArray;->pushInt(I)V

    goto :goto_0

    :cond_3
    instance-of v2, v1, Ljava/lang/Double;

    if-eqz v2, :cond_4

    check-cast v1, Ljava/lang/Double;

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v1

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableArray;->pushDouble(D)V

    goto :goto_0

    :cond_4
    instance-of v2, v1, Ljava/lang/Float;

    if-eqz v2, :cond_5

    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    float-to-double v1, v1

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableArray;->pushDouble(D)V

    goto :goto_0

    :cond_5
    instance-of v2, v1, Ljava/lang/Boolean;

    if-eqz v2, :cond_6

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/WritableArray;->pushBoolean(Z)V

    goto :goto_0

    :cond_6
    instance-of v2, v1, Ljava/util/Map;

    if-eqz v2, :cond_7

    check-cast v1, Ljava/util/Map;

    invoke-static {v1}, LUv2;->w(Ljava/util/Map;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_0

    :cond_7
    instance-of v2, v1, Ljava/util/List;

    if-eqz v2, :cond_8

    check-cast v1, Ljava/util/List;

    invoke-static {v1}, LUv2;->v(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/WritableArray;->pushArray(Lcom/facebook/react/bridge/ReadableArray;)V

    goto :goto_0

    :cond_8
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/WritableArray;->pushString(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_9
    return-object v0
.end method

.method public static w(Ljava/util/Map;)Lcom/facebook/react/bridge/WritableMap;
    .locals 5

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_9

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_0

    invoke-interface {v0, v2}, Lcom/facebook/react/bridge/WritableMap;->putNull(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    instance-of v3, v1, Ljava/lang/String;

    if-eqz v3, :cond_1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    instance-of v3, v1, Ljava/lang/Integer;

    if-eqz v3, :cond_2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    goto :goto_0

    :cond_2
    instance-of v3, v1, Ljava/lang/Long;

    if-eqz v3, :cond_3

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    invoke-interface {v0, v2, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putLong(Ljava/lang/String;J)V

    goto :goto_0

    :cond_3
    instance-of v3, v1, Ljava/lang/Double;

    if-eqz v3, :cond_4

    check-cast v1, Ljava/lang/Double;

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    invoke-interface {v0, v2, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    goto :goto_0

    :cond_4
    instance-of v3, v1, Ljava/lang/Float;

    if-eqz v3, :cond_5

    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    float-to-double v3, v1

    invoke-interface {v0, v2, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    goto :goto_0

    :cond_5
    instance-of v3, v1, Ljava/lang/Boolean;

    if-eqz v3, :cond_6

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    goto :goto_0

    :cond_6
    instance-of v3, v1, Ljava/util/Map;

    if-eqz v3, :cond_7

    check-cast v1, Ljava/util/Map;

    invoke-static {v1}, LUv2;->w(Ljava/util/Map;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_0

    :cond_7
    instance-of v3, v1, Ljava/util/List;

    if-eqz v3, :cond_8

    check-cast v1, Ljava/util/List;

    invoke-static {v1}, LUv2;->v(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object v1

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    goto/16 :goto_0

    :cond_8
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_9
    return-object v0
.end method

.method public static x()LXO0;
    .locals 2

    new-instance v0, LXO0;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, LXO0;-><init>(I)V

    return-object v0
.end method

.method public static final y(LtI0;LRl2;LEg2;)LIZ1;
    .locals 1

    const-string v0, "type"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LIZ1;

    if-eqz p2, :cond_0

    invoke-interface {p2}, LEg2;->s()LRl2;

    move-result-object p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    if-ne p2, p1, :cond_1

    sget-object p1, LRl2;->c:LRl2;

    :cond_1
    invoke-direct {v0, p0, p1}, LIZ1;-><init>(LtI0;LRl2;)V

    return-object v0
.end method

.method public static final z(LtI0;LKU1;Ljava/util/LinkedHashSet;Ljava/util/Set;)V
    .locals 6

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->c()Lzx;

    move-result-object v0

    instance-of v1, v0, LEg2;

    if-eqz v1, :cond_1

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object p0

    invoke-virtual {p1}, LtI0;->r0()Lig2;

    move-result-object v1

    invoke-static {p0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    invoke-interface {p2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    check-cast v0, LEg2;

    invoke-interface {v0}, LEg2;->getUpperBounds()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LtI0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0, p1, p2, p3}, LUv2;->z(LtI0;LKU1;Ljava/util/LinkedHashSet;Ljava/util/Set;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->c()Lzx;

    move-result-object v0

    instance-of v1, v0, LAx;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    check-cast v0, LAx;

    goto :goto_1

    :cond_2
    move-object v0, v2

    :goto_1
    if-eqz v0, :cond_3

    invoke-interface {v0}, LAx;->i()Ljava/util/List;

    move-result-object v0

    goto :goto_2

    :cond_3
    move-object v0, v2

    :goto_2
    invoke-virtual {p0}, LtI0;->l0()Ljava/util/List;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    const/4 v1, 0x0

    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_9

    add-int/lit8 v3, v1, 0x1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LIg2;

    if-eqz v0, :cond_4

    invoke-static {v1, v0}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LEg2;

    goto :goto_4

    :cond_4
    move-object v1, v2

    :goto_4
    if-eqz v1, :cond_5

    if-eqz p3, :cond_5

    invoke-interface {p3, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    goto :goto_5

    :cond_5
    invoke-virtual {v4}, LIg2;->c()Z

    move-result v1

    if-eqz v1, :cond_6

    goto :goto_5

    :cond_6
    invoke-virtual {v4}, LIg2;->b()LtI0;

    move-result-object v1

    invoke-virtual {v1}, LtI0;->r0()Lig2;

    move-result-object v1

    invoke-interface {v1}, Lig2;->c()Lzx;

    move-result-object v1

    invoke-static {p2, v1}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    invoke-virtual {v4}, LIg2;->b()LtI0;

    move-result-object v1

    invoke-virtual {v1}, LtI0;->r0()Lig2;

    move-result-object v1

    invoke-virtual {p1}, LtI0;->r0()Lig2;

    move-result-object v5

    invoke-static {v1, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    goto :goto_5

    :cond_7
    invoke-virtual {v4}, LIg2;->b()LtI0;

    move-result-object v1

    const-string v4, "getType(...)"

    invoke-static {v1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, p1, p2, p3}, LUv2;->z(LtI0;LKU1;Ljava/util/LinkedHashSet;Ljava/util/Set;)V

    :cond_8
    :goto_5
    move v1, v3

    goto :goto_3

    :cond_9
    return-void
.end method


# virtual methods
.method public abstract F(LKU0;FF)V
.end method

.method public K(Landroid/graphics/Matrix;Landroid/graphics/Rect;IIFF)Landroid/graphics/Matrix;
    .locals 10

    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    move-result v0

    int-to-float v0, v0

    int-to-float v1, p3

    div-float v8, v0, v1

    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    move-result v0

    int-to-float v0, v0

    int-to-float v1, p4

    div-float v9, v0, v1

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    move v5, p4

    move v6, p5

    move/from16 v7, p6

    invoke-virtual/range {v1 .. v9}, LUv2;->L(Landroid/graphics/Matrix;Landroid/graphics/Rect;IIFFFF)V

    return-object p1
.end method

.method public abstract L(Landroid/graphics/Matrix;Landroid/graphics/Rect;IIFFFF)V
.end method
