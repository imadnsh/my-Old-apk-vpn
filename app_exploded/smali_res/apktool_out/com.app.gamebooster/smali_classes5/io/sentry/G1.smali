.class public final Lio/sentry/G1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/f0;


# instance fields
.field public a:Lio/sentry/r0;

.field public final b:Ljava/lang/ref/WeakReference;

.field public c:Lio/sentry/protocol/I;

.field public d:Ljava/lang/String;

.field public e:Lio/sentry/protocol/r;

.field public f:Ljava/util/ArrayList;

.field public volatile g:Ljava/lang/Object;

.field public final h:Ljava/util/concurrent/ConcurrentHashMap;

.field public final i:Ljava/util/concurrent/ConcurrentHashMap;

.field public final j:Ljava/util/concurrent/ConcurrentHashMap;

.field public final k:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public volatile l:Lio/sentry/U2;

.field public volatile m:Lio/sentry/f3;

.field public final n:Lio/sentry/util/a;

.field public final o:Lio/sentry/util/a;

.field public final p:Lio/sentry/util/a;

.field public final q:Lio/sentry/protocol/e;

.field public final r:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public s:LyQ;

.field public t:Lio/sentry/protocol/w;

.field public u:Lio/sentry/k0;

.field public final v:Ljava/util/Map;

.field public final w:Lio/sentry/featureflags/c;


