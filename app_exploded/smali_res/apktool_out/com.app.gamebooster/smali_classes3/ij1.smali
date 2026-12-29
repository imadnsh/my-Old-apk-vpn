.class public final Lij1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:J


# direct methods
.method public constructor <init>(JLyF;)V
    .locals 0

    iput-wide p1, p0, Lij1;->h:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, Lij1;

    iget-wide v1, p0, Lij1;->h:J

    invoke-direct {v0, v1, v2, p2}, Lij1;-><init>(JLyF;)V

    iput-object p1, v0, Lij1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LA90;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lij1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lij1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lij1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget-object v0, p0, Lij1;->g:Ljava/lang/Object;

    check-cast v0, LA90;

    sget-object v1, LTG;->a:LTG;

    iget v2, p0, Lij1;->f:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-eq v2, v4, :cond_1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    :goto_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :cond_3
    invoke-interface {p0}, LyF;->getContext()LHG;

    move-result-object p1

    invoke-static {p1}, Luh0;->C(LHG;)Z

    move-result p1

    sget-object v2, LTi2;->a:LTi2;

    if-eqz p1, :cond_5

    iput-object v0, p0, Lij1;->g:Ljava/lang/Object;

    iput v4, p0, Lij1;->f:I

    invoke-interface {v0, v2, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    iput-object v0, p0, Lij1;->g:Ljava/lang/Object;

    iput v3, p0, Lij1;->f:I

    iget-wide v5, p0, Lij1;->h:J

    invoke-static {v5, v6, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    :goto_2
    return-object v1

    :cond_5
    return-object v2
.end method
