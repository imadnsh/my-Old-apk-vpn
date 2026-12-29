.class public final Ldi1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Z

.field public final synthetic h:LV31;


# direct methods
.method public constructor <init>(ZLV31;LyF;)V
    .locals 0

    iput-boolean p1, p0, Ldi1;->g:Z

    iput-object p2, p0, Ldi1;->h:LV31;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Ldi1;

    iget-boolean v0, p0, Ldi1;->g:Z

    iget-object v1, p0, Ldi1;->h:LV31;

    invoke-direct {p1, v0, v1, p2}, Ldi1;-><init>(ZLV31;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Ldi1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Ldi1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Ldi1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Ldi1;->f:I

    iget-boolean v2, p0, Ldi1;->g:Z

    iget-object v3, p0, Ldi1;->h:LV31;

    const/4 v4, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v4, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    invoke-interface {v3}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_2

    if-nez v2, :cond_2

    iput v4, p0, Ldi1;->f:I

    const-wide/16 v4, 0x12c

    invoke-static {v4, v5, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {v3, p1}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
