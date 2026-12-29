.class public final LJN0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LKN0;


# direct methods
.method public constructor <init>(LKN0;LyF;)V
    .locals 0

    iput-object p1, p0, LJN0;->g:LKN0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LJN0;

    iget-object v1, p0, LJN0;->g:LKN0;

    invoke-direct {v0, v1, p2}, LJN0;-><init>(LKN0;LyF;)V

    iput-object p1, v0, LJN0;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LJN0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LJN0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LJN0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LJN0;->f:Ljava/lang/Object;

    check-cast p1, LSG;

    iget-object v0, p0, LJN0;->g:LKN0;

    iget-object v1, v0, LKN0;->a:LHN0;

    move-object v2, v1

    check-cast v2, LZN0;

    iget-object v2, v2, LZN0;->d:LFN0;

    sget-object v3, LFN0;->b:LFN0;

    invoke-virtual {v2, v3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v2

    if-ltz v2, :cond_0

    invoke-virtual {v1, v0}, LHN0;->a(LWN0;)V

    goto :goto_0

    :cond_0
    invoke-interface {p1}, LSG;->getCoroutineContext()LHG;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {p1, v0}, Luh0;->j(LHG;Ljava/util/concurrent/CancellationException;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
