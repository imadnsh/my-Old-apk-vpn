.class public Lcom/facebook/hermes/intl/NumberFormat;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build LkV;
.end annotation


# static fields
.field public static final v:[Ljava/lang/String;


# instance fields
.field public final a:LAo0;

.field public final b:Ljava/lang/String;

.field public final c:Lwo0;

.field public final d:Lxo0;

.field public final e:Ljava/lang/String;

.field public final f:LBo0;

.field public final g:Z

.field public final h:I

.field public final i:I

.field public final j:I

.field public final k:I

.field public final l:I

.field public final m:I

.field public final n:Lzo0;

.field public final o:LyQ;

.field public final p:Z

.field public final q:Ljava/lang/String;

.field public final r:Lyo0;

.field public final s:Lvo0;

.field public final t:LNQ0;

.field public final u:LNQ0;


# direct methods
.method static constructor <clinit>()V
    .locals 44

    const-string/jumbo v42, "yard"

    const-string/jumbo v43, "year"

    const-string v1, "acre"

    const-string v2, "bit"

    const-string v3, "byte"

    const-string v4, "celsius"

    const-string v5, "centimeter"

    const-string v6, "day"

    const-string v7, "degree"

    const-string v8, "fahrenheit"

    const-string v9, "fluid-ounce"

    const-string v10, "foot"

    const-string v11, "gallon"

    const-string v12, "gigabit"

    const-string v13, "gigabyte"

    const-string v14, "gram"

    const-string v15, "hectare"

    const-string v16, "hour"

    const-string v17, "inch"

    const-string v18, "kilobit"

    const-string v19, "kilobyte"

    const-string v20, "kilogram"

    const-string v21, "kilometer"

    const-string v22, "liter"

    const-string v23, "megabit"

    const-string v24, "megabyte"

    const-string v25, "meter"

    const-string v26, "mile"

    const-string v27, "mile-scandinavian"

    const-string v28, "milliliter"

    const-string v29, "millimeter"

    const-string v30, "millisecond"

    const-string v31, "minute"

    const-string v32, "month"

    const-string v33, "ounce"

    const-string v34, "percent"

    const-string v35, "petabyte"

    const-string v36, "pound"

    const-string v37, "second"

    const-string v38, "stone"

    const-string v39, "terabit"

    const-string v40, "terabyte"

    const-string v41, "week"

    filled-new-array/range {v1 .. v43}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/facebook/hermes/intl/NumberFormat;->v:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Ljava/util/Map;)V
    .locals 30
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

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v2, 0x0

    iput-object v2, v0, Lcom/facebook/hermes/intl/NumberFormat;->b:Ljava/lang/String;

    sget-object v3, Lwo0;->a:Lwo0;

    iput-object v3, v0, Lcom/facebook/hermes/intl/NumberFormat;->c:Lwo0;

    sget-object v3, Lxo0;->a:Lxo0;

    iput-object v3, v0, Lcom/facebook/hermes/intl/NumberFormat;->d:Lxo0;

    iput-object v2, v0, Lcom/facebook/hermes/intl/NumberFormat;->e:Ljava/lang/String;

    const/4 v4, 0x1

    iput-boolean v4, v0, Lcom/facebook/hermes/intl/NumberFormat;->g:Z

    const/4 v5, -0x1

    iput v5, v0, Lcom/facebook/hermes/intl/NumberFormat;->h:I

    iput v5, v0, Lcom/facebook/hermes/intl/NumberFormat;->i:I

    iput v5, v0, Lcom/facebook/hermes/intl/NumberFormat;->j:I

    iput v5, v0, Lcom/facebook/hermes/intl/NumberFormat;->k:I

    iput v5, v0, Lcom/facebook/hermes/intl/NumberFormat;->l:I

    sget-object v6, Lzo0;->a:Lzo0;

    iput-object v6, v0, Lcom/facebook/hermes/intl/NumberFormat;->n:Lzo0;

    iput-object v2, v0, Lcom/facebook/hermes/intl/NumberFormat;->q:Ljava/lang/String;

    iput-object v2, v0, Lcom/facebook/hermes/intl/NumberFormat;->r:Lyo0;

    iput-object v2, v0, Lcom/facebook/hermes/intl/NumberFormat;->t:LNQ0;

    iput-object v2, v0, Lcom/facebook/hermes/intl/NumberFormat;->u:LNQ0;

    new-instance v6, LyQ;

    const/4 v7, 0x4

    const/4 v8, 0x0

    invoke-direct {v6, v7, v8}, LyQ;-><init>(IZ)V

    iput-object v6, v0, Lcom/facebook/hermes/intl/NumberFormat;->o:LyQ;

    const-wide/16 v9, 0x0

    invoke-static {v9, v10}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v9

    new-instance v10, Ljava/util/HashMap;

    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    sget-object v11, LLV1;->d:[Ljava/lang/String;

    move-object v12, v1

    check-cast v12, Ljava/util/Map;

    const-string v13, "localeMatcher"

    const/4 v14, 0x2

    const-string v15, "best fit"

    invoke-static {v12, v13, v14, v11, v15}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    invoke-virtual {v10, v13, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v11, LsC2;->c:LPz0;

    const-string v13, "numberingSystem"

    invoke-static {v12, v13, v14, v11, v11}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    instance-of v15, v13, LPz0;

    const/4 v5, 0x3

    if-nez v15, :cond_1

    move-object v15, v13

    check-cast v15, Ljava/lang/String;

    invoke-virtual {v15}, Ljava/lang/String;->length()I

    move-result v16

    add-int/lit8 v2, v16, -0x1

    const/16 v7, 0x8

    invoke-static {v8, v2, v15, v5, v7}, Lqh2;->W(IILjava/lang/CharSequence;II)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Lcom/facebook/hermes/intl/JSRangeErrorException;

    const-string v2, "Invalid numbering system !"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    const-string v2, "nu"

    invoke-virtual {v10, v2, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    move-object/from16 v13, p1

    invoke-static {v13, v10, v7}, Lfk0;->j0(Ljava/util/List;Ljava/util/HashMap;Ljava/util/List;)Ljava/util/HashMap;

    move-result-object v7

    const-string v10, "locale"

    invoke-virtual {v7, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LNQ0;

    iput-object v10, v0, Lcom/facebook/hermes/intl/NumberFormat;->t:LNQ0;

    invoke-virtual {v10}, LNQ0;->a()LNQ0;

    move-result-object v10

    iput-object v10, v0, Lcom/facebook/hermes/intl/NumberFormat;->u:LNQ0;

    invoke-static {v7, v2}, LsC2;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v7

    instance-of v10, v7, LOz0;

    if-nez v10, :cond_2

    iput-boolean v8, v0, Lcom/facebook/hermes/intl/NumberFormat;->p:Z

    check-cast v7, Ljava/lang/String;

    iput-object v7, v0, Lcom/facebook/hermes/intl/NumberFormat;->q:Ljava/lang/String;

    goto :goto_1

    :cond_2
    iput-boolean v4, v0, Lcom/facebook/hermes/intl/NumberFormat;->p:Z

    iget-object v7, v0, Lcom/facebook/hermes/intl/NumberFormat;->t:LNQ0;

    invoke-virtual {v7}, LNQ0;->c()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/icu/util/ULocale;

    invoke-static {v7}, Landroid/icu/text/NumberingSystem;->getInstance(Landroid/icu/util/ULocale;)Landroid/icu/text/NumberingSystem;

    move-result-object v7

    invoke-virtual {v7}, Landroid/icu/text/NumberingSystem;->getName()Ljava/lang/String;

    move-result-object v7

    iput-object v7, v0, Lcom/facebook/hermes/intl/NumberFormat;->q:Ljava/lang/String;

    :goto_1
    const-string v7, "decimal"

    const-string v10, "percent"

    const-string v13, "currency"

    const-string v15, "unit"

    filled-new-array {v7, v10, v13, v15}, [Ljava/lang/String;

    move-result-object v10

    const-string v4, "style"

    invoke-static {v12, v4, v14, v10, v7}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    const-class v7, LAo0;

    check-cast v4, Ljava/lang/String;

    invoke-static {v7, v4}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v4

    check-cast v4, LAo0;

    iput-object v4, v0, Lcom/facebook/hermes/intl/NumberFormat;->a:LAo0;

    invoke-static {v12, v13, v14, v11, v11}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v7, v4, LPz0;

    sget-object v10, LAo0;->c:LAo0;

    if-eqz v7, :cond_4

    iget-object v7, v0, Lcom/facebook/hermes/intl/NumberFormat;->a:LAo0;

    if-eq v7, v10, :cond_3

    goto :goto_2

    :cond_3
    new-instance v1, Lcom/facebook/hermes/intl/JSRangeErrorException;

    const-string v2, "Expected currency style !"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_4
    move-object v7, v4

    check-cast v7, Ljava/lang/String;

    invoke-static {v7}, Lcom/facebook/hermes/intl/NumberFormat;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v13, "^[A-Z][A-Z][A-Z]$"

    invoke-virtual {v7, v13}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_3d

    :goto_2
    const-string v7, "code"

    const-string v13, "name"

    const-string v5, "symbol"

    const-string v8, "narrowSymbol"

    filled-new-array {v5, v8, v7, v13}, [Ljava/lang/String;

    move-result-object v7

    const-string v8, "currencyDisplay"

    invoke-static {v12, v8, v14, v7, v5}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    const-string v7, "accounting"

    const-string v8, "standard"

    filled-new-array {v7, v8}, [Ljava/lang/String;

    move-result-object v7

    const-string v13, "currencySign"

    invoke-static {v12, v13, v14, v7, v8}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    invoke-static {v12, v15, v14, v11, v11}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    instance-of v15, v13, LPz0;

    const/16 p1, 0x5

    sget-object v14, LAo0;->d:LAo0;

    if-eqz v15, :cond_6

    iget-object v15, v0, Lcom/facebook/hermes/intl/NumberFormat;->a:LAo0;

    if-eq v15, v14, :cond_5

    move-object/from16 v18, v4

    :goto_3
    move-object/from16 v19, v5

    move-object/from16 v20, v7

    move-object/from16 v21, v13

    goto :goto_4

    :cond_5
    new-instance v1, Lcom/facebook/hermes/intl/JSRangeErrorException;

    const-string v2, "Expected unit !"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_6
    move-object v15, v13

    check-cast v15, Ljava/lang/String;

    move-object/from16 v18, v4

    sget-object v4, Lcom/facebook/hermes/intl/NumberFormat;->v:[Ljava/lang/String;

    invoke-static {v4, v15}, Ljava/util/Arrays;->binarySearch([Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v19

    if-ltz v19, :cond_7

    goto :goto_3

    :cond_7
    move-object/from16 v19, v5

    const-string v5, "-per-"

    move-object/from16 v20, v7

    invoke-virtual {v15, v5}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v7

    if-ltz v7, :cond_3c

    move-object/from16 v21, v13

    add-int/lit8 v13, v7, 0x1

    invoke-virtual {v15, v5, v13}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    move-result v5

    if-gez v5, :cond_3c

    const/4 v5, 0x0

    invoke-virtual {v15, v5, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v13

    invoke-static {v4, v13}, Ljava/util/Arrays;->binarySearch([Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v5

    if-ltz v5, :cond_3c

    add-int/lit8 v7, v7, 0x5

    invoke-virtual {v15, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Ljava/util/Arrays;->binarySearch([Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v4

    if-ltz v4, :cond_3c

    :goto_4
    const-string v4, "narrow"

    const-string v5, "long"

    const-string v7, "short"

    filled-new-array {v5, v7, v4}, [Ljava/lang/String;

    move-result-object v4

    const-string v13, "unitDisplay"

    const/4 v15, 0x2

    invoke-static {v12, v13, v15, v4, v7}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    iget-object v13, v0, Lcom/facebook/hermes/intl/NumberFormat;->a:LAo0;

    if-ne v13, v10, :cond_8

    move-object/from16 v4, v18

    check-cast v4, Ljava/lang/String;

    invoke-static {v4}, Lcom/facebook/hermes/intl/NumberFormat;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iput-object v4, v0, Lcom/facebook/hermes/intl/NumberFormat;->b:Ljava/lang/String;

    const-class v4, Lwo0;

    move-object/from16 v13, v19

    check-cast v13, Ljava/lang/String;

    invoke-static {v4, v13}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v4

    check-cast v4, Lwo0;

    iput-object v4, v0, Lcom/facebook/hermes/intl/NumberFormat;->c:Lwo0;

    const-class v4, Lxo0;

    move-object/from16 v13, v20

    check-cast v13, Ljava/lang/String;

    invoke-static {v4, v13}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v4

    check-cast v4, Lxo0;

    iput-object v4, v0, Lcom/facebook/hermes/intl/NumberFormat;->d:Lxo0;

    goto :goto_5

    :cond_8
    if-ne v13, v14, :cond_9

    move-object/from16 v13, v21

    check-cast v13, Ljava/lang/String;

    iput-object v13, v0, Lcom/facebook/hermes/intl/NumberFormat;->e:Ljava/lang/String;

    const-class v13, LBo0;

    check-cast v4, Ljava/lang/String;

    invoke-static {v13, v4}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v4

    check-cast v4, LBo0;

    iput-object v4, v0, Lcom/facebook/hermes/intl/NumberFormat;->f:LBo0;

    :cond_9
    :goto_5
    iget-object v4, v0, Lcom/facebook/hermes/intl/NumberFormat;->a:LAo0;

    if-ne v4, v10, :cond_a

    iget-object v4, v0, Lcom/facebook/hermes/intl/NumberFormat;->b:Ljava/lang/String;

    :try_start_0
    invoke-static {v4}, Landroid/icu/util/Currency;->getInstance(Ljava/lang/String;)Landroid/icu/util/Currency;

    move-result-object v4

    invoke-virtual {v4}, Landroid/icu/util/Currency;->getDefaultFractionDigits()I

    move-result v4
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    move-object v13, v3

    int-to-double v3, v4

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v15

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    goto :goto_6

    :catch_0
    new-instance v1, Lcom/facebook/hermes/intl/JSRangeErrorException;

    const-string v2, "Invalid currency code !"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_a
    move-object v13, v3

    sget-object v3, LAo0;->b:LAo0;

    if-ne v4, v3, :cond_b

    move-object v3, v9

    move-object v15, v3

    goto :goto_6

    :cond_b
    const-wide/high16 v3, 0x4008000000000000L    # 3.0

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    move-object v15, v9

    :goto_6
    const-string v4, "engineering"

    move-object/from16 v18, v3

    const-string v3, "compact"

    move-object/from16 v19, v13

    const-string v13, "scientific"

    filled-new-array {v8, v13, v4, v3}, [Ljava/lang/String;

    move-result-object v3

    const-string v4, "notation"

    const/4 v13, 0x2

    invoke-static {v12, v4, v13, v3, v8}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    const-class v4, Lyo0;

    check-cast v3, Ljava/lang/String;

    invoke-static {v4, v3}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v3

    check-cast v3, Lyo0;

    iput-object v3, v0, Lcom/facebook/hermes/intl/NumberFormat;->r:Lyo0;

    const-wide/high16 v3, 0x4034000000000000L    # 20.0

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    const-wide/high16 v20, 0x3ff0000000000000L    # 1.0

    invoke-static/range {v20 .. v21}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    const-wide/high16 v20, 0x4035000000000000L    # 21.0

    invoke-static/range {v20 .. v21}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v8

    const-string v13, "minimumIntegerDigits"

    move-object/from16 v20, v15

    invoke-static {v1, v13}, LsC2;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v15

    invoke-static {v13, v15, v4, v8, v4}, Lfk0;->a(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Double;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    const-string v15, "minimumFractionDigits"

    move-object/from16 v21, v13

    invoke-static {v1, v15}, LsC2;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v13

    move-object/from16 v22, v10

    const-string v10, "maximumFractionDigits"

    move-object/from16 v23, v6

    invoke-static {v1, v10}, LsC2;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v24, v14

    const-string v14, "minimumSignificantDigits"

    move-object/from16 v25, v2

    invoke-static {v1, v14}, LsC2;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v26, v12

    const-string v12, "maximumSignificantDigits"

    invoke-static {v1, v12}, LsC2;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v21, Ljava/lang/Double;

    invoke-virtual/range {v21 .. v21}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v27

    move-object/from16 v29, v4

    move-object/from16 v21, v5

    invoke-static/range {v27 .. v28}, Ljava/lang/Math;->floor(D)D

    move-result-wide v4

    double-to-int v4, v4

    iput v4, v0, Lcom/facebook/hermes/intl/NumberFormat;->h:I

    instance-of v4, v2, LPz0;

    sget-object v5, Lyo0;->b:Lyo0;

    move/from16 v27, v4

    sget-object v4, Lyo0;->c:Lyo0;

    if-eqz v27, :cond_14

    move-object/from16 v27, v7

    instance-of v7, v1, LPz0;

    if-nez v7, :cond_c

    :goto_7
    const/4 v3, 0x1

    goto/16 :goto_a

    :cond_c
    instance-of v1, v13, LPz0;

    if-eqz v1, :cond_d

    instance-of v1, v6, LPz0;

    if-nez v1, :cond_e

    :cond_d
    const/4 v1, 0x2

    goto :goto_8

    :cond_e
    iget-object v1, v0, Lcom/facebook/hermes/intl/NumberFormat;->r:Lyo0;

    if-ne v1, v4, :cond_f

    const/4 v2, 0x3

    iput v2, v0, Lcom/facebook/hermes/intl/NumberFormat;->m:I

    goto/16 :goto_b

    :cond_f
    if-ne v1, v5, :cond_10

    const/4 v1, 0x2

    iput v1, v0, Lcom/facebook/hermes/intl/NumberFormat;->m:I

    move/from16 v2, p1

    iput v2, v0, Lcom/facebook/hermes/intl/NumberFormat;->j:I

    goto/16 :goto_b

    :cond_10
    const/4 v1, 0x2

    iput v1, v0, Lcom/facebook/hermes/intl/NumberFormat;->m:I

    invoke-virtual/range {v20 .. v20}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    move-result-wide v2

    double-to-int v2, v2

    iput v2, v0, Lcom/facebook/hermes/intl/NumberFormat;->i:I

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    move-result-wide v2

    double-to-int v2, v2

    iput v2, v0, Lcom/facebook/hermes/intl/NumberFormat;->j:I

    goto/16 :goto_b

    :goto_8
    iput v1, v0, Lcom/facebook/hermes/intl/NumberFormat;->m:I

    invoke-static {v15, v13, v9, v3, v11}, Lfk0;->a(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Double;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v10, v6, v9, v3, v11}, Lfk0;->a(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Double;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v1, LPz0;

    if-eqz v3, :cond_11

    invoke-virtual/range {v20 .. v20}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v6

    move-object v1, v2

    check-cast v1, Ljava/lang/Double;

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v8

    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->min(DD)D

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    goto :goto_9

    :cond_11
    instance-of v3, v2, LPz0;

    if-eqz v3, :cond_12

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    move-object v6, v1

    check-cast v6, Ljava/lang/Double;

    invoke-virtual {v6}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v6

    invoke-static {v2, v3, v6, v7}, Ljava/lang/Math;->max(DD)D

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    goto :goto_9

    :cond_12
    move-object v3, v1

    check-cast v3, Ljava/lang/Double;

    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v6

    move-object v3, v2

    check-cast v3, Ljava/lang/Double;

    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v8

    cmpl-double v3, v6, v8

    if-gtz v3, :cond_13

    :goto_9
    check-cast v1, Ljava/lang/Double;

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Math;->floor(D)D

    move-result-wide v6

    double-to-int v1, v6

    iput v1, v0, Lcom/facebook/hermes/intl/NumberFormat;->i:I

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    move-result-wide v1

    double-to-int v1, v1

    iput v1, v0, Lcom/facebook/hermes/intl/NumberFormat;->j:I

    goto :goto_b

    :cond_13
    new-instance v1, Lcom/facebook/hermes/intl/JSRangeErrorException;

    const-string v2, "minimumFractionDigits is greater than maximumFractionDigits"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_14
    move-object/from16 v27, v7

    goto/16 :goto_7

    :goto_a
    iput v3, v0, Lcom/facebook/hermes/intl/NumberFormat;->m:I

    move-object/from16 v3, v29

    invoke-static {v14, v2, v3, v8, v3}, Lfk0;->a(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Double;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v12, v1, v2, v8, v8}, Lfk0;->a(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Double;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v2, Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    move-result-wide v2

    double-to-int v2, v2

    iput v2, v0, Lcom/facebook/hermes/intl/NumberFormat;->k:I

    check-cast v1, Ljava/lang/Double;

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    move-result-wide v1

    double-to-int v1, v1

    iput v1, v0, Lcom/facebook/hermes/intl/NumberFormat;->l:I

    :goto_b
    const-string v1, "compactDisplay"

    move-object/from16 v2, v21

    move-object/from16 v3, v27

    filled-new-array {v3, v2}, [Ljava/lang/String;

    move-result-object v2

    move-object/from16 v6, v26

    const/4 v13, 0x2

    invoke-static {v6, v1, v13, v2, v3}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iget-object v2, v0, Lcom/facebook/hermes/intl/NumberFormat;->r:Lyo0;

    if-ne v2, v4, :cond_15

    const-class v2, Lvo0;

    check-cast v1, Ljava/lang/String;

    invoke-static {v2, v1}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v1

    check-cast v1, Lvo0;

    iput-object v1, v0, Lcom/facebook/hermes/intl/NumberFormat;->s:Lvo0;

    :cond_15
    const-string v1, "useGrouping"

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const/4 v3, 0x1

    invoke-static {v6, v1, v3, v11, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    iput-boolean v1, v0, Lcom/facebook/hermes/intl/NumberFormat;->g:Z

    const-string v1, "always"

    const-string v2, "exceptZero"

    const-string v3, "auto"

    const-string v7, "never"

    filled-new-array {v3, v7, v1, v2}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "signDisplay"

    const/4 v13, 0x2

    invoke-static {v6, v2, v13, v1, v3}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const-class v2, Lzo0;

    check-cast v1, Ljava/lang/String;

    invoke-static {v2, v1}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v1

    check-cast v1, Lzo0;

    iput-object v1, v0, Lcom/facebook/hermes/intl/NumberFormat;->n:Lzo0;

    iget-object v1, v0, Lcom/facebook/hermes/intl/NumberFormat;->t:LNQ0;

    iget-boolean v2, v0, Lcom/facebook/hermes/intl/NumberFormat;->p:Z

    const-string v3, ""

    if-eqz v2, :cond_16

    move-object v2, v3

    goto :goto_c

    :cond_16
    iget-object v2, v0, Lcom/facebook/hermes/intl/NumberFormat;->q:Ljava/lang/String;

    :goto_c
    iget-object v6, v0, Lcom/facebook/hermes/intl/NumberFormat;->a:LAo0;

    iget-object v7, v0, Lcom/facebook/hermes/intl/NumberFormat;->d:Lxo0;

    iget-object v8, v0, Lcom/facebook/hermes/intl/NumberFormat;->r:Lyo0;

    iget-object v9, v0, Lcom/facebook/hermes/intl/NumberFormat;->s:Lvo0;

    const-string v10, "Invalid numbering system: "

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v11

    if-nez v11, :cond_18

    :try_start_1
    invoke-static {v2}, Landroid/icu/text/NumberingSystem;->getInstanceByName(Ljava/lang/String;)Landroid/icu/text/NumberingSystem;

    move-result-object v11
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    if-eqz v11, :cond_17

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v10, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v2, v25

    invoke-virtual {v1, v2, v10}, LNQ0;->e(Ljava/lang/String;Ljava/util/ArrayList;)V

    goto :goto_d

    :cond_17
    new-instance v1, Lcom/facebook/hermes/intl/JSRangeErrorException;

    invoke-virtual {v10, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    :catch_1
    new-instance v1, Lcom/facebook/hermes/intl/JSRangeErrorException;

    invoke-virtual {v10, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_18
    :goto_d
    if-ne v8, v4, :cond_1c

    sget-object v2, LAo0;->a:LAo0;

    if-eq v6, v2, :cond_1a

    move-object/from16 v2, v24

    if-ne v6, v2, :cond_19

    goto :goto_f

    :cond_19
    :goto_e
    move-object/from16 v9, v23

    goto :goto_11

    :cond_1a
    move-object/from16 v2, v24

    :goto_f
    sget-object v4, Lvo0;->a:Lvo0;

    if-ne v9, v4, :cond_1b

    sget-object v4, Landroid/icu/text/CompactDecimalFormat$CompactStyle;->SHORT:Landroid/icu/text/CompactDecimalFormat$CompactStyle;

    goto :goto_10

    :cond_1b
    sget-object v4, Landroid/icu/text/CompactDecimalFormat$CompactStyle;->LONG:Landroid/icu/text/CompactDecimalFormat$CompactStyle;

    :goto_10
    invoke-virtual {v1}, LNQ0;->c()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/icu/util/ULocale;

    invoke-static {v5, v4}, Landroid/icu/text/CompactDecimalFormat;->getInstance(Landroid/icu/util/ULocale;Landroid/icu/text/CompactDecimalFormat$CompactStyle;)Landroid/icu/text/CompactDecimalFormat;

    move-result-object v4

    move-object/from16 v9, v23

    iput-object v4, v9, LyQ;->c:Ljava/lang/Object;

    iput-object v4, v9, LyQ;->b:Ljava/lang/Object;

    iput-object v1, v9, LyQ;->d:Ljava/lang/Object;

    iput-object v6, v9, LyQ;->e:Ljava/lang/Object;

    const/4 v1, 0x4

    invoke-virtual {v4, v1}, Landroid/icu/text/NumberFormat;->setRoundingMode(I)V

    goto :goto_14

    :cond_1c
    move-object/from16 v2, v24

    goto :goto_e

    :goto_11
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    const/4 v10, 0x1

    if-eq v4, v10, :cond_22

    const/4 v13, 0x2

    if-eq v4, v13, :cond_1f

    sget-object v4, Lyo0;->a:Lyo0;

    if-eq v8, v4, :cond_1e

    if-ne v8, v5, :cond_1d

    goto :goto_12

    :cond_1d
    const/4 v4, 0x0

    goto :goto_13

    :cond_1e
    :goto_12
    const/4 v4, 0x3

    goto :goto_13

    :cond_1f
    sget-object v4, Lxo0;->b:Lxo0;

    if-ne v7, v4, :cond_20

    const/4 v4, 0x7

    goto :goto_13

    :cond_20
    move-object/from16 v13, v19

    if-ne v7, v13, :cond_21

    const/4 v4, 0x1

    goto :goto_13

    :cond_21
    new-instance v1, Lcom/facebook/hermes/intl/JSRangeErrorException;

    const-string v2, "Unrecognized formatting style requested."

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_22
    const/4 v4, 0x2

    :goto_13
    invoke-virtual {v1}, LNQ0;->c()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/icu/util/ULocale;

    invoke-static {v7, v4}, Landroid/icu/text/NumberFormat;->getInstance(Landroid/icu/util/ULocale;I)Landroid/icu/text/NumberFormat;

    move-result-object v4

    if-ne v8, v5, :cond_23

    const/4 v5, 0x3

    invoke-virtual {v4, v5}, Landroid/icu/text/NumberFormat;->setMaximumIntegerDigits(I)V

    :cond_23
    iput-object v4, v9, LyQ;->c:Ljava/lang/Object;

    iput-object v4, v9, LyQ;->b:Ljava/lang/Object;

    iput-object v1, v9, LyQ;->d:Ljava/lang/Object;

    iput-object v6, v9, LyQ;->e:Ljava/lang/Object;

    const/4 v1, 0x4

    invoke-virtual {v4, v1}, Landroid/icu/text/NumberFormat;->setRoundingMode(I)V

    :goto_14
    iget-object v1, v0, Lcom/facebook/hermes/intl/NumberFormat;->b:Ljava/lang/String;

    iget-object v4, v0, Lcom/facebook/hermes/intl/NumberFormat;->c:Lwo0;

    iget-object v5, v9, LyQ;->e:Ljava/lang/Object;

    check-cast v5, LAo0;

    move-object/from16 v6, v22

    if-ne v5, v6, :cond_26

    invoke-static {v1}, Landroid/icu/util/Currency;->getInstance(Ljava/lang/String;)Landroid/icu/util/Currency;

    move-result-object v5

    iget-object v6, v9, LyQ;->c:Ljava/lang/Object;

    check-cast v6, Landroid/icu/text/NumberFormat;

    invoke-virtual {v6, v5}, Landroid/icu/text/NumberFormat;->setCurrency(Landroid/icu/util/Currency;)V

    sget-object v6, Lwo0;->b:Lwo0;

    if-ne v4, v6, :cond_24

    goto :goto_17

    :cond_24
    iget-object v1, v9, LyQ;->d:Ljava/lang/Object;

    check-cast v1, LNQ0;

    invoke-virtual {v1}, LNQ0;->b()V

    iget-object v1, v1, LNQ0;->a:Landroid/icu/util/ULocale;

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    const/4 v6, 0x3

    if-eq v4, v6, :cond_25

    const/4 v4, 0x0

    :goto_15
    const/4 v6, 0x0

    goto :goto_16

    :cond_25
    const/4 v4, 0x1

    goto :goto_15

    :goto_16
    invoke-virtual {v5, v1, v4, v6}, Landroid/icu/util/Currency;->getName(Landroid/icu/util/ULocale;I[Z)Ljava/lang/String;

    move-result-object v1

    :goto_17
    iget-object v4, v9, LyQ;->c:Ljava/lang/Object;

    check-cast v4, Landroid/icu/text/NumberFormat;

    instance-of v5, v4, Landroid/icu/text/DecimalFormat;

    if-eqz v5, :cond_26

    check-cast v4, Landroid/icu/text/DecimalFormat;

    invoke-virtual {v4}, Landroid/icu/text/DecimalFormat;->getDecimalFormatSymbols()Landroid/icu/text/DecimalFormatSymbols;

    move-result-object v5

    invoke-virtual {v5, v1}, Landroid/icu/text/DecimalFormatSymbols;->setCurrencySymbol(Ljava/lang/String;)V

    invoke-virtual {v4, v5}, Landroid/icu/text/DecimalFormat;->setDecimalFormatSymbols(Landroid/icu/text/DecimalFormatSymbols;)V

    :cond_26
    iget-boolean v1, v0, Lcom/facebook/hermes/intl/NumberFormat;->g:Z

    iget-object v4, v9, LyQ;->c:Ljava/lang/Object;

    check-cast v4, Landroid/icu/text/NumberFormat;

    invoke-virtual {v4, v1}, Landroid/icu/text/NumberFormat;->setGroupingUsed(Z)V

    iget v1, v0, Lcom/facebook/hermes/intl/NumberFormat;->h:I

    const/4 v4, -0x1

    if-eq v1, v4, :cond_27

    iget-object v4, v9, LyQ;->c:Ljava/lang/Object;

    check-cast v4, Landroid/icu/text/NumberFormat;

    invoke-virtual {v4, v1}, Landroid/icu/text/NumberFormat;->setMinimumIntegerDigits(I)V

    :cond_27
    iget v1, v0, Lcom/facebook/hermes/intl/NumberFormat;->m:I

    iget v4, v0, Lcom/facebook/hermes/intl/NumberFormat;->k:I

    iget v5, v0, Lcom/facebook/hermes/intl/NumberFormat;->l:I

    iget-object v6, v9, LyQ;->c:Ljava/lang/Object;

    check-cast v6, Landroid/icu/text/NumberFormat;

    instance-of v7, v6, Landroid/icu/text/DecimalFormat;

    if-eqz v7, :cond_2b

    const/4 v10, 0x1

    if-ne v1, v10, :cond_2b

    check-cast v6, Landroid/icu/text/DecimalFormat;

    if-ltz v4, :cond_28

    invoke-virtual {v6, v4}, Landroid/icu/text/DecimalFormat;->setMinimumSignificantDigits(I)V

    :cond_28
    if-ltz v5, :cond_29

    invoke-virtual {v6}, Landroid/icu/text/DecimalFormat;->getMinimumSignificantDigits()I

    move-result v1

    if-lt v5, v1, :cond_2a

    invoke-virtual {v6, v5}, Landroid/icu/text/DecimalFormat;->setMaximumSignificantDigits(I)V

    :cond_29
    const/4 v10, 0x1

    goto :goto_18

    :cond_2a
    new-instance v1, Lcom/facebook/hermes/intl/JSRangeErrorException;

    const-string v2, "maximumSignificantDigits should be at least equal to minimumSignificantDigits"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    :goto_18
    invoke-virtual {v6, v10}, Landroid/icu/text/DecimalFormat;->setSignificantDigitsUsed(Z)V

    :cond_2b
    iget v1, v0, Lcom/facebook/hermes/intl/NumberFormat;->m:I

    iget v4, v0, Lcom/facebook/hermes/intl/NumberFormat;->i:I

    iget v5, v0, Lcom/facebook/hermes/intl/NumberFormat;->j:I

    const/4 v13, 0x2

    if-ne v1, v13, :cond_2e

    if-ltz v4, :cond_2c

    iget-object v1, v9, LyQ;->c:Ljava/lang/Object;

    check-cast v1, Landroid/icu/text/NumberFormat;

    invoke-virtual {v1, v4}, Landroid/icu/text/NumberFormat;->setMinimumFractionDigits(I)V

    :cond_2c
    if-ltz v5, :cond_2d

    iget-object v1, v9, LyQ;->c:Ljava/lang/Object;

    check-cast v1, Landroid/icu/text/NumberFormat;

    invoke-virtual {v1, v5}, Landroid/icu/text/NumberFormat;->setMaximumFractionDigits(I)V

    :cond_2d
    iget-object v1, v9, LyQ;->c:Ljava/lang/Object;

    check-cast v1, Landroid/icu/text/NumberFormat;

    instance-of v4, v1, Landroid/icu/text/DecimalFormat;

    if-eqz v4, :cond_2e

    check-cast v1, Landroid/icu/text/DecimalFormat;

    const/4 v5, 0x0

    invoke-virtual {v1, v5}, Landroid/icu/text/DecimalFormat;->setSignificantDigitsUsed(Z)V

    :cond_2e
    iget-object v1, v0, Lcom/facebook/hermes/intl/NumberFormat;->n:Lzo0;

    iget-object v4, v9, LyQ;->c:Ljava/lang/Object;

    check-cast v4, Landroid/icu/text/NumberFormat;

    instance-of v5, v4, Landroid/icu/text/DecimalFormat;

    if-eqz v5, :cond_35

    check-cast v4, Landroid/icu/text/DecimalFormat;

    invoke-virtual {v4}, Landroid/icu/text/DecimalFormat;->getDecimalFormatSymbols()Landroid/icu/text/DecimalFormatSymbols;

    move-result-object v5

    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v7, 0x1f

    if-lt v6, v7, :cond_31

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v10, 0x1

    const/4 v13, 0x2

    if-eq v1, v10, :cond_30

    if-eq v1, v13, :cond_2f

    const/4 v6, 0x3

    if-eq v1, v6, :cond_30

    goto :goto_1a

    :cond_2f
    invoke-static {v4}, LjY0;->n(Landroid/icu/text/DecimalFormat;)V

    goto :goto_1a

    :cond_30
    invoke-static {v4}, LjY0;->y(Landroid/icu/text/DecimalFormat;)V

    goto :goto_1a

    :cond_31
    const/4 v6, 0x3

    const/4 v10, 0x1

    const/4 v13, 0x2

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eq v1, v10, :cond_33

    if-eq v1, v13, :cond_32

    if-eq v1, v6, :cond_33

    goto :goto_1a

    :cond_32
    invoke-virtual {v4, v3}, Landroid/icu/text/DecimalFormat;->setPositivePrefix(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Landroid/icu/text/DecimalFormat;->setPositiveSuffix(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Landroid/icu/text/DecimalFormat;->setNegativePrefix(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Landroid/icu/text/DecimalFormat;->setNegativeSuffix(Ljava/lang/String;)V

    goto :goto_1a

    :cond_33
    invoke-virtual {v4}, Landroid/icu/text/DecimalFormat;->getNegativePrefix()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_34

    new-instance v1, Ljava/lang/String;

    invoke-virtual {v5}, Landroid/icu/text/DecimalFormatSymbols;->getPlusSign()C

    move-result v3

    const/4 v10, 0x1

    new-array v6, v10, [C

    const/16 v17, 0x0

    aput-char v3, v6, v17

    invoke-direct {v1, v6}, Ljava/lang/String;-><init>([C)V

    invoke-virtual {v4, v1}, Landroid/icu/text/DecimalFormat;->setPositivePrefix(Ljava/lang/String;)V

    goto :goto_19

    :cond_34
    const/4 v10, 0x1

    const/16 v17, 0x0

    :goto_19
    invoke-virtual {v4}, Landroid/icu/text/DecimalFormat;->getNegativeSuffix()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_35

    new-instance v1, Ljava/lang/String;

    invoke-virtual {v5}, Landroid/icu/text/DecimalFormatSymbols;->getPlusSign()C

    move-result v3

    new-array v5, v10, [C

    aput-char v3, v5, v17

    invoke-direct {v1, v5}, Ljava/lang/String;-><init>([C)V

    invoke-virtual {v4, v1}, Landroid/icu/text/DecimalFormat;->setPositiveSuffix(Ljava/lang/String;)V

    :cond_35
    :goto_1a
    iget-object v1, v0, Lcom/facebook/hermes/intl/NumberFormat;->e:Ljava/lang/String;

    iget-object v3, v0, Lcom/facebook/hermes/intl/NumberFormat;->f:LBo0;

    iget-object v4, v9, LyQ;->e:Ljava/lang/Object;

    check-cast v4, LAo0;

    if-ne v4, v2, :cond_3b

    invoke-static {}, Landroid/icu/util/MeasureUnit;->getAvailable()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_36
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3a

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/icu/util/MeasureUnit;

    invoke-virtual {v4}, Landroid/icu/util/MeasureUnit;->getSubtype()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_37

    invoke-virtual {v4}, Landroid/icu/util/MeasureUnit;->getSubtype()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4}, Landroid/icu/util/MeasureUnit;->getType()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "-"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_36

    :cond_37
    iput-object v4, v9, LyQ;->f:Ljava/lang/Object;

    iget-object v1, v9, LyQ;->d:Ljava/lang/Object;

    check-cast v1, LNQ0;

    invoke-virtual {v1}, LNQ0;->b()V

    iget-object v1, v1, LNQ0;->a:Landroid/icu/util/ULocale;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    const/4 v10, 0x1

    if-eq v2, v10, :cond_39

    const/4 v13, 0x2

    if-eq v2, v13, :cond_38

    sget-object v2, Landroid/icu/text/MeasureFormat$FormatWidth;->SHORT:Landroid/icu/text/MeasureFormat$FormatWidth;

    goto :goto_1b

    :cond_38
    sget-object v2, Landroid/icu/text/MeasureFormat$FormatWidth;->WIDE:Landroid/icu/text/MeasureFormat$FormatWidth;

    goto :goto_1b

    :cond_39
    sget-object v2, Landroid/icu/text/MeasureFormat$FormatWidth;->NARROW:Landroid/icu/text/MeasureFormat$FormatWidth;

    :goto_1b
    iget-object v3, v9, LyQ;->c:Ljava/lang/Object;

    check-cast v3, Landroid/icu/text/NumberFormat;

    invoke-static {v1, v2, v3}, Landroid/icu/text/MeasureFormat;->getInstance(Landroid/icu/util/ULocale;Landroid/icu/text/MeasureFormat$FormatWidth;Landroid/icu/text/NumberFormat;)Landroid/icu/text/MeasureFormat;

    move-result-object v1

    iput-object v1, v9, LyQ;->b:Ljava/lang/Object;

    return-void

    :cond_3a
    new-instance v2, Lcom/facebook/hermes/intl/JSRangeErrorException;

    const-string v3, "Unknown unit: "

    invoke-static {v3, v1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_3b
    return-void

    :cond_3c
    new-instance v1, Lcom/facebook/hermes/intl/JSRangeErrorException;

    const-string v2, "Malformed unit identifier !"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_3d
    new-instance v1, Lcom/facebook/hermes/intl/JSRangeErrorException;

    const-string v2, "Malformed currency code !"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1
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

    const/16 v3, 0x61

    if-lt v2, v3, :cond_0

    const/16 v3, 0x7a

    if-gt v2, v3, :cond_0

    add-int/lit8 v2, v2, -0x20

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
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/facebook/hermes/intl/JSRangeErrorException;
        }
    .end annotation

    .annotation build LkV;
    .end annotation

    iget-object v0, p0, Lcom/facebook/hermes/intl/NumberFormat;->o:LyQ;

    :try_start_0
    iget-object v1, v0, LyQ;->b:Ljava/lang/Object;

    check-cast v1, Landroid/icu/text/UFormat;

    instance-of v2, v1, Landroid/icu/text/MeasureFormat;

    if-eqz v2, :cond_0

    iget-object v2, v0, LyQ;->f:Ljava/lang/Object;

    check-cast v2, Landroid/icu/util/MeasureUnit;

    if-eqz v2, :cond_0

    new-instance v2, Landroid/icu/util/Measure;

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    iget-object v0, v0, LyQ;->f:Ljava/lang/Object;

    check-cast v0, Landroid/icu/util/MeasureUnit;

    invoke-direct {v2, v3, v0}, Landroid/icu/util/Measure;-><init>(Ljava/lang/Number;Landroid/icu/util/MeasureUnit;)V

    invoke-virtual {v1, v2}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    :try_start_1
    invoke-static {}, Landroid/icu/util/ULocale;->getDefault()Landroid/icu/util/ULocale;

    move-result-object v0

    invoke-static {v0}, Landroid/icu/text/NumberFormat;->getInstance(Landroid/icu/util/ULocale;)Landroid/icu/text/NumberFormat;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Landroid/icu/text/NumberFormat;->format(D)Ljava/lang/String;

    move-result-object p1
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    :catch_1
    const-string v0, "en"

    invoke-static {v0}, Landroid/icu/util/ULocale;->forLanguageTag(Ljava/lang/String;)Landroid/icu/util/ULocale;

    move-result-object v0

    invoke-static {v0}, Landroid/icu/text/NumberFormat;->getInstance(Landroid/icu/util/ULocale;)Landroid/icu/text/NumberFormat;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Landroid/icu/text/NumberFormat;->format(D)Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1
.end method

.method public formatToParts(D)Ljava/util/List;
    .locals 7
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

    iget-object v1, p0, Lcom/facebook/hermes/intl/NumberFormat;->o:LyQ;

    const-string v2, "en"

    :try_start_0
    iget-object v3, v1, LyQ;->b:Ljava/lang/Object;

    check-cast v3, Landroid/icu/text/UFormat;

    instance-of v4, v3, Landroid/icu/text/MeasureFormat;

    if-eqz v4, :cond_0

    iget-object v4, v1, LyQ;->f:Ljava/lang/Object;

    check-cast v4, Landroid/icu/util/MeasureUnit;

    if-eqz v4, :cond_0

    new-instance v4, Landroid/icu/util/Measure;

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    iget-object v1, v1, LyQ;->f:Ljava/lang/Object;

    check-cast v1, Landroid/icu/util/MeasureUnit;

    invoke-direct {v4, v5, v1}, Landroid/icu/util/Measure;-><init>(Ljava/lang/Number;Landroid/icu/util/MeasureUnit;)V

    invoke-virtual {v3, v4}, Ljava/text/Format;->formatToCharacterIterator(Ljava/lang/Object;)Ljava/text/AttributedCharacterIterator;

    move-result-object v1

    goto :goto_0

    :cond_0
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/text/Format;->formatToCharacterIterator(Ljava/lang/Object;)Ljava/text/AttributedCharacterIterator;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    invoke-static {v2}, Landroid/icu/util/ULocale;->forLanguageTag(Ljava/lang/String;)Landroid/icu/util/ULocale;

    move-result-object v1

    invoke-static {v1}, Landroid/icu/text/NumberFormat;->getInstance(Landroid/icu/util/ULocale;)Landroid/icu/text/NumberFormat;

    move-result-object v1

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/text/Format;->formatToCharacterIterator(Ljava/lang/Object;)Ljava/text/AttributedCharacterIterator;

    move-result-object v1

    goto :goto_0

    :catch_1
    :try_start_1
    invoke-static {}, Landroid/icu/util/ULocale;->getDefault()Landroid/icu/util/ULocale;

    move-result-object v1

    invoke-static {v1}, Landroid/icu/text/NumberFormat;->getInstance(Landroid/icu/util/ULocale;)Landroid/icu/text/NumberFormat;

    move-result-object v1

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/text/Format;->formatToCharacterIterator(Ljava/lang/Object;)Ljava/text/AttributedCharacterIterator;

    move-result-object v1
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_2

    goto :goto_0

    :catch_2
    invoke-static {v2}, Landroid/icu/util/ULocale;->forLanguageTag(Ljava/lang/String;)Landroid/icu/util/ULocale;

    move-result-object v1

    invoke-static {v1}, Landroid/icu/text/NumberFormat;->getInstance(Landroid/icu/util/ULocale;)Landroid/icu/text/NumberFormat;

    move-result-object v1

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/text/Format;->formatToCharacterIterator(Ljava/lang/Object;)Ljava/text/AttributedCharacterIterator;

    move-result-object v1

    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v1}, Ljava/text/CharacterIterator;->first()C

    move-result v3

    :goto_1
    const v4, 0xffff

    if-eq v3, v4, :cond_11

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-interface {v1}, Ljava/text/CharacterIterator;->getIndex()I

    move-result v3

    add-int/lit8 v3, v3, 0x1

    invoke-interface {v1}, Ljava/text/AttributedCharacterIterator;->getRunLimit()I

    move-result v4

    if-ne v3, v4, :cond_10

    invoke-interface {v1}, Ljava/text/AttributedCharacterIterator;->getAttributes()Ljava/util/Map;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const-string v5, "literal"

    if-eqz v4, :cond_f

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/text/AttributedCharacterIterator$Attribute;

    sget-object v4, Landroid/icu/text/NumberFormat$Field;->SIGN:Landroid/icu/text/NumberFormat$Field;

    if-ne v3, v4, :cond_2

    const-wide/16 v3, 0x0

    invoke-static {p1, p2, v3, v4}, Ljava/lang/Double;->compare(DD)I

    move-result v3

    if-ltz v3, :cond_1

    const-string v5, "plusSign"

    goto/16 :goto_2

    :cond_1
    const-string v5, "minusSign"

    goto/16 :goto_2

    :cond_2
    sget-object v4, Landroid/icu/text/NumberFormat$Field;->INTEGER:Landroid/icu/text/NumberFormat$Field;

    if-ne v3, v4, :cond_5

    invoke-static {p1, p2}, Ljava/lang/Double;->isNaN(D)Z

    move-result v3

    if-eqz v3, :cond_3

    const-string v5, "nan"

    goto :goto_2

    :cond_3
    invoke-static {p1, p2}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v3

    if-eqz v3, :cond_4

    const-string v5, "infinity"

    goto :goto_2

    :cond_4
    const-string v5, "integer"

    goto :goto_2

    :cond_5
    sget-object v4, Landroid/icu/text/NumberFormat$Field;->FRACTION:Landroid/icu/text/NumberFormat$Field;

    if-ne v3, v4, :cond_6

    const-string v5, "fraction"

    goto :goto_2

    :cond_6
    sget-object v4, Landroid/icu/text/NumberFormat$Field;->EXPONENT:Landroid/icu/text/NumberFormat$Field;

    if-ne v3, v4, :cond_7

    const-string v5, "exponentInteger"

    goto :goto_2

    :cond_7
    sget-object v4, Landroid/icu/text/NumberFormat$Field;->EXPONENT_SIGN:Landroid/icu/text/NumberFormat$Field;

    if-ne v3, v4, :cond_8

    const-string v5, "exponentMinusSign"

    goto :goto_2

    :cond_8
    sget-object v4, Landroid/icu/text/NumberFormat$Field;->EXPONENT_SYMBOL:Landroid/icu/text/NumberFormat$Field;

    if-ne v3, v4, :cond_9

    const-string v5, "exponentSeparator"

    goto :goto_2

    :cond_9
    sget-object v4, Landroid/icu/text/NumberFormat$Field;->DECIMAL_SEPARATOR:Landroid/icu/text/NumberFormat$Field;

    if-ne v3, v4, :cond_a

    const-string v5, "decimal"

    goto :goto_2

    :cond_a
    sget-object v4, Landroid/icu/text/NumberFormat$Field;->GROUPING_SEPARATOR:Landroid/icu/text/NumberFormat$Field;

    if-ne v3, v4, :cond_b

    const-string v5, "group"

    goto :goto_2

    :cond_b
    sget-object v4, Landroid/icu/text/NumberFormat$Field;->PERCENT:Landroid/icu/text/NumberFormat$Field;

    if-ne v3, v4, :cond_c

    const-string v5, "percentSign"

    goto :goto_2

    :cond_c
    sget-object v4, Landroid/icu/text/NumberFormat$Field;->PERMILLE:Landroid/icu/text/NumberFormat$Field;

    if-ne v3, v4, :cond_d

    const-string v5, "permilleSign"

    goto :goto_2

    :cond_d
    sget-object v4, Landroid/icu/text/NumberFormat$Field;->CURRENCY:Landroid/icu/text/NumberFormat$Field;

    if-ne v3, v4, :cond_e

    const-string v5, "currency"

    goto :goto_2

    :cond_e
    invoke-virtual {v3}, Ljava/text/AttributedCharacterIterator$Attribute;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "android.icu.text.NumberFormat$Field(compact)"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_f

    const-string v5, "compact"

    :cond_f
    :goto_2
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->setLength(I)V

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    const-string v6, "type"

    invoke-virtual {v4, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, "value"

    invoke-virtual {v4, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_10
    invoke-interface {v1}, Ljava/text/CharacterIterator;->next()C

    move-result v3

    goto/16 :goto_1

    :cond_11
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

    iget-object v1, p0, Lcom/facebook/hermes/intl/NumberFormat;->u:LNQ0;

    invoke-virtual {v1}, LNQ0;->f()Ljava/lang/String;

    move-result-object v1

    const-string v2, "locale"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "numberingSystem"

    iget-object v2, p0, Lcom/facebook/hermes/intl/NumberFormat;->q:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lcom/facebook/hermes/intl/NumberFormat;->a:LAo0;

    invoke-virtual {v1}, LAo0;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "style"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, LAo0;->c:LAo0;

    iget-object v2, p0, Lcom/facebook/hermes/intl/NumberFormat;->a:LAo0;

    if-ne v2, v1, :cond_0

    const-string v1, "currency"

    iget-object v2, p0, Lcom/facebook/hermes/intl/NumberFormat;->b:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lcom/facebook/hermes/intl/NumberFormat;->c:Lwo0;

    invoke-virtual {v1}, Lwo0;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "currencyDisplay"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lcom/facebook/hermes/intl/NumberFormat;->d:Lxo0;

    invoke-virtual {v1}, Lxo0;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "currencySign"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    sget-object v1, LAo0;->d:LAo0;

    if-ne v2, v1, :cond_1

    const-string v1, "unit"

    iget-object v2, p0, Lcom/facebook/hermes/intl/NumberFormat;->e:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lcom/facebook/hermes/intl/NumberFormat;->f:LBo0;

    invoke-virtual {v1}, LBo0;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "unitDisplay"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    :goto_0
    const/4 v1, -0x1

    iget v2, p0, Lcom/facebook/hermes/intl/NumberFormat;->h:I

    if-eq v2, v1, :cond_2

    const-string v3, "minimumIntegerDigits"

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    const/4 v2, 0x1

    iget v3, p0, Lcom/facebook/hermes/intl/NumberFormat;->m:I

    if-ne v3, v2, :cond_4

    iget v2, p0, Lcom/facebook/hermes/intl/NumberFormat;->l:I

    if-eq v2, v1, :cond_3

    const-string v3, "maximumSignificantDigits"

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    iget v2, p0, Lcom/facebook/hermes/intl/NumberFormat;->k:I

    if-eq v2, v1, :cond_6

    const-string v1, "minimumSignificantDigits"

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_4
    const/4 v2, 0x2

    if-ne v3, v2, :cond_6

    iget v2, p0, Lcom/facebook/hermes/intl/NumberFormat;->i:I

    if-eq v2, v1, :cond_5

    const-string v3, "minimumFractionDigits"

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    iget v2, p0, Lcom/facebook/hermes/intl/NumberFormat;->j:I

    if-eq v2, v1, :cond_6

    const-string v1, "maximumFractionDigits"

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6
    :goto_1
    iget-boolean v1, p0, Lcom/facebook/hermes/intl/NumberFormat;->g:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "useGrouping"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lcom/facebook/hermes/intl/NumberFormat;->r:Lyo0;

    invoke-virtual {v1}, Lyo0;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "notation"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lcom/facebook/hermes/intl/NumberFormat;->r:Lyo0;

    sget-object v2, Lyo0;->c:Lyo0;

    if-ne v1, v2, :cond_7

    iget-object v1, p0, Lcom/facebook/hermes/intl/NumberFormat;->s:Lvo0;

    invoke-virtual {v1}, Lvo0;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "compactDisplay"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    iget-object v1, p0, Lcom/facebook/hermes/intl/NumberFormat;->n:Lzo0;

    invoke-virtual {v1}, Lzo0;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "signDisplay"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method
