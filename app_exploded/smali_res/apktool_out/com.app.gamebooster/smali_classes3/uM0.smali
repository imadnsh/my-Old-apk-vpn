.class public final LuM0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LxM0;

.field public final synthetic i:I


# direct methods
.method public constructor <init>(LxM0;ILyF;)V
    .locals 0

    iput-object p1, p0, LuM0;->h:LxM0;

    iput p2, p0, LuM0;->i:I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LuM0;

    iget-object v1, p0, LuM0;->h:LxM0;

    iget v2, p0, LuM0;->i:I

    invoke-direct {v0, v1, v2, p2}, LuM0;-><init>(LxM0;ILyF;)V

    iput-object p1, v0, LuM0;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LFN1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LuM0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LuM0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LuM0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LuM0;->f:I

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

    iget-object p1, p0, LuM0;->g:Ljava/lang/Object;

    check-cast p1, LFN1;

    new-instance v1, LrM0;

    const/4 v3, 0x0

    iget-object v4, p0, LuM0;->h:LxM0;

    invoke-direct {v1, p1, v4, v3}, LrM0;-><init>(LFN1;LdO1;I)V

    iget-object p1, v4, LxM0;->f:LOl1;

    invoke-virtual {p1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LoM0;

    iget-object p1, p1, LoM0;->i:LcR;

    iput v2, p0, LuM0;->f:I

    iget v2, p0, LuM0;->i:I

    const/16 v3, 0x64

    invoke-static {v1, v2, v3, p1, p0}, LYL0;->a(LrM0;IILcR;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
