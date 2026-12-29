.class public final Luv;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LA90;

.field public final synthetic i:Lwv;


# direct methods
.method public constructor <init>(LA90;Lwv;LyF;)V
    .locals 0

    iput-object p1, p0, Luv;->h:LA90;

    iput-object p2, p0, Luv;->i:Lwv;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, Luv;

    iget-object v1, p0, Luv;->h:LA90;

    iget-object v2, p0, Luv;->i:Lwv;

    invoke-direct {v0, v1, v2, p2}, Luv;-><init>(LA90;Lwv;LyF;)V

    iput-object p1, v0, Luv;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Luv;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Luv;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Luv;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Luv;->f:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Luv;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    iget-object v1, p0, Luv;->i:Lwv;

    invoke-virtual {v1, p1}, Lwv;->h(LSG;)Lws1;

    move-result-object p1

    iput v3, p0, Luv;->f:I

    iget-object v1, p0, Luv;->h:LA90;

    invoke-static {v1, p1, v3, p0}, LYI;->i(LA90;LAD1;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    return-object v2
.end method
