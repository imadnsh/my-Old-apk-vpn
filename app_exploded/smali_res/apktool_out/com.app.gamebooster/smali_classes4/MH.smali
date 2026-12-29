.class public final LMH;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LMH;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LMH;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    move-object/from16 v1, p0

    iget v0, v1, LMH;->a:I

    const-string v2, ""

    const-string v4, "<destruct>"

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x1

    const/4 v7, 0x0

    const-string v8, "it"

    packed-switch v0, :pswitch_data_0

    move-object/from16 v0, p1

    check-cast v0, LRc0;

    if-eqz v0, :cond_0

    sget-object v2, LFZ1;->y:LRc0;

    invoke-virtual {v0, v2}, LRc0;->equals(Ljava/lang/Object;)Z

    move-result v0

    xor-int/2addr v0, v6

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "Argument for @NotNull parameter \'name\' of kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1.invoke must not be null"

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    move-object/from16 v0, p1

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sput-boolean v7, LpY1;->a:Z

    return-object v5

    :pswitch_1
    move-object/from16 v0, p1

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sput-boolean v7, LpY1;->a:Z

    return-object v5

    :pswitch_2
    move-object/from16 v0, p1

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sput-boolean v6, LpY1;->b:Z

    return-object v5

    :pswitch_3
    move-object/from16 v0, p1

    check-cast v0, LYT1;

    const-string v2, "$this$function"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "Spliterator"

    const-string v3, "java/util/"

    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    sget-object v3, LOq1;->b:LRA0;

    filled-new-array {v3, v3}, [LRA0;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, LYT1;->c(Ljava/lang/String;[LRA0;)V

    return-object v5

    :pswitch_4
    move-object/from16 v0, p1

    check-cast v0, Lmt;

    return-object v0

    :pswitch_5
    move-object/from16 v0, p1

    check-cast v0, Lmt;

    return-object v0

    :pswitch_6
    move-object/from16 v0, p1

    check-cast v0, LtR0;

    iget-object v0, v0, LtR0;->b:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_7
    move-object/from16 v0, p1

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    sget-object v0, LLQ0;->b:LLQ0;

    invoke-static {}, Landroid/os/LocaleList;->getDefault()Landroid/os/LocaleList;

    move-result-object v0

    new-instance v4, LLQ0;

    new-instance v5, LMQ0;

    invoke-direct {v5, v0}, LMQ0;-><init>(Landroid/os/LocaleList;)V

    invoke-direct {v4, v5}, LLQ0;-><init>(LMQ0;)V

    invoke-virtual {v0}, Landroid/os/LocaleList;->size()I

    move-result v5

    :goto_0
    if-ge v7, v5, :cond_6

    :try_start_0
    iget-object v0, v4, LLQ0;->a:LMQ0;

    iget-object v0, v0, LMQ0;->a:Landroid/os/LocaleList;

    invoke-virtual {v0, v7}, Landroid/os/LocaleList;->get(I)Ljava/util/Locale;

    move-result-object v0

    if-nez v0, :cond_1

    goto/16 :goto_4

    :cond_1
    invoke-static {v0}, Ljava/text/DecimalFormatSymbols;->getInstance(Ljava/util/Locale;)Ljava/text/DecimalFormatSymbols;

    move-result-object v8

    const-string v9, "languageTag"

    invoke-virtual {v0}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    move-result-object v10

    new-instance v11, Lkotlin/Pair;

    invoke-direct {v11, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v9, "regionCode"

    invoke-static {v0}, LRQ0;->b(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v10

    new-instance v12, Lkotlin/Pair;

    invoke-direct {v12, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v9, "languageRegionCode"

    invoke-static {v0}, LRQ0;->a(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v10

    new-instance v13, Lkotlin/Pair;

    invoke-direct {v13, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v9, "textDirection"

    invoke-static {v0}, Landroid/text/TextUtils;->getLayoutDirectionFromLocale(Ljava/util/Locale;)I

    move-result v10

    if-ne v10, v6, :cond_2

    const-string v10, "rtl"

    goto :goto_1

    :catch_0
    move-exception v0

    goto/16 :goto_3

    :cond_2
    const-string v10, "ltr"

    :goto_1
    new-instance v14, Lkotlin/Pair;

    invoke-direct {v14, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v9, "languageCode"

    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v10

    new-instance v15, Lkotlin/Pair;

    invoke-direct {v15, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v9, "languageScriptCode"

    invoke-virtual {v0}, Ljava/util/Locale;->getScript()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v16

    if-nez v16, :cond_3

    const/4 v10, 0x0

    :cond_3
    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v9, "decimalSeparator"

    invoke-virtual {v8}, Ljava/text/DecimalFormatSymbols;->getDecimalSeparator()C

    move-result v10

    invoke-static {v10}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v10

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v9, "digitGroupingSeparator"

    invoke-virtual {v8}, Ljava/text/DecimalFormatSymbols;->getGroupingSeparator()C

    move-result v8

    invoke-static {v8}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v8

    new-instance v10, Lkotlin/Pair;

    invoke-direct {v10, v9, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v8, "measurementSystem"

    invoke-static {v0}, LPQ0;->e(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v9

    move-object/from16 p1, v0

    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, v8, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v8, "temperatureUnit"

    invoke-static/range {p1 .. p1}, LRQ0;->b(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v9

    if-nez v9, :cond_4

    move-object/from16 v19, v0

    const/4 v0, 0x0

    goto :goto_2

    :cond_4
    move-object/from16 v19, v0

    sget-object v0, LRQ0;->b:Ljava/util/List;

    invoke-interface {v0, v9}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    const-string v0, "fahrenheit"

    goto :goto_2

    :cond_5
    const-string v0, "celsius"

    :goto_2
    new-instance v9, Lkotlin/Pair;

    invoke-direct {v9, v8, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v16, v3

    move-object/from16 v17, v6

    move-object/from16 v20, v9

    move-object/from16 v18, v10

    filled-new-array/range {v11 .. v20}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    invoke-static/range {p1 .. p1}, LPQ0;->d(Ljava/util/Locale;)Ljava/util/Map;

    move-result-object v3

    invoke-static {v0, v3}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_4

    :goto_3
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v6, "Failed to get locale for index "

    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v6, "expo-localization"

    invoke-static {v6, v3, v0}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_4
    add-int/lit8 v7, v7, 0x1

    const/4 v6, 0x1

    goto/16 :goto_0

    :cond_6
    return-object v2

    :pswitch_8
    move-object/from16 v0, p1

    check-cast v0, Lmt;

    invoke-interface {v0}, Lmt;->b()I

    move-result v2

    const/4 v3, 0x1

    if-ne v2, v3, :cond_7

    invoke-interface {v0}, LlM;->f()LlM;

    move-result-object v0

    const-string v2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    invoke-static {v0, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ldx;

    sget-object v2, LJA0;->a:Ljava/lang/String;

    invoke-static {v0}, LGR;->g(LlM;)LSc0;

    move-result-object v0

    sget-object v2, LJA0;->j:Ljava/util/HashMap;

    invoke-virtual {v2, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    const/4 v6, 0x1

    goto :goto_5

    :cond_7
    move v6, v7

    :goto_5
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_9
    move-object/from16 v0, p1

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LB40;->d:Landroid/net/Uri;

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v3

    goto :goto_6

    :cond_8
    const/4 v3, 0x0

    :goto_6
    return-object v3

    :pswitch_a
    move-object/from16 v0, p1

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    aget-object v0, v0, v7

    check-cast v0, Lexpo/modules/fetch/NativeRequest;

    invoke-virtual {v0}, Lexpo/modules/fetch/NativeRequest;->c()V

    return-object v5

    :pswitch_b
    move-object/from16 v0, p1

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    aget-object v0, v0, v7

    check-cast v0, Lexpo/modules/fetch/NativeResponse;

    iget-object v0, v0, Lexpo/modules/fetch/NativeResponse;->g:LD61;

    if-eqz v0, :cond_9

    iget-boolean v7, v0, LD61;->e:Z

    :cond_9
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_c
    move-object/from16 v0, p1

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    aget-object v0, v0, v7

    check-cast v0, Lexpo/modules/fetch/NativeResponse;

    iget-object v0, v0, Lexpo/modules/fetch/NativeResponse;->g:LD61;

    if-eqz v0, :cond_b

    iget-object v0, v0, LD61;->d:Ljava/lang/String;

    if-nez v0, :cond_a

    goto :goto_7

    :cond_a
    move-object v2, v0

    :cond_b
    :goto_7
    return-object v2

    :pswitch_d
    move-object/from16 v0, p1

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    aget-object v0, v0, v7

    check-cast v0, Lexpo/modules/fetch/NativeResponse;

    iget-object v0, v0, Lexpo/modules/fetch/NativeResponse;->g:LD61;

    if-eqz v0, :cond_d

    iget-object v0, v0, LD61;->c:Ljava/lang/String;

    if-nez v0, :cond_c

    goto :goto_8

    :cond_c
    move-object v2, v0

    :cond_d
    :goto_8
    return-object v2

    :pswitch_e
    move-object/from16 v0, p1

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    aget-object v0, v0, v7

    check-cast v0, Lexpo/modules/fetch/NativeResponse;

    iget-object v0, v0, Lexpo/modules/fetch/NativeResponse;->g:LD61;

    if-eqz v0, :cond_e

    iget v0, v0, LD61;->b:I

    goto :goto_9

    :cond_e
    const/4 v0, -0x1

    :goto_9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_f
    move-object/from16 v0, p1

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    aget-object v0, v0, v7

    check-cast v0, Lexpo/modules/fetch/NativeResponse;

    iget-object v0, v0, Lexpo/modules/fetch/NativeResponse;->g:LD61;

    if-eqz v0, :cond_f

    iget-object v0, v0, LD61;->a:Ljava/util/ArrayList;

    goto :goto_a

    :cond_f
    sget-object v0, Ls00;->a:Ls00;

    :goto_a
    return-object v0

    :pswitch_10
    move-object/from16 v0, p1

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    aget-object v0, v0, v7

    check-cast v0, Lexpo/modules/fetch/NativeResponse;

    iget-object v0, v0, Lexpo/modules/fetch/NativeResponse;->d:LOp;

    iget-boolean v0, v0, LOp;->b:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_11
    move-object/from16 v0, p1

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    aget-object v2, v0, v7

    const/16 v21, 0x1

    aget-object v0, v0, v21

    check-cast v0, Ljava/lang/String;

    check-cast v2, Lexpo/modules/fetch/NativeResponse;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LfI1;->f:LfI1;

    filled-new-array {v0}, [LfI1;

    move-result-object v0

    invoke-virtual {v2, v0}, Lexpo/modules/fetch/NativeResponse;->e([LfI1;)Z

    move-result v0

    if-eqz v0, :cond_10

    goto :goto_b

    :cond_10
    sget-object v0, LfI1;->g:LfI1;

    invoke-virtual {v2, v0}, Lexpo/modules/fetch/NativeResponse;->f(LfI1;)V

    :goto_b
    return-object v5

    :pswitch_12
    move-object/from16 v0, p1

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    aget-object v0, v0, v7

    check-cast v0, Lexpo/modules/fetch/NativeResponse;

    invoke-virtual {v0}, Lexpo/modules/fetch/NativeResponse;->g()[B

    move-result-object v0

    return-object v0

    :pswitch_13
    move/from16 v21, v6

    move-object/from16 v0, p1

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, LZ81;->t()Z

    move-result v0

    sget-object v2, Landroid/os/Build;->TAGS:Ljava/lang/String;

    if-nez v0, :cond_11

    if-eqz v2, :cond_11

    const-string v3, "test-keys"

    invoke-static {v2, v3, v7}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_11

    :goto_c
    move/from16 v6, v21

    goto :goto_d

    :cond_11
    new-instance v2, Ljava/io/File;

    const-string v3, "/system/app/Superuser.apk"

    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    move-result v2

    if-eqz v2, :cond_12

    goto :goto_c

    :cond_12
    if-nez v0, :cond_13

    new-instance v0, Ljava/io/File;

    const-string v2, "/system/xbin/su"

    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_13

    goto :goto_c

    :cond_13
    move v6, v7

    :goto_d
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_14
    move-object/from16 v0, p1

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Runtime;->maxMemory()J

    move-result-wide v2

    const-wide v4, 0x7fffffffffffffffL

    cmp-long v0, v2, v4

    if-eqz v0, :cond_14

    long-to-double v2, v2

    goto :goto_e

    :cond_14
    const-wide/high16 v2, -0x4010000000000000L    # -1.0

    :goto_e
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    return-object v0

    :pswitch_15
    move-object/from16 v0, p1

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    long-to-double v2, v2

    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    return-object v0

    :pswitch_16
    move-object/from16 v0, p1

    check-cast v0, Lkx;

    invoke-static {v0, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LIX1;->j9:Ltd1;

    return-object v0

    :pswitch_17
    move-object/from16 v0, p1

    check-cast v0, Lmt;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0}, LIR;->l(Lmt;)LU80;

    move-result-object v0

    return-object v0

    :pswitch_18
    move-object/from16 v0, p1

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
