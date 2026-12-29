.class public Lio/sentry/protocol/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/M0;


# instance fields
.field public final a:Ljava/util/concurrent/ConcurrentHashMap;

.field public final b:Lio/sentry/util/a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 3
    new-instance v0, Lio/sentry/util/a;

    .line 4
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object v0, p0, Lio/sentry/protocol/e;->b:Lio/sentry/util/a;

    return-void
.end method

.method public constructor <init>(Lio/sentry/protocol/e;)V
    .locals 5

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 8
    new-instance v0, Lio/sentry/util/a;

    .line 9
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object v0, p0, Lio/sentry/protocol/e;->b:Lio/sentry/util/a;

    .line 11
    invoke-virtual {p1}, Lio/sentry/protocol/e;->c()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_11

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    if-eqz v0, :cond_0

    .line 12
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    .line 13
    const-string v2, "app"

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    instance-of v2, v1, Lio/sentry/protocol/a;

    if-eqz v2, :cond_2

    .line 14
    new-instance v0, Lio/sentry/protocol/a;

    check-cast v1, Lio/sentry/protocol/a;

    .line 15
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 16
    iget-object v2, v1, Lio/sentry/protocol/a;->g:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/a;->g:Ljava/lang/String;

    .line 17
    iget-object v2, v1, Lio/sentry/protocol/a;->a:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/a;->a:Ljava/lang/String;

    .line 18
    iget-object v2, v1, Lio/sentry/protocol/a;->e:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/a;->e:Ljava/lang/String;

    .line 19
    iget-object v2, v1, Lio/sentry/protocol/a;->b:Ljava/util/Date;

    iput-object v2, v0, Lio/sentry/protocol/a;->b:Ljava/util/Date;

    .line 20
    iget-object v2, v1, Lio/sentry/protocol/a;->f:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/a;->f:Ljava/lang/String;

    .line 21
    iget-object v2, v1, Lio/sentry/protocol/a;->d:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/a;->d:Ljava/lang/String;

    .line 22
    iget-object v2, v1, Lio/sentry/protocol/a;->c:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/a;->c:Ljava/lang/String;

    .line 23
    iget-object v2, v1, Lio/sentry/protocol/a;->h:Ljava/util/AbstractMap;

    invoke-static {v2}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/a;->h:Ljava/util/AbstractMap;

    .line 24
    iget-object v2, v1, Lio/sentry/protocol/a;->k:Ljava/lang/Boolean;

    iput-object v2, v0, Lio/sentry/protocol/a;->k:Ljava/lang/Boolean;

    .line 25
    iget-object v2, v1, Lio/sentry/protocol/a;->i:Ljava/util/List;

    if-eqz v2, :cond_1

    .line 26
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 27
    :cond_1
    iput-object v3, v0, Lio/sentry/protocol/a;->i:Ljava/util/List;

    .line 28
    iget-object v2, v1, Lio/sentry/protocol/a;->j:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/a;->j:Ljava/lang/String;

    .line 29
    iget-object v2, v1, Lio/sentry/protocol/a;->l:Ljava/lang/Boolean;

    iput-object v2, v0, Lio/sentry/protocol/a;->l:Ljava/lang/Boolean;

    .line 30
    iget-object v2, v1, Lio/sentry/protocol/a;->m:Ljava/util/List;

    iput-object v2, v0, Lio/sentry/protocol/a;->m:Ljava/util/List;

    .line 31
    iget-object v1, v1, Lio/sentry/protocol/a;->n:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v1}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v1

    iput-object v1, v0, Lio/sentry/protocol/a;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 32
    invoke-virtual {p0, v0}, Lio/sentry/protocol/e;->o(Lio/sentry/protocol/a;)V

    goto :goto_0

    .line 33
    :cond_2
    const-string v2, "browser"

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    instance-of v2, v1, Lio/sentry/protocol/d;

    if-eqz v2, :cond_3

    .line 34
    new-instance v0, Lio/sentry/protocol/d;

    check-cast v1, Lio/sentry/protocol/d;

    .line 35
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 36
    iget-object v2, v1, Lio/sentry/protocol/d;->a:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/d;->a:Ljava/lang/String;

    .line 37
    iget-object v2, v1, Lio/sentry/protocol/d;->b:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/d;->b:Ljava/lang/String;

    .line 38
    iget-object v1, v1, Lio/sentry/protocol/d;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v1}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v1

    iput-object v1, v0, Lio/sentry/protocol/d;->c:Ljava/util/concurrent/ConcurrentHashMap;

    .line 39
    invoke-virtual {p0, v0}, Lio/sentry/protocol/e;->p(Lio/sentry/protocol/d;)V

    goto/16 :goto_0

    .line 40
    :cond_3
    const-string v2, "device"

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    instance-of v2, v1, Lio/sentry/protocol/h;

    if-eqz v2, :cond_6

    .line 41
    new-instance v0, Lio/sentry/protocol/h;

    check-cast v1, Lio/sentry/protocol/h;

    .line 42
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 43
    iget-object v2, v1, Lio/sentry/protocol/h;->a:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/h;->a:Ljava/lang/String;

    .line 44
    iget-object v2, v1, Lio/sentry/protocol/h;->b:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/h;->b:Ljava/lang/String;

    .line 45
    iget-object v2, v1, Lio/sentry/protocol/h;->c:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/h;->c:Ljava/lang/String;

    .line 46
    iget-object v2, v1, Lio/sentry/protocol/h;->d:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/h;->d:Ljava/lang/String;

    .line 47
    iget-object v2, v1, Lio/sentry/protocol/h;->e:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/h;->e:Ljava/lang/String;

    .line 48
    iget-object v2, v1, Lio/sentry/protocol/h;->f:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/h;->f:Ljava/lang/String;

    .line 49
    iget-object v2, v1, Lio/sentry/protocol/h;->i:Ljava/lang/Boolean;

    iput-object v2, v0, Lio/sentry/protocol/h;->i:Ljava/lang/Boolean;

    .line 50
    iget-object v2, v1, Lio/sentry/protocol/h;->j:Ljava/lang/Boolean;

    iput-object v2, v0, Lio/sentry/protocol/h;->j:Ljava/lang/Boolean;

    .line 51
    iget-object v2, v1, Lio/sentry/protocol/h;->k:Lio/sentry/protocol/g;

    iput-object v2, v0, Lio/sentry/protocol/h;->k:Lio/sentry/protocol/g;

    .line 52
    iget-object v2, v1, Lio/sentry/protocol/h;->l:Ljava/lang/Boolean;

    iput-object v2, v0, Lio/sentry/protocol/h;->l:Ljava/lang/Boolean;

    .line 53
    iget-object v2, v1, Lio/sentry/protocol/h;->m:Ljava/lang/Long;

    iput-object v2, v0, Lio/sentry/protocol/h;->m:Ljava/lang/Long;

    .line 54
    iget-object v2, v1, Lio/sentry/protocol/h;->n:Ljava/lang/Long;

    iput-object v2, v0, Lio/sentry/protocol/h;->n:Ljava/lang/Long;

    .line 55
    iget-object v2, v1, Lio/sentry/protocol/h;->o:Ljava/lang/Long;

    iput-object v2, v0, Lio/sentry/protocol/h;->o:Ljava/lang/Long;

    .line 56
    iget-object v2, v1, Lio/sentry/protocol/h;->p:Ljava/lang/Boolean;

    iput-object v2, v0, Lio/sentry/protocol/h;->p:Ljava/lang/Boolean;

    .line 57
    iget-object v2, v1, Lio/sentry/protocol/h;->q:Ljava/lang/Long;

    iput-object v2, v0, Lio/sentry/protocol/h;->q:Ljava/lang/Long;

    .line 58
    iget-object v2, v1, Lio/sentry/protocol/h;->r:Ljava/lang/Long;

    iput-object v2, v0, Lio/sentry/protocol/h;->r:Ljava/lang/Long;

    .line 59
    iget-object v2, v1, Lio/sentry/protocol/h;->s:Ljava/lang/Long;

    iput-object v2, v0, Lio/sentry/protocol/h;->s:Ljava/lang/Long;

    .line 60
    iget-object v2, v1, Lio/sentry/protocol/h;->t:Ljava/lang/Long;

    iput-object v2, v0, Lio/sentry/protocol/h;->t:Ljava/lang/Long;

    .line 61
    iget-object v2, v1, Lio/sentry/protocol/h;->u:Ljava/lang/Integer;

    iput-object v2, v0, Lio/sentry/protocol/h;->u:Ljava/lang/Integer;

    .line 62
    iget-object v2, v1, Lio/sentry/protocol/h;->v:Ljava/lang/Integer;

    iput-object v2, v0, Lio/sentry/protocol/h;->v:Ljava/lang/Integer;

    .line 63
    iget-object v2, v1, Lio/sentry/protocol/h;->w:Ljava/lang/Float;

    iput-object v2, v0, Lio/sentry/protocol/h;->w:Ljava/lang/Float;

    .line 64
    iget-object v2, v1, Lio/sentry/protocol/h;->x:Ljava/lang/Integer;

    iput-object v2, v0, Lio/sentry/protocol/h;->x:Ljava/lang/Integer;

    .line 65
    iget-object v2, v1, Lio/sentry/protocol/h;->y:Ljava/util/Date;

    iput-object v2, v0, Lio/sentry/protocol/h;->y:Ljava/util/Date;

    .line 66
    iget-object v2, v1, Lio/sentry/protocol/h;->A:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/h;->A:Ljava/lang/String;

    .line 67
    iget-object v2, v1, Lio/sentry/protocol/h;->C:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/h;->C:Ljava/lang/String;

    .line 68
    iget-object v2, v1, Lio/sentry/protocol/h;->D:Ljava/lang/Float;

    iput-object v2, v0, Lio/sentry/protocol/h;->D:Ljava/lang/Float;

    .line 69
    iget-object v2, v1, Lio/sentry/protocol/h;->h:Ljava/lang/Float;

    iput-object v2, v0, Lio/sentry/protocol/h;->h:Ljava/lang/Float;

    .line 70
    iget-object v2, v1, Lio/sentry/protocol/h;->g:[Ljava/lang/String;

    if-eqz v2, :cond_4

    .line 71
    invoke-virtual {v2}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Ljava/lang/String;

    goto :goto_1

    :cond_4
    move-object v2, v3

    :goto_1
    iput-object v2, v0, Lio/sentry/protocol/h;->g:[Ljava/lang/String;

    .line 72
    iget-object v2, v1, Lio/sentry/protocol/h;->B:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/h;->B:Ljava/lang/String;

    .line 73
    iget-object v2, v1, Lio/sentry/protocol/h;->z:Ljava/util/TimeZone;

    if-eqz v2, :cond_5

    .line 74
    invoke-virtual {v2}, Ljava/util/TimeZone;->clone()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Ljava/util/TimeZone;

    :cond_5
    iput-object v3, v0, Lio/sentry/protocol/h;->z:Ljava/util/TimeZone;

    .line 75
    iget-object v2, v1, Lio/sentry/protocol/h;->E:Ljava/lang/Integer;

    iput-object v2, v0, Lio/sentry/protocol/h;->E:Ljava/lang/Integer;

    .line 76
    iget-object v2, v1, Lio/sentry/protocol/h;->F:Ljava/lang/Double;

    iput-object v2, v0, Lio/sentry/protocol/h;->F:Ljava/lang/Double;

    .line 77
    iget-object v2, v1, Lio/sentry/protocol/h;->G:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/h;->G:Ljava/lang/String;

    .line 78
    iget-object v2, v1, Lio/sentry/protocol/h;->H:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/h;->H:Ljava/lang/String;

    .line 79
    iget-object v1, v1, Lio/sentry/protocol/h;->I:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v1}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v1

    iput-object v1, v0, Lio/sentry/protocol/h;->I:Ljava/util/concurrent/ConcurrentHashMap;

    .line 80
    invoke-virtual {p0, v0}, Lio/sentry/protocol/e;->q(Lio/sentry/protocol/h;)V

    goto/16 :goto_0

    .line 81
    :cond_6
    const-string v2, "os"

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_7

    instance-of v2, v1, Lio/sentry/protocol/q;

    if-eqz v2, :cond_7

    .line 82
    new-instance v0, Lio/sentry/protocol/q;

    check-cast v1, Lio/sentry/protocol/q;

    .line 83
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 84
    iget-object v2, v1, Lio/sentry/protocol/q;->a:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/q;->a:Ljava/lang/String;

    .line 85
    iget-object v2, v1, Lio/sentry/protocol/q;->b:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/q;->b:Ljava/lang/String;

    .line 86
    iget-object v2, v1, Lio/sentry/protocol/q;->c:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/q;->c:Ljava/lang/String;

    .line 87
    iget-object v2, v1, Lio/sentry/protocol/q;->d:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/q;->d:Ljava/lang/String;

    .line 88
    iget-object v2, v1, Lio/sentry/protocol/q;->e:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/q;->e:Ljava/lang/String;

    .line 89
    iget-object v2, v1, Lio/sentry/protocol/q;->f:Ljava/lang/Boolean;

    iput-object v2, v0, Lio/sentry/protocol/q;->f:Ljava/lang/Boolean;

    .line 90
    iget-object v1, v1, Lio/sentry/protocol/q;->g:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v1}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v1

    iput-object v1, v0, Lio/sentry/protocol/q;->g:Ljava/util/concurrent/ConcurrentHashMap;

    .line 91
    invoke-virtual {p0, v0}, Lio/sentry/protocol/e;->t(Lio/sentry/protocol/q;)V

    goto/16 :goto_0

    .line 92
    :cond_7
    const-string v2, "runtime"

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8

    instance-of v2, v1, Lio/sentry/protocol/y;

    if-eqz v2, :cond_8

    .line 93
    new-instance v0, Lio/sentry/protocol/y;

    check-cast v1, Lio/sentry/protocol/y;

    .line 94
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 95
    iget-object v2, v1, Lio/sentry/protocol/y;->a:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/y;->a:Ljava/lang/String;

    .line 96
    iget-object v2, v1, Lio/sentry/protocol/y;->b:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/y;->b:Ljava/lang/String;

    .line 97
    iget-object v2, v1, Lio/sentry/protocol/y;->c:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/y;->c:Ljava/lang/String;

    .line 98
    iget-object v1, v1, Lio/sentry/protocol/y;->d:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v1}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v1

    iput-object v1, v0, Lio/sentry/protocol/y;->d:Ljava/util/concurrent/ConcurrentHashMap;

    .line 99
    invoke-virtual {p0, v0}, Lio/sentry/protocol/e;->v(Lio/sentry/protocol/y;)V

    goto/16 :goto_0

    .line 100
    :cond_8
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    const-string v3, "feedback"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_9

    instance-of v2, v1, Lio/sentry/protocol/k;

    if-eqz v2, :cond_9

    .line 101
    new-instance v0, Lio/sentry/protocol/k;

    check-cast v1, Lio/sentry/protocol/k;

    .line 102
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 103
    iget-object v2, v1, Lio/sentry/protocol/k;->a:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/k;->a:Ljava/lang/String;

    .line 104
    iget-object v2, v1, Lio/sentry/protocol/k;->b:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/k;->b:Ljava/lang/String;

    .line 105
    iget-object v2, v1, Lio/sentry/protocol/k;->c:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/k;->c:Ljava/lang/String;

    .line 106
    iget-object v2, v1, Lio/sentry/protocol/k;->d:Lio/sentry/protocol/w;

    iput-object v2, v0, Lio/sentry/protocol/k;->d:Lio/sentry/protocol/w;

    .line 107
    iget-object v2, v1, Lio/sentry/protocol/k;->e:Lio/sentry/protocol/w;

    iput-object v2, v0, Lio/sentry/protocol/k;->e:Lio/sentry/protocol/w;

    .line 108
    iget-object v2, v1, Lio/sentry/protocol/k;->f:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/k;->f:Ljava/lang/String;

    .line 109
    iget-object v1, v1, Lio/sentry/protocol/k;->g:Ljava/util/AbstractMap;

    invoke-static {v1}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v1

    iput-object v1, v0, Lio/sentry/protocol/k;->g:Ljava/util/AbstractMap;

    .line 110
    invoke-virtual {p0, v0, v3}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    goto/16 :goto_0

    .line 111
    :cond_9
    const-string v2, "gpu"

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_a

    instance-of v2, v1, Lio/sentry/protocol/m;

    if-eqz v2, :cond_a

    .line 112
    new-instance v0, Lio/sentry/protocol/m;

    check-cast v1, Lio/sentry/protocol/m;

    .line 113
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 114
    iget-object v2, v1, Lio/sentry/protocol/m;->a:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/m;->a:Ljava/lang/String;

    .line 115
    iget-object v2, v1, Lio/sentry/protocol/m;->b:Ljava/lang/Integer;

    iput-object v2, v0, Lio/sentry/protocol/m;->b:Ljava/lang/Integer;

    .line 116
    iget-object v2, v1, Lio/sentry/protocol/m;->c:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/m;->c:Ljava/lang/String;

    .line 117
    iget-object v2, v1, Lio/sentry/protocol/m;->d:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/m;->d:Ljava/lang/String;

    .line 118
    iget-object v2, v1, Lio/sentry/protocol/m;->e:Ljava/lang/Integer;

    iput-object v2, v0, Lio/sentry/protocol/m;->e:Ljava/lang/Integer;

    .line 119
    iget-object v2, v1, Lio/sentry/protocol/m;->f:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/m;->f:Ljava/lang/String;

    .line 120
    iget-object v2, v1, Lio/sentry/protocol/m;->g:Ljava/lang/Boolean;

    iput-object v2, v0, Lio/sentry/protocol/m;->g:Ljava/lang/Boolean;

    .line 121
    iget-object v2, v1, Lio/sentry/protocol/m;->h:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/m;->h:Ljava/lang/String;

    .line 122
    iget-object v2, v1, Lio/sentry/protocol/m;->i:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/m;->i:Ljava/lang/String;

    .line 123
    iget-object v1, v1, Lio/sentry/protocol/m;->j:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v1}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v1

    iput-object v1, v0, Lio/sentry/protocol/m;->j:Ljava/util/concurrent/ConcurrentHashMap;

    .line 124
    invoke-virtual {p0, v0}, Lio/sentry/protocol/e;->s(Lio/sentry/protocol/m;)V

    goto/16 :goto_0

    .line 125
    :cond_a
    const-string v2, "trace"

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_b

    instance-of v2, v1, Lio/sentry/h3;

    if-eqz v2, :cond_b

    .line 126
    new-instance v0, Lio/sentry/h3;

    check-cast v1, Lio/sentry/h3;

    invoke-direct {v0, v1}, Lio/sentry/h3;-><init>(Lio/sentry/h3;)V

    invoke-virtual {p0, v0}, Lio/sentry/protocol/e;->x(Lio/sentry/h3;)V

    goto/16 :goto_0

    .line 127
    :cond_b
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    const-string v3, "profile"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d

    instance-of v2, v1, Lio/sentry/v1;

    if-eqz v2, :cond_d

    .line 128
    new-instance v0, Lio/sentry/v1;

    check-cast v1, Lio/sentry/v1;

    .line 129
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 130
    iget-object v2, v1, Lio/sentry/v1;->a:Lio/sentry/protocol/w;

    iput-object v2, v0, Lio/sentry/v1;->a:Lio/sentry/protocol/w;

    .line 131
    iget-object v1, v1, Lio/sentry/v1;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 132
    invoke-static {v1}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v1

    if-eqz v1, :cond_c

    .line 133
    iput-object v1, v0, Lio/sentry/v1;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 134
    :cond_c
    invoke-virtual {p0, v0, v3}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    goto/16 :goto_0

    .line 135
    :cond_d
    const-string v2, "response"

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_e

    instance-of v2, v1, Lio/sentry/protocol/s;

    if-eqz v2, :cond_e

    .line 136
    new-instance v0, Lio/sentry/protocol/s;

    check-cast v1, Lio/sentry/protocol/s;

    .line 137
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 138
    iget-object v2, v1, Lio/sentry/protocol/s;->a:Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/s;->a:Ljava/lang/String;

    .line 139
    iget-object v2, v1, Lio/sentry/protocol/s;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v2}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/s;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 140
    iget-object v2, v1, Lio/sentry/protocol/s;->f:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v2}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/s;->f:Ljava/util/concurrent/ConcurrentHashMap;

    .line 141
    iget-object v2, v1, Lio/sentry/protocol/s;->c:Ljava/lang/Integer;

    iput-object v2, v0, Lio/sentry/protocol/s;->c:Ljava/lang/Integer;

    .line 142
    iget-object v2, v1, Lio/sentry/protocol/s;->d:Ljava/lang/Long;

    iput-object v2, v0, Lio/sentry/protocol/s;->d:Ljava/lang/Long;

    .line 143
    iget-object v1, v1, Lio/sentry/protocol/s;->e:Ljava/lang/Object;

    iput-object v1, v0, Lio/sentry/protocol/s;->e:Ljava/lang/Object;

    .line 144
    invoke-virtual {p0, v0}, Lio/sentry/protocol/e;->u(Lio/sentry/protocol/s;)V

    goto/16 :goto_0

    .line 145
    :cond_e
    const-string v2, "spring"

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_f

    instance-of v2, v1, Lio/sentry/protocol/G;

    if-eqz v2, :cond_f

    .line 146
    new-instance v0, Lio/sentry/protocol/G;

    check-cast v1, Lio/sentry/protocol/G;

    .line 147
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 148
    iget-object v2, v1, Lio/sentry/protocol/G;->a:[Ljava/lang/String;

    iput-object v2, v0, Lio/sentry/protocol/G;->a:[Ljava/lang/String;

    .line 149
    iget-object v1, v1, Lio/sentry/protocol/G;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v1}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v1

    iput-object v1, v0, Lio/sentry/protocol/G;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 150
    invoke-virtual {p0, v0}, Lio/sentry/protocol/e;->w(Lio/sentry/protocol/G;)V

    goto/16 :goto_0

    .line 151
    :cond_f
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    const-string v3, "art"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_10

    instance-of v2, v1, Lio/sentry/protocol/c;

    if-eqz v2, :cond_10

    .line 152
    new-instance v0, Lio/sentry/protocol/c;

    check-cast v1, Lio/sentry/protocol/c;

    .line 153
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 154
    iget-object v2, v1, Lio/sentry/protocol/c;->a:Ljava/lang/Long;

    iput-object v2, v0, Lio/sentry/protocol/c;->a:Ljava/lang/Long;

    .line 155
    iget-object v2, v1, Lio/sentry/protocol/c;->b:Ljava/lang/Double;

    iput-object v2, v0, Lio/sentry/protocol/c;->b:Ljava/lang/Double;

    .line 156
    iget-object v2, v1, Lio/sentry/protocol/c;->c:Ljava/lang/Long;

    iput-object v2, v0, Lio/sentry/protocol/c;->c:Ljava/lang/Long;

    .line 157
    iget-object v2, v1, Lio/sentry/protocol/c;->d:Ljava/lang/Double;

    iput-object v2, v0, Lio/sentry/protocol/c;->d:Ljava/lang/Double;

    .line 158
    iget-object v2, v1, Lio/sentry/protocol/c;->e:Ljava/lang/Long;

    iput-object v2, v0, Lio/sentry/protocol/c;->e:Ljava/lang/Long;

    .line 159
    iget-object v2, v1, Lio/sentry/protocol/c;->f:Ljava/lang/Double;

    iput-object v2, v0, Lio/sentry/protocol/c;->f:Ljava/lang/Double;

    .line 160
    iget-object v2, v1, Lio/sentry/protocol/c;->g:Ljava/lang/Long;

    iput-object v2, v0, Lio/sentry/protocol/c;->g:Ljava/lang/Long;

    .line 161
    iget-object v2, v1, Lio/sentry/protocol/c;->h:Ljava/lang/Long;

    iput-object v2, v0, Lio/sentry/protocol/c;->h:Ljava/lang/Long;

    .line 162
    iget-object v2, v1, Lio/sentry/protocol/c;->i:Ljava/lang/Long;

    iput-object v2, v0, Lio/sentry/protocol/c;->i:Ljava/lang/Long;

    .line 163
    iget-object v2, v1, Lio/sentry/protocol/c;->j:Ljava/lang/Long;

    iput-object v2, v0, Lio/sentry/protocol/c;->j:Ljava/lang/Long;

    .line 164
    iget-object v2, v1, Lio/sentry/protocol/c;->k:Ljava/lang/Long;

    iput-object v2, v0, Lio/sentry/protocol/c;->k:Ljava/lang/Long;

    .line 165
    iget-object v1, v1, Lio/sentry/protocol/c;->l:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v1}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v1

    iput-object v1, v0, Lio/sentry/protocol/c;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 166
    invoke-virtual {p0, v0, v3}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    goto/16 :goto_0

    .line 167
    :cond_10
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p0, v1, v0}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    goto/16 :goto_0

    :cond_11
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    iget-object v0, p0, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    return-void
.end method

