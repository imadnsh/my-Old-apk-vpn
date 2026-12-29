.class public final LmA;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Ly90;

.field public final synthetic h:LHG;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lws1;

.field public final synthetic k:LA90;

.field public final synthetic l:LP32;

.field public final synthetic m:LaB0;


# direct methods
.method public constructor <init>(Ly90;LHG;Ljava/lang/Object;Lws1;LA90;LHe0;LaB0;LyF;)V
    .locals 0

    iput-object p1, p0, LmA;->g:Ly90;

    iput-object p2, p0, LmA;->h:LHG;

    iput-object p3, p0, LmA;->i:Ljava/lang/Object;

    iput-object p4, p0, LmA;->j:Lws1;

    iput-object p5, p0, LmA;->k:LA90;

    check-cast p6, LP32;

    iput-object p6, p0, LmA;->l:LP32;

    iput-object p7, p0, LmA;->m:LaB0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p8}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 9

    new-instance v0, LmA;

    iget-object v6, p0, LmA;->l:LP32;

    iget-object v7, p0, LmA;->m:LaB0;

    iget-object v1, p0, LmA;->g:Ly90;

    iget-object v2, p0, LmA;->h:LHG;

    iget-object v3, p0, LmA;->i:Ljava/lang/Object;

    iget-object v4, p0, LmA;->j:Lws1;

    iget-object v5, p0, LmA;->k:LA90;

    move-object v8, p2

    invoke-direct/range {v0 .. v8}, LmA;-><init>(Ly90;LHG;Ljava/lang/Object;Lws1;LA90;LHe0;LaB0;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LTi2;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LmA;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LmA;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LmA;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LmA;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v3, LlA;

    iget-object v8, p0, LmA;->l:LP32;

    iget-object v9, p0, LmA;->m:LaB0;

    iget-object v4, p0, LmA;->h:LHG;

    iget-object v5, p0, LmA;->i:Ljava/lang/Object;

    iget-object v6, p0, LmA;->j:Lws1;

    iget-object v7, p0, LmA;->k:LA90;

    invoke-direct/range {v3 .. v9}, LlA;-><init>(LHG;Ljava/lang/Object;Lws1;LA90;LHe0;LaB0;)V

    iput v2, p0, LmA;->f:I

    iget-object p1, p0, LmA;->g:Ly90;

    invoke-interface {p1, v3, p0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
