.class public final LH;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/16 v0, 0x1c

    iput v0, p0, LH;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ldx;Lmy1;LKU1;LOA0;)V
    .locals 0

    const/16 p2, 0x1a

    iput p2, p0, LH;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LH;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 3
    iput p2, p0, LH;->a:I

    iput-object p1, p0, LH;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget v2, v0, LH;->a:I

    const/16 v3, 0xa

    const-string v4, "fqName"

    const-string v5, "kotlinTypeRefiner"

    const-string v6, "getType(...)"

    const/4 v7, 0x1

    const/4 v8, 0x0

    sget-object v9, LTi2;->a:LTi2;

    const-string v10, "it"

    const/4 v11, 0x0

    packed-switch v2, :pswitch_data_0

    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, LMl2;

    check-cast v1, Lmt;

    invoke-static {v1, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1}, Lkt;->z()Ljava/util/List;

    move-result-object v1

    iget v2, v2, LMl2;->g:I

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LMl2;

    check-cast v1, LQl2;

    invoke-virtual {v1}, LQl2;->getType()LtI0;

    move-result-object v1

    invoke-static {v1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v1

    :pswitch_0
    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, Lbq1;

    if-eqz v2, :cond_0

    iput-boolean v1, v2, Lbq1;->c:Z

    :cond_0
    return-object v9

    :pswitch_1
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, LnF1;

    check-cast v1, Ljava/lang/reflect/Method;

    invoke-virtual {v1}, Ljava/lang/reflect/Method;->isSynthetic()Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_1

    :cond_1
    iget-object v2, v2, LnF1;->a:Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/Class;->isEnum()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-virtual {v1}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "values"

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-virtual {v1}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v1

    const-string v2, "getParameterTypes(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v1, v1

    if-nez v1, :cond_2

    move v1, v7

    goto :goto_0

    :cond_2
    move v1, v8

    goto :goto_0

    :cond_3
    const-string v3, "valueOf"

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {v1}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v1

    const-class v2, Ljava/lang/String;

    filled-new-array {v2}, [Ljava/lang/Class;

    move-result-object v2

    invoke-static {v1, v2}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    move-result v1

    :goto_0
    if-nez v1, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    move v7, v8

    :cond_5
    :goto_2
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    return-object v1

    :pswitch_2
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, Ldx;

    check-cast v1, LzI0;

    invoke-static {v1, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, LIR;->f(Lzx;)Lkx;

    return-object v11

    :pswitch_3
    check-cast v1, Ljava/lang/Throwable;

    iget-object v1, v0, LH;->b:Ljava/lang/Object;

    check-cast v1, Lnu;

    invoke-virtual {v1, v9}, Lnu;->resumeWith(Ljava/lang/Object;)V

    return-object v9

    :pswitch_4
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, LyW1;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2, v1}, LyW1;->add(Ljava/lang/Object;)Z

    return-object v9

    :pswitch_5
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, Lgz2;

    move-object v3, v1

    check-cast v3, LRc0;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v1, v2, Lgz2;->b:Ljava/lang/Object;

    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_6
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LRc0;

    invoke-virtual {v3, v5}, LRc0;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_8

    const-string v6, "packageName"

    invoke-static {v5, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v6, v3, LRc0;->a:LSc0;

    invoke-virtual {v6}, LSc0;->c()Z

    move-result v6

    if-eqz v6, :cond_7

    move-object v6, v11

    goto :goto_4

    :cond_7
    invoke-virtual {v3}, LRc0;->b()LRc0;

    move-result-object v6

    :goto_4
    invoke-static {v6, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    :cond_8
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-interface {v2, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_9
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_a

    goto :goto_5

    :cond_a
    move-object v2, v11

    :goto_5
    if-nez v2, :cond_b

    goto :goto_7

    :cond_b
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_c

    move-object v1, v11

    goto :goto_6

    :cond_c
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_d

    goto :goto_6

    :cond_d
    move-object v4, v1

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LRc0;

    invoke-static {v4, v3}, Ls81;->h0(LRc0;LRc0;)LRc0;

    move-result-object v4

    iget-object v4, v4, LRc0;->a:LSc0;

    iget-object v4, v4, LSc0;->a:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    :cond_e
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Ljava/util/Map$Entry;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LRc0;

    invoke-static {v6, v3}, Ls81;->h0(LRc0;LRc0;)LRc0;

    move-result-object v6

    iget-object v6, v6, LRc0;->a:LSc0;

    iget-object v6, v6, LSc0;->a:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-le v4, v6, :cond_f

    move-object v1, v5

    move v4, v6

    :cond_f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-nez v5, :cond_e

    :goto_6
    check-cast v1, Ljava/util/Map$Entry;

    if-eqz v1, :cond_10

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v11

    :cond_10
    :goto_7
    return-object v11

    :pswitch_6
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, Lt11;

    check-cast v1, LRc0;

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v2, Lt11;->g:Lek1;

    iget-object v4, v2, Lt11;->d:LyR0;

    check-cast v3, Ldk1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "storageManager"

    invoke-static {v4, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, LBM0;

    invoke-direct {v3, v2, v1, v4}, LBM0;-><init>(Lt11;LRc0;LyR0;)V

    return-object v3

    :pswitch_7
    check-cast v1, [Ljava/lang/Object;

    invoke-static {v1, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v0, LH;->b:Ljava/lang/Object;

    check-cast v1, LPQ0;

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/Calendar;->getCalendarType()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Lkotlin/Pair;

    const-string v4, "calendar"

    invoke-direct {v3, v4, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1}, Ln11;->b()Lhg;

    move-result-object v2

    invoke-virtual {v2}, Lhg;->b()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v2

    if-nez v2, :cond_11

    goto :goto_8

    :cond_11
    invoke-virtual {v1}, Ln11;->b()Lhg;

    move-result-object v1

    invoke-virtual {v1}, Lhg;->b()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v1

    invoke-static {v1}, Landroid/text/format/DateFormat;->is24HourFormat(Landroid/content/Context;)Z

    move-result v8

    :goto_8
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    new-instance v2, Lkotlin/Pair;

    const-string v4, "uses24hourClock"

    invoke-direct {v2, v4, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/Calendar;->getFirstDayOfWeek()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-instance v4, Lkotlin/Pair;

    const-string v5, "firstWeekday"

    invoke-direct {v4, v5, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/Calendar;->getTimeZone()Ljava/util/TimeZone;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    move-result-object v1

    new-instance v5, Lkotlin/Pair;

    const-string v6, "timeZone"

    invoke-direct {v5, v6, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3, v2, v4, v5}, [Lkotlin/Pair;

    move-result-object v1

    invoke-static {v1}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v1

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    return-object v1

    :pswitch_8
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, LCK0;

    check-cast v1, LBF1;

    const-string v3, "typeParameter"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v2, LCK0;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashMap;

    iget-object v4, v2, LCK0;->c:Ljava/lang/Object;

    check-cast v4, LnM;

    invoke-virtual {v3, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    if-eqz v3, :cond_12

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    new-instance v11, LpL0;

    iget-object v5, v2, LCK0;->b:Ljava/lang/Object;

    check-cast v5, LTs;

    const-string v6, "<this>"

    invoke-static {v5, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v6, LTs;

    iget-object v7, v5, LTs;->b:Ljava/lang/Object;

    check-cast v7, LsA0;

    iget-object v5, v5, LTs;->d:Ljava/lang/Object;

    invoke-direct {v6, v7, v2, v5}, LTs;-><init>(LsA0;LGg2;Lkotlin/Lazy;)V

    invoke-interface {v4}, Lrd;->getAnnotations()LUd;

    move-result-object v5

    invoke-static {v6, v5}, LFB1;->U(LTs;LUd;)LTs;

    move-result-object v5

    iget v2, v2, LCK0;->a:I

    add-int/2addr v2, v3

    invoke-direct {v11, v5, v1, v2, v4}, LpL0;-><init>(LTs;LBF1;ILnM;)V

    :cond_12
    return-object v11

    :pswitch_9
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, Lo41;

    check-cast v1, LaZ0;

    invoke-static {v1, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v3, LT81;->e:LT81;

    invoke-interface {v1, v2, v3}, LaZ0;->b(Lo41;LT81;)Ljava/util/Collection;

    move-result-object v1

    return-object v1

    :pswitch_a
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    move-object v13, v2

    check-cast v13, LUK0;

    check-cast v1, LzI0;

    invoke-static {v1, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v11, LYK0;

    iget-object v12, v13, LUK0;->j:LTs;

    iget-object v14, v13, LUK0;->h:LnF1;

    iget-object v1, v13, LUK0;->i:Ldx;

    if-eqz v1, :cond_13

    move v15, v7

    goto :goto_9

    :cond_13
    move v15, v8

    :goto_9
    iget-object v1, v13, LUK0;->q:LYK0;

    move-object/from16 v16, v1

    invoke-direct/range {v11 .. v16}, LYK0;-><init>(LTs;Ldx;LnF1;ZLYK0;)V

    return-object v11

    :pswitch_b
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, LSK0;

    check-cast v1, LdF1;

    const-string v3, "annotation"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v3, LaA0;->a:Lo41;

    iget-object v3, v2, LSK0;->a:LTs;

    iget-boolean v2, v2, LSK0;->c:Z

    invoke-static {v3, v1, v2}, LaA0;->b(LTs;LdF1;Z)LCq1;

    move-result-object v1

    return-object v1

    :pswitch_c
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, LTC0;

    check-cast v1, Lkotlin/Pair;

    const-string v3, "<destruct>"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v1, v1, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, v2, LTC0;->a:Lt11;

    iget-object v2, v2, Lt11;->e:LhI0;

    const-string v4, "()\' member of List is redundant in Kotlin and might be removed soon. Please use \'"

    const-string v5, "()\' stdlib extension instead"

    const-string v6, "\'"

    invoke-static {v6, v3, v4, v1, v5}, LLz;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "()"

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v4, "HIDDEN"

    invoke-static {v2, v3, v1, v4}, LRd;->a(LhI0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lsr;

    move-result-object v1

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_14

    sget-object v1, LW81;->c:LTd;

    goto :goto_a

    :cond_14
    new-instance v2, LWd;

    invoke-direct {v2, v1, v8}, LWd;-><init>(Ljava/util/List;I)V

    move-object v1, v2

    :goto_a
    return-object v1

    :pswitch_d
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, LAI0;

    check-cast v1, LRc0;

    invoke-static {v1, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v3, LpA0;->a:LRc0;

    sget-object v3, Lwc1;->i9:Lvc1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, Lvc1;->b:Lgz2;

    const-string v4, "configuredReportLevels"

    invoke-static {v3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v3, Lgz2;->c:Ljava/lang/Object;

    check-cast v3, LwR0;

    invoke-virtual {v3, v1}, LwR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LiH1;

    if-eqz v3, :cond_15

    goto :goto_b

    :cond_15
    sget-object v3, LpA0;->c:Lgz2;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v3, v3, Lgz2;->c:Ljava/lang/Object;

    check-cast v3, LwR0;

    invoke-virtual {v3, v1}, LwR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LqA0;

    if-nez v1, :cond_16

    sget-object v3, LiH1;->b:LiH1;

    goto :goto_b

    :cond_16
    iget-object v3, v1, LqA0;->b:LAI0;

    if-eqz v3, :cond_17

    iget v3, v3, LAI0;->d:I

    iget v2, v2, LAI0;->d:I

    sub-int/2addr v3, v2

    if-gtz v3, :cond_17

    iget-object v3, v1, LqA0;->c:LiH1;

    goto :goto_b

    :cond_17
    iget-object v3, v1, LqA0;->a:LiH1;

    :goto_b
    return-object v3

    :pswitch_e
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, LHy0;

    check-cast v1, LzI0;

    invoke-static {v1, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, v2, LHy0;->b:Ljava/util/LinkedHashSet;

    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v4, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v5, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_18

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LtI0;

    invoke-virtual {v4, v1}, LtI0;->u0(LzI0;)LtI0;

    move-result-object v4

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v8, v7

    goto :goto_c

    :cond_18
    if-nez v8, :cond_19

    goto :goto_d

    :cond_19
    iget-object v3, v2, LHy0;->a:LtI0;

    if-eqz v3, :cond_1a

    invoke-virtual {v3, v1}, LtI0;->u0(LzI0;)LtI0;

    move-result-object v11

    :cond_1a
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1, v5}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    new-instance v3, LHy0;

    invoke-direct {v3, v1}, LHy0;-><init>(Ljava/util/AbstractCollection;)V

    iput-object v11, v3, LHy0;->a:LtI0;

    move-object v11, v3

    :goto_d
    if-nez v11, :cond_1b

    goto :goto_e

    :cond_1b
    move-object v2, v11

    :goto_e
    invoke-virtual {v2}, LHy0;->f()LKU1;

    move-result-object v1

    return-object v1

    :pswitch_f
    check-cast v1, Landroid/net/Uri;

    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LB40;

    if-eqz v2, :cond_1d

    if-eqz v1, :cond_1c

    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v11

    :cond_1c
    new-instance v1, Lkotlin/Pair;

    const-string v3, "url"

    invoke-direct {v1, v3, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1}, [Lkotlin/Pair;

    move-result-object v1

    invoke-static {v1}, Lfk0;->i([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object v1

    const-string v3, "onURLReceived"

    invoke-virtual {v2, v1, v3}, Ln11;->c(Landroid/os/Bundle;Ljava/lang/String;)V

    :cond_1d
    return-object v9

    :pswitch_10
    check-cast v1, Lmt;

    if-eqz v1, :cond_1e

    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, LFR;

    iget-object v2, v2, LFR;->w:LO10;

    invoke-interface {v2, v1}, LO10;->c(Lmt;)V

    return-object v9

    :cond_1e
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Argument for @NotNull parameter \'descriptor\' of kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1.invoke must not be null"

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :pswitch_11
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, LXr1;

    check-cast v1, Ls11;

    invoke-static {v1, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1}, Ls11;->e()LhI0;

    move-result-object v1

    invoke-virtual {v1, v2}, LhI0;->r(LXr1;)LKU1;

    move-result-object v1

    return-object v1

    :pswitch_12
    check-cast v1, Ljava/lang/Throwable;

    iget-object v1, v0, LH;->b:Ljava/lang/Object;

    check-cast v1, LaB0;

    invoke-virtual {v1}, LnB0;->isActive()Z

    move-result v2

    if-eqz v2, :cond_1f

    new-instance v2, Lkotlinx/coroutines/flow/internal/AbortFlowException;

    invoke-direct {v2, v1}, Lkotlinx/coroutines/flow/internal/AbortFlowException;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, LnB0;->u(Ljava/util/concurrent/CancellationException;)V

    :cond_1f
    return-object v9

    :pswitch_13
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, Lix;

    check-cast v1, Lhx;

    const-string v3, "key"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v1, Lhx;->a:Lkx;

    iget-object v4, v2, Lix;->a:LMR;

    iget-object v5, v4, LMR;->k:Ljava/lang/Object;

    check-cast v5, Ljava/lang/Iterable;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_20
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_21

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lfx;

    invoke-interface {v6, v3}, Lfx;->a(Lkx;)Ldx;

    move-result-object v6

    if-eqz v6, :cond_20

    move-object v11, v6

    goto/16 :goto_12

    :cond_21
    sget-object v5, Lix;->c:Ljava/util/Set;

    invoke-interface {v5, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_22

    goto/16 :goto_12

    :cond_22
    iget-object v1, v1, Lhx;->b:LZw;

    if-nez v1, :cond_23

    iget-object v1, v4, LMR;->d:Ljava/lang/Object;

    check-cast v1, Lax;

    invoke-interface {v1, v3}, Lax;->J(Lkx;)LZw;

    move-result-object v1

    if-nez v1, :cond_23

    goto/16 :goto_12

    :cond_23
    iget-object v6, v1, LZw;->a:Lq41;

    iget-object v12, v1, LZw;->b:LUt1;

    iget-object v9, v1, LZw;->c:LRn;

    iget-object v1, v1, LZw;->d:LIX1;

    invoke-virtual {v3}, Lkx;->e()Lkx;

    move-result-object v5

    if-eqz v5, :cond_27

    invoke-virtual {v2, v5, v11}, Lix;->a(Lkx;LZw;)Ldx;

    move-result-object v2

    instance-of v4, v2, LXR;

    if-eqz v4, :cond_24

    check-cast v2, LXR;

    goto :goto_f

    :cond_24
    move-object v2, v11

    :goto_f
    if-nez v2, :cond_25

    goto/16 :goto_12

    :cond_25
    invoke-virtual {v3}, Lkx;->f()Lo41;

    move-result-object v3

    invoke-virtual {v2}, LXR;->l0()LUR;

    move-result-object v4

    invoke-virtual {v4}, LhS;->m()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_26

    goto/16 :goto_12

    :cond_26
    iget-object v2, v2, LXR;->l:LBL0;

    goto :goto_11

    :cond_27
    iget-object v2, v4, LMR;->f:Ljava/lang/Object;

    check-cast v2, LXj1;

    iget-object v5, v3, Lkx;->a:LRc0;

    invoke-static {v2, v5}, LCg2;->g0(LXj1;LRc0;)Ljava/util/ArrayList;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_28
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_29

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, LUj1;

    instance-of v8, v7, Lzr;

    if-eqz v8, :cond_2a

    check-cast v7, Lzr;

    invoke-virtual {v3}, Lkx;->f()Lo41;

    move-result-object v8

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v7}, Lzr;->y()LaZ0;

    move-result-object v7

    check-cast v7, LhS;

    invoke-virtual {v7}, LhS;->m()Ljava/util/Set;

    move-result-object v7

    invoke-interface {v7, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_28

    goto :goto_10

    :cond_29
    move-object v5, v11

    :cond_2a
    :goto_10
    check-cast v5, LUj1;

    if-nez v5, :cond_2b

    goto :goto_12

    :cond_2b
    new-instance v7, LQU1;

    iget-object v2, v12, LUt1;->F:LIu1;

    const-string v3, "getTypeTable(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v7, v2}, LQU1;-><init>(LIu1;)V

    sget-object v2, LBm2;->b:LBm2;

    iget-object v2, v12, LUt1;->H:LPu1;

    const-string v3, "getVersionRequirementTable(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, LGa2;->t(LPu1;)LBm2;

    move-result-object v8

    const/4 v10, 0x0

    invoke-virtual/range {v4 .. v10}, LMR;->h(LUj1;Lq41;LQU1;LBm2;LRn;LZR;)LBL0;

    move-result-object v2

    :goto_11
    new-instance v5, LXR;

    move-object v10, v1

    move-object v8, v6

    move-object v7, v12

    move-object v6, v2

    invoke-direct/range {v5 .. v10}, LXR;-><init>(LBL0;LUt1;Lq41;LRn;LIX1;)V

    move-object v11, v5

    :goto_12
    return-object v11

    :pswitch_14
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, Lbx;

    check-cast v1, LwF1;

    const-string v3, "m"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v2, Lbx;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_36

    invoke-virtual {v1}, LwF1;->b()Ljava/lang/reflect/Member;

    move-result-object v2

    check-cast v2, Ljava/lang/reflect/Method;

    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v2

    const-string v3, "getDeclaringClass(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/Class;->isInterface()Z

    move-result v2

    if-eqz v2, :cond_35

    invoke-virtual {v1}, LvF1;->c()Lo41;

    move-result-object v2

    invoke-virtual {v2}, Lo41;->b()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v3

    const v4, -0x69e9ad94

    if-eq v3, v4, :cond_33

    const v4, -0x4d378041

    if-eq v3, v4, :cond_2d

    const v4, 0x8cdac1b

    if-eq v3, v4, :cond_2c

    goto :goto_14

    :cond_2c
    const-string v3, "hashCode"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_34

    goto :goto_14

    :cond_2d
    const-string v3, "equals"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2e

    goto :goto_14

    :cond_2e
    invoke-virtual {v1}, LwF1;->g()Ljava/util/List;

    move-result-object v1

    invoke-static {v1}, Ltz;->l1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LCF1;

    if-eqz v1, :cond_2f

    iget-object v1, v1, LCF1;->a:LAF1;

    goto :goto_13

    :cond_2f
    move-object v1, v11

    :goto_13
    instance-of v2, v1, LpF1;

    if-eqz v2, :cond_30

    move-object v11, v1

    check-cast v11, LpF1;

    :cond_30
    if-nez v11, :cond_31

    goto :goto_14

    :cond_31
    iget-object v1, v11, LpF1;->b:LrF1;

    instance-of v2, v1, LnF1;

    if-eqz v2, :cond_32

    check-cast v1, LnF1;

    invoke-virtual {v1}, LnF1;->c()LRc0;

    move-result-object v1

    if-eqz v1, :cond_32

    iget-object v1, v1, LRc0;->a:LSc0;

    iget-object v1, v1, LSc0;->a:Ljava/lang/String;

    const-string v2, "java.lang.Object"

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_32

    move v1, v7

    goto :goto_15

    :cond_32
    :goto_14
    move v1, v8

    goto :goto_15

    :cond_33
    const-string v3, "toString"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_32

    :cond_34
    invoke-virtual {v1}, LwF1;->g()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    :goto_15
    if-eqz v1, :cond_35

    move v1, v7

    goto :goto_16

    :cond_35
    move v1, v8

    :goto_16
    if-nez v1, :cond_36

    goto :goto_17

    :cond_36
    move v7, v8

    :goto_17
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    return-object v1

    :pswitch_15
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, LAU1;

    check-cast v1, Lmt;

    invoke-static {v1, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LdY1;->i:Ljava/util/LinkedHashMap;

    invoke-static {v2}, La61;->y(Lkt;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    return-object v1

    :pswitch_16
    check-cast v1, Ljava/lang/Throwable;

    iget-object v1, v0, LH;->b:Ljava/lang/Object;

    check-cast v1, Lou;

    invoke-interface {v1}, Lou;->cancel()V

    return-object v9

    :pswitch_17
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, Ll2;

    check-cast v1, Lk2;

    const-string v3, "supertypes"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Ll2;->h()LV81;

    move-result-object v3

    iget-object v4, v1, Lk2;->a:Ljava/util/Collection;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "superTypes"

    invoke-static {v4, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_39

    invoke-virtual {v2}, Ll2;->g()LtI0;

    move-result-object v3

    if-eqz v3, :cond_37

    invoke-static {v3}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    goto :goto_18

    :cond_37
    move-object v3, v11

    :goto_18
    if-nez v3, :cond_38

    sget-object v3, Ls00;->a:Ls00;

    :cond_38
    move-object v4, v3

    check-cast v4, Ljava/util/Collection;

    :cond_39
    instance-of v3, v4, Ljava/util/List;

    if-eqz v3, :cond_3a

    move-object v11, v4

    check-cast v11, Ljava/util/List;

    :cond_3a
    if-nez v11, :cond_3b

    check-cast v4, Ljava/lang/Iterable;

    invoke-static {v4}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v11

    :cond_3b
    invoke-virtual {v2, v11}, Ll2;->k(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    const-string v3, "<set-?>"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v2, v1, Lk2;->b:Ljava/util/List;

    return-object v9

    :pswitch_18
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, LlS;

    check-cast v1, Llk2;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v1}, Lpe0;->C(LtI0;)Z

    move-result v3

    if-nez v3, :cond_3c

    invoke-virtual {v1}, LtI0;->r0()Lig2;

    move-result-object v1

    invoke-interface {v1}, Lig2;->c()Lzx;

    move-result-object v1

    instance-of v3, v1, LEg2;

    if-eqz v3, :cond_3c

    check-cast v1, LEg2;

    invoke-interface {v1}, LlM;->f()LlM;

    move-result-object v1

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3c

    goto :goto_19

    :cond_3c
    move v7, v8

    :goto_19
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    return-object v1

    :pswitch_19
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, LZT1;

    check-cast v1, Le2;

    invoke-static {v1, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, v1, Le2;->b:LSA0;

    iget-object v1, v1, Le2;->a:LxI0;

    iget-boolean v5, v2, LZT1;->b:Z

    if-eqz v5, :cond_3d

    if-eqz v1, :cond_3d

    invoke-static {v1}, La61;->j0(LxI0;)Z

    move-result v5

    if-ne v5, v7, :cond_3d

    goto/16 :goto_1c

    :cond_3d
    if-eqz v1, :cond_41

    sget-object v5, LvU1;->a:LvU1;

    invoke-virtual {v5, v1}, LvU1;->f0(LxI0;)Lig2;

    move-result-object v6

    if-eqz v6, :cond_41

    invoke-static {v6}, La61;->M(Ljg2;)Ljava/util/List;

    move-result-object v6

    check-cast v6, Ljava/lang/Iterable;

    const-string v7, "$receiver"

    invoke-static {v1, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v7, v1, LtI0;

    if-eqz v7, :cond_40

    check-cast v1, LtI0;

    invoke-virtual {v1}, LtI0;->l0()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    new-instance v9, Ljava/util/ArrayList;

    invoke-static {v6, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-static {v6, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    invoke-direct {v9, v1}, Ljava/util/ArrayList;-><init>(I)V

    :goto_1a
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3f

    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3f

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LIg2;

    check-cast v1, LEg2;

    invoke-static {v5, v3}, La61;->N(Lyx;LIg2;)Llk2;

    move-result-object v3

    if-nez v3, :cond_3e

    new-instance v3, Le2;

    invoke-direct {v3, v11, v4, v1}, Le2;-><init>(LxI0;LSA0;LEg2;)V

    goto :goto_1b

    :cond_3e
    new-instance v6, Le2;

    iget-object v10, v2, LZT1;->d:Ljava/lang/Object;

    check-cast v10, LTs;

    iget-object v10, v10, LTs;->b:Ljava/lang/Object;

    check-cast v10, LsA0;

    iget-object v10, v10, LsA0;->q:LOd;

    invoke-virtual {v3}, LtI0;->getAnnotations()LUd;

    move-result-object v12

    invoke-virtual {v10, v4, v12}, LOd;->b(LSA0;LUd;)LSA0;

    move-result-object v10

    invoke-direct {v6, v3, v10, v1}, Le2;-><init>(LxI0;LSA0;LEg2;)V

    move-object v3, v6

    :goto_1b
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1a

    :cond_3f
    move-object v11, v9

    goto :goto_1c

    :cond_40
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "ClassicTypeSystemContext couldn\'t handle: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ", "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    sget-object v3, LIF1;->a:LJF1;

    invoke-static {v3, v1, v2}, Lvk;->j(LJF1;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_41
    :goto_1c
    return-object v11

    :pswitch_1a
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, LVC0;

    check-cast v1, LRc0;

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v1}, LVC0;->c(LRc0;)Lzr;

    move-result-object v1

    if-eqz v1, :cond_43

    iget-object v2, v2, LVC0;->c:LMR;

    if-eqz v2, :cond_42

    invoke-virtual {v1, v2}, Lzr;->I0(LMR;)V

    move-object v11, v1

    goto :goto_1d

    :cond_42
    const-string v1, "components"

    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v11

    :cond_43
    :goto_1d
    return-object v11

    :pswitch_1b
    check-cast v1, LzI0;

    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, LN;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v2, LN;->b:LO;

    iget-object v1, v1, LO;->b:LvR0;

    invoke-virtual {v1}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LKU1;

    return-object v1

    :pswitch_1c
    iget-object v2, v0, LH;->b:Ljava/lang/Object;

    check-cast v2, LXx2;

    check-cast v1, LEF1;

    const-string v3, "kotlinClass"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    new-instance v7, LbA2;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    iput-object v2, v7, LbA2;->b:Ljava/lang/Object;

    iput-object v3, v7, LbA2;->a:Ljava/lang/Object;

    iget-object v1, v1, LEF1;->a:Ljava/lang/Class;

    const-string v2, "klass"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    move-result-object v2

    invoke-static {v2}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v2

    :goto_1e
    invoke-virtual {v2}, Li1;->hasNext()Z

    move-result v9

    const-string v10, "toString(...)"

    const-string v11, "("

    if-eqz v9, :cond_49

    invoke-virtual {v2}, Li1;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/reflect/Method;

    invoke-virtual {v9}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v12

    invoke-static {v12}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v12

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v11

    invoke-static {v11}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v11

    :goto_1f
    invoke-virtual {v11}, Li1;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_44

    invoke-virtual {v11}, Li1;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/Class;

    invoke-static {v14}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v14}, LcF1;->b(Ljava/lang/Class;)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1f

    :cond_44
    const-string v11, ")"

    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v11

    const-string v14, "getReturnType(...)"

    invoke-static {v11, v14}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v11}, LcF1;->b(Ljava/lang/Class;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7, v12, v11}, LbA2;->X(Lo41;Ljava/lang/String;)LTs;

    move-result-object v10

    invoke-virtual {v9}, Ljava/lang/reflect/Method;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    move-result-object v11

    invoke-static {v11}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v11

    :goto_20
    invoke-virtual {v11}, Li1;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_45

    invoke-virtual {v11}, Li1;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/annotation/Annotation;

    invoke-static {v12}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v10, v12}, Lgw2;->M(LnI0;Ljava/lang/annotation/Annotation;)V

    goto :goto_20

    :cond_45
    invoke-virtual {v9}, Ljava/lang/reflect/Method;->getParameterAnnotations()[[Ljava/lang/annotation/Annotation;

    move-result-object v9

    const-string v11, "getParameterAnnotations(...)"

    invoke-static {v9, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v9, [[Ljava/lang/annotation/Annotation;

    array-length v11, v9

    move v12, v8

    :goto_21
    if-ge v12, v11, :cond_48

    aget-object v13, v9, v12

    invoke-static {v13}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v13

    :goto_22
    invoke-virtual {v13}, Li1;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_47

    invoke-virtual {v13}, Li1;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/annotation/Annotation;

    invoke-static {v14}, Ls81;->B(Ljava/lang/annotation/Annotation;)LXD0;

    move-result-object v15

    invoke-static {v15}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v15

    invoke-static {v15}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v8

    new-instance v0, LbF1;

    invoke-direct {v0, v14}, LbF1;-><init>(Ljava/lang/annotation/Annotation;)V

    invoke-virtual {v10, v12, v8, v0}, LTs;->k0(ILkx;LbF1;)LOk;

    move-result-object v0

    if-eqz v0, :cond_46

    invoke-static {v0, v14, v15}, Lgw2;->N(LlI0;Ljava/lang/annotation/Annotation;Ljava/lang/Class;)V

    :cond_46
    move-object/from16 v0, p0

    const/4 v8, 0x0

    goto :goto_22

    :cond_47
    add-int/lit8 v12, v12, 0x1

    move-object/from16 v0, p0

    const/4 v8, 0x0

    goto :goto_21

    :cond_48
    invoke-virtual {v10}, LTs;->a()V

    move-object/from16 v0, p0

    const/4 v8, 0x0

    goto/16 :goto_1e

    :cond_49
    invoke-virtual {v1}, Ljava/lang/Class;->getDeclaredConstructors()[Ljava/lang/reflect/Constructor;

    move-result-object v0

    invoke-static {v0}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v0

    :goto_23
    invoke-virtual {v0}, Li1;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_50

    invoke-virtual {v0}, Li1;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/reflect/Constructor;

    sget-object v8, LfY1;->e:Lo41;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v12

    invoke-static {v12}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v12

    :goto_24
    invoke-virtual {v12}, Li1;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_4a

    invoke-virtual {v12}, Li1;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Class;

    invoke-static {v13}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v13}, LcF1;->b(Ljava/lang/Class;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_24

    :cond_4a
    const-string v12, ")V"

    invoke-virtual {v9, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7, v8, v9}, LbA2;->X(Lo41;Ljava/lang/String;)LTs;

    move-result-object v8

    invoke-virtual {v2}, Ljava/lang/reflect/Constructor;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    move-result-object v9

    invoke-static {v9}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v9

    :goto_25
    invoke-virtual {v9}, Li1;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_4b

    invoke-virtual {v9}, Li1;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/annotation/Annotation;

    invoke-static {v12}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v8, v12}, Lgw2;->M(LnI0;Ljava/lang/annotation/Annotation;)V

    goto :goto_25

    :cond_4b
    invoke-virtual {v2}, Ljava/lang/reflect/Constructor;->getParameterAnnotations()[[Ljava/lang/annotation/Annotation;

    move-result-object v9

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    array-length v12, v9

    if-nez v12, :cond_4d

    :cond_4c
    move-object/from16 p1, v0

    move-object/from16 v17, v1

    goto :goto_28

    :cond_4d
    invoke-virtual {v2}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v2

    array-length v2, v2

    array-length v12, v9

    sub-int/2addr v2, v12

    array-length v12, v9

    const/4 v13, 0x0

    :goto_26
    if-ge v13, v12, :cond_4c

    aget-object v14, v9, v13

    invoke-static {v14}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v14

    :goto_27
    invoke-virtual {v14}, Li1;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_4f

    invoke-virtual {v14}, Li1;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/annotation/Annotation;

    invoke-static {v15}, Ls81;->B(Ljava/lang/annotation/Annotation;)LXD0;

    move-result-object v17

    move-object/from16 p1, v0

    invoke-static/range {v17 .. v17}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v0

    move-object/from16 v17, v1

    add-int v1, v13, v2

    move/from16 v18, v2

    invoke-static {v0}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v2

    move-object/from16 v19, v9

    new-instance v9, LbF1;

    invoke-direct {v9, v15}, LbF1;-><init>(Ljava/lang/annotation/Annotation;)V

    invoke-virtual {v8, v1, v2, v9}, LTs;->k0(ILkx;LbF1;)LOk;

    move-result-object v1

    if-eqz v1, :cond_4e

    invoke-static {v1, v15, v0}, Lgw2;->N(LlI0;Ljava/lang/annotation/Annotation;Ljava/lang/Class;)V

    :cond_4e
    move-object/from16 v0, p1

    move-object/from16 v1, v17

    move/from16 v2, v18

    move-object/from16 v9, v19

    goto :goto_27

    :cond_4f
    move-object/from16 p1, v0

    move-object/from16 v17, v1

    move/from16 v18, v2

    move-object/from16 v19, v9

    add-int/lit8 v13, v13, 0x1

    goto :goto_26

    :goto_28
    invoke-virtual {v8}, LTs;->a()V

    move-object/from16 v0, p1

    move-object/from16 v1, v17

    goto/16 :goto_23

    :cond_50
    move-object/from16 v17, v1

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    move-result-object v0

    invoke-static {v0}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v0

    :cond_51
    :goto_29
    invoke-virtual {v0}, Li1;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_54

    invoke-virtual {v0}, Li1;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/reflect/Field;

    invoke-virtual {v1}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v2

    invoke-virtual {v1}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v8

    invoke-static {v8, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v8}, LcF1;->b(Ljava/lang/Class;)Ljava/lang/String;

    move-result-object v8

    const-string v9, "desc"

    invoke-static {v8, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Lo41;->b()Ljava/lang/String;

    move-result-object v2

    const-string v9, "asString(...)"

    invoke-static {v2, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v9, LcZ0;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x23

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v9, v2}, LcZ0;-><init>(Ljava/lang/String;)V

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v1}, Ljava/lang/reflect/Field;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    move-result-object v1

    invoke-static {v1}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v1

    :cond_52
    :goto_2a
    invoke-virtual {v1}, Li1;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_53

    invoke-virtual {v1}, Li1;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/annotation/Annotation;

    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v8}, Ls81;->B(Ljava/lang/annotation/Annotation;)LXD0;

    move-result-object v10

    invoke-static {v10}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v10

    invoke-static {v10}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v11

    new-instance v12, LbF1;

    invoke-direct {v12, v8}, LbF1;-><init>(Ljava/lang/annotation/Annotation;)V

    iget-object v13, v7, LbA2;->b:Ljava/lang/Object;

    check-cast v13, LXx2;

    invoke-virtual {v13, v11, v12, v2}, LXx2;->V(Lkx;LbF1;Ljava/util/List;)LOk;

    move-result-object v11

    if-eqz v11, :cond_52

    invoke-static {v11, v8, v10}, Lgw2;->N(LlI0;Ljava/lang/annotation/Annotation;Ljava/lang/Class;)V

    goto :goto_2a

    :cond_53
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_51

    iget-object v1, v7, LbA2;->a:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashMap;

    invoke-virtual {v1, v9, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_29

    :cond_54
    new-instance v0, LVd;

    invoke-direct {v0, v3, v4, v5}, LVd;-><init>(Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/HashMap;)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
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
