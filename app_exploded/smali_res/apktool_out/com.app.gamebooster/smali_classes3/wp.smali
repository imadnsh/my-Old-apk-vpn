.class public final Lwp;
.super Ljd1;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;LER;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lwp;->b:I

    iput-object p2, p0, Lwp;->c:Ljava/lang/Object;

    .line 1
    invoke-direct {p0, p1}, Ljd1;-><init>(Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Lxp;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lwp;->b:I

    sget-object v0, LGp;->b:LGp;

    iput-object p1, p0, Lwp;->c:Ljava/lang/Object;

    .line 2
    invoke-direct {p0, v0}, Ljd1;-><init>(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public a(LqF0;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    iget v0, p0, Lwp;->b:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2, p3}, Ljd1;->a(LqF0;Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    const-string v0, "property"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2, p3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lwp;->c:Ljava/lang/Object;

    check-cast p1, Lxp;

    const/4 p2, 0x1

    iput-boolean p2, p1, Lxp;->m:Z

    invoke-virtual {p1}, Lxp;->invalidateSelf()V

    :cond_0
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public b(LqF0;)V
    .locals 1

    iget v0, p0, Lwp;->b:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Ljd1;->b(LqF0;)V

    return-void

    :pswitch_0
    const-string v0, "property"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lwp;->c:Ljava/lang/Object;

    check-cast p1, LER;

    iget-boolean p1, p1, LER;->a:Z

    if-nez p1, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot modify readonly DescriptorRendererOptions"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
