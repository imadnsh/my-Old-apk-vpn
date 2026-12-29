.class public final Lka1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f:Lqa1;

.field public final synthetic g:Lqb1;

.field public final synthetic h:LTE1;

.field public final synthetic i:LH91;


# direct methods
.method public constructor <init>(Lqa1;Lqb1;LTE1;LH91;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqa1;",
            "Lqb1;",
            "LTE1;",
            "LH91;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lka1;->f:Lqa1;

    iput-object p2, p0, Lka1;->g:Lqb1;

    iput-object p3, p0, Lka1;->h:LTE1;

    iput-object p4, p0, Lka1;->i:LH91;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 6

    new-instance v0, Lka1;

    iget-object v3, p0, Lka1;->h:LTE1;

    iget-object v4, p0, Lka1;->i:LH91;

    iget-object v1, p0, Lka1;->f:Lqa1;

    iget-object v2, p0, Lka1;->g:Lqb1;

    move-object v5, p1

    invoke-direct/range {v0 .. v5}, Lka1;-><init>(Lqa1;Lqb1;LTE1;LH91;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lka1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lka1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lka1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lka1;->f:Lqa1;

    iget-object p1, p1, Lqa1;->f:LFn0;

    check-cast p1, Lva1;

    const-string v0, "notificationReceivedEvent"

    iget-object v1, p0, Lka1;->g:Lqb1;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, Lva1;->k:Ltt;

    new-instance v0, LDa1;

    invoke-direct {v0, v1}, LDa1;-><init>(LNn0;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p1, Ltt;->a:Lkt0;

    if-nez p1, :cond_0

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_0
    invoke-virtual {v0, p1}, LDa1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x0

    throw p1
.end method
