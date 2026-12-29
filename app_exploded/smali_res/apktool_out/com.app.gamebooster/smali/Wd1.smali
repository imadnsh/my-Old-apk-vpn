.class public final LWd1;
.super Lrd0;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LWd1;->a:I

    iput-object p1, p0, LWd1;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroidx/fragment/app/x;LY81;)V
    .locals 2

    iget v0, p0, LWd1;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "executor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, LWd1;->b:Ljava/lang/Object;

    check-cast p2, LlZ1;

    iget-object p2, p2, LlZ1;->a:LgZ1;

    invoke-virtual {p2}, LgZ1;->getScreenKey()Ljava/lang/String;

    move-result-object p2

    new-instance v0, Lmd0;

    const/4 v1, -0x1

    invoke-direct {v0, p1, p2, v1}, Lmd0;-><init>(Landroidx/fragment/app/x;Ljava/lang/String;I)V

    const/4 p2, 0x0

    invoke-virtual {p1, v0, p2}, Landroidx/fragment/app/x;->x(Lld0;Z)V

    return-void

    :pswitch_0
    const-string v0, "executor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, Landroidx/fragment/app/a;

    invoke-direct {p2, p1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/x;)V

    const/4 p1, 0x1

    iput-boolean p1, p2, Lxd0;->p:Z

    iget-object v0, p0, LWd1;->b:Ljava/lang/Object;

    check-cast v0, LeA1;

    const/4 v1, 0x0

    invoke-virtual {p2, v1, v0}, Lxd0;->d(ZLjava/lang/Runnable;)V

    invoke-virtual {p2, p1, p1}, Landroidx/fragment/app/a;->h(ZZ)I

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
