.class public final LIo1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Landroid/view/textclassifier/TextClassifier;

.field public final synthetic h:LP32;


# direct methods
.method public constructor <init>(Landroid/view/textclassifier/TextClassifier;Lkotlin/jvm/functions/Function2;LyF;)V
    .locals 0

    iput-object p1, p0, LIo1;->g:Landroid/view/textclassifier/TextClassifier;

    check-cast p2, LP32;

    iput-object p2, p0, LIo1;->h:LP32;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LIo1;

    iget-object v0, p0, LIo1;->g:Landroid/view/textclassifier/TextClassifier;

    iget-object v1, p0, LIo1;->h:LP32;

    invoke-direct {p1, v0, v1, p2}, LIo1;-><init>(Landroid/view/textclassifier/TextClassifier;Lkotlin/jvm/functions/Function2;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LIo1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LIo1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LIo1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LIo1;->f:I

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

    iget-object p1, p0, LIo1;->g:Landroid/view/textclassifier/TextClassifier;

    if-eqz p1, :cond_3

    iput v2, p0, LIo1;->f:I

    iget-object v1, p0, LIo1;->h:LP32;

    invoke-interface {v1, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    return-object p1

    :cond_3
    const/4 p1, 0x0

    return-object p1
.end method
