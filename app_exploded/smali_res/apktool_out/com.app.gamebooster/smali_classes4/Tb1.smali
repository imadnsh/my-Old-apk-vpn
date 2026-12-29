.class public final LTb1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Lrb1;

.field public final synthetic g:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lrb1;Ljava/lang/String;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lrb1;",
            "Ljava/lang/String;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LTb1;->f:Lrb1;

    iput-object p2, p0, LTb1;->g:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LTb1;

    iget-object v0, p0, LTb1;->f:Lrb1;

    iget-object v1, p0, LTb1;->g:Ljava/lang/String;

    invoke-direct {p1, v0, v1, p2}, LTb1;-><init>(Lrb1;Ljava/lang/String;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LTb1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LTb1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LTb1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LTb1;->f:Lrb1;

    iget-object v0, p1, Lrb1;->a:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v0, v0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    sget-object v1, Lta1;->a:Lta1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lta1;->e(Landroid/content/Context;)Landroid/app/NotificationManager;

    move-result-object v0

    const-string v1, "android_notification_id"

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v4

    iget-object v1, p0, LTb1;->g:Ljava/lang/String;

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v6

    iget-object v1, p1, Lrb1;->c:Lkm0;

    move-object v2, v1

    check-cast v2, LLK;

    invoke-virtual {v2}, LLK;->a()LEc1;

    move-result-object v2

    new-instance v9, LSb1;

    invoke-direct {v9, v0}, LSb1;-><init>(Landroid/app/NotificationManager;)V

    const/16 v10, 0xf0

    const-string v3, "notification"

    const-string v5, "group_id = ? AND dismissed = 0 AND opened = 0"

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v2 .. v10}, LR81;->O(LEc1;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V

    new-instance v0, Landroid/content/ContentValues;

    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    new-instance v2, Ljava/lang/Integer;

    const/4 v3, 0x1

    invoke-direct {v2, v3}, Ljava/lang/Integer;-><init>(I)V

    const-string v3, "dismissed"

    invoke-virtual {v0, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    check-cast v1, LLK;

    invoke-virtual {v1}, LLK;->a()LEc1;

    move-result-object v1

    const-string v2, "notification"

    const-string v3, "group_id = ? AND opened = 0 AND dismissed = 0"

    invoke-virtual {v1, v2, v0, v3, v6}, LEc1;->C(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    iget-object p1, p1, Lrb1;->e:LZl0;

    check-cast p1, LMl;

    invoke-virtual {p1}, LMl;->b()V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
