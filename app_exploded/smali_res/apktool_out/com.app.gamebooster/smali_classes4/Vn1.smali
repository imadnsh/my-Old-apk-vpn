.class public final LVn1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LWn1;


# direct methods
.method public constructor <init>(LWn1;LyF;)V
    .locals 0

    iput-object p1, p0, LVn1;->g:LWn1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LVn1;

    iget-object v0, p0, LVn1;->g:LWn1;

    invoke-direct {p1, v0, p2}, LVn1;-><init>(LWn1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LVn1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LVn1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LVn1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LVn1;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LVn1;->g:LWn1;

    iget-object v1, p1, LWn1;->b:Ljq2;

    iget-object v1, v1, Ljq2;->b:LsD1;

    new-instance v3, LL9;

    const/4 v4, 0x5

    invoke-direct {v3, p1, v4}, LL9;-><init>(Ljava/lang/Object;I)V

    iput v2, p0, LVn1;->f:I

    new-instance p1, LeK;

    const/4 v2, 0x3

    invoke-direct {p1, v3, v2}, LeK;-><init>(LA90;I)V

    invoke-virtual {v1, p1, p0}, LsD1;->collect(LA90;LyF;)Ljava/lang/Object;

    return-object v0
.end method
