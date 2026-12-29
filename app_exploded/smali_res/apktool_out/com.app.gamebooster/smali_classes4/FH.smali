.class public final synthetic LFH;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/fragment/app/FragmentActivity;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;I)V
    .locals 0

    iput p4, p0, LFH;->a:I

    iput-object p1, p0, LFH;->b:Landroidx/fragment/app/FragmentActivity;

    iput-object p2, p0, LFH;->c:Ljava/lang/String;

    iput-object p3, p0, LFH;->d:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, LFH;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LFH;->c:Ljava/lang/String;

    iget-object v1, p0, LFH;->d:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    iget-object v2, p0, LFH;->b:Landroidx/fragment/app/FragmentActivity;

    invoke-static {v2, v0, v1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->f(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LFH;->c:Ljava/lang/String;

    iget-object v1, p0, LFH;->d:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    iget-object v2, p0, LFH;->b:Landroidx/fragment/app/FragmentActivity;

    invoke-static {v2, v0, v1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->e(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
