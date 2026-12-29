.class public final Lcu0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f:LPt0;


# direct methods
.method public constructor <init>(LPt0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPt0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcu0;->f:LPt0;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, Lcu0;

    iget-object v1, p0, Lcu0;->f:LPt0;

    invoke-direct {v0, v1, p1}, Lcu0;-><init>(LPt0;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lcu0;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcu0;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lcu0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcu0;->f:LPt0;

    iget-object p1, p1, LPt0;->o:LCm0;

    check-cast p1, LPs0;

    invoke-virtual {p1}, LPs0;->a()V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
