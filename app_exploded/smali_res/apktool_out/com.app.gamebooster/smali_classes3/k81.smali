.class public final Lk81;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LvQ;

.field public g:LuQ;

.field public h:Lg81;

.field public i:Lg81;

.field public j:I

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:LT41;

.field public final synthetic n:Z


# direct methods
.method public constructor <init>(LyF;LT41;Ljava/lang/String;Z)V
    .locals 0

    iput-object p3, p0, Lk81;->l:Ljava/lang/String;

    iput-object p2, p0, Lk81;->m:LT41;

    iput-boolean p4, p0, Lk81;->n:Z

    const/4 p2, 0x2

    invoke-direct {p0, p2, p1}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, Lk81;

    iget-object v1, p0, Lk81;->m:LT41;

    iget-boolean v2, p0, Lk81;->n:Z

    iget-object v3, p0, Lk81;->l:Ljava/lang/String;

    invoke-direct {v0, p2, v1, v3, v2}, Lk81;-><init>(LyF;LT41;Ljava/lang/String;Z)V

    iput-object p1, v0, Lk81;->k:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lk81;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lk81;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lk81;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget-object v0, p0, Lk81;->k:Ljava/lang/Object;

    check-cast v0, LSG;

    sget-object v1, LTG;->a:LTG;

    iget v2, p0, Lk81;->j:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v5, :cond_2

    if-eq v2, v4, :cond_1

    if-ne v2, v3, :cond_0

    iget-object v0, p0, Lk81;->i:Lg81;

    iget-object v1, p0, Lk81;->h:Lg81;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v0, p0, Lk81;->h:Lg81;

    iget-object v2, p0, Lk81;->g:LuQ;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    iget-object v0, p0, Lk81;->g:LuQ;

    iget-object v2, p0, Lk81;->f:LvQ;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Lj81;

    iget-object v2, p0, Lk81;->m:LT41;

    iget-boolean v7, p0, Lk81;->n:Z

    invoke-direct {p1, v2, v7, v6}, Lj81;-><init>(LT41;ZLyF;)V

    invoke-static {v0, p1}, Lth0;->c(LSG;Lkotlin/jvm/functions/Function2;)LvQ;

    move-result-object p1

    new-instance v8, Lh81;

    invoke-direct {v8, v2, v7, v6}, Lh81;-><init>(LT41;ZLyF;)V

    invoke-static {v0, v8}, Lth0;->c(LSG;Lkotlin/jvm/functions/Function2;)LvQ;

    move-result-object v8

    iget-object v9, p0, Lk81;->l:Ljava/lang/String;

    if-eqz v9, :cond_4

    new-instance v10, Li81;

    invoke-direct {v10, v6, v2, v9, v7}, Li81;-><init>(LyF;LT41;Ljava/lang/String;Z)V

    invoke-static {v0, v10}, Lth0;->c(LSG;Lkotlin/jvm/functions/Function2;)LvQ;

    move-result-object v0

    goto :goto_0

    :cond_4
    move-object v0, v6

    :goto_0
    iput-object v6, p0, Lk81;->k:Ljava/lang/Object;

    iput-object v8, p0, Lk81;->f:LvQ;

    iput-object v0, p0, Lk81;->g:LuQ;

    iput v5, p0, Lk81;->j:I

    invoke-virtual {p1, p0}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    goto :goto_3

    :cond_5
    move-object v2, v8

    :goto_1
    check-cast p1, Lg81;

    iput-object v6, p0, Lk81;->k:Ljava/lang/Object;

    iput-object v6, p0, Lk81;->f:LvQ;

    iput-object v0, p0, Lk81;->g:LuQ;

    iput-object p1, p0, Lk81;->h:Lg81;

    iput v4, p0, Lk81;->j:I

    invoke-interface {v2, p0}, LuQ;->G(LAF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_6

    goto :goto_3

    :cond_6
    move-object v11, v0

    move-object v0, p1

    move-object p1, v2

    move-object v2, v11

    :goto_2
    check-cast p1, Lg81;

    if-eqz v2, :cond_8

    iput-object v6, p0, Lk81;->k:Ljava/lang/Object;

    iput-object v6, p0, Lk81;->f:LvQ;

    iput-object v6, p0, Lk81;->g:LuQ;

    iput-object v0, p0, Lk81;->h:Lg81;

    iput-object p1, p0, Lk81;->i:Lg81;

    iput v3, p0, Lk81;->j:I

    invoke-interface {v2, p0}, LuQ;->G(LAF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_7

    :goto_3
    return-object v1

    :cond_7
    move-object v1, v0

    move-object v0, p1

    move-object p1, v2

    :goto_4
    move-object v6, p1

    check-cast v6, Lg81;

    move-object p1, v0

    move-object v0, v1

    :cond_8
    new-instance v1, Lf81;

    invoke-direct {v1, v0, p1, v6}, Lf81;-><init>(Lg81;Lg81;Lg81;)V

    return-object v1
.end method
