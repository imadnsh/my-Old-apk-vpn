.class public final LP9;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lkotlin/jvm/functions/Function1;

.field public final synthetic i:LQ9;

.field public final synthetic j:LXM0;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;LQ9;LXM0;LyF;)V
    .locals 0

    iput-object p1, p0, LP9;->h:Lkotlin/jvm/functions/Function1;

    iput-object p2, p0, LP9;->i:LQ9;

    iput-object p3, p0, LP9;->j:LXM0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, LP9;

    iget-object v1, p0, LP9;->i:LQ9;

    iget-object v2, p0, LP9;->j:LXM0;

    iget-object v3, p0, LP9;->h:Lkotlin/jvm/functions/Function1;

    invoke-direct {v0, v3, v1, v2, p2}, LP9;-><init>(Lkotlin/jvm/functions/Function1;LQ9;LXM0;LyF;)V

    iput-object p1, v0, LP9;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Loa;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LP9;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LP9;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LP9;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LP9;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-eq v1, v2, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LP9;->g:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, Loa;

    new-instance v3, LO9;

    iget-object v7, p0, LP9;->j:LXM0;

    const/4 v8, 0x0

    iget-object v5, p0, LP9;->h:Lkotlin/jvm/functions/Function1;

    iget-object v6, p0, LP9;->i:LQ9;

    invoke-direct/range {v3 .. v8}, LO9;-><init>(Loa;Lkotlin/jvm/functions/Function1;LQ9;LXM0;LyF;)V

    iput v2, p0, LP9;->f:I

    invoke-static {v3, p0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1
.end method
