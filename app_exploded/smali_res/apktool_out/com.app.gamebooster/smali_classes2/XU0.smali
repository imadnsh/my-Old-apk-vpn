.class public LXU0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lmm2;


# instance fields
.field public final a:J

.field public b:J

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(J)V
    .locals 4

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    new-instance v0, Ljava/util/LinkedHashMap;

    const/high16 v1, 0x3f400000    # 0.75f

    const/4 v2, 0x1

    const/16 v3, 0x64

    invoke-direct {v0, v3, v1, v2}, Ljava/util/LinkedHashMap;-><init>(IFZ)V

    iput-object v0, p0, LXU0;->c:Ljava/lang/Object;

    .line 17
    iput-wide p1, p0, LXU0;->a:J

    return-void
.end method

.method public constructor <init>(JJLjava/util/Date;)V
    .locals 0

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    iput-wide p1, p0, LXU0;->a:J

    .line 20
    iput-wide p3, p0, LXU0;->b:J

    .line 21
    iput-object p5, p0, LXU0;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, LXU0;->c:Ljava/lang/Object;

    .line 3
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/core/anr/f;

    if-eqz v0, :cond_0

    .line 4
    iget-object v1, p0, LXU0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 5
    :cond_1
    iget-object p1, p0, LXU0;->c:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    invoke-static {p1}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 6
    iget-object p1, p0, LXU0;->c:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_2

    .line 7
    iget-object p1, p0, LXU0;->c:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/android/core/anr/f;

    iget-wide v0, p1, Lio/sentry/android/core/anr/f;->b:J

    iput-wide v0, p0, LXU0;->a:J

    .line 8
    iget-object p1, p0, LXU0;->c:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    const/4 v0, 0x1

    .line 9
    invoke-static {v0, p1}, Lvk;->g(ILjava/util/ArrayList;)Ljava/lang/Object;

    move-result-object p1

    .line 10
    check-cast p1, Lio/sentry/android/core/anr/f;

    iget-wide v0, p1, Lio/sentry/android/core/anr/f;->b:J

    const-wide/16 v2, 0x2710

    add-long/2addr v0, v2

    iput-wide v0, p0, LXU0;->b:J

    return-void

    :cond_2
    const-wide/16 v0, 0x0

    .line 11
    iput-wide v0, p0, LXU0;->a:J

    .line 12
    iput-wide v0, p0, LXU0;->b:J

    return-void
.end method

.method public constructor <init>(Lom2;J)V
    .locals 4

    sget-object v0, LaH1;->a:LaH1;

    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 23
    iput-object p1, p0, LXU0;->c:Ljava/lang/Object;

    .line 24
    invoke-interface {p1}, Lom2;->i()I

    move-result v0

    invoke-interface {p1}, Lom2;->k()I

    move-result p1

    add-int/2addr p1, v0

    int-to-long v0, p1

    const-wide/32 v2, 0xf4240

    mul-long/2addr v0, v2

    iput-wide v0, p0, LXU0;->a:J

    mul-long/2addr p2, v2

    .line 25
    iput-wide p2, p0, LXU0;->b:J

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public b(Lpd;Lpd;Lpd;)J
    .locals 0

    const-wide p1, 0x7fffffffffffffffL

    return-wide p1
.end method

