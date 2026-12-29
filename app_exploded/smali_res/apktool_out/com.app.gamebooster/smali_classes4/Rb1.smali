.class public final LRb1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LTE1;

.field public final synthetic g:Lrb1;

.field public final synthetic h:I

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(LTE1;Lrb1;IZLyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTE1;",
            "Lrb1;",
            "IZ",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LRb1;->f:LTE1;

    iput-object p2, p0, LRb1;->g:Lrb1;

    iput p3, p0, LRb1;->h:I

    iput-boolean p4, p0, LRb1;->i:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LRb1;

    iget v3, p0, LRb1;->h:I

    iget-boolean v4, p0, LRb1;->i:Z

    iget-object v1, p0, LRb1;->f:LTE1;

    iget-object v2, p0, LRb1;->g:Lrb1;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LRb1;-><init>(LTE1;Lrb1;IZLyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LRb1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LRb1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LRb1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget p1, p0, LRb1;->h:I

    iget-boolean v0, p0, LRb1;->i:Z

    iget-object v1, p0, LRb1;->g:Lrb1;

    invoke-static {v1, p1, v0}, Lrb1;->a(Lrb1;IZ)Z

    move-result p1

    iget-object v0, p0, LRb1;->f:LTE1;

    iput-boolean p1, v0, LTE1;->a:Z

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
