.class public Lcom/facebook/hermes/intl/DateTimeFormat;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build LkV;
.end annotation


# instance fields
.field public final a:LQ71;

.field public final b:LNQ0;

.field public final c:LNQ0;

.field public final d:Z

.field public final e:Ljava/lang/String;

.field public final f:Z

.field public final g:Ljava/lang/String;

.field public final h:Ljava/lang/Object;

.field public final i:Lno0;

.field public final j:Lto0;

.field public final k:Lko0;

.field public final l:Luo0;

.field public final m:Lpo0;

.field public final n:Ljo0;

.field public final o:Lmo0;

.field public final p:Loo0;

.field public final q:Lqo0;

.field public final r:Lso0;

.field public final s:Lio0;

.field public final t:Lro0;

.field public final u:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/util/Map;)V
    .locals 41
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/facebook/hermes/intl/JSRangeErrorException;
        }
    .end annotation

    .annotation build LkV;
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    sget-object v2, LsC2;->c:LPz0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v3, 0x0

    iput-object v3, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->b:LNQ0;

    iput-object v3, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->c:LNQ0;

    iput-object v3, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->u:Ljava/lang/String;

    new-instance v4, LQ71;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    iput-object v3, v4, LQ71;->a:Ljava/lang/Object;

    iput-object v4, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->a:LQ71;

    const-string v4, "ca"

    const-string v5, "nu"

    const-string v6, "hc"

    filled-new-array {v4, v5, v6}, [Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    instance-of v8, v1, Ljava/util/HashMap;

    if-eqz v8, :cond_5a

    const-string v8, "weekday"

    const-string/jumbo v9, "year"

    const-string v10, "month"

    const-string v11, "day"

    filled-new-array {v8, v9, v10, v11}, [Ljava/lang/String;

    move-result-object v12

    const/4 v15, 0x0

    const/16 v16, 0x1

    :goto_0
    const/4 v3, 0x4

    if-ge v15, v3, :cond_1

    aget-object v3, v12, v15

    invoke-static {v1, v3}, LsC2;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    instance-of v3, v3, LPz0;

    if-nez v3, :cond_0

    const/16 v16, 0x0

    :cond_0
    add-int/lit8 v15, v15, 0x1

    goto :goto_0

    :cond_1
    const-string v12, "hour"

    const-string v15, "minute"

    const-string v3, "second"

    filled-new-array {v12, v15, v3}, [Ljava/lang/String;

    move-result-object v18

    const/4 v13, 0x0

    const/16 v19, 0x1

    :goto_1
    const/4 v14, 0x3

    if-ge v13, v14, :cond_3

    aget-object v14, v18, v13

    invoke-static {v1, v14}, LsC2;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v14

    instance-of v14, v14, LPz0;

    if-nez v14, :cond_2

    const/16 v16, 0x0

    :cond_2
    add-int/lit8 v13, v13, 0x1

    goto :goto_1

    :cond_3
    const-string v13, "dateStyle"

    invoke-static {v1, v13}, LsC2;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v14

    instance-of v14, v14, LPz0;

    move/from16 v21, v14

    const-string v14, "timeStyle"

    if-eqz v21, :cond_4

    move-object/from16 v21, v13

    invoke-static {v1, v14}, LsC2;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v13

    instance-of v13, v13, LPz0;

    if-nez v13, :cond_5

    goto :goto_2

    :cond_4
    move-object/from16 v21, v13

    :goto_2
    const/16 v16, 0x0

    :cond_5
    const-string v13, "numeric"

    if-eqz v16, :cond_6

    filled-new-array {v9, v10, v11}, [Ljava/lang/String;

    move-result-object v16

    move-object/from16 v23, v3

    move-object/from16 v22, v14

    const/4 v14, 0x0

    :goto_3
    const/4 v3, 0x3

    if-ge v14, v3, :cond_7

    aget-object v3, v16, v14

    move/from16 v24, v14

    move-object v14, v1

    check-cast v14, Ljava/util/HashMap;

    invoke-virtual {v14, v3, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v14, v24, 0x1

    goto :goto_3

    :cond_6
    move-object/from16 v23, v3

    move-object/from16 v22, v14

    :cond_7
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    sget-object v14, LLV1;->d:[Ljava/lang/String;

    move-object/from16 v16, v15

    const-string v15, "localeMatcher"

    move-object/from16 v24, v12

    const/4 v12, 0x2

    move-object/from16 v25, v11

    const-string v11, "best fit"

    invoke-static {v1, v15, v12, v14, v11}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    invoke-virtual {v3, v15, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v14, "calendar"

    invoke-static {v1, v14, v12, v2, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    instance-of v15, v14, LPz0;

    const/16 v12, 0x8

    if-nez v15, :cond_9

    move-object v15, v14

    check-cast v15, Ljava/lang/String;

    invoke-virtual {v15}, Ljava/lang/String;->length()I

    move-result v26

    move-object/from16 v27, v10

    add-int/lit8 v10, v26, -0x1

    move-object/from16 v26, v9

    move-object/from16 v28, v13

    const/4 v9, 0x3

    const/4 v13, 0x0

    invoke-static {v13, v10, v15, v9, v12}, Lqh2;->W(IILjava/lang/CharSequence;II)Z

    move-result v10

    if-eqz v10, :cond_8

    goto :goto_4

    :cond_8
    new-instance v1, Lcom/facebook/hermes/intl/JSRangeErrorException;

    const-string v2, "Invalid calendar option !"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_9
    move-object/from16 v26, v9

    move-object/from16 v27, v10

    move-object/from16 v28, v13

    :goto_4
    invoke-virtual {v3, v4, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v9, "numberingSystem"

    const/4 v10, 0x2

    invoke-static {v1, v9, v10, v2, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    instance-of v10, v9, LPz0;

    if-nez v10, :cond_b

    move-object v10, v9

    check-cast v10, Ljava/lang/String;

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v13

    add-int/lit8 v13, v13, -0x1

    const/4 v14, 0x3

    const/4 v15, 0x0

    invoke-static {v15, v13, v10, v14, v12}, Lqh2;->W(IILjava/lang/CharSequence;II)Z

    move-result v10

    if-eqz v10, :cond_a

    goto :goto_5

    :cond_a
    new-instance v1, Lcom/facebook/hermes/intl/JSRangeErrorException;

    const-string v2, "Invalid numbering system !"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_b
    :goto_5
    invoke-virtual {v3, v5, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v9, "hour12"

    move/from16 v10, v19

    invoke-static {v1, v9, v10, v2, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    const-string v10, "hourCycle"

    const-string v12, "h11"

    const-string v13, "h12"

    const-string v14, "h23"

    const-string v15, "h24"

    move-object/from16 v29, v8

    filled-new-array {v12, v13, v14, v15}, [Ljava/lang/String;

    move-result-object v8

    move-object/from16 v30, v15

    const/4 v15, 0x2

    invoke-static {v1, v10, v15, v8, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    instance-of v10, v9, LPz0;

    if-nez v10, :cond_c

    sget-object v8, LsC2;->d:LOz0;

    :cond_c
    invoke-virtual {v3, v6, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v8, p1

    invoke-static {v8, v3, v7}, Lfk0;->j0(Ljava/util/List;Ljava/util/HashMap;Ljava/util/List;)Ljava/util/HashMap;

    move-result-object v3

    const-string v7, "locale"

    invoke-virtual {v3, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LNQ0;

    iput-object v7, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->b:LNQ0;

    invoke-virtual {v7}, LNQ0;->a()LNQ0;

    move-result-object v7

    iput-object v7, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->c:LNQ0;

    invoke-static {v3, v4}, LsC2;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v7

    instance-of v8, v7, LOz0;

    if-nez v8, :cond_d

    const/4 v15, 0x0

    iput-boolean v15, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->d:Z

    check-cast v7, Ljava/lang/String;

    iput-object v7, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->e:Ljava/lang/String;

    goto :goto_7

    :cond_d
    const/4 v7, 0x1

    iput-boolean v7, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->d:Z

    iget-object v7, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->b:LNQ0;

    invoke-virtual {v7}, LNQ0;->c()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/icu/util/ULocale;

    const/4 v8, 0x3

    invoke-static {v8, v7}, Landroid/icu/text/DateFormat;->getDateInstance(ILandroid/icu/util/ULocale;)Landroid/icu/text/DateFormat;

    move-result-object v7

    invoke-virtual {v7}, Landroid/icu/text/DateFormat;->getCalendar()Landroid/icu/util/Calendar;

    move-result-object v7

    invoke-virtual {v7}, Landroid/icu/util/Calendar;->getType()Ljava/lang/String;

    move-result-object v7

    sget-object v8, LPi2;->d:LOi2;

    invoke-virtual {v8, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_e

    goto :goto_6

    :cond_e
    invoke-virtual {v8, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    :goto_6
    iput-object v7, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->e:Ljava/lang/String;

    :goto_7
    invoke-static {v3, v5}, LsC2;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v7

    instance-of v8, v7, LOz0;

    if-nez v8, :cond_f

    const/4 v15, 0x0

    iput-boolean v15, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->f:Z

    check-cast v7, Ljava/lang/String;

    iput-object v7, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->g:Ljava/lang/String;

    goto :goto_8

    :cond_f
    const/4 v7, 0x1

    iput-boolean v7, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->f:Z

    iget-object v7, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->b:LNQ0;

    invoke-virtual {v7}, LNQ0;->c()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/icu/util/ULocale;

    invoke-static {v7}, Landroid/icu/text/NumberingSystem;->getInstance(Landroid/icu/util/ULocale;)Landroid/icu/text/NumberingSystem;

    move-result-object v7

    invoke-virtual {v7}, Landroid/icu/text/NumberingSystem;->getName()Ljava/lang/String;

    move-result-object v7

    iput-object v7, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->g:Ljava/lang/String;

    :goto_8
    invoke-static {v3, v6}, LsC2;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    const-string v7, "timeZone"

    invoke-static {v1, v7}, LsC2;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v7

    instance-of v8, v7, LPz0;

    if-eqz v8, :cond_10

    iget-object v7, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->b:LNQ0;

    invoke-virtual {v7}, LNQ0;->c()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/icu/util/ULocale;

    invoke-static {v7}, Landroid/icu/util/Calendar;->getInstance(Landroid/icu/util/ULocale;)Landroid/icu/util/Calendar;

    move-result-object v7

    invoke-virtual {v7}, Landroid/icu/util/Calendar;->getTimeZone()Landroid/icu/util/TimeZone;

    move-result-object v7

    invoke-virtual {v7}, Landroid/icu/util/TimeZone;->getID()Ljava/lang/String;

    move-result-object v7

    goto :goto_a

    :cond_10
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {}, Ljava/util/TimeZone;->getAvailableIDs()[Ljava/lang/String;

    move-result-object v8

    array-length v15, v8

    move-object/from16 p1, v7

    const/4 v7, 0x0

    :goto_9
    if-ge v7, v15, :cond_59

    aget-object v31, v8, v7

    move/from16 v32, v7

    invoke-static/range {v31 .. v31}, Lcom/facebook/hermes/intl/DateTimeFormat;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    move-object/from16 v33, v8

    invoke-static/range {p1 .. p1}, Lcom/facebook/hermes/intl/DateTimeFormat;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_58

    move-object/from16 v7, v31

    :goto_a
    iput-object v7, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->u:Ljava/lang/String;

    const-string v7, "basic"

    filled-new-array {v7, v11}, [Ljava/lang/String;

    move-result-object v7

    const-string v8, "formatMatcher"

    const/4 v15, 0x2

    invoke-static {v1, v8, v15, v7, v11}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    const-class v8, Llo0;

    check-cast v7, Ljava/lang/String;

    invoke-static {v8, v7}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v7

    check-cast v7, Llo0;

    const-string v7, "long"

    const-string v8, "short"

    const-string v11, "narrow"

    move/from16 v31, v10

    filled-new-array {v7, v8, v11}, [Ljava/lang/String;

    move-result-object v10

    move-object/from16 v34, v5

    move-object/from16 v5, v29

    invoke-static {v1, v5, v15, v10, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    const-class v10, Lto0;

    invoke-static {v10, v5}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v5

    check-cast v5, Lto0;

    iput-object v5, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->j:Lto0;

    const-string v5, "era"

    filled-new-array {v7, v8, v11}, [Ljava/lang/String;

    move-result-object v10

    invoke-static {v1, v5, v15, v10, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    const-class v10, Lko0;

    invoke-static {v10, v5}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v5

    check-cast v5, Lko0;

    iput-object v5, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->k:Lko0;

    const-string v5, "2-digit"

    move-object/from16 v10, v28

    move-object/from16 v28, v4

    filled-new-array {v10, v5}, [Ljava/lang/String;

    move-result-object v4

    move-object/from16 v29, v14

    move-object/from16 v14, v26

    invoke-static {v1, v14, v15, v4, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    const-class v14, Luo0;

    invoke-static {v14, v4}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v4

    check-cast v4, Luo0;

    iput-object v4, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->l:Luo0;

    filled-new-array {v10, v5, v7, v8, v11}, [Ljava/lang/String;

    move-result-object v4

    move-object/from16 v11, v27

    invoke-static {v1, v11, v15, v4, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    const-class v11, Lpo0;

    invoke-static {v11, v4}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v4

    check-cast v4, Lpo0;

    iput-object v4, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->m:Lpo0;

    filled-new-array {v10, v5}, [Ljava/lang/String;

    move-result-object v4

    move-object/from16 v11, v25

    invoke-static {v1, v11, v15, v4, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    const-class v11, Ljo0;

    invoke-static {v11, v4}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v4

    check-cast v4, Ljo0;

    iput-object v4, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->n:Ljo0;

    filled-new-array {v10, v5}, [Ljava/lang/String;

    move-result-object v4

    move-object/from16 v11, v24

    invoke-static {v1, v11, v15, v4, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    const-class v11, Lmo0;

    invoke-static {v11, v4}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v11

    check-cast v11, Lmo0;

    iput-object v11, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->o:Lmo0;

    filled-new-array {v10, v5}, [Ljava/lang/String;

    move-result-object v11

    move-object/from16 v14, v16

    invoke-static {v1, v14, v15, v11, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    const-class v14, Loo0;

    invoke-static {v14, v11}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v11

    check-cast v11, Loo0;

    iput-object v11, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->p:Loo0;

    filled-new-array {v10, v5}, [Ljava/lang/String;

    move-result-object v5

    move-object/from16 v10, v23

    invoke-static {v1, v10, v15, v5, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    const-class v10, Lqo0;

    invoke-static {v10, v5}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v5

    check-cast v5, Lqo0;

    iput-object v5, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->q:Lqo0;

    const-string v39, "shortOffset"

    const-string v40, "shortGeneric"

    const-string v35, "long"

    const-string v36, "longOffset"

    const-string v37, "longGeneric"

    const-string v38, "short"

    filled-new-array/range {v35 .. v40}, [Ljava/lang/String;

    move-result-object v5

    const-string v10, "timeZoneName"

    const/4 v15, 0x2

    invoke-static {v1, v10, v15, v5, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    const-class v10, Lso0;

    invoke-static {v10, v5}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v5

    check-cast v5, Lso0;

    iput-object v5, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->r:Lso0;

    const-string v5, "full"

    const-string v10, "medium"

    filled-new-array {v5, v7, v10, v8}, [Ljava/lang/String;

    move-result-object v11

    move-object/from16 v14, v21

    invoke-static {v1, v14, v15, v11, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    const-class v14, Lio0;

    invoke-static {v14, v11}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v11

    check-cast v11, Lio0;

    iput-object v11, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->s:Lio0;

    filled-new-array {v5, v7, v10, v8}, [Ljava/lang/String;

    move-result-object v5

    move-object/from16 v7, v22

    invoke-static {v1, v7, v15, v5, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const-class v2, Lro0;

    invoke-static {v2, v1}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v2

    check-cast v2, Lro0;

    iput-object v2, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->t:Lro0;

    instance-of v2, v4, LPz0;

    sget-object v5, Lno0;->b:Lno0;

    sget-object v7, Lno0;->d:Lno0;

    sget-object v8, Lno0;->a:Lno0;

    sget-object v10, Lno0;->c:Lno0;

    if-eqz v2, :cond_11

    instance-of v1, v1, LPz0;

    if-eqz v1, :cond_11

    sget-object v1, Lno0;->e:Lno0;

    iput-object v1, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->i:Lno0;

    const/16 p1, 0x68

    goto/16 :goto_12

    :cond_11
    iget-object v1, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->b:LNQ0;

    :try_start_0
    invoke-virtual {v1}, LNQ0;->c()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/icu/util/ULocale;

    const/4 v2, 0x0

    invoke-static {v2, v1}, Landroid/icu/text/DateFormat;->getTimeInstance(ILandroid/icu/util/ULocale;)Landroid/icu/text/DateFormat;

    move-result-object v1

    check-cast v1, Landroid/icu/text/SimpleDateFormat;

    invoke-virtual {v1}, Landroid/icu/text/SimpleDateFormat;->toPattern()Ljava/lang/String;

    move-result-object v1

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    move v14, v2

    :goto_b
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v15

    if-ge v14, v15, :cond_17

    invoke-virtual {v1, v14}, Ljava/lang/String;->charAt(I)C

    move-result v15
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    const/16 p1, 0x68

    const/16 v4, 0x27

    if-ne v15, v4, :cond_12

    xor-int/lit8 v2, v2, 0x1

    goto :goto_c

    :cond_12
    if-eqz v2, :cond_13

    goto :goto_c

    :cond_13
    const/16 v4, 0x41

    if-lt v15, v4, :cond_14

    const/16 v4, 0x5a

    if-le v15, v4, :cond_15

    :cond_14
    const/16 v4, 0x61

    if-lt v15, v4, :cond_16

    const/16 v4, 0x7a

    if-gt v15, v4, :cond_16

    :cond_15
    :try_start_1
    invoke-virtual {v1, v14}, Ljava/lang/String;->charAt(I)C

    move-result v4

    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_16
    :goto_c
    add-int/lit8 v14, v14, 0x1

    goto :goto_b

    :cond_17
    const/16 p1, 0x68

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static/range {p1 .. p1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_18

    move-object v1, v5

    goto :goto_d

    :cond_18
    const/16 v2, 0x4b

    invoke-static {v2}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_19

    move-object v1, v8

    goto :goto_d

    :cond_19
    const/16 v2, 0x48

    invoke-static {v2}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1
    :try_end_1
    .catch Ljava/lang/ClassCastException; {:try_start_1 .. :try_end_1} :catch_1

    if-eqz v1, :cond_1a

    move-object v1, v10

    goto :goto_d

    :catch_0
    const/16 p1, 0x68

    :catch_1
    :cond_1a
    move-object v1, v7

    :goto_d
    instance-of v2, v3, LOz0;

    if-eqz v2, :cond_1b

    move-object v2, v1

    goto :goto_e

    :cond_1b
    const-class v2, Lno0;

    invoke-static {v2, v3}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v2

    check-cast v2, Lno0;

    :goto_e
    if-nez v31, :cond_21

    move-object v2, v9

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1e

    if-eq v1, v8, :cond_1d

    if-ne v1, v10, :cond_1c

    goto :goto_f

    :cond_1c
    move-object v2, v5

    goto :goto_11

    :cond_1d
    :goto_f
    move-object v2, v8

    goto :goto_11

    :cond_1e
    if-eq v1, v8, :cond_20

    if-ne v1, v10, :cond_1f

    goto :goto_10

    :cond_1f
    move-object v2, v7

    goto :goto_11

    :cond_20
    :goto_10
    move-object v2, v10

    :cond_21
    :goto_11
    iput-object v2, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->i:Lno0;

    :goto_12
    iput-object v9, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->h:Ljava/lang/Object;

    iget-object v1, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->a:LQ71;

    iget-object v2, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->b:LNQ0;

    iget-boolean v3, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->d:Z

    const-string v4, ""

    if-eqz v3, :cond_22

    move-object v3, v4

    goto :goto_13

    :cond_22
    iget-object v3, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->e:Ljava/lang/String;

    :goto_13
    iget-boolean v11, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->f:Z

    if-eqz v11, :cond_23

    move-object v11, v4

    goto :goto_14

    :cond_23
    iget-object v11, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->g:Ljava/lang/String;

    :goto_14
    iget-object v14, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->j:Lto0;

    iget-object v15, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->k:Lko0;

    move-object/from16 p2, v4

    iget-object v4, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->l:Luo0;

    move-object/from16 v16, v4

    iget-object v4, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->m:Lpo0;

    move-object/from16 v20, v4

    iget-object v4, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->n:Ljo0;

    move-object/from16 v21, v4

    iget-object v4, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->o:Lmo0;

    move-object/from16 v22, v4

    iget-object v4, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->p:Loo0;

    move-object/from16 v23, v4

    iget-object v4, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->q:Lqo0;

    move-object/from16 v24, v4

    iget-object v4, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->r:Lso0;

    move-object/from16 v25, v4

    iget-object v4, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->i:Lno0;

    move-object/from16 v26, v14

    iget-object v14, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->u:Ljava/lang/String;

    move-object/from16 v27, v14

    iget-object v14, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->s:Lio0;

    move-object/from16 v32, v15

    iget-object v15, v0, Lcom/facebook/hermes/intl/DateTimeFormat;->t:Lro0;

    const-string v0, "Invalid numbering system: "

    move-object/from16 v33, v1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v35, v0

    sget-object v0, Lro0;->a:Lro0;

    move-object/from16 v36, v2

    sget-object v2, Lio0;->a:Lio0;

    if-ne v14, v2, :cond_47

    if-eq v15, v0, :cond_24

    goto/16 :goto_21

    :cond_24
    invoke-virtual/range {v26 .. v26}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_28

    const/4 v7, 0x1

    if-eq v0, v7, :cond_27

    const/4 v15, 0x2

    if-eq v0, v15, :cond_26

    const/4 v14, 0x3

    if-ne v0, v14, :cond_25

    move-object/from16 v0, p2

    goto :goto_15

    :cond_25
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_26
    const-string v0, "EEEEE"

    goto :goto_15

    :cond_27
    const-string v0, "EEE"

    goto :goto_15

    :cond_28
    const-string v0, "EEEE"

    :goto_15
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v32 .. v32}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_2c

    const/4 v7, 0x1

    if-eq v0, v7, :cond_2b

    const/4 v15, 0x2

    if-eq v0, v15, :cond_2a

    const/4 v14, 0x3

    if-ne v0, v14, :cond_29

    move-object/from16 v0, p2

    goto :goto_16

    :cond_29
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_2a
    const-string v0, "G5"

    goto :goto_16

    :cond_2b
    const-string v0, "GGG"

    goto :goto_16

    :cond_2c
    const-string v0, "GGGG"

    :goto_16
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_2f

    const/4 v7, 0x1

    if-eq v0, v7, :cond_2e

    const/4 v15, 0x2

    if-ne v0, v15, :cond_2d

    move-object/from16 v0, p2

    goto :goto_17

    :cond_2d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_2e
    const-string/jumbo v0, "yy"

    goto :goto_17

    :cond_2f
    const-string/jumbo v0, "yyyy"

    :goto_17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v20 .. v20}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_35

    const/4 v7, 0x1

    if-eq v0, v7, :cond_34

    const/4 v15, 0x2

    if-eq v0, v15, :cond_33

    const/4 v14, 0x3

    if-eq v0, v14, :cond_32

    const/4 v2, 0x4

    if-eq v0, v2, :cond_31

    const/4 v2, 0x5

    if-ne v0, v2, :cond_30

    move-object/from16 v0, p2

    goto :goto_18

    :cond_30
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_31
    const-string v0, "MMMMM"

    goto :goto_18

    :cond_32
    const-string v0, "MMM"

    goto :goto_18

    :cond_33
    const-string v0, "MMMM"

    goto :goto_18

    :cond_34
    const-string v0, "MM"

    goto :goto_18

    :cond_35
    const-string v0, "M"

    :goto_18
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v21 .. v21}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_38

    const/4 v7, 0x1

    if-eq v0, v7, :cond_37

    const/4 v15, 0x2

    if-ne v0, v15, :cond_36

    move-object/from16 v0, p2

    goto :goto_19

    :cond_36
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_37
    const-string v0, "dd"

    goto :goto_19

    :cond_38
    const-string v0, "d"

    :goto_19
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eq v4, v8, :cond_3d

    if-ne v4, v5, :cond_39

    goto :goto_1b

    :cond_39
    invoke-virtual/range {v22 .. v22}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_3c

    const/4 v7, 0x1

    if-eq v0, v7, :cond_3b

    const/4 v15, 0x2

    if-ne v0, v15, :cond_3a

    move-object/from16 v0, p2

    goto :goto_1a

    :cond_3a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_3b
    const-string v0, "kk"

    goto :goto_1a

    :cond_3c
    const-string v0, "k"

    :goto_1a
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1d

    :cond_3d
    :goto_1b
    invoke-virtual/range {v22 .. v22}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_40

    const/4 v7, 0x1

    if-eq v0, v7, :cond_3f

    const/4 v15, 0x2

    if-ne v0, v15, :cond_3e

    move-object/from16 v0, p2

    goto :goto_1c

    :cond_3e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_3f
    const-string v0, "hh"

    goto :goto_1c

    :cond_40
    const-string v0, "h"

    :goto_1c
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_1d
    invoke-virtual/range {v23 .. v23}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_43

    const/4 v7, 0x1

    if-eq v0, v7, :cond_42

    const/4 v15, 0x2

    if-ne v0, v15, :cond_41

    move-object/from16 v0, p2

    goto :goto_1e

    :cond_41
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_42
    const-string v0, "mm"

    goto :goto_1e

    :cond_43
    const-string v0, "m"

    :goto_1e
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v24 .. v24}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_46

    const/4 v4, 0x1

    if-eq v0, v4, :cond_45

    const/4 v8, 0x2

    if-ne v0, v8, :cond_44

    move-object/from16 v0, p2

    goto :goto_1f

    :cond_44
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_45
    const-string v0, "ss"

    goto :goto_1f

    :cond_46
    const-string v0, "s"

    :goto_1f
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v25 .. v25}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :pswitch_0
    move-object/from16 v4, p2

    goto :goto_20

    :pswitch_1
    const-string v4, "v"

    goto :goto_20

    :pswitch_2
    const-string v4, "O"

    goto :goto_20

    :pswitch_3
    const-string/jumbo v4, "z"

    goto :goto_20

    :pswitch_4
    const-string v4, "vvvv"

    goto :goto_20

    :pswitch_5
    const-string v4, "OOOO"

    goto :goto_20

    :pswitch_6
    const-string/jumbo v4, "zzzz"

    :goto_20
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto/16 :goto_29

    :cond_47
    :goto_21
    if-ne v14, v2, :cond_48

    invoke-static {v15}, LQ71;->H(Lro0;)I

    move-result v0

    invoke-virtual/range {v36 .. v36}, LNQ0;->c()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/icu/util/ULocale;

    invoke-static {v0, v2}, Landroid/icu/text/DateFormat;->getTimeInstance(ILandroid/icu/util/ULocale;)Landroid/icu/text/DateFormat;

    move-result-object v0

    check-cast v0, Landroid/icu/text/SimpleDateFormat;

    invoke-virtual {v0}, Landroid/icu/text/SimpleDateFormat;->toLocalizedPattern()Ljava/lang/String;

    move-result-object v0

    goto :goto_22

    :cond_48
    if-ne v15, v0, :cond_49

    invoke-static {v14}, LQ71;->F(Lio0;)I

    move-result v0

    invoke-virtual/range {v36 .. v36}, LNQ0;->c()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/icu/util/ULocale;

    invoke-static {v0, v2}, Landroid/icu/text/DateFormat;->getDateInstance(ILandroid/icu/util/ULocale;)Landroid/icu/text/DateFormat;

    move-result-object v0

    check-cast v0, Landroid/icu/text/SimpleDateFormat;

    invoke-virtual {v0}, Landroid/icu/text/SimpleDateFormat;->toLocalizedPattern()Ljava/lang/String;

    move-result-object v0

    goto :goto_22

    :cond_49
    invoke-static {v14}, LQ71;->F(Lio0;)I

    move-result v0

    invoke-static {v15}, LQ71;->H(Lro0;)I

    move-result v2

    invoke-virtual/range {v36 .. v36}, LNQ0;->c()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Landroid/icu/util/ULocale;

    invoke-static {v0, v2, v14}, Landroid/icu/text/DateFormat;->getDateTimeInstance(IILandroid/icu/util/ULocale;)Landroid/icu/text/DateFormat;

    move-result-object v0

    check-cast v0, Landroid/icu/text/SimpleDateFormat;

    invoke-virtual {v0}, Landroid/icu/text/SimpleDateFormat;->toLocalizedPattern()Ljava/lang/String;

    move-result-object v0

    :goto_22
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v36 .. v36}, LNQ0;->d()Ljava/util/HashMap;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    const/16 v14, 0x6b

    if-eqz v2, :cond_4d

    invoke-virtual {v0, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eq v0, v12, :cond_4a

    if-ne v0, v13, :cond_4b

    :cond_4a
    const/4 v0, 0x3

    goto :goto_23

    :cond_4b
    move-object/from16 v2, v29

    if-eq v0, v2, :cond_4c

    move-object/from16 v2, v30

    if-ne v0, v2, :cond_4d

    :cond_4c
    const/4 v0, 0x3

    new-array v2, v0, [C

    fill-array-data v2, :array_0

    invoke-static {v1, v2, v14}, LQ71;->x(Ljava/lang/StringBuilder;[CC)V

    goto :goto_24

    :goto_23
    new-array v2, v0, [C

    fill-array-data v2, :array_1

    move/from16 v0, p1

    invoke-static {v1, v2, v0}, LQ71;->x(Ljava/lang/StringBuilder;[CC)V

    :cond_4d
    :goto_24
    if-eq v4, v8, :cond_4e

    if-ne v4, v5, :cond_4f

    :cond_4e
    const/4 v0, 0x3

    goto :goto_27

    :cond_4f
    if-eq v4, v10, :cond_50

    if-ne v4, v7, :cond_51

    :cond_50
    const/4 v0, 0x3

    goto :goto_26

    :cond_51
    const/4 v0, 0x3

    :goto_25
    const/16 v4, 0x68

    goto :goto_28

    :goto_26
    new-array v2, v0, [C

    fill-array-data v2, :array_2

    invoke-static {v1, v2, v14}, LQ71;->x(Ljava/lang/StringBuilder;[CC)V

    goto :goto_25

    :goto_27
    new-array v2, v0, [C

    fill-array-data v2, :array_3

    const/16 v4, 0x68

    invoke-static {v1, v2, v4}, LQ71;->x(Ljava/lang/StringBuilder;[CC)V

    :goto_28
    if-nez v31, :cond_53

    instance-of v2, v9, LOz0;

    if-nez v2, :cond_53

    check-cast v9, Ljava/lang/Boolean;

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_52

    new-array v0, v0, [C

    fill-array-data v0, :array_4

    invoke-static {v1, v0, v4}, LQ71;->x(Ljava/lang/StringBuilder;[CC)V

    goto :goto_29

    :cond_52
    new-array v0, v0, [C

    fill-array-data v0, :array_5

    invoke-static {v1, v0, v14}, LQ71;->x(Ljava/lang/StringBuilder;[CC)V

    :cond_53
    :goto_29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_54

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual/range {v36 .. v36}, LNQ0;->a()LNQ0;

    move-result-object v2

    move-object/from16 v3, v28

    invoke-virtual {v2, v3, v1}, LNQ0;->e(Ljava/lang/String;Ljava/util/ArrayList;)V

    invoke-virtual {v2}, LNQ0;->c()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/icu/util/ULocale;

    invoke-static {v1}, Landroid/icu/util/Calendar;->getInstance(Landroid/icu/util/ULocale;)Landroid/icu/util/Calendar;

    move-result-object v3

    goto :goto_2a

    :cond_54
    const/4 v3, 0x0

    :goto_2a
    invoke-virtual {v11}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_56

    :try_start_2
    invoke-static {v11}, Landroid/icu/text/NumberingSystem;->getInstanceByName(Ljava/lang/String;)Landroid/icu/text/NumberingSystem;

    move-result-object v1
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_2

    if-eqz v1, :cond_55

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v4, v34

    move-object/from16 v2, v36

    invoke-virtual {v2, v4, v1}, LNQ0;->e(Ljava/lang/String;Ljava/util/ArrayList;)V

    goto :goto_2b

    :cond_55
    new-instance v0, Lcom/facebook/hermes/intl/JSRangeErrorException;

    move-object/from16 v1, v35

    invoke-virtual {v1, v11}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    :catch_2
    move-object/from16 v1, v35

    new-instance v0, Lcom/facebook/hermes/intl/JSRangeErrorException;

    invoke-virtual {v1, v11}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_56
    move-object/from16 v2, v36

    :goto_2b
    if-eqz v3, :cond_57

    invoke-virtual {v2}, LNQ0;->c()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/icu/util/ULocale;

    invoke-static {v3, v0, v1}, Landroid/icu/text/DateFormat;->getPatternInstance(Landroid/icu/util/Calendar;Ljava/lang/String;Landroid/icu/util/ULocale;)Landroid/icu/text/DateFormat;

    move-result-object v0

    move-object/from16 v1, v33

    iput-object v0, v1, LQ71;->a:Ljava/lang/Object;

    goto :goto_2c

    :cond_57
    move-object/from16 v1, v33

    invoke-virtual {v2}, LNQ0;->c()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/icu/util/ULocale;

    invoke-static {v0, v2}, Landroid/icu/text/DateFormat;->getPatternInstance(Ljava/lang/String;Landroid/icu/util/ULocale;)Landroid/icu/text/DateFormat;

    move-result-object v0

    iput-object v0, v1, LQ71;->a:Ljava/lang/Object;

    :goto_2c
    invoke-static/range {v27 .. v27}, Landroid/icu/util/TimeZone;->getTimeZone(Ljava/lang/String;)Landroid/icu/util/TimeZone;

    move-result-object v0

    iget-object v1, v1, LQ71;->a:Ljava/lang/Object;

    check-cast v1, Landroid/icu/text/DateFormat;

    invoke-virtual {v1, v0}, Landroid/icu/text/DateFormat;->setTimeZone(Landroid/icu/util/TimeZone;)V

    return-void

    :cond_58
    move-object/from16 v34, v5

    move/from16 v31, v10

    move-object/from16 v7, v22

    move-object/from16 v10, v28

    move-object/from16 v5, v29

    const/4 v0, 0x3

    const/4 v8, 0x2

    const/16 v17, 0x4

    const/16 v20, 0x0

    move-object/from16 v28, v4

    move-object/from16 v29, v14

    move-object/from16 v14, v26

    const/4 v4, 0x1

    add-int/lit8 v18, v32, 0x1

    move-object/from16 v0, p0

    move/from16 v7, v18

    move-object/from16 v4, v28

    move-object/from16 v14, v29

    move-object/from16 v8, v33

    move-object/from16 v29, v5

    move-object/from16 v28, v10

    move/from16 v10, v31

    move-object/from16 v5, v34

    goto/16 :goto_9

    :cond_59
    new-instance v0, Lcom/facebook/hermes/intl/JSRangeErrorException;

    const-string v1, "Invalid timezone name!"

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5a
    new-instance v0, Lcom/facebook/hermes/intl/JSRangeErrorException;

    const-string v1, "Invalid options object !"

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :array_0
    .array-data 2
        0x68s
        0x48s
        0x4bs
    .end array-data

    nop

    :array_1
    .array-data 2
        0x48s
        0x4bs
        0x6bs
    .end array-data

    nop

    :array_2
    .array-data 2
        0x68s
        0x48s
        0x4bs
    .end array-data

    nop

    :array_3
    .array-data 2
        0x48s
        0x4bs
        0x6bs
    .end array-data

    nop

    :array_4
    .array-data 2
        0x48s
        0x4bs
        0x6bs
    .end array-data

    nop

    :array_5
    .array-data 2
        0x68s
        0x48s
        0x4bs
    .end array-data
.end method

.method public static a(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v1, 0x0

    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v1, v2, :cond_1

    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v3, 0x41

    if-lt v2, v3, :cond_0

    const/16 v3, 0x5a

    if-gt v2, v3, :cond_0

    add-int/lit8 v2, v2, 0x20

    int-to-char v2, v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static supportedLocalesOf(Ljava/util/List;Ljava/util/Map;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/facebook/hermes/intl/JSRangeErrorException;
        }
    .end annotation

    .annotation build LkV;
    .end annotation

    sget-object v0, LLV1;->d:[Ljava/lang/String;

    check-cast p1, Ljava/util/Map;

    const-string v1, "localeMatcher"

    const/4 v2, 0x2

    const-string v3, "best fit"

    invoke-static {p1, v1, v2, v0, v3}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    new-array v0, v0, [Ljava/lang/String;

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-interface {p0, v0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Ljava/lang/String;

    invoke-static {p0}, LGz0;->B([Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_0
    invoke-interface {p0, v0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Ljava/lang/String;

    invoke-static {p0}, LGz0;->T([Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public format(D)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/facebook/hermes/intl/JSRangeErrorException;
        }
    .end annotation

    .annotation build LkV;
    .end annotation

    iget-object v0, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->a:LQ71;

    iget-object v0, v0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, Landroid/icu/text/DateFormat;

    new-instance v1, Ljava/util/Date;

    double-to-long p1, p1

    invoke-direct {v1, p1, p2}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v0, v1}, Landroid/icu/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public formatToParts(D)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(D)",
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/facebook/hermes/intl/JSRangeErrorException;
        }
    .end annotation

    .annotation build LkV;
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->a:LQ71;

    iget-object v1, v1, LQ71;->a:Ljava/lang/Object;

    check-cast v1, Landroid/icu/text/DateFormat;

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/text/Format;->formatToCharacterIterator(Ljava/lang/Object;)Ljava/text/AttributedCharacterIterator;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {p1}, Ljava/text/CharacterIterator;->first()C

    move-result v1

    :goto_0
    const v2, 0xffff

    if-eq v1, v2, :cond_f

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Ljava/text/CharacterIterator;->getIndex()I

    move-result v1

    add-int/lit8 v1, v1, 0x1

    invoke-interface {p1}, Ljava/text/AttributedCharacterIterator;->getRunLimit()I

    move-result v2

    if-ne v1, v2, :cond_e

    invoke-interface {p1}, Ljava/text/AttributedCharacterIterator;->getAttributes()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const-string v3, "literal"

    if-eqz v2, :cond_d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/text/AttributedCharacterIterator$Attribute;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    sget-object v4, Landroid/icu/text/DateFormat$Field;->DAY_OF_WEEK:Landroid/icu/text/DateFormat$Field;

    if-ne v1, v4, :cond_0

    const-string v3, "weekday"

    goto/16 :goto_2

    :cond_0
    sget-object v4, Landroid/icu/text/DateFormat$Field;->ERA:Landroid/icu/text/DateFormat$Field;

    if-ne v1, v4, :cond_1

    const-string v3, "era"

    goto/16 :goto_2

    :cond_1
    sget-object v4, Landroid/icu/text/DateFormat$Field;->YEAR:Landroid/icu/text/DateFormat$Field;

    if-ne v1, v4, :cond_2

    :try_start_0
    invoke-static {v2}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    const-string/jumbo v3, "year"
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    const-string/jumbo v3, "yearName"

    goto :goto_2

    :cond_2
    sget-object v2, Landroid/icu/text/DateFormat$Field;->MONTH:Landroid/icu/text/DateFormat$Field;

    if-ne v1, v2, :cond_3

    const-string v3, "month"

    goto :goto_2

    :cond_3
    sget-object v2, Landroid/icu/text/DateFormat$Field;->DAY_OF_MONTH:Landroid/icu/text/DateFormat$Field;

    if-ne v1, v2, :cond_4

    const-string v3, "day"

    goto :goto_2

    :cond_4
    sget-object v2, Landroid/icu/text/DateFormat$Field;->HOUR0:Landroid/icu/text/DateFormat$Field;

    const-string v4, "hour"

    if-ne v1, v2, :cond_5

    :goto_1
    move-object v3, v4

    goto :goto_2

    :cond_5
    sget-object v2, Landroid/icu/text/DateFormat$Field;->HOUR1:Landroid/icu/text/DateFormat$Field;

    if-ne v1, v2, :cond_6

    goto :goto_1

    :cond_6
    sget-object v2, Landroid/icu/text/DateFormat$Field;->HOUR_OF_DAY0:Landroid/icu/text/DateFormat$Field;

    if-ne v1, v2, :cond_7

    goto :goto_1

    :cond_7
    sget-object v2, Landroid/icu/text/DateFormat$Field;->HOUR_OF_DAY1:Landroid/icu/text/DateFormat$Field;

    if-ne v1, v2, :cond_8

    goto :goto_1

    :cond_8
    sget-object v2, Landroid/icu/text/DateFormat$Field;->MINUTE:Landroid/icu/text/DateFormat$Field;

    if-ne v1, v2, :cond_9

    const-string v3, "minute"

    goto :goto_2

    :cond_9
    sget-object v2, Landroid/icu/text/DateFormat$Field;->SECOND:Landroid/icu/text/DateFormat$Field;

    if-ne v1, v2, :cond_a

    const-string v3, "second"

    goto :goto_2

    :cond_a
    sget-object v2, Landroid/icu/text/DateFormat$Field;->TIME_ZONE:Landroid/icu/text/DateFormat$Field;

    if-ne v1, v2, :cond_b

    const-string v3, "timeZoneName"

    goto :goto_2

    :cond_b
    sget-object v2, Landroid/icu/text/DateFormat$Field;->AM_PM:Landroid/icu/text/DateFormat$Field;

    if-ne v1, v2, :cond_c

    const-string v3, "dayPeriod"

    goto :goto_2

    :cond_c
    invoke-virtual {v1}, Ljava/text/AttributedCharacterIterator$Attribute;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "android.icu.text.DateFormat$Field(related year)"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_d

    const-string v3, "relatedYear"

    :cond_d
    :goto_2
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->setLength(I)V

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    const-string v4, "type"

    invoke-virtual {v2, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "value"

    invoke-virtual {v2, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_e
    invoke-interface {p1}, Ljava/text/CharacterIterator;->next()C

    move-result v1

    goto/16 :goto_0

    :cond_f
    return-object v0
.end method

.method public resolvedOptions()Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/facebook/hermes/intl/JSRangeErrorException;
        }
    .end annotation

    .annotation build LkV;
    .end annotation

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iget-object v1, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->c:LNQ0;

    invoke-virtual {v1}, LNQ0;->f()Ljava/lang/String;

    move-result-object v1

    const-string v2, "locale"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "numberingSystem"

    iget-object v2, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->g:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "calendar"

    iget-object v2, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->e:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "timeZone"

    iget-object v2, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->u:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lno0;->e:Lno0;

    iget-object v2, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->i:Lno0;

    if-eq v2, v1, :cond_2

    const-string v1, "hourCycle"

    invoke-virtual {v2}, Lno0;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lno0;->a:Lno0;

    const-string v2, "hour12"

    iget-object v3, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->i:Lno0;

    if-eq v3, v1, :cond_1

    sget-object v1, Lno0;->b:Lno0;

    if-ne v3, v1, :cond_0

    goto :goto_0

    :cond_0
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_1
    :goto_0
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    :goto_1
    sget-object v1, Lto0;->a:Lto0;

    iget-object v2, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->j:Lto0;

    if-eq v2, v1, :cond_3

    const-string v1, "weekday"

    invoke-virtual {v2}, Lto0;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    sget-object v1, Lko0;->a:Lko0;

    iget-object v2, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->k:Lko0;

    if-eq v2, v1, :cond_4

    const-string v1, "era"

    invoke-virtual {v2}, Lko0;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    sget-object v1, Luo0;->a:Luo0;

    iget-object v2, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->l:Luo0;

    if-eq v2, v1, :cond_5

    const-string/jumbo v1, "year"

    invoke-virtual {v2}, Luo0;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    sget-object v1, Lpo0;->a:Lpo0;

    iget-object v2, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->m:Lpo0;

    if-eq v2, v1, :cond_6

    const-string v1, "month"

    invoke-virtual {v2}, Lpo0;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6
    sget-object v1, Ljo0;->a:Ljo0;

    iget-object v2, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->n:Ljo0;

    if-eq v2, v1, :cond_7

    const-string v1, "day"

    invoke-virtual {v2}, Ljo0;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    sget-object v1, Lmo0;->a:Lmo0;

    iget-object v2, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->o:Lmo0;

    if-eq v2, v1, :cond_8

    const-string v1, "hour"

    invoke-virtual {v2}, Lmo0;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_8
    sget-object v1, Loo0;->a:Loo0;

    iget-object v2, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->p:Loo0;

    if-eq v2, v1, :cond_9

    const-string v1, "minute"

    invoke-virtual {v2}, Loo0;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_9
    sget-object v1, Lqo0;->a:Lqo0;

    iget-object v2, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->q:Lqo0;

    if-eq v2, v1, :cond_a

    const-string v1, "second"

    invoke-virtual {v2}, Lqo0;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a
    sget-object v1, Lso0;->a:Lso0;

    iget-object v2, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->r:Lso0;

    if-eq v2, v1, :cond_b

    const-string v1, "timeZoneName"

    invoke-virtual {v2}, Lso0;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_b
    sget-object v1, Lio0;->a:Lio0;

    iget-object v2, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->s:Lio0;

    if-eq v2, v1, :cond_c

    const-string v1, "dateStyle"

    invoke-virtual {v2}, Lio0;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_c
    sget-object v1, Lro0;->a:Lro0;

    iget-object v2, p0, Lcom/facebook/hermes/intl/DateTimeFormat;->t:Lro0;

    if-eq v2, v1, :cond_d

    const-string v1, "timeStyle"

    invoke-virtual {v2}, Lro0;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_d
    return-object v0
.end method
