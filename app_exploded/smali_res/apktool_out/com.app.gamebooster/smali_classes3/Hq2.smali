.class public final LHq2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LNq2;


# direct methods
.method public constructor <init>(LNq2;LyF;)V
    .locals 0

    iput-object p1, p0, LHq2;->f:LNq2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LHq2;

    iget-object v0, p0, LHq2;->f:LNq2;

    invoke-direct {p1, v0, p2}, LHq2;-><init>(LNq2;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LHq2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LHq2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LHq2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LHq2;->f:LNq2;

    iget-object v0, p1, LNq2;->c:Llq2;

    iget-object v0, v0, Llq2;->f:LuD1;

    iget-object v0, v0, LuD1;->a:Lg02;

    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lkq2;->c:Lkq2;

    if-ne v0, v1, :cond_0

    iget-object v0, p1, LNq2;->e:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iget-wide v2, p1, LNq2;->q:J

    sub-long/2addr v0, v2

    iget-object p1, p1, LNq2;->d:Lyq2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-wide/16 v2, 0xbb8

    cmp-long p1, v0, v2

    if-lez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
