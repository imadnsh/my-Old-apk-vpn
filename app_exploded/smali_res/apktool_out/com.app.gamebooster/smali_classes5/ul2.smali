.class public final synthetic Lul2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/ironsource/Va;

.field public final synthetic c:Lcom/ironsource/c3;

.field public final synthetic d:Ljava/lang/Long;


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Ljava/lang/Long;I)V
    .locals 0

    iput p4, p0, Lul2;->a:I

    iput-object p1, p0, Lul2;->b:Lcom/ironsource/Va;

    iput-object p2, p0, Lul2;->c:Lcom/ironsource/c3;

    iput-object p3, p0, Lul2;->d:Ljava/lang/Long;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, Lul2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lul2;->c:Lcom/ironsource/c3;

    iget-object v1, p0, Lul2;->d:Ljava/lang/Long;

    iget-object v2, p0, Lul2;->b:Lcom/ironsource/Va;

    invoke-static {v2, v0, v1}, Lcom/ironsource/Va$d;->b(Lcom/ironsource/Va;Lcom/ironsource/c3;Ljava/lang/Long;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lul2;->c:Lcom/ironsource/c3;

    iget-object v1, p0, Lul2;->d:Ljava/lang/Long;

    iget-object v2, p0, Lul2;->b:Lcom/ironsource/Va;

    invoke-static {v2, v0, v1}, Lcom/ironsource/Va;->d(Lcom/ironsource/Va;Lcom/ironsource/c3;Ljava/lang/Long;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
