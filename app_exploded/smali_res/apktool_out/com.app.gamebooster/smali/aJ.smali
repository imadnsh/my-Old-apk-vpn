.class public final synthetic LaJ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/ironsource/D5;


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/D5;I)V
    .locals 0

    iput p2, p0, LaJ;->a:I

    iput-object p1, p0, LaJ;->b:Lcom/ironsource/D5;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LaJ;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LaJ;->b:Lcom/ironsource/D5;

    invoke-static {v0}, Lcom/ironsource/D5;->p(Lcom/ironsource/D5;)Z

    move-result v0

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LaJ;->b:Lcom/ironsource/D5;

    invoke-static {v0}, Lcom/ironsource/D5;->m(Lcom/ironsource/D5;)Z

    move-result v0

    goto :goto_0

    :pswitch_1
    iget-object v0, p0, LaJ;->b:Lcom/ironsource/D5;

    invoke-static {v0}, Lcom/ironsource/D5;->t(Lcom/ironsource/D5;)Z

    move-result v0

    goto :goto_0

    :pswitch_2
    iget-object v0, p0, LaJ;->b:Lcom/ironsource/D5;

    invoke-static {v0}, Lcom/ironsource/D5;->w(Lcom/ironsource/D5;)Z

    move-result v0

    goto :goto_0

    :pswitch_3
    iget-object v0, p0, LaJ;->b:Lcom/ironsource/D5;

    invoke-static {v0}, Lcom/ironsource/D5;->x(Lcom/ironsource/D5;)Z

    move-result v0

    goto :goto_0

    :pswitch_4
    iget-object v0, p0, LaJ;->b:Lcom/ironsource/D5;

    invoke-static {v0}, Lcom/ironsource/D5;->n(Lcom/ironsource/D5;)Z

    move-result v0

    goto :goto_0

    :pswitch_5
    iget-object v0, p0, LaJ;->b:Lcom/ironsource/D5;

    invoke-static {v0}, Lcom/ironsource/D5;->u(Lcom/ironsource/D5;)Z

    move-result v0

    goto :goto_0

    :pswitch_6
    iget-object v0, p0, LaJ;->b:Lcom/ironsource/D5;

    invoke-static {v0}, Lcom/ironsource/D5;->s(Lcom/ironsource/D5;)Z

    move-result v0

    goto :goto_0

    :pswitch_7
    iget-object v0, p0, LaJ;->b:Lcom/ironsource/D5;

    invoke-static {v0}, Lcom/ironsource/D5;->v(Lcom/ironsource/D5;)Z

    move-result v0

    goto :goto_0

    :pswitch_8
    iget-object v0, p0, LaJ;->b:Lcom/ironsource/D5;

    invoke-static {v0}, Lcom/ironsource/D5;->r(Lcom/ironsource/D5;)Z

    move-result v0

    goto :goto_0

    :pswitch_9
    iget-object v0, p0, LaJ;->b:Lcom/ironsource/D5;

    invoke-static {v0}, Lcom/ironsource/D5;->o(Lcom/ironsource/D5;)Z

    move-result v0

    goto :goto_0

    :pswitch_a
    iget-object v0, p0, LaJ;->b:Lcom/ironsource/D5;

    invoke-static {v0}, Lcom/ironsource/D5;->q(Lcom/ironsource/D5;)Z

    move-result v0

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
