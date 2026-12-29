.class public final LHi;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LFi;


# direct methods
.method public constructor <init>(LFi;LyF;)V
    .locals 0

    iput-object p1, p0, LHi;->f:LFi;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LHi;

    iget-object v0, p0, LHi;->f:LFi;

    invoke-direct {p1, v0, p2}, LHi;-><init>(LFi;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LHi;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LHi;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LHi;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LHi;->f:LFi;

    invoke-virtual {p1}, LFi;->invoke()Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
