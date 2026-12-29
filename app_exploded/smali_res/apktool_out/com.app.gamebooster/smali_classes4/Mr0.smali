.class public final LMr0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LZq0;

.field public final c:Landroid/net/Uri;

.field public final d:D

.field public final e:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;DDLZq0;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cacheControl"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, LMr0;->a:Ljava/lang/String;

    .line 3
    iput-object p7, p0, LMr0;->b:LZq0;

    const/4 p7, 0x1

    .line 4
    :try_start_0
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_0

    .line 6
    iput-boolean p7, p0, LMr0;->e:Z

    .line 7
    invoke-static {p1, p2}, LRH1;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 8
    :catch_0
    iput-boolean p7, p0, LMr0;->e:Z

    .line 9
    iget-object p2, p0, LMr0;->a:Ljava/lang/String;

    invoke-static {p1, p2}, LRH1;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    .line 10
    :cond_0
    :goto_0
    iput-object v0, p0, LMr0;->c:Landroid/net/Uri;

    mul-double/2addr p3, p5

    .line 11
    iput-wide p3, p0, LMr0;->d:D

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Ljava/lang/String;LZq0;I)V
    .locals 8

    and-int/lit8 p4, p4, 0x10

    if-eqz p4, :cond_0

    .line 12
    sget-object p3, LZq0;->a:LZq0;

    :cond_0
    move-object v7, p3

    const-wide/16 v3, 0x0

    const-wide/16 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    .line 13
    invoke-direct/range {v0 .. v7}, LMr0;-><init>(Landroid/content/Context;Ljava/lang/String;DDLZq0;)V

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    if-ne p0, p1, :cond_0

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_2

    const-class v0, LMr0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    check-cast p1, LMr0;

    iget-wide v0, p1, LMr0;->d:D

    iget-wide v2, p0, LMr0;->d:D

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Double;->compare(DD)I

    move-result v0

    if-nez v0, :cond_2

    iget-boolean v0, p0, LMr0;->e:Z

    iget-boolean v1, p1, LMr0;->e:Z

    if-ne v0, v1, :cond_2

    iget-object v0, p0, LMr0;->c:Landroid/net/Uri;

    iget-object v1, p1, LMr0;->c:Landroid/net/Uri;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LMr0;->a:Ljava/lang/String;

    iget-object v1, p1, LMr0;->a:Ljava/lang/String;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LMr0;->b:LZq0;

    iget-object p1, p1, LMr0;->b:LZq0;

    if-ne v0, p1, :cond_2

    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_2
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 5

    iget-wide v0, p0, LMr0;->d:D

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    iget-boolean v1, p0, LMr0;->e:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    iget-object v2, p0, LMr0;->b:LZq0;

    iget-object v3, p0, LMr0;->c:Landroid/net/Uri;

    iget-object v4, p0, LMr0;->a:Ljava/lang/String;

    filled-new-array {v3, v4, v0, v1, v2}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method
