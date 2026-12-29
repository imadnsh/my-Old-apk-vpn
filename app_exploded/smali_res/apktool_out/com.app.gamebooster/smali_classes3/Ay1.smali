.class public final synthetic LAy1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LPy1;


# direct methods
.method public synthetic constructor <init>(LPy1;I)V
    .locals 0

    iput p2, p0, LAy1;->a:I

    iput-object p1, p0, LAy1;->b:LPy1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LAy1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LAy1;->b:LPy1;

    iget-object v1, v0, LPy1;->i:Ljava/util/ArrayList;

    invoke-static {v1}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v1

    new-instance v2, LjV0;

    const/16 v3, 0x12

    invoke-direct {v2, v0, v3}, LjV0;-><init>(Ljava/lang/Object;I)V

    invoke-static {v1, v2}, LuQ1;->p0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object v0

    invoke-static {v0}, LuQ1;->j0(LpQ1;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :pswitch_0
    iget-object v0, p0, LAy1;->b:LPy1;

    iget-object v0, v0, LPy1;->g:Lzy1;

    invoke-virtual {v0}, Lzy1;->getReactHost()LGz1;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LAy1;->b:LPy1;

    const-string v1, "getReactNativeHost"

    invoke-virtual {v0, v1}, LPy1;->c(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LUA1;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
