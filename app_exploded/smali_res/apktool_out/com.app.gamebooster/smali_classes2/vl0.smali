.class public final Lvl0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Ltl0;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Lorg/json/JSONObject;

.field public final synthetic k:I

.field public final synthetic l:LAg1;


# direct methods
.method public constructor <init>(Ltl0;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ILAg1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ltl0;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lorg/json/JSONObject;",
            "I",
            "LAg1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lvl0;->g:Ltl0;

    iput-object p2, p0, Lvl0;->h:Ljava/lang/String;

    iput-object p3, p0, Lvl0;->i:Ljava/lang/String;

    iput-object p4, p0, Lvl0;->j:Lorg/json/JSONObject;

    iput p5, p0, Lvl0;->k:I

    iput-object p6, p0, Lvl0;->l:LAg1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p7}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 8

    new-instance v0, Lvl0;

    iget v5, p0, Lvl0;->k:I

    iget-object v6, p0, Lvl0;->l:LAg1;

    iget-object v1, p0, Lvl0;->g:Ltl0;

    iget-object v2, p0, Lvl0;->h:Ljava/lang/String;

    iget-object v3, p0, Lvl0;->i:Ljava/lang/String;

    iget-object v4, p0, Lvl0;->j:Lorg/json/JSONObject;

    move-object v7, p2

    invoke-direct/range {v0 .. v7}, Lvl0;-><init>(Ltl0;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ILAg1;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lvl0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lvl0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lvl0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lvl0;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput v2, p0, Lvl0;->f:I

    iget-object v1, p0, Lvl0;->g:Ltl0;

    iget-object v2, p0, Lvl0;->h:Ljava/lang/String;

    iget-object v3, p0, Lvl0;->i:Ljava/lang/String;

    iget-object v4, p0, Lvl0;->j:Lorg/json/JSONObject;

    iget v5, p0, Lvl0;->k:I

    iget-object v6, p0, Lvl0;->l:LAg1;

    move-object v7, p0

    invoke-static/range {v1 .. v7}, Ltl0;->b(Ltl0;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ILAg1;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    return-object p1
.end method
