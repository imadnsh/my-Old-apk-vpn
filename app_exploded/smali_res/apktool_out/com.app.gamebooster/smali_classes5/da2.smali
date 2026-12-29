.class public final Lda2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f:Lte0;


# direct methods
.method public constructor <init>(Lte0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lte0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lda2;->f:Lte0;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, Lda2;

    iget-object v1, p0, Lda2;->f:Lte0;

    invoke-direct {v0, v1, p1}, Lda2;-><init>(Lte0;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lda2;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lda2;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lda2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lda2;->f:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
