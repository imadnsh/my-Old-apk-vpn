.class public final LOb1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Lrb1;

.field public final synthetic g:Ljava/util/List;

.field public final synthetic h:Ljava/util/List;


# direct methods
.method public constructor <init>(Lrb1;Ljava/util/List;Ljava/util/List;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lrb1;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/List<",
            "LOn0;",
            ">;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LOb1;->f:Lrb1;

    iput-object p2, p0, LOb1;->g:Ljava/util/List;

    iput-object p3, p0, LOb1;->h:Ljava/util/List;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LOb1;

    iget-object v0, p0, LOb1;->g:Ljava/util/List;

    iget-object v1, p0, LOb1;->h:Ljava/util/List;

    iget-object v2, p0, LOb1;->f:Lrb1;

    invoke-direct {p1, v2, v0, v1, p2}, LOb1;-><init>(Lrb1;Ljava/util/List;Ljava/util/List;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LOb1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LOb1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LOb1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LOb1;->f:Lrb1;

    iget-object v0, p1, Lrb1;->b:LMn0;

    check-cast v0, Lpb1;

    invoke-virtual {v0}, Lpb1;->a()Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, LOb1;->g:Ljava/util/List;

    if-eqz v1, :cond_0

    const-string v2, " AND android_notification_id NOT IN ("

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ","

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v2, v1}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    iget-object p1, p1, Lrb1;->c:Lkm0;

    check-cast p1, LLK;

    invoke-virtual {p1}, LLK;->a()LEc1;

    move-result-object v1

    sget-object p1, Lrb1;->f:Lrb1$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, Lrb1;->g:[Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    sget-object p1, LGn0;->a:LGn0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget p1, LGn0;->b:I

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v7

    new-instance v8, LNb1;

    iget-object p1, p0, LOb1;->h:Ljava/util/List;

    invoke-direct {v8, p1}, LNb1;-><init>(Ljava/util/List;)V

    const/16 v9, 0x38

    const-string v2, "notification"

    const/4 v5, 0x0

    const-string v6, "_id DESC"

    invoke-static/range {v1 .. v9}, LR81;->O(LEc1;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
