.class public final Lvb1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Lrb1;


# direct methods
.method public constructor <init>(ILjava/lang/String;Lrb1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            "Lrb1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput p1, p0, Lvb1;->f:I

    iput-object p2, p0, Lvb1;->g:Ljava/lang/String;

    iput-object p3, p0, Lvb1;->h:Lrb1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, Lvb1;

    iget-object v0, p0, Lvb1;->g:Ljava/lang/String;

    iget-object v1, p0, Lvb1;->h:Lrb1;

    iget v2, p0, Lvb1;->f:I

    invoke-direct {p1, v2, v0, v1, p2}, Lvb1;-><init>(ILjava/lang/String;Lrb1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lvb1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lvb1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lvb1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Landroid/content/ContentValues;

    invoke-direct {p1}, Landroid/content/ContentValues;-><init>()V

    new-instance v0, Ljava/lang/Integer;

    iget v1, p0, Lvb1;->f:I

    invoke-direct {v0, v1}, Ljava/lang/Integer;-><init>(I)V

    const-string v1, "android_notification_id"

    invoke-virtual {p1, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    const-string v0, "group_id"

    iget-object v1, p0, Lvb1;->g:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/Integer;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ljava/lang/Integer;-><init>(I)V

    const-string v1, "is_summary"

    invoke-virtual {p1, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    iget-object v0, p0, Lvb1;->h:Lrb1;

    iget-object v0, v0, Lrb1;->c:Lkm0;

    check-cast v0, LLK;

    invoke-virtual {v0}, LLK;->a()LEc1;

    move-result-object v0

    invoke-virtual {v0, p1}, LEc1;->i(Landroid/content/ContentValues;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
