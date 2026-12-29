.class public final LzX0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LAX0;


# direct methods
.method public constructor <init>(LAX0;LyF;)V
    .locals 0

    iput-object p1, p0, LzX0;->g:LAX0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LzX0;

    iget-object v1, p0, LzX0;->g:LAX0;

    invoke-direct {v0, v1, p2}, LzX0;-><init>(LAX0;LyF;)V

    iput-object p1, v0, LzX0;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LzX0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LzX0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LzX0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x0

    throw p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LzX0;->f:Ljava/lang/Object;

    check-cast p1, LSG;

    const/4 p1, 0x0

    throw p1
.end method
