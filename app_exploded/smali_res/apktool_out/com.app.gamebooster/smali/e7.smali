.class public final synthetic Le7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lh7;


# direct methods
.method public synthetic constructor <init>(Lh7;I)V
    .locals 0

    iput p2, p0, Le7;->a:I

    iput-object p1, p0, Le7;->b:Lh7;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 0

    iget p1, p0, Le7;->a:I

    iget-object p2, p0, Le7;->b:Lh7;

    packed-switch p1, :pswitch_data_0

    sget-object p1, Li7;->a:Li7;

    const-string p1, "$callback"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2}, Lh7;->b()V

    return-void

    :pswitch_0
    sget-object p1, Li7;->a:Li7;

    invoke-interface {p2}, Lh7;->a()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