# direct methods
.method public constructor <init>(Lio/sentry/G1;)V
    .locals 6

    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 32
    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lio/sentry/G1;->b:Ljava/lang/ref/WeakReference;

    .line 33
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/G1;->f:Ljava/util/ArrayList;

    .line 34
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/G1;->h:Ljava/util/concurrent/ConcurrentHashMap;

    .line 35
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/G1;->i:Ljava/util/concurrent/ConcurrentHashMap;

    .line 36
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/G1;->j:Ljava/util/concurrent/ConcurrentHashMap;

    .line 37
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/G1;->k:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 38
    new-instance v0, Lio/sentry/util/a;

    .line 39
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 40
    iput-object v0, p0, Lio/sentry/G1;->n:Lio/sentry/util/a;

    .line 41
    new-instance v0, Lio/sentry/util/a;

    .line 42
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 43
    iput-object v0, p0, Lio/sentry/G1;->o:Lio/sentry/util/a;

    .line 44
    new-instance v0, Lio/sentry/util/a;

    .line 45
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 46
    iput-object v0, p0, Lio/sentry/G1;->p:Lio/sentry/util/a;

    .line 47
    new-instance v0, Lio/sentry/protocol/e;

    invoke-direct {v0}, Lio/sentry/protocol/e;-><init>()V

    iput-object v0, p0, Lio/sentry/G1;->q:Lio/sentry/protocol/e;

    .line 48
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/G1;->r:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 49
    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    iput-object v0, p0, Lio/sentry/G1;->t:Lio/sentry/protocol/w;

    .line 50
    sget-object v0, Lio/sentry/f1;->a:Lio/sentry/f1;

    iput-object v0, p0, Lio/sentry/G1;->u:Lio/sentry/k0;

    .line 51
    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    .line 52
    invoke-static {v0}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/G1;->v:Ljava/util/Map;

    .line 53
    iget-object v0, p1, Lio/sentry/G1;->a:Lio/sentry/r0;

    iput-object v0, p0, Lio/sentry/G1;->a:Lio/sentry/r0;

    .line 54
    iget-object v0, p1, Lio/sentry/G1;->b:Ljava/lang/ref/WeakReference;

    iput-object v0, p0, Lio/sentry/G1;->b:Ljava/lang/ref/WeakReference;

    .line 55
    iget-object v0, p1, Lio/sentry/G1;->m:Lio/sentry/f3;

    iput-object v0, p0, Lio/sentry/G1;->m:Lio/sentry/f3;

    .line 56
    iget-object v0, p1, Lio/sentry/G1;->l:Lio/sentry/U2;

    iput-object v0, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    .line 57
    iget-object v0, p1, Lio/sentry/G1;->u:Lio/sentry/k0;

    iput-object v0, p0, Lio/sentry/G1;->u:Lio/sentry/k0;

    .line 58
    iget-object v0, p1, Lio/sentry/G1;->c:Lio/sentry/protocol/I;

    if-eqz v0, :cond_0

    .line 59
    new-instance v2, Lio/sentry/protocol/I;

    .line 60
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 61
    iget-object v3, v0, Lio/sentry/protocol/I;->a:Ljava/lang/String;

    iput-object v3, v2, Lio/sentry/protocol/I;->a:Ljava/lang/String;

    .line 62
    iget-object v3, v0, Lio/sentry/protocol/I;->c:Ljava/lang/String;

    iput-object v3, v2, Lio/sentry/protocol/I;->c:Ljava/lang/String;

    .line 63
    iget-object v3, v0, Lio/sentry/protocol/I;->b:Ljava/lang/String;

    iput-object v3, v2, Lio/sentry/protocol/I;->b:Ljava/lang/String;

    .line 64
    iget-object v3, v0, Lio/sentry/protocol/I;->d:Ljava/lang/String;

    iput-object v3, v2, Lio/sentry/protocol/I;->d:Ljava/lang/String;

    .line 65
    iget-object v3, v0, Lio/sentry/protocol/I;->e:Ljava/lang/String;

    iput-object v3, v2, Lio/sentry/protocol/I;->e:Ljava/lang/String;

    .line 66
    iget-object v3, v0, Lio/sentry/protocol/I;->f:Lio/sentry/protocol/l;

    iput-object v3, v2, Lio/sentry/protocol/I;->f:Lio/sentry/protocol/l;

    .line 67
    iget-object v3, v0, Lio/sentry/protocol/I;->g:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v3}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v3

    iput-object v3, v2, Lio/sentry/protocol/I;->g:Ljava/util/concurrent/ConcurrentHashMap;

    .line 68
    iget-object v0, v0, Lio/sentry/protocol/I;->h:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v0}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v0

    iput-object v0, v2, Lio/sentry/protocol/I;->h:Ljava/util/concurrent/ConcurrentHashMap;

    goto :goto_0

    :cond_0
    move-object v2, v1

    .line 69
    :goto_0
    iput-object v2, p0, Lio/sentry/G1;->c:Lio/sentry/protocol/I;

    .line 70
    iget-object v0, p1, Lio/sentry/G1;->d:Ljava/lang/String;

    iput-object v0, p0, Lio/sentry/G1;->d:Ljava/lang/String;

    .line 71
    iget-object v0, p1, Lio/sentry/G1;->t:Lio/sentry/protocol/w;

    iput-object v0, p0, Lio/sentry/G1;->t:Lio/sentry/protocol/w;

    .line 72
    iget-object v0, p1, Lio/sentry/G1;->e:Lio/sentry/protocol/r;

    if-eqz v0, :cond_1

    .line 73
    new-instance v1, Lio/sentry/protocol/r;

    .line 74
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 75
    iget-object v2, v0, Lio/sentry/protocol/r;->a:Ljava/lang/String;

    iput-object v2, v1, Lio/sentry/protocol/r;->a:Ljava/lang/String;

    .line 76
    iget-object v2, v0, Lio/sentry/protocol/r;->e:Ljava/lang/String;

    iput-object v2, v1, Lio/sentry/protocol/r;->e:Ljava/lang/String;

    .line 77
    iget-object v2, v0, Lio/sentry/protocol/r;->b:Ljava/lang/String;

    iput-object v2, v1, Lio/sentry/protocol/r;->b:Ljava/lang/String;

    .line 78
    iget-object v2, v0, Lio/sentry/protocol/r;->c:Ljava/lang/String;

    iput-object v2, v1, Lio/sentry/protocol/r;->c:Ljava/lang/String;

    .line 79
    iget-object v2, v0, Lio/sentry/protocol/r;->f:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v2}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v2

    iput-object v2, v1, Lio/sentry/protocol/r;->f:Ljava/util/concurrent/ConcurrentHashMap;

    .line 80
    iget-object v2, v0, Lio/sentry/protocol/r;->g:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v2}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v2

    iput-object v2, v1, Lio/sentry/protocol/r;->g:Ljava/util/concurrent/ConcurrentHashMap;

    .line 81
    iget-object v2, v0, Lio/sentry/protocol/r;->i:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v2}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v2

    iput-object v2, v1, Lio/sentry/protocol/r;->i:Ljava/util/concurrent/ConcurrentHashMap;

    .line 82
    iget-object v2, v0, Lio/sentry/protocol/r;->l:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v2}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v2

    iput-object v2, v1, Lio/sentry/protocol/r;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 83
    iget-object v2, v0, Lio/sentry/protocol/r;->d:Ljava/lang/Object;

    iput-object v2, v1, Lio/sentry/protocol/r;->d:Ljava/lang/Object;

    .line 84
    iget-object v2, v0, Lio/sentry/protocol/r;->j:Ljava/lang/String;

    iput-object v2, v1, Lio/sentry/protocol/r;->j:Ljava/lang/String;

    .line 85
    iget-object v2, v0, Lio/sentry/protocol/r;->h:Ljava/lang/Long;

    iput-object v2, v1, Lio/sentry/protocol/r;->h:Ljava/lang/Long;

    .line 86
    iget-object v0, v0, Lio/sentry/protocol/r;->k:Ljava/lang/String;

    iput-object v0, v1, Lio/sentry/protocol/r;->k:Ljava/lang/String;

    .line 87
    :cond_1
    iput-object v1, p0, Lio/sentry/G1;->e:Lio/sentry/protocol/r;

    .line 88
    new-instance v0, Ljava/util/ArrayList;

    iget-object v1, p1, Lio/sentry/G1;->f:Ljava/util/ArrayList;

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lio/sentry/G1;->f:Ljava/util/ArrayList;

    .line 89
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    iget-object v1, p1, Lio/sentry/G1;->k:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lio/sentry/G1;->k:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 90
    iget-object v0, p1, Lio/sentry/G1;->g:Ljava/lang/Object;

    const/4 v1, 0x0

    new-array v2, v1, [Lio/sentry/g;

    invoke-interface {v0, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/sentry/g;

    .line 91
    iget-object v2, p1, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v2}, Lio/sentry/U2;->getMaxBreadcrumbs()I

    move-result v2

    invoke-static {v2}, Lio/sentry/G1;->b(I)Ljava/util/Queue;

    move-result-object v2

    .line 92
    array-length v3, v0

    :goto_1
    if-ge v1, v3, :cond_2

    aget-object v4, v0, v1

    .line 93
    new-instance v5, Lio/sentry/g;

    invoke-direct {v5, v4}, Lio/sentry/g;-><init>(Lio/sentry/g;)V

    .line 94
    invoke-interface {v2, v5}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    .line 95
    :cond_2
    iput-object v2, p0, Lio/sentry/G1;->g:Ljava/lang/Object;

    .line 96
    iget-object v0, p1, Lio/sentry/G1;->h:Ljava/util/concurrent/ConcurrentHashMap;

    .line 97
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 98
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    if-eqz v2, :cond_3

    .line 99
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v1, v3, v2}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    .line 100
    :cond_4
    iput-object v1, p0, Lio/sentry/G1;->h:Ljava/util/concurrent/ConcurrentHashMap;

    .line 101
    iget-object v0, p1, Lio/sentry/G1;->i:Ljava/util/concurrent/ConcurrentHashMap;

    .line 102
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 103
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_5
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    if-eqz v2, :cond_5

    .line 104
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/U1;

    invoke-virtual {v1, v3, v2}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    .line 105
    :cond_6
    iput-object v1, p0, Lio/sentry/G1;->i:Ljava/util/concurrent/ConcurrentHashMap;

    .line 106
    iget-object v0, p1, Lio/sentry/G1;->j:Ljava/util/concurrent/ConcurrentHashMap;

    .line 107
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 108
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_7
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    if-eqz v2, :cond_7

    .line 109
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1, v3, v2}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    .line 110
    :cond_8
    iput-object v1, p0, Lio/sentry/G1;->j:Ljava/util/concurrent/ConcurrentHashMap;

    .line 111
    new-instance v0, Lio/sentry/protocol/e;

    iget-object v1, p1, Lio/sentry/G1;->q:Lio/sentry/protocol/e;

    invoke-direct {v0, v1}, Lio/sentry/protocol/e;-><init>(Lio/sentry/protocol/e;)V

    iput-object v0, p0, Lio/sentry/G1;->q:Lio/sentry/protocol/e;

    .line 112
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    iget-object v1, p1, Lio/sentry/G1;->r:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lio/sentry/G1;->r:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 113
    iget-object v0, p1, Lio/sentry/G1;->w:Lio/sentry/featureflags/c;

    invoke-interface {v0}, Lio/sentry/featureflags/c;->clone()Lio/sentry/featureflags/c;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/G1;->w:Lio/sentry/featureflags/c;

    .line 114
    new-instance v0, LyQ;

    iget-object p1, p1, Lio/sentry/G1;->s:LyQ;

    invoke-direct {v0, p1}, LyQ;-><init>(LyQ;)V

    iput-object v0, p0, Lio/sentry/G1;->s:LyQ;

    return-void
