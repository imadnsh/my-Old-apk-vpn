.class public final Lzb1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Lrb1;

.field public final synthetic h:LTE1;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lrb1;LTE1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lrb1;",
            "LTE1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lzb1;->f:Ljava/lang/String;

    iput-object p2, p0, Lzb1;->g:Lrb1;

    iput-object p3, p0, Lzb1;->h:LTE1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, Lzb1;

    iget-object v0, p0, Lzb1;->g:Lrb1;

    iget-object v1, p0, Lzb1;->h:LTE1;

    iget-object v2, p0, Lzb1;->f:Ljava/lang/String;

    invoke-direct {p1, v2, v0, v1, p2}, Lzb1;-><init>(Ljava/lang/String;Lrb1;LTE1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lzb1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lzb1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lzb1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    const-string p1, "notification_id"

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object v2

    iget-object p1, p0, Lzb1;->f:Ljava/lang/String;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object v4

    iget-object v0, p0, Lzb1;->g:Lrb1;

    iget-object v0, v0, Lrb1;->c:Lkm0;

    check-cast v0, LLK;

    invoke-virtual {v0}, LLK;->a()LEc1;

    move-result-object v0

    new-instance v7, Lyb1;

    iget-object v1, p0, Lzb1;->h:LTE1;

    invoke-direct {v7, p1, v1}, Lyb1;-><init>(Ljava/lang/String;LTE1;)V

    const/16 v8, 0xf0

    const-string v1, "notification"

    const-string v3, "notification_id = ?"

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v0 .. v8}, LR81;->O(LEc1;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
