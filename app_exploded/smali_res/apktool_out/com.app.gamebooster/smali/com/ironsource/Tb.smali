.class public final Lcom/ironsource/Tb;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/Tb$a;,
        Lcom/ironsource/Tb$b;
    }
.end annotation


# instance fields
.field private final a:Lcom/ironsource/Rb;

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ironsource/A;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Lcom/ironsource/Tb$a;

.field private final d:Lcom/ironsource/Wf;

.field private final e:Lcom/ironsource/E4;

.field private f:Lcom/ironsource/Tb$b;

.field private final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ironsource/A;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ironsource/Rb;Ljava/util/List;Lcom/ironsource/Tb$a;Lcom/ironsource/Wf;Lcom/ironsource/E4;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/Rb;",
            "Ljava/util/List<",
            "+",
            "Lcom/ironsource/A;",
            ">;",
            "Lcom/ironsource/Tb$a;",
            "Lcom/ironsource/Wf;",
            "Lcom/ironsource/E4;",
            ")V"
        }
    .end annotation

    const-string v0, "config"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "initialBatch"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "taskScheduler"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "currentTimeProvider"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Tb;->a:Lcom/ironsource/Rb;

    iput-object p2, p0, Lcom/ironsource/Tb;->b:Ljava/util/List;

    iput-object p3, p0, Lcom/ironsource/Tb;->c:Lcom/ironsource/Tb$a;

    iput-object p4, p0, Lcom/ironsource/Tb;->d:Lcom/ironsource/Wf;

    iput-object p5, p0, Lcom/ironsource/Tb;->e:Lcom/ironsource/E4;

    sget-object p1, Lcom/ironsource/Tb$b$c;->a:Lcom/ironsource/Tb$b$c;

    iput-object p1, p0, Lcom/ironsource/Tb;->f:Lcom/ironsource/Tb$b;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Tb;->g:Ljava/util/List;

    return-void
.end method

.method private final a(Lcom/ironsource/A;)I
    .locals 0

    .line 67
    invoke-virtual {p1}, Lcom/ironsource/A;->h()Lcom/ironsource/H2;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/H2;->l()I

    move-result p1

    return p1
.end method

.method private final a()Lcom/ironsource/A;
    .locals 5

    .line 24
    iget-object v0, p0, Lcom/ironsource/Tb;->g:Ljava/util/List;

    .line 25
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    .line 27
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    .line 29
    :cond_0
    move-object v2, v1

    check-cast v2, Lcom/ironsource/A;

    .line 30
    invoke-direct {p0, v2}, Lcom/ironsource/Tb;->a(Lcom/ironsource/A;)I

    move-result v2

    .line 31
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 32
    move-object v4, v3

    check-cast v4, Lcom/ironsource/A;

    .line 33
    invoke-direct {p0, v4}, Lcom/ironsource/Tb;->a(Lcom/ironsource/A;)I

    move-result v4

    if-le v2, v4, :cond_2

    move-object v1, v3

    move v2, v4

    .line 34
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_1

    .line 35
    :goto_0
    check-cast v1, Lcom/ironsource/A;

    return-object v1

    .line 36
    :cond_3
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method private final a(Lcom/ironsource/A;Z)Lcom/ironsource/Sb$c;
    .locals 11

    .line 55
    invoke-virtual {p1}, Lcom/ironsource/A;->e()LoN0;

    move-result-object v0

    .line 56
    new-instance v1, Lcom/ironsource/Sb$c;

    .line 57
    invoke-virtual {v0}, LoN0;->l()Ljava/lang/String;

    move-result-object v2

    .line 58
    invoke-virtual {v0}, LoN0;->c()Ljava/lang/String;

    move-result-object v3

    .line 59
    invoke-virtual {p1}, Lcom/ironsource/A;->h()Lcom/ironsource/H2;

    move-result-object v4

    invoke-virtual {v4}, Lcom/ironsource/H2;->l()I

    move-result v4

    .line 60
    invoke-virtual {p1}, Lcom/ironsource/A;->h()Lcom/ironsource/H2;

    move-result-object v5

    invoke-virtual {v5}, Lcom/ironsource/H2;->e()I

    move-result v5

    .line 61
    invoke-virtual {v0}, LoN0;->o()D

    move-result-wide v6

    .line 62
    invoke-virtual {v0}, LoN0;->n()Ljava/lang/String;

    move-result-object v8

    .line 63
    invoke-virtual {p1}, Lcom/ironsource/A;->x()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Lcom/ironsource/Sb$d;->c:Lcom/ironsource/Sb$d;

    :goto_0
    move-object v9, p1

    move v10, p2

    goto :goto_1

    .line 64
    :cond_0
    invoke-virtual {p1}, Lcom/ironsource/A;->w()Z

    move-result p1

    if-eqz p1, :cond_1

    sget-object p1, Lcom/ironsource/Sb$d;->d:Lcom/ironsource/Sb$d;

    goto :goto_0

    .line 65
    :cond_1
    sget-object p1, Lcom/ironsource/Sb$d;->b:Lcom/ironsource/Sb$d;

    goto :goto_0

    .line 66
    :goto_1
    invoke-direct/range {v1 .. v10}, Lcom/ironsource/Sb$c;-><init>(Ljava/lang/String;Ljava/lang/String;IIDLjava/lang/String;Lcom/ironsource/Sb$d;Z)V

    return-object v1
