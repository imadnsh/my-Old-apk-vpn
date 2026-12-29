.class public final LAa1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LTE1;

.field public final synthetic i:Lorg/json/JSONObject;


# direct methods
.method public constructor <init>(LTE1;Lorg/json/JSONObject;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTE1;",
            "Lorg/json/JSONObject;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LAa1;->h:LTE1;

    iput-object p2, p0, LAa1;->i:Lorg/json/JSONObject;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LAa1;

    iget-object v1, p0, LAa1;->h:LTE1;

    iget-object v2, p0, LAa1;->i:Lorg/json/JSONObject;

    invoke-direct {v0, v1, v2, p2}, LAa1;-><init>(LTE1;Lorg/json/JSONObject;LyF;)V

    iput-object p1, v0, LAa1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkt0;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LAa1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LAa1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LAa1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LAa1;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, LAa1;->g:Ljava/lang/Object;

    check-cast v0, LTE1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LAa1;->g:Ljava/lang/Object;

    check-cast p1, Lkt0;

    iget-object v1, p0, LAa1;->h:LTE1;

    iput-object v1, p0, LAa1;->g:Ljava/lang/Object;

    iput v2, p0, LAa1;->f:I

    iget-object v2, p0, LAa1;->i:Lorg/json/JSONObject;

    invoke-virtual {p1, v2, p0}, Lkt0;->b(Lorg/json/JSONObject;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    move-object v0, v1

    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, v0, LTE1;->a:Z

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
