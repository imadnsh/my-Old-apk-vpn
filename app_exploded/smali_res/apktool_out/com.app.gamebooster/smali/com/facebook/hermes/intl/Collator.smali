.class public Lcom/facebook/hermes/intl/Collator;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build LkV;
.end annotation


# instance fields
.field public final a:Lho0;

.field public final b:Lgo0;

.field public final c:Z

.field public final d:Ljava/lang/String;

.field public final e:Z

.field public final f:Lfo0;

.field public final g:LNQ0;

.field public final h:LNQ0;

.field public final i:LK71;


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/util/Map;)V
    .locals 9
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

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "default"

    iput-object v0, p0, Lcom/facebook/hermes/intl/Collator;->d:Ljava/lang/String;

    new-instance v1, LK71;

    const/16 v2, 0x17

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, LK71;-><init>(IZ)V

    const/4 v2, 0x0

    iput-object v2, v1, LK71;->b:Ljava/lang/Object;

    iput-object v1, p0, Lcom/facebook/hermes/intl/Collator;->i:LK71;

    sget-object v1, LLV1;->g:[Ljava/lang/String;

    check-cast p2, Ljava/util/Map;

    const-string v2, "usage"

    const/4 v3, 0x2

    const-string v4, "sort"

    invoke-static {p2, v2, v3, v1, v4}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const-class v2, Lho0;

    check-cast v1, Ljava/lang/String;

    invoke-static {v2, v1}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object v1

    check-cast v1, Lho0;

    iput-object v1, p0, Lcom/facebook/hermes/intl/Collator;->a:Lho0;

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    sget-object v2, LLV1;->d:[Ljava/lang/String;

    const-string v4, "best fit"

    const-string v5, "localeMatcher"

    invoke-static {p2, v5, v3, v2, v4}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1, v5, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, LsC2;->c:LPz0;

    const-string v4, "numeric"

    const/4 v5, 0x1

    invoke-static {p2, v4, v5, v2, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v6, v4, LPz0;

    if-nez v6, :cond_0

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v4

    :cond_0
    const-string v6, "kn"

    invoke-virtual {v1, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "caseFirst"

    sget-object v7, LLV1;->f:[Ljava/lang/String;

    invoke-static {p2, v4, v3, v7, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    const-string v7, "kf"

    invoke-virtual {v1, v7, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "co"

    filled-new-array {v4, v7, v6}, [Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    invoke-static {p1, v1, v8}, Lfk0;->j0(Ljava/util/List;Ljava/util/HashMap;Ljava/util/List;)Ljava/util/HashMap;

    move-result-object p1

    const-string v1, "locale"

    invoke-virtual {p1, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LNQ0;

    iput-object v1, p0, Lcom/facebook/hermes/intl/Collator;->g:LNQ0;

    invoke-virtual {v1}, LNQ0;->a()LNQ0;

    move-result-object v1

    iput-object v1, p0, Lcom/facebook/hermes/intl/Collator;->h:LNQ0;

    invoke-static {p1, v4}, LsC2;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    instance-of v8, v1, LOz0;

    if-eqz v8, :cond_1

    goto :goto_0

    :cond_1
    move-object v0, v1

    :goto_0
    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lcom/facebook/hermes/intl/Collator;->d:Ljava/lang/String;

    invoke-static {p1, v6}, LsC2;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, LOz0;

    const/4 v6, 0x0

    if-eqz v1, :cond_2

    iput-boolean v6, p0, Lcom/facebook/hermes/intl/Collator;->e:Z

    goto :goto_1

    :cond_2
    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/facebook/hermes/intl/Collator;->e:Z

    :goto_1
    invoke-static {p1, v7}, LsC2;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, LOz0;

    if-eqz v0, :cond_3

    const-string p1, "false"

    :cond_3
    const-class v0, Lfo0;

    check-cast p1, Ljava/lang/String;

    invoke-static {v0, p1}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object p1

    check-cast p1, Lfo0;

    iput-object p1, p0, Lcom/facebook/hermes/intl/Collator;->f:Lfo0;

    iget-object p1, p0, Lcom/facebook/hermes/intl/Collator;->a:Lho0;

    sget-object v0, Lho0;->b:Lho0;

    if-ne p1, v0, :cond_7

    iget-object p1, p0, Lcom/facebook/hermes/intl/Collator;->g:LNQ0;

    invoke-virtual {p1}, LNQ0;->b()V

    sget-object v0, LPi2;->a:LOi2;

    const-string v1, "collation"

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_4

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/lang/String;

    :cond_4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object p1, p1, LNQ0;->a:Landroid/icu/util/ULocale;

    invoke-virtual {p1, v1}, Landroid/icu/util/ULocale;->getKeywordValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_5

    const-string v1, "-|_"

    invoke-virtual {p1, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    :cond_5
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, LPi2;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_6
    const-string v0, "search"

    invoke-static {v0}, LPi2;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lcom/facebook/hermes/intl/Collator;->g:LNQ0;

    invoke-virtual {v0, v4, p1}, LNQ0;->e(Ljava/lang/String;Ljava/util/ArrayList;)V

    :cond_7
    const-string p1, "sensitivity"

    sget-object v0, LLV1;->e:[Ljava/lang/String;

    invoke-static {p2, p1, v3, v0, v2}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, LPz0;

    if-nez v0, :cond_8

    const-class v0, Lgo0;

    check-cast p1, Ljava/lang/String;

    invoke-static {v0, p1}, Lfk0;->n0(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Enum;

    move-result-object p1

    check-cast p1, Lgo0;

    iput-object p1, p0, Lcom/facebook/hermes/intl/Collator;->b:Lgo0;

    goto :goto_3

    :cond_8
    iget-object p1, p0, Lcom/facebook/hermes/intl/Collator;->a:Lho0;

    sget-object v0, Lho0;->a:Lho0;

    if-ne p1, v0, :cond_9

    sget-object p1, Lgo0;->d:Lgo0;

    iput-object p1, p0, Lcom/facebook/hermes/intl/Collator;->b:Lgo0;

    goto :goto_3

    :cond_9
    sget-object p1, Lgo0;->e:Lgo0;

    iput-object p1, p0, Lcom/facebook/hermes/intl/Collator;->b:Lgo0;

    :goto_3
    const-string p1, "ignorePunctuation"

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p2, p1, v5, v2, v0}, Lfk0;->b(Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, p0, Lcom/facebook/hermes/intl/Collator;->c:Z

    iget-object p1, p0, Lcom/facebook/hermes/intl/Collator;->i:LK71;

    iget-object p2, p0, Lcom/facebook/hermes/intl/Collator;->g:LNQ0;

    invoke-virtual {p2}, LNQ0;->b()V

    iget-object p2, p2, LNQ0;->a:Landroid/icu/util/ULocale;

    invoke-static {p2}, Landroid/icu/text/Collator;->getInstance(Landroid/icu/util/ULocale;)Landroid/icu/text/Collator;

    move-result-object p2

    check-cast p2, Landroid/icu/text/RuleBasedCollator;

    iput-object p2, p1, LK71;->b:Ljava/lang/Object;

    const/16 v0, 0x11

    invoke-virtual {p2, v0}, Landroid/icu/text/RuleBasedCollator;->setDecomposition(I)V

    iget-boolean p2, p0, Lcom/facebook/hermes/intl/Collator;->e:Z

    if-eqz p2, :cond_a

    iget-object p2, p1, LK71;->b:Ljava/lang/Object;

    check-cast p2, Landroid/icu/text/RuleBasedCollator;

    invoke-virtual {p2, v5}, Landroid/icu/text/RuleBasedCollator;->setNumericCollation(Z)V

    :cond_a
    iget-object p2, p0, Lcom/facebook/hermes/intl/Collator;->f:Lfo0;

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    if-eqz p2, :cond_c

    if-eq p2, v5, :cond_b

    iget-object p2, p1, LK71;->b:Ljava/lang/Object;

    check-cast p2, Landroid/icu/text/RuleBasedCollator;

    invoke-virtual {p2}, Landroid/icu/text/RuleBasedCollator;->setCaseFirstDefault()V

    goto :goto_4

    :cond_b
    iget-object p2, p1, LK71;->b:Ljava/lang/Object;

    check-cast p2, Landroid/icu/text/RuleBasedCollator;

    invoke-virtual {p2, v5}, Landroid/icu/text/RuleBasedCollator;->setLowerCaseFirst(Z)V

    goto :goto_4

    :cond_c
    iget-object p2, p1, LK71;->b:Ljava/lang/Object;

    check-cast p2, Landroid/icu/text/RuleBasedCollator;

    invoke-virtual {p2, v5}, Landroid/icu/text/RuleBasedCollator;->setUpperCaseFirst(Z)V

    :goto_4
    iget-object p2, p0, Lcom/facebook/hermes/intl/Collator;->b:Lgo0;

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    if-eqz p2, :cond_10

    if-eq p2, v5, :cond_f

    if-eq p2, v3, :cond_e

    const/4 v0, 0x3

    if-eq p2, v0, :cond_d

    goto :goto_5

    :cond_d
    iget-object p2, p1, LK71;->b:Ljava/lang/Object;

    check-cast p2, Landroid/icu/text/RuleBasedCollator;

    invoke-virtual {p2, v3}, Landroid/icu/text/RuleBasedCollator;->setStrength(I)V

    goto :goto_5

    :cond_e
    iget-object p2, p1, LK71;->b:Ljava/lang/Object;

    check-cast p2, Landroid/icu/text/RuleBasedCollator;

    invoke-virtual {p2, v6}, Landroid/icu/text/RuleBasedCollator;->setStrength(I)V

    iget-object p2, p1, LK71;->b:Ljava/lang/Object;

    check-cast p2, Landroid/icu/text/RuleBasedCollator;

    invoke-virtual {p2, v5}, Landroid/icu/text/RuleBasedCollator;->setCaseLevel(Z)V

    goto :goto_5

    :cond_f
    iget-object p2, p1, LK71;->b:Ljava/lang/Object;

    check-cast p2, Landroid/icu/text/RuleBasedCollator;

    invoke-virtual {p2, v5}, Landroid/icu/text/RuleBasedCollator;->setStrength(I)V

    goto :goto_5

    :cond_10
    iget-object p2, p1, LK71;->b:Ljava/lang/Object;

    check-cast p2, Landroid/icu/text/RuleBasedCollator;

    invoke-virtual {p2, v6}, Landroid/icu/text/RuleBasedCollator;->setStrength(I)V

    :goto_5
    iget-boolean p2, p0, Lcom/facebook/hermes/intl/Collator;->c:Z

    if-eqz p2, :cond_11

    iget-object p1, p1, LK71;->b:Ljava/lang/Object;

    check-cast p1, Landroid/icu/text/RuleBasedCollator;

    invoke-virtual {p1, v5}, Landroid/icu/text/RuleBasedCollator;->setAlternateHandlingShifted(Z)V

    :cond_11
    return-void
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

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p1

    new-array p1, p1, [Ljava/lang/String;

    invoke-interface {p0, p1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Ljava/lang/String;

    invoke-static {p0}, LGz0;->B([Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p1

    new-array p1, p1, [Ljava/lang/String;

    invoke-interface {p0, p1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Ljava/lang/String;

    invoke-static {p0}, LGz0;->T([Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public compare(Ljava/lang/String;Ljava/lang/String;)D
    .locals 1
    .annotation build LkV;
    .end annotation

    iget-object v0, p0, Lcom/facebook/hermes/intl/Collator;->i:LK71;

    iget-object v0, v0, LK71;->b:Ljava/lang/Object;

    check-cast v0, Landroid/icu/text/RuleBasedCollator;

    invoke-virtual {v0, p1, p2}, Landroid/icu/text/RuleBasedCollator;->compare(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    int-to-double p1, p1

    return-wide p1
.end method

.method public resolvedOptions()Ljava/util/Map;
    .locals 5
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

    iget-object v1, p0, Lcom/facebook/hermes/intl/Collator;->h:LNQ0;

    invoke-virtual {v1}, LNQ0;->f()Ljava/lang/String;

    move-result-object v1

    const-string v2, "-kn-true"

    const-string v3, "-kn"

    invoke-virtual {v1, v2, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "locale"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lcom/facebook/hermes/intl/Collator;->a:Lho0;

    invoke-virtual {v1}, Lho0;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "usage"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "sensitivity"

    iget-object v2, p0, Lcom/facebook/hermes/intl/Collator;->b:Lgo0;

    sget-object v3, Lgo0;->e:Lgo0;

    if-ne v2, v3, :cond_4

    iget-object v2, p0, Lcom/facebook/hermes/intl/Collator;->i:LK71;

    iget-object v4, v2, LK71;->b:Ljava/lang/Object;

    check-cast v4, Landroid/icu/text/RuleBasedCollator;

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v4}, Landroid/icu/text/RuleBasedCollator;->getStrength()I

    move-result v3

    if-nez v3, :cond_2

    iget-object v2, v2, LK71;->b:Ljava/lang/Object;

    check-cast v2, Landroid/icu/text/RuleBasedCollator;

    invoke-virtual {v2}, Landroid/icu/text/RuleBasedCollator;->isCaseLevel()Z

    move-result v2

    if-eqz v2, :cond_1

    sget-object v3, Lgo0;->c:Lgo0;

    goto :goto_0

    :cond_1
    sget-object v3, Lgo0;->a:Lgo0;

    goto :goto_0

    :cond_2
    const/4 v2, 0x1

    if-ne v3, v2, :cond_3

    sget-object v3, Lgo0;->b:Lgo0;

    goto :goto_0

    :cond_3
    sget-object v3, Lgo0;->d:Lgo0;

    :goto_0
    invoke-virtual {v3}, Lgo0;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_4
    invoke-virtual {v2}, Lgo0;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_1
    iget-boolean v1, p0, Lcom/facebook/hermes/intl/Collator;->c:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "ignorePunctuation"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "collation"

    iget-object v2, p0, Lcom/facebook/hermes/intl/Collator;->d:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-boolean v1, p0, Lcom/facebook/hermes/intl/Collator;->e:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "numeric"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lcom/facebook/hermes/intl/Collator;->f:Lfo0;

    invoke-virtual {v1}, Lfo0;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "caseFirst"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method
