.class public final LcK;
.super LP32;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic f:I

.field public g:I

.field public synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILyF;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LcK;->f:I

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method

.method public constructor <init>(LAK;LyF;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LcK;->f:I

    .line 2
    iput-object p1, p0, LcK;->h:Ljava/lang/Object;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LcK;->f:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lo70;

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p3, LyF;

    new-instance p2, LcK;

    const/4 v0, 0x3

    invoke-direct {p2, v0, p3}, LcK;-><init>(ILyF;)V

    iput-object p1, p2, LcK;->h:Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {p2, p1}, LcK;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, LA90;

    check-cast p2, Ljava/lang/Throwable;

    check-cast p3, LyF;

    new-instance p1, LcK;

    iget-object p2, p0, LcK;->h:Ljava/lang/Object;

    check-cast p2, LAK;

    invoke-direct {p1, p2, p3}, LcK;-><init>(LAK;LyF;)V

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LcK;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LcK;->f:I

    packed-switch v0, :pswitch_data_0

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LcK;->g:I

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

    iget-object p1, p0, LcK;->h:Ljava/lang/Object;

    check-cast p1, Lo70;

    iput v2, p0, LcK;->g:I

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, p0}, Lo70;->a(Lo70;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    move-object p1, v0

    :cond_2
    :goto_0
    return-object p1

    :pswitch_0
    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LcK;->g:I

    const/4 v2, 0x1

    if-eqz v1, :cond_4

    if-ne v1, v2, :cond_3

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LcK;->h:Ljava/lang/Object;

    check-cast p1, LAK;

    iput v2, p0, LcK;->g:I

    invoke-static {p1, p0}, LAK;->b(LAK;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    goto :goto_2

    :cond_5
    :goto_1
    sget-object v0, LTi2;->a:LTi2;

    :goto_2
    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
