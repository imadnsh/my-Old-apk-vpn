.class public final synthetic Li;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lte0;


# direct methods
.method public synthetic constructor <init>(Lte0;I)V
    .locals 0

    iput p2, p0, Li;->a:I

    iput-object p1, p0, Li;->b:Lte0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget v0, p0, Li;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LpP;

    const/4 v1, 0x0

    const/4 v2, 0x0

    iget-object v3, p0, Li;->b:Lte0;

    invoke-direct {v0, v1, v2, v3}, LpP;-><init>(IFLte0;)V

    return-object v0

    :pswitch_0
    iget-object v0, p0, Li;->b:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1
    iget-object v0, p0, Li;->b:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_2
    iget-object v0, p0, Li;->b:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_3
    iget-object v0, p0, Li;->b:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_4
    iget-object v0, p0, Li;->b:Lte0;

    invoke-static {v0}, Lcom/ironsource/A;->d(Lte0;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
