.class public final LE02;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LF02;


# direct methods
.method public synthetic constructor <init>(LF02;I)V
    .locals 0

    iput p2, p0, LE02;->a:I

    iput-object p1, p0, LE02;->b:LF02;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LE02;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LE02;->b:LF02;

    iget-boolean v1, v0, LF02;->c:Z

    if-eqz v1, :cond_0

    iget-object v0, v0, LF02;->b:LXR;

    invoke-static {v0}, Lqh2;->x(LO;)LBt1;

    move-result-object v0

    invoke-static {v0}, LUv2;->T(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    goto :goto_0

    :cond_0
    sget-object v0, Ls00;->a:Ls00;

    :goto_0
    return-object v0

    :pswitch_0
    iget-object v0, p0, LE02;->b:LF02;

    iget-object v0, v0, LF02;->b:LXR;

    invoke-static {v0}, Lqh2;->y(LO;)LAU1;

    move-result-object v1

    invoke-static {v0}, Lqh2;->z(LO;)LAU1;

    move-result-object v0

    filled-new-array {v1, v0}, [LAU1;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
