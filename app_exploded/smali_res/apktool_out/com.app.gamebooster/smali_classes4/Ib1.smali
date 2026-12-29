.class public final LIb1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Lrb1;

.field public final synthetic g:I

.field public final synthetic h:LYE1;


# direct methods
.method public constructor <init>(Lrb1;ILYE1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lrb1;",
            "I",
            "LYE1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LIb1;->f:Lrb1;

    iput p2, p0, LIb1;->g:I

    iput-object p3, p0, LIb1;->h:LYE1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LIb1;

    iget v0, p0, LIb1;->g:I

    iget-object v1, p0, LIb1;->h:LYE1;

    iget-object v2, p0, LIb1;->f:Lrb1;

    invoke-direct {p1, v2, v0, v1, p2}, LIb1;-><init>(Lrb1;ILYE1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LIb1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LIb1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LIb1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LIb1;->f:Lrb1;

    iget-object p1, p1, Lrb1;->c:Lkm0;

    check-cast p1, LLK;

    invoke-virtual {p1}, LLK;->a()LEc1;

    move-result-object v0

    const-string p1, "group_id"

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object v2

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "android_notification_id = "

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, LIb1;->g:I

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    new-instance v7, LHb1;

    iget-object p1, p0, LIb1;->h:LYE1;

    invoke-direct {v7, p1}, LHb1;-><init>(LYE1;)V

    const/16 v8, 0xf8

    const-string v1, "notification"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v0 .. v8}, LR81;->O(LEc1;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
