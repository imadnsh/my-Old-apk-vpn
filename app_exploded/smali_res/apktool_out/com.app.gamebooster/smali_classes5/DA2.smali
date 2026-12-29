.class public final synthetic LDA2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/sdk/controller/l$a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/ironsource/oc;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/oc;Ljava/lang/Object;I)V
    .locals 0

    iput p3, p0, LDA2;->a:I

    iput-object p1, p0, LDA2;->b:Lcom/ironsource/oc;

    iput-object p2, p0, LDA2;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lcom/ironsource/sdk/controller/f$a;)V
    .locals 2

    iget v0, p0, LDA2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LDA2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/T8;

    iget-object v1, p0, LDA2;->b:Lcom/ironsource/oc;

    invoke-static {v1, v0, p1}, Lcom/ironsource/oc;->f(Lcom/ironsource/oc;Lcom/ironsource/T8;Lcom/ironsource/sdk/controller/f$a;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LDA2;->c:Ljava/lang/Object;

    check-cast v0, Landroid/app/Activity;

    iget-object v1, p0, LDA2;->b:Lcom/ironsource/oc;

    invoke-static {v1, v0, p1}, Lcom/ironsource/oc;->c(Lcom/ironsource/oc;Landroid/app/Activity;Lcom/ironsource/sdk/controller/f$a;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
