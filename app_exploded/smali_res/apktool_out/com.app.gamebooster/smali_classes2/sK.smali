.class public final LsK;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:Ljava/io/Serializable;

.field public g:I

.field public final synthetic h:LYE1;

.field public final synthetic i:LAK;

.field public final synthetic j:LWE1;


# direct methods
.method public constructor <init>(LYE1;LAK;LWE1;LyF;)V
    .locals 0

    iput-object p1, p0, LsK;->h:LYE1;

    iput-object p2, p0, LsK;->i:LAK;

    iput-object p3, p0, LsK;->j:LWE1;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 4

    new-instance v0, LsK;

    iget-object v1, p0, LsK;->i:LAK;

    iget-object v2, p0, LsK;->j:LWE1;

    iget-object v3, p0, LsK;->h:LYE1;

    invoke-direct {v0, v3, v1, v2, p1}, LsK;-><init>(LYE1;LAK;LWE1;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LsK;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LsK;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LsK;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LsK;->g:I

    iget-object v2, p0, LsK;->j:LWE1;

    iget-object v3, p0, LsK;->h:LYE1;

    const/4 v4, 0x3

    const/4 v5, 0x2

    iget-object v6, p0, LsK;->i:LAK;

    const/4 v7, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v7, :cond_2

    if-eq v1, v5, :cond_1

    if-ne v1, v4, :cond_0

    iget-object v0, p0, LsK;->f:Ljava/io/Serializable;

    move-object v2, v0

    check-cast v2, LWE1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LsK;->f:Ljava/io/Serializable;

    check-cast v1, LWE1;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroidx/datastore/core/CorruptionException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :cond_2
    iget-object v1, p0, LsK;->f:Ljava/io/Serializable;

    check-cast v1, LYE1;

    :try_start_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Landroidx/datastore/core/CorruptionException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_2
    iput-object v3, p0, LsK;->f:Ljava/io/Serializable;

    iput v7, p0, LsK;->g:I

    invoke-virtual {v6, p0}, LAK;->i(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_2

    :cond_4
    move-object v1, v3

    :goto_0
    iput-object p1, v1, LYE1;->a:Ljava/lang/Object;

    invoke-virtual {v6}, LAK;->g()LVU1;

    move-result-object p1

    iput-object v2, p0, LsK;->f:Ljava/io/Serializable;

    iput v5, p0, LsK;->g:I

    invoke-virtual {p1}, LVU1;->a()Ljava/lang/Integer;

    move-result-object p1

    if-ne p1, v0, :cond_5

    goto :goto_2

    :cond_5
    move-object v1, v2

    :goto_1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    iput p1, v1, LWE1;->a:I
    :try_end_2
    .catch Landroidx/datastore/core/CorruptionException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_4

    :catch_0
    iget-object p1, v3, LYE1;->a:Ljava/lang/Object;

    iput-object v2, p0, LsK;->f:Ljava/io/Serializable;

    iput v4, p0, LsK;->g:I

    invoke-virtual {v6, p1, v7, p0}, LAK;->j(Ljava/lang/Object;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    :goto_2
    return-object v0

    :cond_6
    :goto_3
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    iput p1, v2, LWE1;->a:I

    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
