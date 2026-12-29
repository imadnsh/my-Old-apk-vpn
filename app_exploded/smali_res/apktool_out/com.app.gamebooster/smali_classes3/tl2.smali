.class public final synthetic Ltl2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/ironsource/Va;

.field public final synthetic c:Lcom/ironsource/c3;

.field public final synthetic d:Lcom/ironsource/w3;


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;I)V
    .locals 0

    iput p4, p0, Ltl2;->a:I

    iput-object p1, p0, Ltl2;->b:Lcom/ironsource/Va;

    iput-object p2, p0, Ltl2;->c:Lcom/ironsource/c3;

    iput-object p3, p0, Ltl2;->d:Lcom/ironsource/w3;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, Ltl2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ltl2;->c:Lcom/ironsource/c3;

    iget-object v1, p0, Ltl2;->d:Lcom/ironsource/w3;

    iget-object v2, p0, Ltl2;->b:Lcom/ironsource/Va;

    invoke-static {v2, v0, v1}, Lcom/ironsource/Va$d;->c(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Ltl2;->c:Lcom/ironsource/c3;

    iget-object v1, p0, Ltl2;->d:Lcom/ironsource/w3;

    iget-object v2, p0, Ltl2;->b:Lcom/ironsource/Va;

    invoke-static {v2, v0, v1}, Lcom/ironsource/Va;->c(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
