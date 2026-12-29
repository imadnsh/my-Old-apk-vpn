.class public final LCU;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ60;


# static fields
.field public static final m:J

.field public static final n:J


# instance fields
.field public final a:J

.field public final b:J

.field public c:J

.field public final d:Ljava/util/HashSet;

.field public e:J

.field public final f:La02;

.field public final g:LsY;

.field public final h:LW81;

.field public final i:LU81;

.field public final j:LAU;

.field public final k:LX81;

.field public final l:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0x2

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v0

    sput-wide v0, LCU;->m:J

    sget-object v0, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0x1e

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v0

    sput-wide v0, LCU;->n:J

    return-void
.end method

.method public constructor <init>(LsY;LW81;LBU;LV81;LU81;Ljava/util/concurrent/ExecutorService;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p4, Ljava/lang/Object;

    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    iput-object p4, p0, LCU;->l:Ljava/lang/Object;

    iget-wide v0, p3, LBU;->a:J

    iput-wide v0, p0, LCU;->a:J

    iget-wide p3, p3, LBU;->b:J

    iput-wide p3, p0, LCU;->b:J

    iput-wide p3, p0, LCU;->c:J

    sget-object p3, La02;->h:La02;

    const-class p3, La02;

    monitor-enter p3

    :try_start_0
    sget-object p4, La02;->h:La02;

    if-nez p4, :cond_0

    new-instance p4, La02;

    invoke-direct {p4}, La02;-><init>()V

    sput-object p4, La02;->h:La02;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    sget-object p4, La02;->h:La02;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p3

    iput-object p4, p0, LCU;->f:La02;

    iput-object p1, p0, LCU;->g:LsY;

    iput-object p2, p0, LCU;->h:LW81;

    const-wide/16 p1, -0x1

    iput-wide p1, p0, LCU;->e:J

    iput-object p5, p0, LCU;->i:LU81;

    new-instance p3, LAU;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    const/4 p4, 0x0

    iput-boolean p4, p3, LAU;->a:Z

    iput-wide p1, p3, LAU;->b:J

    iput-wide p1, p3, LAU;->c:J

    iput-object p3, p0, LCU;->j:LAU;

    sget-object p1, LX81;->k:LX81;

    iput-object p1, p0, LCU;->k:LX81;

    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, LCU;->d:Ljava/util/HashSet;

    new-instance p1, Ljava/util/concurrent/CountDownLatch;

    invoke-direct {p1, p4}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    return-void

    :goto_1
    :try_start_1
    monitor-exit p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method


# virtual methods
.method public final a(J)V
    .locals 12

    iget-object v0, p0, LCU;->g:LsY;

    :try_start_0
    invoke-virtual {v0}, LsY;->f()Ljava/util/Collection;

    move-result-object v1

    invoke-virtual {p0, v1}, LCU;->c(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v2, p0, LCU;->j:LAU;

    invoke-virtual {v2}, LAU;->a()J

    move-result-wide v3

    sub-long/2addr v3, p1

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const-wide/16 v5, 0x0

    const/4 p2, 0x0

    move-wide v7, v5

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LPN;

    cmp-long v9, v7, v3

    if-lez v9, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v0, v1}, LsY;->e(LPN;)J

    move-result-wide v9

    iget-object v11, p0, LCU;->d:Ljava/util/HashSet;

    iget-object v1, v1, LPN;->a:Ljava/lang/String;

    invoke-virtual {v11, v1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    cmp-long v1, v9, v5

    if-lez v1, :cond_0

    add-int/lit8 p2, p2, 0x1

    add-long/2addr v7, v9

    invoke-static {}, LOw2;->u()LOw2;

    move-result-object v1

    invoke-virtual {v1}, LOw2;->x()V

    goto :goto_0

    :cond_2
    :goto_1
    neg-long v3, v7

    neg-int p1, p2

    int-to-long p1, p1

    invoke-virtual {v2, v3, v4, p1, p2}, LAU;->b(JJ)V

    invoke-virtual {v0}, LsY;->a()V

    return-void

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    iget-object p2, p0, LCU;->i:LU81;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    throw p1
.end method

.method public final b(LtU1;)LP60;
    .locals 8

    invoke-static {}, LOw2;->u()LOw2;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    iget-object v2, p0, LCU;->l:Ljava/lang/Object;

    monitor-enter v2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-static {p1}, Lqh2;->S(LOs;)Ljava/util/ArrayList;

    move-result-object v3

    const/4 v4, 0x0

    move-object v5, v1

    move-object v6, v5

    :goto_0
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v7

    if-ge v4, v7, :cond_1

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    iget-object v6, p0, LCU;->g:LsY;

    invoke-virtual {v6, v5, p1}, LsY;->c(Ljava/lang/String;LtU1;)LP60;

    move-result-object v6

    if-eqz v6, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_1
    :goto_1
    if-nez v6, :cond_2

    iget-object p1, p0, LCU;->d:Ljava/util/HashSet;

    invoke-virtual {p1, v5}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p0, LCU;->d:Ljava/util/HashSet;

    invoke-virtual {p1, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :goto_2
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v0}, LOw2;->x()V

    return-object v6

    :goto_3
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    throw p1
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception p1

    goto :goto_4

    :catch_0
    :try_start_4
    iget-object p1, p0, LCU;->i:LU81;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    invoke-virtual {v0}, LOw2;->x()V

    return-object v1

    :goto_4
    invoke-virtual {v0}, LOw2;->x()V

    throw p1
.end method

.method public final c(Ljava/util/Collection;)Ljava/util/ArrayList;
    .locals 7

    iget-object v0, p0, LCU;->k:LX81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    sget-wide v2, LCU;->m:J

    add-long/2addr v0, v2

    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LPN;

    invoke-virtual {v4}, LPN;->a()J

    move-result-wide v5

    cmp-long v5, v5, v0

    if-lez v5, :cond_0

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    iget-object p1, p0, LCU;->h:LW81;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Lmb0;

    const/16 v0, 0xc

    invoke-direct {p1, v0}, Lmb0;-><init>(I)V

    invoke-static {v3, p1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    return-object v2
.end method

.method public final d(LtU1;)Z
    .locals 7

    iget-object v0, p0, LCU;->l:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0, p1}, LCU;->e(LtU1;)Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return v2

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    const/4 v1, 0x0

    :try_start_1
    invoke-static {p1}, Lqh2;->S(LOs;)Ljava/util/ArrayList;

    move-result-object v3

    move v4, v1

    :goto_0
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v5

    if-ge v4, v5, :cond_2

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    iget-object v6, p0, LCU;->g:LsY;

    invoke-virtual {v6, v5, p1}, LsY;->d(Ljava/lang/String;LtU1;)Z

    move-result v6

    if-eqz v6, :cond_1

    iget-object p1, p0, LCU;->d:Ljava/util/HashSet;

    invoke-virtual {p1, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v0

    return v2

    :cond_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_2
    monitor-exit v0

    return v1

    :catch_0
    monitor-exit v0

    return v1

    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public final e(LtU1;)Z
    .locals 5

    iget-object v0, p0, LCU;->l:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-static {p1}, Lqh2;->S(LOs;)Ljava/util/ArrayList;

    move-result-object p1

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v2, v3, :cond_1

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    iget-object v4, p0, LCU;->d:Ljava/util/HashSet;

    invoke-virtual {v4, v3}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 p1, 0x1

    monitor-exit v0

    return p1

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    monitor-exit v0

    return v1

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final f(LOs;Lzg;)LP60;
    .locals 9

    invoke-static {}, LOw2;->u()LOw2;

    move-result-object v0

    iget-object v1, p0, LCU;->l:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    const-string v2, "key"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    :try_start_1
    instance-of v2, p1, LF21;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    move-object v2, p1

    check-cast v2, LF21;

    iget-object v2, v2, LF21;->a:Ljava/util/ArrayList;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    const-string v4, "get(...)"

    invoke-static {v2, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, LOs;

    invoke-static {v2}, Lqh2;->l0(LOs;)Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :catch_0
    move-exception p1

    goto/16 :goto_5

    :cond_0
    invoke-static {p1}, Lqh2;->l0(LOs;)Ljava/lang/String;

    move-result-object v2
    :try_end_1
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    :goto_0
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    :try_start_3
    invoke-virtual {p0, v2, p1}, LCU;->h(Ljava/lang/String;LOs;)LHS;

    move-result-object p1
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    const/4 v1, 0x1

    :try_start_4
    invoke-virtual {p1, p2}, LHS;->a0(Lzg;)V

    iget-object p2, p0, LCU;->l:Ljava/lang/Object;

    monitor-enter p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    invoke-virtual {p1}, LHS;->t()LP60;

    move-result-object v4

    iget-object v5, p0, LCU;->d:Ljava/util/HashSet;

    invoke-virtual {v5, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v2, p0, LCU;->j:LAU;

    iget-object v5, v4, LP60;->a:Ljava/io/File;

    invoke-virtual {v5}, Ljava/io/File;->length()J

    move-result-wide v5

    const-wide/16 v7, 0x1

    invoke-virtual {v2, v5, v6, v7, v8}, LAU;->b(JJ)V

    monitor-exit p2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :try_start_6
    iget-object p2, v4, LP60;->a:Ljava/io/File;

    invoke-virtual {p2}, Ljava/io/File;->length()J

    iget-object p2, p0, LCU;->j:LAU;

    invoke-virtual {p2}, LAU;->a()J
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :try_start_7
    iget-object p1, p1, LHS;->b:Ljava/lang/Object;

    check-cast p1, Ljava/io/File;

    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    move-result p1

    if-eqz p1, :cond_2

    :cond_1
    move v3, v1

    :cond_2
    if-nez v3, :cond_3

    const-class p1, LCU;

    const-string p2, "Failed to delete temp file"

    invoke-static {p1, p2}, Lv50;->e(Ljava/lang/Class;Ljava/lang/String;)V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_4

    :catch_1
    move-exception p1

    goto :goto_3

    :cond_3
    :goto_1
    invoke-virtual {v0}, LOw2;->x()V

    return-object v4

    :catchall_1
    move-exception p2

    goto :goto_2

    :catchall_2
    move-exception v2

    :try_start_8
    monitor-exit p2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    :try_start_9
    throw v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    :goto_2
    :try_start_a
    iget-object p1, p1, LHS;->b:Ljava/lang/Object;

    check-cast p1, Ljava/io/File;

    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    move-result p1

    if-eqz p1, :cond_5

    :cond_4
    move v3, v1

    :cond_5
    if-nez v3, :cond_6

    const-class p1, LCU;

    const-string v1, "Failed to delete temp file"

    invoke-static {p1, v1}, Lv50;->e(Ljava/lang/Class;Ljava/lang/String;)V

    :cond_6
    throw p2
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_1
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    :goto_3
    :try_start_b
    const-class p2, LCU;

    const-string v1, "Failed inserting a file into the cache"

    invoke-static {p2, v1, p1}, Lv50;->f(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    :goto_4
    invoke-virtual {v0}, LOw2;->x()V

    throw p1

    :catchall_3
    move-exception p1

    goto :goto_6

    :goto_5
    :try_start_c
    new-instance p2, Ljava/lang/RuntimeException;

    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :goto_6
    monitor-exit v1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    throw p1
.end method

.method public final g()Z
    .locals 19

    move-object/from16 v1, p0

    iget-object v0, v1, LCU;->k:LX81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iget-object v4, v1, LCU;->j:LAU;

    monitor-enter v4

    :try_start_0
    iget-boolean v0, v4, LAU;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    monitor-exit v4

    const/4 v4, 0x0

    const-wide/16 v5, -0x1

    if-eqz v0, :cond_1

    iget-wide v7, v1, LCU;->e:J

    cmp-long v0, v7, v5

    if-eqz v0, :cond_1

    sub-long/2addr v2, v7

    sget-wide v7, LCU;->n:J

    cmp-long v0, v2, v7

    if-lez v0, :cond_0

    goto :goto_0

    :cond_0
    return v4

    :cond_1
    :goto_0
    iget-object v0, v1, LCU;->k:LX81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    sget-wide v7, LCU;->m:J

    add-long/2addr v7, v2

    :try_start_1
    iget-object v0, v1, LCU;->g:LsY;

    invoke-virtual {v0}, LsY;->f()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v11, v4

    move v12, v11

    const-wide/16 v13, 0x0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v15
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    move/from16 v16, v4

    const/4 v4, 0x1

    if-eqz v15, :cond_5

    :try_start_2
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LPN;

    add-int/lit8 v12, v12, 0x1

    const-wide/16 v17, 0x0

    iget-wide v9, v15, LPN;->c:J

    cmp-long v9, v9, v17

    if-gez v9, :cond_2

    iget-object v9, v15, LPN;->b:LP60;

    iget-object v9, v9, LP60;->a:Ljava/io/File;

    invoke-virtual {v9}, Ljava/io/File;->length()J

    move-result-wide v9

    iput-wide v9, v15, LPN;->c:J

    :cond_2
    iget-wide v9, v15, LPN;->c:J

    add-long/2addr v13, v9

    invoke-virtual {v15}, LPN;->a()J

    move-result-wide v9

    cmp-long v9, v9, v7

    if-lez v9, :cond_4

    iget-wide v9, v15, LPN;->c:J

    cmp-long v9, v9, v17

    if-gez v9, :cond_3

    iget-object v9, v15, LPN;->b:LP60;

    iget-object v9, v9, LP60;->a:Ljava/io/File;

    invoke-virtual {v9}, Ljava/io/File;->length()J

    move-result-wide v9

    iput-wide v9, v15, LPN;->c:J

    :cond_3
    invoke-virtual {v15}, LPN;->a()J

    move-result-wide v9

    sub-long/2addr v9, v2

    invoke-static {v9, v10, v5, v6}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v5

    move v11, v4

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_3

    :cond_4
    :goto_2
    move/from16 v4, v16

    goto :goto_1

    :cond_5
    if-eqz v11, :cond_6

    iget-object v0, v1, LCU;->i:LU81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_6
    iget-object v5, v1, LCU;->j:LAU;

    monitor-enter v5
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    :try_start_3
    iget-wide v6, v5, LAU;->c:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    monitor-exit v5

    int-to-long v8, v12

    cmp-long v0, v6, v8

    if-nez v0, :cond_7

    iget-object v0, v1, LCU;->j:LAU;

    invoke-virtual {v0}, LAU;->a()J

    move-result-wide v5

    cmp-long v0, v5, v13

    if-eqz v0, :cond_8

    :cond_7
    iget-object v5, v1, LCU;->j:LAU;

    monitor-enter v5
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    :try_start_5
    iput-wide v8, v5, LAU;->c:J

    iput-wide v13, v5, LAU;->b:J

    iput-boolean v4, v5, LAU;->a:Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :try_start_6
    monitor-exit v5
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_0

    :cond_8
    iput-wide v2, v1, LCU;->e:J

    return v4

    :catchall_0
    move-exception v0

    :try_start_7
    monitor-exit v5
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    :try_start_8
    throw v0
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_0

    :catchall_1
    move-exception v0

    :try_start_9
    monitor-exit v5
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    :try_start_a
    throw v0
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_0

    :catch_1
    move-exception v0

    move/from16 v16, v4

    :goto_3
    iget-object v2, v1, LCU;->i:LU81;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return v16

    :catchall_2
    move-exception v0

    :try_start_b
    monitor-exit v4
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    throw v0
.end method

.method public final h(Ljava/lang/String;LOs;)LHS;
    .locals 6

    iget-object v0, p0, LCU;->l:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0}, LCU;->g()Z

    move-result v1

    invoke-virtual {p0}, LCU;->i()V

    iget-object v2, p0, LCU;->j:LAU;

    invoke-virtual {v2}, LAU;->a()J

    move-result-wide v2

    iget-wide v4, p0, LCU;->c:J

    cmp-long v4, v2, v4

    if-lez v4, :cond_0

    if-nez v1, :cond_0

    iget-object v1, p0, LCU;->j:LAU;

    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v4, 0x0

    :try_start_1
    iput-boolean v4, v1, LAU;->a:Z

    const-wide/16 v4, -0x1

    iput-wide v4, v1, LAU;->c:J

    iput-wide v4, v1, LAU;->b:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit v1

    invoke-virtual {p0}, LCU;->g()Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :catchall_1
    move-exception p1

    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    throw p1

    :cond_0
    :goto_0
    iget-wide v4, p0, LCU;->c:J

    cmp-long v1, v2, v4

    if-lez v1, :cond_1

    const-wide/16 v1, 0x9

    mul-long/2addr v4, v1

    const-wide/16 v1, 0xa

    div-long/2addr v4, v1

    invoke-virtual {p0, v4, v5}, LCU;->a(J)V

    :cond_1
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    iget-object v0, p0, LCU;->g:LsY;

    invoke-virtual {v0, p2, p1}, LsY;->b(Ljava/lang/Object;Ljava/lang/String;)LHS;

    move-result-object p1

    return-object p1

    :goto_1
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw p1
.end method

.method public final i()V
    .locals 10

    iget-object v0, p0, LCU;->g:LsY;

    invoke-virtual {v0}, LsY;->isExternal()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    iget-object v2, p0, LCU;->f:La02;

    iget-wide v3, p0, LCU;->b:J

    iget-object v5, p0, LCU;->j:LAU;

    invoke-virtual {v5}, LAU;->a()J

    move-result-wide v5

    sub-long/2addr v3, v5

    invoke-virtual {v2}, La02;->a()V

    invoke-virtual {v2}, La02;->a()V

    iget-object v5, v2, La02;->f:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v5}, Ljava/util/concurrent/locks/ReentrantLock;->tryLock()Z

    move-result v6

    if-eqz v6, :cond_2

    :try_start_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v6

    iget-wide v8, v2, La02;->e:J

    sub-long/2addr v6, v8

    sget-wide v8, La02;->i:J

    cmp-long v6, v6, v8

    if-lez v6, :cond_1

    iget-object v6, v2, La02;->a:Landroid/os/StatFs;

    iget-object v7, v2, La02;->b:Ljava/io/File;

    invoke-static {v6, v7}, La02;->b(Landroid/os/StatFs;Ljava/io/File;)Landroid/os/StatFs;

    move-result-object v6

    iput-object v6, v2, La02;->a:Landroid/os/StatFs;

    iget-object v6, v2, La02;->c:Landroid/os/StatFs;

    iget-object v7, v2, La02;->d:Ljava/io/File;

    invoke-static {v6, v7}, La02;->b(Landroid/os/StatFs;Ljava/io/File;)Landroid/os/StatFs;

    move-result-object v6

    iput-object v6, v2, La02;->c:Landroid/os/StatFs;

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v6

    iput-wide v6, v2, La02;->e:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    invoke-virtual {v5}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    goto :goto_1

    :catchall_0
    move-exception v0

    invoke-virtual {v5}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    throw v0

    :cond_2
    :goto_1
    if-ne v0, v1, :cond_3

    iget-object v0, v2, La02;->a:Landroid/os/StatFs;

    goto :goto_2

    :cond_3
    iget-object v0, v2, La02;->c:Landroid/os/StatFs;

    :goto_2
    const-wide/16 v1, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Landroid/os/StatFs;->getBlockSizeLong()J

    move-result-wide v5

    invoke-virtual {v0}, Landroid/os/StatFs;->getAvailableBlocksLong()J

    move-result-wide v7

    mul-long/2addr v7, v5

    goto :goto_3

    :cond_4
    move-wide v7, v1

    :goto_3
    cmp-long v0, v7, v1

    if-lez v0, :cond_6

    cmp-long v0, v7, v3

    if-gez v0, :cond_5

    goto :goto_4

    :cond_5
    iget-wide v0, p0, LCU;->b:J

    iput-wide v0, p0, LCU;->c:J

    return-void

    :cond_6
    :goto_4
    iget-wide v0, p0, LCU;->a:J

    iput-wide v0, p0, LCU;->c:J

    return-void
.end method
