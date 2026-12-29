.class public final LbI;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LZA0;

.field public final synthetic h:LdI;


# direct methods
.method public constructor <init>(LZA0;LdI;LyF;)V
    .locals 0

    iput-object p1, p0, LbI;->g:LZA0;

    iput-object p2, p0, LbI;->h:LdI;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LbI;

    iget-object v0, p0, LbI;->g:LZA0;

    iget-object v1, p0, LbI;->h:LdI;

    invoke-direct {p1, v0, v1, p2}, LbI;-><init>(LZA0;LdI;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LbI;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LbI;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LbI;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LbI;->f:I

    const/4 v2, 0x0

    const-wide/16 v3, 0x1f4

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x4

    const/4 v7, 0x3

    const/4 v8, 0x2

    const/4 v9, 0x1

    iget-object v10, p0, LbI;->h:LdI;

    if-eqz v1, :cond_4

    if-eq v1, v9, :cond_3

    if-eq v1, v8, :cond_2

    if-eq v1, v7, :cond_1

    if-ne v1, v6, :cond_0

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception p1

    goto :goto_5

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :try_start_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LbI;->g:LZA0;

    if-eqz p1, :cond_5

    iput v9, p0, LbI;->f:I

    invoke-static {p1, p0}, Luh0;->k(LZA0;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    goto :goto_3

    :cond_5
    :goto_0
    :try_start_2
    iget-object p1, v10, LdI;->c:LKl1;

    invoke-virtual {p1, v5}, LKl1;->i(F)V

    iget-boolean p1, v10, LdI;->a:Z

    if-nez p1, :cond_6

    iput v8, p0, LbI;->f:I

    invoke-static {p0}, LFB1;->O(LAF;)V

    return-object v0

    :cond_6
    :goto_1
    iput v7, p0, LbI;->f:I

    invoke-static {v3, v4, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    goto :goto_3

    :cond_7
    :goto_2
    iget-object p1, v10, LdI;->c:LKl1;

    invoke-virtual {p1, v2}, LKl1;->i(F)V

    iput v6, p0, LbI;->f:I

    invoke-static {v3, v4, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_8

    :goto_3
    return-object v0

    :cond_8
    :goto_4
    iget-object p1, v10, LdI;->c:LKl1;

    invoke-virtual {p1, v5}, LKl1;->i(F)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :goto_5
    iget-object v0, v10, LdI;->c:LKl1;

    invoke-virtual {v0, v2}, LKl1;->i(F)V

    throw p1
.end method
