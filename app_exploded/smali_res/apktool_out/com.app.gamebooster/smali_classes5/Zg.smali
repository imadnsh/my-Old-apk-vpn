.class public final LZg;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LLg0;

.field public final synthetic i:Landroid/content/Context;

.field public final synthetic j:LLg;


# direct methods
.method public constructor <init>(LLg;LyF;LLg0;Landroid/content/Context;)V
    .locals 0

    iput-object p3, p0, LZg;->h:LLg0;

    iput-object p4, p0, LZg;->i:Landroid/content/Context;

    iput-object p1, p0, LZg;->j:LLg;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, LZg;

    iget-object v1, p0, LZg;->i:Landroid/content/Context;

    iget-object v2, p0, LZg;->j:LLg;

    iget-object v3, p0, LZg;->h:LLg0;

    invoke-direct {v0, v2, p2, v3, v1}, LZg;-><init>(LLg;LyF;LLg0;Landroid/content/Context;)V

    iput-object p1, v0, LZg;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lzs1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LZg;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LZg;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LZg;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LZg;->f:I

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

    iget-object p1, p0, LZg;->g:Ljava/lang/Object;

    check-cast p1, Lzs1;

    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v3, 0x0

    invoke-direct {v1, v3}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    new-instance v4, LYg;

    invoke-direct {v4, v1, p1}, LYg;-><init>(Ljava/util/concurrent/atomic/AtomicReference;Lzs1;)V

    new-instance p1, LWg;

    iget-object v1, p0, LZg;->i:Landroid/content/Context;

    iget-object v5, p0, LZg;->j:LLg;

    iget-object v6, p0, LZg;->h:LLg0;

    invoke-direct {p1, v5, v3, v6, v1}, LWg;-><init>(LLg;LyF;LLg0;Landroid/content/Context;)V

    iput v2, p0, LZg;->f:I

    invoke-static {v4, p1, p0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
