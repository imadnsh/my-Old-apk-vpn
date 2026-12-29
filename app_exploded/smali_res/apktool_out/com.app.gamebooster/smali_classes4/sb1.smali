.class public final Lsb1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:I

.field public final synthetic k:Lrb1;


# direct methods
.method public constructor <init>(IILrb1;)V
    .locals 0

    iput p1, p0, Lsb1;->i:I

    iput p2, p0, Lsb1;->j:I

    iput-object p3, p0, Lsb1;->k:Lrb1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    check-cast p1, LKK;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LKK;->a:Landroid/database/Cursor;

    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    move-result v1

    iget v2, p0, Lsb1;->i:I

    sub-int/2addr v1, v2

    iget v2, p0, Lsb1;->j:I

    add-int/2addr v1, v2

    const/4 v2, 0x1

    if-ge v1, v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    move-result v3

    if-eqz v3, :cond_1

    const-string v3, "android_notification_id"

    invoke-virtual {p1, v3}, LKK;->a(Ljava/lang/String;)I

    move-result v3

    iget-object v4, p0, Lsb1;->k:Lrb1;

    invoke-static {v4, v3, v2}, Lrb1;->a(Lrb1;IZ)Z

    add-int/lit8 v1, v1, -0x1

    if-gtz v1, :cond_0

    :cond_1
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
