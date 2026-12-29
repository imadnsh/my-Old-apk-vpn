.class public final LY72;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LV31;

.field public g:I

.field public final synthetic h:LV31;

.field public final synthetic i:Z

.field public final synthetic j:Ls31;


# direct methods
.method public constructor <init>(LV31;ZLs31;LyF;)V
    .locals 0

    iput-object p1, p0, LY72;->h:LV31;

    iput-boolean p2, p0, LY72;->i:Z

    iput-object p3, p0, LY72;->j:Ls31;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LY72;

    iget-boolean v0, p0, LY72;->i:Z

    iget-object v1, p0, LY72;->j:Ls31;

    iget-object v2, p0, LY72;->h:LV31;

    invoke-direct {p1, v2, v0, v1, p2}, LY72;-><init>(LV31;ZLs31;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LY72;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LY72;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LY72;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LY72;->g:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, LY72;->f:LV31;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LY72;->h:LV31;

    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LFr1;

    if-eqz v1, :cond_5

    iget-boolean v3, p0, LY72;->i:Z

    if-eqz v3, :cond_2

    new-instance v3, LGr1;

    invoke-direct {v3, v1}, LGr1;-><init>(LFr1;)V

    goto :goto_0

    :cond_2
    new-instance v3, LEr1;

    invoke-direct {v3, v1}, LEr1;-><init>(LFr1;)V

    :goto_0
    iget-object v1, p0, LY72;->j:Ls31;

    if-eqz v1, :cond_4

    iput-object p1, p0, LY72;->f:LV31;

    iput v2, p0, LY72;->g:I

    check-cast v1, Lt31;

    invoke-virtual {v1, v3, p0}, Lt31;->a(LRx0;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_3

    return-object v0

    :cond_3
    move-object v0, p1

    :goto_1
    move-object p1, v0

    :cond_4
    const/4 v0, 0x0

    invoke-interface {p1, v0}, LV31;->setValue(Ljava/lang/Object;)V

    :cond_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
