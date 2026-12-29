.class public final synthetic Lcom/adapty/internal/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput p1, p0, Lcom/adapty/internal/a;->a:I

    iput-object p2, p0, Lcom/adapty/internal/a;->b:Ljava/lang/Object;

    iput-object p3, p0, Lcom/adapty/internal/a;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, Lcom/adapty/internal/a;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lcom/adapty/internal/a;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/listeners/OnProfileUpdatedListener;

    iget-object v1, p0, Lcom/adapty/internal/a;->c:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/models/AdaptyProfile;

    invoke-static {v0, v1}, Lcom/adapty/internal/AdaptyInternal$onProfileUpdatedListener$1$2;->d(Lcom/adapty/listeners/OnProfileUpdatedListener;Lcom/adapty/models/AdaptyProfile;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lcom/adapty/internal/a;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/listeners/OnInstallationDetailsListener;

    iget-object v1, p0, Lcom/adapty/internal/a;->c:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/utils/AdaptyResult;

    invoke-static {v0, v1}, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1$2;->d(Lcom/adapty/listeners/OnInstallationDetailsListener;Lcom/adapty/utils/AdaptyResult;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
