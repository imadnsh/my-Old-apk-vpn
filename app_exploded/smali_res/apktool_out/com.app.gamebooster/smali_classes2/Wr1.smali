.class public final LWr1;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LXr1;


# direct methods
.method public synthetic constructor <init>(LXr1;I)V
    .locals 0

    iput p2, p0, LWr1;->a:I

    iput-object p1, p0, LWr1;->b:LXr1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LWr1;->a:I

    packed-switch v0, :pswitch_data_0

    sget-object v0, LGZ1;->l:LRc0;

    iget-object v1, p0, LWr1;->b:LXr1;

    iget-object v1, v1, LXr1;->b:Lo41;

    invoke-virtual {v0, v1}, LRc0;->a(Lo41;)LRc0;

    move-result-object v0

    return-object v0

    :pswitch_0
    sget-object v0, LGZ1;->l:LRc0;

    iget-object v1, p0, LWr1;->b:LXr1;

    iget-object v1, v1, LXr1;->a:Lo41;

    invoke-virtual {v0, v1}, LRc0;->a(Lo41;)LRc0;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
