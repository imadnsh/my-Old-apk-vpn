.class public final synthetic LyA2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/ironsource/b1;

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/b1;JI)V
    .locals 0

    iput p4, p0, LyA2;->a:I

    iput-object p1, p0, LyA2;->b:Lcom/ironsource/b1;

    iput-wide p2, p0, LyA2;->c:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, LyA2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LyA2;->b:Lcom/ironsource/b1;

    iget-wide v1, p0, LyA2;->c:J

    invoke-static {v0, v1, v2}, Lcom/ironsource/n3$a;->i(Lcom/ironsource/b1;J)V

    return-void

    :pswitch_0
    iget-object v0, p0, LyA2;->b:Lcom/ironsource/b1;

    iget-wide v1, p0, LyA2;->c:J

    invoke-static {v0, v1, v2}, Lcom/ironsource/n3$a;->e(Lcom/ironsource/b1;J)V

    return-void

    :pswitch_1
    iget-object v0, p0, LyA2;->b:Lcom/ironsource/b1;

    iget-wide v1, p0, LyA2;->c:J

    invoke-static {v0, v1, v2}, Lcom/ironsource/n3$a;->j(Lcom/ironsource/b1;J)V

    return-void

    :pswitch_2
    iget-object v0, p0, LyA2;->b:Lcom/ironsource/b1;

    iget-wide v1, p0, LyA2;->c:J

    invoke-static {v0, v1, v2}, Lcom/ironsource/n3$a;->g(Lcom/ironsource/b1;J)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
