.class public final LFv;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LIv;

.field public final synthetic h:LA90;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LIv;LA90;Ljava/lang/Object;LyF;)V
    .locals 0

    iput-object p1, p0, LFv;->g:LIv;

    iput-object p2, p0, LFv;->h:LA90;

    iput-object p3, p0, LFv;->i:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LFv;

    iget-object v0, p0, LFv;->h:LA90;

    iget-object v1, p0, LFv;->i:Ljava/lang/Object;

    iget-object v2, p0, LFv;->g:LIv;

    invoke-direct {p1, v2, v0, v1, p2}, LFv;-><init>(LIv;LA90;Ljava/lang/Object;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LFv;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LFv;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LFv;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LFv;->f:I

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

    iget-object p1, p0, LFv;->g:LIv;

    iget-object p1, p1, LIv;->e:LP32;

    iput v2, p0, LFv;->f:I

    iget-object v1, p0, LFv;->h:LA90;

    iget-object v2, p0, LFv;->i:Ljava/lang/Object;

    invoke-interface {p1, v1, v2, p0}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
