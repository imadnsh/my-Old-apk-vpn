.class public final synthetic LDw1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LDw1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    iget v0, p0, LDw1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p1}, Lcom/reactnativegooglesignin/RNGoogleSigninButtonViewManager;->a(Landroid/view/View;)V

    return-void

    :pswitch_0
    sget-object p1, LEw1;->u:Landroid/util/TypedValue;

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
