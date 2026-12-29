.class public final LPQ0;
.super Ln11;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "LPQ0;",
        "Ln11;",
        "<init>",
        "()V",
        "Lq11;",
        "a",
        "()Lq11;",
        "expo-localization_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public c:Lte0;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ln11;-><init>()V

    new-instance v0, Lmj0;

    const/16 v1, 0x1b

    invoke-direct {v0, v1}, Lmj0;-><init>(I)V

    iput-object v0, p0, LPQ0;->c:Lte0;

    return-void
.end method

.method public static d(Ljava/util/Locale;)Ljava/util/Map;
    .locals 8

    const-string v0, "languageCurrencySymbol"

    const-string v1, "languageCurrencyCode"

    const-string v2, "currencySymbol"

    const-string v3, "currencyCode"

    :try_start_0
    invoke-static {p0}, Ljava/util/Currency;->getInstance(Ljava/util/Locale;)Ljava/util/Currency;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/Currency;->getCurrencyCode()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p0}, Ljava/util/Currency;->getInstance(Ljava/util/Locale;)Ljava/util/Currency;

    move-result-object v4

    invoke-virtual {v4, p0}, Ljava/util/Currency;->getSymbol(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v2, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p0}, Ljava/util/Currency;->getInstance(Ljava/util/Locale;)Ljava/util/Currency;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/Currency;->getCurrencyCode()Ljava/lang/String;

    move-result-object v4

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p0}, Ljava/util/Currency;->getInstance(Ljava/util/Locale;)Ljava/util/Currency;

    move-result-object v4

    invoke-virtual {v4, p0}, Ljava/util/Currency;->getSymbol(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v0, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v5, v6, v7, v4}, [Lkotlin/Pair;

    move-result-object p0

    invoke-static {p0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    new-instance p0, Lkotlin/Pair;

    const/4 v4, 0x0

    invoke-direct {p0, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v2, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v0, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {p0, v3, v2, v1}, [Lkotlin/Pair;

    move-result-object p0

    invoke-static {p0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method

.method public static e(Ljava/util/Locale;)Ljava/lang/String;
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    const-string v2, "uk"

    if-lt v0, v1, :cond_2

    invoke-static {p0}, Landroid/icu/util/ULocale;->forLocale(Ljava/util/Locale;)Landroid/icu/util/ULocale;

    move-result-object p0

    invoke-static {p0}, Ldy;->i(Landroid/icu/util/ULocale;)Landroid/icu/util/LocaleData$MeasurementSystem;

    move-result-object p0

    invoke-static {}, Ldy;->h()Landroid/icu/util/LocaleData$MeasurementSystem;

    move-result-object v0

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_2

    :cond_0
    invoke-static {}, Ldy;->y()Landroid/icu/util/LocaleData$MeasurementSystem;

    move-result-object v0

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {}, Ldy;->C()Landroid/icu/util/LocaleData$MeasurementSystem;

    move-result-object v0

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_4

    goto :goto_1

    :cond_2
    invoke-static {p0}, LRQ0;->b(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v2, v1}, LE12;->m0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_3

    :goto_0
    return-object v2

    :cond_3
    sget-object v0, LRQ0;->a:Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {p0}, LRQ0;->b(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    invoke-static {v0, p0}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_4

    :goto_1
    const-string p0, "us"

    return-object p0

    :cond_4
    :goto_2
    const-string p0, "metric"

    return-object p0
.end method


# virtual methods
.method public final a()Lq11;
    .locals 12

    const-class v0, Ljava/lang/Object;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-class v2, LPQ0;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ".ModuleDefinition"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "[ExpoModulesCore] "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    new-instance v1, LXw;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LXw;-><init>(Ln11;Z)V

    iget-object v2, v1, LXw;->o:Ljava/lang/Object;

    check-cast v2, Ljava/util/LinkedHashMap;

    const-string v3, "ExpoLocalization"

    iput-object v3, v1, LXw;->k:Ljava/lang/String;

    const-string v3, "getLocales"

    new-instance v4, Lr42;

    const/4 v5, 0x0

    new-array v6, v5, [Lje;

    sget-object v7, LvI1;->a:Ljava/util/LinkedHashMap;

    sget-object v8, LIF1;->a:LJF1;

    invoke-virtual {v8, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    invoke-virtual {v7, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LuI1;

    if-nez v9, :cond_0

    new-instance v9, LuI1;

    invoke-virtual {v8, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct {v9, v10}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v8, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-interface {v7, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    new-instance v10, LMH;

    const/16 v11, 0x11

    invoke-direct {v10, p0, v11}, LMH;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v4, v3, v6, v9, v10}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    iget-object v6, v1, LXw;->d:Ljava/util/LinkedHashMap;

    invoke-interface {v6, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "getCalendars"

    new-instance v4, Lr42;

    new-array v5, v5, [Lje;

    invoke-virtual {v8, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    invoke-virtual {v7, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LuI1;

    if-nez v6, :cond_1

    new-instance v6, LuI1;

    invoke-virtual {v8, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    invoke-direct {v6, v9}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v8, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-interface {v7, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    new-instance v0, LH;

    const/16 v7, 0x15

    invoke-direct {v0, p0, v7}, LH;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v4, v3, v5, v6, v0}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    iget-object v0, v1, LXw;->d:Ljava/util/LinkedHashMap;

    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "onLocaleSettingsChanged"

    const-string v3, "onCalendarSettingsChanged"

    filled-new-array {v0, v3}, [Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, LXw;->b([Ljava/lang/String;)V

    sget-object v0, LA20;->a:LA20;

    new-instance v3, LWm;

    new-instance v4, LOQ0;

    const/4 v5, 0x1

    invoke-direct {v4, p0, v5}, LOQ0;-><init>(LPQ0;I)V

    invoke-direct {v3, v0, v4}, LWm;-><init>(LA20;Lte0;)V

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LA20;->b:LA20;

    new-instance v3, LWm;

    new-instance v4, LOQ0;

    const/4 v5, 0x2

    invoke-direct {v4, p0, v5}, LOQ0;-><init>(LPQ0;I)V

    invoke-direct {v3, v0, v4}, LWm;-><init>(LA20;Lte0;)V

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1}, LXw;->d()Lq11;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v0

    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method
