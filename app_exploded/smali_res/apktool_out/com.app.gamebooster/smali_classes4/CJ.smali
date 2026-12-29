.class public final LCJ;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/util/List;


# direct methods
.method public constructor <init>(Ljava/util/List;LyF;)V
    .locals 0

    iput-object p1, p0, LCJ;->h:Ljava/util/List;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LCJ;

    iget-object v1, p0, LCJ;->h:Ljava/util/List;

    invoke-direct {v0, v1, p2}, LCJ;-><init>(Ljava/util/List;LyF;)V

    iput-object p1, v0, LCJ;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LWJ;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LCJ;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LCJ;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LCJ;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LCJ;->f:I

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

    iget-object p1, p0, LCJ;->g:Ljava/lang/Object;

    check-cast p1, LWJ;

    iput v2, p0, LCJ;->f:I

    iget-object v1, p0, LCJ;->h:Ljava/util/List;

    invoke-static {v1, p1, p0}, LGz0;->u(Ljava/util/List;LWJ;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
