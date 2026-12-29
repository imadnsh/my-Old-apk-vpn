.class public final synthetic LwG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LzG;


# direct methods
.method public synthetic constructor <init>(LzG;I)V
    .locals 0

    iput p2, p0, LwG;->a:I

    iput-object p1, p0, LwG;->b:LzG;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LwG;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LwG;->b:LzG;

    iget-object v1, v0, LzG;->e:LeN0;

    iget-object v0, v0, LzG;->k:LZa0;

    invoke-virtual {v1}, LeN0;->b()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-static {v0}, LZa0;->a(LZa0;)Z

    goto :goto_0

    :cond_0
    iget-object v0, v1, LeN0;->c:LuX1;

    if-eqz v0, :cond_1

    check-cast v0, LPQ;

    invoke-virtual {v0}, LPQ;->b()V

    :cond_1
    :goto_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LwG;->b:LzG;

    iget-object v1, v0, LzG;->e:LeN0;

    iget-object v1, v1, LeN0;->w:LjG;

    iget-object v0, v0, LzG;->j:LZr0;

    iget v0, v0, LZr0;->e:I

    iget-object v1, v1, LjG;->b:LeN0;

    iget-object v1, v1, LeN0;->r:LbG0;

    invoke-virtual {v1, v0}, LbG0;->b(I)Z

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_1
    iget-object v0, p0, LwG;->b:LzG;

    iget-object v0, v0, LzG;->i:Lq82;

    invoke-virtual {v0}, Lq82;->p()V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_2
    iget-object v0, p0, LwG;->b:LzG;

    invoke-static {v0}, LIK1;->p0(LJQ;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_3
    iget-object v0, p0, LwG;->b:LzG;

    iget-object v0, v0, LzG;->i:Lq82;

    invoke-virtual {v0}, Lq82;->f()V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_4
    iget-object v0, p0, LwG;->b:LzG;

    iget-object v0, v0, LzG;->i:Lq82;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lq82;->d(Z)LzZ1;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_5
    iget-object v0, p0, LwG;->b:LzG;

    iget-object v0, v0, LzG;->i:Lq82;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lq82;->h(Z)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_6
    iget-object v0, p0, LwG;->b:LzG;

    invoke-static {v0}, LIK1;->p0(LJQ;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