.end method

.method public constructor <init>(Lio/sentry/U2;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lio/sentry/G1;->b:Ljava/lang/ref/WeakReference;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/G1;->f:Ljava/util/ArrayList;

    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/G1;->h:Ljava/util/concurrent/ConcurrentHashMap;

    .line 5
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/G1;->i:Ljava/util/concurrent/ConcurrentHashMap;

    .line 6
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/G1;->j:Ljava/util/concurrent/ConcurrentHashMap;

    .line 7
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/G1;->k:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 8
    new-instance v0, Lio/sentry/util/a;

    .line 9
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object v0, p0, Lio/sentry/G1;->n:Lio/sentry/util/a;

    .line 11
    new-instance v0, Lio/sentry/util/a;

    .line 12
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    iput-object v0, p0, Lio/sentry/G1;->o:Lio/sentry/util/a;

    .line 14
    new-instance v0, Lio/sentry/util/a;

    .line 15
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 16
    iput-object v0, p0, Lio/sentry/G1;->p:Lio/sentry/util/a;

    .line 17
    new-instance v0, Lio/sentry/protocol/e;

    invoke-direct {v0}, Lio/sentry/protocol/e;-><init>()V

    iput-object v0, p0, Lio/sentry/G1;->q:Lio/sentry/protocol/e;

    .line 18
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/G1;->r:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 19
    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    iput-object v0, p0, Lio/sentry/G1;->t:Lio/sentry/protocol/w;

    .line 20
    sget-object v0, Lio/sentry/f1;->a:Lio/sentry/f1;

    iput-object v0, p0, Lio/sentry/G1;->u:Lio/sentry/k0;

    .line 21
    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    .line 22
    invoke-static {v0}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/G1;->v:Ljava/util/Map;

    .line 23
    const-string v0, "SentryOptions is required."

    invoke-static {p1, v0}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    .line 24
    iget-object v0, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getMaxBreadcrumbs()I

    move-result v0

    invoke-static {v0}, Lio/sentry/G1;->b(I)Ljava/util/Queue;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/G1;->g:Ljava/lang/Object;

    .line 25
    invoke-virtual {p1}, Lio/sentry/U2;->getMaxFeatureFlags()I

    move-result p1

    if-lez p1, :cond_0

    .line 26
    new-instance v0, Lio/sentry/featureflags/b;

    .line 27
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v0, p1, v1}, Lio/sentry/featureflags/b;-><init>(ILjava/util/List;)V

    goto :goto_0

    .line 28
    :cond_0
    sget-object v0, Lio/sentry/featureflags/d;->a:Lio/sentry/featureflags/d;

    .line 29
    :goto_0
    iput-object v0, p0, Lio/sentry/G1;->w:Lio/sentry/featureflags/c;

    .line 30
    new-instance p1, LyQ;

    const/4 v0, 0x6

    invoke-direct {p1, v0}, LyQ;-><init>(I)V

    iput-object p1, p0, Lio/sentry/G1;->s:LyQ;

    return-void
