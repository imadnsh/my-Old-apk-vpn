.class public final LNQ0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Landroid/icu/util/ULocale;

.field public b:Landroid/icu/util/ULocale$Builder;

.field public c:Z


# direct methods
.method public constructor <init>(Landroid/icu/util/ULocale;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, LNQ0;->b:Landroid/icu/util/ULocale$Builder;

    const/4 v0, 0x0

    iput-boolean v0, p0, LNQ0;->c:Z

    iput-object p1, p0, LNQ0;->a:Landroid/icu/util/ULocale;

    return-void
.end method


# virtual methods
.method public final a()LNQ0;
    .locals 2

    invoke-virtual {p0}, LNQ0;->b()V

    new-instance v0, LNQ0;

    iget-object v1, p0, LNQ0;->a:Landroid/icu/util/ULocale;

    invoke-direct {v0, v1}, LNQ0;-><init>(Landroid/icu/util/ULocale;)V

    return-object v0
.end method

.method public final b()V
    .locals 2

    iget-boolean v0, p0, LNQ0;->c:Z

    if-eqz v0, :cond_0

    :try_start_0
    iget-object v0, p0, LNQ0;->b:Landroid/icu/util/ULocale$Builder;

    invoke-virtual {v0}, Landroid/icu/util/ULocale$Builder;->build()Landroid/icu/util/ULocale;

    move-result-object v0

    iput-object v0, p0, LNQ0;->a:Landroid/icu/util/ULocale;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v0, 0x0

    iput-boolean v0, p0, LNQ0;->c:Z

    return-void

    :catch_0
    move-exception v0

    new-instance v1, Lcom/facebook/hermes/intl/JSRangeErrorException;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_0
    return-void
.end method

.method public final c()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, LNQ0;->b()V

    iget-object v0, p0, LNQ0;->a:Landroid/icu/util/ULocale;

    return-object v0
.end method

.method public final d()Ljava/util/HashMap;
    .locals 5

    invoke-virtual {p0}, LNQ0;->b()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iget-object v1, p0, LNQ0;->a:Landroid/icu/util/ULocale;

    invoke-virtual {v1}, Landroid/icu/util/ULocale;->getKeywords()Ljava/util/Iterator;

    move-result-object v1

    if-eqz v1, :cond_1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    sget-object v3, LPi2;->b:LOi2;

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    goto :goto_1

    :cond_0
    move-object v3, v2

    :goto_1
    iget-object v4, p0, LNQ0;->a:Landroid/icu/util/ULocale;

    invoke-virtual {v4, v2}, Landroid/icu/util/ULocale;->getKeywordValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method public final e(Ljava/lang/String;Ljava/util/ArrayList;)V
    .locals 2

    invoke-virtual {p0}, LNQ0;->b()V

    iget-object v0, p0, LNQ0;->b:Landroid/icu/util/ULocale$Builder;

    if-nez v0, :cond_0

    new-instance v0, Landroid/icu/util/ULocale$Builder;

    invoke-direct {v0}, Landroid/icu/util/ULocale$Builder;-><init>()V

    iget-object v1, p0, LNQ0;->a:Landroid/icu/util/ULocale;

    invoke-virtual {v0, v1}, Landroid/icu/util/ULocale$Builder;->setLocale(Landroid/icu/util/ULocale;)Landroid/icu/util/ULocale$Builder;

    move-result-object v0

    iput-object v0, p0, LNQ0;->b:Landroid/icu/util/ULocale$Builder;

    :cond_0
    :try_start_0
    iget-object v0, p0, LNQ0;->b:Landroid/icu/util/ULocale$Builder;

    const-string v1, "-"

    invoke-static {v1, p2}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Landroid/icu/util/ULocale$Builder;->setUnicodeLocaleKeyword(Ljava/lang/String;Ljava/lang/String;)Landroid/icu/util/ULocale$Builder;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p1, 0x1

    iput-boolean p1, p0, LNQ0;->c:Z

    return-void

    :catch_0
    move-exception p1

    new-instance p2, Lcom/facebook/hermes/intl/JSRangeErrorException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final f()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, LNQ0;->b()V

    iget-object v0, p0, LNQ0;->a:Landroid/icu/util/ULocale;

    invoke-virtual {v0}, Landroid/icu/util/ULocale;->toLanguageTag()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
