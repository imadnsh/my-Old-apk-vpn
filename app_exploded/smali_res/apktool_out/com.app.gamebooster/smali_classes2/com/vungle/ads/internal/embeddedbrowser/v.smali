.class public abstract Lcom/vungle/ads/internal/embeddedbrowser/v;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Lcom/vungle/ads/internal/model/s;)Lcom/vungle/ads/internal/embeddedbrowser/x;
    .locals 10

    const-string v0, "config"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/vungle/ads/internal/model/s;->d()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lcom/vungle/ads/internal/model/s;->a()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lcom/vungle/ads/internal/model/s;->b()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lcom/vungle/ads/internal/model/s;->c()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    return-object v1

    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/vungle/ads/internal/model/s;->d()Ljava/lang/String;

    move-result-object v0

    const/16 v2, 0x800

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v3

    const-string v4, "EmbeddedBrowserPolicy"

    if-le v3, v2, :cond_3

    sget-boolean v3, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v3, "store pattern too long ("

    invoke-static {v3}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "), pattern dropped"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v4, v0}, Lcom/vungle/ads/internal/util/v;->c(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v0, Lcom/vungle/ads/internal/embeddedbrowser/w;

    const-string v3, "over_length"

    invoke-direct {v0, v1, v3}, Lcom/vungle/ads/internal/embeddedbrowser/w;-><init>(LcG1;Ljava/lang/String;)V

    :goto_1
    move-object v3, v0

    goto :goto_3

    :cond_3
    :try_start_0
    new-instance v3, Lcom/vungle/ads/internal/embeddedbrowser/w;

    new-instance v5, LcG1;

    invoke-direct {v5, v0}, LcG1;-><init>(Ljava/lang/String;)V

    invoke-direct {v3, v5, v1}, Lcom/vungle/ads/internal/embeddedbrowser/w;-><init>(LcG1;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v0, "invalid store pattern, pattern dropped"

    invoke-static {v4, v0}, Lcom/vungle/ads/internal/util/v;->c(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v0, Lcom/vungle/ads/internal/embeddedbrowser/w;

    const-string v3, "invalid_regex"

    invoke-direct {v0, v1, v3}, Lcom/vungle/ads/internal/embeddedbrowser/w;-><init>(LcG1;Ljava/lang/String;)V

    goto :goto_1

    :cond_4
    :goto_2
    new-instance v0, Lcom/vungle/ads/internal/embeddedbrowser/w;

    invoke-direct {v0, v1, v1}, Lcom/vungle/ads/internal/embeddedbrowser/w;-><init>(LcG1;Ljava/lang/String;)V

    goto :goto_1

    :goto_3
    invoke-virtual {v3}, Lcom/vungle/ads/internal/embeddedbrowser/w;->b()LcG1;

    move-result-object v5

    invoke-virtual {v3}, Lcom/vungle/ads/internal/embeddedbrowser/w;->b()LcG1;

    move-result-object v0

    if-nez v0, :cond_9

    invoke-virtual {v3}, Lcom/vungle/ads/internal/embeddedbrowser/w;->a()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_9

    invoke-virtual {p0}, Lcom/vungle/ads/internal/model/s;->a()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_5

    invoke-static {}, Lcom/vungle/ads/internal/embeddedbrowser/y;->a()LcG1;

    move-result-object v0

    :goto_4
    move-object v9, v0

    goto :goto_7

    :cond_5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_6

    goto :goto_6

    :cond_6
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    if-le v4, v2, :cond_7

    goto :goto_6

    :cond_7
    :try_start_1
    new-instance v2, LcG1;

    invoke-direct {v2, v0}, LcG1;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_5

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v2

    :goto_5
    instance-of v0, v2, LiI1;

    if-eqz v0, :cond_8

    move-object v2, v1

    :cond_8
    move-object v0, v2

    check-cast v0, LcG1;

    goto :goto_4

    :cond_9
    :goto_6
    move-object v9, v1

    :goto_7
    invoke-virtual {p0}, Lcom/vungle/ads/internal/model/s;->b()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_a

    move-object v6, v0

    goto :goto_8

    :cond_a
    move-object v6, v1

    :goto_8
    invoke-virtual {v3}, Lcom/vungle/ads/internal/embeddedbrowser/w;->a()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0}, Lcom/vungle/ads/internal/model/s;->c()Ljava/util/List;

    move-result-object p0

    if-nez p0, :cond_b

    sget-object p0, Ls00;->a:Ls00;

    :cond_b
    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_9
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_c

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Lx12;->n1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v3, "ROOT"

    const-string v4, "this as java.lang.String).toLowerCase(locale)"

    invoke-static {v2, v3, v1, v2, v4}, LxM;->i(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_c
    invoke-static {v0}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v8

    new-instance v4, Lcom/vungle/ads/internal/embeddedbrowser/x;

    invoke-direct/range {v4 .. v9}, Lcom/vungle/ads/internal/embeddedbrowser/x;-><init>(LcG1;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;LcG1;)V

    return-object v4
.end method
