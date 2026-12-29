.class public final Lcom/vungle/ads/internal/embeddedbrowser/u;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Ljava/lang/String;Lcom/vungle/ads/internal/embeddedbrowser/x;)Lcom/vungle/ads/internal/embeddedbrowser/s;
    .locals 2

    const-string v0, "url"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "policy"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    invoke-static {p0}, Lcom/vungle/ads/internal/embeddedbrowser/u;->b(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p0, Lcom/vungle/ads/internal/embeddedbrowser/p;->a:Lcom/vungle/ads/internal/embeddedbrowser/p;

    return-object p0

    .line 10
    :cond_0
    invoke-static {p0}, Lcom/vungle/ads/internal/embeddedbrowser/u;->c(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object p0, Lcom/vungle/ads/internal/embeddedbrowser/r;->a:Lcom/vungle/ads/internal/embeddedbrowser/r;

    return-object p0

    .line 11
    :cond_1
    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/x;->d()LcG1;

    move-result-object v0

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    invoke-virtual {v0, p0}, LcG1;->a(Ljava/lang/String;)Z

    move-result v0

    if-ne v0, v1, :cond_2

    goto :goto_0

    .line 12
    :cond_2
    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/x;->d()LcG1;

    move-result-object v0

    if-nez v0, :cond_3

    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/x;->a()LcG1;

    move-result-object p1

    if-eqz p1, :cond_3

    invoke-virtual {p1, p0}, LcG1;->a(Ljava/lang/String;)Z

    move-result p0

    if-ne p0, v1, :cond_3

    .line 13
    :goto_0
    sget-object p0, Lcom/vungle/ads/internal/embeddedbrowser/q;->a:Lcom/vungle/ads/internal/embeddedbrowser/q;

    return-object p0

    .line 14
    :cond_3
    sget-object p0, Lcom/vungle/ads/internal/embeddedbrowser/p;->a:Lcom/vungle/ads/internal/embeddedbrowser/p;

    return-object p0
.end method

.method public static a(Ljava/lang/String;)Ljava/lang/String;
    .locals 11

    .line 1
    const-string v0, "?"

    const-string v1, ":"

    const/4 v2, 0x0

    :try_start_0
    new-instance v3, Ljava/net/URI;

    invoke-direct {v3, p0}, Ljava/net/URI;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/net/URI;->normalize()Ljava/net/URI;

    move-result-object p0

    .line 2
    invoke-virtual {p0}, Ljava/net/URI;->getScheme()Ljava/lang/String;

    move-result-object v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string v4, "this as java.lang.String).toLowerCase(locale)"

    const-string v5, "ROOT"

    if-eqz v3, :cond_0

    :try_start_1
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v6, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    move-object v3, v2

    .line 3
    :goto_0
    invoke-virtual {p0}, Ljava/net/URI;->getHost()Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_1

    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v7, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v6, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    move-object v5, v2

    .line 4
    :goto_1
    const-string v4, "https"

    invoke-static {v3, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-eqz v4, :cond_2

    invoke-virtual {p0}, Ljava/net/URI;->getPort()I

    move-result v4

    const/16 v8, 0x1bb

    if-eq v4, v8, :cond_3

    :cond_2
    const-string v4, "http"

    invoke-static {v3, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {p0}, Ljava/net/URI;->getPort()I

    move-result v4

    const/16 v8, 0x50

    if-ne v4, v8, :cond_4

    :cond_3
    move v4, v7

    goto :goto_2

    :cond_4
    move v4, v6

    .line 5
    :goto_2
    invoke-virtual {p0}, Ljava/net/URI;->getPort()I

    move-result v8
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    const/4 v9, -0x1

    const-string v10, ""

    if-eq v8, v9, :cond_6

    if-eqz v4, :cond_5

    goto :goto_3

    :cond_5
    :try_start_2
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/net/URI;->getPort()I

    move-result v1

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_4

    :cond_6
    :goto_3
    move-object v1, v10

    .line 6
    :goto_4
    invoke-virtual {p0}, Ljava/net/URI;->getPath()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_7

    move-object v4, v10

    :cond_7
    new-array v7, v7, [C

    const/16 v8, 0x2f

    aput-char v8, v7, v6

    invoke-static {v4, v7}, Lx12;->p1(Ljava/lang/String;[C)Ljava/lang/String;

    move-result-object v4

    .line 7
    invoke-virtual {p0}, Ljava/net/URI;->getQuery()Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_8

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    goto :goto_5

    :cond_8
    move-object p0, v2

    :goto_5
    if-nez p0, :cond_9

    goto :goto_6

    :cond_9
    move-object v10, p0

    .line 8
    :goto_6
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "://"

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    return-object p0

    :catch_0
    return-object v2
.end method

.method public static a(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 2

    const/4 v0, 0x0

    if-eqz p0, :cond_3

    if-nez p1, :cond_0

    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 p0, 0x1

    return p0

    .line 16
    :cond_1
    invoke-static {p0}, Lcom/vungle/ads/internal/embeddedbrowser/u;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_2

    return v0

    .line 17
    :cond_2
    invoke-static {p1}, Lcom/vungle/ads/internal/embeddedbrowser/u;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 18
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    return p0

    :cond_3
    :goto_0
    return v0
.end method

.method public static b(Ljava/lang/String;)Z
    .locals 7

    const-string v0, "url"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v3, 0xb

    const/4 v6, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    const-string v5, "about:blank"

    move-object v4, p0

    invoke-static/range {v1 .. v6}, LE12;->p0(IIILjava/lang/String;Ljava/lang/String;Z)Z

    move-result p0

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return v0

    :cond_0
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result p0

    const/16 v1, 0xb

    if-eq p0, v1, :cond_2

    invoke-virtual {v4, v1}, Ljava/lang/String;->charAt(I)C

    move-result p0

    const/16 v2, 0x23

    if-eq p0, v2, :cond_2

    invoke-virtual {v4, v1}, Ljava/lang/String;->charAt(I)C

    move-result p0

    const/16 v1, 0x3f

    if-ne p0, v1, :cond_1

    goto :goto_0

    :cond_1
    return v0

    :cond_2
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method public static c(Ljava/lang/String;)Z
    .locals 0

    invoke-static {p0}, Lcom/vungle/ads/internal/embeddedbrowser/u;->e(Ljava/lang/String;)I

    move-result p0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static d(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    if-nez p0, :cond_0

    const-string p0, "null"

    return-object p0

    :cond_0
    const-string v0, "about:blank"

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    return-object p0

    :cond_1
    const/4 v0, 0x0

    const-string v1, "://"

    invoke-static {p0, v1, v0}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_2

    const/16 v0, 0x3a

    invoke-static {p0, v0}, Lx12;->f1(Ljava/lang/String;C)Ljava/lang/String;

    move-result-object p0

    const-string v0, ":<redacted>"

    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_2
    invoke-static {p0, v1}, Lx12;->g1(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v1}, Lx12;->c1(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const/16 v2, 0x2f

    invoke-static {p0, v2}, Lx12;->f1(Ljava/lang/String;C)Ljava/lang/String;

    move-result-object p0

    const/16 v2, 0x3f

    invoke-static {p0, v2}, Lx12;->f1(Ljava/lang/String;C)Ljava/lang/String;

    move-result-object p0

    const/16 v2, 0x23

    invoke-static {p0, v2}, Lx12;->f1(Ljava/lang/String;C)Ljava/lang/String;

    move-result-object p0

    const/16 v2, 0x40

    invoke-static {v2, p0, p0}, Lx12;->d1(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {v0, v1, p0}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static e(Ljava/lang/String;)I
    .locals 4

    if-eqz p0, :cond_7

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_2

    :cond_0
    :try_start_0
    new-instance v0, Ljava/net/URI;

    invoke-direct {v0, p0}, Ljava/net/URI;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    invoke-static {p0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_0
    instance-of p0, v0, LiI1;

    const/4 v1, 0x0

    if-eqz p0, :cond_1

    move-object v0, v1

    :cond_1
    check-cast v0, Ljava/net/URI;

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, Ljava/net/URI;->getScheme()Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_3

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v2, "ROOT"

    const-string v3, "this as java.lang.String).toLowerCase(locale)"

    invoke-static {v1, v2, p0, v1, v3}, LxM;->i(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_3
    const-string p0, "http"

    invoke-static {v1, p0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_4

    const-string p0, "https"

    invoke-static {v1, p0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_4

    const/4 p0, 0x3

    return p0

    :cond_4
    invoke-virtual {v0}, Ljava/net/URI;->getHost()Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_6

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p0

    if-nez p0, :cond_5

    goto :goto_1

    :cond_5
    const/4 p0, 0x0

    return p0

    :cond_6
    :goto_1
    const/4 p0, 0x2

    return p0

    :cond_7
    :goto_2
    const/4 p0, 0x1

    return p0
.end method
