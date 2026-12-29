.class public final LAF0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LBF0;


# direct methods
.method public synthetic constructor <init>(LBF0;I)V
    .locals 0

    iput p2, p0, LAF0;->a:I

    iput-object p1, p0, LAF0;->b:LBF0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LAF0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LAF0;->b:LBF0;

    iget-object v0, v0, LBF0;->b:LHF1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Type;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0}, LcF1;->c(Ljava/lang/reflect/Type;)Ljava/util/List;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LAF0;->b:LBF0;

    iget-object v1, v0, LBF0;->a:LtI0;

    invoke-virtual {v0, v1}, LBF0;->a(LtI0;)LkE0;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
