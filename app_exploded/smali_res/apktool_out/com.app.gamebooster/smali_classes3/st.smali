.class public final Lst;
.super Lxv;
.source "SourceFile"


# instance fields
.field public final f:LP32;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function2;LHG;ILcr;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lxv;-><init>(Lkotlin/jvm/functions/Function2;LHG;ILcr;)V

    check-cast p1, LP32;

    iput-object p1, p0, Lst;->f:LP32;

    return-void
.end method


# virtual methods
.method public final e(Lzs1;LyF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p2, Lrt;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lrt;

    iget v1, v0, Lrt;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lrt;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lrt;

    check-cast p2, LAF;

    invoke-direct {v0, p0, p2}, Lrt;-><init>(Lst;LAF;)V

    :goto_0
    iget-object p2, v0, Lrt;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lrt;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lrt;->f:Lzs1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p1, v0, Lrt;->f:Lzs1;

    iput v3, v0, Lrt;->i:I

    invoke-super {p0, p1, v0}, Lxv;->e(Lzs1;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p1, Lws1;

    iget-object p1, p1, Lws1;->d:Ljr;

    invoke-virtual {p1}, Ljr;->y()Z

    move-result p1

    if-eqz p1, :cond_4

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "\'awaitClose { yourCallbackOrListener.cancel() }\' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final f(LHG;ILcr;)Lwv;
    .locals 2

    new-instance v0, Lst;

    iget-object v1, p0, Lst;->f:LP32;

    invoke-direct {v0, v1, p1, p2, p3}, Lst;-><init>(Lkotlin/jvm/functions/Function2;LHG;ILcr;)V

    return-object v0
.end method
