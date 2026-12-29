.class public final LNb1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:Ljava/util/List;


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LOn0;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, LNb1;->i:Ljava/util/List;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    check-cast p1, LKK;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    iget-object v0, p1, LKK;->a:Landroid/database/Cursor;

    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "title"

    invoke-virtual {p1, v0}, LKK;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v0, "message"

    invoke-virtual {p1, v0}, LKK;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const-string v0, "notification_id"

    invoke-virtual {p1, v0}, LKK;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v0, "android_notification_id"

    invoke-virtual {p1, v0}, LKK;->a(Ljava/lang/String;)I

    move-result v2

    const-string v0, "full_data"

    invoke-virtual {p1, v0}, LKK;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iget-object v0, p1, LKK;->a:Landroid/database/Cursor;

    const-string v1, "created_time"

    invoke-interface {v0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v0, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v5

    new-instance v1, LOn0;

    invoke-direct/range {v1 .. v8}, LOn0;-><init>(ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, LNb1;->i:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
