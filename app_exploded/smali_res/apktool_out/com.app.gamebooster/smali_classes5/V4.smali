.class public final LV4;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LQz0;


# direct methods
.method public constructor <init>(LQz0;LyF;)V
    .locals 0

    iput-object p1, p0, LV4;->g:LQz0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LV4;

    iget-object v0, p0, LV4;->g:LQz0;

    invoke-direct {p1, v0, p2}, LV4;-><init>(LQz0;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LV4;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LV4;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LV4;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LV4;->f:I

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

    iput v2, p0, LV4;->f:I

    new-instance p1, Lnu;

    invoke-static {p0}, Lbv2;->y(LyF;)LyF;

    move-result-object v1

    invoke-direct {p1, v2, v1}, Lnu;-><init>(ILyF;)V

    invoke-virtual {p1}, Lnu;->t()V

    new-instance v1, LU4;

    iget-object v2, p0, LV4;->g:LQz0;

    invoke-direct {v1, p1, v2, v2}, LU4;-><init>(Lnu;LRe;LQz0;)V

    iget-object v3, v2, LQz0;->b:Ljava/lang/Object;

    check-cast v3, Lgz2;

    iget-object v4, v3, Lgz2;->b:Ljava/lang/Object;

    check-cast v4, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v4, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    iget-object v3, v3, Lgz2;->c:Ljava/lang/Object;

    check-cast v3, Ljava/lang/ref/WeakReference;

    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/appcompat/app/AppCompatActivity;

    if-eqz v3, :cond_2

    new-instance v4, Ll;

    const/16 v5, 0x8

    invoke-direct {v4, v5, v1, v3}, Ll;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, v4}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_2
    new-instance v3, Ld2;

    const/4 v4, 0x2

    invoke-direct {v3, v4, v2, v1}, Ld2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1, v3}, Lnu;->v(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {p1}, Lnu;->s()Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
