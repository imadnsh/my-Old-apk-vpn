.class public final Lr11;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/List;


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 0

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    iput-object p1, p0, Lr11;->a:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Ljd2;)V
    .locals 11

    const-string v0, "trackers"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lqn;

    .line 2
    iget-object v1, p1, Ljd2;->a:LjE;

    const/4 v2, 0x0

    .line 3
    invoke-direct {v0, v1, v2}, Lqn;-><init>(LjE;I)V

    .line 4
    new-instance v1, Lqn;

    .line 5
    iget-object v3, p1, Ljd2;->b:Lrn;

    .line 6
    invoke-direct {v1, v3}, Lqn;-><init>(Lrn;)V

    .line 7
    new-instance v3, Lqn;

    .line 8
    iget-object v4, p1, Ljd2;->d:LjE;

    const/4 v5, 0x4

    .line 9
    invoke-direct {v3, v4, v5}, Lqn;-><init>(LjE;I)V

    .line 10
    new-instance v4, Lqn;

    .line 11
    iget-object p1, p1, Ljd2;->c:LjE;

    const/4 v6, 0x2

    .line 12
    invoke-direct {v4, p1, v6}, Lqn;-><init>(LjE;I)V

    .line 13
    new-instance v7, Lqn;

    const/4 v8, 0x3

    invoke-direct {v7, p1, v8}, Lqn;-><init>(LjE;I)V

    .line 14
    new-instance v9, LZ71;

    invoke-direct {v9, p1}, LZ71;-><init>(LjE;)V

    .line 15
    new-instance v10, LY71;

    invoke-direct {v10, p1}, LY71;-><init>(LjE;)V

    const/4 p1, 0x7

    new-array p1, p1, [LVD;

    aput-object v0, p1, v2

    const/4 v0, 0x1

    aput-object v1, p1, v0

    aput-object v3, p1, v6

    aput-object v4, p1, v8

    aput-object v7, p1, v5

    const/4 v0, 0x5

    aput-object v9, p1, v0

    const/4 v0, 0x6

    aput-object v10, p1, v0

    .line 16
    invoke-static {p1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    iput-object p1, p0, Lr11;->a:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public a(Lpv2;)Z
    .locals 9

    iget-object v0, p0, Lr11;->a:Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LVD;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3, p1}, LVD;->b(Lpv2;)Z

    move-result v4

    if-eqz v4, :cond_0

    iget-object v4, v3, LVD;->a:LjE;

    invoke-virtual {v4}, LjE;->g()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v3, v4}, LVD;->c(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    sget-object v7, LJu2;->a:Ljava/lang/String;

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v2, "Work "

    invoke-direct {v8, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p1, p1, Lpv2;->a:Ljava/lang/String;

    invoke-virtual {v8, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " constrained by "

    invoke-virtual {v8, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v5, LLj1;->J:LLj1;

    const/16 v6, 0x1f

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v8, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v7, p1}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    return p1
.end method
