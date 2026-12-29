.class public final Lyy1;
.super Lhz1;
.source "SourceFile"


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lzy1;


# direct methods
.method public constructor <init>(Landroid/os/Bundle;LPy1;Landroid/app/Activity;LUA1;Z)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lyy1;->i:I

    iput-object p2, p0, Lyy1;->j:Lzy1;

    .line 2
    invoke-direct {p0, p3, p4, p1, p5}, Lhz1;-><init>(Landroid/app/Activity;LUA1;Landroid/os/Bundle;Z)V

    return-void
.end method

.method public constructor <init>(Lzy1;Landroid/app/Activity;LUA1;Landroid/os/Bundle;Z)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lyy1;->i:I

    .line 1
    iput-object p1, p0, Lyy1;->j:Lzy1;

    invoke-direct {p0, p2, p3, p4, p5}, Lhz1;-><init>(Landroid/app/Activity;LUA1;Landroid/os/Bundle;Z)V

    return-void
.end method


# virtual methods
.method public final a()LEB1;
    .locals 1

    iget v0, p0, Lyy1;->i:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lyy1;->j:Lzy1;

    check-cast v0, LPy1;

    invoke-virtual {v0}, LPy1;->createRootView()LEB1;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-super {p0}, Lhz1;->a()LEB1;

    move-result-object v0

    :cond_0
    return-object v0

    :pswitch_0
    iget-object v0, p0, Lyy1;->j:Lzy1;

    invoke-virtual {v0}, Lzy1;->createRootView()LEB1;

    move-result-object v0

    if-nez v0, :cond_1

    invoke-super {p0}, Lhz1;->a()LEB1;

    move-result-object v0

    :cond_1
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
