.class public final LUs0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LVr2;

.field public final synthetic h:Landroid/app/Activity;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Lct0;


# direct methods
.method public constructor <init>(LVr2;Landroid/app/Activity;Ljava/lang/String;Lct0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LVr2;",
            "Landroid/app/Activity;",
            "Ljava/lang/String;",
            "Lct0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LUs0;->g:LVr2;

    iput-object p2, p0, LUs0;->h:Landroid/app/Activity;

    iput-object p3, p0, LUs0;->i:Ljava/lang/String;

    iput-object p4, p0, LUs0;->j:Lct0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LUs0;

    iget-object v3, p0, LUs0;->i:Ljava/lang/String;

    iget-object v4, p0, LUs0;->j:Lct0;

    iget-object v1, p0, LUs0;->g:LVr2;

    iget-object v2, p0, LUs0;->h:Landroid/app/Activity;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LUs0;-><init>(LVr2;Landroid/app/Activity;Ljava/lang/String;Lct0;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LUs0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LUs0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LUs0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LUs0;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iget-object p1, p0, LUs0;->g:LVr2;

    iget-object v1, p0, LUs0;->h:Landroid/app/Activity;

    iget-object v3, p0, LUs0;->i:Ljava/lang/String;

    const-string v4, "$base64Str"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, p0, LUs0;->j:Lct0;

    iget-boolean v4, v4, Lct0;->d:Z

    iput v2, p0, LUs0;->f:I

    invoke-virtual {p1, v1, v3, v4, p0}, LVr2;->i(Landroid/app/Activity;Ljava/lang/String;ZLAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p1, v0, :cond_2

    return-object v0

    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    const-string v1, "No WebView installed"

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_3

    const-string v0, "Error setting up WebView: "

    invoke-static {v0, p1}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_2
    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_3
    throw p1
.end method
