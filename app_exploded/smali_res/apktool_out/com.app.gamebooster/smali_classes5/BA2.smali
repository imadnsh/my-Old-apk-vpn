.class public final synthetic LBA2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/ironsource/ob;

.field public final synthetic c:LnN0;


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/ob;LnN0;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LBA2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBA2;->b:Lcom/ironsource/ob;

    iput-object p2, p0, LBA2;->c:LnN0;

    return-void
.end method

.method public synthetic constructor <init>(LnN0;Lcom/ironsource/ob;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LBA2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBA2;->c:LnN0;

    iput-object p2, p0, LBA2;->b:Lcom/ironsource/ob;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LBA2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LBA2;->b:Lcom/ironsource/ob;

    iget-object v1, p0, LBA2;->c:LnN0;

    invoke-static {v1, v0}, Lcom/ironsource/ob;->g(LnN0;Lcom/ironsource/ob;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LBA2;->c:LnN0;

    iget-object v1, p0, LBA2;->b:Lcom/ironsource/ob;

    invoke-static {v0, v1}, Lcom/ironsource/ob;->d(LnN0;Lcom/ironsource/ob;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
