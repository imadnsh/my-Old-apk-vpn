.class public final Lta;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lxq1;


# direct methods
.method public constructor <init>(Lxq1;LyF;)V
    .locals 0

    iput-object p1, p0, Lta;->h:Lxq1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, Lta;

    iget-object v1, p0, Lta;->h:Lxq1;

    invoke-direct {v0, v1, p2}, Lta;-><init>(Lxq1;LyF;)V

    iput-object p1, v0, Lta;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lta;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lta;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lta;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lta;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Lta;->g:Ljava/lang/Object;

    check-cast v1, LSG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lta;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    move-object v1, p1

    :cond_2
    :goto_0
    invoke-static {v1}, LZI;->F(LSG;)Z

    move-result p1

    if-eqz p1, :cond_7

    sget-object p1, Li3;->p:Li3;

    iput-object v1, p0, Lta;->g:Ljava/lang/Object;

    iput v2, p0, Lta;->f:I

    invoke-interface {p0}, LyF;->getContext()LHG;

    move-result-object v3

    sget-object v4, LV81;->g:LV81;

    invoke-interface {v3, v4}, LHG;->get(LGG;)LFG;

    move-result-object v3

    if-nez v3, :cond_6

    invoke-interface {p0}, LyF;->getContext()LHG;

    move-result-object v3

    invoke-static {v3}, LIK1;->e0(LHG;)LN11;

    move-result-object v3

    invoke-interface {v3, p1, p0}, LN11;->i(Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    iget-object p1, p0, Lta;->h:Lxq1;

    iget-object v3, p1, Lxq1;->t:[I

    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v4

    if-nez v4, :cond_4

    goto :goto_0

    :cond_4
    const/4 v4, 0x0

    aget v5, v3, v4

    aget v6, v3, v2

    iget-object v7, p1, Lxq1;->d:Landroid/view/View;

    invoke-virtual {v7, v3}, Landroid/view/View;->getLocationOnScreen([I)V

    aget v4, v3, v4

    if-ne v5, v4, :cond_5

    aget v3, v3, v2

    if-eq v6, v3, :cond_2

    :cond_5
    invoke-virtual {p1}, Lxq1;->g()V

    goto :goto_0

    :cond_6
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_7
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
