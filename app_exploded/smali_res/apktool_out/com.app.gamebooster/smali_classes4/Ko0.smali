.class public final LKo0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Z

.field public final synthetic g:LuQ;


# direct methods
.method public constructor <init>(LuQ;LyF;)V
    .locals 0

    iput-object p1, p0, LKo0;->g:LuQ;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LKo0;

    iget-object v1, p0, LKo0;->g:LuQ;

    invoke-direct {v0, v1, p2}, LKo0;-><init>(LuQ;LyF;)V

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, v0, LKo0;->f:Z

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LKo0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LKo0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LKo0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget-boolean v0, p0, LKo0;->f:Z

    sget-object v1, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    new-instance v0, Lkotlin/Pair;

    iget-object v1, p0, LKo0;->g:LuQ;

    invoke-direct {v0, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0
.end method