.method public declared-synchronized c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LXU0;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LWU0;

    if-eqz p1, :cond_0

    iget-object p1, p1, LWU0;->a:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    const/4 p1, 0x0

    :goto_0
    monitor-exit p0

    return-object p1

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public d(Ljava/lang/Object;)I
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public e(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    return-void
.end method

.method public declared-synchronized f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    monitor-enter p0

    :try_start_0
    invoke-virtual {p0, p2}, LXU0;->d(Ljava/lang/Object;)I

    move-result v0

    int-to-long v1, v0

    iget-wide v3, p0, LXU0;->a:J

    cmp-long v3, v1, v3

    const/4 v4, 0x0

    if-ltz v3, :cond_0

    invoke-virtual {p0, p1, p2}, LXU0;->e(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v4

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    if-eqz p2, :cond_1

    :try_start_1
    iget-wide v5, p0, LXU0;->b:J

    add-long/2addr v5, v1

    iput-wide v5, p0, LXU0;->b:J

    :cond_1
    iget-object v1, p0, LXU0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashMap;

    if-nez p2, :cond_2

    move-object v2, v4

    goto :goto_0

    :cond_2
    new-instance v2, LWU0;

    invoke-direct {v2, p2, v0}, LWU0;-><init>(Ljava/lang/Object;I)V

    :goto_0
    invoke-interface {v1, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LWU0;

    if-eqz v0, :cond_3

    iget-wide v1, p0, LXU0;->b:J

    iget v3, v0, LWU0;->b:I

    int-to-long v5, v3

    sub-long/2addr v1, v5

    iput-wide v1, p0, LXU0;->b:J

    iget-object v1, v0, LWU0;->a:Ljava/lang/Object;

    invoke-virtual {v1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_3

    iget-object p2, v0, LWU0;->a:Ljava/lang/Object;

    invoke-virtual {p0, p1, p2}, LXU0;->e(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_3
    iget-wide p1, p0, LXU0;->a:J

    invoke-virtual {p0, p1, p2}, LXU0;->j(J)V

    if-eqz v0, :cond_4

    iget-object v4, v0, LWU0;->a:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_4
    monitor-exit p0

    return-object v4

    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public g(J)J
    .locals 5

    iget-wide v0, p0, LXU0;->b:J

    add-long/2addr p1, v0

    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-gtz v2, :cond_0

    return-wide v0

    :cond_0
    iget-wide v0, p0, LXU0;->a:J

    div-long v2, p1, v0

    sget-object v4, LaH1;->a:LaH1;

    mul-long/2addr v2, v0

    sub-long/2addr p1, v2

    return-wide p1
.end method

.method public h(JLpd;Lpd;Lpd;)Lpd;
    .locals 10

    iget-wide v0, p0, LXU0;->b:J

    add-long/2addr p1, v0

    iget-wide v2, p0, LXU0;->a:J

    cmp-long p1, p1, v2

    if-lez p1, :cond_0

    iget-object p1, p0, LXU0;->c:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, Lom2;

    sub-long v5, v2, v0

    move-object v7, p3

    move-object v9, p4

    move-object v8, p5

    invoke-interface/range {v4 .. v9}, Lmm2;->q(JLpd;Lpd;Lpd;)Lpd;

    move-result-object p1

    return-object p1

    :cond_0
    move-object v9, p4

    return-object v9
.end method

.method public declared-synchronized j(J)V
    .locals 7

    monitor-enter p0

    :goto_0
    :try_start_0
    iget-wide v0, p0, LXU0;->b:J

    cmp-long v0, v0, p1

    if-lez v0, :cond_0

    iget-object v0, p0, LXU0;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LWU0;

    iget-wide v3, p0, LXU0;->b:J

    iget v5, v2, LWU0;->b:I

    int-to-long v5, v5

    sub-long/2addr v3, v5

    iput-wide v3, p0, LXU0;->b:J

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    iget-object v0, v2, LWU0;->a:Ljava/lang/Object;

    invoke-virtual {p0, v1, v0}, LXU0;->e(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public q(JLpd;Lpd;Lpd;)Lpd;
    .locals 10

    iget-object v0, p0, LXU0;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lom2;

    invoke-virtual {p0, p1, p2}, LXU0;->g(J)J

    move-result-wide v2

    move-object v4, p0

    move-wide v5, p1

    move-object v7, p3

    move-object v9, p4

    move-object v8, p5

    invoke-virtual/range {v4 .. v9}, LXU0;->h(JLpd;Lpd;Lpd;)Lpd;

    move-result-object v6

    move-object v4, v7

    move-object v5, v9

    invoke-interface/range {v1 .. v6}, Lmm2;->q(JLpd;Lpd;Lpd;)Lpd;

    move-result-object p1

    return-object p1
.end method

.method public t(JLpd;Lpd;Lpd;)Lpd;
    .locals 10

    iget-object v0, p0, LXU0;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lom2;

    invoke-virtual {p0, p1, p2}, LXU0;->g(J)J

    move-result-wide v2

    move-object v4, p0

    move-wide v5, p1

    move-object v7, p3

    move-object v9, p4

    move-object v8, p5

    invoke-virtual/range {v4 .. v9}, LXU0;->h(JLpd;Lpd;Lpd;)Lpd;

    move-result-object v6

    move-object v4, v7

    move-object v5, v9

    invoke-interface/range {v1 .. v6}, Lmm2;->t(JLpd;Lpd;Lpd;)Lpd;

    move-result-object p1

    return-object p1
.end method
