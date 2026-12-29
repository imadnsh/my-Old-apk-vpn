.class public final Laq1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lbq1;


# direct methods
.method public synthetic constructor <init>(Lbq1;I)V
    .locals 0

    iput p2, p0, Laq1;->i:I

    iput-object p1, p0, Laq1;->j:Lbq1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, Laq1;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Landroid/view/MotionEvent;

    iget-object v0, p0, Laq1;->j:Lbq1;

    iget-object v0, v0, Lbq1;->a:Ltb;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Ltb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_0
    const-string p1, "onTouchEvent"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    :pswitch_0
    check-cast p1, Landroid/view/MotionEvent;

    iget-object v0, p0, Laq1;->j:Lbq1;

    iget-object v0, v0, Lbq1;->a:Ltb;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Ltb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_1
    const-string p1, "onTouchEvent"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
