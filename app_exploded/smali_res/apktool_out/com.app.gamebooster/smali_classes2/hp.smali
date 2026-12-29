.class public final synthetic Lhp;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/qmdeve/blurview/widget/BlurTitlebarView;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Lcom/qmdeve/blurview/widget/BlurTitlebarView;ZI)V
    .locals 0

    iput p3, p0, Lhp;->a:I

    iput-object p1, p0, Lhp;->b:Lcom/qmdeve/blurview/widget/BlurTitlebarView;

    iput-boolean p2, p0, Lhp;->c:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, Lhp;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lhp;->b:Lcom/qmdeve/blurview/widget/BlurTitlebarView;

    iget-boolean v1, p0, Lhp;->c:Z

    invoke-static {v0, v1}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->i(Lcom/qmdeve/blurview/widget/BlurTitlebarView;Z)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lhp;->b:Lcom/qmdeve/blurview/widget/BlurTitlebarView;

    iget-boolean v1, p0, Lhp;->c:Z

    invoke-static {v0, v1}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->k(Lcom/qmdeve/blurview/widget/BlurTitlebarView;Z)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
