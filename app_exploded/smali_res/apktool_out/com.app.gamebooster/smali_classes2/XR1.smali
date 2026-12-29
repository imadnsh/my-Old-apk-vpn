.class public final LXR1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LVg;

.field public final synthetic h:Landroid/content/Context;

.field public final synthetic i:Ljava/lang/Throwable;

.field public final synthetic j:LOb2;


# direct methods
.method public constructor <init>(LVg;Landroid/content/Context;Ljava/lang/Throwable;LOb2;LyF;)V
    .locals 0

    iput-object p1, p0, LXR1;->g:LVg;

    iput-object p2, p0, LXR1;->h:Landroid/content/Context;

    iput-object p3, p0, LXR1;->i:Ljava/lang/Throwable;

    iput-object p4, p0, LXR1;->j:LOb2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LXR1;

    iget-object v3, p0, LXR1;->i:Ljava/lang/Throwable;

    iget-object v4, p0, LXR1;->j:LOb2;

    iget-object v1, p0, LXR1;->g:LVg;

    iget-object v2, p0, LXR1;->h:Landroid/content/Context;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LXR1;-><init>(LVg;Landroid/content/Context;Ljava/lang/Throwable;LOb2;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LXR1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LXR1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LXR1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LXR1;->f:I

    sget-object v2, LTi2;->a:LTi2;

    iget-object v3, p0, LXR1;->i:Ljava/lang/Throwable;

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

    iput v4, p0, LXR1;->f:I

    iget-object p1, p0, LXR1;->g:LVg;

    iget-object v1, p0, LXR1;->h:Landroid/content/Context;

    invoke-virtual {p1, v1, v3}, LVg;->a(Landroid/content/Context;Ljava/lang/Throwable;)V

    if-ne v2, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    const-string p1, "Error in composition effect coroutine"

    invoke-static {p1, v3}, LHP;->b(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/util/concurrent/CancellationException;

    move-result-object p1

    iget-object v0, p0, LXR1;->j:LOb2;

    invoke-static {v0, p1}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    return-object v2
.end method
