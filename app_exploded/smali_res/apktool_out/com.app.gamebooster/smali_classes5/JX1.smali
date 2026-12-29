.class public final LJX1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAJ;
.implements LzJ;


# instance fields
.field public final a:LvM;

.field public final b:LyM;

.field public volatile c:I

.field public volatile d:LuJ;

.field public volatile e:Ljava/lang/Object;

.field public volatile f:LU01;

.field public volatile g:LvJ;


# direct methods
.method public constructor <init>(LvM;LyM;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJX1;->a:LvM;

    iput-object p2, p0, LJX1;->b:LyM;

    return-void
.end method


# virtual methods
.method public final a(LKF0;Ljava/lang/Object;LyJ;ILKF0;)V
    .locals 6

    iget-object v0, p0, LJX1;->b:LyM;

    iget-object p4, p0, LJX1;->f:LU01;

    iget-object p4, p4, LU01;->c:LyJ;

    invoke-interface {p4}, LyJ;->e()I

    move-result v4

    move-object v5, p1

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, LyM;->a(LKF0;Ljava/lang/Object;LyJ;ILKF0;)V

    return-void
.end method

.method public final b()Z
    .locals 6

    iget-object v0, p0, LJX1;->e:Ljava/lang/Object;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, LJX1;->e:Ljava/lang/Object;

    iput-object v1, p0, LJX1;->e:Ljava/lang/Object;

    :try_start_0
    invoke-virtual {p0, v0}, LJX1;->d(Ljava/lang/Object;)Z

    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    if-nez v0, :cond_0

    goto :goto_0

    :catch_0
    move-exception v0

    const/4 v3, 0x3

    const-string v4, "SourceGenerator"

    invoke-static {v4, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v3

    if-eqz v3, :cond_0

    const-string v3, "Failed to properly rewind or write data to cache"

    invoke-static {v4, v3, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_0
    iget-object v0, p0, LJX1;->d:LuJ;

    if-eqz v0, :cond_1

    iget-object v0, p0, LJX1;->d:LuJ;

    invoke-virtual {v0}, LuJ;->b()Z

    move-result v0

    if-eqz v0, :cond_1

    :goto_0
    return v2

    :cond_1
    iput-object v1, p0, LJX1;->d:LuJ;

    iput-object v1, p0, LJX1;->f:LU01;

    const/4 v0, 0x0

    :cond_2
    :goto_1
    if-nez v0, :cond_4

    iget v1, p0, LJX1;->c:I

    iget-object v3, p0, LJX1;->a:LvM;

    invoke-virtual {v3}, LvM;->b()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v1, v3, :cond_4

    iget-object v1, p0, LJX1;->a:LvM;

    invoke-virtual {v1}, LvM;->b()Ljava/util/ArrayList;

    move-result-object v1

    iget v3, p0, LJX1;->c:I

    add-int/lit8 v4, v3, 0x1

    iput v4, p0, LJX1;->c:I

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LU01;

    iput-object v1, p0, LJX1;->f:LU01;

    iget-object v1, p0, LJX1;->f:LU01;

    if-eqz v1, :cond_2

    iget-object v1, p0, LJX1;->a:LvM;

    iget-object v1, v1, LvM;->p:LnU;

    iget-object v3, p0, LJX1;->f:LU01;

    iget-object v3, v3, LU01;->c:LyJ;

    invoke-interface {v3}, LyJ;->e()I

    move-result v3

    invoke-virtual {v1, v3}, LnU;->a(I)Z

    move-result v1

    if-nez v1, :cond_3

    iget-object v1, p0, LJX1;->a:LvM;

    iget-object v3, p0, LJX1;->f:LU01;

    iget-object v3, v3, LU01;->c:LyJ;

    invoke-interface {v3}, LyJ;->a()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v1, v3}, LvM;->c(Ljava/lang/Class;)LZP0;

    move-result-object v1

    if-eqz v1, :cond_2

    :cond_3
    iget-object v0, p0, LJX1;->f:LU01;

    iget-object v1, p0, LJX1;->f:LU01;

    iget-object v1, v1, LU01;->c:LyJ;

    iget-object v3, p0, LJX1;->a:LvM;

    iget-object v3, v3, LvM;->o:Lbs1;

    new-instance v4, LPH1;

    const/4 v5, 0x0

    invoke-direct {v4, v5, p0, v0}, LPH1;-><init>(ZLjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v1, v3, v4}, LyJ;->d(Lbs1;LxJ;)V

    move v0, v2

    goto :goto_1

    :cond_4
    return v0
.end method

.method public final c(LKF0;Ljava/lang/Exception;LyJ;I)V
    .locals 1

    iget-object p4, p0, LJX1;->b:LyM;

    iget-object v0, p0, LJX1;->f:LU01;

    iget-object v0, v0, LU01;->c:LyJ;

    invoke-interface {v0}, LyJ;->e()I

    move-result v0

    invoke-virtual {p4, p1, p2, p3, v0}, LyM;->c(LKF0;Ljava/lang/Exception;LyJ;I)V

    return-void
.end method

.method public final cancel()V
    .locals 1

    iget-object v0, p0, LJX1;->f:LU01;

    if-eqz v0, :cond_0

    iget-object v0, v0, LU01;->c:LyJ;

    invoke-interface {v0}, LyJ;->cancel()V

    :cond_0
    return-void
.end method

.method public final d(Ljava/lang/Object;)Z
    .locals 13

    const-string v0, "SourceGenerator"

    const-string v1, "Attempt to write: "

    const-string v2, "Finished encoding source to cache, key: "

    sget v3, LwS0;->b:I

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    move-result-wide v3

    const/4 v5, 0x0

    :try_start_0
    iget-object v6, p0, LJX1;->a:LvM;

    iget-object v6, v6, LvM;->c:Lvh0;

    invoke-virtual {v6}, Lvh0;->a()LfG1;

    move-result-object v6

    invoke-virtual {v6, p1}, LfG1;->g(Ljava/lang/Object;)LIJ;

    move-result-object v6

    invoke-interface {v6}, LIJ;->d()Ljava/lang/Object;

    move-result-object v7

    iget-object v8, p0, LJX1;->a:LvM;

    invoke-virtual {v8, v7}, LvM;->d(Ljava/lang/Object;)LJ00;

    move-result-object v8

    new-instance v9, LHS;

    iget-object v10, p0, LJX1;->a:LvM;

    iget-object v10, v10, LvM;->i:LBg1;

    invoke-direct {v9, v8, v7, v10}, LHS;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v7, LvJ;

    iget-object v10, p0, LJX1;->f:LU01;

    iget-object v10, v10, LU01;->a:LKF0;

    iget-object v11, p0, LJX1;->a:LvM;

    iget-object v12, v11, LvM;->n:LKF0;

    invoke-direct {v7, v10, v12}, LvJ;-><init>(LKF0;LKF0;)V

    iget-object v10, v11, LvM;->h:Lvy2;

    invoke-virtual {v10}, Lvy2;->f()LhU;

    move-result-object v10

    invoke-interface {v10, v7, v9}, LhU;->j(LKF0;LHS;)V

    const/4 v9, 0x2

    invoke-static {v0, v9}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v11, ", data: "

    if-eqz v9, :cond_0

    :try_start_1
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", encoder: "

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", duration: "

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v3, v4}, LwS0;->a(J)D

    move-result-wide v2

    invoke-virtual {v9, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-interface {v10, v7}, LhU;->d(LKF0;)Ljava/io/File;

    move-result-object v2

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    iput-object v7, p0, LJX1;->g:LvJ;

    new-instance p1, LuJ;

    iget-object v0, p0, LJX1;->f:LU01;

    iget-object v0, v0, LU01;->a:LKF0;

    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, LJX1;->a:LvM;

    invoke-direct {p1, v0, v1, p0}, LuJ;-><init>(Ljava/util/List;LvM;LzJ;)V

    iput-object p1, p0, LJX1;->d:LuJ;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-object p1, p0, LJX1;->f:LU01;

    iget-object p1, p1, LU01;->c:LyJ;

    invoke-interface {p1}, LyJ;->b()V

    return v3

    :cond_1
    const/4 v2, 0x3

    :try_start_2
    invoke-static {v0, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v2

    if-eqz v2, :cond_2

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LJX1;->g:LvJ;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly..."

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_2
    move-object p1, v6

    :try_start_3
    iget-object v6, p0, LJX1;->b:LyM;

    iget-object v0, p0, LJX1;->f:LU01;

    iget-object v7, v0, LU01;->a:LKF0;

    invoke-interface {p1}, LIJ;->d()Ljava/lang/Object;

    move-result-object v8

    iget-object p1, p0, LJX1;->f:LU01;

    iget-object v9, p1, LU01;->c:LyJ;

    iget-object p1, p0, LJX1;->f:LU01;

    iget-object p1, p1, LU01;->c:LyJ;

    invoke-interface {p1}, LyJ;->e()I

    move-result v10

    iget-object p1, p0, LJX1;->f:LU01;

    iget-object v11, p1, LU01;->a:LKF0;

    invoke-virtual/range {v6 .. v11}, LyM;->a(LKF0;Ljava/lang/Object;LyJ;ILKF0;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    return v5

    :catchall_1
    move-exception v0

    move-object p1, v0

    move v5, v3

    :goto_1
    if-nez v5, :cond_3

    iget-object v0, p0, LJX1;->f:LU01;

    iget-object v0, v0, LU01;->c:LyJ;

    invoke-interface {v0}, LyJ;->b()V

    :cond_3
    throw p1
.end method