.method public b(Ljava/lang/Object;)Z
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-object v0, p0, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public c()Ljava/util/Set;
    .locals 1

    iget-object v0, p0, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object v0, p0, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public e()Lio/sentry/protocol/a;
    .locals 2

    const-string v0, "app"

    const-class v1, Lio/sentry/protocol/a;

    invoke-virtual {p0, v1, v0}, Lio/sentry/protocol/e;->y(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/protocol/a;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, Lio/sentry/protocol/e;

    if-eqz v0, :cond_0

    check-cast p1, Lio/sentry/protocol/e;

    iget-object v0, p0, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    iget-object p1, p1, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public f()Lio/sentry/protocol/h;
    .locals 2

    const-string v0, "device"

    const-class v1, Lio/sentry/protocol/h;

    invoke-virtual {p0, v1, v0}, Lio/sentry/protocol/e;->y(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/protocol/h;

    return-object v0
.end method

.method public g()Lio/sentry/protocol/j;
    .locals 2

    const-string v0, "flags"

    const-class v1, Lio/sentry/protocol/j;

    invoke-virtual {p0, v1, v0}, Lio/sentry/protocol/e;->y(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/protocol/j;

    return-object v0
.end method

.method public h()Lio/sentry/protocol/q;
    .locals 2

    const-string v0, "os"

    const-class v1, Lio/sentry/protocol/q;

    invoke-virtual {p0, v1, v0}, Lio/sentry/protocol/e;->y(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/protocol/q;

    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->hashCode()I

    move-result v0

    return v0
.end method

.method public i()Lio/sentry/protocol/y;
    .locals 2

    const-string v0, "runtime"

    const-class v1, Lio/sentry/protocol/y;

    invoke-virtual {p0, v1, v0}, Lio/sentry/protocol/e;->y(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/protocol/y;

    return-object v0
.end method

.method public j()Lio/sentry/h3;
    .locals 2

    const-string v0, "trace"

    const-class v1, Lio/sentry/h3;

    invoke-virtual {p0, v1, v0}, Lio/sentry/protocol/e;->y(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/h3;

    return-object v0
.end method

.method public k()Ljava/util/Enumeration;
    .locals 1

    iget-object v0, p0, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->keys()Ljava/util/Enumeration;

    move-result-object v0

    return-object v0
.end method

.method public l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    if-nez p2, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object v0, p0, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    if-nez p1, :cond_1

    invoke-virtual {v0, p2}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_1
    invoke-virtual {v0, p2, p1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public m(Lio/sentry/protocol/e;)V
    .locals 1

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    iget-object p1, p1, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->putAll(Ljava/util/Map;)V

    return-void
.end method

.method public n(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public o(Lio/sentry/protocol/a;)V
    .locals 1

    const-string v0, "app"

    invoke-virtual {p0, p1, v0}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    return-void
.end method

.method public p(Lio/sentry/protocol/d;)V
    .locals 1

    const-string v0, "browser"

    invoke-virtual {p0, p1, v0}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    return-void
.end method

.method public q(Lio/sentry/protocol/h;)V
    .locals 1

    const-string v0, "device"

    invoke-virtual {p0, p1, v0}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    return-void
.end method

.method public r(Lio/sentry/protocol/j;)V
    .locals 1

    const-string v0, "flags"

    invoke-virtual {p0, p1, v0}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    return-void
.end method

.method public s(Lio/sentry/protocol/m;)V
    .locals 1

    const-string v0, "gpu"

    invoke-virtual {p0, p1, v0}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    return-void
.end method

.method public serialize(Lio/sentry/p1;Lio/sentry/ILogger;)V
    .locals 5

    invoke-interface {p1}, Lio/sentry/p1;->beginObject()Lio/sentry/p1;

    invoke-virtual {p0}, Lio/sentry/protocol/e;->k()Ljava/util/Enumeration;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1}, Ljava/util/concurrent/ConcurrentHashMap;->size()I

    move-result v1

    if-nez v1, :cond_0

    sget-object v1, Lio/sentry/util/b;->a:[Ljava/lang/String;

    goto :goto_0

    :cond_0
    new-array v1, v1, [Ljava/lang/String;

    :goto_0
    const/4 v2, 0x0

    move v3, v2

    :goto_1
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v4

    if-eqz v4, :cond_2

    array-length v4, v1

    if-ne v3, v4, :cond_1

    array-length v4, v1

    add-int/lit8 v4, v4, 0x1

    invoke-static {v1, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    :cond_1
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    aput-object v4, v1, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_2
    array-length v0, v1

    if-eq v3, v0, :cond_3

    invoke-static {v1, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, [Ljava/lang/String;

    :cond_3
    invoke-static {v1}, Ljava/util/Arrays;->sort([Ljava/lang/Object;)V

    array-length v0, v1

    :goto_2
    if-ge v2, v0, :cond_5

    aget-object v3, v1, v2

    invoke-virtual {p0, v3}, Lio/sentry/protocol/e;->d(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_4

    invoke-interface {p1, v3}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v3

    invoke-interface {v3, p2, v4}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_4
    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_5
    invoke-interface {p1}, Lio/sentry/p1;->endObject()Lio/sentry/p1;

    return-void
.end method

.method public t(Lio/sentry/protocol/q;)V
    .locals 1

    const-string v0, "os"

    invoke-virtual {p0, p1, v0}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    return-void
.end method

.method public u(Lio/sentry/protocol/s;)V
    .locals 2

    iget-object v0, p0, Lio/sentry/protocol/e;->b:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    const-string v1, "response"

    invoke-virtual {p0, p1, v1}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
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

.method public v(Lio/sentry/protocol/y;)V
    .locals 1

    const-string v0, "runtime"

    invoke-virtual {p0, p1, v0}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    return-void
.end method

.method public w(Lio/sentry/protocol/G;)V
    .locals 1

    const-string v0, "spring"

    invoke-virtual {p0, p1, v0}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    return-void
.end method

.method public x(Lio/sentry/h3;)V
    .locals 1

    const-string v0, "traceContext is required"

    invoke-static {p1, v0}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "trace"

    invoke-virtual {p0, p1, v0}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    return-void
.end method

.method public final y(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0, p2}, Lio/sentry/protocol/e;->d(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1, p2}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method
