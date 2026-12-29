.class public final synthetic Lh;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/ironsource/A;

.field public final synthetic c:Ljava/util/Map;


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/A;Ljava/util/Map;I)V
    .locals 0

    iput p3, p0, Lh;->a:I

    iput-object p1, p0, Lh;->b:Lcom/ironsource/A;

    iput-object p2, p0, Lh;->c:Ljava/util/Map;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, Lh;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lh;->b:Lcom/ironsource/A;

    iget-object v1, p0, Lh;->c:Ljava/util/Map;

    invoke-static {v0, v1}, Lcom/ironsource/A;->q(Lcom/ironsource/A;Ljava/util/Map;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lh;->b:Lcom/ironsource/A;

    iget-object v1, p0, Lh;->c:Ljava/util/Map;

    invoke-static {v0, v1}, Lcom/ironsource/A;->c(Lcom/ironsource/A;Ljava/util/Map;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