.end method

.method private final a(Lcom/ironsource/Sb$b;Lcom/ironsource/A;Lcom/ironsource/Tb$b$b;Lcom/ironsource/A;)Lcom/ironsource/Sb;
    .locals 9

    if-eqz p3, :cond_0

    .line 42
    iget-object v0, p0, Lcom/ironsource/Tb;->e:Lcom/ironsource/E4;

    invoke-interface {v0}, Lcom/ironsource/E4;->a()J

    move-result-wide v0

    invoke-virtual {p3}, Lcom/ironsource/Tb$b$b;->c()J

    move-result-wide v2

    sub-long/2addr v0, v2

    :goto_0
    move-wide v6, v0

    goto :goto_1

    :cond_0
    const-wide/16 v0, 0x0

    goto :goto_0

    .line 43
    :goto_1
    invoke-static {p2}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    if-eqz p3, :cond_1

    invoke-virtual {p3}, Lcom/ironsource/Tb$b$b;->a()Ljava/util/List;

    move-result-object p3

    goto :goto_2

    :cond_1
    const/4 p3, 0x0

    :goto_2
    if-nez p3, :cond_2

    sget-object p3, Ls00;->a:Ls00;

    :cond_2
    invoke-static {p3, p2}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p2

    .line 44
    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p3

    if-eqz p3, :cond_3

    goto :goto_3

    .line 45
    :cond_3
    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_4
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/A;

    if-ne v0, p4, :cond_4

    goto :goto_4

    .line 46
    :cond_5
    :goto_3
    invoke-static {p2, p4}, Ltz;->g1(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object p2

    .line 47
    :goto_4
    new-instance v8, Ljava/util/ArrayList;

    const/16 p3, 0xa

    invoke-static {p2, p3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result p3

    invoke-direct {v8, p3}, Ljava/util/ArrayList;-><init>(I)V

    .line 48
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_5
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_7

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    .line 49
    check-cast p3, Lcom/ironsource/A;

    if-ne p3, p4, :cond_6

    const/4 v0, 0x1

    goto :goto_6

    :cond_6
    const/4 v0, 0x0

    .line 50
    :goto_6
    invoke-direct {p0, p3, v0}, Lcom/ironsource/Tb;->a(Lcom/ironsource/A;Z)Lcom/ironsource/Sb$c;

    move-result-object p3

    .line 51
    invoke-virtual {v8, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    .line 52
    :cond_7
    new-instance v2, Lcom/ironsource/Sb;

    .line 53
    iget-object p2, p0, Lcom/ironsource/Tb;->a:Lcom/ironsource/Rb;

    invoke-virtual {p2}, Lcom/ironsource/Rb;->b()J

    move-result-wide v3

    move-object v5, p1

    .line 54
    invoke-direct/range {v2 .. v8}, Lcom/ironsource/Sb;-><init>(JLcom/ironsource/Sb$b;JLjava/util/List;)V

    return-object v2
.end method

.method private final a(Lcom/ironsource/A;Lcom/ironsource/A;Lcom/ironsource/Sb$b;Lcom/ironsource/Tb$b$b;)V
    .locals 1

    if-eqz p4, :cond_0

    .line 37
    invoke-virtual {p4}, Lcom/ironsource/Tb$b$b;->d()Lcom/ironsource/Wf$a;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ironsource/Wf$a;->a()V

    .line 38
    :cond_0
    sget-object v0, Lcom/ironsource/Tb$b$d;->a:Lcom/ironsource/Tb$b$d;

    iput-object v0, p0, Lcom/ironsource/Tb;->f:Lcom/ironsource/Tb$b;

    .line 39
    iget-object v0, p0, Lcom/ironsource/Tb;->c:Lcom/ironsource/Tb$a;

    .line 40
    invoke-direct {p0, p3, p1, p4, p2}, Lcom/ironsource/Tb;->a(Lcom/ironsource/Sb$b;Lcom/ironsource/A;Lcom/ironsource/Tb$b$b;Lcom/ironsource/A;)Lcom/ironsource/Sb;

    move-result-object p1

    .line 41
    invoke-interface {v0, p2, p1}, Lcom/ironsource/Tb$a;->a(Lcom/ironsource/A;Lcom/ironsource/Sb;)V

    return-void
.end method

.method private final a(Lcom/ironsource/Tb$b$b;)V
    .locals 6

    .line 2
    invoke-direct {p0}, Lcom/ironsource/Tb;->a()Lcom/ironsource/A;

    move-result-object v0

    .line 3
    invoke-virtual {p1}, Lcom/ironsource/Tb$b$b;->a()Ljava/util/List;

    move-result-object v1

    .line 4
    instance-of v2, v1, Ljava/util/Collection;

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ironsource/A;

    .line 6
    invoke-direct {p0, v2}, Lcom/ironsource/Tb;->b(Lcom/ironsource/A;)Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-direct {p0, v2}, Lcom/ironsource/Tb;->a(Lcom/ironsource/A;)I

    move-result v2

    invoke-direct {p0, v0}, Lcom/ironsource/Tb;->a(Lcom/ironsource/A;)I

    move-result v3

    if-ge v2, v3, :cond_1

    return-void

    .line 7
    :cond_2
    :goto_0
    invoke-virtual {p1}, Lcom/ironsource/Tb$b$b;->a()Ljava/util/List;

    move-result-object v1

    .line 8
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    .line 9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_8

    .line 10
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 11
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_3

    goto :goto_1

    .line 12
    :cond_3
    move-object v3, v2

    check-cast v3, Lcom/ironsource/A;

    .line 13
    invoke-direct {p0, v3}, Lcom/ironsource/Tb;->a(Lcom/ironsource/A;)I

    move-result v3

    .line 14
    :cond_4
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .line 15
    move-object v5, v4

    check-cast v5, Lcom/ironsource/A;

    .line 16
    invoke-direct {p0, v5}, Lcom/ironsource/Tb;->a(Lcom/ironsource/A;)I

    move-result v5

    if-le v3, v5, :cond_5

    move-object v2, v4

    move v3, v5

    .line 17
    :cond_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_4

    .line 18
    :goto_1
    check-cast v2, Lcom/ironsource/A;

    .line 19
    invoke-virtual {p1}, Lcom/ironsource/Tb$b$b;->b()Lcom/ironsource/A;

    move-result-object v1

    if-ne v0, v1, :cond_6

    sget-object v1, Lcom/ironsource/Sb$b;->g:Lcom/ironsource/Sb$b;

    goto :goto_2

    .line 20
    :cond_6
    invoke-direct {p0, v0}, Lcom/ironsource/Tb;->a(Lcom/ironsource/A;)I

    move-result v1

    invoke-direct {p0, v2}, Lcom/ironsource/Tb;->a(Lcom/ironsource/A;)I

    move-result v2

    if-gt v1, v2, :cond_7

    sget-object v1, Lcom/ironsource/Sb$b;->c:Lcom/ironsource/Sb$b;

    goto :goto_2

    .line 21
    :cond_7
    sget-object v1, Lcom/ironsource/Sb$b;->e:Lcom/ironsource/Sb$b;

    .line 22
    :goto_2
    invoke-virtual {p1}, Lcom/ironsource/Tb$b$b;->b()Lcom/ironsource/A;

    move-result-object v2

    invoke-direct {p0, v2, v0, v1, p1}, Lcom/ironsource/Tb;->a(Lcom/ironsource/A;Lcom/ironsource/A;Lcom/ironsource/Sb$b;Lcom/ironsource/Tb$b$b;)V

    return-void

    .line 23
    :cond_8
    new-instance p1, Ljava/util/NoSuchElementException;

    invoke-direct {p1}, Ljava/util/NoSuchElementException;-><init>()V

    throw p1
.end method

.method private static final a(Lcom/ironsource/Tb;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ironsource/Tb;->c()V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/Tb;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/Tb;->a(Lcom/ironsource/Tb;)V

    return-void
.end method

.method private final b(Lcom/ironsource/A;)Z
    .locals 2

    .line 7
    iget-object v0, p0, Lcom/ironsource/Tb;->g:Ljava/util/List;

    .line 8
    instance-of v1, v0, Ljava/util/Collection;

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ironsource/A;

    if-ne v1, p1, :cond_1

    goto :goto_1

    .line 10
    :cond_2
    :goto_0
    invoke-virtual {p1}, Lcom/ironsource/A;->w()Z

    move-result p1

    if-nez p1, :cond_3

    const/4 p1, 0x1

    return p1

    :cond_3
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method private final c()V
    .locals 4

    .line 3
    iget-object v0, p0, Lcom/ironsource/Tb;->f:Lcom/ironsource/Tb$b;

    instance-of v1, v0, Lcom/ironsource/Tb$b$b;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/ironsource/Tb$b$b;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    return-void

    .line 4
    :cond_1
    invoke-direct {p0}, Lcom/ironsource/Tb;->a()Lcom/ironsource/A;

    move-result-object v1

    .line 5
    invoke-virtual {v0}, Lcom/ironsource/Tb$b$b;->b()Lcom/ironsource/A;

    move-result-object v2

    if-ne v1, v2, :cond_2

    sget-object v2, Lcom/ironsource/Sb$b;->f:Lcom/ironsource/Sb$b;

    goto :goto_1

    .line 6
    :cond_2
    sget-object v2, Lcom/ironsource/Sb$b;->d:Lcom/ironsource/Sb$b;

    .line 7
    :goto_1
    invoke-virtual {v0}, Lcom/ironsource/Tb$b$b;->b()Lcom/ironsource/A;

    move-result-object v3

    invoke-direct {p0, v3, v1, v2, v0}, Lcom/ironsource/Tb;->a(Lcom/ironsource/A;Lcom/ironsource/A;Lcom/ironsource/Sb$b;Lcom/ironsource/Tb$b$b;)V

    return-void
.end method

.method private final e(Lcom/ironsource/A;)V
    .locals 8

    iget-object v0, p0, Lcom/ironsource/Tb;->b:Ljava/util/List;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lcom/ironsource/A;

    invoke-direct {p0, v2}, Lcom/ironsource/Tb;->b(Lcom/ironsource/A;)Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-direct {p0, v2}, Lcom/ironsource/Tb;->a(Lcom/ironsource/A;)I

    move-result v2

    invoke-direct {p0, p1}, Lcom/ironsource/Tb;->a(Lcom/ironsource/A;)I

    move-result v4

    if-ge v2, v4, :cond_0

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-direct {p0}, Lcom/ironsource/Tb;->a()Lcom/ironsource/A;

    move-result-object v0

    sget-object v1, Lcom/ironsource/Sb$b;->b:Lcom/ironsource/Sb$b;

    const/4 v2, 0x0

    invoke-direct {p0, p1, v0, v1, v2}, Lcom/ironsource/Tb;->a(Lcom/ironsource/A;Lcom/ironsource/A;Lcom/ironsource/Sb$b;Lcom/ironsource/Tb$b$b;)V

    return-void

    :cond_2
    iget-object v0, p0, Lcom/ironsource/Tb;->e:Lcom/ironsource/E4;

    invoke-interface {v0}, Lcom/ironsource/E4;->a()J

    move-result-wide v4

    iget-object v0, p0, Lcom/ironsource/Tb;->d:Lcom/ironsource/Wf;

    new-instance v1, LeA1;

    const/16 v2, 0x16

    invoke-direct {v1, p0, v2}, LeA1;-><init>(Ljava/lang/Object;I)V

    sget-object v2, LZX;->b:LYX;

    iget-object v2, p0, Lcom/ironsource/Tb;->a:Lcom/ironsource/Rb;

    invoke-virtual {v2}, Lcom/ironsource/Rb;->b()J

    move-result-wide v6

    sget-object v2, LdY;->d:LdY;

    invoke-static {v6, v7, v2}, LY51;->U(JLdY;)J

    move-result-wide v6

    invoke-interface {v0, v1, v6, v7}, Lcom/ironsource/Wf;->b(Ljava/lang/Runnable;J)Lcom/ironsource/Wf$a;

    move-result-object v6

    new-instance v1, Lcom/ironsource/Tb$b$b;

    move-object v2, p1

    invoke-direct/range {v1 .. v6}, Lcom/ironsource/Tb$b$b;-><init>(Lcom/ironsource/A;Ljava/util/List;JLcom/ironsource/Wf$a;)V

    iput-object v1, p0, Lcom/ironsource/Tb;->f:Lcom/ironsource/Tb$b;

    return-void
.end method


# virtual methods
.method public final b()V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/ironsource/Tb;->f:Lcom/ironsource/Tb$b;

    .line 3
    sget-object v1, Lcom/ironsource/Tb$b$d;->a:Lcom/ironsource/Tb$b$d;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "cancel ignored, grace already resolved"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    .line 5
    :cond_0
    instance-of v1, v0, Lcom/ironsource/Tb$b$b;

    if-eqz v1, :cond_1

    check-cast v0, Lcom/ironsource/Tb$b$b;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lcom/ironsource/Tb$b$b;->d()Lcom/ironsource/Wf$a;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lcom/ironsource/Wf$a;->a()V

    .line 6
    :cond_2
    sget-object v0, Lcom/ironsource/Tb$b$a;->a:Lcom/ironsource/Tb$b$a;

    iput-object v0, p0, Lcom/ironsource/Tb;->f:Lcom/ironsource/Tb$b;

    return-void
.end method

.method public final c(Lcom/ironsource/A;)V
    .locals 1

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p1, p0, Lcom/ironsource/Tb;->f:Lcom/ironsource/Tb$b;

    instance-of v0, p1, Lcom/ironsource/Tb$b$b;

    if-eqz v0, :cond_0

    check-cast p1, Lcom/ironsource/Tb$b$b;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_1

    return-void

    .line 2
    :cond_1
    invoke-direct {p0, p1}, Lcom/ironsource/Tb;->a(Lcom/ironsource/Tb$b$b;)V

    return-void
.end method

.method public final d(Lcom/ironsource/A;)V
    .locals 3

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/Tb;->f:Lcom/ironsource/Tb$b;

    sget-object v1, Lcom/ironsource/Tb$b$c;->a:Lcom/ironsource/Tb$b$c;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v0, p0, Lcom/ironsource/Tb;->g:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-direct {p0, p1}, Lcom/ironsource/Tb;->e(Lcom/ironsource/A;)V

    return-void

    :cond_0
    instance-of v1, v0, Lcom/ironsource/Tb$b$b;

    if-eqz v1, :cond_1

    iget-object v1, p0, Lcom/ironsource/Tb;->g:Ljava/util/List;

    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    check-cast v0, Lcom/ironsource/Tb$b$b;

    invoke-direct {p0, v0}, Lcom/ironsource/Tb;->a(Lcom/ironsource/Tb$b$b;)V

    return-void

    :cond_1
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p1}, Lcom/ironsource/A;->q()Ljava/lang/String;

    move-result-object p1

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "load success of "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " ignored"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void
.end method
