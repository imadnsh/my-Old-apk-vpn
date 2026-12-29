.class public final Ltb1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Lrb1;

.field public final synthetic h:I


# direct methods
.method public constructor <init>(ILrb1;ILyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lrb1;",
            "I",
            "LyF;",
            ")V"
        }
    .end annotation

    iput p1, p0, Ltb1;->f:I

    iput-object p2, p0, Ltb1;->g:Lrb1;

    iput p3, p0, Ltb1;->h:I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, Ltb1;

    iget-object v0, p0, Ltb1;->g:Lrb1;

    iget v1, p0, Ltb1;->h:I

    iget v2, p0, Ltb1;->f:I

    invoke-direct {p1, v2, v0, v1, p2}, Ltb1;-><init>(ILrb1;ILyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Ltb1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Ltb1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Ltb1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    iget v0, p0, Ltb1;->h:I

    iget-object v1, p0, Ltb1;->g:Lrb1;

    sget-object v2, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget p1, p0, Ltb1;->f:I

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    :try_start_0
    iget-object v3, v1, Lrb1;->c:Lkm0;

    check-cast v3, LLK;

    invoke-virtual {v3}, LLK;->a()LEc1;

    move-result-object v4

    const-string v5, "notification"

    const-string v3, "android_notification_id"

    filled-new-array {v3}, [Ljava/lang/String;

    move-result-object v6

    iget-object v3, v1, Lrb1;->b:LMn0;

    check-cast v3, Lpb1;

    invoke-virtual {v3}, Lpb1;->a()Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    const-string v9, "_id"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    new-instance v11, Lsb1;

    invoke-direct {v11, p1, v0, v1}, Lsb1;-><init>(IILrb1;)V

    const/16 v12, 0x38

    const/4 v8, 0x0

    invoke-static/range {v4 .. v12}, LR81;->O(LEc1;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    const-string v0, "Error clearing oldest notifications over limit! "

    invoke-static {v0, p1}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
