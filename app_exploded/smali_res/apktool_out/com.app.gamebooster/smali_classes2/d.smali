.class public final synthetic Ld;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/ironsource/A;


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/A;I)V
    .locals 0

    iput p2, p0, Ld;->a:I

    iput-object p1, p0, Ld;->b:Lcom/ironsource/A;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget v0, p0, Ld;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ld;->b:Lcom/ironsource/A;

    invoke-static {v0}, Lcom/ironsource/A;->p(Lcom/ironsource/A;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Ld;->b:Lcom/ironsource/A;

    invoke-static {v0}, Lcom/ironsource/A;->l(Lcom/ironsource/A;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, Ld;->b:Lcom/ironsource/A;

    invoke-static {v0}, Lcom/ironsource/A;->o(Lcom/ironsource/A;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
