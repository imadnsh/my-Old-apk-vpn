.class public final LFJ;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ljava/util/Iterator;

.field public g:LBJ;

.field public h:Ljava/lang/Object;

.field public i:I

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/util/List;

.field public final synthetic l:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/util/ArrayList;LyF;)V
    .locals 0

    iput-object p1, p0, LFJ;->k:Ljava/util/List;

    iput-object p2, p0, LFJ;->l:Ljava/util/ArrayList;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LFJ;

    iget-object v1, p0, LFJ;->k:Ljava/util/List;

    iget-object v2, p0, LFJ;->l:Ljava/util/ArrayList;

    invoke-direct {v0, v1, v2, p2}, LFJ;-><init>(Ljava/util/List;Ljava/util/ArrayList;LyF;)V

    iput-object p1, v0, LFJ;->j:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LFJ;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LFJ;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LFJ;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LFJ;->i:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v1, p0, LFJ;->f:Ljava/util/Iterator;

    iget-object v4, p0, LFJ;->j:Ljava/lang/Object;

    check-cast v4, Ljava/util/List;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LFJ;->h:Ljava/lang/Object;

    iget-object v4, p0, LFJ;->g:LBJ;

    iget-object v5, p0, LFJ;->f:Ljava/util/Iterator;

    iget-object v6, p0, LFJ;->j:Ljava/lang/Object;

    check-cast v6, Ljava/util/List;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v8, v6

    move-object v6, v4

    move-object v4, v8

    goto :goto_1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LFJ;->j:Ljava/lang/Object;

    iget-object v1, p0, LFJ;->k:Ljava/util/List;

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    iget-object v4, p0, LFJ;->l:Ljava/util/ArrayList;

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LBJ;

    iput-object v4, p0, LFJ;->j:Ljava/lang/Object;

    iput-object v1, p0, LFJ;->f:Ljava/util/Iterator;

    iput-object v5, p0, LFJ;->g:LBJ;

    iput-object p1, p0, LFJ;->h:Ljava/lang/Object;

    iput v3, p0, LFJ;->i:I

    invoke-interface {v5, p1, p0}, LBJ;->shouldMigrate(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v0, :cond_3

    goto :goto_2

    :cond_3
    move-object v8, v1

    move-object v1, p1

    move-object p1, v6

    move-object v6, v5

    move-object v5, v8

    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_5

    new-instance p1, LEJ;

    const/4 v7, 0x0

    invoke-direct {p1, v6, v7}, LEJ;-><init>(LBJ;LyF;)V

    invoke-interface {v4, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iput-object v4, p0, LFJ;->j:Ljava/lang/Object;

    iput-object v5, p0, LFJ;->f:Ljava/util/Iterator;

    iput-object v7, p0, LFJ;->g:LBJ;

    iput-object v7, p0, LFJ;->h:Ljava/lang/Object;

    iput v2, p0, LFJ;->i:I

    invoke-interface {v6, v1, p0}, LBJ;->migrate(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    :goto_2
    return-object v0

    :cond_4
    :goto_3
    move-object v1, v5

    goto :goto_0

    :cond_5
    move-object p1, v1

    goto :goto_3

    :cond_6
    return-object p1
.end method
