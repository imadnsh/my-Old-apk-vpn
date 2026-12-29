.class public final LHv;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LIv;

.field public final synthetic i:LA90;


# direct methods
.method public constructor <init>(LIv;LA90;LyF;)V
    .locals 0

    iput-object p1, p0, LHv;->h:LIv;

    iput-object p2, p0, LHv;->i:LA90;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LHv;

    iget-object v1, p0, LHv;->h:LIv;

    iget-object v2, p0, LHv;->i:LA90;

    invoke-direct {v0, v1, v2, p2}, LHv;-><init>(LIv;LA90;LyF;)V

    iput-object p1, v0, LHv;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LHv;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LHv;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LHv;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LHv;->f:I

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

    iget-object p1, p0, LHv;->g:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, LSG;

    new-instance v4, LYE1;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    iget-object v6, p0, LHv;->h:LIv;

    iget-object p1, v6, LDv;->d:Ly90;

    new-instance v3, LAv;

    iget-object v7, p0, LHv;->i:LA90;

    const/4 v8, 0x1

    invoke-direct/range {v3 .. v8}, LAv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput v2, p0, LHv;->f:I

    invoke-interface {p1, v3, p0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
