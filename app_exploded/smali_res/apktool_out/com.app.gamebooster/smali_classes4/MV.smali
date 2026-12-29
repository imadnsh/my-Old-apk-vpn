.class public final LMV;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LTE1;


# direct methods
.method public constructor <init>(LOw2;LNV;LTE1;)V
    .locals 0

    const/4 p1, 0x0

    iput p1, p0, LMV;->i:I

    .line 2
    iput-object p3, p0, LMV;->j:LTE1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(LTE1;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LMV;->i:I

    .line 1
    iput-object p1, p0, LMV;->j:LTE1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LMV;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lhl0;

    iget-boolean p1, p1, Lhl0;->c:Z

    if-eqz p1, :cond_0

    iget-object p1, p0, LMV;->j:LTE1;

    const/4 v0, 0x0

    iput-boolean v0, p1, LTE1;->a:Z

    sget-object p1, Lye2;->c:Lye2;

    goto :goto_0

    :cond_0
    sget-object p1, Lye2;->a:Lye2;

    :goto_0
    return-object p1

    :pswitch_0
    check-cast p1, LNV;

    invoke-virtual {p1}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_1

    sget-object p1, Lye2;->b:Lye2;

    goto :goto_2

    :cond_1
    iget-object v0, p1, LNV;->b:LNV;

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    const-string v0, "DragAndDropTarget self reference must be null at the start of a drag and drop session"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :goto_1
    const/4 v0, 0x0

    iput-object v0, p1, LNV;->b:LNV;

    iget-object p1, p0, LMV;->j:LTE1;

    iget-boolean v0, p1, LTE1;->a:Z

    iput-boolean v0, p1, LTE1;->a:Z

    sget-object p1, Lye2;->a:Lye2;

    :goto_2
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
