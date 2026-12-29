.class public final LhL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LSG;

.field public final synthetic k:LxM0;


# direct methods
.method public synthetic constructor <init>(LSG;LxM0;I)V
    .locals 0

    iput p3, p0, LhL;->i:I

    iput-object p1, p0, LhL;->j:LSG;

    iput-object p2, p0, LhL;->k:LxM0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LhL;->i:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LiL;

    iget-object v1, p0, LhL;->k:LxM0;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LiL;-><init>(LxM0;LyF;)V

    const/4 v1, 0x3

    iget-object v3, p0, LhL;->j:LSG;

    invoke-static {v3, v2, v2, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    new-instance v0, LgL;

    iget-object v1, p0, LhL;->k:LxM0;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LgL;-><init>(LxM0;LyF;)V

    const/4 v1, 0x3

    iget-object v3, p0, LhL;->j:LSG;

    invoke-static {v3, v2, v2, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
