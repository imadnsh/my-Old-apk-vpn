.class public final LWb;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:LMb;

.field public final synthetic i:LV31;

.field public final synthetic j:LV31;


# direct methods
.method public constructor <init>(Ljava/lang/Object;LMb;LV31;LV31;LyF;)V
    .locals 0

    iput-object p1, p0, LWb;->g:Ljava/lang/Object;

    iput-object p2, p0, LWb;->h:LMb;

    iput-object p3, p0, LWb;->i:LV31;

    iput-object p4, p0, LWb;->j:LV31;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LWb;

    iget-object v3, p0, LWb;->i:LV31;

    iget-object v4, p0, LWb;->j:LV31;

    iget-object v1, p0, LWb;->g:Ljava/lang/Object;

    iget-object v2, p0, LWb;->h:LMb;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LWb;-><init>(Ljava/lang/Object;LMb;LV31;LV31;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LWb;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LWb;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LWb;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LWb;->f:I

    iget-object v2, p0, LWb;->h:LMb;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, v2, LMb;->e:LOl1;

    invoke-virtual {p1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p1

    iget-object v1, p0, LWb;->g:Ljava/lang/Object;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    sget-object p1, LYb;->a:LMY1;

    iget-object p1, p0, LWb;->i:LV31;

    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lid;

    iput v3, p0, LWb;->f:I

    invoke-static {v2, v1, p1, p0}, LMb;->c(LMb;Ljava/lang/Object;Lid;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LYb;->a:LMY1;

    iget-object p1, p0, LWb;->j:LV31;

    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lkotlin/jvm/functions/Function1;

    if-eqz p1, :cond_3

    invoke-virtual {v2}, LMb;->d()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
