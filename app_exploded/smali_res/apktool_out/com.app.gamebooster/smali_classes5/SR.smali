.class public final LSR;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LUR;


# direct methods
.method public synthetic constructor <init>(LUR;I)V
    .locals 0

    iput p2, p0, LSR;->a:I

    iput-object p1, p0, LSR;->b:LUR;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LSR;->a:I

    iget-object v1, p0, LSR;->b:LUR;

    packed-switch v0, :pswitch_data_0

    iget-object v0, v1, LUR;->g:LzI0;

    iget-object v1, v1, LUR;->j:LXR;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "classDescriptor"

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, LXR;->o()Lig2;

    move-result-object v0

    check-cast v0, Ll2;

    invoke-virtual {v0}, Ll2;->b()Ljava/util/Collection;

    move-result-object v0

    const-string v1, "getSupertypes(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :pswitch_0
    sget-object v0, LyR;->m:LyR;

    sget-object v2, LaZ0;->a:LU81;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, LC10;->v:LC10;

    sget-object v3, LT81;->a:LT81;

    invoke-virtual {v1, v0, v2}, LhS;->i(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
