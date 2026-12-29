.class public final LvO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LGk0;


# instance fields
.field public final synthetic a:LxO;


# direct methods
.method public constructor <init>(LxO;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvO;->a:LxO;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    iget-object v0, p0, LvO;->a:LxO;

    iget-object v0, v0, LxO;->e:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public final e(Landroid/net/Uri;Ldm;Z)Z
    .locals 9

    iget-object p3, p0, LvO;->a:LxO;

    iget-object v0, p3, LxO;->d:Ljava/util/HashMap;

    iget-object v1, p3, LxO;->l:Lyk0;

    const/4 v2, 0x0

    if-nez v1, :cond_5

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v3

    iget-object v1, p3, LxO;->j:LCk0;

    invoke-static {v1}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LCk0;

    iget-object v1, v1, LCk0;->e:Ljava/util/List;

    move v5, v2

    move v6, v5

    :goto_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v7

    if-ge v5, v7, :cond_1

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LBk0;

    iget-object v7, v7, LBk0;->a:Landroid/net/Uri;

    invoke-virtual {v0, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LwO;

    if-eqz v7, :cond_0

    iget-wide v7, v7, LwO;->h:J

    cmp-long v7, v3, v7

    if-gez v7, :cond_0

    add-int/lit8 v6, v6, 0x1

    :cond_0
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_1
    iget-object v1, p3, LxO;->j:LCk0;

    iget-object v1, v1, LCk0;->e:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    iget-object p3, p3, LxO;->c:LXO;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p2, p2, Ldm;->c:Ljava/lang/Object;

    check-cast p2, Ljava/io/IOException;

    instance-of p3, p2, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    const/4 v3, 0x2

    if-nez p3, :cond_2

    goto :goto_1

    :cond_2
    check-cast p2, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    iget p2, p2, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;->d:I

    const/16 p3, 0x193

    if-eq p2, p3, :cond_3

    const/16 p3, 0x194

    if-eq p2, p3, :cond_3

    const/16 p3, 0x19a

    if-eq p2, p3, :cond_3

    const/16 p3, 0x1a0

    if-eq p2, p3, :cond_3

    const/16 p3, 0x1f4

    if-eq p2, p3, :cond_3

    const/16 p3, 0x1f7

    if-ne p2, p3, :cond_4

    :cond_3
    sub-int/2addr v1, v6

    const/4 p2, 0x1

    if-le v1, p2, :cond_4

    new-instance p2, LXP0;

    const-wide/32 v4, 0xea60

    invoke-direct {p2, v3, v4, v5}, LXP0;-><init>(IJ)V

    goto :goto_2

    :cond_4
    :goto_1
    const/4 p2, 0x0

    :goto_2
    if-eqz p2, :cond_5

    iget p3, p2, LXP0;->a:I

    if-ne p3, v3, :cond_5

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LwO;

    if-eqz p1, :cond_5

    iget-wide p2, p2, LXP0;->b:J

    invoke-static {p1, p2, p3}, LwO;->b(LwO;J)Z

    :cond_5
    return v2
.end method
