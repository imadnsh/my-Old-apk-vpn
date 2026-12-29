.class public final LrN;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final a:Lro;

.field public final b:Lyo;

.field public final c:I

.field public final d:I

.field public final synthetic e:LsN;


# direct methods
.method public constructor <init>(LsN;Lro;Lyo;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LrN;->e:LsN;

    iput-object p2, p0, LrN;->a:Lro;

    iput-object p3, p0, LrN;->b:Lyo;

    iput p4, p0, LrN;->c:I

    iput p5, p0, LrN;->d:I

    return-void
.end method


# virtual methods
.method public final a(II)Z
    .locals 7

    iget-object v0, p0, LrN;->e:LsN;

    iget-object v1, p0, LrN;->a:Lro;

    const/4 v2, 0x1

    const/4 v3, -0x1

    const/4 v4, 0x2

    const/4 v5, 0x0

    if-eq p2, v2, :cond_1

    if-eq p2, v4, :cond_0

    goto :goto_1

    :cond_0
    :try_start_0
    iget-object v2, v0, LsN;->b:Ljava/lang/Object;

    check-cast v2, Lmo1;

    iget v4, v1, Lro;->k:I

    iget v1, v1, Lro;->l:I

    iget-object v6, v0, LsN;->d:Ljava/lang/Object;

    check-cast v6, Landroid/graphics/Bitmap$Config;

    invoke-virtual {v2, v4, v1, v6}, Lmo1;->a(IILandroid/graphics/Bitmap$Config;)LAN;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move v4, v3

    :goto_0
    move-object v5, v0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_4

    :catch_0
    move-exception p1

    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-class p2, LsN;

    const-string v0, "Failed to create frame bitmap"

    invoke-static {p2, v0, p1}, Lv50;->p(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Exception;)V

    :goto_1
    const/4 p1, 0x0

    return p1

    :cond_1
    iget-object v0, p0, LrN;->b:Lyo;

    invoke-interface {v0}, Lyo;->l()LAN;

    move-result-object v0

    goto :goto_0

    :goto_2
    invoke-virtual {p0, p1, v5, p2}, LrN;->b(ILAN;I)Z

    move-result p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-static {v5}, LAN;->h(LAN;)V

    if-nez p2, :cond_3

    if-ne v4, v3, :cond_2

    goto :goto_3

    :cond_2
    invoke-virtual {p0, p1, v4}, LrN;->a(II)Z

    move-result p1

    return p1

    :cond_3
    :goto_3
    return p2

    :goto_4
    invoke-static {v5}, LAN;->h(LAN;)V

    throw p1
.end method

.method public final b(ILAN;I)Z
    .locals 2

    invoke-static {p2}, LAN;->C(LAN;)Z

    move-result p3

    if-nez p3, :cond_0

    goto :goto_0

    :cond_0
    if-eqz p2, :cond_2

    iget-object p3, p0, LrN;->e:LsN;

    iget-object p3, p3, LsN;->c:Ljava/lang/Object;

    check-cast p3, Lsc;

    invoke-virtual {p2}, LAN;->p()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Bitmap;

    invoke-virtual {p3, p1, v0}, Lsc;->f(ILandroid/graphics/Bitmap;)Z

    move-result p3

    if-nez p3, :cond_1

    goto :goto_0

    :cond_1
    iget-object p3, p0, LrN;->e:LsN;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-class p3, LsN;

    const-string v0, "Frame %d ready."

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {p3, v0, v1}, Lv50;->l(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p3, p0, LrN;->e:LsN;

    iget-object p3, p3, LsN;->f:Ljava/lang/Object;

    check-cast p3, Landroid/util/SparseArray;

    monitor-enter p3

    :try_start_0
    iget-object v0, p0, LrN;->b:Lyo;

    invoke-interface {v0, p1, p2}, Lyo;->i(ILAN;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p3

    const/4 p1, 0x1

    return p1

    :catchall_0
    move-exception p1

    monitor-exit p3

    throw p1

    :cond_2
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public final run()V
    .locals 4

    :try_start_0
    iget-object v0, p0, LrN;->b:Lyo;

    iget v1, p0, LrN;->c:I

    invoke-interface {v0, v1}, Lyo;->h(I)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LrN;->e:LsN;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-class v0, LsN;

    const-string v1, "Frame %d is cached already."

    iget v2, p0, LrN;->c:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lv50;->l(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    iget-object v0, p0, LrN;->e:LsN;

    iget-object v1, v0, LsN;->f:Ljava/lang/Object;

    check-cast v1, Landroid/util/SparseArray;

    monitor-enter v1

    :try_start_1
    iget-object v0, v0, LsN;->f:Ljava/lang/Object;

    check-cast v0, Landroid/util/SparseArray;

    iget v2, p0, LrN;->d:I

    invoke-virtual {v0, v2}, Landroid/util/SparseArray;->remove(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1

    throw v0

    :catchall_1
    move-exception v0

    goto :goto_1

    :cond_0
    :try_start_2
    iget v0, p0, LrN;->c:I

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1}, LrN;->a(II)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LrN;->e:LsN;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-class v0, LsN;

    const-string v1, "Prepared frame %d."

    iget v2, p0, LrN;->c:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lv50;->l(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, LrN;->e:LsN;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-class v0, LsN;

    const-string v1, "Could not prepare frame %d."

    iget v2, p0, LrN;->c:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lv50;->g(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :goto_0
    iget-object v0, p0, LrN;->e:LsN;

    iget-object v1, v0, LsN;->f:Ljava/lang/Object;

    check-cast v1, Landroid/util/SparseArray;

    monitor-enter v1

    :try_start_3
    iget-object v0, v0, LsN;->f:Ljava/lang/Object;

    check-cast v0, Landroid/util/SparseArray;

    iget v2, p0, LrN;->d:I

    invoke-virtual {v0, v2}, Landroid/util/SparseArray;->remove(I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    monitor-exit v1

    return-void

    :catchall_2
    move-exception v0

    monitor-exit v1

    throw v0

    :goto_1
    iget-object v1, p0, LrN;->e:LsN;

    iget-object v2, v1, LsN;->f:Ljava/lang/Object;

    check-cast v2, Landroid/util/SparseArray;

    monitor-enter v2

    :try_start_4
    iget-object v1, v1, LsN;->f:Ljava/lang/Object;

    check-cast v1, Landroid/util/SparseArray;

    iget v3, p0, LrN;->d:I

    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->remove(I)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    monitor-exit v2

    throw v0

    :catchall_3
    move-exception v0

    monitor-exit v2

    throw v0
.end method
