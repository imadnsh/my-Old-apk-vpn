.class public final synthetic Lf7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnCancelListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, Lf7;->a:I

    iput-object p1, p0, Lf7;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onCancel(Landroid/content/DialogInterface;)V
    .locals 1

    iget p1, p0, Lf7;->a:I

    iget-object v0, p0, Lf7;->b:Ljava/lang/Object;

    packed-switch p1, :pswitch_data_0

    check-cast v0, LJS;

    const/4 p1, 0x0

    iput-object p1, v0, LJS;->r:Landroid/app/AlertDialog;

    return-void

    :pswitch_0
    check-cast v0, Lh7;

    sget-object p1, Li7;->a:Li7;

    const-string p1, "$callback"

    invoke-static {v0, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0}, Lh7;->b()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