.end method

.method public static b(I)Ljava/util/Queue;
    .locals 1

    if-lez p0, :cond_0

    new-instance v0, Lio/sentry/j;

    invoke-direct {v0, p0}, Lio/sentry/j;-><init>(I)V

    new-instance p0, Lio/sentry/m3;

    invoke-direct {p0, v0}, Lio/sentry/m3;-><init>(Lio/sentry/j;)V

    return-object p0

    :cond_0
    new-instance p0, Lio/sentry/B;

    invoke-direct {p0}, Lio/sentry/B;-><init>()V

    return-object p0
.end method


# virtual methods
.method public final A(Lio/sentry/r0;)V
    .locals 4

    iget-object v0, p0, Lio/sentry/G1;->o:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iput-object p1, p0, Lio/sentry/G1;->a:Lio/sentry/r0;

    iget-object v1, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v1}, Lio/sentry/U2;->getScopeObservers()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/g0;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lio/sentry/r0;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, Lio/sentry/g0;->l(Ljava/lang/String;)V

    invoke-interface {p1}, Lio/sentry/p0;->t()Lio/sentry/h3;

    move-result-object v3

    invoke-interface {v2, v3, p0}, Lio/sentry/g0;->c(Lio/sentry/h3;Lio/sentry/G1;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    const/4 v3, 0x0

    invoke-interface {v2, v3}, Lio/sentry/g0;->l(Ljava/lang/String;)V

    invoke-interface {v2, v3, p0}, Lio/sentry/g0;->c(Lio/sentry/h3;Lio/sentry/G1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :goto_1
    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p1
.end method

.method public final B()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->f:Ljava/util/ArrayList;

    return-object v0
.end method

.method public final C()Lio/sentry/protocol/I;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->c:Lio/sentry/protocol/I;

    return-object v0
.end method

.method public final D()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->a:Lio/sentry/r0;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lio/sentry/r0;->getName()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final E()V
    .locals 3

    iget-object v0, p0, Lio/sentry/G1;->o:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    const/4 v1, 0x0

    :try_start_0
    iput-object v1, p0, Lio/sentry/G1;->a:Lio/sentry/r0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    iget-object v0, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getScopeObservers()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/g0;

    invoke-interface {v2, v1}, Lio/sentry/g0;->l(Ljava/lang/String;)V

    invoke-interface {v2, v1, p0}, Lio/sentry/g0;->c(Lio/sentry/h3;Lio/sentry/G1;)V

    goto :goto_0

    :cond_0
    return-void

    :catchall_0
    move-exception v1

    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_1
    throw v1
.end method

.method public final F(Ljava/lang/String;)V
    .locals 1

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lio/sentry/G1;->i:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final G()Lio/sentry/featureflags/c;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->w:Lio/sentry/featureflags/c;

    return-object v0
.end method

.method public final H(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->q:Lio/sentry/protocol/e;

    invoke-virtual {v0, p1}, Lio/sentry/protocol/e;->n(Ljava/lang/String;)Ljava/lang/Object;

    return-void
.end method

.method public final I()Lio/sentry/f3;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->m:Lio/sentry/f3;

    return-object v0
.end method

.method public final J()Lio/sentry/t2;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final K(LyQ;)V
    .locals 4

    iput-object p1, p0, Lio/sentry/G1;->s:LyQ;

    new-instance v0, Lio/sentry/h3;

    iget-object v1, p1, LyQ;->b:Ljava/lang/Object;

    check-cast v1, Lio/sentry/protocol/w;

    iget-object p1, p1, LyQ;->c:Ljava/lang/Object;

    check-cast p1, Lio/sentry/j3;

    const-string v2, "default"

    const/4 v3, 0x0

    invoke-direct {v0, v1, p1, v2, v3}, Lio/sentry/h3;-><init>(Lio/sentry/protocol/w;Lio/sentry/j3;Ljava/lang/String;Lio/sentry/j3;)V

    const-string p1, "auto"

    iput-object p1, v0, Lio/sentry/h3;->i:Ljava/lang/String;

    iget-object p1, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {p1}, Lio/sentry/U2;->getScopeObservers()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/g0;

    invoke-interface {v1, v0, p0}, Lio/sentry/g0;->c(Lio/sentry/h3;Lio/sentry/G1;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final L()LyQ;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->s:LyQ;

    return-object v0
.end method

.method public final M(Ljava/lang/String;)V
    .locals 4

    iput-object p1, p0, Lio/sentry/G1;->d:Ljava/lang/String;

    iget-object v0, p0, Lio/sentry/G1;->q:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->e()Lio/sentry/protocol/a;

    move-result-object v1

    if-nez v1, :cond_0

    new-instance v1, Lio/sentry/protocol/a;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v0, v1}, Lio/sentry/protocol/e;->o(Lio/sentry/protocol/a;)V

    :cond_0
    if-nez p1, :cond_1

    const/4 p1, 0x0

    iput-object p1, v1, Lio/sentry/protocol/a;->i:Ljava/util/List;

    goto :goto_0

    :cond_1
    new-instance v2, Ljava/util/ArrayList;

    const/4 v3, 0x1

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iput-object v2, v1, Lio/sentry/protocol/a;->i:Ljava/util/List;

    :goto_0
    iget-object p1, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {p1}, Lio/sentry/U2;->getScopeObservers()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/g0;

    invoke-interface {v1, v0}, Lio/sentry/g0;->d(Lio/sentry/protocol/e;)V

    goto :goto_1

    :cond_2
    return-void
.end method

.method public final N()Lio/sentry/k0;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->u:Lio/sentry/k0;

    return-object v0
.end method

.method public final O(Lio/sentry/W1;)V
    .locals 3

    iget-object p1, p1, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/U1;

    iget-object v1, p0, Lio/sentry/G1;->i:Ljava/util/concurrent/ConcurrentHashMap;

    iget-object v2, v0, Lio/sentry/U1;->a:Ljava/lang/String;

    invoke-virtual {v1, v2, v0}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final P(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->q:Lio/sentry/protocol/e;

    invoke-virtual {v0, p1, p2}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    iget-object p1, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {p1}, Lio/sentry/U2;->getScopeObservers()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lio/sentry/g0;

    iget-object v0, p0, Lio/sentry/G1;->q:Lio/sentry/protocol/e;

    invoke-interface {p2, v0}, Lio/sentry/g0;->d(Lio/sentry/protocol/e;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final Q()Ljava/util/List;
    .locals 2

    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    iget-object v1, p0, Lio/sentry/G1;->r:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    return-object v0
.end method

.method public final R(Lio/sentry/k2;)V
    .locals 3

    iget-object v0, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->isTracingEnabled()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Lio/sentry/Y1;->a()Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/G1;->v:Ljava/util/Map;

    invoke-virtual {p1}, Lio/sentry/Y1;->a()Ljava/lang/Throwable;

    move-result-object v1

    const-string v2, "throwable cannot be null"

    invoke-static {v1, v2}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v2

    if-eq v2, v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    goto :goto_0

    :cond_0
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/util/j;

    if-eqz v0, :cond_2

    iget-object v1, v0, Lio/sentry/util/j;->a:Ljava/lang/ref/WeakReference;

    iget-object v2, p1, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    invoke-virtual {v2}, Lio/sentry/protocol/e;->j()Lio/sentry/h3;

    move-result-object v2

    if-nez v2, :cond_1

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/p0;

    if-eqz v1, :cond_1

    iget-object v2, p1, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    invoke-interface {v1}, Lio/sentry/p0;->t()Lio/sentry/h3;

    move-result-object v1

    invoke-virtual {v2, v1}, Lio/sentry/protocol/e;->x(Lio/sentry/h3;)V

    :cond_1
    iget-object v0, v0, Lio/sentry/util/j;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, p1, Lio/sentry/k2;->v:Ljava/lang/String;

    if-nez v1, :cond_2

    if-eqz v0, :cond_2

    iput-object v0, p1, Lio/sentry/k2;->v:Ljava/lang/String;

    :cond_2
    return-void
.end method

.method public final S()V
    .locals 2

    iget-object v0, p0, Lio/sentry/G1;->n:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    const/4 v1, 0x0

    :try_start_0
    iput-object v1, p0, Lio/sentry/G1;->m:Lio/sentry/f3;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :catchall_0
    move-exception v1

    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw v1
.end method

.method public final T(Lio/sentry/D1;)LyQ;
    .locals 2

    iget-object v0, p0, Lio/sentry/G1;->p:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v1, p0, Lio/sentry/G1;->s:LyQ;

    invoke-interface {p1, v1}, Lio/sentry/D1;->b(LyQ;)V

    new-instance p1, LyQ;

    iget-object v1, p0, Lio/sentry/G1;->s:LyQ;

    invoke-direct {p1, v1}, LyQ;-><init>(LyQ;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-object p1

    :catchall_0
    move-exception p1

    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw p1
.end method

.method public final U(Lio/sentry/F1;)V
    .locals 2

    iget-object v0, p0, Lio/sentry/G1;->o:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v1, p0, Lio/sentry/G1;->a:Lio/sentry/r0;

    invoke-interface {p1, v1}, Lio/sentry/F1;->f(Lio/sentry/r0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw p1
.end method

.method public final V(Lio/sentry/protocol/w;)V
    .locals 0

    return-void
.end method

.method public final W()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->k:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-static {v0}, Lio/sentry/util/b;->z(Ljava/util/concurrent/CopyOnWriteArrayList;)Ljava/util/concurrent/CopyOnWriteArrayList;

    move-result-object v0

    return-object v0
.end method

.method public final a()Lio/sentry/protocol/r;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->e:Lio/sentry/protocol/r;

    return-object v0
.end method

.method public final c()Lio/sentry/p0;
    .locals 2

    iget-object v0, p0, Lio/sentry/G1;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/p0;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/G1;->a:Lio/sentry/r0;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Lio/sentry/r0;->p()Lio/sentry/p0;

    move-result-object v1

    if-eqz v1, :cond_1

    return-object v1

    :cond_1
    return-object v0
.end method

.method public final clear()V
    .locals 3

    const/4 v0, 0x0

    iput-object v0, p0, Lio/sentry/G1;->c:Lio/sentry/protocol/I;

    iput-object v0, p0, Lio/sentry/G1;->e:Lio/sentry/protocol/r;

    iput-object v0, p0, Lio/sentry/G1;->d:Ljava/lang/String;

    iget-object v0, p0, Lio/sentry/G1;->f:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {p0}, Lio/sentry/G1;->x()V

    iget-object v0, p0, Lio/sentry/G1;->h:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    iget-object v0, p0, Lio/sentry/G1;->i:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    iget-object v0, p0, Lio/sentry/G1;->j:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    iget-object v0, p0, Lio/sentry/G1;->q:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->a()V

    iget-object v0, p0, Lio/sentry/G1;->k:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->clear()V

    invoke-virtual {p0}, Lio/sentry/G1;->E()V

    iget-object v0, p0, Lio/sentry/G1;->r:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->clear()V

    iget-object v0, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getScopeObservers()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/g0;

    invoke-interface {v1}, Lio/sentry/g0;->h()V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lio/sentry/G1;->w:Lio/sentry/featureflags/c;

    invoke-interface {v0}, Lio/sentry/featureflags/c;->clear()V

    iget-object v0, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getScopeObservers()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/g0;

    iget-object v2, p0, Lio/sentry/G1;->q:Lio/sentry/protocol/e;

    invoke-interface {v1, v2}, Lio/sentry/g0;->d(Lio/sentry/protocol/e;)V

    goto :goto_1

    :cond_1
    return-void
.end method

.method public final clone()Lio/sentry/f0;
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/G1;

    invoke-direct {v0, p0}, Lio/sentry/G1;-><init>(Lio/sentry/G1;)V

    return-object v0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 1

    .line 2
    new-instance v0, Lio/sentry/G1;

    invoke-direct {v0, p0}, Lio/sentry/G1;-><init>(Lio/sentry/G1;)V

    return-object v0
.end method

.method public final e(Lio/sentry/g;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lio/sentry/G1;->h(Lio/sentry/g;Lio/sentry/L;)V

    return-void
.end method

.method public final g(Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->w:Lio/sentry/featureflags/c;

    invoke-interface {v0, p1, p2}, Lio/sentry/featureflags/c;->p(Ljava/lang/String;Ljava/lang/Boolean;)V

    return-void
.end method

.method public final getAttributes()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->i:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v0}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v0

    return-object v0
.end method

.method public final getExtras()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->j:Ljava/util/concurrent/ConcurrentHashMap;

    return-object v0
.end method

.method public final getFeatureFlags()Lio/sentry/protocol/j;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->w:Lio/sentry/featureflags/c;

    invoke-interface {v0}, Lio/sentry/featureflags/c;->getFeatureFlags()Lio/sentry/protocol/j;

    move-result-object v0

    return-object v0
.end method

.method public final getScreen()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->d:Ljava/lang/String;

    return-object v0
.end method

.method public final h(Lio/sentry/g;Lio/sentry/L;)V
    .locals 3

    if-eqz p1, :cond_6

    iget-object v0, p0, Lio/sentry/G1;->g:Ljava/lang/Object;

    instance-of v0, v0, Lio/sentry/B;

    if-eqz v0, :cond_0

    goto/16 :goto_4

    :cond_0
    invoke-static {}, Lio/sentry/util/n;->b()Z

    move-result v0

    if-eqz v0, :cond_1

    goto/16 :goto_4

    :cond_1
    iget-object v0, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getBeforeBreadcrumb()Lio/sentry/F2;

    move-result-object v0

    if-eqz v0, :cond_4

    if-nez p2, :cond_2

    new-instance p2, Lio/sentry/L;

    invoke-direct {p2}, Lio/sentry/L;-><init>()V

    :cond_2
    :try_start_0
    invoke-static {}, Lio/sentry/util/n;->a()Lio/sentry/util/m;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-interface {v0, p1, p2}, Lio/sentry/F2;->a(Lio/sentry/g;Lio/sentry/L;)Lio/sentry/g;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v1, :cond_4

    :try_start_2
    invoke-virtual {v1}, Lio/sentry/util/m;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p2

    goto :goto_1

    :catchall_1
    move-exception p2

    if-eqz v1, :cond_3

    :try_start_3
    invoke-virtual {v1}, Lio/sentry/util/m;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_0

    :catchall_2
    move-exception v0

    :try_start_4
    invoke-virtual {p2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_3
    :goto_0
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_1
    iget-object v0, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v2, "The BeforeBreadcrumbCallback callback threw an exception. Exception details will be added to the breadcrumb."

    invoke-interface {v0, v1, v2, p2}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_4

    const-string v0, "sentry:message"

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2, v0}, Lio/sentry/g;->d(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_4
    :goto_2
    if-eqz p1, :cond_5

    iget-object p2, p0, Lio/sentry/G1;->g:Ljava/lang/Object;

    invoke-interface {p2, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    iget-object p2, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {p2}, Lio/sentry/U2;->getScopeObservers()Ljava/util/List;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/g0;

    invoke-interface {v0, p1}, Lio/sentry/g0;->e(Lio/sentry/g;)V

    iget-object v1, p0, Lio/sentry/G1;->g:Ljava/lang/Object;

    invoke-interface {v0, v1}, Lio/sentry/g0;->a(Ljava/util/Collection;)V

    goto :goto_3

    :cond_5
    iget-object p1, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    const-string v1, "Breadcrumb was dropped by beforeBreadcrumb"

    invoke-interface {p1, p2, v1, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_6
    :goto_4
    return-void
.end method

.method public final i(Ljava/util/List;)V
    .locals 3

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lio/sentry/G1;->f:Ljava/util/ArrayList;

    iget-object v0, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getScopeObservers()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/g0;

    move-object v2, p1

    check-cast v2, Ljava/util/List;

    invoke-interface {v1, v2}, Lio/sentry/g0;->i(Ljava/util/List;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final j()Lio/sentry/U2;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    return-object v0
.end method

.method public final k(Lio/sentry/protocol/I;)V
    .locals 2

    iput-object p1, p0, Lio/sentry/G1;->c:Lio/sentry/protocol/I;

    iget-object v0, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getScopeObservers()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/g0;

    invoke-interface {v1, p1}, Lio/sentry/g0;->k(Lio/sentry/protocol/I;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final l()Lio/sentry/r0;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->a:Lio/sentry/r0;

    return-object v0
.end method

.method public final m(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    if-nez p1, :cond_0

    goto :goto_2

    :cond_0
    if-nez p2, :cond_1

    iget-object p2, p0, Lio/sentry/G1;->h:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p2, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p2, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {p2}, Lio/sentry/U2;->getScopeObservers()Ljava/util/List;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/g0;

    invoke-interface {v0, p1}, Lio/sentry/g0;->g(Ljava/lang/String;)V

    iget-object v1, p0, Lio/sentry/G1;->h:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0, v1}, Lio/sentry/g0;->j(Ljava/util/concurrent/ConcurrentHashMap;)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lio/sentry/G1;->h:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1, p2}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getScopeObservers()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/g0;

    invoke-interface {v1, p1, p2}, Lio/sentry/g0;->m(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v2, p0, Lio/sentry/G1;->h:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v1, v2}, Lio/sentry/g0;->j(Ljava/util/concurrent/ConcurrentHashMap;)V

    goto :goto_1

    :cond_2
    :goto_2
    return-void
.end method

.method public final n()Lio/sentry/f3;
    .locals 4

    iget-object v0, p0, Lio/sentry/G1;->n:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v1, p0, Lio/sentry/G1;->m:Lio/sentry/f3;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    iget-object v1, p0, Lio/sentry/G1;->m:Lio/sentry/f3;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, Ljava/util/Date;

    invoke-direct {v3}, Ljava/util/Date;-><init>()V

    invoke-virtual {v1, v3}, Lio/sentry/f3;->b(Ljava/util/Date;)V

    iget-object v1, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v1}, Lio/sentry/U2;->getContinuousProfiler()Lio/sentry/V;

    move-result-object v1

    invoke-interface {v1}, Lio/sentry/V;->d()V

    iget-object v1, p0, Lio/sentry/G1;->m:Lio/sentry/f3;

    invoke-virtual {v1}, Lio/sentry/f3;->a()Lio/sentry/f3;

    move-result-object v1

    iput-object v2, p0, Lio/sentry/G1;->m:Lio/sentry/f3;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v2, v1

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-object v2

    :goto_1
    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw v1
.end method

.method public final o(Ljava/lang/Throwable;Lio/sentry/g3;Ljava/lang/String;)V
    .locals 3

    const-string v0, "throwable is required"

    invoke-static {p1, v0}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "transactionName is required"

    invoke-static {p3, v0}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    if-eq v0, p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lio/sentry/G1;->v:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    new-instance v1, Lio/sentry/util/j;

    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-direct {v1, v2, p3}, Lio/sentry/util/j;-><init>(Ljava/lang/ref/WeakReference;Ljava/lang/String;)V

    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-void
.end method

.method public final p()Lio/sentry/protocol/w;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->t:Lio/sentry/protocol/w;

    return-object v0
.end method

.method public final q(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    if-nez p2, :cond_0

    iget-object p2, p0, Lio/sentry/G1;->j:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p2, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p2, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {p2}, Lio/sentry/U2;->getScopeObservers()Ljava/util/List;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/g0;

    invoke-interface {v0, p1}, Lio/sentry/g0;->b(Ljava/lang/String;)V

    iget-object v1, p0, Lio/sentry/G1;->j:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0, v1}, Lio/sentry/g0;->f(Ljava/util/concurrent/ConcurrentHashMap;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lio/sentry/G1;->j:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1, p2}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getScopeObservers()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/g0;

    invoke-interface {v1, p1, p2}, Lio/sentry/g0;->q(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v2, p0, Lio/sentry/G1;->j:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v1, v2}, Lio/sentry/g0;->f(Ljava/util/concurrent/ConcurrentHashMap;)V

    goto :goto_1

    :cond_1
    return-void
.end method

.method public final r(Lio/sentry/protocol/w;)V
    .locals 2

    iput-object p1, p0, Lio/sentry/G1;->t:Lio/sentry/protocol/w;

    iget-object v0, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getScopeObservers()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/g0;

    invoke-interface {v1, p1}, Lio/sentry/g0;->r(Lio/sentry/protocol/w;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final s()Lio/sentry/internal/debugmeta/c;
    .locals 20

    move-object/from16 v1, p0

    iget-object v2, v1, Lio/sentry/G1;->n:Lio/sentry/util/a;

    invoke-virtual {v2}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v0, v1, Lio/sentry/G1;->m:Lio/sentry/f3;

    if-eqz v0, :cond_0

    iget-object v0, v1, Lio/sentry/G1;->m:Lio/sentry/f3;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, Ljava/util/Date;

    invoke-direct {v3}, Ljava/util/Date;-><init>()V

    invoke-virtual {v0, v3}, Lio/sentry/f3;->b(Ljava/util/Date;)V

    iget-object v0, v1, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getContinuousProfiler()Lio/sentry/V;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/V;->d()V

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object v3, v0

    goto :goto_3

    :cond_0
    :goto_0
    iget-object v0, v1, Lio/sentry/G1;->m:Lio/sentry/f3;

    iget-object v3, v1, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v3}, Lio/sentry/U2;->getRelease()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    if-eqz v3, :cond_3

    new-instance v5, Lio/sentry/f3;

    iget-object v3, v1, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v3}, Lio/sentry/U2;->getDistinctId()Ljava/lang/String;

    move-result-object v10

    iget-object v3, v1, Lio/sentry/G1;->c:Lio/sentry/protocol/I;

    iget-object v6, v1, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v6}, Lio/sentry/U2;->getEnvironment()Ljava/lang/String;

    move-result-object v17

    iget-object v6, v1, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v6}, Lio/sentry/U2;->getRelease()Ljava/lang/String;

    move-result-object v18

    sget-object v6, Lio/sentry/e3;->Ok:Lio/sentry/e3;

    new-instance v7, Ljava/util/Date;

    invoke-direct {v7}, Ljava/util/Date;-><init>()V

    new-instance v8, Ljava/util/Date;

    invoke-direct {v8}, Ljava/util/Date;-><init>()V

    invoke-static {}, Lio/sentry/config/a;->v()Ljava/lang/String;

    move-result-object v11

    sget-object v12, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    if-eqz v3, :cond_1

    iget-object v3, v3, Lio/sentry/protocol/I;->d:Ljava/lang/String;

    move-object v15, v3

    goto :goto_1

    :cond_1
    move-object v15, v4

    :goto_1
    const/16 v16, 0x0

    const/16 v19, 0x0

    const/4 v9, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v5 .. v19}, Lio/sentry/f3;-><init>(Lio/sentry/e3;Ljava/util/Date;Ljava/util/Date;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iput-object v5, v1, Lio/sentry/G1;->m:Lio/sentry/f3;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lio/sentry/f3;->a()Lio/sentry/f3;

    move-result-object v4

    :cond_2
    new-instance v0, Lio/sentry/internal/debugmeta/c;

    iget-object v3, v1, Lio/sentry/G1;->m:Lio/sentry/f3;

    invoke-virtual {v3}, Lio/sentry/f3;->a()Lio/sentry/f3;

    move-result-object v3

    const/4 v5, 0x5

    invoke-direct {v0, v5, v3, v4}, Lio/sentry/internal/debugmeta/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    move-object v4, v0

    goto :goto_2

    :cond_3
    iget-object v0, v1, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v5, "Release is not set on SentryOptions. Session could not be started"

    const/4 v6, 0x0

    new-array v6, v6, [Ljava/lang/Object;

    invoke-interface {v0, v3, v5, v6}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_2
    invoke-virtual {v2}, Lio/sentry/util/a;->close()V

    return-object v4

    :goto_3
    :try_start_1
    invoke-virtual {v2}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_4

    :catchall_1
    move-exception v0

    invoke-virtual {v3, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_4
    throw v3
.end method

.method public final t()Ljava/util/Queue;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final u(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1

    if-nez p2, :cond_0

    return-void

    :cond_0
    if-nez p1, :cond_1

    invoke-virtual {p0, p2}, Lio/sentry/G1;->F(Ljava/lang/String;)V

    return-void

    :cond_1
    new-instance v0, Lio/sentry/U1;

    invoke-direct {v0, p2, p1}, Lio/sentry/U1;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, Lio/sentry/G1;->i:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p1, p2, v0}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final v(Lio/sentry/E1;)Lio/sentry/f3;
    .locals 2

    iget-object v0, p0, Lio/sentry/G1;->n:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v1, p0, Lio/sentry/G1;->m:Lio/sentry/f3;

    invoke-interface {p1, v1}, Lio/sentry/E1;->b(Lio/sentry/f3;)V

    iget-object p1, p0, Lio/sentry/G1;->m:Lio/sentry/f3;

    if-eqz p1, :cond_0

    iget-object p1, p0, Lio/sentry/G1;->m:Lio/sentry/f3;

    invoke-virtual {p1}, Lio/sentry/f3;->a()Lio/sentry/f3;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-object p1

    :goto_1
    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p1
.end method

.method public final w()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->h:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v0}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v0

    return-object v0
.end method

.method public final x()V
    .locals 3

    iget-object v0, p0, Lio/sentry/G1;->g:Ljava/lang/Object;

    invoke-interface {v0}, Ljava/util/Collection;->clear()V

    iget-object v0, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getScopeObservers()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/g0;

    iget-object v2, p0, Lio/sentry/G1;->g:Ljava/lang/Object;

    invoke-interface {v1, v2}, Lio/sentry/g0;->a(Ljava/util/Collection;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final y()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->k:Ljava/util/concurrent/CopyOnWriteArrayList;

    return-object v0
.end method

.method public final z()Lio/sentry/protocol/e;
    .locals 1

    iget-object v0, p0, Lio/sentry/G1;->q:Lio/sentry/protocol/e;

    return-object v0
.end method
