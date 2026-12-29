.class public final LfZ1;
.super Ljd1;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final synthetic c:LgZ1;


# direct methods
.method public constructor <init>(LgZ1;I)V
    .locals 0

    iput p2, p0, LfZ1;->b:I

    packed-switch p2, :pswitch_data_0

    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object p1, p0, LfZ1;->c:LgZ1;

    invoke-direct {p0, p2}, Ljd1;-><init>(Ljava/lang/Object;)V

    return-void

    :pswitch_0
    sget-object p2, LeZ1;->a:LeZ1;

    iput-object p1, p0, LfZ1;->c:LgZ1;

    invoke-direct {p0, p2}, Ljd1;-><init>(Ljava/lang/Object;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a(LqF0;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    iget v0, p0, LfZ1;->b:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "property"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, LeZ1;

    check-cast p2, LeZ1;

    if-eq p2, p3, :cond_2

    iget-object p1, p0, LfZ1;->c:LgZ1;

    invoke-virtual {p1}, LgZ1;->getStackHost$react_native_screens_release()Ljava/lang/ref/WeakReference;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LcZ1;

    if-eqz p2, :cond_2

    iget-object p2, p2, LcZ1;->c:LFH0;

    invoke-virtual {p1}, LgZ1;->getActivityMode()LeZ1;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    if-eqz p3, :cond_1

    const/4 v0, 0x1

    if-ne p3, v0, :cond_0

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p2, p2, LFH0;->a:Ljava/util/ArrayList;

    new-instance p3, Lmv1;

    invoke-direct {p3, p1}, Lmv1;-><init>(LgZ1;)V

    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p2, p2, LFH0;->b:Ljava/util/ArrayList;

    new-instance p3, Lvq1;

    invoke-direct {p3, p1}, Lvq1;-><init>(LgZ1;)V

    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    :goto_0
    return-void

    :pswitch_0
    const-string v0, "property"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eq p2, p1, :cond_3

    iget-object p1, p0, LfZ1;->c:LgZ1;

    invoke-virtual {p1}, LgZ1;->getPreventNativeDismissChangeObserver$react_native_screens_release()LLr1;

    move-result-object p1

    if-eqz p1, :cond_3

    check-cast p1, LKr1;

    invoke-virtual {p1}, LKr1;->a()V

    :cond_3
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
