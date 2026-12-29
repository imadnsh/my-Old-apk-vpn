.class public final synthetic LDH;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

.field public final synthetic c:Landroid/app/Activity;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;

.field public final synthetic f:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;


# direct methods
.method public synthetic constructor <init>(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Landroid/app/Activity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;I)V
    .locals 0

    iput p6, p0, LDH;->a:I

    iput-object p1, p0, LDH;->b:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    iput-object p2, p0, LDH;->c:Landroid/app/Activity;

    iput-object p3, p0, LDH;->d:Ljava/lang/String;

    iput-object p4, p0, LDH;->e:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;

    iput-object p5, p0, LDH;->f:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, LDH;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LDH;->e:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;

    iget-object v1, p0, LDH;->f:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;

    iget-object v2, p0, LDH;->b:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    iget-object v3, p0, LDH;->c:Landroid/app/Activity;

    iget-object v4, p0, LDH;->d:Ljava/lang/String;

    invoke-static {v2, v3, v4, v0, v1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->b(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Landroid/app/Activity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LDH;->e:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;

    iget-object v1, p0, LDH;->f:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;

    iget-object v2, p0, LDH;->b:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    iget-object v3, p0, LDH;->c:Landroid/app/Activity;

    iget-object v4, p0, LDH;->d:Ljava/lang/String;

    invoke-static {v2, v3, v4, v0, v1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->h(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Landroid/app/Activity;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
