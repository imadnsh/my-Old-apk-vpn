.class public final LiL0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LlL0;

.field public final c:LtF1;

.field public final d:LYE1;


# direct methods
.method public synthetic constructor <init>(LlL0;LtF1;LYE1;I)V
    .locals 0

    iput p4, p0, LiL0;->a:I

    iput-object p1, p0, LiL0;->b:LlL0;

    iput-object p2, p0, LiL0;->c:LtF1;

    iput-object p3, p0, LiL0;->d:LYE1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    iget v0, p0, LiL0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LiL0;->b:LlL0;

    iget-object v0, v0, LlL0;->b:LTs;

    iget-object v0, v0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    iget-object v0, v0, LsA0;->h:LwN;

    iget-object v1, p0, LiL0;->d:LYE1;

    iget-object v1, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v1, Lzt1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "field"

    iget-object v2, p0, LiL0;->c:LtF1;

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "descriptor"

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LiL0;->b:LlL0;

    iget-object v1, v0, LlL0;->b:LTs;

    iget-object v1, v1, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v1, v1, LsA0;->a:LV02;

    new-instance v2, LiL0;

    const/4 v3, 0x1

    iget-object v4, p0, LiL0;->c:LtF1;

    iget-object v5, p0, LiL0;->d:LYE1;

    invoke-direct {v2, v0, v4, v5, v3}, LiL0;-><init>(LlL0;LtF1;LYE1;I)V

    check-cast v1, LyR0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LuR0;

    invoke-direct {v0, v1, v2}, LuR0;-><init>(LyR0;Lte0;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
