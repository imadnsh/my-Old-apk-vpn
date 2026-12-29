.class public final synthetic Lbp;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;


# direct methods
.method public synthetic constructor <init>(Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;I)V
    .locals 0

    iput p2, p0, Lbp;->a:I

    iput-object p1, p0, Lbp;->b:Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, Lbp;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lbp;->b:Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;

    invoke-static {v0}, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->g(Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lbp;->b:Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;

    invoke-static {v0}, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->h(Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
