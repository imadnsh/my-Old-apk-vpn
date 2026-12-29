.class public final LtF0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LuF0;


# direct methods
.method public synthetic constructor <init>(LuF0;I)V
    .locals 0

    iput p2, p0, LtF0;->a:I

    iput-object p1, p0, LtF0;->b:LuF0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LtF0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LtF0;->b:LuF0;

    const/4 v1, 0x1

    invoke-static {v0, v1}, LUv2;->h(LsF0;Z)LAt;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LtF0;->b:LuF0;

    invoke-virtual {v0}, LsF0;->u()LxF0;

    move-result-object v1

    invoke-virtual {v1}, LxF0;->v()Lzt1;

    move-result-object v1

    invoke-interface {v1}, Lzt1;->getGetter()LCt1;

    move-result-object v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, LsF0;->u()LxF0;

    move-result-object v0

    invoke-virtual {v0}, LxF0;->v()Lzt1;

    move-result-object v0

    sget-object v1, LW81;->c:LTd;

    invoke-static {v0, v1}, Lqh2;->v(Lzt1;LUd;)LCt1;

    move-result-object v1

    :cond_0
    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
