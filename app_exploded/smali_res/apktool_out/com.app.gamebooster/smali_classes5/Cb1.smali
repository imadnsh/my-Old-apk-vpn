.class public final LCb1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Lrb1;

.field public final synthetic g:LYE1;

.field public final synthetic h:[Ljava/lang/String;

.field public final synthetic i:LYE1;


# direct methods
.method public constructor <init>(Lrb1;LYE1;[Ljava/lang/String;LYE1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lrb1;",
            "LYE1;",
            "[",
            "Ljava/lang/String;",
            "LYE1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LCb1;->f:Lrb1;

    iput-object p2, p0, LCb1;->g:LYE1;

    iput-object p3, p0, LCb1;->h:[Ljava/lang/String;

    iput-object p4, p0, LCb1;->i:LYE1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LCb1;

    iget-object v3, p0, LCb1;->h:[Ljava/lang/String;

    iget-object v4, p0, LCb1;->i:LYE1;

    iget-object v1, p0, LCb1;->f:Lrb1;

    iget-object v2, p0, LCb1;->g:LYE1;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LCb1;-><init>(Lrb1;LYE1;[Ljava/lang/String;LYE1;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LCb1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LCb1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LCb1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LCb1;->f:Lrb1;

    iget-object p1, p1, Lrb1;->c:Lkm0;

    check-cast p1, LLK;

    invoke-virtual {p1}, LLK;->a()LEc1;

    move-result-object v0

    const-string p1, "android_notification_id"

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object v2

    iget-object p1, p0, LCb1;->g:LYE1;

    iget-object p1, p1, LYE1;->a:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Ljava/lang/String;

    new-instance v7, LBb1;

    iget-object p1, p0, LCb1;->i:LYE1;

    invoke-direct {v7, p1}, LBb1;-><init>(LYE1;)V

    const/16 v8, 0x30

    const-string v1, "notification"

    iget-object v4, p0, LCb1;->h:[Ljava/lang/String;

    const-string v5, "created_time DESC"

    const-string v6, "1"

    invoke-static/range {v0 .. v8}, LR81;->O(LEc1;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
