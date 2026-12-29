.class public final LRg0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/util/Set;


# direct methods
.method public constructor <init>(Ljava/util/Set;LyF;)V
    .locals 0

    iput-object p1, p0, LRg0;->g:Ljava/util/Set;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LRg0;

    iget-object v1, p0, LRg0;->g:Ljava/util/Set;

    invoke-direct {v0, v1, p2}, LRg0;-><init>(Ljava/util/Set;LyF;)V

    iput-object p1, v0, LRg0;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lbr1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LRg0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LRg0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LRg0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LRg0;->f:Ljava/lang/Object;

    check-cast p1, Lbr1;

    sget-object v0, LVg0;->g:LZq1;

    invoke-virtual {p1, v0}, Lbr1;->b(LZq1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    move-object v1, v0

    check-cast v1, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Ljava/lang/String;

    iget-object v5, p0, LRg0;->g:Ljava/util/Set;

    invoke-interface {v5, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_3

    :goto_1
    return-object p1

    :cond_3
    invoke-virtual {p1}, Lbr1;->c()LI31;

    move-result-object p1

    sget-object v1, LVg0;->g:LZq1;

    invoke-static {v0, v2}, LlS1;->s0(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    invoke-virtual {p1, v1, v0}, LI31;->g(LZq1;Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    sget-object v2, LVg0;->d:LOg0;

    invoke-static {v2, v1}, LOg0;->a(LOg0;Ljava/lang/String;)LZq1;

    move-result-object v1

    invoke-virtual {p1, v1}, LI31;->f(LZq1;)V

    goto :goto_2

    :cond_4
    invoke-virtual {p1}, Lbr1;->d()LI31;

    move-result-object p1

    return-object p1
.end method
