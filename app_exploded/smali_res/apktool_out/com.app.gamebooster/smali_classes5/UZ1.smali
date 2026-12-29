.class public final LUZ1;
.super LP32;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public f:I

.field public synthetic g:LA90;

.field public synthetic h:I

.field public final synthetic i:LWZ1;


# direct methods
.method public constructor <init>(LWZ1;LyF;)V
    .locals 0

    iput-object p1, p0, LUZ1;->i:LWZ1;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, LA90;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    check-cast p3, LyF;

    new-instance v0, LUZ1;

    iget-object v1, p0, LUZ1;->i:LWZ1;

    invoke-direct {v0, v1, p3}, LUZ1;-><init>(LWZ1;LyF;)V

    iput-object p1, v0, LUZ1;->g:LA90;

    iput p2, v0, LUZ1;->h:I

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {v0, p1}, LUZ1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LUZ1;->f:I

    const/4 v2, 0x5

    const/4 v3, 0x4

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v1, :cond_5

    if-eq v1, v6, :cond_4

    if-eq v1, v5, :cond_3

    if-eq v1, v4, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LUZ1;->g:LA90;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_2
    iget-object v1, p0, LUZ1;->g:LA90;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    iget-object v1, p0, LUZ1;->g:LA90;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    :goto_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_5

    :cond_5
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v1, p0, LUZ1;->g:LA90;

    iget p1, p0, LUZ1;->h:I

    if-lez p1, :cond_6

    sget-object p1, LET1;->a:LET1;

    iput v6, p0, LUZ1;->f:I

    invoke-interface {v1, p1, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_a

    goto :goto_4

    :cond_6
    iput-object v1, p0, LUZ1;->g:LA90;

    iput v5, p0, LUZ1;->f:I

    const-wide/16 v5, 0x0

    invoke-static {v5, v6, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    goto :goto_4

    :cond_7
    :goto_1
    sget-object p1, LET1;->b:LET1;

    iput-object v1, p0, LUZ1;->g:LA90;

    iput v4, p0, LUZ1;->f:I

    invoke-interface {v1, p1, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_8

    goto :goto_4

    :cond_8
    :goto_2
    iput-object v1, p0, LUZ1;->g:LA90;

    iput v3, p0, LUZ1;->f:I

    const-wide v3, 0x7fffffffffffffffL

    invoke-static {v3, v4, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_9

    goto :goto_4

    :cond_9
    :goto_3
    sget-object p1, LET1;->c:LET1;

    const/4 v3, 0x0

    iput-object v3, p0, LUZ1;->g:LA90;

    iput v2, p0, LUZ1;->f:I

    invoke-interface {v1, p1, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_a

    :goto_4
    return-object v0

    :cond_a
    :goto_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
