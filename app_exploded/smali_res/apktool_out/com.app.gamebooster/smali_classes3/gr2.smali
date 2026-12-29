.class public final synthetic Lgr2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/ironsource/Oe;

.field public final synthetic c:Lcom/ironsource/Je;


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/Oe;Lcom/ironsource/Je;I)V
    .locals 0

    iput p3, p0, Lgr2;->a:I

    iput-object p1, p0, Lgr2;->b:Lcom/ironsource/Oe;

    iput-object p2, p0, Lgr2;->c:Lcom/ironsource/Je;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, Lgr2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lgr2;->b:Lcom/ironsource/Oe;

    iget-object v1, p0, Lgr2;->c:Lcom/ironsource/Je;

    invoke-static {v0, v1}, Lcom/ironsource/Xe$a;->c(Lcom/ironsource/Oe;Lcom/ironsource/Je;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lgr2;->b:Lcom/ironsource/Oe;

    iget-object v1, p0, Lgr2;->c:Lcom/ironsource/Je;

    invoke-static {v0, v1}, Lcom/ironsource/We;->o(Lcom/ironsource/Oe;Lcom/ironsource/Je;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
